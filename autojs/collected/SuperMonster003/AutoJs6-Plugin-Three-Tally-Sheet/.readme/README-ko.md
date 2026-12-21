<!--suppress HtmlDeprecatedAttribute, HttpUrlsUsage -->

<div align="center">
  <p>
    <picture>
      <source srcset="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap-night/ic_launcher.png?raw=true" media="(prefers-color-scheme: dark)" />
      <img src="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/res/mipmap/ic_launcher.png?raw=true" alt="autojs6-plugin-three-tally-sheet-ic-launcher" border="0" width="128" />
    </picture>
  </p>

  <p>XLSX / XLS / CSV / ODS 스프레드시트 파일 읽기, 쓰기, 변환과 편집, 차트, 템플릿 채우기와 스프레드시트 이미지 변환 지원, 뷰어와 파일 관리자 진입점 내장</p>

  <p>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases"><img alt="GitHub release (latest by date)" src="https://img.shields.io/github/v/release/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?label=Release"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/issues"><img alt="GitHub closed issues" src="https://img.shields.io/github/issues/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=A24232&label=Issues"/></a>
    <a href="https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE"><img alt="GitHub License" src="https://img.shields.io/github/license/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet?color=534BAE&label=License"/></a>
  </p>
</div>

******

### 언어 (Languages)

******

현재 README.md 는 다음 언어를 지원합니다:

- [简体中文 [zh-Hans]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hans.md)
- [繁體中文 (香港) [zh-Hant-HK]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-HK.md)
- [繁體中文 (台灣) [zh-Hant-TW]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-zh-Hant-TW.md)
- [English [en]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-en.md)
- [Français [fr]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-fr.md)
- [Español [es]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-es.md)
- [日本語 [ja]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ja.md)
- 한국어 [ko] # 현재
- [Русский [ru]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ru.md)
- [العربية [ar]](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/.readme/README-ar.md)

******

### 소개

******

3-Tally Sheet는 AutoJs6의 스프레드시트 플러그인이며, AutoJs6 없이도 단독으로 쓸 수 있는 스프레드시트 도구입니다. XLSX / XLSM, XLS, CSV / TSV, ODS 파일을 읽고 쓰며 스타일, 수식, 병합된 셀, 조건부 서식, 데이터 유효성 검사, 그림, 차트, 암호화된 통합 문서를 다룹니다. 이 형식들 사이에서 변환, 병합, 분할, 중복 제거를 하고, 템플릿에 데이터를 채워 보고서를 만들거나 스프레드시트를 이미지로 그릴 수도 있으며, 내장 뷰어와 편집기로 기기의 스프레드시트 파일을 바로 열 수 있습니다.

스프레드시트는 플러그인 안에서 Apache POI 5.5.1로 처리되고 ODS 파일은 SODS 1.10.1로 읽고 쓰므로 AutoJs6 호스트는 가볍게 유지됩니다. AutoJs6 스크립트는 전역 모듈 `xlsx`로 스프레드시트를 읽고 쓰며, 데이터는 행 블록 단위로 전달되고 큰 파일은 스트림으로 읽고 쓸 수 있습니다. 뷰어는 AutoJs6 파일 관리자, 다른 앱의 "다음으로 열기", 플러그인 홈 화면에서 열 수 있습니다.

> AutoJs6 스크립트의 `xlsx` 모듈과 파일 관리자 진입점에는 AutoJs6 6.8.1 (내부 빌드 6642) 이상이 필요합니다. 이보다 오래된 AutoJs6에서는 플러그인 센터에 이 플러그인이 호환되지 않는다고 표시됩니다. 뷰어, 편집기, 도구 상자는 AutoJs6에 의존하지 않으므로 단독으로 쓸 수 있습니다.

******

### 기능 하이라이트

******

