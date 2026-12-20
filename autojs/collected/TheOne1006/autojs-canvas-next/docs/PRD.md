# AutoJS Canvas Editor - 产品需求文档 (PRD)

## 1. 产品概述

**AutoJS Canvas Editor** 是一款可视化流程编辑器，用于设计 Android 自动化框架 AutoJS 的配置文件。用户通过画布构建状态机图，配置检测条件和操作动作，导出 JSON 配置驱动 AutoJS 自动化引擎运行。

**核心价值**：将复杂的自动化脚本编写转化为可视化的拖拽操作，降低使用门槛。

---

## 2. 核心领域模型

### 2.1 状态机结构

```
┌─────────┐     ┌─────────────┐     ┌─────────┐
│  State  │────▶│ Transition  │────▶│  State  │
│  状态节点 │     │  转换节点    │     │  状态节点 │
└─────────┘     └─────────────┘     └─────────┘
```

- **State（状态节点）**：代表自动化流程中的一个屏幕/阶段
- **Transition（转换节点）**：连接两个状态的条件转换
- **Edge（边）**：纯结构连接，不携带数据
- **连接规则**：只能 State ↔ Transition 连接，禁止同类型节点直连
- **Self-loop（自循环）**：Transition 的起点和终点指向同一个 State，表示"留在当前状态"。典型场景：轮询等待（如检测到战斗中→等待5秒→继续战斗）、错误通知循环（如 ERROR→通知异常→继续 ERROR）。导出时 `nextState` 设置为源状态的名称。

### 2.2 State 节点属性

| 属性 | 类型 | 说明 |
|------|------|------|
| `name` | string | 状态名称（项目内唯一） |
| `desc` | string | 状态描述 |
| `isTerminal` | boolean | 是否为终止状态（红色显示） |
| `entryChecks` | CheckConfig[] | 进入状态的前置条件（必须全部通过） |
| `refImages` | string[] | 关联的参考图文件名列表 |
| `locked` | boolean? | 锁定状态（不可拖拽/选中/删除） |

### 2.3 Transition 节点属性

| 属性 | 类型 | 说明 |
|------|------|------|
| `name` | string | 转换名称 |
| `priority` | number | 优先级（同源状态的转换排序） |
| `checks` | DetectConfig[] | 触发条件（必须全部通过） |
| `actions` | GameAction[] | 触发时执行的操作 |

---

## 3. 检测方法（7 种）

| 方法 | 用途 | 关键参数 |
|------|------|----------|
| `ocr` | OCR 文字识别 | `region: [x,y,w,h]`, `expects: string[]`, `regex?` |
| `ocrConsistent` | OCR 稳定性检测（多次截图验证一致性） | `region`, `expects`, `regex?`, `consistentInterval`, `consistentCount` |
| `image` | 模板图片匹配 | `region`, `template`, `threshold?`, `select?` |
| `color` | 像素颜色网格采样 | `targets: string[]`, `grid: GridConfig` |
| `if` | 变量条件判断 | `condition: {var, op, value}` |
| `nothing` | 始终通过（无操作） | 无参数 |
| `checkPackage` | 前台应用检测 | `packageName: string` |

**运算符**：`==`, `!=`, `>`, `>=`, `<`, `<=`

**`ocrConsistent` 专属参数**：
- `consistentInterval` - 两次截图间隔（毫秒），与通用 delay 字段区分
- `consistentCount` - 校验次数（最小 2，总截图次数 = 1 + consistentCount）

**Entry Check 扩展参数**：
- `delay` - 检测前延迟
- `retryInterval` - 重试间隔
- `maxRetry` - 最大重试次数

---

## 4. 操作类型（9 种）

> GameAction 使用 `type` 字段作为类型判别器（如 `{ type: 'click', x: 100, y: 200 }`）。
> 注意：DetectConfig/CheckConfig 使用 `method` 字段（如 `{ method: 'ocr', ... }`），两者不同。

| type | 用途 | 关键参数 |
|------|------|----------|
| `click` | 点击坐标 | `x, y`, `desc?` |
| `swipe` | 滑动手势 | `from: [x,y]`, `to: [x,y]`, `duration?` |
| `wait` | 等待 | `ms`, `desc?` |
| `screenshot` | 截图 | `delay?`, `desc?` |
| `incWith` | 变量自增 | `var`, `value?` (默认 1) |
| `setWith` | 设置变量值 | `var`, `value?` (默认 0) |
| `decWith` | 变量自减 | `var`, `value?` (默认 1) |
| `launchApp` | 启动应用 | `packageName`, `desc?` |
| `notify` | 发送通知 | `message`, `remote?`, `desc?` |

