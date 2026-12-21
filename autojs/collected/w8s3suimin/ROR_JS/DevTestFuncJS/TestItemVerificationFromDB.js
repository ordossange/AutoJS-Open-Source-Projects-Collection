// ============================================================================
// [測試腳本] 全部物品特徵擷取與驗證 (基於裁切圖片原點)
// ============================================================================

// 1. 請求截圖權限
if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}
toastLog("截圖權限獲取成功，開始執行特徵辨識...");
sleep(500); 

// 2. 擷取畫面並縮放至基準空間 (506.25 x 900)
var originalImg = captureScreen();
var fx = 506.25 / originalImg.getWidth();
var fy = 900 / originalImg.getHeight();
var img = images.scale(originalImg, fx, fy);

// ============================================================================
// 階段一：精確定位畫面上的網格
// ============================================================================
var configPath = "/mnt/windows/BstSharedFolder/DebugImg/InterfaceConfigs.json";
if (!files.exists(configPath)) {
    toastLog("找不到介面配置檔: " + configPath);
    exit();
}
var uiConfigData = JSON.parse(files.read(configPath));
var panelMode = 3;   // 1: 交易所清單, 2: 出售中清單, 3: 交易所背包
var targetPanelName = (panelMode === 1) ? "ExchangeListPanel" : (panelMode === 2) ? "SellingPanel" : "ExchangeBackpackPanel";
var targetPanel = uiConfigData[targetPanelName];
if (!targetPanel) { console.error("找不到面板 [" + targetPanelName + "]"); exit(); }

// 背包有效區域 [x, y, width, height]
var panelRegion = [33, 558, 430, 275];
var minX = panelRegion[0], minY = panelRegion[1];
var maxX = panelRegion[0] + panelRegion[2], maxY = panelRegion[1] + panelRegion[3];

// 搜尋區域直接使用背包有效區域 (全背包掃描)
var searchRegions = [panelRegion];
var gridConfig = targetPanel.gridConfig;
var gridFeature = targetPanel.gridFeature;

var gColor = colors.parseColor(gridFeature.firstColor);
var gR = (gColor >> 16) & 0xFF, gG = (gColor >> 8) & 0xFF, gB = gColor & 0xFF;
var parsedGridPoints = [];
for (var i = 0; i < gridFeature.points.length; i++) {
    var pC = colors.parseColor(gridFeature.points[i][2]);
    parsedGridPoints.push({ dx: gridFeature.points[i][0], dy: gridFeature.points[i][1], r: (pC >> 16) & 0xFF, g: (pC >> 8) & 0xFF, b: pC & 0xFF });
}

function checkGridFeature(x, y) {
    var baseMatched = false;
    for (var by = -1; by <= 1; by++) {
        for (var bx = -1; bx <= 1; bx++) {
            var nx = x + bx, ny = y + by;
            if (nx >= 0 && nx < img.getWidth() && ny >= 0 && ny < img.getHeight()) {
                var c = images.pixel(img, nx, ny);
                var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
                if (Math.max(Math.abs(gR - pr), Math.abs(gG - pg), Math.abs(gB - pb)) <= 15) {
                    baseMatched = true; x = nx; y = ny; break;
                }
            }
        }
        if (baseMatched) break;
    }
    if (!baseMatched) return false;
    
    for (var i = 0; i < parsedGridPoints.length; i++) {
        var pt = parsedGridPoints[i];
        var px = x + pt.dx, py = y + pt.dy;
        if (px < 0 || px >= img.getWidth() || py < 0 || py >= img.getHeight()) return false;
        
        var allowedOx = [-1, 0, 1], allowedOy = [-1, 0, 1];
        if (pt.dx === 0 || pt.dx === 68) allowedOy = [0]; 
        if (pt.dy === -34 || pt.dy === 34) allowedOx = [0]; 
        
        var pointMatched = false;
        for (var oyIdx = 0; oyIdx < allowedOy.length; oyIdx++) {
            for (var oxIdx = 0; oxIdx < allowedOx.length; oxIdx++) {
                var ox = allowedOx[oxIdx], oy = allowedOy[oyIdx];
                var nx = px + ox, ny = py + oy;
                if (nx >= 0 && nx < img.getWidth() && ny >= 0 && ny < img.getHeight()) {
                    var ptColor = images.pixel(img, nx, ny);
                    var ptR = (ptColor >> 16) & 0xFF, ptG = (ptColor >> 8) & 0xFF, ptB = ptColor & 0xFF;
                    if (Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB)) <= 15) { pointMatched = true; break; }
                }
            }
            if (pointMatched) break;
        }
        if (!pointMatched) return false;
    }
    return true;
}

