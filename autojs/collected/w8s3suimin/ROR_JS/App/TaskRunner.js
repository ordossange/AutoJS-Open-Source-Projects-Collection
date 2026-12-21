// ==========================================
// RO: Rebirth 主控調度腳本 (TaskRunner.js)
// 負責依次呼叫各個子任務
// ==========================================

// --- 路徑與環境解析 ---
// 💡 PathResolver 是唯一的路徑來源，TaskRunner 不再自行修正 rootDir
var _PathResolver;
try {
    var _mySource = "";
    try { _mySource = engines.myEngine().source.toString(); } catch (e) { }
    if (_mySource && _mySource.indexOf("/hotfix/") !== -1) {
        var _baseDir = context.getFilesDir().getAbsolutePath();
        _PathResolver = require(_baseDir + "/hotfix/Utils/PathResolver.js");
    } else {
        _PathResolver = require("./Utils/PathResolver.js");
    }
} catch (e) {
    try { _PathResolver = require("../Utils/PathResolver.js"); } catch (e2) { }
}
var rootDir = (_PathResolver && _PathResolver.rootDir) || files.path("./");
if (!rootDir.endsWith("/")) rootDir += "/";

var _isApkMode = (_PathResolver && _PathResolver.isApk) || false;
var configPath = (_PathResolver && _PathResolver.configPath) || (rootDir + "Config/Settings.json");
var accPath = (_PathResolver && _PathResolver.accountListPath) || (rootDir + "Config/AccountList.json");

log("🔍 [TaskRunner] rootDir: " + rootDir);
log("🔍 [TaskRunner] accPath: " + accPath);
log("🔍 [TaskRunner] configPath: " + configPath);

// 判斷是否為橫屏任務 (如限時活動模式 / 積木大作戰)
var execArgs = (typeof engines !== "undefined" && engines.myEngine && engines.myEngine().execArgv) ? engines.myEngine().execArgv : {};
var isLandscapeCapture = false;
if (execArgs.mode !== undefined) {
    isLandscapeCapture = (Number(execArgs.mode) === 3);
} else {
    try {
        if (files.exists(configPath)) {
            var _cfg = JSON.parse(files.read(configPath));
            if (_cfg && (Number(_cfg["Main_Task_Mode"]) === 3 || _cfg["Task_TimedEvent"] === true)) {
                isLandscapeCapture = true;
            }
        }
    } catch (e) { }
}

log("🔍 [TaskRunner] 截圖模式: " + (isLandscapeCapture ? "橫屏 (true)" : "直屏 (false)"));

// ==========================================
// 權限初始化
// ==========================================
var PermissionHandler;
try {
    PermissionHandler = require(rootDir + "Utils/PermissionHandler.js");
} catch (e) {
    try { PermissionHandler = require("./Utils/PermissionHandler.js"); } catch (e2) { }
}

if (PermissionHandler && typeof PermissionHandler.requestScreenCaptureAuto === "function") {
    if (!PermissionHandler.requestScreenCaptureAuto(isLandscapeCapture)) {
        toastLog("請求截圖權限失敗 (自動)");
        exit();
    }
} else {
    if (!requestScreenCapture(isLandscapeCapture)) {
        toastLog("請求截圖權限失敗");
        exit();
    }
}

var storage = {
    load: function () {
        var data = null;
        if (files.exists(configPath)) {
            try { data = JSON.parse(files.read(configPath)); } catch (e) { data = null; }
        }
        if (!data && files.exists(configPath + ".bak")) {
            try { data = JSON.parse(files.read(configPath + ".bak")); } catch (e) { data = null; }
        }
        return data || {};
    },
    save: function (obj) {
        var bakFile = configPath + ".bak";
        var tmpFile = configPath + ".tmp";
        try {
            var content = JSON.stringify(obj, null, 4);
            files.write(tmpFile, content);
            var javaTmp = new java.io.File(tmpFile);
            var javaFile = new java.io.File(configPath);
            var renamed = false;
            if (javaTmp.exists() && javaTmp.length() > 0) {
                if (javaFile.exists()) {
                    var javaBak = new java.io.File(bakFile);
                    if (javaBak.exists()) javaBak.delete();
                    javaFile.renameTo(javaBak);
                }
                renamed = javaTmp.renameTo(javaFile);
            }
            if (!renamed) {
                files.write(configPath, content);
            }
        } catch (e) {
            console.error("[TaskRunner] 寫入設定失敗: " + e);
            try { files.write(configPath, JSON.stringify(obj, null, 4)); } catch (e2) { }
        }
    },
    get: function (key, defVal) {
        var d = this.load();
        return d[key] !== undefined ? d[key] : defVal;
    },
    put: function (key, val) {
        var d = this.load();
        d[key] = val;
        this.save(d);
    }
};

