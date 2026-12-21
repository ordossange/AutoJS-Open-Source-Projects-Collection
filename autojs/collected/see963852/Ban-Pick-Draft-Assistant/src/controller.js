// Loop control, settings and data reload.
function startLoop() {
    if (isRunning) return;
    if (!ensureLandscapeForStart()) return;
    isRunning = true;
    setBallRunningStyle(true);
    activeView = activeView || "topRank";
    showTopBar();
    showStatusText("PanPick 識別中...");
    workerThread = threads.start(function() {
        while (isRunning) {
            if (!isLandscape()) {
                stopLoop();
                dialogs.alert("方向錯誤", "請保持橫屏後再啟動 PanPick");
                break;
            }
            doRecognizeOnce();
            var steps = Math.max(1, Math.floor(dynamicLoopInterval / 100)); // OPTIMIZED: adaptive 300-600ms loop interval.
            for (var i = 0; i < steps; i++) {
                if (!isRunning) break;
                sleep(100);
            }
        }
    });
}

function stopLoop() {
    isRunning = false;
    isBusy = false;
    lineupVisible = false;
    activeView = null;
    setBallRunningStyle(false);
    hideTopBarAndResult();
    updatePanel();
    hideResultText();
}

function openSettingsMenu() {
    threads.start(function() {
        var options = [
            "切換數據/實戰模式",
            "切換精簡/詳細顯示",
            "切換顯示數量 3/5/全部",
            "指定已識別英雄分路",
            "匯入/更換 profile.json",
            "手動 Ban 英雄",
            "清空手動 Ban"
        ];
        var index = dialogs.select("BP 助手設定", options);
        if (index < 0) return;
        var action = options[index];
        if (action === "切換數據/實戰模式") {
            profile.settings.rankingMode = isDataMode() ? "practical" : "data";
            saveProfile();
            toast(isDataMode() ? "數據模式" : "實戰模式：優先會玩英雄池"); // DATA_DRIVEN: 數據驅動重構 - rankingMode 已寫入 hash，不做額外全量清 cache。
        } else if (action === "切換精簡/詳細顯示") {
            profile.settings.resultCompact = !profile.settings.resultCompact;
            saveProfile();
            toast("推薦顯示：" + (profile.settings.resultCompact ? "精簡" : "詳細"));
        } else if (action === "切換顯示數量 3/5/全部") {
            cycleResultLimit();
            toast("顯示數量：" + resultLimitLabel());
        } else if (action === "指定已識別英雄分路") {
            configureSelectedRole();
        } else if (action === "匯入/更換 profile.json") {
            importProfileFromFile(); // FIX: allow replacing runtime profile from a validated JSON file.
        } else if (action === "手動 Ban 英雄") {
            configureManualBan();
        } else if (action === "清空手動 Ban") {
            profile.manualBans = [];
            saveProfile();
            resetRecommendationCache(); // OPTIMIZED: bans affect eligible heroes/cache key.
            toast("已清空手動 Ban");
        }
        ui.run(function() { setResultWinPosition(); }); // FIX: settings refresh keeps resultWin in the fixed safe zone.
        if (lastRecognition) scheduleRecommendationRefresh();
        else updatePanel();
    });
}

function findHeroesByQuery(query) {
    query = String(query || "").trim().toLowerCase();
    var normalized = lookupKey(query);
    return heroes.filter(function(hero) {
        return String(hero.name).toLowerCase().indexOf(query) >= 0 ||
            lookupKey(hero.name).indexOf(normalized) >= 0 ||
            String(hero.id) === query;
    }).slice(0, 30);
}

function chooseHero(title) {
    var query = dialogs.rawInput(title, "");
    if (query === null) return null;
    var matches = findHeroesByQuery(query);
    if (!matches.length) {
        toast("找不到英雄：" + query);
        return null;
    }
    var labels = matches.map(function(hero) {
        return hero.name + " / " + (ROLE_LABELS[primaryRole(hero)] || primaryRole(hero)) + " / " + hero.id;
    });
    var index = dialogs.select("選擇英雄", labels);
    if (index < 0) return null;
    return matches[index];
}

