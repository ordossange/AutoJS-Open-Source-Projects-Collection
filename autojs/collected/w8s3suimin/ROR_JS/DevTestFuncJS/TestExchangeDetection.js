// ============================================================================
// [測試腳本] 測試自動交易面板識別、空位偵測與物品特徵驗證 (100% 獨立運行版本)
// ============================================================================

if (!requestScreenCapture()) {
    toastLog("請求截圖權限失敗");
    exit();
}
toastLog("截圖權限獲取成功，開始測試自動交易偵測邏輯...");
sleep(500);

// 資源路徑 (獨立腳本固定讀取模擬器共享資料夾，請確認測試圖片與 item.json 均在此目錄下)
var debugDir = "/mnt/windows/BstSharedFolder/DebugImg/";
var emptyIconPath = debugDir + "empty_item_icon.png";
var exchangePanelIconPath = debugDir + "Exchange_Panel.png";
var itemJsonPath = debugDir + "item.json";

// --- Helper: OCR ---
function getOcrFunction() {
    if (typeof paddle !== "undefined" && paddle.ocrText) return function (img) { return paddle.ocrText(img); };
    if (typeof $paddle !== "undefined" && $paddle.ocrText) return function (img) { return $paddle.ocrText(img); };
    if (typeof $gmlkit !== "undefined") return function (img) { return $gmlkit.ocr(img, "en"); };
    if (typeof gmlkit !== "undefined") return function (img) { return gmlkit.ocr(img, "en"); };
    if (typeof ocr !== "undefined" && ocr.recognizeText) return function (img) { return ocr.recognizeText(img); };
    if (typeof $ocr !== "undefined" && $ocr.recognizeText) return function (img) { return $ocr.recognizeText(img); };
    if (typeof ocr !== "undefined" && ocr.detect) return function(img) {
        var res = ocr.detect(img);
        if (res && res.length > 0) return res.map(function(r) { return r.label || r.text || ""; }).join("");
        return "";
    };
    return function () { return ""; };
}
var ocrFn = getOcrFunction();

// --- 測試 1: 面板判定 ---
console.log("=== 測試 1: 面板判定 ===");
function testCheckCurrentPanel() {
    var originalImg = captureScreen();
    var fx = 506.25 / originalImg.getWidth();
    var fy = 900 / originalImg.getHeight();
    var img = images.scale(originalImg, fx, fy);
    
    var clip1 = images.clip(img, 229, 512, 48, 29);
    var scale1 = images.scale(clip1, 2, 2);
    var text1 = ocrFn(scale1) + "";
    console.log("OCR 背包區域結果: " + text1);
    scale1.recycle(); clip1.recycle();
    if (text1.indexOf("背") >= 0 || text1.indexOf("包") >= 0) {
        img.recycle(); originalImg.recycle();
        return "背包";
    }
    
    var clip2 = images.clip(img, 229, 229, 47, 24);
    var scale2 = images.scale(clip2, 2, 2);
    var text2 = ocrFn(scale2) + "";
    console.log("OCR 出售區域結果: " + text2);
    scale2.recycle(); clip2.recycle();
    if (text2.indexOf("出") >= 0 || text2.indexOf("售") >= 0) {
        img.recycle(); originalImg.recycle();
        return "出售";
    }

    var exchangeImg = files.exists(exchangePanelIconPath) ? images.read(exchangePanelIconPath) : null;
    if (exchangeImg) {
        var clip3 = images.clip(img, 91, 96, 63, 90);
        var m = images.findImage(clip3, exchangeImg, { threshold: 0.8 });
        console.log("找圖 交易所圖標結果: " + (m ? ("找到於 " + m.x + ", " + m.y) : "未找到"));
        clip3.recycle(); exchangeImg.recycle();
        if (m) {
            img.recycle(); originalImg.recycle();
            return "交易所";
        }
    } else {
        console.log("⚠️ 無法讀取 " + exchangePanelIconPath);
    }
    
    img.recycle(); originalImg.recycle();
    return null;
}
console.log("判定結果：" + testCheckCurrentPanel());
console.log("-----------------------------------------");

