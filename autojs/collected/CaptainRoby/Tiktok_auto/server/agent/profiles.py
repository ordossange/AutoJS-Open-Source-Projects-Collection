from __future__ import annotations

import logging
import time

from ..data import DataManager
from ..schemas import ActionRequest, ActionResponse
from ..vision import VisionService
from .profile_base import AgentTaskConfig, BaseAutomationProfile

logger = logging.getLogger(__name__)


class DouyinListProfile(BaseAutomationProfile):
    initial_state = "BROWSING_LIST"
    profile_title = "抖音列表获客"
    profile_description = "逐个扫描抖音列表用户，进入主页识别并沉淀带联系方式的线索。"
    capabilities = ("scan_visible_targets", "open_profile", "extract_lead", "return_to_list", "recover_target_package")
    allowed_actions = ("idle", "scroll_up", "scroll_down", "back", "double_back", "recents", "click")
    allowed_click_rules = ("open_next_target",)
    default_title = "抖音列表获客"
    default_goal = "在抖音搜索或列表页中逐个打开候选用户主页，识别并沉淀带联系方式的潜在线索。"
    default_target_package = "com.ss.android.ugc.aweme"
    default_notes = "当前默认 profile 仍然是 Douyin list-first flow，但主 brain 已经支持切换到别的 profile。"
    max_open_attempts = 3
    max_return_attempts = 5
    max_package_recovery_attempts = 2
    max_open_settle_checks = 1
    max_return_settle_checks = 1
    max_package_recovery_settle_checks = 1

    def __init__(self, *, vision: VisionService, storage: DataManager, task: AgentTaskConfig):
        super().__init__(vision=vision, storage=storage, task=task)
        self.open_attempts = 0
        self.open_settle_checks = 0
        self.return_attempts = 0
        self.return_settle_checks = 0
        self.package_recovery_attempts = 0
        self.package_recovery_settle_checks = 0
        self.package_recovery_resume_state: str | None = None
        self.has_seen_target_package = False

    @property
    def profile_summary(self) -> str:
        return (
            "Current runtime uses a Douyin list-first profile with explicit queueing and recovery rules. "
            "The profile is pluggable now, but autonomous planning is not enabled yet."
        )

    def reset_runtime(self, reason: str):
        super().reset_runtime(reason)
        self.open_attempts = 0
        self.open_settle_checks = 0
        self.return_attempts = 0
        self.return_settle_checks = 0
        self.package_recovery_attempts = 0
        self.package_recovery_settle_checks = 0
        self.package_recovery_resume_state = None
        self.has_seen_target_package = False

    def _issue_transition_wait(
        self,
        request: ActionRequest,
        *,
        details: str,
        planner_rule: str,
        planner_reason: str,
        decision_context: str,
        screen_type: str | None = None,
        sleep_ms: int = 850,
    ) -> ActionResponse:
        return self._respond(
            request,
            action="idle",
            details=details,
            sleep_ms=sleep_ms,
            planner_rule=planner_rule,
            planner_reason=planner_reason,
            decision_context=decision_context,
            screen_type=screen_type,
        )

    def _is_shell_surface(self, package_name: str | None) -> bool:
        if not package_name:
            return False
        normalized = package_name.strip().lower()
        if not normalized:
            return False
        if normalized in {
            "com.android.systemui",
            "com.huawei.android.launcher",
            "com.hihonor.android.launcher",
        }:
            return True
        return any(token in normalized for token in ("launcher", "systemui", "desktop", "home"))

    def _is_transient_overlay_surface(self, package_name: str | None) -> bool:
        if not package_name:
            return False
        normalized = package_name.strip().lower()
        if not normalized:
            return False
        if normalized in {
            "com.android.systemui",
            "com.huawei.screenrecorder",
            "com.huawei.hwmultiscreenshot",
            "com.hihonor.screenrecorder",
            "com.hihonor.hwmultiscreenshot",
        }:
            return True
        return any(
            token in normalized
            for token in (
                "screenrecorder",
                "screenrecord",
                "screen_record",
                "recordscreen",
                "hwmultiscreenshot",
                "multiscreenshot",
            )
        )

    def _normalize_transient_overlay_request(self, request: ActionRequest) -> ActionRequest:
        if (
            request.package_name
            and self._is_transient_overlay_surface(request.package_name)
            and self.has_seen_target_package
            and self.task.target_package
        ):
            logger.info(
                "Ignoring transient overlay package %s; treating frame as target package %s.",
                request.package_name,
                self.task.target_package,
            )
            return request.copy(update={"package_name": self.task.target_package})
        return request

    def _remember_package_recovery_resume_state(self):
        if self.state != "RECOVERING_TARGET_APP":
            self.package_recovery_resume_state = self.state

    def _state_after_package_recovery(self) -> str:
        resume_state = self.package_recovery_resume_state
        self.package_recovery_resume_state = None
        if resume_state in {"ANALYZING_PROFILE", "RETURNING_TO_LIST"} or self.current_target is not None:
            return "RETURNING_TO_LIST"
        if self.user_queue:
            return "PROCESSING_QUEUE"
        return "BROWSING_LIST"

    def _issue_package_recovery_action(
        self,
        request: ActionRequest,
        *,
        action: str,
        details: str,
        planner_rule: str,
        planner_reason: str,
        decision_context: str,
    ) -> ActionResponse:
        self._remember_package_recovery_resume_state()
        self.state = "RECOVERING_TARGET_APP"
        self.package_recovery_attempts += 1
        self.package_recovery_settle_checks = 0
        sleep_ms = 2600 if action == "recents" else 2200
        return self._respond(
            request,
            action=action,
            details=details,
            sleep_ms=sleep_ms,
            planner_rule=planner_rule,
            planner_reason=planner_reason,
            decision_context=decision_context,
        )

    def _handle_package_recovery(self, request: ActionRequest) -> ActionResponse:
        observed_package = request.package_name or ""
        expected_package = self.task.target_package

        if observed_package == expected_package:
            self.package_recovery_attempts = 0
            self.package_recovery_settle_checks = 0
            next_state = self._state_after_package_recovery()
            self.state = next_state
            return self._respond(
                request,
                action="idle",
                details="Target app restored after package recovery.",
                sleep_ms=500,
                planner_rule="package_recovery_complete",
                planner_reason="The target package is foreground again, so the planner exits recovery mode and resumes the task.",
                decision_context=f"Observed package returned to {expected_package}; next_state={next_state}.",
            )

        if (
            self.package_recovery_attempts > 0
            and self.package_recovery_settle_checks < self.max_package_recovery_settle_checks
        ):
            self.package_recovery_settle_checks += 1
            return self._issue_transition_wait(
                request,
                details="Package recovery action dispatched, waiting for foreground app transition to settle.",
                planner_rule="await_package_recovery_transition",
                planner_reason="A safe package recovery action was just issued, so the planner observes one more frame before escalating to another recovery step.",
                decision_context=(
                    f"Observed package={observed_package}, expected={expected_package}, "
                    f"settle_check={self.package_recovery_settle_checks}/{self.max_package_recovery_settle_checks}, "
                    f"attempt={self.package_recovery_attempts}/{self.max_package_recovery_attempts}."
                ),
            )

        if self.package_recovery_attempts >= self.max_package_recovery_attempts:
            stalled_state = self.package_recovery_resume_state or self.state
            self.reset_runtime("package_recovery_exhausted")
            return self._respond(
                request,
                action="idle",
                details=(
                    "Package recovery exhausted. Waiting for the target app to be brought "
                    "foreground again before resuming."
                ),
                sleep_ms=1500,
                planner_rule="package_recovery_exhausted",
                planner_reason="The planner already tried its safe package recovery actions and is now pausing to avoid uncontrolled navigation.",
                decision_context=(
                    f"Observed package={observed_package}, expected={expected_package}, "
                    f"resume_state={stalled_state}."
                ),
            )

        if self._is_shell_surface(observed_package):
            return self._issue_package_recovery_action(
                request,
                action="recents",
                details="Target app left for launcher or system surface. Opening recents to recover the task.",
                planner_rule="recover_target_package_via_recents",
                planner_reason="The current package looks like launcher or system UI, so the safest recovery action is to open recents instead of tapping pixels.",
                decision_context=(
                    f"Observed shell-like package={observed_package}; "
                    f"attempt={self.package_recovery_attempts + 1}/{self.max_package_recovery_attempts}."
                ),
            )

        return self._issue_package_recovery_action(
            request,
            action="back",
            details="Target app left for another app. Using system back to recover the task.",
            planner_rule="recover_target_package_via_back",
            planner_reason="The foreground package is not the target app and does not look like launcher UI, so the planner first tries a safe system back.",
            decision_context=(
                f"Observed non-target package={observed_package}; "
                f"attempt={self.package_recovery_attempts + 1}/{self.max_package_recovery_attempts}."
            ),
        )

    def _scan_visible_users(self, request: ActionRequest) -> list[dict]:
        users = self.vision.get_multiple_element_coordinates(
            request.screenshot_base64,
            (
                "The username text (black bold) of every user card in the list. "
                "Ignore top tabs and follow buttons. Return each username text center coordinate, "
                "and include the exact visible username or nickname in a text field when readable."
            ),
        )
        if not isinstance(users, list):
            return []

        valid_users: list[dict] = []
        screen_h = 2400
        for item in users:
            if not isinstance(item, dict):
                continue
            if "error" in item:
                continue
            if "height" in item and isinstance(item["height"], (int, float)):
                screen_h = int(item["height"])

        min_y = screen_h * 0.15
        max_y = screen_h * 0.90
        for item in users:
            if not isinstance(item, dict):
                continue
            x = item.get("x")
            y = item.get("y")
            if not isinstance(x, (int, float)) or not isinstance(y, (int, float)):
                continue
            if min_y < float(y) < max_y:
                enriched = dict(item)
                enriched["tap_candidates"] = self._build_open_tap_candidates(enriched)
                valid_users.append(enriched)
        return valid_users

    def _clamp_point(self, x: int, y: int, width: int, height: int) -> tuple[int, int]:
        min_x = int(width * 0.06)
        max_x = int(width * 0.94)
        min_y = int(height * 0.08)
        max_y = int(height * 0.92)
        return (
            max(min_x, min(max_x, int(x))),
            max(min_y, min(max_y, int(y))),
        )

    def _build_open_tap_candidates(self, item: dict) -> list[dict]:
        width = int(item.get("width") or 1080)
        height = int(item.get("height") or 2400)
        center_x = int(item["x"])
        center_y = int(item["y"])
        x_min = int(item.get("x_min") or center_x)
        y_min = int(item.get("y_min") or center_y)
        x_max = int(item.get("x_max") or center_x)
        y_max = int(item.get("y_max") or center_y)
        box_width = max(0, x_max - x_min)
        box_height = max(0, y_max - y_min)

        name_y = center_y
        avatar_y = center_y + min(28, max(0, int(box_height * 0.45)))
        avatar_x = x_min - int(width * 0.11)
        name_left_x = x_min + min(78, max(28, int(box_width * 0.22)))

        raw_candidates = [
            ("avatar_area", avatar_x, avatar_y),
            ("username_left", name_left_x, name_y),
            ("username_center", center_x, center_y),
        ]

        candidates: list[dict] = []
        seen: set[tuple[int, int]] = set()
        for label, x, y in raw_candidates:
            clamped_x, clamped_y = self._clamp_point(x, y, width, height)
            key = (clamped_x, clamped_y)
            if key in seen:
                continue
            seen.add(key)
            candidates.append({"label": label, "x": clamped_x, "y": clamped_y})
        return candidates

    def _select_open_tap_candidate(self, item: dict) -> dict:
        candidates = item.get("tap_candidates")
        if isinstance(candidates, list) and candidates:
            index = min(max(self.open_attempts - 1, 0), len(candidates) - 1)
            candidate = candidates[index]
            if isinstance(candidate, dict):
                x = candidate.get("x")
                y = candidate.get("y")
                if isinstance(x, (int, float)) and isinstance(y, (int, float)):
                    return {
                        "label": str(candidate.get("label") or f"candidate_{index + 1}"),
                        "x": int(x),
                        "y": int(y),
                    }
        return {
            "label": "username_center",
            "x": int(item["x"]),
            "y": int(item["y"]),
        }

    def _visible_user_name(self, item: dict) -> str | None:
        for key in ("text", "name", "username", "nickname", "label"):
            value = item.get(key)
            if isinstance(value, str) and value.strip() and value.strip() != "name-text":
                return value.strip()
        return None

    def _summarize_visible_users(self, users: list[dict], limit: int = 6) -> str:
        labels = []
        for index, item in enumerate(users[:limit], start=1):
            name = self._visible_user_name(item) or f"#{index}"
            x = item.get("x")
            y = item.get("y")
            if isinstance(x, (int, float)) and isinstance(y, (int, float)):
                labels.append(f"{name}@({int(x)},{int(y)})")
            else:
                labels.append(name)
        if len(users) > limit:
            labels.append(f"+{len(users) - limit} more")
        return ", ".join(labels) if labels else "-"

    def _issue_return_to_list_action(
        self,
        request: ActionRequest,
        details: str,
        *,
        force_double_back: bool = False,
        screen_type: str | None = None,
        verification_state: str | None = None,
        verification_summary: str | None = None,
    ) -> ActionResponse:
        self.state = "RETURNING_TO_LIST"
        self.return_settle_checks = 0
        if self.return_attempts <= 0:
            self.return_attempts = 1

        action = "double_back" if force_double_back else "back"
        sleep_ms = 2800 if force_double_back else 2200
        logger.info(
            "Return->list command: action=%s attempt=%s/%s details=%s",
            action,
            self.return_attempts,
            self.max_return_attempts,
            details,
        )
        return self._respond(
            request,
            action=action,
            details=f"{details} (using system back)",
            sleep_ms=sleep_ms,
            planner_rule="return_to_list_recovery",
            planner_reason="Current screen does not match the expected list stage, so the planner is recovering with system back.",
            decision_context=details,
            screen_type=screen_type,
            verification_state=verification_state,
            verification_summary=verification_summary,
        )

    def _verify_return_to_list(self, request: ActionRequest) -> ActionResponse:
        analysis = self.vision.analyze_screenshot(request.screenshot_base64, request.package_name)
        screen_type = analysis.get("screen_type")

        if screen_type == "douyin_search_page":
            self.return_attempts = 0
            self.return_settle_checks = 0
            self.state = "PROCESSING_QUEUE"
            logger.info("Return->list verified by vision.")
            return self._respond(
                request,
                action="idle",
                details="Return verified by screen.",
                sleep_ms=200,
                planner_rule="return_verified",
                planner_reason="The list screen has been confirmed, so the planner pauses briefly before resuming queue processing.",
                decision_context="Vision confirmed douyin_search_page while returning to list.",
                screen_type=screen_type,
            )

        if self.return_settle_checks < self.max_return_settle_checks:
            self.return_settle_checks += 1
            logger.info(
                "Return->list settle wait. screen=%s settle=%s/%s attempt=%s/%s",
                screen_type,
                self.return_settle_checks,
                self.max_return_settle_checks,
                self.return_attempts,
                self.max_return_attempts,
            )
            return self._issue_transition_wait(
                request,
                details="Return action dispatched, waiting for list transition to settle.",
                planner_rule="await_return_transition",
                planner_reason="A return action was just issued, so the planner observes one more frame before sending another back command.",
                decision_context=(
                    f"Observed screen={screen_type}; settle_check={self.return_settle_checks}/{self.max_return_settle_checks}; "
                    f"return_attempt={self.return_attempts}/{self.max_return_attempts}."
                ),
                screen_type=screen_type,
            )

        self.return_attempts += 1
        logger.info(
            "Return->list not verified. screen=%s attempt=%s/%s",
            screen_type,
            self.return_attempts,
            self.max_return_attempts,
        )

        if screen_type == "douyin_video_feed":
            return self._issue_return_to_list_action(
                request,
                "Detected video feed while returning, forcing double back.",
                force_double_back=True,
                screen_type=screen_type,
                verification_state="fallback",
                verification_summary="The return path landed on the video feed, so fallback recovery escalated to double back.",
            )

        if self.return_attempts > self.max_return_attempts:
            self.return_attempts = 1
            return self._issue_return_to_list_action(
                request,
                f"Return retry overflow (screen={screen_type}), forcing recovery.",
                force_double_back=True,
                screen_type=screen_type,
                verification_state="fallback",
                verification_summary="Multiple return checks failed, so fallback recovery escalated to double back.",
            )

        return self._issue_return_to_list_action(
            request,
            f"Return not verified (screen={screen_type}), retry {self.return_attempts}/{self.max_return_attempts}.",
            screen_type=screen_type,
            verification_state="retrying",
            verification_summary="The list screen did not verify yet, so the planner is retrying the return step.",
        )

    def _consume_current_target(self, reason: str):
        if self.current_target is not None and self.user_queue:
            self.user_queue.pop(0)

        if self.current_target is not None:
            self.user_count += 1

        logger.info(
            "Target cycle done: reason=%s processed_count=%s queue_left=%s",
            reason,
            self.user_count,
            len(self.user_queue),
        )
        self.current_target = None
        self.open_attempts = 0
        self.open_settle_checks = 0

    def _click_current_target(self, request: ActionRequest, details: str) -> ActionResponse:
        if self.current_target is None:
            self.state = "PROCESSING_QUEUE"
            return self._respond(
                request,
                action="idle",
                details="No current target, returning to queue.",
                sleep_ms=200,
                planner_rule="recover_missing_target",
                planner_reason="The queue planner re-entered target processing without a locked target, so it pauses and re-evaluates the queue.",
                decision_context="PROCESSING_QUEUE entered with empty current_target.",
            )

        self.state = "ANALYZING_PROFILE"
        self.open_settle_checks = 0
        target_name = self._visible_user_name(self.current_target) or "visible user"
        tap_candidate = self._select_open_tap_candidate(self.current_target)
        return self._respond(
            request,
            action="click",
            details=f"{details} tap_strategy={tap_candidate['label']}",
            sleep_ms=3200,
            planner_rule="open_next_target",
            planner_reason="A queue target is locked and the planner is opening its profile for analysis.",
            decision_context=(
                f"Queue head selected: {target_name} at "
                f"detected=({int(self.current_target['x'])}, {int(self.current_target['y'])}), "
                f"tap={tap_candidate['label']}@({tap_candidate['x']}, {tap_candidate['y']})."
            ),
            verification_state="retrying" if self.open_attempts > 1 else "steady",
            verification_summary=(
                "Previous open attempt did not verify. Retrying the target-open click."
                if self.open_attempts > 1
                else "Target is locked. Opening profile for analysis."
            ),
            x=tap_candidate["x"],
            y=tap_candidate["y"],
            duration=165,
        )

    def process_request(self, request: ActionRequest) -> ActionResponse:
        logger.info("State: %s | App: %s", self.state, request.package_name)

        if request.package_name and request.package_name == self.task.target_package:
            self.has_seen_target_package = True
        request = self._normalize_transient_overlay_request(request)

        if self.state == "RECOVERING_TARGET_APP":
            return self._handle_package_recovery(request)

        if request.package_name and request.package_name != self.task.target_package:
            if self.has_seen_target_package or self.package_recovery_attempts > 0:
                return self._handle_package_recovery(request)
            self.reset_runtime(f"non-target app: {request.package_name}")
            return self._respond(
                request,
                action="idle",
                details=f"Waiting on target app list page. Current app: {request.package_name}",
                sleep_ms=1500,
                planner_rule="package_guard",
                planner_reason="This profile only supports its configured target package, so execution is paused outside that app.",
                decision_context=f"Observed package={request.package_name}, expected={self.task.target_package}.",
            )

        if self.state == "SCROLLING_NEXT":
            self.state = "BROWSING_LIST"
            return self._respond(
                request,
                action="idle",
                details="Scroll complete, rescanning.",
                sleep_ms=500,
                planner_rule="post_scroll_rescan",
                planner_reason="A list scroll just finished, so the planner waits briefly before rescanning visible users.",
                decision_context="SCROLLING_NEXT completed; returning to BROWSING_LIST.",
            )

        if self.state == "BROWSING_LIST":
            valid_users = self._scan_visible_users(request)
            visible_summary = self._summarize_visible_users(valid_users)
            logger.info("Scan complete. Found %s valid users: %s", len(valid_users), visible_summary)

            if valid_users:
                self.user_queue = valid_users
                self.current_target = None
                self.open_attempts = 0
                self.state = "PROCESSING_QUEUE"
                return self._respond(
                    request,
                    action="idle",
                    details=f"Queue filled with {len(valid_users)} users: {visible_summary}.",
                    sleep_ms=120,
                    planner_rule="queue_seeded_from_visible_list",
                    planner_reason="Visible list entries were detected and promoted into the processing queue.",
                    decision_context=f"Detected {len(valid_users)} visible users on the current list screen: {visible_summary}.",
                    visible_user_count=len(valid_users),
                )

            analysis = self.vision.analyze_screenshot(request.screenshot_base64, request.package_name)
            screen_type = analysis.get("screen_type")
            if screen_type == "douyin_search_page":
                self.state = "SCROLLING_NEXT"
                return self._respond(
                    request,
                    action="scroll_up",
                    details="No users found, scrolling list.",
                    sleep_ms=2800,
                    planner_rule="list_empty_scroll_next_page",
                    planner_reason="The screen is still the user list, but no valid targets were detected in the visible viewport, so the planner scrolls for more candidates.",
                    decision_context="Vision confirmed douyin_search_page but the visible-user scan returned zero candidates.",
                    screen_type=screen_type,
                    visible_user_count=0,
                )

            self.return_attempts = 1
            return self._issue_return_to_list_action(
                request,
                f"Not on user list (screen={screen_type}), returning to list.",
                screen_type=screen_type,
                verification_state="fallback",
                verification_summary="The current screen is outside the expected list stage, so fallback return-to-list recovery started.",
            )

        if self.state == "PROCESSING_QUEUE":
            if self.current_target is not None and not self.user_queue:
                self.current_target = None
                self.open_attempts = 0

            if not self.user_queue:
                self.state = "BROWSING_LIST"
                return self._respond(
                    request,
                    action="scroll_up",
                    details="Queue empty, loading next page.",
                    sleep_ms=3500,
                    planner_rule="queue_depleted_scroll_next_page",
                    planner_reason="The active queue is empty, so the planner advances the list to fetch more candidates.",
                    decision_context="PROCESSING_QUEUE reached with zero queued targets.",
                    visible_user_count=0,
                )

            if self.current_target is None:
                self.current_target = self.user_queue[0]
                self.open_attempts = 1
            else:
                self.open_attempts += 1

            return self._click_current_target(
                request,
                f"Opening target attempt {self.open_attempts}/{self.max_open_attempts} "
                f"for {self._visible_user_name(self.current_target) or 'visible user'} "
                f"(queue left: {len(self.user_queue)})."
            )

        if self.state == "RETURNING_TO_LIST":
            return self._verify_return_to_list(request)

        if self.state == "ANALYZING_PROFILE":
            if self.current_target is None:
                self.state = "PROCESSING_QUEUE"
                return self._respond(
                    request,
                    action="idle",
                    details="No target in analyzing state, recovering.",
                    sleep_ms=300,
                    planner_rule="recover_missing_target_in_analysis",
                    planner_reason="Analysis state was entered without a locked target, so the planner pauses and returns to queue recovery.",
                    decision_context="ANALYZING_PROFILE reached with empty current_target.",
                )

            analysis = self.vision.analyze_screenshot(request.screenshot_base64, request.package_name)
            screen_type = analysis.get("screen_type")

            if screen_type == "douyin_personal_homepage":
                self.open_settle_checks = 0
                if analysis.get("is_target_customer"):
                    saved = self.storage.save_target(analysis)
                    if saved:
                        logger.info("Target saved.")
                    else:
                        logger.info("Duplicate target skipped.")

                self._consume_current_target("analyzed_profile")
                self.return_attempts = 1
                return self._issue_return_to_list_action(
                    request,
                    "Analysis done. Returning to list.",
                    screen_type=screen_type,
                    verification_state="steady",
                    verification_summary="Profile analysis completed. Returning to the list for the next target.",
                )

            if self.open_settle_checks < self.max_open_settle_checks:
                self.open_settle_checks += 1
                return self._issue_transition_wait(
                    request,
                    details="Open-profile click dispatched, waiting for profile transition to settle.",
                    planner_rule="await_profile_open_transition",
                    planner_reason="A target-open click was just issued, so the planner observes one more frame before retrying or skipping the target.",
                    decision_context=(
                        f"Observed screen={screen_type}; settle_check={self.open_settle_checks}/{self.max_open_settle_checks}; "
                        f"open_attempt={self.open_attempts}/{self.max_open_attempts}."
                    ),
                    screen_type=screen_type,
                )

            if screen_type == "douyin_search_page":
                if self.open_attempts < self.max_open_attempts:
                    self.open_attempts += 1
                    return self._click_current_target(
                        request,
                        f"Profile not entered, retry click {self.open_attempts}/{self.max_open_attempts}."
                    )

                self._consume_current_target("open_profile_failed")
                self.state = "PROCESSING_QUEUE"
                return self._respond(
                    request,
                    action="idle",
                    details="Failed to open profile after retries, skipped target.",
                    sleep_ms=350,
                    planner_rule="skip_target_after_open_retries",
                    planner_reason="The planner retried opening the current target but remained on the list screen, so the target was skipped.",
                    decision_context=f"Still on douyin_search_page after {self.max_open_attempts} open attempts.",
                    screen_type=screen_type,
                )

            if screen_type == "douyin_video_feed":
                self._consume_current_target("opened_wrong_feed")
                self.return_attempts = 1
                return self._issue_return_to_list_action(
                    request,
                    "Open-profile click landed on the video feed, forcing double back to recover.",
                    force_double_back=True,
                    screen_type=screen_type,
                    verification_state="fallback",
                    verification_summary="The click opened the video feed instead of the profile, so fallback recovery escalated to double back.",
                )

            self._consume_current_target(f"unexpected_screen:{screen_type}")
            self.return_attempts = 1
            return self._issue_return_to_list_action(
                request,
                f"Unexpected screen {screen_type} while analyzing, returning to list.",
                screen_type=screen_type,
                verification_state="fallback",
                verification_summary="Unexpected analysis screen detected. Returning to the list through fallback recovery.",
            )

        logger.warning("Unknown state: %s, resetting to list.", self.state)
        self.reset_runtime("unknown_state")
        return self._respond(
            request,
            action="idle",
            details="Resetting state to list browsing.",
            sleep_ms=1200,
            planner_rule="unknown_state_reset",
            planner_reason="The internal executor entered an unknown state, so the planner reset back to list browsing.",
            decision_context="Fallback reset for unknown executor phase.",
        )


