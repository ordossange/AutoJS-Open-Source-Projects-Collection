# AutoJS2 任务脚本开发手册

> 面向 AI Agent 及开发者的完整参考手册。  
> 版本：v1.7 | 对应 AutoJS2 架构 [WIKI.md](./WIKI.md) v1.9 + [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md) + TaskReinject / AntiDetect / MouseMove / BeforeUnload / TabCreateWithCookies / CookiesGet 等专项文档

---

## 目录

1. [概述](#1-概述)
2. [执行模型](#2-执行模型)（含 [2.5 任务脚本来源](#25-任务脚本来源内联与注册表)）
3. [内置变量](#3-内置变量)
4. [返回值规范](#4-返回值规范)
5. [日志 API](#5-日志-api)
6. [鼠标仿真 API](#6-鼠标仿真-api)
7. [键盘仿真 API](#7-键盘仿真-api)
8. [截图 API](#8-截图-api)
9. [HTTP API](#9-http-api)
10. [标签页管理 API](#10-标签页管理-api)
11. [网络日志 API](#11-网络日志-api)
12. [控制台日志 API](#12-控制台日志-api)
13. [源码搜索 API](#13-源码搜索-api)
14. [持久化任务与检查点 API](#14-持久化任务与检查点-api)
15. [错误处理规范](#15-错误处理规范)
16. [重要限制与约束](#16-重要限制与约束)
17. [推荐原则](#17-推荐原则)
18. [完整示例](#18-完整示例)

---

> **v1.5 新增**：`tabCreate()` 支持 `cookies` 参数，在导航前预注入 Cookie，使页面直接以登录态加载，无需走登录流程。详见 [§10 标签页管理 API](#10-标签页管理-api) 和 [示例九](#示例九cookie-预注入绕过登录)。
>
> **v1.6 新增**：`cookiesGet()` 支持从扩展 Cookie Store 导出指定 URL 的 Cookie（Chrome 原始格式），配合 `tabCreate({ cookies })` 形成完整"导出→注入"闭环。详见 [§10 标签页管理 API](#10-标签页管理-api) 和 [示例十](#示例十cookiesget-导出-cookie-并注入新标签页)。
>
> **v1.7 新增**：支持在扩展侧**注册**命名脚本（`taskType`），下发 `task` 时可只传 `taskType` 而不再重复传输整段 `taskScript`；亦支持 WebSocket 消息 `task_script_put` / `task_script_delete` / `task_script_list`。详见 [§2.5](#25-任务脚本来源内联与注册表) 与 [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md)。已知改进项见 [WIKI-TaskScript-Registry-Known-Issues.md](./WIKI-TaskScript-Registry-Known-Issues.md)（跟踪用，不影响脚本编写）。

## 1. 概述

**任务脚本**由服务器通过 `task` 消息调度：既可每次内联下发完整源码（`taskScript`），也可在扩展中**预先登记**后仅按类型名（`taskType`）引用（见 [§2.5](#25-任务脚本来源内联与注册表)）。脚本在目标网页上下文（Main World）中执行。AutoJS2 的 Background Service Worker 负责：

- 将任务脚本注入到指定标签页并执行
- 通过 CDP（Chrome DevTools Protocol）为脚本提供鼠标、键盘、截图等仿真能力
- 收集脚本的返回值和日志，上报给服务器
- **持久化任务**：当目标标签页刷新或导航时，自动将任务脚本重新注入到新页面中继续执行

任务脚本运行在**真实的网页 JavaScript 环境**中，可以直接访问 `document`、`window`、`fetch` 等浏览器 API，同时还拥有 AutoJS2 注入的 Runtime API。

---

## 2. 执行模型

### 2.1 包装结构

每个任务脚本在执行前会被自动包装为：

```javascript
// 生产模式下，外层为匿名函数，内部变量名随机化，
// 末尾附加 sourceURL 伪装为合法第三方脚本，注释全部移除。
// 以下为调试模式下的可读等效结构：
(async function (params, ctx) {
  // ── AutoJS2 Runtime API（自动注入）──
  const __logs__ = [];
  // ... 所有 API 函数定义（生产模式下变量名随机化）...

  // ── 用户任务脚本 ──
  const __result__ = await (async () => {
    /* 你的代码 */
  })();

  return { _r: __result__, _l: __logs__ };
})(params, ctx);
//# sourceURL=https://cdn.jsdelivr.net/npm/core-js-bundle@3.37.1/minified.js
```

**关键含义：**

- 任务脚本本身是一个 `async` 函数体，可以直接使用 `await`
- 任务脚本的 `return` 值通过 CDP `awaitPromise` 直接返回，**不污染 `window` 全局变量**
- `params` 是服务器下发的参数对象，可直接使用
- `ctx` 是任务上下文，包含 `taskId`、`tabId`、`timeout`
- 生产模式下通过环境变量 `VITE_DEBUG_MODE` 控制混淆（详见 [WIKI-AntiDetect-Design.md](./WIKI-AntiDetect-Design.md)）

### 2.2 标签页选择

任务的目标标签页由服务器在下发任务时通过 `tabId` 指定：

- `tabId > 0`：操作指定标签页
- `tabId = -1`：操作当前活跃标签页（推荐默认值）

### 2.3 超时机制

- 默认无超时（最长等待 120 秒）
- 服务器可在任务载荷中指定 `timeout`（毫秒）
- 超时时，任务结果包含 `timedOut: true` 和对应错误信息

### 2.4 持久化任务（Persistent Task）

普通任务在页面刷新后会丢失（页面上下文被销毁）。**持久化任务**由服务器在下发时标记 `persistent: true`，当目标标签页发生刷新或导航时，Background 会自动将任务脚本重新注入到新页面中执行。

**触发重注入的场景：**

- 用户手动刷新（F5 / Ctrl+R）
- 页面内 JavaScript 刷新（`location.reload()`）
- 导航到新 URL（点击链接、`location.href = ...`）
- 服务器端重定向（HTTP 301/302）
- 表单提交导致页面跳转

**重注入的执行时序：**

```
页面刷新/导航
    ↓
Background 检测到导航完成（webNavigation.onCompleted）
    ↓
等待 Content Script 中继层就绪
    ↓
重新注入任务脚本（携带之前保存的 checkpoint）
    ↓
任务脚本从检查点恢复执行
```

**持久化任务下发载荷扩展：**

```typescript
{
    type: 'task',
    data: {
        taskId: 'task_001',
        tabId: -1,
        // 与 2.5 一致：可写 taskScript，或省略后改用 taskType（须已 task_script_put）
        taskScript: '...',
        // taskType: 'my.flow.login',  // 与上一行二选一（非空 taskScript 优先）
        params: { /* ... */ },
        timeout: 30000,             // 单次执行超时
        persistent: true,           // 启用持久化
        persistentOptions: {
            reinjectOn: 'all',      // 'reload' | 'navigation' | 'all'
            maxReinjects: 10,       // 最大重注入次数（默认 Infinity）
            reinjectDelay: 0,       // 重注入延迟毫秒（默认 0）
            totalTimeout: 300000,   // 总超时：从首次注入算起（不传=无总超时）
            urlPattern: '*://*.facebook.com/*',  // URL 过滤（不传=不过滤）
        },
    },
}
```

**超时语义：**

- `timeout`：每次注入（含重注入）的单次执行超时
- `persistentOptions.totalTimeout`：从首次注入开始计时的总超时（跨所有重注入）

### 2.5 任务脚本来源（内联与注册表）

除「每次下发完整 `taskScript` 字符串」外，扩展支持在本地维护**任务脚本注册表**：服务器先通过 WebSocket 发送 `task_script_put` 登记或覆盖某 `taskType` 对应的源码，之后下发 `task` 时可省略大段正文，只传 `taskType`（及 `params` 等）。

| 规则               | 说明                                                                                                                                                                         |
| ------------------ | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **优先级**         | 若 `taskScript` **存在且非空字符串**，则**始终使用内联脚本**，忽略 `taskType`。                                                                                              |
| **仅类型引用**     | `taskScript` 缺省或为空时，必须提供已在扩展中登记的 **`taskType`**，否则任务失败。                                                                                           |
| **完整性（可选）** | 下发 `task` 时可带 `expectedContentHash`（SHA-256 十六进制，与登记时一致）；不一致则拒绝执行，用于避免登记被覆盖后的误跑。                                                   |
| **持久化任务**     | 首次执行解析后的完整源码会**快照**到持久化任务记录中，重注入**不依赖**注册表条目仍存在（见 [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md) §7）。 |

**与任务脚本编写者的关系：** 无论脚本是内联下发还是按 `taskType` 引用，**页面内代码写法相同**（`params`、`ctx`、Runtime API 不变）。差别在调度侧如何下发载荷。

**WebSocket 消息（调度端）：**

| 类型                 | 方向        | 说明                                                                                   |
| -------------------- | ----------- | -------------------------------------------------------------------------------------- |
| `task_script_put`    | 服务器→扩展 | 登记/覆盖：`taskType`、`taskScript`、可选 `metadata`。需已登录（与现有 WS 会话一致）。 |
| `task_script_delete` | 服务器→扩展 | 按 `taskType` 删除。                                                                   |
| `task_script_list`   | 双向        | 请求列表；扩展回传摘要（`taskType`、`contentHash`、时间戳等，**不含**完整源码）。      |

**`task` 载荷中与脚本相关的字段（节选）：**

```typescript
data: {
    taskId: string;
    tabId: number;
    // 二选一语义：非空 taskScript 优先
    taskScript?: string;       // 内联完整脚本
    taskType?: string;         // 已注册的脚本类型
    expectedContentHash?: string; // 可选，与登记内容哈希一致时才执行
    params: Record<string, unknown>;
    // ... timeout, persistent 等
}
```

完整协议与配额见主文档 [WIKI.md](./WIKI.md) §9 与 [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md)。

---

## 3. 内置变量

任务脚本中自动可用以下变量：

| 变量                | 类型                  | 说明                                                           |
| ------------------- | --------------------- | -------------------------------------------------------------- |
| `params`            | `Record<string, any>` | 服务器下发的参数对象                                           |
| `ctx`               | `TaskContext`         | 任务上下文（JSON 对象，包含以下字段）                          |
| `ctx.taskId`        | `string`              | 当前任务 ID（UUID 格式）                                       |
| `ctx.tabId`         | `number`              | 当前操作的标签页 ID                                            |
| `ctx.timeout`       | `number \| null`      | 超时毫秒数，null 表示无超时                                    |
| `__logs__`          | `LogEntry[]`          | 日志数组（由 `log()` / `logError()` 填充，开发者别名）         |
| `__isReinject__`    | `boolean`             | 当前是否为重注入执行（持久化任务专用）                         |
| `__reinjectCount__` | `number`              | 当前是第几次重注入（0 = 首次执行，持久化任务专用）             |
| `__checkpoint__`    | `any \| null`         | 上次通过 `saveCheckpoint()` 保存的检查点数据（持久化任务专用） |

**访问参数示例：**

```javascript
// 服务器下发 params: { username: "alice", maxRetry: 3 }
const { username, maxRetry } = params;
log("username:", username);
```

**持久化任务感知示例：**

```javascript
if (__isReinject__) {
  log("这是第", __reinjectCount__, "次重注入");
  log("上次检查点:", JSON.stringify(__checkpoint__));
}
```

---

## 4. 返回值规范

### 4.1 基本规则

- 任务脚本**必须有 `return` 语句**返回一个值（可以是 `null`）
- 返回值必须是 **JSON 可序列化**的对象或基本类型
- 不可返回 DOM 元素、函数、循环引用对象等

```javascript
// ✅ 正确
return { success: true, data: { count: 42 } };

// ✅ 正确
return null;

// ❌ 错误：返回 DOM 元素（无法序列化）
return document.querySelector("#btn");

// ❌ 错误：忘记 return（任务结果为 undefined）
const result = await fetch("/api");
// 漏写 return result
```

### 4.2 推荐结构

```javascript
return {
  success: true,
  data: {
    /* 业务数据 */
  },
  meta: {
    /* 辅助信息，如耗时、计数 */
  },
};
```

---

## 5. 日志 API

### `log(...args)`

记录普通 info 日志（批量随任务结果一起返回，**不实时上报**）。适合记录执行过程中的状态信息。

```javascript
log("开始执行，目标元素:", selector);
log("当前页面 URL:", location.href);
log("已找到元素数量:", elements.length);
```

### `logInfo(...args)` → `Promise<void>`

记录 INFO 日志，**同时实时上报**给服务器（`level: 'info'`），也会随任务结果返回。  
适用于需要服务端即时感知的关键进度节点（如"已登录""已进入目标页面"等）。

```javascript
await logInfo("任务启动，目标用户:", params.username);
await logInfo("登录成功，当前 URL:", location.href);
await logInfo("数据采集完成，共", items.length, "条");
```

与 `log` 的区别：`logInfo` 会立即推送到服务器，`log` 仅在任务完成后随结果一并返回。

### `logError(...args)` → `Promise<void>`

记录 ERROR 日志，**同时实时上报**给服务器（`level: 'error'`），也会随任务结果返回。  
适用于需要即时感知的异常情况。

```javascript
await logError("找不到登录按钮，选择器:", selector);
await logError("网络请求失败:", error.message);
```

**注意：** `logInfo` 和 `logError` 在 Content Script 上下文失效时会静默忽略实时上报失败，日志条目仍会保留在 `__logs__` 中随最终结果返回。

### 日志条目格式

```typescript
interface LogEntry {
  level: "info" | "error";
  message: string;
  time: number; // Unix 时间戳（毫秒）
}
```

---

## 6. 鼠标仿真 API

所有鼠标 API 均基于 CDP `Input.dispatchMouseEvent`，**绕过页面 JavaScript 事件监听**直接注入到浏览器输入层，可触发真实的鼠标事件。

### `click(elementOrX, y?, options?)` → `Promise<void>`

单击。支持传入 DOM 元素或坐标。

```javascript
// 传入 DOM 元素（自动计算中心点）
const btn = document.querySelector("#submit-btn");
await click(btn);

// 传入坐标
await click(100, 200);

// 右键（等同于 rightClick）
await click(btn, undefined, { button: "right" });
```

**参数：**

- `elementOrX`：DOM 元素 或 X 坐标（数值）
- `y`：Y 坐标（仅在传数值坐标时需要）
- `options.button`：`'left'`（默认）| `'right'` | `'middle'`

### `dblclick(elementOrX, y?)` → `Promise<void>`

双击。

```javascript
const item = document.querySelector(".list-item");
await dblclick(item);

await dblclick(150, 300);
```

### `rightClick(elementOrX, y?)` → `Promise<void>`

右键单击。

```javascript
await rightClick(document.querySelector(".context-menu-trigger"));
```

### `hover(elementOrX, y?, options?)` → `Promise<void>`

鼠标悬停（触发 mouseover/mousemove 事件）。

默认使用**贝塞尔曲线轨迹模拟**（`simulate: 'bezier'`）：从当前已知鼠标位置出发，沿三次贝塞尔曲线经过 15~60 个插值步骤平滑移动到目标，每步附加随机抖动，步间延迟 8ms，模拟人类鼠标移动特征，规避反自动化检测。

| 参数                  | 类型                 | 默认值     | 说明                                               |
| --------------------- | -------------------- | ---------- | -------------------------------------------------- |
| `elementOrX`          | `Element \| number`  | —          | 目标元素或 X 坐标                                  |
| `y`                   | `number`             | —          | 当 `elementOrX` 为数字时必填                       |
| `options.simulate`    | `'bezier' \| 'none'` | `'bezier'` | 轨迹模式：`'bezier'` 贝塞尔曲线，`'none'` 直接跳跃 |
| `options.stepDelayMs` | `number`             | `8`        | `'bezier'` 模式步间延迟毫秒数                      |

```javascript
// 悬停到下拉菜单触发器（默认贝塞尔轨迹）
await hover(document.querySelector("#nav-menu"));
await new Promise((r) => setTimeout(r, 500)); // 等待动画
const menuItem = document.querySelector(".dropdown-item");
await click(menuItem);

// 悬停到坐标（贝塞尔）
await hover(500, 300);

// 不模拟轨迹（直接跳跃，旧行为，适用于不可见操作）
await hover(element, undefined, { simulate: "none" });

// 慢速拟人（12ms 步间延迟，更贴近低速鼠标移动）
await hover(element, undefined, { simulate: "bezier", stepDelayMs: 12 });
```

> **注意**：`'bezier'` 模式耗时约为 `steps × stepDelayMs`（200px 移动约 200ms）。若需要高频悬停操作，可改用 `{ simulate: 'none' }` 节省时间。

### `humanWheel(elementOrX, y?, options)` → `Promise<{ eventCount?: number } | undefined>`

在视口坐标处注入**多段** CDP 滚轮事件，总增量为 `options.deltaX` / `options.deltaY`（**至少其一非 0**；步数由扩展内部按总量推导，**不可**指定步数）。详见 [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md)。

| 参数             | 类型                | 说明                                      |
| ---------------- | ------------------- | ----------------------------------------- |
| `elementOrX`     | `Element \| number` | 滚轮命中区域：元素中心或 X 坐标           |
| `y`              | `number`            | `elementOrX` 为数字时必填                 |
| `options.deltaX` | `number`            | 可选；横向增量（与浏览器 Wheel 约定一致） |
| `options.deltaY` | `number`            | 可选；竖向增量，正值通常表示向下滚动      |

```javascript
await humanWheel(400, 500, { deltaY: 600 });
await humanWheel(document.querySelector(".scroll-area"), undefined, {
  deltaY: -200,
});
```

### `humanWheelAtElement(el, options)` → `Promise<any>`

先对元素执行 **`hover`（默认贝塞尔）**，再在同一坐标执行 **`humanWheel` 同序增量**。`options.deltaX` / `options.deltaY` 至少其一非 0；`options.hover` 可传 `{ simulate, stepDelayMs }` 传给内部 `hover`。

```javascript
await humanWheelAtElement(document.querySelector("#feed"), {
  deltaY: 400,
  hover: { simulate: "bezier", stepDelayMs: 10 },
});
```

### `scrollIntoViewByHumanWheel(el, options?)` → `Promise<{ iterations: number, visible: boolean }>`

在 **Main World** 内循环：判断元素边界框是否与「视口向内缩进 `margin`」后的区域**相交**（竖直、水平均满足才视为已入视），否则按轮次估算 `deltaY` / `deltaX`，每轮先 **`hover` 再 `humanWheel`**（均为 CDP 拟人路径）。**锚点坐标**优先取：按本轮 `|deltaY|` 与 `|deltaX|` 的大小关系，自目标向上优先匹配**竖向可滚**或**横向可滚**祖先（另一轴向为次选回退），取其边界框与视口（含 `margin`）的**交集**的中心；若无交集再退回目标元素、最后退回视口中心——避免「目标中心在视口外」或滚轮打在错误滚动层上。**主文档**滚动链上可同时处理竖向与横向滚入；单轮若竖直与横向都需修正，**优先调整竖直**，下一轮再处理横向。多层嵌套且需先后带动多个祖先滚动时仍可能无法仅靠本函数滚入，见 [WIKI-HumanWheel-Design.md](./WIKI-HumanWheel-Design.md)。

| 参数            | 类型     | 默认                  | 说明                                                |
| --------------- | -------- | --------------------- | --------------------------------------------------- |
| `maxIterations` | `number` | `80`                  | 最大循环次数                                        |
| `chunkDeltaY`   | `number` | `400`                 | 每轮竖向滚动量上限（px，与 Runtime 内分步估算一致） |
| `chunkDeltaX`   | `number` | 与 `chunkDeltaY` 相同 | 每轮横向滚动量上限；未传时与 `chunkDeltaY` 一致     |
| `margin`        | `number` | `5`                   | 与视口边缘的最小空隙（px）                          |
| `timeoutMs`     | `number` | `0`                   | `>0` 时超时抛错                                     |
| `hover`         | `object` | `{}`                  | 传给内部 `hover`                                    |

```javascript
const r = await scrollIntoViewByHumanWheel(
  document.querySelector(".lazy-row"),
  {
    chunkDeltaY: 350,
    chunkDeltaX: 350,
    timeoutMs: 60000,
  },
);
if (!r.visible) log("still not fully in view");
```

---

## 7. 键盘仿真 API

### `type(text)` → `Promise<void>`

逐字符插入文本（通过 `Input.insertText`，不触发 keydown/keyup）。  
适合快速填充表单字段，速度快，但不模拟按键事件。

```javascript
const input = document.querySelector('input[name="email"]');
await click(input); // 先聚焦
await type("user@example.com");
```

### `press(key)` → `Promise<void>`

模拟完整按键（keydown + keyup）。适合功能键、快捷键。

```javascript
await press("Enter");
await press("Tab");
await press("Escape");
await press("Backspace");
await press("ArrowDown");
```

**常用 Key 值：** `Enter`, `Tab`, `Escape`, `Backspace`, `Delete`, `ArrowUp`, `ArrowDown`, `ArrowLeft`, `ArrowRight`, `Space`, `Home`, `End`, `PageUp`, `PageDown`, `F1`~`F12`

### `keyDown(key)` → `Promise<void>`

按下键（仅发送 keydown 事件，不释放）。用于组合键。

```javascript
// Ctrl+A 全选
await keyDown("Control");
await press("a");
await keyUp("Control");
```

### `keyUp(key)` → `Promise<void>`

释放键（仅发送 keyup 事件）。

```javascript
await keyUp("Control");
```

---

## 8. 截图 API

### `screenshot(options?)` → `Promise<{ data: string }>`

截取当前标签页截图，返回 base64 编码的图像数据。

```javascript
// 仅截取可视视口（默认行为）
const img = await screenshot();
log("截图大小（base64 字符数）:", img.data.length);

// 截取指定区域（视口内，速度快）
const img = await screenshot({
  format: "png",
  clip: { x: 0, y: 0, width: 400, height: 300 },
});

// ✅ 全页截图（包含超出视口的内容）——正确方式
// 先用 setViewport 扩大视口，强制 Chrome 渲染完整页面，再截图
const w = document.documentElement.scrollWidth;
const h = document.documentElement.scrollHeight;
await setViewport(w, h); // 1. 扩大视口
await new Promise((r) => setTimeout(r, 500)); // 2. 等待重绘
const img = await screenshot({ format: "jpeg", quality: 80 }); // 3. 截图
await clearViewport(); // 4. 恢复视口

// JPEG 截图（体积小，需标签页处于活跃状态）
const img = await screenshot({
  format: "jpeg",
  quality: 80,
  clip: { x: 0, y: 0, width: 800, height: 600 },
});
```

**参数：**

| 参数                    | 类型              | 默认值  | 说明                                                                         |
| ----------------------- | ----------------- | ------- | ---------------------------------------------------------------------------- |
| `format`                | `'png' \| 'jpeg'` | `'png'` | 图像格式                                                                     |
| `quality`               | `number`          | —       | JPEG 质量（0-100），仅 JPEG 有效                                             |
| `captureBeyondViewport` | `boolean`         | `false` | ⚠️ 已知存在视口外灰色背景问题，推荐改用 `setViewport` + `clearViewport` 方式 |
| `clip`                  | `object`          | —       | 截取区域（视口内坐标）                                                       |
| `clip.x`                | `number`          | —       | 左上角 X 坐标                                                                |
| `clip.y`                | `number`          | —       | 左上角 Y 坐标                                                                |
| `clip.width`            | `number`          | —       | 宽度（像素）                                                                 |
| `clip.height`           | `number`          | —       | 高度（像素）                                                                 |

**返回值：** `{ data: string }` — base64 编码的图像数据（无 `data:image/...` 前缀）

> ⚠️ **重要限制**：JPEG 格式截图要求标签页处于**活跃（前台）状态**，否则 Chrome CDP 会挂起。使用 JPEG 前请先调用 `tabActivate`（见 [重要限制](#16-重要限制与约束)）。

### `screenshotElement(element, options?)` → `Promise<{ data: string }>`

截取指定 DOM 元素的区域截图（使用元素的 `getBoundingClientRect` 计算坐标）。

```javascript
const card = document.querySelector(".product-card");
const img = await screenshotElement(card);

// 指定格式
const img = await screenshotElement(card, { format: "jpeg", quality: 85 });
```

**参数：**

- `element`：目标 DOM 元素（必须有非零宽高，即在视口内可见）
- `options.format`：`'png'`（默认）| `'jpeg'`
- `options.quality`：JPEG 质量（0-100）

> ⚠️ 元素必须在视口内且宽高大于 0，否则 CDP 会报 `Cannot take screenshot with 0 width` 错误。

### `setViewport(width, height, options?)` → `Promise<{ success: true }>`

临时将浏览器视口设置为指定尺寸，强制 Chrome 渲染完整页面内容。**全页截图的必要前置步骤**，配合 `clearViewport()` 成对使用。

```javascript
const w = document.documentElement.scrollWidth;
const h = document.documentElement.scrollHeight;

await setViewport(w, h); // 扩大视口 = 整页尺寸
await new Promise((r) => setTimeout(r, 500)); // 等待重绘（500ms 通常足够）
const img = await screenshot({ format: "jpeg", quality: 80 });
await clearViewport(); // 恢复视口（必须调用！）
return img;
```

**参数：**

- `width`（必须）：目标视口宽度（像素）
- `height`（必须）：目标视口高度（像素）
- `options.deviceScaleFactor`：设备像素比，默认 `1`
- `options.mobile`：是否模拟移动设备，默认 `false`

> ⚠️ **务必在截图后调用 `clearViewport()`**，否则该标签页的视口将保持修改状态，影响后续页面交互。

### `clearViewport()` → `Promise<{ success: true }>`

恢复浏览器视口到默认状态（撤销 `setViewport` 的修改）。

```javascript
await clearViewport();
```

---

## 9. HTTP API

### `httpFetch(url, options?)` → `Promise<{ status, headers, body }>`

通过 Background Service Worker 发起 HTTP 请求，**绕过页面的跨域（CORS）限制**，可访问任意域名。

```javascript
// GET 请求
const resp = await httpFetch("https://api.example.com/data");
log("状态码:", resp.status);
const json = JSON.parse(resp.body);

// POST JSON
const resp = await httpFetch("https://api.example.com/login", {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({ username: params.user, password: params.pass }),
});
const result = JSON.parse(resp.body);

// 带认证头的请求
const resp = await httpFetch("https://api.example.com/protected", {
  headers: { Authorization: `Bearer ${params.token}` },
});
```

**参数：**

| 参数      | 类型                     | 默认值  | 说明             |
| --------- | ------------------------ | ------- | ---------------- |
| `url`     | `string`                 | —       | 请求 URL         |
| `method`  | `string`                 | `'GET'` | HTTP 方法        |
| `headers` | `Record<string, string>` | —       | 请求头           |
| `body`    | `string`                 | —       | 请求体（字符串） |

**返回值：**

```typescript
{
  status: number; // HTTP 状态码
  headers: Record<string, string>; // 响应头
  body: string; // 响应体（文本形式）
}
```

---

## 10. 标签页管理 API

### `tabCreate(url, options?)` → `Promise<{ tabId: number, windowId?: number }>`

创建新标签页或新窗口，默认在后台创建（`active: false`）。

```javascript
// 后台创建（默认）
const { tabId } = await tabCreate("https://www.example.com");
log("新标签页 ID:", tabId);
await new Promise((r) => setTimeout(r, 3000)); // 等待页面加载

// 前台创建（切换到新标签页）
const { tabId } = await tabCreate("https://www.example.com", { active: true });

// 在新窗口中打开（后台）
const { tabId, windowId } = await tabCreate("https://www.example.com", {
  newWindow: true,
});

// 在新窗口中打开并聚焦
const { tabId, windowId } = await tabCreate("https://www.example.com", {
  newWindow: true,
  active: true,
});

// ── Cookie 预注入：直接以登录态打开目标页 ──
// Cookie 在首次 HTTP 请求前写入，页面永远不会看到未登录状态
const { tabId } = await tabCreate("https://app.example.com/dashboard", {
  active: true,
  cookies: [
    { name: "session", value: params.sessionToken },
    { name: "cf_clearance", value: params.cfClearance, domain: ".example.com" },
  ],
});
log("已以登录态打开仪表盘，tabId:", tabId);
```

**参数：**

| 参数                | 类型            | 默认值  | 说明                                         |
| ------------------- | --------------- | ------- | -------------------------------------------- |
| `url`               | `string`        | —       | 要打开的 URL                                 |
| `options.active`    | `boolean`       | `false` | 是否激活（切换到前台）                       |
| `options.newWindow` | `boolean`       | `false` | 是否在新浏览器窗口中打开                     |
| `options.windowId`  | `number`        | —       | 在指定窗口中创建（`newWindow=false` 时有效） |
| `options.index`     | `number`        | —       | 在窗口中的位置                               |
| `options.pinned`    | `boolean`       | `false` | 是否固定标签页                               |
| `options.cookies`   | `CookieToSet[]` | —       | **导航前预注入的 Cookie 列表**（见下方说明） |

**`cookies` 参数详情：**

| 字段             | 类型      | 必填 | 说明                                                           |
| ---------------- | --------- | ---- | -------------------------------------------------------------- |
| `name`           | `string`  | ✅   | Cookie 名称                                                    |
| `value`          | `string`  | ✅   | Cookie 值                                                      |
| `domain`         | `string`  | —    | 作用域（缺省由 `url` 推断，如 `.example.com`）                 |
| `path`           | `string`  | —    | 路径（缺省 `"/"`)                                              |
| `secure`         | `boolean` | —    | 仅 HTTPS 传输（缺省由 `url` 协议推断）                         |
| `httpOnly`       | `boolean` | —    | 禁止 JS 读取（缺省 `false`）                                   |
| `sameSite`       | `string`  | —    | `'no_restriction'` \| `'lax'` \| `'strict'` \| `'unspecified'` |
| `expirationDate` | `number`  | —    | 过期时间（Unix 秒），缺省为 Session Cookie                     |

> **Cookie 注入行为**：`cookies` 在调用 `browser.tabs.create()` 之前写入全局 Cookie Store，确保首次 HTTP 请求即携带，页面不会经历未登录状态。  
> **严格模式**：任意 Cookie 注入失败（如权限不足、格式非法）会立即抛出错误，不创建标签页。

**返回值：**

- `tabId: number`：新标签页的 ID
- `windowId?: number`：新窗口的 ID（仅 `newWindow: true` 时返回）

### `tabClose(tabId?, delayMs?)` → `Promise<void>`

关闭指定标签页。若不传 `tabId`，则关闭**当前执行脚本的标签页**（请谨慎使用）。

**可选 `delayMs`**：延迟关闭的毫秒数（缺省 0 表示立即关闭）。当 `delayMs > 0` 时，后端会**立即返回**，然后在后台异步延时 `delayMs` 毫秒后再真正销毁 Tab。因此：

- 即使关闭的是脚本自己所在的 Tab，`await tabClose(undefined, 3000)` 也会立刻 resolve，脚本可在 Tab 销毁前继续执行扫尾逻辑。
- 也可用于"排程若干时间后再关闭其他 Tab"的场景，调用方无需阻塞等待。

**`beforeunload` 对话框自动处理**：`tabClose` 在关闭前会自动中和页面的 `beforeunload` 处理器（通过 `window.onbeforeunload = null`），并启用 CDP `Page` 域监听对话框事件兜底 accept。因此即使目标页面注册了"确认离开"弹窗，也无需手动处理，关闭操作会静默完成。

```javascript
// 关闭指定标签页（即使页面有 beforeunload 弹窗，也会自动处理）
await tabClose(tabId);

// 关闭当前标签页（任务脚本所在页面，谨慎！见 §16.4）
await tabClose();

// 延迟 2 秒后关闭指定标签页，当前脚本立即拿到响应
await tabClose(tabId, 2000);

// 自关闭 + 延迟：脚本立刻 resolve，3 秒后 Tab 才销毁
await tabClose(undefined, 3000);
// ... 这里仍有约 3 秒窗口可以执行扫尾逻辑 ...
```

**推荐：任务脚本顶层 try/finally 自关模式**（取代已弃用的 `tabOptions.autoClose`）：

```javascript
// 标准模式：脚本顶层 try/finally 覆盖所有 return/throw 路径
try {
  // ... 业务逻辑 ...
  switch (params.action) {
    case 'x': return { success: true, ... };
  }
} finally {
  const delayMs = (params && typeof params.tabAutoCloseDelayMs === 'number')
    ? params.tabAutoCloseDelayMs : 10000;
  const skip = !!(ctx && ctx.persistent === true);
  if (delayMs > 0 && !skip) {
    try { await tabClose(undefined, delayMs); } catch {}
  }
}
```

Python 调用端无需再传 `tab_options.autoClose`；`params.tabAutoCloseDelayMs` 由 `node_client.send_task` 统一注入，默认 10000 ms。调试时把该值改为 0 即可保留现场。详见 [`control2/WIKI-TabAutoClose-ScriptSide-Design.md`](../control2/WIKI-TabAutoClose-ScriptSide-Design.md)。

### `tabList()` → `Promise<Array<{ tabId, url, title }>>`

获取所有标签页列表。

```javascript
const tabs = await tabList();
log("当前共有标签页:", tabs.length);
const facebookTab = tabs.find((t) => t.url.includes("facebook.com"));
if (facebookTab) {
  await tabActivate(facebookTab.tabId);
}
```

**返回值：** 标签页数组，每项包含：

- `tabId: number`
- `url: string`
- `title: string`

### `tabActivate(tabId)` → `Promise<void>`

激活（切换到前台）指定标签页。

```javascript
await tabActivate(tabId);
await new Promise((r) => setTimeout(r, 500)); // 等待渲染器激活
// 现在可以使用 JPEG 截图等需要前台的 API
```

> ⚠️ JPEG 截图必须在 `tabActivate` 之后，且建议等待至少 500ms 再截图。

---

### `cookiesGet(url, options?)` → `Promise<chrome.cookies.Cookie[]>`

从扩展 Cookie Store 读取指定网站的 Cookie，返回 **Chrome 原始 `cookie.Cookie[]`**（含 `hostOnly`、`session`、`storeId` 等完整字段）。

| 参数             | 类型        | 说明                                                                                         |
| ---------------- | ----------- | -------------------------------------------------------------------------------------------- |
| `url`            | `string`    | **必填**。精确 URL，按 domain/path/secure 规则过滤，与浏览器实际发送行为一致                 |
| `options.domain` | `string?`   | 可选。Domain 补充查询（如 `".onestream.live"`），结果与 url 查询合并去重，用于覆盖跨子域场景 |
| `options.names`  | `string[]?` | 可选。名称白名单，只返回名称在列表中的 Cookie；不传则返回全部匹配项                          |

**返回字段说明（`chrome.cookies.Cookie`）：**

| 字段             | 类型      | 说明                                                           |
| ---------------- | --------- | -------------------------------------------------------------- |
| `name`           | `string`  | Cookie 名称                                                    |
| `value`          | `string`  | Cookie 值                                                      |
| `domain`         | `string`  | 域名（以 `.` 开头表示子域通配，如 `.onestream.live`）          |
| `path`           | `string`  | 路径（通常为 `/`）                                             |
| `secure`         | `boolean` | 是否仅 HTTPS                                                   |
| `httpOnly`       | `boolean` | 是否 HttpOnly（JS `document.cookie` 不可见）                   |
| `sameSite`       | `string`  | `'no_restriction'` / `'lax'` / `'strict'` / `'unspecified'`    |
| `hostOnly`       | `boolean` | 是否仅限当前 Host（无前导 `.`）                                |
| `session`        | `boolean` | 是否为 Session Cookie（浏览器关闭后失效，无 `expirationDate`） |
| `storeId`        | `string`  | Cookie Store ID（通常 `"0"`）                                  |
| `expirationDate` | `number?` | Unix 时间戳（秒），`session=true` 时不存在                     |

**若需传给 `tabCreate({ cookies })`，需先转换为 `CookieToSet[]`：**

```javascript
// 导出 Cookie（原始格式）
const rawCookies = await cookiesGet("https://app.onestream.live", {
  domain: ".onestream.live", // 补充跨子域 Cookie
  names: ["session", "cf_clearance"], // 只要会话相关 Cookie
});

// 转换为 CookieToSet[]（去掉 hostOnly/session/storeId，session Cookie 不传 expirationDate）
const cookies = rawCookies
  .filter((c) => !c.session) // 可选：排除 Session Cookie（注入后无效）
  .map(
    ({
      name,
      value,
      domain,
      path,
      secure,
      httpOnly,
      sameSite,
      expirationDate,
    }) => ({
      name,
      value,
      domain,
      path,
      secure,
      httpOnly,
      sameSite,
      ...(expirationDate !== undefined && { expirationDate }),
    }),
  );

// 用 Cookie 直接打开登录态标签页
const { tabId } = await tabCreate("https://app.onestream.live/live-events", {
  newWindow: true,
  autoClose: true,
  cookies,
});
```

> ⚠️ 如果 Cookie 均为 Session Cookie（`session=true`），它们在注入到新标签页后通常无效，因为 `chrome.cookies.set()` 需要 `expirationDate` 才能持久化。请在转换时酌情过滤。

---

## 11. 网络日志 API

网络日志采集需要**先初始化、再采集、最后关闭**的三步流程。

### `networkLogsInit()` → `Promise<void>`

开始监听当前标签页的网络请求（启用 CDP `Network.enable`）。

### `networkLogsGet(options?)` → `Promise<NetworkLog[] | Record<string, NetworkLog>>`

获取已采集的网络日志。

```javascript
// 获取最近 50 条
const logs = await networkLogsGet({ limit: 50 });

// 按 URL 关键词过滤
const apiLogs = await networkLogsGet({ filter: "/api/" });

// 按 requestId 分组（返回 map 结构）
const grouped = await networkLogsGet({ groupByRequest: true });

// 分页
const page2 = await networkLogsGet({ limit: 20, offset: 20 });
```

**参数：**

| 参数             | 类型      | 说明                               |
| ---------------- | --------- | ---------------------------------- |
| `filter`         | `string`  | URL 关键词过滤                     |
| `limit`          | `number`  | 最多返回条数                       |
| `offset`         | `number`  | 跳过前 N 条（分页）                |
| `groupByRequest` | `boolean` | 按 requestId 分组，true 时返回对象 |

### `networkLogsClose(clear?)` → `Promise<void>`

停止监听（禁用 CDP `Network`）。传 `true` 同时清空日志缓存。

```javascript
// 完整使用示例
await networkLogsInit();
await new Promise((r) => setTimeout(r, 2000)); // 等待页面产生请求
const logs = await networkLogsGet({ filter: "/graphql" });
await networkLogsClose(true); // 关闭并清空

log("GraphQL 请求数:", logs.length);
return { requestCount: logs.length, logs };
```

---

## 12. 控制台日志 API

采集页面 `console.log / console.error / console.warn` 等输出。流程与网络日志相同。

### `consoleLogsInit()` → `Promise<void>`

开始监听控制台输出（启用 CDP `Runtime.enable`）。

### `consoleLogsGet(options?)` → `Promise<ConsoleLog[]>`

获取已采集的控制台日志。

```javascript
const logs = await consoleLogsGet({ limit: 100 });
const errors = await consoleLogsGet({ filter: "error" });
```

**参数：** `filter`（关键词）、`limit`、`offset`（含义同网络日志）

### `consoleLogsClose()` → `void`

清空控制台日志缓存（不会禁用 CDP Runtime）。

```javascript
// 完整使用示例
await consoleLogsInit();
// ... 执行触发页面 console 输出的操作 ...
await click(document.querySelector("#action-btn"));
await new Promise((r) => setTimeout(r, 1000));
const logs = await consoleLogsGet();
consoleLogsClose();

return { consoleOutput: logs };
```

---

## 13. 源码搜索 API

### `grepSource(query, options?)` → `Promise<GrepResult[]>`

在当前标签页的所有资源（JS、CSS、HTML 等）中搜索文本。

```javascript
// 搜索字符串
const results = await grepSource("apiKey", { caseSensitive: true });

// 正则搜索
const results = await grepSource("Bearer\\s+\\w+", { isRegex: true });

// 搜索结果分析
const totalMatches = results.reduce((sum, r) => sum + r.matchCount, 0);
log("共找到", totalMatches, "处匹配");
```

**参数：**

| 参数            | 类型      | 默认值  | 说明                         |
| --------------- | --------- | ------- | ---------------------------- |
| `query`         | `string`  | —       | 搜索关键词或正则表达式字符串 |
| `caseSensitive` | `boolean` | `false` | 是否区分大小写               |
| `isRegex`       | `boolean` | `false` | 是否使用正则表达式           |

**返回值：** 匹配结果数组，每项包含：

```typescript
{
  url: string; // 资源 URL
  matchCount: number; // 匹配行数
  matches: Array<{
    // 具体匹配行
    lineNumber: number;
    lineContent: string;
  }>;
}
```

---

## 14. 持久化任务与检查点 API

当服务器下发任务时指定 `persistent: true`，该任务成为**持久化任务**。页面刷新或导航后，Background 会自动将任务脚本重新注入到新页面。任务脚本可以通过检查点机制在重注入前后传递状态。

### `saveCheckpoint(data)` → `Promise<void>`

保存检查点状态到 Background 内存。数据必须是 JSON 可序列化的。页面刷新后重注入时，保存的数据通过 `__checkpoint__` 变量恢复。

```javascript
// 保存当前进度
await saveCheckpoint({ step: 2, completedItems: ["a", "b"] });

// 下次重注入时，通过 __checkpoint__ 恢复
// __checkpoint__ => { step: 2, completedItems: ['a', 'b'] }
```

**参数：**

| 参数   | 类型  | 说明                    |
| ------ | ----- | ----------------------- |
| `data` | `any` | JSON 可序列化的任意数据 |

**注意事项：**

- `saveCheckpoint` 是异步的，确保使用 `await`
- 每次调用会覆盖之前的检查点（只保留最新一份）
- 检查点数据存储在 Background 内存中，扩展重启后丢失
- 仅对持久化任务（`persistent: true`）有意义，普通任务调用不会报错但无实际效果

### 14.1 重注入感知变量

| 变量                | 类型          | 首次执行时的值 | 重注入时的值                   |
| ------------------- | ------------- | -------------- | ------------------------------ |
| `__isReinject__`    | `boolean`     | `false`        | `true`                         |
| `__reinjectCount__` | `number`      | `0`            | `1`, `2`, `3`...               |
| `__checkpoint__`    | `any \| null` | `null`         | 上次 `saveCheckpoint()` 的数据 |

### 14.2 编写范式

#### 范式一：无状态重注入

适用于脚本可以从头执行、通过当前页面状态判断应做什么的场景。无需使用检查点。

```javascript
// persistent: true, reinjectOn: 'all'
// 任务：等待页面出现特定元素后提取数据

log(`执行次数: ${__reinjectCount__ + 1}, URL: ${location.href}`);

async function waitForElement(sel, timeout = 10000) {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const el = document.querySelector(sel);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 200));
  }
  return null;
}

const target = await waitForElement("#result-panel", 8000);
if (target) {
  return { success: true, data: target.textContent.trim() };
}

// 本次未找到，等待下次页面刷新后重试
return { success: false, retry: true, message: "目标元素未出现" };
```

#### 范式二：有状态检查点

适用于多步骤流程，页面跳转后需从中断处继续的场景。

```javascript
// persistent: true, reinjectOn: 'all'
// 任务：多步骤表单填写（页面跳转到下一步时触发重注入）

const checkpoint = __checkpoint__ || { step: 1, filledFields: [] };
log(`当前步骤: ${checkpoint.step}`);

if (checkpoint.step === 1) {
  const nameInput = document.querySelector("#name");
  if (nameInput) {
    await click(nameInput);
    await type(params.name);
    checkpoint.filledFields.push("name");

    // 保存进度，然后点击"下一步"（可能触发页面跳转）
    checkpoint.step = 2;
    await saveCheckpoint(checkpoint);
    await click(document.querySelector("#next"));
  }
}

if (checkpoint.step === 2) {
  const emailInput = document.querySelector("#email");
  if (emailInput) {
    await click(emailInput);
    await type(params.email);
    await click(document.querySelector("#submit"));
    return { success: true, step: "completed" };
  }
}
```

#### 范式三：跨页面导航

适用于在 A 页面操作后跳转到 B 页面继续的场景。

```javascript
// persistent: true, reinjectOn: 'navigation'
// 任务：搜索页输入关键词 → 点击结果 → 详情页提取数据

const checkpoint = __checkpoint__ || { phase: "search" };
const currentUrl = location.href;

if (checkpoint.phase === "search" && currentUrl.includes("/search")) {
  log("搜索阶段");
  const input = document.querySelector("#search-input");
  await click(input);
  await type(params.keyword);
  await press("Enter");
  await new Promise((r) => setTimeout(r, 2000));

  const firstResult = document.querySelector(".result-item a");
  if (firstResult) {
    checkpoint.phase = "detail";
    checkpoint.resultTitle = firstResult.textContent;
    await saveCheckpoint(checkpoint);
    await click(firstResult); // 触发导航 → 页面跳转 → 自动重注入
  }
}

if (checkpoint.phase === "detail") {
  log("详情页阶段");
  await new Promise((r) => setTimeout(r, 1000));
  const content = document.querySelector(".detail-content");
  return {
    success: true,
    title: checkpoint.resultTitle,
    content: content?.textContent?.trim(),
  };
}
```

### 14.3 持久化任务的生命周期

```
服务器下发 (persistent: true)
    ↓
首次注入执行 ── return 结果 ──→ 任务完成，清理注册
    │
    │ (页面刷新/导航)
    ↓
Background 检测导航 → 检查条件
    ↓ (条件满足)
重注入执行 ── return 结果 ──→ 任务完成，清理注册
    │
    │ (再次刷新/导航)
    ↓
继续重注入... 直到：
  • 任务脚本 return 了结果
  • 达到 maxReinjects 上限
  • 超过 totalTimeout
  • urlPattern 不匹配新 URL
  • 服务器发送 task_cancel 取消
  • 标签页被关闭
```

### 14.4 重要注意事项

1. **检查点保存时机**：在可能触发页面跳转的操作（如 `await click(link)`）**之前**调用 `saveCheckpoint()`，否则页面跳转后检查点来不及保存
2. **幂等性**：持久化任务脚本应设计为可重复执行的，因为重注入时脚本会从头开始运行
3. **首次 vs 重注入**：通过 `__isReinject__` 判断当前是首次执行还是重注入，避免重复操作
4. **return 表示完成**：任务脚本执行 `return` 后，持久化注册即被清除，后续刷新不再重注入
5. **超时行为**：单次执行超时（`timeout`）会导致当前次执行失败并清除注册，不会再重注入

---

## 15. 错误处理规范

### 15.1 任务级别错误

任务脚本中未被 `try/catch` 捕获的异常会被 AutoJS2 自动捕获，并作为任务失败结果上报：

```javascript
// 这个错误会被 AutoJS2 捕获，任务返回 success: false
throw new Error("登录失败");

// 这个错误也会被捕获
const el = document.querySelector(".nonexistent");
el.click(); // TypeError: Cannot read properties of null
```

### 15.2 业务错误用返回值表达

```javascript
// ✅ 推荐：用返回值表达业务失败（任务本身是"成功执行"的）
const loginBtn = document.querySelector("#login-btn");
if (!loginBtn) {
  return { success: false, reason: "找不到登录按钮" };
}

// ✅ 也可以 throw，但任务会标记为失败
if (!loginBtn) {
  throw new Error("找不到登录按钮");
}
```

### 15.3 局部 try/catch

```javascript
let screenshotData = null;
try {
  const img = await screenshot({
    clip: { x: 0, y: 0, width: 400, height: 300 },
  });
  screenshotData = img.data;
} catch (e) {
  await logError("截图失败:", e.message);
  // 截图失败不影响主流程
}

return { data: someData, screenshot: screenshotData };
```

---

## 16. 重要限制与约束

### 16.1 JPEG 截图需要前台标签页

Chrome CDP 的 `Page.captureScreenshot` 对 JPEG 格式要求标签页处于**活跃（前台）**状态。在后台标签页上截 JPEG 会导致 CDP 命令挂起，最终触发超时。

**正确做法：**

```javascript
// 步骤一：在任务执行前，通过独立任务激活标签页
// （在 Python/控制端：先发送 tabActivate 任务，再发送截图任务）

// 步骤二：截图任务中等待渲染器就绪
await new Promise((r) => setTimeout(r, 500));
const img = await screenshot({ format: "jpeg", quality: 80 });
```

**或者**，在截图任务脚本的最开始激活当前标签页：

```javascript
// 在当前 tab 上发出 tabActivate（自己激活自己）
await tabActivate(__ctx__.tabId);
await new Promise((r) => setTimeout(r, 500));
const img = await screenshot({ format: "jpeg", quality: 80 });
```

> PNG 截图无此限制，在后台标签页上也能正常工作。

### 16.2 返回值必须 JSON 可序列化

不可返回 DOM 元素、Function、Symbol、undefined（用 null 代替）、循环引用对象。

### 16.3 截图元素必须可见

`screenshotElement(element)` 要求元素在视口内且宽高大于 0。隐藏元素（`display: none`、`visibility: hidden`、`opacity: 0`）或超出视口的元素均可能导致错误。

```javascript
// ✅ 验证元素可见性
const el = document.querySelector(".target");
const rect = el.getBoundingClientRect();
if (rect.width === 0 || rect.height === 0) {
  return { error: "元素不可见，无法截图" };
}
const img = await screenshotElement(el);
```

### 16.4 tabClose 的限制

#### `beforeunload` 对话框（已自动处理）

`tabClose()` 和服务器侧 `autoClose: true` 机制均已内置 `beforeunload` 处理：关闭前先主动中和 `window.onbeforeunload`，再通过 CDP `Page.handleJavaScriptDialog` 兜底 accept `addEventListener` 注册的匿名处理器。**无需在任务脚本中手动处理 `beforeunload`。**

#### 自毁风险（仍须注意）

在**当前任务脚本所在**的标签页上调用 `tabClose()` 会销毁 Content Script 上下文，导致任务结果无法正常返回。仅在确认关闭的是**其他**标签页时使用；或使用 `delayMs` 预留扫尾时间（后端立即 ACK，脚本有足够时间 `return` 结果后 Tab 再销毁）。

```javascript
// ✅ 安全：关闭之前创建的标签页（即使那个页面有 beforeunload 弹窗，也会自动处理）
const { tabId: newTab } = await tabCreate("https://example.com");
// ... 在 newTab 上操作 ...
await tabClose(newTab);

// ❌ 危险：关闭当前任务所在的标签页——任务结果将无法返回
await tabClose(ctx.tabId);

// ✅ 相对安全：自关闭 + 延迟，脚本先返回结果，Tab 在 delayMs 后销毁
await tabClose(undefined, 2000);
return { success: true };
```

### 16.5 全页截图与数据量控制

不带参数调用 `screenshot()` 只截取**可视视口**区域。在 Bit Browser 等后台运行环境中视口通常只有 400–600px 高，截出的图片只是页面左上角一小块。

**全页截图正确方式**：先用 `setViewport` 扩大视口强制 Chrome 渲染完整页面，再截图，最后 `clearViewport` 恢复：

```javascript
// ✅ 正确：全页截图（无灰色背景）
const w = document.documentElement.scrollWidth;
const h = document.documentElement.scrollHeight;
await setViewport(w, h);
await new Promise((r) => setTimeout(r, 500));
const img = await screenshot({ format: "jpeg", quality: 80 });
await clearViewport();

// ✅ 截取关键区域（速度快，数据量小，无需 setViewport）
const img = await screenshot({ clip: { x: 0, y: 0, width: 500, height: 400 } });

// ❌ 不推荐：captureBeyondViewport 方式（视口外内容未渲染，图片下方会有灰色空白）
// const img = await screenshot({ captureBeyondViewport: true, clip: { x:0,y:0,width:w,height:h } });
```

> ⚠️ 大型 SPA（如 Facebook）完整页面高度可达数千像素，全页截图数据量巨大，容易超时。建议使用 JPEG 格式，或将 `setViewport` 的高度限制在实际需要的范围内（如 `Math.min(h, 3000)`）。

### 16.6 网络/控制台日志需配对使用 Init/Close

`networkLogsInit` 和 `consoleLogsInit` 会占用 CDP 会话资源。务必在任务结束前调用对应的 `Close` 方法释放资源，避免影响后续任务。

### 16.7 反检测特性（生产模式自动启用）

AutoJS2 在生产模式（`VITE_DEBUG_MODE` 非 `true`）下自动启用以下反检测措施：

- **window 零污染**：任务结果通过 CDP `awaitPromise` 直返，不在 `window` 上创建任何全局变量
- **中继键名随机化**：Content Script 与任务脚本之间的 `postMessage` 通信键名每次扩展启动时随机生成
- **注入代码混淆**：内部变量名每次注入时随机化，注释全部移除
- **堆栈指纹清洗**：外层包装函数为匿名函数，注入代码附加 `sourceURL` 伪装为合法第三方脚本 URL

这些措施对任务脚本开发者**完全透明**——所有公开 API（`click`、`type`、`screenshot` 等）和开发者变量（`__logs__`、`__isReinject__`、`__checkpoint__`）保持不变。

> 开发调试时设置 `VITE_DEBUG_MODE=true` 可关闭所有混淆，保留可读变量名和注释。

---

## 17. 推荐原则

### 原则一：始终等待 DOM 就绪

页面元素可能尚未渲染。在操作前应等待目标元素出现：

```javascript
// 轮询等待元素出现
async function waitForElement(selector, timeoutMs = 10000) {
  const start = Date.now();
  while (Date.now() - start < timeoutMs) {
    const el = document.querySelector(selector);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 200));
  }
  throw new Error(`Timeout: element "${selector}" not found in ${timeoutMs}ms`);
}

const btn = await waitForElement("#submit-btn");
await click(btn);
```

### 原则二：操作后等待页面响应

点击、输入等操作触发的页面变化（导航、动画、AJAX）需要等待：

```javascript
await click(loginBtn);
// 等待登录完成（页面跳转或状态变化）
await waitForElement(".dashboard-container", 15000);

// 或等待固定时间
await new Promise((r) => setTimeout(r, 1000));
```

### 原则三：用 params 传递外部输入，不硬编码

```javascript
// ✅ 推荐：通过 params 接收动态值
const { targetUrl, searchQuery, maxItems } = params;

// ❌ 避免：在脚本中硬编码敏感信息
const password = "hardcoded123";
```

### 原则四：返回有意义的结构化数据

```javascript
// ✅ 推荐：返回结构化、可解析的结果
return {
  success: true,
  items: extractedItems,
  meta: {
    count: extractedItems.length,
    url: location.href,
    timestamp: Date.now(),
  },
};

// ❌ 避免：只返回原始字符串
return document.body.innerHTML;
```

### 原则五：记录关键执行步骤

```javascript
log("开始任务，目标:", location.href);
const el = await waitForElement("#target");
log("找到目标元素");
await click(el);
log("点击完成，等待响应");
await new Promise((r) => setTimeout(r, 1000));
log("任务完成");
```

### 原则六：优先使用 DOM 元素而非坐标

坐标在不同分辨率/缩放下会失效，DOM 元素更稳定：

```javascript
// ✅ 推荐：通过选择器定位元素
const btn = document.querySelector('[data-testid="login-button"]');
await click(btn);

// ⚠️ 仅在必要时使用坐标（如 Canvas 操作）
await click(300, 450);
```

### 原则七：控制截图范围和频率

截图是开销最大的操作，建议：

- 使用 `clip` 只截取关键区域，避免拉取无效数据
- 需要全页快照时，使用 `setViewport(w, h)` → `screenshot()` → `clearViewport()` 三步流程；Bit Browser 后台小窗口视口通常只有 400–600px，不扩大视口则截图只有左上角一小块
- 大页面（高度超过 3000px）建议用 JPEG 格式，或将 `setViewport` 高度限制为 `Math.min(h, 3000)` 以控制数据量
- 使用 JPEG 降低数据量时，先激活标签页（`tabActivate`）
- `setViewport` 必须与 `clearViewport` 成对调用，否则页面视口将永久改变

### 原则八：多步任务拆分为独立任务

过长的任务脚本（超过 60 秒）应由控制端拆分为多个独立任务顺序执行，而非在单个任务中等待。这样每步都有独立的超时控制和结果上报。

> 💡 如果多步任务涉及页面跳转，也可以考虑使用**持久化任务**（`persistent: true`）+ `saveCheckpoint()`，由浏览器端自动跨页面续执，无需服务器逐步调度。详见[持久化任务与检查点 API](#14-持久化任务与检查点-api)。

### 原则九：持久化任务脚本应具备幂等性

持久化任务在页面刷新后会从头重新执行脚本。脚本应通过 `__checkpoint__` 或当前页面状态判断执行进度，避免重复操作：

```javascript
// ✅ 通过 checkpoint 判断进度
const checkpoint = __checkpoint__ || { step: 1 };
if (checkpoint.step === 1) {
  // 只在 step 1 时操作...
}

// ✅ 通过页面状态判断
if (document.querySelector(".step2-form")) {
  // 已经在第二步，跳过第一步操作
}

// ❌ 不做判断直接重复执行
await click(document.querySelector("#submit")); // 重注入后可能导致重复提交
```

---

## 18. 完整示例

### 示例一：网页登录

```javascript
// params: { username, password }
const { username, password } = params;

// 等待登录表单
async function waitForElement(sel, timeout = 10000) {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const el = document.querySelector(sel);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 200));
  }
  throw new Error(`Timeout waiting for: ${sel}`);
}

log("等待登录表单...");
const emailInput = await waitForElement('input[type="email"]');
await click(emailInput);
await type(username);

const passInput = await waitForElement('input[type="password"]');
await click(passInput);
await type(password);

const submitBtn = await waitForElement('button[type="submit"]');
await click(submitBtn);

// 等待登录结果
let loginResult = "unknown";
try {
  await waitForElement('.main-feed, .home-page, [data-testid="feed"]', 15000);
  loginResult = "success";
} catch {
  const errorEl = document.querySelector(".error-message, .login-error");
  loginResult = errorEl ? "failed: " + errorEl.textContent.trim() : "timeout";
}

return { loginResult, url: location.href };
```

### 示例二：数据采集

```javascript
// params: { selector, maxItems }
const { selector = ".item", maxItems = 20 } = params;

const elements = document.querySelectorAll(selector);
log("找到元素数量:", elements.length);

const items = [];
for (const el of Array.from(elements).slice(0, maxItems)) {
  items.push({
    text: el.textContent?.trim() ?? "",
    href: el.querySelector("a")?.href ?? null,
    src: el.querySelector("img")?.src ?? null,
  });
}

return {
  count: items.length,
  total: elements.length,
  items,
};
```

### 示例三：截图 + HTTP 上传

```javascript
// params: { uploadUrl, clip }
const { uploadUrl, clip = { x: 0, y: 0, width: 600, height: 400 } } = params;

// 截取页面区域（PNG）
const img = await screenshot({ format: "png", clip });
log("截图完成，大小:", img.data.length, "字符");

// 上传到服务器
const resp = await httpFetch(uploadUrl, {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({
    imageBase64: img.data,
    pageUrl: location.href,
    capturedAt: Date.now(),
  }),
});

const uploadResult = JSON.parse(resp.body);
log("上传结果:", uploadResult.id ?? "ok");

return { uploaded: true, imageUrl: uploadResult.url ?? null };
```

### 示例四：多标签页操作

```javascript
// params: { urls }
const { urls } = params;

const results = [];

for (const url of urls) {
  // 在新标签页中打开
  const { tabId } = await tabCreate(url);
  log("创建标签页:", tabId, url);

  // 等待页面加载（目前 tabCreate 不等待 DOMContentLoaded，需手动等待）
  await new Promise((r) => setTimeout(r, 3000));

  // 在新标签页上截取缩略图（PNG，不需要激活）
  const img = await screenshot({
    format: "png",
    clip: { x: 0, y: 0, width: 400, height: 300 },
    tabId, // 可通过 __ctx__ 所在 tab 中继，操作指定 tabId
  });

  results.push({ url, tabId, thumbnailSize: img.data.length });

  // 关闭标签页
  await tabClose(tabId);
  log("关闭标签页:", tabId);
}

return { count: results.length, results };
```

### 示例五：监控网络请求 + 日志采集

```javascript
// 同时采集网络请求和控制台日志
await networkLogsInit();
await consoleLogsInit();

// 触发页面操作（例如点击"加载更多"）
const loadMoreBtn = document.querySelector('[data-action="load-more"]');
if (loadMoreBtn) {
  await click(loadMoreBtn);
  await new Promise((r) => setTimeout(r, 2000));
}

// 获取采集到的数据
const netLogs = await networkLogsGet({ filter: "/api/", limit: 50 });
const consoleLogs = await consoleLogsGet();

// 清理
await networkLogsClose(true);
consoleLogsClose();

return {
  apiCalls: netLogs.map((l) => ({
    url: l.url,
    method: l.method,
    status: l.response?.status,
  })),
  errors: consoleLogs.filter((l) => l.level === "error").map((l) => l.text),
};
```

### 示例六：表单填写 + 键盘组合键

```javascript
// params: { text }
const { text } = params;

// 找到富文本编辑器
const editor = document.querySelector('[contenteditable="true"], textarea');
if (!editor) return { error: "未找到编辑器" };

await click(editor);

// 全选现有内容，然后替换
await keyDown("Control");
await press("a");
await keyUp("Control");

await new Promise((r) => setTimeout(r, 100));

// 输入新内容
await type(text);

// 换行
await press("Enter");

// 提交（Ctrl+Enter）
await keyDown("Control");
await press("Enter");
await keyUp("Control");

await new Promise((r) => setTimeout(r, 500));

return { submitted: true, length: text.length };
```

### 示例七：持久化任务——跨页面注册流程

```javascript
// persistent: true
// persistentOptions: { reinjectOn: 'all', maxReinjects: 10, totalTimeout: 120000 }
// params: { name, email, password }

const checkpoint = __checkpoint__ || { phase: "register" };
log(
  `当前阶段: ${checkpoint.phase}, 重注入次数: ${__reinjectCount__}, URL: ${location.href}`,
);

async function waitForElement(sel, timeout = 10000) {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const el = document.querySelector(sel);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 200));
  }
  return null;
}

if (checkpoint.phase === "register") {
  const nameInput = await waitForElement('input[name="fullname"]');
  if (!nameInput) return { success: false, reason: "注册表单未找到" };

  await click(nameInput);
  await type(params.name);

  await click(document.querySelector('input[name="email"]'));
  await type(params.email);

  await click(document.querySelector('input[name="password"]'));
  await type(params.password);

  // 保存检查点后再提交（提交可能导致页面跳转）
  await saveCheckpoint({ phase: "verify", email: params.email });
  await click(document.querySelector("#register-btn"));
}

if (checkpoint.phase === "verify") {
  // 注册后跳转到了邮箱验证页面
  const verifyMsg = await waitForElement(".verify-message", 5000);
  if (verifyMsg) {
    return {
      success: true,
      phase: "awaiting_verification",
      message: verifyMsg.textContent.trim(),
      email: checkpoint.email,
    };
  }

  // 可能还在跳转中，等下次重注入
  log("验证页面尚未就绪，等待下次重注入");
}
```

### 示例八：持久化任务——无状态页面监控

```javascript
// persistent: true
// persistentOptions: { reinjectOn: 'reload', maxReinjects: Infinity, totalTimeout: 600000 }
// params: { targetSelector, uploadUrl }

log(`监控执行 #${__reinjectCount__ + 1}, URL: ${location.href}`);

async function waitForElement(sel, timeout = 15000) {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const el = document.querySelector(sel);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 300));
  }
  return null;
}

const target = await waitForElement(params.targetSelector);
if (!target) {
  log("目标元素未出现，等待下次页面刷新");
  // 不 return，让脚本自然结束（pending 状态），等待下次重注入
  return;
}

// 目标出现，采集数据并上报
const data = target.textContent.trim();
const img = await screenshot({ clip: { x: 0, y: 0, width: 600, height: 400 } });

await httpFetch(params.uploadUrl, {
  method: "POST",
  headers: { "Content-Type": "application/json" },
  body: JSON.stringify({
    data,
    screenshot: img.data,
    url: location.href,
    reinjectCount: __reinjectCount__,
    capturedAt: Date.now(),
  }),
});

return { success: true, data, reinjectCount: __reinjectCount__ };
```

### 示例九：Cookie 预注入绕过登录

适用于已通过其他途径（API 登录、Cookie 提取）获得有效 Session Cookie，需要直接打开目标页面操作，而不想重走登录流程的场景。

```javascript
// params: { sessionToken, cfClearance, targetUrl }
// 使用 tabCreate cookies 参数直接以登录态打开目标页面

const { sessionToken, cfClearance, targetUrl } = params;

log("以 Cookie 登录态打开:", targetUrl);

// Cookie 在 browser.tabs.create 之前写入 Cookie Store，
// 首次 HTTP 请求即携带，页面不会经历未登录/重定向状态
const { tabId } = await tabCreate(targetUrl, {
  active: true,
  newWindow: true,
  cookies: [
    {
      name: "session",
      value: sessionToken,
      // domain 缺省由 targetUrl 推断（如 .example.com）
      httpOnly: true,
      secure: true,
    },
    {
      name: "cf_clearance",
      value: cfClearance,
      domain: ".example.com",
    },
  ],
});

log("新窗口已创建，tabId:", tabId);

// tabCreate 来自任务脚本 API 路径，不自动等待页面加载，需手动等待
async function waitForElement(sel, timeout = 15000) {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const el = document.querySelector(sel);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 300));
  }
  return null;
}

// 验证是否直接进入了目标页（而非登录页）
await new Promise((r) => setTimeout(r, 3000));
const currentUrl = location.href;
const isLoginPage =
  currentUrl.includes("/login") || currentUrl.includes("/signin");

if (isLoginPage) {
  await logError("Cookie 无效或已过期，被重定向到登录页:", currentUrl);
  await tabClose(tabId);
  return { success: false, reason: "cookie_expired", url: currentUrl };
}

// 成功进入目标页，开始业务操作
log("已以登录态进入:", currentUrl);
const dashboard = await waitForElement(
  '.dashboard, .home-content, [data-page="home"]',
  10000,
);

const img = await screenshot({
  format: "jpeg",
  quality: 80,
  clip: { x: 0, y: 0, width: 800, height: 600 },
});

await tabClose(tabId);

return {
  success: true,
  url: currentUrl,
  screenshot: img.data,
  hasDashboard: !!dashboard,
};
```

> **注意**：
>
> - `tabCreate` 来自任务脚本 API（`cdp/interface.ts` 路径），不会自动等待页面加载完成，需用 `waitForElement` 或 `setTimeout` 手动等待
> - 服务器侧 `tabId=0` 路径（`injector.ts` 的 `createNewTab`）会自动等待 `loadTimeout` 毫秒（默认 30 秒）
> - Cookie 值含特殊字符（`=`、`;` 等）时无需额外转义，JSON 序列化自动处理

---

### 示例十：cookiesGet 导出 Cookie 并注入新标签页

适用于浏览器已登录某站点，需要在**新标签页**复用当前登录态，而 Cookie 无法从 Python 侧提前提供的场景。

```javascript
// 场景：当前 Tab 已登录 onestream，需在新窗口直接打开推流页
// 无需重新登录，直接从扩展 Cookie Store 读取并注入

// Step 1：导出当前站点 Cookie（原始格式）
const rawCookies = await cookiesGet("https://app.onestream.live", {
  domain: ".onestream.live", // 补充跨子域 Cookie（如 api.* / cdn.*）
  names: ["session", "cf_clearance"], // 只导出会话相关 Cookie，减少噪音
});

log("导出 Cookie 数量:", rawCookies.length);
if (!rawCookies.length) {
  return { success: false, reason: "no_cookies_found" };
}

// Step 2：转换为 CookieToSet[]（tabCreate 要求的格式）
// 注意：session=true 的 Cookie 注入后无法持久化，通常可跳过
const cookies = rawCookies
  .filter((c) => !c.session) // 过滤掉 Session Cookie
  .map(
    ({
      name,
      value,
      domain,
      path,
      secure,
      httpOnly,
      sameSite,
      expirationDate,
    }) => ({
      name,
      value,
      domain,
      path,
      secure,
      httpOnly,
      sameSite,
      ...(expirationDate !== undefined && { expirationDate }),
    }),
  );

log("有效持久 Cookie 数量:", cookies.length);

if (!cookies.length) {
  return { success: false, reason: "all_cookies_are_session_type" };
}

// Step 3：注入 Cookie 并打开新标签页（Cookie 在导航前写入，首请求即携带）
const targetUrl = "https://app.onestream.live/live-events";
const { tabId } = await tabCreate(targetUrl, {
  active: true,
  newWindow: true,
  autoClose: true,
  cookies,
});

log("新窗口已创建，tabId:", tabId);

// Step 4：等待页面加载并验证登录状态
await new Promise((r) => setTimeout(r, 4000));
const currentUrl = location.href;

if (currentUrl.includes("/login") || currentUrl.includes("/signin")) {
  return {
    success: false,
    reason: "cookie_invalid_or_expired",
    url: currentUrl,
  };
}

log("已以登录态进入:", currentUrl);

// 业务操作...
const img = await screenshot({ format: "jpeg", quality: 80 });

return {
  success: true,
  url: currentUrl,
  cookieCount: cookies.length,
  screenshot: img.data,
};
```

> **注意**：
>
> - `cookiesGet` 返回的是 Chrome 原始 `cookie.Cookie[]`，不能直接传给 `tabCreate({ cookies })`，需要先 `.map()` 转换
> - `session=true` 的 Cookie 在 `chrome.cookies.set()` 中会因缺少 `expirationDate` 而无法持久化，建议在转换时过滤
> - `domain` 补充查询适用于单站点 Cookie 分散在多个子域的情况（如 API 子域、CDN 子域）

---

## API 速查表

| API                          | 分类     | 签名                                                          | 说明                                                                                                       |
| ---------------------------- | -------- | ------------------------------------------------------------- | ---------------------------------------------------------------------------------------------------------- |
| `log`                        | 日志     | `log(...args)`                                                | info 批量日志（随结果返回）                                                                                |
| `logInfo`                    | 日志     | `await logInfo(...args)`                                      | info 日志（实时上报）                                                                                      |
| `logError`                   | 日志     | `await logError(...args)`                                     | 错误日志（实时上报）                                                                                       |
| `click`                      | 鼠标     | `await click(elOrX, y?, opts?)`                               | 单击                                                                                                       |
| `dblclick`                   | 鼠标     | `await dblclick(elOrX, y?)`                                   | 双击                                                                                                       |
| `rightClick`                 | 鼠标     | `await rightClick(elOrX, y?)`                                 | 右键                                                                                                       |
| `hover`                      | 鼠标     | `await hover(elOrX, y?, opts?)`                               | 悬停；默认贝塞尔轨迹（`opts.simulate:'bezier'`），可选 `'none'` 直接跳跃                                   |
| `humanWheel`                 | 鼠标     | `await humanWheel(elOrX, y?, { deltaX?, deltaY? })`           | 拟人滚轮（多段 CDP wheel），`deltaX`/`deltaY` 至少其一非 0，步数内部推导                                   |
| `humanWheelAtElement`        | 鼠标     | `await humanWheelAtElement(el, { deltaX?, deltaY?, hover? })` | 先 `hover` 再 `humanWheel`                                                                                 |
| `scrollIntoViewByHumanWheel` | 鼠标     | `await scrollIntoViewByHumanWheel(el, opts?)`                 | 循环滚入视口（主文档竖向 + 横向；`chunkDeltaX`/`chunkDeltaY`）                                             |
| `type`                       | 键盘     | `await type(text)`                                            | 插入文本（快速）                                                                                           |
| `press`                      | 键盘     | `await press(key)`                                            | 按键（down+up）                                                                                            |
| `keyDown`                    | 键盘     | `await keyDown(key)`                                          | 按下键                                                                                                     |
| `keyUp`                      | 键盘     | `await keyUp(key)`                                            | 释放键                                                                                                     |
| `screenshot`                 | 截图     | `await screenshot(opts?)`                                     | 截图（可 `clip`）                                                                                          |
| `screenshotElement`          | 截图     | `await screenshotElement(el, opts?)`                          | 元素截图                                                                                                   |
| `setViewport`                | 截图辅助 | `await setViewport(w, h, opts?)`                              | 扩大视口（全页截图前调用）                                                                                 |
| `clearViewport`              | 截图辅助 | `await clearViewport()`                                       | 恢复默认视口（与 `setViewport` 成对）                                                                      |
| `httpFetch`                  | HTTP     | `await httpFetch(url, opts?)`                                 | 绕 CORS 请求                                                                                               |
| `tabCreate`                  | 标签页   | `await tabCreate(url, opts?)`                                 | 新建标签页/窗口；`opts.cookies` 可在导航前预注入 Cookie（绕过登录）                                        |
| `tabClose`                   | 标签页   | `await tabClose(tabId?, delayMs?)`                            | 关闭标签页；`delayMs>0` 时后端立即 ACK、延时异步关闭，支持自关闭场景                                       |
| `tabList`                    | 标签页   | `await tabList()`                                             | 列出所有标签页                                                                                             |
| `tabActivate`                | 标签页   | `await tabActivate(tabId)`                                    | 激活标签页                                                                                                 |
| `cookiesGet`                 | 标签页   | `await cookiesGet(url, opts?)`                                | 读取扩展 Cookie Store，返回 Chrome 原始 `cookie.Cookie[]`；`opts.domain` 补充查询，`opts.names` 白名单过滤 |
| `networkLogsInit`            | 网络日志 | `await networkLogsInit()`                                     | 开始采集网络日志                                                                                           |
| `networkLogsGet`             | 网络日志 | `await networkLogsGet(opts?)`                                 | 获取网络日志                                                                                               |
| `networkLogsClose`           | 网络日志 | `await networkLogsClose(clear?)`                              | 停止采集                                                                                                   |
| `consoleLogsInit`            | 控制台   | `await consoleLogsInit()`                                     | 开始采集控制台                                                                                             |
| `consoleLogsGet`             | 控制台   | `await consoleLogsGet(opts?)`                                 | 获取控制台日志                                                                                             |
| `consoleLogsClose`           | 控制台   | `consoleLogsClose()`                                          | 清空控制台缓存                                                                                             |
| `grepSource`                 | 搜索     | `await grepSource(query, opts?)`                              | 搜索页面资源                                                                                               |
| `saveCheckpoint`             | 持久化   | `await saveCheckpoint(data)`                                  | 保存检查点（持久化任务专用）                                                                               |

### 持久化任务内置变量速查

| 变量                | 类型          | 说明                     |
| ------------------- | ------------- | ------------------------ |
| `__isReinject__`    | `boolean`     | 是否为重注入执行         |
| `__reinjectCount__` | `number`      | 第几次重注入（0 = 首次） |
| `__checkpoint__`    | `any \| null` | 上次保存的检查点数据     |

### 持久化任务下发参数速查

| 参数                              | 类型                                | 默认值     | 说明                                    |
| --------------------------------- | ----------------------------------- | ---------- | --------------------------------------- |
| `persistent`                      | `boolean`                           | `false`    | 是否启用持久化                          |
| `persistentOptions.reinjectOn`    | `'reload' \| 'navigation' \| 'all'` | `'all'`    | 重注入触发条件                          |
| `persistentOptions.maxReinjects`  | `number`                            | `Infinity` | 最大重注入次数                          |
| `persistentOptions.reinjectDelay` | `number`                            | `0`        | 重注入延迟（毫秒）                      |
| `persistentOptions.totalTimeout`  | `number`                            | —          | 总超时（毫秒，不设则无总超时）          |
| `persistentOptions.urlPattern`    | `string`                            | —          | URL 过滤模式（glob 语法，不设则不过滤） |

---

_文档由 AutoJS2 项目手动维护，与源码同步。v1.5 新增：`tabCreate()` cookies 预注入特性（详见 [WIKI-TabCreateWithCookies-Design.md](./WIKI-TabCreateWithCookies-Design.md)）。v1.6 新增：`cookiesGet()` Cookie 导出特性（详见 [WIKI-CookiesGet-Design.md](./WIKI-CookiesGet-Design.md)）。v1.7 新增：任务脚本注册表与 `taskType` 引用（详见 [WIKI-TaskScript-Registry-Design.md](./WIKI-TaskScript-Registry-Design.md)、[§2.5](#25-任务脚本来源内联与注册表)）；跟踪项见 [WIKI-TaskScript-Registry-Known-Issues.md](./WIKI-TaskScript-Registry-Known-Issues.md)。_
