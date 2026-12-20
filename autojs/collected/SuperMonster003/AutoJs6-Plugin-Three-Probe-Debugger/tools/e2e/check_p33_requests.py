# -*- coding: utf-8 -*-
"""End-to-end check of the DAP request mapping of 3-Probe Debugger over `adb forward` (roadmap P3.3).

Like `check_p32_transport.py` it needs a debug build of the plugin and no AutoJs6: the debug-only `E2eControlReceiver`
opens the real listener in `:debug_adapter` with the scripted host broker (`--es broker scripted`), a stand-in for
AutoJs6 that runs a few known scripts (`demo.js`, `loop.js`, `ui-loop.js`, `throws.js`, and `background-loop.js`
that is already running). Each check is one D10 capability over a real DAP session (Rhino JS):

line breakpoints, call stack (built-in frames fetched by `sourceReference`), variable tree (paging, `[Getter]`),
watch and hover (hover refuses operators and getters), debug console (no breakpoint stops during evaluation,
error ids), completions, steps, setting a variable, console output and exit, log points and conditional
breakpoints on a pathless text source, hit counts with pause and `next`, the main-thread pause notice,
exception breakpoints (all / uncaught) with `exceptionInfo`, restart, attach / detach, attaching to a Node.js target
refused (launching one goes through the relay of roadmap P3.7, `check_p37_node_relay.py`), broker error ids, and the
loaded scripts list (roadmap P3.4: a text launch named after a client path comes back as that path in `loadedSource`,
frames and `loadedSources`).

Not here: `debugger` statements (the scripted broker has none; the instrumented test injects the host event). With
`--host real` the same capabilities, the `debugger` statement and a `.ts` breakpoint round trip run against a real
AutoJs6 instead (`check_p33_real_host.py`, the device acceptance of roadmap P3.3).

It never taps the screen and prints one `PASS` / `FAIL` line per check with key numbers only (no evaluated
expression, no script source), then `RESULT PASS` or `RESULT FAIL` (exit code 1). The forward is removed and the
listener closed at the end.

zh-CN: 经 `adb forward` 对 3-Probe Debugger 的 DAP 请求映射做端到端检查 (路线图 P3.3). 与 `check_p32_transport.py` 一样只需要插件的
debug 构建, 不需要 AutoJs6: 仅 debug 构建才有的 `E2eControlReceiver` 以可编程假宿主代理 (`--es broker scripted`) 打开
`:debug_adapter` 中的真实监听, 假宿主运行几个已知脚本. 每项检查对应 D10 的一项能力, 走真实 DAP 会话 (Rhino JS), 包括已加载脚本列表
(路线图 P3.4: 以客户端路径命名的文本启动在 `loadedSource`, 调用栈帧与 `loadedSources` 中换回该路径). 不在此处: `debugger` 语句 (假宿主没有;
仪器测试注入宿主事件). 加 `--host real` 时改对真实 AutoJs6 检查同样的能力, `debugger` 语句与 `.ts` 断点往返 (`check_p33_real_host.py`,
路线图 P3.3 的真机验收). 不点按屏幕, 每项输出一行 `PASS` / `FAIL` 与关键数值 (不含被求值的表达式与脚本源码), 最后输出 `RESULT PASS` 或
`RESULT FAIL` (退出码 1). 结束时移除转发并关闭监听.

Usage:
  py tools/e2e/check_p33_requests.py --serial emulator-5986 [--apk <plugin-debug.apk>] [--no-install]
  py tools/e2e/check_p33_requests.py --host real --serial <device with AutoJs6 6641+> [--apk ...] [--no-install]
"""

from __future__ import annotations

import argparse
import re
import socket
import sys
import time
from pathlib import Path
from typing import Any, Callable

sys.path.insert(0, str(Path(__file__).resolve().parent))

from check_p32_transport import ACTION_CLOSE, ACTION_OPEN, PLUGIN_PACKAGE, Device, default_apk  # noqa: E402
from dap_client import DapClient  # noqa: E402

