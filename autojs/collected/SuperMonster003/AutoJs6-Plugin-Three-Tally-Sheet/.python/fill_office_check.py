#!/usr/bin/env python3
"""Recalculates the filled workbooks of FillOfficeSamplesTest in Excel and LibreOffice (roadmap P9.2 - P9.4).

The test writes DIR/checks.json: every formula cell of every sample with the value POI evaluated. Each program opens
every sample once (one program start for all of them, through the workers of office_check.py), recalculates every
formula and reads the cells back; a sample passes when it opened without a repair prompt and every value matches.
Prints `PASS | FAIL | NOT_RUN <item>: <key numbers>` like office_check.py.

Usage:
    $env:TALLY_FILL_OFFICE_DIR='<dir>'; .\\gradlew.bat :app:testDebugUnitTest --tests '*FillOfficeSamplesTest*'
    py -3.12 -I .python/fill_office_check.py <dir> [--with excel|libreoffice|both]
Exit code: 0 when every item passed, 1 when an item failed, 2 when nothing failed but an item was not executed.

zh-CN: 在 Excel 与 LibreOffice 中重算 FillOfficeSamplesTest 写出的填充结果 (路线图 P9.2 - P9.4). 测试写出 DIR/checks.json: 每个样例的每个公式
单元格及 POI 求得的值. 每个程序打开全部样例 (经 office_check.py 的 worker, 所有样例只启动一次程序), 重算全部公式后读回单元格; 打开时没有修复
提示且每个值都一致时该样例通过. 输出格式同 office_check.py. 退出码: 全部通过为 0, 有失败为 1, 无失败但有未执行项为 2.
"""

from __future__ import annotations

import argparse
import json
import sys
from pathlib import Path

sys.path.insert(0, str(Path(__file__).resolve().parent))

import office_check  # noqa: E402


def main() -> int:
    parser = argparse.ArgumentParser(description=__doc__.split("\n\n")[0])
    parser.add_argument("dir", type=Path, help="the folder FillOfficeSamplesTest wrote (with checks.json)")
    parser.add_argument("--with", dest="with_", default="both", choices=("libreoffice", "excel", "both"))
    args = parser.parse_args()
    base = args.dir.resolve()
    files = json.loads((base / "checks.json").read_text(encoding="utf-8"))["files"]
    report = office_check.Report()
    programs = ["libreoffice", "excel"] if args.with_ == "both" else [args.with_]
    names = sorted(files)
    for program in programs:
        jobs = [{"op": "inspect", "file": str(base / name), "cells": sorted(files[name]["cells"]), "recalc": True} for name in names]
        results = office_check.run_worker(program, jobs)
        if isinstance(results, str):
            for name in names:
                report.line("NOT_RUN", f"recalc[{program}] {name}", results)
            continue
        for name, result in zip(names, results):
            item = f"recalc[{program}] {name}"
            if not result.get("opened"):
                report.line("FAIL", item, f"not opened: {str(result.get('error', ''))[:200]}")
                continue
            problems = []
            if result.get("repair") or result.get("prompts"):
                problems.append("repair or prompt")
            expected = files[name]["cells"]
            for ref, value in expected.items():
                info = (result.get("cells") or {}).get(ref, {"error": "not read"})
                if not office_check.matches(value, info):
                    problems.append(f"{ref}={info.get('value', info.get('text', info.get('error')))!r} want {value!r}")
            report.check(item, not problems, f"cells={len(expected)} ({result.get('ms', 0)} ms)" + (f" problems={problems[:6]}" if problems else ""))
    report.line("INFO", "summary", " ".join(f"{k}={v}" for k, v in report.counts.items() if k != "INFO"))
    return report.exit_code()


if __name__ == "__main__":
    sys.exit(main())
