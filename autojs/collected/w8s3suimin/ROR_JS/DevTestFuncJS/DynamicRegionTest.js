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
    {
        name: "系統",
        firstColor: "#DCF2FD",
        points: [
            [0, -12, "#F3F8FB"],
            [-13, 0, "#DCF2FD"],
            [0, 13, "#CCEEFF"],
            [13, 1, "#D9F1FE"],
            [7, 4, "#D3F0FE"],
            [7, -3, "#E3F4FC"]
        ],
        threshold: 15
    },
    {
        name: "設置",
        firstColor: "#E3F4FC",
        points: [
            [12, 6, "#D9F1FE"],
            [-10, 0, "#E3F4FC"],
            [0, -11, "#F4F8FA"],
            [18, 8, "#D5F0FE"]
        ],
        threshold: 15
    },
    {
        name: "活動",
        firstColor: "#E5F4FC",
        points: [
            [1, 4, "#DFF3FD"],
            [8, 2, "#E2F4FC"],
            [4, -5, "#EDF6FB"],
            [-4, -5, "#EDF6FB"],
            [-13, -2, "#E8F5FC"],
            [-12, 9, "#D8F1FE"],
            [-7, 15, "#D0EFFF"],
            [4, 8, "#D9F1FE"]
        ],
        threshold: 15
    },
    {
        name: "通行證",
        firstColor: "#E2F4FC",
        points: [
            [1, 14, "#CEEEFF"],
            [19, -1, "#E4F4FC"],
            [19, 14, "#CEEEFF"],
            [25, -1, "#E4F4FC"]
        ],
        threshold: 15
    },
    {
        name: "玩法",
        firstColor: "#E4F4FC",
        points: [
            [-13, -9, "#F2F8FA"],
            [-14, -2, "#E8F5FC"],
            [-14, 13, "#CFEFFF"],
            [-14, 6, "#D9F1FE"],
            [-10, 14, "#CEEEFF"],
            [1, 14, "#CEEEFF"],
            [4, 9, "#D4F0FE"],
            [4, 3, "#DFF3FD"],
            [-6, -9, "#F2F8FA"]
        ],
        threshold: 15
    },
    {
        name: "特惠",
        firstColor: "#E5F4FC",
        points: [
            [0, -12, "#F5F9FA"],
            [7, -1, "#E7F5FC"],
            [0, 4, "#DFF3FD"],
            [-1, 11, "#D3F0FE"],
            [2, 16, "#CEEEFF"],
            [15, 9, "#D7F1FE"]
        ],
        threshold: 15
    },
    {
        name: "交易所",
        firstColor: "#E6F5FC",
        points: [
            [-3, -9, "#F3F8FA"],
            [0, -12, "#F6F9FA"],
            [5, -9, "#F9FEFE"],
            [11, -4, "#ECF6FB"],
            [-10, -4, "#ECF6FB"],
            [-12, 14, "#D0EFFE"],
            [15, 14, "#D0EFFE"]
        ],
        threshold: 15
    }
];

// 定義 10 個可能出現按鈕的固定網格位置 (900x1600 空間座標)，向下保留備用坑位以防按鈕增加
var gridCentersDesign = [
    [42, 250], [42, 360], [42, 450], [42, 560], [42, 650],
    [150, 250], [150, 360], [150, 450], [150, 560], [150, 650]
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
    var threshold = target.threshold;

    appendLog("🎯 閥值 (threshold): " + threshold);
    appendLog("🎨 基準色: " + firstColor);
    
    // 預先解析基準色與特徵點顏色
    var firstColorInt = colors.parseColor(firstColor);
    var firstR = (firstColorInt >> 16) & 0xFF;
    var firstG = (firstColorInt >> 8) & 0xFF;
    var firstB = firstColorInt & 0xFF;

    var parsedPoints = [];
    for (var i = 0; i < points.length; i++) {
        var pColorInt = colors.parseColor(points[i][2]);
        parsedPoints.push({
            dx: points[i][0], dy: points[i][1], expectedHex: points[i][2],
            r: (pColorInt >> 16) & 0xFF, g: (pColorInt >> 8) & 0xFF, b: pColorInt & 0xFF
        });
    }

    var totalMatches = 0;
    
    // 針對 10 個網格逐一測試
    for (var gridIdx = 0; gridIdx < gridCentersDesign.length; gridIdx++) {
        var centerDesign = gridCentersDesign[gridIdx];
        var cx = Math.round(centerDesign[0] * (screenWidth / 900));
        var cy = Math.round(centerDesign[1] * (screenHeight / 1600));
        var rx = Math.max(0, cx - 27);
        var ry = Math.max(0, cy - 27);
        var searchRegion = [rx, ry, 55, 55];
        
        var startX = searchRegion[0];
        var startY = searchRegion[1];
        var width = searchRegion[2];
        var height = searchRegion[3];

        if (startX + width > screenWidth) width = screenWidth - startX;
        if (startY + height > screenHeight) height = screenHeight - startY;

        var zoneMatched = false;
        var minMaxDiff = 999;
        var bestMatchInZone = null;

        for (var y = startY; y < startY + height; y++) {
            for (var x = startX; x < startX + width; x++) {
                var colorInt = images.pixel(screen, x, y);
                var r = (colorInt >> 16) & 0xFF;
                var g = (colorInt >> 8) & 0xFF;
                var b = colorInt & 0xFF;
                var baseDiff = Math.max(Math.abs(firstR - r), Math.abs(firstG - g), Math.abs(firstB - b));
                
                var isPotentialBest = (baseDiff < 40);
                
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
                            
                            if (pDiff > currentMaxDiff) currentMaxDiff = pDiff;
                            if (pDiff > threshold) valid = false;
                            
                            if (isPotentialBest) {
                                pointDiffs.push({ offset: [p.dx, p.dy], expected: p.expectedHex, actual: intToHex(pColorInt), diff: pDiff });
                            }
                        } else {
                            valid = false;
                            break;
                        }
                    }
                    
                    if (valid) {
                        zoneMatched = true;
                        totalMatches++;
                        appendLog("✅ [網格 " + (gridIdx+1) + "] 偵測成功！位置: [" + centerDesign[0] + "," + centerDesign[1] + "] | 最大色差: " + currentMaxDiff);
                        break; // 只要在該網格內找到一個符合點就跳出，換下一個網格
                    }
                    
                    if (isPotentialBest && currentMaxDiff < minMaxDiff) {
                        minMaxDiff = currentMaxDiff;
                        bestMatchInZone = { baseDiff: baseDiff, maxDiff: currentMaxDiff, pointDiffs: pointDiffs };
                    }
                }
            }
            if (zoneMatched) break;
        }
        
        // 可選：若要在沒找到時印出該區塊的最接近色差，可將此段註解打開
        // if (!zoneMatched && bestMatchInZone) {
        //     appendLog("❌ [網格 " + (gridIdx+1) + "] 未找到。最接近點最大色差: " + bestMatchInZone.maxDiff);
        // }
    }
    
    appendLog("================ 📊 " + target.name + " 測試結果 ================");
    appendLog("總共在 " + totalMatches + " 個網格中偵測到該特徵。");
    if (totalMatches === 1) {
        appendLog("🌟 完美！該特徵沒有在其他網格發生誤判！");
    } else if (totalMatches > 1) {
        appendLog("⚠️ 警告！該特徵在多個網格中都被找到，發生了誤判！");
    } else {
        appendLog("❌ 失敗！所有的網格都找不到該特徵！");
    }
}

appendLog("\n===== 🏁 所有特徵測試完畢 =====");
screen.recycle();
