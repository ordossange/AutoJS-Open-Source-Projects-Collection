<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>用于 AutoJs6 的 Paddle OCR PP-OCRv3 Paddle Lite 文本识别插件</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 语言 (Languages)

******

当前 README.md 支持以下语言:

- 简体中文 [zh-Hans] # 当前
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- [한국어 [ko]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ko.md)
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### 简介

******

AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) 插件为 AutoJs6 提供基于 PaddleOCR PP-OCRv3 与 Paddle Lite 的光学字符识别能力, 支持截图, 本地图像文件和原始图像输入. 本插件由 Paddle OCR (PP-OCRv3) 1.0.6 改名而来, 原名称, 包名与插件 ID 已由 ONNX Runtime 版沿用.

> **推荐使用 ONNX Runtime 版**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) 支持 arm64-v8a, armeabi-v7a, x86_64 与 x86 共 4 个 ABI. 本插件 (Paddle Lite 版) 只支持 arm64-v8a 与 armeabi-v7a, 此后只做问题修复.

******

### 功能

******

- 提供 `paddle-ocr-pp-ocrv3-paddle-lite` 插件服务, 插件 ID 为 `paddle-ocr-pp-ocrv3-paddle-lite`, 变体为 `v3-paddle-lite`.
- 可与 ONNX Runtime 版同时安装, 用 `ocr.paddle(image, { variant: "v3-paddle-lite" })` 指定使用本插件.
- 支持 AutoJs6 中的 `ocr.paddle.recognizeText(image)` 和 `ocr.paddle.detect(image)`.
- 支持屏幕截图, 本地图像文件和原始 ARGB_8888 图像输入.
- 插件信息, 使用说明, README 与 CHANGELOG 均支持西班牙语/法语/俄语/阿拉伯语/日语/韩语/英语/简体中文/香港繁体/台湾繁体.
- 基于 PaddleOCR PP-OCRv3, Paddle Lite 和 OpenCV 4.8.0.
- 图像最多包含 16777216 个像素, 原始图像缓冲区上限为 64 MiB
- 编码图像最大为 64 MiB, 支持文件描述符和管道传输

******

### 使用示例

******

识别屏幕截图中的文本内容:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

识别本地图像文件中的文本内容, 以 `test.png` 为例:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

也可以使用简写形式:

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

`ocr.paddle()` 默认识别当前截图, `ocr.paddle(path)` 可识别本地图像文件.

******

### 发行历史

******

# v1.1.1

###### 2026/12/04

* `优化` 插件中心中的使用说明重新编写, 分为开始使用, 在脚本中使用与运行要求三部分
* `优化` 指向 autojs6.com 的链接改为 GitHub 上的地址 (该域名将于 2027 年 3 月到期)

# v1.1.0

###### 2026/10/30

* `提示` 插件改名为 Paddle OCR (PP-OCRv3 Paddle Lite), 包名改为 `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, 插件 ID 改为 `paddle-ocr-pp-ocrv3-paddle-lite`, 变体改为 `v3-paddle-lite`; 识别功能与 1.0.6 相同
* `提示` 原名称 Paddle OCR (PP-OCRv3) 与原包名改由 ONNX Runtime 版 (2.0.0 起) 使用, 它支持 4 个 ABI, 推荐改用; 已安装的 1.0.6 之后会升级为 ONNX Runtime 版, 需要继续使用 Paddle Lite 时请另行安装本插件
* `提示` 两者可以同时安装, 脚本中可用 `ocr.paddle(img, { variant: "v3-paddle-lite" })` 指定本插件; 1.0.6 及更早的记录属于改名前的插件
* `修复` 先识别小图再识别大图时插件进程崩溃, 之后的识别全部失败的问题; 现在所有识别都在同一个固定线程上运行

# v1.0.6

###### 2026/10/10

* `提示` 打包应用使用本版本时, 宿主需为 AutoJs6 6.8.0 或更高版本; 旧版宿主只有同时勾选 OpenCV 才能打包
* `修复` 模型加载或推理出现原生异常时插件进程直接崩溃的问题, 现改为向宿主返回错误
* `优化` libNative.so 不再导出 OpenCV 符号, APK 不再携带 libopencv_java4.so 且体积更小, 打包应用中可与其他版本的 OpenCV 同时使用
* `依赖` 移除 OpenCV Android AAR 版本 4.8.0 (仅保留静态链接的 OpenCV Android SDK 4.8.0, 下载时校验 SHA-256)

##### 更多发行历史可参阅

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-zh-Hans.md)

******

### 构建

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release 构建:

```powershell
.\gradlew.bat :app:assembleRelease
```

构建参数来自 `version.properties`, 当前最低 SDK 为 24, 目标 SDK 为 37.

******

### 资源结构

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` 提供插件描述本地化; `plugin_instruction.md` 提供宿主侧展示的插件使用说明. README 与 CHANGELOG 由 `.python/generate_markdown.py` 根据 JSON 源文件生成.

******

### 作者

******

Paddle Lite 版由 [TonyJiangWJ](https://github.com/TonyJiangWJ) 开发, 插件信息中的开发者为 TonyJiangWJ.

******

### 相关链接

******

- AutoJs6 OCR 文档: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- PaddleOCR 官方项目: https://github.com/PaddlePaddle/PaddleOCR
- Paddle Lite 官方项目: https://github.com/PaddlePaddle/Paddle-Lite
- OpenCV 官方网站: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
