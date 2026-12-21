// ==========================================
// 快速切割圖片腳本 (QuickCrop.js)
// ==========================================
if (!requestScreenCapture()) { 
    toastLog("請求截圖失敗");
    exit(); 
}

// ==== 使用者定義區塊 ====
var BASE_PATH = "/mnt/windows/BstSharedFolder/DebugImg/"; // 請依需求修改路徑
var SAMPLE_IMAGE_PATH = BASE_PATH + "Sample.png"; // 基準圖(Sample)路徑

// 1. 偏移量 (切圖起始座標 = Sample找到的左上角座標 + 偏移量)
var OFFSET_X = 20; 
var OFFSET_Y = 20; 

// 2. 切圖尺寸
var CROP_WIDTH = 60;
var CROP_HEIGHT = 60;

// 3. 儲存名稱前綴 (儲存名稱 = 使用者定義_timestamp)
var SAVE_PREFIX = "TH_Level";
// ========================

// 輔助函數：取得格式化的時間戳
function getTimestampString() {
    var d = new Date();
    var pad = function(n) { return n < 10 ? '0' + n : n; };
    return d.getFullYear() + pad(d.getMonth() + 1) + pad(d.getDate()) + "_" + 
           pad(d.getHours()) + pad(d.getMinutes()) + pad(d.getSeconds());
}

function main() {
    var rawScreen = captureScreen();
    if (!rawScreen) {
        console.error("擷圖失敗");
        return;
    }

    // 縮放至 506.25 * 900 的標準開發找圖與截圖空間
    var screen = images.resize(rawScreen, [506.25, 900]);
    rawScreen.recycle(); // 釋放原始大圖
    
    var sampleImg = images.read(SAMPLE_IMAGE_PATH);
    
    if (!sampleImg) {
        console.error("找不到基準圖: " + SAMPLE_IMAGE_PATH);
        screen.recycle();
        return;
    }

    // 尋找畫面上所有的 Sample，假設最多找 20 個
    var matches = images.matchTemplate(screen, sampleImg, {
        threshold: 0.9,
        max: 20 
    });
    
    if (!matches || matches.matches.length === 0) {
        console.log("畫面上找不到任何 Sample 圖");
        sampleImg.recycle();
        screen.recycle();
        return;
    }
    
    var results = matches.matches;
    console.log("共找到 " + results.length + " 個 Sample，準備開始切圖...");
    
    var timestamp = getTimestampString();
    
    for (var i = 0; i < results.length; i++) {
        var match = results[i];
        
        // 1. 切圖起始座標 = Sample + 使用者定義偏移量
        var startX = match.point.x + OFFSET_X;
        var startY = match.point.y + OFFSET_Y;
        
        // 簡單的邊界檢查 (避免超出螢幕範圍報錯)
        if (startX < 0) startX = 0;
        if (startY < 0) startY = 0;
        if (startX + CROP_WIDTH > screen.width) startX = screen.width - CROP_WIDTH;
        if (startY + CROP_HEIGHT > screen.height) startY = screen.height - CROP_HEIGHT;
        
        // 2. 依照使用者定義尺寸切圖
        var clipImg = images.clip(screen, startX, startY, CROP_WIDTH, CROP_HEIGHT);
        
        // 3. 儲存名稱 = 使用者定義_timestamp (加上 index 避免同一批次覆蓋)
        var saveName = SAVE_PREFIX + "_" + timestamp + "_" + (i + 1) + ".png";
        var savePath = BASE_PATH + saveName;
        
        images.save(clipImg, savePath);
        clipImg.recycle();
        
        // 4. Log 紀錄
        console.log("【切圖 " + (i + 1) + " / " + results.length + "】");
        console.log(" - 起始座標: (" + startX + ", " + startY + ")");
        console.log(" - 尺寸: " + CROP_WIDTH + " x " + CROP_HEIGHT);
        console.log(" - 保存名稱: " + saveName);
    }
    
    sampleImg.recycle();
    screen.recycle(); // 釋放調整後的截圖資源
    console.log("===============================");
    console.log("切圖完成，總共輸出了 " + results.length + " 張圖片！");
}

main();
