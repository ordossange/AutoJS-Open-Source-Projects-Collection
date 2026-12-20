# 1. 项目总览

> 说明：本审计报告保留为历史快照，部分路径指向整理前结构。当前结构以根目录 `README.md` 为准；旧 Auto.js 客户端已移到 `legacy/autojs_client/`，后端主模块已拆到 `server/api/`、`server/agent/`、`server/vision/`、`server/data/`、`server/core/`。

- 这个项目的目标是什么：当前项目目标是构建一个“端云协同”的移动端 AI 获客系统，通过 Android 设备/脚本采集抖音等 App 的实时画面，把截图交给后端 VLM 分析，再由后端返回受控动作建议或执行命令，最终沉淀线索、跟进信息和 CRM 同步结果。核心证据在 `architecture.md`、`docs/product-evolution-roadmap.md`、`server/main.py`、`server/agent.py`、`server/task_profiles.py`、`android_app/app/src/main/java/com/codefield/tiktokauto/control/execution/AgentExecutionService.kt`。
- 它解决的业务问题是什么：解决人工在抖音列表/主页中反复查找潜客、识别公开联系方式、判断线索价值、记录线索、生成跟进话术、同步 CRM 的高重复成本问题。当前已实现的是“发现页面 -> 视觉识别 -> 记录线索 -> 人工或半自动跟进管理”的部分闭环。
- 目标用户是谁：直接用户是做私域获客、商务拓展、招商、代理、MCN、招生、销售线索采集等增长团队或个人运营者。系统目前更像给技术操作者/运营人员使用的工作台，而不是已经面向普通销售团队的成熟 SaaS。
- 它在抖音获客链路里处于什么位置：处在“线索发现、线索识别、线索沉淀、初步跟进建议”环节。它不负责账号内容运营，不负责真正的私信批量发送，也没有形成完整转化归因。
- 项目的整体形态是什么：这是混合体，包含 Python FastAPI 后端、React Web 指挥中心、原生 Android 执行器、Auto.js 旧脚本、Nginx/systemd 部署配置、本地 JSON 文件存储。它不是单纯脚本集，也还不是完整 SaaS。
- 用一句话概括项目核心价值：用 VLM 把移动端页面理解能力接入抖音获客执行链路，将原本人工查看主页和复制联系方式的流程自动化、结构化、可追踪。
- 用一段话概括项目当前状态：项目已经不是纯原型，后端主流程、Qwen VLM 调用、线索存储、Web 基础控制台、Android 执行器、权限体系、部署脚本都已经有可运行实现；但它仍处于“可演示/可试运行的半成品”阶段。主要缺口是生产级数据库、任务队列、多设备隔离、稳定测试、合规风控、Prompt 管理、成本控制、完整 CRM/销售闭环和前后端能力一致性。

# 2. 项目目录与模块地图

## 顶层目录作用

- `server/`：Python FastAPI 后端，也是系统“大脑”。包含接口、鉴权、AI/VLM 调用、Agent 状态机、线索存储、截图会话、实时推流。
- `web/`：React + Vite Web 指挥中心。主要用于登录、用户管理、查看状态、实时画面、启动/停止任务、查看线索、CSV 导出。
- `android_app/`：原生 Android 控制 App。包含 Compose UI、Retrofit API 客户端、MediaProjection 截图推帧、Accessibility 动作执行、HUD、审计日志和线索/CRM 管理界面。
- `client/`：Auto.js/Hamibot 旧移动端脚本入口。它能截图、请求 `/analyze`、执行返回动作，但功能和安全控制弱于 Android 原生端。
- `deploy/`：生产部署相关配置，包括 systemd unit、Nginx 反代配置、503 诊断脚本。
- `docs/`：产品演进文档，重点说明从“自动执行器/截图识别工具”转向“多平台获客工作台”的产品路线。
- `assets/`：Logo、壁纸等静态素材。
- `capture_sessions/`：运行时截图会话目录，当前本地已有多次真实会话和 `latest.jpg`。这是运行数据，不是源码。
- 根目录 JSON 文件：`target_customers.jsonl`、`lead_metadata.json`、`crm_sync_config.json`、`users.json` 是当前实际业务数据/配置存储。

## 核心子目录分类

- 前端：
  - `web/src/App.tsx`
  - `web/src/index.css`
  - `web/vite.config.ts`
  - `android_app/app/src/main/java/com/codefield/tiktokauto/control/*.kt`
  - `android_app/app/src/main/java/com/codefield/tiktokauto/control/ProductUi.kt`
  - `android_app/app/src/main/java/com/codefield/tiktokauto/control/ExecutorUi.kt`
- 后端：
  - `server/main.py`
  - `server/agent.py`
  - `server/task_profiles.py`
  - `server/schemas.py`
  - `server/auth.py`
  - `server/storage.py`
  - `server/frame_stream.py`
  - `server/capture_session.py`
- AI/算法/模型：
  - `server/vision.py`
  - `server/task_profiles.py`
  - `server/action_capabilities.py`
  - `server/storage.py` 中的 `_score_lead`
- 数据库/配置/部署：
  - `server/.env`
  - `server/.env.example`
  - `web/.env.example`
  - `deploy/nginx.tiktok_auto.conf`
  - `deploy/tiktok-agent.service`
  - `deploy/tiktok-agent-debug.service`
  - `deploy/diag_503.sh`
  - `crm_sync_config.json`
  - `lead_metadata.json`
  - `target_customers.jsonl`
  - `users.json`
- 脚本/测试/工具链：
  - `start_system.bat`
  - `start_debug_system.bat`
  - `client/main.js`
  - `deploy/diag_503.sh`
  - `web/package.json`
  - `android_app/gradlew`
  - 当前未发现正式测试目录、pytest 配置、前端测试或 Android 测试用例。

## 入口文件

- 后端主入口：`server/main.py`，推荐启动方式是 `python -m server.main`。
- 后端兼容入口：`server/debug_agent.py`，只是导入 `server.main.app`，用于兼容旧命令。
- Web 入口：`web/src/main.tsx` -> `web/src/App.tsx`。
- Web 构建配置：`web/vite.config.ts`。
- Android 入口：`android_app/app/src/main/java/com/codefield/tiktokauto/control/MainActivity.kt`。
- Android 执行器入口：`android_app/app/src/main/java/com/codefield/tiktokauto/control/execution/AgentExecutionService.kt`。
- Android 无障碍入口：`android_app/app/src/main/java/com/codefield/tiktokauto/control/execution/AgentAccessibilityService.kt`。
- Auto.js 入口：`client/main.js`。
- Windows 本地启动入口：`start_system.bat`、`start_debug_system.bat`。
- 生产服务入口：`deploy/tiktok-agent.service`。

## 不起眼但很关键的文件

- `server/action_capabilities.py`：定义动作层级 L0/L1/L2、动作能力、校验提示，是 Android 执行安全策略的后端来源。
- `server/frame_stream.py`：WebSocket 实时画面广播，Web 端实时画面依赖它。
- `server/capture_session.py`：截图会话、`latest.jpg`、人工启动开关都在这里。
- `android_app/app/build.gradle.kts`：自动从 `server/.env`、`client/main.js`、局域网 IP 推导 Android 默认后端地址和设备 token。
- `android_app/app/src/main/java/com/codefield/tiktokauto/control/execution/ExecutorRuntimeStore.kt`：Android 执行器本地状态中心，HUD、执行开关、动作回执都依赖它。
- `server/.env.example`：暴露了实际需要配置的 Qwen、鉴权、截图、日志、设备 token 等运行参数。

## 模块地图

```text
Android 原生端 / Auto.js
  -> 上传截图、包名、Activity、device_token
  -> POST /analyze, /device/heartbeat, /device/execution-report
  -> 接收 ActionResponse / DeviceActionCommand
  -> Accessibility / Auto.js 执行动作

FastAPI server.main
  -> 鉴权: auth.py
  -> 截图会话: capture_session.py
  -> 实时推流: frame_stream.py
  -> Agent 编排: agent.py
      -> profile 状态机: task_profiles.py
          -> VLM/文本模型: vision.py
          -> 线索存储与评分: storage.py
          -> 动作元数据: action_capabilities.py
  -> JSON 文件: target_customers.jsonl, lead_metadata.json, crm_sync_config.json, users.json

Web 控制台
  -> /auth/login, /auth/register, /auth/me
  -> /admin/users/*
  -> /status, /leads, /control/start, /control/stop, /screenshot
  -> /ws/live-feed

Android 工作台
  -> Web 基础能力的超集
  -> 还调用 /profiles, /task/configure, /analytics/funnel, /crm/*, /leads/*/meta, /leads/*/timeline, /leads/*/advice
```