---

## 5. 项目管理

### 5.1 多项目架构

- 项目存储路径：`~/autojs-projects/`（可通过 `AUTOJS_PROJECTS_DIR` 环境变量配置）
- 项目索引文件：`.autojs-index.json`
- 每个项目独立目录：`{projectId}/config.json` + 图片子目录

### 5.2 项目目录结构

```
~/autojs-projects/
├── .autojs-index.json          # 项目索引
└── {projectId}/
    ├── config.json             # 项目数据
    ├── screenshots/            # ADB 截图
    ├── templates/              # 检测模板图
    └── refImages/              # 状态参考图
```

### 5.3 项目配置

| 字段 | 说明 |
|------|------|
| `name` | 项目名称 |
| `desc` | 项目描述 |
| `app.name` | 目标应用名称 |
| `app.packageName` | 目标应用包名 |
| `notify` | 通知渠道配置（local/pushplus/webhook） |
| `vars` | 运行时变量（Record<string, number>） |

### 5.4 项目初始化默认节点

新建项目时自动创建两个默认状态节点（左对齐，分两行排列）：

**第一行 (y=200)：IDLE 状态**
- `name: 'IDLE'`, `desc: '启动状态'`, `isTerminal: false`
- `entryChecks: [{ method: 'nothing' }]`
- 附带一个空 Transition 占位节点（等用户配置连接）

**第二行 (y=400)：ERROR 状态（锁定）**
- `name: 'ERROR'`, `desc: '异常状态'`, `isTerminal: true`
- `entryChecks: [{ method: 'nothing' }]`
- `locked: true`（不可拖拽/选中/删除）
- Self-loop Transition：`checks: [{ method: 'nothing' }]`, `actions: [{ type: 'notify', message: '脚本异常停止', remote: true }]`

```
[IDLE]   →   [Transition(空)]          第一行
[ERROR]  →   [Transition(通知异常)]     第二行（锁定）
```

---

## 6. 图片管理

### 6.1 三种图片类型

| 类型 | 目录 | 用途 |
|------|------|------|
| 截图 (screenshot) | `screenshots/` | ADB 截取或手动上传的屏幕截图 |
| 模板 (template) | `templates/` | `image` 检测方法使用的模板图片 |
| 参考图 (refImage) | `refImages/` | 状态节点关联的参考图 |

### 6.2 ADB 截图直存

ADB 截图通过 `targetType` 参数直接存入最终目录，无需中间环节：

- **无 Blob URL**：预览使用 API 路径，避免内存泄漏
- **无二次上传**：文件直接写入目标目录，不会产生孤儿文件
- **零设备保护**：无设备时截图按钮置灰，API 返回空数组（非 500 错误）

### 6.3 图片选择器功能

**InlineImageSelector 组件**：
- **区域模式**：拖拽绘制矩形区域（用于 OCR/image 检测）
- **点击模式**：点击设置坐标点（用于 click 操作）
- 十字光标 + 实时坐标显示
- 缩略图导航栏
- 只读预览模式

---

## 7. ADB 集成

### 7.1 功能概述

通过 USB 连接 Android 设备，直接截取设备屏幕截图。截图直接存入目标目录，无中间环节。

### 7.2 API 接口

| 接口 | 方法 | 说明 |
|------|------|------|
| `/api/adb/devices` | GET | 获取已连接设备列表（无设备时返回空数组，不报错） |
| `/api/adb/screenshot` | POST | 截取设备截图，直接存入目标目录 |

### 7.3 设备状态

- `device` - 已连接
- `offline` - 离线
- `unauthorized` - 未授权
- `unknown` - 未知

### 7.4 零设备处理

无设备连接时：
- API 返回 `{ devices: [] }`（HTTP 200），不抛异常
- 对话框显示"未检测到已连接的设备"灰色提示
- 截图按钮置灰（`disabled`），不可点击

### 7.5 截图直存机制

截图通过 `targetType` 参数直接存入最终目录，一步到位：

| targetType | 存入目录 | 典型场景 |
|------------|----------|----------|
| `screenshot` | `screenshots/` | 通用屏幕截图 |
| `template` | `templates/` | 检测模板图 |
| `refImage` | `refImages/` | 状态节点参考图 |

**数据流**：ADB screencap → PNG Buffer → 直接写入目标目录 → 前端通过 API URL 预览 → 确认后使用文件名关联

