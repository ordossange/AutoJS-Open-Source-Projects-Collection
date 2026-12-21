# AutoX.js 项目架构与技术总结

> 本文档对 `AutoX.js`（Auto.js 社区维护版）进行架构层面的梳理，涵盖项目定位、技术栈、模块划分、核心机制、功能清单与构建流程。

## 1. 项目概述与定位

AutoX.js 是一个运行在 **Android 平台上的 JavaScript 自动化运行时 + 开发环境（IDE）**。它由原 Auto.js 项目（作者 hyb1996）的 4.1 版本 fork 而来，由社区继续维护，当前版本为 **6.5.8**。

核心思想：用户用 JavaScript 编写脚本，通过 Android 的**无障碍服务（AccessibilityService）**实现对屏幕控件的查找与操作（点击、滑动、输入、截图、OCR 等），从而完成日常的自动化与工作流任务。

与按键精灵等同类软件的区别在于：

- AutoX.js 以**控件**为操作单位（而非坐标），天然适配不同分辨率设备，兼容性更好；
- 绝大部分操作**无需 Root 权限**，只有精确坐标点击、滑动、录制等少数功能需要 Root；
- 不仅是一个脚本运行器，还内置 **JS IDE**、**UI 编写能力**、**脚本打包 APK** 等完整开发环境能力。

许可证采用 **GPL-V2**，同时因历史原因需遵循原 Auto.js 的 **MPL-2.0 + 非商业使用** 条款。

## 2. 技术栈

| 维度 | 内容 |
|------|------|
| 开发语言 | Kotlin + Java 混合 |
| 脚本引擎 | Rhino 1.7.14（Java 版 JS 引擎），自研 JS↔Java 桥接层 |
| 构建系统 | Gradle Kotlin DSL，AGP 8.0.2 |
| JDK | 17 |
| SDK 版本 | compileSdk 34 / targetSdk 28 / minSdk 21 |
| UI | Jetpack Compose + 传统 View/AppCompat 混用 |
| 核心库 | ButterKnife、AndroidAnnotations、RxJava2、Retrofit、OkHttp、Gson、Glide、EventBus、Ktor、WorkManager、JDeferred |
| 视觉/AI | PaddleOCR（C++ JNI）、Google MLKit、OpenCV、Tesseract |
| 产物 | ABI 分包 APK（arm64-v8a / armeabi-v7a） |

版本与 SDK 参数定义在 `project-versions.json`，依赖版本统一管理于 `gradle/libs.versions.toml`。

## 3. 多模块架构

`settings.gradle` 声明的模块如下：

- `app` — 主应用
- `automator` — 无障碍自动化框架
- `common` — 公共工具库
- `autojs` — 核心引擎
- `inrt` — 独立运行时模板（打包用）
- `apkbuilder` — APK 打包工具库
- `codeeditor` — Web 代码编辑器
- `paddleocr` — PaddleOCR 文字识别
- `LocalRepo` 下的本地依赖：`libtermexec`、`emulatorview`、`term`、`p7zip`、`OpenCV`

模块依赖关系：

```mermaid
flowchart TD
    app --> autojs
    app --> codeeditor
    app --> inrt
    app --> apkbuilder
    inrt --> autojs
    inrt --> automator
    autojs --> common
    autojs --> automator
    autojs --> paddleocr
    autojs --> LocalRepo
    codeeditor --> autojs
    automator --> common
    paddleocr --> common
```

各模块职责：

