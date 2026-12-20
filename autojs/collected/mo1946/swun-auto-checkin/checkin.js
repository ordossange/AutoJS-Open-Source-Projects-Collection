/**
 * ============================================================================
 * “和合民大”自动打卡核心脚本 (checkin.js)
 * 适用环境：红米手机（澎湃 OS 3 / HyperOS 3） + AutoX.js v7（无外部 npm 依赖）
 * 建议用法：在 AutoX.js 中设置定时任务，每天 21:40 自动运行本脚本
 * ============================================================================
 */

// 不使用顶部 "auto"; 指令，避免无障碍未开启时阻塞导致无法发送兜底通知；改为在 main() 中主动检测 auto.service

// ============================================================================
// 一、顶部集中配置区（所有可变文字、超时时间、控件参数均在此处修改）
// ============================================================================
var CONFIG = {
    // -------------------- 1. 共享存储与核心脚本标识 --------------------
    STORAGE_NAME: "hhmd_auto_checkin_v1",   // 与 panel.js 必须保持一致
    SCRIPT_KEYWORD: "checkin.js",           // 用于防重复启动识别

    // -------------------- 2. 目标应用与桌面包名 --------------------
    TARGET_PACKAGE: "com.lantu.MobileCampus.swun", // 和合民大包名
    TARGET_APP_NAME: "和合民大",
    // 红米澎湃 OS 桌面包名（支持多个备用桌面包名）
    LAUNCHER_PACKAGES: [
        "com.miui.home",
        "com.mi.android.globallauncher"
    ],

    // -------------------- 3. 有效时间窗口与兜底提醒 --------------------
    START_TIME: "21:40",                    // 开始监听并允许触发的时间
    REMINDER_TIME: "22:45",                 // 兜底横幅提醒时间（只发通知，不响闹钟）
    END_TIME: "22:50",                      // 当晚截止时间
    EARLY_START_TOLERANCE_MIN: 10,          // 若定时任务提前启动（如 21:35），最多提前等待分钟数

    // -------------------- 4. 空闲监听与防打扰参数 --------------------
    IDLE_POLL_MS: 2500,                     // 亮屏时检测间隔（毫秒，低功耗）
    SCREEN_OFF_POLL_MS: 5000,               // 息屏时检测间隔（毫秒，更低功耗）
    PRE_LAUNCH_WAIT_SECONDS: 3,             // 切屏前预告倒计时（秒）
    PRE_LAUNCH_CHECK_INTERVAL_MS: 300,      // 预告期间检测用户是否切走应用的间隔（毫秒）
    PRE_LAUNCH_TOAST_TEXT: "3 秒后自动打卡，请暂时松手",
    PRE_LAUNCH_ABORT_TEXT: "检测到您正在使用其他界面，已放弃本次抢屏，继续等待空闲",

    // -------------------- 5. 通知配置（顶部横幅，不响闹钟） --------------------
    NOTIFY_CHANNEL_ID: "hhmd_checkin_silent_banner_v1",
    NOTIFY_CHANNEL_NAME: "和合民大自动打卡提醒",
    NOTIFY_VIBRATE: false,                  // 兜底/状态通知是否震动（声音已强制关闭，绝不响闹钟）
    NOTIFY_TITLES: {
        REMINDER_2245: "和合民大尚未打卡",
        LOGIN_REQUIRED: "和合民大需要重新登录",
        LOGIN_TIMEOUT: "和合民大等待登录超时",
        ALREADY_DONE_SKIP: "和合民大今日已手动打卡",
        ROUND_BUSY: "和合民大打卡网络繁忙",
        SUCCESS: "和合民大打卡成功",
        FAILED_FINAL: "和合民大自动打卡未成功",
        LAUNCH_BLOCKED: "和合民大启动受阻"
    },
    NOTIFY_BODIES: {
        REMINDER_2245: "已到 22:45 仍未打卡，请解锁并回到桌面，脚本将自动为您完成打卡（22:50 前有效）。",
        LOGIN_REQUIRED: "检测到登录状态已失效，请在 5 分钟内手动完成登录，进入首页后脚本将自动接管打卡。",
        LOGIN_TIMEOUT: "超过 5 分钟未完成登录，本次未标记已打卡，请稍后手动打卡。",
        ALREADY_DONE_SKIP: "检测到页面已显示“签到成功”，已自动跳过点击并记录今日已完成。",
        ROUND_BUSY_FMT: "本轮连续 {attempts} 次未确认签到成功，已退回桌面，{cooldownMin} 分钟后将在您空闲时自动补试（第 {round}/{maxRounds} 轮）。",
        SUCCESS: "已确认页面显示“签到成功”，今日打卡完成并已返回桌面。",
        FAILED_FINAL_FMT: "已尝试 {round} 轮仍未检测到“签到成功”，未标记今日已打卡，请手动检查！",
        DEADLINE_MISSED: "已超过 22:50 且尚未完成打卡，请尽快手动打卡。",
        LAUNCH_BLOCKED: "无法从后台拉起和合民大，请在澎湃 OS 应用权限中为 AutoX.js 开启“后台弹出界面”。"
    },

    // -------------------- 6. 流程超时与重试策略 --------------------
    APP_LAUNCH_TIMEOUT_MS: 12000,           // 等待 App 启动/热启动切入前台超时
    PAGE_DETECT_TIMEOUT_MS: 15000,          // 动态等待首页或目标页加载超时
    LOGIN_WAIT_TIMEOUT_MS: 5 * 60 * 1000,   // 掉登录时最多等待用户手动登录的时间（5 分钟）
    STEP_TRANSITION_TIMEOUT_MS: 10000,      // 第 1->2、2->3 步点击后页面跳转超时
    STEP4_PAGE_LOAD_TIMEOUT_MS: 18000,      // 第 4 步 WebView 页面加载超时（需 > 10 秒）
    GPS_SETTLE_WAIT_MS: 4000,               // 看到按钮后等待 GPS 定位稳定的缓冲时间
    GPS_LOCATING_MAX_WAIT_MS: 10000,        // 若页面显示“定位中”，最多额外等待时间
    CHECKIN_RESPONSE_WAIT_MS: 10000,        // 点击“考勤打卡”后持续观察页面响应的时间（不立刻判失败）
    RETRY_WAIT_MS: 3000,                    // 一般异常/未响应后单轮重试等待时间
    LOCATION_FAIL_EXTRA_WAIT_MS: 5000,      // 定位失败时额外多等待的时间
    MAX_ATTEMPTS_PER_ROUND: 3,              // 单轮最多重试次数
    MAX_ROUNDS_PER_NIGHT: 3,                // 高峰期整晚最多尝试轮数
    COOLDOWN_MINUTES: 5,                    // 跨轮冷却时间（分钟）

    // -------------------- 7. 掉登录与弹窗/错误关键词 --------------------
    // 掉登录识别关键词（满足其一即认为处于登录页，可按实际页面自由增减）
    LOGIN_KEYWORDS: [
        "统一身份认证",
        "账号登录",
        "忘记密码",
        "请输入密码",
        "学号登录"
    ],

    // 常见更新/公告弹窗关闭按钮文字（只放安全跳过类按钮，避免误点“立即更新”）
    POPUP_DISMISS_TEXTS: [
        "稍后更新",
        "暂不更新",
        "下次再说",
        "以后再说",
        "跳过",
        "我知道了",
        "知道了",
        "暂不",
        "关闭",
        "取消"
    ],
    // 易与页面导航栏/表单重名的弱关键词，仅在无目标控件且处于屏幕中央弹窗区域时点击
    POPUP_AMBIGUOUS_TEXTS: [
        "关闭",
        "取消"
    ],
    // 顶部标题栏/导航栏排除阈值（占屏幕高度比例，避免误点顶部“关闭”返回上一页）
    TOP_NAV_Y_RATIO: 0.14,
    // 弱关键词弹窗有效纵坐标范围（占屏幕高度比例）
    CENTER_DIALOG_MIN_Y_RATIO: 0.22,
    CENTER_DIALOG_MAX_Y_RATIO: 0.85,

    // 第 4 步可能出现的“定位中”提示文字
    GPS_LOCATING_KEYWORDS: [
        "正在定位",
        "定位中",
        "获取位置"
    ],

    // 第 4 步点击后可能出现的错误/繁忙提示关键词
    CHECKIN_ERROR_KEYWORDS: [
        "定位失败",
        "无法获取位置",
        "位置信息",
        "网络异常",
        "网络超时",
        "请求超时",
        "服务繁忙",
        "系统繁忙",
        "服务器异常",
        "请稍后",
        "失败",
        "异常"
    ],
    // 区分是否属于定位类失败的关键词
    LOCATION_ERROR_KEYWORDS: [
        "定位",
        "位置",
        "GPS"
    ],
    // 关闭第 4 步错误弹窗的按钮文字
    ERROR_POPUP_DISMISS_TEXTS: [
        "确定",
        "我知道了",
        "知道了",
        "关闭",
        "取消",
        "重试"
    ],

    // -------------------- 8. 实测精准控件参数（避坑关键） --------------------
    // 【第 1 步】首页“更多”按钮
    STEP1_MORE_TEXT: "更多",
    STEP1_MORE_CLASS: "android.widget.TextView",
    STEP1_MORE_DEPTH: 12,
    STEP1_MORE_INDEX: 11,
    // 坐标比例兜底（基于实测 1440x3200 下 bounds: 1078,925,1440,1139），避开下方其它“更多”
    STEP1_FALLBACK_REGION: {
        minXRatio: 0.65,
        maxXRatio: 1.00,
        minYRatio: 0.18,
        maxYRatio: 0.48
    },

    // 【第 2 步】应用列表“民大学工”（严禁精确 text("民大学工")）
    STEP2_APP_ID: "appId-1124",
    STEP2_APP_TEXT_CONTAINS: "民大学工",
    STEP2_APP_CLASS: "android.widget.TextView",

    // 【第 3 步】民大学工页“定位打卡”图标（同排 4 个入口共用 desc("ring")，且 clickable=false）
    STEP3_TARGET_TEXT: "定位打卡",
    STEP3_ICON_CLASS: "android.widget.Image",
    STEP3_ICON_DESC: "ring",
    STEP3_ROW_INDEX: 2,                     // 同排从左到右第 3 个（0 为起始下标）
    STEP3_ROW_MIN_COUNT: 3,                 // 兜底按同排序号选择时，该行至少应识别出的图标数量
    STEP3_ALIGN_MAX_DX_RATIO: 0.12,         // 图标与“定位打卡”文字水平中心最大偏差（占屏宽比例）
    STEP3_ALIGN_MAX_DY_RATIO: 0.15,         // 图标在“定位打卡”文字上方最大垂直距离（占屏高比例）
    STEP3_CLICK_STUCK_RETRY_MS: 3500,       // 点击后若超过该时间仍停留在第 3 步，提前重试点击

    // 【第 4 步】考勤打卡按钮与成功标志（必须限定 Button，避开底部导航栏同名项）
    STEP4_BTN_CLASS: "android.widget.Button",
    STEP4_BTN_TEXT: "考勤打卡",
    STEP4_SUCCESS_BTN_TEXT: "签到成功",
    // 除按钮文字外，兼容主内容区可能同时出现的结果提示（排除底部导航栏）
    STEP4_SUCCESS_EXTRA_TEXTS: [
        "签到成功",
        "已打卡",
        "请勿重复"
    ],
    // 底部导航栏排除阈值（占屏幕高度比例，大于该纵坐标视为底部导航栏区域）
    BOTTOM_NAV_Y_RATIO: 0.88,

    // -------------------- 9. 测试模式与调试参数 --------------------
    // 测试模式成功打卡后，是否写入“今日已完成”真实记录（默认 false，方便反复调试）
    TEST_MODE_RECORD_SUCCESS: false,
    TEST_PRE_COUNTDOWN_SECONDS: 2
};

