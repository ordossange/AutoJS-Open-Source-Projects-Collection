# 探索编排（ExploreApp）

## 类声明
[#ExploreApp]

## 键与聚合
- 键: 无（应用编排）
- 角色: 探索编排组装——调 service 能力组装探索业务（五步调度，不含具体能力）
- 承载: [!run] 完整探索用例

> 定位：编排调度层。只做流程控制（启动→门禁→规划→循环→结束），具体能力（建认知/规划/异常）都调 service/object。由 business_explorer_mode 拆出。模式配置 = `src/agent/domain/modes/mode_explore.md`。

> **⚠️ 日志铁律（2026-08-28 固化，防漂移）**：每个编排节点执行时，必须用 `[!cmd_log.py <module> <message> key=value...]` 打印决策日志到 service.log（业务路径层）。
> - 规划/门禁/收敛节点：module=`PLANNING`，打印入参(goal/app/current_page/nav_map摘要/profile) + 决策(gap/里程碑选择/收敛判定 + 依据)
> - 探索/建认知节点：module=`EXPLORE`，打印入参(unit/能力参数) + 出参(ok/result/page_id/fun_id + 依据)
> - 异常/排查/决策依据：module=`DIAGNOSE-DECISION`，打印根因/方案/收敛依据
> - 复盘依据 `grep PLANNING|EXPLORE|DIAGNOSE-DECISION logs/service.log` 还原决策轨迹

## 方法

### [!run] 探索用例
```
[#ExploreApp].[!run {device} {app} {goal}] > 探索完成/收敛
```

**编排五步**（只调度，能力下沉 service/object）：

0. 预热（开始前必做）：
   - 读 `src/agent/domain/application/INDEX.md` → 预置 DSL 类索引（类在哪个文件，后续 [!类] 按此定位）
   - 读 `src/agent/infra/command-catalog.md` → 预置命令索引（[!命令] 对应脚本路径）
   - 读 `src/agent/domain/modes/mode_explore.md` → 预置模式配置（业务字段 + capability 清单）
   - → 类定位/命令路径/能力选择一律按预热索引，不靠猜

1. 启动：
   - [!ProcessService].[!record session create > {ok}]
   - [!ProcessService].[!record session lock > {ok}]
   - IF ok == false → 返回 {ok=false, reason=会话锁失败}，结束
   [!cmd_log.py PLANNING "探索启动" device={device} app={app} goal={goal}]

2. 门禁（确认 app + 先验）：
   - [#App].[!exists {app} > {exists:true/false}]
     IF exists == false → 全新 app，先验门禁走草稿确认
   - [#Recognition].[!recognize_page_l2 {device} {app} reason="explore门禁"]（探索必须 L2，不信任缓存探针）
   - [#App].[!get_nav_map {app} > {ok, nav_map}]
   - 先验门禁：[#App].[!gen_profile {app} {app_desc} > {profile_text}] 草稿（LLM 生成，无 DB 来源）→ 用户确认 → 确认后继续
   [!cmd_log.py PLANNING "门禁完成" app_exists={exists} current_page={current_page} nav_map_has={nav_map 摘要} profile={profile 摘要}]

3. 规划：
   - [#PlanService].[!plan {mode_explore} {goal} {current_page} {nav_map} {profile} {exec_feedback} > {ok, milestones, done, reason}]
   - IF ok == false → 返回 {ok=false, reason=规划失败}，结束
   - 批量落库：逐条 [!cmd_session.py plan-add {session_id} {index} "{unit}" {type} {target_page}] → 回填 step_id
   [!cmd_log.py PLANNING "规划完成" 里程碑数={len(milestones)} done={done} gap摘要={gap} 里程碑摘要={milestones unit 摘要}]

4. 循环（取里程碑→判类型→执行→判推进）：
   - unplanable → 标 issue，gap 空则收敛
   - final → 转步骤5
   - replan → 刷新认知（[#App].[!get_nav_map {app} > {ok, nav_map}]） + [#PlanService].[!plan] 重规划
   - 普通 → 按 milestone.unit 从 mode_explore capability 表选方法执行（explore_app/page/fun/popup，按里程碑选其一）
   - 异常 → [#ExceptionService].[!diagnose {device} {app} {step} {problem} {error} > {ok, cause, fix}] → IF 未解决 → [#ExceptionService].[!triage {device} {app} {step} {problem} > {issue_report}] 收敛
   [!cmd_log.py EXPLORE "里程碑开始" index={index} type={type} unit={unit}]
   [!cmd_log.py EXPLORE "里程碑完成" index={index} ok=true result={result 摘要}]
   IF ok == false → [!cmd_log.py DIAGNOSE-DECISION "里程碑失败" index={index} reason={reason} cause={cause}]

5. 结束（mode_explore convergence + final_action）：
   - verify_probes 独立里程碑：[#ExploreService].[!final_verify {device} {app} > {ok, achieved, verified_pages, conflicts, reason}]（gap 空时执行，探针互验）
   [!cmd_log.py PLANNING "收敛终验" achieved={achieved} verified_pages={verified_pages 摘要} conflicts={conflicts 摘要}]
   - [#ProcessService].[!record session unlock > {ok}]
   - 汇报（探索了哪些对象/发现哪些新元信息/哪些 broken）> {ok, reason}
   [!cmd_log.py EXPLORE "探索完成" 对象={对象数} 新元信息={新元信息数} broken={broken数} reason={reason}]

> 循环内每个里程碑标状态（[#ProcessService].[!record planstep update doing/completed/failed > {ok}]），issue 挂 planstep。
