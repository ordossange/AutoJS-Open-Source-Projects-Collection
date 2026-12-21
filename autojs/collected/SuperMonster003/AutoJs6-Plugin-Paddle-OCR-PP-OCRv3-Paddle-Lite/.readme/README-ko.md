<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-paddle-ocr-pp-ocrv3-paddle-lite-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>AutoJs6용 Paddle OCR PP-OCRv3 Paddle Lite 텍스트 인식 플러그인</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 언어

******

현재 README.md 는 다음 언어를 지원합니다:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ja.md)
- 한국어 [ko] # 현재
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/.readme/README-ar.md)

******

### 소개

******

AutoJs6 Paddle OCR (PP-OCRv3 Paddle Lite) 플러그인은 PaddleOCR PP-OCRv3 와 Paddle Lite 기반 광학 문자 인식 기능을 AutoJs6 에 추가하며, 화면 캡처, 로컬 이미지 파일, 원시 이미지 입력을 지원합니다. 이 플러그인은 Paddle OCR (PP-OCRv3) 1.0.6 의 이름을 바꾼 것이며, 원래 이름, 패키지 이름, 플러그인 ID 는 ONNX Runtime 버전이 이어받았습니다.

> **ONNX Runtime 버전 사용을 권장합니다**: [Paddle OCR (PP-OCRv3)](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3) 는 arm64-v8a, armeabi-v7a, x86_64, x86 의 4 개 ABI 를 지원합니다. 이 플러그인 (Paddle Lite 버전) 은 arm64-v8a 와 armeabi-v7a 만 지원하며, 앞으로는 버그 수정만 진행합니다.

******

### 기능

******

- `paddle-ocr-pp-ocrv3-paddle-lite` 플러그인 서비스를 제공하며, 플러그인 ID 는 `paddle-ocr-pp-ocrv3-paddle-lite`, 변형은 `v3-paddle-lite` 입니다.
- ONNX Runtime 버전과 함께 설치할 수 있으며, `ocr.paddle(image, { variant: "v3-paddle-lite" })` 로 이 플러그인을 지정할 수 있습니다.
- AutoJs6 의 `ocr.paddle.recognizeText(image)` 와 `ocr.paddle.detect(image)` 를 지원합니다.
- 화면 캡처, 로컬 이미지 파일, 원시 ARGB_8888 이미지 입력을 지원합니다.
- 플러그인 정보, 사용 설명, README, CHANGELOG 는 스페인어/프랑스어/러시아어/아랍어/일본어/한국어/영어/중국어 간체/홍콩 번체 중국어/대만 번체 중국어를 지원합니다.
- PaddleOCR PP-OCRv3, Paddle Lite, OpenCV 4.8.0 기반입니다.
- 이미지는 최대 16777216픽셀, 원시 이미지 버퍼는 최대 64 MiB까지 지원
- 인코딩된 이미지는 최대 64 MiB이며 파일 디스크립터와 파이프를 지원합니다

******

### 사용 예

******

화면 캡처의 텍스트 내용을 인식합니다:

```js
let capt = images.captureScreen();
let texts = ocr.paddle.recognizeText(capt);
console.log(texts.join("\n"));
```

로컬 이미지 파일의 텍스트 내용을 인식합니다. `test.png` 를 예로 사용합니다:

```js
let img = images.read("test.png");
let results = ocr.paddle.detect(img);
console.log(results);
```

축약 형식도 사용할 수 있습니다:

```js
ocr.paddle.recognizeText();
ocr.paddle("test.png");
```

******

### API 메서드

******

일반적인 OCR API 는 다음과 같습니다:

```text
ocr.paddle.recognizeText(image)
ocr.paddle.detect(image)
ocr.paddle(image)
ocr.paddle.recognizeText()
ocr.paddle()
```

`ocr.paddle()` 은 기본적으로 현재 화면 캡처를 인식하고, `ocr.paddle(path)` 는 로컬 이미지 파일을 인식합니다.

******

### 릴리스 기록

******

# v1.1.1

###### 2026/12/04

* `개선` 플러그인 센터의 사용 설명을 시작하기, 스크립트에서 사용하기, 요구 사항의 세 부분으로 다시 작성함
* `개선` autojs6.com으로 연결되던 링크를 GitHub 주소로 변경함 (해당 도메인은 2027년 3월에 만료됨)

