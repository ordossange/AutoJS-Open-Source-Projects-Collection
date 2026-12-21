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
// 階段一：精確定位畫面上的卡片網格 (讀取 InterfaceConfigs.json 動態適應)
// ============================================================================
// 讀取介面配置檔 (從模擬器共享資料夾讀取)
var configPath = "/mnt/windows/BstSharedFolder/DebugImg/InterfaceConfigs.json";
if (!files.exists(configPath)) {
    toastLog("找不到介面配置檔: " + configPath);
    exit();
}
var uiConfigData = JSON.parse(files.read(configPath));

// ============================================================================
// 設定要測試的面板模式 (修改這裡的數字來切換面板)
// ============================================================================
var panelMode = 3; // 1: 交易所清單, 2: 出售中清單, 3: 交易所背包

var targetPanelName = "";
if (panelMode === 1) targetPanelName = "ExchangeListPanel"; // 交易所清單面板
else if (panelMode === 2) targetPanelName = "SellingPanel";          // 出售中面板
else if (panelMode === 3) targetPanelName = "ExchangeBackpackPanel"; // 交易所背包面板
else targetPanelName = "ExchangeListPanel"; // 預設值

var targetPanel = uiConfigData[targetPanelName];
if (!targetPanel) {
    console.error("錯誤: InterfaceConfigs.json 中找不到面板 [" + targetPanelName + "]");
    exit();
}

var searchRegions = targetPanel.searchRegions;
var gridConfig = targetPanel.gridConfig;
var gridFeature = targetPanel.gridFeature;

if (!gridFeature) {
    console.error("錯誤: 此面板尚未設定 gridFeature 特徵！");
    exit();
}

var gColor = colors.parseColor(gridFeature.firstColor);
var gR = (gColor >> 16) & 0xFF, gG = (gColor >> 8) & 0xFF, gB = gColor & 0xFF;
var parsedGridPoints = [];
for (var i = 0; i < gridFeature.points.length; i++) {
    var pC = colors.parseColor(gridFeature.points[i][2]);
    parsedGridPoints.push({
        dx: gridFeature.points[i][0], dy: gridFeature.points[i][1],
        r: (pC >> 16) & 0xFF, g: (pC >> 8) & 0xFF, b: pC & 0xFF
    });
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
                    baseMatched = true;
                    // 以這個找到的微調座標點當作新的基準點
                    x = nx;
                    y = ny;
                    break;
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
                var avgX = Math.round(sumX / validPoints.length);
                var avgY = Math.round(sumY / validPoints.length);
                
                // 反推真實的左上角 (row 0, col 0) 錨點
                // 這樣即使第一格被遮擋，抓到第二格或第二排，也能完美還原出基準點
                var colIndex = Math.round((avgX - startX) / gridConfig.spacingX);
                var rowIndex = Math.round((avgY - startY) / gridConfig.spacingY);
                
                firstMatch = {
                    x: avgX - colIndex * gridConfig.spacingX,
                    y: avgY - rowIndex * gridConfig.spacingY
                };
                console.log("發現特徵點於 x=" + avgX + ", y=" + avgY + " (推測為第 " + rowIndex + " 排, 第 " + colIndex + " 格)");
                console.log("還原後的真實基準點 (row 0, col 0) => x=" + firstMatch.x + ", y=" + firstMatch.y);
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
    var topLimit = searchRegions[0][1];
    var bottomLimit = searchRegions[0][1] + searchRegions[0][3]; 
    for (var row = 0; row < gridConfig.rows; row++) {
        for (var col = 0; col < gridConfig.columns; col++) {
            var gX = firstMatch.x + col * gridConfig.spacingX;
            var gY = firstMatch.y + row * gridConfig.spacingY;
            var itemTop = gY + gridFeature.clipOffsetY;
            var itemBottom = itemTop + 68;
            
            // 雙向邊界防呆：不論是上方超出 (被捲動遮擋) 還是下方超出，通通排除
            if (itemTop >= topLimit && itemBottom <= bottomLimit) {
                theoreticalGrids.push({x: gX, y: gY});
            }
        }
    }
    
    // 不使用逆向特徵檢查來刪減數量，因為捲動視窗底部的邊緣陰影會導致邊框顏色改變，
    // 從而讓整排有物品的格子被誤殺（就像您的第三排一樣）！
    // 空格子也會被保留在 matches 中，但沒關係，後續的輪廓檢查 (isCardRes) 自然會過濾掉空位與材料。
    matches = theoreticalGrids;
    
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

// [特徵資料庫] 動態從 DebugImg 讀取正式版的 item.json
var dbPath = "/mnt/windows/BstSharedFolder/DebugImg/item.json";
if (!files.exists(dbPath)) {
    toastLog("找不到特徵庫檔案: " + dbPath);
    exit();
}
var dbText = files.read(dbPath);
var db = JSON.parse(dbText);

var rarityFeatures = [];
if (db.ui_features && db.ui_features.rarity_features) {
    for (var key in db.ui_features.rarity_features) rarityFeatures.push(db.ui_features.rarity_features[key]);
}

var badgeFeatures = [];
if (db.ui_features && db.ui_features.card_badges) {
    for (var key in db.ui_features.card_badges) badgeFeatures.push(db.ui_features.card_badges[key]);
}

var rankFeatures = [];
if (db.ui_features && db.ui_features.card_ranks) {
    for (var key in db.ui_features.card_ranks) rankFeatures.push(db.ui_features.card_ranks[key]);
}

var categoryFeatures = [];
if (db.ui_features && db.ui_features.card_categories) {
    for (var key in db.ui_features.card_categories) categoryFeatures.push(db.ui_features.card_categories[key]);
}

var specificCardFeatures = [];
var seenCardFaces = {}; // 用於過濾重複的卡面特徵

if (db.items) {
    for (var key in db.items) {
        var item = db.items[key];
        if (item.main_category === "card" && item.features && item.features.item_icon && item.features.item_icon.length > 0) {
            
            // 萃取卡片基礎名稱 (去掉日/月後綴)
            var baseName = item.name_zh.replace(/・[日月]/, "");
            
            // 如果這個卡面已經加入過掃描清單，就跳過 (共用特徵)
            if (seenCardFaces[baseName]) continue;
            seenCardFaces[baseName] = true;

            var iconPoints = item.features.item_icon;
            var basePoint = iconPoints[0];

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
            specificCardFeatures.push(mappedFeat);
        }
    }
}

// 解析十六進位色碼
parseFeatureList(rarityFeatures);
parseFeatureList(badgeFeatures);
parseFeatureList(rankFeatures);
parseFeatureList(categoryFeatures);
parseFeatureList(specificCardFeatures);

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
        var bestSuccess = null;
        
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
                
                if (allPointsMatched) {
                    if (!bestSuccess || maxDistForThisShift < bestSuccess.maxDist) {
                        bestSuccess = { match: true, x: x, y: y, baseOx: baseOx, baseOy: baseOy, maxDist: maxDistForThisShift };
                    }
                }
            }
        }
        if (bestSuccess) return bestSuccess;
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

