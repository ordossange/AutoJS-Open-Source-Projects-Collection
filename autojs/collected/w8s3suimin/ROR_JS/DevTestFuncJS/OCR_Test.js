// ====================================================================
// 角色選擇面板 OCR 獨立測試腳本 (OCR_Test.js)
// ====================================================================

function appendLog(msg) {
    console.log(msg);
}

appendLog("\n=========================================");
appendLog("🔍 開始進行「角色選擇面板」 9 區塊 OCR 測試...");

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

// 定義三個角色的 9 個座標區域
var charRegions = {
    1: {
        name: { x: 28, y: 724, w: 110, h: 20 },
        profession: { x: 30, y: 751, w: 103, h: 13 },
        level: { x: 54, y: 770, w: 60, h: 8 }
    },
    2: {
        name: { x: 196, y: 724, w: 110, h: 20 },
        profession: { x: 196, y: 751, w: 110, h: 13 },
        level: { x: 220, y: 770, w: 60, h: 8}
    },
    3: {
        name: { x: 370, y: 724, w: 105, h: 20 },
        profession: { x: 373, y: 751, w: 104, h: 13 },
        level: { x: 388, y: 770, w: 63, h: 8 }
    }
};

// 獨立定義 OCR 引擎 (優先抓 Paddle)
var ocrFn = null;
if (typeof ocr !== "undefined" && ocr.detect) {
    ocrFn = function(img) {
        try {
            var res = ocr.detect(img);
            if (!res) return "";
            if (typeof res === "string") return res;
            if (Array.isArray(res)) return res.map(function(item) { return item.text || item.label || item.words || ""; }).join("");
            if (res.toArray) return res.toArray().map(function(item) { return item.text || String(item); }).join("");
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

function doOCR(r, i, typeName) {
    var padding = 4; // 增加 4 像素的邊緣留白
    var safeX = Math.max(0, r.x - padding);
    var safeY = Math.max(0, r.y - padding);
    var safeW = Math.min(screen.getWidth() - safeX, r.w + padding * 2);
    var safeH = Math.min(screen.getHeight() - safeY, r.h + padding * 2);

    var clipImg = images.clip(screen, safeX, safeY, safeW, safeH);
    var clipGray = images.grayscale(clipImg);
    
    // 針對等級 (level) 放大 4 倍，名稱與職業維持 2 倍（中文字形狀較複雜，放大太多或二值化反而容易碎裂）
    var scaleFactor = (typeName === "level") ? 4 : 2; 
    var clipScale = images.scale(clipGray, scaleFactor, scaleFactor);

    // 嘗試一般二值化
    var thresholdValue = (typeName === "level") ? 160 : 150;
    var binImg = images.threshold(clipScale, thresholdValue, 255, "BINARY");
    
    // 只保留實際有被採用的影像供 Debug 參考，保持目錄乾淨
    if (typeName === "level") {
        images.save(binImg, debugDir + "role" + i + "_" + typeName + "_bin.png");
    } else {
        images.save(clipScale, debugDir + "role" + i + "_" + typeName + "_scaled.png");
    }

    var rawText = ocrFn(clipScale);
    var binText = ocrFn(binImg);

    clipImg.recycle(); clipGray.recycle(); clipScale.recycle(); binImg.recycle();

    // 針對 level 優先取長度較長的（有時候 rawText 漏字，binText 正常）
    if (typeName === "level") {
        var rawLv = (rawText || "").replace(/[^a-zA-Z0-9]/g, "");
        var binLv = (binText || "").replace(/[^a-zA-Z0-9]/g, "");
        if (binLv.length > rawLv.length) {
            return binText.trim();
        } else if (rawLv.length > binLv.length) {
            return rawText.trim();
        }
    } else {
        // 名稱與職業：中文字體經過二值化容易破碎掉筆劃（如「師」不見或「塊」變「期」），因此優先使用原始灰階放大結果
        if (rawText && rawText.trim().length > 0) {
            return rawText.trim();
        }
    }

    var finalResult = (rawText || binText || "").trim();
    return finalResult;
}

for (var i = 1; i <= 3; i++) {
    appendLog("🔍 開始測試 角色 " + i + " ...");
    var regions = charRegions[i];

    // 先辨識等級
    var levelText = doOCR(regions.level, i, "level");
    sleep(300); // 加入短暫延遲，降低辨識密度

    // 再辨識名稱與職業
    var nameText = doOCR(regions.name, i, "name");
    sleep(300);

    var profText = doOCR(regions.profession, i, "prof");
    sleep(300);

    // 移除 OCR 可能將邊緣誤判為 '|' 的情況
    if (nameText) nameText = nameText.replace(/\|/g, "").trim();
    if (profText) profText = profText.replace(/\|/g, "").trim();

    var result = { name: nameText || "未知", profession: profText || "未知", level: 1 };

    if (levelText) {
        var rawLv = levelText.replace(/[^a-zA-Z0-9]/g, "").replace(/^[LV]+/i, "");
        rawLv = rawLv.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
        var parsedLv = parseInt(rawLv, 10);
        if (!isNaN(parsedLv) && parsedLv > 0) result.level = parsedLv;
    }

    appendLog("   ➤ 等級原始: " + levelText + " ➜ 最終: LV." + result.level);
    appendLog("   ➤ 名稱原始: " + nameText + " ➜ 最終: " + result.name);
    appendLog("   ➤ 職業原始: " + profText + " ➜ 最終: " + result.profession);
    appendLog("---------------------------------------");
}

if (screen && screen.recycle) {
    screen.recycle();
}

appendLog("✅ 測試腳本執行完畢！");
appendLog("=========================================\n");
