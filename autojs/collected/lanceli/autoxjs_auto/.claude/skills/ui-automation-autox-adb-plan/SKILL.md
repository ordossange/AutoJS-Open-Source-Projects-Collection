---
name: ui-automation-autox-adb-plan
description: 使用 AutoX.js + ADB 进行 Android UI 自动化探索，必须先做 ADB 快照探索与临时脚本验证，再沉淀结构化 Markdown 实施计划（不是直接写完整脚本）。
allowed-tools: Bash(adb:*), Bash(node:*), Bash(python:*)
---

# UI 自动化探索与 AutoX.js 实施计划（AutoX.js + ADB）

## 目标

用 **ADB + uiautomator dump + AutoX.js** 走通页面操作、观察控件结构、梳理用户流程，把「脚本会怎么走」写清楚，产出一份 **Markdown 实施计划**，用于后续 **编写 AutoX.js 自动化脚本**。  
**不是**以测试验收为目的；语言用「自动化场景 / 流程 / 断言点 / 失败兜底」，避免测试管理术语。

## 强制工作方式（必须遵守）

1. **先探索，后实现**：先用 ADB 抓当前页面 XML 快照并分析元素和日志分析，禁止一上来写完整业务脚本。
2. **先临时脚本验证定位**：每个关键动作先写最小临时脚本（一次只做 1~2 个动作）验证可点击/可输入/可跳转。
3. **验证后再推进下一步**：临时脚本动作执行后，立即重新 dump 页面确认状态变化，再继续下一动作。
4. **最后才沉淀计划**：全部关键节点探索完成后，才输出 plan（若用户要求不写 plan，则只保留探索记录和临时脚本）。

> 反例（禁止）：直接产出一个“打开 App -> 全流程执行 -> 数据落盘”的完整脚本并宣称可用。

## 前置条件

- 已安装并可用：`adb`（`adb devices` 可识别目标设备）。
- 手机端已安装 AutoX.js/Auto.js，且可手动运行本地脚本。
- 项目建议目录：
  - `scripts/` 放自动化脚本
  - `dumps/` 放 `uiautomator` 导出的 XML
  - `assets/` 放模板图、配置等
  - **按 topic 分目录（强制）**：`dumps/<topic>/`、`scripts/tmp/<topic>/`、`exports/<topic>/`，禁止不同 topic 的快照/临时脚本/导出物混放在根目录

## ADB 探索能力（对应 Playwright snapshot）

| 场景 | 做法 |
|------|------|
| 获取当前页面结构快照 | `adb shell uiautomator dump /sdcard/window_dump.xml && adb pull /sdcard/window_dump.xml ./dumps/<topic>/window_dump.xml` |
| 需要持续探索时反复刷新 | 每次点击/输入/页面跳转后重新执行 dump+pull，避免用过期结构做定位 |
| **脚本执行时查看日志** | AutoX.js 中 `console.log` / `log()` 会写入 `logcat` 标签 **`GlobalConsole`**。执行临时脚本或真机跑脚本时，在 PC 另开终端运行：`adb logcat -s GlobalConsole:D`（`-s` 按标签过滤，`:D` 为 Debug 及以上）。与 `uiautomator dump` 配合：先看日志确认步骤是否执行、再 dump 验页面。详见项目根目录 `AGENTS.md`。 |
| 辅助观察当前前台 Activity | `adb shell dumpsys activity top`（用于确认是否进到目标页） |
| 视觉对照（可选） | 必要时 `adb exec-out screencap -p > ./dumps/screen.png`，默认优先 XML，不依赖截图 |

> 约束：`uiautomator dump` 就是这里的「结构快照」。探索阶段的每一步都应基于最新 XML，而不是记忆或旧层级。并且快照必须落到当前 topic 目录（`dumps/<topic>/`）。

## 探索循环（与模型多轮调用对应）

1. **进入页面**：手动操作或通过 AutoX.js/ADB 拉起目标 App 页面。
2. **抓结构**：执行一次 `uiautomator dump + pull`，得到最新 `dumps/<topic>/window_dump.xml`。
3. **看控件**：从 XML 提取可稳定定位的信息：`resource-id`、`content-desc`、`text`、`class`、`bounds`。
4. **写临时脚本验证**：创建临时脚本（如 `scripts/tmp/<topic>/tmp_step_xxx.js`），只验证当前动作的定位与执行结果，不追求全流程。
5. **执行动作**：优先用 AutoX.js 选择器（**层级限定 + className（含 clickable、bounds 等收窄）> desc > text > id（除非万不得已不使用）**）做点击/输入/滚动。
6. **看日志（与执行同步）**：跑临时脚本或 `am start` 拉起脚本时，用 `adb logcat -s GlobalConsole:D` 观察 `log()` / `console.log` 输出，确认分支与失败原因，再对照界面。
7. **页面变化后重抓**：任何导航、弹窗、列表刷新后，必须重新 dump 再继续。
8. **重复覆盖**：覆盖主流程、关键分支、常见异常（弹窗、空态、权限拒绝、网络失败等）。
9. **截图策略**：除非 XML 无法表达的纯视觉问题，否则不默认截图。

