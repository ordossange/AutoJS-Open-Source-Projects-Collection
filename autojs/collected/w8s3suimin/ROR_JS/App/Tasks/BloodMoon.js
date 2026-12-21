module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var MAX_AWARD = storage.get("Moon_MaxAward", 10);
        var DEATH_LIMIT = storage.get("Moon_DeathMax", 3);
        appendLog("🎯 紅月領獎上限設為: " + MAX_AWARD + " 次");
        appendLog("💀 紅月死亡（復活）上限設為: " + (DEATH_LIMIT > 0 ? DEATH_LIMIT + " 次" : "無限制"));

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        // --- 輔助函數：上傳紅月完成次數 ---
        function uploadBloodMoonCount(count) {
            if (count <= 0) return;
            try {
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
                                var isSuccess = SupabaseAPI.updateBloodMoonCount(authCode, gameAccount, serverName, charSlot, count);
                                if (isSuccess) {
                                    appendLog("✅ 紅月完成次數 (" + count + ") 已同步至雲端！");
                                }
                            } catch (errInner) {
                                appendLog("⚠️ 執行緒內上傳發生例外: " + errInner);
                            }
                        });
                    }
                }
            } catch(e) {
                appendLog("⚠️ 上傳紅月次數發生錯誤: " + e.message);
            }
        }

        // 輔助函數：取得帶有 +-range 隨機偏移的座標數值 (預設 range = 20)
        function rand(base, range) {
            range = (range !== undefined) ? range : 20;
            return base + Math.floor(Math.random() * (range * 2 + 1)) - range;
        }

        // ==========================================
        // 核心邏輯
        // ==========================================
        var SCRIPT_STATE = "CHECK_MAIN";
        var lastMovingTime = Date.now();
        var lastLogTime = 0;
        var awardCount = 0;
        var deathCount = 0;
        var checkCaseFailCount = 0;
        var cumulativeIdleMs = 0;
        var lastCheckTime = Date.now();
        var noInteractCount = 0;
        var slowModeEndTime = 0;
        var notInBattleCount = 0;
        var notInTaskZoneCount = 0;
        CommonUtils.CheckCase = false;

        // --- 獨立重試與計數器解耦 ---
        var levelSelectRetry = 0;
        var findCircleRetry = 0;
        var clickCircleCount = 0;
        var navigateRetry = 0;
        var startRunTime = 0;
        var kafraFailCount = 0;
        var moonLevelSwipeCount = 0;
        var autoLastFoundLevel = null;
        var currentTargetLevel = null;
        var rewardFailCount = 0;

        var proceedFirstColor = "#58AAFC";
        var proceedPoints = [
            [91, -1, "#56A7F8"],
            [9, -11, "#5AACFC"],
            [80, 13, "#5AABFB"]
        ];

        appendLog("🌕 紅月任務啟動");

        try {
            while (true) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                if (CommonUtils.autoResurrect(screen)) {
                    if (DEATH_LIMIT > 0) {
                        deathCount++;
                        appendLog("⚠️ 偵測到角色死亡並自動復活！當前累積死亡次數: " + deathCount + " / " + DEATH_LIMIT);
                        if (deathCount >= DEATH_LIMIT) {
                            appendLog("❌ 累積死亡次數已達設定上限 (" + DEATH_LIMIT + ")，為避免無意義重覆送頭，強制跳出紅月任務！", true);
                            uploadBloodMoonCount(awardCount);
                            screen.recycle();
                            return;
                        }
                    } else {
                        appendLog("⚠️ 偵測到角色死亡並自動復活！(死亡上限已設為0，不限死亡次數)");
                    }
                    SCRIPT_STATE = "CHECK_MAIN";
                    screen.recycle();
                    sleep(200);
                    continue;
                }

                // === 狀態監測 (CommonUtils.CheckCase) ===
                if (CommonUtils.CheckCase) {
                    appendLog("🔍 [CheckCase] 偵測次數過多，重新確認當前位置...");
                    var inBattle = images.findMultiColors(screen, "#57A7F7", [
                        [14, 12, "#E0F0F4"],
                        [26, 0, "#DFEFF3"],
                        [11, 23, "#65B2FF"],
                        [28, 24, "#58A7F7"]
                    ], { region: [450, 678, 56, 152], threshold: 15 });

                    var fallbackState = inBattle ? "AWARD_LOOP" : CommonUtils.Case_Check(screen, {
                        "CHECK_MAIN": ["Main_Screen.png", "Btn_Main_Menu.png"],
                        "SELECT_LEVEL": ["Btn_Blood_Moon.png"],
                        "AWARD_LOOP": ["Task_Btn_Interact.png"]
                    });

                    if (fallbackState) {
                        appendLog("🔄 [CheckCase] 自動切換狀態至: " + fallbackState);
                        SCRIPT_STATE = fallbackState;
                        CommonUtils.CheckCase = false;
                        levelSelectRetry = 0;
                        findCircleRetry = 0;
                        clickCircleCount = 0;
                        navigateRetry = 0;
                        checkCaseFailCount = 0;
                    } else {
                        checkCaseFailCount++;
                        appendLog("⚠️ [CheckCase] 無法識別當前畫面 (第 " + checkCaseFailCount + " 次)，嘗試執行盲點返回...");
                        if (checkCaseFailCount >= 3) {
                            appendLog("🚨 [CheckCase] 連續失敗達上限，強制返回主城重試...");
                            SCRIPT_STATE = "FORCE_RESET_LOCATION";
                            CommonUtils.CheckCase = false;
                            levelSelectRetry = 0;
                            findCircleRetry = 0;
                            clickCircleCount = 0;
                            navigateRetry = 0;
                            checkCaseFailCount = 0;
                        } else {
                            CommonUtils.multiClick(10, 1592, 3, 300);
                            CommonUtils.CheckCase = false;
                        }
                    }
                }

                switch (SCRIPT_STATE) {
                    case "CHECK_MAIN":
                        if (CommonUtils.returnToMainScreen()) {
                            if (!CommonUtils.isImageVisible(screen, "Floating_Task.png")) {
                                appendLog("⚠️ 未偵測到任務懸浮窗，點擊 (670, 200) 嘗試開啟...");
                                CommonUtils.compatClick(670, 200, "開啟任務欄"); sleep(800);
                            }
                            SCRIPT_STATE = "GOTO_BM_PANEL";
                        }
                        break;

                    case "GOTO_BM_PANEL":
                        appendLog("👉 [動作] 確保在主畫面並開啟玩法面板");
                        if (!CommonUtils.openGameplayPanel("玩法")) {
                            appendLog("⚠️ 無法確認在主畫面，返回 CHECK_MAIN 重試...");
                            SCRIPT_STATE = "CHECK_MAIN";
                            break;
                        }
                        var checkCount = 0;
                        var isPanelOpened = false;
                        while (checkCount < 5) {
                            sleep(300);
                            var freshScreen = CommonUtils.getResizedScreen();
                            var btnPos = CommonUtils.findImagePos(freshScreen, "Btn_Blood_Moon.png");
                            if (btnPos) {
                                appendLog("✅ [驗證成功] 紅月鈕出現了");
                                isPanelOpened = true;
                                // 檢查任務完成圖標 (Ico_Times_3of3) 偏移範圍 (0, 130, 100*40)
                                var region = [btnPos.x + 0, btnPos.y + 130, 100, 40];
                                if (CommonUtils.isImageVisible(freshScreen, "Ico_Times_3of3.png", 0.9, region)) {
                                    var onlyExp = storage.get("Moon_OnlyExp", false);
                                    if (onlyExp || MAX_AWARD <= 3) {
                                        appendLog("ℹ️ [跳過] 偵測到紅月任務已達3/3完成" + (onlyExp ? "，且使用者勾選【只領取經驗獎勵】" : "，且設定次數小於等於3") + "，直接跳過紅月任務！");
                                        uploadBloodMoonCount(3);
                                        CommonUtils.returnToMainScreen();
                                        if (storage.get("Moon_ReturnKafra", false)) {
                                            appendLog("🗺️ [選項生效] 任務結束，執行返回主城...");
                                            CommonUtils.backToKafra();
                                        }
                                        if (freshScreen) freshScreen.recycle();
                                        if (screen) screen.recycle();
                                        return;
                                    }
                                }
                                SCRIPT_STATE = "SELECT_LEVEL";
                                levelSelectRetry = 0;
                                moonLevelSwipeCount = 0;
                                autoLastFoundLevel = null;
                                if (freshScreen) freshScreen.recycle();
                                break;
                            }
                            if (freshScreen) freshScreen.recycle();
                            checkCount++;
                        }
                        if (!isPanelOpened) {
                            appendLog("🚨 等待玩法面板展開超時，觸發 CheckCase");
                            CommonUtils.CheckCase = true;
                        }
                        break;
 
                    case "SELECT_LEVEL":
                        var btnBM = CommonUtils.findImagePos(screen, "Btn_Blood_Moon.png");
                        if (btnBM) {
                            CommonUtils.offsetClick(btnBM.centerX, btnBM.centerY, "進入紅月面板");
                            sleep(1000);
                            // 重新擷取畫面，避免使用舊的截圖導致同一輪尋找失敗
                            screen.recycle();
                            screen = CommonUtils.getResizedScreen();
                            if (!screen) { sleep(400); break; }
                        } else {
                            levelSelectRetry++;
                            if (levelSelectRetry >= 5) {
                                appendLog("🚨 找不到紅月入口按鈕，觸發 CheckCase");
                                CommonUtils.CheckCase = true;
                            }
                        }

                        var levelOpt = storage.get("Moon_Level", "自動");
                        var levels = [118, 111, 108, 101, 98, 91, 88, 81, 78, 71, 68, 61, 58, 48, 38, 29, 1];

                        if (levelOpt === "自動") {
                            // --- 自動模式 ---
                            // 在 (9, 292, 166, 220) 區域搜尋是否有任意等級圖標
                            var foundLv = null;
                            var topIcon = null;
                            for (var i = 0; i < levels.length; i++) {
                                var lv = levels[i];
                                var iconPos = CommonUtils.findImagePos(screen, "BM_Level_" + lv + ".png", 0.85, [9, 292, 166, 220]);
                                if (iconPos) {
                                    foundLv = lv;
                                    topIcon = iconPos;
                                    break;
                                }
                            }

                            if (topIcon) {
                                // 判斷是否為最高的三種等級 (levels[0], levels[1], levels[2])
                                var isTopThree = (foundLv === levels[0] || foundLv === levels[1] || foundLv === levels[2]);
                                
                                if (isTopThree || foundLv === autoLastFoundLevel) {
                                    appendLog("🎯 [自動] 確定最左上角為目標最高等級: " + foundLv);
                                    var region = [topIcon.x, topIcon.y + 130, 160, 60];
                                    var btnProceed = images.findMultiColors(screen, proceedFirstColor, proceedPoints, { region: region });
                                    if (btnProceed) {
                                        currentTargetLevel = foundLv;
                                        CommonUtils.offsetClick(btnProceed.x + 45, btnProceed.y, "前往按鈕");
                                        sleep(1000);
                                        SCRIPT_STATE = "VERIFY_PROCEED";
                                        levelSelectRetry = 0;
                                        moonLevelSwipeCount = 0;
                                        autoLastFoundLevel = null;
                                    } else {
                                        appendLog("⚠️ [自動] 找到圖標但未在下方找到前往按鈕，可能是按鈕顯示不全，嘗試滑動");
                                        if (moonLevelSwipeCount < 4) {
                                            CommonUtils.compatSwipe(45, rand(760, 20), 45, rand(1240, 20), 500, "自動模式：修正位置，向下滑動");
                                            moonLevelSwipeCount++;
                                            sleep(1000);
                                        } else {
                                            appendLog("🚨 [自動] 已達最大滑動次數仍無法前往，取消任務");
                                            uploadBloodMoonCount(awardCount);
                                            if (screen) screen.recycle();
                                            return;
                                        }
                                    }
                                } else {
                                    // 不是前三等級，且和上一次找到的不同，先下滑看看有沒有更高等級 (往上翻頁)
                                    appendLog("ℹ️ [自動] 最左上角等級 " + foundLv + " 非前三等級，嘗試向下滑動確認是否有更高等級...");
                                    autoLastFoundLevel = foundLv;
                                    if (moonLevelSwipeCount < 4) {
                                        CommonUtils.compatSwipe(45, rand(760, 20), 45, rand(1240, 20), 500, "自動模式：嘗試往上翻頁確認最頂端");
                                        moonLevelSwipeCount++;
                                        sleep(1000);
                                    } else {
                                        // 達限制仍無法確認更高等級，直接以當前等級前往
                                        appendLog("⚠️ [自動] 達滑動限制仍無法確認更高等級，以當前等級 " + foundLv + " 前往");
                                        var region = [topIcon.x, topIcon.y + 130, 160, 60];
                                        var btnProceed = images.findMultiColors(screen, proceedFirstColor, proceedPoints, { region: region });
                                        if (btnProceed) {
                                            currentTargetLevel = foundLv;
                                            CommonUtils.offsetClick(btnProceed.x + 45, btnProceed.y, "前往按鈕");
                                            sleep(1000);
                                            SCRIPT_STATE = "VERIFY_PROCEED";
                                            levelSelectRetry = 0;
                                            moonLevelSwipeCount = 0;
                                            autoLastFoundLevel = null;
                                        } else {
                                            uploadBloodMoonCount(awardCount);
                                            if (screen) screen.recycle();
                                            return;
                                        }
                                    }
                                }
                            } else {
                                // 最左上角無圖標，代表可能被往下滑動過，執行向下滑動 (往上翻頁)
                                if (moonLevelSwipeCount < 4) {
                                    CommonUtils.compatSwipe(45, rand(760, 20), 45, rand(1240, 20), 500, "自動模式：最左上角無圖標，向下滑動");
                                    moonLevelSwipeCount++;
                                    sleep(1000);
                                } else {
                                    appendLog("🚨 [自動] 滑動 4 次仍未在最左上角找到圖標，直接取消紅月任務！", true);
                                    uploadBloodMoonCount(awardCount);
                                    if (screen) screen.recycle();
                                    return;
                                }
                            }
                        } else {
                            // --- 特定等級模式 ---
                            var targetLevel = parseInt(levelOpt);
                            var targetImg = "BM_Level_" + targetLevel + ".png";
                            var targetIcon = CommonUtils.findImagePos(screen, targetImg);

                            if (targetIcon) {
                                appendLog("📍 找到目標等級 " + targetLevel + " 關卡，搜尋前往按鈕");
                                var region = [targetIcon.x, targetIcon.y + 140, 155, 50];
                                var btnProceed = images.findMultiColors(screen, proceedFirstColor, proceedPoints, { region: region });
                                if (btnProceed) {
                                    currentTargetLevel = targetLevel;
                                    CommonUtils.offsetClick(btnProceed.x + 45, btnProceed.y, "前往按鈕");
                                    sleep(1000);
                                    SCRIPT_STATE = "VERIFY_PROCEED";
                                    levelSelectRetry = 0;
                                    moonLevelSwipeCount = 0;
                                } else {
                                    appendLog("⚠️ 找到目標等級但前往按鈕被截斷，執行滑動將其拉起");
                                    if (moonLevelSwipeCount < 4) {
                                        CommonUtils.compatSwipe(45, rand(1240, 20), 45, rand(760, 20), 500, "上滑翻頁");
                                        moonLevelSwipeCount++;
                                        sleep(1000);
                                    } else {
                                        appendLog("🚨 達到最大滑動次數仍無法點擊按鈕，取消紅月任務！", true);
                                        uploadBloodMoonCount(awardCount);
                                        if (screen) screen.recycle();
                                        return;
                                    }
                                }
                            } else {
                                // 尋找畫面上其它可見等級以判斷方向
                                var visibleLevel = null;
                                for (var i = 0; i < levels.length; i++) {
                                    var lv = levels[i];
                                    if (CommonUtils.isImageVisible(screen, "BM_Level_" + lv + ".png")) {
                                        visibleLevel = lv;
                                        break;
                                    }
                                }

                                if (visibleLevel !== null) {
                                    appendLog("ℹ️ 未找到目標等級 " + targetLevel + "，但看見等級 " + visibleLevel + "，判斷滑動方向...");
                                    if (moonLevelSwipeCount < 4) {
                                        if (targetLevel < visibleLevel) {
                                            appendLog("🔽 目標等級較低，執行上滑翻頁 (往下滑動)");
                                            CommonUtils.compatSwipe(45, rand(1240, 20), 45, rand(760, 20), 500, "上滑翻頁");
                                        } else {
                                            appendLog("🔼 目標等級較高，執行下滑翻頁 (往上滑動)");
                                            CommonUtils.compatSwipe(45, rand(760, 20), 45, rand(1240, 20), 500, "下滑翻頁");
                                        }
                                        moonLevelSwipeCount++;
                                        sleep(1000);
                                    } else {
                                        appendLog("🚨 已達到最大滑動尋找次數 (4次) 仍未找到目標等級 " + targetLevel + "，取消紅月任務！", true);
                                        uploadBloodMoonCount(awardCount);
                                        if (screen) screen.recycle();
                                        return;
                                    }
                                } else {
                                    // 畫面上完全沒看到任何關卡圖標，可能面板未加載完或位置異常
                                    levelSelectRetry++;
                                    appendLog("⚠️ 未偵測到任何等級圖標，等待或重新進入 (重試 " + levelSelectRetry + "/5)");
                                    if (levelSelectRetry >= 5) {
                                        appendLog("🚨 找不到紅月入口按鈕且無等級圖標，觸發 CheckCase");
                                        CommonUtils.CheckCase = true;
                                        levelSelectRetry = 0;
                                    }
                                    sleep(1000);
                                }
                            }
                        }
                        break;
 
                    case "VERIFY_PROCEED":
                        if (!images.findMultiColors(screen, proceedFirstColor, proceedPoints)) {
                            appendLog("✅ 成功跳轉關卡面板，準備確認小地圖...");
                            SCRIPT_STATE = "FIND_CIRCLE";
                            levelSelectRetry = 0;
                            findCircleRetry = 0;
                            clickCircleCount = 0;
                        } else {
                            levelSelectRetry++;
                            if (levelSelectRetry >= 5) {
                                appendLog("🚨 無法成功跳轉關卡面板，強制回城重置！");
                                SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                levelSelectRetry = 0;
                            } else {
                                SCRIPT_STATE = "SELECT_LEVEL";
                            }
                        }
                        break;

                    case "FIND_CIRCLE":
                        var isMap = CommonUtils.isImageVisible(screen, "Btn_Global_Map_Icon.png", 0.85, [1, 791, 96, 108]);
                        if (isMap) {
                            if (clickCircleCount === 0) {
                                appendLog("✅ 確認在地圖畫面，執行拉桿...");
                                
                                var swipeSuccess = false;
                                for (var i = 0; i < 3; i++) {
                                    CommonUtils.compatSwipe(765, 820, 765, 1250, 300);
                                    sleep(400); // 等待滑動動畫
                                    
                                    var checkScreen = CommonUtils.getResizedScreen();
                                    if (checkScreen) {
                                        var point = images.findMultiColors(checkScreen, "#53A4F4", [[15, 0, "#54A4F5"]], {
                                            region: [420, 453, 22, 14],
                                            threshold: 15
                                        });
                                        checkScreen.recycle();
                                        
                                        if (point) {
                                            swipeSuccess = true;
                                            appendLog("✅ 檢測到拉桿藍點已成功下滑");
                                            break;
                                        }
                                    }
                                    appendLog("⚠️ 未偵測到拉桿藍點到底，準備重試... (" + (i+1) + "/3)");
                                }
                                
                                if (!swipeSuccess) {
                                    appendLog("🚨 連續 3 次拉桿均未成功到底，強制回城重置！");
                                    SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                    findCircleRetry = 0;
                                    break;
                                }
                            }
                            
                            clickCircleCount++;
                            var clickX = 421;
                            var clickY = 660;
                            if (currentTargetLevel) {
                                switch (currentTargetLevel) {
                                    case 118: clickX = 176; clickY = 577; break;
                                    case 111: clickX = 421; clickY = 660; break;
                                    case 108: clickX = 263; clickY = 542; break;
                                    case 101: clickX = 633; clickY = 596; break;
                                    case 98:  clickX = 638; clickY = 371; break;
                                    case 91:  clickX = 675; clickY = 745; break;
                                    case 88:  clickX = 696; clickY = 417; break;
                                    case 81:  clickX = 367; clickY = 762; break;
                                    case 78:  clickX = 629; clickY = 608; break;
                                    case 71:  clickX = 376; clickY = 504; break;
                                    case 68:  clickX = 750; clickY = 941; break;
                                    case 61:  clickX = 417; clickY = 671; break;
                                    case 58:  clickX = 590; clickY = 800; break;
                                    case 48:  clickX = 280; clickY = 650; break;
                                    case 38:  clickX = 434; clickY = 995; break;
                                    case 29:  clickX = 495; clickY = 691; break;
                                    case 1:   clickX = 492; clickY = 725; break;
                                }
                            }
                            CommonUtils.compatClick(clickX, clickY, "地圖特徵點 (Lv." + currentTargetLevel + ", 第 " + clickCircleCount + " 次點擊)");
                            appendLog("🚀 已點擊特徵點，啟動 2 秒起跑監控...");
                            startRunTime = Date.now();
                            SCRIPT_STATE = "CHECK_START_RUN";
                            findCircleRetry = 0;
                        } else {
                            // 【關鍵防卡邏輯】：若先前曾成功點擊過特徵點，此時找不到特徵點代表面板已因點擊成功而消失
                            // 此時絕對不可再執行拉桿，直接轉由巡路監控接手
                            if (clickCircleCount > 0) {
                                appendLog("ℹ️ 面板已消失，判定先前點擊特徵點成功。直接轉由巡路監控接手...");
                                lastMovingTime = Date.now();
                                lastCheckTime = Date.now();
                                cumulativeIdleMs = 0;
                                CommonUtils.resetMovingCheck();
                                SCRIPT_STATE = "NAVIGATING";
                                clickCircleCount = 0;
                            } else {
                                findCircleRetry++;
                                appendLog("📍 等待小地圖圖標出現... (重試 " + findCircleRetry + "/8)");
                                sleep(500);
                                if (findCircleRetry >= 8) {
                                    appendLog("🚨 無法進入地圖畫面，強制回城重置！");
                                    SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                    findCircleRetry = 0;
                                }
                            }
                        }
                        break;
 
                    case "CHECK_START_RUN":
                        CommonUtils.closeGenericAds(screen);
                        var isMoving = CommonUtils.checkIsMoving(screen);
                        var isLoading = CommonUtils.isLoading && CommonUtils.isLoading(screen);
                        
                        if (isMoving || isLoading) {
                            appendLog("🏃 偵測到已成功起跑或過圖，進入巡路狀態");
                            lastMovingTime = Date.now();
                            lastCheckTime = Date.now();
                            cumulativeIdleMs = 0;
                            CommonUtils.resetMovingCheck();
                            SCRIPT_STATE = "NAVIGATING";
                            clickCircleCount = 0;
                        } else {
                            var elapsed = Date.now() - startRunTime;
                            if (elapsed >= 2000) {
                                appendLog("⚠️ 點擊特徵點後 2 秒內未偵測到起跑或過圖，檢查關卡面板狀態...");
                                var isMap = CommonUtils.isImageVisible(screen, "Btn_Global_Map_Icon.png", 0.85, [1, 791, 96, 108]);
                                if (isMap) {
                                    // 面板還在，說明先前點擊特徵點真的沒生效
                                    if (clickCircleCount < 2) {
                                        clickCircleCount++;
                                        var clickX = 421;
                                        var clickY = 660;
                                        if (currentTargetLevel) {
                                            switch (currentTargetLevel) {
                                                case 118: clickX = 176; clickY = 577; break;
                                                case 111: clickX = 421; clickY = 660; break;
                                                case 108: clickX = 263; clickY = 542; break;
                                                case 101: clickX = 633; clickY = 596; break;
                                                case 98:  clickX = 638; clickY = 371; break;
                                                case 91:  clickX = 675; clickY = 745; break;
                                                case 88:  clickX = 696; clickY = 417; break;
                                                case 81:  clickX = 367; clickY = 762; break;
                                                case 78:  clickX = 629; clickY = 608; break;
                                                case 71:  clickX = 376; clickY = 504; break;
                                                case 68:  clickX = 750; clickY = 941; break;
                                                case 61:  clickX = 417; clickY = 671; break;
                                                case 58:  clickX = 590; clickY = 800; break;
                                                case 48:  clickX = 280; clickY = 650; break;
                                                case 38:  clickX = 434; clickY = 995; break;
                                                case 29:  clickX = 495; clickY = 691; break;
                                                case 1:   clickX = 492; clickY = 725; break;
                                            }
                                        }
                                        CommonUtils.compatClick(clickX, clickY, "地圖特徵點 (Lv." + currentTargetLevel + ", 第 " + clickCircleCount + " 次點擊)");
                                        appendLog("🔄 重新點擊特徵點，再次啟動 2 秒起跑監控...");
                                        startRunTime = Date.now();
                                    } else {
                                        appendLog("🚨 點擊特徵點達最大嘗試次數 (2次) 仍未起跑，判定為卡點，強制回城重置！");
                                        SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                        clickCircleCount = 0;
                                    }
                                } else {
                                    // 【關鍵防卡邏輯】：面板已經消失，說明點擊已成功，只是起跑稍微延遲，交給 NAVIGATING 的發呆監控
                                    // 此處不進行任何拉桿操作，避免在面板已關閉時執行無謂重試
                                    appendLog("ℹ️ 面板已消失，判定點擊特徵點成功。轉由巡路監控接手...");
                                    lastMovingTime = Date.now();
                                    lastCheckTime = Date.now();
                                    cumulativeIdleMs = 0;
                                    CommonUtils.resetMovingCheck();
                                    SCRIPT_STATE = "NAVIGATING";
                                    clickCircleCount = 0;
                                }
                            }
                        }
                        break;

                    case "NAVIGATING":
                        CommonUtils.closeGenericAds(screen);
                        var nowTick = Date.now();
                        var tickMs = nowTick - lastCheckTime;
                        lastCheckTime = nowTick;
                        
                        if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                            lastMovingTime = nowTick;
                            if (nowTick - lastLogTime >= 5000) {
                                appendLog("⏳ 角色過圖中，暫停發呆判定...");
                                lastLogTime = nowTick;
                            }
                        } else {
                            var moving = CommonUtils.checkIsMoving(screen);
                            
                            if (moving) {
                                lastMovingTime = nowTick;
                                if (nowTick - lastLogTime >= 5000) {
                                    appendLog("🏃 巡路移動中...");
                                    lastLogTime = nowTick;
                                }
                            } else {
                                cumulativeIdleMs += tickMs;
                                var idleSec = Math.floor((nowTick - lastMovingTime) / 1000);
                                if (nowTick - lastLogTime >= 5000) {
                                    appendLog("⏳ 偵測到靜止中: " + idleSec + " 秒");
                                    lastLogTime = nowTick;
                                }
                                
                                if (idleSec >= 5) {
                                    navigateRetry++;
                                    appendLog("🛑 巡路發呆超時！重試次數: " + navigateRetry + "/2");
                                    if (navigateRetry >= 2) {
                                        appendLog("🚨 達到自動巡路重試上限，強制回城重置！");
                                        SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                        navigateRetry = 0;
                                    } else {
                                        SCRIPT_STATE = "CHECK_MAIN";
                                    }
                                    lastMovingTime = nowTick;
                                    cumulativeIdleMs = 0;
                                    if (screen) screen.recycle();
                                    continue;
                                }
                            }
                            
                            if (cumulativeIdleMs >= 15000) {
                                var nowTick = Date.now(); // 確保 nowTick 與 surrounding variables 保持正確引用
                                appendLog("🛑 累積發呆超時 (15秒)，強制回城重置！");
                                SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                levelSelectRetry = 0;
                                findCircleRetry = 0;
                                clickCircleCount = 0;
                                navigateRetry = 0;
                                cumulativeIdleMs = 0;
                                lastMovingTime = nowTick;
                                if (screen) screen.recycle();
                                continue;
                            }
                        }

                        var inBattle = images.findMultiColors(screen, "#57A7F7", [
                            [14, 12, "#E0F0F4"],
                            [26, 0, "#DFEFF3"],
                            [11, 23, "#65B2FF"],
                            [28, 24, "#58A7F7"]
                        ], { region: [450, 678, 56, 152], threshold: 15 });

                        var inTaskZone = 
                            images.findMultiColors(screen, "#FF4C69", [[10, 1, "#FE4B6B"], [11, -9, "#FF4C69"], [14, 5, "#ED4663"]], { region: [347, 129, 40, 42], threshold: 15 }) || 
                            images.findMultiColors(screen, "#FF4C6A", [[1, -4, "#FF4C6A"], [6, 5, "#FF4C6A"], [-5, 6, "#FF4C6A"]], { region: [347, 129, 40, 42], threshold: 15 }) ||
                            images.findMultiColors(screen, "#FF4C69", [[-8, 0, "#FF4B6A"], [8, 1, "#FC496B"], [1, 9, "#F44867"]], { region: [347, 129, 40, 42], threshold: 15 });

                        if (inBattle || inTaskZone) {
                            appendLog("⚔️ 抵達目的地 (戰鬥或紅月區域特徵)。");
                            levelSelectRetry = 0;
                            findCircleRetry = 0;
                            clickCircleCount = 0;
                            navigateRetry = 0;
                            cumulativeIdleMs = 0;
                            SCRIPT_STATE = "AWARD_LOOP";
                        }
                        break;

                    case "FORCE_RESET_LOCATION":
                        appendLog("🔄 [防卡死救援] 開始執行回城安全重置...");
                        if (CommonUtils.backToKafra()) {
                            appendLog("✅ 回城成功，重置所有尋路與回城計數器...");
                            levelSelectRetry = 0;
                            findCircleRetry = 0;
                            clickCircleCount = 0;
                            navigateRetry = 0;
                            kafraFailCount = 0;
                            SCRIPT_STATE = "CHECK_MAIN";
                        } else {
                            kafraFailCount++;
                            appendLog("⚠️ 回城失敗 (當前累計失敗: " + kafraFailCount + " / 3)...");
                            if (kafraFailCount >= 3) {
                                appendLog("🚨 [安全熔斷] 連續 3 次回城重置失敗，判定為嚴重介面崩潰，強制終止紅月任務！", true);
                                uploadBloodMoonCount(awardCount);
                                if (screen) screen.recycle();
                                return;
                            }
                            appendLog("🔄 嘗試執行盲點返回並等待 3 秒...");
                            CommonUtils.multiClick(10, 1592, 3, 300);
                            sleep(3000);
                            levelSelectRetry = 0;
                            findCircleRetry = 0;
                            clickCircleCount = 0;
                            navigateRetry = 0;
                            SCRIPT_STATE = "CHECK_MAIN";
                        }
                        break;

                    case "AWARD_LOOP":
                        CommonUtils.closeGenericAds(screen);
                        if (awardCount >= MAX_AWARD) {
                            appendLog("🎉 已達到領獎上限 " + MAX_AWARD + " 次，紅月任務完成！");
                            if (storage.get("Moon_ReturnKafra", false)) {
                                appendLog("🗺️ [選項生效] 任務結束，執行返回主城...");
                                CommonUtils.backToKafra();
                            }
                            uploadBloodMoonCount(awardCount);
                            if (screen) screen.recycle();
                            return; // 結束模組任務
                        }
                        var lens = CommonUtils.findImagePos(screen, "Task_Btn_Interact.png");
                        if (lens) {
                            noInteractCount = 0; // 成功找到交互按鈕，重置等待計數
                            CommonUtils.offsetClick(lens.centerX, lens.centerY, "領獎交互");
                            sleep(3200); // 等待 3200ms，讓獎勵視窗彈出

                            // --- 驗證是否有領到獎勵 ---
                            var checkScreen = CommonUtils.getResizedScreen();
                            var rewardReceived = false;
                            if (checkScreen) {
                                // 使用 CommonUtils.returnToMainScreen 中的暗色特徵判斷是否有半透明遮罩 (獎勵窗)
                                var darkColor = "#3D2513";
                                var darkPoints = [
                                    [8, 8, "#362111"],
                                    [-12, 8, "#565757"],
                                    [-3, 21, "#565757"],
                                    [-18, 27, "#565757"]
                                ];
                                var searchRegion = [0, 817, 46, 40];
                                rewardReceived = images.findMultiColors(checkScreen, darkColor, darkPoints, { region: searchRegion, threshold: 45 });
                                checkScreen.recycle();
                            }

                            if (rewardReceived) {
                                awardCount++;
                                rewardFailCount = 0;
                                appendLog("🎁 【領獎次數】: " + awardCount + " / " + MAX_AWARD + " (成功領獎)");
                            } else {
                                rewardFailCount++;
                                appendLog("⚠️ 點擊領獎但未偵測到獎勵視窗 (可能未參與戰鬥)，領獎記數不增加");
                                
                                var failLimit = (deathCount === 0) ? 2 : 3;
                                
                                if (MAX_AWARD > 3 && rewardFailCount >= failLimit) {
                                    appendLog("🚨 已連續 " + rewardFailCount + " 次領獎失敗" + (deathCount === 0 ? " (且本次無死亡)" : "") + "，判定為獎勵次數已滿，結束紅月任務！");
                                    uploadBloodMoonCount(awardCount);
                                    CommonUtils.returnToMainScreen();
                                    if (storage.get("Moon_ReturnKafra", false)) {
                                        appendLog("🗺️ [選項生效] 任務結束，執行返回主城...");
                                        CommonUtils.backToKafra();
                                    }
                                    if (screen) screen.recycle();
                                    return;
                                }
                            }

                            // 不論是否領到，都執行原本的重置與關閉邏輯
                            CommonUtils.returnToMainScreen();
                            deathCount = 0; // 只要有按到領取鈕，就重置累積死亡次數
                            levelSelectRetry = 0;
                            findCircleRetry = 0;
                            clickCircleCount = 0;
                            navigateRetry = 0;
                            notInBattleCount = 0;
                            notInTaskZoneCount = 0;
                            
                            if (awardCount < MAX_AWARD) {
                                appendLog("⏳ 啟動降速運行：15秒內拉長腳本檢查間隔，並維持原地打怪...");
                                slowModeEndTime = Date.now() + 15000;
                            }
                            sleep(1000);
                        } else {
                            var isSlowMode = Date.now() < slowModeEndTime;
                            
                            if (!isSlowMode) {
                                noInteractCount++;
                                if (noInteractCount % 25 === 0) {
                                    appendLog("🔍 等待領獎交互按鈕中... (已等待 " + (noInteractCount / 5) + " 秒)");
                                }
                            } else {
                                if (Math.random() < 0.2) { // 降速期間偶爾印出日誌
                                    appendLog("⏳ 降速運行中，維持原地打怪...");
                                }
                            }

                            // 持續偵測是否還在戰鬥地圖
                            var inBattle = images.findMultiColors(screen, "#57A7F7", [
                                [14, 12, "#E0F0F4"],
                                [26, 0, "#DFEFF3"],
                                [11, 23, "#65B2FF"],
                                [28, 24, "#58A7F7"]
                            ], { region: [450, 678, 56, 152], threshold: 15 });

                            // 驗證是否在紅月任務區域內 (由三個不同階段的圖標特徵組成)
                            var inTaskZone = 
                                // 特徵 1: 領獎時間
                                images.findMultiColors(screen, "#FF4C69", [
                                    [10, 1, "#FE4B6B"],
                                    [11, -9, "#FF4C69"],
                                    [14, 5, "#ED4663"]
                                ], { region: [347, 129, 40, 42], threshold: 15 }) || 
                                
                                // 特徵 2: 小怪出現
                                images.findMultiColors(screen, "#FF4C6A", [
                                    [1, -4, "#FF4C6A"],
                                    [6, 5, "#FF4C6A"],
                                    [-5, 6, "#FF4C6A"]
                                ], { region: [347, 129, 40, 42], threshold: 15 }) ||
                                
                                // 特徵 3: BOSS出現
                                images.findMultiColors(screen, "#FF4C69", [
                                    [-8, 0, "#FF4B6A"],
                                    [8, 1, "#FC496B"],
                                    [1, 9, "#F44867"]
                                ], { region: [347, 129, 40, 42], threshold: 15 });

                            // 若不在戰鬥地圖，且也不在紅月區域內，才判定為異常
                            if (!inBattle && !inTaskZone) {
                                if (!isSlowMode) {
                                    notInBattleCount++;
                                    // 角色死亡瞬間，戰鬥按鈕會消失導致 inBattle 為 false。
                                    // 給予約 5 秒 (25 迴圈) 的緩衝期，讓迴圈開頭的 autoResurrect 有時間能順利捕捉到死亡彈窗
                                    if (notInBattleCount >= 25) {
                                        appendLog("🚨 連續 5 秒不在戰鬥地圖中且無死亡通知 (判定為卡點或異常傳送)，自動返回主畫面重置流程...");
                                        SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                        noInteractCount = 0;
                                        notInBattleCount = 0;
                                        notInTaskZoneCount = 0;
                                        sleep(1000);
                                        if (screen) screen.recycle();
                                        continue;
                                    }
                                }
                            } else {
                                notInBattleCount = 0;
                            }

                            // 若在戰鬥地圖內，但不在紅月區域內，判定為角色亂跑
                            if (inBattle && !inTaskZone) {
                                if (!isSlowMode) {
                                    notInTaskZoneCount++;
                                    if (notInTaskZoneCount >= 25) {
                                        appendLog("🚨 連續 5 秒不在紅月任務區域內 (角色亂跑)，自動返回卡普拉重置流程...");
                                        SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                        noInteractCount = 0;
                                        notInBattleCount = 0;
                                        notInTaskZoneCount = 0;
                                        sleep(1000);
                                        if (screen) screen.recycle();
                                        continue;
                                    }
                                }
                            } else {
                                notInTaskZoneCount = 0;
                            }

                        }
                        break;
                }
                if (screen) screen.recycle();
                var currentDelay = (Date.now() < slowModeEndTime) ? 1500 : 200;
                sleep(currentDelay);
            }
        } catch (e) {
            appendLog("❌ 紅月任務發生異常: " + e.message, true);
        } finally {
            if (typeof screen !== 'undefined' && screen) { try { screen.recycle(); } catch(ex) {} }
            if (typeof freshScreen !== 'undefined' && freshScreen) { try { freshScreen.recycle(); } catch(ex) {} }
            if (typeof tmpScreen !== 'undefined' && tmpScreen) { try { tmpScreen.recycle(); } catch(ex) {} }
        }
    }
};