"""graph — PhoneFlow 编排图（控制器层）

替换 ExecuteApp/ExploreApp 手搓 while 循环：
  START → perceive → planner → router → executor → router → …
                        ↑                        │
                        └── replan 锚点/需要 ────┘
  router → finalize | unplanable → END

节点职责:
  perceive   按 mode 感知当前页（execute: recognize L1；explore: 跳过）
  planner    LLMClient(PLAN/EXPLORE_PLAN) → build_milestones(批次收尾) → round/软删/落库 → plan.ready
  executor   get_executor(unit.method) → MilestoneExecutor.execute（模板方法: DB+emit 全生命周期）
  router     消费 exec_result + 预测型 replan 锚点 + decide 决策下一节点
  finalize   按 mode 终态判定 + 报告
  unplanable 写 issue + 报告

运行时句柄（llm/plan/on_event）经 config.configurable 注入，不进 State（保 Checkpointer 可序列化）。
"""

import json
from typing import Any, Dict, Optional
from typing_extensions import TypedDict

from langchain_core.runnables import RunnableConfig
from langgraph.checkpoint.sqlite import SqliteSaver
from langgraph.graph import END, START, StateGraph

from ..entities.process.session import Session
from ..entities.app import App
from .executors.registry import get_executor
from .mode import get_mode
from .planning import build_milestones, emit_plan_ready
from .router import decide


class AgentState(TypedDict, total=False):
    # 任务入参（invoke 写入）
    mode: str
    device: str
    app: str
    goal: str
    session_id: str
    mission_id: Optional[int]
    # 运行态
    current_page: str
    milestones: list
    current_index: int
    exec_result: Optional[dict]
    replan_rounds: int
    plan_round: int
    step_ids: dict
    completed: int
    done: bool
    report: dict
    action: str  # 路由运行态（executor/planner/finalize/unplanable）


# ── config 运行时句柄 ──


def _ctx(config: RunnableConfig, key: str, default=None):
    c = (config or {}).get("configurable") or {}
    return c.get(key, default)


def _fun_exists(fid) -> bool:
    """校验 fun_id 在 DB 存在（规划 fun_id 兜底，防 LLM 幻觉）"""
    try:
        from ..infrastructure.db import meta_repo
        return bool(meta_repo.get_funs("fun", int(fid)))
    except Exception:
        return False


def _fun_name(fid) -> Optional[str]:
    """查 fun 名（task1 里程碑业务展示名；查不到返回 None）"""
    try:
        from ..infrastructure.db import meta_repo
        funs = meta_repo.get_funs("fun", int(fid))
        return (funs[0].get("name") or "") if funs else ""
    except Exception:
        return ""


def _emit(state: Dict[str, Any], config: RunnableConfig, event: str, **data) -> None:
    fn = _ctx(config, "on_event")
    if fn:
        fn(event, **data)


# ── 节点 ──


def perceive_node(state: Dict[str, Any], config: RunnableConfig) -> dict:
    """按 mode 感知当前页（execute: L1 识别 + page.updated；explore: 跳过）"""
    mode = get_mode(state.get("mode", "execute"))
    r = mode.perceive(state)
    if r.get("current_page"):
        _emit(state, config, "page.updated", current_page=r["current_page"], hit=r.get("hit", ""))
    return r


def planner_node(state: Dict[str, Any], config: RunnableConfig) -> dict:
    """规划：读轨迹 → LLMClient → build_milestones → round/软删/落库 → plan.ready"""
    mode = get_mode(state.get("mode", "execute"))
    session = Session(state["session_id"])
    mission_id = state.get("mission_id")

    # 轨迹（排 superseded）
    trajectory = []
    for s in session.list_plan_steps(mission_id=mission_id):
        if s.get("status") == "superseded":
            continue
        trajectory.append({k: s.get(k, "") for k in
                           ("step_index", "type", "description", "status", "result",
                            "reason", "needed_page", "deposit")})

    app = state.get("app", "")
    nav_map = App(app).get_nav_map() if app else ""
    current_page = state.get("current_page") if mode.id == "execute" else None

    plan_fn = _ctx(config, "plan")
    plan = plan_fn(mode.plan_entry, {
        "mode": mode.id, "goal": state.get("goal", ""),
        "current_page": current_page, "nav_map": nav_map[:3000],
        "trajectory": trajectory,
    })
    if not plan.get("ok"):
        plan = {"steps": [], "done": False, "reason": ""}

    open_fun = None
    if app and mode.id == "execute":   # open_fun 兜底仅执行模式（探索模式走 discovered 页兜底）
        try:
            open_fun = App(app).get_open_fun()
        except Exception:
            open_fun = None

    milestones, plan_done = build_milestones(plan, app=app, open_fun=open_fun,
                                             fun_exists=_fun_exists, fun_name=_fun_name)

    # 探索模式兜底：空计划 → discovered 页全量探索 + final 收尾（对齐 explore_app._plan）
    if not milestones and mode.id == "explore":
        try:
            from .explore_app import ExploreApp
            pages = ExploreApp(_ctx(config, "llm"))._discovered_pages(app)
            for p in pages:
                milestones.append({"index": len(milestones) + 1, "type": "explore",
                                   "unit": {"method": "explore_page", "target": p},
                                   "name": f"探索页面：{p}"})
            plan_done = True
            if milestones and milestones[-1].get("type") != "final":
                milestones.append({"index": len(milestones) + 1, "type": "final", "unit": {},
                                   "name": "验证目标达成"})
        except Exception:
            pass

    # round + 软删旧 pending + 落库
    plan_round = session.next_plan_round(mission_id)
    session.supersede_pending(mission_id, before_round=plan_round)
    step_ids = {}
    for m in milestones:
        pid = session.add_plan_step(m["index"], m.get("name", ""), m.get("type", ""),
                                    "", unit=json.dumps(m.get("unit") or {}, ensure_ascii=False),
                                    mission_id=mission_id, plan_round=plan_round)
        step_ids[m["index"]] = int(pid) if pid else 0

    emit_plan_ready(session, mission_id,
                    lambda event, **data: _emit(state, config, event, **data), plan_round)
    return {"milestones": milestones, "current_index": 0, "step_ids": step_ids,
            "plan_round": plan_round, "done": plan_done}