// ============================================================================
// 二、全局状态与基础工具
// ============================================================================
importClass(android.content.Context);
importClass(android.content.Intent);
importClass(android.app.Notification);
importClass(android.app.NotificationManager);
importClass(android.app.NotificationChannel);
importClass(android.app.PendingIntent);
importClass(android.app.KeyguardManager);
importClass(android.os.PowerManager);
importClass(android.content.res.Configuration);
importClass(android.graphics.Point);
importClass(android.view.WindowManager);
importClass(android.view.Surface);
importClass(android.view.Gravity);
importClass(android.os.Build);

var storage = storages.create(CONFIG.STORAGE_NAME);
var isTestMode = detectTestMode();
var floatyBanner = null;
var notifyIdSeq = 21400;

/**
 * 识别是否由 panel.js 的“立即执行一次测试”触发
 */
function detectTestMode() {
    try {
        var argv = engines.myEngine().execArgv;
        if (argv && (argv.testMode === true || argv.testMode === "true")) {
            storage.remove("test_trigger_ts");
            return true;
        }
    } catch (e) {}

    try {
        var ts = storage.get("test_trigger_ts", 0);
        if (ts && (Date.now() - Number(ts)) < 20000) {
            storage.remove("test_trigger_ts");
            return true;
        }
    } catch (e2) {}

    return false;
}

function logInfo(msg) {
    var prefix = isTestMode ? "[打卡-测试] " : "[打卡] ";
    console.log(prefix + formatTime(new Date()) + " " + msg);
}

function logWarn(msg) {
    var prefix = isTestMode ? "[打卡-测试] " : "[打卡] ";
    console.warn(prefix + formatTime(new Date()) + " " + msg);
}

function pad2(n) {
    return n < 10 ? "0" + n : String(n);
}

function formatDate(d) {
    return d.getFullYear() + "-" + pad2(d.getMonth() + 1) + "-" + pad2(d.getDate());
}

function formatTime(d) {
    return pad2(d.getHours()) + ":" + pad2(d.getMinutes()) + ":" + pad2(d.getSeconds());
}

function formatDateTime(d) {
    return formatDate(d) + " " + formatTime(d);
}

/**
 * 解析 "HH:mm" 为当日总秒数
 */
function parseTimeToSeconds(hhmm) {
    var parts = String(hhmm).split(":");
    var h = parseInt(parts[0], 10) || 0;
    var m = parseInt(parts[1], 10) || 0;
    return h * 3600 + m * 60;
}

function getNowSecondsOfDay() {
    var d = new Date();
    return d.getHours() * 3600 + d.getMinutes() * 60 + d.getSeconds();
}

function updateLastRunStatus(statusText) {
    storage.put("last_run_time", formatDateTime(new Date()));
    storage.put("last_run_status", statusText);
}

/**
 * 防止同一时间多个 checkin.js 实例并发抢屏
 */
function ensureSingleInstance() {
    try {
        var myId = engines.myEngine().id;
        var all = engines.all();
        for (var i = 0; i < all.length; i++) {
            var eng = all[i];
            if (eng.id !== myId && String(eng.getSource()).indexOf(CONFIG.SCRIPT_KEYWORD) !== -1) {
                if (isTestMode) {
                    logWarn("测试模式：停止已有运行中的打卡实例");
                    eng.forceStop();
                    sleep(400);
                } else {
                    logInfo("已有打卡实例正在运行，本次静默退出");
                    return false;
                }
            }
        }
    } catch (e) {
        logWarn("检查并发实例异常：" + e);
    }
    return true;
}

// ============================================================================
// 三、本地共享状态读写
// ============================================================================
function isMasterEnabled() {
    return storage.get("enabled", true) === true;
}

function isCheckedInToday() {
    return storage.get("checked_in_date", "") === formatDate(new Date());
}

function markCheckedInToday(mode) {
    if (isTestMode && !CONFIG.TEST_MODE_RECORD_SUCCESS) {
        logInfo("测试模式确认成功（按配置不写入今日正式打卡标记，方便继续调试）");
        return;
    }
    var now = new Date();
    storage.put("checked_in_date", formatDate(now));
    storage.put("checked_in_time", formatTime(now));
    storage.put("checked_in_mode", mode || "auto");
    storage.remove("cooldown_until");
}

function isReminderSentToday() {
    return storage.get("reminder_sent_date", "") === formatDate(new Date());
}

