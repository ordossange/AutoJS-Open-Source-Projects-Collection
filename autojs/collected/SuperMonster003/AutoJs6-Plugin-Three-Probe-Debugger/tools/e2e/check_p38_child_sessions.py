# -*- coding: utf-8 -*-
"""Device check of child scripts (roadmap P3.8) against a real AutoJs6 (Rhino).

It expects AutoJs6 with the debugging service (host build 6641 or later, contract version 1, feature
`child_sessions`) and installs the plugin debug APK unless `--no-install`. Like `check_p33_real_host.py` it pushes two
small scripts to `/sdcard/Download/probe-p38-real` (a parent that runs a child with `engines.execScriptFile`, a child
with a `debugger` statement), opens the debugging service through a script run by `RunIntentActivity`, forwards the DAP
port and checks:

- `join-by-default`: a client without `supportsStartDebuggingRequest` asks for `childSessions`; it gets the fallback
  notice, the child joins its session (the stop on the `debugger` line is on a thread named "<script> / <thread>").
- `child-session`: a client with `supportsStartDebuggingRequest` gets `startDebugging` (attach by `targetId`); a second
  connection attaches, stops on the child's `debugger` line, and its session ends with the child.
- `refused-joins-later` (with `--slow`): a refused `startDebugging` shows the notice and AutoJs6 joins the child to the
  parent session after its hold (30 s).

It never taps the screen and prints one `PASS` / `FAIL` / `SKIP` line per check with key numbers only (no script
source), then `RESULT PASS` or `RESULT FAIL` (exit code 1). At the end it stops the scripts it started, turns the
debugging service off, restores the Plugin Center choice and removes the forward and the pushed files.

zh-CN: 对真实 AutoJs6 (Rhino) 检查子脚本 (路线图 P3.8). 需要已装带调试服务的 AutoJs6 (宿主构建 6641 及以上, 契约版本 1, 特性
`child_sessions`), 除非 `--no-install` 会安装插件 debug 包. 与 `check_p33_real_host.py` 相同, 它把两个小脚本推到
`/sdcard/Download/probe-p38-real` (用 `engines.execScriptFile` 运行子脚本的父脚本, 含 `debugger` 语句的子脚本), 经 `RunIntentActivity` 运行的
脚本打开调试服务, 转发 DAP 端口, 然后检查: `join-by-default`: 没有 `supportsStartDebuggingRequest` 的客户端要求 `childSessions` 时收到回落提示,
子脚本并入其会话 (停在 `debugger` 行的线程名为 "<脚本> / <线程>"); `child-session`: 有 `supportsStartDebuggingRequest` 的客户端收到
`startDebugging` (按 `targetId` 附加), 第二个连接附加后停在子脚本的 `debugger` 行, 子脚本结束时该会话结束; `refused-joins-later` (带 `--slow`
时): 拒绝 `startDebugging` 后收到提示, AutoJs6 在持有期 (30 s) 之后把子脚本并入父会话. 不点按屏幕, 每项一行 `PASS` / `FAIL` / `SKIP` 与关键
数值 (不含脚本源码), 最后 `RESULT PASS` 或 `RESULT FAIL` (退出码 1). 结束时停止它启动的脚本, 关闭调试服务, 恢复插件中心的选择, 移除转发与
推送的文件.

Usage:
  py tools/e2e/check_p38_child_sessions.py --serial <serial> [--apk <plugin-debug.apk>] [--no-install] [--slow]
"""

from __future__ import annotations

import argparse
import socket
import sys
import time
from pathlib import Path
from typing import Any, Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))
from check_p32_transport import Device, default_apk  # noqa: E402
from check_p33_real_host import DAP_PORT, RealHost  # noqa: E402
from check_p33_requests import Session, expect  # noqa: E402
from dap_client import DapClient, encode_message  # noqa: E402

DIR = "/sdcard/Download/probe-p38-real"
SCRIPTS: dict[str, list[str]] = {
    "parent.js": [f'engines.execScriptFile("{DIR}/child.js");', "sleep(90000);"],
    "child.js": ["var marker = 1;", "debugger;", "marker = 2;"],
}
CHILD_LINE = 2
FALLBACK_NOTICE = "does not support the startDebugging request"
REFUSED_NOTICE = "did not start a debug session for the child script"


def await_reverse_request(client: DapClient, command: str, timeout: float) -> dict[str, Any]:
    """The next reverse request [command]; events read meanwhile are kept. zh-CN: 下一个反向请求 [command]; 途中读到的事件保留."""
    deadline = time.monotonic() + timeout
    while time.monotonic() < deadline:
        try:
            message = client.next()
        except socket.timeout:
            continue
        if message.get("type") == "event":
            client.events.append(message)
        elif message.get("type") == "request" and message.get("command") == command:
            return message
    raise TimeoutError(f"no {command} request within {timeout:.0f} s; saw {client.event_names()[-8:]}")


def answer(client: DapClient, request: dict[str, Any], success: bool, message: str | None = None) -> None:
    response: dict[str, Any] = {
        "seq": client.next_seq, "type": "response", "request_seq": request.get("seq"), "success": success,
        "command": request.get("command"),
    }
    client.next_seq += 1
    if message:
        response["message"] = message
    client.raw(encode_message(response))


