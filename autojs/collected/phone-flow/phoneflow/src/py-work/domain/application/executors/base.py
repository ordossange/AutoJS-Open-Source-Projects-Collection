"""executors/base — 里程碑执行器抽象基类（模板方法）

执行流程固定：before（DB running + emit）→ _do（子类实现）→ after（DB completed/failed + emit）。
统一返回 {result: reached|replan_needed|unreachable, reason, needed_page, deposit}（router 消费契约）。
"""

from abc import ABC, abstractmethod
from typing import Any, Dict

from ...entities.process.session import Session


class MilestoneExecutor(ABC):
    name: str = ""

    def __init__(self, state: Dict[str, Any], config: Dict[str, Any]):
        self.state = state
        self.config = config or {}

    # ── 运行时句柄（config.configurable 注入，不持久化）──

    def _emit(self, event: str, **data) -> None:
        fn = (self.config.get("configurable") or {}).get("on_event")
        if fn:
            fn(event, **data)

    def _llm(self):
        return (self.config.get("configurable") or {}).get("llm")

    def _session(self):
        return Session(self.state["session_id"])

    def _step_id(self, milestone: Dict[str, Any]):
        step_ids = self.state.get("step_ids") or {}
        return step_ids.get(milestone.get("index"))

    # ── 模板方法 ──

    def execute(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        sid = self._step_id(milestone)
        unit = milestone.get("unit") or {}
        index = milestone.get("index")
        name = milestone.get("name", f"步骤 {index}")
        method = unit.get("method", self.name)
        desc = name

        # before: DB running + emit
        if sid:
            self._session().update_plan_step(sid, {"status": "running"})
        self._emit("milestone.updated", id=sid, index=index, status="running",
                   unit=method, description=desc)

        try:
            r = self._do(milestone)
        except Exception as e:
            if sid:
                self._session().update_plan_step(sid, {"status": "failed", "result": "unreachable",
                                                        "reason": str(e)[:300]})
            self._emit("milestone.updated", id=sid, index=index, status="failed",
                       unit=method, description=desc, result="unreachable", reason=str(e)[:300])
            return {"result": "unreachable", "reason": str(e)[:300],
                    "needed_page": "", "deposit": ""}

        result = r.get("result", "reached")
        reason = r.get("reason", "")
        needed = r.get("needed_page", "")
        deposit = r.get("deposit", "")

        # after: DB completed/failed + emit
        if sid:
            self._session().update_plan_step(sid, {
                "status": "completed" if result == "reached" else "failed",
                "result": result, "reason": reason,
                "needed_page": needed, "deposit": str(deposit or ""),
            })
        self._emit("milestone.updated", id=sid, index=index,
                   status="completed" if result == "reached" else "failed",
                   unit=method, description=desc, result=result,
                   reason=reason, needed_page=needed)
        return {"result": result, "reason": reason,
                "needed_page": needed, "deposit": deposit}

    @abstractmethod
    def _do(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        """子类实现具体执行逻辑。返回 {result, reason?, needed_page?, deposit?}"""
