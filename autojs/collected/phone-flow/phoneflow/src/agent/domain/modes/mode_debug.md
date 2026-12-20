# mode_debug 配置 — 脚本调试业务

## 一、基本信息

```yaml
id: debug
label: 脚本调试业务（修复/增量修改脚本）
目标语义: 用户说"脚本出问题了"时触发。用户主导驱动，AI 只执行和验证，产出修复版脚本。
```

## 二、业务字段

### goal_parser（S1 目标建模）
```
输入: goal（如"签到脚本今天没跑完"）
解析规则: 澄清问题 → 定位目标脚本 + 问题现象 + 起始时间
示例:
  goal="签到脚本点不了播放" → {目标脚本: 签到脚本, 现象: 点不了播放, 复现步骤}
产出: {目标脚本, 问题描述, 复现步骤}
```

### expect_source（S2 期望认知来源）
```
type: 目标脚本对应的认知集 + 脚本现有代码
口径: 复现问题 → 读脚本（script-manager get-path）→ 单步提交定位失败步骤
      根因三类: 脚本逻辑错 / 元信息过期(probe失效) / 设备特性
输入: nav_map（认知存量）+ 脚本内容 + 用户反馈
```

### convergence（S4 收敛判定）
```
done 判定: 用户确认问题已修复（用户主导，AI 不自判完成）
附加: 修复涉及多处 → 逐个改逐个测；修复导致新问题 → 回退重新分析
```

### final_action（S5 收尾）
```
action: 发布流程——确认后删除 _debug.js、改动同步原文件、script-manager update、job-manager publish
  产出: 修复了什么 + 改了哪些文件 + 测试结果 + job 状态
```

## 三、capability（本模式可派发执行单元，规划器唯一选择面）

> S3 能力选择：gap → 查下表选单元。清单外能力不出现、不可选。

### 3.1 感知/诊断类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| perceive | 查看当前设备状态/页面 | `[!cmd_action.py perceive {device}]`<br>例: `[!cmd_action.py perceive test0]` | 复现问题需看现场 | `{ok, uixml, ...}` |
| judge | 通用 XML 判定（是否在目标页等） | `[#Judgment].[!judge device judge_condition background]`<br>例: `[!judge test0 "是否在签到页" "..."]` | 判断当前状态 | `{ok, matched, reason}` |
| vision_verify | 视觉复核（XML 判定结果的二次复查） | `[#Judgment].[!vision_verify device judge_question xml_judgment]`<br>例: `[!vision_verify test0 "按钮可点吗" "{...}"]` | 需视觉确认 | `{match, vision_answer}` |

### 3.2 消费认知（执行）类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| funExecute | 执行预设 fun（单步复现/验证） | `[#ExecuteService].[!funExecute device fun_id owner]`<br>例: `[!funExecute test0 42 owner1]` | 单步提交相关任务 | `{ok, data, error}`；ok=true 通过 |

### 3.3 脚本管理类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| script_get_path | 读脚本路径 | `[!cmd_script.py get-path {脚本名}]`<br>例: `[!cmd_script.py get-path 签到脚本]` | 定位脚本 | `{path}` |
| script_update | 更新脚本元数据 | `[!cmd_script.py update {脚本名} {内容}]`<br>例: `[!cmd_script.py update 签到脚本 '{修复后代码}']` | 修复完成后同步 | `{ok}` |
| script_publish | 发布修复（job-manager publish） | `[!cmd_job.py publish {脚本名} --app {app}]`<br>例: `[!cmd_job.py publish 签到脚本 --app 高德地图]` | 修复发布 | `{job_id}` |

### 3.4 收尾类

| 能力 | 作用（做什么） | 调用签名 + 实例 | 触发缺口 | 产出 / 完成判定 |
|------|--------------|----------------|---------|----------------|
| finalize_report | 汇报：修复了什么/改了哪些文件/测试结果/job 状态 | `[#ExecuteService].[!finalize_report session_id]` | 发布完成 | `{ok, report}` |

## 四、执行编排（DebugApp 如何用此配置）

```
[#DebugApp].[!run {device} {app} {goal}]
  0. 预热: 读 INDEX.md + command-catalog.md + autojs-best-practices
  1. 澄清: 哪个脚本/什么现象/何时开始（对话式，mission_mode=debug）
  2. 复现: script_get_path 读脚本 → perceive/funExecute 单步复现 → 定位失败步骤
  3. 出方案: 分析根因（脚本逻辑/元信息过期/设备特性）→ 用户确认
  4. 修改: 复制 {脚本}_debug.js → 精准修改 → 逐个改逐个测
  5. 测试: funExecute 单步 → CHECKPOINT/PROBE_RESULT → 用户确认修复
  6. 发布: 确认后同步原文件 → script_update → script_publish → finalize_report
```

## 五、测试用例（本模式）

| # | 场景 | 输入 | 预期里程碑 |
|---|------|------|-----------|
| D1 | 定位问题 | "脚本没跑完" | `[script_get_path] → 复现 → 定位失败步骤` |
| D2 | 脚本逻辑错 | 等待时间不够 | 修 _debug.js → 重测 → 通过 |
| D3 | 元信息过期 | probe 失效 | perceive → judge/vision → 更新元信息 → 重测 |
| D4 | 设备特性 | 荣耀兼容性 | perceive → 记录 → 用户确认 |
| D5 | 修复后发布 | 用户确认 | script_update → script_publish |
