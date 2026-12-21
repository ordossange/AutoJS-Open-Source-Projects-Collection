# -*- coding: utf-8 -*-
"""Runs the round trip of the generated scripts on one device (3-Tally Sheet roadmap P12.4).

Usage: py -3.12 -I .python/device_codegen_roundtrip.py -s SERIAL [--install] [--grant] [--keep] [--timeout SECONDS]

1. The host (AutoJs6 with the xlsx contract 2, build 6642 or later) and 3-Tally Sheet must be installed and enabled;
   both need all files access (the storage permissions below Android 11). --grant sets it through appops
   (MANAGE_EXTERNAL_STORAGE) or pm grant; on a phone ask the maintainer first. --install installs the plugin debug APK and the test APK from
   app/build/outputs (build them first: assembleDebug assembleDebugAndroidTest); without it both must be installed.
2. CodegenRoundTripDeviceTest runs with "-e codegenPhase prepare": inputs, the plugin's results and the nine generated
   scripts (seven wizards, the viewer's image export, the editor's chart insertion) go to
   /sdcard/Documents/3-Tally Sheet/codegen-roundtrip/ with manifest.json.
3. Each script runs in the host (force-stop, launcher activity, then RunIntentActivity); the line appended to the code
   writes done/<id>.txt when the run ends. A run that writes nothing within the timeout is a failure (the last console
   errors are printed).
4. CodegenRoundTripDeviceTest runs with "-e codegenPhase verify" and writes verify.json, read back here.
5. The folder is removed afterwards unless --keep is given; the test package is uninstalled when --install installed it.
Output: "PASS|FAIL <id> <detail>" per place, then RESULT PASS or RESULT FAIL (exit code 1). Nothing taps the screen.

zh-CN: 在一台设备上运行生成脚本的往返测试 (3-Tally Sheet 路线图 P12.4). 1. 宿主 (带 xlsx 契约 2, 构建 6642 或以上) 与 3-Tally Sheet 须已安装并
启用, 两者都要有所有文件访问权限 (Android 11 以下为存储权限); --grant 经 appops 或 pm grant 设置 (真机先问维护者). --install 从 app/build/outputs 安装插件
debug 包与测试包 (先构建), 不给时两者须已安装. 2. 以 "-e codegenPhase prepare" 运行 CodegenRoundTripDeviceTest, 在
/sdcard/Documents/3-Tally Sheet/codegen-roundtrip/ 生成输入, 插件结果与九段脚本 (七个向导, 查看器图片导出, 编辑器插入图表) 及 manifest.json.
3. 宿主逐个运行脚本 (force-stop, 启动器活动, 再 RunIntentActivity); 代码末尾追加的一行在运行结束时写 done/<id>.txt, 超时未写视为失败 (打印最近的
控制台错误). 4. 以 "-e codegenPhase verify" 运行该测试并写出 verify.json, 这里读回. 5. 结束后删除该目录 (给出 --keep 时保留); --install 安装的测试包
会卸载. 输出: 每处一行 "PASS|FAIL <id> <说明>", 最后 RESULT PASS 或 RESULT FAIL (退出码 1). 不点按屏幕.
"""

from __future__ import annotations

import argparse
import json
import re
import shlex
import subprocess
import sys
import time
from pathlib import Path

HOST = "org.autojs.autojs6"
RUN_ACTIVITY = f"{HOST}/org.autojs.autojs.external.open.RunIntentActivity"
PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
TEST_PACKAGE = PLUGIN + ".test"
RUNNER = TEST_PACKAGE + "/androidx.test.runner.AndroidJUnitRunner"
TEST_CLASS = PLUGIN + ".codegen.CodegenRoundTripDeviceTest"
BASE = "/sdcard/Documents/3-Tally Sheet/codegen-roundtrip"
MIN_HOST = 6642
ROOT = Path(__file__).resolve().parent.parent
DEBUG_APK = ROOT / "app/build/outputs/apk/debug"
TEST_APK = ROOT / "app/build/outputs/apk/androidTest/debug/app-debug-androidTest.apk"


def adb(serial, *args, check=True, timeout=300):
    result = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8",
                            errors="replace", timeout=timeout)
    if check and result.returncode != 0:
        raise RuntimeError(f"adb {' '.join(args[:3])} failed: {(result.stderr or result.stdout).strip()[:300]}")
    return result.stdout.strip()


def shell(serial, command, check=False, timeout=120):
    return adb(serial, "shell", command, check=check, timeout=timeout)


def quote(path):
    return shlex.quote(path)


def version(serial, package):
    match = re.search(r"versionCode=(\d+)", shell(serial, f"dumpsys package {package}"))
    return int(match.group(1)) if match else None


