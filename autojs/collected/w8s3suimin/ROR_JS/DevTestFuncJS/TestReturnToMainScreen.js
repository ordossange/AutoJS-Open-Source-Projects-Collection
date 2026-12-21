// ==========================================
// TestReturnToMainScreen.js - 獨立運行測試腳本 (不依賴 require)
// ==========================================

// 1. 請求截圖權限
if (!requestScreenCapture(false)) {
    console.error("❌ 未取得截圖權限，腳本停止");
    exit();
}

// ==========================================
// 【配置與路徑 (模擬 CommonUtils)】
// ==========================================
var BASE_PATH = files.path("./App/Images/");
if (!files.exists(BASE_PATH)) {
    BASE_PATH = files.path("../App/Images/");
}
if (!BASE_PATH.endsWith("/")) BASE_PATH += "/";

var Config = {
    DESIGN_WIDTH: 900,
    DESIGN_HEIGHT: 1600,
    SEARCH_WIDTH: 506.25,
    SEARCH_HEIGHT: 900,
    IMAGE_PATH: BASE_PATH,
    checkPause: function() { /* do nothing in standalone test */ }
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

var _hasShellPermission = null;
function safeClick(x, y) {
    if (_hasShellPermission !== false) {
        try {
            var cmd = "input tap " + Math.round(x) + " " + Math.round(y);
            var res = shell(cmd, true);
            if (res && res.code === 0) {
                _hasShellPermission = true;
                return true;
            }
        } catch (e) {
            _hasShellPermission = false;
        }
    }
    click(x, y);
    return false;
}

function compatClick(x, y, label) {
    var p = getRealPoint(x, y);
    if (label) appendLog("👉 [" + label + "] 點擊 (Design: " + x + "," + y + " -> Real: " + p.x + "," + p.y + ")");
    return safeClick(p.x, p.y);
}

function offsetClick(visualX, visualY, label) {
    var p = toDesignCoord(visualX, visualY);
    compatClick(p.x, p.y, label);
}

function multiClick(x, y, times, interval, label) {
    var count = times || 3;
    if (label) {
        var p = getRealPoint(x, y);
        appendLog("👉 [" + label + "] 連續點擊 " + count + " 次 (Design: " + x + "," + y + " -> Real: " + p.x + "," + p.y + ")");
    }
    for (var i = 0; i < count; i++) {
        compatClick(x, y);
        if (interval && i < count - 1) sleep(interval);
    }
}

function getResizedScreen() {
    var raw = null;
    var retryCount = 0;

    while (retryCount < 2) {
        try {
            raw = captureScreen();
            if (raw) break;
        } catch (e) {
            retryCount++;
            appendLog("⚠️ 擷圖嘗試 " + retryCount + " 失敗: " + e, true);
            if (retryCount === 1) {
                requestScreenCapture(false);
                sleep(1000);
            }
        }
    }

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

function isLoading(screen) {
    if (isImageVisible(screen, "Loading_Screen_LOGO.png", 0.85, [130, 740, 270, 60])) {
        return true;
    }
    return false;
}

function autoResurrect(screen) {
    var isLocalScreen = false;
    if (!screen) {
        screen = getResizedScreen();
        if (!screen) return false;
        isLocalScreen = true;
    }

    if (isImageVisible(screen, "Death_Notice.png", 0.85, [225, 575, 65, 90])) {
        appendLog("🎯 偵測到死亡通知，點擊復活按鈕");
        compatClick(450, 1355);
        if (isLocalScreen && screen) {
            screen.recycle();
        }
        sleep(1000);
        return true;
    }

    if (isLocalScreen && screen) {
        screen.recycle();
    }
    return false;
}

function closeGenericAds(screen) {
    var adPos = findImagePos(screen, "Ad_Btn_Close.png", 0.85, [387, 125, 118, 142]);
    if (adPos) {
        appendLog("⚠️ 偵測到特定廣告彈窗，點擊關閉按鈕中心");
        multiClick(10, 1592, 3, 200, "盲點返回");
        offsetClick(adPos.centerX, adPos.centerY, "廣告關閉(中心)");
        sleep(300);
        return true;
    }
    if (isImageVisible(screen, "Mail_Btn_Close.png", 0.85, [413, 151, 70, 70])) {
        appendLog("📬 偵測到信件彈窗，點擊關閉鈕");
        compatClick(780, 350, "信件關閉鈕");
        sleep(300);
        return true;
    }
    if (isImageVisible(screen, "Inbox_Btn_Close.png", 0.85, [420, 95, 80, 80])) {
        appendLog("📥 偵測到收件夾彈窗，點擊關閉鈕");
        compatClick(830, 240, "收件夾關閉鈕");
        sleep(300);
        return true;
    }
    if (isImageVisible(screen, "Pet_Reward_Btn_Close.png", 0.85, [430, 355, 50, 50])) {
        appendLog("🐱 偵測到寵物球彈窗，點擊關閉鈕");
        compatClick(814, 683, "寵物獎勵關閉鈕");
        sleep(300);
        return true;
    }
    if (isImageVisible(screen, "Btn_Global_Map_Location.png", 0.85, [427, 45, 60, 60])) {
        appendLog("🗺️ 偵測到世界地圖面板，執行兩次返回");
        back(); sleep(250);
        back(); sleep(250);
        return true;
    }
    if (isImageVisible(screen, "Btn_Global_Map_Icon.png", 0.85, [11, 807, 66, 59])) {
        appendLog("🗺️ 偵測到世界地圖圖示，執行一次返回");
        back(); sleep(250);
        return true;
    }
    if (isImageVisible(screen, "Back_Btn.png", 0.85, [0, 750, 100, 150])) {
        appendLog("⚠️ 偵測到異常彈窗，執行盲點返回");
        back(); sleep(100);
        multiClick(10, 1592, 3, 200, "盲點返回");
        sleep(300);
        return true;
    }
    return false;
}

// ==========================================
// 【目標測試函數 (returnToMainScreen)】
// ==========================================

function returnToMainScreen() {
    appendLog("🏠 嘗試返回主畫面...");
    var retryCount = 0;

    // 1. 正常亮度
    var normalColor = "#AE6A36";
    var normalPoints = [
        [8, 8, "#9B5D31"],
        [-12, 8, "#F7F9FA"],
        [-3, 21, "#F7F9FA"],
        [-18, 27, "#F7F9FA"]
    ];

    // 2. 被半透明遮罩蓋住的暗亮度
    var darkColor = "#3D2513";
    var darkPoints = [
        [8, 8, "#362111"],
        [-12, 8, "#565757"],
        [-3, 21, "#565757"],
        [-18, 27, "#565757"]
    ];

    var searchRegion = [0, 817, 46, 40]; // 範圍縮小至 46*40 避開環境雜點

    while (retryCount < 15) {
        if (Config.checkPause) Config.checkPause();
        var screen = getResizedScreen();
        if (!screen) { sleep(500); continue; }

        // --- 狀態偵測階段 ---

        // A. 讀取中判定
        if (isLoading(screen)) {
            appendLog("⏳ 正在讀取中，等待...");
            screen.recycle();
            sleep(1500);
            continue;
        }

        // B. 高優先權彈窗 (死亡/廣告)
        if (autoResurrect(screen)) {
            appendLog("💥 偵測到死亡彈窗並已處理");
            screen.recycle();
            sleep(1000);
            continue;
        }

        if (closeGenericAds(screen)) {
            appendLog("📺 已處理已知彈窗或返回按鈕");
            screen.recycle();
            sleep(500);
            continue;
        }

        // C. 主畫面顏色判定
        var isMainNormal = images.findMultiColors(screen, normalColor, normalPoints, { region: searchRegion, threshold: 28 });
        var isMainDark = images.findMultiColors(screen, darkColor, darkPoints, { region: searchRegion, threshold: 45 });

        // --- 決策執行階段 ---

        if (isMainNormal) {
            appendLog("✅ 已確認返回主畫面");
            screen.recycle();
            return true;
        }

        if (isMainDark) {
            // 看到主畫面但被遮住，通常只需要點擊「空位」或「取消」即可
            appendLog("⚠️ 主畫面被半透明遮罩覆蓋，執行點擊清除...");
            back();
            sleep(300);
            multiClick(9, 4, 3, 200, "盲點左上角");//測試該點是否都能正常運作，左下角有時會有跑馬燈
            sleep(500);
        } else {
            // 完全沒看到主畫面，執行返回程序
            appendLog("🔙 未偵測到主畫面 (" + (retryCount + 1) + "/15)，執行返回程序...");
            back();
            sleep(300);
            multiClick(10, 1592, 3, 200, "盲點返回");
            sleep(500);
        }

        screen.recycle();
        retryCount++;
    }

    appendLog("❌ 嘗試返回主畫面次數過多，停止嘗試", true);
    return false;
}

// ==========================================
// 【開始執行測試】
// ==========================================

console.log("🚀 開始測試 returnToMainScreen (獨立運行版)...");
console.log("👉 請手動切換至遊戲畫面，並可以嘗試在不同畫面（如選單、信件、或是被遮罩的畫面）下執行...");
sleep(3000);

try {
    var result = returnToMainScreen();
    console.log("=======================================");
    if (result) {
        console.log("✅ 測試結果: 成功回到主畫面");
    } else {
        console.log("❌ 測試結果: 失敗");
    }
    console.log("=======================================");
} catch (e) {
    console.error("🚨 執行過程中發生錯誤: " + e);
}
