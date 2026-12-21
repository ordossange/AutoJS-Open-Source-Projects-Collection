module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        var MAX_DISPATCH_TIMES = storage.get("Pet_Max_Dispatch", 5);
        var SWIPE_SPEED = 600;
        var SCRIPT_STATE = "INIT";
        var loopCount = 0;
        var retryCount = 0;

        appendLog("🚀 寵物派遣模組任務啟動");

        try {
            while (true) {
                if (context.checkPause) context.checkPause();
                var screen = CommonUtils.getResizedScreen();
                if (!screen) { sleep(400); continue; }

                switch (SCRIPT_STATE) {
                    case "INIT":
                        if (CommonUtils.openGameplayPanel("玩法")) {
                            SCRIPT_STATE = "OPEN_FEATURES"; retryCount = 0;
                        }
                        break;

                    case "OPEN_FEATURES":
                        var petBtn = CommonUtils.findImagePos(screen, "Btn_Pet_Expedition.png", 0.85);
                        if (petBtn) {
                            appendLog("🎯 找到寵物派遣圖標，位置: (" + petBtn.x + ", " + petBtn.y + ")，開始進行 OCR 判定...");

                            var clipQty = null;
                            var clipVit = null;
                            var textQty = "";
                            var textVit = "";
                            try {
                                // 1. 裁剪派遣數量 (dx=20, dy=180, w=32, h=20) 與 活力值 (dx=68, dy=178, w=52, h=20)
                                clipQty = images.clip(screen, petBtn.x + 20, petBtn.y + 180, 32, 20);
                                clipVit = images.clip(screen, petBtn.x + 68, petBtn.y + 178, 52, 20);

                                // 儲存截圖以便 debug (存在 ROR_JS 根目錄下)
                                try {
                                    var qtyPath = files.join(rootDir, "debug_pet_qty.png");
                                    var vitPath = files.join(rootDir, "debug_pet_vit.png");
                                    var screenPath = files.join(rootDir, "debug_pet_screen.png");
                                    images.save(clipQty, qtyPath);
                                    images.save(clipVit, vitPath);
                                    images.save(screen, screenPath);
                                    appendLog("💾 [DEBUG] 截圖已保存，方便後續檢驗。");
                                } catch (err) {
                                    appendLog("⚠️ 保存 debug 截圖失敗: " + err.message);
                                }

                                // 2. OCR 識別
                                textQty = CommonUtils.recognizeText(clipQty);
                                textVit = CommonUtils.recognizeText(clipVit);
                                
                                // 補丁：修正 OCR 容易將字母誤判為數字的問題
                                textQty = textQty.replace(/[vV]/g, "1/").replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                                textVit = textVit.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                            } finally {
                                if (clipQty) clipQty.recycle();
                                if (clipVit) clipVit.recycle();
                            }

                            appendLog("🔍 [OCR] 派遣數量識別: '" + textQty + "' | 活力值識別: '" + textVit + "'");

                            // 解析派遣數量
                            var qtyMatch = textQty.match(/\d+/g);
                            var currentQty = -1;
                            var maxQty = -1;
                            if (qtyMatch && qtyMatch.length >= 2) {
                                currentQty = parseInt(qtyMatch[0]);
                                maxQty = parseInt(qtyMatch[1]);
                            } else if (qtyMatch && qtyMatch.length == 1) {
                                var digits = qtyMatch[0];
                                if (digits.length >= 2) {
                                    currentQty = parseInt(digits.charAt(0));
                                    maxQty = parseInt(digits.charAt(1));
                                } else {
                                    currentQty = parseInt(digits);
                                }
                            }

                            // 防呆機制：檢查數值是否合理，若異常則不上傳
                            var isDataValid = true;
                            if (maxQty < 3 || maxQty > 5 || currentQty < 0 || currentQty > maxQty) {
                                isDataValid = false;
                                appendLog("⚠️ [防呆] 派遣數量解析異常 (" + currentQty + "/" + maxQty + ")，取消本次雲端同步。");
                                // 為了不影響後續本機腳本執行，給予預設安全值
                                if (maxQty < 3) maxQty = 3;
                                if (maxQty > 5) maxQty = 5;
                                if (currentQty < 0) currentQty = 0;
                                if (currentQty > maxQty) currentQty = maxQty;
                            }

                            // 解析活力值
                            var vitMatch = textVit.match(/\d+/);
                            var vitalityVal = vitMatch ? parseInt(vitMatch[0]) : -1;

                            appendLog("📊 [解析] 當前派遣中數量: " + currentQty + " / 上限: " + maxQty + "，當前活力值: " + vitalityVal);

                            // --- 回傳資料至 Supabase ---
                            var progressTemp = storage.get("ProgressTemp", null);
                            if (!progressTemp || progressTemp.charIndex === null || progressTemp.charIndex === undefined) {
                                appendLog("ℹ️ 單角色模式，略過資料回傳");
                            } else if (!isDataValid) {
                                // 因資料異常，略過上傳，避免污染資料庫
                            } else {
                                var authCode = storage.get("Auth_Code", "");
                                if (!authCode) {
                                    appendLog("ℹ️ 未設定授權碼，略過資料回傳");
                                } else {
                                    var SERVER_NAMES = [
                                        "金玉滿堂", "傾城之戰", "皇后大道", "普隆德拉", "雲之彼端", "世界之樹",
                                        "群星之海", "初心相擁", "星夢奇緣", "諸神詠嘆", "重生之境", "南門之約"
                                    ];
                                    var sId = progressTemp.serverId; 
                                    var serverName = SERVER_NAMES[sId - 1] || "未知伺服器";
                                    var gameAccount = progressTemp.account || "未知帳號";
                                    var charSlot = progressTemp.charIndex;
                        
                                    var SupabaseAPI = require("../Utils/SupabaseAPI.js");
                                    
                                    threads.start(function() {
                                        try {
                                            var isSuccess = SupabaseAPI.updateCharacterStatus(authCode, gameAccount, serverName, charSlot, currentQty, maxQty, vitalityVal);
                                            if (isSuccess) {
                                                appendLog("✅ 寵物派遣與活力資料已即時同步至雲端！");
                                            } else {
                                                appendLog("⚠️ 寵物派遣資料雲端同步失敗，請檢查網路或日誌。");
                                            }
                                        } catch (errInner) {
                                            appendLog("⚠️ 執行緒內上傳發生例外: " + errInner);
                                        }
                                    });
                                }
                            }

                            // 3. 判定邏輯 
                            // 當派遣中數量等於 0，表示沒有任何任務在進行，也沒有任務可以再次派遣/委派，因此直接跳過
                            if (currentQty === 0) {
                                appendLog("🛑 [自動判定] 目前派遣中數量為 0，進入後無任何可領取或再次委派的任務，自動跳過本輪寵物派遣。");
                                CommonUtils.returnToMainScreen();
                                if (screen) screen.recycle();
                                return;
                            }

                            // 當前活力值低於使用者設定值 (預設 7500) 則不執行任務
                            var minVitality = storage.get("Pet_Min_Vitality", 7500);
                            if (vitalityVal !== -1 && vitalityVal <= minVitality) {
                                appendLog("🛑 [自動判定] 當前活力值 (" + vitalityVal + ") 未高於設定門檻 (" + minVitality + ")，自動跳過本輪寵物派遣。");
                                CommonUtils.returnToMainScreen();
                                if (screen) screen.recycle();
                                return;
                            }

                            // 通過判定，執行點擊
                            CommonUtils.offsetClick(petBtn.centerX, petBtn.centerY, "寵物派遣按鈕"); sleep(1500);
                            CommonUtils.compatClick(815, 205, "開啟派遣列表"); sleep(1500);
                            SCRIPT_STATE = "CHECK_REWARD"; retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount > 6) { SCRIPT_STATE = "CLOSE_AND_RETURN"; retryCount = 0; }
                        }
                        break;

                    case "CHECK_REWARD":
                        if (loopCount >= MAX_DISPATCH_TIMES) { SCRIPT_STATE = "CLOSE_AND_RETURN"; break; }
                        var rewardBtn = CommonUtils.findImagePos(screen, "PE_Btn_Get_Reward.png", 0.85);
                        if (rewardBtn) {
                            CommonUtils.offsetClick(rewardBtn.centerX, rewardBtn.centerY, "領取獎勵"); sleep(2000);
                            SCRIPT_STATE = "DISPATCH_AGAIN"; retryCount = 0;
                        } else {
                            SCRIPT_STATE = "CLOSE_AND_RETURN";
                        }
                        break;

                    case "DISPATCH_AGAIN":
                        if (CommonUtils.isImageVisible(screen, "PE_Btn_Again.png", 0.85)) {
                            CommonUtils.compatClick(256, 1380, "再次委派"); sleep(1500);
                            back(); sleep(200);
                            CommonUtils.multiClick(875, 1575, 3, 200, "關閉獎勵框"); sleep(300);
                            SCRIPT_STATE = "SELECT_TIME"; retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount > 6) { SCRIPT_STATE = "CHECK_REWARD"; retryCount = 0; }
                        }
                        break;

                    case "SELECT_TIME":
                        CommonUtils.compatSwipe(200, 610, 750, 610, SWIPE_SPEED); sleep(1000);
                        CommonUtils.compatSwipe(200, 610, 750, 610, SWIPE_SPEED); sleep(1000);
                        CommonUtils.compatClick(350, 620, "選中30分鐘"); sleep(1000);
                        var freshScreen = CommonUtils.getResizedScreen();
                        if (CommonUtils.isImageVisible(freshScreen, "PE_Time_Selected_30.png", 0.85)) {
                            CommonUtils.compatClick(645, 1175, "點擊確定"); sleep(2000);
                            loopCount++; SCRIPT_STATE = "CHECK_REWARD";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 3) {
                                appendLog("⚠️ [CHECKCASE] 選擇30分鐘失敗達3次，可能連線異常誤開面板，嘗試關閉並重新確認...");
                                CommonUtils.multiClick(875, 1575, 3, 200, "點擊右下角關閉異常面板"); sleep(800);
                                retryCount = 0;
                                SCRIPT_STATE = "CHECK_REWARD";
                            }
                        }
                        if (freshScreen) freshScreen.recycle();
                        break;

                    case "CLOSE_AND_RETURN":
                        CommonUtils.compatClick(840, 290, "關閉列表"); sleep(1500);
                        CommonUtils.returnToMainScreen();
                        appendLog("🎉 寵物派遣執行完畢，共 " + loopCount + " 次");
                        if (screen) screen.recycle();
                        return; // 結束模組任務
                }
                if (screen) screen.recycle();
                sleep(1000);
            }
        } catch (e) {
            appendLog("❌ 寵物派遣模組發生異常: " + e.message, true);
        }
    }
};
