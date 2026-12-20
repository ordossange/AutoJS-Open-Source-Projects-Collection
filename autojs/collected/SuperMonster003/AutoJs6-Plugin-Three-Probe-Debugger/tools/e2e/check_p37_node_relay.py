# -*- coding: utf-8 -*-
"""Device check of the Node.js Inspector relay of 3-Probe Debugger against a real AutoJs6 (roadmap P3.7).

It needs AutoJs6 with the debugging service (host build 6641 or later, contract version 1) and the Node.js runtime
plugin with debug launches (2.2.0, versionCode 397 or later, the first build that declares `inspectorDebugLaunch`) on one
device, and installs the plugin debug APK unless `--no-install`.
Like `check_p33_requests.py --host real` it pushes a small `.mjs` script to `/sdcard/Download/probe-p37-relay`, turns
the debugging service on through a script run by `RunIntentActivity`, and forwards the DAP port 8347 and the relay
port 8348. Over DAP it launches the script with `engine: node` and checks the `autojs6.nodeInspector` event and the
notice; through the forwarded relay it reads `/json/list`, opens the WebSocket like a CDP front end (one write per
frame), sends `Runtime.enable`, `Debugger.enable`, `Runtime.runIfWaitingForDebugger` and expects the first-line pause
of the entry script. After `Debugger.resume` the relay closes the front end once the default context ends (Q69 = A),
DAP reports exit code 0 and the relay answers 503 again. A second launch checks that `disconnect` ends the paused
script and the front end. A third one asks for a wait of 120 s (`waitForFrontendTimeoutMs`, roadmap Q235 / Q236) and
attaches after 45 s, past the default wait of 30 s; it also reports how `/json/list` names the waiting script. With an
AutoJs6 from before Q236 pass `--expect-wait-ms 30000`: the event has to report the default, and the script is attached
at once. A fourth one upgrades to WebSocket on the connection that asked for `/json/version` and `/json/list` before
(roadmap Q238), with the head of the upgrade in two writes, and expects what the first launch expects. Refusing LAN
connections belongs to roadmap P3.5 and is not checked here.

It never taps the screen and prints one `PASS` / `FAIL` line per check with key numbers only (no script source, no
Inspector id), then `RESULT PASS` or `RESULT FAIL` (exit code 1). At the end it turns the debugging service off, stops
scripts it left running, removes the forwards and the pushed files.

zh-CN: 对真实 AutoJs6 检查 3-Probe Debugger 的 Node.js Inspector 中继 (路线图 P3.7). 需要一台设备装有带调试服务的 AutoJs6 (宿主构建 6641
及以上, 契约版本 1) 与支持调试启动的 Node.js 运行时插件 (2.2.0 且 versionCode 397 及以上, 第一个声明 `inspectorDebugLaunch` 的构建), 除非 `--no-install` 会安装插件 debug 包. 与
`check_p33_requests.py --host real` 一样, 它把一个小 `.mjs` 脚本推到 `/sdcard/Download/probe-p37-relay`, 经 `RunIntentActivity` 运行的脚本
打开调试服务, 转发 DAP 端口 8347 与中继端口 8348. 经 DAP 以 `engine: node` 启动脚本, 检查 `autojs6.nodeInspector` 事件与提示; 经转发的
中继读取 `/json/list`, 像 CDP 前端那样打开 WebSocket (每帧一次写出), 发送 `Runtime.enable`, `Debugger.enable`,
`Runtime.runIfWaitingForDebugger`, 期望入口脚本首行暂停. `Debugger.resume` 之后, 默认上下文结束时中继关闭前端 (Q69 = A), DAP 报告退出码 0,
中继重新回答 503. 第二次启动检查 `disconnect` 结束已暂停的脚本与前端. 第三次启动要求等待 120 秒 (`waitForFrontendTimeoutMs`, 路线图 Q235 /
Q236), 在第 45 秒 (超过缺省的 30 秒) 才附加, 并报告 `/json/list` 如何称呼等待中的脚本; 宿主早于 Q236 时传 `--expect-wait-ms 30000`: 事件应报告缺省值,
随即附加. 第四次启动在先前请求过 `/json/version` 与 `/json/list` 的同一条连接上升级为 WebSocket (路线图 Q238), 升级请求头分两次写出, 期望与第一次
启动相同. 拒绝局域网连接属于路线图 P3.5, 这里不检查. 不点按屏幕, 每项输出一行
`PASS` / `FAIL` 与关键数值 (不含脚本源码与 Inspector id), 最后输出 `RESULT PASS` 或 `RESULT FAIL` (退出码 1). 结束时关闭调试服务, 停止留下的
脚本, 移除转发与推送的文件.

Usage:
  py tools/e2e/check_p37_node_relay.py --serial <device with AutoJs6 6641+ and Node.js 2.2.0 (397)+> [--apk ...] [--no-install]
"""

