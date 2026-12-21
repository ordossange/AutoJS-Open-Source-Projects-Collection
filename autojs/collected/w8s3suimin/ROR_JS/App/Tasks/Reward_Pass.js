// ============================================================
// 任務：自動領取通行證獎勵 (Reward_Pass.js)
// ============================================================

module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        appendLog("🚀 [通行證獎勵] 任務啟動");

        try {
            if (context.checkPause) context.checkPause();

            // 1. 回到主畫面
            appendLog("🏠 正在嘗試返回主畫面...");
            if (!CommonUtils.returnToMainScreen()) {
                appendLog("❌ 無法成功返回主畫面，跳過通行證領獎任務。", true);
                return;
            }

            if (context.checkPause) context.checkPause();
            var screen = CommonUtils.getResizedScreen();
            if (!screen) {
                appendLog("❌ 無法擷取螢幕畫面，跳過通行證領獎任務。", true);
                return;
            }

            // 2. 驗證通行證圖標是否有待領取獎勵紅點
            var match = CommonUtils.findGameplayButtonRegion("通行證", screen);

            if (!match) {
                appendLog("⚠️ 首次未找到通行證圖標本身，嘗試重新返回主畫面並重試一次...");
                screen.recycle();

                if (context.checkPause) context.checkPause();
                if (!CommonUtils.returnToMainScreen()) {
                    appendLog("❌ 再次嘗試返回主畫面失敗，跳過此任務。");
                    return;
                }

                screen = CommonUtils.getResizedScreen();
                if (!screen) {
                    appendLog("❌ 重試時無法擷取畫面，跳過此任務。");
                    return;
                }

                match = CommonUtils.findGameplayButtonRegion("通行證", screen);
                if (!match) {
                    appendLog("❌ 再次嘗試仍找不到通行證圖標本身，可能未處於主畫面，跳過此任務。");
                    screen.recycle();
                    return;
                }
                appendLog("✅ 重新嘗試成功找到通行證圖標本身！");
            }

            // 縮小搜尋範圍至專屬網格的「右上角四分之一」，極大化優化搜尋速度
            var redDotRegion = [
                Math.round(match.region[0] + match.region[2] / 2), // X 起點移至右半部
                match.region[1],                                   // Y 起點維持上半部
                Math.round(match.region[2] / 2),                   // 寬度減半
                Math.round(match.region[3] / 2)                    // 高度減半
            ];

            // 檢查該右上角網格內是否有紅點特徵 (#FF3377 與 #FF3276)
            var redDotColor = "#FF3377";
            var redDotPoints = [[9, 0, "#FF3276"]]; // 確保是兩個相鄰的紅點色塊
            
            var rewardPoint = images.findMultiColors(screen, redDotColor, redDotPoints, {
                region: redDotRegion,
                threshold: 15
            });

            var hasReward = !!rewardPoint;
            screen.recycle();

            if (!hasReward) {
                appendLog("✅ 偵測到通行證圖標，但其專屬網格內無紅點特徵，自動跳過此任務。");
                return;
            }

            appendLog("🎯 偵測到通行證且其網格內有待領取獎勵！開始執行領獎流程...");

            // 3. 開啟並領取獎勵
            if (context.checkPause) context.checkPause();
            CommonUtils.offsetClick(match.point.x, match.point.y, "開啟通行證");
            sleep(2000);

            if (context.checkPause) context.checkPause();
            CommonUtils.compatClick(500, 1515, "切換到積分領取頁");
            sleep(300);

            if (context.checkPause) context.checkPause();
            CommonUtils.compatClick(450, 1370, "領取積分");
            sleep(800);

            if (context.checkPause) context.checkPause();
            CommonUtils.compatClick(260, 1520, "切換到獎勵分頁");
            sleep(300);

            if (context.checkPause) context.checkPause();
            CommonUtils.compatClick(450, 1370, "領取獎勵");
            sleep(2000);

            // 4. 返回主畫面
            if (context.checkPause) context.checkPause();
            appendLog("🏠 正在返回主畫面...");
            if (CommonUtils.returnToMainScreen()) {
                appendLog("🎉 通行證獎勵自動領取完成！");
            } else {
                appendLog("⚠️ 領取流程已結束，但返回主畫面超時。");
            }

        } catch (e) {
            appendLog("❌ 通行證領獎任務發生異常: " + e.message, true);
        }
    }
};
