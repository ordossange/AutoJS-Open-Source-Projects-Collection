# -*- coding: utf-8 -*-
"""Which `continued` events a client gets, and in which order, on a real AutoJs6 (3-Probe Debugger Q232 A, T307 - T309).

AutoJs6 answers a continue or a step after it let the thread go and sends its Continued event on another Binder callback,
so the plugin used to pass on a `continued` that could come after the next `stopped` (the IDE then showed a running script
that was stopped), and a `stopped` could come before the response of the `next` that caused it. Since Q232 A the plugin
sends no `continued` for the client's own continue / next / stepIn / stepOut (T307), lets a stop wait for the response that
caused it (T308), and still tells the client about continues it did not ask for (T309: the phone's Continue; the UI thread
let go after its pause time).

Rows:
- `js-cycle` / `ts-cycle` (Rhino JavaScript / TypeScript, a file launched by its device path): from the breakpoint at line 7
  of a loop, `--cycles` times the six commands `next` (8), `continue` (breakpoint 7), `stepIn` (add:2), `next` (add:3),
  `stepOut` (8), `continue` (breakpoint 7); every stop is checked by its line, every response must come before the stop it
  caused, and the session must get no `continued` at all; then the breakpoint is removed and the script runs to its end.
- `ui-timeout`: the paused UI thread of a `"ui"` script goes on by itself after 1 s: the client gets one `continued`
  (all threads), after the `stopped`, with the notice of the debug console.
- `phone-continue`: the Continue action of the pause notice (through the debug-only `E2eControlReceiver` `CONTINUE`, the
  same call): the client gets exactly one `continued` and it comes before the next stop at the breakpoint.

Needs AutoJs6 with the debugging service (host build 6641 or later) and, for `ts-cycle`, the TypeScript Engine plugin
(0.7.0 or later); installs the plugin debug APK unless `--no-install`. Never taps the screen; prints one `PASS` / `FAIL` /
`SKIP` line per row with the numbers (commands, stops before their response, `continued` events), then `RESULT PASS` or
`RESULT FAIL` (exit code 1). Lines hold no token or script source. At the end it closes the debugging service, puts the
Plugin Center choice back and removes the forward and the pushed files.

zh-CN: 在真实 AutoJs6 上检查客户端收到哪些 `continued` 事件以及顺序 (3-Probe Debugger Q232 A, T307 - T309). AutoJs6 在放行线程之后才应答继续或单步,
Continued 事件走另一条 Binder 回调, 所以插件以前转发的 `continued` 可能排在下一次 `stopped` 之后 (IDE 于是把已停下的脚本显示为运行中), `stopped`
也可能先于引起它的 `next` 的应答. Q232 A 起插件不再为客户端自己的 continue / next / stepIn / stepOut 发 `continued` (T307), 停下等引起它的应答发出后再发
(T308), 不是客户端请求的继续仍然告诉客户端 (T309: 手机上的 "继续"; UI 线程暂停时间到后被放行). 各行: `js-cycle` / `ts-cycle` (Rhino JavaScript /
TypeScript, 以设备路径启动文件): 从循环第 7 行的断点开始, 把六个命令 `next` (8), `continue` (断点 7), `stepIn` (add:2), `next` (add:3), `stepOut` (8),
`continue` (断点 7) 执行 `--cycles` 轮; 核对每次停下的行, 每个应答都必须先于它引起的停下, 整个会话不得收到任何 `continued`; 然后移除断点, 脚本运行到结束.
`ui-timeout`: `"ui"` 脚本暂停的 UI 线程 1 秒后自行继续: 客户端在 `stopped` 之后收到一个 `continued` (全部线程), 调试控制台有提示. `phone-continue`:
暂停通知的 "继续" (经仅 debug 构建才有的 `E2eControlReceiver` 的 `CONTINUE`, 同一调用): 客户端恰好收到一个 `continued`, 且在下一次停在断点之前.
需要带调试服务的 AutoJs6 (宿主构建 6641 及以上), `ts-cycle` 还需要 TypeScript Engine 插件 (0.7.0 及以上); 除非 `--no-install` 会安装插件 debug 包.
不点按屏幕, 每行输出 `PASS` / `FAIL` / `SKIP` 与数值 (命令数, 早于应答的停下数, `continued` 事件数), 最后 `RESULT PASS` 或 `RESULT FAIL` (退出码 1).
输出不含令牌与脚本源码. 结束时关闭调试服务, 恢复插件中心的选择, 移除转发与推送的文件.

Usage:
  py tools/e2e/check_continued.py --serial <serial> [--apk <plugin-debug.apk>] [--no-install] [--cycles 20]
      [--only js-cycle,ts-cycle,ui-timeout,phone-continue]
"""

