# -*- coding: utf-8 -*-
"""Runs the instrumented tests of the plugin's screens (roadmap P4.1 - P4.3) on an emulator, in portrait and landscape,
and collects the evidence screenshots.

The script installs the debug APK and its test APK, then runs the instrumentation (`am instrument`) once in portrait
with every test class and once more in landscape with the screen classes only. With `--evidence` the screen tests
write captures of the visible window (API 26+), which the script pulls into `docs/images/evidence/` as
`p4-<screen>-<light|dark>-<portrait|landscape>-api<level>.png`. On Android 13+ it grants the notification permission first so the
pause notice tests run; it refuses to run on anything but an emulator (`ro.kernel.qemu`), because on a phone the
permission is the maintainer's to grant. Landscape comes from the tests freezing the display through UiAutomation for the
run (`-e orientation landscape`), no setting is changed. It prints one line per test class (`PASS` / `FAIL` with counts) and `RESULT PASS` or `RESULT FAIL` (exit code 1); failing
test names are printed without their stack traces.
zh-CN: 在模拟器上运行插件界面 (路线图 P4.1 - P4.3) 的仪器测试, 竖屏与横屏各一次, 并收集截图证据. 脚本安装 debug APK 与测试 APK, 先在竖屏下运行
全部测试类, 再在横屏下只运行界面类. 带 `--evidence` 时界面测试把可见窗口截图 (API 26+) 写入应用目录, 脚本把它们取回到 `docs/images/evidence/`,
命名 `p4-<界面>-<light|dark>-<portrait|landscape>-api<级别>.png`. Android 13+ 上先授予通知权限, 以便运行暂停通知测试; 只在模拟器 (`ro.kernel.qemu`)
上运行, 手机上的权限由维护者授予. 横屏由测试在运行期间经 UiAutomation 固定显示方向 (`-e orientation landscape`), 不修改任何设置. 每个测试类一行 (`PASS` / `FAIL` 与数量), 最后 `RESULT PASS` 或
`RESULT FAIL` (退出码 1); 失败的测试只打印名称, 不打印堆栈.

Usage:
  py tools/e2e/run_p4_ui_tests.py --serial <emulator-serial> [--evidence] [--no-install] [--class <fully.qualified.Class>] [--portrait-only]
"""
from __future__ import annotations

import argparse
import re
import subprocess
import sys
from collections import defaultdict
from pathlib import Path

PLUGIN_PACKAGE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger"
TEST_PACKAGE = f"{PLUGIN_PACKAGE}.test"
RUNNER = f"{TEST_PACKAGE}/androidx.test.runner.AndroidJUnitRunner"
SCREEN_CLASSES = [
    f"{PLUGIN_PACKAGE}.ui.home.StatusScreenDeviceTest",
    f"{PLUGIN_PACKAGE}.ui.paired.PairedScreenDeviceTest",
    f"{PLUGIN_PACKAGE}.ui.home.HomeNavigationDeviceTest",
]
DEVICE_EVIDENCE = f"/sdcard/Android/data/{PLUGIN_PACKAGE}/files/evidence"


class Emulator:

    def __init__(self, serial: str) -> None:
        self.serial = serial

    def adb(self, *arguments: str, check: bool = True, timeout: int = 900) -> str:
        result = subprocess.run(["adb", "-s", self.serial, *arguments], capture_output=True, text=True, encoding="utf-8", errors="replace", timeout=timeout)
        if check and result.returncode != 0:
            raise SystemExit(f"adb {arguments[0]} failed: {result.stderr.strip()[:200]}")
        return result.stdout

    def shell(self, command: str, check: bool = True, timeout: int = 900) -> str:
        return self.adb("shell", command, check=check, timeout=timeout)

    def sdk(self) -> int:
        return int(self.shell("getprop ro.build.version.sdk").strip())


def apks(root: Path) -> tuple[Path, Path]:
    app = sorted((root / "app" / "build" / "outputs" / "apk" / "debug").glob("*.apk"))
    test = sorted((root / "app" / "build" / "outputs" / "apk" / "androidTest" / "debug").glob("*.apk"))
    if not app or not test:
        raise SystemExit("build the APKs first: gradlew :app:assembleDebug :app:assembleDebugAndroidTest")
    return app[-1], test[-1]


