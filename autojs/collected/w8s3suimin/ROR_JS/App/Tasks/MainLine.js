module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        // 新增：根據設定選擇要點擊的任務種類
        var performMainClick = function(screen, label) {
            var taskType = storage.get("MainLine_TaskType", 0);
            if (taskType === 0) {
                CommonUtils.compatClick(710, 255, label);
                return true;
            }

            var features = [];
            var logName = "";
            if (taskType === 1) { // 主線
                logName = "主線";
                features.push({
                    firstColor: "#FFAC55",
                    points: [[0, 10, "#F9DDA7"], [0, -7, "#F39F4A"], [-8, 2, "#FAB364"]]
                });
                // 主線任務高亮
                features.push({
                    firstColor: "#DEAA77",
                    points: [[0, -6, "#DBA46D"], [-8, 2, "#E2B07A"], [0, 10, "#D8D1B8"]]
                });
            } else if (taskType === 2) { // 轉職任務
                logName = "轉職任務";
                features.push({
                    firstColor: "#E993A0",
                    points: [[-1, -7, "#DE8694"], [-9, 2, "#EB9FA6"], [-1, 10, "#F7B9B9"]]
                });
                // 轉職任務圖標動畫狀態2
                features.push({
                    firstColor: "#CD95B1",
                    points: [[0, -6, "#C98DAA"], [-8, 2, "#D59EB2"], [0, 10, "#D5B3C5"]]
                });
            } else if (taskType === 3) { // 支線
                logName = "支線";
                features.push({
                    firstColor: "#9BE7FE",
                    points: [[-1, -6, "#96E0FA"], [-9, 2, "#99E4F5"], [-1, 10, "#AAF5EC"]]
                });
                // 支線任務高亮
                features.push({
                    firstColor: "#8FDBFE",
                    points: [[0, -6, "#8BD7FC"], [-8, 2, "#92DDF8"], [0, 10, "#9BE7F2"]]
                });
            }

            var region = [345, 128, 27, 178];
            var pt = null;
            var maxRetries = 3;

            for (var retry = 0; retry < maxRetries; retry++) {
                var currentScreen = (retry === 0) ? screen : CommonUtils.getResizedScreen();
                if (!currentScreen && retry > 0) continue;

                for (var i = 0; i < features.length; i++) {
                    pt = images.findMultiColors(currentScreen, features[i].firstColor, features[i].points, {
                        region: region,
                        threshold: 15
                    });
                    if (pt) break;
                }

                if (retry > 0 && currentScreen) currentScreen.recycle();

                if (pt) break; // 找到了
                
                if (retry < maxRetries - 1) {
                    appendLog("🔄 尋找[" + logName + "]任務中... (等候動畫，重試 " + (retry + 1) + "/" + (maxRetries - 1) + ")");
                    sleep(800); // 等待光效/動畫
                }
            }

            if (pt) {
                var designCoord = CommonUtils.toDesignCoord(0, pt.y);
                CommonUtils.compatClick(710, designCoord.y, label + "(" + logName + ")");
                return true;
            } else {
                appendLog("✅ 找不到[" + logName + "]任務特徵，視為已完成所有指定任務。");
                return false;
            }
        };

        // 狀態管理
        var SCRIPT_STATE = "IDLE";
        var taskIdleTime = Date.now();
        var lastEscapeTime = 0;
        var lastSubState = "";
        var cumulativeIdleMs = 0;
        var lastCheckTime = Date.now();

        var MAIN_TIME_LIMIT = storage.get("MainLine_TimeLimit", 30) * 60 * 1000;
        var scriptStartTime = Date.now();

        appendLog("🚀 主線任務模組啟動 (執行時間限制: " + storage.get("MainLine_TimeLimit", 30) + " 分鐘)");

        try {
            while (true) {
                if (context.checkPause) context.checkPause();

                if (MAIN_TIME_LIMIT > 0 && (Date.now() - scriptStartTime > MAIN_TIME_LIMIT)) {
                    appendLog("⏳ 主線任務執行時間已達上限 (" + storage.get("MainLine_TimeLimit", 30) + "分鐘)，準備結束並切換下一隻角色...");
                    CommonUtils.returnToMainScreen();
                    return;
                }

                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (SCRIPT_STATE) {
                    case "IDLE":
                        if (CommonUtils.returnToMainScreen()) {
                            if (!CommonUtils.isImageVisible(screen, "Floating_Task.png")) {
                                appendLog("⚠️ 未偵測到任務懸浮窗，點擊 (670, 200) 嘗試開啟...");
                                CommonUtils.compatClick(670, 200, "開啟任務欄"); sleep(800);
                            }
                            appendLog("✅ 初始化完成，準備開始任務...");
                            if (!performMainClick(screen, "開始任務")) {
                                CommonUtils.returnToMainScreen();
                                return;
                            }
                            sleep(1000);
                            SCRIPT_STATE = "DOING_TASK";
                            taskIdleTime = Date.now();
                        }
                        break;

                    case "DOING_TASK":
                        var acted = false;
                        // 異常攔截
                        if (CommonUtils.isImageVisible(screen, "Back_Btn.png", 0.85)) {
                            CommonUtils.compatClick(10, 1592, "關閉異常彈窗"); sleep(1000);
                            taskIdleTime = Date.now(); break;
                        }
                        // 0. 跳過故事
                        if (CommonUtils.isImageVisible(screen, "ML_Btn_Skip.png")) {
                            CommonUtils.compatClick(810, 1460, "跳過故事");
                            acted = true; sleep(500);
                        }
                        // 1. 略過劇情
                        else if (CommonUtils.isImageVisible(screen, "Task_Btn_Skip.png")) {
                            CommonUtils.compatClick(780, 1480, "跳過對話");
                            acted = true; sleep(500);
                        }
                        // 2. 上交道具
                        else if (CommonUtils.isImageVisible(screen, "pay_out.png", 0.9)) {
                            CommonUtils.compatClick(500, 1420, "提交1"); sleep(800);
                            CommonUtils.compatClick(550, 1080, "提交2"); sleep(1500);
                            acted = true;
                        }
                        // 3. 藍色對話
                        else if (CommonUtils.isImageVisible(screen, "Task_Dialog_Accept.png")) {
                            CommonUtils.compatClick(500, 1375, "藍色對話");
                            acted = true; sleep(500);
                        }
                        // 4. 交互動作
                        else if (CommonUtils.isImageVisible(screen, "Task_Btn_Interact.png")) {
                            CommonUtils.compatClick(600, 880, "交互");
                            acted = true; sleep(3000);
                            if (CommonUtils.isImageVisible(screen, "Btn_BattleON.png", 0.85)) {
                                if (!performMainClick(screen, "補點任務")) {
                                    CommonUtils.returnToMainScreen();
                                    return;
                                }
                                sleep(800);
                            }
                        }

                        if (acted) {
                            taskIdleTime = Date.now();
                            cumulativeIdleMs = 0;
                            lastCheckTime = Date.now();
                            CommonUtils.resetMovingCheck();
                            lastSubState = "";
                        } else {
                            // --- 偵測目前角色動作與子狀態 ---
                            var inBattle = CommonUtils.isImageVisible(screen, "Btn_BattleON.png", 0.85);
                            if (inBattle) {
                                // ⚔️ 戰鬥中子狀態：僅在剛切換時輸出一次日誌
                                if (lastSubState !== "BATTLE") {
                                    appendLog("⚔️ 偵測到進入戰鬥...");
                                    taskIdleTime = Date.now();
                                    lastSubState = "BATTLE";
                                }
                            } else {
                                var nowTick = Date.now();
                                var tickMs = nowTick - lastCheckTime;
                                lastCheckTime = nowTick;

                                var moving = CommonUtils.checkIsMoving(screen);
                                if (moving) {
                                    // 🏃 尋路移動中子狀態：僅在剛開始尋路時輸出一次日誌
                                    taskIdleTime = Date.now();
                                    if (lastSubState !== "MOVING") {
                                        appendLog("🏃 角色尋路中...");
                                        lastSubState = "MOVING";
                                    }
                                } else {
                                    // 靜止 tick，累積進發呆計時器
                                    cumulativeIdleMs += tickMs;
                                    var idleDuration = (Date.now() - taskIdleTime) / 1000;
                                    if (idleDuration >= 1.5 && lastSubState !== "IDLE_SUB") {
                                        appendLog("⏳ 角色靜止中...");
                                        lastSubState = "IDLE_SUB";
                                    }
                                    // 超過 3.5 秒時觸發主動防呆，點擊主線欄繼續任務
                                    if (idleDuration >= 3.5) {
                                        appendLog("🛑 靜止過久，嘗試點擊任務欄...");
                                        if (!performMainClick(screen, "強制繼續任務")) {
                                            CommonUtils.returnToMainScreen();
                                            return;
                                        }
                                        sleep(1000);
                                        lastSubState = "";
                                        taskIdleTime = Date.now();
                                        CommonUtils.resetMovingCheck();
                                        cumulativeIdleMs = 0;
                                    }
                                }

                                // 累積發呆超時：小怪干擾使巡路/發呆反覆切換，但實際靜止 tick 累積 > 15秒強制防呆
                                if (cumulativeIdleMs >= 15000) {
                                    appendLog("🛑 累積發呆超時 (15秒)，嘗試點擊任務欄...");
                                    if (!performMainClick(screen, "強制繼續任務")) {
                                        CommonUtils.returnToMainScreen();
                                        return;
                                    }
                                    sleep(1000);
                                    lastSubState = "";
                                    taskIdleTime = Date.now();
                                    CommonUtils.resetMovingCheck();
                                    cumulativeIdleMs = 0;
                                }
                            }
                        }
                        break;
                }
                if (screen) screen.recycle();
                sleep(300);
            }
        } catch (e) {
            appendLog("❌ 主線任務模組發生異常: " + e.message, true);
        }
    }
};