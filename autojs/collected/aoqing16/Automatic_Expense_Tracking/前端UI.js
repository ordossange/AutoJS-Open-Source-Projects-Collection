"ui";

/**
 * 自动化操作记账控制台
 * - 控制台：立即启动 / 定时启动
 * - 解锁配置：密码、确认键、测试解锁
 */

importClass(android.view.Gravity);
importClass(android.widget.LinearLayout);
importClass(android.widget.NumberPicker);
importClass(android.widget.TextView);
importClass(android.app.AlarmManager);
importClass(android.app.PendingIntent);
importClass(android.content.BroadcastReceiver);
importClass(android.content.Context);
importClass(android.content.Intent);
importClass(android.content.IntentFilter);
importClass(android.os.Build);
importClass(android.os.PowerManager);

function 解析前端项目根目录() {
    var 项目名 = "自动化操作记账";
    var cwd = engines.myEngine().cwd();
    var projectRoot = "";
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目名) + 项目名.length);
    } else {
        projectRoot = files.join(cwd, 项目名);
    }
    return files.join(projectRoot, "/");
}

var 前端项目根目录 = 解析前端项目根目录();
log("📄 项目根目录: " + 前端项目根目录);
var 业务模块 = require(files.join(前端项目根目录, "main.js"));
var 解锁配置页模块 = require(files.join(前端项目根目录, "解锁配置页模块.js"));

var 定时器 = null;
var 每日定时 = null; // { hour, minute }
var 闹钟接收器 = null;
var 定时WakeLock = null;
var 上次触发日 = "";
var 闹钟动作 = context.getPackageName() + ".DAILY_COLLECT";
var 闹钟请求码 = 71401;

ui.layout(
    <vertical>
        <appbar>
            <toolbar id="toolbar" title="自动化操作记账" />
            <tabs id="tabs" />
        </appbar>
        <viewpager id="viewpager">
            {/* 控制台 */}
            <scroll>
                <vertical gravity="center" padding="24">
                    <text text="自动化操作记账控制台" textSize="20sp" textStyle="bold" gravity="center" marginBottom="8" />
                    <text text="任务顺序：先微信账单，再支付宝账单" textSize="13sp" textColor="#888888" gravity="center" marginBottom="12" />
                    <text id="txtStatus" text="当前未开启每日定时" textSize="14sp" textColor="#666666" gravity="center" marginBottom="36" />
                    <button id="btnImmediate" text="立即启动（微信→支付宝）" textColor="#ffffff" bg="#4CAF50" h="60" marginBottom="16" />
                    <button id="btnScheduled" text="定时启动" textColor="#ffffff" bg="#2196F3" h="60" marginBottom="16" />
                    <button id="btnCancelSchedule" text="取消每日定时" textColor="#ffffff" bg="#9E9E9E" h="50" />
                </vertical>
            </scroll>

            {/* 解锁配置 */}
            <scroll>
                <vertical padding="24">
                    <text text="解锁类型" textSize="14sp" marginBottom="4" />
                    <spinner id="spType" entries="数字密码|混合密码" marginBottom="16" />

                    <input id="inputPwd" password="true" hint="请输入密码" marginBottom="16" />

                    <button id="btnSave" text="保存" textColor="#ffffff" bg="#4CAF50" h="52" marginBottom="10" />
                    <button id="btnClear" text="清除" textColor="#ffffff" bg="#9E9E9E" h="52" marginBottom="10" />
                    <button id="btnTestUnlock" text="开始测试自动解锁" textColor="#ffffff" bg="#FF9800" h="52" marginBottom="24" />

                    <text text="确认键" textSize="14sp" marginBottom="4" />
                    <text
                        text="如果输入密码后会自动解锁，此项可忽视。"
                        textSize="12sp"
                        textColor="#888888"
                        marginBottom="8"
                    />
                    <horizontal>
                        <text
                            id="txtCoordBox"
                            text="获取确认键坐标"
                            textSize="14sp"
                            textColor="#2196F3"
                            gravity="center"
                            padding="12"
                            bg="#F0F0F0"
                            layout_weight="1"
                            h="48"
                        />
                        <button
                            id="btnReRecord"
                            text="重新录入"
                            textColor="#ffffff"
                            bg="#607D8B"
                            w="100"
                            h="48"
                            marginLeft="8"
                        />
                    </horizontal>
                </vertical>
            </scroll>
        </viewpager>
    </vertical>
);

ui.viewpager.setTitles(["控制台", "解锁配置"]);
ui.tabs.setupWithViewPager(ui.viewpager);

activity.setSupportActionBar(ui.toolbar);

ui.btnImmediate.on("click", function () {
    立即启动();
});

ui.btnScheduled.on("click", function () {
    弹出时间滑块();
});

ui.btnCancelSchedule.on("click", function () {
    取消每日定时();
});

var 解锁页 = 解锁配置页模块.创建解锁配置页(前端项目根目录);
解锁页.启动();

