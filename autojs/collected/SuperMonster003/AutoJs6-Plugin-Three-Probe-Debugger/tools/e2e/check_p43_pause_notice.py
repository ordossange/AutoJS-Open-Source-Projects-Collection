# -*- coding: utf-8 -*-
"""Device check of the pause notices (roadmap P4.3, decision T149) against a real AutoJs6 (Rhino).

Like `check_p38_child_sessions.py` it expects AutoJs6 with the debugging service (host build 6641 or later), installs
the plugin debug APK unless `--no-install`, pushes a small script with a `debugger` statement to
`/sdcard/Download/probe-p43-real`, turns the debugging service on through a script run by `RunIntentActivity`,
forwards the DAP port and checks with `dumpsys notification`:
- `notice-appears`: while the script is paused, the plugin shows one pause notice whose title names `pause.js` and the
  line, with a Continue action;
- `notice-goes`: `continue` from the editor removes the notice and the script ends;
- `notice-on-terminate`: a session that ends while paused takes its notice along.
With `--screenshot` it opens the status page while the script is paused (the launcher entry, `am start`) and saves
`docs/images/evidence/p4-device-home-paused-<model>.png` with `screencap`. The script never taps the screen and never
changes a setting; it needs notifications allowed for the plugin (Android 12 and earlier allow them by default, on
Android 13+ the maintainer grants them) and reports `notifications` FAIL otherwise. It prints one `PASS` / `FAIL` line per
check with key values only (no script source), then `RESULT PASS` or `RESULT FAIL` (exit code 1). At the end it stops
the scripts it started, turns the debugging service off, restores the Plugin Center choice and removes the forward and
the pushed files.
zh-CN: 对真实 AutoJs6 (Rhino) 检查暂停通知 (路线图 P4.3, 决策 T149). 与 `check_p38_child_sessions.py` 相同, 需要带调试服务的 AutoJs6 (宿主构建
6641 及以上), 除非 `--no-install` 会安装插件 debug 包, 把含 `debugger` 语句的小脚本推到 `/sdcard/Download/probe-p43-real`, 经 `RunIntentActivity`
运行的脚本打开调试服务, 转发 DAP 端口, 再用 `dumpsys notification` 检查: `notice-appears`: 脚本暂停期间插件显示一条暂停通知, 标题含
`pause.js` 与行号, 带 "继续" 操作; `notice-goes`: 编辑器 `continue` 后通知消失, 脚本结束; `notice-on-terminate`: 暂停时结束的会话带走它的
通知. 带 `--screenshot` 时在脚本暂停期间打开状态页 (启动器入口, `am start`), 用 `screencap` 保存
`docs/images/evidence/p4-device-home-paused-<型号>.png`. 不点按屏幕, 不修改设置; 需要插件被允许发通知 (Android 12 及更早默认允许, Android 13+
由维护者授予), 否则 `notifications` 报 FAIL. 每项一行 `PASS` / `FAIL` 与关键数值 (不含脚本源码), 最后 `RESULT PASS` 或 `RESULT FAIL`
(退出码 1). 结束时停止它启动的脚本, 关闭调试服务, 恢复插件中心的选择, 移除转发与推送的文件.

Usage:
  py tools/e2e/check_p43_pause_notice.py --serial <serial> [--apk <plugin-debug.apk>] [--no-install] [--screenshot]
"""
from __future__ import annotations

import argparse
import re
import subprocess
import sys
import time
from pathlib import Path
from typing import Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))
from check_p32_transport import PLUGIN_PACKAGE, Device, default_apk  # noqa: E402
from check_p33_real_host import DAP_PORT, RealHost  # noqa: E402
from check_p33_requests import Session, expect  # noqa: E402

DIR = "/sdcard/Download/probe-p43-real"
SCRIPTS: dict[str, list[str]] = {"pause.js": ["var marker = 1;", "debugger;", "marker = 2;"]}
PAUSE_LINE = 2
HOME_ALIAS = f"{PLUGIN_PACKAGE}/.launcher.AdaptiveAutoIconAlias"


def notices(device: Device) -> dict[str, tuple[str, int]]:
    """The plugin's pause notices shown now: tag -> (title, action count). zh-CN: 当前显示的插件暂停通知: 标签 -> (标题, 操作数)."""
    output = device.adb("shell", "dumpsys notification --noredact", timeout=60)
    found: dict[str, tuple[str, int]] = {}
    tag: str | None = None
    for raw in output.splitlines():
        line = raw.strip()
        if line.startswith(("Snoozed", "Archive", "Notification History")):
            break  # past the shown notifications. zh-CN: 已越过当前显示的通知.
        if line.startswith("NotificationRecord("):
            match = re.search(r"tag=(pause-s\d+-t\d+)", line)
            tag = match.group(1) if match and f"pkg={PLUGIN_PACKAGE}" in line else None
            if tag:
                found[tag] = ("", 0)
        elif tag and line.startswith("android.title="):
            title = re.sub(r"^android\.title=\w+ \((.*)\)$", r"\1", line)
            found[tag] = (title, found[tag][1])
        elif tag and re.match(r"actions=\{?\s*$|actions=\d+", line):
            count = re.search(r"\d+", line)
            found[tag] = (found[tag][0], int(count.group(0)) if count else found[tag][1])
        elif tag and re.match(r"\[\d+\] \".*\" -> PendingIntent", line):
            found[tag] = (found[tag][0], found[tag][1] + 1)
    return found


