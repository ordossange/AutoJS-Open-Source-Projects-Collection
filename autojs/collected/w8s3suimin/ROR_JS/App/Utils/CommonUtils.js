// ==========================================
// 共通函數 (CommonUtils.js)
// 標準化觸控與找圖邏輯，支援多解析度相容性
// ==========================================

var _PathResolver, PermissionHandler;
try {
    _PathResolver = require("./PathResolver.js");
    PermissionHandler = require("./PermissionHandler.js");
} catch (e) {
    try {
        _PathResolver = require("../Utils/PathResolver.js");
        PermissionHandler = require("../Utils/PermissionHandler.js");
    } catch (e2) { }
}

// 1. 優先獲取正確的根目錄
var currentDir = engines.myEngine().cwd();
// 2. 強制組合出包含 project 的路徑
var BASE_PATH = files.join(currentDir, "Images/");

// 如果執行這行後日誌還是沒出現 project，則執行暴力修正 (針對打包後的 assets 結構)
if (BASE_PATH.indexOf("/project/") == -1 && BASE_PATH.indexOf("assets://") !== -1) {
    BASE_PATH = BASE_PATH.replace("/files/", "/files/project/");
}

var Config = {
    DESIGN_WIDTH: 900,
    DESIGN_HEIGHT: 1600,
    SEARCH_WIDTH: 506.25,
    SEARCH_HEIGHT: 900,
    IMAGE_PATH: BASE_PATH,
    checkPause: null,
    appendLog: null
};

/**
 * 根據日誌分流原則輸出日誌
 * @param {string} msg 訊息內容
 * @param {boolean} [isError] 是否為警報/錯誤型日誌
 */
function appendLog(msg, isError) {
    if (Config.appendLog) {
        Config.appendLog(msg, !!isError);
    } else if (typeof events !== "undefined" && events.broadcast) {
        events.broadcast.emit("append_log", msg, !!isError);
        if (isError) {
            console.log("[CommonUtils] " + msg);
        }
    } else {
        if (isError) {
            console.error(msg);
        } else {
            console.log(msg);
        }
    }
}

appendLog("🛠️ 最終選定的圖片路徑: " + BASE_PATH);

/**
 * 初始化 CommonUtils
 * @param {object} context 任務上下文
 */
function init(context) {
    if (context.checkPause) Config.checkPause = context.checkPause;
    if (context.appendLog) Config.appendLog = context.appendLog;
}

/**
 * 將設計座標 (900x1600) 轉換為實際設備座標
 */
function getRealPoint(x, y) {
    var dw = device.width;
    var dh = device.height;
    var realX, realY;

    if (dw > dh) {
        // 【橫向設備】(如 1600x900)
        realX = Math.round(x / Config.DESIGN_WIDTH * dh);
        realY = Math.round(y / Config.DESIGN_HEIGHT * dw);
    } else {
        // 【直向設備】(如 900x1600)
        realX = Math.round(x / Config.DESIGN_WIDTH * dw);
        realY = Math.round(y / Config.DESIGN_HEIGHT * dh);
    }
    return { x: realX, y: realY };
}

/**
 * 將找圖空間 (506.25x900) 的座標轉換為設計空間 (900x1600)
 */
function toDesignCoord(visualX, visualY) {
    return {
        x: Math.round(visualX * (Config.DESIGN_WIDTH / Config.SEARCH_WIDTH)),
        y: Math.round(visualY * (Config.DESIGN_HEIGHT / Config.SEARCH_HEIGHT))
    };
}

var _hasShellPermission = null; // 快取 Shell 權限狀態

/**
 * 雙模安全點擊 (優先使用 Shell 繞過無障礙，無權限回退到無障礙)
 */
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

/**
 * 雙模安全滑動 (優先使用 Shell 繞過無障礙，無權限回退到無障礙)
 */
function safeSwipe(x1, y1, x2, y2, duration) {
    if (_hasShellPermission !== false) {
        try {
            var cmd = "input swipe " + Math.round(x1) + " " + Math.round(y1) + " " + Math.round(x2) + " " + Math.round(y2) + " " + duration;
            var res = shell(cmd, true);
            if (res && res.code === 0) {
                _hasShellPermission = true;
                return true;
            }
        } catch (e) {
            _hasShellPermission = false;
        }
    }
    swipe(x1, y1, x2, y2, duration);
    return false;
}

/**
 * 標準化點擊 (接受設計座標)
 * @returns {boolean} 是否成功使用 Shell 注入
 */
function compatClick(x, y, label) {
    if (Config.checkPause) Config.checkPause();
    var p = getRealPoint(x, y);
    if (label) appendLog("👉 [" + label + "] 點擊 (Design: " + x + "," + y + " -> Real: " + p.x + "," + p.y + ")");
    return safeClick(p.x, p.y);
}

/**
 * 標準化滑動 (接受設計座標)
 * @returns {boolean} 是否成功使用 Shell 注入
 */
function compatSwipe(x1, y1, x2, y2, duration, label) {
    if (Config.checkPause) Config.checkPause();
    var p1 = getRealPoint(x1, y1);
    var p2 = getRealPoint(x2, y2);
    if (label) appendLog("👋 [" + label + "] 滑動 (Design: " + x1 + "," + y1 + " -> Real: " + p1.x + "," + p1.y + ")");
    return safeSwipe(p1.x, p1.y, p2.x, p2.y, duration || 500);
}

/**
 * 獲取縮放後的截圖 (506.25 * 900) 用於找圖
 */
function getResizedScreen() {
    var raw = null;
    var retryCount = 0;

    while (retryCount < 2) {
        try {
            raw = captureScreen();
            if (raw) break; // 成功獲取則跳出
        } catch (e) {
            retryCount++;
            appendLog("⚠️ 擷圖嘗試 " + retryCount + " 失敗: " + e, true);
            if (retryCount === 1) {
                appendLog("🔄 嘗試重新請求權限以修復擷圖服務...");
                // 💡 修正：使用 PermissionHandler 進行自動授權
                if (PermissionHandler && typeof PermissionHandler.requestScreenCaptureAuto === "function") {
                    PermissionHandler.requestScreenCaptureAuto(false);
                } else {
                    requestScreenCapture(false);
                }
                sleep(1000);
            }
        }
    }

    if (!raw) {
        appendLog("❌ 擷圖最終失敗，請嘗試手動重啟 App 或模擬器", true);
        return null;
    }

    var resized = images.resize(raw, [Config.SEARCH_WIDTH, Config.SEARCH_HEIGHT]);
    raw.recycle();
    return resized;
}

/**
 * 找圖空間座標點擊 (從 findImage 得到的座標)
 */
function offsetClick(visualX, visualY, label) {
    var p = toDesignCoord(visualX, visualY);
    compatClick(p.x, p.y, label);
}

/**
 * 判斷圖片是否可見 (在找圖空間中)
 */
