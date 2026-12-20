# AutoJs6 Connector

JetBrains IDE 插件，通过 TCP Socket 连接 Android 设备上的 AutoJs6，在 IDE 中推送、运行脚本并实时查看日志。

- AutoJs6 项目：https://github.com/SuperMonster003/AutoJs6
- 参考 VSCode 扩展：https://github.com/SuperMonster003/AutoJs6-VSCode-Extension

## 环境要求

| 项目 | 要求 |
|------|------|
| JDK | 21 |
| Gradle | 8.x（项目自带 `gradlew`） |
| IDE | JetBrains 2025.3+（WebStorm / IntelliJ IDEA / PhpStorm / PyCharm 等） |
| AutoJs6 | Android 端 v6.7.0+，需开启服务端模式 |
| 网络 | IDE 与手机在同一局域网（Server LAN 模式） |

## 功能

- TCP 连接 AutoJs6 设备（Server LAN / Client LAN / ADB 三种模式）
- 右键菜单 / 快捷键一键推送运行 JS 脚本
- 底部 Console 实时显示设备日志
- 连接状态指示（Disconnected / Connecting / Connected）
- 自动注入 AutoJs6 API + Android Java 类的 TypeScript 类型定义，消除 IDE 警告并提供代码补全

## 项目结构

```
src/main/java/com/autojs6/plugin/
├── AutoJs6Plugin.kt                      # 核心：TCP 连接管理、消息收发
├── protocol/
│   ├── Frame.kt / FrameReader.kt / FrameWriter.kt   # 二进制帧协议
│   ├── Message.kt                       # JSON 消息解析（Gson）
│   └── MessageType.kt                   # 消息类型枚举
├── action/
│   ├── RunScriptAction.kt               # 右键 "Run on AutoJs6"
│   ├── StopScriptAction.kt              # 停止当前脚本
│   ├── StopAllScriptsAction.kt          # 停止所有脚本
│   └── ToggleConnectionAction.kt        # 连接/断开按钮
├── console/AutoJs6ConsoleView.kt         # 底部工具窗口 + 日志面板
├── settings/
│   ├── AutoJs6SettingsState.kt           # 持久化配置（IP、端口、连接模式）
│   └── AutoJs6SettingsConfigurable.kt   # Settings UI
├── connection/
│   ├── ConnectionMode.kt                # CLIENT_LAN / SERVER_LAN / ADB
│   └── ConnectionState.kt               # DISCONNECTED / CONNECTING / CONNECTED
├── types/AutoJs6TypeDefinitionStartup.kt # 项目打开时注入 .d.ts 类型定义
└── util/Dispatchers.kt                   # 协程调度器

src/main/resources/
├── META-INF/plugin.xml                  # 插件描述
├── autojs6-types/autojs6.d.ts           # AutoJs6 API + Android Java 类型定义
└── icons/autojs6.svg                    # 插件图标
```

## 开发

### 环境变量

构建时需指定 Gradle 缓存目录（按实际路径修改）：

```bash
# Git Bash
GRADLE_USER_HOME="E:/data/gradle_repository" ./gradlew.bat build

# CMD
set GRADLE_USER_HOME=E:\data\gradle_repository && gradlew.bat build

### 调试运行

启动带插件的 WebStorm 沙箱实例：

```bash
./gradlew.bat runIde
```

### 编译

```bash
./gradlew.bat build
```

### 打包

```bash
./gradlew.bat buildPlugin
```

输出：`build/distributions/autojs6-webstorm-plugin-<version>.zip`

## 安装

1. WebStorm → `File` → `Settings` → `Plugins`
2. 点击齿轮图标 → `Install Plugin from Disk...`
3. 选择 zip 文件，重启 IDE

## 使用

1. 手机打开 AutoJs6 → 设置 → 开启服务端模式（默认端口 7347）
2. IDE 底部出现 **AutoJs6 Console** 工具窗口
3. 点击设置按钮，配置连接模式和设备 IP
4. 点击连接，状态变为绿色即成功
5. 在 JS 文件上右键 → **Run on AutoJs6**，或使用快捷键 `Shift+Ctrl+R`

## 通信协议

IDE 与 AutoJs6 之间使用原始 TCP Socket + 自定义二进制分帧（非 WebSocket）：

```
帧结构: [4B payload_length (BE)] [4B payload_type] [payload]
payload_type: 1 = JSON, 2 = Binary
```

握手：TCP 连接后设备发送 `{"type":"hello","data":{...}}`，IDE 回复 hello，之后可发送 command。

## License

MIT

## 发布新版本

### 1. 更改版本号

需要同时修改两个文件：

**`build.gradle.kts`**
```kotlin
version = "x.y.z"
```

**`src/main/resources/META-INF/plugin.xml`**
```xml
<version>x.y.z</version>
```

并在 `plugin.xml` 中更新 `<change-notes>`，添加新版本的更新说明：

```xml
<change-notes><![CDATA[
    <b>v2.1.0</b>
    <ul>
        <li>功能描述1</li>
        <li>功能描述2</li>
    </ul>
    <br/>
    <b>v2.0.0</b>
    <ul>
        <li>旧版本功能描述</li>
    </ul>
]]></change-notes>
```

> `<change-notes>` 的内容会显示在插件市场的 "What's New" 区域。

### 2. Git 提交与推送

```bash
git add -A
git commit -m "release: vx.y.z - 版本描述"
```

```bash
git push
git tag -a vx.y.z -m "release: vx.y.z - 版本描述"
git push origin vx.y.z
```

### 3. 上传到 JetBrains 插件市场

通过 Gradle 直接发布（需先配置环境变量）：

```bash
# 需要设置环境变量：
# PUBLISH_TOKEN=你的插件市场Token

./gradlew.bat publishPlugin
```

或手动上传：
1. 打开 https://plugins.jetbrains.com
2. 登录 → 进入插件页面 → 点击 **Upload Update**
3. 选择 `build/distributions/autojs6-webstorm-plugin-<version>.zip`
4. 填写版本号和更新说明（会从 `<change-notes>` 读取）

### 4. GitHub Release

```bash
# 在 GitHub 上创建 Release
# 或使用命令行：
gh release create vx.y.z build/distributions/autojs6-webstorm-plugin-<version>.zip \
  --title "vx.y.z" \
  --notes "版本更新说明"
```