**关键特性**：
- 无 Blob URL：预览直接使用 `/api/projects/{id}/images/{filename}` 路径，零内存泄漏
- 无二次上传：文件直接存到最终位置，不需要从 screenshots/ 转存到 refImages/
- 无孤儿文件：每次截图只写一次磁盘

### 7.6 安全措施

- 使用 `execFile` 防止命令注入
- 10 秒超时控制
- PNG 文件头验证（`89 50 4E 47`）

---

## 8. 导出/导入

### 8.1 导出格式

导出为 ZIP 压缩包，内部文件使用固定名称：

```
{项目名}.zip
├── config.json             # 业务逻辑配置（AutoJS 引擎使用）
├── config.canvas.json      # 原始画布数据（保留布局位置）
└── *.png                   # 参考图/模板图
```

### 8.2 GameConfig 格式 (`.json`)

```json
{
  "desc": "项目名称",
  "app": { "name": "...", "packageName": "..." },
  "notify": { ... },
  "vars": { ... },
  "states": [
    {
      "name": "IDLE",
      "desc": "启动状态",
      "checks": [...],
      "transitions": [
        {
          "name": "检测到应用",
          "checks": [...],
          "actions": [...],
          "nextState": "MAIN"
        },
        {
          "name": "等待中",
          "checks": [...],
          "actions": [...],
          "nextState": "IDLE"
        }
      ]
    }
  ],
  "refImages": [...]
}
```

**Self-loop 导出规则**：当 Transition 的起点和终点指向同一个 State 时，`nextState` 设置为该 State 的 `name`（即自引用）。AutoJS 引擎将其解释为"留在当前状态继续执行"。

### 8.3 Canvas 格式 (`.canvas.json`)

```json
{
  "version": 1,
  "project": { ... },
  "nodes": [
    {
      "id": "state-0",
      "type": "state",
      "position": { "x": 100, "y": 200 },
      "data": { ... }
    }
  ],
  "edges": [
    {
      "id": "edge-0",
      "source": "state-0",
      "target": "transition-0",
      "type": "transition"
    }
  ]
}
```

### 8.4 导入规则

- `config.canvas.json` → Canvas 格式，保留布局位置，逐节点严格校验
- `config.json` → GameConfig 格式，导入后自动布局，逐项严格校验
- 自动检测格式（优先 `config.canvas.json`，其次 `config.json`）
- 校验失败时自动清理已解压的项目目录
- 导入时跳过 ERROR 状态检查（ERROR 是编辑器级约束，非 AutoJS 引擎约束）
- ZIP 条目路径必须在项目目录内，拒绝包含 `..` 的路径（Zip Slip 防护）

---

## 9. 标注系统

### 9.1 标注类型

| 类型 | 说明 | 属性 |
|------|------|------|
| 区域 (region) | 矩形区域标记 | `x, y, w, h, label?` |
| 点击 (click) | 点坐标标记 | `x, y, label?` |
| 滑动 (swipe) | 滑动轨迹标记 | `fromX, fromY, toX, toY, label?` |

### 9.2 标注工具

- **选择工具**：选中/移动标注
- **区域工具**：绘制矩形区域
- **点击工具**：标记点击点
- **滑动工具**：绘制滑动轨迹

### 9.3 渲染引擎

使用 Fabric.js 在 Canvas 上渲染标注，支持：
- 紫色矩形（区域标注）
- 绿色圆点（点击标注）
- 选中状态高亮

---

## 10. UI 布局

### 10.1 页面结构

```
┌─────────────────────────────────────────────────────────┐
│  首页 (/)                                                │
│  ┌─────────────────────────────────────────────────────┐ │
│  │  项目卡片网格                    [+ 新建] [导入]     │ │
│  └─────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘

┌─────────────────────────────────────────────────────────┐
│  编辑器 (/projects/[id])                                 │
│  ┌──────┬────────────────────────────┬─────────────────┐ │
│  │ 左栏 │                            │      右栏       │ │
│  │      │                            │                 │ │
│  │ 节点 │       画布 (React Flow)     │   属性面板      │ │
│  │ 面板 │                            │                 │ │
│  │      │                            │                 │ │
│  └──────┴────────────────────────────┴─────────────────┘ │
│  ┌─────────────────────────────────────────────────────┐ │
│  │  工具栏: [返回] [项目名] [状态] [布局] [导入] [导出] [保存] │ │
│  └─────────────────────────────────────────────────────┘ │
└─────────────────────────────────────────────────────────┘
```

### 10.2 节点外观

