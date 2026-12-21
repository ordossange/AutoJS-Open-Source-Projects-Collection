module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog;
        var checkPause = context.checkPause;
        
        var PathResolver = require("../Utils/PathResolver.js");
        var CommonUtils = require("../Utils/CommonUtils.js");
        
        CommonUtils.init(context);
        var appendLog = context.appendLog;
        var checkPause = context.checkPause;
        var targetItemKey = context.storage.get("Exchange_TargetItem", "");
        var targetMainCat = context.storage.get("Exchange_TargetMainCat", "");
        var targetSubCat = context.storage.get("Exchange_TargetSubCat", "");
        var enhancedMatching = context.storage.get("Exchange_EnhancedMatching", false);
        var autoDelist = context.storage.get("Exchange_AutoDelist", false);

        appendLog("=== 開始執行：自動交易 ===");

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

        // --- Helper: Check Panel ---
        function checkCurrentPanel() {
            var originalImg = captureScreen();
            var fx = 506.25 / originalImg.getWidth();
            var fy = 900 / originalImg.getHeight();
            var img = images.scale(originalImg, fx, fy);
            
            // 1. OCR 背包
            var clip1 = images.clip(img, 229, 512, 48, 29);
            var scale1 = images.scale(clip1, 2, 2);
            var text1 = ocrFn(scale1) + "";
            scale1.recycle(); clip1.recycle();
            if (text1.indexOf("背") >= 0 || text1.indexOf("包") >= 0) {
                img.recycle(); originalImg.recycle();
                return "背包";
            }
            
            // 2. OCR 出售
            var clip2 = images.clip(img, 229, 229, 47, 24);
            var scale2 = images.scale(clip2, 2, 2);
            var text2 = ocrFn(scale2) + "";
            scale2.recycle(); clip2.recycle();
            if (text2.indexOf("出") >= 0 || text2.indexOf("售") >= 0) {
                img.recycle(); originalImg.recycle();
                return "出售";
            }
            
            // 3. 找圖 交易所面板開啟
            var exchangeImg = PathResolver.readImage("Exchange_Panel.png");
            if (exchangeImg) {
                var clip3 = images.clip(img, 91, 96, 63, 90);
                var m = images.findImage(clip3, exchangeImg, { threshold: 0.8 });
                clip3.recycle(); exchangeImg.recycle();
                if (m) {
                    img.recycle(); originalImg.recycle();
                    return "交易所";
                }
            }
            
            img.recycle();
            originalImg.recycle();
            return null;
        }

        // --- Helper: Wait For Exchange Panel ---
        function waitForExchangePanel() {
            var panel = null;
            for (var wait = 0; wait < 6; wait++) {
                sleep(1500);
                panel = checkCurrentPanel();
                if (panel === "交易所" || panel === "背包" || panel === "出售") {
                    return panel;
                }
                appendLog("⏳ 等待交易所面板加載... (" + (wait + 1) + "/6)");
                
                // 檢查是否還在主畫面看到交易所按鈕，是的話補點一槍
                if (!panel) {
                    var searchScreen = CommonUtils.getResizedScreen();
                    if (searchScreen) {
                        var match = CommonUtils.findGameplayButtonRegion("交易所", searchScreen);
                        searchScreen.recycle();
                        if (match) {
                            appendLog("⚠️ 發現交易所按鈕仍在畫面上，嘗試補點一次");
                            CommonUtils.offsetClick(match.point.x, match.point.y, "交易所按鈕");
                        }
                    }
                }
            }
            return panel;
        }

        // --- Helper: Delist Expired Items ---
        function checkAndDelistExpiredItems() {
            var maxDelistAttempts = 20;
            var delistedCount = 0;
            var regionA = [84, 293, 32, 547];
            var regionB = [328, 290, 26, 547];
            var firstColor = "#A6A6A6";
            var points = [
                [-78, 2, "#A6A6A6"],
                [144, 0, "#A6A6A6"],
                [-38, 2, "#A6A6A6"]
            ];

            while (delistedCount < maxDelistAttempts) {
                checkPause();
                
                var originalImg = captureScreen();
                var fx = 506.25 / originalImg.getWidth();
                var fy = 900 / originalImg.getHeight();
                var img = images.scale(originalImg, fx, fy);
                
                // 於範圍中 A: var region = [8, 297, 245, 537], B: var region = [253, 294, 242, 540] 兩區分別檢測
                var targetPoint = images.findMultiColors(img, firstColor, points, {
                    region: regionA,
                    threshold: 10
                });
                
                if (!targetPoint) {
                    targetPoint = images.findMultiColors(img, firstColor, points, {
                        region: regionB,
                        threshold: 10
                    });
                }
                
                img.recycle();
                originalImg.recycle();
                
                if (!targetPoint) {
                    appendLog("未檢測到過期商品。");
                    break;
                }
                
                appendLog("偵測到過期商品 (位置: " + Math.round(targetPoint.x) + ", " + Math.round(targetPoint.y) + ")，點擊開啟物品面板");
                CommonUtils.offsetClick(targetPoint.x, targetPoint.y, "點擊過期商品");
                sleep(1000);
                
                // 待確認到物品面板後 (雙重特徵：關閉鈕 + 藍色下架鈕)
                var panelOpened = false;
                for (var w = 0; w < 6; w++) {
                    checkPause();
                    var chkScr = captureScreen();
                    var chkFx = 506.25 / chkScr.getWidth();
                    var chkFy = 900 / chkScr.getHeight();
                    var chkImg = images.scale(chkScr, chkFx, chkFy);
                    var isCloseVisible = CommonUtils.isImageVisible(chkImg, "Btn_Item_Close.png", 0.85, [435, 42, 68, 76]);
                    var isDelistBtnVisible = images.findMultiColors(chkImg, "#63AFFF", [[-40, 0, "#64B0FF"], [36, 0, "#5EADFF"]], {
                        region: [340, 760, 110, 40],
                        threshold: 25
                    });
                    chkImg.recycle();
                    chkScr.recycle();
                    
                    if (isCloseVisible || isDelistBtnVisible) {
                        panelOpened = true;
                        break;
                    }
                    sleep(500);
                }
                
                if (!panelOpened) {
                    appendLog("⚠️ 未能確認物品面板開啟，停止本輪下架");
                    break;
                }
                
                appendLog("確認物品面板已開啟，點擊下架商品 (700, 1385)");
                CommonUtils.compatClick(700, 1385, "下架商品");
                sleep(1000);
                
                // 接著確認物品面板關閉後，重新檢測是否有過期商品直到沒有過期商品為止
                var panelClosed = false;
                for (var c = 0; c < 8; c++) {
                    checkPause();
                    var cScr = captureScreen();
                    var cFx = 506.25 / cScr.getWidth();
                    var cFy = 900 / cScr.getHeight();
                    var cImg = images.scale(cScr, cFx, cFy);
                    var isCloseVisible = CommonUtils.isImageVisible(cImg, "Btn_Item_Close.png", 0.85, [435, 42, 68, 76]);
                    var isDelistBtnVisible = images.findMultiColors(cImg, "#63AFFF", [[-40, 0, "#64B0FF"], [36, 0, "#5EADFF"]], {
                        region: [340, 760, 110, 40],
                        threshold: 25
                    });
                    cImg.recycle();
                    cScr.recycle();
                    
                    if (!isCloseVisible && !isDelistBtnVisible) {
                        panelClosed = true;
                        break;
                    }
                    sleep(500);
                }
                
                if (panelClosed) {
                    delistedCount++;
                    appendLog("第 " + delistedCount + " 件過期商品已成功下架。");
                    sleep(800);
                } else {
                    appendLog("⚠️ 物品面板未關閉，嘗試關閉子面板");
                    CommonUtils.compatClick(850, 407, "關閉子面板");
                    sleep(1000);
                    break;
                }
            }
            
            if (delistedCount > 0) {
                appendLog("本次下架循環結束，共下架 " + delistedCount + " 件過期商品。");
            }
        }

        // -------------------------------------------------------------
        // Part 1: 自動出售指定物品 / 過期商品自動下架
        // -------------------------------------------------------------
        if (targetItemKey || autoDelist) {
            var targetItemName = targetItemKey;
            if (targetItemKey) {
                try {
                    var itemDb = (typeof CommonUtils.getItemDatabase === "function") ? CommonUtils.getItemDatabase() : null;
                    if (itemDb && itemDb.items && itemDb.items[targetItemKey]) {
                        targetItemName = itemDb.items[targetItemKey].name_zh || targetItemKey;
                    }
                } catch(e) {}
            }

            var logTitle = targetItemKey ? ("出售面板 (" + targetItemName + ")") : "出售面板 (過期商品自動下架)";
            appendLog("1-0. 準備" + logTitle + "...");
            checkPause();
            // 0. 確認到主畫面後開啟交易所(主面板)
            if (!CommonUtils.openGameplayPanel("交易")) return;
            
            // 1-0. 確認當前面板，加入等待重試機制
            var currentPanel = waitForExchangePanel();
            appendLog("目前面板狀態：" + currentPanel);
            
            if (!currentPanel) {
                appendLog("⚠️ 交易所面板未成功開啟，跳過出售流程。");
            } else {
                if (currentPanel === "交易所" || currentPanel === "背包" || currentPanel === "出售") {
                    CommonUtils.compatClick(753, 262, "迴避 BUG");
                    sleep(100);
                }
                
                if (currentPanel === "背包" || currentPanel === "出售") {
                    // 關閉1&2的面版的按鈕都點擊(850,407)
                    appendLog("關閉當前子面板");
                    CommonUtils.compatClick(850, 407, "關閉子面板");
                    sleep(1000);
                }
                
                // 開啟出售面板
                var sellPanelOpened = false;
                for (var retry = 0; retry < 3; retry++) {
                    appendLog("進入出售面板 (第 " + (retry + 1) + " 次嘗試)");
                    CommonUtils.compatClick(463, 374, "點擊出售分頁");
                    sleep(1500);
                    if (checkCurrentPanel() === "出售") {
                        sellPanelOpened = true;
                        break;
                    }
                    appendLog("面板驗證失敗，準備重試...");
                }

                if (!sellPanelOpened) {
                    appendLog("⚠️ 多次嘗試無法開啟出售面板，放棄出售/下架流程");
                } else {
                    if (autoDelist) {
                        appendLog("開始執行過期商品自動下架 (上滑前)...");
                        checkAndDelistExpiredItems();
                    }

                    appendLog("上滑至出售清單最底層...");
                    for (var s = 0; s < 3; s++) {
                        CommonUtils.compatSwipe(879, 1306, 879, 550, 300);
                        sleep(800); // 確保畫面滑動完畢
                    }

                    if (autoDelist) {
                        appendLog("開始執行過期商品自動下架 (上滑後)...");
                        checkAndDelistExpiredItems();
                    }

                    if (targetItemKey) {
                        // 1-1. 空格偵測
                        appendLog("1-1. 尋找空位圖標");
            var originalImg = captureScreen();
            var fx = 506.25 / originalImg.getWidth();
            var fy = 900 / originalImg.getHeight();
            var img = images.scale(originalImg, fx, fy);
            var emptyIcon = PathResolver.readImage("empty_item_icon.png");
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
                            startY = startY + m.y + 110;
                        } else {
                            startY += 30;
                        }
                    }
                }
                emptyIcon.recycle();
            } else {
                appendLog("⚠️ 找不到 empty_item_icon.png");
            }
            img.recycle();
            originalImg.recycle();
            
            appendLog("偵測到 " + emptySlots.length + " 個空位");
            
            if (emptySlots.length > 0) {
                // 找出最右下角的格子 (y最大，其次x最大)
                emptySlots.sort(function(a, b) {
                    if (Math.abs(a.y - b.y) > 20) return b.y - a.y;
                    return b.x - a.x;
                });
                var targetSlot = emptySlots[0];
                
                // 1-2. 點擊空格開啟背包面板
                appendLog("1-2. 點擊右下角空位座標開啟背包");
                CommonUtils.offsetClick(targetSlot.x, targetSlot.y, "點擊空位");
                sleep(1500);
                
                // OCR 檢測確定有"背包"字樣
                var panelCheck = checkCurrentPanel();
                if (panelCheck === "背包") {
                    appendLog("背包驗證成功，準備選擇商品");
                    
                    var scrollTopTimes = parseInt(storage.get("Exchange_ScrollTopTimes", 3));
                    if (isNaN(scrollTopTimes) || scrollTopTimes < 0) scrollTopTimes = 3;
                    
                    if (scrollTopTimes > 0) {
                        appendLog("下滑 " + scrollTopTimes + " 次確保回到背包最上面...");
                        for (var d = 0; d < scrollTopTimes; d++) {
                            checkPause();
                            CommonUtils.compatSwipe(808, 1011, 808, 1560, 300, "背包下滑至頂部");
                            sleep(600);
                        }
                    }
                    
                    // 不寫死活動道具，直接使用解析出來的名稱
                    var foundItemCoord = null;
                    var configPath = context.rootDir + "Utils/InterfaceConfigs.json";
                    var uiConfigData = files.exists(configPath) ? JSON.parse(files.read(configPath)) : {};
                    var targetPanel = uiConfigData["ExchangeBackpackPanel"];
                    
                    var prevFirstCellImg = null;
                    var sameFirstCellCount = 0;
                    while (true) {
                        checkPause();
                        var result = CommonUtils.findTargetItemInGrid(targetItemName, targetPanel, checkPause, { enhancedMatching: enhancedMatching });
                        if (result && result.coord) {
                            foundItemCoord = result.coord;
                            appendLog("找到目標物品：" + targetItemName);
                            if (result.firstCellImg) result.firstCellImg.recycle();
                            break;
                        }

                        // 取得當前左上角比對截圖：統一為 68x68 尺寸
                        var currentCellImg = null;
                        if (result && result.firstCellImg) {
                            currentCellImg = result.firstCellImg;
                        } else {
                            var scr = captureScreen();
                            var fx = 506.25 / scr.getWidth();
                            var fy = 900 / scr.getHeight();
                            var simg = images.scale(scr, fx, fy);
                            currentCellImg = images.clip(simg, 56, 560, 68, 68);
                            simg.recycle();
                            scr.recycle();
                        }

                        if (currentCellImg && (currentCellImg.getWidth() !== 68 || currentCellImg.getHeight() !== 68)) {
                            var normImg = images.resize(currentCellImg, [68, 68]);
                            currentCellImg.recycle();
                            currentCellImg = normImg;
                        }

                        if (prevFirstCellImg && currentCellImg) {
                            var isSame = false;
                            try {
                                var m = images.findImage(currentCellImg, prevFirstCellImg, { threshold: 0.95 });
                                if (m) isSame = true;
                            } catch (e) {
                                isSame = false;
                            }

                            if (isSame) {
                                sameFirstCellCount++;
                                if (sameFirstCellCount >= 2) {
                                    appendLog("背包已滑動到底（連續 2 次無變化），未找到目標物品。");
                                    currentCellImg.recycle();
                                    break;
                                } else {
                                    appendLog("偵測到左上角未變動 (" + sameFirstCellCount + "/2)，再次上滑確認...");
                                    currentCellImg.recycle();
                                }
                            } else {
                                sameFirstCellCount = 0;
                                prevFirstCellImg.recycle();
                                prevFirstCellImg = currentCellImg;
                                appendLog("未找到目標，上滑繼續尋找...");
                            }
                        } else if (currentCellImg) {
                            prevFirstCellImg = currentCellImg;
                            appendLog("未找到目標，上滑繼續尋找...");
                        }

                        CommonUtils.compatSwipe(813, 1400, 813, 1230, 500, "背包內上滑");
                        sleep(1500);
                    }
                    if (prevFirstCellImg) prevFirstCellImg.recycle();
                    
                    if (foundItemCoord) {
                        var panelOpened = false;
                        for (var retry = 0; retry < 3; retry++) {
                            // 這裡接收到的是設計螢幕點擊座標，所以使用 compatClick
                            CommonUtils.compatClick(foundItemCoord.x, foundItemCoord.y, "選擇" + targetItemName);
                            sleep(1000);
                            
                            var scr = captureScreen();
                            var fx = 506.25 / scr.getWidth();
                            var fy = 900 / scr.getHeight();
                            var simg = images.scale(scr, fx, fy);
                            var closeBtnVisible = CommonUtils.isImageVisible(simg, "Btn_Item_Close.png", 0.85, [435, 42, 68, 76]);
                            simg.recycle();
                            scr.recycle();
                            
                            if (closeBtnVisible) {
                                panelOpened = true;
                                break;
                            } else {
                                appendLog("未偵測到物品面板，準備重試 (" + (retry + 1) + "/3)...");
                                sleep(1000);
                                // 不上滑，直接重新尋找物品
                                var res = CommonUtils.findTargetItemInGrid(targetItemName, targetPanel, checkPause, { enhancedMatching: enhancedMatching });
                                if (res) {
                                    if (res.coord) {
                                        foundItemCoord = res.coord;
                                    }
                                    if (res.firstCellImg) {
                                        res.firstCellImg.recycle();
                                    }
                                }
                            }
                        }

                        if (!panelOpened) {
                            appendLog("連續 3 次點擊物品失敗，跳過上架。");
                        } else {
                            appendLog("1-3. 設定價格與數量");
                            var scr = captureScreen();
                            var fx = 506.25 / scr.getWidth();
                            var fy = 900 / scr.getHeight();
                            var simg = images.scale(scr, fx, fy);
                            
                            // 1. 求購狀態 (+ 號) 檢查
                            var isDemand = false;
                            var plusPt = images.findMultiColors(simg, "#C03D53", [[0, 8, "#C03E55"]], {
                                region: [256, 276, 9, 15],
                                threshold: 20
                            });
                            if (plusPt) isDemand = true;
                            appendLog("🔍 偵測特徵 [求購狀態 (+號)] 結果: " + isDemand);
                            
                            var targetGear = parseInt(storage.get("Exchange_PriceGear", 0));
                            var followLowestTarget = storage.get("Exchange_FollowLowest", false);

                            if (isDemand) {
                                appendLog("當前為求購狀態 (標準價+1檔)");
                                if (targetGear <= 0) {
                                    appendLog("⚠️ 求購狀態不允許設定 <= 0 檔位，中斷上架！");
                                    simg.recycle(); scr.recycle();
                                    back(); sleep(1000);
                                    back(); sleep(1000);
                                    CommonUtils.returnToMainScreen();
                                    return; // 中斷上架流程
                                }
                            }

                            // 2. 開啟時立即偵測跟隨最低價開關狀態 (決定當前初始檔位)
                            var isFollowChecked = false;
                            var followPt = images.findMultiColors(simg, "#63B0FE", [[9, 15, "#60AEFB"]], {
                                region: [52, 560, 33, 29],
                                threshold: 20
                            });
                            if (followPt) isFollowChecked = true;
                            appendLog("🔍 偵測特徵 [跟隨最低價開關] 結果: " + isFollowChecked);

                            var currentGear = 0;
                            if (isDemand) {
                                currentGear = 1;
                            } else if (isFollowChecked) {
                                currentGear = -5;
                            } else {
                                currentGear = 0;
                            }

                            appendLog("當前初始檔位: " + currentGear + ", 目標檔位: " + targetGear);

                            // 3. 價格調整 (依初始檔位與目標差額進行加減價)
                            var diff = targetGear - currentGear;
                            if (diff > 0) {
                                appendLog("需加價 " + diff + " 次");
                                for (var k = 0; k < diff; k++) {
                                    CommonUtils.compatClick(725, 610, "加價");
                                    sleep(150);
                                }
                            } else if (diff < 0) {
                                var absDiff = Math.abs(diff);
                                appendLog("需減價 " + absDiff + " 次");
                                for (var k = 0; k < absDiff; k++) {
                                    CommonUtils.compatClick(165, 610, "減價");
                                    sleep(150);
                                }
                            }

                            // 4. 切換跟隨最低價狀態 (若當前狀態與目標不符，僅切換勾選狀態供下次生效)
                            if (isFollowChecked !== followLowestTarget) {
                                CommonUtils.compatClick(124, 1023, "切換跟隨最低價");
                                sleep(800);
                                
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
                                    appendLog("⚠️ 點擊跟隨最低價後狀態未能切換成功，可能受到 UI 延遲或其他因素影響。");
                                } else {
                                    appendLog("✅ 跟隨最低價狀態已切換為: " + newFollowChecked);
                                }
                            }
                            
                            // 5. 數量 MAX
                            CommonUtils.compatClick(813, 710, "最大數量");
                            sleep(500);

                            // 6. 確認上架
                            CommonUtils.compatClick(450, 1376, "確認上架");
                            sleep(1000);
                            
                            var scr2 = captureScreen();
                            var simg2 = images.scale(scr2, fx, fy);
                            if (!CommonUtils.isImageVisible(simg2, "Btn_Item_Close.png", 0.85, [435, 42, 68, 76])) {
                                appendLog("上架成功！");
                                sleep(1500);
                            } else {
                                appendLog("上架可能有誤，面板未關閉");
                            }
                            simg2.recycle(); scr2.recycle();
                            simg.recycle(); scr.recycle();
                        }
                    } else {
                        appendLog("背包內找不到 " + targetItemName + "，取消上架。");
                    }
                } else {
                    appendLog("⚠️ 背包開啟失敗，跳過上架");
                }
                        } else {
                            appendLog("目前無空位可上架。");
                        }
                    } else {
                        appendLog("未設定自動出售物品，略過上架流程。");
                    }
                } // 結束 if (!sellPanelOpened) 的 else 區塊

                // 1-4. 退回主畫面或嘗試快速切換
                appendLog("1-4. 嘗試退回交易所面板");
                CommonUtils.multiClick(850, 407, 3, 100, "關閉子面板");
                sleep(1000);
                if (checkCurrentPanel() !== "交易所") {
                    CommonUtils.returnToMainScreen();
                }
            } // 結束 if (!currentPanel) 的 else 區塊
        } else {
            appendLog("未勾選自動出售或過期下架，跳過出售流程。");
        }

        // -------------------------------------------------------------
        // Part 2: 交易紀錄面板 (一鍵領取)
        // -------------------------------------------------------------
        appendLog("2-0. 準備開啟交易面板檢查紀錄...");
        checkPause();
        var panelCheck = checkCurrentPanel();
        if (panelCheck !== "交易所") {
            if (!CommonUtils.openGameplayPanel("交易")) return;
            panelCheck = waitForExchangePanel();
            if (panelCheck === "交易所" || panelCheck === "背包" || panelCheck === "出售") {
                CommonUtils.compatClick(753, 262, "迴避 BUG");
                sleep(100);
            }
        }

        if (panelCheck === "交易所") {
            
            var p2Scr = captureScreen();
            var p2Fx = 506.25 / p2Scr.getWidth();
            var p2Fy = 900 / p2Scr.getHeight();
            var p2Img = images.scale(p2Scr, p2Fx, p2Fy);
            
            var recordRedDot = images.findMultiColors(p2Img, "#FF3377", [[12, 1, "#FF3377"]], {
                region: [460, 158, 25, 23],
                threshold: 20
            });
            p2Img.recycle(); p2Scr.recycle();
            
            if (!recordRedDot) {
                appendLog("交易紀錄無未領取提示，直接跳轉下一階段");
            } else {
                var recordOpened = false;
                for (var retry = 0; retry < 3; retry++) {
                    appendLog("偵測到未領取提示，點擊交易紀錄 (第 " + (retry + 1) + " 次嘗試)");
                    CommonUtils.compatClick(817, 332, "點擊交易紀錄");
                    sleep(1500);
                    
                    var btnScrCheck = captureScreen();
                    var btnFxCheck = 506.25 / btnScrCheck.getWidth();
                    var btnFyCheck = 900 / btnScrCheck.getHeight();
                    var btnImgCheck = images.scale(btnScrCheck, btnFxCheck, btnFyCheck);
                    var claimBtnCheck = images.findMultiColors(btnImgCheck, "#5BAEF9", [
                        [195, 1, "#5DACF8"],
                        [181, -21, "#FF3377"],
                        [188, -22, "#FF3376"]
                    ], {
                        region: [134, 815, 40, 66],
                        threshold: 20
                    });
                    btnImgCheck.recycle(); btnScrCheck.recycle();
                    
                    if (claimBtnCheck) {
                        recordOpened = true;
                        break;
                    }
                    appendLog("面板驗證失敗，準備重試...");
                }
                
                if (!recordOpened) {
                    appendLog("⚠️ 多次嘗試無法開啟交易紀錄，放棄領取");
                    appendLog("2-2. 關閉面板並嘗試退回交易所");
                    CommonUtils.multiClick(850, 407, 3, 100, "關閉子面板");
                    sleep(1000);
                    if (checkCurrentPanel() !== "交易所") {
                        CommonUtils.returnToMainScreen();
                    }
                } else {
                    appendLog("2-1. 驗證一鍵領取按鈕成功，開始領取...");
                while(true) {
                    checkPause();
                    var btnScr = captureScreen();
                    var btnFx = 506.25 / btnScr.getWidth();
                    var btnFy = 900 / btnScr.getHeight();
                    var btnImg = images.scale(btnScr, btnFx, btnFy);
                    var claimBtn = images.findMultiColors(btnImg, "#5BAEF9", [
                        [195, 1, "#5DACF8"],
                        [181, -21, "#FF3377"],
                        [188, -22, "#FF3376"]
                    ], {
                        region: [134, 815, 40, 66],
                        threshold: 20
                    });
                    btnImg.recycle(); btnScr.recycle();
                    
                    if (claimBtn) {
                        appendLog("找到一鍵領取按鈕(含紅點)，點擊領取");
                        CommonUtils.compatClick(450, 1500, "點擊一鍵領取");
                        
                        var confirmFound = false;
                        for (var r = 0; r < 3; r++) {
                            sleep(500);
                            var cfScr = captureScreen();
                            var cfFx = 506.25 / cfScr.getWidth();
                            var cfFy = 900 / cfScr.getHeight();
                            var cfImg = images.scale(cfScr, cfFx, cfFy);
                            var confirmBtn = images.findMultiColors(cfImg, "#5BAEF7", [
                                [194, -2, "#59B2F8"],
                                [-2, -25, "#F7F9FA"],
                                [199, 22, "#F7F9FA"]
                            ], {
                                region: [143, 538, 26, 67],
                                threshold: 20
                            });
                            cfImg.recycle(); cfScr.recycle();
                            
                            if (confirmBtn) {
                                confirmFound = true;
                                appendLog("找到確認領取鈕，點擊確認");
                                CommonUtils.compatClick(450, 1020, "確認領取");
                                sleep(1000);
                                break;
                            }
                        }
                        if (!confirmFound) {
                            appendLog("未跳出確認領取鈕(可能僅有物品無水晶)");
                        }
                        
                        appendLog("點擊關閉獎勵提示");
                        CommonUtils.multiClick(866, 1572, 3, 200, "關閉獎勵");
                        sleep(500);
                    } else {
                        appendLog("紅點已消失，結束一鍵領取任務");
                        break;
                    }
                }
                
                appendLog("2-2. 關閉面板並嘗試退回交易所");
                CommonUtils.multiClick(850, 407, 3, 100, "關閉子面板");
                sleep(1000);
                if (checkCurrentPanel() !== "交易所") {
                    CommonUtils.returnToMainScreen();
                }
                } // 結束 if (!recordOpened) 的 else 區塊
            }
        } else {
            appendLog("⚠️ 當前並非交易面板，跳過 Part 2");
        }

        // -------------------------------------------------------------
        // Part 3: 檢視水晶數量並上傳
        // -------------------------------------------------------------
        appendLog("3-0. 準備開啟更多面板...");
        checkPause();
        var p3Check = checkCurrentPanel();
        if (p3Check !== "交易所") {
            if (!CommonUtils.openGameplayPanel("交易")) return;
            p3Check = waitForExchangePanel();
            if (p3Check === "交易所" || p3Check === "背包" || p3Check === "出售") {
                CommonUtils.compatClick(753, 262, "迴避 BUG");
                sleep(100);
            }
        }

        var crystalFound = false;
        var crystalCount = 0;
        
        for (var retry = 0; retry < 3; retry++) {
            appendLog("點擊更多面板 (第 " + (retry + 1) + " 次嘗試)");
            CommonUtils.compatClick(808, 136, "點擊更多面板");
            sleep(1500);
            
            var scr = captureScreen();
            var fx = 506.25 / scr.getWidth();
            var fy = 900 / scr.getHeight();
            var img = images.scale(scr, fx, fy);
            
            var crystalIcon = PathResolver.readImage("Crystal_Icon.png");
            if (crystalIcon) {
                var clipRegion = images.clip(img, 246, 61, 60, 372);
                var match = images.findImage(clipRegion, crystalIcon, { threshold: 0.8 });
                if (match) {
                    var realX = 246 + match.x;
                    var realY = 61 + match.y;
                    appendLog("定位到水晶圖標位置");
                    
                    var valueLeft = realX + 27;
                    var valueTop = realY - 2;
                    if (valueLeft < 0) valueLeft = 0;
                    if (valueTop < 0) valueTop = 0;
                    
                    var valueClip = images.clip(img, valueLeft, valueTop, 127, 34);
                    var scaledValueClip = images.scale(valueClip, 2, 2);
                    
                    var rawText = CommonUtils.recognizePriceOCR(scaledValueClip);
                    var cleanText = rawText.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                    var crystalStr = cleanText.split("/")[0].replace(/,/g, "").trim();
                    var pCount = parseInt(crystalStr);
                    
                    if (!isNaN(pCount) && pCount >= 0) {
                        crystalCount = pCount;
                        crystalFound = true;
                        appendLog("💎 成功解析水晶數量: " + crystalCount);
                    } else {
                        appendLog("⚠️ 無法正確解析水晶數量: " + rawText);
                    }
                    
                    valueClip.recycle();
                    scaledValueClip.recycle();
                }
                clipRegion.recycle();
                crystalIcon.recycle();
            }
            img.recycle();
            scr.recycle();
            
            if (crystalFound) break;
            sleep(1000);
        }
        
        if (crystalFound) {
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
                    threads.start(function() {
                        try {
                            var isSuccess = SupabaseAPI.updateCharacterCrystal(authCode, gameAccount, serverName, charSlot, crystalCount);
                            if (isSuccess) {
                                appendLog("✅ 角色水晶數量已同步至雲端！");
                            } else {
                                appendLog("⚠️ 雲端資料庫更新失敗。");
                            }
                        } catch (e) {
                            appendLog("⚠️ 水晶數據上傳異常: " + e.message, true);
                        }
                    });
                } else {
                    appendLog("未找到 Auth_Code，略過上傳水晶數量。");
                }
            } else {
                appendLog("未找到當前角色進度資訊，略過上傳水晶數量。");
            }
        } else {
            appendLog("三次嘗試皆無法正確讀取水晶數量，放棄上傳。");
        }

        appendLog("3-1. 返回主畫面");
        back();
        sleep(500);
        back();
        sleep(500);

        appendLog("自動交易任務完成！");
    }
};