class DouyinObserveProfile(BaseAutomationProfile):
    initial_state = "OBSERVING"
    profile_title = "抖音观察验证"
    profile_description = "只观察当前抖音画面并做线索判断，不主动点击、滑动或返回。"
    capabilities = ("observe_screen", "classify_screen", "extract_lead")
    allowed_actions = ("idle",)
    allowed_click_rules = ()
    default_title = "抖音观察验证"
    default_goal = "仅观察和判断抖音当前页面的线索价值，不主动执行点击或滑动。"
    default_target_package = "com.ss.android.ugc.aweme"
    default_notes = "适合先验证视觉识别、线索判断和推帧链路，不让执行器主动导航。"

    @property
    def profile_summary(self) -> str:
        return (
            "Current runtime uses a Douyin observe-only lead validation profile. "
            "It keeps the same task and vision pipeline but never dispatches active navigation actions."
        )

    def process_request(self, request: ActionRequest) -> ActionResponse:
        logger.info("Observe profile | State: %s | App: %s", self.state, request.package_name)

        if request.package_name and request.package_name != self.task.target_package:
            self.reset_runtime(f"non-target app: {request.package_name}")
            return self._respond(
                request,
                action="idle",
                details=f"Waiting on target app. Current app: {request.package_name}",
                sleep_ms=1200,
                planner_rule="package_guard",
                planner_reason="Observe-only profile is armed, but the current foreground package does not match the configured target package.",
                decision_context=f"Observed package={request.package_name}, expected={self.task.target_package}.",
            )

        analysis = self.vision.analyze_screenshot(request.screenshot_base64, request.package_name)
        screen_type = analysis.get("screen_type")

        if screen_type == "douyin_personal_homepage":
            if analysis.get("is_target_customer"):
                saved = self.storage.save_target(analysis)
                if saved:
                    self.user_count += 1
                return self._respond(
                    request,
                    action="idle",
                    details="Observe-only mode detected a target profile and stored it.",
                    sleep_ms=1000,
                    planner_rule="observe_profile_and_store",
                    planner_reason="A Douyin profile page is visible and matches the target-customer heuristic, so the lead is stored without performing navigation.",
                    decision_context="Observe-only mode never opens or closes pages; it only records what is already on screen.",
                    screen_type=screen_type,
                )

            return self._respond(
                request,
                action="idle",
                details="Observe-only mode is on a profile page, but target heuristics did not pass.",
                sleep_ms=900,
                planner_rule="observe_profile_skip",
                planner_reason="A Douyin profile page is visible, but the extracted data did not satisfy the target-customer rule.",
                decision_context="No navigation action will be issued in observe-only mode.",
                screen_type=screen_type,
            )

        return self._respond(
            request,
            action="idle",
            details=f"Observe-only mode classified the current screen as {screen_type}.",
            sleep_ms=900,
            planner_rule="observe_screen_only",
            planner_reason="This profile is intentionally non-invasive and only annotates the current screen.",
            decision_context=f"Current screen_type={screen_type}. No active navigation is permitted in this profile.",
            screen_type=screen_type,
        )


