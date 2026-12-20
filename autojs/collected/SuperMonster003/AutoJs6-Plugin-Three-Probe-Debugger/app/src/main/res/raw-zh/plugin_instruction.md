3-Probe Debugger 用于在电脑上调试手机中的 AutoJs6 脚本. VS Code, JetBrains IDE, Neovim 等支持 DAP (Debug Adapter Protocol) 的编辑器连接本插件后, 可以设置断点, 单步执行, 查看调用栈与变量. 支持 JavaScript 脚本, 安装对应插件后也可以调试 TypeScript 与 Node.js 脚本.

### 开始使用

1. 在 AutoJs6 的 "插件中心" 启用 3-Probe Debugger.
2. 在 AutoJs6 主页的抽屉中打开 "调试服务". AutoJs6 经开发连接连上电脑时, 默认也会自动打开.
3. 使用 VS Code 时, 用 AutoJs6 VSCode 扩展连上手机, 在脚本中按 F5 开始调试.
4. 使用其他编辑器时, 打开本插件, 按首页 "连接电脑" 一栏的说明连接其中给出的地址与端口.

### 主要功能

- **断点**: 行断点, 条件断点, 日志点与异常断点等, 也支持 `debugger` 语句; 脚本暂停时还可以对变量或对象属性设数据断点, 在值被写入时停下.
- **单步与变量**: 单步跳过, 单步进入与单步跳出; 查看各线程的调用栈与变量, 修改变量值, 在调试控制台中求值.
- **开始方式**: 由电脑启动脚本, 附加到正在运行的脚本, 或在 AutoJs6 的编辑器与文件管理器中选择 "调试运行", 让脚本先等待调试器附加.
- **TypeScript 与 Node.js**: TypeScript 脚本按 `.ts` 源码设断点与单步; Node.js 脚本以调试模式启动, 在 VS Code 中由其自带的 JavaScript 调试器接管.
- **连接方式**: 经数据线 (`adb forward`), AutoJs6 的开发连接或同一局域网连接; 经局域网连接时, 先在 "设置" 中把 "监听范围" 改为 "局域网 (所有网络接口)".
- **电脑配对**: 局域网中的电脑第一次连接时, 手机会询问是否允许; 选择 "允许并记住" 的电脑在 "已配对的电脑" 中管理, 可以随时撤销.
- **插件首页**: 显示调试服务的状态, 连接地址与二维码, 以及正在进行的调试会话; 脚本暂停时, 通知中带有 "继续" 按钮.
- **脚本配合**: 脚本可以用 `debugging` 模块判断自身是否正被调试, 或等待调试器附加, 见 AutoJs6 文档的 [debugging](https://supermonster003.github.io/AutoJs6-Documentation/#/debugging) 一章.

### 运行要求

- Android 7.0 或更高版本, AutoJs6 6.8.1 或更高版本.
- 在 VS Code 中调试需要 AutoJs6 VSCode 扩展 1.3.0 或更高版本.
- 调试 TypeScript 脚本需要 TypeScript Engine 插件 (建议 0.7.0 或更高版本: 0.6.x 在插件启动后的第一次编译可能报 `Compiler process supervisor registration is not ready`, 再运行一次脚本即可); 调试 Node.js 脚本需要 Node.js Runtime 插件 2.2.0 或更高版本.
- 通知权限用于显示电脑的连接请求与脚本暂停通知.
- 建议按插件首页 "保持运行" 一栏的说明设置电池与自启动, 以免系统在后台停止调试服务.

### 常见问题

**使用 VS Code 以外的编辑器调试**

JetBrains IDE (经 LSP4IJ 插件), Neovim (nvim-dap) 等编辑器以 TCP 方式连接插件首页给出的地址与端口即可. VS Code 扩展另外提供一键调试与自动端口转发.

**调试器无法附加到脚本的原因**

只有在 "调试服务" 打开之后开始运行的脚本可以附加, 之前已在运行的脚本需要重新运行. Node.js 脚本只能以调试模式启动, AutoJs6 打包生成的应用不能调试.

**手机上没有出现连接询问时的处理**

询问以通知弹出, 需要通知权限. 系统没有弹出通知时 (例如 MIUI 与 HyperOS 默认不弹出新应用的悬浮通知), 打开插件首页即可回答. 90 秒内不回答视为拒绝.

**调试服务开启时脚本变慢的原因**

调试服务开启期间新启动的 JavaScript 脚本都处于可调试状态, 纯计算会变慢, 调用自动化 API 的脚本影响很小. 不调试时关闭 "调试服务", 之后新启动的脚本没有额外开销.

调试配置, 连接方式与数据断点的详细说明见 AutoJs6 文档 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) 与 [调试脚本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts).
