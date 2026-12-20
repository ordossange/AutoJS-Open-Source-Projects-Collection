"""LLMClassCall — LLM 叶子决策点调用封装（LangChain 实现）

职责:
  - 契约驱动: 从 contracts.py 取叶子契约（in/out/规则/知识库/状态）
  - 精确上下文: 按 contract.context_src 惰性取现场 + contract.knowledge 注入知识库子集
  - 结构化输出: with_structured_output(pydantic schema) 强制出参 JSON
  - 重试: RetryPolicy（Python 编排控制，非 LLM 自主）
  - 日志链: [LLM-CALL]/[LLM-RESULT]/[LLM-RETRY]/[LLM-ERROR] 结构化日志

架构: 进程内 LangChain（langchain-openai）驱动 LLM 叶子决策。
"""

import os
import time
import json
import logging
from dataclasses import dataclass, field
from typing import Dict, Any, Optional, Callable

from langchain_openai import ChatOpenAI
from pydantic import ValidationError

from .contracts import CONTRACTS, get_contract

log = logging.getLogger("llm_call")


# ── knowledge 根（契约 knowledge 相对路径的基准）──

def _knowledge_roots() -> list:
    """契约 knowledge 相对路径的候选根（依次尝试）:
      1. <proj>/src/agent/skills/autojs-knowledge/  （实测操作知识）
      2. <proj>/src/agent/                          （modes/skills 等文档）
    """
    here = os.path.dirname(os.path.abspath(__file__))            # .../domain/llm
    src = os.path.abspath(os.path.join(here, "..", "..", ".."))    # .../src
    return [
        os.path.join(src, "agent", "skills", "autojs-knowledge"),
        os.path.join(src, "agent"),
    ]


def _load_knowledge(knowledge: list) -> str:
    """加载契约 knowledge 指定的 .md 文件，拼接为知识文本。

    路径解析:
      - 以 .. 开头: 相对 llm_call.py 目录
      - 其他: 依次尝试候选根
    文件不存在则跳过。
    """
    here = os.path.dirname(os.path.abspath(__file__))
    parts = []
    for rel in knowledge or []:
        candidates = []
        if rel.startswith(".."):
            candidates = [os.path.abspath(os.path.join(here, rel))]
        else:
            candidates = [os.path.join(root, rel) for root in _knowledge_roots()]
        for p in candidates:
            if not os.path.isfile(p):
                continue
            try:
                text = open(p, encoding="utf-8", errors="ignore").read().strip()
                if text:
                    parts.append(f"### {rel}\n{text[:2000]}")
            except Exception:
                continue
            break
    return "\n\n".join(parts)


# ── key 读取（env/.env.{mode}，由 config.settings 加载）──

def read_deepseek_key() -> str:
    """DEEPSEEK_API_KEY: 环境变量（config.settings 已加载 env/.env.{mode}）"""
    return os.environ.get("DEEPSEEK_API_KEY", "")


# ── 重试策略 ──

@dataclass
class RetryPolicy:
    """LLM 调用重试策略（工程底座，重试从 LLM 移到 Python 编排控制）"""
    max_retries: int = 2
    backoff_sec: float = 1.0
    jitter: bool = True

    def sleep(self, attempt: int) -> None:
        import random
        base = self.backoff_sec * (2 ** attempt)
        delay = base + (random.uniform(0, 0.5) if self.jitter else 0)
        time.sleep(delay)


# ── 上下文供给（可替换，测试时注入 mock）──

class LeafContext:
    """按 contract.context_src 惰性取现场。生产用命令层，测试可替换。"""
    def __init__(self, provider: Optional[Callable[[str], Any]] = None):
        self._provider = provider  # provider(name) -> 现场数据 dict

    def get(self, name: str) -> Any:
        if self._provider:
            return self._provider(name)
        return None


# ── 主封装 ──