function configureSelectedRole() {
    if (!lastRecognition) {
        toast("請先識別陣容");
        return;
    }
    var sideIndex = dialogs.select("選擇陣營", ["我方", "敵方"]);
    if (sideIndex < 0) return;
    var teamKind = sideIndex === 0 ? "ally" : "enemy";
    var hits = teamKind === "ally" ? (lastRecognition.allyHits || []) : (lastRecognition.enemyHits || []);
    hits = hits.filter(function(hit) { return hit.heroId && heroById[hit.heroId]; }).slice(0, 5);
    if (!hits.length) {
        toast("暫無可設定英雄");
        return;
    }
    var heroLabels = hits.map(function(hit, index) {
        var role = slotRoleFor(teamKind, index, hit.heroId);
        return (index + 1) + ". " + heroLabel(hit.heroId) + " / " + (role ? ROLE_LABELS[role] : "未指定分路");
    });
    var heroIndex = dialogs.select(teamKind === "ally" ? "我方英雄" : "敵方英雄", heroLabels);
    if (heroIndex < 0) return;
    var roleLabels = ["未指定分路"].concat(ROLE_ORDER.map(function(role) { return ROLE_LABELS[role]; }));
    var roleIndex = dialogs.select("指定分路", roleLabels);
    if (roleIndex < 0) return;
    var nextRole = roleIndex === 0 ? null : ROLE_ORDER[roleIndex - 1];
    setSlotRole(teamKind, heroIndex, nextRole, hits[heroIndex].heroId);
    resetRecommendationCache(); // OPTIMIZED: manual lane assignment changes draft hash.
    toast(heroLabel(hits[heroIndex].heroId) + "：" + (nextRole ? ROLE_LABELS[nextRole] : "未指定分路"));
}

function configureManualBan() {
    var hero = chooseHero("輸入要 Ban 的英雄");
    if (!hero) return;
    var bans = profile.manualBans || [];
    var idx = bans.indexOf(hero.id);
    if (idx >= 0) {
        bans.splice(idx, 1);
        toast("已取消 Ban：" + hero.name);
    } else {
        bans.push(hero.id);
        toast("已加入 Ban：" + hero.name);
    }
    profile.manualBans = bans;
    saveProfile();
    resetRecommendationCache(); // OPTIMIZED: manual Ban changes eligible pool.
}

function reloadRuntimeData() {
    try {
        loadProfile();
        loadHeroData();
        loadTemplatesFromDir(TEMPLATE_DIR);
        resetRecommendationCache(); // DATA_DRIVEN: 數據驅動重構 - data reload invalidates all scoring caches.
        toast("已重載：" + heroes.length + " 英雄 / " + templates.length + " 模板");
    } catch (e) {
        toast("重載錯誤：" + e.message);
    }
}

function currentProjectVersion() {
    try {
        var meta = parseJsonText(readTextFile(files.path("./project.json")));
        return String(meta.versionName || "0.0.0");
    } catch (e) {
        return "0.0.0";
    }
}

function compareSemver(a, b) {
    var pa = String(a || "0").split(".");
    var pb = String(b || "0").split(".");
    var len = Math.max(pa.length, pb.length);
    for (var i = 0; i < len; i++) {
        var na = parseInt(pa[i] || "0", 10);
        var nb = parseInt(pb[i] || "0", 10);
        if (na > nb) return 1;
        if (na < nb) return -1;
    }
    return 0;
}

function shouldCheckUpdateNow() {
    if (!UPDATE_CONFIG || UPDATE_CONFIG.CHECK_ON_STARTUP !== true) return false;
    var days = Math.max(0, toNumber(UPDATE_CONFIG.CHECK_INTERVAL_DAYS, 1));
    var now = new Date().getTime();
    var last = toNumber(profile.settings.lastUpdateCheckAt, 0);
    return !last || now - last >= days * 24 * 60 * 60 * 1000;
}

function updateLatestReleaseUrl() {
    return "https://api.github.com/repos/" + UPDATE_CONFIG.REPO_OWNER + "/" + UPDATE_CONFIG.REPO_NAME + "/releases/latest";
}

