# 任务脚本注册与按类型复用（TaskType / Registry）— 架构设计规范

**文档类型：** 设计规范（已定稿）  
**状态：** ✅ 已定稿 — 已实现（AutoJS2 扩展）  
**创建日期：** 2026-04-03  
**定稿日期：** 2026-04-03  
**关联主文档：** [WIKI.md](./WIKI.md)  
**关键词：** AutoJS2；任务脚本；命名注册；WebSocket 协议；Chrome 扩展 Manifest V3；带宽优化；生命周期管理

---

## 摘要

当前 AutoJS2 每次执行任务均可通过 WebSocket 下发完整 `taskScript` 字符串，在 Background 侧经 `wrapTaskScript` 包装后，由 CDP `Runtime.evaluate` 注入页面主世界执行。该模式简单可靠，但在高频调度、大脚本、多节点同质任务场景下存在**重复传输**与**运维侧希望统一脚本来源**的需求。

本规范定义在**浏览器扩展内**维护**命名任务脚本注册表（Task Script Registry）**：脚本以 `taskType` 为键驻留；调度侧可在**预注册**后仅下发 `taskType` 与 `params`，由扩展解析为实际源码再注入。方案与现有 `persistent` 任务、`TaskRegistry` 重注入、Center WebSocket RoundTrip（`id` 回传）兼容；注册与淘汰策略、持久化方式及安全约束见正文。

---

## 1. 引言

### 1.1 背景

AutoJS2 将自动化逻辑下沉为「任务脚本」——在网页上下文中执行的 JavaScript 字符串，通过中继调用 Background 暴露的 CDP 能力（见主文档 §4、§6）。实现上，`TaskInjector.executeInTab` 使用 CDP `Runtime.evaluate`（`awaitPromise: true`），而非 `chrome.scripting.executeScript`（与主文档部分历史图示不一致，以代码为准）。

### 1.2 动机

| 痛点           | 说明                                                                                                                       |
| -------------- | -------------------------------------------------------------------------------------------------------------------------- |
| 带宽与消息体积 | 大型脚本在每条 `task` 消息中重复传输，增加 WS 压力与序列化开销。                                                           |
| 版本一致性     | 多节点并行时，「每次全量下发」可保证一致；注册表可把「脚本实体」收敛为扩展内登记版本，配合 `task_script_put` 统一更新。   |
| 可运维性       | 对已登记脚本做列出、覆盖、删除，而非仅依赖匿名字符串。                                                                     |

### 1.3 目标与非目标

**目标：**

- 支持用 **`taskType`** 引用扩展内已登记脚本，**在已注册的前提下**替代当次消息中的 `taskScript` 传输。
- 提供扩展侧的**生命周期管理**（`task_script_put` / `task_script_delete` / `task_script_list`）。
- 与 **`persistent` / `TaskRegistry` / `reinjectTask`** 兼容（见 §7）。

**非目标：**

- 不改变任务脚本语义与 Runtime API。
- 本文不覆盖法律合规与代码签名的完整体系；安全基线见 §6。

---

## 2. 相关工作与业界参考（资料性）

下列模式与本文问题域**相似**（非一一对应实现）。

- **命名指针与不可变版本（FaaS）**：别名指向某版本制品；本文 `taskType` 为**可覆盖**的逻辑名，以 `updatedAt` / 存储内容为准。
- **内容寻址**：注册时计算 `contentHash`（如 SHA-256 十六进制），用于审计与可选校验（见 §5.2）。
- **预缓存**：注册表即「命名缓存」，命中则省略 WS 中的大段 `taskScript`。
- **Manifest V3**：Service Worker 会休眠，故采用 **内存 + `chrome.storage.local` 异步落盘**（见 §4.3），冷启动后从存储恢复。

---

## 3. 协议与行为

### 3.1 `task` 消息：`taskScript` 与 `taskType`

**决议：二者可同时出现；若同时出现，以 `taskScript` 为准（`taskType` 被忽略），与仅下发 `taskScript` 的历史行为一致。**

- **模式 A**：仅 `taskScript`（非空）→ 与当前实现一致，**不经注册表**。
- **模式 B**：`taskScript` 缺省或空字符串，且提供 **`taskType`** → 从注册表解析源码 `S`，再进入 `wrapTaskScript(S, ...)`。
- **解析失败**（未知 `taskType`、条目已删、可选哈希校验失败）→ `success: false` 与明确 `error`，经既有 `task` 回传路径上报，**保留 `taskId` 与 RoundTrip 顶层 `id` 约定**。

