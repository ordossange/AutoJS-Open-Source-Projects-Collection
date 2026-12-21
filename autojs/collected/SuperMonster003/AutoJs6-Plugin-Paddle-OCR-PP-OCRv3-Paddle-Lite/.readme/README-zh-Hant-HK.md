<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>用於 AutoJs6 的 Paddle OCR PP-OCRv3 Paddle Lite 文本識別插件</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言 (Languages)

******

當前 README.md 支援以下語言:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- 繁體中文 (香港) [zh-Hant-HK] # 當前
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### 簡介

******

AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) 插件為 AutoJs6 提供基於 PaddleOCR PP-OCRv3 與 Paddle Lite 的光學字符識別能力, 支援截圖, 本地圖像文件和原始圖像輸入. 本插件由 Paddle OCR (PP-OCRv3) 1.0.6 改名而來, 原名稱, 包名與插件 ID 已由 ONNX Runtime 版沿用.

> **推薦使用 ONNX Runtime 版**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) 支援 arm64-v8a, armeabi-v7a, x86_64 與 x86 共 4 個 ABI. 本插件 (Paddle Lite 版) 只支援 arm64-v8a 與 armeabi-v7a, 此後只做問題修復.

******

### 功能

******

- 提供 `paddle-ocr-pp-ocrv3-paddle-lite` 插件服務, 插件 ID 為 `paddle-ocr-pp-ocrv3-paddle-lite`, 變體為 `v3-paddle-lite`.
- 可與 ONNX Runtime 版同時安裝, 用 `ocr.paddle(image, { variant: "v3-paddle-lite" })` 指定使用本插件.
- 支援 AutoJs6 中的 `ocr.paddle.recognizeText(image)` 和 `ocr.paddle.detect(image)`.
- 支援屏幕截圖, 本地圖像文件和原始 ARGB_8888 圖像輸入.
- 插件信息, 使用說明, README 與 CHANGELOG 均支援西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體.
- 基於 PaddleOCR PP-OCRv3, Paddle Lite 和 OpenCV 4.8.0.
- 影像最多包含 16777216 個像素, 原始影像緩衝區上限為 64 MiB
- 編碼圖像最大為 64 MiB, 支援檔案描述符和管道傳輸

******

### 使用示例

******

識別屏幕截圖中的文本內容:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

識別本地圖像文件中的文本內容, 以 `test.png` 為例:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

亦可以使用簡寫形式:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### 接口方法

******

常用 OCR 接口包括:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` 默認識別當前截圖, `ocr.paddle(path)` 可識別本地圖像文件.

******

### 發行歷史

******

# v1.1.1

###### 2026/12/04

* `優化` 插件中心中的使用說明重新編寫, 分為開始使用, 在腳本中使用與運行要求三部分
* `優化` 指向 autojs6.com 的連結改為 GitHub 上的地址 (該域名將於 2027 年 3 月到期)

# v1.1.0

###### 2026/10/30

* `提示` 插件改名為 Paddle OCR (PP-OCRv3 Paddle Lite), 包名改為 `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, 插件 ID 改為 `paddle-ocr-pp-ocrv3-paddle-lite`, 變體改為 `v3-paddle-lite`; 識別功能與 1.0.6 相同
* `提示` 原名稱 Paddle OCR (PP-OCRv3) 與原包名改由 ONNX Runtime 版 (2.0.0 起) 使用, 它支援 4 個 ABI, 推薦改用; 已安裝的 1.0.6 之後會升級為 ONNX Runtime 版, 需要繼續使用 Paddle Lite 時請另行安裝本插件
* `提示` 兩者可以同時安裝, 腳本中可用 `ocr.paddle(img, { variant: "v3-paddle-lite" })` 指定本插件; 1.0.6 及更早的記錄屬於改名前的插件
* `修復` 先辨識小圖再辨識大圖時插件程序崩潰, 之後的辨識全部失敗的問題; 現在所有辨識都在同一個固定執行緒上執行

# v1.0.6

###### 2026/10/10

* `提示` 打包應用使用本版本時, 宿主需為 AutoJs6 6.8.0 或更高版本; 舊版宿主只有同時勾選 OpenCV 才能打包
* `修復` 模型加載或推理出現原生異常時插件進程直接崩潰的問題, 現改為向宿主返回錯誤
* `優化` libNative.so 不再導出 OpenCV 符號, APK 不再攜帶 libopencv_java4.so 且體積更小, 打包應用中可與其他版本的 OpenCV 同時使用
* `依賴` 移除 OpenCV Android AAR 4.8.0, 僅保留靜態鏈接的 OpenCV Android SDK 4.8.0 (下載時校驗 SHA-256)

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-HK.md)

******

### 構建

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release 構建:

```powershell
.\gradlew.bat :app:assembleRelease
```

構建參數來自 `version.properties`, 當前最低 SDK 為 24, 目標 SDK 為 37.

******

### 資源結構

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` 提供插件描述本地化; `plugin_instruction.md` 提供宿主側展示的插件使用說明. README 與 CHANGELOG 由 `.python/generate_markdown.py` 根據 JSON 源文件生成.

******

### 作者

******

Paddle Lite 版由 [TonyJiangWJ](https://github.com/TonyJiangWJ) 開發, 插件資訊中的開發者為 TonyJiangWJ.

******

### 相關鏈接

******

- AutoJs6 OCR 文件: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- PaddleOCR 官方項目: https://github.com/PaddlePaddle/PaddleOCR
- Paddle Lite 官方項目: https://github.com/PaddlePaddle/Paddle-Lite
- OpenCV 官方網站: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
