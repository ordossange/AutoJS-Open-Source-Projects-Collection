<!--suppress HtmlDeprecatedAttribute -->

<div align="center">
  <p>
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/ktsample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="ktsample" border="0" width="96" />
    &nbsp;&nbsp;
    <img src="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/javasample/src/main/res/mipmap-xxxhdpi/ic_launcher.png?raw=true" alt="javasample" border="0" width="96" />
  </p>

  <p>AutoJs6 스크립트와 MCP에 자체 도구를 추가하는 서드파티 플러그인 샘플 (Kotlin 및 Java)</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE"><img alt="License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Third-Party-Tool-Sample?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 언어

******

이 README는 다음 언어로 제공됩니다:

- [简体中文](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/README.md)
- [繁體中文 (香港)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣)](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-zh-Hant-TW.md)
- [English](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-en.md)
- [Français](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-fr.md)
- [Español](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-es.md)
- [Русский](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ru.md)
- [العربية](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ar.md)
- [日本語](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ja.md)
- [한국어](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/.readme/README-ko.md) [현재]

******

### 소개

******

플러그인 도구 계약 v1부터 Android 앱은 [AutoJs6](https://github.com/SuperMonster003/AutoJs6)를 전혀 변경하지 않고도 도구를 추가할 수 있습니다: 플러그인은 도구 카탈로그에 각 도구 (이름, 설명, 매개변수, 위험 수준)를 기술하고, AutoJs6는 도구를 나열하고 모든 호출을 검사한 뒤 전달합니다. 스크립트는 `plugins.tools`를 통해, AI 클라이언트는 [MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)를 통해 도구를 호출합니다. 이 저장소는 그러한 플러그인의 완전하고 실제로 동작하는 예제이자, 직접 플러그인을 작성하기 위한 가이드입니다.

같은 세 가지 도구를 구현한 두 모듈이 들어 있습니다: `ktsample`는 Kotlin으로, `javasample`는 Java로 작성되었습니다. 둘 다 계약 라이브러리의 선택적 기본 클래스인 `PluginToolProviderService`를 기반으로 하며, Maven Central과 Google의 공개 라이브러리만 사용합니다.

APK는 AutoJs6 공식 플러그인의 인증서가 아닌 자체 키로 서명됩니다. 따라서 AutoJs6는 이들을 다른 서드파티 플러그인과 똑같이 취급합니다: 플러그인 센터에 표시되고, 그곳에서 승인하기 전까지는 사용되지 않으며, 도구는 직접 켜기 전까지 MCP에서 꺼진 상태로 유지됩니다. 이 샘플은 이 전체 과정을 보여 줍니다.

******

### 요구 사항

******

- AutoJs6 6.8.0 이상 (플러그인 도구 계약 v1, 그리고 도구만 제공하는 플러그인을 플러그인 센터에서 발견하는 기능)
- Android 7.0 (API 24) 이상
- 빌드: JDK 17 이상, Android Gradle Plugin 9.x, compileSdk 36 이상; Kotlin 코드에는 Kotlin 2.1 이상

******

### 도구

******

| 도구 | 위험 수준 | 기능 |
|---|---|---|
| `hash` | `readonly` | 파일의 MD5, SHA-1, SHA-256 다이제스트를 계산합니다 (파일 매개변수, 복사 없이 디스크립터로 읽음) |
| `thumbnail` | `write` | 이미지 파일 또는 현재 화면을 축소하여 PNG 파일로 기록합니다 (이미지 매개변수와 파일 출력) |
| `split` | `write` | 텍스트 파일을 N줄 단위의 조각으로 나누어 디렉터리에 기록하고, 이미 있는 조각은 건너뜁니다 (디렉터리 출력) |

AutoJs6는 도구 이름을 `<short name>_<tool>` 형식으로 짓습니다: Kotlin 모듈은 `ktsample_hash`, `ktsample_thumbnail`, `ktsample_split`을 제공하고, Java 모듈은 같은 도구를 `javasample_` 접두사로 제공합니다. MCP 클라이언트에서는 `mcp__autojs6__ktsample_hash` 등으로 보입니다.

******

### 빠른 시작

******

- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)에서 `ktsample` 또는 `javasample` (또는 둘 다)를 설치하거나, APK를 직접 빌드합니다 (아래 참조).
- AutoJs6 > 플러그인 센터를 열고 플러그인을 켠 뒤 승인합니다. 그 전에는 AutoJs6가 서드파티 플러그인에 바인딩하지 않습니다.
- 스크립트에서, 또는 MCP Server를 통해 AI 클라이언트에서 도구를 호출합니다.

