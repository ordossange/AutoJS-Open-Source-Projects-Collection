ML Kit OCR (Chinese) 基於 Google ML Kit 為 AutoJs6 指令碼辨識螢幕或圖片中的中文與英文等拉丁字母文字, 辨識在本機離線完成. 可以僅取得文字, 也可以同時取得每行文字的信賴度與位置.

### 開始使用

1. 確認 AutoJs6 外掛中心裡本外掛已啟用.
2. 在指令碼中呼叫 `ocr.mlkit()` 辨識目前螢幕, 或呼叫 `ocr.mlkit("圖片路徑")` 辨識圖片檔案, 範例見下文.

### 在指令碼中使用

辨識目前螢幕上的文字, 傳回文字陣列 (首次執行時會要求螢幕擷取權限):

```js
let texts = ocr.mlkit();
console.log(texts);
```

辨識圖片檔案中的文字:

```js
let texts = ocr.mlkit("./test.png");
console.log(texts);
```

需要信賴度與位置時改用 `detect`, 每項結果包含文字, 信賴度與矩形範圍:

```js
let results = ocr.mlkit.detect("./test.png");
results
    .filter((o) => o.confidence >= 0.8)
    .forEach((o) => console.log(o.text, o.bounds));
```

- 直接呼叫 `ocr()` 時, AutoJs6 依 ML Kit, Paddle, Rapid 的順序選用已啟用的 OCR 外掛, 因此會優先使用本外掛; 呼叫 `ocr.mlkit()` 可以固定使用本外掛.

### 執行需求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- 辨識螢幕時需要允許 AutoJs6 擷取螢幕畫面.

更多用法 (辨識區域, 結果篩選等) 見 AutoJs6 文件的 [光學字元識別 (OCR)](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) 章節.