function markReminderSentToday() {
    storage.put("reminder_sent_date", formatDate(new Date()));
}

function getTodayRoundCount() {
    var today = formatDate(new Date());
    if (storage.get("round_date", "") !== today) {
        return 0;
    }
    return Number(storage.get("round_count", 0)) || 0;
}

function setTodayRoundCount(count) {
    storage.put("round_date", formatDate(new Date()));
    storage.put("round_count", count);
}

// ============================================================================
// 四、系统通知（顶部横幅，强制无声、不响闹钟）与屏幕预告提示
// ============================================================================
function sendBannerNotification(title, body, openTargetApp) {
    logInfo("发送顶部通知：" + title + " | " + body);
    try {
        var nm = context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (!nm) return;

        // Android 8.0+ 创建高重要性但无声的渠道，弹出顶部横幅且绝不响闹钟
        if (Build.VERSION.SDK_INT >= 26) {
            var channel = new NotificationChannel(
                CONFIG.NOTIFY_CHANNEL_ID,
                CONFIG.NOTIFY_CHANNEL_NAME,
                NotificationManager.IMPORTANCE_HIGH
            );
            channel.setDescription("和合民大自动打卡状态与异常提醒（静音横幅）");
            channel.setSound(null, null);
            channel.enableVibration(CONFIG.NOTIFY_VIBRATE);
            channel.setShowBadge(true);
            nm.createNotificationChannel(channel);
        }

        var builder = Build.VERSION.SDK_INT >= 26
            ? new Notification.Builder(context, CONFIG.NOTIFY_CHANNEL_ID)
            : new Notification.Builder(context);

        builder.setContentTitle(String(title))
            .setContentText(String(body))
            .setStyle(new Notification.BigTextStyle().bigText(String(body)))
            .setSmallIcon(context.getApplicationInfo().icon)
            .setAutoCancel(true)
            .setWhen(java.lang.System.currentTimeMillis());

        if (Build.VERSION.SDK_INT < 26) {
            builder.setPriority(Notification.PRIORITY_HIGH);
            builder.setSound(null);
            if (!CONFIG.NOTIFY_VIBRATE) {
                builder.setDefaults(0);
            }
        }

        // 点击通知后的跳转意图（Android 12+ 必须包含 FLAG_IMMUTABLE）
        try {
            var pm = context.getPackageManager();
            var launchPkg = openTargetApp ? CONFIG.TARGET_PACKAGE : context.getPackageName();
            var intent = pm.getLaunchIntentForPackage(launchPkg);
            if (!intent) {
                intent = pm.getLaunchIntentForPackage(context.getPackageName());
            }
            if (intent) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                var flags = PendingIntent.FLAG_UPDATE_CURRENT;
                if (Build.VERSION.SDK_INT >= 23) {
                    flags = flags | 67108864; // PendingIntent.FLAG_IMMUTABLE
                }
                var pi = PendingIntent.getActivity(context, notifyIdSeq, intent, flags);
                builder.setContentIntent(pi);
            }
        } catch (piErr) {
            logWarn("构建通知 PendingIntent 忽略：" + piErr);
        }

        notifyIdSeq += 1;
        nm.notify(notifyIdSeq, builder.build());
    } catch (e) {
        logWarn("发送通知失败：" + e);
        toast(title + "：" + body);
    }
}

/**
 * 在屏幕顶部显示非阻断预告提示（有悬浮窗权限则用精致横幅，无权限则降级 toast，绝不弹权限弹窗）
 */
function showCountdownBanner(text) {
    try {
        if (floaty && floaty.checkPermission && floaty.checkPermission()) {
            if (!floatyBanner) {
                floatyBanner = floaty.rawWindow(
                    <vertical gravity="center_horizontal" padding="16">
                        <text id="tvBanner"
                            textColor="#FFFFFF"
                            textSize="15sp"
                            textStyle="bold"
                            gravity="center"
                            bg="#CC1E293B"
                            padding="16 10" />
                    </vertical>
                );
                floatyBanner.setTouchable(false);
                var size = getRealScreenSize();
                floatyBanner.setSize(size.width, -2);
                floatyBanner.setPosition(0, Math.round(size.height * 0.06));
            }
            ui.run(function () {
                if (floatyBanner && floatyBanner.tvBanner) {
                    floatyBanner.tvBanner.setText(text);
                }
            });
            return;
        }
    } catch (e) {
        logWarn("悬浮窗预告降级为 toast：" + e);
    }
    toast(text);
}

function closeCountdownBanner() {
    if (floatyBanner) {
        try {
            floatyBanner.close();
        } catch (e) {}
        floatyBanner = null;
    }
}

// ============================================================================
// 五、设备环境与防打扰条件检测
// ============================================================================
function getRealScreenSize() {
    var pt = new Point(1080, 2400);
    try {
        var wm = context.getSystemService(Context.WINDOW_SERVICE);
        if (wm) {
            wm.getDefaultDisplay().getRealSize(pt);
            return { width: pt.x, height: pt.y };
        }
    } catch (e) {}
    return {
        width: device.width || 1080,
        height: device.height || 2400
    };
}

/**
 * 是否亮屏且已解锁
 */
function isScreenOnAndUnlocked() {
    try {
        var pm = context.getSystemService(Context.POWER_SERVICE);
        var km = context.getSystemService(Context.KEYGUARD_SERVICE);
        var interactive = pm ? pm.isInteractive() : device.isScreenOn();
        var locked = km ? km.isKeyguardLocked() : false;
        return interactive && !locked;
    } catch (e) {
        logWarn("检测屏幕锁屏状态异常：" + e);
        return false;
    }
}

/**
 * 当前是否横屏（避开横屏游戏和全屏视频）
 */
function isLandscapeMode() {
    try {
        var orientation = context.getResources().getConfiguration().orientation;
        if (orientation === Configuration.ORIENTATION_LANDSCAPE) {
            return true;
        }
        var wm = context.getSystemService(Context.WINDOW_SERVICE);
        if (wm) {
            var rot = wm.getDefaultDisplay().getRotation();
            if (rot === Surface.ROTATION_90 || rot === Surface.ROTATION_270) {
                return true;
            }
        }
        var size = getRealScreenSize();
        if (size.width > size.height) {
            return true;
        }
    } catch (e) {
        logWarn("检测横屏状态异常：" + e);
    }
    return false;
}

/**
 * 当前前台包名
 */
function getForegroundPackage() {
    try {
        return currentPackage() || "";
    } catch (e) {
        return "";
    }
}

/**
 * 当前是否停留在红米系统桌面
 */
function isOnLauncher() {
    var pkg = getForegroundPackage();
    if (!pkg) return false;
    for (var i = 0; i < CONFIG.LAUNCHER_PACKAGES.length; i++) {
        if (pkg === CONFIG.LAUNCHER_PACKAGES[i]) {
            return true;
        }
    }
    return false;
}

/**
 * 三个触发条件是否全部满足：亮屏已解锁 + 非横屏 + 停留在系统桌面
 */
function canTriggerIdleCheckin() {
    return isScreenOnAndUnlocked() && !isLandscapeMode() && isOnLauncher();
}

/**
 * 检查并触发 22:45 兜底通知（只发通知不响闹钟，且不退出脚本）
 */
function checkAndSend2245Reminder() {
    if (isTestMode) return;
    var reminderSec = parseTimeToSeconds(CONFIG.REMINDER_TIME);
    if (getNowSecondsOfDay() >= reminderSec && !isCheckedInToday() && !isReminderSentToday()) {
        markReminderSentToday();
        sendBannerNotification(
            CONFIG.NOTIFY_TITLES.REMINDER_2245,
            CONFIG.NOTIFY_BODIES.REMINDER_2245,
            false
        );
        updateLastRunStatus("22:45 尚未打卡，已发横幅提醒，继续等待至 22:50");
    }
}

/**
 * 低功耗等待直到空闲可触发（或到达截止时间）
 * @returns {boolean} true 表示满足条件可继续；false 表示超过截止时间
 */
