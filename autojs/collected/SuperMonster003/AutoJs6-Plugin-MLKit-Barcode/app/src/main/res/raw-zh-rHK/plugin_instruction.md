ML Kit Barcode 基於 Google ML Kit 為 AutoJs6 腳本識別螢幕或圖片中的二維碼與條碼, 識別在本機離線完成. AutoJs6 的 `barcode` 與 `qrcode` 模組都由本插件提供識別能力.

### 開始使用

1. 確認 AutoJs6 插件中心裏本插件已啟用.
2. 在腳本中調用 `qrcode()` 識別目前螢幕上的二維碼, 或調用 `barcode("圖片路徑")` 識別圖片中的條碼, 範例見下文.

### 在腳本中使用

識別目前螢幕上的二維碼, 傳回首個結果的文字, 沒有結果時傳回 `null` (首次運行時會請求截圖權限):

```js
let text = qrcode();
console.log(text);
```

識別圖片檔案中的條碼 (包括二維碼), 傳回首個結果的文字:

```js
let text = barcode("./barcode.png");
console.log(text);
```

需要格式與位置等資訊時改用 `detectAll`, 並可以用 `format` 只識別指定的格式:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` 只識別二維碼; `barcode` 識別全部支援的格式, 包括 QR Code, Data Matrix, PDF417, EAN-13 等.
- 在末尾傳入 `true` 可以傳回全部結果, 例如 `barcode("./codes.png", true)` 傳回文字陣列; 單次調用最多傳回 128 個結果.
- `detect` 與 `detectAll` 的結果還可以讀取網址, Wi-Fi, 聯絡人等結構化內容, 例如 `getUrl()` 與 `getWifi()`.

### 運行要求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- 識別螢幕時需要允許 AutoJs6 截圖.

更多用法見 AutoJs6 文檔的 [條碼 (Barcode)](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) 與 [二維碼 (QR Code)](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) 章節.