- **common**：公共工具库，提供文件 IO（`pio` 包）、网络连接（`AutoHttpURLConnection`）、AES 加密（`AdvancedEncryptionStandard`）、屏幕度量（`ScreenMetrics`）以及大量通用工具类。
- **automator**：无障碍自动化框架，封装 `AccessibilityService`，提供 `UiGlobalSelector` / `UiObject` / `UiObjectCollection` / `Filter` 等控件选择与操作模型。
- **autojs**：核心引擎，集成 Rhino、负责脚本加载与执行、暴露全部 JS API 模块、实现事件循环、浮窗、图像/OCR/Shell 等能力，是项目的心脏。
- **app**：主应用，提供脚本列表、编辑器入口、脚本打包、设置、布局分析器等界面。
- **codeeditor**：基于 vscode-mobile 移植的 Web 代码编辑器，通过 andserver + WebView 加载。
- **paddleocr**：百度 PaddleOCR 的文字识别，使用 C++ 本地推理（JNI）。
- **inrt**：生成 `template.apk` 模板，用于把脚本打包为独立 App。
- **apkbuilder**：APK 打包工具库。

## 4. 核心引擎（autojs 模块）

### 4.1 包结构

`autojs/src/main/java/com/stardust/autojs` 下主要包：

- `rhino` — Rhino 引擎集成与 JS↔Java 桥接
- `engine` — 脚本引擎抽象、模块加载、预处理、加密
- `execution` — 脚本执行
- `script` — 脚本源抽象（`ScriptSource` 及子类）
- `core` — 各能力子包（accessibility、console、cypto、database、eventloop、floaty、graphics、http、image、inputevent、looper、mlkit、opencv、permission、plugin、pref、record、storage、ui、util、web）
- `runtime` — 运行时（`ScriptRuntime`、`runtime/api` 下的 JS API 模块、`runtime/exception`）
- `codegeneration` — 代码生成（录制回放相关）
- `annotation` — 注解定义

### 4.2 Rhino 引擎集成

`rhino` 包负责把 Rhino 接入 Android 环境：

- `RhinoAndroidHelper` — 创建 Rhino `Context`，处理 Android 环境下的上下文配置。
- `AndroidContextFactory` — Rhino 的 `ContextFactory` 实现，用于在 Android 中创建和复用 `Context`。
- `AndroidClassLoader` — 让 Rhino 能加载 Android 平台类。
- `AutoJsContext` — 自定义的 JS 执行上下文。
- `TopLevelScope` — 顶层作用域，注入全局变量与内置模块。
- `ProxyJavaObject` / `ProxyObject` / `NativeJavaObjectWithPrototype` / `NativeJavaClassWithPrototype` / `BindingNativeJavaObject` — JS 对象与 Java 对象之间的包装与绑定机制。
- `NoSecurityController` — 关闭 Rhino 的安全限制，允许脚本访问 Java 类。

### 4.3 脚本引擎调度

脚本引擎的管理由三部分协作完成：

- `ScriptEngineManager`（`engine` 包）— 维护引擎集合，按名称（如 `JavaScriptSource.ENGINE`）注册引擎供应商，支持 `registerEngine` / `stopAll`，并监听引擎生命周期。
- `ScriptEngineService` — 对外的服务门面，负责把 `ScriptSource` 交给合适的 `ScriptEngine` 执行。
- `JavaScriptEngine` / `RhinoJavaScriptEngine` — 具体的引擎实现。`RhinoJavaScriptEngine` 在构造时进入 Rhino `Context`，创建 `TopLevelScope` 作用域，并通过 `ScopeRequire`、`AssetAndUrlModuleSourceProvider` 加载 `init.js` 等模块。

### 4.4 脚本生命周期（数据流）

```mermaid
flowchart LR
    A["ScriptSource<br/>(抽象)"] --> B["ScriptEngineService<br/>调度"]
    B --> C["RhinoJavaScriptEngine<br/>编译执行"]
    C --> D["ScriptRuntime<br/>运行时"]
    D --> E["JS API 模块<br/>(runtime/api)"]
    E --> F["automator<br/>无障碍操作"]
    E --> G["core 能力<br/>(图像/OCR/Shell)"]
    F --> H["AccessibilityService<br/>系统无障碍服务"]
```

`ScriptSource` 是脚本来源的抽象，其子类包括：

