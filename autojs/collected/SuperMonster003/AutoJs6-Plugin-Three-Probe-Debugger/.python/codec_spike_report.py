# -*- coding: utf-8 -*-
"""Measure the DAP codec candidates of roadmap P0.3 (T14, Q30) and optionally run their round trip on one device.

The script builds the debug (no R8) and release (R8 full mode) APKs three times: without a codec (baseline), with
`-Pprobe.codecSpike=lsp4j` and with `-Pprobe.codecSpike=kotlinx`. For every APK it reports the file size, the dex size
and the dex method / class counts (method_ids and class_defs of every classes*.dex header), then the increase of each
codec over the baseline. With `--serial` it installs each release spike APK, starts the launcher entry, and reads the
one-line round trip summary that HomeActivity logs under the tag `ProbeCodecSpike` (counts and timings, never message
bodies), which proves the keep rules of the R8 build on a device. lsp4j 1.0.0 fails there on API 24 / 25 because its
service scanner calls `Method.getParameters()` (API 26); that FAIL is the expected evidence of roadmap Q30. A plugin that
was not installed before is uninstalled afterwards; an installed one is replaced by the release spike APK, so reinstall
the build you need afterwards.

Usage:
  py .python/codec_spike_report.py [--skip-build] [--serial emulator-5642] [--out <dir>]

Output: one line per APK with its numbers, one `DELTA` line per codec and build type, one `PASS` / `FAIL` line per device
run, then `RESULT PASS` or `RESULT FAIL` (exit code 1). Gradle output goes to `<out>/gradle-<variant>.log`.
"""

from __future__ import annotations

import argparse
import os
import shutil
import struct
import subprocess
import sys
import tempfile
import time
import zipfile
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
PACKAGE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger"
# The launcher alias enabled by default; `am start` cannot resolve an implicit LAUNCHER intent (no DEFAULT category).
LAUNCHER_COMPONENT = f"{PACKAGE}/.launcher.AdaptiveAutoIconAlias"
APK_PREFIX = "autojs6-plugin-three-probe-debugger-v"
VARIANTS = ("baseline", "lsp4j", "kotlinx")
BUILD_TYPES = ("debug", "release")
SPIKE_TAG = "ProbeCodecSpike"
GRADLE_FLAGS = (
    "-Pautojs.gradle.build.number.auto.increment.enabled=false",
    "-Pautojs.gradle.build.time.update.enabled=false",
    "--console=plain",
)


def gradle(variant: str, log: Path) -> bool:
    wrapper = ROOT / ("gradlew.bat" if os.name == "nt" else "gradlew")
    command = [str(wrapper), ":app:assembleDebug", ":app:assembleRelease", *GRADLE_FLAGS]
    if variant != "baseline":
        command.append(f"-Pprobe.codecSpike={variant}")
    with log.open("w", encoding="utf-8", errors="replace") as output:
        completed = subprocess.run(command, cwd=ROOT, stdout=output, stderr=subprocess.STDOUT, check=False)
    return completed.returncode == 0


def built_apk(variant: str, build_type: str) -> Path:
    suffix = "" if variant == "baseline" else f"-codec-{variant}"
    directory = ROOT / "app" / "build" / "outputs" / "apk" / build_type
    matches = [apk for apk in directory.glob(f"{APK_PREFIX}*.apk") if apk.stem.endswith(suffix) and (suffix or "-codec-" not in apk.stem)]
    if len(matches) != 1:
        raise SystemExit(f"expected one {build_type} APK for {variant} in {directory}, found {[apk.name for apk in matches]}")
    return matches[0]


def measure(apk: Path) -> dict[str, int]:
    numbers = {"apk": apk.stat().st_size, "dex": 0, "methods": 0, "classes": 0, "dexFiles": 0}
    with zipfile.ZipFile(apk) as archive:
        for info in archive.infolist():
            if info.filename.startswith("classes") and info.filename.endswith(".dex"):
                header = archive.read(info.filename)[:0x70]
                numbers["dex"] += info.file_size
                numbers["methods"] += struct.unpack_from("<I", header, 0x58)[0]
                numbers["classes"] += struct.unpack_from("<I", header, 0x60)[0]
                numbers["dexFiles"] += 1
    return numbers


