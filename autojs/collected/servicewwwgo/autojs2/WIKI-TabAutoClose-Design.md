# AutoJS2 标签页自动关闭（TabAutoClose）设计文档

> ⚠️ **已被取代 (Superseded 2026-04-15)**：本方案（injector 侧 `tabOptions.autoClose` → `browser.tabs.remove`）已由
> [`control2/WIKI-TabAutoClose-ScriptSide-Design.md`](../control2/WIKI-TabAutoClose-ScriptSide-Design.md) 取代。
> 新方案将关闭责任下沉到任务脚本顶层 `try/finally`，调用 `tabClose(undefined, delayMs)` 延迟自关，脱离 Python 端与 injector 的生命周期耦合。
> `TabCreateOptions.autoClose` 字段仍保留为 no-op（向后兼容）。本文仅作历史参考。

**文档版本：** v1.0
**状态：** 🪦 Superseded（历史参考）
**创建日期：** 2026-03-25

**前置文档：** [WIKI.md](./WIKI.md)（AutoJS2 架构设计规范）、[TASK_SCRIPT_README.md](./TASK_SCRIPT_README.md)（任务脚本开发手册）  
**关联 BUG 修复：** [WIKI-BUG-BeforeUnloadClose.md](./WIKI-BUG-BeforeUnloadClose.md)（beforeunload 对话框阻止关闭，已定稿：方案 C — 统一提取 `forceCloseTab`）

---

## 摘要

AutoJS2 在 `tabId=0` 模式下为任务创建独立标签页/窗口，任务结束后需将其关闭。当前方案由调用端（Python Control2）在收到任务结果后，通过额外发送一条 `tabClose` 任务脚本来执行关闭，存在多个窗口泄漏场景：调用端超时、WebSocket 断线、调用端进程崩溃等情况下，临时窗口将残留在浏览器中，逐渐消耗资源。

本文档提出一种 **injector 侧自动关闭（TabAutoClose）** 机制：在 `TabCreateOptions` 中新增 `autoClose` 字段，由 AutoJS2 Background `TaskInjector` 在任务结束（无论成功/失败/超时）后，直接通过浏览器原生 API（`browser.tabs.remove` / `browser.windows.remove`）关闭对应标签页，关闭动作在结果上报之后执行，不影响任务结果的传递。

---

## 目录

