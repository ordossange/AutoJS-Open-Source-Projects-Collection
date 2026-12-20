# AutoXBridge 使用说明

> 大白话：AI 客户端通过 MCP 调用本程序，本程序再驱动同机的 AutoX.exe 去「跑整张任务表」或「做单个鼠标键盘动作」；本文说明怎么装、怎么配、怎么调、出问题怎么排查。

## 1. 它是什么

AutoXBridge.exe 是一个 **MCP（Model Context Protocol）服务端**，通过标准输入输出（stdio）与 AI 客户端通信。它把 AI 的请求转换成对 AutoX 引擎的调用：

```
AI 客户端 ──MCP(stdio JSON-RPC)──> AutoXBridge.exe
                                      ├─ 整表：AutoX.exe --sheet <表名> <工作簿> --result-file ...
                                      ├─ 原子动作：AutoX.exe --exec-action <动作> --param <参数> --result-file ...
                                      ├─ 感知：Bridge 自己截图 / 枚举窗口
                                      └─ 状态/审计：runs/、audit/、SQLite 不依赖
```

- **AI（大脑）**：思考、看截图识别、决定下一步、验收结果。
- **Bridge（执行层）**：校验、排队、调用 AutoX、返回回执、记录审计。
- **AutoX 引擎（双手）**：执行鼠标/键盘/识别/整表流程。

## 2. 环境要求

- Windows 10/11 x64。
- AutoX 引擎：`AutoX.exe`（Release 构建，需支持 `--sheet`、`--exec-action`、`--result-file`）。
- Bridge 与 AutoX 必须在**同一个已登录的 Windows 桌面会话**（需要真实鼠标键盘的桌面）。
- Bridge 需要对状态目录（默认 `Bridge.exe 所在目录` 下的 `runs\`、`audit\`）**有写权限**；受限环境（Program Files、DSH 沙箱只允许写工作区）请用 `state_dir` 指到可写目录。
- 无需 Python/Node 运行时（Bridge 为独立 exe）。

## 3. 编译与部署

### 3.1 编译

```powershell
cd <AutoX 仓库>\bridge
cmake -B build -G "Visual Studio 17 2022" -A x64
cmake --build build --config Release
```

产物：`bridge\build\Release\AutoXBridge.exe`。

### 3.2 目录结构（部署后）

```
AutoXBridge.exe        程序本体
bridge.json           配置（不存在时用默认值并打印提示）
runs\                 运行记录（默认在 exe 目录，可由 state_dir 重定向；每次运行一个子目录）
audit\                审计日志（默认在 exe 目录，可由 state_dir 重定向；audit-YYYYMMDD.jsonl）
```

> 目录位置默认以 **Bridge.exe 所在目录** 为根，与启动时的工作目录（cwd）无关；只读部署请配置 `state_dir`。

### 3.3 配置 bridge.json

```json
{
  "engine_path": "engine\\AutoX.exe",
  "state_dir": "",
  "allowed_dirs": [],
  "limits": {
    "action_timeout_ms": 30000,
    "run_timeout_ms": 1800000,
    "shot_max_side": 1280,
    "shot_quality": 75
  },
  "workflows": [
    {
      "workflow_id": "daily_report_fill",
      "name": "日报填写",
      "description": "示例：填写日报",
      "enabled": true,
      "workbook": "C:\\AutoX任务\\报表模板.xlsx",
      "sheet": "日报填写"
    }
  ]
}
```

| 字段 | 含义 |
| --- | --- |
| `engine_path` | AutoX.exe 路径。**可写相对路径（相对于 Bridge.exe 所在目录，与 cwd 无关）**，发布包写 `engine\\AutoX.exe` 即可；留空时自动按 同目录 → engine\ → ..\engine\build\Release → ..\..\engine\build\Release 查找 |
| `state_dir` | 运行记录/审计的根目录（`runs\`、`audit\` 都会建在它下面）；默认空 = Bridge.exe 所在目录；只读/沙箱环境指向可写目录（如 `C:\\AutoX_state`） |
| `allowed_dirs` | `autox_run_sheet` 允许的工作簿目录（前缀匹配，规范化后比较；**登记方案不受此限制**） |
| `limits.action_timeout_ms` | 单个原子动作超时（默认 30000） |
| `limits.run_timeout_ms` | 整表运行超时（默认 1800000 = 30 分钟；超时标 `unknown`） |
| `limits.shot_max_side` / `shot_quality` | 截图默认长边/JPG 质量 |
| `workflows[]` | 已登记方案：`workflow_id`（调用用）、`workbook`、`sheet`、`enabled` |

> **配置写错会直接报错**：`bridge.json` 解析失败（少引号/多逗号/顶层不是对象）时，Bridge 不再静默回退到 0 个方案；`autox_list_workflows` / `autox_run_workflow` / `autox_run_sheet` 会返回 `CONFIG_INVALID`，stderr 也会打印具体原因。改完配置要**重启 Bridge**。
>
> 注意：`sheet` 必须填**工作表名**。AutoX UI 里方案名可能带前缀（例如方案显示「aa」，工作表实际叫「任务_aa」），填错会以 `ENGINE_EXIT_NONZERO` 失败，`log_ref` 里写「找不到工作表」。

## 4. 接入 AI 客户端（MCP）

### 4.1 通用 MCP 客户端配置

在客户端的 MCP 配置里加一个 stdio server：

```json
{
  "mcpServers": {
    "autox": {
      "command": "C:\\AutoX\\MCP\\AutoXBridge.exe"
    }
  }
}
```

### 4.2 Claude Desktop 示例

编辑 `%APPDATA%\Claude\claude_desktop_config.json`：

```json
{
  "mcpServers": {
    "autox": {
      "command": "C:\\AutoX\\MCP\\AutoXBridge.exe"
    }
  }
}
```

重启客户端后，工具列表里会出现 `autox_*` 共 14 个工具。

### 4.3 手动测试（可选）

用 PowerShell 模拟一次请求（把 `<发布目录>` 换成实际路径）：

```powershell
$exe = '<发布目录>\MCP\AutoXBridge.exe'
'{"jsonrpc":"2.0","id":1,"method":"initialize","params":{"protocolVersion":"2024-11-05","capabilities":{},"clientInfo":{"name":"test","version":"0.1"}}}' |
    & $exe
