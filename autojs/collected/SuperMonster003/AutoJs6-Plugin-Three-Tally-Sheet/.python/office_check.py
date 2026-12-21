#!/usr/bin/env python3
"""External office checks with LibreOffice and Excel (roadmap D242, D256, P6.4).

LibreOffice is driven through UNO by .python/office_check_lo.py, which runs under the Python bundled with LibreOffice;
Excel through COM by .python/office_check_excel.ps1 (Windows PowerShell). Both start their own instance (a throwaway
LibreOffice profile, an invisible Excel with alerts off) and leave nothing running. Every line printed is
`PASS | FAIL | NOT_RUN | INFO <item>: <key numbers>`; a program that is not available makes its items NOT_RUN (not
executed, never counted as passed).

Subcommands:
    probe                         find LibreOffice (PATH, TALLY_SOFFICE, default install folders) and Excel (COM)
    make-fixtures [--out DIR]     both programs build their flavour of the ods fixtures (seven value types, formulas,
                                  styles, merge, sizes, hidden parts, freeze, comment, picture, chart, conditional
                                  format), the xlsx / ods fixtures with the eight chart types, a 3D and unsupported chart
                                  set, and (LibreOffice only, Excel ignores ods passwords) encrypted ods per ODF version;
                                  writes manifest.json (spec, expected values, program versions, digests, encryption
                                  algorithms) and README.md. Default DIR: samples/fixtures/office
    convert FILE --to FMT         FMT pdf / csv / xlsx / ods, [--with libreoffice|excel] [--out DIR]
    inspect FILE                  [--with libreoffice|excel|both] [--password PW] [--cell SHEET!A1[=EXPECTED]]...
                                  [--spec features|charts|charts_3d] [--charts N] [--rules] [--validation SHEET!A1]...
                                  [--display SHEET!A1:B2]... [--recalc] [--json]: opened, repair prompt, values,
                                  charts; --recalc recalculates before reading, so formulas the program could not
                                  parse show up as wrong values instead of their cached results
    check-e4 DIR                  the three 1.0.0 inspection sets (roadmap P2.5 / P2.6 / P2.7, written by the E4 sample
                                  tests into DIR/rules, DIR/csv, DIR/crypto) checked in Excel against their READMEs
    check-ods DIR                 the ods samples OdsOfficeSamplesTest writes into DIR (roadmap P7.2 / P7.3): feature
                                  round trips, formula files recalculated against checks.txt, the encrypted file in
                                  LibreOffice (test password; a wrong one refused) and refused by Excel (no encrypted
                                  ods in Excel), the formula file converted to csv
    selftest [--fixtures DIR]     fixtures into a temporary folder (or the checked-in ones of DIR, digests checked),
                                  inspect them with both programs, conversions and a corrupted control file that Excel
                                  must refuse as needing repair

Usage: py -3.12 -I .python/office_check.py <subcommand> ...
Exit code: 0 when every item passed, 1 when an item failed, 2 when nothing failed but an item was not executed.

zh-CN: 用 LibreOffice 与 Excel 做外部核对 (路线图 D242, D256, P6.4). LibreOffice 经 UNO 由 .python/office_check_lo.py 驱动 (用
LibreOffice 自带的 Python 运行), Excel 经 COM 由 .python/office_check_excel.ps1 驱动 (Windows PowerShell). 两者都启动自己的实例
(一次性的 LibreOffice 用户配置目录, 关闭提示的不可见 Excel), 结束后不留进程. 每行输出 `PASS | FAIL | NOT_RUN | INFO <条目>: <关键数值>`;
不可用的程序对应的条目为 NOT_RUN (未执行, 不算通过). 子命令: probe 探测; make-fixtures 由两个程序各生成一套 ods 夹具, 带八种图表的
xlsx / ods 夹具, 三维与不支持类型的图表夹具, 以及 (仅 LibreOffice, Excel 存 ods 时忽略密码) 按 ODF 版本加密的 ods, 并写
manifest.json (规格, 期望值, 程序版本, 摘要, 加密算法) 与 README.md; convert 转换; inspect 打开核对 (是否打开, 是否触发修复, 值,
图表); check-ods 核对 OdsOfficeSamplesTest 写出的 ods 样本 (往返, 公式重算, 加密文件, 转 csv); selftest 自检. 退出码: 全部通过为 0, 有失败为 1, 无失败但有未执行项为 2.
"""

from __future__ import annotations

import argparse
import datetime
import hashlib
import json
import os
import shutil
import struct
import subprocess
import sys
import tempfile
import zipfile
import zlib
from pathlib import Path
from xml.etree import ElementTree

ROOT = Path(__file__).resolve().parent.parent
HERE = Path(__file__).resolve().parent
DEFAULT_OUT = ROOT / "samples" / "fixtures" / "office"
EPOCH = datetime.date(1899, 12, 30)
LO_DEFAULTS = [
    Path(os.environ.get("ProgramFiles", r"C:\Program Files")) / "LibreOffice" / "program" / "soffice.exe",
    Path(os.environ.get("ProgramFiles(x86)", r"C:\Program Files (x86)")) / "LibreOffice" / "program" / "soffice.exe",
    Path("/usr/bin/soffice"),
    Path("/Applications/LibreOffice.app/Contents/MacOS/soffice"),
]
WORKER_TIMEOUT = 900

# ---- fixture spec --------------------------------------------------------------------------------------------------
# One spec for both programs, so the two flavours hold the same content. "lo" / "excel" keys carry the per-program
# formula grammar (UNO API grammar uses ';', Excel COM uses ','); "expected" is what a reader must get back.
# zh-CN: 两个程序共用一份规格, 两种口味的内容相同. "lo" / "excel" 键是各程序的公式语法 (UNO API 语法用 ';', Excel COM 用 ',');
# "expected" 是读取方应当读回的值.


def cell(ref: str, kind: str, value=None, **extra) -> dict:
    item = {"ref": ref, "type": kind}
    if value is not None:
        item["value"] = value
    item.update(extra)
    return item


def text(ref: str, value: str) -> dict:
    return cell(ref, "string", value)


FEATURES = {
    "sheets": ["Values", "Second", "Hidden"],
    "cells": [
        text("A1", "float"), cell("B1", "float", 1234.5, format="0.00"),
        text("A2", "date"), cell("B2", "date", "2026-11-18"),
        text("A3", "time"), cell("B3", "time", "13:45:30"),
        text("A4", "boolean"), cell("B4", "boolean", True),
        text("A5", "percentage"), cell("B5", "percentage", 0.125),
        text("A6", "currency"), cell("B6", "currency", 99.95),
        text("A7", "string"), cell("B7", "string", "混合 text 繁體 かな"),
        text("A8", "formula"), cell("B8", "formula", lo="=SUM(B1;B6)", excel="=SUM(B1,B6)", expected=1334.45),
        text("A9", "multiline"), cell("B9", "string", "first line\nsecond line"),
    ],
    "styles": [
        {"ref": "C1", "text": "bold", "style": {"bold": True}},
        {"ref": "C2", "text": "italic", "style": {"italic": True}},
        {"ref": "C3", "text": "underline", "style": {"underline": True}},
        {"ref": "C4", "text": "strike", "style": {"strike": True}},
        {"ref": "C5", "text": "Times New Roman 14", "style": {"font": "Times New Roman", "size": 14}},
        {"ref": "C6", "text": "red font", "style": {"color": "#FF0000"}},
        {"ref": "C7", "text": "yellow fill", "style": {"fill": "#FFFF00"}},
        {"ref": "C8", "text": "thin border", "style": {"border": True}},
        {"ref": "C9", "text": "center top", "style": {"align": "center", "valign": "top"}},
        {"ref": "C10", "text": "a long text that wraps inside the cell", "style": {"wrap": True}},
    ],
    "merge": {"range": "D1:E2", "text": "merged D1:E2"},
    "column_widths_mm": {"A": 30, "B": 40},
    "row_heights_mm": {"3": 12},
    "hidden_column": {"column": "F", "ref": "F1", "text": "hidden column"},
    "hidden_row": {"row": 12, "ref": "A12", "text": "hidden row"},
    "comment": {"ref": "B1", "text": "批注 comment"},
    "picture": {"ref": "G2", "size_mm": 10},
    "chart_data": [
        text("A14", "Item"), text("B14", "Q1"), text("C14", "Q2"),
        text("A15", "Apple"), cell("B15", "float", 10), cell("C15", "float", 12),
        text("A16", "Banana"), cell("B16", "float", 7), cell("C16", "float", 9),
        text("A17", "Cherry"), cell("B17", "float", 13), cell("C17", "float", 11),
        text("A18", "Durian"), cell("B18", "float", 4), cell("C18", "float", 6),
    ],
    "chart": {"id": "Quarterly", "type": "column", "grouping": "clustered", "anchor": "E14:K26", "excel_type": 51,
              "excel_source": "A14:C18", "lo_ranges": ["A14:C18"]},
    "conditional": {"range": "B20:B29", "greater_than": 5, "fill": "#FFC7CE",
                    "cells": [text("A20", "conditional > 5")] + [cell(f"B{20 + i}", "float", i + 1) for i in range(10)]},
    "tab_color": "#C00000",
    "second_cells": [text("A1", "second sheet"),
                     cell("A2", "formula", lo="=$Values.B1*2", excel="=Values!B1*2", expected=2469)],
    "hidden_sheet_text": "hidden sheet",
    "freeze": {"columns": 1, "rows": 1},
}

