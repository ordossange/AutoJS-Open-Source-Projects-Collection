ML Kit Barcode 플러그인은 Google ML Kit으로 AutoJs6 스크립트를 위해 화면이나 이미지 속 QR 코드와 바코드를 인식하며, 인식은 기기에서 완전히 오프라인으로 이루어집니다. AutoJs6의 `barcode` 모듈과 `qrcode` 모듈은 모두 이 플러그인으로 인식합니다.

### 시작하기

1. AutoJs6 플러그인 센터에서 이 플러그인이 사용 설정되어 있는지 확인합니다.
2. 스크립트에서 `qrcode()`를 호출하면 현재 화면의 QR 코드를 인식하고, `barcode("이미지 경로")`를 호출하면 이미지 속 바코드를 인식합니다. 예시는 아래를 참고하세요.

### 스크립트에서 사용하기

현재 화면의 QR 코드를 인식하여 첫 번째 결과의 텍스트를 반환하며, 결과가 없으면 `null`을 반환합니다 (처음 실행할 때 화면 캡처 권한을 요청합니다):

```js
let text = qrcode();
console.log(text);
```

이미지 파일 속 바코드 (QR 코드 포함)를 인식하여 첫 번째 결과의 텍스트를 반환합니다:

```js
let text = barcode("./barcode.png");
console.log(text);
```

형식과 위치 등의 정보가 필요하면 `detectAll`을 사용합니다. `format`으로 인식할 형식을 지정할 수 있습니다:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode`는 QR 코드만 인식합니다. `barcode`는 QR Code, Data Matrix, PDF417, EAN-13 등 지원하는 모든 형식을 인식합니다.
- 마지막 인수로 `true`를 전달하면 모든 결과를 반환합니다. 예를 들어 `barcode("./codes.png", true)`는 문자열 배열을 반환하며, 한 번의 호출로 최대 128개의 결과를 반환합니다.
- `detect`와 `detectAll`의 결과에서는 URL, Wi-Fi, 연락처 등 구조화된 내용도 읽을 수 있습니다. 예: `getUrl()`, `getWifi()`.

### 요구 사항

- Android 7.0 이상, AutoJs6 6.8.0 이상.
- 화면을 인식하려면 AutoJs6의 화면 캡처를 허용해야 합니다.

더 많은 사용법은 AutoJs6 문서의 [Barcode](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) 장과 [QR Code](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) 장을 참고하세요.
