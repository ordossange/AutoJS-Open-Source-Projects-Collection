/**
 * ==========================================
 * 📋 ROR_JS 任務開發與設計工作流範本 (WORKFLOW_TEMPLATE.js)
 * ==========================================
 * 
 * 💡 使用說明：
 * 1. 本檔案為建立新任務腳本時的標準結構範本。
 * 2. 開發新任務時，可直接複製此檔案，並將 "WORKFLOW_TEMPLATE" 替換為新任務名稱。
 * 3. 完美遵循專案開發規範：
 *    - 模組化架構與環境初始化 (`CommonUtils.init`)
 *    - 資源管理（及時 `.recycle()` 釋放截圖）
 *    - 秒級暫停攔截 (`checkPause`)
 *    - 900x1600 設計座標適應 (`compatClick` / `offsetClick`)
 *    - 日誌展示與警報分流 (`appendLog`)
 * 
 * 🛠️ 本範本涵蓋以下四大核心高穩定性設計：
 * 1. 【防卡死與自我修復機制】：集成 CheckCase 視覺狀態監測與盲點返回，異常時自動校正狀態。
 * 2. 【前後任務無縫銜接】：任務開始前與結束後，自動調用 ensureMainScreen/returnToMainScreen 確保主畫面狀態。
 * 3. 【卡地圖野外脫困】：卡在部分無法巡路或異常場景時，自動調用 backToKafra 回城（中央城）安全重試。
 * 4. 【高精度移動監控】：檢測過圖狀態（排除讀圖），利用小地圖對比判斷發呆，並實施超時與累積超時重巡邏。
 */

