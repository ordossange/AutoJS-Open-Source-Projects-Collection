<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>用於 AutoJs6 的 Rapid OCR PP-OCRv3 Mobile 文本識別插件</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 語言 (Languages)

******

當前 README.md 支援以下語言:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- 繁體中文 (香港) [zh-Hant-HK] # 當前
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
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

AutoJs6 Rapid OCR (PP-OCRv3 Mobile) 插件為 AutoJs6 提供基於 Rapid OCR 的本地光學字符識別能力, 支援截圖, 本地圖像文件和原始圖像輸入.

******

### 功能

******

- 提供 `rapid-ocr-pp-ocrv3` 插件服務, 插件 ID 為 `rapid-ocr-pp-ocrv3`.
- 支援 AutoJs6 中的 `ocr.rapid.recognizeText(image)` 和 `ocr.rapid.detect(image)`.
- 支援屏幕截圖, 本地圖像文件和原始 ARGB_8888 圖像輸入.
- 文本檢測結果包含識別文本, 置信度和邊界框信息.
- 插件信息, 使用說明, README 與 CHANGELOG 均支援西班牙語/法語/俄語/阿拉伯語/日語/韓語/英語/簡體中文/香港繁體/台灣繁體.
- 內置來自 RapidOcrOnnx 1.2.2 的 PP-OCRv3 Mobile ONNX CPU 模型, 基於 ONNX Runtime 1.21.1 和 OpenCV 4.8.0 運行.
- 64 位原生程式庫 (arm64-v8a/x86_64) 均按 16 KB 頁面大小對齊, 支援 16 KB 頁面大小的裝置
- 影像最多包含 16777216 個像素, 原始影像緩衝區上限為 64 MiB
- 編碼圖像最大為 64 MiB, 支援檔案描述符和管道傳輸

******

### 使用示例

******

識別屏幕截圖中的文本內容:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

識別本地圖像文件中的文本內容, 以 `test.png` 為例:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

亦可以使用簡寫形式:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### 接口方法

******

常用 OCR 接口包括:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()` 默認識別當前截圖, `ocr.rapid(path)` 可識別本地圖像文件.

******

### 發行歷史

******

# v1.0.7

###### 2026/12/04

* `優化` 插件中心中的使用說明重新編寫, 分為開始使用, 在腳本中使用與運行要求三部分
* `優化` 指向 autojs6.com 的連結改為 GitHub 上的地址 (該域名將於 2027 年 3 月到期)

# v1.0.6

###### 2026/10/10

* `修復` 安裝包 assets 中多出 0 位元組模型部署標記檔案的問題
* `修復` 模型加載或推理出現原生異常時插件進程直接崩潰的問題, 現改為向宿主返回錯誤
* `優化` 外掛程式中心圖示採用統一工作台調整後的尺寸, 位置, 明暗圖稿與圓形底色, 保留可重建原稿和參數
* `優化` Android 系統應用程式資訊圖示與圖示工作台共用圖稿及明暗底色, 保留外掛程式中心透明圖稿與現有啟動器選項
* `優化` 安裝包清單聲明外掛支援的 ABI (`org.autojs.plugin.contract.SUPPORTED_ABIS`), 供 AutoJs6 宿主與官方外掛索引讀取 (共用構建外掛 1.9.0)
* `優化` OpenCV 改為私有靜態鏈接, 只導出 JNI 方法, APK 不再攜帶 libopencv_java4.so 且體積更小, 打包應用中可與其他版本的 OpenCV 同時使用
* `依賴` 以 OpenCV Android SDK 4.8.0 靜態庫替換 OpenCV 4.8.0 共享運行庫

# v1.0.5

###### 2026/09/19

* `修復` AGP 9.1 構建時的 SDK XML v4 解析警告及 JVM 單元測試組裝任務誤觸發 APK 原生程式庫對齊檢查的問題 (共用構建外掛 1.8.3)
* `優化` 將 compileSdk 與 targetSdk 提升到 37 (Android 17), 插件行為不受新目標版本影響

##### 更多發行歷史可參閱

* [CHANGELOG-zh-Hant-HK.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hant-HK.md)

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

### 相關鏈接

******

- AutoJs6 OCR 文件: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- Rapid OCR 官方項目: https://github.com/RapidAI/RapidOCR
- RapidOcrOnnx 官方項目: https://github.com/RapidAI/RapidOcrOnnx
- OpenCV 官方項目: https://github.com/opencv/opencv


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
