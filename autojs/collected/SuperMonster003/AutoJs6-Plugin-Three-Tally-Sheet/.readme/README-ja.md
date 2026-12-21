<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>XLSX / XLS / CSV / ODS 表計算ファイルの読み込み, 書き込み, 変換と編集, グラフ, テンプレートへの差し込みとシートの画像化に対応, ビューアーとファイルマネージャーの入口を内蔵</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 言語 (Languages)

******

現在の README.md は次の言語に対応しています:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-es.md)
- 日本語 [ja] # 現在
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### 概要

******

3-Tally Sheet は AutoJs6 の表計算プラグインで, AutoJs6 がなくても単独で使える表計算ツールでもあります. XLSX / XLSM, XLS, CSV / TSV, ODS ファイルを読み書きし, スタイル, 数式, 結合セル, 条件付き書式, データの入力規則, 画像, グラフ, 暗号化されたブックを扱えます. これらの形式の間で変換, 結合, 分割, 重複削除も行え, テンプレートにデータを差し込んでレポートを作成したり, 表を画像として描画したりもできます. 内蔵のビューアーとエディターで端末上の表計算ファイルを直接開けます.

表計算ファイルはプラグイン内で Apache POI 5.5.1 により処理され, ODS ファイルは SODS 1.10.1 で読み書きされるため, AutoJs6 ホストは軽量なままです. AutoJs6 のスクリプトはグローバルモジュール `xlsx` で表計算ファイルを読み書きします. データは行ブロック単位で受け渡され, 大きなファイルはストリームで読み書きできます. ビューアーは AutoJs6 のファイルマネージャー, 他のアプリの "アプリで開く", プラグインのホーム画面から開けます.

> AutoJs6 スクリプトの `xlsx` モジュールとファイルマネージャーの入口には AutoJs6 6.8.1 (内部バージョン 6642) 以降が必要です. それより古い AutoJs6 では, プラグインセンターでこのプラグインが非対応と表示されます. ビューアー, エディター, ツールボックスは AutoJs6 に依存せず, 単独で使えます.

******

### 機能ハイライト

******

- 読み込み: XLSX / XLSM, XLS, CSV / TSV, ODS に対応し, 行配列または先頭行をキーとするオブジェクト行を返します. 数値, 文字列, 真偽値, 日付, 空セルはそれぞれの型を保ち, 数式, スタイル, 表示形式に従った表示テキストも返せます.
- 書き込みとスタイル: フォント, 塗りつぶし, 罫線, 配置と折り返し, 数値と日付の表示形式, 列幅と行の高さ, 結合セル, ウィンドウ枠の固定, オートフィルター, ハイパーリンク, コメント, 画像.
- 数式: 書き込んだ数式の結果は保存時に計算され, ブック全体の再計算もできます. 読み込みでは既定で数式の計算結果を返します.
- 条件付き書式とデータの入力規則: セルの値, 数式, 上位 N 項目, 重複する値, カラースケール, データバー, アイコンセット (最後の 3 つは XLS ファイルでは使えません). ドロップダウンリスト, 数値, 日付, 文字列の長さ, ユーザー設定の数式による入力規則.
- 大きなシート: 100 万セルを超えるシートは, ストリーム読み込み (バッチコールバック) とストリーム書き込み (行数無制限) に切り替えられます.
- CSV: エンコーディング (GBK / GB18030, UTF-16 を含む) と区切り文字を自動判定し, 判定できないとき (ごく短いファイルなど) は設定画面の読み込み既定エンコーディング (初期値は GB18030) を使います. 既定で BOM 付き UTF-8 で書き出すため, Excel で開いても文字化けしません.
- 暗号化: パスワード付きの XLSX (Agile AES-256) と XLS (RC4) ブックを開いて書き出せます. 既存のファイルにパスワードを付けたり外したりもできます.
- ODS (1.1.0 以降): LibreOffice などのオフィスソフトが使う ODS ファイルを, 暗号化されたファイルやその中のグラフも含めて読み書きし, 大きなファイルは自動的にストリーム読み込みに切り替えます. ODS と XLSX の機能は完全には対応しておらず, 書き込み時に失われる内容は `ODS_LOSSY` 警告として列挙されます (下の "対応形式" を参照).
- グラフ (1.1.0 以降): 縦棒グラフ, 横棒グラフ, 折れ線グラフ, 円グラフ, ドーナツグラフ, 面グラフ, 散布図, レーダーチャート, バブルチャートに対応し, 縦棒グラフと横棒グラフは積み上げまたは 100% 積み上げにできます. スクリプトから XLSX / XLSM と ODS ファイルのグラフを追加, 読み取り, 変更, 削除でき, ストリームライターでもグラフを追加できます.
- テンプレートへの差し込み (1.1.0 以降): XLSX / XLSM, XLS, ODS のテンプレートで, 差し込む位置を `{{` と `}}` で囲んだプレースホルダーで示し, データを渡すとレポートが作成されます. 配列に沿った行の繰り返しコピー (ブロック内の数式も合わせて拡張), 入れ子のループ, 列のまとまりを横方向にコピーしたクロス集計表, 条件による内容の保持, 項目ごとに 1 つのシート, 画像のプレースホルダーに対応します.
- シートの画像化 (1.1.0 以降): ファイル内のシートや範囲, スクリプト内の行配列, 開いているがまだ保存していないブックを PNG, JPG, WebP 画像として描画し, スタイル, 結合セル, 画像, グラフはビューアーと同じ見た目で描かれます. 表が大きすぎるときは自動的にページ分割して複数の画像を出力します.
- ビューアーとエディター: スタイル, 条件付き書式, ハイパーリンク, コメント, 画像, グラフを表示し, 見出し行と先頭列の固定, 縦横スクロール, シートの切り替え, 並べ替えと検索に対応し, 使用範囲または選択範囲を画像として書き出せます (1.1.0 以降). 値, 数式, 行と列, シート, スタイル, 列幅と行の高さを編集でき, セルをスタイルごとコピーして貼り付けられ (数式は新しい位置に合わせて調整されます), 選択範囲にグラフを挿入し, グラフを編集または削除できます (1.1.0 以降). 元に戻すとやり直しに対応します. ファイルは開くとすぐに編集でき, 右上のメニューの "読み取り専用モード" で閲覧のみに切り替えられ, 左上のサイドメニューから名前を付けて保存したり, 別の表計算ファイルや最近のファイルを開いたりできます (1.1.0 以降).
- ツールボックスとファイルマネージャーの入口: 形式変換, ファイルやシートの結合, シートの分割, CSV の文字コード変換, 重複削除, テンプレートへの差し込み, 画像への変換の 7 つのツールがあり (最後の 2 つは 1.1.0 以降), 時間のかかる処理はバックグラウンドで実行して進捗を通知に表示します. ウィザードは同じ処理を行うスクリプトコードも示せます (1.1.0 以降). AutoJs6 のファイルマネージャーから表計算ファイルをプラグインで直接開けるほか, 変換 (1.1.0 以降は ODS への変換と画像への変換を含む), 結合, 分割, CSV の文字コード変換のツールも使えます. すべてのファイルへのアクセスが許可されていないときは, これらのツールの結果はコピーとして開きます.
- 設定: ツールボックスの出力フォルダー, CSV の読み込みと書き出しの既定エンコーディングと BOM, ランチャーアイコン, 表示言語とテーマ, 更新の確認.