var _lastHeartbeatTime = 0;
var _networkErrorCount = 0; // 連續網路錯誤計數器

function _sendHeartbeatIfNeeded(force, overrideTaskName, isPaused) {
    var now = new Date().getTime();
    if (force || now - _lastHeartbeatTime > 150000) { // 2.5 minutes
        _lastHeartbeatTime = now;
        
        // 擷取當前狀態
        var acc = typeof currentAccountName !== "undefined" ? currentAccountName : null;
        var srv = null;
        var slot = null;
        if (typeof currentCharObj !== "undefined" && currentCharObj) {
            srv = currentCharObj.serverName;
            slot = currentCharObj.charIndex;
        } else if (typeof selectedChars !== "undefined" && selectedChars.length === 0) {
            srv = "單角色";
            slot = 0;
        }
        var taskStr = overrideTaskName || (typeof currentTaskString !== "undefined" ? currentTaskString : "閒置中");
        
        threads.start(function() {
            try {
                var SupabaseAPI = require(rootDir + "Utils/SupabaseAPI.js");
                var authCode = storage.get("Auth_Code", "");
                var deviceId = SupabaseAPI.getDeviceId();
                var res = SupabaseAPI.sendHeartbeat(authCode, deviceId, acc, srv, slot, taskStr, isPaused === true);
                
                if (res === "force_logout") {
                    appendLog("⚠️ 收到強制登出指令 (可能超用或到期)，正在強制停止腳本...", true);
                    engines.myEngine().forceStop();
                } else if (res === "network_error") {
                    _networkErrorCount++;
                    appendLog("⚠️ 伺服器連線異常 (" + _networkErrorCount + "/4)，腳本繼續執行，將於下次心跳重試...", true);
                    if (_networkErrorCount >= 4) {
                        appendLog("❌ 連續 4 次心跳失敗，已判定為嚴重斷線，正在強制停止腳本...", true);
                        engines.myEngine().forceStop();
                    }
                } else {
                    // 成功回報，重置計數器
                    _networkErrorCount = 0;
                }
            } catch(e) {
                console.error("Heartbeat error: ", e);
            }
        });
    }
}

/**
 * 全域暫停攔截器
 * 當 UI 觸發暫停時，腳本會在此無限迴圈直到恢復
 */
function checkPause() {
    var wasPaused = false;
    while (storage.get("Global_Paused", false)) {
        if (!wasPaused) {
            wasPaused = true;
            _sendHeartbeatIfNeeded(true, null, true); // 保留原本任務名，但標記暫停
        }
        sleep(1000);
        _sendHeartbeatIfNeeded(false, null, true);
    }
    if (wasPaused) {
        _sendHeartbeatIfNeeded(true, null, false); // 解除暫停
    }
    _sendHeartbeatIfNeeded(false, null, false);
}

/**
 * 獲取腳本的絕對路徑
 * @param {string} scriptName - 腳本名稱或路徑 (如 "Tasks/MainLine.js" 或 "MainLine")
 * @returns {string|null} 腳本的完整路徑，找不到則返回 null
 */
function getScriptPath(scriptName) {
    var fileName = scriptName.endsWith(".js") ? scriptName : scriptName + ".js";
    var hasFolder = fileName.indexOf("/") >= 0 || fileName.indexOf("\\") >= 0;

    // 優先透過 PathResolver 取得路徑（統一管理，適用所有模式）
    var resolvedPath = hasFolder
        ? _PathResolver.getTaskPath(fileName.replace("Tasks/", ""))
        : _PathResolver.getTaskPath(fileName);

    if (files.exists(resolvedPath)) return resolvedPath;

    // Fallback：candidates 候選列表（開發環境備援）
    var candidates = hasFolder ? [
        rootDir + fileName,
        files.join(files.cwd(), fileName),
        files.join(files.cwd(), "ROR_JS", fileName)
    ] : [
        rootDir + "Tasks/" + fileName,
        files.join(files.cwd(), "Tasks", fileName),
        files.join(files.cwd(), "ROR_JS", "Tasks", fileName)
    ];

    for (var i = 0; i < candidates.length; i++) {
        if (files.exists(candidates[i])) return candidates[i];
    }
    return null;
}



