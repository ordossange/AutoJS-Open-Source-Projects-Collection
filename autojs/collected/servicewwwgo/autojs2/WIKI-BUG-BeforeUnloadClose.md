# BUG 修复方案：beforeunload 对话框阻止标签页强制关闭

**文档版本：** v1.0  
**状态：** ✅ 已定稿  
**创建日期：** 2026-04-01  
**定稿日期：** 2026-04-01  
**前置文档：** [WIKI.md](./WIKI.md)（AutoJS2 架构设计规范）、[WIKI-TabAutoClose-Design.md](./WIKI-TabAutoClose-Design.md)（标签页自动关闭设计文档）

---

## 摘要

AutoJS2 的标签页关闭机制（包括 `autoCloseTab` 自动关闭和 `tabClose` Runtime API 关闭）在遇到注册了 `beforeunload` 事件处理器的网页时，会弹出"确认离开"对话框，阻止标签页关闭。本文档分析根因、评估影响范围，并提出多种修复方案供决策。

---

## 目录

1. [问题描述](#1-问题描述)
2. [根因分析](#2-根因分析)
3. [现有代码关闭路径对比](#3-现有代码关闭路径对比)
4. [影响范围分析](#4-影响范围分析)
5. [修复方案](#5-修复方案)
6. [方案对比总结](#6-方案对比总结)
7. [待决策事项](#7-待决策事项)

---

## 1. 问题描述

### 1.1 现象

使用 `autoClose: true`（任务结束后由 injector 自动关闭标签页）或通过 Runtime API `tabClose()` 关闭标签页时，部分网页会弹出浏览器原生的 "确认离开" 对话框（`beforeunload` confirmation dialog），阻止标签页关闭。典型场景包括：

- 包含未提交表单的页面
- SPA 应用（如 React/Vue 路由守卫触发的 `beforeunload`）
- 在线编辑器、邮件撰写页面等

### 1.2 触发条件

网页注册了 `beforeunload` 事件处理器：

```javascript
// 方式一：属性注册
window.onbeforeunload = (e) => {
  e.returnValue = "";
  return "";
};

// 方式二：addEventListener 注册
window.addEventListener("beforeunload", (e) => {
  e.preventDefault();
});
```

### 1.3 期望行为

AutoJS2 在自动化场景下关闭标签页时，应**静默绕过** `beforeunload` 对话框，无需人工干预。

---

## 2. 根因分析

### 2.1 问题一：`autoCloseTab` 未注册 pendingClose

`autoCloseTab()`（`src/entrypoints/background/task/injector.ts:245`）直接调用 `browser.tabs.remove()` 关闭标签页，但**没有在关闭前将 tabId 注册到 `pendingCloseTabIds`**：

```typescript
// injector.ts — autoCloseTab 当前实现
private async autoCloseTab(...): Promise<void> {
    if (!tabOptions?.autoClose || isPersistent) return;
    try {
        if (createdTabId !== undefined) {
            await browser.tabs.remove(createdTabId);      // ← 直接关闭，无 pendingClose 注册
        } else if (createdWindowId !== undefined) {
            await browser.windows.remove(createdWindowId);
        }
    } catch {
        // 静默忽略
    }
}
```

而 `tabClose()`（`src/entrypoints/background/cdp/interface.ts:358`）在调用 `browser.tabs.remove()` 前**会注册 pendingClose**：

```typescript
// interface.ts — tabClose 当前实现
private async tabClose(req, senderTabId) {
    const targetId = req.tabId ?? senderTabId;
    this.cdp.addPendingCloseTabId(targetId);              // ← 注册 pendingClose
    await browser.tabs.remove(targetId);
    this.mousePos.delete(targetId);
    return { success: true };
}
```

### 2.2 问题二：`Page.enable` 未确保调用

`CdpExecutor.initEventListener()`（`executor.ts:143`）通过 `browser.debugger.onEvent` 全局监听 CDP 事件，包括 `Page.javascriptDialogOpening`。当检测到待关闭标签页弹出对话框时，会自动 accept：

```typescript
// executor.ts — 全局 CDP 事件监听
if (
  method === "Page.javascriptDialogOpening" &&
  this.hasPendingCloseTabId(tabId)
) {
  this.removePendingCloseTabId(tabId);
  ExecuteCDPCommand(tabId, "Page.handleJavaScriptDialog", {
    accept: true,
  }).catch(() => {});
}
```

**然而**，`Page.javascriptDialogOpening` 事件依赖 **`Page.enable`** 域命令来启用。当前 `EnsureCDPAttached()`（`utils/index.ts:13`）只执行 `browser.debugger.attach()`，不调用 `Page.enable`：

```typescript
// utils/index.ts — 仅附加 debugger，未启用 Page 域
export async function EnsureCDPAttached(tabId: number): Promise<void> {
  try {
    await browser.debugger.attach({ tabId }, "1.3");
  } catch {
    // 已经附加，忽略
  }
}
```

因此即使 `tabClose()` 注册了 `pendingCloseTabId`，如果 `Page.enable` 从未被调用（没有前置的 `networkLogsInit` 等操作），`Page.javascriptDialogOpening` 事件不会触发，对话框处理器**形同虚设**。

### 2.3 根因总结

| 根因                                            | 影响路径                                | 严重程度                          |
| ----------------------------------------------- | --------------------------------------- | --------------------------------- |
| `autoCloseTab` 未调用 `addPendingCloseTabId`    | `autoCloseTab`（任务自动关闭）          | ⚠️ 高 — 即使事件能触发也不会处理  |
| 关闭前未确保 `Page.enable` 已调用               | `autoCloseTab` + `tabClose`（两条路径） | ⚠️ 高 — 事件无法触发              |
| `browser.tabs.remove()` 不保证绕过 beforeunload | 所有路径                                | ⚠️ 中 — Chrome 行为在版本间不一致 |

---

## 3. 现有代码关闭路径对比

| 维度                                      | `tabClose()` (interface.ts)               | `autoCloseTab()` (injector.ts)                   |
| ----------------------------------------- | ----------------------------------------- | ------------------------------------------------ |
| 调用场景                                  | 任务脚本主动调用 `tabClose()` Runtime API | `tabOptions.autoClose=true` 时任务结束后自动执行 |
| `addPendingCloseTabId` 注册               | ✅ 有                                     | ❌ 无                                            |
| `Page.enable` 确保调用                    | ❌ 无                                     | ❌ 无                                            |
| `Page.javascriptDialogOpening` 能处理弹窗 | ⚠️ 部分有效（依赖 Page 域是否已启用）     | ❌ 完全无效                                      |
| 持有 CdpExecutor 引用                     | ✅ 有（构造时注入）                       | ❌ 无                                            |
| beforeunload 中和脚本                     | ❌ 无                                     | ❌ 无                                            |

---

## 4. 影响范围分析

### 4.1 受影响的代码文件

| 文件                                          | 当前角色                                                        | 修复涉及                                       |
| --------------------------------------------- | --------------------------------------------------------------- | ---------------------------------------------- |
| `src/entrypoints/background/task/injector.ts` | `autoCloseTab()` 方法                                           | 需修改关闭逻辑                                 |
| `src/entrypoints/background/cdp/executor.ts`  | `pendingCloseTabIds` 管理 + `Page.javascriptDialogOpening` 监听 | 可能需扩展                                     |
| `src/entrypoints/background/cdp/interface.ts` | `tabClose()` Runtime API                                        | 需修改以确保 `Page.enable`                     |
| `src/entrypoints/background.ts`               | 组件连接与依赖注入                                              | 可能需传递 `CdpExecutor` 引用给 `TaskInjector` |
| `src/utils/index.ts`                          | `EnsureCDPAttached()` 函数                                      | 视方案可能需修改                               |

### 4.2 可能的副作用

| 副作用                          | 描述                                                                                                                                  | 风险等级                                           |
| ------------------------------- | ------------------------------------------------------------------------------------------------------------------------------------- | -------------------------------------------------- |
| `Page.enable` 引入额外 CDP 事件 | 启用 Page 域后，Chrome 会向 `browser.debugger.onEvent` 发送 `Page.loadEventFired`、`Page.domContentEventFired` 等事件，可能增加消息量 | 低 — 事件被 initEventListener 忽略                 |
| 中和脚本影响网页状态            | 注入 `window.onbeforeunload = null` 可能在极端情况下影响页面逻辑（如果页面通过 `onbeforeunload` 属性判断状态）                        | 极低 — 仅在关闭前执行，且标签页即将被销毁          |
| 对话框自动 accept 误触发        | 如果非 `beforeunload` 的 JS 对话框（如 `alert`、`confirm`）在 `pendingClose` 时间窗口内弹出，会被误 accept                            | 低 — 时间窗口极短（关闭前一瞬间）                  |
| `Page.enable` 与反检测冲突      | `Page.enable` 可能在网页上下文中被检测（部分反自动化检测库检查 CDP 域是否启用）                                                       | 低 — debugger 已附加，Page.enable 不增加额外检测面 |

---

## 5. 修复方案

### 5.1 方案 A：最小修复 — `autoCloseTab` 对齐 `tabClose` + 确保 `Page.enable`

**核心思路**：让 `autoCloseTab` 采用与 `tabClose` 相同的关闭策略，并在两条路径中确保 `Page.enable` 已调用。

**改动内容**：

1. `TaskInjector` 新增 `setCdpExecutor(cdp: CdpExecutor)` 方法，持有 `CdpExecutor` 引用
2. `background.ts` 中调用 `taskInjector.setCdpExecutor(cdpExecutor)` 完成依赖注入
3. `autoCloseTab()` 修改为：

```typescript
private async autoCloseTab(tabOptions, createdTabId, createdWindowId, isPersistent): Promise<void> {
    if (!tabOptions?.autoClose || isPersistent) return;
    try {
        if (createdTabId !== undefined) {
            await EnsureCDPAttached(createdTabId);
            await ExecuteCDPCommand(createdTabId, 'Page.enable');
            this.cdpExecutor!.addPendingCloseTabId(createdTabId);
            await browser.tabs.remove(createdTabId);
        } else if (createdWindowId !== undefined) {
            await browser.windows.remove(createdWindowId);
        }
    } catch {
        // 静默忽略
    }
}
```

4. `tabClose()`（interface.ts）同样在 `addPendingCloseTabId` 前加 `Page.enable`：

```typescript
private async tabClose(req, senderTabId) {
    const targetId = req.tabId ?? senderTabId;
    await this.cdp.ensureAttached(targetId);
    await this.cdp.sendCommand(targetId, 'Page.enable');
    this.cdp.addPendingCloseTabId(targetId);
    await browser.tabs.remove(targetId);
    this.mousePos.delete(targetId);
    return { success: true };
}
```

**优点**：

- 改动量最小（约 +15 行代码）
- 复用现有 `Page.javascriptDialogOpening` 全局事件处理器
- 两条路径行为统一

**缺点**：

- 完全依赖 CDP 事件系统的正确性——若 `Page.javascriptDialogOpening` 事件因 Chrome 版本差异未触发，则仍会失败
- 存在微小时间窗口：`Page.enable` 调用与 `tabs.remove` 之间的事件可能丢失
- `Page.enable` 是幂等操作，但首次调用可能有少量延迟

---

### 5.2 方案 B：脚本中和 + pendingClose 双重保障

**核心思路**：在关闭标签页前，先通过 CDP `Runtime.evaluate` 注入 JavaScript 中和 `beforeunload` 处理器（消除对话框根因），再注册 `pendingClose` 作为兜底保障。

**改动内容**：

1. 同方案 A 的依赖注入
2. 新增共享的 `neutralizeBeforeUnload(tabId)` 方法（放在 `CdpExecutor` 或 `utils` 中）：

```typescript
async function neutralizeBeforeUnload(tabId: number): Promise<void> {
  try {
    await ExecuteCDPCommand(tabId, "Runtime.evaluate", {
      expression: "window.onbeforeunload=null",
      awaitPromise: false,
    });
  } catch {
    // 标签页可能已关闭或上下文已销毁，忽略
  }
}
```

3. `autoCloseTab()` 修改为：

```typescript
private async autoCloseTab(...): Promise<void> {
    if (!tabOptions?.autoClose || isPersistent) return;
    try {
        if (createdTabId !== undefined) {
            await EnsureCDPAttached(createdTabId);
            // 第一重：主动中和 beforeunload 处理器
            await neutralizeBeforeUnload(createdTabId);
            // 第二重：兜底——若 addEventListener 注册的匿名处理器仍触发对话框
            await ExecuteCDPCommand(createdTabId, 'Page.enable');
            this.cdpExecutor!.addPendingCloseTabId(createdTabId);
            await browser.tabs.remove(createdTabId);
        } else if (createdWindowId !== undefined) {
            await browser.windows.remove(createdWindowId);
        }
    } catch {
        // 静默忽略
    }
}
```

4. `tabClose()`（interface.ts）同步修改

**优点**：

- **双重保障**：先主动消除 `window.onbeforeunload`（处理属性注册方式），再用 CDP 事件兜底（处理 `addEventListener` 匿名注册方式）
- 中和脚本直接消除了最常见的 `beforeunload` 注册方式（属性赋值）
- 即使 CDP 事件系统失效，也能处理大部分场景

**缺点**：

- 无法移除通过 `addEventListener` 注册的匿名 `beforeunload` 处理器（JavaScript 语言限制）
- 额外一次 CDP `Runtime.evaluate` 调用（约 5-10ms）
- 改动量中等（约 +25 行代码）

---

### 5.3 方案 C：统一提取 `forceCloseTab` 共享方法

**核心思路**：将关闭标签页的完整策略提取为 `CdpExecutor` 上的共享方法 `forceCloseTab()`，`autoCloseTab` 和 `tabClose` 都调用该方法，确保两条路径行为完全一致。

**改动内容**：

1. `CdpExecutor` 新增 `forceCloseTab(tabId)` 方法：

```typescript
/**
 * 强制关闭标签页，自动处理 beforeunload 对话框。
 * 策略：中和 onbeforeunload → 启用 Page 域 → 注册 pendingClose → tabs.remove
 */
async forceCloseTab(tabId: number): Promise<void> {
    await this.ensureAttached(tabId);

    // 主动中和 beforeunload 属性处理器
    try {
        await this.sendCommand(tabId, 'Runtime.evaluate', {
            expression: 'window.onbeforeunload=null',
            awaitPromise: false,
        });
    } catch { /* 忽略 */ }

    // 启用 Page 域事件 + 注册 pendingClose
    try {
        await this.sendCommand(tabId, 'Page.enable');
    } catch { /* 忽略 */ }
    this.addPendingCloseTabId(tabId);

    await browser.tabs.remove(tabId);
}
```

2. `autoCloseTab()`（injector.ts）简化为：

```typescript
private async autoCloseTab(...): Promise<void> {
    if (!tabOptions?.autoClose || isPersistent) return;
    try {
        if (createdTabId !== undefined) {
            await this.cdpExecutor!.forceCloseTab(createdTabId);
        } else if (createdWindowId !== undefined) {
            await browser.windows.remove(createdWindowId);
        }
    } catch { /* 静默忽略 */ }
}
```

3. `tabClose()`（interface.ts）简化为：

```typescript
private async tabClose(req, senderTabId) {
    const targetId = req.tabId ?? senderTabId;
    await this.cdp.forceCloseTab(targetId);
    this.mousePos.delete(targetId);
    return { success: true };
}
```

**优点**：

- **架构最干净**：关闭逻辑集中在 `CdpExecutor.forceCloseTab()` 一处，两条路径共享
- 未来新增的关闭路径不需要重新实现处理逻辑
- 双重保障（中和脚本 + CDP 事件兜底）
- 消除两条路径的行为不一致

**缺点**：

- 改动范围较大（`executor.ts` + `interface.ts` + `injector.ts` + `background.ts`）
- `tabClose` 的行为变更（从简单的 `tabs.remove` 变为完整的 `forceCloseTab`），需要测试回归
- 改动量最大（约 +30 行代码，重构 ~10 行）

---

### 5.4 方案 D：增强中和脚本 — 拦截 addEventListener + 清除属性

**核心思路**：在方案 B/C 的中和脚本基础上，增强为同时覆写 `addEventListener` 以阻止后续 `beforeunload` 注册（虽无法移除已有的匿名处理器，但可阻止新的注册）。此方案可与方案 A/B/C 任一组合。

**中和脚本内容**：

```javascript
// 1. 清除属性注册的 beforeunload 处理器
window.onbeforeunload = null;

// 2. 覆写 addEventListener，拦截后续 beforeunload 注册
// （无法移除已有的匿名处理器，但可阻止新的）
(function () {
  var orig = EventTarget.prototype.addEventListener;
  EventTarget.prototype.addEventListener = function (type) {
    if (type === "beforeunload") return;
    return orig.apply(this, arguments);
  };
})();
```

> **注意**：这种覆写方式比直接覆写 `window.addEventListener` 更彻底，因为它修改的是原型链上的方法。但已通过 `addEventListener` 注册的匿名处理器仍然无法移除——这是 JavaScript 语言的根本限制，只能通过 CDP 事件兜底处理。

**优点**：

- 覆盖面更广：属性注册 + 阻止新注册
- 可作为独立增强叠加到方案 A/B/C 上

**缺点**：

- 修改 `EventTarget.prototype` 可能触发反检测机制（检测原型链是否被篡改）
- 仍无法移除已有的匿名 `addEventListener` 处理器
- 由于标签页即将关闭，"阻止新注册"的实际意义有限

---

## 6. 方案对比总结

| 维度                                   | 方案 A (最小修复) |   方案 B (双重保障)    |   方案 C (统一提取)    |      方案 D (增强中和)      |
| -------------------------------------- | :---------------: | :--------------------: | :--------------------: | :-------------------------: |
| **能处理 `onbeforeunload` 属性注册**   | ✅ 通过 CDP 事件  | ✅ 主动中和 + CDP 兜底 | ✅ 主动中和 + CDP 兜底 |         ✅ 主动中和         |
| **能处理 `addEventListener` 匿名注册** | ✅ 通过 CDP 事件  |      ✅ CDP 兜底       |      ✅ CDP 兜底       | ⚠️ 已有的无法移除，依赖 CDP |
| **不依赖 CDP 事件正确触发**            |        ❌         |     ⚠️ 部分不依赖      |     ⚠️ 部分不依赖      |        ⚠️ 部分不依赖        |
| **两条关闭路径一致性**                 |    ✅ 手动对齐    |      ✅ 手动对齐       | ✅ 共享方法，天然一致  |        — (叠加方案)         |
| **改动量**                             |      ~15 行       |         ~25 行         |         ~30 行         |        ~10 行 (叠加)        |
| **架构整洁度**                         |      ⭐⭐⭐       |         ⭐⭐⭐         |       ⭐⭐⭐⭐⭐       |              —              |
| **反检测风险**                         |        无         |          极低          |          极低          |     ⚠️ 低（原型链修改）     |
| **可靠性排序**                         |       第 3        |          第 2          |          第 1          |          叠加增强           |

---

## 7. 决策结果

### 决策 1：选择主修复方案

> **决策**：采用 **方案 C（统一提取 `forceCloseTab` 共享方法）**

理由：架构最干净，关闭逻辑集中在 `CdpExecutor.forceCloseTab()` 一处，两条路径天然一致，未来无需重复维护。

### 决策 2：是否叠加方案 D 增强中和脚本

> **决策**：**不叠加**方案 D

理由：方案 C 中已有 `window.onbeforeunload = null`（中和属性注册）+ CDP `Page.handleJavaScriptDialog` 兜底（处理 `addEventListener` 匿名注册），双重保障已足够。方案 D 的原型链修改有反检测风险，且由于标签页即将关闭，"阻止新注册"的实际意义有限。

### 决策 3：`Page.enable` 的调用时机

> **决策**：采用 **选项 3a — 仅在关闭前调用**

即只在 `forceCloseTab()` 方法内部调用 `Page.enable`，按需启用，最小化副作用。不修改 `EnsureCDPAttached`，不影响其他 CDP 交互路径。

### 决策 4：`pendingCloseTabIds` 对话框处理次数

> **决策**：采用 **选项 4a — 保持现状（一次即移除）**

`beforeunload` 通常只弹一次对话框，当前行为足够。`background.ts` 的 `tabs.onRemoved` 监听器中已有 `removePendingCloseTabId` 兜底清理。

---

## 8. 定稿实施方案

基于以上决策，最终实施方案为 **方案 C**：在 `CdpExecutor` 上新增 `forceCloseTab()` 共享方法，`autoCloseTab` 和 `tabClose` 都调用该方法。

### 8.1 `CdpExecutor.forceCloseTab()` 实现

```typescript
/**
 * 强制关闭标签页，自动处理 beforeunload 对话框。
 * 策略：中和 onbeforeunload → 启用 Page 域 → 注册 pendingClose → tabs.remove
 */
async forceCloseTab(tabId: number): Promise<void> {
    await this.ensureAttached(tabId);

    // 主动中和 beforeunload 属性处理器
    try {
        await this.sendCommand(tabId, 'Runtime.evaluate', {
            expression: 'window.onbeforeunload=null',
            awaitPromise: false,
        });
    } catch { /* 忽略：上下文可能已销毁 */ }

    // 启用 Page 域事件（确保 Page.javascriptDialogOpening 能触发）
    try {
        await this.sendCommand(tabId, 'Page.enable');
    } catch { /* 忽略 */ }

    // 注册 pendingClose，使全局事件监听器能自动 accept beforeunload 对话框
    this.addPendingCloseTabId(tabId);

    await browser.tabs.remove(tabId);
}
```

### 8.2 `autoCloseTab()` 简化

```typescript
private async autoCloseTab(
    tabOptions: TabCreateOptions | undefined,
    createdTabId: number | undefined,
    createdWindowId: number | undefined,
    isPersistent?: boolean,
): Promise<void> {
    if (!tabOptions?.autoClose || isPersistent) return;
    try {
        if (createdTabId !== undefined) {
            await this.cdpExecutor!.forceCloseTab(createdTabId);
        } else if (createdWindowId !== undefined) {
            await browser.windows.remove(createdWindowId);
        }
    } catch { /* 静默忽略 */ }
}
```

### 8.3 `tabClose()` 简化

```typescript
private async tabClose(req: CdpInterfaceRequest, senderTabId: number): Promise<CdpInterfaceResponse> {
    const targetId = req.tabId ?? senderTabId;
    await this.cdp.forceCloseTab(targetId);
    this.mousePos.delete(targetId);
    return { success: true };
}
```

### 8.4 依赖注入

`TaskInjector` 新增 `setCdpExecutor()` 方法，在 `background.ts` 中完成注入：

```typescript
// background.ts
taskInjector.setCdpExecutor(cdpExecutor);
```

### 8.5 实施步骤

| 步骤 | 文件 | 改动 |
|------|------|------|
| 1 | `src/entrypoints/background/cdp/executor.ts` | 新增 `forceCloseTab()` 方法 |
| 2 | `src/entrypoints/background/task/injector.ts` | 新增 `setCdpExecutor()` + 修改 `autoCloseTab()` 调用 `forceCloseTab` |
| 3 | `src/entrypoints/background/cdp/interface.ts` | 修改 `tabClose()` 调用 `forceCloseTab` |
| 4 | `src/entrypoints/background.ts` | 新增 `taskInjector.setCdpExecutor(cdpExecutor)` |
| 5 | `autojs2/WIKI-TabAutoClose-Design.md` | 更新 §4.2、§8 反映 forceCloseTab 设计 |
| 6 | `autojs2/WIKI.md` | 修订历史更新为 v1.3 |

---

## 附录

### A. 受影响文件清单

| 文件                                          | 影响类型 | 说明                                              |
| --------------------------------------------- | -------- | ------------------------------------------------- |
| `src/entrypoints/background/cdp/executor.ts`  | 修改     | 新增 `forceCloseTab()` 方法                       |
| `src/entrypoints/background/task/injector.ts` | 修改     | 新增 `setCdpExecutor()` + `autoCloseTab()` 简化   |
| `src/entrypoints/background/cdp/interface.ts` | 修改     | `tabClose()` 改为调用 `forceCloseTab()`           |
| `src/entrypoints/background.ts`               | 修改     | 新增 `taskInjector.setCdpExecutor(cdpExecutor)`   |
| `autojs2/WIKI-TabAutoClose-Design.md`         | 文档更新 | 更新 §4.2、§8 反映 forceCloseTab + beforeunload   |
| `autojs2/WIKI.md`                             | 文档更新 | 修订历史 v1.3                                     |

### B. 核心改动量估算（方案 C）

| 文件 | 新增 | 修改 |
|------|:----:|:----:|
| `executor.ts` | +18 行（`forceCloseTab` 方法） | 0 行 |
| `injector.ts` | +5 行（`setCdpExecutor` + 字段声明） | ~8 行（`autoCloseTab` 简化） |
| `interface.ts` | 0 行 | ~5 行（`tabClose` 简化） |
| `background.ts` | +1 行（依赖注入） | 0 行 |
| **合计** | **~24 行** | **~13 行** |

### C. 关键不变量

1. **`sendResult` 必须在关闭标签页之前完成**（TabAutoClose 核心约束不变）
2. **关闭操作的错误必须静默捕获**（不影响主流程）
3. **持久化任务不触发 autoClose**（与 TabAutoClose 设计一致）
4. **`Page.enable` 必须在 `addPendingCloseTabId` 之前调用**（确保事件能触发）

### D. `beforeunload` 对话框的 CDP 行为说明

Chrome 的 `Page.javascriptDialogOpening` 事件对 `beforeunload` 对话框的行为：

```json
{
  "method": "Page.javascriptDialogOpening",
  "params": {
    "url": "https://example.com",
    "message": "",
    "type": "beforeunload",
    "hasBrowserHandler": false,
    "defaultPrompt": ""
  }
}
```

通过 `Page.handleJavaScriptDialog({ accept: true })` 可以接受（等同于用户点击"离开"），通过 `{ accept: false }` 拒绝（等同于用户点击"留在此页"）。关闭场景中始终使用 `accept: true`。
