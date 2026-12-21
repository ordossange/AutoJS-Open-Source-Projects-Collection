# -*- coding: utf-8 -*-
"""Checks the script viewer session of 3-Tally Sheet on a device (roadmap P3.4, appendix B.8).

Usage:
  py -3.12 -I .python/device_viewer_session_check.py -s SERIAL [--parts b8,replace,exit,background,formula] [--wait-tap SECONDS]
                                                     [--grant-storage] [--keep]

Preconditions: the host (new enough for the plugin's requiresHostVersion and carrying the plugin's signing certificate)
and 3-Tally Sheet are installed; this script installs nothing. The host runs the scripts through RunIntentActivity and
writes the verdicts as JSON under /sdcard/Download, so it needs all files access: --grant-storage sets the app op
MANAGE_EXTERNAL_STORAGE of the host to allow (meant for a read-only AVD, where nothing persists). A device behind a remote
adb server is reached with the environment variable ADB_SERVER_SOCKET (for example tcp:HOST:5037).

b8: the viewer example of appendix B.8, xlsx.view(items, { title: 'Orders', columns, selectable: 'row' }) with select and
  close listeners: state() once the viewer shows the session (rows 2, cols 2, visible, a token; the time to visible is
  reported), update(rows) to 3 rows, select(3) moves the selection to row 3, then close({ finish: true }) ends the viewer
  with the close event 'finished'. --wait-tap N first waits up to N seconds for a tap on a row (the maintainer taps on
  the device, nothing taps for them) and checks its select event (row and the two values).
replace: a second xlsx.view while the first viewer is in front. Either the first session closes with 'replaced' and the
  second shows, or the host refuses with UI_REQUIRES_FOREGROUND (the viewer, not AutoJs6, is in front); the outcome is
  reported as INFO.
exit: the script calls exit() with the session open: the viewer stays in front (dumpsys) without a close event; the
  plugin is force-stopped afterwards to close it.
background: AutoJs6 goes to the background (the home screen) before xlsx.view: expects UI_REQUIRES_FOREGROUND (INFO
  with the outcome when the system lets the viewer start anyway, for example with the overlay permission granted).
formula: the item carried over from P2.4 into the P3.1 acceptance: xlsx.write of the B.8 rows with { f: 'B2*C2' } formulas,
  once with the default evaluation (the cached totals read back as 4.5 and 24) and once with evaluate: false (the cached
  totals before recalc are reported as INFO), then xlsx.recalc(path, { output }) (the totals of the output read back as 4.5
  and 24) and xlsx.view(output, { title: 'Formulas', selectable: 'row' }) on the recalculated file (state: rows 3, cols 4, visible).
  --wait-tap N waits up to N seconds for a tap on the Pen or Book row and checks that the viewer's values of that row show
  the computed total (Qty * Price); the viewer is then closed with finish.

Only the plugin is ever force-stopped (force-stopping the host would clear its accessibility service). Nothing taps the
screen or answers a dialog. Output: PASS / FAIL / INFO per check with the key values, then RESULT PASS or RESULT FAIL
(exit code 1). The device directory is removed afterwards unless --keep is given.

zh-CN: 在设备上检查 3-Tally Sheet 的脚本查看器会话 (路线图 P3.4, 附录 B.8). 前提: 宿主 (版本满足插件的 requiresHostVersion 且带插件的签名证书)
与 3-Tally Sheet 都已安装, 本脚本不安装任何包. 宿主经 RunIntentActivity 运行脚本, 结论以 JSON 写到 /sdcard/Download 下, 因此需要所有文件访问
权限: --grant-storage 把宿主的 MANAGE_EXTERNAL_STORAGE 应用操作设为 allow (用于只读 AVD, 不留状态). 经远程 adb 服务器连接的设备用环境变量
ADB_SERVER_SOCKET (例如 tcp:HOST:5037). b8: 附录 B.8 的查看器示例, 带 select 与 close 监听器的 xlsx.view(items, { title: 'Orders', columns,
selectable: 'row' }): 查看器显示会话后的 state() (rows 2, cols 2, visible, 令牌; 报告显示用时), update(rows) 到 3 行, select(3) 把选区移到第 3 行,
然后 close({ finish: true }) 结束查看器并收到 close 事件 'finished'. --wait-tap N 先等待至多 N 秒, 等维护者在设备上点按一行 (不代为点按), 并检查其
select 事件 (行号与两列的值). replace: 第一个查看器在前台时再调用 xlsx.view: 第一个会话以 'replaced' 关闭且第二个显示, 或宿主以
UI_REQUIRES_FOREGROUND 拒绝 (前台是查看器而不是 AutoJs6); 结果按 INFO 报告. exit: 会话打开时脚本调用 exit(): 查看器留在前台 (dumpsys), 不发
close 事件; 之后强行停止插件以关闭查看器. background: 调用 xlsx.view 之前 AutoJs6 退到后台 (主屏幕): 期望 UI_REQUIRES_FOREGROUND (系统仍允许
启动时, 例如已授予悬浮窗权限, 按 INFO 报告结果). formula: P2.4 转入 P3.1 验收的一项: 用 xlsx.write 写附录 B.8 的行 (含
{ f: 'B2*C2' } 公式), 一次按默认计算 (读回缓存的合计为 4.5 与 24), 一次带 evaluate: false (recalc 之前的缓存合计按 INFO 报告), 然后
xlsx.recalc(path, { output }) (读回输出文件的合计为 4.5 与 24), 再用 xlsx.view(output, { title: 'Formulas', selectable: 'row' }) 打开重算后的文件 (state: rows 3,
cols 4, visible). --wait-tap N 等待至多 N 秒, 等维护者点按 Pen 或 Book 行, 检查查看器给出的该行值显示计算后的合计 (Qty * Price); 之后以
finish 关闭查看器. 只强行停止插件 (强行停止宿主会清掉它的无障碍服务). 不点按屏幕, 不应答对话框. 输出每项 PASS /
FAIL / INFO 与关键数值, 最后是 RESULT PASS 或 RESULT FAIL (退出码 1). 设备目录在结束后删除, 除非给出 --keep.
"""

