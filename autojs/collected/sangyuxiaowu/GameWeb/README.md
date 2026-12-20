# GameWeb

`GameWeb` 是一个基于 `WinForms` 和 `WebView2` 的轻量级网页容器，适合将网页、H5 页面或简单的 Web 游戏作为独立桌面窗口运行。

项目支持多标识启动、脚本注入、网页调试以及网页与桌面程序之间的简单消息通信，适合本地调试、自动化操作和多账号隔离场景。

## 功能特性

- 使用 `WebView2` 加载任意网页
- 支持在地址栏输入网址并直接访问
- 自动读取 `url.txt` 中的首行地址作为启动首页
- 支持网页打开新窗口时重定向到当前窗口
- 支持打开浏览器开发者工具
- 支持注入 `vConsole` 进行移动端网页调试
- 支持执行本地 `script.js` 脚本
- 支持在每次页面加载完成后自动执行 `auto.js`
- 支持网页通过 `window.chrome.webview.postMessage()` 向程序发送消息
- 支持多标识启动，隔离不同用户数据目录
- 支持为新标识自动创建桌面快捷方式

## 运行环境

- `.NET Framework 4.8`
- `Microsoft Edge WebView2 Runtime`
- Windows 桌面环境

## 启动方式

直接运行程序：

```bash
GameWeb.exe
```

也可以通过命令行传入一个“标识”作为独立用户数据目录：

```bash
GameWeb.exe user1
```

传入标识后，程序会使用：

```text
cache\user1
```

作为当前实例的浏览器缓存与用户数据目录，不同标识之间互不影响。

## 界面说明

主界面包含以下核心区域：

- 地址栏：输入网址并回车或点击前往按钮打开页面
- 网页区域：使用 `WebView2` 承载网页内容
- 菜单功能：提供调试、脚本注入和标识管理能力
- 底部消息面板：显示网页主动发送给桌面程序的消息

## 菜单功能

### 打开调试

打开当前页面的 `WebView2` 开发者工具窗口。

### Web 调试

向当前页面注入 `vConsole`：

- 如果程序目录下存在 `vconsole.min.js`，优先加载本地文件
- 否则自动从 CDN 动态加载最新版 `vConsole`

### 本地注入

读取并执行程序目录下的 `script.js` 文件。

适合注入自定义 JavaScript，例如：

- 自动点击按钮
- 修改页面 DOM
- 调试页面行为

### 新建标识

创建新的浏览器标识目录，并使用该标识启动新实例。

创建完成后会：

- 在 `cache` 目录下创建对应子目录
- 启动新的 `GameWeb` 实例
- 在程序目录下生成对应快捷方式，例如 `GameWeb_user1.lnk`

### 打开标识

程序启动时会扫描 `cache` 目录下所有子目录，并自动生成“打开标识”菜单项，方便快速打开已有标识实例。

## 可选文件说明

### `url.txt`

如果程序目录下存在 `url.txt`，程序启动时会读取第一行内容作为初始网址并自动打开。

示例：

```text
https://example.com
```

### `script.js`

点击“本地注入”时执行的脚本文件。

### `auto.js`

每次页面导航完成后都会自动执行。

适合用于：

- 自动登录
- 自动跳转
- 自动点击
- 页面初始化脚本

### `vconsole.min.js`

如果存在该文件，“Web 调试”会优先注入本地版本，而不是从网络加载。

## 网页与桌面程序通信

网页可以通过以下方式向桌面程序发送消息：

```javascript
window.chrome.webview.postMessage('hello from web');
```

程序收到消息后会：

- 将消息显示在底部面板中
- 自动展开消息面板

## 目录结构说明

运行后常见目录和文件如下：

```text
GameWeb/
├─ GameWeb.exe
├─ url.txt
├─ script.js
├─ auto.js
├─ vconsole.min.js
├─ cache/
│  ├─ user1/
│  └─ user2/
├─ GameWeb_user1.lnk
└─ GameWeb_user2.lnk
```

## 适用场景

- 将 H5 页面包装为桌面工具
- Web 游戏多开或多账号隔离
- 网页自动化辅助
- 本地网页调试和脚本注入
- 简单的 Web 与桌面混合应用

## 开发说明

项目基于以下技术：

- `C#`
- `WinForms`
- `WebView2`
- `.NET Framework 4.8`

## 注意事项

- 首次运行前请确保系统已安装 `WebView2 Runtime`
- 如果 `url.txt` 内容不是合法地址，程序将提示输入有效 URL
- 如果没有本地 `script.js`，点击“本地注入”会弹出提示
- 不同标识会使用不同缓存目录，可用于隔离登录状态和网页数据

## License

详见 `LICENSE.txt`。
