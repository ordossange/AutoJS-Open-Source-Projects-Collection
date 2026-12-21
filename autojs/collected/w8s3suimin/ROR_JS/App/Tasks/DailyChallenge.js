// ==========================================
// 任務：活動每日挑戰 (DailyChallenge.js)
// ==========================================

module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        // 讀取刷新開關（從傳入參數與 Settings.json 讀取，需同時為 true 才啟用）
        var enableRefresh = (context.refresh === true) && storage.get("DailyChallenge_EnableRefresh", false);

        appendLog("🚀 [活動每日挑戰] 任務啟動...");
        appendLog("🎯 [活動每日挑戰] 刷新開關狀態: " + (enableRefresh ? "開啟" : "關閉"));

        var SCRIPT_STATE = "INIT";
        var maxLoop = 50;
        var loopCount = 0;
        var activeTasks = []; // 儲存第二頁 OCR 辨識且校正後的任務名稱
        var rabbitSearchCount = 0; // 記錄每日挑戰圖標搜尋重試次數

        // 卡片設計座標定義 (用於點擊與首頁局部檢測)
        // region: 使用者測量的刷新鈕檢測範圍 (35x70)
        var dailyCardRegions = [
            { id: 1, region: [110, 300, 35, 70], refreshPos: [123, 322] },
            { id: 2, region: [230, 300, 35, 70], refreshPos: [236, 352] },
            { id: 3, region: [350, 300, 35, 70], refreshPos: [360, 314] },
            { id: 4, region: [450, 300, 35, 70], refreshPos: [475, 341] }
        ];

        var weeklyCardRegions = [
            { id: 1, region: [155, 590, 35, 70], refreshPos: [171, 617] },
            { id: 2, region: [285, 590, 35, 70], refreshPos: [304, 590] },
            { id: 3, region: [415, 590, 35, 70], refreshPos: [437, 628] }
        ];

        // 💡 移植您調整好的第二頁卡片文字判讀區域定義 (用於第二頁高精度區域 OCR 裁剪)
        var dailyOcrRegions = [
            { id: 1, name: "日常卡片 1", rect: [25, 302, 100, 20] },
            { id: 2, name: "日常卡片 2", rect: [140, 332, 100, 20] },
            { id: 3, name: "日常卡片 3", rect: [257, 294, 100, 20] },
            { id: 4, name: "日常卡片 4", rect: [375, 322, 100, 20] }
        ];

        var weeklyOcrRegions = [
            { id: 1, name: "周度卡片 1", rect: [60, 600, 120, 20] },
            { id: 2, name: "周度卡片 2", rect: [195, 571, 120, 20] },
            { id: 3, name: "周度卡片 3", rect: [325, 610, 120, 20] }
        ];

        /**
         * OCR 文字糾錯過濾器
         * 自動修正常見辨識錯誤 (例如 捐捉 -> 捕捉)
         */
        function cleanOcrText(text) {
            if (!text) return "";
            text = text.replace(/[\s|]+/g, ""); // 去除空格、換行與 "|" 雜訊
            text = text.replace(/参/g, "參");  // 統一簡體「参」為繁體「參」
            text = text.replace("捐捉", "捕捉");
            text = text.replace("廟物派道", "寵物派遣");
            text = text.replace("紅月入優", "紅月入侵");
            text = text.replace("王手霸賽", "獸王爭霸賽");
            text = text.replace(/M[vw]P/ig, "MVP");
            text = text.replace(/次VP/ig, "次MVP");
            text = text.replace(/次物/g, "次寵物");
            text = text.replace(/E(\d+)MINI/ig, "挑戰$1次MINI");
            
            // 💡 修正：防重複取代 Bug (避免 委託板任務 -> 委委託板任務)
            if (text.indexOf("委託板任務") === -1) {
                text = text.replace("託板任務", "委託板任務");
            }
            return text;
        }

        /**
         * 智慧模糊比對演算法
         * 比對認出字元與關鍵字的重合度是否超過 80% (超過 8 成以上的字對就可以了)
         */
        function isFuzzyMatch(taskName, keyword) {
            if (!taskName || !keyword) return false;
            
            // 清除並糾錯後比較
            var tClean = cleanOcrText(taskName).replace(/[完成挑戰參與次數參参]/g, "");
            var kClean = cleanOcrText(keyword).replace(/[完成挑戰參與次數參参]/g, "");
            
            // 直接包含則視為 100% 匹配
            if (tClean.indexOf(kClean) !== -1 || kClean.indexOf(tClean) !== -1) return true;
            
            // 字元重合度模糊匹配 (8成以上字元吻合)
            var matches = 0;
            var uniqueKeyChars = "";
            for (var i = 0; i < kClean.length; i++) {
                if (uniqueKeyChars.indexOf(kClean[i]) === -1) {
                    uniqueKeyChars += kClean[i];
                }
            }
            
            for (var j = 0; j < uniqueKeyChars.length; j++) {
                if (tClean.indexOf(uniqueKeyChars[j]) !== -1) {
                    matches++;
                }
            }
            
            var ratio = matches / uniqueKeyChars.length;
            return ratio >= 0.8; // 8成以上的字對就通過
        }

        try {
            while (loopCount < maxLoop) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (SCRIPT_STATE) {
                    case "INIT":
                        appendLog("🏠 確保在主畫面並準備開啟活動面板...");
                        if (CommonUtils.returnToMainScreen()) {
                            // 點擊活動按鈕 (150, 250)
                            CommonUtils.openGameplayPanel("活動");
                            sleep(800);
                            // 驗證是否按壓成功 (主畫面特徵 Main_Screen.png 應消失)
                            var success = false;
                            for (var t = 0; t < 10; t++) {
                                sleep(300);
                                var checkScreen = CommonUtils.getResizedScreen();
                                if (checkScreen) {
                                    if (!CommonUtils.isImageVisible(checkScreen, "Main_Screen.png")) {
                                        success = true;
                                        checkScreen.recycle();
                                        break;
                                    }
                                    checkScreen.recycle();
                                }
                            }
                            
                            if (success) {
                                appendLog("✅ 成功開啟活動面板，準備切換至福利分頁...");
                                
                                var tabSuccess = false;
                                for (var retry = 0; retry < 3; retry++) {
                                    if (context.checkPause) context.checkPause();
                                    var checkScreen = CommonUtils.getResizedScreen();
                                    var isWelfareOn = false;
                                    if (checkScreen) {
                                        isWelfareOn = images.findMultiColors(checkScreen, "#E1F2FA", [
                                            [14, -25, "#E1F2FA"],
                                            [-30, -26, "#5DAEFF"],
                                            [48, 28, "#5CAEFF"]
                                        ], { region: [160, 800, 75, 100], threshold: 15 });
                                        checkScreen.recycle();
                                    }

                                    if (isWelfareOn) {
                                        appendLog("🎯 福利分頁已確認處於開啟狀態");
                                        tabSuccess = true;
                                        sleep(500);
                                        break;
                                    } else {
                                        appendLog("👉 點擊切換福利分頁 (第 " + (retry + 1) + " 次嘗試)...");
                                        CommonUtils.compatClick(350, 1500, "福利分頁");
                                        sleep(1000);
                                    }
                                }

                                if (tabSuccess) {
                                    SCRIPT_STATE = "ENTER_DAILY_CHALLENGE";
                                } else {
                                    appendLog("⚠️ 切換福利分頁連續失敗，重置流程...");
                                }
                            } else {
                                appendLog("⚠️ 開啟活動面板無反應，重試...");
                            }
                        }
                        break;

                    case "ENTER_DAILY_CHALLENGE":
                        // 動態尋找每日挑戰小兔圖標 (支援一般狀態與已選中的放大狀態 DC_Btn_Panel_On)
                        var rabbitPos = CommonUtils.findImagePos(screen, "DC_Btn_Panel.png");
                        if (!rabbitPos) {
                            rabbitPos = CommonUtils.findImagePos(screen, "DC_Btn_Panel_On.png");
                        }

                        if (rabbitPos) {
                            appendLog("🎯 找到每日挑戰小兔圖標，執行點擊...");
                            CommonUtils.offsetClick(rabbitPos.centerX, rabbitPos.centerY, "每日挑戰");
                            sleep(2000);
                            SCRIPT_STATE = "CLAIM_REWARDS";
                        } else {
                            rabbitSearchCount++;
                            if (rabbitSearchCount < 2) {
                                appendLog("⚠️ 找不到每日挑戰圖標，執行向左滑動展開圖標 (重試第 " + rabbitSearchCount + " 次)...");
                                CommonUtils.compatSwipe(665, 1320, 200, 1320, 500, "向左滑動展開圖標");
                                sleep(1000);
                            } else {
                                appendLog("❌ 嘗試兩次皆找不到每日挑戰圖標，跳過該任務。");
                                SCRIPT_STATE = "EXIT_TASK";
                            }
                        }
                        break;

                    case "CLAIM_REWARDS":
                        appendLog("🎁 確保在第一頁，開始檢查可領取的獎勵...");
                        // 點擊進入後，先向下滑動確保回到第一頁頂部
                        CommonUtils.compatSwipe(860, 945, 860, 1530, 300, "向下滑動至第一頁");
                        sleep(1000);

                        var claimedCount = 0;
                        var allCards = dailyCardRegions.concat(weeklyCardRegions);
                        
                        // 🚀 核心優化：從最右側 (高索引) 開始檢索，避免左側卡片消失導致右側卡片左移跑位！
                        // 如此只需進行【一次截圖判定】，極大減少 CPU 與擷圖延遲，並保障絕對精準！
                        var claimScreen = CommonUtils.getResizedScreen();
                        if (claimScreen) {
                            appendLog("🎁 正在從右至左檢索 7 個卡片區域的驚嘆號紅點...");
                            for (var c = allCards.length - 1; c >= 0; c--) {
                                if (context.checkPause) context.checkPause();
                                var card = allCards[c];
                                
                                var matchedEx = images.findMultiColors(claimScreen, "#FF3377", [
                                    [13, 0, "#FF3376"],
                                    [7, -4, "#FFE5F3"]
                                ], {
                                    region: card.region, // 🚀 限制在刷新鈕測量範圍 (驚嘆號也在該範圍內！)
                                    threshold: 15
                                });

                                if (matchedEx) {
                                    // 🚀 直接點在 refreshPos(-20,+17) 的位置 (506.25*900 截圖上計算的偏移量) 即可領取卡片！
                                    var clickX = card.refreshPos[0] - 20;
                                    var clickY = card.refreshPos[1] + 17;
                                    var designPoint = CommonUtils.toDesignCoord(clickX, clickY);
                                    
                                    appendLog("🎯 偵測到第 " + (c < 4 ? "日常" : "周度") + " 卡片 " + card.id + " 可領取，點擊領取 (Design: " + designPoint.x + "," + designPoint.y + ")...");
                                    CommonUtils.compatClick(designPoint.x, designPoint.y);
                                    claimedCount++;
                                    sleep(1000);

                                    // 關閉可能出現的獎勵獲得彈窗
                                    CommonUtils.multiClick(10, 10, 3, 300, "關閉獎勵彈窗");
                                    sleep(800);
                                }
                            }
                            claimScreen.recycle();
                        }

                        appendLog("🎁 領取完畢，共計領取 " + claimedCount + " 個任務獎勵。");

                        if (enableRefresh) {
                            SCRIPT_STATE = "CHECK_REFRESH_AVAILABLE";
                        } else {
                            SCRIPT_STATE = "EXIT_TASK";
                        }
                        break;

                    case "CHECK_REFRESH_AVAILABLE":
                        appendLog("🔍 檢查今日是否已刷新過任務...");
                        // 透過範本圖片 DC_Btn_Refresh.png 在 7 個卡片區域內搜尋刷新按鈕
                        var hasRefreshBtn = false;
                        var allCards = dailyCardRegions.concat(weeklyCardRegions);
                        for (var c = 0; c < allCards.length; c++) {
                            if (CommonUtils.isImageVisible(screen, "DC_Btn_Refresh.png", 0.85, allCards[c].region)) {
                                hasRefreshBtn = true;
                                break;
                            }
                        }

                        if (hasRefreshBtn) {
                            appendLog("✅ 檢測到刷新按鈕，準備上滑至第二頁獲取完整任務清單...");
                            SCRIPT_STATE = "SCAN_TASKS_PAGE2";
                        } else {
                            appendLog("ℹ️ 無可刷新任務，跳過刷新步驟。");
                            SCRIPT_STATE = "EXIT_TASK";
                        }
                        break;

                    case "SCAN_TASKS_PAGE2":
                        appendLog("📜 上滑至第二頁以獲取完整每日與周度任務...");
                        CommonUtils.compatSwipe(860, 1030, 860, 500, 300, "上滑至第二頁");
                        sleep(800);

                        var p2Screen = CommonUtils.getResizedScreen();
                        if (p2Screen) {
                            activeTasks = [];
                            
                            // 遍歷 4 個日常卡片文字區進行局部 OCR 并記錄卡片索引
                            dailyOcrRegions.forEach(function(item, idx) {
                                var clip = images.clip(p2Screen, item.rect[0], item.rect[1], item.rect[2], item.rect[3]);
                                var text = CommonUtils.recognizeText ? CommonUtils.recognizeText(clip) : "";
                                clip.recycle();
                                var cleaned = cleanOcrText(text);
                                if (cleaned && cleaned.length >= 3) {
                                    activeTasks.push({
                                        name: cleaned,
                                        isWeekly: false,
                                        cardIndex: idx
                                    });
                                }
                            });

                            // 遍歷 3 個周度卡片文字區進行局部 OCR 并記錄卡片索引
                            weeklyOcrRegions.forEach(function(item, idx) {
                                var clip = images.clip(p2Screen, item.rect[0], item.rect[1], item.rect[2], item.rect[3]);
                                var text = CommonUtils.recognizeText ? CommonUtils.recognizeText(clip) : "";
                                clip.recycle();
                                var cleaned = cleanOcrText(text);
                                if (cleaned && cleaned.length >= 3) {
                                    activeTasks.push({
                                        name: cleaned,
                                        isWeekly: true,
                                        cardIndex: idx
                                    });
                                }
                            });

                            p2Screen.recycle();
                            var taskNames = activeTasks.map(function(t) { return t.name; });
                            appendLog("📊 第二頁任務局部掃描完成，活躍任務: " + taskNames.join(", "));
                            SCRIPT_STATE = "DO_REFRESH";
                        } else {
                            appendLog("⚠️ 無法獲取第二頁截圖，重試...");
                        }
                        break;

                    case "DO_REFRESH":
                        appendLog("📜 下滑回第一頁以準備執行刷新...");
                        CommonUtils.compatSwipe(860, 945, 860, 1530, 300, "下滑回第一頁");
                        sleep(800);

                        // 讀取使用者設定的刷新優先級
                        var dailyPriorities = [];
                        var weeklyPriorities = [];

                        for (var i = 1; i <= 4; i++) {
                            var dVal = storage.get("DailyChallenge_Daily_" + i, "");
                            if (dVal && dVal !== "未選擇" && dVal !== "None") dailyPriorities.push(dVal);
                            
                            var wVal = storage.get("DailyChallenge_Weekly_" + i, "");
                            if (wVal && wVal !== "未選擇" && wVal !== "None") weeklyPriorities.push(wVal);
                        }

                        appendLog("📈 使用者刷新優先級 - 日常: " + JSON.stringify(dailyPriorities) + " | 周度: " + JSON.stringify(weeklyPriorities));

                        // 星期感知決策：1-4 優先周任務，5-7(0) 優先日任務
                        var dayOfWeek = new Date().getDay(); // 0 = 星期日, 1-6 = 星期一~六
                        var priorityList = [];

                        if (dayOfWeek >= 1 && dayOfWeek <= 4) {
                            appendLog("📅 今日為星期一~四，【優先刷新周度任務】");
                            priorityList = weeklyPriorities.concat(dailyPriorities);
                        } else {
                            appendLog("📅 今日為星期五~日，【優先刷新日常任務】");
                            priorityList = dailyPriorities.concat(weeklyPriorities);
                        }

                        var targetTask = null;

                        // 尋找符合優先順序且當前活躍的任務
                        for (var p = 0; p < priorityList.length; p++) {
                            var kw = priorityList[p];
                            var found = false;
                            for (var t = 0; t < activeTasks.length; t++) {
                                // 💡 升級：使用智慧模糊比對
                                if (isFuzzyMatch(activeTasks[t].name, kw)) {
                                    targetTask = activeTasks[t];
                                    found = true;
                                    break;
                                }
                            }
                            if (found) break;
                        }

                        if (targetTask) {
                            appendLog("🎯 確定要刷新的目標任務: " + targetTask.name + " (是否為周任務: " + targetTask.isWeekly + ")");
                            
                            // 🚀 核心優化：直接根據第二頁掃描得到的 1-to-1 卡片索引，完美定位第一頁的對應卡片！
                            // 徹底免除 `cardArea` 複雜檢測與第一頁的二次 OCR 裁剪！
                            var cardsToScan = targetTask.isWeekly ? weeklyCardRegions : dailyCardRegions;
                            var targetCard = cardsToScan[targetTask.cardIndex];

                            if (targetCard) {
                                appendLog("🎯 成功定位目標卡片位置，執行刷新點擊...");
                                var rPos = targetCard.refreshPos;
                                // 點擊該卡片右上角的刷新按鈕
                                CommonUtils.offsetClick(rPos[0], rPos[1], "任務刷新按鈕");
                                sleep(1200);

                                // 點擊二次確認對話框的「確認」按鈕 (650, 1030)
                                CommonUtils.compatClick(650, 1030, "確認刷新任務");
                                sleep(2000);
                                appendLog("✅ 任務已成功刷新！");
                            } else {
                                appendLog("⚠️ 無法定位到目標任務卡片，跳過此刷新步驟。");
                            }
                        } else {
                            appendLog("ℹ️ 未在目前活躍任務中發現符合優先級設定的任務，跳過刷新。");
                        }

                        SCRIPT_STATE = "EXIT_TASK";
                        break;

                    case "EXIT_TASK":
                        appendLog("🏠 每日挑戰任務執行完畢，返回主畫面...");
                        CommonUtils.returnToMainScreen();
                        if (screen) screen.recycle();
                        appendLog("🎉 每日挑戰任務安全結束！");
                        return; // 結束任務
                }

                if (screen) screen.recycle();
                loopCount++;
                sleep(500);
            }
        } catch (e) {
            appendLog("❌ 活動每日挑戰模組發生異常: " + e.message, true);
        }
    }
};
