# -*- coding: utf-8 -*-
"""Runs the instrumented tests of 3-Tally Sheet on one device and prints a short result per test class.

Usage:
  py -3.12 -I .python/device_instrumented_check.py -s SERIAL [--class NAME[,NAME...]] [--install] [--keep-plugin]

--class takes simple class names (ViewerEditDeviceTest), fully qualified names or Class#method; without it the whole
suite runs. Tests that need an instrumentation argument (the manual and large file generators) skip themselves.
--install installs the debug APK and the test APK from app/build/outputs (build them first: assembleDebug
assembleDebugAndroidTest); without it both must be installed already. The test package is always uninstalled at the end;
the plugin too when --install installed it on a device that did not have it, unless --keep-plugin is given. Nothing taps
the screen or answers a dialog. A device behind a remote adb server is reached with the environment variable
ADB_SERVER_SOCKET.

Output: PASS / FAIL per class with the counts (and the first line of each failure), the total, then RESULT PASS or
RESULT FAIL (exit code 1).

zh-CN: 在一台设备上运行 3-Tally Sheet 的仪器测试, 每个测试类输出一行结果. --class 接受简单类名 (ViewerEditDeviceTest), 全限定名或
Class#method; 不给时运行全套. 需要仪器参数的测试 (手测与大文件生成器) 会自行跳过. --install 从 app/build/outputs 安装 debug 包与测试包
(先构建: assembleDebug assembleDebugAndroidTest); 不给时两者须已安装. 测试包总在结束时卸载; 插件在 --install 为原本没有它的设备安装时也卸载,
除非给出 --keep-plugin. 不点按屏幕, 不应答对话框. 经远程 adb 服务器连接的设备用环境变量 ADB_SERVER_SOCKET. 输出每个类的 PASS / FAIL
与计数 (失败时附每项失败的第一行), 合计, 最后是 RESULT PASS 或 RESULT FAIL (退出码 1).
"""

from __future__ import annotations

import argparse
import re
import subprocess
import sys
from collections import defaultdict
from pathlib import Path

PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
TEST_PACKAGE = PLUGIN + ".test"
RUNNER = TEST_PACKAGE + "/androidx.test.runner.AndroidJUnitRunner"
ROOT = Path(__file__).resolve().parent.parent
DEBUG_APK = ROOT / "app/build/outputs/apk/debug"
TEST_APK = ROOT / "app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk"
SOURCES = ROOT / "app/src/androidTest/java"

results: list[str] = []


def report(status: str, name: str, detail: str = "") -> None:
    results.append(status)
    print(f"{status} {name}" + (f": {detail}" if detail else ""), flush=True)


def adb(serial: str, *args: str, timeout: float = 600) -> str:
    done = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    return (done.stdout + done.stderr).strip()


def installed(serial: str, package: str) -> bool:
    return f"package:{package}" in adb(serial, "shell", "pm", "list", "packages", package).split()


def qualify(name: str) -> str:
    """Turns a simple class name into the fully qualified one by looking for its source file. zh-CN: 按源文件把简单类名补成全限定名."""
    if "." in name.split("#")[0]:
        return name
    simple, _, method = name.partition("#")
    found = sorted(SOURCES.rglob(f"{simple}.kt"))
    if len(found) != 1:
        raise SystemExit(f"FAIL class: {simple} matches {len(found)} source files")
    qualified = ".".join(found[0].relative_to(SOURCES).with_suffix("").parts)
    return qualified + (f"#{method}" if method else "")