ui.viewpager.on("page_selected", function (index) {
    if (index === 1) {
        解锁页.刷新确认键展示();
    }
});

function pad2(value) {
    value = Number(value);
    return (value < 10 ? "0" : "") + value;
}

function 立即启动() {
    auto.waitFor();
    toastLog("已点击【立即启动】，将先采集微信再采集支付宝...");
    业务模块.在后台运行();
}

function 创建数字滚轮(min, max, value) {
    var picker = new NumberPicker(activity);
    var labels = [];
    for (var i = min; i <= max; i++) {
        labels.push(pad2(i));
    }
    picker.setMinValue(min);
    picker.setMaxValue(max);
    picker.setDisplayedValues(labels);
    picker.setValue(value);
    picker.setWrapSelectorWheel(true);
    picker.setDescendantFocusability(NumberPicker.FOCUS_BLOCK_DESCENDANTS);
    return picker;
}

function 弹出时间滑块() {
    var now = new Date();
    var container = new LinearLayout(activity);
    container.setOrientation(LinearLayout.HORIZONTAL);
    container.setGravity(Gravity.CENTER);
    container.setPadding(40, 30, 40, 10);

    var hourWrap = new LinearLayout(activity);
    hourWrap.setOrientation(LinearLayout.VERTICAL);
    hourWrap.setGravity(Gravity.CENTER);
    var hourLabel = new TextView(activity);
    hourLabel.setText("时");
    hourLabel.setGravity(Gravity.CENTER);
    hourLabel.setTextSize(16);
    hourLabel.setPadding(0, 0, 0, 12);
    var hourPicker = 创建数字滚轮(0, 23, now.getHours());
    hourWrap.addView(hourLabel);
    hourWrap.addView(hourPicker);

    var minuteWrap = new LinearLayout(activity);
    minuteWrap.setOrientation(LinearLayout.VERTICAL);
    minuteWrap.setGravity(Gravity.CENTER);
    var minuteLabel = new TextView(activity);
    minuteLabel.setText("分");
    minuteLabel.setGravity(Gravity.CENTER);
    minuteLabel.setTextSize(16);
    minuteLabel.setPadding(0, 0, 0, 12);
    var minutePicker = 创建数字滚轮(0, 59, now.getMinutes());
    minuteWrap.addView(minuteLabel);
    minuteWrap.addView(minutePicker);

    var colLp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
    container.addView(hourWrap, colLp);
    container.addView(minuteWrap, colLp);

    dialogs.build({
        title: "选择定时启动时间",
        customView: container,
        positive: "确定",
        negative: "取消",
        wrapInScrollView: false,
    }).on("positive", function () {
        预约启动(hourPicker.getValue(), minutePicker.getValue());
    }).show();
}

function 计算距下次延迟(hour, minute) {
    var now = new Date();
    var target = new Date();
    target.setHours(Number(hour), Number(minute), 0, 0);
    if (target.getTime() <= now.getTime()) {
        target.setDate(target.getDate() + 1);
    }
    return target.getTime() - now.getTime();
}

function 格式化剩余时间(ms) {
    var totalMin = Math.max(0, Math.floor(ms / 60000));
    var hours = Math.floor(totalMin / 60);
    var mins = totalMin % 60;
    if (hours > 0) return hours + "小时" + mins + "分";
    return mins + "分";
}

function 刷新定时状态文案() {
    if (!每日定时) {
        ui.txtStatus.setText("当前未开启每日定时");
        return;
    }
    var delay = 计算距下次延迟(每日定时.hour, 每日定时.minute);
    var timeText = pad2(每日定时.hour) + ":" + pad2(每日定时.minute);
    ui.txtStatus.setText("每日 " + timeText + " 启动（距下次约 " + 格式化剩余时间(delay) + "）");
}

function 今日键() {
    var d = new Date();
    return d.getFullYear() + "-" + (d.getMonth() + 1) + "-" + d.getDate();
}

function 闹钟PendingFlags() {
    var flags = PendingIntent.FLAG_UPDATE_CURRENT;
    if (Build.VERSION.SDK_INT >= 23) {
        flags |= PendingIntent.FLAG_IMMUTABLE;
    }
    return flags;
}

function 构建闹钟Intent() {
    var intent = new Intent(闹钟动作);
    intent.setPackage(context.getPackageName());
    return intent;
}

function 获取闹钟PendingIntent() {
    return PendingIntent.getBroadcast(context, 闹钟请求码, 构建闹钟Intent(), 闹钟PendingFlags());
}

function 注册闹钟接收器() {
    if (闹钟接收器) return;
    闹钟接收器 = new JavaAdapter(BroadcastReceiver, {
        onReceive: function () {
            threads.start(function () {
                定时任务到期("alarm");
            });
        },
    });
    var filter = new IntentFilter(闹钟动作);
    try {
        if (Build.VERSION.SDK_INT >= 33 && Context.RECEIVER_NOT_EXPORTED) {
            context.registerReceiver(闹钟接收器, filter, Context.RECEIVER_NOT_EXPORTED);
        } else {
            context.registerReceiver(闹钟接收器, filter);
        }
        log("📅 已注册息屏闹钟接收器");
    } catch (e) {
        log("注册闹钟接收器失败: " + e);
        try {
            context.registerReceiver(闹钟接收器, filter);
        } catch (e2) {
            log("降级注册仍失败: " + e2);
        }
    }
}