function waitUntilIdleOrDeadline(cooldownUntilTs) {
    var startSec = parseTimeToSeconds(CONFIG.START_TIME);
    var endSec = parseTimeToSeconds(CONFIG.END_TIME);

    while (true) {
        if (!isMasterEnabled()) {
            logInfo("总开关已关闭，退出等待");
            return false;
        }
        if (isCheckedInToday()) {
            logInfo("今日已打卡，退出等待");
            return false;
        }

        var nowSec = getNowSecondsOfDay();
        if (nowSec >= endSec) {
            logInfo("已到达截止时间 " + CONFIG.END_TIME);
            return false;
        }

        checkAndSend2245Reminder();

        // 若提前启动（例如 21:38），安静等到 21:40
        if (nowSec < startSec) {
            var diffMs = (startSec - nowSec) * 1000;
            sleep(Math.min(diffMs, CONFIG.SCREEN_OFF_POLL_MS));
            continue;
        }

        // 若处于跨轮冷却期，先等待冷却结束
        if (cooldownUntilTs && Date.now() < cooldownUntilTs) {
            sleep(isScreenOnAndUnlocked() ? CONFIG.IDLE_POLL_MS : CONFIG.SCREEN_OFF_POLL_MS);
            continue;
        }

        if (canTriggerIdleCheckin()) {
            return true;
        }

        sleep(isScreenOnAndUnlocked() ? CONFIG.IDLE_POLL_MS : CONFIG.SCREEN_OFF_POLL_MS);
    }
}

/**
 * 执行前 3 秒预告：若 3 秒内用户切进其他软件/横屏/锁屏，则放弃本次抢屏
 */
function runPreLaunchCountdown() {
    var totalMs = CONFIG.PRE_LAUNCH_WAIT_SECONDS * 1000;
    var stepMs = CONFIG.PRE_LAUNCH_CHECK_INTERVAL_MS;
    var elapsed = 0;
    var hasFloaty = !!(floaty && floaty.checkPermission && floaty.checkPermission());
    var lastSecShown = -1;

    if (!hasFloaty) {
        toast(CONFIG.PRE_LAUNCH_TOAST_TEXT);
    }

    while (elapsed < totalMs) {
        if (hasFloaty) {
            var remainSec = Math.ceil((totalMs - elapsed) / 1000);
            if (remainSec !== lastSecShown) {
                lastSecShown = remainSec;
                showCountdownBanner(CONFIG.PRE_LAUNCH_TOAST_TEXT + " (" + remainSec + "s)");
            }
        }
        sleep(stepMs);
        elapsed += stepMs;
        if (!canTriggerIdleCheckin()) {
            closeCountdownBanner();
            toast(CONFIG.PRE_LAUNCH_ABORT_TEXT);
            logInfo(CONFIG.PRE_LAUNCH_ABORT_TEXT);
            return false;
        }
    }
    closeCountdownBanner();
    return true;
}

// ============================================================================
// 六、App 页面识别、弹窗处理与通用点击辅助
// ============================================================================
function safeReturnHome() {
    try {
        home();
        sleep(800);
    } catch (e) {
        logWarn("返回桌面失败：" + e);
    }
}

/**
 * 尽量智能点击节点：优先 clickable 本身/父节点，若指定坐标点击则直接点中心
 */
function clickNodeSmart(node, forceCoord) {
    if (!node) return false;
    try {
        var b = node.bounds();
        if (!forceCoord) {
            if (node.clickable()) {
                if (node.click()) return true;
            }
            var p = node.parent();
            for (var level = 0; level < 3 && p; level++) {
                if (p.clickable()) {
                    if (p.click()) return true;
                    break;
                }
                p = p.parent();
            }
        }
        if (b && b.width() > 0 && b.height() > 0) {
            return click(b.centerX(), b.centerY());
        }
    } catch (e) {
        logWarn("点击节点异常：" + e);
    }
    return false;
}

/**
 * 判断是否仍在和合民大前台
 */
function isInTargetApp() {
    return getForegroundPackage() === CONFIG.TARGET_PACKAGE;
}

/**
 * 启动和合民大并动态等待进入前台
 */
function launchTargetApp() {
    logInfo("正在启动 " + CONFIG.TARGET_APP_NAME + " (" + CONFIG.TARGET_PACKAGE + ")");
    var launched = false;
    try {
        launched = app.launchPackage(CONFIG.TARGET_PACKAGE);
    } catch (e) {
        logWarn("app.launchPackage 异常：" + e);
    }

    if (!launched) {
        try {
            var pm = context.getPackageManager();
            var intent = pm.getLaunchIntentForPackage(CONFIG.TARGET_PACKAGE);
            if (intent) {
                intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
                context.startActivity(intent);
                launched = true;
            }
        } catch (e2) {
            logWarn("Intent 启动异常：" + e2);
        }
    }

    var deadline = Date.now() + CONFIG.APP_LAUNCH_TIMEOUT_MS;
    while (Date.now() < deadline) {
        if (isInTargetApp()) {
            logInfo("已进入和合民大前台");
            return true;
        }
        sleep(400);
    }
    return false;
}

function isInArray(arr, val) {
    for (var i = 0; i < arr.length; i++) {
        if (arr[i] === val) return true;
    }
    return false;
}

/**
 * 判断节点是否在弹窗可点击区域（严格避开顶部导航栏和底部导航栏）
 */
function isPopupButtonInSafeZone(node, strictCenter) {
    if (!isNodeVisibleOnScreen(node)) return false;
    try {
        var b = node.bounds();
        var size = getRealScreenSize();
        var minY = size.height * (strictCenter ? CONFIG.CENTER_DIALOG_MIN_Y_RATIO : CONFIG.TOP_NAV_Y_RATIO);
        var maxY = size.height * (strictCenter ? CONFIG.CENTER_DIALOG_MAX_Y_RATIO : CONFIG.BOTTOM_NAV_Y_RATIO);
        return b.top >= minY && b.bottom <= maxY;
    } catch (e) {
        return false;
    }
}

/**
 * 尝试关闭常见更新、公告等弹窗（严格避开顶部/底部导航栏，防止误关“民大学工”等页面）
 * @param {boolean} allowAmbiguous 是否允许点击“关闭 / 取消”等易重名按钮（仅在未找到目标控件时开启）
 */
function dismissCommonPopups(allowAmbiguous) {
    if (!isInTargetApp()) return false;
    var dismissedAny = false;
    for (var i = 0; i < CONFIG.POPUP_DISMISS_TEXTS.length; i++) {
        var kw = CONFIG.POPUP_DISMISS_TEXTS[i];
        var isAmbiguous = isInArray(CONFIG.POPUP_AMBIGUOUS_TEXTS, kw);
        if (isAmbiguous && !allowAmbiguous) {
            continue;
        }
        // “跳过”多见于开屏广告，已进入具体业务页后不再触发
        if (kw === "跳过" && !allowAmbiguous) {
            continue;
        }

        var nodes = text(kw).find();
        if (!nodes || nodes.length === 0) continue;

        for (var j = 0; j < nodes.length; j++) {
            var node = nodes[j];
            // 开屏“跳过”可能在顶部角落；其余弹窗按钮必须避开顶部导航栏和底部导航栏
            var safe = (kw === "跳过")
                ? isNodeVisibleOnScreen(node)
                : isPopupButtonInSafeZone(node, isAmbiguous);
            if (safe) {
                logInfo("关闭弹窗按钮：" + kw);
                clickNodeSmart(node, false);
                sleep(600);
                dismissedAny = true;
                break;
            }
        }
    }
    return dismissedAny;
}

function isNodeVisibleOnScreen(node) {
    if (!node) return false;
    try {
        var b = node.bounds();
        var size = getRealScreenSize();
        return b.width() > 0 && b.height() > 0 &&
            b.centerX() >= 0 && b.centerX() <= size.width &&
            b.centerY() >= 0 && b.centerY() <= size.height;
    } catch (e) {
        return false;
    }
}

/**
 * 检测当前是否处于登录页（掉登录）
 */
function isLoginPage() {
    if (!isInTargetApp()) return false;
    for (var i = 0; i < CONFIG.LOGIN_KEYWORDS.length; i++) {
        var kw = CONFIG.LOGIN_KEYWORDS[i];
        var node = textContains(kw).findOnce();
        if (node && isNodeVisibleOnScreen(node)) {
            return true;
        }
    }
    return false;
}

