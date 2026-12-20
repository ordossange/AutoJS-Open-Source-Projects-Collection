# 测试计划

## 1. 测试框架

| 工具 | 用途 |
|------|------|
| Vitest | 测试运行器（Next.js 生态推荐） |
| Zod | 数据结构校验（运行时 schema + TS 类型推导） |
| @testing-library/react | 组件测试（后续阶段） |

## 2. 核心业务逻辑梳理

### 2.1 导出流程 (dataExporter.ts)

```
FlowNode[] + FlowEdge[] + ProjectData
        ↓ exportToGameConfig(options?)
    GameConfig JSON（AutoJS 引擎格式）
        ↓ exportToCanvasData()
    CanvasExportData JSON（画布布局格式）
```

**关键逻辑**：
- State 节点 → `states[]`，提取 `name`, `desc`, `isTerminal`, `entryChecks`
- Transition 节点 → 归入源 State 的 `transitions[]`
- 边 → 确定 `nextState`（target 是 State 时）
- 边 → 确定 Transition 归属（source 是 State 时）
- `locked`, `position`, `measured` 等运行时字段不导出

#### 2.1.1 多模式导出（PRD: 导出对话框）

**需求**：用户点击"导出"按钮时，通过 Split Button 下拉菜单选择导出模式：

| 模式 | 说明 | 包含内容 |
|------|------|---------|
| 全量导出 | 默认行为，完整导出 | config.json + config.canvas.json + refImages/ + templates/ |
| 配置文件导出 | 最小化导出，减小体积 | config.json + config.canvas.json + templates/（不含 refImages/） |

**实现**：
- `collectImageFiles(nodes, options?)` — `excludeRefImages: true` 时跳过 state `refImages` 收集，仍收集 templates
- `exportToGameConfig(project, nodes, edges, options?)` — `excludeRefImages: true` 时返回的 GameConfig 不含 `refImages` 字段
- API route `GET /api/projects/[id]/export?excludeRefImages=true` — 读取查询参数控制行为
- `ExportMenu` 组件 — Split Button（主按钮全量导出，下拉菜单两种选项）

**数据流**：
```
用户点击"配置文件导出"
  → fetch(`/api/projects/${projectId}/export?excludeRefImages=true`)
  → collectImageFiles(nodes, { excludeRefImages: true })
    → 跳过 state.refImages 收集
    → 仍然收集 entryChecks 和 checks 中的 image templates
  → exportToGameConfig(..., { excludeRefImages: true })
    → GameConfig 不含 refImages 字段
  → ZIP 只包含: config.json, config.canvas.json, templates/
```

### 2.2 导入流程 (jsonImporter.ts)

```
JSON string
    ↓ 判断格式（version + nodes 字段）
    ├── importFromCanvasJson() → 直接解析为 FlowNode[]
    └── importFromGameConfig() → 重建节点 + 自动布局
```

**关键逻辑**：
- GameConfig → 为每个 State 创建节点，为每个 Transition 创建节点 + 边
- CanvasJson → 直接映射，需要校验 type 合法性
- 导入后 `markDirty()` 标记需要保存

### 2.3 Store 编辑操作 (editorStore.ts)

```
操作类型：
├── 节点：addNode, updateNodeData, deleteNode
├── 过渡：addTransitionNode, updateTransitionNodeData
├── 分组：groupNodes, ungroupNodes
├── 锁定：lockNodes, unlockNodes
├── 边：onConnect, deleteEdge
├── 检测：addEntryCheck, updateEntryCheck, removeEntryCheck
├── 操作：addAction, updateAction, removeAction
└── 状态：selectNode, markDirty, markClean
```

### 2.4 项目 CRUD (projects.ts)

```
createProject() → 创建目录 + 写入 config.json + 更新索引
readProject()   → 读取 config.json
saveProject()   → 写入 config.json + 更新索引
deleteProject() → 删除目录 + 更新索引
renameProject() → 更新名称 + 保存
```

### 2.5 数据校验 (Zod schema + validate())

**结构性校验**（Zod）：
- 导入的 JSON 是否符合 GameConfig / CanvasJson 结构
- config.json 字段完整性
- 节点数据字段完整（name 必须存在，checks/actions 为数组等）

