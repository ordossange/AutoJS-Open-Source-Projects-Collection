#!/usr/bin/env python3
"""Export AutoJSON errors in a markdown format that is easy for an LLM to act on."""

from __future__ import annotations

import argparse
import json
from pathlib import Path


def export_errors(include_resolved: bool) -> None:
    context_file = Path(".autojson_debug_context.json")

    if not context_file.exists():
        print("No `.autojson_debug_context.json` found in the current directory.")
        return

    data = json.loads(context_file.read_text(encoding="utf-8"))

    all_errors = (data.get("frontend_errors", []) or []) + (data.get("backend_errors", []) or [])
    if not include_resolved:
        all_errors = [e for e in all_errors if (e.get("status") or "active") == "active"]

    all_errors.sort(key=lambda e: int(e.get("impact_score", 0) or 0), reverse=True)

    meta = data.get("meta", {}) or {}
    md = "# AutoJSON Error Report\n\n"
    md += f"- Environment: `{meta.get('environment', 'local')}`\n"
    md += f"- Last updated: `{meta.get('last_updated', 'unknown')}`\n"
    md += f"- Errors included: `{len(all_errors)}` ({'active+resolved' if include_resolved else 'active-only'})\n\n"

    crashes = [e for e in all_errors if (e.get("category") or "").lower() == "crash"]
    failures = [e for e in all_errors if (e.get("category") or "").lower() == "api_failure"]
    other = [e for e in all_errors if e not in crashes and e not in failures]

    def _section(title: str, items: list[dict], limit: int) -> str:
        if not items:
            return ""
        out = f"## {title} ({len(items)})\n\n"
        for err in items[:limit]:
            loc = f"{err.get('primary_file', 'unknown')}:{err.get('approx_line', '?')}"
            out += f"### {err.get('message', 'Unknown')}\n"
            out += f"- Impact: `{err.get('impact_score', 0)}/100`\n"
            out += f"- Status: `{err.get('status', 'active')}`\n"
            out += f"- Count: `{err.get('count', 1)}`\n"
            out += f"- Last seen: `{err.get('last_seen', 'unknown')}`\n"
            out += f"- Location: `{loc}`\n\n"
        return out

    md += _section("Crash-Level Errors", crashes, limit=10)
    md += _section("API Failures", failures, limit=10)
    md += _section("Other Errors", other, limit=10)

    output = Path("autojson_report.md")
    output.write_text(md, encoding="utf-8")
    print(f"Exported {len(all_errors)} errors to {output}")


def main() -> None:
    parser = argparse.ArgumentParser()
    parser.add_argument("--include-resolved", action="store_true", help="Include resolved errors in the report")
    args = parser.parse_args()
    export_errors(include_resolved=bool(args.include_resolved))


if __name__ == "__main__":
    main()
