<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-probe-debugger-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>VS Code, JetBrains IDE 등 DAP 클라이언트에서 스크립트 디버그, 중단점, 단계별 실행, 호출 스택과 변수 보기 지원</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 언어 (Languages)

******

현재 README.md 는 다음 언어를 지원합니다:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ja.md)
- 한국어 [ko] # 현재
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/.readme/README-ar.md)

******

### 소개

******

3-Probe Debugger 는 AutoJs6 의 원격 디버그 플러그인입니다. 기기에서 Debug Adapter Protocol (DAP) 서버를 실행하여, VS Code, JetBrains IDE, Neovim 등 DAP 를 지원하는 편집기에서 기기의 AutoJs6 스크립트를 직접 디버그할 수 있게 합니다: 중단점 설정, 단계별 실행, 호출 스택과 변수 확인, 디버그 콘솔에서 식 평가. Rhino JavaScript, TypeScript (Source Map 으로 원본 소스에 중단점 설정) 와 Node.js 스크립트를 지원합니다.

DAP 서버는 플러그인 자체 프로세스에서 실행되며 AutoJs6 호스트의 디버그 코어를 통해 스크립트 실행을 제어하므로, 어떤 DAP 클라이언트든 연결할 수 있고 특정 편집기에 묶이지 않습니다. AutoJs6 VSCode 확장 1.3.0 부터는 컴퓨터에서 F5 한 번으로 디버그를 시작할 수 있고, 다른 클라이언트는 ADB 포트 포워딩으로 기기의 DAP 포트 8347 에 연결합니다. Node.js 스크립트에는 편집기에 내장된 Node 디버거가 이 플러그인의 Inspector 중계 (포트 8348) 를 통해 연결합니다.