```

能返回 `serverInfo` 即说明 MCP 正常。注意：Bridge 的 stdout 只输出协议消息，诊断信息在 stderr。

## 5. 典型调用流程

### 5.1 跑一张预登记的任务表（推荐）

```
1. autox_list_workflows {}                      → 拿到 workflow_id 列表（isError 时先处理，不要继续）
2. autox_run_workflow {workflow_id, request_id}  → 返回 run_id（异步）
3. autox_get_status {run_id}                     → 轮询直到 succeeded/failed/cancelled/unknown
4. 读取 status.result / status.error / status.log_ref
```

**客户端轮询的正确写法**（反馈里「run_id 为空仍空转 60 次」就是缺了这些判断）：

```python
r = call("autox_run_workflow", {"workflow_id": wid, "request_id": rid})
if r.get("isError"):
    handle(r["error"]["code"])          # CONFIG_INVALID / STATE_WRITE_FAILED / BLOCKED ... 立即终止
    return
run_id = r.get("run_id")
if not run_id:                          # 没受理就没有 run_id，不要再轮询
    return
deadline = now + 600                    # 总超时：给整表留足时间，别用固定 60 次
interval = 0.5
while now < deadline:
    s = call("autox_get_status", {"run_id": run_id})
    if s.get("isError"):
        break
    if s["status"] in ("succeeded", "failed", "cancelled", "unknown"):
        break
    sleep(interval)
    interval = min(interval * 1.5, 5.0)  # 自适应间隔，别每 1 秒盲查
