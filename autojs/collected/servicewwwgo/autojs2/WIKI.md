# AutoJS2 架构设计规范文档

**文档版本：** v1.13  
**状态：** ✅ 已定稿  
**创建日期：** 2026-03-22  
**最后更新：** 2026-04-09（`scrollIntoViewByHumanWheel` 主文档横向滚入；`humanWheel*` 与 `cdp_mouse_wheel_sequence` 的 `deltaX`/`deltaY` 说明；与 [TASK_SCRIPT_README.md](./TASK_SCRIPT_README.md) 对齐）  
**项目路径：** `d:\source\autoweb\autojs2`

---

## 摘要

AutoJS2 是对 AutoJS（第一代浏览器自动化 Chrome 扩展）的架构性重构。第一代 AutoJS 将所有自动化逻辑（指令存储、指令执行、CDP 调用、WebSocket 通信）全部集中在 Background Service Worker 中实现，耦合度高，扩展性受限。AutoJS2 提出一种新的分层架构：Background 仅承担极少数核心职责（登录、心跳、CDP 接口、数据传输），而真正的自动化逻辑以"任务脚本（Task Script）"的形式运行在目标网页的上下文（Web Page Context）中，通过 `SendMessageToBackgroundScript` 机制调用 Background 提供的 CDP 接口，获得仿真鼠标、键盘、截图等系统级能力。这一设计使自动化逻辑与浏览器扩展框架解耦，实现更强的灵活性与可维护性。

---

## 目录

