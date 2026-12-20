# K50 手机镜像（基于 AutoJs6 的 Mac 远程控制工具）

> 像 macOS「iPhone 镜像」一样，在 Mac 桌面通过 Wi-Fi 实时查看并操控 Redmi K50（及主流 Android 机型）。手机侧基于 **AutoJs6** 运行，支持无障碍、悬浮窗、截屏权限与 **Shizuku / Root 自动提权**。

## 核心特性
- **仿 iPhone 镜像桌面体验**：钛金属手机边框（可开关）、窗口置顶（`⌘T`）、横竖屏自动缩放适配、悬浮快捷控制栏。
- **低延迟控制与键鼠映射**：支持鼠标点击/实时连续拖拽（Android `GestureDescription.StrokeDescription.continueStroke`）、右键返回、触控板双指滚动映射平滑滑动、Mac 中文输入栏（`⌘K`）与剪贴板双向同步（`⌘V` / `⌘C`）。
- **免数据线安装与文件互传**：内置局域网安装页（`/phone`）一键下载或复制单文件 AutoJs6 脚本；Mac 上直接把任意文件拖进手机画面即可发送到手机 `/sdcard/Download/K50Mirror/`；`⌘S` 一键截图保存到 Mac 桌面。
- **权限分级与自动提权**：
  - 基础模式：无障碍服务 + 悬浮窗 + `requestScreenCapture` 截屏即可开箱即用；
  - 增强模式：自动检测 **Shizuku / Root**，授予持久化 `PROJECT_MEDIA` 免除每次截屏弹窗，并补充物理电源/唤醒/按键兜底；
  - 内置离线虚拟演示手机（`npm run demo`），无需连接实体手机也可先体验 Mac 端完整操控流程。

## 目录结构
- `android-autojs6/`：Redmi K50 手机端 AutoJs6 工程源码
- `dist/k50-mirror-single.js`：零依赖单文件版脚本（手机端最省事，直接导入或粘贴运行）
- `dist/k50-mirror-autojs6.zip`：完整 AutoJs6 工程压缩包
- `server/`：Mac 端局域网 UDP 发现、二进制 TCP 桥接、WebSocket 与文件传输服务
- `renderer/`：Mac 端仿 iPhone 镜像界面
- `electron-main.mjs`：Electron 桌面壳

## 快速开始

### 1. 安装并启动 Mac 端
确保已安装 Node.js（>= 22）：

```bash
git clone https://github.com/Lannistersyh/k50-mirror.git
cd k50-mirror

# 方式 A：启动 Electron 桌面版（首次需安装 Electron 约 100MB）
# 如国内网络下载 Electron 较慢，可先执行：
# export ELECTRON_MIRROR=https://npmmirror.com/mirrors/electron/
npm install
npm start

# 方式 B：零依赖浏览器版（无需安装 Electron，直接打开 http://127.0.0.1:19530）
npm run web

# 方式 C：离线虚拟手机演示
npm run demo
```

也可直接双击项目根目录的 `start.command` 启动。

### 2. 把脚本装到 Redmi K50（免数据线）
1. 确保 Redmi K50 和 Mac 连接在**同一个 Wi-Fi**。
2. 在手机浏览器打开 Mac 端「设置」里显示的局域网链接（例如 `http://192.168.x.x:19530/phone`）。
3. 点击 **下载单文件脚本（k50-mirror-single.js）** 或 **一键复制全部脚本代码**，导入到 AutoJs6 运行。

### 3. Redmi K50 权限配置建议（按最高可用度）
在手机端脚本界面上依次点击检查：
1. **无障碍服务**（必需）：开启 AutoJs6 无障碍权限，用于实时触摸拖拽、全局返回/桌面/多任务、输入法粘贴。
2. **悬浮窗权限**（建议）：用于显示低干扰状态胶囊并提升 MIUI 后台存活优先级。
3. **截屏投影权限**（必需）：点击“授权截屏”并允许“立即开始”。
4. **Shizuku 最高免 Root 提权**（强烈推荐）：
   - 在手机安装 **Shizuku**，打开系统「开发者选项 → 无线调试」配对并启动 Shizuku，然后在 Shizuku 里授权给 **AutoJs6**。
   - 回到本脚本点 **检测并提权**，将自动执行 `appops set ... PROJECT_MEDIA allow`，从而**免除每次截屏弹窗**，并解锁物理电源键/按键输入兜底。
5. **MIUI / HyperOS 后台保活**（长期连 Wi-Fi 关键）：
   - 在系统最近任务界面**长按 AutoJs6 卡片加锁**；
   - 点击脚本界面 **后台保活**，将省电策略设为 **无限制**，并开启 **自启动** 与 **后台弹出界面**。

## Mac 端快捷键与操控
| 操作 / 快捷键 | 功能 |
|---|---|
| 鼠标点击 / 按住拖拽 | 实时触摸 / 实时连续拖拽 |
| 触控板双指滑动 | 手机列表平滑上下/左右滚动 |
| 右键画面 / `Esc` / `⌘B` | 返回上一级 |
| `⌘H` / 点击底部小白条 | 回到手机桌面 |
| `⌘⇧M` | 最近任务（多任务切换） |
| `⌘L` | 锁屏 / 唤醒屏幕 |
| `⌘K` | 打开/关闭中文输入栏（支持 Mac 中文输入法完整词组上屏） |
| `⌘V` / `⌘C` | 粘贴 Mac 剪贴板到手机 / 拉取手机剪贴板到 Mac |
| `⌘S` | 将当前手机画面高清截图直接保存到 Mac 桌面 |
| `⌘T` | 切换窗口始终置顶 |
| 拖入任意文件到手机画面 | 直接传送到手机 `/sdcard/Download/K50Mirror/` |

## 测试与构建
```bash
npm run bundle   # 重新生成 dist/k50-mirror-single.js 与 dist/k50-mirror-autojs6.zip
npm test         # 运行协议、打包、端到端与文件/截图测试
npm run release  # 生成 release/k50-mirror-mac-v1.0.0.zip 发布包
```
