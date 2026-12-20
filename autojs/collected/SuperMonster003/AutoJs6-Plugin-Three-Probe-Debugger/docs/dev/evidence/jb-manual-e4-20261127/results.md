# 3-Probe Debugger 1.1.0 JetBrains 候选包目检

本轮于 2026-11-27 在 Windows 实际操作 IntelliJ IDEA Ultimate 和 Community 2024.2.6 (242.26775.15). 两套独立测试配置均从同一候选 ZIP 加载 AutoJs6 Official 1.1.0, LSP4IJ 为 0.30.1. 下表编号对应两份维护者清单.

| 清单 | 完整通过 | 部分通过 | 未达清单预期 | 已记录主观体验 | 合计 |
| --- | ---: | ---: | ---: | ---: | ---: |
| P9.2 断点调试 | 7 | 1 | 6 | 1 | 15 |
| P9.3 Node.js 自动附加 | 3 | 1 | 0 | 1 | 5 |
| 合计 | 10 | 2 | 6 | 2 | 20 |

两份清单涉及带 JavaScript 调试器的 IDE 时, 本轮使用清单允许的 Ultimate. 对照环境为 VS Code 1.143.0 和 AutoJs6 VSCode Extension 1.4.0, Chrome 为 Google Chrome for Testing 142.0.7444.59. 两项体验记录来自本轮实际操作两个编辑器的观察.

- 清单指定的未签名候选 ZIP 为 `autojs6-jetbrains-plugin-1.1.0.zip`, 5,085,613 字节, SHA-256 `2cb23eace1612dc5b296af46a15a6425e369270a8a06642f0a41528580e7abb2`.
- 真机为 Sony XQ-DQ72 (QV770340J7), Android 13, AutoJs6 6.8.1 (6642), 3-Probe Debugger 1.1.0 debug (85), TypeScript Engine 0.6.3 (82).
- 手机原有 Node.js Runtime 2.2.0 (396). 启用后, IDE 报 `engine_unavailable`, 宿主给出 `DEBUG_LAUNCH_UNSUPPORTED` 并提示更新运行时. 同机换用 2.2.0 debug (417) 后能附加. 仅看 2.2.0 的版本名称无法区分这两个构建. [首次失败的 IDE 控制台](node-03-initial-engine-unavailable.jpg)

## P9.2 断点调试