- `JavaScriptSource` / `JavaScriptFileSource` — 常规 JS 文件来源
- `AutoFileSource` — 自动识别的文件来源
- `StringScriptSource` — 字符串来源
- `SequenceScriptSource` — 序列来源
- `EncryptedScriptFileHeader` — 加密脚本文件头（配合 `engine/encryption` 与 `engine/preprocess` 实现脚本加密）

脚本被加载后，由 `ScriptEngineService` 依据引擎类型分派，最终交给 `RhinoJavaScriptEngine` 编译并执行。

### 4.5 运行时与事件循环

`ScriptRuntime`（`runtime` 包）是脚本运行时的核心对象，聚合了几乎全部 JS API 模块，包括 `Console`、`Device`、`Dialogs`、`Engines`、`Events`、`Files`、`Floaty`、`Images`、`Media`、`Plugins`、`Sensors`、`Threads`、`Timers`、`UI`、`GoogleMLKit`、`AppUtils` 等，同时持有 `AccessibilityBridge`、`UiSelector`、`SimpleActionAutomator`、`Loopers` 等核心能力对象。

事件循环相关：

- `core/looper` 下的 `Loopers` 管理多个 Looper 线程（主线程、后台线程等），供脚本的定时器、协程、异步任务使用。
- `Timers`（`runtime/api`）基于 Looper 提供 `setTimeout` / `setInterval` 等 JS 定时能力。
- `rhino/continuation` 提供脚本挂起/恢复（continuation）能力，支撑阻塞式 API 的异步实现。

### 4.6 JS↔Java 桥接与 API 暴露

- `@ScriptInterface` 注解（`annotation` 包，`SOURCE` 保留级别）用于标记需要暴露给 JS 的方法，是 API 暴露的语义标记。
- 通过 Rhino 的 `WrapFactory` 与 `ProxyJavaObject` 等桥接类，JS 代码可以调用 Java 对象的方法；`NativeJavaClassWithPrototype` 使 JS 侧能以带原型的方式访问 Java 类。

## 5. 无障碍自动化框架（automator 模块）

### 5.1 AccessibilityService 封装

`com.stardust.view.accessibility.AccessibilityService`（`AccessibilityService.kt`）继承系统无障碍服务，负责：

- 获取当前界面的根 `AccessibilityNodeInfo`；
- 维护服务实例的全局单例（供脚本侧 `auto.service` 访问）；
- 监听无障碍事件（配套 `AccessibilityNotificationObserver` 监听通知）。

`AccessibilityNodeInfoAllocator` / `AccessibilityNodeInfoHelper` 负责节点对象的分配与辅助操作。

### 5.2 选择器模型

核心类位于 `com.stardust.automator`：

- `UiGlobalSelector` — 全局选择器，定义查找控件时的过滤条件（文本、ID、类名、描述、是否可点击等）。
- `UiObject` — 继承 `AccessibilityNodeInfoCompat`，包装单个无障碍节点，提供 `parent()`、`child()` 等层级访问，以及点击、长按、滑动等操作入口。
- `UiObjectCollection` — 控件集合，支持遍历、按条件继续过滤、批量操作。
- `Filter`（`filter` 包）— 过滤条件抽象，`ByText`、`ByDescription` 等实现按文本、描述等条件筛选。

在 `autojs` 模块的 `core/accessibility` 下还有面向脚本的更高层封装：

- `UiSelector` — 脚本侧使用的链式选择器，基于 `UiGlobalSelector` 构建，提供 `text()`、`id()`、`className()`、`findOne()`、`find()` 等直观 API。
- `SimpleActionAutomator` — 封装无 Root 的点击、长按、滑动、文本输入等操作。
- `AccessibilityBridge` — 连接脚本运行时与底层 `AccessibilityService` 的桥梁。

### 5.3 操作实现