from __future__ import annotations

import argparse
import json
import re
import subprocess
import sys
import tempfile
import time
import uuid
from pathlib import Path

HOST = "org.autojs.autojs6"
PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
VIEWER = "ThreeTallySheetViewerActivity"
RUN_INTENT = f"{HOST}/org.autojs.autojs.external.open.RunIntentActivity"
REMOTE = "/sdcard/Download/tally-viewer-session-check"
PARTS = ("b8", "replace", "exit", "background", "formula")

SCRIPT = """
var OUT = "@@OUT@@", PART = "@@PART@@", WAIT_TAP = @@WAIT_TAP@@, DELAY = @@DELAY@@;
var r = { part: PART, steps: {}, events: [], visibleMs: {} };
function brief(e) {
    return { code: e && e.code !== undefined && e.code !== null ? String(e.code) : null, message: String((e && e.message) || e).slice(0, 200) };
}
function save(done) { files.write(OUT + (done ? "" : ".part"), JSON.stringify(r)); }
function finish() { save(true); }
function step(name, fn) {
    var t = Date.now();
    try { r.steps[name] = { ok: true, value: fn(), ms: Date.now() - t }; } catch (e) { r.steps[name] = { ok: false, error: brief(e), ms: Date.now() - t }; }
    save(false);
    return r.steps[name].ok;
}
function later(ms, fn) { setTimeout(function () { try { fn(); } catch (e) { r.error = brief(e); finish(); } }, ms); }
function stateOf(w) {
    var x = w.session.state();
    return { sheet: x.sheet, row: x.row, col: x.col, rows: x.rows, cols: x.cols, visible: x.visible, token: !!x.token };
}
var items = [{ name: 'Apple', total: 12.5 }, { name: 'Banana', total: 3 }];
var COLUMNS = [{ key: 'name', title: 'Name', width: 160 }, { key: 'total', align: 'right' }];
function open(title, rows, options) {
    var opened = Date.now();
    var session = xlsx.view(rows, options || { title: title, columns: COLUMNS, selectable: 'row' });
    session.on('select', function (e) {
        console.log('row', e.row, e.values);
        r.events.push({ type: 'select', title: title, sheet: e.sheet, row: e.row, col: e.col, values: e.values });
        save(false);
    });
    session.on('close', function (e) {
        console.log('closed');
        r.events.push({ type: 'close', title: title, reason: e && e.reason });
        save(false);
    });
    return { session: session, title: title, opened: opened };
}
function waitVisible(w, then) {
    var until = Date.now() + 15000;
    (function poll() {
        var x;
        try { x = w.session.state(); } catch (e) { r.steps['visible:' + w.title] = { ok: false, error: brief(e) }; finish(); return; }
        if (x && x.visible) { r.visibleMs[w.title] = Date.now() - w.opened; save(false); then(); return; }
        if (Date.now() >= until) { r.steps['visible:' + w.title] = { ok: false, error: { code: 'TIMEOUT', message: 'not visible within 15 s' } }; finish(); return; }
        later(200, poll);
    })();
}

if (PART === 'b8') {
    var s = null;
    if (step('view', function () { s = open('Orders', items); return null; })) {
        waitVisible(s, function () {
            step('state', function () { return stateOf(s); });
            step('update', function () { s.session.update(items.concat([{ name: 'Cherry', total: 7 }])); return null; });
            later(800, function () {
                step('updated', function () { return stateOf(s); });
                step('select', function () { s.session.select(3); return null; });
                later(800, function () {
                    step('selected', function () { return stateOf(s); });
                    var until = Date.now() + WAIT_TAP * 1000;
                    (function poll() {
                        var tapped = r.events.some(function (e) { return e.type === 'select'; });
                        if (!tapped && Date.now() < until) { later(250, poll); return; }
                        step('close', function () { s.session.close({ finish: true }); return null; });
                        later(1500, finish);
                    })();
                });
            });
        });
    } else finish();
} else if (PART === 'replace') {
    var a = null, b = null;
    if (step('first', function () { a = open('First', items); return null; })) {
        waitVisible(a, function () {
            step('second', function () { b = open('Second', [{ name: 'Kiwi', total: 1 }]); return null; });
            if (b) {
                waitVisible(b, function () {
                    step('firstState', function () { return stateOf(a); });
                    step('secondState', function () { return stateOf(b); });
                    step('close', function () { b.session.close({ finish: true }); return null; });
                    later(1500, finish);
                });
            } else {
                step('close', function () { a.session.close({ finish: true }); return null; });
                later(1500, finish);
            }
        });
    } else finish();
} else if (PART === 'exit') {
    var x = null;
    if (step('view', function () { x = open('Exit', items); return null; })) {
        waitVisible(x, function () {
            step('state', function () { return stateOf(x); });
            finish();
            later(300, function () { exit(); });
        });
    } else finish();
} else if (PART === 'formula') {
    var BASE = OUT.slice(0, -'.json'.length), SAVED = BASE + '-saved.xlsx', DEFERRED = BASE + '-deferred.xlsx', RECALCED = BASE + '-recalced.xlsx';
    var ROWS = [['Item', 'Qty', 'Price', 'Total'], ['Pen', 3, 1.5, { f: 'B2*C2' }], ['Book', 2, 12, { f: 'B3*C3' }]];
    var totals = function (path) { return xlsx.read(path, { range: 'D2:D3' }).map(function (row) { return row[0]; }); };
    step('writeEvaluated', function () { xlsx.write(SAVED, ROWS); return totals(SAVED); });
    step('writeDeferred', function () { xlsx.write(DEFERRED, ROWS, { evaluate: false }); return totals(DEFERRED); });
    step('recalc', function () { var x = xlsx.recalc(DEFERRED, { output: RECALCED }); return { path: x && String(x.path) === RECALCED, sizeBytes: x && x.sizeBytes, warnings: x && x.warnings ? x.warnings.length : null }; });
    step('recalculated', function () { return totals(RECALCED); });
    var f = null;
    if (step('view', function () { f = open('Formulas', RECALCED, { title: 'Formulas', selectable: 'row' }); return null; })) {
        waitVisible(f, function () {
            step('state', function () { return stateOf(f); });
            var until = Date.now() + WAIT_TAP * 1000;
            (function poll() {
                var tapped = r.events.some(function (e) { return e.type === 'select'; });
                if (!tapped && Date.now() < until) { later(250, poll); return; }
                step('close', function () { f.session.close({ finish: true }); return null; });
                later(1500, finish);
            })();
        });
    } else finish();
} else if (PART === 'background') {
    r.started = Date.now();
    later(DELAY, function () {
        step('view', function () { var v = open('Background', items); later(1500, function () { v.session.close({ finish: true }); }); return 'opened'; });
        later(2500, finish);
    });
}
"""

