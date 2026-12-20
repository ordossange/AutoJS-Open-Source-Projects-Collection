"""LLM 入口枚举——每个入口配置固定参数（prompt 文档路径 / 能力枚举）

每个 LLM 推理入口 = 一个枚举值，共享 LLMClient 调用模板。
取消 contracts.py 集中式契约 + LLMClassCall.call(sig) 动态签名模式。
"""

from enum import Enum

from .actions import ExecuteAction, ExploreAction


class LLMEntry(str, Enum):
    """LLM 推理入口（prompt 文档自足，能力枚举各自维护）"""

    PLAN = "plan"                 # 执行规划器 → plan.md，能力表=ExecuteAction
    EXPLORE_PLAN = "explore_plan" # 探索规划器 → explore_plan.md，能力表=ExploreAction

    @property
    def prompt_path(self) -> str:
        """prompt 文档相对项目根路径"""
        return f"src/agent/prompts/{self.value}.md"

    @property
    def action_enum(self):
        """该入口允许的动作枚举（解析校验 type 依据）"""
        return {
            self.PLAN: ExecuteAction,
            self.EXPLORE_PLAN: ExploreAction,
        }[self]

    @property
    def out_schema(self):
        """该入口的结构化输出 schema（function calling 通道的工具参数）"""
        from .contracts import PlanOut
        return PlanOut