| 节点类型 | 形状 | 颜色 | 显示内容 |
|----------|------|------|----------|
| State | 圆角矩形 | 天蓝色 / 红色(终止) | 名称、描述、入口检测摘要 |
| Transition | 菱形 | 紫色 | 名称、检测摘要、操作摘要 |
| Group | 虚线矩形 | 靛蓝色半透明 | 可编辑标题（双击），子节点包含在内 |
| 锁定节点 | 同原类型 | 降低透明度 | 🔒 图标，不可交互 |

### 10.3 连线样式

- 贝塞尔曲线
- 白色/灰色描边
- z-index: 999（始终在节点上方）
- 多出边时显示优先级标签（琥珀色圆圈）

---

## 11. 技术栈

| 类别 | 技术 |
|------|------|
| 框架 | Next.js 16 (App Router) |
| 语言 | TypeScript (strict mode) |
| 样式 | Tailwind CSS v4 |
| 状态管理 | Zustand |
| 流程画布 | @xyflow/react |
| 标注画布 | Fabric.js |
| 自动布局 | dagre (LR 方向) |
| 包管理 | pnpm |

---

## 12. 数据流

```
┌──────────────┐     ┌──────────────┐     ┌──────────────┐
│   前端 UI    │     │   API 路由   │     │   文件系统   │
│              │     │              │     │              │
│  编辑操作    │────▶│  保存项目    │────▶│  config.json │
│              │◀────│  加载项目    │◀────│              │
│              │     │              │     │              │
│  图片上传    │────▶│  保存图片    │────▶│  screenshots/│
│              │     │              │     │  templates/  │
│              │     │              │     │  refImages/  │
│              │     │              │     │              │
│  ADB 截图    │────▶│  截图 API    │────▶│  adb exec-out│
│  (targetType)│     │  直接存入    │     │  screencap   │
│              │◀────│  目标目录    │     │     ↓        │
│  API URL预览 │     │              │     │  目标目录    │
└──────────────┘     └──────────────┘     └──────────────┘
```

**ADB 截图流程（直存模式）**：
1. 前端指定 `targetType`（如 `refImage`）
2. API 调用 `adb exec-out screencap -p` 获取 PNG Buffer
3. Buffer 直接写入目标目录（如 `refImages/`），仅一次磁盘写入
4. 前端通过 API URL 预览，确认后使用文件名关联到节点

---

## 13. 验证规则

### 13.1 统一校验模块

所有校验逻辑收归 `utils/validation.ts` 单文件模块，供导入、保存路径统一调用。导出不校验（数据已过保存时校验）。

**校验函数：**
- `validateProjectData(data, options?)` — 项目数据完整校验（类型 + 业务规则），支持 `skipErrorStateCheck` 选项
- `validatePutBody(body)` — PUT 请求体校验，只允许已知字段（nodes/edges/name/desc/app/notify/vars）
- `validateDetectConfig(config)` — 单个检测配置校验
- `validateCheckConfig(config)` — 单个入场检查配置校验
- `validateGameAction(action)` — 单个操作配置校验

**校验顺序（快速失败）：**
1. Zod 类型校验（DetectConfigSchema、CheckConfigSchema、GameActionSchema）
2. 节点结构校验（node.data 存在性、entryChecks/checks/actions 必须为数组）
3. 业务规则校验（OCR 规则、状态名唯一性、ERROR 状态唯一性、边引用完整性）

**各路径校验组合：**

| 路径 | 类型校验 | 业务规则 | ERROR 状态 | 说明 |
|------|----------|----------|------------|------|
| 导入 | ✅ | ✅ OCR + 状态名 + 边引用 | ❌ 跳过 | ERROR 是编辑器级约束，不适用于外部导入 |
| 保存 | ✅ | ✅ 全部规则 | ✅ 必须恰好 1 个 | 保存时执行最严格校验 |
| 导出 | ❌ | ❌ | ❌ | 读取已保存数据，已过校验，无需重复 |

### 13.2 校验规则清单

1. **状态名唯一性**：同一项目内不允许重复的状态节点名称
2. **连接合法性**：禁止 State↔State 或 Transition↔Transition 直连
3. **边引用完整性**：不允许引用已删除节点的边
4. **默认检测项**：删除最后一个检测项时自动插入 `{ method: 'nothing' }`
5. **ERROR 状态唯一性**：保存时校验必须恰好有一个 `name === 'ERROR'` 的状态节点（0 个或 2+ 个均报错），导入时跳过
6. **OCR expects/regex 不能同时为空**：每个 OCR 检查必须至少有一个匹配方式，regex 必须是合法正则表达式
7. **节点结构完整性**：node.data 不能为 null/undefined，entryChecks/checks/actions 必须为数组
8. **Canvas 导入逐节点校验**：校验 id/type/position/data 存在性，state 节点校验 entryChecks，transition 节点校验 checks/actions
9. **PUT 请求字段白名单**：只允许 nodes/edges/name/desc/app/notify/vars，拒绝任意未知字段
10. **TODO: 截图大小一致性**：同一项目内的所有参考图/模板图应保持相同分辨率，避免因尺寸不一致导致检测坐标偏移

