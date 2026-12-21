module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var Common = require("../Utils/CommonUtils.js");
        Common.init(context);
        Common.CheckCase = false;

        var SCRIPT_STATE = "CHECK_FLOW";
        var retryCount = 0;
        var checkCaseFailCount = 0;

        appendLog("🔄 換帳號模組啟動");

        while (true) {
            if (context.checkPause) context.checkPause();
            var screen = Common.getResizedScreen();
            if (!screen) { sleep(400); continue; }

            // === 狀態監測 (Common.CheckCase) ===
            if (Common.CheckCase) {
                appendLog("🔍 [CheckCase] 偵測次數過多，重新確認當前位置...");
                var fallbackState = Common.Case_Check(screen, [
                    { caseName: "CHECK_FLOW", images: [
                        { name: "Notice_Btn_Close.png", threshold: 0.9, region: [125, 780, 275, 120] },
                        { name: "Notice_Btn_Close2.png", threshold: 0.9, region: [125, 780, 275, 120] },
                        "Btn_Hotfix_Confirm.png"
                    ]},
                    { caseName: "GOOGLE_LOGIN", images: ["Btn_Login_Account.png"] },
                    { caseName: "Click_To_Play", images: ["Btn_Click_To_Play.png", "Btn_Switch_Account.png"] }
                ]);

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
                        SCRIPT_STATE = "CHECK_FLOW";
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
                case "CHECK_FLOW":
                    // 0. 檢查是否有 HOTFIX 提示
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
                        SCRIPT_STATE = "CHECK_FLOW";
                        break;
                    }

                    // 先檢查是否有 Google 登入按鈕 (流程二：直接顯示原生 widget)
                    var googleBtn = textMatches(/Google (登入|登录)/).findOnce();
                    var googleImg = Common.isImageVisible(screen, "Btn_Login_Account.png", 0.85);
                    // 僅排除含有「綁定」字樣的頁面 (P1)，因為切換頁面 (P2) 也可能有 Facebook
                    var isBindingPage = textMatches(/.*(綁定|绑定).*/).exists();

                    if ((googleBtn || googleImg) && !isBindingPage) {
                        appendLog("✅ 檢測到「Google 登入」按鈕/圖片，進入登入流程");
                        SCRIPT_STATE = "GOOGLE_LOGIN";
                    } else {
                        // 檢查是否有公告畫面 (流程一：顯示遊戲公告)
                        var noticePos = Common.findImagePos(screen, "Notice_Btn_Close.png", 0.85, [125, 780, 275, 120]) ||
                                        Common.findImagePos(screen, "Notice_Btn_Close2.png", 0.85, [125, 780, 275, 120]);
                        if (noticePos) {
                            appendLog("✅ 檢測到公告畫面，關閉遊戲公告...");
                            Common.compatClick(550, 1475, "關閉遊戲公告");
                            sleep(1500);
                            SCRIPT_STATE = "Click_To_Play";
                            retryCount = 0;
                        } else if (Common.isImageVisible(screen, "Btn_Click_To_Play.png", 0.8)) {
                            // 如果已經關閉過公告，或者直接有「點擊開始遊戲」畫面
                            appendLog("✅ 檢測到[點擊開始遊戲]畫面，進入 Click_To_Play 流程");
                            SCRIPT_STATE = "Click_To_Play";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            appendLog("⏳ 等待畫面就緒 (第 " + retryCount + " 次嘗試)，等待 2 秒後重試...");
                            if (retryCount >= 3) {
                                appendLog("⚠️ 重試達上限，下一次迴圈將啟動 CheckCase");
                                Common.CheckCase = true;
                            }
                            sleep(2000);
                        }
                    }
                    break;

                case "Click_To_Play":
                    // 先獲取畫面上所有關鍵元件
                    var googleBtn = textMatches(/Google (登入|登录)/).findOnce();
                    var googleImg = Common.isImageVisible(screen, "Btn_Login_Account.png", 0.85);
                    var isBindingPage = textMatches(/.*(綁定|绑定).*/).exists();
                    var playPos = Common.findImagePos(screen, "Btn_Click_To_Play.png", 0.8);
                    var switchBtn = textMatches(/(切換帳號|切换账号)/).findOnce();
                    var switchPic = Common.findImagePos(screen, "Btn_Switch_Account.png", 0.8);

                    // 【優先級 1】如果畫面上同時存在「切換帳號」，代表我們正在用戶中心面板，必須先點擊切換帳號來登出
                    if (switchBtn || switchPic) {
                        appendLog("✅ 偵測到[切換帳號]介面，直接進入切換帳號流程");
                        if (switchBtn) {
                            appendLog("✅ 點擊[切換帳號]元件...");
                            var b = switchBtn.bounds();
                            click(b.centerX(), b.centerY());
                        } else {
                            appendLog("✅ 點擊[切換帳號]圖片...");
                            Common.compatClick(555, 665);
                        }
                        sleep(2000);
                        SCRIPT_STATE = "GOOGLE_LOGIN";
                    } 
                    // 【優先級 2】如果沒有切換帳號，但有 Google 登入，代表登入選擇框已彈出，進入登入流程
                    else if ((googleBtn || googleImg) && !isBindingPage) {
                        appendLog("✅ [Click_To_Play] 偵測到「Google 登入」對話框，跳轉至登入流程");
                        SCRIPT_STATE = "GOOGLE_LOGIN";
                    } 
                    // 【優先級 3】如果在點擊開始遊戲的待機畫面，則點擊用戶中心開啟面板
                    else if (playPos) {
                        appendLog("✅ 成功跳轉到[點擊開始遊戲]登入畫面");
                        Common.compatClick(831, 194, "點擊用戶中心");
                        sleep(2000);
                    } else {
                        retryCount++;
                        appendLog("⏳ 等待[點擊開始遊戲]圖標... (第 " + retryCount + " 次嘗試)");
                        if (retryCount >= 3) {
                            appendLog("⚠️ 重試達上限，下一次迴圈將啟動 CheckCase");
                            Common.CheckCase = true;
                        }
                        if (retryCount >= 10) {
                            appendLog("⚠️ 未能偵測到[點擊開始遊戲]畫面 (達 10 次)，啟動遊戲重啟機制...");
                            var RO_Restarter = require("./RO_Restarter.js");
                            RO_Restarter.run();
                            SCRIPT_STATE = "CHECK_FLOW";
                            retryCount = 0;
                            sleep(15000);
                        } else {
                            sleep(1000);
                        }
                    }
                    break;

                case "GOOGLE_LOGIN":
                    appendLog("🔧 準備點擊「Google 登入」...");
                    var googleBtnNode = textContains("Google").findOne(2000);
                    if (googleBtnNode) {
                        var b = googleBtnNode.bounds();
                        // 取到的 bounds 已經是實際設備座標，直接使用 click()
                        click(b.centerX(), b.centerY());
                        appendLog("👉 點擊「Google 登入」");
                        sleep(2500); // 等待帳號選擇列表彈出

                        SCRIPT_STATE = "SELECT_ACCOUNT";
                    } else {
                        appendLog("⚠️ 找不到「Google 登入」按鈕元件，嘗試找圖");
                        var loginAccPos = Common.isImageVisible(screen, "Btn_Login_Account.png", 0.85, [22, 234, 120, 230]);
                        if (loginAccPos) {
                            appendLog("🎯 找到「Google 登入」圖標，點擊 (280, 530)");
                            Common.compatClick(280, 530, "Google 登入");
                            sleep(2500);
                            SCRIPT_STATE = "SELECT_ACCOUNT";
                        } else {
                            sleep(1000);
                        }
                    }
                    break;

                case "SELECT_ACCOUNT":
                    var targetAccount = storage.get("TargetAccount", "");
                    appendLog("🔧 尋找目標帳號: " + (targetAccount ? targetAccount : "第一個可用帳號"));

                    var accountNode = null;
                    if (targetAccount) {
                        accountNode = textContains(targetAccount).findOne(3000) || descContains(targetAccount).findOne(100);
                    } else {
                        accountNode = textContains("@gmail.com").findOne(3000) || descContains("@gmail.com").findOne(100);
                    }

                    if (accountNode) {
                        var ab = accountNode.bounds();
                        click(ab.centerX(), ab.centerY());
                        appendLog("👉 選擇目標帳號: " + (accountNode.text() || accountNode.desc()));
                        sleep(1000);
                        SCRIPT_STATE = "WAIT_CONFIRM_DISAPPEAR";
                        retryCount = 0;
                    } else {
                        retryCount++;
                        appendLog("⚠️ 找不到目標帳號按鈕，等待出現... (第 " + retryCount + " 次嘗試)");
                        if (retryCount >= 3) {
                            appendLog("⚠️ 重試達上限，下一次迴圈將啟動 CheckCase");
                            Common.CheckCase = true;
                        }
                        sleep(1000);
                    }
                    break;

                case "WAIT_CONFIRM_DISAPPEAR":
                    appendLog("⏳ 等待確認按鈕或選單消失...");
                    // 等待直到畫面上不再有 @gmail.com 或 Google 相關文字，視為對話框/確認按鈕已消失
                    var disappeared = false;
                    for (var i = 0; i < 10; i++) {
                        if (!textContains("@gmail.com").exists() && !textContains("Google").exists()) {
                            appendLog("✅ 確認按鈕/選單已消失");
                            disappeared = true;
                            break;
                        }
                        sleep(1000);
                    }
                    if (disappeared) {
                        SCRIPT_STATE = "FINISH";
                    } else {
                        appendLog("⚠️ 選單未消失（達上限），可能是連線異常，返回 SELECT_ACCOUNT 重試...");
                        SCRIPT_STATE = "SELECT_ACCOUNT";
                    }
                    break;

                case "FINISH":
                    appendLog("🎉 換帳號任務流程結束！");
                    if (screen) screen.recycle();
                    return; // 結束模組任務
            }
            if (screen) screen.recycle();
            sleep(1000);
        }
    }
};
