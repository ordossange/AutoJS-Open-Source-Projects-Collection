module.exports = {
    run: function (context) {
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var Common = require("../Utils/CommonUtils.js");
        Common.init(context);
        Common.CheckCase = false;

        var TARGET_CHAR_INDEX = storage.get("CurrentCharIndex", 1);
        var TARGET_SERVER_ID = storage.get("CurrentServerId", 1);

        // 用變數控制是否使用新版角色選擇 UI 座標
        var useNewCharSelectionUI = false;

        function scanCharacterInfo(Common, screen, charIndex) {
            var charRegions;
            
            if (useNewCharSelectionUI) {
                charRegions = {
                    1: {
                        name: { x: 96, y: 743, w: 80, h: 15 },
                        profession: { x: 111, y: 761, w: 49, h: 12 },
                        level: { x: 110, y: 772, w: 47, h: 10 }
                    },
                    2: {
                        name: { x: 212, y: 741, w: 80, h: 19 },
                        profession: { x: 225, y: 761, w: 55, h: 12 },
                        level: { x: 231, y: 772, w: 47, h: 11}
                    },
                    3: {
                        name: { x: 332, y: 743, w: 79, h: 16 },
                        profession: { x: 340, y: 761, w: 61, h: 12 },
                        level: { x: 347, y: 772, w: 51, h: 11 }
                    }
                };
            } else {
                charRegions = {
                    1: {
                        name: { x: 28, y: 724, w: 110, h: 20 },
                        profession: { x: 30, y: 751, w: 103, h: 13 },
                        level: { x: 54, y: 770, w: 60, h: 8 }
                    },
                    2: {
                        name: { x: 196, y: 724, w: 110, h: 20 },
                        profession: { x: 196, y: 751, w: 110, h: 13 },
                        level: { x: 220, y: 770, w: 60, h: 8}
                    },
                    3: {
                        name: { x: 370, y: 724, w: 105, h: 20 },
                        profession: { x: 373, y: 751, w: 104, h: 13 },
                        level: { x: 388, y: 770, w: 63, h: 8 }
                    }
                };
            }
            
            var targetRegions = charRegions[charIndex];
            if (!targetRegions) return null;

            var result = { name: "未知", profession: "未知", level: 1 };

            function doOCR(r, typeName) {
                var padding = 4;
                var safeX = Math.max(0, r.x - padding);
                var safeY = Math.max(0, r.y - padding);
                var safeW = Math.min(screen.getWidth() - safeX, r.w + padding * 2);
                var safeH = Math.min(screen.getHeight() - safeY, r.h + padding * 2);

                var clipImg = null;
                var clipGray = null;
                var clipScale = null;
                var binImg = null;
                var rawText = null;
                var binText = null;
                try {
                    clipImg = images.clip(screen, safeX, safeY, safeW, safeH);
                    clipGray = images.grayscale(clipImg);
                    
                    var scaleFactor = (typeName === "level") ? 4 : 2;
                    clipScale = images.scale(clipGray, scaleFactor, scaleFactor);
                    
                    var thresholdValue = (typeName === "level") ? 160 : 150;
                    binImg = images.threshold(clipScale, thresholdValue, 255, "BINARY");

                    try {
                        if (typeof ocr !== "undefined" && ocr.detect) {
                            var res = ocr.detect(clipScale);
                            if (res) {
                                if (typeof res === "string") rawText = res;
                                else if (Array.isArray(res)) rawText = res.map(function(item) { return item.text || item.label || item.words || ""; }).join("");
                                else if (res.toArray) rawText = res.toArray().map(function(item) { return item.text || String(item); }).join("");
                            }
                            
                            var resBin = ocr.detect(binImg);
                            if (resBin) {
                                if (typeof resBin === "string") binText = resBin;
                                else if (Array.isArray(resBin)) binText = resBin.map(function(item) { return item.text || item.label || item.words || ""; }).join("");
                                else if (resBin.toArray) binText = resBin.toArray().map(function(item) { return item.text || String(item); }).join("");
                            }
                        }
                    } catch (e) {
                    }

                    // 如果 Paddle 失敗或回傳空白，自動降級去尋找 MLKit
                    var fallbackFn = Common.getOcrEngine();
                    if (!rawText || rawText.trim() === "") {
                        try { rawText = fallbackFn(clipScale); } catch (e) {}
                    }
                    if (!binText || binText.trim() === "") {
                        try { binText = fallbackFn(binImg); } catch (e) {}
                    }
                } finally {
                    if (clipImg) clipImg.recycle(); 
                    if (clipGray) clipGray.recycle(); 
                    if (clipScale) clipScale.recycle(); 
                    if (binImg) binImg.recycle();
                }

                // 針對 level 優先取長度較長的（有時候 rawText 漏字，binText 正常）
                if (typeName === "level") {
                    var rawLv = (rawText || "").replace(/[^a-zA-Z0-9]/g, "");
                    var binLv = (binText || "").replace(/[^a-zA-Z0-9]/g, "");
                    if (binLv.length > rawLv.length) {
                        return (binText || "").trim();
                    } else if (rawLv.length > binLv.length) {
                        return (rawText || "").trim();
                    }
                } else {
                    // 名稱與職業：中文字體經過二值化容易破碎，優先使用原始灰階放大結果
                    if (rawText && rawText.trim().length > 0) {
                        return rawText.trim();
                    }
                }

                return (rawText || binText || "").trim();
            }

            var nameText = doOCR(targetRegions.name, "name");
            var profText = doOCR(targetRegions.profession, "prof");
            var levelText = doOCR(targetRegions.level, "level");

            // 移除 OCR 可能將邊緣誤判為 '|' 的情況
            if (nameText) nameText = nameText.replace(/\|/g, "").trim();
            if (profText) profText = profText.replace(/\|/g, "").trim();

            function getClosestProfession(text) {
                if (!text || text.length === 0) return "未知";
                var profs = [
                    "劍士", "騎士", "騎士領主", "符文騎士", "剑士", "骑士", "骑士领主", "符文骑士",
                    "服事", "牧師", "神官", "大主教", "牧师",
                    "魔法師", "巫師", "超魔導士", "大法師", "魔法师", "巫师", "超魔导士", "大法师",
                    "盜賊", "刺客", "十字刺客", "十字切割者", "盗贼",
                    "弓箭手", "獵人", "神射手", "遊俠", "猎人", "游侠",
                    "商人", "鐵匠", "神工匠", "機匠", "铁匠", "机匠"
                ];
                var stdMap = {
                    "剑士": "劍士", "骑士": "騎士", "骑士领主": "騎士領主", "符文骑士": "符文騎士",
                    "牧师": "牧師", "魔法师": "魔法師", "巫师": "巫師", "超魔导士": "超魔導士", "大法师": "大法師",
                    "盗贼": "盜賊", "猎人": "獵人", "游侠": "遊俠", "铁匠": "鐵匠", "机匠": "機匠"
                };

                var bestMatch = "未知";
                var maxScore = 0;

                for (var i = 0; i < profs.length; i++) {
                    var p = profs[i];
                    var score = 0;
                    // 單一字元比對
                    for (var j = 0; j < text.length; j++) {
                        if (p.indexOf(text[j]) !== -1) score++;
                    }
                    // 連續子字串加權
                    for (var len = 2; len <= text.length; len++) {
                        for (var st = 0; st <= text.length - len; st++) {
                            var sub = text.substr(st, len);
                            if (p.indexOf(sub) !== -1) score += 2;
                        }
                    }

                    if (score > maxScore) {
                        maxScore = score;
                        bestMatch = p;
                    } else if (score > 0 && score === maxScore) {
                        // 同分時，選擇字串長度最接近的
                        if (Math.abs(p.length - text.length) < Math.abs(bestMatch.length - text.length)) {
                            bestMatch = p;
                        }
                    }
                }
                
                if (maxScore > 0) {
                    return stdMap[bestMatch] || bestMatch;
                }
                return "未知";
            }

            if (nameText) result.name = nameText;
            if (profText) {
                var correctedProf = getClosestProfession(profText);
                result.profession = correctedProf;
            }
            
            if (levelText) {
                var rawLv = levelText.replace(/[^a-zA-Z0-9]/g, "").replace(/^[LV]+/i, "");
                rawLv = rawLv.replace(/[sS]/g, "5").replace(/[iIlL]/g, "1").replace(/[oO]/g, "0").replace(/[qQ]/g, "9");
                var parsedLv = parseInt(rawLv, 10);
                if (!isNaN(parsedLv) && parsedLv > 0) result.level = parsedLv;
            }

            return result;
        }

        var SERVER_MAP = {
            1: { name: "金玉滿堂", page: 1, x: 650, y: 300 },
            2: { name: "傾城之戰", page: 1, x: 650, y: 440 },
            3: { name: "皇后大道", page: 1, x: 650, y: 580 },
            4: { name: "普隆德拉", page: 1, x: 650, y: 720 },
            5: { name: "雲之彼端", page: 1, x: 650, y: 860 },
            6: { name: "世界之樹", page: 1, x: 650, y: 1000 },
            7: { name: "群星之海", page: 1, x: 650, y: 1140 },
            8: { name: "初心相擁", page: 2, x: 650, y: 600 },
            9: { name: "星夢奇緣", page: 2, x: 650, y: 740 },
            10: { name: "諸神詠嘆", page: 2, x: 650, y: 880 },
            11: { name: "重生之境", page: 2, x: 650, y: 1010 },
            12: { name: "南門之約", page: 2, x: 650, y: 1150 }
        };

        var SCRIPT_STATE = "CLOSE_NOTICE";
        var loginWaitTime = 0;
        var retryCount = 0;
        var checkCaseFailCount = 0;
        var globalRestartCount = 0; // 👈 全域重啟計數器，避免斷網時無限重啟
        var loadingChecked = false;
        var loadingWaitTime = 0;

        appendLog("🔄 換角模組啟動: 伺服器 " + TARGET_SERVER_ID + ", 角色 " + TARGET_CHAR_INDEX);

        while (true) {
            if (context.checkPause) context.checkPause(); // 👈 暫停檢查
            var screen = Common.getResizedScreen();
            if (!screen) { sleep(400); continue; }

            // === 狀態監測 (Common.CheckCase) ===
            if (Common.CheckCase) {
                appendLog("🔍 [CheckCase] 偵測次數過多，重新確認當前位置...");
                var fallbackState = Common.Case_Check(screen, {
                    "CLOSE_NOTICE": [
                        { name: "Notice_Btn_Close.png", threshold: 0.9, region: [125, 780, 275, 120] },
                        { name: "Notice_Btn_Close2.png", threshold: 0.9, region: [125, 780, 275, 120] },
                        "Btn_Click_To_Play.png",
                        "Btn_Hotfix_Confirm.png"
                    ],
                    "SELECT_CHAR": ["Char_Btn_Delete.png"],
                    "WAIT_REWARD_AND_AD": ["Btn_Login_Bug_Task.png", "Hunt_Btn_Reward.png"],
                    "FINISH": ["Main_Screen.png"]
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
                        globalRestartCount++;
                        if (globalRestartCount >= 3) {
                            appendLog("🚨 [CheckCase] 全域重啟次數已達上限，判定換角模組失敗！", true);
                            if (screen) screen.recycle();
                            return false;
                        }
                        appendLog("🚨 [CheckCase] 連續失敗達上限，啟動遊戲重啟機制...");
                        var RO_Restarter = require("./RO_Restarter.js");
                        RO_Restarter.run();
                        SCRIPT_STATE = "CLOSE_NOTICE";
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
                case "CLOSE_NOTICE":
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
                        SCRIPT_STATE = "CLOSE_NOTICE";
                        break;
                    }

                    // 1. 優先檢測是否有公告
                    var noticePos = Common.findImagePos(screen, "Notice_Btn_Close.png", 0.8, [125, 780, 275, 120]) ||
                                    Common.findImagePos(screen, "Notice_Btn_Close2.png", 0.8, [125, 780, 275, 120]);
                    if (noticePos) {
                        appendLog("✅ 檢測到公告畫面，點擊[關閉公告]");
                        Common.compatClick(550, 1475, "關閉遊戲公告");
                        sleep(1000);
                    }

                    // 2. 💡 核心驗證：檢查是否已到達「點擊開始遊戲」的登入畫面
                    var playPos = Common.findImagePos(screen, "Btn_Click_To_Play.png", 0.8);
                    if (playPos) {
                        appendLog("✅ 偵測到[點擊開始遊戲]按鈕，進入伺服器選擇流程");
                        SCRIPT_STATE = "SELECT_SERVER";
                        retryCount = 0;
                    } else {
                        retryCount++;
                        appendLog("⏳ 等待登入畫面中 (第 " + retryCount + " 次嘗試)...");
                        if (retryCount >= 3) {
                            appendLog("🚨 等待時間過長，觸發 CheckCase");
                            Common.CheckCase = true;
                        }
                        sleep(1000);
                    }
                    break;

                case "SELECT_SERVER":
                    if (Common.isImageVisible(screen, "Server_List_Title.png", 0.85, [170, 20, 150, 120])) {
                        appendLog("✅ 偵測到伺服器選擇面板");
                        Common.compatClick(200, 520, "HMT服列表"); sleep(1000);
                        var sInfo = SERVER_MAP[TARGET_SERVER_ID];
                        if (sInfo) {
                            if (sInfo.page === 2) {
                                Common.compatSwipe(650, 1120, 650, 280, 800); sleep(1500);
                            }
                            Common.compatClick(sInfo.x, sInfo.y, "選擇 Server: " + sInfo.name); sleep(1000);
                        }
                        Common.compatClick(452, 1402, "點擊確定"); sleep(1500);
                        SCRIPT_STATE = "SELECT_CHAR";
                        retryCount = 0;
                    } else {
                        // 若沒看到面板，嘗試點擊「伺服器選單鈕」
                        if (retryCount === 0 || retryCount % 3 === 0) {
                            Common.compatClick(452, 1140, "點擊伺服器選單鈕"); 
                            sleep(1500);
                        }
                        retryCount++;
                        appendLog("⏳ 等待伺服器選擇面板展開中 (第 " + retryCount + " 次嘗試)...");
                        if (retryCount >= 3) {
                            appendLog("🚨 伺服器選擇面板遲遲未展開，觸發 CheckCase");
                            Common.CheckCase = true;
                        }
                        sleep(1000);
                    }
                    break;

                case "SELECT_CHAR":
                    if (Common.isImageVisible(screen, "Char_Btn_Delete.png", 0.85, [420, 800, 80, 80])) {
                        appendLog("✅ 偵測到角色選擇介面 (刪除鈕)");

                        // 掃描並儲存即將登入的角色資訊 (給後續 Supabase 回傳使用)
                        appendLog("🔍 正在掃描並記錄即將登入的角色資訊...");
                        var charInfo = scanCharacterInfo(Common, screen, TARGET_CHAR_INDEX);
                        if (charInfo) {
                            var uName = (charInfo.name && charInfo.name !== "未知" && charInfo.name.trim() !== "") ? charInfo.name : null;
                            var uProf = (charInfo.profession && charInfo.profession !== "未知") ? charInfo.profession : null;
                            var uLevel = charInfo.level;
                            
                            // 只要有任一項有效資訊，即進行紀錄與上傳
                            var isValidScan = uName || uProf || (uLevel !== null && uLevel > 0);
                            
                            if (isValidScan) {
                                appendLog("✅ 辨識成功: " + (uName || "未知") + " (" + (uProf || "未知") + " / LV." + uLevel + ")");
                                if (uName) storage.put("Char_" + TARGET_CHAR_INDEX + "_Name", uName);
                                if (uProf) storage.put("Char_" + TARGET_CHAR_INDEX + "_Profession", uProf);
                                if (uLevel) storage.put("Char_" + TARGET_CHAR_INDEX + "_Level", uLevel);

                                // 立即上傳名稱、職業與等級
                                try {
                                    var SupabaseAPI = require("../Utils/SupabaseAPI.js");
                                    var authCode = storage.get("Auth_Code", "");
                                    var gameAccount = storage.get("TargetAccount", "未知帳號");
                                    
                                    var SERVER_NAMES = [
                                        "金玉滿堂", "傾城之戰", "皇后大道", "普隆德拉", "雲之彼端", "世界之樹",
                                        "群星之海", "初心相擁", "星夢奇緣", "諸神詠嘆", "重生之境", "南門之約"
                                    ];
                                    var sId = storage.get("CurrentServerId", 1);
                                    var serverName = SERVER_NAMES[sId - 1] || "未知伺服器";

                                    if (authCode && gameAccount !== "未知帳號") {
                                        threads.start(function() {
                                            try {
                                                // 傳入 null 的欄位將會被 API 略過更新
                                                var isSuccess = SupabaseAPI.updateCharacterInfo(authCode, gameAccount, serverName, TARGET_CHAR_INDEX, uName, uProf, uLevel);
                                                if (isSuccess) {
                                                    appendLog("✅ 角色基本資訊已即時同步至雲端！");
                                                } else {
                                                    appendLog("⚠️ 角色基本資訊雲端同步失敗。");
                                                }
                                            } catch (errInner) {
                                                appendLog("⚠️ 執行緒內上傳發生例外: " + errInner);
                                            }
                                        });
                                    } else {
                                        appendLog("⚠️ 上傳跳過 (AuthCode: " + !!authCode + ", 帳號: " + gameAccount + ")");
                                    }
                                } catch (e) {
                                    appendLog("⚠️ 立即上傳角色資訊外層例外: " + e);
                                    console.error("立即上傳角色資訊失敗: " + e);
                                }
                            } else {
                                appendLog("⚠️ 辨識失敗或全為未知，略過儲存與上傳。");
                            }
                        }

                        if (useNewCharSelectionUI) {
                            if (TARGET_CHAR_INDEX === 1) Common.compatClick(240, 1250, "角色 1");
                            if (TARGET_CHAR_INDEX === 2) Common.compatClick(450, 1250, "角色 2");
                            if (TARGET_CHAR_INDEX === 3) Common.compatClick(660, 1250, "角色 3");
                        } else {
                            if (TARGET_CHAR_INDEX === 1) Common.compatClick(150, 1250, "角色 1");
                            if (TARGET_CHAR_INDEX === 2) Common.compatClick(450, 1250, "角色 2");
                            if (TARGET_CHAR_INDEX === 3) Common.compatClick(750, 1250, "角色 3");
                        }
                        sleep(500);
                        Common.compatClick(450, 1500, "進入遊戲");

                        // 3000ms 後驗證是否成功離開面板
                        sleep(3000);
                        var checkScreen = Common.getResizedScreen();
                        if (checkScreen) {
                            if (!Common.isImageVisible(checkScreen, "Char_Btn_Delete.png", 0.85, [420, 800, 80, 80])) {
                                appendLog("✅ 成功離開角色選擇面板");
                                SCRIPT_STATE = "WAIT_LOADING";
                                loadingChecked = false;
                                loadingWaitTime = 0;
                                loginWaitTime = 0;
                                retryCount = 0;
                            } else {
                                retryCount++;
                                appendLog("⚠️ 仍在角色選擇面板，可能進入遊戲點擊未生效 (第 " + retryCount + " 次嘗試)");
                                if (retryCount >= 3) {
                                    appendLog("🚨 進入遊戲多次失敗，可能被彈窗阻擋，啟動 CheckCase");
                                    Common.CheckCase = true;
                                }
                            }
                            checkScreen.recycle();
                        }
                    } else {
                        retryCount++;
                        appendLog("⏳ 等待角色選擇介面中 (第 " + retryCount + " 次嘗試)...");
                        if (retryCount >= 3) {
                            appendLog("🚨 角色選擇介面超時，啟動 CheckCase");
                            Common.CheckCase = true;
                        }
                        sleep(1000);
                    }
                    break;

                case "WAIT_LOADING":
                    loadingWaitTime++;
                    var loading = Common.isLoading(screen);
                    if (!loadingChecked) {
                        // 階段 A：確認進入讀取畫面
                        if (loading) {
                            appendLog("⏳ 偵測到進入讀取畫面，等待載入中...");
                            loadingChecked = true;
                            loadingWaitTime = 0; // 進入後重置計數器，改為等待離開
                        } else {
                            appendLog("⏳ 等待進入讀取畫面中 (第 " + loadingWaitTime + " 秒)...");
                            // 安全防呆：如果等待 5 秒都沒進入讀取畫面，可能加載過快已直接進遊戲，直接往下走
                            if (loadingWaitTime >= 5) {
                                appendLog("⚠️ 未偵測到讀取畫面 (可能加載過快已直接跳過)，開始執行 5 秒穩定延遲");
                                sleep(5000);
                                SCRIPT_STATE = "WAIT_REWARD_AND_AD";
                                loginWaitTime = 0;
                            }
                        }
                    } else {
                        // 階段 B：等待離開讀取畫面
                        if (!loading) {
                            appendLog("✅ 已離開讀取畫面，開始執行 5 秒穩定延遲...");
                            sleep(5000);
                            SCRIPT_STATE = "WAIT_REWARD_AND_AD";
                            loginWaitTime = 0;
                        } else {
                            appendLog("⏳ 仍在讀取中，持續等待...");
                            // 安全防呆：讀取時間如果超過 30 秒，可能卡死，強制繼續
                            if (loadingWaitTime >= 30) {
                                appendLog("⚠️ 讀取超時 (30秒)，強制進行後續流程");
                                sleep(5000);
                                SCRIPT_STATE = "WAIT_REWARD_AND_AD";
                                loginWaitTime = 0;
                            }
                        }
                    }
                    break;

                case "WAIT_REWARD_AND_AD":
                    loginWaitTime++;
                    // 使用標準化函數關閉可能出現的廣告
                    Common.closeGenericAds(screen);
                    var loginBugPos = Common.findImagePos(screen, "Btn_Login_Bug_Task.png", 0.8);
                    if (loginBugPos) {
                        Common.compatClick(450, 1470, "關閉意外任務彈窗"); sleep(500);
                    }
                    var rewardPos = Common.findImagePos(screen, "Hunt_Btn_Reward.png", 0.8);
                    if (rewardPos) {
                        Common.compatClick(450, 1400, "領取探索獎勵"); sleep(2000);
                        SCRIPT_STATE = "FINISH";
                    }
                    if (loginWaitTime > 15) {
                        appendLog("⏳ 領取探索按鈕超時 (15秒)，切換至完成狀態");
                        SCRIPT_STATE = "FINISH";
                    }
                    break;

                case "FINISH":
                    // 結束前進行廣告檢查，若關閉了廣告則重新擷取畫面
                    if (Common.closeGenericAds(screen)) {
                        sleep(500);
                        if (screen) screen.recycle();
                        screen = Common.getResizedScreen();
                    }
                    Common.autoResurrect(screen);

                    var loginBugPos = Common.findImagePos(screen, "Btn_Login_Bug_Task.png", 0.8);
                    if (loginBugPos) {
                        Common.compatClick(450, 1470, "關閉意外的主線任務彈窗"); sleep(500);
                        if (screen) screen.recycle();
                        screen = Common.getResizedScreen();
                        Common.autoResurrect(screen);
                    }
                    if (Common.returnToMainScreen()) {
                        appendLog("🎉 換角模組成功完成！");
                        if (screen) screen.recycle();
                        return true; // 結束模組任務，成功返回 true
                    } else {
                        globalRestartCount++;
                        if (globalRestartCount >= 3) {
                            appendLog("🚨 換角後無法確認返回主畫面，且重啟次數已達上限，判定換角任務失敗！", true);
                            if (screen) screen.recycle();
                            return false; // 結束模組任務，失敗返回 false
                        }
                        appendLog("🚨 換角後無法確認返回主畫面，嘗試重啟遊戲並重新登入...", true);
                        var RO_Restarter = require("./RO_Restarter.js");
                        RO_Restarter.run();
                        SCRIPT_STATE = "CLOSE_NOTICE";
                        Common.CheckCase = false;
                        retryCount = 0;
                        loginWaitTime = 0;
                        checkCaseFailCount = 0;
                        sleep(15000);
                    }
            }
            if (screen) screen.recycle();
            sleep(1000);
        }
    }
};