def executor_node(state: Dict[str, Any], config: RunnableConfig) -> dict:
    """执行当前里程碑（执行器模板方法: DB running/completed/failed + emit 全生命周期）"""
    milestones = state["milestones"]
    idx = state["current_index"]
    m = milestones[idx]
    unit = m.get("unit") or {}
    method = unit.get("method") or m.get("type", "")
    try:
        ex = get_executor(method, state, config)
    except ValueError as e:
        _emit(state, config, "milestone.updated", id=None, index=m.get("index"),
              status="failed", unit=method, description=m.get("name", ""),
              result="unreachable", reason=str(e))
        return {"exec_result": {"result": "unreachable", "reason": str(e)}}
    result = ex.execute(m)
    return {"exec_result": result}


def router_node(state: Dict[str, Any], config: RunnableConfig) -> dict:
    """消费 exec_result + 决策下一节点。
    用 working 副本应用游标推进后调 decide，避免旧游标决策错误。"""
    updates: Dict[str, Any] = {}
    working = dict(state)

    er = state.get("exec_result")
    if er is not None:
        updates["exec_result"] = None
        working["exec_result"] = None
        result = er.get("result")
        if result == "reached":
            working["current_index"] = working.get("current_index", 0) + 1
            working["completed"] = working.get("completed", 0) + 1
        elif result == "replan_needed":
            r = working.get("replan_rounds", 0) + 1
            working["replan_rounds"] = r
            updates["replan_rounds"] = r
            updates["action"] = "unplanable" if r > 10 else "planner"
            return updates
        else:  # unreachable
            updates["action"] = "unplanable"
            return updates

    # 基于工作态（含 advanced 游标）决策
    action = decide(working)
    if action == "planner":
        # 预测型 replan 锚点（轮次+1，超限 → unplanable）
        r = working.get("replan_rounds", 0) + 1
        working["replan_rounds"] = r
        updates["replan_rounds"] = r
        if r > 10:
            action = "unplanable"
    if action == "finalize":
        # final 里程碑收尾：落库 completed（与旧循环语义一致）
        m_idx = working.get("current_index", 0)
        ms = working.get("milestones") or []
        if m_idx < len(ms) and ms[m_idx].get("type") == "final":
            m = ms[m_idx]
            sid = (working.get("step_ids") or {}).get(m.get("index"))
            if sid:
                Session(state["session_id"]).update_plan_step(
                    sid, {"status": "completed", "result": "reached"})
            _emit(state, config, "milestone.updated", id=sid, index=m.get("index"),
                  status="completed", unit="final", description=m.get("name", "收尾"))

    for k in ("current_index", "completed"):
        updates[k] = working[k]
    updates["action"] = action
    return updates


def finalize_node(state: Dict[str, Any], config: RunnableConfig) -> dict:
    """收尾（按 mode）：execute=终态 L1+报告；explore=final_verify"""
    mode = get_mode(state.get("mode", "execute"))
    return mode.finalize(state, lambda event, **data: _emit(state, config, event, **data))


def unplanable_node(state: Dict[str, Any], config: RunnableConfig) -> dict:
    """不可达/超限：写 issue，随后仍走 finalize 终态报告（旧语义：报告反映真实页面）"""
    session = Session(state["session_id"])
    goal = state.get("goal", "")
    session.add_issue(str(state.get("current_index", "")), {
        "issue_type": "unplanable", "app_id": state.get("app", ""),
        "problem": f"目标不可达: {goal}", "layer": "L6",
        "conclusion": "plan 判定不可达 / replan 超限，放弃",
    })
    return {"done": False}


def _route_action(state: Dict[str, Any]) -> str:
    return state.get("action", "executor")


# ── 图构建 ──


def build_graph(checkpointer=None):
    b = StateGraph(AgentState)
    b.add_node("perceive", perceive_node)
    b.add_node("planner", planner_node)
    b.add_node("executor", executor_node)
    b.add_node("router", router_node)
    b.add_node("finalize", finalize_node)
    b.add_node("unplanable", unplanable_node)

    b.add_edge(START, "perceive")
    b.add_edge("perceive", "planner")
    b.add_edge("planner", "router")
    b.add_edge("executor", "router")
    b.add_conditional_edges("router", _route_action, {
        "executor": "executor",
        "planner": "planner",
        "finalize": "finalize",
        "unplanable": "unplanable",
    })
    b.add_edge("finalize", END)
    b.add_edge("unplanable", "finalize")  # 不可达写 issue 后仍走终态报告（旧语义）
    return b.compile(checkpointer=checkpointer)
