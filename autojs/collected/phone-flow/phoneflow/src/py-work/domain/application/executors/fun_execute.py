"""executors/fun_execute — funExecute 执行器（L5 消费认知，复用已验证 fun）"""

from typing import Any, Dict

from ...entities.fun import Fun
from ...services.exception_service import ExceptionService
from .base import MilestoneExecutor


class FunExecuteExecutor(MilestoneExecutor):
    name = "funExecute"

    def _do(self, milestone: Dict[str, Any]) -> Dict[str, Any]:
        unit = milestone.get("unit") or {}
        fun_id = unit.get("fun_id")
        if not fun_id:
            raise ValueError("funExecute 缺 fun_id")
        owner = self._session().owner_id
        r = Fun(fun_id).execute(self.state["device"], owner)
        if not r.get("ok"):
            reason = r.get("error") or r.get("reason") or "funExecute 执行失败"
            if r.get("reason") != "start_page_mismatch":
                # 异常闭环（L12 diagnose）：非起点页问题 → 受控排查
                try:
                    diag = ExceptionService(self._llm()).diagnose(
                        self.state["device"], self.state["app"], milestone.get("index", 0),
                        f"funExecute {fun_id}", str(reason),
                        session_id=self.state["session_id"])
                    if diag.get("fixed"):
                        reason = f"{reason}（diagnose 修复）"
                except Exception:
                    pass
            return {"result": "unreachable", "reason": reason}
        return {"result": "reached"}
