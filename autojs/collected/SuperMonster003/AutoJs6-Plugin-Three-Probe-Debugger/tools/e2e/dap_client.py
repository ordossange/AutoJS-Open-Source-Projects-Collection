# -*- coding: utf-8 -*-
"""A small DAP client for the end-to-end scripts of 3-Probe Debugger (roadmap T31, P3.2 and later P7).

It speaks the DAP base protocol over TCP (`Content-Length` framing), numbers requests, keeps the events that arrive
while waiting for a response, and can send raw bytes to test how the adapter refuses broken frames. The scripts reach
the adapter through `adb forward`, so the host is normally 127.0.0.1.

zh-CN: 3-Probe Debugger 端到端脚本用的小型 DAP 客户端 (路线图 T31, P3.2 及之后的 P7). 走 TCP 上的 DAP 基础协议
(`Content-Length` 分帧), 为请求编号, 保留等待应答期间到达的事件, 也能发送原始字节以检验适配器如何拒绝损坏的帧.
脚本经 `adb forward` 连接适配器, 所以主机通常是 127.0.0.1.
"""

from __future__ import annotations

import json
import socket
import time
from typing import Any, Callable

HEADER_END = b"\r\n\r\n"
MAX_HEADER_BYTES = 16 * 1024


class StreamEnded(Exception):
    """The adapter closed the connection (or reset it). zh-CN: 适配器关闭 (或重置) 了连接."""


def encode_frame(body: bytes) -> bytes:
    """One DAP frame: the `Content-Length` header counts bytes. zh-CN: 一个 DAP 帧: `Content-Length` 按字节计数."""
    return f"Content-Length: {len(body)}\r\n\r\n".encode("ascii") + body


def encode_message(message: dict[str, Any]) -> bytes:
    return encode_frame(json.dumps(message, ensure_ascii=False, separators=(",", ":")).encode("utf-8"))