| 项 | 结论 | 实际观察 |
| --- | --- | --- |
| 1 | 未通过 | Ultimate 行号栏生成一个 JavaScript 行断点. 右击后进入 More, 完整面板提供 Condition 和 Evaluate and log, 缺少清单要求的 Pass count. [完整断点属性](debug-01-ultimate-breakpoint.jpg) |
| 2 | 通过 | 选 Sony XQ-DQ72 与 AutoJs6 Script 配置后点击配置旁的 Debug, 直接停在 rhino.js 第 3 行. 蓝色高亮, 栈帧和局部变量能读清. 控制台的 preparing 消息重复打印了两次. [变量与调用栈](debug-02-ultimate-rhino.jpg) / [控制台](debug-02-console.jpg) |
| 3 | 未通过 | 悬停 a 显示 20, Evaluate 中 a + b 得到 62. 默认大小的 Evaluate 窗口将结果行的下半部裁掉. [悬停](debug-03-hover.jpg) / [默认大小的求值窗口](debug-03-evaluate-default.jpg) |
| 4 | 未通过 | 首次显示 Compiler process supervisor registration is not ready. 重试会停在 typed-check.ts 第 3 行, 变量 a=20, b=42. 四行样例的 Step Over 和加长样例的 F8 均越过下一行并结束, 后者打印 62 42 84. [首次编译](debug-04-ts063-compiler.jpg) / [断点](debug-04-ts-line3.jpg) / [单步后](debug-04-ts-step-exit.jpg) |
| 5 | 通过 | 在暂停状态点 Debug 窗口的 Rerun, 同机同文件再次停在第 3 行. 线程从 ScriptThread-13 切到 ScriptThread-14, 全程未弹选择框. [重跑后的栈帧](debug-05-ultimate-rerun.jpg) |
| 6 | 未通过 | 中英文界面均实测. 英文界面新建 AutoJs6 Debug 后切换 Launch / Attach, 路径和脚本 ID 等字段随模式启用或置灰, 始终可见. Attach 留空时明确提示填写 ID 或名称. 三种设备来源均可切换, 只有 This device 启用设备下拉框. [Launch](debug-06-launch-en.jpg) / [Attach 与校验](debug-06-attach-en.jpg) / [中文启动](debug-06-launch-zh.jpg) / [中文附加与校验](debug-06-attach-zh.jpg). 两种语言的标签均可读, 不适用字段在两种语言中都只置灰. |
| 7 | 部分通过 | 项目运行时先在 Debug 控制台显示正在保存项目到 Sony XQ-DQ72, 随后停在入口. 将 b 从 42 改为 43 再调试, 点击后 5.1 秒内已能看到真机 b=43. 保存文字出现在控制台, 状态栏显示通用的 Launching. [保存](debug-07-project-saving.jpg) / [修改后的项目](debug-07-project-revision.jpg) |
| 8 | 通过 | 从设备工作目录打开 e4-device-copy.js, 停在第 3 行. 切到另一文件后双击栈帧, 返回带设备名的本地副本. 设备和本地各改一次再保存, 出现冲突横幅. 再调试的通知明确说明本次使用设备版本. [栈帧导航](debug-08-stack-copy.jpg) / [未上传提示](debug-08-unsent.jpg) |
| 9 | 通过 | 拔线后 adb devices 已无 XQ-DQ72. 首次请求出现中文气泡, 指明可在手机通知或 3-Probe 首页确认. 首轮点击至观察到气泡在 6.1 秒内, 未单独计时气泡的出现瞬间. 手机允许后停在 rhino.js 第 3 行. 再点 Rerun, 新线程在 6.1 秒内到达同一断点, 没有再请求配对. [配对气泡](debug-09-no-adb-prompt.jpg) / [允许后的断点](debug-09-lan-allowed.jpg) / [记住后重跑](debug-09-remembered.jpg) |
| 10 | 未通过 | 实际测试了未回应的 90 秒超时, 随后在手机拔线且已从 ADB 消失时再次发起配对. IDE 得到 pairing_refused, 结束会话并禁用停止按钮. 控制台只写连接关闭, 原因以 Java 异常及英文错误码显示. 通知历史中没有专门的拒绝或超时说明. [首轮确认气泡](debug-09-lan-prompt.jpg) / [超时](debug-10-lan-timeout-console.jpg) / [拔线后的结果](debug-10-no-adb-refused.jpg) |
| 11 | 通过 | Community 使用 DAP Breakpoint. 实际填入条件 a == 20 和 Hit condition == 1. 完整面板显示 Evaluate and log, 字段可读. [断点属性](debug-11-community-breakpoint.jpg) |
| 12 | 未通过 | 条件命中后单步从第 3 行到第 4 行, total 更新为 62. 继续后运行 90 秒循环, 调试窗口未提供可用的暂停按钮. 搜索 Pause Program 时 IDE 自动包含禁用动作, 回车后没有暂停. [断点](debug-12-community-line3.jpg) / [单步](debug-12-community-step.jpg) / [动作搜索](debug-12-community-pause-action.jpg) |
| 13 | 通过 | 移出隔离目录中的 LSP4IJ 并重启后, AutoJs6 Script 的 Debug 按钮仍在. 点击 Install LSP4IJ 后, IDE 的 Marketplace 选中 0.30.1 并下载安装. 从更新通知点 Restart, 重启日志显示候选插件与 LSP4IJ 0.30.1 均已加载. 重新放断点后在真机 rhino.js 第 3 行停下, a=20, b=42. [缺失通知](debug-13-lsp4ij-missing.jpg) / [Marketplace](debug-13-marketplace.jpg) / [重启确认](debug-13-marketplace-restart.jpg) / [重启后真机断点](debug-13-post-restart-rhino.jpg) |
| 14 | 通过 | 禁用已安装的 LSP4IJ 0.30.1 后, 启动日志与 Debug 通知均能区分禁用状态. 点击 Enable LSP4IJ 会打开 IDE 选择器, 里面有两个相同版本的条目. 处理第三方插件提示后, 日志确认已启用. 再按 Debug, 明确提示 Restart IDE. [禁用通知](debug-14-lsp4ij-disabled.jpg) / [重复选项](debug-14-duplicate-choices.jpg) / [重启提示](debug-14-restart.jpg) |
| 15 | 已记录 | 本轮操作者用同机和同一 Rhino 样例对照 VS Code 1.143.0 / AutoJs6 扩展 1.4.0. 在均已建好配置时, VS Code 的 F5 和 Ultimate 的 Debug 都直接停在第 3 行. Ultimate 工具栏直接显示设备名, 栈和变量并排. VS Code 把变量和栈放在左边, 展开 Local 就能看数值. 两边的停止入口都好找. Ultimate 重复显示准备消息以及拒绝配对时的 Java 异常最影响阅读. [VS Code 对照](debug-15-vscode-rhino.jpg) / [Ultimate 对照](debug-02-ultimate-rhino.jpg) |

