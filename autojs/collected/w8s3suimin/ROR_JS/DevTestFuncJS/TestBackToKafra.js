// ==========================================
// TestBackToKafra.js - 獨立運行測試腳本 (不依賴 require)
// ==========================================

// 1. 請求截圖權限
if (!requestScreenCapture(false)) {
    console.error("❌ 未取得截圖權限，腳本停止");
    exit();
}

// ==========================================
// 【配置與路徑 (模擬 CommonUtils)】
// ==========================================
var BASE_PATH = "/mnt/windows/BstSharedFolder/Images/";

var Config = {
    DESIGN_WIDTH: 900,
    DESIGN_HEIGHT: 1600,
    SEARCH_WIDTH: 506.25,
    SEARCH_HEIGHT: 900,
    IMAGE_PATH: BASE_PATH
};

console.log("🛠️ 測試圖片路徑: " + Config.IMAGE_PATH);

// ==========================================
// 【工具函數 (從 CommonUtils 移植)】
// ==========================================

function appendLog(msg, isError) {
    var prefix = isError ? "❌ " : "ℹ️ ";
    console.log(prefix + msg);
}

function getRealPoint(x, y) {
    var dw = device.width;
    var dh = device.height;
    var realX, realY;
    if (dw > dh) {
        realX = Math.round(x / Config.DESIGN_WIDTH * dh);
        realY = Math.round(y / Config.DESIGN_HEIGHT * dw);
    } else {
        realX = Math.round(x / Config.DESIGN_WIDTH * dw);
        realY = Math.round(y / Config.DESIGN_HEIGHT * dh);
    }
    return { x: realX, y: realY };
}

function toDesignCoord(visualX, visualY) {
    return {
        x: Math.round(visualX * (Config.DESIGN_WIDTH / Config.SEARCH_WIDTH)),
        y: Math.round(visualY * (Config.DESIGN_HEIGHT / Config.SEARCH_HEIGHT))
    };
}

function compatClick(x, y, label) {
    var p = getRealPoint(x, y);
    if (label) appendLog("👉 [" + label + "] 點擊 (" + x + "," + y + ")");
    click(p.x, p.y);
}

function multiClick(x, y, count, delay, label) {
    if (label) appendLog("👉 [" + label + "] 連續點擊 " + count + " 次 (" + x + "," + y + ")");
    for (var i = 0; i < count; i++) {
        compatClick(x, y);
        sleep(delay || 100);
    }
}

function getResizedScreen() {
    var raw = captureScreen();
    if (!raw) return null;
    var resized = images.resize(raw, [Config.SEARCH_WIDTH, Config.SEARCH_HEIGHT]);
    raw.recycle();
    return resized;
}

function isImageVisible(screen, imgName, threshold, region) {
    var path = files.join(Config.IMAGE_PATH, imgName);
    if (!files.exists(path)) return null;
    var img = images.read(path);
    if (!img) return null;
    var options = { threshold: threshold || 0.85 };
    if (region) options.region = region;
    var p = images.findImage(screen, img, options);
    img.recycle();
    return p;
}

function findImagePos(screen, imgName, threshold, region) {
    var path = files.join(Config.IMAGE_PATH, imgName);
    if (!files.exists(path)) return null;
    var img = images.read(path);
    if (!img) return null;
    var options = { threshold: threshold || 0.85 };
    if (region) options.region = region;
    var p = images.findImage(screen, img, options);
    var result = null;
    if (p) {
        result = {
            x: p.x, y: p.y, w: img.getWidth(), h: img.getHeight(),
            centerX: p.x + Math.floor(img.getWidth() / 2),
            centerY: p.y + Math.floor(img.getHeight() / 2)
        };
    }
    img.recycle();
    return result;
}