def parse(output: str) -> tuple[dict[str, list[int]], list[str], str | None]:
    """Counts [passed, failed, skipped] per class from `am instrument -r`. zh-CN: 从 `am instrument -r` 的输出按类统计 [通过, 失败, 跳过]."""
    counts: dict[str, list[int]] = defaultdict(lambda: [0, 0, 0])
    failures: list[str] = []
    status: dict[str, str] = {}
    pieces = re.split(r"^INSTRUMENTATION_STATUS_CODE: (-?\d+)\s*$", output, flags=re.M)
    for i in range(0, len(pieces) - 1, 2):
        body, code = pieces[i], int(pieces[i + 1])
        for key in ("class", "test", "stack"):
            match = re.search(rf"^INSTRUMENTATION_STATUS: {key}=(.*)$", body, re.M)
            if match:
                status[key] = match.group(1).strip()
        if code == 1:
            continue
        name = status.get("class", "?").rsplit(".", 1)[-1]
        if code == 0:
            counts[name][0] += 1
        elif code in (-3, -4):
            counts[name][2] += 1
        else:
            counts[name][1] += 1
            stack = re.search(r"^INSTRUMENTATION_STATUS: stack=(.*)$", body, re.M)
            failures.append(f"{name}#{status.get('test', '?')}: {(stack.group(1) if stack else '?').strip()[:240]}")
        status = {}
    crash = None
    if re.search(r"^INSTRUMENTATION_RESULT: shortMsg=", output, re.M) or "Process crashed" in output:
        crash = (re.findall(r"^INSTRUMENTATION_RESULT: (?:shortMsg|longMsg)=(.*)$", output, re.M) or ["process crashed"])[0][:240]
    return counts, failures, crash


def main() -> int:
    parser = argparse.ArgumentParser(description="3-Tally Sheet instrumented tests on one device")
    parser.add_argument("-s", "--serial", required=True)
    parser.add_argument("--class", dest="classes", default="")
    parser.add_argument("--install", action="store_true")
    parser.add_argument("--keep-plugin", action="store_true")
    args = parser.parse_args()
    serial = args.serial
    print(f"INFO device {adb(serial, 'shell', 'getprop', 'ro.product.model')} API {adb(serial, 'shell', 'getprop', 'ro.build.version.sdk')}", flush=True)
    had_plugin = installed(serial, PLUGIN)
    if args.install:
        apks = sorted(DEBUG_APK.glob("*.apk"))
        if len(apks) != 1 or not TEST_APK.exists():
            report("FAIL", "install", "build the debug and test APKs first (assembleDebug assembleDebugAndroidTest)")
            print("RESULT FAIL")
            return 1
        for apk in (apks[0], TEST_APK):
            out = adb(serial, "install", "-r", "-t", str(apk))
            if "Success" not in out:
                report("FAIL", f"install {apk.name}", out[-200:])
                print("RESULT FAIL")
                return 1
        report("PASS", "install", apks[0].name)
    if not installed(serial, PLUGIN) or not installed(serial, TEST_PACKAGE):
        report("FAIL", "installed", "the plugin and its test package must be installed (or pass --install)")
        print("RESULT FAIL")
        return 1
    command = ["shell", "am", "instrument", "-w", "-r"]
    if args.classes:
        command += ["-e", "class", ",".join(qualify(name.strip()) for name in args.classes.split(",") if name.strip())]
    try:
        output = adb(serial, *command, RUNNER, timeout=3600)
    finally:
        adb(serial, "uninstall", TEST_PACKAGE)
        if args.install and not had_plugin and not args.keep_plugin:
            adb(serial, "uninstall", PLUGIN)
    counts, failures, crash = parse(output)
    for name in sorted(counts):
        passed, failed, skipped = counts[name]
        report("FAIL" if failed else "PASS", name, f"{passed} passed, {failed} failed, {skipped} skipped")
    for failure in failures:
        print(f"  {failure}", flush=True)
    if crash:
        report("FAIL", "run", crash)
    summary = re.search(r"^(OK \(\d+ tests?\)|Tests run: \d+,\s+Failures: \d+)", output, re.M)
    total = [sum(column) for column in zip(*counts.values())] if counts else [0, 0, 0]
    report("PASS" if summary and summary.group(1).startswith("OK") else "FAIL", "total",
           f"{total[0]} passed, {total[1]} failed, {total[2]} skipped ({summary.group(1) if summary else 'no summary line'})")
    failed = "FAIL" in results
    print("RESULT " + ("FAIL" if failed else "PASS"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
