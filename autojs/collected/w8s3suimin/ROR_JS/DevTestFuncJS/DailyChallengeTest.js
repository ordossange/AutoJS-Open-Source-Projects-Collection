// ====================================================================
// 活動每日挑戰 獨立測試與 OCR 診斷腳本 (DailyChallengeTest.js)
// ====================================================================
// 💡 本腳本 100% 獨立運作，不引用任何外部元件或自定義工具類（符合規範）。
//    用途：
//    1. 協助使用者在第二頁針對 4 個日常卡片、3 個周度卡片進行局部裁剪與 OCR。
//    2. 提供自適應 OCR 糾錯映射，已解決 "委委託板任務" 重複取代 Bug，並新增紅月與派遣糾錯。
// ====================================================================

var _source = engines.myEngine().source.toString();
var rootDir = "";

if (_source.indexOf("$remote") !== -1) {
    var candidates = [
        "/mnt/windows/BstSharedFolder/ROR_JS",
        "/mnt/windows/BstSharedFolder/SharedFolder/ROR_JS",
        "/sdcard/ROR_JS",
        files.path("./"),
        files.path("../")
    ];
    for (var i = 0; i < candidates.length; i++) {
        if (files.exists(candidates[i] + "/Images")) {
            rootDir = candidates[i];
            break;
        }
    }
} else {
    var cleanSource = _source.replace(/^file:\/\//, "");
    var idx = cleanSource.lastIndexOf("/TestFuncJS/");
    if (idx !== -1) rootDir = cleanSource.substring(0, idx);
}
if (!rootDir) rootDir = files.cwd();

var DEBUG_DIR = files.join(rootDir, "DebugImg");
files.ensureDir(DEBUG_DIR + "/");

console.log("=========================================");
console.log("📂 專案根目錄: " + rootDir);
console.log("📂 偵錯圖片儲存: " + DEBUG_DIR);
console.log("=========================================");

// 1. 請求擷圖權限
if (!requestScreenCapture(false)) {
    console.error("❌ 獲取截圖權限失敗");
    exit();
}
sleep(800);

var rawScreen = captureScreen();
if (!rawScreen) {
    console.error("❌ 擷取原始畫面失敗");
    exit();
}
var screen = images.resize(rawScreen, [506.25, 900]);
rawScreen.recycle();

// 儲存完整畫面以備比對
images.save(screen, files.join(DEBUG_DIR, "dc_p2_full_screen.png"));

/**
 * 取得與快取系統中最佳的 OCR 引擎
 */
var _cachedOcrFn = null;
function getOcrEngine() {
    if (_cachedOcrFn) return _cachedOcrFn;
    var rawFn = null;
    try {
        if (typeof paddle !== "undefined" && paddle.ocrText) rawFn = function (img) { return paddle.ocrText(img); };
        else if (typeof $paddle !== "undefined" && $paddle.ocrText) rawFn = function (img) { return $paddle.ocrText(img); };
        else if (typeof $gmlkit !== "undefined") rawFn = function (img) { return $gmlkit.ocr(img, "en"); };
        else if (typeof gmlkit !== "undefined") rawFn = function (img) { return gmlkit.ocr(img, "en"); };
        else if (typeof ocr !== "undefined" && ocr.recognizeText) rawFn = function (img) { return ocr.recognizeText(img); };
        else if (typeof $ocr !== "undefined" && $ocr.recognizeText) rawFn = function (img) { return $ocr.recognizeText(img); };
    } catch (e) { }

    if (!rawFn) rawFn = function () { return ""; };

    _cachedOcrFn = function (img) {
        var r = null;
        try { r = rawFn(img); } catch (e) { }
        var t = "";
        if (typeof r === "string") t = r;
        else if (r && typeof r.text === "string") t = r.text;
        else if (Array.isArray(r)) t = r.map(function(item) { return (item && item.text) ? item.text : String(item); }).join(" ");
        else if (r !== null && r !== undefined) t = String(r);
        return t.trim();
    };
    return _cachedOcrFn;
}

var ocrFn = getOcrEngine();

/**
 * OCR 文字糾錯過濾器
 */
function cleanOcrText(text) {
    if (!text) return "";
    text = text.replace(/[\s|]+/g, ""); // 去除空格、換行與 "|" 雜訊
    text = text.replace("捐捉", "捕捉");
    text = text.replace("廟物派道", "寵物派遣");
    text = text.replace("紅月入優", "紅月入侵");
    text = text.replace("王手霸賽", "獸王爭霸賽");
    text = text.replace(/M[vw]P/ig, "MVP");
    text = text.replace(/次VP/ig, "次MVP");
    text = text.replace(/次物/g, "次寵物");
    text = text.replace(/E(\d+)MINI/ig, "挑戰$1次MINI");
    
    // 💡 修正：防重複取代 Bug (避免 委託板任務 -> 委委託板任務)
    if (text.indexOf("委託板任務") === -1) {
        text = text.replace("託板任務", "委託板任務");
    }
    return text;
}

/**
 * 模糊比對演算法：判斷兩個字串的字元重合度是否超過指定門檻 (預設 80%)
 */
function isFuzzyMatch(taskName, keyword, threshold) {
    if (!taskName || !keyword) return false;
    var th = threshold || 0.8;
    
    var tClean = cleanOcrText(taskName).replace(/[完成挑戰參與次數]/g, "");
    var kClean = cleanOcrText(keyword).replace(/[完成挑戰參與次數]/g, "");
    
    if (tClean.indexOf(kClean) !== -1 || kClean.indexOf(tClean) !== -1) return true;
    
    var matches = 0;
    var uniqueKeyChars = "";
    for (var i = 0; i < kClean.length; i++) {
        if (uniqueKeyChars.indexOf(kClean[i]) === -1) {
            uniqueKeyChars += kClean[i];
        }
    }
    
    for (var j = 0; j < uniqueKeyChars.length; j++) {
        if (tClean.indexOf(uniqueKeyChars[j]) !== -1) {
            matches++;
        }
    }
    
    var ratio = matches / uniqueKeyChars.length;
    return ratio >= th;
}

// 💡 移植您調整好的卡片文字判讀區域 (506x900 座標)
var dailyRegions = [
    { id: 1, name: "日常卡片 1", rect: [25, 302, 100, 20] },
    { id: 2, name: "日常卡片 2", rect: [140, 332, 100, 20] },
    { id: 3, name: "日常卡片 3", rect: [257, 294, 100, 20] },
    { id: 4, name: "日常卡片 4", rect: [375, 322, 100, 20] }
];

var weeklyRegions = [
    { id: 1, name: "周度卡片 1", rect: [60, 600, 120, 20] },
    { id: 2, name: "周度卡片 2", rect: [195, 571, 120, 20] },
    { id: 3, name: "周度卡片 3", rect: [325, 610, 120, 20] }
];

console.log("\n=========================================");
console.log("🔍 開始日常挑戰卡片局部 OCR 判讀測試...");
console.log("=========================================");

dailyRegions.forEach(function(item) {
    var rx = item.rect[0], ry = item.rect[1], rw = item.rect[2], rh = item.rect[3];
    var clip = images.clip(screen, rx, ry, rw, rh);
    
    // 儲存裁剪的小圖片
    var imgName = "dc_test_daily_" + item.id + "_rect.png";
    images.save(clip, files.join(DEBUG_DIR, imgName));

    var gray = images.grayscale(clip);
    var scaled3 = images.scale(gray, 3, 3);
    var rawText = ocrFn(scaled3);
    var cleanedText = cleanOcrText(rawText);

    gray.recycle();
    scaled3.recycle();
    clip.recycle();

    console.log("👉【" + item.name + "】 區域: [" + rx + ", " + ry + ", " + rw + ", " + rh + "]");
    console.log("   - 原始 OCR: \"" + rawText + "\"");
    console.log("   - 糾錯後結果: \"" + cleanedText + "\"");
});

console.log("\n=========================================");
console.log("🔍 開始周度挑戰卡片局部 OCR 判讀測試...");
console.log("=========================================");

weeklyRegions.forEach(function(item) {
    var rx = item.rect[0], ry = item.rect[1], rw = item.rect[2], rh = item.rect[3];
    var clip = images.clip(screen, rx, ry, rw, rh);
    
    // 儲存裁剪的小圖片
    var imgName = "dc_test_weekly_" + item.id + "_rect.png";
    images.save(clip, files.join(DEBUG_DIR, imgName));

    var gray = images.grayscale(clip);
    var scaled3 = images.scale(gray, 3, 3);
    var rawText = ocrFn(scaled3);
    var cleanedText = cleanOcrText(rawText);

    gray.recycle();
    scaled3.recycle();
    clip.recycle();

    console.log("👉【" + item.name + "】 區域: [" + rx + ", " + ry + ", " + rw + ", " + rh + "]");
    console.log("   - 原始 OCR: \"" + rawText + "\"");
    console.log("   - 糾錯後結果: \"" + cleanedText + "\"");
});

screen.recycle();
console.log("\n=========================================");
console.log("✅ 任務局部 OCR 測試完成！");
console.log("💾 裁剪的卡片小圖已存入: " + DEBUG_DIR);
console.log("=========================================");