# 3. 技术框架分析

## 前端技术栈

- Web：
  - React 19、TypeScript、Vite、SWR、Axios、lucide-react、Tailwind CSS。
  - 关键文件：`web/package.json`、`web/src/App.tsx`、`web/src/index.css`、`web/vite.config.ts`。
  - 职责：浏览器控制台、登录注册、用户审核、状态轮询、WebSocket 实时画面、线索列表、CSV 导出。
  - 定位：主 Web 控制台，但产品功能不如 Android App 完整。
- Android：
  - Kotlin、Jetpack Compose、AndroidX Lifecycle、DataStore、Retrofit、OkHttp、Gson、MediaProjection、AccessibilityService、前台 Service、系统悬浮窗。
  - 关键文件：`android_app/app/build.gradle.kts`、`MainActivity.kt`、`AppViewModel.kt`、`BackendApi.kt`、`Models.kt`、`AgentExecutionService.kt`、`AgentAccessibilityService.kt`。
  - 职责：完整移动端工作台 + 设备执行器 + HUD + 线索/CRM/策略管理。
  - 定位：未来产品化主入口更像 Android App，Web 更像轻量运维/指挥中心。

## 后端技术栈

- FastAPI：`server/main.py` 创建 `FastAPI(title="Mobile Agent Brain")`，承载全部 HTTP/WebSocket 接口。
- Uvicorn：`server/main.py` 的 `if __name__ == "__main__"` 启动，systemd 也执行 `python -m server.main`。
- Pydantic：`server/schemas.py` 定义 `ActionRequest`、`ActionResponse`、`TaskConfigureRequest`、`LeadMetaUpdateRequest`、`LoginRequest` 等请求/响应模型。
- python-dotenv：`server/main.py` 调用 `load_dotenv()` 读取 `server/.env`。
- requests / urllib：`server/vision.py` 用 `requests.post` 调 Qwen OpenAI-compatible API；`server/main.py` 用 `urllib.request` 调 CRM webhook。
- Pillow：`server/vision.py` 用于读取图片、坐标转换、网格图调试。

## 数据库与缓存

- 当前没有数据库，也没有 Redis。
- 线索主数据：`target_customers.jsonl`，由 `server/storage.py` 的 `DataManager.save_target` 追加写入。
- 线索元数据：`lead_metadata.json`，存状态、标签、备注、星标、时间线、AI 建议、跟进时间。
- CRM 配置：`crm_sync_config.json`。
- 用户账号：`users.json`，由 `server/auth.py` 管理。
- 截图文件：`capture_sessions/<session_id>/*.jpg` 和 `capture_sessions/latest.jpg`。
- 缓存：只有内存级状态，比如 `AgentBrain` 当前 profile 状态、`DataManager.seen_target_ids`、`FrameBroadcastHub._clients`，没有跨进程缓存。

## 消息队列/任务调度/异步框架

- 没有 Celery、RQ、Redis Queue、Kafka、RabbitMQ。
- FastAPI 内部异步：
  - `server/main.py` 的 `/analyze` 使用 `starlette.concurrency.run_in_threadpool(agent.process_request, request)`，避免同步 VLM/状态机阻塞事件循环。
  - `server/frame_stream.py` 用 asyncio 向多个 WebSocket 客户端广播帧。
- Android 端使用 Kotlin Coroutines：
  - `AgentExecutionService.kt` 用 `CoroutineScope(SupervisorJob() + Dispatchers.IO)` 上传截图、请求分析、上报执行回执。

## AI/模型/推理相关依赖

- 实际模型接口：阿里云百炼 DashScope 的 OpenAI-compatible `/chat/completions`。
- 关键类：`server/vision.py` 的 `QwenChatClient`、`VisionService`。
- 关键配置：
  - `DASHSCOPE_API_KEY`
  - `QWEN_MODEL`
  - `QWEN_BASE_URL`
  - `QWEN_ENABLE_THINKING`
  - `QWEN_REQUEST_TIMEOUT_SEC`
  - `QWEN_VL_HIGH_RESOLUTION_IMAGES`
  - `QWEN_IMAGE_MIN_PIXELS`
  - `QWEN_IMAGE_MAX_PIXELS`
- 主能力：
  - 截图分类和抖音主页字段抽取：`VisionService.analyze_screenshot`
  - 通用 App 线索观察：`VisionService.analyze_generic_app_screen`
  - UI 元素坐标定位：`get_element_coordinates`、`get_multiple_element_coordinates`、`get_element_grid_cell`
  - 跟进建议和话术生成：`generate_follow_up_advice`
- 没有本地模型、embedding、向量库、reranker、OCR SDK、ASR、Agent function calling。

## 爬虫/自动化/浏览器控制框架

- 抖音交互不是官方 API，也不是浏览器爬虫。
- 当前真实平台交互方式是 Android 屏幕截图 + VLM 理解 + Accessibility/Auto.js 手势控制。
- Android 原生：
  - 截图：`AgentExecutionService.kt` 使用 MediaProjection + ImageReader。
  - 动作：`AgentAccessibilityService.kt` 使用 `performGlobalAction` 和 `dispatchGesture`。
  - HUD：`ExecutionHudOverlay.kt`。
- Auto.js 旧方案：
  - `client/main.js` 使用 `requestScreenCapture()`、`captureScreen()`、`http.postJson()`、`press()`、`swipe()`、`back()`。

## 鉴权、日志、配置管理、ORM、中间件

- 鉴权：
  - 后台用户系统在 `server/auth.py`，使用 PBKDF2-HMAC-SHA256 密码哈希，自定义 HMAC token，不是标准 JWT。
  - 设备鉴权使用 `DEVICE_API_TOKEN`，请求头 `X-Device-Token` 或 body 中 `device_token`。
  - WebSocket token 用 query 参数：`/ws/live-feed?token=...`。
- 日志：
  - `server/logging_utils.py` 设置日志级别和 access log 过滤。
  - `server/main.py` 记录 DISPATCH、EXECUTION、DEVICE CONTROL。
  - `server/vision.py` 可记录模型原始输出和解析输出。
  - Android 端有 `ExecutorAuditLogStore.kt`、`ExecutorRuntimeStore.kt`。
- ORM：
  - 没有 ORM，没有 SQLAlchemy、Alembic、Prisma 等。
- 中间件：
  - `server/main.py` 配置 `CORSMiddleware(allow_origins=["*"])`。

# 4. 系统架构与运行机制

## 项目启动入口

- 本地后端：根目录执行 `python -m server.main`。
- 后端监听：`0.0.0.0:8000`，见 `server/main.py`。
- Web 本地开发：`cd web && npm run dev`，Vite 默认 `http://localhost:5173`。
- Windows 一键启动：`start_system.bat`、`start_debug_system.bat` 同时拉起后端和 Web dev server。
- Android：Android Studio 打开 `android_app/`，运行 `app`，登录后可以启动执行器、授权录屏和无障碍。
- Auto.js：把 `client/main.js` 放到 Auto.js/Hamibot 中运行，并配置 `SERVER_URL` 和 `DEVICE_TOKEN`。

## 生产部署方式

- systemd：
  - `deploy/tiktok-agent.service` 工作目录 `/opt/tiktok_auto`，执行 `/opt/tiktok_auto/.venv/bin/python -m server.main`。
  - `deploy/tiktok-agent-debug.service` 是 legacy alias，同样启动 `server.main`。
- Nginx：
  - `deploy/nginx.tiktok_auto.conf`
  - `/tiktok_auto/api/*` 反代到 `http://127.0.0.1:8000/`
  - `/tiktok_auto/*` 使用 `alias /opt/tiktok_auto/web/dist/`
  - 已包含 WebSocket upgrade header。
