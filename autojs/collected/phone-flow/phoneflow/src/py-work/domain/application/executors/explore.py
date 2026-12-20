"""executors/explore — 探索模式执行器（explore_app 建认知 / explore_page 探索页 / explore_popup 弹窗）"""

from typing import Any, Dict

from ..explore_app import ExploreApp
from .base import MilestoneExecutor


class ExploreAppExecutor(MilestoneExecutor):
    """explore_app：建 app 基础认知（身份/探针/首页）"""

    name = "explore_app"

    def _do(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        ExploreApp(self._llm())._build_app(self.state["device"], self.state["app"], self._session())
        return {"result": "reached", "deposit": self.state["app"]}


class ExplorePageExecutor(MilestoneExecutor):
    """explore_page：探索单页（候选→试探→沉淀 fun / 新页即建）"""

    name = "explore_page"

    def _do(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        page = (milestone.get("unit") or {}).get("target") or ""
        ok = ExploreApp(self._llm())._explore_page(
            self.state["device"], self.state["app"], page, self._session())
        return {"result": "reached" if ok else "replan_needed",
                "reason": "页面探索失败" if not ok else ""}


class ExplorePopupExecutor(MilestoneExecutor):
    """explore_popup：弹窗处理（骨架）"""

    name = "explore_popup"

    def _do(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        return {"result": "reached"}
