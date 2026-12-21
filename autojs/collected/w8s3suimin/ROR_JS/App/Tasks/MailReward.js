module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        appendLog("🚀 信件領取任務啟動");
        var SCRIPT_STATE = "INIT";
        var retryCount = 0;
        var screen = null;

        try {
            while (true) {
                if (context.checkPause) context.checkPause();

                switch (SCRIPT_STATE) {
                    case "INIT":
                        if (CommonUtils.returnToMainScreen()) {
                            CommonUtils.compatClick(855, 1445, "開啟郵箱鈕");
                            sleep(2000);
                            SCRIPT_STATE = "WAIT_OPEN";
                            retryCount = 0;
                        } else {
                            appendLog("⚠️ 無法返回主畫面，重試...");
                            sleep(1000);
                        }
                        break;

                    case "WAIT_OPEN":
                        screen = CommonUtils.getResizedScreen();
                        if (!screen) { sleep(500); continue; }

                        // 偵測郵箱正常關閉鈕是否存在 (表示郵箱已開啟)
                        var isNormalClose = images.findMultiColors(screen, "#F7F9FA", [
                            [-8, -8, "#F7F9FA"],
                            [11, -1, "#639BE9"],
                            [0, 12, "#5C96E8"]
                        ], { region: [440, 100, 60, 70], threshold: 15 });

                        screen.recycle();
                        screen = null;

                        if (isNormalClose) {
                            appendLog("🎯 郵箱開啟成功，進入信件檢查階段");
                            SCRIPT_STATE = "CHECK_MAIL";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount > 5) {
                                appendLog("⚠️ 開啟郵箱超時，嘗試重新開啟...");
                                SCRIPT_STATE = "INIT";
                            } else {
                                sleep(1000);
                            }
                        }
                        break;

                    case "CHECK_MAIL":
                        screen = CommonUtils.getResizedScreen();
                        if (!screen) { sleep(500); continue; }

                        // 使用特徵點偵測「一鍵領取」按鈕是否有紅點 (代表有獎勵信件)
                        var hasReward = images.findMultiColors(screen, "#5DADFF", [
                            [165, 1, "#65A2F9"],
                            [167, -19, "#FF3377"],
                            [175, -19, "#FF3376"],
                            [91, -13, "#63B1FF"],
                            [93, 16, "#739BFA"]
                        ], { region: [250, 700, 120, 80], threshold: 15 });

                        screen.recycle();
                        screen = null;

                        if (hasReward) {
                            appendLog("🎁 偵測到有可領取的郵件獎勵，點擊一鍵領取");
                            CommonUtils.compatClick(650, 1310, "一鍵領取");
                            sleep(1500);
                            SCRIPT_STATE = "CLOSE_REWARD_POPUPS";
                            retryCount = 0;
                        } else {
                            appendLog("📝 無可領取獎勵的信件，直接進行清理");
                            SCRIPT_STATE = "CLEANUP_AND_CLOSE";
                        }
                        break;

                    case "CLOSE_REWARD_POPUPS":
                        screen = CommonUtils.getResizedScreen();
                        if (!screen) { sleep(500); continue; }

                        // 1. 偵測郵箱關閉按鈕是否為正常顏色 (代表所有半透明獎勵彈窗均已關閉)
                        var isNormalCloseBtn = images.findMultiColors(screen, "#F7F9FA", [
                            [-8, -8, "#F7F9FA"],
                            [11, -1, "#639BE9"],
                            [0, 12, "#5C96E8"]
                        ], { region: [440, 100, 60, 70], threshold: 15 });

                        // 2. 偵測是否被半透明遮罩覆蓋
                        var isShadedCloseBtn = images.findMultiColors(screen, "#464746", [
                            [-8, -8, "#464746"],
                            [11, 0, "#1D2C41"],
                            [0, 10, "#1D2C41"]
                        ], { region: [440, 100, 60, 70], threshold: 15 });

                        screen.recycle();
                        screen = null;

                        if (isNormalCloseBtn && !isShadedCloseBtn) {
                            appendLog("✅ 所有獎勵展示彈窗已關閉");
                            SCRIPT_STATE = "CLEANUP_AND_CLOSE";
                        } else {
                            retryCount++;
                            if (retryCount > 20) {
                                appendLog("⚠️ 關閉獎勵彈窗次數過多，強制進入清理階段");
                                SCRIPT_STATE = "CLEANUP_AND_CLOSE";
                            } else {
                                appendLog("💫 點擊盲點以關閉獲得獎勵彈窗 (" + retryCount + ")");
                                // 使用「刪除已讀」按鈕座標 (250, 1315) 作為安全盲點點擊
                                CommonUtils.compatClick(250, 1315);
                                sleep(400);
                            }
                        }
                        break;

                    case "CLEANUP_AND_CLOSE":
                        appendLog("🧹 點擊刪除已讀信件");
                        CommonUtils.compatClick(250, 1315, "刪除已讀");
                        sleep(1000);

                        appendLog("🚪 關閉郵箱");
                        CommonUtils.compatClick(830, 240, "收件夾關閉鈕");
                        sleep(1000);

                        CommonUtils.returnToMainScreen();
                        appendLog("🎉 信件領取任務執行完畢");
                        return true;
                }
                sleep(500);
            }
        } catch (e) {
            if (screen) screen.recycle();
            appendLog("❌ 信件領取任務發生異常: " + e.message, true);
            return false;
        }
    }
};
