# -*- coding: utf-8 -*-
"""Steps through TypeScript and Rhino JavaScript on a real AutoJs6 (3-Probe Debugger T305 / T306, batch 21 probe-ts-step).

The JetBrains IDE checks of 2026-11-27 (appendix H, P9.2 item 4) found that a `.ts` script stopped at its breakpoint and then
ran to its end on Step Over. The cause was in AutoJs6: a script sent as text (`program` + `content`, what the JetBrains plugin
and the VSCode extension send for a local file) compiles to `<name>.ts.generated.js`, a name that is not a path, which the
debug core took for an internal source, so with justMyCode (the default) steps, pauses and the entry stop passed over all of
its code (T305); and the entry stop of a `.ts` file stopped at the unmapped "use strict" line of the generated code (T306).

For each engine (TypeScript, Rhino JavaScript) and each way of sending the script (file: the script is on the device and the
client maps paths with `localRoot` / `remoteRoot`; text: `content`) it runs the same nine-line sample three times:

    steps:    breakpoint 6, next 7, stepIn add:2, next add:3, stepOut 8, next 9, next to the end (exit code 0, "ts 62 124")
    continue: breakpoints 6 and 8, continue from 6 stops at 8, continue to the end
    entry:    stopOnEntry stops at the first statement, line 5, next 6, continue to the end

Each stop is checked by the source name the client sees (the sample, never the generated JavaScript) and the line.

Needs AutoJs6 with the debugging service (host build 6641 or later) and, for the TypeScript rows, the TypeScript Engine plugin
(0.7.0 or later: 0.6.x refuses the first compilation after its process starts with "Compiler process supervisor registration
is not ready"); installs the plugin debug APK unless `--no-install`. `--host-without T305,T306` names host fixes missing in
the AutoJs6 build: rows that fail only for them are GAP. Never taps the screen; prints one `PASS` / `FAIL` / `GAP` / `SKIP`
line per row with the stops it saw, then `RESULT PASS` or `RESULT FAIL` (exit code 1). Lines hold no token or script source.
At the end it closes the debugging service, puts the Plugin Center choice back and removes the forward and the pushed files.

zh-CN: 在真实 AutoJs6 上逐步执行 TypeScript 与 Rhino JavaScript (3-Probe Debugger T305 / T306, 批次 21 probe-ts-step). 2026-11-27 的 JetBrains IDE 目检
(附录 H, P9.2 第 4 项) 发现 `.ts` 脚本停在断点后 Step Over 直接跑到结束. 原因在 AutoJs6: 以文本发送的脚本 (`program` + `content`, JetBrains 插件与
VSCode 扩展对本地文件就这样发) 编译为 `<名字>.ts.generated.js`, 这个名字不是路径, 调试核心把它当作内部源, 于是在 justMyCode (默认) 下单步, 暂停与入口
停下越过它的全部代码 (T305); `.ts` 文件的入口停下则停在生成代码中无映射的 "use strict" 行上 (T306). 本脚本对每种引擎 (TypeScript, Rhino JavaScript) 与
每种发送方式 (file: 脚本在设备上, 客户端以 `localRoot` / `remoteRoot` 换算路径; text: `content`) 把同一个九行样例运行三次: steps (断点 6, next 7, stepIn
add:2, next add:3, stepOut 8, next 9, next 到结束, 退出码 0, 输出 "ts 62 124"), continue (断点 6 与 8, 从 6 继续停在 8, 再继续到结束), entry (stopOnEntry
停在第一条语句即第 5 行, next 6, 继续到结束). 每次停下都核对客户端看到的源名 (样例本身, 不是生成的 JavaScript) 与行号. 需要带调试服务的 AutoJs6
(宿主构建 6641 及以上), TypeScript 行还需要 TypeScript Engine 插件 (0.7.0 及以上: 0.6.x 在其进程启动后的第一次编译报 "Compiler process supervisor
registration is not ready"); 除非 `--no-install` 会安装插件 debug 包. `--host-without T305,T306` 指出 AutoJs6 构建缺少的宿主修复: 只因此失败的行记为 GAP.
不点按屏幕, 每行输出 `PASS` / `FAIL` / `GAP` / `SKIP` 与看到的停靠位置, 最后 `RESULT PASS` 或 `RESULT FAIL` (退出码 1). 输出不含令牌与脚本源码. 结束时
关闭调试服务, 恢复插件中心的选择, 移除转发与推送的文件.

Usage:
  py tools/e2e/check_ts_step.py --serial <serial> [--apk <plugin-debug.apk>] [--no-install] [--only ts-text-steps,...]
      [--host-without T305,T306]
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

from check_p32_transport import Device, default_apk  # noqa: E402
from check_p33_real_host import DAP_PORT, TYPESCRIPT_PACKAGE, RealHost  # noqa: E402
from check_p33_requests import Session  # noqa: E402

DIR = "/sdcard/Download/probe-ts-step"
LF = chr(10)
BACKSLASH = chr(92)
LOCAL_ROOT = "C:" + BACKSLASH + "work" + BACKSLASH + "ts-step"
ENGINES = ("ts", "js")
MODES = ("file", "text")
KINDS = ("steps", "continue", "entry")

SAMPLES: dict[str, list[str]] = {
    "ts": [
        "function add(x: number, y: number): number {",  # 1
        "  const sum: number = x + y;",                  # 2: stepIn
        "  return sum;",                                 # 3
        "}",                                             # 4
        "const a: number = 20;",                         # 5: entry
        "const b: number = 42;",                         # 6: breakpoint
        "const total: number = add(a, b);",              # 7
        "const twice: number = total * 2;",              # 8: after stepOut, second breakpoint
        'console.log("ts " + total + " " + twice);',     # 9
    ],
    "js": [
        "function add(x, y) {",
        "  var sum = x + y;",
        "  return sum;",
        "}",
        "var a = 20;",
        "var b = 42;",
        "var total = add(a, b);",
        "var twice = total * 2;",
        'console.log("js " + total + " " + twice);',
    ],
}
# Breakpoints, stopOnEntry, the commands after the first stop and the stops expected (T305 / T306).
# zh-CN: 断点, stopOnEntry, 第一次停下之后的命令, 以及期望的停靠序列 (T305 / T306).
PLANS: dict[str, tuple[list[int], bool, list[str], str]] = {
    "steps": ([6], False, ["next", "stepIn", "next", "stepOut", "next", "next"],
              "breakpoint 6 | next 7 | stepIn add:2 | next add:3 | stepOut 8 | next 9 | next end 0"),
    "continue": ([6, 8], False, ["continue", "continue"], "breakpoint 6 | continue breakpoint 8 | continue end 0"),
    "entry": ([], True, ["next", "continue"], "entry 5 | next 6 | continue end 0"),
}
# The host fixes a row needs (`--host-without`). zh-CN: 各行依赖的宿主修复 (`--host-without`).
NEEDS: dict[str, set[str]] = {
    "ts-text-steps": {"T305"},
    "ts-text-entry": {"T305", "T306"},
    "ts-file-entry": {"T306"},
}


def script_name(engine: str) -> str:
    return f"step-{engine}.{engine}"


def package_version(device: Device, package: str) -> tuple[str | None, int | None]:
    dump = device.adb("shell", f"dumpsys package {package}", check=False)
    name = next((line.split("=", 1)[1].strip() for line in dump.splitlines() if line.strip().startswith("versionName=")), None)
    code = re.search(r"versionCode=(\d+)", dump)
    return name, int(code.group(1)) if code else None


def next_stop_or_end(session: Session, mark: int, timeout: float) -> dict[str, Any]:
    """The first `stopped` or `exited` event at or after index [mark] of the events, reading until [timeout] s.
    zh-CN: 事件列表中下标 [mark] 及之后的第一个 `stopped` 或 `exited` 事件, 最多读取 [timeout] 秒."""
    client = session.client
    deadline = time.monotonic() + timeout
    while True:
        for event in client.events[mark:]:
            if event.get("event") in ("stopped", "exited"):
                return event
        if time.monotonic() > deadline:
            raise TimeoutError(f"no stop or end within {timeout:.0f} s; saw {client.event_names()[mark:][-8:]}")
        client.socket.settimeout(max(0.1, min(1.0, deadline - time.monotonic())))
        try:
            message = client.next()
        except socket.timeout:
            continue
        if message.get("type") == "event":
            client.events.append(message)


def location(session: Session, thread: int, name: str) -> str:
    """The top frame as `line` or `function:line`; a frame in another source than [name] shows that source too.
    zh-CN: 栈顶帧, 写作 `行号` 或 `函数:行号`; 位于 [name] 以外的源时同时写出该源名."""
    session.client.socket.settimeout(30.0)
    frame = (session.frames(thread) or [{}])[0]
    source = (frame.get("source") or {}).get("name")
    function = frame.get("name")
    where = str(frame.get("line"))
    if function and function != "<anonymous>":
        where = f"{function}:{where}"
    return where if source == name else f"{source}:{where}"


def run_row(port: int, engine: str, mode: str, kind: str) -> tuple[str, list[str]]:
    """Runs one row; returns the stops seen (as in PLANS) and the console lines. zh-CN: 运行一行, 返回看到的停靠序列与控制台输出."""
    name = script_name(engine)
    local = LOCAL_ROOT + BACKSLASH + name
    breakpoints, entry, commands, _ = PLANS[kind]
    arguments: dict[str, Any] = {"program": local}
    if mode == "file":
        arguments.update({"localRoot": LOCAL_ROOT, "remoteRoot": DIR})
    else:
        arguments["content"] = LF.join(SAMPLES[engine]) + LF
    if entry:
        arguments["stopOnEntry"] = True
    session = Session(port)
    try:
        session.client.socket.settimeout(90.0)

        def configure(it: Session) -> Any:
            return it.ok("setBreakpoints", {"source": {"path": local, "name": name}, "breakpoints": [{"line": line} for line in breakpoints]})

        session.start("launch", arguments, configure=configure)
        first = next_stop_or_end(session, 0, 90.0)
        seen: list[str] = []
        if first.get("event") != "stopped":
            seen.append(f"end {(first.get('body') or {}).get('exitCode')}")
            return " | ".join(seen), []
        body = first.get("body") or {}
        thread = body["threadId"]
        seen.append(f"{body.get('reason')} {location(session, thread, name)}")
        for command in commands:
            mark = len(session.client.events)
            session.client.socket.settimeout(30.0)
            session.ok(command, {"threadId": thread})
            event = next_stop_or_end(session, mark, 30.0)
            body = event.get("body") or {}
            if event.get("event") == "exited":
                seen.append(f"{command} end {body.get('exitCode')}")
                break
            reason = body.get("reason")
            seen.append(f"{command} {location(session, thread, name)}" if reason == "step" else f"{command} {reason} {location(session, thread, name)}")
        try:
            session.client.await_event("terminated", 10.0)
        except TimeoutError:
            pass
        lines = [str((event.get("body") or {}).get("output", "")).strip() for event in session.client.events
                 if event.get("event") == "output" and (event.get("body") or {}).get("category") in ("console", "stdout")]
        return " | ".join(seen), lines
    finally:
        session.close()


def main(argv: list[str] | None = None) -> int:
    parser = argparse.ArgumentParser(description=__doc__.split(LF * 2)[0])
    parser.add_argument("--serial", required=True, help="adb serial of the one device to use")
    parser.add_argument("--apk", type=Path, help="plugin debug APK (default: the newest under app/build/outputs/apk/debug)")
    parser.add_argument("--no-install", action="store_true", help="use the plugin build already installed")
    parser.add_argument("--only", default="", help="rows to run, e.g. ts-text-steps,js-file-entry")
    parser.add_argument("--host-without", default="", help="host fixes missing in this AutoJs6 build, e.g. T305,T306")
    arguments = parser.parse_args(argv)
    root = Path(__file__).resolve().parents[2]
    missing = {item.strip().upper() for item in arguments.host_without.split(",") if item.strip()}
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
           + (f"{ts_name} ({ts_code})" if ts_code else "not installed") + (f"; host without {','.join(sorted(missing))}" if missing else ""))
    if not version or version < 6641:
        print("RESULT FAIL", flush=True)
        return 1
    if not arguments.no_install:
        apk = arguments.apk or default_apk(root)
        device.adb("install", "-r", "-d", str(apk), timeout=600)
        report("PASS", "install", apk.name)

    host.push({script_name(engine): SAMPLES[engine] for engine in ENGINES})
    state = host.open_listener()
    report("PASS" if state.startswith("RUNNING") else "FAIL", "switch", state or "open-listener.js wrote no result")
    port = host.forward(DAP_PORT)
    try:
        opened, detail = host.probe(port, 40.0)
        report("PASS" if opened else "FAIL", "open-listener", detail)
        if opened:
            for engine in ENGINES:
                for mode in MODES:
                    for kind in KINDS:
                        label = f"{engine}-{mode}-{kind}"
                        if only and label not in only:
                            continue
                        if engine == "ts" and ts_code is None:
                            report("SKIP", label, "the TypeScript Engine plugin is not installed")
                            continue
                        expected = PLANS[kind][3]
                        try:
                            seen, lines = run_row(port, engine, mode, kind)
                        except Exception as error:  # noqa: BLE001 - a crash in one row is that row's failure.
                            seen, lines = f"{type(error).__name__}: {str(error)[:200]}", []
                        wanted = f"{engine} 62 124"
                        ok = seen == expected and (kind == "entry" or wanted in lines)
                        if ok:
                            report("PASS", label, seen + (f" | output {wanted}" if kind != "entry" else ""))
                        elif NEEDS.get(label, set()) & missing:
                            report("GAP", label, f"{seen} (expected {expected}; needs {','.join(sorted(NEEDS[label] & missing))})")
                        else:
                            report("FAIL", label, f"{seen} (expected {expected}; console {len(lines)} lines)")
    finally:
        host.unforward(port)
        closed = host.close_listener()
        report("PASS" if closed else "FAIL", "close-listener", "debugging service off, Plugin Center choice restored" if closed else "still answering or not restored")
        host.remove_files()
    print("RESULT FAIL" if failures else "RESULT PASS", flush=True)
    return 1 if failures else 0


if __name__ == "__main__":
    raise SystemExit(main())