MONTHS = ["Jan", "Feb", "Mar", "Apr", "May", "Jun"]
CHART_DATA = (
    [text("A1", "Month"), text("B1", "North"), text("C1", "South"), text("D1", "East")]
    + [x for i, m in enumerate(MONTHS) for x in (text(f"A{i + 2}", m), cell(f"B{i + 2}", "float", [12, 18, 15, 22, 27, 25][i]),
                                                 cell(f"C{i + 2}", "float", [8, 11, 14, 13, 16, 21][i]),
                                                 cell(f"D{i + 2}", "float", [5, 9, 7, 12, 10, 14][i]))]
    + [text("F1", "X"), text("G1", "Y"), text("H1", "Size")]
    + [x for i in range(6) for x in (cell(f"F{i + 2}", "float", [1.5, 2.5, 3, 4.5, 5, 6.5][i]),
                                     cell(f"G{i + 2}", "float", [3, 7, 4, 9, 6, 8][i]),
                                     cell(f"H{i + 2}", "float", [10, 25, 15, 30, 20, 12][i]))]
    + [text("J1", "Date"), text("K1", "High"), text("L1", "Low"), text("M1", "Close")]
    + [x for i in range(6) for x in (cell(f"J{i + 2}", "date", f"2026-11-{i + 2:02d}"),
                                     cell(f"K{i + 2}", "float", [32, 35, 34, 38, 37, 40][i]),
                                     cell(f"L{i + 2}", "float", [28, 30, 31, 33, 32, 35][i]),
                                     cell(f"M{i + 2}", "float", [30, 34, 32, 37, 34, 39][i]))]
)


def grid(index: int) -> str:
    """Anchor of the index-th chart on the Charts sheet: three per row, 8 columns x 15 rows each."""
    col, row = index % 3, index // 3
    first = "ABCDEFGHIJKLMNOPQRSTUVWXYZ"
    start, top = col * 9, row * 16 + 1
    return f"{first[start]}{top}:{first[start + 7]}{top + 14}"


def series_all(kind: str, **extra) -> dict:
    return {"type": kind, "excel_source": "A1:D7", "lo_ranges": ["A1:D7"], **extra}


CHARTS = [
    {"id": "column-clustered", **series_all("column", grouping="clustered", excel_type=51)},
    {"id": "column-stacked", **series_all("column", grouping="stacked", excel_type=52)},
    {"id": "bar-percent", **series_all("bar", grouping="percentStacked", excel_type=59)},
    {"id": "line", **series_all("line", grouping="standard", excel_type=65)},
    {"id": "line-smooth", **series_all("line", grouping="standard", smooth=True, excel_type=4)},
    {"id": "pie", "type": "pie", "excel_type": 5, "excel_source": "A1:B7", "lo_ranges": ["A1:B7"]},
    {"id": "doughnut", "type": "doughnut", "excel_type": -4120, "excel_source": "A1:B7", "lo_ranges": ["A1:B7"]},
    {"id": "area", **series_all("area", grouping="standard", excel_type=1)},
    {"id": "scatter", "type": "scatter", "excel_type": -4169, "lo_ranges": ["F1:G7"], "lo_row_headers": False,
     "excel_series": [{"name": "Y", "x": "F2:F7", "values": "G2:G7"}]},
    {"id": "radar", **series_all("radar", excel_type=-4151)},
    {"id": "bubble", "type": "bubble", "excel_type": 15, "lo_ranges": ["F1:H7"], "lo_row_headers": False,
     "excel_series": [{"name": "Bubbles", "x": "F2:F7", "values": "G2:G7", "size": "H2:H7"}]},
]
CHARTS_3D = [
    {"id": "column-3d", **series_all("column", grouping="clustered", dim3d=True, excel_type=54)},
    {"id": "pie-3d", "type": "pie", "dim3d": True, "excel_type": -4102, "excel_source": "A1:B7", "lo_ranges": ["A1:B7"]},
    {"id": "line-3d", **series_all("line", grouping="standard", dim3d=True, excel_type=-4101)},
    {"id": "area-3d", **series_all("area", grouping="standard", dim3d=True, excel_type=-4098)},
    # LibreOffice has no surface chart; poi-ooxml-lite has no CTStockChart (the unsupported fallback of P6.3).
    # zh-CN: LibreOffice 没有曲面图; poi-ooxml-lite 没有 CTStockChart (P6.3 的不支持类型降级).
    {"id": "surface", "type": "surface", "excel_type": 83, "excel_source": "A1:D7"},
    {"id": "stock-hlc", "type": "stock", "excel_type": 88, "excel_source": "J1:M7", "lo_ranges": ["J1:M7"]},
]
for _i, _c in enumerate(CHARTS):
    _c["anchor"] = grid(_i)
for _i, _c in enumerate(CHARTS_3D):
    _c["anchor"] = grid(_i)

ENCRYPTED = {
    "password": "Tally-ODS-2026",
    "sheet": "Secret",
    "cells": [text("A1", "secret 机密"), cell("B1", "float", 42)],
    # LibreOffice 26.8 writes Blowfish CFB + PBKDF2 / SHA-1 for ODF 1.1, AES-256-CBC + PBKDF2 / SHA-256 for ODF 1.2 and
    # 1.3, and the whole package encrypted with AES-256-GCM + Argon2id for its default (1.4 extended); 1.3 adds nothing.
    # zh-CN: LibreOffice 26.8 对 ODF 1.1 写 Blowfish CFB + PBKDF2 / SHA-1, 对 ODF 1.2 与 1.3 写 AES-256-CBC + PBKDF2 / SHA-256,
    # 默认 (1.4 扩展) 则用 AES-256-GCM + Argon2id 加密整个包; 1.3 与 1.2 相同, 不再单列.
    "libreoffice": [
        {"file": "lo-encrypted-odf11.ods", "odf": "1.1"},
        {"file": "lo-encrypted-odf12.ods", "odf": "1.2"},
        {"file": "lo-encrypted-latest.ods", "odf": "latest"},
    ],
}

SPEC = {"features": FEATURES, "chart_data": CHART_DATA, "charts": CHARTS, "charts_3d": CHARTS_3D, "encrypted": ENCRYPTED}