results: list[str] = []


def report(status: str, name: str, detail: str = "") -> None:
    results.append(status)
    print(f"{status} {name}" + (f": {detail}" if detail else ""), flush=True)


def adb(serial: str, *args: str, check: bool = False, timeout: int = 120) -> str:
    done = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8", errors="replace",
                          check=check, timeout=timeout)
    return (done.stdout + done.stderr).strip()


def launcher(serial: str) -> str:
    listed = adb(serial, "shell", "cmd", "package", "query-activities", "--brief", "-a", "android.intent.action.MAIN",
                 "-c", "android.intent.category.LAUNCHER", HOST)
    own = [line.strip() for line in listed.splitlines() if line.strip().startswith(HOST + "/") and "leakcanary" not in line]
    return own[0] if own else f"{HOST}/org.autojs.autojs.ui.splash.SplashActivity"


def version(serial: str, package: str) -> int | None:
    match = re.search(r"versionCode=(\d+)", adb(serial, "shell", "dumpsys", "package", package))
    return int(match.group(1)) if match else None


def push_text(serial: str, text: str, remote: str) -> None:
    local = Path(tempfile.gettempdir()) / f"tally-viewer-session-{uuid.uuid4().hex[:8]}.js"
    local.write_text(text, encoding="utf-8", newline=chr(10))
    try:
        adb(serial, "push", str(local), remote)
    finally:
        local.unlink(missing_ok=True)


