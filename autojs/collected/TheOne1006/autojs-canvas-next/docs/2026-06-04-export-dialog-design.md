# 导出对话框设计 — Split Button 多模式导出

**日期:** 2026-06-04
**状态:** 已批准
**目标:** 将导出按钮改为 Split Button，提供全量导出和配置文件导出两种模式，减少不必要的图片体积

## 问题

当前导出按钮直接触发下载，不提供任何选项。导出的 ZIP 包含 refImages 目录中的参考图，这些图片通常很大（ADB 截图等），导致导出文件体积臃肿。在后续应用场景中，参考图往往不需要。

## 目标

1. 点击导出按钮时，用户可以选择导出模式
2. 提供"全量导出"（含所有图片）和"配置文件导出"（不含 refImages）两种选项
3. 配置文件导出应显著减小文件体积
4. 保持现有全量导出的便捷性（单击即可触发）

## 设计方案

### UI 交互

将 toolbar 中的"导出"按钮改造为 **Split Button**：

- **主按钮（左侧）**：点击直接触发全量导出（保持现有快捷操作）
- **下拉箭头（右侧小按钮）**：点击展开下拉菜单，显示两个选项：
  - **全量导出** — 包含所有图片文件（refImages + templates），完整导出
  - **配置文件导出** — 仅包含 config.json、config.canvas.json 和 templates 目录，排除 refImages 以减小体积

### 后端 API

复用现有导出 endpoint，通过查询参数控制行为：

- `GET /api/projects/${projectId}/export` — 全量导出（不变）
- `GET /api/projects/${projectId}/export?excludeRefImages=true` — 配置文件导出

### 数据流

```
用户点击"配置文件导出"
  → fetch(`/api/projects/${projectId}/export?excludeRefImages=true`)
  → 服务端读取 project + nodes
  → collectImageFiles(nodes, { excludeRefImages: true })
    → 跳过 state.refImages 收集
    → 仍然收集 entryChecks 和 checks 中的 image templates
  → exportToGameConfig() 中不包含 refImages 字段
  → ZIP 只包含: config.json, config.canvas.json, templates/ 目录
  → 返回 ZIP blob → 浏览器下载
```

## 受影响文件

### 修改

| 文件 | 改动 |
|------|------|
| `components/toolbar/Toolbar.tsx` | 导出按钮改为 Split Button + 下拉菜单 |
| `app/api/projects/[id]/export/route.ts` | 读取 `excludeRefImages` 查询参数，控制是否包含 refImages |
| `utils/dataExporter.ts` | `collectImageFiles()` 增加 `excludeRefImages` 选项参数 |
| `__tests__/unit/utils/dataExporter.test.ts` | 增加 `excludeRefImages` 参数的测试用例 |
| `__tests__/integration/export-import-roundtrip.test.ts` | 增加配置文件导出的 roundtrip 测试 |

### 新增

| 文件 | 用途 |
|------|------|
| `components/toolbar/ExportMenu.tsx` | 下拉菜单组件，包含全量导出和配置文件导出选项 |

## 细节设计

### ExportMenu 组件

```typescript
interface ExportMenuProps {
  projectId: string;
  projectName: string;
}
```

- 使用 Tailwind CSS 手写下拉菜单（项目未引入外部 UI 组件库）
- 点击外部区域 / Escape 键关闭菜单
- 菜单项带图标和描述文字
- "全量导出"带 📦 图标，"配置文件导出"带 📄 图标 + 副标题"不含参考图，体积更小"
- 菜单项点击后关闭菜单并触发对应的 fetch 请求

### dataExporter.ts 改动

```typescript
interface CollectImageFilesOptions {
  excludeRefImages?: boolean;
}

function collectImageFiles(
  nodes: FlowNode[],
  options?: CollectImageFilesOptions
): Set<string>;
```

- 当 `excludeRefImages: true` 时，跳过 state 节点的 `refImages[]` 收集（dataExporter.ts 第 12-14 行）
- 仍然收集 entryChecks 和 checks 中的 image template（AutoJS 运行时需要）

### export route 改动

```typescript
// route.ts 中
const excludeRefImages = searchParams.get('excludeRefImages') === 'true';

// collectImageFiles 调用
const imageFiles = collectImageFiles(nodes, { excludeRefImages });

// gameConfig 构建
const gameConfig = exportToGameConfig(project, nodes, edges, { excludeRefImages });
```

当 `excludeRefImages: true` 时，`exportToGameConfig` 不在 config.json 中包含 `refImages` 字段。

## 测试策略

1. **单元测试** — `collectImageFiles` 验证：
   - 默认行为（包含 refImages）不变
   - `excludeRefImages: true` 时不收集 state.refImages
   - templates 始终被收集
2. **集成测试** — export-import roundtrip：
   - 全量导出 → 导入验证（现有测试）
   - 配置文件导出 → 验证 ZIP 不含 refImages 目录
   - 配置文件导出 → 验证 ZIP 仍包含 templates 目录
3. **E2E 测试**（可选）— 验证 Split Button 交互和菜单显示

## 不在范围内

- 导入端的改动（导入时 refImages 缺失的处理已由现有逻辑覆盖）
- 导出进度条或加载状态（当前实现足够快）
- 自定义导出选项（如选择性排除 templates）
