# TreaJS

> 基于 Node.js 的 Android 自动化平台，Kotlin + Jetpack Compose 重构版

## 简介

TreaJS 在 Android 设备上运行 Node.js 运行时，通过 JNI 桥接层将 Node.js 生态能力与 Android 系统 API 深度整合。内置脚本编辑器、悬浮窗控制台，提供完整的自动化 API（类似 AutoX），使用 JavaScript/TypeScript 编写自动化脚本。

### 核心特性

- **Node.js 运行时** — 集成 nodejs-mobile 的 libnode.so，支持 ES6+、npm 生态
- **内置脚本编辑器** — Jetpack Compose Material3 界面，代码高亮补全
- **完整自动化 API** — 无障碍服务、UI 控件选择器、屏幕截图、触摸模拟
- **悬浮窗支持** — 脚本运行状态监控、圆形菜单快速操作
- **独立 APK 打包** — 将脚本打包为独立 APK 文件
- **多 ABI 支持** — arm64-v8a / armeabi-v7a / x86_64

## 技术栈

| 层次 | 技术 |
|------|------|
| 语言 | Kotlin / JavaScript |
| UI | Jetpack Compose + Material3 |
| 运行时 | Node.js (nodejs-mobile) |
| 桥接层 | JNI + libtreajs_node_bridge.so |
| 构建 | Gradle Kotlin DSL |

## API 模块

| 模块 | 说明 |
|------|------|
| `app` | 应用启动、包管理、启动页注册 |
| `device` | 设备信息、屏幕尺寸、震动、唤醒 |
| `ui` | XML+JS 混合 UI 布局构建 |
| `files` | 文件读写、目录操作 |
| `floaty` | 悬浮窗创建与管理 |
| `console` | 脚本执行日志控制台 |
| `shell` | Shell 命令执行 |
| `http` | HTTP 客户端请求 |
| `images` | 图像处理、截图、OCR 识别 |
| `events` | 事件监听、全局按键事件 |
| `timers` | 定时器管理、延迟重试 |
| `threads` | 多线程/协程执行 |
| `crypto` | 加密/哈希/MD5/SHA |
| `media` | 多媒体文件操作 |
| `sensors` | 传感器数据读取 |
| `clipboard` | 剪贴板读写 |
| `dialogs` | 对话框 UI |
| `engines` | 多脚本引擎管理 |
| `keyboard` | 软键盘控制 |
| `models` | 数据模型与实体 |

## 构建

### 环境要求

- Android Studio Hedgehog 或更高
- JDK 17
- Android SDK 36
- NDK 28+

### 构建步骤

```bash
# 克隆仓库
git clone https://github.com/qtxtz/TreaJS.git
cd TreaJS

# 编译调试版本
./gradlew assembleDebug

# 编译发布版本
./gradlew assembleRelease
```

APK 输出路径：`app/build/outputs/apk/`

### ABI 分包

项目已启用 ABI 分包，构建产物按 CPU 架构分离：

- `app-arm64-v8a-debug.apk`
- `app-armeabi-v7a-debug.apk`
- `app-x86_64-debug.apk`
- `app-universal-debug.apk`（通用包）

## 使用说明

1. 安装 APK 后启动 TreaJS
2. 按提示授予悬浮窗、无障碍服务等必要权限
3. 在编辑器中编写或导入 JavaScript 脚本
4. 点击运行按钮执行脚本
5. 通过悬浮窗控制台查看运行日志

## 架构概览

```
TreaJsApp (Application)
  └─ TreaJsRuntime (运行时核心)
       ├─ TreaJsNodeEngine (Node.js JNI桥接)
       │    ├─ libc++_shared.so (C++运行时)
       │    ├─ libnode.so (Node.js)
       │    └─ libtreajs_node_bridge.so (JNI桥)
       ├─ API 模块层 (20+ 模块)
       ├─ TreaJsScriptEngine (脚本执行引擎)
       └─ JsBridge (JS双向通信)
```

## 许可证

本项目仅供学习和研究使用。
