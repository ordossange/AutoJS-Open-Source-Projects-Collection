# PlanStep 对象能力定义（里程碑）

## 类声明
[#PlanStep]

## 键与聚合
- 键: `step_id` (session_plan_step 主键)
- 角色: **L1 里程碑(与 PlanService.plan 产出对应)**
- 生命周期: 预知骨架(规划器先建好,执行时展开 StepAction)

## 实例方法
| 方法 | 说明 | 实现 |
|------|------|------|
| [!add_plan_step] | 加里程碑(经 Session) | [!cmd_session.py plan-add] |
| [!list_plan_steps] | 查里程碑(规划器批量预建后查询) | [!cmd_session.py plan-list] |
| [!update] | 标状态 | [!cmd_session.py plan-update] |

### [!add_plan_step] 加里程碑
[@Session:s1].[!add_plan_step index=1 desc="建app认知" type=app_explore target_page=] → {step_id}
**执行序列**:
```
[!cmd_session.py plan-add {session_id} {index} "{description}" {type} {target_page} [status]] → {plan_id}
```

### [!list_plan_steps] 查里程碑
[@Session:s1].[!list_plan_steps] → 查里程碑(规划器批量预建后查询)
**执行序列**:
```
[!cmd_session.py plan-list {session_id}]   → [{id, step_index, type, description, target_page, status, deps}]
```

### [!update] 标状态
[@PlanStep:1].[!update '{"status":"doing/completed/failed"}'] → 标状态
**执行序列**:
```
[!cmd_session.py plan-update {plan_id} '{json}']   → UPDATE session_plan_step 状态/字段
```
