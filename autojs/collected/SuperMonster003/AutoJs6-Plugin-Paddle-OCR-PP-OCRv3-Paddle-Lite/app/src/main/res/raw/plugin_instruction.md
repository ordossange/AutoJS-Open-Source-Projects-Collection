Paddle OCR (PP-OCRv3 Paddle Lite) recognizes the text on the screen or in images for AutoJs6 scripts, entirely offline on the device. It can return the text only, or also the confidence and position of each piece of text, for finding text on the screen or reading the content of images.

### Getting started

1. Make sure this plugin is enabled in the AutoJs6 Plugin Center.
2. Call `ocr.paddle()` in a script to recognize the current screen, or `ocr.paddle("path/to/image")` to recognize an image file; see the examples below.

### Using it in scripts

Recognize the text on the current screen and return an array of strings (the first run requests the screen capture permission):

```js
let texts = ocr.paddle();
console.log(texts);
```

Recognize the text in an image file:

```js
let texts = ocr.paddle("./test.png");
console.log(texts);
```

Use `detect` when the confidence and position are also needed; each result contains the text, its confidence and its bounding rectangle:

```js
let results = ocr.paddle.detect("./test.png");
results
    .filter((o) => o.confidence >= 0.8)
    .forEach((o) => console.log(o.text, o.bounds));
```

- PP-OCRv3 is also available as the Paddle OCR (PP-OCRv3) plugin based on ONNX Runtime, which supports more device architectures and languages and is generally recommended; the two can be installed at the same time.
- When several Paddle OCR plugins are installed, the default one can be adjusted under "Variant priority" on this plugin's settings screen, or specified per call, for example `ocr.paddle("./test.png", { variant: "v3-paddle-lite" })`.

### Requirements

- Android 7.0 or later and AutoJs6 6.8.0 or later.
- The device must be arm64-v8a or armeabi-v7a; x86 and x86_64 devices (such as most emulators on computers) are not supported.
- Recognizing the screen requires allowing AutoJs6 to capture the screen.

See the [Optical Character Recognition (OCR)](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) chapter of the AutoJs6 documentation for more usage, such as recognition regions and filtering results.
