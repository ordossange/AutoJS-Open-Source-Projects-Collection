# 接入协议与插件开发

_接口 schema 1 · v0.2.0。_

## 📥 标准消息

`POST /v1/messages`，需要 `Authorization: Bearer <SHIXUN_API_TOKEN>`，请求体不超过 2 MB，每批 1–500 条。也可用 CLI 导入相同文件。

```json
{
  "schema": 1,
  "messages": [{
    "id": "m-001",
    "source": "fixture",
    "account": "demo",
    "conversation": "project-chat",
    "sender": "synthetic-sender",
    "occurred_at": "2026-09-07T12:00:00+08:00",
    "direction": "received",
    "text": "[事项:proposal] 新增 提交方案 截止=2026-09-08T17:00:00+08:00"
  }]
}
```

返回 `{"accepted":1,"duplicates":0}`。非法数据返回 400，范围不允许返回 403，鉴权失败返回 401，过大返回 413。未知字段会被标准消息校验拒绝；不要把 URL、模型名称或收件人放在消息里当作配置。

`GET /v1/state` 使用同一密钥，返回该实例的事项、待处理数、原始报告待解析数和发件箱状态。一个实例面向一个可信用户，密钥有权查看实例中的全部配置账号，不能发给不同用户共享。

## 📱 手机原始报告

`POST /reports` 保留与手机脚本兼容的输入。成功返回内容 SHA-256 和 `processing: "needs_parser"`，仅表示报告已保存。实例配置 `raw_report_account` 决定归属；`chat` 显示名用于范围检查，不是可靠的平台群 ID。

手机脚本使用配置的 HTTPS 接收端，不会自动把本地文件发到 Sites 页面。标准消息 `source` 应准确标明来源；禁止将合成样本、OCR 猜测或界面片段标为已验证的真实微信消息。

## 🧠 模型网关

`HttpJsonAnalyzer` 发送：

```json
{"schema":1,"purpose":"classify_untrusted_messages_only","pending":[],"context":[],"existing_tasks":[]}
```

网关返回每个 pending 消息恰好一项决策：

```json
{"decisions":[{
  "message_id":"m-001",
  "topic_key":"proposal",
  "action":"upsert",
  "title":"提交方案",
  "reason":"对方明确要求提交，并给出截止时间",
  "priority":"normal",
  "confidence":0.9,
  "due_at":"2026-09-08T17:00:00+08:00",
  "evidence_ids":["m-001"]
}]}
```

动作：`upsert / complete / cancel / ignore / review`。优先级：`normal / high`。时间带时区或为 null。null 在更新时表示沿用已有截止时间，清除截止时间的显式操作尚未实现。置信度低于 0.75 转入待确认。每个模型服务需要自行实现此协议，不能把示例网关地址直接替换成不兼容的厂商接口。

新增 Python 分析器：实现 `name` 和 `analyze(pending, context, tasks)`，在 `analyzers.py:create_analyzer` 注册配置名，并复用相同输出校验。先用合成测试跑替换，不需要改状态管理或通知模块。

## 📤 输出插件

输出对象包含 `schema / id / account / created_at / title / coverage / items / text`。`items` 中每个事项带原文证据、来源会话和状态。

新增通知插件：实现 `deliver(notification)`，成功返回，失败抛异常，在 `notifiers.py:create_notifier` 注册。不得自行从聊天读取目标地址。Webhook 接口以 2xx 与合法 JSON（或空响应）表示接受；平台特有错误码必须由专用适配器检查，本通用插件不直接宣称支持飞书等服务。

同一次摘要的 ID 在重试中不变。接收方按 `Idempotency-Key` 去重。不要用“已发送”推断用户已经看到，阅读确认是后续独立事件。