from __future__ import annotations

import argparse
import base64
import hashlib
import http.client
import json
import os
import re
import socket
import struct
import sys
import time
from pathlib import Path
from typing import Any, Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))

from check_p32_transport import Device, default_apk  # noqa: E402
from check_p33_real_host import DAP_PORT, RealHost  # noqa: E402
from check_p33_requests import Session, expect  # noqa: E402

NODE_PACKAGE = "io.github.supermonster003.autojs6.plugin.nodejs"
MIN_NODE_VERSION = (2, 2, 0)
RELAY_PORT = 8348
DIR = "/sdcard/Download/probe-p37-relay"
NODE_EVENT = "autojs6.nodeInspector"
FRONTEND_ATTACHED = "a CDP debugger attached"
WS_GUID = "258EAFA5-E914-47DA-95CA-C5AB0DC85B11"
OPCODE_TEXT, OPCODE_CLOSE, OPCODE_PING, OPCODE_PONG = 0x1, 0x8, 0x9, 0xA
CRLF = chr(13) + chr(10)

SCRIPTS: dict[str, list[str]] = {
    "relay.mjs": [
        "const marker = 1;",                     # 1: the first-line pause
        'console.log("relay " + marker);',       # 2
    ],
}


class CdpSocket:
    """A minimal WebSocket client as a CDP front end uses it: masked text frames, one write per frame.
    zh-CN: CDP 前端所用的最小 WebSocket 客户端: 掩码文本帧, 每帧一次写出."""

    def __init__(self, port: int, path: str, timeout: float = 20.0, host: str = "127.0.0.1",
                 kept: KeptConnection | None = None) -> None:
        # The end-to-end matrix (roadmap P7.1) reaches the relay at a LAN address too. zh-CN: 端到端矩阵 (路线图 P7.1) 也经局域网地址连接中继.
        self.socket = kept.socket if kept else socket.create_connection((host, port), timeout=timeout)
        self.buffer = b""
        self.next_id = 0
        key = base64.b64encode(os.urandom(16)).decode("ascii")
        head = CRLF.join([
            f"GET {path} HTTP/1.1", f"Host: {host}:{port}", "Upgrade: websocket", "Connection: Upgrade",
            f"Sec-WebSocket-Key: {key}", "Sec-WebSocket-Version: 13", "", "",
        ])
        if kept:
            # On a kept connection the head comes in two writes (roadmap Q238). zh-CN: 在保活的连接上分两次写出请求头 (路线图 Q238).
            self.socket.sendall(head[:40].encode("ascii"))
            time.sleep(0.2)
            head = head[40:]
        self.socket.sendall(head.encode("ascii"))
        while CRLF * 2 not in self.buffer.decode("latin-1"):
            self._fill()
        raw, self.buffer = self.buffer.split((CRLF * 2).encode("ascii"), 1)
        lines = raw.decode("latin-1").split(CRLF)
        expect(lines[0].split(" ")[1:2] == ["101"], f"upgrade answered {lines[0][:40]}")
        accept = base64.b64encode(hashlib.sha1((key + WS_GUID).encode("ascii")).digest()).decode("ascii")
        headers = {line.split(":", 1)[0].strip().lower(): line.split(":", 1)[1].strip() for line in lines[1:] if ":" in line}
        expect(headers.get("sec-websocket-accept") == accept, "wrong Sec-WebSocket-Accept")

    def _fill(self) -> None:
        chunk = self.socket.recv(65536)
        if not chunk:
            raise EOFError("the WebSocket stream ended")
        self.buffer += chunk

    def _take(self, count: int) -> bytes:
        while len(self.buffer) < count:
            self._fill()
        data, self.buffer = self.buffer[:count], self.buffer[count:]
        return data

    def send_frame(self, opcode: int, payload: bytes) -> None:
        mask = os.urandom(4)
        length = len(payload)
        if length < 126:
            header = struct.pack("!BB", 0x80 | opcode, 0x80 | length)
        elif length < 65536:
            header = struct.pack("!BBH", 0x80 | opcode, 0x80 | 126, length)
        else:
            header = struct.pack("!BBQ", 0x80 | opcode, 0x80 | 127, length)
        masked = bytes(byte ^ mask[index & 3] for index, byte in enumerate(payload))
        self.socket.sendall(header + mask + masked)

    def call(self, method: str, params: dict[str, Any] | None = None) -> int:
        self.next_id += 1
        self.send_frame(OPCODE_TEXT, json.dumps({"id": self.next_id, "method": method, "params": params or {}}).encode("utf-8"))
        return self.next_id

    def frame(self) -> tuple[int, bytes] | None:
        """The next whole message (opcode, payload); None when the stream ends. zh-CN: 下一条完整消息; 流结束时为 None."""
        try:
            first, second = self._take(2)
        except EOFError:
            return None
        length = second & 0x7F
        if length == 126:
            length = struct.unpack("!H", self._take(2))[0]
        elif length == 127:
            length = struct.unpack("!Q", self._take(8))[0]
        mask = self._take(4) if second & 0x80 else None
        payload = self._take(length)
        if mask:
            payload = bytes(byte ^ mask[index & 3] for index, byte in enumerate(payload))
        opcode = first & 0x0F
        if opcode == OPCODE_PING:
            self.send_frame(OPCODE_PONG, payload)
            return self.frame()
        return opcode, payload

    def await_message(self, accept: Callable[[dict[str, Any]], bool], timeout: float = 20.0) -> dict[str, Any]:
        deadline = time.monotonic() + timeout
        while time.monotonic() < deadline:
            next_frame = self.frame()
            expect(next_frame is not None, "the WebSocket ended while waiting for a message")
            opcode, payload = next_frame
            if opcode == OPCODE_TEXT:
                message = json.loads(payload.decode("utf-8"))
                if accept(message):
                    return message
        raise TimeoutError(f"no matching CDP message within {timeout:.0f} s")

    def close(self) -> None:
        try:
            self.socket.close()
        except OSError:
            pass