# Excel XlChartType -> (type, grouping, 3D). zh-CN: Excel XlChartType -> (类型, 分组, 三维).
EXCEL_TYPES = {
    51: ("column", "clustered", False), 52: ("column", "stacked", False), 53: ("column", "percentStacked", False),
    54: ("column", "clustered", True), 55: ("column", "stacked", True), 56: ("column", "percentStacked", True),
    -4100: ("column", "standard", True),
    57: ("bar", "clustered", False), 58: ("bar", "stacked", False), 59: ("bar", "percentStacked", False),
    60: ("bar", "clustered", True), 61: ("bar", "stacked", True), 62: ("bar", "percentStacked", True),
    4: ("line", "standard", False), 63: ("line", "stacked", False), 64: ("line", "percentStacked", False),
    65: ("line", "standard", False), 66: ("line", "stacked", False), 67: ("line", "percentStacked", False),
    -4101: ("line", "standard", True),
    5: ("pie", None, False), 69: ("pie", None, False), -4102: ("pie", None, True), 70: ("pie", None, True),
    68: ("pieOfPie", None, False), 71: ("barOfPie", None, False),
    -4120: ("doughnut", None, False), 80: ("doughnut", None, False),
    1: ("area", "standard", False), 76: ("area", "stacked", False), 77: ("area", "percentStacked", False),
    -4098: ("area", "standard", True), 78: ("area", "stacked", True), 79: ("area", "percentStacked", True),
    -4169: ("scatter", None, False), 72: ("scatter", None, False), 73: ("scatter", None, False),
    74: ("scatter", None, False), 75: ("scatter", None, False),
    -4151: ("radar", None, False), 81: ("radar", None, False), 82: ("radar", None, False),
    15: ("bubble", None, False), 87: ("bubble", None, True),
    83: ("surface", None, True), 84: ("surface", None, True), 85: ("surface", None, False), 86: ("surface", None, False),
    88: ("stock", None, False), 89: ("stock", None, False), 90: ("stock", None, False), 91: ("stock", None, False),
}

# ---- results -------------------------------------------------------------------------------------------------------


class Report:
    def __init__(self) -> None:
        self.counts = {"PASS": 0, "FAIL": 0, "NOT_RUN": 0, "INFO": 0}

    def line(self, status: str, item: str, detail: str = "") -> None:
        self.counts[status] += 1
        print(f"{status} {item}: {detail}" if detail else f"{status} {item}", flush=True)

    def check(self, item: str, ok: bool, detail: str = "") -> bool:
        self.line("PASS" if ok else "FAIL", item, detail)
        return ok

    def exit_code(self) -> int:
        if self.counts["FAIL"]:
            return 1
        return 2 if self.counts["NOT_RUN"] else 0

    def summary(self, name: str) -> None:
        c = self.counts
        print(f"INFO {name}: pass={c['PASS']} fail={c['FAIL']} not_run={c['NOT_RUN']}", flush=True)


# ---- programs ------------------------------------------------------------------------------------------------------


def find_soffice() -> Path | None:
    candidates = []
    if os.environ.get("TALLY_SOFFICE"):
        candidates.append(Path(os.environ["TALLY_SOFFICE"]))
    for name in ("soffice", "soffice.exe", "soffice.com"):
        found = shutil.which(name)
        if found:
            candidates.append(Path(found))
    candidates += LO_DEFAULTS
    for candidate in candidates:
        if candidate.is_file():
            exe = candidate.with_name("soffice.exe") if candidate.suffix.lower() == ".com" else candidate
            return exe if exe.is_file() else candidate
    return None


def lo_python(soffice: Path) -> Path | None:
    for name in ("python.exe", "python"):
        candidate = soffice.parent / name
        if candidate.is_file():
            return candidate
    return None


def excel_registered() -> bool:
    if os.name != "nt":
        return False
    import winreg
    try:
        with winreg.OpenKey(winreg.HKEY_CLASSES_ROOT, r"Excel.Application\CurVer"):
            return True
    except OSError:
        return False


def run_worker(program: str, jobs: list[dict]) -> list[dict] | str:
    """Runs the worker of one program; returns its results or the reason it could not run."""
    with tempfile.TemporaryDirectory(prefix="tally-office-check-") as directory:
        job_file, result_file = Path(directory) / "job.json", Path(directory) / "result.json"
        if program == "libreoffice":
            soffice = find_soffice()
            python = lo_python(soffice) if soffice else None
            if python is None:
                return "LibreOffice not found (PATH, TALLY_SOFFICE, default install folders)"
            job_file.write_text(json.dumps({"soffice": str(soffice), "jobs": jobs}, ensure_ascii=False), encoding="utf-8")
            command = [str(python), str(HERE / "office_check_lo.py"), str(job_file), str(result_file)]
        else:
            if not excel_registered():
                return "Excel is not registered for COM automation"
            job_file.write_text(json.dumps({"jobs": jobs}, ensure_ascii=False), encoding="utf-8")
            command = ["powershell", "-NoProfile", "-NonInteractive", "-ExecutionPolicy", "Bypass", "-File",
                       str(HERE / "office_check_excel.ps1"), str(job_file), str(result_file)]
        try:
            completed = subprocess.run(command, capture_output=True, text=True, encoding="utf-8", errors="replace",
                                       timeout=WORKER_TIMEOUT)
        except subprocess.TimeoutExpired:
            return f"{program} worker timed out after {WORKER_TIMEOUT} s"
        if not result_file.is_file():
            tail = (completed.stderr or completed.stdout).strip().splitlines()[-3:]
            return f"{program} worker wrote no result (exit {completed.returncode}): {' / '.join(tail)[:400]}"
        results = json.loads(result_file.read_text(encoding="utf-8-sig"))
        if isinstance(results, dict):
            results = [results]
        if len(results) == 1 and len(jobs) != 1 and "error" in results[0]:
            return results[0]["error"]
        return results


def versions(report: Report | None = None) -> dict[str, str | None]:
    found = {}
    for program in ("libreoffice", "excel"):
        results = run_worker(program, [{"op": "version"}])
        if isinstance(results, str) or "error" in results[0]:
            reason = results if isinstance(results, str) else results[0]["error"]
            found[program] = None
            if report:
                report.line("NOT_RUN", f"probe-{program}", reason)
        else:
            found[program] = results[0]["version"]
            if report:
                report.line("PASS", f"probe-{program}", f"{results[0]['version']} ({results[0]['ms']} ms)")
    return found


# ---- helpers -------------------------------------------------------------------------------------------------------


def png_bytes(width: int = 32, height: int = 32) -> bytes:
    rows = b"".join(b"\x00" + bytes(v for x in range(width) for v in (x * 8, y * 8, 160)) for y in range(height))

    def chunk(kind: bytes, data: bytes) -> bytes:
        return struct.pack(">I", len(data)) + kind + data + struct.pack(">I", zlib.crc32(kind + data) & 0xFFFFFFFF)

    return (b"\x89PNG\r\n\x1a\n" + chunk(b"IHDR", struct.pack(">IIBBBBB", width, height, 8, 2, 0, 0, 0))
            + chunk(b"IDAT", zlib.compress(rows, 9)) + chunk(b"IEND", b""))


def sha256(path: Path) -> str:
    return hashlib.sha256(path.read_bytes()).hexdigest()


def serial(kind: str, value: str) -> float:
    if kind == "date":
        return float((datetime.date.fromisoformat(value) - EPOCH).days)
    h, m, s = (int(p) for p in value.split(":"))
    return (h * 3600 + m * 60 + s) / 86400.0


def expected_cells() -> dict[str, object]:
    """Sheet!A1 -> expected value for the features fixtures (numbers as serials, booleans as bool)."""
    out: dict[str, object] = {}
    sheet = FEATURES["sheets"][0]
    for item in FEATURES["cells"]:
        kind = item["type"]
        if kind in ("date", "time"):
            value = serial(kind, item["value"])
        elif kind == "formula":
            value = item["expected"]
        else:
            value = item["value"]
        out[f"{sheet}!{item['ref']}"] = value
    for item in FEATURES["second_cells"]:
        out[f"{FEATURES['sheets'][1]}!{item['ref']}"] = item.get("expected", item.get("value"))
    out[f"{FEATURES['sheets'][2]}!A1"] = FEATURES["hidden_sheet_text"]
    return out