- Docker / docker-compose：
  - 当前仓库没有 `Dockerfile` 或 `docker-compose.yml`。
  - `architecture.md` 提到了 Docker Compose、PostgreSQL、Redis，但代码和文件中未实现。
- CI/CD：
  - 当前未发现 GitHub Actions、GitLab CI、Jenkinsfile 等。

## 前后端通信

- Web：
  - `web/src/App.tsx` 自动解析 `API_BASE`，开发默认 `/api`，构建部署默认 `/tiktok_auto/api`。
  - `web/vite.config.ts` 将 `/api` 和 `/tiktok_auto/api` 代理到 `http://localhost:8000`。
  - WebSocket URL：`buildLiveFeedWsUrl` -> `/ws/live-feed?token=...`。
- Android：
  - `BackendApi.kt` 使用 Retrofit 接口直接调用后端。
  - `SessionStore.kt` 存储登录 token 和 baseUrl。
  - `android_app/app/build.gradle.kts` 会从 `server/.env`、`client/main.js` 或局域网 IP 推导默认 baseUrl。
- Auto.js：
  - `client/main.js` 直接 `http.postJson(SERVER_URL + "/analyze", ...)`。

## 主调用链

```text
Android AgentExecutionService / Auto.js
  -> 截图转 JPEG Base64
  -> POST /analyze
  -> server.main.analyze_screenshot
      -> 校验 DEVICE_API_TOKEN
      -> frame_hub.broadcast_frame
      -> capture_sessions.save_frame_bytes
      -> 如果未点 Start，则返回 idle
      -> run_in_threadpool(agent.process_request)
          -> AgentBrain.active_profile.process_request
              -> DouyinListProfile / DouyinObserveProfile / GenericAppObserveProfile
              -> VisionService 调 Qwen
              -> DataManager.save_target / 返回 ActionResponse
  -> Android 收到 DeviceActionCommand
      -> ExecutorRuntimeStore.setLatestSuggestedCommand
      -> AgentAccessibilityService.maybeExecuteSuggestedCommand
      -> 执行 back/scroll/click/drag 等受控动作
      -> POST /device/execution-report
```

## 定时任务、异步任务、队列任务

- 没有服务端定时任务。
- Android 端以 MediaProjection 图像回调 + `FRAME_UPLOAD_INTERVAL_MS = 1800L` 控制上传频率。
- 后端业务队列不是外部消息队列，而是 `DouyinListProfile.user_queue` 的内存队列。
- Web 端用 SWR 每 2 秒左右轮询状态/线索，Android App 也有定时刷新逻辑。

## 单体还是多服务

- 后端是单体 FastAPI。
- 系统整体是端云多端架构：后端服务 + Web 静态站点 + Android App/Auto.js 设备端。
- 有“微服务倾向”的痕迹：profile、vision、storage、auth、frame stream 都拆成模块，但没有独立服务、RPC 或服务发现。

## 配置和环境变量

- `server/.env.example` 是主要后端配置模板。
- `server/.env` 当前存在真实配置，包含 Qwen API Key、鉴权密钥、设备 token 等。报告不展开敏感值。
- `web/.env.example` 只有 `VITE_API_BASE=/api`。
- Android 构建期通过 `android_app/app/build.gradle.kts` 读取 `../server/.env` 的 `DEVICE_API_TOKEN` 和后端 URL 相关变量。

## 日志与错误处理

- 后端日志：
  - `configure_app_logging()` 统一 root logger 和 `server.*` logger。
  - access log 可用 `ACCESS_LOG_FILTER_ENABLED` 和 `ACCESS_LOG_SILENT_PATHS` 降噪。
  - 模型响应可由 `VISION_LOG_RAW_RESPONSE`、`VISION_LOG_PARSED_RESPONSE` 控制。
- 错误处理：
  - `/analyze` 捕获非 HTTPException 并返回 500。
  - Qwen 调用失败时 `VisionService` 更新健康状态并返回 `screen_type="error"` 或 fallback 建议。
  - CRM 同步失败会记录 `last_sync_status=failed`。
  - Android 执行动作前做包名、坐标、冷却、开关、白名单校验，失败写入本地运行状态和执行回执。

# 5. 业务流程拆解

## 当前覆盖的业务链路

### 1. 目标账号/内容发现

- 输入：用户手动把抖音打开到搜索页或用户列表页；Android/Auto.js 上传当前截图。
- 处理：
  - `DouyinListProfile._scan_visible_users` 调用 `VisionService.get_multiple_element_coordinates`，让 VLM 找出列表中所有用户名坐标。
  - 根据 y 轴范围过滤顶部标签、底部无关区域。
  - `_build_open_tap_candidates` 为每个用户生成头像区、用户名左侧、用户名中心等点击候选点。
- 输出：`user_queue` 内存队列。
- 存储：这一步不落库，只存在 `AgentBrain.active_profile.user_queue`。
- 下一步调用者：`DouyinListProfile.process_request` 进入 `PROCESSING_QUEUE`。

### 2. 打开主页

- 输入：`user_queue` 的队首用户坐标。
- 处理：
  - `_click_current_target` 返回 `ActionResponse(action="click", planner_rule="open_next_target")`。
  - Android `AgentAccessibilityService.maybeExecuteSuggestedCommand` 校验动作是否在 `allowed_actions`，点击规则是否在 `allowed_click_rules`。
  - 通过 `dispatchGesture` 执行点击。
- 输出：抖音页面跳转，下一帧进入后端 `/analyze`。
- 存储：动作执行回执写入 `latest_execution_report`，不持久化到数据库。

### 3. 用户画像/潜客筛选与联系方式提取

- 输入：抖音个人主页截图。
- 处理：
  - `VisionService.analyze_screenshot` 要求模型返回 `screen_type`、`nickname`、`douyin_id`、`bio`、`contact_info`、`is_target_customer`、`reasoning`。
  - 判定规则主要在 Prompt 中：真实个人、非大品牌、有联系方式。
- 输出：结构化 JSON。
- 存储：
  - 如果 `is_target_customer=true`，`DataManager.save_target` 追加到 `target_customers.jsonl`。
  - 默认元数据写入 `lead_metadata.json`。
- 下一步调用者：`DouyinListProfile` 调用 `_issue_return_to_list_action` 返回列表。

### 4. 线索清洗、去重、标准化

- 输入：模型输出的线索 JSON。
- 处理：
  - `DataManager._build_target_id` 优先基于 `douyin_id` hash 生成 `target_douyin_<hash>`。
  - 无 douyin_id 时基于 nickname/contact_info/bio/screen_type 生成 signature hash。
  - `_normalize_text` 做 trim/lower。
  - `_normalized_tags` 去重标签。
- 输出：稳定 target_id 和标准 meta。
- 存储：`target_customers.jsonl`、`lead_metadata.json`。

### 5. 标签分类和线索评分

- 标签：
  - 后端提供 `POST /leads/{lead_id}/meta`、`POST /leads/bulk-meta`。
  - Android App 有 UI 和 ViewModel 支持标签、状态、备注、星标、跟进时间。
  - Web 端目前不支持编辑标签。
- 评分：
  - `DataManager._score_lead` 基于是否目标客户、是否有联系方式、bio/contact 中关键词、星标、状态、标签、备注计算 0-100 分和 high/medium/low。
  - 这是规则评分，不是模型评分。

### 6. AI 判断用户意向

- 当前有初级实现：
  - `VisionService.analyze_screenshot` 的 `is_target_customer` 和 `reasoning` 是模型判断。
  - `DataManager._score_lead` 是规则二次评分。
- 未实现：
  - 没有独立行业分类模型。
  - 没有多轮用户意向识别。
  - 没有可评估的精确率/召回率指标。

### 7. 生成触达文案

- 输入：`lead_entry`，包括 `data`、`meta`、`insight`。
- 处理：
  - `VisionService.generate_follow_up_advice` 调 Qwen 文本模型。
  - 要求输出 `recommended_channel`、`contact_strategy`、`first_touch_message`、`follow_up_message`、`next_step`、`reasoning`。
  - 模型不可用或解析失败时 `_build_follow_up_advice_fallback` 生成规则兜底文案。
