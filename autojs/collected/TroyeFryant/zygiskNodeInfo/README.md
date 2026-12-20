# Zygisk NodeInfo

> 用 Zygisk 注入目标 App，在其进程内**直接遍历原生 View 树**，通过一个 **TCP loopback 端口按需**把当前前台页面的节点信息（文字 / 资源 id / 类名 / 屏幕坐标 / 可点击等）以 JSON 返回。**不使用无障碍服务**。

一句话：给自动化脚本一个「不开无障碍、也能拿到控件树」的取数通道。

---

## 特性

- **不依赖无障碍（AccessibilityService）**：目标 App 检测不到你开了无障碍，也不占用系统唯一的无障碍焦点通道。
- **进程内直读 View 树**：数据源就是 App 自己的 `WindowManagerGlobal.mViews`，比无障碍事件更实时、更完整（含 Dialog / Popup）。
- **只回当前焦点窗口**：自动过滤被覆盖但未销毁的旧 Activity，避免拿到上一个页面的“幽灵节点”。
- **按需拉取（pull）**：客户端每次需要时连一次端口取一帧，agent 平时不做任何事，开销低、footprint 小。
- **TCP loopback，无需 root 读取**：客户端（另一个普通 App / 电脑 adb）直接连 `127.0.0.1:<port>`，绕开 unix socket 的 SELinux MLS 限制与「每-App 挂载命名空间」文件隔离。
- **目标包名 / 端口运行时可配**：改 `config.prop` 即可，无需重编。

---

## 工作原理

```
┌───────────────────────── 目标 App 进程 (untrusted_app) ─────────────────────────┐
│  Zygisk (native module.cpp)                                                     │
│    preAppSpecialize : 读 config.prop 判断是否目标；是→把 agent dex 读进内存      │
│    postAppSpecialize: InMemoryDexClassLoader 加载 agent → NodeAgent.start()      │
│                                                                                 │
│  agent (dex, 反射)                                                              │
│    ServerSocket 127.0.0.1:<port>  ← accept 一次                                 │
│    → 主线程遍历「当前有窗口焦点」的 View 树 → JSON → 写回 socket → close          │
└─────────────────────────────────────────────────────────────────────────────┘
                    ▲  连接一次取一帧
                    │  TCP loopback（untrusted_app 间标准放行）
┌───────────────────┴───────────────────┐
│  你的客户端：另一个 App / 电脑 adb      │
└───────────────────────────────────────┘
```

要点：

- Zygisk 在 `preAppSpecialize` 判断进程；非目标进程立刻 `DLCLOSE`，零残留。
- `getModuleDir()` 的 fd 只在 specialize 前有效，所以 **config 与 dex 都在 `preAppSpecialize` 读入内存**，`postAppSpecialize`（ART 就绪）再加载。
- `postAppSpecialize` 时宿主 `Application` 尚未创建，用**系统类加载器**作父加载器即可（agent 只依赖框架类 + 反射）。
- View 访问必须在主线程，agent 用主线程 `Handler.post` + 超时取回结果。

---

## 依赖

- 已 root 且启用 **Zygisk** 的设备（Magisk 内置 Zygisk，或 APatch/KernelSU 配 **Zygisk Next**）。
- 构建机：**Android NDK**（含 CMake 工具链）+ **Android SDK**（`d8`、`android.jar`）。

---

## 构建

```bash
export ANDROID_NDK=~/Library/Android/sdk/ndk/27.0.12077973
export ANDROID_SDK=~/Library/Android/sdk
./build.sh
# 产物：dist/zygisk_nodeinfo.zip
```

`build.sh` 会自动拉取官方 `zygisk.hpp`、用 `d8` 编 agent dex、用 CMake 编 `.so`、打包成 Magisk 模块 zip。默认只编 `arm64-v8a`，需要 32 位在脚本里加 `armeabi-v7a`。

---

## 配置

编辑 `module/config.prop`（打包进 zip；刷入后位于 `/data/adb/modules/zygisk_nodeinfo/config.prop`）：

```properties
# 目标 App 包名（只注入主进程）。多个用英文逗号分隔
package=com.android.settings

# TCP loopback 监听端口
port=28900
```

- 只匹配**主进程**（`nice_name == 包名`），自动跳过 `pkg:xxx` 子进程。
- 支持多包名：`package=com.a,com.b`。
- **改完 config.prop 需重启，或至少冷杀目标 App 让其重新被注入。**

---

## 刷入

Magisk App 里刷 `dist/zygisk_nodeinfo.zip`，或命令行：

```bash
adb push dist/zygisk_nodeinfo.zip /sdcard/Download/
adb shell su -c 'magisk --install-module /sdcard/Download/zygisk_nodeinfo.zip'
adb reboot
```

