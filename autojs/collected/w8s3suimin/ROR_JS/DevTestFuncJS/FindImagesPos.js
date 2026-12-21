// ====================================================================
// 每日挑戰 刷新按鈕 (DC_Btn_Refresh.png) 位置驗證與定位腳本 (FindImagesPos.js)
// ====================================================================
// 💡 本腳本 100% 獨立運作，不引用任何外部元件或自定義工具類（符合規範）。
//    用途：
//    1. 自動加載圖庫中的 `DC_Btn_Refresh.png`。
//    2. 在畫面上找出所有匹配該圖標的位置，並報告總數。
//    3. 詳細列出每個圖標【左上角】的位置（506.25x900、900x1600 設計及設備實體坐標）。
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

var BASE_PATH = files.join(rootDir, "Images");
var DEBUG_DIR = files.join(rootDir, "DebugImg");
files.ensureDir(DEBUG_DIR + "/");

var imgName = "DC_Btn_Refresh.png";
var fullPath = files.join(BASE_PATH, imgName);

console.log("=========================================");
console.log("📂 專案根目錄: " + rootDir);
console.log("📂 圖片庫路徑: " + fullPath);
console.log("📂 偵錯圖片儲存: " + DEBUG_DIR);
console.log("=========================================");

// 1. 檢查圖片檔案是否存在
if (!files.exists(fullPath)) {
    console.error("❌ 找不到圖片檔案！請確認您已將裁剪好的 `" + imgName + "` 存入 Images 資料夾中。");
    exit();
}

// 2. 請求擷圖權限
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
var originalWidth = rawScreen.getWidth();
var originalHeight = rawScreen.getHeight();
rawScreen.recycle();

// 儲存完整畫面以備比對
images.save(screen, files.join(DEBUG_DIR, "dc_refresh_full_screen.png"));

var template = images.read(fullPath);
if (!template) {
    console.error("❌ 讀取模板圖片失敗: " + fullPath);
    screen.recycle();
    exit();
}

console.log("\n=========================================");
console.log("🔍 開始進行範本比對，搜尋所有刷新按鈕位置...");
console.log("=========================================");

// 在 506x900 空間的卡片顯示區域 (Y: 300 到 800) 內搜尋
var searchRegion = [0, 300, 506, 500];

var matches = images.matchTemplate(screen, template, {
    threshold: 0.75, // 相似度閥值
    max: 10,         // 最多尋找 10 個
    region: searchRegion
});

var foundPoints = [];
if (matches && matches.matches) {
    foundPoints = matches.matches.map(function(m) {
        // 💡 修正：直接返回匹配點的左上角坐標，不再加半寬高
        return {
            x: m.point.x,
            y: m.point.y,
            similarity: m.similarity
        };
    });
}
template.recycle();

// 排序：先按 Y 軸 (相差 25 像素視為同一行)，再按 X 軸排序，確保順序與畫面上卡片一致
foundPoints.sort(function(a, b) {
    return (Math.abs(a.y - b.y) < 25) ? a.x - b.x : a.y - b.y;
});

console.log("🎯 畫面上偵測到刷新按鈕數量: " + foundPoints.length + " 個");

foundPoints.forEach(function(pt, idx) {
    // 轉換為 900x1600 設計空間左上角坐標
    var designX = Math.round(pt.x * (900 / 506.25));
    var designY = Math.round(pt.y * (1600 / 900));

    // 轉換為實體螢幕左上角座標
    var realX = Math.round(pt.x * (originalWidth / 506.25));
    var realY = Math.round(pt.y * (originalHeight / 900));

    console.log("\n-----------------------------------------");
    console.log("👉【圖片 " + (idx + 1) + "】 - 相似度: " + pt.similarity.toFixed(4));
    console.log("   📍 506x900 搜圖左上角: (" + pt.x + ", " + pt.y + ")");
    console.log("   📐 900x1600 設計左上角: (" + designX + ", " + designY + ")");
    console.log("   📱 實體設備左上角 (" + originalWidth + "x" + originalHeight + "): (" + realX + ", " + realY + ")");
});

screen.recycle();
console.log("\n=========================================");
console.log("✅ 刷新按鈕位置（左上角）查找完成！");
console.log("💾 偵錯截圖已存入: " + DEBUG_DIR);
console.log("=========================================");