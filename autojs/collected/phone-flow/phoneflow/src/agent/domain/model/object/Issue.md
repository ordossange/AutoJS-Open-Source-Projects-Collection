# Issue 对象能力定义（问题/异常复盘）

## 类声明
[#Issue]

## 键与聚合
- 键: `issue_id` (issue 表,_get_db 自动建)
- 角色: 问题/异常复盘
- 生命周期: 失败记录
- 承载: 挂在 PlanStep 下(记录该里程碑遇到的问题)

## 实例方法
| 方法 | 说明 | 实现 |
|------|------|------|
| [!add_issue] | 记录问题(经 PlanStep) | [!cmd_session.py issue-add] |
| [!list_issues] | 查问题(经 Session) | [!cmd_session.py issue-list] |
| [!get_issue] | 查单条问题 | [!cmd_session.py issue-get] |
| [!update_issue] | 更新状态/结论/建议 | [!cmd_session.py issue-update] |
| [!delete_issue] | 删除问题 | [!cmd_session.py issue-delete] |

### [!add_issue] 记录问题
[@PlanStep:1].[!add_issue '{"issue_type":"临时失败","problem":"...","tried":"...","conclusion":"...","doc_ref":"references/issues/..."}'] → {issue_id}
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py issue-add {session_id} {step_id} '{json}']   → {issue_id}
   json: {app_id, issue_type, problem, layer, ref, tried, conclusion, impact, suggestion, doc_ref}
```
> 实现入口: cmd_session.py issue-add（issue 表由 _get_db 自动建）。

### [!list_issues] 查问题
[@Session:s1].[!list_issues] → 查问题
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py issue-list {session_id}]   → [{id, step_id, session_id, issue_type, problem, tried, conclusion, doc_ref, status}]
```
> 实现入口: cmd_session.py issue-list。

### [!get_issue] 查单条问题
[@Issue:5].[!get_issue] → 单条问题详情
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py issue-get {issue_id}]   → {id, app_id, issue_type, problem, layer, ref, tried, conclusion, impact, suggestion, doc_ref, status}
```
> 实现入口: cmd_session.py issue-get。

### [!update_issue] 更新问题
[@Issue:5].[!update_issue '{"status":"closed","conclusion":"已解决"}'] → 更新状态/结论/建议
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py issue-update {issue_id} '{json}']   → 更新字段(status/conclusion/impact/suggestion 等)
```
> 实现入口: cmd_session.py issue-update。可更新: app_id/issue_type/problem/layer/ref/tried/conclusion/impact/suggestion/doc_ref/status/step_id/session_id。

### [!delete_issue] 删除问题
[@Issue:5].[!delete_issue] → 删除
> ⚠️ 已落地。**执行序列**:
```
[!cmd_session.py issue-delete {issue_id}]   → {ok, deleted}
```
> 实现入口: cmd_session.py issue-delete。

> **归属说明**：add_issue 归属 PlanStep（issue 挂在里程碑下，step_id=PlanStep 主键）；list_issues 归属 Session。异常收敛动作 triage 归属 Mission（见 mission.md [!triage]），本类只承载 issue 落库/查询。
