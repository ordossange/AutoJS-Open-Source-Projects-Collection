# AdSkipper · 安卓全局去广告（原生无障碍服务）

一个**纯原生 Android 无障碍服务（AccessibilityService）** App，自动点击开屏 / 弹窗里的「跳过 / 跳过广告 / skip」按钮，**无需 Root、无需 Auto.js、无需联网**。

> 本项目由早期的 Auto.js 原型重写而来：为了脱离 Auto.js 运行时、做成可独立安装的单 APK，改用系统原生无障碍 API 实现，逻辑与自动化策略完全一致。

🌐 官网 / 落地页（GitHub Pages）：[lxlining.github.io/AdSkipper](https://lxlining.github.io/AdSkipper/)

![AdSkipper 主屏预览](app_preview.svg)

---

## ✨ 功能特性

- **全局去广告**：监听任意 App 当前界面，自动点击「跳过 / 跳过广告 / skip / skip ad」类按钮（开屏广告、弹窗广告均覆盖）。
- **12 款常用 App 精确规则**：抖音、今日头条、淘宝、QQ 浏览器、UC、百度、微博、小红书、快手、京东、爱奇艺、网易云音乐（可继续扩展）。
- **信息流广告卡片关闭**（默认关闭，可在设置开启）：识别「广告 / 推广」标签并点其关闭按钮。
- **白名单保护**：系统设置、微信、支付宝、输入法等默认在白名单内，不会被自动点击；**自身界面绝不处理**。
- **多重防误触**：导航词排除（返回 / 首页 / 菜单等绝不点）、只点 ≤10% 屏幕的小按钮、排除顶部状态栏与底部导航区、排除 >50% 屏幕的广告本体。
- **点击节流**：全局 1 秒 + 同一 App 3 秒内最多点一次，杜绝「关闭后刷新重出」导致的反复开关死循环。
- **隐私友好**：仅在本机读取当前界面文字做匹配，**不联网、不上传、不收集任何数据**。

---

## 📦 下载与安装（最简方式）

仓库已附带**预编译好的 `AdSkipper.apk`**（minSdk 18 / targetSdk 35，调试签名，已 zipalign + apksigner 签名）。

1. 把 `AdSkipper.apk` 拷贝到手机，允许「未知来源」安装。
2. 打开 App → 点 **「开启无障碍」** → 在系统设置里找到 **AdSkipper 去广告** 并开启。
3. 返回（用「最近任务」或桌面图标返回 App，不要从设置深页返回）→ 全局生效。

> 安装前请在「应用信息」核对版本号为 **1.9**，确认装的是最新包。

---

## 🚀 使用

1. **开启无障碍服务**（见上）。这是本 App 工作的唯一必要权限。
2. **保活授权（强烈建议）**：打开 App → 点 **「自启动 / 后台运行」** 与 **「省电优化白名单」** 各授权一次，避免被系统杀掉（尤其小米澎湃 / HyperOS）。
3. **设置项说明**（App 内「详细设置」）：
   - ✅ **跳过按钮**：默认开启，最稳、最不会误触。
   - ⬜ **关闭按钮**：默认关闭，会点「× / 关闭 / 不感兴趣」等，更激进。
   - ⬜ **信息流推广卡片**：默认关闭。
   - ⬜ **右上角图标跳过**：默认关闭（实验）。
   - 关键字、白名单 App 列表均可勾选 / 编辑，保存后实时生效。
4. **返回 App 的正确姿势**：用「最近任务」或桌面图标回到 App；不要从系统设置深页直接返回（小米设置深页返回可能回不到 App）。

---

## 🔧 自定义规则（改源码）

| 想改什么 | 改哪里 |
| --- | --- |
| 某 App 的专属跳过词 | `app/src/main/java/com/adskipper/AdAccessibilityService.java` 的 `APP_RULES`（Map） |
| 通用跳过 / 关闭 / 广告标签关键字 | `app/src/main/java/com/adskipper/Prefs.java` 里的默认字符串（`skipKeywords` / `closeKeywords` / `adLabelKeywords`），或在 App 设置里直接改 |
| 导航 / 系统控件保护词 | `AdAccessibilityService.java` 的 `NAV_WORDS` |
| 受保护（不处理）的 App | `Prefs.java` 的 `defaultWhitelist()`，或在 App 设置里勾选 |
| 事件采样频率 | `app/src/main/res/xml/accessibility_service_config.xml` 的 `android:notificationTimeout` |

---

## 🛠 从源码构建

有两种方式。

### 方式 A：Android Studio（标准）

1. 安装 [Android Studio](https://developer.android.com/studio) 与 **SDK Platform 35**。
2. `File → Open` 选择本仓库根目录。
3. `Build → Build APK(s)`，产物在 `app/build/outputs/apk/debug/`。
4. 发布签名版：`Build → Generate Signed Bundle / APK`。

### 方式 B：离线脚本（无需 Android Studio，仅需 JDK 8）

适合没有 Android Studio、或机器只有 JDK 8 的环境。脚本 `build_apk.py` 只用 Android 官方命令行工具（`aapt2 / d8 / apksigner / zipalign`），手工产出 APK。

**准备（需自行下载，文件较大，已在 `.gitignore` 忽略，不要提交）：**

- `build-tools_r34-windows.zip` —— 取 `aapt2.exe` / `zipalign.exe`
- `platform-33_r02.zip` —— 取 `android.jar`
- `build-tools_r29.0.3-windows.zip` —— 取 Java 8 兼容的 `d8.jar` / `apksigner.jar`

把三个 zip 分别重命名为 **`bt.zip` / `plat.zip` / `bt_old.zip`**，放到 `build_apk.py` 同目录，然后运行：

```bash
python build_apk.py
```

产物为 `AdSkipper.apk`。脚本会自行解压到 `bt_unzip/`、`plat_unzip/`、`bt_old_unzip/`（已忽略）。

---

## 📝 版本与更新

- **v1.9**：修复 AdSkipper 自身在开机后被反复弹出的问题（`BootReceiver` 的无障碍状态检测格式写错，已改用正确的 `Prefs.isServiceEnabled()`；无障碍已开启则绝不再弹）。
- **v1.8**：修复「自动弹到 App 首页」——匹配由子串 `contains` 改为 `equals` / `startsWith`，避免「不可跳过」被误判为跳过按钮；扩充导航词保护。
- **v1.7**：新增点击节流，修复信息流关闭导致的「反复开关」死循环。
- **v1.6**：兼容 HyperOS 设置深页返回；白名单保护系统设置与自身 App。
- **v1.5**：`safeClick` 多重防误触，修复误点返回 / 首页。
- **v1.4**：同时匹配文字与描述，修复跳过按钮识别不到。
- **v1.3**：`targetSdk 35`，消除「旧版安卓」提示与窄屏兼容模式；移除前台服务避免 Android 14+ 崩溃。
- **v1.0–1.2**：初始版本、XML 布局与浅色主题修复。

---

## ❓ 常见问题（FAQ）

- **为什么需要无障碍权限？** 这是 Android 在不 Root 情况下，唯一能合法自动点击界面控件的通道。本 App 只用它点广告**自带**的跳过入口，并严格限制点击范围（小按钮 + 导航保护 + 白名单）。
- **小米 / 澎湃 反复杀后台、偶尔弹回 App？** 在 App 内点「自启动 / 后台运行」「省电优化白名单」完成授权；授权后系统不再重建进程，该现象消失。
- **某 App 的跳过没被点？** 多半是它的跳过按钮文字不在默认词里。可在 App 设置里加关键字，或在 `APP_RULES` 给该包名加精确规则。
- **会不会误点支付 / 确认？** 默认只开「跳过」，且 `safeClick` 多重保护；微信 / 支付宝 / 输入法 / 系统设置默认在白名单内，不会被处理。

---

## 🔒 隐私

仅在本机读取当前界面文字做匹配，**不联网、不上传、不收集任何数据**。

---

## ⚠️ 声明

本软件仅自动点击广告**自带**的「跳过 / 关闭」入口，**不破解、不屏蔽广告内容本身**，仅供个人学习与研究使用。请遵守所在地区的法律法规与相关 App 的服务条款。

---

## 📄 开源协议

[MIT](LICENSE)
