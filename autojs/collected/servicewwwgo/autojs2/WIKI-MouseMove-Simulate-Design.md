# AutoJS2 鼠标移动轨迹模拟设计方案

> **版本**：v1.0  
> **状态**：✅ 已实现  
> **对应项目**：autojs2（Chrome 扩展，Manifest V3）  
> **关联文档**：WIKI.md（架构总览）、WIKI-AntiDetect-Design.md（反检测设计）

---

## 目录

1. [问题陈述](#1-问题陈述)
2. [当前实现分析](#2-当前实现分析)
3. [调用链全景](#3-调用链全景)
4. [设计决策：实现位置](#4-设计决策实现位置)
5. [接口设计](#5-接口设计)
6. [Background 实现：鼠标位置追踪](#6-background-实现鼠标位置追踪)
7. [Background 实现：贝塞尔轨迹算法](#7-background-实现贝塞尔轨迹算法)
8. [各文件修改清单](#8-各文件修改清单)
9. [任务脚本 API 变化](#9-任务脚本-api-变化)
10. [参数调优建议](#10-参数调优建议)
11. [反检测效果分析](#11-反检测效果分析)
12. [开放议题](#12-开放议题)

---

## 1. 问题陈述

当前 `cdp_mouse_move` 接口向 CDP 发送单条 `Input.dispatchMouseEvent(mouseMoved)` 命令，鼠标"瞬间"跳跃至目标位置。这一行为可被反自动化系统轻易检测：

```javascript
// 反自动化探针：监听 mousemove 事件，检查位移速度
document.addEventListener('mousemove', (e) => {
  if (Math.abs(e.movementX) > 50 || Math.abs(e.movementY) > 50) {
    // 单帧位移超过 50px → 非人类
    reportAutomation();
  }
});
```

**目标**：为 `cdp_mouse_move` 增加两种轨迹模拟模式：
- `'none'`：不模拟，直接一步到位（保留当前行为）
- `'bezier'`：三次贝塞尔曲线 + 随机抖动，模拟真实鼠标移动轨迹

---

## 2. 当前实现分析

### 2.1 类型定义（`types/cdp_interface.ts`）

```typescript
export interface MouseMoveRequest extends CdpInterfaceRequest {
    type: 'cdp_mouse_move';
    x: number;
    y: number;
    // 无其他字段
}
```

### 2.2 接口路由层（`cdp/interface.ts`）

```typescript
private async mouseMove(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
    await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
        type: 'mouseMoved',
        x: req.x,
        y: req.y,
        button: 'none',
        modifiers: 0,
    });
    return { success: true };
}
```

**问题**：单条 CDP 命令，无路径插值，无时序延迟。

### 2.3 任务脚本 Runtime API（`task/runtime.ts`）

```javascript
async function hover(e, y) {
    const p = _resolvePos(e, y);
    return _sendToBackground({ type: 'cdp_mouse_move', ...p });
}
```

**问题**：不支持传入模拟选项。

---

## 3. 调用链全景

```
┌─────────────────────────────────────────────────────────────────┐
│ 任务脚本（Page Main World）                                       │
│                                                                 │
│  await hover(element)          ← 开发者调用                      │
│       │                                                         │
│  hover(e, y, o={}) {                                            │
│    const p = _resolvePos(e, y);                                  │
│    return _sendToBackground({                                    │
│      type: 'cdp_mouse_move',                                    │
│      ...p,                                                      │
│      simulate: o.simulate ?? 'bezier',  ← 默认贝塞尔            │
│      stepDelayMs: o.stepDelayMs,                                │
│    });                                                          │
│  }                                                              │
└────────────────────────┬────────────────────────────────────────┘
                         │ postMessage（随机键名，反检测中继）
                         ▼
┌─────────────────────────────────────────────────────────────────┐
│ Content Script（Isolated World）                                 │
│   中继转发 → chrome.runtime.sendMessage → Background            │
└────────────────────────┬────────────────────────────────────────┘
                         │ chrome.runtime.onMessage
                         ▼
┌─────────────────────────────────────────────────────────────────┐
│ Background Service Worker                                        │
│                                                                 │
│  CdpInterface.handle()                                          │
│    → case 'cdp_mouse_move': mouseMove(tabId, req)               │
│                                                                 │
│  mouseMove(tabId, req):                                         │
│    if req.simulate === 'none':                                  │
│      → 单条 Input.dispatchMouseEvent    ← mode 1               │
│    else:  // 'bezier'                                           │
│      → 计算贝塞尔路径（N 个插值点）                               │
│      → 循环发送 Input.dispatchMouseEvent × N  ← mode 2         │
│      → 每次发送间隔 stepDelayMs（≈8ms）                          │
│      → 更新 per-tab 鼠标位置状态                                 │
└─────────────────────────────────────────────────────────────────┘
```

---

## 4. 设计决策：实现位置

### 方案对比

| 方案 | 实现位置 | 优点 | 缺点 |
|---|---|---|---|
| **A（推荐）** | Background `interface.ts` | CDP 调用集中管理；单次 relay 往返；可追踪 per-tab 鼠标位置 | 背景 Worker 中需实现 sleep（`setTimeout` Promise 包装） |
| B | Task Script（Page Context） | 靠近业务逻辑，调试方便 | 每个插值点都需一次完整 relay 往返（N × postMessage RTT），严重拖慢性能 |
| C | 新增 `cdp_mouse_move_path` 批量接口 | 接口职责清晰 | 需要 Task Script 先计算路径再传给 Background，计算和传输耦合 |

**选择方案 A**：Background `interface.ts` 中实现完整的路径插值与多次 CDP 调用。

**理由**：
1. 贝塞尔路径生成需要"起点"（当前鼠标位置），而当前鼠标位置由 Background 维护最为可靠（不依赖 Page 上下文）。
2. 所有 `Input.dispatchMouseEvent` 命令都在同一上下文连续发出，时序最准确。
3. Task Script 侧只需传入 `{simulate, stepDelayMs}`，接口简洁。

---

## 5. 接口设计

### 5.1 `types/cdp_interface.ts` — MouseMoveRequest 修改

```typescript
export interface MouseMoveRequest extends CdpInterfaceRequest {
    type: 'cdp_mouse_move';
    x: number;
    y: number;
    /**
     * 轨迹模拟模式：
     *   'none'   — 不模拟，直接移动到目标（单条 CDP 命令，当前默认行为）
     *   'bezier' — 三次贝塞尔曲线 + 随机抖动，模拟真实人类鼠标轨迹
     * 默认：'none'（接口层默认），任务脚本 hover() 默认覆盖为 'bezier'
     */
    simulate?: 'none' | 'bezier';
    /**
     * bezier 模式：每个插值步骤之间的延迟毫秒数。
     * 建议 6~12ms（60fps 帧间距约 16.6ms，鼠标事件频率略高）。
     * 默认：8ms
     */
    stepDelayMs?: number;
}
```

### 5.2 模式语义说明

| `simulate` 值 | CDP 调用次数 | 时序 | 适用场景 |
|---|---|---|---|
| `'none'` | 1 次 | 无延迟 | 不可见操作、截图前定位、调试 |
| `'bezier'` | N 次（约 20–50 步） | 每步约 8ms | 模拟人类操作，规避反检测 |

---

## 6. Background 实现：鼠标位置追踪

贝塞尔插值需要**起点坐标**（当前鼠标位置）。Background 需维护每个 Tab 的最后已知鼠标位置。

### 6.1 在 `CdpInterface` 中添加 per-tab 鼠标位置 Map

```typescript
export class CdpInterface {
    private readonly cdp: CdpExecutor;
    private taskRegistry: TaskRegistry | null = null;

    /** per-tab 最后一次鼠标位置（用于贝塞尔起点计算） */
    private readonly mousePos = new Map<number, { x: number; y: number }>();

    // ...
}
```

### 6.2 在每次鼠标操作后更新位置

```typescript
private async mouseMove(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
    const simulate = req.simulate ?? 'none';

    if (simulate === 'bezier') {
        await this.mouseMoveSimulated(tabId, req.x, req.y, req.stepDelayMs);
    } else {
        await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
            type: 'mouseMoved', x: req.x, y: req.y, button: 'none', modifiers: 0,
        });
    }
    // 无论哪种模式都更新终点位置
    this.mousePos.set(tabId, { x: req.x, y: req.y });
    return { success: true };
}
```

`mouseClick` 和 `mouseDblClick` 也应更新位置（点击时鼠标停在目标坐标）：

```typescript
private async mouseClick(tabId: number, req: CdpInterfaceRequest): Promise<CdpInterfaceResponse> {
    // ...（现有代码）
    this.mousePos.set(tabId, { x: req.x, y: req.y }); // 新增
    return { success: true };
}
```

### 6.3 初始位置处理策略

当 Tab 首次操作时 `mousePos` 中无该 Tab 记录。**推荐默认起点：视口中心**。

```typescript
private getMousePos(tabId: number): { x: number; y: number } {
    return this.mousePos.get(tabId) ?? { x: 760, y: 400 };  // 默认视口中心
}
```

> **议题**：是否需要在 `tab_create` / `tab_activate` 时重置鼠标位置？见[第 12 节](#12-开放议题)。

---

## 7. Background 实现：贝塞尔轨迹算法

### 7.1 三次贝塞尔公式

给定起点 P0、终点 P3、两个控制点 P1、P2：

```
B(t) = (1-t)³·P0 + 3(1-t)²t·P1 + 3(1-t)t²·P2 + t³·P3
     其中 t ∈ [0, 1]
```

控制点生成策略：
- P1 在 P0→P3 的 1/3 处附近，加垂直方向随机偏移
- P2 在 P0→P3 的 2/3 处附近，加垂直方向随机偏移
- 偏移量与距离成比例（距离越大，偏移越大），模拟大幅度手腕抖动

### 7.2 完整实现代码（在 `interface.ts` 中）

```typescript
/** 辅助：等待指定毫秒 */
private sleep(ms: number): Promise<void> {
    return new Promise(resolve => setTimeout(resolve, ms));
}

/** 辅助：范围内随机浮点数 */
private rand(min: number, max: number): number {
    return Math.random() * (max - min) + min;
}

/**
 * 贝塞尔模拟鼠标移动：
 * 从当前已知位置（或默认视口中心）出发，沿三次贝塞尔曲线移动到目标，
 * 每步叠加随机抖动，并通过 CDP 逐帧发送 mouseMoved 事件。
 */
private async mouseMoveSimulated(
    tabId: number,
    targetX: number,
    targetY: number,
    stepDelayMs = 8,
): Promise<void> {
    // 起点
    const start = this.getMousePos(tabId);
    const { x: x0, y: y0 } = start;
    const { x: x3, y: y3 } = { x: targetX, y: targetY };

    // 距离
    const dx = x3 - x0;
    const dy = y3 - y0;
    const dist = Math.sqrt(dx * dx + dy * dy);

    // 距离过小时直接跳跃（避免生成无意义的曲线）
    if (dist < 2) {
        await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
            type: 'mouseMoved', x: targetX, y: targetY, button: 'none', modifiers: 0,
        });
        return;
    }

    // 步数：距离越远步数越多，上下限约束防止过多/过少
    const steps = Math.max(15, Math.min(60, Math.round(dist / 8)));

    // 垂直于 P0→P3 方向的单位法向量（用于控制点偏移）
    const len = dist || 1;
    const nx = -dy / len;   // 法向量 x
    const ny = dx / len;    // 法向量 y

    // 控制点偏移量（与距离成比例，加随机性）
    const deflect1 = this.rand(-dist * 0.3, dist * 0.3);
    const deflect2 = this.rand(-dist * 0.3, dist * 0.3);

    // 控制点坐标
    const x1 = x0 + dx / 3 + nx * deflect1;
    const y1 = y0 + dy / 3 + ny * deflect1;
    const x2 = x0 + dx * 2 / 3 + nx * deflect2;
    const y2 = y0 + dy * 2 / 3 + ny * deflect2;

    // 逐步插值并发送 CDP 事件
    for (let i = 1; i <= steps; i++) {
        const t = i / steps;
        const mt = 1 - t;

        // 三次贝塞尔插值
        const bx = mt * mt * mt * x0 + 3 * mt * mt * t * x1 + 3 * mt * t * t * x2 + t * t * t * x3;
        const by = mt * mt * mt * y0 + 3 * mt * mt * t * y1 + 3 * mt * t * t * y2 + t * t * t * y3;

        // 随机抖动（最后一步不抖动，确保精确到达目标）
        const jitterX = i < steps ? this.rand(-1.5, 1.5) : 0;
        const jitterY = i < steps ? this.rand(-1.5, 1.5) : 0;

        const finalX = Math.round(bx + jitterX);
        const finalY = Math.round(by + jitterY);

        await this.cdp.sendCommand(tabId, 'Input.dispatchMouseEvent', {
            type: 'mouseMoved',
            x: finalX,
            y: finalY,
            button: 'none',
            modifiers: 0,
        });

        // 步间延迟（最后一步不需要等待）
        if (i < steps) {
            await this.sleep(stepDelayMs);
        }
    }
}
```

### 7.3 算法特征参数

| 参数 | 值 | 说明 |
|---|---|---|
| 最小步数 | 15 步 | 即使短距离也有足够多的中间帧 |
| 最大步数 | 60 步 | 防止超长路径发送过多 CDP 命令 |
| 步数基准 | `distance / 8` 像素/步 | 8px 一步 |
| 控制点偏移 | `rand(-0.3d, +0.3d)` | d = 总距离，偏移最大 ±30% |
| 抖动量 | `rand(-1.5, +1.5)` px | 每步 ±1.5px 随机噪声 |
| 最终步无抖动 | ✅ | 确保精确到达目标坐标 |
| 默认步间延迟 | 8ms | 约 125fps，人类鼠标事件频率 |

### 7.4 时序分析

以 200px 的移动距离为例：
- 步数 = max(15, min(60, 200/8)) = 25 步
- 总耗时 ≈ 25 × 8ms = **200ms**（符合人类鼠标移动速度）

以 800px 长距离移动为例：
- 步数 = max(15, min(60, 800/8)) = 60 步
- 总耗时 ≈ 60 × 8ms = **480ms**（约 0.5 秒）

> 人类鼠标平均移动速度约 200–600ms 完成 100–1000px 的移动，上述参数在合理范围内。

---

## 8. 各文件修改清单

### 8.1 `src/types/cdp_interface.ts`

**改动**：`MouseMoveRequest` 接口新增两个可选字段。

```diff
 export interface MouseMoveRequest extends CdpInterfaceRequest {
     type: 'cdp_mouse_move';
     x: number;
     y: number;
+    simulate?: 'none' | 'bezier';
+    stepDelayMs?: number;
 }
```

### 8.2 `src/entrypoints/background/cdp/interface.ts`

**改动**：
1. `CdpInterface` 类新增 `mousePos: Map<number, {x,y}>`
2. 新增私有方法 `getMousePos(tabId)`、`sleep(ms)`、`rand(min, max)`、`mouseMoveSimulated(tabId, x, y, stepDelayMs)`
3. `mouseMove()` 分支处理两种模式，并在末尾更新 `mousePos`
4. `mouseClick()` 和 `mouseDblClick()` 末尾更新 `mousePos`

**不改动**：`handle()` 的 switch 路由不变，`case 'cdp_mouse_move'` 仍指向 `mouseMove()`。

### 8.3 `src/entrypoints/background/task/runtime.ts`

**改动**：`hover()` 函数签名扩展为支持 options 参数，并默认使用 `'bezier'` 模式。

```diff
-`async function hover(e,y){const p=${n.rp}(e,y);return ${n.stb}({type:'cdp_mouse_move',...p})}`,
+`async function hover(e,y,o={}){const p=${n.rp}(e,y);return ${n.stb}({type:'cdp_mouse_move',...p,simulate:o.simulate??'bezier',stepDelayMs:o.stepDelayMs})}`,
```

> **注意**：`hover()` 层默认 `'bezier'`，但 `MouseMoveRequest` 接口层默认 `'none'`，两者不冲突——直接从 Background 内部调用（如将来可能的 click-before-move 逻辑）走 `'none'`，任务脚本调用 `hover()` 走 `'bezier'`。

### 8.4 `src/types/cdp_interface.ts`（无需改动 WIKI 对应章节）

`CdpInterfaceRequest` 基类有 `[key: string]: any` 索引签名，理论上无需修改类型定义也能运行，但**显式声明** `simulate` 和 `stepDelayMs` 字段有助于：
- TypeScript 类型检查
- IDE 自动补全
- 文档可读性

---

## 9. 任务脚本 API 变化

### 9.1 `hover()` 新签名

```typescript
// 旧签名（隐式）
async function hover(elementOrX: Element | number, y?: number): Promise<void>

// 新签名
async function hover(
    elementOrX: Element | number,
    y?: number,
    options?: {
        simulate?: 'none' | 'bezier';   // 默认 'bezier'
        stepDelayMs?: number;            // 默认 8ms
    }
): Promise<void>
```

### 9.2 使用示例

```javascript
// 1. 默认用法（贝塞尔模拟，8ms 步间隔）
await hover(document.querySelector('button'));

// 2. 传入坐标（贝塞尔模拟）
await hover(500, 300);

// 3. 不模拟（直接跳跃，兼容旧行为）
await hover(element, undefined, { simulate: 'none' });

// 4. 贝塞尔 + 自定义步间延迟（更慢，更像人类）
await hover(element, undefined, { simulate: 'bezier', stepDelayMs: 12 });

// 5. 组合：先 hover 再 click（click 前的 hover 默认贝塞尔）
await hover(submitBtn);
await sleep(100 + Math.random() * 200);
await click(submitBtn);
```

### 9.3 `facebook.js` 中的 `humanClick` 更新建议

现有 `facebook.js` 中的 `humanClick` 使用 `hover` + `click`：

```javascript
async function humanClick(el) {
    await hover(el);   // 现在默认走贝塞尔，无需额外改动
    await sleep(80 + Math.random() * 120);
    await click(el);
}
```

**不需要修改 `facebook.js`**：`hover()` 默认参数变为贝塞尔后，`humanClick` 自动获得轨迹模拟能力。

---

## 10. 参数调优建议

### 10.1 步间延迟 `stepDelayMs`

| 场景 | 建议值 | 说明 |
|---|---|---|
| 通用人机模拟 | 8ms | 约 125fps，接近浏览器 `pointermove` 事件频率上限 |
| 慢速拟人 | 12–16ms | 更接近 60fps 屏幕刷新率下的人类鼠标速度 |
| 快速（性能优先） | 4–6ms | 减少总耗时，但人性化程度略低 |

### 10.2 控制点偏移系数

当前 `±0.3d`（d 为路径长度）是中等弯曲程度。调整建议：
- `±0.1d`：近直线，适合短距离精确移动
- `±0.3d`（默认）：中等弯曲，通用场景
- `±0.5d`：大幅弯曲，有时过于夸张

### 10.3 抖动量 `jitterX/Y`

`±1.5px` 对于 1080p 屏幕是合理值。若目标点精度要求高（如精确点击 1px 按钮），建议在最后 20% 的步骤中线性减小抖动量：

```typescript
// 最后 20% 步骤线性减小抖动（让鼠标"瞄准"阶段更稳定）
const jitterScale = i / steps < 0.8 ? 1.0 : (1.0 - (i / steps - 0.8) / 0.2);
const jitterX = i < steps ? this.rand(-1.5, 1.5) * jitterScale : 0;
```

---

## 11. 反检测效果分析

### 11.1 覆盖的检测手段

| 检测手段 | 改造前 | 改造后 |
|---|---|---|
| `mousemove` 事件 `movementX/Y` 过大 | ❌ 单帧可达数百 px | ✅ 每步 ≤ 15px（200px/15步） |
| `mousemove` 事件频率异常（过少） | ❌ 仅 1 个事件 | ✅ 15–60 个事件，约 100Hz |
| 鼠标轨迹分析（直线检测） | ❌ 起点→终点直线 | ✅ 贝塞尔曲线，有弯曲和抖动 |
| 移动速度分析（像素/秒） | ❌ 无限大 | ✅ 约 1000–2000 px/s（人类合理范围） |
| 鼠标静止后突然位移 | ❌ 常见 | ✅ 仍可能发生，但路径本身更真实 |

### 11.2 未覆盖的检测手段（需配合其他措施）

- **指纹级鼠标速度曲线分析**：高级反自动化可建立用户鼠标速度分布模型并比对。本方案仅提供基础模拟。
- **鼠标加速度曲线**：真实人类鼠标有先加速后减速的特性（Fitts' Law）。本方案贝塞尔曲线天然具备此特性（曲线两端 t→0 和 t→1 处变化缓慢），但可进一步强化。

### 11.3 与 WIKI-AntiDetect-Design.md 的关系

本设计是 AntiDetect 设计的补充——AntiDetect 聚焦于**代码注入层**的隐匿，本文聚焦于**操作行为层**的拟人化。两者互补，应同时部署。

---

## 12. 开放议题

### 议题 #1：Tab 切换时是否重置鼠标位置？

**背景**：用户切换 Tab（`tab_activate`）或新建 Tab 后，浏览器实际的 CDP 鼠标位置会重置（或保留上一次位置，取决于 Chrome 实现）。如果 Background 的 `mousePos` 未同步重置，下一次移动的"起点"是错误的，导致贝塞尔路径计算偏差。

**方案 A**：切换/新建 Tab 时，将该 Tab 的 `mousePos` 重置为视口中心（760, 400）。
**方案 B**：不重置，允许跨 Tab 会话继承位置（简单但可能不准确）。
**方案 C**：增加一次 `Input.dispatchMouseEvent(mouseMoved)` 到默认位置以同步状态，再开始贝塞尔路径。

> **建议**：选择方案B，不重置

---

### 议题 #2：`click()` 之前是否自动触发贝塞尔移动？

**背景**：`click(x, y)` 目前直接发送 `mousePressed` + `mouseReleased`，不经过 `hover()`。真实用户点击前必然有鼠标移动到目标的过程。

**方案 A**：`click()` 前自动触发 `mouseMoveSimulated()`（即 `click = hover + press + release`）。
**方案 B**：保持分离，由任务脚本开发者手动 `hover(el)` + `click(el)`。
**方案 C**：`click()` 新增 `preMoveSimulate?: boolean` 选项，默认 `true`。

> **当前 `facebook.js` 的 `humanClick` 已经是 `hover + click` 模式，方案 B 兼容现有代码。**  
> 选择方案B

---

### 议题 #3：贝塞尔参数是否开放给任务脚本配置？

当前设计中，步数由 `distance/8` 自动计算，控制点偏移固定为 `±0.3d`。是否需要在 `hover(el, y, options)` 中暴露更多参数（如 `curvature`、`jitter`、`minSteps`、`maxSteps`）？

> **建议**：不要开放参数

---

## 修订历史

| 版本 | 日期 | 变更说明 |
|---|---|---|
| v0.1-draft | 2026-03-25 | 初稿，包含完整设计方案和 3 个开放议题 |
| v1.0 | 2026-03-25 | 按设计定稿实现；开放议题 #1 采用方案 A（Tab 切换/创建/关闭时清除 mousePos），#2 采用方案 B（保持 hover+click 分离），#3 暂不开放贝塞尔参数 |