### 3.2 注册表条目语义

```text
TaskScriptEntry {
  taskType: string;              // 主键，全局平面命名，见 §4.4
  source: string;                // 完整任务脚本源码（与今日 taskScript 同语义）
  contentHash: string;           // 注册时计算的 SHA-256（hex），用于审计与可选校验
  registeredAt: number;          // Unix 时间戳（ms）
  updatedAt: number;
  metadata?: Record<string, unknown>;  // 可选，预留
}
```

**生命周期**：`task_script_put`（幂等覆盖同 `taskType`）、`task_script_delete`、`task_script_list`；不设 TTL v1；淘汰见 §5.3。

### 3.3 注入链（不变更）

**不改变** `wrapTaskScript` → `executeInTab` → `Runtime.evaluate` 链。仅在 `wrapTaskScript` 之前增加解析：

`resolvedScript = (payload.taskScript && String(payload.taskScript).length > 0) ? payload.taskScript : registry.resolve(payload.taskType, payload.expectedContentHash)`。

（若采用「空字符串视为未提供」，与「缺省」一致。）

### 3.4 WebSocket 消息类型（新增）

在既有消息类型基础上增加（命名与主文档 §9 风格一致）：

| 类型                 | 方向          | 说明 |
| -------------------- | ------------- | ---- |
| `task_script_put`    | 服务器→客户端 | 登记或覆盖一条脚本，body 含 `taskType`、`taskScript`、可选 `metadata` |
| `task_script_delete` | 服务器→客户端 | 按 `taskType` 删除 |
| `task_script_list`   | 服务器→客户端 | 请求列表；客户端→服务器 回传条目摘要（**不含**完整 `source`，或仅含 `taskType` + `contentHash` + 时间戳，避免巨包） |

客户端→服务器 的 `task_script_put` / `task_script_delete` **确认回包** 沿用各消息顶层 `id`（与 Center RoundTrip 一致），`data` 内含 `success`、`error?`。

**决议：不采用**「`task` 内 `registerAs`」合并注册（R2），仅采用独立消息 **R1**。

---

## 4. 实现组件与持久化

### 4.1 组件划分

| 组件                   | 职责 |
| ---------------------- | ---- |
| `TaskScriptRegistry`   | 内存索引 + `chrome.storage.local` 异步持久化；CRUD；配额执行（§5.3） |
| `TaskScriptResolver`   | 实现 §3.1 / §3.3 解析与可选哈希校验 |
| `WebSocketService`     | 注册 `task_script_*` 处理器；`task` 处理中调用 Resolver |
| `TaskInjector`         | `handleTask` / `reinjectTask` 在 `wrapTaskScript` 前解析；`RegisteredTask` 见 §7 |

### 4.2 持久化策略

**决议：3-D（混合）** —— 热路径以**内存**为准；写入 / 更新 / 删除时 **异步** 同步到 `chrome.storage.local`；启动（及 SW 唤醒）时从存储 **加载进内存**。不采用 IndexedDB v1（若未来单脚本体积或条数超出 `storage.local` 舒适区，可另立修订）。

存储 key 建议：`taskScriptRegistry` → 序列化 `Record<taskType, TaskScriptEntry>` 或分 key 存储（实现阶段择优）。

### 4.3 `taskType` 命名空间

**决议：4-A** —— **全局平面字符串**（如 `onestream.login`、`facebook.batch`）。多租户区分由命名约定在字符串内体现（如 `tenantA.onestream.login`），不由协议自动加前缀。

---

## 5. 版本、哈希与配额

### 5.1 版本字段

**决议：不以独立 `version` 字段做多版本并存 v1。** 条目仅保留**一份**当前 `source`；更新即覆盖，`updatedAt` 刷新。若将来需要 5-C 类多版本，另发修订文档。

### 5.2 完整性校验

**决议：基线为 5-A（执行仅需 `taskType`）**；注册时**必须**计算并持久化 `contentHash`。

**可选增强**：`TaskPayload` 可增加 **`expectedContentHash`**（与注册表 `contentHash` 同为 SHA-256 hex）。若下发时携带，则执行前**必须**与注册表一致，否则报错（防覆盖竞态下的误执行）。未携带则不校验。

