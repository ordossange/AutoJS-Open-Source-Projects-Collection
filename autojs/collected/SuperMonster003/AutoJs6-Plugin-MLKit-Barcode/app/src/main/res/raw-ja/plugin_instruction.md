ML Kit Barcode は Google ML Kit を使い, AutoJs6 のスクリプトのために画面や画像内の QR コードとバーコードを認識します. 認識は端末上で完全にオフラインで行われます. AutoJs6 の `barcode` モジュールと `qrcode` モジュールは, どちらもこのプラグインで認識を行います.

### はじめに

1. AutoJs6 のプラグインセンターでこのプラグインが有効になっていることを確認します.
2. スクリプトで `qrcode()` を呼び出すと現在の画面上の QR コードを認識し, `barcode("画像のパス")` を呼び出すと画像内のバーコードを認識します. 例は下記を参照してください.

### スクリプトでの使い方

現在の画面上の QR コードを認識し, 最初の結果の文字列を返します. 結果がない場合は `null` を返します (初回実行時にスクリーンキャプチャの権限を求めます):

```js
let text = qrcode();
console.log(text);
```

画像ファイル内のバーコード (QR コードを含む) を認識し, 最初の結果の文字列を返します:

```js
let text = barcode("./barcode.png");
console.log(text);
```

形式や位置などの情報が必要な場合は `detectAll` を使います. `format` で認識する形式を指定できます:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` は QR コードのみを認識します. `barcode` は QR Code, Data Matrix, PDF417, EAN-13 など, 対応するすべての形式を認識します.
- 最後の引数に `true` を渡すとすべての結果を返します. 例えば `barcode("./codes.png", true)` は文字列の配列を返します. 1 回の呼び出しで返る結果は最大 128 件です.
- `detect` と `detectAll` の結果からは, URL, Wi-Fi, 連絡先などの構造化された内容も読み取れます. 例: `getUrl()`, `getWifi()`.

### 動作要件

- Android 7.0 以降, AutoJs6 6.8.0 以降.
- 画面を認識するには, AutoJs6 にスクリーンキャプチャを許可する必要があります.

その他の使い方は AutoJs6 ドキュメントの [Barcode](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) と [QR Code](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) の章を参照してください.