```

- 同一 `request_id` 重复提交会返回原 `run_id`（`deduplicated=true`）；内容不同则 `REQUEST_CONFLICT`。
- 任务按提交顺序**串行执行**（单队列），不会同时操作鼠标键盘。
- 运行记录落盘 `runs/<run_id>/run.json`，重启后仍可查询。

### 5.2 直接指定工作簿+工作表

```json
{ "workbook": "D:\\AutoX任务\\报表模板.xlsx", "sheet": "日报填写", "request_id": "req-001" }
```

工作簿必须位于 `allowed_dirs` 下（`autox_run_sheet` 只按允许目录放行；已登记方案请走 `autox_run_workflow`）。

### 5.3 AI 逐步操作（原子动作）

```
1. autox_screenshot {}                                  → 图片 + snapshot/region/scale
2. autox_windows {} 或 autox_active_window {}            → 找目标窗口/句柄
3. autox_click {x, y} / {window, x, y} / {count: 2}      → 点击（count=2 双击）
4. autox_type_text {text} / autox_press_key {keys}       → 输入/快捷键
5. autox_screenshot {window}                             → 验收
```

坐标使用**屏幕物理像素**；若传了 `window`，则 `x/y` 相对于窗口左上角。

> **不要写死屏幕绝对坐标**：桌面图标、分辨率、窗口位置任一变化即失效，而且失败是**静默的**——动作已派发、Bridge 仍返回 `succeeded`，只是点空了。每轮操作前先 `autox_screenshot` 定位（或用 `window` 相对坐标 + `autox_windows` 取句柄），执行后再截图验收。

## 6. 工具参考（14 个）

### 6.1 管理与查询

| 工具 | 参数 | 说明 |
| --- | --- | --- |
| `autox_get_version` | 无 | 返回 Bridge 版本、引擎路径、引擎是否存在 |
| `autox_list_workflows` | 无 | 列出已启用方案 |
| `autox_get_status` | `run_id` | 返回状态、退出码、result、error、log_ref、output_tail |

### 6.2 整表运行

| 工具                   | 参数                                      | 说明           |
| -------------------- | --------------------------------------- | ------------ |
| `autox_run_workflow` | `workflow_id`（必填）、`request_id`（可选）      | 提交预登记方案，异步执行 |
| `autox_run_sheet`    | `workbook`、`sheet`（必填）、`request_id`（可选） | 直接指定工作簿+工作表  |

### 6.3 取消/停止

| 工具 | 参数 | 说明 |
| --- | --- | --- |
| `autox_cancel` | `run_id` | **只取消排队任务**；运行中返回 `RUN_ALREADY_STARTED` |
| `autox_stop` | `run_id` | 停止运行中任务：终止引擎并确认退出后记 `cancelled` |

### 6.4 感知（只给原始数据，识别交给 AI）

| 工具 | 参数 | 说明 |
| --- | --- | --- |
| `autox_screenshot` | `region?{x,y,w,h}`、`window?`、`max_side?`、`quality?` | 返回 JPG 图片 + `snapshot_id/region/scale/ts` |
| `autox_windows` | 无 | 可见窗口列表（标题/进程/PID/矩形/是否前台） |
| `autox_active_window` | 无 | 当前前台窗口 |

### 6.5 原子动作

| 工具 | 参数 | 说明 |
| --- | --- | --- |
| `autox_click` | `x`、`y`（必填）、`window?`、`button?`、`count?` | 点击/双击（`count:2`）；`button` 支持 left/right/middle |
| `autox_type_text` | `text`（必填） | Unicode 文本输入（不支持含双引号的文本） |
| `autox_press_key` | `keys`（必填，数组或 `ctrl+s` 字符串） | 组合键，如 `["ctrl","s"]` |
| `autox_wait` | `ms`（必填，0–60000） | 本地等待 |

## 7. 状态与错误

### 7.1 运行状态

| 状态 | 含义 | AI 处理建议 |
| --- | --- | --- |
| `queued` | 已受理，排队中 | 稍后查询；可 `autox_cancel` |
| `running` | 引擎执行中 | 稍后查询；可 `autox_stop` |
| `succeeded` | 引擎退出码 0 且结果文件 ok；**只代表动作已派发/流程跑完，不代表命中了目标**（点空也算成功） | 检查 result，必要时截图验收 |
| `failed` | 启动失败/退出码非 0/桌面锁被占 | 按 error.code 处理 |
| `cancelled` | 排队取消或停止 | 保留记录 |
| `unknown` | 超时或缺少结果证据 | 回读确认，**不要自动重试** |
| `failed`（`ENGINE_NOT_STARTED`） | 上次 Bridge 在启动引擎前被终止（无 `output.log`/`result.json`） | 未执行任何桌面操作，可安全用原 `request_id` 重试 |

### 7.2 常用错误码

| 错误码 | 含义 | 是否重试 |
| --- | --- | --- |
| `INVALID_INPUT` | 必填参数缺失/类型错/越界 | 修正后重试 |
| `WORKFLOW_NOT_FOUND` | 方案不存在或未启用 | 否 |
| `WORKBOOK_NOT_FOUND` | 工作簿文件不存在 | 修正路径后重试 |
| `ENGINE_EXIT_NONZERO` | 引擎退出码非 0（工作表不存在/配平失败等，详见 log_ref） | 查日志修正后重试 |
| `BLOCKED` | 工作簿不在 `allowed_dirs` | 否 |
| `REQUEST_CONFLICT` | 同一 `request_id` 内容不同 | 换 request_id |
| `RUN_NOT_FOUND` | 运行编号不存在 | 否 |
| `RUN_ALREADY_STARTED` | 运行中任务不能用 cancel | 用 `autox_stop` |
| `STATE_WRITE_FAILED` | 运行记录落盘失败（未受理） | 修复目录或配置 `state_dir` 后重试 |
| `CONFIG_INVALID` | `bridge.json` 解析失败/字段非法，Bridge 拒绝登记与运行 | 修正配置后重启 Bridge |
| `STOP_FAILED` | 停止请求未确认（TerminateProcess/等待退出失败），任务可能仍在运行 | 重试 `autox_stop` 或等待结束 |
| `DESKTOP_BUSY` | 另一个引擎正持有桌面执行锁 | 稍后重试 |
| `ENGINE_TIMEOUT` | 整表超时（结果可能已写入） | 先回读确认 |
| `ENGINE_START_FAILED` | 引擎启动失败（常见 0xC0000135 = 缺 OpenCV DLL） | 查 log_ref，补齐引擎目录 DLL |
| `ENGINE_NOT_STARTED` | Bridge 退出时引擎尚未启动（重启恢复时判定） | 未执行任何操作，可重试 |
| `ACTION_TIMEOUT` / `ACTION_FAILED` | 动作超时/失败 | 视情况 |
| `WINDOW_NOT_FOUND` / `NO_ACTIVE_WINDOW` | 窗口不存在/无前台窗口 | 修正参数 |
| `UNSUPPORTED_TEXT` | 文本含双引号 | 改用不含双引号的文本 |
| `UNKNOWN_TOOL` | 工具名不存在 | 否 |

### 7.3 并发与锁

- Bridge 单实例（命名互斥体）；第二个实例启动即失败。
- 整表任务由**单个队列串行执行**；整表与原子动作都依赖 AutoX 引擎自身的**桌面执行锁**（`Global\AutoX_DesktopInput`）。
- 锁由引擎持有到进程退出：即使 Bridge 退出，旧引擎仍会持锁，新任务会得到 `DESKTOP_BUSY`，直到旧引擎结束。

## 8. 日志与审计

- 每次运行的输出：`runs\<run_id>\output.log`（引擎 stdout/stderr）。
- 结果文件：`runs\<run_id>\result.json`（整表）或 `action_result.json`（原子动作）。
- 运行记录：`runs\<run_id>\run.json`（重启恢复用）。
- 审计：`audit\audit-YYYYMMDD.jsonl`（每次工具调用一条）。
- 以上 `runs\`、`audit\` 默认在 Bridge.exe 所在目录；配置 `state_dir` 后落在 `<state_dir>\runs`、`<state_dir>\audit`。
- Bridge 诊断：stderr。

## 9. 常见问题（FAQ）

**Q1：工作表不存在/引擎报「找不到工作表」？**
UI 显示的是方案名，工作表名可能不同（如「aa」→「任务_aa」）。`autox_run_sheet` 或 `bridge.json` 的 `sheet` 必须填**工作表名**；填错时任务会以 `ENGINE_EXIT_NONZERO` 失败，`log_ref` 里会写明「找不到工作表 "xxx"」。

**Q2：提交后一直是 queued？**
前面有任务在运行（串行队列）。用 `autox_get_status` 看前一个任务；或 `autox_cancel` 取消排队中的本任务。

**Q3：报 `DESKTOP_BUSY`？**
有另一个 AutoX 引擎正在执行（可能是上一个 Bridge 退出后仍在跑的引擎）。等它结束再重试；不要强行启动第二个任务。

**Q4：重启 Bridge 后任务变 `unknown`？**
上次运行中 Bridge 退出/超时，结果未确认。`runs\<run_id>\result.json` 若存在会按实际结果恢复；否则需人工回读确认后再决定是否重跑。

**Q5：`STATE_WRITE_FAILED`？**
`runs` 目录不可写（权限/磁盘满/目录被改名）。修复后重试；该请求未被受理。

**Q6：AI 客户端调用超时？**
MCP 工具调用是同步的（整表提交立即返回，轮询用 `autox_get_status`）。若客户端对单次调用有短超时，长任务请用「提交 + 轮询」方式，不要等 `autox_run_workflow` 返回完成。

**Q7：中文/emoji 乱码？**
Bridge 内部 UTF-8；MCP 消息按一行一条 JSON。字符串 id/中文原样回显。PowerShell 控制台若显示乱码，是控制台编码问题（`chcp 65001` 可改善）。

**Q8：在 DSH/受限沙箱里运行，提交报 `STATE_WRITE_FAILED`？**
沙箱通常只允许写工作区，而 Bridge 默认在 exe 同级写 `runs\`、`audit\`。在 `bridge.json` 里配置 `state_dir` 指向工作区内目录（例如 `"state_dir": "C:\\你的工作区\\autox_state"`），或给 Bridge 所在目录写权限。
注意：**审计日志也在同一个目录**——目录不可写时，除了提交失败，`audit\*.jsonl` 也会一并缺失（事后查不到这次调用）。

**Q9：客户端脚本在别人电脑上跑不起来？**
常见三种环境问题（Bridge 本身不依赖这些）：
1. **执行策略拦脚本**：报「无法加载文件…在此系统上禁止运行脚本」→ 用 `powershell -ExecutionPolicy Bypass -File xxx.ps1`，或 `Set-ExecutionPolicy -Scope CurrentUser RemoteSigned`。
2. **老版 PowerShell 缺属性**：Windows PowerShell 5.1 没有 `StandardInputEncoding`（那是 PowerShell 7 的）→ 脚本先判断 `$PSVersionTable.PSVersion.Major -ge 7` 再赋值。
3. **中文路径变乱码**：PS 5.1 会把**无 BOM 的 UTF-8 脚本**按 ANSI 读，中文路径读坏后报「找不到文件」但 `Test-Path` 又是 True → 脚本保存为 **UTF-8 with BOM**。
另外 `%TEMP%` 在不同环境可能被重定向（脚本里用 `[IO.Path]::GetTempPath()`，不要写死路径）。

**Q10：轮询最后一次还看到 `running`，过一两秒才 `succeeded`？**
结果刚写盘、脚本查询正好错开（自适应间隔到上限时更明显），属正常收尾延迟。收到 `running` 后可用 0.5s 短间隔再确认一次；不要用「固定 60 次 × 1s」的写法（对长任务会提前放弃）。

## 10. 限制与安全

- 首版**仅本机 stdio**，无远程 HTTP/鉴权；远程适配计划第二版。
- 未实现：危险动作二次确认（`NEED_CONFIRM`）、进程/窗口级白名单、审计查询工具。
- 输入文本暂不支持双引号（引擎参数串限制）。
- `autox_click` 的按键枚举按 0/1/2=左/右/中实现（与动作库 `mouse_button` 枚举核对后如需调整，改 Bridge 映射即可）。
- **Bridge 不校验点击目标语义**：坐标点空也返回 `succeeded`，验收必须靠截图/窗口检查。
- 截图可能含敏感信息：远程/云端使用前需脱敏或仅本机使用。

## 11. 版本记录

| 版本 | 内容 |
| --- | --- |
| 0.1.0 | 首版：14 工具、整表异步、单实例、截图/窗口、原子动作 |
| 0.2.0 | 按验收报告修复：单队列串行、cancel/stop 分离、去重键、重启恢复持久化、参数校验、超时 unknown、emoji 代理对 |
| 0.2.1 | 桌面执行锁改由引擎持有（覆盖引擎生命周期，防新旧引擎重叠）；运行记录落盘失败返回 `STATE_WRITE_FAILED` |
| 0.2.2 | 发布包可移植性：相对 engine_path、content.text 统一 JSON、无 output.log 判 `ENGINE_NOT_STARTED`、`CONFIG_INVALID` 配置校验、`state_dir` 可重定向 |

## 12. 快速开始清单

1. 编译 Bridge（第 3.1 节），确认 `AutoXBridge.exe` 存在。
2. 编辑 `bridge.json`：`engine_path` 指向 AutoX.exe；登记 `workflows`（`workbook` + `sheet` 用**工作表名**）；受限环境配置 `state_dir`。
3. 在 AI 客户端配置 MCP server 指向 `AutoXBridge.exe`。
4. 让 AI 先调 `autox_list_workflows` 确认方案可见（返回 `CONFIG_INVALID` 说明配置写错）。
5. 调 `autox_run_workflow` 提交，轮询 `autox_get_status` 直到终态（先判 isError，见第 5.1 节示例）。
6. 如需逐步操作，先 `autox_screenshot` 看界面，再 `autox_click` / `autox_type_text` / `autox_press_key`，最后截图验收。
7. **把工作簿「配置表」的「启动延迟秒」填 0**：模板为空时引擎默认等 3 秒，每次运行白耗 3 秒。

## 13 使用注意事项

> 大白话：这一节是把实际使用中容易踩的点集中列出来，照着做能少走弯路。

### 13.1 配置与登记

1. **`sheet` 必须填工作表名，不是方案名。** AutoX UI 里方案下拉框显示的名字可能被加上前缀（例如方案「aa」实际保存在工作表「任务_aa」）。填成方案名会以 `ENGINE_EXIT_NONZERO` 失败，`log_ref` 里写「找不到工作表 "aa"，不回退第一张」。登记前用 Excel/UI 确认准确的工作表名。
2. **改动 `bridge.json` 后要重启 Bridge 才生效**（配置在启动时加载一次）。
3. **`autox_run_sheet` 的工作簿必须在 `allowed_dirs` 内**；已登记方案用 `autox_run_workflow`，两条路不要混用。
4. **工作簿被 UI 打开且未保存时，引擎读的是磁盘旧内容**：先在 UI 里保存，再触发。
5. **发布前把配置表「启动延迟秒」填 0**：模板配置表为空时引擎默认等 3 秒，每次运行白耗 3 秒；桥接/无人值守场景不需要「留时间切窗口」，填 0 即可。
6. **Bridge 单实例**：同时只允许一个 `AutoXBridge.exe`；第二个启动直接失败（返回码 1），MCP 客户端多开时注意。
7. **`request_id` 是跨重启持久的去重键**：同一 `request_id` 重发会返回原 `run_id`（`deduplicated=true`），**即使 Bridge 重启过**。重跑或换数据时要换新的 `request_id`，否则会以为「没执行」。
8. **同一 `request_id` 不能跨工具/工作簿/页签复用**：内容不同会返回 `REQUEST_CONFLICT`；`autox_run_sheet` 与 `autox_run_workflow` 算不同工具。

### 13.2 运行时

9. **整表任务严格串行**：后提交的任务一直 `queued`，直到前一个结束；不要因为「没动」重复提交。
10. **桌面执行锁由引擎持有到引擎退出**：Bridge 退出/崩溃不会释放锁。旧 Bridge 留下的引擎还在跑时，新任务会得到 `DESKTOP_BUSY`，**等它结束再重试**；不要强杀。
11. **`autox_stop` 只对它自己进程里记录的运行有效**：Bridge 重启后恢复的旧 run（`unknown`）没有活动进程可终止，只能等旧引擎自己结束或人工处理。
12. **`unknown` 不要自动重试**：超时/结果不确定时可能已经写入了目标系统，先回读确认；确认未写入后再用新 `request_id` 提交。
13. **`autox_cancel` 只取消排队任务**：运行中会返回 `RUN_ALREADY_STARTED`，要停止请用 `autox_stop`。
14. **运行记录落盘失败会直接拒绝**：`runs` 目录不可写时返回 `STATE_WRITE_FAILED`（没有 `run_id`），修复目录后重试。
15. **`runs` 目录可以删，但会丢失重启恢复能力**：删掉后 Bridge 启动会自动重建空目录；已删的运行记录无法再查询。
16. **超时设置（`run_timeout_ms`）改完需重启 Bridge**；超时后任务标 `unknown` 且 `retryable=false`，保留 `log_ref` 供排查。

### 13.3 原子动作与截图

17. **截图坐标是「屏幕物理像素」，但截图本身可能被缩放**：`autox_screenshot` 返回 `region` 和 `scale`；AI 在缩略图上量出的坐标要按 `scale` 换算回物理像素（例如 2560×1440 截成 1600×900，scale=0.625，图上 (215,271) → 屏幕 (344,434)）。
18. **禁止在方案/脚本里写死屏幕绝对坐标**：桌面图标、分辨率、窗口位置任一变化即失效，且失败是静默的（动作派发成功、状态 `succeeded`、实际点空）。每轮操作前先 `autox_screenshot` 定位，或用 `window` 相对坐标 + `autox_windows` 取句柄；执行后必须截图/窗口验收。
19. **`type_text` 不支持含双引号 `"` 的文本**（引擎参数串限制），会返回 `UNSUPPORTED_TEXT`；含 `_` 或空格时 Bridge 会自动加引号，无需处理。
20. **`autox_click` 的 `count:2` 是双击**；`button` 只支持 `left/right/middle`（0/1/2 映射）。
21. **动作是真实操作**：点击/输入会作用于当前前台窗口；调用前确保目标窗口在前台（`autox_active_window` 可查），动作执行中不要抢鼠标键盘。

