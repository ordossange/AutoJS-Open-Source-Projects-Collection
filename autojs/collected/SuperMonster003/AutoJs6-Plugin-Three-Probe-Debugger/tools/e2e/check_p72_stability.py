# -*- coding: utf-8 -*-
"""Stability gate of 3-Probe Debugger against a real AutoJs6 (roadmap P7.2, plugin item).

Checks, one line each:

- `restriction`: whether Android restricts the background activity of the plugin and of AutoJs6 (app op
  `RUN_ANY_IN_BACKGROUND`, the value `ActivityManager.isBackgroundRestricted` reads; HyperOS sets it for new apps). Read
  only: the gate never changes a system setting; the maintainer does, and puts it back.
- `idle`: a session stopped at a breakpoint stays usable after `--idle-minutes` (default 60) with the screen off: the
  plugin's listener process and AutoJs6 keep their PIDs, the paused frame still answers, the script continues to exit 0,
  and a new session launches and stops afterwards. `--doze` also simulates Doze for the wait (`dumpsys battery unplug`
  and `dumpsys deviceidle force-idle`, both reset at the end), since a phone on USB power never dozes by itself.
- `host-kill`: AutoJs6 killed like the low memory killer does (a script calls `Process.killProcess` on AutoJs6's own
  process, SIGKILL) while a session is stopped: the session ends (`terminated`), the listener keeps running in the plugin process, a launch
  meanwhile is refused with `host_unavailable`, and after AutoJs6 starts again a new session launches and stops.
- `plugin-kill`: the plugin's listener process killed (SIGKILL through the debug-only `E2eControlReceiver` `KILL`; `run-as
  ... kill` cannot reach another process on Android 12; with `--release`, for a release build without that receiver,
  `am crash <pid>` ends the process instead, Android 10+, and the script waits until the old process is gone) while the
  debugging service is on and AutoJs6 is in the foreground: whether and after how long AutoJs6 brings the listener back by itself
  (the ColorOS rebind example; on ColorOS the count of `prevent start` lines of the plugin is reported, not their text).
- `plugin-kill-background`: the same with AutoJs6 in the background (the home screen in front): whether the listener comes
  back without the user opening AutoJs6, which ColorOS allows only with the plugin and AutoJs6 on in its "Auto launch"
  list; the result names that, it never decides it. With `--release` this check is `SKIP` while the listener runs as a
  foreground service (it does once AutoJs6 is in the background): Android then shows its crash dialog for `am crash`,
  which keeps the process alive until the dialog closes (about 5 minutes), and a release build has no other way to end
  the process without root; the debug runs cover it with SIGKILL (the same restart code in both builds).

The checks run in this order, the idle wait last. AutoJs6 restores its debugging service when its main screen resumes
(the drawer); after a long time with the screen off the phone is locked, and an AutoJs6 started behind the lock screen
stays on its splash screen until the phone is unlocked. So the checks that start AutoJs6 again report `SKIP` with that
reason while the lock screen shows (the gate never unlocks a phone), and they come before the idle wait.

`RESTRICTED` instead of `FAIL` marks a failed check while Android restricts the plugin's background activity: the home
page then tells the user how to lift it (roadmap P7.2). Statuses: PASS / FAIL / RESTRICTED / SKIP, then `RESULT PASS`
or `RESULT FAIL` (exit code 1). `--report <dir>` writes `p72-stability-<model>-<versionCode>-<date>[-<label>].md` and
`.json`. It never taps the screen; lines and reports hold no token, pairing key, evaluated expression or script source.

zh-CN: 对真实 AutoJs6 运行的 3-Probe Debugger 稳定性门禁 (路线图 P7.2 插件条目). 各项一行:
- `restriction`: Android 是否限制插件与 AutoJs6 的后台活动 (app op `RUN_ANY_IN_BACKGROUND`, 即 `ActivityManager.isBackgroundRestricted`
  读取的值; HyperOS 对新装应用默认如此). 只读: 门禁从不修改系统设置, 由维护者修改并在之后改回.
- `idle`: 熄屏 `--idle-minutes` 分钟 (默认 60) 后, 停在断点的会话仍可用: 插件监听进程与 AutoJs6 的 PID 不变, 暂停的栈帧仍能应答, 脚本继续后
  退出码 0, 之后新会话能启动并停下. `--doze` 在等待期间另外模拟 Doze (`dumpsys battery unplug` 与 `dumpsys deviceidle force-idle`, 结束时都复位),
  因为接着 USB 供电的手机自己不会进入 Doze.
- `host-kill`: 会话停下时像低内存杀手那样杀掉 AutoJs6 (脚本对 AutoJs6 自己的进程调用 `Process.killProcess`, 即 SIGKILL): 会话结束 (`terminated`), 插件进程里的
  监听继续运行, 期间的启动以 `host_unavailable` 被拒, AutoJs6 再次启动后新会话能启动并停下.
- `plugin-kill`: 调试服务开启且 AutoJs6 在前台时杀掉插件的监听进程 (经 debug 包的 `E2eControlReceiver` `KILL` 发出 SIGKILL; Android 12 上
  `run-as ... kill` 够不到其他进程; `--release` 时 release 包没有该接收器, 改用 `am crash <pid>` 结束进程, Android 10+,
  脚本等旧进程退出后再探测): AutoJs6 能否以及多久后自行恢复监听
  (ColorOS 重绑示例; ColorOS 上只报告插件 `prevent start` 行的条数, 不输出其内容).
- `plugin-kill-background`: 同上, 但 AutoJs6 在后台 (桌面在前台): 用户不打开 AutoJs6 时监听能否恢复; ColorOS 只有在 "自动启动" 列表中打开插件与
  AutoJs6 时才允许, 结果只记录现象, 不替用户判断. `--release` 时, 监听以前台服务运行期间 (AutoJs6 退到后台后即如此) 本项记 `SKIP`: 此时
  Android 会为 `am crash` 显示崩溃对话框, 对话框关闭前 (约 5 分钟) 进程不退出, 而 release 包没有 root 就没有别的办法结束进程; 由 debug 包的
  SIGKILL 运行覆盖 (两种包的重启代码相同).
各项按上面的顺序进行, 空闲等待在最后. AutoJs6 在主界面 resume 时 (抽屉) 恢复调试服务; 熄屏较久后手机已锁屏, 在锁屏后面启动的 AutoJs6 停在启动页, 直到
解锁. 所以锁屏显示时, 需要重新启动 AutoJs6 的检查记为 `SKIP` 并写明原因 (门禁从不解锁手机), 并且排在空闲等待之前.
插件后台活动受限时失败的检查记为 `RESTRICTED` 而不是 `FAIL`: 首页此时会告诉用户如何解除 (路线图 P7.2). 不点按屏幕; 输出与报告不含令牌, 配对密钥,
被求值的表达式与脚本源码.

Usage:
  py tools/e2e/check_p72_stability.py --serial <serial> [--only restriction,host-kill,plugin-kill,idle]
      [--idle-minutes 60] [--doze] [--report docs/dev/evidence] [--label <suffix>] [--release]
"""
from __future__ import annotations