// --- 測試 2: 空位偵測 ---
console.log("=== 測試 2: 空位偵測 ===");
function testFindEmptySlots() {
    var originalImg = captureScreen();
    var fx = 506.25 / originalImg.getWidth();
    var fy = 900 / originalImg.getHeight();
    var img = images.scale(originalImg, fx, fy);
    
    var emptyIcon = files.exists(emptyIconPath) ? images.read(emptyIconPath) : null;
    var emptySlots = [];
    
    if (emptyIcon) {
        var regions = [ [17, 355, 88, 453], [258, 355, 87, 453] ];
        for (var r = 0; r < regions.length; r++) {
            var reg = regions[r];
            var startY = reg[1];
            var endY = reg[1] + reg[3];
            while (startY < endY) {
                // 限制單次視野高度，強迫由上往下尋找，避免直接回傳底部的最佳匹配
                var h_clip = emptyIcon.getHeight() + 40;
                if (startY + h_clip > endY) h_clip = endY - startY;
                if (h_clip < emptyIcon.getHeight()) break;
                
                var clip = images.clip(img, reg[0], startY, reg[2], h_clip);
                var m = images.findImage(clip, emptyIcon, { threshold: 0.8 });
                clip.recycle();
                if (m) {
                    var cx = reg[0] + m.x + emptyIcon.getWidth()/2;
                    var cy = startY + m.y + emptyIcon.getHeight()/2;
                    emptySlots.push({ x: cx, y: cy });
                    var realX = Math.round(cx / fx);
                    var realY = Math.round(cy / fy);
                    console.log("找到空位: Aspect(" + Math.round(cx) + ", " + Math.round(cy) + ") -> 實體座標(" + realX + ", " + realY + ")");
                    startY = startY + m.y + 110;
                } else {
                    startY += 30;
                }
            }
        }
        emptyIcon.recycle();
    } else {
        console.log("⚠️ 找不到 " + emptyIconPath);
    }
    img.recycle();
    originalImg.recycle();
    
    console.log("總共偵測到 " + emptySlots.length + " 個空位");
    if (emptySlots.length > 0) {
        emptySlots.sort(function(a, b) {
            if (Math.abs(a.y - b.y) > 20) return b.y - a.y;
            return b.x - a.x;
        });
        var realX = Math.round(emptySlots[0].x / fx);
        var realY = Math.round(emptySlots[0].y / fy);
        console.log("最右下角的空位中心實體座標: (" + realX + ", " + realY + ")");
    }
}
testFindEmptySlots();
console.log("-----------------------------------------");

// --- 測試 3: 物品尋找 ---
console.log("=== 測試 3: 物品尋找 (聖光銀幣) ===");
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

function testFindItem() {
    var configPath = debugDir + "InterfaceConfigs.json";
    if (!files.exists(configPath)) { console.log("找不到 InterfaceConfigs.json"); return; }
    var uiConfigData = JSON.parse(files.read(configPath));
    var targetPanel = uiConfigData["ExchangeBackpackPanel"];
    if (!targetPanel) { console.log("找不到面板 ExchangeBackpackPanel"); return; }
    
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

    if (!files.exists(itemJsonPath)) { console.log("找不到 item.json 路徑: " + itemJsonPath); return; }
    var db = JSON.parse(files.read(itemJsonPath));
    var targetItemName = "聖光銀幣";
    var targetItemData = null;
    for (var k in db.items) {
        if (db.items[k].name_zh === targetItemName || db.items[k].name === targetItemName) {
            targetItemData = db.items[k]; break;
        }
    }
    if (!targetItemData) { console.log("資料庫無此物品"); return; }
    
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
        return;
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
    console.log("成功鎖定網格，畫面共有 " + matches.length + " 格物品。準備比對特徵...");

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
                foundCoord = { x: Math.round((left + 34)/fx), y: Math.round((top + 34)/fy) };
                clipImg.recycle();
                break;
            }
        }
        clipImg.recycle();
    }
    
    img.recycle(); originalImg.recycle();
    
    if (foundCoord) console.log("🎉 成功找到 " + targetItemName + "，真實螢幕點擊座標: (" + foundCoord.x + ", " + foundCoord.y + ")");
    else console.log("畫面上目前找不到 " + targetItemName);
}
testFindItem();
console.log("=== 測試結束 ===");
