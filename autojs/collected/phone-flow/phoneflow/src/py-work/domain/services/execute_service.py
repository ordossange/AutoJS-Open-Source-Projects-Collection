"""ExecuteService — 执行/探索服务（对应 DSL [#ExecuteService]， L9/L10/L11）

sub_explore_fun 完整探索循环（确定性骨架 + LLM 叶子）:
  感知(L2) → 弹窗检测(L5) → 候选枚举(L9) → 试探执行 → 验证(ui_diff) → 判接近(L10) → 沉淀 fun

无混用原则: 每环节一种类型（✅确定性 / 🧠LLM）。
"""

import time
from typing import Optional, Dict, List

from ..entities.fun import Fun
from ..entities.page import Page
from ..capabilities import recognition, perception, generation
from ..llm.llm_call import LLMClassCall
from ..infrastructure import log, device
from ..infrastructure.db import meta_repo


class ExecuteService:
    def __init__(self, llm: LLMClassCall):
        self.llm = llm

    # ── sub_explore_fun: 带目标探索循环 ──

    def sub_explore_fun(self, device_id: str, app: str, page_id: str, path_goal: str,
                        owner: str, nav_map: str = "", budget: int = 1) -> dict:
        """带目标建操作（局部探索：只试探 ≤budget 个候选，决策权交 plan）。

        返回 {ok, reached, result, reason, deposit, needed_page?, tried?, cause?}
          result: reached（达成）/ replan_needed（中间页或有后续路径）/ unreachable（完全不可达）
          reason: 细分原因（path_extend 归 replan_needed；unreachable 附 cause）
        """
        log.log_execute("sub_explore_fun开始", page=page_id, path_goal=path_goal)
        t0 = time.time()

        # ① 感知（L2 全量感知，探索必用）
        plane = perception.probe_plane(device_id, owner)
        if not plane.get("ok"):
            return {"ok": False, "reached": False, "result": "unreachable",
                    "reason": "感知失败", "deposit": None}

        # ② 弹窗检测（L5 detect_popup_l2）——有弹窗先处理
        popup = self._check_popup(device_id, app, owner, plane)
        if popup.get("ok") and popup.get("found"):
            log.log_execute("探索遇弹窗", page=page_id, popup=popup.get("candidates"))
            # 弹窗先关（骨架：记录，实际关闭走 cap_popup_close 后续接）
            return {"ok": False, "reached": False, "result": "replan_needed",
                    "reason": "popup_block", "deposit": None, "popup": popup.get("candidates")}

        # ③ 候选枚举（L9 LLM）
        visible_texts = [e.get("text", "") for e in plane.get("visibleTexts", [])]
        cand_r = self.llm.call(
            "[#ExecuteService].[!sub_explore_candidates]",
            {"path_goal": path_goal, "visible_texts": visible_texts[:50],
             "nav_map": nav_map[:2000], "profile": None},
        )
        candidates = cand_r.get("candidates", []) if cand_r.get("ok") else []
        subsequent = bool(cand_r.get("subsequent_reachable")) if cand_r.get("ok") else False
        if not candidates:
            # 无候选：分类2（后续可达）→ replan_needed；分类1（完全不可达）→ unreachable
            cause = cand_r.get("reason") if cand_r.get("ok") else "无候选"
            if subsequent:
                return {"ok": False, "reached": False, "result": "replan_needed",
                        "reason": "subsequent_path", "deposit": None, "tried": []}
            return {"ok": False, "reached": False, "result": "unreachable",
                    "reason": cause or "无候选", "deposit": None, "tried": []}
        log.log_execute("探索候选枚举", page=page_id, path_goal=path_goal, candidates=len(candidates))

        # ④ 逐个候选试探（预算内 ≤budget，默认1）
        for i, cand in enumerate(candidates[:budget]):
            desc = cand.get("desc", "")
            ref = cand.get("ref_element", "")
            log.log_execute("探索试探", page=page_id, candidate=desc, index=i)

            # 试探执行: 生成 action(LLM L8) + 执行
            action_r = generation.gen_action(
                self.llm, intent=desc, fun_type="operation",
                context={"ref_element": ref, "uixml": {"visibleTexts": visible_texts}},
            )
            script = action_r.get("script", "")
            if not script:
                continue
            # 一次性试探脚本：gen_action 可能参数化为 {{param}}（fun 沉淀才留占位），
            # 这里用意图/目标中的引号值内联填充（如 setText('深圳市') → setText('深圳市')）
            if "{{" in script:
                import re as _re
                _val = None
                _pg_vals = _re.findall(r"[\"']([^\"']+)[\"']", path_goal or "")
                if len(_pg_vals) == 1:
                    _val = _pg_vals[0]  # path_goal 单引号值 = 输入值（"输入'深圳市'并触发"）
                if _val is None:
                    _m = _re.search(r"(?:setText|input)\s*\(?\s*[\"']([^\"']+)[\"']", desc or "")
                    _val = _m.group(1) if _m else None
                if _val is None:
                    _desc_vals = _re.findall(r"[\"']([^\"']+)[\"']", desc or "")
                    _val = _desc_vals[-1] if _desc_vals else None  # 输入值通常在描述最后
                if _val:
                    script = _re.sub(r"\{\{\s*\w+\s*\}\}", _val, script)
            result = device.submit(device_id, script, owner, timeout=30)
            if not result.get("ok"):
                continue
            time.sleep(1)

            # ⑤ 验证效果（L10 判接近）
            plane_after = perception.probe_plane(device_id, owner)
            judge = self.llm.call(
                "[#ExecuteService].[!sub_explore_judge]",
                {"path_goal": path_goal, "current_page": page_id,
                 "visible_texts": [e.get("text", "") for e in plane_after.get("visibleTexts", [])],
                 "nav_map": nav_map[:2000]},
            )
            result_type = judge.get("result", "无变化")
            log.log_execute("探索试探验证", candidate=desc, result=result_type,
                            reached=judge.get("reached"))

            # ⑥ 到达 path_goal → 沉淀 fun
            if judge.get("reached"):
                fun_id = self._deposit_fun(device_id, app, page_id, desc, ref, script, owner)
                return {"ok": True, "reached": True, "result": "reached",
                        "reason": "reached", "deposit": fun_id, "candidate": desc}

            # 中间页/新页 → 有后续路径（分类2），建页交上层 → replan_needed
            if result_type in ("中间页", "新页", "渐进"):
                return {"ok": False, "reached": False, "result": "replan_needed",
                        "reason": "path_extend",
                        "needed_page": judge.get("current_page"), "deposit": None}

            # 无变化/偏离 → 下一候选
            continue

        # ⑦ 候选穷尽（预算耗尽）：subsequent_reachable 决定分类
        if subsequent:
            return {"ok": False, "reached": False, "result": "replan_needed",
                    "reason": "subsequent_path",
                    "deposit": None, "tried": [c.get("desc") for c in candidates[:budget]]}
        return {"ok": False, "reached": False, "result": "unreachable",
                "reason": "候选穷尽", "deposit": None,
                "tried": [c.get("desc") for c in candidates[:budget]]}

    # ── 内部工具 ──

    def _check_popup(self, device_id: str, app: str, owner: str, plane: dict) -> dict:
        """弹窗检测（L5 detect_popup_l2 LLM 叶子）"""
        try:
            r = self.llm.call(
                "[#Recognition].[!detect_popup_l2]",
                {"device": device_id, "app": app, "reason": "sub_explore_fun探索",
                 "probe_plane": {"package": plane.get("package", ""),
                                 "visibleTexts": plane.get("visibleTexts", [])[:40]}},
            )
            return {"ok": r.get("ok", False), "found": r.get("found", False),
                    "candidates": r.get("candidates", [])}
        except Exception as e:
            log.log_warn("EXPLORE", f"弹窗检测异常: {e}")
            return {"ok": False, "found": False, "candidates": []}

    def _deposit_fun(self, device_id: str, app: str, page_id: str, desc: str,
                     ref: str, script: str, owner: str) -> int:
        """沉淀 fun（探索即执行: 落库）"""
        fun_id = meta_repo.add_fun(page_id, {
            "name": desc[:30],
            "description": desc,
            "fun_type": "operation",
            "action": script,
            "app_id": app,
            "explore_status": "verified",
        })
        log.log_execute("探索沉淀fun", page=page_id, fun_id=fun_id, desc=desc)
        return fun_id

    # ── 新页判定（L4 judge_new_page_l2）──

    def judge_new_page(self, device_id: str, app: str, before_page: str,
                       before_visible: list, after_visible: list, owner: str) -> dict:
        """跳页判定（L4 judge_new_page_l2 LLM 叶子）"""
        r = self.llm.call(
            "[#Recognition].[!judge_new_page_l2]",
            {"device": device_id, "app": app, "before_page": before_page,
             "after_visible": after_visible, "before_visible": before_visible,
             "reason": "探索跳页判定"},
        )
        return r if r.get("ok") else {"ok": False, "is_new_page": False, "reason": "判定失败"}
