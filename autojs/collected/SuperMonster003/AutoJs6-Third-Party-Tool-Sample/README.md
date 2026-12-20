<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>第三方插件示例: 用 Kotlin 与 Java 为 AutoJs6 的脚本和 MCP 添加自己的工具</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 语言

******

本 README 提供以下语言版本:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md) [当前]
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### 简介

******

从插件工具契约 v1 起, 一个 Android 应用无需修改 [AutoJs6](https://github.com/SuperMonster003/AutoJs6) 就能为它添加工具: 插件在工具目录中描述每个工具 (名称, 说明, 参数, 风险等级), AutoJs6 负责列出工具, 校验每次调用并转发给插件. 脚本经 `plugins.tools` 调用这些工具, AI 客户端经 [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server) 调用. 本仓库是这样一个插件的完整可运行示例, 也是编写自己的工具插件的接入指南.

仓库包含两个模块, 实现同样的三个工具: `ktsample` 用 Kotlin 编写, `javasample` 用 Java 编写. 两者都基于契约库中可选的基类 `PluginToolProviderService`, 只使用 Maven Central 与 Google 的公开库.

APK 使用自己专用的签名, 而不是 AutoJs6 官方插件的证书. 因此 AutoJs6 把它们当作普通的第三方插件对待: 它们会出现在插件中心, 在你授权之前不会被使用, 它们的工具在 MCP 中也默认关闭, 直到你手动开启. 示例完整演示了这一流程.

******

### 要求

******

- AutoJs6 6.8.0 或更高版本 (插件工具契约 v1, 以及插件中心对只提供工具服务的插件的发现)
- Android 7.0 (API 24) 或更高版本
- 构建: JDK 17 或更高版本, Android Gradle Plugin 9.x, compileSdk 36 或更高; 使用 Kotlin 时需 Kotlin 2.1 或更高版本

******

### 工具

******

| 工具 | 风险等级 | 作用 |
|---|---|---|
| `hash` | `readonly` | 计算文件的 MD5, SHA-1 与 SHA-256 摘要 (文件参数, 经描述符读取, 不复制文件) |
| `thumbnail` | `write` | 把图片文件或当前屏幕缩小并写成 PNG 文件 (图片参数与文件输出) |
| `split` | `write` | 把文本文件按 N 行切分到一个目录中, 已存在的分片会跳过 (目录输出) |

AutoJs6 把工具命名为 `<short name>_<tool>`: Kotlin 模块提供 `ktsample_hash`, `ktsample_thumbnail` 与 `ktsample_split`, Java 模块以 `javasample_` 开头提供同样的工具. MCP 客户端看到的名称是 `mcp__autojs6__ktsample_hash` 等.

******

### 快速开始

******

- 从 [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage) 安装 `ktsample` 或 `javasample` (也可以两个都装), 或者自行构建 APK (见下文).
- 打开 AutoJs6 > 插件中心, 启用该插件并授权. 在此之前 AutoJs6 不会绑定第三方插件.
- 在脚本中调用这些工具, 或者让 AI 客户端经 MCP Server 调用.

在脚本中 (路径相对于脚本的工作目录):

```js
// Kotlin 模块提供的工具
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// 只读工具: result 就是工具返回的 JSON 对象
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// 图片参数 ('screen' 或路径) 与文件输出, 输出写到你指定的路径
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// 目录输出: 分片写入一个目录; 已存在的分片保持不变, 除非传入 overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// 某个工具没有出现? 提供者列表会说明原因 (未启用, 未授权, 目录被拒绝...)
console.log(plugins.tools.providers());
```

在 MCP Server 中, 第三方插件的工具默认关闭, 需要在其设置中手动开启, 因为工具说明会原样进入 AI 模型的上下文. `readonly` 工具跟随插件开关; `write` 工具另有一个默认关闭的开关.

******

### 编写自己的工具插件

******

以下步骤以 Kotlin 模块为例; Java 模块用 Java 完成同样的事情. 完整规则见 [协议文档](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (英文).

#### 1. 添加契约库

契约库包含 Binder 契约, 常量以及 `PluginToolProviderService`. 它会带上 `autojs6-common-plugin-api` (提供 `PluginInfo`) 与 Kotlin 标准库, 要求 `minSdk` 24 与 `compileSdk` 36 或更高.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

契约库也可以从 AutoJs6 源码发布到本地仓库, 再把 Gradle 属性 `autojs6.pluginApiRepo` 指向该仓库 (见 [契约库发布说明](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md), 英文); 本仓库的 `settings.gradle.kts` 已经读取这个属性.

#### 2. 导出提供者服务

导出一个响应 `org.autojs.plugin.TOOL_PROVIDER` 动作的服务, 并用 `org.autojs.permission.PLUGIN` 权限保护, 使只有 AutoJs6 能绑定它. 除此之外不需要其他声明: AutoJs6 会在插件中心列出只提供工具服务的插件, 名称与版本取自 `createPluginInfo`, 说明取自字符串资源 `plugin_description` (如果有).

```xml
<service
    android:name=".SampleToolProviderService"
    android:exported="true"
    android:permission="org.autojs.permission.PLUGIN">
    <intent-filter>
        <action android:name="org.autojs.plugin.TOOL_PROVIDER" />
    </intent-filter>
</service>
```

可选但推荐: 部分系统 (例如 ColorOS) 拒绝绑定从未运行过的应用. 为 `org.autojs.plugin.action.WAKE` 动作添加一个不可见的 Activity (见本仓库的 `WakeActivity` 与清单文件), AutoJs6 会启动它一次以唤醒插件.

#### 3. 在工具目录中描述工具

工具目录是一个 JSON 文档, 本示例把它放在 `src/main/assets/catalog.json`. 节选:

```json
{
  "shortName": "ktsample",
  "tools": [
    {
      "name": "hash",
      "title": "Hash a file (Kotlin sample)",
      "description": "Computes the MD5, SHA-1 and SHA-256 digests of a file and its size in bytes.",
      "inputSchema": {
        "type": "object",
        "properties": {
          "file": {"type": "string", "x-autojs6-type": "file", "description": "The file to hash."},
          "algorithms": {"type": "array", "items": {"type": "string", "enum": ["md5", "sha1", "sha256"]}, "minItems": 1, "maxItems": 3}
        },
        "required": ["file"],
        "additionalProperties": false
      },
      "risk": "readonly",
      "timeoutMs": 120000
    }
  ]
}
```

- `shortName`: 2 到 16 个小写字母或数字, 以字母开头, 在所有插件中唯一. 同一信任等级的两个插件声明同一个短名时, 两者都会被拒绝, 所以请选择自己独有的名称.
- `name`: 以 `_` 连接的小写单词; `<shortName>_<name>` 最多 50 个字符. `description` 使用英文, 会原样进入 AI 模型的上下文.
- `inputSchema`: 封闭的 JSON Schema 对象 (`additionalProperties: false`), 只能使用一个小的子集: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. 未知关键字会使工具无效. AutoJs6 会在你的代码运行前按 schema 校验每次调用并填入默认值.
- 顶层字符串上的 `x-autojs6-type` 把它变成 `image` (`'screen'` 或路径), `file` 或 `directory`: AutoJs6 检查路径, 打开文件, 交给你的是描述符而不是字符串.
- `outputSchema` (可选) 描述结果对象; `risk` 取 `readonly`, `write`, `destructive` 或 `network`; `timeoutMs` (默认 30000, 最大 300000) 与 `maxConcurrency` (默认 1, 最大 4) 可选.
- `outputs` 声明二进制输出: 文件为 `{name, mimeType}`, 目录为 `{name, kind: 'directory'}`. 输出写到哪里由调用方决定.

#### 4. 实现提供者

继承 `PluginToolProviderService`: 它负责应答 AutoJs6 的 Binder 调用, 检查契约版本, 拒绝目录之外的工具, 在工作线程上运行每次调用, 转发取消, 执行限额检查, 关闭全部描述符, 并保证每次调用只报告一次. 你只需要实现三个方法:

```kotlin
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        author = "Your Name"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
```

在 Java 中, 同样的类继承 `PluginToolProviderService` 并重写同样的三个方法; 契约库的每个辅助方法都有供 Java 使用的静态或 getter 形式 (见 `javasample` 模块).

```java
public class SampleToolProviderService extends PluginToolProviderService {

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        PluginToolInput input = call.requireInput("file");
        // ... read input.openStream(), check call.throwIfCancelled() now and then ...
        return new PluginToolResult(new JSONObject().put("bytes", 42)).withText("42 bytes");
    }

    // createPluginInfo() and createCatalogJson() as in Kotlin
}
```

#### 5. 输入, 输出与取消

- `call.arguments` 是普通参数组成的 JSON 对象. 图片, 文件与目录参数不在其中: 用 `call.requireInput(name)` / `call.input(name)` (单个文件) 或 `call.inputsOf(name)` (目录中的文件) 读取, 再调用 `openStream()` 或 `readBytes(maxBytes)`.
- 返回 `PluginToolResult(json)`, 可以附加 `.withText(summary)` 以及用于文件输出的 `.withOutput(name, mimeType, file | bytes | descriptor)`. 先调用 `call.wantsOutput(name)` 可以跳过调用方不需要的工作.
- 目录输出经 `call.directoryOutput(name)` 提供 `createDirectory(path)` 与 `openFile(path)`. 文件已存在且调用方未允许覆盖时, `openFile` 返回 null: 跳过它继续即可 (`existing` 列出这些路径). 只有调用成功时, AutoJs6 才会把文件移入目标目录.
- 耗时的工作要不时检查 `call.isCancelled` 或调用 `call.throwIfCancelled()`. 取消还会中断工作线程, `call.onCancel { ... }` 可以用来停止阻塞中的操作.

#### 6. 错误

- 抛出 `PluginToolException(code, message)`, code 取 `PluginToolErrorCodes` 中的值, 例如模型缺失时用 `NOT_READY`, 图片损坏时用 `INPUT_UNREADABLE`. message 使用英文, 会传给调用方.
- `IllegalArgumentException` (例如 Kotlin 的 `require` 抛出的) 报告为 `INVALID_ARGUMENTS`, 其他异常报告为 `FAILED`, 取消之后的一切失败都报告为 `CANCELLED`.

#### 7. 信任等级与开关

- 由 AutoJs6 作者签名的插件是 OFFICIAL; 其他作者的插件在用户于插件中心授权后成为 USER_GRANTED.
- 脚本可以调用已启用且已授权插件的全部工具.
- MCP Server 中 USER_GRANTED 插件的工具默认关闭, 需用户手动开启; 风险等级为 `write`, `destructive` 或 `network` 的工具还需要第二个开关. 请如实声明风险等级, 它决定了由哪个开关保护该工具.

#### 8. 限额

- 工具目录: 最多 256 KiB (UTF-8), 64 个工具
- 参数: 64 KiB; 结果 JSON 与文本合计: 512 KiB (UTF-8), 且不超过 192 Ki 个 UTF-16 码元
- 图片输入与文件输出: 每个 8 MiB; 文件输入: 每个 512 MiB; 每个目录参数最多 16 个文件
- 目录输出: 最多 100000 个文件, 路径最多 4096 字节 (每段 255 字节)
- 时间: 工具的 `timeoutMs`, 最多 300000 毫秒

#### 9. 测试

- 尽量让每个工具的逻辑不依赖 Android 类, 以便在 JVM 上测试 (见两个模块中的 `ToolLogicTest`).
- 在手机上, `plugins.tools.providers()` 显示每个提供者的状态, 以及 AutoJs6 拒绝工具目录或某个工具的原因; `plugins.tools.list()` 显示当前可用的工具.

******

### 构建本仓库

******

第二条命令从本地仓库而不是 Maven Central 获取契约库:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

没有 `sign.properties` 时, release APK 不签名. 把 `sign.properties.example` 复制为 `sign.properties` (已被 git 忽略), 指向你自己放在仓库之外的 keystore 并填写密码.

******

### 版本历史

******

##### v1.0.0 (2026-10-16)

* `新功能` Tool Sample (Kotlin) 与 Tool Sample (Java) 两个示例插件, 为 AutoJs6 的脚本和 MCP 提供 `hash` (文件摘要), `thumbnail` (图片文件或屏幕的缩略图) 与 `split` (文本文件切分) 三个工具
* `新功能` 十种语言的工具插件接入指南: 依赖, 清单, 工具目录, 提供者, 输入与输出, 错误, 信任等级与限额

******

### 链接

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [插件工具协议 v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (英文)
- [契约库发布到 Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (英文)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### 许可证

******

本示例以 [MIT 许可证](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE) 发布: 可以把任何部分复制到你自己的插件中.