class DapClient:

    def __init__(self, port: int, host: str = "127.0.0.1", timeout: float = 10.0) -> None:
        self.socket = socket.create_connection((host, port), timeout=timeout)
        self.socket.settimeout(timeout)
        self.socket.setsockopt(socket.IPPROTO_TCP, socket.TCP_NODELAY, 1)
        self.buffer = b""
        self.next_seq = 1
        self.events: list[dict[str, Any]] = []
        # Events before this index were returned by await_event. zh-CN: 此下标之前的事件已由 await_event 返回.
        self.event_cursor = 0
        # Every message in arrival order as (type, event name or command, request_seq or threadId) (Q232 A order checks).
        # zh-CN: 按到达顺序记录的每条消息 (类型, 事件名或命令, request_seq 或 threadId), 用于 Q232 A 的顺序检查.
        self.trace: list[tuple[str, str, Any]] = []

    # Sending. zh-CN: 发送.

    def raw(self, data: bytes) -> None:
        self.socket.sendall(data)

    def request(self, command: str, arguments: dict[str, Any] | None = None) -> int:
        seq = self.next_seq
        self.next_seq += 1
        message: dict[str, Any] = {"seq": seq, "type": "request", "command": command}
        if arguments is not None:
            message["arguments"] = arguments
        self.raw(encode_message(message))
        return seq

    # Receiving. zh-CN: 接收.

    def _fill(self) -> None:
        try:
            chunk = self.socket.recv(256 * 1024)
        except (ConnectionResetError, ConnectionAbortedError, BrokenPipeError) as error:
            raise StreamEnded(str(error)) from error
        if not chunk:
            raise StreamEnded("end of stream")
        self.buffer += chunk

    def next(self) -> dict[str, Any]:
        """The next message; raises StreamEnded at the end and socket.timeout when nothing arrives in time."""
        while HEADER_END not in self.buffer:
            if len(self.buffer) > MAX_HEADER_BYTES:
                raise ValueError("the adapter sent a header that never ends")
            self._fill()
        header, _, rest = self.buffer.partition(HEADER_END)
        length = None
        for line in header.decode("ascii").split("\r\n"):
            name, _, value = line.partition(":")
            if name.strip().lower() == "content-length":
                length = int(value.strip())
        if length is None:
            raise ValueError("the adapter sent a frame without Content-Length")
        self.buffer = rest
        while len(self.buffer) < length:
            self._fill()
        body, self.buffer = self.buffer[:length], self.buffer[length:]
        message = json.loads(body.decode("utf-8"))
        kind = str(message.get("type"))
        if kind == "event":
            self.trace.append((kind, str(message.get("event")), (message.get("body") or {}).get("threadId")))
        else:
            self.trace.append((kind, str(message.get("command")), message.get("request_seq")))
        return message

    def response(self, request_seq: int) -> dict[str, Any]:
        while True:
            message = self.next()
            kind = message.get("type")
            if kind == "event":
                self.events.append(message)
            elif kind == "response":
                if message.get("request_seq") != request_seq:
                    raise ValueError(f"response to {message.get('request_seq')} while waiting for {request_seq}")
                return message
            else:
                raise ValueError(f"unexpected message type {kind!r}")

    def call(self, command: str, arguments: dict[str, Any] | None = None) -> dict[str, Any]:
        return self.response(self.request(command, arguments))

    def initialize(self, client_id: str = "probe-e2e", **extra: Any) -> dict[str, Any]:
        arguments = {
            "clientID": client_id,
            "clientName": "3-Probe e2e",
            "adapterID": "autojs6",
            "linesStartAt1": True,
            "columnsStartAt1": True,
            "pathFormat": "path",
        }
        arguments.update(extra)
        return self.call("initialize", arguments)

    def await_event(self, name: str, timeout: float = 10.0,
                    accept: Callable[[dict[str, Any]], bool] | None = None) -> dict[str, Any]:
        """The body of the next event named [name] that [accept] takes (it gets the body) and that await_event has
        not returned yet; events it passes stay in `events`. Raises TimeoutError when none arrives in [timeout] s.

        zh-CN: await_event 尚未返回过, 名为 [name] 且被 [accept] (参数为事件体) 接受的下一个事件的事件体; 途经的事件保留在 `events` 中.
        [timeout] 秒内没有等到时抛出 TimeoutError.
        """
        deadline = time.monotonic() + timeout
        index = self.event_cursor
        while True:
            while index < len(self.events):
                event = self.events[index]
                index += 1
                body = event.get("body") or {}
                if event.get("event") == name and (accept is None or accept(body)):
                    self.event_cursor = index
                    return body
            if time.monotonic() > deadline:
                raise TimeoutError(f"no {name} event within {timeout} s; saw {self.event_names()[-12:]}")
            try:
                message = self.next()
            except socket.timeout:
                continue
            if message.get("type") != "event":
                raise ValueError(f"unexpected {message.get('type')!r} while waiting for a {name} event")
            self.events.append(message)

    def await_end(self) -> bool:
        """Reads until the adapter closes the connection, keeping events; False when it stays open until the timeout."""
        while True:
            try:
                message = self.next()
            except StreamEnded:
                return True
            except socket.timeout:
                return False
            if message.get("type") == "event":
                self.events.append(message)

    def event_names(self) -> list[str]:
        return [str(event.get("event")) for event in self.events]

    def output_texts(self) -> list[str]:
        return [str(event.get("body", {}).get("output", "")) for event in self.events if event.get("event") == "output"]

    def close(self) -> None:
        try:
            self.socket.close()
        except OSError:
            pass

    def __enter__(self) -> "DapClient":
        return self

    def __exit__(self, *_: object) -> None:
        self.close()


def error_code(response: dict[str, Any]) -> str | None:
    """The adapter's error code (DAP `message`) of a failed response, or None for a success."""
    return None if response.get("success") else response.get("message")
