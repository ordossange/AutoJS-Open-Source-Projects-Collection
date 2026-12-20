"ui";

/**
 * ============================================================================
 * “和合民大”自动打卡控制面板 (panel.js)
 * 适用环境：红米手机（澎湃 OS 3 / HyperOS 3） + AutoX.js v7（无外部 npm 依赖）
 * 建议用法：在 AutoX.js 中长按本脚本 -> 发送到桌面快捷方式，随时开关寒假模式或测试
 * ============================================================================
 */

// ============================================================================
// 一、顶部集中配置区（所有可变文字与参数均在此处修改）
// ============================================================================
var CONFIG = {
    STORAGE_NAME: "hhmd_auto_checkin_v1",   // 必须与 checkin.js 中的 STORAGE_NAME 一致
    CHECKIN_SCRIPT_NAME: "checkin.js",      // 同目录下的核心打卡脚本文件名
    WINDOW_DESC: "每日 21:40 ~ 22:50 亮屏解锁且停留在桌面时自动执行",

    TEXTS: {
        APP_TITLE: "和合民大自动打卡",
        APP_SUBTITLE: "澎湃 OS 3 桌面控制台",
        SWITCH_TITLE: "自动打卡总开关",
        SWITCH_ON_HINT: "已开启：21:40 自动启动并在桌面空闲时打卡",
        SWITCH_OFF_HINT: "已关闭（寒假 / 离校模式）：定时任务将静默退出",
        TODAY_DONE_BADGE: "今日已打卡",
        TODAY_PENDING_BADGE: "今日尚未打卡",
        BTN_RESET: "重置今日打卡状态",
        BTN_TEST: "立即执行一次测试",
        TOAST_SWITCH_ON: "已开启自动打卡",
        TOAST_SWITCH_OFF: "已暂停自动打卡（寒假模式）",
        TOAST_RESET_OK: "已重置今日打卡状态、轮次与提醒记录",
        TOAST_NO_ACCESSIBILITY: "请先开启 AutoX.js 无障碍服务后再测试",
        TOAST_SCRIPT_NOT_FOUND: "未找到同目录下的 checkin.js，请确认两个文件放在一起"
    }
};

// ============================================================================
// 二、系统导入与本地共享存储
// ============================================================================
importClass(android.content.Context);
importClass(android.content.Intent);
importClass(android.net.Uri);
importClass(android.provider.Settings);
importClass(android.app.NotificationManager);
importClass(android.os.Build);

var storage = storages.create(CONFIG.STORAGE_NAME);
var isRefreshingUI = false;

function pad2(n) {
    return n < 10 ? "0" + n : String(n);
}

function getTodayDateStr() {
    var d = new Date();
    return d.getFullYear() + "-" + pad2(d.getMonth() + 1) + "-" + pad2(d.getDate());
}

/**
 * 解析同目录下的 checkin.js 绝对路径（兼容桌面快捷方式启动）
 */
function resolveCheckinScriptPath() {
    try {
        var src = String(engines.myEngine().getSource());
        var srcFile = new java.io.File(src);
        var dir = srcFile.getParent();
        if (dir) {
            var candidate = files.join(dir, CONFIG.CHECKIN_SCRIPT_NAME);
            if (files.exists(candidate)) {
                return candidate;
            }
        }
    } catch (e) {}

    var cwdCandidate = files.path("./" + CONFIG.CHECKIN_SCRIPT_NAME);
    if (files.exists(cwdCandidate)) {
        return cwdCandidate;
    }
    return "";
}

function isNotificationEnabled() {
    try {
        var nm = context.getSystemService(Context.NOTIFICATION_SERVICE);
        if (nm && Build.VERSION.SDK_INT >= 24) {
            return nm.areNotificationsEnabled();
        }
    } catch (e) {}
    return true;
}

function isFloatyAllowed() {
    try {
        return !!(floaty && floaty.checkPermission && floaty.checkPermission());
    } catch (e) {
        return false;
    }
}

function isCheckinRunning() {
    try {
        var list = engines.all();
        for (var i = 0; i < list.length; i++) {
            if (String(list[i].getSource()).indexOf(CONFIG.CHECKIN_SCRIPT_NAME) !== -1) {
                return true;
            }
        }
    } catch (e) {}
    return false;
}