var firstMatch = null;
for (var r = 0; r < searchRegions.length; r++) {
    var reg = searchRegions[r];
    var startX = Math.max(0, reg[0]), startY = Math.max(0, reg[1]);
    var width = Math.min(img.getWidth() - startX, reg[2]), height = Math.min(img.getHeight() - startY, reg[3]);
    for (var y = startY; y < startY + height; y++) {
        for (var x = startX; x < startX + width; x++) {
            if (checkGridFeature(x, y)) {
                var validPoints = [];
                for (var by = y; by <= y + 3; by++) {
                    for (var bx = x; bx <= x + 3; bx++) {
                        if (checkGridFeature(bx, by)) validPoints.push({x: bx, y: by});
                    }
                }
                var sumX = 0, sumY = 0;
                for (var k = 0; k < validPoints.length; k++) { sumX += validPoints[k].x; sumY += validPoints[k].y; }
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

if (!firstMatch) {
    console.error("無法在畫面中找到任何物品網格特徵點！");
    originalImg.recycle(); img.recycle();
    exit();
}

// ============================================================================
// 邊界限制與智慧網格推算 (支援 10 格或 15 格)
// ============================================================================
// 1. 智慧反推 X 軸基準點 (固定 5 欄)
var originX = firstMatch.x;
var detectedCol = 0;
for (var testC = 0; testC < gridConfig.columns; testC++) {
    var candidateX = firstMatch.x - testC * gridConfig.spacingX;
    var leftEdge = candidateX + gridFeature.clipOffsetX;
    var rightEdge = candidateX + (gridConfig.columns - 1) * gridConfig.spacingX + gridFeature.clipOffsetX + 68;

    // 檢查 5 欄是否完整落入 panelRegion X 範圍內
    if (leftEdge >= minX && rightEdge <= maxX) {
        originX = candidateX;
        detectedCol = testC;
        break;
    }
}

// 2. 智慧反推 Y 軸完整行 (向上推到頂，向下收集完整行)
var topRowY = firstMatch.y;
while (topRowY - gridConfig.spacingY + gridFeature.clipOffsetY >= minY) {
    topRowY -= gridConfig.spacingY;
}

var validRows = [];
var currRowY = topRowY;
var rIndex = 0;
while (currRowY + gridFeature.clipOffsetY + 68 <= maxY) {
    validRows.push({ y: currRowY, row: rIndex });
    currRowY += gridConfig.spacingY;
    rIndex++;
}

if (detectedCol > 0) {
    console.log("🔍 偵測特徵點位於第 " + (detectedCol + 1) + " 欄，已智慧校正 X 基準點 => x=" + originX);
}
console.log("網格分析完成：偵測到 " + validRows.length + " 排完整網格 (共 " + (validRows.length * gridConfig.columns) + " 格物品)");

var matches = [];
for (var r = 0; r < validRows.length; r++) {
    for (var c = 0; c < gridConfig.columns; c++) {
        var ex = originX + c * gridConfig.spacingX;
        var ey = validRows[r].y;
        matches.push({ x: ex, y: ey, row: validRows[r].row, col: c });
    }
}
console.log("網格定位完畢，畫面共有 " + matches.length + " 格物品。");

// ============================================================================
// 階段二：讀取資料庫特徵進行驗證
// ============================================================================
var dbPath = "/mnt/windows/BstSharedFolder/DebugImg/item.json";
if (!files.exists(dbPath)) { console.error("找不到 item.json"); exit(); }
var db = JSON.parse(files.read(dbPath));

var rarityFeatures = [];
if (db.ui_features && db.ui_features.rarity_features) {
    for (var key in db.ui_features.rarity_features) rarityFeatures.push(db.ui_features.rarity_features[key]);
}

var specificItemFeatures = [];
var seenItemFaces = {};
if (db.items) {
    for (var k in db.items) {
        var item = db.items[k];
        if (item.features && item.features.item_icon && item.features.item_icon.length > 0) {
            var baseName = item.name_zh || item.name;
            if (item.main_category === "card") {
                baseName = baseName.replace(/・[日月]/, "");
            }
            if (seenItemFaces[baseName]) continue;
            seenItemFaces[baseName] = true;

            var iconPoints = item.features.item_icon;
            var basePoint = iconPoints[0];
            var mappedFeat = {
                name: baseName,
                baseX: basePoint.x, baseY: basePoint.y,
                firstColor: basePoint.color,
                points: [],
                dbItemRef: item
            };
            for (var p = 1; p < iconPoints.length; p++) {
                mappedFeat.points.push([
                    iconPoints[p].x - basePoint.x, iconPoints[p].y - basePoint.y, iconPoints[p].color
                ]);
            }
            specificItemFeatures.push(mappedFeat);
        }
    }
}

function parseFeatureList(list) {
    for (var i = 0; i < list.length; i++) {
        var f = list[i];
        if (!f) continue;
        var fc = colors.parseColor(f.firstColor);
        f.r = (fc >> 16) & 0xFF; f.g = (fc >> 8) & 0xFF; f.b = fc & 0xFF;
        f.parsedPoints = [];
        for (var j = 0; j < f.points.length; j++) {
            var pc = colors.parseColor(f.points[j][2]);
            f.parsedPoints.push({
                dx: f.points[j][0], dy: f.points[j][1],
                r: (pc >> 16) & 0xFF, g: (pc >> 8) & 0xFF, b: pc & 0xFF
            });
        }
    }
}
parseFeatureList(rarityFeatures);
parseFeatureList(specificItemFeatures);

// --- 預先快取 Base64 模板圖片 (避免在每格迴圈內即時 decode 造成 OOM) ---
var cachedBase64Templates = [];
if (db.items) {
    for (var k in db.items) {
        var itm = db.items[k];
        if (itm.features && itm.features.base64_str) {
            try {
                var tmplImg = images.fromBase64(itm.features.base64_str);
                if (tmplImg) {
                    cachedBase64Templates.push({
                        name: itm.name_zh || itm.name,
                        main_category: itm.main_category,
                        rarity: itm.features.rarity || "",
                        img: tmplImg
                    });
                }
            } catch(e) {}
        }
    }
}
console.log("預先載入 Base64 模板快取: " + cachedBase64Templates.length + " 張");

function cleanupAllResources() {
    for (var i = 0; i < cachedBase64Templates.length; i++) {
        try {
            if (cachedBase64Templates[i].img && !cachedBase64Templates[i].img.isRecycled()) {
                cachedBase64Templates[i].img.recycle();
            }
        } catch(e) {}
    }
    cachedBase64Templates = [];
    if (img && !img.isRecycled()) img.recycle();
    if (originalImg && !originalImg.isRecycled()) originalImg.recycle();
}

var cardOutlineFeature = {
    name: "卡片輪廓",
    baseX: 50, baseY: 38,
    r: parseInt("9A", 16), g: parseInt("7E", 16), b: parseInt("71", 16),
    parsedPoints: [
        { dx: -37, dy: -2, r: parseInt("AD", 16), g: parseInt("8C", 16), b: parseInt("7D", 16) },
        { dx: -8, dy: -30, r: parseInt("C3", 16), g: parseInt("98", 16), b: parseInt("8B", 16) }
    ]
};
function findFeatureInClip(clipImg, featObj, threshold, driftX, driftY) {
    threshold = threshold || 15;
    driftX = (driftX !== undefined) ? driftX : 1;
    driftY = (driftY !== undefined) ? driftY : 0;
    var w = clipImg.getWidth();
    var h = clipImg.getHeight();
    
    var cx = featObj.baseX, cy = featObj.baseY;
    var bestSuccess = null;
    
    for (var baseOy = -driftY; baseOy <= driftY; baseOy++) {
        for (var baseOx = -driftX; baseOx <= driftX; baseOx++) {
            var x = cx + baseOx, y = cy + baseOy;
            if (x < 0 || x >= w || y < 0 || y >= h) continue;
            var c = images.pixel(clipImg, x, y);
            var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
            var baseDist = Math.max(Math.abs(featObj.r - pr), Math.abs(featObj.g - pg), Math.abs(featObj.b - pb));
            if (baseDist > threshold) continue;
            
            var maxDistForThisShift = baseDist;
            var allPointsMatched = true;
            
            for (var i = 0; i < featObj.parsedPoints.length; i++) {
                var pt = featObj.parsedPoints[i];
                var px = x + pt.dx, py = y + pt.dy;
                if (px < 0 || px >= w || py < 0 || py >= h) { allPointsMatched = false; break; }
                
                var pMatch = false;
                var bestPointDist = 999;
                
                for (var oy = -1; oy <= 1; oy++) {
                    for (var ox = -1; ox <= 1; ox++) {
                        var nx = px + ox, ny = py + oy;
                        if (nx >= 0 && nx < w && ny >= 0 && ny < h) {
                            var ptC = images.pixel(clipImg, nx, ny);
                            var ptR = (ptC >> 16) & 0xFF, ptG = (ptC >> 8) & 0xFF, ptB = ptC & 0xFF;
                            var pDist = Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB));
                            if (pDist < bestPointDist) bestPointDist = pDist;
                            if (pDist <= threshold) pMatch = true;
                        }
                    }
                }
                if (bestPointDist > maxDistForThisShift) maxDistForThisShift = bestPointDist;
                if (!pMatch) { allPointsMatched = false; break; }
            }
            if (allPointsMatched) {
                if (!bestSuccess || maxDistForThisShift < bestSuccess.maxDist) {
                    bestSuccess = { match: true, x: x, y: y, maxDist: maxDistForThisShift };
                }
            }
        }
    }
    return bestSuccess || { match: false };
}

var resultCounts = { rarity: {} };
for (var i = 0; i < matches.length; i++) {
    var p = matches[i];
    var left = p.x + gridFeature.clipOffsetX;
    var top = p.y + gridFeature.clipOffsetY;
    if (left < 0) left = 0; if (top < 0) top = 0;
    var right = left + 68; var bottom = top + 68;
    if (right > img.getWidth()) right = img.getWidth();
    if (bottom > img.getHeight()) bottom = img.getHeight();
    
    var clipImg = images.clip(img, left, top, right - left, bottom - top);
    var idxStr = (i + 1 < 10) ? " " + (i + 1) : (i + 1);

    // --- 檢查是否為純白空白格 (直接跳過後續比對) ---
    var cw = clipImg.getWidth(), ch = clipImg.getHeight();
    var samplePoints = [
        [Math.floor(cw / 2), Math.floor(ch / 2)],
        [Math.floor(cw / 3), Math.floor(ch / 2)],
        [Math.floor(cw * 2 / 3), Math.floor(ch / 2)],
        [Math.floor(cw / 2), Math.floor(ch / 3)],
        [Math.floor(cw / 2), Math.floor(ch * 2 / 3)]
    ];
    var isPureWhite = true;
    for (var sp = 0; sp < samplePoints.length; sp++) {
        var spColor = images.pixel(clipImg, samplePoints[sp][0], samplePoints[sp][1]);
        var spr = (spColor >> 16) & 0xFF, spg = (spColor >> 8) & 0xFF, spb = spColor & 0xFF;
        if (spr < 240 || spg < 240 || spb < 240) {
            isPureWhite = false;
            break;
        }
    }
    if (isPureWhite) {
        console.log("第 " + idxStr + " 格 => [空白格]");
        clipImg.recycle();
        continue;
    }

    var isCardRes = findFeatureInClip(clipImg, cardOutlineFeature, 30, 2, 2).match;

    var itemRarityName = "未知";
    for (var f = 0; f < rarityFeatures.length; f++) {
        var res = findFeatureInClip(clipImg, rarityFeatures[f], 25, 1, 1);
        if (res.match) { itemRarityName = rarityFeatures[f].name; break; }
    }
    
    var baseIdentityName = "未知物品";
    var bestMaxDist = 999;
    var bestMatchFeat = null;
    
    for (var f = 0; f < specificItemFeatures.length; f++) {
        var candFeat = specificItemFeatures[f];
        
        var candIsCard = candFeat.dbItemRef.main_category === "card";
        if (candIsCard !== isCardRes) continue;
        
        var dbRarity = candFeat.dbItemRef.features.rarity;
        
        if (itemRarityName !== "未知" && dbRarity) {
            var expectedDbRarity = "Rarity_" + itemRarityName.replace("稀有度", "");
            if (dbRarity !== expectedDbRarity) {
                continue;
            }
        }
        
        var matchRes = findFeatureInClip(clipImg, candFeat, 30, 2, 2);
        if (matchRes.match) {
            if (matchRes.maxDist < bestMaxDist) {
                bestMaxDist = matchRes.maxDist;
                baseIdentityName = candFeat.name;
                bestMatchFeat = candFeat;
            }
        }
    }
    
    // Base64 模板比對 (使用預先快取的模板)
    if (baseIdentityName === "未知物品") {
        var highestSim = 0;
        var bestMatchName = "未知物品";
        
        for (var t = 0; t < cachedBase64Templates.length; t++) {
            var cand = cachedBase64Templates[t];
            var candIsCard = cand.main_category === "card";
            if (candIsCard !== isCardRes) continue;
            
            if (itemRarityName !== "未知" && cand.rarity) {
                var expectedDbRarity = "Rarity_" + itemRarityName.replace("稀有度", "");
                if (cand.rarity !== expectedDbRarity) {
                    continue;
                }
            }
            
            try {
                var tmplRes = images.matchTemplate(clipImg, cand.img, { threshold: 0.6, max: 1, region: [19, 12, 29, 37] });
                var bm = (tmplRes && tmplRes.matches && tmplRes.matches.length > 0) ? tmplRes.matches[0] : null;
                if (bm && bm.similarity > highestSim) {
                    highestSim = bm.similarity;
                    bestMatchName = cand.name;
                }
            } catch(e) {}
        }
        if (highestSim >= 0.7) {
            baseIdentityName = bestMatchName;
            if (baseIdentityName.match(/・[日月]/)) baseIdentityName = baseIdentityName.replace(/・[日月]/, "");
        }
    }
    
    var finalItemName = baseIdentityName;
    var printRarity = itemRarityName.replace("稀有度", "");
    
    console.log("第 " + idxStr + " 格 => " + "物品名稱: " + finalItemName + " | 稀有度: " + printRarity);
    
    if (!resultCounts.rarity[itemRarityName]) resultCounts.rarity[itemRarityName] = 0;
    resultCounts.rarity[itemRarityName]++;
    
    clipImg.recycle();
}

console.log("========== 最終統計 ==========");
function formatStat(obj) {
    var arr = [];
    for (var key in obj) arr.push(key + ": " + obj[key] + "個");
    return arr.join(" / ");
}
console.log("[稀有度] " + formatStat(resultCounts.rarity));
console.log("------------------------------");

// --- 視覺化驗證 (超輕量透明 HUD 模式，0 卡頓、0 垃圾物件) ---
var restoreFx = originalImg.getWidth() / 506.25;
var restoreFy = originalImg.getHeight() / 900;

// 預先計算好螢幕物理座標 (避免在 60FPS draw 迴圈內重複運算與 new 物件)
var drawMinX = minX * restoreFx;
var drawMinY = minY * restoreFy;
var drawMaxX = maxX * restoreFx;
var drawMaxY = maxY * restoreFy;

var precomputedBoxes = [];
for (var i = 0; i < matches.length; i++) {
    var p = matches[i];
    var left = p.x + gridFeature.clipOffsetX;
    var top = p.y + gridFeature.clipOffsetY;
    precomputedBoxes.push({
        l: left * restoreFx,
        t: top * restoreFy,
        r: (left + 68) * restoreFx,
        b: (top + 68) * restoreFy,
        idx: (i + 1)
    });
}

// 辨識完畢，立即提前釋放截圖圖片佔用的記憶體
if (img && !img.isRecycled()) img.recycle();
if (originalImg && !originalImg.isRecycled()) originalImg.recycle();

var regionPaint = new Paint();
regionPaint.setColor(colors.parseColor("#00FF00"));
regionPaint.setStrokeWidth(4);
regionPaint.setStyle(Paint.Style.STROKE);

var gridPaint = new Paint();
gridPaint.setColor(colors.parseColor("#FF0000"));
gridPaint.setStrokeWidth(4);
gridPaint.setStyle(Paint.Style.STROKE);

var textPaint = new Paint();
textPaint.setColor(colors.parseColor("#FFFF00"));
textPaint.setTextSize(26);
textPaint.setStyle(Paint.Style.FILL);
textPaint.setFakeBoldText(true);

var window = floaty.rawWindow(<canvas id="board" w="*" h="*" />);
window.setSize(device.width, device.height);
window.setTouchable(true);

var isClosed = false;
function closeWindow() {
    if (isClosed) return;
    isClosed = true;
    try { window.close(); } catch(e) {}
    cleanupAllResources();
    exit();
}

window.board.on("click", function(){
    toastLog("關閉測試視窗");
    closeWindow();
});

window.board.on("draw", function(canvas) {
    try {
        if (isClosed) return;
        // 清空為透明背景 (直接將框線疊加於遊戲畫面上，不重複繪製全螢幕 Bitmap)
        canvas.drawColor(0, android.graphics.PorterDuff.Mode.CLEAR);

        // 1. 繪製背包限制邊界外框 (綠色)
        canvas.drawRect(drawMinX, drawMinY, drawMaxX, drawMaxY, regionPaint);

        // 2. 繪製推算出的物品格子 (紅色) 與編號 (黃色)
        for (var i = 0; i < precomputedBoxes.length; i++) {
            var b = precomputedBoxes[i];
            canvas.drawRect(b.l, b.t, b.r, b.b, gridPaint);
            canvas.drawText("" + b.idx, b.l + 8, b.t + 30, textPaint);
        }
    } catch(e) {}
});

setTimeout(function(){
    closeWindow();
}, 4000);