def matches(expected: object, info: dict) -> bool:
    if "error" in info:
        return False
    if isinstance(expected, bool):
        value = info.get("value")
        return value is not None and bool(value) == expected and (not isinstance(value, str))
    if isinstance(expected, (int, float)):
        value = info.get("value")
        return isinstance(value, (int, float)) and not isinstance(value, bool) and abs(float(value) - expected) < 1e-6
    return str(info.get("text", "")).replace("\r\n", "\n") == expected


def encryption_of(path: Path) -> dict | None:
    """The encryption parameters named in META-INF/manifest.xml of an ODF package, or None when it is not encrypted."""
    with zipfile.ZipFile(path) as package:
        if "META-INF/manifest.xml" not in package.namelist():
            return None
        root = ElementTree.fromstring(package.read("META-INF/manifest.xml"))
        names = package.namelist()
    found: dict[str, set[str]] = {}
    for element in root.iter():
        for key, value in element.attrib.items():
            local = key.rsplit("}", 1)[-1]
            if local in ("algorithm-name", "key-derivation-name", "start-key-generation-name", "checksum-type", "iteration-count", "key-size"):
                found.setdefault(local, set()).add(value)
    if not found:
        return None
    short = {k: sorted(v.rsplit("#", 1)[-1].rsplit(":", 1)[-1] for v in vs) for k, vs in found.items()}
    short["wholesome"] = ["encrypted-package" in names]
    return {k: (v[0] if len(v) == 1 else v) for k, v in short.items()}


def chart_summary(program: str, chart: dict) -> dict:
    if program == "excel":
        kind, grouping, dim3d = EXCEL_TYPES.get(chart.get("native"), (f"excel:{chart.get('native')}", None, False))
        return {"title": chart.get("title", ""), "type": kind, "grouping": grouping, "dim3d": dim3d,
                "series": chart.get("series"), "smooth": bool(chart.get("smooth"))}
    return {"title": chart.get("title", ""), "type": chart.get("type"), "grouping": chart.get("grouping"),
            "dim3d": bool(chart.get("dim3d")), "series": chart.get("series"), "smooth": bool(chart.get("smooth"))}


def all_charts(program: str, result: dict) -> list[dict]:
    return [chart_summary(program, c) for sheet in result.get("sheets", []) for c in sheet.get("charts", [])]


def producer_of(file: Path) -> str | None:
    """The program that built a fixture of make-fixtures, from its name (lo-* / excel-*)."""
    return "libreoffice" if file.name.startswith("lo-") else ("excel" if file.name.startswith("excel-") else None)


def compare_charts(expected: list[dict], found: list[dict], producer: str | None, reader: str, ods: bool = False) -> list[str]:
    """Problems between the spec charts and the charts read back, matched by title (the chart id). Charts the producer
    cannot build are skipped; known losses of the reader are not problems: LibreOffice has no surface chart (it reads one
    as another type), and Excel drops the smoothing of lines when it imports an ods."""
    problems = []
    by_title = {c["title"]: c for c in found}
    for spec in expected:
        if producer == "libreoffice" and "lo_ranges" not in spec or producer == "excel" and "excel_type" not in spec:
            continue
        got = by_title.get(spec["id"])
        if got is None:
            problems.append(f"{spec['id']} missing")
            continue
        if spec["type"] == "surface" and reader == "libreoffice":
            continue
        if got["type"] != spec["type"]:
            problems.append(f"{spec['id']} type {got['type']}")
        if spec.get("grouping") and got.get("grouping") and got["grouping"] != spec["grouping"]:
            problems.append(f"{spec['id']} grouping {got['grouping']}")
        if bool(spec.get("dim3d")) != got["dim3d"] and spec["type"] not in ("surface", "stock"):
            problems.append(f"{spec['id']} dim3d {got['dim3d']}")
        if spec.get("smooth") and not got.get("smooth") and not (reader == "excel" and ods):
            problems.append(f"{spec['id']} not smooth")
    return problems


def describe(program: str, result: dict) -> str:
    if not result.get("opened"):
        return f"opened=no repair={'yes' if result.get('repair') else 'no'} error={result.get('error', '')[:160]}"
    prompts = result.get("prompts") or []
    sheets = result.get("sheets", [])
    charts = all_charts(program, result)
    kinds = ",".join(f"{c['type']}{'/' + c['grouping'] if c.get('grouping') else ''}{'/3d' if c['dim3d'] else ''}" for c in charts)
    pictures = sum(s.get("pictures", 0) for s in sheets)
    return (f"opened=yes repair={'yes' if result.get('repair') or prompts else 'no'} sheets={len(sheets)} "
            f"hidden={sum(not s.get('visible', True) for s in sheets)} charts={len(charts)} pictures={pictures}"
            + (f" types={kinds}" if kinds else "") + (f" prompts={prompts[:2]}" if prompts else "")
            + f" ({result.get('ms', 0)} ms)")


# ---- subcommands ---------------------------------------------------------------------------------------------------


def make_fixtures(out: Path, report: Report, only: str | None = None) -> dict:
    out.mkdir(parents=True, exist_ok=True)
    found = versions(report)
    manifest: dict = {
        "tool": "py -3.12 -I .python/office_check.py make-fixtures",
        "generated": datetime.date.today().isoformat(),
        "programs": {k: v for k, v in found.items() if v},
        "expected": {"features_cells": expected_cells()},
        "spec": SPEC,
        "files": {},
    }
    with tempfile.TemporaryDirectory(prefix="tally-office-png-") as directory:
        png = Path(directory) / "tally-picture.png"
        png.write_bytes(png_bytes())
        for program in ("libreoffice", "excel"):
            if only and only != program:
                continue
            if not found.get(program):
                report.line("NOT_RUN", f"fixtures-{program}", "program not available")
                continue
            results = run_worker(program, [{"op": "fixtures", "spec": SPEC, "out": str(out), "png": str(png)}])
            if isinstance(results, str) or "error" in results[0]:
                reason = results if isinstance(results, str) else f"{results[0]['error']} {results[0].get('trace') or results[0].get('line', '')}"
                report.line("FAIL", f"fixtures-{program}", reason[:500])
                continue
            files = results[0]["files"]
            for name in files:
                path = out / name
                entry = {"program": found[program], "bytes": path.stat().st_size, "sha256": sha256(path)}
                if name.endswith(".ods"):
                    entry["encryption"] = encryption_of(path)
                manifest["files"][name] = entry
            report.line("PASS", f"fixtures-{program}", f"{len(files)} files in {results[0]['ms']} ms: {', '.join(files)}")
    previous = out / "manifest.json"
    if only and previous.is_file():
        old = json.loads(previous.read_text(encoding="utf-8"))
        old["files"].update(manifest["files"])
        old["programs"].update(manifest["programs"])
        manifest["files"], manifest["programs"] = old["files"], old["programs"]
    manifest["files"] = dict(sorted(manifest["files"].items()))
    previous.write_text(json.dumps(manifest, ensure_ascii=False, indent=1) + "\n", encoding="utf-8", newline="\n")
    (out / "README.md").write_text(readme(manifest), encoding="utf-8", newline="\n")
    return manifest


def readme(manifest: dict) -> str:
    lines = [
        "# Office fixtures (roadmap P6.4, D242, D256)",
        "",
        "Generated by `py -3.12 -I .python/office_check.py make-fixtures`; do not edit. `manifest.json` holds the spec both",
        "programs built from, the expected values, the program versions, the SHA-256 of every file and the encryption",
        "parameters read from each ods manifest. Regenerating changes the bytes (both programs write timestamps), so the",
        "files are replaced only together with `manifest.json`.",
        "",
        "zh-CN: 由 `py -3.12 -I .python/office_check.py make-fixtures` 生成, 不要手改. `manifest.json` 记录两个程序共用的规格, 期望值,",
        "程序版本, 每个文件的 SHA-256 以及从 ods 清单读出的加密参数. 重新生成会改变字节 (两个程序都写时间戳), 所以文件只与",
        "`manifest.json` 一起替换.",
        "",
        "| File | Program | Bytes | Encryption |",
        "| --- | --- | --- | --- |",
    ]
    for name, entry in manifest["files"].items():
        enc = entry.get("encryption")
        enc_text = "-" if not enc else ", ".join(f"{k}={v}" for k, v in enc.items())
        lines.append(f"| `{name}` | {entry['program']} | {entry['bytes']} | {enc_text} |")
    return "\n".join(lines) + "\n"


