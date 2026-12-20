from __future__ import annotations

import base64
import time
import traceback

from fastapi import APIRouter, Header, HTTPException
from starlette.concurrency import run_in_threadpool

from ..core import runtime
from ..core.config import DEVICE_HEARTBEAT_TIMEOUT_SEC
from ..schemas import ActionRequest, ActionResponse

router = APIRouter()


@router.post("/analyze", response_model=ActionResponse)
async def analyze_screenshot(
    request: ActionRequest,
    x_device_token: str | None = Header(default=None, alias="X-Device-Token"),
):
    try:
        runtime.validate_device_token(x_device_token or request.device_token)

        now = time.time()
        now_ms = int(now * 1000)
        was_connected = (now - runtime.last_device_heartbeat) <= DEVICE_HEARTBEAT_TIMEOUT_SEC
        if not was_connected:
            runtime.capture_sessions.begin_new_session(now_ms=now_ms)
        runtime.update_last_device_heartbeat(now)

        if runtime.is_command_center_package(request.package_name):
            runtime.capture_sessions.ensure_session(now_ms=now_ms)
            idle_response = ActionResponse(
                action="idle",
                details="Command center foreground; keeping task frame frozen.",
                sleep_ms=1200,
                planner_mode="operator_takeover",
                planner_rule="command_center_foreground",
                decision_reason="The command center app is foreground, so this frame should not be analyzed as task content.",
                decision_context="Operator is reviewing the dashboard. Return to the target app to resume visual verification.",
                target_locked=runtime.agent.current_target is not None,
                allowed_actions=runtime.agent.get_runtime_status().get("allowed_actions", []),
                allowed_click_rules=runtime.agent.get_runtime_status().get("allowed_click_rules", []),
                action_layer="L0",
                action_capability="noop",
                action_source="operator_takeover",
                verification_hint="none",
                verification_state="operator_takeover",
                verification_summary="工作台在前台，任务画面已冻结；返回目标应用后继续校验。",
                requires_visual_analysis=False,
            )
            runtime.record_operator_takeover_signal(
                package_name=request.package_name,
                activity_name=request.activity_name,
                now_ms=now_ms,
                details=idle_response.details or "Command center foreground.",
            )
            runtime.log_dispatched_command(request, idle_response, source="operator_takeover")
            return idle_response

        # Push frame first so dashboard sees the same screen the model is about to analyze.
        await runtime.frame_hub.broadcast_frame(
            request.screenshot_base64,
            package_name=request.package_name,
            activity_name=request.activity_name,
        )

        img_bytes = base64.b64decode(request.screenshot_base64)
        runtime.capture_sessions.save_frame_bytes(img_bytes, now_ms=now_ms)

        if not runtime.capture_sessions.run_enabled:
            idle_response = ActionResponse(
                action="idle",
                details="Waiting for command center start.",
                sleep_ms=1200,
                planner_mode="gated_executor",
                planner_rule="awaiting_command_center_start",
                decision_reason="The command center has not enabled the run switch yet.",
                decision_context="Device is connected and pushing frames, but /control/start has not been triggered.",
                target_locked=runtime.agent.current_target is not None,
                allowed_actions=runtime.agent.get_runtime_status().get("allowed_actions", []),
                allowed_click_rules=runtime.agent.get_runtime_status().get("allowed_click_rules", []),
                action_layer="L0",
                action_capability="noop",
                action_source="gatekeeper",
                verification_hint="none",
                verification_state="steady",
                verification_summary="Device is connected and waiting for the operator to start the run.",
                requires_visual_analysis=False,
            )
            runtime.latest_agent_signal.update(
                {
                    "timestamp": time.strftime("%H:%M:%S"),
                    "timestamp_ms": now_ms,
                    "package_name": request.package_name,
                    "activity_name": request.activity_name,
                    "action": idle_response.action,
                    "action_layer": idle_response.action_layer,
                    "action_capability": idle_response.action_capability,
                    "action_source": idle_response.action_source,
                    "details": "Device ready, waiting for command center start.",
                    "sleep_ms": idle_response.sleep_ms,
                    "planner_mode": idle_response.planner_mode,
                    "planner_rule": idle_response.planner_rule,
                    "screen_type": idle_response.screen_type,
                    "decision_reason": idle_response.decision_reason,
                    "decision_context": idle_response.decision_context,
                    "verification_hint": idle_response.verification_hint,
                    "verification_state": idle_response.verification_state,
                    "verification_summary": idle_response.verification_summary,
                    "requires_visual_analysis": idle_response.requires_visual_analysis,
                    "target_locked": idle_response.target_locked,
                    "allowed_actions": idle_response.allowed_actions or [],
                    "allowed_click_rules": idle_response.allowed_click_rules or [],
                }
            )
            runtime.log_dispatched_command(request, idle_response, source="awaiting_start")
            return idle_response

        # Offload synchronous model/control logic to threadpool to keep event loop responsive.
        response = await run_in_threadpool(runtime.agent.process_request, request)
        runtime.update_agent_signal_from_response(request, response)
        runtime.log_dispatched_command(request, response, source="agent")
        return response
    except HTTPException:
        raise
    except Exception as exc:
        traceback.print_exc()
        raise HTTPException(status_code=500, detail=str(exc)) from exc