1. [背景与动机](#1-背景与动机)
2. [核心架构设计](#2-核心架构设计)
3. [Background 职责规范](#3-background-职责规范)
4. [任务脚本（Task Script）规范](#4-任务脚本task-script规范)
5. [CDP 接口层设计](#5-cdp-接口层设计)
6. [AutoJS2 Runtime API 规范](#6-autojs2-runtime-api-规范)
7. [任务超时机制](#7-任务超时机制)
8. [消息传递协议](#8-消息传递协议)
9. [WebSocket 通信协议](#9-websocket-通信协议)
10. [与 AutoJS 第一代的功能对比](#10-与-autojs-第一代的功能对比)
11. [目录结构规划](#11-目录结构规划)
12. [开放议题（待决策）](#12-开放议题待决策)
13. [关联设计文档（扩展阅读）](#13-关联设计文档扩展阅读)（含 [任务脚本注册表已知问题](./WIKI-TaskScript-Registry-Known-Issues.md)、[拟人滚轮方案](./WIKI-HumanWheel-Design.md)）

---

## 1. 背景与动机

### 1.1 第一代 AutoJS 架构概述

第一代 AutoJS 是一个基于 Manifest V3 的 Chrome 浏览器扩展，采用以下架构：

```
服务器
  │ WebSocket（WSMessage）
  ▼
Background Service Worker（核心控制层）
  ├── WebSocketConnector      — 维持 WebSocket 长连接，处理登录/心跳/重连
  ├── InstructionExecutor     — 调度和执行自动化指令（13 种指令类型）
  ├── CdpExecutor             — 执行 CDP 命令（调试器协议）
  ├── HttpExecutor            — 发起外部 HTTP 请求
  ├── InstructionManager      — 按 tabId 分组的 FIFO 指令队列
  ├── InstructionResultManager— 指令执行结果存储
  └── ElementManager          — DOM 元素注册与定位标记
         │
         │ browser.tabs.sendMessage
         ▼
Content Script（辅助层）
  └── 处理 scroll_into_view、get_attribute、get_text、is_visible、execute_script
```

Background 承担了所有业务逻辑，Content Script 仅作为轻量辅助。

### 1.2 第一代架构的局限性

| 问题               | 描述                                                                           |
| ------------------ | ------------------------------------------------------------------------------ |
| **逻辑中心化**     | 所有自动化逻辑固化在 Background，难以动态扩展新的自动化任务                    |
| **脚本静态化**     | 13 种指令类型硬编码，无法运行时动态组合复杂流程                                |
| **调试困难**       | Background Service Worker 的调试工具受限，不如网页上下文直观                   |
| **执行上下文割裂** | 指令逻辑在 Background 执行，但实际操作的是网页，两者上下文隔离导致信息传递繁琐 |

### 1.3 AutoJS2 的设计目标

1. **Background 最小化**：Background 仅保留不可缺少的核心功能（登录、心跳、CDP 接口代理、数据传输）
2. **任务脚本化**：自动化逻辑以 JavaScript 脚本形式动态下发，在目标网页上下文执行
3. **CDP 能力注入**：通过 `SendMessageToBackgroundScript` API，任务脚本可调用 Background 提供的 CDP 接口，获得仿真鼠标、键盘、截图等能力
4. **灵活可扩展**：服务器可以下发任意 JavaScript 任务脚本，无需修改扩展代码即可实现新的自动化逻辑

---

## 2. 核心架构设计

### 2.1 整体架构图

```
┌─────────────────────────────────────────────────────────────┐
│                         服务器                               │
│  ┌──────────────────────────────────────────────────────┐   │
│  │  下发任务脚本（JavaScript 字符串 + 任务参数）          │   │
│  │  接收任务结果（执行结果 / 截图 / 日志）               │   │
│  └──────────────────────────────────────────────────────┘   │
└───────────────────────────┬─────────────────────────────────┘
                            │ WebSocket（wss://）
                            │
┌───────────────────────────▼─────────────────────────────────┐
│              Background Service Worker（极简核心层）          │
│                                                              │
│  ① 登录（Login）       ─ 建立连接后发送节点身份认证         │
│  ② 心跳（Heartbeat）   ─ 维持 WebSocket 长连接存活          │
│  ③ CDP 接口代理        ─ 向网页上下文暴露 CDP 能力           │
│     └─ 鼠标仿真（Mouse）                                     │
│     └─ 键盘仿真（Keyboard）                                   │
│     └─ 截图（Screenshot）                                    │
│     └─ [可扩展其他 CDP 命令，见议题]                         │
│  ④ 数据传输            ─ 在网页上下文与服务器之间转发消息    │
│     └─ 接收服务器消息 → 注入任务脚本到网页上下文            │
│     └─ 接收网页上下文结果 → 转发给服务器                    │
└───────────┬─────────────────────────────────────────────────┘
            │ browser.runtime.sendMessage（CDP 接口调用）
            │ browser.tabs.executeScript（任务脚本注入）
            │
┌───────────▼─────────────────────────────────────────────────┐
│              目标网页上下文（Web Page Context）               │
│                                                              │
│  任务脚本（Task Script）—— 动态注入，执行真正的自动化逻辑    │
│  ┌──────────────────────────────────────────────────────┐   │
│  │  // 示例：任务脚本内部逻辑                             │   │
│  │  const el = document.querySelector('#username');      │   │
│  │  el.value = params.username;                          │   │
│  │                                                       │   │
│  │  // 需要 CDP 能力时，调用 Background 接口              │   │
│  │  await SendMessageToBackgroundScript({               │   │
│  │    type: 'cdp_mouse_click',                           │   │
│  │    x: rect.left + rect.width / 2,                    │   │
│  │    y: rect.top + rect.height / 2                     │   │
│  │  });                                                  │   │
│  │                                                       │   │
│  │  // 返回结果                                          │   │
│  │  return { success: true, data: '...' };               │   │
│  └──────────────────────────────────────────────────────┘   │
└─────────────────────────────────────────────────────────────┘
```

### 2.2 核心设计原则

**原则一：职责最小化（Background 极简）**  
Background 不参与任何业务判断，仅做管道和接口代理。

**原则二：逻辑下沉（Task Script 化）**  
所有自动化业务逻辑——包括元素查找、等待条件、输入处理、流程控制——全部在网页上下文中用 JavaScript 实现。

**原则三：CDP 能力注入**  
网页上下文的 JavaScript 天然无法调用 CDP（这是 Chrome 调试器协议，只有扩展可用）。AutoJS2 通过统一的 `SendMessageToBackgroundScript` 通道，让任务脚本能够间接调用 CDP，突破网页上下文的能力边界。

**原则四：结果回传统一**  
任务脚本执行完毕后，其返回值通过 Background 的数据传输通道统一回传服务器，任务脚本无需关心 WebSocket 的存在。

---

## 3. Background 职责规范

### 3.1 职责一：登录（Login）

与第一代完全一致，不变化。

- WebSocket 建立后，立即读取 NodeProfile（节点名称、token），发送登录消息
- 服务器返回成功后，标记 `isLoggedIn = true`
- 登录失败则断开连接

```typescript
// 登录消息格式（不变）
{ type: 'login', data: NodeProfile }
```

#### NodeProfile 与 node_name 自动生成

NodeProfile 由 `NodeManager`（`src/managers/NodeManager.ts`）负责持久化管理，存储在 `browser.storage.local`。首次运行时按以下优先级生成 `node_name`：

| 优先级 | 来源               | 说明                                                                                                                       |
| ------ | ------------------ | -------------------------------------------------------------------------------------------------------------------------- |
| 1      | **比特浏览器序号** | 轮询检测含 `console.bitbrowser.net` 的标签页，从页面标题提取数字序号，生成 `node-<seq>`（如 `node-3`），最长等待 **30 秒** |
| 2      | **时间戳兜底**     | 30 秒内未检测到比特浏览器，则生成 `node-<timestamp>`                                                                       |

一旦 NodeProfile 写入本地存储，后续启动直接读取缓存，不再重新检测。用户也可通过 Popup 界面手动修改 `node_name` 和 `node_token`。

### 3.2 职责二：心跳（Heartbeat）

与第一代完全一致，不变化。

- 登录成功后每 15 秒发送一次心跳
- 心跳消息：`{ type: 'heartbeat', timestamp: number }`

### 3.3 职责三：CDP 接口代理

这是 AutoJS2 对第一代最重要的架构变化。

Background 对外（网页上下文方向）暴露以下 CDP 接口，通过 `browser.runtime.onMessage` 监听：

| 接口名称              | CDP 底层命令                                      | 描述                                                                                              |
| --------------------- | ------------------------------------------------- | ------------------------------------------------------------------------------------------------- |
| `cdp_mouse_move`      | `Input.dispatchMouseEvent(mouseMoved)` ×1 或 ×N   | 移动鼠标到指定坐标；支持 `simulate:'none'`（直接跳跃）或 `'bezier'`（贝塞尔曲线轨迹模拟）两种模式 |
| `cdp_mouse_click`     | `Input.dispatchMouseEvent(mousePressed/Released)` | 单击鼠标（左/右/中键）                                                                            |
| `cdp_mouse_dblclick`  | 两次 `mousePressed/Released`                      | 双击鼠标                                                                                          |
| `cdp_keyboard_press`  | `Input.dispatchKeyEvent(keyDown/keyUp)`           | 按下并释放按键                                                                                    |
| `cdp_keyboard_type`   | 逐字符 `Input.insertText`                         | 输入文本字符串                                                                                    |
| `cdp_keyboard_down`   | `Input.dispatchKeyEvent(keyDown)`                 | 仅按下按键（不释放）                                                                              |
| `cdp_keyboard_up`     | `Input.dispatchKeyEvent(keyUp)`                   | 仅释放按键                                                                                        |
| `cdp_screenshot`      | `Page.captureScreenshot`                          | 截图（支持 `clip`、`captureBeyondViewport`）                                                      |
| `cdp_screenshot_rect` | `Page.captureScreenshot(clip)`                    | 区域截图（元素截图快捷方式）                                                                      |
| `cdp_set_viewport`    | `Emulation.setDeviceMetricsOverride`              | 设置视口尺寸（全页截图前调用）                                                                    |
| `cdp_clear_viewport`  | `Emulation.clearDeviceMetricsOverride`            | 恢复默认视口                                                                                      |

> **设计说明**：这些接口全部是"系统级模拟"操作，只有 Chrome 扩展通过 CDP 才能实现。纯网页 JavaScript 无法做到仿真的鼠标/键盘事件（只能触发事件，无法欺骗网站的鼠标跟踪）。这正是 CDP 接口代理存在的核心价值。

### 3.4 职责四：数据传输

Background 作为网页上下文和服务器之间的数据管道：

**方向一：服务器 → 网页上下文（任务下发）**

```
服务器发送 WSMessage{type: 'task', data: {taskScript: string, params: any, taskId: string}}
  ↓
Background 接收后，通过 browser.tabs.executeScript 将 taskScript 注入目标 Tab
  ↓
任务脚本在网页上下文执行
```

**方向二：网页上下文 → 服务器（结果上报）**

```
任务脚本执行完毕，调用 SendMessageToBackgroundScript({type: 'task_result', taskId, result})
  ↓
Background 接收后，通过 WebSocket 转发给服务器
  WSMessage{type: 'task', data: {taskId, result}}
```

---

## 4. 任务脚本（Task Script）规范

### 4.1 任务脚本的本质

任务脚本是一段运行在目标网页上下文的 JavaScript 字符串，由服务器动态下发，Background 注入执行。它具备：

- 完整的网页 DOM/BOM 访问能力（`document`、`window`、`fetch` 等）
- 通过 `SendMessageToBackgroundScript` 调用 CDP 接口的能力
- 通过 `SendMessageToBackgroundScript` 向服务器上报中间数据的能力

> **（扩展能力）** 按 `taskType` 在扩展内注册脚本、减少重复传输 WS 载荷的协议与实现见 [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md)（`TaskScriptRegistry`、`task_script_*` 消息已实现）。主文档 §9 已同步。

### 4.2 任务脚本函数签名

Background 注入任务脚本时，会将其包装在以下运行时环境中。包装层负责两件事：注入底层通信原语 `SendMessageToBackgroundScript`，以及注入高层 Runtime API（详见第 6 节）。

```javascript
// Background 注入时的完整包装格式（简化示意）
// 注：生产模式下所有内部变量名每次注入随机生成，注释全部移除，
//     外层函数为匿名函数，并附加 sourceURL 伪装。详见 WIKI-AntiDetect-Design.md。
(async function (params, ctx) {
  // § 底层通信原语（内部变量名在生产模式下随机化）
  // 中继键名在每次扩展会话启动时随机生成，消除固定 postMessage 特征
  async function _stb(message) {
    return new Promise((resolve, reject) => {
      const requestId = Math.random().toString(36).slice(2) + Date.now();
      const handler = (event) => {
        if (event.source !== window) return;
        if (event.data?.[RESP_KEY] !== requestId) return;
        window.removeEventListener("message", handler);
        const resp = event.data.result;
        if (resp && resp.success === false && resp.error)
          reject(new Error(resp.error));
        else resolve(resp);
      };
      window.addEventListener("message", handler);
      window.postMessage({ [REQ_KEY]: requestId, ...message }, "*");
    });
  }

  // § AutoJS2 Runtime API（详见第 6 节）
  // [Runtime API 方法注入]

  // § 用户任务脚本
  const _result = await (async () => {
    // [taskScript 内容在此处执行]
  })();

  return { _r: _result, _l: _logs };
})(__PARAMS__, __CTX__);
//# sourceURL=https://cdn.jsdelivr.net/npm/core-js-bundle@3.37.1/minified.js
```

> **反检测说明**：
>
> - 外层函数为**匿名函数**（消除 `__AutoJS2Task__` 堆栈特征）
> - 中继键名 `REQ_KEY`/`RESP_KEY` 在每次扩展会话启动时随机生成（如 `_6kcmwedyw2m`）
> - 内部变量名（`_stb`、`_logs` 等）每次注入随机化
> - 注入代码末尾附加 `sourceURL` 伪装为合法第三方脚本 URL
> - 结果通过 CDP `awaitPromise: true` 直返，**零 `window` 全局变量污染**
> - 调试模式（`VITE_DEBUG_MODE=true`）下关闭所有混淆，保留可读变量名

**`ctx` 对象结构**（由 Background 构造并传入）：

```typescript
interface TaskContext {
  taskId: string; // 当前任务 ID
  tabId: number; // 当前 Tab ID
  timeout: number | null; // 超时毫秒数，null 表示不超时
}
```

### 4.3 任务脚本示例

以下示例对比了**有 Runtime API 之前**与**有 Runtime API 之后**的写法，体现封装的价值：

```javascript
// 示例：登录 Facebook 的任务脚本（使用 Runtime API，由服务器下发）
const { username, password } = params;

// 1. 纯 DOM 操作：填写用户名（直接操作，无需 CDP）
const emailInput = document.querySelector("#email");
emailInput.value = username;
emailInput.dispatchEvent(new Event("input", { bubbles: true }));

// 2. 仿真鼠标点击密码框（Runtime API：直接传元素，自动计算中心坐标）
const passwordInput = document.querySelector("#pass");
await click(passwordInput);

// 3. 仿真键盘输入密码（Runtime API：直接调用 type）
await type(password);

// 4. 按 Enter 提交（Runtime API：直接调用 press）
await press("Return");

// 5. 等待跳转
await new Promise((r) => setTimeout(r, 2000));

// 6. 截图留证（Runtime API：直接调用）
const img = await screenshot();

// 7. 返回结果
return { success: true, url: location.href, screenshot: img.data };
```

### 4.4 任务脚本的错误处理

任务脚本内部抛出的异常，由 Background 捕获并封装成错误结果返回服务器：

```typescript
// Background 注入执行逻辑（伪代码）
try {
  const result = await executeTaskScript(tab, taskScript, params);
  sendResultToServer({ taskId, success: true, data: result });
} catch (error) {
  sendResultToServer({ taskId, success: false, error: error.message });
}
```

---

## 5. CDP 接口层设计

### 5.1 接口调用格式

任务脚本通过以下统一格式调用所有 CDP 接口：

```typescript
interface CdpInterfaceRequest {
  type: string; // 接口名称（如 'cdp_mouse_click'）
  tabId?: number; // 可选：目标 Tab（默认当前 Tab）
  [key: string]: any; // 接口特定参数
}

interface CdpInterfaceResponse {
  success: boolean;
  data?: any; // 成功时的返回数据
  error?: string; // 失败时的错误信息
}
```

### 5.2 鼠标接口详细规范

```typescript
// cdp_mouse_move — 移动鼠标
{
  type: 'cdp_mouse_move',
  x: number,
  y: number,
  /**
   * 轨迹模拟模式（默认 'none'，任务脚本 hover() 默认覆盖为 'bezier'）：
   *   'none'   — 直接发送单条 Input.dispatchMouseEvent，鼠标瞬间到达目标
   *   'bezier' — 三次贝塞尔曲线 + 随机抖动，多帧发送，模拟人类鼠标轨迹
   */
  simulate?: 'none' | 'bezier',
  /**
   * 'bezier' 模式下每个插值步骤之间的延迟毫秒数，默认 8ms（约 125fps）。
   * 建议范围 6–12ms。
   */
  stepDelayMs?: number,
}

// cdp_mouse_click — 单击
{
  type: 'cdp_mouse_click',
  x: number,
  y: number,
  button: 'left' | 'right' | 'middle',
  clickCount?: number  // 默认 1
}

// cdp_mouse_dblclick — 双击
{ type: 'cdp_mouse_dblclick', x: number, y: number }

// cdp_mouse_wheel_sequence — 拟人滚轮（竖向/横向，多段 Input.dispatchMouseEvent mouseWheel）
// deltaX、deltaY 均可选，但不可全为 0；步数由 hypot(|deltaX|, |deltaY|) 内部推导，调用方不可指定 steps。详见 WIKI-HumanWheel-Design.md §4.2。
{
  type: 'cdp_mouse_wheel_sequence',
  x: number,
  y: number,
  deltaX?: number,
  deltaY?: number,
}
// 返回: { success: true, data?: { eventCount: number } }
```

### 5.3 键盘接口详细规范

```typescript
// cdp_keyboard_type — 输入文本
{ type: 'cdp_keyboard_type', text: string }

// cdp_keyboard_press — 按键（按下+释放）
{ type: 'cdp_keyboard_press', key: string }  // key 为 DOM KeyboardEvent.key 值，如 'Return', 'Tab', 'Escape'

// cdp_keyboard_down — 仅按下
{ type: 'cdp_keyboard_down', key: string }

// cdp_keyboard_up — 仅释放
{ type: 'cdp_keyboard_up', key: string }
```

### 5.4 截图接口详细规范

```typescript
// cdp_screenshot — 截图（视口内或全页）
{
  type: 'cdp_screenshot',
  format?: 'png' | 'jpeg',
  quality?: number,
  captureBeyondViewport?: boolean,  // 注意：需先用 cdp_set_viewport 扩大视口
  clip?: { x: number, y: number, width: number, height: number, scale?: number }
}
// 返回: { success: true, data: string }  // data 为 base64 编码图片

// cdp_screenshot_rect — 区域截图（元素截图快捷方式）
{
  type: 'cdp_screenshot_rect',
  x: number, y: number,
  width: number, height: number,
  format?: 'png' | 'jpeg'
}

// cdp_set_viewport — 设置视口尺寸（全页截图前调用，强制 Chrome 渲染完整页面）
{ type: 'cdp_set_viewport', width: number, height: number, deviceScaleFactor?: number, mobile?: boolean }
// 返回: { success: true }

// cdp_clear_viewport — 恢复默认视口（截图完成后调用）
{ type: 'cdp_clear_viewport' }
// 返回: { success: true }
```

---

## 6. AutoJS2 Runtime API 规范

Runtime API 是 Background 在注入任务脚本时随包装层一并注入的一套高层仿真函数。它的作用是：

- 将底层 `_sendToBackground({type: 'cdp_mouse_click', ...})` 封装为语义清晰的命名函数
- 支持直接传入 **DOM 元素**（自动计算元素中心坐标），无需手动调用 `getBoundingClientRect()`
- 提供统一的参数风格和错误处理，降低任务脚本的编写门槛

> **设计原则**：Runtime API 是语法糖层，不增加任何新的 Background 能力，所有方法最终都调用第 5 节定义的 CDP 接口。

### 6.1 坐标解析约定

以下所有接受位置参数的方法，均支持两种调用形式：

```typescript
// 形式 A：传入 DOM 元素 → 自动取元素可视区域中心点
click(document.querySelector("#btn"));

// 形式 B：传入数值坐标
click(320, 480);
```

内部坐标解析逻辑（注入到包装层）：

```javascript
function _resolvePosition(elementOrX, y) {
  if (elementOrX instanceof Element) {
    const rect = elementOrX.getBoundingClientRect();
    return {
      x: rect.left + rect.width / 2,
      y: rect.top + rect.height / 2,
    };
  }
  return { x: elementOrX, y };
}
```

### 6.2 鼠标仿真 API

```typescript
/**
 * 仿真鼠标左键单击
 * @param elementOrX  DOM 元素 或 X 坐标
 * @param y           Y 坐标（elementOrX 为坐标时必填）
 * @param options     可选：{ button: 'left'|'right'|'middle' }
 */
async function click(
  elementOrX: Element | number,
  y?: number,
  options?: { button?: string },
): Promise<void>;

/**
 * 仿真鼠标左键双击
 */
async function dblclick(
  elementOrX: Element | number,
  y?: number,
): Promise<void>;

/**
 * 仿真鼠标右键单击
 */
async function rightClick(
  elementOrX: Element | number,
  y?: number,
): Promise<void>;

/**
 * 仿真鼠标移动（悬停）
 *
 * @param options.simulate
 *   'bezier'（默认）— 三次贝塞尔曲线 + 随机抖动，模拟人类鼠标轨迹
 *   'none'          — 直接跳跃到目标坐标（单条 CDP 命令，旧行为）
 * @param options.stepDelayMs
 *   'bezier' 模式下每步延迟毫秒数，默认 8ms
 */
async function hover(
  elementOrX: Element | number,
  y?: number,
  options?: { simulate?: "none" | "bezier"; stepDelayMs?: number },
): Promise<void>;
```

**示例：**

```javascript
// 点击一个元素
await click(document.querySelector(".submit-btn"));

// 点击指定坐标
await click(320, 480);

// 右键点击
await rightClick(document.querySelector("#context-area"));

// 悬停触发 tooltip（默认贝塞尔轨迹）
await hover(document.querySelector("[data-tooltip]"));

// 悬停到坐标（默认贝塞尔轨迹）
await hover(500, 300);

// 不模拟轨迹，直接跳跃
await hover(element, undefined, { simulate: "none" });

// 慢速拟人（12ms 步间延迟）
await hover(element, undefined, { simulate: "bezier", stepDelayMs: 12 });
```

> **拟人滚轮（已实现）**：底层 `cdp_mouse_wheel_sequence` 在 Background 内连续发送多条 `Input.dispatchMouseEvent`（`type: mouseWheel`）；Runtime 提供 `humanWheel`、`humanWheelAtElement`、`scrollIntoViewByHumanWheel`。设计说明见 **[WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md)**。

```typescript
/**
 * 在视口坐标处注入多段滚轮；options.deltaX / options.deltaY 至少其一非 0（不可指定步数）
 */
async function humanWheel(
  elementOrX: Element | number,
  y: number | undefined,
  options: { deltaX?: number; deltaY?: number },
): Promise<{ eventCount: number } | void>;

/**
 * 先 hover（默认贝塞尔）再 humanWheel；options.hover 传给 hover
 */
async function humanWheelAtElement(
  el: Element,
  options: {
    deltaX?: number;
    deltaY?: number;
    hover?: { simulate?: "none" | "bezier"; stepDelayMs?: number };
  },
): Promise<any>;

/**
 * 循环 humanWheelAtElement 直至元素与「视口缩进 margin」区域在竖直、水平方向均相交，或达上限。
 * 主文档滚动链上支持竖向 + 横向；单轮优先修正竖直。chunkDeltaX 默认与 chunkDeltaY 一致。
 */
async function scrollIntoViewByHumanWheel(
  el: Element,
  options?: {
    maxIterations?: number;
    chunkDeltaY?: number;
    chunkDeltaX?: number;
    margin?: number;
    timeoutMs?: number;
    hover?: { simulate?: "none" | "bezier"; stepDelayMs?: number };
  },
): Promise<{ iterations: number; visible: boolean }>;
```

### 6.3 键盘仿真 API

```typescript
/**
 * 逐字符输入文本（仿真键盘输入，触发输入检测）
 * @param text  要输入的字符串
 */
async function type(text: string): Promise<void>;

/**
 * 按下并释放一个按键
 * @param key  DOM KeyboardEvent.key 值，如 'Return', 'Tab', 'Escape', 'Backspace'
 */
async function press(key: string): Promise<void>;

/**
 * 仅按下按键（不释放，用于组合键场景）
 */
async function keyDown(key: string): Promise<void>;

/**
 * 仅释放按键
 */
async function keyUp(key: string): Promise<void>;
```

**示例：**

```javascript
// 输入文本
await type("hello@example.com");

// 回车提交
await press("Return");

// 组合键：Ctrl+A 全选
await keyDown("Control");
await press("a");
await keyUp("Control");
```

### 6.4 截图 API

```typescript
/**
 * 全页截图
 * @param options  可选：{ format: 'png'|'jpeg', quality: number }
 * @returns  { data: string }  // base64 编码图片
 */
async function screenshot(options?: {
  format?: "png" | "jpeg";
  quality?: number;
  captureBeyondViewport?: boolean;
  clip?: {
    x: number;
    y: number;
    width: number;
    height: number;
    scale?: number;
  };
}): Promise<{ data: string }>;

/**
 * 对指定 DOM 元素截图（自动计算元素区域）
 * @param element  目标 DOM 元素
 */
async function screenshotElement(
  element: Element,
  options?: { format?: "png" | "jpeg" },
): Promise<{ data: string }>;

/**
 * 设置视口尺寸（全页截图前调用，强制 Chrome 渲染完整页面）
 * 截图完成后须调用 clearViewport() 恢复
 */
async function setViewport(
  width: number,
  height: number,
  options?: { deviceScaleFactor?: number; mobile?: boolean },
): Promise<{ success: true }>;

/**
 * 恢复默认视口（setViewport 配对调用）
 */
async function clearViewport(): Promise<{ success: true }>;
```

**示例：**

```javascript
// 全页截图
const img = await screenshot();
return { screenshot: img.data };

// 截取特定元素
const profileImg = await screenshotElement(
  document.querySelector(".profile-photo"),
);
```

### 6.5 HTTP 请求 API

```typescript
/**
 * 通过 Background 发起 HTTP 请求（不受跨域限制）
 * @param url      请求 URL
 * @param options  可选：{ method, headers, body }
 * @returns  { status, headers, body }
 */
async function httpFetch(
  url: string,
  options?: {
    method?: string;
    headers?: Record<string, string>;
    body?: string;
  },
): Promise<{ status: number; headers: Record<string, string>; body: string }>;
```

**示例：**

```javascript
// 跨域 API 调用（如 Facebook Graph API）
const resp = await httpFetch("https://graph.facebook.com/me", {
  headers: { Authorization: `Bearer ${params.token}` },
});
const data = JSON.parse(resp.body);
```

### 6.6 标签页管理 API

```typescript
/**
 * 创建新标签页并导航
 * @param options.active    是否切换到前台，默认 false（后台创建）
 * @param options.newWindow 是否在新浏览器窗口中打开，默认 false
 * @param options.windowId  在指定窗口中创建（newWindow=false 时有效）
 * @param options.index     在窗口中的位置
 * @param options.pinned    是否固定标签页，默认 false
 * @returns  { tabId: number; windowId?: number }
 */
async function tabCreate(
  url: string,
  options?: {
    active?: boolean;
    newWindow?: boolean;
    windowId?: number;
    index?: number;
    pinned?: boolean;
    /**
     * 导航前预注入的 Cookie 列表（tabId=0 时生效）。
     * Cookie 在首次 HTTP 请求前写入全局 Cookie Store，使页面直接以登录态加载，无需走登录流程。
     * 严格模式：任意 Cookie 注入失败则不创建标签页，任务直接报错。
     * 详见 WIKI-TabCreateWithCookies-Design.md
     */
    cookies?: Array<{
      name: string; // Cookie 名称（必填）
      value: string; // Cookie 值（必填）
      domain?: string; // 作用域（缺省由 url 推断）
      path?: string; // 路径（缺省 "/"）
      secure?: boolean; // 仅 HTTPS（缺省由 url 协议推断）
      httpOnly?: boolean; // 禁止 JS 读取（缺省 false）
      sameSite?: "no_restriction" | "lax" | "strict" | "unspecified";
      expirationDate?: number; // Unix 秒，缺省 Session Cookie
    }>;
  },
): Promise<{ tabId: number; windowId?: number }>;

/**
 * 关闭标签页
 * @param tabId    目标 Tab ID（不传则关闭当前 Tab）
 * @param delayMs  延迟关闭的毫秒数（可选，缺省 0 立即关闭）。
 *                 >0 时后端立即返回、异步延时关闭，支持脚本关闭自己所在 Tab
 *                 后继续执行，或排程一段时间后再销毁 Tab。
 */
async function tabClose(tabId?: number, delayMs?: number): Promise<void>;

/**
 * 查询所有标签页
 * @returns  TabInfo[]
 */
async function tabList(): Promise<
  Array<{ tabId: number; url: string; title: string }>
>;

/**
 * 激活（聚焦）标签页
 */
async function tabActivate(tabId: number): Promise<void>;

/**
 * 从扩展 Cookie Store 读取指定 URL 的 Cookie，返回 Chrome 原始 cookie.Cookie[] 格式。
 * 包含 hostOnly、session、storeId 等完整字段。
 * 若需注入到 tabCreate({ cookies })，请先 .map() 转换为 CookieToSet[]。
 * 详见 WIKI-CookiesGet-Design.md（议题一方案 C / 议题二方案 B / 议题三方案 B）
 */
async function cookiesGet(
  url: string,
  options?: {
    /** 可选 Domain 补充查询（如 ".onestream.live"），与 url 结果合并去重 */
    domain?: string;
    /** 可选名称白名单，只返回名称在列表中的 Cookie */
    names?: string[];
  },
): Promise<chrome.cookies.Cookie[]>;
```

### 6.7 网络日志 API

```typescript
/**
 * 开始收集当前 Tab 的网络请求日志
 */
async function networkLogsInit(): Promise<void>;

/**
 * 获取已收集的网络日志
 * @param options  可选：{ filter, limit, offset, groupByRequest }
 */
async function networkLogsGet(
  options?: NetworkLogsOptions,
): Promise<NetworkLog[]>;

/**
 * 停止收集网络日志
 * @param clear  是否同时清空已收集的日志（默认 false）
 */
async function networkLogsClose(clear?: boolean): Promise<void>;
```

### 6.8 控制台日志 API

```typescript
async function consoleLogsInit(): Promise<void>;
async function consoleLogsGet(
  options?: ConsoleLogsOptions,
): Promise<ConsoleLog[]>;
async function consoleLogsClose(): Promise<void>;
```

### 6.9 源码搜索 API

```typescript
/**
 * 在当前页面所有已加载资源中搜索文本
 * @param query    搜索关键词（支持正则）
 * @param options  可选：{ isRegex, caseSensitive }
 */
async function grepSource(
  query: string,
  options?: { isRegex?: boolean; caseSensitive?: boolean },
): Promise<Array<{ url: string; matchCount: number; matches: any[] }>>;
```

### 6.10 日志收集 API

根据议题 #5 决策（方案 C：混合方式）：

```typescript
/**
 * 收集普通日志（附加到结果中一并返回，不实时上报）
 * @param args  任意可序列化的值
 */
function log(...args: any[]): void;

/**
 * 立即上报错误日志到服务器（不等待任务结束）
 * @param args  任意可序列化的值
 */
async function logError(...args: any[]): Promise<void>;
```

**示例：**

```javascript
log("开始查找登录按钮...");
const btn = document.querySelector("#login-btn");
if (!btn) {
  await logError("登录按钮未找到，当前 URL:", location.href);
  return { success: false, error: "登录按钮未找到" };
}
log("找到按钮，准备点击");
await click(btn);
```

### 6.11 完整 Runtime API 注入结构（伪代码）

```javascript
// Background 生成包装脚本时，将以下 Runtime API 注入到包装层
// 所有方法通过 _sendToBackground 与 Background 通信

const _logs = []; // 普通日志收集器

async function click(elementOrX, y, options = {}) {
  const pos = _resolvePosition(elementOrX, y);
  await _sendToBackground({
    type: "cdp_mouse_click",
    ...pos,
    button: options.button || "left",
  });
}
async function dblclick(elementOrX, y) {
  const pos = _resolvePosition(elementOrX, y);
  await _sendToBackground({ type: "cdp_mouse_dblclick", ...pos });
}
async function rightClick(elementOrX, y) {
  const pos = _resolvePosition(elementOrX, y);
  await _sendToBackground({ type: "cdp_mouse_click", ...pos, button: "right" });
}
async function hover(elementOrX, y, o = {}) {
  const pos = _resolvePosition(elementOrX, y);
  await _sendToBackground({
    type: "cdp_mouse_move",
    ...pos,
    simulate: o.simulate ?? "bezier", // 默认贝塞尔轨迹
    stepDelayMs: o.stepDelayMs,
  });
}
async function type(text) {
  await _sendToBackground({ type: "cdp_keyboard_type", text });
}
async function press(key) {
  await _sendToBackground({ type: "cdp_keyboard_press", key });
}
async function keyDown(key) {
  await _sendToBackground({ type: "cdp_keyboard_down", key });
}
async function keyUp(key) {
  await _sendToBackground({ type: "cdp_keyboard_up", key });
}
async function screenshot(options = {}) {
  return await _sendToBackground({ type: "cdp_screenshot", ...options });
}
async function screenshotElement(element, options = {}) {
  const rect = element.getBoundingClientRect();
  return await _sendToBackground({
    type: "cdp_screenshot_rect",
    x: rect.left,
    y: rect.top,
    width: rect.width,
    height: rect.height,
    ...options,
  });
}
async function setViewport(w, h, options = {}) {
  return await _sendToBackground({
    type: "cdp_set_viewport",
    width: w,
    height: h,
    ...options,
  });
}
async function clearViewport() {
  return await _sendToBackground({ type: "cdp_clear_viewport" });
}
async function httpFetch(url, options = {}) {
  return await _sendToBackground({ type: "http_fetch", url, ...options });
}
async function tabCreate(url, options = {}) {
  return await _sendToBackground({ type: "tab_create", url, ...options });
}
async function tabClose(tabId, delayMs) {
  return await _sendToBackground({ type: "tab_close", tabId, delayMs });
}
async function tabList() {
  return await _sendToBackground({ type: "tab_list" });
}
async function tabActivate(tabId) {
  return await _sendToBackground({ type: "tab_activate", tabId });
}
async function networkLogsInit() {
  return await _sendToBackground({ type: "cdp_network_logs_init" });
}
async function networkLogsGet(options = {}) {
  return await _sendToBackground({ type: "cdp_network_logs_get", ...options });
}
async function networkLogsClose(clear = false) {
  return await _sendToBackground({ type: "cdp_network_logs_close", clear });
}
async function consoleLogsInit() {
  return await _sendToBackground({ type: "cdp_console_logs_init" });
}
async function consoleLogsGet(options = {}) {
  return await _sendToBackground({ type: "cdp_console_logs_get", ...options });
}
async function consoleLogsClose() {
  return await _sendToBackground({ type: "cdp_console_logs_close" });
}
async function grepSource(query, options = {}) {
  return await _sendToBackground({
    type: "cdp_grep_source",
    query,
    ...options,
  });
}
function log(...args) {
  _logs.push({
    level: "info",
    time: Date.now(),
    message: args.map(String).join(" "),
  });
}
async function logError(...args) {
  const message = args.map(String).join(" ");
  _logs.push({ level: "error", time: Date.now(), message });
  await _sendToBackground({
    type: "task_log_error",
    taskId: ctx.taskId,
    message,
  });
}
```

---

## 7. 任务超时机制

### 7.1 设计目标

- 服务器下发任务时可选携带 `timeout` 字段（毫秒），超时后 Background 向服务器上报超时错误
- 默认不设超时（`timeout` 为 `null` 或不传）
- 任务脚本可通过 `ctx.signal`（`AbortSignal`）感知超时并主动取消耗时操作（如 `fetch`、循环等待）

### 7.2 超时参数

在服务器下发的 Task 消息中增加 `timeout` 字段：

```typescript
interface TaskDownloadMessage {
  type: "task";
  data: {
    taskId: string;
    tabId: number;
    taskScript: string;
    params: Record<string, any>;
    timeout?: number; // ← 新增：超时毫秒数，不传或 0 表示不限时
  };
}
```

### 7.3 Background 侧实现

Background 使用 CDP `Runtime.evaluate` 的 `awaitPromise: true` 模式直接等待 Promise 结果。超时在**注入脚本内部**通过 `Promise.race` 实现，无需外部轮询。详见 [WIKI-AntiDetect-Design.md](./WIKI-AntiDetect-Design.md)。

> **历史说明**：以下旧版伪代码保留供参考，实际实现已改为 `awaitPromise` + 内部 `Promise.race` 模式。

旧版使用外部 `Promise.race` + `AbortController` 实现超时控制：

```typescript
// task/injector.ts（伪代码）
async function runTask(tabId: number, task: TaskPayload) {
  const { taskId, taskScript, params, timeout } = task;

  // 构造 AbortController，用于超时时触发 signal.abort()
  const controller = new AbortController();

  // 构造传入任务脚本的 ctx
  const ctx: TaskContext = {
    taskId,
    tabId,
    signal: controller.signal,
    timeout: timeout ?? null,
  };

  const executionPromise = injectScript(tabId, taskScript, params, ctx);

  let timeoutHandle: ReturnType<typeof setTimeout> | null = null;
  const timeoutPromise =
    timeout && timeout > 0
      ? new Promise<never>((_, reject) => {
          timeoutHandle = setTimeout(() => {
            controller.abort(); // 触发 ctx.signal.abort()
            reject(
              new TaskTimeoutError(
                `Task ${taskId} timed out after ${timeout}ms`,
              ),
            );
          }, timeout);
        })
      : null;

  try {
    const result = timeoutPromise
      ? await Promise.race([executionPromise, timeoutPromise])
      : await executionPromise;

    sendResultToServer({
      taskId,
      success: true,
      result,
      logs: result.__logs__,
    });
  } catch (error) {
    const isTimeout = error instanceof TaskTimeoutError;
    sendResultToServer({
      taskId,
      success: false,
      error: error.message,
      timedOut: isTimeout,
    });
  } finally {
    if (timeoutHandle) clearTimeout(timeoutHandle);
  }
}
```

### 7.4 任务脚本侧响应超时

任务脚本可通过 `ctx.signal` 主动配合取消（可选，编写良好的任务脚本应支持）：

```javascript
// 方式一：fetch 原生支持 AbortSignal
const resp = await fetch("https://api.example.com/data", {
  signal: ctx.signal,
});

// 方式二：循环等待中主动检查
async function waitForElement(selector, interval = 500) {
  while (true) {
    if (ctx.signal.aborted) throw new Error("Task cancelled");
    const el = document.querySelector(selector);
    if (el) return el;
    await new Promise((r) => setTimeout(r, interval));
  }
}

// 方式三：监听 abort 事件
ctx.signal.addEventListener("abort", () => {
  log("任务被取消");
});
```

> **注意**：`ctx.signal` 是"建议性"的——即使任务脚本不响应 `signal`，Background 在超时后也会向服务器上报超时错误并停止等待。但任务脚本内正在运行的 JavaScript 微任务无法被强制终止，它会在后台自然执行完毕（结果被丢弃）。

### 7.5 超时结果消息格式

```typescript
// 超时时服务器收到的结果消息
interface TaskResultMessage {
  type: "task";
  data: {
    taskId: string;
    success: false;
    error: string; // 如 "Task abc123 timed out after 30000ms"
    timedOut: true; // 明确标记是超时（区别于其他错误）
    logs?: LogEntry[]; // 超时前已收集的日志
  };
}
```

### 7.6 超时场景示例

```typescript
// 服务器下发：30 秒超时的任务
{
  type: 'task',
  data: {
    taskId: 'task_001',
    tabId: 1234,
    timeout: 30000,     // 30 秒
    taskScript: '...',
    params: {}
  }
}

// 不设超时的任务（默认）
{
  type: 'task',
  data: {
    taskId: 'task_002',
    tabId: 1234,
    // timeout 不传，Background 不设超时
    taskScript: '...',
    params: {}
  }
}
```

---

## 8. 消息传递协议

### 8.1 消息流向总览

```
服务器
  │ ① WSMessage{type:'task', data:{taskId, tabId, taskScript, params}}
  ▼
Background
  │ ② browser.tabs.executeScript(tabId, wrappedTaskScript)
  ▼
网页上下文（任务脚本运行中）
  │ ③ chrome.runtime.sendMessage({type:'cdp_mouse_click', x, y})  [CDP 调用]
  ▼
Background（CDP 接口层）
  │ ④ browser.debugger.sendCommand(tabId, 'Input.dispatchMouseEvent', ...)
  ▼
Chrome DevTools Protocol
  │ ⑤ CDP 结果返回
  ▼
Background
  │ ⑥ sendResponse({success: true})  [返回给任务脚本]
  ▼
网页上下文（继续执行）
  │ ⑦ chrome.runtime.sendMessage({type:'task_result', taskId, result})
  ▼
Background
  │ ⑧ WSMessage{type:'task', data:{taskId, result}}
  ▼
服务器
```

### 8.2 Background 消息路由表

Background 的 `browser.runtime.onMessage` 处理以下消息类型（来自 Content Script 中继的任务脚本请求，以及来自 Popup 的管理请求）：

| 消息类型                   | 来源           | 处理方式                                                                                                                                                                                                                                          |
| -------------------------- | -------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| `cdp_mouse_move`           | 任务脚本       | `simulate:'none'` → 单条 `Input.dispatchMouseEvent`；`simulate:'bezier'` → 三次贝塞尔插值，多帧逐步发送 `Input.dispatchMouseEvent`                                                                                                                |
| `cdp_mouse_click`          | 任务脚本       | 调用 CDP `Input.dispatchMouseEvent`                                                                                                                                                                                                               |
| `cdp_mouse_dblclick`       | 任务脚本       | 调用 CDP `Input.dispatchMouseEvent` ×2                                                                                                                                                                                                            |
| `cdp_mouse_wheel_sequence` | 任务脚本       | 单次中继内多次 `Input.dispatchMouseEvent`（mouseWheel，拟人滚轮，步数由 `hypot(\|deltaX\|,\|deltaY\|)` 推导）；详见 [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md)                                                                      |
| `cdp_keyboard_type`        | 任务脚本       | 调用 CDP `Input.insertText`                                                                                                                                                                                                                       |
| `cdp_keyboard_press`       | 任务脚本       | 调用 CDP `Input.dispatchKeyEvent` ×2                                                                                                                                                                                                              |
| `cdp_keyboard_down`        | 任务脚本       | 调用 CDP `Input.dispatchKeyEvent(keyDown)`                                                                                                                                                                                                        |
| `cdp_keyboard_up`          | 任务脚本       | 调用 CDP `Input.dispatchKeyEvent(keyUp)`                                                                                                                                                                                                          |
| `cdp_screenshot`           | 任务脚本       | 调用 CDP `Page.captureScreenshot`（支持 `clip`、`captureBeyondViewport`）                                                                                                                                                                         |
| `cdp_screenshot_rect`      | 任务脚本       | 调用 CDP `Page.captureScreenshot(clip)`                                                                                                                                                                                                           |
| `cdp_set_viewport`         | 任务脚本       | 调用 CDP `Emulation.setDeviceMetricsOverride`（全页截图前扩大视口）                                                                                                                                                                               |
| `cdp_clear_viewport`       | 任务脚本       | 调用 CDP `Emulation.clearDeviceMetricsOverride`（恢复默认视口）                                                                                                                                                                                   |
| `http_fetch`               | 任务脚本       | Background 发起 `fetch`（绕过跨域限制）                                                                                                                                                                                                           |
| `tab_create`               | 任务脚本       | `chrome.tabs.create` / `chrome.windows.create` 创建标签页或新窗口；支持 `active`、`newWindow`、`cookies` 参数（`cookies` 在导航前预写 Cookie Store，绕过登录页，见 [WIKI-TabCreateWithCookies-Design.md](./WIKI-TabCreateWithCookies-Design.md)） |
| `tab_close`                | 任务脚本       | `chrome.tabs.remove` 关闭标签页                                                                                                                                                                                                                   |
| `tab_list`                 | 任务脚本       | `chrome.tabs.query` 查询所有标签页                                                                                                                                                                                                                |
| `tab_activate`             | 任务脚本       | `chrome.tabs.update({active:true})` 激活标签页                                                                                                                                                                                                    |
| `cookies_get`              | 任务脚本       | `chrome.cookies.getAll({ url })` + 可选 `{ domain }` 补充查询（合并去重），可选 `names` 白名单过滤，返回 Chrome 原始 `cookie.Cookie[]`；详见 [WIKI-CookiesGet-Design.md](./WIKI-CookiesGet-Design.md)                                             |
| `cdp_network_logs_init`    | 任务脚本       | Network.enable，开始收集网络日志                                                                                                                                                                                                                  |
| `cdp_network_logs_get`     | 任务脚本       | 返回已收集的网络日志                                                                                                                                                                                                                              |
| `cdp_network_logs_close`   | 任务脚本       | Network.disable，停止收集                                                                                                                                                                                                                         |
| `cdp_console_logs_init`    | 任务脚本       | Runtime.enable，开始收集控制台日志                                                                                                                                                                                                                |
| `cdp_console_logs_get`     | 任务脚本       | 返回已收集的控制台日志                                                                                                                                                                                                                            |
| `cdp_console_logs_close`   | 任务脚本       | 停止收集控制台日志                                                                                                                                                                                                                                |
| `cdp_grep_source`          | 任务脚本       | Debugger.searchInContent 搜索页面资源                                                                                                                                                                                                             |
| `task_log_error`           | 任务脚本       | 立即通过 WebSocket 上报错误日志给服务器                                                                                                                                                                                                           |
| `task_result`              | 任务脚本       | 通过 WebSocket 转发任务结果给服务器                                                                                                                                                                                                               |
| `get_node_profile`         | Popup          | 读取 storage 返回节点配置                                                                                                                                                                                                                         |
| `update_node_profile`      | Popup          | 写入 storage 更新节点配置                                                                                                                                                                                                                         |
| `content_script_loaded`    | Content Script | 触发初始化；返回会话级随机中继键（`relayKeys`）                                                                                                                                                                                                   |
| `relay_from_page`          | Content Script | 中继任务脚本的 `window.postMessage` 请求（键名随机化）                                                                                                                                                                                            |

### 8.3 Content Script 的角色与中继机制

AutoJS2 中 Content Script 的职责**大幅精简**，保留以下内容：

1. **隐藏 WebDriver 标记**：`Object.defineProperty(navigator, 'webdriver', ...)` 防检测
2. **通知 Background 页面已加载**：发送 `content_script_loaded` 消息，Background 据此确保 CDP 已附加到该 Tab
3. **中继任务脚本的 CDP 调用**（议题 #2 决策：方案 B）：

由于任务脚本运行在网页上下文，无法直接调用 `chrome.runtime.sendMessage`，需要通过 Content Script 中继。

> **反检测改造**：中继键名不再使用固定的 `__autojs2_request__` / `__autojs2_response__`，而是在每次扩展会话启动时由 Background 随机生成（如 `_6kcmwedyw2m`），通过 `content_script_loaded` 响应传递给 Content Script。详见 [WIKI-AntiDetect-Design.md](./WIKI-AntiDetect-Design.md)。

```
任务脚本（网页上下文）
  │ window.postMessage({[随机REQ_KEY]: reqId, type: 'cdp_mouse_click', ...})
  ▼
Content Script（中继层，持有会话级随机键名）
  │ chrome.runtime.sendMessage({type: 'relay_from_page', reqId, payload: ...})
  ▼
Background（处理 CDP 请求，返回 sendResponse）
  ▼
Content Script
  │ window.postMessage({[随机RESP_KEY]: reqId, result})
  ▼
任务脚本（内部通信函数的 Promise resolve）
```

Content Script 中继代码（核心逻辑）：

```javascript
// content.ts — 中继键名从 background 动态获取
browser.runtime.sendMessage({ type: "content_script_loaded" }).then((resp) => {
  if (resp?.relayKeys) setupRelay(resp.relayKeys.req, resp.relayKeys.resp);
});

function setupRelay(reqKey, respKey) {
  window.addEventListener("message", async (event) => {
    if (event.source !== window) return;
    if (!event.data || !(reqKey in event.data)) return;

    const reqId = event.data[reqKey];
    const { [reqKey]: _, ...message } = event.data;
    const result = await chrome.runtime.sendMessage({
      type: "relay_from_page",
      reqId,
      payload: message,
    });
    window.postMessage({ [respKey]: reqId, result }, "*");
  });
}
```

AutoJS2 中 Content Script 的职责**大幅精简**，仅保留：

1. **隐藏 WebDriver 标记**：`Object.defineProperty(navigator, 'webdriver', ...)` 防检测
2. **通知 Background 页面已加载**：发送 `content_script_loaded` 消息，Background 据此确保 CDP 已附加到该 Tab
3. **不再处理任何自动化辅助逻辑**（第一代中的 `scroll_into_view`、`get_attribute` 等全部废弃，这些操作在任务脚本中直接用 DOM API 完成）

---

## 9. WebSocket 通信协议

### 9.1 消息类型

AutoJS2 的 WebSocket 消息类型比第一代大幅简化：

| 消息类型             | 方向          | 描述                                               |
| -------------------- | ------------- | -------------------------------------------------- |
| `login`              | 客户端→服务器 | 节点登录认证                                       |
| `login`              | 服务器→客户端 | 登录响应                                           |
| `heartbeat`          | 双向          | 连接保活                                           |
| `task`               | 服务器→客户端 | 下发自动化任务脚本                                 |
| `task`               | 客户端→服务器 | 任务执行结果回传                                   |
| `task_cancel`        | 服务器→客户端 | 取消持久化任务                                     |
| `task_cancel`        | 客户端→服务器 | 取消结果确认                                       |
| `task_reinject`      | 客户端→服务器 | 持久化任务重注入通知                               |
| `task_log`           | 客户端→服务器 | 任务实时错误日志                                   |
| `task_script_put`    | 服务器→客户端 | 登记/覆盖命名任务脚本（需已登录）                  |
| `task_script_put`    | 客户端→服务器 | 操作结果（`success` / `error`），回传须带顶层 `id` |
| `task_script_delete` | 服务器→客户端 | 按 `taskType` 删除（需已登录）                     |
| `task_script_delete` | 客户端→服务器 | 操作结果，回传须带顶层 `id`                        |
| `task_script_list`   | 服务器→客户端 | 请求已登记脚本摘要列表                             |
| `task_script_list`   | 客户端→服务器 | 摘要列表（无完整 `source`），回传须带顶层 `id`     |
| `extension_reload`   | 服务器→客户端 | 远程重新加载扩展                                   |
| `extension_reload`   | 客户端→服务器 | 重载确认（发送后立即重载）                         |
| `error`              | 服务器→客户端 | 服务器错误通知                                     |

> **注意**：第一代的 `instructions` 类型和 `http` 类型在 AutoJS2 中被 `task` 类型统一替代。HTTP 请求如果需要，由任务脚本内部的 `fetch` 直接发起（见议题 #3）。

> **Center MCP 兼容性**：通过 Center MCP（`control_send` 工具）发送消息时，Center 会在消息顶层自动注入 `id` 字段，并通过 `RoundTrip` 机制按该 `id` 等待匹配回包。因此 **`task`、`task_cancel`、`extension_reload`、`task_script_put`、`task_script_delete`、`task_script_list`** 的客户端回传消息均须将原始请求的顶层 `id` 原样写回，否则 Center 会超时。`task` 回传由 `WebSocketService` 的 `taskWsIdMap` 处理；`task_script_*` 回传在对应处理器中直接带上 `msg.id`（见 `src/entrypoints/background/websocket/service.ts`）。

### 9.2 Task 消息格式

> **`id` 字段说明**：每条 WebSocket 消息均可携带顶层 `id` 字段。当通过 **Center MCP** 收发消息时，Center 会在发出前自动注入 `id`，并通过 `RoundTrip` 机制按 `id` 匹配回包——因此 **客户端回传结果时必须将原始请求的 `id` 原样写回顶层**。`WebSocketService` 内部使用 `taskWsIdMap`（`taskId → 请求顶层 id`）记录映射，确保异步回包能正确携带 id。通过普通 Center WebSocket 转发（非 MCP）时，id 由控制端自行决定是否使用。

> **`tabId` 取值说明**：
> | tabId 值 | 行为 |
> |---------|------|
> | `-1` | 使用当前活跃标签页 |
> | `0` | **新建标签页**——Background 根据 `tabOptions` 调用 `browser.tabs.create()` 或 `browser.windows.create()` 创建标签页，指定 `url` 时等待页面加载完成（确保 Content Script 中继就绪），然后在该新标签页内注入任务脚本。结果回传中额外携带 `tabId`（及 `windowId`）供服务器记录。 |
> | `> 0` | 使用指定 Tab ID |

```typescript
// 服务器下发任务
interface TaskDownloadMessage {
  type: "task";
  id?: string; // 顶层消息 id；Center MCP 模式下由 Center 注入，回传结果时须原样带回
  data: {
    taskId: string; // 任务唯一标识
    tabId: number; // 目标 Tab ID（-1 = 当前活跃 Tab；0 = 新建标签页）
    tabOptions?: {
      // tabId=0 时的标签页创建选项
      url?: string; //   初始 URL（缺省 about:blank）
      active?: boolean; //   是否立即置于前台（默认 false）
      newWindow?: boolean; //   是否在新浏览器窗口中打开（默认 false）
      windowId?: number; //   在指定窗口中创建（newWindow=false 时有效）
      index?: number; //   在窗口中的位置
      pinned?: boolean; //   是否固定标签页
      autoClose?: boolean; //   任务结束后（成功/失败/超时）由 injector 自动关闭（默认 false）
      //   在 sendResult 上报后立即执行；与 persistent:true 互斥
      // ── Cookie 预注入（见 WIKI-TabCreateWithCookies-Design.md）─────────────────
      cookies?: Array<{
        //   导航前预注入 Cookie，绕过登录页，使页面直接以登录态加载
        name: string; //   必填
        value: string; //   必填
        domain?: string; //   缺省从 url 推断
        path?: string; //   缺省 "/"
        secure?: boolean; //   缺省由 url 协议推断
        httpOnly?: boolean; //   缺省 false
        sameSite?: "no_restriction" | "lax" | "strict" | "unspecified";
        expirationDate?: number; //   Unix 秒，缺省 Session Cookie
      }>;
    };
    // 以下三选一语义：非空 taskScript 优先；否则须为已注册的 taskType
    taskScript?: string; // 内联任务脚本；存在且非空时忽略 taskType
    taskType?: string; // 已登记类型（见 task_script_put）；与空 taskScript 联用
    expectedContentHash?: string; // 可选，须与登记脚本 SHA-256 一致
    params: Record<string, any>; // 传递给任务脚本的参数
    timeout?: number; // 超时毫秒数（不传或 0 = 不限时）
    persistent?: boolean;
    persistentOptions?: Partial<PersistentOptions>;
  };
}

// 客户端上报结果（正常完成）
interface TaskResultMessage {
  type: "task";
  id?: string; // 原样回传请求的顶层 id（Center MCP RoundTrip 必须）
  data: {
    taskId: string;
    success: boolean;
    result?: any; // 任务脚本 return 的值
    error?: string; // 失败时的错误信息
    timedOut?: boolean; // true 表示是超时错误
    logs?: LogEntry[]; // 普通日志（随结果返回）
    tabId?: number; // 当请求 tabId=0（新建标签页）时，回传实际创建的 Tab ID
    windowId?: number; // 当 tabOptions.newWindow=true 时，回传新建窗口 ID
  };
}

// 客户端实时上报错误日志（任务执行中，无需 id）
interface TaskLogErrorMessage {
  type: "task_log";
  data: {
    taskId: string;
    level: "error";
    message: string;
    time: number;
  };
}

// 服务器下发取消持久化任务
interface TaskCancelRequest {
  type: "task_cancel";
  id?: string; // Center MCP 模式下由 Center 注入
  data: {
    taskId: string;
    tabId?: number;
  };
}

// 客户端确认取消
interface TaskCancelAck {
  type: "task_cancel";
  id?: string; // 原样回传请求的顶层 id
  data: {
    taskId: string;
    success: boolean;
    error?: string;
  };
}

interface LogEntry {
  level: "info" | "error";
  message: string;
  time: number;
}
```

### 9.3 Extension Reload 消息格式

用于远程触发扩展重新加载，常用于自动化调试场景（代码更新后远程刷新扩展）。

```typescript
// 服务器下发重载命令
interface ExtensionReloadRequest {
  type: "extension_reload";
  id?: string; // Center MCP 模式下由 Center 注入
  data?: {};
}

// 客户端确认后立即重载（含 id 回传）
interface ExtensionReloadAck {
  type: "extension_reload";
  id?: string; // 原样回传请求的顶层 id
  data: {
    status: "reloading";
  };
}
```

**行为说明：**

- 客户端收到后先回复确认消息（含原始 `id`），200ms 后调用 `chrome.runtime.reload()` 重新加载扩展
- 重载后扩展完整重启：Service Worker 重新执行、WebSocket 自动重连、所有内存状态清空
- 重载期间正在运行的任务（包括持久化任务注册）将全部丢失
- 通过 Center MCP 发送时建议使用 `no_wait: true`，因为扩展重载后连接已断开无法收到确认

### 9.4 登录与心跳（与第一代保持一致）

不变，沿用第一代协议。

---

## 10. 与 AutoJS 第一代的功能对比

### 10.1 功能迁移分析

| 第一代功能模块                         | AutoJS2 处理方式                 | 说明                                           |
| -------------------------------------- | -------------------------------- | ---------------------------------------------- |
| `WebSocketConnector` 连接管理          | ✅ 保留在 Background             | 核心基础设施                                   |
| 登录（Login）                          | ✅ 保留在 Background             | 核心功能                                       |
| 心跳（Heartbeat）                      | ✅ 保留在 Background             | 核心功能                                       |
| CDP 鼠标/键盘/截图                     | ✅ 保留在 Background（作为接口） | 提供给任务脚本调用                             |
| `InstructionManager`（FIFO 队列）      | ❌ 废弃                          | 任务脚本内部用 `async/await` 管控执行顺序      |
| `InstructionResultManager`（结果存储） | ❌ 废弃                          | 任务执行结束后直接返回，不需要存储             |
| `ElementManager`（元素 ID 标记）       | ❌ 废弃                          | 任务脚本直接操作 DOM，不需要跨消息传递元素引用 |
| 13 种 Instruction 实现类               | ❌ 废弃                          | 对应逻辑迁移为服务器下发的任务脚本             |
| `InstructionExecutor`（指令调度）      | ❌ 废弃                          | 任务脚本内部自行控制执行流程                   |
| `HttpExecutor`（HTTP 请求）            | ⚠️ 见议题 #3                     | 可由任务脚本直接 `fetch`，无需 Background 代理 |
| CDP 网络日志收集                       | ⚠️ 见议题 #4                     | 是否保留由议题决定                             |
| CDP 控制台日志收集                     | ⚠️ 见议题 #4                     | 是否保留由议题决定                             |
| `grep_source`（源码搜索）              | ⚠️ 见议题 #4                     | 特殊 CDP 能力，是否作为接口暴露                |
| `create_tab_and_navigate`              | ⚠️ 见议题 #6                     | 标签页管理权是否下沉到任务脚本                 |
| `close_tab`                            | ⚠️ 见议题 #6                     | 同上                                           |
| Popup UI                               | ⚠️ 见议题 #7                     | 可大幅简化                                     |
| Content Script 辅助功能                | ❌ 废弃                          | 所有辅助逻辑迁移到任务脚本内部                 |

### 10.2 Background 代码量对比预估

| 模块               | 第一代行数（估算）            | AutoJS2 行数（估算）      |
| ------------------ | ----------------------------- | ------------------------- |
| WebSocket 连接管理 | ~300 行                       | ~300 行（不变）           |
| CDP 接口层         | ~400 行（CdpExecutor）        | ~200 行（仅暴露少数接口） |
| 指令系统           | ~800 行（13 种指令 + 管理器） | 0 行（废弃）              |
| 消息路由           | ~150 行                       | ~60 行                    |
| 初始化 & 事件监听  | ~100 行                       | ~60 行                    |
| **合计**           | **~1750 行**                  | **~620 行**               |

---

## 11. 目录结构规划

```
autojs2/
├── WIKI.md                         # 本文档
├── wxt.config.ts                   # WXT 配置（与第一代基本一致）
├── package.json
├── .env
│
└── src/
    ├── consts/
    │   └── index.ts                # 常量（WebSocket URL、超时默认值等）
    ├── managers/
    │   └── NodeManager.ts          # 节点配置管理（node_name 自动检测 BitBrowser 序号）
    ├── types/
    │   ├── index.ts                # 统一导出
    │   ├── websocket_message.ts    # WS 消息类型（简化版）
    │   ├── cdp_interface.ts        # CDP 接口请求/响应类型
    │   ├── task.ts                 # 任务下发/结果/日志消息类型（含 timeout 字段）
    │   └── node.ts                 # NodeProfile
    │
    └── entrypoints/
        ├── background.ts           # Background 入口（极简）
        ├── content.ts              # Content Script（防检测 + 通知 + 中继）
        ├── popup/
        │   └── App.vue             # Popup UI（极简：连接状态 + 节点信息 + WS 日志）
        │
        └── background/
            ├── websocket/
            │   ├── connector.ts    # WebSocket 连接（与第一代基本一致）
            │   └── service.ts      # 消息路由 & 服务协调
            ├── cdp/
            │   ├── executor.ts     # CDP 命令执行（底层，wraps browser.debugger.sendCommand）
            │   └── interface.ts    # 面向任务脚本的 CDP 接口路由层
            └── task/
                ├── injector.ts     # 任务脚本注入执行器（含超时控制）
                └── runtime.ts      # Runtime API 代码生成（生成注入到包装层的 JS 字符串）
```

---

## 12. 开放议题（待决策）

以下议题需要您确认后方可定稿，请在各议题下修改或追加您的决策。

---

### 议题 #1：任务脚本的注入方式

**问题**：服务器下发的任务脚本如何注入到目标网页上下文执行？

**方案 A**：使用 `browser.tabs.executeScript`（Manifest V3 中为 `chrome.scripting.executeScript`）

- 优点：干净隔离，每次执行独立作用域
- 缺点：每次执行都是一次性的，任务脚本的局部变量不能跨次调用保留

> **您的决策**：选择方案 A（`chrome.scripting.executeScript`，每次执行独立隔离）

**⚠️ 请决策：选择哪种注入方式？**

> **您的决策**：_待填写_

---

### 议题 #2：`SendMessageToBackgroundScript` 的实现机制

**问题**：任务脚本运行在网页上下文，如何调用 Background？

> 需要通过内容脚本中继

**当前方案**（方案 A）：使用 `chrome.runtime.sendMessage`

- 任务脚本内置 `SendMessageToBackgroundScript` 函数封装
- Background 的 `runtime.onMessage` 处理 CDP 接口请求
- 需要任务脚本知道 Extension ID（注入时由 Background 传入）

**方案 B**（选定）：通过 Content Script 中继

- 任务脚本通过 `window.postMessage` 通知 Content Script
- Content Script 再通过 `runtime.sendMessage` 转发给 Background
- 优点：更标准；缺点：多一层中继，延迟略高

**⚠️ 请务必通过内容脚本中继（方案 B）实现**。

> **您的决策**：内容脚本中继，选择方案 B

---

### 议题 #3：HTTP 请求能力的归属

**问题**：第一代有 `HttpExecutor`，允许服务器通过 WebSocket 触发 HTTP 请求（由 Background 发出）。AutoJS2 中是否还需要这个能力？

**分析**：

- 任务脚本运行在网页上下文，可以直接使用 `fetch` 发起 HTTP 请求（受当前网页的跨域限制）
- Background 的 `fetch` 不受跨域限制
- 如果自动化任务中需要访问跨域接口（如 Facebook Graph API），则仍需要 Background 代理

**方案 A**：废弃 HttpExecutor，任务脚本直接 `fetch`（只能访问同域或有 CORS 的接口）  
**方案 B**：保留一个轻量 HTTP 接口，供任务脚本调用，绕过 CORS：

```javascript
await SendMessageToBackgroundScript({
  type: "http_fetch",
  url,
  method,
  headers,
  body,
});
```

**⚠️ 请决策：是否在 CDP 接口层保留 `http_fetch` 能力？**

> **您的决策**：选择方案 B，需要保留 http 接口

---

### 议题 #4：高级 CDP 能力是否保留

第一代 `CdpExecutor` 包含以下能力，AutoJS2 是否继续提供？

| 能力                             | 是否保留 | 说明                               |
| -------------------------------- | -------- | ---------------------------------- |
| 网络日志收集（Network Events）   | 保留     | 任务脚本仍可能需要读取网络请求数据 |
| 控制台日志收集（Console Events） | 保留     | 需要捕获页面 console.log           |
| 源码搜索（grep_source）          | 保留     | 继续提供源码搜索能力               |
| 标签页创建与导航                 | 保留     | 标签页创建、导航及关闭能力均需保留 |

**⚠️ 决策：以上高级 CDP 能力均需保留，并应包括标签页关闭能力。**

> **您的决策**：全部保留，并明确需支持标签页关闭

---

### 议题 #5：任务脚本日志上报

**问题**：任务脚本执行过程中如何记录和上报日志？

**方案 A**：任务脚本内部收集日志（数组），执行完毕后随结果一起返回

```javascript
const logs = [];
logs.push("开始查找元素...");
// ... 执行逻辑 ...
return { success: true, result: data, logs };
```

**方案 B**：提供 `SendMessageToBackgroundScript({type: 'log', message})` 实时上报日志

- 优点：实时性好
- 缺点：增加消息次数

**方案 C**：混合，错误日志实时上报，普通日志随结果返回

**⚠️ 请决策：选择哪种日志上报方式？**

> **您的决策**：选择方案 C，采用混合方式——错误日志实时通过 `SendMessageToBackgroundScript` 上报，普通日志由任务脚本内部收集，随执行结果一起返回。

---

### 议题 #6：标签页管理权归属

**问题**：第一代 Background 有 `create_tab_and_navigate`、`close_tab`、`list_targets`、`activate_tab` 能力。AutoJS2 中这些功能如何处理？

**分析**：

- `chrome.tabs.*` API 只能在 Background（或有权限的 content script）中调用
- 任务脚本（网页上下文）无法直接管理标签页
- 需要继续通过 Background 提供标签页管理接口

**方案**：将所有这些标签页管理相关接口（包括新建标签页、关闭标签、查询标签页、激活标签页等）全部暴露给任务脚本，即任务脚本可直接通过 Background CDP 通道调用这些能力。

```javascript
// 在任务脚本中直接调用
await SendMessageToBackgroundScript({ type: "tab_create", url: "https://..." });
await SendMessageToBackgroundScript({ type: "tab_close", tabId: 123 });
await SendMessageToBackgroundScript({ type: "tab_list" });
await SendMessageToBackgroundScript({ type: "tab_activate", tabId: 123 });
```

**⚠️ 决策：这些接口也都暴露给任务脚本。**

> **您的决策**：同意，将这些标签页管理接口全部通过 Background 暴露给任务脚本调用。

---

### 议题 #7：Popup UI 的保留程度

**问题**：第一代 Popup 包含执行日志展示和指令配置界面。AutoJS2 是否还需要 Popup？

**分析**：

- AutoJS2 不再有指令系统，指令配置界面不再需要
- 可保留一个极简 Popup，仅展示：连接状态、节点信息、WebSocket 日志

**⚠️ 请决策：Popup 保留什么功能？**

> **您的决策**：极简 Popup，仅保留以下内容：连接状态、连接信息、节点信息、WebSocket 日志。

---

### 议题 #8：多标签页任务并发模型

**问题**：第一代支持多个 tabId 并发执行指令（每个 tabId 独立 `runTabLoop`）。AutoJS2 的任务脚本是否支持多标签页并发？

**分析**：

- 每个任务脚本指定一个 `tabId`，Background 将其注入到对应 Tab
- 不同 Tab 的任务天然并发（各 Tab 独立进程）
- 同一 Tab 内如果接收多个任务，可能存在并发冲突

**方案 A**：同一 Tab 内任务串行（Background 维护一个简单的 per-tab 任务队列）  
**方案 B**：同一 Tab 内任务并发（由服务器自行控制，不下发冲突任务）  
**方案 C**：同一 Tab 内任务可配置（每个任务带 `concurrent: boolean` 标记）

**⚠️ 请决策：选择哪种并发模型？**

> **您的决策**：选择方案B，同一 Tab 内任务并发，由服务器自行控制任务下发，不下发会冲突的并发任务。

---

### 议题 #9：节点名称更新（update_node_name）

**问题**：第一代 CdpExecutor 中有 `update_node_name` 功能，会将节点名称写入 Cookie。AutoJS2 是否保留？

**⚠️ 请决策：是否保留 `update_node_name` 功能？**

> **您的决策**：不保留

---

## 13. 关联设计文档（扩展阅读）

以下文档为专项方案或补丁说明，**正文以本节链接为准**；与主文档冲突时，除非另有说明，以主文档版本号与修订历史较新者为准。

| 文档                                                                       | 说明                                                                                                                                                                                      |
| -------------------------------------------------------------------------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md) | 任务脚本按 `taskType` 注册与复用、`task_script_*` WebSocket 消息、持久化与鉴权；**已定稿且已实现**（`src/entrypoints/background/task/script-registry.ts` 等）。                           |
| [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md)                   | **拟人滚轮输入**（Human Wheel）：**v1.0 已定稿且已实现**（`cdp_mouse_wheel_sequence`、`humanWheel*`；含 `deltaX`/`deltaY` 与 `scrollIntoViewByHumanWheel` 主文档横向）；iframe 等待二期。 |

### 13.2 任务脚本注册表（已知问题跟踪）

代码审查中记录的改进项已单独成文，**不修改代码**，仅作跟踪；关闭某项时请在文档内更新状态。

| 文档                                                                                   | 状态                                             |
| -------------------------------------------------------------------------------------- | ------------------------------------------------ |
| [WIKI-TaskScript-Registry-Known-Issues.md](./WIKI-TaskScript-Registry-Known-Issues.md) | 📋 **已文档化 · 待处理**（R-01～R-08，详见该文） |

### 13.3 拟人滚轮（Human Wheel）

| 文档                                                     | 状态                                                                                                                                                                           |
| -------------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------ |
| [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md) | ✅ **v1.0 已定稿且已实现**：方案 B；§4.2；Runtime `humanWheel` / `humanWheelAtElement` / `scrollIntoViewByHumanWheel`（竖向 + 主文档横向，`chunkDeltaX`）。说明见 §5.2、§6.2。 |

---

## 附录 A：第一代 AutoJS 废弃功能清单

以下功能在 AutoJS2 中**确认废弃**，无需实现：

- `InstructionManager`（FIFO 队列）
- `InstructionResultManager`（结果存储）
- `ElementManager`（元素标记管理）
- `InstructionExecutor`（指令调度器）
- 全部 13 种 Instruction 实现类：
  - `FindElementInstruction`
  - `MouseInstruction`（废弃作为 Instruction，CDP 接口仍保留）
  - `KeyboardInstruction`（废弃作为 Instruction，CDP 接口仍保留）
  - `InputInstruction`
  - `NavigateInstruction`
  - `GetAttributeInstruction`
  - `SetAttributeInstruction`
  - `ScreenshotInstruction`（废弃作为 Instruction，CDP 接口仍保留）
  - `WaitInstruction`
  - `ExecuteScriptInstruction`
  - `GetUrlInstruction`
  - `ActivateTabInstruction`
- Content Script 中的辅助处理器：
  - `scroll_into_view` handler
  - `get_attribute` handler
  - `get_text` handler
  - `is_visible` handler
  - `execute_script` handler

---

## 附录 B：修订历史

| 版本       | 日期       | 修订内容                                                                                                                                                                                                                                                                                                                                            |
| ---------- | ---------- | --------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| v0.1-draft | 2026-03-22 | 初稿创建，包含 9 个开放议题                                                                                                                                                                                                                                                                                                                         |
| v0.2-draft | 2026-03-22 | 议题 #1~#9 完成决策；新增第 6 节 Runtime API 规范；新增第 7 节任务超时机制；更新消息路由表                                                                                                                                                                                                                                                          |
| v1.0       | 2026-03-22 | 文档定稿，开始代码生成                                                                                                                                                                                                                                                                                                                              |
| v1.1       | 2026-03-25 | 反映反检测改造：§4.2 包装结构改为匿名函数+随机变量名+sourceURL 伪装；§7.3 超时机制改为 awaitPromise 直返；§8.3 中继键名改为会话级随机生成。详见 [WIKI-AntiDetect-Design.md](./WIKI-AntiDetect-Design.md)                                                                                                                                            |
| v1.2       | 2026-03-25 | 鼠标移动轨迹模拟：§3.3、§5.2、§6.2、§8.2 更新 `cdp_mouse_move` 接口新增 `simulate`/`stepDelayMs` 字段；`hover()` 签名扩展 options 参数并默认启用贝塞尔模拟；§4.1 Runtime 代码片段同步更新。详见 [WIKI-MouseMove-Simulate-Design.md](./WIKI-MouseMove-Simulate-Design.md)                                                                            |
| v1.3       | 2026-04-01 | BUG 修复：`beforeunload` 对话框阻止标签页关闭——统一提取 `CdpExecutor.forceCloseTab()` 共享方法，`autoCloseTab` 和 `tabClose` 两条路径共用。详见 [WIKI-BUG-BeforeUnloadClose.md](./WIKI-BUG-BeforeUnloadClose.md)                                                                                                                                    |
| v1.4       | 2026-04-02 | 新特性实现：Tab 创建前预注入 Cookie（`chrome.cookies.set`），绕过 Web 系统登录页。新增 `CookieToSet` 类型（`task.ts`）、`injectCookies()` 共享函数（`utils/index.ts`）；`injector.ts` `createNewTab()` 和 `cdp/interface.ts` `tabCreate()` 均支持 `cookies` 参数。详见 [WIKI-TabCreateWithCookies-Design.md](./WIKI-TabCreateWithCookies-Design.md) |
| v1.5       | 2026-04-02 | 新增 `cookiesGet()` Runtime API：从扩展 Cookie Store 读取指定 URL 的 Cookie（Chrome 原始 `cookie.Cookie[]`），支持 `domain` 补充查询（合并去重）和 `names` 白名单过滤；与 `tabCreate({ cookies })` 形成"导出→注入"闭环。详见 [WIKI-CookiesGet-Design.md](./WIKI-CookiesGet-Design.md)                                                               |
| v1.6       | 2026-04-03 | 新增 §13 关联设计文档入口；[WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md) 初稿                                                                                                                                                                                                                                          |
| v1.7       | 2026-04-03 | [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md) **定稿**（合并用户决策）；§4.1、§13 更新为已定稿引用                                                                                                                                                                                                                     |
| v1.8       | 2026-04-03 | 实现任务脚本注册表：`task_script_*` WS 消息、`TaskScriptRegistry`、`resolveTaskScript`；§9.1 / §9.2 同步协议                                                                                                                                                                                                                                        |
| v1.9       | 2026-04-03 | 新增 §13.2 与 [WIKI-TaskScript-Registry-Known-Issues.md](./WIKI-TaskScript-Registry-Known-Issues.md)：**已知问题已文档化，代码未改**，状态「待处理」                                                                                                                                                                                                |
| v1.10      | 2026-04-05 | 新增 [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md)（拟人滚轮方案初稿）、§13.3 与 §6.2 段末引用；**未改代码**                                                                                                                                                                                                                             |
| v1.11      | 2026-04-05 | [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md) **v1.0 定稿**（方案 B、§4.2、决策表）；§13.3、§6.2 与 §13 主表同步为已定稿；**仍未改扩展业务代码**                                                                                                                                                                                         |
| v1.12      | 2026-04-05 | 实现拟人滚轮：`cdp_mouse_wheel_sequence`、`humanWheel` / `humanWheelAtElement` / `scrollIntoViewByHumanWheel`；§5.2、§6.2、§8.2 与 TASK_SCRIPT_README 同步                                                                                                                                                                                          |
| v1.13      | 2026-04-09 | `scrollIntoViewByHumanWheel` 主文档横向滚入与 `chunkDeltaX`；`cdp_mouse_wheel_sequence` / `humanWheel*` 文档改为 `deltaX`/`deltaY`（步数 `hypot`）；§5.2、§6.2、§8.2、§13、TASK_SCRIPT_README 同步                                                                                                                                                  |