function 取消系统闹钟() {
    try {
        var am = context.getSystemService(Context.ALARM_SERVICE);
        var pi = 获取闹钟PendingIntent();
        am.cancel(pi);
        pi.cancel();
    } catch (e) {
        log("取消系统闹钟失败: " + e);
    }
}

function 设置系统闹钟(triggerAt) {
    注册闹钟接收器();
    取消系统闹钟();
    var am = context.getSystemService(Context.ALARM_SERVICE);
    var opPi = 获取闹钟PendingIntent();
    try {
        if (Build.VERSION.SDK_INT >= 21) {
            var showIntent = new Intent(context, activity.getClass());
            showIntent.setFlags(Intent.FLAG_ACTIVITY_SINGLE_TOP);
            var showPi = PendingIntent.getActivity(context, 闹钟请求码 + 1, showIntent, 闹钟PendingFlags());
            am.setAlarmClock(new AlarmManager.AlarmClockInfo(triggerAt, showPi), opPi);
        } else {
            am.setExact(AlarmManager.RTC_WAKEUP, triggerAt, opPi);
        }
        log("📅 已设置系统唤醒闹钟: " + new Date(triggerAt).toString());
        return true;
    } catch (e) {
        log("设置系统闹钟失败: " + e);
        try {
            if (Build.VERSION.SDK_INT >= 23) {
                am.setExactAndAllowWhileIdle(AlarmManager.RTC_WAKEUP, triggerAt, opPi);
            } else {
                am.setExact(AlarmManager.RTC_WAKEUP, triggerAt, opPi);
            }
            return true;
        } catch (e2) {
            log("降级设置闹钟仍失败: " + e2);
            return false;
        }
    }
}

function 获取定时WakeLock() {
    if (定时WakeLock) return 定时WakeLock;
    var pm = context.getSystemService(Context.POWER_SERVICE);
    定时WakeLock = pm.newWakeLock(
        PowerManager.PARTIAL_WAKE_LOCK,
        "自动化操作记账:DailyCollect"
    );
    定时WakeLock.setReferenceCounted(false);
    return 定时WakeLock;
}

function 定时任务到期(来源) {
    if (!每日定时) return;
    var day = 今日键();
    if (上次触发日 === day) {
        log("⏰ 今日定时已执行过，忽略重复触发 source=" + 来源);
        return;
    }
    上次触发日 = day;
    log("⏰ 定时触发 source=" + 来源 + "，准备唤醒并采集");

    var 采集前息屏 = true;
    try {
        采集前息屏 = !device.isScreenOn();
    } catch (ignored) { }
    log("⏰ 定时触发时屏幕: " + (采集前息屏 ? "息屏" : "亮屏"));

    try {
        var wl = 获取定时WakeLock();
        if (!wl.isHeld()) wl.acquire(5 * 60 * 1000);
    } catch (e) {
        log("申请 WakeLock 失败: " + e);
    }
    try { device.wakeUp(); } catch (ignored) { }

    toastLog("每日定时已到，开始微信→支付宝采集");
    auto.waitFor();
    业务模块.在后台运行({ 采集前息屏: 采集前息屏 });
    安排下一次每日任务();
    ui.run(刷新定时状态文案);
}

function 安排下一次每日任务() {
    if (!每日定时) return;
    if (定时器) {
        clearTimeout(定时器);
        定时器 = null;
    }
    var delay = 计算距下次延迟(每日定时.hour, 每日定时.minute);
    var triggerAt = new Date().getTime() + delay;
    log("📅 已安排下次每日任务，延迟 " + delay + " ms");
    设置系统闹钟(triggerAt);
    // 亮屏时的兜底；与系统闹钟互斥靠“今日已触发”去重
    定时器 = setTimeout(function () {
        定时器 = null;
        定时任务到期("timeout");
    }, delay);
    ui.run(刷新定时状态文案);
}

function 预约启动(hour, minute) {
    每日定时 = {
        hour: Number(hour),
        minute: Number(minute),
    };
    上次触发日 = "";
    安排下一次每日任务();
    var status = "已开启每日定时 " + pad2(hour) + ":" + pad2(minute);
    toastLog(status + "（息屏也可唤醒）");
}

function 取消每日定时() {
    每日定时 = null;
    上次触发日 = "";
    if (定时器) {
        clearTimeout(定时器);
        定时器 = null;
    }
    取消系统闹钟();
    try {
        if (定时WakeLock && 定时WakeLock.isHeld()) 定时WakeLock.release();
    } catch (ignored) { }
    ui.txtStatus.setText("当前未开启每日定时");
    toastLog("已取消每日定时");
}