`simple_action` 包（`com.stardust.automator.simple_action`）定义控件操作，如 `FilterAction` 等。操作最终通过 `AccessibilityNodeInfoCompat` 的 `performAction` 下发到系统无障碍服务执行。

## 6. JS API 层（runtime/api）

`autojs/src/main/java/com/stardust/autojs/runtime/api` 下的模块及其对 JS 脚本暴露的职责：

| 模块 | 职责 |
|------|------|
| `Console` / `AbstractConsole` | `log` / `toast` 输出 |
| `AbstractShell` | shell 命令执行抽象 |
| `AppUtils` | 应用启动、应用信息、安装/卸载 |
| `Device` | 屏幕尺寸、震动、按键、电量等设备能力 |
| `Dialogs` | 对话框（输入框、选择框、确认框等） |
| `Engines` | 脚本引擎管理、多脚本并行执行 |
| `Events` | 按键、通知等事件监听 |
| `Files` | 文件读写 |
| `Floaty` | 悬浮窗 |
| `Images` | 截图、找色、找图（结合 OpenCV） |
| `Media` | 多媒体（音频/视频/图片处理） |
| `Sensors` | 传感器 |
| `Threads` | 线程管理 |
| `Timers` | 定时器（setTimeout / setInterval） |
| `UI` | UI 界面编写（支持 e4x/XML 布局） |
| `SevenZip` | 7zip 压缩解压 |
| `GoogleMLKit` | Google MLKit OCR 文字识别 |
| `Paddle` | PaddleOCR 文字识别 |
| `Plugins` | 插件机制 |

这些模块由 `ScriptRuntime` 统一实例化并注入到 JS 作用域中。

## 7. 应用层（app 模块）

主应用 `org.autojs.autojs` 的包结构与职责：

- `ui/main/MainActivity.kt` — 主界面，组织抽屉导航与脚本列表。
- `ui/main/scripts/ScriptListFragment.kt` — 脚本列表展示。
- `ui/main/drawer/DrawerPage.kt` — 抽屉导航（侧边栏菜单）。
- `ui/edit/editor/CodeEditText.java` / `EditorView.java` — 编辑器视图。
- `ui/build/BuildViewModel.kt` — 脚本打包构建逻辑（调用底层打包能力）。
- `ui/explorer/ExplorerViewKt.kt` — 文件浏览器。
- `model/script/Scripts.kt` — 脚本管理（列出、新建、导入、删除）。
- `timing/TimedTaskSettingActivity.java` — 定时任务设置。
- `devplugin/DevPlugin.kt` — 开发插件机制，用于连接 PC 端 VS Code 插件。
- 布局分析器 — 类似 Android Studio LayoutInspector，可分析界面层次、范围并获取控件信息。

## 8. 代码编辑器（codeeditor 模块）

基于 vscode-mobile 移植的 Web 代码编辑器，架构如下：

- 通过 **andserver**（本地 HTTP 服务）提供文件访问，`FileHttpServer.kt` 负责文件服务。
- `AssetWebViewClient.kt` 从 assets 加载编辑器页面。
- `JsBridge.kt` 作为 JS 与原生通信的桥梁。
- `PluginManager.kt` / `WebPlugin.kt` 管理编辑器插件，`@WebFunction` 注解标记可被 JS 调用的原生方法。
- `EditorAppManager.kt` 管理编辑器应用的加载与状态。
- `plugins/FileSystem.kt` 提供文件系统操作，`plugins/AppController.kt` 提供 App 控制能力。

构建时通过 `downloadEditor` 任务下载 vscode-mobile 的 `dist.zip` 到 assets（见 `codeeditor/build.gradle.kts`）。

## 9. 视觉与 OCR

### 9.1 PaddleOCR（paddleocr 模块）

