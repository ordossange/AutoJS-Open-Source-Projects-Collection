"""Runs the samples of samples/ on a device and checks their results (3-Tally Sheet roadmap P5.3, P13.3).

Usage: py -3.12 -I .python/device_samples_run.py -s SERIAL [--only NAME,...] [--view] [--keep] [--timeout SECONDS]

1. The host (with the xlsx module, 6.8.1 or later) and 3-Tally Sheet must already be installed, enabled and allowed to
   read and write shared storage. The tool installs nothing and answers no dialog.
2. The samples go to /sdcard/Documents/3-Tally Sheet/runner/. Every sample runs through a small wrapper that passes it
   an output file (engines.execScriptFile arguments) and its JSON summary is checked. The samples make their own
   input data, so there are no fixtures and no second pass. Before each run the host is brought to the foreground
   (force-stop, then its launcher activity); a run that prints nothing within 45 seconds is started once more.
3. xlsx-view.js only runs with --view (it opens the viewer window and closes it after 6 seconds).
4. The pushed samples and every output (.../samples/, which the samples write by default) are removed afterwards
   unless --keep is given; /sdcard/Documents/3-Tally Sheet/ itself is removed only when it is empty and did not exist
   before. A .../samples/ that existed before is left alone and the run stops.
Every check prints one line "PASS|FAIL|SKIP <name> <key values>"; the exit code is 1 when a check failed.

zh-CN: 在设备上运行 samples/ 中的样例并检查结果 (3-Tally Sheet 路线图 P5.3, P13.3). 1. 宿主 (带 xlsx 模块, 6.8.1 或以上) 与 3-Tally Sheet 须已安装,
启用并有共享存储读写权限. 本工具不安装任何东西, 也不应答任何对话框. 2. 样例推到 /sdcard/Documents/3-Tally Sheet/runner/. 每个样例经一个小包装
脚本运行, 包装脚本传给它输出文件 (engines.execScriptFile 的 arguments), 然后检查其 JSON 摘要. 样例自己生成输入数据, 所以没有样例文档, 也没有
第二轮. 每次运行前先把宿主切到前台 (force-stop 后启动其启动器活动), 45 秒内没有任何输出时再启动一次. 3. xlsx-view.js 只在给出 --view 时运行
(会打开查看器窗口, 6 秒后关闭). 4. 结束后删除推送的样例与全部产物 (样例默认写到 .../samples/), 给出 --keep 时保留; /sdcard/Documents/3-Tally Sheet/
本身只在为空且原先不存在时删除. 原先就有 .../samples/ 时不动它并停止运行. 每项检查输出一行 "PASS|FAIL|SKIP <名称> <关键数值>"; 有检查失败时
退出码为 1.
"""
import argparse
import json
import re
import shlex
import subprocess
import sys
import time
from pathlib import Path

HOST = "org.autojs.autojs6"
RUN_ACTIVITY = f"{HOST}/org.autojs.autojs.external.open.RunIntentActivity"
PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
BASE = "/sdcard/Documents/3-Tally Sheet"
RUNNER = f"{BASE}/runner"
OUTPUTS = f"{BASE}/samples"
REPO = Path(__file__).resolve().parents[1]
NAMES = ("read-write", "workbook", "stream", "styles-rules", "formula", "csv-encoding", "encrypt", "tools",
         "fill", "fill-report", "render", "render-pages", "chart", "chart-writer", "ods", "view")
# The amounts of xlsx-stream.js: order i has (i * 37 % 10000) / 100. zh-CN: 流式样例的金额.
STREAM_ROWS = 50000
STREAM_SUM = round(sum((i * 37 % 10000) / 100 for i in range(1, STREAM_ROWS + 1)), 2)
FRUITS = ["名称", "数量", "单价", "产地"]


def adb(serial, *args, check=True, timeout=300):
    result = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8",
                            errors="replace", timeout=timeout)
    if check and result.returncode != 0:
        raise RuntimeError(f"adb {' '.join(args[:3])} failed: {(result.stderr or result.stdout).strip()[:300]}")
    return result.stdout.strip()


def shell(serial, command, check=False, timeout=120):
    return adb(serial, "shell", command, check=check, timeout=timeout)


def quote(path):
    return shlex.quote(path)


def version(serial, package):
    match = re.search(r"versionCode=(\d+)", shell(serial, f"dumpsys package {package}"))
    return int(match.group(1)) if match else None


