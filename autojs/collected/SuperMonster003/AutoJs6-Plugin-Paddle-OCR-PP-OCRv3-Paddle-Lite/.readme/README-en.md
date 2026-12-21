<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>Paddle OCR PP-OCRv3 Paddle Lite text recognition plugin for AutoJs6</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### Languages

******

Current README.md supports the following languages:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- English [en] # current
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### Introduction

******

The AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) plugin adds optical character recognition powered by PaddleOCR PP-OCRv3 and Paddle Lite, with support for screenshots, local image files, and raw image input. It was renamed from Paddle OCR (PP-OCRv3) 1.0.6, and the ONNX Runtime edition now uses the original name, package name, and plugin ID.

> **The ONNX Runtime edition is recommended**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) supports four ABIs (arm64-v8a, armeabi-v7a, x86_64, and x86). This Paddle Lite edition supports only arm64-v8a and armeabi-v7a and will receive bug fixes only.

******

### Features

******

- Provides the `paddle-ocr-pp-ocrv3-paddle-lite` plugin service, with plugin ID `paddle-ocr-pp-ocrv3-paddle-lite` and variant `v3-paddle-lite`.
- Can be installed alongside the ONNX Runtime edition; use `ocr.paddle(image, { variant: "v3-paddle-lite" })` to select this plugin.
- Supports `ocr.paddle.recognizeText(image)` and `ocr.paddle.detect(image)` in AutoJs6.
- Supports screenshots, local image files, and raw ARGB_8888 image input.
- Plugin information, instructions, README, and CHANGELOG support Spanish/French/Russian/Arabic/Japanese/Korean/English/Simplified Chinese/Hong Kong Traditional Chinese/Taiwan Traditional Chinese.
- Based on PaddleOCR PP-OCRv3, Paddle Lite, and OpenCV 4.8.0.
- Images may contain at most 16777216 pixels; raw image buffers are limited to 64 MiB
- Encoded image input is limited to 64 MiB and supports file descriptors and pipes

******

### Usage

******

Recognize text content in a screenshot:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

Recognize text content in a local image file, using `test.png` as an example:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

Shortcut forms are also available:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### API Methods

******

Common OCR APIs include:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` recognizes the current screenshot by default, and `ocr.paddle(path)` recognizes a local image file.

******

### Release History

******

# v1.1.1

###### 2026/12/04

* `Improvement` Rewrote the instructions shown in Plugin Center in three parts: getting started, using it in scripts and requirements
* `Improvement` Updated the links to autojs6.com to their GitHub addresses (the domain expires in March 2027)

# v1.1.0

###### 2026/10/30

* `Hint` Renamed to Paddle OCR (PP-OCRv3 Paddle Lite) with package name `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, plugin ID `paddle-ocr-pp-ocrv3-paddle-lite`, and variant `v3-paddle-lite`; recognition works the same as in 1.0.6
* `Hint` The original name Paddle OCR (PP-OCRv3) and package name now belong to the ONNX Runtime edition (from 2.0.0), which supports four ABIs and is recommended; an installed 1.0.6 will later upgrade to the ONNX Runtime edition, so install this plugin separately to keep using Paddle Lite
* `Hint` Both can be installed at the same time, and scripts can select this plugin with `ocr.paddle(img, { variant: "v3-paddle-lite" })`; entries for 1.0.6 and earlier belong to the plugin before the rename
* `Fix` The plugin process crashed when a large image followed small ones, and every later recognition failed; all recognition now runs on one fixed thread

# v1.0.6

###### 2026/10/10

* `Hint` Packaged apps that use this version need AutoJs6 6.8.0 or later as the host; older hosts can package it only together with OpenCV
* `Fix` Native failures during model loading or inference aborted the plugin process; they are now reported to the host as errors
* `Improvement` libNative.so no longer exports OpenCV symbols and the APK no longer ships libopencv_java4.so, so it is smaller and packaged apps can use it alongside another OpenCV version
* `Dependency` Remove the OpenCV Android AAR 4.8.0; only the statically linked OpenCV Android SDK 4.8.0 remains, verified by SHA-256 when downloaded

##### For more release history, see

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-en.md)

******

### Build

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release build:

```powershell
.\gradlew.bat :app:assembleRelease
```

Build parameters come from `version.properties`, with current min SDK 24 and target SDK 37.

******

### Resource Layout

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` provides localized plugin descriptions; `plugin_instruction.md` provides plugin instructions shown by the host. README and CHANGELOG are generated by `.python/generate_markdown.py` from JSON source files.

******

### Author

******

The Paddle Lite edition is developed by [TonyJiangWJ](https://github.com/TonyJiangWJ), who is also listed as the developer in the plugin information.

******

### Links

******

- AutoJs6 OCR docs: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- PaddleOCR official project: https://github.com/PaddlePaddle/PaddleOCR
- Paddle Lite official project: https://github.com/PaddlePaddle/Paddle-Lite
- OpenCV official website: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
