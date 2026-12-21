// ============================================================================
// [測試腳本] 測試過期商品自動下架多點找色與座標計算 (100% 獨立運作版本)
// ============================================================================

if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}
toastLog("截圖權限獲取成功，開始測試過期商品多點找色...");
sleep(500);

var originalImg = captureScreen();
var dw = originalImg.getWidth();
var dh = originalImg.getHeight();

var fx = 506.25 / dw;
var fy = 900 / dh;
var img = images.scale(originalImg, fx, fy);

var regionA = [84, 293, 32, 547];
var regionB = [328, 290, 26, 547];
var firstColor = "#A6A6A6";
var points = [
    [-78, 2, "#A6A6A6"],
    [144, 0, "#A6A6A6"],
    [-38, 2, "#A6A6A6"]
];

console.log("=== 1. 檢測 A 區 ===");
var ptA = images.findMultiColors(img, firstColor, points, {
    region: regionA,
    threshold: 10
});
if (ptA) {
    console.log("✅ A 區檢測到過期商品: (" + ptA.x + ", " + ptA.y + ")");
    var designXA = Math.round(ptA.x * (900 / 506.25));
    var designYA = Math.round(ptA.y * (1600 / 900));
    console.log("   對應設計座標 (900x1600): (" + designXA + ", " + designYA + ")");
} else {
    console.log("⚪ A 區未檢測到過期商品");
}

console.log("=== 2. 檢測 B 區 ===");
var ptB = images.findMultiColors(img, firstColor, points, {
    region: regionB,
    threshold: 10
});
if (ptB) {
    console.log("✅ B 區檢測到過期商品: (" + ptB.x + ", " + ptB.y + ")");
    var designXB = Math.round(ptB.x * (900 / 506.25));
    var designYB = Math.round(ptB.y * (1600 / 900));
    console.log("   對應設計座標 (900x1600): (" + designXB + ", " + designYB + ")");
} else {
    console.log("⚪ B 區未檢測到過期商品");
}

img.recycle();
originalImg.recycle();
toastLog("過期商品檢測測試完畢");
