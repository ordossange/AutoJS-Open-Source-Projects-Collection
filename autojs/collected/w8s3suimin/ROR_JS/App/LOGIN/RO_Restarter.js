/**
 * RO_Restarter.js
 * 功能：重開遊戲。
 * 1. 偵測遊戲是否安裝 (防呆)。
 * 2. 若遊戲執行中 (無論前後台)，跳轉至設定頁面強制停止。
 * 3. 重新啟動遊戲。
 */

var RO_PACKAGE = "com.ggv.rebirth.tw";

var RO_Restarter = {
    run: function (options) {
        options = options || {};
        var appendLog = (options && options.appendLog) ? options.appendLog : function(msg, isError) {
            if (typeof events !== "undefined" && events.broadcast) {
                events.broadcast.emit("append_log", msg, !!isError);
                if (isError) console.log("[RO_Restarter] " + msg);
            } else {
                if (isError) console.error(msg);
                else console.log(msg);
            }
        };

        appendLog("--- 開始執行 RO_Restarter ---");

        // 1. 防呆提示：檢查遊戲是否安裝
        if (!app.getAppName(RO_PACKAGE)) {
            var errorMsg = "【防呆提示】\n找不到遊戲包名：" + RO_PACKAGE + "\n請確認系統中是否已安裝《RO Rebirth》遊戲。";
            appendLog(errorMsg, true);
            alert("找不到遊戲", errorMsg);
            exit();
        }

        // 2. 嘗試強制關閉遊戲
        if (options && options.skipForceStop) {
            appendLog("跳過強制停止步驟，直接準備啟動...");
        } else {
            appendLog("正在開啟應用程式設定頁面...");
            app.openAppSetting(RO_PACKAGE);

            // 等待「強制停止」按鈕出現 (支持繁、簡、英)
            var forceStopBtn = textMatches(/強制停止|强制停止|FORCE STOP|強行停止/).findOne(5000);

            if (forceStopBtn) {
                if (forceStopBtn.enabled()) {
                    appendLog("偵測到遊戲執行中，正在執行強制停止...");
                    forceStopBtn.click();

                    var confirmBtn = textMatches(/確定|确定|強行停止|OK/).findOne(2000);
                    if (confirmBtn) {
                        confirmBtn.click();
                        appendLog("已確認強制停止。");
                        sleep(1000);
                    }
                } else {
                    appendLog("偵測到遊戲目前未在執行 (強制停止按鈕不可點擊)。");
                }
            } else {
                appendLog("未找到「強制停止」按鈕，可能頁面載入緩慢或系統介面不相符。");
            }
        }

        // 3. 返回並重新啟動
        appendLog("準備啟動遊戲...");
        home();
        sleep(3000);

        if (app.launch(RO_PACKAGE)) {
            appendLog("啟動指令已發送，等待遊戲進入...");

            if (waitForPackage(RO_PACKAGE, 15000)) {
                appendLog("遊戲已成功啟動。");

                // 進行主畫面與多種登入介面的主動偵測
                if (true) {
                    appendLog("🔍 開始偵測當前畫面狀態與載入進度...");
                    var CommonUtils = null;
                    try {
                        CommonUtils = require("../Utils/CommonUtils.js");
                    } catch (e) {
                        try {
                            CommonUtils = require("./Utils/CommonUtils.js");
                        } catch (e2) {
                            try {
                                CommonUtils = require("./CommonUtils.js");
                            } catch (e3) {}
                        }
                    }

                    if (CommonUtils && typeof CommonUtils.init === "function") {
                        CommonUtils.init({
                            rootDir: options.rootDir,
                            storage: options.storage,
                            checkPause: options.checkPause,
                            appendLog: appendLog
                        });
                    }

                    var detectedState = "UNKNOWN";
                    var lastProgressBarProgress = null;
                    var stuckCounter = 0;

                    // 輔助函式：計算 RGB 顏色歐氏距離
                    var getColorDist = function(cInt, cHex) {
                        var r1 = colors.red(cInt), g1 = colors.green(cInt), b1 = colors.blue(cInt);
                        var targetInt = colors.parseColor(cHex);
                        var r2 = colors.red(targetInt), g2 = colors.green(targetInt), b2 = colors.blue(targetInt);
                        return Math.sqrt((r1-r2)*(r1-r2) + (g1-g2)*(g1-g2) + (b1-b2)*(b1-b2));
                    };

                    // 輔助函式：偵測遊戲初始化進度條進度
                    var detectInitProgressBarProgress = function(screenImg) {
                        if (!screenImg) return null;

                        var isBlue = function(c) {
                            var blueColors = ["#47B1FE", "#49B2FE", "#48B2FE", "#42B0FF"];
                            for (var bIdx = 0; bIdx < blueColors.length; bIdx++) {
                                if (getColorDist(c, blueColors[bIdx]) < 30) return true;
                            }
                            return false;
                        };

                        var isWhite = function(c) {
                            var whiteColors = ["#EAEAEA", "#EBEBEB"];
                            for (var wIdx = 0; wIdx < whiteColors.length; wIdx++) {
                                if (getColorDist(c, whiteColors[wIdx]) < 20) return true;
                            }
                            return false;
                        };

                        var startX = 22;
                        var endX = 483;
                        var targetY = 819;
                        var totalWidth = endX - startX;

                        // 第一層：5 個點特徵確認 (0%, 25%, 50%, 75%, 100%)
                        var p1_count = 5;
                        var p1_results = [];
                        for (var idx1 = 0; idx1 < p1_count; idx1++) {
                            var x1 = Math.round(startX + totalWidth * (idx1 / (p1_count - 1)));
                            var c1 = images.pixel(screenImg, x1, targetY);
                            var blue = isBlue(c1);
                            var white = isWhite(c1);
                            if (!blue && !white) return null; // 任何點不合規即判定非進度條畫面
                            p1_results.push({ x: x1, isBlue: blue });
                        }

                        // 第二層：4 個中點粗略分類 (12.5%, 37.5%, 62.5%, 87.5%)
                        var p2_count = 4;
                        var p2_results = [];
                        for (var idx2 = 0; idx2 < p2_count; idx2++) {
                            var x2 = Math.round(startX + totalWidth * ((idx2 + 0.5) / p2_count));
                            var c2 = images.pixel(screenImg, x2, targetY);
                            
                            var minBlueDist = 999;
                            var blueColors = ["#47B1FE", "#49B2FE", "#48B2FE", "#42B0FF"];
                            for (var b = 0; b < blueColors.length; b++) {
                                var d = getColorDist(c2, blueColors[b]);
                                if (d < minBlueDist) minBlueDist = d;
                            }
                            var minWhiteDist = 999;
                            var whiteColors = ["#EAEAEA", "#EBEBEB"];
                            for (var w = 0; w < whiteColors.length; w++) {
                                var dW = getColorDist(c2, whiteColors[w]);
                                if (dW < minWhiteDist) minWhiteDist = dW;
                            }
                            p2_results.push({ x: x2, isBlue: minBlueDist < minWhiteDist });
                        }

                        // 合併排序並尋找分界
                        var allPoints = p1_results.concat(p2_results);
                        allPoints.sort(function(a, b) { return a.x - b.x; });

                        var lastBlueIdx = -1;
                        var firstWhiteIdx = -1;
                        for (var k = 0; k < allPoints.length; k++) {
                            if (allPoints[k].isBlue) {
                                lastBlueIdx = k;
                            } else if (firstWhiteIdx === -1) {
                                firstWhiteIdx = k;
                            }
                        }

                        if (lastBlueIdx === -1) return 0;
                        if (firstWhiteIdx === -1) return 100;

                        var leftX = allPoints[lastBlueIdx].x;
                        var rightX = allPoints[firstWhiteIdx].x;

                        // 第三層：10 等分細部掃描
                        var p3_count = 10;
                        var exactBoundaryX = leftX;
                        for (var m = 0; m < p3_count; m++) {
                            var x3 = Math.round(leftX + (rightX - leftX) * (m / (p3_count - 1)));
                            var c3 = images.pixel(screenImg, x3, targetY);
                            if (isBlue(c3)) {
                                exactBoundaryX = x3;
                            } else {
                                break;
                            }
                        }

                        var progress = ((exactBoundaryX - startX) / totalWidth) * 100;
                        if (progress < 0) progress = 0;
                        if (progress > 100) progress = 100;
                        return Math.round(progress);
                    };

                    if (CommonUtils) {
                        // 進行最多 40 次偵測 (每次間隔 1.5 秒，約 60 秒)
                        for (var i = 0; i < 40; i++) {
                            if (options.checkPause) options.checkPause();

                            var screen = CommonUtils.getResizedScreen();
                            if (!screen) {
                                sleep(1500);
                                continue;
                            }

                            // 0.5 偵測到 HOTFIX 更新提示
                            var hotfixPos = CommonUtils.findImagePos(screen, "Btn_Hotfix_Confirm.png", 0.85, [135, 550, 250, 80]);
                            if (hotfixPos) {
                                appendLog("⚠️ 啟動過程中偵測到 HOTFIX 更新提示，點擊確認並重開遊戲...");
                                CommonUtils.offsetClick(hotfixPos.centerX, hotfixPos.centerY, "HOTFIX確認");
                                screen.recycle();
                                sleep(2000);
                                var self = require("./RO_Restarter.js");
                                self.run({ rootDir: options.rootDir, storage: options.storage, appendLog: appendLog, checkPause: options.checkPause });
                                return;
                            }

                            // A. 遊戲初始化進度條與卡死比對
                            var currentProgress = detectInitProgressBarProgress(screen);
                            if (currentProgress !== null) {
                                if (i % 4 === 0) {
                                    appendLog("⏳ 偵測到遊戲初始化進度條：" + currentProgress + "%" + 
                                              (stuckCounter > 0 ? " (已維持相同進度 " + stuckCounter + " 次)" : ""));
                                }
                                if (lastProgressBarProgress !== null && currentProgress === lastProgressBarProgress) {
                                    stuckCounter++;
                                    if (stuckCounter >= 10) { // 10次 * 1.5秒 = 15秒
                                        appendLog("🚨 偵測到初始化進度條卡死（15秒未變動），啟動強制重啟救援！", true);
                                        screen.recycle();
                                        var self = require("./RO_Restarter.js");
                                        self.run({ rootDir: options.rootDir, storage: options.storage, appendLog: appendLog, checkPause: options.checkPause });
                                        return;
                                    }
                                } else {
                                    stuckCounter = 0;
                                    lastProgressBarProgress = currentProgress;
                                }
                                screen.recycle();
                                sleep(1500);
                                continue;
                            } else {
                                stuckCounter = 0;
                                lastProgressBarProgress = null;
                            }

                            // 1. 讀取中判定 (過圖載入畫面)
                            if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                                if (i % 4 === 0) {
                                    appendLog("⏳ 軟啟動偵測：遊戲讀取中，繼續等待... (" + (i + 1) + "/40)");
                                }
                                screen.recycle();
                                sleep(1500);
                                continue;
                            }

                            // 2. 遊戲公告/通知判定
                            var isNotice = !!(CommonUtils.isImageVisible(screen, "Notice_Btn_Close.png", 0.85, [125, 780, 275, 120]) || 
                                              CommonUtils.isImageVisible(screen, "Notice_Btn_Close2.png", 0.85, [125, 780, 275, 120]));
                            if (isNotice) {
                                detectedState = "NOTICE";
                                appendLog("✅ 軟啟動偵測成功：已在【公告/通知畫面】！");
                                screen.recycle();
                                break;
                            }

                            // 3. 點擊開始遊戲判定 (包含登入對話框防呆)
                            var isPlay = !!CommonUtils.isImageVisible(screen, "Btn_Click_To_Play.png", 0.8, [100, 500, 300, 350]);
                            var isGoogleLogin = !!CommonUtils.isImageVisible(screen, "Btn_Login_Account.png", 0.85);
                            var isLoginText = false;
                            try {
                                if (textMatches(/.*(Google|Facebook|遊客|游客).*(登入|登录).*/).exists() || textMatches(/(切換帳號|切换账号)/).exists()) {
                                    isLoginText = true;
                                }
                            } catch(e) {}
                            
                            if (isPlay || isGoogleLogin || isLoginText) {
                                detectedState = "CLICK_TO_PLAY";
                                appendLog("✅ 軟啟動偵測成功：已在【點擊開始遊戲登入頁面】！");
                                screen.recycle();
                                break;
                            }

                            // 4. 主畫面顏色與圖片判定 (支援半透明遮罩覆蓋的暗度)
                            var isMain = !!CommonUtils.isImageVisible(screen, "Main_Screen.png", 0.85, [0, 780, 75, 120]);
                            if (!isMain) {
                                isMain = !!CommonUtils.checkIsMainScreen(screen);
                            }

                            if (isMain) {
                                detectedState = "MAIN_SCREEN";
                                appendLog("✅ 軟啟動偵測成功：已在【遊戲主畫面】！");
                                screen.recycle();
                                break;
                            }

                            // 5. 伺服器列表判定
                            var isServer = !!CommonUtils.isImageVisible(screen, "Server_List_Title.png", 0.85, [170, 20, 150, 120]);
                            if (isServer) {
                                detectedState = "SERVER_LIST";
                                appendLog("✅ 軟啟動偵測成功：已在【伺服器列表選擇頁面】！");
                                screen.recycle();
                                break;
                            }

                            // 6. 角色選擇判定
                            var isChar = !!(CommonUtils.isImageVisible(screen, "Char_Btn_Delete.png", 0.85, [420, 800, 80, 80]) ||
                                             CommonUtils.isImageVisible(screen, "Btn_Start_Adventure.png", 0.85, [150, 750, 200, 120]));
                            if (isChar) {
                                detectedState = "CHAR_SELECT";
                                appendLog("✅ 軟啟動偵測成功：已在【角色選擇頁面】！");
                                screen.recycle();
                                break;
                            }

                            if (i % 4 === 0) {
                                appendLog("⏳ 軟啟動偵測：正在等待畫面就緒... (" + (i + 1) + "/40)");
                            }
                            screen.recycle();
                            sleep(1500);
                        }
                    }

                    if (options.storage) {
                        options.storage.put("Restarter_LastState", detectedState);
                    }
                }
            } else {
                appendLog("警告：等待遊戲啟動超時，請檢查設備狀態。");
            }
        } else {
            appendLog("錯誤：無法啟動遊戲，請檢查包名是否正確。", true);
        }
    }
};

module.exports = RO_Restarter;