- 输出：结构化 advice。
- 存储：`DataManager.save_lead_advice` 写入 `lead_metadata.json` 的 `advice` 字段，并追加 timeline。
- 调用者：后端接口 `POST /leads/{lead_id}/advice`，Android App 已接入；Web 端未接入。

### 8. 自动触达或人工辅助触达

- 当前实现：人工辅助触达。
  - 系统生成建议和话术，运营者手动复制或使用。
  - 没有自动私信、自动加微信、自动评论等触达实现。
- 明确未覆盖：
  - 私信发送。
  - 评论区批量回复。
  - 主页外部联系方式自动添加。
  - 多账号触达节奏。

### 9. CRM/线索池管理

- 线索池：
  - 后端 `GET /leads`。
  - Android App 支持线索筛选、批量更新、时间线、跟进时间、AI 建议。
  - Web 只显示基础列表和 CSV 导出。
- CRM：
  - `GET/POST /crm/config`
  - `POST /crm/sync`
  - 同步方式是 webhook POST，payload 中包含 `source=ai_growth_workbench`、`target_name`、`lead_count`、`task_profile_id`、`leads`。
  - 当前配置文件 `crm_sync_config.json` 显示 `enabled=false`、webhook 为空，说明本地未打通真实 CRM。

### 10. 统计分析与转化跟踪

- 已实现：
  - `GET /analytics/funnel`。
  - `DataManager.get_growth_analytics` 统计 captured/qualified/contacted/nurturing/won/archived、高优先级、有联系方式、逾期跟进。
  - 按 source 和 recommended_channel 做 breakdown。
- 局限：
  - 数据来源来自本地 JSON 和人工状态，不是真实转化归因。
  - Web 端未展示完整漏斗，Android App 有 Strategy/Analytics UI。

# 6. AI 核心分析

## 6.1 AI 在项目中的定位

- AI 是核心引擎，不是纯辅助模块。没有 VLM，系统无法知道当前页面类型、用户名坐标、主页资料、联系方式和潜客判断。
- AI 主要解决三类问题：
  - 视觉理解：截图分类、主页字段抽取、通用 App 页面摘要。
  - UI 定位：从截图中定位用户名或 UI 元素坐标。
  - 文案生成：基于线索生成跟进建议和首触话术。
- AI 能力类型：
  - NLP：跟进建议生成。
  - 信息抽取：nickname、douyin_id、bio、contact_info。
  - 分类：screen_type、is_target_customer、is_potential_lead。
  - UI grounding：bbox 到真实像素坐标。
  - Agent 自动化：不是 LLM Agent 自主规划，而是“规则状态机 + VLM 感知 + 受控动作”。

## 6.2 模型与能力

- 使用模型/接口：
  - `server/vision.py` 的 `QwenChatClient` 调用 OpenAI-compatible Chat Completions。
  - 默认 `QWEN_MODEL=qwen3.5-plus`。
  - 默认 `QWEN_BASE_URL=https://dashscope.aliyuncs.com/compatible-mode/v1`。
  - API Key 来自 `DASHSCOPE_API_KEY`，兼容 `BAILIAN_API_KEY`、`ALIYUN_BAILIAN_API_KEY`。
- 本地模型还是云端模型：云端模型，项目没有本地推理或 GPU 依赖。
- 是否调用 OpenAI / Claude / 国内模型：
  - 没有 OpenAI SDK、Claude SDK。
  - 实际是阿里云百炼 Qwen。
  - `architecture.md` 提到 GPT-4o-mini / Qwen-VL-Plus 是建议或旧设想，不是当前代码实现。
- 每个模型任务：
  - `analyze_screenshot`：抖音页面分类和主页线索抽取。
  - `analyze_generic_app_screen`：任意 App 页面摘要和潜在线索识别。
  - `get_multiple_element_coordinates`：找列表里多个用户名坐标。
  - `get_element_coordinates`：找单个 UI 元素坐标。
  - `get_element_grid_cell`：基于网格 overlay 找元素格子，当前更像调试/备用能力。
  - `generate_follow_up_advice`：生成跟进建议和话术。
- Prompt 管理：
  - Prompt 全部写在 `server/vision.py` 方法内。
  - 没有独立 `prompts/` 目录、版本号、模板文件、A/B 配置。
- System prompt / few-shot：
  - 当前请求只有 user message，没有 system message。
  - 没有 few-shot 样例。
- 工具调用 / function calling：
  - 没有 function calling。
  - 强制 JSON 主要通过 `response_format={"type":"json_object"}` 和 Prompt 文案约束。
- 多阶段推理链路：
  - 抖音列表模式是多阶段：先 `get_multiple_element_coordinates` 找候选，再点击，再 `analyze_screenshot` 抽取主页，再返回列表。
  - 但模型推理本身不是显式 chain，不保留模型中间推理。

## 6.3 AI 数据输入输出

- 输入格式：
  - 图片输入：Android/Auto.js 上传 JPEG base64。
  - `QwenChatClient._build_image_content` 拼成 `data:image/jpeg;base64,...`。
  - 文本输入：Prompt 包含当前 package_name、任务说明、JSON 格式要求，或 lead_entry 字段。
- 输出格式：
  - 抖音主页分析：
    - `screen_type`
    - `nickname`
    - `douyin_id`
    - `bio`
    - `is_target_customer`
    - `contact_info`
    - `reasoning`
  - 通用 App 分析：
    - `screen_type`
    - `headline`
    - `summary`
    - `contact_info`
    - `is_potential_lead`
    - `reasoning`
  - 坐标：
    - `bbox_2d` 或 `x_min/y_min/x_max/y_max`，归一化到 0-1000，再换算为真实像素。
  - 跟进建议：
    - `recommended_channel`
    - `contact_strategy`
    - `first_touch_message`
    - `follow_up_message`
    - `next_step`
    - `reasoning`
- 结构化解析：
  - `_strip_markdown_json` 去掉 markdown code fence。
  - `json.loads` 解析。
  - `_normalize_analysis_result`、`_normalize_generic_analysis_result`、`_normalize_follow_up_advice_result` 做字段兜底。
  - `_normalize_bbox_2d`、`_coerce_bbox_items` 做坐标容错。
- Schema 校验：
  - 没有 JSON Schema。
  - 没有 pydantic 校验模型输出。
  - 主要依赖手写字段转换和 bool 强转。
- AI 输出流向：
  - `analyze_screenshot` 输出进入 `DataManager.save_target` 和 `ActionResponse.screen_type`。
  - `get_multiple_element_coordinates` 输出进入 `DouyinListProfile.user_queue` 和点击坐标。
  - `generate_follow_up_advice` 输出进入 `lead_metadata.json`。
  - 前端通过 `/status`、`/leads`、`/leads/{id}/advice` 间接读取。

## 6.4 AI 工程化水平

- Prompt 管理：弱。Prompt 写死在 `server/vision.py`，没有版本化、模板化、配置化。
- 缓存：没有模型结果缓存。每帧/每阶段都可能重新请求模型。
- 重试机制：没有针对 Qwen 请求的明确重试。失败直接更新 health 并返回 error/fallback。
- 限流/费用控制：
  - Android 端有 `FRAME_UPLOAD_INTERVAL_MS = 1800L`。
  - WebSocket 有 `LIVE_FEED_MIN_INTERVAL_MS`。
  - 后端没有模型调用级别的限流、预算、队列、熔断。
- 评估逻辑：没有标注集、准确率统计、离线回放评估、Prompt 回归测试。
- 日志与追踪：
  - 有 raw/parsed response 日志开关。
  - 有 `VISION_DEBUG_DIR` 保存网格图。
  - 但没有 request_id、成本、token 数、延迟统计、模型版本实验记录。
- 替换模型：
  - 可以通过 `QWEN_MODEL` 和 `QWEN_BASE_URL` 替换同协议模型。
  - 代码层只抽了 `QwenChatClient`，没有 provider interface。
- 维护性：
  - 短期可维护。
  - 长期随着 Prompt 数量增加会难维护，因为 Prompt、解析、业务规则混在 `vision.py`。

## 6.5 AI 的问题与上限

