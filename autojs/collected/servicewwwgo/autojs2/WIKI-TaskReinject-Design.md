# AutoJS2 任务脚本页面刷新重注入设计文档

**文档版本：** v1.1  
**状态：** ✅ 已定稿并实施  
**创建日期：** 2026-03-25  
**定稿日期：** 2026-03-25  
**前置文档：** [WIKI.md](./WIKI.md)（AutoJS2 架构设计规范）、[TASK_SCRIPT_README.md](./TASK_SCRIPT_README.md)（任务脚本开发手册）

---

## 摘要

本文档针对 AutoJS2 新增一项特性：**任务脚本在目标标签页刷新或导航时，由 Background 自动重新注入到网页上下文**。当前架构下，任务脚本通过 CDP `Runtime.evaluate` 注入到网页上下文执行，一旦页面刷新，注入的脚本及其执行状态将全部销毁，控制端需要重新下发任务。本特性通过让 Background 感知标签页的导航事件，自动将"可持久化任务"重新注入到刷新后的页面，从而支持跨页面/跨刷新的长生命周期自动化任务。

---

## 目录

1. [背景与问题陈述](#1-背景与问题陈述)
2. [技术调研与可行性分析](#2-技术调研与可行性分析)
3. [设计方案总览](#3-设计方案总览)
4. [详细设计](#4-详细设计)
5. [WebSocket 协议变更](#5-websocket-协议变更)
6. [任务脚本侧 API 变更](#6-任务脚本侧-api-变更)
7. [实施计划](#7-实施计划)
8. [风险与缓解措施](#8-风险与缓解措施)
9. [开放议题（待决策）](#9-开放议题待决策)
10. [附录](#附录)

---

## 1. 背景与问题陈述

### 1.1 当前架构行为

AutoJS2 当前的任务执行流程为：

```
服务器 ──(WebSocket)──→ Background ──(CDP Runtime.evaluate, awaitPromise)──→ 目标网页上下文
                                                                                 │
                                                                            任务脚本执行
                                                                                 │
                                                                           return 结果
                                                                                 │
Background ←──(CDP awaitPromise 直返)────────────────────────────────────────────┘
    │
服务器 ←──(WebSocket)── 任务结果
```

任务脚本通过 CDP `Runtime.evaluate`（`awaitPromise: true`）在页面主世界（Main World）执行，CDP 直接等待 Promise 结果返回，**不在 `window` 上创建任何全局变量**。脚本的所有状态（局部变量、DOM 引用、定时器、Promise 链）都存活于**当前页面的 JavaScript 执行上下文**中。

### 1.2 问题场景

当目标标签页发生以下事件时，页面执行上下文被销毁，注入的任务脚本及其全部状态**不可恢复地丢失**：

| 触发场景                                         | 具体行为                      |
| ------------------------------------------------ | ----------------------------- |
| 用户手动刷新（F5 / Ctrl+R）                      | 页面重新加载，旧上下文销毁    |
| 页面内 JavaScript 刷新（`location.reload()`）    | 同上                          |
| 导航到新 URL（`location.href = ...` / 点击链接） | 旧页面卸载，新页面加载        |
| 服务器端重定向（HTTP 301/302）                   | 页面跳转，旧上下文销毁        |
| 表单提交导致页面跳转                             | 同上                          |
| SPA 框架的硬导航                                 | 部分 SPA 框架可能触发整页刷新 |

**直接后果**：

- CDP `Runtime.evaluate`（`awaitPromise: true`）会因执行上下文销毁而抛出异常（如 `"Execution context was destroyed"`），任务被标记为失败
- 控制端（服务器/Python Control）需要感知任务失败后重新下发任务，增加了外部系统的复杂度
- 对于**跨页面**的自动化流程（如：在 A 页面点击链接跳转到 B 页面后继续操作），当前架构天然无法支持

### 1.3 设计目标

1. **Background 感知导航事件**：当目标标签页刷新或导航时，Background 能实时感知
2. **自动重注入**：对标记为"持久化"的任务，Background 在页面加载完成后自动重新注入任务脚本
3. **状态传递**：支持任务脚本在刷新前保存检查点状态，刷新后恢复执行上下文
4. **向后兼容**：普通（非持久化）任务不受影响，行为与当前一致
5. **服务器协议最小变更**：尽量通过扩展 `TaskPayload` 实现，不引入全新消息类型

---

## 2. 技术调研与可行性分析

### 2.1 页面导航检测 API 对比

Chrome 扩展提供两种主要方式检测页面导航：

#### 方案 A：`chrome.webNavigation` API

```typescript
chrome.webNavigation.onCommitted.addListener((details) => {
  // details.tabId, details.url, details.transitionType, details.frameId
});

chrome.webNavigation.onCompleted.addListener((details) => {
  // 页面加载完成（包括所有资源）
});
```

**事件生命周期**：`onBeforeNavigate → onCommitted → onDOMContentLoaded → onCompleted`

**优点**：

- 提供 `transitionType`（`reload` / `link` / `typed` / `auto_bookmark` / `form_submit`），可精确区分刷新与导航
- `frameId === 0` 可过滤子帧事件，只关注主帧
- 提供 `onDOMContentLoaded` 时机，比 `tabs.onUpdated` 更精确
- 专为导航事件设计，语义清晰

**缺点**：

- 需要额外权限 `webNavigation`（当前 manifest 未声明）
- 事件可能对每次子资源加载也触发（需通过 `frameId` 过滤）

#### 方案 B：`chrome.tabs.onUpdated` API

```typescript
chrome.tabs.onUpdated.addListener((tabId, changeInfo, tab) => {
  if (changeInfo.status === "complete") {
    // 页面加载完成
  }
});
```

**优点**：

- 无需额外权限（`tabs` 权限已有）
- 实现简单

**缺点**：

- 每次页面加载会触发多次（`loading` → `complete`），需做去重
- **无法**区分 `reload` 与首次加载或链接导航
- `changeInfo.url` 仅在 URL 变化时才存在，页面同 URL 刷新时可能不携带
- 不提供 `frameId`，子帧事件也会触发

#### 方案 C：CDP `Page.frameNavigated` 事件

```typescript
// Background 已通过 debugger.attach 连接到标签页
browser.debugger.onEvent.addListener((source, method, params) => {
  if (method === "Page.frameNavigated") {
    // params.frame.id, params.frame.url, params.type
  }
});
```

**优点**：

- 无需额外 Chrome 扩展权限（debugger 已有）
- 与当前 CDP 架构完全一致
- 提供帧级精度

**缺点**：

- 仅在 `debugger` 已 attach 的标签页上才有事件
- 需要手动执行 `Page.enable` 来启用 `Page` 域事件
- 页面导航时执行上下文 ID 变化，需追踪 `Runtime.executionContextCreated`

#### 方案 D：Content Script 通知（利用现有机制）

当前 Content Script 在 `document_start` 时已发送 `content_script_loaded` 消息。由于 Content Script 配置了 `matches: ['<all_urls>']`，页面刷新后浏览器会**自动重新注入** Content Script，因此 Background 每次页面加载都会收到该通知。

```typescript
// 现有 content.ts
browser.runtime.sendMessage({ type: "content_script_loaded" }).catch(() => {});
```

**优点**：

- **零额外权限，零额外 API 调用**
- 利用 Chrome 原生的 Content Script 自动重注入机制
- 时机精确：`document_start` 是页面加载的最早时刻

**缺点**：

- 无法区分 `reload` 和首次加载（但对于重注入逻辑来说，首次加载时不会有待重注入的任务，所以不影响）
- 无法获取 `transitionType`（如果需要只在刷新时重注入，需要额外信息）

### 2.2 技术方案对比总结

| 维度             | webNavigation (A)    | tabs.onUpdated (B) | CDP事件 (C)       | ContentScript通知 (D)    |
| ---------------- | -------------------- | ------------------ | ----------------- | ------------------------ |
| 额外权限         | 需要 `webNavigation` | 不需要             | 不需要            | 不需要                   |
| 区分 reload/导航 | ✅ `transitionType`  | ❌                 | ⚠️ 有限           | ❌                       |
| 子帧过滤         | ✅ `frameId`         | ❌                 | ✅ `frame.id`     | N/A（仅主帧）            |
| 时机精度         | 高（4阶段）          | 低（2阶段）        | 高                | 最早（`document_start`） |
| 实现复杂度       | 中                   | 低                 | 高                | 最低                     |
| 与当前架构耦合   | 低                   | 低                 | 高                | 最低                     |
| 可靠性           | 高                   | 中                 | 中（依赖 attach） | 高                       |

### 2.3 推荐方案

**采用方案 A（webNavigation）+ 方案 D（ContentScript 通知）的组合方案**：

- **主检测：** 使用 `webNavigation.onCompleted`（`frameId === 0`）进行主帧页面导航完成的检测，确保 DOM 结构已就绪，此时可安全进行脚本注入。
- **辅助确认：** 利用 Content Script 在 `document_start` 时发送的 `content_script_loaded` 消息，作为中继通道初始化完成的信号，确保注入时中继层已经可以使用。
- **执行时序：** 在 `webNavigation.onCompleted` 被触发、且检测到该 tab 存在待重注入任务时，需等待收到 Content Script 通知，完成双重校验后再执行注入操作。

理由：`webNavigation` 事件可获取丰富的导航上下文（如 `transitionType` 等信息，便于后续日志与策略决策），`onCompleted` 能保证页面进入可操作状态。Content Script 通知则保证中继层的可靠可用。两者配合，兼具完整性与高可靠性。

> **参见 [议题 #1](#议题-1导航检测机制选择)**：待最终确认实施本检测策略。

### 2.4 重注入时机分析

任务脚本通过 CDP `Runtime.evaluate` 注入，需要：

1. 页面文档已存在（DOM 可操作）
2. Content Script 中继层已就绪（`setupRelay()` 已执行）
3. CDP debugger 仍然 attach 到该标签页

**关键发现**：页面导航后，CDP debugger **保持 attach 状态**（除非手动 detach 或标签页关闭）。这意味着 Background 不需要重新 attach debugger，只需重新 evaluate 即可。

**推荐时机**：`webNavigation.onCompleted`（主帧，`frameId === 0`）触发时，表示页面所有资源加载完毕，此时是最安全的注入时机。若需要更早注入（如在 `DOMContentLoaded` 后），可选用 `onDOMContentLoaded`。

> **见 [议题 #2](#议题-2重注入时机选择)**：请确认注入时机。

---

## 3. 设计方案总览

### 3.1 核心概念：持久化任务（Persistent Task）

引入"持久化任务"概念。服务器下发任务时，通过 `persistent` 字段标记该任务在页面刷新/导航后是否需要重新注入：

```typescript
interface TaskPayload {
  taskId: string;
  tabId: number;
  taskScript: string;
  params: Record<string, any>;
  timeout?: number;
  persistent?: boolean; // 新增：是否持久化（页面刷新后重注入）
  persistentOptions?: {
    // 新增：持久化配置
    reinjectOn?: "reload" | "navigation" | "all"; // 触发重注入的场景
    maxReinjects?: number; // 最大重注入次数
    reinjectDelay?: number; // 重注入延迟（ms）
  };
}
```

### 3.2 架构变更总览

```
┌──────────────────────────────────────────────────────────────────┐
│                    Background Service Worker                      │
│                                                                   │
│  ┌──────────────────────┐   ┌─────────────────────────────────┐  │
│  │  TaskInjector         │   │  TaskRegistry（新增）            │  │
│  │  ├ handleTask()      │   │  ├ register(tabId, taskInfo)    │  │
│  │  ├ executeInTab()    │   │  ├ unregister(tabId, taskId)    │  │
│  │  └ reinjectTask()    │←──│  ├ getByTabId(tabId)            │  │
│  │       (新增)          │   │  └ clear()                      │  │
│  └──────────────────────┘   └─────────────────────────────────┘  │
│                                        ▲                          │
│                                        │                          │
│  ┌─────────────────────────────────────┴──────────────────────┐  │
│  │  NavigationMonitor（新增）                                   │  │
│  │  ├ webNavigation.onCommitted  → 检测导航/刷新               │  │
│  │  ├ webNavigation.onCompleted  → 触发重注入                  │  │
│  │  └ tabs.onRemoved             → 清理注册表                  │  │
│  └────────────────────────────────────────────────────────────┘  │
└──────────────────────────────────────────────────────────────────┘
```

### 3.3 执行流程

#### 3.3.1 首次注入流程（与当前一致 + 注册步骤）

```
服务器下发 Task (persistent=true)
    │
    ▼
Background.TaskInjector.handleTask()
    │
    ├──→ 注入脚本到目标 Tab（与当前一致）
    │
    └──→ TaskRegistry.register(tabId, {     ← 新增步骤
            taskId, taskScript, params,
            timeout, persistentOptions,
            reinjectCount: 0,
            state: null  // 初始无检查点
         })
```

#### 3.3.2 页面刷新后重注入流程

```
目标标签页刷新
    │
    ▼
NavigationMonitor 检测到 webNavigation.onCompleted (frameId=0)
    │
    ▼
TaskRegistry.getByTabId(tabId)  →  找到持久化任务
    │
    ▼
检查重注入条件：
  ├─ reinjectCount < maxReinjects?
  ├─ reinjectOn 匹配当前导航类型?
  └─ 任务未被取消/完成?
    │
    ▼ (条件满足)
    │
等待 Content Script 就绪信号 (content_script_loaded)
    │
    ▼
TaskInjector.reinjectTask(tabId, taskInfo)
    │
    ├──→ 构造新的执行上下文（传入上次保存的 checkpoint state）
    ├──→ CDP Runtime.evaluate 注入包装后的脚本
    └──→ 更新 reinjectCount++
    │
    ▼
继续轮询结果（与首次注入一致）
```

#### 3.3.3 任务完成后清理

```
任务脚本 return 结果
    │
    ▼
Background 收到结果
    │
    ├──→ 发送结果给服务器
    └──→ TaskRegistry.unregister(tabId, taskId)  ← 清理注册
```

---

## 4. 详细设计

### 4.1 TaskRegistry：任务注册表

`TaskRegistry` 是本特性的核心数据结构，负责管理所有"持久化任务"的注册信息。

```typescript
// src/entrypoints/background/task/registry.ts

interface RegisteredTask {
  taskId: string;
  taskScript: string;
  params: Record<string, any>;
  timeout: number | null;
  persistentOptions: PersistentOptions;
  reinjectCount: number;
  checkpoint: any | null; // 任务脚本保存的检查点状态
  registeredAt: number; // 注册时间戳
  lastInjectedAt: number; // 上次注入时间戳
  status: "running" | "pending_reinject" | "completed" | "cancelled";
}

interface PersistentOptions {
  reinjectOn: "reload" | "navigation" | "all";
  maxReinjects: number;
  reinjectDelay: number;
}

const DEFAULT_PERSISTENT_OPTIONS: PersistentOptions = {
  reinjectOn: "all",
  maxReinjects: Infinity,
  reinjectDelay: 0,
};

class TaskRegistry {
  private registry: Map<number, Map<string, RegisteredTask>> = new Map();

  register(tabId: number, task: RegisteredTask): void {
    /* ... */
  }

  unregister(tabId: number, taskId: string): void {
    /* ... */
  }

  getByTabId(tabId: number): RegisteredTask[] {
    /* ... */
  }

  updateCheckpoint(tabId: number, taskId: string, checkpoint: any): void {
    /* ... */
  }

  updateStatus(
    tabId: number,
    taskId: string,
    status: RegisteredTask["status"],
  ): void {
    /* ... */
  }

  incrementReinjectCount(tabId: number, taskId: string): void {
    /* ... */
  }

  clearTab(tabId: number): void {
    /* ... */
  }

  clear(): void {
    /* ... */
  }
}
```

**存储策略**：

> **见 [议题 #3](#议题-3任务注册表的存储策略)**：注册表是否需要持久化到 `browser.storage`。

### 4.2 NavigationMonitor：导航监视器

```typescript
// src/entrypoints/background/task/navigation-monitor.ts

class NavigationMonitor {
  private registry: TaskRegistry;
  private injector: TaskInjector;
  private contentScriptReady: Map<number, boolean> = new Map();

  constructor(registry: TaskRegistry, injector: TaskInjector) {
    this.registry = registry;
    this.injector = injector;
  }

  init(): void {
    // 监听页面导航完成事件
    browser.webNavigation.onCompleted.addListener((details) => {
      if (details.frameId !== 0) return; // 只关注主帧

      this.handleNavigationCompleted(details.tabId, details.url);
    });

    // 监听导航提交（用于获取 transitionType）
    browser.webNavigation.onCommitted.addListener((details) => {
      if (details.frameId !== 0) return;

      this.handleNavigationCommitted(
        details.tabId,
        details.url,
        details.transitionType,
      );
    });

    // 监听标签页关闭
    browser.tabs.onRemoved.addListener((tabId) => {
      this.registry.clearTab(tabId);
      this.contentScriptReady.delete(tabId);
    });
  }

  /** Content Script 就绪通知 */
  notifyContentScriptReady(tabId: number): void {
    this.contentScriptReady.set(tabId, true);
    this.tryReinject(tabId);
  }

  private handleNavigationCommitted(
    tabId: number,
    url: string,
    transitionType: string,
  ): void {
    const tasks = this.registry.getByTabId(tabId);
    if (tasks.length === 0) return;

    // 标记所有该 tab 的持久化任务为 pending_reinject
    for (const task of tasks) {
      if (task.status === "running") {
        const shouldReinject = this.shouldReinject(task, transitionType);
        if (shouldReinject) {
          this.registry.updateStatus(tabId, task.taskId, "pending_reinject");
        } else {
          // 导航类型不匹配，标记为完成并报告
          this.registry.updateStatus(tabId, task.taskId, "cancelled");
        }
      }
    }

    // 重置 Content Script 就绪状态（新页面的 Content Script 尚未加载）
    this.contentScriptReady.set(tabId, false);
  }

  private handleNavigationCompleted(tabId: number, url: string): void {
    this.tryReinject(tabId);
  }

  private tryReinject(tabId: number): void {
    if (!this.contentScriptReady.get(tabId)) return;

    const tasks = this.registry
      .getByTabId(tabId)
      .filter((t) => t.status === "pending_reinject");

    for (const task of tasks) {
      if (task.reinjectCount >= task.persistentOptions.maxReinjects) {
        this.registry.updateStatus(tabId, task.taskId, "cancelled");
        // 上报超出重注入次数
        continue;
      }

      const delay = task.persistentOptions.reinjectDelay;
      if (delay > 0) {
        setTimeout(() => this.doReinject(tabId, task), delay);
      } else {
        this.doReinject(tabId, task);
      }
    }
  }

  private shouldReinject(
    task: RegisteredTask,
    transitionType: string,
  ): boolean {
    const { reinjectOn } = task.persistentOptions;
    if (reinjectOn === "all") return true;
    if (reinjectOn === "reload" && transitionType === "reload") return true;
    if (reinjectOn === "navigation" && transitionType !== "reload") return true;
    return false;
  }

  private async doReinject(tabId: number, task: RegisteredTask): Promise<void> {
    this.registry.incrementReinjectCount(tabId, task.taskId);
    this.registry.updateStatus(tabId, task.taskId, "running");
    await this.injector.reinjectTask(tabId, task);
  }
}
```

### 4.3 TaskInjector 变更

现有 `TaskInjector` 需新增以下能力：

```typescript
// 新增：重注入方法
async reinjectTask(tabId: number, registeredTask: RegisteredTask): Promise<void> {
    const { taskId, taskScript, params, timeout, checkpoint } = registeredTask;

    // 构造包含 checkpoint 的参数
    const reinjectParams = {
        ...params,
        __checkpoint__: checkpoint,         // 上次保存的检查点
        __reinjectCount__: registeredTask.reinjectCount,
        __isReinject__: true,               // 标记这是一次重注入
    };

    const ctx: TaskContext = {
        taskId,
        tabId,
        timeout: timeout,
    };

    const wrappedScript = wrapTaskScript(taskScript, ctx);

    try {
        const outcome = await this.executeInTab(tabId, wrappedScript, reinjectParams, taskId, timeout);

        // 检查结果是否包含新的 checkpoint
        if (outcome.result?.__checkpoint__ !== undefined) {
            // 任务脚本请求保存检查点但继续运行——不上报结果
            this.registry.updateCheckpoint(tabId, taskId, outcome.result.__checkpoint__);
        } else {
            // 任务完成，上报结果并清理注册
            this.sendResult?.({
                taskId,
                success: true,
                result: outcome.result,
                logs: outcome.logs,
            });
            this.registry.unregister(tabId, taskId);
        }
    } catch (err) {
        const isTimeout = err instanceof TaskTimeoutError;
        const message = err instanceof Error ? err.message : String(err);

        this.sendResult?.({
            taskId,
            success: false,
            error: message,
            timedOut: isTimeout,
        });
        this.registry.unregister(tabId, taskId);
    }
}
```

### 4.4 handleTask 变更

在现有 `handleTask` 方法中增加持久化注册步骤：

```typescript
async handleTask(payload: TaskPayload): Promise<void> {
    const { taskId, tabId: rawTabId, taskScript, params, timeout,
            persistent, persistentOptions } = payload;

    // ... 现有 tabId 解析逻辑 ...

    // 新增：如果是持久化任务，注册到 TaskRegistry
    if (persistent) {
        this.registry.register(tabId, {
            taskId,
            taskScript,
            params,
            timeout: timeout ?? null,
            persistentOptions: {
                ...DEFAULT_PERSISTENT_OPTIONS,
                ...(persistentOptions ?? {}),
            },
            reinjectCount: 0,
            checkpoint: null,
            registeredAt: Date.now(),
            lastInjectedAt: Date.now(),
            status: 'running',
        });
    }

    // ... 现有注入执行逻辑 ...

    // 新增：任务完成后清理注册
    // （在 try/catch 的成功分支和错误分支中都要 unregister）
}
```

### 4.5 Content Script 变更

Content Script 需要增加一个标识，让 Background 知道这是哪个标签页的通知：

```typescript
// content.ts — 修改后
browser.runtime
  .sendMessage({
    type: "content_script_loaded",
    // tabId 由 sender.tab.id 自动携带，不需要额外字段
  })
  .catch(() => {});
```

Background 的 `content_script_loaded` 处理逻辑增加通知 NavigationMonitor：

```typescript
if (type === "content_script_loaded") {
  const tabId = sender.tab?.id;
  if (tabId !== undefined) {
    navigationMonitor.notifyContentScriptReady(tabId);
  }
  initialize().catch((err) => log("error", "[BG] Init error:", err));
  sendResponse({ success: true });
  return true;
}
```

### 4.6 wxt.config.ts 权限变更

若采用 `webNavigation` 方案，需在 manifest 中声明权限：

```typescript
permissions: [
    'activeTab',
    'tabs',
    'storage',
    'scripting',
    'alarms',
    'debugger',
    'cookies',
    'background',
    'webNavigation',   // 新增
],
```

> **见 [议题 #1](#议题-1导航检测机制选择)**：若最终选择不使用 webNavigation（如纯 Content Script 通知方案），则不需要此权限。

---

## 5. WebSocket 协议变更

### 5.1 Task 下发消息扩展

在现有 `TaskPayload` 基础上新增两个可选字段：

```typescript
interface TaskPayload {
  taskId: string;
  tabId: number;
  taskScript: string;
  params: Record<string, any>;
  timeout?: number;

  // ─── 新增字段 ───
  persistent?: boolean;
  persistentOptions?: {
    reinjectOn?: "reload" | "navigation" | "all";
    maxReinjects?: number;
    reinjectDelay?: number;
  };
}
```

**默认值**：

- `persistent` 不传或 `false`：与当前行为一致，不持久化
- `persistent: true` 但不传 `persistentOptions`：使用默认值 `{ reinjectOn: 'all', maxReinjects: Infinity, reinjectDelay: 0 }`

### 5.2 Task 结果消息扩展

```typescript
interface TaskResultPayload {
  taskId: string;
  success: boolean;
  result?: any;
  error?: string;
  timedOut?: boolean;
  logs?: LogEntry[];

  // ─── 新增字段 ───
  reinjectCount?: number; // 当前是第几次注入（0 = 首次）
  reinjectEvent?: string; // 触发重注入的导航类型（reload/link/typed 等）
}
```

### 5.3 新增：任务取消消息

为了让服务器能主动终止持久化任务，新增取消消息：

```typescript
// 服务器 → 客户端
interface TaskCancelMessage {
  type: "task_cancel";
  data: {
    taskId: string;
    tabId?: number; // 不传则按 taskId 查找
  };
}

// 客户端 → 服务器（确认取消）
interface TaskCancelAckMessage {
  type: "task_cancel";
  data: {
    taskId: string;
    success: boolean;
    error?: string;
  };
}
```

> **见 [议题 #4](#议题-4是否需要服务器端取消机制)**：请确认是否需要此消息类型。

---

## 6. 任务脚本侧 API 变更

### 6.1 新增内置变量

持久化任务的脚本在被重注入时，可通过以下变量感知重注入状态：

```typescript
// 新增到 Runtime API 注入代码中
const __isReinject__: boolean; // true = 当前是重注入执行
const __reinjectCount__: number; // 第几次重注入（0 = 首次）
const __checkpoint__: any | null; // 上次保存的检查点数据
```

这些变量从 `params` 中提取并作为独立变量暴露（不污染用户的 `params`）。

### 6.2 新增检查点 API

```typescript
/**
 * 保存检查点状态。
 * 当页面即将刷新/导航时，任务脚本可调用此方法保存当前进度，
 * 下次重注入时通过 __checkpoint__ 变量恢复。
 *
 * @param data  JSON 可序列化的任意数据
 */
async function saveCheckpoint(data: any): Promise<void>;
```

**实现原理**：`saveCheckpoint` 通过 Content Script 中继将检查点数据发送给 Background，Background 存入 TaskRegistry。

```javascript
// Runtime API 中注入
async function saveCheckpoint(data) {
  await _sendToBackground({
    type: "task_save_checkpoint",
    taskId: __ctx__.taskId,
    checkpoint: data,
  });
}
```

### 6.3 任务脚本编写范式

#### 范式一：无状态重注入（简单场景）

适用于任务脚本可以从头开始执行，且能通过页面当前状态判断应该做什么的场景：

```javascript
// persistent: true, reinjectOn: 'all'
// 任务：监控页面某个元素，无论页面怎么刷新都持续监控

async function waitForElement(sel, timeout = 10000) {
  const start = Date.now();
  while (Date.now() - start < timeout) {
    const el = document.querySelector(sel);
    if (el) return el;
    await new Promise((r) => setTimeout(r, 200));
  }
  return null;
}

log(`执行次数: ${__reinjectCount__ + 1}`);

const target = await waitForElement("#result-panel");
if (target) {
  const text = target.textContent.trim();
  return { success: true, data: text };
}

// 未找到目标元素，不返回结果（等待下次刷新后重试）
// 注意：需要配合超时机制使用
return { success: false, retry: true };
```

#### 范式二：有状态检查点（复杂场景）

适用于多步骤流程，需要在刷新后从中断处继续的场景：

```javascript
// persistent: true, reinjectOn: 'all'
// 任务：多步骤表单填写流程

const checkpoint = __checkpoint__ || { step: 1, filledFields: [] };

log(`当前步骤: ${checkpoint.step}, 已填写: ${checkpoint.filledFields.length}`);

if (checkpoint.step === 1) {
  const nameInput = document.querySelector("#name");
  if (nameInput && !checkpoint.filledFields.includes("name")) {
    await click(nameInput);
    await type(params.name);
    checkpoint.filledFields.push("name");
    await saveCheckpoint(checkpoint);
  }
  // 点击下一步（可能导致页面跳转）
  const nextBtn = document.querySelector("#next");
  if (nextBtn) {
    checkpoint.step = 2;
    await saveCheckpoint(checkpoint);
    await click(nextBtn);
  }
}

if (checkpoint.step === 2) {
  // 页面已跳转到第二步
  const emailInput = document.querySelector("#email");
  if (emailInput) {
    await click(emailInput);
    await type(params.email);
    // 提交
    await click(document.querySelector("#submit"));
    return { success: true, step: "completed" };
  }
}
```

#### 范式三：页面导航感知（跨页面场景）

适用于需要在 A 页面操作后跳转到 B 页面继续操作的场景：

```javascript
// persistent: true, reinjectOn: 'navigation'
// 任务：在搜索页输入关键词，点击第一个结果，在详情页提取数据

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
    await click(firstResult); // 触发导航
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

---

## 7. 实施计划

### 7.1 新增文件清单

| 文件路径                                                | 说明                         |
| ------------------------------------------------------- | ---------------------------- |
| `src/entrypoints/background/task/registry.ts`           | TaskRegistry 任务注册表      |
| `src/entrypoints/background/task/navigation-monitor.ts` | NavigationMonitor 导航监视器 |

### 7.2 修改文件清单

| 文件路径                                          | 修改内容                                                                                                                        |
| ------------------------------------------------- | ------------------------------------------------------------------------------------------------------------------------------- |
| `src/types/task.ts`                               | 新增 `persistent`、`persistentOptions`、`PersistentOptions`、`RegisteredTask` 类型                                              |
| `src/entrypoints/background/task/injector.ts`     | 新增 `reinjectTask()` 方法；`handleTask()` 中添加注册逻辑；结果处理中添加清理逻辑                                               |
| `src/entrypoints/background/task/runtime.ts`      | `buildRuntimeCode()` 注入 `__isReinject__`、`__reinjectCount__`、`__checkpoint__` 变量和 `saveCheckpoint()` API                 |
| `src/entrypoints/background.ts`                   | 实例化 `TaskRegistry` 和 `NavigationMonitor`；`content_script_loaded` 处理中通知 Monitor；新增 `task_cancel` WebSocket 消息处理 |
| `src/entrypoints/background/websocket/service.ts` | 注册 `task_cancel` 处理器                                                                                                       |
| `src/entrypoints/background/cdp/interface.ts`     | 新增 `task_save_checkpoint` 消息处理                                                                                            |
| `src/consts/index.ts`                             | 新增持久化任务相关常量                                                                                                          |
| `wxt.config.ts`                                   | manifest.permissions 中添加 `webNavigation`（如选用方案 A）                                                                     |

### 7.3 实施阶段

| 阶段                     | 内容                                                | 预估工作量 |
| ------------------------ | --------------------------------------------------- | ---------- |
| **Phase 1：基础设施**    | `TaskRegistry` + `NavigationMonitor` 核心实现       | 中         |
| **Phase 2：注入改造**    | `TaskInjector.reinjectTask()` + `handleTask()` 改造 | 中         |
| **Phase 3：Runtime API** | 检查点变量注入 + `saveCheckpoint()` API             | 小         |
| **Phase 4：协议扩展**    | WebSocket 消息类型扩展 + `task_cancel`              | 小         |
| **Phase 5：集成测试**    | Background 启动流程串联 + 端到端测试                | 中         |

---

## 8. 风险与缓解措施

### 8.1 导航中止检测

**背景**：当前实现使用 CDP `Runtime.evaluate`（`awaitPromise: true`）直接等待任务 Promise 结果。当页面刷新/导航时，CDP 会自动抛出异常（如 `"Execution context was destroyed"`、`"target closed"`）。

**缓解**：

- `injector.ts` 中的 `isNavigationError()` 检测这些 CDP 异常并映射为 `TaskAbortedForReinjectError`
- 为每个执行中的任务维护 `AbortController`，导航事件触发时 `abort()`
- `executeInTab()` 在 CDP 调用完成后检查 `signal?.aborted`，区分主动取消与其他错误

```typescript
// injector.ts 实现
private runningAborts: Map<string, AbortController> = new Map();

function isNavigationError(msg: string): boolean {
    return /context.*(destroyed|invalid)|target closed|session closed/i.test(msg);
}

private async executeInTab(..., signal?: AbortSignal): Promise<...> {
    try {
        cdpResult = await ExecuteCDPCommand(tabId, 'Runtime.evaluate', { expression, awaitPromise: true, returnByValue: true });
    } catch (err) {
        if (signal?.aborted) throw new TaskAbortedForReinjectError(taskId);
        if (isNavigationError(msg)) throw new TaskAbortedForReinjectError(taskId);
        throw err;
    }
}
```

> **注**：旧版使用 `window` 全局变量轮询的方案已被 `awaitPromise` 直返完全替代，不再存在轮询残留风险。

### 8.2 快速连续刷新

**风险**：用户在短时间内多次刷新页面，可能导致多个重注入请求排队。

**缓解**：

- `NavigationMonitor` 使用防抖机制，同一 tab 的重注入请求在 300ms 内只执行最后一次
- 或者在 `onCommitted` 时标记 `pending_reinject`，在 `onCompleted` 时才执行，自然合并了中间的刷新

### 8.3 页面导航到不相关 URL

**风险**：任务原本操作 `facebook.com`，但页面导航到了 `google.com`，重注入后脚本在错误的页面上执行。

**缓解**：

- 可选配置 `urlPattern`：只有导航到匹配 URL 的页面时才重注入

> **见 [议题 #5](#议题-5是否需要-url-过滤)**：请确认是否需要此能力。

### 8.4 CDP Debugger Detach

**风险**：页面导航后 CDP debugger 可能被 detach（极少发生，通常导航不影响 debugger attach 状态）。

**缓解**：`reinjectTask()` 中始终调用 `EnsureCDPAttached(tabId)` 确保 debugger 已 attach。

### 8.5 持久化任务的超时语义变化

**风险**：`timeout` 字段的语义在持久化任务中需要重新定义。原本 `timeout` 是单次执行的超时，但持久化任务可能跨越多次重注入。

> **见 [议题 #6](#议题-6持久化任务的超时语义)**：请确认超时如何计算。

---

## 9. 开放议题（待决策）

### 议题 #1：导航检测机制选择

**问题**：使用哪种 API 检测标签页导航/刷新事件？

| 方案          | 描述                                              | 额外权限        | 区分类型 | 复杂度 |
| ------------- | ------------------------------------------------- | --------------- | -------- | ------ |
| **A（推荐）** | `webNavigation.onCompleted` + Content Script 通知 | `webNavigation` | ✅       | 中     |
| **B**         | 纯 `tabs.onUpdated`                               | 无              | ❌       | 低     |
| **C**         | 纯 Content Script `content_script_loaded` 通知    | 无              | ❌       | 最低   |
| **D**         | CDP `Page.frameNavigated` 事件                    | 无              | ⚠️       | 高     |

**推荐方案 A 理由**：`webNavigation` 是 Chrome 为导航检测专门设计的 API，提供最丰富的信息（`transitionType`、`frameId`）和最可靠的事件时序。额外的 `webNavigation` 权限不会向用户展示额外提示（它是低风险权限）。

**⚠️ 请决策：选择哪种导航检测方案？**

> **您的决策**：推荐使用方案A + 方案D 组合方案

---

### 议题 #2：重注入时机选择

**问题**：页面刷新后，在什么时机重新注入任务脚本？

| 方案          | 时机                                       | 优点         | 缺点                         |
| ------------- | ------------------------------------------ | ------------ | ---------------------------- |
| **A**         | `onDOMContentLoaded`（DOM 就绪）           | 更早执行     | 页面资源可能未加载完         |
| **B（推荐）** | `onCompleted`（所有资源加载完毕）          | 页面完全就绪 | 稍晚                         |
| **C**         | Content Script `document_start` 后立即注入 | 最早         | DOM 未构建，大多数操作会失败 |
| **D**         | `onCompleted` + 额外延迟（如 500ms）       | 最安全       | 最晚                         |

**推荐方案 B 理由**：`onCompleted` 保证页面完全加载，任务脚本可以立即操作 DOM。多数自动化场景（表单填写、元素点击）需要页面完全就绪。

**⚠️ 请决策：选择哪种注入时机？**

> **您的决策**：选择方案B

---

### 议题 #3：任务注册表的存储策略

**问题**：`TaskRegistry` 的数据应该存储在哪里？

| 方案          | 存储位置                  | 优点                                | 缺点                           |
| ------------- | ------------------------- | ----------------------------------- | ------------------------------ |
| **A（推荐）** | 内存（JavaScript Map）    | 简单快速；Background 重启时自动清空 | 扩展崩溃/更新时丢失            |
| **B**         | `browser.storage.session` | 跨 Service Worker 生命周期存活      | 读写异步，略慢；需序列化       |
| **C**         | `browser.storage.local`   | 持久化到磁盘                        | 过于持久，可能导致过期任务残留 |

**推荐方案 A 理由**：当前 Background 配置为 `persistent: true`，不存在 Service Worker 休眠问题。内存存储简单高效，且扩展重启时清空注册表是合理行为（重启后服务器会重新下发任务）。

**⚠️ 请决策：选择哪种存储策略？**

> **您的决策**：选择方案A

---

### 议题 #4：是否需要服务器端取消机制

**问题**：持久化任务一旦注册，将在每次页面刷新后重注入。服务器是否需要主动取消持久化任务的能力？

| 方案          | 描述                                                                         |
| ------------- | ---------------------------------------------------------------------------- |
| **A（推荐）** | 新增 `task_cancel` WebSocket 消息，服务器可随时取消任何持久化任务            |
| **B**         | 不新增，持久化任务仅通过 `maxReinjects` 自动终止，或任务脚本自己 return 结束 |
| **C**         | 不新增独立消息，复用 `task` 消息增加 `action: 'cancel'` 子类型               |

**推荐方案 A 理由**：持久化任务可能是长期运行的，服务器端必须有能力在任意时刻终止它。独立的 `task_cancel` 消息语义清晰。

**⚠️ 请决策：是否需要服务器端取消机制？**

> **您的决策**：选择方案A

---

### 议题 #5：是否需要 URL 过滤

**问题**：持久化任务在页面导航到完全不相关的 URL 时，是否还应该重注入？

| 方案          | 描述                                                                |
| ------------- | ------------------------------------------------------------------- |
| **A**         | 不过滤，任何 URL 变化都重注入（由任务脚本自己判断当前页面是否正确） |
| **B（推荐）** | 支持可选 `urlPattern`，只在匹配的 URL 上重注入                      |
| **C**         | 强制要求 `urlPattern`，不匹配时自动取消任务                         |

**方案 B 配置示例**：

```typescript
persistentOptions: {
    reinjectOn: 'all',
    urlPattern: '*://*.facebook.com/*',  // 只在 Facebook 域名下重注入
}
```

**推荐方案 B 理由**：提供灵活性。不传 `urlPattern` 时默认不过滤（方案 A 行为），传了则过滤。任务脚本的"跨页面"场景（从 A 页面到 B 页面）通常在同一域名下发生。

**⚠️ 请决策：是否需要 URL 过滤能力？**

> **您的决策**：选择方案B

---

### 议题 #6：持久化任务的超时语义

**问题**：持久化任务中 `timeout` 字段应该如何解释？

| 方案          | 描述                                                                            |
| ------------- | ------------------------------------------------------------------------------- |
| **A**         | `timeout` 作为**单次注入**的超时（每次重注入重新计时）                          |
| **B（推荐）** | `timeout` 作为**单次注入**超时 + 新增 `totalTimeout` 作为整个持久化任务的总超时 |
| **C**         | `timeout` 作为**总超时**（从首次注入开始计时，跨所有重注入）                    |

**推荐方案 B**：

```typescript
persistentOptions: {
    reinjectOn: 'all',
    maxReinjects: 10,
    reinjectDelay: 0,
    totalTimeout?: number,  // 总超时（从首次注入算起），不传则无总超时
}
```

**理由**：`timeout` 保持原有语义（单次执行超时），新增 `totalTimeout` 控制整个持久化任务生命周期，语义清晰且向后兼容。

**⚠️ 请决策：超时如何计算？**

> **您的决策**：选择B

---

### 议题 #7：检查点（Checkpoint）机制是否需要

**问题**：是否实现 `saveCheckpoint` / `__checkpoint__` 机制，允许任务脚本在重注入前后传递状态？

| 方案          | 描述                                                                                   |
| ------------- | -------------------------------------------------------------------------------------- |
| **A（推荐）** | 实现完整的检查点机制（`saveCheckpoint()` API + `__checkpoint__` 变量）                 |
| **B**         | 不实现检查点，任务脚本通过页面 URL / DOM 状态自行判断执行阶段                          |
| **C**         | 简化版：仅通过 `params` 传递 `__isReinject__` 和 `__reinjectCount__`，不支持自定义状态 |

**推荐方案 A 理由**：检查点机制是跨页面自动化的核心能力。没有检查点，复杂的多步骤流程（如多页表单）将无法在刷新后恢复到正确步骤。实现成本不高（本质是 Background 内存中存一个 JSON 对象）。

**⚠️ 请决策：是否需要检查点机制？**

> **您的决策**：选择A

---

### 议题 #8：重注入事件是否通知服务器

**问题**：当持久化任务被重注入时，是否需要通知服务器？

| 方案          | 描述                                                                                                          |
| ------------- | ------------------------------------------------------------------------------------------------------------- |
| **A（推荐）** | 发送一条轻量通知消息给服务器（类型 `task_reinject`），携带 `taskId`、`reinjectCount`、`url`、`transitionType` |
| **B**         | 不通知，服务器仅关心最终结果                                                                                  |
| **C**         | 复用 `task_log` 消息类型，以日志形式通知                                                                      |

**推荐方案 A**：

```typescript
// 客户端 → 服务器
interface TaskReinjectNotification {
  type: "task_reinject";
  data: {
    taskId: string;
    tabId: number;
    reinjectCount: number;
    url: string; // 导航后的新 URL
    transitionType: string; // reload / link / typed / ...
  };
}
```

**理由**：服务器端可以据此追踪持久化任务的执行轨迹，有助于监控和调试。

**⚠️ 请决策：是否通知服务器？**

> **您的决策**：选择A

---

### 议题 #9：同一标签页多个持久化任务

**问题**：是否允许同一标签页上同时注册多个持久化任务？

| 方案          | 描述                                       |
| ------------- | ------------------------------------------ |
| **A**         | 允许多个（页面刷新后全部重注入，并发执行） |
| **B（推荐）** | 允许多个，但重注入时按注册顺序串行执行     |
| **C**         | 限制为最多 1 个，新任务注册时覆盖旧任务    |

**推荐方案 B 理由**：与 WIKI 议题 #8 的决策（同 Tab 任务由服务器控制并发）一致，持久化任务的重注入也应避免并发冲突。串行执行更安全。

**⚠️ 请决策：同一 Tab 多个持久化任务如何处理？**

> **您的决策**：选择B

---

## 附录

### 附录 A：新增目录结构

```
autojs2/src/
└── entrypoints/
    └── background/
        └── task/
            ├── injector.ts            # 修改：新增 reinjectTask()
            ├── runtime.ts             # 修改：新增检查点变量和 API
            ├── registry.ts            # 新增：TaskRegistry
            └── navigation-monitor.ts  # 新增：NavigationMonitor
```

### 附录 B：Chrome webNavigation.TransitionType 完整值

| 值                  | 说明                                 | 是否需要重注入（默认）     |
| ------------------- | ------------------------------------ | -------------------------- |
| `link`              | 用户点击链接                         | ✅（`navigation` / `all`） |
| `typed`             | 用户在地址栏输入 URL                 | ✅（`navigation` / `all`） |
| `auto_bookmark`     | 从书签打开                           | ✅（`navigation` / `all`） |
| `auto_subframe`     | 子帧自动加载                         | ❌（仅主帧）               |
| `manual_subframe`   | 子帧手动加载                         | ❌（仅主帧）               |
| `generated`         | Chrome 生成的导航（如 omnibox 建议） | ✅（`navigation` / `all`） |
| `start_page`        | 起始页                               | ❌                         |
| `form_submit`       | 表单提交                             | ✅（`navigation` / `all`） |
| `reload`            | 页面刷新                             | ✅（`reload` / `all`）     |
| `keyword`           | 地址栏关键词搜索                     | ❌                         |
| `keyword_generated` | Chrome 关键词搜索                    | ❌                         |

### 附录 C：修订历史

| 版本       | 日期       | 修订内容                    |
| ---------- | ---------- | --------------------------- |
| v0.1-draft | 2026-03-25 | 初稿创建，包含 9 个开放议题 |
| v1.0       | 2026-03-25 | 议题 #1~#9 完成决策，文档定稿，开始代码生成 |
| v1.1       | 2026-03-25 | 反映反检测改造：§1.1 架构图改为 awaitPromise 直返；§8.1 轮询残留改为导航中止检测 |
