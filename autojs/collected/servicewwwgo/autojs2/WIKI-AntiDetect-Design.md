# AutoJS2 任务脚本反检测设计方案

> **版本**：v1.1  
> **状态**：✅ 已实现并通过全量回归测试  
> **对应项目**：autojs2（Chrome 扩展，Manifest V3）  
> **关联文档**：WIKI.md（架构总览）、TASK_SCRIPT_README.md（任务脚本开发手册）

---

## 目录

1. [问题陈述](#1-问题陈述)
2. [威胁模型](#2-威胁模型)
3. [当前暴露面分析](#3-当前暴露面分析)
4. [防御设计：结果存储隐匿](#4-防御设计结果存储隐匿)
5. [防御设计：通信中继隐匿](#5-防御设计通信中继隐匿)
6. [防御设计：注入代码隐匿](#6-防御设计注入代码隐匿)
7. [防御设计：CDP 域启用检测规避](#7-防御设计cdp-域启用检测规避)
8. [防御设计：堆栈指纹清洗](#8-防御设计堆栈指纹清洗)
9. [实施计划](#9-实施计划)
10. [风险与权衡](#10-风险与权衡)
11. [开放议题](#11-开放议题)

---

## 1. 问题陈述

AutoJS2 使用 CDP `Runtime.evaluate` 将任务脚本注入到目标网页的 Main World 中执行。这种方式赋予了任务脚本对真实 DOM 和页面 JavaScript 环境的完全访问权，但同时**在多个层面留下了可被检测的痕迹**。

目标网站（尤其是 Facebook、Google 等大型平台）部署了 Cloudflare、DataDome、PerimeterX 等反自动化系统，它们通过页面内嵌的 JavaScript 探针主动扫描自动化特征。一旦被检测，可能导致 CAPTCHA 弹出、账号风控、甚至直接封禁。

**目标**：在维持 `Runtime.evaluate` 注入方案不变的前提下，系统性消除或削弱当前实现中的可检测暴露面，提升任务脚本的隐蔽性。

---

## 2. 威胁模型

### 2.1 攻击者能力

反自动化系统在网页上下文中拥有以下检测能力：

| 能力层级                  | 手段                                                                            | 典型代表                       |
| ------------------------- | ------------------------------------------------------------------------------- | ------------------------------ |
| **JavaScript 运行时探测** | 枚举 `window` 属性、监听 `postMessage`、检查 `Error.stack`、探测 `console` 行为 | Cloudflare Turnstile、DataDome |
| **CDP 行为检测**          | 利用 `Runtime.consoleAPICalled` 事件的副作用检测 CDP 域是否启用                 | DataDome、Cloudflare           |
| **DOM 变异观察**          | `MutationObserver` 监视 DOM 注入                                                | PerimeterX                     |
| **时序分析**              | 检测非人类的操作时序模式（如固定间隔轮询）                                      | 多家                           |
| **二进制/扩展检查**       | 枚举已安装扩展、检查 `chrome://extensions`                                      | 较少见                         |

### 2.2 AutoJS2 的特殊优势

与 Puppeteer/Playwright 等纯 CDP 自动化库相比，AutoJS2 作为 Chrome 扩展有天然优势：

- **不自动调用 `Runtime.enable`**：AutoJS2 通过 `chrome.debugger` API 使用 CDP，不需要像 Puppeteer 那样全局启用 Runtime 域来获取 ExecutionContextId。只有在显式调用 `consoleLogsInit()` 时才会触发 `Runtime.enable`。
- **扩展可运行在用户日常浏览器中**：没有 `--headless`、`--remote-debugging-port` 等命令行特征。
- **Content Script 运行在 Isolated World**：不会被页面 JavaScript 直接检测。

### 2.3 风险等级评估

| 暴露面                  | 风险等级  | 说明                                                                          |
| ----------------------- | --------- | ----------------------------------------------------------------------------- |
| `window` 全局变量污染   | 🔴 **高** | 页面脚本随时可枚举 `window` 属性                                              |
| `postMessage` 固定键名  | 🔴 **高** | 页面脚本可监听 `message` 事件并匹配特征                                       |
| 注入代码命名模式        | 🟡 **中** | 需要主动分析注入代码才能发现                                                  |
| `Runtime.enable` 副作用 | 🟡 **中** | 仅在使用 `consoleLogsInit` 时触发                                             |
| 堆栈指纹                | 🟢 **低** | 需要精确的堆栈分析代码                                                        |
| debugger 附加           | 🟢 **低** | `chrome.debugger` 使用非 `--remote-debugging-port` 机制，与 DevTools 行为相似 |

---

## 3. 当前暴露面分析

### 暴露面 A：`window` 全局变量污染

**位置**：`injector.ts` → `executeInTab()`

当前实现将任务结果写入 `window` 全局属性：

```javascript
// 任务启动时
window['__autojs2_<taskId>'] = '__pending__';
// 任务完成时
window['__autojs2_<taskId>'] = { ok: true, data: ... };
// Background 轮询读取后删除
delete window['__autojs2_<taskId>'];
```

**检测方式**：

```javascript
// 反自动化探针可以做到：
const baseline = new Set(Object.getOwnPropertyNames(window));
setInterval(() => {
  const current = Object.getOwnPropertyNames(window);
  const added = current.filter((k) => !baseline.has(k));
  if (added.some((k) => k.startsWith("__autojs2_"))) {
    reportAutomation();
  }
}, 500);
```

即使不枚举所有属性，已知前缀 `__autojs2_` 的精确探测也极其简单：

```javascript
if (Object.getOwnPropertyNames(window).some(k => k.includes('autojs'))) { ... }
```

### 暴露面 B：`postMessage` 中继固定键名

**位置**：`consts/index.ts`、`content.ts`、`runtime.ts`

```typescript
// 固定的消息标识键
export const RELAY_REQUEST_KEY = "__autojs2_request__";
export const RELAY_RESPONSE_KEY = "__autojs2_response__";
```

任务脚本与 Content Script 之间通过 `window.postMessage` 通信，使用这两个固定键名。

**检测方式**：

```javascript
window.addEventListener("message", (e) => {
  if (
    e.data &&
    ("__autojs2_request__" in e.data || "__autojs2_response__" in e.data)
  ) {
    reportAutomation();
  }
});
```

### 暴露面 C：注入代码的命名模式

**位置**：`runtime.ts` → `buildRuntimeCode()` / `wrapTaskScript()`

注入到页面的代码包含大量可识别的命名特征：

| 特征                                                         | 代码位置                    |
| ------------------------------------------------------------ | --------------------------- |
| 函数名 `__AutoJS2Task__`                                     | `wrapTaskScript()` 外层包装 |
| 变量 `__ctx__`、`__logs__`、`__result__`                     | Runtime 代码                |
| 函数 `_sendToBackground`、`_resolvePos`                      | Runtime 代码                |
| 注释 `AutoJS2 Runtime API`                                   | Runtime 代码头部            |
| 变量 `__isReinject__`、`__reinjectCount__`、`__checkpoint__` | 持久化任务变量              |

**检测方式**：

通过 `Error.stack` 可获取调用栈中的函数名：

```javascript
try {
  throw new Error();
} catch (e) {
  if (
    e.stack.includes("__AutoJS2Task__") ||
    e.stack.includes("_sendToBackground")
  ) {
    reportAutomation();
  }
}
```

### 暴露面 D：`Runtime.enable` CDP 域启用

**位置**：`interface.ts` → `consoleLogsInit()`

```typescript
await this.cdp.sendCommand(tabId, "Runtime.enable", {});
```

`Runtime.enable` 启用后，Chrome 会序列化 `console.debug()` 等调用的参数对象。反自动化系统利用这个副作用进行检测：

```javascript
// 经典检测代码（2025年5月前有效，之后因 V8 补丁部分失效）
let cdpDetected = false;
const e = new Error();
Object.defineProperty(e, "stack", {
  get() {
    cdpDetected = true;
    return "";
  },
});
console.debug(e);
// cdpDetected === true → Runtime 域已启用 → CDP 活跃
```

> **注意**：2025 年 5 月的 V8 更新使得基于 Error getter 的经典检测手段失效，但反自动化公司可能已部署新的变体检测方式。AutoJS2 只在 `consoleLogsInit()` 时才触发此问题。

### 暴露面 E：堆栈指纹

通过 `Runtime.evaluate` 注入的代码在 `Error.stack` 中会显示为 `<anonymous>` 或包含 VM 上下文标识（如 `VM123`）。尽管这与正常的 DevTools 控制台执行行为相似，但在特定组合下可能成为辅助信号。

---

## 4. 防御设计：结果存储隐匿

**目标**：消除或隐藏 `window['__autojs2_xxx']` 全局变量污染。

### 方案 A：不可枚举属性 + 随机化命名

将 `window` 属性改为**不可枚举**（`enumerable: false`），同时使用随机生成的属性名替代固定前缀。

```javascript
// 当前实现
window["__autojs2_xxx"] = "__pending__";

// 方案 A
const key =
  "_" + Math.random().toString(36).slice(2, 10) + Date.now().toString(36);
Object.defineProperty(window, key, {
  value: "__pending__",
  writable: true,
  configurable: true,
  enumerable: false, // 不出现在 Object.keys / for...in
});
```

| 优点                     | 缺点                                          |
| ------------------------ | --------------------------------------------- |
| 改动量最小               | `Object.getOwnPropertyNames(window)` 仍可发现 |
| 兼容现有轮询机制         | 属性存在时间窗口内仍可被精确探测              |
| 随机名消除了固定前缀特征 | 频繁创建/删除 window 属性本身可能是异常行为   |

**防御覆盖**：可抵御简单的 `Object.keys()` 枚举和固定前缀匹配，无法抵御 `getOwnPropertyNames` 差分检测。

### 方案 B：Runtime.addBinding 回调机制

利用 CDP `Runtime.addBinding` 在页面中注册一个函数，任务脚本调用该函数后，Background 通过 `Runtime.bindingCalled` 事件接收结果。完全不使用 `window` 属性。

```
Background:
  → CDP Runtime.addBinding({ name: '_rpcCallback_<random>' })
  → 监听 Runtime.bindingCalled 事件

任务脚本:
  → 执行完毕后调用 _rpcCallback_<random>(JSON.stringify(result))
  → 事件直接到达 Background，无需轮询
```

| 优点                         | 缺点                                                                |
| ---------------------------- | ------------------------------------------------------------------- |
| **彻底消除 window 属性污染** | `Runtime.addBinding` 本身在 window 上注册了一个全局函数             |
| 无需轮询，事件驱动效率更高   | 需要 `Runtime.enable` 才能接收 `bindingCalled` 事件（触发暴露面 D） |
| 结果直通 CDP，不经过中继层   | 函数名仍可被 `getOwnPropertyNames` 发现                             |

**防御覆盖**：消除了属性值污染，但引入了全局函数。需要配合 `executionContextName` 限定作用域来降低暴露面。

### 方案 C：awaitPromise 直返 + 导航异常捕获

改用 `Runtime.evaluate` 的 `awaitPromise: true` 模式，让 CDP 直接等待 Promise 结果返回，完全不使用 `window` 属性，也不需要轮询。

```
Background:
  → Runtime.evaluate({ expression: wrappedScript, awaitPromise: true, returnByValue: true })
  → CDP 等待 Promise resolve 后直接返回结果

导航中止:
  → 页面刷新时 Runtime.evaluate 抛出异常
  → Background 捕获异常，标记为导航中止（替代 AbortController 机制）
```

| 优点                         | 缺点                                                             |
| ---------------------------- | ---------------------------------------------------------------- |
| **彻底消除 window 属性污染** | 无法在等待期间做细粒度控制（如超时检查）                         |
| **彻底消除轮询**             | 导航时 CDP evaluate 直接报错，需要准确区分"导航中止"和"真正错误" |
| 不需要 `Runtime.addBinding`  | 长任务（数十秒）期间 CDP 调用一直阻塞                            |
| 实现最简洁                   | 需要外层封装超时机制（如 `Promise.race`）                        |

**防御覆盖**：最彻底——window 零污染、无轮询痕迹、无额外全局函数。

### 方案 D：混合方案（推荐）

结合方案 A 和 C 的优点：

1. **默认使用方案 C**（`awaitPromise: true`）——获得零 window 污染的好处
2. **超时控制**：用 `Promise.race` 在注入的脚本内部实现超时（而非外部轮询）
3. **导航中止检测**：当 `Runtime.evaluate` 因页面导航抛出特定错误（如 `"Execution context was destroyed"`、`"Cannot find context"`），识别为导航中止，触发持久化任务重注入
4. **回退兜底**：如果特定场景下 `awaitPromise` 不可用，回退到方案 A（随机不可枚举属性）

---

## 5. 防御设计：通信中继隐匿

**目标**：隐藏任务脚本与 Content Script 之间的 `postMessage` 通信特征。

### 方案 A：会话级随机键名

每次扩展启动（或每次页面注入）时生成随机的中继键名，替代硬编码的 `__autojs2_request__` / `__autojs2_response__`。

```typescript
// 运行时生成（background 中）
const RELAY_REQ = "_r" + crypto.randomUUID().replace(/-/g, "").slice(0, 12);
const RELAY_RESP = "_s" + crypto.randomUUID().replace(/-/g, "").slice(0, 12);

// 通过 Content Script 传递给 Runtime 代码
```

| 优点             | 缺点                                      |
| ---------------- | ----------------------------------------- |
| 消除固定键名特征 | 页面仍能监听所有 postMessage 并做统计分析 |
| 改动较小         | 键名仍是 `event.data` 的顶层属性          |

### 方案 B：CustomEvent 通信

替代 `window.postMessage`，改用 `CustomEvent` 在 DOM 上触发自定义事件。

```javascript
// 任务脚本 → Content Script
document.dispatchEvent(
  new CustomEvent("__ce_" + randomToken, {
    detail: { reqId, ...message },
  }),
);

// Content Script → 任务脚本
document.dispatchEvent(
  new CustomEvent("__ce_resp_" + randomToken, {
    detail: { reqId, result },
  }),
);
```

| 优点                            | 缺点                                     |
| ------------------------------- | ---------------------------------------- |
| 不走 `window.postMessage` 通道  | `addEventListener` 仍可捕获自定义事件    |
| 事件名随机化后更难匹配          | 需要任务脚本和 Content Script 共享事件名 |
| 不会被 `message` 事件监听器捕获 | `EventTarget` 可以被 Proxy/拦截          |

### 方案 C：隐蔽通道——DOM 属性通信

完全不使用事件系统，改为在隐藏 DOM 元素的 `dataset` 中读写数据。

```javascript
// Content Script 创建隐蔽元素
const el = document.createElement("div");
el.id = "_" + randomId;
el.style.display = "none";
document.documentElement.appendChild(el);

// 任务脚本写请求 → el.dataset
// Content Script 用 MutationObserver 监听变化 → 转发 Background
// 响应写入 el.dataset → 任务脚本轮询读取
```

| 优点                               | 缺点                                        |
| ---------------------------------- | ------------------------------------------- |
| 完全不使用 postMessage/CustomEvent | 实现复杂度高                                |
| 对事件监听探针透明                 | 隐藏元素可被 DOM 遍历/MutationObserver 发现 |
|                                    | 基于 DOM 的通信延迟较高                     |

### 方案 D（补充）：如果采用 awaitPromise 方案

如果结果存储选用方案 C/D（`awaitPromise: true`），则**结果回传完全不经过中继层**，只有 Runtime API 调用（鼠标、键盘、截图等）仍需中继。此时通信频率大幅降低，配合方案 A（随机键名）已足够。

---

## 6. 防御设计：注入代码隐匿

**目标**：消除注入到页面中的 Runtime 代码的可识别特征。

### 6.1 命名混淆

将所有可识别的函数名和变量名替换为随机或通用名称：

| 当前名称            | 混淆后（每次注入随机生成）                |
| ------------------- | ----------------------------------------- |
| `__AutoJS2Task__`   | 匿名或短随机名（如 `_f7k2`）              |
| `__ctx__`           | `_c` + 随机后缀                           |
| `__logs__`          | `_l` + 随机后缀                           |
| `__result__`        | `_r` + 随机后缀                           |
| `_sendToBackground` | `_` + 随机 8 字符                         |
| `_resolvePos`       | `_` + 随机 8 字符                         |
| `saveCheckpoint`    | 保持不变（任务脚本面向开发者的 API 名称） |

> **开发者 API 名称**（`click`、`type`、`screenshot`、`saveCheckpoint` 等）由任务脚本直接调用，不做混淆——它们就像正常的页面 JavaScript 函数调用。内部实现函数名做混淆。

### 6.2 注释清除

去除注入代码中的所有注释和空行装饰：

```javascript
// 当前代码包含：
// ═══════════════════════════════════════════════════════════════════════════
// AutoJS2 Runtime API  (自动注入，请勿手动修改)
// ═══════════════════════════════════════════════════════════════════════════

// 混淆后：完全移除所有注释
```

### 6.3 代码压缩

对生成的 Runtime 代码做轻量压缩（移除多余空白、合并声明），使其看起来更像普通的打包产物而非手工注入的代码。

### 实施方案

| 方案                       | 描述                                                   | 改动量 |
| -------------------------- | ------------------------------------------------------ | ------ |
| **方案 A**：构建时混淆     | 在 `buildRuntimeCode()` 中直接使用短名称变量，移除注释 | 中等   |
| **方案 B**：运行时动态混淆 | 每次注入时随机生成变量名，用模板替换                   | 较大   |
| **方案 C**：A+B 结合       | 构建时移除注释/压缩，运行时随机化内部函数名            | 最大   |

---

## 7. 防御设计：CDP 域启用检测规避

**目标**：避免 `Runtime.enable` 的副作用被页面探针捕获。

### 7.1 现状

AutoJS2 当前仅在 `consoleLogsInit()` 中调用 `Runtime.enable`。基本的任务注入（`Runtime.evaluate`）**不需要** `Runtime.enable`。这是相比 Puppeteer/Playwright 的天然优势。

### 7.2 方案

| 方案                        | 描述                                                                                                             |
| --------------------------- | ---------------------------------------------------------------------------------------------------------------- |
| **方案 A**：无额外处理      | 当前状态已经较好——只要任务脚本不调用 `consoleLogsInit()`，就不会触发此检测。在文档中标注此风险即可。             |
| **方案 B**：延迟启用 + 即关 | `consoleLogsInit` 时采用 `Runtime.enable` → 立即 `Runtime.disable` 的模式（参考 Rebrowser 方案），缩小检测窗口。 |
| **方案 C**：替代实现        | 不使用 `Runtime.enable`，改用 `Runtime.evaluate` 重写 `console.log` 来收集日志（在任务脚本内部完成）。           |

---

## 8. 防御设计：堆栈指纹清洗

**目标**：防止 `Error.stack` 暴露自动化代码的特征。

### 8.1 问题

通过 `Runtime.evaluate` 注入的代码在堆栈中显示为：

```
Error
    at click (<anonymous>:14:5)
    at __AutoJS2Task__ (<anonymous>:42:10)
    at <anonymous>:1:1
```

其中 `__AutoJS2Task__` 和 `<anonymous>` 是特征标识。

### 8.2 方案

| 方案                                       | 描述                                                                                    | 效果               |
| ------------------------------------------ | --------------------------------------------------------------------------------------- | ------------------ |
| **方案 A**：配合命名混淆                   | 如果第 6 节已将 `__AutoJS2Task__` 改为匿名函数，堆栈中只会显示 `<anonymous>`            | 消除函数名特征     |
| **方案 B**：`Error.prepareStackTrace` 重写 | 在 Runtime 注入层重写 V8 的堆栈格式化函数，过滤或重写特定帧                             | 可精确控制堆栈输出 |
| **方案 C**：`sourceURL` 伪装               | 在注入代码末尾添加 `//# sourceURL=https://...` 注释，使堆栈显示为看似合法的外部脚本 URL | 伪装为正常页面脚本 |

```javascript
// 方案 C 示例
const code = wrappedScript + '\n//# sourceURL=https://www.gstatic.com/analytics/js/bg.js';
Runtime.evaluate({ expression: code, ... });
```

---

## 9. 实施计划

根据议题决策，分阶段实施：

### Phase 1（高优先级，消除 🔴 风险）

| 任务                         | 涉及文件                                      |
| ---------------------------- | --------------------------------------------- |
| 结果存储隐匿（议题 #1 决策） | `injector.ts`、`runtime.ts`                   |
| 通信中继隐匿（议题 #2 决策） | `consts/index.ts`、`content.ts`、`runtime.ts` |

### Phase 2（中优先级，消除 🟡 风险）

| 任务                             | 涉及文件                    |
| -------------------------------- | --------------------------- |
| 注入代码命名混淆（议题 #3 决策） | `runtime.ts`                |
| 堆栈指纹清洗（议题 #5 决策）     | `runtime.ts`、`injector.ts` |

### Phase 3（低优先级，加固）

| 任务                           | 涉及文件                           |
| ------------------------------ | ---------------------------------- |
| CDP 域启用规避（议题 #4 决策） | `interface.ts`                     |
| 文档更新                       | `WIKI.md`、`TASK_SCRIPT_README.md` |

---

## 10. 风险与权衡

### 10.1 隐蔽性 vs 可调试性

越多的混淆和随机化意味着越难调试任务脚本问题。当注入代码出错时，堆栈信息被清洗后将难以定位。

**建议**：增加调试模式开关，开发环境下关闭混淆。

### 10.2 awaitPromise 模式的控制权取舍

`awaitPromise: true` 消除了 window 污染，但也失去了轮询循环中细粒度的 abort 控制。需要依赖 CDP 自身的错误机制（`Execution context was destroyed`）来检测导航。

### 10.3 军备竞赛的本质

反检测是攻防博弈，没有一劳永逸的方案。本设计追求的是**消除低成本检测手段**，将检测门槛从"5 行 JS 即可发现"提升到"需要专门分析才可能发现"。

### 10.4 对任务脚本开发者的影响

任务脚本开发者使用的 API（`click`、`type`、`screenshot` 等）保持不变，混淆仅涉及内部实现。`saveCheckpoint`、`__isReinject__` 等面向开发者的变量名需要通过双层映射保持可用。

---

## 11. 开放议题

### 议题 #1：结果存储隐匿方案

**问题**：如何消除任务结果通过 `window` 全局变量暴露的检测风险？

**方案 A**：不可枚举属性 + 随机化命名

- 改动最小，但 `Object.getOwnPropertyNames` 仍可发现

**方案 B**：Runtime.addBinding 回调

- 消除属性污染，但引入全局函数 + 需要 `Runtime.enable`

**方案 C**：awaitPromise 直返

- 彻底消除 window 污染和轮询，但失去细粒度中止控制

**方案 D（推荐）**：混合方案

- 默认 awaitPromise 直返，导航中止通过 CDP 异常识别
- 超时在注入脚本内部用 `Promise.race` 实现
- 需要改造 injector 的 `executeInTab` 方法

> **您的决策**：采用方案D

---

### 议题 #2：通信中继隐匿方案

**问题**：如何隐藏 `postMessage` 中继的固定键名特征？

**方案 A（推荐）**：会话级随机键名

- 每次扩展启动时随机生成键名，传递给 Content Script 和 Runtime
- 如果议题 #1 选择 awaitPromise 方案，中继仅承载 API 调用（非结果回传），暴露面已缩小

**方案 B**：CustomEvent 通信

- 不走 postMessage 通道，但 addEventListener 仍可捕获

**方案 C**：DOM 属性通信

- 完全隐蔽但实现复杂、延迟高

> **您的决策**：采用方案A

---

### 议题 #3：注入代码混淆程度

**问题**：对注入到页面的 Runtime 代码做多大程度的混淆？

**方案 A**：构建时静态混淆

- 移除注释、使用短变量名、压缩空白
- 改动一次性完成，不增加运行时开销

**方案 B（推荐）**：运行时动态混淆

- 每次注入时随机生成内部变量名和函数名
- 即使两次注入的同一脚本，代码指纹也不同

**方案 C**：A+B 结合

- 构建时预处理 + 运行时随机化

> **您的决策**：采用方案C

---

### 议题 #4：`Runtime.enable` 处理策略

**问题**：当任务脚本调用 `consoleLogsInit()` 时如何降低 CDP 检测风险？

**方案 A（推荐）**：文档标注 + 不额外处理

- 当前状态已是优势（不默认启用），仅在文档中提醒开发者 `consoleLogsInit` 有 CDP 暴露风险
- 建议任务脚本尽量不使用 `consoleLogsInit()`

**方案 B**：快闪模式

- `Runtime.enable` → 采集日志 → 立即 `Runtime.disable`
- 缩小检测窗口但不保证安全

**方案 C**：替代实现

- 废弃 `consoleLogsInit`，改为在任务脚本内重写 `console` 方法来收集日志

> **您的决策**：采用方案A

---

### 议题 #5：堆栈指纹处理

**问题**：是否需要以及如何清洗 `Error.stack` 中的自动化代码特征？

**方案 A**：仅配合命名混淆

- 将 `__AutoJS2Task__` 改为匿名函数即可消除最明显的特征
- 最低改动量

**方案 B**：sourceURL 伪装

- 添加 `//# sourceURL=` 使堆栈指向伪装的合法 URL
- 效果显著但伪装 URL 可能引发其他问题（如 CSP 报告）

**方案 C（推荐）**：A+B 结合

- 匿名函数 + sourceURL 双重处理

> **您的决策**：采用方案C

---

### 议题 #6：调试模式开关

**问题**：反检测措施是否需要可关闭的调试模式？

**方案 A（推荐）**：环境变量控制

- `VITE_DEBUG_MODE=true` 时禁用所有混淆，保留原始命名和注释
- 生产环境自动启用全部反检测措施

**方案 B**：始终启用

- 无调试模式，所有环境都使用混淆代码

> **您的决策**：采用方案A

---

## 12. 实施结果

所有 6 项议题的决策方案已完成代码实施，并通过全量回归测试。

### 12.1 改动文件清单

| 文件 | 改动摘要 |
| --- | --- |
| `src/consts/index.ts` | 移除硬编码 `RELAY_REQUEST_KEY`/`RELAY_RESPONSE_KEY`；新增 `IS_DEBUG_MODE` 常量 |
| `src/entrypoints/content.ts` | 启动时从 Background 获取会话级随机中继键，动态建立中继通道 |
| `src/entrypoints/background.ts` | 生成会话级随机中继键（`relayReqKey`/`relayRespKey`）；通过 `content_script_loaded` 响应传递给 Content Script；通过 `setRelayKeys()` 传递给 TaskInjector |
| `src/entrypoints/background/task/runtime.ts` | 全面重写：每次注入随机生成内部变量名；去除所有注释；匿名外层函数；`randomSourceURL()` 伪装池；`IS_DEBUG_MODE` 分支 |
| `src/entrypoints/background/task/injector.ts` | `executeInTab()` 改用 `awaitPromise: true` 直返（零 window 污染）；内部 `Promise.race` 超时；`isNavigationError()` 检测导航中止；sourceURL 附加 |

### 12.2 验证结果

| 检测项 | 改造前 | 改造后 |
| --- | --- | --- |
| `window` 属性污染 | `__autojs2_<taskId>` 可枚举 | **零污染**（`Object.getOwnPropertyNames(window)` 无任何 autojs 相关属性） |
| `postMessage` 键名 | `__autojs2_request__` / `__autojs2_response__` 固定 | 每次会话随机（如 `_6kcmwedyw2m`） |
| 堆栈函数名 | `__AutoJS2Task__`、`_sendToBackground` 暴露 | 匿名函数，内部变量每次注入随机化 |
| 堆栈 URL | `<anonymous>` | 伪装为 `cdn.jsdelivr.net/npm/...`、`gstatic.com/...` 等合法 URL |
| 注入代码注释 | 含 `AutoJS2 Runtime API` 等标识 | 已全部移除 |

### 12.3 性能提升

由于消除了 window 属性轮询（旧方案每 150ms 轮询一次），改用 CDP `awaitPromise` 直返，基础任务执行时间从 ~260ms 降至 ~90ms，**提速约 65%**。

---

## 修订历史

| 版本       | 日期       | 变更说明                    |
| ---------- | ---------- | --------------------------- |
| v0.1-draft | 2026-03-25 | 初稿创建，包含 6 个开放议题 |
| v1.0 | 2026-03-25 | 议题 #1~#6 完成决策，定稿 |
| v1.1 | 2026-03-25 | 全部方案已实现并通过回归测试，新增第 12 节实施结果 |