스크립트에서 (경로는 스크립트의 작업 디렉터리 기준 상대 경로):

```js
// Kotlin 모듈의 도구
console.log(plugins.tools.list().filter(tool => tool.shortName === 'ktsample').map(tool => tool.name));

// 읽기 전용 도구: result는 도구의 JSON 객체
let hash = plugins.tools.call('ktsample_hash', { file: 'notes.txt' });
console.log(hash.result.sha256);

// 이미지 매개변수 ('screen' 또는 경로)와 원하는 경로에 기록되는 파일 출력
plugins.tools.call('ktsample_thumbnail', { image: 'screen', maxSize: 320 }, { outputs: { thumbnail: 'screen-thumb.png' } });

// 디렉터리 출력: 조각은 디렉터리에 저장됨; overwrite: true를 전달하지 않으면 기존 조각은 유지됨
let split = plugins.tools.call('ktsample_split', { file: 'big.log', linesPerFile: 500 }, { outputs: { parts: 'big-log-parts' } });
console.log(split.text);

// 도구가 보이지 않나요? 제공자 목록이 이유를 알려 줍니다 (비활성화, 미승인, 카탈로그 거부...)
console.log(plugins.tools.providers());
```

MCP Server에서는 서드파티 플러그인의 도구가 설정에서 켜기 전까지 꺼져 있습니다. 그 설명이 작성자가 쓴 그대로 AI 모델에 전달되기 때문입니다. `readonly` 도구는 플러그인의 스위치를 따릅니다; `write` 도구는 기본적으로 꺼져 있는 두 번째 스위치의 보호를 받습니다.

******

### 직접 도구 플러그인 작성하기

******

아래 단계는 Kotlin 모듈을 따라갑니다; Java 모듈은 같은 작업을 Java로 수행합니다. 전체 규칙은 [프로토콜 문서](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md)에 있습니다.

#### 1. 계약 라이브러리 추가

이 라이브러리에는 Binder 계약, 상수, `PluginToolProviderService`가 들어 있습니다. `autojs6-common-plugin-api` (`PluginInfo`용)와 Kotlin 표준 라이브러리를 함께 가져오며, `minSdk` 24 및 `compileSdk` 36 이상이 필요합니다.

```kotlin
dependencies {
    implementation("io.github.supermonster003:autojs6-plugin-tool-api:1.1.0")
}
```

AutoJs6 소스에서 라이브러리를 로컬 저장소로 게시한 뒤 Gradle 속성 `autojs6.pluginApiRepo`가 그 저장소를 가리키도록 해서 사용할 수도 있습니다 ([계약 라이브러리 게시](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) 참조); 이 저장소는 이미 `settings.gradle.kts`에서 이 속성을 읽습니다.

#### 2. 제공자 서비스 내보내기

`org.autojs.plugin.TOOL_PROVIDER` 액션에 대한 내보낸 서비스 하나를 두고, AutoJs6만 바인딩할 수 있도록 `org.autojs.permission.PLUGIN` 권한으로 보호합니다. 그 밖에는 필요한 것이 없습니다: AutoJs6는 도구만 제공하는 플러그인을 플러그인 센터에 표시하며, 이름과 버전은 `createPluginInfo`에서, 설명은 문자열 리소스 `plugin_description`이 있으면 그것에서 가져옵니다.

