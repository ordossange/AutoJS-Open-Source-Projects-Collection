# -*- coding: utf-8 -*-
"""End-to-end check of the DAP transport of 3-Probe Debugger over `adb forward` (roadmap P3.2).

The script needs a debug build of the plugin and no AutoJs6: it installs the APK, starts the plugin's launcher entry
(so the listener's foreground service may start), opens the real listener in `:debug_adapter` with the debug-only
`E2eControlReceiver` (a local stand-in broker), forwards a computer port to the DAP port and checks:

- `initialize` answers with no capability that needs the host broker (the stand-in announces no method, so only
  `supportsConfigurationDoneRequest`, which the adapter answers itself, may be set);
- a malformed header, a declared length above 16 MiB and a body that is not JSON each end only their own connection
  with an `output` event, while another session keeps answering;
- a message of exactly 16 MiB is accepted (skip with `--skip-exact-limit`);
- the session limit (T23, 4) refuses one more connection with `too_many_sessions` and frees a slot after `disconnect`;
- `disconnect` answers and the adapter closes the connection.

It never taps the screen and prints one `PASS` / `FAIL` line per check with its key numbers, then `RESULT PASS` or
`RESULT FAIL` (exit code 1). The forward is removed and the listener closed at the end.

zh-CN: 经 `adb forward` 对 3-Probe Debugger 的 DAP 传输做端到端检查 (路线图 P3.2). 需要插件的 debug 构建, 不需要 AutoJs6:
安装 APK, 启动插件的启动器入口 (让监听的前台服务可以启动), 用仅 debug 构建才有的 `E2eControlReceiver` (本地替身代理) 打开
`:debug_adapter` 中的真实监听, 把电脑端口转发到 DAP 端口, 然后检查上面各项. 不点按屏幕, 每项输出一行 `PASS` / `FAIL`
与关键数值, 最后输出 `RESULT PASS` 或 `RESULT FAIL` (退出码 1). 结束时移除转发并关闭监听.

Usage:
  py tools/e2e/check_p32_transport.py --serial emulator-5986 [--apk <plugin-debug.apk>] [--no-install]
                                      [--skip-exact-limit]
"""

from __future__ import annotations

import argparse
import os
import re
import shutil
import socket
import subprocess
import sys
import time
from pathlib import Path
from typing import Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))

from dap_client import DapClient, encode_frame, encode_message, error_code  # noqa: E402

PLUGIN_PACKAGE = "io.github.supermonster003.autojs6.plugin.three.probe.debugger"
RECEIVER = f"{PLUGIN_PACKAGE}/.debugsupport.E2eControlReceiver"
ACTION_OPEN = f"{PLUGIN_PACKAGE}.e2e.OPEN"
ACTION_CLOSE = f"{PLUGIN_PACKAGE}.e2e.CLOSE"
MAX_MESSAGE_BYTES = 16 * 1024 * 1024
SESSION_LIMIT = 4
# Capabilities the adapter answers without the host broker. zh-CN: 适配器不经宿主代理就能应答的能力.
ADAPTER_ONLY_FLAGS = {"supportsConfigurationDoneRequest"}


def adb_executable() -> str:
    """adb from ANDROID_HOME / ANDROID_SDK_ROOT platform-tools, or `adb` from PATH."""
    for variable in ("ANDROID_HOME", "ANDROID_SDK_ROOT"):
        sdk = os.environ.get(variable)
        if sdk:
            for name in ("adb.exe", "adb"):
                candidate = Path(sdk) / "platform-tools" / name
                if candidate.is_file():
                    return str(candidate)
    return shutil.which("adb") or "adb"