> AutoJs6 6.8.1 (6641) 이상이 필요합니다. Node.js 스크립트를 디버그하려면 Node.js 런타임 플러그인 2.2.0 이상, VS Code 에서 디버그하려면 AutoJs6 VSCode 확장 1.3.0 이상도 필요합니다. 자세한 사용법은 프로젝트 문서 [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts) 와 [3-Probe Debugger](https://supermonster003.github.io/AutoJs6-Documentation/#/threeProbeDebugger) 를 참고하세요.

******

### 기능 하이라이트

******

- 중단점: 줄 중단점, `debugger` 문, 조건부 중단점, 적중 횟수 중단점, 로그 지점, 예외 중단점 (전체 / 처리되지 않음). 스크립트를 불러오기 전에 설정한 중단점은 불러온 뒤 멈출 수 있는 줄로 자동 보정됩니다.
- 데이터 중단점 (1.1.0 부터): 스크립트가 일시 중지된 동안 변수 보기에서 객체 속성, 배열 요소, 변수 (지역, 클로저, 전역) 를 고르면, 그 값이 쓰일 때 쓴 문의 다음 문에서 일시 중지하고 새 값과 쓰기가 일어난 줄을 표시합니다. 조건에서는 쓰인 값을 `$newValue` 로 참조할 수 있고, 적중 횟수는 쓰기 횟수로 세며, 스크립트마다 최대 32 개입니다. 쓰기 때만 일시 중지하고, Rhino 에서 실행되는 스크립트에만 해당하며, 디버그가 끝나면 남지 않습니다.
- 실행 제어: 계속, 일시 중지, 프로시저 단위 실행 / 한 단계씩 코드 실행 / 프로시저 나가기, 세션 다시 시작. 한 스레드가 멈추면 같은 스크립트의 다른 스레드도 기본으로 함께 일시 중지되며, 적중한 스레드만 멈추게 할 수도 있습니다.
- 호출 스택과 변수: 모든 스레드의 호출 스택 (`threads.start` 스레드, 타이머, UI 콜백 포함), 지역 / 클로저 / 전역 범위의 변수 트리. Java 객체를 펼칠 수 있고 변수 값을 수정할 수 있습니다.
- 평가: 조사식, 마우스를 올려 평가, 자동 완성이 있는 디버그 콘솔. 스크립트의 콘솔 출력은 편집기에도 표시됩니다.
- 세 가지 시작 방법: 컴퓨터에서 스크립트를 실행해 디버그, 실행 중인 스크립트에 연결, 또는 스크립트가 시작된 뒤 디버거가 연결될 때까지 대기 (앱의 "디버그 실행" 항목과 스크립트 모듈 `debugging`).
- TypeScript 와 Node.js: TypeScript 스크립트 (TypeScript Engine 플러그인 필요) 는 소스 맵으로 원본 소스에서 중단점과 단계 실행이 가능하고, Node.js 스크립트 (Node.js 런타임 플러그인 2.2.0 이상 필요) 는 디버그 모드로 시작해 첫 줄에서 기다리며 편집기에 내장된 Node 디버거가 연결합니다.
- 하위 스크립트: `engines.execScript` 로 시작한 하위 스크립트는 기본으로 같은 세션에 합쳐집니다. 하위 세션을 지원하는 클라이언트 (VS Code 등) 에서는 하위 스크립트마다 독립 세션을 열 수도 있습니다.
- 클라이언트: AutoJs6 VSCode 확장에서 한 번에 디버그하며 포트 조회와 ADB 포워딩을 자동으로 처리합니다. JetBrains IDE 는 LSP4IJ 의 범용 DAP 구성으로 연결할 수 있고, Neovim (nvim-dap) 등 범용 클라이언트는 주소와 포트로 연결합니다.
- 휴대폰: 플러그인 홈 화면에 디버그 서비스 실행 여부, 연결 방법 (주소, LAN 주소의 QR 코드, adb forward 명령), 열린 세션과 일시 중지된 스레드, 확인을 기다리는 페어링 요청을 표시하고, 시스템이 백그라운드 활동을 제한하면 안내와 계속 실행되게 하는 방법을 보여 줍니다. 스크립트가 일시 중지되면 "계속" 버튼이 있는 알림을 표시하며, 설정에서 포트, 수신 범위, 토큰 모드, 페어링된 컴퓨터, 모양을 바꿀 수 있습니다.
- 연결과 페어링: ADB 전달, LAN 직접 연결, AutoJs6 의 개발 연결로 디버그할 수 있습니다. LAN 의 컴퓨터가 처음 연결하면 휴대폰이 알림 (화면이 꺼져 있으면 전체 화면) 으로 "허용 및 기억 / 이번만 / 거부" 를 묻고, 허용 및 기억한 컴퓨터는 페어링 키로 알아보므로 주소가 바뀌어도 다시 묻지 않습니다. 무인 테스트 기기는 토큰 모드를 쓸 수도 있습니다.

******

### 사용 방법

******

1. [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/releases) 에서 APK 를 내려받아 설치합니다. 모든 ABI가 설치 패키지 하나를 함께 씁니다.
2. AutoJs6 를 내부 버전 6641 (6.8.1) 이상으로 업데이트하고, 플러그인 센터에서 이 플러그인을 활성화한 뒤 (기본은 비활성), AutoJs6 의 서랍 메뉴에서 디버그 서비스를 켭니다.
3. 컴퓨터에서 AutoJs6 VSCode 확장으로 기기에 연결한 뒤 F5 로 현재 스크립트를 디버그합니다. 다른 DAP 클라이언트를 쓸 때는 먼저 `adb forward tcp:8347 tcp:8347` 를 실행한 다음 클라이언트를 `127.0.0.1:8347` 에 연결합니다.

> 플러그인은 Android 7.0 (API 24) 이상 기기를 지원합니다. 유일한 네이티브 라이브러리는 Jetpack Compose의 것이며 16 KB 메모리 페이지에 맞춰 정렬되어 있으므로, 모든 ABI가 패키지 하나를 함께 씁니다. AutoJs6 로 패키징한 앱은 디버그할 수 없습니다.

******

### 디버그 클라이언트 연결

******

VS Code (AutoJs6 VSCode 확장 1.3.0 이상) 에서는 디버거 형식 `autojs6` 을 쓰며, launch.json 이 없으면 F5 로 현재 파일을 바로 디버그합니다:

```jsonc
// .vscode/launch.json (AutoJs6 VSCode extension 1.3.0 or later)
{
    "version": "0.2.0",
    "configurations": [
        { "type": "autojs6", "request": "launch", "name": "Debug current script", "program": "${file}", "stopOnEntry": false },
        { "type": "autojs6", "request": "attach", "name": "Attach to a running script", "waitForTarget": true }
    ]
}
```

범용 DAP 클라이언트는 먼저 ADB 로 포트를 포워딩한 뒤 로컬 주소에 연결합니다. 예를 들어 Neovim (nvim-dap) 에서는 다음과 같습니다:

```lua
-- adb forward tcp:8347 tcp:8347
local dap = require("dap")
dap.adapters.autojs6 = { type = "server", host = "127.0.0.1", port = 8347 }
dap.configurations.javascript = {
    { type = "autojs6", request = "attach", name = "AutoJs6: attach", waitForTarget = true },
}
```

- `launch` 는 기기에서 스크립트를 디버그 모드로 실행하며, 자주 쓰는 속성은 `program`, `stopOnEntry`, `localRoot` / `remoteRoot` 입니다. `attach` 는 실행 중인 스크립트에 연결하며, `targetId` / `targetName` 으로 대상을 고르고 `waitForTarget` 으로 다음에 시작되는 스크립트를 기다립니다.
- `justMyCode` (기본 `true`) 는 단계별 실행이 AutoJs6 내장 모듈로 들어가지 않게 합니다. `stopAllThreads` (기본 `true`) 는 중단점 적중 시 모든 스레드를 멈출지 정합니다. `uiThreadPauseTimeoutMs` (기본 `60000`, `0` 이면 자동으로 계속하지 않음) 는 UI 스레드의 일시 중지 시간을 제한합니다.
- 범용 DAP 클라이언트는 `host` 와 `port` 로 주소를 지정하여 VSCode 확장의 자동 설정을 건너뜁니다. DAP 포트 8347 는 기본으로 기기의 루프백 주소에서만 수신 대기하므로 먼저 ADB 로 포워딩하세요.
- Node.js 스크립트는 편집기에 내장된 Node 디버거 (VS Code 의 js-debug, WebStorm) 가 Inspector 중계 포트 8348 를 통해 디버그합니다. 범용 DAP 클라이언트는 별도로 구성해야 합니다.

******

### 자주 묻는 질문

******

#### VS Code 를 꼭 써야 하나요?

아니요. 플러그인은 표준 Debug Adapter Protocol 을 구현하므로 VS Code, JetBrains IDE (LSP4IJ 경유), Neovim (nvim-dap) 등 DAP 클라이언트가 모두 연결할 수 있습니다. VSCode 확장은 한 번에 디버그하는 기능과 자동 포트 포워딩을 추가로 제공합니다.

#### AutoJs6 로 패키징한 앱을 디버그할 수 있나요?

아니요. 패키징한 앱에는 디버그 코어의 외부 진입점이 없어서 어떤 경우에도 연결할 수 없습니다.

#### 디버그 서비스를 켜면 스크립트가 느려지나요?

디버그 서비스가 켜져 있는 동안 새로 시작한 Rhino 스크립트에는 디버그 후크가 들어가 순수 JavaScript 계산은 약 25% - 57% 느려지지만, 자동화 API 를 호출하는 스크립트는 영향이 거의 없습니다 (측정값은 프로젝트 문서 [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)). 디버그 서비스를 끄면 새로 시작하는 스크립트에 추가 부담이 없습니다.

#### UI 스레드에서 일시 중지하면 앱이 응답하지 않게 되나요?

UI 콜백에서의 일시 중지는 허용되며, 컴퓨터와 휴대폰 알림 모두에 메인 스레드가 일시 중지되었다고 표시됩니다. 기본으로 60초 뒤 자동으로 계속되며, 실행 구성의 `uiThreadPauseTimeoutMs` 로 바꾸거나 끌 수 있습니다.

#### 데이터 중단점을 설정할 수 없는 변수와 무효가 되는 경우는?

getter / setter 속성 (대신 setter 안에 중단점 설정), Java 로 구현된 내장 속성 (배열의 `length` 등), 상수와 읽기 전용 속성, Java 객체, 형식화 배열, Map / Set 항목, Proxy 는 감시할 수 없으며, VS Code 는 이들에 "Break on Value Change" 를 표시하지 않습니다. 지역 변수가 속한 함수가 반환될 때 (그 함수가 중첩 함수를 정의한 경우는 제외), 속성이 삭제되거나 getter / setter 로 바뀔 때, 배열이 짧아지거나 객체가 회수될 때 데이터 중단점은 무효가 됩니다. VS Code 는 이를 회색으로 표시하지 않으며, 중단점 보기에서 해당 줄에 마우스를 올리면 설명이 보입니다. 자세한 내용은 프로젝트 문서 [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点).

#### 휴대폰에 페어링 확인이 나타나지 않나요?

확인은 알림으로 표시되며 화면이 꺼져 있으면 화면을 켜고 전체 화면으로 표시합니다. 알림 권한이 없거나 (Android 13 이상은 플러그인의 알림 보내기를 허용해야 함) 시스템이 알림을 띄우지 않으면 (MIUI / HyperOS 는 새 앱의 플로팅 알림을 기본으로 끔) 플러그인 홈 화면을 열어 답할 수 있습니다. 90 초 안에 답하지 않으면 거부로 처리되고, 같은 주소가 3 번 연속 실패하면 잠시 거부됩니다.

#### 시스템이 AutoJs6 를 종료한 뒤 디버그 서비스가 돌아오지 않나요?

화면이 잠겨 있지 않으면 AutoJs6 가 다시 시작된 뒤 몇 초 안에 디버그 서비스가 돌아옵니다. AutoJs6 가 잠금 화면 뒤나 백그라운드 (예약 작업 등) 에서 시작되면, 다음에 AutoJs6 메인 화면을 열 때 디버그 서비스가 돌아옵니다. 시스템에 덜 종료되게 하려면 플러그인 홈 화면의 "계속 실행되게 하기" 항목에 따라 배터리와 자동 실행을 설정하세요.

#### Node.js 디버거가 중계에 연결하지 못하나요?

Node.js 디버거는 HTTP 로 중계 포트 8348 에 접속합니다. 컴퓨터에 HTTP 프록시가 설정되어 있으면 (예: 환경 변수 `HTTP_PROXY`) LAN 요청이 프록시에 막혀 503 이 돌아올 수 있으니, 휴대폰 주소를 프록시를 거치지 않는 목록 (예: `NO_PROXY`) 에 추가하세요. AutoJs6 VSCode 확장 1.3.0 는 로컬 파이프로 중계에 연결하므로 영향을 받지 않습니다.

******

### 권한과 보안

******

플러그인은 권한 범위를 최대한 좁게 유지합니다:

- 보호된 진입점: 디버그 서비스와 활성화 진입점은 AutoJs6 플러그인 권한 (`org.autojs.permission.PLUGIN`) 으로 보호되어 다른 앱이 직접 호출할 수 없습니다. 플러그인은 플러그인 센터에서 기본으로 비활성 상태입니다.
- 수신 범위: DAP 포트는 기본적으로 기기의 루프백 주소에서만 수신하며 ADB 전달로만 접근할 수 있습니다. 플러그인에서 LAN 수신을 직접 켜면 새 컴퓨터는 처음 연결할 때 휴대폰에서 확인해야 하고, "허용 및 기억" 한 컴퓨터는 페어링 키로 알아보며 (휴대폰에는 키의 다이제스트만 저장), 페어링된 컴퓨터는 언제든지 취소할 수 있습니다. Node.js 중계는 휴대폰 자신과 허용된 컴퓨터만 받아들입니다.
- 토큰 모드: 기본으로 꺼져 있는 "토큰만 확인" 모드는 무인 테스트 기기용입니다. 토큰은 256비트 난수이며 상수 시간으로 비교하고, 연속 실패에는 속도 제한이 걸립니다.
- 로그: 평가한 식, 변수 값, 스크립트 소스, 토큰, 페어링 키는 일반 로그에 쓰지 않습니다.

******

### 아키텍처

******

디버그는 AutoJs6 호스트와 이 플러그인이 나누어 맡습니다:

- 호스트 디버그 코어: AutoJs6 6.8.1 부터 내장된 디버그 코어가 중단점, 스레드 일시 중지, 호출 스택, 변수를 관리하고, 서명 권한으로 보호되는 Binder 계약 `debug-adapter-api` 를 통해 디버그 프록시를 플러그인에 넘깁니다. 호스트 편집기 안의 디버거와 원격 디버그가 이 코어를 함께 씁니다.
- 플러그인: 독립 프로세스 `:debug_adapter` 의 포그라운드 서비스에서 DAP 포트를 수신 대기하고, DAP 요청을 디버그 프록시 호출로 바꾸며, 페어링, 토큰 확인, Node.js Inspector 중계를 맡습니다.
- 연결 경로: 표준 DAP 포트 외에 DAP 메시지를 AutoJs6 개발 연결 (포트 6347 / 7347) 에 담아 전달할 수도 있으므로, VSCode 확장은 포트 포워딩 없이 디버그할 수 있습니다.
- 네이티브 라이브러리와 의존성: 플러그인에는 Jetpack Compose 에서 온 `libandroidx.graphics.path.so` 만 들어 있습니다. DAP 코덱 라이브러리 선정은 로드맵 부록 F 에 기록되어 있습니다.

******

### 플러그인 인터페이스

******

다음 정보는 AutoJs6 호스트와 플러그인 개발자를 위한 것으로, 호스트는 이 식별자들로 플러그인을 발견하고 기능을 협상합니다:

```text
application id: io.github.supermonster003.autojs6.plugin.three.probe.debugger
plugin id: three-probe-debugger
engine: debug-adapter
variant: default
info service: org.autojs.plugin.INFO (category three-probe-debugger)
capability service: org.autojs.plugin.DEBUG_ADAPTER (category debug-adapter), process :debug_adapter
capability contract: debug-adapter-api, contract version 1 (host docs/dev/debug-adapter-protocol-v1.md)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6641
default ports: DAP 8347, Node.js Inspector relay 8348 (loopback only by default)
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 개발 로드맵

******

계획, 설계 결정, 진행 상황은 ROADMAP.md의 체크리스트에 기록되어 있습니다. 체크되지 않은 항목은 구현되지 않았습니다.

- [ROADMAP.md 보기](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/ROADMAP.md)

******

### 릴리스 기록

******

#### v1.1.0

_2026/12/05_

- `기능` 데이터 중단점 (값이 바뀔 때 일시 중지), 객체 속성, 배열 요소, 변수가 쓰인 뒤 스크립트를 일시 중지하는 용도, 조건과 적중 횟수 설정 가능, Node.js 스크립트는 해당하지 않음 (입구: 편집기 변수 보기의 마우스 오른쪽 메뉴, VS Code 에서는 "Break on Value Change") (프로젝트 문서 > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts?id=数据断点))
- `수정` 모양이 AutoJs6를 따르고 시스템 언어나 야간 모드가 AutoJs6와 다를 때, 플러그인 화면을 열거나 화면으로 돌아올 때, 또는 설정에서 모양을 바꾼 뒤 화면이 잠시 시스템 언어와 야간 모드로 표시되던 (검은 화면이 한 번 깜박이는 등) 문제. 이제 설정에서 모양 변경을 확인하면 선택 대화 상자가 닫힌 뒤에 화면이 새로 고쳐지며, 새로 고친 화면 위에 대화 상자가 2초가량 남아 있지 않습니다
- `수정` LSP4J 기반 편집기 (LSP4IJ 플러그인을 쓰는 JetBrains IDE 등) 에서 하위 스크립트마다 따로 세션을 열 때 하위 스크립트의 세션이 "uiThreadPauseTimeoutMs must be an integer" 같은 오류로 시작되지 않을 수 있던 문제 (이런 편집기는 정수 인수를 60000.0 같은 소수로 돌려보내므로, 이제 정수 값의 소수를 정수로 받아들입니다)
- `수정` 편집기에서 단계 실행이나 계속 실행을 한 뒤 스크립트는 이미 다시 멈췄는데 편집기 (JetBrains IDE 등) 가 가끔 실행 중으로 표시되어 변수를 보거나 단계 실행을 이어 갈 수 없던 문제
- `수정` 중계 포트를 거쳐 Node.js 스크립트를 디버그할 때 디버거가 스크립트 목록을 읽은 것과 같은 연결에서 디버그를 시작하면 (Java HttpClient 나 OkHttp 처럼 연결을 재사용하는 네트워크 라이브러리로 만든 디버거 등) 편집기에 디버거가 연결되었다는 안내가 나오지 않고, 스크립트가 끝난 뒤에도 디버거가 스스로 연결을 끊을 때까지 세션이 끝나지 않던 문제
- `수정` 플러그인 모양과 시스템의 밝기 모드가 다를 때 (예: 시스템은 라이트, 플러그인은 AutoJs6를 따라 다크) 콜드 스타트의 시작 화면이 먼저 시스템의 밝기 모드로 표시된 뒤 플러그인 모양으로 바뀌던 문제; 이제 플러그인이 모양을 시스템에도 알리므로 Android 12 이상에서는 설치 후 두 번째 실행부터 시작 화면이 처음부터 플러그인 모양으로 표시됩니다 (Android 11 이하의 시작 화면은 여전히 시스템 모드를 따릅니다). AutoJs6의 야간 모드가 시스템을 따르도록 설정된 경우, 시스템의 밝기 모드를 바꾼 뒤에는 시작 화면도 함께 바뀌며 바꾸기 전의 모드로 표시되지 않습니다
- `개선` 릴리스 기록 페이지를 버전별로 펼치거나 접을 수 있습니다. 접으면 날짜와 분류별 항목 수를 보여 주고, 펼치면 분류 이름을 한 번만 표시하고 그 아래에 항목을 나열합니다. 모두 한꺼번에 펼치거나 접을 수 있으며 열 때는 최신 버전이 펼쳐집니다. 페이지 제목이 "버전 기록"에서 "릴리스 기록"으로 바뀌고 부제목에 플러그인 이름이 표시되며, 설정의 "정보" 섹션과 업데이트 대화 상자에 있는 항목의 이름도 함께 바뀝니다
- `개선` 릴리스 기록 페이지의 링크가 원래 표기 대신 링크 텍스트로 표시되며, 누르면 브라우저에서 열립니다
- `개선` Node.js 스크립트가 디버거를 기다리는 시간을 편집기에서 지정할 수 있습니다 (시작 인수 waitForFrontendTimeoutMs, 최대 10 분, 지정하지 않으면 그대로 30 초). 예를 들어 JavaScript 디버거가 없는 JetBrains IDE 에서 디버그할 때 Chrome 에서 연결할 수 있는 시간이 2 분입니다 (이 인수를 지원하는 AutoJs6 6.8.1 이상 필요, 그렇지 않으면 그대로 30 초)

#### v1.0.0

_2026/12/05_

- `힌트` AutoJs6 6.8.1 (6641) 이상이 필요합니다
- `힌트` 플러그인은 플러그인 센터에서 기본적으로 꺼져 있습니다. 켠 다음 AutoJs6 홈 화면 서랍에서 "디버그 서비스"를 켜야 컴퓨터의 편집기가 연결할 수 있습니다. VS Code 에서 디버그하려면 AutoJs6 VSCode 확장 1.3.0 이상이 필요합니다
- `기능` 디버그 어댑터 (DAP) 서비스, VS Code, JetBrains IDE, Neovim 등의 편집기에서 기기의 AutoJs6 스크립트를 디버그하는 용도 (프로젝트 문서 > [Debug Scripts](https://supermonster003.github.io/AutoJs6-Documentation/#/debugScripts)) _[`issue #62`](https://github.com/SuperMonster003/AutoJs6/issues/62)_
- `기능` 중단점 (조건부, 적중 횟수, 로그 지점, 예외 중단점), 단계 실행, 일시 중지, 호출 스택, 변수 보기와 변경, 조사식, 마우스 올려 평가, 자동 완성이 있는 디버그 콘솔
- `기능` 세 가지 시작 방법: 컴퓨터에서 스크립트를 시작해 디버그, 실행 중인 스크립트에 연결, 또는 "디버그 실행"이나 debugging.waitForAttach 로 디버거를 기다리는 스크립트에 연결
- `기능` TypeScript 스크립트는 소스 맵으로 .ts 소스에서 중단점과 단계 실행 가능 (TypeScript Engine 플러그인 필요, 스크립트에서 debugging 모듈을 쓰려면 0.7.1 이상 필요)
- `기능` Node.js 스크립트 디버그: 플러그인이 중계 포트 (기본 8348) 를 거쳐 편집기에 내장된 Node.js 디버거를 디버그 모드로 시작한 스크립트에 연결하고, 스크립트는 첫 줄에서 디버거를 기다립니다 (Node.js 런타임 플러그인 2.2.0 이상 필요)
- `기능` 하위 스크립트 디버그: engines.execScript 등으로 시작한 하위 스크립트는 기본적으로 같은 디버그 세션에 합쳐지며, 하위 세션을 지원하는 편집기 (VS Code 등) 에서는 하위 스크립트마다 따로 세션을 열 수도 있습니다
- `기능` 컴퓨터의 파일과 휴대폰의 스크립트는 디버그 구성의 localRoot/remoteRoot 로 대응되어 중단점, 호출 스택, 출력 위치가 모두 컴퓨터의 파일을 가리킵니다. 로컬 파일이 없는 내장 모듈은 편집기에서 읽기 전용으로 볼 수 있습니다
- `기능` 세 가지 연결 방법: adb forward 로 휴대폰의 루프백 포트 (기본 8347) 에 연결, LAN 직접 연결, 또는 AutoJs6 의 개발 연결 (VS Code 확장이 휴대폰에 연결되어 있으면 포트 전달도 추가 확인도 필요 없음)
- `기능` LAN 연결의 페어링: 컴퓨터가 처음 연결하면 휴대폰이 "허용 및 기억", "이번만", "거부" 를 묻습니다 (90 초 안에 답하지 않으면 거부). 허용 및 기억한 컴퓨터는 페어링 키로 연결하며 주소가 바뀌어도 다시 묻지 않습니다
- `기능` 페어링 확인은 알림으로 표시되며, 화면이 꺼져 있으면 화면을 켜고 전체 화면으로 표시합니다 (잠긴 휴대폰은 허용하기 전에 잠금 해제 필요). 알림이 나타나지 않으면 플러그인 홈 화면에서도 답할 수 있습니다
- `기능` 수신 범위를 LAN 으로 바꿀 때 알림이 켜져 있는지 확인하고, 꺼져 있으면 알림 허용 또는 알림 설정 열기 입구를 보여 줍니다
- `기능` 무인 테스트 기기를 위한 토큰 모드: 휴대폰에서 묻지 않으며 올바른 토큰을 담은 디버그 구성만 디버그할 수 있습니다. 같은 주소가 3 번 연속 실패하면 잠시 거부됩니다 (30 초부터 최대 15 분)
- `기능` 기본적으로 휴대폰의 루프백 주소 (127.0.0.1) 에서만 수신합니다. Node.js 중계는 휴대폰 자신과 허용된 컴퓨터만 받아들입니다. 플러그인 로그에는 토큰, 페어링 키, 평가한 식을 기록하지 않습니다
- `기능` 플러그인 홈 화면에 디버그 서비스가 실행 중인지 (멈춰 있으면 할 일), 연결 방법 (루프백 주소, LAN 주소와 QR 코드, adb forward 명령, 편집기별 안내), 열린 세션과 일시 중지된 스레드를 표시
- `기능` "페어링된 컴퓨터" 페이지 (취소 가능) 와 설정 페이지 (포트, 수신 범위, 토큰 모드, 모양), 발행 기록과 업데이트 확인. AutoJs6 서랍의 디버그 서비스 "설정" 버튼으로 이 설정을 바로 엽니다
- `기능` 스크립트가 일시 중지되면 "계속" 버튼이 있는 "파일:줄 에서 일시 중지됨" 알림을 표시합니다. UI 스레드가 일시 중지된 동안에는 자동 계속까지의 카운트다운을 표시합니다
- `기능` 시스템이 플러그인의 백그라운드 활동을 제한하면 (HyperOS 가 새로 설치한 앱에 기본으로 그러듯이) 홈 화면에 안내와 "앱 정보" 입구를 보여 주고, "계속 실행되게 하기" 항목에서 HyperOS, ColorOS 등의 배터리와 자동 실행 설정을 설명합니다
- `기능` 런처 아이콘은 적응형 아이콘 (자동/밝게/어둡게) 과 투명 배경 아이콘 중에서 고를 수 있습니다 (입구: 설정 > 런처 아이콘)
- `기능` 화면, 플러그인 센터 설명, 변경 기록을 10 개 언어로 제공
- `기능` 모든 ABI 가 하나의 APK 를 함께 쓰며, 16 KB 메모리 페이지 기기를 지원
- `의존성` Jetpack Compose BOM 2026.09.00 추가 (플러그인 화면)
- `의존성` Activity Compose 1.13.0 추가
- `의존성` AndroidX Core KTX 1.18.0 추가
- `의존성` Kotlin Serialization JSON 1.11.0 추가 (DAP 메시지 코덱)
- `의존성` Navigation Compose 2.10.2 추가 (플러그인 화면 간 이동)
- `의존성` MaterialKolor Material Color Utilities 4.1.1 추가 (테마 색상)
- `의존성` ZXing Core 3.5.4 추가 (LAN 주소의 QR 코드)

##### 더 많은 릴리스 기록은 다음을 참고

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/app/src/main/assets/doc/CHANGELOG-ko.md)

******

### 빌드

******

이 절은 소스에서 플러그인을 빌드하려는 개발자를 위한 것입니다.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest :app:lintDebug
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 라이선스

******

프로젝트 코드는 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/LICENSE)으로 배포됩니다. 서드파티 구성 요소와 데이터는 서드파티 고지에서 확인할 수 있습니다.

- [제3자 고지 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Probe-Debugger/blob/master/THIRD_PARTY_NOTICES.md)

******

### 관련 링크

******

- AutoJs6 프로젝트: https://github.com/SuperMonster003/AutoJs6
- AutoJs6 VSCode 확장: https://github.com/SuperMonster003/AutoJs6-VSCode-Extension
