<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-rapid-ocr-pp-ocrv3-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>AutoJs6용 Rapid OCR PP-OCRv3 Mobile 텍스트 인식 플러그인</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 언어

******

현재 README.md는 다음 언어를 지원합니다:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ja.md)
- 한국어 [ko] # 현재
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/.readme/README-ar.md)

******

### 소개

******

AutoJs6 Rapid OCR (PP-OCRv3 Mobile) 플러그인은 Rapid OCR 기반 로컬 광학 문자 인식 기능을 AutoJs6에 추가하며, 화면 캡처, 로컬 이미지 파일, 원시 이미지 입력을 지원합니다.

******

### 기능

******

- `rapid-ocr-pp-ocrv3` 플러그인 서비스를 제공하며, 플러그인 ID는 `rapid-ocr-pp-ocrv3`입니다.
- AutoJs6의 `ocr.rapid.recognizeText(image)`와 `ocr.rapid.detect(image)`를 지원합니다.
- 화면 캡처, 로컬 이미지 파일, 원시 ARGB_8888 이미지 입력을 지원합니다.
- 텍스트 감지 결과에는 인식된 텍스트, 신뢰도 점수, 경계 상자가 포함됩니다.
- 플러그인 정보, 사용 설명, README, CHANGELOG는 스페인어/프랑스어/러시아어/아랍어/일본어/한국어/영어/중국어 간체/홍콩 번체 중국어/대만 번체 중국어를 지원합니다.
- RapidOcrOnnx 1.2.2의 PP-OCRv3 Mobile ONNX CPU 모델을 포함하고, ONNX Runtime 1.21.1 및 OpenCV 4.8.0으로 실행합니다.
- 64비트 네이티브 라이브러리 (arm64-v8a/x86_64)는 모두 16 KB 페이지로 정렬되어 16 KB 페이지 크기 기기에서 동작합니다
- 이미지는 최대 16777216픽셀, 원시 이미지 버퍼는 최대 64 MiB까지 지원
- 인코딩된 이미지는 최대 64 MiB이며 파일 디스크립터와 파이프를 지원합니다

******

### 사용 예

******

화면 캡처의 텍스트 내용을 인식합니다:

```js
let capt = images.captureScreen();
let texts = ocr.rapid.recognizeText(capt);
console.log(texts.join("\n"));
```

로컬 이미지 파일의 텍스트 내용을 인식합니다. `test.png`를 예로 사용합니다:

```js
let img = images.read("test.png");
let results = ocr.rapid.detect(img);
console.log(results);
```

축약 형식도 사용할 수 있습니다:

```js
ocr.rapid.recognizeText();
ocr.rapid("test.png");
```

******

### API 메서드

******

일반적인 OCR API는 다음과 같습니다:

```text
ocr.rapid.recognizeText(image)
ocr.rapid.detect(image)
ocr.rapid(image)
ocr.rapid.recognizeText()
ocr.rapid()
```

`ocr.rapid()`은 기본적으로 현재 화면 캡처를 인식하고, `ocr.rapid(path)`는 로컬 이미지 파일을 인식합니다.

******

### 릴리스 기록

******

# v1.0.7

###### 2026/12/04

* `개선` 플러그인 센터의 사용 설명을 시작하기, 스크립트에서 사용하기, 요구 사항의 세 부분으로 다시 작성함
* `개선` autojs6.com으로 연결되던 링크를 GitHub 주소로 변경함 (해당 도메인은 2027년 3월에 만료됨)

# v1.0.6

###### 2026/10/10

* `수정` APK assets에 0바이트 모델 배포 표시 파일이 포함되는 문제
* `수정` 모델 로드 또는 추론 중 네이티브 예외가 발생하면 플러그인 프로세스가 강제 종료되던 문제 (이제 호스트에 오류로 반환)
* `개선` 플러그인 센터 아이콘에 Icon Studio에서 조정한 크기, 위치, 밝은 이미지와 어두운 이미지 및 원형 배경을 적용하고 재생성 가능한 원본과 매개변수를 유지
* `개선` Android 앱 정보 아이콘에 Icon Studio의 그림과 밝은 배경 및 어두운 배경을 사용하고 플러그인 센터의 투명 그림과 기존 런처 옵션을 유지
* `개선` 공유 빌드 플러그인 1.9.0을 통해 패키지 매니페스트에 지원 ABI (`org.autojs.plugin.contract.SUPPORTED_ABIS`)를 선언하여 AutoJs6 호스트와 공식 플러그인 색인에서 읽을 수 있도록 지원
* `개선` OpenCV를 비공개 정적 링크로 변경하고 JNI 메서드만 내보냄. APK에 libopencv_java4.so가 더 이상 포함되지 않아 크기가 줄었으며, 패키징된 앱에서 다른 버전의 OpenCV와 함께 사용 가능
* `의존성` OpenCV 4.8.0 공유 런타임을 OpenCV Android SDK 4.8.0 정적 라이브러리로 교체

# v1.0.5

###### 2026/09/19

* `수정` 공유 빌드 플러그인 1.8.3을 통해 AGP 9.1의 SDK XML v4 파싱 경고 및 JVM 단위 테스트 조립 작업에서 APK 네이티브 라이브러리 정렬 검사가 잘못 실행되는 문제 해결
* `개선` compileSdk 와 targetSdk 를 37 (Android 17) 로 올리며, 플러그인 동작은 새 대상 버전의 영향을 받지 않음

##### 더 많은 릴리스 기록은 다음을 참조하세요

* [CHANGELOG-ko.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/app/src/main/assets/doc/CHANGELOG-ko.md)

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

빌드 매개변수는 `version.properties`에서 가져오며, 현재 최소 SDK는 24, 대상 SDK는 37입니다.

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

`strings.xml`은 현지화된 플러그인 설명을 제공합니다; `plugin_instruction.md`는 호스트에 표시되는 플러그인 사용 설명을 제공합니다. README와 CHANGELOG는 `.python/generate_markdown.py`가 JSON 소스 파일에서 생성합니다.

******

### 관련 링크

******

- AutoJs6 OCR 문서: https://supermonster003.github.io/AutoJs6-Documentation/#/ocr
- Rapid OCR 공식 프로젝트: https://github.com/RapidAI/RapidOCR
- RapidOcrOnnx 공식 프로젝트: https://github.com/RapidAI/RapidOcrOnnx
- OpenCV 프로젝트: https://github.com/opencv/opencv


[16 KB page alignment and build verification](https://github.com/SuperMonster003/AutoJs6-Plugin-Rapid-OCR-PP-OCRv3/blob/master/docs/16kb.md)
