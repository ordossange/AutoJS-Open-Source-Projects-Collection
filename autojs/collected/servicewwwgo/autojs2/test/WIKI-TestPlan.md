# AutoJS2 功能测试方案

**文档版本：** v1.0  
**状态：** ✅ 已定稿  
**创建日期：** 2026-03-25  
**测试节点：** `node-1774161133019`  
**测试方式：** 通过 Center MCP `control_send` 工具向扩展下发 `task` 消息，逐项验证已实现的功能

---

## 目录

1. [测试范围与功能矩阵](#1-测试范围与功能矩阵)
2. [测试架构设计](#2-测试架构设计)
3. [目录结构规划](#3-目录结构规划)
4. [测试用例规范](#4-测试用例规范)
5. [测试分组与执行顺序](#5-测试分组与执行顺序)
6. [各功能组详细用例](#6-各功能组详细用例)
7. [开放议题（待决策）](#7-开放议题待决策)
8. [验收标准](#8-验收标准)

---

## 1. 测试范围与功能矩阵

基于 `src/entrypoints/background/` 下的已实现代码，测试覆盖以下功能模块：

| 功能模块 | 入口文件 | 优先级 | 依赖条件 |
|----------|----------|--------|----------|
| **T01 基础任务执行** | `task/injector.ts` | P0 | 任意已打开标签页 |
| **T02 任务超时** | `task/injector.ts` | P0 | 任意标签页 |
| **T03 任务取消** | `task/injector.ts` + `websocket/service.ts` | P0 | 任意标签页 |
| **T04 日志收集** | `task/runtime.ts` (`log` / `logError`) | P1 | 任意标签页 |
| **T05 鼠标仿真** | `cdp/interface.ts` (`cdp_mouse_*`) | P1 | 含可点击元素的页面 |
| **T06 键盘仿真** | `cdp/interface.ts` (`cdp_keyboard_*`) | P1 | 含输入框的页面 |
| **T07 截图** | `cdp/interface.ts` (`cdp_screenshot*`) | P1 | 任意标签页 |
| **T08 HTTP 请求** | `cdp/interface.ts` (`http_fetch`) | P1 | 需网络连接 |
| **T09 标签页管理** | `cdp/interface.ts` (`tab_*`) | P1 | 任意 |
| **T10 网络日志** | `cdp/interface.ts` (`cdp_network_logs_*`) | P2 | 需网络请求的页面 |
| **T11 控制台日志** | `cdp/interface.ts` (`cdp_console_logs_*`) | P2 | 任意标签页 |
| **T12 源码搜索** | `cdp/interface.ts` (`cdp_grep_source`) | P2 | 含 JS 资源的页面 |
| **T13 持久化任务** | `task/registry.ts` + `task/navigation-monitor.ts` | P2 | 需导航能力 |
| **T14 extension_reload** | `websocket/service.ts` | P1 | 无需标签页 |

---

## 2. 测试架构设计

### 2.1 总体思路

测试通过 **Center MCP `control_send` 工具**向扩展发送 `task` 类型消息，任务脚本在目标标签页上下文中执行，结果通过 `RoundTrip` 回传。

```
Cursor AI（测试执行者）
  │  control_send(node_name, message:{type:'task', data:{taskScript,...}})
  ▼
Center MCP（167.150.100.205）
  │  RoundTrip + id 匹配
  ▼
AutoJS2 扩展（node-1774161133019）
  │  CDP Runtime.evaluate → 任务脚本执行
  ▼
目标标签页（运行任务脚本）
  │  结果 return
  ▼
结果回传 → Center MCP → Cursor AI（验证）
```

### 2.2 测试消息格式

每个测试用例通过如下结构发送：

```json
{
  "type": "task",
  "data": {
    "taskId": "test-<模块>-<序号>",
    "tabId": -1,
    "taskScript": "<测试脚本字符串>",
    "params": {},
    "timeout": 10000
  }
}
```

- `tabId: -1` 表示当前活跃标签页（**议题一**决定是否固定 tabId）
- `taskId` 格式：`test-<group>-<seq>`，如 `test-basic-001`
- `timeout` 默认 10000ms，特殊用例按需调整

### 2.3 结果判断规则

| 判断类型 | 条件 |
|---------|------|
| **PASS** | `response.data.success == true` 且 result 符合预期 |
| **FAIL** | `response.data.success == false` 或 result 不符合预期 |
| **SKIP** | 用例前置条件不满足（如标签页未打开、网络不通） |
| **TIMEOUT** | `_meta.timed_out == true` |

---

## 3. 目录结构规划

```
autojs2/test/
  WIKI-TestPlan.md          本文件（测试方案）
  README.md                 测试执行指南
  scripts/                  各组测试脚本（任务脚本字符串）
    01-basic/
      001-return-value.js       基础返回值
      002-params-access.js      params 参数访问
      003-context-access.js     ctx 上下文访问
      004-active-tab.js         tabId=-1 自动检测
      005-script-error.js       脚本内异常捕获
    02-timeout/
      001-timeout-trigger.js    超时触发验证
    03-cancel/
      001-cancel-running.js     取消执行中任务
    04-log/
      001-log-basic.js          log() 普通日志
      002-log-error.js          logError() 实时错误日志
    05-mouse/
      001-click.js              click()
      002-dblclick.js           dblclick()
      003-right-click.js        rightClick()
      004-hover.js              hover()
    06-keyboard/
      001-type.js               type()
      002-press.js              press()
      003-key-down-up.js        keyDown() / keyUp()
    07-screenshot/
      001-full-page.js          screenshot()
      002-element-rect.js       screenshotElement()
    08-http/
      001-get.js                httpFetch GET
      002-post.js               httpFetch POST
    09-tabs/
      001-tab-list.js           tabList()
      002-tab-create-close.js   tabCreate() + tabClose()
      003-tab-activate.js       tabActivate()
    10-network-logs/
      001-init-get-close.js     networkLogsInit/Get/Close 全流程
    11-console-logs/
      001-init-get-close.js     consoleLogsInit/Get/Close 全流程
    12-grep-source/
      001-grep.js               grepSource()
    13-persistent/
      001-reload-reinject.js    reload 类型重注入
      002-checkpoint.js         检查点保存与恢复
      003-max-reinjects.js      maxReinjects 限制
    14-reload/
      001-extension-reload.js   extension_reload（no_wait）
```

---

## 4. 测试用例规范

### 4.1 脚本文件格式

每个 `.js` 文件为**纯任务脚本字符串**，可直接作为 `taskScript` 字段发送。文件顶部使用注释描述用例：

```javascript
// ===================================================
// 测试用例：T01-001 基础返回值
// 描述：验证任务脚本的 return 值能正确回传
// 期望：result === { hello: 'world' }
// 前置：任意已打开标签页
// ===================================================

return { hello: 'world' };
```

### 4.2 断言辅助函数

任务脚本内可使用内置的 `log` 函数记录中间步骤，由 AI 解读最终 result：

```javascript
// 脚本内自验证模式（议题三决定是否启用）
const result = document.title;
log('document.title =', result);
if (!result) throw new Error('ASSERT: title should not be empty');
return { title: result };
```

---

## 5. 测试分组与执行顺序

测试按以下顺序执行，前置分组通过后再进行后续分组：

```
阶段 0：前置检查
  └─ 确认节点 node-1774161133019 在线（control_mcp_status）
  └─ 确认目标标签页已打开（tabList）

阶段 1：核心功能（P0，必须全部通过）
  └─ T01 基础任务执行
  └─ T02 任务超时
  └─ T03 任务取消

阶段 2：Runtime API（P1）
  └─ T04 日志收集
  └─ T05 鼠标仿真          ← 需目标页面含可操作元素（议题二）
  └─ T06 键盘仿真          ← 需目标页面含输入框（议题二）
  └─ T07 截图
  └─ T08 HTTP 请求
  └─ T09 标签页管理
  └─ T14 extension_reload

阶段 3：高级功能（P2）
  └─ T10 网络日志
  └─ T11 控制台日志
  └─ T12 源码搜索
  └─ T13 持久化任务        ← 最复杂，最后执行（议题四）
```

---

## 6. 各功能组详细用例

### T01 基础任务执行

| 序号 | 名称 | taskScript 要点 | 期望 result |
|------|------|-----------------|------------|
| 001 | 返回基础值 | `return { hello: 'world' }` | `{ hello: 'world' }` |
| 002 | 访问 params | `return { received: params }` | 含发送的 params |
| 003 | 访问 ctx | `return { taskId: ctx.taskId, tabId: ctx.tabId }` | 与下发一致 |
| 004 | tabId=-1 | 下发 `tabId: -1`，脚本返回 `document.title` | 非空字符串 |
| 005 | 脚本异常 | `throw new Error('test error')` | `success: false, error: 'test error'` |

### T02 任务超时

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 超时触发 | `await new Promise(r => setTimeout(r, 99999))` + `timeout: 2000` | `timedOut: true` |

### T03 任务取消

| 序号 | 名称 | 操作步骤 | 期望 |
|------|------|---------|------|
| 001 | 取消执行中任务 | ① 下发长耗时任务（no_wait）② 立即发 task_cancel | task_cancel 响应 `success: true` |
| 002 | 取消不存在任务 | 直接发 task_cancel 携带不存在 taskId | `success: false, error: 'not found...'` |

### T04 日志收集

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 普通日志 | `log('step1'); log('step2'); return 'ok'` | result 回传的 logs 含 2 条 info 条目 |
| 002 | 错误日志实时上报 | `await logError('err1'); return 'ok'` | task_log 消息发出（**议题五**） |

### T05 鼠标仿真

> 前置：目标页面需含按钮 / 链接等可交互元素（**议题二**决定具体页面）

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 点击 | `await click(400, 300); return 'ok'` | `success: true` |
| 002 | 双击 | `await dblclick(400, 300); return 'ok'` | `success: true` |
| 003 | 右键 | `await rightClick(400, 300); return 'ok'` | `success: true` |
| 004 | 悬停 | `await hover(400, 300); return 'ok'` | `success: true` |
| 005 | 元素点击 | `const el = document.querySelector('a'); await click(el); return 'ok'` | `success: true` |

### T06 键盘仿真

> 前置：目标页面需含输入框（**议题二**）

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 输入文本 | `await click(input); await type('hello'); return input.value` | `'hello'` |
| 002 | 按键 | `await press('Enter'); return 'ok'` | `success: true` |
| 003 | 按下/释放 | `await keyDown('Shift'); await keyUp('Shift'); return 'ok'` | `success: true` |

### T07 截图

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 全页截图 | `const r = await screenshot(); return { hasData: !!r }` | `{ hasData: true }` |
| 002 | 区域截图 | `const r = await screenshotElement(document.body); return { hasData: !!r }` | `{ hasData: true }` |
| 003 | JPEG 格式 | `await screenshot({ format: 'jpeg', quality: 50 })` | `success: true` |

### T08 HTTP 请求

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | GET 请求 | `const r = await httpFetch('https://httpbin.org/get'); return { status: r.status }` | `{ status: 200 }` |
| 002 | POST 请求 | `httpFetch('https://httpbin.org/post', {method:'POST',body:'test'})` | `status: 200` |

### T09 标签页管理

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 获取标签页列表 | `const tabs = await tabList(); return { count: tabs.length }` | `count >= 1` |
| 002 | 创建并关闭标签页 | `const {tabId} = await tabCreate('about:blank'); await tabClose(tabId); return 'ok'` | `'ok'` |
| 003 | 激活标签页 | `const tabs = await tabList(); await tabActivate(tabs[0].tabId); return 'ok'` | `'ok'` |

### T10 网络日志

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 初始化→触发请求→获取→关闭 | `await networkLogsInit(); await httpFetch('...'); const logs = await networkLogsGet(); await networkLogsClose(); return { count: logs.length }` | `count >= 1` |

### T11 控制台日志

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 初始化→console.log→获取→关闭 | `await consoleLogsInit(); console.log('test-marker'); const logs = await consoleLogsGet(); await consoleLogsClose(); return { hasMarker: logs.some(l => l.text?.includes('test-marker')) }` | `hasMarker: true` |

### T12 源码搜索

| 序号 | 名称 | taskScript 要点 | 期望 |
|------|------|-----------------|------|
| 001 | 搜索已知关键词 | `const r = await grepSource('function', {}); return { matchCount: r.length }` | `matchCount >= 1` |

### T13 持久化任务

> 此组用例最复杂，参见**议题四**

| 序号 | 名称 | 操作步骤 | 期望 |
|------|------|---------|------|
| 001 | reload 重注入 | ① 下发 persistent+reinjectOn:reload 任务 ② 任务内 navigate 或手动刷新 | reinjectCount >= 1 + 最终 result |
| 002 | 检查点保存恢复 | 任务内 `await saveCheckpoint({step:1})` 返回 checkpoint，下次重注入时 `__checkpoint__.step === 1` | checkpoint 正确传递 |
| 003 | maxReinjects 限制 | persistent + maxReinjects:1 + 多次导航 | 超限后不再重注入 |

### T14 Extension Reload

| 序号 | 名称 | 操作步骤 | 期望 |
|------|------|---------|------|
| 001 | 远程重载 | `control_send` 发 `extension_reload` + `no_wait:true` | 返回 `no_wait:true`，扩展重载后自动重连 |
| 002 | 重载后重连 | 重载后等待 5s，再次 `control_mcp_status` | `extension_connected: true` |

---

## 7. 开放议题（待决策）

### 议题一：目标 tabId 的指定方式

**问题**：测试中应使用 `tabId: -1`（活跃标签页）还是传入固定 tabId？

| 选项 | 行为 | 优劣 |
|------|------|------|
| **A（推荐）** | 全程使用 `tabId: -1`，测试前确保目标页面是活跃标签页 | 简单，无需提前查询 tabId；但要求测试时浏览器焦点在目标页 |
| **B** | 先通过 `tabList` 查询所有标签页，手动选择一个 tabId | 精确，不受焦点影响；多了一次查询步骤 |
| **C** | A+B 混合：P0/P1 用 -1，T09 标签页管理测试用显式 tabId | 按需选择 |

**我的建议**：选 C

---

### 议题二：鼠标键盘测试的目标页面

**问题**：鼠标（T05）和键盘（T06）测试需要有实际 DOM 元素的页面。

| 选项 | 页面来源 | 优劣 |
|------|---------|------|
| **A** | 测试脚本中用 `document.createElement` 动态创建输入框/按钮，在 `about:blank` 或现有页面上注入 | 自给自足，不依赖外部页面；DOM 注入可能被页面 CSP 拦截 |
| **B** | 指定使用 `https://www.example.com` 或 `https://httpbin.org` 等公共页面 | 稳定可用；但页面结构不受控 |
| **C** | 在测试前通过 `tabCreate` 打开一个自建简单 HTML 测试页面（本地文件 `file://` 或公网托管） | 最可控；需额外准备测试页面 |
| **D** | 跳过鼠标键盘的精确 DOM 验证，仅验证 CDP 命令发出成功（坐标随机，不验证效果） | 快速；无法验证实际效果 |

**我的建议**：选 A（脚本内动态创建元素）

---

### 议题三：测试脚本的断言方式

**问题**：测试结果由谁来做精确断言？

| 选项 | 方式 | 优劣 |
|------|------|------|
| **A** | **脚本内自断言**：任务脚本内用 `if(...) throw` 验证条件，失败时 `success: false` | 执行侧即验证，结果清晰；脚本稍复杂 |
| **B** | **外部断言**：任务脚本只返回原始数据，由 AI（Cursor）解读 result 并判断 | 脚本简单；依赖 AI 解读准确性 |
| **C** | **混合**：P0 核心用例用 A，其他用 B | 关键用例有保障，其他用例灵活 |

**我的建议**：选 C

---

### 议题四：持久化任务（T13）测试方式

**问题**：持久化任务需要触发页面导航才能验证重注入，测试较复杂。

| 选项 | 方式 | 优劣 |
|------|------|------|
| **A** | 任务脚本内调用 `tabCreate` 创建新标签页，在新标签页上跑持久化任务，再用 `window.location.reload()` 触发 reload | 全自动化；但跨标签页逻辑复杂 |
| **B** | 持久化任务在当前页，任务脚本内通过 `window.location.href = location.href` 自触发 reload 导航 | 简单；navigation 类型为 typed，reload 类型正好匹配 |
| **C** | 跳过自动化，用例描述步骤，人工触发导航后观察 | 不受自动化限制；但无法批量执行 |

**我的建议**：选 B（脚本内通过 `location.reload()` 自触发，搭配 `reinjectOn: 'reload'`）

---

### 议题五：logError 实时上报的验证方式

**问题**：`logError` 会异步推送 `task_log` 消息，但当前 `control_send` 只等最终回包，无法捕获中间 task_log。

| 选项 | 方式 | 优劣 |
|------|------|------|
| **A** | 仅验证最终 result 中的 logs 数组含该错误条目（`task_log` 实时推送暂不验证） | 可测；实时推送部分待后续有监听机制时再测 |
| **B** | 跳过实时推送验证，仅测普通 `log()` | 简化 |
| **C** | 通过 Center 日志观察（SSH 查看容器日志），间接验证 `task_log` 是否被 Center 收到 | 可行但繁琐 |

**我的建议**：选 A

---

## 8. 验收标准

| 优先级 | 要求 |
|--------|------|
| **P0 全部通过** | T01（基础）、T02（超时）、T03（取消）100% 通过，才能继续后续 |
| **P1 80% 以上** | T04~T09、T14 中至少 80% 用例通过 |
| **P2 尽力覆盖** | T10~T13 完成主流程测试，允许个别用例因环境差异跳过 |

---

## 参考

- 代码：`autojs2/src/entrypoints/background/task/`、`cdp/`、`websocket/`
- 任务脚本 API：`autojs2/TASK_SCRIPT_README.md`
- 测试协议：Center MCP `control_send`，见 `center/mcp/README.md`
- WebSocket 消息格式：`autojs2/WIKI.md` §9
