# Douyin Lead Acquisition Agent

Current mainline: FastAPI backend + native Android control app + lightweight web dashboard. The old Auto.js script is kept under `legacy/autojs_client/` only as a fallback reference.

## Project Layout

- `server/`: backend brain, API routes, task profiles, vision model client, schemas, and JSON storage.
- `android_app/`: native Android command center and executor, including Accessibility/MediaProjection/HUD runtime.
- `web/`: existing dashboard frontend.
- `deploy/`: systemd, Nginx, and diagnosis scripts.
- `runtime/`: local runtime data, screenshots, and vision debug output. This directory is ignored by git.
- `docs/`: roadmap, audits, and historical docs.
- `legacy/`: old or non-mainline implementations retained for reference.

## Setup & Run

### Backend

```bash
cd server
pip install -r requirements.txt
cd ..
python -m server.main
```

Server runs at `http://0.0.0.0:8000`.

Important runtime paths now default to:

- `runtime/data/target_customers.jsonl`
- `runtime/data/lead_metadata.json`
- `runtime/data/crm_sync_config.json`
- `runtime/data/users.json`
- `runtime/capture_sessions/`
- `runtime/vision_debug/`

### Android App

Use the native Android app in `android_app/` for the current main flow. The app sends heartbeats, screenshots, execution reports, and `/analyze` requests to the backend.

For backend URL resolution, Gradle checks `android_app/local.properties`, then `server/.env`, then the legacy script URL, then LAN detection, then `http://10.0.2.2:8000`.

### Legacy Auto.js Client

The old script moved to `legacy/autojs_client/main.js`. Keep it for fallback testing only; the current optimization path should focus on the native Android executor and backend state machine.

## Runtime Mode

- Backend entrypoint remains `python -m server.main`.
- Agent profiles are routed by `server/agent/`.
- Vision calls and parsing live under `server/vision/`.
- API route handlers live under `server/api/`.
- JSON storage lives under `server/data/`.

Use dashboard controls:

- `Start`: begin queue processing from the active task profile.
- `Stop`: pause automation while keeping live feed/session context.

## Deploy to ECS + Nginx

1. Build frontend:

```bash
cd web
npm run build
```

2. Start backend on ECS:

```bash
python -m server.main
```

3. Configure Nginx reverse proxy:

- Use `deploy/nginx.tiktok_auto.conf` as template.
- `/tiktok_auto/api/*` -> FastAPI `127.0.0.1:8000` (prefix stripped by Nginx).
- `/tiktok_auto/*` -> `web/dist` static files.
- Keep WebSocket upgrade headers for `/tiktok_auto/api/ws/live-feed`.

4. Set `server/.env`:

- `DASHSCOPE_API_KEY`
- `QWEN_MODEL=qwen3.5-plus`
- `QWEN_BASE_URL=https://dashscope.aliyuncs.com/compatible-mode/v1`
- `QWEN_ENABLE_THINKING=0`
- `QWEN_STARTUP_CHECK_ENABLED`
- `DEVICE_API_TOKEN`
- `AUTH_SECRET`
- `AUTH_USERS_FILE=runtime/data/users.json`

## Access Control

Protected dashboard endpoints require bearer token auth:

- `/status`
- `/leads`
- `/screenshot`
- `/admin/*`

Auth endpoints:

- `POST /auth/register`
- `POST /auth/login`
- `GET /auth/me`
- `GET /admin/users`
- `POST /admin/users/{user_id}/approve`
- `POST /admin/users/{user_id}/reject`
- `POST /admin/users/{user_id}/role`

