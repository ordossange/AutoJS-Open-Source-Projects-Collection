# -*- coding: utf-8 -*-
"""Real-host mode of `check_p33_requests.py` (roadmap P3.3 device acceptance, `--host real`).

The scripted mode needs no AutoJs6; this mode runs the same D10 capabilities against a real AutoJs6 (Rhino) on one
device. It expects AutoJs6 with the debugging service (host build 6641 or later, contract version 1) and installs the
plugin debug APK unless `--no-install`. It pushes small scripts to `/sdcard/Download/probe-p33-real`, brings AutoJs6
to the foreground, opens the debugging service through a script run by `RunIntentActivity` (the same call as the
drawer switch, `DebugAdapterOwner.connect`), forwards the DAP port and checks one example of each capability over a
real DAP session: line breakpoints, the `debugger` statement, steps, pause, call stack, variable tree, watch and hover,
debug console, completions, setting a variable, console output, conditional breakpoints, hit counts and log points on
a text launch, exception breakpoints (all / uncaught), the main-thread pause, restart, attach / detach, broker error
ids, and the loaded scripts list with source paths (roadmap P3.4). With the TypeScript Engine plugin installed it also
checks a `.ts` breakpoint round trip through `localRoot` / `remoteRoot` (AutoJs6 maps the lines, the plugin the paths).

Node.js targets are not here (roadmap P3.7 has its own check). It never taps the screen and prints one `PASS` / `FAIL`
/ `SKIP` line per check with key numbers only (no evaluated expression, no script source). At the end it closes the
debugging service the same way, stops scripts it left running, removes the forward and the pushed files.

zh-CN: `check_p33_requests.py` 的真宿主模式 (路线图 P3.3 真机验收, `--host real`). 可编程假宿主模式不需要 AutoJs6; 本模式在一台设备上对真实
AutoJs6 (Rhino) 检查同样的 D10 能力. 需要已装带调试服务的 AutoJs6 (宿主构建 6641 及以上, 契约版本 1), 除非 `--no-install` 会安装插件 debug
包. 它把几个小脚本推到 `/sdcard/Download/probe-p33-real`, 把 AutoJs6 切到前台, 经 `RunIntentActivity` 运行的脚本打开调试服务 (与抽屉开关
相同的调用 `DebugAdapterOwner.connect`), 转发 DAP 端口, 在真实 DAP 会话上逐项检查每种能力的一个例子; 装有 TypeScript Engine 插件时
还检查经 `localRoot` / `remoteRoot` 的 `.ts` 断点往返 (行号由 AutoJs6 换算, 路径由插件换算). 不含 Node.js 目标 (路线图 P3.7 另有检查).
不点按屏幕, 每项输出一行 `PASS` / `FAIL` / `SKIP` 与关键数值 (不含被求值的表达式与脚本源码). 结束时以同样方式关闭调试服务, 停止留下的
脚本, 移除转发与推送的文件.
"""

from __future__ import annotations

import tempfile
import time
from pathlib import Path
from typing import Any, Callable

from check_p32_transport import PLUGIN_PACKAGE, Device, default_apk
from check_p33_requests import MAPPED_FLAGS, Session, expect

HOST_PACKAGE = "org.autojs.autojs6"
RUN_ACTIVITY = "org.autojs.autojs.external.open.RunIntentActivity"
TYPESCRIPT_PACKAGE = "io.github.supermonster003.autojs6.plugin.typescript"
DAP_PORT = 8347
DIR = "/sdcard/Download/probe-p33-real"
LF = chr(10)
BACKSLASH = chr(92)
QUOTED_PROBE = '"probe"'
OWNER = "org.autojs.autojs.app.tool.DebugAdapterOwner.Companion.get(context)"
ENABLE_STORE = "org.autojs.autojs.core.plugin.center.PluginEnableStore.INSTANCE"
ENABLE_PREFS = 'context.getSharedPreferences("plugin_center_enable_state", 0)'
ENABLE_KEY = f'"key_$_enabled_plugin_$_{PLUGIN_PACKAGE}"'
# Paths of the primary storage that name the same file; AutoJs6 reports `/storage/emulated/0/...`.
# zh-CN: 指向同一文件的主存储路径写法; AutoJs6 报告 `/storage/emulated/0/...`.
PRIMARY_STORAGE = "/storage/emulated/0/"
STORAGE_ALIASES = ("/sdcard/", "/mnt/sdcard/", "/storage/self/primary/")

# Scripts and the lines the checks use. zh-CN: 脚本及检查用到的行号.
SCRIPTS: dict[str, list[str]] = {
    "demo.js": [
        'console.log("start");',                       # 1
        "function work(n) {",                          # 2
        "  var items = [];",                           # 3
        "  for (var i = 0; i < 250; i++) items.push(i);",  # 4
        '  var obj = { name: "probe" };',              # 5
        '  Object.defineProperty(obj, "lazy", { get: function () { return 42; }, enumerable: true });',  # 6
        "  var count = n;",                            # 7
        "  count = helper(count);",                    # 8: the stop
        "  return count;",                             # 9: after step out
        "}",                                           # 10
        "function helper(x) {",                        # 11
        "  return x * 2;",                             # 12: step in
        "}",                                           # 13
        "function unused() {",                         # 14
        "  return 0;",                                 # 15: verified, never hit
        "}",                                           # 16
        "var total = work(1);",                        # 17
        'console.log("done " + total);',               # 18
    ],
    "loop.js": ["var ticks = 0;", "while (true) {", "  ticks++;", "  sleep(50);", "}"],
    "bg-loop.js": ["var beats = 0;", "while (true) {", "  beats++;", "  sleep(100);", "}"],
    "ui-loop.js": ['"ui";', "var ticks = 0;", "setInterval(function () {", "  ticks++;", "}, 50);"],
    "throws.js": ["function fail() {", "  var value = null;", "  return value.length;", "}", "fail();"],
    "dbg.js": ["var marker = 1;", "debugger;", "marker = 2;", 'console.log("marker " + marker);'],
    "ts-demo.ts": [
        "interface Point { x: number; y: number; }",   # 1
        "function norm(p: Point): number {",           # 2
        "  const s: number = p.x * p.x + p.y * p.y;",  # 3
        "  return s;",                                 # 4: the stop
        "}",                                           # 5
        "const value: number = norm({ x: 3, y: 4 });",  # 6
        'console.log("ts " + value);',                 # 7
    ],
}
TEXT_SOURCE = LF.join([
    "var count = 1;",                 # 1
    "function work(n) {",             # 2
    "  return n * 2;",                # 3
    "}",                              # 4
    "var a = work(count);",           # 5: log point
    "count = count + 1;",             # 6: failing condition
    "var b = work(count);",           # 7: true condition
    'console.log("end " + count);',   # 8
    "",
])