class Device:

    def __init__(self, serial: str) -> None:
        self.serial = serial
        self.executable = adb_executable()

    def adb(self, *arguments: str, check: bool = True, timeout: int = 180) -> str:
        result = subprocess.run([self.executable, "-s", self.serial, *arguments], capture_output=True, text=True,
                                encoding="utf-8", errors="replace", timeout=timeout)
        if check and result.returncode != 0:
            raise RuntimeError(f"adb {arguments[0]} failed: {(result.stderr or result.stdout).strip()[:200]}")
        return result.stdout

    def broadcast(self, action: str, broker: str | None = None) -> str:
        """Sends [action] to the debug-only receiver; [broker] `scripted` selects the scripted host broker of P3.3."""
        extra = f" --es broker {broker}" if broker else ""
        output = self.adb("shell", f"am broadcast -n {RECEIVER} -a {action}{extra}", timeout=60)
        found = re.search(r'data="([^"]*)"', output)
        return found.group(1) if found else output.strip()[-200:]


def default_apk(root: Path) -> Path:
    found = sorted((root / "app" / "build" / "outputs" / "apk" / "debug").glob("*.apk"))
    if not found:
        raise SystemExit("no debug APK; build it with gradlew :app:assembleDebug or pass --apk")
    return found[-1]


