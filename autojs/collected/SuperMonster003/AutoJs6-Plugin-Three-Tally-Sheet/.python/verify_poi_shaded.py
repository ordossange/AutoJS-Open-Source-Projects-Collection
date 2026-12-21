#!/usr/bin/env python3
"""Verify libs/poi-shaded-5.5.1.jar (roadmap D27, P0.1).

Checks, each printed as one PASS / FAIL line:

1. libs/poi-shaded.sha256 matches the checked-in jar.
2. With --rebuild: `gradlew :poi-shaded:shadowJar` reproduces the checked-in jar byte for byte.
3. No class in the jar still references the unrelocated StAX package, and no resource keeps the unrelocated name in its
   path. A class whose constant pool keeps the old name is inspected with javap: when no field, method, instruction or
   attribute uses that entry (an unused CONSTANT_Class that javac leaves behind for an inlined interface constant, and
   that Shadow copies unchanged because nothing in the class was remapped), it is counted as a dead constant, which D8
   drops when it builds the dex. Only live references fail the check.
4. The relocated StAX API and the aalto-xml factories are present, and the merged service files name them.
5. No class calls MethodHandle.invoke or MethodHandle.invokeExact, which D8 rejects below API 26 (minSdk is 24); the
   POI class CleanerUtil is replaced for that reason (poi-shaded/src/main/java).

6. libs/sods-shaded-<version>.jar (roadmap D244, P6.2): libs/sods-shaded.sha256 matches it, with --rebuild
   `gradlew :sods-shaded:shadowJar` reproduces it, no class keeps a live reference to the unrelocated StAX package, it
   ships no javax class, every relocated StAX class it references is in the POI jar (which provides the API and the
   aalto-xml implementation), no class is in both jars, and no class calls MethodHandle.invoke / invokeExact.

Exit code 0 when every check passes.

zh-CN: 校验 libs/poi-shaded-5.5.1.jar (路线图 D27, P0.1). 每项输出一行 PASS / FAIL: SHA-256 文件与入库 jar 一致; 带 --rebuild 时
重建结果逐字节一致; jar 内没有类的常量池仍引用未重定位的 StAX 包, 也没有资源路径保留旧名; 重定位后的 StAX API 与 aalto-xml
工厂存在, 合并后的服务文件指向它们; 没有类调用 MethodHandle.invoke / invokeExact (D8 在 API 26 以下拒绝, minSdk 为 24,
POI 的 CleanerUtil 因此被替换, 见 poi-shaded/src/main/java). 常量池里保留旧名的类再用 javap 检查: 没有任何字段, 方法, 指令或属性使用该条目
(javac 为内联的接口常量留下的未用 CONSTANT_Class, 类中无可重映射内容时 Shadow 原样复制) 时计为死常量, D8 生成 dex 时会丢弃;
只有活引用才判失败. 另外校验 libs/sods-shaded-<版本>.jar (路线图 D244, P6.2): 摘要文件一致, 带 --rebuild 时重建结果一致, 没有类
仍活引用未重定位的 StAX 包, 不含 javax 类, 引用到的每个重定位 StAX 类都在 POI jar 里 (StAX API 与 aalto-xml 实现由它提供), 两个 jar
没有重复的类, 没有类调用 MethodHandle.invoke / invokeExact. 全部通过时退出码为 0.
"""

from __future__ import annotations

import argparse
import hashlib
import os
import shutil
import struct
import tempfile
import subprocess
import sys
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
POI_VERSION = "5.5.1"
JAR = ROOT / "libs" / f"poi-shaded-{POI_VERSION}.jar"
DIGEST = ROOT / "libs" / "poi-shaded.sha256"
BUILT = ROOT / "poi-shaded" / "build" / "libs" / f"poi-shaded-{POI_VERSION}.jar"

SODS_DIGEST = ROOT / "libs" / "sods-shaded.sha256"

RELOCATED = "io.github.supermonster003.shaded.javax.xml.stream"
RELOCATED_SLASH = RELOCATED.replace(".", "/")
ORIGINAL_DOT = "javax.xml.stream"
ORIGINAL_SLASH = "javax/xml/stream"

