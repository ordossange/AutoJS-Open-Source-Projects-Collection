#!/usr/bin/env python3
# -*- coding: utf-8 -*-
"""发布前脱敏检查。

用法：
    python tools/check_sensitive.py .              # 扫当前目录
    python tools/check_sensitive.py . --fix-list   # 只列文件，不打印命中内容

扫什么：
  1. 手机号 / 邮箱 / 身份证
  2. 已知的客户名、聊天昵称（从 blocked.txt 读，一行一个）
  3. 硬编码密钥/令牌的常见长相
  4. 体积过大的二进制（apk / dat / docx / 图片）—— 提醒别提交

退出码 0 = 干净；1 = 有命中。
"""
import os
import re
import sys

SKIP_DIRS = {".git", "node_modules", "__pycache__", ".idea", ".vscode"}
BIG = 1 * 1024 * 1024          # 超过 1MB 的二进制要人工确认
TEXT_EXT = {".md", ".js", ".json", ".txt", ".py", ".sh", ".yml", ".yaml", ".html", ".css", ".ts"}
BIN_EXT = {".apk", ".dat", ".docx", ".xlsx", ".zip", ".png", ".jpg", ".jpeg", ".bin", ".so", ".exe"}

PATTERNS = [
    ("手机号", re.compile(r"(?<!\d)1[3-9]\d{9}(?!\d)")),
    # git@github.com:xxx.git 是地址不是邮箱，排除掉
    ("邮箱", re.compile(r"(?<!git)[A-Za-z0-9._%+-]+@(?!github\.com:)[A-Za-z0-9.-]+\.[A-Za-z]{2,}")),
    ("身份证", re.compile(r"(?<!\d)\d{17}[\dXx](?!\d)")),
    ("密钥/令牌", re.compile(r"(?i)(api[_-]?key|secret|token|password)\s*[:=]\s*[\"'][^\"']{12,}")),
    ("Base64 长串（可能是密钥）", re.compile(r"[\"'][A-Za-z0-9+/]{60,}={0,2}[\"']")),
]


EMBED_ASSET = re.compile(r"\b(embedPersona|embedAgents|embedEditor|iconB64|iconB64_)\s*:")


def load_blocked(root):
    # 真表 blocked.txt 不进仓库（里面就是客户名）；仓库里只有 example
    p = os.path.join(root, "tools", "blocked.txt")
    if not os.path.exists(p):
        p = os.path.join(root, "tools", "blocked.example.txt")
    if not os.path.exists(p):
        return []
    out = []
    for line in open(p, encoding="utf-8"):
        w = line.strip()
        if w and not w.startswith("#"):
            out.append(w)
    return out


def scan(root, quiet):
    blocked = load_blocked(root)
    hits = []
    bigs = []

    for base, dirs, files in os.walk(root):
        dirs[:] = [d for d in dirs if d not in SKIP_DIRS]
        for f in files:
            full = os.path.join(base, f)
            rel = os.path.relpath(full, root)
            ext = os.path.splitext(f)[1].lower()
            try:
                size = os.path.getsize(full)
            except OSError:
                continue

            if ext in BIN_EXT:
                if size > BIG:
                    bigs.append((rel, size))
                continue
            if ext not in TEXT_EXT:
                continue
            # 黑名单文件本身就是一串词，别自我命中
            if f in ("blocked.txt", "blocked.example.txt"):
                continue

            try:
                txt = open(full, encoding="utf-8", errors="ignore").read()
            except OSError:
                continue

            lines = txt.split("\n")
            for ln, line in enumerate(lines, 1):
                # 内嵌资源（base64 的 AGENTS.md / 人设.dat / 编辑器 / 图标）不是密钥，跳过 base64 检查
                is_asset = EMBED_ASSET.search(line) is not None
                for name, pat in PATTERNS:
                    if name.startswith("Base64") and is_asset:
                        continue
                    if pat.search(line):
                        hits.append((rel, ln, name, "" if quiet else line.strip()[:120]))
                for w in blocked:
                    if w and w in line:
                        hits.append((rel, ln, "客户词「%s」" % w, "" if quiet else line.strip()[:120]))
    return hits, bigs


def main():
    root = sys.argv[1] if len(sys.argv) > 1 else "."
    quiet = "--fix-list" in sys.argv
    hits, bigs = scan(root, quiet)

    if bigs:
        print("⚠ 大文件（确认不是私货再提交）")
        for rel, size in sorted(bigs, key=lambda x: -x[1]):
            print("   %7.1f MB  %s" % (size / 1048576.0, rel))
        print("")

    if not hits:
        print("✅ 没扫到手机号 / 邮箱 / 密钥 / 客户词")
        return 0

    print("❌ 命中 %d 处" % len(hits))
    cur = None
    for rel, ln, name, snippet in hits:
        if rel != cur:
            print("  " + rel)
            cur = rel
        print("    L%-4d %-24s %s" % (ln, name, snippet))
    print("")
    print("处理完再跑一次；客户词表在 tools/blocked.txt")
    return 1


if __name__ == "__main__":
    sys.exit(main())