def padded_initialize(total_bytes: int) -> bytes:
    """An `initialize` request whose JSON body is exactly [total_bytes] long. zh-CN: 正文恰好 [total_bytes] 字节的 `initialize`."""
    template = {"seq": 1, "type": "request", "command": "initialize",
                "arguments": {"clientID": "probe-e2e-exact", "adapterID": "autojs6", "pad": ""}}
    frame = encode_message(template)
    header_bytes = frame.index(b"\r\n\r\n") + 4
    empty_body = len(frame) - header_bytes
    template["arguments"]["pad"] = "p" * (total_bytes - empty_body)
    body = encode_message(template)
    assert len(body) - body.index(b"\r\n\r\n") - 4 == total_bytes
    return body


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--skip-exact-limit", action="store_true", help="skip sending a message of exactly 16 MiB")
    arguments = parser.parse_args(argv)

    root = Path(__file__).resolve().parents[2]
    device = Device(arguments.serial)
    failures = 0

    def report(ok: bool, label: str, value: object) -> None:
        nonlocal failures
        failures += 0 if ok else 1
        print(f"{'PASS' if ok else 'FAIL'} {label}: {value}", flush=True)

    def check(label: str, body: Callable[[], tuple[bool, object]]) -> None:
        try:
            ok, value = body()
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            ok, value = False, f"{type(error).__name__}: {str(error)[:160]}"
        report(ok, label, value)

    device.adb("wait-for-device", timeout=300)
    if not arguments.no_install:
        apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        report(True, "install", apk.name)
    device.adb("shell", f"monkey -p {PLUGIN_PACKAGE} -c android.intent.category.LAUNCHER 1", check=False, timeout=60)
    time.sleep(1.5)

    opened = device.broadcast(ACTION_OPEN)
    port_match = re.search(r"^ok state=running port=(\d+)", opened)
    report(port_match is not None, "open-listener", opened)
    if port_match is None:
        print("RESULT FAIL", flush=True)
        return 1
    device_port = int(port_match.group(1))
    local_port = int(device.adb("forward", "tcp:0", f"tcp:{device_port}").strip())
    clients: list[DapClient] = []

    def connect(timeout: float = 10.0) -> DapClient:
        client = DapClient(local_port, timeout=timeout)
        clients.append(client)
        return client

    def drop(client: DapClient) -> None:
        client.close()
        if client in clients:
            clients.remove(client)

    try:
        anchor = connect()

        def initialize() -> tuple[bool, object]:
            started = time.monotonic()
            response = anchor.initialize()
            elapsed = (time.monotonic() - started) * 1000
            body = response.get("body") or {}
            flags = sorted(key for key, value in body.items() if value is True)
            filters = body.get("exceptionBreakpointFilters") or []
            ok = response.get("success") is True and set(flags) <= ADAPTER_ONLY_FLAGS and filters == []
            return ok, f"success={response.get('success')} flags={len(flags)} filters={len(filters)} rtt={elapsed:.0f} ms"

        def anchor_answers() -> bool:
            return error_code(anchor.initialize()) == "already_initialized"

        def refused(payload: bytes, expected: str, initialize_first: bool) -> tuple[bool, object]:
            client = connect()
            if initialize_first:
                client.initialize()
            started = time.monotonic()
            client.raw(payload)
            ended = client.await_end()
            elapsed = (time.monotonic() - started) * 1000
            explained = any(expected in text for text in client.output_texts())
            terminated = "terminated" in client.event_names()
            drop(client)
            others = anchor_answers()
            ok = ended and explained and others and terminated == initialize_first
            return ok, (f"closed={ended} output={explained} terminated={terminated} "
                        f"other-session-answers={others} close={elapsed:.0f} ms")

        def exact_limit() -> tuple[bool, object]:
            client = connect(timeout=120.0)
            payload = padded_initialize(MAX_MESSAGE_BYTES)
            started = time.monotonic()
            client.raw(payload)
            response = client.response(1)
            elapsed = (time.monotonic() - started) * 1000
            disconnected = client.call("disconnect").get("success") is True and client.await_end()
            drop(client)
            return (response.get("success") is True and disconnected,
                    f"body={MAX_MESSAGE_BYTES} bytes success={response.get('success')} rtt={elapsed:.0f} ms")

        def session_limit() -> tuple[bool, object]:
            time.sleep(0.5)
            extra = [connect() for _ in range(SESSION_LIMIT - 1)]
            initialized = sum(1 for client in extra if client.initialize().get("success") is True)
            refused_client = connect()
            code = error_code(refused_client.initialize())
            refused_closed = refused_client.await_end()
            drop(refused_client)
            leaving = extra.pop()
            left = leaving.call("disconnect").get("success") is True and leaving.await_end()
            drop(leaving)
            time.sleep(0.3)
            replacement = connect()
            reused = replacement.initialize().get("success") is True
            for client in extra + [replacement]:
                client.call("disconnect")
                drop(client)
            ok = initialized == SESSION_LIMIT - 1 and code == "too_many_sessions" and refused_closed and left and reused
            return ok, (f"limit={SESSION_LIMIT} opened={initialized + 1} refused={code} refused-closed={refused_closed} "
                        f"slot-freed={reused}")

        def disconnect() -> tuple[bool, object]:
            response = anchor.call("disconnect")
            ended = anchor.await_end()
            drop(anchor)
            return response.get("success") is True and ended, f"success={response.get('success')} closed={ended}"

        check("initialize", initialize)
        check("malformed-header", lambda: refused(b"Content-Length: 12\n\n{}", "DAP base protocol", True))
        check("oversized-length", lambda: refused(
            f"Content-Length: {MAX_MESSAGE_BYTES + 1}\r\n\r\n".encode("ascii"),
            f"exceeds the limit of {MAX_MESSAGE_BYTES} bytes", False))
        check("not-json-body", lambda: refused(encode_frame(b"hello"), "not DAP", False))
        if arguments.skip_exact_limit:
            print("SKIP exact-limit: --skip-exact-limit", flush=True)
        else:
            check("exact-limit", exact_limit)
        check("session-limit", session_limit)
        check("disconnect", disconnect)
    finally:
        for client in list(clients):
            drop(client)
        device.adb("forward", "--remove", f"tcp:{local_port}", check=False)
        closed = device.broadcast(ACTION_CLOSE)
        report(closed.startswith("ok state=closed"), "close-listener", closed)

    print(f"RESULT {'PASS' if failures == 0 else 'FAIL'}", flush=True)
    return 0 if failures == 0 else 1


if __name__ == "__main__":
    try:
        sys.exit(main())
    except socket.timeout as error:
        print(f"FAIL timeout: {error}", flush=True)
        print("RESULT FAIL", flush=True)
        sys.exit(1)