class GenericAppObserveProfile(BaseAutomationProfile):
    initial_state = "OBSERVING"
    profile_title = "多平台线索观察"
    profile_description = "面向任意目标包名的非侵入获客观察模式，只做线索判断与摘要，不主动导航。"
    capabilities = ("observe_screen", "classify_screen", "summarize_ui", "extract_visible_contact")
    allowed_actions = ("idle",)
    allowed_click_rules = ()
    default_title = "多平台线索观察"
    default_goal = "对任意 app 的当前页面做摘要和潜在线索判断，不主动导航。"
    default_target_package = ""
    default_notes = "默认不限制包名，适合拿浏览器、内容平台或业务 App 做非侵入获客验证。"

    @property
    def profile_summary(self) -> str:
        return (
            "Current runtime uses a cross-platform lead observation profile for arbitrary apps. "
            "It classifies the current UI, summarizes visible lead signals, and never issues active navigation actions."
        )

    def process_request(self, request: ActionRequest) -> ActionResponse:
        logger.info("Generic observe profile | State: %s | App: %s", self.state, request.package_name)

        expected_package = self.task.target_package.strip()
        if expected_package and request.package_name and request.package_name != expected_package:
            self.reset_runtime(f"non-target app: {request.package_name}")
            return self._respond(
                request,
                action="idle",
                details=f"Waiting on target app. Current app: {request.package_name}",
                sleep_ms=1100,
                planner_rule="package_guard",
                planner_reason="The generic observe profile is scoped to the configured target package and will stay idle until that app is foregrounded.",
                decision_context=f"Observed package={request.package_name}, expected={expected_package}.",
            )

        analysis = self.vision.analyze_generic_app_screen(request.screenshot_base64, request.package_name)
        screen_type = analysis.get("screen_type")
        headline = analysis.get("headline")
        summary = analysis.get("summary")
        contact_info = analysis.get("contact_info")
        is_candidate = bool(analysis.get("is_potential_lead", False))

        if is_candidate:
            saved = self.storage.save_target(
                {
                    "screen_type": screen_type,
                    "nickname": headline,
                    "douyin_id": None,
                    "bio": summary,
                    "is_target_customer": True,
                    "contact_info": contact_info,
                    "reasoning": analysis.get("reasoning", ""),
                }
            )
            if saved:
                self.user_count += 1

            return self._respond(
                request,
                action="idle",
                details=f"Generic observe mode captured a potential lead on {screen_type}.",
                sleep_ms=900,
                planner_rule="generic_observe_store_candidate",
                planner_reason="The generic analyzer found visible contact or lead-like information, so the current screen was stored without issuing navigation.",
                decision_context=f"headline={headline or '-'}; contact={contact_info or '-'}; saved={saved}.",
                screen_type=screen_type,
            )

        return self._respond(
            request,
            action="idle",
            details=summary or f"Generic observe mode classified the current screen as {screen_type}.",
            sleep_ms=900,
            planner_rule="generic_observe_screen_only",
            planner_reason="This profile is designed for non-invasive observation across arbitrary apps and therefore never dispatches active navigation actions.",
            decision_context=f"headline={headline or '-'}; contact={contact_info or '-'}; package={request.package_name or '-'}.",
            screen_type=screen_type,
        )

