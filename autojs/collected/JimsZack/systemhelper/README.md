<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <h1>SystemHelper</h1>
  <p>
    面向 Android 的系统辅助与自动化应用
  </p>

  <p><code>com.securitycenter.systemhelper</code></p>

  <p>
    <a href="https://github.com/JimsZack/systemhelper/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/JimsZack/systemhelper?label=Release"/></a>
    <a href="https://github.com/JimsZack/systemhelper/issues"><img alt="GitHub issues" src="https://img.shields.io/github/issues/JimsZack/systemhelper?color=A24232&label=Issues"/></a>
    <a href="https://github.com/JimsZack/systemhelper/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/JimsZack/systemhelper?color=534BAE&label=License"/></a>
    <br>
    <a href="https://developer.android.com/studio/archive"><img alt="Android Studio" src="https://img.shields.io/badge/Android%20Studio-2023.3+-B64FC8"/></a>
    <a href="https://www.jetbrains.com/idea/download/other.html"><img alt="IntelliJ IDEA" src="https://img.shields.io/badge/IntelliJ%20IDEA-2023.3+-EE4677"/></a>
  </p>
</div>

******

### 语言 (Languages)

******

当前自述文件 `README.md` 支持以下语言:

 - 简体中文 [zh-Hans] # 当前
 - [繁體中文 (香港) [zh-Hant-HK]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-HK.md)
 - [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-zh-Hant-TW.md)
 - [English [en]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-en.md)
 - [Français [fr]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-fr.md)
 - [Español [es]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-es.md)
 - [日本語 [ja]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ja.md)
 - [한국어 [ko]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ko.md)
 - [Русский [ru]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ru.md)
 - [العربية [ar]](https://github.com/JimsZack/systemhelper/blob/master/.readme/README-ar.md)

******

### 简介

******

SystemHelper 是一个独立维护的 Android 系统辅助与自动化应用。

本仓库是基于 AutoJs6 衍生并独立维护的下游项目, 不是 AutoJs6 官方项目或发行版。我们保留适用的上游许可证、版权和来源声明, 并逐步拆分应用身份、模块边界与本地审查后的插件实现。

* [上游项目历史与来源说明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md)
* [归档的协议规范](https://github.com/JimsZack/systemhelper/tree/master/docs/upstream-protocol)

******

### 功能

******

* 可用作 JavaScript IDE (代码补全/变量重命名/代码格式化)
* 支持基于 [无障碍服务](https://developer.android.com/reference/android/accessibilityservice/AccessibilityService) 的自动化操作
* 支持浮动按钮快捷操作 (脚本录制及运行/查看包名及活动/布局分析)
* 支持选择器 API 并提供控件遍历/获取信息/控件操作 (类似 [UiAutomator](https://developer.android.com/training/testing/ui-automator))
* 支持布局界面分析 (类似 Android Studio 的 LayoutInspector)
* 支持录制功能及录制回放
* 支持屏幕截图/保存截图/图片找色/图片匹配
* 支持 [E4X](https://zh.wikipedia.org/wiki/E4X) (ECMAScript for XML) 编写界面
* 支持将脚本文件或项目打包为 APK 文件
* 支持利用 Root 权限扩展功能 (屏幕点击/滑动/录制/Shell)
* 支持作为 Tasker 插件使用
* 支持连接 VSCode 进行桌面开发（需要单独维护的上游 [AutoJs6-VSCode-Extension](https://github.com/SuperMonster003/AutoJs6-VSCode-Extension)）

插件中心读取官方索引与已安装 manifest 中的原生页对齐信息，并在 16 KB 设备安装或启用不兼容版本前发出提示。[Android 16 KB 页面大小指南](https://developer.android.com/guide/practices/page-sizes)

插件中心列表是指向独立分发软件包的目录元数据，并非内置实现。索引条目或 APK 哈希不等于源码已验证；请参阅[插件来源清单与审查说明](https://github.com/JimsZack/systemhelper/blob/master/docs/upstream/README.md#plugin-center-sources)。

******

### 环境

******

- Android 操作系统
- [API](https://developer.android.com/guide/topics/manifest/uses-sdk-element#ApiLevels) [24](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N) ([7.0](https://zh.wikipedia.org/wiki/Android_Nougat)) [[N](https://developer.android.com/reference/android/os/Build.VERSION_CODES#N)] 及以上

SystemHelper 的 [发行页](https://github.com/JimsZack/systemhelper/releases) 目前提供 3 个 APK: arm64-v8a、armeabi-v7a 与 universal, 按内置原生库适用的 CPU 架构区分:

- `arm64-v8a`: 64 位 ARM 设备, 即近年的绝大多数手机与平板
- `armeabi-v7a`: 32 位 ARM 设备, 多为较旧的手机, 或只运行 32 位应用的系统
- `universal`: 包含以上全部 ABI, 可安装在任何设备上, 体积只略大于单一 ABI 版本 (以 6.8.0 为例约多 1.2 MB)

不确定下载哪个时, 选择文件名含 `universal` 的 APK; 各 APK 签名与版本号相同, 之后可以互相覆盖安装.

******

### 指南

******

应用文档位于仓库内 app/src/main/assets-app/doc/ 目录并随版本持续更新；上游 AutoJs6 文档的历史渊源见 docs/upstream/。

* [应用文档](https://github.com/JimsZack/systemhelper/tree/master/app/src/main/assets-app/doc)
* [疑难解答](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md)
* [项目编译构建](#project-compilation-and-build)

******

### 发行历史

******

# v6.9.2

###### 2026/12/10 - SystemHelper 6.9.2

* `新增` 更换为 SystemHelper 原创的盾牌与加号启动器图标.
* `优化` 生成的多语言 README 现区分上游手册与独立维护的 VSCode 扩展, 说明插件中心列表指向外部分发的软件包, 并提供 SystemHelper 构建步骤.
* `优化` 版本化协议快照现归档于 docs/upstream-protocol/, 并保留来源与许可声明.
* `优化` 部分依赖或本地库版本调整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v692)_

# v6.9.1

###### 2026/12/10 - SystemHelper 6.9.1

* `新增` Plugin Center 设置新增 File Inspector 内置源码开关. 默认关闭; 启用后使用随 SystemHelper 提供的内置实现, 关闭时保留独立插件回退路径.
* `优化` File Inspector 仅以只读方式访问用户选择的内容 URI, 并使用有界流式读取; 其源码以 MPL-2.0 许可集成, 上游来源与通知保留在 NOTICE.
* `优化` 部分依赖或本地库版本调整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v691)_

# v6.9.0

###### 2026/12/10 - SystemHelper 6.9.0

* `提示` SystemHelper 6.9.0 延续 AutoJs6 6.8.1 源码, 并使用独立的应用身份.
* `新增` Plugin Center 设置新增 APK Builder Template 的内置源码开关. 默认关闭; 启用后使用 SystemHelper 随包提供的实现, 关闭时继续使用独立插件.
* `修复` 宿主发布 APK 现在会同时打包内置模板和默认签名密钥库, CI 也会检查这两个资源.
* `优化` APK Builder 实现由宿主和独立插件项目共用; 插件来源清单记录索引来源和逐项审核状态.
* `优化` 部分依赖或本地库版本调整 _[`CHANGELOG.md`](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG.md#v690)_

##### 更多发行历史可参阅

* [CHANGELOG.md](https://github.com/JimsZack/systemhelper/blob/master/app/src/main/assets-app/doc/CHANGELOG-zh-Hans.md)

******

### <a id="project-compilation-and-build"></a>项目编译构建

******

在 Android Studio 中打开本仓库，并按 version.properties 配置 Android SDK/NDK；GitHub Actions 使用 JDK 21。

```sh
git clone https://github.com/JimsZack/systemhelper.git
cd systemhelper
./gradlew :app:assembleAppDebug
./gradlew :app:installAppDebug
./gradlew :app:testAppDebugUnitTest
```

本地 Release 签名可通过仓库根目录的 sign.properties 配置（该文件已被 Git 忽略）；缺少该文件时本地 Release 构建不会签名。请勿提交签名密钥或密码。

Android CI 会运行应用与模块测试、构建检查及 API 35 模拟器 URI/Intent 测试。发布前请确认 [GitHub Actions](https://github.com/JimsZack/systemhelper/actions) 全部通过。

******

### 贡献参与

******

贡献列表仅统计本仓库。请在 [GitHub Contributors](https://github.com/JimsZack/systemhelper/graphs/contributors) 或 [Pull Requests](https://github.com/JimsZack/systemhelper/pulls) 查看。