- 最大优点：
  - 用一个 Qwen OpenAI-compatible client 覆盖视觉识别、坐标定位、文本生成，工程入口简单。
  - 后端不是完全放任模型决策，而是用 profile 状态机和动作白名单限制执行边界。
  - Android 端也二次校验动作，降低 VLM 坐标错误造成误触的概率。
- 最大问题：
  - 关键链路高度依赖截图识别和 Prompt 稳定性，缺少可测量的准确率和失败回放闭环。
  - 每个候选列表页面先用 VLM 找坐标，再进入主页再用 VLM 分析，成本和延迟会随操作次数线性增长。
- 脆弱点：
  - 抖音 UI 变化、字体/布局/弹窗/网络加载状态会影响 `screen_type` 和坐标。
  - Prompt 要求“黑色粗体用户名”等视觉描述，跨机型、深色模式、不同版本可能失效。
  - `is_target_customer` 判定过于依赖“有联系方式”，会漏掉无联系方式但高价值的潜客。
  - 没有对 contact_info 做强校验，可能把无关文本误认为联系方式。
  - 坐标由模型 bbox 换算，误差可能导致点进视频、广告、关注按钮或其他元素。
- 高成本/低稳定性/幻觉风险：
  - 模型 raw response 可能包含幻觉联系方式或过度解读 bio。
  - 没有 token 成本统计和批处理策略。
  - `VISION_LOG_RAW_RESPONSE=1` 在生产可能暴露线索隐私。
  - 没有模型输出审计字段和截图证据绑定，后续难排查某条线索为何被判定。

# 7. 数据流与存储结构

## 数据从哪里来

- 手机实时截图：Android `AgentExecutionService.kt` 或 Auto.js `client/main.js`。
- 移动端状态：package_name、activity_name、timestamp、device_token。
- 人工操作：Web/Android 的登录、启动/停止、线索编辑、CRM 配置、时间线、AI 建议生成。
- 模型输出：Qwen 视觉分析、坐标定位、跟进建议。

## 数据处理链路

```text
截图 base64
  -> /analyze
  -> 保存原始截图: capture_sessions/
  -> 推流到 WebSocket: FrameBroadcastHub
  -> profile 状态机:
      -> 坐标检测 / 页面分析 / 通用页面摘要
      -> 动作建议 ActionResponse
      -> 命中线索 save_target
  -> Android 执行动作并上报 execution-report
```

## 存储位置

- 原始数据：
  - `capture_sessions/<session_id>/*.jpg`
  - `capture_sessions/latest.jpg`
  - 当前本地统计：896 个 `.jpg` 文件，总大小约 152.6 MB。
- 结构化线索：
  - `target_customers.jsonl`
  - 当前本地统计：7 行线索记录。
  - 字段结构：`timestamp`、`data.screen_type`、`data.nickname`、`data.douyin_id`、`data.bio`、`data.contact_info`、`data.is_target_customer`、`data.reasoning`。
  - 注意：本地样本首行没有顶层 `id`，说明历史数据和新数据格式存在兼容问题；`DataManager._entry_target_id` 会运行时补算。
- 线索结果数据/经营数据：
  - `lead_metadata.json`
  - 当前本地统计：5 个 meta 条目。
  - 字段：`status`、`tags`、`notes`、`starred`、`timeline`、`advice`、`follow_up_due_at`、`follow_up_completed`、`updated_at`、`updated_by`。
- CRM 配置：
  - `crm_sync_config.json`
  - 当前本地状态：`enabled=false`，webhook 未配置。
- 账号权限：
  - `users.json`
  - 当前本地统计：1 个 owner 用户，密码 hash 存在。

## 核心数据实体关系

```text
target_customers.jsonl entry
  id: target_douyin_<hash> 或 target_sig_<hash>
  timestamp
  data: VLM 输出

lead_metadata.json[target_id]
  status / tags / notes / starred
  timeline[]
  advice
  follow_up_due_at / follow_up_completed

get_all_targets()
  -> 读取 target_customers.jsonl
  -> 计算/补齐 id
  -> 合并 lead_metadata.json
  -> 调 _score_lead 生成 insight
  -> 返回给 /leads
```

## 去重、清洗、标准化、标签化

- 去重：
  - `DataManager.seen_target_ids` 初始化时从 `target_customers.jsonl` 读取。
  - `save_target` 对重复 target_id 返回 False，不重复追加。
- 清洗：
  - 文本 trim/lower。
  - 标签去空、去重。
  - follow_up_due_at 支持 `YYYY-MM-DD HH:MM`、`YYYY-MM-DD HH:MM:SS`、`YYYY-MM-DD` 解析，保存为分钟级。
- 标准化：
  - `_build_target_id` 生成稳定 id。
  - `_build_meta` 合并默认 meta 和已有 meta。
- 标签化：
  - 后端接口支持手动标签。
  - 没有 AI 自动打标签。

## 导出与报表

- Web 端：
  - `web/src/App.tsx` 的 `downloadCSV` 导出线索 CSV。
- Android 端：
  - 线索管理更完整，但未看到本地文件导出实现。
- 报表：
  - `/analytics/funnel` 返回漏斗、source breakdown、channel breakdown。
  - Android Strategy 页面使用该接口。
  - Web 未完整展示该报表。

# 8. 接口与前后端页面梳理

## 后端接口列表

- 设备端接口：
  - `POST /device/heartbeat`：设备心跳，返回 run_enabled、awaiting_start、session_id。
  - `POST /device/control/start`：设备 HUD 启动任务。
  - `POST /device/control/stop`：设备 HUD 停止任务。
  - `POST /device/execution-report`：设备上报动作执行结果。
  - `POST /analyze`：核心截图分析接口，返回 `ActionResponse`。
- 实时画面：
  - `GET /screenshot`：返回最新截图文件。
  - `WebSocket /ws/live-feed`：推送实时 JPEG base64。
- 鉴权：
  - `POST /auth/register`
  - `POST /auth/login`
  - `GET /auth/me`
- 管理员：
  - `GET /admin/users`
  - `POST /admin/users/{user_id}/approve`
  - `POST /admin/users/{user_id}/reject`
  - `POST /admin/users/{user_id}/role`
- 任务控制：
  - `POST /control/start`
  - `POST /control/stop`
  - `GET /profiles`
  - `POST /task/configure`
  - `GET /status`
- 线索：
  - `GET /leads`
  - `POST /leads/bulk-meta`
  - `POST /leads/{lead_id}/meta`
  - `POST /leads/{lead_id}/timeline`
  - `POST /leads/{lead_id}/advice`
- CRM/分析：
  - `GET /crm/config`
  - `POST /crm/config`
  - `POST /crm/sync`
  - `GET /analytics/funnel`
- 根接口：
  - `GET /` 返回 endpoint 列表。

## 鉴权方式

- 用户端：
  - 登录后拿到 HMAC token。
  - HTTP 使用 `Authorization: Bearer <token>`。
  - WebSocket 和图片接口可用 query `token=...`。
- 设备端：
  - `DEVICE_API_TOKEN` 校验。
  - 可通过 header `X-Device-Token` 或 body `device_token`。
- 角色：
  - `owner`：最高权限，可审批、拒绝、改角色。
  - `admin`：可审批、拒绝。
  - `user`：审核通过后可访问业务控制台。

## Web 页面/视图

- `AuthView`：登录/注册，调用 `/auth/login`、`/auth/register`。
- `PendingView`：未审核/被拒绝状态。
- `AdminUserPanel`：用户审核和角色管理，调用 `/admin/users` 系列接口。
- `DashboardView`：
  - 状态：`GET /status`
  - 线索：`GET /leads`
  - 截图兜底：`GET /screenshot?token=...`
  - 实时画面：`WebSocket /ws/live-feed?token=...`
  - 控制：`POST /control/start`、`POST /control/stop`
  - 导出：前端本地组装 CSV。
- 已完成度：
  - Web 已能做基础指挥中心和权限管理。
  - Web 未接入 `/profiles`、`/task/configure`、`/crm/*`、`/analytics/funnel`、`/leads/*/meta`、`/leads/*/timeline`、`/leads/*/advice`。

## Android 页面/视图

- 入口和状态管理：
  - `MainActivity.kt`、`AppViewModel.kt`。
