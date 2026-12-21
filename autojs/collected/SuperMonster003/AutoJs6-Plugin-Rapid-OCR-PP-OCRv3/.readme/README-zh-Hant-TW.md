<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>用於 AutoJs6 的 Rapid OCR PP-OCRv3 Mobile 文字辨識外掛</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言 (Languages)

******

目前 README.md 支援以下語言:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- 繁體中文 (台灣) [zh-Hant-TW] # 目前
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### 簡介

******

AutoJs6 Rapid OCR (PP-OCRv3 Mobile) 外掛為 AutoJs6 提供基於 Rapid OCR 的本機光學字元辨識能力, 支援截圖, 本機影像檔案和原始影像輸入.

******

### 功能

******

- 提供 `rapid-ocr-pp-ocrv3` 外掛服務, 外掛 ID 為 `rapid-ocr-pp-ocrv3`.
- 支援 AutoJs6 中的 `ocr.rapid.recognizeText(image)` 和 `ocr.rapid.detect(image)`.
- 支援螢幕截圖, 本機影像檔案和原始 ARGB_8888 影像輸入.
- 文字偵測結果包含辨識文字, 信賴度和邊界框資訊.
- 外掛資訊, 使用說明, README 與 CHANGELOG 均支援西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體.
- 內建來自 RapidOcrOnnx 1.2.2 的 PP-OCRv3 Mobile ONNX CPU 模型, 基於 ONNX Runtime 1.21.1 和 OpenCV 4.8.0 執行.
- 64 位原生函式庫 (arm64-v8a/x86_64) 均按 16 KB 頁面大小對齊, 支援 16 KB 頁面大小的裝置
- 影像最多包含 16777216 個像素, 原始影像緩衝區上限為 64 MiB
- 編碼影像最大為 64 MiB, 支援檔案描述元和管線傳輸

******

### 使用範例

******

辨識螢幕截圖中的文字內容:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

辨識本機影像檔案中的文字內容, 以 `test.png` 為例:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

也可以使用簡寫形式:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### 介面方法

******

常用 OCR 介面包括:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` 預設辨識目前截圖, `ocr.rapid(path)` 可辨識本機影像檔案.

******

### 發行歷史

******

# v1.0.7

###### 2026/12/04

* `最佳化` 外掛中心中的使用說明重新撰寫, 分為開始使用, 在指令碼中使用與執行需求三部分
* `最佳化` 指向 autojs6.com 的連結改為 GitHub 上的網址 (該網域將於 2027 年 3 月到期)

# v1.0.6

###### 2026/10/10

* `修復` 安裝包 assets 中多出 0 位元組模型部署標記檔案的問題
* `修復` 模型載入或推論發生原生例外時外掛行程直接當機的問題, 現改為向宿主回傳錯誤
* `最佳化` 外掛程式中心圖示採用統一工作台調整後的尺寸, 位置, 明暗圖稿與圓形底色, 保留可重建原稿和參數
* `最佳化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項
* `最佳化` 安裝包清單宣告外掛支援的 ABI (`org.autojs.plugin.contract.SUPPORTED_ABIS`), 供 AutoJs6 宿主與官方外掛索引讀取 (共用建置外掛 1.9.0)
* `最佳化` OpenCV 改為私有靜態連結, 只匯出 JNI 方法, APK 不再附帶 libopencv_java4.so 且體積更小, 打包的應用程式中可與其他版本的 OpenCV 同時使用
* `依賴` 以 OpenCV Android SDK 4.8.0 靜態函式庫取代 OpenCV 4.8.0 共用執行階段函式庫

# v1.0.5

###### 2026/09/19

* `修復` AGP 9.1 建置時的 SDK XML v4 解析警告及 JVM 單元測試組裝工作誤觸發 APK 原生程式庫對齊檢查的問題 (共用建置外掛 1.8.3)
* `最佳化` 將 compileSdk 與 targetSdk 提升到 37 (Android 17), 外掛程式行為不受新目標版本影響

##### 更多發行歷史可參閱

* [CHANGELOG-zh-Hant-TW.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-TW.md)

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

### 相關連結

******

- AutoJs6 OCR 文件: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- Rapid OCR 官方專案: https://github.com/RapidAI/RapidOCR
- RapidOcrOnnx 官方專案: https://github.com/RapidAI/RapidOcrOnnx
- OpenCV 官方專案: https://github.com/opencv/opencv


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