```xml
<service
    android:name=".SampleToolProviderService"
    android:exported="true"
    android:permission="org.autojs.permission.PLUGIN">
    <intent-filter>
        <action android:name="org.autojs.plugin.TOOL_PROVIDER" />
    </intent-filter>
</service>
```

선택 사항이지만 권장: ColorOS 같은 일부 시스템은 한 번도 실행되지 않은 앱에 대한 바인딩을 거부합니다. `org.autojs.plugin.action.WAKE` 액션에 대한 보이지 않는 액티비티를 추가하면 (이 저장소의 `WakeActivity`와 매니페스트 참조), AutoJs6가 이를 한 번 시작하여 플러그인을 깨웁니다.

#### 3. 카탈로그에 도구 기술

카탈로그는 JSON 문서입니다; 이 샘플은 이를 `src/main/assets/catalog.json`에 둡니다. 발췌:

```json
{
  "shortName": "ktsample",
  "tools": [
    {
      "name": "hash",
      "title": "Hash a file (Kotlin sample)",
      "description": "Computes the MD5, SHA-1 and SHA-256 digests of a file and its size in bytes.",
      "inputSchema": {
        "type": "object",
        "properties": {
          "file": {"type": "string", "x-autojs6-type": "file", "description": "The file to hash."},
          "algorithms": {"type": "array", "items": {"type": "string", "enum": ["md5", "sha1", "sha256"]}, "minItems": 1, "maxItems": 3}
        },
        "required": ["file"],
        "additionalProperties": false
      },
      "risk": "readonly",
      "timeoutMs": 120000
    }
  ]
}
```

- `shortName`: 영문자로 시작하는 2자에서 16자 사이의 영문 소문자와 숫자로, 모든 플러그인 사이에서 고유해야 합니다. 같은 신뢰 수준의 두 플러그인이 같은 이름을 주장하면 둘 다 거부되므로 자신만의 이름을 고르세요.
- `name`: `_`로 연결한 소문자 단어; `<shortName>_<name>`은 최대 50자입니다. `description`은 영어로 작성하며 쓴 그대로 AI 모델에 전달됩니다.
- `inputSchema`: 작은 하위 집합 안에서 작성하는 닫힌 JSON Schema 객체 (`additionalProperties: false`): `type`, `description`, `default`, `enum`, `properties`, `required`, `minLength` / `maxLength`, `minimum` / `maximum`, `items`, `minItems` / `maxItems`, `oneOf`. 알 수 없는 키워드가 있으면 도구가 무효가 됩니다. AutoJs6는 코드가 실행되기 전에 모든 호출을 스키마에 따라 검사하고 기본값을 채웁니다.
- 최상위 문자열에 `x-autojs6-type`을 지정하면 `image` (`'screen'` 또는 경로), `file` 또는 `directory`가 됩니다: AutoJs6가 경로를 검사하고 파일을 열어, 문자열 대신 디스크립터를 넘겨 줍니다.
- `outputSchema` (선택 사항)는 결과 객체를 기술합니다; `risk`는 `readonly`, `write`, `destructive`, `network` 중 하나입니다; `timeoutMs` (기본값 30000, 최대 300000)와 `maxConcurrency` (기본값 1, 최대 4)는 선택 사항입니다.
- `outputs`는 바이너리 출력을 선언합니다: 파일은 `{name, mimeType}`, 디렉터리는 `{name, kind: 'directory'}`. 출력 위치는 호출자가 정합니다.

#### 4. 제공자 구현

`PluginToolProviderService`를 상속합니다: 이 클래스는 AutoJs6의 Binder 호출에 응답하고, 계약 버전을 확인하고, 카탈로그에 없는 도구를 거부하고, 모든 호출을 작업자 스레드에서 실행하고, 취소를 전달하고, 제한을 적용하고, 모든 디스크립터를 닫고, 각 호출을 정확히 한 번 보고합니다. 직접 작성하는 메서드는 세 개입니다:

