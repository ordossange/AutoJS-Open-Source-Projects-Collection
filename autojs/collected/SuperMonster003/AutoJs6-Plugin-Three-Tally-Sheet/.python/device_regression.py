# -*- coding: utf-8 -*-
"""Runs scripts/device-regression.js on a device and samples the plugin's memory (roadmap P2.9, appendix B, appendix F).

Usage:
  py -3.12 -I .python/device_regression.py -s SERIAL [--parts read,stream,write,formula,rules,csv,crypto,tools,progress,viewer,perf,
                                                    ods,fill,chart,render,perf11]
                                           [--rows 100000] [--cols 10] [--csv-rows 1000000] [--styled 10000]
                                           [--ods-rows 20000] [--fill-items 10000]
                                           [--grant-storage] [--keep] [--no-replace] [--wait SECONDS] [--gzip-push]

Preconditions: the host (new enough for the plugin's requiresHostVersion and carrying the plugin's signing certificate)
and 3-Tally Sheet are installed; this script installs nothing. The host runs the regression script through
RunIntentActivity from /sdcard/Download/tally-regression and writes the verdicts there as JSON, so it needs all files
access: --grant-storage sets the app op MANAGE_EXTERNAL_STORAGE of the host to allow (meant for a read-only AVD, where
nothing persists). A device behind a remote adb server is reached with the environment variable ADB_SERVER_SOCKET;
--gzip-push pushes the big csv compressed (about a tenth) and expands it on the device.

The script checks every method of appendix B (read, stream, write and styles, formulas, rules, csv, encryption, the
conversion tools, progress and cancellation, the viewer session) and, with the part perf, measures the baselines of
appendix F: the first XSSF open (the plugin is force-stopped before the run, so the first call includes binding and
class loading), the SXSSF write of --rows x --cols, its full load and stream read, the stream read of a csv of
--csv-rows x 10 (about 100 MB; generated here and pushed) and the write of --styled styled cells. While the script runs,
this runner samples `dumpsys meminfo` of the plugin about every 2 s and reports the peak PSS and Java heap of every perf
step; it also reports the plugin's largeHeap flag and the heap limits, and any am_anr / am_crash of the plugin or the
host during the run.

1.1.0 (roadmap P13.4) adds the parts ods (write and read, the object layer, ODS_LOSSY, streaming, encryption including the
three LibreOffice encryptions, the office fixtures, createWriter refused), fill (the templates xlsx, xlsm, xls and ods,
cross formats, missing values and errors, fillAsync; the xlsm template is generated here, the plugin cannot create
xlsm), chart (the four sheet methods on xlsx and ods, writer.addChart, the Excel / LibreOffice fixtures with the
unsupported types kept, errors), render (a file, rows and an open workbook with unsaved changes; png / jpg / webp, the
Image result, pages, LIMIT_EXCEEDED with its scale hint, renderImageAsync) and perf11, the baselines of 1.1.0: an ods of
--ods-rows x 10 cells written, read and streamed, a fill of --fill-items items and a render of about 4000 x 4000 pixels.
The memory peaks are reported for every perf and perf11 step.

Nothing taps the screen or answers a dialog; the viewer part needs the device unlocked with AutoJs6 in front (the
runner brings it to the front). Output: PASS / FAIL / INFO per check with the key values, then RESULT PASS or RESULT
FAIL (exit code 1). The device directory is removed afterwards unless --keep is given.

zh-CN: 在设备上运行 scripts/device-regression.js 并采样插件内存 (路线图 P2.9, 附录 B, 附录 F). 前提: 宿主 (版本满足插件的 requiresHostVersion
且带插件的签名证书) 与 3-Tally Sheet 都已安装, 本脚本不安装任何包. 宿主经 RunIntentActivity 从 /sdcard/Download/tally-regression 运行回归脚本,
结论以 JSON 写在同一目录, 因此需要所有文件访问权限: --grant-storage 把宿主的 MANAGE_EXTERNAL_STORAGE 应用操作设为 allow (用于只读 AVD, 不留状态).
经远程 adb 服务器连接的设备用环境变量 ADB_SERVER_SOCKET, --gzip-push 把大 csv 压缩后推送 (约十分之一) 并在设备上解压.
脚本检查附录 B 的每个方法 (读取, 流式, 写入与样式, 公式, 规则, csv, 加密, 转换工具, 进度与取消, 查看器会话); 带 perf 部分时测量附录 F 的基线: XSSF 首次打开 (运行前强行停止插件, 所以第一次调用含绑定与类加载), --rows x --cols
的 SXSSF 写入及其整载读与流式读, --csv-rows x 10 的 csv (约 100 MB, 由本脚本生成并推送) 的流式读, 以及 --styled 个带样式单元格的写入.
脚本运行期间本脚本约每 2 秒采样一次插件的 `dumpsys meminfo`, 报告每个 perf 步骤的 PSS 与 Java 堆峰值; 另报告插件的 largeHeap 标志与堆上限,
以及运行期间插件或宿主的 am_anr / am_crash. 不点按屏幕, 不应答对话框; 查看器部分需要设备已解锁且 AutoJs6 在前台 (本脚本会把它切到前台).
输出每项 PASS / FAIL / INFO 与关键数值, 最后是 RESULT PASS 或 RESULT FAIL (退出码 1). 设备目录在结束后删除, 除非给出 --keep.
1.1.0 (路线图 P13.4) 新增几部分: ods (写入与读回, 对象层, ODS_LOSSY, 流式, 加密含 LibreOffice 的三种加密, office 夹具, createWriter 被拒), fill (xlsx, xlsm, xls
与 ods 四类模板, 跨格式, 缺值与错误, fillAsync; xlsm 模板由本脚本生成, 插件不能新建 xlsm), chart (xlsx 与 ods 上 sheet 的四个方法, writer.addChart, Excel /
LibreOffice 夹具及其保留的不支持类型, 错误), render (文件, 行数组与带未保存修改的已打开工作簿; png / jpg / webp, Image 结果, 分页, 带 scale 提示的
LIMIT_EXCEEDED, renderImageAsync) 与 perf11 (1.1.0 的基线): --ods-rows x 10 个单元格的 ods 写入, 读取与流式读取, --fill-items 项的填充, 约 4000 x 4000
像素的渲染. perf 与 perf11 的每个步骤都报告内存峰值.
"""

