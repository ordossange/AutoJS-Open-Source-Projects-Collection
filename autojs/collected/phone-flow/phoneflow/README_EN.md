<p align="center"><a href="README.md">中文</a> · <b>English</b></p>

# PhoneFlow — Natural-Language-Driven Android Automation Experimental Platform


<p align="center">
  <a href="LICENSE"><img src="https://img.shields.io/badge/License-AGPL%20v3-blue.svg" alt="License"></a>
  <a href="#"><img src="https://img.shields.io/badge/Python-3.10+-blue.svg" alt="Python"></a>
  <a href="#"><img src="https://img.shields.io/badge/Status-Alpha-orange.svg" alt="Status"></a>
  <a href="#"><img src="https://img.shields.io/badge/PRs-welcome-brightgreen.svg" alt="PRs Welcome"></a>
</p>


## 📖 Table of Contents

- [Project Name](#-project-name)
- [Positioning](#-positioning)
- [Core Exploration Directions](#-core-exploration-directions)
- [Features](#-features)
- [Architecture](#-architecture)
- [Project Structure](#-project-structure)
- [Quick Start](#-quick-start)
- [Contact](#-contact)
- [Safety and Disclaimer](#-safety-and-disclaimer)
- [License](#-license)


## 📛 Project Name

**PhoneFlow**


## 🎯 Positioning

**Natural-language-driven Android automation experimental platform**

We tackle three core engineering problems in automation: **Cost · Efficiency · Accuracy**.

Drive device operations with natural language. Through proactive exploration and exploration-during-execution, we deposit reusable device-operation script fragments on every execution, making automation **smarter, faster, and cheaper** over time.


## 🔬 Core Exploration Directions

PhoneFlow is an **experimental platform** — we systematically explore and optimize three core engineering problems in automation:

| Problem | Description | PhoneFlow Approach |
|---------|------------|--------------------|
| **💰 Cost** | Every task invokes the LLM for reasoning, consuming many tokens, especially in visual recognition | **Cognitive reuse**: build page probes during proactive exploration, then match and reuse them directly at execution time; exploration-during-execution outcomes are deposited too, reducing repeated LLM reasoning |
| **⚡ Efficiency** | The AI has to "re-understand" the page every time, making responses slow | **Fast probe matching + script-fragment reuse**: execution mode matches pages with a millisecond-level L1 probe matrix and calls deposited script fragments directly — no need to re-understand the page |
| **🎯 Accuracy** | Semantic misunderstanding or dynamic page changes cause mis-taps and wrong clicks | **Semantic understanding + probe confirmation**: the LLM understands intent, and probes with mutually exclusive factors (AND combinations) locate targets precisely with double verification to avoid mis-taps |


## 🚀 Features

### 1. 🔍 AI Exploration

The AI learns an app automatically and builds a complete meta-information profile:

- **Proactive exploration**: point the AI at a target app, and it automatically walks pages, identifies elements, and generates probes
- **Exploration during execution**: when a task hits an uncovered page, the AI completes the exploration on the fly, depositing as it executes
- **Deposition**: exploration outcomes are stored as **meta-information** (page probes, script fragments, navigation paths, etc.) for later reuse

> **User perspective**: type "Explore Amap" in the Web UI, and the AI automatically builds cognition for all its pages.

### 2. ▶️ AI Operation

Execute tasks quickly and accurately based on the deposited cognition:

- **Natural-language input**: describe the task in everyday language
- **Intent understanding**: the AI parses intent and breaks it into operation steps
- **Probe-based locating**: precisely locate the target page and elements via the probe matrix
- **Script-fragment matching**: reuse deposited script fragments first
- **Operation execution**: click, swipe, type, and more
- **Result verification**: confirm success and auto-recover on anomalies

> **User perspective**: type "Open Amap and search for a nearby gas station", and the AI completes it quickly and accurately.

### 3. 🧩 Script-Fragment Deposition (Across Exploration & Execution)

Exploration and execution outcomes are uniformly **deposited** as **meta-information** (page probes, script fragments, navigation paths, etc.). A **script fragment** is a **fun (capability function)** — a reusable operation unit stored in the local cognition store for direct reuse:

- **Fragment-library accumulation**: high-frequency operations (e.g. "Open WeChat", "Search contacts") build up a fragment library
- **Parameterized reuse**: fragments accept parameters (e.g. a search keyword)
- **Fast invocation**: execution matches existing fragments first, without re-planning


## 🏗️ Architecture

```
┌─────────────────────────────────────────────────────────────────┐
│                      Web UI (Flask + AntD)                      │
│                   SSE streaming · login auth                    │
└─────────────────────────────┬───────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                 Orchestration (LangGraph graph)                 │
│        perceive → planner → router → executor → finalize        │
│              replan convergence · limit protection              │
└─────────────────────────────┬───────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                          Domain layer                           │
│            entities / services / capabilities / llm             │
└─────────────────────────────┬───────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                      scripte command layer                      │
│         device / meta / popup / fun_exec / vision / job         │
└─────────────────────────────┬───────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                Python gateway (WebSocket relay)                 │
└─────────────────────────────┬───────────────────────────────────┘
                              │
                              ▼
┌─────────────────────────────────────────────────────────────────┐
│                Android device (device-side App)                 │
│           closed-source component · see Device Setup            │
└─────────────────────────────────────────────────────────────────┘
```

### Page Probe System

For every page we design a probe expression that uniquely identifies the page by AND-combining mutually exclusive factors. **resource-id is the first choice** (most stable, independent of copy/text); text is used only for mutual-exclusion hardening:

```
P1: page-unique resource-id       ← first choice (most stable)
P0: selected-tab text
P2: page-unique fixed text
P3: AND combination of 2-3 shared texts
```

**Probe example** (Amap "Home", illustrative):

```javascript
// Amap "Home" page probe: resource-id first, text for mutual exclusion
(function() {
  // P1 preferred: proceed only if the page frame resource-id matches (stable across releases)
  if (id("com.autonavi.minimap:id/map_container").findOne(300) == null) return false;
  // P0 selected-tab + P2 unique fixed text: AND-hardened against cross-page mis-detection
  var tab = text("首页").findOne(300);
  return !!(tab && tab.selected() &&
            (text("回家").findOne(300) != null || text("去单位").findOne(300) != null));
})()
```

> Probes are evaluated to booleans on-device with AutoJS syntax (`id()` / `findOne(timeout)` / `selected()` / `exists()`) and wrapped as an IIFE by the gateway. Specific resource-ids and texts are auto-sampled from real devices by Explore Mode; the above is illustrative.

### Cognitive Reuse Pipeline

```
Execution request → probe index lookup → hit → fast-path execution (ms)
                        ↓ miss
               enter Explore Mode → generate probe → deposit → execute
                                      ↓
              exploration-during-execution → auto-augment cognition
```


## 📁 Project Structure

```
phoneflow/
├── src/
│   ├── agent/              # decision assets
│   │   ├── domain/         # domain models / mode configs
│   │   ├── prompts/        # LLM prompt templates (plan / explore_plan)
│   │   ├── skills/         # autojs-knowledge device-operation knowledge base
│   │   └── infra/          # command-catalog command index
│   └── py-work/            # Python implementation layer
│       ├── domain/         # orchestration (graph / application / executors / llm)
│       ├── scripte/        # command layer (device / meta / popup / fun_exec / vision / job)
│       ├── service/        # service hosting (server / init_db / sample_seed)
│       ├── web/            # Flask + SSE + login auth
│       └── gateway/        # Python gateway (WS relay + file service)
├── web-ui/                 # AntD frontend (with built dist)
├── scripts/                # utility scripts (install.sh / dev.sh)
├── env/                    # env config (gitignored, includes template)
├── docs/                   # docs (device app / licensing)
└── start.sh                # one-click start
```


## 🏃 Quick Start

> For the full deployment guide (manual steps / environment variables), see [`DEPLOY.md`](DEPLOY.md) (in Chinese).

### Environment Requirements

| Component | Requirement |
|-----------|-------------|
| Python | ≥ 3.10 |
| Node.js | ≥ 18 (optional, only needed to rebuild the frontend) |
| Android device | PhoneFlow device-side App installed (closed-source component, see "Device Setup" below) |
| LLM API | DeepSeek API key (or any OpenAI-compatible endpoint) |
| Network | device and computer on the same LAN |

### Option A: Docker one-click (recommended)

```bash
git clone https://github.com/phone-flow/phoneflow.git && cd phoneflow

cp env/.env.example env/.env.dev
vim env/.env.dev  # required: DEEPSEEK_API_KEY

docker compose up -d
```

Open `http://localhost:5000` → log in (default account `admin`, initial password in the startup log).

### Option B: Local install

```bash
git clone https://github.com/phone-flow/phoneflow.git && cd phoneflow

./scripts/install.sh
vim env/.env.dev  # required: DEEPSEEK_API_KEY

./start.sh
```

### Device Setup

The device-side App is a **closed-source component** (not AGPL), released separately via GitHub Releases. Installation and gateway configuration: see [`docs/device-app.md`](docs/device-app.md) (in Chinese).

### First Task (5-Minute Onboarding)

> System initialization ships with the **Amap sample meta-information** (page probes / script fragments); once a device is connected you can execute right away. Explore Mode is for learning other apps.

**Step 1: Connect the device**
- Download the PhoneFlow device-side App from [GitHub Releases](https://github.com/phone-flow/phoneflow/releases) (see [`docs/device-app.md`](docs/device-app.md))
- After install, set the gateway address `ws://<gateway-IP>:8889` (and token), then connect to the PhoneFlow gateway

**Step 2: Proactive exploration**
- Web UI → "Explore Mode" → enter: `"探索高德地图"`

**Step 3: Execute a task**
- Switch to "Execute Mode" → enter: `"打开高德地图"`
- Watch the phone operate automatically and experience fast execution via cognitive reuse

**Step 4: Watch it evolve**
- Run the same task again and feel the speed-up
- Try a new task touching uncovered pages and watch exploration-during-execution fill in the gaps


## 📞 Contact

Welcome for discussion, feedback, and contributions:

| Channel | Purpose |
|---------|---------|
| GitHub Issues | Bug reports, feature requests |
| GitHub Discussions | Technical discussion, Q&A, sharing |

| Author WeChat | Community Group |
|:---:|:---:|
| <img src="docs/author-qr.jpg" width="200" alt="Author WeChat"> | <img src="docs/group-qr.jpg" width="200" alt="Community Group"> |

**Contribute**: Fork → feature branch → PR — fixing bugs, submitting probes, or improving docs are all welcome.


## 🛡️ Safety and Disclaimer

### User Responsibility

- Ensure all operations comply with **local laws and regulations** and the **target app's terms of service / user agreements**
- Any liability, loss, or dispute arising from non-compliant use **rests solely with the user**

### Prohibited Abuse

Do not use PhoneFlow for:
- any illegal activity (intrusion, data theft, malicious attacks, etc.)
- interfering with others' normal use of phone services
- automating sensitive scenarios such as financial transactions or payment verification

### Privacy

- PhoneFlow **does not collect or upload** your personal data
- All screen processing and probe data are stored **locally**

### Experimental Status

- PhoneFlow is provided "**as is**" without any express or implied warranty
- Currently in **Alpha**, recommended for use on **test devices** first


## 📄 License

PhoneFlow uses a **dual-track** license:

| Scenario | License | Note |
|----------|---------|------|
| **Open-source exploration** | **AGPL-3.0** | Free for personal learning, open-source project integration, non-commercial use |
| **Commercial use** | **Commercial license** | Internal/corporate or SaaS use requires a separate commercial license |

### Open-source (AGPL-3.0)

- ✅ Free to use, modify, and redistribute
- ✅ Personal learning, open-source project integration
- ⚠️ Modifications or derivative works **must stay open-source** and retain the copyright notice
- ⚠️ Network-server derivative works **must also be open-source**

### Commercial use (Commercial License)

Commercial scenarios (in-house use, SaaS, embedded commercial products) require a separate **commercial license** — see [`COMMERCIAL-LICENSE.md`](COMMERCIAL-LICENSE.md) (in Chinese).

> ⚠️ **Closed-source component notice**: the device-side App (Android execution component) is an **independent closed-source component**, **not covered by AGPL**, released separately via GitHub Releases under a usage license. See [`docs/device-app.md`](docs/device-app.md).

---

```
PhoneFlow — Natural Language to Android Automation Platform
Copyright (C) 2026 PhoneFlow Team
Licensed under AGPL-3.0
```

---

<p align="center">
  <sub>Built with ❤️ by the PhoneFlow Team</sub><br>
  <sub>Explore · Reuse · Evolve</sub>
</p>