class KeptConnection:
    """A connection that stays open between requests, as clients with a connection pool keep it (roadmap Q238); the body is
    read by its Content-Length, whatever the answer says about closing. zh-CN: 在请求之间保持打开的连接, 即带连接池的客户端的做法 (路线图
    Q238); 正文按 Content-Length 读取, 不看应答是否声明关闭."""

    def __init__(self, port: int, timeout: float = 20.0, host: str = "127.0.0.1") -> None:
        self.socket = socket.create_connection((host, port), timeout=timeout)
        self.authority = f"{host}:{port}"
        self.answer = ""

    def get(self, path: str) -> tuple[int, str]:
        self.socket.sendall(f"GET {path} HTTP/1.1{CRLF}Host: {self.authority}{CRLF * 2}".encode("ascii"))
        end, buffer = (CRLF * 2).encode("ascii"), b""
        while end not in buffer:
            chunk = self.socket.recv(65536)
            expect(bool(chunk), f"the connection ended before the answer to {path}")
            buffer += chunk
        raw, body = buffer.split(end, 1)
        lines = raw.decode("latin-1").split(CRLF)
        headers = {line.split(":", 1)[0].strip().lower(): line.split(":", 1)[1].strip() for line in lines[1:] if ":" in line}
        length = int(headers.get("content-length", "-1"))
        expect(length >= len(body), f"{path} answered without a usable Content-Length")
        while len(body) < length:
            chunk = self.socket.recv(65536)
            expect(bool(chunk), f"the connection ended inside the answer to {path}")
            body += chunk
        version, status = lines[0].split(" ")[:2]
        self.answer = f"{version} {status}, Connection {headers.get('connection', 'absent')}"
        return int(status), body.decode("utf-8", errors="replace")