from __future__ import annotations

import argparse
import gzip
import io
import json
import re
import shutil
import struct
import subprocess
import sys
import tempfile
import time
import zipfile
import zlib
from pathlib import Path

HOST = "org.autojs.autojs6"
PLUGIN = "io.github.supermonster003.autojs6.plugin.three.tally.sheet"
RUN_INTENT = f"{HOST}/org.autojs.autojs.external.open.RunIntentActivity"
REMOTE = "/sdcard/Download/tally-regression"
ROOT = Path(__file__).resolve().parent.parent
SCRIPT = ROOT / "scripts" / "device-regression.js"
SAMPLES = ROOT / "samples" / "fixtures"
PARTS = ("read", "stream", "write", "formula", "rules", "csv", "crypto", "tools", "progress", "viewer", "perf",
         "ods", "fill", "chart", "render", "perf11")
OFFICE = SAMPLES / "office"
# Files of samples/fixtures/office the 1.1.0 parts read. zh-CN: 1.1.0 各部分读取的 samples/fixtures/office 文件.
OFFICE_FIXTURES = ("lo-encrypted-odf11.ods", "lo-encrypted-odf12.ods", "lo-encrypted-latest.ods", "lo-features.ods",
                   "excel-features.ods", "excel-charts.xlsx", "excel-charts-3d.xlsx", "lo-charts.ods")

results: list[str] = []


def report(status: str, name: str, detail: str = "") -> None:
    results.append(status)
    print(f"{status} {name}" + (f": {detail}" if detail else ""), flush=True)


def adb(serial: str, *args: str, timeout: int = 120) -> str:
    done = subprocess.run(["adb", "-s", serial, *args], capture_output=True, text=True, encoding="utf-8", errors="replace",
                          timeout=timeout)
    return (done.stdout + done.stderr).strip()