def foreground(serial: str) -> None:
    adb(serial, "shell", "input", "keyevent", "KEYCODE_WAKEUP")
    adb(serial, "shell", "am", "start", "-n", launcher(serial))
    time.sleep(2)


def top_activity(serial: str) -> str:
    dump = adb(serial, "shell", "dumpsys", "activity", "activities")
    for key in ("topResumedActivity=", "mResumedActivity:", "mFocusedActivity:"):
        line = next((l for l in dump.splitlines() if key in l), None)
        if line:
            return line.split(key, 1)[1].strip()
    return ""


def run_part(serial: str, part: str, wait_tap: int, delay_ms: int, on_started=None) -> dict:
    out = f"{REMOTE}/{part}.json"
    script = f"{REMOTE}/{part}.js"
    adb(serial, "shell", "rm", "-f", out, out + ".part")
    body = SCRIPT
    for key, value in (("OUT", out), ("PART", part), ("WAIT_TAP", wait_tap), ("DELAY", delay_ms)):
        body = body.replace(f"@@{key}@@", str(value))
    push_text(serial, body, script)
    adb(serial, "shell", "am", "force-stop", PLUGIN)
    foreground(serial)
    adb(serial, "shell", "am", "start", "-a", "android.intent.action.VIEW", "-t", "application/x-javascript",
        "-d", f"file://{script}", "-n", RUN_INTENT)
    if on_started:
        on_started()
    deadline = time.time() + 60 + wait_tap
    while time.time() < deadline:
        raw = adb(serial, "shell", "cat", out)
        if raw.startswith("{"):
            return json.loads(raw)
        time.sleep(1)
    raw = adb(serial, "shell", "cat", out + ".part")
    answer = json.loads(raw) if raw.startswith("{") else {}
    answer["incomplete"] = True
    return answer


def code_of(entry: dict | None) -> str | None:
    return ((entry or {}).get("error") or {}).get("code")


def brief(entry: dict | None) -> str:
    if not entry:
        return "missing"
    if entry.get("ok"):
        return json.dumps(entry.get("value"), ensure_ascii=False)[:200]
    error = entry.get("error") or {}
    return f"rejected {error.get('code')}: {str(error.get('message'))[:160]}"


def check(name: str, condition: bool, detail: str) -> None:
    report("PASS" if condition else "FAIL", name, detail)


def value(answer: dict, step: str) -> dict:
    entry = answer.get("steps", {}).get(step) or {}
    return (entry.get("value") or {}) if entry.get("ok") else {}


def ended(answer: dict, part: str) -> bool:
    if answer.get("incomplete"):
        report("FAIL", f"{part}.script", "no final answer from the host script within the wait")
    if answer.get("error"):
        report("FAIL", f"{part}.script", json.dumps(answer["error"], ensure_ascii=False))
    for key, entry in answer.get("steps", {}).items():
        if key.startswith("visible:") and not entry.get("ok"):
            report("FAIL", f"{part}.{key}", brief(entry))
    return not answer.get("incomplete") and not answer.get("error")