def adb_executable() -> str:
    for variable in ("ANDROID_HOME", "ANDROID_SDK_ROOT"):
        sdk = os.environ.get(variable)
        if sdk:
            for name in ("adb.exe", "adb"):
                candidate = Path(sdk) / "platform-tools" / name
                if candidate.is_file():
                    return str(candidate)
    return shutil.which("adb") or "adb"


def adb(serial: str, *arguments: str, timeout: int = 120) -> subprocess.CompletedProcess[str]:
    return subprocess.run([adb_executable(), "-s", serial, *arguments], capture_output=True, text=True, encoding="utf-8",
                          errors="replace", timeout=timeout, check=False)


def device_run(serial: str, variant: str, apk: Path) -> tuple[bool, str]:
    installed = adb(serial, "install", "-r", "-t", str(apk), timeout=300)
    if "Success" not in installed.stdout:
        return False, f"install failed: {(installed.stdout + installed.stderr).strip()[-200:]}"
    adb(serial, "shell", "am", "force-stop", PACKAGE)
    adb(serial, "shell", "am", "start", "-W", "-n", LAUNCHER_COMPONENT)
    deadline = time.monotonic() + 60
    while time.monotonic() < deadline:
        pid = adb(serial, "shell", "pidof", PACKAGE).stdout.strip().split(" ")[0]
        if pid:
            lines = adb(serial, "logcat", "-d", f"--pid={pid}", "-s", f"{SPIKE_TAG}:I").stdout.splitlines()
            summary = next((line.split(f"{SPIKE_TAG}: ", 1)[-1] for line in reversed(lines) if f"codec={variant}" in line), None)
            if summary:
                adb(serial, "shell", "am", "force-stop", PACKAGE)
                return " result=PASS " in f" {summary} ", summary
        time.sleep(1)
    adb(serial, "shell", "am", "force-stop", PACKAGE)
    return False, "no ProbeCodecSpike summary within 60 s"


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__.splitlines()[0])
    parser.add_argument("--skip-build", action="store_true", help="measure the APKs in --out from an earlier run")
    parser.add_argument("--serial", help="adb serial of the one device to run the release spike APKs on")
    parser.add_argument("--out", type=Path, help="directory for the APK copies and Gradle logs (default: a temporary directory)")
    arguments = parser.parse_args()
    out = arguments.out or Path(tempfile.mkdtemp(prefix="probe-codec-spike-"))
    out.mkdir(parents=True, exist_ok=True)
    print(f"OUT {out}")

    failed = False
    copies: dict[tuple[str, str], Path] = {}
    for variant in VARIANTS:
        if not arguments.skip_build:
            if not gradle(variant, out / f"gradle-{variant}.log"):
                print(f"FAIL build {variant}: see {out / f'gradle-{variant}.log'}")
                return 1
            for build_type in BUILD_TYPES:
                copy = out / f"{variant}-{build_type}.apk"
                shutil.copyfile(built_apk(variant, build_type), copy)
        for build_type in BUILD_TYPES:
            copies[(variant, build_type)] = out / f"{variant}-{build_type}.apk"

    numbers = {key: measure(path) for key, path in copies.items()}
    for (variant, build_type), value in numbers.items():
        print(f"APK {variant:8} {build_type:7} apk={value['apk']} dex={value['dex']} methods={value['methods']} "
              f"classes={value['classes']} dexFiles={value['dexFiles']}")
    for variant in VARIANTS[1:]:
        for build_type in BUILD_TYPES:
            codec, base = numbers[(variant, build_type)], numbers[("baseline", build_type)]
            print(f"DELTA {variant:8} {build_type:7} apk=+{codec['apk'] - base['apk']} dex=+{codec['dex'] - base['dex']} "
                  f"methods=+{codec['methods'] - base['methods']} classes=+{codec['classes'] - base['classes']}")

    if arguments.serial:
        installed_before = PACKAGE in adb(arguments.serial, "shell", "pm", "path", PACKAGE).stdout
        for variant in VARIANTS[1:]:
            passed, summary = device_run(arguments.serial, variant, copies[(variant, "release")])
            failed |= not passed
            print(f"{'PASS' if passed else 'FAIL'} device {variant} release: {summary}")
        if not installed_before:
            adb(arguments.serial, "uninstall", PACKAGE)

    print(f"RESULT {'FAIL' if failed else 'PASS'}")
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
