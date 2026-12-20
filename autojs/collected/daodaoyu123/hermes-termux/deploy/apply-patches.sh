#!/data/data/com.termux/files/usr/bin/bash
# 应用 Termux 补丁（幂等）：
#   - 未应用 -> git apply
#   - 已应用 -> 跳过
#   - 冲突   -> 报错退出（上游改了同一处，需人工处理，见 docs/02-补丁与升级.md）
#
# 用法: bash deploy/apply-patches.sh [check]
#   check 模式只检查不改文件（有“待应用”或“冲突”则退出码非 0）
set -u
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DIR="${HERMES_DIR:-$HOME/hermes-agent}"
MODE="${1:-apply}"

cd "$DIR" 2>/dev/null || { echo "找不到 hermes 目录: $DIR"; exit 1; }
[ -d .git ] || { echo "$DIR 不是 git 仓库，无法应用补丁"; exit 1; }

FAIL=0
for p in "$ROOT"/patches/[0-9][0-9]-*.patch; do
  name="$(basename "$p")"
  if git apply --check "$p" 2>/dev/null; then
    if [ "$MODE" = "check" ]; then
      echo "  待应用: $name"
      FAIL=1
    else
      git apply "$p" && echo "  ✓ 已应用: $name"
    fi
  elif git apply --check --reverse "$p" 2>/dev/null; then
    echo "  已是最新，跳过: $name"
  else
    echo "  !! 冲突: $name —— 上游可能改了同一处（看 docs/02，必要时弃用该补丁）"
    FAIL=1
  fi
done
exit $FAIL
