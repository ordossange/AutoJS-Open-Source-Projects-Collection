# AutoJS2 — Cookie 导出特性设计方案

**文档版本：** v1.0  
**状态：** ✅ 已定稿  
**创建日期：** 2026-04-02  
**定稿日期：** 2026-04-02  
**关联主文档：** [WIKI.md](./WIKI.md)（§6.6 标签页管理 API、§8.2 消息路由表）  
**上游特性：** [WIKI-TabCreateWithCookies-Design.md](./WIKI-TabCreateWithCookies-Design.md)（Cookie 预注入特性）  
**已决议题：** 3 项（议题一方案 C、议题二方案 B、议题三方案 B）

---

## 摘要

本文档设计 `cookiesGet()` Runtime API，允许任务脚本从扩展的全局 Cookie Store 中**读取指定网站的 Cookie 并以 Chrome 原始 `cookie.Cookie[]` 格式返回**（含 `hostOnly`、`session`、`storeId` 等完整字段）。配合 `tabCreate({ cookies })` 的"导出 → 转换 → 注入"工作流，可在一个标签页上登录某系统、导出 Cookie，然后在新标签页直接复用登录态，无需再次执行登录流程。

---

## 目录

1. [背景与动机](#1-背景与动机)
2. [传输格式与解析链路](#2-传输格式与解析链路)
3. [核心流程设计](#3-核心流程设计)
4. [影响范围分析](#4-影响范围分析)
5. [数据格式规范](#5-数据格式规范)
6. [待决议题（需您决策）](#6-待决议题需您决策)
7. [各议题决策后的实现概要](#7-各议题决策后的实现概要)
8. [修订历史](#8-修订历史)

---

## 1. 背景与动机

### 1.1 问题场景

[WIKI-TabCreateWithCookies-Design.md](./WIKI-TabCreateWithCookies-Design.md) 已实现"用 Cookie 直接打开登录态标签页"的能力，但 Cookie 的**来源**目前完全依赖调用方（Python 侧）预先提供。

典型流程如下：

```
方案一（当前）          方案二（目标，本文档）

Python 预存储 Cookie     任务脚本在已登录页面上
       ↓                         ↓
传入 tabOptions.cookies   cookiesGet(url) 读取扩展 Cookie Store
       ↓                         ↓
tabCreate({ cookies })    tabCreate({ cookies: cookieList })
       ↓                         ↓
直接以登录态打开          直接以登录态打开
```

方案二的优势：**在扩展内部完成 Cookie 的读取与传递**，不依赖外部提供 Cookie 值，适合"当前浏览器已登录、需要在新标签页复用此登录态"的场景。

### 1.2 典型用例

```javascript
// 任务脚本：在已登录的 onestream 页面上，导出 Cookie 并在新窗口复用
const cookies = await cookiesGet("https://app.onestream.live");
log("导出 Cookie 数量:", cookies.length);

const { tabId } = await tabCreate("https://app.onestream.live/live-events", {
  active: true,
  newWindow: true,
  autoClose: true,
  cookies, // 直接透传，格式完全兼容
});
```

### 1.3 技术基础

Chrome 扩展的 `chrome.cookies.getAll()` API 可读取扩展 Cookie Store 中的所有 Cookie，包括 `httpOnly` Cookie（这是纯 JS `document.cookie` 无法读取的）。AutoJS2 已在 `wxt.config.ts` 中声明 `cookies` 权限，无需额外修改 manifest。

---

## 2. 传输格式与解析链路

### 2.1 完整数据流

```
任务脚本（网页上下文）
  │  cookiesGet('https://app.onestream.live', { domain: '.onestream.live', names: ['session'] })
  │  → window.postMessage({ type: 'cookies_get', url: '...', domain: '...', names: [...] })
  ▼
Content Script（透明中继，无感知）
  │  chrome.runtime.sendMessage({ type: 'relay_from_page', payload: { ... } })
  ▼
CdpInterface.handle({ type: 'cookies_get', ... })   ← 唯一实现点
  │  chrome.cookies.getAll({ url })          ← URL 精确查询
  │  chrome.cookies.getAll({ domain })       ← Domain 补充查询（若传入 domain）
  │  合并去重（name+domain+path 为 key）
  │  names 白名单过滤（若传入 names）
  │  直接返回 chrome.cookies.Cookie[]（原始格式）
  ▼
{ success: true, data: [ { name, value, domain, path, secure, httpOnly, sameSite,
                           hostOnly, session, storeId, expirationDate? }, ... ] }
  │
  ▼
任务脚本收到 chrome.cookies.Cookie[]
```

**关键点：**

- Content Script 中继层完全透明，无需修改
- `chrome.cookies.getAll()` 在 Background 上下文调用，不受页面跨域限制
- 返回数据通过 `CdpInterfaceResponse.data` 字段传回，序列化为 JSON

### 2.2 Wire 格式（任务脚本 → Background）

```json
{ "type": "cookies_get", "url": "https://app.onestream.live" }
```

带过滤选项（若议题三选方案 B/C）：

```json
{
  "type": "cookies_get",
  "url": "https://app.onestream.live",
  "names": ["session", "cf_clearance", "PHPSESSID"]
}
```

### 2.3 返回格式（Background → 任务脚本）

```json
{
  "success": true,
  "data": [
    {
      "name": "session",
      "value": "abc123",
      "domain": ".onestream.live",
      "path": "/",
      "secure": true,
      "httpOnly": true,
      "sameSite": "lax"
    },
    {
      "name": "cf_clearance",
      "value": "token-xyz",
      "domain": ".onestream.live",
      "path": "/",
      "secure": true,
      "httpOnly": false,
      "sameSite": "no_restriction"
    }
  ]
}
```

返回的数组格式与 `CookieToSet[]`（已在 `task.ts` 中定义）完全一致，可**直接传给** `tabCreate({ cookies })`。

---

## 3. 核心流程设计

### 3.1 `cookiesGet()` 调用流程

```
① 任务脚本调用 cookiesGet(url, options?)
    ↓
② runtime.ts 生成的包装函数发送消息：
   _stb({ type: 'cookies_get', url, ...options })
    ↓
③ Content Script 中继 → CdpInterface.handle()
    ↓
④ case 'cookies_get': cookiesGet(request)
    ↓
⑤ chrome.cookies.getAll({ url })  ← 返回 chrome.cookies.Cookie[]
    ↓
⑥ 可选：按 names 白名单过滤
    ↓
⑦ 映射为 CookieToSet[]（丢弃 hostOnly / session / storeId 等非传输字段）
    ↓
⑧ return { success: true, data: CookieToSet[] }
    ↓
⑨ 任务脚本 cookiesGet() 直接返回 CookieToSet[]
```

### 3.2 `chrome.cookies.Cookie` → `CookieToSet` 字段映射

| chrome.cookies.Cookie 字段 | CookieToSet 字段 | 处理规则                                                                 |
| -------------------------- | ---------------- | ------------------------------------------------------------------------ |
| `name`                     | `name`           | 直接透传                                                                 |
| `value`                    | `value`          | 直接透传                                                                 |
| `domain`                   | `domain`         | 直接透传（Chrome 会为非 hostOnly Cookie 加前导点 `.`）                   |
| `path`                     | `path`           | 直接透传                                                                 |
| `secure`                   | `secure`         | 直接透传                                                                 |
| `httpOnly`                 | `httpOnly`       | 直接透传                                                                 |
| `sameSite`                 | `sameSite`       | 直接透传（Chrome 枚举值与 `CookieToSet.sameSite` 一致）                  |
| `expirationDate`           | `expirationDate` | 仅在 `!c.session` 时透传；Session Cookie 不设此字段（保持 Session 语义） |
| `hostOnly`                 | ✗ 丢弃           | 与 `injectCookies()` 行为一致：注入时由 `url` 重新推断                   |
| `session`                  | ✗ 丢弃           | 通过 `expirationDate` 是否存在隐式表达                                   |
| `storeId`                  | ✗ 丢弃           | 注入时使用默认 Store，无需透传                                           |

---

## 4. 影响范围分析

### 4.1 需要修改的文件

| 文件                                          | 修改内容                                                          | 影响等级              |
| --------------------------------------------- | ----------------------------------------------------------------- | --------------------- |
| `src/types/cdp_interface.ts`                  | 新增 `CookiesGetRequest` 接口类型                                 | 🟢 低（仅新增类型）   |
| `src/entrypoints/background/cdp/interface.ts` | `switch` 新增 `case 'cookies_get'`，新增 `cookiesGet()` 私有方法  | 🟢 低（独立新增方法） |
| `src/entrypoints/background/task/runtime.ts`  | 在标签页管理 API 区块后新增 `cookiesGet()` Runtime API 代码字符串 | 🟢 低（追加一行）     |
| `WIKI.md`                                     | §6.6、§8.2、§9.2 补充 `cookies_get` 文档及修订历史                | 🟢 低（文档）         |
| `TASK_SCRIPT_README.md`                       | §10 新增 `cookiesGet()` API 说明及示例，API 速查表新增一行        | 🟢 低（文档）         |

### 4.2 不受影响的文件

| 文件                                          | 原因                                                              |
| --------------------------------------------- | ----------------------------------------------------------------- |
| `src/types/task.ts`                           | `CookieToSet` 已定义，无需修改                                    |
| `src/utils/index.ts`                          | Cookie 读取逻辑在 Background 侧（`CdpInterface`），与工具函数无关 |
| `src/entrypoints/background/task/injector.ts` | 不涉及任务注入逻辑                                                |
| `content.ts`                                  | 中继层已支持任意 `type`，透明转发，无需修改                       |
| `wxt.config.ts`                               | `cookies` 权限已声明                                              |
| `background.ts`                               | 消息路由已通过 `CdpInterface.handle()` 统一处理                   |

### 4.3 与上游特性的关系

```
cookiesGet(url)           ← 本特性（读取 Cookie Store）
     ↓
CookieToSet[]
     ↓
tabCreate(url, { cookies: [...] })  ← 上游特性（预注入 Cookie）
```

两者独立实现，可单独使用，组合使用时形成完整闭环。

---

## 5. 数据格式规范

### 5.1 请求格式（任务脚本 → Background）

```typescript
interface CookiesGetRequest extends CdpInterfaceRequest {
  type: "cookies_get";
  /** 目标 URL（按议题一决策，url/domain 二选一） */
  url?: string;
  /** 目标域名（按议题一决策，url/domain 二选一） */
  domain?: string;
  /** 可选：Cookie 名称白名单（按议题三决策） */
  names?: string[];
}
```

### 5.2 响应格式（Background → 任务脚本）

```typescript
// CdpInterfaceResponse.data 的类型
type CookiesGetResponse = CookieToSet[];

// CookieToSet 已在 src/types/task.ts 定义，此处为引用
interface CookieToSet {
  name: string;
  value: string;
  domain?: string;
  path?: string;
  secure?: boolean;
  httpOnly?: boolean;
  sameSite?: "no_restriction" | "lax" | "strict" | "unspecified";
  expirationDate?: number;
}
```

---

## 6. 待决议题（需您决策）

---

### 议题一：查询目标参数——如何指定要获取哪个域的 Cookie

**问题：** `chrome.cookies.getAll()` 支持按 `url` 或 `domain` 查询，语义不同，应暴露哪种（或两种）给任务脚本？

---

#### 方案 A：仅支持 `url` 参数（推荐）

```javascript
// 任务脚本调用
const cookies = await cookiesGet("https://app.onestream.live");
```

**底层调用：**

```typescript
chrome.cookies.getAll({ url: "https://app.onestream.live" });
```

**语义**：返回浏览器在请求该 URL 时**会实际发送**的所有 Cookie（受 `domain`/`path`/`secure` 过滤，与 HTTP 请求行为完全一致）。

**优点：**

- 语义最精确，结果与实际 HTTP 请求行为完全对应
- 调用最简单，一个参数
- 与 `injectCookies(url, cookies)` 的入参格式统一，天然配对

**缺点：**

- 对于跨子域（如同时需要 `api.example.com` 和 `www.example.com`）的 Cookie，需要分两次调用

---

#### 方案 B：同时支持 `url` 和 `domain` 两种模式

```javascript
// URL 模式（精确）
const cookies = await cookiesGet({ url: "https://app.onestream.live" });

// Domain 模式（宽泛，返回整个域的所有 Cookie）
const cookies = await cookiesGet({ domain: ".onestream.live" });
```

**底层调用：**

```typescript
// url 模式
chrome.cookies.getAll({ url });

// domain 模式
chrome.cookies.getAll({ domain }); // 注意：domain 含前导点时匹配所有子域
```

**优点：**

- 更灵活，domain 模式可一次性获取整个域的所有 Cookie（包括不同路径/子域）
- 对于某些系统，Cookie 分布在多个子域，domain 模式更方便

**缺点：**

- API 形式稍复杂（参数从字符串变为对象）
- `domain` 模式可能返回过多 Cookie（包括与目标操作无关的）

---

#### 方案 C：`url` 为主参数，`domain` 为可选补充参数

```javascript
// 仍以 URL 为主（与 injectCookies 保持一致）
const cookies = await cookiesGet("https://app.onestream.live", {
  domain: ".onestream.live",
});
// 实际执行 chrome.cookies.getAll({ url }) + chrome.cookies.getAll({ domain })，合并去重
```

**优点：** 既能精确查询，也能覆盖同域跨路径的 Cookie  
**缺点：** 实现复杂，需要合并去重逻辑

---

> **⚠️ 请决策：选择方案 A、B 或 C？**
>
> 推荐 **方案 A**：语义最清晰，与 `tabCreate({ cookies, url })` 的入参对称，最常用场景（获取当前已登录网站的会话 Cookie）完全覆盖。
>
> **您的决策：** 方案 C

---

### 议题二：返回格式

**问题：** 返回 `CookieToSet[]`（与 `tabCreate cookies` 即插即用）还是更完整的原始格式？

---

#### 方案 A：返回 `CookieToSet[]`（推荐）

```javascript
const cookies = await cookiesGet("https://app.onestream.live");
// cookies: [ { name, value, domain, path, secure, httpOnly, sameSite, expirationDate? }, ... ]

// 直接透传给 tabCreate，零转换
const { tabId } = await tabCreate(url, { cookies });
```

**优点：**

- 链路最短，导出即可用于注入
- 用户无需理解 Chrome Cookie 内部格式（`hostOnly`、`storeId` 等对注入无用）
- 与 `CookieToSet` 定义复用，类型系统一致

**缺点：**

- 丢失了 `hostOnly`、`session`、`storeId` 等原始字段（对于只需要注入的场景无影响）

---

#### 方案 B：返回 Chrome 原始 `cookie.Cookie[]`

```javascript
const rawCookies = await cookiesGet("https://app.onestream.live");
// rawCookies: [ { name, value, domain, path, secure, httpOnly, sameSite, expirationDate, hostOnly, session, storeId }, ... ]

// 使用前需手动转换（去掉 hostOnly/session/storeId）
const cookies = rawCookies.map(
  ({
    name,
    value,
    domain,
    path,
    secure,
    httpOnly,
    sameSite,
    expirationDate,
    session,
  }) => ({
    name,
    value,
    domain,
    path,
    secure,
    httpOnly,
    sameSite,
    ...(session ? {} : { expirationDate }),
  }),
);
```

**优点：** 信息完整，`session` 字段可用于判断是否为 Session Cookie  
**缺点：** 使用方需要额外转换，与 `tabCreate cookies` 格式不直接兼容

---

#### 方案 C：返回 `{ cookies: CookieToSet[], count: number }`（含元信息）

```javascript
const { cookies, count } = await cookiesGet("https://app.onestream.live");
log("获取到", count, "条 Cookie");
await tabCreate(url, { cookies });
```

**优点：** 可在不解构的情况下知道 Cookie 数量  
**缺点：** 与其他 API（`tabList` 等直接返回数组）风格不统一，增加解构步骤

---

> **⚠️ 请决策：选择方案 A、B 或 C？**
>
> 推荐 **方案 A**：与 `tabCreate cookies` 即插即用，零转换成本，与现有 `CookieToSet` 类型定义完全复用。
>
> **您的决策：** 方案 B

---

### 议题三：Cookie 过滤选项

**问题：** 是否支持在获取时按名称过滤，只返回特定名称的 Cookie？

---

#### 方案 A：不过滤，返回所有匹配 Cookie

```javascript
// 返回该 URL 下的全部 Cookie
const cookies = await cookiesGet("https://app.onestream.live");
```

**优点：** 最简单，无需理解过滤语义  
**缺点：** 对于 Cookie 数量较多的站点，可能返回大量无用 Cookie（如分析 Cookie、广告 Cookie）

---

#### 方案 B：支持 `names` 白名单（推荐）

```javascript
// 只返回 session、cf_clearance、PHPSESSID 三条
const cookies = await cookiesGet("https://app.onestream.live", {
  names: ["session", "cf_clearance", "PHPSESSID"],
});
```

**实现：** 在 `chrome.cookies.getAll()` 结果中执行 `filter(c => names.includes(c.name))`。

**优点：**

- 按需获取，减少数据量
- 更安全（不意外带入广告追踪 Cookie）
- 最常见的过滤需求（只需要特定 Session Cookie）
- 实现简单

**缺点：** 调用方需要知道 Cookie 名称（通常在业务代码中已知）

---

#### 方案 C：支持 `names`、`excludeSession`、`excludeHttpOnly` 等完整过滤

```javascript
const cookies = await cookiesGet("https://app.onestream.live", {
  names: ["session", "cf_clearance"],
  excludeSession: false, // 包含 Session Cookie（默认 false）
  excludeHttpOnly: false, // 包含 HttpOnly Cookie（默认 false）
});
```

**优点：** 完全灵活  
**缺点：** API 过于复杂，`excludeSession`/`excludeHttpOnly` 在实际使用中极少需要特殊设置

---

> **⚠️ 请决策：选择方案 A、B 或 C？**
>
> 推荐 **方案 B**：`names` 白名单是最常见的过滤需求，实现代价最小，满足"只导出会话相关 Cookie"的核心场景。
>
> **您的决策：** 方案 B

---

## 7. 实现概要（已定稿）

### 7.1 `src/types/cdp_interface.ts` 修改点

```typescript
// 新增（放在 Cookie 管理区块，标签页管理接口类型之后）
export interface CookiesGetRequest extends CdpInterfaceRequest {
    type: 'cookies_get';
    /** 精确 URL 查询（主参数，必填） */
    url: string;
    /** 可选补充：Domain 宽泛查询，结果与 url 查询合并去重 */
    domain?: string;
    /** 可选：Cookie 名称白名单；不传则返回全部匹配项 */
    names?: string[];
}
```

### 7.2 `src/entrypoints/background/cdp/interface.ts` 修改点

```typescript
// switch 新增 case：
case 'cookies_get':
    return await this.cookiesGet(request);

// 新增私有方法：
private async cookiesGet(req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
    const url    = req.url    as string;
    const domain = req.domain as string | undefined;
    const names  = req.names  as string[] | undefined;

    // URL 精确查询
    let cookies = await chrome.cookies.getAll({ url });

    // Domain 补充查询 + 合并去重（议题一方案 C）
    if (domain) {
        const domainCookies = await chrome.cookies.getAll({ domain });
        const urlKeys = new Set(cookies.map(c => `${c.name}|${c.domain}|${c.path}`));
        for (const c of domainCookies) {
            if (!urlKeys.has(`${c.name}|${c.domain}|${c.path}`)) {
                cookies.push(c);
            }
        }
    }

    // names 白名单过滤（议题三方案 B）
    if (names?.length) {
        cookies = cookies.filter(c => names.includes(c.name));
    }

    // 返回 Chrome 原始 Cookie 对象数组（议题二方案 B）
    return { success: true, data: cookies };
}
```

### 7.3 `src/entrypoints/background/task/runtime.ts` 修改点

```typescript
// 在标签页管理 API 区块的 tabCreate 行之后追加（一行）：
`async function cookiesGet(u,o={}){const r=await ${n.stb}({type:'cookies_get',url:u,...o});return r?.data??r}`,
```

### 7.4 Runtime API 最终签名

```typescript
/**
 * 从扩展 Cookie Store 读取指定网站的 Cookie
 * @param url    精确 URL（返回与该 URL 匹配的 Cookie，含路径/域名/Secure 过滤）
 * @param options.domain  可选 Domain 补充查询（如 ".onestream.live"），结果与 url 查询合并去重
 * @param options.names   可选白名单，只返回名称在列表中的 Cookie
 * @returns chrome.cookies.Cookie[]（含 hostOnly/session/storeId 等原始字段）
 */
async function cookiesGet(
    url: string,
    options?: { domain?: string; names?: string[] }
): Promise<chrome.cookies.Cookie[]>
```

**使用示例（配合 tabCreate）：**

```javascript
// Step 1：在已登录页导出 Cookie
const rawCookies = await cookiesGet("https://app.onestream.live", {
    domain: ".onestream.live",         // 补充跨子域 Cookie
    names: ["session", "cf_clearance"], // 只要会话相关 Cookie
});

// Step 2：过滤掉纯 Session Cookie（不带过期时间，注入后无效），转换为 CookieToSet[]
const cookies = rawCookies
    .filter(c => !c.session)           // 可选：排除 Session Cookie
    .map(({ name, value, domain, path, secure, httpOnly, sameSite, expirationDate }) => ({
        name, value, domain, path, secure, httpOnly, sameSite,
        ...(expirationDate !== undefined && { expirationDate }),
    }));

// Step 3：注入到新标签页，直接以登录态打开
const { tabId } = await tabCreate("https://app.onestream.live/live-events", {
    newWindow: true,
    autoClose: true,
    cookies,
});
```

### 7.5 WIKI.md 需要更新的位置

| 章节                | 更新内容                                         |
| ------------------- | ------------------------------------------------ |
| §6.6 标签页管理 API | 去除 `[待实现]` 标注，补全 `cookiesGet()` 说明   |
| §8.2 消息路由表     | 补全 `cookies_get` 行参数说明                    |
| 附录 B 修订历史     | 追加 `v1.5` 版本记录                             |

---

## 8. 修订历史

| 版本       | 日期       | 修订内容                |
| ---------- | ---------- | ----------------------- |
| v0.1-draft | 2026-04-02 | 初稿，包含 3 个待决议题 |
| v1.0       | 2026-04-02 | 定稿：议题一方案 C（url+domain 合并）、议题二方案 B（Chrome 原始 Cookie[]）、议题三方案 B（names 白名单） |
