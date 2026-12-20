"""LLMClient — LLM 叶子共享调用模板

职责:
  - 读入口 prompt 文档（src/agent/prompts/*.md，自足模板）→ 填输入字段段落 + 渲染能力表
  - deepseek-v4-flash + **function calling 通道**（bind_tools，不让模型推理 JSON 格式）
    → tool_calls args → pydantic 校验（PlanOut）；无 tool_call → 回退 JSON 解析
  - 按入口能力枚举校验 type ∈ 能力表 + unit 必填；失败重试一次 → 报错
  - 重试 / 日志链

替代 LLMClassCall（contracts.py 集中式契约 + call(sig)）机制。
"""

import os
import re
import json
import time
import logging
from dataclasses import dataclass
from typing import Dict, Any, Optional, Callable

from langchain_openai import ChatOpenAI
from langchain_core.messages import HumanMessage
from pydantic import ValidationError

from .entries import LLMEntry
from .actions import render_capability_table
from .llm_call import read_deepseek_key

log = logging.getLogger("llm_client")


# ── 项目根 / prompt 文档路径 ──

def _project_root() -> str:
    here = os.path.dirname(os.path.abspath(__file__))   # .../domain/llm
    return os.path.abspath(os.path.join(here, "..", "..", "..", ".."))  # 项目根


# ── 重试策略 ──

@dataclass
class RetryPolicy:
    """LLM 调用重试策略（重试从 LLM 移到 Python 编排控制）"""
    max_retries: int = 2        # 首次 + 重试 1 次（校验失败重试一次→报错）
    backoff_sec: float = 1.0
    jitter: bool = True

    def sleep(self, attempt: int) -> None:
        import random
        base = self.backoff_sec * (2 ** attempt)
        delay = base + (random.uniform(0, 0.5) if self.jitter else 0)
        time.sleep(delay)