- 页面分区：
  - `AppSection.Home`
  - `AppSection.Tasks`
  - `AppSection.Leads`
  - `AppSection.Strategy`
  - `AppSection.Devices`
- 主要 UI：
  - `ProductUi.kt`：首页、任务、线索、策略/分析。
  - `ExecutorUi.kt`：执行器、权限、录屏、HUD、审计流。
  - `UiParts.kt`：可复用卡片和线索组件。
- Android 调用接口：
  - 几乎覆盖后端除 admin 审核外的大部分业务接口，包括线索元数据、批量更新、时间线、AI 建议、CRM 配置/同步、漏斗分析、profile 配置。
- 已完成度：
  - Android 产品骨架更完整。
  - 但真实可用性依赖权限授权、后端在线、Qwen 可用、抖音页面稳定。

## 请求/响应结构

- 后端模型在 `server/schemas.py`。
- Android DTO 在 `android_app/app/src/main/java/com/codefield/tiktokauto/control/data/Models.kt`。
- 主要一致性：
  - `ActionRequest` / `AnalyzeRequest`
  - `ActionResponse` / `DeviceActionCommand`
  - `StatusResponse`
  - `LeadEntry` / `LeadPayload` / `LeadMeta` / `LeadInsight`
  - `TaskConfigureRequest`
  - `CrmSyncRequest`
- 风险：
  - Web 的 `LeadData` interface 只覆盖基础字段，没有跟上后端 `meta`、`insight` 扩展。

## 文件上传、导出、分页、筛选、搜索、批量操作

- 文件上传：
  - 没有传统 multipart 上传。
  - 截图以 base64 JSON 上传。
- 导出：
  - Web CSV 导出。
  - CRM webhook 同步。
- 分页：
  - `GET /leads` 无分页，直接返回全部。
  - `GET /admin/users` 无分页。
- 筛选：
  - 后端 `/leads` 无 query 筛选。
  - Android 前端本地筛选状态/优先级。
- 搜索：
  - 未实现线索搜索。
- 批量操作：
  - 后端 `POST /leads/bulk-meta` 支持批量状态、标签、星标。
  - Android 已接入；Web 未接入。

## UI 层与业务逻辑耦合

- Web：
  - `web/src/App.tsx` 是单文件大组件，API、状态、UI、CSV 导出、WebSocket 都混在一起，耦合较重。
- Android：
  - `AppViewModel.kt` 很大，集中处理登录、刷新、控制、任务配置、CRM、线索管理、AI 建议等，属于“胖 ViewModel”。
  - 但 UI 与 API repository 有一定分层，优于 Web。

# 9. 自动化/爬虫/平台交互能力

## 平台交互方式

- 不是抖音官方 API。
- 不是服务端网页抓取。
- 不是 Playwright/Selenium 浏览器自动化。
- 实际方式：
  - Android 截屏。
  - VLM 理解画面。
  - Android Accessibility 或 Auto.js 模拟点击、滑动、返回。

## 登录态处理

- 抖音账号登录态不由项目管理。
- 项目假设设备上抖音已经登录，且用户手动打开到合适页面。
- 后端只根据 package_name 判断是否在 `com.ss.android.ugc.aweme`，不存抖音 cookie/token。

## Cookie / token / session 管理

- 抖音平台 token：未接触、未存储。
- 本系统 token：
  - 后台用户 token 在 `users.json` + HMAC token 体系中。
  - 设备 token 在 `server/.env` 的 `DEVICE_API_TOKEN`。
- 截图 session：
  - `CaptureSessionManager` 用时间戳 session_id 管理截图会话。

## 采集对象

- `DouyinListProfile`：
  - 抖音搜索页或列表页中的可见用户卡片。
  - 进入个人主页后采集昵称、抖音号、简介、联系方式、模型判定依据。
- `DouyinObserveProfile`：
  - 当前已打开的抖音个人主页或其他抖音画面，只观察不执行动作。
- `GenericAppObserveProfile`：
  - 任意 App 当前页面，抽取 headline、summary、contact_info 和 lead intent。

## 风控风险

- 平台风控：
  - 自动点击、自动滑动、批量浏览主页都可能触发抖音风控。
  - 当前无账号池、IP 代理池、频控策略、异常验证码识别、封禁保护。
- 行为风控：
  - Auto.js 和 Accessibility 手势仍可能被平台或系统行为模式识别。
  - 当前动作节奏主要是固定 sleep/cooldown，不是真人化策略。
- 合规风险：
  - 采集公开联系方式仍涉及个人信息处理合规。
  - 当前没有用户授权、数据脱敏、数据保留期限、删除流程、合规审计。

## 稳定性

- 优点：
  - Android 原生端比 Auto.js 旧脚本更稳定，有 HUD、权限检查、安全边界和执行回执。
  - 后端 profile 有 package recovery、return-to-list、click retry 等恢复逻辑。
- 不稳定点：
  - VLM 坐标误差。
  - 抖音 UI 更新。
  - 弹窗、广告、验证码、加载失败。
  - 屏幕分辨率和系统厂商差异。
  - 后端单进程内存状态重启丢失。

## 真实可用与实验性代码

- 真实可用基础：
  - Android 截图推帧。
  - `/analyze` 调 VLM。
  - profile 状态机返回动作。
  - Android 无障碍安全执行。
  - 线索写入 JSONL。
- 实验/旧方案：
  - `client/main.js` 是旧 Auto.js 端，缺少 Android 原生端的动作白名单、执行回执、HUD 审计。
  - `VisionService.get_element_grid_cell` 更像调试/备用能力。
  - `architecture.md` 中 antigravity/LangGraph、PostgreSQL/Redis、Docker Compose 未落地。

# 10. 部署与运维分析

## 如何部署

- 后端：
  - Python venv 安装 `server/requirements.txt`。
  - 配置 `server/.env`。
  - systemd 使用 `deploy/tiktok-agent.service`。
- Web：
  - `cd web && npm run build`。
  - Nginx alias 指向 `web/dist`。
- Nginx：
  - 反代 `/tiktok_auto/api/` 到 FastAPI。
  - 静态托管 `/tiktok_auto/`。
- Android：
  - Android Studio 构建 APK。
  - 设备授权通知、悬浮窗、录屏、无障碍。

## 依赖服务

- 必需：
  - Python 3.x。
  - Node/npm 用于 Web 构建。
  - Android 构建环境用于原生端。
  - Qwen/DashScope 可访问网络和 API Key。
  - Android 真机或模拟器。
- 非必需但文档提到：
  - Nginx。
  - systemd。
  - SOCKS 代理，`deploy/diag_503.sh` 有检查。
- 当前不需要：
  - PostgreSQL。
  - Redis。
  - GPU。
  - Docker。

## 本地开发和线上部署差异

- 本地：
  - `start_system.bat` 启动后端和 Vite。
  - Vite proxy 代理 `/api`。
  - Web base 为 `/`。
- 线上：
  - 后端 systemd 跑 8000。
  - Web build base 为 `/tiktok_auto/`。
  - Nginx 反代 `/tiktok_auto/api/`。
  - `README.md` 说明 WebSocket 线上地址是 `/tiktok_auto/api/ws/live-feed`。

## 容器化程度

- 当前没有容器化。
- `architecture.md` 提到 Docker Compose，但仓库没有对应实现。

## 是否适合单机部署

- 当前适合单机部署，甚至更偏单机：
  - JSON 文件存储。
  - 单进程内存状态。
  - systemd + Nginx。
- 不适合直接横向扩展：
  - 多进程会导致 `AgentBrain`、`FrameBroadcastHub`、`CaptureSessionManager` 状态不共享。
  - JSON 文件并发写有风险。

## 是否适合多人协作或 SaaS

- 已有用户角色、审批、鉴权，是 SaaS 化雏形。
- 但还不适合多人/多租户生产：
  - 没有租户隔离。
  - 没有设备归属。
  - 线索文件全局共享。
  - WebSocket/frame_hub 全局共享。
  - 没有数据库事务、审计权限、操作日志持久化。

# 11. 当前完成度评估

## 已经完成的部分

