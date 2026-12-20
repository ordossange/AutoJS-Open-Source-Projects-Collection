"""planning — 规划产物构建（build_milestones + 批次收尾）+ plan.ready 事件

图 planner 节点与门面共用，避免 execute_app ↔ graph 循环导入。
build_milestones 忠实复刻 execute_app._plan 的里程碑构建（批次收尾规则）。
"""

import json
from typing import Any, Dict, List, Optional


def _milestone_name(idx: int, type_: str, unit: dict, *, app: str = "",
                    fun_name: Optional[str] = None) -> str:
    """里程碑展示名（业务化，task1：不再 '步骤 N'/'收尾' 式无意义文案）。

    优先级: unit.desc（LLM 业务描述）> 按 type/method 生成业务化文案 > 兜底序号。
    """
    desc = (unit.get("desc") or "").strip()
    if desc:
        return desc[:60]

    method = (unit.get("method") or "").strip()
    target = (unit.get("target") or "").strip()

    if type_ == "fun_execute" or method == "funExecute":
        if fun_name:
            return f"执行操作：{fun_name}"
        fid = unit.get("fun_id")
        return f"执行操作 #{fid}" if fid else "执行操作"
    if type_ == "replan":
        return "重新规划下一步"
    if type_ == "final":
        return "验证目标达成"
    if type_ == "unplanable":
        return "目标不可达"

    if type_ == "explore":
        if method == "explore_app":
            return f"探索应用：{unit.get('app') or app or target or idx}"
        if method == "explore_page":
            return f"探索页面：{unit.get('page_id') or target or idx}"
        if method == "explore_fun":
            return f"探索操作：{target}" if target else f"探索操作（{app}）"
        if method == "explore_popup":
            return "处理弹窗"
        return f"探索页面：{target or unit.get('page_id') or idx}"

    # sub_explore
    prefix = {"sub_explore_page": "探索页面：", "sub_explore_app": "探索应用："}.get(method, "探索操作：")
    return f"{prefix}{target}" if target else f"{prefix}{idx}"


def build_milestones(plan: Dict[str, Any], app: Optional[str] = None,
                     open_fun: Optional[int] = None,
                     fun_exists: Optional[callable] = None,
                     fun_name: Optional[callable] = None) -> tuple:
    """PlanOut → 里程碑列表 + plan_done（批次收尾规则）。

    type 枚举: fun_execute / sub_explore / explore / replan / final / unplanable
    sub_explore_page/app 降级 sub_explore_fun（同 execute_app 现状）。
    fun_exists 校验（防幻觉）: fun_id 不存在 → 降级 sub_explore_fun。
    fun_name 查询（task1）: funExecute 里程碑用 fun 名作业务展示名。
    快路径兜底: 无里程碑 → 打开 app（兜底视为 done）。
    批次收尾: done=true → 补 final；done=false → 补 replan。
    返回 (milestones, plan_done)
    """
    milestones: List[Dict[str, Any]] = []
    for s in plan.get("steps", []):
        idx = len(milestones) + 1
        type_ = (s.get("type") or "fun_execute").strip()
        unit = s.get("unit") or {}
        method = (unit.get("method") or "").strip()
        fun_display = None
        if (type_ == "fun_execute" or method == "funExecute") and fun_name:
            try:
                fun_display = fun_name(unit.get("fun_id"))
            except Exception:
                fun_display = None
        name = _milestone_name(idx, type_, unit, app=app or "", fun_name=fun_display)

        if type_ == "fun_execute" or method == "funExecute":
            fid = unit.get("fun_id")
            if fun_exists and fid is not None and not fun_exists(fid):
                # fun 不存在（幻觉）→ 降级 sub_explore_fun 按文字补缺
                milestones.append({"index": idx, "type": "sub_explore",
                                   "unit": {"method": "sub_explore_fun", "target": name},
                                   "name": name})
                continue
            milestones.append({"index": idx, "type": "fun_execute",
                               "unit": {"method": "funExecute", "fun_id": fid},
                               "name": name})
            continue
        if type_ in ("sub_explore", "explore"):
            sub_method = method or "sub_explore_fun"
            if sub_method in ("sub_explore_page", "sub_explore_app"):
                sub_method = "sub_explore_fun"  # 降级
            milestones.append({"index": idx, "type": type_,
                               "unit": {"method": sub_method, "target": unit.get("target") or name},
                               "name": name})
            continue
        if type_ in ("replan", "final", "unplanable"):
            milestones.append({"index": idx, "type": type_, "unit": {}, "name": name})
            continue

    plan_done = bool(plan.get("done"))
    if not milestones and open_fun:
        milestones.append({"index": 1, "type": "fun_execute",
                           "unit": {"method": "funExecute", "fun_id": int(open_fun)},
                           "name": f"打开{app}"})
        plan_done = True

    if milestones:
        if plan_done:
            if milestones[-1].get("type") != "final":
                milestones.append({"index": len(milestones) + 1, "type": "final", "unit": {},
                                   "name": "验证目标达成"})
        elif milestones[-1].get("type") not in ("replan", "final"):
            milestones.append({"index": len(milestones) + 1, "type": "replan", "unit": {},
                               "name": "重新规划下一步"})
    return milestones, plan_done


def emit_plan_ready(session, mission_id, emit, plan_round: int) -> None:
    """：planner 每轮产出后发全量 plan.ready（前端整表替换里程碑列表，含 superseded 历史）"""
    steps = session.list_plan_steps(mission_id=mission_id)
    milestones = [{
        "id": s.get("id"), "index": s.get("step_index"), "type": s.get("type"),
        "unit": s.get("unit"), "description": s.get("description"), "status": s.get("status"),
        "result": s.get("result"), "reason": s.get("reason"),
    } for s in steps]
    emit(event="plan.ready", round=plan_round, milestones=milestones)