def await_notices(device: Device, accept: Callable[[dict[str, tuple[str, int]]], bool], timeout: float) -> dict[str, tuple[str, int]]:
    deadline = time.monotonic() + timeout
    last: dict[str, tuple[str, int]] = {}
    while time.monotonic() < deadline:
        last = notices(device)
        if accept(last):
            return last
        time.sleep(0.5)
    raise AssertionError(f"pause notices after {timeout:.0f} s: {sorted(last)}")


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(chr(10) * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--screenshot", action="store_true", help="save the status page while the script is paused")
    arguments = parser.parse_args(argv)

    root = Path(__file__).resolve().parents[2]
    device = Device(arguments.serial)
    failures = 0

    def report(status: str, label: str, value: object) -> None:
        nonlocal failures
        failures += 1 if status == "FAIL" else 0
        print(f"{status} {label}: {value}", flush=True)

    device.adb("wait-for-device", timeout=300)
    host = RealHost(device, DIR)
    version = host.version()
    report("PASS" if version and version >= 6641 else "FAIL", "host", f"versionCode={version}")
    if not version or version < 6641:
        print("RESULT FAIL", flush=True)
        return 1
    if not arguments.no_install:
        apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        report("PASS", "install", apk.name)
    allowed, how = notifications_allowed(device)
    report("PASS" if allowed else "FAIL", "notifications", how)
    host.push(SCRIPTS)
    state = host.open_listener()
    report("PASS" if state.startswith("RUNNING") else "FAIL", "switch", state or "open-listener.js wrote no result")
    port = host.forward(DAP_PORT)
    opened, detail = host.probe(port, 40.0)
    report("PASS" if opened else "FAIL", "open-listener", detail)
    sessions: list[Session] = []

    def check(label: str, body: Callable[[], object]) -> None:
        try:
            value, status = body(), "PASS"
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            value, status = f"{type(error).__name__}: {str(error)[:200]}", "FAIL"
        for session in sessions:
            try:
                session.client.call("disconnect", {"terminateDebuggee": True})
            except Exception:  # noqa: BLE001 - the session may already be gone.
                pass
            session.client.close()
        sessions.clear()
        host.run("stop-others.js")
        time.sleep(2.0)
        report(status, label, value)

    def paused() -> tuple[Session, int]:
        session = Session(port)
        session.client.socket.settimeout(5.0)
        sessions.append(session)
        session.start("launch", {"program": host.remote("pause.js")})
        stop = session.stopped("pause", timeout=30.0)
        return session, int(stop["threadId"])

    def appears_and_goes() -> object:
        session, thread = paused()
        shown = await_notices(device, lambda found: len(found) == 1, 10.0)
        tag, (title, actions) = next(iter(shown.items()))
        expect(f"pause.js:{PAUSE_LINE}" in title, f"title {title!r}")
        expect(actions >= 1, f"{actions} actions")
        if arguments.screenshot:
            device.adb("shell", f"am start -n {HOME_ALIAS}", check=False)
            time.sleep(3.0)
            model = device.adb("shell", "getprop ro.product.model").strip().replace(" ", "_") or "device"
            target = root / "docs" / "images" / "evidence" / f"p4-device-home-paused-{model}.png"
            target.write_bytes(screencap(device))
            device.adb("shell", "am start -a android.intent.action.MAIN -c android.intent.category.HOME", check=False)
        session.ok("continue", {"threadId": thread})
        await_notices(device, lambda found: not found, 10.0)
        code = session.exit_code()
        return f"{tag} title={title!r} actions={actions}; removed after continue, exit={code}"

    def goes_with_the_session() -> object:
        session, _ = paused()
        await_notices(device, lambda found: len(found) == 1, 10.0)
        session.client.call("disconnect", {"terminateDebuggee": True})
        session.client.close()
        sessions.remove(session)
        await_notices(device, lambda found: not found, 10.0)
        return "removed when the session ended while paused"

    try:
        if opened:
            check("notice-appears-and-goes", appears_and_goes)
            check("notice-on-terminate", goes_with_the_session)
    finally:
        host.unforward(port)
        closed = host.close_listener()
        report("PASS" if closed else "FAIL", "close-listener",
               "no DAP answer after the switch was turned off, Plugin Center choice restored" if closed else "still answering or not restored")
        host.remove_files()

    print("RESULT FAIL" if failures else "RESULT PASS", flush=True)
    return 1 if failures else 0


def notifications_allowed(device: Device) -> tuple[bool, str]:
    """Whether the plugin may post notifications, read without changing anything. zh-CN: 插件能否发通知, 只读不改."""
    sdk = int(device.adb("shell", "getprop ro.build.version.sdk").strip() or 0)
    if sdk >= 33:
        granted = "android.permission.POST_NOTIFICATIONS: granted=true" in device.adb("shell", f"dumpsys package {PLUGIN_PACKAGE}", timeout=60)
        return granted, f"api {sdk}, POST_NOTIFICATIONS granted={str(granted).lower()}"
    blocked = any(f"AppSettings: {PLUGIN_PACKAGE} " in line and "importance=NONE" in line
                  for line in device.adb("shell", "dumpsys notification", timeout=60).splitlines())
    return not blocked, f"api {sdk}, blocked by the user={str(blocked).lower()}"


def screencap(device: Device) -> bytes:
    result = subprocess.run([device.executable, "-s", device.serial, "exec-out", "screencap", "-p"], capture_output=True, timeout=60, check=True)
    return result.stdout


if __name__ == "__main__":
    sys.exit(main())
