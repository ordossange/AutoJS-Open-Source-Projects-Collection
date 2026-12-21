******

### 릴리스 기록

******

# v6.8.42

###### 2026/12/05

* `개선` 플러그인 아이콘을 투명 배경의 단색 그림으로 새로 디자인하여 밝은 테마와 어두운 테마 모두에서 잘 보이도록 함
* `개선` 오프라인 문서를 AutoJs6 6.8.1 (마지막 버전)에 맞춰 동기화. Overview 첫머리에 유지 관리 종료 안내를 추가하고 Upgrade to 6.8, Companion Pack, Project Config, Debugging, Debug Scripts, PDF, Xlsx, Alarms, Camera, Video, Audio 등의 장을 추가, 나머지 페이지도 함께 갱신
* `개선` autojs6.com으로 연결되던 링크를 GitHub 주소로 변경함 (해당 도메인은 2027년 3월에 만료됨)

# v6.8.41

###### 2026/11/04

* `개선` 오프라인 문서에 async/await 페이지와 탐색 링크를 포함하고 관련 API 설명을 동기화

# v6.8.40

###### 2026/11/02

* `기능` API 문서: Node.js/Bun/Worker의 ai.agent 작업 제어와 이벤트, 등록된 스크립트의 컨텍스트와 결과, 패키징된 앱의 명시적 승인
* `수정` 오프라인 문서 validator 가 Java/Kotlin Runtime 플러그인의 진입 interface 이름 `AutoJsJvmEntry` 를 이전 제품의 단독 이름으로 더 이상 오인하지 않습니다
* `개선` 3-Block Compose 디자이너 참조 문서: 1.9.0 부터 "대화형 미리보기의 새 기능" (대화상자, 뒤로 키, 일시 중지와 재개, 상태 표시줄과 내비게이션 바 색상, 메인 스레드 점유 한도), "TSX 의 UI 프로젝트" (.tsx 스크립트 안의 JSX 레이아웃 편집, 이벤트 스텁 작성 방식, 대화형 미리보기에서 TSX 실행), "<compose> 컨테이너의 연동 편집" (compose.attach 로 붙인 Compose 인터페이스를 캔버스에서 바로 편집, 컨테이너를 한 번에 추가) 세 절을 추가하고, "미리보기 차이" 표를 미리보기 계약 v4 를 포함한 AutoJs6 와 그 이전 두 열로 나눔

# v6.8.39

###### 2026/10/22

* `기능` Node.js, Bun 및 Worker의 AI 텍스트 생성, 스트리밍, 모델 목록 및 영구 세션, 취소와 3-Stone AI의 패키지 앱별 접근 승인 지원

# v6.8.38

###### 2026/10/21

* `기능` Node.js, Bun 및 Worker의 Flow within/scope 검색 범위 상속, 나침반 탐색 및 결과 투영과 press/swipe/gesture/gestures 오버로드

# v6.8.37

###### 2026/10/21

* `기능` Memory에서 스크립트가 AutoJs6 프로세스의 메모리 진단 데이터를 읽는 memory 모듈을 설명: 메모리 스냅샷, 강제 가비지 컬렉션, 종료 후 회수되지 않은 스크립트 런타임, hprof 힙 덤프 (release 빌드에서는 "스크립트의 hprof 내보내기 허용" 필요) 와 LeakCanary 감시 (Documentation)
* `개선` WebSocket의 exitOnClose 설명 보완: 스크립트가 끝나면 그 스크립트의 연결만 처리하며, exitOnClose 를 호출한 연결은 정상적으로 닫고 나머지 연결은 즉시 끊음 (Documentation)

# v6.8.36

###### 2026/10/21

* `기능` Node.js, Bun 및 Worker의 Flow 고급 클릭, 스크롤, 입력, 목록 수집 및 실제 이벤트 대기, 구독 준비, 스냅샷 검증 및 취소 지원 (Documentation)

# v6.8.35

###### 2026/10/21

* `기능` Node.js, Bun, Worker의 flow 비동기 체인 및 조건/안정성 대기, 분기 취소, 단계 재시도, 호스트 화면 스냅샷 지원

# v6.8.34

###### 2026/10/21

