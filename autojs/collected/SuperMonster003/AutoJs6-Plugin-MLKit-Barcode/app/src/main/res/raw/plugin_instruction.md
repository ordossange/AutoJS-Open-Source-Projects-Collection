ML Kit Barcode uses Google ML Kit to recognize QR codes and barcodes on the screen or in images for AutoJs6 scripts, entirely offline on the device. The `barcode` and `qrcode` modules of AutoJs6 both rely on this plugin for recognition.

### Getting started

1. Make sure this plugin is enabled in the AutoJs6 Plugin Center.
2. Call `qrcode()` in a script to recognize QR codes on the current screen, or `barcode("path/to/image")` to recognize barcodes in an image; see the examples below.

### Using it in scripts

Recognize a QR code on the current screen and return the text of the first result, or `null` when there is none (the first run requests the screen capture permission):

```js
let text = qrcode();
console.log(text);
```

Recognize a barcode (including QR codes) in an image file and return the text of the first result:

```js
let text = barcode("./barcode.png");
console.log(text);
```

Use `detectAll` when the format, position and other details are needed; `format` limits recognition to the given formats:

```js
let results = barcode.detectAll("./codes.png", {
    format: [ "QR_CODE", "EAN_13" ],
});
results.forEach((result) => {
    console.log(result.getFormatName(), result.getRawValue(), result.getBoundingBox());
});
```

- `qrcode` recognizes QR codes only; `barcode` recognizes all supported formats, such as QR Code, Data Matrix, PDF417 and EAN-13.
- Pass `true` as the last argument to return all results, for example `barcode("./codes.png", true)` returns an array of strings; one call returns at most 128 results.
- Results of `detect` and `detectAll` also provide structured content such as URLs, Wi-Fi and contacts, for example `getUrl()` and `getWifi()`.

### Requirements

- Android 7.0 or later and AutoJs6 6.8.0 or later.
- Recognizing the screen requires allowing AutoJs6 to capture the screen.

See the [Barcode](https://supermonster003.github.io/AutoJs6-Documentation/#/barcode) and [QR Code](https://supermonster003.github.io/AutoJs6-Documentation/#/qrcode) chapters of the AutoJs6 documentation for more usage.
