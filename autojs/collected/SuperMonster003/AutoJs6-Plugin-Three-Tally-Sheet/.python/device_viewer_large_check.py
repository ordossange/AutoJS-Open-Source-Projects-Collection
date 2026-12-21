# -*- coding: utf-8 -*-
"""Measures the 3-Tally Sheet viewer on large files on a device (roadmap P3.1, D38, D95, appendix D Q3).

Usage:
  py -3.12 -I .python/device_viewer_large_check.py -s SERIAL [--cases xlsx-200k,xlsx-1m,full-1m,csv-100mb,ods-1m,ods-stream-1m] [--install]
                                                   [--keep-plugin]

Runs ViewerLargeFileDeviceTest case by case (a crash or an out of memory in one case does not hide the others) with the
instrumentation argument tallyLargeFiles=true. The test generates the files on the device (a 200,000 and a 1,000,000
cell workbook, a 100 MB csv), opens each in the viewer, scrolls it with injected flings, jumps to the last row and
flings back, and writes the numbers to files/large-check/<case>.json in the plugin's external files directory; full-1m
loads the 1,000,000 cell workbook whole through BookOpener with mode full (the editor's load, P3.2); ods-1m opens a
1,000,000 cell ods in the viewer the same way (beyond the ods full-load limit, so it is paged, P7.4) and ods-stream-1m
reads it to the end through the streaming reader with a Java heap peak of at most 96 MB. The script also
looks for am_anr / am_crash events of the plugin in the events log of the run.

--install installs the debug APK and the test APK from app/build/outputs (build them first: assembleDebug
assembleDebugAndroidTest); without it both must be installed already. The test package is always uninstalled at the
end; the plugin too when --install installed it on a device that did not have it, unless --keep-plugin is given. The
screen must be on and unlocked (the script checks and stops otherwise; it never wakes or unlocks the device and never
taps). A device behind a remote adb server is reached with the environment variable ADB_SERVER_SOCKET.

Output: PASS / FAIL per case with the key values (open time, chosen source, jump time, worst main thread and input
delays, peak PSS, Java heap and native heap), then RESULT PASS or RESULT FAIL (exit code 1).

zh-CN: 在设备上测量 3-Tally Sheet 查看器打开大文件的表现 (路线图 P3.1, D38, D95, 附录 D Q3). 带仪器参数 tallyLargeFiles=true 逐个运行
ViewerLargeFileDeviceTest 的用例 (某个用例崩溃或内存不足不会掩盖其他用例). 测试在设备上生成文件 (20 万与 100 万单元格的工作簿, 100 MB 的
csv), 逐个在查看器中打开, 以注入的快速滑动滚动, 跳到最后一行再滑回, 并把数值写到插件外部文件目录的 files/large-check/<用例>.json;
full-1m 以 full 模式经 BookOpener 整载 100 万单元格的工作簿 (编辑器的载入, P3.2); ods-1m 同样在查看器中打开 100 万单元格的 ods (超出 ods
整载上限, 因此分页显示, P7.4), ods-stream-1m 经流式读取器把它读到末尾, Java 堆峰值不超过 96 MB. 脚本还在本次运行的 events 日志里查找插件的 am_anr /
am_crash. --install 从 app/build/outputs 安装 debug 包与测试包 (先构建: assembleDebug assembleDebugAndroidTest); 不给时两者须已安装.
测试包总在结束时卸载; 插件在 --install 为原本没有它的设备安装时也卸载, 除非给出 --keep-plugin. 屏幕须亮着且已解锁 (脚本检查, 否则停止;
从不唤醒或解锁设备, 从不点按). 经远程 adb 服务器连接的设备用环境变量 ADB_SERVER_SOCKET. 输出每个用例的 PASS / FAIL 与关键数值 (打开耗时,
选用的来源, 跳转耗时, 主线程与输入的最大延迟, PSS, Java 堆与原生堆峰值), 最后是 RESULT PASS 或 RESULT FAIL (退出码 1).
"""

from __future__ import annotations

import argparse
import json
import re
import subprocess
import sys
from pathlib import Path

PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
TEST_PACKAGE = PLUGIN + ".test"
RUNNER = TEST_PACKAGE + "/androidx.test.runner.AndroidJUnitRunner"
TEST_CLASS = PLUGIN + ".viewer.ViewerLargeFileDeviceTest"
REMOTE = f"/sdcard/Android/data/{PLUGIN}/files/large-check"
CASES = {
    "xlsx-200k": "workbookOf200kCells",
    "xlsx-1m": "workbookOf1mCells",
    "full-1m": "fullLoadOf1mCells",
    "csv-100mb": "csvOf100Mb",
    "ods-1m": "odsOf1mCells",
    "ods-stream-1m": "streamOfOds1mCells",
}
ROOT = Path(__file__).resolve().parent.parent
DEBUG_APK = ROOT / "app/build/outputs/apk/debug"
TEST_APK = ROOT / "app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk"


def adb(serial: str, *args: str, timeout: float = 120, check: bool = True) -> str:
    result = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    if check and result.returncode != 0:
        raise RuntimeError(f"adb {' '.join(args[:3])} failed: {(result.stderr or result.stdout).strip()[:200]}")
    return result.stdout


def shell(serial: str, command: str, timeout: float = 120, check: bool = True) -> str:
    return adb(serial, "shell", command, timeout=timeout, check=check)


def installed(serial: str, package: str) -> bool:
    return f"package:{package}" in shell(serial, f"pm list packages {package}", check=False).split()


def screen_ready(serial: str) -> str | None:
    power = shell(serial, "dumpsys power", check=False)
    if "mWakefulness=Awake" not in power:
        return "the screen is off"
    window = shell(serial, "dumpsys window", check=False)
    if re.search(r"mShowingLockscreen=true|KeyguardServiceDelegate[\s\S]{0,400}?showing=true", window):
        return "the lock screen is showing"
    return None


def mb(kb: int | float | None) -> str:
    return "-" if kb is None else f"{kb / 1024:.0f} MB"


def run_case(serial: str, case: str) -> tuple[bool, dict | None, str]:
    method = CASES[case]
    shell(serial, f"rm -f {REMOTE}/{case}.json", check=False)
    output = adb(serial, "shell", "am", "instrument", "-w", "-r", "-e", "tallyLargeFiles", "true", "-e", "class", f"{TEST_CLASS}#{method}", RUNNER,
                 timeout=1800, check=False)
    ok = bool(re.search(r"^OK \(1 test\)", output, re.M))
    detail = ""
    if not ok:
        stack = re.search(r"INSTRUMENTATION_STATUS: stack=(.+)", output)
        crashed = re.search(r"INSTRUMENTATION_RESULT: shortMsg=(.+)", output)
        detail = (stack.group(1) if stack else crashed.group(1) if crashed else output.strip().splitlines()[-1:] and output.strip().splitlines()[-1])[:300]
    text = shell(serial, f"cat {REMOTE}/{case}.json", check=False).strip()
    report = None
    if text.startswith("{"):
        try:
            report = json.loads(text)
        except json.JSONDecodeError:
            report = None
    return ok, report, detail


