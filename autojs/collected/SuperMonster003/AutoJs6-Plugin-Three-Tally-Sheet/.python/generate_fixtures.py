#!/usr/bin/env python3
"""Generate the csv / tsv / xlsx samples of samples/fixtures (roadmap D43, P0.4).

The samples feed the device regression scripts and the POI spike of roadmap P0.1 (cold open of a small workbook). They
are written with the standard library only: csv and tsv as plain text, xlsx as the smallest OOXML package Excel and POI
accept, zipped with fixed timestamps and attributes so the bytes are the same on every machine. The xls samples come
from the Gradle task `generateXlsFixtures` (POI on the JVM), because BIFF8 is not worth writing by hand.

Usage:
    py .python/generate_fixtures.py           write the files
    py .python/generate_fixtures.py --check   compare the checked-in files with a fresh generation (one PASS / FAIL line)

zh-CN: 生成 samples/fixtures 下的 csv / tsv / xlsx 样例 (路线图 D43, P0.4). 样例供真机回归脚本与路线图 P0.1 的 POI spike (冷启动打开小
工作簿) 使用. 只用标准库: csv 与 tsv 直接写文本, xlsx 写 Excel 与 POI 都接受的最小 OOXML 包, 压缩时固定时间戳与属性, 任何机器上字节
都相同. xls 样例来自 Gradle 任务 `generateXlsFixtures` (JVM 上的 POI), BIFF8 不值得手写.
用法: 不带参数写入文件; `--check` 与重新生成的结果比对 (输出一行 PASS / FAIL).
"""

from __future__ import annotations

import argparse
import io
import sys
import zipfile
from pathlib import Path
from xml.sax.saxutils import escape

ROOT = Path(__file__).resolve().parent.parent
FIXTURES = ROOT / "samples" / "fixtures"

ZIP_TIME = (1980, 1, 1, 0, 0, 0)

# Cell values: str is a shared string, bool a boolean, int / float a number, ("=", formula, cached) a formula with its
# cached numeric result, ("date", serial) a date serial with the built-in date format 14.
# zh-CN: 单元格取值: str 为共享字符串, bool 为布尔, int / float 为数字, ("=", 公式, 缓存值) 为带缓存数值的公式, ("date", 序列号) 为
# 使用内置日期格式 14 的日期序列号.
Row = list

SALES: list[Row] = [
    ["Item", "Quantity", "Price", "Paid", "Date"],
    ["Apple", 12, 3.5, True, ("date", 45000)],
    ["Banana", 30, 1.25, False, ("date", 45001)],
    ["橙子", 8, 4.0, True, ("date", 45002)],
    ["Total", ("=", "SUM(B2:B4)", 50), ("=", "SUMPRODUCT(B2:B4,C2:C4)", 111.5), "", ""],
]

NOTES: list[Row] = [
    ["Key", "Value"],
    ["empty", ""],
    ["multi line", "first line\nsecond line"],
    ["quote", 'say "hi"'],
]

NUMBERS: list[Row] = [["n", "square"]] + [[i, ("=", f"A{i + 1}*A{i + 1}", i * i)] for i in range(1, 21)]


def column_name(index: int) -> str:
    name = ""
    index += 1
    while index:
        index, remainder = divmod(index - 1, 26)
        name = chr(ord("A") + remainder) + name
    return name


class SharedStrings:

    def __init__(self) -> None:
        self.values: list[str] = []
        self.index: dict[str, int] = {}
        self.count = 0

    def add(self, value: str) -> int:
        self.count += 1
        if value not in self.index:
            self.index[value] = len(self.values)
            self.values.append(value)
        return self.index[value]

    def xml(self) -> str:
        items = "".join(
            f'<si><t xml:space="preserve">{escape(value)}</t></si>' if value != value.strip() or "\n" in value
            else f"<si><t>{escape(value)}</t></si>"
            for value in self.values
        )
        return (
            '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
            '<sst xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"'
            f' count="{self.count}" uniqueCount="{len(self.values)}">{items}</sst>'
        )


