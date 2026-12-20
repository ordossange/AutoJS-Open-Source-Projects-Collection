<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>第三方外掛範例: 以 Kotlin 與 Java 為 AutoJs6 的指令碼和 MCP 新增自己的工具</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言

******

本 README 提供以下語言版本:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md) [目前]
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

從外掛工具契約 v1 起, Android 應用程式無須修改 [AutoJs6](https://github.com/SuperMonster003/AutoJs6) 就能為它新增工具: 外掛在工具目錄中描述每個工具 (名稱, 說明, 參數, 風險等級), AutoJs6 負責列出工具, 驗證每次呼叫並轉送給外掛. 指令碼透過 `plugins.tools` 呼叫這些工具, AI 用戶端則透過 [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server) 呼叫. 本儲存庫是這類外掛的完整可執行範例, 也是撰寫自己的工具外掛的指南.

儲存庫包含兩個模組, 實作同樣的三個工具: `ktsample` 以 Kotlin 撰寫, `javasample` 以 Java 撰寫. 兩者都以契約程式庫中可選用的基礎類別 `PluginToolProviderService` 為基礎, 只使用 Maven Central 與 Google 的公開程式庫.

APK 使用自己專用的金鑰簽署, 而不是 AutoJs6 官方外掛的憑證. 因此 AutoJs6 將它們視為一般的第三方外掛: 它們會出現在外掛中心, 在你於外掛中心授權之前不會被使用, 它們的工具在 MCP 中也預設關閉, 直到你手動開啟. 本範例完整示範了這個流程.

******

### 需求

******

- AutoJs6 6.8.0 或更新版本 (外掛工具契約 v1, 以及外掛中心對僅提供工具之外掛的偵測)
- Android 7.0 (API 24) 或更新版本
- 建置: JDK 17 或更新版本, Android Gradle Plugin 9.x, compileSdk 36 或更高; 使用 Kotlin 撰寫程式碼時需 Kotlin 2.1 或更新版本

******

### 工具

******

| 工具 | 風險等級 | 用途 |
|---|---|---|
| `hash` | `readonly` | 計算檔案的 MD5, SHA-1 與 SHA-256 摘要 (檔案參數, 透過描述元讀取, 不複製檔案) |
| `thumbnail` | `write` | 將圖片檔案或目前螢幕縮小並寫成 PNG 檔案 (圖片參數與檔案輸出) |
| `split` | `write` | 將文字檔案按每 N 行切分到一個目錄中, 已存在的分片會略過 (目錄輸出) |

AutoJs6 將工具命名為 `<short name>_<tool>`: Kotlin 模組提供 `ktsample_hash`, `ktsample_thumbnail` 與 `ktsample_split`, Java 模組以 `javasample_` 開頭提供同樣的工具. MCP 用戶端看到的名稱是 `mcp__autojs6__ktsample_hash` 等.

******

### 快速開始

******

- 從 [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage) 安裝 `ktsample` 或 `javasample` (也可以兩個都裝), 或自行建置 APK (見下文).
- 開啟 AutoJs6 > 外掛中心, 啟用該外掛並授權. 在此之前 AutoJs6 不會繫結第三方外掛.
- 在指令碼中呼叫這些工具, 或讓 AI 用戶端透過 MCP Server 呼叫.

在指令碼中 (路徑相對於指令碼的工作目錄):

```js
// Kotlin 模組提供的工具
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// 唯讀工具: result 就是工具傳回的 JSON 物件
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// 圖片參數 ('screen' 或路徑) 與檔案輸出, 輸出寫到你指定的路徑
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// 目錄輸出: 分片寫入一個目錄; 已存在的分片保持不變, 除非傳入 overwrite: true
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// 某個工具沒有出現? 提供者清單會說明原因 (未啟用, 未授權, 工具目錄遭拒...)
console.log(plugins.tools.providers());
```

在 MCP Server 中, 第三方外掛的工具預設關閉, 需在其設定中手動開啟, 因為工具說明會依作者所寫的原樣傳給 AI 模型. `readonly` 工具跟隨外掛的開關; `write` 工具另有第二道開關, 預設關閉.

******

### 撰寫自己的工具外掛

******

以下步驟以 Kotlin 模組為例; Java 模組以 Java 完成同樣的事. 完整規則見 [協定文件](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md).

#### 1. 加入契約程式庫

此程式庫包含 Binder 契約, 常數以及 `PluginToolProviderService`. 它會一併引入 `autojs6-common-plugin-api` (提供 `PluginInfo`) 與 Kotlin 標準程式庫, 需要 `minSdk` 24 與 `compileSdk` 36 或更高.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

契約程式庫也可從 AutoJs6 原始碼發布到本機儲存庫, 再將 Gradle 屬性 `autojs6.pluginApiRepo` 指向該儲存庫 (見 [發布契約程式庫](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md)); 本儲存庫的 `settings.gradle.kts` 已會讀取這個屬性.

#### 2. 匯出提供者服務

匯出一個回應 `org.autojs.plugin.TOOL_PROVIDER` 動作的服務, 並以 `org.autojs.permission.PLUGIN` 權限保護, 讓只有 AutoJs6 能繫結它. 除此之外不需要其他宣告: AutoJs6 會在外掛中心列出只提供工具的外掛, 名稱與版本取自 `createPluginInfo`, 說明則取自字串資源 `plugin_description` (若有).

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

選用但建議: 部分系統 (例如 ColorOS) 會拒絕繫結從未執行過的應用程式. 為 `org.autojs.plugin.action.WAKE` 動作新增一個不可見的 Activity (見本儲存庫的 `WakeActivity` 與資訊清單), AutoJs6 會啟動它一次以喚醒外掛.

#### 3. 在工具目錄中描述工具

工具目錄是一份 JSON 文件, 本範例將它放在 `src/main/assets/catalog.json`. 節錄:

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

- `shortName`: 2 到 16 個小寫字母或數字, 以字母開頭, 在所有外掛中唯一. 同一信任等級的兩個外掛宣告同一個短名稱時, 兩者都會遭拒, 所以請選擇自己獨有的名稱.
- `name`: 以 `_` 連接的小寫單字; `<shortName>_<name>` 最多 50 個字元. `description` 使用英文, 會依原樣傳給 AI 模型.
- `inputSchema`: 封閉的 JSON Schema 物件 (`additionalProperties: false`), 只能使用一個小型子集: `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. 未知的關鍵字會使工具無效. AutoJs6 會在你的程式碼執行前依 schema 驗證每次呼叫並填入預設值.
- 頂層字串上的 `x-autojs6-type` 會將它變成 `image` (`'screen'` 或路徑), `file` 或 `directory`: AutoJs6 會檢查路徑, 開啟檔案, 交給你的是描述元而不是字串.
- `outputSchema` (選用) 描述結果物件; `risk` 為 `readonly`, `write`, `destructive` 或 `network`; `timeoutMs` (預設 30000, 最大 300000) 與 `maxConcurrency` (預設 1, 最大 4) 為選用.
- `outputs` 宣告二進位輸出: 檔案為 `{name, mimeType}`, 目錄為 `{name, kind: 'directory'}`. 輸出寫到哪裡由呼叫端決定.

#### 4. 實作提供者

繼承 `PluginToolProviderService`: 它負責回應 AutoJs6 的 Binder 呼叫, 檢查契約版本, 拒絕不在工具目錄中的工具, 在工作執行緒上執行每次呼叫, 轉送取消, 強制執行各項限制, 關閉所有描述元, 並確保每次呼叫恰好回報一次. 你只需撰寫三個方法:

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

在 Java 中, 同一個類別繼承 `PluginToolProviderService` 並覆寫同樣的三個方法; 契約程式庫的每個輔助方法都有供 Java 使用的靜態或 getter 形式 (見 `javasample` 模組).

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

- `call.arguments` 是一般引數組成的 JSON 物件. 圖片, 檔案與目錄參數不在其中: 以 `call.requireInput(name)` / `call.input(name)` (單一檔案) 或 `call.inputsOf(name)` (目錄中的檔案) 讀取, 再呼叫 `openStream()` 或 `readBytes(maxBytes)`.
- 傳回 `PluginToolResult(json)`, 可選擇附加 `.withText(summary)` 以及用於檔案輸出的 `.withOutput(name, mimeType, file | bytes | descriptor)`. 先呼叫 `call.wantsOutput(name)` 可略過沒有人要求的工作.
- 目錄輸出經由 `call.directoryOutput(name)` 提供 `createDirectory(path)` 與 `openFile(path)`. 檔案已存在且呼叫端未允許覆寫時, `openFile` 會傳回 null: 略過它繼續即可 (`existing` 列出這些路徑). 只有呼叫成功時, AutoJs6 才會將檔案移至目標位置.
- 耗時的工作應不時檢查 `call.isCancelled` 或呼叫 `call.throwIfCancelled()`. 取消也會中斷工作執行緒, `call.onCancel { ... }` 可用來停止阻塞中的操作.

#### 6. 錯誤

- 拋出 `PluginToolException(code, message)`, code 取 `PluginToolErrorCodes` 中的值, 例如缺少模型時用 `NOT_READY`, 圖片損壞時用 `INPUT_UNREADABLE`. message 使用英文, 會傳給呼叫端.
- `IllegalArgumentException` (例如 Kotlin 的 `require` 拋出的) 會回報為 `INVALID_ARGUMENTS`, 其他例外回報為 `FAILED`, 取消之後的一切都回報為 `CANCELLED`.

#### 7. 信任等級與開關

- 由 AutoJs6 作者簽署的外掛為 OFFICIAL; 其他作者的外掛在使用者於外掛中心授權後成為 USER_GRANTED.
- 指令碼可以呼叫已啟用且已授權外掛的所有工具.
- MCP Server 中 USER_GRANTED 外掛的工具預設關閉, 需使用者手動開啟; 風險等級為 `write`, `destructive` 或 `network` 的工具還需要第二道開關. 請如實宣告風險等級: 它決定由哪個開關保護該工具.

#### 8. 限制

- 工具目錄: 最多 256 KiB (UTF-8), 64 個工具
- 引數: 64 KiB; 結果 JSON 與文字合計: 512 KiB (UTF-8), 且不超過 192 Ki 個 UTF-16 碼元
- 圖片輸入與檔案輸出: 每個 8 MiB; 檔案輸入: 每個 512 MiB; 每個目錄參數最多 16 個檔案
- 目錄輸出: 最多 100000 個檔案, 路徑最多 4096 位元組 (每段 255 位元組)
- 時間: 工具的 `timeoutMs`, 最多 300000 毫秒

#### 9. 測試

- 盡量讓每個工具的邏輯不依賴 Android 類別, 以便在 JVM 上測試 (見兩個模組中的 `ToolLogicTest`).
- 在手機上, `plugins.tools.providers()` 會顯示每個提供者的狀態, 以及 AutoJs6 拒絕工具目錄或某個工具的原因; `plugins.tools.list()` 會顯示目前可用的工具.

******

### 建置本儲存庫

******

第二條指令從本機儲存庫而非 Maven Central 取得契約程式庫:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

沒有 `sign.properties` 時, release APK 不會簽署. 將 `sign.properties.example` 複製為 `sign.properties` (已被 git 忽略), 將其指向你自己放在儲存庫之外的 keystore 並填入密碼.

******

### 版本歷史

******

##### v1.0.0 (2026-10-16)

* `新功能` Tool Sample (Kotlin) 與 Tool Sample (Java) 兩個範例外掛, 為 AutoJs6 的腳本與 MCP 提供 `hash` (檔案雜湊), `thumbnail` (圖片檔案或螢幕的縮圖) 與 `split` (文字檔案分割) 三個工具
* `新功能` 十種語言的工具外掛開發指南: 相依套件, 資訊清單, 工具目錄, 提供者, 輸入與輸出, 錯誤, 信任等級與限制

******

### 連結

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [外掛工具協定 v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (英文)
- [將契約程式庫發布到 Maven Central](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (英文)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### 授權條款

******

本範例以 [MIT 授權條款](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE) 發布: 可將任何部分複製到你自己的外掛中.
