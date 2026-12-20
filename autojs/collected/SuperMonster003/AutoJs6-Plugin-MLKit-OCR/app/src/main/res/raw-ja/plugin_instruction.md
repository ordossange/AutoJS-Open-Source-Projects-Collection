ML Kit OCR (Chinese) は Google ML Kit を使い, AutoJs6 のスクリプトのために画面や画像内の中国語と英語などのラテン文字を認識します. 認識は端末上で完全にオフラインで行われます. 文字だけを取得することも, 各行の信頼度と位置も合わせて取得することもできます.

### はじめに

1. AutoJs6 のプラグインセンターでこのプラグインが有効になっていることを確認します.
2. スクリプトで `ocr.mlkit()` を呼び出すと現在の画面を認識し, `ocr.mlkit("画像のパス")` を呼び出すと画像ファイルを認識します. 例は下記を参照してください.

### スクリプトでの使い方

現在の画面上の文字を認識し, 文字列の配列を返します (初回実行時にスクリーンキャプチャの権限を求めます):

```js
let texts = ocr.mlkit();
console.log(texts);
```

画像ファイル内の文字を認識します:

```js
let texts = ocr.mlkit("./test.png");
console.log(texts);
```

信頼度と位置も必要な場合は `detect` を使います. 各結果には文字, 信頼度, 矩形範囲が含まれます:

```js
let results = ocr.mlkit.detect("./test.png");
results
    .filter((o) => o.confidence >= 0.8)
    .forEach((o) => console.log(o.text, o.bounds));
```

- `ocr()` を直接呼び出すと, AutoJs6 は ML Kit, Paddle, Rapid の順で有効な OCR プラグインを選ぶため, このプラグインが優先されます. 常にこのプラグインを使うには `ocr.mlkit()` を呼び出します.

### 動作要件

- Android 7.0 以降, AutoJs6 6.8.0 以降.
- 画面を認識するには, AutoJs6 にスクリーンキャプチャを許可する必要があります.

認識範囲の指定や結果の絞り込みなど, その他の使い方は AutoJs6 ドキュメントの [Optical Character Recognition (OCR)](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) の章を参照してください.