SCRIPTS = "/sdcard/Scripts"
DEMO = f"{SCRIPTS}/demo.js"
LOOP = f"{SCRIPTS}/loop.js"
UI_LOOP = f"{SCRIPTS}/ui-loop.js"
THROWS = f"{SCRIPTS}/throws.js"
BACKGROUND = "background-loop.js"
LF = chr(10)
BACKSLASH = chr(92)
QUOTED_PROBE = '"probe"'
MAX_ALL_VARIABLES = 1000
TEXT_SOURCE = LF.join(["var count = 1;", "var items = [];", "var obj = {};", "function work(n) {", "  return n * 2;", "}", ""])
MAPPED_FLAGS = {
    "supportsConfigurationDoneRequest", "supportsConditionalBreakpoints", "supportsHitConditionalBreakpoints",
    "supportsLogPoints", "supportsEvaluateForHovers", "supportsClipboardContext", "supportsSetVariable",
    "supportsRestartRequest", "supportsTerminateRequest", "supportTerminateDebuggee", "supportsDelayedStackTraceLoading",
    "supportsExceptionInfoRequest", "supportsCompletionsRequest", "supportsBreakpointLocationsRequest",
    "supportsLoadedSourcesRequest",
}


class CheckFailed(Exception):
    """A check found a wrong answer. zh-CN: 检查发现了错误的应答."""


def expect(condition: bool, what: str) -> None:
    if not condition:
        raise CheckFailed(what)


