# PhoneFlow Agent — 一键容器化（Python 编排 + LangGraph + AntD 前端）
# 前端采用已入库的 web-ui/dist（无需 Node 构建；改前端需先 npm run build 并提交 dist）

# ---- 阶段1: Python 依赖 ----
FROM python:3.11-slim AS py-deps
WORKDIR /app
COPY requirements.txt .
RUN pip install --no-cache-dir -r requirements.txt

# ---- 阶段2: 运行时 ----
FROM python:3.11-slim

WORKDIR /app/phone-flow

# 系统工具(server.py 用 pgrep/ss; 设备操作可能用 curl)
RUN apt-get update && apt-get install -y --no-install-recommends \
    procps curl iproute2 \
    && rm -rf /var/lib/apt/lists/*

# 复制代码（含已构建前端 web-ui/dist）
COPY . .

# Python 依赖
COPY --from=py-deps /usr/local/lib/python3.11/site-packages /usr/local/lib/python3.11/site-packages
COPY --from=py-deps /usr/local/bin /usr/local/bin

# 数据/日志/环境目录(volume 挂载)
VOLUME ["/app/phone-flow/data", "/app/phone-flow/logs", "/app/phone-flow/env"]

# 端口: 5000=Web, 8889=WS网关
EXPOSE 5000 8889

# 启动: 前台运行 server.py run（Web + Python 网关 + 设备监听；容器内不能用 start 的 daemonize）
CMD ["python3", "src/py-work/service/server.py", "run"]
