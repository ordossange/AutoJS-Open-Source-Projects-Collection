// ============================================================================
// [測試腳本] 測試自動上架價格與數量設定 (100% 獨立運行版本)
// ============================================================================

if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}
toastLog("截圖權限獲取成功，開始測試自動上架價格流程...");
sleep(500);

// --- 模擬 UI 設定 ---
var MOCK_SETTINGS = {
    "Exchange_PriceGear": 5,        // 測試目標檔位 (可修改為 -5 到 +5)
    "Exchange_FollowLowest": false   // 測試是否跟隨最低價 (true/false)
};

// 資源路徑
var debugDir = "/mnt/windows/BstSharedFolder/DebugImg/";
var itemJsonPath = debugDir + "item.json";
var interfaceJsonPath = debugDir + "InterfaceConfigs.json";
var closeBtnPath = debugDir + "Btn_Item_Close.png";

// --- 獨立工具函數 (不依賴 CommonUtils) ---
function getRealPoint(x, y) {
    var dw = device.width;
    var dh = device.height;
    if (dw > dh) {
        return { x: Math.round(x / 900 * dh), y: Math.round(y / 1600 * dw) };
    } else {
        return { x: Math.round(x / 900 * dw), y: Math.round(y / 1600 * dh) };
    }
}

function compatClick(x, y, label) {
    var p = getRealPoint(x, y);
    console.log("👉 [" + (label || "點擊") + "] Design: " + x + "," + y + " -> Real: " + p.x + "," + p.y);
    click(p.x, p.y);
}

function offsetClick(visualX, visualY, label) {
    var designX = Math.round(visualX * (900 / 506.25));
    var designY = Math.round(visualY * (1600 / 900));
    compatClick(designX, designY, label);
}

function isImageVisible(screen, imgPath, threshold, region) {
    if (!files.exists(imgPath)) {
        console.error("找不到圖片: " + imgPath);
        return null;
    }
    var img = images.read(imgPath);
    if (!img) return null;
    var options = { threshold: threshold || 0.85 };
    if (region) options.region = region;
    var p = images.findImage(screen, img, options);
    img.recycle();
    return p;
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
            f.parsedPoints.push({ dx: f.points[j][0], dy: f.points[j][1], r: (pc >> 16) & 0xFF, g: (pc >> 8) & 0xFF, b: pc & 0xFF });
        }
    }
}

function findFeatureInClip(clipImg, featObj, threshold, driftX, driftY) {
    threshold = threshold || 15;
    driftX = (driftX !== undefined) ? driftX : 1;
    driftY = (driftY !== undefined) ? driftY : 0;
    var w = clipImg.getWidth(), h = clipImg.getHeight(), cx = featObj.baseX, cy = featObj.baseY;
    for (var baseOy = -driftY; baseOy <= driftY; baseOy++) {
        for (var baseOx = -driftX; baseOx <= driftX; baseOx++) {
            var x = cx + baseOx, y = cy + baseOy;
            if (x < 0 || x >= w || y < 0 || y >= h) continue;
            var c = images.pixel(clipImg, x, y);
            var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
            var baseDist = Math.max(Math.abs(featObj.r - pr), Math.abs(featObj.g - pg), Math.abs(featObj.b - pb));
            if (baseDist > threshold) continue;
            var allPointsMatched = true;
            for (var i = 0; i < featObj.parsedPoints.length; i++) {
                var pt = featObj.parsedPoints[i], px = x + pt.dx, py = y + pt.dy;
                if (px < 0 || px >= w || py < 0 || py >= h) { allPointsMatched = false; break; }
                var pMatch = false;
                for (var oy = -1; oy <= 1; oy++) {
                    for (var ox = -1; ox <= 1; ox++) {
                        var nx = px + ox, ny = py + oy;
                        if (nx >= 0 && nx < w && ny >= 0 && ny < h) {
                            var ptC = images.pixel(clipImg, nx, ny);
                            var ptR = (ptC >> 16) & 0xFF, ptG = (ptC >> 8) & 0xFF, ptB = ptC & 0xFF;
                            if (Math.max(Math.abs(pt.r - ptR), Math.abs(pt.g - ptG), Math.abs(pt.b - ptB)) <= threshold) pMatch = true;
                        }
                    }
                }
                if (!pMatch) { allPointsMatched = false; break; }
            }
            if (allPointsMatched) return true;
        }
    }
    return false;
}