def remote(name: str) -> str:
    return f"{DIR}/{name}"


def device_path(path: str | None) -> str | None:
    """[path] with a primary storage alias written as `/storage/emulated/0/`. zh-CN: 把主存储别名写成 `/storage/emulated/0/`."""
    for alias in STORAGE_ALIASES:
        if path and path.startswith(alias):
            return PRIMARY_STORAGE + path[len(alias):]
    return path


def latest_breakpoints(session: Session) -> dict[Any, dict[str, Any]]:
    """The last `breakpoint` event body of each breakpoint id seen so far. zh-CN: 至今每个断点 id 最后一次 `breakpoint` 事件的内容."""
    found: dict[Any, dict[str, Any]] = {}
    for event in session.client.events:
        if event.get("event") == "breakpoint":
            breakpoint = (event.get("body") or {}).get("breakpoint") or {}
            if "id" in breakpoint:
                found[breakpoint["id"]] = breakpoint
    return found


def control_scripts(directory: str) -> dict[str, list[str]]:
    """The scripts that turn the debugging service on and off and stop leftover scripts, writing to [directory].
    zh-CN: 打开 / 关闭调试服务并停止残留脚本的脚本, 结果写到 [directory]."""
    return {
        # Writes the switch state (and error code, if any) for the checker, not the token or the address.
        # zh-CN: 把开关状态 (及错误码) 写给检查脚本, 不写令牌与地址.
        "open-listener.js": [
            f"var owner = {OWNER};",
            "owner.connect(false);",
            "var deadline = Date.now() + 30000, value = owner.getState().getValue();",
            'while (Date.now() < deadline && /^(CHECKING|STARTING)$/.test(String(value.getState()))) {',
            "  sleep(200);",
            "  value = owner.getState().getValue();",
            "}",
            f'files.write("{directory}/open.result", String(value.getState()) + " " + value.getLastErrorCode());',
        ],
        "close-listener.js": [f"{OWNER}.disconnect();"],
        # A new install is switched off in Plugin Center; the run switches it on and records the saved choice before it
        # ("none" when there was none), which `plugin-restore.js` puts back.
        # zh-CN: 新装的插件在插件中心是关闭的; 运行期间打开它并记下此前保存的选择 (没有时为 "none"), 由 `plugin-restore.js` 恢复.
        "plugin-enable.js": [
            f"var store = {ENABLE_STORE}, prefs = {ENABLE_PREFS}, key = {ENABLE_KEY};",
            'var previous = prefs.contains(key) ? String(prefs.getBoolean(key, false)) : "none";',
            f'store.setEnabled(context, "{PLUGIN_PACKAGE}", true);',
            f'files.write("{directory}/plugin.result", previous + " " + store.isEnabled(context, "{PLUGIN_PACKAGE}", false));',
        ],
        "stop-others.js": [
            "var me = engines.myEngine();",
            "engines.all().forEach(function (e) { if (e !== me) e.forceStop(); });",
        ],
    }