#### 対応形式

各形式の対応範囲は次のとおりです. テンプレートへの差し込みは XLSX / XLSM, XLS, ODS のテンプレートを受け付け, 出力形式は出力ファイルの拡張子で決まります. 画像化は下表のすべての形式を受け付けます:

| 形式 | スクリプトでの読み書き | 表示と編集 | グラフ | 説明 |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | はい | はい | はい | XLSM のマクロはそのまま残し, 実行しません |
| XLS | はい | はい | いいえ | カラースケール, データバー, アイコンセットには非対応; 暗号化方式は RC4 |
| CSV / TSV | はい | はい | いいえ | 値のみで, スタイルと数式はありません; エンコーディングと区切り文字を自動判定 |
| ODS | はい (1.1.0 以降) | はい (1.1.0 以降) | はい (1.1.0 以降) | 読み書きで内容が失われることがあります (下の説明を参照); ストリームライターは ODS に非対応 |

ODS ファイルはプラグイン内で変換して処理されるため, XLSX の機能とは 1 対 1 に対応しません. 値, 数式, よく使うスタイル (フォント, 色, 罫線, 配置と折り返し), 結合セル, 列幅と行の高さ, ウィンドウ枠の固定, コメント, 画像, グラフは保持できます. ユーザー設定の表示形式, ハイパーリンク, データの入力規則, オートフィルター, 名前付き範囲, シートの保護, セル内の一部の文字の書式, 一部の条件付き書式とグラフの細部は, ODS の読み書きで失われることがあります. スクリプトが ODS を書き込みまたは保存するときは, 失われた内容が結果の `warnings` に `ODS_LOSSY` として種類ごとに列挙されます. エディターはある ODS ファイルを初めて上書きする前に失われる内容を一覧表示し, 既定のボタンは "名前を付けて保存" です. 暗号化された ODS は読み込み (LibreOffice の各バージョンの 3 種類の暗号化方式) と書き出し (LibreOffice で開けます; Excel はパスワード付きの ODS を一切開けません) ができます. 全体読み込みの上限 (同じ端末での XLSX の上限の半分) を超える ODS は自動的にストリーム読み込みに切り替わります.