**业务规则校验**（validate()）：
- 状态名唯一性
- 边引用完整性（不存在引用已删除节点的边）
- 同类型节点不能直连
- ERROR 状态必须存在且唯一
- IDLE 状态必须存在

## 3. 测试覆盖率目标

| 指标 | 目标 |
|------|------|
| 语句覆盖率 | ≥80% |
| 分支覆盖率 | ≥80% |
| 函数覆盖率 | ≥80% |
| 行覆盖率 | ≥80% |

### 3.1 各模块预期覆盖率

| 模块 | 预期覆盖率 | 说明 |
|------|-----------|------|
| dataExporter.ts | ~95% | 纯函数，含 excludeRefImages 选项 |
| jsonImporter.ts | ~90% | 需要 fixture 数据 |
| editorStore.ts | ~85% | Zustand store，需 mock |
| projects.ts | ~80% | 需 mock 文件系统 |
| adb.ts | ~70% | 需 mock child_process |
| schemas (Zod) | ~95% | 纯校验逻辑 |

## 4. 测试目录结构

```
__tests__/
├── unit/
│   ├── utils/
│   │   ├── dataExporter.test.ts      # 导出函数测试（含 excludeRefImages 选项）
│   │   └── jsonImporter.test.ts      # 导入函数测试
│   ├── stores/
│   │   └── editorStore.test.ts       # Store 操作测试
│   ├── lib/
│   │   ├── projects.test.ts          # 项目 CRUD 测试
│   │   └── adb.test.ts              # ADB 集成测试
│   └── schemas/
│       └── validation.test.ts        # Zod schema 校验测试
├── integration/
│   ├── export-import-roundtrip.test.ts  # 导出→导入往返测试（含 excludeRefImages 往返）
│   └── project-lifecycle.test.ts        # 项目生命周期测试
└── fixtures/
    ├── gameConfig.sample.json        # GameConfig 测试数据
    └── canvasData.sample.json        # CanvasJson 测试数据
```

## 5. 测试用例设计

### 5.1 dataExporter.test.ts

| 用例 | 目的 |
|------|------|
| 空节点导出 | 验证空图导出为合法 GameConfig |
| 单状态导出 | State → states[0] 正确映射 |
| 状态+转换导出 | Transition 归入正确 State |
| 多状态链式导出 | IDLE→A→B 链路正确 |
| self-loop 导出 | ERROR self-loop 正确处理 |
| nextState 映射 | 边的 target 正确映射为 nextState |
| locked 字段不导出 | 运行时字段被过滤 |
| CanvasData 导出 | 保留 position，过滤 measured/selected |
| **excludeRefImages: true — collectImageFiles** | 不收集 refImages，仍收集 templates |
| **excludeRefImages: false（默认）— collectImageFiles** | 同时收集 refImages 和 templates |
| **excludeRefImages: true — exportToGameConfig** | GameConfig 不含 refImages 字段 |
| **excludeRefImages: false（默认）— exportToGameConfig** | GameConfig 包含 refImages 字段 |

### 5.2 jsonImporter.test.ts

| 用例 | 目的 |
|------|------|
| GameConfig 导入 | 正确创建 State + Transition 节点 |
| CanvasJson 导入 | 直接映射节点和边 |
| 无效 JSON 处理 | 返回错误信息 |
| 缺失字段处理 | 使用默认值或报错 |
| 格式自动检测 | version 字段判断格式 |

### 5.3 editorStore.test.ts

| 用例 | 目的 |
|------|------|
| addNode | 创建节点并设置 isDirty |
| updateNodeData | 更新 state 节点数据 |
| updateTransitionNodeData | 更新 transition 节点数据 |
| updateGroupNodeData | 更新 group 节点数据 |
| deleteNode | 删除节点及关联边 |
| groupNodes | 创建分组并设置 parentId |
| ungroupNodes | 解除分组 |
| lockNodes | 设置 locked + 禁用交互 |
| unlockNodes | 恢复交互 |
| onNodesChange | select 不标记 dirty，position 标记 dirty |
| onEdgesChange | select 不标记 dirty |
| ERROR 唯一性校验 | 0 个或 2+ 个报错 |

### 5.4 projects.test.ts

