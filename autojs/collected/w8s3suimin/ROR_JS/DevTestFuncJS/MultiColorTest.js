// ============================================================
// MultiColorTest.js - 通用型多點抓色特徵測試函數
// ============================================================

function getFormattedTime() {
    var d = new Date();
    var hh = ("0" + d.getHours()).slice(-2);
    var mm = ("0" + d.getMinutes()).slice(-2);
    var ss = ("0" + d.getSeconds()).slice(-2);
    return "[" + hh + ":" + mm + ":" + ss + "] ";
}

function appendLog(msg, isError) {
    var timeStr = getFormattedTime();
    if (isError) {
        console.error(timeStr + msg);
    } else {
        console.log(timeStr + msg);
    }
}

function intToHex(colorInt) {
    var hex = (colorInt & 0xFFFFFF).toString(16).toUpperCase();
    while (hex.length < 6) hex = "0" + hex;
    return "#" + hex;
}

if (!requestScreenCapture(false)) {
    console.error("❌ 請在螢幕上點擊『立即開始』以允許截圖");
    exit();
}
sleep(500);

appendLog("===== 🚀 開始執行 通用型多點抓色特徵測試 =====");

var rawScreen = captureScreen();
if (!rawScreen) {
    appendLog("❌ 擷取螢幕失敗，請重新執行。", true);
    exit();
}

// 記錄設備原始解析度
var deviceWidth = rawScreen.width;
var deviceHeight = rawScreen.height;

// 預設將截圖等比例縮放至高 900 的標準找圖空間 (506 x 900)
// 若要測試原解析度，可將此段註解並改用 var screen = rawScreen;
var screen = images.resize(rawScreen, [parseInt(900 * (deviceWidth / deviceHeight)), 900]);
rawScreen.recycle();

var screenWidth = screen.width;
var screenHeight = screen.height;

// ==========================================
// 🔻🔻🔻 請在此處貼上您的搜尋參數 🔻🔻🔻                           
// ==========================================

var searchTargets = [
    //{
      //  name: "職業轉換鈕",
        //firstColor: "#ECF6FB", 
        //points: [
        //    [13, 5, "#E5F4FC"], [12, 1, "#BBC4C7"], [9, 12, "#BBCDD5"], [-5, 10, "#DEF3FD"], [12, 7, "#BFCDD4"]
        //],
        //region: [47, 149, 361, 329],
        //threshold: 32
    //},
        {
        name: "職業轉換鈕(繁體中文)",
        firstColor: "#F6F8F9",
        points: [
            [-27, -35, "#F3F8FB"], // 該點獨立排除 17 張圖
            [-34, -1, "#E5E7E7"], // 該點獨立排除 17 張圖
            [0, -30, "#EDF6FB"], // 該點獨立排除 17 張圖
            [-30, -17, "#D8EEF9"], // 該點獨立排除 17 張圖
            [-28, -8, "#D0EFFF"], // 該點獨立排除 17 張圖
            [-7, 5, "#C8CBCA"], // 該點獨立排除 17 張圖
        ],
        region: [49, 150, 357, 315],
        threshold: 15
    },
    {
        name: "王都訓練場(繁體中文)",
        firstColor: "#E9EBEC",
        points: [
            [-12, -37, "#EEF7FC"], // 該點獨立排除 17 張圖
            [16, -30, "#E4EFF9"], // 該點獨立排除 17 張圖
            [27, -2, "#ECEFEF"], // 該點獨立排除 17 張圖
            [-10, -15, "#D2F0FF"], // 該點獨立排除 17 張圖
            [2, -34, "#EBF6FC"], // 該點獨立排除 17 張圖
            [6, -35, "#ECF7FC"] // 該點獨立排除 17 張圖
        ],
        region: [49, 150, 357, 315],
        threshold: 15
    }
];

// ==========================================
// 🔺🔺🔺 參數設定區結束 🔺🔺🔺
// ==========================================