from __future__ import annotations

import argparse
import re
import socket
import sys
import time
from pathlib import Path
from typing import Any

sys.path.insert(0, str(Path(__file__).resolve().parent))

from check_p32_transport import PLUGIN_PACKAGE, RECEIVER, Device, default_apk  # noqa: E402
from check_p33_real_host import DAP_PORT, TYPESCRIPT_PACKAGE, RealHost  # noqa: E402
from check_p33_requests import Session  # noqa: E402

DIR = "/sdcard/Download/probe-continued"
LF = chr(10)
ACTION_CONTINUE = f"{PLUGIN_PACKAGE}.e2e.CONTINUE"
ROWS = ("js-cycle", "ts-cycle", "ui-timeout", "phone-continue")
BREAKPOINT = 7
SAMPLES: dict[str, list[str]] = {
    "cycle.js": [
        "function add(x, y) {",                     # 1
        "  var sum = x + y;",                       # 2: stepIn
        "  return sum;",                            # 3
        "}",                                        # 4
        "var total = 0;",                           # 5
        "for (var i = 0; i < 1000; i++) {",         # 6
        "  total = add(total, i);",                 # 7: breakpoint
        "  total = total % 1000;",                  # 8: next, stepOut
        "}",                                        # 9
        'console.log("js " + total);',              # 10
    ],
    "cycle.ts": [
        "function add(x: number, y: number): number {",
        "  const sum: number = x + y;",
        "  return sum;",
        "}",
        "let total: number = 0;",
        "for (let i: number = 0; i < 1000; i++) {",
        "  total = add(total, i);",
        "  total = total % 1000;",
        "}",
        'console.log("ts " + total);',
    ],
    "ui-loop.js": ['"ui";', "var ticks = 0;", "setInterval(function () {", "  ticks++;", "}, 50);"],
}
# The six commands of one cycle and where each stops (`function:line` inside add). zh-CN: 一轮的六个命令与各自的停靠位置 (add 内写作 `函数:行号`).
CYCLE: list[tuple[str, str]] = [
    ("next", "8"),
    ("continue", "breakpoint 7"),
    ("stepIn", "add:2"),
    ("next", "add:3"),
    ("stepOut", "8"),
    ("continue", "breakpoint 7"),
]


def package_version(device: Device, package: str) -> tuple[str | None, int | None]:
    dump = device.adb("shell", f"dumpsys package {package}", check=False)
    name = next((line.split("=", 1)[1].strip() for line in dump.splitlines() if line.strip().startswith("versionName=")), None)
    code = re.search(r"versionCode=(\d+)", dump)
    return name, int(code.group(1)) if code else None


class RowFailed(Exception):
    """A row saw a wrong order, line or event. zh-CN: 某行看到了错误的顺序, 行号或事件."""


def read_until(session: Session, accept: Any, timeout: float) -> dict[str, Any]:
    """Reads messages until an event that [accept] takes (it gets the whole event) is among the events; returns it.
    zh-CN: 读取消息, 直到事件列表中出现被 [accept] 接受的事件 (参数为整个事件), 返回该事件."""
    client = session.client
    deadline = time.monotonic() + timeout
    start = client.event_cursor
    while True:
        for index in range(start, len(client.events)):
            event = client.events[index]
            if accept(event):
                client.event_cursor = index + 1
                return event
        if time.monotonic() > deadline:
            raise TimeoutError(f"no matching event within {timeout:.0f} s; saw {client.event_names()[-8:]}")
        client.socket.settimeout(max(0.1, min(1.0, deadline - time.monotonic())))
        try:
            message = client.next()
        except socket.timeout:
            continue
        if message.get("type") == "event":
            client.events.append(message)


def stop_or_end(session: Session, timeout: float = 30.0) -> dict[str, Any]:
    return read_until(session, lambda event: event.get("event") in ("stopped", "exited"), timeout)


def location(session: Session, thread: int, name: str) -> str:
    session.client.socket.settimeout(30.0)
    frame = (session.frames(thread) or [{}])[0]
    source = (frame.get("source") or {}).get("name")
    function = frame.get("name")
    where = str(frame.get("line"))
    if function and function != "<anonymous>":
        where = f"{function}:{where}"
    return where if source == name else f"{source}:{where}"


def response_index(trace: list[tuple[str, str, Any]], seq: int) -> int:
    return next(index for index, item in enumerate(trace) if item[0] == "response" and item[2] == seq)


