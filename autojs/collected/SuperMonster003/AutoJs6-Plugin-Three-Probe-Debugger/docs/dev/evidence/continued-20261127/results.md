# 客户端自己的继续与单步不再收到 `continued` (probe-continued, 2026-11-27)

维护者 2026-11-27 18:50 拍板 Q232 = A (插件不转发), Q233 = 保持现状. 派生决策 T307 - T309, 新待决 Q234, 见 ROADMAP.

## 环境

- Sony G8441 (BH900ASK9E, Android 9). 宿主 AutoJs6 6.8.1 debug (6642, 2026-11-22 的开发构建, c9a3a53fc 之前; probe-ts-step 临时换过后于 2026-11-27 18:37 装回), 本卡片没有更换. 所以 TypeScript 样例用文件启动 (文本启动的单步要 T305).
- TypeScript Engine 0.7.1 (127, release).
- 修复前: 3-Probe Debugger 1.1.0 debug (89, 从 895f4ee 导出后在工作机构建). 修复后: 1.1.0 debug (90, 本提交的工作区构建).
- DAP 经 `adb forward` 直连 (`tools/e2e/dap_client.py`), 不经 JetBrains 与 VSCode.

## 修复前后 (`tools/e2e/check_continued.py`, 每行 20 轮)

每轮在断点第 7 行停下后依次 `next` (第 8 行), `continue` (断点第 7 行), `stepIn` (`add` 第 2 行), `next` (`add` 第 3 行), `stepOut` (第 8 行), `continue` (断点第 7 行), 每行 120 个命令. "停下早于应答" 指 `stopped` 排在引起它的命令的应答之前; "排在停下之后" 指某个命令的 `continued` 排在它引起的 `stopped` 之后, 这时客户端会把已停下的脚本显示为运行中.

| 行 | 修复前 (89) | 修复后 (90) |
| --- | --- | --- |
| js-cycle (Rhino, `cycle.js`) | 121 个 `continued`, 7 个排在停下之后; 11 次停下早于应答 | 0 个 `continued`; 0 次停下早于应答; 停靠行全对; exit 0 |
| ts-cycle (TypeScript, `cycle.ts`) | 121 个 `continued`, 6 个排在停下之后; 18 次停下早于应答 | 0 个 `continued`; 0 次停下早于应答; 停靠行全对; exit 0 |
| ui-timeout (UI 线程停下 1 秒后被宿主放行) | - | 1 个 `continued` (allThreadsContinued, 停下后 1026 / 1044 ms), 提示 2 条, exit 0 |
| phone-continue (暂停通知的 "继续", 5 次) | - | 每次恰好 1 个 `continued`, 都在下一次停在断点之前; terminate exit 1 |

修复后连跑两次 (22:02, 22:14), 两次都 6 行 PASS. 修复前一行多出的 1 个 `continued` 是最后一次 `continue` 跑到结束前的那一个. "手机上继续" 用 debug 构建的 `E2eControlReceiver` 的 `CONTINUE --ei thread <id>`, 与通知按钮是同一调用 (`DebugAdapterRuntime.continueThread`), 脚本不点按屏幕.

## 回归 (修复后的构建)

| 检查 | 结果 |
| --- | --- |
| `check_p33_requests.py --host real` | 29 项 PASS (continue-to-exit, console-output, hit-count-pause-next 断言 0 个 `continued`; main-thread-pause 仍收到超时放行) |
| `check_ts_step.py --no-install --host-without T305,T306` | 9 PASS, 3 GAP (都标明需要 T305 / T306, 与修复前相同), RESULT PASS |
| JVM 单测 (`:app:testDebugUnitTest`, 工作机) | 28 个类 187 项 0 失败; 其中 `DapResumeOrderTest` 11 项 (6 种到达顺序 x 客户端 / 手机, 200 轮随机交错含 UI 线程超时) |
| `:app:lintDebug`, `:app:verifyRuntimeDependencyLock`, `:app:assembleDebugAndroidTest` (工作机) | 通过 |
| 仪器测试 (`connectedDebugAndroidTest`, dap 包, G8441, 本机) | 7 个类 70 项 0 失败; 含新增的 `DapRequestMappingTest.responsesComeBeforeTheStopsTheyCauseAndTheClientsOwnCallsSendNoContinued` (假宿主把继续 / 单步的应答推迟 150 ms, 24 轮) 与 `DapPauseSnapshotTest.theContinueOfThePhoneReachesTheClientOnceWhenItsAnswerIsLate` (应答推迟 300 ms) |

## 前端 (只读核对, 不改)

- JetBrains 插件 (`AutoJs6-JetBrains-Plugin`): `AutoJs6DapClient.continued` 只在会话挂起时转为运行; IDE 自己发起的单步 / 继续由 XDebugSession 在发请求前就转为运行, 不等 `continued`. 测试里的 FakeProbe 本来就不为 next / continue 发 `continued`; "手机上继续" 的用例仍会收到 `continued`. 不依赖.
- VSCode 扩展 (`AutoJs6-VSCode-Extension`, d966252): DAP 透传, 源码不处理 `continued`; VS Code 自带客户端在 continue / next / stepIn / stepOut 的应答后自己模拟 `continued`. 调试单测 (debug.test) 本机 27 / 27 通过. 不依赖.
- Node.js 调试走 Inspector 中继 (8348), 按帧原样转发 CDP, 插件不为 Node.js 目标发 DAP `continued`, 不涉及.

## 本次的环境问题

19:4x - 21:5x 本机回环连接全部被拒 (WinError 10013, adb, python, curl, PowerShell 都连不上 127.0.0.1, 包括维护者终端面板), 21:58 自行恢复, 原因不明. 上面的真机结果都是恢复之后跑的.
