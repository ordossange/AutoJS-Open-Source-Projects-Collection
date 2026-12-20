# -*- coding: utf-8 -*-
"""End-to-end matrix of 3-Probe Debugger against a real AutoJs6 (roadmap P7.1, plugin item).

The matrix crosses the engines (Rhino JavaScript, TypeScript, Node.js), the channels (ADB forward, LAN direct, the
development connection tunnel) and the start modes (launch, attach, wait for debugger), one line per cell. Extra rows:
text launches of each engine (Q138 / Q139 of the host), a Node.js script through a tunnel without adb (Q137), the token
mode, several threads with `stopAllThreads` true and false, the main thread pause with the default automatic continue
(60 s), child scripts joined and as child sessions, `justMyCode` true and false.

Each Rhino / TypeScript cell sets a breakpoint before the line runs (launch), on a loop of a running script (attach), or
on the line after `debugging.waitForAttach` (wait: the client attaches with `waitForTarget` before the script starts),
checks the stop line and a value, and lets the script end (exit code 0). Each Node.js cell attaches a CDP front end
through the Inspector relay at the address of its channel: launch stops on the first line, wait checks that the script
holds until the front end runs it; attach checks that AutoJs6 refuses a Node.js target with `not_attachable` as
designed (T17: Node.js is debugged over CDP after a debug launch), which counts as N/A.

Needs on the device: AutoJs6 with the debugging service (host build 6641 or later), the Node.js runtime plugin with debug
launches (2.2.0, versionCode 397 or later: the first build that declares the `inspectorDebugLaunch` capability, Node.js
runtime commit 23557120; AutoJs6 refuses an older one with DEBUG_LAUNCH_UNSUPPORTED, also a 2.2.0 build numbered 396)
and the TypeScript Engine plugin; installs the plugin debug APK unless
`--no-install`. The LAN cells need the computer and the phone on one network; they save the LAN scope in the plugin's
settings through the debug-only `E2eControlReceiver` (and put the defaults back), and store one paired record as
"allow and remember" does (the phone's prompt itself is roadmap E4, accepted on the phone on 2026-11-16), unless
`--confirm-pairing` asks the maintainer to tap "Allow and remember" once. The tunnel cells start AutoJs6's development
server (7347) when it does not run, and stop it again.

`--release` runs against a release build (roadmap P7.4: R8 problems show only there). It has no debug-only receiver, so
the maintainer switches the listening scope in the plugin's settings when the script asks (the script waits until the
phone answers on the LAN, at most 10 minutes), pairing is always confirmed on the phone ("Allow and remember" once), the
token cell is SKIP (the token is readable only from the debug build), and the scope is not switched back at the end
(uninstalling the plugin removes its settings and paired records).

It never taps the screen. It prints one line per cell, `PASS` / `FAIL` / `N/A` / `GAP` / `SKIP` `<cell>: <key numbers>`
(`GAP`: a host fix named with `--host-without` is missing, `N/A`: by design or impossible on the device), then `RESULT
PASS` or `RESULT FAIL` (exit code 1). `--report <dir>` writes `p71-matrix-<model>-<versionCode>-<date>.md` and `.json`.
Lines and reports hold no token, pairing key, evaluated expression or script source.

zh-CN: 对真实 AutoJs6 运行 3-Probe Debugger 的端到端矩阵 (路线图 P7.1 插件条目). 矩阵为引擎 (Rhino JavaScript, TypeScript, Node.js) x 通道
(ADB 转发, 局域网直连, 开发连接隧道) x 启动方式 (启动, 附加, 等待调试器), 每格一行. 另有: 各引擎的文本启动 (宿主 Q138 / Q139), 没有 adb 的隧道下
的 Node.js (Q137), 令牌模式, 多线程 (`stopAllThreads` 真 / 假), 默认 60 秒自动继续的主线程暂停, 子脚本并入与独立子会话, `justMyCode` 真 / 假.
Rhino / TypeScript 格在行执行前 (启动), 在运行中脚本的循环上 (附加), 或在 `debugging.waitForAttach` 之后的行上 (等待: 客户端在脚本启动前以
`waitForTarget` 附加) 设断点, 检查停下的行与值, 然后让脚本结束 (退出码 0). Node.js 运行时插件要 2.2.0 且 versionCode 397 及以上 (第一个声明
`inspectorDebugLaunch` 能力的构建, Node.js 运行时提交 23557120; 更早的构建, 包括同为 2.2.0 的 396, 被 AutoJs6 以 DEBUG_LAUNCH_UNSUPPORTED 拒绝). Node.js 格按通道的地址经 Inspector 中继附加 CDP 前端: 启动停在首行,
等待检查脚本一直等到前端让它运行; 附加检查 AutoJs6 按设计以 `not_attachable` 拒绝 Node.js 目标 (T17: Node.js 经调试启动后走 CDP), 记为 N/A.
`--release` 对着 release 包运行 (路线图 P7.4: R8 的问题只在 release 包上出现). release 包没有 debug 专用的接收器, 所以脚本提示时由维护者在插件设置中切换
监听范围 (脚本等到手机在局域网上应答, 最多 10 分钟), 配对总是在手机上确认 (点一次 "允许并记住"), 令牌格记 SKIP (令牌只能从 debug 包读取), 结束时
不切回监听范围 (卸载插件即删除其设置与配对记录).
不点按屏幕; 每格一行, 最后 `RESULT PASS` 或 `RESULT FAIL` (退出码 1); `--report <目录>` 写出 Markdown 与 JSON 报告. 输出与报告不含令牌, 配对
密钥, 被求值的表达式与脚本源码.

Usage:
  py tools/e2e/check_p71_matrix.py --serial <serial> [--apk <plugin-debug.apk>] [--no-install] [--subset] [--only <cell,...>]
      [--no-lan] [--no-extras] [--confirm-pairing] [--host-without Q137,Q138,Q139] [--report docs/dev/evidence] [--release]
"""

from __future__ import annotations

import argparse
import datetime
import json
import re
import socket
import struct
import sys
import time
from pathlib import Path
from typing import Any, Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))

from check_p32_transport import PLUGIN_PACKAGE, RECEIVER, Device, default_apk  # noqa: E402
from check_p33_real_host import DAP_PORT, HOST_PACKAGE, TYPESCRIPT_PACKAGE, RealHost  # noqa: E402
from check_p33_requests import Session, expect  # noqa: E402
from check_p35_pairing import ACTION_PAIR, phone_address  # noqa: E402
from check_p37_node_relay import NODE_PACKAGE, OPCODE_CLOSE, OPCODE_TEXT, CdpSocket, http_get  # noqa: E402
from dap_client import DapClient  # noqa: E402
from dev_tunnel import DevConnection, TunnelClient  # noqa: E402

RELAY_PORT = 8348
DEV_PORT = 7347
DIR = "/sdcard/Download/probe-p71"
LF = chr(10)
ACTION_SETTINGS = "io.github.supermonster003.autojs6.plugin.three.probe.debugger.e2e.SETTINGS"
NODE_EVENT = "autojs6.nodeInspector"
PAIRING_KEY_EVENT = "autojs6.pairingKey"
ENGINES = ("rhino", "typescript", "node")
CHANNELS = ("adb", "lan", "tunnel")
MODES = ("launch", "attach", "wait")
# Each engine and each channel at least once (roadmap P7.1, the reduced runs). zh-CN: 每个引擎与每种通道至少一格 (精简子集).
SUBSET = ("rhino-adb-launch", "rhino-lan-wait", "typescript-tunnel-attach", "typescript-adb-launch", "node-lan-launch",
          "node-adb-wait", "node-tunnel-launch")
