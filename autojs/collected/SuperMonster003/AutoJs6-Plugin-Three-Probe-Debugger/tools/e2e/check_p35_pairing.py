# -*- coding: utf-8 -*-
"""Device check of the LAN pairing of 3-Probe Debugger (roadmap P3.5, pairing keys of decision T144) from a computer on
the same network.

The script needs a debug build of the plugin and no AutoJs6: it opens the real listener with the LAN scope through the
debug-only `E2eControlReceiver` (scripted host broker), finds the phone's IPv4 address and connects to it directly
(not through `adb forward`, so the computer is a LAN client):

- the relay port answers 403 to the unpaired computer and 503 to `adb forward` (loopback is trusted);
- a DAP `initialize` from the computer is answered, every other request before `launch` / `attach` gets
  `pairing_required`; the `launch` waits for the phone: the client gets the "confirm on the phone" line, every other
  request `pairing_pending`, and `disconnect` leaves (the phone's prompt goes away);
- a pairing key (a record the debug receiver stores as "allow and remember" would, without the phone) lets the
  computer launch without asking, also from "another address" (the receiver makes the phone see the computer as
  198.51.100.7: this computer has one LAN address, so the address change is simulated), and opens the relay to it;
- revoking the record ends its session (`autojs6.pairingKey` forget, the revoked line) and the old key asks again;
- wrong keys count as failures: after a launch with a valid key clears the address's failures, the first two wrong
  keys ask the phone (the client leaves at once and the next one connects at once: leaving took the question away) and
  the third blocks the address (`pairing_refused` without asking, a fresh connection is closed at once, the relay
  answers 403).

With `--confirm` (roadmap E4) the maintainer answers the phone three times while the script waits up to 100 s each:
Deny (`pairing_refused`), Only this time (no key; the next connection asks again), Allow and remember (the client gets
the key in `autojs6.pairingKey`, the next connection with it is not asked, also from "another address"). The paired
records and the aliases are removed at the end. The script never taps the screen and never prints a key; it prints one
`PASS` / `FAIL` line per check, then `RESULT PASS`, `RESULT FAIL` (exit code 1) or `RESULT BLOCKED` (exit code 2: the
computer cannot reach the phone over the network).

zh-CN: 从同一网络中的电脑对 3-Probe Debugger 的局域网配对 (路线图 P3.5, 决策 T144 的配对密钥) 做设备检查. 需要插件的 debug 构建, 不需要
AutoJs6: 用仅 debug 构建才有的 `E2eControlReceiver` (可编程假宿主) 以局域网范围打开真实监听, 找到手机的 IPv4 地址并直接连接 (不经
`adb forward`, 电脑就是局域网客户端): 中继端口对未配对的电脑答 403, 对 `adb forward` 答 503 (回环可信); 电脑的 `initialize` 得到应答,
`launch` / `attach` 之前的其他请求答 `pairing_required`; `launch` 等待手机确认: 客户端收到 "去手机确认" 的一行, 其他请求答 `pairing_pending`,
`disconnect` 后离开 (手机上的提示随之撤下); 配对密钥 (调试接收器像 "允许并记住" 那样保存的记录, 不经手机) 使电脑不经询问即可启动, 换到 "另一个
地址" 也一样 (接收器让手机把电脑看作 198.51.100.7: 本机只有一个局域网地址, 地址变化是模拟的), 中继也对它放行; 撤销记录会结束其会话
(`autojs6.pairingKey` forget, 撤销提示), 旧密钥再来时要询问; 错误密钥计为失败: 用有效密钥启动一次清零该地址的失败计数后, 前两个错误密钥
询问手机 (客户端立即离开, 下一个紧接着连接: 离开时已撤下问题), 第三个封锁该地址 (不询问直接 `pairing_refused`, 新连接立即关闭, 中继答 403). 带 `--confirm` (路线图 E4) 时维护者在手机上依次回答三次, 脚本每次最多等 100 s: 拒绝 (`pairing_refused`), 仅本次 (没有密钥;
下次连接仍要询问), 允许并记住 (客户端在 `autojs6.pairingKey` 中收到密钥, 带它的下次连接不再询问, 换到 "另一个地址" 也一样). 结束时删除配对
记录与别名. 不点按屏幕, 不打印密钥; 每项一行 `PASS` / `FAIL`, 最后 `RESULT PASS`, `RESULT FAIL` (退出码 1) 或 `RESULT BLOCKED`
(退出码 2: 电脑经网络到不了手机).

Usage:
  py tools/e2e/check_p35_pairing.py --serial <serial> [--apk <plugin-debug.apk>] [--no-install] [--confirm]
"""

from __future__ import annotations