module.exports = {
    run: function (context) {
        // --- 1. 核心上下文與工具載入 ---
        var rootDir = context.rootDir;
        var storage = context.storage;
        var appendLog = context.appendLog || console.log;

        // 統一路徑管理 (符合 PathResolver 與打包隔離規範)
        var BASE_PATH = files.join(rootDir, "Images/");
        if (BASE_PATH.indexOf("/project/") == -1 && (BASE_PATH.indexOf("assets://") !== -1 || BASE_PATH.indexOf("/com.noname.services/") !== -1)) {
            BASE_PATH = BASE_PATH.replace("/files/", "/files/project/");
        }
        if (!BASE_PATH.endsWith("/")) BASE_PATH += "/";

        var CommonUtils = require("../../Utils/CommonUtils.js");
        CommonUtils.init(context);

        // --- 2. 任務自定義設定讀取 (範例) ---
        // 建議提供彈性的預設值與本地存儲同步
        var MAX_LIMIT = storage.get("Template_MaxLimit", 5); // 範例上限次數
        var RETURN_KAFRA_DONE = storage.get("Template_ReturnKafra", false); // 結束是否回城
        var DEATH_LIMIT = storage.get("Template_DeathMax", 3); // 死亡復活熔斷上限

        appendLog("🎯 [任務配置] 領獎/執行上限: " + MAX_LIMIT + " 次");
        appendLog("💀 [任務配置] 復活熔斷上限: " + (DEATH_LIMIT > 0 ? DEATH_LIMIT + " 次" : "不限制"));

        // --- 3. 狀態機與監控變數初始化 ---
        var SCRIPT_STATE = "CHECK_MAIN"; // 起始狀態
        var lastMovingTime = Date.now();  // 上次移動偵測時間
        var lastLogTime = 0;             // 節流日誌輸出計時
        var actionCount = 0;             // 任務完成/成功計數
        var retryCount = 0;              // 單狀態重試計數
        var deathCount = 0;              // 角色復活次數
        var checkCaseFailCount = 0;      // 狀態檢索連續失敗次數
        var cumulativeIdleMs = 0;        // 累積發呆毫秒數 (小怪干擾巡路/靜止交替時的終極防護)
        var lastCheckTime = Date.now();  // 移動監控 Tick 差值計時

        // 初始化 CheckCase 狀態
        CommonUtils.CheckCase = false;

        appendLog("🚀 任務模組啟動成功，進入執行迴圈...");

        try {
            while (true) {
                // ⚠️ 暫停攔截：在每次大循環或關鍵耗時前，強制檢查暫停
                if (context.checkPause) context.checkPause();

                // 📸 獲取縮放後的 506x900 找圖專用截圖
                var screen = CommonUtils.getResizedScreen();
                if (!screen) {
                    sleep(400);
                    continue;
                }

                // 💥 死亡偵測與自動復活 (整合復活熔斷機制，防止野外無限重試)
                if (CommonUtils.autoResurrect(screen)) {
                    if (DEATH_LIMIT > 0) {
                        deathCount++;
                        appendLog("⚠️ [偵測死亡] 角色已死亡並已觸發自動復活！當前復活次數: " + deathCount + " / " + DEATH_LIMIT, true);
                        if (deathCount >= DEATH_LIMIT) {
                            appendLog("❌ [熔斷保護] 連續死亡次數已達上限 (" + DEATH_LIMIT + " 次)，為避免無意義送頭，強制終止任務！", true);
                            screen.recycle();
                            return; // 終止任務，讓 TaskRunner 調度下一個角色
                        }
                    } else {
                        appendLog("⚠️ [偵測死亡] 角色已死亡並已觸發自動復活！(當前死亡上限已關閉)");
                    }
                    SCRIPT_STATE = "CHECK_MAIN"; // 復活後重設狀態回到安全點
                    screen.recycle();
                    sleep(300);
                    continue;
                }

                // ==========================================
                // 🔍 【核心機制一】CheckCase 狀態監測與自我修復邏輯
                // ==========================================
                if (CommonUtils.CheckCase) {
                    appendLog("🔍 [CheckCase] 流程偵測異常，重新確認畫面與當前位置...");

                    // Case_Check 會在畫面上逐一比對關鍵特徵圖，回傳匹配到的狀態
                    var fallbackState = CommonUtils.Case_Check(screen, {
                        "CHECK_MAIN": ["Main_Screen.png", "Btn_Main_Menu.png"],       // 主畫面特徵
                        "OPEN_INTERFACE": ["Btn_Blood_Moon.png"],                      // 玩法/日常介面入口
                        "NAVIGATING": ["Btn_BattleON.png"],                             // 巡路或戰鬥中
                        "DOING_TASK": ["Task_Btn_Interact.png"]                         // 任務互動中
                    });

                    if (fallbackState) {
                        appendLog("🔄 [CheckCase] 成功識別畫面！狀態自動切換為: " + fallbackState);
                        SCRIPT_STATE = fallbackState;
                        CommonUtils.CheckCase = false;
                        retryCount = 0;
                        checkCaseFailCount = 0;
                    } else {
                        checkCaseFailCount++;
                        appendLog("⚠️ [CheckCase] 無法辨識當前畫面 (第 " + checkCaseFailCount + " / 3 次)，執行盲點返回...");

                        if (checkCaseFailCount >= 3) {
                            appendLog("🚨 [CheckCase] 連續辨識失敗達上限，懷疑卡在死胡同或異常副本，啟動強制回城！", true);
                            // ==========================================
                            // 🔍 【核心機制三】卡圖/野外脫困重置：調用 BackToKafra 回城
                            // ==========================================
                            CommonUtils.backToKafra();
                            SCRIPT_STATE = "CHECK_MAIN";
                            CommonUtils.CheckCase = false;
                            retryCount = 0;
                            checkCaseFailCount = 0;
                        } else {
                            // 嘗試點擊盲點（例如右下角/空白處）嘗試關閉未知的阻擋彈窗
                            CommonUtils.multiClick(10, 1592, 3, 300, "盲點彈窗清除");
                            CommonUtils.CheckCase = false;
                        }
                    }

                    // 完成 CheckCase 處理，釋放截圖資源並重進迴圈
                    screen.recycle();
                    sleep(200);
                    continue;
                }

                // ==========================================
                // 🔄 任務狀態機運行區 (State Machine)
                // ==========================================
                switch (SCRIPT_STATE) {

                    // ==========================================
                    // 🔍 【核心機制二】任務前置連接：回主畫面
                    // ==========================================
                    case "CHECK_MAIN":
                        appendLog("🏠 [狀態] CHECK_MAIN：嘗試確保返回主畫面...");
                        if (CommonUtils.returnToMainScreen()) {
                            appendLog("✅ 成功抵達主畫面，進入 START_TASK 流程");
                            SCRIPT_STATE = "START_TASK";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 3) {
                                appendLog("🚨 無法正常返回主畫面，強制觸發回城以修復狀態", true);
                                SCRIPT_STATE = "FORCE_RESET_LOCATION";
                                retryCount = 0;
                            }
                        }
                        break;

                    case "START_TASK":
                        appendLog("👉 [狀態] START_TASK：確保主畫面並展開玩法面板");
                        if (!CommonUtils.openGameplayPanel(screen)) {
                            appendLog("⚠️ 未成功在主畫面或點擊玩法按鈕失敗，返回 CHECK_MAIN 重試...");
                            SCRIPT_STATE = "CHECK_MAIN";
                            break;
                        }
                        // 轉入打開介面檢測
                        SCRIPT_STATE = "OPEN_INTERFACE";
                        retryCount = 0;
                        break;

                    case "OPEN_INTERFACE":
                        appendLog("👉 [狀態] OPEN_INTERFACE：定位任務按鈕...");
                        // 範例：尋找目標任務的按鈕 (請替換為實際新任務的圖像按鈕，如 "Btn_Task_Icon.png")
                        var btnTask = CommonUtils.findImagePos(screen, "Btn_Blood_Moon.png");

                        if (btnTask) {
                            // 💡 智慧完成度跳過邏輯範例：
                            // 尋找此任務是否已達完成上限的圖標 (如 "Ico_Times_3of3.png")，利用相對偏移 region 縮小範圍，精準不誤判
                            var checkRegion = [btnTask.x, btnTask.y + 120, 120, 50];
                            if (CommonUtils.isImageVisible(screen, "Ico_Times_3of3.png", 0.9, checkRegion)) {
                                appendLog("ℹ️ [自動跳過] 偵測到此任務已完成 (3/3)，無需重複挑戰，準備安全退出...");
                                SCRIPT_STATE = "TASK_FINISHED";
                                break;
                            }

                            // 執行點擊進入該任務子選單/關卡
                            CommonUtils.offsetClick(btnTask.centerX, btnTask.centerY, "進入任務選單");
                            sleep(1000);
                            SCRIPT_STATE = "TRIGGER_NAVIGATION";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 5) {
                                appendLog("🚨 找不到任務介面按鈕，可能發生延遲，觸發 CheckCase");
                                CommonUtils.CheckCase = true;
                            }
                        }
                        break;

                    case "TRIGGER_NAVIGATION":
                        appendLog("👉 [狀態] TRIGGER_NAVIGATION：觸發自動巡路...");
                        // 範例：點擊前往或特徵地圖點來啟動巡路 (如 "BM_Btn_Proceed.png" 或關卡地標)
                        var btnProceed = CommonUtils.findImagePos(screen, "BM_Btn_Proceed.png");
                        if (btnProceed) {
                            CommonUtils.offsetClick(btnProceed.centerX, btnProceed.centerY, "前往任務場景");
                            sleep(1500);

                            // 重置移動監控的變數與時間戳，防止把過圖時間算入發呆
                            lastMovingTime = Date.now();
                            lastCheckTime = Date.now();
                            cumulativeIdleMs = 0;
                            CommonUtils.resetMovingCheck(); // 必須重置共通小地圖緩存

                            SCRIPT_STATE = "NAVIGATING";
                            retryCount = 0;
                        } else {
                            retryCount++;
                            if (retryCount >= 5) {
                                appendLog("🚨 找不到前往/開始巡路按鈕，回退主畫面重試");
                                SCRIPT_STATE = "CHECK_MAIN";
                                retryCount = 0;
                            }
                        }
                        break;

                    // ==========================================
                    // 🔍 【核心機制四】巡路驗證與移動監控邏輯 (NAVIGATING)
                    // ==========================================
                    case "NAVIGATING":
                        // 關閉可能擋在路上的各種隨機/廣告彈窗
                        CommonUtils.closeGenericAds(screen);

                        var nowTick = Date.now();
                        var tickMs = nowTick - lastCheckTime;
                        lastCheckTime = nowTick;

                        // A. 過圖加載中偵測：排除 Loading 畫面，避免發呆誤判
                        if (CommonUtils.isLoading && CommonUtils.isLoading(screen)) {
                            lastMovingTime = nowTick; // 加載中不計算發呆時間
                            if (nowTick - lastLogTime >= 1500) {
                                appendLog("⏳ 畫面讀取中，暫停發呆判定...");
                                lastLogTime = nowTick;
                            }
                        } else {
                            // B. 利用小地圖特徵動態判定角色是否真正移動
                            var isMoving = CommonUtils.checkIsMoving(screen);

                            if (isMoving) {
                                lastMovingTime = nowTick; // 正在移動，重置最後移動時間
                                cumulativeIdleMs = 0;     // 重置累積發呆時間
                                if (nowTick - lastLogTime >= 1500) {
                                    appendLog("🏃 角色正在尋路移動中...");
                                    lastLogTime = nowTick;
                                }
                            } else {
                                // 靜止狀態：累加時間
                                cumulativeIdleMs += tickMs;
                                var idleSec = Math.floor((nowTick - lastMovingTime) / 1000);
                                if (nowTick - lastLogTime >= 1500) {
                                    appendLog("⏳ 角色靜止中: " + idleSec + " 秒 (累積靜止: " + Math.floor(cumulativeIdleMs / 1000) + " 秒)");
                                    lastLogTime = nowTick;
                                }

                                // 1. 單次發呆超時 (例如發呆達 5 秒，代表尋路中斷或撞牆)
                                if (idleSec >= 5) {
                                    retryCount++;
                                    appendLog("🛑 [防卡死] 單次發呆超時！嘗試次數: " + retryCount + " / 2");
                                    if (retryCount >= 2) {
                                        appendLog("🚨 [防卡死] 達到自動巡路重試上限，觸發 CheckCase");
                                        CommonUtils.CheckCase = true;
                                        SCRIPT_STATE = "CHECK_MAIN";
                                        retryCount = 0;
                                    } else {
                                        // 嘗試重新觸發尋路（例如重新點擊任務懸浮框或重新執行狀態）
                                        appendLog("🔄 嘗試回退 START_TASK 重新觸發巡路...");
                                        SCRIPT_STATE = "START_TASK";
                                    }
                                    lastMovingTime = nowTick;
                                    cumulativeIdleMs = 0;
                                    screen.recycle();
                                    continue;
                                }
                            }

                            // 2. 累積發呆超時 (小怪干擾使 isMoving/靜止反覆切換，但實際上一直卡在原地發呆累積達 15 秒)
                            if (cumulativeIdleMs >= 15000) {
                                appendLog("🚨 [防卡死] 累積靜止發呆達 15 秒上限，強制判定卡死，觸發 CheckCase！", true);
                                CommonUtils.CheckCase = true;
                                SCRIPT_STATE = "CHECK_MAIN";
                                retryCount = 0;
                                cumulativeIdleMs = 0;
                                lastMovingTime = nowTick;
                                screen.recycle();
                                continue;
                            }
                        }

                        // C. 目的地抵達特徵判斷 (範例：畫面上出現了戰鬥或交互按鈕，如 "Btn_BattleON.png")
                        if (CommonUtils.isImageVisible(screen, "Btn_BattleON.png")) {
                            appendLog("⚔️ 抵達目的地，進入任務執行階段！");
                            retryCount = 0;
                            cumulativeIdleMs = 0;
                            SCRIPT_STATE = "DOING_TASK";
                        }
                        break;

                    case "DOING_TASK":
                        // 排除並關閉可能出現的彈窗
                        CommonUtils.closeGenericAds(screen);

                        // 判斷是否達到任務上限
                        if (actionCount >= MAX_LIMIT) {
                            appendLog("🎉 [任務達成] 已完成設定的上限次數 " + MAX_LIMIT + " 次！");
                            SCRIPT_STATE = "TASK_FINISHED";
                            break;
                        }

                        // 範例：尋找並點擊任務專屬交互點 (如 "Task_Btn_Interact.png")
                        var btnInteract = CommonUtils.findImagePos(screen, "Task_Btn_Interact.png");
                        if (btnInteract) {
                            CommonUtils.offsetClick(btnInteract.centerX, btnInteract.centerY, "領獎/對話/交互");
                            sleep(3000); // 依據動作耗時，給予足夠延遲

                            CommonUtils.returnToMainScreen(); // 交互完成點擊盲點或返回
                            actionCount++;
                            deathCount = 0; // 成功進展任務，重置累積死亡計數
                            appendLog("🎁 [執行進度] 當前進度: " + actionCount + " / " + MAX_LIMIT);

                            if (actionCount < MAX_LIMIT) {
                                sleep(5000); // 等待下次事件刷出的間隔 (例如紅月防回跳)
                            }
                        } else {
                            // 暫無交互點，等待刷新
                            sleep(1000);
                        }
                        break;

                    // ==========================================
                    // 🔍 【核心機制三】地圖異常脫困：卡普拉安全回城重置
                    // ==========================================
                    case "FORCE_RESET_LOCATION":
                        appendLog("🗺️ [安全機制] 嘗試返回卡普拉主城安全區重置定位...");
                        if (CommonUtils.backToKafra()) {
                            appendLog("✅ 回城重置定位成功！");
                            retryCount = 0;
                        } else {
                            appendLog("⚠️ 回城失敗或超時，直接返回 CHECK_MAIN");
                        }
                        SCRIPT_STATE = "CHECK_MAIN";
                        break;

                    // ==========================================
                    // 🔍 【核心機制二】任務結束後置連接：回主畫面/回城安全區
                    // ==========================================
                    case "TASK_FINISHED":
                        appendLog("🎉 [狀態] TASK_FINISHED：任務執行結束，清理收尾...");

                        // 根據偏好設定，執行回城安全區，避免在野外掛機發呆被怪咬死
                        if (RETURN_KAFRA_DONE) {
                            appendLog("🗺️ [配置生效] 開啟結束自動回城，呼叫 backToKafra...");
                            CommonUtils.backToKafra();
                        }

                        // 確保將角色帶回乾淨的主畫面，保障下一項每日任務的順利銜接
                        CommonUtils.returnToMainScreen();
                        appendLog("👋 任務完全結束，安全關閉並釋放資源！");

                        screen.recycle(); // 釋放當前截圖
                        return; // 💥 退出 run 函數，順利交付下一模組
                }

                // 保持良好內存管理習慣，每次循環結束必須回收截圖！
                if (screen) screen.recycle();
                sleep(200); // 核心休眠 Tick，防止 CPU 空轉
            }
        } catch (e) {
            // 警報型日誌，傳入 true 在 console.log 中強制打印，便於除錯
            appendLog("❌ [崩潰保護] 任務執行中發生致命異常: " + e.message, true);
        }
    }
};