******

### 使用方法

******

1. [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases) から APK をダウンロードしてインストールします. パッケージはすべての ABI 共通の 1 つだけです.
2. ランチャーからプラグインを開いたら, 表示に従ってすべてのファイルへのアクセスを許可します. これでビューアーとツールボックスが選んだファイルを読み書きできます. スクリプトでファイルを処理するときはこの権限は不要です.
3. AutoJs6 のスクリプトやファイルマネージャーで使うには, AutoJs6 を 6.8.1 (内部バージョン 6642) 以降に更新し, プラグインセンターでこのプラグインが有効になっていることを確認します.

> プラグインは Android 7.0 (API 24) 以降の端末に対応しています. 唯一のネイティブライブラリは Jetpack Compose のもので, 16 KB メモリページに揃えられているため, パッケージはすべての ABI 共通の 1 つです.

******

### 互換性

******

- Android 7.0 (API 24) 以降. パッケージはすべての ABI 共通の 1 つです (約 6.9 MiB; 1.0.0 は約 6.2 MiB で, 増えた分は主に ODS エンジンと, グラフ, テンプレートへの差し込み, 画像化の機能によるものです). ビューアー, エディター, ツールボックスは AutoJs6 に依存しません.
- AutoJs6 のスクリプトとファイルマネージャー: AutoJs6 6.8.1 (内部バージョン 6642) 以降が必要です.
- 1.1.0 で追加されたスクリプトのメソッド (ODS ファイル, `xlsx.fill`, `renderImage`, グラフのメソッド) にも上記の AutoJs6 のバージョンが必要です. 新しい AutoJs6 と本プラグインの 1.0.0 を組み合わせた場合, これらのメソッドは `UNSUPPORTED` を報告し, プラグインの更新を促します.
- AutoJs6 でパッケージ化したアプリ: AutoJs6 6.8.1 (内部バージョン 6642) 以降でパッケージ化し, 実行する端末に本プラグインをインストールしておく必要があります. パッケージ化の際に `org.autojs.plugin.xlsx.permission.RUNTIME` 権限が自動で追加されます. Rhino プロジェクトには常に, Node.js プロジェクト (`files` を宣言しているか, 機能を制限していないもの) と Bun プロジェクト (`xlsx.control` を宣言しているもの) にも追加されるため, `project.json` に手動で追加する必要はありません.
- Node.js: Node.js Runtime プラグイン 2.2.0 以降が必要で, `require('autojs6:xlsx')` で読み込みます. プロジェクトの `project.json` の `node.permissions` に `files` を宣言し, ファイルの書き込みには `files.write`, ビューアーを開くには `ui` も宣言します.
- Bun: Bun Runtime プラグイン 0.23.0 以降 (Android 13 以降) が必要で, `host.xlsx` から使います. Bun Runtime の設定画面で `xlsx.control` をオンにします.
- テスト済みの端末: Android 7.0 エミュレーター (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72 と Android 13 エミュレーター, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### スクリプト API

******

スクリプトはグローバルモジュール `xlsx` (`$xlsx` とも書けます) でこれらの機能を使います (詳細は AutoJs6 ドキュメントの [xlsx モジュール](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)):

```javascript
let rows = xlsx.read("./orders.xlsx", { sheet: "Sheet1" });
let items = xlsx.read("./orders.xlsx", { header: true, range: "A1:F200" });
console.log(rows.length, items[0].name, items[0].date instanceof Date);

xlsx.write("./report.xlsx", [
    ["Item", "Qty", "Price", "Total"],
    ["Pen", 3, 1.5, { f: "B2*C2" }],
    ["Book", 2, 12, { f: "B3*C3" }],
], { header: true, styles: { header: { font: { bold: true }, fill: "#DDEBF7" } }, columnWidths: "auto", freeze: { rows: 1 } });

let wb = xlsx.open("./report.xlsx");
wb.sheet(1).addConditionalFormat("D2:D3", { type: "cellIs", operator: "gt", value: 10, style: { font: { color: "#C00000" } } });
wb.save();
wb.close();

let big = xlsx.open("./big.xlsx", { mode: "stream" });
big.sheet(1).eachRow((batch, startRow) => console.log(startRow, batch.length), { batch: 1000 });
big.close();

xlsx.convert("./orders.xlsx", "./orders.csv", { encoding: "GBK" });
xlsx.view("./report.xlsx", { title: "Report" }).on("select", (e) => console.log(e.row, e.values));

let charts = xlsx.open("./report.xlsx");
charts.sheet(1).addChart({ type: "column", title: "Total", categories: "A2:A3", series: [{ name: "D1", values: "D2:D3" }], anchor: "F2:M18" });
charts.save();
charts.close();
xlsx.convert("./report.xlsx", "./report.ods");
xlsx.renderImage("./report.xlsx", "./report.png", { range: "A1:D3", scale: 2 });
xlsx.fill("./invoice-template.xlsx", "./invoice.xlsx", { no: "A-1", items: [{ name: "Pen", qty: 3 }, { name: "Book", qty: 2 }] });
```

- 便利レイヤー (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt` など) は呼び出しごとにファイルを開いて閉じます. オブジェクトレイヤーの `xlsx.open`, `xlsx.create`, `xlsx.createWriter` は繰り返し操作できるブックまたはストリームライターを返し, 1 つのスクリプトで同時に開けるのは 16 個までです.
- 各メソッドにはブロッキング形式と Promise を返す `xxxAsync` 形式があります. Async 形式は `onProgress` を受け付け, `cancel()` で取り消せます. スクリプトが停止すると, ホストはそのスクリプトが開いたブックをすべて閉じます.
- パスはスクリプトの作業ディレクトリを基準に解決され, AutoJs6 が開いてからプラグインに渡すため, スクリプトはプラグインのストレージ権限を必要としません. 出力パスを指定しないツール操作は `/sdcard/Documents/3-Tally Sheet/` に書き出します.
- `xlsx.view(pathOrRows, options)` はビューアーを開いてセッションオブジェクトを返します. 行の選択と閉じるイベントを受け取れ, `update(rows)` で内容を更新できます.
- 1.1.0 で追加: `xlsx.fill(template, output, data, options)` はテンプレートからファイルを作成します. `xlsx.renderImage(source, output, options)` と `sheet.renderImage(output, options)` は表を画像として描画し, 出力パスを指定しないときは `Image` オブジェクトを返します. `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart`, `writer.addChart` はグラフを扱います. ODS に書き込むときは, 失われた内容が結果の `warnings` に `ODS_LOSSY` として列挙されます.
- 失敗すると `XlsxError` をスローします. その `code` は `PASSWORD_REQUIRED`, `WRONG_PASSWORD`, `LIMIT_EXCEEDED` などの安定したエラーコードです.

******

### よくある質問

******

#### AutoJs6 がなくても使えますか?

使えます. ビューアー, エディター, ツールボックスは単独で動作します. AutoJs6 が必要なのは, スクリプトで表計算ファイルを読み書きするときだけです.

#### どのくらい大きな表計算ファイルを開けますか?

全体読み込み (ビューアー, エディター, 便利レイヤー) の上限は 100 万セルで, 超えると `LIMIT_EXCEEDED` を報告します. ストリーム読み書きにはこの上限がないため, より大きなファイルには `xlsx.open(path, { mode: "stream" })` と `xlsx.createWriter` を使ってください.

#### マクロ (VBA) は実行されますか?

いいえ. XLSM ファイルは読み込めて, 保存時にはマクロをそのまま残しますが, プラグインはマクロを実行も編集もしません.

#### ODS ファイルでは内容が失われますか?

失われることがあります. ODS と XLSX の機能は完全には対応しておらず, ユーザー設定の表示形式, ハイパーリンク, データの入力規則などは ODS に保存すると失われます. 完全な一覧は "対応形式" を参照してください. エディターは ODS ファイルを初めて上書きする前にこれらの内容を一覧表示します. 残したいときは XLSX として名前を付けて保存してください.

#### 画像化で `LIMIT_EXCEEDED` が報告されたらどうすればよいですか?

1 枚の画像は最大 1600 万ピクセルで, 各辺は最大 16384 ピクセルです. `scale` を小さくする, `range` で必要な範囲だけを描画する, `pages` を指定して自動的にページ分割する (最大 200 ページ) のいずれかを行ってください. エラーメッセージには収まる最大の `scale` が示されます.

#### ファイルマネージャーのツールの結果が "コピー" として開くのはなぜですか?

プラグインにすべてのファイルへのアクセスが許可されていないと, ファイルマネージャーにある結果ファイルを直接開けないため, コピーを作って開きます. コピーはほかのファイルと同じく開いてすぐ編集できますが, 変更はサイドメニューの "名前を付けて保存" で新しいファイルにだけ保存でき, 元の結果は書き換えられません. プラグインですべてのファイルへのアクセスを許可すると, 結果を直接開き, "保存" で結果ファイルそのものに書き込めます.

******

### 権限とセキュリティ

******

プラグインは必要な権限をできるだけ少なくしています:

- 保護された入口: 機能サービス, ファイルマネージャー入口サービス, 起動入口は AutoJs6 のプラグイン権限 (`org.autojs.permission.PLUGIN`) で保護されており, 他のアプリから直接呼び出せません.
- ストレージ: スクリプトが処理するファイルは AutoJs6 が開き, ファイル記述子としてプラグインに渡します. すべてのファイルへのアクセス権は, プラグインの画面で開いたり保存したりするファイルにだけ使います.
- マクロと外部コンテンツ: VBA マクロは実行せず, 外部リンクと外部データも更新しません. ファイルを開くときは圧縮率とエントリーのサイズを確認し, zip 爆弾でメモリを使い果たさないようにします.
- ネットワーク: 更新の確認にのみ使います. 1.1.0 で追加された機能はすべて端末上で完結します.

******

### エンジンと依存関係

******

表計算エンジンは Apache POI 5.5.1 (XMLBeans, Apache Commons, aalto-xml を含む) で, ODS ファイルは SODS 1.10.1 で読み書きします. すべてプラグインの APK に同梱されています:

- 再配置: Android には `javax.xml.stream` (StAX) がないため, ビルド時に Shadow で POI が依存する StAX API を `io.github.supermonster003.shaded.javax.xml.stream` に再配置し, aalto-xml で実装します. 成果物 `libs/poi-shaded-5.5.1.jar` は `poi-shaded` モジュールから再ビルドしてバイト単位で比較できます. SODS の StAX 参照も同じパッケージ名に書き換えており, 成果物 `libs/sods-shaded-1.10.1.jar` は `sods-shaded` モジュールから再ビルドして比較します.
- ネイティブライブラリ: POI, SODS とその依存関係は純粋な Java で, ネイティブライブラリを含みません. APK に含まれる唯一のネイティブライブラリは Jetpack Compose のものです.
- ODS の暗号化: LibreOffice が書き出す 3 種類の暗号化 (AES-256-CBC または Blowfish と PBKDF2, およびパッケージ全体の AES-256-GCM と Argon2id) を読み込み, 書き出しには AES-256-CBC と PBKDF2 を使います. 端末がいずれかのアルゴリズムに対応していないときは, `UNSUPPORTED` を報告してアルゴリズム名を示します.
- パッケージサイズ: R8 は表計算で使う POI のクラスと OOXML スキーマだけを残し, POI による release APK の増加は約 2.7 MB です (実測値はロードマップの付録 F に記録しています).
- ログと一時ファイル: POI のログは warn 以上のレベルだけを Android のログに送ります. ストリーム書き込みの一時ファイルはプラグインのキャッシュディレクトリに置き, 書き込みが終わると削除します.

******

### プラグインインターフェース

******

以下の情報は AutoJs6 ホストとプラグイン開発者向けです. ホストはこれらの識別子でプラグインを検出し, 機能ネゴシエーションを行います:

```text
application id: io.github.supermonster003.autojs6.plugin.three.tally.sheet
plugin id: three-tally-sheet
engine: xlsx
variant: default
info service: org.autojs.plugin.INFO (category three-tally-sheet)
capability service: org.autojs.plugin.XLSX (category xlsx)
viewer activity: org.autojs.plugin.XLSX_VIEWER_OPEN, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6642
spreadsheet engine: Apache POI 5.5.1, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS 1.10.1, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 開発ロードマップ

******

計画, 設計上の決定, 進捗は ROADMAP.md のチェックリストに記録しています. 未チェックの項目は実装されていません.

- [ROADMAP.md を見る](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### リリース履歴

******

#### v1.1.2

_2026/12/05_

- `修正` プラグインが AutoJs6 に従い, AutoJs6 のナイトモードがシステムに従う設定の場合, システムの明暗を切り替えた後の最初のコールドスタートで, 起動画面が切り替え前の明暗で表示され, 開いた後に正しい外観へ切り替わっていました. 現在は起動画面もシステムに合わせて変わります (Android 12 以降)
- `改善` autojs6.com へのリンクを GitHub 上のアドレスに変更 (このドメインは 2027 年 3 月で期限切れ)

#### v1.1.1

_2026/12/01_

- `修正` プラグインの外観とシステムの明暗が異なる場合 (例: システムはライト, プラグインは AutoJs6 に従ってダーク), コールドスタートの起動画面がまずシステムの明暗で表示され, 開いた後にプラグインの外観へ切り替わっていました. 現在は外観をシステムにも伝えるため, Android 12 以降ではインストール後 2 回目の起動から起動画面が最初からプラグインの外観になります (Android 11 以前の起動画面は引き続きシステムの明暗に従います)

#### v1.1.0

_2026/11/22_

- `ヒント` 1.1.0 で追加されたスクリプトの機能 (ods ファイル, テンプレートへの差し込み, シートの画像化, グラフ) には AutoJs6 6.8.1 (内部バージョン 6642) 以降が必要です. 新しい AutoJs6 と本プラグインの 1.0.0 を組み合わせた場合, これらのメソッドは UNSUPPORTED を報告し, プラグインの更新を促します
- `ヒント` ods と xlsx の機能は完全には対応していません: ユーザー設定の表示形式, ハイパーリンク, データの入力規則などは ods に保存すると失われます (完全な一覧は README の "対応形式" の節を参照); エディターは ods ファイルを初めて上書きする前にこれらの内容を一覧表示します. 残したいときは xlsx として名前を付けて保存してください
- `ヒント` 新機能のスクリプトでの使い方: [AutoJs6 ドキュメントの xlsx モジュール](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `機能` ods ファイル (LibreOffice などのオフィスソフトが使う形式): スクリプト, ビューアー, エディターのいずれでも開いて保存でき, 暗号化されたファイル (LibreOffice の各バージョンの暗号化方式) やその中のグラフにも対応します; 大きな ods は自動的にストリーミング読み込みに切り替わり, ビューアーではページごとに表示されます; xlsx, xls, csv などの形式と ods の間で相互に変換できます
- `機能` グラフ: スクリプトから xlsx, xlsm, ods ファイルのグラフを追加, 読み取り, 変更, 削除でき, 全 8 種類 (縦棒グラフと横棒グラフ, 折れ線グラフ, 円グラフ, ドーナツグラフ, 面グラフ, 散布図, レーダーチャート, バブルチャート; 縦棒グラフと横棒グラフは積み上げまたは 100% 積み上げにできます) に対応し, 系列は他のシートを参照できます; ストリームライターでもグラフを追加できます; xlsx と ods の間で変換するときはグラフも一緒に変換されます
- `機能` ビューアーがシート内の画像とグラフを表示します (グラフはファイル内のデータから描画し, 3-D グラフは 2-D で描画し, 対応していない種類はプレースホルダーの枠を描画します); 画像を長押しすると "画像を保存" できます
- `機能` エディター: 範囲を選択して "グラフを挿入" でき (8 種類, ダイアログでプレビュー可能), グラフを選択すると編集または削除でき, いずれも元に戻すとやり直しができます; xls と csv ファイルはグラフに対応していません
- `機能` テンプレートへの差し込み (xlsx.fill): xlsx, xlsm, xls, ods のテンプレートで, 差し込む位置を `{{` と `}}` で囲んだプレースホルダーで示し, データを渡すとレポートが作成されます; 配列に沿った行の繰り返しコピー (ブロック内の数式も合わせて拡張), 入れ子のループ, 列のまとまりを横方向にコピーしたクロス集計表, 条件による内容の保持または削除, 項目ごとのシートの作成, 画像のプレースホルダーに対応します; 値がない場合は空欄にする, プレースホルダーを残す, エラーにするのいずれかを選べます
- `機能` シートの画像化 (xlsx.renderImage と sheet.renderImage): ファイル内のシート (範囲の指定も可能), スクリプト内の行配列, 開いているがまだ保存していないブックを png, jpg, webp 画像として描画し, スタイル, 結合セル, 画像, グラフはビューアーと同じ見た目で描かれます; 表が大きすぎるときは行数または高さで自動的にページ分割し, 複数の画像を出力できます; 出力パスを指定しないときは Image オブジェクトを返し, images モジュールで処理できます
- `機能` Node.js (Node.js Runtime 2.2.0 以降) と Bun (Bun Runtime 0.23.0 以降) のスクリプトでも上記の新しいメソッドを使えます. いずれも Promise を返します
- `機能` ビューアーのサイドメニューに "画像として書き出す" を追加: 現在のシートの使用範囲または選択範囲を画像として描画し, 倍率, 行番号と列見出し, 形式を選んで, Documents/3-Tally Sheet/ に保存するか共有できます; 画像サイズの上限を超えるときはページ分割に切り替えられます
- `機能` ツールボックスに "テンプレートに差し込む" と "画像に変換" の 2 つのウィザードを追加: 前者はテンプレートと JSON データファイルを選んでレポートを作成し, 値がない場合の扱いも選べます; 後者はシートまたはその範囲を png, jpg, webp 画像として描画し, ページ分割もでき, 結果画面でプレビューできます
- `機能` AutoJs6 のファイルマネージャーの表計算ツールに "ods に変換" と "画像に変換" を追加 (使用範囲を 2 倍の倍率で描画し, 1 枚に収まらないときは行ごとにページ分割); 既存の変換, 結合, 分割のツールも ods ファイルを受け付け, ツールボックスのウィザードも ods を出力できます
- `機能` ツールボックスの 7 つのウィザード, ビューアーの "画像として書き出す", エディターの "グラフを挿入" ダイアログで "スクリプトコード" を利用できます: 同じ処理を行う xlsx の呼び出しを示し, コピーすることも, "AutoJs6 で新しいスクリプトを作成" することもできます
- `機能` ビューアーは表計算ファイルを開くとすぐに編集できるようになり, 先に "編集" をタップする必要がなくなりました; 右上のメニューに "読み取り専用モード" を追加: オンにすると内容は変更できませんが, 範囲の選択, コピー, 検索, ウィンドウ枠の固定, 画像として書き出すは引き続き使え, 未保存の変更も保持されます; 編集できないファイル (20 MiB または 100 万セルを超えるファイル, スクリプトが表示する表など) は自動的に読み取り専用モードで開いて理由を示し, csv もメモリが許す範囲で全体を読み込んですぐに編集でき, 大きなファイルは読み込み中に進行状況を表示し, 戻るキーで中止できます (範囲を超える場合は同様に読み取り専用モードで開き, 理由を表示します); すべてのファイルへのアクセスが許可されていれば, システムの "ファイル" アプリから開いた表計算ファイルも, 名前を付けて保存せずにそのまま保存できます
- `機能` ビューアーの左上にサイドメニューを追加: 名前を付けて保存, 画像として書き出す, 表計算ファイルを開く, 最近のファイル (最新の 5 件を直接表示し, すべてを表示して 1 件ずつ削除またはクリアも可能), ホーム, 設定, 終了; ビューアーで開いたファイルも最近のファイルに記録され, 未保存の変更があるときはファイルを切り替える前に確認します
- `修正` xls ファイルの条件付き書式とデータの入力規則の数式がずれていました: 本プラグインで書き込んだルールが Excel では別のセルに適用され (例えば B2:B11 に設定した MOD(B2,2)=0 が Excel では MOD(C3,2)=0 になる), Excel で保存した xls を読み込むと相対参照を含む数式が読み取れない文字列になっていました; 数式の書き込みと読み込みが Excel と一致するようになりました. 1.0.0 で書き込んだ xls は Excel で実際に適用される数式で読み込まれるので, 必要に応じてルールを設定し直してください
- `修正` xls ファイルで列を挿入または削除した後にセルを書き込むと, 移動したセルが保存時に失われることがありました (例えば列の挿入後に新しい列へデータを入力すると, 右側へ移動したセルが上書きされる). また, 移動したセルの種類を変更すると (例えば数値から文字列へ), 保存して読み込んでも元の値のままでした; スクリプトの列の挿入 / 削除とビューアーのエディターの両方で発生していました
- `修正` xls ファイルで IFERROR, SUMIFS, COUNTIFS, IFS, CONCAT など Excel 2007 以降に追加された関数を使うと, Excel では #NAME?, LibreOffice では #ADDIN? と表示されていました; Excel と同じ方式で書き込むようになり, 既存の xls (1.0.0 で書き込んだものを含む) も再保存時に修正されます. xlsx ファイルでは STDEV.S, IFS, CONCAT などの新しい関数に Excel が必要とする接頭辞がなく, Excel で開くとファイルの修復を求められていましたが, これも修正しました. 読み込んだ数式ではこれらの関数名の前に _xlfn. が付き, Excel で保存したファイルと同じになります
- `修正` clearRules で xlsx ファイルの条件付き書式やデータの入力規則の範囲の左上部分をクリアすると, 残りの範囲のルールが別のセルを判定していました (例えば A1:A10 に設定した A1>0 から A1:A3 をクリアすると, A4 が A1 を判定する); 複数の範囲に適用される xlsx の条件付き書式をビューアーで表示する際も, 一部の範囲が誤ったセルを基準に判定されていました
- `修正` xls ファイルの条件付き書式とデータの入力規則の数式がずれる箇所がほかにもありました: 別の形式での保存, 形式の変換, ファイルの結合と分割でコピーされるデータの入力規則; ビューアーのエディターが入力のチェックに使うデータの入力規則 (複数の範囲に適用される xlsx の入力規則も同様); 行や列を挿入または削除した後の, 条件付き書式の範囲参照とほかのシートへの参照 (以前はずれるか #REF! になっていた). これらはすべて修正されました
- `修正` Excel で保存した xls ファイルで, 条件付き書式の塗りつぶしの色が読み取れず, ビューアーにも表示されませんでした (Excel は塗りつぶしの色を本プラグインとは異なる方法で記録するため)
- `修正` 行や列を挿入または削除した後, xls ファイルのデータの入力規則は元のセルに残ったまま移動していませんでした; xlsx ファイルではデータの入力規則の数式が移動せず, ほかのシートからこのシートを参照する条件付き書式も更新されていませんでした. 両形式の条件付き書式とデータの入力規則は, 範囲と数式を Excel と同じ方式で移動するようになりました
- `修正` 条件付き書式やデータの入力規則があるシートに列を挿入すると, 規則内のほかのシートへの相対参照が Excel と同じく規則と一緒に右へ移動するようになりました (例えば D6:D8 の D6>Other!B6 は E6:E8 の E6>Other!C6 になります); 行の挿入と削除, 列の削除では, これらの参照は元のセルを指したままです
- `修正` xls ファイルの条件付き書式, データの入力規則, 定義された名前で IFERROR, SUMIFS, STDEV.S など Excel 2007 以降に追加された関数を使うと, Excel が結果を計算できず, 条件付き書式とデータの入力規則が機能していませんでした; Excel と同じ方式で書き込むようになり, 既存の xls も再保存時に修正されます. xlsx ファイルの条件付き書式とデータの入力規則では STDEV.S などの新しい関数に Excel が必要とする接頭辞がなく, Excel で開くとファイルの修復を求められていましたが, これも修正しました
- `修正` createWriter で書き出した xlsx ファイル (およびほかの一部のプログラムが作成したファイル) の文字列は変更できませんでした: xlsx.open で開いて set してから保存しても元の文字列のまま読み込まれ, テンプレートへの差し込みでもその中のプレースホルダーが置き換わらず, ビューアーのエディターで変更して保存しても同様でした; 正しく変更できるようになりました
- `修正` Excel は, ほかのシートを参照する数式を持つ条件付き書式とデータの入力規則を xlsx ファイルの拡張部分に別に保存しますが, 本プラグインはこれらのルールを読み取れませんでした: getRules で返されず, ビューアーにその書式が表示されず, エディターはそれに基づいて入力をチェックせず, ドロップダウンリストも表示しませんでした. また, 行や列の挿入と削除で移動せず, clearRules でクリアできず, 形式の変換, ファイルの結合と分割でもコピーされず, ods で保存するときに失われる内容の一覧にも含まれていませんでした. ほかのルールと同じように扱うようになり, 保存時は引き続き Excel と同じ方式で格納します
- `修正` スタイルの部分がない ods ファイル (手書きや一部のツールで作成した最小限の ods など) は 0 枚のシートとして読み込まれ, 空のファイルとして扱われていました; 正しく読み込むようになりました. LibreOffice と Excel で保存した ods には影響ありません
- `修正` シートの名前を変更または削除した後, ほかのシートにあるこのシートを参照する条件付き書式とデータの入力規則が更新されていませんでした: 名前の変更後は古いシート名のまま, 削除後は存在しないシートを参照したままでした. 名前を変更したとき, ほかのシートのグラフと, ほかのシート内だけで有効な名前も更新されず, 新しい名前に空白などの文字が含まれると, そのシート自身のグラフの参照も正しく書かれませんでした. Excel と同じように, 名前の変更では新しいシート名 (必要に応じて引用符付き) に, 削除では #REF! に書き換えるようになりました (グラフも同様). スクリプト, エディター, テンプレートへの差し込みのいずれも同じです
- `修正` AutoJs6 の言語, ナイトモード, テーマカラーがシステムの設定と異なる場合, プラグインの画面が開いた直後に一度読み込み直されていました (画面が一瞬ちらつき, スクリプトの xlsx.view で開いたビューアーはその間だけ非表示と報告されるため, 直後に xlsx.view で置き換えると失敗していました). 現在は前回読み取った AutoJs6 の外観でそのまま開きます
- `改善` リリース履歴のページをバージョンごとに展開, 折りたたみできるようにしました. 折りたたむと日付と分類ごとの項目数を表示し, 展開すると分類名を一度だけ示してその下に項目を並べます. すべてまとめて展開, 折りたたみもでき, 開いたときは最新バージョンが展開されます. ページのタイトルは "バージョン履歴" から "リリース履歴" に変わり, サブタイトルにプラグイン名を表示します. 設定の "アプリについて" と更新ダイアログにある入口の名前も同じく変わりました
- `改善` リリース履歴のページにあるリンクを, 元の書式のままではなく, タップするとブラウザで開くリンク文字として表示するようにしました
- `改善` ツールボックスの形式変換, csv の文字コード変換, またはファイルマネージャーで GB18030 エンコーディングを選んだとき, BOM のない csv を新しい Excel で開くと文字化けすることと, Excel で正しく開く方法を一度だけ案内します
- `改善` エディターの "保存しました (注意事項あり)" と, ツールボックスの結果画面, ビューアーの "画像として書き出す", ファイルマネージャーのツール画面に表示される注意事項を, 英語の原文ではなく表示言語で示すようにしました; スクリプトが受け取る warnings は英語のままです
- `依存関係` SODS 1.10.1 を追加 (ods エンジン. 必要な StAX API は再配置して Apache POI と共用)

##### その他のリリース履歴は以下を参照

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-ja.md)

******

### ビルド

******

この節はソースからプラグインをビルドしたい開発者向けです.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\verify_poi_shaded.py
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_fixtures.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### ライセンス

******

プロジェクトのコードは [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE) で公開されています. サードパーティのコンポーネントとデータについてはサードパーティ通知を参照してください.

- [サードパーティの表示 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### 関連リンク

******

- AutoJs6 プロジェクト: https://github.com/SuperMonster003/AutoJs6
