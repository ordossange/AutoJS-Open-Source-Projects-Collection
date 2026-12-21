// ====================================================================
// 商會訂單水晶總量 OCR 獨立測試腳本 (OCR_Crystal_Test.js)
// ====================================================================

function appendLog(msg) {
    console.log(msg);
}

appendLog("\n=========================================");
appendLog("🔍 開始進行「商會訂單：水晶總量」 OCR 測試...");

var debugDir = "/mnt/windows/BstSharedFolder/DebugImg/";
try { files.ensureDir(debugDir); } catch(e) {}
appendLog("💾 截圖將儲存至: " + debugDir);
appendLog("---------------------------------------");

if (!requestScreenCapture(false)) {
    appendLog("❌ 獲取截圖權限失敗");
    exit();
}
sleep(800);

var rawScreen = captureScreen();
if (!rawScreen) {
    appendLog("❌ 無法取得螢幕截圖！");
    exit();
}

// 將畫面統一縮放至 506.25 x 900
var screen;
if (rawScreen.getWidth() === 506 && rawScreen.getHeight() === 900) {
    screen = images.copy(rawScreen);
} else {
    screen = images.resize(rawScreen, [506.25, 900]); 
}
rawScreen.recycle();

// 測試區域：商會訂單中的水晶數量
var testRegions = [
    { name: "水晶總量", x: 251, y: 592, w: 142, h: 22 }
];

// 獨立定義 OCR 引擎 (優先抓 Paddle)
var ocrFn = null;
if (typeof ocr !== "undefined" && ocr.detect) {
    ocrFn = function(img) {
        try {
            var res = ocr.detect(img);
            if (!res) return "";
            if (typeof res === "string") return res;
            if (Array.isArray(res)) return res.map(function(item) { return item.text || item.label || item.words || ""; }).join(" | ");
            if (res.toArray) return res.toArray().map(function(item) { return item.text || String(item); }).join(" | ");
        } catch (e) {}
        return "";
    };
} else {
    appendLog("⚠️ 找不到 ocr.detect (未安裝外掛)，將使用內建引擎測試...");
    ocrFn = function(img) {
        if (typeof $gmlkit !== "undefined") return $gmlkit.ocr(img, "en");
        if (typeof gmlkit !== "undefined") return gmlkit.ocr(img, "en");
        if (typeof ocr !== "undefined" && ocr.recognizeText) return ocr.recognizeText(img);
        return "";
    }
}

for (var i = 0; i < testRegions.length; i++) {
    var r = testRegions[i];
    appendLog("🔍 辨識區域 [" + r.name + "]: " + r.x + ", " + r.y + ", " + r.w + " * " + r.h);

    var safeX = Math.max(0, r.x);
    var safeY = Math.max(0, r.y);
    var safeW = Math.min(screen.getWidth() - safeX, r.w);
    var safeH = Math.min(screen.getHeight() - safeY, r.h);

    var clipImg = images.clip(screen, safeX, safeY, safeW, safeH);
    var grayImg = images.grayscale(clipImg);
    
    images.save(clipImg, debugDir + "crystal_raw.png");
    images.save(grayImg, debugDir + "crystal_gray.png");

    var scales = [2, 3, 4];
    for (var s = 0; s < scales.length; s++) {
        var scale = scales[s];
        appendLog("   ➤ 測試 灰階 " + scale + "x:");
        
        var scaledImg = images.scale(grayImg, scale, scale);
        images.save(scaledImg, debugDir + "crystal_gray_" + scale + "x.png");

        var rawText = ocrFn(scaledImg);
        if (!rawText) rawText = "空白";

        // 解析測試
        var text = rawText.trim();
        var crystalCount = NaN;
        
        if (text !== "空白") {
            var crystalStr = text.split("/")[0].replace(/,/g, "").trim();
            crystalCount = parseInt(crystalStr);
        }

        var displayResult = isNaN(crystalCount) ? "解析失敗" : crystalCount;

        appendLog("      [灰階" + scale + "x] 原始: " + text + " ➜ 解析後數值: " + displayResult);

        scaledImg.recycle();
    }

    clipImg.recycle();
    grayImg.recycle();
    appendLog("---------------------------------------");
}

if (screen && screen.recycle) {
    screen.recycle();
}

appendLog("✅ 測試腳本執行完畢！");
appendLog("=========================================\n");