def check_b8(serial: str, wait_tap: int) -> None:
    if wait_tap:
        print(f"INFO b8.tap: tap a data row of the 'Orders' viewer on the device within {wait_tap} s", flush=True)
    answer = run_part(serial, "b8", wait_tap, 0)
    ended(answer, "b8")
    check("b8.view", answer.get("steps", {}).get("view", {}).get("ok", False), brief(answer.get("steps", {}).get("view")))
    shown = value(answer, "state")
    check("b8.state", shown.get("rows") == 2 and shown.get("cols") == 2 and shown.get("visible") is True and shown.get("token") is True,
          f"{json.dumps(shown)}, visible after {answer.get('visibleMs', {}).get('Orders')} ms")
    check("b8.update", value(answer, "updated").get("rows") == 3, brief(answer.get("steps", {}).get("updated")))
    check("b8.select", value(answer, "selected").get("row") == 3, brief(answer.get("steps", {}).get("selected")))
    selects = [e for e in answer.get("events", []) if e.get("type") == "select"]
    if wait_tap:
        event = selects[0] if selects else None
        check("b8.tapEvent", bool(event) and isinstance(event.get("values"), list) and len(event["values"]) == 2 and event.get("row", 0) >= 1,
              json.dumps(event, ensure_ascii=False) if event else "no select event")
    else:
        check("b8.noSelectEvent", not selects, f"{len(selects)} select events without a tap (select(3) must not echo)")
    closes = [e.get("reason") for e in answer.get("events", []) if e.get("type") == "close"]
    check("b8.close", answer.get("steps", {}).get("close", {}).get("ok", False) and closes == ["finished"], f"close events {closes}")
    time.sleep(1)
    top = top_activity(serial)
    check("b8.viewerGone", VIEWER not in top, top[:120] or "no resumed activity")


def raw(answer: dict, step: str):
    entry = answer.get("steps", {}).get(step) or {}
    return entry.get("value") if entry.get("ok") else None


def check_formula(serial: str, wait_tap: int) -> None:
    if wait_tap:
        print(f"INFO formula.tap: tap the Pen or Book row of the 'Formulas' viewer on the device within {wait_tap} s", flush=True)
    answer = run_part(serial, "formula", wait_tap, 0)
    ended(answer, "formula")
    steps = answer.get("steps", {})
    check("formula.writeEvaluated", raw(answer, "writeEvaluated") == [4.5, 24], f"cached totals {brief(steps.get('writeEvaluated'))}")
    report("INFO", "formula.writeDeferred", f"cached totals before recalc {brief(steps.get('writeDeferred'))}")
    check("formula.recalc", bool(steps.get("recalc", {}).get("ok")), brief(steps.get("recalc")))
    check("formula.recalculated", raw(answer, "recalculated") == [4.5, 24], f"cached totals {brief(steps.get('recalculated'))}")
    shown = value(answer, "state")
    check("formula.view", shown.get("rows") == 3 and shown.get("cols") == 4 and shown.get("visible") is True,
          f"{json.dumps(shown)}, visible after {answer.get('visibleMs', {}).get('Formulas')} ms")
    selects = [e for e in answer.get("events", []) if e.get("type") == "select"]
    if wait_tap:
        event = selects[0] if selects else None
        values = (event or {}).get("values") or []
        computed = (len(values) == 4 and all(isinstance(v, (int, float)) for v in values[1:])
                    and abs(values[1] * values[2] - values[3]) < 1e-9 and values[3] in (4.5, 24))
        check("formula.tapShowsTotal", computed, json.dumps(event, ensure_ascii=False) if event else "no select event")
    closes = [e.get("reason") for e in answer.get("events", []) if e.get("type") == "close"]
    check("formula.close", bool(steps.get("close", {}).get("ok")) and closes == ["finished"], f"close events {closes}")