function closeGenericAds(screen) {
    var adPos = findImagePos(screen, "Ad_Btn_Close.png", 0.85, [387, 125, 118, 142]);
    if (adPos) {
        appendLog("⚠️ 偵測到特定廣告彈窗");
        compatClick(10, 1592, "關閉廣告(盲點)"); sleep(300)
        var p = toDesignCoord(adPos.centerX, adPos.centerY);
        compatClick(p.x, p.y, "廣告關閉(中心)");
        sleep(1000);
        return true;
    }
    if (isImageVisible(screen, "Back_Btn.png", 0.85, [0, 750, 100, 150])) {
        appendLog("⚠️ 偵測到異常彈窗，執行盲點返回");
        compatClick(10, 1592, "關閉廣告(盲點)");
        sleep(1000);
        return true;
    }
    return false;
}

function returnToMainScreen() {
    appendLog("🏠 嘗試返回主畫面...");
    var retryCount = 0;
    while (true) {
        var screen = getResizedScreen();
        if (!screen) { sleep(400); continue; }
        if (closeGenericAds(screen)) { screen.recycle(); sleep(500); continue; }
        if (isImageVisible(screen, "Main_Screen.png", 0.85, [0, 780, 75, 120])) {
            appendLog("✅ 已成功返回主畫面");
            screen.recycle();
            return true;
        }
        screen.recycle();
        back();
        sleep(300);
        compatClick(10, 1592, "盲點返回");
        retryCount++;
        if (retryCount > 10) return false;
        sleep(500);
    }
}

// ==========================================
// 【目標測試函數 (backToKafra)】
// ==========================================

// 手動填入 1 或 2 進行測試切換
// 1 = 職業轉換
// 2 = 王都訓練場
var TEST_METHOD = 2;