// ============================================================================
// 三、界面布局（纯 AutoX.js 原生 XML 控件）
// ============================================================================
ui.statusBarColor("#1E3A8A");

ui.layout(
    <vertical w="*" bg="#F1F5F9">
        <!-- 顶部标题栏 -->
        <vertical w="*" bg="#1E3A8A" padding="20 18 20 18">
            <text id="tvTitle" textSize="21sp" textStyle="bold" textColor="#FFFFFF" />
            <text id="tvSubtitle" textSize="13sp" textColor="#BFDBFE" marginTop="4" />
        </vertical>

        <scroll w="*">
            <vertical w="*" padding="12 12 12 24">

                <!-- 卡片 1：总开关（寒假/离校开关） -->
                <card w="*" cardCornerRadius="12dp" cardElevation="2dp" cardBackgroundColor="#FFFFFF" margin="2 0 2 12">
                    <vertical w="*" padding="16">
                        <horizontal w="*" gravity="center_vertical">
                            <vertical layout_weight="1">
                                <text id="tvSwitchTitle" textSize="17sp" textStyle="bold" textColor="#0F172A" />
                                <text id="tvWindowDesc" textSize="12sp" textColor="#64748B" marginTop="3" />
                            </vertical>
                            <Switch id="swMaster" />
                        </horizontal>
                        <frame w="*" bg="#E2E8F0" h="1dp" margin="0 12 0 10" />
                        <text id="tvSwitchHint" textSize="13sp" textStyle="bold" />
                    </vertical>
                </card>

                <!-- 卡片 2：今日打卡状态与最近运行记录 -->
                <card w="*" cardCornerRadius="12dp" cardElevation="2dp" cardBackgroundColor="#FFFFFF" margin="2 0 2 12">
                    <vertical w="*" padding="16">
                        <horizontal w="*" gravity="center_vertical">
                            <text text="今日打卡状态" textSize="16sp" textStyle="bold" textColor="#0F172A" layout_weight="1" />
                            <text id="tvTodayBadge" textSize="12sp" textStyle="bold" padding="10 4" />
                        </horizontal>
                        <text id="tvTodayDetail" textSize="13sp" textColor="#475569" marginTop="8" />
                        <frame w="*" bg="#E2E8F0" h="1dp" margin="0 12 0 10" />
                        <text text="最近一次运行记录" textSize="13sp" textStyle="bold" textColor="#334155" />
                        <text id="tvLastRun" textSize="12sp" textColor="#64748B" marginTop="4" />
                    </vertical>
                </card>

                <!-- 卡片 3：快捷调试与控制按钮 -->
                <card w="*" cardCornerRadius="12dp" cardElevation="2dp" cardBackgroundColor="#FFFFFF" margin="2 0 2 12">
                    <vertical w="*" padding="16">
                        <text text="快捷操作" textSize="16sp" textStyle="bold" textColor="#0F172A" marginBottom="10" />
                        <button id="btnTestRun"
                            w="*"
                            textSize="15sp"
                            textStyle="bold"
                            textColor="#FFFFFF"
                            bg="#2563EB"
                            h="46dp"
                            margin="0 0 0 10" />
                        <button id="btnResetToday"
                            w="*"
                            textSize="15sp"
                            textStyle="bold"
                            textColor="#1E293B"
                            bg="#E2E8F0"
                            h="46dp"
                            margin="0" />
                    </vertical>
                </card>

                <!-- 卡片 4：澎湃 OS 3 权限自检与跳转 -->
                <card w="*" cardCornerRadius="12dp" cardElevation="2dp" cardBackgroundColor="#FFFFFF" margin="2 0 2 12">
                    <vertical w="*" padding="16">
                        <text text="运行环境与澎湃 OS 3 权限自检" textSize="16sp" textStyle="bold" textColor="#0F172A" marginBottom="8" />

                        <horizontal id="rowAccessibility" w="*" gravity="center_vertical" padding="0 6">
                            <text text="无障碍服务（必需）" textSize="14sp" textColor="#334155" layout_weight="1" />
                            <text id="tvAccStatus" textSize="13sp" textStyle="bold" />
                        </horizontal>

                        <horizontal id="rowNotify" w="*" gravity="center_vertical" padding="0 6">
                            <text text="通知权限（22:45 兜底/掉登录提醒）" textSize="14sp" textColor="#334155" layout_weight="1" />
                            <text id="tvNotifyStatus" textSize="13sp" textStyle="bold" />
                        </horizontal>

                        <horizontal id="rowFloaty" w="*" gravity="center_vertical" padding="0 6">
                            <text text="悬浮窗权限（可选：3 秒预告横幅）" textSize="14sp" textColor="#334155" layout_weight="1" />
                            <text id="tvFloatyStatus" textSize="13sp" textStyle="bold" />
                        </horizontal>

                        <text text="提示：澎湃 OS 3 后台定时拉起应用，请务必在“应用信息”中开启 AutoX.js 的【自启动】、【后台弹出界面】、省电策略【无限制】及通知【悬浮通知】。"
                            textSize="12sp"
                            textColor="#64748B"
                            marginTop="8"
                            marginBottom="10" />

                        <button id="btnAppDetails"
                            w="*"
                            text="打开 AutoX.js 应用信息页（配置后台权限）"
                            textSize="14sp"
                            textColor="#1D4ED8"
                            bg="#DBEAFE"
                            h="44dp"
                            margin="0" />
                    </vertical>
                </card>

            </vertical>
        </scroll>
    </vertical>
);

