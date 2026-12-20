# dsh-tools-manage

给 DeepSeek Harness 用的工具档位插件。它把「一个会话带哪些工具」做成七个固定档位，并按**工具来源插件**分组展示，方便手动取舍。

它不声明 preset，也不改 preset 注册表；官方模式照旧，档位是叠在上面的另一层。

## 安装

需要 DSH 0.2.1 或更新。仓库：[jixishi/dsh-tools-manage](https://github.com/jixishi/dsh-tools-manage)。

```sh
dsh plugin --profile <profile> add github:jixishi/dsh-tools-manage
```

装完重启。输入框工具行左侧会出现「档位 · 基础」按钮，点开就是档位面板。

也可以在 Plugins 页面用本地目录安装（适合改代码时）：把 `/home/jixieshi/dsh-plughins/dsh-tools-manage` 填进 **Plugins → Add plugin** 的本地目录。

## 为什么不是又一个 deny 列表

`dsh-mode-switch` 把每档写成工具名 deny 列表。工具一多，列表就长，插件改名或新增工具后还会漏裁。这个插件把档位写成**策略**：

- 每个工具先归属到一个来源（DSH 原生包、第三方插件包、或 MCP 服务器）；
- 来源决定工具的档位标签（可被分组/单工具覆盖）；
- 档位的 deny 列表在每次应用时按当前工具表重新计算。

所以插件加工具、MCP 晚连接、工具改名，都不需要手工维护一长串名字。

## 七个档位

| 档位 | 策略 | 包含 |
|---|---|---|
| 基础档 | `basic` | DSH 原生核心工具；只增强原生能力的插件（终端、记忆、工作区、UI 渲染、MCP 管理、权限桥） |
| 开发档 · 软件 | `dev-software` | 基础档 + 容器、数据库、Git/IDE、远程主机、任务板等软件开发工具 |
| 开发档 · 硬件 | `dev-hardware` | 基础档 + 设备发现、串口/烧录、实验机等硬件开发工具 |
| 开发档 · 嵌入式 | `dev-embedded` | 基础档 + adb、frida、固件、设备内存/进程检查等嵌入式工具 |
| 办公档 | `office` | 基础档 + Office 文档、表格、演示、PDF、音视频剪辑与转码 |
| 建模档 | `modeling` | 基础档 + CAD / 3D 建模 / 渲染扩展（SolidWorks、Blender、Fusion、FreeCAD、SketchUp、Rhino 等） |
| 全量档 | `full` | 不裁剪 |

基础档是其它档位的底座：一个标了 `basic` 的工具会同时出现在开发、办公、建模档里。手动勾选可以给单档加/减工具，作为覆盖保存。

## 使用

1. 在输入框工具行左侧点击「档位 · 基础」打开面板（原生对话框，位于页面顶层，不被输入框裁剪）。
2. 未开始的会话可以直接点档位胶囊切换；已开始的会话在首次请求后固定。
3. 点「编辑档位」：左侧切换档位，工具按来源插件分组，每行后面显示来源；勾选结果保存后对新会话生效。
4. 想让模型帮忙分类时点「AI 分配」，确认后保存。

编辑器只列出可裁剪的全局工具；面板的「实际可见」列表仍会显示 preset / agent 作用域工具（例如部分原生 read/bash），它们带来源但不可裁剪，所以编辑器数量可能小于面板里的可见工具数。

## 计数口径

- 面板里的档位数字是**实际可见工具**：可裁剪的全局工具 + preset / agent 作用域工具。
- 编辑器里的「可裁剪全局工具 69/134」只数全局工具；34 个作用域工具在下方单独列出，始终可见、不可裁剪。
- 所以基础档 103 = 69 个可裁剪全局工具 + 34 个作用域工具；全量档 168 = 134 + 34。
- PTC 模式生成的 `tools:sdk` 声明块也会按当前档位剔除被裁掉的工具；插件的 `plugin:dsh-docker` / `plugin:dsh-logcat` 等提示段同样会按来源过滤，避免系统提示与实际可用工具对不上。

## 来源插件信息

每个工具后面显示来源，工具列表按来源分组：

- `DSH 原生 · 文件`、`DSH 原生 · 终端`：官方包；
- `dsh-logcat`、`dsh-ffmpeg`、`dsh-docker`：第三方插件包；
- `MCP · <server>`：MCP 服务器。

来源的判定顺序：

1. `mcp__<server>__<tool>` 直接给出 MCP 服务器；
2. 其余工具对包的 Host JavaScript 做一次有界静态扫描：优先匹配 `defineTool({ name })` / `register({ name })`，再用工具描述消歧；
3. 扫描范围包括 profile 声明的 bundle、DSH 自带的工具包，以及 profile 里安装的第三方插件。preset 自己挂载的插件（logcat、ffmpeg、docker 等）不在 profile loader 里，但仍在 profile 的 `node_modules` 中，所以能扫描到。

扫描是惰性的：启动后在下一个空闲 tick 跑一次，打开面板时用缓存；工具变化后 5 秒防抖重扫。它不会在会话创建路径上运行。

## AI 分配

「AI 分配」不再让模型逐条编 deny 列表，而是让它把**来源分组**分到固定档位：

- 一次调用只处理几十个分组，而不是上百个工具；
- 返回 `groups` / `tools` 两层覆盖，未知 id 会被丢弃；
- 只合并进编辑器草稿，不直接写文件，也不覆盖你手工改过的档位；
- 模型不可用时保留本地规则，并明确提示。

## 主题跟随

客户端只在**实际渲染元素**上直接引用宿主的 `--dsw-alias-*` token，不在 `:root` 声明派生的 `--dsw-*` 变量。

原因：DSH 的明暗主题是通过 `body[data-ds-dark-theme]` 覆盖 token 实现的；`var()` 在「声明它的元素」上就完成替换，若在 `:root` 把 token 复制成私有变量，会永久拿到浅色值。这个插件的界面没有颜色字面量，切换 DSH 主题会即时跟随。

## 什么时候生效

| 时机 | 行为 |
|---|---|
| 新建会话，还没发消息 | 可以切，选择先记下来 |
| 发出第一条消息 | 按所选档位裁一次 |
| 对话开始后 | 不能切，服务端返回 `session-started` |
| 插件装之前建的会话 | 不改写，显示全量档 |

## 数据文件

`~/.dsh/state/tools-manage/catalog.json`，首次运行自动生成。面板保存的就是这个文件；直接编辑也可以，下次读取生效。

```json
{
  "version": 2,
  "modes": [
    { "id": "mode-basic", "name": "基础档", "order": 10, "policy": "basic", "allow": [], "deny": [] }
  ],
  "groupTiers": { "pkg:dsh-logcat": ["dev-embedded", "dev-hardware"] },
  "toolTiers": {},
  "sourceOverrides": {}
}
```

`groupTiers` 以来源 id 为键（`pkg:<包名>` 或 `mcp:<服务器>`），`toolTiers` 以工具名为键。空数组表示「只进全量档」。`sourceOverrides` 可以把某个工具强行指到某个包/服务器。

## 接口

| 方法 | 路径 | 说明 |
|---|---|---|
| GET | `/api/tools-manage/status?sessionId=` | 胶囊数据 |
| GET | `/api/tools-manage/detail?sessionId=` | 面板数据：各档足迹、全部工具、来源分组 |
| GET | `/api/tools-manage/verify?sessionId=` | 请求级证据 |
| POST | `/api/tools-manage/select?sessionId=&toolset=` | 选档，仅限未开始的会话 |
| POST | `/api/tools-manage/modes` | 保存档位、覆盖和来源映射 |
| POST | `/api/tools-manage/auto` | 调模型提一版分组分配（不写入） |
| POST | `/api/tools-manage/rescan` | 强制重扫来源 |

## 限制

- 只能裁全局工具；preset / agent 作用域注册的工具裁不掉。编辑器只列出这些可裁剪的全局工具，所以它的数量可能小于面板里的「实际可见」工具数。
- 来源扫描是尽力而为：极少数动态命名或压缩后丢失工具名的包会落到「未识别来源」，可在 `sourceOverrides` 手工指定。
- 对话开始后不能换档：DSH 在首次组装请求时固定工具目录，`restrict()` 只能收紧不能放宽。
- AI 分配走默认模型路由，耗时和费用由用户承担。
- 与 `dsh-mode-switch` 同时启用会出现两个胶囊；建议只保留一个。

## 开发

```sh
node --check index.js client.js catalog.js sources.js auto.js session-log.js
node --test test/*.test.mjs
```

```
index.js        Host 半：档位应用、来源缓存、HTTP 路由
client.js       Client 半：胶囊、面板、按来源分组的档位编辑器
catalog.js      档位策略、校验、工具分类
sources.js      来源识别、包扫描、分组
auto.js         AI 分组分配
session-log.js  请求级证据
```