```kotlin
class SampleToolProviderService : PluginToolProviderService() {

    private val catalog by lazy { assets.open("catalog.json").use { it.readBytes().decodeToString() } }

    override fun createPluginInfo() = PluginInfo().apply {
        name = "Tool Sample (Kotlin)"
        author = "Your Name"
        versionName = BuildConfig.VERSION_NAME
        versionCode = BuildConfig.VERSION_CODE.toLong()
    }

    override fun createCatalogJson(): String = catalog

    override fun onCall(call: PluginToolCall): PluginToolResult = when (call.tool) {
        "hash" -> HashTool.run(call)
        else -> throw PluginToolException(PluginToolErrorCodes.UNKNOWN_TOOL, "no tool ${call.tool}")
    }
}
```

Java에서는 같은 클래스가 `PluginToolProviderService`를 상속하고 같은 세 메서드를 재정의합니다; 계약 라이브러리의 모든 헬퍼에는 Java용 static 형식 또는 getter 형식이 있습니다 (`javasample` 모듈 참조).

```java
public class SampleToolProviderService extends PluginToolProviderService {

    @Override
    protected PluginToolResult onCall(PluginToolCall call) throws Exception {
        PluginToolInput input = call.requireInput("file");
        // ... read input.openStream(), check call.throwIfCancelled() now and then ...
        return new PluginToolResult(new JSONObject().put("bytes", 42)).withText("42 bytes");
    }

    // createPluginInfo() and createCatalogJson() as in Kotlin
}
```

#### 5. 입력, 출력, 취소

- `call.arguments`는 일반 인수의 JSON 객체입니다. 이미지, 파일, 디렉터리 매개변수는 여기에 포함되지 않습니다: `call.requireInput(name)` / `call.input(name)` (파일 하나) 또는 `call.inputsOf(name)` (디렉터리의 파일들)으로 가져온 뒤 `openStream()` 또는 `readBytes(maxBytes)`로 읽습니다.
- `PluginToolResult(json)`을 반환하고, 필요하면 `.withText(summary)` 및 파일 출력용 `.withOutput(name, mimeType, file | bytes | descriptor)`를 덧붙입니다. 아무도 요청하지 않은 작업을 건너뛰려면 먼저 `call.wantsOutput(name)`을 확인하세요.
- 디렉터리 출력의 경우 `call.directoryOutput(name)`이 `createDirectory(path)`와 `openFile(path)`를 제공합니다. 파일이 이미 있고 호출자가 덮어쓰기를 허용하지 않았으면 `openFile`은 null을 반환합니다: 그 파일은 건너뛰고 계속하세요 (`existing`에 그런 경로가 나열됩니다). AutoJs6는 호출이 성공한 경우에만 파일을 제자리로 옮깁니다.
- 오래 걸리는 작업은 수시로 `call.isCancelled`를 확인하거나 `call.throwIfCancelled()`를 호출합니다. 취소는 작업자 스레드도 인터럽트하며, `call.onCancel { ... }`로 블로킹 작업을 멈출 수 있습니다.

#### 6. 오류

- `PluginToolErrorCodes`의 코드로 `PluginToolException(code, message)`를 던집니다. 예를 들어 모델이 없는 동안에는 `NOT_READY`, 손상된 이미지에는 `INPUT_UNREADABLE`을 씁니다. 메시지는 영어로 작성하며 호출자에게 전달됩니다.
- `IllegalArgumentException` (Kotlin의 `require`에서 발생한 것 등)은 `INVALID_ARGUMENTS`로, 그 밖의 예외는 `FAILED`로, 취소 이후의 모든 것은 `CANCELLED`로 보고됩니다.

#### 7. 신뢰와 스위치

