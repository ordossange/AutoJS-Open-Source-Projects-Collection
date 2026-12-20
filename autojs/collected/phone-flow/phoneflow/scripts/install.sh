#!/usr/bin/env bash
# PhoneFlow 一键安装（本地开发/部署）
# 1) venv + Python 依赖   2) 前端（有 Node 重建 dist；无 Node 用仓库内置 dist）
# 3) env 配置模板         4) 初始化数据库（建库 + seed admin）
# 用法: ./scripts/install.sh
set -e
cd "$(dirname "$0")/.."
PROJ_ROOT="$(pwd)"

echo "[install] ① Python 依赖"
if [ ! -d .venv ]; then
  python3 -m venv .venv
fi
.venv/bin/pip install -q -r requirements.txt

echo "[install] ② 前端（web-ui/dist）"
if command -v node >/dev/null 2>&1; then
  if [ ! -d web-ui/node_modules ]; then
    (cd web-ui && npm install --no-audit --no-fund)
  fi
  (cd web-ui && npm run build)
  echo "[install]    已用源码重建 dist"
else
  echo "[install]    未检测到 Node → 使用仓库内置 web-ui/dist（改前端需装 Node ≥ 18）"
fi

echo "[install] ③ 环境配置"
if [ ! -f env/.env.dev ]; then
  cp env/.env.example env/.env.dev
  echo "[install]    已生成 env/.env.dev —— 请编辑填写 DEEPSEEK_API_KEY / PHONEFLOW_WS_URL 等"
else
  echo "[install]    env/.env.dev 已存在，跳过"
fi

echo "[install] ④ 初始化数据库（建库 + 初始账号）"
.venv/bin/python src/py-work/service/init_db.py

echo ""
echo "[install] ✅ 安装完成"
echo "  · 编辑 env/.env.dev 填入 DEEPSEEK_API_KEY（必填）"
echo "  · 启动: ./start.sh"
echo "  · 访问: http://localhost:5000（admin 账号，密码见上方/ logs/service.log）"