function backToKafra(isRetry) {
    if (!returnToMainScreen()) {
        appendLog("⚠️ 無法確認主畫面，放棄執行返回卡普拉", true);
        return false;
    }

    appendLog("🗺️ 強制重置：嘗試返回主城卡普拉..." + (isRetry ? "(重試中)" : ""));
    compatClick(43, 250, "系統按鈕"); sleep(1500);

    var method = TEST_METHOD === 1 ? 0 : 1;
    var targetName = method === 0 ? "職業轉換鈕" : "王都訓練場鈕";

    // 透過多點抓色尋找返回鈕，嘗試 3 次，間隔 500ms
    var point = null;
    for (var i = 0; i < 3; i++) {
        var sysScreen = getResizedScreen();
        if (sysScreen) {
            var firstColor = method === 0 ? "#ECF6FB" : "#E5F4FC";
            var colorPoints = method === 0 ? [
                [13, 5, "#E5F4FC"], [12, 1, "#BBC4C7"], [9, 12, "#BBCDD5"], [-5, 10, "#DEF3FD"], [12, 7, "#BFCDD4"]
            ] : [
                [-1, 9, "#D3EBF6"], [-2, 3, "#BDCAD1"], [0, 9, "#D9F2FE"], [0, 2, "#E2F4FC"], [-1, 0, "#C8D5DB"], [-2, 12, "#ACC1CC"]
            ];
            var options = {
                threshold: 15,
                region: [47, 149, 361, 329]
            };
            point = images.findMultiColors(sysScreen, firstColor, colorPoints, options);
            sysScreen.recycle();
            if (point) break;
        }
        if (i < 2) {
            appendLog("🔍 尋找" + targetName + "中 (第 " + (i + 1) + " 次失敗)，500ms 後重試...");
            sleep(500);
        }
    }

    if (point) {
        var p = toDesignCoord(point.x, point.y);
        appendLog("🎯 找到" + targetName + "，執行點擊 (" + p.x + ", " + p.y + ")");
        compatClick(p.x, p.y);
    } else {
        if (!isRetry) {
            appendLog("🔄 尋找三次失敗，嘗試重試該函數一次...");
            return backToKafra(true);
        } else {
            appendLog("⚠️ 未找到" + targetName + "，放棄執行返回卡普拉");
            return false;
        }
    }
    sleep(1000);

    var movingWaitTime = Date.now();
    appendLog("⏳ 返回主城巡路中，監控卡普拉對話框...");

    while (true) {
        sleep(1000);
        var resetScreen = getResizedScreen();
        if (!resetScreen) continue;

        closeGenericAds(resetScreen);

        if (isImageVisible(resetScreen, "Dialog_Border.png", 0.85, [1, 499, 76, 70])) {
            appendLog("🎯 偵測到對話框，開始處理對話內容...");
            
            // 1. 檢查是否有跳轉略過對話按鈕
            var skipBtn = isImageVisible(resetScreen, "Task_Btn_Skip.png", 0.85, [374, 783, 75, 83]);
            if (skipBtn) {
                appendLog("⏭️ 發現跳轉略過對話按鈕，執行點擊");
                var dpSkip = toDesignCoord(skipBtn.x, skipBtn.y);
                compatClick(dpSkip.x, dpSkip.y, "略過對話");
            } else {
                // 2. 使用測試腳本的邏輯判斷對話選項數量
                var dialogFirstColor = "#57AAFD";
                var dialogPaths = [
                    [446, 0, "#58ABFD"],
                    [1, -18, "#F7F9FA"],
                    [1, 18, "#F7F9FA"],
                    [449, 17, "#F7F9FA"],
                    [447, -16, "#F6F9FA"]
                ];
                var searchRegion = [16, 703, 31, 178];
                var currentY = searchRegion[1];
                var maxSearchY = searchRegion[1] + searchRegion[3];
                var optionsCount = 0;
                var firstOptionY = 0;
                
                while (currentY < maxSearchY) {
                    var p = images.findMultiColors(resetScreen, dialogFirstColor, dialogPaths, {
                        region: [searchRegion[0], currentY, searchRegion[2], maxSearchY - currentY],
                        threshold: 15
                    });
                    if (p) {
                        optionsCount++;
                        if (optionsCount === 1) firstOptionY = p.y;
                        currentY = p.y + 20;
                    } else {
                        break;
                    }
                }
                
                if (optionsCount > 1) {
                    appendLog("🗣️ 發現 " + optionsCount + " 個對話選項，點擊第一個");
                    var dpOpt = toDesignCoord(0, firstOptionY);
                    compatClick(330, dpOpt.y, "對話選項1");
                } else if (optionsCount === 1) {
                    appendLog("🗣️ 發現 1 個對話選項，執行退回與盲點");
                    back();
                    sleep(500);
                    multiClick(10, 1592, 3, 250, "盲點返回主畫面");
                    resetScreen.recycle();
                    appendLog("🎯 對話框處理完畢，重置成功！");
                    return true;
                } else {
                    appendLog("⚠️ 對話框無選項且無略過按鈕，點擊畫面推進對話");
                    multiClick(10, 1592, 3, 250);
                }
            }
            
            resetScreen.recycle();
            
            // 重新檢測對話框，確認是否消失
            sleep(1500);
            var recheckScreen = getResizedScreen();
            if (recheckScreen) {
                if (!isImageVisible(recheckScreen, "Dialog_Border.png", 0.85, [1, 499, 76, 70])) {
                    appendLog("🎯 對話框已消失，重置成功！");
                    recheckScreen.recycle();
                    return true;
                }
                recheckScreen.recycle();
            }
            
            continue; // 對話框未消失，繼續 while 迴圈
        }

        if (Date.now() - movingWaitTime > 25000) {
            appendLog("⚠️ 重置巡路超時，強制嘗試重啟", true);
            resetScreen.recycle();
            return false;
        }
        resetScreen.recycle();
    }
}

// ==========================================
// 【開始執行測試】
// ==========================================

console.log("🚀 開始測試 backToKafra (獨立運行版)...");
console.log("👉 請手動切換至遊戲畫面...");
sleep(3000);

try {
    var result = backToKafra();
    console.log("=======================================");
    if (result) {
        console.log("✅ 測試結果: 成功執行");
    } else {
        console.log("❌ 測試結果: 失敗");
    }
    console.log("=======================================");
} catch (e) {
    console.error("🚨 執行過程中發生錯誤: " + e);
}