def version(serial: str, package: str) -> int | None:
    match = re.search(r"versionCode=(\d+)", adb(serial, "shell", "dumpsys", "package", package))
    return int(match.group(1)) if match else None


def large_heap(serial: str) -> bool | None:
    dump = adb(serial, "shell", "dumpsys", "package", PLUGIN)
    flags = [line for line in dump.splitlines() if line.strip().startswith("flags=[") or line.strip().startswith("pkgFlags=[")]
    return any("LARGE_HEAP" in line for line in flags) if flags else None


def launcher(serial: str) -> str:
    listed = adb(serial, "shell", "cmd", "package", "query-activities", "--brief", "-a", "android.intent.action.MAIN",
                 "-c", "android.intent.category.LAUNCHER", HOST)
    own = [line.strip() for line in listed.splitlines() if line.strip().startswith(HOST + "/") and "leakcanary" not in line]
    return own[0] if own else f"{HOST}/org.autojs.autojs.ui.splash.SplashActivity"


def foreground(serial: str) -> None:
    adb(serial, "shell", "input", "keyevent", "KEYCODE_WAKEUP")
    adb(serial, "shell", "am", "start", "-n", launcher(serial))
    # The splash starts MainActivity; a RunIntentActivity sent before that may be dropped. zh-CN: 闪屏随后启动 MainActivity, 之前发出的 RunIntentActivity 可能被丢弃.
    deadline = time.time() + 30
    while time.time() < deadline:
        if f"{HOST}/org.autojs.autojs.ui.main.MainActivity" in adb(serial, "shell", "dumpsys activity activities | grep -E 'ResumedActivity'"):
            break
        time.sleep(0.5)
    time.sleep(1.5)


def write_csv(path: Path, rows: int) -> int:
    """A csv of [rows] rows (the first is a header) and 10 columns, about 105 bytes a row. zh-CN: [rows] 行 10 列的 csv, 每行约 105 字节."""
    with path.open("w", encoding="utf-8", newline="") as out:
        out.write("id,code,name,group,qty,price,amount,flag,date,note\n")
        for i in range(1, rows):
            out.write(f"{i},C{i % 9973:05d},name-{i % 1000:04d},g{i % 17:02d},{i % 500},{(i % 997) / 4:.2f},"
                      f"{(i % 500) * (i % 997) / 4:.2f},{'true' if i % 2 else 'false'},2026-{1 + i % 12:02d}-{1 + i % 28:02d},note {i % 31:02d} for the streaming read baseline\n")
    return path.stat().st_size


def png() -> bytes:
    """A 2 x 2 red PNG for Sheet.addImage. zh-CN: 供 Sheet.addImage 用的 2 x 2 红色 PNG."""
    def chunk(kind: bytes, data: bytes) -> bytes:
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xFFFFFFFF)
    raw = b"".join(bytes([0]) + bytes([255, 0, 0]) * 2 for _ in range(2))
    signature = bytes([0x89]) + b"PNG" + bytes([13, 10, 26, 10])
    return signature + chunk(b"IHDR", struct.pack(">IIBBBBB", 2, 2, 8, 2, 0, 0, 0)) + chunk(b"IDAT", zlib.compress(raw)) + chunk(b"IEND", b"")


