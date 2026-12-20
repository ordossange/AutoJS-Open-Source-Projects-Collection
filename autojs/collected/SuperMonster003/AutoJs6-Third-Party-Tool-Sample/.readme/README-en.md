<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>A sample third-party plugin that adds its own tools to AutoJs6 scripts and MCP, in Kotlin and in Java</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Languages

******

This README is available in the following languages:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md) [current]
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### Introduction

******

Since the plugin tool contract v1, an Android app can add tools to [AutoJs6](https://github.com/SuperMonster003/AutoJs6) without any change to AutoJs6: the plugin describes each tool (name, description, parameters, risk) in a catalog, and AutoJs6 lists the tools, checks every call and forwards it. Scripts call the tools through `plugins.tools`, AI clients through [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server). This repository is a complete, working example of such a plugin and the guide to writing your own.

It contains two modules with the same three tools: `ktsample` is written in Kotlin and `javasample` in Java. Both are built on `PluginToolProviderService`, the optional base class of the contract library, and use only public libraries from Maven Central and Google.

The APKs are signed with a key of their own, not with the certificate of the official AutoJs6 plugins. AutoJs6 therefore treats them like any plugin from a third party: they appear in the Plugin Center, stay unused until you authorize them there, and their tools stay off in MCP until you turn them on. The sample shows this whole path.

******

### Requirements

******

- AutoJs6 6.8.0 or later (plugin tool contract v1, and Plugin Center discovery of plugins that only provide tools)
- Android 7.0 (API 24) or later
- To build: JDK 17 or later, Android Gradle Plugin 9.x, compileSdk 36 or later; Kotlin 2.1 or later for Kotlin code

******

### Tools

******

| Tool | Risk | What it does |
|---|---|---|
| `hash` | `readonly` | Computes the MD5, SHA-1 and SHA-256 digests of a file (a file parameter, read through its descriptor without a copy) |
| `thumbnail` | `write` | Scales an image file or the current screen down and writes it as a PNG file (an image parameter and a file output) |
| `split` | `write` | Splits a text file into parts of N lines in a directory and skips parts that already exist (a directory output) |

AutoJs6 names a tool `<short name>_<tool>`: the Kotlin module provides `ktsample_hash`, `ktsample_thumbnail` and `ktsample_split`, the Java module the same tools under `javasample_`. MCP clients see them as `mcp__autojs6__ktsample_hash` and so on.

******

### Quick start

******

- Install `ktsample` or `javasample` (or both) from [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage), or build the APKs yourself (see below).
- Open AutoJs6 > Plugin Center, turn the plugin on and authorize it. AutoJs6 does not bind a third-party plugin before that.
- Call the tools from a script, or from an AI client through MCP Server.

In a script (paths are relative to the working directory of the script):

```js
// The tools of the Kotlin module
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// A readonly tool: the result is the JSON object of the tool
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// An image parameter ('screen' or a path) and a file output written to a path you choose
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// A directory output: the parts land in a directory; existing parts stay unless you pass overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// Why is a tool missing? The provider list tells (disabled, unauthorized, refused catalog...)
console.log(plugins.tools.providers());
```

In MCP Server, tools of third-party plugins are off until you turn them on in its settings, because their descriptions reach the AI model as the author wrote them. `readonly` tools follow the switch of the plugin; `write` tools sit behind a second switch that is off by default.

******

### Writing your own tool plugin

******

The steps below follow the Kotlin module; the Java module does the same in Java. The complete rules are in the [protocol document](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. Add the contract library

The library contains the Binder contract, the constants and `PluginToolProviderService`. It brings `autojs6-common-plugin-api` (for `PluginInfo`) and the Kotlin standard library with it, and needs `minSdk` 24 and `compileSdk` 36 or later.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

You can also publish the libraries from the AutoJs6 sources to a local repository and point the Gradle property `autojs6.pluginApiRepo` at it (see [Publishing the contract libraries](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); this repository already reads that property in `settings.gradle.kts`.

#### 2. Export the provider service

One exported service for the action `org.autojs.plugin.TOOL_PROVIDER`, guarded by the permission `org.autojs.permission.PLUGIN` so that only AutoJs6 can bind it. Nothing else is needed: AutoJs6 lists a plugin that only provides tools in its Plugin Center, with the name and version from `createPluginInfo` and the description from the string resource `plugin_description` when there is one.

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

Optional but recommended: some systems, such as ColorOS, refuse to bind an app that never ran. Add an invisible activity for the action `org.autojs.plugin.action.WAKE` (see `WakeActivity` and the manifest of this repository), and AutoJs6 starts it once to wake the plugin.

#### 3. Describe the tools in a catalog

The catalog is a JSON document; this sample keeps it in `src/main/assets/catalog.json`. Excerpt:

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

- `shortName`: 2 to 16 lowercase letters and digits starting with a letter, unique among all plugins. When two plugins of the same trust level claim one, both are refused, so pick a name of your own.
- `name`: lowercase words joined by `_`; `<shortName>_<name>` has at most 50 characters. `description` is English and reaches the AI model as written.
- `inputSchema`: a closed JSON Schema object (`additionalProperties: false`) within a small subset: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. Unknown keywords make the tool invalid. AutoJs6 checks every call against the schema and fills in defaults before your code runs.
- `x-autojs6-type` on a top-level string turns it into an `image` (`'screen'` or a path), a `file` or a `directory`: AutoJs6 checks the path, opens the file and hands you a descriptor instead of the string.
- `outputSchema` (optional) describes the result object; `risk` is `readonly`, `write`, `destructive` or `network`; `timeoutMs` (default 30000, at most 300000) and `maxConcurrency` (default 1, at most 4) are optional.
- `outputs` declares binary outputs: `{name, mimeType}` for a file, `{name, kind: 'directory'}` for a directory. The caller chooses where they go.

#### 4. Implement the provider

Subclass `PluginToolProviderService`: it answers the Binder calls of AutoJs6, checks the contract version, refuses tools that are not in the catalog, runs every call on a worker thread, forwards cancellation, enforces the limits, closes every descriptor and reports each call exactly once. You write three methods:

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

In Java the same class extends `PluginToolProviderService` and overrides the same three methods; every helper of the contract library has a static or getter form for Java (see the `javasample` module).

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

#### 5. Inputs, outputs and cancellation

- `call.arguments` is the JSON object of the ordinary arguments. Image, file and directory parameters are not in it: read them with `call.requireInput(name)` / `call.input(name)` (one file) or `call.inputsOf(name)` (the files of a directory), then `openStream()` or `readBytes(maxBytes)`.
- Return `PluginToolResult(json)`, optionally `.withText(summary)` and `.withOutput(name, mimeType, file | bytes | descriptor)` for file outputs. Ask `call.wantsOutput(name)` first to skip work nobody asked for.
- For a directory output, `call.directoryOutput(name)` gives `createDirectory(path)` and `openFile(path)`. `openFile` returns null when the file exists and the caller did not allow overwriting: skip it and go on (`existing` lists those paths). AutoJs6 moves the files into place only when the call succeeds.
- Long work checks `call.isCancelled` or calls `call.throwIfCancelled()` now and then. Cancellation also interrupts the worker thread, and `call.onCancel { ... }` can stop blocking work.

#### 6. Errors

- Throw `PluginToolException(code, message)` with a code of `PluginToolErrorCodes`, for example `NOT_READY` while a model is missing or `INPUT_UNREADABLE` for a broken image. The message is English and reaches the caller.
- An `IllegalArgumentException` (such as from Kotlin's `require`) is reported as `INVALID_ARGUMENTS`, any other exception as `FAILED`, and everything after a cancellation as `CANCELLED`.

#### 7. Trust and switches

- Plugins signed by the AutoJs6 author are OFFICIAL; plugins from other authors become USER_GRANTED once the user authorizes them in the Plugin Center.
- Scripts may call every tool of an enabled and authorized plugin.
- MCP Server keeps the tools of USER_GRANTED plugins off until the user turns them on; tools with the risk `write`, `destructive` or `network` need a second switch. Declare the honest risk: it decides which switch guards the tool.

#### 8. Limits

- Catalog: at most 256 KiB of UTF-8 and 64 tools
- Arguments: 64 KiB; result JSON and text together: 512 KiB of UTF-8 and 192 Ki UTF-16 units
- Image inputs and file outputs: 8 MiB each; file inputs: 512 MiB each; up to 16 files per directory parameter
- Directory outputs: up to 100000 files, paths up to 4096 bytes (255 per segment)
- Time: the tool's `timeoutMs`, at most 300000 ms

#### 9. Testing

- Keep the logic of each tool free of Android classes where you can and test it on the JVM (see `ToolLogicTest` in both modules).
- On the phone, `plugins.tools.providers()` shows the state of every provider and the reasons AutoJs6 refused a catalog or a tool; `plugins.tools.list()` shows what is available.

******

### Building this repository

******

The second command uses contract libraries from a local repository instead of Maven Central:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

Without `sign.properties` the release APKs stay unsigned. Copy `sign.properties.example` to `sign.properties` (ignored by git), point it at your own keystore outside the repository and fill in the passwords.

******

### Changelog

******

##### v1.0.0 (2026-10-16)

* `feature` Tool Sample (Kotlin) and Tool Sample (Java), two sample plugins that add the tools `hash` (file digests), `thumbnail` (thumbnails of image files or the screen) and `split` (splitting text files into parts) to AutoJs6 scripts and MCP
* `feature` Ten-language guide to writing a tool plugin of your own: dependency, manifest, tool catalog, provider, inputs and outputs, errors, trust and limits

******

### Links

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [Plugin tool protocol v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (English)
- [Publishing the contract libraries to Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (English)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### License

******

The sample is released under the [MIT License](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE): copy any part of it into your own plugin.
