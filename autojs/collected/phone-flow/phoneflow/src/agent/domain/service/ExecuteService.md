# 执行服务（ExecuteService）

## 类声明
[#ExecuteService]

## 键与聚合
- 键: 无（服务能力聚合）
- 角色: 执行能力——执行里程碑 + 带目标探索 + 收尾汇报
- 承载: [!funExecute] 快路径执行 / [!sub_explore_fun/page/popup/app] 带目标探索 / [!finalize_report] 收尾汇报

> 定位：执行能力服务（消费认知 + 带目标探索）。规划归 PlanService（统一规划引擎，读 mode 配置），本服务专注"执行 + 带目标探索"。
> funExecute = 调 Fun.execute（cap_fun_execute + 内置验证）。
> sub_explore_* = 带目标探索（闭合式寻路，与探索模式开放扩散区别见 ）。
> **意图识别（目标/过程意图路由）由 `src/agent/skills/phoneflow-agent/SKILL.md` 承担**（agent 每轮自主判定），不在此维护方法。

## 方法

### [!funExecute] 执行预设 fun
```
[#ExecuteService].[!funExecute {device} {fun_id} {owner} > {ok, data, error}]
```
- 作用：执行预设 fun（消费认知，L5 有现成 fun 时用）。调 Fun.execute（cap_fun_execute + 内置验证）
- 执行序列：
```
[!cmd_log.py EXECUTE "funExecute" fun_id={fun_id} device={device} owner={owner}]
[@Fun:{fun_id}].[!execute {device} {owner}]   → {ok, data, error}
[!cmd_log.py EXECUTE "funExecute结果" fun_id={fun_id} ok={ok} error={error} data={data 摘要}]
```
- ok=true → 当前里程碑完成，继续
- **ok=false → 候选重排**（强化点 3）：先进 sub_explore_fun 候选重排（页面找更优候选，如"去公司"），重排无更优 → 才转 ExceptionService.diagnose
  - **⚠️ reason=start_page_mismatch（2026-08-28 治理）**：fun 起点页不符（当前不在 fun.page_id 页）→ **先导航回起点页**（或执行该页的到达 fun）→ 再重试 funExecute；不是元信息问题，不走 diagnose
- 背景：verified fun 不代表当前仍有效（布局变化会失效，不一致#1）——候选重排比死磕修复更接近目标（不一致#2）

### [!sub_explore_fun] 带目标建操作（探索循环核心）
```
[#ExecuteService].[!sub_explore_fun {device} {app} {page} {path_goal} {context} > {ok, reached, deposit, reason}]
```
- path_goal: 本次探索要达成的目标 hop（如"找到首页搜索入口"/"到达路线规划页"）
- context: {nav_map, profile, budget(默认 ≤3 候选/hop), 回溯栈}
- 作用：贪心引导 + 有限回溯 + 预算约束 + 在线学习（IDA* 工程近似）
- **执行序列**（LLM 逐条执行）：
```
循环（预算内）:
 ① 感知（探索必须 L2，不信任缓存探针）:
    [#Recognition].[!detect_popup_l2 {device} {app} reason="sub_explore_fun探索弹窗盲检"] → 有弹窗 → 先 sub_explore_popup 关闭 → 重感知
    [#Recognition].[!recognize_page_l2 {device} {app} reason="sub_explore_fun探索"] → 当前状态（probe-plane + LLM 判定）
    [!cmd_log.py EXECUTE "探索感知" path_goal={path_goal} current_page={current_page} 可见元素数={n}]
 ② 判接近（LLM）:
    用 path_goal + nav_map + profile 判当前状态
      ├─ 已达 path_goal → 返回 {ok:true, reached:true, deposit}
      └─ 未达 → 进入 ③
    [!cmd_log.py DIAGNOSE-DECISION "判接近" path_goal={path_goal} 判定={接近/未达} 依据={依据}]
 ③ 候选枚举（LLM 贪心引导）:
    从 visibleTexts 识别候选元素（点击/输入/滑动），**按"入口→可能到达状态"评估排序**（非只按入口文本），
    接近 path_goal 的候选优先（⚠️ T-TAXI 验证：同为打车入口，主入口走授权墙、次级入口直达确认页）
      └─ 无候选 → 判断能否扩展路径（⑤）
    [!cmd_log.py DIAGNOSE-DECISION "候选枚举" 候选序列={候选+接近度} 首选={候选} 依据={依据}]
 ④ 试探执行（对每个候选，探索即执行）:
    [#Fun].[!create_fun device app page desc="点击{候选}试探通往{path_goal}" ref_element={候选}]
      # create_fun 内含: 生成脚本→执行→ui_diff 验证→落库（探索即执行）
    验证: ui_diff 判定效果 + LLM 判 path_goal 接近度（⚠️ 不能只信 create_fun 内建验证，见缺口 A）
      ├─ 到达 path_goal 页      → reached=true，沉淀 fun，返回
      ├─ 到中间页（渐进接近）   → 记录中间 hop，深入该页继续循环
      ├─ 页内达成              → reached=true，沉淀 fun，返回
      ├─ 无变化               → back 回溯 → 下一个候选
      ├─ 偏离（到无关页）       → back 回溯 → 下一个候选
      └─ **障碍墙（授权/登录/实名）** → **path 级障碍**：back 回溯 → 下一个候选（换路）
           ⚠️ 仅当所有候选都撞同一墙 → 才判功能级不可达 unreachable
           （⚠️ T-TAXI 验证：授权墙是 path 级非功能级，"去打车"直达确认页）
    回溯栈记录: step_action.cycle_index（当前候选序号）
    [!cmd_log.py DIAGNOSE-DECISION "试探验证" 候选={候选} 结果={命中/中间页/无变化/偏离/障碍墙} 依据={ui_diff 效果}]
 ⑤ 候选穷尽:
    LLM 判断能否扩展路径（目标可达但需经过未建中间页）:
      ├─ 能 → 返回 {ok:false, reason:path_extend, needed_page} → 上层建中间页后 replan
      └─ 不能 → 返回 {ok:false, reason:unreachable, tried:[候选序列]}（含"所有候选撞同一障碍墙"证据）
    [!cmd_log.py DIAGNOSE-DECISION "候选穷尽" reason={path_extend/unreachable} tried={候选序列}]
```
- **新页即建**（强化点 2）：探索中一旦进入未知页（app_hit=true 且探针全不命中）→ 立即 create_page 建页（含探针）作为 path_goal 判定锚点，避免"每次跳页都未知页"死循环
- **可观察性**（强化点 5）：每步候选/试探/判定结果落 step_action 记录（action-add），供复盘/回滚
- **公共容器页**（打车/公交，T-TAXI/T5 验证）：页面含多个公共功能入口（拼车/顺风车/企业用车等），建页时探针用**内容区独有因子**（避开公共入口与动态文本）

### [!sub_explore_page] 带目标探索页（薄包装）
```
[#ExecuteService].[!sub_explore_page {device} {app} {path_goal} {context} > {ok, reached, page_id, reason}]
```
- 流程：
```
① 内部调 sub_explore_fun（path_goal="到达{目标页}"）
② reached → 目标页未建 → [#Page].[!create_page] 建页 + 探针 → 返回 {page_id}
    reached → 已建 → 返回 {page_id}
③ reason=path_extend/unreachable → 原样返回上层
```

### [!sub_explore_popup] 处理挡路弹窗（薄包装 + 盲检）
```
[#ExecuteService].[!sub_explore_popup {device} {app} {context} > {ok, popup_id, reason}]
```
- 流程：
```
① 已注册检测（L1 执行态,快）: [#Recognition].[!detect_popup_l1 {device} {app}] → 命中 → 复用 create_popup 关闭
② 未注册盲检（L2 探索态,强化点 4）: [#Recognition].[!detect_popup_l2 {device} {app} reason="sub_explore_popup盲检"]
   → 探测"被遮挡/异常 UI 层"（屏幕中央大覆盖层 / 非目标内容）
   → 盲检命中 → 走 create_popup 注册 + 关闭 fun → 继续原流程
③ 无弹窗 → 返回 {ok:true, popup_id:null}
```
- 背景：probe-popup-line 只查 meta_popup 已注册探针，meta_popup 空则检测失效（不一致#5）→ 必须补盲检

### [!sub_explore_app] 建 app 基础认知（薄包装 + 带目标裁剪）
```
[#ExecuteService].[!sub_explore_app {device} {app} {goal} {profile} {context} > {ok, app_id, home_page_id, reason}]
```
- 流程：复用 [#App].[!create_app]，按 goal 裁剪（只建 open/close/首页/弹窗/探针，不建全量页内 fun——页内 fun 由后续 sub_explore_fun 按需补）

### [!finalize_report] 收尾汇报
```
[#ExecuteService].[!finalize_report {session_id} > {ok, report}]
```
- 作用：收尾汇总（execute/generate/debug 模式 final_action）——目标达成情况 / 里程碑结果 / 未达成项 / 遗留 issue
- **实现方式**：LLM 直接基于会话数据汇总（无独立命令脚本，不查 cmd_report.py——那是设备统计，非目标汇报）
```
① 读会话与里程碑:
   [!cmd_session.py read {session_id}] > {status, goal, ...}
   [!cmd_session.py plan-list {session_id}] > [{step_index, type, description, status}]
   [!cmd_session.py issue-list {session_id}] > [{...}]
② 汇总 report:
   - 目标: 会话 goal
   - 达成里程碑: status=completed 的项
   - 失败里程碑: status=failed 的项 + 原因
   - 未达成原因: 失败项/终态判定未达 / unreachable（含 tried 路径）
   - 遗留 issue: issue-list 结果
   - 建议下一步: 基于目标+现状给建议
③ 返回 {ok=true, report={goal, achieved, completed, failed, issues, next_steps}}
```
- 汇报内容：达成里程碑 / 失败里程碑 / 未达成原因 / 挂载 issue / 建议下一步