> 注意：`magisk --install-module` 对**已安装**的模块是把更新暂存到 `/data/adb/modules_update/`，**重启后才替换生效**。每次改动都要重启。

刷完重启后，打开目标 App，看日志确认已监听：

```bash
adb logcat -s ZygiskNodeInfo
# ... listening on 127.0.0.1:28900 pkg=com.android.settings
```

---

## 取节点

### 电脑侧（adb forward + Python）

```bash
adb forward tcp:28900 tcp:28900
python3 examples/dump.py                 # 打印整帧
python3 examples/dump.py --find 蓝牙      # 只打印文字含关键词的节点(带中心点坐标)
```

### 设备上直接连（nc）

```bash
adb shell 'timeout 3 nc 127.0.0.1 28900 </dev/null'
```

### 另一个 App 内（Kotlin）

```kotlin
fun fetchNodes(port: Int = 28900): String =
    java.net.Socket().use { s ->
        s.connect(java.net.InetSocketAddress("127.0.0.1", port), 500)
        s.soTimeout = 1500
        s.getInputStream().readBytes().toString(Charsets.UTF_8)
    }
```

> 客户端只需能创建 TCP socket（有 `INTERNET` 权限的普通 App 即可），**不需要 root**。

---

## 返回的 JSON

```json
{
  "ts": 1785057963757,
  "pkg": "com.android.settings",
  "activity": "com.android.settings.homepage.SettingsHomepageActivity",
  "nodes": [
    {
      "t": "蓝牙",                       // 文字（TextView）
      "id": "com.android.settings:id/title",
      "cls": "android.widget.TextView",
      "l": 132, "tp": 420, "r": 300, "b": 480,   // 屏幕坐标 left/top/right/bottom
      "clk": true,                       // isClickable
      "en": true,                        // isEnabled
      "vis": true                        // 是否 VISIBLE
    }
  ]
}
```

只输出「有文字」或「可点击」的节点（减小体积）。点击坐标取节点中心：`((l+r)/2, (tp+b)/2)`。

---

## 常见问题

- **连不上端口 / connection refused**
  目标 App 没被注入。检查：`config.prop` 包名是否正确、是否重启生效、目标 App **是否已重新打开**（Zygisk 在进程启动时注入）、目标 App 是否被加进了 Magisk **DenyList**（会阻止注入，务必移除）。

- **改了 config.prop 不生效**
  模块更新要**重启**；或冷杀目标 App 再打开。

- **拿到的节点是上一个页面的**
  本项目已只回「当前焦点窗口」，正常不会。若仍出现，多为你在页面切换动画中途取数，隔一帧重试即可。

- **WebView 里的内容拿不到**
  只遍历原生 View，WebView 内部 DOM 不可见（只看到 WebView 控件本身）。H5 页请配合其它手段。

- **为什么不用共享文件 / unix socket？**
  共享文件受 Android「每-App 挂载命名空间」隔离，别的进程默认看不到目标 App 私有目录；unix domain socket 跨 App 受 SELinux MLS(category) 限制常被拒。TCP loopback 两者都不沾。

---

## 与其它方案对比

| 方案 | 取控件树 | 目标可检测 | 需要开无障碍 | 实时性 | 适用面 |
|---|---|---|---|---|---|
| **本项目 (Zygisk 直读 View)** | ✅ 原生 View 全量 | 难（无无障碍特征、非目标进程零残留） | 否 | 高（进程内直读） | 已 root，追求隐蔽/稳定 |
| AccessibilityService（无障碍） | ✅ | 易（可枚举已启用无障碍服务） | 是 | 中（依赖事件/刷新） | 免 root，通用 |
| uiautomator2 (u2) | ✅ | 中（uiautomator/atx-agent 特征） | 否（走 UiAutomation） | 中 | 测试/自动化，免 root |
| AutoX.js / Auto.js | ✅（底层仍是无障碍） | 易 | 是 | 中 | 快速脚本，免 root |
| 纯图像/OCR（模板匹配、YOLO 等） | ❌（只有像素） | 难 | 否 | 低（依赖截屏） | 无控件信息时兜底 |

简单说：**免 root 选无障碍 / u2；已 root 且想更隐蔽、更实时，就用本项目直读 View。**

---

## 局限 & 提醒

- 只读，不做点击。点击请自行用 `input tap x y`（root）或其它方式，按返回坐标点。
- 仅覆盖原生 View；WebView / Flutter 的自绘内容拿不到结构。
- 需要 root + Zygisk，通用性不如无障碍。
- 仅供学习与自有设备上的自动化研究。请遵守目标 App 的服务条款与所在地法律，风险自负。

---

## License

MIT，见 [LICENSE](LICENSE)。`native/zygisk.hpp` 来自 [topjohnwu/zygisk-module-sample](https://github.com/topjohnwu/zygisk-module-sample)，版权归原作者。