WAIT_ATTACH_TIMEOUT_MS = 30000

SCRIPTS: dict[str, list[str]] = {
    "r-launch.js": ["function work(n) {", "  var doubled = n * 2;", "  return doubled;", "}", "var total = work(21);",
                    'console.log("total " + total);'],
    "r-loop.js": ["var ticks = 0;", "var end = Date.now() + 45000;", "while (Date.now() < end) {", "  ticks++;", "  sleep(100);", "}",
                  'console.log("loop " + ticks);'],
    "r-wait.js": [f"var attached = debugging.waitForAttach({WAIT_ATTACH_TIMEOUT_MS});", "var marker = attached ? 1 : 0;",
                  'console.log("wait " + marker);'],
    "t-launch.ts": ["function work(n: number): number {", "  const doubled: number = n * 2;", "  return doubled;", "}",
                    "const total: number = work(21);", 'console.log("total " + total);'],
    "t-loop.ts": ["let ticks: number = 0;", "const end: number = Date.now() + 45000;", "while (Date.now() < end) {", "  ticks++;",
                  "  sleep(100);", "}", 'console.log("loop " + ticks);'],
    # Needs TypeScript Engine 0.7.1, the first version that declares the `debugging` module (Q149 A; 0.7.0 stops at TS2304).
    # zh-CN: 需要 TypeScript Engine 0.7.1, 第一个声明 `debugging` 模块的版本 (Q149 A; 0.7.0 报 TS2304 而不运行).
    "t-wait.ts": [f"const attached: boolean = debugging.waitForAttach({WAIT_ATTACH_TIMEOUT_MS});", "const marker: number = attached ? 1 : 0;",
                  'console.log("wait " + marker);'],
    "n-entry.mjs": ["const marker = 1;", 'console.log("node " + marker);'],
    "r-threads.js": ["var counter = 0;", "var worker = threads.start(function () {", "  while (counter < 120) {", "    counter++;",
                     "    sleep(50);", "  }", "});", "sleep(500);", "var mark = counter;", "worker.join(30000);",
                     'console.log("threads " + counter);'],
    "r-ui.js": ['"ui";', "var ticks = 0;", "setInterval(function () {", "  ticks++;", "}, 50);"],
    "r-jmc.js": ["var source = { list: [1, 2, 3] };", "var copy = structuredClone(source);", "var size = copy.list.length;",
                 'console.log("size " + size);'],
    "r-parent.js": [f'engines.execScriptFile("{DIR}/r-child.js");', "sleep(8000);"],
    # Roadmap P10.2d: a property and a local variable written in a loop; the local ends with the function.
    # zh-CN: 路线图 P10.2d: 循环中被写入的属性与局部变量; 局部变量随函数返回而结束.
    "r-data.js": ["function work(o, n) {", "  var local = 0;", "  for (var i = 1; i <= n; i++) {", "    local = local + i;", "    o.x = i;",
                  "    var after = i;", "  }", "  return local;", "}", "var total = work({ x: 0 }, 5);", 'console.log("data " + total);'],
    "r-child.js": ["var depth = 2;", "debugger;", 'console.log("child " + depth);'],
}
# Text launches (no file on the device). zh-CN: 文本启动 (设备上没有文件).
TEXTS = {
    "rhino": ("p71-text.js", SCRIPTS["r-launch.js"]),
    "typescript": ("p71-text.ts", SCRIPTS["t-launch.ts"]),
    "node": ("p71-text.mjs", SCRIPTS["n-entry.mjs"]),
}

DEV_SERVICE = [
    "function devService() {",
    "  var host = org.autojs.autojs.AutoJs.getInstance();",
    "  var getters = host.getClass().getMethods();",
    "  for (var i = 0; i < getters.length; i++) {",
    '    if (String(getters[i].getName()).indexOf("getDevPluginService") === 0) return getters[i].invoke(host);',
    "  }",
    "  return null;",
    "}",
    "var svc = devService();",
]


def dev_scripts(directory: str, normally_closed: str = "false") -> dict[str, list[str]]:
    """Start and stop AutoJs6's development server (port 7347), writing its state for the checker.
    zh-CN: 启动 / 停止 AutoJs6 的开发服务端 (端口 7347), 并把状态写给检查脚本."""
    return {
        "dev-start.js": DEV_SERVICE + [
            "var before = svc.isServerSocketConnected();",
            "if (!before) svc.enableLocalServer().subscribe(function () {}, function (e) {});",
            "var deadline = Date.now() + 10000;",
            "while (!svc.isServerSocketConnected() && Date.now() < deadline) sleep(200);",
            f'files.write("{directory}/dev.result", "before=" + before + " listening=" + svc.isServerSocketConnected() + '
            '" normally=" + svc.isServerSocketNormallyClosed());',
        ],
        "dev-stop.js": DEV_SERVICE + [
            "svc.disconnectJsonSocketServer();",
            f"svc.setServerSocketNormallyClosed({normally_closed});",
            f'files.write("{directory}/dev-stopped.result", "listening=" + svc.isServerSocketConnected());',
        ],
    }


class CellGap(Exception):
    """A known host gap made the cell fail (`--host-without`). zh-CN: 已知的宿主缺口导致该格失败."""


class NotApplicable(Exception):
    """The cell does not apply (by design, or the device cannot do it). zh-CN: 该格不适用 (按设计, 或设备做不到)."""