/**
 * 載入並執行特定的子模組腳本
 * @param {string} taskName - 顯示在日誌與彈窗中的任務名稱
 * @param {string} scriptFileName - 腳本檔案名稱
 * @param {object} [extraOptions] - 傳遞給子模組的額外參數
 * @param {boolean} [isSilent] - 是否開啟靜音模式（隱藏「開始執行」與「完成」的彈窗通知）
 */
function runTask(taskName, scriptFileName, extraOptions, isSilent) {
    checkPause(); // 啟動任務前先檢查暫停
    var p = getScriptPath(scriptFileName);
    if (!p) {
        toastLog("⚠️ 找不到腳本: " + scriptFileName);
        return false;
    }
    if (p.endsWith(".js")) p = p.substring(0, p.length - 3);

    if (!isSilent) toastLog("▶ 開始執行: " + taskName);
    appendLog("執行模組: " + scriptFileName);
    updateProgress(taskName);

    var success = true;
    try {
        if (require.cache && require.cache[p + ".js"]) {
            delete require.cache[p + ".js"];
        }
        var taskModule = require(p);
        if (taskModule && typeof taskModule.run === "function") {
            var runOptions = {
                rootDir: rootDir,
                storage: storage,
                isApkMode: _isApkMode,
                configPath: configPath,
                appendLog: appendLog,
                checkPause: checkPause
            };
            // 合併額外參數
            if (extraOptions) {
                for (var key in extraOptions) {
                    runOptions[key] = extraOptions[key];
                }
            }
            var res = taskModule.run(runOptions);
            if (res === false) {
                success = false;
            }
        } else {
            appendLog("⚠️ 警告: " + scriptFileName + " 未模組化");
            success = false;
        }
    } catch (e) {
        var errorMsg = "❌ 任務 [" + taskName + "] 崩潰: " + e;
        console.error(errorMsg);
        appendLog(errorMsg, true);
        success = false;
    }
    if (success) {
        if (!isSilent) toastLog("✅ 完成指令: " + taskName);
        sleep(1000);
        return true;
    } else {
        if (!isSilent) toastLog("❌ 失敗指令: " + taskName);
        sleep(1000);
        return false;
    }
}

function appendLog(msg, isError) {
    if (typeof events !== "undefined" && events.broadcast) {
        events.broadcast.emit("append_log", msg, isError);
    }
    if (isError) {
        console.log("[TaskRunner] " + msg);
    }
}

function updateProgress(taskInfo) {
    if (taskInfo !== undefined) currentTaskString = taskInfo;
    
    var accPart = currentAccountName || "未選定";
    var charPart = "";
    if (selectedChars.length > 0 && currentCharObj) {
        charPart = currentCharObj.serverName + " - 角" + currentCharObj.charIndex;
    } else {
        charPart = "單角色";
    }
    var charInfo = accPart + " | " + charPart;
    
    if (typeof events !== "undefined" && events.broadcast) {
        events.broadcast.emit("update_progress", charInfo, currentTaskString);
    }
    
    // 狀態改變時，強制發送一次即時心跳回報進度
    _sendHeartbeatIfNeeded(true);
}


// --- 任務流程控制 ---
var RO_PACKAGE = "com.ggv.rebirth.tw";
var CommonUtils = require(rootDir + "Utils/CommonUtils.js");
CommonUtils.init({ rootDir: rootDir, storage: storage, checkPause: checkPause });

var SERVER_NAMES = ["金玉滿堂", "傾城之戰", "皇后大道", "普隆德拉", "雲之彼端", "世界之樹", "群星之海", "初心相擁", "星夢奇緣", "諸神詠嘆", "重生之境", "南門之約"];
var selectedChars = [];
var selectedAccounts = [];
var currentSettings = storage.load();

