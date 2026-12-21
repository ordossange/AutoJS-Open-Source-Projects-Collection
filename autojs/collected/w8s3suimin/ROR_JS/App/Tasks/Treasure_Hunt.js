/**
 * ==========================================
 * 📋 ROR_JS 尋寶任務模組 (Treasure_Hunt.js)
 * ==========================================
 * 
 * 💡 完美遵循專案開發與設計規範：
 * 1. 模組化架構與環境初始化 (`CommonUtils.init`)
 * 2. 資源管理（及時 `.recycle()` 釋放截圖，防止 OOM）
 * 3. 秒級暫停攔截 (`checkPause`)
 * 4. 900x1600 設計座標適應 (`compatClick` / `offsetClick`)
 * 5. 日誌展示與警報分流 (`appendLog`)
 * 
 * 🛠️ 整合使用者提供的四大階段與精確特徵參數：
 * 1. 跳轉定位：自動打開玩法選單，選取尋寶任務分頁，向下滑動 3 次，點擊對應等級前往。
 *    若已在目標地圖則檢測道具提示；若在巡路則等待過圖後短滑動停止自動巡路。
 * 2. 道具使用：檢測羅盤與六分儀彈窗並點擊使用；600ms內連判2次秘境彈窗，快速單人進入。
 * 3. 秘境清怪：高強度自動戰鬥狀態確認與開啟；繞圓圈競技場尋敵移動演算法。
 * 4. 退出結算：辨識退出彈窗，自動調用 ExitInstance 退出並進行循環。
 */

