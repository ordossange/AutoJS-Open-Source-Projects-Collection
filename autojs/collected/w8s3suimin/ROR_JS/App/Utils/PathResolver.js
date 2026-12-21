// ==========================================
// PathResolver.js — 統一路徑管理模組
// 所有腳本的路徑操作都應透過此模組取得，禁止各自拼接路徑
// ==========================================

var _PathResolver = (function () {
    // ── 1. 根目錄解析 ──
    // CWD 在 files/project/，腳本都在這裡
    // 注意：files.path("./") 是 CWD 的上層 (files/)，不是腳本的上層
    var _rootDir = (function() {
        var src = "";
        try { src = engines.myEngine().source.toString(); } catch (e) { }
        
        // 若執行緒的源代碼路徑包含 /hotfix/，則強制使用 hotfix 目錄作為 rootDir
        // 這是為了解決 APK 模式下，跳轉至 hotfix 腳本後，files.path("./") 依然指向舊版 project/ 的 Bug
        if (src && src.indexOf("/hotfix/") !== -1) {
            var idx = src.indexOf("/hotfix/");
            return src.substring(0, idx + 8); // 取到 /hotfix/ 結束
        }
        
        var p = files.path("./");
        if (!p.endsWith("/")) p += "/";
        return p;
    })();

    // ── 2. APK 模式判定 ──
    // source 識別符以 assets:// 開頭代表腳本打包進了 APK
    var _isApk = (function () {
        var src = "";
        try { src = engines.myEngine().source.toString(); } catch (e) { }
        return (src.indexOf("assets://") === 0 || src.indexOf("asset://") === 0);
    })();

    // ── 3. 隔離模式判定 ──
    // 不論是真 APK、Remote 執行、或其他 /data/user/0/ 環境，
    // 都需要把 Config 隔離到 getFilesDir() 避免寫入失敗
    var _isIsolatedMode = _isApk || (
        _rootDir.indexOf("/data/user/0/") !== -1 &&
        _rootDir.indexOf("SharedFolder") === -1 &&
        _rootDir.indexOf("BstSharedFolder") === -1
    );

    // APK 內腳本的 assets 根目錄（唯讀，供 engines.execScriptFile 使用）
    var _assetsBase = "assets://project/";

    // ── 4. Config 存放目錄 (可寫) ──
    // SharedFolder / APK 環境使用 getFilesDir()，避免 SharedFolder 無寫入權限
    var _dataDir = (function () {
        try {
            if (context && context.getFilesDir) {
                var p = context.getFilesDir().getAbsolutePath();
                if (!p.endsWith("/")) p += "/";
                return p;
            }
        } catch (e) { }
        return "/sdcard/ROR_JS_Data/";
    })();

    var _needIsolation = _isIsolatedMode || (_rootDir.indexOf("BstSharedFolder") !== -1 || _rootDir.indexOf("SharedFolder") !== -1);
    var _configBaseDir = _needIsolation ? _dataDir : _rootDir;
    var _hotfixDir     = _isIsolatedMode ? (_dataDir + "hotfix/") : _rootDir;

    var _configPath      = _configBaseDir + "Config/Settings.json";
    var _accountListPath = _configBaseDir + "Config/AccountList.json";
    var _configDir       = _configBaseDir + "Config/";

    // ── 5. 腳本路徑解析輔助 ──
    // 直接使用 rootDir（= files/project/）拼接腳本路徑
    // assets:// 在此版本的 execScriptFile 中不被支援，不使用
    function _resolveScriptPath(relativePath) {
        return _rootDir + relativePath;
    }

    return {
        rootDir:          _rootDir,
        isApk:            _isApk,           // 真正的 APK 打包（source 以 assets:// 開頭）
        isIsolatedMode:   _isIsolatedMode,  // 需要隔離 Config 的環境（含 APK / Remote / 私有目錄）
        configPath:      _configPath,
        accountListPath: _accountListPath,
        hotfixDir:       _hotfixDir,
        imagesDir:       _rootDir + "Images/",

        // ─── 腳本路徑取得 ───
        /** TaskRunner.js 完整路徑 */
        taskRunnerPath:  _rootDir + "TaskRunner.js",

        /** 取得 Tasks/ 目錄下的腳本完整路徑 */
        getTaskPath: function (scriptName) {
            return _resolveScriptPath("Tasks/" + scriptName);
        },
        /** 取得 LOGIN/ 目錄下的腳本完整路徑 */
        getLoginScriptPath: function (scriptName) {
            return _resolveScriptPath("LOGIN/" + scriptName);
        },
        /** 取得圖片完整路徑 */
        getImagePath: function (imgName) {
            var p = _rootDir + "Images/" + imgName;
            if (!files.exists(p)) {
                if (p.indexOf("/hotfix/") !== -1) {
                    var fallback = p.replace("/hotfix/", "/project/");
                    if (files.exists(fallback)) return fallback;
                    // 若是 assets 或某些特規機型，exists 可能無效，但 images.read 讀得到，這裡作為最後手段直接回傳 fallback
                    return fallback;
                }
                if (p.indexOf("/project/") === -1 && p.indexOf("/files/") !== -1) {
                    var apkFallback = p.replace("/files/", "/files/project/");
                    return apkFallback;
                }
            }
            return p;
        },
        /** 讀取圖片 (失敗回傳 null) */
        readImage: function (imgName) {
            try {
                var p = this.getImagePath(imgName);
                var img = images.read(p);
                if (!img && p.indexOf("/hotfix/") !== -1) {
                    // 若依然讀不到且原本是熱更新目錄，最後暴力嘗試替換為 project 目錄讀取
                    img = images.read(p.replace("/hotfix/", "/project/"));
                }
                return img;
            } catch (e) { return null; }
        },

        // ─── 目錄初始化 ───
        /**
         * 確保 Config 目錄存在，並清除被誤建成資料夾的 json 檔案。
         * 應在程式啟動時呼叫一次（FloatUI / TaskRunner 開頭）。
         */
        ensureConfigDir: function () {
            try {
                var javaConfigFile = new java.io.File(_configPath);
                var javaAccFile    = new java.io.File(_accountListPath);
                var javaConfigDir  = new java.io.File(_configDir);

                if (javaConfigFile.exists() && javaConfigFile.isDirectory()) javaConfigFile.delete();
                if (javaAccFile.exists()    && javaAccFile.isDirectory())    javaAccFile.delete();

                if (!javaConfigDir.exists()) {
                    var ok = javaConfigDir.mkdirs();
                    print("[PathResolver] Config 目錄建立 " + (ok ? "成功" : "失敗") + ": " + _configDir);
                }
            } catch (e) {
                print("[PathResolver] ensureConfigDir 異常: " + e);
            }
        }
    };
})();

module.exports = _PathResolver;