class Session:
    """One initialized DAP session with the helpers the checks share. zh-CN: 一个已初始化的 DAP 会话及各检查共用的辅助方法."""

    def __init__(self, port: int, host: str = "127.0.0.1", client: DapClient | None = None, **initialize: Any) -> None:
        # The end-to-end matrix (roadmap P7.1) passes a LAN address or a tunnel client. zh-CN: 端到端矩阵 (路线图 P7.1) 传入局域网地址或隧道客户端.
        self.client = client or DapClient(port, host, timeout=10.0)
        response = self.client.initialize(supportsVariableType=True, **initialize)
        expect(response.get("success") is True, f"initialize answered {response.get('message')}")
        self.capabilities: dict[str, Any] = response.get("body") or {}

    def ok(self, command: str, arguments: dict[str, Any] | None = None) -> dict[str, Any]:
        response = self.client.call(command, arguments)
        detail = ((response.get("body") or {}).get("error") or {}).get("format")
        expect(response.get("success") is True, f"{command} answered {response.get('message')}" + (f" ({detail})" if detail else ""))
        return response.get("body") or {}

    def refused(self, command: str, arguments: dict[str, Any]) -> tuple[str | None, int | None, bool | None]:
        """The code, error id and showUser of a refused request. zh-CN: 被拒请求的错误码, 错误编号与 showUser."""
        response = self.client.call(command, arguments)
        expect(response.get("success") is False, f"{command} succeeded")
        error = (response.get("body") or {}).get("error") or {}
        return response.get("message"), error.get("id"), error.get("showUser")

    def start(self, command: str, arguments: dict[str, Any], filters: list[str] | None = None,
              configure: Callable[[Session], Any] | None = None) -> Any:
        """Launches or attaches, configures between `initialized` and `configurationDone`, then lets the script run."""
        self.ok(command, arguments)
        self.client.await_event("initialized")
        result = configure(self) if configure else None
        self.ok("setExceptionBreakpoints", {"filters": filters or []})
        self.ok("configurationDone")
        return result

    def stopped(self, reason: str, timeout: float = 10.0) -> dict[str, Any]:
        body = self.client.await_event("stopped", timeout)
        expect(body.get("reason") == reason, f"stopped for {body.get('reason')} instead of {reason}")
        return body

    def output(self, accept: Callable[[dict[str, Any]], bool] | None = None) -> dict[str, Any]:
        return self.client.await_event("output", accept=accept)

    def outputs(self, category: str, count: int, timeout: float = 6.0) -> list[dict[str, Any]]:
        """The `output` bodies of [category] read so far, waiting until there are [count]; ignores event order."""
        deadline = time.monotonic() + timeout
        while True:
            found = [event.get("body") or {} for event in self.client.events
                     if event.get("event") == "output" and (event.get("body") or {}).get("category") == category]
            if len(found) >= count:
                return found
            expect(time.monotonic() < deadline, f"{len(found)} of {count} {category} outputs")
            try:
                message = self.client.next()
            except socket.timeout:
                continue
            if message.get("type") == "event":
                self.client.events.append(message)

    def frames(self, thread_id: int) -> list[dict[str, Any]]:
        return self.ok("stackTrace", {"threadId": thread_id}).get("stackFrames") or []

    def evaluate(self, expression: str, context: str = "repl", frame_id: int | None = None) -> str:
        arguments: dict[str, Any] = {"expression": expression, "context": context}
        if frame_id is not None:
            arguments["frameId"] = frame_id
        return str(self.ok("evaluate", arguments).get("result"))

    def exit_code(self) -> int | None:
        code = self.client.await_event("exited").get("exitCode")
        self.client.await_event("terminated")
        return code

    def close(self) -> None:
        try:
            self.client.call("disconnect")
        except Exception:  # noqa: BLE001 - the session may already be gone.
            pass
        self.client.close()


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(chr(10) * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--host", choices=["scripted", "real"], default="scripted",
                        help="scripted host broker (no AutoJs6, default) or a real AutoJs6 on the device")
    arguments = parser.parse_args(argv)

    root = Path(__file__).resolve().parents[2]
    device = Device(arguments.serial)
    if arguments.host == "real":
        from check_p33_real_host import run_real  # noqa: PLC0415 - only the real mode needs it.
        return run_real(device, root, arguments.apk, not arguments.no_install)
    failures = 0

    def report(ok: bool, label: str, value: object) -> None:
        nonlocal failures
        failures += 0 if ok else 1
        print(f"{'PASS' if ok else 'FAIL'} {label}: {value}", flush=True)

    device.adb("wait-for-device", timeout=300)
    if not arguments.no_install:
        apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        report(True, "install", apk.name)
    device.adb("shell", f"monkey -p {PLUGIN_PACKAGE} -c android.intent.category.LAUNCHER 1", check=False, timeout=60)
    time.sleep(1.5)

    opened = device.broadcast(ACTION_OPEN, broker="scripted")
    port_match = re.search(r"^ok state=running port=(\d+) broker=scripted", opened)
    report(port_match is not None, "open-listener", opened)
    if port_match is None:
        print("RESULT FAIL", flush=True)
        return 1
    local_port = int(device.adb("forward", "tcp:0", f"tcp:{port_match.group(1)}").strip())
    sessions: list[Session] = []
    state: dict[str, Any] = {}

    def new_session() -> Session:
        session = Session(local_port)
        sessions.append(session)
        return session

    def close(session: Session) -> None:
        session.close()
        if session in sessions:
            sessions.remove(session)

    def check(label: str, body: Callable[[], object], keep: Session | None = None) -> None:
        """Runs one check; sessions it opened are closed afterwards, except [keep]."""
        before = list(sessions)
        try:
            value, ok = body(), True
        except Exception as error:  # noqa: BLE001 - a crash in one check is that check's failure.
            value, ok = f"{type(error).__name__}: {str(error)[:160]}", False
        for session in [session for session in sessions if session not in before and session is not state.get("demo")]:
            close(session)
        report(ok, label, value)

    # Capabilities. zh-CN: 能力.

    def initialize() -> object:
        capabilities = new_session().capabilities
        flags = {key for key, value in capabilities.items() if value is True}
        filters = [entry.get("filter") for entry in capabilities.get("exceptionBreakpointFilters") or []]
        expect(not MAPPED_FLAGS - flags, f"missing {sorted(MAPPED_FLAGS - flags)}")
        expect(filters == ["all", "uncaught"], f"filters {filters}")
        expect(capabilities.get("completionTriggerCharacters") == ["."], "completion triggers")
        return f"flags={len(flags)} filters={','.join(filters)}"

    # One launched demo.js session for the inspection checks. zh-CN: 一个启动 demo.js 的会话, 供各项检查共用.

    def line_breakpoints() -> object:
        session = new_session()
        state["demo"] = session

        def configure(it: Session) -> tuple[list[dict[str, Any]], dict[str, Any], list[dict[str, Any]]]:
            placed = it.ok("setBreakpoints", {"source": {"path": DEMO, "name": "demo.js"},
                                              "breakpoints": [{"line": 9}, {"line": 7}, {"line": 40}]}).get("breakpoints") or []
            other = it.ok("setBreakpoints", {"source": {"path": f"{SCRIPTS}/other.js"}, "breakpoints": [{"line": 2}]})
            locations = it.ok("breakpointLocations", {"source": {"path": DEMO}, "line": 1, "endLine": 5}).get("breakpoints") or []
            return placed, (other.get("breakpoints") or [{}])[0], locations

        placed, pending, locations = session.start("launch", {"program": DEMO}, configure=configure)
        verified = [entry.get("verified") for entry in placed]
        expect(verified == [True, True, False] and placed[2].get("reason") == "failed", f"verified {verified}")
        expect(pending.get("reason") == "pending", "a breakpoint in a script not loaded yet is not pending")
        expect([entry.get("line") for entry in locations] == [1, 2, 3, 4, 5], "breakpoint locations")
        stop = session.stopped("breakpoint")
        expect(stop.get("allThreadsStopped") is True, "allThreadsStopped missing")
        expect(stop.get("hitBreakpointIds") == [placed[0].get("id")], "hitBreakpointIds")
        state["thread"] = stop["threadId"]
        line = session.frames(state["thread"])[0].get("line")
        expect(line == 9, f"stopped on line {line}")
        return f"verified=2/3 pending=1 locations={len(locations)} stop=breakpoint line={line} allThreadsStopped=true"

    def call_stack() -> object:
        session = state["demo"]
        trace = session.ok("stackTrace", {"threadId": state["thread"]})
        frames = trace.get("stackFrames") or []
        expect([frame.get("name") for frame in frames] == ["(script)", "require"], "frame names")
        builtin = frames[1].get("source") or {}
        expect("path" not in builtin and builtin.get("sourceReference", 0) > 0, "the built-in source has no reference")
        expect(frames[1].get("presentationHint") == "subtle" and builtin.get("presentationHint") == "deemphasize",
               "the built-in frame is not de-emphasized")
        content = session.ok("source", {"source": builtin, "sourceReference": builtin["sourceReference"]}).get("content") or ""
        expect(len(content) > 0, "empty built-in source")
        state["frame"] = frames[0]["id"]
        return f"frames={len(frames)} totalFrames={trace.get('totalFrames')} builtin-source={len(content)} chars by reference"

    def variable_tree() -> object:
        session = state["demo"]
        scopes = session.ok("scopes", {"frameId": state["frame"]}).get("scopes") or []
        expect([scope.get("name") for scope in scopes] == ["Local", "Global"], "scopes")
        expect([scope.get("expensive") for scope in scopes] == [False, True], "expensive flags")
        state["locals"] = scopes[0]["variablesReference"]
        local = {entry["name"]: entry for entry in session.ok("variables", {"variablesReference": state["locals"]}).get("variables") or []}
        expect(set(local) == {"count", "items", "obj"} and local["count"].get("type") == "number", "locals")
        items = local["items"]
        page = session.ok("variables", {"variablesReference": items["variablesReference"], "filter": "indexed",
                                        "start": 100, "count": 100}).get("variables") or []
        expect(len(page) == 100 and page[0].get("name") == "[100]", "indexed page")
        state["obj"] = local["obj"]["variablesReference"]
        members = {entry["name"]: entry for entry in session.ok("variables", {"variablesReference": state["obj"]}).get("variables") or []}
        expect(members.get("lazy", {}).get("value") == "[Getter]", "the getter was called or hidden")
        everything = session.ok("variables", {"variablesReference": scopes[1]["variablesReference"]}).get("variables") or []
        expect(len(everything) == MAX_ALL_VARIABLES + 1 and everything[-1].get("name") == "...", "global cap")
        return (f"scopes=2 locals={len(local)} indexed={items.get('indexedVariables')} page={len(page)} "
                f"globals={len(everything) - 1}+notice getter=[Getter]")

    def watch_and_hover() -> object:
        session = state["demo"]
        expect(session.evaluate("count + 1", "watch") == "2", "watch value")
        code, error_id, show = session.refused("evaluate", {"expression": "count + 1", "context": "hover"})
        expect(code == "evaluation_side_effect" and error_id == 2013 and show is False, f"hover refusal {code} {error_id} {show}")
        _, getter_id, _ = session.refused("evaluate", {"expression": "obj.lazy", "context": "hover"})
        expect(getter_id == 2013, "a getter ran on hover")
        expect(session.evaluate("obj.name", "hover") == QUOTED_PROBE, "hover value")
        return "watch=ok hover=ok hover-refused=2013 (operator, getter) showUser=false"

    def debug_console() -> object:
        session = state["demo"]
        stops = session.client.event_names().count("stopped")
        expect(session.evaluate("work(4)") == "8", "call result")
        _, failed, _ = session.refused("evaluate", {"expression": "nope", "context": "repl"})
        _, timed_out, _ = session.refused("evaluate", {"expression": "while (true) {}", "context": "repl"})
        extra = session.client.event_names().count("stopped") - stops
        expect(extra == 0, f"{extra} stops during evaluation")
        expect(failed == 2011 and timed_out == 2012, f"error ids {failed} {timed_out}")
        return f"call=ok stops-during-evaluation=0 error-ids={failed},{timed_out}"

    def completions() -> object:
        session = state["demo"]
        members = session.ok("completions", {"text": "obj.", "column": 5}).get("targets") or []
        names = session.ok("completions", {"text": "co", "column": 3}).get("targets") or []
        expect([entry.get("label") for entry in members] == ["lazy", "name"], "member completions")
        expect([entry.get("label") for entry in names] == ["count", "console"], "name completions")
        return f"members={len(members)} names={len(names)} start={members[0].get('start')}"

    def steps() -> object:
        session, thread = state["demo"], state["thread"]
        session.ok("stepIn", {"threadId": thread})
        session.stopped("step")
        inside = session.frames(thread)
        expect(inside[0].get("name") == "work" and inside[0].get("line") == 7, "step in")
        expect(session.evaluate("n", frame_id=inside[0]["id"]) == "1", "frame-local value")
        session.ok("stepOut", {"threadId": thread})
        session.stopped("step")
        line = session.frames(thread)[0].get("line")
        expect(line == 10, f"step out to line {line}")
        return f"step-in line=7 depth={len(inside)} frame-evaluate=ok step-out line={line}"

    def set_variable() -> object:
        session = state["demo"]
        changed = session.ok("setVariable", {"variablesReference": state["locals"], "name": "count", "value": "5"})
        expect(changed.get("value") == "5" and changed.get("type") == "number", "setVariable answer")
        code, error_id, show = session.refused("setVariable", {"variablesReference": state["obj"], "name": "lazy", "value": "1"})
        expect(code == "invalid_arguments" and error_id == 2010 and show is True, f"getter refusal {code} {error_id} {show}")
        return "count=5 getter-refused=2010 showUser=true"

    def console_output() -> object:
        session = state.pop("demo")
        # Q232 A (T307): the response says the thread goes on; no `continued` follows the client's own calls.
        # zh-CN: Q232 A (T307): 应答表示线程继续; 客户端自己的调用之后没有 `continued`.
        session.ok("continue", {"threadId": state["thread"]})
        done = session.output(lambda body: str(body.get("output", "")).startswith("done"))
        code = session.exit_code()
        texts = session.client.output_texts()
        expect("start" + LF in texts and done.get("output") == "done 5" + LF, "console lines")
        exited = any(event.get("event") == "thread" and (event.get("body") or {}).get("reason") == "exited" for event in session.client.events)
        expect(exited and code == 0, f"thread exited={exited} exit={code}")
        continued = session.client.event_names().count("continued")
        expect(continued == 0, f"{continued} continued events after the client's own steps and continue")
        close(session)
        return f"lines={len(texts)} category={done.get('category')} thread-exited=true exit={code} continued=0"

    # Separate sessions. zh-CN: 各自独立的会话.

    def log_points_and_conditions() -> object:
        session = new_session()
        source = {"name": "demo.js"}
        session.start("launch", {"content": TEXT_SOURCE, "program": "demo.js"}, configure=lambda it: it.ok("setBreakpoints", {
            "source": source,
            "breakpoints": [{"line": 5, "logMessage": "count is {count}"}, {"line": 9, "condition": "nope"},
                            {"line": 10, "condition": "count - 1"}],
        }))
        expect(session.output().get("output") == "count is 1" + LF, "log point text")
        failed = session.stopped("breakpoint")
        expect(str(failed.get("text", "")).startswith("ReferenceError"), "the failed condition is not explained")
        thread = failed["threadId"]
        frame_source = session.frames(thread)[0].get("source") or {}
        expect("path" not in frame_source and frame_source.get("sourceReference", 0) > 0, "the text source has no reference")
        content = session.ok("source", {"source": frame_source, "sourceReference": frame_source["sourceReference"]}).get("content")
        expect(content == TEXT_SOURCE, "text source content")
        session.ok("continue", {"threadId": thread})
        session.stopped("breakpoint")
        line = session.frames(thread)[0].get("line")
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        expect(line == 10 and code == 0, f"line={line} exit={code}")
        return f"log-point=1 line condition-error=stop text-source={len(content)} chars by reference condition-true line={line} exit={code}"

    def hit_count_pause_next() -> object:
        session = new_session()
        source = {"path": LOOP}
        session.start("launch", {"program": LOOP}, configure=lambda it: it.ok(
            "setBreakpoints", {"source": source, "breakpoints": [{"line": 3, "hitCondition": "3"}]}))
        thread = session.stopped("breakpoint")["threadId"]
        ticks = session.evaluate("ticks", "watch")
        session.ok("setBreakpoints", {"source": source, "breakpoints": []})
        session.ok("continue", {"threadId": thread})
        session.ok("pause", {"threadId": thread})
        session.stopped("pause")
        session.ok("next", {"threadId": thread})
        session.stopped("step")
        session.ok("terminate")
        code = session.exit_code()
        continued = session.client.event_names().count("continued")
        expect(ticks == "2" and code == 0 and continued == 0, f"ticks={ticks} exit={code} continued={continued}")
        return f"hit-count=3 stop ticks={ticks} pause=ok next=ok terminate exit={code} continued=0"

    def main_thread_pause() -> object:
        session = new_session()
        session.start("launch", {"program": UI_LOOP, "uiThreadPauseTimeoutMs": 1000})
        thread = session.client.await_event("thread").get("threadId")
        name = ((session.ok("threads").get("threads") or [{}])[0]).get("name")
        session.ok("pause", {"threadId": thread})
        started = time.monotonic()
        session.stopped("pause")
        session.outputs("important", 1)
        continued = session.client.await_event("continued", timeout=6.0)
        resumed_ms = (time.monotonic() - started) * 1000
        notices = session.outputs("important", 2)
        session.ok("terminate")
        code = session.exit_code()
        expect(name == "main (UI)" and continued.get("allThreadsContinued") is True and code == 0,
               f"name={name} continued={continued} exit={code}")
        return f"thread=main (UI) notices={len(notices)} resumed-after={resumed_ms:.0f} ms (limit 1000 ms) exit={code}"

    def exceptions(filter_name: str, break_mode: str) -> object:
        session = new_session()
        session.start("launch", {"program": THROWS}, filters=[filter_name])
        thread = session.stopped("exception")["threadId"]
        line = session.frames(thread)[0].get("line")
        info = session.ok("exceptionInfo", {"threadId": thread})
        details = info.get("details") or {}
        inner = ((details.get("innerException") or [{}])[0]).get("typeName")
        session.ok("continue", {"threadId": thread})
        session.output(lambda body: body.get("category") == "stderr")
        code = session.exit_code()
        expect(line == 3, f"stopped on line {line}, not at the throw")
        expect(info.get("exceptionId") == "TypeError" and info.get("breakMode") == break_mode, f"exceptionInfo {info.get('breakMode')}")
        expect(code == 1, f"exit {code}")
        return (f"stop line={line} (throw point) breakMode={info.get('breakMode')} "
                f"javaClassName={details.get('javaClassName')} inner={inner} stderr=1 exit={code}")

    def restart() -> object:
        session = new_session()
        session.start("launch", {"program": DEMO, "stopOnEntry": True})
        first = session.stopped("entry").get("threadId")
        session.ok("restart")
        second = session.stopped("entry").get("threadId")
        session.ok("terminate")
        code = session.exit_code()
        names = session.client.event_names()
        expect(first != second and names.count("initialized") == 1 and names.count("terminated") == 1 and code == 0,
               f"threads {first}->{second} initialized={names.count('initialized')} terminated={names.count('terminated')}")
        return f"thread {first}->{second} initialized=1 terminated=1 exit={code}"

    def attach_and_detach() -> object:
        first = new_session()
        first.start("attach", {"targetName": BACKGROUND})
        threads = first.ok("threads").get("threads") or []
        thread = threads[0]["id"]
        first.ok("pause", {"threadId": thread})
        first.stopped("pause")
        second = new_session()
        code, error_id, show = second.refused("attach", {"targetName": BACKGROUND})
        expect(code == "already_controlled" and error_id == 2001 and show is True, f"second attach {code} {error_id} {show}")
        close(first)
        # Re-attaching by name only works when the detach left the script running. zh-CN: 只有分离后脚本仍在运行, 按名字重新附加才会成功.
        second.ok("attach", {"targetName": BACKGROUND})
        second.client.await_event("initialized")
        return f"threads={len(threads)} pause=ok second-attach-refused=2001 detach-kept-running=true reattach=ok"

    def node_attach_refused() -> object:
        # Roadmap P3.7: a Node.js target is launched through the relay, never attached. zh-CN: 路线图 P3.7: Node.js 目标经中继启动, 不能附加.
        session = new_session()
        code, error_id, show = session.refused("attach", {"targetId": "node:5"})
        expect(code == "not_attachable" and error_id == 2020 and show is True, f"node attach {code} {error_id} {show}")
        expect("initialized" not in session.client.event_names(), "initialized after a refusal")
        session.ok("launch", {"program": DEMO})
        session.client.await_event("initialized")
        return "attach=2020 rhino-launch-after=ok"

    def broker_errors() -> object:
        session = new_session()
        code, error_id, show = session.refused("launch", {"program": f"{SCRIPTS}/missing.js"})
        expect(code == "launch_failed" and error_id == 2018 and show is True, f"missing script {code} {error_id} {show}")
        session.start("launch", {"program": LOOP})
        thread = session.client.await_event("thread").get("threadId")
        running, running_id, running_show = session.refused("stackTrace", {"threadId": thread})
        expect(running == "not_stopped" and running_id == 2004 and running_show is False, f"running {running} {running_id}")
        _, reference_id, _ = session.refused("variables", {"variablesReference": 99999})
        expect(reference_id == 2007, f"reference {reference_id}")
        session.ok("terminate")
        code = session.exit_code()
        return f"launch_failed=2018 shown not_stopped=2004 hidden no_such_reference=2007 exit={code}"

    def loaded_sources() -> object:
        session = new_session()
        local = "C:" + BACKSLASH + "work" + BACKSLASH + "demo.js"

        def configure(it: Session) -> list[dict[str, Any]]:
            return it.ok("setBreakpoints", {"source": {"path": "c:/work/demo.js", "name": "demo.js"},
                                            "breakpoints": [{"line": 9}]}).get("breakpoints") or []

        placed = session.start("launch", {"content": TEXT_SOURCE, "program": local}, configure=configure)
        expect([entry.get("verified") for entry in placed] == [True], "the breakpoint on the client path is not verified")
        loaded = session.client.await_event("loadedSource")
        source = loaded.get("source") or {}
        expect(loaded.get("reason") == "new" and source.get("path") == local and "sourceReference" not in source,
               f"loadedSource reason={loaded.get('reason')} mapped={source.get('path') == local}")
        thread = session.stopped("breakpoint")["threadId"]
        frame_source = session.frames(thread)[0].get("source") or {}
        expect(frame_source.get("path") == local and "sourceReference" not in frame_source, "the frame source is not mapped back")
        sources = session.ok("loadedSources").get("sources") or []
        expect([entry.get("path") for entry in sources] == [local], f"loadedSources mapped {len(sources)}")
        session.ok("continue", {"threadId": thread})
        code = session.exit_code()
        expect(code == 0, f"exit={code}")
        return f"loadedSource=new mapped frame=mapped loadedSources={len(sources)} exit={code}"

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
        check("console-output", console_output)
        check("log-points-and-conditions", log_points_and_conditions)
        check("hit-count-pause-next", hit_count_pause_next)
        check("main-thread-pause", main_thread_pause)
        check("exception-all", lambda: exceptions("all", "always"))
        check("exception-uncaught", lambda: exceptions("uncaught", "unhandled"))
        check("restart", restart)
        check("attach-and-detach", attach_and_detach)
        check("node-attach-refused", node_attach_refused)
        check("broker-errors", broker_errors)
        check("loaded-sources", loaded_sources)
    finally:
        for session in list(sessions):
            close(session)
        device.adb("forward", "--remove", f"tcp:{local_port}", check=False)
        closed = device.broadcast(ACTION_CLOSE)
        report(closed.startswith("ok state=closed"), "close-listener", closed)

    print(f"RESULT {'PASS' if failures == 0 else 'FAIL'}", flush=True)
    return 0 if failures == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