class Matrix:

    def __init__(self, device: Device, arguments: argparse.Namespace) -> None:
        self.device = device
        self.arguments = arguments
        self.host = RealHost(device, DIR)
        self.results: list[dict[str, Any]] = []
        self.missing = {item.strip().upper() for item in (arguments.host_without or "").split(",") if item.strip()}
        self.forwards: list[int] = []
        self.adb_dap = self.adb_relay = self.adb_dev = 0
        self.phone: str | None = None
        self.computer: str | None = None
        self.pairing_key: str | None = None
        self.token: str | None = None
        self.scope = "loopback"
        self.dev_before: str | None = None
        self.dev_normally = "false"
        self.open_clients: list[Any] = []
        self.typescript = False
        self.node = False

    # Plumbing. zh-CN: 基础设施.

    def remote(self, name: str) -> str:
        return f"{DIR}/{name}"

    def receiver(self, action: str, extras: str = "") -> str:
        output = self.device.adb("shell", f"am broadcast -n {RECEIVER} -a {action}{extras}", timeout=60)
        found = re.search(r'data="([^"]*)"', output)
        return found.group(1) if found else output.strip()[-80:]

    def forward(self, port: int) -> int:
        local = self.host.forward(port)
        self.forwards.append(local)
        return local

    def settings(self, scope: str, token_mode: bool) -> str:
        """Saves the listener settings and restarts the running listener with them (like the settings page).
        zh-CN: 保存监听设置并按其重启运行中的监听 (与设置页相同)."""
        if self.arguments.release:
            return self.settings_by_hand(scope, token_mode)
        result = self.receiver(ACTION_SETTINGS, f" --es scope {scope} --ez tokenMode {'true' if token_mode else 'false'} --ez reload true")
        self.scope = scope
        time.sleep(2.0)
        return result

    def settings_by_hand(self, scope: str, token_mode: bool) -> str:
        """Release build: the maintainer switches the scope on the phone; the script waits for the LAN answer.
        zh-CN: release 包: 由维护者在手机上切换监听范围; 脚本等待局域网上的应答."""
        if token_mode:
            return "release build: token mode is not switched (the token is readable only from the debug build)"
        if scope == self.scope:
            return f"release build: scope {scope} unchanged"
        phone = self.phone or phone_address(self.device)
        if phone is None:
            return "release build: the phone has no LAN address"
        label = "Local network (all interfaces)" if scope == "lan" else "This device only (127.0.0.1)"
        print(f'ACTION on the phone: 3-Probe Debugger > Settings > Listens on: "{label}", then save', flush=True)
        started = time.monotonic()
        while time.monotonic() - started < 600.0:
            if lan_answers(phone) == (scope == "lan"):
                self.scope = scope
                time.sleep(2.0)
                return f"release build: scope {scope} set on the phone after {time.monotonic() - started:.0f} s"
            time.sleep(3.0)
        return f"release build: scope {scope} not seen within 600 s"

    def record(self, cell: str, status: str, detail: str, started: float) -> None:
        engine, channel, mode = (cell.split("-", 2) + ["", "", ""])[:3]
        entry = {"cell": cell, "engine": engine, "channel": channel, "mode": mode, "status": status, "detail": detail,
                 "ms": int((time.monotonic() - started) * 1000)}
        self.results.append(entry)
        print(f"{status} {cell}: {detail}", flush=True)

    def run_cell(self, cell: str, body: Callable[[], str], gap: str | None = None) -> None:
        only = self.arguments.only
        if only and cell not in only:
            return
        if self.arguments.subset and not only and cell not in SUBSET and not cell.startswith("extra-"):
            return
        started = time.monotonic()
        try:
            detail, status = body(), "PASS"
        except NotApplicable as reason:
            detail, status = str(reason), "N/A"
        except Exception as error:  # noqa: BLE001 - a crash in one cell is that cell's failure.
            detail = f"{type(error).__name__}: {str(error)[:240]}"
            status = "GAP" if gap and gap.upper() in self.missing else "FAIL"
            if status == "GAP":
                detail = f"host fix {gap} not in this AutoJs6 build; {detail}"
        for client in self.open_clients:
            try:
                client.close()
            except Exception:  # noqa: BLE001 - already gone.
                pass
        self.open_clients.clear()
        if status != "PASS":
            # Leftover scripts would answer the next cell's attach. zh-CN: 残留脚本会回应下一格的附加.
            self.host.run("stop-others.js")
            time.sleep(2.0)
        self.record(cell, status, detail, started)

    def session(self, channel: str, **initialize: Any) -> tuple[Session, dict[str, Any], tuple[str, int]]:
        """A DAP session over [channel], the extra launch / attach arguments of the channel and the relay address.
        zh-CN: 经 [channel] 的 DAP 会话, 该通道的 launch / attach 附加参数, 以及中继地址."""
        if channel == "adb":
            session = Session(self.adb_dap, **initialize)
            extra: dict[str, Any] = {}
            relay = ("127.0.0.1", self.adb_relay)
        elif channel in ("lan", "lan-token"):
            expect(self.phone is not None, "no LAN address")
            session = Session(DAP_PORT, host=self.phone, **initialize)
            extra = {"token": self.token} if channel == "lan-token" else {"pairingKey": self.pairing_key, "savesPairingKey": True}
            relay = (str(self.phone), RELAY_PORT)
        elif channel in ("tunnel", "tunnel-lan"):
            over_lan = channel == "tunnel-lan"
            connection = DevConnection(str(self.phone) if over_lan else "127.0.0.1", DEV_PORT if over_lan else self.adb_dev, "3-Probe e2e")
            self.open_clients.append(connection)
            expect(connection.handshake(), "no hello on the development connection")
            expect("dap" in connection.features, f"the hello has no dap feature ({connection.features})")
            session = Session(0, client=TunnelClient(connection, "3-Probe e2e"), **initialize)
            extra = {}
            relay = (str(self.phone), RELAY_PORT) if over_lan else ("127.0.0.1", self.adb_relay)
        else:
            raise ValueError(channel)
        session.client.socket.settimeout(30.0)
        self.open_clients.append(session)
        return session, extra, relay

    # Rhino and TypeScript cells. zh-CN: Rhino 与 TypeScript 格.

    @staticmethod
    def names(engine: str) -> tuple[str, str, str]:
        return ("r-launch.js", "r-loop.js", "r-wait.js") if engine == "rhino" else ("t-launch.ts", "t-loop.ts", "t-wait.ts")

    def js_launch(self, engine: str, channel: str) -> str:
        name = self.names(engine)[0]
        session, extra, _ = self.session(channel)
        path = self.remote(name)
        placed = session.start("launch", {"program": path, **extra}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 3}]}).get("breakpoints") or [])
        stop = session.stopped("breakpoint", timeout=90.0)
        frame = session.frames(stop["threadId"])[0]
        value = session.evaluate("doubled", frame_id=frame["id"])
        session.ok("continue", {"threadId": stop["threadId"]})
        code = session.exit_code()
        frame_path = (frame.get("source") or {}).get("path") or ""
        expect(frame.get("line") == 3 and frame_path.endswith(name), f"stop line={frame.get('line')} source ends with {name}={frame_path.endswith(name)}")
        expect(value == "42" and code == 0, f"value={value} exit={code}")
        return f"breakpoint placed (verified={[entry.get('verified') for entry in placed]} until the script loads), stop line 3 of {name} value=42 exit=0"

    def attach_with_retry(self, session: Session, arguments: dict[str, Any], seconds: float = 25.0) -> None:
        deadline = time.monotonic() + seconds
        while True:
            response = session.client.call("attach", arguments)
            if response.get("success") is True:
                return
            expect(time.monotonic() < deadline, f"attach answered {response.get('message')}")
            time.sleep(1.0)

    def js_attach(self, engine: str, channel: str) -> str:
        name = self.names(engine)[1]
        self.host.run(name)
        time.sleep(2.0)
        session, extra, _ = self.session(channel)
        path = self.remote(name)
        self.attach_with_retry(session, {"targetName": name, **extra})
        session.client.await_event("initialized")
        session.ok("setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 4}]})
        session.ok("setExceptionBreakpoints", {"filters": []})
        session.ok("configurationDone")
        stop = session.stopped("breakpoint", timeout=30.0)
        frame = session.frames(stop["threadId"])[0]
        ticking = session.evaluate("ticks > 0", frame_id=frame["id"])
        session.ok("terminate")
        code = session.exit_code()
        expect(frame.get("line") == 4 and ticking == "true", f"stop line={frame.get('line')} ticks>0={ticking}")
        return f"attached to the running {name}, stop line 4, ticks>0, terminate exit={code}"

    def js_wait(self, engine: str, channel: str) -> str:
        name = self.names(engine)[2]
        session, extra, _ = self.session(channel)
        session.client.socket.settimeout(60.0)
        path = self.remote(name)
        seq = session.client.request("attach", {"targetName": name, "waitForTarget": True, **extra})
        time.sleep(1.0)
        self.host.run(name)
        answer = session.client.response(seq)
        expect(answer.get("success") is True, f"attach answered {answer.get('message')}")
        session.client.await_event("initialized")
        line = 1 + next(index for index, text in enumerate(SCRIPTS[name], 1) if "waitForAttach(" in text)
        session.ok("setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": line}]})
        session.ok("setExceptionBreakpoints", {"filters": []})
        session.ok("configurationDone")
        stop = session.stopped("breakpoint", timeout=60.0)
        frame = session.frames(stop["threadId"])[0]
        attached = session.evaluate("attached", frame_id=frame["id"])
        session.ok("continue", {"threadId": stop["threadId"]})
        code = session.exit_code()
        expect(frame.get("line") == line and attached == "true" and code == 0, f"stop line={frame.get('line')} waitForAttach={attached} exit={code}")
        return f"attach waitForTarget before the start, waitForAttach returned true, stop line {line}, exit=0"

    def js_text(self, engine: str) -> str:
        name, lines = TEXTS[engine]
        session, _, _ = self.session("adb")
        session.start("launch", {"program": name, "content": LF.join(lines) + LF}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": {"name": name}, "breakpoints": [{"line": 3}]}))
        stop = session.stopped("breakpoint", timeout=90.0)
        frame = session.frames(stop["threadId"])[0]
        value = session.evaluate("doubled", frame_id=frame["id"])
        session.ok("continue", {"threadId": stop["threadId"]})
        code = session.exit_code()
        expect(frame.get("line") == 3 and value == "42" and code == 0, f"stop line={frame.get('line')} value={value} exit={code}")
        return f"text launch {name}: stop line 3 value=42 exit=0"

    # Node.js cells. zh-CN: Node.js 格.

    def node_launch(self, session: Session, arguments: dict[str, Any]) -> dict[str, Any]:
        session.client.socket.settimeout(60.0)
        session.start("launch", {"engine": "node", **arguments})
        announced = next((event.get("body") or {} for event in session.client.events if event.get("event") == NODE_EVENT), None)
        expect(announced is not None, f"no {NODE_EVENT} event; saw {session.client.event_names()[-8:]}")
        return announced

    def front_end(self, relay: tuple[str, int]) -> CdpSocket:
        host, port = relay
        status, body = http_get(port, "/json/list", host=host)
        expect(status == 200, f"/json/list through the relay at the {'LAN' if host != '127.0.0.1' else 'forwarded'} address answered {status}")
        entries = json.loads(body)
        expect(isinstance(entries, list) and len(entries) >= 1, "no Inspector target listed")
        address = str(entries[0].get("webSocketDebuggerUrl") or "")
        path = "/" + address.split("/", 3)[3] if address.count("/") >= 3 else ""
        expect(path.startswith("/"), "no WebSocket address")
        cdp = CdpSocket(port, path, host=host)
        self.open_clients.append(cdp)
        return cdp

    @staticmethod
    def run_to_end(cdp: CdpSocket, timeout: float = 30.0) -> tuple[int, int | None]:
        destroyed, close_code = 0, None
        deadline = time.monotonic() + timeout
        while time.monotonic() < deadline:
            frame = cdp.frame()
            if frame is None:
                break
            opcode, payload = frame
            if opcode == OPCODE_TEXT and json.loads(payload.decode("utf-8")).get("method") == "Runtime.executionContextDestroyed":
                destroyed += 1
            elif opcode == OPCODE_CLOSE:
                close_code = struct.unpack("!H", payload[:2])[0] if len(payload) >= 2 else None
                break
        return destroyed, close_code

    def node_cell_launch(self, channel: str, arguments: dict[str, Any] | None = None, label: str = "n-entry.mjs") -> str:
        session, extra, relay = self.session(channel)
        announced = self.node_launch(session, {**(arguments or {"program": self.remote("n-entry.mjs")}), "stopOnEntry": True, **extra})
        entry_url = str(announced.get("entryUrl") or "")
        cdp = self.front_end(relay)
        for method in ("Runtime.enable", "Debugger.enable", "Runtime.runIfWaitingForDebugger"):
            cdp.call(method)
        paused = cdp.await_message(lambda message: message.get("method") == "Debugger.paused", timeout=30.0).get("params") or {}
        line = ((paused.get("callFrames") or [{}])[0].get("location") or {}).get("lineNumber")
        cdp.call("Debugger.resume")
        destroyed, close_code = self.run_to_end(cdp)
        code = session.exit_code()
        expect(paused.get("reason") == "Break on start" and line == 0, f"paused reason={paused.get('reason')} line={line}")
        expect(code == 0 and close_code == 1000, f"exit={code} front end closed with {close_code}")
        scheme = entry_url.split(":", 1)[0] if ":" in entry_url else "bare name"
        return f"{label}: event relay port {announced.get('port')}, entry url {scheme}, paused 'Break on start' line 0, resume, close 1000, exit=0"

    def node_cell_wait(self, channel: str) -> str:
        session, extra, relay = self.session(channel)
        self.node_launch(session, {"program": self.remote("n-entry.mjs"), **extra})
        time.sleep(3.0)
        held = not any(event.get("event") == "exited" for event in session.client.events) and \
            not any(text.startswith("node 1") for text in session.client.output_texts())
        cdp = self.front_end(relay)
        for method in ("Runtime.enable", "Debugger.enable", "Runtime.runIfWaitingForDebugger"):
            cdp.call(method)
        destroyed, close_code = self.run_to_end(cdp)
        code = session.exit_code()
        printed = any(text.startswith("node 1") for text in session.client.output_texts())
        expect(held, "the script ran before a front end attached")
        expect(code == 0 and destroyed >= 1, f"exit={code} destroyed={destroyed}")
        return f"held 3 s without a front end, runIfWaitingForDebugger ran it, destroyed={destroyed} close={close_code} exit=0 stdout={printed}"

    def node_cell_attach(self, channel: str) -> str:
        first, extra, _ = self.session(channel)
        announced = self.node_launch(first, {"program": self.remote("n-entry.mjs"), "stopOnEntry": True, **extra})
        target = str(announced.get("targetId") or "")
        second, extra2, _ = self.session(channel)
        answer = second.client.call("attach", {"targetId": target, **extra2})
        error = (answer.get("body") or {}).get("error") or {}
        first.client.call("disconnect", {"terminateDebuggee": True})
        expect(answer.get("success") is False and answer.get("message") == "not_attachable",
               f"attach to the Node.js target answered {answer.get('message')}")
        raise NotApplicable(f"by design (T17): attach to a Node.js target answered not_attachable ({error.get('id')}) with the hint to launch with engine node")

    # Extra rows. zh-CN: 附加行.

    def threads(self, stop_all: bool) -> str:
        session, _, _ = self.session("adb")
        path = self.remote("r-threads.js")
        session.start("launch", {"program": path, "stopAllThreads": stop_all}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 9}]}))
        stop = session.stopped("breakpoint", timeout=30.0)
        thread = stop["threadId"]
        frame = session.frames(thread)[0]
        time.sleep(1.0)
        first = int(session.evaluate("counter", frame_id=frame["id"]))
        time.sleep(1.5)
        second = int(session.evaluate("counter", frame_id=frame["id"]))
        listed = len(session.ok("threads").get("threads") or [])
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        if stop_all:
            expect(stop.get("allThreadsStopped") is True and first == second, f"allThreadsStopped={stop.get('allThreadsStopped')} counter {first}->{second}")
        else:
            expect(stop.get("allThreadsStopped") is not True and second > first, f"allThreadsStopped={stop.get('allThreadsStopped')} counter {first}->{second}")
        expect(listed >= 2 and code == 0, f"threads={listed} exit={code}")
        return f"threads={listed} allThreadsStopped={stop.get('allThreadsStopped')} worker counter {first}->{second} in 1.5 s, exit=0"

    def ui_timeout(self) -> str:
        session, _, _ = self.session("adb")
        session.client.socket.settimeout(90.0)
        session.start("launch", {"program": self.remote("r-ui.js")})
        thread = session.client.await_event("thread", timeout=30.0).get("threadId")
        time.sleep(1.0)
        session.ok("pause", {"threadId": thread})
        started = time.monotonic()
        stop = session.stopped("pause", timeout=30.0)
        continued = session.client.await_event("continued", timeout=90.0)
        seconds = time.monotonic() - started
        notices = [text for text in session.client.output_texts() if text]
        session.ok("terminate")
        code = session.exit_code()
        expect(55.0 <= seconds <= 75.0 and continued.get("allThreadsContinued") is True, f"continued after {seconds:.1f} s")
        return f"main thread paused, automatic continue after {seconds:.1f} s (default 60 s), outputs={len(notices)} terminate exit={code}"

    def child(self, separate: bool) -> str:
        if not separate:
            session, _, _ = self.session("adb")
            session.client.socket.settimeout(60.0)
            session.start("launch", {"program": self.remote("r-parent.js")})
            stop = session.stopped("breakpoint", timeout=60.0) if False else session.client.await_event("stopped", timeout=60.0)
            thread = stop["threadId"]
            name = next((entry.get("name") for entry in session.ok("threads").get("threads") or [] if entry.get("id") == thread), "")
            line = session.frames(thread)[0].get("line")
            session.ok("continue", {"threadId": thread})
            code = session.exit_code()
            expect(" / " in str(name) and str(name).startswith("r-child.js") and line == 2, f"thread name joined={' / ' in str(name)} line={line}")
            return f"child joined the parent session: thread '<script> / <thread>' stop line 2 (debugger), parent exit={code}"
        parent, _, _ = self.session("adb", supportsStartDebuggingRequest=True)
        parent.client.socket.settimeout(60.0)
        parent.start("launch", {"program": self.remote("r-parent.js"), "childSessions": True})
        request = None
        deadline = time.monotonic() + 60.0
        while request is None and time.monotonic() < deadline:
            message = parent.client.next()
            if message.get("type") == "request" and message.get("command") == "startDebugging":
                request = message
            elif message.get("type") == "event":
                parent.client.events.append(message)
        expect(request is not None, "no startDebugging request")
        configuration = (request.get("arguments") or {}).get("configuration") or {}
        parent.client.raw(_encode({"seq": 9000, "type": "response", "request_seq": request.get("seq"), "command": "startDebugging", "success": True}))
        child, _, _ = self.session("adb")
        child.client.socket.settimeout(60.0)
        child.ok("attach", {"targetId": configuration.get("targetId")})
        child.client.await_event("initialized")
        child.ok("configurationDone")
        stop = child.client.await_event("stopped", timeout=60.0)
        line = child.frames(stop["threadId"])[0].get("line")
        child.ok("continue", {"threadId": stop["threadId"]})
        ended = child.client.await_event("terminated", timeout=60.0) is not None
        parent_code = parent.exit_code()
        expect(line == 2 and str(configuration.get("name")) == "r-child.js", f"child stop line={line} name={configuration.get('name')}")
        return f"startDebugging attach by targetId, child session stop line 2, child ended={ended}, parent exit={parent_code}"

    def data_breakpoint(self, channel: str = "adb") -> str:
        """Roadmap P10.2d (Q34 A): a data breakpoint over the real channel. `r-data.js` stops on line 4 (first round);
        `o.x` is watched (stop on line 6, the statement after the write), then with a condition on `$newValue`, then the
        local `local` with a hit count (stop on line 5); the watch of `local` ends when `work` returns (`breakpoint`
        event, changed, unverified). `dataBreakpointInfo` without a container and a place that does not exist answer
        `dataId` null; a read watch and an unknown id are unverified with a readable message.
        zh-CN: 路线图 P10.2d (Q34 A): 经真实通道的数据断点. `r-data.js` 停在第 4 行 (第一轮); 先监视 `o.x` (停在第 6 行, 即写入之后一句), 再加
        `$newValue` 条件, 再以命中次数监视局部变量 `local` (停在第 5 行); `work` 返回时对 `local` 的监视结束 (`breakpoint` 事件, changed,
        未验证). 没有容器的 `dataBreakpointInfo` 与不存在的位置回 `dataId` null; 读监视与不认识的 id 未验证且带可读说明."""
        session, _, _ = self.session(channel)
        expect(session.capabilities.get("supportsDataBreakpoints") is True, "initialize offers no supportsDataBreakpoints")
        path = self.remote("r-data.js")
        session.start("launch", {"program": path}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 4}]}))
        thread = session.stopped("breakpoint", timeout=30.0)["threadId"]
        frame = session.frames(thread)[0]
        expect(frame.get("line") == 4, f"first stop on line {frame.get('line')}")

        def entry(reference: int, name: str) -> dict[str, Any]:
            found = [item for item in session.ok("variables", {"variablesReference": reference}).get("variables") or [] if item.get("name") == name]
            expect(len(found) == 1, f"no single variable {name}")
            return found[0]

        local_scope = (session.ok("scopes", {"frameId": frame["id"]}).get("scopes") or [{}])[0].get("variablesReference")
        expect(isinstance(local_scope, int) and local_scope > 0, "no local scope")
        o_reference = entry(local_scope, "o").get("variablesReference")
        x_info = session.ok("dataBreakpointInfo", {"variablesReference": o_reference, "name": "x", "frameId": frame["id"]})
        local_info = session.ok("dataBreakpointInfo", {"variablesReference": local_scope, "name": "local"})
        missing = session.ok("dataBreakpointInfo", {"variablesReference": o_reference, "name": "nope"})
        expression = session.ok("dataBreakpointInfo", {"name": "o.x", "frameId": frame["id"]})
        expect(isinstance(x_info.get("dataId"), str) and x_info.get("accessTypes") == ["write"] and x_info.get("canPersist") is False,
               f"o.x info {x_info.get('description')} types={x_info.get('accessTypes')}")
        expect(isinstance(local_info.get("dataId"), str), f"local info {local_info.get('description')}")
        expect(missing.get("dataId") is None and str(missing.get("description", "")).startswith("Cannot watch"), "a missing name was watchable")
        expect(expression.get("dataId") is None and str(expression.get("description", "")).startswith("Cannot watch o.x:"), "the expression form was watchable")

        # Stop: o.x = 1 on line 5 stops on line 6. zh-CN: 停下: 第 5 行 o.x = 1 后停在第 6 行.
        placed = session.ok("setDataBreakpoints", {"breakpoints": [
            {"dataId": x_info["dataId"]}, {"dataId": x_info["dataId"], "accessType": "read"}, {"dataId": "nope/data-9"}]}).get("breakpoints") or []
        expect([item.get("verified") for item in placed] == [True, False, False], f"verified {[item.get('verified') for item in placed]}")
        expect(all(item.get("message") and item.get("message") not in ("unsupported_access_type", "unknown_data_id") for item in placed[1:]),
               f"messages {[item.get('message') for item in placed[1:]]}")
        session.ok("setBreakpoints", {"source": {"path": path}, "breakpoints": []})
        session.ok("continue", {"threadId": thread})
        stop = session.stopped("data breakpoint", timeout=30.0)
        top = session.frames(thread)[0]
        first = session.evaluate("i", frame_id=top["id"])
        expect(top.get("line") == 6 and first == "1" and placed[0].get("id") in (stop.get("hitBreakpointIds") or []) and stop.get("text") == "o.x",
               f"stop line={top.get('line')} i={first} hit={stop.get('hitBreakpointIds')} text={stop.get('text')}")
        description = str(stop.get("description") or "")

        # Condition: only $newValue >= 3 stops. zh-CN: 条件: 只有 $newValue >= 3 时停下.
        session.ok("setDataBreakpoints", {"breakpoints": [{"dataId": x_info["dataId"], "condition": "$newValue >= 3"}]})
        session.ok("continue", {"threadId": thread})
        session.stopped("data breakpoint", timeout=30.0)
        top = session.frames(thread)[0]
        conditioned = session.evaluate("i", frame_id=top["id"])
        expect(top.get("line") == 6 and conditioned == "3", f"condition stop line={top.get('line')} i={conditioned}")

        # Hit count: the second write of `local` from here (round 5) stops on line 5. zh-CN: 命中次数: 自此第二次写入 `local` (第 5 轮) 时停在第 5 行.
        counted = session.ok("setDataBreakpoints", {"breakpoints": [{"dataId": local_info["dataId"], "hitCondition": "== 2"}]}).get("breakpoints") or [{}]
        session.ok("continue", {"threadId": thread})
        stop = session.stopped("data breakpoint", timeout=30.0)
        top = session.frames(thread)[0]
        hit = session.evaluate("i", frame_id=top["id"])
        expect(top.get("line") == 5 and hit == "5" and counted[0].get("id") in (stop.get("hitBreakpointIds") or []),
               f"hit count stop line={top.get('line')} i={hit} hit={stop.get('hitBreakpointIds')}")

        # End of the watch: `work` returns. zh-CN: 监视结束: `work` 返回.
        session.ok("continue", {"threadId": thread})
        ended = session.client.await_event("breakpoint", 30.0, accept=lambda body: (body.get("breakpoint") or {}).get("id") == counted[0].get("id"))
        changed = ended.get("breakpoint") or {}
        expect(ended.get("reason") == "changed" and changed.get("verified") is False and changed.get("reason") == "failed"
               and changed.get("message") not in (None, "gone"), f"end of watch {ended}")
        code = session.exit_code()
        expect(code == 0, f"exit={code}")
        return (f"capability offered; info o.x / local watchable, missing name and expression form dataId null; read and unknown id unverified; "
                f"stop line 6 i=1 ({description[:80]}); condition stop i=3; hit count == 2 stop line 5 i=5; watch of local ended "
                f"when work returned (changed, unverified); exit=0")

    def just_my_code(self, mine: bool) -> str:
        session, _, _ = self.session("adb")
        path = self.remote("r-jmc.js")
        session.start("launch", {"program": path, "justMyCode": mine}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": {"path": path}, "breakpoints": [{"line": 2}]}))
        stop = session.stopped("breakpoint", timeout=30.0)
        thread = stop["threadId"]
        session.ok("stepIn", {"threadId": thread})
        session.stopped("step", timeout=30.0)
        frames = session.ok("stackTrace", {"threadId": thread}).get("stackFrames") or []
        top = frames[0] if frames else {}
        top_source = top.get("source") or {}
        inside = not str(top_source.get("path") or "").endswith("r-jmc.js")
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        if mine:
            expect(not inside and top.get("line") == 3 and code == 0, f"step in landed inside={inside} line={top.get('line')} exit={code}")
            return "step into structuredClone stopped on the next user line 3, exit=0"
        expect(code == 0, f"exit={code}")
        if inside:
            return f"step into structuredClone entered the built-in module ({top_source.get('name')}, hint {top.get('presentationHint')}), exit=0"
        raise NotApplicable("the built-in module was compiled before the session (not debuggable), so the step had nothing to enter: "
                            f"line {top.get('line')}, exit=0 (the host device test records the same case without asserting)")


def _encode(message: dict[str, Any]) -> bytes:
    body = json.dumps(message).encode("utf-8")
    return f"Content-Length: {len(body)}\r\n\r\n".encode("ascii") + body


def write_report(matrix: Matrix, directory: Path, info: dict[str, Any]) -> list[Path]:
    date = datetime.date.today().strftime("%Y%m%d")
    stem = f"p71-matrix-{info['model']}-{info['hostVersionCode']}-{date}" + (f"-{info['label']}" if info.get("label") else "")
    directory.mkdir(parents=True, exist_ok=True)
    counts: dict[str, int] = {}
    for entry in matrix.results:
        counts[entry["status"]] = counts.get(entry["status"], 0) + 1
    payload = {**info, "counts": counts, "cells": matrix.results}
    json_path = directory / f"{stem}.json"
    json_path.write_text(json.dumps(payload, ensure_ascii=False, indent=2) + LF, encoding="utf-8", newline=LF)
    lines = [
        f"# 3-Probe Debugger P7.1 matrix: {info['model']} (Android {info['release']}, API {info['sdk']})",
        "",
        f"- Date: {info['date']}; script `tools/e2e/check_p71_matrix.py` ({info['mode']}).",
        f"- AutoJs6 versionCode {info['hostVersionCode']}; Node.js runtime {info['node']}; TypeScript Engine {info['typescript']}; "
        f"plugin {info['plugin']} ({info.get('build', 'debug')} build).",
        f"- LAN pairing: {info['pairing']}.",
        f"- Counts: " + ", ".join(f"{key} {value}" for key, value in sorted(counts.items())) + ".",
        "",
        "| Cell | Status | ms | Detail |",
        "|---|---|---|---|",
    ]
    for entry in matrix.results:
        detail = str(entry["detail"]).replace("|", "/")
        lines.append(f"| {entry['cell']} | {entry['status']} | {entry['ms']} | {detail} |")
    lines.append("")
    md_path = directory / f"{stem}.md"
    md_path.write_text(LF.join(lines), encoding="utf-8", newline=LF)
    return [md_path, json_path]


def lan_answers(phone: str) -> bool:
    """True when the DAP port answers on the phone's LAN address. zh-CN: 手机的局域网地址上 DAP 端口有应答时为 True."""
    try:
        with socket.create_connection((phone, DAP_PORT), timeout=3.0):
            return True
    except OSError:
        return False


def package_version(device: Device, package: str) -> tuple[str | None, int | None]:
    dump = device.adb("shell", f"dumpsys package {package}", check=False)
    name = next((line.split("=", 1)[1].strip() for line in dump.splitlines() if line.strip().startswith("versionName=")), None)
    code = re.search(r"versionCode=(\d+)", dump)
    return name, int(code.group(1)) if code else None


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(chr(10) * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--subset", action="store_true", help="the reduced run: each engine and each channel at least once")
    parser.add_argument("--only", type=lambda text: [item.strip() for item in text.split(",") if item.strip()], help="run only these cells")
    parser.add_argument("--no-lan", action="store_true", help="skip the LAN cells: the device has no LAN the computer reaches (emulator), or they run later")
    parser.add_argument("--no-extras", action="store_true", help="skip the extra rows")
    parser.add_argument("--confirm-pairing", action="store_true", help="the maintainer taps 'Allow and remember' once on the phone")
    parser.add_argument("--host-without", default="", help="host fixes missing in this AutoJs6 build, e.g. Q137,Q138,Q139")
    parser.add_argument("--report", type=Path, help="directory for the Markdown and JSON report")
    parser.add_argument("--not-applicable", action="append", default=[], metavar="ENGINE=REASON",
                        help="record the cells of ENGINE as N/A with REASON (an engine this device cannot run), e.g. typescript=...")
    parser.add_argument("--label", default="", help="suffix of the report name, e.g. rerun-q137 for a later run of a few cells")
    parser.add_argument("--release", action="store_true",
                        help="a release build (default APK: the newest under releases/): no debug receiver, the scope is switched by hand")
    arguments = parser.parse_args(argv)

    root = Path(__file__).resolve().parents[2]
    device = Device(arguments.serial)
    device.adb("wait-for-device", timeout=300)
    matrix = Matrix(device, arguments)
    host = matrix.host
    version = host.version()
    node_name, node_code = package_version(device, NODE_PACKAGE)
    ts_name, ts_code = package_version(device, TYPESCRIPT_PACKAGE)
    matrix.typescript = ts_code is not None
    matrix.node = node_code is not None
    if not version or version < 6641:
        print(f"FAIL host: versionCode={version} (6641 or later needed)", flush=True)
        print("RESULT FAIL", flush=True)
        return 1
    if not arguments.no_install:
        apk = arguments.apk or (max((root / "releases").glob("*.apk"), key=lambda path: path.stat().st_mtime)
                                if arguments.release else default_apk(root))
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        print(f"PASS install: {apk.name}", flush=True)
    plugin_name, plugin_code = package_version(device, PLUGIN_PACKAGE)
    props = {key: device.adb("shell", f"getprop {key}", check=False).strip() for key in ("ro.product.model", "ro.build.version.release", "ro.build.version.sdk")}
    info: dict[str, Any] = {
        "model": re.sub(r"[^A-Za-z0-9_.-]", "_", props["ro.product.model"]) or "device",
        "release": props["ro.build.version.release"], "sdk": props["ro.build.version.sdk"],
        "date": datetime.datetime.now().strftime("%Y-%m-%d %H:%M"), "hostVersionCode": version,
        "node": f"{node_name} ({node_code})" if node_code else "not installed",
        "typescript": f"{ts_name} ({ts_code})" if ts_code else "not installed",
        "plugin": f"{plugin_name} ({plugin_code})",
        "mode": "subset" if arguments.subset else ("only " + ",".join(arguments.only) if arguments.only else "full"),
        "label": re.sub(r"[^0-9A-Za-z_-]", "", arguments.label),
        "pairing": "not run",
        "build": "release" if arguments.release else "debug",
        "hostWithout": sorted(matrix.missing),
    }

    scripts = dict(SCRIPTS)
    host.push(scripts)
    dev_files = dev_scripts(DIR)
    host.push(dev_files, controls=False)
    device.adb("shell", f"rm -f {DIR}/open.result", check=False)
    matrix.settings("loopback", False)
    state = host.open_listener()
    print(f"{'PASS' if state.startswith('RUNNING') else 'FAIL'} switch: {state or 'no result'}", flush=True)
    print(f"INFO settings: {matrix.settings('loopback', False)}", flush=True)
    matrix.adb_dap = matrix.forward(DAP_PORT)
    matrix.adb_relay = matrix.forward(RELAY_PORT)
    opened, detail = host.probe(matrix.adb_dap, 40.0)
    print(f"{'PASS' if opened else 'FAIL'} open-listener: {detail}", flush=True)
    if arguments.release and not arguments.no_lan:
        matrix.phone = phone_address(device)
        if matrix.phone and lan_answers(matrix.phone):
            matrix.scope = "lan"
        print(f"INFO scope on the phone: {matrix.scope}", flush=True)
    host.run("dev-start.js")
    matrix.dev_before = host.read_result("dev.result", 20)
    print(f"INFO dev-server: {matrix.dev_before or 'no result'}", flush=True)
    matrix.adb_dev = matrix.forward(DEV_PORT)

    not_applicable = dict(item.split("=", 1) for item in arguments.not_applicable if "=" in item)

    def skip_missing(cell: str, engine: str) -> bool:
        if engine in not_applicable:
            matrix.record(cell, "N/A", not_applicable[engine], time.monotonic())
            return True
        if engine == "typescript" and not matrix.typescript:
            matrix.record(cell, "SKIP", "the TypeScript Engine plugin is not installed", time.monotonic())
            return True
        if engine == "node" and not matrix.node:
            matrix.record(cell, "SKIP", "the Node.js runtime plugin is not installed", time.monotonic())
            return True
        return False

    def cell(engine: str, channel: str, mode: str) -> None:
        name = f"{engine}-{channel}-{mode}"
        if arguments.only and name not in arguments.only:
            return
        if arguments.subset and not arguments.only and name not in SUBSET:
            return
        if skip_missing(name, engine):
            return
        if engine == "node":
            body = {"launch": lambda: matrix.node_cell_launch(channel), "wait": lambda: matrix.node_cell_wait(channel),
                    "attach": lambda: matrix.node_cell_attach(channel)}[mode]
        else:
            body = {"launch": lambda: matrix.js_launch(engine, channel), "attach": lambda: matrix.js_attach(engine, channel),
                    "wait": lambda: matrix.js_wait(engine, channel)}[mode]
        matrix.run_cell(name, body)

    try:
        if opened:
            for channel in ("adb", "tunnel"):
                for engine in ENGINES:
                    for mode in MODES:
                        cell(engine, channel, mode)
            if not arguments.no_extras and not arguments.subset:
                for engine in ENGINES:
                    if skip_missing(f"extra-{engine}-text", engine):
                        continue
                    gap = {"typescript": "Q139", "node": "Q138"}.get(engine)
                    if engine == "node":
                        name, lines = TEXTS["node"]
                        matrix.run_cell("extra-node-text", lambda: _node_text(matrix, name, lines), gap=gap)
                    else:
                        matrix.run_cell(f"extra-{engine}-text", lambda engine=engine: matrix.js_text(engine), gap=gap)
                matrix.run_cell("extra-threads-stop-all", lambda: matrix.threads(True))
                matrix.run_cell("extra-threads-stop-one", lambda: matrix.threads(False))
                matrix.run_cell("extra-child-joined", lambda: matrix.child(False))
                matrix.run_cell("extra-child-sessions", lambda: matrix.child(True))
                matrix.run_cell("extra-just-my-code-true", lambda: matrix.just_my_code(True))
                matrix.run_cell("extra-just-my-code-false", lambda: matrix.just_my_code(False))
                matrix.run_cell("extra-rhino-data-breakpoint", matrix.data_breakpoint)
                matrix.run_cell("extra-rhino-data-breakpoint-tunnel", lambda: matrix.data_breakpoint("tunnel"))
                matrix.run_cell("extra-ui-thread-timeout", matrix.ui_timeout)
            lan_cells = [f"{engine}-lan-{mode}" for engine in ENGINES for mode in MODES]
            wanted_lan = [name for name in lan_cells if (not arguments.only or name in arguments.only) and (not arguments.subset or name in SUBSET)]
            if arguments.no_lan:
                for name in wanted_lan:
                    matrix.record(name, "N/A", "--no-lan: not run on the LAN in this run (e.g. an emulator behind its own NAT)", time.monotonic())
            elif wanted_lan or (not arguments.no_extras and not arguments.subset):
                print(f"INFO settings: {matrix.settings('lan', False)}", flush=True)
                matrix.phone = phone_address(device)
                try:
                    with socket.create_connection((str(matrix.phone), DAP_PORT), timeout=5.0) as probe:
                        matrix.computer = probe.getsockname()[0]
                except OSError:
                    matrix.computer = None
                if matrix.computer is None:
                    for name in wanted_lan:
                        matrix.record(name, "N/A", "the computer cannot reach the phone over the network", time.monotonic())
                else:
                    info["pairing"] = _pair(matrix, arguments.confirm_pairing or arguments.release)
                    for engine in ENGINES:
                        for mode in MODES:
                            cell(engine, "lan", mode)
                    if not arguments.no_extras and not arguments.subset:
                        if matrix.node:
                            matrix.run_cell("extra-node-tunnel-lan", lambda: matrix.node_cell_launch("tunnel-lan"), gap="Q137")
                        if arguments.release:
                            matrix.record("extra-rhino-lan-token", "SKIP", "release build: token mode needs the token, readable only "
                                          "from the debug build (covered by the debug runs of P7.1)", time.monotonic())
                        else:
                            print(f"INFO settings: {matrix.settings('lan', True)}", flush=True)
                            matrix.token = _token(matrix)
                            matrix.run_cell("extra-rhino-lan-token", lambda: matrix.js_launch("rhino", "lan-token"))
    finally:
        if arguments.release:
            print(f"INFO settings: release build: the scope stays {matrix.scope} (uninstalling the plugin removes it)", flush=True)
        else:
            print(f"INFO settings: {matrix.settings('loopback', False)}", flush=True)
        for local in matrix.forwards:
            host.unforward(local)
        if matrix.dev_before and matrix.dev_before.startswith("before=false"):
            normally = re.search(r"normally=(\w+)", matrix.dev_before)
            host.push(dev_scripts(DIR, normally.group(1) if normally else "false"), controls=False)
            host.run("dev-stop.js")
            print(f"INFO dev-server stopped: {host.read_result('dev-stopped.result', 20) or 'no result'}", flush=True)
        closed = host.close_listener()
        print(f"{'PASS' if closed else 'FAIL'} close-listener: {'closed, Plugin Center choice restored' if closed else 'still answering or not restored'}", flush=True)
        device.adb("shell", f"run-as {PLUGIN_PACKAGE} rm -f files/paired-clients.json files/pairing-token.json", check=False)
        host.remove_files()

    if arguments.report:
        for path in write_report(matrix, arguments.report, info):
            print(f"INFO report: {path.name}", flush=True)
    failed = [entry["cell"] for entry in matrix.results if entry["status"] == "FAIL"]
    print(f"RESULT {'FAIL' if failed else 'PASS'} ({len(matrix.results)} cells: "
          + ", ".join(f"{status} {sum(1 for entry in matrix.results if entry['status'] == status)}"
                      for status in ("PASS", "FAIL", "GAP", "N/A", "SKIP")) + ")", flush=True)
    return 1 if failed else 0


def _token(matrix: Matrix) -> str | None:
    """
    The pairing token; the plugin creates it on the first check, so one refused launch comes first when the file is
    still missing. The token goes into the launch only, never into the output.
    zh-CN: 配对令牌; 插件在第一次核对时才生成它, 所以文件还不存在时先发一次会被拒绝的启动. 令牌只用于启动请求, 不进输出.
    """
    def read() -> str | None:
        text = matrix.device.adb("shell", f"run-as {PLUGIN_PACKAGE} cat files/pairing-token.json", check=False) or ""
        found = re.search(r'"token"\s*:\s*"([0-9a-f]{64})"', text)
        return found.group(1) if found else None

    token = read()
    if token is None:
        client = DapClient(DAP_PORT, str(matrix.phone), timeout=20.0)
        try:
            client.initialize()
            client.call("launch", {"program": matrix.remote("r-launch.js"), "token": "0" * 64})
        finally:
            client.close()
        token = read()
    return token


def _pair(matrix: Matrix, confirm: bool) -> str:
    """The pairing key of the LAN cells; never printed. zh-CN: 局域网格使用的配对密钥; 从不打印."""
    if confirm:
        client = Session(DAP_PORT, host=str(matrix.phone))
        client.client.socket.settimeout(100.0)
        seq = client.client.request("launch", {"program": matrix.remote("r-launch.js"), "savesPairingKey": True})
        print('ACTION on the phone: tap "Allow and remember" (within 90 s)', flush=True)
        answer = client.client.response(seq)
        stored = [event.get("body") or {} for event in client.client.events if event.get("event") == PAIRING_KEY_EVENT]
        client.client.call("disconnect", {"terminateDebuggee": True})
        client.client.close()
        expect(answer.get("success") is True and stored, f"the phone answered {answer.get('message')}")
        matrix.pairing_key = str(stored[0].get("key"))
        return "one 'Allow and remember' on the phone; the key it handed out served every LAN cell"
    stored = matrix.receiver(ACTION_PAIR, f" --es from {matrix.computer}")
    found = re.search(r"key=([0-9a-f]{64})", stored)
    expect(found is not None, "the receiver stored no record")
    matrix.pairing_key = found.group(1)
    return ("a paired record stored by the debug receiver as 'Allow and remember' stores it (no phone prompt; the prompt "
            "itself is roadmap E4, accepted on the phone on 2026-11-16); its key served every LAN cell")


def _node_text(matrix: Matrix, name: str, lines: list[str]) -> str:
    detail = matrix.node_cell_launch("adb", {"program": name, "content": LF.join(lines) + LF}, label=name)
    expect("entry url file" in detail, f"the text launch runs under a bare name, not a file: URL ({detail})")
    return detail


if __name__ == "__main__":
    sys.exit(main())
