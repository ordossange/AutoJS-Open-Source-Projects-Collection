#!/usr/bin/env bash
# 把本机项目推进 GitHub 仓库（保留仓库已有的 LICENSE，覆盖其余文件）。
#
# 为什么不用 git init + push：本机没有 GitHub 的提交历史，直接 init 出来的是一条全新历史，
# push 会被拒（non-fast-forward）；强推又会把仓库里已有的 LICENSE 冲掉。
# 所以走「先 clone 真仓库 → 覆盖文件 → 提交 → push」，历史是连续的，LICENSE 原样保留。
#
# 用法：
#   bash tools/push-to-github.sh                      # 用默认仓库地址
#   bash tools/push-to-github.sh <仓库地址> [分支]     # 指定仓库 / 分支
#
# 需要：能访问 GitHub 的网络 + 已配置好的凭据（PAT 或 SSH key）。
set -euo pipefail

REMOTE="${1:-https://github.com/Pozest404/-No-Study-Auto-Tool-XD-.git}"
BRANCH="${2:-main}"
SRC="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
WORK="$(mktemp -d "${TMPDIR:-/tmp}/push-gh-XXXXXX")"
MSG="feat: 课程助手 v$(grep -oP "var VERSION = '\K[^']+" "$SRC/study-auto.user.js" 2>/dev/null || echo '?')"

echo "源目录 : $SRC"
echo "仓库   : $REMOTE ($BRANCH)"
echo "临时区 : $WORK"

cleanup() { rm -rf "$WORK"; }
trap cleanup EXIT

# 1) 先拉远端，拿到已有 LICENSE 和提交历史
if ! git clone --depth 1 --branch "$BRANCH" "$REMOTE" "$WORK/repo" 2>/dev/null; then
  echo "!! clone 失败：网络或凭据有问题，先手动确认能 git clone $REMOTE" >&2
  exit 1
fi
cd "$WORK/repo"
echo "远端已有：$(ls -A | grep -v '^\.git$' | tr '\n' ' ')"

# 2) 覆盖文件。排除运行态/依赖/产物，避免把登录 Cookie 推上去
# LICENSE 必须排除：它是仓库里的，本机没有；不排除的话 --delete-after 会把它删掉
RSYNC_EXCL=(--exclude '.git/' --exclude '.cxprofile/' --exclude 'node_modules/'
            --exclude 'test/.tmp/' --exclude '*.log' --exclude 'LICENSE')
if command -v rsync >/dev/null 2>&1; then
  rsync -a --delete-after "${RSYNC_EXCL[@]}" "$SRC/" ./
else
  # 没有 rsync 时用 tar 覆盖（不做删除，LICENSE 自然保留）
  ( cd "$SRC" && tar -cf - \
      --exclude='./.git' --exclude='./.cxprofile' --exclude='./node_modules' \
      --exclude='./test/.tmp' --exclude='*.log' . ) | tar -xf -
fi

# 3) 安全闸：敏感文件一律不许进索引
if git add -A -n | grep -qE '\.cxprofile/|node_modules/|test/\.tmp/'; then
  echo "!! 检测到敏感文件将被提交，已中止。检查 .gitignore 后再试" >&2
  exit 1
fi

# 4) 有变化才提交
git add -A
if git diff --cached --quiet; then
  echo "没有变化，无需提交"
  exit 0
fi
git -c user.name="${GIT_NAME:-$(git config user.name || echo study-auto)}" \
    -c user.email="${GIT_EMAIL:-$(git config user.email || echo study-auto@local)}" \
    commit -q -m "$MSG"

echo "---- 本次提交 ----"
git show --stat --oneline HEAD | tail -20

# 5) 推送
if git push origin "$BRANCH"; then
  echo "已推送：$REMOTE ($BRANCH)"
else
  echo "!! push 失败：多半是凭据问题（PAT / SSH key），或不在这台机器的网络白名单内" >&2
  exit 1
fi
