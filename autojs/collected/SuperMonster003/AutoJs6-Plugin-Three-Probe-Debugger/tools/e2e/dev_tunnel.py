# -*- coding: utf-8 -*-
"""A development connection like the VS Code extension's (protocol v2) and a DAP client inside its tunnel, for the
end-to-end checks of 3-Probe Debugger (roadmap P7.1, P7.2).

AutoJs6 runs the development server (port 7347); the computer connects (through `adb forward` or the LAN), answers the
host's `hello`, may call `debug.info` / `debug.start`, and opens one tunnel per connection: `{"type": "dap", "data":
{"kind": "open" | "message" | "close", ...}}` with whole DAP messages as `payload` (the host joins the plugin's parts;
AutoJs6 `docs/dev/debug-adapter-protocol-v1.md`, "Development Connection Tunnel"). [TunnelClient] is a [DapClient]
whose bytes travel through that tunnel, so the checks written for TCP sessions run unchanged.

zh-CN: 与 VS Code 扩展相同的开发连接 (协议 v2) 及其隧道内的 DAP 客户端, 供 3-Probe Debugger 的端到端检查使用 (路线图 P7.1, P7.2). AutoJs6
运行开发服务端 (端口 7347); 电脑经 `adb forward` 或局域网连接, 应答宿主的 `hello`, 可调用 `debug.info` / `debug.start`, 每个连接打开一个隧道:
`{"type": "dap", "data": {"kind": "open" | "message" | "close", ...}}`, `payload` 是完整的 DAP 消息 (插件的分片由宿主拼好; 见 AutoJs6
`docs/dev/debug-adapter-protocol-v1.md` 的 "Development Connection Tunnel"). [TunnelClient] 是经该隧道收发字节的 [DapClient], 为 TCP
会话写的检查无需改动即可运行.
"""

from __future__ import annotations

import json
import socket
import struct
import time
from typing import Any

from dap_client import DapClient, StreamEnded

TYPE_JSON = 1
HEADER_END = b"\r\n\r\n"


class DevConnection:
    """One development connection to AutoJs6's server. zh-CN: 到 AutoJs6 服务端的一个开发连接."""

    def __init__(self, host: str, port: int, name: str, timeout: float = 10.0) -> None:
        self.sock = socket.create_connection((host, port), timeout=timeout)
        self.sock.setsockopt(socket.IPPROTO_TCP, socket.TCP_NODELAY, 1)
        self.name = name
        self.buffer = b""
        self.hello: dict[str, Any] | None = None
        self.responses: dict[Any, dict[str, Any]] = {}
        self.dap: list[dict[str, Any]] = []
        self.next_id = 1
        self.ended = False

    def send_json(self, message: dict[str, Any]) -> None:
        payload = json.dumps(message).encode("utf-8")
        self.sock.sendall(struct.pack(">ii", len(payload), TYPE_JSON) + payload)

    def _parse(self) -> None:
        while len(self.buffer) >= 8:
            length, kind = struct.unpack(">ii", self.buffer[:8])
            if len(self.buffer) < 8 + length:
                return
            body, self.buffer = self.buffer[8:8 + length], self.buffer[8 + length:]
            if kind != TYPE_JSON:
                continue
            message = json.loads(body.decode("utf-8"))
            kind_name, data = message.get("type"), message.get("data")
            if kind_name == "hello":
                self.hello = data or {}
            elif kind_name == "ping":
                self.send_json({"type": "pong", "data": data if isinstance(data, dict) else {}})
            elif kind_name == "response":
                self.responses[message.get("id")] = data or {}
            elif kind_name == "dap" and isinstance(data, dict):
                self.dap.append(data)

    def pump(self, timeout: float, until: Any = None) -> bool:
        """Reads frames for up to [timeout] s, or until [until] () is true; false when the time ran out.
        zh-CN: 最多读 [timeout] 秒的帧, 或读到 [until] () 为真为止; 超时返回 false."""
        deadline = time.monotonic() + timeout
        while True:
            self._parse()
            if until is not None and until():
                return True
            remaining = deadline - time.monotonic()
            if remaining <= 0:
                return False
            self.sock.settimeout(max(0.05, remaining))
            try:
                chunk = self.sock.recv(256 * 1024)
            except socket.timeout:
                return False
            except OSError as error:
                self.ended = True
                raise ConnectionError(f"the development connection broke ({type(error).__name__})") from error
            if not chunk:
                self.ended = True
                raise ConnectionError("AutoJs6 closed the development connection")
            self.buffer += chunk

    def handshake(self, timeout: float = 10.0) -> bool:
        if not self.pump(timeout, lambda: self.hello is not None):
            return False
        self.send_json({"type": "hello", "data": {"extensionVersion": "0.0.0-probe-e2e", "protocolVersion": 2, "features": [],
                                                  "name": self.name, "platform": "python"}})
        self.pump(0.5)
        return True

    @property
    def features(self) -> list[str]:
        return [str(feature) for feature in (self.hello or {}).get("features") or []]

    def request(self, method: str, params: dict[str, Any] | None = None, timeout: float = 20.0) -> dict[str, Any] | None:
        request_id = self.next_id
        self.next_id += 1
        self.send_json({"id": request_id, "type": "request", "data": {"method": method, "params": params or {}}})
        self.pump(timeout, lambda: request_id in self.responses)
        return self.responses.pop(request_id, None)

    def dap_frame(self, data: dict[str, Any]) -> None:
        self.send_json({"type": "dap", "data": data})

    def next_dap(self, timeout: float) -> dict[str, Any] | None:
        """The next tunnel frame from AutoJs6, or None after [timeout] s. zh-CN: AutoJs6 发来的下一个隧道帧; [timeout] 秒内没有时为 None."""
        if not self.dap:
            self.pump(timeout, lambda: bool(self.dap))
        return self.dap.pop(0) if self.dap else None

    def close(self) -> None:
        try:
            self.send_json({"type": "bye", "data": {"reason": "3-Probe end-to-end check finished"}})
            time.sleep(0.3)
        except OSError:
            pass
        finally:
            try:
                self.sock.close()
            except OSError:
                pass