1. [背景与问题陈述](#1-背景与问题陈述)
2. [技术调研与可行性分析](#2-技术调研与可行性分析)
3. [设计方案总览](#3-设计方案总览)
4. [详细设计](#4-详细设计)
5. [协议变更](#5-协议变更)
6. [调用端适配（Control2）](#6-调用端适配control2)
7. [实施计划](#7-实施计划)
8. [风险与缓解措施](#8-风险与缓解措施)
9. [开放议题](#9-开放议题)

---

## 1. 背景与问题陈述

### 1.1 当前关闭链路

`tabId=0` 任务的生命周期如下：

```
Python send_task(tab_id=0, tab_options={url, newWindow, active})
    │
    ▼
AutoJS2 injector.createNewTab()          ← 创建独立窗口
    │  tabId 保存在 createdTabId
    ▼
TaskScript 注入并执行
    │
    ▼
sendResult({ ..., tabId: createdTabId }) ← 结果回传（携带 tabId）
    │
    ▼
Python send_task() 返回 result
    │
    ▼
finally: _close_tab(os_client, created_tab_id)
    │  内部：send_task(script="tabClose(X)", tab_id=-1)
    ▼
AutoJS2 在主标签页上下文执行 tabClose(X)  ← 关闭临时窗口
```

关闭动作需要两次 WebSocket 往返（任务结果 + 关闭任务），且 Python 端必须成功收到带 `tabId` 的结果。

### 1.2 窗口泄漏场景

以下任何一种情况都会导致临时窗口无法关闭，逐步累积：

| # | 场景 | 根因 |
|---|------|------|
| 1 | `send_task` 超时（返回 `None`） | `result` 为 `None`，`tabId` 拿不到，`finally` 跳过关闭 |
| 2 | WebSocket 断线后重连 | 同上，`send_task` 返回 `None` |
| 3 | 任务脚本执行时间超过 `timeout` | AutoJS2 向 Python 回传超时错误，但超时错误结果中**不携带 `tabId`**（见下文分析） |
| 4 | Python 进程崩溃 / 强制终止 | `finally` 不执行 |
| 5 | `_close_tab` 本身失败 | 使用 `tab_id=-1`（主标签页），若主标签页状态异常则关闭命令失败 |

### 1.3 超时结果不携带 tabId 的问题

查看当前 `injector.ts` 实现：

```typescript
// 当前 handleTask：超时路径
} catch (err) {
    const isTimeout = err instanceof TaskTimeoutError;
    this.sendResult?.({
        taskId, success: false, error: message, timedOut: isTimeout,
        ...(createdTabId !== undefined ? { tabId: createdTabId } : {}),  // ← 超时时也携带
    });
}
```

当前代码超时时**确实会**携带 `tabId`，但问题在于：**任务超时时 Python 的 `send_task` 已经因等待超时而返回 `None`**，所以 Python 侧永远看不到超时结果中的 `tabId`。

### 1.4 设计目标

1. **injector 侧保证关闭**：不依赖调用端能正常收到 `tabId`
2. **关闭在结果上报之后**：确保 WebSocket 结果帧先发送，再关闭标签页
3. **向后兼容**：默认不改变现有行为，只有显式传入 `autoClose: true` 才启用
4. **调用端可选简化**：启用 `autoClose` 后，Python 的 `_close_tab` 可移除

---

## 2. 技术调研与可行性分析

### 2.1 关闭 API 对比

#### 方案 A：从任务脚本内调用 `tabClose()`

```javascript
// onestream.js 末尾（任务脚本内）
await tabClose(ctx.tabId);
return { success: true };
```

**优点：** 无需改 AutoJS2  
**缺点：**  
- 关闭当前 tab 会销毁执行上下文，`return { success: true }` **发不出去**（见 [TASK_SCRIPT_README.md 16.4](./TASK_SCRIPT_README.md)）  
- 脚本内 `tabClose(ctx.tabId)` 等同于自毁，任务结果丢失

#### 方案 B：Python finally + tabClose 任务（当前方案）

见 §1.1，存在 §1.2 描述的所有泄漏场景。

#### 方案 C：injector 侧 `browser.tabs.remove()` / `browser.windows.remove()`

```typescript
// 任务结束后，injector 直接调用浏览器 API
await browser.tabs.remove(createdTabId);           // 关闭标签页
await browser.windows.remove(createdWindowId);     // 关闭窗口（newWindow=true 时）
```

**优点：**  
- 直接调用浏览器 API，无需再走 WebSocket + CDP 绕一圈  
- 不依赖调用端能收到结果  
- 超时/断线/进程崩溃均能覆盖（只要 Background 还活着）  

**缺点：**  
- 需要在 `sendResult` 之后立即执行，顺序必须保证  
- 调试时窗口自动消失，需要 `autoClose: false` 开关  

#### 方案 D：injector 侧延迟关闭（setTimeout + browser.tabs.remove）

在 `sendResult` 后延迟 N 毫秒再关闭，给 WebSocket 帧发送留出时间：

```typescript
this.sendResult?.({ ... });
setTimeout(() => browser.tabs.remove(createdTabId).catch(() => {}), 500);
```

**优点：** 实现最简单  
**缺点：** 500ms 是经验值，WebSocket 在弱网下可能还没发出去就关闭了

### 2.2 方案对比总结

| 维度 | 方案 A（脚本内 tabClose） | 方案 B（Python finally） | 方案 C（injector 直接关） | 方案 D（injector 延迟关） |
|------|--------------------------|--------------------------|--------------------------|--------------------------|
| 超时时能关窗 | ❌ 自毁无结果 | ❌ None 无 tabId | ✅ | ✅ |
| 断线时能关窗 | ❌ | ❌ | ✅ | ✅ |
| 进程崩溃能关窗 | ❌ | ❌ | ✅ | ✅ |
| 结果能送达 | ❌ | ✅ | ✅（顺序正确时） | ✅（有概率） |
| 实现复杂度 | 低 | 低 | 中 | 低 |
| 需改 AutoJS2 | 否 | 否 | 是 | 是 |
| 调试友好性 | — | ✅ | ⚠️（需开关） | ⚠️（需开关） |

### 2.3 推荐方案

**采用方案 C**，关键是保证「先 sendResult，再 remove」的顺序。

Background 的 `WebSocketService` 使用 `ws.send()` 将结果写入发送缓冲区，调用是同步的（写入内核 TCP 缓冲区），之后立即调用 `browser.tabs.remove()` 是安全的——TCP 栈会负责把缓冲区中的数据实际发出去，与 tab 关闭无关。

唯一风险是 `ws.send()` 本身抛异常（连接已断），此时结果本就无法送达，关闭窗口是正确行为。

---

## 3. 设计方案总览

### 3.1 核心变更

```
TabCreateOptions 新增字段：autoClose?: boolean
                                 │
                    ┌────────────┘
                    ▼
TaskInjector.handleTask()
    ├── 创建 tab：createNewTab(tabOptions)
    ├── 注入并执行任务脚本
    ├── sendResult(...)              ← 先发结果
    └── if (tabOptions?.autoClose)
            browser.tabs.remove(createdTabId)    ← 再关 tab
         or browser.windows.remove(createdWindowId) ← 或关窗口
```

### 3.2 执行时序

```
TaskScript 执行完成
    │
    ▼
sendResult(taskId, success=true/false, result, tabId, windowId)
    │  ws.send() 写入 TCP 发送缓冲区（同步返回）
    ▼
if (tabOptions?.autoClose && createdTabId)
    browser.tabs.remove(createdTabId)      — 触发浏览器关闭该 tab
    [若 newWindow=true] browser.windows.remove(createdWindowId)
    │  浏览器异步执行关闭，与 TCP 发送互不干扰
    ▼
任务生命周期结束
```

### 3.3 与现有 Python finally 的关系

启用 `autoClose: true` 后，Python 的 `finally: _close_tab(...)` 会**尝试关闭一个已经不存在的 tab**，`browser.tabs.remove` 会返回 "Tab not found" 错误，被 `_close_tab` 的 `except: pass` 吞掉，**不影响正确性**。

因此可以分两阶段迁移：
1. **阶段一**：仅加 `autoClose: true`，Python 的 `_close_tab` 保留（双重保障）
2. **阶段二**：验证稳定后，移除 Python 的 `_close_tab` 调用

---

## 4. 详细设计

### 4.1 `TabCreateOptions` 变更（`src/types/task.ts`）

```typescript
/** tabId=0 时新建标签页/窗口的选项 */
export interface TabCreateOptions {
    url?: string;
    active?: boolean;
    newWindow?: boolean;
    windowId?: number;
    index?: number;
    pinned?: boolean;
    autoClose?: boolean;   // ← 新增：任务结束后是否由 injector 自动关闭，默认 false
}
```

### 4.2 `TaskInjector.handleTask` 变更（`src/entrypoints/background/task/injector.ts`）

在现有 `handleTask` 方法中，成功和失败两条路径末尾各加一次 `autoCloseTab` 调用。

提取私有方法：

```typescript
/** 若 tabOptions.autoClose=true，在结果上报后关闭临时 tab/window */
private async autoCloseTab(tabOptions?: TabCreateOptions, createdTabId?: number, createdWindowId?: number): Promise<void> {
    if (!tabOptions?.autoClose) return;
    try {
        if (createdWindowId !== undefined) {
            await browser.windows.remove(createdWindowId);
        } else if (createdTabId !== undefined) {
            await browser.tabs.remove(createdTabId);
        }
    } catch {
        // tab/window 可能已被用户手动关闭，忽略错误
    }
}
```

在 `handleTask` 中调用（**必须在 `sendResult` 之后**）：

```typescript
// 成功路径
this.sendResult?.({
    taskId, success: true, result: outcome.result, logs: outcome.logs,
    ...(createdTabId !== undefined ? { tabId: createdTabId } : {}),
    ...(createdWindowId !== undefined ? { windowId: createdWindowId } : {}),
});
await this.autoCloseTab(tabOptions, createdTabId, createdWindowId);   // ← 新增

// 失败/超时路径
this.sendResult?.({
    taskId, success: false, error: message, timedOut: isTimeout,
    ...(createdTabId !== undefined ? { tabId: createdTabId } : {}),
    ...(createdWindowId !== undefined ? { windowId: createdWindowId } : {}),
});
await this.autoCloseTab(tabOptions, createdTabId, createdWindowId);   // ← 新增
```

### 4.3 `autoCloseTab` 不处理的场景

| 场景 | 处理方式 | 说明 |
|------|----------|------|
| Background Service Worker 被浏览器挂起/终止 | ❌ 无法处理 | MV3 的固有限制，与 autoClose 无关 |
| `createNewTab` 本身失败 | 不需要（tabId 为 undefined） | `autoCloseTab` 检查 `createdTabId !== undefined` |
| 持久化任务（`persistent: true`） | 不关闭 | 持久化任务生命周期由 Registry 管理，不应 autoClose |

对于持久化任务，`autoClose` 应被忽略（或在文档中声明两者互斥）。在 `handleTask` 中，应在进入持久化分支前检查：

```typescript
// 持久化任务不支持 autoClose（语义冲突）
if (persistent && tabOptions?.autoClose) {
    log('warn', `[TaskInjector] autoClose=true is ignored for persistent tasks (taskId=${taskId})`);
}
```

---

## 5. 协议变更

### 5.1 `TaskPayload` 接口（已含 `TabCreateOptions`）

`autoClose` 通过 `tabOptions` 传递，不需要新增顶层字段，协议变更最小。

```typescript
// 服务器下发任务（已有字段，仅补充 autoClose 说明）
{
  type: 'task',
  data: {
    taskId: string,
    tabId: 0,                      // 新建标签页模式
    tabOptions: {
      url: string,
      active: boolean,
      newWindow: boolean,
      autoClose: boolean,          // ← 新增：true = 任务结束后 injector 自动关闭
    },
    taskScript: string,
    params: Record<string, any>,
    timeout?: number,
  }
}
```

### 5.2 `TaskResultPayload` 无变更

结果中仍携带 `tabId` 和 `windowId`，调用端可按需记录，`autoClose` 不改变结果结构。

### 5.3 文档更新

需同步更新以下文档：
- `WIKI.md` §9.2 Task 消息格式（`tabOptions.autoClose` 字段说明）
- `TASK_SCRIPT_README.md`（任务脚本无感知，无需更新）

---

## 6. 调用端适配（Control2）

### 6.1 `steps.py` 变更

**阶段一（保守）**：仅加 `autoClose`，保留 Python 端 `_close_tab` 作为双重保障：

```python
_ONESTREAM_TAB_OPTIONS = {
    "url": ONESTREAM_URL,
    "newWindow": True,
    "active": True,
    "autoClose": True,   # injector 负责关闭（双重保障：Python 端 finally 也保留）
}
```

**阶段二（精简）**：确认 `autoClose` 稳定后，移除 Python 端 `_close_tab`：

```python
def onestream_add_social_account(...) -> None:
    result = os_client.send_task(
        task_script=ONESTREAM_SCRIPT,
        params={...},
        tab_id=0,
        tab_options=_ONESTREAM_TAB_OPTIONS,   # autoClose=True
        timeout=timeout,
    )
    # ← 无需 created_tab_id / _close_tab，AutoJS2 自动关闭
    _assert_success(result, step="add_social_account")
```

### 6.2 `_close_tab` 函数的去留

阶段二移除各步骤中的 `_close_tab` 调用后，`_close_tab` 函数本身可保留供其他需要手动关闭标签页的场景使用（如关闭非 autoClose 的 tab），不必删除。

---

## 7. 实施计划

### 阶段一：AutoJS2 侧实现（1 小时）

| 步骤 | 文件 | 改动 |
|------|------|------|
| 1 | `src/types/task.ts` | `TabCreateOptions` 新增 `autoClose?: boolean` |
| 2 | `src/entrypoints/background/task/injector.ts` | 新增 `autoCloseTab()` 私有方法；在成功/失败两条路径的 `sendResult` 之后各加调用 |
| 3 | `autojs2/WIKI.md` | §9.2 补充 `tabOptions.autoClose` 字段说明 |

### 阶段二：Control2 侧保守接入（30 分钟）

| 步骤 | 文件 | 改动 |
|------|------|------|
| 4 | `control2/flow/steps.py` | `_ONESTREAM_TAB_OPTIONS` 加 `"autoClose": True` |
| 5 | `.cursor/skills/business-onestream-task-script/SKILL.md` | 更新标签页管理章节 |
| 6 | `control2/WIKI.md` | 更新 tabOptions 协议说明 |

### 阶段三：验证与精简（按需）

在阶段二运行稳定（观察若干轮任务无窗口泄漏）后：

| 步骤 | 文件 | 改动 |
|------|------|------|
| 7 | `control2/flow/steps.py` | 移除各 Onestream 步骤函数中的 `_close_tab` 调用，简化函数体 |

---

## 8. 风险与缓解措施

### 8.1 结果丢失风险

**风险**：`sendResult` 写入 `ws.send()` 后，TCP 缓冲区中的数据尚未发出，立即 `browser.tabs.remove` 会不会导致结果丢失？

**分析**：`browser.tabs.remove` 关闭的是标签页（用户界面层），与底层 TCP 连接无关。WebSocket 连接由 Background Service Worker 持有，Service Worker 的生命周期独立于任何标签页，`tabs.remove` 不会中断 WebSocket 连接或清空发送缓冲区。

**缓解**：在 MV3 环境下，Service Worker 生命周期由浏览器管理，极端情况下可能在 `tabs.remove` 后 Service Worker 被挂起。可加保险：对 `sendResult` 的底层 `ws.send()` 加 `flush` 确认（若底层支持），或延迟 100ms 再 `remove`：

```typescript
// 保守实现（可选）
this.sendResult?.({ ... });
await new Promise(r => setTimeout(r, 100));   // 给 TCP 栈 100ms 发出数据
await this.autoCloseTab(tabOptions, createdTabId, createdWindowId);
```

### 8.2 持久化任务误关闭

**风险**：`persistent: true` 的任务若也设置 `autoClose: true`，每次重注入完成后都会关闭标签页。

**缓解**：在 `autoCloseTab` 中加守卫：

```typescript
private async autoCloseTab(
    tabOptions?: TabCreateOptions,
    createdTabId?: number,
    createdWindowId?: number,
    isPersistent?: boolean
): Promise<void> {
    if (!tabOptions?.autoClose || isPersistent) return;
    // ...
}
```

文档层面声明 `autoClose` 与 `persistent: true` 互斥。

### 8.3 用户手动关闭窗口后 remove 报错

**风险**：用户在任务执行期间手动关闭了浏览器窗口，任务脚本抛异常，`autoCloseTab` 尝试 `remove` 一个已不存在的 tab，报错。

**缓解**：`autoCloseTab` 已有 `try/catch`，错误静默忽略，不影响流程。

---

## 9. 开放议题

### 9.1 `autoClose` 与 `newWindow` 的关系

当 `newWindow: true` 时，`browser.windows.remove` 会关闭整个窗口（含所有 tab）；当 `newWindow: false` 时，`browser.tabs.remove` 只关闭单个 tab。  

当前设计按 `createdWindowId` 是否存在来区分：有 `windowId` 则关窗口，否则关 tab。这是正确行为：Onestream 场景下 `newWindow: true`，应关闭整个窗口而非仅 tab。

### 9.2 `autoClose` 默认值

当前设计 `autoClose` 默认 `false`（向后兼容）。是否应改为 `true`（对所有 `tabId=0` 的任务默认自动关闭）？

**建议**：保持 `false`，由调用端显式选择，避免对现有不需要自动关闭的场景产生副作用。

### 9.3 关闭时机的精确性

`sendResult` 内部调用 `ws.send()` 将数据写入发送缓冲区，是否需要等待 `drain` 事件（缓冲区排空）再关闭？

Node.js 的 `ws` 库（Background 使用的是 Chrome Extension 的 `WebSocket` API，非 Node.js）在 `send` 返回后数据已进入操作系统 TCP 缓冲区，理论上安全。若仍有顾虑，加 100ms 延迟（见 §8.1）即可。

---

## 附录

### A. 受影响文件清单

| 文件 | 改动类型 | 说明 |
|------|----------|------|
| `autojs2/src/types/task.ts` | 修改 | `TabCreateOptions` 新增 `autoClose` 字段 |
| `autojs2/src/entrypoints/background/task/injector.ts` | 修改 | 新增 `autoCloseTab()` 方法及调用点 |
| `autojs2/WIKI.md` | 修改 | §9.2 协议字段说明 |
| `control2/flow/steps.py` | 修改 | `_ONESTREAM_TAB_OPTIONS` 加 `autoClose: True` |
| `control2/WIKI.md` | 修改 | 协议说明 |
| `.cursor/skills/business-onestream-task-script/SKILL.md` | 修改 | 标签页管理章节 |

### B. 核心代码改动量估算

- `task.ts`：+1 行（新增字段声明）
- `injector.ts`：+18 行（`autoCloseTab` 方法 12 行 + 两处调用各 1 行 + 持久化警告 2 行）
- 合计 TypeScript 改动：**约 20 行**

### C. 关键不变量

1. **`sendResult` 必须在 `autoCloseTab` 之前调用**（不可颠倒）
2. **`autoCloseTab` 的错误必须静默捕获**（不可上抛影响主流程）
3. **持久化任务（`persistent: true`）不触发 `autoCloseTab`**