def invoice_xlsm() -> bytes:
    """The invoice template of the fill part as a minimal macro-enabled workbook: the plugin cannot create xlsm (D2 / D33),
    so the runner writes one, with its text as inline strings and no shared strings part, as some generators write them
    (Q229 (a), D412: the plugin turns them into shared strings when it opens the workbook for writing).
    zh-CN: fill 部分的发票模板, 写成最小的启用宏工作簿: 插件不能新建 xlsm (D2 / D33), 所以由运行器生成; 文字是内联字符串, 没有共享字符串部件,
    与部分生成程序的写法相同 (Q229 (a), D412: 插件以写入方式打开工作簿时把它们转为共享字符串)."""
    main = "http://schemas.openxmlformats.org/spreadsheetml/2006/main"
    rel = "http://schemas.openxmlformats.org/officeDocument/2006/relationships"
    package = "http://schemas.openxmlformats.org/package/2006/relationships"
    head = '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>'

    def text(ref: str, value: str) -> str:
        return '<c r="' + ref + '" t="inlineStr"><is><t>' + value + "</t></is></c>"

    def formula(ref: str, value: str) -> str:
        return '<c r="' + ref + '"><f>' + value + "</f></c>"

    rows = [
        [text("A1", "Invoice {{no}}"), text("B1", "{{when}}")],
        [text("A2", "Item"), text("B2", "Qty"), text("C2", "Price"), text("D2", "Amount")],
        [text("A3", "{{#items}}{{name}}"), text("B3", "{{qty}}"), text("C3", "{{price}}{{/items}}"), formula("D3", "B3*C3")],
        [text("C4", "Total"), formula("D4", "SUM(D3:D3)")],
    ]
    sheet = (head + '<worksheet xmlns="' + main + '"><sheetData>'
             + "".join('<row r="' + str(i + 1) + '">' + "".join(cells) + "</row>" for i, cells in enumerate(rows))
             + "</sheetData></worksheet>")
    parts = {
        "[Content_Types].xml": head + '<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">'
        '<Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>'
        '<Default Extension="xml" ContentType="application/xml"/>'
        '<Override PartName="/xl/workbook.xml" ContentType="application/vnd.ms-excel.sheet.macroEnabled.main+xml"/>'
        '<Override PartName="/xl/worksheets/sheet1.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/>'
        '<Override PartName="/xl/styles.xml" ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml"/>'
        "</Types>",
        "_rels/.rels": head + '<Relationships xmlns="' + package + '">'
        '<Relationship Id="rId1" Type="' + rel + '/officeDocument" Target="xl/workbook.xml"/></Relationships>',
        "xl/workbook.xml": head + '<workbook xmlns="' + main + '" xmlns:r="' + rel + '">'
        '<sheets><sheet name="Invoice" sheetId="1" r:id="rId1"/></sheets></workbook>',
        "xl/_rels/workbook.xml.rels": head + '<Relationships xmlns="' + package + '">'
        '<Relationship Id="rId1" Type="' + rel + '/worksheet" Target="worksheets/sheet1.xml"/>'
        '<Relationship Id="rId2" Type="' + rel + '/styles" Target="styles.xml"/></Relationships>',
        "xl/styles.xml": head + '<styleSheet xmlns="' + main + '">'
        '<fonts count="1"><font><sz val="11"/><name val="Calibri"/></font></fonts>'
        '<fills count="2"><fill><patternFill patternType="none"/></fill><fill><patternFill patternType="gray125"/></fill></fills>'
        '<borders count="1"><border><left/><right/><top/><bottom/><diagonal/></border></borders>'
        '<cellStyleXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0"/></cellStyleXfs>'
        '<cellXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0" xfId="0"/></cellXfs></styleSheet>',
        "xl/worksheets/sheet1.xml": sheet,
    }
    buffer = io.BytesIO()
    with zipfile.ZipFile(buffer, "w", zipfile.ZIP_DEFLATED) as archive:
        for name, body in parts.items():
            archive.writestr(name, body.encode("utf-8"))
    return buffer.getvalue()


def meminfo(serial: str) -> tuple[int, int] | None:
    """The plugin's TOTAL PSS and Java heap in KB, or None when it does not run. zh-CN: 插件的 TOTAL PSS 与 Java 堆 (KB), 未运行时为 None."""
    dump = adb(serial, "shell", "dumpsys", "meminfo", PLUGIN, timeout=30)
    total = re.search(r"TOTAL(?: PSS)?:?\s+(\d+)", dump)
    java = re.search(r"Java Heap:\s+(\d+)", dump)
    if not total:
        return None
    return int(total.group(1)), int(java.group(1)) if java else 0


def read_json(serial: str, path: str) -> dict | None:
    raw = adb(serial, "shell", "cat", path)
    if not raw.startswith("{"):
        return None
    try:
        return json.loads(raw)
    except json.JSONDecodeError:
        return None


