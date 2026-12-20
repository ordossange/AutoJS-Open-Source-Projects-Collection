# 任务：修复全页截图——viewport 灰色背景问题

## 问题背景

### 已完成的工作（第一阶段）

之前已为 `screenshot()` 新增了 `captureBeyondViewport: true` + `clip` 参数支持，目的是截取超出视口的完整页面。

**任务脚本调用方式：**
```javascript
const w = document.documentElement.scrollWidth;
const h = document.documentElement.scrollHeight;
const img = await screenshot({
    format: 'jpeg', quality: 80,
    captureBeyondViewport: true,
    clip: { x: 0, y: 0, width: w, height: h },
});
```

### 实测结果：仍然有问题

实测节点 58766（Bit Browser 后台运行）截图结果：`2560×1687`，但**页面内容只占图片顶部一小块，下方约 70% 是灰色空白**。

截图示意：
```
┌──────────────────────────────────┐
│  ← 实际页面内容（约 500px 高）    │
│  Meta 登录页面内容可见             │
├──────────────────────────────────┤
│                                  │
│    灰色空白（约 1187px 高）        │
│                                  │
└──────────────────────────────────┘
```

---

## 根本原因分析

**`captureBeyondViewport: true` 并不能强制 Chrome 渲染视口外的内容。**

Chrome 的渲染机制：
- GPU 合成层（composited layer）只覆盖**当前视口范围**
- 视口外的 DOM 元素虽存在，但未被 GPU 绘制
- `captureBeyondViewport: true` 只是扩大了"截图画布"尺寸，但视口外的区域没有实际渲染内容，因此填充为 Chrome 默认的**灰色背景**

Bit Browser 后台运行时视口通常只有 400–600px 高，而 `scrollHeight` 因 CSS 最小高度等原因可达 1500–2500px，导致截图大部分是灰色。

**这正是 Puppeteer / Playwright 等框架实现全页截图时采用先调整视口、再截图的原因。**

---

## 解决方案（方案 A：调整视口尺寸）

### 原理

在截图前，用 CDP `Emulation.setDeviceMetricsOverride` 将视口高度设置为整页高度，强制 Chrome 渲染全部页面内容，再正常截图，最后恢复原始视口。

### 流程

```
setDeviceMetricsOverride(w, h)   ← 扩大视口 = 全页尺寸
        ↓
等待重绘（~500ms）
        ↓
Page.captureScreenshot()          ← 正常截图，此时视口即全页
        ↓
clearDeviceMetricsOverride()      ← 恢复原始视口
```

---

## 需要修改的文件

| 文件 | 改动类型 |
|------|---------|
| `src/types/cdp_interface.ts` | 新增 `SetViewportRequest` / `ClearViewportRequest` 类型定义；补全 `ScreenshotRequest` 缺失字段 |
| `src/entrypoints/background/cdp/interface.ts` | 在 `handle()` 路由中新增 `cdp_set_viewport` / `cdp_clear_viewport` 两个 case；新增对应私有方法 |
| `src/entrypoints/background/task/runtime.ts` | 在注入的 Runtime API 中新增 `setViewport()` / `clearViewport()` 两个函数 |
| `WIKI.md` | 更新截图章节，新增 `cdp_set_viewport` / `cdp_clear_viewport` 说明 |
| `TASK_SCRIPT_README.md` | 更新全页截图示例，改用新的正确方式 |

---

## 详细改动

### ① `src/types/cdp_interface.ts`

**新增 viewport 相关类型（追加到文件末尾）：**

```typescript
// ──────────────────────────────────────────────
// Viewport 控制接口类型
// ──────────────────────────────────────────────

export interface SetViewportRequest extends CdpInterfaceRequest {
    type: 'cdp_set_viewport';
    width: number;
    height: number;
    deviceScaleFactor?: number;  // 默认 1
    mobile?: boolean;            // 默认 false
}

export interface ClearViewportRequest extends CdpInterfaceRequest {
    type: 'cdp_clear_viewport';
}
```

**同时补全 `ScreenshotRequest` 缺失字段（已实现但类型未更新）：**

```typescript
// 将现有的 ScreenshotRequest 替换为：
export interface ScreenshotRequest extends CdpInterfaceRequest {
    type: 'cdp_screenshot';
    format?: 'png' | 'jpeg';
    quality?: number;
    captureBeyondViewport?: boolean;
    clip?: { x: number; y: number; width: number; height: number; scale?: number };
}
```

---

### ② `src/entrypoints/background/cdp/interface.ts`

**a) 在 `handle()` 的 switch 中新增两个 case（紧邻截图 case 之后）：**

