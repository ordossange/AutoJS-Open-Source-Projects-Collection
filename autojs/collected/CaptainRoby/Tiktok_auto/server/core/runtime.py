from __future__ import annotations

import logging
import time

from fastapi import HTTPException

from ..agent import AgentBrain
from ..schemas import ActionRequest, ActionResponse
from .capture_session import CaptureSessionManager
from .config import COMMAND_CENTER_PACKAGE_PREFIXES, DEVICE_API_TOKEN
from .frame_stream import FrameBroadcastHub

logger = logging.getLogger("server.runtime")

agent = AgentBrain()
capture_sessions = CaptureSessionManager()
frame_hub = FrameBroadcastHub(name="main")
last_device_heartbeat = 0.0

latest_agent_signal = {
    "timestamp": None,
    "timestamp_ms": None,
    "package_name": None,
    "activity_name": None,
    "action": None,
    "action_layer": None,
    "action_capability": None,
    "action_source": None,
    "details": None,
    "sleep_ms": None,
    "planner_mode": None,
    "planner_rule": None,
    "screen_type": None,
    "decision_reason": None,
    "decision_context": None,
    "verification_hint": None,
    "verification_state": None,
    "verification_summary": None,
    "requires_visual_analysis": None,
    "target_locked": None,
    "allowed_actions": [],
    "allowed_click_rules": [],
}

latest_execution_report = {
    "timestamp": None,
    "timestamp_ms": None,
    "package_name": None,
    "activity_name": None,
    "action": None,
    "outcome": None,
    "reason": None,
    "planner_rule": None,
    "x": None,
    "y": None,
    "startX": None,
    "startY": None,
    "endX": None,
    "endY": None,
}


def validate_device_token(provided_token: str | None):
    if DEVICE_API_TOKEN and (provided_token or "").strip() != DEVICE_API_TOKEN:
        raise HTTPException(status_code=401, detail="Unauthorized device token")


def is_command_center_package(package_name: str | None) -> bool:
    if not package_name:
        return False
    return any(package_name == prefix or package_name.startswith(f"{prefix}.") for prefix in COMMAND_CENTER_PACKAGE_PREFIXES)


def clip_text(text: str | None, max_chars: int = 180) -> str:
    if not text:
        return ""
    if len(text) <= max_chars:
        return text
    return f"{text[:max_chars]}..."


def update_last_device_heartbeat(now: float) -> None:
    global last_device_heartbeat
    last_device_heartbeat = now


def log_dispatched_command(request: ActionRequest, response: ActionResponse, source: str):
    extras: list[str] = []
    if response.x is not None:
        extras.append(f"x={response.x}")
    if response.y is not None:
        extras.append(f"y={response.y}")
    if response.startX is not None:
        extras.append(f"startX={response.startX}")
    if response.startY is not None:
        extras.append(f"startY={response.startY}")
    if response.endX is not None:
        extras.append(f"endX={response.endX}")
    if response.endY is not None:
        extras.append(f"endY={response.endY}")
    if response.duration is not None:
        extras.append(f"duration={response.duration}")
    if response.text:
        extras.append(f"text_len={len(response.text)}")

    extras_text = " ".join(extras)
    if extras_text:
        extras_text = f" {extras_text}"

    logger.info(
        "[DISPATCH] source=%s state=%s app=%s activity=%s action=%s layer=%s capability=%s rule=%s screen=%s sleep_ms=%s%s details=%s",
        source,
        agent.state,
        request.package_name or "-",
        request.activity_name or "-",
        response.action,
        response.action_layer or "-",
        response.action_capability or "-",
        response.planner_rule or "-",
        response.screen_type or "-",
        response.sleep_ms,
        extras_text,
        clip_text(response.details),
    )


def record_operator_takeover_signal(
    *,
    package_name: str | None,
    activity_name: str | None,
    now_ms: int,
    details: str,
):
    runtime_status = agent.get_runtime_status()
    latest_agent_signal.update(
        {
            "timestamp": time.strftime("%H:%M:%S"),
            "timestamp_ms": now_ms,
            "package_name": package_name,
            "activity_name": activity_name,
            "action": "idle",
            "action_layer": "L0",
            "action_capability": "noop",
            "action_source": "operator_takeover",
            "details": details,
            "sleep_ms": 1200,
            "planner_mode": "operator_takeover",
            "planner_rule": "command_center_foreground",
            "screen_type": latest_agent_signal.get("screen_type"),
            "decision_reason": "The command center app is foreground, so backend execution is paused without analyzing this frame.",
            "decision_context": "Keeping the last task screenshot and planner state intact while the operator reviews the dashboard.",
            "verification_hint": "none",
            "verification_state": "operator_takeover",
            "verification_summary": "工作台在前台，任务画面已冻结；返回目标应用后继续校验。",
            "requires_visual_analysis": False,
            "target_locked": agent.current_target is not None,
            "allowed_actions": runtime_status.get("allowed_actions", []),
            "allowed_click_rules": runtime_status.get("allowed_click_rules", []),
        }
    )


def update_agent_signal_from_response(request: ActionRequest, response: ActionResponse):
    latest_agent_signal.update(
        {
            "timestamp": time.strftime("%H:%M:%S"),
            "timestamp_ms": int(time.time() * 1000),
            "package_name": request.package_name,
            "activity_name": request.activity_name,
            "action": response.action,
            "action_layer": response.action_layer,
            "action_capability": response.action_capability,
            "action_source": response.action_source,
            "details": response.details,
            "sleep_ms": response.sleep_ms,
            "planner_mode": response.planner_mode,
            "planner_rule": response.planner_rule,
            "screen_type": response.screen_type,
            "decision_reason": response.decision_reason,
            "decision_context": response.decision_context,
            "verification_hint": response.verification_hint,
            "verification_state": response.verification_state,
            "verification_summary": response.verification_summary,
            "requires_visual_analysis": response.requires_visual_analysis,
            "target_locked": response.target_locked,
            "allowed_actions": response.allowed_actions or [],
            "allowed_click_rules": response.allowed_click_rules or [],
        }
    )
