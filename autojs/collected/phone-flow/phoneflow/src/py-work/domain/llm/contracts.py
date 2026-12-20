"""LLM 叶子契约注册表 — DSL 方法契约卡

每个叶子 = 一个 LLM 决策点。统一格式:
  {方法签名 / in / out(pydantic schema) / trigger / context_src / knowledge / rules / state}

设计原则:
  - 最底层方法封装只含独立 LLM 推理逻辑; 上层组装标记确定性
  - 上下文精确适配: context_src 声明"我要什么现场", 知识库精确到文件
  - 无混用: 一个叶子要么确定性要么 LLM, 混用即粒度太粗
"""

from pydantic import BaseModel, Field
from typing import List, Optional, Dict, Any


# ── 出参 schema（with_structured_output 用）──

class RecognizePageL2Out(BaseModel):
    ok: bool = True
    app_hit: bool = Field(..., description="是否在目标 app 内")
    current_page: Optional[str] = Field(None, description="命中已知页则返回 page_id")
    result: Dict[str, Any] = Field(default_factory=dict, description="判定依据/现场摘要")


class PlanStep(BaseModel):
    """规划产物 = 里程碑（PlanStep，直接落库 session_plan_step）"""
    step_index: int = Field(..., description="序号（落库 step_index）")
    type: str = Field(..., description="fun_execute|sub_explore|explore|replan|final|unplanable")
    unit: Dict[str, Any] = Field(default_factory=dict,
                                 description="能力集合级调用 {method, object?, fun_id?, target?, desc?, budget?, scope?}")
    target_page: str = Field(default="", description="目标页")


class PlanOut(BaseModel):
    ok: bool = True
    steps: List[PlanStep] = Field(default_factory=list, description="规划产物 = 里程碑列表（PlanStep，直接落库）")
    done: bool = Field(default=False, description="收敛判定")
    reason: Optional[str] = None


class GenProbeOut(BaseModel):
    ok: bool = True
    script: str = Field(..., description="探针 IIFE 纯 JS 表达式字符串")
    factor: str = Field(..., description="因子说明（用哪个特征判定）")
    reason: Optional[str] = None


class GenActionOut(BaseModel):
    ok: bool = True
    script: str = Field(..., description="AutoJS action 四段式脚本")
    fun_type: Optional[str] = Field(None, description="operation/data/decision")
    params: List[Dict[str, str]] = Field(default_factory=list, description="参数化定义[{name,desc,example}]")
    reason: Optional[str] = None


class JudgeNewPageOut(BaseModel):
    ok: bool = True
    is_new_page: bool = Field(..., description="是否需建新页")
    diff_ratio: Optional[float] = Field(None, description="内容区差异比例 0-1")
    reason: str = Field(..., description="new_page/tab_switch/operation_effect/probe_stale")


class DetectPopupOut(BaseModel):
    ok: bool = True
    found: bool = Field(..., description="是否有弹窗")
    candidates: List[Dict[str, Any]] = Field(default_factory=list, description="盲检候选[{name,bounds,texts}]")


class UnderstandPageOut(BaseModel):
    ok: bool = True
    data: Dict[str, Any] = Field(default_factory=dict, description="页面语义（layout/blocks/elements/operations/page_semantics）")


class SubExploreCandidatesOut(BaseModel):
    ok: bool = True
    candidates: List[Dict[str, Any]] = Field(..., description="候选序列[{desc, ref_element, reason, reach_state}]")
    reachable: bool = Field(True, description="是否有可达候选")
    subsequent_reachable: bool = Field(False, description="本次候选穷尽/不可达，但后续深入（进中间页继续）可能达成（分类2）")
    reason: Optional[str] = Field(None, description="完全不可达原因（登录墙/死路等，分类1时给出）")


class SubExploreJudgeOut(BaseModel):
    ok: bool = True
    reached: bool = Field(False, description="是否到达 path_goal")
    result: str = Field(..., description="到达/中间页/无变化/偏离/障碍墙")
    deposit: Optional[str] = Field(None, description="可沉淀 fun 描述")


class DiagnoseOut(BaseModel):
    ok: bool = True
    cause: str = Field(..., description="定位根因")
    fix: Optional[str] = Field(None, description="修复方案")


class RouteIntentOut(BaseModel):
    ok: bool = True
    intent: str = Field(..., description="greeting/help/business_goal/status/abort/out_of_scope")
    goal: Optional[str] = Field(None, description="business_goal 时的目标")
    app: Optional[str] = Field(None, description="business_goal 时推断的 app 名")


# ── 契约注册表（首批核心叶子）──

