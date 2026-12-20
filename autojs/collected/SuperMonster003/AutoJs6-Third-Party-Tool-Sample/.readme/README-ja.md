<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>AutoJs6 のスクリプトと MCP に独自のツールを追加するサードパーティー製プラグインのサンプル (Kotlin 版と Java 版)</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 言語

******

この README は以下の言語で提供されています:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md) [現在]
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md)

******

### はじめに

******

プラグインツール契約 v1 以降, Android アプリは [AutoJs6](https://github.com/SuperMonster003/AutoJs6) に一切手を加えずにツールを追加できます: プラグインはツールカタログで各ツール (名前, 説明, パラメーター, リスクレベル) を記述し, AutoJs6 はツールを一覧表示し, すべての呼び出しを検証して転送します. スクリプトは `plugins.tools` から, AI クライアントは [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server) からツールを呼び出します. このリポジトリはそのようなプラグインの完全に動作するサンプルであり, 独自のプラグインを作成するためのガイドでもあります.

同じ 3 つのツールを持つ 2 つのモジュールを含みます: `ktsample` は Kotlin で, `javasample` は Java で書かれています. どちらも契約ライブラリのオプションの基底クラス `PluginToolProviderService` をベースにしており, Maven Central と Google の公開ライブラリのみを使用します.

APK は AutoJs6 公式プラグインの証明書ではなく, 独自の鍵で署名されています. そのため AutoJs6 はこれらを他のサードパーティー製プラグインと同様に扱います: プラグインセンターに表示され, そこで許可するまで使用されず, そのツールは有効にするまで MCP でオフのままです. このサンプルはこの一連の流れを示します.

******

### 要件

******

- AutoJs6 6.8.0 以降 (プラグインツール契約 v1, およびツールのみを提供するプラグインのプラグインセンターでの検出)
- Android 7.0 (API 24) 以降
- ビルド: JDK 17 以降, Android Gradle Plugin 9.x, compileSdk 36 以降; Kotlin コードには Kotlin 2.1 以降

******

### ツール

******

| ツール | リスク | 機能 |
|---|---|---|
| `hash` | `readonly` | ファイルの MD5, SHA-1, SHA-256 ダイジェストを計算します (ファイルパラメーター, コピーせずにディスクリプター経由で読み取り) |
| `thumbnail` | `write` | 画像ファイルまたは現在の画面を縮小し, PNG ファイルとして書き出します (画像パラメーターとファイル出力) |
| `split` | `write` | テキストファイルを N 行ずつのパートに分割してディレクトリに書き出し, 既存のパートはスキップします (ディレクトリ出力) |

AutoJs6 はツールを `<short name>_<tool>` と命名します: Kotlin モジュールは `ktsample_hash`, `ktsample_thumbnail`, `ktsample_split` を提供し, Java モジュールは同じツールを `javasample_` で始まる名前で提供します. MCP クライアントからは `mcp__autojs6__ktsample_hash` のように見えます.

******

### クイックスタート

******

- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage) から `ktsample` または `javasample` (または両方) をインストールするか, APK を自分でビルドします (下記参照).
- AutoJs6 > プラグインセンターを開き, プラグインを有効にして許可します. それまで AutoJs6 はサードパーティー製プラグインにバインドしません.
- スクリプトから, または MCP Server 経由で AI クライアントからツールを呼び出します.

スクリプトでは (パスはスクリプトの作業ディレクトリからの相対パス):

```js
// Kotlin モジュールのツール
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// 読み取り専用ツール: result はツールの JSON オブジェクト
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// 画像パラメーター ('screen' またはパス) と, 指定したパスに書き出されるファイル出力
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// ディレクトリ出力: パートはディレクトリに書き出される; overwrite: true を渡さない限り既存のパートはそのまま
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// ツールが見つからない? プロバイダー一覧で理由がわかる (無効, 未許可, カタログ拒否...)
console.log(plugins.tools.providers());
```

MCP Server では, サードパーティー製プラグインのツールは設定で有効にするまでオフです. その説明文が作者の書いたとおりに AI モデルに渡るためです. `readonly` ツールはプラグインのスイッチに従います; `write` ツールはデフォルトでオフの 2 つ目のスイッチで守られています.

******

### 独自のツールプラグインを作成する

******

