"""
AutoJSON Dashboard + Aggregator (Single-Port Mode)

Runs everything on http://localhost:9001:
- Dashboard UI:  GET  /dashboard
- Ingest API:    POST /ingest/frontend
                POST /ingest/backend
- Debug context: GET  /context
- API docs:      GET  /docs

This replaces the old split-port architecture (dashboard on 9001, ingest on 9000).
"""

from __future__ import annotations

import json
import os
import subprocess
import sys
import time
from pathlib import Path
from typing import Optional

from fastapi import BackgroundTasks, HTTPException, Request
from fastapi.middleware.cors import CORSMiddleware
from fastapi.responses import FileResponse, JSONResponse
from pydantic import BaseModel

_AUTOJSON_ROOT = Path(__file__).resolve().parents[1]
if str(_AUTOJSON_ROOT) not in sys.path:
    sys.path.insert(0, str(_AUTOJSON_ROOT))

import autojson_core.main as core_main  # noqa: E402
from autojson_core.main import app  # noqa: E402  (Core FastAPI app provides /ingest/* and /context)
from autojson_core.store import ErrorStore  # noqa: E402


DASHBOARD_PORT = 9001
service_config_file = Path(__file__).parent / ".service_config.json"


class PathRequest(BaseModel):
    path: str


class StartServiceRequest(BaseModel):
    project_path: Optional[str] = None


auto_restart_enabled = False
active_project_path: Optional[str] = None
ingest_enabled = True


def load_service_config() -> None:
    global auto_restart_enabled, active_project_path
    if not service_config_file.exists():
        return
    try:
        config = json.loads(service_config_file.read_text(encoding="utf-8") or "{}")
        auto_restart_enabled = bool(config.get("auto_restart", False))
        active_project_path = config.get("active_project_path") or None
    except Exception:
        return


def save_service_config() -> None:
    try:
        payload = {
            "auto_restart": bool(auto_restart_enabled),
            "active_project_path": active_project_path,
        }
        service_config_file.write_text(json.dumps(payload, indent=2), encoding="utf-8")
    except Exception:
        return


def _set_project_path(project_path: Optional[str]) -> None:
    global active_project_path
    active_project_path = (project_path or "").strip() or None
    save_service_config()

    if not active_project_path:
        return

    os.environ["AUTOJSON_PROJECT_PATH"] = active_project_path

    # Re-initialize store in-process so the dashboard immediately writes to the selected project.
    store_path = Path(active_project_path) / ".autojson_debug_context.json"
    core_main.error_store = ErrorStore(store_path=store_path)


# Load config before runtime, so the first ingest writes to the intended project path.
load_service_config()
if active_project_path:
    _set_project_path(active_project_path)


# Enable CORS (local tooling).
app.add_middleware(
    CORSMiddleware,
    allow_origins=["*"],
    allow_credentials=True,
    allow_methods=["*"],
    allow_headers=["*"],
)


@app.middleware("http")
async def ingest_toggle_middleware(request: Request, call_next):
    if not ingest_enabled and request.url.path.startswith("/ingest/"):
        return JSONResponse(status_code=503, content={"status": "disabled", "message": "Ingest disabled"})
    return await call_next(request)


# -----------------------------------------------------------------------------
# Dashboard UI
# -----------------------------------------------------------------------------

@app.get("/dashboard")
async def get_dashboard():
    dashboard_path = Path(__file__).parent / "index.html"
    return FileResponse(str(dashboard_path))


# -----------------------------------------------------------------------------
# Dashboard control endpoints (used by the UI)
# -----------------------------------------------------------------------------

@app.post("/start-service")
async def start_service(request: StartServiceRequest | None = None):
    global ingest_enabled
    ingest_enabled = True

    try:
        if request and request.project_path:
            _set_project_path(request.project_path)

        return {
            "status": "started",
            "mode": "single_port",
            "url": f"http://localhost:{DASHBOARD_PORT}",
            "project_path": active_project_path,
        }
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.post("/stop-service")
async def stop_service():
    global ingest_enabled
    ingest_enabled = False
    return {"status": "stopped", "mode": "single_port"}


@app.post("/restart-service")
async def restart_service():
    global ingest_enabled
    ingest_enabled = True
    try:
        # Best-effort reload of filter configuration.
        from autojson_core.main import reload_config as _reload_config  # type: ignore
        await _reload_config()
    except Exception:
        pass
    return {"status": "restarted", "mode": "single_port", "url": f"http://localhost:{DASHBOARD_PORT}"}