def exists(serial, path):
    return shell(serial, f"[ -e {quote(path)} ] && echo yes || echo no") == "yes"


def push_text(serial, text, remote, scratch):
    scratch.write_text(text, encoding="utf-8", newline="\n")
    adb(serial, "push", str(scratch), remote)
    scratch.unlink()


def front(serial):
    shell(serial, f"am force-stop {HOST}")
    # A debug host also has the LeakCanary launcher activity. zh-CN: debug 宿主还有 LeakCanary 的启动器活动.
    found = shell(serial, f"cmd package query-activities --brief -a android.intent.action.MAIN -c android.intent.category.LAUNCHER {HOST}")
    activity = next((line.strip() for line in found.splitlines() if line.strip().startswith(HOST + "/") and "leakcanary" not in line), None)
    if activity is None:
        raise RuntimeError("the launcher activity of the host was not found")
    shell(serial, f"am start -f 0x10008000 -n {activity}")
    # A run intent sent while the splash screen is still up can be lost: wait for the main activity.
    # zh-CN: 启动页还在时发出的运行意图可能丢失: 等主活动进入 RESUMED.
    deadline = time.time() + 40
    while time.time() < deadline:
        if f"{HOST}/org.autojs.autojs.ui.main.MainActivity" in shell(serial, "dumpsys activity activities | grep topResumedActivity"):
            break
        time.sleep(1)
    time.sleep(3)


def run_script(serial, path):
    out = shell(serial, f"am start -n {RUN_ACTIVITY} -e path {quote(path)}")
    if "Error" in out:
        raise RuntimeError(out[:300])


def console_lines(serial, level="I"):
    lines = shell(serial, f"logcat -d -v raw -s GlobalConsole:{level}", timeout=60).splitlines()
    return [re.sub(r"^\d\d:\d\d:\d\d\.\d{3}/[A-Z]: ", "", line) for line in lines if line.strip()]


def console_errors(serial):
    return [line[:200] for line in console_lines(serial, "E")][-6:]


def started(serial, output, timeout=45):
    """Answers whether the sample printed anything or wrote its output in time. zh-CN: 样例是否按时开始输出."""
    deadline = time.time() + timeout
    while time.time() < deadline:
        if console_lines(serial, "D") or (output and exists(serial, output)):
            return True
        time.sleep(3)
    return False


def launch(serial, path, output):
    """Brings the host to the front and runs path; retries once when nothing starts. zh-CN: 切前台后运行, 没有开始时重试一次."""
    for attempt in (1, 2):
        adb(serial, "logcat", "-c", check=False)
        front(serial)
        run_script(serial, path)
        if started(serial, output):
            return
        print(f"INFO {path.rsplit('/', 1)[-1]} printed nothing within 45 s (attempt {attempt})", flush=True)


def wait_file(serial, path, timeout):
    deadline = time.time() + timeout
    while time.time() < deadline:
        if exists(serial, path):
            time.sleep(1)
            return shell(serial, f"cat {quote(path)}")
        time.sleep(2)
    return None


class Checks:
    def __init__(self):
        self.failed = 0

    def report(self, verdict, name, detail=""):
        if verdict == "FAIL":
            self.failed += 1
        print(f"{verdict} {name} {detail}".rstrip(), flush=True)

    def judge(self, name, summary, conditions, detail):
        if summary is None:
            self.report("FAIL", name, "no summary within the timeout")
            return
        errors = summary.get("errors") or []
        broken = [label for label, ok in conditions if not ok]
        if errors or broken:
            self.report("FAIL", name, f"errors={errors} failed={broken} {detail}")
        else:
            self.report("PASS", name, detail)


def dump(value):
    return json.dumps(value, ensure_ascii=False, separators=(",", ":"))


def run_sample(serial, name, args, scratch, extra=None):
    """Runs samples/xlsx-<name>.js through a wrapper; answers its summary or None. zh-CN: 经包装脚本运行样例, 返回摘要或 None."""
    sample = f"{RUNNER}/xlsx-{name}.js"
    output = f"{RUNNER}/summary-{name}.json"
    arguments = {"output": output, **(extra or {})}
    wrapper = f"engines.execScriptFile({json.dumps(sample)}, {{ arguments: {json.dumps(arguments)} }});\n"
    push_text(serial, wrapper, f"{RUNNER}/run-{name}.js", scratch / f"run-{name}.js")
    shell(serial, f"rm -f {quote(output)}")
    launch(serial, f"{RUNNER}/run-{name}.js", output)
    text = wait_file(serial, output, args.timeout)
    if text is None:
        for line in console_errors(serial):
            print(f"INFO console {line}")
        return None
    return json.loads(text)