def inspect_jobs(args, file: Path) -> dict:
    cells = [c.split("=", 1)[0] for c in args.cell or []]
    if args.spec == "features":
        cells += list(expected_cells())
    job = {"op": "inspect", "file": str(file.resolve()), "cells": sorted(set(cells))}
    if args.password:
        job["password"] = args.password
    if args.rules:
        job["rules"] = True
    if args.validation:
        job["validations"] = args.validation
    if args.display:
        job["display"] = args.display
    if getattr(args, "recalc", False):
        job["recalc"] = True
    return job


def judge_inspect(report: Report, program: str, file: Path, result: dict, args) -> None:
    item = f"inspect[{program}] {file.name}"
    if "error" in result and "opened" not in result:
        report.line("FAIL", item, result["error"][:300])
        return
    if args.expect_refused:
        report.check(item, not result.get("opened"), "refused as expected" if not result.get("opened") else "opened although it should not")
        return
    opened, prompts = result.get("opened"), result.get("prompts") or []
    problems = []
    if not opened:
        problems.append("not opened")
    if result.get("repair") or prompts:
        problems.append("repair or prompt")
    expected = {}
    for spec in args.cell or []:
        if "=" in spec:
            ref, value = spec.split("=", 1)
            try:
                expected[ref] = float(value)
            except ValueError:
                expected[ref] = {"true": True, "false": False}.get(value.lower(), value)
    if args.spec == "features":
        expected.update(expected_cells())
    for ref, value in expected.items():
        info = (result.get("cells") or {}).get(ref, {"error": "not read"})
        if not matches(value, info):
            problems.append(f"{ref}={info.get('value', info.get('text', info.get('error')))!r} want {value!r}")
    charts = all_charts(program, result) if opened else []
    if args.charts is not None and len(charts) != args.charts:
        problems.append(f"charts={len(charts)} want {args.charts}")
    if args.spec in ("charts", "charts_3d") and opened:
        problems += compare_charts(SPEC[args.spec], charts, producer_of(file), program, file.suffix.lower() == ".ods")
    if args.spec == "features" and opened:
        sheets = result.get("sheets", [])
        names = [s["name"] for s in sheets]
        if names != FEATURES["sheets"]:
            problems.append(f"sheets={names}")
        elif sheets[2].get("visible"):
            problems.append("Hidden sheet visible")
        if sheets and sheets[0].get("pictures", 0) < 1:
            problems.append("no picture")
        want_charts = getattr(args, "charts_on_values", 1)
        if sheets and len(sheets[0].get("charts", [])) != want_charts:
            problems.append(f"charts on Values={len(sheets[0].get('charts', []))} want {want_charts}")
    report.check(item, not problems, describe(program, result) + (f" problems={problems[:6]}" if problems else ""))


def cmd_inspect(args) -> int:
    report = Report()
    file = Path(args.file)
    programs = ["libreoffice", "excel"] if args.with_ == "both" else [args.with_]
    for program in programs:
        results = run_worker(program, [inspect_jobs(args, file)])
        if isinstance(results, str):
            report.line("NOT_RUN", f"inspect[{program}] {file.name}", results)
            continue
        if args.json:
            print(json.dumps(results[0], ensure_ascii=False, indent=1))
        judge_inspect(report, program, file, results[0], args)
    return report.exit_code()


def cmd_convert(args) -> int:
    report = Report()
    file = Path(args.file).resolve()
    out = Path(args.out).resolve() if args.out else file.parent
    results = run_worker(args.with_, [{"op": "convert", "file": str(file), "to": args.to, "out": str(out)}])
    if isinstance(results, str):
        report.line("NOT_RUN", f"convert[{args.with_}] {file.name}", results)
    else:
        r = results[0]
        files = r.get("files", [])
        sizes = [(out / f).stat().st_size for f in files if (out / f).is_file()]
        report.check(f"convert[{args.with_}] {file.name} -> {args.to}", bool(r.get("ok")) and all(sizes),
                     f"files={files} bytes={sizes} ({r.get('ms', 0)} ms)" + (f" error={r['error'][:200]}" if "error" in r else ""))
    return report.exit_code()


class Args(argparse.Namespace):
    pass


def pdf_pages(path: Path) -> int:
    import re
    data = path.read_bytes()
    return len(re.findall(rb"/Type\s*/Page(?![a-zA-Z])", data))


def selftest(fixtures: Path | None = None) -> int:
    """Fixtures into a temporary folder (or the checked-in ones of --fixtures, digests checked first), then one batch of
    jobs per program (one office start each)."""
    report = Report()
    with tempfile.TemporaryDirectory(prefix="tally-office-selftest-") as directory:
        if fixtures is None:
            out = Path(directory) / "fixtures"
            manifest = make_fixtures(out, report)
        else:
            out = fixtures.resolve()
            manifest = json.loads((out / "manifest.json").read_text(encoding="utf-8"))
            manifest["programs"] = {k: v for k, v in versions(report).items() if v}
            for name, entry in manifest["files"].items():
                actual = sha256(out / name) if (out / name).is_file() else "missing"
                report.check(f"digest {name}", actual == entry["sha256"], actual[:16])
        files = manifest["files"]
        convert_out = Path(directory) / "converted"
        plan: dict[str, list[tuple[dict, object]]] = {"libreoffice": [], "excel": []}

        def judge_with(program: str, file: Path, args) -> object:
            return lambda r: judge_inspect(report, program, file, r, args)

        for name in files:
            spec = "features" if "features" in name else ("charts_3d" if "charts-3d" in name else ("charts" if "charts" in name else None))
            if not spec:
                continue
            for program in plan:
                args = Args(cell=None, spec=spec, password=None, rules=False, validation=None, display=None,
                            charts=len(SPEC[spec]) if spec == "charts" else None, expect_refused=False)
                plan[program].append((inspect_jobs(args, out / name), judge_with(program, out / name, args)))
        password = ENCRYPTED["password"]
        for name, entry in files.items():
            if not entry.get("encryption"):
                continue
            report.line("INFO", f"encryption {name}", ", ".join(f"{k}={v}" for k, v in entry["encryption"].items()))
            args = Args(cell=[f"Secret!A1={ENCRYPTED['cells'][0]['value']}", "Secret!B1=42"], spec=None, password=password,
                        rules=False, validation=None, display=None, charts=None, expect_refused=False)
            plan["libreoffice"].append((inspect_jobs(args, out / name), judge_with("libreoffice", out / name, args)))
            wrong = Args(cell=None, spec=None, password="wrong-password", rules=False, validation=None, display=None,
                         charts=None, expect_refused=True)
            plan["libreoffice"].append((inspect_jobs(wrong, out / name),
                                        lambda r, n=name: report.check(f"wrong-password[libreoffice] {n}", not r.get("opened"),
                                                                       "refused" if not r.get("opened") else "opened with a wrong password")))
            # Excel cannot open password-protected ods at all; recorded only. zh-CN: Excel 打不开加密 ods, 只记录.
            plan["excel"].append((inspect_jobs(args, out / name),
                                  lambda r, n=name: report.line("INFO", f"inspect[excel] {n}", describe("excel", r))))

        def judge_convert(program: str, name: str, fmt: str):
            def judge(r: dict) -> None:
                produced = [convert_out / program / f for f in r.get("files", [])]
                ok = bool(r.get("ok")) and bool(produced) and all(p.is_file() and p.stat().st_size > 0 for p in produced)
                detail = f"files={[p.name for p in produced]}"
                if ok and fmt == "csv":
                    first = next((p for p in produced if "Values" in p.name), produced[0])
                    ok = "1234.5" in first.read_text(encoding="utf-8-sig", errors="replace")
                    detail += f" values-csv-has-1234.5={ok}"
                if ok and fmt == "pdf":
                    detail += f" pages={pdf_pages(produced[0])}"
                report.check(f"convert[{program}] {name} -> {fmt}", ok, detail + (f" error={r['error'][:200]}" if "error" in r else ""))
            return judge

        for program, name in (("libreoffice", "lo-features.ods"), ("excel", "excel-features.ods")):
            if name in files:
                for fmt in ("pdf", "csv", "xlsx"):
                    plan[program].append(({"op": "convert", "file": str(out / name), "to": fmt, "out": str(convert_out / program)},
                                          judge_convert(program, name, fmt)))
        # Negative control: a chart part with a value the schema does not allow. Excel must refuse it as needing
        # repair (the good files above open, so a refusal is not a false alarm); LibreOffice is only recorded.
        # zh-CN: 反例: 图表部件含 schema 不允许的取值, Excel 必须拒绝 (需要修复; 上面的正常文件能打开, 所以拒绝不是误报);
        # LibreOffice 只记录.
        source = out / "excel-charts.xlsx"
        if source.is_file():
            broken = Path(directory) / "broken-chart.xlsx"
            corrupt_chart(source, broken)
            job = {"op": "inspect", "file": str(broken), "cells": []}
            plan["excel"].append((job, lambda r: report.check("repair-detection[excel] broken-chart.xlsx",
                                                              not r.get("opened") and bool(r.get("repair")),
                                                              f"opened={r.get('opened')} repair={r.get('repair')}")))
            plan["libreoffice"].append((job, lambda r: report.line("INFO", "repair-detection[libreoffice] broken-chart.xlsx",
                                                                   describe("libreoffice", r))))
        for program, items in plan.items():
            if not manifest["programs"].get(program):
                report.line("NOT_RUN", f"selftest[{program}]", f"{len(items)} items: program not available")
                continue
            results = run_worker(program, [job for job, _ in items])
            if isinstance(results, str):
                report.line("NOT_RUN", f"selftest[{program}]", f"{len(items)} items: {results}")
                continue
            for (_, judge), result in zip(items, results):
                judge(result)
    report.summary("selftest")
    return report.exit_code()