/**
 * 查找第 1 步精准“更多”按钮（严格区分页面右侧多个“更多”）
 */
function findStep1MoreButton() {
    // 1. 优先使用实测精确层级特征
    var exact = className(CONFIG.STEP1_MORE_CLASS)
        .text(CONFIG.STEP1_MORE_TEXT)
        .depth(CONFIG.STEP1_MORE_DEPTH)
        .indexInParent(CONFIG.STEP1_MORE_INDEX)
        .findOnce();
    if (exact && isNodeVisibleOnScreen(exact)) {
        return exact;
    }

    // 2. 兜底：遍历所有“更多”，严格筛选在目标右侧/上部坐标区域内的节点
    var list = className(CONFIG.STEP1_MORE_CLASS).text(CONFIG.STEP1_MORE_TEXT).find();
    if (list && list.length > 0) {
        var size = getRealScreenSize();
        var reg = CONFIG.STEP1_FALLBACK_REGION;
        var minX = size.width * reg.minXRatio;
        var maxX = size.width * reg.maxXRatio;
        var minY = size.height * reg.minYRatio;
        var maxY = size.height * reg.maxYRatio;

        for (var i = 0; i < list.length; i++) {
            var item = list[i];
            if (!isNodeVisibleOnScreen(item)) continue;
            var b = item.bounds();
            var cx = b.centerX();
            var cy = b.centerY();
            if (cx >= minX && cx <= maxX && cy >= minY && cy <= maxY) {
                return item;
            }
        }
    }
    return null;
}

/**
 * 查找第 2 步“民大学工”（严禁精确 text("民大学工")）
 */
function findStep2AppNode() {
    var byId = id(CONFIG.STEP2_APP_ID).findOnce();
    if (byId && isNodeVisibleOnScreen(byId)) {
        return byId;
    }
    var byContains = className(CONFIG.STEP2_APP_CLASS)
        .textContains(CONFIG.STEP2_APP_TEXT_CONTAINS)
        .findOnce();
    if (byContains && isNodeVisibleOnScreen(byContains)) {
        return byContains;
    }
    return null;
}

/**
 * 查找第 3 步“定位打卡”文字节点（避开顶部/底部导航栏）
 */
function findStep3LabelNode() {
    var exactList = text(CONFIG.STEP3_TARGET_TEXT).find();
    if (exactList) {
        for (var i = 0; i < exactList.length; i++) {
            if (isPopupButtonInSafeZone(exactList[i], false)) {
                return exactList[i];
            }
        }
    }
    var containsList = textContains(CONFIG.STEP3_TARGET_TEXT).find();
    if (containsList) {
        for (var j = 0; j < containsList.length; j++) {
            if (isPopupButtonInSafeZone(containsList[j], false)) {
                return containsList[j];
            }
        }
    }
    return null;
}

/**
 * 收集第 3 步页面中所有可见且位于主内容区的 ring 图标
 */
function collectVisibleStep3Rings() {
    var result = [];
    var nodes = className(CONFIG.STEP3_ICON_CLASS).desc(CONFIG.STEP3_ICON_DESC).find();
    if (!nodes || nodes.length === 0) {
        nodes = desc(CONFIG.STEP3_ICON_DESC).find();
    }
    if (!nodes) return result;
    for (var i = 0; i < nodes.length; i++) {
        if (isPopupButtonInSafeZone(nodes[i], false)) {
            result.push(nodes[i]);
        }
    }
    return result;
}

/**
 * 查找第 3 步“定位打卡”对应的 ring 图标（clickable=false）
 * 策略优先级：
 * 1. 从“定位打卡”文字向上 1~2 层父容器寻找唯一 ring 子节点
 * 2. 将所有 ring 与“定位打卡”文字做水平中心对齐匹配（图标正上方紧邻）
 * 3. 若暂未匹配到文字但同排识别出 >= 3 个 ring，按从左到右第 3 个（index=2）兜底
 */
function findStep3RingNode() {
    var labelNode = findStep3LabelNode();
    var size = getRealScreenSize();

    // 1. 同卡片格子父容器匹配
    if (labelNode) {
        var container = labelNode.parent();
        for (var level = 0; level < 2 && container; level++) {
            var innerRings = container.find(className(CONFIG.STEP3_ICON_CLASS).desc(CONFIG.STEP3_ICON_DESC));
            if (!innerRings || innerRings.length === 0) {
                innerRings = container.find(desc(CONFIG.STEP3_ICON_DESC));
            }
            var validInner = [];
            if (innerRings) {
                for (var i = 0; i < innerRings.length; i++) {
                    if (isPopupButtonInSafeZone(innerRings[i], false)) {
                        validInner.push(innerRings[i]);
                    }
                }
            }
            if (validInner.length === 1) {
                return validInner[0];
            }
            container = container.parent();
        }
    }

    var rings = collectVisibleStep3Rings();
    if (rings.length === 0) {
        return null;
    }

    // 2. 与“定位打卡”文字水平中心对齐 + 正上方垂直距离匹配
    if (labelNode) {
        var lb = labelNode.bounds();
        var lx = lb.centerX();
        var ly = lb.centerY();
        var maxDx = size.width * CONFIG.STEP3_ALIGN_MAX_DX_RATIO;
        var maxDy = size.height * CONFIG.STEP3_ALIGN_MAX_DY_RATIO;
        var bestNode = null;
        var bestDx = Number.MAX_VALUE;

        for (var j = 0; j < rings.length; j++) {
            var rb = rings[j].bounds();
            var dx = Math.abs(rb.centerX() - lx);
            var dy = ly - rb.centerY();
            if (rb.centerY() < lb.bottom && dy >= 0 && dy <= maxDy && dx <= maxDx) {
                if (dx < bestDx) {
                    bestDx = dx;
                    bestNode = rings[j];
                }
            }
        }
        if (bestNode) {
            return bestNode;
        }
    }

    // 3. 兜底：在同一横向功能排（至少 STEP3_ROW_MIN_COUNT 个图标）中按从左到右取第 3 个
    var rowTolY = size.height * 0.06;
    for (var a = 0; a < rings.length; a++) {
        var anchorY = rings[a].bounds().centerY();
        var sameRow = [];
        for (var b = 0; b < rings.length; b++) {
            if (Math.abs(rings[b].bounds().centerY() - anchorY) <= rowTolY) {
                sameRow.push(rings[b]);
            }
        }
        if (sameRow.length >= CONFIG.STEP3_ROW_MIN_COUNT && sameRow.length > CONFIG.STEP3_ROW_INDEX) {
            sameRow.sort(function (n1, n2) {
                return n1.bounds().centerX() - n2.bounds().centerX();
            });
            return sameRow[CONFIG.STEP3_ROW_INDEX];
        }
    }

    return null;
}

/**
 * 判断当前是否处于第 3 步“民大学工”页
 */
function isOnStep3Page() {
    return findStep3RingNode() !== null || findStep3LabelNode() !== null;
}

/**
 * 查找第 4 步“考勤打卡”按钮（必须限定 Button，避开底部导航栏）
 */
function findStep4CheckInButton() {
    var btn = className(CONFIG.STEP4_BTN_CLASS).text(CONFIG.STEP4_BTN_TEXT).findOnce();
    if (btn && isNodeVisibleOnScreen(btn)) {
        return btn;
    }
    return null;
}

/**
 * 判断节点是否不在底部导航栏区域内
 */
function isAboveBottomNav(node) {
    if (!node) return false;
    try {
        var b = node.bounds();
        var size = getRealScreenSize();
        return b.height() > 0 && b.width() > 0 && b.bottom < size.height * CONFIG.BOTTOM_NAV_Y_RATIO;
    } catch (e) {
        return false;
    }
}

/**
 * 检测第 4 步是否已经“签到成功”（含提前手动打卡与点击后成功校验）
 * @param {boolean} allowExtraHints 是否在已点击过/按钮变化时兼容“已打卡 / 请勿重复”提示
 */
