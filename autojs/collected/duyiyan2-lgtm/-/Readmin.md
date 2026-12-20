# AutoJs6 微信 H5 答题项目实时 AI 复核工具

> 面向已获授权的测试、预发布验证和内部 QA 场景。工具只显示 AI 建议，不自动点击选项、不翻题、不提交答卷。

## 项目简介

本项目运行于 Android 端的 [AutoJs6](https://github.com/SuperMonster003/AutoJs6)，用于测试微信 H5 选择题页面的题目识别和 AI 复核流程。

脚本优先读取 Android 无障碍节点中的页面文字；如果微信 WebView 没有暴露文字，则回退到屏幕截图和 ML Kit OCR。成功解析题干与选项后，脚本调用 DeepSeek Chat Completions 接口，并通过悬浮窗显示建议选项、置信度和简短理由，由测试人员人工核对和选择。

当前版本：`6.0.0`

## 主要功能

- 无障碍文本优先、截图 OCR 回退的混合识别。
- 使用页面标识和 `1/5` 一类题号进度进行双重校验，减少误识别。
- DeepSeek Flash 非思考模式，缩短单题响应时间。
- 悬浮窗显示建议选项、答案文字、置信度和理由。
- 相同题目使用本地缓存，避免重复调用接口。
- 截图共享失效时自动恢复：连续失败 3 次后重新申请授权。
- 最多自动恢复 2 次，仍失败时明确提示并安全停止。
- API Key 仅在运行时输入并保存在内存中，不写入项目文件。
- 按手机“音量减”随时停止脚本。

## 使用边界

本仓库用于已获授权的测试环境、项目验收和 QA 验证。请勿将其用于未经授权的正式考试、公开竞赛或规避平台规则。

AI 输出属于测试建议，可能受 OCR 错误、题目歧义、模型知识和网络状态影响，不能视为官方答案。高风险或低置信度结果应由人工复核。

## 工作流程

```mermaid
flowchart TD
    A[微信 H5 测试题页面] --> B{"无障碍文字可解析?"}
    B -->|是| C[提取题干、选项和题号]
    B -->|否| D[申请屏幕共享并截图 OCR]
    D --> E{"截图是否成功?"}
    E -->|否，连续 3 次| F[重新申请截图授权]
    F -->|恢复成功| D
    F -->|两次恢复失败| G[提示并安全停止]
    E -->|是| C
    C --> H{页面标识和题号校验}
    H -->|通过| I[调用 DeepSeek]
    H -->|未通过| A
    I --> J[悬浮窗显示 AI 建议]
    J --> K[测试人员人工选择]
```

## 环境要求

- Android 手机。
- AutoJs6 `6.7.0` 或更高版本。
- AutoJs6 无障碍、悬浮窗和屏幕截图权限。
- 可访问 DeepSeek API 的网络。
- 一个有效且未泄露的 DeepSeek API Key。
- 微信 H5 选择题测试页面。

## 项目结构

```text
wechat-quiz-live-v6-fixed/
├── project.json                  # AutoJs6 项目入口和版本信息
├── ai-live-suggest-v6-fixed.js   # 主程序
├── capture-parser.js             # 题干、选项和题号解析器
├── config.json                   # 页面识别与扫描参数
├── ai-config.json                # DeepSeek 接口和模型参数
└── README.md                     # 项目说明
```

运行后可能生成以下诊断或缓存文件：

```text
live-suggest-results.json       # 已复核题目的本地缓存
last-screen-ocr.txt             # 最近一次屏幕/OCR文字
last-accessibility-text.txt     # 最近一次无障碍文字
last-capture-error.txt          # 最近一次截图异常
live-suggest-error.txt          # 主程序异常
```

这些运行时文件不应提交到公开仓库。

## 安装

1. 从 AutoJs6 官方仓库安装适合手机的版本。
2. 将整个 `wechat-quiz-live-v6-fixed` 文件夹复制到手机：

   ```text
   /storage/emulated/0/Scripts/
   ```

3. 打开 AutoJs6，在“文件”页面刷新列表。
4. 找到 `wechat-quiz-live-v6-fixed` 项目。

## 权限设置

在手机系统设置中为 AutoJs6 开启：

- 无障碍服务。
- 显示悬浮窗/显示在其他应用上层。
- 屏幕截图或屏幕共享权限。
- 后台运行权限。
- 电池策略“不限制”。

部分 HyperOS/MIUI 设备会在后台撤销屏幕共享。建议在最近任务中锁定 AutoJs6，并避免同时运行其他录屏、投屏或屏幕共享程序。

## 运行

1. 点击项目卡片顶部的三角形运行按钮。
2. 输入新生成的 DeepSeek API Key。Key 只用于本次运行。
3. 在系统截图授权弹窗中选择“整个屏幕”和“立即开始”。
4. 在约 2.5 秒内切换到微信测试题页面。
5. 确认悬浮窗标题为“AI 修复版 V6”。
6. 等待悬浮窗显示建议答案，由测试人员人工核对和选择。
7. 切换到下一题后，脚本会自动重新识别。
8. 按“音量减”停止脚本。

如果运行中截图权限失效，V6 会在连续失败 3 次后重新弹出授权请求。再次选择“整个屏幕”和“立即开始”即可继续。

## 配置说明

### `config.json`

| 字段 | 默认值 | 说明 |
| --- | --- | --- |
| `pageMarker` | `2026年福建` | 测试页面中稳定出现的标题片段 |
| `ocrMode` | `mlkit` | AutoJs6 OCR 模式 |
| `startupDelayMs` | `2500` | 启动后切换到微信的等待时间，单位毫秒 |
| `scanIntervalMs` | `500` | 页面扫描间隔，单位毫秒 |
| `requireProgress` | `true` | 是否必须识别到 `1/5` 一类题号 |
| `maxReviewedQuestions` | `500` | 单次运行最多缓存的题目数 |

测试其他页面时，应把 `pageMarker` 改为该测试页特有且稳定的一小段文字。不要使用过短或通用的词语。

### `ai-config.json`

| 字段 | 默认值 | 说明 |
| --- | --- | --- |
| `baseUrl` | `https://api.deepseek.com/chat/completions` | DeepSeek Chat Completions 地址 |
| `model` | `deepseek-v4-flash` | 当前项目使用的快速模型 |
| `thinking` | `false` | 关闭深度思考以减少延迟 |
| `maxTokens` | `180` | 限制响应长度 |
| `temperature` | `0` | 降低随机性 |

模型名称和接口能力可能变化。发布或部署前请以 [DeepSeek 官方 API 文档](https://api-docs.deepseek.com/) 为准，并根据账号可用模型更新配置。

## 版本演进

| 版本 | 主要变化 |
| --- | --- |
| V3 | 增加实时悬浮窗，只显示 AI 建议并由人工选择 |
| V4 | 使用 Flash 非思考模式，缩短扫描间隔和输出长度 |
| V5 | 增加无障碍文字优先、截图 OCR 回退的混合识别 |
| V6 | 修复截图权限失效后无限重试的问题，加入自动重新授权、次数上限和安全停止 |

## 常见问题

### 没有悬浮窗

在系统设置中允许 AutoJs6“显示在其他应用上层”，然后重新运行项目。

### 显示“未检测到指定测试页面”

- 确认测试页标题与 `config.json` 的 `pageMarker` 匹配。
- 确保页面标题、题目、选项和题号同时可见。
- 查看 `last-accessibility-text.txt` 和 `last-screen-ocr.txt`。

### 显示“正在识别题目和选项”

- 保持页面静止。
- 确保至少两个选项和 `1/5` 一类题号可见。
- 检查 OCR 是否把选项字母或题号识别错误。

### 显示“截图授权已失效”

在重新出现的系统弹窗中选择“整个屏幕”和“立即开始”。如果仍然失败：

1. 停止其他录屏或投屏应用。
2. 将 AutoJs6 电池策略设置为“不限制”。
3. 强制停止并重新打开 AutoJs6。
4. 必要时重启手机。

### DeepSeek 请求失败

- `401/403`：Key 无效、已撤销或权限不足。
- `404`：配置的模型或接口不可用。
- `429`：请求过快、额度不足或触发限流。
- 网络错误：检查移动网络、代理和 DNS。

不要在 Issue、截图、日志或提交记录中公开 API Key。

## 安全说明

- 项目不会把 API Key 写入文件。
- 不要把 Key 写进 `ai-config.json`、脚本或 Git 提交记录。
- 一旦 Key 出现在聊天、截图或公开日志中，应立即撤销并重新生成。
- 发布仓库前检查历史提交，确保不存在密钥。
- 建议使用单独的测试账号和限额 Key。

建议在仓库中加入以下 `.gitignore`：

```gitignore
live-suggest-results.json
last-screen-ocr.txt
last-accessibility-text.txt
last-capture-error.txt
live-suggest-error.txt
deepseek-secret.txt
*.png
*.log
```

## 发布前检查

- [ ] 仓库中没有 API Key、Token、手机号或内部地址。
- [ ] `pageMarker` 已改为测试环境标识。
- [ ] 已确认 AutoJs6 和 Android 版本兼容。
- [ ] 已在授权测试页面验证无障碍、OCR、接口和悬浮窗。
- [ ] 已确认脚本不包含点击、滑动、翻题或提交操作。
- [ ] 已加入 `.gitignore`。
- [ ] 已选择适合项目的开源许可证并添加 `LICENSE`。

## 免责声明

本项目按“现状”提供，仅用于授权测试和技术研究。维护者不保证 OCR 或 AI 建议的准确性，也不对未经授权使用、平台规则违反、账户损失、接口费用或其他后果负责。
