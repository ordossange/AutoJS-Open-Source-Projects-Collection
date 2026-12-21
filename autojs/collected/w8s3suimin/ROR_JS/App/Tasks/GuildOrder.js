module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var lastMovingTime = Date.now();

        appendLog("🚀 公會訂單模組啟動...");
        var state = "CHECK_MAIN";
        var maxLoop = 150;
        var loopCount = 0;
        var refreshCount = 0;
        var retryCount = 0;
        var lastLogTime = 0;

        try {
            while (loopCount < maxLoop) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (state) {
                    case "CHECK_MAIN":
                        if (CommonUtils.returnToMainScreen()) {
                            state = "MAIN_SCREEN";
                        }
                        break;

                    case "MAIN_SCREEN":
                        CommonUtils.compatClick(48, 1290, "公會按鈕"); sleep(1000);
                        CommonUtils.compatClick(800, 1510, "活動分頁"); sleep(1000);
                        CommonUtils.compatSwipe(856,1374,856,575,300); sleep(1000);
                        CommonUtils.compatClick(670, 590, "公會訂單項目"); sleep(2000);
                        lastMovingTime = Date.now();
                        CommonUtils.resetMovingCheck();
                        retryCount = 0;
                        state = "NAVIGATING";
                        break;

                    case "NAVIGATING":
                        CommonUtils.closeGenericAds(screen);
                        if (CommonUtils.isImageVisible(screen, "Btn_GuildOrder_Dialog.png", 0.8)) {
                            appendLog("🎯 已到達 NPC");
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
                                appendLog("🛑 尋路發呆，嘗試重啟任務...");
                                CommonUtils.compatClick(48, 1290, "公會鈕"); sleep(1000);
                                CommonUtils.compatClick(800, 1510, "活動分頁"); sleep(1000);
                                CommonUtils.compatClick(670, 650, "公會訂單"); sleep(2000);
                                lastMovingTime = Date.now();
                                CommonUtils.resetMovingCheck();
                                if (retryCount >= 3) state = "CHECK_MAIN";
                            }
                        }
                        break;

                    case "AT_NPC":
                        CommonUtils.compatClick(450, 1450, "開啟訂單面板"); sleep(3000);
                        state = "SUBMITTING";
                        appendLog("📦 開始進行訂單提交...");
                        break;

                    case "SUBMITTING":
                        var cols = [132, 338, 570, 796], rows = [530, 760, 980];
                        for (var r = 0; r < rows.length; r++) {
                            for (var c = 0; c < cols.length; c++) {
                                CommonUtils.compatClick(cols[c], rows[r]); sleep(200);
                                CommonUtils.compatClick(450, 1510); sleep(200);
                                CommonUtils.compatClick(450, 1510); sleep(200);
                            }
                        }
                        if (refreshCount === 0) {
                            appendLog("🔄 進行免費刷新...");
                            CommonUtils.compatClick(206, 1147, "刷新訂單"); sleep(2000);
                            CommonUtils.compatClick(880, 1510, "關閉彈窗"); sleep(200);
                            refreshCount++;
                        } else {
                            state = "FINISHED";
                        }
                        break;

                    case "FINISHED":
                        appendLog("🎉 公會訂單完成！執行返回主畫面...");
                        CommonUtils.returnToMainScreen();
                        if (screen) screen.recycle();
                        return;
                }
                if (screen) screen.recycle();
                loopCount++;
                sleep(500);
            }
        } catch (e) {
            appendLog("❌ 公會訂單模組發生異常: " + e.message, true);
        }
    }
};
