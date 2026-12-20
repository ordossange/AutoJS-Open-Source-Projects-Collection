#!/usr/bin/env python3
"""Renders the README of every language from .readme and .changelog.

.readme/template_readme.md holds the layout and the code samples, .readme/common.json the links and
.readme/lang_<code>.json the text of one language; .changelog/lang_<code>.json holds the releases. The
output is .readme/README-<code>.md for every language and README.md in Simplified Chinese. Run it after
editing any of the sources; never edit the generated files.
"""
import json
import re
import sys
from pathlib import Path

ROOT = Path(__file__).resolve().parents[1]
README_DIR = ROOT / ".readme"
CHANGELOG_DIR = ROOT / ".changelog"
ROOT_LANGUAGE = "zh-Hans"
LANGUAGES = ["zh-Hans", "zh-Hant-HK", "zh-Hant-TW", "en", "fr", "es", "ru", "ar", "ja", "ko"]
PLACEHOLDER = re.compile(r"\{\{\s*([A-Za-z0-9_]+)\s*\}\}")


def load(path: Path) -> dict:
    return json.loads(path.read_text(encoding="utf-8"))


def render_value(value) -> str:
    if isinstance(value, list):
        return "\n".join(f"- {item}" for item in value)
    return str(value)


def substitute(text: str, values: dict, source: str) -> str:
    # Values may refer to other values (links inside sentences), so resolve until nothing changes.
    for _ in range(4):
        def replace(match):
            key = match.group(1)
            if key not in values:
                raise KeyError(f"{source}: no value for {{{{ {key} }}}}")
            return render_value(values[key])

        rendered = PLACEHOLDER.sub(replace, text)
        if rendered == text:
            return rendered
        text = rendered
    raise ValueError(f"{source}: placeholders do not settle")


def languages_list(names: dict, current: str) -> str:
    lines = []
    for code in LANGUAGES:
        target = "README.md" if code == ROOT_LANGUAGE else f".readme/README-{code}.md"
        link = f"[{names[code]}]({{{{ repo_url }}}}/blob/main/{target})"
        lines.append(f"- {link}" + (" [{{ text_current }}]" if code == current else ""))
    return "\n".join(lines)


def changelog(code: str, text: dict) -> str:
    data = load(CHANGELOG_DIR / f"lang_{code}.json")
    blocks = []
    for release in data["releases"]:
        lines = [f"##### v{release['version']} ({release['date']})", ""]
        for category in ("feature", "fix", "improvement", "dependency"):
            for item in release.get(category, []):
                lines.append(f"* `{text['label_' + category]}` {item}")
        blocks.append("\n".join(lines))
    return "\n\n".join(blocks)


def main() -> int:
    template = (README_DIR / "template_readme.md").read_text(encoding="utf-8")
    common = load(README_DIR / "common.json")
    texts = {code: load(README_DIR / f"lang_{code}.json") for code in LANGUAGES}
    names = {code: texts[code]["$name"] for code in LANGUAGES}
    for code in LANGUAGES:
        values = dict(common)
        values.update({key: value for key, value in texts[code].items() if not key.startswith("$")})
        values["placeholder_languages"] = languages_list(names, code)
        values["placeholder_changelog"] = changelog(code, texts[code])
        output = substitute(template, values, f"lang_{code}.json").rstrip() + "\n"
        (README_DIR / f"README-{code}.md").write_text(output, encoding="utf-8", newline="\n")
        if code == ROOT_LANGUAGE:
            (ROOT / "README.md").write_text(output, encoding="utf-8", newline="\n")
    print(f"Rendered {len(LANGUAGES)} READMEs.")
    return 0


if __name__ == "__main__":
    sys.exit(main())
