# Auto Crypt

一个用于**本地 JS 逆向/加解密链路分析**的 Chrome MV3 扩展。  
它会在页面侧捕获请求构造过程中的关键变换（如 `json.stringify`、`crypto.subtle`、`CryptoJS`、`XHR/fetch/sendBeacon`），并在弹出面板里汇总为可读的 Trace、候选 Key/IV、调用链和算法指纹。

---

## 功能特性

- 请求链路追踪：定位“明文 -> 密文”的 first-hop 入口
- 多 Hook 采集：XHR / fetch / sendBeacon / JSON / URLSearchParams / TextEncoder / Crypto 相关 API
- 动态分析结果：
  - Suspicious Fields（可疑字段）
  - First-hop Candidates（首跳候选）
  - Key/IV 候选（动态 + 静态 JS 扫描融合）
  - Call Chain（调用链）
  - Algo Signatures（算法/库指纹）
- 页面 JS 扫描：结合网络响应体进行规则命中
- 采集模式：`passive` / `enhanced` / `freeze`
- 内置 AI Copilot（可配置兼容 OpenAI 的 API）

---

## 项目结构

```text
dist/
├─ manifest.json
└─ src/
   ├─ background/
   │  ├─ index.js
   │  └─ index.js.map
   ├─ content/
   │  ├─ index.js
   │  └─ index.js.map
   ├─ injected/
   │  ├─ index.js
   │  └─ index.js.map
   └─ sidepanel/
      ├─ index.html
      ├─ index.js
      └─ index.js.map
```

说明：

- `background`：状态存储、分析器、JS 扫描、Debugger 协调
- `content`：页面桥接、IPC 批量上报、提示 UI
- `injected`：注入到页面上下文的核心 Hook 逻辑
- `sidepanel`：当前作为 `action.default_popup` 的主 UI

---

## 安装方式（开发者模式）

1. 打开 Chrome：`chrome://extensions/`
2. 打开右上角「开发者模式」
3. 点击「加载已解压的扩展程序」
4. 选择当前目录：`dist/`
5. 点击扩展图标打开 Auto Crypt 弹出面板

---

## 使用流程

1. 打开目标页面
2. 点击扩展图标，打开 Auto Crypt popup
3. 点击「开始」启动采集
4. 在页面中触发请求行为（登录、提交、翻页等）
5. 回到 popup 查看：
   - Traces / Events
   - 当前请求详情
   - 可疑字段、首跳候选、Key/IV 候选、调用链
6. 如需提高回看窗口，切换 `enhanced` 并点击「应用模式」
7. 选中请求可导出 JSON / Markdown

---

## AI Copilot（可选）

在面板底部 AI 区域配置：

- API Base URL（OpenAI 兼容）
- API Key
- Model

AI 会结合当前选中 Trace 的上下文回答问题（例如“这次加密入口最可能在哪一段代码”）。

> 注意：启用 AI 代表你将把部分分析上下文发送到配置的远端 API。

---

## 关键实现说明

- Manifest：MV3，`action.default_popup = src/sidepanel/index.html`
- 权限：`storage/tabs/scripting/activeTab/debugger`
- 注入脚本：`src/injected/index.js` 通过 `web_accessible_resources` 暴露
- 最近修复：
  - XHR 递归栈溢出（`Maximum call stack size exceeded`）
  - 通过时间源隔离（`nowTs()`）+ XHR 重入保护（open/send guard）修复

---

## 常见问题

### 1) 看不到 Trace？

- 确认已点击「开始」
- 刷新目标页面后再触发请求
- 确认目标请求确实经过 JS 侧构造

### 2) JS 扫描命中少/为 0？

- 确认已点击「开始」，重新刷新网页
- 某些站点脚本经过动态构建/混淆，静态规则命中会偏低

### 3) 遇到站点反调试导致报错？

- 新版本已增加 XHR 防重入和时间源防递归
- 若仍有异常，请附：页面 URL、报错栈、触发步骤

---

## 开发与调试

- 修改代码后，在 `chrome://extensions/` 点击「重新加载」扩展
- 打开：
  - Popup DevTools：检查 `sidepanel/index.js`
  - 页面 DevTools：检查 `content/injected` 行为
  - Service Worker DevTools：检查 `background`

---

## 路线图

- [ ] 进一步减少 UI 全量重绘（更多增量渲染）
- [ ] 更精细的扫描去重与缓存策略
- [ ] 抗对抗增强（更多宿主环境隔离与重入防护）
- [ ] Trace 过滤与检索体验优化

---

## 免责声明

本项目仅用于**授权场景下的本地安全研究/逆向分析**。  
请确保你的使用行为符合当地法律法规与目标系统授权范围。
