from __future__ import annotations

import os
import time

from fastapi import APIRouter, Depends, HTTPException
from fastapi.responses import FileResponse, JSONResponse

from ..core import runtime
from ..core.auth import get_approved_user
from ..core.config import DEVICE_HEARTBEAT_TIMEOUT_SEC
from ..schemas import TaskConfigureRequest

router = APIRouter()


@router.post("/control/start")
async def control_start(current_user: dict = Depends(get_approved_user)):
    _ = current_user
    runtime.capture_sessions.ensure_session()
    runtime.capture_sessions.set_run_enabled(True)
    runtime.agent.begin_task()
    return {
        "message": "Task started.",
        "run_enabled": True,
        "session_id": runtime.capture_sessions.current_session_id,
    }


@router.post("/control/stop")
async def control_stop(current_user: dict = Depends(get_approved_user)):
    _ = current_user
    runtime.capture_sessions.set_run_enabled(False)
    runtime.agent.stop_task()
    runtime.latest_agent_signal.update(
        {
            "timestamp": time.strftime("%H:%M:%S"),
            "timestamp_ms": int(time.time() * 1000),
            "action": "idle",
            "action_layer": "L0",
            "action_capability": "noop",
            "action_source": "manual_control",
            "details": "Stopped by command center.",
            "sleep_ms": 1000,
            "planner_mode": "manual_control",
            "planner_rule": "manual_stop",
            "screen_type": None,
            "decision_reason": "The operator stopped the run from the command center.",
            "decision_context": "Run switch disabled via /control/stop.",
            "verification_hint": "none",
            "verification_state": "steady",
            "verification_summary": "Run switch disabled by the operator.",
            "requires_visual_analysis": False,
            "target_locked": False,
            "allowed_actions": runtime.agent.get_runtime_status().get("allowed_actions", []),
            "allowed_click_rules": runtime.agent.get_runtime_status().get("allowed_click_rules", []),
        }
    )
    return {
        "message": "Task stopped.",
        "run_enabled": False,
        "session_id": runtime.capture_sessions.current_session_id,
    }


@router.get("/profiles")
async def get_profiles(current_user: dict = Depends(get_approved_user)):
    _ = current_user
    return {
        "active_profile_id": runtime.agent.get_runtime_status()["active_profile_id"],
        "profiles": runtime.agent.list_profiles(),
        "task": runtime.agent.get_task_snapshot(),
    }


@router.post("/task/configure")
async def configure_task(
    request: TaskConfigureRequest,
    current_user: dict = Depends(get_approved_user),
):
    _ = current_user
    if runtime.capture_sessions.run_enabled:
        raise HTTPException(status_code=409, detail="任务运行中，停止后再切换 profile 或修改任务配置。")

    try:
        runtime.agent.configure_task(
            profile_id=request.profile_id,
            title=request.title,
            goal=request.goal,
            target_package=request.target_package,
            notes=request.notes,
        )
    except ValueError as exc:
        raise HTTPException(status_code=400, detail=str(exc)) from exc

    runtime.latest_agent_signal.update(
        {
            "timestamp": time.strftime("%H:%M:%S"),
            "timestamp_ms": int(time.time() * 1000),
            "action": "idle",
            "action_layer": "L0",
            "action_capability": "noop",
            "action_source": "task_configuration",
            "details": "Task configuration updated.",
            "sleep_ms": 600,
            "planner_mode": "task_configuration",
            "planner_rule": "task_reconfigured",
            "screen_type": None,
            "decision_reason": "The operator updated the active profile or task goal from the command center.",
            "decision_context": f"Active profile={runtime.agent.get_runtime_status()['active_profile_id']}.",
            "verification_hint": "none",
            "verification_state": "steady",
            "verification_summary": "Task configuration updated and ready for the next run.",
            "requires_visual_analysis": False,
            "target_locked": False,
            "allowed_actions": runtime.agent.get_runtime_status().get("allowed_actions", []),
            "allowed_click_rules": runtime.agent.get_runtime_status().get("allowed_click_rules", []),
        }
    )
    return {
        "message": "任务配置已更新。",
        "active_profile_id": runtime.agent.get_runtime_status()["active_profile_id"],
        "profiles": runtime.agent.list_profiles(),
        "task": runtime.agent.get_task_snapshot(),
    }


