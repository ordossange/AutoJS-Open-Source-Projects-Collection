"""ExceptionService — 异常处理服务（对应 DSL [#ExceptionService]， L12）

diagnose（LLM 叶子 L12 受控排查）+ triage（确定性收敛）。

无混用原则:
  - diagnose 根因定位+方案 → LLM（叶子 L12）
  - triage 收敛（收集现场+报告 issue）→ 确定性
"""

from typing import Optional, Dict, List

from ..capabilities import perception
from ..llm.llm_call import LLMClassCall
from ..infrastructure import log
from ..infrastructure.db import process_repo


class ExceptionService:
    def __init__(self, llm: LLMClassCall):
        self.llm = llm

    def diagnose(self, device_id: str, app: str, step: str, problem: str,
                 error: str, session_id: str = "", max_loops: int = 3) -> dict:
        """受控排查（L12 LLM 叶子）: 收集现场 → 定位根因 → 方案。
        解决→返回 ok+cause+fix；未解决→转 triage（调用方）。
        """
        log.log_decision("diagnose开始", problem=problem, error=str(error)[:120])
        plane = perception.probe_plane(device_id)
        scene = {
            "xmlPreview": plane.get("xmlPreview", "")[:1500] if plane.get("ok") else "",
            "visibleTexts": [e.get("text", "") for e in plane.get("visibleTexts", [])][:30],
        }

        r = self.llm.call(
            "[#ExceptionService].[!diagnose]",
            {"device": device_id, "app": app, "problem": problem,
             "error": str(error)[:500], "scene": scene},
        )
        cause = r.get("cause", "") if r.get("ok") else problem
        fix = r.get("fix", "")
        log.log_decision("diagnose结果", cause=cause, fix=str(fix)[:120])
        return {"ok": bool(r.get("ok")), "cause": cause, "fix": fix}

    def triage(self, device_id: str, app: str, step: str, problem: str,
               session_id: str = "", step_id: str = "") -> dict:
        """收敛（确定性）: 收集现场 + 报告 issue，不自行排查，快速失败人工介入。"""
        log.log_decision("triage收敛", problem=problem, step=step)
        issue_id = 0
        if session_id:
            issue_id = process_repo.add_issue(session_id, step_id, {
                "app_id": app, "issue_type": "triage",
                "problem": problem, "layer": "execute",
                "suggestion": "人工介入排查（diagnose 未解决收敛）",
            })
        return {"ok": True, "issue_id": issue_id, "report": problem}
