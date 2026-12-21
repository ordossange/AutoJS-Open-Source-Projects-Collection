# -*- coding: utf-8 -*-
"""Prepares the manual editor test of 3-Tally Sheet on a device (roadmap P3.2, P3.3, E4) and opens its files in the viewer.

Usage:
  py -3.12 -I .python/device_edit_manual_files.py -s SERIAL prepare [--install]
  py -3.12 -I .python/device_edit_manual_files.py -s SERIAL open NAME [--edit] [--read-only]
  py -3.12 -I .python/device_edit_manual_files.py -s SERIAL clean [--uninstall]

prepare runs EditManualTestFiles with the instrumentation argument tallyEditFiles=true, which writes edit.xlsx, edit.xls,
semicolon.csv, gbk.csv and big.csv into the directory edit-test of the plugin's external files, then uninstalls the test
package (the files stay with the plugin) and copies the files to Download/3-Tally-E4-Edit, where the maintainer opens
them from the system Files app (a VIEW intent with a content:// uri) and where "Save as" can put new files. --install
first installs the debug APK and the test APK from app/build/outputs (build them first: assembleDebug
assembleDebugAndroidTest); without it the plugin and the test package must be installed already.
open NAME starts the viewer on one of those files: by default a VIEW intent with the file:// uri in the plugin's own
external files (writable, read without a storage permission); --edit sends ACTION_EDIT instead (the viewer enters the
editor at once); --read-only opens the copy in Download through its MediaStore content:// uri with only a read grant
(the editor can then only "Save as"). This only launches the activity; the maintainer does the test on the device.
clean removes the directory edit-test and Download/3-Tally-E4-Edit (with the files saved there during the test);
--uninstall also uninstalls the plugin (when the device did not have it before).
Nothing taps the screen or answers a dialog. Output: PASS / FAIL with the key values, then RESULT PASS or RESULT FAIL
(exit code 1). A device behind a remote adb server is reached with the environment variable ADB_SERVER_SOCKET.

zh-CN: 在设备上准备 3-Tally Sheet 编辑器手测 (路线图 P3.2, P3.3, E4) 并在查看器中打开手测文件. prepare 带仪器参数 tallyEditFiles=true 运行
EditManualTestFiles, 把 edit.xlsx, edit.xls, semicolon.csv, gbk.csv 与 big.csv 写到插件外部文件目录的 edit-test 下, 然后卸载测试包
(文件留在插件目录), 并把文件复制到 Download/3-Tally-E4-Edit, 维护者从系统 "文件" 应用打开 (content:// 的 VIEW intent), "另存为" 也可以存到这里.
--install 先从 app/build/outputs 安装 debug 包与测试包 (先构建: assembleDebug assembleDebugAndroidTest); 不给时插件与测试包须已安装.
open NAME 在查看器中打开其中一个文件: 默认以 VIEW intent 打开插件自己外部文件目录里的 file:// (可写, 不需要存储权限读取); --edit 改发 ACTION_EDIT
(查看器直接进入编辑器); --read-only 经 MediaStore 的 content:// 只带读取授权打开 Download 里的副本 (编辑器只能 "另存为"). 只启动 Activity,
手测由维护者在设备上操作. clean 删除 edit-test 与 Download/3-Tally-E4-Edit (含手测中另存到这里的文件); --uninstall 同时卸载插件 (设备原本没有它时).
不点按屏幕, 不应答对话框. 输出 PASS / FAIL 与关键数值, 最后是 RESULT PASS 或 RESULT FAIL (退出码 1). 经远程 adb 服务器连接的设备用环境变量
ADB_SERVER_SOCKET.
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
TEST = PLUGIN + ".viewer.EditManualTestFiles#writeManualEditFiles"
VIEWER = PLUGIN + "/.viewer.ThreeTallySheetViewerActivity"
REMOTE = f"/sdcard/Android/data/{PLUGIN}/files/edit-test"
SHARED = "/sdcard/Download/3-Tally-E4-Edit"
SHARED_DATA = "/storage/emulated/0/Download/3-Tally-E4-Edit"
FILES = {
    "edit.xlsx": "application/vnd.openxmlformats-officedocument.spreadsheetml.sheet",
    "edit.xls": "application/vnd.ms-excel",
    "semicolon.csv": "text/csv",
    "gbk.csv": "text/csv",
    "big.csv": "text/csv",
}
ROOT = Path(__file__).resolve().parent.parent
DEBUG_APK = ROOT / "app/build/outputs/apk/debug"
TEST_APK = ROOT / "app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk"
MARKER = "/data/local/tmp/tally-edit-manual-installed-plugin"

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
        out = adb(serial, "shell", "am", "instrument", "-w", "-r", "-e", "tallyEditFiles", "true", "-e", "class", TEST, RUNNER, timeout=1200)
        ok = bool(re.search(r"^OK \(1 test\)", out, re.M))
        report("PASS" if ok else "FAIL", "files", "written" if ok else (re.findall(r"INSTRUMENTATION_STATUS: stack=(.+)", out) or [out[-200:]])[0][:300])
    finally:
        adb(serial, "uninstall", TEST_PACKAGE)
    listing = adb(serial, "shell", "ls", "-l", REMOTE)
    sizes = {m.group(2): int(m.group(1)) for m in re.finditer(r"\s(\d+)\s+\S+\s+\S+\s+(\S+)$", listing, re.M)}
    missing = [name for name in FILES if name not in sizes]
    report("FAIL" if missing else "PASS", "listing",
           f"missing {missing}" if missing else ", ".join(f"{name} {sizes[name] / 1048576:.2f} MiB" for name in FILES))
    if missing:
        return
    adb(serial, "shell", f"rm -rf {SHARED} && mkdir -p {SHARED} && cp {' '.join(f'{REMOTE}/{name}' for name in FILES)} {SHARED}/")
    copied = adb(serial, "shell", "ls", SHARED).split()
    lost = [name for name in FILES if name not in copied]
    report("FAIL" if lost else "PASS", "shared copy", f"missing {lost}" if lost else SHARED)


def media_id(serial: str, name: str) -> str | None:
    out = adb(serial, "shell", f"content query --uri content://media/external/file --projection _id --where \"_data='{SHARED_DATA}/{name}'\"")
    match = re.search(r"_id=(\d+)", out)
    return match.group(1) if match else None


def open_file(serial: str, name: str, edit: bool, read_only: bool) -> None:
    if name not in FILES:
        report("FAIL", "open", f"unknown file {name}; one of {', '.join(FILES)}")
        return
    action = "android.intent.action.EDIT" if edit else "android.intent.action.VIEW"
    if read_only:
        found = media_id(serial, name)
        if found is None:
            report("FAIL", f"open {name}", f"{SHARED_DATA}/{name} is not in the MediaStore (run prepare first)")
            return
        uri = f"content://media/external/file/{found}"
        extra = ["--grant-read-uri-permission"]
    else:
        uri = f"file://{REMOTE}/{name}"
        extra = []
    out = adb(serial, "shell", "am", "start", "-a", action, "-d", uri, "-t", FILES[name], *extra, "-n", VIEWER)
    report("FAIL" if "Error" in out else "PASS", f"open {name}", f"{action.rsplit('.', 1)[-1]} {uri}; " + (out.splitlines()[-1][:160] if out else ""))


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
    parser = argparse.ArgumentParser(description="3-Tally Sheet manual editor test files (P3.2, P3.3, E4)")
    parser.add_argument("-s", "--serial", required=True)
    commands = parser.add_subparsers(dest="command", required=True)
    commands.add_parser("prepare").add_argument("--install", action="store_true")
    opener = commands.add_parser("open")
    opener.add_argument("name")
    opener.add_argument("--edit", action="store_true")
    opener.add_argument("--read-only", action="store_true")
    commands.add_parser("clean").add_argument("--uninstall", action="store_true")
    args = parser.parse_args()
    serial = args.serial
    print(f"INFO device {adb(serial, 'shell', 'getprop', 'ro.product.model')} API {adb(serial, 'shell', 'getprop', 'ro.build.version.sdk')}", flush=True)
    if args.command == "prepare":
        prepare(serial, args.install)
    elif args.command == "open":
        open_file(serial, args.name, args.edit, args.read_only)
    else:
        clean(serial, args.uninstall)
    failed = "FAIL" in results
    print("RESULT " + ("FAIL" if failed else "PASS"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
