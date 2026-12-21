// ============================================================================
// [測試腳本] 卡片特徵擷取與稀有度驗證 (基於裁切圖片原點)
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
// 階段一：精確定位畫面上的卡片網格 (直接套用最佳化過的第一格推算法)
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


// 無壓縮精確雜湊演算法 (給卡片主體用) - 高效能版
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

// 高效能 dHash (無壓縮，純比較相鄰像素)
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

// 漢明距離計算
function getHammingDistance(h1, h2) {
    if (!h1 || !h2) return 9999;
    var dist = 0;
    var len = Math.min(h1.length, h2.length);
    for (var i = 0; i < len; i++) {
        if (h1[i] !== h2[i]) dist++;
    }
    dist += Math.abs(h1.length - h2.length);
    return dist;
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

// 讀取介面配置檔 (從模擬器共享資料夾讀取)
var configPath = "/mnt/windows/BstSharedFolder/DebugImg/InterfaceConfigs.json";
if (!files.exists(configPath)) {
    toastLog("找不到介面配置檔: " + configPath);
    exit();
}
var uiConfigData = JSON.parse(files.read(configPath));
// 改成讀取「交易所清單面板」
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
                // 群集中心演算法 (Blob Centroid)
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
    console.warn("未能找到任何卡片網格！");
    originalImg.recycle();
    img.recycle();
    exit();
}
console.log("網格定位完畢，畫面共有 " + matches.length + " 格物品。");

// ============================================================================
// 階段二：針對每張卡片裁切圖片，並在 68x68 區域內進行內部特徵解析
// ============================================================================

// 讀取資料庫檔案 (item.json)
var dbPath = "/mnt/windows/BstSharedFolder/DebugImg/item.json";
if (!files.exists(dbPath)) {
    console.error("找不到資料庫檔案: " + dbPath);
    exit();
}
var db = JSON.parse(files.read(dbPath));

// [特徵資料庫]
var rarityFeatures = [];
if (db.ui_features && db.ui_features.rarity_features) {
    for (var key in db.ui_features.rarity_features) {
        rarityFeatures.push(db.ui_features.rarity_features[key]);
    }
}

var badgeFeatures = [
    { name: "日", baseX: 58, baseY: 8, firstColor: "#FDC85B", points: [[-3, -8, "#7A5433"], [7, 1, "#695649"]] },
    { name: "月", baseX: 56, baseY: 9, firstColor: "#88D7FA", points: [[-4, -7, "#405F84"], [7, -8, "#4F5C71"]] }
];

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

// 解析十六進位色碼
parseFeatureList(rarityFeatures);
parseFeatureList(badgeFeatures);

var specificCardFeatures = [];

// 從 db.items 中提煉出有 features.item_icon 的卡片特徵
for (var key in db.items) {
    var item = db.items[key];
    if (item.main_category === "card" && item.features && item.features.item_icon && item.features.item_icon.length > 0) {
        var iconPoints = item.features.item_icon;
        var basePoint = iconPoints[0];
        
        // 萃取卡片基礎名稱 (去掉日/月後綴)
        var baseName = item.name_zh.replace(/・[日月]/, "");

        var mappedFeat = {
            name: baseName, // 儲存乾淨的基礎名稱
            baseX: basePoint.x,
            baseY: basePoint.y,
            firstColor: basePoint.color,
            points: []
        };
        for (var p = 1; p < iconPoints.length; p++) {
            mappedFeat.points.push([
                iconPoints[p].x - basePoint.x,
                iconPoints[p].y - basePoint.y,
                iconPoints[p].color
            ]);
        }
        
        // 避免重複加入相同基礎名稱的特徵 (日/月卡片特徵往往相同)
        var isDuplicate = false;
        for (var ex = 0; ex < specificCardFeatures.length; ex++) {
            if (specificCardFeatures[ex].name === mappedFeat.name) {
                isDuplicate = true;
                break;
            }
        }
        
        if (!isDuplicate) {
            specificCardFeatures.push(mappedFeat);
        }
    }
}

parseFeatureList(specificCardFeatures);

// 用來儲存所有自動擷取的特徵，最後存成 JSON 檔
var autoExtractedList = [];

// --- 定義卡片輪廓特徵 ---
// 只要這個特徵存在，就代表這格物品是一張「卡片」
var cardOutlineFeature = {
    name: "卡片輪廓",
    baseX: 50, baseY: 38,
    r: parseInt("9A", 16), g: parseInt("7E", 16), b: parseInt("71", 16),
    parsedPoints: [
        { dx: -37, dy: -2, r: parseInt("AD", 16), g: parseInt("8C", 16), b: parseInt("7D", 16) },
        { dx: -8, dy: -30, r: parseInt("C3", 16), g: parseInt("98", 16), b: parseInt("8B", 16) }
    ]
};