class _Timeout:
    """Stands for the socket of [DapClient]: only its timeout is used. zh-CN: 代替 [DapClient] 的套接字: 只用到超时."""

    def __init__(self, timeout: float) -> None:
        self.timeout = timeout

    def settimeout(self, value: float) -> None:
        self.timeout = value

    def close(self) -> None:
        pass


class TunnelClient(DapClient):
    """A DAP client whose messages travel in the tunnel of [connection]; opening it sends the `open` frame.
    zh-CN: 消息经 [connection] 的隧道收发的 DAP 客户端; 创建时发出 `open` 帧."""

    def __init__(self, connection: DevConnection, client_name: str = "3-Probe e2e", timeout: float = 10.0) -> None:  # noqa: D107
        self.connection = connection
        self.socket = _Timeout(timeout)  # type: ignore[assignment]
        self.buffer = b""
        self.next_seq = 1
        self.events = []
        self.event_cursor = 0
        self.trace = []
        self.close_frame: dict[str, Any] | None = None
        connection.dap_frame({"kind": "open", "clientName": client_name})

    def raw(self, data: bytes) -> None:
        _, _, body = data.partition(HEADER_END)
        self.connection.dap_frame({"kind": "message", "payload": body.decode("utf-8")})

    def _fill(self) -> None:
        if self.close_frame is not None:
            raise StreamEnded(f"the tunnel was closed ({self.close_frame.get('errorCode') or 'no error'})")
        try:
            frame = self.connection.next_dap(self.socket.timeout)  # type: ignore[attr-defined]
        except ConnectionError as error:
            raise StreamEnded(str(error)) from error
        if frame is None:
            raise socket.timeout("no tunnel frame in time")
        if frame.get("kind") == "close":
            self.close_frame = frame
            raise StreamEnded(f"the tunnel was closed ({frame.get('errorCode') or 'no error'})")
        if frame.get("kind") == "message":
            body = str(frame.get("payload") or "").encode("utf-8")
            self.buffer += f"Content-Length: {len(body)}\r\n\r\n".encode("ascii") + body

    def close(self) -> None:
        if self.close_frame is None and not self.connection.ended:
            try:
                self.connection.dap_frame({"kind": "close"})
            except OSError:
                pass
        self.close_frame = self.close_frame or {"kind": "close"}
