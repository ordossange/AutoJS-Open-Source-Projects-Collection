# PhoneFlow 部署与运行指南

> 目标：从拿到代码到控制手机跑通。三种方式：本地一键 / Docker / 手动分步。

---

## 一、前置依赖

| 依赖 | 版本 | 用途 | 必选? |
|------|------|------|:---:|
| Python | >= 3.10 | Web / 编排 / 执行层 | ✅ |
| Node.js | >= 18 | 前端构建（`web-ui/dist` 已提交，无 Node 可不装） | 可选 |
| Docker + Compose | 任意 | Docker 部署 | 可选 |
| Android 手机 | 设备端 App（闭源组件，见 [docs/device-app.md](docs/device-app.md)） | 设备端执行 | 操作手机必需 |
| DeepSeek API Key | 必填 | LLM 决策引擎 | ✅ |

---

## 二、方式 A：本地一键（推荐）

```bash
git clone <你的仓库地址> && cd phoneflow

# 一键安装：venv + Python 依赖 + 前端(有 Node 重建 dist / 无 Node 用内置 dist) + 建库
./scripts/install.sh

# 配置（必填 DEEPSEEK_API_KEY）
vim env/.env.dev

# 启动
./start.sh
```

访问 `http://localhost:5000` → 用初始账号登录（密码见 install.sh 输出或 `logs/service.log` 的 INIT 行）。

---

## 三、方式 B：Docker 部署

```bash
git clone <你的仓库地址> && cd phoneflow
cp env/.env.example env/.env.dev      # 填写 DEEPSEEK_API_KEY 等

docker compose up -d                  # 镜像内自动构建前端 + 启动
docker compose logs -f phoneflow      # 查看日志
docker compose down                   # 停止
```

- 端口：5000（Web）/ 8889（设备网关 WS）
- 数据持久化：`./data` `./logs` `./env` 卷挂载
- 无需本地 Node/Python（镜像内多阶段构建）

---

## 四、方式 C：手动分步（自定义）

### 4.1 后端

```bash
python3 -m venv .venv
.venv/bin/pip install -r requirements.txt
.venv/bin/python src/py-work/service/init_db.py   # 建库 + seed admin
```

### 4.2 前端（可选）

```bash
cd web-ui && npm install && npm run build && cd ..   # 生成 web-ui/dist
```

> `web-ui/dist` 已提交，跳过此步也能用（零 Node）。

### 4.3 启动

```bash
./start.sh                # 启动（优先 .venv/bin/python）
./start.sh --status
./start.sh --stop
```

---

## 五、环境配置

`env/.env.dev`（由 `env/.env.example` 复制）：

| 变量 | 说明 | 示例 |
|------|------|------|
| `DEEPSEEK_API_KEY` | DeepSeek API Key（必填） | `sk-...` |
| `PHONEFLOW_WS_URL` | 设备 WS 网关地址 | `ws://<网关IP>:8889` |
| `PHONEFLOW_WS_TOKEN` | 网关认证 token | 与网关一致 |
| `PHONEFLOW_FILE_HOST` | 设备可达的 HTTP 文件地址 | `http://<网关IP>:8889` |
| `PHONEFLOW_SECRET_KEY` | Web 登录 session 密钥（不设自动持久化 `data/secret_key`） | （留空） |
| `PHONEFLOW_ADMIN_PASSWORD` | 首启 seed 的 admin 初始密码（不设则随机并写日志） | （留空） |

> **网关**：有远程网关 → `PHONEFLOW_WS_URL` 填远程；无 → 本地网关（`start.sh` 内置，`ws://127.0.0.1:8889`）。

---

## 六、权限与账号

- 全部 `/api/*` 需登录（`/api/auth/login`、设备文件通道除外）
- 首启自动 seed `admin`；用户管理 `/api/users`（创建/重置密码/删除，禁删当前账号与最后一个账号）

---

## 七、常见问题

| 现象 | 原因 | 解决 |
|------|------|------|
| `/api/devices` 为空 | ws_watch 未连接网关 | 确认 `PHONEFLOW_WS_URL`/token；设备端接入见 [docs/device-app.md](docs/device-app.md) |
| 登录报错 | 初始密码未找到 | 看 `logs/service.log` INIT 行；或删 `data/phoneflow.db` 重跑 install.sh |
| 旧界面 | dist 缺失 | `npm run build`（有 Node）；或用 Docker |
| 设备操作报 app 无数据 | 元信息为空 | 用「探索模式」构建目标 App 认知 |
| Docker 退出 | env 缺失/端口占用 | 确认 `env/.env.dev` 存在；`docker compose logs` |

---

## 八、License

AGPL-3.0（开源）。商业使用需商业授权，见 [COMMERCIAL-LICENSE.md](COMMERCIAL-LICENSE.md)。设备端 App 为闭源组件，见 [docs/device-app.md](docs/device-app.md)。
