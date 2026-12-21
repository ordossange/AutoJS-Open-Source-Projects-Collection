// ====================================================================
// 商會水晶 OCR 掃描與 Supabase 上傳整合測試腳本
// ====================================================================

function appendLog(msg) {
    console.log(msg);
}

appendLog("\n=========================================");
appendLog("🚀 開始進行「商會水晶掃描 & 上傳」整合測試...");

var debugDir = "/mnt/windows/BstSharedFolder/DebugImg/";
try { files.ensureDir(debugDir); } catch(e) {}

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

// 統一縮放至基準解析度
var screen;
if (rawScreen.getWidth() === 506 && rawScreen.getHeight() === 900) {
    screen = images.copy(rawScreen);
} else {
    screen = images.resize(rawScreen, [506.25, 900]); 
}
rawScreen.recycle();

appendLog("🔍 正在掃描水晶數量 (綠色字區域)...");
var r = { name: "水晶總量", x: 251, y: 592, w: 142, h: 22 };

var safeX = Math.max(0, r.x);
var safeY = Math.max(0, r.y);
var safeW = Math.min(screen.getWidth() - safeX, r.w);
var safeH = Math.min(screen.getHeight() - safeY, r.h);

var clipImg = images.clip(screen, safeX, safeY, safeW, safeH);
var grayImg = images.grayscale(clipImg);
// 實測放大 2 倍最穩定
var scaledImg = images.scale(grayImg, 2, 2);

images.save(clipImg, debugDir + "crystal_test_raw.png");
images.save(scaledImg, debugDir + "crystal_test_2x.png");

// 嘗試獲取 PaddleOCR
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
    appendLog("⚠️ 找不到 PaddleOCR，將嘗試使用 MLKit...");
    ocrFn = function(img) {
        if (typeof $gmlkit !== "undefined") return $gmlkit.ocr(img, "en");
        if (typeof gmlkit !== "undefined") return gmlkit.ocr(img, "en");
        if (typeof ocr !== "undefined" && ocr.recognizeText) return ocr.recognizeText(img);
        return "";
    }
}

var rawText = ocrFn(scaledImg);
if (!rawText) rawText = "空白";

var text = rawText.trim();
var crystalCount = NaN;

if (text !== "空白") {
    // 預期格式可能是 "1,500 / 3000"，只取斜線前面的部分並去除逗號
    var crystalStr = text.split("/")[0].replace(/,/g, "").trim();
    crystalCount = parseInt(crystalStr);
}

appendLog("➤ OCR 原始辨識結果: " + text);
appendLog("➤ 解析後的水晶數量: " + (isNaN(crystalCount) ? "解析失敗" : crystalCount));

clipImg.recycle();
grayImg.recycle();
scaledImg.recycle();
if (screen && screen.recycle) screen.recycle();

if (isNaN(crystalCount)) {
    appendLog("❌ 水晶解析失敗，終止上傳測試。");
    exit();
}

// ==========================================
// 準備將成功掃描到的水晶數量上傳至 Supabase
// ==========================================
appendLog("---------------------------------------");
appendLog("📤 準備上傳至資料庫...");

var SUPABASE_URL = "https://jzsxttkfknlkbxbtgodv.supabase.co";
var ANON_KEY = "sb_publishable_3QV5ty00INz6eUN3e1t82g_2rd2D2Ux";

// 測試資料：使用月光葵，加上開發者授權碼
var testData = {
    authCode: "DEV-W8S3S-999",
    gameAccount: "sunny100940@gmail.com",
    serverName: "諸神詠嘆",
    charSlot: 1,
    crystal: crystalCount,
    charName: "月光葵"
};

appendLog("   ➤ 授權碼: " + testData.authCode);
appendLog("   ➤ 角色: " + testData.charName + " (" + testData.profession + ")");
appendLog("   ➤ 水晶數量: " + testData.crystal);

var url = SUPABASE_URL + "/rest/v1/rpc/update_character_crystal_by_auth";
var payload = {
    p_auth_code: testData.authCode,
    p_game_account: testData.gameAccount,
    p_server_name: testData.serverName,
    p_char_slot: testData.charSlot,
    p_crystal: testData.crystal
};

try {
    var response = http.postJson(url, payload, {
        headers: {
            "apikey": ANON_KEY,
            "Authorization": "Bearer " + ANON_KEY,
            "Content-Type": "application/json"
        }
    });

    if (response.statusCode >= 200 && response.statusCode < 300) {
        var result = response.body.json();
        if (result.success) {
            appendLog("✅ [水晶] 更新成功！(後台角色 ID: " + result.character_id + ")");
        } else {
            appendLog("❌ [水晶] 更新失敗: " + result.message);
        }
    } else {
        appendLog("❌ [水晶] 請求失敗，狀態碼: " + response.statusCode);
        appendLog("內容: " + response.body.string());
    }
} catch (e) {
    appendLog("❌ 網路請求例外錯誤: " + e);
}

appendLog("=========================================\n");
