#!/data/data/com.termux/files/usr/bin/bash
# 获取 Hermes 代码 + 创建 venv + 可编辑安装（pip install -e .）
#
# 关键点：
#   1. Termux 上 Python 只有 3.14，而官方 requires-python 写着 <3.14 —— 超范围。
#      所以先打 03 补丁放宽上限，pip 才会装。
#   2. 手机上要现场编译 Rust 扩展（cryptography / pydantic-core），
#      预计 10~30 分钟，别以为卡死；可另开会话跑 scripts/watch-build.sh 看进度。
#   3. 国内网络可用 --mirror 指定 pip 镜像，例如：
#      bash deploy/install-hermes.sh --mirror https://pypi.tuna.tsinghua.edu.cn/simple
#
# 可用环境变量：HERMES_DIR（默认 ~/hermes-agent）、HERMES_REPO_URL（默认官方 GitHub）
set -e
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DEST="${HERMES_DIR:-$HOME/hermes-agent}"
REPO_URL="${HERMES_REPO_URL:-https://github.com/NousResearch/hermes-agent.git}"
MIRROR=""
while [ $# -gt 0 ]; do
  case "$1" in
    --mirror) MIRROR="$2"; shift ;;
    --repo) REPO_URL="$2"; shift ;;
  esac
  shift
done

step(){ printf '\n\033[1;36m==> %s\033[0m\n' "$*"; }

step "1/4 获取代码（$REPO_URL）"
if [ -d "$DEST/.git" ]; then
  echo "已存在 $DEST，跳过克隆（以后升级用 scripts/upgrade-hermes.sh）"
else
  git clone --depth 1 "$REPO_URL" "$DEST"
fi
cd "$DEST"

step "2/4 放宽 Python 版本上限（Termux = 3.14，官方 cap <3.14）"
if grep -q 'requires-python = ">=3.11"' pyproject.toml; then
  echo "已是放宽状态，跳过"
elif patch -p1 --dry-run -f < "$ROOT/patches/03-relax-python-cap.patch" >/dev/null 2>&1; then
  patch -p1 -f < "$ROOT/patches/03-relax-python-cap.patch"
else
  echo "!! 无法放宽 requires-python（pyproject.toml 与预期不符）" >&2
  exit 1
fi

step "3/4 创建 venv 并安装依赖（最慢的一步，10~30 分钟）"
[ -d venv ] || python -m venv venv
PIP="$DEST/venv/bin/pip"
if [ -n "$MIRROR" ]; then
  "$PIP" install -e . --index-url "$MIRROR"
else
  "$PIP" install -e .
fi

step "4/4 应用 Termux 补丁"
bash "$ROOT/deploy/apply-patches.sh"

echo
echo "安装完成: $DEST"
echo "下一步: bash deploy/install-launcher.sh && bash deploy/verify.sh"