def sheet_xml(rows: list[Row], strings: SharedStrings) -> str:
    out = []
    for r, row in enumerate(rows, start=1):
        cells = []
        for c, value in enumerate(row):
            ref = f"{column_name(c)}{r}"
            if value == "":
                continue
            if isinstance(value, bool):
                cells.append(f'<c r="{ref}" t="b"><v>{int(value)}</v></c>')
            elif isinstance(value, (int, float)):
                cells.append(f'<c r="{ref}"><v>{value}</v></c>')
            elif isinstance(value, str):
                cells.append(f'<c r="{ref}" t="s"><v>{strings.add(value)}</v></c>')
            elif value[0] == "=":
                cells.append(f'<c r="{ref}"><f>{escape(value[1])}</f><v>{value[2]}</v></c>')
            elif value[0] == "date":
                cells.append(f'<c r="{ref}" s="1"><v>{value[1]}</v></c>')
            else:
                raise ValueError(value)
        out.append(f'<row r="{r}">{"".join(cells)}</row>')
    last = f"{column_name(max(len(row) for row in rows) - 1)}{len(rows)}"
    return (
        '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
        '<worksheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"'
        ' xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships">'
        f'<dimension ref="A1:{last}"/><sheetData>{"".join(out)}</sheetData></worksheet>'
    )


STYLES = (
    '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
    '<styleSheet xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main">'
    '<fonts count="1"><font><sz val="11"/><name val="Calibri"/><family val="2"/></font></fonts>'
    '<fills count="2"><fill><patternFill patternType="none"/></fill><fill><patternFill patternType="gray125"/></fill></fills>'
    '<borders count="1"><border><left/><right/><top/><bottom/><diagonal/></border></borders>'
    '<cellStyleXfs count="1"><xf numFmtId="0" fontId="0" fillId="0" borderId="0"/></cellStyleXfs>'
    '<cellXfs count="2"><xf numFmtId="0" fontId="0" fillId="0" borderId="0" xfId="0"/>'
    '<xf numFmtId="14" fontId="0" fillId="0" borderId="0" xfId="0" applyNumberFormat="1"/></cellXfs>'
    '<cellStyles count="1"><cellStyle name="Normal" xfId="0" builtinId="0"/></cellStyles>'
    '</styleSheet>'
)