function testFindTargetItem() {
    var configPath = interfaceJsonPath;
    if (!files.exists(configPath)) { console.log("找不到 InterfaceConfigs.json"); return null; }
    var uiConfigData = JSON.parse(files.read(configPath));
    var targetPanel = uiConfigData["ExchangeBackpackPanel"];
    if (!targetPanel) { console.log("找不到面板 ExchangeBackpackPanel"); return null; }
    
    var searchRegions = targetPanel.searchRegions;
    var gridConfig = targetPanel.gridConfig;
    var gridFeature = targetPanel.gridFeature;

    var gColor = colors.parseColor(gridFeature.firstColor);
    var gR = (gColor >> 16) & 0xFF, gG = (gColor >> 8) & 0xFF, gB = gColor & 0xFF;
    var parsedGridPoints = [];
    for (var i = 0; i < gridFeature.points.length; i++) {
        var pC = colors.parseColor(gridFeature.points[i][2]);
        parsedGridPoints.push({ dx: gridFeature.points[i][0], dy: gridFeature.points[i][1], r: (pC >> 16) & 0xFF, g: (pC >> 8) & 0xFF, b: pC & 0xFF });
    }

    if (!files.exists(itemJsonPath)) { console.log("找不到 item.json 路徑: " + itemJsonPath); return null; }
    var db = JSON.parse(files.read(itemJsonPath));
    var targetItemName = "聖光銀幣";
    var targetItemData = null;
    for (var k in db.items) {
        if (db.items[k].name_zh === targetItemName || db.items[k].name === targetItemName) {
            targetItemData = db.items[k]; break;
        }
    }
    if (!targetItemData) { console.log("資料庫無此物品"); return null; }
    
    var rarityKey = targetItemData.features.rarity;
    var rarityFeatureObj = null;
    if (db.ui_features && db.ui_features.rarity_features) {
        for (var rk in db.ui_features.rarity_features) {
            if (rk.indexOf(rarityKey) >= 0 && rk.indexOf("Item_") >= 0) { rarityFeatureObj = db.ui_features.rarity_features[rk]; break; }
        }
    }
    
    var itemPoints = targetItemData.features.item_icon;
    var basePoint = itemPoints[0];
    var itemFeatureObj = { name: targetItemName, baseX: basePoint.x, baseY: basePoint.y, firstColor: basePoint.color, points: [] };
    for (var p = 1; p < itemPoints.length; p++) {
        itemFeatureObj.points.push([ itemPoints[p].x - basePoint.x, itemPoints[p].y - basePoint.y, itemPoints[p].color ]);
    }
    parseFeatureList([itemFeatureObj].concat(rarityFeatureObj ? [rarityFeatureObj] : []));

    var originalImg = captureScreen();
    var fx = 506.25 / originalImg.getWidth(), fy = 900 / originalImg.getHeight();
    var img = images.scale(originalImg, fx, fy);
    
    // --- 網格掃描核心 ---
    function checkGridFeature(x, y) {
        var baseMatched = false;
        for (var by = -1; by <= 1; by++) {
            for (var bx = -1; bx <= 1; bx++) {
                var nx = x + bx, ny = y + by;
                if (nx >= 0 && nx < img.getWidth() && ny >= 0 && ny < img.getHeight()) {
                    var c = images.pixel(img, nx, ny);
                    var pr = (c >> 16) & 0xFF, pg = (c >> 8) & 0xFF, pb = c & 0xFF;
                    if (Math.max(Math.abs(gR - pr), Math.abs(gG - pg), Math.abs(gB - pb)) <= 15) { baseMatched = true; x = nx; y = ny; break; }
                }
            }
            if (baseMatched) break;
        }
        if (!baseMatched) return false;
        
        for (var i = 0; i < parsedGridPoints.length; i++) {
            var pt = parsedGridPoints[i], px = x + pt.dx, py = y + pt.dy;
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
                    firstMatch = { x: Math.round(sumX / validPoints.length), y: Math.round(sumY / validPoints.length) };
                    break;
                }
            }
            if (firstMatch) break;
        }
        if (firstMatch) break;
    }

    if (!firstMatch) {
        console.error("無法在畫面中找到任何物品網格特徵點！");
        img.recycle(); originalImg.recycle();
        return null;
    }

    var matches = [];
    for (var r = 0; r < gridConfig.rows; r++) {
        for (var c = 0; c < gridConfig.columns; c++) {
            var ex = firstMatch.x + c * gridConfig.spacingX;
            var ey = firstMatch.y + r * gridConfig.spacingY;
            if (ex >= 0 && ey >= 0 && ex < img.getWidth() && ey < img.getHeight()) {
                matches.push({x: ex, y: ey, row: r, col: c});
            }
        }
    }
    console.log("成功鎖定網格，準備比對特徵...");

    var foundCoord = null;
    for (var i = 0; i < matches.length; i++) {
        var p = matches[i];
        var left = p.x + gridFeature.clipOffsetX;
        var top = p.y + gridFeature.clipOffsetY;
        if (left < 0) left = 0; if (top < 0) top = 0;
        var right = left + 68; var bottom = top + 68;
        if (right > img.getWidth()) right = img.getWidth();
        if (bottom > img.getHeight()) bottom = img.getHeight();
        
        var clipImg = images.clip(img, left, top, right - left, bottom - top);
        
        var rarityMatch = !rarityFeatureObj || findFeatureInClip(clipImg, rarityFeatureObj, 25, 1, 1);
        if (rarityMatch) {
            if (findFeatureInClip(clipImg, itemFeatureObj, 20, 2, 2)) {
                // 直接回傳除以 fx, fy 後的真實(Design)座標，與 TestExchangeDetection.js 完全一致
                foundCoord = { x: Math.round((left + 34) / fx), y: Math.round((top + 34) / fy) };
                clipImg.recycle();
                break;
            }
        }
        clipImg.recycle();
    }
    
    img.recycle(); originalImg.recycle();
    return foundCoord;
}

