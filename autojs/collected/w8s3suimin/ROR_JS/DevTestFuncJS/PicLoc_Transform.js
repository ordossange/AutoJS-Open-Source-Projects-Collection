// ==========================================
// 測試模組：統一運算體系 (單一公式打擊測試)
// ==========================================
var _source = engines.myEngine().source.toString().replace(/^file:\/\//, "");
var _source = engines.myEngine().source.toString().replace(/^file:\/\//, "");
var rootDir = files.path("../");
var BASE_PATH = files.path("../Images/");

var BLACK_BAR_OFFSET = 546.875;      // 你計算出的 X 軸黑邊偏移
var Y_SCALE_FACTOR = 1600 / 900;     // 你計算出的 Y 軸渲染比例 (約 1.777)

console.log("🚀 啟動【統一運算體系】點擊測試...");
if (!requestScreenCapture()) { exit(); }

var screen = captureScreen();
console.log("📐 當前 Auto.js 底層畫布大小: " + screen.getWidth() + "x" + screen.getHeight());

var anchorImg = images.read(BASE_PATH + "Main_Screen.png");
if (!anchorImg) {
    console.error("❌ 找不到 Main_Screen.png");
    exit();
}

console.log("🔎 尋找主畫面按鈕...");
var p = findImage(screen, anchorImg, { threshold: 0.8 });

if (p) {
    // 1. 計算視覺中心點
    var visualCenterX = p.x + Math.floor(anchorImg.getWidth() / 2);
    var visualCenterY = p.y + Math.floor(anchorImg.getHeight() / 2);
    
    // 2. 無腦套用同一套公式 (不做方向判斷)
    var logicalX = visualCenterX - BLACK_BAR_OFFSET;
    var logicalY = visualCenterY * Y_SCALE_FACTOR;
    
    var targetX = Math.round(logicalX);
    var targetY = Math.round(logicalY);

    console.log("=======================================");
    console.log("📸 [視覺座標] 截圖位置: " + visualCenterX + ", " + visualCenterY);
    console.log("🧮 [運算座標] 公式轉換: " + targetX + ", " + targetY);
    console.log("=======================================");
    
    // 如果座標變成負數，Auto.js 的 click 可能會失效或報錯，但我們照樣送出指令測試極限
    if (targetX < 0 || targetY < 0 || targetX > screen.getWidth() || targetY > screen.getHeight()) {
        console.warn("⚠️ 警告：計算出的座標已超出實體螢幕範圍！");
    }

    console.log("👉 嘗試點擊: " + targetX + ", " + targetY);
    click(targetX, targetY);
    console.log("⏳ 點擊指令已送出！");
    
} else {
    console.error("❌ 畫面上找不到 Main_Screen.png");
}

anchorImg.recycle();
exit();