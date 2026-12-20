# 生成能力模型（Generation）

> 定位：AutoJS 脚本生成的统一入口。被 Fun.design（生成 action）、Page/App（生成探针）等调用，加载 autojs-knowledge 知识生成。归位自 algo_gen_autojs + algo_navigation_probe。
> ⚠️ 2026-08-28：本文档为 **LLM 叶子契约源**。Python 实现经 `domain/llm/contracts.py` 的 `[#Generation].[!gen_probe]` / `[#Generation].[!gen_action]` 契约卡调用，入参出参以 pydantic schema 为准（见 contracts.py）。

## 类声明
[#Generation]

## 键与聚合
- 键: 无（无状态基础能力，方法即用即调）
- 角色: 基础能力模型——**生成**（AutoJS 脚本）
- 承载: [!gen_action] 生成操作脚本 / [!gen_probe] 生成探针脚本 / [!gen_job] 生成 job 脚本

> 定位：AutoJS 脚本生成的统一入口。被 Fun.design（生成 action）、Page/App（生成探针）等调用，加载 autojs-knowledge 知识生成。归位自 algo_gen_autojs + algo_navigation_probe。

## 方法

### [!gen_action] 生成操作脚本
```
[#Generation].[!gen_action {意图} {fun_type} {上下文} > {ok, data, error}]
```
- 入参：意图（要做什么）/ fun_type（业务层 Fun.design 已判好传入，本方法不重复推导）/ 上下文（结构化 JSON：uixml/ref_element/params 等）
- 出参：`{ok, data:{script}, error}`，调用方读 `data.script`
- 执行：走统一生成管线（见下），套 action 四段式骨架（前置验证[可选]→核心操作→结果验证→返回）

### [!gen_probe] 生成探针脚本
```
[#Generation].[!gen_probe {probe_type} {对象} {上下文} > {ok, data, error}]
```
- probe_type：app（判"是否在 app 内"）/ page（判"当前在哪个页"）/ popup（判弹窗出现/关闭）
- 执行：走统一生成管线，套探针 IIFE 骨架（因子判定返回布尔，纯状态返回不套 action 结构）
- 导航 fun 探针 = 目标页探针：目标页未建立 → 先建目标页再取探针
- **⚠️ 生成后互斥快检（2026-08-28 治理，page 探针必做）**：生成返回后，调用方（Page.create_page / Fun.create_fun）必须在当前页跑 `probe-line` 验证 `hits==1`（本页唯一命中）；multi→重选因子≤2次；miss→重选。本方法只产出因子判定表达式，互斥验证由调用方执行（见 Page.md ④b / Fun.md ③b）

### [!gen_job] 生成 job 脚本
```
[#Generation].[!gen_job {意图} {上下文} > {ok, data, error}]
```
- 执行：走统一生成管线（job 业务脚本，需业务经验库支撑）

## 统一生成管线（三方法共用）

> 所有脚本生成走同一主干：明确目标 → 选策略 → 执行生成 → 返回。类型不是过程分叉，而是每步的规则来源。

### P1 提取真实结构
从 上下文[uixml/页面元素] 提取目标控件特征（稳定 id/class/text/bounds/层级）；从 上下文[params/业务规则] 提取业务值 → 转 {{param}} 占位。脚本必须基于入参真实结构生成，禁止凭空编造控件特征。

### P2 选定位方式
按定位顺序 [id → className+enabled → text+父节点 → 坐标兜底] 为每个目标选定位器；探针改为选互斥因子（因子矩阵 + P0-P3 + 黑名单 + 主因子内容区）。

> **⚠️ 探针因子强制约束（2026-08-28 治理，与 autojs-knowledge guidelines R1-R6 对齐，消除文档两套）**：
> - **探针只用结构特征，零坐标零 bounds**（id/text/className/selected 态/exists）
> - **因子必须该页独有**（公共文本禁作因子，防 multi_hit）
> - **排除 ViewPager 缓存残留**（text() 命中缓存 → selected/反向排除确认当前页）
> - **content-desc 不作因子**（仅辅助定位）
> - **生成后立即当前页 probe-line 快检 hits==1**（multi→重选≤2次；miss→重选）
> - 权威源：`src/agent/skills/autojs-knowledge/references/spec/guidelines.md`「探针生成/修改规范」

### P3 套骨架
按策略的骨架类型（action 四段式 / 探针 IIFE）+ 场景 recipe 搭骨架，留定位器/参数/步骤占位。

### P4 填充生成
把 P1 特征 + P2 定位器填入骨架；显式评估并写入两个验证环节（action 必需，探针除外）：
- 前置验证：操作前置条件（无则跳过）
- 结果验证：操作生效判据
- 🚫 危险操作黑名单：禁 recents()/打开系统最近任务/force-stop 工具App自身/系统任务界面/设置页漫游——退出/关闭用两步连贯脚本
- 🚫 控件定位失败处理：findOne null → 返回 failed（报"控件不可定位"走 diagnose），不坐标兜底落库；坐标仅作受控验证

### P5 校验产出（两层）
① 结构/逻辑：action 四段式齐全/探针 IIFE 纯状态返回 → 不成立回 P3/P4 重生成
② 规范：坐标点击优先(点控件中心)/禁硬编码像素/输入 setText+回车/业务值参数化 {{param}}/探针稳定 id 禁可变文本；黑名单复查 + 硬编码坐标复查 → 不合规回 P3/P4 重生成

## 骨架定义

**action 四段式**：
```javascript
(function () {
  // ① 前置验证(可选): 前置条件不满足 → ok:false
  // ② 核心操作: 定位 → 动作 → 等待
  // ③ 结果验证: 生效判据
  $p.__result__ = { ok: true/false, data: {}, error: "" };
})();
```

**探针 IIFE**（因子判定返回布尔）：
```javascript
(function () {
  return <因子判定结果 true|false>;
})();
```