def describe(report: dict | None) -> str:
    if not report:
        return "no report"
    parts = [f"file {report.get('bytes', 0) / 1048576:.1f} MiB"]
    if "estimatedCells" in report:
        parts.append(f"estimate {report['estimatedCells']} cells")
    if "fullLoadCells" in report:
        parts.append(f"viewer full load up to {report['fullLoadCells']} cells")
    if "openMs" in report:
        parts.append(f"open {report['openMs']} ms")
    if "source" in report:
        parts.append(f"source {report['source']}")
    if "loaded" in report:
        parts.append(f"loaded {report['loaded']}")
    if "readMs" in report:
        parts.append(f"read {report.get('readCells')} cells to row {report.get('lastRow')} in {report['readMs']} ms")
    if "failure" in report:
        parts.append(f"failure {report['failure']}")
    if "beyondMs" in report:
        reached = "reached" if report.get("beyondReached") else "answered no such row"
        parts.append(f"jump beyond the last row {report['beyondMs']} ms ({reached})")
    if "jumpMs" in report:
        parts.append(f"jump to row {report.get('jumpRow')} {report['jumpMs']} ms")
    if report.get("truncated"):
        parts.append(f"truncated at {report.get('shownRows')} of {report.get('rows')} rows")
    if "mainLagMaxMs" in report:
        parts.append(f"main lag max {report['mainLagMaxMs']} ms")
    if "inputMaxMs" in report:
        parts.append(f"input max {report['inputMaxMs']} ms over {report.get('events')} events")
    parts.append(f"PSS {mb(report.get('pssBaselineKb'))} -> peak {mb(report.get('pssPeakKb'))}")
    parts.append(f"Java peak {mb(report.get('javaPeakKb'))} of {mb(report.get('javaMaxKb'))}")
    parts.append(f"native peak {mb(report.get('nativePeakKb'))}")
    return ", ".join(parts)


def main() -> int:
    parser = argparse.ArgumentParser(description="3-Tally Sheet viewer large file check (P3.1, Q3)")
    parser.add_argument("-s", "--serial", required=True)
    parser.add_argument("--cases", default=",".join(CASES))
    parser.add_argument("--install", action="store_true")
    parser.add_argument("--keep-plugin", action="store_true")
    args = parser.parse_args()
    serial = args.serial
    cases = [c.strip() for c in args.cases.split(",") if c.strip()]
    unknown = [c for c in cases if c not in CASES]
    if unknown:
        parser.error(f"unknown cases: {', '.join(unknown)}")

    model = shell(serial, "getprop ro.product.model").strip()
    api = shell(serial, "getprop ro.build.version.sdk").strip()
    growth = shell(serial, 'getprop dalvik.vm.heapgrowthlimit').strip()
    print(f"INFO device {model} API {api}, heap growth limit {growth}, large heap {shell(serial, 'getprop dalvik.vm.heapsize').strip()}")
    blocked = screen_ready(serial)
    if blocked:
        print(f"FAIL {blocked}: ask the maintainer to turn the screen on and unlock it")
        print("RESULT FAIL")
        return 1

    had_plugin = installed(serial, PLUGIN)
    if args.install:
        apks = sorted(DEBUG_APK.glob("*.apk"))
        if len(apks) != 1 or not TEST_APK.exists():
            print("FAIL build the debug and test APKs first (assembleDebug assembleDebugAndroidTest)")
            print("RESULT FAIL")
            return 1
        adb(serial, "install", "-r", "-t", str(apks[0]), timeout=600)
        adb(serial, "install", "-r", "-t", str(TEST_APK), timeout=600)
    elif not had_plugin or not installed(serial, TEST_PACKAGE):
        print("FAIL the plugin and its test package must be installed (or pass --install)")
        print("RESULT FAIL")
        return 1

    started = shell(serial, "date '+%m-%d %H:%M:%S.000'").strip()
    failed = False
    try:
        for case in cases:
            ok, report, detail = run_case(serial, case)
            failed |= not ok
            print(f"{'PASS' if ok else 'FAIL'} {case}: {describe(report)}" + ("" if ok else f"; {detail}"))
        events = shell(serial, f"logcat -b events -d -t '{started}'", timeout=60, check=False)
        hits = [line for line in events.splitlines() if ("am_anr" in line or "am_crash" in line) and PLUGIN in line]
        if hits:
            failed = True
            print(f"FAIL events: {len(hits)} am_anr / am_crash of the plugin, first: {hits[0].strip()[:200]}")
        else:
            print("PASS events: no am_anr / am_crash of the plugin during the run")
    finally:
        shell(serial, f"rm -rf {REMOTE}", check=False)
        adb(serial, "uninstall", TEST_PACKAGE, check=False)
        if args.install and not had_plugin and not args.keep_plugin:
            adb(serial, "uninstall", PLUGIN, check=False)
            print("INFO the plugin was not installed before; uninstalled it")
    print("RESULT " + ("FAIL" if failed else "PASS"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