function httpGetText(url) {
    var res = http.get(url, {
        timeout: UPDATE_CONFIG.TIMEOUT_MS,
        headers: { "Accept": "application/vnd.github+json", "User-Agent": "PanPick-AutoJS" }
    });
    if (!res || res.statusCode < 200 || res.statusCode >= 300) {
        throw new Error("網絡回應異常：" + (res ? res.statusCode : "無回應"));
    }
    return res.body.string();
}

function httpDownloadBytes(url) {
    var res = http.get(url, {
        timeout: UPDATE_CONFIG.TIMEOUT_MS,
        headers: { "User-Agent": "PanPick-AutoJS" }
    });
    if (!res || res.statusCode < 200 || res.statusCode >= 300) {
        throw new Error("下載失敗：" + (res ? res.statusCode : "無回應"));
    }
    return res.body.bytes();
}

function releaseAssetUrl(release, name) {
    var assets = release && release.assets ? release.assets : [];
    for (var i = 0; i < assets.length; i++) {
        if (assets[i].name === name) return assets[i].browser_download_url;
    }
    return null;
}

function bytesSha256(bytes) {
    var digest = java.security.MessageDigest.getInstance("SHA-256");
    var hash = digest.digest(bytes);
    var out = "";
    for (var i = 0; i < hash.length; i++) {
        var v = hash[i] & 0xff;
        if (v < 16) out += "0";
        out += v.toString(16);
    }
    return out;
}

function normalizeSha256(value) {
    return String(value || "").replace(/^sha256:/i, "").toLowerCase();
}

function publicKeyBytes() {
    var pem = String(UPDATE_CONFIG.PUBLIC_KEY_PEM || "");
    pem = pem.replace("-----BEGIN PUBLIC KEY-----", "").replace("-----END PUBLIC KEY-----", "");
    pem = pem.replace(/\s+/g, "");
    if (!pem || pem.indexOf("請替換") >= 0) throw new Error("尚未設定更新驗簽公鑰");
    return android.util.Base64.decode(pem, android.util.Base64.DEFAULT);
}

function verifySignatureText(text, signatureBase64) {
    var keySpec = new java.security.spec.X509EncodedKeySpec(publicKeyBytes());
    var keyFactory = java.security.KeyFactory.getInstance("RSA");
    var publicKey = keyFactory.generatePublic(keySpec);
    var verifier = java.security.Signature.getInstance("SHA256withRSA");
    verifier.initVerify(publicKey);
    verifier.update(new java.lang.String(String(text)).getBytes("UTF-8"));
    var signatureBytes = android.util.Base64.decode(String(signatureBase64 || ""), android.util.Base64.DEFAULT);
    return verifier.verify(signatureBytes);
}

function installApk(apkPath) {
    app.startActivity({
        action: "android.intent.action.VIEW",
        data: "file://" + apkPath,
        type: "application/vnd.android.package-archive",
        flags: ["activity_new_task"]
    });
}

function checkForUpdatesOnStartup() {
    try {
        if (!shouldCheckUpdateNow()) return;
        profile.settings.lastUpdateCheckAt = new Date().getTime();
        saveProfile();
        threads.start(function() {
            try {
                var release = parseJsonText(httpGetText(updateLatestReleaseUrl()));
                var manifestUrl = releaseAssetUrl(release, "manifest.json");
                if (!manifestUrl) return;
                var manifest = parseJsonText(httpGetText(manifestUrl));
                var localVersion = currentProjectVersion();
                if (manifest.minVersion && compareSemver(localVersion, manifest.minVersion) < 0) {
                    toast("目前版本過舊，請手動安裝最新版");
                    return;
                }
                if (compareSemver(manifest.version, localVersion) <= 0) return;
                if (dialogs.confirm("發現新版本", "目前版本：" + localVersion + "\n最新版本：" + manifest.version + "\n是否下載並安裝？")) {
                    downloadVerifyAndInstallUpdate(manifest);
                }
            } catch (e) {
                toast("更新檢查略過：" + e.message);
            }
        });
    } catch (e2) {
        toast("更新檢查略過：" + e2.message);
    }
}