def check_replace(serial: str) -> None:
    answer = run_part(serial, "replace", 0, 0)
    ended(answer, "replace")
    steps = answer.get("steps", {})
    check("replace.first", steps.get("first", {}).get("ok", False) and "First" in answer.get("visibleMs", {}),
          f"visible after {answer.get('visibleMs', {}).get('First')} ms")
    second = steps.get("second")
    closes = [(e.get("title"), e.get("reason")) for e in answer.get("events", []) if e.get("type") == "close"]
    if second and second.get("ok"):
        first_state = steps.get("firstState") or {}
        ok = ("First", "replaced") in closes and value(answer, "secondState").get("rows") == 1 and code_of(first_state) == "SESSION_CLOSED"
        check("replace.second", ok, f"second shown after {answer.get('visibleMs', {}).get('Second')} ms, close events {closes}, "
                                    f"first state {brief(first_state)}")
    else:
        report("INFO", "replace.second", f"{brief(second)}; close events {closes}")
        check("replace.firstKept", ("First", "finished") in closes, f"close events {closes}")


def check_exit(serial: str) -> None:
    answer = run_part(serial, "exit", 0, 0)
    ended(answer, "exit")
    shown = value(answer, "state")
    check("exit.state", shown.get("rows") == 2 and shown.get("visible") is True, json.dumps(shown))
    time.sleep(3)
    top = top_activity(serial)
    check("exit.viewerStays", VIEWER in top, top[:120] or "no resumed activity")
    final = adb(serial, "shell", "cat", f"{REMOTE}/exit.json")
    closes = [e for e in (json.loads(final).get("events", []) if final.startswith("{") else []) if e.get("type") == "close"]
    check("exit.noCloseEvent", not closes, f"{len(closes)} close events")
    adb(serial, "shell", "am", "force-stop", PLUGIN)


def check_background(serial: str, delay_ms: int) -> None:
    def to_home() -> None:
        time.sleep(1.5)
        adb(serial, "shell", "am", "start", "-a", "android.intent.action.MAIN", "-c", "android.intent.category.HOME")

    answer = run_part(serial, "background", 0, delay_ms, on_started=to_home)
    ended(answer, "background")
    entry = answer.get("steps", {}).get("view")
    if code_of(entry) == "UI_REQUIRES_FOREGROUND":
        report("PASS", "background.view", brief(entry))
    elif entry and entry.get("ok"):
        report("INFO", "background.view", "the viewer started from the background (closed again with finish)")
    else:
        report("FAIL", "background.view", brief(entry))
    adb(serial, "shell", "am", "force-stop", PLUGIN)


def main() -> int:
    parser = argparse.ArgumentParser()
    parser.add_argument("-s", "--serial", required=True)
    parser.add_argument("--parts", default=",".join(PARTS))
    parser.add_argument("--wait-tap", type=int, default=0)
    parser.add_argument("--background-delay-ms", type=int, default=6000)
    parser.add_argument("--grant-storage", action="store_true")
    parser.add_argument("--keep", action="store_true")
    args = parser.parse_args()
    parts = [p.strip() for p in args.parts.split(",") if p.strip()]
    unknown = [p for p in parts if p not in PARTS]
    if unknown:
        parser.error(f"unknown parts {unknown}")
    serial = args.serial
    sdk = adb(serial, "shell", "getprop", "ro.build.version.sdk")
    report("INFO", "device", f"{adb(serial, 'shell', 'getprop', 'ro.product.model')} API {sdk}, host {version(serial, HOST)}, "
                             f"plugin {version(serial, PLUGIN)}")
    if version(serial, HOST) is None or version(serial, PLUGIN) is None:
        report("FAIL", "installed", "the host and 3-Tally Sheet must both be installed")
        print("RESULT FAIL")
        return 1
    if args.grant_storage:
        adb(serial, "shell", "appops", "set", HOST, "MANAGE_EXTERNAL_STORAGE", "allow")
    adb(serial, "shell", "mkdir", "-p", REMOTE)
    try:
        for part in parts:
            if part == "b8":
                check_b8(serial, args.wait_tap)
            elif part == "replace":
                check_replace(serial)
            elif part == "exit":
                check_exit(serial)
            elif part == "background":
                check_background(serial, args.background_delay_ms)
            elif part == "formula":
                check_formula(serial, args.wait_tap)
    finally:
        if not args.keep:
            adb(serial, "shell", "rm", "-rf", REMOTE)
    failed = "FAIL" in results
    print("RESULT " + ("FAIL" if failed else "PASS"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