var execArgs = (typeof engines !== "undefined" && engines.myEngine && engines.myEngine().execArgv) ? engines.myEngine().execArgv : {};
var rawMode = (execArgs.mode !== undefined) ? execArgs.mode : storage.get("Main_Task_Mode", 0);
var currentMode = Number(rawMode);
var isTimedMode = (currentMode === 3 || rawMode === 3 || rawMode === "3" || storage.get("Task_TimedEvent", false) === true);

appendLog("🔍 [TaskRunner 啟動] 當前模式=" + currentMode + " (來源: " + (execArgs.mode !== undefined ? "傳參" : "Storage") + ")");

// ── 限時活動模式 (就地執行當前活動，不切換帳號、不切換角色) ──
if (isTimedMode) {
    appendLog("▶️ 進入【限時活動模式】(就地執行，不切換帳號/角色)");
    updateProgress("限時活動模式");
    var subTask = (execArgs.subTask !== undefined) ? execArgs.subTask : storage.get("TimedEvent_SubTask", 0);
    if (subTask === 0 || subTask === "0") {
        // 傳入 isSilent=true，防止 AutoJS 彈出置底 Toast 遮擋底板核取框與按鈕
        runTask("積木大作戰", "Tasks/BlockPuzzle.js", null, true);
    }
    storage.put("ProgressTemp", null);
    storage.put("ResumeMode", false);
    appendLog("🎉 限時活動模式執行完畢！");
    toastLog("🎉 限時活動模式執行完畢！");
    updateProgress("全部執行完畢");
    sleep(1000);
    exit();
}

// 1. 獲取校正後的根目錄
//var PathResolver = require("./Utils/PathResolver.js");
//var rootDir = PathResolver.rootDir;

// 2. 拼接正確的 AccountList 路徑
//var accPath = files.join(rootDir, "Config/AccountList.json");

// 統一使用這一組
if (files.exists(accPath)) {
    var accounts = JSON.parse(files.read(accPath));
    log("✅ 成功讀取帳號清單，數量: " + accounts.length);
    // ... 接下來跑 storage.get 邏輯
}


try {
    if (files.exists(accPath)) {
        var accounts = JSON.parse(files.read(accPath));
        log("✅ 成功讀取帳號清單，開始檢查勾選狀態...");

        for (var i = 0; i < accounts.length; i++) {
            var email = accounts[i];
            // 💡 這裡同步修正：使用 Email 作為 Key 讀取，最保險
            if (storage.get("Config_Acc_Login_" + email) === true) {
                selectedAccounts.push(email);
                log("📌 已加入帳號: " + email);
            }
        }
    } else {
        log("❌ 仍然找不到檔案，請確認導入端路徑: " + accPath);
    }
} catch (e) {
    log("❌ 讀取帳號過程出錯: " + e);
}

log("🎯 最終選定執行帳號數: " + selectedAccounts.length);
for (var i = 1; i <= SERVER_NAMES.length; i++) {
    for (var j = 1; j <= 3; j++) {
        if (currentSettings["Config_Char_" + i + "_" + j] === true) {
            selectedChars.push({ serverId: i, serverName: SERVER_NAMES[i - 1], charIndex: j });
        }
    }
}

// ==========================================
// 1. 遊戲狀態偵測與驗證邏輯 (優化對調判定流程)
// ==========================================
var isMainScreen = false;
var isNotice = false;
var isGameOpen = false;
var isLoginPhase = false;
var skipForceStopParam = true; // 預設使用軟啟動重開 (不強制關閉)

// 1. 優先嘗試偵測當前畫面是否為已知遊戲畫面
var screen = CommonUtils.getResizedScreen();
var hasKnownScreen = false;

