# 用脚本控制 TRAE CN 桌面端

在 macOS 上从终端或上层 AI 调度器打开指定项目，新建会话，提交提示词，监听运行和结束事件，取回最后一条回复。只依赖 Node.js 内置模块。实测环境为 macOS arm64、Node.js 24.18、TRAE CN 3.4.33，已登录，命令行可执行 `trae-cn`。

## 题卡工作台

在本仓库下运行 `npm start`，浏览器打开 [http://127.0.0.1:4327](http://127.0.0.1:4327)。服务只监听本机，无需安装第三方包。保持服务运行，关闭浏览器不影响排队。运行 `npm test` 可执行离线测试。

1. 点击 **导入项目**，粘贴项目目录和提示词 Markdown 文件的绝对路径，点击 **解析预览**。题号顶格书写，正文可跨行。支持加粗行或 Markdown 标题分组、组内重新编号和代码围栏。外层序号与常见难度标签仅用于题卡展示。预览会按题目顺序生成全局编号。
2. 点击 **派发题卡**。每次派发都会新建一批副本，不会立即调用模型。点击项目名切换批次。工作台使用 `~/.trae-auto/board/<项目名>-<批次短码>/<项目名>-01` 等独立目录。从第一份快照复制其余副本，跳过原始题库、.git、node_modules、.DS_Store 和原项目 .trae/hooks.json，并为副本生成本机监听配置。遇到符号链接或特殊文件时会取消本次复制。其他项目文件（包括可能存在的 .env）会随项目复制，请仅导入可交给 TRAE 处理的项目。
3. 首次可在 **查看详情 → 在 TRAE 中打开** 中提前检查副本。按需信任对应目录，打开 **设置 → Hooks → 项目 → 已配置的 Hooks**。保留沙箱模式。自动化不会代替用户授予权限。未启用时仍可提交，但可能收不到回复，导致队列暂停。
4. 在 **并发** 下拉框设置同时执行的题数，再点 **开始做题**、**开始所选** 或 **全部开始**。新安装默认 1 题，所有批次共享上限，设置保存在 `~/.trae-auto/board/settings.json`。例如选 3 题，前 3 张先启动，任意一张结束后按入队顺序补位。调高并发立即补位，调低会等当前任务自然结束后再补位。等待信任、等待操作、环境检查和监听也占用名额。每个做题任务超时 1 小时。
   - 每次开始和重新提交都会新建一个 TRAE CN 窗口和会话。**在 TRAE 中打开** 只做环境检查，不会将该检查窗口用作做题窗口。任务结束仍保留窗口供检查，已结束的窗口不占并发名额。
   - 单题卡显示排队位置、当前活动、用时和已收到的工具结束事件数。**开窗 → 提交 → 执行 → 收尾** 表示真实事件对应的阶段。收尾期间会核实结束信号和空闲状态。点击卡片查看副本路径、窗口标识、会话 ID、日志和回复。题卡标题仅用于导航，实际发送的是正文。
5. 等待审批时切回 TRAE 处理。异常、超时或仅收到空闲信号时暂停自动补位，其他已启动的题继续执行。先核查原窗口，必要时用 **继续监听**，确认任务停止后再考虑 **重新提交**。重新提交会复用当前副本，保留已有改动。**暂停排队** 不会中断正在执行的题。**停止监听** 也不会取消已发送给 TRAE 的任务。
6. `~/.trae-auto/board/board.json` 在本地保存题目、事件和回复。服务重启后不会自动提交任务，原执行中的题标记为待核实，原排队中的题回到待开始。移动本仓库或更换 Node 路径后需要同步更新副本的 Hook 命令。

示例题库

```md
**0-1代码生成**

1. 【困难】第一道题的正文
2. 【困难】第二道题的正文

**Feature迭代**

1. 【困难】第三道题的正文
```

## 单项目命令行用法

在这个仓库的根目录执行，先把变量换成你要操作的本机项目。为避免 TRAE 把请求路由到已有普通窗口，请先保存并关闭该项目的普通 TRAE 窗口。其他项目可以继续打开。

```sh
PROJECT="/绝对路径/目标项目"
node trae-auto.js init "$PROJECT"
node trae-auto.js doctor "$PROJECT" --timeout 60
```

1. `init` 只新建目标项目的 `.trae/hooks.json`。已有文件时会拒绝覆盖。可用 `node trae-auto.js hooks` 打印配置，把每个事件的数组追加到已有配置。命令使用本机 Node 和本仓库脚本的绝对路径，避免将这些本地路径提交给团队。移动仓库或更换 Node 后需更新。
2. `doctor` 打开扩展开发宿主，检查窗口、工作区和所需命令，不调用模型。只信任你检查过的项目。若窗口处于受限模式，从状态栏进入「工作区信任」检查当前目录。仅在确认后选择信任当前文件夹。
3. 打开 TRAE 设置（⌘,），选择 **Hooks → 项目 → 已配置的 Hooks**，核对命令并启用。实测保留「沙箱运行」即可，无需修改全局设置。可再次运行 doctor，检查 `trusted` 和 `idle`。doctor 无法确认项目 Hook 的开关，首次接入建议做一次回显。

## 提交和监听

```sh
node trae-auto.js run "$PROJECT" '只回复 OK，不使用工具，不读写文件。' --timeout 120
```

每次 run 新建一个会话，使用 TRAE 当前智能体、模型和权限，可能消耗额度。上层 AI 可用标准输入传多行文本，避免将内容拼接进 Shell 命令。下方 watch 只接收后续状态和事件，不能回放已结束的回复。

```sh
node trae-auto.js run "$PROJECT" - --timeout 900 < prompt.txt
node trae-auto.js watch "$PROJECT" '替换为提交时返回的sessionId' --timeout 600
```

程序向标准输出逐行写 JSON。使用子进程调用时，分别传递参数、不启用 Shell，按行解析 stdout，同时检查退出码和 stderr。下方是第二次实测的精简事件，省略时间、路径和会话 ID。

```jsonl
{"event":"opening"}
{"event":"connected","trusted":true}
{"event":"submitted"}
{"event":"state","status":"Running","idle":false}
{"event":"hook","name":"UserPromptSubmit"}
{"event":"hook","name":"Stop"}
{"event":"hook","name":"Notification","type":"idle_prompt"}
{"event":"state","status":"WaitingInput","idle":true}
{"event":"finished","text":"TRAE_COLD_OK","notified":true}
```

| 信号 | 含义及处理 |
| --- | --- |
| waiting_trust | 等待工作区信任，信任后自动发送。取消请先 Ctrl+C |
| submitted | 已拿到 sessionId。保存该 ID，后续按会话过滤，避免重复提交 |
| state | 会话状态或窗口空闲状态变化，约每 400 ms 查询一次 |
| hook | 工具开始、结束和模型输出等。toolError 仅检查常见错误字段，允许智能体自行恢复 |
| needs_input | 需要用户审批、回答问题或审阅，程序继续等待，保留 TRAE 的权限控制 |
| finished · 0 | 同一会话收到 Stop 或 idle_prompt，且 WaitingInput 和窗口空闲持续至少 2 秒。text 来自 Stop，只有通知时可能缺失 |
| idle_unverified · 3 | 见过活动但只观察到空闲，缺少结束证据。先检查项目 Hook、运行日志和界面 |
| error · 1 | 窗口忙、接口缺失、命令报错、异常状态或扩展断开等 |
| timeout · 124 | 启动或运行超过总时限，默认 600 秒 |
| detached · 130 / 143 | Ctrl+C 或收到 SIGTERM，退出监听 |

**结束只表示本轮对话已停止输出。** 上层 AI 应根据回复、测试退出码和实际文件变更验收任务。网络异常、额度耗尽、用户中止等不一定有独立错误事件，可能表现为空闲未核实或超时。断线或超时不会终止 TRAE 中已提交的任务，检查原窗口或 watch 后再决定是否重试。

## 实现和边界

- [控制器](trae-auto.js) 在 `~/.trae-auto` 下按项目真实路径分配独立的扩展目录和 Unix socket。每个项目同时只允许一个控制器。工作台提交使用 `run --fresh`，每次在 `~/.trae-auto/windows/<窗口ID>/` 生成唯一的单目录工作区文件和扩展目录。控制器在发送提示词前校验窗口 ID 与项目真实路径。继续监听使用 `watch --window <窗口ID>`，原窗口关闭时会报错，不会重发。只在控制器运行时监听，没有开放 TCP 端口。输出可能包含模型回复，请按项目隐私要求保管。仅在可信的本地用户环境运行。
- [扩展](bridge/extension.js) 通过 `trae-cn --mode ide -n --extensionDevelopmentPath=...` 加载，校验单根目录和窗口空闲状态。使用未公开的 `icube.chat.sendToAgentNonBlocking`、`icube.chat.getSessionRunningStatus`、`icube.chat.getWindowTaskState`。升级 TRAE 后先用 doctor 和回显验证。修改扩展后关闭对应开发宿主，再重新启动。无需永久安装插件。
- [Hook](hook.js) 通过标准输入读取官方事件，过滤掉提示词、工具输入和原始工具输出，只将事件摘要和最终回复送给本机监听器。参考 [TRAE 官方 Hook 配置](https://docs.trae.cn/ide_hook-configuration-reference) 和 [启用说明](https://docs.trae.cn/ide_automate-actions-with-hooks)。
- [状态判断](monitor.js) 同时检查会话 ID、Hook 和窗口空闲状态。未知会话实测也会返回 WaitingInput。Stop 可被其他 Hook 阻断，多个 Hook 或其他并发任务可能影响判断。建议一个窗口只运行一项任务。没有配置 Hook 也可以发送和轮询，但无法可靠取回回复。
- 退出时关闭相应扩展开发宿主即可停止扩展轮询。停用时在目标项目关闭相应 Hook，移除自己添加的配置。异常强制结束后如有残留 socket，先确认没有同项目监听进程。

## 验证记录

并发版本使用两个空项目做了三次 `doctor --fresh` 实机检查，其中一个项目重复打开。三个窗口和扩展宿主进程均不同。跨批次并发、动态补位、进度事件和拒绝旧窗口使用离线测试覆盖，没有并发提交真实题库。

两次简单回显均在临时目录中实测通过。已有窗口约 9 秒返回 TRAE_AUTO_OK，关闭项目窗口后从命令启动约 21 秒返回 TRAE_COLD_OK。两次 sessionId 不同，均收到 Stop 和 idle_prompt。另验证了两个目录分别连接和不存在的会话超时。工具失败、待审批和断线分支使用模拟数据验证，未对真实业务项目执行任务。

```sh
node --test automation.test.js
```
