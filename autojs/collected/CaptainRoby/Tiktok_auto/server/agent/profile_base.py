from __future__ import annotations

from abc import ABC, abstractmethod
from collections import deque
from dataclasses import dataclass
import logging
import time

from ..data import DataManager
from ..schemas import ActionRequest, ActionResponse
from ..vision import VisionService
from .action_capabilities import build_action_metadata

logger = logging.getLogger(__name__)


@dataclass
class AgentTaskConfig:
    profile_id: str
    title: str
    goal: str
    target_package: str
    notes: str | None = None


class BaseAutomationProfile(ABC):
    planner_mode = "rule_driven_queue_planner"
    initial_state = "IDLE"
    profile_title = "Unnamed Profile"
    profile_description = "No description."
    capabilities: tuple[str, ...] = ()
    allowed_actions: tuple[str, ...] = ("idle",)
    allowed_click_rules: tuple[str, ...] = ()
    default_title = "通用获客观察任务"
    default_goal = "观察当前页面并等待下一步获客条件。"
    default_target_package = ""
    default_notes: str | None = "默认不执行任何主动导航动作。"

    def __init__(
        self,
        *,
        vision: VisionService,
        storage: DataManager,
        task: AgentTaskConfig,
    ):
        self.vision = vision
        self.storage = storage
        self.task = task

        self.state = self.initial_state
        self.user_count = 0
        self.user_queue: list[dict] = []
        self.current_target: dict | None = None
        self.last_plan_trace = {
            "planner_rule": "boot",
            "planner_reason": "Waiting for first frame.",
            "decision_context": "No analyze request received yet.",
            "screen_type": None,
            "last_action": "idle",
            "verification_state": "steady",
            "verification_summary": "Waiting for first frame.",
            "last_package_name": None,
            "visible_user_count": 0,
            "updated_at": None,
        }
        self.planner_history = deque(maxlen=16)

    @property
    @abstractmethod
    def profile_summary(self) -> str:
        raise NotImplementedError

    def profile_metadata(self) -> dict:
        return {
            "id": self.task.profile_id,
            "title": self.profile_title,
            "description": self.profile_description,
            "target_package": self.default_target_package,
            "capabilities": list(self.capabilities),
            "allowed_actions": list(self.allowed_actions),
            "allowed_click_rules": list(self.allowed_click_rules),
            "default_title": self.default_title,
            "default_goal": self.default_goal,
            "default_target_package": self.default_target_package,
            "default_notes": self.default_notes,
        }

    def set_task(self, task: AgentTaskConfig):
        self.task = task
        self.reset_runtime("task_reconfigured")

    def get_runtime_status(self) -> dict:
        current_target_locked = self.current_target is not None
        return {
            "agent_architecture": "hybrid_agent",
            "planner_mode": self.planner_mode,
            "planner_summary": self.profile_summary,
            "executor_phase": self.state,
            "current_target_locked": current_target_locked,
            "planner_rule": self.last_plan_trace["planner_rule"],
            "planner_reason": self.last_plan_trace["planner_reason"],
            "decision_context": self.last_plan_trace["decision_context"],
            "last_screen_type": self.last_plan_trace["screen_type"],
            "last_package_name": self.last_plan_trace["last_package_name"],
            "last_planned_action": self.last_plan_trace["last_action"],
            "verification_state": self.last_plan_trace["verification_state"],
            "verification_summary": self.last_plan_trace["verification_summary"],
            "last_visible_user_count": self.last_plan_trace["visible_user_count"],
            "planner_updated_at": self.last_plan_trace["updated_at"],
            "planner_history": list(self.planner_history),
            "allowed_actions": list(self.allowed_actions),
            "allowed_click_rules": list(self.allowed_click_rules),
            "task_profile_id": self.task.profile_id,
            "task_title": self.task.title,
            "task_goal": self.task.goal,
            "task_target_package": self.task.target_package,
            "task_notes": self.task.notes,
        }

    def reset_runtime(self, reason: str):
        logger.info("Runtime reset: %s", reason)
        self.state = self.initial_state
        self.user_queue = []
        self.current_target = None

    def _record_plan(
        self,
        *,
        action: str,
        planner_rule: str,
        planner_reason: str,
        decision_context: str,
        request: ActionRequest,
        screen_type: str | None = None,
        visible_user_count: int | None = None,
        verification_state: str,
        verification_summary: str,
    ):
        self.last_plan_trace = {
            "planner_rule": planner_rule,
            "planner_reason": planner_reason,
            "decision_context": decision_context,
            "screen_type": screen_type,
            "last_action": action,
            "verification_state": verification_state,
            "verification_summary": verification_summary,
            "last_package_name": request.package_name,
            "visible_user_count": (
                visible_user_count
                if visible_user_count is not None
                else self.last_plan_trace["visible_user_count"]
            ),
            "updated_at": time.strftime("%H:%M:%S"),
        }
        self.planner_history.appendleft(
            {
                "timestamp": self.last_plan_trace["updated_at"],
                "action": action,
                "planner_rule": planner_rule,
                "planner_reason": planner_reason,
                "decision_context": decision_context,
                "screen_type": screen_type,
                "verification_state": verification_state,
                "verification_summary": verification_summary,
                "package_name": request.package_name,
                "target_locked": self.current_target is not None,
            }
        )

    def _resolve_verification_status(
        self,
        *,
        action: str,
        planner_rule: str,
        planner_reason: str,
        verification_state: str | None,
        verification_summary: str | None,
    ) -> tuple[str, str]:
        if verification_state and verification_summary:
            return verification_state, verification_summary

        if planner_rule.startswith("await_"):
            return (
                verification_state or "awaiting_transition",
                verification_summary or "Action dispatched. Waiting for the UI transition to settle.",
            )
        if "retry" in planner_rule:
            return (
                verification_state or "retrying",
                verification_summary or "Previous verification did not pass. Retrying the current step.",
            )
        if planner_rule in {"return_verified", "package_recovery_complete"}:
            return (
                verification_state or "settled",
                verification_summary or "The expected screen transition has been verified.",
            )
        if any(token in planner_rule for token in ("recover", "recovery", "fallback", "exhausted", "skip_target")):
            return (
                verification_state or "fallback",
                verification_summary or "Primary path did not verify cleanly. Fallback recovery is active.",
            )
        return (
            verification_state or "steady",
            verification_summary or planner_reason,
        )

    def _respond(
        self,
        request: ActionRequest,
        *,
        action: str,
        details: str,
        sleep_ms: int,
        planner_rule: str,
        planner_reason: str,
        decision_context: str,
        screen_type: str | None = None,
        visible_user_count: int | None = None,
        verification_state: str | None = None,
        verification_summary: str | None = None,
        **kwargs,
    ) -> ActionResponse:
        metadata = build_action_metadata(
            action,
            action_layer=kwargs.pop("action_layer", None),
            action_capability=kwargs.pop("action_capability", None),
            action_source=kwargs.pop("action_source", None),
            verification_hint=kwargs.pop("verification_hint", None),
            requires_visual_analysis=kwargs.pop("requires_visual_analysis", None),
        )
        resolved_verification_state, resolved_verification_summary = self._resolve_verification_status(
            action=action,
            planner_rule=planner_rule,
            planner_reason=planner_reason,
            verification_state=verification_state,
            verification_summary=verification_summary,
        )
        self._record_plan(
            action=action,
            planner_rule=planner_rule,
            planner_reason=planner_reason,
            decision_context=decision_context,
            request=request,
            screen_type=screen_type,
            visible_user_count=visible_user_count,
            verification_state=resolved_verification_state,
            verification_summary=resolved_verification_summary,
        )
        return ActionResponse(
            action=action,
            details=details,
            sleep_ms=sleep_ms,
            planner_mode=self.planner_mode,
            planner_rule=planner_rule,
            screen_type=screen_type,
            decision_reason=planner_reason,
            decision_context=decision_context,
            target_locked=self.current_target is not None,
            allowed_actions=list(self.allowed_actions),
            allowed_click_rules=list(self.allowed_click_rules),
            verification_state=resolved_verification_state,
            verification_summary=resolved_verification_summary,
            **metadata,
            **kwargs,
        )

    @abstractmethod
    def process_request(self, request: ActionRequest) -> ActionResponse:
        raise NotImplementedError

