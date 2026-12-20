// AutoJs6 / Rhino 普通脚本。不要添加 "ui" 或 "nodejs" 模式声明。
// API 依据：https://docs.autojs6.com/#/ （详细说明见同目录 README.md）

// ==================== 配置读取 ====================

function scriptDirectory() {
    let engine = engines.myEngine();
    if (typeof engine.getSourceDirectory === "function") {
        let directory = engine.getSourceDirectory();
        if (directory) return String(directory);
    }
    if (typeof __dirname !== "undefined" && __dirname) return String(__dirname);
    let directory = files.cwd();
    if (!directory) throw new Error("无法确定脚本目录，请以本地脚本文件运行");
    return String(directory);
}

function parseEnv(source) {
    let values = Object.create(null);
    String(source).replace(/^\uFEFF/, "").split(/\r?\n/).forEach(function (line) {
        let match = /^\s*(?:export\s+)?([A-Za-z_][A-Za-z0-9_]*)\s*=\s*(.*?)\s*$/.exec(line);
        if (!match) return;
        let value = match[2];
        if (value.charAt(0) === '"' || value.charAt(0) === "'") {
            let quote = value.charAt(0);
            let end = value.indexOf(quote, 1);
            if (end < 0 || !/^\s*(?:#.*)?$/.test(value.slice(end + 1))) {
                throw new Error(".env 中 " + match[1] + " 的引号格式不正确");
            }
            value = value.slice(1, end);
        } else {
            value = value.replace(/(?:^|\s+)#.*$/, "").trim();
        }
        values[match[1]] = value;
    });
    return values;
}

let envCache = null;
function getEnv(key, defaultValue) {
    if (envCache === null) {
        let path = files.join(scriptDirectory(), ".env");
        envCache = files.exists(path) ? parseEnv(files.read(path)) : Object.create(null);
    }
    // 保留原有优先级：脚本目录 .env > 进程环境 > 默认值。显式空值可禁用凭据。
    if (Object.prototype.hasOwnProperty.call(envCache, key)) return envCache[key];
    let value = null;
    if (typeof process !== "undefined" && process.env) value = process.env[key];
    if (value == null) {
        try { value = java.lang.System.getenv(key); } catch (ignored) {}
    }
    return value == null ? defaultValue : String(value);
}

function envBoolean(key, fallback) {
    let value = getEnv(key, String(fallback)).toLowerCase();
    if (value === "true" || value === "1") return true;
    if (value === "false" || value === "0") return false;
    throw new Error(".env 中 " + key + " 只能填写 true/false 或 1/0");
}

function envKeyboardCoords() {
    let coords = {};
    for (let digit = 0; digit <= 9; digit++) {
        let value = getEnv("UNLOCK_KEY_" + digit, "");
        if (!value) continue;
        let match = /^(\d+)\s*,\s*(\d+)$/.exec(value);
        if (!match) throw new Error(".env 中 UNLOCK_KEY_" + digit + " 应填写 x,y 坐标");
        coords[digit] = { x: Number(match[1]), y: Number(match[2]) };
    }
    return coords;
}

// 设备与凭据来自环境配置。键盘坐标只保存在 .env，不在源码中预设。
const ENV = {
    enableUnlock: envBoolean("ENABLE_UNLOCK", true),
    enableLock: envBoolean("ENABLE_LOCK", true),
    enableShizuku: envBoolean("ENABLE_SHIZUKU", true),
    enableConsoleShow: envBoolean("ENABLE_CONSOLE_SHOW", false),
    enableRootClose: envBoolean("ENABLE_ROOT_CLOSE", false),
    enablePush: envBoolean("ENABLE_PUSH", true),
    pushToken: getEnv("PUSH_TOKEN", ""),
    unlockPassword: getEnv("UNLOCK_PASSWORD", ""),
    unlockMethod: getEnv("UNLOCK_METHOD", "auto"),
    keyboardWidth: Number(getEnv("UNLOCK_KEYBOARD_WIDTH", "0")),
    keyboardHeight: Number(getEnv("UNLOCK_KEYBOARD_HEIGHT", "0")),
    keyboardCoords: envKeyboardCoords()
};

// ==================== 签到流程配置 ====================

const CONFIG = {
    appPackage: "com.lenovo.club.app",
    appName: "联想",
    tabText: "我的",
    closeBtnId: "iv_advertise_cancel",
    signBtnId: "img_sign",
    doSignBtnId: "img_do_sign",
    signedOpenId: "tv_signed_open",

    timeout: 8000,
    accessibilityTimeout: 15000,
    launchTimeout: 15000,
    signResultTimeout: 12000,
    globalTimeout: 120000,      // 初始化、解锁、签到；不含启动延迟
    cleanupTimeout: 15000,     // 回桌面、释放亮屏与锁屏的预算
    httpTimeout: 15000,        // 推送另外受硬截止时间约束
    pollInterval: 250,

    enableCloseApp: false,
    enableStartDelay: false,
    maxStartDelay: 180000
};

// ==================== 生命周期与等待 ====================

const STATE = {
    stage: "启动",
    phase: "idle",
    businessDeadline: 0,
    cleanupDeadline: 0,
    hardDeadline: threads.atomic(0),
    finished: threads.atomic(0),
    watchdog: null,
    touchedDevice: false,
    appLaunched: false,
    keepingAwake: false,
    consoleShown: false,
    lastAdCheck: -Infinity,
    file: null,
    channel: null,
    fileLock: null
};

function now() {
    // 单调时钟不会被网络校时、用户改时间影响。
    return Number(android.os.SystemClock.elapsedRealtime());
}

function errorText(error) {
    let message = String(error && error.message ? error.message : error);
    [ENV.unlockPassword, ENV.pushToken].forEach(function (secret) {
        if (secret) message = message.split(String(secret)).join("[已隐藏]");
    });
    return message;
}

function stage(name) {
    STATE.stage = name;
    console.log(">>> " + name);
}

function checkpoint() {
    if (STATE.phase === "business" && now() >= STATE.businessDeadline) {
        throw new Error("全局超时（当前阶段：" + STATE.stage + "）");
    }
    if (STATE.phase === "cleanup" && now() >= STATE.cleanupDeadline) {
        throw new Error("收尾超时");
    }
}

function pause(duration) {
    let end = now() + duration;
    while (now() < end) {
        checkpoint();
        sleep(Math.min(CONFIG.pollInterval, end - now()));
    }
    checkpoint();
}

function gaussianRandom(min, max) {
    let u = Math.max(Number.MIN_VALUE, Math.random());
    let v = Math.random();
    let value = Math.sqrt(-2 * Math.log(u)) * Math.cos(2 * Math.PI * v);
    return Math.max(min, Math.min(max, value * (max - min) / 6 + (min + max) / 2));
}

function randomSleep(min, max) {
    pause(Math.floor(gaussianRandom(min, max)));
}

// ID 与文本等多个条件共享一个截止时间，避免串行等待累加。
function waitUntil(probe, timeout, handleAds) {
    let end = now() + timeout;
    while (true) {
        checkpoint();
        if (handleAds && dismissAdOnce()) {
            // 关闭广告后重新取节点，避免使用旧页面节点继续点击。
        } else {
            let value = probe();
            checkpoint();
            if (value) return value;
        }
        let remaining = end - now();
        if (remaining <= 0) return null;
        pause(Math.min(CONFIG.pollInterval, remaining));
    }
}

function validateConfig() {
    ["timeout", "accessibilityTimeout", "launchTimeout", "signResultTimeout", "globalTimeout",
        "cleanupTimeout", "httpTimeout", "pollInterval"].forEach(function (key) {
        if (typeof CONFIG[key] !== "number" || !isFinite(CONFIG[key]) || CONFIG[key] <= 0) {
            throw new Error(key + " 必须为正数毫秒值");
        }
    });
    if (!/^[A-Za-z0-9_]+(?:\.[A-Za-z0-9_]+)+$/.test(CONFIG.appPackage)) {
        throw new Error("应用包名格式不正确");
    }
    if (["auto", "shizuku", "coords"].indexOf(ENV.unlockMethod) < 0) {
        throw new Error(".env 中 UNLOCK_METHOD 只能是 auto、shizuku 或 coords");
    }
    if (typeof CONFIG.maxStartDelay !== "number" || !isFinite(CONFIG.maxStartDelay) || CONFIG.maxStartDelay < 0) {
        throw new Error("maxStartDelay 必须是非负毫秒值");
    }
}

function releaseInstance() {
    try { if (STATE.fileLock) STATE.fileLock.release(); } catch (ignored) {}
    try { if (STATE.channel) STATE.channel.close(); } catch (ignored) {}
    try { if (STATE.file) STATE.file.close(); } catch (ignored) {}
    STATE.fileLock = STATE.channel = STATE.file = null;
}

function acquireInstance() {
    // 同目录共用系统文件锁，避免定时任务与手动运行互相点击。
    try {
        STATE.file = new java.io.RandomAccessFile(files.join(scriptDirectory(), ".lenovo-checkin.lock"), "rw");
        STATE.channel = STATE.file.getChannel();
        STATE.fileLock = STATE.channel.tryLock();
    } catch (error) {
        releaseInstance();
        if (String(error).indexOf("OverlappingFileLockException") >= 0) return false;
        throw new Error("无法建立运行锁，请确认脚本目录可写");
    }
    if (!STATE.fileLock) { releaseInstance(); return false; }
    return true;
}

function startWatchdog() {
    STATE.businessDeadline = now() + CONFIG.globalTimeout;
    STATE.hardDeadline.set(STATE.businessDeadline + CONFIG.cleanupTimeout + CONFIG.httpTimeout);
    STATE.phase = "business";
    STATE.watchdog = threads.start(function () {
        try {
            while (Number(STATE.finished.get()) === 0) {
                if (now() >= Number(STATE.hardDeadline.get())) {
                    // 不调用网络或 Shell，避免兜底线程自身被阻塞。
                    console.error("⏰ 已超过业务及收尾总预算，强制停止当前脚本");
                    engines.myEngine().forceStop();
                    return;
                }
                sleep(200);
            }
        } catch (ignored) {
            // 正常结束时中断此线程。
        }
    });
}

// ==================== Shizuku 与无障碍 ====================

let shizukuCache = { available: false, until: 0 };
function isShizukuAvailable() {
    if (!ENV.enableShizuku || typeof shizuku !== "function") return false;
    try {
        let snapshot = shizuku.state;
        if (snapshot && typeof snapshot.isOperational === "boolean") return snapshot.isOperational;
        if (now() < shizukuCache.until) return shizukuCache.available;
        let result = shizuku("id");
        shizukuCache.available = !!result && Number(result.code) === 0;
        shizukuCache.until = now() + (shizukuCache.available ? 10000 : 2000);
        return shizukuCache.available;
    } catch (ignored) { return false; }
}

function shellQuote(value) {
    return "'" + String(value).replace(/'/g, "'\\''") + "'";
}

function shizukuCommand(command) {
    if (!isShizukuAvailable()) return null;
    try {
        let result = shizuku(command);
        return result && Number(result.code) === 0 ? result : null;
    } catch (ignored) {
        shizukuCache.until = 0;
        return null;
    }
}

function accessibilityReady() {
    try {
        if (typeof auto.isRunning === "function") return !!auto.isRunning();
        return auto.service != null;
    } catch (ignored) { return false; }
}

function mergedAccessibilityServices(existing, packageName, component) {
    let services = String(existing).trim().split(":").filter(function (item) {
        return item && item !== "null" && item.indexOf(packageName + "/") !== 0;
    });
    services.push(component);
    return services.join(":");
}

function shizukuBootstrap() {
    if (accessibilityReady() || !isShizukuAvailable()) return;
    let myPackage = String(context.getPackageName());
    let serviceClass = "org.autojs.autojs.core.accessibility.AccessibilityServiceUsher";
    try {
        serviceClass = String(org.autojs.autojs.core.accessibility.AccessibilityServiceUsher.class.getName());
    } catch (ignored) {}
    let current = shizukuCommand("settings get secure enabled_accessibility_services");
    // 读取失败不能当空列表，否则会关闭其他应用的无障碍服务。
    if (!current || current.result == null) {
        console.warn("⚠️ 无法读取无障碍列表，请手动启用 AutoJs6 无障碍服务");
        return;
    }
    let merged = mergedAccessibilityServices(current.result, myPackage, myPackage + "/" + serviceClass);
    if (shizukuCommand("settings put secure enabled_accessibility_services " + shellQuote(merged)) &&
        shizukuCommand("settings put secure accessibility_enabled 1")) {
        console.log("已请求启用 AutoJs6 无障碍服务，等待连接");
    }
    // 本脚本不截图，无需 PROJECT_MEDIA，也无需额外授予 WRITE_SECURE_SETTINGS。
}

function prepareAccessibility() {
    stage("初始化无障碍");
    shizukuBootstrap();
    if (!accessibilityReady()) console.log("等待无障碍服务；未授权时请在 AutoJs6 中手动开启");
    // 不调用无限等待的 auto.waitFor，也不把无人值守设备主动带到系统设置页。
    if (!waitUntil(accessibilityReady, CONFIG.accessibilityTimeout, false)) {
        throw new Error("无障碍服务未就绪，请在 AutoJs6 中启用后重试");
    }
}

// ==================== 设备控制 ====================

function keyguardManager() {
    let manager = context.getSystemService(android.content.Context.KEYGUARD_SERVICE);
    if (!manager) throw new Error("无法读取 Android 锁屏状态");
    return manager;
}

function isDeviceLocked() {
    // 锁屏背后可能仍报告上一个应用的包名，不能用 currentPackage 判断。
    return !!keyguardManager().isKeyguardLocked();
}

function screenSize() {
    let width = Number(device.width), height = Number(device.height);
    if (typeof device.isScreenPortrait === "function") {
        let portrait = device.isScreenPortrait();
        if ((portrait && width > height) || (!portrait && width < height)) {
            let temp = width; width = height; height = temp;
        }
    }
    return { width: width, height: height };
}

function wakeDevice() {
    if (device.isScreenOn()) return;
    STATE.touchedDevice = true;
    try {
        if (typeof device.wakeUpIfNeeded === "function") device.wakeUpIfNeeded();
        else device.wakeUp();
    } catch (ignored) {}
    if (!waitUntil(function () { return device.isScreenOn(); }, 1200, false)) {
        shizukuCommand("input keyevent 224");
        if (!waitUntil(function () { return device.isScreenOn(); }, 1500, false)) {
            throw new Error("无法唤醒屏幕");
        }
    }
}

function validateKeyboard() {
    let size = screenSize();
    if (!(ENV.keyboardWidth > 0) || !(ENV.keyboardHeight > 0) ||
        !isFinite(ENV.keyboardWidth) || !isFinite(ENV.keyboardHeight)) {
        throw new Error("请在 .env 配置锁屏键盘分辨率与 UNLOCK_KEY_0～9 坐标");
    }
    if (size.width !== ENV.keyboardWidth || size.height !== ENV.keyboardHeight) {
        throw new Error("坐标解锁需要已校准的 " + ENV.keyboardWidth + "×" + ENV.keyboardHeight +
            " 竖屏；当前为 " + size.width + "×" + size.height);
    }
    ENV.unlockPassword.split("").forEach(function (digit) {
        let position = ENV.keyboardCoords[digit];
        if (!position || !isFinite(position.x) || !isFinite(position.y) ||
            position.x < 0 || position.x >= size.width || position.y < 0 || position.y >= size.height) {
            throw new Error("锁屏键盘坐标缺失或越界，请重新校准");
        }
    });
}

function unlockByCoords() {
    validateKeyboard();
    let digits = ENV.unlockPassword.split("");
    for (let i = 0; i < digits.length; i++) {
        checkpoint();
        if (!isDeviceLocked()) return;
        let position = ENV.keyboardCoords[digits[i]];
        if (!press(position.x, position.y, 120)) throw new Error("锁屏按键未成功执行，停止输入");
        pause(250);
    }
}

function unlockDevice() {
    stage("检查屏幕与锁屏");
    if (isDeviceLocked() && !ENV.enableUnlock) {
        throw new Error("设备仍锁定且 ENABLE_UNLOCK 已关闭，请先手动解锁");
    }
    let secure = isDeviceLocked() && keyguardManager().isKeyguardSecure();
    if (secure && !/^\d{6}$/.test(ENV.unlockPassword)) {
        throw new Error("设备仍锁定，请在 .env 配置 6 位数字 UNLOCK_PASSWORD 或先手动解锁");
    }
    wakeDevice();
    if (!isDeviceLocked()) {
        console.log("屏幕已解锁，跳过 PIN 输入");
        return;
    }
    let useShizuku = ENV.unlockMethod !== "coords" && isShizukuAvailable();
    if (secure && ENV.unlockMethod === "shizuku" && !useShizuku) throw new Error("指定的 Shizuku 解锁通道不可用");
    if (secure && !useShizuku) validateKeyboard();
    STATE.touchedDevice = true;
    let size = screenSize();
    if (!swipe(Math.round(size.width * 0.5), Math.round(size.height * 0.75),
        Math.round(size.width * 0.5), Math.round(size.height * 0.25), 350)) {
        throw new Error("未能滑动唤出锁屏键盘");
    }
    pause(1200);
    if (!isDeviceLocked()) return; // 生物识别或无密码滑动锁已解除。
    if (!secure) throw new Error("滑动后仍处于锁屏，请检查系统锁屏界面");
    if (useShizuku) {
        console.log("通过 Shizuku 输入 PIN");
        if (!shizukuCommand("input text " + shellQuote(ENV.unlockPassword))) {
            throw new Error("Shizuku 输入未成功；为避免重复输入，本次停止，请检查权限或改用 coords");
        }
    } else {
        console.log("通过已校准坐标输入 PIN");
        unlockByCoords();
    }
    // 命令成功不等于解锁成功。已尝试输入后不叠加第二组 PIN。
    if (!waitUntil(function () { return !isDeviceLocked(); }, 5000, false)) {
        throw new Error("PIN 输入后仍处于锁屏，请检查密码、输入方式和键盘布局");
    }
    console.log("🔓 已确认锁屏解除");
}

function releaseAwake() {
    if (!STATE.keepingAwake) return;
    device.cancelKeepingAwake();
    STATE.keepingAwake = false;
}

function doLockScreen() {
    if (!device.isScreenOn()) return true;
    let methods = [
        function () {
            if (!accessibilityReady()) return;
            if (typeof automator !== "undefined" && typeof automator.lockScreen === "function") automator.lockScreen();
            else if (auto.service) auto.service.performGlobalAction(8);
        },
        function () { shizukuCommand("input keyevent 223"); }, // KEYCODE_SLEEP 不会反向亮屏
        function () { keyCode(223); }
    ];
    for (let i = 0; i < methods.length; i++) {
        checkpoint();
        if (!device.isScreenOn()) return true;
        try { methods[i](); } catch (ignored) {}
        if (waitUntil(function () { return !device.isScreenOn(); }, 1200, false)) {
            console.log("🔒 已确认屏幕熄灭（是否立即锁定取决于系统锁定策略）");
            return true;
        }
    }
    throw new Error("锁屏动作后屏幕仍亮，请检查无障碍或 Shizuku 权限");
}

// ==================== 页面与点击 ====================

function appNode(selector) {
    return selector.packageName(CONFIG.appPackage).visibleToUser(true).findOnce();
}

function byAppId(resourceId) {
    let fullId = resourceId.indexOf(":id/") >= 0 ? resourceId : CONFIG.appPackage + ":id/" + resourceId;
    return appNode(id(fullId));
}

function safeClick(node, expectedPackage) {
    if (!node) return false;
    try {
        if (String(currentPackage()) !== expectedPackage || String(node.packageName()) !== expectedPackage ||
            !node.visibleToUser() || !node.enabled()) return false;
        let size = screenSize(), bounds = node.bounds();
        let left = Math.max(0, Number(bounds.left)), top = Math.max(0, Number(bounds.top));
        let right = Math.min(size.width, Number(bounds.right)), bottom = Math.min(size.height, Number(bounds.bottom));
        if (right <= left || bottom <= top) return false;
        let target = node;
        for (let depth = 0; target && depth < 5; depth++, target = target.parent()) {
            if (String(target.packageName()) !== expectedPackage || !target.enabled() || !target.visibleToUser()) break;
            if (target.clickable()) {
                try { if (target.click()) return true; } catch (ignored) {}
                break;
            }
        }
        if (String(currentPackage()) !== expectedPackage || !node.visibleToUser()) return false;
        let cx = (left + right - 1) / 2, cy = (top + bottom - 1) / 2;
        let dx = Math.min(8, (right - left - 1) / 2), dy = Math.min(8, (bottom - top - 1) / 2);
        return !!click(Math.round(gaussianRandom(cx - dx, cx + dx)), Math.round(gaussianRandom(cy - dy, cy + dy)));
    } catch (ignored) {
        return false; // 节点失效由调用方重新查找，不能把失败当成功。
    }
}

function clickWhenReady(probe, label, timeout, handleAds) {
    if (!waitUntil(function () {
        return safeClick(probe(), CONFIG.appPackage);
    }, timeout, handleAds)) throw new Error("未能点击 " + label + "（控件未就绪、失效或应用不在前台）");
}

function signPageMarker() {
    return byAppId(CONFIG.doSignBtnId) || byAppId(CONFIG.signedOpenId) ||
        appNode(textMatches(/.*(签到有礼|天延保券).*/));
}

function signedState() {
    return byAppId(CONFIG.signedOpenId) || (signPageMarker() && appNode(text("展开详情")));
}

function dismissAdOnce() {
    if (now() - STATE.lastAdCheck < 800 || String(currentPackage()) !== CONFIG.appPackage) return false;
    STATE.lastAdCheck = now();
    let node = byAppId(CONFIG.closeBtnId);
    // 文本兜底仅用于进入签到页之前，不匹配“关闭通知”等长文本或泛化“取消”。
    if (!node && !signPageMarker()) {
        let labels = /^(跳过(?:\s*\d+\s*[sS秒]?)?|稍后|下次再说|以后再说|暂不|我知道了|知道了)$/;
        node = appNode(textMatches(labels)) || appNode(descMatches(labels));
    }
    if (node && safeClick(node, CONFIG.appPackage)) {
        console.log("已关闭启动广告或提示");
        return true;
    }
    return false;
}

function readSignState() {
    if (String(currentPackage()) !== CONFIG.appPackage) return null;
    if (signedState()) return "signed";
    if (byAppId(CONFIG.doSignBtnId)) return "ready";
    return null;
}

function openSignPage() {
    stage("启动联想 App");
    STATE.touchedDevice = true;
    if (!app.launchPackage(CONFIG.appPackage) && !app.launchApp(CONFIG.appName)) {
        throw new Error("启动联想 App 失败，请确认应用已安装且包名正确");
    }
    STATE.appLaunched = true;
    if (!waitUntil(function () { return String(currentPackage()) === CONFIG.appPackage; }, CONFIG.launchTimeout, false)) {
        throw new Error("等待联想 App 进入前台超时");
    }
    stage("进入签到页面");
    if (readSignState()) return;
    // 支持恢复在 [我的] 页或签到页，不要求每次从首页开始。
    let location = waitUntil(function () {
        if (readSignState()) return "sign";
        if (byAppId(CONFIG.signBtnId)) return "mine";
        if (appNode(text(CONFIG.tabText))) return "tab";
        return null;
    }, CONFIG.timeout, true);
    if (!location) throw new Error("未找到 [我的] 或签到入口，请确认已登录并检查页面控件");
    if (location === "sign") return;
    if (location === "tab") {
        clickWhenReady(function () { return appNode(text(CONFIG.tabText)); }, "[我的]", CONFIG.timeout, true);
    }
    clickWhenReady(function () { return byAppId(CONFIG.signBtnId); }, "签到入口", CONFIG.timeout, true);
    if (!waitUntil(readSignState, CONFIG.timeout, false)) {
        throw new Error("未找到 [立即签到] 或 [展开详情]，签到页面未就绪");
    }
}

function performSign() {
    stage("检查今日签到状态");
    let current = waitUntil(readSignState, CONFIG.timeout, false);
    if (current === "signed") {
        console.info("🎉 今日已签到（已确认 [展开详情]）");
        return "already_signed";
    }
    if (current !== "ready") throw new Error("签到状态不明确");
    randomSleep(500, 1000);
    if (readSignState() === "signed") return "already_signed";
    // 签到有副作用，只尝试一次；点击前重新取节点，结果不明不重复提交。
    let button = byAppId(CONFIG.doSignBtnId);
    if (!safeClick(button, CONFIG.appPackage)) throw new Error("[立即签到] 点击失败，请检查页面");
    stage("等待签到结果");
    let popupSeen = false;
    let result = waitUntil(function () {
        if (String(currentPackage()) !== CONFIG.appPackage) return null;
        if (signedState()) return true;
        if (!popupSeen && appNode(textMatches(/.*(已连续签到|获得\s*\d+\s*天延保).*/))) {
            popupSeen = true;
            console.log("已出现签到提示，继续确认 [展开详情]");
        }
        return null;
    }, CONFIG.signResultTimeout, false);
    if (!result) throw new Error("签到结果未确认：未检测到 [展开详情]，请在 App 中核对");
    console.info("🎉 签到成功（已确认 [展开详情]）");
    return "signed";
}

// ==================== 收尾与推送 ====================

function closeAppByAccessibility(packageName) {
    app.openAppSetting(packageName);
    let settingsPackage = null;
    let button = waitUntil(function () {
        let foreground = String(currentPackage());
        if (!/^(com\.android\.settings|com\.[A-Za-z0-9_.]+\.settings)$/.test(foreground)) return null;
        settingsPackage = foreground;
        return textMatches(/^(强行停止|结束运行|强行关闭|强制停止|FORCE STOP)$/i)
            .packageName(foreground).visibleToUser(true).findOnce();
    }, 3500, false);
    if (!button) throw new Error("系统设置页未找到 [强行停止]");
    if (!button.enabled()) return;
    if (!safeClick(button, settingsPackage)) throw new Error("未能点击 [强行停止]");
    let confirm = waitUntil(function () {
        return id("android:id/button1").packageName(settingsPackage).visibleToUser(true).findOnce();
    }, 1500, false);
    if (confirm) {
        let label = String(confirm.text());
        if (!/^(强行停止|结束运行|强行关闭|强制停止|确定|确认|是|OK|FORCE STOP)$/i.test(label) ||
            !safeClick(confirm, settingsPackage)) throw new Error("强行停止确认按钮不明确或点击失败");
    }
    if (!waitUntil(function () {
        let stopped = textMatches(/^(强行停止|结束运行|强行关闭|强制停止|FORCE STOP)$/i)
            .packageName(settingsPackage).visibleToUser(true).findOnce();
        return stopped && !stopped.enabled();
    }, 1500, false)) throw new Error("未能确认应用已停止");
}

function closeApp(packageName) {
    if (isShizukuAvailable()) {
        try { if (typeof shizuku.kill === "function" && shizuku.kill(packageName)) return; } catch (ignored) {}
        if (shizukuCommand("am force-stop " + shellQuote(packageName))) return;
    }
    if (ENV.enableRootClose) {
        try {
            let result = shell("am force-stop " + shellQuote(packageName), true);
            if (result && Number(result.code) === 0) return;
        } catch (ignored) {}
    }
    closeAppByAccessibility(packageName);
}

function cleanupDevice() {
    let errors = [];
    function attempt(label, action) {
        try { action(); } catch (error) {
            let message = label + "：" + errorText(error);
            errors.push(message);
            console.warn("⚠️ " + message);
        }
    }
    if (STATE.touchedDevice) {
        if (CONFIG.enableCloseApp && STATE.appLaunched) attempt("关闭应用", function () { closeApp(CONFIG.appPackage); });
        if (STATE.appLaunched) attempt("返回桌面", function () {
            if (!home()) throw new Error("系统未接受返回桌面动作");
        });
    }
    if (STATE.consoleShown) attempt("隐藏控制台", function () { console.hide(); });
    attempt("释放亮屏保持", releaseAwake);
    if (ENV.enableLock && STATE.touchedDevice) attempt("锁屏", doLockScreen);
    return errors;
}

function escapeHtml(value) {
    return String(value).replace(/&/g, "&amp;").replace(/</g, "&lt;").replace(/>/g, "&gt;")
        .replace(/"/g, "&quot;").replace(/'/g, "&#39;").replace(/\r?\n/g, "<br/>");
}

function sendWechatNotify(title, content) {
    if (!ENV.enablePush || !ENV.pushToken || ENV.pushToken === "xxx") return;
    let remaining = Number(STATE.hardDeadline.get()) - now();
    if (remaining <= 0) return;
    let response = null;
    try {
        response = http.postJson("https://www.pushplus.plus/send", {
            token: ENV.pushToken,
            title: title,
            content: escapeHtml(errorText(content)),
            template: "html"
        }, { timeout: Math.max(1, Math.min(CONFIG.httpTimeout, remaining)), maxRetries: 0 });
        if (!response || Number(response.statusCode) < 200 || Number(response.statusCode) >= 300) {
            throw new Error("HTTP " + (response ? response.statusCode : "无响应"));
        }
        let body = response.body.json();
        if (!body || Number(body.code) !== 200) throw new Error("PushPlus 返回业务失败码 " + (body ? body.code : "空"));
        console.log("📢 异常通知已发送");
    } catch (error) {
        console.error("❌ 推送失败：" + errorText(error));
    } finally {
        try { if (response && response.body && typeof response.body.close === "function") response.body.close(); } catch (ignored) {}
    }
}

function runLenovoSign() {
    validateConfig();
    if (!acquireInstance()) {
        console.warn("已有同目录签到脚本运行，本次跳过");
        return;
    }
    let failure = null, outcome = null;
    try {
        // 退出事件不发网络请求，只释放本脚本持有的资源。
        events.on("exit", function () {
            try { releaseAwake(); } catch (ignored) {}
            releaseInstance();
        });
        if (CONFIG.enableStartDelay) {
            let delay = Math.floor(gaussianRandom(0, CONFIG.maxStartDelay));
            console.log("启动延迟 " + Math.round(delay / 1000) + " 秒");
            sleep(delay); // 延迟期间不亮屏、不输入，也不计入业务超时。
        }
        startWatchdog();
        prepareAccessibility();
        unlockDevice();
        STATE.touchedDevice = true;
        STATE.keepingAwake = true;
        device.keepScreenOn(CONFIG.globalTimeout + CONFIG.cleanupTimeout);
        if (ENV.enableConsoleShow) {
            console.show();
            STATE.consoleShown = true;
            console.setPosition(100, 100);
        }
        openSignPage();
        outcome = performSign();
    } catch (error) {
        failure = "阶段：" + STATE.stage + "\n" + errorText(error);
        console.error("❌ " + failure);
    } finally {
        STATE.phase = "cleanup";
        STATE.cleanupDeadline = now() + CONFIG.cleanupTimeout;
        // 硬截止只允许提前，不允许因业务卡顿无限顺延。
        let deadline = STATE.cleanupDeadline + CONFIG.httpTimeout;
        let oldDeadline = Number(STATE.hardDeadline.get());
        STATE.hardDeadline.set(oldDeadline > 0 ? Math.min(oldDeadline, deadline) : deadline);
        try {
            let errors = cleanupDevice();
            STATE.phase = "notify";
            STATE.hardDeadline.set(Math.min(Number(STATE.hardDeadline.get()), now() + CONFIG.httpTimeout));
            if (failure || errors.length) {
                sendWechatNotify("（平板）联想签到" + (failure ? "失败" : "收尾异常"),
                    (failure || "签到已确认，但收尾出现异常") + (errors.length ? "\n" + errors.join("\n") : ""));
            }
            console.log(">>> 执行结束：" + (failure ? "失败" : outcome || "未执行") + (errors.length ? "，收尾有异常" : ""));
        } finally {
            STATE.finished.set(1);
            if (STATE.watchdog && STATE.watchdog.isAlive()) STATE.watchdog.interrupt();
            releaseInstance();
        }
    }
}

// ==================== 启动 ====================
runLenovoSign();