CONTRACTS: Dict[str, Dict[str, Any]] = {
    # L1 规划: 目标建模 + 里程碑序列推导（type 枚举 + trajectory 轨迹重规划）
    "[#PlanService].[!plan]": {
        "name": "plan",
        "in": {
            "mode": "str",
            "goal": "str",
            "current_page": "Optional[str]",
            "nav_map": "str",
            "profile": "Optional[str]",
            "trajectory": "Optional[list]",
        },
        "out": PlanOut,
        "trigger": "每个目标开始时的规划 / 重规划（带 trajectory）",
        "context_src": ["nav_map", "current_page", "profile"],
        "knowledge": [
            "modes/mode_execute.md", "modes/mode_explore.md", "modes/schema.md",
            "references/operation/input-operations.md",
        ],
        "rules": [
            "里程碑 type 严格枚举: fun_execute(消费认知,确定性执行,unit.method=funExecute) / sub_explore(带目标探索,闭合,execute 模式补认知,unit.method=sub_explore_fun/page/app/popup) / explore(全量探索,开放,explore 模式建认知,unit.method=explore_app/page/fun/popup) / replan(重规划锚点,unit 空) / final(收尾,execute=finalize_report/explore=final_verify) / unplanable(不可达,unit 空)",
            "unit 能力集合级: {method, fun_id?, target?, desc?, budget?, scope?}；每个 step 必须映射到具体能力，unit 内嵌全部参数",
            "fun_id 取值: 只能引用 nav_map 中出现的 [FUN:id]，不得编造",
            "S1 目标建模: 解析 goal → 终态条件(execute)/认知范围(explore)",
            "S2 期望路径+缺口: 目标+现状(current_page)+nav_map+profile → 里程碑序列；逐 hop 查认知归类缺口 L1-L6（L1 app无认知→sub_explore/explore_app, L2 缺页→sub_explore_page/explore_page, L4 缺操作→sub_explore_fun/explore_fun, L5 有现成fun→fun_execute, L6 无法达成→unplanable）",
            "S2.1 输入链路完整性: 目标含'导航/搜索/查询/输入到X'时, 路径必须拆原子 step（定位输入框→聚焦→setText→点搜索/确认→选搜索结果→后续）, 输入类 step 的 target 要体现'定位→填值→触发'完整语义",
            "S2.2 禁止把输入目标简化成只'点击入口'（如'输入深圳市'≠'点击输入终点'——前者要填字+选结果）",
            "S3 能力选择: 从 mode 配置 capability 表选（清单外不可选）",
            "S4 收敛: 终态已达(execute) / gap 空(explore) → done=true 且只输出 final 或空",
            "S5 收尾: final 里程碑（finalize_report / final_verify）",
            "trajectory 语义: 之前规划+执行结果（[{step_index,type,unit,status,result,reason,needed_page,deposit}]）——据此判断'走到哪/哪里失败/为何失败'：已完成(completed/reached)不再安排；失败段(replan_needed/unreachable)不重复原路径；replan_needed 带 needed_page 时从中间页续",
            "预测型重规划: 若后续 step 认知不明/需先探路再决策 → 输出 {type:replan, unit:空} 作为该批最后一个里程碑",
            "批次规则: 含 replan 的批次不以 final 收尾（replan 后由下一轮 plan 产出剩余含 final）",
            "路径起点鲁棒: current_page 未知页时先 probe-plane 判定归属(24号强化点1)",
            "只输出决策 JSON, 不执行设备操作",
        ],
        "state": "stateless",
    },

    # L3 识别: 全量感知识别当前页
    "[#Recognition].[!recognize_page_l2]": {
        "name": "recognize_page_l2",
        "in": {
            "device": "str",
            "app": "str",
            "reason": "str",
            "probe_plane": "dict",   # 现场: {package, visibleTexts, xmlPreview...}
        },
        "out": RecognizePageL2Out,
        "trigger": "L1 miss/multi 升级 / 探索态识别",
        "context_src": ["probe_plane"],
        "knowledge": [
            "references/operation/page-analysis-methodology.md",
            "references/spec/diff-based-verification.md",
        ],
        "rules": [
            "包名非目标 app → app_hit=false, current_page=null",
            "命中已知页特征 → current_page=已知页",
            "无已知页特征 → 判新页/探针过时(记 issue 重建)/新弹窗",
            "完整分析页面, 不漏浮窗/弹窗/Tab 状态",
        ],
        "state": "stateless",
    },

    # L7 生成: 探针脚本
    "[#Generation].[!gen_probe]": {
        "name": "gen_probe",
        "in": {
            "probe_type": "str",   # app/page/popup
            "target": "str",
            "context": "dict",     # {uixml, elements...}
        },
        "out": GenProbeOut,
        "trigger": "建页/建 fun 时探针生成",
        "context_src": ["probe_plane", "page_elements"],
        "knowledge": [
            "references/probe/probe-design-bilibili.md",
            "references/probe/probe-design-viewpager.md",
            "references/probe/resource-id-probe.md",
            "references/spec/guidelines.md",   # R1-R6 强制约束
        ],
        "rules": [
            "探针只用结构特征, 零坐标零 bounds (R1)",
            "因子必须该页独有, 公共文本禁作因子 (R2)",
            "排除 ViewPager 缓存残留, 用选中态/反向排除 (R3)",
            "content-desc 不作因子 (R4)",
            "生成后调用方做当前页 probe-line hits==1 快检 (R5)",
            "data.script = 纯 JS 表达式字符串(IIFE), 非 JSON 对象",
        ],
        "state": "stateless",
    },

    # L8 生成: 操作脚本
    "[#Generation].[!gen_action]": {
        "name": "gen_action",
        "in": {
            "intent": "str",
            "fun_type": "str",
            "context": "dict",     # {uixml, ref_element, params...}
        },
        "out": GenActionOut,
        "trigger": "fun 生成时操作脚本",
        "context_src": ["probe_plane", "ref_element"],
        "knowledge": [
            "references/operation/gaode-input-settext-enter.md",
            "references/operation/input-operations.md",
            "references/operation/input-operation-settext-pitfall.md",
            "references/spec/script-generation-constraints.md",
            "references/operation/operation-catalog.md",
            "references/spec/action-design-principles.md",
        ],
        "rules": [
            "四段式结构: 前置验证(可选)→核心操作→结果验证→返回",
            "坐标点击优先(点控件中心), 禁硬编码像素",
            "输入类操作按 input-operations 实测方案(高德终点框): 坐标点击聚焦(bounds中心)→setText填值→input填值触发输入事件→回车(keycode 66/IME action)或点搜索/确认按钮触发搜索联想——输入+触发缺一不可, 禁止只'点击输入框'不填值不触发",
            "占位节点(enabled=false)需向上找可交互父节点或按 className+enabled 筛选可输入框；终点选择页 EditText 无 id",
            "业务值参数化 {{param}}, 缺必填参数报错",
            "禁危险操作: recents/强停工具App自身/系统任务",
            "data.script 返回纯脚本, 由调用方落库",
        ],
        "state": "stateless",
    },

    # L4 识别: 新页判定（内容对比）
    "[#Recognition].[!judge_new_page_l2]": {
        "name": "judge_new_page_l2",
        "in": {
            "device": "str",
            "app": "str",
            "before_page": "str",
            "after_visible": "list",
            "before_visible": "list",
            "reason": "str",
        },
        "out": JudgeNewPageOut,
        "trigger": "跳未知页（nav=unknown/conflict）升 L2",
        "context_src": ["probe_plane"],
        "knowledge": ["references/probe/probe-line-mutex-verification.md"],
        "rules": [
            "内容区差异≥80% 且非 Tab 切换 → is_new_page=true（建页）",
            "差异≥80% 但容器复用(保留关键按钮/底部操作条) → tab_switch → false",
            "差异<80% → 页内操作生效 → false",
            "探针全不命中但内容像已知页 → probe_stale（记 issue 重建）",
        ],
        "state": "stateless",
    },

    # L5 识别: 弹窗盲检
    "[#Recognition].[!detect_popup_l2]": {
        "name": "detect_popup_l2",
        "in": {"device": "str", "app": "str", "reason": "str", "probe_plane": "dict"},
        "out": DetectPopupOut,
        "trigger": "弹窗盲检（meta_popup 空/未注册）",
        "context_src": ["probe_plane"],
        "knowledge": ["references/operation/popup-timing-pattern.md",
                      "references/boundary/visibleToUser-pitfall.md"],
        "rules": [
            "探测被遮挡/异常 UI 层（屏幕中央大覆盖层/非目标内容/动态浮层）",
            "有遮挡 → candidates=[{name,bounds,texts}]",
            "无遮挡 → found=false",
        ],
        "state": "stateless",
    },

    # L6 识别: 页面语义理解
    "[#Recognition].[!understand_page]": {
        "name": "understand_page",
        "in": {"device": "str", "page": "str", "xml": "str", "screenshot": "Optional[str]"},
        "out": UnderstandPageOut,
        "trigger": "建页时页面语义理解（纯感知不落库）",
        "context_src": ["probe_plane"],
        "knowledge": ["references/operation/page-analysis-methodology.md"],
        "rules": [
            "分层理解: layout→blocks→elements→operations→page_semantics",
            "多源融合 XML/vision/LLM",
            "只感知返回, 不落库（写入由上层决定）",
        ],
        "state": "stateless",
    },

    # L9 探索: 候选枚举
    "[#ExecuteService].[!sub_explore_candidates]": {
        "name": "sub_explore_candidates",
        "in": {
            "path_goal": "str",
            "visible_texts": "list",
            "nav_map": "str",
            "profile": "Optional[str]",
            "history": "Optional[list]",
        },
        "out": SubExploreCandidatesOut,
        "trigger": "sub_explore_fun 缺操作时枚举候选",
        "context_src": ["probe_plane", "nav_map"],
        "knowledge": [
            "references/operation/input-operations.md",
            "references/operation/gaode-input-settext-enter.md",
        ],
        "rules": [
            "从 visibleTexts 识别候选元素（点击/输入/滑动）",
            "按入口→可能到达状态评估排序（非只按入口文本）",
            "接近 path_goal 的候选优先",
            "输入类 path_goal（含'输入/填值/键入/setText'）→ 候选 = 完整输入动作（聚焦输入框→填值→触发搜索），如 '点击终点输入框聚焦→input(\"深圳市\")→回车/点搜索触发联想'；禁止只产出'点击输入框'单一聚焦候选（会反复原地点击）",
            "无候选/候选穷尽 → reachable=false，并判断后续可达性: 若进中间页/后续操作可能达成 → subsequent_reachable=true（分类2）；若登录墙/死路/确无路径 → subsequent_reachable=false + reason（分类1）",
        ],
        "state": "stateful",
    },

    # L10 探索: 判接近
    "[#ExecuteService].[!sub_explore_judge]": {
        "name": "sub_explore_judge",
        "in": {
            "path_goal": "str",
            "current_page": "str",
            "visible_texts": "list",
            "nav_map": "str",
            "history": "Optional[list]",
        },
        "out": SubExploreJudgeOut,
        "trigger": "sub_explore_fun 每步判接近",
        "context_src": ["probe_plane"],
        "knowledge": [
            "references/operation/input-operations.md",
        ],
        "rules": [
            "已达 path_goal → reached=true",
            "输入类 path_goal（输入/填值）→ 判定标准 = 输入框值已填目标文本(读回 text) 或 页面出现搜索联想/候选结果（不能只凭页面有变化）",
            "到中间页(渐进接近) → result=中间页，subsequent_reachable=true（进新页后可继续探索）",
            "无变化 → result=无变化",
            "偏离(到无关页) → result=偏离",
            "障碍墙(授权/登录/实名) → result=障碍墙（path级,换路）",
        ],
        "state": "stateful",
    },

    # L12 异常: 诊断
    "[#ExceptionService].[!diagnose]": {
        "name": "diagnose",
        "in": {
            "device": "str",
            "app": "str",
            "problem": "str",
            "error": "str",
            "scene": "dict",
            "experiences": "Optional[list]",
        },
        "out": DiagnoseOut,
        "trigger": "探索/执行失败",
        "context_src": ["probe_plane", "query_log"],
        "knowledge": ["references/spec/guidelines.md", "references/operation/"],
        "rules": [
            "S1 收集现场: probe_plane+screenshot+query_log（完整错误）",
            "S2 定位根因: 对照 autojs-knowledge + 单变量假设",
            "S2.5 检索经验: 命中旧经验复用",
            "S4 尝试解决 LOOP 1..5",
        ],
        "state": "stateful",
    },

    # 对话入口: 意图路由
    "[#ChatService].[!route_intent]": {
        "name": "route_intent",
        "in": {"message": "str", "mode": "str", "app_hint": "str"},
        "out": RouteIntentOut,
        "trigger": "web 对话入口（每用户消息）",
        "context_src": [],
        "knowledge": [],
        "rules": [
            "greeting/help（你好/能做什么）→ greeting",
            "status（现在到哪）→ status",
            "abort（算了/停止）→ abort",
            "business_goal（打开/导航/搜索/探索/写脚本等手机操作）→ business_goal, 提取 goal",
            "out_of_scope（非手机操作）→ out_of_scope",
            "business_goal 时尽量推断 app 名",
        ],
        "state": "stateless",
    },
}


def get_contract(method_sig: str) -> Dict[str, Any]:
    """取契约, 不存在抛 KeyError"""
    return CONTRACTS[method_sig]


def list_leaves() -> List[str]:
    """列出全部已注册叶子方法签名"""
    return list(CONTRACTS.keys())