以下の手順は Kotlin モジュールに沿っています; Java モジュールは同じことを Java で行います. 完全なルールは [プロトコル文書](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) にあります.

#### 1. 契約ライブラリを追加する

このライブラリには Binder 契約, 定数, `PluginToolProviderService` が含まれます. `autojs6-common-plugin-api` (`PluginInfo` 用) と Kotlin 標準ライブラリも一緒に導入され, `minSdk` 24 と `compileSdk` 36 以降が必要です.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

ライブラリは AutoJs6 のソースからローカルリポジトリに公開し, Gradle プロパティ `autojs6.pluginApiRepo` でそこを指定して使うこともできます ([契約ライブラリの公開](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) を参照); このリポジトリは `settings.gradle.kts` ですでにこのプロパティを読み取っています.

#### 2. プロバイダーサービスをエクスポートする

アクション `org.autojs.plugin.TOOL_PROVIDER` 用のエクスポートされたサービスを 1 つ用意し, AutoJs6 だけがバインドできるようパーミッション `org.autojs.permission.PLUGIN` で保護します. ほかに必要なものはありません: AutoJs6 はツールのみを提供するプラグインをプラグインセンターに表示し, 名前とバージョンは `createPluginInfo` から, 説明は文字列リソース `plugin_description` があればそこから取得します.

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

任意ですが推奨: ColorOS などの一部のシステムは, 一度も起動していないアプリへのバインドを拒否します. アクション `org.autojs.plugin.action.WAKE` 用の非表示のアクティビティを追加すると (このリポジトリの `WakeActivity` とマニフェストを参照), AutoJs6 がそれを一度起動してプラグインを起こします.

#### 3. ツールをカタログに記述する

カタログは JSON ドキュメントです; このサンプルでは `src/main/assets/catalog.json` に置いています. 抜粋:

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

