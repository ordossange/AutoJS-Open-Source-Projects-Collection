// ============================================================================
// [測試腳本] 物品特徵擷取 (不包含卡片專屬的名稱與特徵分析)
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
var gridFirstColor = "#B5B5B5";
var gridPoints = [
    [68, 2, "#B3B3B3"], [24, -34, "#B8B8B8"], [24, 34, "#B4B4B4"],
    [0, -20, "#B4B4B4"], [68, 20, "#B0B0B0"], [44, -34, "#B8B8B8"],
    [45, 34, "#B4B4B4"], [0, 18, "#B4B4B4"], [68, -15, "#B5B5B5"]
];

var gColor = colors.parseColor(gridFirstColor);
var gR = (gColor >> 16) & 0xFF, gG = (gColor >> 8) & 0xFF, gB = gColor & 0xFF;
var parsedGridPoints = [];
for (var i = 0; i < gridPoints.length; i++) {
    var pC = colors.parseColor(gridPoints[i][2]);
    parsedGridPoints.push({
        dx: gridPoints[i][0], dy: gridPoints[i][1],
        r: (pC >> 16) & 0xFF, g: (pC >> 8) & 0xFF, b: pC & 0xFF
    });
}

function getExactHash(img) {
    var w = img.getWidth();
    var h = img.getHeight();
    var len = w * h;
    var brights = new Array(len);
    var totalBright = 0;
    var i = 0;
    
    for (var y = 0; y < h; y++) {
        for (var x = 0; x < w; x++) {
            var c = images.pixel(img, x, y);
            var r = (c >> 16) & 0xFF;
            var g = (c >> 8) & 0xFF;
            var b = c & 0xFF;
            var bright = (r * 299 + g * 587 + b * 114) / 1000;
            brights[i++] = bright;
            totalBright += bright;
        }
    }
    
    var avgBright = totalBright / len;
    var hash = "";
    for (var j = 0; j < len; j++) {
        hash += (brights[j] >= avgBright) ? "1" : "0";
    }
    return hash;
}

function getDHash(img) {
    var w = img.getWidth();
    var h = img.getHeight();
    var hash = "";
    for (var y = 0; y < h; y++) {
        for (var x = 0; x < w - 1; x++) {
            var c1 = images.pixel(img, x, y);
            var c2 = images.pixel(img, x + 1, y);
            var b1 = (((c1 >> 16) & 0xFF) * 299 + ((c1 >> 8) & 0xFF) * 587 + (c1 & 0xFF) * 114);
            var b2 = (((c2 >> 16) & 0xFF) * 299 + ((c2 >> 8) & 0xFF) * 587 + (c2 & 0xFF) * 114);
            hash += (b1 >= b2) ? "1" : "0";
        }
    }
    return hash;
}