| 用例 | 目的 |
|------|------|
| createProject | 创建目录 + 默认节点 |
| createProject 默认节点 | 包含 IDLE 和 ERROR |
| readProject | 正确读取 |
| saveProject | 写入 + 更新索引 |
| deleteProject | 删除目录 + 更新索引 |
| renameProject | 更新名称 |

### 5.5 validation.test.ts (Zod schema)

| 用例 | 目的 |
|------|------|
| 合法 GameConfig 通过 | 完整数据校验通过 |
| 缺失 states 字段 | 校验失败 |
| 非法 method 值 | 校验失败 |
| 缺失 name 字段 | 校验失败 |
| 合法 FlowNode 通过 | 节点数据校验 |
| 非法 type 值 | 校验失败 |
| ERROR 状态必须存在 | 业务规则校验 |
| IDLE 状态必须存在 | 业务规则校验 |
| 状态名唯一性 | 业务规则校验 |

### 5.6 integration: export-import-roundtrip.test.ts

| 用例 | 目的 |
|------|------|
| 导出→导入往返 | 导出 GameConfig 再导入，数据不丢失 |
| CanvasJson 往返 | 导出 CanvasJson 再导入，布局保留 |
| **excludeRefImages 导出→导入往返** | 配置文件导出后导入，refImages 被排除但 templates 保留，数据完整 |

### 5.7 integration: project-lifecycle.test.ts

| 用例 | 目的 |
|------|------|
| 创建→编辑→保存→读取 | 完整生命周期 |
| 创建→删除 | 项目删除后索引更新 |

### 5.8 component: ExportMenu（E2E / 手动验证）

| 用例 | 目的 |
|------|------|
| Split Button 渲染 | 主按钮"导出"和 ▼ 箭头正确显示 |
| 下拉菜单打开/关闭 | 点击 ▼ 打开，点击外部/Escape 关闭 |
| 全量导出 | 点击主按钮或菜单项触发完整导出（含 refImages） |
| 配置文件导出 | 点击菜单项触发最小化导出（不含 refImages） |
| 下载文件名正确 | 导出 ZIP 文件名与项目名一致 |

## 6. Zod Schema 设计

新增文件 `types/schemas.ts`，与现有 interface 一一对应：

```typescript
import { z } from 'zod';

// 7 种检测方法
const OcrDetectSchema = z.object({ method: z.literal('ocr'), region: z.array(z.number()), expects: z.array(z.string()), ... });
const ImageDetectSchema = z.object({ method: z.literal('image'), ... });
// ... 其余 5 种

export const DetectConfigSchema = z.discriminatedUnion('method', [
  OcrDetectSchema, ImageDetectSchema, ColorDetectSchema,
  IfDetectSchema, TimeoutDetectSchema, NothingDetectSchema, CheckPackageDetectSchema,
]);

// 9 种操作
export const GameActionSchema = z.discriminatedUnion('method', [
  ClickActionSchema, SwipeActionSchema, WaitActionSchema,
  ScreenshotActionSchema, IncWithActionSchema, SetWithActionSchema,
  DecWithActionSchema, LaunchAppActionSchema, NotifyActionSchema,
]);

// 节点数据
export const StateNodeDataSchema = z.object({
  name: z.string().min(1),
  desc: z.string(),
  isTerminal: z.boolean(),
  entryChecks: z.array(CheckConfigSchema),
  refImages: z.array(z.string()),
  locked: z.boolean().optional(),
});

// 完整项目
export const GameConfigSchema = z.object({
  desc: z.string(),
  app: z.object({ name: z.string().optional(), packageName: z.string().optional() }),
  notify: z.record(z.unknown()),
  vars: z.record(z.number()),
  states: z.array(StateSchema),
});
```

## 7. 实施顺序

1. 安装依赖：vitest, zod, @testing-library/react
2. 创建 Zod schema (`types/schemas.ts`)
3. 创建测试 fixtures
4. 编写单元测试（按模块）
5. 编写集成测试
6. 配置覆盖率报告
7. 验证 ≥80% 覆盖率

## 8. E2E 测试 (Playwright)

### 8.1 环境变量

| 变量 | 用途 | 开发环境 | E2E 测试 | 生产环境 |
|------|------|---------|---------|---------|
| `AUTOJS_PROJECTS_DIR` | 项目数据存储目录 | `./data/dev`（默认） | `./data/test`（项目内目录） | 部署时配置 |