def cycle_row(host: RealHost, port: int, name: str, cycles: int) -> str:
    """`js-cycle` / `ts-cycle`. zh-CN: `js-cycle` / `ts-cycle`."""
    program = host.remote(name)
    session = Session(port)
    try:
        session.client.socket.settimeout(90.0)
        source = {"path": program, "name": name}
        session.start("launch", {"program": program}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": source, "breakpoints": [{"line": BREAKPOINT}]}))
        first = stop_or_end(session, 90.0)
        body = first.get("body") or {}
        if first.get("event") != "stopped" or body.get("reason") != "breakpoint":
            raise RowFailed(f"first stop {first.get('event')} {body.get('reason')}")
        thread = body["threadId"]
        if location(session, thread, name) != str(BREAKPOINT):
            raise RowFailed(f"first stop at {location(session, thread, name)}")
        commands = 0
        early = 0
        late = 0
        wrong: list[str] = []
        trace = session.client.trace
        windows: list[tuple[int, int]] = []
        for cycle in range(cycles):
            for command, expected in CYCLE:
                mark = len(trace)
                if windows:
                    windows[-1] = (windows[-1][0], mark)
                seq = session.client.request(command, {"threadId": thread})
                response = session.client.response(seq)
                if response.get("success") is not True:
                    raise RowFailed(f"cycle {cycle} {command} answered {response.get('message')}")
                event = stop_or_end(session)
                stop = event.get("body") or {}
                if event.get("event") != "stopped":
                    raise RowFailed(f"cycle {cycle} {command}: the script ended")
                where = location(session, thread, name)
                seen = where if stop.get("reason") == "step" else f"{stop.get('reason')} {where}"
                if seen != expected:
                    wrong.append(f"{cycle}.{command} {seen} (expected {expected})")
                stopped_at = next(index for index in range(mark, len(trace)) if trace[index][:2] == ("event", "stopped"))
                if stopped_at < response_index(trace, seq):
                    early += 1
                windows.append((stopped_at, len(trace)))
                commands += 1
        windows[-1] = (windows[-1][0], len(trace))
        # A `continued` after the stop of its command and before the next command (the IDE then shows a stopped script as
        # running). zh-CN: 排在本命令的停下之后, 下一个命令之前的 `continued` (IDE 因而把停下的脚本显示为运行中).
        late = sum(1 for start, end in windows for item in trace[start:end] if item[:2] == ("event", "continued"))
        session.ok("setBreakpoints", {"source": source, "breakpoints": []})
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        continued = sum(1 for item in trace if item[:2] == ("event", "continued"))
        problems = []
        if wrong:
            problems.append(f"{len(wrong)} wrong stops, first {wrong[:3]}")
        if early:
            problems.append(f"{early} stops before their response")
        if continued:
            problems.append(f"{continued} continued events, {late} of them after the stop of their command")
        if code != 0:
            problems.append(f"exit {code}")
        if problems:
            raise RowFailed(f"{commands} commands: " + "; ".join(problems))
        return f"{commands} commands ({cycles} x next / continue / stepIn / next / stepOut / continue), every stop on its line, " \
               f"0 stops before their response, 0 continued, exit {code}"
    finally:
        session.close()


def ui_timeout_row(host: RealHost, port: int) -> str:
    session = Session(port)
    try:
        session.client.socket.settimeout(30.0)
        session.start("launch", {"program": host.remote("ui-loop.js"), "uiThreadPauseTimeoutMs": 1000})
        thread = session.client.await_event("thread", timeout=30.0).get("threadId")
        time.sleep(1.0)
        session.ok("pause", {"threadId": thread})
        started = time.monotonic()
        session.stopped("pause", timeout=30.0)
        continued = session.client.await_event("continued", timeout=8.0)
        resumed_ms = (time.monotonic() - started) * 1000
        trace = session.client.trace
        stopped_at = max(index for index, item in enumerate(trace) if item[:2] == ("event", "stopped"))
        continued_at = max(index for index, item in enumerate(trace) if item[:2] == ("event", "continued"))
        notices = session.outputs("important", 2)
        session.ok("terminate")
        code = session.exit_code()
        count = sum(1 for item in trace if item[:2] == ("event", "continued"))
        if continued.get("threadId") != thread or continued.get("allThreadsContinued") is not True or count != 1 or continued_at < stopped_at:
            raise RowFailed(f"continued={continued} count={count} after-stop={continued_at > stopped_at}")
        return f"1 continued (thread {thread}, allThreadsContinued) {resumed_ms:.0f} ms after the stop, after it, notices={len(notices)} exit={code}"
    finally:
        session.close()


def phone_continue_row(host: RealHost, device: Device, port: int) -> str:
    name = "cycle.js"
    program = host.remote(name)
    session = Session(port)
    try:
        session.client.socket.settimeout(90.0)
        source = {"path": program, "name": name}
        session.start("launch", {"program": program}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": source, "breakpoints": [{"line": BREAKPOINT}]}))
        thread = session.stopped("breakpoint", timeout=90.0)["threadId"]
        rounds = 0
        for _ in range(5):
            time.sleep(0.5)  # the pause notice is recorded with its frame. zh-CN: 暂停记录连同栈帧写好.
            mark = len(session.client.trace)
            answer = device.adb("shell", f"am broadcast -n {RECEIVER} -a {ACTION_CONTINUE} --ei thread {thread}", timeout=60)
            if "ok continue" not in answer:
                raise RowFailed(f"CONTINUE answered {answer.strip()[-160:]}")
            stop = read_until(session, lambda event: event.get("event") in ("stopped", "exited"), 30.0)
            if stop.get("event") != "stopped":
                raise RowFailed("the script ended")
            time.sleep(0.3)  # a late second `continued` would arrive now. zh-CN: 迟到的第二个 `continued` 会在此时到达.
            session.client.socket.settimeout(0.3)
            try:
                while True:
                    message = session.client.next()
                    if message.get("type") == "event":
                        session.client.events.append(message)
            except socket.timeout:
                pass
            session.client.socket.settimeout(30.0)
            window = session.client.trace[mark:]
            names = [item[1] for item in window if item[0] == "event"]
            if names.count("continued") != 1 or names.index("continued") > names.index("stopped"):
                raise RowFailed(f"round {rounds}: events {names}")
            rounds += 1
        session.ok("terminate")
        code = session.exit_code()
        return f"{rounds} phone continues: each 1 continued before the next breakpoint stop, terminate exit={code}"
    finally:
        session.close()


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(LF * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--cycles", type=int, default=20, help="cycles of six commands per engine (default 20)")
    parser.add_argument("--only", default="", help="rows to run, e.g. js-cycle,phone-continue")
    arguments = parser.parse_args(argv)
    root = Path(__file__).resolve().parents[2]
    only = {item.strip() for item in arguments.only.split(",") if item.strip()}
    failures = 0

    def report(status: str, label: str, value: object) -> None:
        nonlocal failures
        failures += 1 if status == "FAIL" else 0
        print(f"{status} {label}: {value}", flush=True)

    device = Device(arguments.serial)
    device.adb("wait-for-device", timeout=300)
    host = RealHost(device, DIR)
    version = host.version()
    ts_name, ts_code = package_version(device, TYPESCRIPT_PACKAGE)
    report("PASS" if version and version >= 6641 else "FAIL", "host", f"versionCode={version}; TypeScript Engine "
           + (f"{ts_name} ({ts_code})" if ts_code else "not installed"))
    if not version or version < 6641:
        print("RESULT FAIL", flush=True)
        return 1
    if not arguments.no_install:
        apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        report("PASS", "install", apk.name)

    host.push(SAMPLES)
    state = host.open_listener()
    report("PASS" if state.startswith("RUNNING") else "FAIL", "switch", state or "open-listener.js wrote no result")
    port = host.forward(DAP_PORT)
    try:
        opened, detail = host.probe(port, 40.0)
        report("PASS" if opened else "FAIL", "open-listener", detail)
        if opened:
            for row in ROWS:
                if only and row not in only:
                    continue
                if row == "ts-cycle" and ts_code is None:
                    report("SKIP", row, "the TypeScript Engine plugin is not installed")
                    continue
                try:
                    if row == "js-cycle":
                        value = cycle_row(host, port, "cycle.js", arguments.cycles)
                    elif row == "ts-cycle":
                        value = cycle_row(host, port, "cycle.ts", arguments.cycles)
                    elif row == "ui-timeout":
                        value = ui_timeout_row(host, port)
                    else:
                        value = phone_continue_row(host, device, port)
                    report("PASS", row, value)
                except Exception as error:  # noqa: BLE001 - a crash in one row is that row's failure.
                    report("FAIL", row, f"{type(error).__name__}: {str(error)[:300]}")
    finally:
        host.unforward(port)
        closed = host.close_listener()
        report("PASS" if closed else "FAIL", "close-listener", "debugging service off, Plugin Center choice restored" if closed else "still answering or not restored")
        host.remove_files()
    print("RESULT FAIL" if failures else "RESULT PASS", flush=True)
    return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(main())