function isStep4CheckedInSuccess(allowExtraHints) {
    // 1. 最强校验：按钮文字从“考勤打卡”变为“签到成功”
    var successBtn = className(CONFIG.STEP4_BTN_CLASS).text(CONFIG.STEP4_SUCCESS_BTN_TEXT).findOnce();
    if (successBtn && isNodeVisibleOnScreen(successBtn)) {
        return true;
    }

    // 2. 兼容主内容区出现“签到成功”字样（排除底部导航栏）
    var successTextNodes = textContains(CONFIG.STEP4_SUCCESS_BTN_TEXT).find();
    if (successTextNodes) {
        for (var i = 0; i < successTextNodes.length; i++) {
            if (isAboveBottomNav(successTextNodes[i])) {
                return true;
            }
        }
    }

    // 3. 兼容点击后可能出现的“已打卡 / 请勿重复”弹窗或提示（须确认不在未点击前的底部导航栏误判）
    if (allowExtraHints) {
        var stillHasActionBtn = findStep4CheckInButton() !== null;
        for (var j = 0; j < CONFIG.STEP4_SUCCESS_EXTRA_TEXTS.length; j++) {
            var kw = CONFIG.STEP4_SUCCESS_EXTRA_TEXTS[j];
            if (kw === CONFIG.STEP4_SUCCESS_BTN_TEXT) continue;
            var nodes = textContains(kw).find();
            if (nodes) {
                for (var k = 0; k < nodes.length; k++) {
                    if (isAboveBottomNav(nodes[k]) && !stillHasActionBtn) {
                        return true;
                    }
                }
            }
        }
    }
    return false;
}

/**
 * 识别当前所处步骤（兼容热启动）：
 * 0: 未知 / 加载中；1: 首页；2: 应用列表；3: 民大学工；4: 考勤打卡页；-1: 登录页
 */
function detectCurrentStep() {
    if (!isInTargetApp()) return 0;
    if (isLoginPage()) return -1;
    if (isStep4CheckedInSuccess(false) || findStep4CheckInButton()) return 4;
    if (isOnStep3Page()) return 3;
    if (findStep2AppNode()) return 2;
    if (findStep1MoreButton()) return 1;
    return 0;
}

/**
 * 掉登录处理：发横幅通知提醒登录，后台等待最多 5 分钟，登录后自动接管
 */
function handleLoginRequiredAndWait() {
    logWarn("检测到掉登录，发送通知等待用户手动登录");
    sendBannerNotification(
        CONFIG.NOTIFY_TITLES.LOGIN_REQUIRED,
        CONFIG.NOTIFY_BODIES.LOGIN_REQUIRED,
        true
    );
    updateLastRunStatus("登录失效，正在等待手动登录");

    var deadline = Date.now() + CONFIG.LOGIN_WAIT_TIMEOUT_MS;
    while (Date.now() < deadline) {
        if (!isMasterEnabled()) {
            return false;
        }
        sleep(1500);
        dismissCommonPopups(detectCurrentStep() === 0);

        if (!isLoginPage() && isInTargetApp()) {
            var step = detectCurrentStep();
            if (step > 0) {
                logInfo("检测到已完成登录并进入流程步骤 " + step + "，自动接管继续打卡");
                toast("已登录，自动接管继续打卡");
                return true;
            }
        }
    }

    logWarn("等待手动登录超时");
    sendBannerNotification(
        CONFIG.NOTIFY_TITLES.LOGIN_TIMEOUT,
        CONFIG.NOTIFY_BODIES.LOGIN_TIMEOUT,
        true
    );
    updateLastRunStatus("等待手动登录超时，未打卡");
    return false;
}

/**
 * 动态等待直到识别出有效步骤（或尝试回退首页），若中途掉登录则进入登录等待
 */
function waitAndPrepareStep() {
    var deadline = Date.now() + CONFIG.PAGE_DETECT_TIMEOUT_MS;
    while (Date.now() < deadline) {
        var step = detectCurrentStep();
        if (step === -1) {
            if (!handleLoginRequiredAndWait()) {
                return -2; // 登录超时或中断
            }
            // 登录后重新刷新等待时间
            deadline = Date.now() + CONFIG.PAGE_DETECT_TIMEOUT_MS;
            continue;
        }
        if (step > 0) {
            return step;
        }
        dismissCommonPopups(true);
        sleep(500);
    }

    // 热启动停留在其它子页面时，尝试返回上一级/首页
    logWarn("热启动未在已知步骤页，尝试返回首页");
    for (var i = 0; i < 4; i++) {
        if (!isInTargetApp()) {
            launchTargetApp();
        } else {
            // 如果底部有“首页”标签，优先点首页
            var homeTab = text("首页").findOnce();
            if (homeTab && isNodeVisibleOnScreen(homeTab)) {
                clickNodeSmart(homeTab, false);
            } else {
                back();
            }
        }
        sleep(1200);
        dismissCommonPopups(detectCurrentStep() === 0);
        var stepAfterBack = detectCurrentStep();
        if (stepAfterBack === -1) {
            return handleLoginRequiredAndWait() ? detectCurrentStep() : -2;
        }
        if (stepAfterBack > 0) {
            return stepAfterBack;
        }
    }
    return 0;
}

// ============================================================================
// 七、第 1~4 步执行与抗延迟闭环校验
// ============================================================================
function executeStep1() {
    logInfo("执行【第 1 步】点击首页“更多”");
    var deadline = Date.now() + CONFIG.STEP_TRANSITION_TIMEOUT_MS;
    while (Date.now() < deadline) {
        if (isLoginPage()) return "NEED_LOGIN";
        if (detectCurrentStep() > 1) return "OK";

        var moreNode = findStep1MoreButton();
        dismissCommonPopups(!moreNode);
        if (!moreNode) {
            moreNode = findStep1MoreButton();
        }
        if (moreNode) {
            clickNodeSmart(moreNode, false);
            // 动态等待进入第 2 步
            var waitStep2 = Date.now() + CONFIG.STEP_TRANSITION_TIMEOUT_MS;
            while (Date.now() < waitStep2) {
                sleep(400);
                if (findStep2AppNode() || detectCurrentStep() >= 2) {
                    return "OK";
                }
            }
        }
        sleep(500);
    }
    return "FAIL";
}

function executeStep2() {
    logInfo("执行【第 2 步】点击应用列表“民大学工”");
    var deadline = Date.now() + CONFIG.STEP_TRANSITION_TIMEOUT_MS;
    while (Date.now() < deadline) {
        if (isLoginPage()) return "NEED_LOGIN";
        if (detectCurrentStep() > 2) return "OK";

        var appNode = findStep2AppNode();
        dismissCommonPopups(!appNode);
        if (!appNode) {
            appNode = findStep2AppNode();
        }
        if (appNode) {
            clickNodeSmart(appNode, false);
            var waitStep3 = Date.now() + CONFIG.STEP_TRANSITION_TIMEOUT_MS;
            while (Date.now() < waitStep3) {
                sleep(400);
                if (isOnStep3Page() || detectCurrentStep() >= 3) {
                    return "OK";
                }
            }
        }
        sleep(500);
    }
    return "FAIL";
}