EXPECTED_SERVICES = {
    f"META-INF/services/{RELOCATED}.XMLInputFactory": "com.fasterxml.aalto.stax.InputFactoryImpl",
    f"META-INF/services/{RELOCATED}.XMLOutputFactory": "com.fasterxml.aalto.stax.OutputFactoryImpl",
    f"META-INF/services/{RELOCATED}.XMLEventFactory": "com.fasterxml.aalto.stax.EventFactoryImpl",
}

failures = 0


def report(name: str, ok: bool, detail: str = "") -> None:
    global failures
    if not ok:
        failures += 1
    suffix = f"|{detail}" if detail else ""
    print(f"POI_SHADED|{name}|{'PASS' if ok else 'FAIL'}{suffix}")


def sha256(path: Path) -> str:
    digest = hashlib.sha256()
    with path.open("rb") as stream:
        for block in iter(lambda: stream.read(1 << 16), b""):
            digest.update(block)
    return digest.hexdigest()


def utf8_constants(data: bytes) -> list[str]:
    """Return the CONSTANT_Utf8 entries of a class file (JVMS 4.4)."""
    if data[:4] != b"\xca\xfe\xba\xbe":
        return []
    count = struct.unpack(">H", data[8:10])[0]
    offset = 10
    index = 1
    values: list[str] = []
    while index < count:
        tag = data[offset]
        offset += 1
        if tag == 1:
            length = struct.unpack(">H", data[offset:offset + 2])[0]
            offset += 2
            values.append(data[offset:offset + length].decode("utf-8", errors="replace"))
            offset += length
        elif tag in (3, 4):
            offset += 4
        elif tag in (5, 6):
            offset += 8
            index += 1
        elif tag in (7, 8, 16, 19, 20):
            offset += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            offset += 4
        elif tag == 15:
            offset += 3
        else:
            raise ValueError(f"unknown constant pool tag {tag}")
        index += 1
    return values


def method_refs(data: bytes) -> list[tuple[str, str]]:
    """Return (owner, name) of every CONSTANT_Methodref / InterfaceMethodref of a class file."""
    count = struct.unpack(">H", data[8:10])[0]
    offset = 10
    index = 1
    pool: dict[int, tuple] = {}
    while index < count:
        tag = data[offset]
        offset += 1
        if tag == 1:
            length = struct.unpack(">H", data[offset:offset + 2])[0]
            pool[index] = (1, data[offset + 2:offset + 2 + length].decode("utf-8", errors="replace"))
            offset += 2 + length
        elif tag in (3, 4):
            offset += 4
        elif tag in (5, 6):
            offset += 8
            index += 1
        elif tag in (7, 8, 16, 19, 20):
            pool[index] = (tag, struct.unpack(">H", data[offset:offset + 2])[0])
            offset += 2
        elif tag in (9, 10, 11, 12, 17, 18):
            pool[index] = (tag,) + struct.unpack(">HH", data[offset:offset + 4])
            offset += 4
        elif tag == 15:
            offset += 3
        else:
            raise ValueError(f"unknown constant pool tag {tag}")
        index += 1

    def utf8(position: int) -> str:
        entry = pool.get(position)
        return entry[1] if entry and entry[0] == 1 else ""

    refs = []
    for entry in pool.values():
        if entry[0] in (10, 11):
            owner = utf8(pool[entry[1]][1])
            refs.append((owner, utf8(pool[entry[2]][1])))
    return refs


def unrelocated(text: str) -> bool:
    stripped = text.replace(RELOCATED_SLASH, "").replace(RELOCATED, "")
    return ORIGINAL_SLASH in stripped or ORIGINAL_DOT in stripped


def javap() -> str | None:
    java_home = os.environ.get("JAVA_HOME")
    if java_home:
        candidate = Path(java_home) / "bin" / ("javap.exe" if os.name == "nt" else "javap")
        if candidate.is_file():
            return str(candidate)
    return shutil.which("javap")