function checkGridFeature(x, y) {
    if (x < 0 || x >= img.getWidth() || y < 0 || y >= img.getHeight()) return false;
    var c = images.pixel(img, x, y);
    var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
    if (Math.max(Math.abs(gR - pr), Math.abs(gG - pg), Math.abs(gB - pb)) > 15) return false;
    
    for (var i = 0; i < parsedGridPoints.length; i++) {
        var pt = parsedGridPoints[i];
        var px = x + pt.dx, py = y + pt.dy;
        if (px < 0 || px >= img.getWidth() || py < 0 || py >= img.getHeight()) return false;
        
        var allowedOx = [-1, 0, 1];
        var allowedOy = [-1, 0, 1];
        if (pt.dx === 0 || pt.dx === 68) allowedOy = [0]; 
        if (pt.dy === -34 || pt.dy === 34) allowedOx = [0]; 
        
        var pointMatched = false;
        for (var oyIdx = 0; oyIdx < allowedOy.length; oyIdx++) {
            for (var oxIdx = 0; oxIdx < allowedOx.length; oxIdx++) {
                var ox = allowedOx[oxIdx];
                var oy = allowedOy[oyIdx];
                var nx = px + ox, ny = py + oy;
                if (nx >= 0 && nx < img.getWidth() && ny >= 0 && ny < img.getHeight()) {
                    var ptColor = images.pixel(img, nx, ny);
                    var ptR = (ptColor >> 16) & 0xFF, ptG = (ptColor >> 8) & 0xFF, ptB = ptColor & 0xFF;
                    if (Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB)) <= 15) {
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

var configPath = "/mnt/windows/BstSharedFolder/DebugImg/InterfaceConfigs.json";
if (!files.exists(configPath)) {
    toastLog("找不到介面配置檔: " + configPath);
    exit();
}
var uiConfigData = JSON.parse(files.read(configPath));
var targetPanel = uiConfigData["ExchangeListPanel"];
var searchRegions = targetPanel.searchRegions;
var gridConfig = targetPanel.gridConfig;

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
    var theoreticalGrids = [];
    var bottomLimit = searchRegions[0][1] + searchRegions[0][3]; 
    for (var row = 0; row < gridConfig.rows; row++) {
        for (var col = 0; col < gridConfig.columns; col++) {
            var gX = firstMatch.x + col * gridConfig.spacingX;
            var gY = firstMatch.y + row * gridConfig.spacingY;
            if (gY + 34 <= bottomLimit) {
                theoreticalGrids.push({x: gX, y: gY});
            }
        }
    }
    var totalItems = 0;
    for (var i = theoreticalGrids.length - 1; i >= 0; i--) {
        if (checkGridFeature(theoreticalGrids[i].x, theoreticalGrids[i].y)) {
            totalItems = i + 1;
            break;
        }
    }
    for (var i = 0; i < totalItems; i++) {
        matches.push(theoreticalGrids[i]);
    }
} else {
    console.warn("未能找到任何網格！");
    originalImg.recycle();
    img.recycle();
    exit();
}
console.log("網格定位完畢，畫面共有 " + matches.length + " 格物品。");

// ============================================================================
// 階段二：擷取各網格內部特徵
// ============================================================================

// 初始化 OCR 引擎 (用於抓取物品中文名稱)
var ocrFn = null;
if (typeof ocr !== "undefined" && ocr.detect) {
    ocrFn = function(img) {
        try {
            var res = ocr.detect(img);
            if (!res) return "";
            if (typeof res === "string") return res;
            if (Array.isArray(res)) return res.map(function(item) { return item.text || item.label || item.words || ""; }).join("");
            if (res.toArray) return res.toArray().map(function(item) { return item.text || String(item); }).join("");
        } catch (e) {}
        return "";
    };
} else {
    console.warn("⚠️ 找不到 ocr.detect，將使用內建引擎測試...");
    ocrFn = function(img) {
        if (typeof $gmlkit !== "undefined") return $gmlkit.ocr(img, "zh");
        if (typeof gmlkit !== "undefined") return gmlkit.ocr(img, "zh");
        if (typeof ocr !== "undefined" && ocr.recognizeText) return ocr.recognizeText(img);
        return "";
    }
}

// 讀取資料庫檔案 (item.json) 以獲取物品稀有度特徵
var dbPath = "/mnt/windows/BstSharedFolder/DebugImg/item.json";
var itemRarityFeatures = [];
if (files.exists(dbPath)) {
    var db = JSON.parse(files.read(dbPath));
    if (db.ui_features && db.ui_features.rarity_features) {
        for (var key in db.ui_features.rarity_features) {
            itemRarityFeatures.push(db.ui_features.rarity_features[key]);
        }
    }
}

// 解析特徵資料的輔助函式
function parseFeatureList(list) {
    for (var f = 0; f < list.length; f++) {
        var feat = list[f];
        var cInt = colors.parseColor(feat.firstColor);
        feat.r = (cInt >> 16) & 0xFF; feat.g = (cInt >> 8) & 0xFF; feat.b = cInt & 0xFF;
        feat.parsedPoints = [];
        for (var p = 0; p < feat.points.length; p++) {
            var pCInt = colors.parseColor(feat.points[p][2]);
            feat.parsedPoints.push({
                dx: feat.points[p][0], dy: feat.points[p][1],
                r: (pCInt >> 16) & 0xFF, g: (pCInt >> 8) & 0xFF, b: pCInt & 0xFF
            });
        }
    }
}
parseFeatureList(itemRarityFeatures);

function findFeatureInClip(clipImg, featObj, threshold, driftX, driftY) {
    threshold = threshold || 15;
    driftX = (driftX !== undefined) ? driftX : 1;
    driftY = (driftY !== undefined) ? driftY : 0;
    
    var w = clipImg.getWidth();
    var h = clipImg.getHeight();
    
    if (featObj.baseX !== undefined && featObj.baseY !== undefined) {
        var cx = featObj.baseX;
        var cy = featObj.baseY;
        
        for (var baseOy = -driftY; baseOy <= driftY; baseOy++) {
            for (var baseOx = -driftX; baseOx <= driftX; baseOx++) {
                var x = cx + baseOx;
                var y = cy + baseOy;
                if (x < 0 || x >= w || y < 0 || y >= h) continue;
                
                var c = images.pixel(clipImg, x, y);
                var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
                var baseDist = Math.max(Math.abs(featObj.r - pr), Math.abs(featObj.g - pg), Math.abs(featObj.b - pb));
                
                if (baseDist > threshold) continue;
                
                var allPointsMatched = true;
                for (var i = 0; i < featObj.parsedPoints.length; i++) {
                    var pt = featObj.parsedPoints[i];
                    var px = x + pt.dx;
                    var py = y + pt.dy;
                    if (px < 0 || px >= w || py < 0 || py >= h) {
                        allPointsMatched = false; break;
                    }
                    
                    var pMatch = false;
                    for (var oy = -1; oy <= 1; oy++) {
                        for (var ox = -1; ox <= 1; ox++) {
                            var nx = px + ox, ny = py + oy;
                            if (nx >= 0 && nx < w && ny >= 0 && ny < h) {
                                var ptC = images.pixel(clipImg, nx, ny);
                                var ptR = (ptC >> 16) & 0xFF, ptG = (ptC >> 8) & 0xFF, ptB = ptC & 0xFF;
                                if (Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB)) <= threshold) {
                                    pMatch = true; break;
                                }
                            }
                        }
                    }
                    if (!pMatch) {
                        allPointsMatched = false; break;
                    }
                }
                if (allPointsMatched) return { match: true, x: x, y: y };
            }
        }
    }
    return { match: false };
}

var featureDir = "/mnt/windows/BstSharedFolder/DebugImg/FeatureExtraction/";
var iconDir = featureDir + "ItemIcons/";
files.ensureDir(iconDir);

var d = new Date();
var timestamp = d.getFullYear() + ("0"+(d.getMonth()+1)).slice(-2) + ("0"+d.getDate()).slice(-2) + "_" + 
                ("0"+d.getHours()).slice(-2) + ("0"+d.getMinutes()).slice(-2) + ("0"+d.getSeconds()).slice(-2);

var autoFeaturesPath = featureDir + "Auto_Generated_Item_Features.json";
var existingFeatures = [];
if (files.exists(autoFeaturesPath)) {
    try {
        existingFeatures = JSON.parse(files.read(autoFeaturesPath));
    } catch(e) {
        console.error("讀取特徵檔失敗，將建立新的: " + e);
    }
}
var currentCount = existingFeatures.length;
var newlyExtractedCount = 0;

for (var i = 0; i < matches.length; i++) {
    var p = matches[i];
    var left = p.x;
    var top = p.y - 34;
    
    var clipImg = images.clip(img, left, top, 68, 68);
    
    // 判斷物品稀有度
    var itemRarityName = "未知";
    for (var f = 0; f < itemRarityFeatures.length; f++) {
        var res = findFeatureInClip(clipImg, itemRarityFeatures[f], 25, 1, 1);
        if (res.match) {
            itemRarityName = itemRarityFeatures[f].name; break;
        }
    }
    
    var hashClip = images.clip(clipImg, 23, 22, 22, 20);
    var exactHashStr = getExactHash(hashClip);
    var dHashStr = getDHash(hashClip);
    
    // 擷取中文名稱 (73, -11, 116, 51)
    var nameClipX = Math.max(0, left + 73);
    var nameClipY = Math.max(0, top - 11);
    var nameClipW = Math.min(img.getWidth() - nameClipX, 116);
    var nameClipH = Math.min(img.getHeight() - nameClipY, 51);
    var nameClipImg = images.clip(img, nameClipX, nameClipY, nameClipW, nameClipH);
    var ocrRawName = ocrFn(nameClipImg);
    nameClipImg.recycle();
    var zhName = (ocrRawName || "").replace(/\s+/g, "").replace(/[\\/:*?"<>|]/g, "").trim();
    if (!zhName) zhName = "未知物品";
    
    var pngBytes = images.toBytes(hashClip, "png", 100);
    hashClip.recycle(); 
    
    importClass(android.util.Base64);
    var base64Str = Base64.encodeToString(pngBytes, Base64.NO_WRAP);
    
    var currentItemIdx = currentCount + newlyExtractedCount + 1;
    var finalItemName = "AutoItem_" + currentItemIdx;

    var idBaseX = 31, idBaseY = 37;
    var idPoints = [
        {x: 27, y: 19},
        {x: 16, y: 49},
        {x: 39, y: 46},
        {x: 46, y: 35}
    ];
    
    // 註解：原先會自動抓取建議的稀有度特徵，但使用者表示只需要分析結果 "rarity": "Rarity_X" 即可，因此移除該物件的產生。
    
    var cBase = images.pixel(clipImg, idBaseX, idBaseY);
    var baseR = (cBase >> 16) & 0xFF, baseG = (cBase >> 8) & 0xFF, baseB = cBase & 0xFF;
    var hexBase = "#" + (1 << 24 | baseR << 16 | baseG << 8 | baseB).toString(16).substring(1).toUpperCase();
    
    var idObj = {
        id: currentItemIdx,
        name: finalItemName,
        zh_name: zhName,
        rarity: itemRarityName !== "未知" ? ("Rarity_" + itemRarityName.replace("稀有度", "")) : undefined,
        exact_hash: exactHashStr,
        d_hash: dHashStr,
        base64_str: base64Str,
        slot_index: (i + 1),
        source_image: "full_item_screenshot_" + timestamp + ".png",
        item_icon: [
            { x: idBaseX, y: idBaseY, color: hexBase }
        ]
    };
    
    for (var k = 0; k < idPoints.length; k++) {
        var dx = idPoints[k].x;
        var dy = idPoints[k].y;
        var cP = images.pixel(clipImg, dx, dy);
        var pr = (cP >> 16) & 0xFF, pg = (cP >> 8) & 0xFF, pb = cP & 0xFF;
        var hexP = "#" + (1 << 24 | pr << 16 | pg << 8 | pb).toString(16).substring(1).toUpperCase();
        
        idObj.item_icon.push({ x: dx, y: dy, color: hexP });
    }
    
    existingFeatures.push(idObj);
    newlyExtractedCount++;
    
    console.log("第 " + (i + 1) + " 格 => 已擷取特徵 (稀有度: " + itemRarityName + ", 中文名稱: " + zhName + ")");
    
    var safeFileName = zhName + "_" + finalItemName;
    var iconPath = iconDir + currentItemIdx + "_" + safeFileName + ".png";
    images.save(clipImg, iconPath, "png", 100);
    
    clipImg.recycle();
}

var fullScreenshotPath = featureDir + "full_item_screenshot_" + timestamp + ".png";
images.save(originalImg, fullScreenshotPath);

var jsonString = JSON.stringify(existingFeatures, null, 2);
jsonString = jsonString.replace(/\{\s*"x":\s*(-?\d+),\s*"y":\s*(-?\d+),\s*"color":\s*("[^"]+")\s*\}/g, '{ "x": $1, "y": $2, "color": $3 }');
files.write(autoFeaturesPath, jsonString);
console.log("已將 " + newlyExtractedCount + " 筆新特徵插入至: " + autoFeaturesPath);

toastLog("特徵解析測試結束，開始繪製紅框...");

var window = floaty.rawWindow(
    <canvas id="board" w="*" h="*" />
);
window.setSize(device.width, device.height);
window.setTouchable(true);

window.board.on("click", function(){
    toastLog("關閉測試視窗");
    window.close();
    originalImg.recycle();
    img.recycle();
    exit();
});

window.board.on("draw", function(canvas) {
    try {
        if (originalImg.isRecycled()) return;
        
        canvas.drawBitmap(originalImg.getBitmap(), 0, 0, null);
        
        var restoreFx = originalImg.getWidth() / 506.25;
        var restoreFy = originalImg.getHeight() / 900;
        
        var paint = new Paint();
        paint.setColor(colors.parseColor("#FF0000"));
        paint.setStrokeWidth(5);
        paint.setStyle(Paint.Style.STROKE);

        for (var i = 0; i < matches.length; i++) {
            var p = matches[i];
            
            var left = p.x;
            var top = p.y - 34;
            var right = p.x + 68;
            var bottom = p.y + 34;
            
            var drawLeft = left * restoreFx;
            var drawTop = top * restoreFy;
            var drawRight = right * restoreFx;
            var drawBottom = bottom * restoreFy;
            
            canvas.drawRect(drawLeft, drawTop, drawRight, drawBottom, paint);
            
            var textPaint = new Paint();
            textPaint.setColor(colors.parseColor("#FFFFFF"));
            textPaint.setTextSize(30);
            textPaint.setStyle(Paint.Style.FILL);
            canvas.drawText(String(i+1), drawLeft + 10, drawTop + 35, textPaint);
        }
    } catch(e) {
        console.error("繪製發生錯誤: " + e);
    }
});

setTimeout(function(){
    toastLog("自動結束測試");
    window.close();
    if (!originalImg.isRecycled()) originalImg.recycle();
    if (!img.isRecycled()) img.recycle();
    exit();
}, 5000);
