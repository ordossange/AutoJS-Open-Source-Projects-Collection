# 免费通道实测报告

实测时间：2026-12-06 16:20 (GMT+8)
方法：不填任何 API Key，直接打 `GET {base}/models` 与 `POST {base}/chat/completions`，单次超时 12s。
脚本：`node tools/probe.js --chat`（原始结果见 `tools/probe-result.json`）

## 结论先说

| 能力 | 结果 |
| --- | --- |
| **完全不填 Key 就能答题** | 只有 **Pollinations** 一家 |
| 不填 Key 只能列模型、对话要 Key | 魔搭 ModelScope、NVIDIA NIM、OpenRouter |
| 全部要 Key | 其余 16 家 |
| 域名根本不存在 | 妙悟 AI（4 个候选域名全部解析失败） |

## 逐家结果

| 通道 | 匿名列模型 | 匿名对话 | 说明 |
| --- | --- | --- | --- |
| **Pollinations** | ✓（走根路径 `/models`） | **✓ 可答题** | `https://text.pollinations.ai/openai`，模型 `openai`（实际后端 gpt-6-luna）；**匿名限速 45 秒/次** |
| 魔搭 ModelScope | ✓ 398ms | ✗ 401 | 模型列表公开，推理要 token |
| NVIDIA NIM | ✓ 566ms | ✗ 410 | 列表公开，推理要 key |
| OpenRouter | ✓ 5.3s | ✗ 401 | 列表公开，`:free` 模型仍需 key（注册免费） |
| 百度千帆 | ✗ 429 | ✗ 401 | 连列表都被限流 |
| 智谱 GLM | ✗ 401 | ✗ 401 | 缺 Authorization |
| 硅基流动 | ✗ 401 | ✗ 401 | Token invalid |
| 讯飞星火 | ✗ 401 | ✗ 401 | Unauthorized |
| 阿里百炼 | ✗ 401 | ✗ 401 | 未提供 API key |
| DeepSeek | ✗ 401 | ✗ 401 | Authentication Fails |
| 火山方舟 | ✗ 401 | ✗ 401 | 缺 AK/SK |
| Kimi | ✗ 401 | ✗ 401 | Incorrect API key |
| 商汤日日新 | ✗ 404 | ✗ 401 | 兼容路径不存在 |
| 腾讯混元 | ✗ 401 | ✗ 401 | 空 key |
| MiniMax | ✗ 401 | ✗ 401 | login fail |
| Groq | ✗ 403 | ✗ 403 | Forbidden |
| Cerebras | ✗ 403 | ✗ 403 | error 1009 |
| GitHub Models | ✗ DNS | ✗ DNS | `models.inference.ai.azure.com` 已无法解析 |
| Together | ✗ 403 | ✗ 403 | Cloudflare 拦截 |
| 本地 Ollama | ✗ 拒绝 | ✗ 拒绝 | 本机 11434 没跑 |
| 妙悟 AI | ✗ DNS | ✗ DNS | `api.miaowu.ai` / `miaowu.ai` / `api.miaowu.cn` / `api.mwai.cc` 全部 ENOTFOUND |

## 关于妙悟

四个候选域名全部不存在（`api.miaowu.cn` 是超时，其余 ENOTFOUND）。另外查了 `miaowu.com` / `miaowu.net` / `miaowuai.com` / `miaowu.top` / `miaowu.chat` 等，
`miaowu.top` 是个淘宝跳转页，其余要么无解析要么无响应——**没有一个像 AI 开放平台**。

所以脚本里已经把妙悟的 base 改成**留空**，不再预填假地址：

- 通道卡片会显示 `待填地址`
- 你把控制台里的 Base URL 粘进去就能用（妙悟如果是 OpenAI 兼容接口，`base + /chat/completions` 直接通）
- 填完点「自动探测模型 ID」，它会去 `{base}/models` 拉真实模型名

## 实操建议

1. **一点 Key 都不想填**：设置页 →「导入全部免费通道」→ Pollinations 会自动排到第一位 → 直接用。
   代价是 45 秒/题，10 道题要 7 分钟，且同 IP 共享额度。
2. **想快**：注册任意一家免费 Key（智谱 GLM-4-Flash 永久免费、硅基流动有 0 元模型、魔搭每天 2000 次），
   填进通道 →「自动探测模型 ID」→ 秒级答题。
3. **兜底组合**：把免费 Key 通道放前面、Pollinations 留最后。前者挂了自动降级到后者，不会整页卡死。

## 脚本已做的适配

- `noKey` 标记：免 Key 通道不填 Key 也参与调用，徽章显示绿色「免 Key」而不是红色「缺 Key」
- `modelsBase`：Pollinations 的对话端点在 `/openai`、模型列表在根路径，探测时分开请求
- `FREE_LIMIT` 错误单独识别 → 冷却 50 秒（不是默认的 10 分钟），限速一过就能再试
- 池里只有免 Key 通道时，日志提示「约 45 秒/题，题多会很慢」
- 设置页新增「测试免 Key 通道」按钮，一键实测并回写徽章