- FastAPI 后端主入口和完整接口列表。
- Qwen OpenAI-compatible VLM 客户端。
- AI startup health check。
- 三个 profile：
  - `douyin_list`
  - `douyin_observe`
  - `generic_app_observe`
- 抖音列表扫描、队列处理、点击主页、主页识别、返回列表。
- JSONL 线索沉淀、去重、meta、时间线、AI 建议、CRM webhook 配置与同步。
- 用户注册、登录、审批、角色。
- Web 指挥中心基础功能。
- Android 原生工作台和执行器底座。
- systemd/Nginx 部署模板。
- 503 诊断脚本。

## 半完成的部分

- CRM：有 webhook 同步，但没有具体 CRM 适配器、字段映射、失败重试队列。
- 统计：有漏斗接口，但数据来自人工状态和本地文件，缺少真实转化归因。
- 线索经营：Android UI 较完整，Web UI 很基础；多端能力不一致。
- 多 profile：后端支持，但 Web 不支持配置；Android 支持配置。
- AI 建议：后端和 Android 有，Web 没有；缺少评估和成本管理。

## 只有接口/空壳/草稿的部分

- 产品路线中的多平台获客平台化：`docs/product-evolution-roadmap.md` 是路线图，只有 `GenericAppObserveProfile` 初步实现。
- Docker Compose、PostgreSQL、Redis：只在 `architecture.md` 中出现，未实现。
- antigravity / LangGraph：文档提到，代码未使用。
- 多设备管理：Android 执行器有设备端能力，但后端没有设备表、设备列表、设备归属。

## 明显还没打通的链路

- “发现线索 -> 自动触达 -> 回复跟进 -> 转化成交”没有闭环。
- “AI 识别 -> 自动标签 -> 自动优先级排序 -> 任务分发”未完整打通。
- “CRM 同步 -> CRM 回写状态 -> 漏斗复盘”未打通。
- “截图证据 -> 线索详情证据回放”未产品化，只保存了截图会话。

## 看似存在但实际不可用或弱可用

- README/architecture 中的 PostgreSQL、Redis、Docker Compose 与代码不一致。
- `client/main.js` 看似完整移动端执行器，但与 Android 原生端相比缺少安全策略和产品化 UI，更像 legacy demo。
- Web 端看似“指挥中心”，但不支持任务 profile 配置、线索编辑、AI 建议、CRM、分析。
- AI “意向识别”目前只是 Prompt 输出和规则评分，没有独立质量保障。

## demo 感强的地方

- Web UI 指标卡中趋势条是固定数组视觉效果，不是真实趋势。
- `current_keyword` 在 `/status` 中固定返回 `"N/A"`。
- 数据库存储使用本地 JSON/JSONL。
- `target_customers.jsonl` 历史数据无 id，靠运行时兼容。

## 已经有产品雏形的地方

- Android App 的五入口结构：Home/Tasks/Leads/Strategy/Devices。
- 线索 meta、时间线、AI advice、CRM webhook、漏斗分析组合起来已经接近“轻量 CRM + 获客执行器”。
- 后端 profile 抽象让系统从单一抖音脚本演进为多场景获客底座成为可能。

# 12. 技术债与问题清单

## 严重问题

- 没有生产级数据库：`server/storage.py` 使用 `target_customers.jsonl`、`lead_metadata.json`、`crm_sync_config.json`、`users.json`。多进程、多用户、多设备下容易并发写冲突、数据丢失、难备份、难审计。
- 敏感配置和业务数据在工作区内存在：`server/.env`、`users.json`、`target_customers.jsonl`、`capture_sessions/`。虽然 `.gitignore` 已忽略这些文件，但本地交接和部署时必须避免泄漏 API Key、用户 hash、联系方式和截图。
- 关键业务状态在内存中：`AgentBrain`、`DouyinListProfile.user_queue`、`current_target`、`FrameBroadcastHub`、`last_device_heartbeat`。后端重启或多 worker 会破坏任务连续性。
- 缺少测试：未发现后端 pytest、前端测试、Android 测试。状态机、模型输出解析、鉴权、存储、CRM 同步都没有自动回归。
- AI 成本和稳定性不可控：`server/vision.py` 没有模型调用重试、预算、缓存、限流、token 统计、离线评估。
- 风控与合规不足：`client/main.js`、`AgentAccessibilityService.kt` 实际可自动浏览/点击抖音，但没有账号风控策略、频率策略、数据合规策略、隐私保留策略。
- WebSocket / screenshot token 放在 query：`web/src/App.tsx`、`server/frame_stream.py` 支持 `?token=`，线上日志或代理可能记录 token。
- CORS 全开放：`server/main.py` 使用 `allow_origins=["*"]`，生产不应如此。

## 中等问题

- 文档与实现不一致：`architecture.md` 提到 antigravity/LangGraph、PostgreSQL、Redis、Docker Compose；当前代码没有这些依赖和配置。
- Prompt 写死在业务代码：`server/vision.py` 中多个大段 Prompt 与解析逻辑混在一起，后续调参和版本回滚困难。
- 前后端能力不一致：Android 已接入 profile/CRM/analytics/advice/lead meta，Web 只接入基础状态和线索列表。
- 单文件过大：`web/src/App.tsx`、`server/main.py`、`server/vision.py`、`server/task_profiles.py`、`android_app/.../AppViewModel.kt` 都承载过多职责。
- 接口无分页：`GET /leads`、`GET /admin/users` 返回全部，线索增长后性能会变差。
- 缺少设备模型：后端只有心跳时间和 session，没有 device_id、设备状态列表、设备归属、设备 token 轮换。
- CRM 同步无队列：`/crm/sync` 直接同步 webhook，失败只记录状态，不重试、不按线索级别记录失败。
- 模型输出校验较弱：只有手写 normalize，没有 pydantic schema 和字段级置信度。
- 截图数据增长不可控：`capture_sessions/` 当前已约 152.6 MB，没有清理策略、压缩策略和留存策略。
- Android 默认 `android:usesCleartextTraffic="true"`：便于本地调试，但生产应限制。

## 轻度问题

- README 部分文字有历史遗留乱码：`README.md` 中 `OWNER_DISPLAY_NAME=绯荤粺...` 与 `server/.env.example` 的 UTF-8 正常中文不一致。
- 命名仍有 TikTok/Douyin 混用：项目目录是 `tiktok_auto`，业务实际是抖音/Douyin。
- Web 状态文案仍有旧模式残留：`AGENT_MODE_LABELS` 只定义 `list_only`，而后端返回 `profile_routed`。
- `server/requirements.txt` 重复 `python-dotenv`，且未锁版本。
- `target_customers.jsonl` 历史记录无顶层 id，新旧数据格式并存。
- `start_system.bat` 和 `start_debug_system.bat` 内容高度重复。
- 运行数据在项目根目录，虽然 gitignore 忽略，但目录边界不够清晰。

## 废弃模块、新旧并存

- `client/main.js`：Auto.js 旧执行器，仍能跑，但已经被 Android 原生执行器替代为主方向。
- `server/debug_agent.py`：legacy compatibility entrypoint，只是转发到 `server.main`。
- `deploy/tiktok-agent-debug.service`：legacy alias，实际也启动 `server.main`。
- `architecture.md`：偏早期设想，包含未落地技术。
- `docs/product-evolution-roadmap.md`：更接近当前作者的新方向，强调“商用获客应用/多平台获客工作台/线索沉淀与跟进系统”。

## 作者当前开发思路推断

- 早期思路：先做一个 Mobile Agent，用截图 + VLM + Auto.js 实现抖音页面自动化。
- 中期思路：把后端统一到 `server.main`，补 Web 指挥中心、鉴权、健康检查、Nginx 部署。
- 近期思路：从“脚本/执行器”升级为“商用获客工作台”，重点推进 Android 原生 App、profile 化任务、线索经营、CRM、AI 跟进建议、设备 HUD 和审计。

# 13. 项目亮点与可复用价值

