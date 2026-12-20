# autoxjs_auto AGENTS

## 项目概述

- 项目名称：`autoxjs_auto`
- 核心目标：探索并沉淀 **AutoX.js 脚本自动化开发流程**（以 Android UI 自动化为主）
- 当前阶段：轻量实验仓库，围绕「编写 AutoX.js 脚本 -> 手机端运行 -> 迭代调试」循环
- 基本原则：**自动化能力来自脚本本身**，ADB 只用于辅助连接、传输与排障

## 技术栈

| 类别 | 技术/工具 | 说明 |
|---|---|---|
| 核心运行时 | AutoX.js / Auto.js | 手机端脚本执行环境（主链路） |
| 脚本语言 | JavaScript | AutoX.js 脚本主语言 |
| 开发工具 | Auto.js-Autox.js-VSCodeExt (`1.110.0`) | 可选的编辑/下发工具，不是自动化核心 |
| 辅助连接 | ADB (`platform-tools`) | 仅用于设备连接、文件传输、UI dump、logcat 排障 |
| 调试方式 | 脚本日志 + 设备行为验证 | 以脚本执行结果为准 |

## 项目结构

当前仓库结构极简，建议按下述方式组织（逐步演进）：

```text
autoxjs_auto/
├── AGENTS.md                 # AI 协作规范（本文件）
├── scripts/                  # AutoX.js 脚本（建议新增）
│   ├── main.js
│   └── modules/
├── dumps/                    # adb 导出的 UI XML（建议新增）
│   └── window_dump.xml
└── assets/                   # 图片模板、配置等（建议新增）
```

## 高价值命令

### AutoX.js 脚本主流程

```bash
# 1) 把脚本推到手机（辅助）
adb push ./scripts/<task_name>.autox.js /sdcard/脚本/<task_name>.autox.js

# 2) 由 AutoX.js 运行脚本（核心）
adb shell am start \
 -n org.autojs.autoxjs.v7/org.autojs.autojs.external.open.RunIntentActivity \
 -a android.intent.action.VIEW \
 -d file:///sdcard/脚本/<task_name>.autox.js \
  -t application/x-javascript
```

说明：

- `<task_name>` 为通用占位符，按任务语义命名，例如 `login_flow`、`collect_data`、`send_message`
- 文档中的任何业务名（如打开某 App）都应视为示例，不作为固定任务约束

### ADB 辅助命令（非自动化核心）

```bash
adb start-server
adb devices
adb shell uiautomator dump /sdcard/window_dump.xml
adb pull /sdcard/window_dump.xml ./dumps/window_dump.xml
```

### 查看脚本日志（logcat）

AutoX.js 中 `console.log` 等输出会进入 Android `logcat`，标签为 **`GlobalConsole`**。在 PC 连接设备后可在终端过滤查看：

```bash
adb logcat -s GlobalConsole:D
```

- `-s`：仅显示指定标签（此处为 `GlobalConsole`）
- `:D`：该标签下 Debug 及以上级别

### 可选：插件/本地服务调用

- `9317` HTTP/WS 调用链仅作为可选工程化能力
- 默认优先直接运行 AutoX.js 脚本，不把 HTTP 调用当唯一入口

## 常见高频场景

### 1) 新增一个 UI 自动化脚本

1. 使用 `adb devices` 确认设备在线
2. 导出并拉取 UI 结构 XML 到 `dumps/`
3. 在 `scripts/` 编写 AutoX.js 脚本（优先使用稳定的控件选择器策略）
4. 在手机端运行脚本，观察日志与界面行为并迭代

### 2) 调试脚本定位失败

1. 重新抓取最新 `window_dump.xml`
2. 对比控件层级、`text/desc/id` 是否变化
3. 降低对绝对层级路径的依赖，增加兜底选择器
4. 直接重跑 AutoX.js 脚本做回归验证

### 3) 多设备执行验证

1. 确保各测试设备均可运行 AutoX.js
2. 在不同设备分别运行同一脚本
3. 对不同 ROM/分辨率分别记录差异与兼容处理

## 命名与实现约定（建议）

- 脚本文件名使用语义化英文：`feature_action.js`（如 `wechat_auto_reply.js`）
- 公共方法放入 `scripts/modules/`，避免单文件过长
- 选择器优先级建议：`id > desc > text > className + bounds`
- 每个关键步骤打印最小必要日志，避免海量噪音日志
- 引入重试与超时机制，避免无限等待

## Do Not 清单

- 不要在未确认设备连接时直接运行脚本
- 不要强依赖易变化的绝对坐标（除非无可替代）
- 不要将敏感信息（账号、token）硬编码在脚本中
- 不要把 ADB 命令当成自动化业务实现本身（ADB 只做辅助）
- 不要把插件/HTTP 服务当成唯一运行入口（脚本应可独立执行）

## Troubleshooting

- 右下角没有出现 ADB 追踪状态：
  - 先执行 `adb start-server`
  - 检查手机是否开启 USB 调试 / ADB 调试
- 运行命令无响应：
  - 优先检查 AutoX.js 是否已安装并可手动运行脚本
  - 检查脚本路径、脚本权限与语法错误
  - 再检查 ADB 连接与传输链路
- 脚本与当前界面不匹配：
  - 重新导出 `window_dump.xml`，确保页面状态一致

## 实战经验（通用）

- AutoX 运行时日志以 `GlobalConsole` 为准，建议全程配合 `adb logcat -s GlobalConsole:D`。
- `adb shell am start -W ...` 在某些场景会阻塞等待，日常运行可不加 `-W`，用日志判断执行完成。
- `uiautomator dump` 在 MIUI 上出现主题相关报错栈不一定代表失败，需看是否成功产出 XML。
- UI 节点点击要优先判断 `clickable`；命中文本节点不可点时，应向上回溯可点击祖先再执行点击。
- 避免依赖固定长 `sleep`，推荐“短轮询 + 最大重试次数”的等待策略。
- 不同 ROM/机型中文件系统与媒体库可见性可能不一致：脚本侧看不到不代表文件不存在，必要时用 ADB 与 MediaStore 交叉验证。
- 涉及增量文件识别时，建议保存前后做快照差分，并对结果按稳定键（如 `path`/`contentUri`）去重。
- 文本提取避免“按第一个文本猜标题”，应基于页面结构（区域、节点类型、长度）做规则化提取。
- AutoX/Auto.js 部分引擎对 ES6 语法兼容不稳定：同函数内重复 `for` 使用相同 `const` 变量名可能触发“重新声明常量”，建议改用不同变量名或 `let`。

## 可选索引

- 插件目录：`/Users/lanceli/.cursor/extensions/aaroncheng.auto-js-vsce-fixed-1.110.0`
- 插件仓库：<https://github.com/kkevsekk1/Auto.js-VSCode-Extension>
- 小红书专项经验：`scripts/plans/xhs_save_original_and_body.notes.md`
