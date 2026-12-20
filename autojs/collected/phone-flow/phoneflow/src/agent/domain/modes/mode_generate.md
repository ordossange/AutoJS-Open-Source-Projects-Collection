# mode_generate 配置 — 脚本编写业务

## 一、基本信息

```yaml
id: generate
label: 脚本编写业务（生成脚本）
目标语义: 用户说"帮我写个脚本"时触发。边执行/探索边写代码，产出可发布脚本。
```

## 二、业务字段

### goal_parser（S1 目标建模）
```
输入: goal（如"帮我写个操作脚本"）
解析规则: 澄清目标 → 任务拆解（参照已有脚本 DEFAULT_TASKS 模式）
示例:
  goal="写个自动化脚本" → {目标App, 任务清单:[操作A, 操作B, ...], 触发条件, 目标设备}
产出: {脚本目标, 任务清单, 目标设备}
```

### expect_source（S2 期望认知来源）
```
type: 目标 App 的认知集（假设元信息已探索好，不重新设备探索）
口径: 查 L2 fun → 确定操作 + probe → 生成代码块；认知不足时才现场补
输入: nav_map（认知存量）+ profile（语义指引）+ goal 拆解的任务清单
```

### convergence（S4 收敛判定）
```
done 判定: 全部任务代码块生成 + 测试验证通过（PROBE_RESULT 全 passed）
附加: 测试失败 → 分析修正 → 重测（循环）
```

### final_action（S5 收尾）
```
action: 发布流程——script-manager create 保存 → 询问是否建 job → job-manager publish
  产出: 脚本文件 + 业务说明 + job 状态 + 功能摘要 + 测试结果
```

## 三、capability（本模式可派发执行单元，规划器唯一选择面）

> S3 能力选择：gap → 查下表选单元。清单外能力不出现、不可选。

### 3.1 补认知（生产）类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| explore_fun | 建 fun（认知不足时现场补，探索即执行） | `[#Fun].[!create_fun device app page desc ref_element]`<br>例: `[#Fun].[!create_fun device=test0 app=高德地图 page=task_home desc="点签到按钮" ref_element=btn_签到]` | 任务所需操作无现成 fun | `{fun_id}`；验证通过即完成 |
| explore_page | 全量探索页（任务涉及页未探全时补） | `[#ExploreService].[!explore_page device app page]`<br>例: `[!explore_page test0 高德地图 task_home]` | 任务页未探全 | `{page_id, page_funs}` |

### 3.2 消费认知（执行）类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| funExecute | 执行预设 fun（测试验证用） | `[#ExecuteService].[!funExecute device fun_id owner]`<br>例: `[!funExecute test0 42 owner1]` | 验证任务代码块 | `{ok, data, error}`；ok=true 通过 |

### 3.3 脚本管理类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| script_create | 保存脚本（script-manager create） | `[!cmd_script.py create {app} {脚本名} {内容}]`<br>例: `[!cmd_script.py create 高德地图 签到脚本 '{代码内容}']` | 生成完成 | `{script_id}` |
| script_publish | 发布为 job（job-manager publish） | `[!cmd_job.py publish {脚本名} --app {app}]`<br>例: `[!cmd_job.py publish 签到脚本 --app 高德地图]` | 测试通过后发布 | `{job_id}` |
| script_get_path | 读脚本路径（读已有脚本用） | `[!cmd_script.py get-path {脚本名}]`<br>例: `[!cmd_script.py get-path 签到脚本]` | 需读现有脚本 | `{path}` |

### 3.4 收尾类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| finalize_report | 汇报：脚本路径/说明/job 状态/功能摘要/测试结果 | `[#ExecuteService].[!finalize_report session_id]` | 发布完成 | `{ok, report}` |

## 四、执行编排（GenerateApp 如何用此配置）

```
[#GenerateApp].[!run {device} {app} {goal}]
  0. 预热: 读 INDEX.md + command-catalog.md + autojs-best-practices skill
  1. 澄清: 确认目标App/任务清单/触发条件/设备（对话式，mission_mode=generate）
  2. 规划: 载入 mode_generate 配置 → [!plan {mode_generate} {goal} {nav_map} {profile}]
     → 任务拆解确认 → milestones
  3. 循环: 逐个任务生成代码块（查 fun → 生成 action → 写脚本文件）
  4. 测试: script_create 保存 → funExecute/submit 验证 → PROBE_RESULT
  5. 发布: script_publish（可选建 job）→ finalize_report
```

## 五、测试用例（本模式）

| # | 场景 | 输入 | 预期里程碑 |
|---|------|------|-----------|
| G1 | 元信息齐全新脚本 | nav_map 含任务全部操作 | `[script_create] + 测试 + [script_publish]` |
| G2 | 认知不足现场补 | 任务缺某操作 fun | `[explore_fun] → 生成代码块` |
| G3 | 修改已有脚本 | 已有脚本 + 改动需求 | `[script_get_path] → 读改 → 测试` |
| G4 | 测试失败循环 | PROBE_RESULT 部分 failed | 分析修正 → 重测（≤N 次） |