- 읽기: XLSX / XLSM, XLS, CSV / TSV, ODS를 지원하며 행 배열 또는 첫 행을 키로 하는 객체 행을 반환합니다. 숫자, 텍스트, 불리언, 날짜, 빈 셀은 각자의 형식을 유지하고, 수식, 스타일, 표시 형식에 따라 표시되는 텍스트도 반환할 수 있습니다.
- 쓰기와 스타일: 글꼴, 채우기, 테두리, 맞춤과 줄 바꿈, 숫자와 날짜 형식, 열 너비와 행 높이, 병합된 셀, 틀 고정, 자동 필터, 하이퍼링크, 메모, 그림.
- 수식: 기록한 수식의 결과는 저장할 때 계산되며, 통합 문서 전체를 다시 계산할 수도 있습니다. 읽을 때는 기본적으로 수식의 계산 결과를 반환합니다.
- 조건부 서식과 데이터 유효성 검사: 셀 값, 수식, 상위 N개, 중복 값, 색조, 데이터 막대, 아이콘 집합 (마지막 세 가지는 XLS 파일에서 지원되지 않음); 드롭다운 목록, 숫자, 날짜, 텍스트 길이, 사용자 지정 수식 규칙.
- 큰 시트: 셀이 100만 개를 넘는 시트는 스트리밍 읽기 (일괄 콜백)와 스트리밍 쓰기 (행 수 제한 없음)로 전환할 수 있습니다.
- CSV: 인코딩 (GBK / GB18030, UTF-16 포함)과 구분 기호를 자동으로 감지하고, 감지할 수 없을 때 (예: 아주 짧은 파일)는 설정 화면의 읽기 기본 인코딩 (초기값 GB18030)을 사용합니다. 기본적으로 BOM이 있는 UTF-8로 기록하므로 Excel에서 열어도 글자가 깨지지 않습니다.
- 암호화: 암호로 보호된 XLSX (Agile AES-256)와 XLS (RC4) 통합 문서를 열고 기록하며, 기존 파일에 암호를 걸거나 해제할 수도 있습니다.
- ODS (1.1.0부터): LibreOffice 등의 오피스 프로그램이 쓰는 ODS 파일을 읽고 쓰며, 암호화된 파일과 그 안의 차트도 다룹니다. 큰 파일은 자동으로 스트리밍 읽기로 전환됩니다. ODS와 XLSX의 기능은 완전히 대응하지 않으므로, 쓸 때 사라지는 내용은 `ODS_LOSSY` 경고로 나열됩니다 (아래 "지원 형식" 참고).
- 차트 (1.1.0부터): 세로 막대형, 가로 막대형, 꺾은선형, 원형, 도넛형, 영역형, 분산형, 방사형, 거품형 차트를 지원하며, 세로 막대형과 가로 막대형은 누적 또는 100% 기준 누적으로 만들 수 있습니다. 스크립트로 XLSX / XLSM과 ODS 파일의 차트를 추가, 읽기, 수정, 삭제할 수 있고, 스트리밍 기록기로도 차트를 추가할 수 있습니다.
- 템플릿 채우기 (1.1.0부터): XLSX / XLSM, XLS, ODS 템플릿에서 `{{`와 `}}`로 감싼 자리 표시자로 채울 위치를 표시하고 데이터를 넘기면 보고서가 만들어집니다. 배열에 따른 행 단위 복사 (블록 안의 수식도 함께 확장), 중첩 반복, 열 묶음을 가로로 복사해 만드는 교차표, 조건에 따른 내용 유지, 항목마다 시트 하나, 그림 자리 표시자를 지원합니다.
- 스프레드시트를 이미지로 (1.1.0부터): 파일의 시트나 범위, 스크립트의 행 배열, 또는 열려 있지만 아직 저장하지 않은 통합 문서를 PNG, JPG, WebP 이미지로 그리며, 스타일, 병합된 셀, 그림, 차트를 모두 뷰어와 같은 모습으로 그립니다. 표가 너무 크면 자동으로 페이지를 나누어 여러 장의 이미지로 출력합니다.
- 뷰어와 편집기: 스타일, 조건부 서식, 하이퍼링크, 메모, 그림, 차트를 표시하고 머리글 행과 첫 열 고정, 양방향 스크롤, 시트 전환, 정렬과 검색을 지원하며, 사용된 범위나 선택 영역을 이미지로 내보낼 수 있습니다 (1.1.0부터). 값, 수식, 행과 열, 시트, 스타일, 열 너비와 행 높이를 편집할 수 있고, 셀을 스타일과 함께 복사해 붙여 넣을 수 있으며 (수식은 새 위치에 맞게 조정됨), 선택 영역에 차트를 삽입하고 차트를 편집하거나 삭제할 수 있습니다 (1.1.0부터). 실행 취소와 다시 실행을 지원합니다. 파일을 열면 바로 편집할 수 있고, 오른쪽 위 메뉴의 "읽기 전용 모드"로 보기만 하도록 바꿀 수 있으며, 왼쪽 위 사이드 메뉴에서 다른 이름으로 저장하거나 다른 스프레드시트나 최근 파일을 열 수 있습니다 (1.1.0부터).
- 도구 상자와 파일 관리자 진입점: 형식 변환, 파일 또는 시트 병합, 시트 분할, CSV 인코딩 변환, 중복 제거, 템플릿 채우기, 이미지로 변환의 일곱 가지 도구가 있으며 (마지막 두 가지는 1.1.0부터), 오래 걸리는 작업은 백그라운드에서 실행되고 진행 상황이 알림에 표시됩니다. 마법사는 같은 효과를 내는 스크립트 코드를 보여 줄 수 있습니다 (1.1.0부터). AutoJs6 파일 관리자에서 스프레드시트를 플러그인으로 바로 열 수 있고 변환 (1.1.0부터 ODS로 변환과 이미지로 변환 포함), 병합, 분할, CSV 인코딩 변환 도구도 쓸 수 있습니다. 모든 파일 접근 권한이 없으면 이 도구들의 결과는 사본으로 열립니다.
- 설정: 도구 상자의 출력 폴더, CSV 읽기와 쓰기의 기본 인코딩 및 BOM, 런처 아이콘, 인터페이스 언어와 테마, 업데이트 확인.

#### 지원 형식

형식별 지원 범위는 다음과 같습니다. 템플릿 채우기는 XLSX / XLSM, XLS, ODS 템플릿을 받으며 출력 형식은 출력 파일의 확장자를 따릅니다. 이미지 변환은 아래 표의 모든 형식을 받습니다:

| 형식 | 스크립트 읽기 / 쓰기 | 보기와 편집 | 차트 | 설명 |
| --- | --- | --- | --- | --- |
| XLSX / XLSM | 예 | 예 | 예 | XLSM의 매크로는 그대로 보존되며 실행되지 않음 |
| XLS | 예 | 예 | 아니요 | 색조, 데이터 막대, 아이콘 집합은 지원되지 않음; 암호화 방식은 RC4 |
| CSV / TSV | 예 | 예 | 아니요 | 값만 있고 스타일과 수식은 없음; 인코딩과 구분 기호를 자동으로 감지 |
| ODS | 예 (1.1.0부터) | 예 (1.1.0부터) | 예 (1.1.0부터) | 읽기와 쓰기에서 손실이 있을 수 있음, 아래 설명 참고; 스트리밍 기록기는 ODS를 지원하지 않음 |

ODS 파일은 플러그인 안에서 변환을 거쳐 처리되며, XLSX의 기능과 일대일로 대응하지 않습니다. 값, 수식, 자주 쓰는 스타일 (글꼴, 색, 테두리, 맞춤과 줄 바꿈), 병합된 셀, 열 너비와 행 높이, 틀 고정, 메모, 그림, 차트는 유지할 수 있습니다. 사용자 지정 표시 형식, 하이퍼링크, 데이터 유효성 검사, 자동 필터, 이름 있는 범위, 시트 보호, 셀 텍스트 일부의 서식, 일부 조건부 서식과 차트 세부 설정은 ODS를 읽고 쓸 때 사라질 수 있습니다. 스크립트가 ODS를 쓰거나 저장하면 사라지는 내용이 결과의 `warnings`에 `ODS_LOSSY`로 종류별로 나열됩니다. 편집기는 어떤 ODS 파일을 처음 덮어쓰기 전에 사라질 내용을 나열하며, 기본 버튼은 "다른 이름으로 저장"입니다. 암호화된 ODS는 읽을 수 있고 (LibreOffice 각 버전의 세 가지 암호화 방식) 쓸 수도 있습니다 (LibreOffice에서 열림; Excel은 암호가 있는 ODS를 전혀 열지 못함). 전체 불러오기 한도 (같은 기기에서 XLSX 한도의 절반)를 넘는 ODS는 자동으로 스트리밍 읽기로 전환됩니다.

