"""ExecuteApp — 执行模式门面（编排交给 LangGraph 图，签名不变）

run() 保持 (device, app, goal, session_id, mission_id, on_event) 签名 → TaskManager/WS/前端零改动；
内部委托 graph.build_graph + invoke。锁生命周期留在门面（复用已锁 session 不动锁）。
plan 调用点一步到位切 LLMClient（ structured 通道）；executors/ 复用 LLMClassCall 叶子。
"""

import os
import time
from pathlib import Path
from typing import Optional, Dict, Callable

from ..entities.process.session import Session
from ..llm.llm_call import LLMClassCall
from ..infrastructure import log as log


class ExecuteApp:
    def __init__(self, llm: Optional[LLMClassCall] = None, *, mode: str = "execute"):
        self.llm = llm or self._make_llm()
        self.mode = mode
        # plan 用 LLMClient（structured 通道，32/）；仅当 llm 是真 LLMClassCall 时建
        self._plan_client = None
        if isinstance(self.llm, LLMClassCall):
            try:
                from ..llm.client import LLMClient
                self._plan_client = LLMClient()
            except Exception:
                self._plan_client = None

    @staticmethod
    def _make_llm() -> LLMClassCall:
        """LLMClassCall + cmd_log 日志接线（LLM-CALL/RESULT 进 service.log）"""
        def log_fn(tag: str, payload: dict):
            log.log_decision(tag, **{k: str(v)[:120] for k, v in payload.items()})
        return LLMClassCall(log_fn=log_fn)

    # ── 主入口 ──

    def run(self, device: str, app: str, goal: str, session_id: str = "",
            mission_id: int = None, on_event: Optional[Callable] = None) -> dict:
        """执行编排（LangGraph 图）。签名不变 → 调用点零改动。"""
        emit = on_event or (lambda **k: None)
        t0 = time.time()
        # 会话创建/复用 + 锁（复用已锁 session 不动锁）
        if session_id:
            session = Session(session_id)
        else:
            session = Session.create(device)
        log.log_planning("执行启动", device=device, app=app, goal=goal, session_id=session.session_id)
        locked = False
        try:
            if not session_id:
                session.lock(device, goal)
                locked = True
        except RuntimeError as e:
            session.end()
            return {"ok": False, "reason": f"会话锁失败: {e}"}

        try:
            state = {
                "mode": self.mode, "device": device, "app": app, "goal": goal,
                "session_id": session.session_id, "mission_id": mission_id,
                "current_page": "", "milestones": [], "current_index": 0,
                "exec_result": None, "replan_rounds": 0, "plan_round": 0,
                "step_ids": {}, "completed": 0, "done": False, "report": {},
                "t0": t0,  # task2 耗时起点（finalize 算 cost_ms）
            }
            thread_id = f"{self.mode}-{mission_id or session.session_id}"
            config = {"configurable": {
                "thread_id": thread_id,
                "llm": self.llm,
                "on_event": self._emit_adapter(emit),
                "plan": self._plan_call,
            }}
            from .graph import build_graph
            with self._make_checkpointer(thread_id) as saver:
                graph = build_graph(saver)
                result = graph.invoke(state, config=config)
            report = result.get("report", {}) or {}
            log.log_execute("执行完成", device=device, app=app, ok=report.get("ok"),
                            completed=report.get("completed", 0),
                            cost_ms=int((time.time() - t0) * 1000))
            return report
        finally:
            if locked:
                session.unlock(device)
                session.end()

    # ── 运行时句柄 ──

    def _emit_adapter(self, emit: Callable):
        """图/执行器调用 fn(event, **data) → TaskManager emit(**kw)（event 为 kwarg）"""
        return (lambda event, **data: emit(event=event, **data)) if emit else None

    def _plan_call(self, entry, params: dict) -> dict:
        """planner 调用点：优先 LLMClient（structured 通道）；不可用回退 llm.call（LLMClassCall/Fake）"""
        if self._plan_client is not None:
            return self._plan_client.call(entry, params)
        return self.llm.call("[#PlanService].[!plan]", params)

    def _make_checkpointer(self, thread_id: str):
        """SqliteSaver（图状态持久化；thread_id 隔离）。PHONEFLOW_GRAPH_STATES=memory 用内存。"""
        from langgraph.checkpoint.sqlite import SqliteSaver
        base = os.environ.get("PHONEFLOW_GRAPH_STATES", "memory")
        if not base or base == "memory":
            return SqliteSaver.from_conn_string(":memory:")
        d = Path(base) if Path(base).is_absolute() else Path(__file__).resolve().parents[3] / base
        d.mkdir(parents=True, exist_ok=True)
        return SqliteSaver.from_conn_string(str(d / f"{thread_id.replace('/', '_')}.db"))