- AutoJs6 작성자가 서명한 플러그인은 OFFICIAL입니다; 다른 작성자의 플러그인은 사용자가 플러그인 센터에서 승인하면 USER_GRANTED가 됩니다.
- 스크립트는 활성화되고 승인된 플러그인의 모든 도구를 호출할 수 있습니다.
- MCP Server는 사용자가 켜기 전까지 USER_GRANTED 플러그인의 도구를 꺼 둡니다; 위험 수준이 `write`, `destructive` 또는 `network`인 도구에는 두 번째 스위치가 필요합니다. 위험 수준을 정직하게 선언하세요: 어떤 스위치가 그 도구를 보호할지가 그것으로 결정됩니다.

#### 8. 제한

- 카탈로그: UTF-8 기준 최대 256 KiB, 도구 64개
- 인수: 64 KiB; 결과 JSON과 텍스트 합계: UTF-8 512 KiB, UTF-16 192 Ki 단위 이내
- 이미지 입력과 파일 출력: 각 8 MiB; 파일 입력: 각 512 MiB; 디렉터리 매개변수당 최대 16개 파일
- 디렉터리 출력: 최대 100000개 파일, 경로는 최대 4096바이트 (세그먼트당 255)
- 시간: 도구의 `timeoutMs`, 최대 300000 ms

#### 9. 테스트

- 가능하면 각 도구의 로직을 Android 클래스와 무관하게 유지하고 JVM에서 테스트하세요 (두 모듈의 `ToolLogicTest` 참조).
- 휴대폰에서는 `plugins.tools.providers()`가 모든 제공자의 상태와 AutoJs6가 카탈로그나 도구를 거부한 이유를 보여 줍니다; `plugins.tools.list()`는 사용 가능한 항목을 보여 줍니다.

******

### 이 저장소 빌드

******

두 번째 명령은 Maven Central 대신 로컬 저장소의 계약 라이브러리를 사용합니다:

```shell
gradlew assembleRelease
gradlew assembleRelease -Pautojs6.pluginApiRepo=/path/to/AutoJs6/build/maven-central-staging
```

`sign.properties`가 없으면 릴리스 APK는 서명되지 않은 상태로 남습니다. `sign.properties.example`를 `sign.properties` (git에서 무시됨)로 복사하고, 저장소 밖에 있는 자신의 키스토어를 가리키도록 한 뒤 비밀번호를 입력하세요.

******

### 변경 내역

******

##### v1.0.0 (2026-10-16)

* `새 기능` Tool Sample (Kotlin)과 Tool Sample (Java) 두 개의 예제 플러그인. AutoJs6 스크립트와 MCP에 `hash` (파일 해시), `thumbnail` (이미지 파일 또는 화면의 썸네일), `split` (텍스트 파일 분할) 세 가지 도구를 추가합니다
* `새 기능` 나만의 도구 플러그인을 만들기 위한 10개 언어 가이드: 의존성, 매니페스트, 도구 카탈로그, 프로바이더, 입력과 출력, 오류, 신뢰 수준과 제한

******

### 링크

******

- [AutoJs6](https://github.com/SuperMonster003/AutoJs6)
- [플러그인 도구 프로토콜 v1](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-tool-protocol-v1.md) (영어)
- [계약 라이브러리를 Maven Central에 게시](https://github.com/SuperMonster003/AutoJs6/blob/master/docs/dev/plugin-api-maven-central.md) (영어)
- [AutoJs6 MCP Server](https://github.com/SuperMonster003/AutoJs6-Plugin-MCP-Server)
- [Auto.js SDK Plugins Garage](https://github.com/SuperMonster003/Auto.js-SDK-Plugins-Garage)

******

### 라이선스

******

이 샘플은 [MIT 라이선스](https://github.com/SuperMonster003/AutoJs6-Third-Party-Tool-Sample/blob/main/LICENSE)로 배포됩니다: 원하는 부분을 자신의 플러그인에 복사해 사용하세요.