def run(serial: str, args: argparse.Namespace, parts: list[str]) -> tuple[dict, dict[str, list[int]]]:
    out = f"{REMOTE}/result.json"
    adb(serial, "shell", "rm", "-rf", REMOTE)
    adb(serial, "shell", "mkdir", "-p", f"{REMOTE}/data")
    config = {"parts": parts, "rows": args.rows, "cols": args.cols, "csvRows": args.csv_rows, "styled": args.styled,
              "replace": not args.no_replace, "odsRows": args.ods_rows, "fillItems": args.fill_items}
    with tempfile.TemporaryDirectory(prefix="tally-regression-") as temp:
        local = Path(temp)
        (local / "device-regression.config.json").write_text(json.dumps(config), encoding="utf-8")
        adb(serial, "push", str(local / "device-regression.config.json"), f"{REMOTE}/device-regression.config.json")
        adb(serial, "push", str(SCRIPT), f"{REMOTE}/device-regression.js")
        for sample in ("multi-sheet.xlsx", "multi-sheet.xls", "minimal.xlsx", "sales.csv"):
            adb(serial, "push", str(SAMPLES / sample), f"{REMOTE}/data/{sample}")
        (local / "pixel.png").write_bytes(png())
        adb(serial, "push", str(local / "pixel.png"), f"{REMOTE}/data/pixel.png")
        for sample in OFFICE_FIXTURES:
            adb(serial, "push", str(OFFICE / sample), f"{REMOTE}/data/{sample}")
        (local / "invoice.xlsm").write_bytes(invoice_xlsm())
        adb(serial, "push", str(local / "invoice.xlsm"), f"{REMOTE}/data/invoice.xlsm")
        if "perf" in parts:
            size = write_csv(local / "big.csv", args.csv_rows)
            started = time.time()
            if args.gzip_push:
                # A slow link (remote adb server): push it compressed and expand it on the device.
                # zh-CN: 慢速链路 (远程 adb 服务器): 压缩后推送, 在设备上解压.
                with (local / "big.csv").open("rb") as raw, gzip.open(local / "big.csv.gz", "wb", compresslevel=6) as packed:
                    shutil.copyfileobj(raw, packed)
                adb(serial, "push", str(local / "big.csv.gz"), f"{REMOTE}/data/big.csv.gz", timeout=1800)
                adb(serial, "shell", f"gzip -d -c {REMOTE}/data/big.csv.gz > {REMOTE}/data/big.csv && rm {REMOTE}/data/big.csv.gz", timeout=600)
                pushed = adb(serial, "shell", "stat", "-c", "%s", f"{REMOTE}/data/big.csv").strip()
                if pushed != str(size):
                    raise RuntimeError(f"big.csv on the device has {pushed} bytes, expected {size}")
            else:
                adb(serial, "push", str(local / "big.csv"), f"{REMOTE}/data/big.csv", timeout=1800)
            report("INFO", "perf.csvPush", f"{size:,} bytes, {args.csv_rows:,} rows, pushed in {time.time() - started:.1f} s")
    # A cold plugin: the first call measures the first open with binding. zh-CN: 冷启动的插件: 第一次调用测量含绑定的首次打开.
    adb(serial, "shell", "am", "force-stop", PLUGIN)
    foreground(serial)
    adb(serial, "shell", "am", "start", "-a", "android.intent.action.VIEW", "-t", "application/x-javascript",
        "-d", f"file://{REMOTE}/device-regression.js", "-n", RUN_INTENT)
    peaks: dict[str, list[int]] = {}
    deadline = time.time() + args.wait
    answer: dict | None = None
    while time.time() < deadline:
        answer = read_json(serial, out)
        if answer is not None:
            break
        partial = read_json(serial, out + ".part") or {}
        step = partial.get("current") or "-"
        sample = meminfo(serial)
        if sample:
            peak = peaks.setdefault(step, [0, 0])
            peak[0] = max(peak[0], sample[0])
            peak[1] = max(peak[1], sample[1])
        time.sleep(1.5)
    if answer is None:
        answer = read_json(serial, out + ".part") or {}
        answer["incomplete"] = True
    return answer, peaks