def run(device: Emulator, classes: list[str] | None, evidence: bool, landscape: bool = False) -> dict[str, list[tuple[str, bool]]]:
    """`am instrument -r` output parsed into class -> [(test, passed)]. zh-CN: 把 `am instrument -r` 的输出解析为 类 -> [(测试, 是否通过)]."""
    command = ["am", "instrument", "-w", "-r"]
    if landscape:
        command += ["-e", "orientation", "landscape"]
    if evidence:
        command += ["-e", "evidence", "true"]
    if classes:
        command += ["-e", "class", ",".join(classes)]
    output = device.shell(" ".join(command + [RUNNER]), check=False, timeout=1800)
    results: dict[str, list[tuple[str, bool]]] = defaultdict(list)
    current: dict[str, str] = {}
    for line in output.splitlines():
        line = line.strip()
        match = re.match(r"INSTRUMENTATION_STATUS: (class|test|stack)=(.*)", line)
        if match:
            current[match.group(1)] = match.group(2)
            continue
        match = re.match(r"INSTRUMENTATION_STATUS_CODE: (-?\d+)", line)
        if match and current.get("test"):
            code = int(match.group(1))
            if code == 1:
                current.pop("stack", None)
                continue  # started. zh-CN: 开始.
            name = current["class"].removeprefix(PLUGIN_PACKAGE + ".")
            # -3 is an assumption failure (skipped); a failure keeps the first line of its stack (assertion messages
            # name screens and counts, never tokens or script source). zh-CN: -3 表示假设不成立 (跳过); 失败时保留堆栈的第一行
            # (断言信息只含界面名与计数, 不含令牌或脚本源码).
            suffix = " (skipped)" if code == -3 else f" ({current.get('stack', '')[:160]})" if code not in (0, -3) else ""
            results[name].append((current["test"] + suffix, code in (0, -3)))
    if "INSTRUMENTATION_CODE: -1" not in output and not results:
        print("instrumentation did not finish: " + output.strip().splitlines()[-1][:200] if output.strip() else "instrumentation printed nothing")
    return results


def report(label: str, results: dict[str, list[tuple[str, bool]]]) -> bool:
    ok = bool(results)
    for name in sorted(results):
        tests = results[name]
        failed = [test for test, passed in tests if not passed]
        skipped = sum(1 for test, passed in tests if passed and test.endswith("(skipped)"))
        state = "PASS" if not failed else "FAIL"
        extra = f", skipped {skipped}" if skipped else ""
        print(f"{state} {label} {name}: {len(tests) - len(failed)}/{len(tests)}{extra}" + (f" failed {failed}" if failed else ""))
        ok = ok and not failed
    return ok


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("--serial", required=True)
    parser.add_argument("--evidence", action="store_true")
    parser.add_argument("--no-install", action="store_true")
    parser.add_argument("--portrait-only", action="store_true")
    parser.add_argument("--class", dest="classes", action="append")
    arguments = parser.parse_args()
    root = Path(__file__).resolve().parents[2]
    device = Emulator(arguments.serial)
    if device.shell("getprop ro.kernel.qemu", check=False).strip() != "1":
        raise SystemExit("not an emulator: on a phone the notification permission is the maintainer's to grant")
    sdk = device.sdk()
    if not arguments.no_install:
        app, test = apks(root)
        device.adb("install", "-r", "-t", str(app))
        device.adb("install", "-r", "-t", str(test))
    if sdk >= 33:
        device.shell(f"pm grant {PLUGIN_PACKAGE} android.permission.POST_NOTIFICATIONS")
    device.shell(f"rm -rf {DEVICE_EVIDENCE}", check=False)
    ok = report(f"api{sdk} portrait", run(device, arguments.classes, arguments.evidence))
    if not arguments.portrait_only:
        # The screen classes freeze the display at 90 degrees themselves (`-e orientation landscape`, a class rule
        # through UiAutomation), so no device setting changes. zh-CN: 界面测试类自己把显示固定为 90 度 (`-e orientation landscape`,
        # 经 UiAutomation 的类规则), 不修改设备设置.
        classes = [name for name in (arguments.classes or SCREEN_CLASSES) if name in SCREEN_CLASSES] or SCREEN_CLASSES
        ok = report(f"api{sdk} landscape", run(device, classes, arguments.evidence, landscape=True)) and ok
    if arguments.evidence:
        target = root / "docs" / "images" / "evidence"
        listing = device.shell(f"ls {DEVICE_EVIDENCE}", check=False).split()
        for name in [item for item in listing if item.endswith(".png")]:
            device.adb("pull", f"{DEVICE_EVIDENCE}/{name}", str(target / f"p4-{name.removesuffix('.png')}-api{sdk}.png"))
        device.shell(f"rm -rf {DEVICE_EVIDENCE}", check=False)
        print(f"evidence: {len([item for item in listing if item.endswith('.png')])} screenshots")
    print("RESULT PASS" if ok else "RESULT FAIL")
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
