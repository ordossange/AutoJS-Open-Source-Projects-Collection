#!/usr/bin/env python3
"""Run the POI spike of roadmap P0.1 on one device or emulator.

Builds are not started here: run `gradlew -PtallySpike :app:assembleSpikeDebug :app:assembleSpikeRelease
:app:assembleRelease` first. The script installs the spike APK of the chosen variant (application id suffix `.spike`),
starts the spike screen in a fresh process, waits for the `TALLY_SPIKE|DONE` line in logcat, prints one line per item
(PASS / FAIL / INFO with the key numbers) and uninstalls the spike package again. With --size it also prints the
release APK size and the increment of the spike release build over it. --only runs just the named items (comma-separated).
--pull DIR copies the files the spike wrote for the external check (`getExternalFilesDir("spike-out")`, roadmap P6.2 /
P6.3) into DIR before the package is uninstalled.

Usage:
    py .python/run_poi_spike.py --serial emulator-5642 --variant spikeRelease [--keep] [--timeout 900] [--only pluginCrypto]
        [--pull out/spike-api33-release]
    py .python/run_poi_spike.py --size

Exit code 0 when the run reached DONE without a failed item.

zh-CN: 在一台设备或模拟器上运行路线图 P0.1 的 POI spike. 本脚本不构建: 先运行 `gradlew -PtallySpike :app:assembleSpikeDebug
:app:assembleSpikeRelease :app:assembleRelease`. 脚本安装所选变体的 spike APK (应用 ID 后缀 `.spike`), 在新进程中启动 spike 界面,
等待 logcat 中的 `TALLY_SPIKE|DONE` 行, 每项输出一行 (PASS / FAIL / INFO 与关键数值), 然后卸载 spike 包. 带 --size 时还输出 release
APK 体积以及 spike release 构建相对它的增量. --only 只运行列出的条目 (逗号分隔). --pull DIR 在卸载之前把
spike 为外部核对写出的文件 (`getExternalFilesDir("spike-out")`, 路线图 P6.2 / P6.3) 复制到 DIR. 到达 DONE 且没有失败项时退出码为 0.
"""

from __future__ import annotations

import argparse
import shutil
import subprocess
import sys
import threading
import time
from pathlib import Path

ROOT = Path(__file__).resolve().parent.parent
APPLICATION_ID = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
SPIKE_PACKAGE = f"{APPLICATION_ID}.spike"
SPIKE_ACTIVITY = f"{SPIKE_PACKAGE}/{APPLICATION_ID}.spike.SpikeActivity"
MARKER = "TALLY_SPIKE|"


def apk(variant: str) -> Path:
    candidates = sorted((ROOT / "app" / "build" / "outputs" / "apk" / variant).glob("*.apk"))
    if len(candidates) != 1:
        raise SystemExit(f"FAIL apk: expected one APK for {variant}, found {len(candidates)}")
    return candidates[0]


def adb(serial: str, *args: str, check: bool = True, timeout: int = 300) -> str:
    result = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8",
                            errors="replace", timeout=timeout)
    if check and result.returncode != 0:
        raise SystemExit(f"FAIL adb {' '.join(args[:2])}: {(result.stderr or result.stdout).strip()[:300]}")
    return result.stdout


class SpikeLog:
    """Streams the TALLY_SPIKE tag while the spike runs.

    A final `logcat -d` loses the first items on API 24, whose small main buffer wraps during the run of a debug build.
    zh-CN: 运行期间持续读取 TALLY_SPIKE 标签. 运行结束后再 `logcat -d` 会丢掉前面的条目: API 24 的 main 缓冲区较小, debug 包运行
    期间就会回卷.
    """

    def __init__(self, serial: str) -> None:
        self.lines: list[str] = []
        self._lock = threading.Lock()
        self._process = subprocess.Popen(["adb", "-s", serial, "logcat", "-v", "raw", "-s", "TALLY_SPIKE:I"],
                                         stdout=subprocess.PIPE, stderr=subprocess.DEVNULL, text=True,
                                         encoding="utf-8", errors="replace")
        threading.Thread(target=self._read, daemon=True).start()

    def _read(self) -> None:
        assert self._process.stdout is not None
        for raw in self._process.stdout:
            line = raw.strip()
            if MARKER in line:
                with self._lock:
                    self.lines.append(line[line.index(MARKER):])

    def snapshot(self) -> list[str]:
        with self._lock:
            return list(self.lines)

    def close(self) -> None:
        self._process.terminate()
        try:
            self._process.wait(timeout=10)
        except subprocess.TimeoutExpired:
            self._process.kill()


