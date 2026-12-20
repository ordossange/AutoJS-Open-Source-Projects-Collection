ML Kit Barcode 基于 Google ML Kit 为 AutoJs6 脚本识别屏幕或图片中的二维码与条形码, 识别在本机离线完成. AutoJs6 的 `barcode` 与 `qrcode` 模块都由本插件提供识别能力.

### 开始使用

1. 确认 AutoJs6 插件中心里本插件已启用.
2. 在脚本中调用 `qrcode()` 识别当前屏幕上的二维码, 或调用 `barcode("图片路径")` 识别图片中的条码, 示例见下文.

### 在脚本中使用

识别当前屏幕上的二维码, 返回首个结果的文字, 没有结果时返回 `null` (首次运行时会请求截图权限):

```js
let text = qrcode();
console.log(text);
```

识别图片文件中的条码 (包括二维码), 返回首个结果的文字:

```js
let text = barcode("./barcode.png");
console.log(text);
```

需要格式与位置等信息时改用 `detectAll`, 并可以用 `format` 只识别指定的格式:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` 只识别二维码; `barcode` 识别全部支持的格式, 包括 QR Code, Data Matrix, PDF417, EAN-13 等.
- 在末尾传入 `true` 可以返回全部结果, 例如 `barcode("./codes.png", true)` 返回文字数组; 单次调用最多返回 128 个结果.
- `detect` 与 `detectAll` 的结果还可以读取网址, Wi-Fi, 联系人等结构化内容, 例如 `getUrl()` 与 `getWifi()`.

### 运行要求

- Android 7.0 或更高版本, AutoJs6 6.8.0 或更高版本.
- 识别屏幕时需要允许 AutoJs6 截图.

更多用法见 AutoJs6 文档的 [条码 (Barcode)](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) 与 [二维码 (QR Code)](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) 章节.
