#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""
scripts/check_syntax.py —— 语法检查

Auto.js 的 `ui.layout(<ScrollView>…</ScrollView>)` 和 `floaty.rawWindow(<vertical>…)`
是 E4X/XML 字面量，标准 JS 解析器不认。这里先把 XML 块替换成字符串，再交给 node --check。

用法：python scripts/check_syntax.py
"""
import os
import re
import subprocess
import sys
import tempfile

ROOT = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
MAIN = os.path.join(ROOT, 'main.js')


def main() -> int:
    src = open(MAIN, encoding='utf-8').read()
    stripped = re.sub(r'(?s)<(ScrollView|vertical)\b[^>]*>.*?</\1>', '"<XML>"', src)

    fd, tmp = tempfile.mkstemp(suffix='.js', text=True)
    try:
        with os.fdopen(fd, 'w', encoding='utf-8') as f:
            f.write(stripped)
        r = subprocess.run(['node', '--check', tmp], capture_output=True, text=True)
    finally:
        os.unlink(tmp)

    if r.returncode != 0:
        print('node --check: FAIL')
        print(r.stdout)
        print(r.stderr)
        return 1

    funcs = re.findall(r'^function\s+(\w+)', src, re.M)
    print('node --check: PASS')
    print(f'main.js: {src.count(chr(10)) + 1} 行, {len(funcs)} 个函数')
    print('函数:', ', '.join(funcs))
    return 0


if __name__ == '__main__':
    sys.exit(main())