// 輔助函式：在 68x68 的裁切圖內，檢查某個特徵是否存在
// 支援直接指定基準點座標 (極速驗證)，如果沒有指定則自動掃描全圖
function findFeatureInClip(clipImg, featObj, threshold, driftX, driftY, debugName) {
    threshold = threshold || 15;
    driftX = (driftX !== undefined) ? driftX : 1;
    driftY = (driftY !== undefined) ? driftY : 0;
    
    var w = clipImg.getWidth();
    var h = clipImg.getHeight();
    
    var bestAttempt = { match: false, maxDist: 999, baseOx: 0, baseOy: 0, failReason: "完全找不到基準點範圍內顏色" };
    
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
                
                if (baseDist > threshold) {
                    if (baseDist < bestAttempt.maxDist) {
                        bestAttempt.maxDist = baseDist;
                        bestAttempt.baseOx = baseOx;
                        bestAttempt.baseOy = baseOy;
                        bestAttempt.failReason = "基準點色差 " + baseDist;
                    }
                    continue;
                }
                
                var maxDistForThisShift = baseDist;
                var allPointsMatched = true;
                
                for (var i = 0; i < featObj.parsedPoints.length; i++) {
                    var pt = featObj.parsedPoints[i];
                    var px = x + pt.dx;
                    var py = y + pt.dy;
                    if (px < 0 || px >= w || py < 0 || py >= h) {
                        allPointsMatched = false; break;
                    }
                    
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
                    
                    if (bestPointDist > maxDistForThisShift) {
                        maxDistForThisShift = bestPointDist;
                    }
                    
                    if (!pMatch) {
                        if (maxDistForThisShift < bestAttempt.maxDist) {
                            bestAttempt.maxDist = maxDistForThisShift;
                            bestAttempt.baseOx = baseOx;
                            bestAttempt.baseOy = baseOy;
                            bestAttempt.failReason = "點" + (i+1) + "色差 " + bestPointDist;
                        }
                        allPointsMatched = false; break;
                    }
                }
                
                if (allPointsMatched) return { match: true, x: x, y: y, baseOx: baseOx, baseOy: baseOy, maxDist: maxDistForThisShift };
            }
        }
        return bestAttempt;
    }
    
    // Fallback for full scan...
    for (var y = 0; y < h; y++) {
        for (var x = 0; x < w; x++) {
            var c = images.pixel(clipImg, x, y);
            var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
            if (Math.max(Math.abs(featObj.r - pr), Math.abs(featObj.g - pg), Math.abs(featObj.b - pb)) <= threshold) {
                
                var valid = true;
                for (var i = 0; i < featObj.parsedPoints.length; i++) {
                    var pt = featObj.parsedPoints[i];
                    var px = x + pt.dx;
                    var py = y + pt.dy;
                    if (px < 0 || px >= w || py < 0 || py >= h) {
                        valid = false; break;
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
                        if(pMatch) break;
                    }
                    if(!pMatch) {
                        valid = false; break;
                    }
                }
                
                if (valid) return { match: true, x: x, y: y, baseOx: 0, baseOy: 0, maxDist: 0 };
            }
        }
    }
    return { match: false, maxDist: 999 };
}

// 輔助函式：針對 5 顆星星進行特定座標的顏色辨識 (黃色為亮起，灰色為熄滅)
function checkStarLevel(clipImg) {
    var starXs = [9, 21, 32, 44, 56];
    var starY = 56;
    var starCount = 0;
    var w = clipImg.getWidth();
    var h = clipImg.getHeight();
    
    for (var i = 0; i < starXs.length; i++) {
        var x = starXs[i];
        var isGold = false;
        
        // 加入 1 像素容錯，對抗解析度抗鋸齒
        for (var oy = -1; oy <= 1; oy++) {
            for (var ox = -1; ox <= 1; ox++) {
                var nx = x + ox, ny = starY + oy;
                if (nx >= 0 && nx < w && ny >= 0 && ny < h) {
                    var c = images.pixel(clipImg, nx, ny);
                    var r = (c >> 16) & 0xFF, g = (c >> 8) & 0xFF, b = c & 0xFF;
                    
                    // 星星點亮的特徵 (金黃色)：
                    // 根據使用者提供的色碼 (#FBDB80, #F0CB64 等)
                    // R 都 > 240, G 都 > 200, B 都 < 130
                    // 而熄滅 (灰色 #BABABA) 的 R,G,B 都大約在 186 左右
                    if (r > 220 && g > 180 && b < 150) {
                        isGold = true;
                        break;
                    }
                }
            }
            if (isGold) break;
        }
        
        // 只要該位置是金黃色，星數就 +1
        if (isGold) {
            starCount++;
        }
    }
    return starCount;
}

