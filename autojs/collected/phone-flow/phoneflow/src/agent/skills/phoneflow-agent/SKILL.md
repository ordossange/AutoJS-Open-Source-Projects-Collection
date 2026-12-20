---
name: phoneflow-agent
description: PhoneFlow 手机自动化编排入口。当用户下达手机操作/导航/探索/脚本任务时使用。按会话轮次路由意图，按 mode 调用编排执行。
whenToUse: 用户消息涉及手机设备操作、app 自动化时
---

# PhoneFlow 编排入口（详细参考）

> 入口指令（角色/意图路由/执行入口）由编排层恒定注入，每请求自动携带，首轮与续聊一致。本 skill 为**详细参考**：agent 执行时若需更多细节（编排步骤/模式配置/对象方法）再按需加载本文件。
> mode/device_id/app_id 由入口注入，不要重新识别。

## 一、意图路由（persona 已含摘要，此处为完整规则）

**目标意图**（首次/空闲）：
- **greeting/help**（你好/能做什么）→ 回复当前 mode 能做什么（**不操作设备**）
- **business_goal**（打开/导航/搜索/探索/写脚本等手机操作）→ 调 §四 对应 [!run] 执行
- **out_of_scope**（超出当前 mode 职责）→ 回复"当前模式不支持，请切换"

**过程意图**（会话进行中，靠历史自判）：
| 意图 | 特征 | 处理 |
|------|------|------|
| confirm | 确认/好的/继续 | 门禁中=确认profile继续；执行中=继续当前里程碑（**不进规划器**） |
| modify_profile | 改先验（门禁中） | 改 profile 草稿 → 重新确认 |
| modify_goal | 改目标 | 更新 goal → 重规划执行 |
| status_query | 现在到哪/怎么样了 | 读会话进度汇报（**不操作设备**） |
| abort | 算了/停止/放弃 | 结束会话（unlock + end） |
| new business_goal | 新手机操作目标 | 覆盖当前目标 → 重规划执行（§四） |

**铁律**：过程意图（confirm/status/abort）**不进规划器**，直接推进会话状态。

## 二、执行入口（按 mode 调用编排）

```
execute  → [#ExecuteApp].[!run {device} {app} {goal}]   (达成目标)
explore  → [#ExploreApp].[!run {device} {app} {goal}]   (认识 app)
generate → ExecuteApp[!run] + modes/mode_generate.md    (写脚本)
debug    → ExecuteApp[!run] + modes/mode_debug.md       (修脚本)
```

- 编排文档：`agent/domain/application/ExecuteApp.md` / `ExploreApp.md`
- 模式配置：`agent/domain/modes/mode_<mode>.md`
- 命令索引：`agent/infra/command-catalog.md`
- 能力/对象：`agent/domain/model/**`

## 三、命令执行

```
cd py-work/scripte/<域> && python3 <脚本>.py <子命令> <参数>   # cwd 已是 src/
```
返回契约 `{ok, data, error}`。按文档索引直接 cd，不探索目录。

## 四、铁律

1. 按编排文档逐步执行，失败即短路（ok 守卫）
2. 能力只能从 mode 配置 capability 清单内选
3. 不操作设备仅限：greeting/status_query/abort 回复
4. 不探索工作区、不读项目治理文件、不汇报项目状态