for (var targetIdx = 0; targetIdx < searchTargets.length; targetIdx++) {
    var target = searchTargets[targetIdx];
    appendLog("\n================================================");
    appendLog("🔵 開始測試特徵: " + target.name);
    
    var firstColor = target.firstColor;
    var points = target.points;
    var testRegion = target.region;
    var threshold = target.threshold;

    var searchRegion = testRegion || [0, 0, screenWidth, screenHeight];

    appendLog("🔍 搜尋區域 (region): " + JSON.stringify(searchRegion) + (testRegion ? "" : " (全螢幕)"));
    appendLog("🎯 閥值 (threshold): " + threshold);
    appendLog("🎨 基準色: " + firstColor);
    appendLog("📍 偏移特徵點: " + JSON.stringify(points));

    // 預先解析基準色
    var firstColorInt = colors.parseColor(firstColor);
    var firstR = (firstColorInt >> 16) & 0xFF;
    var firstG = (firstColorInt >> 8) & 0xFF;
    var firstB = firstColorInt & 0xFF;

    // 預先解析所有特徵點顏色
    var parsedPoints = [];
    for (var i = 0; i < points.length; i++) {
        var pColorInt = colors.parseColor(points[i][2]);
        parsedPoints.push({
            dx: points[i][0],
            dy: points[i][1],
            expectedHex: points[i][2],
            r: (pColorInt >> 16) & 0xFF,
            g: (pColorInt >> 8) & 0xFF,
            b: pColorInt & 0xFF
        });
    }

    var startX = searchRegion[0];
    var startY = searchRegion[1];
    var width = searchRegion[2];
    var height = searchRegion[3];

    // 保護邊界
    if (startX < 0) startX = 0;
    if (startY < 0) startY = 0;
    if (startX + width > screenWidth) width = screenWidth - startX;
    if (startY + height > screenHeight) height = screenHeight - startY;

    appendLog("🎯 執行測試：掃描畫面尋找所有符合特徵的座標...");

    var matches = [];
    var bestMatch = null;
    var minMaxDiff = 999;

    // 掃描區域
    for (var y = startY; y < startY + height; y++) {
        for (var x = startX; x < startX + width; x++) {
            var colorInt = images.pixel(screen, x, y);
            
            var r = (colorInt >> 16) & 0xFF;
            var g = (colorInt >> 8) & 0xFF;
            var b = colorInt & 0xFF;
            
            var baseDiff = Math.max(Math.abs(firstR - r), Math.abs(firstG - g), Math.abs(firstB - b));
            
            // 記錄最接近的點 (用於偵錯)
            var isPotentialBest = (baseDiff < 40);
            
            // 如果基準色符合 threshold，開始檢查特徵點
            if (baseDiff <= threshold || isPotentialBest) {
                var currentMaxDiff = baseDiff;
                var valid = (baseDiff <= threshold);
                var pointDiffs = [];
                
                for (var i = 0; i < parsedPoints.length; i++) {
                    var p = parsedPoints[i];
                    var px = x + p.dx;
                    var py = y + p.dy;
                    
                    if (px >= 0 && px < screenWidth && py >= 0 && py < screenHeight) {
                        var pColorInt = images.pixel(screen, px, py);
                        var pr = (pColorInt >> 16) & 0xFF;
                        var pg = (pColorInt >> 8) & 0xFF;
                        var pb = pColorInt & 0xFF;
                        
                        var pDiff = Math.max(Math.abs(p.r - pr), Math.abs(p.g - pg), Math.abs(p.b - pb));
                        
                        if (pDiff > currentMaxDiff) {
                            currentMaxDiff = pDiff;
                        }
                        
                        if (pDiff > threshold) {
                            valid = false;
                        }
                        
                        if (isPotentialBest) {
                            pointDiffs.push({
                                offset: [p.dx, p.dy],
                                expected: p.expectedHex,
                                actual: intToHex(pColorInt),
                                diff: pDiff
                            });
                        }
                    } else {
                        valid = false;
                        break;
                    }
                }
                
                // 找到符合的點
                if (valid) {
                    matches.push({
                        x: x,
                        y: y,
                        maxDiff: currentMaxDiff
                    });
                }
                
                // 更新最佳近似點 (用於當找不到時提供除錯資訊)
                if (isPotentialBest && currentMaxDiff < minMaxDiff) {
                    minMaxDiff = currentMaxDiff;
                    bestMatch = {
                        x: x,
                        y: y,
                        baseColor: intToHex(colorInt),
                        baseDiff: baseDiff,
                        pointDiffs: pointDiffs,
                        maxDiff: currentMaxDiff
                    };
                }
            }
        }
    }

    // --- 輸出結果 ---
    appendLog("================ 📊 測試結果 ================");

    if (matches.length > 0) {
        // 進行相鄰點排除 (分群)
        var minPtX = 0, maxPtX = 0, minPtY = 0, maxPtY = 0;
        for (var k = 0; k < points.length; k++) {
            var dx = points[k][0];
            var dy = points[k][1];
            if (dx < minPtX) minPtX = dx;
            if (dx > maxPtX) maxPtX = dx;
            if (dy < minPtY) minPtY = dy;
            if (dy > maxPtY) maxPtY = dy;
        }
        var featureDiagonal = Math.sqrt(Math.pow(maxPtX - minPtX, 2) + Math.pow(maxPtY - minPtY, 2));
        var minDistance = Math.max(20, Math.floor(featureDiagonal)); 
        
        var groupedMatches = [];
        for (var i = 0; i < matches.length; i++) {
            var m = matches[i];
            var isDuplicate = false;
            for (var j = 0; j < groupedMatches.length; j++) {
                var gm = groupedMatches[j];
                var dist = Math.sqrt(Math.pow(m.x - gm.x, 2) + Math.pow(m.y - gm.y, 2));
                if (dist < minDistance) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                groupedMatches.push(m);
            }
        }
        
        appendLog("✅ 成功偵測到特徵！畫面中共找到 " + groupedMatches.length + " 個獨立的特徵區塊：");
        var baseBoxW = maxPtX - minPtX;
        var baseBoxH = maxPtY - minPtY;

        for (var i = 0; i < groupedMatches.length; i++) {
            var sx = groupedMatches[i].x;
            var sy = groupedMatches[i].y;
            
            // 根據截圖座標與特徵範圍，計算實際外框 (加上 padding)
            var boxSx = sx + minPtX - 8;
            var boxSy = sy + minPtY - 8;
            var boxSw = baseBoxW + 16;
            var boxSh = baseBoxH + 16;
            
            // 轉換為設備實體座標
            var deviceRatioX = deviceWidth / screenWidth;
            var deviceRatioY = deviceHeight / screenHeight;
            
            var boxDx = Math.round(boxSx * deviceRatioX);
            var boxDy = Math.round(boxSy * deviceRatioY);
            var boxDw = Math.round(boxSw * deviceRatioX);
            var boxDh = Math.round(boxSh * deviceRatioY);
            
            // 保底最小尺寸
            if (boxDw < 20) boxDw = 20;
            if (boxDh < 20) boxDh = 20;

            var dx = Math.round(sx * deviceRatioX);
            var dy = Math.round(sy * deviceRatioY);
            appendLog("📌 區塊 " + (i+1) + " | 截圖座標: [" + sx + ", " + sy + "] | 設備座標: [" + dx + ", " + dy + "] | 框尺寸: " + boxDw + "x" + boxDh);
            
            // 繪製紅色懸浮框標記位置 (3秒後消失)
            (function(x, y, w, h) {
                var windowUI = floaty.rawWindow(
                    <frame bg="#00000000">
                        <view w="*" h="4px" bg="#FF0000" layout_gravity="top" />
                        <view w="*" h="4px" bg="#FF0000" layout_gravity="bottom" />
                        <view w="4px" h="*" bg="#FF0000" layout_gravity="left" />
                        <view w="4px" h="*" bg="#FF0000" layout_gravity="right" />
                    </frame>
                );
                windowUI.setSize(w, h);
                windowUI.setTouchable(false);
                windowUI.setPosition(x, y);
                setTimeout(function() {
                    windowUI.close();
                }, 3000);
            })(boxDx, boxDy, boxDw, boxDh);
        }
    } else {
        appendLog("❌ 未偵測到符合 threshold=" + threshold + " 的特徵點。");
        
        if (bestMatch) {
            appendLog("================ 🕵️ 色彩診斷報告 ================");
            appendLog("💡 最接近的基準點 | 截圖座標: [" + bestMatch.x + ", " + bestMatch.y + "]");
            appendLog("【基準點】預期: " + firstColor + " | 實際: " + bestMatch.baseColor + " | 色差: " + bestMatch.baseDiff);
            
            for (var i = 0; i < bestMatch.pointDiffs.length; i++) {
                var pd = bestMatch.pointDiffs[i];
                appendLog("【偏移點】[" + pd.offset[0] + ", " + pd.offset[1] + "] 預期: " + pd.expected + " | 實際: " + pd.actual + " | 色差: " + pd.diff);
            }
            appendLog("👉 最接近點的最大色差為 " + bestMatch.maxDiff);
        }
    }
}

appendLog("\n===== 🏁 所有特徵測試完畢 =====");
screen.recycle();