class RealHost:
    """AutoJs6 on one device, driven by scripts that `RunIntentActivity` runs from [directory]; `check_p37_node_relay.py`
    uses it too. zh-CN: 一台设备上的 AutoJs6, 由 `RunIntentActivity` 运行 [directory] 中的脚本来驱动; `check_p37_node_relay.py` 也用它."""

    def __init__(self, device: Device, directory: str) -> None:
        self.device = device
        self.directory = directory
        # The Plugin Center choice saved before the run ("true", "false" or "none"); empty until enabled.
        # zh-CN: 运行之前插件中心保存的选择 ("true", "false" 或 "none"); 打开之前为空.
        self.plugin_previous = ""

    def remote(self, name: str) -> str:
        return f"{self.directory}/{name}"

    def version(self) -> int | None:
        dump = self.device.adb("shell", f"dumpsys package {HOST_PACKAGE}", check=False)
        found = next((part.split("=", 1)[1] for line in dump.splitlines() for part in line.split()
                      if part.startswith("versionCode=")), None)
        return int(found) if found and found.isdigit() else None

    def push(self, scripts: dict[str, list[str]], controls: bool = True) -> None:
        """Pushes [scripts] and, with [controls], the control scripts. zh-CN: 推送 [scripts], [controls] 为真时连同控制脚本."""
        self.device.adb("shell", f"mkdir -p {self.directory}")
        with tempfile.TemporaryDirectory() as folder:
            for name, lines in {**(control_scripts(self.directory) if controls else {}), **scripts}.items():
                path = Path(folder) / name
                path.write_bytes((LF.join(lines) + LF).encode("utf-8"))
                self.device.adb("push", str(path), self.remote(name), timeout=60)

    def run(self, name: str) -> None:
        self.device.adb("shell", f"am start -n {HOST_PACKAGE}/{RUN_ACTIVITY} -e path {self.remote(name)}", timeout=60)

    def read_result(self, name: str, attempts: int = 40) -> str:
        """Waits up to [attempts] s for the result file [name] and returns it (empty when nothing was written).
        zh-CN: 最多等 [attempts] 秒读取结果文件 [name] (没有写出时为空)."""
        for _ in range(attempts):
            time.sleep(1.0)
            text = self.device.adb("shell", f"cat {self.remote(name)}", check=False).strip()
            if text and "No such file" not in text:
                return text
        return ""

    def enable_plugin(self) -> str:
        """Switches 3-Probe Debugger on in Plugin Center for the run; returns "<choice before> <enabled now>".
        zh-CN: 运行期间在插件中心打开 3-Probe Debugger; 返回 "<此前的选择> <现在是否打开>"."""
        self.run("plugin-enable.js")
        result = self.read_result("plugin.result", 20)
        parts = result.split()
        if len(parts) == 2 and parts[0] in ("true", "false", "none"):
            self.plugin_previous = parts[0]
        return result

    def restore_plugin(self) -> bool:
        """Puts the Plugin Center choice saved before the run back ("none" removes the run's choice).
        zh-CN: 恢复运行之前插件中心保存的选择 ("none" 时删除本次运行写入的选择)."""
        previous = self.plugin_previous
        if not previous:
            return True
        restore = "prefs.edit().remove(key).commit();" if previous == "none" else f'store.setEnabled(context, "{PLUGIN_PACKAGE}", {previous});'
        self.push({"plugin-restore.js": [
            f"var store = {ENABLE_STORE}, prefs = {ENABLE_PREFS}, key = {ENABLE_KEY};",
            restore,
            f'files.write("{self.directory}/plugin-restored.result", "restored " + prefs.contains(key));',
        ]}, controls=False)
        self.run("plugin-restore.js")
        restored = self.read_result("plugin-restored.result", 20)
        if restored:
            self.plugin_previous = ""
        return restored == f"restored {'false' if previous == 'none' else 'true'}"

    def open_listener(self) -> str:
        """Switches the plugin on in Plugin Center ([plugin_previous]), turns the debugging service on and returns the
        switch state it reached (empty when nothing was written).
        zh-CN: 在插件中心打开插件 ([plugin_previous]), 打开调试服务, 返回开关到达的状态 (没有写出结果时为空)."""
        # AutoJs6 in the foreground first: a background start is frozen or rate limited on some systems.
        # zh-CN: 先把 AutoJs6 切到前台: 部分系统会冻结或限速后台启动.
        # A run request sent right after a cold start can be dropped, so wait before sending it.
        # zh-CN: 冷启动后立即发出的运行请求可能丢失, 先等一会儿再发.
        self.device.adb("shell", f"monkey -p {HOST_PACKAGE} -c android.intent.category.LAUNCHER 1", check=False, timeout=60)
        time.sleep(8.0)
        self.enable_plugin()
        self.run("open-listener.js")
        return self.read_result("open.result")

    def forward(self, port: int) -> int:
        return int(self.device.adb("forward", "tcp:0", f"tcp:{port}").strip())

    def unforward(self, local_port: int) -> None:
        self.device.adb("forward", "--remove", f"tcp:{local_port}", check=False)

    @staticmethod
    def probe(local_port: int, timeout: float) -> tuple[bool, str]:
        """Whether a DAP session can be initialized through [local_port] within [timeout] s.
        zh-CN: [timeout] 秒内能否经 [local_port] 初始化一个 DAP 会话."""
        deadline, last = time.monotonic() + timeout, ""
        while time.monotonic() < deadline:
            try:
                Session(local_port).close()
                return True, f"port={DAP_PORT} forwarded to {local_port}"
            except Exception as error:  # noqa: BLE001 - retried until the deadline.
                last = type(error).__name__
                time.sleep(1.0)
        return False, f"no DAP answer within {timeout:.0f} s ({last})"

    def close_listener(self) -> bool:
        """Stops the scripts left running, turns the debugging service off and tells whether the DAP port went quiet.
        zh-CN: 停止留下的脚本, 关闭调试服务, 返回 DAP 端口是否已不再应答."""
        self.run("stop-others.js")
        time.sleep(2.0)
        self.run("close-listener.js")
        time.sleep(3.0)
        probe_port = self.forward(DAP_PORT)
        try:
            Session(probe_port).close()
            closed = False
        except Exception:  # noqa: BLE001 - nothing answering is the expected state.
            closed = True
        self.unforward(probe_port)
        return closed and self.restore_plugin()

    def remove_files(self) -> None:
        self.device.adb("shell", f"rm -rf {self.directory}", check=False)