@app.get("/service-status")
async def service_status():
    return {
        "running": True,
        "ingest_enabled": ingest_enabled,
        "url": f"http://localhost:{DASHBOARD_PORT}",
        "project_path": active_project_path,
    }


@app.get("/auto-restart/status")
async def get_auto_restart_status():
    return {
        "enabled": auto_restart_enabled,
        "service_running": True,
        "mode": "single_port",
    }


@app.post("/auto-restart/enable")
async def enable_auto_restart(_background_tasks: BackgroundTasks):
    global auto_restart_enabled
    auto_restart_enabled = True
    save_service_config()
    return {
        "status": "enabled",
        "message": "Enabled (single-port mode). No separate service process is spawned.",
    }


@app.post("/auto-restart/disable")
async def disable_auto_restart():
    global auto_restart_enabled
    auto_restart_enabled = False
    save_service_config()
    return {"status": "disabled", "message": "Auto-restart disabled."}


@app.post("/open-folder")
async def open_folder(request: PathRequest):
    path = Path(request.path)
    if not path.exists():
        raise HTTPException(status_code=404, detail="Path not found")
    if os.name == "nt":
        os.startfile(str(path))  # type: ignore[attr-defined]
    else:
        subprocess.Popen(["xdg-open", str(path)])
    return {"status": "opened", "path": str(path)}


@app.post("/open-file")
async def open_file(request: PathRequest):
    path = Path(request.path)
    if not path.exists():
        raise HTTPException(status_code=404, detail="File not found")
    if os.name == "nt":
        os.startfile(str(path))  # type: ignore[attr-defined]
    else:
        subprocess.Popen(["xdg-open", str(path)])
    return {"status": "opened", "path": str(path)}


@app.post("/run-tests")
async def run_tests():
    try:
        dashboard_dir = Path(__file__).parent
        autojson_dir = dashboard_dir.parent
        result = subprocess.run(
            [sys.executable, "-m", "pytest", "tests/", "-v", "--tb=short"],
            cwd=str(autojson_dir),
            capture_output=True,
            text=True,
            timeout=60,
        )
        return {
            "status": "completed",
            "exit_code": result.returncode,
            "message": "All tests passed" if result.returncode == 0 else "Some tests failed",
            "stdout": result.stdout,
            "stderr": result.stderr,
        }
    except subprocess.TimeoutExpired:
        raise HTTPException(status_code=500, detail="Tests timed out")
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


# -----------------------------------------------------------------------------
# Time-travel endpoints (keep compatibility with existing UI)
# -----------------------------------------------------------------------------

def _run_time_travel_cmd(args: list[str], timeout_sec: int = 10) -> str:
    dashboard_dir = Path(__file__).parent
    autojson_dir = dashboard_dir.parent
    result = subprocess.run(
        [sys.executable, "scripts/time_travel.py", *args],
        cwd=str(autojson_dir),
        capture_output=True,
        text=True,
        timeout=timeout_sec,
    )
    return result.stdout or result.stderr or ""


@app.get("/time-travel/status")
async def time_travel_status():
    try:
        out = _run_time_travel_cmd(["status"], timeout_sec=10)
        return {"status": "success", "output": out, "has_archives": ".autojson_history" in out}
    except Exception as e:
        return {"status": "error", "message": str(e), "has_archives": False}


@app.get("/time-travel/list")
async def time_travel_list():
    try:
        out = _run_time_travel_cmd(["list"], timeout_sec=10)
        return {"status": "success", "output": out}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.get("/time-travel/compare-last-hour")
async def time_travel_compare_last_hour():
    try:
        out = _run_time_travel_cmd(["last-hour"], timeout_sec=10)
        return {"status": "success", "output": out, "has_comparison": "Comparing" in out}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


@app.get("/time-travel/compare-last-day")
async def time_travel_compare_last_day():
    try:
        out = _run_time_travel_cmd(["last-day"], timeout_sec=10)
        return {"status": "success", "output": out, "has_comparison": "Comparing" in out}
    except Exception as e:
        raise HTTPException(status_code=500, detail=str(e))


if __name__ == "__main__":
    import uvicorn
    print(f"Starting AutoJSON (single-port) on http://localhost:{DASHBOARD_PORT}")
    print(f"Dashboard: http://localhost:{DASHBOARD_PORT}/dashboard")
    print(f"Ingest:    http://localhost:{DASHBOARD_PORT}/ingest/frontend and /ingest/backend")
    time.sleep(0.2)
    uvicorn.run(app, host="localhost", port=DASHBOARD_PORT, log_level="info")