function downloadVerifyAndInstallUpdate(manifest) {
    try {
        var apkUrl = manifest.apkUrl;
        var sigUrl = manifest.sigUrl || (apkUrl + ".sig");
        if (!apkUrl || !manifest.apkHash) throw new Error("manifest 缺少 apkUrl 或 apkHash");
        var apkBytes = httpDownloadBytes(apkUrl);
        var actualHash = bytesSha256(apkBytes);
        var expectedHash = normalizeSha256(manifest.apkHash);
        if (actualHash !== expectedHash) throw new Error("APK Hash 驗證失敗");
        var sigText = httpGetText(sigUrl).trim();
        if (!verifySignatureText("sha256:" + actualHash, sigText) && !verifySignatureText(actualHash, sigText)) {
            throw new Error("APK 簽名驗證失敗");
        }
        var apkPath = files.join(files.getSdcardPath(), "Download", "PanPick-" + manifest.version + ".apk");
        files.writeBytes(apkPath, apkBytes);
        toast("更新驗證完成，請確認安裝");
        installApk(apkPath);
    } catch (e) {
        toast("更新失敗：" + e.message);
    }
}

function profileImportError(data) {
    if (!data || data.version !== 1) return "缺少或不支援欄位：version";
    if (!data.settings || typeof data.settings !== "object") return "缺少必要欄位：settings";
    if (!data.players || !Array.isArray(data.players)) return "缺少必要欄位：players";
    return "";
}

function chooseJsonFilePath(startDir) {
    var current = startDir || files.getSdcardPath();
    while (true) {
        var names = files.listDir(current) || [];
        var dirs = [];
        var jsons = [];
        names.sort().forEach(function(name) {
            var path = files.join(current, name);
            if (files.isDir(path)) dirs.push("[資料夾] " + name);
            else if (/\.json$/i.test(name)) jsons.push(name);
        });
        var options = ["選擇此路徑輸入完整檔名", "上一層"].concat(dirs).concat(jsons);
        var index = dialogs.select("選擇 profile.json\n" + current, options);
        if (index < 0) return null;
        if (index === 0) {
            var typed = dialogs.rawInput("輸入 profile.json 完整路徑", current + "/profile.json");
            return typed ? String(typed) : null;
        }
        if (index === 1) {
            var parent = String(new java.io.File(current).getParent() || "");
            if (parent && parent !== current) current = parent;
            continue;
        }
        var selected = options[index];
        if (selected.indexOf("[資料夾] ") === 0) {
            current = files.join(current, selected.replace("[資料夾] ", ""));
        } else {
            return files.join(current, selected);
        }
    }
}

function importProfileFromFile() {
    try {
        var selectedPath = chooseJsonFilePath(files.getSdcardPath());
        if (!selectedPath) return;
        if (!files.exists(selectedPath)) {
            toast("找不到檔案：" + selectedPath);
            return;
        }
        var data = parseJsonText(readTextFile(selectedPath));
        var error = profileImportError(data);
        if (error) {
            toast(error);
            return;
        }
        var backupPath = PROFILE_FILE + ".bak." + new Date().getTime();
        if (files.exists(PROFILE_FILE)) files.copy(PROFILE_FILE, backupPath);
        if (files.exists(PROFILE_FILE)) files.remove(PROFILE_FILE);
        files.copy(selectedPath, PROFILE_FILE);
        loadProfile();
        resetRecommendationCache();
        toast("設定已匯入並重新載入");
    } catch (e) {
        toast("匯入失敗：" + e.message);
    }
}

function closeAll() {
    isRunning = false;
    isBusy = false;
    isRecommendationBusy = false;
    pendingRecommendationRefresh = false;
    try { if (workerThread) workerThread.interrupt(); } catch (e) {}
    workerThread = null;
    try { hideResultText(); } catch (e) {}
    try { ball.close(); } catch (e) {}
    try { textWin.close(); } catch (e) {}
    try { topBarWin.close(); } catch (e) {}
    try { resultWin.close(); } catch (e) {}
    try { releaseTemplates(); } catch (e) {}
    try { exit(); } catch (e) {}
}