import argparse
import http.client
import re
import socket
import sys
import time
from pathlib import Path
from typing import Any, Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))
from check_p32_transport import ACTION_CLOSE, ACTION_OPEN, PLUGIN_PACKAGE, RECEIVER, Device, default_apk  # noqa: E402
from check_p33_requests import DEMO  # noqa: E402
from dap_client import DapClient  # noqa: E402

DAP_PORT = 8347
RELAY_PORT = 8348
WAIT_NOTICE = "confirm this computer on the phone"
REVOKED_NOTICE = "removed from the paired computers"
ANSWER_TIMEOUT = 100.0
OTHER_ADDRESS = "198.51.100.7"
ACTION_PREFIX = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e."
ACTION_ALIAS = ACTION_PREFIX + "ALIAS"
ACTION_PAIR = ACTION_PREFIX + "PAIR"
ACTION_REVOKE = ACTION_PREFIX + "REVOKE"
PAIRING_KEY_EVENT = "autojs6.pairingKey"


class CheckFailed(Exception):
    pass


def expect(condition: bool, what: str) -> None:
    if not condition:
        raise CheckFailed(what)


def http_status(host: str, port: int) -> int:
    connection = http.client.HTTPConnection(host, port, timeout=10.0)
    try:
        connection.request("GET", "/json/list", headers={"Host": f"127.0.0.1:{port}"})
        return connection.getresponse().status
    except (OSError, http.client.HTTPException):
        return 0
    finally:
        connection.close()


def phone_address(device: Device) -> str | None:
    """The first IPv4 address of an interface other than lo. zh-CN: 第一个非 lo 接口的 IPv4 地址."""
    output = device.adb("shell", "ip -4 -o addr show", check=False)
    for line in output.splitlines():
        found = re.search(r"^\d+:\s+(\S+)\s+inet\s+(\d+\.\d+\.\d+\.\d+)/", line.strip())
        if found and found.group(1) != "lo" and not found.group(2).startswith("127."):
            return found.group(2)
    return None


def closed_at_once(host: str, port: int) -> bool:
    """True when the phone closes a fresh connection without sending anything. zh-CN: 手机不发任何内容就关闭新连接时为 True."""
    with socket.create_connection((host, port), timeout=5.0) as connection:
        connection.settimeout(5.0)
        try:
            return connection.recv(1) == b""
        except socket.timeout:
            return False
        except OSError:
            return True