function isImageVisible(screen, imgName, threshold, region) {
    // 💡 改用 PathResolver 統一管理圖片路徑與 hotfix 回退機制
    var path = _PathResolver ? _PathResolver.getImagePath(imgName) : files.join(Config.IMAGE_PATH, imgName);


    var img = images.read(path);
    if (!img && _PathResolver && path.indexOf("/hotfix/") !== -1) {
        img = images.read(path.replace("/hotfix/", "/project/"));
    }
    if (!img) {
        console.error("❌ 讀取圖片失敗(格式錯誤?): " + path);
        return null;
    }

    var options = { threshold: threshold || 0.85 };
    if (region) options.region = region;

    var p = images.findImage(screen, img, options);
    img.recycle(); // 保持良好習慣，及時回收
    return p;
}

/**
 * 尋找圖片位置與資訊 (在找圖空間中)
 */
function findImagePos(screen, imgName, threshold, region) {
    // 💡 改用 PathResolver 統一管理圖片路徑與 hotfix 回退機制
    var path = _PathResolver ? _PathResolver.getImagePath(imgName) : files.join(Config.IMAGE_PATH, imgName);
    
    if (!files.exists(path)) {
        if (path.indexOf("/hotfix/") !== -1) {
            var fallback = path.replace("/hotfix/", "/");
            if (files.exists(fallback)) {
                path = fallback;
            }
        }
    }

    if (!files.exists(path)) {
        console.error("❌ 找不到圖片檔案: " + path);
        return null;
    }
    var img = images.read(path);
    if (!img) {
        console.error("❌ 讀取圖片失敗: " + path);
        return null;
    }
    var options = { threshold: threshold || 0.85 };
    if (region) options.region = region;
    var p = images.findImage(screen, img, options);
    var result = null;
    if (p) {
        result = {
            x: p.x,
            y: p.y,
            w: img.getWidth(),
            h: img.getHeight(),
            centerX: p.x + Math.floor(img.getWidth() / 2),
            centerY: p.y + Math.floor(img.getHeight() / 2)
        };
    }
    img.recycle();
    return result;
}

// --- 移動監控狀態 ---
var _lastMapFrame = null;

/**
 * 標準化移動監控 (判斷小地圖區域是否變化)
 * @param {Image} screen 縮放後的 506x900 畫面
 * @returns {boolean} 是否正在移動
 */
function checkIsMoving(screen) {
    var MAP_X = Math.round(6);
    var MAP_Y = Math.round(25);
    var MAP_W = Math.round(15);
    var MAP_H = Math.round(15);

    if (MAP_X + MAP_W > screen.width || MAP_Y + MAP_H > screen.height) return false;

    var currentMapFrame = images.clip(screen, MAP_X, MAP_Y, MAP_W, MAP_H);
    var moving = false;

    if (_lastMapFrame !== null) {
        var match = images.findImage(currentMapFrame, _lastMapFrame, { threshold: 0.95 });
        if (!match) moving = true;
        _lastMapFrame.recycle();
    }
    _lastMapFrame = currentMapFrame;
    return moving;
}

/**
 * 在畫面上尋找特定主畫面按鈕，並回傳其所在網格區域與座標
 * @param {string} targetButtonName - "系統" | "設置" | "活動" | "通行證" | "玩法" | "特惠" | "交易所"
 * @param {Image} searchScreen - 供搜尋的 Resize 後截圖
 * @returns {Object|null} - 找到回傳 { point: Point, region: [x, y, w, h] }，否則回傳 null
 */
function findGameplayButtonRegion(targetButtonName, searchScreen) {
    var buttonTargets = {
        "系統": { firstColor: "#DCF2FD", points: [[0,-12,"#F3F8FB"],[-13,0,"#DCF2FD"],[0,13,"#CCEEFF"],[13,1,"#D9F1FE"],[7,4,"#D3F0FE"],[7,-3,"#E3F4FC"]], fallback: [42, 250] },
        "設置": { firstColor: "#E3F4FC", points: [[12,6,"#D9F1FE"],[-10,0,"#E3F4FC"],[0,-11,"#F4F8FA"],[18,8,"#D5F0FE"]], fallback: [42, 360] },
        "活動": { firstColor: "#E5F4FC", points: [[1,4,"#DFF3FD"],[8,2,"#E2F4FC"],[4,-5,"#EDF6FB"],[-4,-5,"#EDF6FB"],[-13,-2,"#E8F5FC"],[-12,9,"#D8F1FE"],[-7,15,"#D0EFFF"],[4,8,"#D9F1FE"]], fallback: [42, 450] },
        "通行證": { firstColor: "#E2F4FC", points: [[1,14,"#CEEEFF"],[19,-1,"#E4F4FC"],[19,14,"#CEEEFF"],[25,-1,"#E4F4FC"]], fallback: [42, 560] },
        "玩法": { firstColor: "#E4F4FC", points: [[-13, -9, "#F2F8FA"], [-14, -2, "#E8F5FC"], [-14, 13, "#CFEFFF"], [-14, 6, "#D9F1FE"], [-10, 14, "#CEEEFF"], [1, 14, "#CEEEFF"], [4, 9, "#D4F0FE"], [4, 3, "#DFF3FD"], [-6, -9, "#F2F8FA"]], fallback: [150, 250] },
        "特惠": { firstColor: "#E5F4FC", points: [[0,-12,"#F5F9FA"],[7,-1,"#E7F5FC"],[0,4,"#DFF3FD"],[-1,11,"#D3F0FE"],[2,16,"#CEEEFF"],[15,9,"#D7F1FE"]], fallback: [150, 360] },
        "交易所": { firstColor: "#E6F5FC", points: [[-3,-9,"#F3F8FA"],[0,-12,"#F6F9FA"],[5,-9,"#F9FEFE"],[11,-4,"#ECF6FB"],[-10,-4,"#ECF6FB"],[-12,14,"#D0EFFE"],[15,14,"#D0EFFE"]], fallback: [150, 450] }
    };

    var target = buttonTargets[targetButtonName];
    if (!target) return null;

    var gridCentersDesign = [
        [42, 250], [42, 360], [42, 450], [42, 560], [42, 650],
        [150, 250], [150, 360], [150, 450], [150, 560], [150, 650]
    ];

    var screenWidth = searchScreen.width;
    var screenHeight = searchScreen.height;
    
    for (var gridIdx = 0; gridIdx < gridCentersDesign.length; gridIdx++) {
        var centerDesign = gridCentersDesign[gridIdx];
        var cx = Math.round(centerDesign[0] * (screenWidth / 900));
        var cy = Math.round(centerDesign[1] * (screenHeight / 1600));
        var rx = Math.max(0, cx - 27);
        var ry = Math.max(0, cy - 27);
        
        var rWidth = 55;
        var rHeight = 55;
        if (rx + rWidth > screenWidth) rWidth = screenWidth - rx;
        if (ry + rHeight > screenHeight) rHeight = screenHeight - ry;

        var searchRegion = [rx, ry, rWidth, rHeight];
        
        var point = images.findMultiColors(searchScreen, target.firstColor, target.points, { threshold: 15, region: searchRegion });
        if (point) {
            return {
                point: point,
                region: searchRegion
            };
        }
    }
    return null;
}

