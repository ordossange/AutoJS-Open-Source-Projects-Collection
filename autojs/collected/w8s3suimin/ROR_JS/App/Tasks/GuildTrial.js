// ==========================================
// 任務：公會試煉 (GuildTrial.js)
// 公會試煉(740,1090)
// ==========================================

module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var lastMovingTime = Date.now();

        // 讀取設定，最大次數上限 3
        var targetTrialCount = storage.get("GuildTrial_Count", 3);
        if (targetTrialCount > 3) targetTrialCount = 3;
        var trialSec = storage.get("GuildTrial_Seconds", 60);
        if (trialSec > 90) trialSec = 90; // 上限 90 秒

        appendLog("🌑 [公會試煉] 任務啟動");
        appendLog("📊 目標次數: " + targetTrialCount + "次, 單次戰鬥等待時間: " + trialSec + "秒");

        var state = "CHECK_MAIN";
        var maxLoop = 300;
        var loopCount = 0;
        var retryCount = 0;
        var lastLogTime = 0;
        var currentAttempt = 0;
        var battleStartTime = 0;

        try {
            while (loopCount < maxLoop) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (state) {
                    case "CHECK_MAIN":
                        if (CommonUtils.returnToMainScreen()) {
                            state = "MAIN_SCREEN";
                        } else {
                            retryCount++;
                            if (retryCount > 3) {
                                appendLog("🚨 無法返回主畫面，結束任務", true);
                                if (screen) screen.recycle();
                                return false;
                            }
                        }
                        break;

                    case "MAIN_SCREEN":
                        appendLog("前往公會試煉面板...");
                        CommonUtils.compatClick(48, 1290, "公會按鈕"); sleep(1000);
                        CommonUtils.compatClick(800, 1510, "活動分頁"); sleep(1000);
                        CommonUtils.compatSwipe(856,1374,856,575,300); sleep(1000);
                        CommonUtils.compatClick(740, 950, "公會試煉鈕"); sleep(2000);
                        
                        lastMovingTime = Date.now();
                        CommonUtils.resetMovingCheck();
                        retryCount = 0;
                        state = "NAVIGATING";
                        break;

                    case "NAVIGATING":
                        CommonUtils.closeGenericAds(screen);
                        
                        // 判斷是否已經到達對話窗
                        if (CommonUtils.isImageVisible(screen, "GuildTrial_Dialog_NPC.png", 0.85, [185, 374, 145, 160])) {
                            appendLog("🎯 已到達 NPC 對話窗");
                            state = "AT_NPC";
                            break;
                        }
                        
                        var moving = CommonUtils.checkIsMoving(screen);
                        var now = Date.now();
                        if (moving) {
                            lastMovingTime = now;
                            if (now - lastLogTime >= 2000) { appendLog("🏃 巡路中..."); lastLogTime = now; }
                        } else {
                            var idleSec = Math.floor((now - lastMovingTime) / 1000);
                            if (idleSec >= 5) {
                                retryCount++;
                                appendLog("🛑 尋路發呆或已到達，嘗試點擊對話...");
                                state = "AT_NPC";
                            }
                        }
                        break;

                    case "AT_NPC":
                        // 點擊對話中的"公會試煉"按鈕 (使用與 GuildOrder 相似的對話框按鈕位置)
                        CommonUtils.compatClick(454, 1427, "公會試煉對話選項"); sleep(2000);
                        state = "PANEL_OPEN";
                        appendLog("打開試煉面板，準備前往...");
                        break;

                    case "PANEL_OPEN":
                        CommonUtils.compatClick(450, 1340, "前往按鈕"); sleep(1000);
                        retryCount = 0;
                        state = "WAIT_FOR_LOAD";
                        appendLog("點擊前往按鈕，檢查是否過圖...");
                        break;

                    case "WAIT_FOR_LOAD":
                        var isLoading = CommonUtils.isLoading(screen);
                        if (isLoading) {
                            appendLog("⏳ 正在進入試煉副本...");
                            sleep(3000); // 讓它讀取一下
                            state = "COMBAT_INIT";
                        } else {
                            retryCount++;
                            if (retryCount >= 3) {
                                appendLog("⚠️ 嘗試3次點擊皆未過圖，挑戰次數已用罄，結束任務。");
                                state = "FINISHED";
                            } else {
                                appendLog("⚠️ 未偵測到過圖，再次嘗試點擊 (" + retryCount + "/3)...");
                                CommonUtils.compatClick(450, 1340, "前往按鈕"); sleep(1000);
                            }
                        }
                        break;

                    case "COMBAT_INIT":
                        // 等待進入畫面後，嘗試開啟自動戰鬥
                        isLoading = CommonUtils.isLoading(screen);
                        if (!isLoading) {
                            appendLog("⚔️ 已進入副本，嘗試開啟自動戰鬥...");
                            // 嘗試開啟自動戰鬥選單與確認
                            CommonUtils.compatClick(850, 1250, "開啟自動戰鬥選單"); sleep(1000);
                            CommonUtils.compatClick(240, 1130, "確認開啟自動戰鬥"); sleep(1000);
                            
                            battleStartTime = Date.now();
                            state = "COMBAT_WAIT";
                        } else {
                            if (Date.now() - lastLogTime >= 2000) { appendLog("等待副本載入完成..."); lastLogTime = Date.now(); }
                        }
                        break;

                    case "COMBAT_WAIT":
                        var currentBattleSec = Math.floor((Date.now() - battleStartTime) / 1000);
                        
                        // 檢查是否有敲到"試鍊王" (大巴封特圖標)
                        var isBossHit = CommonUtils.isImageVisible(screen, "Icon_Baphomet.png", 0.8, [73, 608, 56, 59]);
                        
                        if (isBossHit || currentBattleSec >= trialSec) {
                            if (isBossHit) {
                                appendLog("💥 確認已敲到試煉王或戰鬥結束提示！");
                            } else {
                                appendLog("⏳ 戰鬥時間已達 " + trialSec + " 秒上限！");
                            }
                            
                            if (trialSec === 0 || currentBattleSec >= trialSec || isBossHit && trialSec === 0) {
                                appendLog("🚪 準備退出副本...");
                                state = "EXIT_TRIAL";
                            } else {
                                if (Date.now() - lastLogTime >= 2000) { appendLog("⚔️ 戰鬥中... 已經過 " + currentBattleSec + " 秒"); lastLogTime = Date.now(); }
                            }
                        } else {
                            if (Date.now() - lastLogTime >= 2000) { appendLog("⚔️ 戰鬥中... 已經過 " + currentBattleSec + " 秒"); lastLogTime = Date.now(); }
                        }
                        break;
                        
                    case "EXIT_TRIAL":
                        // 使用 CommonUtils 退出副本 (回到公會領地)
                        CommonUtils.ExitInstance(false);
                        currentAttempt++;
                        appendLog("✅ 已完成第 " + currentAttempt + " 次挑戰。");
                        
                        if (currentAttempt < targetTrialCount) {
                            appendLog("🔄 尚未達目標次數 " + targetTrialCount + "，繼續下一次...");
                            state = "MAIN_SCREEN"; // 由於在公會內，重新叫出活動面板即可
                        } else {
                            state = "FINISHED";
                        }
                        break;

                    case "FINISHED":
                        appendLog("🎉 公會試煉任務完成，清理面板並返回乾淨主畫面狀態！");
                        CommonUtils.returnToMainScreen();
                        if (screen) screen.recycle();
                        return true;
                }
                if (screen) screen.recycle();
                loopCount++;
                sleep(500);
            }
            appendLog("⚠️ 公會試煉任務執行超時，強制結束", true);
        } catch (e) {
            appendLog("❌ 公會試煉模組發生異常: " + e.message, true);
        } finally {
            if (typeof screen !== 'undefined' && screen) {
                try { screen.recycle(); } catch(ex) {}
            }
        }
        return false;
    }
};
