## Run Demo (Auto.js)

```javascript
requestScreenCapture();

let img = captureScreen();
let outPath = "/sdcard/test_result.txt";

// Save screenshot temporarily
let tmpPath = "/sdcard/test.png";
images.save(img, tmpPath);

// Convert image file to base64
let bytes = files.readBytes(tmpPath);
let b64 = android.util.Base64.encodeToString(bytes, android.util.Base64.NO_WRAP);

// Send request to local OCR service
let r = http.postJson("http://127.0.0.1:17171/ocr", {
    imageBase64: b64
});

let s = r.body.string();
log("server=" + s);

let obj = JSON.parse(s);

if (obj.code === 0) {
    files.write(outPath, obj.text);
    log("OCR result saved to: " + outPath);
    log("OCR text: " + obj.text);
} else {
    log("OCR failed: " + obj.msg);
}