// 輔助函式：使用找圖判斷階級
var tier1ImgPath = "/mnt/windows/BstSharedFolder/DebugImg/Card_Tier1_Ico.png";
var tier2ImgPath = "/mnt/windows/BstSharedFolder/DebugImg/Card_Tier2_Ico.png";
var tier1Img = files.exists(tier1ImgPath) ? images.read(tier1ImgPath) : null;
var tier2Img = files.exists(tier2ImgPath) ? images.read(tier2ImgPath) : null;

function checkRankByImage(clipImg) {
    if (!tier1Img || !tier2Img) return "圖片載入失敗";
    
    var threshold = 0.8; // 相似度閾值
    
    // 在 clipImg 中尋找，限制範圍左上角 (4, 21)，寬高 14x14
    var p1 = images.findImage(clipImg, tier1Img, {
        region: [4, 21, 14, 14],
        threshold: threshold
    });
    
    var p2 = images.findImage(clipImg, tier2Img, {
        region: [4, 21, 14, 14],
        threshold: threshold
    });
    
    if (p1) return "Ⅰ";
    if (p2) return "Ⅱ";
    return "無階級/0";
}

// 確保 FeatureExtraction 目錄存在
var featureDir = "/mnt/windows/BstSharedFolder/DebugImg/FeatureExtraction/";
var iconDir = featureDir + "Icons/";
files.ensureDir(iconDir);

// 統計結果
var resultCounts = { rarity: {}, badge: {}, rank: {}, star: {} };

// 取得當前時間 (供截圖與資料記錄使用)
var d = new Date();
var timestamp = d.getFullYear() + ("0"+(d.getMonth()+1)).slice(-2) + ("0"+d.getDate()).slice(-2) + "_" + 
                ("0"+d.getHours()).slice(-2) + ("0"+d.getMinutes()).slice(-2) + ("0"+d.getSeconds()).slice(-2);

// 讀取現有特徵庫並準備合併
var autoFeaturesPath = featureDir + "Auto_Generated_Features.json";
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

