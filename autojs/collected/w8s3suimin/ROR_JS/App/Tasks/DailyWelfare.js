module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        appendLog("🚀 每日福利領取任務啟動");
        var SCRIPT_STATE = "INIT";
        var maxLoop = 50;
        var loopCount = 0;
        var screen = null;

        var panelOpenRetry = 0;
        var tabSearchRetry = 0;
        var claimSearchCount = 0; // 領取按鈕搜尋/刷新次數
        var claimVerifyCount = 0; // 領取後確認消失的點擊重試次房

        var tabPos = null; // 儲存 Welfare_Daily_Tab_On.png 找到的座標

        try {
            while (loopCount < maxLoop) {
                if (context.checkPause) context.checkPause();
                
                // 每次狀態切換取得最新截圖
                if (SCRIPT_STATE !== "INIT" && SCRIPT_STATE !== "EXIT_TASK") {
                    if (screen) screen.recycle();
                    screen = CommonUtils.getResizedScreen();
                    if (!screen) {
                        sleep(500);
                        loopCount++;
                        continue;
                    }
                }

                switch (SCRIPT_STATE) {
                    case "INIT":
                        appendLog("🏠 確保在主畫面並準備開啟活動面板...");
                        if (CommonUtils.returnToMainScreen()) {
                            // 點擊活動按鈕 (150, 250)
                            CommonUtils.openGameplayPanel("活動");
                            sleep(800);
                            
                            // 驗證是否成功開啟活動面板 (主畫面特徵 Main_Screen.png 應消失)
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
                                appendLog("✅ 成功開啟活動面板，準備切換至福利分頁...");
                                
                                var tabSuccess = false;
                                for (var retry = 0; retry < 3; retry++) {
                                    if (context.checkPause) context.checkPause();
                                    var checkScreen = CommonUtils.getResizedScreen();
                                    var isWelfareOn = false;
                                    if (checkScreen) {
                                        isWelfareOn = images.findMultiColors(checkScreen, "#E1F2FA", [
                                            [14, -25, "#E1F2FA"],
                                            [-30, -26, "#5DAEFF"],
                                            [48, 28, "#5CAEFF"]
                                        ], { region: [160, 800, 75, 100], threshold: 15 });
                                        checkScreen.recycle();
                                    }

                                    if (isWelfareOn) {
                                        appendLog("🎯 福利分頁已確認處於開啟狀態");
                                        tabSuccess = true;
                                        sleep(500);
                                        break;
                                    } else {
                                        appendLog("👉 點擊切換福利分頁 (第 " + (retry + 1) + " 次嘗試)...");
                                        CommonUtils.compatClick(350, 1500, "福利分頁");
                                        sleep(1200);
                                    }
                                }

                                if (tabSuccess) {
                                    SCRIPT_STATE = "FIND_TAB";
                                    tabSearchRetry = 0;
                                } else {
                                    panelOpenRetry++;
                                    appendLog("⚠️ 切換福利分頁連續失敗，重置流程...");
                                }
                            } else {
                                panelOpenRetry++;
                                appendLog("⚠️ 開啟活動面板無反應，重試 (" + panelOpenRetry + "/5)...");
                                if (panelOpenRetry >= 5) {
                                    appendLog("❌ 開啟活動面板連續失敗，結束任務", true);
                                    SCRIPT_STATE = "EXIT_TASK";
                                }
                            }
                        } else {
                            appendLog("⚠️ 無法返回主畫面，重試中...");
                            sleep(1000);
                        }
                        break;

                    case "FIND_TAB":
                        appendLog("🔍 尋找「每日福利」分頁圖標...");
                        // 1. 優先尋找已選中的福利分頁
                        tabPos = CommonUtils.findImagePos(screen, "Welfare_Daily_Tab_On.png");
                        
                        // 2. 若沒找到已選中的，尋找未選中的福利分頁
                        if (!tabPos) {
                            var tabOffPos = CommonUtils.findImagePos(screen, "Welfare_Daily_Tab.png");
                            if (tabOffPos) {
                                appendLog("🎯 找到每日福利分頁，執行點擊切換...");
                                CommonUtils.offsetClick(tabOffPos.centerX, tabOffPos.centerY, "每日福利分頁");
                                sleep(1500);
                                // 切換後再次確認是否選中
                                SCRIPT_STATE = "FIND_TAB"; 
                            } else {
                                // 3. 兩者皆找不到，嘗試滑動尋找
                                tabSearchRetry++;
                                if (tabSearchRetry < 2) {
                                    appendLog("⚠️ 找不到福利分頁圖標，執行向右滑動尋找分頁 (重試第 " + tabSearchRetry + " 次)...");
                                    CommonUtils.compatSwipe(200, 1320, 665, 1320, 500, "向右滑動尋找分頁");
                                    sleep(1200);
                                } else {
                                    appendLog("❌ 嘗試兩次皆找不到每日福利分頁，跳過此任務", true);
                                    SCRIPT_STATE = "EXIT_TASK";
                                }
                            }
                        } else {
                            appendLog("✅ 每日福利分頁已開啟，進入紅點檢測...");
                            SCRIPT_STATE = "CHECK_RED_DOT";
                        }
                        break;

                    case "CHECK_RED_DOT":
                        if (!tabPos) {
                            appendLog("⚠️ 缺失分頁座標資訊，無法進行動態紅點檢測，直接進入領取流程...");
                            SCRIPT_STATE = "CLAIM_PROCESS";
                            claimSearchCount = 0;
                            break;
                        }

                        // 計算 Tab 的左上角座標
                        var tx = tabPos.x;
                        var ty = tabPos.y;
                        appendLog("📍 每日福利選中分頁左上角座標: (" + tx + ", " + ty + ")");

                        // 紅點特徵基準點的實際座標為 (153, 705)，相對於圖標左上角 (99, 724)
                        // 相對偏移 dx = 54, dy = -19
                        var targetDotX = tx + 54;
                        var targetDotY = ty - 19;
                        appendLog("🎯 計算出紅點檢測基準點座標: (" + targetDotX + ", " + targetDotY + ")");

                        // 限定檢測區域圍繞計算出的基準點 (大小 20x20)
                        var dotRegion = [targetDotX - 10, targetDotY - 10, 20, 20];
                        
                        var firstColor = "#FF3377";
                        var points = [
                            [15, 0, "#FF3275"]
                        ];

                        var hasRedDot = images.findMultiColors(screen, firstColor, points, {
                            region: dotRegion,
                            threshold: 15
                        });

                        if (hasRedDot) {
                            appendLog("🔴 檢測到福利分頁右上角有紅點，有待領取獎勵，進入領取與防 BUG 刷新流程...");
                            SCRIPT_STATE = "CLAIM_PROCESS";
                            claimSearchCount = 0;
                        } else {
                            appendLog("📝 檢測無紅點，表示無待領取獎勵，直接跳過任務");
                            SCRIPT_STATE = "EXIT_TASK";
                        }
                        break;

                    case "CLAIM_PROCESS":
                        var dayOfWeek = new Date().getDay(); // 0 = 星期日, 1-6 = 星期一~六
                        var isWeekend = (dayOfWeek === 5 || dayOfWeek === 6 || dayOfWeek === 0);

                        // 週末如果是第一次查找，需先切換至第二頁
                        if (isWeekend && claimSearchCount === 0) {
                            appendLog("📅 今日為週末 (五/六/日)，先向上滑動切換至第二頁...");
                            CommonUtils.compatSwipe(860, 1185, 860, 595, 500, "向上滑動至第二頁");
                            sleep(1000);
                            // 重新擷圖
                            if (screen) screen.recycle();
                            screen = CommonUtils.getResizedScreen();
                            if (!screen) { sleep(500); break; }
                        }

                        appendLog("🔍 尋找福利領取按鈕 (第 " + (claimSearchCount + 1) + " 次查找)...");
                        // 領取按鈕多點色
                        var claimColor = "#FFA01C";
                        var claimPoints = [
                            [58, 0, "#FFA01C"],
                            [64, -11, "#FF3377"],
                            [71, -13, "#FF3377"]
                        ];
                        // 搜尋區域：X 約 380~480，Y 約 200~850 (X=760 附近)
                        var searchRegion = [380, 200, 100, 650]; 

                        var claimPoint = images.findMultiColors(screen, claimColor, claimPoints, {
                            region: searchRegion,
                            threshold: 15
                        });

                        if (claimPoint) {
                            // 將 search 空間的 Y 座標轉換為設計空間 Y 座標
                            var designPoint = CommonUtils.toDesignCoord(claimPoint.x, claimPoint.y);
                            var clickY = designPoint.y;
                            appendLog("🎯 找到領取按鈕 (Search: " + claimPoint.x + "," + claimPoint.y + " -> Design Y: " + clickY + ")，點擊 (760, " + clickY + ")");
                            CommonUtils.compatClick(760, clickY, "領取福利");
                            sleep(1500);

                            // 檢查是否成功消失
                            if (screen) screen.recycle();
                            screen = CommonUtils.getResizedScreen();
                            if (screen) {
                                // 在原點擊位置附近做局部檢測
                                var verifyRegion = [claimPoint.x - 10, claimPoint.y - 15, 85, 30];
                                var stillExists = images.findMultiColors(screen, claimColor, claimPoints, {
                                    region: verifyRegion,
                                    threshold: 15
                                });
                                if (!stillExists) {
                                    appendLog("✅ 領取成功，按鈕已消失！");
                                    SCRIPT_STATE = "EXIT_TASK";
                                } else {
                                    claimVerifyCount++;
                                    if (claimVerifyCount < 2) {
                                        appendLog("⚠️ 按鈕未消失，嘗試重試點領取 (" + claimVerifyCount + ")...");
                                        // 保持在 CLAIM_PROCESS 再次嘗試點擊
                                    } else {
                                        appendLog("❌ 已重試點擊領取，但按鈕未消失，跳過領取", true);
                                        SCRIPT_STATE = "EXIT_TASK";
                                    }
                                }
                            } else {
                                SCRIPT_STATE = "EXIT_TASK";
                            }
                        } else {
                            claimSearchCount++;
                            if (claimSearchCount < 3) {
                                appendLog("⚠️ 未找到領取按鈕，可能遭遇面板未載入 BUG。執行滑動往返以刷新視窗 (" + claimSearchCount + "/3)...");
                                
                                if (!isWeekend) {
                                    // 1. 第一頁 (非週末)：滑到第二頁 -> 250ms -> 滑回第一頁 -> 400ms
                                    appendLog("🔄 [非週末刷新] 往返滑動中...");
                                    CommonUtils.compatSwipe(860, 1185, 860, 595, 500, "上滑到第二頁");
                                    sleep(250);
                                    CommonUtils.compatSwipe(860, 595, 860, 1185, 500, "下滑回第一頁");
                                    sleep(400);
                                } else {
                                    // 2. 第二頁 (週末)：滑回第一頁 -> 250ms -> 滑到第二頁 -> 400ms
                                    appendLog("🔄 [週末刷新] 往返滑動中...");
                                    CommonUtils.compatSwipe(860, 595, 860, 1185, 500, "下滑回第一頁");
                                    sleep(250);
                                    CommonUtils.compatSwipe(860, 1185, 860, 595, 500, "上滑到第二頁");
                                    sleep(400);
                                }
                                // 滑動刷新後，回到 CLAIM_PROCESS 最上方重新找圖
                            } else {
                                appendLog("❌ 已嘗試 3 次（包含 2 次滑動刷新）皆未找到領取按鈕，放棄領取", true);
                                SCRIPT_STATE = "EXIT_TASK";
                            }
                        }
                        break;

                    case "EXIT_TASK":
                        appendLog("🚪 每日福利任務執行完畢，執行退出程序...");
                        // 執行盲點點擊 3 下以關閉可能出現的獲得獎勵彈窗並退回主畫面
                        CommonUtils.multiClick(10, 1592, 3, 300, "關閉福利面板/獎勵彈窗");
                        sleep(800);
                        
                        // 二次確認是否回到主畫面
                        CommonUtils.returnToMainScreen();
                        
                        if (screen) {
                            screen.recycle();
                            screen = null;
                        }
                        appendLog("🎉 每日福利領取任務安全結束！");
                        return true;
                }

                loopCount++;
                sleep(500);
            }
            appendLog("❌ 每日福利任務執行超時/次數上限，強行結束", true);
            if (screen) screen.recycle();
            return false;
        } catch (e) {
            if (screen) screen.recycle();
            appendLog("❌ 每日福利任務發生異常: " + e.message, true);
            return false;
        }
    }
};