module.exports = {
    run: function (context) {
        // --- 1. 上下文與工具載入 ---
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        var CommonUtils = require("../Utils/CommonUtils.js");
        CommonUtils.init(context);

        // --- 2. 任務設定讀取 ---
        var MAX_LIMIT = storage.get("Treasure_Hunt_MaxLimit", 5); // 執行上限次數 (0為不限制)
        var RETURN_KAFRA_DONE = storage.get("Treasure_Hunt_ReturnKafra", false); // 結束是否回城
        var TARGET_LEVEL_IDX = storage.get("Treasure_Hunt_Level", 8); // 預設為 Level 9 (索引 8)
        var targetLevel = TARGET_LEVEL_IDX + 1; // 轉為 1~9 等級

        appendLog("🎯 [尋寶任務] 目標等級: Level " + targetLevel);
        appendLog("🎯 [尋寶任務] 執行上限次數: " + (MAX_LIMIT > 0 ? MAX_LIMIT + " 次" : "不限制"));

        // --- 2.5. 虛擬搖桿與手勢配置 (Scheme 3 專用) ---
        var JOYSTICK_CENTER_X = 450;      // 🎯 搖桿中心點設計 X 座標 (900x1600 基準)
        var JOYSTICK_CENTER_Y = 800;      // 🎯 搖桿中心點設計 Y 座標 (900x1600 基準)
        var JOYSTICK_RADIUS = 150;        // 🎯 搖桿拖曳滑動半徑 (單位: 像素)
        var PATROL_RADIUS_MINIMAP = 22.0; // 🎯 無怪巡邏時在小地圖上的繞圓半徑 (22px 不撞邊界, 31px 撞邊界)
        var ATTACK_RADIUS = 9.0;         // 🎯 原地打怪攻擊半徑 (單位: 小地圖像素)

        // 🧠 小地圖物理校準與坐騎速度自適應係數 (ms/px)
        // 💡 預設自動讀取本地設定 Is_Mounted (預設為 true/有坐騎)，並支援 Movement_ms_per_px 深度自訂覆寫
        var IS_MOUNTED = storage.get("Is_Mounted", true); 
        var DEFAULT_COEFF = IS_MOUNTED ? 76.7 : 138.7; 
        var MS_PER_PX = storage.get("Movement_ms_per_px", DEFAULT_COEFF);

        function getRealPoint(x, y) {
            return CommonUtils.getRealPoint(x, y);
        }

        // 🧠 方案三 (Scheme 3) 搖桿觸控系統 (單次多點連續手勢 - 100ms快速滑動並長按鎖定)
        function moveJoystick(targetX, targetY, duration) {
            var start = getRealPoint(JOYSTICK_CENTER_X, JOYSTICK_CENTER_Y);
            var end = getRealPoint(targetX, targetY);
            
            if (isNaN(start.x) || isNaN(start.y) || isNaN(end.x) || isNaN(end.y)) {
                appendLog("🚨 [防崩潰] 座標包含 NaN，略過此輪搖桿移動。");
                return;
            }
            
            var points = [];
            points.push([start.x, start.y]); // 起點：搖桿中心
            
            var swipeTime = 100; // 🎯 人類操作極速滑動到邊緣時間為 100ms
            if (duration <= swipeTime) {
                // 如果總時長小於等於快速滑動時間，直接滑到終點即可
                points.push([end.x, end.y]);
                gesture.apply(null, [duration].concat(points));
            } else {
                var dx = end.x - start.x;
                var dy = end.y - start.y;
                var D = Math.sqrt(dx * dx + dy * dy);
                if (D < 1.0) {
                    // 距離極小，直接在終點長按
                    points.push([end.x, end.y]);
                    gesture.apply(null, [duration].concat(points));
                    return;
                }
                
                // 💡 物理原理：Android 的 accessibility 手勢是以恆定速度走完 Path 總長度 L。
                // 為了讓手指在起初的 swipeTime (100ms) 內精確移過距離 D 抵達搖桿邊緣，
                // 我們需要滿足速度 v = D / swipeTime。
                // 故整個 duration 的總路徑長度必須為 L = v * duration = D * (duration / swipeTime)。
                // 這代表我們必須在終點額外耗費長度 L_hold = L - D = D * (duration / swipeTime - 1)。
                // 為了避免搖桿偏擺，我們沿著搖桿前進的徑向向量 (ux, uy) 朝外進行來回微幅擺動 (wiggle) 來消耗 L_hold。
                var L_hold = D * (duration / swipeTime - 1);
                var ux = dx / D;
                var uy = dy / D;
                
                points.push([end.x, end.y]); // 第二點：滑動終點 (恰好耗時 100ms 抵達)
                
                var wiggleSize = 2.0; // 預設微幅擺動大小為 2.0 像素
                var steps = Math.floor(L_hold / wiggleSize);
                var remainder = L_hold - steps * wiggleSize;
                
                // 限制最大步數，防止點數過多導致無障礙引擎延遲
                var maxSteps = 200;
                if (steps > maxSteps) {
                    wiggleSize = L_hold / maxSteps;
                    steps = maxSteps;
                    remainder = 0;
                }
                
                // 沿著前進方向外側來回微幅擺動，確保方向鎖定且搖桿 100% 壓滿
                for (var i = 0; i < steps; i++) {
                    var factor = (i % 2 === 0) ? wiggleSize : 0;
                    points.push([end.x + factor * ux, end.y + factor * uy]);
                }
                
                if (remainder > 0) {
                    var factor = (steps % 2 === 0) ? remainder : 0;
                    points.push([end.x + factor * ux, end.y + factor * uy]);
                }
                
                // 💡 採用 Auto.js 標準 gesture.apply 發送 Scheme 3 連續單筆手勢 (阻塞執行緒直到結束)
                gesture.apply(null, [duration].concat(points));
            }
        }

        function releaseJoystick() {
            // 💡 方案三 gesture 在時長結束時已自動物理釋放手指，無需手動釋放
        }

        // 💡 方案三 (Scheme 3) 圓弧巡邏手勢：生成順暢的單筆圓弧拖曳軌跡
        function moveJoystickArc(startAngleDeg, sweepAngleDeg, duration) {
            var start = getRealPoint(JOYSTICK_CENTER_X, JOYSTICK_CENTER_Y);
            var points = [];
            points.push([start.x, start.y]); // 起點：搖桿中心
            
            var segments = 8; // 8 段圓弧，極致流暢
            for (var i = 0; i <= segments; i++) {
                var deg = startAngleDeg + (i / segments) * sweepAngleDeg;
                var rad = deg * Math.PI / 180;
                
                var cx = JOYSTICK_CENTER_X + Math.cos(rad) * JOYSTICK_RADIUS;
                var cy = JOYSTICK_CENTER_Y + Math.sin(rad) * JOYSTICK_RADIUS;
                
                var pt = getRealPoint(cx, cy);
                points.push([pt.x, pt.y]);
            }
            
            points.push([start.x, start.y]); // 終點：拉回中心
            
            gesture.apply(null, [duration].concat(points));
        }

        // --- 3. 狀態機與監控變數 ---
        var SCRIPT_STATE = "CHECK_MAIN"; // 起始狀態
        var actionCount = 0;             // 成功完成秘境次數
        var retryCount = 0;              // 單狀態重試計數
        var lastLogTime = 0;             // 日誌節流計時
        var patrolAngle = 0;             // 大圓周巡邏角度
        var autoBattleCheckCounter = 0;  // 自動戰鬥低頻檢測計數器
        var exitCheckCounter = 0;        // 退出提示低頻檢測計數器
        var stuckCounter = 0;            // 戰鬥追怪卡牆檢測計數器
        var loadFinishedTime = 0;        // 過圖結束計時器
        var angleOffset = 0;             // 🧭 夾角校準偏值 (弧度)


        // 🧠 預計算小地圖索敵採樣網格點 (506.25x900 空間)
        // 基準小地圖 X: [5, 110]，Y: [25, 95]；步長 4px，以人物 (59, 59) 為中心排序
        var scanPoints = [];
        var mpx = 54;
        var mpy = 34;
        for (var mx = 0; mx < 105; mx += 4) {
            for (var my = 0; my < 70; my += 4) {
                var dist = Math.sqrt((mx - mpx) * (mx - mpx) + (my - mpy) * (my - mpy));
                scanPoints.push({
                    baseX: 5 + mx,
                    baseY: 25 + my,
                    mx: mx,
                    my: my,
                    dist: dist
                });
            }
        }
        scanPoints.sort(function (a, b) {
            return a.dist - b.dist;
        });

        // 🧠 檢查畫面上是否已有現成的秘境入口 (圖標 A 或 圖標 B)
        function checkExistingRealmEntrance() {
            var tempScreen = CommonUtils.getResizedScreen();
            if (!tempScreen) return false;

            // 1. 檢查圖標 A (原進入探索提示)
            var firstColorA = "#F7F9FA";
            var pointsA = [
                [-18, -6, "#F6F8F9"],
                [20, -4, "#F9FBFB"],
                [-2, 23, "#F7F9FA"]
            ];
            var enterExpA = images.findMultiColors(tempScreen, firstColorA, pointsA, {
                region: [311, 475, 70, 70],
                threshold: 15
            });
            
            if (enterExpA) {
                appendLog("✨ 偵測到圖標 A「進入探索」！點擊嘗試打開秘境面板...");
                CommonUtils.offsetClick(enterExpA.x, enterExpA.y, "點擊進入探索(圖標A)");
                tempScreen.recycle();
                sleep(1500);
                return true;
            }

            // 2. 檢查並關閉道具面板
            var hasSextant = CommonUtils.isImageVisible(tempScreen, "TH_Sextant.png", 0.85, [108, 486, 60, 60]);
            if (hasSextant) {
                appendLog("👀 發現道具面板開啟中，點擊 (295, 785) 關閉它以檢查圖標 B...");
                CommonUtils.compatClick(295, 785, "關閉道具面板");
                sleep(800);
                
                tempScreen.recycle();
                tempScreen = CommonUtils.getResizedScreen();
                if (!tempScreen) return false;
            }

            // 3. 檢查圖標 B (被遮擋的秘境入口按鈕)
            var firstColorB = "#E3E6E0";
            var pointsB = [
                [9, 1, "#F7F7F6"],
                [4, -15, "#FFFFFF"],
                [15, 4, "#FFFFFF"],
                [-7, 3, "#FFFFFF"],
                [-14, 17, "#EAECED"]
            ];
            var enterExpB = images.findMultiColors(tempScreen, firstColorB, pointsB, {
                region: [0, 340, 65, 360],
                threshold: 15
            });
            
            if (enterExpB) {
                appendLog("✨ 偵測到圖標 B「秘境入口」！點擊嘗試打開秘境面板...");
                CommonUtils.offsetClick(enterExpB.x, enterExpB.y, "點擊進入探索(圖標B)");
                tempScreen.recycle();
                sleep(1500);
                return true;
            }

            tempScreen.recycle();
            return false;
        }

        // 初始化 CheckCase
        CommonUtils.CheckCase = false;

        appendLog("🚀 尋寶任務模組啟動成功，開始執行...");

        try {
            while (true) {
                // ⚠️ 暫停攔截
                if (context.checkPause) context.checkPause();

                // 判斷是否達到執行上限
                if (MAX_LIMIT > 0 && actionCount >= MAX_LIMIT) {
                    appendLog("🎉 [任務達成] 已完成設定的上限次數 " + MAX_LIMIT + " 次！");
                    SCRIPT_STATE = "TASK_FINISHED";
                }

                // 📸 獲取縮放後的 506x900 找圖/找色專用截圖
                var screen = CommonUtils.getResizedScreen();
                if (!screen) {
                    sleep(400);
                    continue;
                }

                // ==========================================
                // 🔍 CheckCase 狀態監測與自我修復邏輯
                // ==========================================
                if (CommonUtils.CheckCase) {
                    appendLog("🔍 [CheckCase] 流程偵測異常，重新確認畫面...");
                    var fallbackState = CommonUtils.Case_Check(screen, {
                        "CHECK_MAIN": ["Main_Screen.png", "Btn_Main_Menu.png"]
                    });

                    if (fallbackState) {
                        appendLog("🔄 [CheckCase] 成功識別畫面！狀態重置為: " + fallbackState);
                        SCRIPT_STATE = fallbackState;
                        CommonUtils.CheckCase = false;
                        retryCount = 0;
                    } else {
                        retryCount++;
                        appendLog("⚠️ [CheckCase] 無法辨識當前畫面 (第 " + retryCount + " / 3 次)");
                        if (retryCount >= 3) {
                            appendLog("🚨 [CheckCase] 連續辨識失敗，強制回城重置！", true);
                            CommonUtils.backToKafra();
                            SCRIPT_STATE = "CHECK_MAIN";
                            CommonUtils.CheckCase = false;
                            retryCount = 0;
                        } else {
                            CommonUtils.multiClick(10, 1592, 3, 300, "盲點彈窗清除");
                            CommonUtils.CheckCase = false;
                        }
                    }
                    screen.recycle();
                    sleep(200);
                    continue;
                }

                // ==========================================
                // 🔄 狀態機運行區 (State Machine)
                // ==========================================
                switch (SCRIPT_STATE) {

                    case "CHECK_MAIN":
                        appendLog("🏠 [狀態] CHECK_MAIN：返回主畫面並確認定位...");
                        if (CommonUtils.returnToMainScreen()) {
                            SCRIPT_STATE = "START_JUMP";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 3) {
                                appendLog("🚨 無法正常返回主畫面，強制回城重置...", true);
                                CommonUtils.backToKafra();
                                retryCount = 0;
                            }
                        }
                        break;

                    case "CHECK_REENTER":
                        appendLog("👉 [狀態] CHECK_REENTER：退出秘境後，優先檢查是否已有開啟的秘境入口...");
                        if (checkExistingRealmEntrance()) {
                            SCRIPT_STATE = "POPUP_PROMPT";
                            retryCount = 0;
                        } else {
                            appendLog("💨 畫面上無現成的秘境入口，準備重新尋路來喚出道具面板...");
                            SCRIPT_STATE = "CHECK_MAIN";
                            retryCount = 0;
                        }
                        break;

                    case "START_JUMP":
                        appendLog("👉 [狀態] START_JUMP：跳轉至玩法面板及尋寶任務分頁...");
                        
                        // 1. 點擊玩法按鈕：多點找色優先，否則使用 (50, 360) 基準點
                        var hasMenuBtn = images.findMultiColors(screen, "#DEF3FD", [
                            [-8, 0, "#DEF3FD"],
                            [9, 2, "#DBF2FD"],
                            [8, 11, "#CEEEFF"],
                            [-1, -11, "#F1F7FB"]
                        ], { region: [0, 780, 75, 120], threshold: 15 });

                        if (hasMenuBtn) {
                            CommonUtils.openGameplayPanel("玩法");
                        } else {
                            CommonUtils.openGameplayPanel("玩法");
                        }
                        sleep(1200);

                        // 重新截圖以確認選單畫面
                        screen.recycle();
                        screen = CommonUtils.getResizedScreen();
                        if (!screen) { sleep(400); break; }

                        // 2. 尋找並點擊尋寶任務分頁
                        var btnTab = CommonUtils.findImagePos(screen, "Btn_Treasure_Tab.png");
                        if (btnTab) {
                            CommonUtils.offsetClick(btnTab.centerX, btnTab.centerY, "選擇尋寶任務分頁");
                            sleep(1500);

                            sleep(500);
                            SCRIPT_STATE = "FIND_GO_BUTTON";
                            retryCount = 0;
                        } else {
                            appendLog("⚠️ 找不到尋寶任務分頁圖標 (Btn_Treasure_Tab.png)，重試...");
                            SCRIPT_STATE = "CHECK_MAIN";
                        }
                        break;

                    case "FIND_GO_BUTTON":
                        appendLog("👉 [狀態] FIND_GO_BUTTON：尋找 Level " + targetLevel + " 任務前往按鈕...");
                        var levelImgName = "TH_Level_" + targetLevel + ".png";
                        var levelIcon = CommonUtils.findImagePos(screen, levelImgName, 0.85, [18, 347, 180, 447]);

                        if (levelIcon) {
                            // 💡 偏移計算：前往按鈕位置為等級圖標截圖位置偏移 (+375, +55)
                            var targetX = levelIcon.x + 375;
                            var targetY = levelIcon.y + 55;

                            appendLog("🎯 找到等級圖標，準備點擊前往按鈕 (防網路延遲，最多嘗試3次)...");
                            
                            // 🔍 【道具用罄驗證機制 - 防延遲強化版】
                            var panelClosed = false;
                            for (var clickTry = 1; clickTry <= 3; clickTry++) {
                                CommonUtils.offsetClick(targetX, targetY, "前往尋寶任務 (第 " + clickTry + " 次)");
                                
                                sleep(500); // 每次點擊後等待 500ms 觀察面板是否關閉
                                var tempCheck = CommonUtils.getResizedScreen();
                                if (tempCheck) {
                                    var stillThere = CommonUtils.findImagePos(tempCheck, "Btn_Treasure_Tab.png") || CommonUtils.findImagePos(tempCheck, levelImgName);
                                    tempCheck.recycle();
                                    if (!stillThere) {
                                        panelClosed = true;
                                        break; // 面板已關閉，跳出重試迴圈
                                    }
                                }
                                
                                if (clickTry < 3) {
                                    appendLog("⚠️ 點擊後尋寶面板未關閉，可能是網路延遲，進行重試...");
                                }
                            }
                            
                            if (!panelClosed) {
                                appendLog("🚨 連續 3 次點擊前往，尋寶面板皆未關閉！");
                                appendLog("💡 觸發道具用罄驗證機制：確認為【道具已完全用光】（無羅盤、無六分儀）");
                                appendLog("🎉 提早結束當前角色尋寶任務！");
                                SCRIPT_STATE = "TASK_FINISHED";
                                retryCount = 0;
                                break;
                            }

                            SCRIPT_STATE = "DETECT_ARRIVE";
                            retryCount = 0;
                        } else {
                            var visibleLevel = -1;
                            for (var i = 1; i <= 9; i++) {
                                if (CommonUtils.findImagePos(screen, "TH_Level_" + i + ".png", 0.85, [18, 347, 180, 447])) {
                                    visibleLevel = i;
                                    break;
                                }
                            }

                            var needFallbackCheck = false;

                            if (visibleLevel !== -1 && visibleLevel !== targetLevel) {
                                retryCount++;
                                if (retryCount > 6) {
                                    appendLog("🚨 已連續滑動尋找 6 次仍找不到目標關卡，可能被計時器遮擋或未解鎖...");
                                    needFallbackCheck = true;
                                } else {
                                    if (visibleLevel < targetLevel) {
                                        appendLog("👀 當前可見等級 " + visibleLevel + " < 目標 " + targetLevel + "，上滑翻至下一頁...");
                                        CommonUtils.compatSwipe(870, 1110, 870, 810, 500, "上滑翻下一頁");
                                    } else {
                                        appendLog("👀 當前可見等級 " + visibleLevel + " > 目標 " + targetLevel + "，下滑翻至上一頁...");
                                        CommonUtils.compatSwipe(870, 810, 870, 1110, 500, "下滑翻上一頁");
                                    }
                                    sleep(800);
                                    break; // 結束本輪 Switch，重新截圖判定
                                }
                            } else if (visibleLevel === -1) {
                                retryCount++;
                                appendLog("⚠️ 畫面中找不到任何等級圖標或無法匹配 (第 " + retryCount + " 次)");
                                if (retryCount >= 2) {
                                    needFallbackCheck = true;
                                }
                            }
                            
                            if (needFallbackCheck) {
                                appendLog("👀 嘗試關閉面板並檢查主畫面是否有現成的秘境入口(圖標A/B)...");
                                CommonUtils.returnToMainScreen(); // 關閉所有面板回到主畫面
                                
                                if (checkExistingRealmEntrance()) {
                                    SCRIPT_STATE = "POPUP_PROMPT"; // 跳轉至彈窗確認階段
                                    retryCount = 0;
                                    break; // 結束本輪 Switch，進入下一輪狀態機
                                }
                                
                                appendLog("🚨 找不到前往按鈕且無進入提示，返回主畫面重新跳轉");
                                SCRIPT_STATE = "CHECK_MAIN";
                                retryCount = 0;
                            }
                        }
                        break;

                    case "DETECT_ARRIVE":
                        appendLog("👉 [狀態] DETECT_ARRIVE：分流偵測 (A)已在目標地圖 / (B)不在地圖巡路中...");
                        
                        // 優先檢測是否有道具使用框 TH_Sextant.png (搜尋範圍 region: [108, 486, 60, 60] 在 506x900 空間)
                        var hasSextant = CommonUtils.isImageVisible(screen, "TH_Sextant.png", 0.85, [108, 486, 60, 60]);
                        
                        if (hasSextant) {
                            appendLog("✅ [情況 A] 偵測到道具使用框！已在目標地圖。");
                            SCRIPT_STATE = "POPUP_PROMPT";
                            retryCount = 0;
                        } else {
                            // 檢測是否在移動中 (呼叫 checkIsMoving 排除過圖)
                            var isMoving = CommonUtils.checkIsMoving(screen);
                            if (isMoving) {
                                appendLog("🏃 [情況 B] 偵測到移動狀態，判定為開始跨地圖巡路，等待到達...");
                                SCRIPT_STATE = "MAP_NAVIGATING";
                                retryCount = 0;
                                context.hasSeenMapLoading = false;
                                loadFinishedTime = Date.now();
                            } else {
                                retryCount++;
                                if (retryCount > 6) { // 延遲判定，防止網路或過圖微卡
                                    appendLog("⚠️ 長時間無動作且無道具框，重啟跳轉流程...");
                                    SCRIPT_STATE = "CHECK_MAIN";
                                    retryCount = 0;
                                }
                            }
                        }
                        break;

                    case "MAP_NAVIGATING":
                        // 跨地圖加載判定
                        if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                            context.hasSeenMapLoading = true;
                            if (Date.now() - lastLogTime >= 1500) {
                                appendLog("⏳ 正在跨地圖載入中...");
                                lastLogTime = Date.now();
                            }
                        } else {
                            if (!context.hasSeenMapLoading) {
                                // 還沒看到載入畫面，代表可能還在跑到傳送點的路上，或剛抵達傳送點等待讀取
                                var isMoving = CommonUtils.checkIsMoving(screen);
                                if (isMoving) {
                                    if (Date.now() - lastLogTime >= 1500) {
                                        appendLog("🏃‍♂️ 正在前往傳送點...");
                                        lastLogTime = Date.now();
                                    }
                                } else {
                                    if (Date.now() - lastLogTime >= 1500) {
                                        appendLog("🛑 已抵達傳送點，等待跨地圖載入畫面出現...");
                                        lastLogTime = Date.now();
                                    }
                                }
                                
                                // 防呆：如果跑了 30 秒都沒過圖，重置
                                retryCount++;
                                if (retryCount > 100) { 
                                     appendLog("⚠️ 長時間未觸發過圖，重新檢測狀態...");
                                     SCRIPT_STATE = "CHECK_MAIN";
                                     retryCount = 0;
                                }
                            } else {
                                // 已經看過載入畫面，現在消失了！
                                appendLog("🏁 載入圖標消失，呼叫 returnToMainScreen() 處理可能的延遲彈窗與確認主畫面...");
                                if (CommonUtils.returnToMainScreen()) {
                                    appendLog("🏁 [過圖打斷] 確認已回到主畫面並清理彈窗，立刻執行手動打斷自動巡路...");
                                    
                                    var rx = JOYSTICK_CENTER_X + 100;
                                    var ry = JOYSTICK_CENTER_Y;
                                    moveJoystick(rx, ry, 200);
                                    sleep(1000); // 穩定畫面
                                    
                                    appendLog("🔄 重新叫出道具使用提示...");
                                    SCRIPT_STATE = "CHECK_MAIN"; 
                                } else {
                                    appendLog("⚠️ 無法確認回到主畫面，返回 CHECK_MAIN 重新來過");
                                    SCRIPT_STATE = "CHECK_MAIN";
                                }
                            }
                        }
                        break;

                    case "POPUP_PROMPT":
                        // 1. 💡 第一優先級：優先判定是否已經刷出秘境入口彈窗
                        // 搜尋範圍: [190, 140, 140, 70] (在 506x900 空間)
                        var hasRealmNotice = CommonUtils.isImageVisible(screen, "TH_Realm_Notice.png", 0.85, [190, 140, 140, 70]);
                        
                        if (hasRealmNotice) {
                            appendLog("✨ [秘境降臨] 偵測到尋寶秘境面板提示！點擊單人進入...");
                            CommonUtils.compatClick(670, 1210, "單人進入");
                            sleep(1000);
                            
                            // 點擊確認鈕 (650, 1030)
                            CommonUtils.compatClick(650, 1030, "確認進入副本");
                            sleep(2000);

                            SCRIPT_STATE = "ENTER_REALM";
                            retryCount = 0;
                            break; // 💡 攔截成功，直接跳出本輪循環，不執行下方道具框檢測
                        }

                        // 2. 💡 第二優先級：無秘境面板時，才檢測道具框並執行道具使用流程
                        appendLog("👉 [狀態] POPUP_PROMPT：準備使用道具...");
                        var hasSextant = CommonUtils.isImageVisible(screen, "TH_Sextant.png", 0.85, [108, 486, 60, 60]);
                        
                        if (hasSextant) {
                            // 依照 retryCount 分階段使用道具
                            if (retryCount < 4) {
                                appendLog("🧭 [道具階段 1/3] 點擊批量使用尋寶道具 (羅盤)... (" + (retryCount + 1) + "/4)");
                                CommonUtils.compatClick(75, 1050, "批量使用羅盤");
                            } else if (retryCount < 8) {
                                appendLog("🧭 [道具階段 2/3] 點擊批量使用尋寶道具 (六分儀)... (" + (retryCount - 3) + "/4)");
                                CommonUtils.compatClick(240, 1050, "批量使用六分儀");
                            } else if (retryCount < 13) {
                                appendLog("🧭 [道具階段 3/3] 點擊個別使用尋寶道具 (六分儀兜底)... (" + (retryCount - 7) + "/5)");
                                CommonUtils.compatClick(240, 985, "個別使用六分儀");
                            } else {
                                appendLog("⚠️ 所有道具使用方法皆已嘗試無效，回退主畫面進行驗證...");
                                SCRIPT_STATE = "CHECK_MAIN";
                                retryCount = 0;
                                break;
                            }
                            sleep(300);

                            // ==========================================
                            // 600ms 高頻雙重判定秘境彈窗 (偵測 2 次，每次 300ms)
                            // ==========================================
                            var foundRealm = false;
                            for (var check = 1; check <= 2; check++) {
                                sleep(300);
                                if (screen) screen.recycle();
                                screen = CommonUtils.getResizedScreen();
                                if (!screen) continue;

                                // 搜尋範圍: [190, 140, 140, 70] (在 506x900 空間)
                                if (CommonUtils.isImageVisible(screen, "TH_Realm_Notice.png", 0.85, [190, 140, 140, 70])) {
                                    foundRealm = true;
                                    break;
                                }
                            }

                            if (foundRealm) {
                                appendLog("✨ [秘境降臨] 成功刷出尋寶秘境！點擊單人進入...");
                                CommonUtils.compatClick(670, 1210, "單人進入");
                                sleep(800);
                                
                                // 點擊確認鈕 (650, 1030)
                                CommonUtils.compatClick(650, 1030, "確認進入副本");
                                sleep(1000);

                                SCRIPT_STATE = "ENTER_REALM";
                                retryCount = 0;
                            } else {
                                appendLog("💨 未刷出秘境，準備下一次道具使用嘗試...");
                                retryCount++;
                            }
                        } else {
                            appendLog("⚠️ 找不到道具框 TH_Sextant.png，返回主畫面檢測");
                            SCRIPT_STATE = "CHECK_MAIN";
                        }
                        break;

                    case "ENTER_REALM":
                        storage.put("Task_Just_Restarted", false); // 進入新一輪秘境，清除剛重啟過的標記
                        if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                            if (Date.now() - lastLogTime >= 1500) {
                                appendLog("⏳ [狀態] ENTER_REALM：正在載入秘境副本中...");
                                lastLogTime = Date.now();
                            }
                            retryCount = 99; // 標記為「已確認進入載入畫面」
                        } else {
                            // 加上防呆：如果一開始還沒看到 Loading 圖標 (retryCount < 5)，先等待一下，避免遊戲太卡導致的延遲
                            if (retryCount < 5) {
                                retryCount++;
                                appendLog("⏳ 等待進入秘境的載入圖標出現中... (第 " + retryCount + " 次)");
                            } else {
                                appendLog("🏁 載入圖標消失 (或達到防呆時限)，呼叫 returnToMainScreen() 確認秘境畫面完全載入...");
                                if (CommonUtils.returnToMainScreen()) {
                                    appendLog("⚔️ 已抵達秘境！開始執行方向校準流程，先向上寸動...");
                                    
                                    // 1. 向上推搖桿 300ms (微調寸動即可調整角度)
                                    moveJoystick(JOYSTICK_CENTER_X, JOYSTICK_CENTER_Y - JOYSTICK_RADIUS, 300);
                                    sleep(450); // 穩定畫面
                                    
                                    // 2. 獲取校準擷圖
                                    var calibRaw = CommonUtils.getResizedScreen();
                             if (calibRaw) {
                                 var targetRadius = 15;
                                 var bestAngle = null;
                                 var bestMatchScore = -1;
                                 
                                 // 在 506x900 空間中預掃描圓周點
                                 for (var angleDeg = 0; angleDeg < 360; angleDeg += 4) {
                                     var rad = angleDeg * Math.PI / 180;
                                     var rx = 59 + Math.cos(rad) * targetRadius;
                                     var ry = 59 + Math.sin(rad) * targetRadius;
                                     
                                     var px = Math.round(rx);
                                     var py = Math.round(ry);
                                     
                                     if (px >= 0 && px < 506 && py >= 0 && py < 900) {
                                         var c = calibRaw.pixel(px, py);
                                         var r = colors.red(c);
                                         var g = colors.green(c);
                                         var b = colors.blue(c);
                                         
                                         // 黃色 "#FFE73F" 的顏色特徵判定，並給予分數
                                         if (r > 210 && g > 180 && b < 110 && (r - b) > 100 && (g - b) > 80) {
                                             var score = (r + g) - b * 2;
                                             if (score > bestMatchScore) {
                                                  bestMatchScore = score;
                                                  bestAngle = rad;
                                             }
                                         }
                                     }
                                 }
                                 
                                 calibRaw.recycle();
                                 
                                 if (bestAngle !== null) {
                                     angleOffset = bestAngle - (-Math.PI / 2);
                                     appendLog("🧭 [校準成功] 實際雷達夾角: " + (bestAngle * 180 / Math.PI).toFixed(1) + "°，校準偏角差 (angleOffset): " + (angleOffset * 180 / Math.PI).toFixed(1) + "°");
                                 } else {
                                     appendLog("⚠️ [校準失敗] 小地圖圓周上未偵測到 '#FFE73F' 黃色像素，採用預設偏角 0°。");
                                     angleOffset = 0;
                                 }
                             } else {
                                 appendLog("⚠️ [校準失敗] 擷取校準畫面失敗，採用預設偏角 0°。");
                                 angleOffset = 0;
                             }
                             
                             patrolAngle = 0;
                             stuckCounter = 0; // 初始化卡牆計數
                             CommonUtils.resetMovingCheck(); // 初始化移動檢測
                             autoBattleCheckCounter = 10; // 設為 10 讓第一次進入 SECRET_REALM_CLEANING 時立刻檢測自動戰鬥
                             exitCheckCounter = 0;
                             context.isTargetMenuChecked = false; // 新增：重置面板檢查狀態
                             SCRIPT_STATE = "SECRET_REALM_CLEANING";
                             retryCount = 0;
                         } else {
                             appendLog("⚠️ 無法確認秘境畫面，重試中...");
                         }
                         }
                         }
                         break;
 
                     case "SECRET_REALM_CLEANING":
                         // 0. 🎯 實時偵測坐騎狀態以動態調整小地圖物理移動係數
                        var isMountedNow = images.findMultiColors(screen, "#E0F0F4", [
                            [-7, -10, "#60AFFD"],
                            [4, 21, "#61AEFB"],
                            [-12, 3, "#DFEFF4"],
                            [15, 2, "#5DAEFF"]
                        ], { region: [400, 800, 100, 100], threshold: 15 });

                        var currentCoeff = isMountedNow ? 76.7 : 138.68;
                        if (currentCoeff !== MS_PER_PX) {
                            MS_PER_PX = currentCoeff;
                            appendLog("🏇 [坐騎狀態改變] 偵測到" + (isMountedNow ? "【騎乘狀態】" : "【下馬狀態】") + "，動態校準物理係數為: " + MS_PER_PX + " ms/px");
                        }

                        // 1. 🎯 優先判定是否已通關並出現退出提示 (每輪都優先進行極小範圍檢測，怪打完立馬秒退)
                        var isCleared = CommonUtils.isImageVisible(screen, "TH_Realm_Exit.png", 0.85, [200, 850, 100, 30]);
                        if (isCleared) {
                            appendLog("🎉 [驗證成功] 偵測到秘境退出提示！準備退出副本...");
                            SCRIPT_STATE = "EXIT_REALM";
                            retryCount = 0;
                            break; // 💡 立刻中斷當前 Case，不再做多餘移動或戰鬥
                        }

                        // 1.5 🎯 目標列表展開驗證 (僅在剛進入秘境時執行)
                        if (!context.isTargetMenuChecked) {
                            appendLog("🔍 [目標鎖定] 開始驗證怪物列表面板是否展開...");
                            var isMenuOpen = false;
                            for (var k = 0; k < 3; k++) {
                                var foundRed = images.findMultiColors(screen, "#CF020C", [[1, 15, "#B40205"]], { region: [384, 355, 16, 102], threshold: 15 });
                                if (foundRed) {
                                    appendLog("✅ [目標鎖定] 偵測到紅色血條特徵，確認列表已展開！");
                                    isMenuOpen = true;
                                    break;
                                } else {
                                    appendLog("⚠️ [目標鎖定] 未偵測到血條，點擊 (848, 854) 切換面板狀態... (" + (k+1) + "/3)");
                                    CommonUtils.compatClick(848, 854, "切換目標面板");
                                    sleep(800); // 點擊後等待 UI 展開
                                    
                                    // 重新截圖進行下一輪判斷
                                    if (screen) screen.recycle();
                                    screen = CommonUtils.getResizedScreen();
                                    if (!screen) { 
                                        sleep(400); 
                                        break; 
                                    }
                                }
                            }
                            context.isTargetMenuChecked = true;
                            if (!isMenuOpen) {
                                appendLog("⚠️ [目標鎖定] 嘗試 3 次仍未偵測到極近怪物特徵，可能附近無怪，結束驗證並繼續流程。");
                            }
                        }

                        if (!screen) break; // 若截圖失敗直接跳出 switch 迴圈，避免後續影像處理崩潰與 OOM

                        // 2. 自動戰鬥狀態低頻檢測與開啟 (每 10 輪進行一次，直接偵測當前畫面)
                        autoBattleCheckCounter++;
                        if (autoBattleCheckCounter >= 10) {
                            var isAutoBattleON = images.findMultiColors(screen, "#57A7F7", [
                                [14, 12, "#E0F0F4"],
                                [26, 0, "#DFEFF3"],
                                [11, 23, "#65B2FF"],
                                [28, 24, "#58A7F7"]
                            ], { region: [450, 678, 56, 152], threshold: 12 });

                            if (isAutoBattleON) {
                                // 🟢 確定開啟：歸零計數器，安全進入每 10 輪一次的低頻巡檢
                                autoBattleCheckCounter = 0;
                            } else {
                                // 🔴 未開啟：啟動開啟程序
                                appendLog("⚔️ 偵測到自動戰鬥未開啟！啟動開啟程序...");
                                CommonUtils.compatClick(850, 1250, "開啟自動戰鬥選單");
                                sleep(800);
                                CommonUtils.compatClick(240, 1130, "確認開啟自動戰鬥");
                                sleep(800);
                                
                                // 🔄 閉環重試：不歸零！設為 8，讓下一輪立刻（或 1 輪後）再次複檢，直至確認成功
                                autoBattleCheckCounter = 8;
                            }
                        }

                        // 2.5 🔍 UI 怪物列表極近距離檢測 (高優先級)
                        var hasCloseMonsterUI = false;
                        if (context.isTargetMenuChecked) {
                            var foundRed = images.findMultiColors(screen, "#CF020C", [[1, 15, "#B40205"]], { region: [384, 355, 16, 102], threshold: 15 });
                            if (foundRed) {
                                hasCloseMonsterUI = true;
                            }
                        }

                        if (hasCloseMonsterUI) {
                            stuckCounter = 0;
                            CommonUtils.resetMovingCheck();
                            appendLog("🎯 [UI 鎖定] 列表偵測到極近距離怪物，無視小地圖，原地站樁打怪中...");
                            sleep(800); // 降頻等待
                            break; // 💡 跳過本輪後續的小地圖掃描與移動，直接進入下一輪
                        }

                        // 3. 🔍 零拷貝首紅即走尋敵索敵 (直讀 506x900 的 screen 畫面像素)
                        var targetX = -1;
                        var targetY = -1;
                        var minDistance = 99999;
                        for (var i = 0; i < scanPoints.length; i++) {
                            var pt = scanPoints[i];
                            var c = screen.pixel(pt.baseX, pt.baseY);
                            var r = colors.red(c);
                            var g = colors.green(c);
                            var b = colors.blue(c);
                            
                            // 純淨紅色判定條件
                            var isRed = (r > 140 && r > g * 1.8 && r > b * 1.8 && (r - g) > 65 && (r - b) > 65);
                            if (isRed) {
                                targetX = pt.mx;
                                targetY = pt.my;
                                minDistance = pt.dist;
                                break; // 首紅即走
                            }
                        }

                        // 4. 戰鬥移動與大圓周巡邏分支
                        if (targetX !== -1) {
                            // 有怪：追怪或站樁打怪
                            if (minDistance > ATTACK_RADIUS) {
                                // 搖桿方向向量
                                var dx = targetX - mpx;
                                var dy = targetY - mpy;
                                var angle = Math.atan2(dy, dx);
                                
                                // 卡牆檢測
                                var isMoving = CommonUtils.checkIsMoving(screen);
                                if (!isMoving) {
                                    stuckCounter++;
                                    appendLog("⚠️ [卡牆檢測] 偵測到未移動！卡牆計數: " + stuckCounter);
                                } else {
                                    stuckCounter = 0;
                                }

                                if (stuckCounter >= 2) {
                                    if (stuckCounter >= 6) {
                                        appendLog("🚨 [卡牆避障] 垂直方向正負向嘗試均已達上限，重置計數並嘗試重新追怪...");
                                        stuckCounter = 0;
                                        CommonUtils.resetMovingCheck();
                                    } else {
                                        // 避障夾角旋轉：stuckCounter 為 2 或 3 時執行垂直負向 (順時針 90°)，其餘執行垂直正向 (逆時針 90°)
                                        var escapeAngle;
                                        var dirLabel;
                                        if (stuckCounter === 2 || stuckCounter === 3) {
                                            escapeAngle = angle + Math.PI / 2;
                                            dirLabel = "垂直負向";
                                        } else {
                                            escapeAngle = angle - Math.PI / 2;
                                            dirLabel = "垂直正向";
                                        }
                                        
                                        var correctedAngle = escapeAngle - angleOffset;
                                        var rx = JOYSTICK_CENTER_X + Math.cos(correctedAngle) * JOYSTICK_RADIUS;
                                        var ry = JOYSTICK_CENTER_Y + Math.sin(correctedAngle) * JOYSTICK_RADIUS;
                                        
                                        // 🎯 自適應避障長度：動態根據當前速度係數，走完小地圖 13px 的物理距離
                                        var stuckDuration = Math.round(13 * MS_PER_PX);
                                        stuckDuration = Math.max(200, Math.min(3000, stuckDuration)); // 限制安全範圍
                                        
                                        appendLog("🔄 [卡牆避障] 執行" + dirLabel + "避障 (理論: " + (escapeAngle * 180 / Math.PI).toFixed(0) + "° | 修正後: " + (correctedAngle * 180 / Math.PI).toFixed(0) + "°)，時長: " + stuckDuration + "ms");
                                        
                                        moveJoystick(rx, ry, stuckDuration); // 🎯 進行切向避障
                                        sleep(200); // 移動完成停頓穩定
                                    }
                                } else {
                                    // 正常追怪：直接走到怪物位置上，不需要預留攻擊半徑
                                    var runDist = minDistance;
                                    runDist = Math.max(1.0, runDist); // 確保不小於 1px
                                    
                                    var correctedAngle = angle - angleOffset;
                                    var rx = JOYSTICK_CENTER_X + Math.cos(correctedAngle) * JOYSTICK_RADIUS;
                                    var ry = JOYSTICK_CENTER_Y + Math.sin(correctedAngle) * JOYSTICK_RADIUS;
                                    
                                    var targetDuration = Math.round(runDist * MS_PER_PX);
                                    targetDuration = Math.max(120, Math.min(2500, targetDuration));
                                    
                                    appendLog("🏃 方案三「一次走到定位」：距離怪 " + minDistance.toFixed(1) + "px，直接跑 " + runDist.toFixed(1) + "px，手勢時長 " + targetDuration + "ms (雷達角度: " + (angle * 180 / Math.PI).toFixed(1) + "° | 修正角度: " + (correctedAngle * 180 / Math.PI).toFixed(1) + "° | 走向: " + Math.round(rx) + "," + Math.round(ry) + ")");
                                    
                                    moveJoystick(rx, ry, targetDuration); // 🎯 方案三阻塞式手勢移動，一次到位！
                                    sleep(1500); // 移動完畢後稍微停頓穩定畫面，並讓角色有充足的時間清除周圍怪物
                                }
                            } else {
                                stuckCounter = 0;
                                CommonUtils.resetMovingCheck();
                                appendLog("🎯 最近怪物已進入 " + ATTACK_RADIUS + "px 戰鬥半徑 (目前距離: " + minDistance.toFixed(2) + "px)，原地站樁打怪中...");
                                sleep(800); // 原地打怪降頻等待
                            }
                        } else {
                            // 無怪：以設定半徑 (PATROL_RADIUS_MINIMAP) 執行順時針圓弧巡邏索敵
                            stuckCounter = 0;
                            CommonUtils.resetMovingCheck();
                            
                            var startAngle = patrolAngle - (angleOffset * 180 / Math.PI);
                            var sweepAngle = 90; // 每一輪前進 90 度 (1/4圈)
                            var sweepDuration = Math.round((2 * Math.PI * PATROL_RADIUS_MINIMAP * MS_PER_PX) * (sweepAngle / 360));
                            
                            appendLog("🕊️ 未偵測到紅色怪物，方案三圓弧巡邏中 (半徑: " + PATROL_RADIUS_MINIMAP + "px | 偏角修正前起點: " + patrolAngle + "° | 修正後起點: " + startAngle.toFixed(1) + "° ➔ 終點: " + (startAngle + sweepAngle).toFixed(1) + "° | 動態時長: " + sweepDuration + "ms | 係數: " + MS_PER_PX.toFixed(1) + "ms/px)");
                            
                            moveJoystickArc(startAngle, sweepAngle, sweepDuration); // 🎯 方案三圓弧手勢，極致絲滑！
                            
                            patrolAngle = (patrolAngle + sweepAngle) % 360;
                            sleep(150); // 穩定畫面準備下一輪索敵
                        }
                        break;

                    /*
                    // =========================================================================
                    // [實驗性功能草稿] 戰鬥中動態多執行緒方向校準 (Dynamic Recalibration)
                    // 目的：解決因自動戰鬥瞬間轉向導致校準角度被污染的問題，確保視角偏移時能即時修正。
                    // 原理：利用背景執行緒強制拉住搖桿，讓主執行緒在「搖桿壓住且自動戰鬥被抑制」的瞬間截圖。
                    // =========================================================================
                    function dynamicRecalibration() {
                        appendLog("🔄 [動態校準] 啟動背景執行緒強制控制方向...");
                        var bgThread = threads.start(function() {
                            // 背景執行緒：推動搖桿向上 800ms
                            moveJoystick(JOYSTICK_CENTER_X, JOYSTICK_CENTER_Y - JOYSTICK_RADIUS, 800);
                        });
                        
                        // 主執行緒：先等 400ms 讓角色確實朝向物理搖桿方向
                        sleep(400); 
                        
                        // ⭐️ 核心關鍵：此刻搖桿依然被背景執行緒壓著！自動戰鬥無法介入！擷取精確的雷達畫面
                        var calibRaw = CommonUtils.getResizedScreen();
                        if (calibRaw) {
                            var targetRadius = 15;
                            var bestAngle = null;
                            var bestMatchScore = -1;
                            
                            // 掃描黃色箭頭取得目前物理方向在小地圖上的實際角度
                            for (var angleDeg = 0; angleDeg < 360; angleDeg += 4) {
                                var rad = angleDeg * Math.PI / 180;
                                var rx = 59 + Math.cos(rad) * targetRadius;
                                var ry = 59 + Math.sin(rad) * targetRadius;
                                var px = Math.round(rx), py = Math.round(ry);
                                
                                if (px >= 0 && px < 506 && py >= 0 && py < 900) {
                                    var c = calibRaw.pixel(px, py);
                                    var r = colors.red(c), g = colors.green(c), b = colors.blue(c);
                                    if (r > 210 && g > 180 && b < 110 && (r - b) > 100 && (g - b) > 80) {
                                        var score = (r + g) - b * 2;
                                        if (score > bestMatchScore) {
                                            bestMatchScore = score;
                                            bestAngle = rad;
                                        }
                                    }
                                }
                            }
                            calibRaw.recycle();
                            
                            // 重新計算偏移角 (angleOffset)
                            if (bestAngle !== null) {
                                angleOffset = bestAngle - (-Math.PI / 2);
                                appendLog("🧭 [戰鬥中校準成功] 最新偏角差: " + (angleOffset * 180 / Math.PI).toFixed(1) + "°");
                            }
                        }
                        
                        // 等待背景執行緒完成最後 400ms 並釋放搖桿
                        bgThread.join();
                        appendLog("✅ [動態校準] 結束，搖桿已釋放，恢復自動戰鬥。");
                    }
                    
                    // 潛在觸發點建議：當 stuckCounter 累積過高 (連續撞牆)，代表方向偏移嚴重時，呼叫 dynamicRecalibration();
                    // =========================================================================
                    */

                    case "EXIT_REALM":
                        appendLog("👉 [狀態] EXIT_REALM：退出副本並進行結算...");
                        var success = false;
                        
                        // 呼叫 ExitInstance(false) 表示不進行 Main_Screen.png 判定
                        if (typeof CommonUtils.ExitInstance === "function") {
                            success = CommonUtils.ExitInstance(false);
                        }
                        
                        if (success) {
                            appendLog("⏳ 等待結算與退出地圖載入...");
                            SCRIPT_STATE = "WAIT_EXIT_LOADING";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            appendLog("⚠️ 退出副本失敗 (第 " + retryCount + " 次)，執行保守兜底點擊並重試...");
                            CommonUtils.compatClick(820, 630, "退出盲點(兜底)");
                            sleep(1500);
                            CommonUtils.compatClick(657, 1020, "確認退出(兜底)");
                            sleep(3000);
                            
                            if (retryCount >= 3) {
                                appendLog("🚨 連續退出副本失敗，強制設為等待載入以嘗試恢復狀態機");
                                SCRIPT_STATE = "WAIT_EXIT_LOADING";
                                retryCount = 0;
                            }
                        }
                        break;

                    case "WAIT_EXIT_LOADING":
                        if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                            sleep(1000);
                        } else {
                            appendLog("🎁 已回到大世界！本輪尋寶任務完成。");
                            actionCount++;
                            appendLog("📊 累計尋寶完成次數: " + actionCount + " / " + (MAX_LIMIT > 0 ? MAX_LIMIT : "無限制"));
                            
                            // 新增重啟邏輯
                            var restartLimit = storage.get("Treasure_Hunt_RestartLimit", 5);
                            
                            if (MAX_LIMIT > 0 && actionCount >= MAX_LIMIT) {
                                // 準備收尾，交由 TASK_FINISHED 處理（包括回城與最後的重啟判斷）
                                SCRIPT_STATE = "TASK_FINISHED";
                            } else {
                                // 尚未達到總上限，繼續循環。先檢查是否需要中途重啟清記憶體
                                if (restartLimit > 0 && actionCount > 0 && actionCount % restartLimit === 0) {
                                    appendLog("🔄 達到強制重啟次數設定 (" + restartLimit + "次)，中途執行重啟程序...");
                                    var RO_Restarter = require("../LOGIN/RO_Restarter.js");
                                    if (RO_Restarter) RO_Restarter.run(context);
                                    
                                    appendLog("⏳ 等待遊戲啟動與系統穩定...");
                                    sleep(5000);
                                    
                                    var SwitchCharacter = require("../LOGIN/SwitchCharacter.js");
                                    if (SwitchCharacter) SwitchCharacter.run(context);
                                    
                                    appendLog("✅ 重啟登入完成，繼續下一輪尋寶...");
                                }
                                SCRIPT_STATE = "CHECK_REENTER"; // 🚀 退出後不再回 CHECK_MAIN，而是優先判定入口
                            }
                            retryCount = 0;
                        }
                        break;

                    case "TASK_FINISHED":
                        appendLog("🎉 [狀態] TASK_FINISHED：所有尋寶任務完成，清理收尾...");
                        if (RETURN_KAFRA_DONE) {
                            appendLog("🗺️ 執行回城安全區...");
                            CommonUtils.backToKafra();
                        }
                        CommonUtils.returnToMainScreen();
                        
                        // 判斷收尾後是否剛好需要重啟
                        var restartLimitFinished = storage.get("Treasure_Hunt_RestartLimit", 5);
                        var isLastCharOfAllFinished = storage.get("Is_Last_Character_Of_All", false);
                        
                        if (restartLimitFinished > 0 && actionCount > 0 && actionCount % restartLimitFinished === 0) {
                            if (!isLastCharOfAllFinished) {
                                appendLog("🔄 任務已達上限且觸發重啟條件，於回城後直接執行重啟程序！");
                                storage.put("Task_Just_Restarted", true); // 記錄剛執行過重啟的精確狀態
                                var RO_Restarter = require("../LOGIN/RO_Restarter.js");
                                if (RO_Restarter) RO_Restarter.run(context);
                            } else {
                                appendLog("ℹ️ 觸發重啟條件，但因是排程最後一隻角色，直接結束不重啟。");
                            }
                        }

                        appendLog("👋 尋寶任務模組完全結束，安全釋放資源！");
                        screen.recycle();
                        return;
                }

                // 回收截圖資源，避免內存抖動與 OOM
                if (screen) screen.recycle();
                sleep(300);
            }
        } catch (e) {
            appendLog("❌ [崩潰保護] 尋寶任務模組異常: " + e.message, true);
        } finally {
            if (typeof screen !== 'undefined' && screen) {
                try { screen.recycle(); } catch (e) {}
            }
        }
    }
};
