module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var Common = require("../Utils/CommonUtils.js");
        Common.init(context);
        Common.CheckCase = false;

        var SCRIPT_STATE = "MAIN_SCREEN";
        var retryCount = 0;
        var checkCaseFailCount = 0;

        appendLog("🔙 返回登入模組啟動");

        while (true) {
            if (context.checkPause) context.checkPause();
            var screen = Common.getResizedScreen();
            if (!screen) { sleep(400); continue; }

            // === 狀態監測 (Common.CheckCase) ===
            if (Common.CheckCase) {
                appendLog("🔍 [CheckCase] 偵測次數過多，重新確認當前位置...");
                var fallbackState = Common.Case_Check(screen, {
                    "FINISH": [
                        { name: "Notice_Btn_Close.png", threshold: 0.9, region: [125, 780, 275, 120] },
                        { name: "Notice_Btn_Close2.png", threshold: 0.9, region: [125, 780, 275, 120] },
                        "Btn_Click_To_Play.png"
                    ],
                    "MAIN_SCREEN": ["Main_Screen.png"],
                    "SERVICES_RETURN": ["Setting_Panel.png"]
                });

                if (fallbackState) {
                    appendLog("🔄 [CheckCase] 自動切換狀態至: " + fallbackState);
                    SCRIPT_STATE = fallbackState;
                    Common.CheckCase = false;
                    retryCount = 0;
                    checkCaseFailCount = 0;
                } else {
                    checkCaseFailCount++;
                    appendLog("⚠️ [CheckCase] 無法識別當前畫面 (第 " + checkCaseFailCount + " 次)，嘗試執行盲點返回...");
                    if (checkCaseFailCount >= 3) {
                        appendLog("🚨 [CheckCase] 連續失敗達上限，啟動遊戲重啟機制...");
                        var RO_Restarter = require("./RO_Restarter.js");
                        RO_Restarter.run();
                        appendLog("✅ 遊戲已重啟，視為成功返回登入畫面");
                        SCRIPT_STATE = "FINISH";
                        Common.CheckCase = false;
                        retryCount = 0;
                        checkCaseFailCount = 0;
                        sleep(15000);
                    } else {
                        Common.multiClick(10, 1592, 3, 300);
                        Common.CheckCase = false;
                        retryCount = 0;
                    }
                }
            }

            switch (SCRIPT_STATE) {
                case "MAIN_SCREEN":
                    // 1. 檢測公告畫面 (如果已經在公告畫面，代表已經返回登入)
                    if (Common.isImageVisible(screen, "Notice_Btn_Close.png", 0.85, [125, 780, 275, 120]) || 
                        Common.isImageVisible(screen, "Notice_Btn_Close2.png", 0.85, [125, 780, 275, 120])) {
                        appendLog("✅ 已經在登入公告畫面，跳過返回流程");
                        SCRIPT_STATE = "FINISH";
                        break;
                    }

                    // 2. 直接調用 returnToMainScreen 確保回到主畫面，處理所有彈窗/死亡
                    Common.returnToMainScreen();

                    // 3. 擷取最新畫面以檢測主畫面
                    var freshScreen = Common.getResizedScreen();
                    if (freshScreen) {
                        if (Common.isImageVisible(freshScreen, "Main_Screen.png", 0.85)) {
                            appendLog("✅ 檢測到主畫面，點擊[設置]");
                            Common.openGameplayPanel("設置");
                            sleep(2000); // 點擊後延遲 2 秒

                            // 確認是否有進入到設置面板(找圖空間: [175, 30, 150, 80])
                            var checkScreen = Common.getResizedScreen();
                            if (checkScreen) {
                                if (Common.isImageVisible(checkScreen, "Setting_Panel.png", 0.85, [175, 30, 160, 80])) {
                                    appendLog("✅ 確認進入設置面板");
                                    SCRIPT_STATE = "SERVICES_RETURN";
                                    retryCount = 0;
                                } else {
                                    appendLog("⚠️ 未能確認進入設置面板，將在下一輪重試");
                                    retryCount++;
                                }
                                checkScreen.recycle();
                            }
                        } else {
                            retryCount++;
                            appendLog("⚠️ 尚未回到主畫面 (第 " + retryCount + " 次)，將在下一輪重試...");
                            if (retryCount >= 3) {
                                appendLog("🚨 重試次數過多，下一次迴圈將啟動 CheckCase");
                                Common.CheckCase = true;
                            }
                        }
                        freshScreen.recycle();
                    }
                    break;

                case "SERVICES_RETURN":
                    Common.compatClick(720, 200, "服務"); sleep(300);
                    Common.compatClick(718, 747, "返回登入"); sleep(500);
                    Common.compatClick(660, 1030, "確定返回"); sleep(2000);
                    SCRIPT_STATE = "WAIT_LOGIN";
                    retryCount = 0;
                    break;

                case "WAIT_LOGIN":
                    // 1. 檢查是否有 HOTFIX 提示
                    var hotfixPos = Common.findImagePos(screen, "Btn_Hotfix_Confirm.png", 0.85, [135, 550, 250, 80]);
                    if (hotfixPos) {
                        appendLog("⚠️ 偵測到 HOTFIX 更新提示，點擊確認並啟動重啟機制...");
                        Common.offsetClick(hotfixPos.centerX, hotfixPos.centerY, "HOTFIX確認");
                        sleep(2000);
                        
                        var RO_Restarter = require("./RO_Restarter.js");
                        RO_Restarter.run({
                            rootDir: rootDir,
                            storage: storage,
                            checkPause: context.checkPause,
                            appendLog: appendLog
                        });
                        SCRIPT_STATE = "FINISH";
                        break;
                    }

                    // 2. 檢查公告畫面或點擊開始遊戲畫面
                    if (Common.isImageVisible(screen, "Notice_Btn_Close.png", 0.85, [125, 780, 275, 120]) || 
                        Common.isImageVisible(screen, "Notice_Btn_Close2.png", 0.85, [125, 780, 275, 120]) ||
                        Common.isImageVisible(screen, "Btn_Click_To_Play.png", 0.8)) {
                        appendLog("✅ 成功返回登入畫面");
                        SCRIPT_STATE = "FINISH";
                        break;
                    }

                    retryCount++;
                    appendLog("⏳ 等待登入或公告畫面就緒... (第 " + retryCount + " 次嘗試)");
                    if (retryCount >= 10) {
                        appendLog("🚨 等待超時，啟動遊戲重啟機制...");
                        var RO_Restarter = require("./RO_Restarter.js");
                        RO_Restarter.run({
                            rootDir: rootDir,
                            storage: storage,
                            checkPause: context.checkPause,
                            appendLog: appendLog
                        });
                        SCRIPT_STATE = "FINISH";
                    } else {
                        sleep(1500);
                    }
                    break;

                case "FINISH":
                    appendLog("🎉 返回登入模組成功完成！");
                    if (screen) screen.recycle();
                    return; // 結束模組任務
            }
            if (screen) screen.recycle();
            sleep(1000);
        }
    }
};