def exists(serial, path):
    return shell(serial, f"[ -e {quote(path)} ] && echo yes || echo no") == "yes"


def front(serial):
    shell(serial, f"am force-stop {HOST}")
    found = shell(serial, f"cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER {HOST}")
    activity = next((line.strip() for line in found.splitlines() if line.strip().startswith(HOST + "/") and "leakcanary" not in line), None)
    if activity is None:
        raise RuntimeError("the launcher activity of the host was not found")
    shell(serial, f"am start -f 0x10008000 -n {activity}")
    # A run intent sent while the splash screen is up can be lost. zh-CN: 启动页还在时发出的运行意图可能丢失.
    deadline = time.time() + 40
    while time.time() < deadline:
        if f"{HOST}/org.autojs.autojs.ui.main.MainActivity" in shell(serial, "dumpsys activity activities | grep topResumedActivity"):
            break
        time.sleep(1)
    time.sleep(3)


def console_errors(serial):
    lines = shell(serial, "logcat -d -v raw -s GlobalConsole:E", timeout=60).splitlines()
    return [line[:240] for line in lines if line.strip()][-4:]


def instrument(serial, method, phase):
    out = adb(serial, "shell", "am", "instrument", "-w", "-e", "class", f"{TEST_CLASS}#{method}", "-e", "codegenPhase", phase, RUNNER,
              check=False, timeout=900)
    ok = re.search(r"^OK \(1 test\)", out, re.M) is not None
    return ok, out


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("-s", "--serial", required=True)
    parser.add_argument("--install", action="store_true")
    parser.add_argument("--grant", action="store_true")
    parser.add_argument("--keep", action="store_true")
    parser.add_argument("--timeout", type=int, default=120)
    args = parser.parse_args()
    serial = args.serial

    host = version(serial, HOST)
    if host is None or host < MIN_HOST:
        print(f"RESULT FAIL the host build is {host}, the round trip needs {MIN_HOST} or later")
        return 1
    installed_test = False
    if args.install:
        apk = next(DEBUG_APK.glob("*.apk"))
        for path in (apk, TEST_APK):
            adb(serial, "install", "-r", "-t", str(path), timeout=600)
        installed_test = True
    if args.grant:
        # All files access from Android 11, the storage permissions before. zh-CN: Android 11 起为所有文件访问权限, 之前为存储权限.
        sdk = int(shell(serial, "getprop ro.build.version.sdk") or "0")
        for package in (HOST, PLUGIN):
            if sdk >= 30:
                shell(serial, f"appops set {package} MANAGE_EXTERNAL_STORAGE allow")
            else:
                for permission in ("READ_EXTERNAL_STORAGE", "WRITE_EXTERNAL_STORAGE"):
                    shell(serial, f"pm grant {package} android.permission.{permission}")
    print(f"INFO host {host}, plugin {version(serial, PLUGIN)}", flush=True)

    failed = 0
    try:
        ok, out = instrument(serial, "prepare", "prepare")
        if not ok:
            print("RESULT FAIL prepare: " + " | ".join(out.strip().splitlines()[-8:]))
            return 1
        manifest = json.loads(shell(serial, f"cat {quote(BASE + '/manifest.json')}"))
        for entry in manifest:
            adb(serial, "logcat", "-c", check=False)
            front(serial)
            out = shell(serial, f"am start -n {RUN_ACTIVITY} -e path {quote(entry['code'])}")
            if "Error" in out:
                print(f"FAIL {entry['id']} run: {out[:200]}")
                failed += 1
                continue
            deadline = time.time() + args.timeout
            while time.time() < deadline and not exists(serial, entry["done"]):
                time.sleep(2)
            if not exists(serial, entry["done"]):
                print(f"FAIL {entry['id']} no end mark within {args.timeout} s; console: {console_errors(serial)}", flush=True)
                failed += 1
            else:
                print(f"INFO {entry['id']} ran", flush=True)
        ok, out = instrument(serial, "verify", "verify")
        report = json.loads(shell(serial, f"cat {quote(BASE + '/verify.json')}") or "[]")
        for line in report:
            print(f"{line['result']} {line['id']} {line['detail']}".rstrip(), flush=True)
            if line["result"] != "PASS":
                failed += 1
        if not report:
            print("FAIL verify: " + " | ".join(out.strip().splitlines()[-8:]))
            failed += 1
    finally:
        if not args.keep:
            shell(serial, f"rm -rf {quote(BASE)}")
        if installed_test:
            adb(serial, "uninstall", TEST_PACKAGE, check=False)
    print("RESULT " + ("PASS" if failed == 0 else "FAIL"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