**目录结构**：

```
项目根目录/
├── data/                  # 项目数据（已 gitignore）
│   ├── dev/               # 开发环境数据（pnpm dev）
│   ├── prod/              # 生产环境数据（pnpm start）
│   └── test/              # E2E 测试数据（pnpm test:e2e）
├── .env.development       # 开发环境变量
├── .env.test              # 测试环境变量（文档用途）
└── .env.production        # 生产环境变量
```

环境文件说明：

| 文件 | 说明 | Git 状态 |
|------|------|---------|
| `.env.example` | 环境变量模板 | ✅ 提交到 git |
| `.env.development` | 开发环境（空，使用默认 `./data/dev`） | ❌ gitignored |
| `.env.test` | 测试环境（文档用途，Playwright 不自动加载） | ❌ gitignored |
| `.env.production` | 生产环境 | ❌ gitignored |

**配置入口**：`lib/storage.ts` — `process.env.AUTOJS_PROJECTS_DIR || DEFAULT_PROJECTS_DIR`

默认值使用 `process.cwd()` + `data/dev`，在 `next dev` / `next build` / `next start` 中均稳定指向项目根目录。

### 8.2 测试数据隔离策略

E2E 测试通过 `playwright.config.ts` 的 `webServer.env` 将 `AUTOJS_PROJECTS_DIR` 设置为 `./data/test`（项目内目录），确保测试数据与开发数据 `./data/dev` **完全隔离**。

```
playwright.config.ts → webServer.env.AUTOJS_PROJECTS_DIR = ./data/test（绝对路径）
    ↓
Next.js dev server 启动时读取此环境变量
    ↓
lib/storage.ts 的 getProjectsDir() 返回 ./data/test
    ↓
所有 API 请求的文件操作都在 data/test 中进行
```

**⚠️ 重要**：运行 E2E 测试时不要同时运行 `pnpm dev`。`playwright.config.ts` 中 `reuseExistingServer: true` 会复用已运行的开发服务器，但该服务器没有设置 `AUTOJS_PROJECTS_DIR`，会导致测试数据写入真实目录。

### 8.3 清理策略（三层防护）

| 层级 | 时机 | 机制 | 目的 |
|------|------|------|------|
| 1 | 测试运行开始 | `e2e/global-setup.ts` 删除并重建 `data/test/` | 清除上次崩溃残留，确保干净起始状态 |
| 2 | 每个测试用例结束 | `test.afterEach` → `deleteProjectViaAPI()` | 测试间互不污染，每个测试独立 |
| 3 | 测试运行结束 | `e2e/global-teardown.ts` 删除 `data/test/` | 不留临时文件 |

> **为什么没有 per-spec `beforeAll` 清理？**
> Playwright 的 `fullyParallel: true` 模式下，不同 spec 文件的 `beforeAll` 会与
> 其他文件的 `beforeEach` 交错执行，导致竞态条件。`globalSetup` 在运行开始时
> 已经确保了干净状态，`afterEach` 保证测试间独立，因此不需要 `beforeAll` 清理。

**调试提示**：如需检查测试后的数据状态，临时注释掉 `e2e/global-teardown.ts` 中的删除逻辑。数据会保留在 `/tmp/autojs-e2e-test/`，下次运行时 `global-setup.ts` 会清理。

### 8.4 Fixture 文件

E2E 测试**不使用 fixture 文件**。所有测试数据通过 API 调用（`createProjectViaAPI`）在运行时创建。

新建项目的默认状态包含：
- **IDLE** 状态节点（默认起始状态）
- **ERROR** 状态节点（终止状态，已锁定，含 self-loop notify transition）

如需预置数据（如特定的节点配置），应通过 API 调用在 `beforeEach` 中构建。

### 8.5 运行 E2E 测试

```bash
# 运行全部 E2E 测试（自动启动/停止 dev server）
pnpm test:e2e

# 带 UI 界面运行
pnpm test:e2e:ui

# 运行单个 spec 文件
pnpm exec playwright test e2e/project-list.spec.ts

# 查看上次运行的 HTML 报告
pnpm exec playwright show-report
```

E2E 测试**不会影响** `~/autojs-projects/` 中的真实项目数据。