/**
 * 重置移動監控狀態 (切換任務或地圖時調用)
 */
function resetMovingCheck() {
    if (_lastMapFrame) {
        _lastMapFrame.recycle();
        _lastMapFrame = null;
    }
}

/**
 * 連續點擊同一座標 (常用於盲點返回)
 */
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


/**
 * 確保在主畫面並開啟玩法面板 (或指定的面板按鈕)
 * @param {Image} [screen] 縮放後的畫面 (保留參數以兼顧相容性)
 * @param {boolean} [skipClick] 是否跳過點擊玩法按鈕
 * @param {string} [targetButtonName="玩法"] 目標按鈕名稱 (系統, 設置, 活動, 通行證, 玩法, 特惠, 交易所)
 * @returns {boolean} 是否成功進入玩法面板流程 (或確認在主畫面)
 */
function openGameplayPanel(screen, skipClick, targetButtonName) {
    // 支援直接傳入字串作為第一個參數 (兼容我剛才全域替換的呼叫方式)
    if (typeof screen === "string") {
        targetButtonName = screen;
        skipClick = false;
    } else {
        targetButtonName = targetButtonName || "玩法";
    }

    if (returnToMainScreen()) {
        if (!skipClick) {
            appendLog("✅ 已在主畫面，準備開啟面板: " + targetButtonName);

            var clicked = false;
            for (var i = 0; i < 3; i++) {
                var searchScreen = getResizedScreen();
                if (searchScreen) {
                    var match = findGameplayButtonRegion(targetButtonName, searchScreen);
                    searchScreen.recycle();
                    
                    if (match) {
                        appendLog("🎯 找到 " + targetButtonName + " 按鈕圖標，執行點擊");
                        offsetClick(match.point.x, match.point.y, targetButtonName + "按鈕");
                        clicked = true;
                        sleep(1200);
                        break;
                    }
                }
                appendLog("🔍 尋找 " + targetButtonName + " 按鈕中... (重試 " + (i + 1) + ")");
                sleep(500);
            }

            if (!clicked) {
                appendLog("⚠️ 無法找到 " + targetButtonName + " 按鈕，執行盲點備援");
                var fbX = targetButtonName === "系統" ? 42 : targetButtonName === "設置" ? 42 : targetButtonName === "活動" ? 42 : targetButtonName === "通行證" ? 42 : 150;
                var fbY = targetButtonName === "系統" ? 250 : targetButtonName === "設置" ? 360 : targetButtonName === "活動" ? 450 : targetButtonName === "通行證" ? 560 : targetButtonName === "玩法" ? 250 : targetButtonName === "特惠" ? 360 : 450;
                compatClick(fbX, fbY, targetButtonName + "按鈕(盲點)");
                sleep(1200);
            }
        } else {
            appendLog("✅ 已在主畫面");
        }
        return true;
    }
    return false;
}

/**
 * 僅檢查是否在遊戲主畫面 (不執行任何點擊動作)
 * @param {Image} screen 縮放後的畫面
 * @returns {boolean|string} "NORMAL" 代表正常亮度, "DARK" 代表半透明遮罩, false 代表不在主畫面
 */
function checkIsMainScreen(screen) {
    if (!screen) return false;
    var normalColor = "#AE6A36";
    var normalPoints = [
        [8, 8, "#9B5D31"],
        [-12, 8, "#F7F9FA"],
        [-3, 21, "#F7F9FA"],
        [-18, 27, "#F7F9FA"]
    ];
    var darkColor = "#3D2513";
    var darkPoints = [
        [8, 8, "#362111"],
        [-12, 8, "#565757"],
        [-3, 21, "#565757"],
        [-18, 27, "#565757"]
    ];
    var searchRegion = [0, 817, 46, 40];

    if (images.findMultiColors(screen, normalColor, normalPoints, { region: searchRegion, threshold: 28 })) {
        return "NORMAL";
    }
    if (images.findMultiColors(screen, darkColor, darkPoints, { region: searchRegion, threshold: 35 })) {
        return "DARK";
    }
    return false;
}

/**
 * 檢查並關閉常見廣告/彈窗
 * @param {Image} screen 
 * @returns {boolean} 是否有關閉動作
 */
function closeGenericAds(screen) {
    // 1. 檢測特定廣告關閉按鈕 (Ad_Btn_Close)
    // 座標修正：[x, y, x2, y2] -> [x, y, w, h] => [387, 125, 118, 142]
    var adPos = findImagePos(screen, "Ad_Btn_Close.png", 0.85, [387, 125, 118, 142]);
    if (adPos) {
        appendLog("⚠️ 偵測到特定廣告彈窗，點擊關閉按鈕中心");
        multiClick(10, 1592, 3, 200, "盲點返回");
        offsetClick(adPos.centerX, adPos.centerY, "廣告關閉(中心)");
        sleep(300);
        return true;
    }

    // 2. 檢測信件關閉鈕 (Mail_Btn_Close)
    // 範圍 (413, 151, 70*70)，點擊位置 (630, 280)
    if (isImageVisible(screen, "Mail_Btn_Close.png", 0.85, [413, 151, 70, 70])) {
        appendLog("📬 偵測到信件彈窗，點擊關閉鈕");
        compatClick(780, 350, "信件關閉鈕");
        sleep(300);
        return true;
    }

    // 3. 檢測收件夾關閉鈕 (Inbox_Btn_Close)
    // 範圍 (420, 95, 80*80)，點擊位置 (670, 190)
    if (isImageVisible(screen, "Inbox_Btn_Close.png", 0.85, [420, 95, 80, 80])) {
        appendLog("📥 偵測到收件夾彈窗，點擊關閉鈕");
        compatClick(830, 240, "收件夾關閉鈕");
        sleep(300);
        return true;
    }
    // 4. 檢測寵物獎勵關閉鈕 (Pet_Reward_Btn_Close)
    // 範圍 (430, 355, 50*50)，點擊位置 (814, 683)
    if (isImageVisible(screen, "Pet_Reward_Btn_Close.png", 0.85, [430, 355, 50, 50])) {
        appendLog("🐱 偵測到寵物球彈窗，點擊關閉鈕");
        compatClick(814, 683, "寵物獎勵關閉鈕");
        sleep(300);
        return true;
    }
    // 5. 檢測世界地圖面板 (Btn_Global_Map_Location)
    if (isImageVisible(screen, "Btn_Global_Map_Location.png", 0.85, [427, 45, 60, 60])) {
        appendLog("🗺️ 偵測到世界地圖面板，執行兩次返回");
        back(); sleep(250);
        back(); sleep(250);
        return true;
    }
    // 6. 檢測世界地圖圖示 (Btn_Global_Map_Icon)
    if (isImageVisible(screen, "Btn_Global_Map_Icon.png", 0.85, [11, 807, 66, 59])) {
        appendLog("🗺️ 偵測到世界地圖圖示，執行一次返回");
        back(); sleep(250);
        return true;
    }
    // 7. 檢測通用返回按鈕 (Back_Btn)
    // 座標修正：[0, 750, 100, 900] -> [0, 750, 100, 150]
    if (isImageVisible(screen, "Back_Btn.png", 0.85, [0, 750, 100, 150])) {
        appendLog("⚠️ 偵測到異常彈窗，執行盲點返回");
        back(); sleep(100);
        multiClick(10, 1592, 3, 200, "盲點返回");
        sleep(300);
        return true;
    }

    // 8. 檢測跳過故事按鈕 (ML_Btn_Skip)
    // 範圍 (394, 782, 110, 72)，點擊位置 (810, 1460)
    if (isImageVisible(screen, "ML_Btn_Skip.png", 0.85, [394, 782, 110, 72])) {
        appendLog("⏩ 偵測到跳過故事按鈕，點擊跳過");
        compatClick(810, 1460, "跳過故事");
        sleep(500);
        return true;
    }

    return false;
}

