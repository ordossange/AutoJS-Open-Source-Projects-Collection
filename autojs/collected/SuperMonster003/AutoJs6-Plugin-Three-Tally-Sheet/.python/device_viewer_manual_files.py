# -*- coding: utf-8 -*-
"""Prepares the manual viewer test of 3-Tally Sheet on a device (roadmap P3.1, E4) and opens its files in the viewer.

Usage:
  py -3.12 -I .python/device_viewer_manual_files.py -s SERIAL prepare [--install]
  py -3.12 -I .python/device_viewer_manual_files.py -s SERIAL open NAME
  py -3.12 -I .python/device_viewer_manual_files.py -s SERIAL clean [--uninstall]

prepare runs ViewerManualTestFiles with the instrumentation argument tallyManualFiles=true, which writes orders.xlsx,
locked.xlsx (password open), text.csv, large-1m.xlsx and paged.csv into the directory manual-test of the plugin's external
files, then uninstalls the test package (the files stay with the plugin) and copies the files to Download/3-Tally-E4, where
the maintainer opens them from the system Files app (a VIEW intent with a content:// uri). --install first installs the
debug APK and the test APK from app/build/outputs (build them first: assembleDebug assembleDebugAndroidTest); without it
the plugin and the test package must be installed already.

open NAME starts the viewer on one of those files with a VIEW intent (file:// in the plugin's own external files, read
without a storage permission). This only launches the activity; the maintainer does the test on the device.

clean removes the directory manual-test and Download/3-Tally-E4; --uninstall also uninstalls the plugin (when the device did not have it before).

Nothing taps the screen or answers a dialog. Output: PASS / FAIL with the key values, then RESULT PASS or RESULT FAIL
(exit code 1). A device behind a remote adb server is reached with the environment variable ADB_SERVER_SOCKET.

zh-CN: 在设备上准备 3-Tally Sheet 查看器手测 (路线图 P3.1, E4) 并在查看器中打开手测文件. prepare 带仪器参数 tallyManualFiles=true 运行
ViewerManualTestFiles, 把 orders.xlsx, locked.xlsx (密码 open), text.csv, large-1m.xlsx 与 paged.csv 写到插件外部文件目录的 manual-test 下,
然后卸载测试包 (文件留在插件目录), 并把文件复制到 Download/3-Tally-E4, 维护者从系统 "文件" 应用打开 (content:// 的 VIEW intent). --install 先从 app/build/outputs 安装 debug 包与测试包 (先构建: assembleDebug assembleDebugAndroidTest);
不给时插件与测试包须已安装. open NAME 以 VIEW intent 在查看器中打开其中一个文件 (插件自己外部文件目录里的 file://, 不需要存储权限读取);
只启动 Activity, 手测由维护者在设备上操作. clean 删除 manual-test 与 Download/3-Tally-E4; --uninstall 同时卸载插件 (设备原本没有它时). 不点按屏幕, 不应答
对话框. 输出 PASS / FAIL 与关键数值, 最后是 RESULT PASS 或 RESULT FAIL (退出码 1). 经远程 adb 服务器连接的设备用环境变量 ADB_SERVER_SOCKET.
"""

from __future__ import annotations

import argparse
import re
import subprocess
import sys
from pathlib import Path

PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
TEST_PACKAGE = PLUGIN + ".test"
RUNNER = TEST_PACKAGE + "/androidx.test.runner.AndroidJUnitRunner"
TEST = PLUGIN + ".viewer.ViewerManualTestFiles#writeManualTestFiles"
VIEWER = PLUGIN + "/.viewer.ThreeTallySheetViewerActivity"
REMOTE = f"/sdcard/Android/data/{PLUGIN}/files/manual-test"
SHARED = "/sdcard/Download/3-Tally-E4"
FILES = {
    "orders.xlsx": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    "locked.xlsx": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    "text.csv": "text/csv",
    "large-1m.xlsx": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    "paged.csv": "text/csv",
}
ROOT = Path(__file__).resolve().parent.parent
DEBUG_APK = ROOT / "app/build/outputs/apk/debug"
TEST_APK = ROOT / "app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk"
MARKER = "/data/local/tmp/tally-manual-installed-plugin"

results: list[str] = []


def report(status: str, name: str, detail: str = "") -> None:
    results.append(status)
    print(f"{status} {name}" + (f": {detail}" if detail else ""), flush=True)


def adb(serial: str, *args: str, timeout: float = 600) -> str:
    done = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
    return (done.stdout + done.stderr).strip()


def installed(serial: str, package: str) -> bool:
    return f"package:{package}" in adb(serial, "shell", "pm", "list", "packages", package).split()


