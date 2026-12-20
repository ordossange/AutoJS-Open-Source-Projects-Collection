<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>在 VS Code, JetBrains IDE 等 DAP 客户端中调试脚本, 支持断点, 单步执行, 调用栈与变量查看</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 语言 (Languages)

******

当前 README.md 支持以下语言:

- 简体中文 [zh-Hans] # 当前
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### 简介

******

3-Probe Debugger 是 AutoJs6 的远程调试插件. 它在设备上运行 Debug Adapter Protocol (DAP) 服务, 让 VS Code, JetBrains IDE, Neovim 等支持 DAP 的编辑器直接调试设备上的 AutoJs6 脚本: 设置断点, 单步执行, 查看调用栈与变量, 在调试控制台中求值. 支持 Rhino JavaScript, TypeScript (按 Source Map 在原始源码上断点) 与 Node.js 脚本.

DAP 服务运行在插件自己的进程里, 经 AutoJs6 宿主的调试核心控制脚本执行, 因此任何 DAP 客户端都能连接, 不绑定某一个编辑器. AutoJs6 VSCode 扩展 1.3.0 起可以在电脑上按 F5 一键调试; 其他客户端经 ADB 端口转发连接设备上的 DAP 端口 8347. Node.js 脚本由编辑器自带的 Node 调试器经本插件的 Inspector 中继 (端口 8348) 附加.

> 需要 AutoJs6 6.8.1 (6641) 或更高版本. 调试 Node.js 脚本还需要 Node.js 运行时插件 2.2.0 或更高版本; 在 VS Code 中调试需要 AutoJs6 VSCode 扩展 1.3.0 或更高版本. 完整用法见项目文档 [调试脚本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) 与 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger).

******

### 功能亮点

******

- 断点: 行断点, `debugger` 语句, 条件断点, 命中次数断点, 日志点与异常断点 (全部 / 未捕获); 脚本加载前设置的断点在加载后自动校正到可断的行.
- 数据断点 (1.1.0 起): 脚本暂停时在变量视图中选择对象的属性, 数组元素或变量 (局部, 闭包, 全局), 它被写入后脚本停在写入之后的一句, 停下的说明写明新值与写入所在的行; 条件中可用 `$newValue` 取写入的值, 命中次数按写入次数计, 每个脚本至多 32 个. 只在写入时暂停, 只适用于在 Rhino 上运行的脚本, 调试结束后不保留.
- 执行控制: 继续, 暂停, 单步跳过 / 进入 / 跳出与重启会话; 一个线程停下时, 同一脚本的其他线程默认一起暂停, 也可以只停命中的线程.
- 调用栈与变量: 多线程调用栈 (含 `threads.start` 子线程, 定时器与界面回调), 局部 / 闭包 / 全局作用域的变量树, Java 对象可以展开, 变量值可以修改.
- 求值: 监视表达式, 悬停求值, 带自动补全的调试控制台; 脚本的控制台输出回显到编辑器.
- 三种开始方式: 从电脑端启动脚本并调试, 附加到正在运行的脚本, 或让脚本启动后先等待调试器附加 (应用内的 "调试运行" 入口与脚本模块 `debugging`).
- TypeScript 与 Node.js: TypeScript 脚本 (需要 TypeScript Engine 插件) 按 Source Map 在原始源码上断点与单步; Node.js 脚本 (需要 Node.js 运行时插件 2.2.0 或更高版本) 可以以调试模式启动并在首行等待, 由编辑器自带的 Node 调试器附加.
- 子脚本: `engines.execScript` 启动的子脚本默认并入同一会话; 支持子会话的客户端 (如 VS Code) 也可以为每个子脚本开独立会话.
- 客户端: AutoJs6 VSCode 扩展一键调试, 自动查询端口并完成 ADB 转发; JetBrains IDE 可以用 LSP4IJ 的通用 DAP 配置附加, Neovim (nvim-dap) 等通用客户端按地址与端口附加.
- 手机端: 插件首页显示调试服务是否在运行, 连接方式 (地址, 局域网地址的二维码, adb forward 命令), 打开的会话与暂停的线程, 以及待确认的配对请求; 系统限制插件的后台活动时给出提示与保持运行的说明. 脚本暂停时显示带 "继续" 按钮的通知; 设置中可调整端口, 监听范围, 令牌模式, 已配对的电脑与外观.
- 连接与配对: 经 ADB 转发, 局域网直连或 AutoJs6 的开发连接调试. 局域网电脑首次连接时手机以通知 (熄屏时全屏) 询问 "允许并记住 / 仅本次 / 拒绝", 允许并记住后凭配对密钥识别电脑, 换了地址也不再询问; 无人值守的测试机可以改用令牌模式.

