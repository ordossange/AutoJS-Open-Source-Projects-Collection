// ============================================================================
// [測試腳本] 地下城領獎次數 OCR 測試 (100% 獨立運作版本)
// ============================================================================

if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}
toastLog("截圖權限獲取成功，開始測試地下城次數 OCR...");
sleep(500);

var originalImg = captureScreen();
var dw = originalImg.getWidth();
var dh = originalImg.getHeight();

var fx = 506.25 / dw;
var fy = 900 / dh;
var screen = images.scale(originalImg, fx, fy);

// --- Helper: OCR ---
function getOcrFunction() {
    if (typeof paddle !== "undefined" && paddle.ocrText) return function (img) { return paddle.ocrText(img); };
    if (typeof $paddle !== "undefined" && $paddle.ocrText) return function (img) { return $paddle.ocrText(img); };
    if (typeof $gmlkit !== "undefined") return function (img) { return $gmlkit.ocr(img, "en"); };
    if (typeof gmlkit !== "undefined") return function (img) { return gmlkit.ocr(img, "en"); };
    if (typeof ocr !== "undefined" && ocr.recognizeText) return function (img) { return ocr.recognizeText(img); };
    if (typeof $ocr !== "undefined" && $ocr.recognizeText) return function (img) { return $ocr.recognizeText(img); };
    if (typeof ocr !== "undefined" && ocr.detect) return function(img) {
        var res = ocr.detect(img);
        if (res && res.length > 0) return res.map(function(r) { return r.label || r.text || ""; }).join("");
        return "";
    };
    return function () { return ""; };
}
var ocrFn = getOcrFunction();

var region = [199, 94, 43, 22];
var clip = images.clip(screen, region[0], region[1], region[2], region[3]);
var gray = images.grayscale(clip);
var scaled = images.scale(gray, 2, 2);
var rawText = (ocrFn(scaled) + "").trim();

console.log("=== 地下城次數 OCR 測試 ===");
console.log("原始辨識結果: \"" + rawText + "\"");

var clean = rawText.replace(/\s+/g, "")
                   .replace(/[vV]\/?/g, "1/")
                   .replace(/[oO]/g, "0")
                   .replace(/[sS]/g, "5")
                   .replace(/[iIlL]/g, "1")
                   .replace(/[zZ]/g, "2")
                   .replace(/[qQ]/g, "9");
console.log("清洗後字串: \"" + clean + "\"");

var match = clean.match(/(\d+)\/(\d+)/);
if (match) {
    var cur = parseInt(match[1]);
    var total = parseInt(match[2]);
    console.log("✅ 解析成功: " + cur + "/" + total);
    if (cur >= total) {
        console.log("🎉 已達完成目標 (" + cur + "/" + total + ")，無需補掃蕩。");
    } else {
        var missing = total - cur;
        console.log("⚠️ 尚欠次數: " + missing + " 次，需補掃蕩！");
    }
} else {
    console.log("❌ 無法匹配 X/X 格式");
}

scaled.recycle();
gray.recycle();
clip.recycle();
screen.recycle();
originalImg.recycle();

toastLog("地下城 OCR 測試完畢");