// 開始處理每一張卡片
for (var i = 0; i < matches.length; i++) {
    var p = matches[i];
    var left = p.x;
    var top = p.y - 34;
    
    // 裁切出精確的 68x68 卡片區塊
    var clipImg = images.clip(img, left, top, 68, 68);
    
    // 將這張小圖拿去比對所有使用者定義的內部特徵
    // 在這裡設定全域的顏色容錯閾值 (0~255)，設為 25 足以抵抗大部分漸層或半透明干擾
    var colorThreshold = 25;
    
    // 0. 輪廓檢測 (是否為卡片)
    // 稍微放寬容錯 (t=35, dx=1, dy=1) 避免把真的卡片誤判為雜物
    var isCardRes = findFeatureInClip(clipImg, cardOutlineFeature, 35, 1, 1);
    if (!isCardRes.match) {
        console.log("第 " + (i+1) + " 個物品解析結果 => 非卡片物品 (最大色差:" + isCardRes.maxDist + ", 失敗原因: " + isCardRes.failReason + ")");
        continue;
    }
    
    // 1. 稀有度
    var cardRarityName = "未知";
    for (var f = 0; f < rarityFeatures.length; f++) {
        var res = findFeatureInClip(clipImg, rarityFeatures[f], colorThreshold);
        if (res.match) {
            cardRarityName = rarityFeatures[f].name; break;
        }
    }
    
    // 2. 徽章
    var cardBadgeName = "無";
    for (var f = 0; f < badgeFeatures.length; f++) {
        var res = findFeatureInClip(clipImg, badgeFeatures[f], colorThreshold);
        if (res.match) {
            cardBadgeName = badgeFeatures[f].name; break;
        }
    }

    // 3. 階級判斷 (使用找圖)
    var imgRes = checkRankByImage(clipImg);
    var cardRankName = (imgRes === "無/其他" || imgRes === "圖片載入失敗") ? "無階級/0階" : imgRes;
    
    var starCount = checkStarLevel(clipImg);
    var cardStarName = starCount + "星";
    
    // === 【優化：先準備 Hash 供主要分析與紀錄使用】 ===
    var hashClip = images.clip(clipImg, 22, 15, 23, 31);
    var exactHashStr = getExactHash(hashClip);
    var dHashStr = getDHash(hashClip);
    
    // 5. 卡片本體驗證 (主要方案：Hash + 稀有度過濾)
    var cardIdentityName = "未知卡片";
    var bestHashDist = 9999;
    var printRarity = cardRarityName.replace("稀有度", "");
    
    for (var key in db.items) {
        var dbItem = db.items[key];
        if (dbItem.main_category !== "card") continue;
        
        // 稀有度過濾 (防呆，增加精準度)
        if (dbItem.rarity && printRarity !== "未知") {
            if (!dbItem.rarity.endsWith(printRarity)) continue;
        }
        
        // 目前資料庫主要仍只有 exact_hash
        if (dbItem.exact_hash) {
            var dist = getHammingDistance(exactHashStr, dbItem.exact_hash);
            if (dist < bestHashDist) {
                bestHashDist = dist;
                cardIdentityName = dbItem.name_zh.replace(/・[日月]/, "");
            }
        }
    }
    
    // 5.5 備援方案：純找色 (若 Hash 匹配失敗，距離 > 12，或是資料庫裡根本還沒 Hash)
    if (cardIdentityName === "未知卡片" || bestHashDist > 12) {
        var fallbackName = "未知卡片";
        var bestColorDist = 999;
        
        for (var f = 0; f < specificCardFeatures.length; f++) {
            var res = findFeatureInClip(clipImg, specificCardFeatures[f], 30, 1, 1);
            if (res.match) {
                if (res.maxDist < bestColorDist) {
                    bestColorDist = res.maxDist;
                    fallbackName = specificCardFeatures[f].name;
                    if (bestColorDist === 0) break;
                }
            }
        }
        // 如果備援找色有找到，就覆蓋掉 Hash 的判定
        if (fallbackName !== "未知卡片") {
            cardIdentityName = fallbackName;
        }
    }

    // 6. 卡片專屬身分特徵擷取 (自動記錄)
    // 基準點: (31, 37)
    var idBaseX = 31, idBaseY = 37;
    var idPoints = [
        {x: 27, y: 19},
        {x: 16, y: 49},
        {x: 39, y: 46},
        {x: 46, y: 35}
    ];
    
    var cBase = images.pixel(clipImg, idBaseX, idBaseY);
    var baseR = (cBase >> 16) & 0xFF, baseG = (cBase >> 8) & 0xFF, baseB = cBase & 0xFF;
    var hexBase = "#" + (1 << 24 | baseR << 16 | baseG << 8 | baseB).toString(16).substring(1).toUpperCase();
    
    // 繼承已辨識的卡名 (若辨識失敗則維持待命名)
    var finalCardName = (cardIdentityName !== "未知卡片") ? cardIdentityName : ("待命新卡片_" + (i+1));
    
    // 將剛剛同一個 hashClip 轉成實體壓縮 PNG 位元組 (Base64 流水線)
    var pngBytes = images.toBytes(hashClip, "png", 100);
    hashClip.recycle(); // 轉成 bytes 後，圖片物件就可以提早回收了
    
    // 3. 呼叫 Android 原生底層 C++ 進行編碼，加上 NO_WRAP 確保字串塞進 JSON 不會斷行
    importClass(android.util.Base64);
    var base64Str = Base64.encodeToString(pngBytes, Base64.NO_WRAP);
    
    var currentItemIdx = currentCount + newlyExtractedCount + 1;
    var idObj = {
        id: currentItemIdx,
        name: finalCardName,
        rarity: cardRarityName !== "未知" ? ("Rarity_" + cardRarityName) : undefined,
        exact_hash: exactHashStr,
        d_hash: dHashStr,
        base64_str: base64Str,
        slot_index: (i + 1),
        source_image: "full_screenshot_" + timestamp + ".png",
        item_icon: [
            [idBaseX, idBaseY, hexBase]
        ]
    };
    
    for (var k = 0; k < idPoints.length; k++) {
        var dx = idPoints[k].x - idBaseX;
        var dy = idPoints[k].y - idBaseY;
        var cP = images.pixel(clipImg, idPoints[k].x, idPoints[k].y);
        var pr = (cP >> 16) & 0xFF, pg = (cP >> 8) & 0xFF, pb = cP & 0xFF;
        var hexP = "#" + (1 << 24 | pr << 16 | pg << 8 | pb).toString(16).substring(1).toUpperCase();
        
        idObj.item_icon.push([dx, dy, hexP]);
    }
    
    // 加入自動擷取清單
    existingFeatures.push(idObj);
    newlyExtractedCount++;
    
    // 為了排版整齊，新增補齊字元的函式 (處理中文字寬)
    function padStr(str, len) {
        var w = 0;
        for (var idx = 0; idx < str.length; idx++) {
            w += str.charCodeAt(idx) > 255 ? 2 : 1;
        }
        var p = len - w;
        return p > 0 ? str + new Array(p + 1).join(" ") : str;
    }
    
    var idxStr = (i + 1 < 10) ? " " + (i + 1) : (i + 1);
    console.log(
        "第 " + idxStr + " 張 => " +
        "卡名: " + padStr(finalCardName, 18) +
        " | 稀有度: " + padStr(cardRarityName, 6) +
        " | 徽章: " + padStr(cardBadgeName, 8) +
        " | 階級: " + padStr(cardRankName, 6) +
        " | 星級: " + cardStarName
    );
    
    if (!resultCounts.rarity[cardRarityName]) resultCounts.rarity[cardRarityName] = 0;
    if (!resultCounts.badge[cardBadgeName]) resultCounts.badge[cardBadgeName] = 0;
    if (!resultCounts.rank[cardRankName]) resultCounts.rank[cardRankName] = 0;
    if (!resultCounts.star[cardStarName]) resultCounts.star[cardStarName] = 0;
    
    resultCounts.rarity[cardRarityName]++;
    resultCounts.badge[cardBadgeName]++;
    resultCounts.rank[cardRankName]++;
    resultCounts.star[cardStarName]++;
    
    // === 【新增：儲存 68x68 實體 PNG 圖檔】 ===
    // 過濾掉系統不允許的檔名字元，確保存檔成功
    var safeFileName = finalCardName.replace(/[\\/:*?"<>|]/g, "_");
    // 檔名加上後綴以防 1階/ 2階互相覆蓋
    if (cardRankName && cardRankName !== "未知階級" && cardRankName !== "無階級/0階" && cardRankName !== "未知(圖失敗)") {
        safeFileName += "_" + cardRankName;
    }
    var iconPath = iconDir + currentItemIdx + "_" + safeFileName + ".png";
    images.save(clipImg, iconPath, "png", 100);
    
    clipImg.recycle();
}

function formatStat(obj) {
    var arr = [];
    for (var key in obj) arr.push(key + ": " + obj[key] + "張");
    return arr.join(" / ");
}

console.log("========== 最終統計 ==========");
console.log("[稀有度] " + formatStat(resultCounts.rarity));
console.log("[徽章]   " + formatStat(resultCounts.badge));
console.log("[階級]   " + formatStat(resultCounts.rank));
console.log("[星級]   " + formatStat(resultCounts.star));
console.log("------------------------------");

// 確保 FeatureExtraction 目錄存在
var featureDir = "/mnt/windows/BstSharedFolder/DebugImg/FeatureExtraction/";
files.ensureDir(featureDir);

// 儲存全畫面截圖，供 OCR 分析使用
var fullScreenshotPath = featureDir + "full_screenshot_" + timestamp + ".png";
images.save(originalImg, fullScreenshotPath);
console.log("已儲存全畫面截圖供 OCR 使用: " + fullScreenshotPath);

// 寫入合併後的資料
var jsonString = JSON.stringify(existingFeatures, null, 2);
// 壓縮 item_icon 的陣列排版為單行，方便閱讀與複製
jsonString = jsonString.replace(/\[\s*(-?\d+),\s*(-?\d+),\s*("[^"]+")\s*\]/g, '[$1, $2, $3]');
files.write(autoFeaturesPath, jsonString);
console.log("已將 " + newlyExtractedCount + " 筆新特徵插入至單一檔案: " + autoFeaturesPath);

// --- 視覺化驗證 (紅框標記) ---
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
    if (tier1Img && !tier1Img.isRecycled()) tier1Img.recycle();
    if (tier2Img && !tier2Img.isRecycled()) tier2Img.recycle();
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
            
            var rect = new android.graphics.Rect(drawLeft, drawTop, drawRight, drawBottom);
            canvas.drawRect(rect, paint);
        }
    } catch (e) {
    }
});

setTimeout(function(){
    toastLog("自動結束測試");
    window.close();
    if (!originalImg.isRecycled()) originalImg.recycle();
    if (!img.isRecycled()) img.recycle();
    if (tier1Img && !tier1Img.isRecycled()) tier1Img.recycle();
    if (tier2Img && !tier2Img.isRecycled()) tier2Img.recycle();
    exit();
}, 5000);