def live_reference(jar: zipfile.ZipFile, name: str) -> bool:
    """True unless javap shows the unrelocated name only inside the constant pool listing."""
    tool = javap()
    if tool is None:
        return True
    with tempfile.TemporaryDirectory() as directory:
        target = Path(directory) / "Probe.class"
        target.write_bytes(jar.read(name))
        output = subprocess.run([tool, "-c", "-v", "-p", str(target)], stdout=subprocess.PIPE,
                                stderr=subprocess.DEVNULL, text=True, encoding="utf-8", errors="replace").stdout
    in_pool = False
    for line in output.splitlines():
        if line.startswith("Constant pool:"):
            in_pool = True
            continue
        if in_pool and line.startswith("{"):
            in_pool = False
        if not in_pool and unrelocated(line):
            return True
    return False


def scan_jar(path: Path) -> None:
    residual_classes: list[str] = []
    dead_constants: list[str] = []
    polymorphic: list[str] = []
    residual_paths: list[str] = []
    with zipfile.ZipFile(path) as jar:
        names = jar.namelist()
        for name in names:
            if unrelocated(name):
                residual_paths.append(name)
            if name.endswith(".class"):
                data = jar.read(name)
                if any(owner == "java/lang/invoke/MethodHandle" and member in ("invoke", "invokeExact")
                       for owner, member in method_refs(data)):
                    polymorphic.append(name)
                if any(unrelocated(value) for value in utf8_constants(data)):
                    (residual_classes if live_reference(jar, name) else dead_constants).append(name)
        report("residual-class-references", not residual_classes, f"live={len(residual_classes)} "
               f"dead-constants={len(dead_constants)}" + (f" first={residual_classes[0]}" if residual_classes else ""))
        report("no-method-handle-invoke", not polymorphic, f"count={len(polymorphic)}"
               + (f" first={polymorphic[0]}" if polymorphic else ""))
        report("residual-resource-paths", not residual_paths, f"count={len(residual_paths)}"
               + (f" first={residual_paths[0]}" if residual_paths else ""))
        api = f"{RELOCATED_SLASH}/XMLInputFactory.class"
        report("relocated-stax-api", api in names, api)
        for service, implementation in EXPECTED_SERVICES.items():
            listed = service in names and implementation in jar.read(service).decode("utf-8").split()
            report(f"service:{service.rsplit('.', 1)[-1]}", listed and f"{implementation.replace('.', '/')}.class" in names,
                   implementation)
        duplicates = len(names) - len(set(names))
        report("no-duplicate-entries", duplicates == 0, f"count={duplicates}")
        print(f"POI_SHADED|stats|entries={len(names)} classes={sum(n.endswith('.class') for n in names)} "
              f"bytes={path.stat().st_size}")


