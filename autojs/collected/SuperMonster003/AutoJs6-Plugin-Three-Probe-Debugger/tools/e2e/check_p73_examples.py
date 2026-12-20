# -*- coding: utf-8 -*-
"""Checks the generic DAP client examples of the "调试脚本" guide (3-Probe Debugger P7.3, T27) on one device.

Moved here from the batch 8 notes in batch 9 (roadmap P7.4) so that the examples can be checked again for a release.

nvim: runs Neovim headless with nvim-dap and the configuration the guide gives (adapter "server" on the forwarded port,
attach with waitForTarget, localRoot / remoteRoot), starts a script that calls debugging.waitForAttach() on the device and
expects the stop at the breakpoint line with the variable `b` visible, then the end of the script.
prepare / restore: switch the plugin on and the debugging service on (and back) for a manual client such as the LSP4IJ
run configuration; manual: starts the demo script again and again until a person-driven client (LSP4IJ, with the run
configuration `lsp4ij-autojs6-attach.xml` of this folder: put it under `<project>/.idea/runConfigurations/` and set
`localRoot` and the working directory to the `--work` folder) attached and the script wrote 42. Never taps the screen;
prints one PASS / FAIL line per check with key values only.

Usage:
  py tools/e2e/check_p73_examples.py nvim --serial <serial> --nvim <nvim.exe> --nvim-version 0.12.6 --dap-dir <nvim-dap> --work <dir>
  py tools/e2e/check_p73_examples.py manual --serial <serial> --work <dir> [--minutes 30]
  py tools/e2e/check_p73_examples.py prepare|restore --serial <serial>
zh-CN: 在一台设备上检查 "调试脚本" 指南中的通用 DAP 客户端示例 (3-Probe Debugger P7.3, T27). nvim: 以无界面方式运行 Neovim + nvim-dap 与指南中的配置,
在设备上启动调用 debugging.waitForAttach() 的脚本, 期望停在断点行且变量 `b` 可见, 之后脚本结束. prepare / restore: 为 LSP4IJ 等手动客户端
打开 (及恢复) 插件与调试服务; manual: 反复启动示例脚本, 直到人操作的客户端 (LSP4IJ, 运行配置为本目录的 `lsp4ij-autojs6-attach.xml`, 放进
`<项目>/.idea/runConfigurations/` 并把 `localRoot` 与工作目录改为 `--work` 目录) 附加且脚本写出 42. 批次 9 (路线图 P7.4) 从批次 8 的笔记移入本目录,
供发布前复查. 不点按屏幕, 每项输出一行 PASS / FAIL 与关键数值.
"""

from __future__ import annotations

import argparse
import json
import subprocess
import sys
import tempfile
import time
from pathlib import Path

DIR = "/sdcard/Download/probe-p73"
ROOT = Path(__file__).resolve().parents[2]
BREAKPOINT_LINE = 4
DEMO = [
    "debugging.waitForAttach(60000);",
    "let a = 20;",
    "let b = a + 22;",
    "console.log('p73 ready');",
    "files.write('" + DIR + "/demo.result', String(b));",
]


def state_file(args) -> Path:
    """The Plugin Center choice from before any run, kept outside the repository. zh-CN: 任何一次运行之前的插件中心选择, 存在仓库之外."""
    return Path(tempfile.gettempdir()) / ("probe-p73-state-%s.json" % "".join(c for c in args.serial if c.isalnum()))


def host_for(args):
    sys.path.insert(0, str(Path(args.plugin_root) / "tools" / "e2e"))
    from check_p32_transport import Device  # noqa: E402
    from check_p33_real_host import RealHost  # noqa: E402
    return Device(args.serial), RealHost(Device(args.serial), DIR)


def report(ok, label, detail):
    print("%s p73-%s %s" % ("PASS" if ok else "FAIL", label, detail))
    return ok


def prepare(args, device, host) -> bool:
    host.push({"demo.js": DEMO})
    # A run that was stopped leaves its state file: keep the choice it recorded, the one from before any run.
    # zh-CN: 被中止的一次运行会留下状态文件: 沿用其中记下的选择, 即任何一次运行之前的选择.
    state_path = state_file(args)
    earlier = json.loads(state_path.read_text(encoding="utf-8")).get("plugin_previous") if state_path.exists() else None
    state = host.open_listener()
    state_path.write_text(json.dumps({"plugin_previous": earlier or host.plugin_previous}), encoding="utf-8")
    return report(state.startswith("RUNNING"), "listener", state.split()[0] if state else "no result")


def restore(args, device, host) -> bool:
    state_path = state_file(args)
    if state_path.exists():
        host.plugin_previous = json.loads(state_path.read_text(encoding="utf-8")).get("plugin_previous", "")
    closed = host.close_listener()
    host.remove_files()
    state_path.unlink(missing_ok=True)
    return report(closed, "restore", "listener closed, Plugin Center choice restored" if closed else "not restored")


def forward(device) -> int:
    listed = device.adb("forward", "--list", check=False)
    if "tcp:8347 tcp:8347" not in listed and not any(line.split()[1:2] == ["tcp:8347"] for line in listed.splitlines()):
        device.adb("forward", "tcp:8347", "tcp:8347")
        return 8347
    return int(device.adb("forward", "tcp:0", "tcp:8347").strip())