def http_get(port: int, path: str, host: str = "127.0.0.1") -> tuple[int, str]:
    connection = http.client.HTTPConnection(host, port, timeout=10.0)
    try:
        connection.request("GET", path)
        response = connection.getresponse()
        return response.status, response.read().decode("utf-8", errors="replace")
    finally:
        connection.close()


def version_tuple(text: str | None) -> tuple[int, ...]:
    parts = []
    for part in (text or "").split("-")[0].split("."):
        if not part.isdigit():
            break
        parts.append(int(part))
    return tuple(parts)


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(chr(10) * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--wait-ms", type=int, default=120_000, help="the wait the third launch asks for")
    parser.add_argument("--expect-wait-ms", type=int, help="the wait the event has to report (default: --wait-ms; 30000 before Q236)")
    parser.add_argument("--attach-after", type=int, default=45, help="seconds after which the third launch is attached")
    arguments = parser.parse_args(argv)
    if arguments.expect_wait_ms is None:
        arguments.expect_wait_ms = arguments.wait_ms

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
    node_dump = device.adb("shell", f"dumpsys package {NODE_PACKAGE}", check=False)
    node_version = next((line.split("=", 1)[1].strip() for line in node_dump.splitlines() if line.strip().startswith("versionName=")), None)
    ready = bool(version and version >= 6641) and version_tuple(node_version) >= MIN_NODE_VERSION
    report("PASS" if ready else "FAIL", "host", f"versionCode={version} node={node_version}")
    if not ready:
        print("RESULT FAIL", flush=True)
        return 1
    if not arguments.no_install:
        plugin_apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(plugin_apk), timeout=600)
        report("PASS", "install", plugin_apk.name)

    host.push(SCRIPTS)
    state = host.open_listener()
    report("PASS" if host.plugin_previous else "FAIL", "plugin-enable", f"choice before={host.plugin_previous or 'unknown'}")
    report("PASS" if state.startswith("RUNNING") else "FAIL", "switch", state or "open-listener.js wrote no result")
    dap_port = host.forward(DAP_PORT)
    relay_port = host.forward(RELAY_PORT)
    opened, detail = host.probe(dap_port, 40.0)
    report("PASS" if opened else "FAIL", "open-listener", f"{detail}, relay {RELAY_PORT} forwarded to {relay_port}")
    if not opened:
        host.unforward(dap_port)
        host.unforward(relay_port)
        host.restore_plugin()
        host.remove_files()
        print("RESULT FAIL", flush=True)
        return 1

    sessions: list[Session] = []
    sockets: list[CdpSocket] = []

    def check(label: str, body: Callable[[], object]) -> None:
        try:
            value, status = body(), "PASS"
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            value, status = f"{type(error).__name__}: {str(error)[:200]}", "FAIL"
        for cdp in sockets:
            cdp.close()
        sockets.clear()
        for session in sessions:
            session.close()
        sessions.clear()
        report(status, label, value)

    def no_route(timeout: float = 8.0) -> int:
        """Polls the relay until it answers 503 (no script waits); the status it last answered."""
        deadline, status = time.monotonic() + timeout, 0
        while time.monotonic() < deadline:
            status, _ = http_get(relay_port, "/json/list")
            if status == 503:
                break
            time.sleep(0.5)
        return status

    def launch(session: Session, **extra: Any) -> tuple[dict[str, Any], str]:
        """Launches relay.mjs with engine node and stopOnEntry; the announcement and the notice. zh-CN: 以 engine node 与 stopOnEntry 启动 relay.mjs."""
        started = time.monotonic()
        # AutoJs6 pauses on the first line only with stopOnEntry (`inspectorBreakOnStart`); without it the script runs once a
        # front end sends Runtime.runIfWaitingForDebugger. zh-CN: AutoJs6 只在 stopOnEntry 时停在首行 (`inspectorBreakOnStart`);
        # 不带时前端发出 Runtime.runIfWaitingForDebugger 后脚本直接运行.
        session.start("launch", {"program": host.remote("relay.mjs"), "engine": "node", "stopOnEntry": True, **extra})
        events = session.client.events
        announced = next((event.get("body") or {} for event in events if event.get("event") == NODE_EVENT), None)
        expect(announced is not None, f"no {NODE_EVENT} event; saw {session.client.event_names()[-8:]}")
        names = session.client.event_names()
        expect(names.index(NODE_EVENT) < names.index("initialized"), "the announcement came after initialized")
        notice = next((text for text in session.client.output_texts() if "adb forward" in text), "")
        return {**announced, "launchMs": int((time.monotonic() - started) * 1000)}, notice

    def attach_front_end(kept: KeptConnection | None = None) -> tuple[CdpSocket, dict[str, Any], int]:
        """Reads /json/list through the relay and opens the WebSocket like a CDP front end, with [kept] on that connection;
        the target entry and the number of entries. zh-CN: 经中继读取 /json/list 并像 CDP 前端那样打开 WebSocket, 给出 [kept] 时都在那条连接上."""
        status, body = kept.get("/json/list") if kept else http_get(relay_port, "/json/list")
        expect(status == 200, f"/json/list answered {status}")
        entries = json.loads(body)
        expect(isinstance(entries, list) and len(entries) == 1, f"/json/list listed {len(entries) if isinstance(entries, list) else '?'}")
        address = str(entries[0].get("webSocketDebuggerUrl") or "")
        prefix = f"ws://127.0.0.1:{relay_port}/"
        expect(address.startswith(prefix), "the WebSocket address does not use the forwarded relay port")
        cdp = CdpSocket(relay_port, "/" + address[len(prefix):], kept=kept)
        sockets.append(cdp)
        return cdp, entries[0], len(entries)

    def first_line_pause(cdp: CdpSocket) -> dict[str, Any]:
        """The params of the first Debugger.paused, with "scriptUrls" (scriptId -> url of Debugger.scriptParsed): V8 leaves
        the deprecated CallFrame.url empty, so the frame's script is found by its scriptId.
        zh-CN: 第一个 Debugger.paused 的参数, 附 "scriptUrls" (scriptId -> Debugger.scriptParsed 的 url): V8 把已弃用的
        CallFrame.url 留空, 帧所在脚本要按 scriptId 查."""
        for method in ("Runtime.enable", "Debugger.enable", "Runtime.runIfWaitingForDebugger"):
            cdp.call(method)
        urls: dict[str, str] = {}

        def accept(message: dict[str, Any]) -> bool:
            if message.get("method") == "Debugger.scriptParsed":
                params = message.get("params") or {}
                urls[str(params.get("scriptId"))] = str(params.get("url") or "")
            return message.get("method") == "Debugger.paused"

        paused = cdp.await_message(accept, timeout=30.0)
        return {**(paused.get("params") or {}), "scriptUrls": urls}

    def frame_url(params: dict[str, Any]) -> str:
        """The url of the top paused frame: CallFrame.url, else the scriptParsed url of its scriptId.
        zh-CN: 顶层暂停帧的 url: CallFrame.url, 为空时按 scriptId 取 scriptParsed 的 url."""
        frame = (params.get("callFrames") or [{}])[0]
        script = str((frame.get("location") or {}).get("scriptId"))
        return str(frame.get("url") or "") or params.get("scriptUrls", {}).get(script, "")

    def debug_to_the_end(session: Session, cdp: CdpSocket, entry_url: str) -> str:
        """The first-line pause, the attach notice, and after `Debugger.resume` the end the relay makes (Q69 = A).
        zh-CN: 首行暂停, 附加提示, 以及 `Debugger.resume` 之后由中继收尾 (Q69 = A)."""
        params = first_line_pause(cdp)
        frame = (params.get("callFrames") or [{}])[0]
        line = (frame.get("location") or {}).get("lineNumber")
        expect(params.get("reason") == "Break on start" and line == 0, f"paused reason={params.get('reason')} line={line}")
        expect(frame_url(params) == entry_url, "the paused frame is not the entry script")
        try:
            session.client.await_event("output", timeout=10.0, accept=lambda body: FRONTEND_ATTACHED in str(body.get("output", "")))
        except TimeoutError:
            expect(False, "paused at the entry url, but no attached notice within 10 s")

        cdp.call("Debugger.resume")
        destroyed, close_code = 0, None
        deadline = time.monotonic() + 30.0
        while time.monotonic() < deadline:
            next_frame = cdp.frame()
            if next_frame is None:
                break
            opcode, payload = next_frame
            if opcode == OPCODE_TEXT and json.loads(payload.decode("utf-8")).get("method") == "Runtime.executionContextDestroyed":
                destroyed += 1
            elif opcode == OPCODE_CLOSE:
                close_code = struct.unpack("!H", payload[:2])[0] if len(payload) >= 2 else None
        code = session.exit_code()
        printed = any(text.startswith("relay 1") for text in session.client.output_texts())
        status = no_route()
        expect(close_code == 1000 and destroyed >= 1, f"front end closed with {close_code} after {destroyed} destroyed contexts")
        expect(code == 0 and status == 503, f"exit={code} relay afterwards={status}")
        return (f"paused 'Break on start' line=0 at the entry url, attached notice, resume -> destroyed={destroyed} close={close_code}, "
                f"exit={code} stdout seen={printed}, relay afterwards=503")

    def pause_through_the_relay() -> object:
        session = Session(dap_port)
        session.client.socket.settimeout(30.0)
        sessions.append(session)
        announced, notice = launch(session)
        expect(announced.get("protocol") == "cdp" and announced.get("host") == "127.0.0.1" and announced.get("port") == RELAY_PORT,
               f"announced {announced.get('protocol')} {announced.get('host')}:{announced.get('port')}")
        target = str(announced.get("targetId") or "")
        entry_url = str(announced.get("entryUrl") or "")
        expect(target.startswith("node:") and entry_url.endswith("/relay.mjs"), f"target {target} entry ends with relay.mjs={entry_url.endswith('/relay.mjs')}")
        expect(f"adb forward tcp:{RELAY_PORT} tcp:{RELAY_PORT}" in notice, "the notice has no adb forward line")
        cdp, _, listed = attach_front_end()
        return (f"launch {announced['launchMs']} ms, event port={RELAY_PORT} wait={announced.get('waitForFrontendTimeoutMs')} ms "
                f"action={announced.get('waitTimeoutAction')}, /json/list={listed} entry, {debug_to_the_end(session, cdp, entry_url)}")

    def upgrade_on_a_kept_connection() -> object:
        """Roadmap Q238: an upgrade on the connection of earlier requests is a front end like any other.
        zh-CN: 路线图 Q238: 先前请求所在连接上的升级与另开连接的前端一样."""
        session = Session(dap_port)
        session.client.socket.settimeout(30.0)
        sessions.append(session)
        announced, _ = launch(session)
        kept = KeptConnection(relay_port)
        try:
            status, body = kept.get("/json/version")
            expect(status == 200 and "Browser" in json.loads(body), f"/json/version answered {status}")
            cdp, _, listed = attach_front_end(kept)
        except BaseException:
            kept.socket.close()
            raise
        return (f"/json/version and /json/list={listed} entry ({kept.answer}), upgraded on the same connection with the head in 2 writes, "
                f"{debug_to_the_end(session, cdp, str(announced.get('entryUrl') or ''))}")

    def disconnect_ends_the_script() -> object:
        session = Session(dap_port)
        session.client.socket.settimeout(30.0)
        sessions.append(session)
        launch(session)
        cdp, _, _ = attach_front_end()
        line = ((first_line_pause(cdp).get("callFrames") or [{}])[0].get("location") or {}).get("lineNumber")
        session.client.call("disconnect")
        ended = session.client.await_end()
        cdp.socket.settimeout(10.0)
        front_end_ended = False
        try:
            while True:
                next_frame = cdp.frame()
                if next_frame is None or next_frame[0] == OPCODE_CLOSE:
                    front_end_ended = True
                    break
        except OSError:
            front_end_ended = False
        status = no_route()
        expect(line == 0 and ended and front_end_ended and status == 503,
               f"paused line={line} dap ended={ended} front end ended={front_end_ended} relay afterwards={status}")
        return "paused line=0, disconnect ended the DAP connection and the front end, relay afterwards=503"

    def wait_asked_for() -> object:
        """Roadmap Q235 / Q236: the script waits as long as the launch asked for. zh-CN: 路线图 Q235 / Q236: 脚本按启动要求的时长等待."""
        session = Session(dap_port)
        session.client.socket.settimeout(30.0)
        sessions.append(session)
        started = time.monotonic()
        announced, notice = launch(session, waitForFrontendTimeoutMs=arguments.wait_ms)
        wait = announced.get("waitForFrontendTimeoutMs")
        expect(wait == arguments.expect_wait_ms, f"the event reports {wait} ms instead of {arguments.expect_wait_ms}")
        expect(f"within {(int(wait) + 999) // 1000} s" in notice, "the notice names another wait")
        late = int(wait) > arguments.attach_after * 1000
        if late:
            time.sleep(max(0.0, arguments.attach_after - (time.monotonic() - started)))
        cdp, entry, _ = attach_front_end()
        title = re.sub(r"[0-9]+", "<pid>", str(entry.get("title")))
        url = str(entry.get("url"))
        params = first_line_pause(cdp)
        after = time.monotonic() - started
        line = ((params.get("callFrames") or [{}])[0].get("location") or {}).get("lineNumber")
        expect(params.get("reason") == "Break on start" and line == 0, f"paused reason={params.get('reason')} line={line}")
        cdp.call("Debugger.resume")
        code = session.exit_code()
        expect(code == 0, f"exit={code}")
        # The waiting script has no path yet: Node.js says "file://", which Chrome shows as "file:///" (roadmap T317).
        # zh-CN: 等待中的脚本还没有路径: Node.js 回答 "file://", Chrome 显示为 "file:///" (路线图 T317).
        shown = url if url in ("file://", "file:///") else "file://..." if url.startswith("file://") else "other"
        return (f"asked {arguments.wait_ms} ms, event={wait} ms, notice names it, attached and paused at line 0 after {after:.0f} s, "
                f"/json/list title={title} url={shown}, exit={code}")

    try:
        check("pause-through-relay", pause_through_the_relay)
        check("disconnect-ends-script", disconnect_ends_the_script)
        check("wait-asked-for", wait_asked_for)
        check("upgrade-on-kept-connection", upgrade_on_a_kept_connection)
        report("SKIP", "lan-rejection", "roadmap P3.5 (bind scope and tokens of the relay)")
    finally:
        host.unforward(dap_port)
        host.unforward(relay_port)
        closed = host.close_listener()
        report("PASS" if closed else "FAIL", "close-listener",
               "no DAP answer after the switch was turned off, Plugin Center choice restored" if closed else "still answering or not restored")
        host.remove_files()

    print(f"RESULT {'PASS' if failures == 0 else 'FAIL'}", flush=True)
    return 0 if failures == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