import argparse
import datetime
import json
import re
import sys
import time
from pathlib import Path
from typing import Any, Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))

from check_p32_transport import PLUGIN_PACKAGE, RECEIVER, Device  # noqa: E402
from check_p33_real_host import DAP_PORT, HOST_PACKAGE, RealHost  # noqa: E402
from check_p33_requests import CheckFailed, Session, expect  # noqa: E402

DIR = "/sdcard/Download/probe-p72"
LF = "\n"
LISTENER_PROCESS = f"{PLUGIN_PACKAGE}:debug_adapter"
FOREGROUND_LISTENER = ".service.ListenerForegroundService"
ACTION_KILL = f"{PLUGIN_PACKAGE}.e2e.KILL"
# The idle wait runs last: after a long time with the screen off the phone is locked, and AutoJs6 started again behind the
# lock screen stays on its splash screen, so the drawer that restores the debugging service never resumes.
# zh-CN: 空闲等待放在最后: 熄屏较久后手机已锁屏, 在锁屏后面重新启动的 AutoJs6 停在启动页, 恢复调试服务的抽屉不会 resume.
CHECKS = ("restriction", "host-kill", "plugin-kill", "plugin-kill-background", "idle")

SCRIPTS: dict[str, list[str]] = {
    # Breakpoint on line 2; `mark` is still 0 there. zh-CN: 断点在第 2 行, 此时 `mark` 仍为 0.
    "p72-pause.js": ["var mark = 0;", "mark = 1;", 'console.log("p72 " + mark);'],
    "p72-launch.js": ["function work(n) {", "  var doubled = n * 2;", "  return doubled;", "}", "var total = work(21);",
                      'console.log("total " + total);'],
    # SIGKILL for AutoJs6's own process, as the low memory killer sends. zh-CN: 对 AutoJs6 自己的进程发 SIGKILL, 与低内存杀手相同.
    "p72-kill-host.js": ["android.os.Process.killProcess(android.os.Process.myPid());"],
}


