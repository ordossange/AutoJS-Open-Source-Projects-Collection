# AutoX

**Excel 驱动的 Windows 桌面自动化平台**：在表格里写「步骤 → 动作 → 参数」，AutoX 按行执行鼠标/键盘/图像识别/文本识别/文件操作；同时提供 ImGui 图形界面与 **MCP 桥接**，让 AI 也能直接驱动它操作电脑。

> 表格即脚本，绿色免安装。v1.1 / AutoXBridge 0.2.2（2026-12）

![platform](https://img.shields.io/badge/platform-Windows%2010%2F11%20x64-lightgrey)
![license](https://img.shields.io/badge/license-GPL--3.0-blue)
![bridge](https://img.shields.io/badge/MCP-AutoXBridge%200.2.2-4d6bfe)

[快速开始](#快速开始发布版) · [源码构建](#从源码构建) · [MCP 接入](#mcp-桥接ai-驱动) · [常见问题](#常见问题) · [许可证](#许可证)

![AutoX 主界面](docs/images/ui-main.jpg)

---

## 快速开始（发布版）

**系统要求**：Windows 10/11 x64、已登录的桌面会话（需要真实鼠标键盘）、解压到可写目录（不要放 `Program Files`）。正常使用（XML 保存/运行）**不要求安装 Excel**——只有保存失败回退 Excel COM 时才需要。

### 已有发布包
1. 解压发布包到可写目录；双击 `AutoX.exe` 启动。
2. 点顶栏「打开表格」选中工作簿（或把 `SCRIPT.XLSX` 复制一份当自己的任务表）。
3. 从左侧动作库拖动作、填参数，`Ctrl+S` 保存。
4. 点顶栏「▶ 运行」跑整表；`F5` 只试运行当前选中的一行，`Esc` 停止。
5. （可选）文本识别：双击 `安装Umi-OCR_Paddle.exe` 自动安装，或手动把 `Umi-OCR_Paddle\` 放到 `AutoX.exe` 同级。
6. 更完整的逐文件说明见发布包内 `使用说明.txt`。

### 从源码构建
仓库暂未提供公开的发布包下载地址；按 [从源码构建](#从源码构建) 自行编译即可。

### 第一次运行（不碰鼠标键盘）
1. 新建/打开工作簿，在任务列表插入一个「添加日志」动作，参数填 `Hello AutoX`。
2. 选中该行按 `F5`（单行试运行），打开「日志」面板查看输出。
3. 确认流程跑通后，再逐条加入真实动作（鼠标/键盘/识别），小步验证。

> 注意：坐标不要写死（桌面图标/分辨率变化会点空，但状态仍可能显示成功）；每轮操作前用截图定位或用 `window` 相对坐标，执行后截图验收。

## 功能特性

| 特性 | 说明 |
|---|---|
| **Excel 驱动** | 「任务列表 / 块列表 / 配置表 / 动作列表」四张表描述流程；43 种可插入步骤（33 带参 + 5 无参 + 5 控制行）与 30 个反馈引用项；支持 if/loop/goto 与内联表达式 |
| **图形界面** | Dear ImGui + DX11：三栏编辑、参数检查器、图片库、块列表、日志、试算器、断点/单步/试运行 |
| **多工作表方案** | 一个工作簿放多套流程，顶栏切换/管理/重命名，可设默认执行方案 |
| **识别能力** | OpenCV 模板匹配 + Umi-OCR（PaddleOCR）；Umi 不可用时自动回退 Windows OCR |
| **MCP 桥接** | `AutoXBridge`（stdio MCP，14 个工具）：AI 可整表运行或原子操作；异步 `run_id`、运行记录/审计、桌面执行锁等（错误码见 [bridge/README](bridge/README.md)） |
| **安全与可靠** | 配平检查、加载期预检、断点、停止热键（ESC）、自动备份、外部修改检测、桌面执行锁（引擎持有，防新旧引擎重叠） |
| **绿色发布** | 整目录拷贝即用；可选 `安装Umi-OCR_Paddle.exe` 一键安装 OCR（内嵌 7zr，新电脑无需 7-Zip） |

## 界面与表格

### 主界面（编辑器）

- 左栏动作库（7 分类，其中「执行反馈」含 30 个反馈项）、中栏步骤列表（断点/试运行/拖拽）、右栏参数检查器（表单 ⇄ 参数串实时同步）。
- 顶栏：打开/保存表格、块列表、图片库、日志、录制、运行/停止、调试、主题、试算器、设置。

### Excel 任务表

![Excel 编辑界面](docs/images/excel-editor.jpg)

- 任务列表：A–H 是 8 个任务字段（步骤ID / 流程控制 / 动作类型 / 执行前延迟 / 参数 / 执行后延迟 / 循环次数 / 用法备注）；J 列是模板自动生成的辅助说明（不参与执行）。
- 工作簿是脚本的持久化载体。UI 保存时优先直接更新 XLSX 内部 XML，尽量保留原有样式、扩展列公式及下拉验证；快写失败时回退 Excel COM。关闭「运行前保存文件(Imgui)」后，可直接运行编辑器当前内容，无需先写回工作簿。

## 运行流程

**一句话**：读取工作簿 → 加载/配平检查 → 按行执行（控制流/识别/输入）→ 输出日志与结果。

<details>
<summary>展开详细流程图（两张原图，可点击查看）</summary>

<p align="center">
  <a href="docs/images/flow-runtime.webp"><img src="docs/images/flow-runtime.webp" width="70%" alt="运行流程（点击查看原图）"></a>
</p>

<p align="center">
  <a href="docs/images/flow-main.webp"><img src="docs/images/flow-main.webp" width="45%" alt="主要流程（点击查看原图）"></a>
</p>

> 上图：整体运行链路（配置/加载/预检/轮次/主循环/控制流/识别/调试/停止）；下图：主要流程思维导图。
> 流程图为整体设计示意；当前版本禁止宏块嵌套调用、宏块内 `goto`、从块外跳入受保护控制块，起始 ID 也不能指向 `if`/`loop` 块内部。

</details>

## 从源码构建

### 环境要求

- Windows 10/11 x64
- Visual Studio 2022（C++ 桌面工作负载）或同等 MSVC 工具链
- CMake ≥ 3.21（以下构建命令使用 Visual Studio 2022 生成器，该生成器自 3.21 起提供）
- OpenCV 4.11：优先读环境变量 `OpenCV_DIR`（或 `-DOpenCV_DIR=...`）；其它机器请把 `OpenCV_DIR` 指向自己的 `OpenCVConfig.cmake` 目录
- Umi-OCR（可选，默认文本识别引擎；放置与回退见 [`docs/OCR.md`](docs/OCR.md)）

### 构建命令

> 以下命令在**仓库根目录**执行。

```powershell
# 引擎（控制台）
cmake -S engine -B engine/build -G "Visual Studio 17 2022" -A x64
cmake --build engine/build --config Release

# UI（ImGui + DX11，直接编译 engine/src）
cmake -S ui -B ui/build -G "Visual Studio 17 2022" -A x64
cmake --build ui/build --config Release

# MCP 桥接（AutoXBridge）
cmake -S bridge -B bridge/build -G "Visual Studio 17 2022" -A x64
cmake --build bridge/build --config Release
```

产物：`engine/build/Release/AutoX.exe`、`ui/build/Release/AutoX.exe`、`bridge/build/Release/AutoXBridge.exe`。

- 使用标准 Windows OpenCV 预编译目录结构时，构建会自动复制 `OpenCV_DIR/x64/vc16/bin/` 下的 DLL；自编译或其它目录布局请自行部署运行库。若输出目录缺少启动表，则自动复制仓库内空白模板（`engine/script.xlsx` → `engine/build/Release/script.xlsx`，`ui/SCRIPT.XLSX` → `ui/build/Release/SCRIPT.XLSX`）。
- 启动表模板只在**缺失时**复制，不会覆盖你运行后修改过的表。

## 数据与备份

- 仓库只含**空白启动表模板**；你的实际脚本表请自行保存/替换，不入库。
- 运行及构建生成的 `Log\`、`Temp\`、`Save\`、`build\`、`out\`、`.vs\` 等目录已被忽略；UI 自动备份默认保存在 `Save\` 下。
- 历史迁移关系（原 `D:\C++\Auto` / `D:\C++\Auto_imgui`）见 [`docs/MIGRATION.md`](docs/MIGRATION.md)。

## 使用（表格即脚本）

```powershell
# 引擎：读 exe 目录下的 script.xlsx
engine\build\Release\AutoX.exe
# 引擎：指定表格
engine\build\Release\AutoX.exe "D:\path\your.xlsx"
# 引擎：只检查（转换 + 配平 + 打印配置，不执行）
engine\build\Release\AutoX.exe -check

# UI
ui\build\Release\AutoX.exe
```

- 运行日志：`Log\AutoN_Log.TXT`；临时 CSV：`Temp\ExcelTemp_<PID>.CSV`（可由配置覆盖，运行结束可自动清理）；备份：`Save\`（UI 保存前自动备份，**不是**升级备份）。
- 配置项（34 项）在「配置表」sheet；v1.1 模板预填「启动延迟秒 = 0」（无人值守场景），B 列留空时引擎默认 **3 秒**（手动运行需要切窗口可填 1~3）。
- 从 1.0 升级：先备份旧工作簿与旧发布目录；旧表可直接用新版本打开，把「配置表」启动延迟按需填 0 或 1~3。

## MCP 桥接（AI 驱动）

`AutoXBridge` 是一个 stdio MCP server，把 AutoX 的执行能力暴露给 AI 客户端（Claude Desktop、DSH 等）。

### ① 客户端注册 Bridge

```json
{
  "mcpServers": {
    "autox": { "command": "C:\\AutoX\\MCP\\AutoXBridge.exe" }
  }
}
```

### ② 配置工作簿

`MCP\bridge.json` 登记工作簿（`workbook` 绝对路径 + `sheet` 工作表名）；`allowed_dirs` 控制 `autox_run_sheet` 允许的目录（发布包默认空列表，需先配置）。

### ③ 提交与检查结果

- 典型链路：`autox_get_version` → `autox_list_workflows` → `autox_run_workflow`（或 `autox_run_sheet`）→ `autox_get_status` 轮询终态。
- 整表运行：`autox_run_workflow` 需先登记 `workflow_id`；提交成功返回 `run_id`；**只有拿到 `run_id` 才轮询**，`unknown` 不要自动重跑。
- 原子动作：`autox_click` / `autox_type_text` / `autox_press_key` / `autox_wait`；感知：`autox_screenshot`（`region` 可选）/ `autox_windows` / `autox_active_window`；管理：`autox_cancel` / `autox_stop`。
- 14 个工具的参数、错误码与踩坑详见 [`bridge/README.md`](bridge/README.md)。

## 目录结构

<details>
<summary>展开目录结构</summary>

```
AutoX/
├── engine/                 # 控制台引擎（CMake 项目）
│   ├── src/                #   配置/输入/脚本/视觉/执行器
│   ├── script.xlsx         #   空白启动表模板（缺失时复制到构建输出）
│   └── CMakeLists.txt
├── ui/                     # ImGui + DX11 图形界面（直接编译 engine/src）
│   ├── src/                #   UI 源码
│   ├── third_party/imgui/  #   Dear ImGui（MIT）
│   ├── assets/AutoX.ico
│   ├── SCRIPT.XLSX         #   空白启动表模板
│   └── CMakeLists.txt
├── bridge/                 # AutoXBridge：MCP 桥接（stdio，14 工具）
│   ├── src/                #   main.cpp / exec / screen / json / util
│   ├── README.md           #   桥接使用说明（工具/错误码/踩坑）
│   └── CMakeLists.txt
├── tools/umi_paddle_setup/ # Umi-OCR Paddle 下载安装器源码（C#，内嵌 7zr）
├── docs/                   # 构建 / 打包 / OCR / 迁移 / 更新公告 / 截图
│   ├── BUILD.md
│   ├── PACKAGING.md
│   ├── CHANGELOG.md        #   1.0 → 1.1 更新公告
│   └── images/             #   README 截图与流程图
├── cmake/                  # 共享 CMake 脚本
├── README.md
├── LICENSE
└── .gitignore
```

</details>

## 文档

| 文档                                       | 内容                           |
| ---------------------------------------- | ---------------------------- |
| [`docs/CHANGELOG.md`](docs/CHANGELOG.md) | 1.0 → 1.1 更新公告（本版新增/修复/已知限制） |
| [`docs/BUILD.md`](docs/BUILD.md)         | 构建环境、依赖、构建命令与自检              |
| [`docs/PACKAGING.md`](docs/PACKAGING.md) | 发布包结构、打包步骤、打包后验证清单           |
| [`docs/OCR.md`](docs/OCR.md)             | Umi-OCR 放置/启动/回退、日志与验证方法     |
| [`docs/LICENSES.md`](docs/LICENSES.md)   | 项目许可证与第三方组件许可说明              |
| [`bridge/README.md`](bridge/README.md)   | MCP 桥接：14 工具、错误码、轮询、FAQ、踩坑   |
| [`docs/MIGRATION.md`](docs/MIGRATION.md) | 历史目录迁移记录                     |

## 常见问题

- **启动报 `0xC0000135` / 找不到 DLL**：3 个 `opencv_*.dll` 必须与 `AutoX.exe` 同目录；同时检查 VC++ 2015-2022 x64 运行库是否已安装。
- **每次都固定等 3 秒**：工作簿「配置表」的「启动延迟秒」为空会回退默认 3 秒；填 0（无人值守）或 1~3（手动切窗口）。
- **运行显示成功但目标没动**：坐标写死或目标变化（点空也算成功）；先截图定位/用窗口相对坐标，执行后截图验收。
- **MCP 报 `CONFIG_INVALID`**：检查 JSON 语法、顶层对象、`limits` 参数范围，以及 `workflows` 中是否存在重复或缺失的 `workflow_id`、缺少 `workbook` 或 `sheet` 等问题（可用 `autox_get_version` 查看 `config_error`）；修正配置后重启 Bridge。
- **MCP 报 `STATE_WRITE_FAILED`**：`runs\` 运行记录落盘失败（未受理）——检查目录权限，或在 `bridge.json` 配 `state_dir` 指向可写目录。
- **找不到工作表**：`sheet` 必须填工作表名（不是方案显示名，如「aa」→「任务_aa」）。
- **文本识别不可用**：安装 `Umi-OCR_Paddle`（安装器或手动），不装则自动用 Windows OCR。
- **工作簿打不开**：只支持 `.xlsx`（旧 `.xls` 请另存为 `.xlsx`）。

## 许可证

- 本项目使用 **GNU General Public License v3.0（GPL-3.0）** 发布（全文见仓库根 [`LICENSE`](LICENSE)）。
- 版权：Copyright (c) 2026 咕咕鸡。
- 你可以自由运行、学习、修改和再分发本软件，包括商业使用。再分发时须遵守 GPL-3.0 的相关条款，保留版权与许可声明；分发修改版时须注明修改及日期，并按 GPL-3.0 授权。分发二进制版本时，无论是否修改，均须按许可证规定的方式提供对应源代码或其获取途径。
- 第三方组件保留各自的版权与许可：Dear ImGui（MIT）、Umi-OCR（MIT）、OpenCV（Apache-2.0）、7-Zip 7zr（LGPL-2.1-or-later，内嵌于可选 OCR 安装器）；Umi-OCR 随附的运行时、模型及其他依赖分别适用其原始许可。详见 [`docs/LICENSES.md`](docs/LICENSES.md) 与 [`ui/third_party/imgui/LICENSE.txt`](ui/third_party/imgui/LICENSE.txt)。

## 致谢

感谢 Umi-OCR、Dear ImGui、OpenCV 等开源项目；本项目在长期迭代中由用户与 AI 协作完成。
