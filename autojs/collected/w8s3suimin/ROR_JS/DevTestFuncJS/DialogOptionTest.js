/**
 * DialogOptionTest.js
 * 獨立測試腳本：檢測對話框選項按鈕 (100% 獨立，不依賴外部檔案)
 */

if (!requestScreenCapture(false)) {
    toastLog("截圖權限請求失敗");
    exit();
}

sleep(1000); // 確保權限請求對話框消失

let img = captureScreen();
if (!img) {
    toastLog("截圖失敗");
    exit();
}

// 取得設備原始解析度
let deviceWidth = img.getWidth();
let deviceHeight = img.getHeight();

// 將截圖等比例縮放至高 900 的標準找圖空間 (與 MultiColorTest.js 相同)
let targetHeight = 900;
let targetWidth = parseInt(targetHeight * (deviceWidth / deviceHeight));
let resizedImg = images.resize(img, [targetWidth, targetHeight]);

// 計算縮放比例用於逆推
let scaleX = targetWidth / deviceWidth;
let scaleY = targetHeight / deviceHeight;

let buttonsFound = [];
// 搜索區域: 座標(16, 703), 大小(31x178)
let searchRegion = [16, 703, 31, 178]; 
let firstColor = "#57AAFD";

// 多點找色特徵
let paths = [
    [446, 0, "#58ABFD"],   // 第 2 點:  偏移[446, 0],  #58ABFD  (座標: 476, 785)
    [1, -18, "#F7F9FA"],   // 第 3 點:  偏移[1, -18],  #F7F9FA  (座標: 31, 767)
    [1, 18, "#F7F9FA"],    // 第 4 點:  偏移[1, 18],  #F7F9FA  (座標: 31, 803)
    [449, 17, "#F7F9FA"],  // 第 5 點:  偏移[449, 17],  #F7F9FA  (座標: 479, 802)
    [447, -16, "#F6F9FA"]  // 第 6 點:  偏移[447, -16],  #F6F9FA  (座標: 477, 769)
];

let currentY = searchRegion[1];
let maxSearchY = searchRegion[1] + searchRegion[3];

log("開始搜尋對話框按鈕...");

while (currentY < maxSearchY) {
    let p = images.findMultiColors(resizedImg, firstColor, paths, {
        region: [searchRegion[0], currentY, searchRegion[2], maxSearchY - currentY],
        threshold: 15
    });

    if (p) {
        // 使用者指定按鈕的 X=330 (基準點)，將其與找到的特徵 Y 座標一併逆推回設備座標
        let targetDeviceX = Math.round(330 / scaleX);
        let targetDeviceY = Math.round(p.y / scaleY);
        
        buttonsFound.push({
            baseX: p.x,
            baseY: p.y,
            deviceX: targetDeviceX,
            deviceY: targetDeviceY
        });
        
        // 找到一個特徵後，Y座標往下平移 20px 繼續搜尋下一個
        currentY = p.y + 20;
    } else {
        break; // 找不到更多特徵就結束迴圈
    }
}

// 資源回收，防止內存溢出
resizedImg.recycle();

// 輸出 LOG
let msg = "總共找到 " + buttonsFound.length + " 個對話按鈕\n";
for (let i = 0; i < buttonsFound.length; i++) {
    msg += "按鈕 " + (i + 1) + ":\n";
    msg += "基準(高900): X=330, Y=" + buttonsFound[i].baseY + "\n";
    msg += "設備真實座標: X=" + buttonsFound[i].deviceX + ", Y=" + buttonsFound[i].deviceY + "\n";
    msg += "------------------------\n";
}

log(msg);