class Restricted(Exception):
    """A failed check while Android restricts the plugin's background activity. zh-CN: 插件后台活动受限时失败的检查."""


class Skipped(Exception):
    """A check that cannot run in the device's current state. zh-CN: 设备当前状态下无法进行的检查."""


class Gate:

    def __init__(self, device: Device, arguments: argparse.Namespace) -> None:
        self.device = device
        self.arguments = arguments
        self.host = RealHost(device, DIR)
        self.results: list[dict[str, Any]] = []
        self.forwards: list[int] = []
        self.port = 0
        self.plugin_restricted = False

    def adb(self, command: str, timeout: int = 60) -> str:
        return self.device.adb("shell", command, check=False, timeout=timeout).strip()

    def launch_host(self) -> None:
        """Starts AutoJs6's own launcher activity; a debug build also lists LeakCanary's, which `monkey` may pick (then the
        drawer, which turns the debugging service back on, never opens).
        zh-CN: 启动 AutoJs6 自己的启动器活动; debug 构建还列出 LeakCanary 的, `monkey` 可能选中它 (那样会重新打开调试服务的抽屉就不会创建)."""
        listed = self.adb(f"cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER {HOST_PACKAGE}")
        components = [line.strip() for line in listed.splitlines() if line.strip().startswith(f"{HOST_PACKAGE}/")]
        component = next((item for item in components if "leakcanary" not in item), None)
        if component:
            self.adb(f"am start -W -n {component}")
        else:
            self.device.adb("shell", f"monkey -p {HOST_PACKAGE} -c android.intent.category.LAUNCHER 1", check=False, timeout=60)

    def locked(self) -> bool:
        """True while the lock screen shows (the gate never unlocks it). zh-CN: 锁屏界面显示时为 true (门禁从不解锁)."""
        return "mKeyguardShowing=true" in self.adb("dumpsys activity activities")

    def require_unlocked(self) -> None:
        """AutoJs6 restores the debugging service when its main screen resumes (the drawer); behind the lock screen a
        relaunched AutoJs6 stays on its splash screen, so the checks that start it again need an unlocked phone.
        zh-CN: AutoJs6 在主界面 resume 时 (抽屉) 恢复调试服务; 在锁屏后面重新启动的 AutoJs6 停在启动页, 所以需要重新启动它的检查要求手机未锁屏."""
        if self.locked():
            raise Skipped("the phone is locked: AutoJs6 started again behind the lock screen stays on its splash screen and restores "
                          "the debugging service only when its main screen opens; unlock the phone and run these checks again")

    def listener_in_foreground(self) -> bool:
        """Whether the listener's service runs as a foreground service. zh-CN: 监听的服务是否以前台服务运行."""
        record = False
        for line in self.adb(f"dumpsys activity services {PLUGIN_PACKAGE}").splitlines():
            if "ServiceRecord{" in line:
                record = FOREGROUND_LISTENER + "}" in line and "Destroy" not in line
            elif record and "isForeground=true" in line:
                return True
        return False

    def pid(self, process: str) -> str | None:
        found = self.adb(f"pidof {process}")
        return found.split()[0] if found else None

    def record(self, check: str, status: str, detail: str, started: float) -> None:
        self.results.append({"check": check, "status": status, "detail": detail, "seconds": round(time.monotonic() - started, 1)})
        print(f"{status} {check}: {detail}", flush=True)

    def run(self, check: str, body: Callable[[], str]) -> None:
        started = time.monotonic()
        try:
            detail, status = body(), "PASS"
        except Restricted as reason:
            detail, status = str(reason), "RESTRICTED"
        except Skipped as reason:
            detail, status = str(reason), "SKIP"
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            detail = f"{type(error).__name__}: {str(error)[:240]}"
            status = "RESTRICTED" if self.plugin_restricted else "FAIL"
            if status == "RESTRICTED":
                detail = f"background activity of the plugin is restricted; {detail}"
        self.record(check, status, detail, started)

    def forward(self) -> int:
        local = self.host.forward(DAP_PORT)
        self.forwards.append(local)
        return local

    def open(self) -> str:
        state = self.host.open_listener()
        self.port = self.forward()
        ready, detail = self.host.probe(self.port, 20.0)
        expect(ready, f"listener after open: {state or 'no result'}, {detail}")
        return state

    def paused_session(self) -> tuple[Session, int, int]:
        """A session launched on p72-pause.js and stopped at line 2: (session, thread id, frame id)."""
        session = Session(self.port)
        path = self.host.remote("p72-pause.js")
        session.start("launch", {"program": path}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 2}]}))
        stop = session.stopped("breakpoint", timeout=60.0)
        frame = session.frames(stop["threadId"])[0]
        expect(frame.get("line") == 2, f"stop line={frame.get('line')}")
        return session, stop["threadId"], frame["id"]

    def launch_and_stop(self, port: int | None = None) -> str:
        """A new session launches p72-launch.js, stops on line 3 with doubled == 42 and exits 0."""
        session = Session(port or self.port)
        try:
            path = self.host.remote("p72-launch.js")
            session.start("launch", {"program": path}, configure=lambda it: it.ok(
                "setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 3}]}))
            stop = session.stopped("breakpoint", timeout=60.0)
            frame = session.frames(stop["threadId"])[0]
            value = session.evaluate("doubled", frame_id=frame["id"])
            session.ok("continue", {"threadId": stop["threadId"]})
            code = session.exit_code()
            expect(frame.get("line") == 3 and value == "42" and code == 0, f"new session: line={frame.get('line')} value={value} exit={code}")
            return "new session stops on line 3, value 42, exit 0"
        finally:
            session.close()

    # Checks. zh-CN: 各项检查.

    def restriction(self) -> str:
        def op(package: str) -> str:
            text = self.adb(f"cmd appops get {package} RUN_ANY_IN_BACKGROUND")
            found = re.search(r"RUN_ANY_IN_BACKGROUND:\s*(\w+)", text)
            return found.group(1) if found else "default"

        plugin, host = op(PLUGIN_PACKAGE), op(HOST_PACKAGE)
        self.plugin_restricted = plugin == "ignore"
        return f"RUN_ANY_IN_BACKGROUND plugin={plugin} AutoJs6={host} (ignore = restricted; the home page shows its hint then)"

    def idle(self) -> str:
        minutes = self.arguments.idle_minutes
        plugin_before, host_before = self.pid(LISTENER_PROCESS), self.pid(HOST_PACKAGE)
        session, thread_id, frame_id = self.paused_session()
        dozing = False
        try:
            self.adb("input keyevent KEYCODE_SLEEP")
            if self.arguments.doze:
                self.adb("dumpsys battery unplug")
                self.adb("dumpsys deviceidle force-idle")
                dozing = True
            idle_state = self.adb("dumpsys deviceidle get deep") if dozing else "not simulated"
            # No traffic on the session while it waits. zh-CN: 等待期间会话上没有任何流量.
            deadline = time.monotonic() + minutes * 60
            while time.monotonic() < deadline:
                time.sleep(min(30.0, max(0.0, deadline - time.monotonic())))
        finally:
            if dozing:
                self.adb("dumpsys deviceidle unforce")
                self.adb("dumpsys battery reset")
            self.adb("input keyevent KEYCODE_WAKEUP")
        plugin_after, host_after = self.pid(LISTENER_PROCESS), self.pid(HOST_PACKAGE)
        try:
            session.client.socket.settimeout(30.0)
            mark = session.evaluate("mark", frame_id=frame_id)
            session.ok("continue", {"threadId": thread_id})
            code = session.exit_code()
        finally:
            session.close()
        expect(plugin_after == plugin_before and host_after == host_before,
               f"processes changed: plugin {plugin_before}->{plugin_after}, AutoJs6 {host_before}->{host_after}")
        expect(mark == "0" and code == 0, f"after the wait: mark={mark} exit={code}")
        after = self.launch_and_stop()
        return (f"{minutes} min screen off (Doze {idle_state}), plugin and AutoJs6 PIDs unchanged, the paused frame answered, "
                f"continue -> exit 0; {after}")

    def host_kill(self) -> str:
        self.require_unlocked()
        plugin_before = self.pid(LISTENER_PROCESS)
        session, _, _ = self.paused_session()
        host_pid = self.pid(HOST_PACKAGE)
        expect(host_pid is not None, "AutoJs6 is not running")
        killed_at = time.monotonic()
        self.host.run("p72-kill-host.js")
        try:
            session.client.socket.settimeout(20.0)
            try:
                session.client.await_event("terminated", 20.0)
            except Exception as error:  # noqa: BLE001 - reported with the PIDs.
                raise CheckFailed(f"no terminated within 20 s after the kill (AutoJs6 PID {host_pid} -> {self.pid(HOST_PACKAGE)}, "
                                  f"listener {plugin_before} -> {self.pid(LISTENER_PROCESS)}; {type(error).__name__})") from error
            ended = time.monotonic() - killed_at
        finally:
            session.close()
        plugin_after = self.pid(LISTENER_PROCESS)
        expect(plugin_after == plugin_before, f"the listener process changed: {plugin_before}->{plugin_after}")
        # A new session while AutoJs6 is gone: initialize (or the launch) is refused with host_unavailable.
        # zh-CN: AutoJs6 不在时的新会话: initialize (或启动) 以 host_unavailable 被拒.
        try:
            meanwhile = Session(self.port)
        except CheckFailed as refusal:
            refused_at, reason = "initialize", str(refusal)
        else:
            try:
                response = meanwhile.client.call("launch", {"program": self.host.remote("p72-launch.js")})
                expect(response.get("success") is False, "a launch succeeded while AutoJs6 was killed")
                refused_at = "launch"
                reason = ((response.get("body") or {}).get("error") or {}).get("format") or str(response.get("message"))
            finally:
                meanwhile.close()
        expect("host_unavailable" in reason or "AutoJs6" in reason, f"refused for another reason: {reason[:120]}")
        restarted_at = time.monotonic()
        self.launch_host()
        recovered, last = None, ""
        while time.monotonic() - restarted_at < 90.0:
            time.sleep(3.0)
            try:
                after = self.launch_and_stop()
                recovered = time.monotonic() - restarted_at
                break
            except Exception as error:  # noqa: BLE001 - retried until AutoJs6 is back.
                last = f"{type(error).__name__}: {str(error)[:120]}"
        expect(recovered is not None, f"no session within 90 s after AutoJs6 started again ({last})")
        return (f"session terminated {ended:.1f} s after the kill, listener PID unchanged, a new session meanwhile was refused at {refused_at} (host_unavailable); "
                f"AutoJs6 started again, {after} after {recovered:.1f} s")

    def plugin_kill(self, background: bool = False) -> str:
        self.require_unlocked()
        self.launch_host()
        time.sleep(3.0)
        if background:
            self.adb("input keyevent KEYCODE_HOME")
            time.sleep(3.0)
        before = self.pid(LISTENER_PROCESS)
        expect(before is not None, "the listener process is not running")
        if self.arguments.release and background and self.listener_in_foreground():
            raise Skipped("release build: the listener runs as a foreground service with AutoJs6 in the background, so Android "
                          "would show its crash dialog for am crash and keep the process until the dialog closes; no other way "
                          "to end a release build's process without root (covered by the debug runs with SIGKILL)")
        self.device.adb("logcat", "-c", check=False)
        killed_at = time.monotonic()
        if self.arguments.release:
            # A release build has no E2E receiver and shell cannot signal another app's process, so `am crash <pid>`
            # (Android 10+) ends the listener process abruptly instead. zh-CN: release 包没有 E2E 接收器, shell 也不能向其他应用的
            # 进程发信号, 所以改用 `am crash <pid>` (Android 10+) 让监听进程突然结束.
            # The crash is handled asynchronously, so the probe waits for the old process to exit.
            # zh-CN: 崩溃是异步处理的, 所以先等旧进程退出再探测.
            answer = self.adb(f"am crash {before}")
            expect("Exception" not in answer and "Unknown" not in answer, f"am crash failed ({answer[-80:]})")
            while time.monotonic() - killed_at < 15.0 and self.pid(LISTENER_PROCESS) == before:
                time.sleep(0.5)
            expect(self.pid(LISTENER_PROCESS) != before, f"the listener process {before} did not exit within 15 s of am crash")
            how = f"ended by am crash, gone after {time.monotonic() - killed_at:.1f} s"
        else:
            answer = self.adb(f"am broadcast -n {RECEIVER} -a {ACTION_KILL}")
            expect("ok killing" in answer, f"the debug receiver did not answer KILL ({answer[-80:]})")
            how = "SIGKILL by the debug receiver"
        back, last = None, ""
        limit = 120.0 if background else 60.0
        while time.monotonic() - killed_at < limit:
            time.sleep(1.0)
            ready, last = self.host.probe(self.port, 2.0)
            if ready:
                back = time.monotonic() - killed_at
                break
        log = self.device.adb("logcat", "-d", "-v", "brief", check=False)
        prevented = sum(1 for line in log.splitlines() if "prevent start" in line and PLUGIN_PACKAGE in line)
        woke = sum(1 for line in log.splitlines() if "WakeActivity" in line and PLUGIN_PACKAGE in line and "START" in line)
        after = self.pid(LISTENER_PROCESS)
        expect(after != before, f"the listener process was not replaced (PID {before} -> {after})")
        where = "AutoJs6 in the background" if background else "AutoJs6 in front"
        expect(back is not None, f"{where}: the listener did not come back within {limit:.0f} s ({last}); prevent start lines={prevented}, wake starts={woke}")
        result = self.launch_and_stop()
        return (f"{where}: listener PID {before}->{after} ({how}), back after {back:.1f} s (wake activity starts={woke}, prevent start lines={prevented}); {result}")


def write_report(gate: Gate, directory: Path, info: dict[str, Any]) -> list[Path]:
    date = datetime.date.today().strftime("%Y%m%d")
    stem = f"p72-stability-{info['model']}-{info['hostVersionCode']}-{date}" + (f"-{info['label']}" if info.get("label") else "")
    directory.mkdir(parents=True, exist_ok=True)
    counts: dict[str, int] = {}
    for entry in gate.results:
        counts[entry["status"]] = counts.get(entry["status"], 0) + 1
    json_path = directory / f"{stem}.json"
    json_path.write_text(json.dumps({**info, "counts": counts, "checks": gate.results}, ensure_ascii=False, indent=2) + LF, encoding="utf-8", newline=LF)
    lines = [
        f"# 3-Probe Debugger P7.2 stability gate: {info['model']} (Android {info['release']}, API {info['sdk']}{info['system']})",
        "",
        f"- Date: {info['date']}; script `tools/e2e/check_p72_stability.py` (checks: {', '.join(info['checks'])}"
        + (f"; idle {info['idleMinutes']} min, Doze {'simulated' if info['doze'] else 'not simulated'}" if "idle" in info["checks"] else "")
        + ").",
        f"- AutoJs6 versionCode {info['hostVersionCode']}; plugin {info['plugin']} ({info.get('build', 'debug')} build); power: {info['power']}.",
        "- Counts: " + ", ".join(f"{key} {value}" for key, value in sorted(counts.items())) + ".",
        "",
        "| Check | Status | s | Detail |",
        "|---|---|---|---|",
    ]
    for entry in gate.results:
        lines.append(f"| {entry['check']} | {entry['status']} | {entry['seconds']} | {str(entry['detail']).replace('|', '/')} |")
    lines.append("")
    md_path = directory / f"{stem}.md"
    md_path.write_text(LF.join(lines), encoding="utf-8", newline=LF)
    return [md_path, json_path]


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(LF, 1)[0])
    parser.add_argument("--serial", required=True)
    parser.add_argument("--only", type=lambda text: [item.strip() for item in text.split(",") if item.strip()], default=list(CHECKS))
    parser.add_argument("--idle-minutes", type=float, default=60.0)
    parser.add_argument("--doze", action="store_true", help="simulate Doze during the idle wait (reset at the end)")
    parser.add_argument("--report", type=Path, help="directory for the Markdown and JSON report")
    parser.add_argument("--label", default="", help="suffix of the report name")
    parser.add_argument("--release", action="store_true",
                        help="the installed plugin is a release build: plugin-kill uses `am crash <pid>` instead of the debug receiver; "
                             "plugin-kill-background is SKIP while the listener is a foreground service")
    arguments = parser.parse_args(argv)
    unknown = [name for name in arguments.only if name not in CHECKS]
    if unknown:
        parser.error(f"unknown checks: {', '.join(unknown)}")

    device = Device(arguments.serial)
    gate = Gate(device, arguments)
    host = gate.host
    props = {key: device.adb("shell", f"getprop {key}", check=False).strip() for key in
             ("ro.product.model", "ro.build.version.release", "ro.build.version.sdk", "ro.mi.os.version.name", "ro.build.version.oplusrom")}
    system = f", HyperOS {props['ro.mi.os.version.name']}" if props["ro.mi.os.version.name"] else (
        f", ColorOS {props['ro.build.version.oplusrom']}" if props["ro.build.version.oplusrom"] else "")
    plugin_dump = device.adb("shell", f"dumpsys package {PLUGIN_PACKAGE}", check=False)
    plugin_name = next((line.split("=", 1)[1].strip() for line in plugin_dump.splitlines() if line.strip().startswith("versionName=")), "?")
    plugin_code = re.search(r"versionCode=(\d+)", plugin_dump)
    power = device.adb("shell", "dumpsys battery", check=False)
    powered = [kind for kind in ("AC", "USB", "Wireless") if re.search(rf"{kind} powered: true", power)]
    info: dict[str, Any] = {
        "model": props["ro.product.model"].replace(" ", "_") or arguments.serial, "release": props["ro.build.version.release"],
        "sdk": props["ro.build.version.sdk"], "system": system, "date": datetime.datetime.now().strftime("%Y-%m-%d %H:%M"),
        "hostVersionCode": host.version(), "plugin": f"{plugin_name} ({plugin_code.group(1) if plugin_code else '?'})",
        "checks": arguments.only, "idleMinutes": arguments.idle_minutes, "doze": arguments.doze,
        "build": "release" if arguments.release else "debug",
        "power": ("on " + "/".join(powered) + " power") if powered else "battery",
        "label": re.sub(r"[^0-9A-Za-z_-]", "", arguments.label),
    }
    host.push(SCRIPTS)
    try:
        gate.run("restriction", gate.restriction)
        if "restriction" not in arguments.only:
            gate.results.pop()
        state = gate.open()
        print(f"INFO listener: {state}", flush=True)
        checks = {"idle": gate.idle, "host-kill": gate.host_kill, "plugin-kill": gate.plugin_kill,
                  "plugin-kill-background": lambda: gate.plugin_kill(background=True)}
        for name in CHECKS[1:]:
            if name in arguments.only:
                gate.run(name, checks[name])
    finally:
        for local in gate.forwards:
            host.unforward(local)
        closed = host.close_listener()
        print(f"INFO close-listener: {'closed, Plugin Center choice restored' if closed else 'still answering or not restored'}", flush=True)
        host.remove_files()
    if arguments.report:
        for path in write_report(gate, arguments.report, info):
            print(f"INFO report: {path.name}", flush=True)
    failed = [entry["check"] for entry in gate.results if entry["status"] == "FAIL"]
    print(f"RESULT {'FAIL' if failed else 'PASS'} (" + ", ".join(
        f"{status} {sum(1 for entry in gate.results if entry['status'] == status)}" for status in ("PASS", "FAIL", "RESTRICTED", "SKIP")) + ")", flush=True)
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