******

### 使用方法

******

1. 从 [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) 下载 APK 并安装. 所有 ABI 共用一个安装包.
2. 把 AutoJs6 升级到内部版本 6641 (6.8.1) 或更高, 在插件中心启用本插件 (默认不启用), 然后在 AutoJs6 的抽屉菜单中打开调试服务.
3. 在电脑上用 AutoJs6 VSCode 扩展连接设备后按 F5 调试当前脚本; 使用其他 DAP 客户端时, 先执行 `adb forward tcp:8347 tcp:8347`, 再让客户端附加到 `127.0.0.1:8347`.

> 插件支持 Android 7.0 (API 24) 及以上设备. 唯一的原生库来自 Jetpack Compose, 已按 16 KB 内存页对齐, 因此所有 ABI 共用一个安装包. AutoJs6 打包生成的应用不能被调试.

******

### 连接调试客户端

******

在 VS Code 中 (AutoJs6 VSCode 扩展 1.3.0 或更高版本) 使用调试器类型 `autojs6`, 没有 launch.json 时按 F5 会直接调试当前文件:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

通用 DAP 客户端先用 ADB 转发端口, 再附加到本机地址, 例如 Neovim (nvim-dap):

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` 在设备上以调试模式运行脚本, 常用属性有 `program`, `stopOnEntry` 与 `localRoot` / `remoteRoot`; `attach` 附加到正在运行的脚本, 用 `targetId` / `targetName` 选择目标, `waitForTarget` 等待下一个启动的脚本.
- `justMyCode` (默认 `true`) 让单步不进入 AutoJs6 内置模块; `stopAllThreads` (默认 `true`) 决定命中断点时是否暂停全部线程; `uiThreadPauseTimeoutMs` (默认 `60000`, `0` 为不自动继续) 限制界面线程的暂停时长.
- 通用 DAP 客户端用 `host` 与 `port` 指定地址, 跳过 VSCode 扩展的自动引导; DAP 端口 8347 默认只监听设备的回环地址, 需要先用 ADB 转发.
- Node.js 脚本由编辑器自带的 Node 调试器 (VS Code 的 js-debug, WebStorm) 经 Inspector 中继端口 8348 调试; 通用 DAP 客户端需要自行配置.

******

### 常见问题

******

#### 必须使用 VS Code 吗?

不必. 插件实现标准的 Debug Adapter Protocol, VS Code, JetBrains IDE (经 LSP4IJ), Neovim (nvim-dap) 等 DAP 客户端都能连接; VSCode 扩展额外提供一键调试与自动端口转发.

#### 能调试 AutoJs6 打包生成的应用吗?

不能. 打包应用不带调试核心的对外入口, 任何情况下都不能附加.

#### 开启调试服务会让脚本变慢吗?

调试服务开启期间, 新启动的 Rhino 脚本带调试钩子, 纯 JavaScript 计算约慢 25% - 57%, 调用自动化 API 的脚本影响很小 (实测见项目文档 [调试脚本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)); 关闭调试服务后, 新启动的脚本没有额外开销.

#### 在界面线程上暂停会让应用无响应吗?

允许在界面回调中暂停, 电脑端与手机通知都会提示主线程已暂停; 默认 60 秒后自动继续, 可以用启动配置的 `uiThreadPauseTimeoutMs` 调整或关闭.

#### 哪些变量不能设数据断点, 数据断点何时失效?

getter / setter 属性 (可改为在其 setter 中设断点), 由 Java 实现的内置属性 (如数组的 `length`), 常量与只读属性, 以及 Java 对象, 类型化数组, Map / Set 的条目与 Proxy 不能监视, VS Code 对它们不显示 "Break on Value Change". 局部变量所在的函数返回 (函数中有嵌套函数时除外), 属性被删除或改成 getter / setter, 数组缩短或对象被回收后, 数据断点失效; VS Code 不把它变灰, 悬停在断点视图中它的一行上可见说明. 详见项目文档 [调试脚本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### 手机上没有出现配对询问?

询问以通知弹出, 熄屏时亮屏并全屏显示. 没有通知权限 (Android 13 及以上要允许插件发送通知) 或系统没有弹出通知 (MIUI / HyperOS 默认关闭新应用的悬浮通知) 时, 打开插件首页即可回答. 90 秒内未回答视为拒绝, 同一地址连续失败 3 次会被暂时拒绝.

#### AutoJs6 被系统结束后, 调试服务没有恢复?

没有锁屏时, AutoJs6 被结束后重新启动, 数秒内自动恢复调试服务. AutoJs6 在锁屏状态或由定时任务等在后台拉起时, 调试服务要等下次打开 AutoJs6 主界面才恢复. 为减少被系统结束, 可按插件首页 "保持运行" 一栏的说明设置电池与自启动.

#### 调试 Node.js 脚本时调试器连不上中继?

Node.js 调试器经 HTTP 访问中继端口 8348. 电脑设置了 HTTP 代理 (例如环境变量 `HTTP_PROXY`) 时, 经局域网的请求可能被代理拦下并返回 503, 此时把手机地址加入不走代理的列表 (例如 `NO_PROXY`). AutoJs6 VSCode 扩展 1.3.0 经本机管道连接中继, 不受影响.

******

### 权限与安全

******

插件在设计上尽量收窄权限面:

- 受保护的入口: 调试服务与激活入口都受 AutoJs6 插件权限 (`org.autojs.permission.PLUGIN`) 保护, 其他应用无法直接调用; 插件在插件中心默认不启用.
- 监听范围: DAP 端口默认只监听设备的回环地址, 只能经 ADB 转发访问; 在插件中手动开启局域网监听后, 新电脑首次连接需要在手机上确认, 选择 "允许并记住" 后凭配对密钥识别电脑 (手机上只保存密钥的摘要), 已配对的电脑可以随时撤销; Node.js 中继只放行本机与已获准的电脑.
- 令牌模式: 默认关闭的 "仅校验令牌" 模式供无人值守的测试机使用; 令牌为 256 位随机值, 按常量时间比较, 连续失败会被限速.
- 日志: 求值内容, 变量值, 脚本源码, 令牌与配对密钥不写进普通日志.

******

### 架构

******

调试由 AutoJs6 宿主与本插件分工完成:

- 宿主调试核心: AutoJs6 6.8.1 起内置的调试核心管理断点, 线程暂停, 调用栈与变量, 经受签名权限保护的 Binder 契约 `debug-adapter-api` 把调试代理交给插件; 宿主编辑器内的调试器与远程调试共用这个核心.
- 插件: 在独立进程 `:debug_adapter` 的前台服务里监听 DAP 端口, 把 DAP 请求转换为调试代理调用, 并负责配对, 令牌校验与 Node.js Inspector 中继.
- 连接通道: 除标准 DAP 端口外, DAP 消息也可以封装在 AutoJs6 的开发连接 (端口 6347 / 7347) 里透传, VSCode 扩展因此可以不做端口转发直接调试.
- 原生库与依赖: 插件只含 Jetpack Compose 带来的 `libandroidx.graphics.path.so`; DAP 编解码库的选型记录在路线图附录 F.

******

### 插件接口

******

以下信息面向 AutoJs6 宿主与插件开发者, 宿主通过这些标识发现插件并完成能力协商:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 开发路线图

******

功能规划, 设计决策与完成情况以可勾选清单记录在 ROADMAP.md 中. 未勾选的条目没有实施.

- [查看 ROADMAP.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### 发行历史

******

#### v1.1.0

_2026/12/05_

- `新增` 数据断点 (值改变时暂停), 用于在对象属性, 数组元素或变量被写入后暂停脚本, 可设条件与命中次数, 不适用于 Node.js 脚本 (入口: 编辑器变量视图的右键菜单, 如 VS Code 的 "Break on Value Change") (参阅 项目文档 > [调试脚本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `修复` 外观跟随 AutoJs6, 而系统的语言或夜间模式与 AutoJs6 不同时, 打开或回到插件界面, 以及在设置中更改外观后, 界面偶尔先按系统的语言与夜间模式显示一下 (例如闪过一次黑色背景) 再变回来; 在设置中确认更改外观后, 选择对话框现在先关闭再刷新界面, 不再在刷新后的界面上停留约两秒
- `修复` 在 JetBrains IDE (经 LSP4IJ 插件) 等基于 LSP4J 的编辑器中为每个子脚本单独开会话时, 子脚本的会话可能无法开始, 报 "uiThreadPauseTimeoutMs must be an integer" 一类的错误 (这类编辑器把整数参数回传为 60000.0 这样的小数, 现在按整数接受)
- `修复` 在编辑器中单步或继续之后, 脚本已经再次停下, 编辑器 (例如 JetBrains IDE) 却偶尔仍显示为运行中, 无法查看变量或继续单步
- `修复` 经中继端口调试 Node.js 脚本时, 如果调试器在读取脚本列表的同一个连接上开始调试 (例如用 Java HttpClient 或 OkHttp 等会复用连接的网络库编写的调试器), 编辑器不提示调试器已附加, 脚本结束之后会话仍要等调试器自己断开才结束
- `修复` 插件外观与系统深浅色不同时 (例如系统是浅色, 插件跟随 AutoJs6 用深色), 冷启动的启动画面先按系统的深浅色显示, 打开后再跳成插件的外观. 现在插件会把外观告诉系统, 在 Android 12 及以上从安装后的第二次启动起, 启动画面直接使用插件的外观 (Android 11 及以下的启动画面仍按系统深浅色). AutoJs6 的夜间模式设为跟随系统时, 系统切换深浅色之后, 启动画面也随之改变, 不会仍按切换前的深浅色显示
- `优化` 发行历史页改为按版本展开或收起: 收起时显示日期与各类别的条目数, 展开后每个类别只标注一次, 可一次展开或收起全部, 打开时展开最新版本; 页面标题由 "版本历史" 改为 "发行历史", 子标题为插件名称, 设置页 "关于" 分区与更新对话框中的入口也随之改名
- `优化` 发行历史页中的链接显示为可点按的链接文字, 点按后在浏览器中打开, 不再显示链接的原始写法
- `优化` 编辑器可以指定 Node.js 脚本等待调试器的时长 (启动参数 waitForFrontendTimeoutMs, 最长 10 分钟, 不指定时仍为 30 秒), 例如在没有 JavaScript 调试器的 JetBrains IDE 中调试时, 有两分钟可用来在 Chrome 中附加 (需要支持此参数的 AutoJs6 6.8.1 或更高版本, 否则仍为 30 秒)

#### v1.0.0

_2026/12/05_

- `提示` 需要 AutoJs6 6.8.1 (6641) 或更高版本
- `提示` 插件在插件中心默认不启用: 启用后在 AutoJs6 主页抽屉中打开 "调试服务", 电脑上的编辑器才能连接; 在 VS Code 中调试需要 AutoJs6 VSCode 扩展 1.3.0 或更高版本
- `新增` 调试适配器 (DAP) 服务, 用于在 VS Code, JetBrains IDE, Neovim 等编辑器中调试设备上的 AutoJs6 脚本 (参阅 项目文档 > [调试脚本](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `新增` 断点 (含条件断点, 命中次数断点, 日志点与异常断点), 单步, 暂停, 调用栈, 查看与修改变量, 监视, 悬停求值以及带自动补全的调试控制台
- `新增` 三种开始方式: 从电脑启动脚本并调试, 附加到正在运行的脚本, 或附加到经 "调试运行" 或 debugging.waitForAttach 等待调试器的脚本
- `新增` TypeScript 脚本按源映射在 .ts 源码上设置断点与单步 (需要 TypeScript Engine 插件, 脚本中使用 debugging 模块需要其 0.7.1 或更高版本)
- `新增` Node.js 脚本调试: 插件经中继端口 (默认 8348) 把编辑器自带的 Node.js 调试器接到以调试模式启动的脚本, 脚本在第一行等待调试器 (需要 Node.js 运行时插件 2.2.0 或更高版本)
- `新增` 子脚本调试: engines.execScript 等启动的子脚本默认并入同一调试会话, 支持子会话的编辑器 (如 VS Code) 也可为每个子脚本单独开一个会话
- `新增` 电脑上的文件与手机上的脚本按调试配置的 localRoot/remoteRoot 对应, 断点, 调用栈与输出位置都指向电脑上的文件; 没有本地文件的内置模块可在编辑器中只读查看
- `新增` 三种连接方式: 经 adb forward 连接手机的本机端口 (默认 8347), 局域网直连, 或经 AutoJs6 的开发连接 (VS Code 扩展已连接手机时不必另行转发端口, 也不再另行确认)
- `新增` 局域网连接的配对: 电脑首次连接时手机询问 "允许并记住", "仅本次" 或 "拒绝" (90 秒内未回答视为拒绝), 允许并记住后电脑凭配对密钥连接, 换了地址也不再询问
- `新增` 配对询问以通知弹出, 熄屏时亮屏并全屏显示 (手机锁定时要先解锁才能允许), 通知没有出现时也可在插件首页回答
- `新增` 把监听范围切到局域网时检查通知是否开启, 未开启时给出允许通知或打开通知设置的入口
- `新增` 令牌模式, 用于无人值守的测试机: 手机上不再询问, 调试配置带上正确的令牌才能调试; 同一地址连续失败 3 次会被暂时拒绝 (30 秒起, 最长 15 分钟)
- `新增` 监听默认只在手机的本机地址 (127.0.0.1); Node.js 中继只放行本机与已获准的电脑; 插件日志不记录令牌, 配对密钥与求值内容
- `新增` 插件首页显示调试服务是否在运行 (没有运行时说明该怎么做), 连接方式 (本机地址, 局域网地址及二维码, adb forward 命令, 各编辑器的说明), 打开的会话与暂停的线程
- `新增` "已配对的电脑" 页面 (可撤销) 与设置页面 (端口, 监听范围, 令牌模式, 外观), 以及发行历史与更新检查; AutoJs6 抽屉中调试服务的 "设置" 按钮直接打开这里的设置
- `新增` 脚本暂停时显示 "脚本已暂停于 文件:行" 通知, 带 "继续" 按钮; UI 线程暂停时显示距自动继续的倒计时
- `新增` 系统限制插件的后台活动时 (如 HyperOS 对新装应用的默认设置), 首页给出提示与 "应用信息" 入口, "保持运行" 一栏按 HyperOS, ColorOS 等系统说明电池与自启动设置
- `新增` 启动器图标可选自适应图标 (自动/亮色/暗色) 与透明背景图标 (入口: 设置 > 启动器图标)
- `新增` 界面, 插件中心说明与更新日志支持 10 种语言
- `新增` 所有 ABI 共用一个安装包, 支持 16 KB 内存页的设备
- `依赖` 附加 Jetpack Compose BOM 版本 2026.09.00 (插件界面)
- `依赖` 附加 Activity Compose 版本 1.13.0
- `依赖` 附加 AndroidX Core KTX 版本 1.18.0
- `依赖` 附加 Kotlin Serialization JSON 版本 1.11.0 (DAP 消息编解码)
- `依赖` 附加 Navigation Compose 版本 2.10.2 (插件界面之间的导航)
- `依赖` 附加 MaterialKolor Material Color Utilities 版本 4.1.1 (主题色)
- `依赖` 附加 ZXing Core 版本 3.5.4 (局域网地址的二维码)

##### 更多发行历史可参阅

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hans.md)

******

### 构建

******

本节面向希望从源码构建插件的开发者.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 许可

******

项目代码使用 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE). 第三方组件与数据的许可见第三方声明.

- [第三方声明 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### 相关链接

******

- AutoJs6 项目: https://github.com/SuperMonster003/AutoJs6
- AutoJs6 VSCode 扩展: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