def run(serial: str, variant: str, timeout: int, keep: bool, only: str | None = None, pull: Path | None = None) -> int:
    package = apk(variant)
    sdk = adb(serial, "shell", "getprop", "ro.build.version.sdk").strip()
    print(f"INFO device: {serial} api={sdk} variant={variant} apk={package.name} bytes={package.stat().st_size}")
    adb(serial, "install", "-r", "-t", str(package))
    try:
        adb(serial, "shell", "am", "force-stop", SPIKE_PACKAGE)
        adb(serial, "logcat", "-c", check=False)
        log = SpikeLog(serial)
        try:
            extras = ["-e", "only", only] if only else []
            adb(serial, "shell", "am", "start", "-W", "-n", SPIKE_ACTIVITY, *extras)
            deadline = time.monotonic() + timeout
            lines: list[str] = []
            while time.monotonic() < deadline:
                lines = log.snapshot()
                if any(line.startswith(MARKER + "DONE") for line in lines):
                    break
                if not adb(serial, "shell", "pidof", SPIKE_PACKAGE, check=False).strip():
                    time.sleep(2)
                    lines = log.snapshot()
                    if not any(line.startswith(MARKER + "DONE") for line in lines):
                        crash = adb(serial, "logcat", "-d", "-b", "crash", check=False).strip().splitlines()
                        print(f"FAIL process: spike process died; crash buffer tail: {' / '.join(crash[-6:])[:600]}")
                        break
                time.sleep(3)
        finally:
            log.close()
        failed = 0
        done = False
        for line in lines:
            parts = line.split("|", 4)
            if parts[1] == "START":
                continue
            if parts[1] == "DONE":
                done = True
                print(f"INFO done: {' '.join(parts[2:])}")
                continue
            name, status, ms, detail = (parts + ["", "", "", ""])[1:5]
            failed += status == "FAIL"
            print(f"{status} {name}: {ms} ms, {detail}")
        if pull is not None:
            failed += not pull_outputs(serial, pull)
        if not done:
            print(f"FAIL done: no DONE line within {timeout} s")
            return 1
        return 1 if failed else 0
    finally:
        if not keep:
            adb(serial, "uninstall", SPIKE_PACKAGE, check=False)


def pull_outputs(serial: str, target: Path) -> bool:
    """Copies spike-out of the spike package into target (replaced as a whole)."""
    remote = f"/sdcard/Android/data/{SPIKE_PACKAGE}/files/spike-out"
    listing = adb(serial, "shell", "ls", remote, check=False).split()
    if not listing or "No such file" in " ".join(listing):
        print(f"FAIL pull: nothing under {remote}")
        return False
    if target.exists():
        shutil.rmtree(target)
    target.mkdir(parents=True)
    for name in listing:
        adb(serial, "pull", f"{remote}/{name}", str(target / name))
    files = sorted(p for p in target.iterdir() if p.is_file())
    print(f"INFO pull: {len(files)} files, {sum(p.stat().st_size for p in files)} bytes -> {target}")
    return True


def size() -> int:
    release = apk("release").stat().st_size
    spike = apk("spikeRelease").stat().st_size
    print(f"INFO size: release={release} bytes ({release / 1048576:.2f} MiB), spikeRelease={spike} bytes "
          f"({spike / 1048576:.2f} MiB), spike screen overhead={spike - release} bytes")
    return 0


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__.split("\n", 1)[0])
    parser.add_argument("--serial", help="adb serial of the device or emulator")
    parser.add_argument("--variant", default="spikeRelease", choices=("spikeDebug", "spikeRelease"))
    parser.add_argument("--timeout", type=int, default=900, help="seconds to wait for the DONE line")
    parser.add_argument("--keep", action="store_true", help="leave the spike package installed")
    parser.add_argument("--size", action="store_true", help="print APK sizes instead of running")
    parser.add_argument("--only", help="comma-separated item names to run (for example pluginCrypto)")
    parser.add_argument("--pull", type=Path, help="directory that receives the files of spike-out (replaced)")
    args = parser.parse_args()
    if args.size:
        return size()
    if not args.serial:
        parser.error("--serial is required unless --size is given")
    return run(args.serial, args.variant, args.timeout, args.keep, args.only, args.pull)


if __name__ == "__main__":
    sys.exit(main())
