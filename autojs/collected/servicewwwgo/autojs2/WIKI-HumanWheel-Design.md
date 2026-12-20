# AutoJS2 拟人滚轮输入（Human Wheel）设计方案

> **版本**：v1.2  
> **状态**：✅ **已定稿且已实现**（实现以本文为准；与主文档冲突时以主文档版本与修订历史为准）  
> **对应项目**：`d:\source\autoweb\autojs2`（Chrome 扩展，Manifest V3）  
> **关联文档**：[WIKI.md](./WIKI.md)（架构总览）、[WIKI-MouseMove-Simulate-Design.md](./WIKI-MouseMove-Simulate-Design.md)（鼠标轨迹模拟）、[WIKI-AntiDetect-Design.md](./WIKI-AntiDetect-Design.md)（反检测）

---

## 摘要

真实用户通过滚轮滚动页面时，浏览器输入层会收到**多次离散的滚轮事件**。若自动化仅用少数几次大增量 CDP 调用或一次性改变 `scrollTop`，则与真人统计特征不一致，且可能绕过依赖事件次数的页面逻辑。

**已定结论**：采用 **方案 B**——在 Background 实现底层 **多段 `Input.dispatchMouseEvent`（`type: mouseWheel`）序列**（单次 RPC 内聚合成环），并在 **`runtime.ts` 暴露 `humanWheel` 及组合封装**（含「滚到元素」类辅助逻辑）；**不采用方案 C**（瞬时 `scrollIntoView` / `scrollIntoViewIfNeeded` 与拟人滚轮混合）作为默认或 v1 范围。**竖向滚动优先**；横向滚轮、iframe 内坐标与 shadow 特殊处理列为**二期**。