def xlsx(sheets: list[tuple[str, list[Row]]]) -> bytes:
    strings = SharedStrings()
    worksheets = [sheet_xml(rows, strings) for _, rows in sheets]
    content_types = (
        '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
        '<Types xmlns="http://schemas.openxmlformats.org/package/2006/content-types">'
        '<Default Extension="rels" ContentType="application/vnd.openxmlformats-package.relationships+xml"/>'
        '<Default Extension="xml" ContentType="application/xml"/>'
        '<Override PartName="/xl/workbook.xml"'
        ' ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sheet.main+xml"/>'
        + "".join(
            f'<Override PartName="/xl/worksheets/sheet{i}.xml"'
            ' ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.worksheet+xml"/>'
            for i in range(1, len(sheets) + 1)
        )
        + '<Override PartName="/xl/styles.xml"'
        ' ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.styles+xml"/>'
        '<Override PartName="/xl/sharedStrings.xml"'
        ' ContentType="application/vnd.openxmlformats-officedocument.spreadsheetml.sharedStrings+xml"/>'
        '</Types>'
    )
    root_rels = (
        '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
        '<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">'
        '<Relationship Id="rId1"'
        ' Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/officeDocument"'
        ' Target="xl/workbook.xml"/></Relationships>'
    )
    workbook = (
        '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
        '<workbook xmlns="http://schemas.openxmlformats.org/spreadsheetml/2006/main"'
        ' xmlns:r="http://schemas.openxmlformats.org/officeDocument/2006/relationships"><sheets>'
        + "".join(
            f'<sheet name="{escape(name)}" sheetId="{i}" r:id="rId{i}"/>' for i, (name, _) in enumerate(sheets, start=1)
        )
        + "</sheets></workbook>"
    )
    count = len(sheets)
    workbook_rels = (
        '<?xml version="1.0" encoding="UTF-8" standalone="yes"?>\n'
        '<Relationships xmlns="http://schemas.openxmlformats.org/package/2006/relationships">'
        + "".join(
            f'<Relationship Id="rId{i}"'
            ' Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/worksheet"'
            f' Target="worksheets/sheet{i}.xml"/>'
            for i in range(1, count + 1)
        )
        + f'<Relationship Id="rId{count + 1}"'
        ' Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/styles" Target="styles.xml"/>'
        f'<Relationship Id="rId{count + 2}"'
        ' Type="http://schemas.openxmlformats.org/officeDocument/2006/relationships/sharedStrings"'
        ' Target="sharedStrings.xml"/></Relationships>'
    )
    parts = [
        ("[Content_Types].xml", content_types),
        ("_rels/.rels", root_rels),
        ("xl/workbook.xml", workbook),
        ("xl/_rels/workbook.xml.rels", workbook_rels),
        *((f"xl/worksheets/sheet{i}.xml", xml) for i, xml in enumerate(worksheets, start=1)),
        ("xl/styles.xml", STYLES),
        ("xl/sharedStrings.xml", strings.xml()),
    ]
    buffer = io.BytesIO()
    with zipfile.ZipFile(buffer, "w") as archive:
        for name, text in parts:
            info = zipfile.ZipInfo(name, date_time=ZIP_TIME)
            info.compress_type = zipfile.ZIP_DEFLATED
            info.create_system = 0
            info.external_attr = 0
            archive.writestr(info, text.encode("utf-8"), compresslevel=9)
    return buffer.getvalue()


def delimited(rows: list[Row], delimiter: str) -> bytes:
    def field(value) -> str:
        if isinstance(value, tuple):
            value = value[2] if value[0] == "=" else value[1]
        text = "TRUE" if value is True else "FALSE" if value is False else str(value)
        if any(ch in text for ch in (delimiter, '"', "\n", "\r")):
            text = '"' + text.replace('"', '""') + '"'
        return text

    return "".join(delimiter.join(field(value) for value in row) + "\r\n" for row in rows).encode("utf-8")


def outputs() -> dict[str, bytes]:
    irregular = [["a", "b", "c"], ["1"], ["2", "3", "4", "5"], [], ["x", "y"]]
    return {
        "minimal.xlsx": xlsx([("Sales", SALES)]),
        "multi-sheet.xlsx": xlsx([("Sales", SALES), ("Notes", NOTES), ("Numbers", NUMBERS)]),
        "sales.csv": delimited(SALES, ","),
        "sales.tsv": delimited(SALES, "\t"),
        "quoted.csv": delimited(NOTES, ","),
        "irregular.csv": delimited(irregular, ","),
    }


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__.split("\n", 1)[0])
    parser.add_argument("--check", action="store_true", help="compare instead of writing")
    args = parser.parse_args()
    generated = outputs()
    if args.check:
        stale = [name for name, data in generated.items()
                 if not (FIXTURES / name).is_file() or (FIXTURES / name).read_bytes() != data]
        print(f"{'FAIL' if stale else 'PASS'} fixtures: {len(generated) - len(stale)}/{len(generated)} up to date"
              + (f", stale: {', '.join(stale)}" if stale else ""))
        return 1 if stale else 0
    FIXTURES.mkdir(parents=True, exist_ok=True)
    for name, data in generated.items():
        (FIXTURES / name).write_bytes(data)
    print(f"PASS fixtures: wrote {len(generated)} files to {FIXTURES.relative_to(ROOT).as_posix()}")
    return 0


if __name__ == "__main__":
    sys.exit(main())
