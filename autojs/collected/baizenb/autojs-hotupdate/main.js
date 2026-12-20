"ui";

// ===================== AutoJs6 远程热更新启动器 =====================
// 用法：把下面 REMOTE_JS_URL 换成你的 GitHub Raw 直链即可

// ---------- 1. 配置区（只改这一行） ----------
const REMOTE_JS_URL = "https://raw.githubusercontent.com/你的用户名/autojs-hotupdate/main/main.js?t=1";

// ---------- 2. 本地缓存路径（用应用私有目录，安卓11+不会报权限错） ----------
const CACHE_FILE = context.getExternalFilesDir(null).getAbsolutePath() + "/main_cache.js";

// ---------- 3. 全局变量 ----------
let currentEngine = null;
let isRunning = false;

// ---------- 4. 工具函数 ----------
function log(msg) {
    let line = "[" + new Date().toLocaleTimeString() + "] " + msg;
    console.log(line);
    ui.run(() => {
        try {
            ui.logText.setText(line + "\n" + ui.logText.text());
        } catch (e) {}
    });
}

// 读取远程 JS 文件字符串
function fetchRemoteScript() {
    log("🔍 正在读取远程代码: " + REMOTE_JS_URL);
    let res = http.get(REMOTE_JS_URL, { timeout: 15000 });
    if (res.statusCode !== 200) {
        throw new Error("HTTP " + res.statusCode + " - 请检查直链是否正确");
    }
    let code = res.body.string();
    log("✅ 远程代码读取成功，长度: " + code.length);
    // 缓存到本地（没网时可 fallback 用）
    try { files.write(CACHE_FILE, code); } catch (e) {}
    return code;
}

// 执行脚本代码
function executeScript(code) {
    try {
        // 停止旧引擎
        if (currentEngine) {
            try { currentEngine.forceStop(); } catch (e) {}
            sleep(500);
        }
        // 用新引擎执行（与启动器隔离）
        currentEngine = engines.execScript("远程业务脚本", code);
        isRunning = true;
        log("▶️ 业务脚本已启动");
        return true;
    } catch (e) {
        log("❌ 执行失败: " + e);
        return false;
    }
}

// 加载并执行（含异常兜底）
function loadAndRun() {
    try {
        let code = fetchRemoteScript();
        return executeScript(code);
    } catch (e) {
        log("❌ 远程读取失败: " + e);
        // 尝试用本地缓存
        if (files.exists(CACHE_FILE)) {
            log("⚠️ 尝试运行本地缓存版本");
            let cacheCode = files.read(CACHE_FILE);
            return executeScript(cacheCode);
        }
        log("❌ 本地也无缓存，无法启动");
        return false;
    }
}

// 停止业务脚本
function stopScript() {
    if (currentEngine) {
        try { currentEngine.forceStop(); } catch (e) {}
        currentEngine = null;
    }
    isRunning = false;
    log("⏹️ 业务脚本已停止");
}

// ---------- 5. UI 布局 ----------
ui.layout(
    <vertical padding="16" bg="#FFFFFF">
        <text text="🔥 远程热更新启动器" textSize="18sp" textColor="#333333" marginBottom="8" textStyle="bold"/>
        <text id="urlText" text={"远程地址:\n" + REMOTE_JS_URL} textColor="#666666" textSize="10sp" marginBottom="16"/>
        
        <button id="btnLoadRun" text="1. 加载并运行远程脚本" w="*" h="44" bg="#4CAF50" textColor="#FFFFFF" marginBottom="8"/>
        <button id="btnHotReload" text="2. 🔥 热更新重启（改代码后点这个）" w="*" h="44" bg="#FF9800" textColor="#FFFFFF" marginBottom="8"/>
        <button id="btnStop" text="3. 停止业务脚本" w="*" h="44" bg="#9C27B0" textColor="#FFFFFF" marginBottom="8"/>
        <button id="btnRunCache" text="4. 运行本地缓存（无网用）" w="*" h="40" bg="#607D8B" textColor="#FFFFFF" marginBottom="8"/>
        
        <horizontal marginBottom="8">
            <button id="btnHide" text="隐藏" w="0" h="40" layout_weight="1" bg="#9E9E9E" textColor="#FFFFFF" marginRight="4"/>
            <button id="btnExit" text="退出" w="0" h="40" layout_weight="1" bg="#F44336" textColor="#FFFFFF"/>
        </horizontal>
        
        <text text="运行日志:" textColor="#333333" textSize="12sp" marginTop="8"/>
        <scroll h="120">
            <text id="logText" text="就绪..." textColor="#999999" textSize="10sp"/>
        </scroll>
    </vertical>
);

// ---------- 6. 事件绑定 ----------
ui.btnLoadRun.click(() => {
    threads.start(() => {
        toast("正在加载远程脚本...");
        if (loadAndRun()) {
            toast("✅ 远程脚本启动成功");
        } else {
            toast("❌ 启动失败，请查看日志");
        }
    });
});

// 🔥 核心：热更新（改完 GitHub 上的 main.js 后点这个）
ui.btnHotReload.click(() => {
    threads.start(() => {
        log("=== 🔥 开始热更新 ===");
        if (loadAndRun()) {
            toast("🔥 热更新成功！");
        } else {
            toast("❌ 热更新失败");
        }
    });
});

ui.btnStop.click(() => {
    stopScript();
    toast("已停止");
});

ui.btnRunCache.click(() => {
    threads.start(() => {
        if (!files.exists(CACHE_FILE)) {
            toast("本地无缓存，请先联网加载");
            return;
        }
        executeScript(files.read(CACHE_FILE));
        toast("已运行本地缓存");
    });
});

ui.btnHide.click(() => {
    ui.hide();
    toast("已隐藏，启动器后台运行");
});

ui.btnExit.click(() => {
    stopScript();
    ui.finish();
});

// ---------- 7. 初始化 ----------
log("热更新启动器加载完成");
log("缓存目录: " + CACHE_FILE);
toast("首次使用请点『加载并运行远程脚本』");