### 13.4 测试与调试

22. **`test_acceptance.py` 会清空 `runs` 下的测试记录、创建 `test_acceptance.xlsx`、并真实操作记事本**：不要在正式环境直接跑；它适合在干净测试机验证。
23. **旧 `request_id` 会命中原 run**：复测脚本若沿用固定 id（如 `rep-1`、`ab-b`）会拿到上次的旧结果，看起来像「没执行/状态不对」——测试前清 `runs` 或每次用新 id。
24. **PowerShell 直接给 `python -c` 传中文参数会乱码**：中文表名/路径请写进 `.py` 文件（UTF-8）再运行，或改用 `chcp 65001`。
25. **不要用 PowerShell heredoc（`<<`）**：Windows PowerShell 不支持，会报「缺少文件规范」；用 `python 脚本.py` 或临时文件。
26. **查看引擎日志**：`runs\<run_id>\output.log`；`log_ref` 字段直接给出路径。报「找不到工作表/配平失败」时先看这里。

## 14 踩坑记录（持续补充：本地实施 + 其他电脑反馈）

> 大白话：下面都是真实发生过的，不是假设；遇到相似现象先对照这里。以后遇到新踩坑也继续补进这张表。

| 现象 | 原因 | 处理 |
| --- | --- | --- |
| `-check --sheet aa` 退出码 1、输出「找不到工作表 "aa"」 | 把 UI 方案名当成了工作表名；UI 保存为「任务_aa」 | 用真实工作表名登记/调用 |
| 提交后返回旧 `run_id`、状态是上次的 | `request_id` 持久化去重，跨重启仍命中 | 换新 `request_id` 或清 `runs`（仅测试环境） |
| 旧 Bridge 退出后，新 Bridge 提交报 `DESKTOP_BUSY` | 旧引擎还没结束、仍持有桌面锁（这是预期保护） | 等旧引擎结束；不要强杀/重复提交 |
| 双击没点中，打开了别的图标 | 桌面图标位置变了/绝对坐标过期 | 先 `autox_screenshot` 定位，再用窗口相对坐标或新坐标 |
| 截图 1600×900，按图点偏 | 截图被缩放，图上坐标不是物理像素 | 用 `scale` 换算：物理 = 图上坐标 ÷ scale |
| `runs` 目录改名后提交仍返回 run_id | 旧实现忽略落盘失败（0.2.1 已修） | 升级到 0.2.1+；失败会返回 `STATE_WRITE_FAILED` |
| `python -c "…中文…"` 报找不到工作表/KeyError | PowerShell 向 python 传中文参数编码丢失 | 中文写进 .py 文件（UTF-8）运行 |
| `python - <<'PY'` 报「缺少文件规范」 | Windows PowerShell 不支持 heredoc | 用脚本文件或 `-c` 单行 |
| 测试脚本 `ab-a` 显示 succeeded（应为 running） | 上次测试的 `runs` 记录被恢复、同 `request_id` 命中去重 | 测试前清 `runs` 目录 |
| AA 脚本只跑「等待」没有双击 | 当时登记的是我建的占位等待表，不是用户的 `任务_aa` | 登记真实工作表 |
| 运行记录重启后变 `unknown` | Bridge 退出时任务状态无法确认 | 查 `runs\<id>\result.json`；有结果按结果恢复，没有则回读确认 |
| `list_workflows` 返回空、stderr「配置解析失败」 | `bridge.json` 少/多一个引号 → 旧版静默回退 0 方案 | 升级到 0.2.2+（返回 `CONFIG_INVALID`）；用 JSON 校验工具检查配置 |
| 两次运行都 `succeeded`，但截图前后一致 | 方案坐标 (50,708) 落在空桌面：坐标写死，且点空也算成功 | 改为截图定位/窗口相对坐标；验收靠截图而非状态码 |
| 脚本报「在此系统上禁止运行脚本」 | Windows 默认执行策略拦截 `.ps1` | `-ExecutionPolicy Bypass -File`，或改 CurrentUser 策略 |
| 脚本报 `StandardInputEncoding cannot be found` | 机器只有 Windows PowerShell 5.1，没有 PowerShell 7 才有的属性 | 先判断 PS 版本再赋值 |
| 中文路径「找不到文件」但 `Test-Path` 为 True | PS 5.1 按 ANSI 读无 BOM 的 UTF-8 脚本，中文路径变乱码 | 脚本保存为 UTF-8 with BOM |
| 第一次提交 `STATE_WRITE_FAILED`，且审计日志整段缺失 | 会话只允许写工作区，Bridge 默认把 `runs\`/`audit\` 写在 exe 目录 | 配 `state_dir` 到工作区；注意审计也在同一目录 |
| 轮询最后一次仍 `running`，1~2 秒后才 `succeeded` | 结果落盘与查询错开（自适应间隔到上限更明显） | 收到 `running` 后短间隔确认一次，或接受收尾延迟 |
