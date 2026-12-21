module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var SCRIPT_STATE = "INIT";
        var retryCount = 0;

        appendLog("🚀 活躍度領獎模組任務啟動");

        try {
            while (true) {
                if (context.checkPause) context.checkPause(); 
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (SCRIPT_STATE) {
                    case "INIT":
                        if (CommonUtils.returnToMainScreen()) {
                            CommonUtils.openGameplayPanel("玩法");
                            SCRIPT_STATE = "OPEN_FEATURES"; retryCount = 0;
                        } else {
                            appendLog("⚠️ 無法返回主畫面，重試...");
                        }
                        break;

                    case "OPEN_FEATURES":
                        var firstColor = "#FF3377";
                        var points = [
                            [11, 0, "#FF3377"]
                        ];
                        // 基準點的實際座標: (476, 205)
                        var hasRedDot = images.findMultiColors(screen, firstColor, points, {
                            region: [450, 180, 50, 50],
                            threshold: 15
                        });

                        if (hasRedDot) {
                            appendLog("🔴 偵測到活躍度獎勵紅點，開始領取獎勵...");
                            CommonUtils.compatClick(800, 440, "活躍度獎勵圖標"); sleep(2000);
                            SCRIPT_STATE = "CLAIM_DAILY";
                        } else {
                            appendLog("📝 未偵測到活躍度獎勵紅點，直接退出任務");
                            SCRIPT_STATE = "CLOSE_PANEL";
                        }
                        break;

                    case "CLAIM_DAILY":
                        var hasClaimedDaily = false;
                        while (true) {
                            var p = CommonUtils.findImagePos(screen, "Act_Take_Points.png", 0.8);
                            if (p) {
                                CommonUtils.offsetClick(p.centerX, p.centerY, "領取每日積分");
                                hasClaimedDaily = true; sleep(1500);
                                if (screen) screen.recycle();
                                screen = CommonUtils.getResizedScreen();
                                if (!screen) break;
                            } else break;
                        }
                        if (hasClaimedDaily) {
                            var chestsX = [770, 595, 415, 235];
                            for (var i = 0; i < chestsX.length; i++) {
                                CommonUtils.compatClick(chestsX[i], 400, "領取每日寶箱"); sleep(300);
                            }
                        }
                        SCRIPT_STATE = "SWITCH_TO_WEEKLY";
                        break;

                    case "SWITCH_TO_WEEKLY":
                        CommonUtils.compatClick(660, 250, "切換每周任務"); sleep(1000);
                        SCRIPT_STATE = "CLAIM_WEEKLY";
                        break;

                    case "CLAIM_WEEKLY":
                        var hasClaimedWeekly = false;
                        while (true) {
                            var p = CommonUtils.findImagePos(screen, "Act_Take_Points.png", 0.8);
                            if (p) {
                                CommonUtils.offsetClick(p.centerX, p.centerY, "領取每周積分");
                                hasClaimedWeekly = true; sleep(1000);
                                if (screen) screen.recycle();
                                screen = CommonUtils.getResizedScreen();
                                if (!screen) break;
                            } else break;
                        }
                        if (hasClaimedWeekly) {
                            var chestsX = [770, 595, 415, 235];
                            for (var j = 0; j < chestsX.length; j++) {
                                CommonUtils.compatClick(chestsX[j], 400, "領取每周寶箱"); sleep(300);
                            }
                        }
                        SCRIPT_STATE = "CLOSE_PANEL";
                        break;

                    case "CLOSE_PANEL":
                        CommonUtils.compatClick(835, 160, "關閉面板"); sleep(1000);
                        CommonUtils.returnToMainScreen();
                        appendLog("🎉 活躍度領獎執行完畢！");
                        if (screen) screen.recycle();
                        return; // 結束模組任務
                }
                if (screen) screen.recycle();
                sleep(1000);
            }
        } catch (e) {
            appendLog("❌ 活躍度領獎模組發生異常: " + e.message, true);
        }
    }
};