def run_real(device: Device, root: Path, apk: Path | None, install: bool) -> int:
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
    if install:
        plugin_apk = apk or default_apk(root)
        device.adb("install", "-r", "-d", str(plugin_apk), timeout=600)
        report("PASS", "install", plugin_apk.name)
    typescript = TYPESCRIPT_PACKAGE in device.adb("shell", f"pm list packages {TYPESCRIPT_PACKAGE}", check=False)

    host.push(SCRIPTS)
    run_script = host.run
    state = host.open_listener()
    report("PASS" if host.plugin_previous else "FAIL", "plugin-enable", f"choice before={host.plugin_previous or 'unknown'}")
    report("PASS" if state.startswith("RUNNING") else "FAIL", "switch", state or "open-listener.js wrote no result")
    local_port = host.forward(DAP_PORT)
    opened, detail = host.probe(local_port, 40.0)
    report("PASS" if opened else "FAIL", "open-listener", detail)
    if not opened:
        host.unforward(local_port)
        host.restore_plugin()
        host.remove_files()
        print("RESULT FAIL", flush=True)
        return 1

    sessions: list[Session] = []
    state: dict[str, Any] = {}

    def new_session(timeout: float = 15.0) -> Session:
        session = Session(local_port)
        session.client.socket.settimeout(timeout)
        sessions.append(session)
        return session

    def close(session: Session) -> None:
        session.close()
        if session in sessions:
            sessions.remove(session)

    def check(label: str, body: Callable[[], object]) -> None:
        before = list(sessions)
        try:
            value, status = body(), "PASS"
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            value, status = f"{type(error).__name__}: {str(error)[:200]}", "FAIL"
        for session in [session for session in sessions if session not in before and session is not state.get("demo")]:
            close(session)
        report(status, label, value)

    def initialize() -> object:
        capabilities = new_session().capabilities
        flags = {key for key, value in capabilities.items() if value is True}
        filters = [entry.get("filter") for entry in capabilities.get("exceptionBreakpointFilters") or []]
        expect(not MAPPED_FLAGS - flags, f"missing {sorted(MAPPED_FLAGS - flags)}")
        expect(filters == ["all", "uncaught"], f"filters {filters}")
        return f"flags={len(flags)} filters={','.join(filters)}"

    # One launched demo.js session for the inspection checks. zh-CN: 一个启动 demo.js 的会话, 供各项检查共用.

    def line_breakpoints() -> object:
        session = new_session()
        state["demo"] = session

        def configure(it: Session) -> tuple[list[dict[str, Any]], dict[str, Any], list[dict[str, Any]]]:
            placed = it.ok("setBreakpoints", {"source": {"path": remote("demo.js"), "name": "demo.js"},
                                              "breakpoints": [{"line": 8}, {"line": 15}, {"line": 40}]}).get("breakpoints") or []
            other = it.ok("setBreakpoints", {"source": {"path": remote("other.js")}, "breakpoints": [{"line": 2}]})
            return placed, (other.get("breakpoints") or [{}])[0]

        placed, pending = session.start("launch", {"program": remote("demo.js")}, configure=configure)
        state["placed"] = placed
        answered = [entry.get("reason") or entry.get("verified") for entry in placed]
        stop = session.stopped("breakpoint", timeout=30.0)
        state["thread"] = stop["threadId"]
        line = session.frames(state["thread"])[0].get("line")
        # AutoJs6 knows the breakable lines of a script once it is loaded. zh-CN: AutoJs6 在脚本加载之后才知道可断行.
        locations = session.ok("breakpointLocations", {"source": {"path": remote("demo.js")}, "line": 1, "endLine": 9}).get("breakpoints") or []
        # AutoJs6 answers the breakpoints of a script it has not loaded yet as pending and corrects each through a
        # `breakpoint` event once the launch loads it. zh-CN: AutoJs6 把尚未加载的脚本上的断点答为待定, 启动加载后逐个经 `breakpoint` 事件校正.
        changed = latest_breakpoints(session)
        final = [changed.get(entry.get("id"), entry) for entry in placed]
        verified = [entry.get("verified") for entry in final]
        expect(verified == [True, True, False], f"verified {verified} answered={answered} events={len(changed)}")
        expect([entry.get("line") for entry in final[:2]] == [8, 15], f"lines {[entry.get('line') for entry in final[:2]]}")
        expect(pending.get("verified") is False, f"other.js verified={pending.get('verified')} reason={pending.get('reason')}")
        expect(len(locations) > 0, "no breakpoint locations")
        expect(stop.get("hitBreakpointIds") == [placed[0].get("id")], f"hitBreakpointIds {stop.get('hitBreakpointIds')}")
        expect(line == 8, f"stopped on line {line}")
        return (f"answered={answered} corrected by {len(changed)} breakpoint events: verified=2/3 (line 40 "
                f"{final[2].get('reason') or final[2].get('message') or 'unverified'}) other.js reason={pending.get('reason')} "
                f"locations={[entry.get('line') for entry in locations]} stop=breakpoint line={line} "
                f"allThreadsStopped={stop.get('allThreadsStopped')}")

    def call_stack() -> object:
        session = state["demo"]
        trace = session.ok("stackTrace", {"threadId": state["thread"]})
        frames = trace.get("stackFrames") or []
        names = [frame.get("name") for frame in frames]
        expect(len(frames) >= 2 and names[0] == "work", f"frame names {names}")
        top = frames[0].get("source") or {}
        # Without localRoot / remoteRoot the plugin passes AutoJs6's device path on unchanged.
        # zh-CN: 没有 localRoot / remoteRoot 时插件原样转交 AutoJs6 的设备路径.
        expect(device_path(top.get("path")) == device_path(remote("demo.js")), f"top frame source {top.get('path')}")
        expect(frames[1].get("line") == 17, f"caller line {frames[1].get('line')}")
        state["frame"] = frames[0]["id"]
        return f"frames={len(frames)} names={names} totalFrames={trace.get('totalFrames')} top-path={top.get('path')} caller-line=17"

    def variable_tree() -> object:
        session = state["demo"]
        scopes = session.ok("scopes", {"frameId": state["frame"]}).get("scopes") or []
        names = [scope.get("name") for scope in scopes]
        expect(names[0] == "Local" and names[-1] == "Global", f"scopes {names}")
        expect(scopes[0].get("expensive") is False and scopes[-1].get("expensive") is True, "expensive flags")
        state["locals"] = scopes[0]["variablesReference"]
        local = {entry["name"]: entry for entry in session.ok("variables", {"variablesReference": state["locals"]}).get("variables") or []}
        expect({"n", "items", "obj", "count", "i"} <= set(local), f"locals {sorted(local)}")
        expect(local["count"].get("type") == "number" and local["count"].get("value") == "1", "count")
        items = local["items"]
        expect(items.get("indexedVariables") == 250, f"indexedVariables {items.get('indexedVariables')}")
        page = session.ok("variables", {"variablesReference": items["variablesReference"], "filter": "indexed",
                                        "start": 100, "count": 100}).get("variables") or []
        expect(len(page) == 100 and page[0].get("value") == "100", f"indexed page {len(page)}")
        state["obj"] = local["obj"]["variablesReference"]
        members = {entry["name"]: entry for entry in session.ok("variables", {"variablesReference": state["obj"]}).get("variables") or []}
        expect(members.get("lazy", {}).get("value") == "[Getter]", f"lazy={members.get('lazy', {}).get('value')}")
        expect(members.get("name", {}).get("value") == QUOTED_PROBE, "name")
        everything = session.ok("variables", {"variablesReference": scopes[-1]["variablesReference"]}).get("variables") or []
        expect(len(everything) > 20, f"globals {len(everything)}")
        capped = everything[-1].get("name") == "..."
        return (f"scopes={names} locals={len(local)} indexed=250 page={len(page)} first={page[0].get('name')} "
                f"getter=[Getter] globals={len(everything) - (1 if capped else 0)}{'+notice' if capped else ''}")

    def watch_and_hover() -> object:
        # In the stopped frame, as clients send them: without frameId DAP evaluates in the global scope.
        # zh-CN: 与客户端一样在停住的帧里求值: DAP 中不带 frameId 时在全局作用域求值.
        session, frame = state["demo"], state["frame"]
        expect(session.evaluate("count + 1", "watch", frame) == "2", "watch value")
        code, error_id, show = session.refused("evaluate", {"expression": "count + 1", "context": "hover", "frameId": frame})
        expect(code == "evaluation_side_effect" and error_id == 2013 and show is False, f"hover refusal {code} {error_id} {show}")
        _, getter_id, _ = session.refused("evaluate", {"expression": "obj.lazy", "context": "hover", "frameId": frame})
        expect(getter_id == 2013, f"getter on hover {getter_id}")
        expect(session.evaluate("obj.name", "hover", frame) == QUOTED_PROBE, "hover value")
        return "watch=ok hover=ok hover-refused=2013 (operator, getter) showUser=false"

    def debug_console() -> object:
        session = state["demo"]
        source = {"path": remote("demo.js"), "name": "demo.js"}
        session.ok("setBreakpoints", {"source": source, "breakpoints": [{"line": 8}, {"line": 12}, {"line": 15}]})
        stops = session.client.event_names().count("stopped")
        expect(session.evaluate("helper(4)") == "8", "call result")
        _, failed, _ = session.refused("evaluate", {"expression": "nope", "context": "repl"})
        started = time.monotonic()
        _, timed_out, _ = session.refused("evaluate", {"expression": "while (true) {}", "context": "repl"})
        took = time.monotonic() - started
        extra = session.client.event_names().count("stopped") - stops
        session.ok("setBreakpoints", {"source": source, "breakpoints": [{"line": 8}, {"line": 15}]})
        expect(extra == 0, f"{extra} stops during evaluation")
        expect(failed == 2011 and timed_out == 2012, f"error ids {failed} {timed_out}")
        return f"call=ok (breakpoint in the callee not hit) stops-during-evaluation=0 error-ids={failed},{timed_out} timeout-after={took:.1f} s"

    def completions() -> object:
        session = state["demo"]
        frame = state["frame"]
        members = [entry.get("label") for entry in session.ok("completions", {"text": "obj.", "column": 5, "frameId": frame}).get("targets") or []]
        names = [entry.get("label") for entry in session.ok("completions", {"text": "co", "column": 3, "frameId": frame}).get("targets") or []]
        expect({"lazy", "name"} <= set(members), f"member completions {members[:8]}")
        expect({"count", "console"} <= set(names), f"name completions {names[:8]}")
        return f"members={len(members)} (lazy, name) names={len(names)} (count, console)"

    def steps() -> object:
        session, thread = state["demo"], state["thread"]
        session.ok("stepIn", {"threadId": thread})
        session.stopped("step")
        inside = session.frames(thread)
        expect(inside[0].get("name") == "helper" and inside[0].get("line") == 12, f"step in {inside[0].get('name')}:{inside[0].get('line')}")
        expect(session.evaluate("x", frame_id=inside[0]["id"]) == "1", "frame-local value")
        session.ok("stepOut", {"threadId": thread})
        session.stopped("step")
        line = session.frames(thread)[0].get("line")
        expect(line == 9, f"step out to line {line}")
        return f"step-in helper line=12 depth={len(inside)} frame-evaluate=ok step-out line={line}"

    def set_variable() -> object:
        session = state["demo"]
        scopes = session.ok("scopes", {"frameId": session.frames(state["thread"])[0]["id"]}).get("scopes") or []
        locals_ref = scopes[0]["variablesReference"]
        changed = session.ok("setVariable", {"variablesReference": locals_ref, "name": "count", "value": "5"})
        expect(changed.get("value") == "5" and changed.get("type") == "number", f"setVariable answer {changed.get('value')}")
        local = {entry["name"]: entry for entry in session.ok("variables", {"variablesReference": locals_ref}).get("variables") or []}
        obj_ref = local["obj"]["variablesReference"]
        code, error_id, show = session.refused("setVariable", {"variablesReference": obj_ref, "name": "lazy", "value": "1"})
        return f"count=5 getter-refused={code} ({error_id}) showUser={show}"

    def continue_to_exit() -> object:
        session = state.pop("demo")
        session.ok("continue", {"threadId": state["thread"]})
        code = session.exit_code()
        state["demo-output"] = [event.get("body") or {} for event in session.client.events if event.get("event") == "output"]
        exited = any(event.get("event") == "thread" and (event.get("body") or {}).get("reason") == "exited" for event in session.client.events)
        # Q232 A (T307): the steps and the continue of this session were the client's own, so no `continued` came.
        # zh-CN: Q232 A (T307): 本会话的单步与继续都是客户端自己的请求, 所以没有 `continued`.
        continued = session.client.event_names().count("continued")
        close(session)
        expect(code == 0 and continued == 0, f"exit={code} continued={continued}")
        return f"continued to the end: exited exit={code} terminated thread-exited-event={exited} continued=0"

    def console_output() -> object:
        # AutoJs6 sends the console lines of a debugged script since host 7185bf4747 (gap A of 2026-11-14).
        # zh-CN: 宿主 7185bf4747 起 AutoJs6 发送被调试脚本的控制台输出 (2026-11-14 的缺口 A).
        bodies = [body for body in state.get("demo-output", []) if body.get("category") in ("console", "stdout")]
        texts = [str(body.get("output", "")) for body in bodies]
        expect("start" + LF in texts and "done 5" + LF in texts, f"console lines {len(texts)} of {len(state.get('demo-output', []))} outputs")
        start = next(body for body in bodies if body.get("output") == "start" + LF)
        start_path = device_path(str((start.get("source") or {}).get("path", "")))
        expect(start.get("line") == 1 and start_path == device_path(remote("demo.js")), f"start line={start.get('line')} source mapped={start_path == device_path(remote('demo.js'))}")
        return f"lines={len(texts)} category={bodies[0].get('category')} start at line 1 of demo.js, done=5 (set value)"

    # Separate sessions. zh-CN: 各自独立的会话.

    def debugger_statement() -> object:
        session = new_session()
        session.start("launch", {"program": remote("dbg.js")})
        stop = session.stopped("pause", timeout=30.0)
        line = session.frames(stop["threadId"])[0].get("line")
        session.ok("continue", {"threadId": stop["threadId"]})
        code = session.exit_code()
        expect(line == 2 and "debugger" in str(stop.get("description", "")), f"line={line} description={stop.get('description')}")
        return f"stop=pause ({stop.get('description')}) line={line} exit={code}"

    def log_points_and_conditions() -> object:
        session = new_session()
        source = {"name": "cond.js"}
        placed = session.start("launch", {"content": TEXT_SOURCE, "program": "cond.js"}, configure=lambda it: it.ok("setBreakpoints", {
            "source": source,
            "breakpoints": [{"line": 5, "logMessage": "count is {count}"}, {"line": 6, "condition": "nope"},
                            {"line": 7, "condition": "count - 1"}],
        }).get("breakpoints") or [])
        logged = session.output(lambda body: str(body.get("output", "")).startswith("count is"))
        failed = session.stopped("breakpoint", timeout=30.0)
        thread = failed["threadId"]
        first_line = session.frames(thread)[0].get("line")
        frame_source = session.frames(thread)[0].get("source") or {}
        expect("path" not in frame_source and frame_source.get("sourceReference", 0) > 0, "the text source has no reference")
        content = session.ok("source", {"source": frame_source, "sourceReference": frame_source["sourceReference"]}).get("content")
        session.ok("continue", {"threadId": thread})
        session.stopped("breakpoint")
        line = session.frames(thread)[0].get("line")
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        expect(logged.get("output") == "count is 1" + LF, "log point text")
        expect(first_line == 6 and str(failed.get("text", "")).startswith("ReferenceError"), f"condition error line={first_line}")
        expect(content == TEXT_SOURCE, "text source content")
        expect(line == 7 and code == 0, f"line={line} exit={code}")
        return (f"verified={[entry.get('verified') for entry in placed]} log-point=1 line condition-error=stop line 6 "
                f"text-source={len(content or '')} chars by reference condition-true line={line} exit={code}")

    def text_source_name(loaded: list[dict[str, Any]], name: str) -> None:
        """AutoJs6 names a text launch after its name since host aceec9b134 (gap B of 2026-11-14, not [name].js).
        zh-CN: 宿主 aceec9b134 起 AutoJs6 以启动名命名文本启动 (2026-11-14 的缺口 B, 不再是 [name].js)."""
        names = [str((body.get("source") or {}).get("name")) for body in loaded]
        expect(name in names and name + ".js" not in names, f"loadedSource names={names}")

    def text_launch_name() -> object:
        session = new_session()
        session.start("launch", {"content": TEXT_SOURCE, "program": "cond.js", "stopOnEntry": True})
        stop = session.stopped("entry", timeout=30.0)
        loaded = [event.get("body") or {} for event in session.client.events if event.get("event") == "loadedSource"]
        frame_name = (session.frames(stop["threadId"])[0].get("source") or {}).get("name")
        session.ok("terminate")
        session.exit_code()
        text_source_name(loaded, "cond.js")
        expect(frame_name == "cond.js", f"frame source name {frame_name}")
        return "text launch cond.js named cond.js (frame and loadedSource)"

    def hit_count_pause_next() -> object:
        session = new_session()
        source = {"path": remote("loop.js")}
        session.start("launch", {"program": remote("loop.js")}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": source, "breakpoints": [{"line": 3, "hitCondition": "== 3"}]}))
        thread = session.stopped("breakpoint", timeout=30.0)["threadId"]
        ticks = session.evaluate("ticks", "watch")
        session.ok("setBreakpoints", {"source": source, "breakpoints": []})
        session.ok("continue", {"threadId": thread})
        time.sleep(0.5)
        session.ok("pause", {"threadId": thread})
        paused = session.stopped("pause")
        before = session.frames(thread)[0].get("line")
        session.ok("next", {"threadId": thread})
        session.stopped("step")
        after = session.frames(thread)[0].get("line")
        session.ok("terminate")
        code = session.exit_code()
        expect(ticks == "2", f"ticks={ticks}")
        return f"hit-count=3 stop ticks={ticks} pause line={before} next line={after} allThreadsStopped={paused.get('allThreadsStopped')} terminate exit={code}"

    def main_thread_pause() -> object:
        session = new_session()
        session.start("launch", {"program": remote("ui-loop.js"), "uiThreadPauseTimeoutMs": 1000})
        thread = session.client.await_event("thread", timeout=30.0).get("threadId")
        time.sleep(1.0)
        threads = session.ok("threads").get("threads") or []
        name = next((entry.get("name") for entry in threads if entry.get("id") == thread), None)
        session.ok("pause", {"threadId": thread})
        started = time.monotonic()
        session.stopped("pause")
        session.outputs("important", 1)
        continued = session.client.await_event("continued", timeout=6.0)
        resumed_ms = (time.monotonic() - started) * 1000
        notices = session.outputs("important", 2)
        session.ok("terminate")
        code = session.exit_code()
        expect(str(name).endswith("(ui)") and continued.get("allThreadsContinued") is True,
               f"name={name} continued={continued}")
        return f"thread={name} notices={len(notices)} resumed-after={resumed_ms:.0f} ms (limit 1000 ms) exit={code}"

    def exceptions(filter_name: str, break_mode: str) -> object:
        session = new_session()
        session.start("launch", {"program": remote("throws.js")}, filters=[filter_name])
        thread = session.stopped("exception", timeout=30.0)["threadId"]
        line = session.frames(thread)[0].get("line")
        info = session.ok("exceptionInfo", {"threadId": thread})
        details = info.get("details") or {}
        session.ok("continue", {"threadId": thread})
        session.output(lambda body: body.get("category") == "stderr")
        code = session.exit_code()
        expect(line == 3, f"stopped on line {line}, not at the throw")
        expect(info.get("exceptionId") == "TypeError" and info.get("breakMode") == break_mode,
               f"exceptionInfo {info.get('exceptionId')} {info.get('breakMode')}")
        return (f"stop line={line} (throw point) exceptionId={info.get('exceptionId')} breakMode={info.get('breakMode')} "
                f"javaClassName={details.get('javaClassName')} stderr=1 exit={code}")

    def restart() -> object:
        session = new_session()
        session.start("launch", {"program": remote("demo.js"), "stopOnEntry": True})
        first = session.stopped("entry", timeout=30.0).get("threadId")
        session.ok("restart")
        second = session.stopped("entry", timeout=30.0).get("threadId")
        line = session.frames(second)[0].get("line")
        session.ok("terminate")
        code = session.exit_code()
        names = session.client.event_names()
        expect(names.count("initialized") == 1 and names.count("terminated") == 1 and line == 1,
               f"initialized={names.count('initialized')} terminated={names.count('terminated')} line={line}")
        return f"entry thread {first}->{second} line={line} initialized=1 terminated=1 exit={code}"

    def attach_and_detach() -> object:
        run_script("bg-loop.js")
        time.sleep(2.0)
        first = new_session()
        first.start("attach", {"targetName": "bg-loop.js"})
        threads = first.ok("threads").get("threads") or []
        thread = threads[0]["id"]
        first.ok("pause", {"threadId": thread})
        first.stopped("pause")
        beats = first.evaluate("beats > 0", "watch")
        second = new_session()
        code, error_id, show = second.refused("attach", {"targetName": "bg-loop.js"})
        expect(code == "already_controlled" and error_id == 2001 and show is True, f"second attach {code} {error_id} {show}")
        close(first)
        time.sleep(1.0)
        second.ok("attach", {"targetName": "bg-loop.js"})
        second.client.await_event("initialized")
        second.ok("configurationDone")
        second.ok("terminate")
        exit_code = second.exit_code()
        expect(beats == "true", f"beats {beats}")
        return f"threads={len(threads)} pause=ok second-attach-refused=2001 detach-kept-running=true reattach=ok terminate exit={exit_code}"

    def broker_errors() -> object:
        session = new_session()
        code, error_id, show = session.refused("launch", {"program": remote("missing.js")})
        session.start("launch", {"program": remote("loop.js")})
        thread = session.client.await_event("thread", timeout=30.0).get("threadId")
        running, running_id, running_show = session.refused("stackTrace", {"threadId": thread})
        _, reference_id, _ = session.refused("variables", {"variablesReference": 99999})
        session.ok("terminate")
        exit_code = session.exit_code()
        expect(error_id == 2018 and show is True, f"missing script {code} {error_id} {show}")
        expect(running == "not_stopped" and running_id == 2004 and running_show is False, f"running {running} {running_id}")
        expect(reference_id == 2007, f"reference {reference_id}")
        return f"missing={code} ({error_id}) shown not_stopped=2004 hidden no_such_reference=2007 exit={exit_code}"

    def loaded_sources() -> object:
        session = new_session()
        local = "C:" + BACKSLASH + "work" + BACKSLASH + "cond.js"

        def configure(it: Session) -> list[dict[str, Any]]:
            return it.ok("setBreakpoints", {"source": {"path": "c:/work/cond.js", "name": "cond.js"},
                                            "breakpoints": [{"line": 7}]}).get("breakpoints") or []

        placed = session.start("launch", {"content": TEXT_SOURCE, "program": local}, configure=configure)
        session.client.await_event("loadedSource", timeout=30.0)
        thread = session.stopped("breakpoint", timeout=30.0)["threadId"]
        frames = session.frames(thread)
        frame_source = frames[0].get("source") or {}
        sources = session.ok("loadedSources").get("sources") or []
        mapped = [entry for entry in sources if entry.get("path") == local]
        loaded = [event.get("body") or {} for event in session.client.events if event.get("event") == "loadedSource"]
        builtin = [entry for entry in sources if entry.get("sourceReference") and entry.get("presentationHint") == "deemphasize"]
        builtin_chars = 0
        if builtin:
            builtin_chars = len(session.ok("source", {"source": builtin[0], "sourceReference": builtin[0]["sourceReference"]}).get("content") or "")
        # A text launch is loaded after `configurationDone`, so AutoJs6 answers its breakpoint as pending and verifies it
        # through a `breakpoint` event (as in `line_breakpoints`). zh-CN: 文本启动在 configurationDone 之后才加载,
        # AutoJs6 先把断点答为待定, 再经 `breakpoint` 事件确认 (与 `line_breakpoints` 相同).
        changed = latest_breakpoints(session)
        final = [changed.get(entry.get("id"), entry) for entry in placed]
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        expect([entry.get("verified") for entry in final] == [True],
               f"breakpoint on the client path {[entry.get('verified') for entry in final]} answered={[entry.get('reason') or entry.get('verified') for entry in placed]}")
        expect(frames[0].get("line") == 7 and frame_source.get("path") == local and "sourceReference" not in frame_source,
               "the frame source is not mapped back")
        expect(len(mapped) == 1, f"loadedSources mapped {len(mapped)} of {len(sources)}")
        expect(any((body.get("source") or {}).get("path") == local for body in loaded), f"loadedSource events {len(loaded)}")
        expect(code == 0, f"exit={code}")
        return (f"text launch as client path: breakpoint verified, frame mapped, loadedSource mapped, loadedSources={len(sources)} "
                f"(mapped 1, built-in {len(builtin)}, first built-in {builtin_chars} chars by reference) exit={code}")

    def typescript_round_trip() -> object:
        session = new_session(timeout=90.0)
        local_root = "C:" + BACKSLASH + "work" + BACKSLASH + "ts"
        local = local_root + BACKSLASH + "ts-demo.ts"

        def configure(it: Session) -> list[dict[str, Any]]:
            return it.ok("setBreakpoints", {"source": {"path": local, "name": "ts-demo.ts"},
                                            "breakpoints": [{"line": 4}]}).get("breakpoints") or []

        placed = session.start("launch", {"program": local, "localRoot": local_root, "remoteRoot": DIR}, configure=configure)
        stop = session.stopped("breakpoint", timeout=90.0)
        frame = session.frames(stop["threadId"])[0]
        frame_source = frame.get("source") or {}
        value = session.evaluate("s", frame_id=frame["id"])
        session.ok("continue", {"threadId": stop["threadId"]})
        code = session.exit_code()
        state["ts-output"] = [str((event.get("body") or {}).get("output", "")) for event in session.client.events
                              if event.get("event") == "output" and (event.get("body") or {}).get("category") in ("console", "stdout")]
        changed = latest_breakpoints(session)
        final = [changed.get(entry.get("id"), entry) for entry in placed]
        breakpoint_lines = [(entry.get("verified"), entry.get("line")) for entry in final]
        expect(frame.get("line") == 4 and frame_source.get("path") == local, f"frame {frame.get('line')} mapped={frame_source.get('path') == local}")
        expect(value == "25" and code == 0, f"value={value} exit={code}")
        return f"breakpoint={breakpoint_lines} stop line=4 (TypeScript line) frame path=client path value=25 exit={code}"

    def typescript_output() -> object:
        texts = state.get("ts-output")
        expect(texts is not None, "the TypeScript round trip did not finish")
        expect("ts 25" + LF in texts, f"console lines {len(texts)}")
        return "ts 25"

    try:
        check("initialize", initialize)
        check("line-breakpoints", line_breakpoints)
        check("call-stack", call_stack)
        check("variable-tree", variable_tree)
        check("watch-and-hover", watch_and_hover)
        check("debug-console", debug_console)
        check("completions", completions)
        check("steps", steps)
        check("set-variable", set_variable)
        check("continue-to-exit", continue_to_exit)
        check("console-output", console_output)
        check("debugger-statement", debugger_statement)
        check("log-points-and-conditions", log_points_and_conditions)
        check("text-launch-name", text_launch_name)
        check("hit-count-pause-next", hit_count_pause_next)
        check("main-thread-pause", main_thread_pause)
        check("exception-all", lambda: exceptions("all", "always"))
        check("exception-uncaught", lambda: exceptions("uncaught", "unhandled"))
        check("restart", restart)
        check("attach-and-detach", attach_and_detach)
        check("broker-errors", broker_errors)
        check("loaded-sources", loaded_sources)
        if typescript:
            check("typescript-round-trip", typescript_round_trip)
            check("typescript-output", typescript_output)
        else:
            report("SKIP", "typescript-round-trip", "the TypeScript Engine plugin is not installed")
    finally:
        for session in list(sessions):
            close(session)
        host.unforward(local_port)
        closed = host.close_listener()
        report("PASS" if closed else "FAIL", "close-listener",
               "no DAP answer after the switch was turned off, Plugin Center choice restored" if closed else "still answering or not restored")
        host.remove_files()

    print("RESULT FAIL" if failures else "RESULT PASS", flush=True)
    return 1 if failures else 0