def scan_sods_jar(path: Path, poi: Path) -> None:
    """The SODS jar relies on the POI jar for the relocated StAX API (D244); report it as SODS_SHADED lines."""
    global failures
    live: list[str] = []
    dead: list[str] = []
    polymorphic: list[str] = []
    needed: set[str] = set()
    with zipfile.ZipFile(path) as jar, zipfile.ZipFile(poi) as poi_jar:
        names = jar.namelist()
        poi_names = set(poi_jar.namelist())
        for name in names:
            if not name.endswith(".class"):
                continue
            data = jar.read(name)
            if any(owner == "java/lang/invoke/MethodHandle" and member in ("invoke", "invokeExact")
                   for owner, member in method_refs(data)):
                polymorphic.append(name)
            constants = utf8_constants(data)
            if any(unrelocated(value) for value in constants):
                (live if live_reference(jar, name) else dead).append(name)
            for value in constants:
                start = value.find(RELOCATED_SLASH + "/")
                while start >= 0:
                    end = start + len(RELOCATED_SLASH) + 1
                    while end < len(value) and (value[end].isalnum() or value[end] in "_$/"):
                        end += 1
                    needed.add(value[start:end].rstrip("/"))
                    start = value.find(RELOCATED_SLASH + "/", end)
        missing = sorted(n for n in needed if f"{n}.class" not in poi_names)
        javax = [n for n in names if n.startswith("javax/")]
        overlap = sorted(n for n in names if n.endswith(".class") and n in poi_names)

        def line(check: str, ok: bool, detail: str) -> None:
            global failures
            failures += not ok
            print(f"SODS_SHADED|{check}|{'PASS' if ok else 'FAIL'}|{detail}")

        line("residual-class-references", not live, f"live={len(live)} dead-constants={len(dead)}" + (f" first={live[0]}" if live else ""))
        line("no-method-handle-invoke", not polymorphic, f"count={len(polymorphic)}")
        line("no-javax-classes", not javax, f"count={len(javax)}")
        line("relocated-stax-in-poi-jar", bool(needed) and not missing,
             f"referenced={len(needed)} missing={len(missing)}" + (f" first={missing[0]}" if missing else ""))
        line("no-class-in-both-jars", not overlap, f"count={len(overlap)}" + (f" first={overlap[0]}" if overlap else ""))
        duplicates = len(names) - len(set(names))
        line("no-duplicate-entries", duplicates == 0, f"count={duplicates}")
        print(f"SODS_SHADED|stats|entries={len(names)} classes={sum(n.endswith('.class') for n in names)} bytes={path.stat().st_size}")


def sods_jar() -> tuple[Path, str]:
    line = SODS_DIGEST.read_text(encoding="utf-8").strip() if SODS_DIGEST.is_file() else ""
    digest, _, name = line.partition("  ")
    return ROOT / "libs" / (name or "sods-shaded-missing.jar"), digest


def rebuild(project: str = ":poi-shaded") -> bool:
    gradlew = ROOT / ("gradlew.bat" if os.name == "nt" else "gradlew")
    result = subprocess.run([str(gradlew), "--no-daemon", "-q", f"{project}:shadowJar"], cwd=ROOT,
                            stdout=subprocess.PIPE, stderr=subprocess.STDOUT, text=True)
    if result.returncode != 0:
        print(result.stdout[-4000:], file=sys.stderr)
    return result.returncode == 0


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    parser.add_argument("--rebuild", action="store_true", help="rebuild the jar with Gradle and compare it")
    parser.add_argument("--jar", type=Path, default=JAR, help="jar to scan (default: the checked-in copy)")
    args = parser.parse_args()

    if not args.jar.is_file():
        report("jar-present", False, str(args.jar))
        return 1
    if args.jar == JAR:
        expected = DIGEST.read_text(encoding="utf-8").split()[0] if DIGEST.is_file() else ""
        actual = sha256(JAR)
        report("sha256-file", actual == expected, actual)
        if args.rebuild:
            built = rebuild() and BUILT.is_file()
            report("rebuild", built, str(BUILT.relative_to(ROOT)))
            if built:
                rebuilt = sha256(BUILT)
                report("rebuild-identical", rebuilt == expected, rebuilt)
    scan_jar(args.jar)
    if args.jar == JAR:
        sods, expected = sods_jar()
        if not sods.is_file():
            print(f"SODS_SHADED|jar-present|FAIL|{sods.name}")
            return 1
        actual = sha256(sods)
        print(f"SODS_SHADED|sha256-file|{'PASS' if actual == expected else 'FAIL'}|{actual}")
        globals()["failures"] += actual != expected
        if args.rebuild:
            built = ROOT / "sods-shaded" / "build" / "libs" / sods.name
            ok = rebuild(":sods-shaded") and built.is_file()
            print(f"SODS_SHADED|rebuild|{'PASS' if ok else 'FAIL'}|{built.relative_to(ROOT).as_posix()}")
            globals()["failures"] += not ok
            if ok:
                rebuilt = sha256(built)
                print(f"SODS_SHADED|rebuild-identical|{'PASS' if rebuilt == expected else 'FAIL'}|{rebuilt}")
                globals()["failures"] += rebuilt != expected
        scan_sods_jar(sods, JAR)
    return 0 if failures == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