**说明**：历史上曾误用不存在的 CDP 名 `Input.dispatchMouseWheelEvent`；Chrome 扩展 `debugger` 所用协议与 [Input 域](https://chromedevtools.github.io/devtools-protocol/tot/Input/) 一致，**滚轮须通过** `Input.dispatchMouseEvent` **且** `type` 为 **`mouseWheel`**（附 `deltaX`/`deltaY`），否则会 JSON-RPC **-32601**。

**关键词**：AutoJS2；Chrome DevTools Protocol；`Input.dispatchMouseEvent`（mouseWheel）；任务脚本；反检测；滚动链；嵌套滚动

---

## 1. 问题陈述与需求来源

### 1.1 业务目标

在浏览器扩展侧新增能力，用于**模拟人类操作滚轮**时的输入特征，并通过 **Runtime API** 暴露给**任务脚本**。覆盖两类场景：

1. **按距离滚动**：在指定视口坐标上，产生与「总共滚动若干像素」等效的效果，且**事件次数与密度接近真人**。
2. **滚动至某一元素可见**：目标可能不在视口内或位于**多层可滚动祖先**内；结合 Main World 内几何计算与滚轮注入，使目标最终可见。

### 1.2 核心约束（冻结）

| 编号 | 约束                                                                                                                                                                                                    |
| ---- | ------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| R-1  | **事件次数对齐**：模拟侧产生**可比数量级**的离散滚轮事件（小增量、多步、步间随机间隔），**禁止**用极少数次超大 `delta` 替代整段滚动。                                                                   |
| R-2  | **输入路径**：通过 CDP **`Input.dispatchMouseEvent`**（**`type: mouseWheel`**，及必要的 **`type: mouseMoved`** 用于 `hover`）注入，不在页面内 `dispatchEvent(new WheelEvent(...))` 作为拟人滚轮主路径。 |
| R-3  | **光标与命中**：滚轮作用于**光标下**的滚动目标；需先 **`hover`（贝塞尔）** 将光标置于目标滚动区域上方。                                                                                                 |
| R-4  | **几何与输入分层**：滚动链分析、可见性判断、外层/内层滚动顺序在 **Main World（任务脚本）** 完成；Background 只做**参数化、可重复的「在 (x,y) 上发 N 次 wheel 序列」**。                                 |

### 1.3 非目标（v1）

- 与固定硬件 DPI 逐比特一致。
- 触控板惯性（momentum）完整仿真。
- **横向** `deltaX` 拟人序列（二期）。
- **iframe 内**独立视口坐标与跨 frame 滚动策略（二期）。
- **方案 C**（先瞬时对齐再 wheel 微调）：**不纳入 v1**，不与默认「拟人滚轮」叙事混用。

---

## 2. 与现有机制的关系

### 2.1 `DOM.scrollIntoViewIfNeeded`（CDP）

瞬时滚入可视区，**不产生**多段滚轮事件，**不满足 R-1**。**v1 拟人滚轮路径不采用**与本能力混用；若将来单独需要「尽快可见」，仍可使用页面 `scrollIntoView` 或独立 CDP，**不在本文 Human Wheel API 内默认组合**。

### 2.2 `Element.scrollIntoView(options)`（页面脚本）

脚本驱动布局，非滚轮事件序列；与拟人滚轮互补。任务脚本可在**不涉及「拟人滚轮」语义**时自行调用。

### 2.3 当前代码库事实

- 已实现 **`Input.dispatchMouseEvent`**（`mouseMoved` / `mousePressed` / `mouseReleased` 等，含贝塞尔 `hover`）。
- 拟人滚轮在 **`cdp/interface.ts`** 的 `mouseWheelSequence` 内实现为 **多次** **`Input.dispatchMouseEvent`（`type: mouseWheel`，`deltaX`/`deltaY`）**，由 `cdp_mouse_wheel_sequence` 路由；**不存在**对 `Input.dispatchMouseWheelEvent` 的调用（该名称不在扩展所用 CDP Input 域中）。

---

## 3. 架构契合点

```
任务脚本 (Main World)
    │ humanWheel / scrollIntoViewByHumanWheel / …
    │ window.postMessage（中继键名会话级随机，见主文档 §8）
    ▼
Content Script（中继）
    ▼
Background：CdpInterface.handle(type: 'cdp_mouse_wheel_sequence', …)
    ▼
CdpExecutor.sendCommand(tabId, 'Input.dispatchMouseEvent', { type: 'mouseWheel', … })  × N
```

- **单次 RPC、多次 CDP**：一段拟人序列在 **Background 内一次 `handle` 调用中循环完成**（对齐 `mouseMoveSimulated`），避免逐步往返 CS↔BG。
- **超时**：长序列占用任务总时长（主文档 §7）；实现时应支持在序列内可配置最大时长或分段返回，避免静默超时。

---

## 4. 已定方案（方案 B）

### 4.1 能力拆分

| 层级                        | 内容                                                                                                                                                                                                       |
| --------------------------- | ---------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| **底层（对应原方案 A）**    | CDP 消息类型例如 `cdp_mouse_wheel_sequence`：视口坐标 `(x,y)`、目标总 **`deltaY`（竖向）**、步间延迟区间、每步增量随机策略等；Background **内循环** `Input.dispatchMouseEvent`（`mouseWheel`），满足 R-1。 |
| **Runtime**                 | `humanWheel(options)`：封装上述 CDP 调用；**不提供**用户覆盖 **`steps`**（步数由实现按 §4.2 推导，保证拟人统计稳定）。                                                                                     |
| **Runtime 组合**            | `humanWheelAtElement(el, options)`：脚本内计算 hover 目标与大致增量，内部 `hover` + `humanWheel`。                                                                                                         |
| **Runtime 组合（可选 v1）** | `scrollIntoViewByHumanWheel(el, options)`：脚本内 `while` + `getBoundingClientRect` + 分步 `humanWheel`，带超时与最大步数防护。                                                                            |

**方案 A** 作为 B 的**子能力**保留在接口层（单一 CDP type），**不**单独作为对外唯一入口。

**方案 C**：**不采用**（用户决策）。

### 4.2 事件计数与步长（实现基准，用户不可覆盖 `steps`）

目标：在**不暴露 `steps`** 的前提下，使 **`mouseWheel` 类 CDP 调用**的**次数**随总滚动量递增，且每步增量呈**小随机**，避免「单次巨型 delta」。

**建议实现约束（供编码阶段遵循）**：

1. **步数 `N`**：由 `|deltaY|` 推导，例如  
   `N = clamp(round(|deltaY| / D_ref), N_min, N_max)`，  
   其中 `D_ref` 取与常见「单格滚轮」等效的竖向像素量级（实现时在 Chromium 下用真实页面标定，典型区间约 **80～120 CSS 像素/事件** 量级，以实测为准），`N_min ≥ 3`（极短距离仍多分步），`N_max` 防止极端参数打爆 CDP（如 **200** 上限，可配置常量）。
2. **每步增量**：将总 `deltaY` 拆分为 `N` 份，每份在 **±20%～±35%** 随机抖动，**最后一步修正残差**，保证总和等于目标。
3. **步间延迟**：每步之间 `await sleep(rand(ms_lo, ms_hi))`，建议 **8～24 ms** 量级（与 `hover` 步间同阶），可轻微抖动。
4. **不提供**对外 **`steps`** 参数；若未来需调试，仅允许 **DEBUG / 开发构建** 日志输出内部 `N`，不写入稳定 API。

### 4.3 横向、iframe（二期）

| 项目       | v1                                            | 二期                        |
| ---------- | --------------------------------------------- | --------------------------- |
| `deltaX`   | 不支持（或固定为 0）                          | 与 `deltaY` 对称的序列策略  |
| 坐标系     | **仅顶层文档视口** `(x,y)`                    | iframe 内坐标与 target 选择 |
| Shadow DOM | 与 Main World 脚本能拿到的 `Element` 一致即可 | 深度穿透策略单独说明        |

---

## 5. 实现后可能影响的代码路径

| 层级            | 路径                                          | 说明                                                            |
| --------------- | --------------------------------------------- | --------------------------------------------------------------- |
| 类型            | `src/types/cdp_interface.ts`                  | `cdp_mouse_wheel_sequence` 等请求类型                           |
| 路由            | `src/entrypoints/background/cdp/interface.ts` | `handle()` 分支；私有方法内循环 wheel；复用 `mousePos`、`sleep` |
| 执行器          | `src/entrypoints/background/cdp/executor.ts`  | 通常不变                                                        |
| Runtime         | `src/entrypoints/background/task/runtime.ts`  | `humanWheel`、组合 API                                          |
| Background 入口 | `src/entrypoints/background.ts`               | 视 CDP 白名单而定                                               |
| 中继            | Content Script                                | 新 `type` 原样转发                                              |
| 主文档          | `WIKI.md` §5、§6、§8                          | 接口与消息表同步                                                |
| 远端            | `control2` 任务脚本                           | 调用示例与迁移说明                                              |

**非代码**：长序列时控制 `logInfo` 频率，避免每步上报。

---

## 6. 已定决策汇总

| 序号 | 决策项            | 结论                                                                |
| ---- | ----------------- | ------------------------------------------------------------------- |
| D-1  | 总方案            | **方案 B**（底层序列 + Runtime 封装）                               |
| D-2  | 方案 C            | **不使用**                                                          |
| D-3  | `steps`           | **用户不可覆盖**；内部按 §4.2 推导                                  |
| D-4  | 事件标定          | §4.2 默认曲线 + 实现期 Chromium 实测校准 `D_ref`                    |
| D-5  | 横向滚动          | **二期**                                                            |
| D-6  | iframe / 跨 frame | **二期**；v1 **仅主文档视口坐标**                                   |
| D-7  | 默认路径          | **不混合**瞬时 `scrollIntoView`/`scrollIntoViewIfNeeded` 与拟人滚轮 |

---

## 7. 参考文献与内部文档

1. Chrome DevTools Protocol — Input domain（`Input.dispatchMouseEvent`，含 `mouseWheel`）。
2. [WIKI.md](./WIKI.md) — AutoJS2 架构、Runtime API、消息路由。
3. [WIKI-MouseMove-Simulate-Design.md](./WIKI-MouseMove-Simulate-Design.md) — 贝塞尔鼠标与 Background 内多帧发送模式。
4. [WIKI-AntiDetect-Design.md](./WIKI-AntiDetect-Design.md) — CDP 注入路径与检测面讨论。

---

## 8. 修订历史

| 版本       | 日期       | 说明                                                                                                                                                                          |
| ---------- | ---------- | ----------------------------------------------------------------------------------------------------------------------------------------------------------------------------- |
| v0.1-draft | 2026-04-05 | 初稿：需求、方案 A/B/C、影响面                                                                                                                                                |
| v1.0       | 2026-04-05 | **定稿**：方案 B；§4.2 事件计数基准；不采用 C；横向/iframe 二期；无 `steps` 覆盖；v1 坐标范围                                                                                 |
| v1.1       | 2026-04-05 | **实现**：`cdp_mouse_wheel_sequence`（`interface.ts`）、`humanWheel` / `humanWheelAtElement` / `scrollIntoViewByHumanWheel`（`runtime.ts`）；类型 `MouseWheelSequenceRequest` |
| v1.2       | 2026-04-06 | **勘误**：底层由不存在的 `Input.dispatchMouseWheelEvent` 改为 **`Input.dispatchMouseEvent`（`type: mouseWheel`）**；全文与 `interface.ts` 对齐，避免 -32601。                 |

---

**文档结束**
