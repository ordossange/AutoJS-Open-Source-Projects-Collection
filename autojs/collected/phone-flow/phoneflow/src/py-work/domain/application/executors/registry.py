"""executors/registry — 执行器注册表（ 粗粒度，新增能力零侵入）

unit.method → Executor 类。与 ExecuteAction/ExploreAction 能力枚举的 executor 声明一致。
"""

from typing import Dict, Type

from .base import MilestoneExecutor
from .fun_execute import FunExecuteExecutor
from .sub_explore import SubExploreExecutor
from .explore import ExploreAppExecutor, ExplorePageExecutor, ExplorePopupExecutor

EXECUTOR_REGISTRY: Dict[str, Type[MilestoneExecutor]] = {
    # 执行模式
    "funExecute": FunExecuteExecutor,
    "sub_explore_fun": SubExploreExecutor,
    "sub_explore_page": SubExploreExecutor,   # 降级（同 execute_app 现状）
    "sub_explore_app": SubExploreExecutor,    # 降级
    # 探索模式
    "explore_app": ExploreAppExecutor,
    "explore_page": ExplorePageExecutor,
    "explore_fun": SubExploreExecutor,        # 探索即执行（sub_explore_fun 完整循环）
    "explore_popup": ExplorePopupExecutor,
}


def get_executor(name: str, state: dict, config: dict) -> MilestoneExecutor:
    cls = EXECUTOR_REGISTRY.get(name)
    if not cls:
        raise ValueError(f"未知执行器: {name}，可用: {sorted(EXECUTOR_REGISTRY.keys())}")
    return cls(state, config)


def register_executor(name: str, executor_class: Type[MilestoneExecutor]) -> None:
    """动态注册新执行器（插件化扩展）"""
    EXECUTOR_REGISTRY[name] = executor_class