******

### 사용 방법

******

1. [Releases](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/releases)에서 APK를 내려받아 설치합니다. 모든 ABI에 공통인 패키지 하나만 있습니다.
2. 런처에서 플러그인을 열면 안내에 따라 모든 파일 접근 권한을 허용하세요. 그래야 뷰어와 도구 상자가 선택한 파일을 읽고 쓸 수 있습니다. 스크립트로 파일을 처리할 때는 이 권한이 필요하지 않습니다.
3. AutoJs6 스크립트나 파일 관리자에서 쓰려면 AutoJs6를 6.8.1 (내부 빌드 6642) 이상으로 업데이트하고, 플러그인 센터에서 플러그인이 활성화되어 있는지 확인하세요.

> 플러그인은 Android 7.0 (API 24) 이상 기기를 지원합니다. 유일한 네이티브 라이브러리는 Jetpack Compose의 것이며 16 KB 메모리 페이지에 맞춰 정렬되어 있으므로, 모든 ABI가 패키지 하나를 함께 씁니다.

******

### 호환성

******

- Android 7.0 (API 24) 이상, 모든 ABI에 공통인 패키지 하나 (약 6.9 MiB; 1.0.0은 약 6.2 MiB이며, 늘어난 부분은 주로 ODS 엔진과 차트, 템플릿 채우기, 이미지 변환 기능에서 옵니다). 뷰어, 편집기, 도구 상자는 AutoJs6에 의존하지 않습니다.
- AutoJs6 스크립트와 파일 관리자: AutoJs6 6.8.1 (내부 빌드 6642) 이상이 필요합니다.
- 1.1.0에서 추가된 스크립트 메서드 (ODS 파일, `xlsx.fill`, `renderImage`, 차트 메서드)에도 위의 AutoJs6 버전이 필요합니다. 새 버전의 AutoJs6를 이 플러그인 1.0.0과 함께 쓰면 이 메서드들은 `UNSUPPORTED`를 보고하고 플러그인 업데이트를 안내합니다.
- AutoJs6로 패키징한 앱: AutoJs6 6.8.1 (내부 빌드 6642) 이상으로 패키징해야 하며, 실행하는 기기에 이 플러그인이 설치되어 있어야 합니다. 패키징할 때 `org.autojs.plugin.xlsx.permission.RUNTIME` 권한이 자동으로 추가됩니다. Rhino 프로젝트에는 항상, Node.js 프로젝트 (`files`를 선언했거나 기능을 제한하지 않은 경우)와 Bun 프로젝트 (`xlsx.control`을 선언한 경우)에도 추가되므로 `project.json`에 직접 추가할 필요가 없습니다.
- Node.js: Node.js Runtime 플러그인 2.2.0 이상이 필요하며 `require('autojs6:xlsx')`로 불러옵니다. 프로젝트의 `project.json`에 있는 `node.permissions`에 `files`를 선언하고, 파일을 쓰려면 `files.write`, 뷰어를 열려면 `ui`도 선언합니다.
- Bun: Bun Runtime 플러그인 0.23.0 이상 (Android 13 이상)이 필요하며 `host.xlsx`로 사용합니다. Bun Runtime 설정 화면에서 `xlsx.control`을 켭니다.
- 테스트한 기기: Android 7.0 에뮬레이터 (API 24), Sony G8441 (Android 9), Sony XQ-AT72 (Android 12), Sony XQ-DQ72와 Android 13 에뮬레이터, Xiaomi Pad 23046RP50C (HyperOS, Android 15), OnePlus OPD2413 (ColorOS 15, Android 15).

******

### 스크립트 API

******

스크립트는 전역 모듈 `xlsx` (`$xlsx`로도 쓸 수 있음)로 이 기능들을 사용합니다 (자세한 내용은 AutoJs6 문서의 [xlsx 모듈](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx) 참고):

```javascript
let rows = xlsx.read("./orders.xlsx", { sheet: "Sheet1" });
let items = xlsx.read("./orders.xlsx", { header: true, range: "A1:F200" });
console.log(rows.length, items[0].name, items[0].date instanceof Date);

xlsx.write("./report.xlsx", [
    ["Item", "Qty", "Price", "Total"],
    ["Pen", 3, 1.5, { f: "B2*C2" }],
    ["Book", 2, 12, { f: "B3*C3" }],
], { header: true, styles: { header: { font: { bold: true }, fill: "#DDEBF7" } }, columnWidths: "auto", freeze: { rows: 1 } });

let wb = xlsx.open("./report.xlsx");
wb.sheet(1).addConditionalFormat("D2:D3", { type: "cellIs", operator: "gt", value: 10, style: { font: { color: "#C00000" } } });
wb.save();
wb.close();

let big = xlsx.open("./big.xlsx", { mode: "stream" });
big.sheet(1).eachRow((batch, startRow) => console.log(startRow, batch.length), { batch: 1000 });
big.close();

xlsx.convert("./orders.xlsx", "./orders.csv", { encoding: "GBK" });
xlsx.view("./report.xlsx", { title: "Report" }).on("select", (e) => console.log(e.row, e.values));

let charts = xlsx.open("./report.xlsx");
charts.sheet(1).addChart({ type: "column", title: "Total", categories: "A2:A3", series: [{ name: "D1", values: "D2:D3" }], anchor: "F2:M18" });
charts.save();
charts.close();
xlsx.convert("./report.xlsx", "./report.ods");
xlsx.renderImage("./report.xlsx", "./report.png", { range: "A1:D3", scale: 2 });
xlsx.fill("./invoice-template.xlsx", "./invoice.xlsx", { no: "A-1", items: [{ name: "Pen", qty: 3 }, { name: "Book", qty: 2 }] });
```

