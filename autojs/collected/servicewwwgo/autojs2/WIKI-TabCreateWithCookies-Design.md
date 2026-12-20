# AutoJS2 — Tab 创建前预注入 Cookie 特性设计方案

**文档版本：** v1.0  
**状态：** ✅ 已定稿  
**创建日期：** 2026-04-02  
**关联主文档：** [WIKI.md](./WIKI.md)（§6.6 标签页管理 API、§8.2 消息路由表、§9.2 Task 消息格式）  
**待决议题：** 4 项（见第 5 节）

---

## 摘要

本文档设计"Tab 创建前预注入 Cookie"特性，允许在 `tabId=0` 新建标签页或任务脚本调用 `tabCreate()` 时，**先将一组 Cookie 写入目标域，再执行导航**，使页面首次 HTTP 请求即携带有效会话凭证，从而绕过登录跳转，直接加载目标页面。

---

## 目录

1. [背景与动机](#1-背景与动机)
2. [传输格式与解析链路](#2-传输格式与解析链路)
3. [核心流程设计](#3-核心流程设计)
4. [影响范围分析](#4-影响范围分析)
5. [Cookie 数据结构规范](#5-cookie-数据结构规范)
6. [待决议题（需您决策）](#6-待决议题需您决策)
7. [各议题决策后的实现概要](#7-各议题决策后的实现概要)
8. [修订历史](#8-修订历史)

---

## 1. 背景与动机

### 1.1 问题场景

许多 Web 系统（如 Onestream、各类 SaaS 后台）通过会话 Cookie（`session_id`、`auth_token` 等）维持登录状态。现有的自动化流程必须先完整走一遍登录流程（填写账密、点击提交、等待跳转），才能开始正式业务操作。

当 Cookie 已由外部途径获取（如先登录再存储、通过其他接口刷新 token）时，每次都重走登录流程既耗时又不稳定，容易被反机器人系统标记。

### 1.2 目标

在 `tabId=0` 新建标签页（含 `TabCreateOptions` 路径）和任务脚本 `tabCreate()` API 两个入口，支持传入 `cookies` 字段，**在导航发生之前**将指定 Cookie 写入浏览器 Cookie Store，使首次请求即命中有效会话。

### 1.3 用例示例

```python
# Python 侧（onestream_client.py 风格）
_ONESTREAM_TAB_OPTIONS = {
    "url": "https://app.onestream.live/dashboard",
    "newWindow": True,
    "active": True,
    "autoClose": True,
    "cookies": [
        {"name": "session", "value": "abc123xyz", "domain": ".onestream.live"},
        {"name": "cf_clearance", "value": "clearance-token", "domain": ".onestream.live"},
    ],
}
```

```javascript
// 任务脚本侧（Runtime API）
const { tabId } = await tabCreate("https://app.example.com/home", {
  active: true,
  cookies: [{ name: "authToken", value: params.token }],
});
```

---

## 2. 传输格式与解析链路

### 2.1 完整数据流

```
Python (control2)
  │  dict，camelCase 键名
  │  json.dumps()
  ▼
WebSocket JSON 字符串（UTF-8）
  │
  │  connector.ts: JSON.parse(event.data)  ← 唯一解析点
  ▼
WSMessage JS 对象
  │
  │  service.ts: msg.data as TaskPayload   ← 仅类型断言，零转换
  ▼
TaskPayload.tabOptions.cookies: CookieToSet[]
  │
  │  injector.ts: createNewTab(tabOptions)
  │  injectCookies(url, cookies)           ← [待实现] 唯一变换点
  ▼
chrome.cookies.set({ url, ...cookie })
```

**结论：整个链路只有两个关键点：**

| 位置 | 操作 | 说明 |
|------|------|------|
| `connector.ts` L154 | `JSON.parse(event.data)` | 将 WS 文本帧反序列化为 JS 对象，`cookies` 数组自然还原为对象数组 |
| `injector.ts` `injectCookies()` | `CookieToSet → chrome.cookies.set()` 参数 | 补充 `url` 字段（从 `tabOptions.url` 取），其余字段透传 |

中间的 `service.ts` `msg.data as TaskPayload` 只是 TypeScript 类型断言，**运行时零开销，不做任何转换**。

---

### 2.2 Wire 格式（JSON over WebSocket）

Cookie 数组以 **JSON Array of Objects** 形式传输，无需任何额外编码。

```json
{
  "type": "task",
  "data": {
    "taskId": "task_001",
    "tabId": 0,
    "tabOptions": {
      "url": "https://app.onestream.live/dashboard",
      "newWindow": true,
      "active": true,
      "autoClose": true,
      "cookies": [
        {
          "name": "session",
          "value": "abc123xyz",
          "domain": ".onestream.live",
          "path": "/",
          "secure": true,
          "httpOnly": true,
          "sameSite": "lax"
        },
        {
          "name": "cf_clearance",
          "value": "clearance-token-value"
        }
      ]
    },
    "taskScript": "...",
    "params": {}
  }
}
```

**命名约定：全部使用 camelCase**（与现有 `tabOptions` 字段 `newWindow`、`autoClose`、`loadTimeout` 保持一致）。

| Cookie 字段 | 传输键名 | 对应 `chrome.cookies.set()` 参数 | 类型 |
|------------|---------|--------------------------------|------|
| Cookie 名 | `name` | `name` | `string` |
| Cookie 值 | `value` | `value` | `string` |
| 作用域 | `domain` | `domain` | `string?` |
| 路径 | `path` | `path` | `string?` |
| 仅 HTTPS | `secure` | `secure` | `boolean?` |
| JS 不可读 | `httpOnly` | `httpOnly` | `boolean?` |
| SameSite | `sameSite` | `sameSite` | `'no_restriction'｜'lax'｜'strict'｜'unspecified'?` |
| 过期时间 | `expirationDate` | `expirationDate` | `number?`（Unix 秒） |

> **Cookie 值的特殊字符**：JSON 字符串原生支持任意 Unicode，无需 Base64 或 URL 编码。即使 Cookie 值包含 `=`、`;`、`%xx` 等字符，JSON 序列化/反序列化会完整保留。

---

### 2.3 `injectCookies()` 的变换逻辑（唯一非透传点）

`chrome.cookies.set()` 与 `CookieToSet` 的差异只有一处：**必须提供 `url` 参数**（Chrome 用它确定 Cookie 归属的 Origin 及默认的 `domain`/`secure` 推断）。实现时从 `tabOptions.url` 注入即可：

```typescript
// 伪代码，待议题一、二决策后实现
async function injectCookies(targetUrl: string, cookies: CookieToSet[]): Promise<void> {
    for (const cookie of cookies) {
        // 唯一变换：补充 url，其余字段与 CookieToSet 完全对应
        await chrome.cookies.set({
            url: targetUrl,   // ← 从外部注入，不在 CookieToSet 中
            name: cookie.name,
            value: cookie.value,
            domain: cookie.domain,          // 缺省时 Chrome 从 url 推断
            path: cookie.path ?? '/',
            secure: cookie.secure,          // 缺省时 Chrome 从 url 协议推断
            httpOnly: cookie.httpOnly,
            sameSite: cookie.sameSite,
            expirationDate: cookie.expirationDate,
        });
    }
}
```

`CookieToSet` 中**刻意不包含 `url`**，原因：
1. `url` 已经在 `tabOptions.url` 中，重复存储冗余
2. Cookie 归属域应与标签页目标 URL 一致，由代码强制保证，不应由调用方自由指定（防止误设跨域 Cookie）

---

### 2.4 Python 侧写法

```python
# control2/task/onestream/onestream_client.py 风格
_ONESTREAM_TAB_OPTIONS = {
    "url": "https://app.onestream.live/dashboard",
    "newWindow": True,
    "active": True,
    "autoClose": True,
    "cookies": [
        # 最简写法（仅必填字段）
        {"name": "session", "value": "abc123xyz"},
        # 完整写法
        {
            "name": "cf_clearance",
            "value": "clearance-token",
            "domain": ".onestream.live",
            "path": "/",
            "secure": True,
            "httpOnly": False,
            "sameSite": "lax",
            # "expirationDate": 1800000000  # 可选，不填则为 Session Cookie
        },
    ],
}
```

Python dict 经 `json.dumps()` 序列化后，`True`/`False` 自动转为 `true`/`false`，键名保持不变（Python 本身用 camelCase 字符串键），与 TypeScript 接口完全对齐。

---

## 3. 核心流程设计

### 3.1 整体流程（以 tabId=0 路径为例）

```
服务器下发 TaskPayload { tabId: 0, tabOptions: { url, cookies: [...], ... } }
  ↓
TaskInjector.handleTask()
  ↓
TaskInjector.createNewTab(tabOptions)
  │
  ├─ [新] Step 1: 预注入 Cookie（如 tabOptions.cookies 非空）
  │     └─ 对每条 Cookie 调用 chrome.cookies.set({ url, ...cookie })
  │
  ├─ Step 2: browser.windows.create({ url }) 或 browser.tabs.create({ url })
  │
  └─ Step 3: waitForTabComplete() 等待页面 complete
               └─ 页面首次 GET 请求携带刚注入的 Cookie → 服务器认证通过 → 直接渲染目标页
  ↓
TaskInjector.executeInTab()  ← 任务脚本执行，页面已是登录后的目标页
```

### 3.2 任务脚本侧 `tabCreate()` 流程

```
任务脚本调用 tabCreate(url, { cookies: [...] })
  ↓
window.postMessage → Content Script → chrome.runtime.sendMessage
  ↓
CdpInterface.handle({ type: 'tab_create', url, cookies: [...] })
  ↓
CdpInterface.tabCreate()
  ├─ [新] 预注入 Cookie：chrome.cookies.set(...)
  └─ browser.tabs.create({ url }) / browser.windows.create({ url })
```

---

## 4. 影响范围分析

### 4.1 需要修改的文件

| 文件                                          | 修改内容                                                | 影响等级                            |
| --------------------------------------------- | ------------------------------------------------------- | ----------------------------------- |
| `src/types/task.ts`                           | `TabCreateOptions` 增加 `cookies?: CookieToSet[]` 字段  | 🟢 低（仅加字段，完全向后兼容）     |
| `src/types/cdp_interface.ts`                  | （如有 `TabCreateRequest` 类型）同步增加 `cookies?`     | 🟢 低                               |
| `src/entrypoints/background/task/injector.ts` | `createNewTab()` 在创建标签页前调用 Cookie 注入辅助函数 | 🟡 中（核心路径改动，逻辑相对独立） |
| `src/entrypoints/background/cdp/interface.ts` | `tabCreate()` 方法同步支持 `cookies` 参数               | 🟡 中（已有方法追加逻辑）           |
| `manifest.json` / `wxt.config.ts`             | 可能需要增加 `cookies` 权限声明                         | 🟡 中（取决于议题二方案选择）       |
| `WIKI.md`                                     | §6.6、§8.2、§9.2 同步更新文档                           | 🟢 低                               |

### 4.2 不受影响的文件

- `content.ts`（中继层无感知）
- `task/runtime.ts`（Runtime API 代码生成，`tabCreate` 已有透传，无需修改）
- `task/registry.ts`（持久化任务与本特性无交叉）
- 所有现有任务脚本（`onestream.js`、`bm3.js` 等）——现有调用方不传 `cookies` 字段时行为完全不变

### 4.3 权限变更风险

Chrome MV3 扩展访问 `chrome.cookies.set()` 需要在 `manifest.json` 的 `permissions` 中声明 `"cookies"`，并在 `host_permissions` 中包含目标 URL 的模式。若已有宽泛的 `host_permissions`（如 `<all_urls>`），则只需补充 `"cookies"` 权限声明。

---

## 5. Cookie 数据结构规范

无论最终选择哪种注入 API（见议题二），对外统一使用以下结构：

```typescript
/** 单条待注入 Cookie 描述 */
export interface CookieToSet {
  /** Cookie 名称（必填） */
  name: string;
  /** Cookie 值（必填） */
  value: string;
  /**
   * 作用域（可选，缺省从 tabOptions.url 自动推断顶级域）
   * 示例：".example.com"（前导点表示含子域）
   */
  domain?: string;
  /** 路径，缺省 "/" */
  path?: string;
  /**
   * 是否仅 HTTPS 传输，缺省根据 url 协议自动推断：
   *   https: → true，http: → false
   */
  secure?: boolean;
  /** 是否禁止 JS 读取（HttpOnly），缺省 false */
  httpOnly?: boolean;
  /**
   * SameSite 属性，缺省 "lax"
   * chrome.cookies.set 对应值：'no_restriction' | 'lax' | 'strict' | 'unspecified'
   */
  sameSite?: "no_restriction" | "lax" | "strict" | "unspecified";
  /**
   * Cookie 过期时间（Unix 秒级时间戳），缺省不设（Session Cookie，关闭浏览器即失效）
   * 示例：Date.now() / 1000 + 86400（明天过期）
   */
  expirationDate?: number;
}
```

`TabCreateOptions` 扩展后的完整类型：

```typescript
export interface TabCreateOptions {
  url?: string;
  active?: boolean;
  newWindow?: boolean;
  windowId?: number;
  index?: number;
  pinned?: boolean;
  autoClose?: boolean;
  loadTimeout?: number;
  /** [新增] 在导航前预注入的 Cookie 列表 */
  cookies?: CookieToSet[];
}
```

---

## 6. 待决议题（需您决策）

---

### 议题一：Cookie 注入时序方案（见 §3.1）

**问题：** Cookie 应在何时、以何种方式注入，才能保证"首次 HTTP 请求即携带"？

---

#### 方案 A：创建标签页前，通过 `chrome.cookies.set()` 预写全局 Cookie Store（推荐）

**流程：**

```
① chrome.cookies.set({ url, name, value, ... })  ← 写入全局 Cookie Store
② browser.tabs.create({ url })                   ← 首次导航请求自动带上 Cookie
③ waitForTabComplete()
```

**优点：**

- 实现最简单，无额外导航步骤
- Cookie 在第一次 HTTP 请求中就被携带，页面永远不会看到"未登录"状态
- 不需要 CDP 调试器附加（`chrome.cookies.set` 是浏览器 API，无需调试器）

**缺点：**

- 修改了浏览器全局 Cookie Store；若同一时刻另一个同域标签页发起请求，也会携带这些 Cookie（实际影响很小，因为已有 `newWindow + autoClose` 隔离机制）
- 注入 `httpOnly` Cookie 时，`chrome.cookies.set` 要求扩展持有 `cookies` + `host_permissions` 权限

---

#### 方案 B：先创建 `about:blank` 标签页 → 注入 Cookie → 再 `tabs.update` 导航

**流程：**

```
① browser.tabs.create({ url: 'about:blank' })    ← 空页面，无 HTTP 请求
② chrome.cookies.set({ url, name, value, ... })   ← 写入 Cookie Store
③ browser.tabs.update(tabId, { url })             ← 再发起真正的导航
④ waitForTabComplete()
```

**优点：**

- Cookie 注入与标签页创建在同一生命周期内，代码语义更清晰
- 可在注入前做额外验证（如 Cookie 格式校验、去重）

**缺点：**

- 多一次导航（`about:blank` → 目标 URL），耗时多约 100-300ms
- 实现稍复杂，`waitForTabComplete` 需要监听第二次导航完成

---

#### 方案 C：CDP `Network.setCookies` + 导航前注入（高级方案）

**流程：**

```
① browser.tabs.create({ url: 'about:blank' })
② CdpExecutor.ensureAttached(tabId)              ← 先附加调试器
③ cdp.sendCommand('Network.enable')
④ cdp.sendCommand('Network.setCookies', { cookies: [...] })
⑤ browser.tabs.update(tabId, { url })             ← 再导航
⑥ waitForTabComplete()
```

**优点：**

- 不修改全局 Cookie Store，Cookie 作用域严格限定在调试会话
- 支持 Chrome 115+ 的 Cookie Partitioning（`partitionKey`）

**缺点：**

- 需要 CDP 调试器在导航前就附加，增加了流程复杂度
- `Network.setCookies` 设置的 Cookie 在调试器 detach 后行为取决于 Chrome 版本，可能不持久
- 实现最复杂，调试器生命周期与 Cookie 生命周期需额外协调

---

> **⚠️ 请决策：选择方案 A、B 或 C？**
>
> 建议选择 **方案 A** 或 **方案 B**（均使用 `chrome.cookies.set`）。方案 C 实现复杂且有 CDP detach 风险，不推荐。
>
> **您的决策：** 方案 A

---

### 议题二：`cookies` 功能入口范围

**问题：** `cookies` 字段仅在 `tabOptions`（injector 侧、`tabId=0` 新建）中支持，还是同时在任务脚本 `tabCreate()` API 中也支持？

---

#### 方案 A：仅支持 `tabOptions`（服务器下发层）

Cookie 只能在服务器下发 TaskPayload 时通过 `tabOptions.cookies` 指定，任务脚本内的 `tabCreate()` Runtime API 不支持。

**优点：**

- 修改范围最小（只改 `injector.ts`）
- Cookie 凭证集中在服务器侧管理，不暴露给任务脚本

**缺点：**

- 任务脚本动态创建子标签页时无法使用此特性（如 bm3.js 中在某步骤后创建新标签页）

---

#### 方案 B：同时支持 `tabOptions` 和 `tabCreate()` Runtime API（推荐）

`TabCreateOptions.cookies` 在两个入口均生效：

1. `injector.ts` `createNewTab()` — 处理 `tabId=0` 路径
2. `cdp/interface.ts` `tabCreate()` — 处理任务脚本 `await tabCreate(url, { cookies: [...] })` 请求

**优点：**

- 覆盖所有标签页创建场景，任务脚本可灵活使用
- 两处复用同一 `injectCookies()` 辅助函数，逻辑不重复

**缺点：**

- 任务脚本可接触到敏感 Cookie 值（视安全模型可接受）

---

> **⚠️ 请决策：选择方案 A 还是方案 B？**
>
> 推荐 **方案 B**，覆盖更完整且实现成本增量很小。
>
> **您的决策：** 方案 B

---

### 议题三：Cookie 注入失败的处理策略

**问题：** 当某条 Cookie `chrome.cookies.set()` 失败时（如 `host_permissions` 不足、格式非法），应如何处理？

---

#### 方案 A：严格模式——任意 Cookie 注入失败即中止整个任务

```
chrome.cookies.set(cookie1) 失败
  → 停止，不创建标签页
  → sendResult({ success: false, error: 'Failed to set cookie: session' })
```

**优点：** 行为可预期，失败原因明确  
**缺点：** 某些非关键 Cookie 失败也会中止，过于严格

---

#### 方案 B：宽松模式——记录失败但继续创建标签页

```
chrome.cookies.set(cookie1) 失败
  → 写入警告日志
  → 继续 chrome.cookies.set(cookie2)...
  → 照常创建标签页（可能无法绕过登录）
```

**优点：** 容错性好，部分 Cookie 失败不影响其他操作  
**缺点：** 用户可能误以为登录成功，实际上 Cookie 未注入

---

#### 方案 C：可配置模式——通过 `cookieFailStrategy` 字段控制（推荐）

```typescript
interface TabCreateOptions {
  cookies?: CookieToSet[];
  /** Cookie 注入失败策略，缺省 'abort' */
  cookieFailStrategy?: "abort" | "warn";
}
```

- `'abort'`（缺省）：严格模式，任一失败则中止
- `'warn'`：宽松模式，失败仅记录警告日志

**优点：** 灵活，调用方自行选择  
**缺点：** API 稍复杂

---

> **⚠️ 请决策：选择方案 A、B 或 C？**
>
> 推荐 **方案 A（严格模式）**——Cookie 注入是绕过登录的前提，失败了继续创建标签页通常没有意义，明确报错更有利于排查问题。
>
> **您的决策：** 方案 A

---

### 议题四：Cookie 清理策略

**问题：** 任务结束（或 `autoClose` 关闭标签页）后，是否主动删除本次注入的 Cookie？

---

#### 方案 A：不清理——Cookie 保留到自然过期或浏览器会话结束

**优点：** 实现最简，无额外逻辑  
**缺点：** Session Cookie 在浏览器关闭前一直存在；若节点被多账号复用，可能产生 Cookie 污染

---

#### 方案 B：`autoClose=true` 时，关闭标签页后自动清除注入的 Cookie

在 `autoCloseTab()` 成功后，对本次注入的每条 Cookie 调用 `chrome.cookies.remove()`。

**优点：** 隔离性好，任务完成后彻底清理，适合多账号场景  
**缺点：** 需要在 `injector.ts` 中保存"本次注入的 Cookie 列表"供清理使用；如果 Cookie 有 `httpOnly`，`remove` 同样需要 `host_permissions`

---

#### 方案 C：提供 `clearCookiesOnClose` 可选字段，由调用方决定

```typescript
interface TabCreateOptions {
  cookies?: CookieToSet[];
  /** autoClose=true 时是否同步清除注入的 Cookie，缺省 false */
  clearCookiesOnClose?: boolean;
}
```

**优点：** 灵活，多账号场景可选 `true`，单账号可忽略  
**缺点：** 增加一个额外字段

---

> **⚠️ 请决策：选择方案 A、B 或 C？**
>
> 推荐 **方案 A** 作为默认行为（Session Cookie 随浏览器关闭自然消失，持久 Cookie 由 `expirationDate` 控制）；若多账号隔离是强需求，则选 **方案 C**。
>
> **您的决策：** 方案 A

---

## 7. 实现概要（已定稿）

> 决策汇总：议题一方案 A（创建前预注入）+ 议题二方案 B（两个入口均支持）+ 议题三方案 A（严格模式）+ 议题四方案 A（不清理）

### 7.1 `injectCookies()` 辅助函数

位置：`src/utils/index.ts`（与 `ExecuteCDPCommand`、`EnsureCDPAttached` 同文件，供两条路径共享）

```typescript
/**
 * 在 url 对应的域下批量注入 Cookie（议题一方案 A：创建标签页前预写全局 Cookie Store）。
 * 严格模式（议题三方案 A）：任意 Cookie 注入失败即抛出错误，调用方负责中止任务。
 */
export async function injectCookies(url: string, cookies: CookieToSet[]): Promise<void> {
    for (const cookie of cookies) {
        const details: chrome.cookies.SetDetails = {
            url,
            name:           cookie.name,
            value:          cookie.value,
            ...(cookie.domain         !== undefined && { domain:         cookie.domain }),
            ...(cookie.path           !== undefined && { path:           cookie.path }),
            ...(cookie.secure         !== undefined && { secure:         cookie.secure }),
            ...(cookie.httpOnly       !== undefined && { httpOnly:       cookie.httpOnly }),
            ...(cookie.sameSite       !== undefined && { sameSite:       cookie.sameSite }),
            ...(cookie.expirationDate !== undefined && { expirationDate: cookie.expirationDate }),
        };
        const result = await chrome.cookies.set(details);
        if (!result) {
            throw new Error(`Failed to set cookie "${cookie.name}" for ${url}`);
        }
    }
}
```

### 7.2 `injector.ts` `createNewTab()` 修改点

```typescript
private async createNewTab(options?: TabCreateOptions): Promise<{ tabId: number; windowId?: number }> {
    const { url, active = false, newWindow = false, windowId, index, pinned, loadTimeout, cookies } = options ?? {};
    const targetUrl = url || 'about:blank';

    // 议题一方案 A：创建标签页前预注入 Cookie
    if (cookies?.length && targetUrl !== 'about:blank') {
        await injectCookies(targetUrl, cookies);  // 失败则向上抛出，由 handleTask 包装 sendResult 错误
    }

    // 原有逻辑不变：browser.windows.create / browser.tabs.create + waitForTabComplete
}
```

### 7.3 `cdp/interface.ts` `tabCreate()` 修改点

```typescript
private async tabCreate(req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
    // 议题一方案 A：创建前预注入 Cookie（议题二方案 B：任务脚本 API 也支持）
    if (req.cookies?.length && req.url) {
        await injectCookies(req.url, req.cookies as CookieToSet[]);
    }
    // 原有逻辑不变...
}
```

---

## 8. 修订历史

| 版本       | 日期       | 修订内容                                                                                  |
| ---------- | ---------- | ----------------------------------------------------------------------------------------- |
| v0.1-draft | 2026-04-02 | 初稿，包含 4 个待决议题                                                                   |
| v1.0       | 2026-04-02 | 定稿：议题一~四全部决策（A/B/A/A）；补充 §7 实现概要；更新文档状态为已定稿；开始代码开发 |
