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

# v1.0.4

###### 2026/09/13

* `수정` 많은 텍스트 블록을 변환할 때 JNI 로컬 참조가 누적되어 Android 7.x에서 참조 테이블이 넘칠 수 있는 문제 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `수정` 초기화 중 문자열 변환 시 네이티브 버퍼와 JNI 임시 참조가 남는 문제 및 빈 문자열 처리 오류 _[`issue #575`](https://github.com/SuperMonster003/AutoJs6/issues/575)_
* `수정` 플러그인 센터의 버전과 ABI 정보가 설치된 APK와 일치
* `수정` 인코딩된 이미지는 최대 64 MiB이며 파일 디스크립터와 파이프를 지원합니다
* `수정` 버전 날짜를 일관된 영어 형식으로 표시
* `개선` 다운로드 파일 생성 전에 릴리스 APK의 버전, 서명 및 전체 변형 구성을 검증
* `개선` 이미지는 최대 16777216픽셀, 원시 이미지 버퍼는 최대 64 MiB까지 지원
* `개선` 네이티브 ABI 패키징과 플러그인 메타데이터를 arm64-v8a, armeabi-v7a, x86, x86_64로 확장하고 범용 APK와 ABI별 APK를 일치시킴

# v1.0.3

###### 2026/09/12

* `수정` 플러그인 서비스 재생성 또는 엔진 반복 초기화 시 OCR 사전이 중복 추가되어 인식 문자가 어긋나는 문제
* `수정` 재초기화 시 이전 ONNX 세션이 남는 문제와 동일 프로세스 내 초기화 및 인식 간의 경쟁 상태

# v1.0.2

###### 2026/09/12

* `수정` 패키징된 네이티브 라이브러리에 `libc++_shared.so`가 누락되던 문제 수정: CMake가 `c++_shared` STL을 명시적으로 사용하여 AGP가 4개 ABI 모두에 NDK r28.2 libc++를 함께 패키징하므로 16 KB 페이지 크기 기기에서도 OCR 엔진이 다시 로드됨
* `수정` Rapid OCR 네이티브 종속성 정리 설정이 초기화되지 않으면 `clean` 작업이 실패하는 문제
* `개선` OpenCV 4.8.0 네이티브 라이브러리를 NDK r28c (Clang 19.0.1) 재빌드 버전으로 동기화 (donor: AutoJs6-Plugin-OpenCV); 4개 ABI의 `libopencv_java4.so`는 16 KB `PT_LOAD` 정렬을 유지하며 provenance 매니페스트를 포함

# v1.0.1

###### 2026/09/11

* `수정` 동일한 패키징 앱에서 Paddle OCR과 Rapid OCR을 순서대로 사용할 때 발생할 수 있는 충돌
* `개선` RapidOcr 네이티브 라이브러리를 NDK r28.2로 다시 빌드하고 16 KB 페이지 링크 옵션을 명시, 64비트 RapidOcr 및 ONNX Runtime 라이브러리가 16 KB `PT_LOAD` 정렬을 사용
* `개선` 64비트 네이티브 라이브러리의 16 KB 페이지 정렬을 빌드 시 검증, manifest 계약 검사 및 JSON 보고서 지원
* `의존성` ONNX Runtime (com.microsoft.onnxruntime:onnxruntime-android) 버전 1.14.0 -> 1.21.1 으로 업그레이드
* `의존성` OpenCV 버전 4.5.3 -> 4.8.0 으로 업그레이드

# v1.0.0

###### 2026/09/01

* `추가` Rapid OCR (PP-OCRv3 Mobile) 플러그인 서비스, 플러그인 ID `rapid-ocr-pp-ocrv3`, 엔진 `rapid-ocr`, 변형 `pp-ocrv3`
* `추가` 공유 OCR AIDL action `org.autojs.plugin.PADDLE_OCR`를 통한 플러그인 발견 및 호출 지원
* `추가` 화면 캡처, 로컬 이미지 파일, 원시 ARGB_8888 이미지 입력에 대해 `ocr.rapid.recognizeText(image)` 텍스트 인식과 `ocr.rapid.detect(image)` 텍스트 감지 지원
* `추가` 텍스트 감지 결과에는 인식된 텍스트, 신뢰도 점수, 경계 상자가 포함됨
* `추가` RapidOcrOnnx 1.2.2의 PP-OCRv3 Mobile ONNX CPU 모델을 포함하고, ONNX Runtime 1.14.0 및 OpenCV Mobile 4.5.3으로 실행
* `추가` 플러그인 정보, 사용 설명, README, CHANGELOG의 다국어 리소스: 스페인어/프랑스어/러시아어/아랍어/일본어/한국어/영어/중국어 간체/홍콩 번체 중국어/대만 번체 중국어
* `개선` `arm64-v8a`/`armeabi-v7a`/`x86_64` 및 `universal` 패키지를 포함한 ABI별 APK 빌드 지원
* `개선` 플러그인 런타임 정보에서 지원되는 ABI 목록 보고
* `개선` 릴리스 APK 파일 이름에 프로젝트 이름, 버전 번호, ABI 변형 포함
* `개선` 릴리스 APK를 별도 디렉터리로 복사하고 각 파일 이름에 CRC32 다이제스트를 추가하는 작업 제공
* `개선` README 레이아웃과 Gradle 플랫폼 버전 관리 방식을 통일