### 5.3 配额与淘汰

**决议（v1 默认，实现可配置常量）：**

- 单条 `source` 最大长度：**2 MiB**（字符或 UTF-8 字节数以实现为准，须文档化）。
- 最大条目数：**200**（LRU 可选；v1 可用「达到上限则拒绝新 `put`」简化策略，并 `task_script_list` 可见）。
- **不设 TTL** v1。

---

## 6. 安全

- **鉴权决议：与现有 WebSocket `login` / `node_token` 会话绑定** —— 仅已认证连接允许 `task_script_put` / `task_script_delete` / `task_script_list`；未认证应拒绝并记录日志（与现有 connector 行为对齐）。
- **覆盖与并发**：配合 §5.2 可选 `expectedContentHash`；持久化任务见 §7（快照避免重注入时静默换脚本）。
- **存储**：`chrome.storage.local` 内脚本视为敏感；列表接口默认不返回完整 `source`。
- **DoS**：§5.3 配额；拒绝异常膨胀字符串。

---

## 7. 与 `persistent` 任务的交互

**决议：P-A** —— `RegisteredTask` **始终保存完整 `taskScript` 字符串快照**（在首次 `handleTask` 解析完成后写入，即**展开后的源码**，与是否由 `taskType` 解析无关）。

效果：重注入 `reinjectTask` **不依赖**注册表仍存在该 `taskType`，行为与全量下发时代一致；内存占用较高但语义最清晰。

---

## 8. 对现有代码的影响面（实现清单）

| 区域            | 文件（示例）                                        | 说明 |
| --------------- | --------------------------------------------------- | ---- |
| 类型定义        | `src/types/task.ts`                                 | `TaskPayload`：`taskScript` 可选；新增 `taskType?`、`expectedContentHash?`；新增 `task_script_*` 载荷类型 |
| 注入器          | `src/entrypoints/background/task/injector.ts`       | 解析 → `wrapTaskScript`；首次执行后快照写入 `RegisteredTask` |
| 注册表          | `src/entrypoints/background/task/registry.ts`       | `registerFromPayload` 存展开脚本 |
| WebSocket       | `src/entrypoints/background/websocket/service.ts`   | 新处理器 + `task` 中 Resolver |
| 存储            | 新建 `task/script-registry.ts`（或同级目录）      | Registry + 持久化 |
| 主文档与 README | `WIKI.md`、`TASK_SCRIPT_README.md`                  | 协议与示例同步 |
| 服务端          | `control2`、Hub                                    | 先发 `task_script_put` 再发 `task`（仅 `taskType`） |

**兼容性：** 仅发 `taskScript` 的客户端行为不变。

---

## 9. 已定稿决策汇总

| 编号 | 议题 | 决议 |
| ---- | ---- | ---- |
| 1 | `taskScript` 与 `taskType` | **1-B**：可同时存在；**`taskScript` 优先** |
| 2 | 注册通道 | **2-A**：`task_script_put` / `task_script_delete` / `task_script_list` |
| 3 | 持久化 | **3-D**：内存 + `chrome.storage.local` 异步落盘与启动加载 |
| 4 | 命名空间 | **4-A**：全局平面字符串 |
| 5 | 版本与哈希 | **5-A** 基线；注册存 `contentHash`；可选 `expectedContentHash` 校验 |
| 6 | `RegisteredTask` | **P-A**：存完整脚本快照 |
| 7 | 配额 | 单条 ≤2 MiB，最多 200 条，无 TTL v1 |
| 8 | 鉴权 | 与 **login / node_token** 绑定 |

---

## 10. 修订历史

| 版本 | 日期       | 说明 |
| ---- | ---------- | ---- |
| v0.1 | 2026-04-03 | 初稿 |
| v1.0 | 2026-04-03 | 定稿：合并用户决策，关闭开放议题，补充协议细节与实现清单 |
| v1.1 | 2026-04-03 | 代码落地：`TaskScriptRegistry`、`task-script-resolver`、`WebSocketService` 新增 `task_script_*`；`TaskInjector` 解析；`registerFromPayload` 存快照 |

---

## 参考文献（非正式）

1. Chrome Extensions — Manifest V3；Service Worker 生命周期。  
2. AutoJS2 源码：`src/entrypoints/background/task/injector.ts`。  

---

**文档结束**
