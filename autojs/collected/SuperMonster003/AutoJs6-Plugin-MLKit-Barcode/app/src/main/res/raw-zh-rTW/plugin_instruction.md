ML Kit Barcode 基於 Google ML Kit 為 AutoJs6 指令碼辨識螢幕或圖片中的 QR 碼與條碼, 辨識在本機離線完成. AutoJs6 的 `barcode` 與 `qrcode` 模組都由本外掛提供辨識能力.

### 開始使用

1. 確認 AutoJs6 外掛中心裡本外掛已啟用.
2. 在指令碼中呼叫 `qrcode()` 辨識目前螢幕上的 QR 碼, 或呼叫 `barcode("圖片路徑")` 辨識圖片中的條碼, 範例見下文.

### 在指令碼中使用

辨識目前螢幕上的 QR 碼, 傳回第一個結果的文字, 沒有結果時傳回 `null` (首次執行時會要求螢幕擷取權限):

```js
let text = qrcode();
console.log(text);
```

辨識圖片檔案中的條碼 (包括 QR 碼), 傳回第一個結果的文字:

```js
let text = barcode("./barcode.png");
console.log(text);
```

需要格式與位置等資訊時改用 `detectAll`, 並可以用 `format` 只辨識指定的格式:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` 只辨識 QR 碼; `barcode` 辨識全部支援的格式, 包括 QR Code, Data Matrix, PDF417, EAN-13 等.
- 在末尾傳入 `true` 可以傳回全部結果, 例如 `barcode("./codes.png", true)` 傳回文字陣列; 單次呼叫最多傳回 128 個結果.
- `detect` 與 `detectAll` 的結果還可以讀取網址, Wi-Fi, 聯絡人等結構化內容, 例如 `getUrl()` 與 `getWifi()`.

### 執行需求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- 辨識螢幕時需要允許 AutoJs6 擷取螢幕畫面.

更多用法見 AutoJs6 文件的 [條碼 (Barcode)](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) 與 [QR 碼 (QR Code)](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) 章節.