- `shortName`: 英字で始まる 2 から 16 文字の英小文字と数字で, すべてのプラグインの中で一意です. 同じ信頼レベルの 2 つのプラグインが同じ名前を主張すると両方とも拒否されるため, 独自の名前を選んでください.
- `name`: `_` でつないだ小文字の単語; `<shortName>_<name>` は最大 50 文字. `description` は英語で書き, 書いたとおりに AI モデルに渡ります.
- `inputSchema`: 小さなサブセットに収まる閉じた JSON Schema オブジェクト (`additionalProperties: false`): `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. 未知のキーワードがあるとツールは無効になります. AutoJs6 はコードが実行される前に, すべての呼び出しをスキーマで検証し, デフォルト値を補完します.
- トップレベルの文字列に `x-autojs6-type` を付けると, `image` (`'screen'` またはパス), `file` または `directory` になります: AutoJs6 がパスを検査してファイルを開き, 文字列の代わりにディスクリプターを渡します.
- `outputSchema` (任意) は結果オブジェクトを記述します; `risk` は `readonly`, `write`, `destructive`, `network` のいずれかです; `timeoutMs` (デフォルト 30000, 最大 300000) と `maxConcurrency` (デフォルト 1, 最大 4) は任意です.
- `outputs` はバイナリ出力を宣言します: ファイルは `{name, mimeType}`, ディレクトリは `{name, kind: 'directory'}`. 出力先は呼び出し側が決めます.

#### 4. プロバイダーを実装する

`PluginToolProviderService` を継承します: このクラスは AutoJs6 からの Binder 呼び出しに応答し, 契約バージョンを確認し, カタログにないツールを拒否し, すべての呼び出しをワーカースレッドで実行し, キャンセルを転送し, 制限を適用し, すべてのディスクリプターを閉じ, 各呼び出しをちょうど 1 回だけ報告します. 書くのは 3 つのメソッドです:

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

Java では同じクラスが `PluginToolProviderService` を継承し, 同じ 3 つのメソッドをオーバーライドします; 契約ライブラリのすべてのヘルパーには Java 向けの static 形式または getter 形式があります (`javasample` モジュールを参照).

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

#### 5. 入力, 出力, キャンセル

- `call.arguments` は通常の引数の JSON オブジェクトです. 画像, ファイル, ディレクトリのパラメーターはここに含まれません: `call.requireInput(name)` / `call.input(name)` (1 ファイル) または `call.inputsOf(name)` (ディレクトリ内のファイル) で取得し, `openStream()` または `readBytes(maxBytes)` で読み取ります.
- `PluginToolResult(json)` を返します. 必要に応じて `.withText(summary)` や, ファイル出力用の `.withOutput(name, mimeType, file | bytes | descriptor)` を付けます. 誰も求めていない処理を省くため, 先に `call.wantsOutput(name)` を確認してください.
- ディレクトリ出力では, `call.directoryOutput(name)` が `createDirectory(path)` と `openFile(path)` を提供します. ファイルが存在し, 呼び出し側が上書きを許可していない場合, `openFile` は null を返します: そのファイルはスキップして続行してください (`existing` にそれらのパスが列挙されます). AutoJs6 は呼び出しが成功した場合にのみファイルを所定の場所に移動します.
- 時間のかかる処理では, ときどき `call.isCancelled` を確認するか `call.throwIfCancelled()` を呼び出します. キャンセルはワーカースレッドにも割り込みをかけ, `call.onCancel { ... }` でブロッキング処理を止めることができます.

#### 6. エラー

- `PluginToolErrorCodes` のコードを指定して `PluginToolException(code, message)` をスローします. 例えばモデルがない間は `NOT_READY`, 壊れた画像には `INPUT_UNREADABLE` を使います. メッセージは英語で書き, 呼び出し側に渡ります.
- `IllegalArgumentException` (Kotlin の `require` によるものなど) は `INVALID_ARGUMENTS`, その他の例外は `FAILED`, キャンセル後のすべては `CANCELLED` として報告されます.

#### 7. 信頼とスイッチ

- AutoJs6 の作者が署名したプラグインは OFFICIAL です; 他の作者のプラグインは, ユーザーがプラグインセンターで許可すると USER_GRANTED になります.
- スクリプトは, 有効かつ許可されたプラグインのすべてのツールを呼び出せます.
- MCP Server は, ユーザーが有効にするまで USER_GRANTED プラグインのツールをオフにしておきます; リスクが `write`, `destructive`, `network` のツールには 2 つ目のスイッチが必要です. 実態に即したリスクを宣言してください: それによってどのスイッチがツールを守るかが決まります.

#### 8. 制限

- カタログ: UTF-8 で最大 256 KiB, 64 ツール
- 引数: 64 KiB; 結果の JSON とテキストの合計: UTF-8 で 512 KiB, かつ UTF-16 で 192 Ki 単位まで
- 画像入力とファイル出力: 各 8 MiB; ファイル入力: 各 512 MiB; ディレクトリパラメーターごとに最大 16 ファイル
- ディレクトリ出力: 最大 100000 ファイル, パスは最大 4096 バイト (セグメントごとに 255)
- 時間: ツールの `timeoutMs`, 最大 300000 ms

#### 9. テスト

- 可能な限り各ツールのロジックを Android クラスに依存させず, JVM 上でテストしてください (両モジュールの `ToolLogicTest` を参照).
- 端末上では, `plugins.tools.providers()` が各プロバイダーの状態と, AutoJs6 がカタログやツールを拒否した理由を示します; `plugins.tools.list()` は利用可能なものを示します.

******

### このリポジトリのビルド

******

2 番目のコマンドは, Maven Central の代わりにローカルリポジトリの契約ライブラリを使用します:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

`sign.properties` がない場合, リリース APK は未署名のままです. `sign.properties.example` を `sign.properties` (git では無視されます) にコピーし, リポジトリ外にある自分のキーストアを指定してパスワードを入力してください.

******

### 変更履歴

******

##### v1.0.0 (2026-10-16)

* `新機能` Tool Sample (Kotlin) と Tool Sample (Java) の 2 つのサンプルプラグイン. AutoJs6 のスクリプトと MCP に `hash` (ファイルのハッシュ), `thumbnail` (画像ファイルまたは画面のサムネイル), `split` (テキストファイルの分割) の 3 つのツールを追加します
* `新機能` 独自のツールプラグインを作るための 10 言語のガイド: 依存関係, マニフェスト, ツールカタログ, プロバイダー, 入力と出力, エラー, 信頼レベルと制限

******

### リンク

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [プラグインツールプロトコル v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (英語)
- [契約ライブラリの Maven Central への公開](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (英語)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### ライセンス

******

このサンプルは [MIT ライセンス](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE) で公開されています: どの部分でも自分のプラグインにコピーして構いません.