## 可点击性探索规则（新增，强制）

在很多 App（尤其小红书）里，`text/desc` 所在节点本身经常是 `clickable=false`，真正可点击的是其上层容器。

1. **不要默认点文本节点本身**：先检查目标节点是否 `clickable=true`。  
2. **逐级向上回溯可点击祖先**：若目标节点不可点，按“父级 -> 父级的父级 -> 更高祖先”逐级回溯，直到找到第一个 `clickable=true` 的节点并点击。  
3. **记录层级链路**：在探索记录里明确写出“命中节点 + 实际点击节点”的层级关系，避免后续脚本误点。  
4. **每次命中后立即重 dump**：确认点击是否生效（页面变化、弹层出现、Activity 变化）。  
5. **兜底策略**：若祖先链都不可点，再尝试同级可点击容器（常见 `FrameLayout/ViewGroup`），最后才考虑坐标点击。  

> 小红书实测示例：分享菜单中 `text="保存"` 的 `TextView` 为 `clickable=false`，其父级 `ViewGroup` 也可能 `clickable=false`，而父级的父级 `FrameLayout` 为 `clickable=true`，应点击该 `FrameLayout`。

可链式示例：

`adb shell uiautomator dump /sdcard/window_dump.xml && adb pull /sdcard/window_dump.xml ./dumps/window_dump.xml`
`adb shell uiautomator dump /sdcard/window_dump.xml && adb pull /sdcard/window_dump.xml ./dumps/<topic>/window_dump.xml`

临时脚本示例（验证“打开小红书后点击首页第一条笔记”）：

```javascript
"use strict";
app.launchPackage("com.xingin.xhs");
sleep(3000);
// 仅验证一次点击，不做后续流程
const card = className("android.view.ViewGroup").clickable(true).findOne(5000);
if (card) {
  card.click();
  log("tmp verify: clicked first clickable card");
} else {
  log("tmp verify: card not found");
}
```

验证闭环示例：

1) 打开小红书到首页 -> dump  
2) PC 侧先开 `adb logcat -s GlobalConsole:D`（或运行脚本后立刻看最近日志），再写并运行 `tmp_step_open_note.js` 只做“点首条笔记”，从 `GlobalConsole` 确认 `log` 分支  
3) 再次 dump，对比是否进入笔记详情页（文本/按钮/Activity 变化）  
4) 通过后再写下一个临时步骤（如点展开全文）

## 产出物

- 按固定结构写入仓库文件，例如：`scripts/plans/<topic>.plan.md`。
- 本 topic 相关探索文件统一放在：
  - `dumps/<topic>/`（UI 快照）
  - `scripts/tmp/<topic>/`（临时验证脚本）
  - `exports/<topic>/`（导出文本/中间结果）
- 每个场景至少包含：
  - **步骤序列**（从入口到完成态）
  - **建议定位策略**（首选选择器 + 备选选择器）
  - **等待建议**（超时、重试、轮询条件）
  - **完成态断言点**（页面元素、状态文案、业务结果）
  - **失败兜底**（返回、重试、刷新、跳过、告警）
- 若流程涉及多页面跳转，补充每个节点对应的 Activity/页面标识（若可获取）。

如果用户明确要求“先不写 plan 文件”，则本轮只产出：

- `dumps/<topic>/` 下按步骤保存的快照（可覆盖或分文件名保存）
- `scripts/tmp/<topic>/` 下临时验证脚本（`tmp_step_*.js`）
- `exports/<topic>/` 下导出产物（若有）
- 对每一步“定位依据 + 验证结果 + 下一步动作”的简要说明

## 给下游 AutoX.js 实现的提示

- 选择器优先级建议：**层级 + className（及 clickable、bounds 等组合收窄）> desc > text > id（除非万不得已不使用）**；`resource-id` 易随版本变化，默认不作为首选；避免硬编码绝对坐标。
- 点击动作建议：优先封装“**从命中文本节点向上查找最近 clickable 祖先并点击**”的通用函数，避免直接 `.click()` 在 `TextView` 上失效。
- 每个关键动作都要有超时与失败分支，避免无限等待。
- 常用模板：
  - `waitFor` + 超时
  - `findOne` 失败重试
  - 可恢复性返回（back/重进页面）
- 探索阶段只允许最小临时脚本；未完成 ADB 探索前，不要合并为完整脚本。
- 全流程实现阶段再抽离公共方法到 `scripts/modules/`，避免单文件失控。
- 日志写「关键步骤 + 关键选择器 + 结果」，避免噪音日志；真机执行时用 `adb logcat -s GlobalConsole:D` 查看（见 `AGENTS.md`）。
- 敏感信息（账号、token、cookie）不写死在脚本中，不提交到 Git。