// -------------------------------------------------------------
// 測試主流程
console.log("開始測試尋找 聖光銀幣 並執行上架流程...");
var foundCoord = testFindTargetItem();

if (foundCoord) {
    console.log("🎉 成功找到目標物品，真實點擊座標: (" + foundCoord.x + ", " + foundCoord.y + ")");
    
    var panelOpened = false;
    for (var retry = 0; retry < 3; retry++) {
        // 直接使用 compatClick 點擊真實座標，不再透過 offsetClick 轉換
        compatClick(foundCoord.x, foundCoord.y, "選擇聖光銀幣");
        sleep(1000);
        
        var scr = captureScreen();
        var fx = 506.25 / scr.getWidth();
        var fy = 900 / scr.getHeight();
        var simg = images.scale(scr, fx, fy);
        var closeBtnVisible = isImageVisible(simg, closeBtnPath, 0.85, [435, 42, 68, 76]);
        simg.recycle();
        scr.recycle();
        
        if (closeBtnVisible) {
            console.log("面板已成功開啟！");
            panelOpened = true;
            break;
        } else {
            console.log("未偵測到物品面板，準備重試 (" + (retry + 1) + "/3)...");
            sleep(1000);
            var res = testFindTargetItem();
            if (res) foundCoord = res;
        }
    }

    if (!panelOpened) {
        console.log("連續 3 次點擊物品失敗，跳過上架測試。");
        exit();
    }
    
    console.log("開始設定價格與數量...");
    var scr = captureScreen();
    var fx = 506.25 / scr.getWidth();
    var fy = 900 / scr.getHeight();
    var simg = images.scale(scr, fx, fy);
    
    // + 號特徵檢查 (求購狀態)
    var isDemand = false;
    var plusPt = images.findMultiColors(simg, "#C03D53", [[0, 8, "#C03E55"]], {
        region: [256, 276, 9, 15],
        threshold: 20
    });
    if (plusPt) isDemand = true;
    console.log("🔍 偵測特徵 [求購狀態 (+號)] 結果: " + isDemand);
    
    var targetGear = MOCK_SETTINGS.Exchange_PriceGear;
    var followLowestTarget = MOCK_SETTINGS.Exchange_FollowLowest;

    if (isDemand) {
        console.log("當前為求購狀態 (標準價+1檔)");
        if (targetGear <= 0) {
            console.log("⚠️ 求購狀態不允許設定 <= 0 檔位，中斷上架！");
            simg.recycle(); scr.recycle();
            console.log("執行中斷退出流程 (退回主畫面)...");
            back(); sleep(1000);
            back(); sleep(1000);
            console.log("此為測試腳本，在此結束！");
            exit();
        }
    }

    // 跟隨最低價按鈕檢測
    var isFollowChecked = false;
    var followPt = images.findMultiColors(simg, "#63B0FE", [[9, 15, "#60AEFB"]], {
        region: [52, 560, 33, 29],
        threshold: 20
    });
    if (followPt) isFollowChecked = true;
    console.log("🔍 偵測特徵 [跟隨最低價開關] 結果: " + isFollowChecked);

    var currentGear = 0;
    if (isDemand) {
        currentGear = 1;
    } else if (isFollowChecked) {
        currentGear = -5;
    } else {
        currentGear = 0;
    }

    console.log("目前設定檔位: " + currentGear + ", 目標檔位: " + targetGear);

    // 切換跟隨最低價狀態
    if (isFollowChecked !== followLowestTarget) {
        compatClick(65, 566, "切換跟隨最低價");
        sleep(500);
        
        // 再次截圖確認切換結果
        var checkScr = captureScreen();
        var checkSimg = images.scale(checkScr, fx, fy);
        var newFollowPt = images.findMultiColors(checkSimg, "#63B0FE", [[9, 15, "#60AEFB"]], {
            region: [52, 560, 33, 29],
            threshold: 20
        });
        var newFollowChecked = !!newFollowPt;
        checkSimg.recycle();
        checkScr.recycle();
        
        if (newFollowChecked !== followLowestTarget) {
            console.log("⚠️ 點擊跟隨最低價後狀態未能切換成功，可能受到 UI 延遲或其他因素影響。");
        } else {
            console.log("✅ 跟隨最低價狀態已切換為: " + newFollowChecked);
            isFollowChecked = newFollowChecked;
        }
        
        if (isFollowChecked) {
            if (isDemand) currentGear = 1; else currentGear = -5;
        } else {
            if (isDemand) currentGear = 1; else currentGear = 0;
        }
        console.log("切換跟隨最低價後，目前檔位推算為: " + currentGear);
    }

    // 價格調整
    var diff = targetGear - currentGear;
    if (diff > 0) {
        console.log("需加價 " + diff + " 次");
        for (var k = 0; k < diff; k++) {
            compatClick(725, 610, "加價");
            sleep(200);
        }
    } else if (diff < 0) {
        var absDiff = Math.abs(diff);
        console.log("需減價 " + absDiff + " 次");
        for (var k = 0; k < absDiff; k++) {
            compatClick(165, 610, "減價");
            sleep(200);
        }
    }
    
    // 數量 MAX
    console.log("點擊 MAX 被註解，僅上架 1 個測試");
    // compatClick(813, 710, "最大數量");
    // sleep(500);

    // 確認上架
    compatClick(450, 1376, "確認上架");
    sleep(1000);
    
    var scr2 = captureScreen();
    var simg2 = images.scale(scr2, fx, fy);
    if (!isImageVisible(simg2, closeBtnPath, 0.85, [435, 42, 68, 76])) {
        console.log("測試完成：上架成功！");
    } else {
        console.log("上架可能有誤，面板未關閉");
    }
    simg2.recycle(); scr2.recycle();
    simg.recycle(); scr.recycle();
    console.log("測試結束，停留在當前畫面。");
} else {
    console.log("畫面上目前找不到 聖光銀幣");
}
