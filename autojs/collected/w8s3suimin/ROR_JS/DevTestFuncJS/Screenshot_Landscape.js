// 1. 請求截圖權限 (如果之前授權過會直接跳過)
if (!requestScreenCapture(true)) {
    console.error("請在螢幕上點擊『立即開始』以允許截圖");
    exit();
}

// 2. 定義導出路徑 (使用時間戳避免覆蓋舊檔案)
var timestamp = Date.now();
var saveDir = "/mnt/windows/BstSharedFolder/DebugImg/";
var fileName960 = "debug_landscape_960x540_" + timestamp + ".png";
var fileNameRaw = "debug_landscape_raw_" + timestamp + ".png";
var path960 = saveDir + fileName960;
var pathRaw = saveDir + fileNameRaw;

// 3. 延遲 300ms，快速響應
console.log("請在 300ms 內切換到遊戲畫面...");
sleep(300);

// 4. 執行截圖
var img = captureScreen();

if (img) {
    var rawW = img.getWidth();
    var rawH = img.getHeight();
    console.log("當前螢幕截圖原生解析度: " + rawW + " x " + rawH);

    // 儲存原始解析度截圖
    images.save(img, pathRaw);
    console.log("原圖截圖已保存至：" + pathRaw);

    // 縮放為標準橫屏辨識尺寸 960 * 540
    var resizedImg = images.resize(img, [960, 540]);
    images.save(resizedImg, path960);
    console.log("960x540 辨識基準截圖已保存至：" + path960);

    // 釋放圖片資源
    resizedImg.recycle();
    img.recycle();
    toast("橫屏截圖完成！");
} else {
    console.error("截圖失敗：無法獲取螢幕圖像");
}
