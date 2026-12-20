ML Kit OCR (Chinese) uses Google ML Kit to recognize Chinese and Latin-script text such as English on the screen or in images for AutoJs6 scripts, entirely offline on the device. It can return the text only, or also the confidence and position of each line of text.

### Getting started

1. Make sure this plugin is enabled in the AutoJs6 Plugin Center.
2. Call `ocr.mlkit()` in a script to recognize the current screen, or `ocr.mlkit("path/to/image")` to recognize an image file; see the examples below.

### Using it in scripts

Recognize the text on the current screen and return an array of strings (the first run requests the screen capture permission):

```js
let texts = ocr.mlkit();
console.log(texts);
```

Recognize the text in an image file:

```js
let texts = ocr.mlkit("./test.png");
console.log(texts);
```

Use `detect` when the confidence and position are also needed; each result contains the text, its confidence and its bounding rectangle:

```js
let results = ocr.mlkit.detect("./test.png");
results
    .filter((o) => o.confidence >= 0.8)
    .forEach((o) => console.log(o.text, o.bounds));
```

- When `ocr()` is called directly, AutoJs6 picks an enabled OCR plugin in the order ML Kit, Paddle, Rapid, so this plugin is used first; call `ocr.mlkit()` to always use this plugin.

### Requirements

- Android 7.0 or later and AutoJs6 6.8.0 or later.
- Recognizing the screen requires allowing AutoJs6 to capture the screen.

See the [Optical Character Recognition (OCR)](https://supermonster003.github.io/AutoJs6-Documentation/#/ocr) chapter of the AutoJs6 documentation for more usage, such as recognition regions and filtering results.