- C++ 本地推理代码位于 `paddleocr/src/main/cpp`，包含：
  - `ocr_ppredictor.cpp` / `ppredictor.cpp` — 推理主流程；
  - `ocr_db_post_process.cpp` — 文本检测（DB）后处理；
  - `ocr_crnn_process.cpp` — 文本识别（CRNN）处理；
  - `ocr_cls_process.cpp` — 方向分类（CLS）处理；
  - `ocr_clipper.cpp` — 多边形裁剪。
- JNI/Kotlin 封装：`OCRPredictorNative.kt`、`Predictor.kt`、`OcrResultModel.kt`、`OcrResult.kt`（`com.baidu.paddle.lite.demo.ocr` 包）。
- 上层由 `autojs` 的 `runtime/api/Paddle.kt` 封装为 JS 可调用的 OCR API。

### 9.2 Google MLKit

`runtime/api/GoogleMLKit.kt` 基于 Google MLKit 的 `text-recognition`（含中文、日文、韩文、天城文模型）封装 OCR 能力。

### 9.3 图像处理

- `Images.kt` 提供截图、找色、找图能力；
- `core/opencv` 集成 OpenCV，支撑模板匹配、图像分析；
- `core/image` 提供截图捕获（`ScreenCapturer` / `ScreenCaptureManager`）与颜色处理（`Colors`）。

## 10. 独立 APK 打包机制（inrt 模块）

`inrt` 是一个独立的 Android application 模块，包名 `org.autojs.autoxjs.inrt`，是「脚本打包成独立 App」的核心机制：

- `inrt` 有 `common` 与 `template` 两个 product flavor：
  - `template` flavor 通过 `assembleTemplateRelease` 生成 `template.apk`（不含模型等大体积资源）。
  - `common` flavor 用于常规运行。
- `app` 模块的 `buildTemplateApp` / `buildDebugTemplateApp` 任务（见 `app/build.gradle.kts` 的 `copyTemplateToAPP`）把 `template.apk` 复制到 app 的 `assets` 目录。
- `inrt/src/main/assets/project` 下有 `project.json`、`main.js` 等示例脚本，运行时从 assets 加载脚本。
- `pluginclient` 包（`Router`、`JsonWebSocket`、`DevPluginService`、`DevPluginResponseHandler`、`AutoXKeepLiveService`）用于与 PC 插件通信（WebSocket）以及进程保活。
- `apkbuilder` 库负责实际的 APK 打包操作。

## 11. 构建与编译流程

环境要求：JDK 17 及以上。

调试版本（安装到设备）：

```shell
./gradlew app:buildDebugTemplateApp && ./gradlew app:assembleV6Debug && ./gradlew app:installV6Debug
```

发布版本（未签名）：

```shell
./gradlew app:buildTemplateApp && ./gradlew inrt:cp2APP && ./gradlew app:assembleV6
```

> Windows PowerShell < 7.0 需用 `;` 代替 `&&`。

产物路径：

- 调试版：`app/build/outputs/apk/v6/debug`
- 发布版：`app/build/outputs/apk/v6/release`

ABI 分包：通过 `splits` 机制生成 `armeabi-v7a`、`arm64-v8a` 两个 ABI 的 APK，并额外生成 universal 通用版（见 `app/build.gradle.kts`）。

## 12. 功能清单

1. 基于无障碍服务的简单易用自动操作函数。
2. 悬浮窗录制与运行。
3. 专业的 `UiSelector` 选择器 API（类似 UiAutomator，可作为移动端 UI 测试框架使用）。
4. 以 JavaScript 为脚本语言，支持代码补全、变量重命名、代码格式化、查找替换（JS IDE）。
5. 支持 e4x 编写界面，可将 JS 打包为 APK 独立应用。
6. Root 权限支持（精确坐标点击、滑动、录制、shell 命令）。
7. 截图、找色、找图等图像函数。
8. 可作为 Tasker 插件使用，结合 Tasker 完成日常工作流。
9. 内置界面分析工具（类似 LayoutInspector），分析界面层次与控件信息。
