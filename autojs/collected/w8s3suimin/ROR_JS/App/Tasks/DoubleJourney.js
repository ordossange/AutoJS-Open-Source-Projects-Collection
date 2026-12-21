module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var SCRIPT_STATE = "INIT";
        var retryCount = 0;

        appendLog("🚀 雙人同行積分領取任務啟動");

        try {
            while (true) {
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
                                appendLog("✅ 成功開啟活動面板，準備切換至活動分頁...");
                                
                                var tabSuccess = false;
                                for (var retry = 0; retry < 3; retry++) {
                                    if (context.checkPause) context.checkPause();
                                    var checkScreen = CommonUtils.getResizedScreen();
                                    var isActivityOn = false;
                                    if (checkScreen) {
                                        isActivityOn = images.findMultiColors(checkScreen, "#E1F2FA", [
                                            [-11, 21, "#E1F2FA"],
                                            [-31, -2, "#60AFFF"],
                                            [39, 49, "#5CAEFF"]
                                        ], { region: [350, 800, 75, 80], threshold: 15 });
                                        checkScreen.recycle();
                                    }

                                    if (isActivityOn) {
                                        appendLog("🎯 活動分頁已確認處於開啟狀態");
                                        tabSuccess = true;
                                        sleep(500);
                                        break;
                                    } else {
                                        appendLog("👉 點擊切換活動分頁 (第 " + (retry + 1) + " 次嘗試)...");
                                        CommonUtils.compatClick(665, 1500, "活動分頁按鈕");
                                        sleep(1500);
                                    }
                                }

                                if (tabSuccess) {
                                    SCRIPT_STATE = "CHECK_EVENT_TAB";
                                    retryCount = 0;
                                } else {
                                    appendLog("⚠️ 切換活動分頁連續失敗，重置流程...");
                                }
                            } else {
                                appendLog("⚠️ 開啟活動面板無反應，重試...");
                            }
                        } else {
                            appendLog("⚠️ 無法返回主畫面，重試...");
                        }
                        break;

                    case "CHECK_EVENT_TAB":
                        var tabPos = CommonUtils.findImagePos(screen, "Double_Journey_Tab_609.png", 0.8);
                        if (tabPos) {
                            // 檢查右上角紅點 (鎖死卡片右側 X 座標 445~495，並動態防護螢幕邊界)
                            var screenW = screen.getWidth();
                            var screenH = screen.getHeight();
                            
                            var rx = Math.max(0, Math.min(445, screenW - 40));
                            var ry = Math.max(0, Math.min(tabPos.y - 50, screenH - 40));
                            var rw = Math.min(50, screenW - rx);
                            var rh = Math.min(100, screenH - ry);

                            var firstColor = "#FF3377";
                            var points = [
                                [10, -2, "#FF3377"]
                            ];

                            var hasRedDot = images.findMultiColors(screen, firstColor, points, {
                                region: [rx, ry, rw, rh],
                                threshold: 20
                            });

                            if (hasRedDot) {
                                appendLog("🔴 偵測到雙人同行紅點，進入面板...");
                                CommonUtils.offsetClick(tabPos.centerX, tabPos.centerY, "雙人同行圖標");
                                sleep(2000);
                                SCRIPT_STATE = "ENTER_POINTS_TAB";
                            } else {
                                appendLog("📝 未偵測到雙人同行紅點，跳過領取");
                                SCRIPT_STATE = "END_TASK";
                            }
                        } else {
                            if (retryCount < 3) {
                                retryCount++;
                                appendLog("⚠️ 找不到雙人同行圖標，重試 " + retryCount);
                                sleep(1000);
                            } else {
                                appendLog("❌ 找不到雙人同行圖標，結束此任務", true);
                                SCRIPT_STATE = "END_TASK";
                            }
                        }
                        break;

                    case "ENTER_POINTS_TAB":
                        CommonUtils.compatClick(530, 1520, "積分領取分頁");
                        sleep(1500);
                        SCRIPT_STATE = "CLAIM_REWARDS";
                        break;

                    case "CLAIM_REWARDS":
                        var claimFirstColor = "#FF9F19";
                        var claimPoints = [
                            [-28, 1, "#FF9F19"],
                            [84, 1, "#FF9F19"],
                            [32, -15, "#FF9F19"],
                            [36, 19, "#FF9F19"]
                        ];
                        
                        var allMatches = [];
                        var startY = 180;
                        var endY = 180 + 612;

                        // 找出所有領取按鈕
                        while (startY < endY) {
                            var p = images.findMultiColors(screen, claimFirstColor, claimPoints, {
                                region: [311, startY, 168, endY - startY],
                                threshold: 15
                            });
                            if (p) {
                                allMatches.push(p);
                                startY = p.y + 60; // 增加偏移量，避免按鈕高度大於 10 像素導致同一個按鈕被重複記錄
                            } else {
                                break;
                            }
                        }

                        if (allMatches.length > 0) {
                            appendLog("🎁 找到 " + allMatches.length + " 個領取按鈕，準備由下往上點擊");
                            // 由下往上排序
                            allMatches.sort(function(a, b) { return b.y - a.y; });

                            for (var i = 0; i < allMatches.length; i++) {
                                if (context.checkPause) context.checkPause();
                                var pt = allMatches[i];
                                var designP = CommonUtils.toDesignCoord(pt.x, pt.y);
                                CommonUtils.compatClick(designP.x, designP.y, "領取獎勵");
                                sleep(1500);
                                // 盲點左上角三次確認關閉獎勵彈窗
                                CommonUtils.multiClick(10, 10, 3, 150, "關閉獎勵彈窗");
                                sleep(1000);
                            }
                            
                            // 點擊完後再刷新截圖，重新檢查
                            if (screen) screen.recycle();
                            screen = null; // force continue without falling through
                            continue;
                        } else {
                            appendLog("✅ 雙人同行積分領取完畢");
                            SCRIPT_STATE = "END_TASK";
                        }
                        break;

                    case "END_TASK":
                        if (screen) screen.recycle();
                        CommonUtils.returnToMainScreen();
                        return true;
                }
                
                if (screen) screen.recycle();
                screen = null;
                sleep(1000);
            }
        } catch (e) {
            appendLog("❌ 雙人同行模組發生異常: " + e.message, true);
        } finally {
            if (typeof screen !== 'undefined' && screen) { try { screen.recycle(); } catch(ex) {} }
            if (typeof checkScreen !== 'undefined' && checkScreen) { try { checkScreen.recycle(); } catch(ex) {} }
        }
        return false;
    }
};
