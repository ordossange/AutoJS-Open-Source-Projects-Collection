# 过程记录服务（ProcessService）

## 类声明
[#ProcessService]

## 键与聚合
- 键: 无（服务能力聚合）
- 角色: 过程记录服务——支撑业务执行过程的增改查记录，埋在编排流程中被调用
- 承载: session / mission / planstep / stepaction / issue 的过程记录操作

> 定位：过程记录服务。哪里需要记录执行过程（建会话/加使命/标里程碑/记操作/记 issue）就被调用，内部可能调多个 process 对象。**不参与业务决策**，只支撑"做过的过程"落库。具体命令落在各 process 对象方法里（model/object 下 Session/Mission/PlanStep/StepAction/Issue），本类按需转发。

## 方法

### [!record] 过程记录入口（按需聚合）
[#ProcessService].[!record {process} {op} {payload}] > {ok}
- ok=底层记录操作成功（如 session lock 失败 → ok=false，供核心链路短路返回）
- 辅助记录（planstep 状态等）失败仅告警不中断，调用方可不判 ok

按编排流程需要，转发到各 process 对象：

| 过程对象(model/object) | 记录操作 | 命令 |
|------|------|------|
| Session | create / end / lock / unlock | cmd_session.py / cmd_action.py |
| Mission | add_mission / update | cmd_session.py mission-* |
| PlanStep | add_plan_step / update(doing/completed/failed) | cmd_session.py plan-* |
| StepAction | add_action / update | cmd_session.py action-add / action-update |
| Issue | add_issue / update_issue | cmd_session.py issue-* |

> 先简单写：ProcessService 是过程记录的服务入口，编排过程中需要记录时就调，内部转发到对应 process 对象方法。后续按实际调用点细化。