def check_nvim(args, device, host) -> bool:
    work = Path(args.work)
    work.mkdir(parents=True, exist_ok=True)
    local = work / "demo.js"
    local.write_text("\n".join(DEMO) + "\n", encoding="utf-8")
    ready, result = work / "ready.txt", work / "result.json"
    for path in (ready, result):
        path.unlink(missing_ok=True)
    device.adb("shell", "rm -f %s/demo.result" % DIR, check=False)
    port = forward(device)
    try:
        command = [args.nvim, "--headless", "-u", "NONE", "-i", "NONE", "-n", "-l", str(Path(__file__).with_name("nvim_dap_check.lua")),
                   str(Path(args.dap_dir)), str(local), str(BREAKPOINT_LINE), str(port), str(work), DIR, str(ready), str(result)]
        process = subprocess.Popen(command, stdout=subprocess.DEVNULL, stderr=subprocess.PIPE, text=True, encoding="utf-8", errors="replace")
        deadline = time.monotonic() + 20
        while not ready.exists() and time.monotonic() < deadline and process.poll() is None:
            time.sleep(0.2)
        if not ready.exists():
            process.kill()
            return report(False, "nvim-dap", "nvim did not attach: %s" % (process.stderr.read()[-300:] if process.stderr else ""))
        time.sleep(1.0)
        host.run("demo.js")
        try:
            process.wait(150)
        except subprocess.TimeoutExpired:
            process.kill()
            return report(False, "nvim-dap", "nvim did not finish")
        data = json.loads(result.read_text(encoding="utf-8")) if result.exists() else {}
        written = host.read_result("demo.result", 15)
        ok = (data.get("attached") and data.get("stopped") and data.get("line") == BREAKPOINT_LINE and data.get("b") == "42"
              and written == "42")
        return report(ok, "nvim-dap", "nvim=%s attached=%s stopped=%s reason=%s line=%s source=%s local=%s variables=%s b=%s ended=%s script_wrote=%s port=%d" % (
            args.nvim_version, data.get("attached"), data.get("stopped"), data.get("reason"), data.get("line"), data.get("source"),
            "yes" if str(data.get("local_path", "")).lower().replace("\\", "/").endswith(str(local).lower().replace("\\", "/")[-30:]) else data.get("local_path"),
            data.get("variables"), data.get("b"), data.get("ended"), written or "none", port))
    finally:
        device.adb("forward", "--remove", "tcp:%d" % port, check=False)


def check_manual(args, device, host) -> bool:
    """For a client a person drives (LSP4IJ): forwards tcp:8347, then starts [args.work]/demo.js on the device again and
    again (each run waits 20 s for a debugger) until a run was attached and wrote 42, or [args.minutes] pass.
    zh-CN: 供人操作的客户端 (LSP4IJ): 转发 tcp:8347, 反复在设备上启动 demo.js (每次等调试器 20 秒), 直到某次被附加并写出 42, 或超过 [args.minutes] 分钟."""
    lines = Path(args.work, "demo.js").read_text(encoding="utf-8").splitlines()
    host.push({"demo.js": lines}, controls=False)
    listed = device.adb("forward", "--list", check=False)
    if any(line.split()[1:2] == ["tcp:8347"] for line in listed.splitlines()):
        return report(False, "manual", "local tcp:8347 is forwarded already")
    device.adb("forward", "tcp:8347", "tcp:8347")
    try:
        deadline, runs = time.monotonic() + args.minutes * 60, 0
        while time.monotonic() < deadline:
            device.adb("shell", "rm -f %s/demo.result" % DIR, check=False)
            host.run("demo.js")
            runs += 1
            written = host.read_result("demo.result", 24)
            if not written:
                # Stopped at the breakpoint: wait for the person to resume. zh-CN: 停在断点: 等人继续.
                written = host.read_result("demo.result", 600)
            if written == "42":
                return report(True, "manual", "runs=%d attached run wrote 42" % runs)
        return report(False, "manual", "no attached run within %d min (runs=%d)" % (args.minutes, runs))
    finally:
        device.adb("forward", "--remove", "tcp:8347", check=False)


def main():
    parser = argparse.ArgumentParser()
    parser.add_argument("action", choices=["nvim", "prepare", "restore", "manual"])
    parser.add_argument("--minutes", type=int, default=30)
    parser.add_argument("--serial", required=True)
    parser.add_argument("--plugin-root", default=str(ROOT), help="the plugin repository (default: this one)")
    parser.add_argument("--nvim")
    parser.add_argument("--nvim-version", default="?")
    parser.add_argument("--dap-dir")
    parser.add_argument("--work")
    args = parser.parse_args()
    sys.stdout.reconfigure(encoding="utf-8")
    device, host = host_for(args)
    if args.action == "prepare":
        return 0 if prepare(args, device, host) else 1
    if args.action == "restore":
        return 0 if restore(args, device, host) else 1
    ok = prepare(args, device, host)
    try:
        ok = (check_manual if args.action == "manual" else check_nvim)(args, device, host) and ok
    finally:
        ok = restore(args, device, host) and ok
    return 0 if ok else 1


if __name__ == "__main__":
    sys.exit(main())
