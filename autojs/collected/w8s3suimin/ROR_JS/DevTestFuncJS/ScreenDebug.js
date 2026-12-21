// ============================================================
// ScreenDebug.js v2 - 聚焦找圖問題診斷
// 結論：captureScreen() 在 require 子模組中正常
//       問題是 Main_Screen.png 模板與畫面不符
// ============================================================

var SAVE_DIR = "/mnt/windows/BstSharedFolder/DebugImg/";
var IMAGE_PATH = "/mnt/windows/BstSharedFolder/ROR_JS/Images/Main_Screen.png";

try { files.ensureDir(SAVE_DIR + "x"); } catch (e) { }

// 1. 請求截圖權限
if (!requestScreenCapture(true)) {
    toastLog("❌ 請求截圖權限失敗");
    exit();
}
sleep(1500);

// ============================================================
// 【測試 C-Fix】重新截圖 + 找圖診斷（修正 recycle 問題）
// ============================================================
console.log("===== 找圖診斷 =====");

// ❶ 截一張全新的螢幕截圖（前一次呼叫已 recycle，必須重新截）
var screen = captureScreen();
if (!screen) {
    toastLog("❌ captureScreen() 回傳 null，終止");
    exit();
}
console.log("截圖尺寸: " + screen.getWidth() + "x" + screen.getHeight());

// ❷ 存截圖供人工比對
var screenSavePath = SAVE_DIR + "debug_live_screen.png";
try {
    images.save(screen, screenSavePath);
    console.log("✅ 即時截圖存至: " + screenSavePath);
} catch (e) {
    console.warn("⚠️ 儲存截圖失敗: " + e.message);
}

// ❸ 檢查模板
console.log("模板路徑: " + IMAGE_PATH);
console.log("模板存在: " + files.exists(IMAGE_PATH));

if (!files.exists(IMAGE_PATH)) {
    toastLog("❌ 模板圖片不存在");
    exit();
}

var tmpl = images.read(IMAGE_PATH);
if (!tmpl) {
    toastLog("❌ images.read() 回傳 null");
    exit();
}
console.log("模板尺寸: " + tmpl.getWidth() + "x" + tmpl.getHeight());

// ❹ 用各閾值掃描
var thresholds = [0.95, 0.90, 0.85, 0.80, 0.75, 0.70, 0.60, 0.50];
var found = false;
for (var i = 0; i < thresholds.length; i++) {
    var thr = thresholds[i];
    try {
        // 注意：每次 findImage 之前確認 screen 未被回收
        var p = images.findImage(screen, tmpl, { threshold: thr });
        console.log("threshold=" + thr + " → " + (p ? "✅ 找到 (" + p.x + "," + p.y + ")" : "❌ 未找到"));
        if (p) { found = true; break; }
    } catch (e) {
        console.error("threshold=" + thr + " → ❌ 例外: " + e.message);
        break;
    }
}

tmpl.recycle();

if (!found) {
    console.warn("⚠️ 所有閾值均找不到 Main_Screen.png");
    console.warn("   → 請打開 Others/debug_live_screen.png 與 Images/Main_Screen.png 比對外觀");
    console.warn("   → 若模板過期，需重新截圖製作新的 Main_Screen.png");
}

toastLog("診斷完成！請查看 ROR_JS/Others/ 資料夾中的 debug_live_screen.png");
