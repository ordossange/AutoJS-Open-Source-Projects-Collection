#!/data/data/com.termux/files/usr/bin/bash
# 安装 Termux 侧系统依赖（Hermes 本体 + 编译依赖）。
# 会编译 Rust/C 扩展（cryptography / pydantic-core / pillow / pyyaml 等），
# 所以 clang / rust / cmake / 各种 C 库必须到位。
set -e
need=()
for pkg in python git tmux clang rust cmake make pkg-config libffi openssl \
           libjpeg-turbo libpng freetype libxml2; do
  pkg list-installed 2>/dev/null | grep -q "^$pkg/" || need+=("$pkg")
done
if [ "${#need[@]}" -gt 0 ]; then
  echo "需要安装: ${need[*]}"
  pkg update -y >/dev/null 2>&1 || true
  pkg install -y "${need[@]}"
else
  echo "依赖已齐全"
fi
python --version