def key_actions(client: DapClient) -> list[str]:
    return [str((event.get("body") or {}).get("action")) for event in client.events if event.get("event") == PAIRING_KEY_EVENT]


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(chr(10) * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--confirm", action="store_true", help="roadmap E4: the maintainer answers the phone three times")
    arguments = parser.parse_args(argv)

    root = Path(__file__).resolve().parents[2]
    device = Device(arguments.serial)
    failures = blocked = 0
    clients: list[DapClient] = []

    def report(status: str, label: str, value: object) -> None:
        nonlocal failures
        failures += 1 if status == "FAIL" else 0
        print(f"{status} {label}: {value}", flush=True)

    def check(label: str, body: Callable[[], object]) -> None:
        try:
            value, status = body(), "PASS"
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            value, status = f"{type(error).__name__}: {str(error)[:200]}", "FAIL"
        for client in clients:
            client.close()
        clients.clear()
        report(status, label, value)

    def receiver(action: str, extras: str = "") -> str:
        output = device.adb("shell", f"am broadcast -n {RECEIVER} -a {action}{extras}", timeout=60)
        found = re.search(r'data="([^"]*)"', output)
        return found.group(1) if found else output.strip()[-80:]

    device.adb("wait-for-device", timeout=300)
    if not arguments.no_install:
        apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        report("PASS", "install", apk.name)
    # A fresh process: the failure limiter of an earlier run lives in memory. zh-CN: 新进程: 上一次运行的失败限速在内存里.
    device.adb("shell", f"am force-stop {PLUGIN_PACKAGE}", check=False, timeout=60)
    device.adb("shell", f"monkey -p {PLUGIN_PACKAGE} -c android.intent.category.LAUNCHER 1", check=False, timeout=60)
    time.sleep(3.0)
    opened = receiver(ACTION_OPEN, " --es broker scripted --es scope lan")
    report("PASS" if opened.startswith("ok state=running") and "scope=lan" in opened else "FAIL", "open-lan", opened)
    address = phone_address(device)
    computer = None
    if address:
        try:
            with socket.create_connection((address, DAP_PORT), timeout=3.0) as probe:
                computer = probe.getsockname()[0]
        except OSError:
            computer = None
    reachable = computer is not None
    report("PASS" if reachable else "SKIP", "reach", f"phone {address or 'no IPv4 address'}:{DAP_PORT} {'reachable' if reachable else 'not reachable from this computer'}")
    forward = 0
    try:
        if not reachable or failures:
            blocked = 1
            return finish(failures, blocked)
        forward = int(device.adb("forward", "tcp:0", f"tcp:{RELAY_PORT}").strip())

        def connect(timeout: float = 10.0) -> DapClient:
            client = DapClient(DAP_PORT, address, timeout=timeout)
            clients.append(client)
            expect(client.initialize().get("success") is True, "initialize was not answered")
            return client

        def launch_with_key(key: str) -> DapClient:
            client = connect()
            answer = client.call("launch", {"program": DEMO, "pairingKey": key, "savesPairingKey": True})
            expect(answer.get("success") is True, f"launch with the key answered {answer.get('message')}")
            expect(not any(WAIT_NOTICE in text for text in client.output_texts()), "the phone was asked")
            return client

        def leave(client: DapClient) -> None:
            client.call("disconnect", {"terminateDebuggee": True})

        def alias(on: bool) -> None:
            extras = f" --es from {computer} --es to {OTHER_ADDRESS}" if on else " --ez clear true"
            result = receiver(ACTION_ALIAS, extras)
            expect(result.startswith("ok"), f"alias {result}")

        def relay() -> object:
            lan, loopback = http_status(address, RELAY_PORT), http_status("127.0.0.1", forward)
            expect(lan == 403 and loopback == 503, f"relay lan={lan} loopback={loopback}")
            return "relay 403 to the unpaired computer, 503 through adb forward"

        def waits_for_the_phone() -> object:
            client = connect()
            required = client.call("threads")
            expect(required.get("message") == "pairing_required", f"threads before launch answered {required.get('message')}")
            client.request("launch", {"program": DEMO})
            client.await_event("output", timeout=10.0, accept=lambda body: WAIT_NOTICE in str(body.get("output", "")))
            pending = client.call("threads")
            expect(pending.get("success") is False and pending.get("message") == "pairing_pending", f"threads answered {pending.get('message')}")
            left = client.call("disconnect")
            expect(left.get("success") is True and client.await_end(), "disconnect did not end the connection")
            return "initialize answered, threads=pairing_required, launch waits (notice), threads=pairing_pending, disconnect left"

        record: dict[str, str] = {}

        def key_from_the_lan() -> object:
            stored = receiver(ACTION_PAIR, f" --es from {computer}")
            found = re.search(r"record=(\w+) key=([0-9a-f]{64})", stored)
            expect(found is not None, "the receiver stored no record")
            record.update(id=found.group(1), key=found.group(2))
            client = launch_with_key(record["key"])
            lan = http_status(address, RELAY_PORT)
            leave(client)
            expect(lan == 503, f"relay with the paired session open={lan}")
            return "launch with the key not asked; relay 503 while its session is open"

        def key_from_another_address() -> object:
            alias(True)
            try:
                client = launch_with_key(record["key"])
                lan = http_status(address, RELAY_PORT)
                leave(client)
                expect(lan == 503, f"relay from the new address with the session open={lan}")
            finally:
                alias(False)
            return f"seen as {OTHER_ADDRESS}: launch with the key not asked; relay 503"

        def revoke() -> object:
            client = launch_with_key(record["key"])
            result = receiver(ACTION_REVOKE, f" --es record {record['id']}")
            expect(result.startswith("ok"), f"revoke {result}")
            expect(client.await_end(), "the revoked session stayed open")
            expect(key_actions(client)[-1:] == ["forget"], f"pairing key events {key_actions(client)}")
            expect(any(REVOKED_NOTICE in text for text in client.output_texts()), "no revoked line")
            again = connect()
            again.request("launch", {"program": DEMO, "pairingKey": record["key"]})
            again.await_event("output", timeout=10.0, accept=lambda body: WAIT_NOTICE in str(body.get("output", "")))
            expect(key_actions(again) == ["forget"], f"pairing key events {key_actions(again)}")
            again.call("disconnect")
            return "the session ended (forget, revoked line); the old key asks the phone again"

        def wrong_keys_block() -> object:
            # A launch with a valid key clears the address's failures first (like the E4 answers do), so the third wrong
            # key blocks; the two before it ask the phone, leave at once and the next connection follows at once: a
            # client leaving while the phone asks must have taken the question away (E4, 2026-11-16).
            # zh-CN: 先用有效密钥启动一次, 清零该地址的失败计数 (与 E4 的回答效果相同), 于是第三个错误密钥触发封锁; 之前两次询问手机后立即离开,
            # 下一个连接紧接着到来: 手机提问期间离开的客户端必须已撤下问题 (2026-11-16 的 E4).
            fresh = re.search(r"record=(\w+) key=([0-9a-f]{64})", receiver(ACTION_PAIR, f" --es from {computer}"))
            expect(fresh is not None, "the receiver stored no record")
            leave(launch_with_key(fresh.group(2)))
            for attempt in range(1, 4):
                client = connect()
                client.request("launch", {"program": DEMO, "pairingKey": "0" * 64})
                while True:
                    message = client.next()
                    if message.get("type") == "response":
                        expect(message.get("message") == "pairing_refused", f"attempt {attempt} answered {message.get('message')}")
                        expect(attempt == 3, f"attempt {attempt} was refused before the block (another computer waits?)")
                        expect(client.await_end(), "the refused connection stayed open")
                        lan = http_status(address, RELAY_PORT)
                        expect(closed_at_once(address, DAP_PORT), "a fresh connection of the blocked address was read")
                        expect(lan == 403, f"relay of the blocked address={lan}")
                        return f"blocked at attempt {attempt}: pairing_refused without asking, fresh connection closed, relay 403"
                    if message.get("type") == "event":
                        client.events.append(message)
                        body = message.get("body") or {}
                        if message.get("event") == "output" and WAIT_NOTICE in str(body.get("output", "")):
                            client.call("disconnect")
                            break
            raise CheckFailed("three wrong keys did not block the address")

        check("relay-lan", relay)
        check("dap-lan-waits", waits_for_the_phone)
        check("key-lan", key_from_the_lan)
        if record:
            check("key-another-address", key_from_another_address)
            check("revoke", revoke)

        if arguments.confirm:
            def ask(button: str, **extra: Any) -> tuple[DapClient, dict[str, Any]]:
                client = connect(timeout=ANSWER_TIMEOUT)
                seq = client.request("launch", {"program": DEMO, **extra})
                client.await_event("output", timeout=10.0, accept=lambda body: WAIT_NOTICE in str(body.get("output", "")))
                print(f"ACTION on the phone: tap \"{button}\" (within 90 s)", flush=True)
                return client, client.response(seq)

            def deny() -> object:
                _, answer = ask("Deny")
                expect(answer.get("message") == "pairing_refused", f"launch answered {answer.get('message')}")
                return "pairing_refused"

            def once() -> object:
                client, answer = ask("Only this time", savesPairingKey=True)
                expect(answer.get("success") is True, f"launch answered {answer.get('message')}")
                expect(not key_actions(client), f"pairing key events {key_actions(client)}")
                leave(client)
                again = connect()
                again.request("launch", {"program": DEMO})
                again.await_event("output", timeout=10.0, accept=lambda body: WAIT_NOTICE in str(body.get("output", "")))
                again.call("disconnect")
                return "allowed once, no key; the next connection asks again"

            def remember() -> object:
                client, answer = ask("Allow and remember", savesPairingKey=True)
                expect(answer.get("success") is True, f"launch answered {answer.get('message')}")
                stored = [event.get("body") or {} for event in client.events if event.get("event") == PAIRING_KEY_EVENT]
                expect(len(stored) == 1 and stored[0].get("action") == "store", f"pairing key events {key_actions(client)}")
                key = str(stored[0].get("key", ""))
                expect(re.fullmatch(r"[0-9a-f]{64}", key) is not None, "the key is not 64 hex digits")
                expect(not any(key in text for text in client.output_texts()), "the key was printed to a client that saves it")
                leave(client)
                launch_with_key(key).call("disconnect", {"terminateDebuggee": True})
                alias(True)
                try:
                    launch_with_key(key).call("disconnect", {"terminateDebuggee": True})
                finally:
                    alias(False)
                return f"the key arrived ({stored[0].get('deviceName')}); the next connections with it are not asked, also as {OTHER_ADDRESS}"

            check("e4-deny", deny)
            check("e4-only-this-time", once)
            check("e4-allow-and-remember", remember)
        # Last: it leaves the computer's address blocked for a while. zh-CN: 放在最后: 它会让电脑的地址被封锁一段时间.
        check("wrong-keys-block", wrong_keys_block)
        return finish(failures, blocked)
    finally:
        if forward:
            device.adb("forward", "--remove", f"tcp:{forward}", check=False)
        device.adb("shell", f"am broadcast -n {RECEIVER} -a {ACTION_ALIAS} --ez clear true", check=False, timeout=60)
        device.adb("shell", f"am broadcast -n {RECEIVER} -a {ACTION_CLOSE}", check=False, timeout=60)
        # The records this run stored. zh-CN: 本次运行保存的记录.
        device.adb("shell", f"run-as {PLUGIN_PACKAGE} rm -f files/paired-clients.json", check=False)


def finish(failures: int, blocked: int) -> int:
    if failures:
        print("RESULT FAIL", flush=True)
        return 1
    if blocked:
        print("RESULT BLOCKED (the computer cannot reach the phone over the network)", flush=True)
        return 2
    print("RESULT PASS", flush=True)
    return 0


if __name__ == "__main__":
    sys.exit(main())