def conditions_of(name, s):
    """Answers (conditions, detail) for the summary s of a sample. zh-CN: 返回样例摘要的检查条件与关键数值."""
    g = lambda key: s.get(key) or {}
    if name == "read-write":
        write, info, read, append, codes = g("write"), g("info"), g("read"), g("append"), g("codes")
        conditions = [
            ("write", write.get("rows") == 4 and write.get("cols") == 4 and write.get("sheets") == ["水果", "备注"]
             and write.get("objects") == ["name", "qty"]),
            ("info", info.get("format") == "xlsx" and info.get("names") == ["水果", "备注"]),
            ("read", read.get("rows") == 4 and (read.get("first") or {}).get("名称") == "苹果"
             and read.get("range") == [["苹果", 3], ["香蕉", 12]] and read.get("fromTo") == ["香蕉", "樱桃"] and read.get("limit") == 2),
            ("cells", read.get("cell") == {"t": "n", "v": 1.5, "ref": "C2"} and read.get("formatted") == "1.5"),
            ("sheets", read.get("bySheet") == ["来源", "样例"] and read.get("readAll") == ["水果", "备注"]),
            ("append", append.get("rows") == 5 and append.get("missing") == "FILE_NOT_FOUND" and append.get("log") == 3),
            ("codes", codes == {"missingFile": "FILE_NOT_FOUND", "missingSheet": "SHEET_NOT_FOUND", "badOption": "INVALID_ARGUMENT"}),
        ]
        detail = (f"rows={read.get('rows')} cell={dump(read.get('cell'))} formatted={read.get('formatted')} "
                  f"append={append.get('rows')}/{append.get('missing')}/{append.get('log')} codes={dump(codes)}")
    elif name == "workbook":
        create, opened, after, closed = g("create"), g("open"), g("after"), g("closed")
        conditions = [
            ("create", create.get("sheets") == ["汇总", "库存", "库存备份"] and create.get("order") == ["香蕉", "梨", "樱桃", "葡萄", "苹果"]),
            ("hidden", s.get("hidden") == ["库存备份"]),
            ("open", opened.get("found") == ["A2"] and opened.get("first") == [["品种数", 5]]),
            ("after", after.get("rows") == 4 and after.get("banana") == 20),
            ("closed", closed.get("code") == "SESSION_CLOSED"),
        ]
        detail = (f"sheets={dump(create.get('sheets'))} order={dump(create.get('order'))} dimension={create.get('dimension')} "
                  f"hidden={dump(s.get('hidden'))} after={after.get('rows')}/{after.get('banana')} closed={closed.get('code')}")
    elif name == "stream":
        writer, stream, asynchronous = g("writer"), g("stream"), g("async")
        first = stream.get("first") or {}
        conditions = [
            ("writer", writer.get("sheets") == [f"订单:{STREAM_ROWS + 1}", "说明:2"] and s.get("abort") is False),
            ("eachRow", stream.get("mode") == "stream" and stream.get("count") in (STREAM_ROWS, STREAM_ROWS + 1)
             and stream.get("batches") in (STREAM_ROWS // 1000, STREAM_ROWS // 1000 + 1) and abs((stream.get("sum") or 0) - STREAM_SUM) < 0.01),
            ("stop", first.get("编号") == 1081 and first.get("金额") == 99.97 and 0 < (stream.get("scanned") or 0) < STREAM_ROWS),
            ("readOnly", stream.get("readOnly") == "READ_ONLY"),
            ("async", asynchronous.get("rows") == 20001 and asynchronous.get("last") == 100 and asynchronous.get("seen") in (20000, 20001)
             and bool(asynchronous.get("stages"))),
            ("cancel", s.get("cancel") in ("CANCELLED", "finished")),
        ]
        detail = (f"writer={dump(writer.get('sheets'))} {writer.get('ms')}ms {writer.get('sizeBytes')}B; "
                  f"eachRow count={stream.get('count')} batches={stream.get('batches')} sum={stream.get('sum')} scanned={stream.get('scanned')} "
                  f"{stream.get('ms')}ms; async={asynchronous.get('rows')}/{dump(asynchronous.get('stages'))}/{asynchronous.get('seen')} "
                  f"cancel={s.get('cancel')}")
    elif name == "styles-rules":
        write, rules, xls = g("write"), g("rules"), g("xls")
        header, price, total = write.get("header") or {}, write.get("price") or {}, rules.get("total") or {}
        conditions = [
            ("write", write.get("warnings") == [] and (header.get("style") or 0) > 0 and (price.get("style") or 0) > 0
             and header.get("style") != price.get("style") and price.get("text") == "1.50" and "F1:G1" in (write.get("merges") or [])),
            ("formats", sorted(rules.get("formats") or []) == sorted(["cellIs", "expression", "duplicateValues", "top10", "dataBar", "colorScale"])),
            ("validations", rules.get("validations") == 3 and rules.get("removed") == 1),
            ("merges", "C7:D7" in (rules.get("merges") or []) and (total.get("style") or 0) > 0),
            ("xls", xls.get("formats") == 1 and xls.get("dataBar") not in (None, "OK")),
        ]
        detail = (f"header={dump(header)} price={dump(price)} total={dump(total)} formats={dump(rules.get('formats'))} validations={rules.get('validations')} "
                  f"removed={rules.get('removed')} merges={dump(rules.get('merges'))} xls={xls.get('formats')}/{xls.get('dataBar')}")
    elif name == "formula":
        evaluate, option, recalc, edit = g("evaluate"), g("formulasOption"), g("recalc"), g("edit")
        conditions = [
            ("evaluate", evaluate.get("totals") == [4.5, 24, 28.5] and evaluate.get("formula") == "SUM(D2:D3)"),
            ("formulas", option.get("asText") == "=A1+B1" and option.get("asFormula") == 3),
            ("recalc", recalc.get("totals") == [4.5, 24, 28.5]),
            ("edit", edit.get("afterRecalc") == 15 and edit.get("total") == 45),
            ("bad", s.get("bad") in ("FORMULA_ERROR", "INVALID_ARGUMENT")),
        ]
        detail = (f"totals={dump(evaluate.get('totals'))} formula={evaluate.get('formula')} option={dump(option)} "
                  f"recalc={dump(recalc.get('totals'))} edit={edit.get('afterRecalc')}/{edit.get('total')} bad={s.get('bad')}")
    elif name == "csv-encoding":
        sniff, read, parse, convert = g("sniff"), g("read"), g("parse"), g("convert")
        utf8, gb = sniff.get("utf8") or {}, sniff.get("gb18030") or {}
        conditions = [
            ("sniff", utf8.get("hasBom") is True and "GB" in str(gb.get("encoding")).upper() and sniff.get("semicolon") == ";"
             and sniff.get("tsv") == "tsv"),
            ("read", read.get("utf8") == "樱桃 (大)" and read.get("gb18030") == "樱桃 (大)" and read.get("semicolon") == ["苹果", 3, "TRUE"]),
            ("parse", parse.get("byDefault") == ["苹果", 3, "TRUE"] and parse.get("noNumbers") == ["苹果", "3", "TRUE"]
             and parse.get("booleans") == ["苹果", 3, True]),
            ("convert", convert.get("format") == "xlsx" and convert.get("first") == ["苹果", 3, "TRUE"] and convert.get("gbk") == "香蕉"),
        ]
        detail = (f"utf8={utf8.get('encoding')}/bom={utf8.get('hasBom')}/{utf8.get('bytes')}B gb={gb.get('encoding')}/{gb.get('confidence')}/"
                  f"{gb.get('bytes')}B delimiter={sniff.get('semicolon')} parse={dump(parse)} convert={dump(convert)}")
    elif name == "encrypt":
        encrypt, opened, decrypt, save = g("encrypt"), g("open"), g("decrypt"), g("save")
        conditions = [
            ("encrypt", encrypt.get("encrypted") is True and encrypt.get("written") is True
             and encrypt.get("noPassword") == "INVALID_ARGUMENT" and encrypt.get("csv") == "INVALID_ARGUMENT"),
            ("open", opened.get("withoutPassword") == "PASSWORD_REQUIRED" and opened.get("wrongPassword") == "WRONG_PASSWORD"
             and opened.get("rows") == [["姓名", "工资"], ["张三", 8000], ["李四", 9500]]),
            ("decrypt", decrypt.get("encrypted") is False and decrypt.get("rows") == 3),
            ("save", save.get("kept") == "PASSWORD_REQUIRED" and save.get("changed") == "OK" and save.get("removed") == ["张三", 8800]),
        ]
        detail = (f"encrypt={dump(encrypt)} open={opened.get('withoutPassword')}/{opened.get('wrongPassword')} "
                  f"decrypt={decrypt.get('encrypted')} save={save.get('kept')}/{save.get('changed')}/{dump(save.get('removed'))}")
    elif name == "tools":
        convert, merge, split, dedupe, merge_async = g("convert"), g("merge"), g("split"), g("dedupe"), g("mergeAsync")
        conditions = [
            ("convert", convert == {"xls": "xls", "csv": "csv", "back": 6}),
            ("merge", merge.get("sheets") == ["水果", "水果 (2)", "新到"] and merge.get("rows") == 8 and merge.get("locked") is True),
            ("split", split.get("bySheet") == 2 and split.get("byRows") == ["part-1.xlsx", "part-2.xlsx", "part-3.xlsx"]
             and split.get("header") == FRUITS and len(split.get("byColumn") or []) == 3),
            ("dedupe", dedupe.get("removed") == [1, 1, 0] and dedupe.get("first") == ["名称", "苹果", "香蕉", "樱桃", "芒果"]
             and dedupe.get("last") == ["名称", "香蕉", "樱桃", "芒果", "苹果"]),
            ("mergeAsync", merge_async.get("rows") == 13 and bool(merge_async.get("stages"))),
        ]
        detail = (f"convert={dump(convert)} merge={dump(merge.get('sheets'))}/{merge.get('rows')}/{merge.get('locked')} "
                  f"split={split.get('bySheet')}/{dump(split.get('byRows'))}/{dump(split.get('byColumn'))} "
                  f"dedupe={dump(dedupe.get('removed'))} async={merge_async.get('rows')}/{dump(merge_async.get('stages'))}")
    elif name == "fill":
        fill, missing, asynchronous = g("fill"), g("missing"), g("async")
        conditions = [
            ("fill", fill.get("format") == "xlsx" and fill.get("sheets") == ["发票"] and fill.get("title") == "发票 INV-2026-001"
             and fill.get("line") == "开票日期 2026-11-20, 客户 星河商贸" and fill.get("urgent") is True),
            ("items", fill.get("items") == ["钢笔", "笔记本", "墨水"] and fill.get("total") == 127.5 and fill.get("tax") == 12.75
             and fill.get("warnings") == []),
            ("missing", "TEMPLATE_MISSING_VALUE" in (missing.get("blank") or []) and "{{customer.name}}" in str(missing.get("keepLine"))
             and missing.get("error") == "INVALID_ARGUMENT"),
            ("syntax", s.get("syntax") == "INVALID_ARGUMENT"),
            ("async", asynchronous.get("format") == "xls" and asynchronous.get("rows") == 206 and asynchronous.get("total") == 1200
             and bool(asynchronous.get("stages"))),
        ]
        detail = (f"title={fill.get('title')} line={fill.get('line')} items={dump(fill.get('items'))} total={fill.get('total')}/{fill.get('tax')} "
                  f"warnings={dump(fill.get('warnings'))} missing={dump(missing)} syntax={s.get('syntax')} async={dump(asynchronous)}")
    elif name == "fill-report":
        orders, cross, payslips, ods = g("orders"), g("cross"), s.get("payslips") or [], g("ods")
        conditions = [
            ("orders", orders.get("labels") == ["订单汇总", "订单 A-01", "备注: 礼品包装", "钢笔", "墨水", "小计", "订单 A-02", "笔记本", "小计", "总计"]
             and orders.get("total") == 10),
            ("cross", cross.get("header") == ["产品", "1 月", "2 月", "3 月", "合计"] and cross.get("rows") == 5 and cross.get("grand") == 153),
            ("payslips", payslips == [{"sheet": "工资条 张三", "status": "已发放", "net": 9200}, {"sheet": "工资条 李四", "status": "待发放", "net": 9500}]),
            ("ods", ods.get("format") == "ods" and ods.get("sheets") == ["工资条 张三", "工资条 李四"]),
        ]
        detail = (f"orders={dump(orders)} cross={dump(cross)} payslips={dump(payslips)} ods={dump(ods)}")
    elif name == "render":
        file, used, rows, workbook, image = g("file"), g("used"), g("rows"), g("workbook"), g("image")
        positive = lambda r: (r.get("width") or 0) > 0 and (r.get("height") or 0) > 0 and (r.get("sizeBytes", 1) or 0) > 0
        conditions = [
            ("file", file.get("format") == "png" and file.get("range") == "A1:D6" and positive(file)),
            ("used", used.get("range") == "A1:D7" and positive(used)),
            ("rows", rows.get("format") == "jpg" and positive(rows) and (rows.get("width") or 0) >= 250),
            ("workbook", workbook.get("format") == "webp" and positive(workbook) and workbook.get("unsaved") == 5900),
            ("image", positive(image)),
        ]
        detail = f"file={dump(file)} used={used.get('range')} rows={dump(rows)} workbook={dump(workbook)} image={dump(image)}"
    elif name == "render-pages":
        by_rows, by_height, asynchronous, fit = g("byRows"), g("byHeight"), g("async"), g("fit")
        conditions = [
            ("single", s.get("single") == "LIMIT_EXCEEDED"),
            # The scale of the error (maxScale, Q228 (a); parsed from the message on an older host) draws the table as one image.
            ("fit", 0.25 <= (fit.get("scale") or 0) < 1 and 0 < (fit.get("width") or 0) <= 16384 and 0 < (fit.get("height") or 0) <= 16384
             and (fit.get("width") or 0) * (fit.get("height") or 0) <= 16_000_000),
            ("byRows", by_rows.get("count") in (10, 11) and (by_rows.get("files") or [""])[0] == "ledger-1.png"
             and (by_rows.get("ranges") or [""])[0].startswith("A1:D")),
            ("byHeight", (by_height.get("count") or 0) >= 2 and 0 < (by_height.get("maxHeight") or 0) <= 1200),
            ("async", (asynchronous.get("pages") or 0) >= 1 and asynchronous.get("last") == 100),
        ]
        detail = (f"single={s.get('single')} fit={dump(fit)} byRows={by_rows.get('count')}/{dump((by_rows.get('ranges') or [])[:3])}/{by_rows.get('maxWidth')}x{by_rows.get('maxHeight')} "
                  f"byHeight={by_height.get('count')}/{by_height.get('maxHeight')} async={dump(asynchronous)}")
    elif name == "chart":
        added, saved = g("added"), s.get("saved") or []
        types = lambda charts: [c.get("type") for c in charts]
        conditions = [
            ("added", (added.get("column") or {}).get("index") == 1 and (added.get("pie") or {}).get("index") == 3
             and types(added.get("list") or []) == ["column", "line", "pie", "scatter"]),
            ("saved", types(saved) == ["column", "line", "scatter"] and saved[0].get("title") == "销售额与目标 (堆积)"
             and len(s.get("firstSeries") or []) == 2 and s.get("anchor") == "F2:M18"),
            ("csv", s.get("csv") == "UNSUPPORTED"),
        ]
        detail = f"added={dump(added.get('list'))} saved={dump(saved)} series={dump(s.get('firstSeries'))} anchor={s.get('anchor')} csv={s.get('csv')}"
    elif name == "chart-writer":
        writer, charts, render, ods = g("writer"), s.get("charts") or [], g("render"), s.get("ods") or []
        conditions = [
            ("writer", writer.get("sheets") == ["访问量:31", "渠道:4"] and [writer.get(k) for k in ("line", "bar", "doughnut")] == [1, 1, 2]),
            ("charts", [(x.get("sheet"), [c.get("type") for c in x.get("charts") or []]) for x in charts]
             == [("访问量", ["line"]), ("渠道", ["bar", "doughnut"])]),
            ("render", (render.get("width") or 0) > 0 and (render.get("height") or 0) > 0),
            ("ods", [(c.get("type"), c.get("title"), c.get("series")) for c in ods] == [("radar", "能力对比", 2)]),
        ]
        detail = f"writer={dump(writer)} charts={dump(charts)} render={dump(render)} ods={dump(ods)} odsWarnings={dump(s.get('odsWarnings'))}"
    elif name == "ods":
        write, edit, encrypted = g("write"), g("edit"), g("encrypted")
        conditions = [
            ("write", write.get("format") == "ods" and write.get("names") == ["商品", "汇总"] and write.get("first") == "钢笔"
             and write.get("date") is True and abs((write.get("average") or 0) - 15.1667) < 0.001),
            ("edit", edit.get("format") == "ods" and edit.get("rows") == 6),
            ("lossy", bool(s.get("lossy"))),
            ("encrypted", encrypted.get("noPassword") == "PASSWORD_REQUIRED" and encrypted.get("wrongPassword") == "WRONG_PASSWORD"
             and encrypted.get("back") == ["A", 100]),
            ("stream", s.get("stream") == ["钢笔", "笔记本", "墨水", "橡皮"] and s.get("writer") == "UNSUPPORTED"),
        ]
        detail = (f"write={dump(write)} edit={dump(edit)} lossy={dump(s.get('lossy'))} encrypted={dump(encrypted)} "
                  f"stream={dump(s.get('stream'))} writer={s.get('writer')}")
    else:  # view
        state = g("state")
        conditions = [("reason", s.get("reason") == "finished"),
                      ("state", state.get("rows") == 4 and state.get("cols") == 3 and state.get("row") == 4 and state.get("visible") is True)]
        detail = f"reason={s.get('reason')} state={dump(state)} selected={dump(s.get('selected'))}"
    return conditions, detail


def check_sample(serial, checks, name, args, scratch):
    s = run_sample(serial, name, args, scratch, {"autoCloseMs": 6000} if name == "view" else None)
    if s is None:
        checks.judge(name, None, [], "")
        return
    conditions, detail = conditions_of(name, s)
    checks.judge(name, s, conditions, detail)


def main():
    # Redirected output stays UTF-8 on Windows. zh-CN: 重定向输出在 Windows 上也保持 UTF-8.
    for stream in (sys.stdout, sys.stderr):
        if hasattr(stream, "reconfigure"):
            stream.reconfigure(encoding="utf-8", errors="replace")
    parser = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    parser.add_argument("-s", "--serial", required=True)
    parser.add_argument("--only", help="comma-separated names: " + ", ".join(NAMES))
    parser.add_argument("--view", action="store_true", help="also run xlsx-view.js (opens the viewer window)")
    parser.add_argument("--keep", action="store_true", help="keep the pushed files and every output")
    parser.add_argument("--timeout", type=int, default=300, help="seconds per sample")
    args = parser.parse_args()
    serial = args.serial
    wanted = [name for name in NAMES if name in set(args.only.split(","))] if args.only else list(NAMES)
    if not args.view and not args.only and "view" in wanted:
        wanted.remove("view")
        print("SKIP view needs --view (opens the viewer window)")
    scratch = REPO / "build" / "device-samples" / re.sub(r"[^A-Za-z0-9._-]", "_", serial)
    scratch.mkdir(parents=True, exist_ok=True)

    sdk = int(shell(serial, "getprop ro.build.version.sdk") or 0)
    host, plugin = version(serial, HOST), version(serial, PLUGIN)
    print(f"INFO device={shell(serial, 'getprop ro.product.model')} sdk={sdk} host={host} plugin={plugin}")
    if host is None or plugin is None:
        print("FAIL host or plugin not installed")
        return 1
    if exists(serial, OUTPUTS):
        print(f"FAIL {OUTPUTS} exists already; move it away first")
        return 1
    base_existed = exists(serial, BASE)
    shell(serial, f"rm -rf {quote(RUNNER)}; mkdir -p {quote(RUNNER)}")
    for name in wanted:
        adb(serial, "push", str(REPO / "samples" / f"xlsx-{name}.js"), f"{RUNNER}/xlsx-{name}.js")
    checks = Checks()
    try:
        for name in wanted:
            check_sample(serial, checks, name, args, scratch)
    finally:
        if not args.keep:
            shell(serial, f"rm -rf {quote(RUNNER)} {quote(OUTPUTS)}")
            if not base_existed:
                shell(serial, f"rmdir {quote(BASE)} 2>/dev/null")
        for leftover in scratch.glob("*"):
            leftover.unlink()
        scratch.rmdir()
    print("PASS run" if checks.failed == 0 else f"FAIL run ({checks.failed} failed)")
    return 0 if checks.failed == 0 else 1


if __name__ == "__main__":
    sys.exit(main())
