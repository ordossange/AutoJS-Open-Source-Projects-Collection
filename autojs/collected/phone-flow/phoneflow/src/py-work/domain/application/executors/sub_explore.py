"""executors/sub_explore — 带目标探索执行器（L4 补认知：sub_explore_fun/page/app）"""

from typing import Any, Dict

from ...capabilities import recognition
from ...entities.app import App
from ...services.execute_service import ExecuteService
from .base import MilestoneExecutor


class SubExploreExecutor(MilestoneExecutor):
    """sub_explore_fun / sub_explore_page / sub_explore_app（page/app 降级 fun，同 execute_app 现状）"""

    name = "sub_explore_fun"

    def _current_page(self) -> str:
        try:
            r = recognition.recognize_page_l1(self.state["device"], self.state["app"],
                                              self._session().owner_id)
            return r.get("current_page") or ""
        except Exception:
            return ""

    def _do(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        unit = milestone.get("unit") or {}
        target = unit.get("target") or milestone.get("name", "")
        device = self.state["device"]
        app = self.state["app"]
        session = self._session()
        r = ExecuteService(self._llm()).sub_explore_fun(
            device, app, self._current_page(), target, session.owner_id,
            nav_map=App(app).get_nav_map()[:2000])
        return {
            "result": r.get("result", "unreachable"),
            "reason": r.get("reason", ""),
            "needed_page": r.get("needed_page", ""),
            "deposit": r.get("deposit", ""),
        }