def corrupt_chart(source: Path, target: Path) -> None:
    with zipfile.ZipFile(source) as src, zipfile.ZipFile(target, "w", zipfile.ZIP_DEFLATED) as dst:
        for info in src.infolist():
            data = src.read(info.filename)
            if info.filename == "xl/charts/chart1.xml":
                # Excel skips unknown elements in a chart part silently, but a value outside the schema enumeration
                # (or malformed XML) makes it ask for repair. zh-CN: Excel 会静默跳过图表部件里的未知元素, 但超出 schema
                # 枚举的取值 (或残缺的 XML) 会让它要求修复.
                data = data.replace(b'<c:barDir val="col"/>', b'<c:barDir val="sideways"/>', 1)
            dst.writestr(info, data)


# ---- check-e4: the three 1.0.0 inspection sets ---------------------------------------------------------------------
# What the READMEs of RulesE4SamplesTest, CsvE4SamplesTest and CryptoE4SamplesTest (roadmap P2.5 / P2.6 / P2.7) say must
# be seen, checked in Excel without a person: displayed fills and fonts of the conditional formats (Range.DisplayFormat),
# the rule list, every validation, the decoded csv text and the password behaviour. Data bars and icon sets are not part
# of DisplayFormat, so only their rules are checked; WPS stays with the maintainer.
# zh-CN: RulesE4SamplesTest, CsvE4SamplesTest 与 CryptoE4SamplesTest 的 README (路线图 P2.5 / P2.6 / P2.7) 写明应看到的内容, 这里
# 不经人工在 Excel 中核对: 条件格式的显示填充与字体 (Range.DisplayFormat), 规则清单, 每条数据有效性, csv 解码后的文字, 密码行为.
# 数据条与图标集不在 DisplayFormat 里, 只核对规则; WPS 一侧仍由维护者目检.

NO_FILL = "#FFFFFF"
PINK, BLUE, GREEN, YELLOW = "#FFC7CE", "#9BC2E6", "#C6EFCE", "#FFEB9C"
# xls keeps only the 56-colour palette; these are the nearest entries Excel shows. zh-CN: xls 只有 56 色调色板, 这是 Excel
# 显示的最接近的颜色.
PINK_XLS, GREEN_XLS = "#FF99CC", "#CCFFCC"


def e4_rules_expected(xls: bool) -> dict[str, tuple[str, bool, bool]]:
    """Cell -> (fill, bold, italic) the README of RulesE4SamplesTest describes."""
    out: dict[str, tuple[str, bool, bool]] = {}
    for v in range(1, 11):
        row = v + 1
        if xls:
            # README: 3 - 7 pink bold, 6 7 not italic; 8 9 10 italic only (the first rule that holds wins in xls, D86).
            out[f"A{row}"] = (PINK_XLS if 3 <= v <= 7 else NO_FILL, 3 <= v <= 7, v >= 8)
        else:
            fill = BLUE if v >= 9 else (PINK if 3 <= v <= 7 else NO_FILL)
            out[f"A{row}"] = (fill, 3 <= v <= 7, v in (6, 7, 8))
        out[f"B{row}"] = ((GREEN_XLS if xls else GREEN) if v % 2 == 0 else NO_FILL, False, False)
        if not xls:
            out[f"C{row}"] = (YELLOW if v >= 8 else NO_FILL, False, False)
    if not xls:
        for i, v in enumerate([1, 1, 2, 3, 3, 4, 5, 5, 6, 7]):
            out[f"D{i + 2}"] = (PINK if v in (1, 3, 5) else NO_FILL, False, False)
            out[f"E{i + 2}"] = (GREEN if v in (2, 4, 6, 7) else NO_FILL, False, False)
    return out


E4_VALIDATIONS = {  # cell: (Type, Operator or None, AlertStyle, extra checks)
    "J2": (3, None, 1, {"Formula1": "是,否,待定", "InputTitle": "选择", "ErrorTitle": "无效"}),
    "K2": (3, None, 1, {"Formula1": "=$T$2:$T$4"}),
    "L2": (1, 1, 2, {"Formula1": "1", "Formula2": "10"}),
    "M2": (2, 5, 3, {"Formula1": "0.5"}),
    "N2": (4, 1, 1, {}),
    "O2": (5, 8, 1, {}),
    "P2": (6, 8, 1, {"Formula1": "5", "IgnoreBlank": False}),
    "Q2": (7, None, 1, {"Formula1": "=ISNUMBER(Q2)"}),
    "R2": (0, None, None, {"InputTitle": "提示", "ShowError": False}),
}

E4_CSV = {"A1": "编号", "B1": "姓名", "C1": "城市", "D1": "金额", "E1": "备注", "F1": "日期",
          "B2": "张三", "E2": "含逗号, 的备注", "E3": "他说 \"你好\"", "E4": "第一行\n第二行", "E5": "繁體字 與 かな", "B6": "Smith"}
E4_CRYPTO = {"加密样例!A1": "编号", "加密样例!B2": "张三", "加密样例!C2": 1234.5, "加密样例!B4": "繁體字 與 かな",
             "加密样例!C4": -17.0, "Second!A1": "第二个工作表 / second sheet"}
E4_PASSWORD = "Tally-E4-2026"


