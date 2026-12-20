# Mission 对象能力定义（使命/目标）

## 类声明
[#Mission]

## 键与聚合
- 键: `mission_id` (session_mission 主键)
- 角色: 使命/目标(一次会话多使命)
- 生命周期: 目标载体
- 承载: 一个 Mission 分解为多个 PlanStep(里程碑)

## 实例方法
| 方法 | 说明 | 实现 |
|------|------|------|
| [!add_mission] | 加使命(经 Session) | [!cmd_session.py mission-add] |
| [!list_missions] | 查使命列表(经 Session) | [!cmd_session.py mission-list] |
| [!update] | 更新状态 | [!cmd_session.py mission-update] |
| [!diagnose] | 异常排查(受控诊断,解决→恢复) | [#ExceptionService].[!diagnose] |
| [!triage] | 异常收敛(记录issue,快速失败) | [#ExceptionService].[!triage] |

> **规划职责**：Mission 是过程对象（使命载体），**不做目标分解规划**。目标分解归 PlanService（统一规划引擎），见 `service/PlanService.md`。归属链：Session(会话) → Mission(目标) → **PlanService.plan 生成 PlanStep**(里程碑) → StepAction(操作)。

### [!add_mission] 加使命
[@Session:s1].[!add_mission type=探索/执行 goal="..."] → {mission_id}
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py mission-add {session_id} {mission_type} '{goal}']   → {mission_id}
```
> 实现入口: cmd_session.py mission-add。

### [!list_missions] 查使命列表
[@Session:s1].[!list_missions] → 查使命列表
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py mission-list {session_id}]   → [{id, session_id, mission_type, goal, status, created_at, updated_at}]
```
> 实现入口: cmd_session.py mission-list。

### [!update] 更新状态
[@Mission:m1].[!update '{"status":"..."}'] → 更新状态
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py mission-update {mission_id} '{json}']   → UPDATE session_mission 传入字段(status等)
```
> 实现入口: cmd_session.py mission-update。

### [!diagnose] 异常排查
[@Mission:{mission_id}].[!diagnose device={device} app={app} step={step_id} problem="{problem}" error={error}] → {ok, cause, fix}
**执行序列**（实现 = Exception.diagnose,保留为实现）:
```
1. [#ExceptionService].[!diagnose {device} {app} {step} {problem} {error} > {ok, cause, fix}]
     → 受控排查循环(S1收集现场→S2定位根因→S3方案→S4尝试[生成→执行→验证]→S5复盘反馈)
     IF ok == true → 解决,恢复流程; IF ok == false → 未解决,转 [!triage] 收敛
```
> **异常处理归属 Mission（2026-08-19）**：探索/执行重试仍失败 → Mission.[!diagnose] 排查（调 Exception.diagnose）→ 未解决 → Mission.[!triage] 收敛（调 Exception.triage）。异常处理仅此两环节。

### [!triage] 异常收敛
[@Mission:{mission_id}].[!triage device={device} app={app} step={step_id} problem="{problem}"] → {issue_report}
**执行序列**（实现 = Exception.triage,保留为实现）:
```
1. [#ExceptionService].[!triage {device} {app} {step} {problem} > {issue_report}]
     → 收集现场(probe_plane/screenshot/query_log) + 报告 issue, 快速失败, 人工介入
```
> 触发：Mission.[!diagnose] 排查失败后调用；不自行继续排查（只记录）。