if (screen) {
    try { images.save(screen, rootDir + "debug_capture.png"); } catch (e) { }
    isMainScreen = !!CommonUtils.isImageVisible(screen, "Main_Screen.png", 0.85, [0, 780, 75, 120]);
    isNotice = !!(CommonUtils.isImageVisible(screen, "Notice_Btn_Close.png", 0.85, [125, 780, 275, 120]) || CommonUtils.isImageVisible(screen, "Notice_Btn_Close2.png", 0.85, [125, 780, 275, 120]));
    var isTitle = !!CommonUtils.isImageVisible(screen, "Btn_Click_To_Play.png", 0.8, [100, 500, 300, 350]);
    var isServerList = !!CommonUtils.isImageVisible(screen, "Server_List_Title.png", 0.85, [170, 20, 150, 120]);
    var isCharSelect = !!(CommonUtils.isImageVisible(screen, "Btn_Start_Adventure.png", 0.85, [150, 750, 200, 120]) || CommonUtils.isImageVisible(screen, "Char_Btn_Delete.png", 0.85, [420, 800, 80, 80]));
    isLoginPhase = isNotice || isTitle || isServerList || isCharSelect;
    
    if (isMainScreen || isLoginPhase) {
        hasKnownScreen = true;
        isGameOpen = true; // 既能找到已知畫面，代表遊戲一定在最前台正常渲染中
        appendLog("✅ [優先找圖] 偵測已知畫面成功：已在遊戲中 (" + (isMainScreen ? "主畫面" : "登入/公告畫面") + ")");
    }
    screen.recycle();
}

// 2. 如果沒有偵測到已知畫面，才判定遊戲是否在當前視窗 (前台)
if (!hasKnownScreen) {
    appendLog("🔍 未在當前畫面識別出已知遊戲場景，開始檢查前台包名...");
    var initPkg = currentPackage();
    appendLog("🔍 當前前台包名: [" + initPkg + "]");
    
    if (initPkg !== RO_PACKAGE) {
        // 若遊戲不在當前視窗 -> 執行軟啟動 (將遊戲呼叫到前台)
        appendLog("🚀 遊戲未在當前視窗，執行軟啟動 (呼叫到前台)...");
        app.launch(RO_PACKAGE);
        sleep(3000); // 等待 3 秒以利系統切換置前與渲染
        
        // 軟啟動後，再次嘗試判定能不能找到已知畫面
        appendLog("🔍 呼叫前台後再次偵測畫面...");
        var screen2 = CommonUtils.getResizedScreen();
        if (screen2) {
            isMainScreen = !!CommonUtils.isImageVisible(screen2, "Main_Screen.png", 0.85, [0, 780, 75, 120]);
            isNotice = !!(CommonUtils.isImageVisible(screen2, "Notice_Btn_Close.png", 0.85, [125, 780, 275, 120]) || CommonUtils.isImageVisible(screen2, "Notice_Btn_Close2.png", 0.85, [125, 780, 275, 120]));
            var isTitle2 = !!CommonUtils.isImageVisible(screen2, "Btn_Click_To_Play.png", 0.8, [100, 500, 300, 350]);
            var isServerList2 = !!CommonUtils.isImageVisible(screen2, "Server_List_Title.png", 0.85, [170, 20, 150, 120]);
            var isCharSelect2 = !!(CommonUtils.isImageVisible(screen2, "Btn_Start_Adventure.png", 0.85, [150, 750, 200, 120]) || CommonUtils.isImageVisible(screen2, "Char_Btn_Delete.png", 0.85, [420, 800, 80, 80]));
            isLoginPhase = isNotice || isTitle2 || isServerList2 || isCharSelect2;
            
            if (isMainScreen || isLoginPhase) {
                isGameOpen = true;
                appendLog("✅ [軟啟動偵測] 偵測已知畫面成功：已在遊戲中 (" + (isMainScreen ? "主畫面" : "登入/公告畫面") + ")");
            } else {
                isGameOpen = false;
                appendLog("⚠️ [軟啟動偵測] 呼叫前台後仍無法辨識出已知畫面，視為未開啟狀態。");
            }
            screen2.recycle();
        } else {
            isGameOpen = false;
        }
    } else {
        // 若遊戲確實在當前視窗 (currentPackage === RO_PACKAGE)，但卻找不到已知畫面
        // 說明遊戲可能卡死、黑屏或處於異常狀態，強制關閉遊戲並重新啟動
        appendLog("🚨 遊戲已在前景，但完全無法辨識出已知畫面 (可能卡死或黑屏)，將強制關閉並重啟！", true);
        isGameOpen = false;
        skipForceStopParam = false; // 標記為需要強制關閉遊戲
    }
}