def initialized(port: int, start_debugging: bool) -> Session:
    """A session whose `initialize` says whether the client supports `startDebugging`.
    zh-CN: 一个会话, 其 `initialize` 说明客户端是否支持 `startDebugging`."""
    session = Session.__new__(Session)
    session.client = DapClient(port, timeout=10.0)
    response = session.client.initialize(supportsStartDebuggingRequest=start_debugging)
    expect(response.get("success") is True, f"initialize answered {response.get('message')}")
    session.capabilities = response.get("body") or {}
    return session


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(chr(10) * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--slow", action="store_true", help="also check a refused startDebugging (waits for the 30 s hold)")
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

    def open_session(start_debugging: bool) -> Session:
        session = initialized(port, start_debugging)
        session.client.socket.settimeout(5.0)
        sessions.append(session)
        return session

    def child_stop(session: Session, timeout: float) -> tuple[int, str, dict[str, Any]]:
        """The stop on the child's `debugger` line: thread id, thread name and top frame.
        zh-CN: 停在子脚本 `debugger` 行: 线程 id, 线程名与顶帧."""
        stop = session.stopped("pause", timeout=timeout)
        thread = stop["threadId"]
        names = {entry.get("id"): entry.get("name") for entry in session.ok("threads").get("threads") or []}
        top = session.frames(thread)[0]
        expect(top.get("line") == CHILD_LINE and str((top.get("source") or {}).get("path", "")).endswith("/child.js"),
               f"top frame line={top.get('line')} source={(top.get('source') or {}).get('name')}")
        return thread, str(names.get(thread)), top

    def join_by_default() -> object:
        parent = open_session(start_debugging=False)
        parent.start("launch", {"program": host.remote("parent.js"), "childSessions": True})
        expect(any(FALLBACK_NOTICE in text for text in parent.client.output_texts()), "no fallback notice")
        thread, name, _ = child_stop(parent, 30.0)
        expect(" / " in name and "child" in name, f"thread name {name}")
        parent.ok("continue", {"threadId": thread})
        parent.client.await_event("thread", 15.0, lambda body: body.get("reason") == "exited" and body.get("threadId") == thread)
        expect("terminated" not in parent.client.event_names(), "the child's end ended the parent session")
        return f"notice shown, child stop line={CHILD_LINE} thread={name!r}, child ended, parent still running"

    def child_session() -> object:
        parent = open_session(start_debugging=True)
        parent.start("launch", {"program": host.remote("parent.js"), "childSessions": True})
        expect(not any(FALLBACK_NOTICE in text for text in parent.client.output_texts()), "fallback notice although both sides support child sessions")
        request = await_reverse_request(parent.client, "startDebugging", 30.0)
        request_arguments = request.get("arguments") or {}
        configuration = request_arguments.get("configuration") or {}
        expect(request_arguments.get("request") == "attach" and str(configuration.get("targetId", "")).startswith("rhino:"),
               f"startDebugging request={request_arguments.get('request')} targetId={configuration.get('targetId')}")
        child = open_session(start_debugging=True)
        child.start("attach", configuration)
        answer(parent.client, request, True)
        thread, name, _ = child_stop(child, 30.0)
        child.ok("continue", {"threadId": thread})
        code = child.exit_code()
        parent_stops = [event for event in parent.client.events if event.get("event") == "stopped"]
        expect(not parent_stops, f"the parent session saw {len(parent_stops)} stops")
        return f"startDebugging attach {configuration.get('targetId')} name={configuration.get('name')!r}, child stop line={CHILD_LINE} thread={name!r}, child exit={code}"

    def refused_joins_later() -> object:
        parent = open_session(start_debugging=True)
        parent.start("launch", {"program": host.remote("parent.js"), "childSessions": True})
        request = await_reverse_request(parent.client, "startDebugging", 30.0)
        answer(parent.client, request, False, "refused by the e2e check")
        parent.client.await_event("output", 10.0, lambda body: REFUSED_NOTICE in str(body.get("output", "")))
        started = time.monotonic()
        thread, name, _ = child_stop(parent, 60.0)
        waited = time.monotonic() - started
        expect(" / " in name, f"thread name {name}")
        parent.ok("continue", {"threadId": thread})
        return f"notice shown, child joined after {waited:.0f} s, stop line={CHILD_LINE} thread={name!r}"

    try:
        if opened:
            check("join-by-default", join_by_default)
            check("child-session", child_session)
            if arguments.slow:
                check("refused-joins-later", refused_joins_later)
            else:
                report("SKIP", "refused-joins-later", "needs --slow (waits for the 30 s hold)")
    finally:
        host.unforward(port)
        closed = host.close_listener()
        report("PASS" if closed else "FAIL", "close-listener",
               "no DAP answer after the switch was turned off, Plugin Center choice restored" if closed else "still answering or not restored")
        host.remove_files()

    print("RESULT FAIL" if failures else "RESULT PASS", flush=True)
    return 1 if failures else 0


if __name__ == "__main__":
    sys.exit(main())
