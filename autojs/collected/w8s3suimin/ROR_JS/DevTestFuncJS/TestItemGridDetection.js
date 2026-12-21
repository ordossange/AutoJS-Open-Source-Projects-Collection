// ============================================================================
// [測試腳本] 物品欄網格特徵點定位測試 (100% 獨立無外部依賴)
// ============================================================================

// 1. 請求截圖權限 (如果是開發環境且已經給過權限，這行不會彈出視窗)
if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}
toastLog("截圖權限獲取成功，開始執行辨識...");
sleep(500); // 等待可能出現的 Toast 或權限提示消失

// 2. 擷取畫面並縮放至基準空間 (506.25 x 900)
var originalImg = captureScreen();
var fx = 506.25 / originalImg.getWidth();
var fy = 900 / originalImg.getHeight();
var img = images.scale(originalImg, fx, fy);

// 3. 定義使用者提供的特徵點 (增加更多直線點以避免誤判)
var firstColor = "#B5B5B5";
var points = [
    [68, 2, "#B3B3B3"],
    [24, -34, "#B8B8B8"],
    [24, 34, "#B4B4B4"],
    [0, -20, "#B4B4B4"],
    [68, 20, "#B0B0B0"],
    [44, -34, "#B8B8B8"],
    [45, 34, "#B4B4B4"],
    [0, 18, "#B4B4B4"],
    [68, -15, "#B5B5B5"]
];

// 預先解析顏色
var firstColorInt = colors.parseColor(firstColor);
var firstR = (firstColorInt >> 16) & 0xFF;
var firstG = (firstColorInt >> 8) & 0xFF;
var firstB = firstColorInt & 0xFF;

var parsedPoints = [];
for (var i = 0; i < points.length; i++) {
    var pColorInt = colors.parseColor(points[i][2]);
    parsedPoints.push({
        dx: points[i][0],
        dy: points[i][1],
        r: (pColorInt >> 16) & 0xFF,
        g: (pColorInt >> 8) & 0xFF,
        b: pColorInt & 0xFF
    });
}

// 定義指定的搜索區域
var searchRegions = [
    [10, 255, 90, 561],  // 區域 A
    [254, 255, 90, 561]  // 區域 B
];

var rawMatches = [];
var threshold = 15; // 提高容錯值，靠更多特徵點來過濾誤判

// 抽離出特徵比對函式，方便重複呼叫
function checkFeature(x, y) {
    var c = images.pixel(img, x, y);
    var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
    if (Math.max(Math.abs(firstR - pr), Math.abs(firstG - pg), Math.abs(firstB - pb)) > threshold) return false;
    
    for (var i = 0; i < parsedPoints.length; i++) {
        var pt = parsedPoints[i];
        var px = x + pt.dx;
        var py = y + pt.dy;
        if (px < 0 || px >= 506.25 || py < 0 || py >= 900) return false;
        
        // 智慧邊界容錯：左右邊界只允許 X 偏移，上下邊界只允許 Y 偏移
        var allowedOx = [-1, 0, 1];
        var allowedOy = [-1, 0, 1];
        if (pt.dx === 0 || pt.dx === 68) allowedOy = [0]; // 垂直線
        if (pt.dy === -34 || pt.dy === 34) allowedOx = [0]; // 水平線
        
        var pointMatched = false;
        for (var oyIdx = 0; oyIdx < allowedOy.length; oyIdx++) {
            for (var oxIdx = 0; oxIdx < allowedOx.length; oxIdx++) {
                var ox = allowedOx[oxIdx];
                var oy = allowedOy[oyIdx];
                var nx = px + ox, ny = py + oy;
                if (nx >= 0 && nx < 506.25 && ny >= 0 && ny < 900) {
                    var ptColor = images.pixel(img, nx, ny);
                    var ptR = (ptColor >> 16) & 0xFF, ptG = (ptColor >> 8) & 0xFF, ptB = ptColor & 0xFF;
                    if (Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB)) <= threshold) {
                        pointMatched = true; break;
                    }
                }
            }
            if (pointMatched) break;
        }
        if (!pointMatched) return false;
    }
    return true;
}

var firstMatch = null;

// 1. 由上往下掃描尋找第一格 (Anchor)
for (var r = 0; r < searchRegions.length; r++) {
    var reg = searchRegions[r];
    var startX = reg[0], startY = reg[1], width = reg[2], height = reg[3];
    if (startX < 0) startX = 0;
    if (startY < 0) startY = 0;
    if (startX + width > 506.25) width = Math.floor(506.25 - startX);
    if (startY + height > 900) height = 900 - startY;

    for (var y = startY; y < startY + height; y++) {
        for (var x = startX; x < startX + width; x++) {
            if (checkFeature(x, y)) {
                // 群集中心演算法 (Blob Centroid)
                var validPoints = [];
                for (var by = y; by <= y + 3; by++) {
                    for (var bx = x; bx <= x + 3; bx++) {
                        if (checkFeature(bx, by)) validPoints.push({x: bx, y: by});
                    }
                }
                var sumX = 0, sumY = 0;
                for (var k = 0; k < validPoints.length; k++) {
                    sumX += validPoints[k].x;
                    sumY += validPoints[k].y;
                }
                firstMatch = {
                    x: Math.round(sumX / validPoints.length),
                    y: Math.round(sumY / validPoints.length)
                };
                break;
            }
        }
        if (firstMatch) break;
    }
    if (firstMatch) break;
}