- 편의 계층 (`read`, `write`, `append`, `convert`, `merge`, `split`, `dedupe`, `recalc`, `encrypt`, `decrypt` 등)은 호출할 때마다 파일을 열고 닫습니다. 객체 계층의 `xlsx.open`, `xlsx.create`, `xlsx.createWriter`는 여러 번 조작할 수 있는 통합 문서 또는 스트리밍 기록기를 반환하며, 스크립트 하나당 동시에 최대 16개까지 열 수 있습니다.
- 모든 메서드에는 블로킹 형식과 Promise를 반환하는 `xxxAsync` 형식이 있습니다. Async 형식은 `onProgress`를 받고 `cancel()`로 취소할 수 있으며, 스크립트가 멈추면 호스트가 그 스크립트가 연 통합 문서를 모두 닫습니다.
- 경로는 스크립트의 작업 디렉터리를 기준으로 해석되고 AutoJs6가 연 뒤 플러그인에 넘기므로, 스크립트는 플러그인의 저장소 권한이 필요하지 않습니다. 출력 경로를 지정하지 않은 도구 작업은 `/sdcard/Documents/3-Tally Sheet/`에 기록합니다.
- `xlsx.view(pathOrRows, options)`는 뷰어를 열고 세션 객체를 반환합니다. 행 선택과 닫기 이벤트를 받을 수 있고 `update(rows)`로 내용을 갱신할 수 있습니다.
- 1.1.0 추가: `xlsx.fill(template, output, data, options)`는 템플릿으로 파일을 만듭니다. `xlsx.renderImage(source, output, options)`와 `sheet.renderImage(output, options)`는 스프레드시트를 이미지로 그리며, 출력 경로를 주지 않으면 `Image` 객체를 반환합니다. `sheet.addChart`, `sheet.charts`, `sheet.updateChart`, `sheet.removeChart`, `writer.addChart`는 차트를 다룹니다. ODS를 쓸 때 사라지는 내용은 결과의 `warnings`에 `ODS_LOSSY`로 나열됩니다.
- 실패하면 `XlsxError`를 던지며, 그 `code`는 `PASSWORD_REQUIRED`, `WRONG_PASSWORD`, `LIMIT_EXCEEDED` 같은 안정적인 오류 코드입니다.

******

### 자주 묻는 질문

******

#### AutoJs6 없이 쓸 수 있나요?

쓸 수 있습니다. 뷰어, 편집기, 도구 상자는 단독으로 동작합니다. AutoJs6는 스크립트로 스프레드시트를 읽거나 쓸 때만 필요합니다.

#### 얼마나 큰 스프레드시트를 열 수 있나요?

전체 불러오기 (뷰어, 편집기, 편의 계층)는 셀 100만 개로 제한되며 이를 넘으면 `LIMIT_EXCEEDED`를 보고합니다. 스트리밍 읽기와 쓰기에는 이 제한이 없으므로 더 큰 파일은 `xlsx.open(path, { mode: "stream" })`와 `xlsx.createWriter`로 처리하세요.

#### 매크로 (VBA)가 실행되나요?

아니요. XLSM 파일은 읽을 수 있고 저장할 때 매크로를 그대로 보존하지만, 플러그인은 매크로를 실행하거나 편집하지 않습니다.

#### ODS 파일에서 내용이 사라지나요?

그럴 수 있습니다. ODS와 XLSX의 기능이 완전히 대응하지 않아 사용자 지정 표시 형식, 하이퍼링크, 데이터 유효성 검사 등은 ODS로 저장할 때 사라지며, 전체 목록은 "지원 형식"을 참고하세요. 편집기는 ODS 파일을 처음 덮어쓰기 전에 이 내용을 나열하므로, 보존해야 한다면 XLSX로 다른 이름으로 저장하세요.

#### 이미지로 변환할 때 `LIMIT_EXCEEDED`가 보고되면 어떻게 하나요?

이미지 한 장은 최대 1600만 픽셀, 각 변은 최대 16384 픽셀입니다. `scale`을 줄이거나, `range`로 필요한 영역만 그리거나, `pages`를 지정해 자동으로 페이지를 나누세요 (최대 200페이지). 오류 메시지에 들어갈 수 있는 최대 `scale`이 나옵니다.

#### 파일 관리자 도구의 결과가 "사본"으로 열리는 이유는 무엇인가요?

플러그인에 모든 파일 접근 권한이 없으면 파일 관리자에 있는 결과 파일을 직접 열 수 없으므로, 사본을 만들어 엽니다. 사본은 다른 파일처럼 열자마자 편집할 수 있지만, 바꾼 내용은 사이드 메뉴의 "다른 이름으로 저장"으로 새 파일에만 저장할 수 있으며 원래 결과는 바뀌지 않습니다. 플러그인에서 모든 파일 접근 권한을 허용하면 결과가 바로 열리고 "저장"하면 결과 파일 자체에 기록됩니다.

******

### 권한과 보안

******

플러그인은 권한 범위를 최대한 좁게 유지합니다:

- 보호된 진입점: 기능 서비스, 파일 관리자 진입점 서비스, 활성화 진입점은 AutoJs6 플러그인 권한 (`org.autojs.permission.PLUGIN`)으로 보호되므로 다른 앱이 직접 호출할 수 없습니다.
- 저장소: 스크립트가 처리하는 파일은 AutoJs6가 열어 파일 디스크립터로 플러그인에 넘깁니다. 모든 파일 접근 권한은 플러그인 화면에서 열거나 저장하는 파일에만 사용합니다.
- 매크로와 외부 콘텐츠: VBA 매크로는 실행하지 않으며 외부 링크와 외부 데이터도 새로 고치지 않습니다. 파일을 열 때 압축률과 항목 크기를 확인해 압축 폭탄이 메모리를 고갈시키지 못하게 합니다.
- 네트워크: 업데이트 확인에만 사용합니다. 1.1.0에서 추가된 기능은 모두 기기에서 처리됩니다.

