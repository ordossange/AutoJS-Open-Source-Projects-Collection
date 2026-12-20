# AutoJS Canvas Editor

一个基于 Web 的可视化编辑器，用于设计 AutoJS（Android 自动化框架）的自动化流程配置。通过在画布上构建状态机图、配置检测条件和执行动作，导出 JSON 配置文件驱动 AutoJS 自动化引擎运行。

这是 [autojs-canvas](../autojs-canvas/) 单项目版本的**多项目重写版**，核心新增了项目管理能力——支持创建、导入和管理多个自动化项目。

## 技术栈

| 层级 | 技术 |
|------|------|
| 框架 | Next.js 16 (App Router) + React 19 |
| 语言 | TypeScript (strict mode) |
| 样式 | Tailwind CSS v4 |
| 状态管理 | Zustand 5 + Immer |
| 画布 | @xyflow/react 12 (React Flow) + dagre 自动布局 |
| 标注画布 | Fabric.js 7 |
| 包管理 | pnpm |
| 测试 | Vitest 4 (单元/集成) + Playwright (E2E) |
| Lint | ESLint 9 (flat config) |

## 快速开始

### 环境要求

- Node.js >= 18
- pnpm >= 8

### 安装与运行

```bash
# 安装依赖
pnpm install

# 启动开发服务器
pnpm dev
```

开发服务器默认运行在 `http://localhost:3000`。

### 环境变量

复制 `.env.example` 为 `.env.local` 进行本地配置：

```bash
cp .env.example .env.local
```

| 变量 | 说明 | 默认值 |
|------|------|--------|
| `AUTOJS_PROJECTS_DIR` | 项目数据存储目录 | `./data/dev`（相对于项目根目录） |

可选值：`./data/dev`、`./data/prod`、`./data/test` 或任意绝对路径。

## 命令一览

```bash
pnpm dev              # 启动开发服务器
pnpm build            # 生产环境构建
pnpm start            # 启动生产服务器
pnpm lint             # 运行 ESLint

# 测试
pnpm test             # 运行 Vitest 单元/集成测试
pnpm test:watch       # 监听模式运行测试
pnpm test:coverage    # 运行测试并生成覆盖率报告
pnpm test:e2e         # 运行 Playwright E2E 测试
pnpm test:e2e:ui      # 以 UI 模式运行 Playwright 测试
```

## 项目结构

```
autojs-canvas-next/
├── app/                    # Next.js App Router 页面和 API 路由
│   ├── page.tsx            # 首页 - 项目列表
│   ├── projects/
│   │   ├── [id]/
│   │   │   ├── page.tsx    # 编辑器页面 - 画布 + 工具栏 + 属性面板
│   │   │   └── annotations/
│   │   │       └── page.tsx # 截图标注编辑器
│   │   └── layout.tsx
│   └── api/                # 服务端 API 路由
│       ├── projects/       # 项目 CRUD、导入导出、图片管理
│       └── adb/            # ADB 设备截图
├── components/             # React 组件（按领域组织）
│   ├── canvas/             # 画布节点：StateNode, TransitionNode, GroupNode
│   ├── properties/         # 右侧属性面板
│   ├── toolbar/            # 顶部工具栏
│   ├── project/            # 项目管理：列表、创建、导入
│   ├── annotation/         # 截图标注工具
│   └── common/             # 通用组件：Button, Modal, TagInput, VariableSelect
├── stores/                 # Zustand 状态管理
│   ├── editorStore.ts      # 画布核心状态：节点、边、选择、CRUD
│   ├── projectStore.ts     # 项目元数据
│   ├── annotationStore.ts  # 标注状态
│   └── uiStore.ts          # 全局 UI 状态
├── types/                  # TypeScript 类型定义
├── lib/                    # 服务端工具（存储、ADB、项目管理）
├── utils/                  # 客户端工具（导出、导入、布局、图片选择）
├── data/                   # 文件系统数据存储（开发/测试）
├── __tests__/              # Vitest 单元/集成测试
├── e2e/                    # Playwright E2E 测试
└── docs/                   # 文档（PRD、测试指南）
```

## 核心概念

### 状态机模型

业务逻辑基于**状态机**，节点类型以 **State → Transition → State** 三元组连接：

- **State 节点** — 自动化流程中的一个屏幕/阶段，包含入口检查条件（`entryChecks`）
- **Transition 节点** — 条件转换，包含检测条件（`checks`）和执行动作（`actions`）
- **Group 节点** — 视觉分组，将多个节点归为一组

### 7 种检测方式

| 检测类型 | 说明 |
|----------|------|
| `ocr` | 文字识别 |
| `image` | 图片匹配 |
| `color` | 颜色检测 |
| `if` | 条件判断 |
| `timeout` | 超时检测 |
| `nothing` | 无操作检测 |
| `checkPackage` | 包名检测 |

### 9 种动作类型

| 动作类型 | 说明 |
|----------|------|
| `click` | 点击 |
| `swipe` | 滑动 |
| `wait` | 等待 |
| `screenshot` | 截图 |
| `incWith` | 自增变量 |
| `setWith` | 设置变量 |
| `decWith` | 自减变量 |
| `launchApp` | 启动应用 |
| `notify` | 发送通知 |

## 主要功能

- **项目管理** — 创建、导入（JSON/ZIP）、导出（JSON/ZIP）多个自动化项目
- **可视化画布** — 拖拽构建状态机图，支持自动布局（dagre LR 方向）
- **节点操作** — 锁定/解锁节点（`L` 键）、多选分组/取消分组（`Ctrl+G`）
- **属性编辑** — 右侧面板编辑节点属性、检测条件和执行动作
- **ADB 集成** — 通过 USB 连接 Android 设备，直接截取屏幕截图
- **截图标注** — 使用 Fabric.js 标注截图区域，支持坐标选择和区域选择两种模式
- **变量系统** — 支持项目级变量定义和引用
- **保存验证** — 自动检查：必须有且仅有一个 ERROR 状态节点、节点名称唯一性、边连接合法性
- **未保存提醒** — 离开页面时提示未保存的更改

## 数据存储

项目数据以文件系统方式存储，每个项目一个 UUID 目录：

```
data/dev/
├── .autojs-index.json      # 项目索引
└── <project-uuid>/
    ├── config.json          # 项目配置
    ├── screenshots/         # 截图文件
    ├── templates/           # 模板文件
    └── refImages/           # 参考图片
```

## 测试

```bash
# 单元/集成测试
pnpm test

# 查看测试覆盖率
pnpm test:coverage

# E2E 测试
pnpm test:e2e

# E2E 测试 UI 模式（可视化调试）
pnpm test:e2e:ui
```

测试覆盖范围：
- **单元测试** — 4 个 Zustand Store、Schema 校验、数据导出/导入
- **集成测试** — 导出-导入往返、项目生命周期、Store 联动
- **E2E 测试** — 编辑器画布、键盘快捷键、项目列表、属性面板、变量选择

## License

MIT