## P9.3 Node.js 自动附加

| 项 | 结论 | 实际观察 |
| --- | --- | --- |
| 1 | 通过 | 在 Ultimate 选 AutoJs6 Script, 先出现脚本标签, 随后出现带 (Node.js) 的标签并停在第 3 行. 变量 a=1, b=2, 调用栈和控制台可读. 在原标签停止后两个会话一起结束. [双标签与断点](node-01-two-tabs.jpg) / [停止后](node-01-parent-stopped.jpg) |
| 2 | 通过 | 启用 stopOnEntry 的配置先停第 1 行. 点击继续后到第 3 行的用户断点, 第 1 行未留下红色临时断点. [第 1 行](node-02-line1.jpg) / [继续后第 3 行](node-02-line3.jpg) |
| 3 | 部分通过 | Community 能说明缺少 JavaScript 调试器, Copy Address 可复制, 脚本等待 30 秒. 在两个新建的 Chrome for Testing 142.0.7444.59 配置里, 直接粘贴均出现 ERR_INVALID_URL, 其中一次在点击 Debug 后 26.6 秒已观察到报错. 使用 chrome://inspect 的专用 Node DevTools, 加临时转发从本机 9229 到设备 8348 后, 同一脚本停在第 1 行, 继续到第 3 行时 a=1, b=2. 后来在已打开过该前端的浏览器配置中新开标签, 直接粘贴另一次会话的原样复制的地址, 也成功停在第 1 行并可继续到第 3 行. [IDE 提示](node-03-community-notification.jpg) / [新配置报错](node-03-chrome-fresh-error.jpg) / [专用前端首行](node-03-chrome-inspect-line1.jpg) / [第 3 行](node-03-chrome-inspect-line3.jpg) / [使用过前端后的直连](node-03-chrome-direct-warm.jpg) |
| 4 | 通过 | 手机仍未出现在 adb devices 时, Ultimate 自动创建第二个 Node.js 标签, 停在第 3 行, a=1, b=2. 同时核对 IDE 进程直接连接手机 TCP 7347, 8347, 8348, 分别为开发连接, DAP, Node Inspector 中继. [无线双标签与断点](node-04-wifi.jpg) |
| 5 | 已记录 | 本轮操作者在两款编辑器中均命中 node-check.node.js 第 3 行, a=1, b=2. Ultimate 的 (Node.js) 后缀便于定位变量和栈, 父标签适合看启动日志. 并排标签没有标明谁控制整组停止, 初次使用需要切换确认. VS Code 保持在同一 Run and Debug 视图, 通过 Call Stack 的 Remote Process 识别当前调试目标. [VS Code](node-05-vscode.jpg) / [Ultimate](node-01-two-tabs.jpg) |

## 测试机还原

XQ-DQ72 已重新接回 USB. Node.js Runtime 以保留数据的方式装回原始 2.2.0 (396), 在手机上核对安装 APK 的 SHA-256 与开工前备份一致. TypeScript 保持 0.6.3 (82), 宿主保持 6.8.1 (6642). 临时安装的 3-Probe 已卸载. 原先没有保存的三个插件中心开关均已还原.

宿主开发服务端与发现开关保持开启, 客户端关闭, 与开工时一致. 调试服务已停止. 设备上的临时项目与辅助脚本已清理, 最后一次检查其余脚本为 0, 该机 adb forward 为 0. 本轮结束时再次核对候选 ZIP 大小和 SHA-256, 均与开工时一致.
