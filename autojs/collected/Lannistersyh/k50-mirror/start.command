#!/bin/bash
cd "$(dirname "$0")" || exit 1
unset ELECTRON_RUN_AS_NODE

if ! command -v node >/dev/null 2>&1; then
  export PATH="/usr/local/bin:/opt/homebrew/bin:$HOME/homebrew/bin:$HOME/anaconda3/bin:$PATH"
fi

if [ ! -d "node_modules/electron" ] && [ ! -d "$HOME/开发项目/yys-launcher/node_modules/electron" ]; then
  echo "首次启动：未检测到 Electron 运行时，正在自动安装（约 100MB，如较慢可按 Ctrl+C 后运行 npm run web 使用浏览器版）……"
  npm install || echo "Electron 安装未完成，将自动改用浏览器模式启动。"
fi

node scripts/launch-electron.mjs "$@"