******

### 엔진과 의존성

******

스프레드시트 엔진은 Apache POI 5.5.1 (XMLBeans, Apache Commons, aalto-xml 포함)이고, ODS 파일은 SODS 1.10.1로 읽고 쓰며, 모두 플러그인 APK에 포함되어 있습니다:

- 재배치: Android에는 `javax.xml.stream` (StAX)이 없으므로, 빌드할 때 Shadow로 POI가 의존하는 StAX API를 `io.github.supermonster003.shaded.javax.xml.stream`으로 재배치하고 aalto-xml로 구현합니다. 산출물 `libs/poi-shaded-5.5.1.jar`는 `poi-shaded` 모듈에서 다시 빌드해 바이트 단위로 비교할 수 있습니다. SODS의 StAX 참조도 같은 패키지 이름으로 바꾸며, 산출물 `libs/sods-shaded-1.10.1.jar`는 `sods-shaded` 모듈에서 다시 빌드해 비교합니다.
- 네이티브 라이브러리: POI, SODS와 그 의존성은 순수 Java이며 네이티브 라이브러리가 없습니다. APK의 유일한 네이티브 라이브러리는 Jetpack Compose의 것입니다.
- ODS 암호화: LibreOffice가 쓰는 세 가지 암호화 (AES-256-CBC 또는 Blowfish와 PBKDF2, 그리고 패키지 전체에 적용하는 AES-256-GCM과 Argon2id)를 읽고, 쓸 때는 AES-256-CBC와 PBKDF2를 사용합니다. 기기에 어떤 알고리즘이 없으면 `UNSUPPORTED`를 보고하고 알고리즘 이름을 밝힙니다.
- 패키지 크기: R8은 스프레드시트에 쓰이는 POI 클래스와 OOXML 스키마만 남기며, POI로 인해 release APK가 약 2.7 MB 늘어납니다 (측정값은 로드맵 부록 F에 기록되어 있습니다).
- 로그와 임시 파일: POI 로그는 warn 이상 수준만 Android 로그로 보냅니다. 스트리밍 쓰기의 임시 파일은 플러그인 캐시 디렉터리에 두고 쓰기가 끝나면 삭제합니다.

******

### 플러그인 인터페이스

******

다음 정보는 AutoJs6 호스트와 플러그인 개발자를 위한 것으로, 호스트는 이 식별자들로 플러그인을 발견하고 기능을 협상합니다:

```text
application id: io.github.supermonster003.autojs6.plugin.three.tally.sheet
plugin id: three-tally-sheet
engine: xlsx
variant: default
info service: org.autojs.plugin.INFO (category three-tally-sheet)
capability service: org.autojs.plugin.XLSX (category xlsx)
viewer activity: org.autojs.plugin.XLSX_VIEWER_OPEN, android.intent.action.VIEW (csv, tsv, xls, xlsx, xlsm, ods)
wake action: org.autojs.plugin.action.WAKE
minimum host build: 6642
spreadsheet engine: Apache POI 5.5.1, javax.xml.stream relocated to io.github.supermonster003.shaded.javax.xml.stream
ods engine: SODS 1.10.1, its StAX references relocated to the same package
native libraries: libandroidx.graphics.path.so of Jetpack Compose only (arm64-v8a, armeabi-v7a, x86_64, x86; 16 KB aligned); a single APK for every ABI
```

******

### 개발 로드맵

******

계획, 설계 결정, 진행 상황은 ROADMAP.md의 체크리스트에 기록되어 있습니다. 체크되지 않은 항목은 구현되지 않았습니다.

- [ROADMAP.md 보기](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/ROADMAP.md)

******

### 릴리스 기록

******

#### v1.1.2

_2026/12/05_

- `수정` 플러그인이 AutoJs6를 따르고 AutoJs6의 야간 모드가 시스템을 따르도록 설정된 경우, 시스템의 밝기 모드를 바꾼 뒤 첫 콜드 스타트의 시작 화면이 바꾸기 전의 모드로 표시된 뒤 올바른 모양으로 바뀌던 문제; 이제 시작 화면도 시스템에 맞춰 바뀝니다 (Android 12 이상)
- `개선` autojs6.com으로 연결되던 링크를 GitHub 주소로 변경함 (해당 도메인은 2027년 3월에 만료됨)

#### v1.1.1

_2026/12/01_

- `수정` 플러그인 외관과 시스템의 밝기 모드가 다를 때 (예: 시스템은 라이트, 플러그인은 AutoJs6를 따라 다크) 콜드 스타트의 시작 화면이 먼저 시스템의 밝기 모드로 표시된 뒤 플러그인 외관으로 바뀌던 문제; 이제 플러그인이 외관을 시스템에도 알리므로 Android 12 이상에서는 설치 후 두 번째 실행부터 시작 화면이 처음부터 플러그인 외관으로 표시됩니다 (Android 11 이하의 시작 화면은 여전히 시스템 모드를 따릅니다)

#### v1.1.0

_2026/11/22_