---

## 14. 交互操作

### 14.1 节点分组 (Group)

**使用 React Flow 原生 Subflow 功能**

| 功能 | 说明 |
|------|------|
| 创建分组 | 选中多个节点 → `Ctrl+G` 或工具栏按钮 |
| 取消分组 | 选中分组 → `Ctrl+Shift+G` 或工具栏按钮 |
| 分组节点 | `type: 'group'`，无连接点，可设置宽高 |
| 子节点 | `parentId` 指定父节点，`extent: 'parent'` 限制范围 |
| 移动 | 子节点跟随父节点一起移动 |
| 嵌套 | 支持分组内再创建分组 |

**实现方式**：
- 使用 React Flow 原生 `type: 'group'` + `parentId` + `extent: 'parent'`
- 分组节点可自定义样式（背景色、边框）

### 14.2 节点锁定 (Lock)

**通过节点属性控制，非全局设置**

| 操作 | 快捷键 | 说明 |
|------|--------|------|
| 锁定选中节点 | `L` | 设置 `draggable: false, selectable: false, deletable: false` |
| 解锁选中节点 | `Shift+L` | 恢复默认交互属性 |

**锁定状态视觉反馈**：
- 锁定节点显示 🔒 图标
- 锁定节点降低透明度或改变边框样式
- 锁定节点不可拖拽、不可选中、不可删除

**节点数据扩展**：
```typescript
interface StateNodeData {
  // ... 现有属性
  locked?: boolean;  // 锁定状态
}
```

### 14.3 快捷键

**选择操作（React Flow 原生支持）**：

| 快捷键 | 功能 |
|--------|------|
| `点击` | 单选节点/边 |
| `Ctrl/Cmd + 点击` | 多选节点 |
| `Shift + 拖拽` | 框选节点 |
| `方向键` | 移动选中节点 |
| `Delete` | 删除选中节点/边 |
| `Escape` | 取消选中 |
| `Enter/Space` | 选中焦点节点 |

**自定义快捷键**：

| 快捷键 | 功能 |
|--------|------|
| `Ctrl+G` | 组合选中节点 |
| `Ctrl+Shift+G` | 取消组合 |
| `L` | 锁定选中节点 |
| `Shift+L` | 解锁选中节点 |
| `Ctrl+S` | 保存项目 |
| `Ctrl+Z` | 撤销（待实现） |
| `Ctrl+Shift+Z` | 重做（待实现） |

### 14.4 Checks/Actions 排序

**通过上移/下移按钮调整检测条件和操作动作的执行顺序**

| 列表 | 位置 | 说明 |
|------|------|------|
| Transition Checks | Transition 属性面板 | 调整触发条件的检测顺序 |
| Transition Actions | Transition 属性面板 | 调整触发时操作的执行顺序 |
| State Entry Checks | State 属性面板 | 调整进入状态的前置条件顺序 |

**交互方式**：
- 每行显示 ▲ ▼ 排序按钮和 x 删除按钮
- 排序按钮始终可见，边界状态通过 `disabled` 禁用
- 第一项 ▲ 禁用，最后一项 ▼ 禁用
- 排序顺序直接影响导出 JSON 的执行顺序

---

## 15. 安全考虑

1. **命令注入防护**：ADB 命令使用 `execFile` + 参数数组
2. **路径遍历防护**：图片文件名拒绝包含 `..`、`/`、`\`
3. **Zip Slip 防护**：ZIP 导入时在解压前校验每个条目路径，拒绝包含 `..` 或超出项目目录的路径
4. **超时控制**：ADB 命令 10 秒超时
5. **文件名编码**：导出 ZIP 使用 RFC 5987 编码中文文件名
6. **PUT 字段白名单**：PUT 请求只接受已知字段，拒绝任意数据写入磁盘

---

## 16. 未来扩展方向

1. **WiFi ADB 连接**：支持无线调试
2. **定时截图**：定时自动截取设备屏幕
3. **撤销/重做**：操作历史记录
4. **协作编辑**：多人同时编辑
5. **版本控制**：项目历史版本管理