* `개선` 문서 동기화: 메일 계정 연결, 메시지 작업, 첨부 파일 및 메일함 감시, 취소와 Worker 종료 시 정리

# v6.8.33

###### 2026/10/21

* `개선` 문서 - Node.js/Bun/Worker: EPUB 도서 읽기, 리소스 내보내기, 검색 및 이벤트를 지원하는 리더 세션

# v6.8.32

###### 2026/10/20

* `기능` Node.js/Bun/Worker의 speech 음성 인식 및 모델 관리 API로 WAV/PCM, 받아쓰기와 호출어 세션, 모델 설치와 가져오기, 음성 합성 및 취소 시 정리 지원

# v6.8.31

###### 2026/10/20

* `기능` Node.js/Bun/Worker의 음성 합성 API로 엔진과 음성 조회, 읽기, 무음, 오디오 파일 합성 및 작업 이벤트 지원

# v6.8.30

###### 2026/10/20

* `개선` 음성 (Speech) 모듈 참조: 3-Macaw Speech 플러그인이 제공하는 speech 객체 (마이크 받아쓰기, 파일과 PCM 인식, 음성 활동 감지, 호출어, 음성 합성, 모델 관리), 모델 카탈로그와 라이선스, 백그라운드 녹음과 호출어 세션의 일시적 마이크 인계, 오류 코드와 상한, 디지털 어시스턴트, 시스템 음성 입력, 시스템 음성 인식 서비스, VOICE_COMMAND 진입점 계약 및 SpeechSession, SpeechWakeSession, SpeechRecognitionResult, SpeechModelInfo 형식
* `개선` TTS 참조: 3-Macaw Speech 엔진의 음성 이름, 언어 사용 가능 여부, speech.speak 의 음성 선택 규칙; 플러그인 참조: 스크립트 모듈을 제공하는 플러그인 목록

# v6.8.29

###### 2026/10/20

* `기능` Node.js/Bun/Worker의 Java 콜백, 하위 클래스 생성 및 JAR/DEX 로드로 Promise 반환값, 부모 클래스 호출 및 실행 종료 정리 지원

# v6.8.28

###### 2026/10/20

* `기능` Node.js/Bun/Worker의 Java/Android 상호 운용으로 공개 생성자와 멤버, 배열, 정확한 long 값, 명시적 오버로드 및 앱 Context 핸들 지원

# v6.8.27

###### 2026/10/19

* `기능` AutoJs6 스크립트의 스트리밍 Shell API, shell.spawn 및 shizuku.spawn이 반환하는 ShellProcess, Auto.js Pro 호환 파이프 Shell 및 $shell.setDefaultOptions 포함

# v6.8.26

###### 2026/10/19

* `기능` Node.js, Bun 및 Worker의 Android 객체 도우미, Paint, ColorStateList, 테마 색상 및 FileProvider URI 지원
* `기능` Node.js 및 Bun의 영구 달력 및 IntentTask API, 일간, 주간, 월간, 연간, 일회성, 카운트다운 및 브로드캐스트 작업 지원

# v6.8.25

###### 2026/10/19

* `기능` Bun 및 Node.js Worker의 기기 제어와 대화상자 API, 밝기, 음량 및 독립 창 정리

# v6.8.24

###### 2026/10/19

* `기능` Bun 및 Node.js Worker의 호스트 이벤트 및 알림 API, 독립 구독과 알림 정리

# v6.8.23

###### 2026/10/19

* `기능` Bun, Node.js 및 Worker의 호스트 Shell API, 스트리밍 입출력, Shizuku 승인 및 프로세스 정리

# v6.8.22

###### 2026/10/19

* `수정` shell/shizuku 프로세스 타입 선언과 자동 완성 누락, 이벤트 인수 및 파이프 Shell 생성자 포함

# v6.8.21

###### 2026/10/19

* `기능` Bun 및 Node.js Worker 센서 샘플링과 구독 API, 취소 및 리스너 자동 해제

# v6.8.20

###### 2026/10/19

* `기능` Node.js Worker 및 Bun의 database/sqlite API, 매개변수 쿼리, 트랜잭션 및 데이터베이스 영속성 지원

# v6.8.19