def check_e4(base: Path) -> int:
    report = Report()
    folders = {"rules": base / "rules", "csv": base / "csv", "crypto": base / "crypto"}
    plan: list[tuple[dict, object]] = []

    def find(group: str, name: str) -> Path | None:
        for candidate in (folders[group] / name, base / name):
            if candidate.is_file():
                return candidate.resolve()
        report.line("NOT_RUN", f"e4 {name}", "sample missing; regenerate it with the E4 sample test")
        return None

    for name in ("e4-rules.xlsx", "e4-rules.xls"):
        path = find("rules", name)
        if not path:
            continue
        xls = name.endswith(".xls")
        job = {"op": "inspect", "file": str(path), "cells": [], "rules": True,
               "validations": [f"Sheet1!{ref}" for ref in E4_VALIDATIONS],
               "display": ["Sheet1!A2:H11"]}

        def judge_rules(r: dict, name=name, xls=xls) -> None:
            if not r.get("opened"):
                report.check(f"e4 {name} open", False, describe("excel", r))
                return
            report.check(f"e4 {name} open", True, "opened=yes repair=no")
            sheet = r["sheets"][0]
            rules = sheet.get("rules", [])
            types = sorted(rule["type"] for rule in rules)
            want = 3 if xls else 10
            stop = [rule for rule in rules if rule.get("StopIfTrue")]
            detail = f"rules={len(rules)} types={types}"
            ok = len(rules) == want
            if not xls:
                ok = ok and 4 in types and 6 in types and 3 in types and any(rule.get("IconSet") == 1 for rule in rules)
                ok = ok and len(stop) == 1 and stop[0]["applies"] == "A2:A11"
                detail += f" stopIfTrue={[s['applies'] for s in stop]} iconSet={[x.get('IconSet') for x in rules if x['type'] == 6]}"
            report.check(f"e4 {name} rules", ok, detail)
            shown = {c["ref"]: c for c in (r.get("display") or {}).get("Sheet1!A2:H11", [])}
            wrong = []
            for ref, (fill, bold, italic) in e4_rules_expected(xls).items():
                c = shown.get(ref)
                if c is None or c["fill"] != fill or c["bold"] != bold or c["italic"] != italic:
                    wrong.append(f"{ref}={c and (c['text'], c['fill'], c['bold'], c['italic'])}")
            if not xls:
                for ref, fill in (("F2", "#F8696B"), ("F11", "#63BE7B")):
                    if shown.get(ref, {}).get("fill") != fill:
                        wrong.append(f"{ref} fill={shown.get(ref, {}).get('fill')} want {fill}")
            italic_67 = [shown.get(f"A{v + 1}", {}).get("italic") for v in (6, 7)]
            report.check(f"e4 {name} displayed formats", not wrong,
                         f"checked={len(e4_rules_expected(xls)) + (0 if xls else 2)} A7/A8 italic={italic_67}"
                         + (f" wrong={wrong[:6]}" if wrong else ""))
            bad = []
            for ref, (kind, operator, alert, extra) in E4_VALIDATIONS.items():
                v = (r.get("validations") or {}).get(f"Sheet1!{ref}", {})
                if v.get("Type") != kind or (operator is not None and v.get("Operator") != operator) or \
                        (alert is not None and v.get("AlertStyle") != alert):
                    bad.append(f"{ref} type={v.get('Type')} op={v.get('Operator')} alert={v.get('AlertStyle')}")
                    continue
                for key, value in extra.items():
                    got = v.get(key)
                    if isinstance(value, str) and isinstance(got, str):
                        same = got.replace(" ", "") == value.replace(" ", "")
                    else:
                        same = got == value or (isinstance(value, str) and str(got) == value)
                    if not same:
                        bad.append(f"{ref} {key}={got!r} want {value!r}")
            report.check(f"e4 {name} validations", not bad, f"checked={len(E4_VALIDATIONS)}" + (f" wrong={bad[:5]}" if bad else ""))

        plan.append((job, judge_rules))
    for name in ("e4-utf8-bom-comma.csv", "e4-gb18030-comma.csv", "e4-utf16le-tab.csv"):
        path = find("csv", name)
        if not path:
            continue
        sheet = path.stem
        job = {"op": "inspect", "file": str(path), "cells": [f"{sheet}!{ref}" for ref in E4_CSV]}

        def judge_csv(r: dict, name=name, sheet=sheet, how="open") -> None:
            if not r.get("opened"):
                report.check(f"e4 {name} ({how})", False, describe("excel", r))
                return
            used = r["sheets"][0].get("used", {})
            wrong = [f"{ref}={(r['cells'].get(f'{sheet}!{ref}') or {}).get('text')!r}" for ref, value in E4_CSV.items()
                     if str((r["cells"].get(f"{sheet}!{ref}") or {}).get("text", "")).replace("\r\n", "\n") != value]
            ok = not wrong and used.get("rows") == 6 and used.get("columns") == 6
            report.check(f"e4 {name} ({how})", ok, f"used={used.get('rows')}x{used.get('columns')} checked={len(E4_CSV)} cells"
                         + (f" wrong={wrong[:4]}" if wrong else ""))

        # Workbooks.Open is what a double-click does; OpenText with the code page tells a wrong file from a decoding
        # choice of Excel. zh-CN: Workbooks.Open 相当于双击; 指定代码页的 OpenText 用来区分文件本身错误与 Excel 的解码选择.
        plan.append((job, judge_csv))
        if "gb18030" in name:
            plan.append(({**job, "origin": 936}, lambda r, name=name, sheet=sheet: judge_csv(r, name, sheet, "OpenText 936")))
    for name in ("e4-encrypted-agile.xlsx", "e4-encrypted-cryptoapi.xls"):
        path = find("crypto", name)
        if not path:
            continue
        plan.append(({"op": "inspect", "file": str(path), "cells": [], "password": "wrong-password"},
                     lambda r, name=name: report.check(f"e4 {name} wrong password", not r.get("opened"),
                                                       "refused" if not r.get("opened") else "opened")))

        def judge_crypto(r: dict, name=name) -> None:
            wrong = [ref for ref, value in E4_CRYPTO.items() if not matches(value, (r.get("cells") or {}).get(ref, {"error": "-"}))]
            names = [s["name"] for s in r.get("sheets", [])]
            report.check(f"e4 {name} password", bool(r.get("opened")) and not wrong and names == ["加密样例", "Second"],
                         f"opened={'yes' if r.get('opened') else 'no'} sheets={names} checked={len(E4_CRYPTO)} cells"
                         + (f" wrong={wrong}" if wrong else "") + (f" error={r.get('error', '')[:120]}" if not r.get("opened") else ""))

        plan.append(({"op": "inspect", "file": str(path), "cells": list(E4_CRYPTO), "password": E4_PASSWORD}, judge_crypto))
    if plan:
        results = run_worker("excel", [job for job, _ in plan])
        if isinstance(results, str):
            report.line("NOT_RUN", "e4 excel", f"{len(plan)} items: {results}")
        else:
            for (_, judge), result in zip(plan, results):
                judge(result)
    report.line("NOT_RUN", "e4 wps", "WPS is not automated; the maintainer opens the samples once in WPS")
    report.summary("check-e4")
    return report.exit_code()


ODS_PASSWORD = "Tally-ODS-2026"