# v1.1.0

###### 2026/10/30

* `알림` 플러그인 이름을 Paddle OCR (PP-OCRv3 Paddle Lite) 로 변경하고, 패키지 이름을 `io.github.supermonster003.autojs6.plugin.paddleocr.v3.paddlelite`, 플러그인 ID 를 `paddle-ocr-pp-ocrv3-paddle-lite`, 변형을 `v3-paddle-lite` 로 변경했습니다; 인식 기능은 1.0.6 과 같습니다
* `알림` 원래 이름 Paddle OCR (PP-OCRv3) 와 원래 패키지 이름은 ONNX Runtime 버전 (2.0.0 부터) 이 사용합니다; ONNX Runtime 버전은 4 개 ABI 를 지원하며 권장됩니다; 설치된 1.0.6 은 이후 ONNX Runtime 버전으로 업데이트되므로, Paddle Lite 를 계속 사용하려면 이 플러그인을 따로 설치하세요
* `알림` 두 플러그인을 함께 설치할 수 있으며, 스크립트에서 `ocr.paddle(img, { variant: "v3-paddle-lite" })` 로 이 플러그인을 지정할 수 있습니다; 1.0.6 및 이전 기록은 이름 변경 전 플러그인의 기록입니다
* `수정` 작은 이미지 다음에 큰 이미지를 인식하면 플러그인 프로세스가 충돌하고 이후 인식이 모두 실패하는 문제; 이제 모든 인식이 하나의 고정 스레드에서 실행됩니다

# v1.0.6

###### 2026/10/10

* `알림` 패키징된 앱에서 이 버전을 사용하려면 호스트가 AutoJs6 6.8.0 이상이어야 함 (이전 호스트는 OpenCV를 함께 선택한 경우에만 패키징 가능)
* `수정` 모델 로드 또는 추론 중 네이티브 예외가 발생하면 플러그인 프로세스가 강제 종료되던 문제 (이제 호스트에 오류로 반환)
* `개선` libNative.so가 더 이상 OpenCV 심볼을 내보내지 않고 APK에 libopencv_java4.so가 포함되지 않아 크기가 줄었으며, 패키징된 앱에서 다른 버전의 OpenCV와 함께 사용 가능
* `의존성` OpenCV Android AAR 4.8.0을 제거하고 정적 링크되는 OpenCV Android SDK 4.8.0만 사용 (다운로드 시 SHA-256 검증)

##### 더 많은 릴리스 기록은 다음을 참조하세요

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/app/src/main/assets/doc/CHANGELOG-ko.md)

******

### 빌드

******

```powershell
.\gradlew.bat :app:assembleDebug
```

Release 빌드:

```powershell
.\gradlew.bat :app:assembleRelease
```

빌드 매개변수는 `version.properties` 에서 가져오며, 현재 최소 SDK 는 24, 대상 SDK 는 37 입니다.

******

### 리소스 구조

******

```text
.readme/lang_*.json
.changelog/lang_*.json
.python/generate_markdown.py
app/src/main/assets/doc/CHANGELOG*.md
app/src/main/res/values-*/strings.xml
app/src/main/res/raw-*/plugin_instruction.md
```

`strings.xml` 은 현지화된 플러그인 설명을 제공합니다; `plugin_instruction.md` 는 호스트에 표시되는 플러그인 사용 설명을 제공합니다. README 와 CHANGELOG 는 `.python/generate_markdown.py` 가 JSON 소스 파일에서 생성합니다.

******

### 작성자

******

Paddle Lite 버전은 [TonyJiangWJ](https://github.com/TonyJiangWJ) 가 개발했으며, 플러그인 정보의 개발자도 TonyJiangWJ 입니다.

******

### 관련 링크

******

- AutoJs6 OCR 문서: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- PaddleOCR 공식 프로젝트: https://github.com/PaddlePaddle/PaddleOCR
- Paddle Lite 공식 프로젝트: https://github.com/PaddlePaddle/Paddle-Lite
- OpenCV 공식 웹사이트: https://opencv.org/


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Paddle-OCR-PP-OCRv3-Paddle-Lite/blob/master/docs/16kb.md)
