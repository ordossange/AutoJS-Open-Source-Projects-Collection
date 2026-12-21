module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var _isApkMode = context.isApkMode;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        var PathResolver = require("../Utils/PathResolver.js");
        CommonUtils.init(context);

        var PO_PRICE_ICON = "PO_Price.png";  // 價格圖標 (金幣)
        var PO_POINT_ICON = "PO_Point.png";  // 積分圖標 (星星)
        var PO_SOLD_ICON = "PO_SOLD.png";    // 已售完圖標

        var global_points = [0, 0, 0, 0]; // 存儲四個任務格子的積分值
        var global_bestIdx = -1;         // 存儲 CP 值最高的任務索引
        var tryCounts = [0, 0, 0, 0];     // 記錄每個商品的嘗試購買次數
        var shielded = [false, false, false, false]; // 記錄每個商品的屏蔽狀態

        /**
         * 獲取並排序圖標位置
         * 先按 Y 軸 (上下列) 排序，再按 X 軸 (左右) 排序，確保格子順序為 1->2->3->4
         */
        function getSortedAnchors(img, iconName, region) {
            // 💡 統一透過 PathResolver 處理路徑與回退機制
            var fullPath = iconName.indexOf("/") >= 0 ? iconName : PathResolver.getImagePath(iconName);

            if (!files.exists(fullPath)) {
                appendLog("❌ 找不到模板圖片: " + fullPath, true);
                return [];
            }

            var icon = images.read(fullPath);
            if (!icon) {
                appendLog("❌ 圖片讀取失敗(格式可能不支援): " + fullPath, true);
                return [];
            }

            try {
                // 執行比對
                var options = { threshold: 0.8, max: 10 };
                if (region) options.region = region;
                var matches = images.matchTemplate(img, icon, options);
                var result = [];
                if (matches && matches.matches) {
                    result = matches.matches.map(m => ({ x: m.point.x, y: m.point.y }));
                }
                icon.recycle();

                // 排序邏輯：20 像素內的 Y 軸偏差視為同一行
                return result.sort((a, b) => (Math.abs(a.y - b.y) < 20) ? a.x - b.x : a.y - b.y);
            } catch (e) {
                if (icon) icon.recycle();
                appendLog("❌ matchTemplate 執行錯誤: " + e.message, true);
                return [];
            }
        }



        /**
         * 數字鍵盤輸入數量
         */
        function inputQuantity(targetQty) {
            var numPadPos = {
                "1": [190, 635], "2": [450, 635], "3": [710, 635],
                "4": [190, 735], "5": [450, 735], "6": [710, 735],
                "7": [190, 835], "8": [450, 835], "9": [710, 835],
                "0": [450, 935], "清空": [190, 935], "確定": [660, 1080]
            };
            var str = targetQty.toString();
            for (var i = 0; i < str.length; i++) {
                var key = str[i];
                CommonUtils.compatClick(numPadPos[key][0], numPadPos[key][1], "數字" + key);
                sleep(300);
            }
            CommonUtils.compatClick(numPadPos["確定"][0], numPadPos["確定"][1], "確定");
            sleep(800);
        }

        // ==========================================
        // 核心邏輯狀態機
        // ==========================================
        var SCRIPT_STATE = "CHECK_INIT";
        var hasUploadedCrystal = false;
        var findOrderBtnCount = 0;
        var analyzePriceCount = 0;

        function attemptScanCrystal(screenObj) {
            if (hasUploadedCrystal) return;
            var crystalClip = null;
            var grayImg = null;
            var scaledImg = null;
            try {
                crystalClip = images.clip(screenObj, 251, 592, 142, 22);
                grayImg = images.grayscale(crystalClip);
                scaledImg = images.scale(grayImg, 3, 3); // 放大 3 倍以提升辨識率

                var ocrFn = null;
                if (typeof ocr !== "undefined" && ocr.detect) {
                    ocrFn = function(img) {
                        try {
                            var res = ocr.detect(img);
                            if (!res) return "";
                            if (typeof res === "string") return res;
                            if (Array.isArray(res)) return res.map(function(item) { return item.text || item.label || item.words || ""; }).join(" ");
                            if (res.toArray) return res.toArray().map(function(item) { return item.text || String(item); }).join(" ");
                        } catch (e) {}
                        return "";
                    };
                } else {
                    if (typeof paddle !== "undefined" && paddle.ocrText) ocrFn = function (img) { return paddle.ocrText(img); };
                    else if (typeof $paddle !== "undefined" && $paddle.ocrText) ocrFn = function (img) { return $paddle.ocrText(img); };
                    else if (typeof $gmlkit !== "undefined") ocrFn = function (img) { return $gmlkit.ocr(img, "en"); };
                    else if (typeof gmlkit !== "undefined") ocrFn = function (img) { return gmlkit.ocr(img, "en"); };
                    else if (typeof ocr !== "undefined" && ocr.recognizeText) ocrFn = function (img) { return ocr.recognizeText(img); };
                    else if (typeof $ocr !== "undefined" && $ocr.recognizeText) ocrFn = function (img) { return $ocr.recognizeText(img); };
                }

                if (ocrFn) {
                    var text = ocrFn(scaledImg);
                    if (!text) text = "";
                    if (typeof text !== "string") {
                        if (typeof text.text === "string") text = text.text;
                        else if (Array.isArray(text)) text = text.map(item => (item && item.text) ? item.text : String(item)).join(" ");
                    }
                    
                    if (text) {
                        text = text.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                        var crystalStr = text.split("/")[0].replace(/,/g, "").trim();
                        var crystalCount = parseInt(crystalStr);
                        if (!isNaN(crystalCount) && crystalCount > 0) {
                            appendLog("💎 讀取到角色水晶: " + crystalCount);
                            var progressTemp = storage.get("ProgressTemp", null);
                            if (progressTemp && progressTemp.charIndex !== null && progressTemp.charIndex !== undefined) {
                                var authCode = storage.get("Auth_Code", "");
                                if (authCode) {
                                    var SERVER_NAMES = [
                                        "金玉滿堂", "傾城之戰", "皇后大道", "普隆德拉", "雲之彼端", "世界之樹",
                                        "群星之海", "初心相擁", "星夢奇緣", "諸神詠嘆", "重生之境", "南門之約"
                                    ];
                                    var sId = progressTemp.serverId; 
                                    var serverName = SERVER_NAMES[sId - 1] || "未知伺服器";
                                    var gameAccount = progressTemp.account || "未知帳號";
                                    var charSlot = progressTemp.charIndex;
                                    
                                    var SupabaseAPI = require("../Utils/SupabaseAPI.js");
                                    hasUploadedCrystal = true; // 標記為已啟動上傳
                                    threads.start(function() {
                                        try {
                                            var isSuccess = SupabaseAPI.updateCharacterCrystal(authCode, gameAccount, serverName, charSlot, crystalCount);
                                            if (isSuccess) {
                                                appendLog("✅ 角色水晶數量已即時同步至雲端！");
                                            } else {
                                                appendLog("⚠️ 角色水晶數量雲端同步失敗，請檢查網路或日誌。");
                                            }
                                        } catch (errInner) {
                                            appendLog("⚠️ 執行緒內上傳發生例外: " + errInner);
                                        }
                                    });
                                }
                            }
                        } else if (!isNaN(crystalCount) && crystalCount === 0) {
                            appendLog("⚠️ 掃描到水晶為 0，可能為辨識錯誤，為保護資料庫防覆蓋，不進行上傳。");
                        }
                    }
                }
            } catch(e) {
                appendLog("⚠️ 掃描水晶發生錯誤: " + e.message);
            } finally {
                if (crystalClip) crystalClip.recycle();
                if (grayImg) grayImg.recycle();
                if (scaledImg) scaledImg.recycle();
            }
        }

        appendLog("🚀 商會模組任務啟動");

        try {
            while (true) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen(); // 取得 506.25x900 的縮放截圖
                if (!screen) { sleep(400); continue; }

                switch (SCRIPT_STATE) {
                    case "CHECK_INIT":
                        // 確保在主畫面並開啟功能清單
                        if (CommonUtils.openGameplayPanel("玩法")) {
                            SCRIPT_STATE = "ENTER_ORDER_PANEL";
                        }
                        break;

                    case "ENTER_ORDER_PANEL":
                        // 檢查是否已在商會訂單面板
                        if (CommonUtils.isImageVisible(screen, "PO_Panel.png", 0.8)) {
                            findOrderBtnCount = 0;
                            analyzePriceCount = 0;
                            if (CommonUtils.isImageVisible(screen, "PO_Finish_Reward.png", 0.9)) {
                                appendLog("🎉 任務已完成(待領取)，領取獎勵...");
                                CommonUtils.compatClick(825, 385, "領取獎勵"); sleep(1500);
                                CommonUtils.returnToMainScreen();
                                if (screen) screen.recycle();
                                return;
                            } else if (CommonUtils.isImageVisible(screen, "PO_Finished.png", 0.9)) {
                                appendLog("✅ 任務已完成，回到主畫面...");
                                CommonUtils.returnToMainScreen();
                                if (screen) screen.recycle();
                                return;
                            } else if (CommonUtils.isImageVisible(screen, "PO_Todo.png", 0.9)) {
                                appendLog("⏳ 任務未完成，開始掃描積分...");
                                SCRIPT_STATE = "SCAN_POINTS";
                            }
                        } else {
                            // 點擊商會訂單入口
                            var p = CommonUtils.isImageVisible(screen, "Btn_Purchase_Order.png", 0.8);
                            if (p) {
                                findOrderBtnCount++;
                                if (findOrderBtnCount > 8) {
                                    appendLog("⚠️ [CHECKCASE] 卡在點擊商會訂單按鈕階段，重新初始化...");
                                    findOrderBtnCount = 0;
                                    SCRIPT_STATE = "CHECK_INIT";
                                } else {
                                    CommonUtils.offsetClick(p.x + 40, p.y + 40, "點擊商會訂單"); sleep(2000);
                                }
                            } else {
                                findOrderBtnCount++;
                                if (findOrderBtnCount > 4) {
                                    appendLog("⚠️ [CHECKCASE] 尋找商會訂單按鈕失敗超過8次，確認是否未按到玩法按鈕，重新初始化...");
                                    findOrderBtnCount = 0;
                                    SCRIPT_STATE = "CHECK_INIT";
                                } else {
                                    CommonUtils.compatSwipe(887, 850, 887, 600, 300, "滑動找商會按鈕"); sleep(1000);
                                }
                            }
                        }
                        break;

                    case "SCAN_POINTS":
                        // 💡 限制搜尋星星的範圍在 Y 軸 300 到 520 之間，防止其他雜訊圖標干擾 (適用於發貨區)
                        var ptAnchors = getSortedAnchors(screen, PO_POINT_ICON, [0, 300, screen.width, 220]);
                        if (ptAnchors.length >= 4) {
                            var ocrFn = null;
                            try {
                                if (typeof paddle !== "undefined" && paddle.ocrText) ocrFn = function (img) { return paddle.ocrText(img); };
                                else if (typeof $paddle !== "undefined" && $paddle.ocrText) ocrFn = function (img) { return $paddle.ocrText(img); };
                                else if (typeof $gmlkit !== "undefined") ocrFn = function (img) { return $gmlkit.ocr(img, "en"); };
                                else if (typeof gmlkit !== "undefined") ocrFn = function (img) { return gmlkit.ocr(img, "en"); };
                                else if (typeof ocr !== "undefined" && ocr.recognizeText) ocrFn = function (img) { return ocr.recognizeText(img); };
                                else if (typeof $ocr !== "undefined" && $ocr.recognizeText) ocrFn = function (img) { return $ocr.recognizeText(img); };
                            } catch (e) { }

                            if (!ocrFn) ocrFn = function () { return ""; };

                            // 💡 限制只取前 4 個最上方的積分圖標
                            ptAnchors.slice(0, 4).forEach((anchor, i) => {
                                // 💡 採用 OCR_Test 中針對 PO_Point1 實測最完美的優化裁剪參數
                                var clipX = anchor.x + 24;
                                var clipY = anchor.y;
                                var clipW = 29;
                                var clipH = 24;

                                // 防越界處理
                                if (clipX < 0) clipX = 0;
                                if (clipY < 0) clipY = 0;
                                if (clipX + clipW > screen.width) clipW = screen.width - clipX;
                                if (clipY + clipH > screen.height) clipH = screen.height - clipY;

                                var clip = images.clip(screen, clipX, clipY, clipW, clipH);

                                // 💡 採用實測 100% 辨識率的【灰階 3x 放大】前處理
                                var gray = null, scaled3 = null;
                                var recognizedText = "";
                                try {
                                    gray = images.grayscale(clip);
                                    scaled3 = images.scale(gray, 3, 3);
                                    var r = ocrFn(scaled3);

                                    var text = "";
                                    if (typeof r === "string") text = r;
                                    else if (r && typeof r.text === "string") text = r.text;
                                    else if (Array.isArray(r)) text = r.map(item => (item && item.text) ? item.text : String(item)).join(" ");

                                    text = text.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                                    var nums = text.match(/\d+/g);
                                    recognizedText = nums ? nums.join("") : "";
                                } catch (err) {
                                    appendLog("⚠️ 積分 OCR 過程發生錯誤: " + err.message);
                                } finally {
                                    if (gray) gray.recycle();
                                    if (scaled3) scaled3.recycle();
                                }

                                global_points[i] = parseInt(recognizedText) || 0;
                                clip.recycle();
                            });
                            appendLog("📈 最終積分序列: " + JSON.stringify(global_points));
                            SCRIPT_STATE = "ANALYZE_PRICE";
                        }
                        break;

                    case "ANALYZE_PRICE":
                        // 進入快速購買面板，分析物價並尋找 CP 值最高的商品
                        CommonUtils.compatClick(830, 475, "快速購買"); sleep(1500);
                        CommonUtils.compatSwipe(473, 550, 473, 1000, 300, "重置滾動到頂部"); sleep(1500);
                        var finalPrices = [99999, 99999, 99999, 99999]; // 存儲四種商品的價格
                        var finalOwned = [0, 0, 0, 0];                   // 存儲已擁有數量
                        var finalAnchors = [null, null, null, null];     // 存儲座標錨點

                        // --- 第一階段：掃描上方兩個商品 ---
                        var screen1 = CommonUtils.getResizedScreen();

                        // ===== 掃描水晶總量並上傳至 SUPABASE =====
                        attemptScanCrystal(screen1);

                        var prAnchors1 = getSortedAnchors(screen1, PO_PRICE_ICON);
                        var soldAnchors1 = getSortedAnchors(screen1, PO_SOLD_ICON);
                        var allAnchors1 = [];
                        prAnchors1.forEach(a => allAnchors1.push({ x: a.x, y: a.y, isSold: false }));
                        soldAnchors1.forEach(a => allAnchors1.push({ x: a.x, y: a.y, isSold: true }));
                        allAnchors1.sort((a, b) => (Math.abs(a.y - b.y) < 20) ? a.x - b.x : a.y - b.y);

                        var filteredAnchors1 = [];
                        if (allAnchors1.length > 0) filteredAnchors1.push(allAnchors1[0]);
                        for (var i = 1; i < allAnchors1.length; i++) {
                            if (Math.abs(allAnchors1[i].y - filteredAnchors1[filteredAnchors1.length - 1].y) > 20) {
                                filteredAnchors1.push(allAnchors1[i]);
                            }
                        }

                        if (filteredAnchors1.length >= 2) {
                            for (var i = 0; i < 2; i++) {
                                finalAnchors[i] = filteredAnchors1[i];
                                if (!filteredAnchors1[i].isSold) {
                                    // 裁切價格區域 (金幣圖標往右 68, 往下 1)
                                    var clip = images.clip(screen1, filteredAnchors1[i].x + 68, filteredAnchors1[i].y + 1, 55, 22);
                                    finalPrices[i] = parseInt(CommonUtils.recognizePriceOCR(clip)) || 99999; clip.recycle();
                                    // 裁切「已擁有」數量區域 (固定 X 座標 357)
                                    var clipOwn = images.clip(screen1, 357, filteredAnchors1[i].y + 26, 66, 23);
                                    finalOwned[i] = parseInt(CommonUtils.recognizePriceOCR(clipOwn)) || 0; clipOwn.recycle();
                                }
                            }
                        }
                        if (screen1) screen1.recycle();

                        // --- 第二階段：下滑掃描下方商品 ---
                        CommonUtils.compatSwipe(473, 954, 473, 354, 300, "下翻滾動"); sleep(1500);
                        var screen2 = CommonUtils.getResizedScreen();
                        
                        // ===== 第二次嘗試掃描水晶總量 (若第一階段失敗) =====
                        attemptScanCrystal(screen2);
                        var prAnchors2 = getSortedAnchors(screen2, PO_PRICE_ICON);
                        var soldAnchors2 = getSortedAnchors(screen2, PO_SOLD_ICON);
                        var allAnchors2 = [];
                        prAnchors2.forEach(a => allAnchors2.push({ x: a.x, y: a.y, isSold: false }));
                        soldAnchors2.forEach(a => allAnchors2.push({ x: a.x, y: a.y, isSold: true }));
                        allAnchors2.sort((a, b) => (Math.abs(a.y - b.y) < 20) ? a.x - b.x : a.y - b.y);

                        if (allAnchors2.length >= 3) {
                            for (var j = 0; j < 3; j++) {
                                finalAnchors[j + 1] = allAnchors2[j];
                                if (!allAnchors2[j].isSold) {
                                    // 裁切價格區域
                                    var clip = images.clip(screen2, allAnchors2[j].x + 68, allAnchors2[j].y + 1, 55, 22);
                                    finalPrices[j + 1] = parseInt(CommonUtils.recognizePriceOCR(clip)) || 99999; clip.recycle();
                                    // 裁切「已擁有」數量區域
                                    var clipOwn = images.clip(screen2, 357, allAnchors2[j].y + 26, 66, 23);
                                    finalOwned[j + 1] = parseInt(CommonUtils.recognizePriceOCR(clipOwn)) || 0; clipOwn.recycle();
                                }
                            }
                        }
                        if (screen2) screen2.recycle();

                        // --- 第三階段：計算 CP 值 (積分 / 價格) ---
                        var bestIdx = -1, maxCP = -1;
                        for (var k = 0; k < 4; k++) {
                            if (shielded[k]) continue; // 💡 排除已屏蔽的商品
                            if (finalPrices[k] > 0 && finalPrices[k] != 99999 && global_points[k] > 0) {
                                var cp = global_points[k] / finalPrices[k];
                                if (cp > maxCP) { maxCP = cp; bestIdx = k; }
                            }
                        }

                        // 執行購買行為
                        if (bestIdx !== -1) {
                            analyzePriceCount = 0;
                            global_bestIdx = bestIdx;
                            var requiredQty = Math.ceil(2000 / global_points[bestIdx]);

                            var targetIdx = -1;
                            var buyQty = 0;
                            var logMsg = "";

                            if (finalOwned[bestIdx] >= requiredQty) {
                                var buyAtLeastOne = storage.get("Purchase_AtLeastOne", false);
                                if (buyAtLeastOne) {
                                    var cheapestIdx = -1;
                                    var minPrice = 99999;
                                    for (var k = 0; k < 4; k++) {
                                        if (finalPrices[k] > 0 && finalPrices[k] < minPrice) {
                                            minPrice = finalPrices[k];
                                            cheapestIdx = k;
                                        }
                                    }
                                    if (cheapestIdx !== -1) {
                                        targetIdx = cheapestIdx;
                                        buyQty = 1;
                                        logMsg = "🛒 庫存充足，但啟用[至少購買1商品]，改採買1個最便宜商品 " + (cheapestIdx + 1) + " (價格: " + minPrice + ")";
                                    } else {
                                        appendLog("⚠️ 庫存充足，欲購買最便宜商品但未找到有效價格。");
                                    }
                                } else {
                                    appendLog("✅ 庫存充足，準備提交商品 " + (bestIdx + 1));
                                }
                            } else {
                                targetIdx = bestIdx;
                                buyQty = requiredQty - finalOwned[bestIdx];
                                logMsg = "🛒 庫存不足，需購買 " + buyQty + " 個商品 " + (bestIdx + 1);
                            }

                            // 執行實際採買與點擊動作
                            if (targetIdx !== -1 && buyQty > 0) {
                                appendLog(logMsg);
                                if (targetIdx === 0) {
                                    CommonUtils.compatSwipe(473, 550, 473, 1000, 300, "回到最上方");
                                    sleep(1500);
                                }
                                var anchor = finalAnchors[targetIdx];
                                if (anchor) {
                                    CommonUtils.offsetClick(anchor.x + 250, anchor.y + 8, "點擊數量輸入鈕"); sleep(800);
                                    inputQuantity(buyQty); sleep(1000);
                                }
                                CommonUtils.compatClick(450, 1140, "點擊購買按鈕");

                                // 💡 修正：等待購買完成階段，監控是否提示資源不足 "PO_Tight_Budget_Notice.png"
                                var budgetNoticeDetected = false;
                                for (var t = 0; t < 14; t++) {
                                    sleep(500);
                                    if (context.checkPause) context.checkPause();
                                    var checkScr = CommonUtils.getResizedScreen();
                                    if (checkScr) {
                                        if (CommonUtils.isImageVisible(checkScr, "PO_Tight_Budget_Notice.png", 0.8, [90, 480, 50, 50])) {
                                            appendLog("⚠️ 偵測到資源不足 (PO_Tight_Budget_Notice)，關閉面板並結束任務！");
                                            budgetNoticeDetected = true;
                                            checkScr.recycle();
                                            break;
                                        }
                                        checkScr.recycle();
                                    }
                                }

                                if (budgetNoticeDetected) {
                                    CommonUtils.compatClick(830, 420, "關閉快速購買"); sleep(1000);
                                    CommonUtils.returnToMainScreen();
                                    if (screen) screen.recycle();
                                    return;
                                }
                            }

                            CommonUtils.compatClick(830, 420, "關閉快速購買"); sleep(1000);
                            SCRIPT_STATE = "SUBMIT_ORDER";
                        } else {
                            // 檢查是否因為全部屏蔽導致無法計算
                            var validCount = 0;
                            var shieldCount = 0;
                            for (var k = 0; k < 4; k++) {
                                if (global_points[k] > 0) {
                                    validCount++;
                                    if (shielded[k]) shieldCount++;
                                }
                            }
                            if (validCount > 0 && shieldCount >= validCount) {
                                appendLog("❌ 所有可購買商品皆已嘗試且失敗（或被屏蔽），判定商會任務失敗！", true);
                                CommonUtils.compatClick(830, 420, "關閉快速購買"); sleep(1000);
                                CommonUtils.returnToMainScreen();
                                if (screen) screen.recycle();
                                return;
                            }

                            analyzePriceCount++;
                            if (analyzePriceCount >= 3) {
                                appendLog("⚠️ [CHECKCASE] 查詢價格異常卡死達3次，重新初始化...");
                                analyzePriceCount = 0;
                                CommonUtils.compatClick(830, 420, "關閉快速購買"); sleep(1000);
                                SCRIPT_STATE = "CHECK_INIT";
                                break;
                            }

                            appendLog("⚠️ 無法計算最優商品，重試掃描...");
                            CommonUtils.compatClick(830, 420, "關閉快速購買"); sleep(1000);
                            SCRIPT_STATE = "SCAN_POINTS";
                        }
                        break;

                    case "SUBMIT_ORDER":
                        // 提交任務商品
                        if (!CommonUtils.isImageVisible(screen, "PO_Panel.png", 0.9)) {
                            CommonUtils.compatClick(830, 420, "強制關閉快速購買界面"); sleep(1000);
                        }

                        if (global_bestIdx !== -1) {
                            // 根據 bestIdx 點擊對應的四個格子之一 (設計座標計算)
                            CommonUtils.compatClick(125 + (global_bestIdx * 218), 760, "提交商品格子 " + (global_bestIdx + 1)); sleep(1000);
                            CommonUtils.compatClick(775, 835, "數量 MAX"); sleep(800);
                            CommonUtils.compatClick(655, 1040, "確認提交"); sleep(4500);
                        }

                        // 檢查是否觸發任務完成獎勵
                        var curScreen = CommonUtils.getResizedScreen();
                        if (CommonUtils.isImageVisible(curScreen, "PO_Finish_Reward.png")) {
                            appendLog("🎉 領取任務總結獎勵...");
                            CommonUtils.compatClick(825, 385, "領取獎勵"); sleep(1500);
                            CommonUtils.returnToMainScreen();
                            if (curScreen) curScreen.recycle();
                            if (screen) screen.recycle();
                            return;
                        } else {
                            if (global_bestIdx !== -1) {
                                tryCounts[global_bestIdx]++;
                                appendLog("⚠️ 商品 " + (global_bestIdx + 1) + " 嘗試次數: " + tryCounts[global_bestIdx] + "/2");
                                if (tryCounts[global_bestIdx] >= 2) {
                                    shielded[global_bestIdx] = true;
                                    appendLog("🚫 商品 " + (global_bestIdx + 1) + " 嘗試兩次均未完成，已屏蔽該商品！");
                                }
                            }

                            // 檢查是否所有有積分的有效商品都已被屏蔽
                            var validCount = 0;
                            var shieldCount = 0;
                            for (var k = 0; k < 4; k++) {
                                if (global_points[k] > 0) {
                                    validCount++;
                                    if (shielded[k]) shieldCount++;
                                }
                            }

                            if (validCount > 0 && shieldCount >= validCount) {
                                appendLog("❌ 所有可購買商品皆已嘗試且失敗（或被屏蔽），判定商會任務失敗！", true);
                                CommonUtils.returnToMainScreen();
                                if (curScreen) curScreen.recycle();
                                if (screen) screen.recycle();
                                return;
                            }

                            appendLog("🔄 積分未滿 2000，繼續下一輪...");
                            SCRIPT_STATE = "ANALYZE_PRICE";
                        }
                        if (curScreen) curScreen.recycle();
                        break;
                }
                if (screen) screen.recycle();
                sleep(400);
            }
        } catch (e) {
            appendLog("❌ 商會模組發生異常: " + e.message, true);
        }
    }
};