var matches = [];
if (firstMatch) {
    var anchor = firstMatch;
    var col0_x = anchor.x;
    var col1_x = anchor.x + 243;
    console.log("找到第一格基準點 (Anchor): [X: " + anchor.x + ", Y: " + anchor.y + "]");
    
    // 2. 預先推算 10 格 (2 欄 5 列) 的理論座標，並剔除超出畫面邊界者
    var theoreticalGrids = [];
    var bottomLimit = 255 + 561; // 滾動區域的下緣
    for (var row = 0; row < 5; row++) {
        for (var col = 0; col < 2; col++) {
            var gX = anchor.x + col * 243;
            var gY = anchor.y + row * 108;
            
            // 確保這格的最底部特徵 (Y + 34) 不會超出滾動區域，否則代表它被 UI 切掉了，直接捨棄
            if (gY + 34 <= bottomLimit) {
                theoreticalGrids.push({
                    x: gX,
                    y: gY
                });
            }
        }
    }
    
    // 3. 從第 10 格往回逆向驗證 (index: 9 -> 0)，確保格子完整可見
    var totalItems = 0;
    for (var i = theoreticalGrids.length - 1; i >= 0; i--) {
        var grid = theoreticalGrids[i];
        if (checkFeature(grid.x, grid.y)) {
            totalItems = i + 1;
            console.log("從第 " + (i+1) + " 格驗證成功！推算畫面上共有 " + totalItems + " 個完整物品");
            break;
        }
    }
    
    // 4. 將確認存在的格子推入 matches 中
    for (var i = 0; i < totalItems; i++) {
        matches.push(theoreticalGrids[i]);
    }
} else {
    console.warn("未能找到第一格基準點！");
}

// --- 執行一次性的裁切與存檔 ---
for (var i = 0; i < matches.length; i++) {
    var p = matches[i];
    // 根據特徵點極值重新定義框的大小 (X: 0~68, Y: -34~34)
    var left = p.x;
    var top = p.y - 34;
    var right = p.x + 68;
    var bottom = p.y + 34;
    
    try {
        var clipW = right - left;
        var clipH = bottom - top;
        if (left >= 0 && top >= 0 && left + clipW <= img.getWidth() && top + clipH <= img.getHeight()) {
            var clipImg = images.clip(img, left, top, clipW, clipH);
            var savePath = "/mnt/windows/BstSharedFolder/DebugImg/crop_" + i + ".png";
            images.save(clipImg, savePath);
            clipImg.recycle();
            console.log("已儲存裁切圖片: " + savePath);
        }
    } catch (e) {
        console.error("裁切圖片失敗: " + e);
    }
}

// --- 輸出結果與畫框 ---
toastLog("辨識完成，共找到 " + matches.length + " 個相符的格子");

// 5. 視覺化驗證 (使用全螢幕懸浮窗 Canvas 繪製結果)
var window = floaty.rawWindow(
    <canvas id="board" w="*" h="*" />
);
// 設定為全螢幕並可點擊
window.setSize(device.width, device.height);
window.setTouchable(true);

// 點擊懸浮窗任何一處即可關閉腳本
window.board.on("click", function(){
    toastLog("關閉測試視窗");
    window.close();
    originalImg.recycle();
    img.recycle();
    exit();
});

// 在畫面上繪製截圖與標記
window.board.on("draw", function(canvas) {
    try {
        // 如果圖片已被回收，就不要再畫了
        if (originalImg.isRecycled()) return;
        
        // 繪製原始螢幕大小的截圖作為底圖
        canvas.drawBitmap(originalImg.getBitmap(), 0, 0, null);
        
        // 計算繪製時的還原比例 (從基準空間還原回截圖原始大小)
        // 使用 originalImg 的長寬而不是 device.width/height，因為不同設備可能有虛擬導航列或像素密度差異
        var restoreFx = originalImg.getWidth() / 506.25;
        var restoreFy = originalImg.getHeight() / 900;
        
        // 設定畫筆 (紅框)
        var paint = new Paint();
        paint.setColor(colors.parseColor("#FF0000")); // 紅色
        paint.setStrokeWidth(5);
        paint.setStyle(Paint.Style.STROKE);

        for (var i = 0; i < matches.length; i++) {
            var p = matches[i];
            
            // 使用特徵點極值定義的畫框範圍 (X: 0~68, Y: -34~34)
            var left = p.x;
            var top = p.y - 34;
            var right = p.x + 68;
            var bottom = p.y + 34;
            
            // 將基準空間座標還原回真實螢幕座標進行繪製
            var drawLeft = left * restoreFx;
            var drawTop = top * restoreFy;
            var drawRight = right * restoreFx;
            var drawBottom = bottom * restoreFy;
            
            var rect = new android.graphics.Rect(drawLeft, drawTop, drawRight, drawBottom);
            canvas.drawRect(rect, paint);
        }
    } catch (e) {
        // 忽略關閉視窗時可能發生的圖片回收錯誤
    }
});

// 安全機制：顯示 3 秒後自動關閉，避免卡死
setTimeout(function(){
    toastLog("自動結束測試");
    window.close();
    originalImg.recycle();
    img.recycle(); // 記得釋放圖片資源
    exit();
}, 3000);