appendLog("目前狀態偵測: 遊戲開啟=" + isGameOpen + ", 主畫面=" + isMainScreen + ", 登入階段=" + (typeof isLoginPhase !== 'undefined' ? isLoginPhase : false));
updateProgress("初始化中");

// 3. 驗證角色選取 (若不在主畫面的單角色模式，則必須有角色選取)
if (!isTimedMode && !isMainScreen && selectedChars.length === 0) {
    alert("執行中止", "未選擇角色登入選項。\n（備註：除非已在遊戲主畫面，否則必須勾選角色才能執行）");
    exit();
}

var completedCharCount = 0; // 全域角色執行計數器
var justRestarted = false;   // 標記：是否剛執行過重啟

// 2. 遊戲未開啟時執行重啟
if (!isGameOpen) {
    if (storage) storage.put("Restarter_LastState", "UNKNOWN"); // 重置狀態
    runTask("遊戲重啟", "LOGIN/RO_Restarter.js", { skipForceStop: true });
    
    var lastState = storage ? storage.get("Restarter_LastState", "UNKNOWN") : "UNKNOWN";
    if (lastState !== "UNKNOWN") {
        appendLog("ℹ️ 軟啟動已成功偵測到狀態：" + lastState + "，跳過盲目等待。");
        if (lastState === "MAIN_SCREEN") {
            justRestarted = false; // 已在主畫面，若需要換角，必須執行「返回登入」
            isMainScreen = true;
            isLoginPhase = false;
        } else {
            justRestarted = true;  // 在登入/公告階段，可以跳過「返回登入」
            isMainScreen = false;
            isLoginPhase = true;
        }
    } else {
        justRestarted = true; // 預設標記已重啟
        appendLog("等待遊戲初始化 5 秒...");
        sleep(5000);
    }
} else if (typeof isLoginPhase !== 'undefined' && isLoginPhase) {
    // 遊戲已開啟，且處於登入階段 (公告、點擊開始、選角等)，標記 justRestarted 以跳過 Back_To_Login
    appendLog("ℹ️ 偵測到目前處於登入階段，將跳過「返回登入」程序");
    justRestarted = true;
}

// 檢查原生 Google 登入提示 (透過 Widget 文字偵測)
if (textMatches(/Google|登入|Sign in/).exists()) {
    if (selectedAccounts.length === 0) {
        alert("執行中止", "偵測到登入提示，但「未選擇帳號登入選項」，請勾選帳號後再執行。");
        exit();
    }
}


var progressTemp = null;
if (storage.get("ResumeMode", false)) {
    progressTemp = storage.get("ProgressTemp", null);
}

var skipSwitchingOnMain = storage.get("ResumeMode", false) &&
                         storage.get("System_Resume_SkipSwitchOnMain", false) &&
                         (typeof isMainScreen !== "undefined" ? isMainScreen : false) &&
                         progressTemp;

var resumeAccountMatched = !progressTemp || !progressTemp.account;
var resumeCharMatched = !progressTemp || !progressTemp.serverId || !progressTemp.charIndex;
var resumeTaskMatched = !progressTemp || !progressTemp.task;

var currentAccountName = null;
var currentCharObj = null;
var currentTaskString = "暫無任務";

function runTaskWithResume(taskName, scriptFileName, extraOptions, isSilent) {
    if (!resumeTaskMatched) {
        if (scriptFileName === progressTemp.task) {
            resumeTaskMatched = true;
        } else {
            return;
        }
    }
    // Update the ProgressTemp before executing!
    storage.put("ProgressTemp", {
        account: currentAccountName,
        serverId: currentCharObj ? currentCharObj.serverId : null,
        charIndex: currentCharObj ? currentCharObj.charIndex : null,
        task: scriptFileName
    });

    runTask(taskName, scriptFileName, extraOptions, isSilent);
}