function executeStep3() {
    logInfo("执行【第 3 步】点击民大学工“" + CONFIG.STEP3_TARGET_TEXT + "”图标 (ring)");
    var deadline = Date.now() + CONFIG.STEP_TRANSITION_TIMEOUT_MS;
    while (Date.now() < deadline) {
        if (isLoginPage()) return "NEED_LOGIN";
        if (detectCurrentStep() >= 4) return "OK";

        var ringNode = findStep3RingNode();
        var labelNode = findStep3LabelNode();
        dismissCommonPopups(!ringNode && !labelNode);
        if (!ringNode) {
            ringNode = findStep3RingNode();
        }
        if (!labelNode) {
            labelNode = findStep3LabelNode();
        }

        var clickTarget = ringNode;
        var targetTag = "定位打卡 ring 图标";
        // 若长期仅识别到“定位打卡”文字而未拿到 ring 节点，超时前尝试直接点击文字区域兜底
        if (!clickTarget && labelNode && (deadline - Date.now() <= 2500)) {
            clickTarget = labelNode;
            targetTag = "定位打卡文字兜底";
        }

        if (clickTarget) {
            // 避坑：ring 节点 clickable=false，不可调用 node.click()，直接点击其中心坐标
            var b = clickTarget.bounds();
            logInfo("点击 " + targetTag + " 坐标: (" + b.centerX() + ", " + b.centerY() + ")");
            click(b.centerX(), b.centerY());

            var clickStartAt = Date.now();
            var waitStep4 = clickStartAt + CONFIG.STEP4_PAGE_LOAD_TIMEOUT_MS;
            while (Date.now() < waitStep4) {
                sleep(500);
                if (isLoginPage()) return "NEED_LOGIN";
                if (isStep4CheckedInSuccess(false) || findStep4CheckInButton()) {
                    return "OK";
                }
                // 若已超过重试阈值仍停留在“民大学工”第 3 步，提前跳出重新点击
                if ((Date.now() - clickStartAt) >= CONFIG.STEP3_CLICK_STUCK_RETRY_MS && isOnStep3Page()) {
                    logWarn("点击后仍停留在“民大学工”页面，准备重试点击");
                    break;
                }
            }
        }
        sleep(500);
    }
    return "FAIL";
}

/**
 * 检查第 4 步页面是否存在“定位中”提示
 */
function isGpsLocatingOnPage() {
    for (var i = 0; i < CONFIG.GPS_LOCATING_KEYWORDS.length; i++) {
        var n = textContains(CONFIG.GPS_LOCATING_KEYWORDS[i]).findOnce();
        if (n && isAboveBottomNav(n)) {
            return true;
        }
    }
    return false;
}

/**
 * 检查并关闭第 4 步异常/繁忙/定位失败弹窗
 * @returns {string} "NONE" | "LOCATION_ERROR" | "OTHER_ERROR"
 */
function checkAndDismissStep4ErrorPopup() {
    var foundErrorText = "";
    var isLocationErr = false;

    for (var i = 0; i < CONFIG.CHECKIN_ERROR_KEYWORDS.length; i++) {
        var kw = CONFIG.CHECKIN_ERROR_KEYWORDS[i];
        var node = textContains(kw).findOnce();
        if (node && isAboveBottomNav(node)) {
            foundErrorText = String(node.text() || kw);
            for (var j = 0; j < CONFIG.LOCATION_ERROR_KEYWORDS.length; j++) {
                if (foundErrorText.indexOf(CONFIG.LOCATION_ERROR_KEYWORDS[j]) !== -1) {
                    isLocationErr = true;
                    break;
                }
            }
            break;
        }
    }

    if (!foundErrorText) {
        return "NONE";
    }

    logWarn("检测到第 4 步异常提示：" + foundErrorText);
    sleep(400);
    for (var k = 0; k < CONFIG.ERROR_POPUP_DISMISS_TEXTS.length; k++) {
        var btnList = text(CONFIG.ERROR_POPUP_DISMISS_TEXTS[k]).find();
        if (!btnList || btnList.length === 0) continue;
        var dismissed = false;
        for (var m = 0; m < btnList.length; m++) {
            if (isPopupButtonInSafeZone(btnList[m], false)) {
                clickNodeSmart(btnList[m], false);
                sleep(500);
                dismissed = true;
                break;
            }
        }
        if (dismissed) break;
    }
    return isLocationErr ? "LOCATION_ERROR" : "OTHER_ERROR";
}

/**
 * 第 4 步：等待渲染 -> 检查是否已提前手动打卡 -> 等 GPS -> 单轮最多 3 次抗延迟重试
 * @returns {string} "SUCCESS" | "ALREADY_MANUAL" | "NEED_LOGIN" | "ROUND_FAILED"
 */
function executeStep4() {
    logInfo("进入【第 4 步】等待 WebView 页面渲染与 GPS 定位...");
    var loadDeadline = Date.now() + CONFIG.STEP4_PAGE_LOAD_TIMEOUT_MS;
    var ready = false;

    while (Date.now() < loadDeadline) {
        if (isLoginPage()) return "NEED_LOGIN";
        if (isStep4CheckedInSuccess(false)) {
            logInfo("页面已显示“签到成功”，判定今天已提前手动打卡");
            return "ALREADY_MANUAL";
        }
        var actionBtn = findStep4CheckInButton();
        if (actionBtn) {
            ready = true;
            break;
        }
        dismissCommonPopups(true);
        sleep(500);
    }

    if (!ready) {
        logWarn("第 4 步页面加载超时，未找到“考勤打卡”按钮");
        return "ROUND_FAILED";
    }

    // 留足 GPS 定位时间，同时若页面明确显示“定位中”则再多等一会
    logInfo("已渲染出“考勤打卡”按钮，等待 GPS 定位稳定 (" + CONFIG.GPS_SETTLE_WAIT_MS + "ms)...");
    sleep(CONFIG.GPS_SETTLE_WAIT_MS);
    var gpsDeadline = Date.now() + CONFIG.GPS_LOCATING_MAX_WAIT_MS;
    while (Date.now() < gpsDeadline && isGpsLocatingOnPage()) {
        sleep(600);
    }

    // 单轮抗延迟重试（最多 MAX_ATTEMPTS_PER_ROUND 次）
    for (var attempt = 1; attempt <= CONFIG.MAX_ATTEMPTS_PER_ROUND; attempt++) {
        if (isStep4CheckedInSuccess(false)) {
            return "SUCCESS";
        }

        var btn = findStep4CheckInButton();
        if (!btn) {
            // 若按钮短暂消失，先再观察一下是否已变成成功
            sleep(1000);
            if (isStep4CheckedInSuccess(true)) {
                return "SUCCESS";
            }
            logWarn("第 " + attempt + " 次尝试未找到“考勤打卡”按钮");
            sleep(CONFIG.RETRY_WAIT_MS);
            continue;
        }

        logInfo("点击“考勤打卡”按钮（第 " + attempt + "/" + CONFIG.MAX_ATTEMPTS_PER_ROUND + " 次）");
        var clicked = btn.click();
        if (!clicked) {
            clickNodeSmart(btn, true);
        }

        // 点击后不立刻判失败，持续观察页面响应
        var obsDeadline = Date.now() + CONFIG.CHECKIN_RESPONSE_WAIT_MS;
        var errorType = "NONE";
        while (Date.now() < obsDeadline) {
            sleep(500);
            if (isLoginPage()) return "NEED_LOGIN";
            if (isStep4CheckedInSuccess(true)) {
                return "SUCCESS";
            }
            errorType = checkAndDismissStep4ErrorPopup();
            if (errorType !== "NONE") {
                break;
            }
        }

        if (attempt < CONFIG.MAX_ATTEMPTS_PER_ROUND) {
            var waitMs = CONFIG.RETRY_WAIT_MS + (errorType === "LOCATION_ERROR" ? CONFIG.LOCATION_FAIL_EXTRA_WAIT_MS : 0);
            logWarn("本轮第 " + attempt + " 次未确认成功（原因：" + errorType + "），" + waitMs + "ms 后重试");
            sleep(waitMs);
        }
    }

    return "ROUND_FAILED";
}

/**
 * 执行一轮完整打卡流程（兼容热启动任意步骤及中途掉登录接管）
 * @returns {string} "SUCCESS" | "ALREADY_MANUAL" | "LOGIN_TIMEOUT" | "LAUNCH_BLOCKED" | "ROUND_FAILED"
 */