class LLMClient:
    """共享调用模板：LLMEntry（入口配置）驱动。"""

    def __init__(
        self,
        *,
        model: Optional[str] = None,
        base_url: str = "https://api.deepseek.com",
        api_key: Optional[str] = None,
        log_fn: Optional[Callable[[str, Dict[str, Any]], None]] = None,
    ):
        # 模型 deepseek-v4-flash（支持 thinking）；DEEPSEEK_MODEL 可覆盖
        model = model or os.environ.get("DEEPSEEK_MODEL", "deepseek-v4-flash")
        self._key = api_key or read_deepseek_key()
        if not self._key:
            raise RuntimeError("DEEPSEEK_API_KEY 未配置（env/.env.dev 设置）")
        self.llm = ChatOpenAI(model=model, base_url=base_url, api_key=self._key, temperature=0.2)
        self.log_fn = log_fn

    def _log(self, tag: str, payload: Dict[str, Any]) -> None:
        if self.log_fn:
            self.log_fn(tag, payload)
        else:
            log.info("[%s] %s", tag, json.dumps(payload, ensure_ascii=False, default=str))

    # ── 主入口 ──

    def call(self, entry: LLMEntry, params: Dict[str, Any], *, policy: Optional[RetryPolicy] = None) -> Dict[str, Any]:
        """调一个 LLM 推理入口。返回 {ok, ...PlanOut 字段}（type 已归一为能力枚举 value）。"""
        policy = policy or RetryPolicy()
        prompt = self._build_prompt(entry, params)
        self._log("LLM-CALL", {"entry": entry.value, "params": self._summarize(params)})

        t0 = time.time()
        for attempt in range(1, policy.max_retries + 1):
            try:
                raw = self._invoke_structured(entry, prompt)    # function calling 通道
                result = self._validate_actions(entry, raw)     # type ∈ 能力表 + unit 必填
                self._log("LLM-RESULT", {"entry": entry.value, "ok": True,
                                         "steps": len(result.get("steps", [])),
                                         "cost_ms": int((time.time() - t0) * 1000)})
                return result
            except (ValidationError, ValueError) as e:
                self._log("LLM-RETRY", {"entry": entry.value, "attempt": attempt,
                                        "reason": str(e)[:200]})
                if attempt >= policy.max_retries:
                    return {"ok": False, "error": f"规划输出校验失败: {str(e)[:200]}"}
                policy.sleep(attempt)
                continue
            except Exception as e:
                self._log("LLM-ERROR", {"entry": entry.value, "attempt": attempt,
                                        "error": str(e)[:200]})
                if attempt >= policy.max_retries:
                    return {"ok": False, "error": str(e)[:200]}
                policy.sleep(attempt)
        return {"ok": False, "error": "重试耗尽"}

    # ── prompt 构建 ──

    def _build_prompt(self, entry: LLMEntry, params: Dict[str, Any]) -> str:
        """读入口 prompt 文档 → 填输入字段段落 + 渲染能力表"""
        p = os.path.join(_project_root(), entry.prompt_path)
        if not os.path.isfile(p):
            raise ValueError(f"prompt 文档不存在: {p}")
        tpl = open(p, encoding="utf-8", errors="ignore").read()

        # 渲染能力表（枚举 → markdown）
        tpl = tpl.replace("{{capability_table}}", render_capability_table(entry.action_enum))

        # 填输入字段（按字段类型渲染）
        tpl = tpl.replace("{{goal}}", str(params.get("goal") or ""))
        tpl = tpl.replace("{{current_page}}", str(params.get("current_page") or "未知页"))
        tpl = tpl.replace("{{nav_map}}", str(params.get("nav_map") or "")[:3000])
        tpl = tpl.replace("{{trajectory}}", self._render_trajectory(params.get("trajectory") or []))
        return tpl

    def _render_trajectory(self, trajectory: list) -> str:
        """执行轨迹渲染：每里程碑一行 [index] type | status | result | description | reason"""
        lines = []
        for s in (trajectory or [])[-50:]:
            if isinstance(s, str):
                lines.append(s)
                continue
            parts = [
                f"[{s.get('step_index', '?')}]",
                s.get("type", ""),
                s.get("status", ""),
                s.get("result", ""),
                str(s.get("description", ""))[:40],
            ]
            if s.get("reason"):
                parts.append(f"reason={str(s.get('reason'))[:40]}")
            if s.get("needed_page"):
                parts.append(f"needed={s.get('needed_page')}")
            lines.append(" | ".join(p for p in parts if p))
        return "\n".join(lines) or "（无历史）"

    # ── 调用 + 解析 ──

    def _invoke_structured(self, entry: LLMEntry, prompt: str) -> Dict[str, Any]:
        """function calling 通道（bind_tools）拿结构化输出；无 tool_call → 回退 JSON。

        DeepSeek 不支持 response_format / with_structured_output（400），
        用 bind_tools 定义输出工具，模型以 tool_calls arguments 返回结构化 JSON（不需要它推理 JSON 格式）。
        """
        out = entry.out_schema
        schema = out.model_json_schema()
        tool = {"type": "function",
                "function": {"name": f"{entry.value}_out",
                             "description": f"{entry.value} 结构化输出（直接产出步骤，不执行设备操作）",
                             "parameters": schema}}
        llm_tool = self.llm.bind_tools([tool])
        resp = llm_tool.invoke([HumanMessage(content=prompt)])
        tc = getattr(resp, "tool_calls", None)
        if tc and tc[0].get("args"):
            return out.model_validate(tc[0]["args"]).model_dump()
        content = resp.content if hasattr(resp, "content") else str(resp)
        return self._parse_json(content)

    def _invoke_json(self, prompt: str) -> Dict[str, Any]:
        """thinking + JSON 输出 → 正则提取 → PlanOut 校验（保留作回退/对照通道）"""
        resp = self.llm.invoke([HumanMessage(content=prompt)])
        content = resp.content if hasattr(resp, "content") else str(resp)
        return self._parse_json(content)

    def _parse_json(self, content: str) -> Dict[str, Any]:
        """从 LLM 输出提取 JSON → pydantic 校验出参 → dict（回退通道用）"""
        import re
        import json
        from .contracts import PlanOut
        m = re.search(r"\{.*\}", content, re.DOTALL)
        if not m:
            raise ValueError(f"输出无 JSON 块: {content[:200]}")
        try:
            raw = json.loads(m.group(0))
        except json.JSONDecodeError as e:
            raise ValueError(f"JSON 解析失败: {e} | 原文: {content[:200]}")
        return PlanOut.model_validate(raw).model_dump()

    def _validate_actions(self, entry: LLMEntry, raw: Dict[str, Any]) -> Dict[str, Any]:
        """校验每个 step: type ∈ 入口能力表（按 value）+ unit 必填参数在（契约对齐， unit）"""
        enum = entry.action_enum
        allowed = {m.value for m in enum}
        out_steps = []
        for s in raw.get("steps", []):
            tv = s.get("type")
            if tv not in allowed:
                raise ValueError(f"type '{tv}' 不在 {entry.value} 能力表: {sorted(allowed)}")
            member = next(m for m in enum if m.value == tv)
            u = s.get("unit") or {}
            for p in member.params:
                if p.get("required") and p["name"] not in u:
                    raise ValueError(f"{tv} 缺必填参数 '{p['name']}'")
            out_steps.append({
                "step_index": s.get("step_index", 0),
                "type": tv,                     # 归一为 value 字符串（枚举解析后回写）
                "unit": u,
                "target_page": s.get("target_page", ""),
            })
        raw["steps"] = out_steps
        return raw

    # ── 工具 ──

    def _summarize(self, params: Dict[str, Any]) -> Dict[str, Any]:
        s = {}
        for k, v in params.items():
            if isinstance(v, (str, int, float, bool)):
                s[k] = v if len(str(v)) < 120 else str(v)[:117] + "..."
            else:
                s[k] = f"<{type(v).__name__}>"
        return s
