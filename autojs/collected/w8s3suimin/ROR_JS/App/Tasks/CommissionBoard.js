module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var PathResolver = require("../Utils/PathResolver.js");

        function countTaskIcons(screen, imgName) {
            var template = PathResolver.readImage(imgName);
            if (!template) return 0;
            var result = images.matchTemplate(screen, template, { threshold: 0.85, max: 10 });
            var count = result ? result.matches.length : 0;
            template.recycle();
            return count;
        }

        function safeDynamicClickTrack(screen, imgName, threshold, label) {
            var p = CommonUtils.findImagePos(screen, imgName, threshold);
            if (p) {
                CommonUtils.offsetClick(p.centerX, p.centerY, label);
                return true;
            }
            return false;
        }

        // --- 狀態變數 ---
        var ENABLE_BATTLE_TASKS = storage.get("Board_Opt", 0) === 0;
        var hasCountedTasks = false;
        var targetTaskCount = 0;
        var completedTaskCount = 0;
        var IDLE_TIME_LIMIT_NORMAL = 3.5;
        var IDLE_TIME_LIMIT_BATTLE = storage.get("Board_BattleTime", 60);

        var SCRIPT_STATE = "IDLE";
        var trackRetryCount = 0;
        var taskIdleTime = Date.now();
        var boardIdleTime = Date.now();
        var lastEscapeTime = 0;
        var lastMapLogTime = 0;
        var inBattleState = false;
        var lastLogValue = -1;
        var lastSubState = "";
        var movingStartTime = 0;
        var cumulativeIdleMs = 0;  // 累積靜止時間（小怪誤判巡路不重置，真實觸控才歸零）
        var lastCheckTime = Date.now();

        appendLog("🚀 委託板模組任務啟動");

        while (true) {
            if (context.checkPause) context.checkPause();
            var screen = CommonUtils.getResizedScreen();
            if (!screen) { sleep(400); continue; }

            switch (SCRIPT_STATE) {
                case "IDLE":
                    if (CommonUtils.returnToMainScreen()) {
                        if (!CommonUtils.isImageVisible(screen, "Floating_Task.png")) {
                            appendLog("⚠️ 未偵測到任務懸浮窗，點擊 (670, 200) 嘗試開啟...");
                            CommonUtils.compatClick(670, 200, "開啟任務欄"); sleep(800);
                        }
                        CommonUtils.openGameplayPanel("玩法");
                        CommonUtils.compatClick(730, 810, "委託板"); sleep(2000);
                        SCRIPT_STATE = "AT_BOARD"; boardIdleTime = Date.now();
                    }
                    break;

                case "AT_BOARD":
                    if (!hasCountedTasks) {
                        var runCount = countTaskIcons(screen, "Running_Task.png");
                        var battleCount = countTaskIcons(screen, "Battle_Task.png");
                        targetTaskCount = ENABLE_BATTLE_TASKS ? (runCount + battleCount) : runCount;
                        appendLog("📊 統計結果: 跑腿 " + runCount + " | 戰鬥 " + battleCount + " | 目標 " + targetTaskCount);
                        hasCountedTasks = true;
                        if (targetTaskCount === 0) {
                            appendLog("🎉 沒有需要執行的任務，返回主畫面...");
                            CommonUtils.returnToMainScreen();
                            if (screen) screen.recycle();
                            return;
                        }
                    }

                    if (safeDynamicClickTrack(screen, "Task_Btn_Finish.png", 0.85, "領取獎勵")) {
                        completedTaskCount++;
                        if (completedTaskCount >= targetTaskCount) {
                            appendLog("🎉 所有任務完成！");
                            CommonUtils.returnToMainScreen();
                            if (screen) screen.recycle();
                            return;
                        }
                        boardIdleTime = Date.now(); sleep(1200);
                    } else if (safeDynamicClickTrack(screen, "Task_Btn_Track.png", 0.85, "點擊追蹤")) {
                        trackRetryCount = 0; SCRIPT_STATE = "VERIFY_TRACKING"; sleep(800);
                    } else if (CommonUtils.isImageVisible(screen, "Task_Btn_Accept.png")) {
                        CommonUtils.compatClick(760, 650, "接取任務");
                        boardIdleTime = Date.now(); sleep(1500);
                    } else if (Date.now() - boardIdleTime > 3000) {
                        // 可能因為過圖或彈窗導致面板消失，超過3秒未動作，回主畫面重新檢查
                        CommonUtils.returnToMainScreen();
                        SCRIPT_STATE = "DOING_TASK"; taskIdleTime = Date.now();
                    }
                    break;

                case "VERIFY_TRACKING":
                    if (!CommonUtils.isImageVisible(screen, "Task_Btn_Track.png") || CommonUtils.isImageVisible(screen, "Main_Screen.png")) {
                        SCRIPT_STATE = "DOING_TASK"; taskIdleTime = Date.now();
                    } else {
                        trackRetryCount++;
                        if (trackRetryCount % 3 == 0) safeDynamicClickTrack(screen, "Task_Btn_Track.png", 0.80, "補點追蹤");
                        sleep(500);
                    }
                    break;

                case "DOING_TASK":
                    var acted = false;
                    // 偵測並關閉通用廣告/彈窗（如 Back_Btn），成功時重置閒置計時
                    if (CommonUtils.closeGenericAds(screen)) {
                        taskIdleTime = Date.now(); break;
                    }

                    if (CommonUtils.isImageVisible(screen, "Task_Btn_Skip.png")) {
                        CommonUtils.compatClick(780, 1480, "跳過劇情");
                        acted = true;
                    } else if (CommonUtils.isImageVisible(screen, "pay_out.png", 0.9)) {
                        appendLog("🎯 上交道具...");
                        CommonUtils.compatClick(500, 1420, "提交1"); sleep(800);
                        CommonUtils.compatClick(550, 1080, "提交2"); sleep(1500);
                        acted = true;
                    } else if (CommonUtils.isImageVisible(screen, "Task_Dialog_Accept.png")) {
                        CommonUtils.compatClick(500, 1375, "藍色對話");
                        acted = true;
                    } else if (CommonUtils.isImageVisible(screen, "Task_Btn_Interact.png")) {
                        CommonUtils.compatClick(600, 880, "交互動作");
                        acted = true; sleep(3000);
                        CommonUtils.compatClick(765, 260, "補點任務懸浮框"); sleep(800);
                    } else if (images.findMultiColors(screen, "#F6F6F3", [
                        [25, 0, "#F6F6F3"], [50, 0, "#F6F6F3"],
                        [0, 20, "#F6F6F3"], [25, 20, "#F6F6F3"], [50, 20, "#F6F6F3"],
                        [0, 40, "#F6F6F3"], [25, 40, "#F6F6F3"], [50, 40, "#F6F6F3"]
                    ], { region: [190, 710, 120, 100], threshold: 12 })) {
                        appendLog("📸 偵測到照相圖標，點擊 (450, 1350)");
                        CommonUtils.compatClick(450, 1350); sleep(1000);
                        CommonUtils.returnToMainScreen();
                        SCRIPT_STATE = "IDLE";
                        taskIdleTime = Date.now();
                        break;
                    }

                    if (acted) {
                        taskIdleTime = Date.now();
                        cumulativeIdleMs = 0; // 有真實觸控，重置累積發呆計時
                        lastCheckTime = Date.now();
                        CommonUtils.resetMovingCheck();
                        lastLogValue = -1;
                    } else {
                        // ⚔️ 透過 5 點找色判定是否在戰鬥中 (對應原 Btn_BattleON.png)
                        var inBattle = images.findMultiColors(screen, "#57A7F7", [
                            [14, 12, "#E0F0F4"],
                            [26, 0, "#DFEFF3"],
                            [11, 23, "#65B2FF"],
                            [28, 24, "#58A7F7"]
                        ], { region: [450, 678, 56, 152], threshold: 12 });
                        if (inBattle) {
                            if (lastSubState !== "BATTLE") {
                                appendLog("⚔️ 偵測到進入戰鬥，開始計時 (" + IDLE_TIME_LIMIT_BATTLE + " 秒)...");
                                taskIdleTime = Date.now();
                                lastSubState = "BATTLE";
                            }
                            var battleDuration = Math.floor((Date.now() - taskIdleTime) / 1000);
                            if (battleDuration >= IDLE_TIME_LIMIT_BATTLE) {
                                appendLog("🛑 戰鬥超時，取消並返回面板...");
                                CommonUtils.compatClick(850, 1255, "取消戰鬥");
                                sleep(1500);
                                lastSubState = "";
                                SCRIPT_STATE = "IDLE";
                                CommonUtils.resetMovingCheck();
                            }
                        } else {
                            var nowTick = Date.now();
                            var tickMs = nowTick - lastCheckTime;
                            lastCheckTime = nowTick;

                            if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                                taskIdleTime = Date.now();
                                if (lastSubState !== "LOADING") {
                                    appendLog("⏳ 角色過圖中，暫停發呆判定...");
                                    lastSubState = "LOADING";
                                }
                            } else {
                                var moving = CommonUtils.checkIsMoving(screen);
                                if (moving) {
                                    // 偵測到巡路（可能包含小怪假陽性），重置連續發呆計時，但不重置累積計時
                                    taskIdleTime = Date.now();
                                    if (lastSubState !== "MOVING") {
                                        appendLog("🏃 角色尋路中...");
                                        lastSubState = "MOVING";
                                    }
                                } else {
                                    // 靜止 tick，累積進發呆計時器
                                    cumulativeIdleMs += tickMs;
                                    var idleDuration = Math.floor((Date.now() - taskIdleTime) / 1000);
                                    if (idleDuration >= 1.5 && lastSubState !== "IDLE_SUB") {
                                        appendLog("⏳ 角色靜止中...");
                                        lastSubState = "IDLE_SUB";
                                    }
                                    if (idleDuration >= IDLE_TIME_LIMIT_NORMAL) {
                                        appendLog("🛑 發呆超時，返回面板確認...");
                                        lastSubState = "";
                                        SCRIPT_STATE = "IDLE";
                                        CommonUtils.resetMovingCheck();
                                        cumulativeIdleMs = 0;
                                    }
                                }
                            }

                            // 累積發呆超時：小怪干擾使巡路/發呆反覆切換，但實際靜止 tick 累積 > 15秒強制回 IDLE
                            if (cumulativeIdleMs >= 15000) {
                                appendLog("🛑 累積發呆超時 (15秒)，強制返回 IDLE...");
                                cumulativeIdleMs = 0;
                                lastSubState = "";
                                SCRIPT_STATE = "IDLE";
                                CommonUtils.resetMovingCheck();
                            }
                        }
                    }
                    break;
                case "BATTLE_ON":
                    // ⚔️ 透過 5 點找色判定是否在戰鬥中 (對應原 Btn_BattleON.png)
                    if (images.findMultiColors(screen, "#57A7F7", [
                        [14, 12, "#E0F0F4"],
                        [26, 0, "#DFEFF3"],
                        [11, 23, "#65B2FF"],
                        [28, 24, "#58A7F7"]
                    ], { region: [450, 678, 56, 152], threshold: 12 })) {
                        // Keep battle state
                    }
                    break;
            }
            if (screen) screen.recycle();
            sleep(300);
        }
    }
};