// 無壓縮精確雜湊演算法 (給卡片主體用) - 高效能版
function getExactHash(img) {
    var w = img.getWidth();
    var h = img.getHeight();
    var len = w * h;
    var brights = new Array(len);
    var totalBright = 0;
    var i = 0;
    
    // 只需要一個迴圈，並把數值快取進陣列，省下 50% 的 images.pixel 時間
    for (var y = 0; y < h; y++) {
        for (var x = 0; x < w; x++) {
            var c = images.pixel(img, x, y);
            // 完全捨棄 colors.red 等原生函數，改用位元運算避免 JNI 大量溝通造成的嚴重卡頓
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
    // 直接從陣列讀取，秒殺運算
    for (var j = 0; j < len; j++) {
        hash += (brights[j] >= avgBright) ? "1" : "0";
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
    
    if (p1) return "1階";
    if (p2) return "2階";
    return "無/其他";
}

// 統計結果
var resultCounts = { rarity: {}, badge: {}, rank: {}, star: {} };

// 開始處理每一張卡片
for (var i = 0; i < matches.length; i++) {
    var p = matches[i];
    var left = p.x + gridFeature.clipOffsetX;
    var top = p.y + gridFeature.clipOffsetY;
    
    // 邊界保護
    if (left < 0 || top < 0 || left + 68 > img.getWidth() || top + 68 > img.getHeight()) {
        console.log("第 " + (i+1) + " 張卡片超出邊界，跳過。");
        continue;
    }
    
    // 裁切出精確的 68x68 卡片區塊
    var clipImg = images.clip(img, left, top, 68, 68);
    
    // 將這張小圖拿去比對所有使用者定義的內部特徵
    // 在這裡設定全域的顏色容錯閾值 (0~255)，設為 25 足以抵抗大部分漸層或半透明干擾
    var colorThreshold = 15;
    
    // 0. 輪廓檢測 (是否為卡片)
    // 稍微放寬容錯 (t=45, dx=1, dy=1) 避免把真的卡片誤判為雜物
    var isCardRes = findFeatureInClip(clipImg, cardOutlineFeature, 45, 1, 1);
    if (!isCardRes.match) {
        console.log("第 " + (i+1) + " 個物品解析結果 => 非卡片物品 (最大色差:" + isCardRes.maxDist + ", 失敗原因: " + isCardRes.failReason + ")");
        clipImg.recycle();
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
        var res = findFeatureInClip(clipImg, badgeFeatures[f], 15);
        if (res.match) {
            cardBadgeName = badgeFeatures[f].name; break;
        }
    }
    
    // (原 2.5 部位反查移至卡片本體驗證之後)


    
    var starCount = checkStarLevel(clipImg);
    var cardStarName = starCount + "星";
    
    // 5. 卡片本體驗證 (漏斗式複合比對: 稀有度過濾 -> Hash 初判 -> Base64 終判)
    var baseIdentityName = "未知卡片";
    
    // 第一階：稀有度過濾 (從資料庫找出所有符合當前稀有度的候選卡片)
    var candidateList = [];
    var printRarity = cardRarityName.replace("稀有度", "");
    for (var key in db.items) {
        var item = db.items[key];
        if (item.main_category === "card") {
            // 如果畫面稀有度辨識成功，進行過濾
            if (printRarity !== "未知" && item.rarity) {
                if (!item.rarity.endsWith(printRarity)) continue;
            }
            candidateList.push({
                name: item.name_zh ? item.name_zh.replace(/・[日月]/, "") : "",
                exact_hash: item.exact_hash || "",
                base64_str: item.base64_str || ""
            });
        }
    }

    // 去重複的候選名單 (因為同一張卡可能有日、月不同版本在資料庫)
    var uniqueCandidates = [];
    var seenNames = {};
    for (var c = 0; c < candidateList.length; c++) {
        var cand = candidateList[c];
        if (!seenNames[cand.name]) {
            seenNames[cand.name] = true;
            uniqueCandidates.push(cand);
        }
    }
    
    // === 【新增：觀察粗篩效率】 ===
    var idxStrLog = (i + 1 < 10) ? " " + (i + 1) : (i + 1);
    console.log("第 " + idxStrLog + " 張  稀有度" + printRarity + "粗篩:" + uniqueCandidates.length + "名 => Base64決選:" + uniqueCandidates.length + "名");

    if (uniqueCandidates.length > 0) {
        // 第二階：精確 Hash 初判
        var hashClip = images.clip(clipImg, 22, 15, 23, 31);
        var currentExactHash = getExactHash(hashClip);
        hashClip.recycle();
        
        var scoredCandidates = [];
        
        for (var c = 0; c < uniqueCandidates.length; c++) {
            var cand = uniqueCandidates[c];
            if (cand.exact_hash) {
                var dist = getHammingDistance(currentExactHash, cand.exact_hash);
                scoredCandidates.push({ cand: cand, dist: dist });
            } else {
                // 沒有 Hash 的舊卡片當作備案
                scoredCandidates.push({ cand: cand, dist: 999 });
            }
        }
        
        // 依據距離從小到大排序
        scoredCandidates.sort(function(a, b) { return a.dist - b.dist; });
        
        if (scoredCandidates.length > 0) {
            if (scoredCandidates[0].dist <= 4) {
                // 完美命中，直接結案
                baseIdentityName = scoredCandidates[0].cand.name;
                console.log("第 " + idxStrLog + " 張 => [捷徑] Hash 完美命中: " + baseIdentityName + " (距離: " + scoredCandidates[0].dist + ")");
            } else {
                // 第三階：不再依賴容易受偏移破壞的 Hash 排序，直接對「同稀有度」的所有候選人進行 Base64 模板比對
                var highestSim = -1;
                var bestMatchName = "未知卡片";
                
                for (var t = 0; t < uniqueCandidates.length; t++) {
                    var cand = uniqueCandidates[t];
                    if (cand.base64_str) {
                        try {
                            // 動態解碼 Base64
                            var fullTmplImg = null;
                            if (images.fromBase64) {
                                fullTmplImg = images.fromBase64(cand.base64_str);
                            } else {
                                var bytes = android.util.Base64.decode(cand.base64_str, android.util.Base64.NO_WRAP);
                                var bmp = android.graphics.BitmapFactory.decodeByteArray(bytes, 0, bytes.length);
                                fullTmplImg = images.fromBitmap(bmp);
                            }
                            
                            // 注意：資料庫存的 base64_str 其實是 23x31 的 hashClip 核心特徵小圖，原本是在 (22, 15) 的位置。
                            // 為了極大化效能，我們不需要在整個 68x68 裡找，只需要給它上下左右各 3 像素的容錯滑動空間即可！
                            // 搜尋起點：x = 22-3 = 19, y = 15-3 = 12
                            // 搜尋寬高：23+6 = 29, 31+6 = 37
                            var matchRes = images.matchTemplate(clipImg, fullTmplImg, { 
                                threshold: 0.6, 
                                max: 1,
                                region: [19, 12, 29, 37] 
                            });
                            var bestMatch = null;
                            if (matchRes) {
                                if (typeof matchRes.best === "function") bestMatch = matchRes.best();
                                else if (matchRes.matches && matchRes.matches.length > 0) bestMatch = matchRes.matches[0];
                            }
                            
                            if (bestMatch && bestMatch.similarity > highestSim) {
                                highestSim = bestMatch.similarity;
                                bestMatchName = cand.name;
                            }
                            fullTmplImg.recycle();
                        } catch (e) {
                            console.error("解析 Base64 或比對失敗: " + cand.name + ", " + e);
                        }
                    }
                }
                
                if (highestSim >= 0.7) {
                    // 模板匹配成功！
                    baseIdentityName = bestMatchName;
                    // console.log("找到相似度最高: " + bestMatchName + " (" + highestSim + ")");
                }
            }
        }
    }
    
    // 組裝真實名稱：根據稍早取得的徽章，動態加上日/月後綴
    var badgeType = "無";
    if (cardBadgeName === "日") badgeType = "日";
    else if (cardBadgeName === "月") badgeType = "月";

    var cardIdentityName = baseIdentityName;
    if (baseIdentityName !== "未知卡片" && badgeType !== "無") {
        cardIdentityName += "・" + badgeType;
    }

    // 驗證拼裝後的卡名是否存在於資料庫，防止錯誤的徽章配對 (例如 傑洛米卡片・月)
    var foundItem = null;
    if (baseIdentityName !== "未知卡片") {
        for (var key in db.items) {
            var dbBaseName = db.items[key].name_zh ? db.items[key].name_zh.replace(/・[日月]/, "") : "";
            if (dbBaseName === baseIdentityName) {
                foundItem = db.items[key];
                break;
            }
        }
        
        // 【徽章與資料庫的雙向嚴格防呆】
        if (foundItem) {
            var cat = foundItem.sub_category;
            var isDict = (typeof cat === "object" && cat !== null);
            
            if (badgeType !== "無") {
                // 情境 1: 畫面上【有】偵測到徽章 (日 或 月)
                if (isDict) {
                    // 資料庫是字典，檢查該徽章是否存在
                    if (!cat[badgeType] && !cat["無"]) {
                        foundItem = null;
                    }
                } else {
                    // 資料庫只是字串 (無徽章卡)，但畫面上卻有徽章 => 張冠李戴
                    foundItem = null;
                }
            } else {
                // 情境 2: 畫面上【沒有】偵測到徽章
                if (isDict) {
                    // 資料庫是字典 (有多種徽章變體)。
                    // 如果這張卡片在資料庫裡「沒有」無徽章的版本 (必須是日或月)，
                    // 但畫面上卻沒看到徽章 => 同樣是張冠李戴！
                    if (!cat["無"]) {
                        foundItem = null;
                    }
                }
                // (若 isDict 為 false 且畫面無徽章，則完全合法，不做任何事)
            }
        }
        
        if (!foundItem) {
            cardIdentityName = "未知卡片";
            baseIdentityName = "未知卡片";
        }
    }

    // 6. 部位 (從完整的卡片資料庫中，根據最終名稱反查對應部位)
    var cardCategoryName = "未知部位";
    if (foundItem) {
        var cat = foundItem.sub_category;
        var finalCat = "";
        
        // 支援部位屬性為字典映射 (例如 {"日": "weapon", "月": "accessory"})
        if (typeof cat === "object" && cat !== null) {
            finalCat = cat[badgeType] || cat["無"] || "weapon";
        } else {
            finalCat = cat;
        }

        if (finalCat === "weapon") cardCategoryName = "武器";
        else if (finalCat === "armor") cardCategoryName = "盔甲";
        else if (finalCat === "rings" || finalCat === "accessory") cardCategoryName = "裝飾";
        else if (finalCat === "shoes") cardCategoryName = "鞋子";
        else if (finalCat === "cloak") cardCategoryName = "披風";
        else if (finalCat === "amulet") cardCategoryName = "護符";
        else if (finalCat === "headgear") cardCategoryName = "頭飾";
        else if (finalCat === "shield" || finalCat === "offhand") cardCategoryName = "副手";
        else if (finalCat === "exp") cardCategoryName = "卡片經驗";
    }
    
    // 7. 階級判斷 (先用名稱反查資料庫，若有區分才找圖)
    var cardRankName = "未知階級";
    if (foundItem) {
        var dbRanks = foundItem.ranks;
        
        if (dbRanks && Array.isArray(dbRanks) && dbRanks.length > 0) {
            if (dbRanks.length === 1) {
                // 只有一種階級，直接信任資料庫，不用找圖
                cardRankName = dbRanks[0];
            } else {
                // 有多種階級可能，必須啟動找圖驗證
                var imgRes = checkRankByImage(clipImg);
                cardRankName = (imgRes === "無/其他" || imgRes === "圖片載入失敗") ? "未知(圖失敗)" : imgRes;
            }
        } else {
            // 萬一資料庫中該卡片尚未建立 ranks 欄位，預設啟用找圖
            var imgRes = checkRankByImage(clipImg);
            cardRankName = (imgRes === "無/其他" || imgRes === "圖片載入失敗") ? "無階級/0階" : imgRes;
        }
    } else {
        cardRankName = "未知卡片(無階級)";
    }
    
    // 為了排版整齊，新增補齊字元的函式 (處理中文字寬)
    function padStr(str, len) {
        var w = 0;
        for (var idx = 0; idx < str.length; idx++) {
            w += str.charCodeAt(idx) > 255 ? 2 : 1;
        }
        var p = len - w;
        return p > 0 ? str + new Array(p + 1).join(" ") : str;
    }
    
    // 格式化輸出字串 (移除多餘文字)
    var printRarity = cardRarityName.replace("稀有度", "");
    var printRank = cardRankName.replace(/階$/, "");
    
    var idxStr = (i + 1 < 10) ? " " + (i + 1) : (i + 1);
    console.log(
        "第 " + idxStr + " 張 => " +
        "卡名: " + padStr(cardIdentityName, 18) +
        " | 稀有度: " + padStr(printRarity, 4) +
        " | 徽章: " + padStr(cardBadgeName, 6) +
        " | 部位: " + padStr(cardCategoryName, 8) +
        " | 階級: " + padStr(printRank, 4) +
        " | 星級: " + cardStarName
    );
    
    if (!resultCounts.rarity[cardRarityName]) resultCounts.rarity[cardRarityName] = 0;
    if (!resultCounts.badge[cardBadgeName]) resultCounts.badge[cardBadgeName] = 0;
    if (!resultCounts.category) resultCounts.category = {};
    if (!resultCounts.category[cardCategoryName]) resultCounts.category[cardCategoryName] = 0;
    if (!resultCounts.rank[cardRankName]) resultCounts.rank[cardRankName] = 0;
    if (!resultCounts.star[cardStarName]) resultCounts.star[cardStarName] = 0;
    
    resultCounts.rarity[cardRarityName]++;
    resultCounts.badge[cardBadgeName]++;
    resultCounts.category[cardCategoryName]++;
    resultCounts.rank[cardRankName]++;
    resultCounts.star[cardStarName]++;
    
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
console.log("[部位]   " + formatStat(resultCounts.category));
console.log("[階級]   " + formatStat(resultCounts.rank));
console.log("[星級]   " + formatStat(resultCounts.star));
console.log("------------------------------");

// 儲存全畫面截圖，供 OCR 分析使用
var fullScreenshotPath = "/mnt/windows/BstSharedFolder/DebugImg/CardVerificationShot.png";
images.save(originalImg, fullScreenshotPath);
console.log("已儲存全畫面截圖供 OCR 使用: " + fullScreenshotPath);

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
            
            var left = p.x + gridFeature.clipOffsetX;
            var top = p.y + gridFeature.clipOffsetY;
            var right = left + 68;
            var bottom = top + 68;
            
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
