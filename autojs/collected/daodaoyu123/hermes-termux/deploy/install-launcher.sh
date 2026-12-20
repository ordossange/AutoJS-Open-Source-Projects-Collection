#!/data/data/com.termux/files/usr/bin/bash
# 安装启动器与快捷方式：
#   ~/bin/start-hermes.sh    一键启动（tmux 会话 "hermes"）
#   ~/bin/upgrade-hermes.sh  安全升级包装器（脱进程 + 自动重打补丁）
#   ~/bin/watch-build.sh     编译进度观察器
#   ~/bin/hermes, ~/bin/hermes-agent  指向 venv 的命令软链
#   ~/.tmux.conf             关闭 tmux 状态栏（手机全屏省一行）
set -e
ROOT="$(cd "$(dirname "${BASH_SOURCE[0]}")/.." && pwd)"
DIR="${HERMES_DIR:-$HOME/hermes-agent}"
mkdir -p "$HOME/bin"

install -m 755 "$ROOT/scripts/start-hermes.sh" "$HOME/bin/start-hermes.sh"
install -m 755 "$ROOT/scripts/watch-build.sh" "$HOME/bin/watch-build.sh"

# 升级包装器：把仓库真实路径写死进去，这样在 ~/bin 里也能找到补丁
cat > "$HOME/bin/upgrade-hermes.sh" << EOF
#!/data/data/com.termux/files/usr/bin/bash
# 由 deploy/install-launcher.sh 生成：调用仓库里的安全升级脚本
exec bash "$ROOT/scripts/upgrade-hermes.sh" "\$@"
EOF
chmod 755 "$HOME/bin/upgrade-hermes.sh"

# 命令软链（让 PATH 里直接有 hermes）
if [ -x "$DIR/venv/bin/hermes" ]; then
  ln -sf "$DIR/venv/bin/hermes" "$HOME/bin/hermes"
  [ -x "$DIR/venv/bin/hermes-agent" ] && ln -sf "$DIR/venv/bin/hermes-agent" "$HOME/bin/hermes-agent"
else
  echo "  ! 未找到 $DIR/venv/bin/hermes —— 先装本体（deploy/install-hermes.sh），再跑本脚本"
fi

# tmux：关状态栏（用户偏好：Termux 全屏）
if ! grep -qs "status off" "$HOME/.tmux.conf" 2>/dev/null; then
  {
    echo ""
    echo "# Disable the status bar entirely (Termux full-screen preference)"
    echo "set -g status off"
  } >> "$HOME/.tmux.conf"
  echo "  + ~/.tmux.conf 已加 set -g status off"
else
  echo "  ~/.tmux.conf 已是 status off"
fi

echo "启动器安装完成："
echo "  开 Hermes:      bash ~/bin/start-hermes.sh"
echo "  安全升级:       setsid bash ~/bin/upgrade-hermes.sh   （再 tail -f ~/hermes-upgrade.log）"
echo "  编译进度观察:   bash ~/bin/watch-build.sh"