class LLMClassCall:
    """契约驱动的 LLM 叶子决策器。"""

    def __init__(
        self,
        *,
        model: Optional[str] = None,
        base_url: str = "https://api.deepseek.com",
        api_key: Optional[str] = None,
        contracts: Optional[Dict[str, Dict[str, Any]]] = None,
        context_provider: Optional[Callable[[str], Any]] = None,
        log_fn: Optional[Callable[[str, Dict[str, Any]], None]] = None,
    ):
        # 模型 deepseek-v4-flash（支持 thinking + tool calling）。
        # 结构化输出用 tool calling 拿（不是 prompt 塞 JSON Schema——那会让模型长思考+套壳）。
        # 可用环境变量 DEEPSEEK_MODEL 覆盖。
        model = model or os.environ.get("DEEPSEEK_MODEL", "deepseek-v4-flash")
        self._key = api_key or read_deepseek_key()
        if not self._key:
            raise RuntimeError("DEEPSEEK_API_KEY 未配置（env/.env.dev 设置）")
        self.llm = ChatOpenAI(
            model=model,
            base_url=base_url,
            api_key=self._key,
            temperature=0.2,
        )
        self.contracts = contracts or CONTRACTS
        self.ctx = LeafContext(context_provider)
        self.log_fn = log_fn  # 编排日志钩子（cmd_log 适配）

    def _log(self, tag: str, payload: Dict[str, Any]) -> None:
        """结构化日志链: LLM-CALL / LLM-RESULT / LLM-RETRY / LLM-ERROR"""
        if self.log_fn:
            self.log_fn(tag, payload)
        else:
            log.info("[%s] %s", tag, json.dumps(payload, ensure_ascii=False, default=str))

    # ── 核心入口 ──

    def call(
        self,
        method_sig: str,
        params: Dict[str, Any],
        *,
        context: Optional[Dict[str, Any]] = None,
        policy: Optional[RetryPolicy] = None,
    ) -> Dict[str, Any]:
        """调用一个 LLM 叶子决策点。返回 {ok, ...contract.out 字段}。

        结构化输出 = **tool calling**（deepseek-v4-flash 支持 thinking + tools）：
          把 contract.out 的 schema 定义为 function tool，让模型以工具调用输出结构化 JSON。
          无 tool_call 时回退 content 正则解析。不再 prompt 塞 JSON Schema（长思考+套壳根因）。
        """
        c = get_contract(method_sig)
        policy = policy or RetryPolicy()

        # ① 入参校验（缺必填 → 早失败）
        self._validate_in(c, params)

        # ② 组装现场（contract.context_src 声明）
        ctx = dict(context or {})
        for src in c.get("context_src", []):
            if src not in ctx:
                v = self.ctx.get(src)
                if v is not None:
                    ctx[src] = v

        # ③ 构造 prompt（契约+入参+规则+现场+知识库）
        prompt = self._build_prompt(c, params, ctx)
        self._log("LLM-CALL", {"method": method_sig, "params": self._summarize(params),
                               "ctx": list(ctx.keys()), "tool": "tool_calling"})

        # ④ 调用（重试策略）——tool calling 拿结构化输出
        t0 = time.time()
        for attempt in range(1, policy.max_retries + 1):
            try:
                result = self._invoke_tool(c, prompt)
                self._log("LLM-RESULT", {"method": method_sig, "ok": True,
                                         "cost_ms": int((time.time() - t0) * 1000)})
                return result
            except (ValidationError, ValueError) as e:
                # 结构化输出校验失败 → 重试
                self._log("LLM-RETRY", {"method": method_sig, "attempt": attempt,
                                        "reason": str(e)[:200]})
                policy.sleep(attempt)
                continue
            except Exception as e:
                if attempt >= policy.max_retries:
                    self._log("LLM-ERROR", {"method": method_sig, "attempt": attempt,
                                            "error": str(e)[:200]})
                    return {"ok": False, "error": str(e)[:200]}
                self._log("LLM-RETRY", {"method": method_sig, "attempt": attempt,
                                        "reason": str(e)[:200]})
                policy.sleep(attempt)

        self._log("LLM-ERROR", {"method": method_sig, "error": "重试耗尽"})
        return {"ok": False, "error": "重试耗尽"}

    def _invoke_tool(self, c: Dict[str, Any], prompt: str) -> Dict[str, Any]:
        """tool calling 拿结构化输出；无 tool_call → 回退 content 解析。"""
        from langchain_core.messages import HumanMessage
        schema = c["out"].model_json_schema()
        tool = {"type": "function",
                "function": {"name": f"{c['name']}_out",
                             "description": (c.get("trigger") or c["name"] + " 结构化输出"),
                             "parameters": schema}}
        llm_tool = self.llm.bind_tools([tool])
        resp = llm_tool.invoke([HumanMessage(content=prompt)])
        tc = getattr(resp, "tool_calls", None)
        if tc and tc[0].get("args"):
            model = c["out"].model_validate(tc[0]["args"])
            return model.model_dump()
        # 回退：模型未调工具 → 解析 content
        content = resp.content if hasattr(resp, "content") else str(resp)
        return self._parse_json(c, content)

    # ── 内部工具 ──

    def _validate_in(self, c: Dict[str, Any], params: Dict[str, Any]) -> None:
        required = [k for k, v in c.get("in", {}).items() if v.startswith(("str", "dict", "list", "int", "bool"))]
        missing = [k for k in required if k not in params]
        if missing:
            raise ValueError(f"{c['name']} 缺入参: {missing}")

    def _field_spec(self, c: Dict[str, Any]) -> str:
        """输出结构示例（替代 model_json_schema——原始 Schema 的 properties/$defs 会让模型照抄结构套壳；
        字段简表又漏嵌套结构。用具体 JSON 示例最可靠）"""
        schema = c["out"].model_json_schema()
        props = schema.get("properties", {})
        defs = schema.get("$defs", {})

        def resolve(p: Dict[str, Any]) -> Dict[str, Any]:
            if "$ref" in p:
                name = p["$ref"].split("/")[-1]
                return defs.get(name, {})
            return p

        def example_for(p: Dict[str, Any]):
            p = resolve(p)
            t = p.get("type")
            if t == "object":
                return {k: example_for(v) for k, v in p.get("properties", {}).items()}
            if t == "array":
                it = resolve(p.get("items") or {})
                if it.get("type") == "object":
                    return [{k: example_for(v) for k, v in it.get("properties", {}).items()}]
                return [example_for(it)]
            if t == "integer":
                return 0
            if t == "boolean":
                return True
            if "anyOf" in p:
                for o in p["anyOf"]:
                    if resolve(o).get("type") != "null":
                        return example_for(o)
                return None
            return ""  # string / 缺省

        ex = {name: example_for(p) for name, p in props.items()}
        return json.dumps(ex, ensure_ascii=False, indent=1)

    def _build_prompt(self, c: Dict[str, Any], params: Dict[str, Any],
                      ctx: Dict[str, Any]) -> str:
        lines = []
        lines.append(f"你是 PhoneFlow 的【{c['name']}】决策器。只输出 JSON，不要解释。")
        lines.append(f"\n[入参]\n{json.dumps(params, ensure_ascii=False, default=str)}")
        lines.append(f"\n[决策规则]\n" + "\n".join(f"- {r}" for r in c.get("rules", [])))
        # 知识库注入（契约 knowledge 指定的 .md，含实测方案如 input-operations）
        knowledge_text = _load_knowledge(c.get("knowledge", []))
        if knowledge_text:
            lines.append(f"\n[知识库]\n{knowledge_text[:4000]}")
        if ctx:
            lines.append(f"\n[现场上下文]\n{json.dumps(ctx, ensure_ascii=False, default=str)[:3000]}")
        lines.append("\n请调用提供给您的输出工具，以工具调用的 arguments 返回结构化结果（不要输出非 JSON 文字）。")
        return "\n".join(lines)

    def _to_dict(self, c: Dict[str, Any], out) -> Dict[str, Any]:
        """pydantic model → dict，注入 ok"""
        d = out.model_dump()
        d.setdefault("ok", True)
        return d

    def _parse_json(self, c: Dict[str, Any], content: str) -> Dict[str, Any]:
        """从 LLM 输出提取 JSON → pydantic 校验出参 → dict。
        ⚠️ DeepSeek 不支持 response_format, 用正则提取 JSON 块 + schema 校验。"""
        import re
        text = content.strip()
        # 提取首个 { ... } JSON 块（容忍前后噪声文字）
        m = re.search(r"\{.*\}", text, re.DOTALL)
        if not m:
            raise ValueError(f"输出无 JSON 块: {text[:200]}")
        try:
            raw = json.loads(m.group(0))
        except json.JSONDecodeError as e:
            raise ValueError(f"JSON 解析失败: {e} | 原文: {text[:200]}")

        schema = c["out"]
        model = schema.model_validate(raw)   # pydantic 校验（含必填字段）
        return model.model_dump()

    def _summarize(self, params: Dict[str, Any]) -> Dict[str, Any]:
        """入参摘要（日志用，避免打全量现场）"""
        s = {}
        for k, v in params.items():
            if isinstance(v, (str, int, float, bool)):
                s[k] = v if len(str(v)) < 120 else str(v)[:117] + "..."
            else:
                s[k] = f"<{type(v).__name__}>"
        return s


# ── 会话级决策（有状态叶子：探索/诊断循环）──

class LLMClassCallSession:
    """有状态决策: 复用同一会话上下文（探索候选→判定→下一步 / 诊断循环）。
    内部用内存累积（不落长 JSONL，DB 状态复用现有 session_record）。"""

    def __init__(self, llm_call: LLMClassCall, method_sig: str):
        self.llm_call = llm_call
        self.method_sig = method_sig
        self.history: list[Dict[str, Any]] = []

    def step(self, params: Dict[str, Any], *, context: Optional[Dict] = None) -> Dict[str, Any]:
        """循环中一步决策，history 累积前几步结果供当前步参考"""
        c = get_contract(self.method_sig)
        ctx = dict(context or {})
        ctx["history"] = self.history[-5:]  # 最近 5 步
        result = self.llm_call.call(self.method_sig, params, context=ctx)
        self.history.append({"params": params, "result": result})
        return result
