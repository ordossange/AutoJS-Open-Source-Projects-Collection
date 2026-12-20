# 文件、命名与版本更新

## 🗂️ 当前目录

```text
shixun/
├─ app/                         # 网站界面；采集报告检查
├─ components/ui/               # 网站脚手架组件，按需复用
├─ lib/probe.mjs                # 浏览器报告校验与测试编号统计
├─ public/                      # 可下载手机脚本与测试包
├─ phone-kit/                   # 安卓采集、同步配置、重试、清理脚本
├─ backend/
│  ├─ shixun/
│  │  ├─ contracts.py           # 标准消息、决策、时间与稳定键
│  │  ├─ inputs.py              # 文件输入与原始报告校验
│  │  ├─ storage.py             # SQLite schema 与连接
│  │  ├─ analyzers.py           # 规则/HTTP 分析插件
│  │  ├─ pipeline.py            # 状态更新、调度、发件箱协调
│  │  ├─ notifiers.py           # 文件/Webhook/SMTP 输出
│  │  ├─ transport.py           # HTTP 限制与超时
│  │  ├─ api.py                 # 受保护输入/状态接口
│  │  └─ __main__.py            # CLI 与常驻服务入口
│  ├─ examples/                 # 仅合成消息
│  ├─ tests/                    # 状态与真实本机 HTTP 联调测试
│  ├─ config*.json              # 无凭据示例配置
│  └─ run_demo.py               # 立即重放一天，无须等一天
├─ tests/                       # 网页校验与模拟 Android 环境测试
├─ docs/                        # 架构、协议、运行、验收和版本规范
├─ scripts/                     # 发布辅助脚本
├─ .github/workflows/check.yml  # CI 检查
├─ VERSION                      # 产品版本
├─ CHANGELOG.md                 # 对用户有意义的版本变化
└─ LICENSE                      # 原创代码 MIT
```

保留网站脚手架在根目录，避免为了外观整齐迁移已经工作的 Sites 工程。后端独立在 `backend/`，运行不需要 Node。手机可用脚本在 `phone-kit/`；`public/collector-template.js` 是网页生成脚本的模板，两者更新必须同步并运行相应测试。

## 🏷️ 命名规则

- 产品名：拾讯；代码、包和建议 GitHub 仓库名：`shixun`。
- Python 文件与函数：`snake_case`；类：`PascalCase`。
- 消息字段、接口 JSON：`snake_case`，与 Python 和存储保持一致。
- 文档：小写短横线，如 `morning-checklist.md`。
- Git 分支：`main`；功能分支用 `feat/<主题>`，修复用 `fix/<问题>`，文档用 `docs/<主题>`。
- 原始报告用 `wechat-probe-<批次>-<时间戳>.json`；事项和摘要用内容/作用域派生 ID，不用昵称作为唯一键。
- 测试数据必须含 `fixture/demo/test` 等来源标识；真实聊天和密钥不得进入 Git。

## 🔄 版本规则

产品版本采用 `MAJOR.MINOR.PATCH`，当前为 **0.2.0**，属于实验阶段。`VERSION`、`package.json`、`backend/pyproject.toml` 和 `backend/shixun/__init__.py` 保持一致。

| 变化 | 更新方式 |
| --- | --- |
| 错误修复、文字修正、兼容修复 | PATCH，例如 0.2.1 |
| 新增插件或可选功能 | MINOR，例如 0.3.0 |
| 不兼容协议或架构变化 | 明确升级说明；0.x 阶段提升 MINOR，稳定后提升 MAJOR |

产品版本、消息 `schema` 和数据库 `PRAGMA user_version` 是三个独立编号。本次产品 0.2.0，消息 schema 1，数据库 schema 1。不要只改产品版本就默默改变数据结构。

数据库启动遇到未知版本会拒绝运行。将来迁移必须提供有序脚本、备份步骤、迁移测试和回滚说明。代码回退不等于数据库能自动回退；有不兼容迁移时恢复备份。

## ✅ 一次发布的流程

1. 更新版本号、CHANGELOG、架构或协议差异。
2. 运行 Python 测试、脚本模拟测试、类型检查和网站构建。
3. 用新目录执行一天的合成试运行，保存报告；不覆盖用户数据。
4. 检查没有 `.env`、运行数据库、真实聊天、上传密钥或本机绝对路径。
5. 提交后标记 `v0.2.0`；GitHub 发布说明列出新增能力、已验证项、未验证项与升级步骤。
6. 发布前端和后端分别记录版本。前端上线不表示后台服务也已部署。

安装包/源码包建议命名 `shixun-v0.2.0-source.zip`，手机包用 `shixun-v0.2.0-phone-kit.zip`。CI 只做合成测试和构建，不自动发布、不调用真实模型、不发真实邮件。