if (selectedAccounts.length > 0) {
    for (var a = 0; a < selectedAccounts.length; a++) {
        var account = selectedAccounts[a];
        if (!resumeAccountMatched) {
            if (account === progressTemp.account) {
                resumeAccountMatched = true;
            } else {
                continue; // skip this account
            }
        } else {
            resumeCharMatched = true;
            resumeTaskMatched = true;
        }

        currentAccountName = account;
        storage.put("TargetAccount", account);
        toastLog("▶️ 切換至帳號: " + account);
        updateProgress();

        if (!skipSwitchingOnMain) {
            if (!justRestarted) {
                // 💡 優化：增加靜音模式避免彈窗，並可透過 storage 遠端控制開關 (預設開啟)
                var enableBackToLogin = storage.get("System_EnableBackToLogin", true);
                if (enableBackToLogin) {
                    runTask("返回登入", "LOGIN/Back_To_Login.js", null, true);
                }
            }
            runTask("換帳號", "LOGIN/Switch_Account.js");
            justRestarted = true; // 標記已在登入畫面，跳過後續第一個角色的「返回登入」
        } else {
            appendLog("ℹ️ 復原時偵測到已在主畫面，跳過帳號切換");
        }

        var isLastAccount = (a === selectedAccounts.length - 1);
        executeCharacterLoop(isLastAccount);
    }
} else {
    // 帳號頁面若沒有任何勾選的帳號，就不執行帳號登入功能
    executeCharacterLoop(true); // 沒有帳號循環，視為最後一個帳號
}

/**
 * 角色執行迴圈
 * 遍歷所有選定的角色，依次執行自動換角與主任務流程
 * @param {boolean} isLastAccount - 是否為帳號清單中的最後一個帳號（影響重啟判定）
 */
function executeCharacterLoop(isLastAccount) {
    if (selectedChars.length === 0) {
        toastLog("▶️ 單角色模式");
        executeMainTasks();
        justRestarted = false; // 任務執行完畢，標記已在遊戲中
    } else {
        for (var k = 0; k < selectedChars.length; k++) {
            var char = selectedChars[k];
            if (!resumeCharMatched) {
                if (char.serverId === progressTemp.serverId && char.charIndex === progressTemp.charIndex) {
                    resumeCharMatched = true;
                    resumeTaskMatched = !progressTemp || !progressTemp.task;
                } else {
                    continue; // skip this char
                }
            } else {
                resumeTaskMatched = true;
            }

            currentCharObj = char;
            storage.put("CurrentServerId", char.serverId);
            storage.put("CurrentCharIndex", char.charIndex);
            updateProgress();

            var maxSwitchRetries = 2; // 最大重試次數 (不包含第一次)
            var switchSuccess = false;

            for (var retry = 0; retry <= maxSwitchRetries; retry++) {
                if (!skipSwitchingOnMain) {
                    if (!justRestarted) {
                        runTask("返回登入", "LOGIN/Back_To_Login.js", null, true);
                    }
                    justRestarted = false; // 消費標記

                    switchSuccess = runTask("自動換角", "LOGIN/SwitchCharacter.js");
                } else {
                    appendLog("ℹ️ 復原時偵測到已在主畫面，跳過角色切換");
                    switchSuccess = true;
                }

                if (switchSuccess) {
                    break; // 成功則跳出重試迴圈
                }

                if (retry < maxSwitchRetries) {
                    appendLog("⚠️ [自動換角] 執行失敗 (第 " + (retry + 1) + " 次嘗試)，啟動重啟救援...", true);
                    runTask("強制重啟", "LOGIN/RO_Restarter.js");
                    justRestarted = true; // 標記已重啟，下次直接進入換角
                    appendLog("等待遊戲重新初始化 5 秒...");
                    sleep(5000);
                } else {
                    appendLog("🚨 [自動換角] 連續 " + (maxSwitchRetries + 1) + " 次執行失敗且無法救援，跳過此角色的後續任務！", true);
                }
            }

            if (!switchSuccess) {
                justRestarted = false; // 重置標記以防對下一個角色有殘留影響
                continue; // ❗ 核心解決方案：跳過當前角色，繼續執行下一個角色
            }

            var isLastCharOfAll = isLastAccount && (k === selectedChars.length - 1);
            storage.put("Is_Last_Character_Of_All", isLastCharOfAll);

            executeMainTasks();
            justRestarted = false; // 任務執行完畢，標記已在遊戲中
            skipSwitchingOnMain = false; // 重置跳過狀態，後續角色正常切換

            // --- 強制重啟邏輯 ---
            var restartThreshold = storage.get("System_RestartCount", 0);
            if (restartThreshold > 0) {
                completedCharCount++;
                appendLog("📊 目前角色執行進度: " + completedCharCount + " / " + restartThreshold);

                if (completedCharCount >= restartThreshold) {
                    var justRestartedByTask = storage.get("Task_Just_Restarted", false);
                    storage.put("Task_Just_Restarted", false); // 讀取後立刻清空狀態
                    
                    if (isLastCharOfAll) {
                        appendLog("ℹ️ 已完成所有任務，跳過最後一次強制重啟。");
                    } else if (justRestartedByTask) {
                        appendLog("ℹ️ 任務結束前剛執行過重啟，為避免連續重開，跳過此次角色進度強制重啟。");
                        completedCharCount = 0; // 重置計數器
                    } else {
                        appendLog("🔄 達到設定的角色執行數量，執行強制重啟遊戲...");
                        runTask("強制重啟", "LOGIN/RO_Restarter.js");
                        justRestarted = true; // 標記已重啟
                        appendLog("等待遊戲重新初始化 5 秒...");
                        sleep(5000);
                        completedCharCount = 0;
                    }
                }
            }
        }
    }
}

