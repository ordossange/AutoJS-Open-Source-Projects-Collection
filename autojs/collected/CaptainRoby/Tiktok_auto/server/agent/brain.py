from __future__ import annotations

import logging

from ..data import DataManager
from ..schemas import ActionRequest, ActionResponse
from ..vision import VisionService
from .profiles import (
    AgentTaskConfig,
    BaseAutomationProfile,
    DouyinListProfile,
    DouyinObserveProfile,
    GenericAppObserveProfile,
)

logger = logging.getLogger(__name__)

DEFAULT_PROFILE_ID = "douyin_list"


class AgentBrain:
    """Thin orchestration layer for task selection and profile routing."""

    def __init__(self):
        self.vision = VisionService()
        self.storage = DataManager()
        self._task = self._build_default_task(DEFAULT_PROFILE_ID, DouyinListProfile)
        self._profiles: dict[str, BaseAutomationProfile] = {
            DEFAULT_PROFILE_ID: DouyinListProfile(
                vision=self.vision,
                storage=self.storage,
                task=self._task,
            ),
            "douyin_observe": DouyinObserveProfile(
                vision=self.vision,
                storage=self.storage,
                task=self._build_default_task("douyin_observe", DouyinObserveProfile),
            ),
            "generic_app_observe": GenericAppObserveProfile(
                vision=self.vision,
                storage=self.storage,
                task=self._build_default_task("generic_app_observe", GenericAppObserveProfile),
            ),
        }
        self._active_profile_id = self._task.profile_id

    def _build_default_task(self, profile_id: str, profile_cls: type[BaseAutomationProfile]) -> AgentTaskConfig:
        return AgentTaskConfig(
            profile_id=profile_id,
            title=profile_cls.default_title,
            goal=profile_cls.default_goal,
            target_package=profile_cls.default_target_package,
            notes=profile_cls.default_notes,
        )

    @property
    def active_profile(self) -> BaseAutomationProfile:
        return self._profiles[self._active_profile_id]

    @property
    def state(self) -> str:
        return self.active_profile.state

    @state.setter
    def state(self, value: str):
        self.active_profile.state = value

    @property
    def user_queue(self) -> list[dict]:
        return self.active_profile.user_queue

    @user_queue.setter
    def user_queue(self, value: list[dict]):
        self.active_profile.user_queue = value

    @property
    def user_count(self) -> int:
        return self.active_profile.user_count

    @user_count.setter
    def user_count(self, value: int):
        self.active_profile.user_count = value

    @property
    def current_target(self) -> dict | None:
        return self.active_profile.current_target

    @current_target.setter
    def current_target(self, value: dict | None):
        self.active_profile.current_target = value

    def get_ai_service_status(self) -> dict:
        return self.vision.get_health_status()

    def list_profiles(self) -> list[dict]:
        return [profile.profile_metadata() for _, profile in sorted(self._profiles.items())]

    def get_task_snapshot(self) -> dict:
        return {
            "profile_id": self._task.profile_id,
            "title": self._task.title,
            "goal": self._task.goal,
            "target_package": self._task.target_package,
            "notes": self._task.notes,
        }

    def configure_task(
        self,
        *,
        profile_id: str,
        title: str | None = None,
        goal: str | None = None,
        target_package: str | None = None,
        notes: str | None = None,
    ):
        if profile_id not in self._profiles:
            raise ValueError(f"Unknown profile_id: {profile_id}")

        profile = self._profiles[profile_id]
        current = profile.task if profile_id != self._active_profile_id else self._task
        self._task = AgentTaskConfig(
            profile_id=profile_id,
            title=title or current.title,
            goal=goal or current.goal,
            target_package=target_package if target_package is not None else current.target_package,
            notes=notes if notes is not None else current.notes,
        )
        self._active_profile_id = profile_id
        profile.set_task(self._task)
        logger.info(
            "Agent task configured: profile=%s title=%s target_package=%s",
            self._task.profile_id,
            self._task.title,
            self._task.target_package,
        )

    def begin_task(self):
        self.active_profile.reset_runtime("task_started")

    def stop_task(self):
        self.active_profile.reset_runtime("task_stopped")

    def get_runtime_status(self) -> dict:
        runtime = self.active_profile.get_runtime_status()
        runtime.update(
            {
                "active_profile_id": self._active_profile_id,
                "available_profiles": sorted(self._profiles.keys()),
            }
        )
        return runtime

    def process_request(self, request: ActionRequest) -> ActionResponse:
        return self.active_profile.process_request(request)