def check_ods(base: Path) -> int:
    """The ods samples of OdsOfficeSamplesTest (roadmap P7.2 / P7.3) in both programs.

    The two feature round trips with the feature spec (the chart on Values is kept since roadmap P7.6), the two chart
    round trips with the chart spec (the eleven charts of the fixtures), the charts added with addChart (one per chart
    type, also converted to pdf by LibreOffice), each formula file of checks.txt recalculated with its expected results
    (the encrypted one in LibreOffice only, with the test password, and refused there with a wrong one; Excel opens no
    password-protected ods, so it must refuse the file), and the formula file converted to csv by LibreOffice.
    zh-CN: OdsOfficeSamplesTest 写出的 ods 样本 (路线图 P7.2 / P7.3 / P7.6) 在两个程序中核对: 两个功能往返文件按功能规格核对 (Values 上的
    图表自路线图 P7.6 起保留), 两个图表往返文件按图表规格核对 (夹具中的 11 个图表), 用 addChart 添加的图表 (每种图表类型一个, 并由
    LibreOffice 转成 pdf), checks.txt 中的每个公式文件重算后核对期望结果 (加密文件用测试密码, 错误密码必须被拒绝), 以及公式文件由
    LibreOffice 转成 csv. 加密文件只在 LibreOffice 中核对 (测试密码打开, 错误密码被拒绝); Excel 打不开任何带密码的 ods, 所以要求它拒绝该文件.
    """
    report = Report()
    checks: dict[str, list[str]] = {}
    listing = base / "checks.txt"
    if not listing.is_file():
        report.line("NOT_RUN", "ods checks.txt", "missing; write the samples with OdsOfficeSamplesTest (TALLY_ODS_DIR)")
        return report.exit_code()
    for line in listing.read_text(encoding="utf-8").splitlines():
        if "|" in line:
            name, spec = line.split("|", 1)
            checks.setdefault(name, []).append(spec)

    def run(name: str, programs=("libreoffice", "excel"), **options) -> None:
        file = base / name
        if not file.is_file():
            report.line("NOT_RUN", f"ods {name}", "sample missing")
            return
        args = Args(cell=None, spec=None, charts=None, rules=False, validation=None, display=None,
                    expect_refused=False, recalc=False, password=None, charts_on_values=1)
        for key, value in options.items():
            setattr(args, key, value)
        for program in programs:
            results = run_worker(program, [inspect_jobs(args, file)])
            if isinstance(results, str):
                report.line("NOT_RUN", f"inspect[{program}] {name}", results)
            elif args.expect_refused:
                # A refusal may come back as an error without an opened flag. zh-CN: 拒绝打开时结果可能只有错误而没有 opened 标记.
                opened = results[0].get("opened")
                report.check(f"refused[{program}] {name}", not opened, "refused" if not opened else f"opened with password {args.password!r}")
            else:
                judge_inspect(report, program, file, results[0], args)

    for name in ("plugin-roundtrip-lo-features.ods", "plugin-roundtrip-excel-features.ods"):
        run(name, spec="features", charts_on_values=1)
    for name in ("plugin-roundtrip-lo-charts.ods", "plugin-roundtrip-excel-charts.ods"):
        run(name, spec="charts", charts=len(SPEC["charts"]))
    added = base / "plugin-charts.ods"
    if added.is_file():
        added_count = sum(1 for line in checks.get(added.name, []) if line.startswith("chart="))
        run(added.name, charts=added_count)
        out = base / "pdf"
        out.mkdir(exist_ok=True)
        results = run_worker("libreoffice", [{"op": "convert", "file": str(added.resolve()), "to": "pdf", "out": str(out.resolve())}])
        if isinstance(results, str):
            report.line("NOT_RUN", f"convert[libreoffice] {added.name} -> pdf", results)
        else:
            files = [out / f for f in results[0].get("files", []) if (out / f).is_file()]
            data = b"".join(f.read_bytes() for f in files)
            pages = sum(pdf_pages(f) for f in files)
            report.check(f"convert[libreoffice] {added.name} -> pdf", bool(results[0].get("ok")) and bool(data),
                         f"charts={added_count} files={[f.name for f in files]} bytes={len(data)} pages={pages}")
    else:
        report.line("NOT_RUN", "ods plugin-charts.ods", "sample missing")
    for name, cells in checks.items():
        cells = [c for c in cells if not c.startswith("chart=")]
        if not cells:
            continue
        password = ODS_PASSWORD if "encrypted" in name else None
        if password:
            run(name, ("libreoffice",), cell=cells, recalc=True, password=password)
            run(name, ("libreoffice",), password="wrong-" + password, expect_refused=True)
            run(name, ("excel",), password=password, expect_refused=True)
        else:
            run(name, cell=cells, recalc=True)
    formulas = base / "plugin-formulas.ods"
    if formulas.is_file():
        out = base / "csv"
        out.mkdir(exist_ok=True)
        results = run_worker("libreoffice", [{"op": "convert", "file": str(formulas.resolve()), "to": "csv", "out": str(out.resolve())}])
        if isinstance(results, str):
            report.line("NOT_RUN", "convert[libreoffice] plugin-formulas.ods -> csv", results)
        else:
            files = results[0].get("files", [])
            text = "".join((out / f).read_text(encoding="utf-8", errors="replace") for f in files if (out / f).is_file())
            report.check("convert[libreoffice] plugin-formulas.ods -> csv", bool(results[0].get("ok")) and bool(text.strip()),
                         f"files={files} chars={len(text)}")
    report.summary("check-ods")
    return report.exit_code()


def main() -> int:
    # Piped output (sessions, logs) is UTF-8 whatever the ANSI code page; a console keeps its own Unicode output.
    # zh-CN: 管道输出 (会话, 日志) 一律 UTF-8, 与 ANSI 代码页无关; 控制台保持自己的 Unicode 输出.
    if not sys.stdout.isatty():
        sys.stdout.reconfigure(encoding="utf-8", errors="backslashreplace")
    parser = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    sub = parser.add_subparsers(dest="command", required=True)
    sub.add_parser("probe")
    fixtures = sub.add_parser("make-fixtures")
    fixtures.add_argument("--out", type=Path, default=DEFAULT_OUT)
    fixtures.add_argument("--only", choices=("libreoffice", "excel"))
    convert = sub.add_parser("convert")
    convert.add_argument("file")
    convert.add_argument("--to", required=True, choices=("pdf", "csv", "xlsx", "ods"))
    convert.add_argument("--with", dest="with_", default="libreoffice", choices=("libreoffice", "excel"))
    convert.add_argument("--out")
    inspect = sub.add_parser("inspect")
    inspect.add_argument("file")
    inspect.add_argument("--with", dest="with_", default="both", choices=("libreoffice", "excel", "both"))
    inspect.add_argument("--password")
    inspect.add_argument("--cell", action="append", help="SHEET!A1 or SHEET!A1=EXPECTED (number, true / false or text)")
    inspect.add_argument("--spec", choices=("features", "charts", "charts_3d"))
    inspect.add_argument("--charts", type=int, help="expected chart count over all sheets")
    inspect.add_argument("--rules", action="store_true", help="Excel: list the conditional formats of every sheet")
    inspect.add_argument("--validation", action="append", help="Excel: SHEET!A1 whose validation to read")
    inspect.add_argument("--display", action="append", help="Excel: SHEET!A1:B2 whose displayed fill and font to read")
    inspect.add_argument("--expect-refused", action="store_true", help="pass when the program refuses to open the file")
    inspect.add_argument("--recalc", action="store_true",
                         help="recalculate every formula before reading (finds formulas the program could not parse)")
    inspect.add_argument("--json", action="store_true", help="also print the raw result")
    e4 = sub.add_parser("check-e4")
    e4.add_argument("dir", type=Path, help="folder with the rules / csv / crypto samples of the three E4 sample tests")
    ods = sub.add_parser("check-ods")
    ods.add_argument("dir", type=Path, help="folder OdsOfficeSamplesTest wrote (TALLY_ODS_DIR)")
    selftest_parser = sub.add_parser("selftest")
    selftest_parser.add_argument("--fixtures", type=Path, help="check the fixtures of this folder instead of fresh ones")
    args = parser.parse_args()
    if args.command == "probe":
        report = Report()
        found = versions(report)
        soffice = find_soffice()
        report.line("INFO", "paths", f"soffice={soffice} excel-com={'yes' if excel_registered() else 'no'}")
        return 0 if all(found.values()) else 2
    if args.command == "make-fixtures":
        report = Report()
        make_fixtures(args.out.resolve(), report, args.only)
        return report.exit_code()
    if args.command == "convert":
        return cmd_convert(args)
    if args.command == "inspect":
        return cmd_inspect(args)
    if args.command == "check-e4":
        return check_e4(args.dir)
    if args.command == "check-ods":
        return check_ods(args.dir)
    return selftest(args.fixtures)


if __name__ == "__main__":
    sys.exit(main())