// ============================================================================
// 四、状态刷新与交互逻辑
// ============================================================================
function initStaticTexts() {
    ui.tvTitle.setText(CONFIG.TEXTS.APP_TITLE);
    ui.tvSubtitle.setText(CONFIG.TEXTS.APP_SUBTITLE);
    ui.tvSwitchTitle.setText(CONFIG.TEXTS.SWITCH_TITLE);
    ui.tvWindowDesc.setText(CONFIG.WINDOW_DESC);
    ui.btnTestRun.setText(CONFIG.TEXTS.BTN_TEST);
    ui.btnResetToday.setText(CONFIG.TEXTS.BTN_RESET);
    try {
        ui.btnTestRun.setAllCaps(false);
        ui.btnResetToday.setAllCaps(false);
        ui.btnAppDetails.setAllCaps(false);
    } catch (e) {}
}

function formatModeLabel(mode) {
    if (mode === "manual_skipped") return "检测到今日已提前手动打卡（自动跳过）";
    if (mode === "test") return "测试模式确认签到成功";
    return "定时任务自动打卡成功";
}

function refreshUI() {
    isRefreshingUI = true;
    try {
        var enabled = storage.get("enabled", true) === true;
        ui.swMaster.setChecked(enabled);
        if (enabled) {
            ui.tvSwitchHint.setText(CONFIG.TEXTS.SWITCH_ON_HINT);
            ui.tvSwitchHint.setTextColor(colors.parseColor("#15803D"));
        } else {
            ui.tvSwitchHint.setText(CONFIG.TEXTS.SWITCH_OFF_HINT);
            ui.tvSwitchHint.setTextColor(colors.parseColor("#B91C1C"));
        }

        var today = getTodayDateStr();
        var checkedDate = storage.get("checked_in_date", "");
        var checkedTime = storage.get("checked_in_time", "");
        var checkedMode = storage.get("checked_in_mode", "auto");
        var roundDate = storage.get("round_date", "");
        var roundCount = (roundDate === today) ? (Number(storage.get("round_count", 0)) || 0) : 0;

        if (checkedDate === today) {
            ui.tvTodayBadge.setText(CONFIG.TEXTS.TODAY_DONE_BADGE);
            ui.tvTodayBadge.setTextColor(colors.parseColor("#15803D"));
            ui.tvTodayBadge.setBackgroundColor(colors.parseColor("#DCFCE7"));
            ui.tvTodayDetail.setText("日期：" + today + "  时间：" + (checkedTime || "未知") + "\n方式：" + formatModeLabel(checkedMode));
        } else {
            ui.tvTodayBadge.setText(CONFIG.TEXTS.TODAY_PENDING_BADGE);
            ui.tvTodayBadge.setTextColor(colors.parseColor("#B45309"));
            ui.tvTodayBadge.setBackgroundColor(colors.parseColor("#FEF3C7"));
            var extra = roundCount > 0 ? ("（今晚已尝试 " + roundCount + " 轮）") : "";
            var runningHint = isCheckinRunning() ? " · 后台监听中" : "";
            ui.tvTodayDetail.setText("日期：" + today + extra + runningHint);
        }

        var lastRunTime = storage.get("last_run_time", "");
        var lastRunStatus = storage.get("last_run_status", "暂无运行记录");
        ui.tvLastRun.setText(lastRunTime ? (lastRunTime + " | " + lastRunStatus) : lastRunStatus);

        // 权限状态刷新
        var accOk = (auto.service != null);
        ui.tvAccStatus.setText(accOk ? "已开启" : "未开启（点击设置）");
        ui.tvAccStatus.setTextColor(colors.parseColor(accOk ? "#15803D" : "#DC2626"));

        var notifyOk = isNotificationEnabled();
        ui.tvNotifyStatus.setText(notifyOk ? "已允许" : "未允许（点击设置）");
        ui.tvNotifyStatus.setTextColor(colors.parseColor(notifyOk ? "#15803D" : "#DC2626"));

        var floatyOk = isFloatyAllowed();
        ui.tvFloatyStatus.setText(floatyOk ? "已允许" : "未开启（降级 Toast）");
        ui.tvFloatyStatus.setTextColor(colors.parseColor(floatyOk ? "#15803D" : "#D97706"));
    } finally {
        isRefreshingUI = false;
    }
}

