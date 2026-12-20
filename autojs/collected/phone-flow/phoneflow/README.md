<p align="center"><b>中文</b> · <a href="README_EN.md">English</a></p>

# PhoneFlow — 自然语言驱动的 Android 自动化实验平台


<p align="center">
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-AGPL%20v3-blue.svg" alt="License"></a>
  <a href="#"><img src="https://img.shields.io/badge/Python-3.10+-blue.svg" alt="Python"></a>
  <a href="#"><img src="https://img.shields.io/badge/Status-Alpha-orange.svg" alt="Status"></a>
  <a href="#"><img src="https://img.shields.io/badge/PRs-welcome-brightgreen.svg" alt="PRs Welcome"></a>
</p>


## 📖 目录

- [项目名称](#-项目名称)
- [项目定位](#-项目定位)
- [核心探索方向](#-核心探索方向)
- [项目功能](#-项目功能)
- [技术架构](#-技术架构)
- [项目结构](#-项目结构)
- [快速开始](#-快速开始)
- [联系方式](#-联系方式)
- [安全与免责](#-安全与免责)
- [协议声明](#-协议声明)


## 📛 项目名称

**PhoneFlow**


## 🎯 项目定位

**自然语言驱动的 Android 自动化实验平台**

尝试优化自动化领域内的三个核心工程性问题：**成本 · 效率 · 准确度**。

自然语言驱动设备操作，通过主动探索、执行中探索，在每次执行中沉淀设备操作脚本片段，让设备自动化操作**越用越智能，越快，越省成本**。


## 🔬 核心探索方向

PhoneFlow 是一个**实验平台**——我们系统性地探索和优化自动化领域的三个核心工程性问题：

| 问题分类 | 问题描述 | PhoneFlow 探索方向 |
|---------|---------|-------------------|
| **💰 成本** | 每次任务调用 LLM 进行推理，Token 消耗大，尤其是视觉识别场景 | **认知复用**：主动探索阶段构建页面探针，执行阶段直接匹配复用；执行中探索的成果同步沉淀，减少重复 LLM 推理 |
| **⚡ 效率** | AI 每次都需要"重新理解"页面，响应慢，用户等待时间长 | **探针快速匹配 + 脚本片段复用**：执行模式采用 L1 探针矩阵毫秒级匹配页面，已沉淀脚本片段直接调用，无需每次重新理解页面 |
| **🎯 准确度** | 语义理解偏差或页面动态变化导致误触、错点 | **语义理解 + 执行探针确认机制**：LLM 理解用户意图，执行时通过互斥因子探针（AND 组合）精准定位，双重验证避免误触错点 |


## 🚀 项目功能

### 1. 🔍 AI 探索

AI 自动认识一个 App，构建完整的元信息：

- **主动探索**：用户指定目标 App，AI 自动遍历页面、识别元素、生成探针
- **执行中探索**：执行任务时遇到未覆盖页面，AI 自动补全探索，边执行边沉淀
- **沉淀**：探索成果落库为**元信息**（页面探针、脚本片段、导航路径等），供后续复用

> **用户视角**：在 Web 界面输入"探索高德地图"，AI 自动完成所有页面认知构建。

### 2. ▶️ AI 操作

基于探索沉淀的认知，快速准确地执行任务：

- **自然语言输入**：用日常语言描述任务
- **意图理解**：AI 解析用户意图，分解为操作步骤
- **探针定位**：通过探针矩阵精确定位目标页面和元素
- **脚本片段匹配**：优先复用已沉淀的脚本片段
- **操作执行**：执行点击、滑动、输入等操作
- **结果验证**：确认操作是否成功，异常时自动恢复

> **用户视角**：输入"打开高德地图，搜索附近的加油站"，AI 快速准确地完成操作。

### 3. 🧩 脚本片段沉淀（贯穿探索与执行）

探索与执行的成果统一**沉淀**为**元信息**（页面探针、脚本片段、导航路径等）。其中**脚本片段**即 **fun（能力函数）**——可复用的操作单元，存入本地认知库供直接复用：

- **片段库积累**：高频操作（如"打开微信""搜索联系人"）形成片段库
- **参数化复用**：支持参数传入（如搜索关键词）
- **快速调用**：执行时优先匹配已有片段，无需重新规划


## 🏗️ 技术架构

```
┌─────────────────────────────────────────────────────────────────┐
│                     Web 界面（Flask + AntD）                    │
│                   SSE 流式响应 · 登录鉴权                       │
└───────────────────────────┬─────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────────┐
│                  编排层（LangGraph 图）                         │
│    perceive → planner → router → executor → finalize           │
│              支持 replan 收敛 · 超限保护                       │
└───────────────────────────┬─────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────────┐
│                     领域层（Domain）                            │
│     entities / services / capabilities / llm 适配              │
└───────────────────────────┬─────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────────┐
│                     命令层（scripte）                           │
│     device / meta / popup / fun_exec / vision / job            │
└───────────────────────────┬─────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────────┐
│                   Python 网关（WebSocket 中继）                  │
└───────────────────────────┬─────────────────────────────────────┘
                            │
                            ▼
┌─────────────────────────────────────────────────────────────────┐
│                    Android 设备（设备端 App）                    │
│                闭源组件 · 下载见「设备接入」                      │
└─────────────────────────────────────────────────────────────────┘
```

### 页面探针系统

为每个页面设计探针表达式，通过 AND 组合互斥因子唯一标识页面。定位**优先采用 resource-id**（最稳定，不随文案变化），文本仅作互斥加固：

```
P1: 页面独有的 resource-id        ← 首选（最稳定）
P0: 选中态 Tab 文本
P2: 页面独有的固定文本
P3: 2-3 个共享文本的 AND 组合
```

**探针示例**（高德地图「首页」，示意）：

```javascript
// 高德地图「首页」页面探针：resource-id 优先，文本互斥加固
(function() {
  // P1 首选：页面框架 resource-id 命中才继续（稳定，不随文案变化）
  if (id("com.autonavi.minimap:id/map_container").findOne(300) == null) return false;
  // P0 选中态 Tab + P2 独有固定文本：AND 加固，防跨页误判
  var tab = text("首页").findOne(300);
  return !!(tab && tab.selected() &&
            (text("回家").findOne(300) != null || text("去单位").findOne(300) != null));
})()
```

> 探针在设备端以 AutoJS 语法求值为布尔值（`id()` / `findOne(timeout)` / `selected()` / `exists()`），整体被网关包装为 IIFE 执行。具体 resource-id 与文本由「探索模式」对真实设备自动采样生成，上述为示意。

### 认知复用链路

```
执行请求 → 查探针索引 → 命中 → 快路径执行（毫秒级）
                    ↓ 未命中
              进入探索模式 → 生成新探针 → 沉淀 → 执行
                                   ↓
                           执行中探索 → 自动补充认知
```


## 📁 项目结构

```
phoneflow/
├── src/
│   ├── agent/              # 决策资产
│   │   ├── domain/         # 领域模型 / 模式配置
│   │   ├── prompts/        # LLM 提示词模板（plan / explore_plan）
│   │   ├── skills/         # autojs-knowledge 设备操作知识库
│   │   └── infra/          # command-catalog 命令索引
│   └── py-work/            # Python 实现层
│       ├── domain/         # 领域编排（graph / application / executors / llm）
│       ├── scripte/        # 命令层（device / meta / popup / fun_exec / vision / job）
│       ├── service/        # 服务托管（server / init_db / sample_seed）
│       ├── web/            # Flask + SSE + 登录鉴权
│       └── gateway/        # Python 网关（WS 中继 + 文件服务）
├── web-ui/                 # AntD 前端（含已构建 dist）
├── scripts/                # 工具脚本（install.sh / dev.sh）
├── env/                    # 环境配置（gitignored，含模板）
├── docs/                   # 文档（设备端接入 / 授权）
└── start.sh                # 一键启动
```


## 🏃 快速开始

> 完整部署指南（含手动分步 / 环境变量说明）见 [`DEPLOY.md`](DEPLOY.md)。

### 环境要求

| 组件 | 要求 |
|------|------|
| Python | ≥ 3.10 |
| Node.js | ≥ 18（可选，仅重建前端时需） |
| Android 设备 | 已安装 PhoneFlow 设备端 App（闭源组件，见下方「设备接入」） |
| LLM API | DeepSeek API Key（或 OpenAI 兼容接口） |
| 网络 | 设备与电脑在同一局域网 |

### 方式 A：Docker 一键启动（推荐）

```bash
git clone https://github.com/phone-flow/phoneflow.git && cd phoneflow

cp env/.env.example env/.env.dev
vim env/.env.dev  # 必填: DEEPSEEK_API_KEY

docker compose up -d
```

打开 `http://localhost:5000` → 登录（默认账号 `admin`，初始密码见启动日志）

### 方式 B：本地安装

```bash
git clone https://github.com/phone-flow/phoneflow.git && cd phoneflow

./scripts/install.sh
vim env/.env.dev  # 必填: DEEPSEEK_API_KEY

./start.sh
```

### 设备接入

设备端 App 为 **闭源组件**（非 AGPL），通过 GitHub Releases 单独发布。安装与网关配置详见 [`docs/device-app.md`](docs/device-app.md)。

### 第一个任务（5 分钟上手）

> 系统初始化已内置**高德地图样例元信息**（页面探针 / 脚本片段），接入设备后可直接执行体验；「探索模式」用于认识其他 App。

**Step 1：接入设备**
- 从 [GitHub Releases](https://github.com/phone-flow/phoneflow/releases) 下载 PhoneFlow 设备端 App（详见 [`docs/device-app.md`](docs/device-app.md)）
- 安装后配置网关地址 `ws://<网关IP>:8889`（及 token），连接至 PhoneFlow 网关

**Step 2：主动探索**
- Web 界面 →「探索模式」→ 输入：`"探索高德地图"`

**Step 3：执行任务**
- 切换至「执行模式」→ 输入：`"打开高德地图"`
- 观察手机自动操作，体验认知复用的高效执行

**Step 4：见证进化**
- 再次执行相同任务，感受速度提升
- 尝试含未覆盖页面的新任务，观察执行中探索自动补全


## 📞 联系方式

欢迎交流、反馈与贡献：

| 渠道 | 用途 |
|------|------|
| GitHub Issues | Bug 报告、功能请求 |
| GitHub Discussions | 技术讨论、问答、分享 |

| 作者微信 | 交流群 |
|:---:|:---:|
| <img src="docs/author-qr.jpg" width="200" alt="作者微信"> | <img src="docs/group-qr.jpg" width="200" alt="交流群"> |

**参与贡献**：Fork → 特性分支 → PR，修复 Bug、提交探针、完善文档皆可。


## 🛡️ 安全与免责

### 用户责任

- 您需确保使用本软件的所有操作均符合**所在地法律法规**及**目标应用的服务条款、用户协议**
- 因违规操作引发的任何责任、损失或纠纷，**均由使用者自行承担**

### 禁止滥用

严禁将 PhoneFlow 用于：
- 任何违法活动（非法入侵、数据窃取、恶意攻击等）
- 干扰他人正常使用手机服务
- 自动化操作涉及金融交易、支付验证等敏感场景

### 隐私保护

- PhoneFlow **不会主动收集或上传**您的个人数据
- 所有屏幕处理、探针数据均存储在**本地**

### 实验性声明

- PhoneFlow 按"**现状**"提供，不提供任何明示或暗示的担保
- 当前为 **Alpha 实验阶段**，建议在**测试设备**中优先试用


## 📄 协议声明

PhoneFlow 采用**双轨制**协议：

| 场景 | 协议 | 说明 |
|------|------|------|
| **开源探索** | **AGPL-3.0** | 个人学习、开源项目集成、非商业用途完全免费 |
| **商业使用** | **商业授权** | 企业内部使用、SaaS 服务需另行取得商业授权 |

### 开源探索（AGPL-3.0）

- ✅ 自由使用、修改、分发
- ✅ 个人学习、开源项目集成
- ⚠️ 修改或衍生作品**必须开源**并保留版权声明
- ⚠️ 网络服务衍生作品也**必须开源**

### 商业使用（商业授权）

商业场景使用（企业内部使用、SaaS 服务、嵌入式商业产品）需另行取得**商业授权**，授权条款见 [`COMMERCIAL-LICENSE.md`](COMMERCIAL-LICENSE.md)。

> ⚠️ **闭源组件声明**：设备端 App（Android 侧执行组件）为**独立闭源组件**，**不适用 AGPL**，随 GitHub Releases 单独提供，仅授权使用。详见 [`docs/device-app.md`](docs/device-app.md)。

---

```
PhoneFlow — Natural Language to Android Automation Platform
Copyright (C) 2026 PhoneFlow Team
Licensed under AGPL-3.0
```

---

<p align="center">
  <sub>Built with ❤️ by the PhoneFlow Team</sub><br>
  <sub>探索 · 复用 · 进化</sub>
</p>
