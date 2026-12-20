Pinyin4j 플러그인은 AutoJs6 스크립트에 글자 단위의 한자 로마자 변환을 제공합니다. 스크립트는 전역 모듈 `pinyin4j` 를 통해 중국어를 형식을 조정할 수 있는 병음 문자열로 변환하고, 각 글자의 한어병음, 웨이드-자일스 등 여러 체계에서의 모든 발음을 조회하며, 숫자 성조를 성조 부호로 바꿀 수 있습니다.

### 시작하기

1. AutoJs6 플러그인 센터에서 이 플러그인이 활성화되어 있는지 확인합니다.
2. 스크립트에서 `console.log(pinyin4j.of("拼音"))` 을 실행합니다. `pinyin` 이 출력되면 플러그인을 사용할 수 있습니다. 다른 사용법은 아래를 참고하세요.

### 스크립트에서 사용하기

`pinyin4j.of` 는 병음 문자열을 반환하며 기본값은 소문자, 성조 없음입니다. `pinyin4j.as` 는 숫자 성조를 성조 부호로 바꿉니다:

```js
console.log(pinyin4j.of("汉语拼音"));                             // "hanyupinyin"
console.log(pinyin4j.of("汉语拼音", " "));                        // "han yu pin yin"
console.log(pinyin4j.of("汉语拼音", { tone: "MARK", sep: " " })); // "hàn yǔ pīn yīn"
console.log(pinyin4j.as("han4 yu3 pin1 yin1"));                   // "hàn yǔ pīn yīn"
```

`pinyin4j.readings` 는 각 글자의 모든 발음을 반환하며, `system` 옵션으로 로마자 표기 체계를 바꿀 수 있습니다:

```js
console.log(JSON.stringify(pinyin4j.readings("重A")));                          // [["zhong4","chong2"],["A"]]
console.log(JSON.stringify(pinyin4j.readings("间", { system: "WADE_GILES" }))); // [["chien1","chien4"]]
```

AutoJs6 6.8.1 이상에서는 원본 Pinyin4j 라이브러리의 Java 클래스를 스크립트에서 직접 사용할 수도 있습니다:

```js
let PinyinHelper = net.sourceforge.pinyin4j.PinyinHelper;
console.log(PinyinHelper.toHanyuPinyinStringArray("汉".charCodeAt(0))[0]); // han4
```

- `of` 의 `tone` 옵션은 성조 형식을 정합니다: `WITHOUT_TONE` (기본값), `WITH_TONE_NUMBER` 또는 `WITH_TONE_MARK` 이며, `NO`, `NUMBER`, `MARK` 로 줄여 쓸 수도 있습니다.
- `case` 옵션은 대소문자, `v` 옵션은 ü 의 표기, `sep` 옵션은 음절 사이의 구분자를 정합니다. 두 번째 인수로 문자열을 전달하면 구분자로 사용됩니다.
- `readings` 의 `system` 옵션에는 `HANYU` (기본값), `TONGYONG`, `WADE_GILES`, `YALE` 등을 지정할 수 있습니다.
- Node.js 에서는 `require('autojs6:pinyin4j')` 로 불러오고, Bun 에서는 `host.pinyin4j` 를 사용합니다. 메서드는 같으며 모두 Promise 를 반환합니다.

### 요구 사항

- Android 7.0 이상, AutoJs6 6.8.0 이상.
- `net.sourceforge.pinyin4j` 의 Java 클래스를 직접 사용하려면 AutoJs6 6.8.1 이상이 필요합니다.
- 변환은 기기에서 오프라인으로 이루어지며 네트워크나 추가 권한이 필요하지 않습니다.

### 자주 묻는 질문

**`pinyin4j` 호출 시 예외가 발생하는 이유**

AutoJs6 가 사용할 수 있는 Pinyin4j 플러그인을 찾지 못하면 호출 시 예외가 발생합니다. 대개 이 플러그인이 플러그인 센터에서 꺼져 있거나 버전이 AutoJs6 와 호환되지 않는 경우입니다. 플러그인 센터에서 이 플러그인을 활성화하거나 업데이트한 뒤 스크립트를 다시 실행하세요.

**Pinyin 플러그인과의 차이**

두 플러그인은 서로 독립적이며 함께 설치할 수 있습니다. 이 플러그인은 `pinyin4j` 모듈을 제공하여 병음 문자열을 반환하고 여러 로마자 표기 체계를 지원합니다. Pinyin 플러그인은 `pinyin` 모듈을 제공하여 글자별 후보 발음을 반환하고 단어 분할, 성씨 모드, 지명 모드를 지원합니다.

모든 메서드와 옵션은 [AutoJs6 문서 > Pinyin4j](https://supermonster003.github.io/AutoJs6-Documentation/#/pinyin4j) 를, 기타 정보는 [프로젝트 홈페이지](https://github.com/SuperMonster003/AutoJs6-Plugin-Pinyin4j) 를 참고하세요.
