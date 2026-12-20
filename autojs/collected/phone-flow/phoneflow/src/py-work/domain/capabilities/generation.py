"""Generation 能力 — 对应 DSL [#Generation]（LLM 叶子 L7/L8）

gen_probe / gen_action: 生成探针/操作脚本（无状态 LLM 叶子）
"""

from ..llm.llm_call import LLMClassCall


def gen_probe(llm: LLMClassCall, probe_type: str, target: str, context: dict, **kw) -> dict:
    """生成探针脚本（L7 LLM 叶子）"""
    return llm.call(
        "[#Generation].[!gen_probe]",
        {"probe_type": probe_type, "target": target, "context": context},
        context={"probe_plane": context.get("uixml", {}), "page_elements": context.get("elements", [])},
        **kw,
    )


def gen_action(llm: LLMClassCall, intent: str, fun_type: str, context: dict, **kw) -> dict:
    """生成操作脚本（L8 LLM 叶子）"""
    return llm.call(
        "[#Generation].[!gen_action]",
        {"intent": intent, "fun_type": fun_type, "context": context},
        context={"probe_plane": context.get("uixml", {}), "ref_element": context.get("ref_element")},
        **kw,
    )