@router.get("/status")
async def get_agent_status(current_user: dict = Depends(get_approved_user)):
    """Returns the current internal state of the agent."""
    _ = current_user
    now = time.time()
    runtime_status = runtime.agent.get_runtime_status()
    device_connected = (now - runtime.last_device_heartbeat) <= DEVICE_HEARTBEAT_TIMEOUT_SEC
    last_device_seen = (
        time.strftime("%H:%M:%S", time.localtime(runtime.last_device_heartbeat))
        if runtime.last_device_heartbeat > 0
        else None
    )
    capture_status = runtime.capture_sessions.status()
    latest_package_name = runtime.latest_agent_signal.get("package_name") or runtime_status["last_package_name"]
    latest_activity_name = runtime.latest_agent_signal.get("activity_name")
    latest_screen_type = runtime_status["last_screen_type"] or runtime.latest_agent_signal.get("screen_type")

    return {
        "agent_mode": "profile_routed",
        "state": runtime.agent.state,
        "agent_architecture": runtime_status["agent_architecture"],
        "planner_mode": runtime_status["planner_mode"],
        "planner_summary": runtime_status["planner_summary"],
        "planner_rule": runtime_status["planner_rule"],
        "planner_reason": runtime_status["planner_reason"],
        "decision_context": runtime_status["decision_context"],
        "executor_phase": runtime_status["executor_phase"],
        "current_target_locked": runtime_status["current_target_locked"],
        "last_screen_type": latest_screen_type,
        "last_package_name": latest_package_name,
        "last_activity_name": latest_activity_name,
        "last_planned_action": runtime_status["last_planned_action"],
        "verification_state": runtime_status["verification_state"],
        "verification_summary": runtime_status["verification_summary"],
        "last_visible_user_count": runtime_status["last_visible_user_count"],
        "planner_updated_at": runtime_status["planner_updated_at"],
        "planner_history": runtime_status["planner_history"],
        "active_profile_id": runtime_status["active_profile_id"],
        "available_profiles": runtime_status["available_profiles"],
        "task_profile_id": runtime_status["task_profile_id"],
        "task_title": runtime_status["task_title"],
        "task_goal": runtime_status["task_goal"],
        "task_target_package": runtime_status["task_target_package"],
        "task_notes": runtime_status["task_notes"],
        "allowed_actions": runtime_status["allowed_actions"],
        "allowed_click_rules": runtime_status["allowed_click_rules"],
        "processed_count": runtime.agent.user_count,
        "queue_length": len(runtime.agent.user_queue),
        "current_keyword": "N/A",
        "last_active": time.strftime("%H:%M:%S"),
        "device_connected": device_connected,
        "last_device_seen": last_device_seen,
        "ai_service": runtime.agent.get_ai_service_status(),
        "live_feed_ws_clients": runtime.frame_hub.client_count,
        "live_feed_last_frame_at_ms": runtime.frame_hub.last_frame_at_ms,
        "latest_agent_signal": runtime.latest_agent_signal,
        "latest_execution_report": runtime.latest_execution_report,
        "run_enabled": capture_status["run_enabled"],
        "awaiting_start": capture_status["awaiting_start"],
        "session_id": capture_status["session_id"],
        "session_started_at": capture_status["session_started_at"],
    }


@router.get("/screenshot")
async def get_latest_screenshot(current_user: dict = Depends(get_approved_user)):
    """Returns the latest processed screenshot."""
    _ = current_user
    path = runtime.capture_sessions.latest_image_path
    if os.path.exists(path):
        return FileResponse(path)
    return JSONResponse(status_code=404, content={"error": "No screenshot available yet."})


@router.get("/")
async def root():
    return {
        "status": "Agent Brain is Online",
        "endpoints": [
            "/device/heartbeat",
            "/device/control/start",
            "/device/control/stop",
            "/device/execution-report",
            "/analyze",
            "/auth/register",
            "/auth/login",
            "/auth/me",
            "/admin/users",
            "/control/start",
            "/control/stop",
            "/profiles",
            "/task/configure",
            "/status",
            "/leads",
            "/leads/bulk-meta",
            "/leads/{lead_id}/meta",
            "/leads/{lead_id}/timeline",
            "/leads/{lead_id}/advice",
            "/analytics/funnel",
            "/crm/config",
            "/crm/sync",
            "/screenshot",
            "/ws/live-feed",
        ],
    }
