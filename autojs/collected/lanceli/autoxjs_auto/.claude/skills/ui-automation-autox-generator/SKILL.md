---
name: ui-automation-autox-generator
description: 根据 Android UI 自动化计划，在 ADB 结构快照与最小 AutoX.js 验证的基础上，把步骤翻译成可执行的 AutoX.js 任务脚本（非测试）。用于将 Markdown 计划落地为 scripts 下的 runnable 脚本，或替代「未经验证控件就写全流程脚本」的做法。
allowed-tools: Bash(adb:*), Read, Edit, Search, Grep
---

# UI 自动化脚本生成器（ADB + AutoX.js → 可执行脚本）

## 定位

把「自动化计划 / 步骤文档」落成 **可执行的 AutoX.js UI 自动化脚本**（偏任务脚本/回归脚本），**不以测试为目的**：不要求 test runner、不过度强调断言；只在需要确保流程成功时加入少量关键校验（元素出现、文案匹配、Activity 变化等）。

本 skill 要求 **先用 ADB `uiautomator dump` 拿结构快照**，在 XML 中确认控件与文案；必要时用 **最小临时脚本** 在真机上点一步、再 dump 验证，然后把操作翻译成 **稳定 AutoX.js 选择器**（与 `ui-automation-autox-adb-plan` 的探索结论一致）。

## 输入与输出约定

- **输入**：一个 Markdown 自动化计划（推荐沿用 `scripts/plans/*.plan.md`，或团队约定的计划文件）。
- **输出（已确认）**：写入 `scripts/<fs-friendly-name>.js`（文件名语义化英文，如 `xhs_open_first_note.js`）。

脚本默认结构见 [references/script-template.js](references/script-template.js)。

## ADB 与探索工作流（生成前必做）

1. **设备就绪**：`adb devices` 能识别目标设备；手机端已安装可运行脚本的 AutoX.js/Auto.js。
2. **稳定到首页** 总是回到只执行一个实例，回到桌面，回到首页
3. **进入目标页面**：手动或通过脚本 `app.launchPackage(...)` 等到界面稳定。
4. **抓结构快照**（每一步大变更后都要重做）：

   ```bash
   adb shell uiautomator dump /sdcard/window_dump.xml && adb pull /sdcard/window_dump.xml ./dumps/window_dump.xml
   ```

5. **从 XML 读交互依据**：`resource-id`、`content-desc`、`text`、`class`、`bounds`；必要时 `adb shell dumpsys activity top` 辅助确认前台页面。
6. **关键步骤用最小脚本验证**（可选但推荐）：在 `scripts/tmp_step_*.js` 里只验证当前一步的定位与点击/输入，执行后再 dump，确认状态变化后再写正式脚本。
7. **脚本执行时查看日志**：AutoX.js 的 `console.log` / `log()` 输出在 `logcat` 标签 **`GlobalConsole`**。真机跑脚本时，在 PC 执行 `adb logcat -s GlobalConsole:D`（可与运行脚本并行开终端），用于确认步骤是否走到、失败分支与异常信息。完整说明见项目根目录 `AGENTS.md`。
8. **不要用过期快照**：列表滚动、弹窗、跳转后必须重新 dump，禁止凭记忆写选择器。

## 翻译规则（XML / 探索结论 → AutoX.js）

### 定位优先级（从稳到脆）

1. **层级 + `className`**：先依据 XML 中的父链或容器，用 `boundsInside` / `parent()` / 先 `findOne` 容器再在其子树内查找等方式限定范围，再组合 `className("…")`、`clickable(true)`、`drawingOrder` 等；必要时用 `bounds` 或相对位置收窄，避免裸 `className` 全局匹配。
2. `desc("…")`（`content-desc`）
3. `text("…")` / `textContains("…")`
4. **`id("…")`（`resource-id`）**：仅当以上均不可行、或计划/快照已证明该 id 长期稳定时使用；注意包名前缀；默认不因「有 id」就优先选 id。

避免：无容器收窄时单独依赖短/泛化的 `className`；依赖易变的长层级路径、纯 `nth` 无语义索引；在仍有结构语义可用时优先用 `id`。

### 常用 API 映射（示意）

- 点击：`selector.findOne(timeout).click()` 或 `click(x, y)` 仅作最后手段
- 输入：`setText()` / `InputType`（按 AutoX 版本与控件类型选用）
- 滚动：`scrollDown()` / `scrollUp()` / `gesture`（计划里应写明滚动策略）
- 等待：`findOne(ms)` 超时；`sleep(ms)` 仅用于短延迟，避免长固定 sleep 替代条件等待

### 等待与重试

脚本中优先：

- `findOne(超时)` + 失败分支（log + return / 重试 / `back()`）
- 轮询：小间隔短循环 + 最大次数，而不是无限 `while (true)`

不要把探索时「为了人工观察」的长 `sleep` 原样搬进最终脚本（除非确有必要且计划已注明）。

## 生成步骤（你必须按此顺序）

1. **读取计划**，选定一个场景（或一条主流程）作为本次生成目标。
2. **对每一步**：以最新 `dumps/window_dump.xml`（或当次 pull 的路径）为准，在快照中找到对应控件/文案；若找不到，先调整计划或回到探索（临时脚本 + 再 dump），**不要编造选择器**。
3. **产出 AutoX.js 脚本**：
   - 每个步骤前保留一行注释（引用计划步骤原文或步骤编号）
   - 代码使用稳定定位与显式超时/失败分支
   - 登录态、账号等用占位或环境约定说明，**不要写入密码或 token**
4. **写入 `scripts/*.js`**，并在脚本顶部写清：
   - 来源计划文件路径
   - 依赖的前置条件（如已安装 App、已登录、某权限已授予）
   - 建议运行方式（见项目 `AGENTS.md`：`adb push` + `am start` 或扩展下发）
   - 建议调试时配合：`adb logcat -s GlobalConsole:D` 查看脚本日志
5. **真机验证时**：除界面与 dump 外，用 `adb logcat -s GlobalConsole:D` 核对关键 `log` 是否与计划一致；若日志显示未进入预期分支，先修定位或等待策略，再合并为「完成」。

## 计划格式与上游 skill

若计划不含「建议定位策略 / 完成态断言点 / 失败兜底」，先使用 **`ui-automation-autox-adb-plan`** 做 ADB 探索并补齐计划，再按本 skill 生成正式脚本。

## 与「只做计划」skill 的分工

| Skill | 产出 |
|--------|------|
| `ui-automation-autox-adb-plan` | 探索、`dumps/`、`tmp_step_*.js`、**Markdown 计划** |
| `ui-automation-autox-generator`（本 skill） | 基于已验证的定位，**合并为 `scripts/` 下完整任务脚本** |
