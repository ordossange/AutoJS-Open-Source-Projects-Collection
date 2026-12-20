# StepAction 对象能力定义（操作细节）

## 类声明
[#StepAction]

## 键与聚合
- 键: `action_id` (session_step_action 主键)
- 角色: **L2 操作细节(与每次操作对应)**
- 生命周期: 执行展开
- 承载: 一次操作挂 fun_id(业务操作) + action_id(设备命令实例)

## 实例方法
| 方法 | 说明 | 实现 |
|------|------|------|
| [!add_action] | 加操作(经 PlanStep) | [!cmd_session.py action-add] |
| [!list_actions] | 查操作(经 PlanStep) | [!cmd_session.py action-list] |
| [!update] | 更新(结果) | ⚠️ 待落地 |

### [!add_action] 加操作
[@PlanStep:1].[!add_action action="感知当前位置" type=algorithm target=recognize_page_l1（执行态）/recognize_page_l2（探索态）] → {action_id}
**执行序列**:
```
[!cmd_session.py action-add {session_id} {step_id} {action_type} {phase} '{content_json}' {cycle_index}] → {step_action_id}
```

### [!list_actions] 查操作
[@PlanStep:1].[!list_actions] → 查操作
**执行序列**:
```
[!cmd_session.py action-list {session_id}]   → [{id, step_id, cycle_index, phase, description, fun_id, action_id, content}]
```

### [!update] 更新结果
[@StepAction:a].[!update '{"status":"completed","output":"..."}'] → 更新(结果)
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py action-update {action_id} '{json}']
   → 列键(status/phase/description/...)直接UPDATE; 业务键(如output)并入 content JSON
```
> 实现入口: cmd_session.py action-update。

## fun_id vs action_id（关键区分）
| | fun_id | action_id |
|---|---|---|
| 是什么 | **业务操作的最小执行单元**(元信息 Fun) | 一次具体设备命令执行的ID |
| 代表 | "做什么"(点搜索栏,可复用) | "这次怎么执行"(脚本实例,不可复用) |
| 存哪 | meta_fun | device_logs/device_action |
| 复盘用 | 知道"执行的是哪个业务操作" | 关联到具体设备命令/探针结果 |

StepAction 挂两者：
[@PlanStep:1].[!add_action action="执行点路线" fun_id=32 action_id=xxx]
  fun_id=32     → 业务操作("点路线进路线规划页")
  action_id=xxx → 这次执行的设备命令实例(可查 device_logs 看探针/结果)