def prepare(serial: str, install: bool) -> None:
    if install:
        apks = sorted(DEBUG_APK.glob("*.apk"))
        if len(apks) != 1 or not TEST_APK.exists():
            report("FAIL", "install", "build the debug and test APKs first (assembleDebug assembleDebugAndroidTest)")
            return
        if not installed(serial, PLUGIN):
            adb(serial, "shell", "touch", MARKER)
        for apk in (apks[0], TEST_APK):
            out = adb(serial, "install", "-r", "-t", str(apk))
            if "Success" not in out:
                report("FAIL", f"install {apk.name}", out[-200:])
                return
        report("PASS", "install", apks[0].name)
    if not installed(serial, PLUGIN) or not installed(serial, TEST_PACKAGE):
        report("FAIL", "installed", "the plugin and its test package must be installed (or pass --install)")
        return
    try:
        out = adb(serial, "shell", "am", "instrument", "-w", "-r", "-e", "tallyManualFiles", "true", "-e", "class", TEST, RUNNER, timeout=1200)
        ok = bool(re.search(r"^OK \(1 test\)", out, re.M))
        report("PASS" if ok else "FAIL", "files", "written" if ok else (re.findall(r"INSTRUMENTATION_STATUS: stack=(.+)", out) or [out[-200:]])[0][:300])
    finally:
        adb(serial, "uninstall", TEST_PACKAGE)
    listing = adb(serial, "shell", "ls", "-l", REMOTE)
    sizes = {m.group(2): int(m.group(1)) for m in re.finditer(r"\s(\d+)\s+\S+\s+\S+\s+(\S+)$", listing, re.M)}
    missing = [name for name in FILES if name not in sizes]
    report("FAIL" if missing else "PASS", "listing",
           f"missing {missing}" if missing else ", ".join(f"{name} {sizes[name] / 1048576:.1f} MiB" for name in FILES))
    if missing:
        return
    adb(serial, "shell", f"rm -rf {SHARED} && mkdir -p {SHARED} && cp {' '.join(f'{REMOTE}/{name}' for name in FILES)} {SHARED}/")
    copied = adb(serial, "shell", "ls", SHARED).split()
    lost = [name for name in FILES if name not in copied]
    report("FAIL" if lost else "PASS", "shared copy", f"missing {lost}" if lost else SHARED)


def open_file(serial: str, name: str) -> None:
    if name not in FILES:
        report("FAIL", "open", f"unknown file {name}; one of {', '.join(FILES)}")
        return
    out = adb(serial, "shell", "am", "start", "-a", "android.intent.action.VIEW", "-d", f"file://{REMOTE}/{name}", "-t", FILES[name], "-n", VIEWER)
    report("FAIL" if "Error" in out else "PASS", f"open {name}", out.splitlines()[-1][:200] if out else "")


def clean(serial: str, uninstall: bool) -> None:
    adb(serial, "shell", "rm", "-rf", REMOTE, SHARED)
    left = [path for path in (REMOTE, SHARED) if adb(serial, "shell", "ls", "-d", path).strip() == path]
    report("FAIL" if left else "PASS", "clean", f"still there: {left}" if left else f"{REMOTE}, {SHARED}")
    if uninstall:
        marked = adb(serial, "shell", "ls", MARKER).strip() == MARKER
        if marked:
            adb(serial, "uninstall", PLUGIN)
            report("PASS", "uninstall", "the plugin was not installed before prepare --install; uninstalled it")
        else:
            report("PASS", "uninstall", "kept the plugin: it was installed before prepare")
        adb(serial, "shell", "rm", "-f", MARKER)


def main() -> int:
    parser = argparse.ArgumentParser(description="3-Tally Sheet manual viewer test files (P3.1, E4)")
    parser.add_argument("-s", "--serial", required=True)
    commands = parser.add_subparsers(dest="command", required=True)
    commands.add_parser("prepare").add_argument("--install", action="store_true")
    commands.add_parser("open").add_argument("name")
    commands.add_parser("clean").add_argument("--uninstall", action="store_true")
    args = parser.parse_args()
    serial = args.serial
    print(f"INFO device {adb(serial, 'shell', 'getprop', 'ro.product.model')} API {adb(serial, 'shell', 'getprop', 'ro.build.version.sdk')}", flush=True)
    if args.command == "prepare":
        prepare(serial, args.install)
    elif args.command == "open":
        open_file(serial, args.name)
    else:
        clean(serial, args.uninstall)
    failed = "FAIL" in results
    print("RESULT " + ("FAIL" if failed else "PASS"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
