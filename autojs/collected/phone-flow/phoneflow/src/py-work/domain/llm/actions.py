"""能力动作枚举——执行/探索两种能力枚举，各自维护公共字段。

公共字段（每个成员 @property）:
  method   = 能力名（= 枚举 value）
  params   = 参数定义数组 [{name, type, desc, example, required}]
  example  = 参数值示例 dict（LLM 填 params 的依据，渲染能力表用）
  trigger  = 触发缺口（L1-L6 / 场景），渲染能力表用
  executor = 执行映射（type → service 方法）

用途（单一事实源，三处同源不漂移）:
  ① 渲染各规划器 prompt 能力表（LLM 填 params 依据）
  ② 解析校验（type ∈ 枚举 + params 按成员.params 校验）
  ③ 执行器分派（type.value → executor 映射到 service）
"""

from enum import Enum
from typing import Dict, Any, List


# 控制类动作（replan/final/unplanable）公共元数据——两枚举各自包含
_CONTROL: Dict[str, Dict[str, Any]] = {
    "REPLAN": {
        "params": [], "example": {}, "trigger": "认知变化 / 终态未达",
        "executor": "刷新 nav_map → 重新 plan",
    },
    "FINAL": {
        "params": [], "example": {}, "trigger": "收尾",
        "executor": "finalize_report / final_verify",
    },
    "UNPLANABLE": {
        "params": [], "example": {}, "trigger": "L6 无法达成",
        "executor": "标 issue",
    },
}


class ExecuteAction(str, Enum):
    """执行模式能力枚举（plan 规划器用，闭合带目标）"""

    FUN_EXECUTE = "funExecute"
    SUB_EXPLORE_FUN = "sub_explore_fun"
    SUB_EXPLORE_PAGE = "sub_explore_page"
    SUB_EXPLORE_APP = "sub_explore_app"
    REPLAN = "replan"
    FINAL = "final"
    UNPLANABLE = "unplanable"

    @property
    def method(self) -> str:
        return self.value

    @property
    def params(self) -> List[Dict[str, Any]]:
        return {
            self.FUN_EXECUTE: [
                {"name": "fun_id", "type": "int", "desc": "引用的 fun（nav_map [FUN:id]）",
                 "example": 91, "required": True},
            ],
            self.SUB_EXPLORE_FUN: [
                {"name": "target", "type": "str", "desc": "带目标操作描述",
                 "example": "找到首页搜索入口", "required": True},
            ],
            self.SUB_EXPLORE_PAGE: [
                {"name": "target", "type": "str", "desc": "目标页描述",
                 "example": "到达公交出行页", "required": True},
            ],
            self.SUB_EXPLORE_APP: [
                {"name": "goal", "type": "str", "desc": "目标", "example": "导航到公司", "required": True},
                {"name": "profile", "type": "str", "desc": "App 画像", "example": "地图导航", "required": False},
            ],
            **{ExecuteAction[k]: v["params"] for k, v in _CONTROL.items()},
        }[self]

    @property
    def example(self) -> dict:
        return {
            self.FUN_EXECUTE: {"fun_id": 91},
            self.SUB_EXPLORE_FUN: {"target": "找到首页搜索入口"},
            self.SUB_EXPLORE_PAGE: {"target": "到达公交出行页"},
            self.SUB_EXPLORE_APP: {"goal": "导航到公司", "profile": "地图导航"},
            **{ExecuteAction[k]: v["example"] for k, v in _CONTROL.items()},
        }[self]

    @property
    def trigger(self) -> str:
        return {
            self.FUN_EXECUTE: "L5 有现成 fun",
            self.SUB_EXPLORE_FUN: "L4 页在缺操作",
            self.SUB_EXPLORE_PAGE: "L2 目标页不在 / L3 路径不通",
            self.SUB_EXPLORE_APP: "L1 app 无认知",
            **{ExecuteAction[k]: v["trigger"] for k, v in _CONTROL.items()},
        }[self]

    @property
    def executor(self) -> str:
        return {
            self.FUN_EXECUTE: "Fun(fun_id).execute(device, owner)",
            self.SUB_EXPLORE_FUN: "ExecuteService.sub_explore_fun(device, app, page, target, owner)",
            self.SUB_EXPLORE_PAGE: "待实现（当前降级 sub_explore_fun）",
            self.SUB_EXPLORE_APP: "待实现（当前降级）",
            **{ExecuteAction[k]: v["executor"] for k, v in _CONTROL.items()},
        }[self]


class ExploreAction(str, Enum):
    """探索模式能力枚举（explore 规划器用，开放全量）"""

    EXPLORE_APP = "explore_app"
    EXPLORE_PAGE = "explore_page"
    EXPLORE_FUN = "explore_fun"
    EXPLORE_POPUP = "explore_popup"
    REPLAN = "replan"
    FINAL = "final"
    UNPLANABLE = "unplanable"

    @property
    def method(self) -> str:
        return self.value

    @property
    def params(self) -> List[Dict[str, Any]]:
        return {
            self.EXPLORE_APP: [
                {"name": "app", "type": "str", "desc": "app 名", "example": "高德地图", "required": True},
            ],
            self.EXPLORE_PAGE: [
                {"name": "page_id", "type": "str", "desc": "目标页 id", "example": "amap_search", "required": True},
            ],
            self.EXPLORE_FUN: [
                {"name": "desc", "type": "str", "desc": "要建的操作描述",
                 "example": "建'开始导航'操作", "required": True},
            ],
            self.EXPLORE_POPUP: [],
            **{ExploreAction[k]: v["params"] for k, v in _CONTROL.items()},
        }[self]

    @property
    def example(self) -> dict:
        return {
            self.EXPLORE_APP: {"app": "高德地图"},
            self.EXPLORE_PAGE: {"page_id": "amap_search"},
            self.EXPLORE_FUN: {"desc": "建'开始导航'操作"},
            self.EXPLORE_POPUP: {},
            **{ExploreAction[k]: v["example"] for k, v in _CONTROL.items()},
        }[self]

    @property
    def trigger(self) -> str:
        return {
            self.EXPLORE_APP: "缺 app 认知",
            self.EXPLORE_PAGE: "缺目标页",
            self.EXPLORE_FUN: "页在缺操作",
            self.EXPLORE_POPUP: "弹窗",
            **{ExploreAction[k]: v["trigger"] for k, v in _CONTROL.items()},
        }[self]

    @property
    def executor(self) -> str:
        return {
            self.EXPLORE_APP: "ExploreApp._build_app",
            self.EXPLORE_PAGE: "ExploreApp._explore_page",
            self.EXPLORE_FUN: "ExecuteService.sub_explore_fun",
            self.EXPLORE_POPUP: "弹窗检测/关闭",
            **{ExploreAction[k]: v["executor"] for k, v in _CONTROL.items()},
        }[self]


def render_capability_table(action_enum) -> str:
    """渲染能力表 markdown（prompt 内嵌用）：type | params(含example) | 触发缺口"""
    lines = ["| type | params（LLM 需填的入参，含示例） | 触发缺口 |",
             "|------|------------------------------|---------|"]
    for m in action_enum:
        p = m.params
        if p:
            params_str = "{ " + ", ".join(
                f"{x['name']}: <{x['type']} 例:{x['example']}>" + ("" if x["required"] else "?")
                for x in p) + " }"
        else:
            params_str = "{ }"
        lines.append(f"| `{m.method}` | {params_str} | {m.trigger} |")
    return "\n".join(lines)
