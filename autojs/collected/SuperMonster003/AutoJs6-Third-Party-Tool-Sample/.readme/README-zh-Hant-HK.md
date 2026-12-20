<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>第三方插件示例: 用 Kotlin 與 Java 為 AutoJs6 的腳本和 MCP 添加自己的工具</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言

******

本 README 提供以下語言版本:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md) [當前]
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### 簡介

******

從插件工具契約 v1 起, 一個 Android 應用無需修改 [AutoJs6](https://github.com/SuperMonster003/AutoJs6) 就能為它添加工具: 插件在工具目錄中描述每個工具 (名稱, 說明, 參數, 風險等級), AutoJs6 負責列出工具, 校驗每次調用並轉發給插件. 腳本經 `plugins.tools` 調用這些工具, AI 客戶端經 [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server) 調用. 本倉庫是這樣一個插件的完整可運行示例, 也是編寫自己的工具插件的接入指南.

倉庫包含兩個模塊, 實現同樣的三個工具: `ktsample` 用 Kotlin 編寫, `javasample` 用 Java 編寫. 兩者都基於契約庫中可選的基類 `PluginToolProviderService`, 只使用 Maven Central 與 Google 的公開庫.

APK 使用自己專用的密鑰簽名, 而不是 AutoJs6 官方插件的證書. 因此 AutoJs6 把它們當作普通的第三方插件對待: 它們會出現在插件中心, 在你於插件中心授權之前不會被使用, 它們的工具在 MCP 中也默認關閉, 直到你手動開啓. 示例完整演示了這一流程.

******

### 要求

******

- AutoJs6 6.8.0 或更高版本 (插件工具契約 v1, 以及插件中心對只提供工具服務的插件的發現)
- Android 7.0 (API 24) 或更高版本
- 構建: JDK 17 或更高版本, Android Gradle Plugin 9.x, compileSdk 36 或更高; 使用 Kotlin 編寫代碼時需 Kotlin 2.1 或更高版本

******

### 工具

******

| 工具 | 風險等級 | 作用 |
|---|---|---|
| `hash` | `readonly` | 計算文件的 MD5, SHA-1 與 SHA-256 摘要 (文件參數, 經描述符讀取, 不複製文件) |
| `thumbnail` | `write` | 把圖片文件或當前屏幕縮小並寫成 PNG 文件 (圖片參數與文件輸出) |
| `split` | `write` | 把文本文件按每 N 行切分到一個目錄中, 已存在的分片會跳過 (目錄輸出) |

AutoJs6 把工具命名為 `<short name>_<tool>`: Kotlin 模塊提供 `ktsample_hash`, `ktsample_thumbnail` 與 `ktsample_split`, Java 模塊以 `javasample_` 開頭提供同樣的工具. MCP 客戶端看到的名稱是 `mcp__autojs6__ktsample_hash` 等.

******

### 快速開始

******

- 從 [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage) 安裝 `ktsample` 或 `javasample` (也可以兩個都裝), 或者自行構建 APK (見下文).
- 打開 AutoJs6 > 插件中心, 啓用該插件並授權. 在此之前 AutoJs6 不會綁定第三方插件.
- 在腳本中調用這些工具, 或者讓 AI 客戶端經 MCP Server 調用.

在腳本中 (路徑相對於腳本的工作目錄):

```js
// Kotlin 模塊提供的工具
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// 唯讀工具: result 就是工具返回的 JSON 對象
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// 圖片參數 ('screen' 或路徑) 與文件輸出, 輸出寫到你指定的路徑
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// 目錄輸出: 分片寫入一個目錄; 已存在的分片保持不變, 除非傳入 overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// 某個工具沒有出現? 提供者列表會說明原因 (未啓用, 未授權, 工具目錄被拒絕...)
console.log(plugins.tools.providers());
```

在 MCP Server 中, 第三方插件的工具默認關閉, 需要在其設置中手動開啓, 因為工具說明會按作者所寫的原樣傳給 AI 模型. `readonly` 工具跟隨插件開關; `write` 工具另有第二個開關, 默認關閉.

******

### 編寫自己的工具插件

******

以下步驟以 Kotlin 模塊為例; Java 模塊用 Java 完成同樣的事情. 完整規則見 [協議文檔](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. 添加契約庫

契約庫包含 Binder 契約, 常量以及 `PluginToolProviderService`. 它會帶上 `autojs6-common-plugin-api` (提供 `PluginInfo`) 與 Kotlin 標準庫, 要求 `minSdk` 24 與 `compileSdk` 36 或更高.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

契約庫亦可以從 AutoJs6 源碼發佈到本地倉庫, 再把 Gradle 屬性 `autojs6.pluginApiRepo` 指向該倉庫 (見 [發佈契約庫](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); 本倉庫的 `settings.gradle.kts` 已經讀取這個屬性.

#### 2. 導出提供者服務

導出一個響應 `org.autojs.plugin.TOOL_PROVIDER` 動作的服務, 並用 `org.autojs.permission.PLUGIN` 權限保護, 使只有 AutoJs6 能綁定它. 除此之外不需要其他聲明: AutoJs6 會在插件中心列出只提供工具服務的插件, 名稱與版本取自 `createPluginInfo`, 說明取自字符串資源 `plugin_description` (如果有).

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

可選但推薦: 部分系統 (例如 ColorOS) 拒絕綁定從未運行過的應用. 為 `org.autojs.plugin.action.WAKE` 動作添加一個不可見的 Activity (見本倉庫的 `WakeActivity` 與清單文件), AutoJs6 會啓動它一次以喚醒插件.

#### 3. 在工具目錄中描述工具

工具目錄是一個 JSON 文檔, 本示例把它放在 `src/main/assets/catalog.json`. 節選:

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

- `shortName`: 2 到 16 個小寫字母或數字, 以字母開頭, 在所有插件中唯一. 同一信任等級的兩個插件聲明同一個短名時, 兩者都會被拒絕, 所以請選擇自己獨有的名稱.
- `name`: 以 `_` 連接的小寫單詞; `<shortName>_<name>` 最多 50 個字符. `description` 使用英文, 會原樣傳給 AI 模型.
- `inputSchema`: 封閉的 JSON Schema 對象 (`additionalProperties: false`), 只能使用一個小的子集: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. 未知關鍵字會使工具無效. AutoJs6 會在你的代碼運行前按 schema 校驗每次調用並填入默認值.
- 頂層字符串上的 `x-autojs6-type` 把它變成 `image` (`'screen'` 或路徑), `file` 或 `directory`: AutoJs6 檢查路徑, 打開文件, 交給你的是描述符而不是字符串.
- `outputSchema` (可選) 描述結果對象; `risk` 取 `readonly`, `write`, `destructive` 或 `network`; `timeoutMs` (默認 30000, 最大 300000) 與 `maxConcurrency` (默認 1, 最大 4) 可選.
- `outputs` 聲明二進制輸出: 文件為 `{name, mimeType}`, 目錄為 `{name, kind: 'directory'}`. 輸出寫到哪裡由調用方決定.

#### 4. 實現提供者

繼承 `PluginToolProviderService`: 它負責應答 AutoJs6 的 Binder 調用, 檢查契約版本, 拒絕不在工具目錄中的工具, 在工作線程上運行每次調用, 轉發取消, 執行限額檢查, 關閉全部描述符, 並保證每次調用恰好報告一次. 你只需要實現三個方法:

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

在 Java 中, 同樣的類繼承 `PluginToolProviderService` 並重寫同樣的三個方法; 契約庫的每個輔助方法都有供 Java 使用的靜態或 getter 形式 (見 `javasample` 模塊).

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

#### 5. 輸入, 輸出與取消

- `call.arguments` 是普通參數組成的 JSON 對象. 圖片, 文件與目錄參數不在其中: 用 `call.requireInput(name)` / `call.input(name)` (單個文件) 或 `call.inputsOf(name)` (目錄中的文件) 讀取, 再調用 `openStream()` 或 `readBytes(maxBytes)`.
- 返回 `PluginToolResult(json)`, 可以附加 `.withText(summary)` 以及用於文件輸出的 `.withOutput(name, mimeType, file | bytes | descriptor)`. 先調用 `call.wantsOutput(name)` 可以跳過沒有人需要的工作.
- 目錄輸出經 `call.directoryOutput(name)` 提供 `createDirectory(path)` 與 `openFile(path)`. 文件已存在且調用方未允許覆蓋時, `openFile` 返回 null: 跳過它繼續即可 (`existing` 列出這些路徑). 只有調用成功時, AutoJs6 才會把文件移到目標位置.
- 耗時的工作要不時檢查 `call.isCancelled` 或調用 `call.throwIfCancelled()`. 取消還會中斷工作線程, `call.onCancel { ... }` 可以用來停止阻塞中的操作.

#### 6. 錯誤

- 拋出 `PluginToolException(code, message)`, code 取 `PluginToolErrorCodes` 中的值, 例如模型缺失時用 `NOT_READY`, 圖片損壞時用 `INPUT_UNREADABLE`. message 使用英文, 會傳給調用方.
- `IllegalArgumentException` (例如 Kotlin 的 `require` 拋出的) 報告為 `INVALID_ARGUMENTS`, 其他異常報告為 `FAILED`, 取消之後的一切都報告為 `CANCELLED`.

#### 7. 信任等級與開關

- 由 AutoJs6 作者簽名的插件是 OFFICIAL; 其他作者的插件在用戶於插件中心授權後成為 USER_GRANTED.
- 腳本可以調用已啓用且已授權插件的全部工具.
- MCP Server 中 USER_GRANTED 插件的工具默認關閉, 需用戶手動開啓; 風險等級為 `write`, `destructive` 或 `network` 的工具還需要第二個開關. 請如實聲明風險等級, 它決定了由哪個開關保護該工具.

#### 8. 限額

- 工具目錄: 最多 256 KiB (UTF-8), 64 個工具
- 參數: 64 KiB; 結果 JSON 與文本合計: 512 KiB (UTF-8), 並且不超過 192 Ki 個 UTF-16 碼元
- 圖片輸入與文件輸出: 每個 8 MiB; 文件輸入: 每個 512 MiB; 每個目錄參數最多 16 個文件
- 目錄輸出: 最多 100000 個文件, 路徑最多 4096 字節 (每段 255 字節)
- 時間: 工具的 `timeoutMs`, 最多 300000 毫秒

#### 9. 測試

- 盡量讓每個工具的邏輯不依賴 Android 類, 以便在 JVM 上測試 (見兩個模塊中的 `ToolLogicTest`).
- 在手機上, `plugins.tools.providers()` 顯示每個提供者的狀態, 以及 AutoJs6 拒絕工具目錄或某個工具的原因; `plugins.tools.list()` 顯示當前可用的工具.

******

### 構建本倉庫

******

第二條命令從本地倉庫而不是 Maven Central 獲取契約庫:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

沒有 `sign.properties` 時, release APK 不簽名. 把 `sign.properties.example` 複製為 `sign.properties` (已被 git 忽略), 指向你自己放在倉庫之外的 keystore 並填寫密碼.

******

### 版本歷史

******

##### v1.0.0 (2026-10-16)

* `新功能` Tool Sample (Kotlin) 與 Tool Sample (Java) 兩個示例插件, 為 AutoJs6 的腳本及 MCP 提供 `hash` (檔案摘要), `thumbnail` (圖片檔案或屏幕的縮圖) 與 `split` (文本檔案分割) 三個工具
* `新功能` 十種語言的工具插件接入指南: 依賴, 清單, 工具目錄, 提供者, 輸入與輸出, 錯誤, 信任等級與限額

******

### 連結

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [插件工具協議 v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (英文)
- [將契約庫發佈到 Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (英文)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### 許可證

******

本示例以 [MIT 許可證](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE) 發佈: 可以把任何部分複製到你自己的插件中.
