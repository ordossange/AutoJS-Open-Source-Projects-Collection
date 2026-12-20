# Session 对象能力定义（会话/生命周期）

## 类声明
[#Session]

## 键与聚合
- 键: `session_id` (session_record 主键)
- 角色: 会话根,管理整个生命周期
- 生命周期: 创建→执行→结束
- 承载: 归属 Session 的过程对象根(一次会话含多 Mission/PlanStep/StepAction/Issue)

## 类方法(静态)
### [!create] 创建会话
[#Session].[!create device=设备] → {session_id}
**执行序列**:
```
[!cmd_session.py create {device_id}]   → 返回 {session_id}(格式 {epoch}_{device})
```

## 实例方法
| 方法 | 说明 | 实现 |
|------|------|------|
| [!lock] | 锁设备(独占,会话开始,防并发) | [!cmd_action.py lock] |
| [!unlock] | 释放设备(会话结束) | [!cmd_action.py unlock] |
| [!read] | 查会话状态 | [!cmd_session.py read] |
| [!write] | 更新(状态/目标) | [!cmd_session.py write] |
| [!end] | 结束(会话) | [!cmd_session.py end] |

### [!lock] 锁设备
[@Session:s1].[!lock device intent timeout] → 锁设备(独占,会话开始,防并发)
**执行序列**:
```
[!cmd_action.py lock {device} dialogue session_{id} {intent} {timeout}]
   → 命令签名(5参,必填前4): device_id scene_type owner_id task_name [timeout_sec]
   → 必填参数: device_id=设备, scene_type=dialogue, owner_id=session_{id[-12:]}, task_name=intent
   → 例: [!cmd_action.py lock test0 dialogue session_1787805150_test0 "打开高德app"]
   → 成功 {gate_id} / 占用返回 {error:device_busy, by, owner, expires_at}
```

### [!unlock] 释放设备
[@Session:s1].[!unlock device] → 释放设备(会话结束)
**执行序列**:
```
[!cmd_action.py unlock {device} session_{id}]
   → 匹配 owner 解锁 / 无权解锁
```

### [!read] 查状态
[@Session:s1].[!read] → 查会话状态
**执行序列**:
```
[!cmd_session.py read {session_id}]   → 返回会话字段(device_id/status/goal/...)
```

### [!write] 更新
[@Session:s1].[!write '{"status":"..."}'] → 更新(状态/目标)
**执行序列**:
```
[!cmd_session.py write {session_id} '{json}']   → UPDATE session_record 传入字段
```

### [!end] 结束
[@Session:s1].[!end] → 结束(会话)
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py end {session_id}]   → UPDATE session_record SET status='ended'
```
> 实现入口: cmd_session.py end。

> **lock/unlock = 会话生命周期能力**(独占设备资源,防多任务并发)。归属 Session 对象,非游离基础设施。
> 归属链：Session(会话) → Mission(目标) → PlanService.plan 生成 PlanStep(里程碑) → StepAction(操作)。规划归 PlanService（见 service/PlanService.md）。