- `server/task_profiles.py` 的 profile 抽象方向合理：把抖音列表获客、抖音观察、多平台观察拆成不同策略，比把所有逻辑写在一个 Agent 中更可扩展。
- 动作能力分层合理：`server/action_capabilities.py` 把 idle/back/scroll/click 等动作标成 L0/L1/L2、capability、verification_hint，Android 端再校验 allowed actions 和 allowed click rules，这是自动化安全边界的雏形。
- Android 原生执行器底座价值高：MediaProjection、Accessibility、HUD、审计日志、动作冷却、安全坐标边界、前台服务已经形成可复用的移动端执行框架。
- 线索经营模型已有雏形：`lead_metadata.json` 支持状态、标签、备注、时间线、跟进时间、AI 建议，已经从“采集数据”走向“经营线索”。
- Qwen 健康检查和状态展示实用：`VisionService.run_startup_health_check`、`/status.ai_service`、Web/Android 的 AI 状态展示能快速定位模型不可用问题。
- 部署诊断脚本实用：`deploy/diag_503.sh` 覆盖 systemd、Nginx、端口、代理、DashScope 连通性和日志，适合 ECS 运维。
- 产品演进路线清晰：`docs/product-evolution-roadmap.md` 明确不再做通用助手，而是收敛到获客工作台、线索沉淀、AI 赋能和执行器底座。
- 可抽象成通用平台能力：
  - 移动端截图推帧执行器。
  - Profile-driven mobile automation。
  - VLM UI grounding。
  - 线索池 + AI advice。
  - Web/Android 统一控制台。
  - 截图会话回放与审计。

# 14. 下一步演进建议

## 技术上优先该做什么

- 第一优先级：迁移到生产级数据库。
  - 建议 PostgreSQL。
  - 表至少包括 users、devices、tasks、capture_sessions、frames、leads、lead_meta、lead_timeline、ai_runs、crm_sync_jobs。
  - `DataManager` 可以先改成 repository interface，再做 JSON -> DB 迁移。
- 第二优先级：补 AI 调用治理。
  - 抽 `PromptTemplate` 或 `prompts/` 目录。
  - 给每次 AI 调用记录 request_id、model、prompt_version、latency、success、error、parsed_json、关联 screenshot/session/lead。
  - 增加超时重试、限流、熔断、成本统计。
  - 建立小型离线评估集：抖音列表页、主页、异常页、弹窗、视频流。
- 第三优先级：重构胖文件。
  - `server/main.py` 拆 router：auth、device、task、leads、crm、analytics、frames。
  - `server/vision.py` 拆 client、prompts、parsers、health。
  - `web/src/App.tsx` 拆 API client、auth store、dashboard、admin、feed、lead table。
  - `AppViewModel.kt` 拆 UseCase/Repository/State reducers。
- 第四优先级：设备和任务模型。
  - 引入 device_id。
  - 设备注册、设备状态、当前任务、最近帧、执行权限、所属用户。
  - 不要全局 `last_device_heartbeat`。
- 第五优先级：截图留存策略。
  - 按 session 限制保留天数/容量。
  - 支持为线索绑定关键证据截图。
  - 生产默认不要保存每一帧，或做压缩/采样。
- AI 部分该怎么改进：
  - 把“联系方式抽取”和“目标客户判断”拆成两个输出阶段，减少一个判断错误影响全链路。
  - 对 contact_info 加正则和 LLM 二次校验。
  - 引入 confidence 和 evidence_text。
  - 对点击坐标引入“低置信度只建议不执行”的策略。
- 哪些功能应该删掉重做：
  - 直接 JSON 文件存储应逐步废弃。
  - Web 单文件大组件应重构。
  - README 中旧部署/旧架构描述应按实际更新。
- 哪些功能可以先保留：
  - profile 状态机。
  - Android 执行器安全边界。
  - Qwen client 的 OpenAI-compatible 封装。
  - CRM webhook 作为最小集成方式。

## 产品上优先该做什么

- 最小可用闭环：
  1. 运营者选择 profile 和任务目标。
  2. 设备连接并上传画面。
  3. 系统从抖音列表发现候选人。
  4. 打开主页识别联系方式。
  5. 线索入库并带证据截图。
  6. 人工确认/编辑线索状态。
  7. AI 生成首触话术。
  8. 人工完成触达并记录时间线。
  9. CRM webhook 同步。
  10. 漏斗看板显示采集到触达的转化。
- 最值得先打通的获客场景：
  - “抖音搜索用户列表 -> 进入主页 -> 识别公开联系方式 -> 生成首触话术 -> 人工跟进记录”。
  - 暂时不要做自动私信，先把人工辅助闭环做稳定。
- 减少“看起来很多功能，其实没有闭环”的方式：
  - Web 和 Android 至少统一一个主闭环，不要 Web 只展示、Android 才能经营。
  - 每个线索必须有状态、证据、建议、下一步动作。
  - 指标只展示真实数据，不展示装饰性趋势。
- 尽快做成能演示/试运营的最小路线：
  - 固定一个抖音 profile。
  - 加数据库。
  - 加线索详情页和证据截图。
  - 加人工确认按钮：“有效/无效/待跟进/已联系”。
  - 加 AI 话术生成和一键复制。
  - 加 CRM webhook 同步。
  - 加每日采集量和命中率报表。
  - 暂不做多账号、多设备、多平台自动触达。

# 15. 最终总结

这个项目是一个以移动端视觉 Agent 为底座的抖音获客系统。它通过 Android 设备或 Auto.js 脚本持续上传手机截图，后端 FastAPI 调用阿里云百炼 Qwen 多模态模型理解抖音页面，识别用户列表、打开候选主页、抽取昵称/抖音号/简介/公开联系方式，并把符合条件的潜在线索写入本地 JSONL。系统同时提供 Web 指挥中心和 Android 原生工作台，支持登录审批、任务启停、实时画面、线索查看、线索状态管理、AI 跟进建议、CRM webhook 同步和漏斗统计。

从工程成熟度看，它已经具备可运行雏形，尤其是后端 profile 状态机、Android 执行器安全策略、Qwen VLM 封装、线索经营数据结构和部署诊断脚本都值得保留。但它还不能按生产 SaaS 标准上线，主要原因是没有数据库和多租户/多设备模型，关键状态保存在内存，AI Prompt 和解析缺乏治理，模型成本和准确性不可评估，自动化平台风控与数据合规尚未系统设计。当前最适合的定位是“可演示、可小规模试运行的 AI 获客工作台原型”，而不是稳定商用品。

AI 的价值在这个项目中非常明确：它让系统能够在没有抖音官方 API 的情况下理解移动端页面、定位用户卡片、判断主页是否有线索价值并生成跟进话术。项目难点也集中在这里：VLM 输出不稳定、UI grounding 容易偏移、联系方式抽取可能误判、频繁模型调用成本较高。下一步应优先把“抖音列表获客 -> 线索入库 -> 人工确认 -> AI 话术 -> CRM 同步 -> 漏斗复盘”这条闭环做稳，再考虑多平台、多设备和更自动化的触达能力。

# 附录：我最建议立即阅读的 10 个关键文件

1. `server/main.py`：后端总入口，所有 API、WebSocket、启动逻辑、全局 Agent 状态都在这里。
2. `server/agent.py`：AgentBrain 编排层，能看清 profile 路由、VisionService 和 DataManager 如何组合。
3. `server/task_profiles.py`：抖音列表获客、观察模式、多平台观察的核心状态机和动作决策。
4. `server/vision.py`：AI 核心，包含 Qwen 客户端、所有 Prompt、模型输出解析、坐标定位和跟进建议。
5. `server/storage.py`：当前数据模型事实来源，线索去重、meta、评分、漏斗、CRM 结果都在这里。
6. `server/auth.py`：用户系统、角色审批、自定义 token、密码哈希和 owner bootstrap。
7. `android_app/app/src/main/java/com/codefield/tiktokauto/control/execution/AgentExecutionService.kt`：Android 截图推帧、请求 `/analyze`、接收动作、上报执行回执的主链路。
8. `android_app/app/src/main/java/com/codefield/tiktokauto/control/execution/AgentAccessibilityService.kt`：真正执行 back/scroll/click/drag 的无障碍服务，也是动作风控边界。
9. `android_app/app/src/main/java/com/codefield/tiktokauto/control/AppViewModel.kt`：Android 产品工作台的业务状态和接口调用全集。
10. `web/src/App.tsx`：Web 指挥中心现状，能看出 Web 已完成和缺失的功能边界。