- `힌트` 1.1.0에서 추가된 스크립트 기능 (ods 파일, 템플릿 채우기, 스프레드시트를 이미지로 변환, 차트)에는 AutoJs6 6.8.1 (내부 빌드 6642) 이상이 필요합니다. 새 버전의 AutoJs6를 이 플러그인 1.0.0과 함께 쓰면 이 메서드들은 UNSUPPORTED를 보고하고 플러그인 업데이트를 안내합니다
- `힌트` ods와 xlsx의 기능은 완전히 대응하지 않습니다: 사용자 지정 표시 형식, 하이퍼링크, 데이터 유효성 검사 등은 ods로 저장할 때 사라집니다 (전체 목록은 README의 "지원 형식" 절 참고). 편집기는 ods 파일을 처음 덮어쓰기 전에 이 내용을 나열하므로, 보존해야 한다면 xlsx로 다른 이름으로 저장하세요
- `힌트` 새 기능의 스크립트 사용법: [AutoJs6 문서의 xlsx 모듈](https://supermonster003.github.io/AutoJs6-Documentation/#/xlsx)
- `기능` ods 파일 (LibreOffice 등의 오피스 프로그램이 쓰는 형식): 스크립트, 뷰어, 편집기 모두 열고 저장할 수 있으며, 암호화된 파일 (LibreOffice 각 버전의 암호화 방식)과 그 안의 차트도 다룹니다; 큰 ods는 자동으로 스트리밍 읽기로 전환되고 뷰어는 페이지를 나누어 표시합니다; xlsx, xls, csv 등의 형식과 ods 사이에서 서로 변환할 수 있습니다
- `기능` 차트: 스크립트로 xlsx, xlsm, ods 파일의 차트를 추가, 읽기, 수정, 삭제할 수 있으며, 모두 8종입니다 (세로 막대형과 가로 막대형, 꺾은선형, 원형, 도넛형, 영역형, 분산형, 방사형, 거품형; 세로 막대형과 가로 막대형은 누적 또는 100% 기준 누적 가능). 계열은 다른 시트를 참조할 수 있습니다; 스트리밍 기록기로도 차트를 추가할 수 있습니다; xlsx와 ods 사이에서 변환할 때 차트도 함께 변환됩니다
- `기능` 뷰어가 시트의 이미지와 차트를 표시합니다 (파일의 데이터에 따라 그리며, 3차원 차트는 2차원으로 그리고, 지원하지 않는 종류는 자리 표시 상자로 그림). 이미지를 길게 누르면 "이미지 저장"을 할 수 있습니다
- `기능` 편집기: 영역을 선택한 뒤 "차트 삽입" (8가지 종류, 대화 상자에서 미리 보기 가능), 차트를 선택하면 편집하거나 삭제할 수 있으며, 모두 실행 취소와 다시 실행이 가능합니다; xls와 csv 파일은 차트를 지원하지 않습니다
- `기능` 템플릿 채우기 (xlsx.fill): xlsx, xlsm, xls, ods 템플릿에서 `{{`와 `}}`로 감싼 자리 표시자로 채울 위치를 표시하고 데이터를 넘기면 보고서가 만들어집니다; 배열에 따른 행 단위 복사 (블록 안의 수식도 함께 확장), 중첩 반복, 열 묶음을 가로로 복사해 만드는 교차표, 조건에 따른 내용 유지 또는 삭제, 항목마다 시트 하나 생성, 이미지 자리 표시자를 지원합니다; 누락된 값은 비워 두거나, 자리 표시자를 유지하거나, 오류로 처리할 수 있습니다
- `기능` 스프레드시트를 이미지로 (xlsx.renderImage와 sheet.renderImage): 파일의 시트 (범위 지정 가능), 스크립트의 행 배열, 또는 열려 있지만 아직 저장하지 않은 통합 문서를 png, jpg, webp 이미지로 그리며, 스타일, 병합된 셀, 이미지, 차트를 모두 뷰어와 같은 모습으로 그립니다; 표가 너무 크면 행 수나 높이에 따라 자동으로 페이지를 나누어 여러 장의 이미지로 출력할 수 있습니다; 출력 경로를 주지 않으면 Image 객체를 반환하며 images 모듈로 처리할 수 있습니다
- `기능` Node.js (Node.js Runtime 2.2.0 이상)와 Bun (Bun Runtime 0.23.0 이상) 스크립트에서도 위의 새 메서드를 쓸 수 있으며, 모두 Promise를 반환합니다
- `기능` 뷰어 사이드 메뉴에 "이미지로 내보내기" 추가: 현재 시트의 사용된 범위나 선택 영역을 이미지로 그리며, 배율, 행 및 열 머리글, 형식을 고를 수 있고 Documents/3-Tally Sheet/에 저장하거나 공유합니다; 이미지 크기 한도를 넘으면 페이지 나누기로 바꿀 수 있습니다
- `기능` 도구 상자에 "템플릿 채우기"와 "이미지로 변환" 두 마법사 추가: 앞의 것은 템플릿과 JSON 데이터 파일을 골라 보고서를 만들며 누락된 값의 처리 방식을 고를 수 있습니다; 뒤의 것은 시트나 그 안의 범위를 png, jpg, webp 이미지로 그리며, 페이지를 나눌 수 있고 결과 화면에서 미리 볼 수 있습니다
- `기능` AutoJs6 파일 관리자의 스프레드시트 도구에 "ods로 변환"과 "이미지로 변환" 추가 (사용된 범위를 2배 배율로 그리며, 한 장에 들어가지 않으면 행 단위로 페이지를 나눔); 기존 변환, 병합, 분할 도구도 ods 파일을 받으며, 도구 상자의 마법사도 ods로 출력할 수 있습니다
- `기능` 도구 상자의 일곱 가지 마법사, 뷰어의 "이미지로 내보내기", 편집기의 "차트 삽입" 대화 상자에서 "스크립트 코드"를 제공합니다: 같은 효과를 내는 xlsx 호출을 보여 주며, 복사하거나 "AutoJs6에서 새 스크립트 만들기"를 할 수 있습니다
- `기능` 뷰어가 스프레드시트를 열면 바로 편집할 수 있으며, 먼저 "편집"을 누를 필요가 없습니다; 오른쪽 위 메뉴에 "읽기 전용 모드" 추가: 켜면 내용을 바꿀 수 없지만 범위 선택, 복사, 검색, 틀 고정, 이미지로 내보내기는 계속 쓸 수 있고 저장하지 않은 변경 사항도 유지됩니다; 편집할 수 없는 파일 (20 MiB 또는 100만 셀을 넘는 파일, 스크립트가 표시하는 표 등) 은 자동으로 읽기 전용 모드로 열리며 이유를 알려 주고, csv도 메모리가 허용하는 범위에서 전체를 불러와 바로 편집할 수 있으며, 큰 파일은 불러오는 동안 진행률을 표시하고 뒤로 키로 취소할 수 있습니다 (범위를 넘으면 마찬가지로 읽기 전용 모드로 열리고 이유를 표시합니다); 모든 파일 접근 권한이 있으면 시스템 "파일" 앱에서 연 스프레드시트도 다른 이름으로 저장하지 않고 바로 저장할 수 있습니다
- `기능` 뷰어 왼쪽 위에 사이드 메뉴 추가: 다른 이름으로 저장, 이미지로 내보내기, 스프레드시트 열기, 최근 파일 (최근 5개를 바로 표시하고, 전체 목록에서 하나씩 제거하거나 모두 지울 수 있음), 홈, 설정, 종료; 뷰어에서 연 파일도 최근 파일에 기록되며, 저장하지 않은 변경 사항이 있으면 파일을 바꾸기 전에 먼저 묻습니다
- `수정` xls 파일의 조건부 서식과 데이터 유효성 검사 수식이 어긋나던 문제: 이 플러그인이 쓴 규칙이 Excel에서 다른 셀에 적용되고 (예: B2:B11에 설정한 MOD(B2,2)=0이 Excel에서 MOD(C3,2)=0이 됨), Excel에서 저장한 xls를 읽으면 상대 참조가 포함된 수식이 알아볼 수 없는 텍스트가 되었습니다; 이제 수식을 쓰고 읽는 방식이 Excel과 일치합니다. 1.0.0에서 쓴 xls는 Excel에서 실제로 적용되는 수식으로 읽히므로 필요하면 해당 규칙을 다시 설정하세요
- `수정` xls 파일에서 열을 삽입하거나 삭제한 뒤 셀을 쓰면 이동된 셀이 저장할 때 사라질 수 있었고 (예: 열을 삽입한 뒤 새 열에 데이터를 입력하면 오른쪽으로 이동한 셀을 덮어씀), 이동된 셀의 값 유형을 바꾼 뒤 (예: 숫자를 텍스트로) 저장해도 다시 읽으면 이전 값 그대로였습니다; 스크립트의 열 삽입 / 삭제와 뷰어의 편집기 모두 해당되었습니다
- `수정` xls 파일에서 IFERROR, SUMIFS, COUNTIFS, IFS, CONCAT 등 Excel 2007 이후에 추가된 함수를 사용하면 Excel에서는 #NAME?, LibreOffice에서는 #ADDIN?이 표시되었습니다; 이제 Excel과 같은 방식으로 쓰며, 기존 xls (1.0.0에서 쓴 파일 포함)도 다시 저장하면 수정됩니다. xlsx 파일에서는 STDEV.S, IFS, CONCAT 등 최신 함수에 Excel이 요구하는 접두사가 없어 Excel에서 열 때 파일 복구를 요청했는데, 이것도 함께 수정했습니다. 다시 읽은 수식에서는 이 함수 이름 앞에 _xlfn. 접두사가 붙어 Excel에서 저장한 파일과 같습니다
- `수정` clearRules로 xlsx 파일의 조건부 서식이나 데이터 유효성 검사 영역의 왼쪽 위 부분을 지우면 남은 영역의 규칙이 다른 셀을 검사했습니다 (예: A1:A10에 설정한 A1>0에서 A1:A3을 지우면 A4가 A1을 검사함); 여러 영역에 적용되는 xlsx 조건부 서식을 뷰어에 표시할 때도 일부 영역이 잘못된 셀을 기준으로 판단되었습니다
- `수정` xls 파일의 조건부 서식과 데이터 유효성 검사 수식이 어긋나던 곳이 더 있었습니다: 다른 형식으로 저장, 형식 변환, 파일 병합 및 분할 시 복사되는 데이터 유효성 검사; 뷰어의 편집기가 입력을 검사할 때 기준으로 삼는 데이터 유효성 검사 (여러 영역에 적용되는 xlsx 데이터 유효성 검사도 마찬가지); 행이나 열을 삽입 또는 삭제한 뒤 조건부 서식의 영역 참조와 다른 시트를 가리키는 참조 (이전에는 어긋나거나 #REF!가 됨). 이제 모두 수정되었습니다
- `수정` Excel에서 저장한 xls 파일에서 조건부 서식의 채우기 색을 읽지 못했고 뷰어에도 표시되지 않았습니다 (Excel이 채우기 색을 기록하는 방식이 이 플러그인과 다름)
- `수정` 행이나 열을 삽입 또는 삭제한 뒤 xls 파일의 데이터 유효성 검사가 원래 셀에 그대로 남아 따라 움직이지 않았습니다; xlsx 파일에서는 데이터 유효성 검사의 수식이 움직이지 않았고, 다른 시트에서 이 시트를 가리키는 조건부 서식도 갱신되지 않았습니다. 이제 두 형식 모두 조건부 서식과 데이터 유효성 검사의 영역과 수식을 Excel과 같은 방식으로 옮깁니다
- `수정` 조건부 서식이나 데이터 유효성 검사가 있는 시트에 열을 삽입하면, 규칙 안에서 다른 시트를 가리키는 상대 참조가 이제 Excel과 마찬가지로 규칙과 함께 오른쪽으로 이동합니다 (예: D6:D8의 D6>Other!B6은 E6:E8의 E6>Other!C6이 됨); 행을 삽입 또는 삭제하거나 열을 삭제할 때는 이러한 참조가 원래 셀을 계속 가리킵니다
- `수정` xls 파일의 조건부 서식, 데이터 유효성 검사, 정의된 이름에서 IFERROR, SUMIFS, STDEV.S 등 Excel 2007 이후에 추가된 함수를 사용하면 Excel이 결과를 계산하지 못해 조건부 서식과 데이터 유효성 검사가 작동하지 않았습니다; 이제 Excel과 같은 방식으로 쓰며, 기존 xls도 다시 저장하면 수정됩니다. xlsx 파일의 조건부 서식과 데이터 유효성 검사에서는 STDEV.S 등 최신 함수에 Excel이 요구하는 접두사가 없어 Excel에서 열 때 파일 복구를 요청했는데, 이것도 함께 수정했습니다
- `수정` createWriter로 쓴 xlsx 파일 (그리고 일부 다른 프로그램이 만든 파일)의 텍스트를 바꿀 수 없었습니다: xlsx.open으로 열어 set한 뒤 저장해도 다시 읽으면 이전 텍스트 그대로였고, 템플릿 채우기도 그 안의 자리 표시자를 바꾸지 않았으며, 뷰어의 편집기에서 수정해 저장해도 마찬가지였습니다; 이제 정상적으로 바꿀 수 있습니다
- `수정` Excel은 다른 시트를 가리키는 수식이 있는 조건부 서식과 데이터 유효성 검사를 xlsx 파일의 확장 부분에 따로 저장하는데, 이 플러그인은 이러한 규칙을 읽지 못했습니다: getRules가 반환하지 않았고, 뷰어가 그 서식을 표시하지 않았으며, 편집기가 그에 따라 입력을 검사하지도 드롭다운 목록을 제공하지도 않았습니다. 또 행이나 열을 삽입 또는 삭제해도 따라 움직이지 않았고, clearRules로 지울 수 없었으며, 형식 변환, 파일 병합 및 분할 시 복사되지 않았고, ods로 저장할 때 사라지는 내용 목록에도 포함되지 않았습니다. 이제 다른 규칙과 똑같이 처리하며, 저장할 때는 계속 Excel과 같은 방식으로 보관합니다
- `수정` 스타일 부분이 없는 ods 파일 (직접 작성했거나 일부 도구가 만든 최소한의 ods 등)은 시트가 0개로 읽혀 빈 파일로 처리되었습니다; 이제 정상적으로 읽습니다. LibreOffice와 Excel에서 저장한 ods는 영향을 받지 않았습니다
- `수정` 시트 이름을 바꾸거나 시트를 삭제한 뒤, 다른 시트에서 이 시트를 가리키는 조건부 서식과 데이터 유효성 검사가 갱신되지 않았습니다: 이름을 바꾼 뒤에도 예전 시트 이름이 남아 있었고, 삭제한 뒤에도 없는 시트를 가리켰습니다. 이름을 바꿀 때 다른 시트의 차트와 다른 시트 안에서만 유효한 이름도 갱신되지 않았고, 새 이름에 공백 등의 문자가 있으면 그 시트 자체 차트의 참조도 잘못 기록되었습니다. 이제 Excel과 마찬가지로 이름을 바꾸면 새 시트 이름으로 (필요하면 따옴표를 붙여) 고치고, 삭제하면 #REF!로 바꿉니다 (차트도 마찬가지). 스크립트, 편집기, 템플릿 채우기 모두 이렇게 처리합니다
- `수정` AutoJs6의 언어, 야간 모드 또는 테마 색상이 시스템 설정과 다르면 플러그인 화면이 열린 직후 한 번 다시 로드되었습니다 (화면이 잠깐 깜박이고, 스크립트의 xlsx.view로 연 뷰어가 그동안 보이지 않는 것으로 보고되어 바로 xlsx.view로 교체하면 실패했습니다). 이제 마지막으로 읽은 AutoJs6 외관으로 바로 열립니다
- `개선` 릴리스 기록 페이지를 버전별로 펼치거나 접을 수 있습니다. 접으면 날짜와 분류별 항목 수를 보여 주고, 펼치면 분류 이름을 한 번만 표시하고 그 아래에 항목을 나열합니다. 모두 한꺼번에 펼치거나 접을 수 있으며 열 때는 최신 버전이 펼쳐집니다. 페이지 제목이 "버전 기록"에서 "릴리스 기록"으로 바뀌고 부제목에 플러그인 이름이 표시되며, 설정의 "정보" 섹션과 업데이트 대화 상자에 있는 항목의 이름도 함께 바뀝니다
- `개선` 릴리스 기록 페이지의 링크가 원래 표기 대신 링크 텍스트로 표시되며, 누르면 브라우저에서 열립니다
- `개선` 도구 상자의 형식 변환, csv 인코딩 변환 또는 파일 관리자에서 GB18030 인코딩을 선택하면, 최신 Excel에서 BOM이 없는 csv를 열면 글자가 깨진다는 점과 Excel에서 올바르게 여는 방법을 한 번 안내합니다
- `개선` 편집기의 "저장됨 (참고 사항 있음)" 메시지와 도구 상자 결과 화면, 뷰어의 "이미지로 내보내기", 파일 관리자 도구 화면에 표시되는 참고 사항을 영어 원문 대신 표시 언어로 보여 줍니다; 스크립트가 받는 warnings는 그대로 영어입니다
- `의존성` SODS 1.10.1 추가 (ods 엔진, 필요한 StAX API는 재배치해 Apache POI와 공유)

##### 더 많은 릴리스 기록은 다음을 참고

* [CHANGELOG.md](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/app/src/main/assets/doc/CHANGELOG-ko.md)

******

### 빌드

******

이 절은 소스에서 플러그인을 빌드하려는 개발자를 위한 것입니다.

```powershell
.\gradlew.bat :app:assembleDebug :app:testDebugUnitTest
.\gradlew.bat :app:appendDigestToReleasedFiles
py .python\verify_poi_shaded.py
py .python\generate_markdown.py --check
py .python\generate_icon_studio.py --check
py .python\generate_fixtures.py --check
py .python\generate_third_party_notices.py --check
py .python\check_repository.py
```

******

### 라이선스

******

프로젝트 코드는 [Mozilla Public License 2.0](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/LICENSE)으로 배포됩니다. 서드파티 구성 요소와 데이터는 서드파티 고지에서 확인할 수 있습니다.

- [제3자 고지 (THIRD_PARTY_NOTICES.md)](https://github.com/SuperMonster003/AutoJs6-Plugin-Three-Tally-Sheet/blob/master/THIRD_PARTY_NOTICES.md)

******

### 관련 링크

******

- AutoJs6 프로젝트: https://github.com/SuperMonster003/AutoJs6
