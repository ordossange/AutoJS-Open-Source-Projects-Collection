// ==========================================
// 任務：獸王爭霸 (WarCraft.js)
// ==========================================

module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var targetAttempts = storage.get("warcraft_attempts", 2);
        
        appendLog("🐺 [獸王爭霸] 任務啟動");
        appendLog("📊 目標挑戰次數: " + targetAttempts + "次");

        var state = "CHECK_MAIN";
        var currentAttempt = 0;
        var maxLoop = 3000; // 放大總容忍度，改由各階段的超時來控制防呆
        var loopCount = 0;
        var retryCount = 0;
        var swipeCount = 0;
        var prepFailCount = 0;
        var combatStartTime = 0;
        var lastCheckCaseLogTime = 0;

        try {
            while (loopCount < maxLoop) {
                if (context.checkPause) context.checkPause();
                
                // For layout templates
                var resScreen = CommonUtils.getResizedScreen();
                if (!resScreen) { sleep(400); continue; }

                switch (state) {
                    case "CHECK_MAIN":
                        if (CommonUtils.returnToMainScreen()) {
                            // 點擊玩法
                            CommonUtils.openGameplayPanel("玩法");
                            sleep(1500);
                            state = "ENTER_PANEL";
                            swipeCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount > 3) {
                                appendLog("🚨 無法進入主畫面，結束任務", true);
                                if (resScreen) resScreen.recycle();
                                return false;
                            }
                        }
                        break;

                    case "ENTER_PANEL":
                        // 檢查是否已在獸王爭霸面板 (找對戰按鈕圖標)
                        var battleIconPoints = [
                            [-32, 0, "#59ADFF"],
                            [76, 0, "#59ACFE"],
                            [-38, -17, "#F7F9FA"],
                            [83, 17, "#61CEF2"]
                        ];
                        var pBattleIcon = images.findMultiColors(resScreen, "#59ADFF", battleIconPoints, {
                            region: [350, 117, 148, 360],
                            threshold: 15
                        });

                        if (pBattleIcon) {
                            appendLog("🎯 已在獸王爭霸面板");
                            state = "SELECT_OPPONENT";
                            break;
                        }

                        // 尚未進入面板，尋找入口圖示 WarCraft_Panel.png 
                        // (假設 WarCraft_Panel.png 是 Resize 過的，使用 resScreen 搜尋)
                        var p = CommonUtils.isImageVisible(resScreen, "WarCraft_Panel.png", 0.8, [5, 288, 500, 522]);
                        if (p) {
                            CommonUtils.offsetClick(p.x + 40, p.y + 40, "點擊獸王爭霸面板按鈕"); 
                            sleep(2000);
                        } else {
                            if (swipeCount < 3) {
                                CommonUtils.compatSwipe(800, 1390, 800, 650, 300, "上滑找獸王爭霸按鈕"); 
                                sleep(1000);
                                swipeCount++;
                            } else {
                                appendLog("⚠️ 滑動三次仍未找到獸王爭霸入口");
                                retryCount++;
                                if (retryCount >= 3) {
                                    appendLog("🚨 尋找獸王爭霸入口失敗，結束任務", true);
                                    if (resScreen) resScreen.recycle();
                                    return false;
                                }
                                CommonUtils.openGameplayPanel("玩法");
                                sleep(1500);
                                swipeCount = 0;
                            }
                        }
                        break;

                    case "SELECT_OPPONENT":
                        var bIconPoints = [
                            [-32, 0, "#59ADFF"],
                            [76, 0, "#59ACFE"],
                            [-38, -17, "#F7F9FA"],
                            [83, 17, "#61CEF2"]
                        ];
                        var target = null;
                        var currentRegion = [350, 117, 148, 360];
                        while (true) {
                            var t = images.findMultiColors(resScreen, "#59ADFF", bIconPoints, {
                                region: currentRegion,
                                threshold: 15
                            });
                            if (t) {
                                target = t; // 更新為最新找到的 (越找越下面)
                                var newY = t.y + 10;
                                var maxBottom = 117 + 360;
                                if (newY < maxBottom) {
                                    currentRegion = [350, newY, 148, maxBottom - newY];
                                } else {
                                    break;
                                }
                            } else {
                                break;
                            }
                        }
                        
                        if (target) {
                            CommonUtils.offsetClick(target.x, target.y, "點擊對戰對手");
                            sleep(2000);
                            state = "CHECK_PREP_SCREEN";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 3) {
                                appendLog("⚠️ 找不到對手，結束任務");
                                state = "FINISHED";
                            }
                        }
                        break;

                    case "CHECK_PREP_SCREEN":
                        var prepPoints = [
                            [172, 34, "#3F7BCD"],
                            [274, 578, "#60ABFE"],
                            [-100, 576, "#5EACFF"],
                            [264, 486, "#F9D3D8"]
                        ];
                        var pPrep = images.findMultiColors(resScreen, "#C94A74", prepPoints, {
                            threshold: 15
                        });

                        if (pPrep) {
                            appendLog("⚔️ 已進入對戰準備畫面，點擊進入戰鬥");
                            CommonUtils.compatClick(670, 1430, "進入戰鬥");
                            sleep(2000);
                            state = "WAIT_FOR_LOAD";
                            retryCount = 0;
                            prepFailCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 5) {
                                prepFailCount++;
                                if (prepFailCount > 3) {
                                    appendLog("🚨 [防卡死] 多次無法點擊進入對戰準備畫面，觸發 CheckCase", true);
                                    CommonUtils.CheckCase = true;
                                    state = "FINISHED";
                                    break;
                                }
                                appendLog("⚠️ 無法進入對戰準備畫面，重試... (" + prepFailCount + "/3)");
                                state = "SELECT_OPPONENT";
                                retryCount = 0;
                            }
                        }
                        break;

                    case "WAIT_FOR_LOAD":
                        var isLoading = CommonUtils.isLoading(resScreen);
                        if (isLoading) {
                            appendLog("⏳ 正在進入對戰過圖...");
                            state = "WAIT_LOAD_FINISH";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 3) {
                                appendLog("⚠️ 嘗試3次點擊皆未過圖，判定角色無挑戰次數，結束任務。");
                                state = "FINISHED";
                            } else {
                                appendLog("⚠️ 未偵測到過圖，再次嘗試點擊 (" + retryCount + "/3)...");
                                CommonUtils.compatClick(670, 1430, "進入戰鬥"); 
                                sleep(1000);
                            }
                        }
                        break;

                    case "WAIT_LOAD_FINISH":
                        var loading = CommonUtils.isLoading(resScreen);
                        if (!loading) {
                            appendLog("⚔️ 過圖完成，已進入戰鬥。");
                            sleep(2000); // 確保介面穩定
                            state = "COMBAT_WAIT";
                            combatStartTime = Date.now();
                        } else {
                            retryCount++;
                            if (retryCount > 70) {
                                appendLog("🚨 [防卡死] 進入戰鬥過圖時間過長 (超過35秒)，觸發 CheckCase", true);
                                CommonUtils.CheckCase = true;
                                state = "FINISHED";
                                break;
                            }
                            if (retryCount === 1 || retryCount % 20 === 0) appendLog("⏳ 等待進入戰鬥過圖結束... (" + retryCount + "/70)");
                        }
                        break;

                    case "COMBAT_WAIT":
                        var endPoints = [
                            [302, -44, "#F7F9FA"],
                            [274, 72, "#59B2F8"],
                            [102, 74, "#5CAEF8"]
                        ];
                        var pEnd = images.findMultiColors(resScreen, "#F7F9FA", endPoints, {
                            threshold: 15
                        });

                        if (pEnd) {
                            // 進入 CHECKCASE_END 進行二次確認，避免過早誤判
                            if (Date.now() - lastCheckCaseLogTime > 10000) {
                                appendLog("🔍 [CHECKCASE] 疑似偵測到結算畫面，進行二次驗證...");
                                lastCheckCaseLogTime = Date.now();
                            }
                            state = "CHECKCASE_END";
                            retryCount = 0;
                        } else {
                            if (Date.now() - combatStartTime > 120000) {
                                appendLog("⚠️ 單場對戰已超過 2 分鐘，疑似卡死，觸發 CheckCase", true);
                                CommonUtils.CheckCase = true;
                                state = "FINISHED";
                                break;
                            }
                            if (loopCount % 20 === 0) {
                                appendLog("⚔️ 對戰中... 等待結算畫面");
                            }
                        }
                        break;

                    case "CHECKCASE_END":
                        var endPoints = [
                            [302, -44, "#F7F9FA"],
                            [274, 72, "#59B2F8"],
                            [102, 74, "#5CAEF8"]
                        ];
                        var pEndConfirm = images.findMultiColors(resScreen, "#F7F9FA", endPoints, {
                            threshold: 15
                        });
                        
                        if (pEndConfirm) {
                            appendLog("🏆 [CHECKCASE] 二次驗證通過，確認對戰已結束！");
                            sleep(1000);
                            CommonUtils.compatClick(466, 1086, "點擊返回");
                            sleep(2000);
                            state = "EXIT_COMBAT";
                            retryCount = 0;
                            lastCheckCaseLogTime = 0; // 重置，確保下一場一開始就會印
                        } else {
                            retryCount++;
                            if (retryCount > 3) {
                                if (Date.now() - lastCheckCaseLogTime < 5000) {
                                    appendLog("⚠️ [CHECKCASE] 結算畫面消失，判定為過早誤判特效，返回戰鬥等待...");
                                }
                                state = "COMBAT_WAIT";
                            } else {
                                sleep(1000); // 靜音倒數日誌，以免洗畫面
                            }
                        }
                        break;

                    case "EXIT_COMBAT":
                        var endPoints = [
                            [302, -44, "#F7F9FA"],
                            [274, 72, "#59B2F8"],
                            [102, 74, "#5CAEF8"]
                        ];
                        var pEndStillThere = images.findMultiColors(resScreen, "#F7F9FA", endPoints, {
                            threshold: 15
                        });

                        if (pEndStillThere) {
                            retryCount++;
                            if (retryCount > 5) {
                                appendLog("🚨 [防卡死] 連續點擊返回無效，強制觸發 CheckCase", true);
                                CommonUtils.CheckCase = true;
                                state = "FINISHED";
                                break;
                            }
                            appendLog("⚠️ 似乎沒點到返回按鈕，再次嘗試點擊... (" + retryCount + "/5)");
                            CommonUtils.compatClick(466, 1086, "點擊返回");
                            sleep(2000);
                            break;
                        }

                        var loading = CommonUtils.isLoading(resScreen);
                        if (loading) {
                            appendLog("⏳ 偵測到返回過圖讀取中...");
                            state = "EXIT_LOAD_FINISH";
                            retryCount = 0;
                        } else {
                            // 若點擊返回後沒馬上過圖，給予緩衝次數
                            retryCount++;
                            if (retryCount > 15) {
                                appendLog("⚠️ 長時間未過圖，判定已返回面板...");
                                currentAttempt++;
                                if (currentAttempt < targetAttempts) {
                                    state = "ENTER_PANEL"; 
                                    swipeCount = 0;
                                } else {
                                    state = "FINISHED";
                                }
                                retryCount = 0;
                            } else {
                                if (retryCount === 1) appendLog("⏳ 等待觸發返回過圖 (" + retryCount + "/15)...");
                            }
                        }
                        break;

                    case "EXIT_LOAD_FINISH":
                        var loading = CommonUtils.isLoading(resScreen);
                        if (!loading) {
                            currentAttempt++;
                            appendLog("✅ 已完成第 " + currentAttempt + " 次挑戰。");
                            if (currentAttempt < targetAttempts) {
                                appendLog("🔄 尚未達目標次數 " + targetAttempts + "，繼續下一輪...");
                                state = "ENTER_PANEL"; 
                                swipeCount = 0;
                                sleep(2000);
                            } else {
                                appendLog("🎉 達到目標次數，任務結束。");
                                state = "FINISHED";
                            }
                        } else {
                            retryCount++;
                            if (retryCount > 70) {
                                appendLog("🚨 [防卡死] 返回面板過圖時間過長 (超過35秒)，觸發 CheckCase", true);
                                CommonUtils.CheckCase = true;
                                state = "FINISHED";
                                break;
                            }
                            if (retryCount === 1 || retryCount % 20 === 0) appendLog("⏳ 等待返回面板過圖結束... (" + retryCount + "/70)");
                        }
                        break;

                    case "FINISHED":
                        appendLog("🎉 獸王爭霸任務完成，返回乾淨主畫面狀態！");
                        CommonUtils.returnToMainScreen();
                        if (resScreen) resScreen.recycle();
                        return true;
                }

                if (resScreen) resScreen.recycle();
                loopCount++;
                sleep(500);
            }
            appendLog("⚠️ 獸王爭霸任務執行超時，強制結束", true);
        } catch (e) {
            appendLog("❌ 獸王爭霸模組發生異常: " + e.message, true);
        } finally {
            if (typeof resScreen !== 'undefined' && resScreen) {
                try { resScreen.recycle(); } catch(ex) {}
            }
        }
        return false;
    }
};
