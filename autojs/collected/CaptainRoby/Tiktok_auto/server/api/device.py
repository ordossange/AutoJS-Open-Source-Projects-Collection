from __future__ import annotations

import logging
import time

from fastapi import APIRouter, Header

from ..core import runtime
from ..core.config import DEVICE_HEARTBEAT_TIMEOUT_SEC
from ..schemas import DeviceExecutionReportRequest, DeviceHeartbeatRequest

router = APIRouter()
logger = logging.getLogger("server.api.device")


@router.post("/device/heartbeat")
async def device_heartbeat(
    request: DeviceHeartbeatRequest,
    x_device_token: str | None = Header(default=None, alias="X-Device-Token"),
):
    runtime.validate_device_token(x_device_token or request.device_token)

    now = time.time()
    now_ms = int(now * 1000)
    was_connected = (now - runtime.last_device_heartbeat) <= DEVICE_HEARTBEAT_TIMEOUT_SEC
    if not was_connected:
        runtime.capture_sessions.begin_new_session(now_ms=now_ms)
    else:
        runtime.capture_sessions.ensure_session(now_ms=now_ms)
    runtime.update_last_device_heartbeat(now)

    capture_status = runtime.capture_sessions.status()
    if runtime.is_command_center_package(request.package_name):
        runtime.record_operator_takeover_signal(
            package_name=request.package_name,
            activity_name=request.activity_name,
            now_ms=now_ms,
            details="Command center foreground; keeping task frame frozen.",
        )
    return {
        "message": "heartbeat_ok",
        "run_enabled": capture_status["run_enabled"],
        "awaiting_start": capture_status["awaiting_start"],
        "session_id": capture_status["session_id"],
    }


@router.post("/device/control/start")
async def device_control_start(
    request: DeviceHeartbeatRequest,
    x_device_token: str | None = Header(default=None, alias="X-Device-Token"),
):
    runtime.validate_device_token(x_device_token or request.device_token)

    now_ms = int(time.time() * 1000)
    runtime.capture_sessions.ensure_session(now_ms=now_ms)
    runtime.capture_sessions.set_run_enabled(True)
    runtime.agent.begin_task()
    capture_status = runtime.capture_sessions.status()
    logger.info(
        "[DEVICE CONTROL] action=start package=%s session=%s",
        request.package_name or "-",
        capture_status["session_id"] or "-",
    )
    return {
        "message": "Task started by device HUD.",
        "run_enabled": capture_status["run_enabled"],
        "awaiting_start": capture_status["awaiting_start"],
        "session_id": capture_status["session_id"],
    }


@router.post("/device/control/stop")
async def device_control_stop(
    request: DeviceHeartbeatRequest,
    x_device_token: str | None = Header(default=None, alias="X-Device-Token"),
):
    runtime.validate_device_token(x_device_token or request.device_token)

    runtime.capture_sessions.set_run_enabled(False)
    runtime.agent.stop_task()
    capture_status = runtime.capture_sessions.status()
    logger.info(
        "[DEVICE CONTROL] action=stop package=%s session=%s",
        request.package_name or "-",
        capture_status["session_id"] or "-",
    )
    return {
        "message": "Task stopped by device HUD.",
        "run_enabled": capture_status["run_enabled"],
        "awaiting_start": capture_status["awaiting_start"],
        "session_id": capture_status["session_id"],
    }


@router.post("/device/execution-report")
async def device_execution_report(
    request: DeviceExecutionReportRequest,
    x_device_token: str | None = Header(default=None, alias="X-Device-Token"),
):
    runtime.validate_device_token(x_device_token or request.device_token)

    now_ms = int(time.time() * 1000)
    runtime.latest_execution_report.update(
        {
            "timestamp": time.strftime("%H:%M:%S"),
            "timestamp_ms": now_ms,
            "package_name": request.package_name,
            "activity_name": request.activity_name,
            "action": request.action,
            "outcome": request.outcome,
            "reason": request.reason,
            "planner_rule": request.planner_rule,
            "x": request.x,
            "y": request.y,
            "startX": request.startX,
            "startY": request.startY,
            "endX": request.endX,
            "endY": request.endY,
        }
    )
    logger.info(
        "[EXECUTION] app=%s activity=%s action=%s outcome=%s rule=%s x=%s y=%s start=(%s,%s) end=(%s,%s) reason=%s",
        request.package_name or "-",
        request.activity_name or "-",
        request.action or "-",
        request.outcome or "-",
        request.planner_rule or "-",
        request.x if request.x is not None else "-",
        request.y if request.y is not None else "-",
        request.startX if request.startX is not None else "-",
        request.startY if request.startY is not None else "-",
        request.endX if request.endX is not None else "-",
        request.endY if request.endY is not None else "-",
        runtime.clip_text(request.reason),
    )
    return {"message": "execution_report_ok"}
