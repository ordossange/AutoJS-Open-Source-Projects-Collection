// ==========================================
// 角色選擇 OCR 測試腳本
// ==========================================

console.log("🚀 啟動角色選擇 OCR 測試...");
// 如果之前授權過會直接跳過，沒授權過則會跳出提示
if (!requestScreenCapture(false)) {
    console.error("❌ 無法取得螢幕截圖權限。");
    exit();
}

console.log("⏳ 請在 3 秒內打開遊戲內的「角色選擇」...");
sleep(3000);

// 截取畫面並縮放至 506.25 * 900 (維持腳本獨立性，不引用外部組件)
var rawScreen = captureScreen();
var screen = null;
if (rawScreen) {
    screen = images.resize(rawScreen, [506.25, 900]);
    rawScreen.recycle();
}

if (screen) {
    console.log("📸 已截圖，開始進行 OCR 辨識...");

    var charRegions = {
        1: {
            name: { x: 96, y: 743, w: 80, h: 15 },
            profession: { x: 111, y: 761, w: 49, h: 12 },
            level: { x: 110, y: 772, w: 47, h: 10 }
        },
        2: {
            name: { x: 212, y: 741, w: 80, h: 19 },
            profession: { x: 225, y: 761, w: 55, h: 12 },
            level: { x: 231, y: 772, w: 47, h: 11}
        },
        3: {
            name: { x: 332, y: 743, w: 79, h: 16 },
            profession: { x: 340, y: 761, w: 61, h: 12 },
            level: { x: 347, y: 772, w: 51, h: 11 }
        }
    };

    function doOCR(img) {
        var results = null;
        try {
            if (typeof paddle !== "undefined" && paddle.ocr) results = paddle.ocr(img);
            else if (typeof $paddle !== "undefined" && $paddle.ocr) results = $paddle.ocr(img);
            else if (typeof $gmlkit !== "undefined" && $gmlkit.ocr) results = $gmlkit.ocr(img, "zh");
            else if (typeof gmlkit !== "undefined" && gmlkit.ocr) results = gmlkit.ocr(img, "zh");
            else if (typeof $ocr !== "undefined" && $ocr.recognize) results = $ocr.recognize(img);
            else if (typeof ocr !== "undefined" && ocr.recognize) results = ocr.recognize(img);
        } catch (e) {
            console.error("OCR 發生錯誤:", e);
        }

        var textArr = [];
        if (results) {
            if (Array.isArray(results)) {
                for (var j = 0; j < results.length; j++) {
                    var text = results[j].text || results[j].words || results[j].label || "";
                    if (text) textArr.push(text.trim());
                }
            } else if (results.words && Array.isArray(results.words)) {
                for (var j = 0; j < results.words.length; j++) {
                    var text = results.words[j].text || results.words[j].words || results.words[j].label || "";
                    if (text) textArr.push(text.trim());
                }
            } else if (results.text) {
                textArr.push(results.text.trim());
            }
        }
        return textArr.join(" | ");
    }

    var debugDir = files.path("/mnt/windows/BstSharedFolder/DebugImg/OCR/");
    files.ensureDir(debugDir);

    for (var role in charRegions) {
        var regionInfo = charRegions[role];
        for (var type in regionInfo) {
            var r = regionInfo[type];
            console.log("---------------------------------------");
            console.log("🔍 辨識角色 " + role + " - " + type + " 區域: " + r.x + ", " + r.y + ", " + r.w + " * " + r.h);
            
            // 確保座標不會超出邊界
            var safeX = Math.max(0, r.x);
            var safeY = Math.max(0, r.y);
            var safeW = Math.min(screen.getWidth() - safeX, r.w);
            var safeH = Math.min(screen.getHeight() - safeY, r.h);

            var clipImg = images.clip(screen, safeX, safeY, safeW, safeH);
            
            // 加入正式腳本的二值化與放大邏輯
            var clipGray = images.grayscale(clipImg);
            var scaleFactor = (type === "level") ? 4 : 2;
            var clipScale = images.scale(clipGray, scaleFactor, scaleFactor);
            var thresholdValue = (type === "level") ? 160 : 150;
            var binImg = images.threshold(clipScale, thresholdValue, 255, "BINARY");
            
            // 分別儲存三種狀態的截圖供檢視
            var imgPathOriginal = debugDir + "Role_" + role + "_" + type + "_1_Original.png";
            var imgPathScale = debugDir + "Role_" + role + "_" + type + "_2_Scale.png";
            var imgPathBin = debugDir + "Role_" + role + "_" + type + "_3_Bin.png";
            images.save(clipImg, imgPathOriginal);
            images.save(clipScale, imgPathScale);
            images.save(binImg, imgPathBin);

            console.log("💾 圖片已儲存至 DebugImg/OCR/ 供確認");

            // 分別對灰階放大圖與二值化圖進行辨識測試
            var scaleText = doOCR(clipScale);
            var binText = doOCR(binImg);

            console.log("📝 灰階放大圖辨識結果: " + (scaleText || "無"));
            console.log("📝 二值化圖辨識結果: " + (binText || "無"));

            clipImg.recycle();
            clipGray.recycle();
            clipScale.recycle();
            binImg.recycle();
        }
    }

    console.log("---------------------------------------");
} else {
    console.error("❌ 截圖失敗。");
}

console.log("✅ 測試完畢。");
