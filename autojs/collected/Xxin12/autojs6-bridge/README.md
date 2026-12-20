# autojs-bridge

把 [SuperMonster003/AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension) 的**服务端协议**重写为一个独立的 Node 服务，让 **原版官方 AutoJs6 App** 的「客户端模式」可以直接连上来，实现：

- 下发脚本到手机运行
- 实时回传运行日志（Web 控制台）
- 停止脚本运行
- 列出已连接设备

**零新依赖**（仅用 Node 标准库）、**无需重新打包 App**、**无需 Docker**。

> 与 `autojs6_Management` 平台的区别：平台需要编译 fork 版 App 才能连；本桥接服务直接兼容你手上的原版 App 客户端模式。

## 功能一览

| 能力 | 说明 |
|------|------|
| 设备连接 | 原版 App「客户端模式」TCP 连接，握手校验版本 |
| 脚本下发 | 浏览服务端 `.js` 文件，一键下发到所有在线设备运行 |
| 日志回传 | 手机 `console.log` 通过 `log` 帧实时回传，Web 端 SSE 滚动显示 |
| 停止 | 精确 `stop{脚本路径}` + 兜底 `stopAll`，保证一定生效 |
| Web 控制台 | 浏览器即可管理设备 / 脚本 / 日志（端口 6349） |
| CLI | `bridge.js` 命令行控制（端口 6348） |

## 快速开始

**方式一：一键启动（Windows）**

双击 `启动bridge.bat`：后台拉起桥接服务并自动打开浏览器到 **http://localhost:6349**。
若 `6349` 已占用则判定服务已在运行，直接打开控制台，不重复启动。

**方式二：命令行**

```bash
node server.js
```

**停止**：双击 `停止bridge.bat`（结束占用 6347/6348/6349 的进程），或 `node bridge.js stop`。

## 手机连接

1. 手机安装**原版官方 AutoJs6** App。
2. App 侧边栏开启「客户端模式」→ 填电脑局域网 IP，**端口 `6347`**
   （例：`192.168.31.214:6347`）。
3. 连上后 Web 控制台「设备」区出现绿点，即代表已在线。

> 首次使用 AutoJs6 的截图等能力时，App 会弹出权限请求，按提示允许即可。

## Web 管理控制台（端口 6349）

浏览器打开 **http://localhost:6349**（同局域网手机访问用 `电脑IP:6349`）：

- **左上方「设备」**：实时显示已连手机（绿点=在线），每 3 秒自动刷新；手机断开自动移除。
- **左下方「脚本」**：浏览服务端的 `.js` 文件（默认根目录 `E:\Autojs`，可层层进入子目录），选中后点「运行到手机」即下发到所有在线设备。
- **右侧「实时日志」**：SSE 实时滚动回传，可按设备过滤、清空、下载。

## 端口

| 端口 | 服务 | 说明 |
|------|------|------|
| `6347` | Device TCP Server | 手机 App「客户端模式」连接（AutoJs6 开发插件协议） |
| `6348` | Control TCP Server | 本地控制接口（`bridge.js` 调用，不对外） |
| `6349` | HTTP Server | Web 管理控制台（纯前端 + Node 原生 http） |

帧格式：`[int32 len][int32 type]`，`type=1` JSON（握手/命令/日志），`type=2` Bytes（项目同步帧，当前忽略）。

## REST API（前端即调用这些）

| 接口 | 说明 |
|------|------|
| `GET /api/devices` | 已连设备列表 |
| `GET /api/scripts?path=<相对目录>` | 列出某目录下的子目录与 `.js` 文件 |
| `POST /api/run` `{file:<相对或绝对路径>}` | 下发脚本到设备运行 |
| `POST /api/stop` | 停止所有设备上的脚本运行 |
| `GET /api/logs?n=<条数>` | 最近日志 |
| `GET /api/logs/stream` | SSE 实时日志流 |

## CLI 参考

```bash
node bridge.js start            # 后台启动服务
node bridge.js run <file.js>    # 下发脚本到设备运行
node bridge.js save <file.js>   # 保存脚本到设备
node bridge.js stop             # 停止设备运行
node bridge.js devices          # 列出已连设备
node bridge.js logs [n]         # 最近 n 条日志（默认 50）
node bridge.js logfile          # 打印日志文件路径
```

## 环境变量

| 变量 | 默认 | 说明 |
|------|------|------|
| `DEVICE_PORT` | `6347` | 手机连接端口 |
| `CONTROL_PORT` | `6348` | 本地控制端口 |
| `HTTP_PORT` | `6349` | Web 控制台端口 |
| `SCRIPT_ROOT` | `E:\Autojs` | 脚本根目录（Web 浏览/下发从此读取） |
| `REQUIRED_VERSION_CODE` | `3591` | 低于此版本的 App 握手被拒 |
| `EXTENSION_VERSION` | `1.0.13` | 回给 App 的扩展版本号 |

## 目录结构

```
autojs-bridge/
├── server.js          核心：三端口服务 + 帧解析 + 状态 + HTTP API
├── bridge.js          CLI 控制端（连 6348）
├── public/            前端静态资源
│   ├── index.html     两栏布局骨架
│   ├── app.js         前端逻辑（轮询 / 脚本树 / SSE / 运行停止）
│   └── style.css
├── 启动bridge.bat      一键启动（Windows）
├── 停止bridge.bat      一键停止（Windows）
├── package.json        仓库元信息
└── .gitignore
```

## 能力与边界

- ✅ 原版 App 客户端模式连接、下发单文件脚本、回传日志、停止、列设备
- ✅ 零依赖、单进程、内存态（重启即清空，仅 `runtime.log` 落盘便于排错）
- ⚠️ 暂不支持整目录项目同步（原扩展的 diff 同步帧，按需可后续扩展）
- ⚠️ 非 VS Code 调试体验（无断点 UI），但"运行 + 看日志"对自动化脚本足够

## 协议来源

握手 / 命令帧结构参考官方 [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)，
仅取其中"运行 / 停止 / 日志回传"所需子集，并用原生 Node 实现，使其不依赖 VS Code 即可运行。
