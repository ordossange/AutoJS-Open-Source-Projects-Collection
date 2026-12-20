#!/data/data/com.termux/files/usr/bin/bash
# ============================================================
# hermes-termux 一键部署（Android + Termux）
#
# 在一台新设备上：
#   pkg install -y git
#   git clone https://github.com/daodaoyu123/hermes-termux.git
#   cd hermes-termux
#   bash deploy/deploy.sh
#
# 可选参数：
#   --mirror URL     pip 镜像（例：https://pypi.tuna.tsinghua.edu.cn/simple）
#   --repo URL       代码源（默认官方 GitHub；国内可用 gitcode 镜像，见 docs/01）
#   --skip-install   跳过本体安装（只装启动器/验证，用于已装过的情况）
# ============================================================
set -e
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
MIRROR=""
REPO_URL="${HERMES_REPO_URL:-https://github.com/NousResearch/hermes-agent.git}"
SKIP_INSTALL=0
while [ $# -gt 0 ]; do
  case "$1" in
    --mirror) MIRROR="$2"; shift ;;
    --repo) REPO_URL="$2"; shift ;;
    --skip-install) SKIP_INSTALL=1 ;;
    -h|--help) sed -n '2,14p' "$0" | sed 's/^# \{0,1\}//'; exit 0 ;;
    *) echo "未知参数: $1"; exit 1 ;;
  esac
  shift
done

step(){ printf '\n\033[1;36m==> %s\033[0m\n' "$*"; }
ok(){ printf '\033[0;32m  ✓ %s\033[0m\n' "$*"; }
warn(){ printf '\033[0;33m  ! %s\033[0m\n' "$*"; }
die(){ printf '\033[0;31m  ✗ %s\033[0m\n' "$*"; exit 1; }

step "环境检查"
case "$PREFIX" in *com.termux*) ok "Termux 环境" ;; *) die "请在 Termux 里运行" ;; esac
ok "架构 $(uname -m)"
[ "$(uname -m)" = "aarch64" ] || warn "非 aarch64：Rust 编译可能更慢/失败"

step "1/4 安装系统依赖"
bash "$ROOT/deploy/install-deps.sh"

if [ "$SKIP_INSTALL" = 1 ]; then
  step "2/4 跳过本体安装（--skip-install）"
else
  step "2/4 安装 Hermes 本体（最慢，10~30 分钟；另开会话看进度：bash deploy/../scripts/watch-build.sh）"
  ARGS=()
  [ -n "$MIRROR" ] && ARGS+=(--mirror "$MIRROR")
  ARGS+=(--repo "$REPO_URL")
  bash "$ROOT/deploy/install-hermes.sh" "${ARGS[@]}"
fi

step "3/4 安装启动器"
bash "$ROOT/deploy/install-launcher.sh"

step "4/4 验证"
if bash "$ROOT/deploy/verify.sh"; then
  ok "验证全部通过"
else
  warn "验证未全过，见上面输出"
fi

step "部署完成"
cat << 'EOF'
  启动:        bash ~/bin/start-hermes.sh      （tmux 会话 "hermes"）
  安全升级:    setsid bash ~/bin/upgrade-hermes.sh   （tail -f ~/hermes-upgrade.log 看进度）
  首次配置:    第一次运行进入会话后按引导走；或 hermes setup
  配置样例:    见仓库 config/config.termux-example.yaml（中文界面 / 视觉 / grok 网关接入）
  文档:        docs/01-部署教程.md、docs/02-补丁与升级.md、docs/03-常见问题.md
EOF
