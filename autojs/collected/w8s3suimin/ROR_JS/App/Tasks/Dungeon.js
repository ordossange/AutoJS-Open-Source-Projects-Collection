module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        var PathResolver = require("../Utils/PathResolver.js");
        CommonUtils.init(context);

        var DUNGEON_MODE = storage.get("Dungeon_Mode", 0); // 0: 手動, 1: 自動
        var TARGET_LEVEL = (DUNGEON_MODE === 1) ? "100" : storage.get("Dungeon_TargetLevel", "100");
        var SWEEP_TYPE = (DUNGEON_MODE === 1) ? "Hard" : (storage.get("Dungeon_Diff", 1) === 0 ? "Normal" : "Hard");
        var SWEEP_TOTAL_COUNT = 3;
        var targetVX, targetVY; // 用於跨狀態傳遞等級圖標座標
        var manualSwipeCount = 0; // 手動模式滑動計數器

        var SCRIPT_STATE = "CHECK_INIT";


        var SEARCH_REGION = [0, 0, 506, 775]; // 限制 Y < 775 (506x900 找圖空間座標)

        appendLog("🚀 地下城模組重構版啟動");

        try {
            while (true) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (SCRIPT_STATE) {
                    case "CHECK_INIT":
                        // 使用共用函數確保回到主畫面並點擊玩法
                        if (CommonUtils.openGameplayPanel("玩法")) {
                            SCRIPT_STATE = "OPEN_DUNGEON_PANEL";
                            retryCount = 0;
                            sleep(1000); // 面板展開動畫延遲
                        }
                        break;

                    case "OPEN_DUNGEON_PANEL":
                        var pDungeon = CommonUtils.isImageVisible(screen, "Btn_Dungeon.png", 0.8);
                        if (pDungeon) {
                            appendLog("✅ 找到地下城圖標");
                            // 檢查任務完成圖標 (Ico_Times_3of3) 偏移範圍 (0, 150, 98*40)
                            var region = [pDungeon.x + 0, pDungeon.y + 150, 98, 40];
                            if (CommonUtils.isImageVisible(screen, "Ico_Times_3of3.png", 0.9, region)) {
                                appendLog("🎉 [跳過] 偵測到地下城任務已達3/3完成，直接跳過地下城任務！");
                                CommonUtils.multiClick(10, 1592, 3, 300, "關閉面板返回");
                                if (screen) screen.recycle();
                                return;
                            }
                            CommonUtils.offsetClick(pDungeon.x + 20, pDungeon.y + 20, "地下城");
                            sleep(2000);
                            SCRIPT_STATE = "FIND_LEVEL";
                        }
                        break;

                    case "FIND_LEVEL":
                        var freshScreen = CommonUtils.getResizedScreen();
                        if (!freshScreen) break;

                        var lvPos = null;
                        if (DUNGEON_MODE === 1) {
                            // --- 自動模式邏輯 ---
                            appendLog("🤖 自動模式：滑動至最下方...");
                            // 先執行三次長滑動確保到底部
                            for (var s = 0; s < 3; s++) {
                                CommonUtils.compatSwipe(450, 1140, 450, 300, 500);
                                sleep(1000);
                            }

                            // 重新獲取滑動後的畫面
                            if (freshScreen) freshScreen.recycle();
                            freshScreen = CommonUtils.getResizedScreen();
                            if (!freshScreen) break;

                            // 定義搜尋等級範圍 (120 -> 30)
                            var levels = ["120", "110", "100", "90", "80", "70", "60", "50", "40", "30"];
                            for (var i = 0; i < levels.length; i++) {
                                var lv = levels[i];

                                // 自 80 等開始，嘗試搜尋前先向下拖曳一段距離以拉出低階關卡
                                if (i >= 3) { // 0:110, 1:100, 2:90, 3:80
                                    appendLog("🔄 未找到高難度關卡，向下拖曳搜尋 " + lv + "...");
                                    CommonUtils.compatSwipe(450, 500, 450, 710, 500, "向下拖曳");
                                    sleep(2200);
                                    if (freshScreen) freshScreen.recycle();
                                    freshScreen = CommonUtils.getResizedScreen();
                                    if (!freshScreen) break;
                                }

                                var pos = CommonUtils.isImageVisible(freshScreen, "DG_Level_" + lv + ".png", 0.8, SEARCH_REGION);
                                if (pos) {
                                    appendLog("📍 自動檢測到等級 " + lv + "，搜尋掃蕩按鈕...");
                                    var foundBtn = false;
                                    var types = ["Hard", "Normal"]; // 優先嘗試困難掃蕩
                                    var sweepFirstColor = "#59ACFF";
                                    var sweepPoints = [
                                        [-10, 0, "#58ABFE"],
                                        [70, 9, "#58ABFE"],
                                        [69, -8, "#57AAFD"],
                                        [76, 1, "#57AAFD"]
                                    ];

                                    for (var t = 0; t < types.length; t++) {
                                        var type = types[t];
                                        var offsetX = (type === "Hard") ? 160 : 0;
                                        var regionWidth = 160;
                                        appendLog("💡 [Debug] 搜尋掃蕩按鈕: " + type + ", pos.x=" + pos.x + ", pos.y=" + pos.y + ", offsetX=" + offsetX + ", regionWidth=" + regionWidth);
                                        
                                        // 限制 regionWidth 不可超出螢幕邊界
                                        if (pos.x + offsetX + regionWidth > 506) {
                                            regionWidth = 506 - (pos.x + offsetX);
                                        }
                                        
                                        var startY = Math.max(0, pos.y - 10);
                                        var regionHeight = 220;
                                        if (startY + regionHeight > 900) {
                                            regionHeight = 900 - startY;
                                        }
                                        
                                        // 在等級圖標右側區域搜尋掃蕩按鈕
                                        var pS = null;
                                        try {
                                            pS = images.findMultiColors(freshScreen, sweepFirstColor, sweepPoints, {
                                                region: [pos.x + offsetX, startY, regionWidth, regionHeight]
                                            });
                                        } catch (e) {
                                            appendLog("⚠️ [Debug] findMultiColors 出錯: " + e.message);
                                        }
                                        
                                        if (pS) {
                                            lvPos = pos;
                                            TARGET_LEVEL = lv;
                                            SWEEP_TYPE = type;
                                            foundBtn = true;
                                            break;
                                        }
                                    }
                                    if (foundBtn) break;
                                }
                            }
                            if (!lvPos) {
                                appendLog("⚠️ 自動模式：未找到任何可掃蕩的等級");
                                SCRIPT_STATE = "EXIT_TASK";
                            }
                        } else {
                            // --- 手動模式邏輯 ---
                            lvPos = CommonUtils.isImageVisible(freshScreen, "DG_Level_" + TARGET_LEVEL + ".png", 0.8, SEARCH_REGION);
                        }

                        if (lvPos) {
                            // 紀錄座標並轉移至掃蕩狀態
                            targetVX = lvPos.x;
                            targetVY = lvPos.y;
                            SCRIPT_STATE = "EXECUTE_SWEEP";
                        } else if (DUNGEON_MODE !== 1) {
                            manualSwipeCount++;
                            if (manualSwipeCount > 3) {
                                appendLog("⚠️ 手動模式：已嘗試滑動 3 次仍未找到等級 " + TARGET_LEVEL + "，結束任務");
                                SCRIPT_STATE = "EXIT_TASK";
                            } else {
                                // 手動模式若找不到則執行單次滑動搜尋
                                appendLog("🔄 找不到等級 " + TARGET_LEVEL + " (嘗試第 " + manualSwipeCount + " 次滑動)，執行拖曳尋找...");
                                CommonUtils.compatSwipe(450, 1140, 450, 530, 800, "滑動找等級");
                                sleep(1500);
                            }
                        }
                        if (freshScreen) freshScreen.recycle();
                        break;

                    case "EXECUTE_SWEEP":
                        var sweepFirstColor = "#59ACFF";
                        var sweepPoints = [
                            [-10, 0, "#58ABFE"],
                            [70, 9, "#58ABFE"],
                            [69, -8, "#57AAFD"],
                            [76, 1, "#57AAFD"]
                        ];

                        var offsetX = (SWEEP_TYPE === "Hard") ? 160 : 0;
                        var regionWidth = 160;

                        function executeSingleSweep(indexLabel) {
                            for (var retry = 0; retry < 5; retry++) {
                                if (context.checkPause) context.checkPause();
                                var sLoop = CommonUtils.getResizedScreen();
                                if (!sLoop) { sleep(400); continue; }

                                // 限制 regionWidth 不可超出螢幕邊界
                                if (targetVX + offsetX + regionWidth > 506) {
                                    regionWidth = 506 - (targetVX + offsetX);
                                }

                                // 在 targetVX, targetVY 的偏移區域尋找按鈕
                                var pSweep = images.findMultiColors(sLoop, sweepFirstColor, sweepPoints, {
                                    region: [targetVX + offsetX, targetVY, regionWidth, 200]
                                });

                                if (pSweep) {
                                    appendLog("🚀 執行第 " + indexLabel + " 次掃蕩點擊...");
                                    CommonUtils.offsetClick(pSweep.x + 33, pSweep.y, "掃蕩按鈕");
                                    sLoop.recycle();
                                    sleep(800);
                                    // 關閉領取獎勵彈窗 (座標 650, 1050)
                                    CommonUtils.compatClick(504, 1030, "確認");
                                    sleep(800);
                                    CommonUtils.compatClick(890, 1510, "關閉獎勵面板");
                                    sleep(800);
                                    return true;
                                }
                                sLoop.recycle();
                                sleep(1000);
                            }
                            return false;
                        }

                        function getDungeonRewardCount() {
                            var reg = [199, 94, 43, 22];
                            var curScr = CommonUtils.getResizedScreen();
                            if (!curScr) return null;
                            var clip = images.clip(curScr, reg[0], reg[1], reg[2], reg[3]);
                            curScr.recycle();
                            var rawText = CommonUtils.recognizeText ? CommonUtils.recognizeText(clip) : "";
                            clip.recycle();
                            if (!rawText) return null;
                            var clean = rawText.replace(/\s+/g, "")
                                               .replace(/[vV]\/?/g, "1/")
                                               .replace(/[oO]/g, "0")
                                               .replace(/[sS]/g, "5")
                                               .replace(/[iIlL]/g, "1")
                                               .replace(/[zZ]/g, "2")
                                               .replace(/[qQ]/g, "9");
                            var match = clean.match(/(\d+)\/(\d+)/);
                            if (match) {
                                return { current: parseInt(match[1]), total: parseInt(match[2]), raw: rawText };
                            }
                            return { current: null, total: null, raw: rawText };
                        }

                        appendLog("📍 準備執行地下城掃蕩: 等級 " + TARGET_LEVEL + " (" + (SWEEP_TYPE === "Hard" ? "困難" : "普通") + ")");

                        // 1. 默認執行三次掃蕩
                        for (var i = 1; i <= SWEEP_TOTAL_COUNT; i++) {
                            if (!executeSingleSweep(i)) {
                                appendLog("⚠️ 在第 " + i + " 次掃蕩時找不到按鈕，提前結束！");
                                break;
                            }
                        }

                        // 2. 默認三次掃蕩完成後，檢測今日領獎次數是否已達 3/3，不足則原地補按
                        appendLog("🔍 默認掃蕩完成，開始進行任務完成次數確認...");
                        sleep(1200);

                        var maxVerifyRounds = 3;
                        for (var round = 1; round <= maxVerifyRounds; round++) {
                            if (context.checkPause) context.checkPause();
                            var countInfo = getDungeonRewardCount();
                            if (countInfo && countInfo.current !== null) {
                                appendLog("🔍 今日領獎次數確認: " + countInfo.current + "/" + countInfo.total + " (OCR 辨識: \"" + countInfo.raw + "\")");
                                if (countInfo.current >= countInfo.total) {
                                    appendLog("🎉 確認地下城次數已達 " + countInfo.current + "/" + countInfo.total + "，完成任務！");
                                    break;
                                } else {
                                    var missing = countInfo.total - countInfo.current;
                                    appendLog("⚠️ 檢測到次數不足 (" + countInfo.current + "/" + countInfo.total + ")，原地補掃蕩 " + missing + " 次...");
                                    for (var m = 1; m <= missing; m++) {
                                        if (!executeSingleSweep("補" + m)) {
                                            appendLog("⚠️ 補掃蕩第 " + m + " 次時未找到按鈕！");
                                            break;
                                        }
                                    }
                                    sleep(1200);
                                }
                            } else {
                                appendLog("⚠️ 次數 OCR 未能明確辨識 (結果: \"" + (countInfo ? countInfo.raw : "null") + "\")，結束檢測。");
                                break;
                            }
                        }

                        SCRIPT_STATE = "EXIT_TASK";
                        break;

                    case "EXIT_TASK":
                        appendLog("🎉 地下城掃蕩完成，執行返回主畫面...");
                        CommonUtils.returnToMainScreen();
                        if (screen) screen.recycle();
                        return;
                }
                if (screen) screen.recycle();
                sleep(1000);
            }
        } catch (e) {
            appendLog("⚠️ Dungeon 執行異常: " + e.message, true);
        }
    }
};