###### 2026/10/19

* `기능` Bun 파일 및 영구 저장소 API, 별도의 호스트 파일 권한과 Node.js 저장소 공유 지원

# v6.8.18

###### 2026/10/19

* `기능` Bun 접근성, 앱 작업 및 클립보드 API를 Node.js 인터페이스에 맞추고 개별 권한과 패키징 앱 지원

# v6.8.17

###### 2026/10/18

* `기능` Node.js/Bun WebView 화면 공유 어댑터, 포그라운드 서비스 녹음 및 네이티브 백그라운드 카메라 녹화, Node Worker 지원

# v6.8.16

###### 2026/10/18

* `기능` WebView getUserMedia/MediaRecorder 오디오 및 비디오 스트리밍, 페이지 Promise 대기, 명시적 Android 미디어 권한 요청 및 Worker 수명 주기 관리

# v6.8.15

###### 2026/10/18

* `기능` Node.js/Bun: WebView 동영상 촬영과 전면 AAC/M4A 오디오 녹음, 미디어 옵션, 선택 대기 시간 설정 및 임시 파일 정리

# v6.8.14

###### 2026/10/18

* `기능` Node.js/Bun: WebView 원본 크기 사진 촬영, 저장 및 디렉터리 선택, 문서 바이트 읽기, blob/data 분할 다운로드와 선택한 위치로 출력

# v6.8.13

###### 2026/10/18

* `기능` Node.js/Bun: WebView HTTP(S) 다운로드, 시스템 파일 선택, 비동기 WebViewClient/WebChromeClient 콜백 및 네이티브 탐색과 리소스 규칙

# v6.8.12

###### 2026/10/18

* `기능` Node.js/Bun: WebView 페이지 로딩과 JavaScript 반환값, Drawer 패널, Toolbar 탐색과 메뉴, ViewPager 페이지 및 비동기 네이티브 이벤트

# v6.8.11

###### 2026/10/18

* `기능` Node.js/Bun에서 일반 XML 양식과 레이아웃, 네이티브 View 비동기 속성, 순차 대입, 오류 복구 및 Worker 호출 지원

# v6.8.10

###### 2026/10/18

* `기능` Node.js/Bun에서 실행 소유 View 핸들, 비동기 AndroidView 팩터리, XML Compose 컨테이너 연결, Worker 종료 시 정리 및 패키징 앱 지원

# v6.8.9

###### 2026/10/18

* `기능` Node.js/Bun UI 및 Compose에서 기본 레이아웃, 데이터 구성 요소, 반응형 상태, 창 이벤트, 개별 권한 및 자동 창 정리 지원

# v6.8.8

###### 2026/10/17

* `기능` Node.js/Bun images에서 고급 필터, 색 공간 변환, 다중 색상 검색, 원 검출, 유사도 지표 및 URL 로드 지원
* `기능` Node.js/Bun images에서 SIFT/ORB 특징 추출과 매칭, 장면 좌표와 ObjectFrame 기하 정보 및 실행별 Mat/특징 핸들 관리 지원
* `기능` Node.js/Bun images에서 PNG 양자화와 압축, 품질/메모리 지표, 바이너리 결과 및 파일 디스크립터 출력 지원

# v6.8.7

###### 2026/10/17

* `기능` Node.js 메인 스레드와 Worker에서 H.264 MP4 화면 녹화, 마이크/재생/혼합 AAC 오디오, 녹화 중 동시 스크린샷 및 Worker의 미저장 녹화 정리 지원 (API / TypeScript / Ace)

# v6.8.6

###### 2026/10/17

