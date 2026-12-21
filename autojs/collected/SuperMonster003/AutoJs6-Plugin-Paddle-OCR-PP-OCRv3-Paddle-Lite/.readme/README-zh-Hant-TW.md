<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>用於 AutoJs6 的 Paddle OCR PP-OCRv3 Paddle Lite 文字辨識外掛</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言 (Languages)

******

目前 README.md 支援以下語言:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- 繁體中文 (台灣) [zh-Hant-TW] # 目前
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

AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) 外掛為 AutoJs6 提供基於 PaddleOCR PP-OCRv3 與 Paddle Lite 的光學字元辨識能力, 支援截圖, 本機影像檔案和原始影像輸入. 本外掛由 Paddle OCR (PP-OCRv3) 1.0.6 改名而來, 原名稱, 套件名稱與外掛 ID 已由 ONNX Runtime 版沿用.

> **推薦使用 ONNX Runtime 版**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) 支援 arm64-v8a, armeabi-v7a, x86_64 與 x86 共 4 個 ABI. 本外掛 (Paddle Lite 版) 只支援 arm64-v8a 與 armeabi-v7a, 此後只做問題修正.

******

### 功能

******

- 提供 `paddle-ocr-pp-ocrv3-paddle-lite` 外掛服務, 外掛 ID 為 `paddle-ocr-pp-ocrv3-paddle-lite`, 變體為 `v3-paddle-lite`.
- 可與 ONNX Runtime 版同時安裝, 用 `ocr.paddle(image, { variant: "v3-paddle-lite" })` 指定使用本外掛.
- 支援 AutoJs6 中的 `ocr.paddle.recognizeText(image)` 和 `ocr.paddle.detect(image)`.
- 支援螢幕截圖, 本機影像檔案和原始 ARGB_8888 影像輸入.
- 外掛資訊, 使用說明, README 與 CHANGELOG 均支援西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體.
- 基於 PaddleOCR PP-OCRv3, Paddle Lite 和 OpenCV 4.8.0.
- 影像最多包含 16777216 個像素, 原始影像緩衝區上限為 64 MiB
- 編碼影像最大為 64 MiB, 支援檔案描述元和管線傳輸

******

### 使用範例

******

辨識螢幕截圖中的文字內容:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

辨識本機影像檔案中的文字內容, 以 `test.png` 為例:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

也可以使用簡寫形式:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### 介面方法

******

常用 OCR 介面包括:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` 預設辨識目前截圖, `ocr.paddle(path)` 可辨識本機影像檔案.

******

### 發行歷史

******

# v1.1.1

###### 2026/12/04

* `最佳化` 外掛中心中的使用說明重新撰寫, 分為開始使用, 在指令碼中使用與執行需求三部分
* `最佳化` 指向 autojs6.com 的連結改為 GitHub 上的網址 (該網域將於 2027 年 3 月到期)

# v1.1.0

###### 2026/10/30

* `提示` 外掛改名為 Paddle OCR (PP-OCRv3 Paddle Lite), 套件名稱改為 `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, 外掛 ID 改為 `paddle-ocr-pp-ocrv3-paddle-lite`, 變體改為 `v3-paddle-lite`; 辨識功能與 1.0.6 相同
* `提示` 原名稱 Paddle OCR (PP-OCRv3) 與原套件名稱改由 ONNX Runtime 版 (2.0.0 起) 使用, 它支援 4 個 ABI, 推薦改用; 已安裝的 1.0.6 之後會升級為 ONNX Runtime 版, 需要繼續使用 Paddle Lite 時請另行安裝本外掛
* `提示` 兩者可以同時安裝, 指令碼中可用 `ocr.paddle(img, { variant: "v3-paddle-lite" })` 指定本外掛; 1.0.6 及更早的紀錄屬於改名前的外掛
* `修復` 先辨識小圖再辨識大圖時外掛程序崩潰, 之後的辨識全部失敗的問題; 現在所有辨識都在同一個固定執行緒上執行

# v1.0.6

###### 2026/10/10

* `提示` 打包的應用程式使用本版本時, 宿主需為 AutoJs6 6.8.0 或更高版本; 舊版宿主只有同時勾選 OpenCV 才能打包
* `修復` 模型載入或推論發生原生例外時外掛行程直接當機的問題, 現改為向宿主回傳錯誤
* `最佳化` libNative.so 不再匯出 OpenCV 符號, APK 不再附帶 libopencv_java4.so 且體積更小, 打包的應用程式中可與其他版本的 OpenCV 同時使用
* `依賴` 移除 OpenCV Android AAR 4.8.0, 僅保留靜態連結的 OpenCV Android SDK 4.8.0 (下載時驗證 SHA-256)

##### 更多發行歷史可參閱

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-TW.md)

******

### 建置

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release 建置:

```powershell
.\gradlew.bat :app:assembleRelease
```

建置參數來自 `version.properties`, 目前最低 SDK 為 24, 目標 SDK 為 37.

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

`strings.xml` 提供外掛描述本地化; `plugin_instruction.md` 提供宿主側展示的外掛使用說明. README 與 CHANGELOG 由 `.python/generate_markdown.py` 根據 JSON 原始檔生成.

******

### 作者

******

Paddle Lite 版由 [TonyJiangWJ](https://github.com/TonyJiangWJ) 開發, 外掛資訊中的開發者為 TonyJiangWJ.

******

### 相關連結

******

- AutoJs6 OCR 文件: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- PaddleOCR 官方專案: https://github.com/PaddlePaddle/PaddleOCR
- Paddle Lite 官方專案: https://github.com/PaddlePaddle/Paddle-Lite
- OpenCV 官方網站: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
