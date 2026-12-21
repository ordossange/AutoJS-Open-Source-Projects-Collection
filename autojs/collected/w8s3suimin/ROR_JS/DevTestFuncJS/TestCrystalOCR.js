// 獨立運作版本，無外部依賴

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

function testOCR() {
    // 取得截圖並縮放至基準比例
    var originalImg = captureScreen();
    var fx = 506.25 / originalImg.getWidth();
    var fy = 900 / originalImg.getHeight();
    var img = images.scale(originalImg, fx, fy);
    
    // 讀取 Crystal_Icon.png (考慮相對路徑或絕對路徑，若單檔案運作可依賴 files.path("./App/Images/Crystal_Icon.png"))
    var iconPath = files.path("./App/Images/Crystal_Icon.png");
    if (!files.exists(iconPath)) iconPath = files.path("../App/Images/Crystal_Icon.png"); // 兼容在 DevTestFuncJS 內執行的情況
    
    var crystalIcon = images.read(iconPath);
    if (!crystalIcon) {
        console.error("找不到 Crystal_Icon.png (尋找路徑: " + iconPath + ")");
        img.recycle(); originalImg.recycle();
        return;
    }
    
    // 搜尋範圍起點: (246, 61) 尺寸: 60 x 372 (為了匹配不同解析度，加大搜尋範圍)
    var clipRegion = images.clip(img, 246, 61, 60, 372);
    var match = images.findImage(clipRegion, crystalIcon, { threshold: 0.8 });
    
    if (match) {
        var realX = 246 + match.x;
        var realY = 61 + match.y;
        console.log("找到水晶圖標，位置 (相對於 506.25x900): " + realX + ", " + realY);
        
        var valueLeft = realX + 27;
        var valueTop = realY - 2;
        if (valueLeft < 0) valueLeft = 0;
        if (valueTop < 0) valueTop = 0;
        
        var valueClip = images.clip(img, valueLeft, valueTop, 127, 34);
        var scaledValueClip = images.scale(valueClip, 2, 2); 
        
        // 執行簡單 OCR
        var rawText = String(ocrFn(scaledValueClip));
        console.log("OCR 原始辨識結果: " + rawText);
        
        // 清理數據
        var cleanText = rawText.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
        var crystalStr = cleanText.split("/")[0].replace(/,/g, "").trim();
        var crystalCount = parseInt(crystalStr);
        
        if (!isNaN(crystalCount) && crystalCount >= 0) {
            console.log("💎 成功解析水晶數量: " + crystalCount);
        } else {
            console.log("⚠️ 無法正確解析水晶數量 (解析結果: " + crystalCount + ")");
        }
        
        var savePath = "/mnt/windows/BstSharedFolder/DebugImg/crystal_ocr_debug.png";
        files.ensureDir(savePath);
        images.save(scaledValueClip, savePath);
        console.log("📸 已儲存裁切截圖至共享資料夾: " + savePath);
        
        valueClip.recycle();
        scaledValueClip.recycle();
    } else {
        console.log("未能找到水晶圖標，請確認目前是否在開啟了「更多」的交易面板");
    }
    
    clipRegion.recycle();
    crystalIcon.recycle();
    img.recycle();
    originalImg.recycle();
}

console.log("=== 開始測試水晶 OCR ===");
requestScreenCapture(false);
testOCR();
console.log("=== 測試結束 ===");