* `수정` README 문서 소스 커밋이 패키지의 출처 기록과 일치하지 않는 문제
* `개선` Bun screenRecorder에서 H.264 MP4 녹화, 선택적 마이크/앱 재생/혼합 AAC 오디오 및 녹화 중 화면 캡처 지원, 별도 오디오 허용과 취소 정리 포함 (API documentation)
* `개선` Bun screenRecorder에서 별도 허용, 고정 출력 크기, 명시적 마무리 및 취소 정리를 갖춘 무음 H.264 MP4 화면 녹화 지원 (API documentation)
* `개선` Node.js Worker에서 pinyin, pinyin4j, 콘솔 창 및 좌표 변환 지원, 부모 실행 상태 공유와 네이티브 출력 스트림 유지 (API documentation)
* `개선` Bun 화면 캡처 승인 및 Node.js Worker OpenCC/이미지 모듈에 대한 런타임 API 문서
* `개선` Node.js와 Bun의 OpenCC 및 이미지 API 문서, 비동기 핸들, 픽셀 형식, 권한과 전송 한도 포함
* `개선` Rhino speech API 참조: 인식, 깨우기와 받아쓰기 세션, 음성 활동 감지, 합성 및 speech.models 관리
* `개선` 비동기 병음, 콘솔 제어, 화면 좌표 및 편집기 선언 범위를 설명하는 Node.js와 Bun 런타임 API 안내
* `개선` Installer 출처/패키지 접두사별 프로필, 명시적 옵션 우선 및 세 가지 null 재설정, sourceDeleteRequested와 일괄 공유 소스 보존. 호스트 5312+ 및 호환 플러그인 필요
* `개선` 선택자 minDepth/maxDepth/minIndexInParent/maxIndexInParent 메서드 설명 및 오프라인 검색 색인
* `개선` 3-Block Compose 전체 API 참조: 노드와 상태, Modifier, 테마, 세션과 플로팅 창, 컴포넌트 속성과 이벤트, 스레드 규칙, 접근성 및 패키지 앱
* `개선` 3-Block Compose TSX: TSX는 `<compose.Column>`, `<compose:Text>`, 노드 팩토리 참조, Fragment, 슬롯 및 반응형 콜백을 지원합니다. 하나의 트리에서 Compose와 기존 XML 노드를 혼합할 수 없습니다
* `개선` Terminal 모듈 참조: 3-Shell Terminal 플러그인의 동기 및 비동기 세션, 출력 이벤트, npm 스크립트, 권한과 수명 주기, 그리고 TerminalSession, TerminalOpenOptions, TerminalError 형식
* `개선` colors 모듈 참조: OKLab/OKLCH 변환, 대비 조정, 조화색, 색조 단계, 파생 색상, 야간 대응색, 색각 이상 시뮬레이션, 이미지 주요 색상 추출, oklab 색상 감지 알고리즘 및 colors.theme 테마 색상 제어
* `개선` 플러그인 센터 아이콘에 Icon Studio에서 조정한 크기, 위치, 밝은 이미지와 어두운 이미지 및 원형 배경을 적용하고 재생성 가능한 원본과 매개변수를 유지
* `개선` Android 앱 정보 아이콘에 Icon Studio의 그림과 밝은 배경 및 어두운 배경을 사용하고 플러그인 센터의 투명 그림과 기존 런처 옵션을 유지
* `개선` 3-Block Compose: XML `<compose>` 컨테이너와 compose.attach로 UI 페이지나 기존 플로팅 창에 독립적인 Compose 세션을 삽입합니다. compose.AndroidView는 기존 Android View 또는 동기 팩토리가 반환하는 View를 표시합니다
* `개선` 3-Block Compose 참고 문서에 독립 대화상자와 하단 시트, 취소 규칙, 오버레이 권한 및 세션 수명 주기 설명 추가
* `개선` 3-Block Compose V2 구성요소 참조 문서에 제어 상태, 이벤트, 포커스 및 스크롤 명령, 사용 조건과 호환성 포함
* `개선` device API 참고 문서: device.getAndroidId가 useSystemId 불리언 매개변수를 지원하며, Android 8.0+에서 Shizuku/Root로 앱이 실행되는 Android 사용자의 시스템 값을 읽음. 권한 또는 읽기 실패 시 예외를 발생시키고 이전 시스템에서는 매개변수를 무시
* `개선` AutoJs4 런타임 참고 문서: AutoJs4 Runtime 플러그인의 용도, 설치와 독립 권한, 파일 관리자의 "AutoJs4로 실행" 항목으로 .js / .auto 파일과 프로젝트 폴더를 실행하는 입구, 로그 전달과 작업 중지, 실행 제한 및 차이 보고 방법
* `개선` AutoJs4 런타임 참고 문서: "AutoJs4로 실행하고 비교" 비교 모드를 추가하여 두 번의 실행 흐름, 시작과 종료 행 및 접두사 제거 규칙, 결과 페이지의 요약과 차이 표시, issue 템플릿 복사 및 120초 제한 시간을 설명
* `개선` AutoJs4 런타임 참고 문서: "com.stardust 호환 클래스" 절을 추가하여 com.stardust 접두사 클래스 이름이 AutoJs6 구현에 어떻게 매핑되는지 (완전 매핑, 부분 매핑, 더 이상 제공하지 않음), 이름이 바뀐 매핑이 importClass 전역 이름에 미치는 영향, Class.forName은 매핑 대상이 아님을 설명
* `개선` 3-Block Compose 디자이너 참조 문서: 플러그인에 내장된 비주얼 디자이너의 진입점과 프로젝트 파일, 편집 화면의 캔버스 / 개요 / 속성 / 상태 / 구성요소 팔레트, 세로 및 가로 화면 배치와 초안, 인식되는 스크립트 하위 집합과 왕복 규칙, AutoJs6 편집기와의 양방향 전달, 가져온 원본에 다시 쓰기와 다시 가져오기, 미리보기 상태와 조작 미리보기 및 실제 실행과의 차이, TSX 프로젝트 (TypeScript Engine 으로 분석, 없으면 읽기 전용), 조작 미리보기 샌드박스에서의 JavaScript 프로젝트 스크립트 실행과 콘솔 (Android 8.0 이상), UI (XML) 프로젝트 (1.6.0 부터: ui 모드 스크립트 XML 레이아웃의 제자리 편집, AutoJs6 미리보기 서비스가 그리는 캔버스, 핸들러 스텁과 바인딩 패널), 현재 제한 사항; 1.7.0 부터 UI (XML) 프로젝트의 대화형 미리보기에서 AutoJs6 가 스크립트 전체를 실제로 실행하며 (Android 13 이상), 미리보기에서 UI 스크립트 실행에 관한 절 (조건, 중지 규칙, 콘솔, 실제 실행과의 차이) 을 추가; 1.8.0 부터 "미리보기 차이" (미리보기와 AutoJs6 실행에서 동작이 다른 코드) 와 "XML 파일과 폴더 프로젝트" (리터럴 경로로 참조하는 XML 레이아웃 파일, XML 파일로 저장 / 새 XML 파일, project.json 이 있는 폴더 프로젝트, zip 가져오기와 내보내기, AutoJs6 에서 실행과 가져오기, 외부 문서의 폴더 접근, 미리보기의 프로젝트 파일, Android XML 편집과 검사) 두 절 추가
* `개선` Android XML 속성 참조: 네이티브 Android XML UI 레이아웃에서 각 View 클래스가 설정할 수 있거나 없는 android: / app: 속성, 값 형식, 열거와 플래그 이름, 처음 지원 API 와 설정 방식, 각 부모 레이아웃이 받는 레이아웃 매개변수; 사용자 인터페이스 참조에 프로젝트 리소스 (res/ 폴더, 한정자 폴더와 vector 드로어블) 추가
* `개선` [API 참조](https://supermonster003.github.io/AutoJs6-Documentation/#/documentation): 누락된 Files 및 RootAutomator 멤버, 색상 결과 배열, WebView 컨텍스트와 선택적 인수 오버로드를 보완하고 바이트 추가 및 스와이프 인수와 좌표 배율 설명을 수정, setScaleBases 실패 시 기준값과 설정 가능 상태가 유지되는 동작 및 기준값 setter의 정수 변환 규칙 설명
* `개선` 갤러리 (Gallery) 모듈 참조: 3-Maple Image 플러그인이 제공하는 gallery 객체 (이미지 선택, 뷰어 세션, 편집, UI 없는 변환), AutoJs6 가 파일을 읽고 쓰는 경계, 사진 접근 권한, 오류 코드 및 GalleryViewSession 형식
* `개선` files.batchRename 참조: Batch Rename 플러그인이 제공하는 일괄 이름 바꾸기. 계획 미리 보기와 항목별 제외, 실행, 실행 취소와 배치 기록, 옵션과 치환 변수, 충돌 정책, 결과 객체와 오류 코드
* `개선` plugins.tools 참조: AutoJs6 플러그인이 스스로 설명하는 도구. 도구와 제공자 목록, 동기 및 비동기 호출, 이미지 / 파일 인수와 출력 파일, 결과 객체와 오류 포함

# v6.8.5

###### 2026/10/02

* `개선` AI Agent 문서 1.2.0: 선택한 로컬 또는 외부 MCP 서버 도구와 서버별 위험 설정, 기본적으로 꺼진 mcp 그룹
* `개선` 3-Stove Agent 필요 시 연결 문서 동기화: 플러그인 센터의 통합 활성화, 최초 설치 자동 활성화와 비활성화 선택 유지, 최초 동기 연결을 기다리는 작업 스레드, 비동기 조회, 읽기 전용 status와 작업 재실행 금지
* `개선` installer / $installer 스크립트 API, 동기 및 비동기 설치, 세션 이벤트, 소스 검사, 제거 및 권한 방식, 기본 상호작용과 취소 동작
* `개선` installer P8: Dhizuku 승인, notification 설치, preferred/persistent 기본 모드 및 플러그인 기능 제한
* `개선` 설치 관리자의 영구 기본값 조건 명확화: Dhizuku API 26-33, user 0의 Root/system 권한, 자동 권한 선택, 로컬 설정 기록 및 확인되지 않은 쓰기
* `개선` Installer 고급 옵션, 소유권과 DexOpt 관찰 결과, optimizing 단계, V3 지원 확인 및 로컬 서명/차단 목록 조건

# v6.8.4

###### 2026/09/26

* `개선` AI Agent 1.1.0 개발 버전의 script_dynamic 그룹, 소스별 확인, 비공개 소스 기록 및 시스템 파일 선택기를 통한 등록 스크립트 저장 절차 문서화

# v6.8.3

###### 2026/09/25

* `개선` Agent 1.0.0의 Android 및 호스트 요구 사항, 3-Stone AI 모델 목록과 텍스트/OCR 관찰을 설명하고 문서 콘텐츠 6.8.0과 플러그인 릴리스 버전을 분리
* `개선` Agent 전역 도구 그룹, 신중 모드, 기본 예산과 프로토콜 상한 및 프리셋과 개별 작업의 제한 규칙 동기화
* `개선` Agent 환경설정 메모리, 개별 확인, 범위 내 조회, JSON 가져오기/내보내기와 자동 주입 및 메모리 도구의 차이를 동기화
* `개선` Agent 이름 있는 프리셋, 기본값과 모델 선택, 고정 문맥 병합 및 도구, 예산, 확인, 스크립트 경로, 메모리 범위 제한 동기화
* `개선` ai.agent API, AgentRun 수명 주기, 질문과 확인, 예산, 등록 스크립트 결과, 예제 3개 및 오프라인 검색 색인 동기화
* `개선` 전자책 (EPUB) 참조 문서와 오프라인 검색 색인을 동기화하여 Readium EPUB Reader 플러그인의 epub 전역 객체, EpubBook 의 메타데이터, 목차, 읽기 순서, 본문 추출, 표지와 리소스 내보내기 및 전문 검색, EpubReaderSession 의 이벤트, 제어 메서드와 읽기 환경설정, EpubLocator 위치 객체 및 EpubError 오류 코드를 수록
* `개선` 전자책 (EPUB) 참조 문서와 오프라인 검색 색인을 동기화하여 Readium EPUB Reader 플러그인 1.1.0 의 하이라이트와 메모 (EPUB 계약 버전 2) 를 보강: EpubBook#annotations 와 편의 계층 epub.annotations, EpubReaderSession 의 highlight 이벤트 및 EpubLocator 의 전달 위치

# v6.8.0

###### 2026/09/19

* `수정` 오프라인 문서 validator 가 공개 Node bridge method 이름 `callAutoJs` 를 이전 제품의 단독 이름으로 더 이상 오인하지 않습니다
* `수정` 공유 빌드 플러그인 1.8.3을 통해 AGP 9.1의 SDK XML v4 파싱 경고 및 JVM 단위 테스트 조립 작업에서 APK 네이티브 라이브러리 정렬 검사가 잘못 실행되는 문제 해결
* `개선` 좌표 클릭 API, 무제한 시도를 위한 maxAttempts 기본값 0, Flow 오류 작업 스택과 콘솔 출력 및 오프라인 검색 인덱스 동기화
* `개선` Flow 선택적 단계, 횟수와 시간이 제한된 반복, 체인 내 후보 검색과 클릭, 컬렉션 안정 스냅샷 및 기본값 설명을 동기화하고 오프라인 검색 인덱스 업데이트
* `개선` 로컬 네트워크 권한 문서와 오프라인 검색 색인을 동기화하여 Android 17 / targetSdk 37 조건, 비동기 권한 허용, 재시도 및 네이티브 Socket / MQTT 와 플러그인 권한 경계 설명
* `개선` `device.pageSize` 참조 문서와 오프라인 검색 인덱스를 동기화하고 바이트 단위, 읽기 전용 속성 및 실행 환경과 네이티브 라이브러리 호환성의 차이를 설명
* `개선` OCR 참조 문서와 오프라인 검색 색인을 동기화하고 엔진 자동 선택, 실시간 모드 읽기, tap 초기화, 호출별 옵션 및 사용 가능한 플러그인이 없을 때의 동작 보완
* `개선` MediaInfo 참조와 오프라인 검색 인덱스를 동기화하고 기존 `read`와 버전이 지정된 `snapshot`의 경계, 플러그인 snapshot v1/v2 schema 협상, 경량 `capabilities`, 동적 v2 track 및 엔진 정보를 추가
* `개선` Pinyin 참조 문서와 오프라인 검색 인덱스를 동기화하고 호출 단위 `customDictionary` 발음 재정의, 완성된 `compare`/`compact`, 명시적 `pinyin` capability 가 있는 `autojs6:bridge.callAutoJs` 를 통한 Node.js 접근을 추가
* `개선` Image Quantization v4 참조와 오프라인 검색 색인을 동기화하여 구성 가능한 픽셀 및 작업 메모리 예산, 형식화된 리소스 한도 진단, 계산된 최대 메모리 지표, 명시적 요청 또는 스크립트 종료 시 취소를 추가
* `개선` 플러그인의 versionName을 대상 AutoJs6 문서 버전과 일치시키고, 문서 동기화 성공 시 두 프로젝트의 build/versionCode를 각각 자동으로 1 증가
* `개선` 내장 AutoJs6 6.8.0 문서와 오프라인 검색 인덱스를 업데이트하여 YOLO 객체 탐지 Preview API, 정확한 공급자 설정, 모델 프로필, 결과 유형 및 안정적인 오류 코드 반영
* `개선` 내장 AI 참조 문서를 보완하여 플러그인 모델 검색, 공식/정확한 구성 요소 선택기, 다중 역할 메시지 기록, 생성 제어, 정확한 사용량 및 스트리밍 페이로드, 전체 라우팅 예제 반영
* `개선` 내장 AI 참조 문서와 오프라인 검색 색인을 확장하여 영구 `ai.session` Conversation API, 고정 세션 제어, 턴마다 새 프롬프트 하나만 전달하는 수명 주기 규칙, 기능 검색 및 명시적 리소스 해제 의미를 반영
* `개선` 내장 AI 참조 문서와 오프라인 검색 색인을 확장하여 `structuredJson`/`responseSchema` 기반 네이티브 JSON Schema 제약 출력, 영구 세션 고정 schema, JSON 텍스트 반환 및 실패 규칙을 반영
* `개선` 내장 AI 참조 문서와 오프라인 검색 색인을 확장하여 명시적 CPU/GPU/NPU backend profile, `ai.catalog` 기기 가용성과 안정적 사용 불가 사유, 영구 세션 고정 backend, GPU 호환성 제한 및 fallback 금지 계약을 반영
* `개선` 공개되지 않은 모든 AI 목록/구성 확인 API를 통합 `ai.catalog` 대상 디렉터리, `target` 정확 라우팅, 완전한 응답/세션 메타데이터, 폴백 없는 안정 오류로 직접 교체하고 온라인/오프라인 자산을 동기화
* `개선` 내장 runtime 참조와 오프라인 검색 인덱스를 확장하여 검증된 mapping/seeds/usage/retrace metadata 내보내기를 위한 6개 `loadJarWithR8` 오버로드와 프로토콜 1.1 `retraceR8Stack` API, 출처 결합 및 fallback 없는 fail-closed 동작을 추가
* `개선` README 레이아웃과 Gradle 플랫폼 버전 관리 방식을 통일
* `개선` MediaInfo 참조 문서와 오프라인 검색에 streamNumber, countGet, infoKind 및 원본 경로 동작을 반영
* `개선` 빌드 시 의도하지 않은 네이티브 의존성을 거부하고 JSON 보고서 생성
* `개선` 메일 (Mail) 참조 문서와 오프라인 검색 색인을 동기화하여 Angus Mail 플러그인의 mail 전역 객체, MailClient 의 송수신, 검색, 첨부, 플래그, 폴더 및 감시 메서드, MailMessage, MailAccountOptions 와 제공자 프리셋, MailSearchQuery 및 MailError 오류 코드를 수록

# v6.8.2

###### 2026/09/15

* `개선` compileSdk 와 targetSdk 를 37 (Android 17) 로 올리며, 플러그인 동작은 새 대상 버전의 영향을 받지 않음

# v6.8.1

###### 2026/09/14

* `개선` requiresSharedStorage, 권한 거부, 설정 복귀 및 실행 아이콘 복원을 포함한 패키징 앱의 저장소 안내 문서 동기화
* `개선` Media3 음악 서비스, 스크립트 재생 소유권, 작업 스레드 준비, 알림 제어 및 패키징 앱 권한에 대한 Media 문서와 검색 색인 동기화
* `개선` Pangu 참조 문서와 검색 인덱스를 동기화하여 내장 pangu.js 10.1.0, 전역 접근, 텍스트 간격 처리 및 검사를 설명
* `개선` HTTP isInsecure / insecure의 요청별 적용 범위, 공유 클라이언트 설정, 인증서 신뢰, CT, ECH 및 로컬 네트워크 권한 설명 동기화
* `개선` Media, Device, TTS, Settings 참조에 Android 17 백그라운드 오디오 조건, 알림 없는 차단, 앱이 표시된 상태에서의 복구 및 TTS 엔진 프로세스 범위 반영
* `개선` 릴리스 서명 설정, 예상 APK 구성 및 문서 재생성 결과 검증

# v1.0.1

###### 2026/07/25

* `개선` 고정 콘텐츠 지문 기준을 현재 문서 자산에서 자동 생성되는 콘텐츠 메타데이터와 인벤토리로 대체하여 자산을 직접 업데이트할 수 있도록 변경
* `개선` AutoJs6 공식 Markdown 소스에서 오프라인 문서를 생성하고 동기화하여 온라인 및 오프라인 콘텐츠의 일관성 유지
* `개선` 내장 문서를 AutoJs6 API 참조 형식으로 통일하고, 현재 제품명, JavaScript 변수 선언, 로컬 타입 링크, 미완성 섹션 안내 및 ASCII 문장 부호를 표준화
* `개선` 제목과 본문을 대상으로 하는 전체 텍스트 검색 및 일치하는 섹션으로 바로 이동하는 기능으로 오프라인 문서 탐색 환경 개선

# v1.0.0

###### 2026/07/23

* `기능` 계약 버전 1 검색과 단일 universal APK를 제공하는 독립 AutoJs6 6.6.4 오프라인 문서 콘텐츠 플러그인 출시
* `기능` 161개 문서 파일, 현지화된 플러그인 메타데이터 및 완전한 Apache-2.0, GPL-3.0, MIT, OFL-1.1 고지 포함
* `개선` 정규 콘텐츠 지문, 계약 메타데이터, 알려진 끊어진 링크 기준, 단일 universal APK, `lib/*.so` 페이로드 부재 및 라이선스 자산을 위한 JVM 및 APK 검사 추가
* `개선` 바이트 단위 문서 콘텐츠의 정확한 AutoJs6 소스 커밋과 소스 경로 기록
