"""mode — 模式策略：execute/explore 的 plan 入口 / perceive / finalize

同一 LangGraph 图按 mode 分派不同策略；策略是纯行为对象，业务事实源仍是 DB。
"""

import time
from dataclasses import dataclass
from typing import Dict, Optional

from ..capabilities import recognition
from ..entities.process.session import Session
from ..llm.entries import LLMEntry


def _fmt_duration(cost_ms: int) -> str:
    """耗时人读格式: 12.3s / 1m05s"""
    if not cost_ms:
        return "-"
    s = cost_ms / 1000
    if s < 60:
        return f"{s:.1f}s"
    m, sec = divmod(int(s), 60)
    return f"{m}m{sec:02d}s"


# ── perceive（感知当前页）──


def _perceive_execute(state: dict) -> dict:
    """execute: L1 识别当前页（E3），供 planner"""
    owner = Session(state["session_id"]).owner_id
    r = recognition.recognize_page_l1(state["device"], state["app"], owner)
    return {"current_page": r.get("current_page") or "", "hit": r.get("hit", "")}


def _perceive_explore(state: dict) -> dict:
    """explore: 无需当前页（planner 传 None，与现语义一致）"""
    return {}


# ── finalize（终态判定 + 报告）──


def _finalize_execute(state: dict, emit) -> dict:
    """execute: 终态判定（task4：以 plan done 信号为准）+ 报告（task2：总结/耗时）"""
    session = Session(state["session_id"])
    owner = session.owner_id
    goal = state.get("goal", "")
    final_check = recognition.recognize_page_l1(state["device"], state["app"], owner)
    current = final_check.get("current_page") or ""

    steps = session.list_plan_steps(state.get("mission_id")) or []
    completed = sum(1 for s in steps if s.get("status") == "completed")
    # 终态失败段（unreachable，最后一条为准，用于总结文案）
    terminal = None
    for s in steps:
        if s.get("status") == "failed" and s.get("result") == "unreachable":
            terminal = s

    cost_ms = int((time.time() - state.get("t0", time.time())) * 1000)
    # task4: achieved 以 plan done 信号为准（unplanable 已置 False），不再"在 app 内即达成"
    achieved = bool(state.get("done")) and terminal is None

    if achieved:
        summary = f"目标已达成：完成 {completed} 步，耗时 {_fmt_duration(cost_ms)}"
        if current:
            summary += f"，终态页 {current}"
    elif terminal:
        why = terminal.get("reason") or terminal.get("result") or "执行失败"
        summary = (f"目标未达成：完成 {completed} 步，失败于「{terminal.get('description') or terminal.get('type')}」"
                   f"（{why}），耗时 {_fmt_duration(cost_ms)}")
    else:
        summary = f"目标未达成：完成 {completed} 步，耗时 {_fmt_duration(cost_ms)}"

    report = {
        "ok": achieved,
        "goal": goal,
        "achieved": achieved,
        "completed": state.get("completed", 0),
        "failed": 1 if terminal else 0,
        "final_page": current,
        "cost_ms": cost_ms,
        "duration": _fmt_duration(cost_ms),
        "summary": summary,
    }
    emit(event="page.updated", current_page=current, hit=final_check.get("hit", ""), final=True)
    emit(event="done", final="任务完成" if achieved else "任务未达成", report=report)
    return {"report": report, "done": achieved}


def _finalize_explore(state: dict, emit) -> dict:
    """explore: 探针互验终验（对齐 ExploreApp._final_verify，单次 probe_line 快检）+ 报告（task2）"""
    session = Session(state["session_id"])
    owner = session.owner_id
    r = recognition.probe_line(state["device"], state["app"], owner)
    if not r.get("ok"):
        fv = {"achieved": False, "verified_pages": 0, "conflicts": [{"error": r.get("error")}]}
    else:
        hits = r.get("hits", [])
        fv = {"achieved": len(hits) == 1, "verified_pages": len(hits),
              "conflicts": [] if len(hits) == 1 else [{"hits": hits}]}

    cost_ms = int((time.time() - state.get("t0", time.time())) * 1000)
    # task4: 收敛需 plan done + 探针互验一致
    achieved = bool(state.get("done")) and fv.get("achieved", False)
    explored = state.get("completed", 0)
    if achieved:
        summary = (f"探索完成：已建认知 {explored} 页，探针验证 {fv.get('verified_pages', 0)} 页，"
                   f"耗时 {_fmt_duration(cost_ms)}")
    else:
        reason = "探针互验冲突" if fv.get("conflicts") else "探索未收敛"
        summary = f"探索未完成：{reason}，耗时 {_fmt_duration(cost_ms)}"

    report = {
        "ok": achieved,
        "goal": state.get("goal", ""),
        "app": state.get("app", ""),
        "explored_pages": explored,
        "verified_pages": fv.get("verified_pages", 0),
        "conflicts": fv.get("conflicts", []),
        "cost_ms": cost_ms,
        "duration": _fmt_duration(cost_ms),
        "summary": summary,
    }
    emit(event="done", final="探索完成" if achieved else "探索未完成", report=report)
    return {"report": report, "done": achieved}


# ── 策略注册 ──

@dataclass
class ModeStrategy:
    id: str
    plan_entry: LLMEntry
    perceive: callable
    finalize: callable


MODE_STRATEGIES: Dict[str, ModeStrategy] = {
    "execute": ModeStrategy("execute", LLMEntry.PLAN, _perceive_execute, _finalize_execute),
    "explore": ModeStrategy("explore", LLMEntry.EXPLORE_PLAN, _perceive_explore, _finalize_explore),
}


def get_mode(mode: str) -> Optional[ModeStrategy]:
    return MODE_STRATEGIES.get(mode, MODE_STRATEGIES["execute"])