ui.swMaster.on("check", function (checked) {
    if (isRefreshingUI) return;
    storage.put("enabled", !!checked);
    toast(checked ? CONFIG.TEXTS.TOAST_SWITCH_ON : CONFIG.TEXTS.TOAST_SWITCH_OFF);
    refreshUI();
});

ui.btnResetToday.on("click", function () {
    storage.remove("checked_in_date");
    storage.remove("checked_in_time");
    storage.remove("checked_in_mode");
    storage.remove("reminder_sent_date");
    storage.remove("round_date");
    storage.remove("round_count");
    storage.remove("cooldown_until");
    toast(CONFIG.TEXTS.TOAST_RESET_OK);
    refreshUI();
});

ui.btnTestRun.on("click", function () {
    if (auto.service == null) {
        toast(CONFIG.TEXTS.TOAST_NO_ACCESSIBILITY);
        try {
            app.startActivity({ action: Settings.ACTION_ACCESSIBILITY_SETTINGS });
        } catch (e) {}
        return;
    }

    var scriptPath = resolveCheckinScriptPath();
    if (!scriptPath) {
        toast(CONFIG.TEXTS.TOAST_SCRIPT_NOT_FOUND);
        return;
    }

    storage.put("test_trigger_ts", Date.now());
    try {
        var parentDir = new java.io.File(scriptPath).getParent() || files.cwd();
        engines.execScriptFile(scriptPath, {
            path: parentDir,
            arguments: { testMode: true }
        });
    } catch (e) {
        toast("启动测试脚本失败：" + e);
    }
});

ui.rowAccessibility.on("click", function () {
    try {
        app.startActivity({ action: Settings.ACTION_ACCESSIBILITY_SETTINGS });
    } catch (e) {
        toast("无法打开无障碍设置，请手动前往系统设置");
    }
});

ui.rowNotify.on("click", function () {
    try {
        var intent = new Intent("android.settings.APP_NOTIFICATION_SETTINGS");
        intent.putExtra("android.provider.extra.APP_PACKAGE", context.getPackageName());
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    } catch (e) {
        ui.btnAppDetails.performClick();
    }
});

ui.rowFloaty.on("click", function () {
    try {
        var intent = new Intent(
            Settings.ACTION_MANAGE_OVERLAY_PERMISSION,
            Uri.parse("package:" + context.getPackageName())
        );
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    } catch (e) {
        ui.btnAppDetails.performClick();
    }
});

ui.btnAppDetails.on("click", function () {
    try {
        var intent = new Intent(
            Settings.ACTION_APPLICATION_DETAILS_SETTINGS,
            Uri.parse("package:" + context.getPackageName())
        );
        intent.addFlags(Intent.FLAG_ACTIVITY_NEW_TASK);
        context.startActivity(intent);
    } catch (e) {
        toast("打开应用信息失败：" + e);
    }
});

ui.emitter.on("resume", function () {
    refreshUI();
});

initStaticTexts();
refreshUI();