/**
 * 執行當前角色的核心日常任務清單
 * 根據 UI 勾選的狀態依序呼叫對應模組
 */
function executeMainTasks() {
    checkPause();
    if (storage.get("Task_MainQuest", false)) {
        var specialTask = storage.get("Special_Task_Selected", 0);
        if (specialTask === 1) {
            runTaskWithResume("尋寶任務", "Treasure_Hunt.js");
        } else {
            runTaskWithResume("主線任務", "MainLine.js");
        }
    } else {
        if (storage.get("Task_DailyChallenge", false) && storage.get("DailyChallenge_EnableRefresh", false)) runTaskWithResume("每日挑戰", "DailyChallenge.js", { refresh: true });
        if (storage.get("Task_Board", false)) runTaskWithResume("委託板", "CommissionBoard.js");
        if (storage.get("Task_Pet", false)) runTaskWithResume("寵物派遣", "PetExpedition.js");
        if (storage.get("Task_Dungeon", false)) runTaskWithResume("地下城", "Dungeon.js");
        if (storage.get("Task_Purchase", false)) runTaskWithResume("商會訂單", "PurchaseOrder.js");
        if (storage.get("Task_Guild", false)) runTaskWithResume("公會訂單", "GuildOrder.js");
        if (storage.get("Task_GuildTrial", false)) runTaskWithResume("公會試煉", "GuildTrial.js");
        if (resumeTaskMatched && (storage.get("Task_Guild", false) || storage.get("Task_GuildTrial", false))) {
            CommonUtils.ExitInstance();
        }
        if (storage.get("Task_Moon", false)) runTaskWithResume("紅月", "BloodMoon.js");
        if (storage.get("Task_WarCraft", false)) runTaskWithResume("獸王爭霸", "WarCraft.js");
        if (storage.get("Task_Exchange", false)) runTaskWithResume("自動交易", "Exchange.js");
        if (storage.get("Task_RewardsCollect", false)) {
            if (storage.get("Task_Mail", false)) runTaskWithResume("信件領取", "MailReward.js");
            if (storage.get("Task_DailyWelfare", false)) runTaskWithResume("每日福利", "DailyWelfare.js");
            if (storage.get("Task_DoubleJourney", false)) runTaskWithResume("雙人同行", "DoubleJourney.js");
            if (storage.get("Task_Activity", false)) runTaskWithResume("活躍度獎勵", "ActivityReward.js");
            if (storage.get("Task_RewardPass", false)) runTaskWithResume("通行證獎勵", "Reward_Pass.js");
        }
        // 新增每日挑戰領取階段：在活躍度獎勵之後再次呼叫 DailyChallenge.js，僅執行領取不刷新
        if (storage.get("Task_DailyChallenge", false)) {
            runTaskWithResume("每日挑戰(領取)", "DailyChallenge.js", { refresh: false });
        }
    }
}
storage.put("ProgressTemp", null);
storage.put("ResumeMode", false);
toastLog("🎉 全部執行完畢！");
updateProgress("全部執行完畢");

// 強制結束 TaskRunner，避免 OkHttp 的 5 分鐘 connection pool 讓腳本卡在背景不關閉
sleep(1000);
exit();
