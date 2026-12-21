<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>AutoJs6 用 Paddle OCR PP-OCRv3 Paddle Lite テキスト認識プラグイン</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 言語

******

現在の README.md は次の言語をサポートします:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- 日本語 [ja] # 現在
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### 概要

******

AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) プラグインは PaddleOCR PP-OCRv3 と Paddle Lite を利用した光学文字認識を AutoJs6 に追加し, スクリーンショット, ローカル画像ファイル, RAW 画像入力をサポートします. 本プラグインは Paddle OCR (PP-OCRv3) 1.0.6 を改名したもので, 元の名前, パッケージ名, プラグイン ID は ONNX Runtime 版が引き継いでいます.

> **ONNX Runtime 版の利用を推奨します**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) は arm64-v8a, armeabi-v7a, x86_64, x86 の 4 つの ABI に対応しています. 本プラグイン (Paddle Lite 版) は arm64-v8a と armeabi-v7a のみに対応し, 今後は不具合修正のみを行います.

******

### 機能

******

- `paddle-ocr-pp-ocrv3-paddle-lite` プラグインサービスを提供し, プラグイン ID は `paddle-ocr-pp-ocrv3-paddle-lite`, バリアントは `v3-paddle-lite` です.
- ONNX Runtime 版と同時にインストールでき, `ocr.paddle(image, { variant: "v3-paddle-lite" })` で本プラグインを指定できます.
- AutoJs6 の `ocr.paddle.recognizeText(image)` と `ocr.paddle.detect(image)` をサポートします.
- スクリーンショット, ローカル画像ファイル, RAW ARGB_8888 画像入力をサポートします.
- プラグイン情報, 使用手順, README, CHANGELOG はスペイン語/フランス語/ロシア語/アラビア語/日本語/韓国語/英語/簡体中国語/香港繁体中国語/台湾繁体中国語をサポートします.
- PaddleOCR PP-OCRv3, Paddle Lite, OpenCV 4.8.0 に基づきます.
- 画像は最大 16777216 ピクセルまで, 生画像バッファーは 64 MiB まで対応
- エンコード済み画像は 64 MiB まで対応し ファイル記述子とパイプを使用できます

******

### 使用例

******

スクリーンショット内のテキスト内容を認識します:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

ローカル画像ファイル内のテキスト内容を認識します. `test.png` を例にします:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

ショートカット形式も使用できます:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### API メソッド

******

よく使う OCR API は次のとおりです:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` はデフォルトで現在のスクリーンショットを認識し, `ocr.paddle(path)` はローカル画像ファイルを認識します.

******

### リリース履歴

******

# v1.1.1

###### 2026/12/04

* `改善` プラグインセンターの使い方の説明を, はじめに, スクリプトでの使い方, 動作要件の 3 部構成に書き直し
* `改善` autojs6.com へのリンクを GitHub 上のアドレスに変更 (このドメインは 2027 年 3 月で期限切れ)

# v1.1.0

###### 2026/10/30

* `注意` プラグイン名を Paddle OCR (PP-OCRv3 Paddle Lite) に変更し, パッケージ名を `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, プラグイン ID を `paddle-ocr-pp-ocrv3-paddle-lite`, バリアントを `v3-paddle-lite` に変更しました; 認識機能は 1.0.6 と同じです
* `注意` 元の名前 Paddle OCR (PP-OCRv3) と元のパッケージ名は ONNX Runtime 版 (2.0.0 以降) が使用します; ONNX Runtime 版は 4 つの ABI に対応しており推奨です; インストール済みの 1.0.6 は今後 ONNX Runtime 版に更新されるため, Paddle Lite を引き続き使う場合は本プラグインを別途インストールしてください
* `注意` 両方を同時にインストールでき, スクリプトでは `ocr.paddle(img, { variant: "v3-paddle-lite" })` で本プラグインを指定できます; 1.0.6 以前の記録は改名前のプラグインのものです
* `修正` 小さい画像の後に大きい画像を認識するとプラグインのプロセスがクラッシュし, 以降の認識がすべて失敗する問題; 現在はすべての認識を 1 つの固定スレッドで実行します

# v1.0.6

###### 2026/10/10

* `注意` 本バージョンをパッケージ化されたアプリで使用するには, ホストに AutoJs6 6.8.0 以降が必要 (古いホストでは OpenCV も同時に選択した場合のみパッケージ化可能)
* `修正` モデルの読み込みや推論でネイティブ例外が発生するとプラグインプロセスが異常終了する問題 (ホストにエラーとして返すように変更)
* `改善` libNative.so が OpenCV のシンボルをエクスポートしなくなり, APK に libopencv_java4.so を同梱しなくなってサイズが縮小し, パッケージ化されたアプリで別バージョンの OpenCV と併用可能
* `依存関係` OpenCV Android AAR 4.8.0 を削除し, 静的リンクする OpenCV Android SDK 4.8.0 のみを使用 (ダウンロード時に SHA-256 を検証)

##### その他のリリース履歴は次を参照してください

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-ja.md)

******

### ビルド

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release ビルド:

```powershell
.\gradlew.bat :app:assembleRelease
```

ビルドパラメータは `version.properties` から取得され, 現在の最小 SDK は 24, ターゲット SDK は 37 です.

******

### リソース構成

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` はローカライズされたプラグイン説明を提供します; `plugin_instruction.md` はホスト側に表示されるプラグイン使用手順を提供します. README と CHANGELOG は `.python/generate_markdown.py` により JSON ソースファイルから生成されます.

******

### 作者

******

Paddle Lite 版は [TonyJiangWJ](https://github.com/TonyJiangWJ) が開発しており, プラグイン情報の開発者も TonyJiangWJ です.

******

### 関連リンク

******

- AutoJs6 OCR ドキュメント: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- PaddleOCR 公式プロジェクト: https://github.com/PaddlePaddle/PaddleOCR
- Paddle Lite 公式プロジェクト: https://github.com/PaddlePaddle/Paddle-Lite
- OpenCV 公式サイト: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