function executeOneCheckinRound() {
    if (!launchTargetApp()) {
        return "LAUNCH_BLOCKED";
    }

    // 最多允许在流程内部处理 2 次状态恢复（例如中途掉登录）
    for (var recovery = 0; recovery < 3; recovery++) {
        var step = waitAndPrepareStep();
        if (step === -2) return "LOGIN_TIMEOUT";
        if (step <= 0) {
            logWarn("无法识别当前页面所处步骤");
            return "ROUND_FAILED";
        }

        logInfo("当前识别到步骤：" + step);
        var res = "OK";

        if (step <= 1) {
            res = executeStep1();
            if (res === "NEED_LOGIN") {
                if (!handleLoginRequiredAndWait()) return "LOGIN_TIMEOUT";
                continue;
            }
            if (res !== "OK") return "ROUND_FAILED";
        }

        if (step <= 2) {
            res = executeStep2();
            if (res === "NEED_LOGIN") {
                if (!handleLoginRequiredAndWait()) return "LOGIN_TIMEOUT";
                continue;
            }
            if (res !== "OK") return "ROUND_FAILED";
        }

        if (step <= 3) {
            res = executeStep3();
            if (res === "NEED_LOGIN") {
                if (!handleLoginRequiredAndWait()) return "LOGIN_TIMEOUT";
                continue;
            }
            if (res !== "OK") return "ROUND_FAILED";
        }

        var step4Res = executeStep4();
        if (step4Res === "NEED_LOGIN") {
            if (!handleLoginRequiredAndWait()) return "LOGIN_TIMEOUT";
            continue;
        }
        return step4Res;
    }

    return "ROUND_FAILED";
}

// ============================================================================
// 八、主入口调度（含时间窗口、空余等待、跨轮冷却与结果闭环）
// ============================================================================
function main() {
    if (!ensureSingleInstance()) {
        return;
    }

    // 1. 先检查总开关与今日打卡记录（定时启动场景下直接静默退出）
    if (!isTestMode) {
        if (!isMasterEnabled()) {
            logInfo("总开关处于关闭状态，静默退出");
            return;
        }
        if (isCheckedInToday()) {
            logInfo("今日已完成打卡，静默退出");
            return;
        }

        var nowSec = getNowSecondsOfDay();
        var startSec = parseTimeToSeconds(CONFIG.START_TIME);
        var endSec = parseTimeToSeconds(CONFIG.END_TIME);
        if (nowSec >= endSec) {
            logInfo("当前已过截止时间 " + CONFIG.END_TIME + "，静默退出");
            return;
        }
        if (nowSec < startSec - CONFIG.EARLY_START_TOLERANCE_MIN * 60) {
            logInfo("未到有效时间窗口 (" + CONFIG.START_TIME + "~" + CONFIG.END_TIME + ")，静默退出");
            return;
        }
    } else {
        logInfo("进入手动测试模式：跳过时间窗口与今日状态拦截");
        toast("测试模式启动：" + CONFIG.TEST_PRE_COUNTDOWN_SECONDS + " 秒后开始");
        if (!isOnLauncher()) {
            safeReturnHome();
        }
        sleep(CONFIG.TEST_PRE_COUNTDOWN_SECONDS * 1000);
    }

    // 2. 检查无障碍服务（若未开启则发通知提醒，避免 auto.waitFor() 无声卡死）
    if (auto.service == null) {
        logWarn("AutoX.js 无障碍服务未开启");
        sendBannerNotification(
            "AutoX.js 无障碍未开启",
            "无法自动执行和合民大打卡，请在系统设置中开启 AutoX.js 无障碍服务。",
            false
        );
        updateLastRunStatus("失败：无障碍服务未开启");
        return;
    }

    var cooldownUntil = Number(storage.get("cooldown_until", 0)) || 0;
    if (isTestMode) {
        cooldownUntil = 0;
    }

    while (true) {
        // 3. 正式模式：低功耗等待三个空闲条件同时满足；同时守护 22:45 提醒与 22:50 截止
        if (!isTestMode) {
            var ready = waitUntilIdleOrDeadline(cooldownUntil);
            if (!ready) {
                if (isMasterEnabled() && !isCheckedInToday() && getNowSecondsOfDay() >= parseTimeToSeconds(CONFIG.END_TIME)) {
                    sendBannerNotification(
                        CONFIG.NOTIFY_TITLES.FAILED_FINAL,
                        CONFIG.NOTIFY_BODIES.DEADLINE_MISSED,
                        true
                    );
                    updateLastRunStatus("超时未打：已过 22:50");
                }
                break;
            }

            // 4. 满足条件，执行 3 秒预告；若用户切走则继续等待下一次回桌面
            if (!runPreLaunchCountdown()) {
                cooldownUntil = 0;
                continue;
            }
        }

        // 5. 执行本轮打卡
        var currentRound = isTestMode ? 1 : (getTodayRoundCount() + 1);
        logInfo("开始执行第 " + currentRound + " 轮打卡");
        updateLastRunStatus("正在执行第 " + currentRound + " 轮打卡...");

        var result = executeOneCheckinRound();
        logInfo("本轮打卡结束，结果：" + result);

        if (result === "ALREADY_MANUAL") {
            markCheckedInToday("manual_skipped");
            sendBannerNotification(
                CONFIG.NOTIFY_TITLES.ALREADY_DONE_SKIP,
                CONFIG.NOTIFY_BODIES.ALREADY_DONE_SKIP,
                false
            );
            updateLastRunStatus("跳过：检测到今日已提前手动打卡");
            safeReturnHome();
            break;
        }

        if (result === "SUCCESS") {
            markCheckedInToday(isTestMode ? "test" : "auto");
            sendBannerNotification(
                CONFIG.NOTIFY_TITLES.SUCCESS,
                CONFIG.NOTIFY_BODIES.SUCCESS,
                false
            );
            updateLastRunStatus(isTestMode ? "测试成功：已确认“签到成功”" : "打卡成功：已确认“签到成功”");
            safeReturnHome();
            break;
        }

        if (result === "LOGIN_TIMEOUT") {
            safeReturnHome();
            break;
        }

        if (result === "LAUNCH_BLOCKED") {
            sendBannerNotification(
                CONFIG.NOTIFY_TITLES.LAUNCH_BLOCKED,
                CONFIG.NOTIFY_BODIES.LAUNCH_BLOCKED,
                false
            );
            updateLastRunStatus("启动受阻：请检查“后台弹出界面”权限");
            break;
        }

        // 本轮未确认成功
        if (isTestMode) {
            sendBannerNotification(
                CONFIG.NOTIFY_TITLES.FAILED_FINAL,
                "测试模式未能确认“签到成功”（已尝试 " + CONFIG.MAX_ATTEMPTS_PER_ROUND + " 次），请检查页面状态。",
                true
            );
            updateLastRunStatus("测试未成功：未检测到“签到成功”");
            safeReturnHome();
            break;
        }

        setTodayRoundCount(currentRound);
        safeReturnHome();

        var canRetryRound = currentRound < CONFIG.MAX_ROUNDS_PER_NIGHT &&
            getNowSecondsOfDay() < parseTimeToSeconds(CONFIG.END_TIME);

        if (canRetryRound) {
            cooldownUntil = Date.now() + CONFIG.COOLDOWN_MINUTES * 60 * 1000;
            storage.put("cooldown_until", cooldownUntil);

            var busyBody = CONFIG.NOTIFY_BODIES.ROUND_BUSY_FMT
                .replace("{attempts}", String(CONFIG.MAX_ATTEMPTS_PER_ROUND))
                .replace("{cooldownMin}", String(CONFIG.COOLDOWN_MINUTES))
                .replace("{round}", String(currentRound))
                .replace("{maxRounds}", String(CONFIG.MAX_ROUNDS_PER_NIGHT));

            sendBannerNotification(CONFIG.NOTIFY_TITLES.ROUND_BUSY, busyBody, false);
            updateLastRunStatus("第 " + currentRound + " 轮未成功，冷却 " + CONFIG.COOLDOWN_MINUTES + " 分钟后补试");
            continue;
        }

        // 达到最大轮数或已临近/超过 22:50，绝不标记已打卡，通知手动检查
        var failBody = CONFIG.NOTIFY_BODIES.FAILED_FINAL_FMT.replace("{round}", String(currentRound));
        sendBannerNotification(CONFIG.NOTIFY_TITLES.FAILED_FINAL, failBody, true);
        updateLastRunStatus("失败：已重试 " + currentRound + " 轮仍未成功，需手动检查");
        break;
    }
}

try {
    main();
} catch (err) {
    logWarn("脚本发生未捕获异常：" + err);
    updateLastRunStatus("运行异常：" + err);
    closeCountdownBanner();
} finally {
    closeCountdownBanner();
}