/**
 * 判斷是否正在過圖 (Loading)
 * 透過尋找畫面上的 Loading Logo 浮水印來判定
 */
function isLoading(screen) {
    if (isImageVisible(screen, "Loading_Screen_LOGO.png", 0.85, [130, 740, 270, 60])) {
        return true;
    }
    return false;
}

/**
 * 強制重置位置：返回卡普拉
 * @returns {boolean} 是否成功偵測到卡普拉對話框
 */
function backToKafra(isRetry) {
    appendLog("🗺️ 強制重置：嘗試返回主城卡普拉..." + (isRetry ? "(重試中)" : ""));
    if (!openGameplayPanel("系統")) {
        appendLog("⚠️ 無法確認主畫面或開啟系統面板，放棄執行返回卡普拉");
        return false;
    }
    sleep(1500);
    var method = storages.create("ROR_Settings").get("System_BackToKafra_Method", 0);
    var targetName = method === 0 ? "職業轉換鈕" : "王都訓練場鈕";

    var point = null;
    var centerX = 0, centerY = 0;
    var searchModes = ["primary", "fallback"];
    
    var primaryFeatures = {
        0: { // 職業轉換鈕
            firstColor: "#F6F8F9",
            points: [[-27, -35, "#F3F8FB"], [-34, -1, "#E5E7E7"], [0, -30, "#EDF6FB"], [-30, -17, "#D8EEF9"], [-28, -8, "#D0EFFF"], [-7, 5, "#C8CBCA"]]
        },
        1: { // 王都訓練場鈕
            firstColor: "#E9EBEC",
            points: [[-12, -37, "#EEF7FC"], [16, -30, "#E4EFF9"], [27, -2, "#ECEFEF"], [-10, -15, "#D2F0FF"], [2, -34, "#EBF6FC"], [6, -35, "#ECF7FC"]]
        }
    };
    
    var fallbackFeatures = {
        0: {
            firstColor: "#ECF6FB",
            points: [[13, 5, "#E5F4FC"], [12, 1, "#BBC4C7"], [9, 12, "#BBCDD5"], [-5, 10, "#DEF3FD"], [12, 7, "#BFCDD4"]]
        },
        1: {
            firstColor: "#E5F4FC",
            points: [[-1, 9, "#D3EBF6"], [-2, 3, "#BDCAD1"], [0, 9, "#D9F2FE"], [0, 2, "#E2F4FC"], [-1, 0, "#C8D5DB"], [-2, 12, "#ACC1CC"]]
        }
    };

    var found = false;
    for (var mIdx = 0; mIdx < searchModes.length; mIdx++) {
        var mode = searchModes[mIdx];
        var features = mode === "primary" ? primaryFeatures[method] : fallbackFeatures[method];
        appendLog("🔍 尋找" + targetName + "中 (" + mode + "模式)...");
        
        for (var i = 0; i < 3; i++) {
            var sysScreen = getResizedScreen();
            if (sysScreen) {
                var options = {
                    threshold: 15,
                    region: [47, 149, 361, 329]
                };
                point = images.findMultiColors(sysScreen, features.firstColor, features.points, options);
                sysScreen.recycle();
                if (point) {
                    var minX = 0, maxX = 0, minY = 0, maxY = 0;
                    for (var pIdx = 0; pIdx < features.points.length; pIdx++) {
                        if (features.points[pIdx][0] < minX) minX = features.points[pIdx][0];
                        if (features.points[pIdx][0] > maxX) maxX = features.points[pIdx][0];
                        if (features.points[pIdx][1] < minY) minY = features.points[pIdx][1];
                        if (features.points[pIdx][1] > maxY) maxY = features.points[pIdx][1];
                    }
                    centerX = point.x + Math.round((minX + maxX) / 2);
                    centerY = point.y + Math.round((minY + maxY) / 2);
                    found = true;
                    break;
                }
            }
            if (i < 2) {
                sleep(500);
            }
        }
        if (found) break;
    }

    if (found) {
        var p = toDesignCoord(centerX, centerY);
        appendLog("🎯 找到" + targetName + "，執行點擊 (" + p.x + ", " + p.y + ")");
        compatClick(p.x, p.y);
    } else {
        if (!isRetry) {
            appendLog("🔄 所有模式尋找三次失敗，嘗試重試該函數一次...");
            return backToKafra(true);
        } else {
            appendLog("⚠️ 未找到" + targetName + "，放棄執行返回卡普拉");
            return false;
        }
    }
    sleep(1000);

    var movingWaitTime = Date.now();
    resetMovingCheck();
    appendLog("⏳ 返回主城巡路中，監控廣告與卡普拉對話框...");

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

/**
 * 退出副本
 * @returns {boolean} 是否成功點擊退出
 */
function ExitInstance(checkMainScreen) {
    if (checkMainScreen === undefined) checkMainScreen = true;
    for (var i = 0; i < 3; i++) {
        var screen = getResizedScreen();
        if (!screen) continue;

        var shouldClick = !checkMainScreen || isImageVisible(screen, "Main_Screen.png");
        if (shouldClick) {
            appendLog("🚪 嘗試退出副本 (第 " + (i + 1) + " 次，checkMainScreen=" + checkMainScreen + ")...");
            compatClick(852, 618, "退出盲點");
            sleep(1500);

            var checkScreen = getResizedScreen();
            if (checkScreen) {
                if (isImageVisible(checkScreen, "Btn_Exit_Instance_Accept.png")) {
                    appendLog("✅ 找到退出確認鈕，點擊確認");
                    compatClick(657, 1020, "確認退出"); sleep(5000);
                    checkScreen.recycle();
                    screen.recycle();
                    return true;
                }
                checkScreen.recycle();
            }
        }
        screen.recycle();
        sleep(1000);
    }
    appendLog("❌ 退出副本嘗試上限已達", true);
    return false;
}

/**
 * 【狀態機備援除錯】
 * 遍巡傳入的條件。只要在畫面上偵測到其中任何一張圖片，
 * 就會自動回傳對應的目標狀態名稱 (caseName)。
 * 
 * 支援多種不同的傳參模式：
 * 1. 單案確認：Case_Check(screen, "Notice_Btn_Close.png", "CHECK_FLOW")
 * 2. 多案確認(Object Mapping)：Case_Check(screen, { "CHECK_FLOW": ["Notice_Btn_Close.png"], "GOOGLE_LOGIN": ["Btn_Click_To_Play.png"] })
 * 3. 多案確認(陣列清單)：Case_Check(screen, [{ caseName: "CHECK_FLOW", images: ["Notice_Btn_Close.png"] }])
 * 
 * @param {Image|string|string[]|object} param1 畫面 (screen) 或 圖片名稱、清單、條件物件
 * @param {string|string[]|object} [param2] 圖片名稱、清單、條件物件 或 目標狀態
 * @param {string} [param3] 目標狀態
 * @returns {string|null} 匹配到圖片時回傳 caseName，否則回傳 null
 */
function Case_Check(param1, param2, param3) {
    var screen = null;
    var arg1 = null;
    var arg2 = null;
    var isLocalScreen = false;

    // 💡 步驟一：靈活解析參數
    if (param1 && typeof param1.getWidth === "function") {
        screen = param1;
        arg1 = param2;
        arg2 = param3;
    } else {
        screen = getResizedScreen();
        if (!screen) return null;
        arg1 = param1;
        arg2 = param2;
        isLocalScreen = true;
    }

    if (!arg1) {
        if (isLocalScreen && screen) screen.recycle();
        return null;
    }

    var matchedCase = null;

    // 💡 步驟二：多案檢查 - 若 arg1 為 Object Mapping，且沒帶 arg2
    if (typeof arg1 === "object" && !Array.isArray(arg1) && !arg2) {
        for (var caseKey in arg1) {
            if (arg1.hasOwnProperty(caseKey)) {
                var imagesList = Array.isArray(arg1[caseKey]) ? arg1[caseKey] : [arg1[caseKey]];
                for (var i = 0; i < imagesList.length; i++) {
                    var imgCfg = imagesList[i];
                    var imgName = typeof imgCfg === "string" ? imgCfg : imgCfg.name;
                    var imgThreshold = typeof imgCfg === "object" ? imgCfg.threshold : 0.85;
                    var imgRegion = typeof imgCfg === "object" ? imgCfg.region : null;

                    if (isImageVisible(screen, imgName, imgThreshold, imgRegion)) {
                        appendLog("🔍 [Case_Check] 偵測到圖片: " + imgName + "，設定狀態為: " + caseKey);
                        matchedCase = caseKey;
                        break;
                    }
                }
                if (matchedCase) break;
            }
        }
    }
    // 💡 步驟三：多案檢查 - 若 arg1 為特定陣列格式：[{ caseName: "X", images: [...] }]
    else if (Array.isArray(arg1) && arg1.length > 0 && typeof arg1[0] === "object" && !arg2) {
        for (var j = 0; j < arg1.length; j++) {
            var item = arg1[j];
            if (item && item.caseName && item.images) {
                var imgList = Array.isArray(item.images) ? item.images : [item.images];
                for (var k = 0; k < imgList.length; k++) {
                    var cfg = imgList[k];
                    var name = typeof cfg === "string" ? cfg : cfg.name;
                    var threshold = typeof cfg === "object" ? (cfg.threshold || item.threshold) : (item.threshold || 0.85);
                    var region = typeof cfg === "object" ? (cfg.region || item.region) : (item.region || null);

                    if (isImageVisible(screen, name, threshold, region)) {
                        appendLog("🔍 [Case_Check] 偵測到圖片: " + name + "，設定狀態為: " + item.caseName);
                        matchedCase = item.caseName;
                        break;
                    }
                }
                if (matchedCase) break;
            }
        }
    }
    // 💡 步驟四：單案檢查 - 相容原有模式
    else if (arg2) {
        var singleList = Array.isArray(arg1) ? arg1 : [arg1];
        for (var m = 0; m < singleList.length; m++) {
            var sCfg = singleList[m];
            var sName = typeof sCfg === "string" ? sCfg : sCfg.name;
            var sThreshold = typeof sCfg === "object" ? sCfg.threshold : 0.85;
            var sRegion = typeof sCfg === "object" ? sCfg.region : null;

            if (isImageVisible(screen, sName, sThreshold, sRegion)) {
                appendLog("🔍 [Case_Check] 偵測到圖片: " + sName + "，設定狀態為: " + arg2);
                matchedCase = arg2;
                break;
            }
        }
    }

    if (isLocalScreen && screen) {
        screen.recycle();
    }

    return matchedCase;
}

/**
 * 返回主畫面函數
 * 使用多點找色檢測主畫面，支援正常亮度和半透明遮罩暗度
 */
function returnToMainScreen() {
    appendLog("🏠 嘗試返回主畫面...");
    var retryCount = 0;

    // (顏色座標參數已移至 checkIsMainScreen 中集中管理)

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
        var mainState = checkIsMainScreen(screen);

        // --- 決策執行階段 ---

        if (mainState === "NORMAL") {
            appendLog("✅ 已確認返回主畫面");
            screen.recycle();
            return true;
        }

        if (mainState === "DARK") {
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

/**
 * 自動復活函數
 * 在 (140, 500, 240, 300) 中尋找 "Death_Notice"，若找到則點擊 (450, 1355) 並回傳 TRUE
 * @param {Image} [screen] 縮放後的畫面
 * @returns {boolean} 是否觸發了復活
 */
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

var _cachedOcrFn = null;
/**
 * 獲取並快取當前系統中最優的 OCR 引擎函數
 */
function getOcrEngine() {
    if (_cachedOcrFn) return _cachedOcrFn;
    var rawFn = null;
    try {
        if (typeof paddle !== "undefined" && paddle.ocrText) rawFn = function (img) { return paddle.ocrText(img); };
        else if (typeof $paddle !== "undefined" && $paddle.ocrText) rawFn = function (img) { return $paddle.ocrText(img); };
        else if (typeof ocr !== "undefined" && ocr.detect) rawFn = function (img) { 
            var res = ocr.detect(img);
            if (!res) return "";
            if (typeof res === "string") return res;
            if (Array.isArray(res)) return res.map(function(r) { return r.text || r.label || r.words || ""; }).join(" | ");
            if (res.toArray) return res.toArray().map(function(r) { return r.text || String(r); }).join(" | ");
            return "";
        };
        else if (typeof $ocr !== "undefined" && $ocr.detect) rawFn = function (img) { 
            var res = $ocr.detect(img);
            if (!res) return "";
            if (typeof res === "string") return res;
            if (Array.isArray(res)) return res.map(function(r) { return r.text || r.label || r.words || ""; }).join(" | ");
            if (res.toArray) return res.toArray().map(function(r) { return r.text || String(r); }).join(" | ");
            return "";
        };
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
        else if (Array.isArray(r)) t = r.map(item => (item && item.text) ? item.text : String(item)).join(" ");
        else if (r !== null && r !== undefined) t = String(r);
        return t.trim();
    };
    return _cachedOcrFn;
}

/**
 * 統一高精度 OCR 文字識別 (採用 1x, 2x放大, 二值化雙倍放大相容流程)
 */
function recognizeText(clip) {
    var ocrFn = getOcrEngine();
    var gray = null, scaled2 = null, bin = null, scaledBin = null;
    try {
        gray = images.grayscale(clip);
        var res1 = ocrFn(gray);

        scaled2 = images.scale(gray, 2, 2);
        var res2 = ocrFn(scaled2);

        bin = images.threshold(gray, 150, 255, "BINARY");
        scaledBin = images.scale(bin, 2, 2);
        var res3 = ocrFn(scaledBin);

        var r1 = res1 ? res1.trim() : "";
        var r2 = res2 ? res2.trim() : "";
        var r3 = res3 ? res3.trim() : "";
        return r2 || r1 || r3 || "";
    } finally {
        if (scaled2) scaled2.recycle();
        if (gray) gray.recycle();
        if (bin) bin.recycle();
        if (scaledBin) scaledBin.recycle();
    }
}

/**
 * 統一高精度 OCR 數字/價格識別 (融合 2x 放大與多重閾值二值化相容流程)
 */
function recognizePriceOCR(clip) {
    var ocrFn = getOcrEngine();
    var gray = null, scaled2 = null;
    var result1 = "";
    try {
        gray = images.grayscale(clip);
        scaled2 = images.scale(gray, 2, 2);
        var r = String(ocrFn(scaled2) || "");
        r = r.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
        var nums = r.match(/\d+/g);
        result1 = nums ? nums.join("") : "";
    } finally {
        if (scaled2) scaled2.recycle();
    }

    var isSuspicious = result1 === "" || (result1.length >= 3 && result1.charAt(0) === "0");
    if (!isSuspicious) {
        if (gray) gray.recycle();
        return result1 || "0";
    }

    var fallbacks = [
        { th: 150, inv: false },
        { th: 140, inv: false },
        { th: 130, inv: false },
        { th: 120, inv: false },
        { th: 150, inv: true }
    ];
    try {
        for (var fi = 0; fi < fallbacks.length; fi++) {
            var fb = fallbacks[fi];
            var binF = null, scaledF = null;
            try {
                binF = images.threshold(gray, fb.th, 255, fb.inv ? "BINARY_INV" : "BINARY");
                scaledF = images.scale(binF, 2, 2);
                var rF = String(ocrFn(scaledF) || "");
                rF = rF.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                var numsF = rF.match(/\d+/g);
                var resultF = numsF ? numsF.join("") : "";

                if (resultF !== "" && resultF !== "0" && !(resultF.length >= 3 && resultF.charAt(0) === "0")) {
                    return resultF;
                }
            } finally {
                if (binF) binF.recycle();
                if (scaledF) scaledF.recycle();
            }
        }
    } finally {
        if (gray) gray.recycle();
    }

    return result1 || "0";
}

var _cachedItemDb = null;
function getItemDatabase() {
    if (_cachedItemDb) return _cachedItemDb;
    var dbPath = (_PathResolver && _PathResolver.rootDir ? _PathResolver.rootDir + "Utils/item.json" : files.path("./Utils/item.json"));
    if (!files.exists(dbPath)) return null;
    try {
        _cachedItemDb = JSON.parse(files.read(dbPath));
        return _cachedItemDb;
    } catch (e) {
        return null;
    }
}

function parseFeatureList(list) {
    for (var i = 0; i < list.length; i++) {
        var f = list[i];
        if (!f) continue;
        var fc = colors.parseColor(f.firstColor);
        f.r = (fc >> 16) & 0xFF; f.g = (fc >> 8) & 0xFF; f.b = fc & 0xFF;
        f.parsedPoints = [];
        for (var j = 0; j < f.points.length; j++) {
            var pc = colors.parseColor(f.points[j][2]);
            f.parsedPoints.push({ dx: f.points[j][0], dy: f.points[j][1], r: (pc >> 16) & 0xFF, g: (pc >> 8) & 0xFF, b: pc & 0xFF });
        }
    }
}

function findFeatureInImage(img, left, top, w, h, featObj, threshold, driftX, driftY) {
    threshold = threshold || 15;
    driftX = (driftX !== undefined) ? driftX : 1;
    driftY = (driftY !== undefined) ? driftY : 0;
    var cx = featObj.baseX, cy = featObj.baseY;
    var imgW = img.getWidth(), imgH = img.getHeight();
    for (var baseOy = -driftY; baseOy <= driftY; baseOy++) {
        for (var baseOx = -driftX; baseOx <= driftX; baseOx++) {
            var lx = cx + baseOx, ly = cy + baseOy;
            if (lx < 0 || lx >= w || ly < 0 || ly >= h) continue;
            var gx = left + lx, gy = top + ly;
            if (gx < 0 || gx >= imgW || gy < 0 || gy >= imgH) continue;
            var c = images.pixel(img, gx, gy);
            var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
            var baseDist = Math.max(Math.abs(featObj.r - pr), Math.abs(featObj.g - pg), Math.abs(featObj.b - pb));
            if (baseDist > threshold) continue;
            var allPointsMatched = true;
            for (var i = 0; i < featObj.parsedPoints.length; i++) {
                var pt = featObj.parsedPoints[i], px = lx + pt.dx, py = ly + pt.dy;
                if (px < 0 || px >= w || py < 0 || py >= h) { allPointsMatched = false; break; }
                var pMatch = false;
                for (var oy = -1; oy <= 1; oy++) {
                    for (var ox = -1; ox <= 1; ox++) {
                        var nx = px + ox, ny = py + oy;
                        if (nx >= 0 && nx < w && ny >= 0 && ny < h) {
                            var gnx = left + nx, gny = top + ny;
                            if (gnx >= 0 && gnx < imgW && gny >= 0 && gny < imgH) {
                                var ptC = images.pixel(img, gnx, gny);
                                var ptR = (ptC >> 16) & 0xFF, ptG = (ptC >> 8) & 0xFF, ptB = ptC & 0xFF;
                                if (Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB)) <= threshold) { pMatch = true; break; }
                            }
                        }
                    }
                    if (pMatch) break;
                }
                if (!pMatch) { allPointsMatched = false; break; }
            }
            if (allPointsMatched) return true;
        }
    }
    return false;
}

function findFeatureInClip(clipImg, featObj, threshold, driftX, driftY) {
    return findFeatureInImage(clipImg, 0, 0, clipImg.getWidth(), clipImg.getHeight(), featObj, threshold, driftX, driftY);
}

/**
 * 在指定的網格面板中尋找目標物品
 * @param {string} targetItemName - 目標物品名稱
 * @param {object} panelConfig - 面板設定檔 (含 searchRegions, gridConfig, gridFeature)
 * @param {function} [checkPauseFn] - 檢查暫停的函數
 * @returns {object|null} - 回傳 { coord: {x, y}, firstCellImg: image } (coord 為設計螢幕點擊座標)
 */
function findTargetItemInGrid(targetItemName, panelConfig, checkPauseFn, options) {
    options = options || {};
    if (checkPauseFn) checkPauseFn();
    var db = getItemDatabase();
    if (!db) { appendLog("找不到 item.json 或解析失敗"); return null; }
    
    var targetItemData = null;
    for (var k in db.items) {
        if (db.items[k].name_zh === targetItemName || db.items[k].name === targetItemName) {
            targetItemData = db.items[k]; break;
        }
    }
    if (!targetItemData || !targetItemData.features) {
        appendLog("在資料庫找不到物品: " + targetItemName);
        return null;
    }

    var useEnhancedMatching = !!options.enhancedMatching;
    var base64Img = null;
    if (useEnhancedMatching && targetItemData.features.base64_str && typeof images.fromBase64 === "function") {
        try {
            base64Img = images.fromBase64(targetItemData.features.base64_str);
            if (base64Img) {
                appendLog("🔍 啟用強化找圖模式 (Base64 模板)");
            }
        } catch(e) {
            base64Img = null;
        }
    }
    
    var rarityKey = targetItemData.features.rarity;
    var rarityFeatureObj = null;
    if (db.ui_features && db.ui_features.rarity_features) {
        for (var rk in db.ui_features.rarity_features) {
            if (rk.indexOf(rarityKey) >= 0 && rk.indexOf("Item_") >= 0) { rarityFeatureObj = db.ui_features.rarity_features[rk]; break; }
        }
    }
    
    var itemPoints = targetItemData.features.item_icon;
    var basePoint = itemPoints[0];
    var itemFeatureObj = { name: targetItemName, baseX: basePoint.x, baseY: basePoint.y, firstColor: basePoint.color, points: [] };
    for (var p = 1; p < itemPoints.length; p++) {
        itemFeatureObj.points.push([ itemPoints[p].x - basePoint.x, itemPoints[p].y - basePoint.y, itemPoints[p].color ]);
    }
    
    parseFeatureList([itemFeatureObj].concat(rarityFeatureObj ? [rarityFeatureObj] : []));
    
    var originalImg = captureScreen();
    var fx = 506.25 / originalImg.getWidth(), fy = 900 / originalImg.getHeight();
    var img = images.scale(originalImg, fx, fy);
    
    var searchRegions = panelConfig.searchRegions;
    var gridConfig = panelConfig.gridConfig;
    var gridFeature = panelConfig.gridFeature;
    
    var gColor = colors.parseColor(gridFeature.firstColor);
    var gR = (gColor >> 16) & 0xFF, gG = (gColor >> 8) & 0xFF, gB = gColor & 0xFF;
    var parsedGridPoints = [];
    for (var i = 0; i < gridFeature.points.length; i++) {
        var pC = colors.parseColor(gridFeature.points[i][2]);
        parsedGridPoints.push({ dx: gridFeature.points[i][0], dy: gridFeature.points[i][1], r: (pC >> 16) & 0xFF, g: (pC >> 8) & 0xFF, b: pC & 0xFF });
    }
    
    function checkGridFeature(px, py) {
        var ptColor = images.pixel(img, px, py);
        var ptR = (ptColor >> 16) & 0xFF, ptG = (ptColor >> 8) & 0xFF, ptB = ptColor & 0xFF;
        if (Math.max(Math.abs(gR - ptR), Math.abs(gG - ptG), Math.abs(gB - ptB)) > 15) return false;
        var allowedOx = [0, -1, 1], allowedOy = [0, -1, 1];
        for (var k = 0; k < parsedGridPoints.length; k++) {
            var pt = parsedGridPoints[k];
            var pointMatched = false;
            for (var oyIdx = 0; oyIdx < allowedOy.length; oyIdx++) {
                for (var oxIdx = 0; oxIdx < allowedOx.length; oxIdx++) {
                    var nx = px + pt.dx + allowedOx[oxIdx], ny = py + pt.dy + allowedOy[oyIdx];
                    if (nx >= 0 && nx < img.getWidth() && ny >= 0 && ny < img.getHeight()) {
                        var ptC = images.pixel(img, nx, ny);
                        var pr = (ptC >> 16) & 0xFF, pg = (ptC >> 8) & 0xFF, pb = ptC & 0xFF;
                        if (Math.max(Math.abs(pt.r - pr), Math.abs(pt.g - pg), Math.abs(pt.b - pb)) <= 15) { pointMatched = true; break; }
                    }
                }
                if (pointMatched) break;
            }
            if (!pointMatched) return false;
        }
        return true;
    }
    
    var firstMatch = null;
    for (var r = 0; r < searchRegions.length; r++) {
        var reg = searchRegions[r];
        var startX = Math.max(0, reg[0]), startY = Math.max(0, reg[1]);
        var width = Math.min(img.getWidth() - startX, reg[2]), height = Math.min(img.getHeight() - startY, reg[3]);
        for (var y = startY; y < startY + height; y++) {
            for (var x = startX; x < startX + width; x++) {
                if (checkGridFeature(x, y)) {
                    var validPoints = [];
                    for (var by = y; by <= y + 3; by++) {
                        for (var bx = x; bx <= x + 3; bx++) {
                            if (checkGridFeature(bx, by)) validPoints.push({x: bx, y: by});
                        }
                    }
                    var sumX = 0, sumY = 0;
                    for (var k = 0; k < validPoints.length; k++) { sumX += validPoints[k].x; sumY += validPoints[k].y; }
                    firstMatch = { x: Math.round(sumX / validPoints.length), y: Math.round(sumY / validPoints.length) };
                    break;
                }
            }
            if (firstMatch) break;
        }
        if (firstMatch) break;
    }
    
    if (!firstMatch) {
        appendLog("無法在畫面中找到任何物品網格特徵點！");
        if (base64Img) base64Img.recycle();
        img.recycle(); originalImg.recycle();
        return null;
    }
    
    // --- 邊界限制與智慧網格推算 (支援 10 格或 15 格自適應) ---
    var panelRegion = panelConfig.panelRegion || (panelConfig.searchRegions && panelConfig.searchRegions.length === 1 ? panelConfig.searchRegions[0] : [33, 558, 430, 275]);
    var minX = panelRegion[0], minY = panelRegion[1];
    var maxX = panelRegion[0] + panelRegion[2], maxY = panelRegion[1] + panelRegion[3];

    // 1. 智慧反推 X 軸基準點 (固定 columns 欄)
    var originX = firstMatch.x;
    var detectedCol = 0;
    for (var testC = 0; testC < gridConfig.columns; testC++) {
        var candidateX = firstMatch.x - testC * gridConfig.spacingX;
        var leftEdge = candidateX + gridFeature.clipOffsetX;
        var rightEdge = candidateX + (gridConfig.columns - 1) * gridConfig.spacingX + gridFeature.clipOffsetX + 68;

        if (leftEdge >= minX && rightEdge <= maxX) {
            originX = candidateX;
            detectedCol = testC;
            break;
        }
    }

    // 2. 智慧反推 Y 軸完整行 (向上推到頂，向下收集完整行)
    var topRowY = firstMatch.y;
    while (topRowY - gridConfig.spacingY + gridFeature.clipOffsetY >= minY) {
        topRowY -= gridConfig.spacingY;
    }

    var validRows = [];
    var currRowY = topRowY;
    var rIndex = 0;
    while (currRowY + gridFeature.clipOffsetY + 68 <= maxY) {
        validRows.push({ y: currRowY, row: rIndex });
        currRowY += gridConfig.spacingY;
        rIndex++;
    }

    var matches = [];
    for (var r = 0; r < validRows.length; r++) {
        for (var c = 0; c < gridConfig.columns; c++) {
            var ex = originX + c * gridConfig.spacingX;
            var ey = validRows[r].y;
            matches.push({ x: ex, y: ey, row: validRows[r].row, col: c });
        }
    }
    
    var firstCellImg = null;
    if (matches.length > 0) {
        var p0 = matches[0];
        var fl = p0.x + gridFeature.clipOffsetX, ft = p0.y + gridFeature.clipOffsetY;
        if (fl < 0) fl = 0; if (ft < 0) ft = 0;
        var fr = fl + 68, fb = ft + 68;
        if (fr > img.getWidth()) fr = img.getWidth();
        if (fb > img.getHeight()) fb = img.getHeight();
        firstCellImg = images.clip(img, fl, ft, fr - fl, fb - ft);
    }
    
    var foundCoord = null;
    for (var i = 0; i < matches.length; i++) {
        if (checkPauseFn) checkPauseFn();
        var p = matches[i];
        var left = p.x + gridFeature.clipOffsetX;
        var top = p.y + gridFeature.clipOffsetY;
        if (left < 0) left = 0; if (top < 0) top = 0;
        var right = left + 68; var bottom = top + 68;
        if (right > img.getWidth()) right = img.getWidth();
        if (bottom > img.getHeight()) bottom = img.getHeight();
        var cellW = right - left, cellH = bottom - top;
        
        // --- 檢查是否為純白空白格 (快速跳過) ---
        var samplePoints = [
            [left + Math.floor(cellW / 2), top + Math.floor(cellH / 2)],
            [left + Math.floor(cellW / 3), top + Math.floor(cellH / 2)],
            [left + Math.floor(cellW * 2 / 3), top + Math.floor(cellH / 2)],
            [left + Math.floor(cellW / 2), top + Math.floor(cellH / 3)],
            [left + Math.floor(cellW / 2), top + Math.floor(cellH * 2 / 3)]
        ];
        var isPureWhite = true;
        for (var sp = 0; sp < samplePoints.length; sp++) {
            var spX = samplePoints[sp][0], spY = samplePoints[sp][1];
            if (spX >= 0 && spX < img.getWidth() && spY >= 0 && spY < img.getHeight()) {
                var spColor = images.pixel(img, spX, spY);
                var spr = (spColor >> 16) & 0xFF, spg = (spColor >> 8) & 0xFF, spb = spColor & 0xFF;
                if (spr < 240 || spg < 240 || spb < 240) {
                    isPureWhite = false;
                    break;
                }
            }
        }
        if (isPureWhite) continue;

        var isMatched = false;
        
        if (base64Img) {
            // 強化找圖模式：在該格子區域內使用 Base64 模板找圖 (threshold: 0.85)
            var m = images.findImage(img, base64Img, { threshold: 0.85, region: [left, top, cellW, cellH] });
            if (m) {
                isMatched = true;
            }
        }
        
        // 若未啟用強化找圖、或該物品無 Base64、或 Base64 找圖未果，則直接在大圖上做特徵比色 (無須 clip)
        if (!isMatched) {
            var rarityMatch = !rarityFeatureObj || findFeatureInImage(img, left, top, cellW, cellH, rarityFeatureObj, 25, 1, 1);
            if (rarityMatch) {
                if (findFeatureInImage(img, left, top, cellW, cellH, itemFeatureObj, 20, 2, 2)) {
                    isMatched = true;
                }
            }
        }
        
        if (isMatched) {
            foundCoord = toDesignCoord(left + 34, top + 34);
            break;
        }
    }
    
    if (base64Img) base64Img.recycle();
    img.recycle(); originalImg.recycle();
    return { coord: foundCoord, firstCellImg: firstCellImg };
}

module.exports = {
    init: init,
    appendLog: appendLog,
    getRealPoint: getRealPoint,
    toDesignCoord: toDesignCoord,
    compatClick: compatClick,
    compatSwipe: compatSwipe,
    getResizedScreen: getResizedScreen,
    offsetClick: offsetClick,
    isImageVisible: isImageVisible,
    findImagePos: findImagePos,
    checkIsMoving: checkIsMoving,
    resetMovingCheck: resetMovingCheck,
    multiClick: multiClick,
    openGameplayPanel: openGameplayPanel,
    closeGenericAds: closeGenericAds,
    backToKafra: backToKafra,
    ExitInstance: ExitInstance,
    Case_Check: Case_Check,
    returnToMainScreen: returnToMainScreen,
    checkIsMainScreen: checkIsMainScreen,
    autoResurrect: autoResurrect,
    isLoading: isLoading,
    recognizeText: recognizeText,
    recognizePriceOCR: recognizePriceOCR,
    getOcrEngine: getOcrEngine,
    findGameplayButtonRegion: findGameplayButtonRegion,
    findTargetItemInGrid: findTargetItemInGrid,
    getItemDatabase: getItemDatabase,
    // 保留舊名稱相容性
    fixedClick: compatClick
};

