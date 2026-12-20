# 拾讯 Shixun

_v0.2.0 · 可插拔的消息采集、待办整理与定期摘要实验框架。_

你不必先把聊天看一遍。目标是由采集端自动复制可访问的消息，经过可替换的分析模块整理成待办，再每隔几小时通过你选择的渠道提醒。

**目前已跑通标准消息的完整后端链路，尚未证明个人微信在 vivo 手机上能完整、无感、锁屏采集。** 手机原始快照和标准消息保持分离，采集缺口不会显示成“没有重要信息”。

## 🚀 先看一次可复现试运行

需要 Python 3.10+，后端不依赖额外 Python 包：

```sh
cd backend
python run_demo.py --output runtime/first-demo
```

它会立即重放一天的合成消息与时钟，不需要等一天：9 条唯一消息、4 个事项、4 份摘要，另生成邮件预览。包含重复输入、改期、取消、完成、迟到旧消息和夜间静默。输出在指定目录的 `run-report.md`、`run-report.json`、`deliveries/` 和 `email-previews/`。再次运行请选择新目录。

示例里的 `[事项:proposal]` 是用于验证状态管理的显式标记，不代表真实群聊也需要这样说话。默认分析器是可解释的规则基线，不是大模型；真实自然语言筛选效果尚待模型与标注样本评估。

## 🧩 已接通的模块

```mermaid
flowchart LR
    accTitle: Shixun Message Triage Pipeline
    accDescr: 标准消息由文件或接口输入，经过分析、待办更新、定期摘要，交给可替换的通知模块。
    input[文件 / HTTP 输入] --> store[去重与持久化]
    store --> analyze[规则 / HTTP 模型网关]
    analyze --> tasks[待办状态更新]
    tasks --> digest[每四小时摘要]
    digest --> output[文件 / Webhook / 邮件]
```

| 能力 | 状态 |
| --- | --- |
| 标准消息输入、账号/会话隔离、重放去重 | 已实现、自动测试通过 |
| 规则分析器、可替换 HTTP 分析器接口 | 已实现；HTTP 网关用合成服务联调，未调用真实大模型 |
| 事项更新、待确认、迟到旧事件保护 | 已实现、自动测试通过 |
| 四小时摘要、夜间静默、失败重试和重启恢复 | 已实现、模拟时钟验证 |
| 文件、Webhook、SMTP 插件 | 已实现；真实外部发送默认关闭，SMTP 只生成预览 |
| 手机原始报告接收 | 已实现，进入待解析区 |
| 原始微信快照 → 标准消息解析器 | 待实机适配，不自动猜测 |
| vivo 锁屏采集、长期后台稳定性、真实筛选准确率 | 未验证 |

## 🖥️ 分步运行后端

在 `backend/` 目录：

```sh
python -m shixun --data runtime/local ingest examples/messages.json
python -m shixun --data runtime/local once --now 2026-09-07T12:00:00+08:00
python -m shixun --data runtime/local state
python -m unittest discover -s tests -t . -v
```

常驻运行前，在系统环境中设置至少 32 字符随机 `SHIXUN_API_TOKEN`，然后执行 `python -m shixun serve`。默认监听 `127.0.0.1:8765`，每 10 秒检查队列，摘要仍按四小时间隔产生。远程手机访问要通过你自己的 HTTPS 反向代理；本项目没有自动购买或部署服务器。

`config.example.json` 默认使用规则与文件通知。更换分析或输出模块只改配置与对应适配器，不需要改消息存储和调度。示例配置不自动加载 `.env`，需要由运行环境注入变量。真实 Webhook/SMTP 发送必须额外指定 `--enable-live-delivery`。

## 📱 手机和网页实验台

手机运行步骤见 [手机测试包说明](phone-kit/README.md) 和 [明早验收清单](docs/morning-checklist.md)。每次先由你启动一次，脚本自动读取最多 6 屏并生成报告，不需要逐条复制消息。打开聊天会占用界面，并可能改变未读状态。

网页可生成手机脚本，检查报告中的测试编号与界面片段。报告仅在浏览器内存中检查；网页没有运行上述 Python 后端。开启本地网页：

```sh
npm ci
npm run dev
```

根目录是现有 Sites/Vinext 网站工程，Node 要求见 `package.json`。后端完全独立，不需要先启动网站。

## 📚 架构与维护

- [架构思路与实现边界](docs/architecture.md)
- [外部输入、模型和通知协议](docs/contracts.md)
- [目录、命名和版本规范](docs/structure-and-versioning.md)
- [运行与升级](docs/operations.md)
- [试运行报告](docs/overnight-report.md)
- [更新记录](CHANGELOG.md)
- [后续计划](docs/roadmap.md)

当前版本是实验版，适合先验证数据流再适配设备。原创代码采用 [MIT](LICENSE)。AutoJs6 与网站脚手架依赖按各自许可证使用，不把第三方安装包打包进项目。代码中没有真实聊天、账号密钥和真实收件地址。