```typescript
// ── 截图 ──────────────────────────────────────
case 'cdp_screenshot':
    return await this.screenshot(tabId, request);
case 'cdp_screenshot_rect':
    return await this.screenshotRect(tabId, request);

// ── Viewport 控制 ────────────────────────────（新增）
case 'cdp_set_viewport':
    return await this.setViewport(tabId, request);
case 'cdp_clear_viewport':
    return await this.clearViewport(tabId);
```

**b) 新增两个私有方法（追加到 screenshot 相关方法之后）：**

```typescript
// ─── Viewport 控制 ───────────────────────────────────────────────────

/**
 * 设置视口尺寸（截全页前调用，强制 Chrome 渲染完整页面）
 * 对应 CDP: Emulation.setDeviceMetricsOverride
 */
private async setViewport(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
    await this.cdp.sendCommand(tabId, 'Emulation.setDeviceMetricsOverride', {
        width: req.width as number,
        height: req.height as number,
        deviceScaleFactor: (req.deviceScaleFactor as number) ?? 1,
        mobile: (req.mobile as boolean) ?? false,
    });
    return { success: true };
}

/**
 * 恢复默认视口（截图完成后调用）
 * 对应 CDP: Emulation.clearDeviceMetricsOverride
 */
private async clearViewport(tabId: number): Promise<CdpInterfaceResponse> {
    await this.cdp.sendCommand(tabId, 'Emulation.clearDeviceMetricsOverride', {});
    return { success: true };
}
```

---

### ③ `src/entrypoints/background/task/runtime.ts`

在注入函数列表中追加 `setViewport` 和 `clearViewport`（与现有 `screenshot` 函数同位置）：

```typescript
// 截图 API（已有）
`async function screenshot(o={}){return ${n.stb}({type:'cdp_screenshot',...o})}`,
`async function screenshotElement(el,o={}){...}`,

// Viewport 控制 API（新增）
`async function setViewport(w,h,o={}){return ${n.stb}({type:'cdp_set_viewport',width:w,height:h,...o})}`,
`async function clearViewport(){return ${n.stb}({type:'cdp_clear_viewport'})}`,
```

---

### ④ `WIKI.md` — 更新截图章节

在截图相关的消息类型表格中新增两行：

```
| `cdp_set_viewport`   | `Emulation.setDeviceMetricsOverride` | 设置视口尺寸（全页截图前调用） |
| `cdp_clear_viewport` | `Emulation.clearDeviceMetricsOverride` | 恢复默认视口               |
```

在 Runtime API 函数表格中新增：

```
async function setViewport(width, height, options?)   // 设置视口，options 可含 deviceScaleFactor
async function clearViewport()                        // 恢复默认视口
```

---

### ⑤ `TASK_SCRIPT_README.md` — 更新全页截图示例

将现有的（有问题的）示例替换为正确方式：

```javascript
// ✅ 正确：全页截图（调整视口后截图，无灰色背景）
const w = document.documentElement.scrollWidth;
const h = document.documentElement.scrollHeight;

await setViewport(w, h);                           // 1. 扩大视口 = 全页尺寸
await new Promise(r => setTimeout(r, 500));        // 2. 等待重绘
const img = await screenshot({ format: 'jpeg', quality: 80 });  // 3. 截图
await clearViewport();                             // 4. 恢复视口

return img;
```

```javascript
// ❌ 错误（已废弃）：captureBeyondViewport 方式
// 此方式视口外内容未渲染，截图下方会有灰色空白
const img = await screenshot({
    captureBeyondViewport: true,
    clip: { x: 0, y: 0, width: w, height: h },
});
```

---

## 兼容性要求

- 新增指令为可选调用，不影响现有 `screenshot()` 行为
- `clearViewport()` 使用后浏览器恢复到原始状态，不影响后续操作
- `captureBeyondViewport` 参数可保留在类型定义中（已实现），但文档中标注为"已知存在灰色背景问题，推荐改用 setViewport 方式"

---

## 验证方式

修改并重新打包插件后，在 Bit Browser 后台节点上运行以下脚本，截图应为完整页面内容，**无灰色背景**：

```javascript
// 测试脚本
const w = document.documentElement.scrollWidth;
const h = document.documentElement.scrollHeight;
await setViewport(w, h);
await new Promise(r => setTimeout(r, 500));
const img = await screenshot({ format: 'jpeg', quality: 80 });
await clearViewport();
return { img, w, h, url: location.href };
```

预期：返回图片尺寸 = `w × h`，全部为页面渲染内容，无灰色区域。