def main() -> int:
    parser = argparse.ArgumentParser(description="3-Tally Sheet device regression (P2.9)")
    parser.add_argument("-s", "--serial", required=True)
    parser.add_argument("--parts", default=",".join(PARTS))
    parser.add_argument("--rows", type=int, default=100_000)
    parser.add_argument("--cols", type=int, default=10)
    parser.add_argument("--csv-rows", type=int, default=1_000_000)
    parser.add_argument("--styled", type=int, default=10_000)
    parser.add_argument("--ods-rows", type=int, default=20_000, help="rows of 10 cells in the ods baseline of perf11")
    parser.add_argument("--fill-items", type=int, default=10_000, help="items in the fill baseline of perf11")
    parser.add_argument("--grant-storage", action="store_true")
    parser.add_argument("--keep", action="store_true")
    parser.add_argument("--no-replace", action="store_true", help="report the viewer takeover (Q36 (b)) as INFO when the host refuses it")
    parser.add_argument("--wait", type=int, default=3600, help="seconds to wait for the script")
    parser.add_argument("--gzip-push", action="store_true", help="push the big csv compressed and expand it on the device (remote adb)")
    args = parser.parse_args()
    parts = [p.strip() for p in args.parts.split(",") if p.strip()]
    unknown = [p for p in parts if p not in PARTS]
    if unknown:
        parser.error(f"unknown parts {unknown}")
    serial = args.serial
    host, plugin = version(serial, HOST), version(serial, PLUGIN)
    report("INFO", "device", f"{adb(serial, 'shell', 'getprop', 'ro.product.model')} API {adb(serial, 'shell', 'getprop', 'ro.build.version.sdk')}, "
                             f"host {host}, plugin {plugin}, largeHeap {large_heap(serial)}, heap growth limit "
                             f"{adb(serial, 'shell', 'getprop', 'dalvik.vm.heapgrowthlimit')}, heap size {adb(serial, 'shell', 'getprop', 'dalvik.vm.heapsize')}")
    if host is None or plugin is None:
        report("FAIL", "installed", "the host and 3-Tally Sheet must both be installed")
        print("RESULT FAIL")
        return 1
    if args.grant_storage:
        adb(serial, "shell", "appops", "set", HOST, "MANAGE_EXTERNAL_STORAGE", "allow")
    since = adb(serial, "shell", "date '+%m-%d %H:%M:%S.000'")
    started = time.time()
    try:
        answer, peaks = run(serial, args, parts)
        for entry in answer.get("results", []):
            ms = entry.get("ms")
            detail = entry.get("detail") or ""
            if ms is not None:
                detail = f"{detail} ({ms} ms)" if detail else f"{ms} ms"
            report(entry.get("status", "FAIL"), entry.get("name", "?"), detail)
        if answer.get("incomplete"):
            report("FAIL", "finished", f"the script did not finish within {args.wait} s (last step {answer.get('current')})")
        elif answer.get("error"):
            report("FAIL", "script", json.dumps(answer["error"], ensure_ascii=False)[:300])
        for step, (pss, java) in sorted(peaks.items()):
            if step.startswith(("perf.", "perf11.")) or step == "-":
                report("INFO", f"memory.{step}", f"peak PSS {pss / 1024:.0f} MB, Java heap {java / 1024:.0f} MB")
        overall = [max((p[0] for p in peaks.values()), default=0), max((p[1] for p in peaks.values()), default=0)]
        report("INFO", "memory", f"peak PSS {overall[0] / 1024:.0f} MB, Java heap {overall[1] / 1024:.0f} MB over {len(peaks)} steps")
        events = adb(serial, "shell", f"logcat -b events -d -t '{since}'", timeout=60)
        hits = [line for line in events.splitlines() if ("am_anr" in line or "am_crash" in line) and (PLUGIN in line or HOST in line)]
        if hits:
            report("FAIL", "events", f"{len(hits)} am_anr / am_crash, first: {hits[0].strip()[:200]}")
        else:
            report("PASS", "events", "no am_anr / am_crash of the plugin or the host during the run")
        report("INFO", "elapsed", f"{time.time() - started:.0f} s")
    finally:
        if not args.keep:
            adb(serial, "shell", "rm", "-rf", REMOTE)
    failed = "FAIL" in results
    print("RESULT " + ("FAIL" if failed else "PASS"))
    return 1 if failed else 0


if __name__ == "__main__":
    sys.exit(main())
