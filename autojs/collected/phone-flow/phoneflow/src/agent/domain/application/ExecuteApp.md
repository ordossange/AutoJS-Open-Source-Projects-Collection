# 执行编排（ExecuteApp）

## 类声明
[#ExecuteApp]

> 定位：编排调度层。只做流程控制（启动→规划→循环→结束），能力下沉 service/object，由 business_execute_mode 拆出。无 DB 键/属性（运行状态由 ProcessService 会话记录承载）；device/goal 为 [!run] 入参，非类属性。模式配置 = `src/agent/domain/modes/mode_execute.md`。

## 方法

### [!run] 执行用例
```
[#ExecuteApp].[!run {device} {app} {goal}] > {ok, reason}
```

> 业务目标：把 {goal} 编排成"规划→逐里程碑执行→收尾"完整用例，返回目标是否达成 {ok} 及原因 {reason}。

> **⚠️ 日志铁律（2026-08-27 固化，防漂移）**：每个编排节点执行时，必须用 `[!cmd_log.py <module> <message> key=value...]` 打印决策日志到 service.log（业务路径层）。
> - 规划节点：module=`PLANNING`，打印入参(goal/current_page/nav_map摘要) + 决策(路径推导/gap/里程碑选择 + 依据)
> - 探索/执行节点：module=`EXECUTE`，打印入参(unit/参数) + 出参(ok/result + 依据)
> - 异常/排查/决策依据：module=`DIAGNOSE-DECISION`，打印根因/方案/收敛依据
> - 复盘依据 `grep EXECUTE|PLANNING|DIAGNOSE-DECISION logs/service.log` 还原决策轨迹

0. 预热（开始前必做）：
   a. 读 `src/agent/domain/application/INDEX.md` → 预置 DSL 类索引（类在哪个文件，后续 [!类] 按此定位）
   b. 读 `src/agent/infra/command-catalog.md` → 预置命令索引（[!命令] 对应脚本路径）
   c. 读 `src/agent/domain/modes/mode_execute.md` → 预置模式配置（业务字段 + capability 清单）
   → 类定位/命令路径/能力选择一律按预热索引，不靠猜

1. 启动：
   a. [!ProcessService].[!record session create > {ok}]
   b. [!ProcessService].[!record session lock > {ok}]
   c. IF ok == false → 返回 {ok=false, reason=会话锁失败}，结束

2. 规划：
   [!cmd_log.py PLANNING "规划开始" device={device} app={app} goal={goal}]
   a. [!Recognition].[!recognize_page_l1 {device} {app} > {ok, app_hit, current_page, hits, popups}]
      IF ok == false → 返回 {ok=false, reason=页面识别失败}，结束
      IF hit == miss/multi → 显式升 [!Recognition].[!recognize_page_l2 {device} {app} reason={hit}]（排查/判定）
      [!cmd_log.py PLANNING "当前页识别" current_page={current_page} hit={hit} app_hit={app_hit}]
   b. [!App].[!get_nav_map {app} > {ok, nav_map}]
      IF ok == false → 返回 {ok=false, reason=导航图获取失败}，结束
      [!cmd_log.py PLANNING "导航图获取" nav_map_has={nav_map 摘要}]
   c. [!PlanService].[!plan {mode_execute} {goal} {current_page} {nav_map} {profile} > {ok, milestones, done, reason}]
      IF ok == false → 返回 {ok=false, reason=规划失败}，结束
      [!cmd_log.py PLANNING "规划完成" 里程碑数={len(milestones)} done={done} 路径摘要={milestones unit 摘要}]
   d. 批量落库：逐条 [!cmd_session.py plan-add {session_id} {index} "{unit}" {type} {target_page}] → 回填 step_id

3. 逐里程碑执行（按序遍历 {milestones}，每个里程碑执行一次）：
   a. 处置（按 milestone.type）：IF type == final → 退出循环，转步骤4
      [!cmd_log.py EXECUTE "里程碑开始" index={index} type={type} unit={unit}]
   b. 执行（按 milestone.unit 从 mode_execute capability 表选方法）：
      IF unit 是探索类（sub_explore_app/page/fun/popup）→ 按 capability 契约卡调用
      IF unit 是消费类（funExecute）→ [!ExecuteService].[!funExecute {device} {fun_id} {owner} > {ok, data, error}]
   c. 判定：
      IF ok == true → [!ProcessService].[!record planstep update completed > {ok}]（下一里程碑）
      [!cmd_log.py EXECUTE "里程碑完成" index={index} ok=true]
      IF ok == false → 按失败类型分叉（强化点）：
        ├─ sub_explore_* 返回 reason=path_extend → 建中间页（create_page）→ replan → 继续
        ├─ sub_explore_* 返回 reason=unreachable → replan 换路径入口（预算内 ≤2 轮）
        │    └─ 预算耗尽 或 登录墙 → 转步骤4 收尾（finalize_report 汇报"尝试不可达+建议"）
        ├─ funExecute 失败 → 候选重排（sub_explore_fun 找更优候选）→ 无更优 → ExceptionService diagnose→triage
        └─ 其他 → [!ProcessService].[!record planstep update failed > {ok}] → ExceptionService diagnose→triage
      [!cmd_log.py EXECUTE "里程碑失败" index={index} reason={reason}]
    循环终止：按序执行完全部里程碑 → 转步骤4
    ⚠️ 新页即建：探索中进入未知页（app_hit=true 且探针全不命中）→ 立即 create_page 建页作锚点

4. 终态判定（mode_execute convergence）：
   a. 按终态条件（success_condition）验证：[!Recognition].[!recognize_page_l1] 确认在终态页（L1 信任） / probe 确认终态文本
      IF hit == miss/multi → 显式升 [!Recognition].[!recognize_page_l2] 排查（探针过时/新页）
      [!cmd_log.py EXECUTE "终态判定" success_condition={终态} current_page={current_page} hit={hit}]
   b. 终态达成 → 转步骤5；终态未达且认知缺口空 → 补 replan（刷新 nav_map + 重新 plan）

5. 结束：
   a. [!ProcessService].[!record session unlock > {ok}]
   b. [!ExecuteService].[!finalize_report {session_id} > {ok, report}]
      IF ok == false → 返回 {ok=false, reason=收尾汇报失败}，结束
   c. IF report 达成 → 返回 {ok=true, reason=目标达成}
      IF report 未达成/失败 → 返回 {ok=false, reason=未达成原因/遗留 issue}

## 调用示例
[#ExecuteApp].[!run device=设备X app=目标App goal=目标Y] > {ok, reason}
