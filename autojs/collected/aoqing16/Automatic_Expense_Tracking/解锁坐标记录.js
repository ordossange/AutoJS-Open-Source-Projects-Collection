auto.waitFor();

/**
 * 解锁坐标记录器（确认键单点标定）
 * - 无障碍 TYPE_ACCESSIBILITY_OVERLAY 全屏透明捕获层
 * - 最多记录 1 个坐标
 * - 按钮：开始记录 / 保存 / 重新记录 / 退出
 * - 保存或退出后销毁悬浮窗并结束脚本
 * - 音量减退出
 */

importClass(android.view.WindowManager);
importClass(android.view.View);
importClass(android.view.Gravity);
importClass(android.widget.LinearLayout);
importClass(android.widget.Button);
importClass(android.graphics.Color);
importClass(android.graphics.PixelFormat);
importClass(android.graphics.drawable.GradientDrawable);
importClass(android.util.DisplayMetrics);
importClass(android.content.Context);
importClass(android.os.Build);
importClass(android.view.MotionEvent);
importClass(android.graphics.Paint);
importClass(android.graphics.PorterDuff);
importClass(android.graphics.Typeface);

function 解析项目根目录() {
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

var 根目录 = 解析项目根目录();
var 保存路径 = files.join(根目录, "解锁坐标记录.json");

var globalWM = null;
var controlView = null;
var captureView = null;
var density = 1;
var realWidth = device.width;
var realHeight = device.height;

var 正在记录 = false;
var 坐标点 = null; // 最多一个
var btnStart = null;
var 已退出 = false;

function dp(v) {
    return Math.floor(v * density + 0.5);
}

function 圆角背景(color, radiusDp) {
    var d = new GradientDrawable();
    d.setColor(color);
    d.setCornerRadius(dp(radiusDp || 10));
    return d;
}

function 创建按钮(text, bgColor) {
    var btn = new Button(auto.service);
    btn.setText(text);
    btn.setTextColor(Color.WHITE);
    btn.setTextSize(13);
    btn.setAllCaps(false);
    btn.setPadding(dp(8), dp(8), dp(8), dp(8));
    btn.setBackground(圆角背景(bgColor, 8));
    return btn;
}

function 刷新开始按钮() {
    if (!btnStart) return;
    ui.run(function () {
        btnStart.setText(正在记录 ? "记录中…" : "开始记录");
        btnStart.setBackground(圆角背景(
            正在记录 ? Color.parseColor("#FF9800") : Color.parseColor("#4CAF50"),
            8
        ));
    });
}

function 清理() {
    if (已退出) return;
    已退出 = true;
    正在记录 = false;
    try { 移除捕获层(); } catch (ignored) { }
    try {
        if (globalWM && controlView) globalWM.removeView(controlView);
    } catch (ignored2) { }
    controlView = null;
}

function 退出记录器(msg) {
    if (msg) toastLog(msg);
    ui.run(清理);
    exit();
}

function 保存坐标到文件() {
    if (!坐标点) {
        toast("请先点击确认键位置");
        return;
    }
    var data = {
        savedAt: new Date().toISOString(),
        screen: { width: realWidth, height: realHeight },
        point: { x: 坐标点.x, y: 坐标点.y },
        points: [{ x: 坐标点.x, y: 坐标点.y, index: 1 }],
        pathArray: [[坐标点.x, 坐标点.y]],
    };
    files.write(保存路径, JSON.stringify(data, null, 2));
    log("确认键坐标 = [" + 坐标点.x + ", " + 坐标点.y + "]");
    退出记录器("已保存确认键坐标\n(" + 坐标点.x + "," + 坐标点.y + ")");
}

function 构建窗口参数(width, height, touchable) {
    var params = new WindowManager.LayoutParams();
    params.type = WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY;
    params.format = PixelFormat.TRANSLUCENT;
    params.gravity = Gravity.TOP | Gravity.START;
    params.x = 0;
    params.y = 0;
    params.width = width;
    params.height = height;
    params.flags = WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN
        | WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS
        | WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE;
    if (!touchable) {
        params.flags |= WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE;
    }
    if (Build.VERSION.SDK_INT >= Build.VERSION_CODES.P) {
        params.layoutInDisplayCutoutMode =
            WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
    }
    return params;
}

function 置顶控制条() {
    if (!controlView || !globalWM) return;
    try {
        globalWM.removeView(controlView);
        globalWM.addView(controlView, controlView.getLayoutParams());
    } catch (e) {
        log("置顶控制条失败: " + e);
    }
}

function 挂载捕获层() {
    if (captureView) return;

    var dotPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    var ringPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    ringPaint.setStyle(Paint.Style.STROKE);
    ringPaint.setStrokeWidth(dp(2));
    var textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    textPaint.setColor(Color.WHITE);
    textPaint.setTextAlign(Paint.Align.CENTER);
    textPaint.setTypeface(Typeface.DEFAULT_BOLD);
    textPaint.setShadowLayer(dp(3), 0, dp(1), Color.argb(200, 0, 0, 0));

    captureView = new JavaAdapter(View, {
        onDraw: function (canvas) {
            canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);
            if (!坐标点) return;
            var m = 坐标点;
            ringPaint.setColor(Color.argb(230, 0, 230, 180));
            canvas.drawCircle(m.x, m.y, dp(16), ringPaint);
            dotPaint.setColor(Color.argb(210, 0, 200, 160));
            canvas.drawCircle(m.x, m.y, dp(8), dotPaint);
            textPaint.setTextSize(dp(13));
            canvas.drawText("确认键", m.x, m.y - dp(20), textPaint);
            textPaint.setTextSize(dp(11));
            canvas.drawText("(" + m.x + "," + m.y + ")", m.x, m.y + dp(28), textPaint);
        },
        onTouchEvent: function (event) {
            if (!正在记录) return false;
            if (event.getAction() === MotionEvent.ACTION_UP) {
                var x = Math.round(event.getRawX());
                var y = Math.round(event.getRawY());
                if (y < dp(110)) return false;

                if (坐标点) {
                    toast("已记录过，请点「重新记录」后再标");
                    return true;
                }

                坐标点 = { x: x, y: y, t: new Date().getTime() };
                log("📍 确认键 => [" + x + ", " + y + "]");
                toast("已记录 (" + x + "," + y + ")");
                this.invalidate();
                return true;
            }
            return true;
        },
    }, auto.service);

    captureView.setSystemUiVisibility(
        View.SYSTEM_UI_FLAG_LAYOUT_STABLE
        | View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN
        | View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION
    );
    captureView.setBackgroundColor(Color.TRANSPARENT);

    var params = 构建窗口参数(realWidth, realHeight, true);
    globalWM.addView(captureView, params);
}

function 移除捕获层() {
    if (!captureView) return;
    try {
        globalWM.removeView(captureView);
    } catch (ignored) { }
    captureView = null;
}

function 开始记录() {
    if (正在记录) {
        toast("已在记录中");
        return;
    }
    正在记录 = true;
    挂载捕获层();
    置顶控制条();
    刷新开始按钮();
    toastLog("开始记录：请点击确认键位置（仅 1 点）");
}

function 重新记录() {
    坐标点 = null;
    if (正在记录 && captureView) {
        captureView.invalidate();
    } else {
        移除捕获层();
        正在记录 = true;
        挂载捕获层();
        置顶控制条();
    }
    刷新开始按钮();
    toastLog("已清空，请重新点击确认键");
}

function 挂载控制条() {
    var accService = auto.service;
    if (!accService) {
        throw new Error("无障碍未开启");
    }
    globalWM = accService.getSystemService(Context.WINDOW_SERVICE);

    var metrics = new DisplayMetrics();
    globalWM.getDefaultDisplay().getRealMetrics(metrics);
    realWidth = metrics.widthPixels;
    realHeight = metrics.heightPixels;
    density = metrics.density;

    var root = new LinearLayout(accService);
    root.setOrientation(LinearLayout.HORIZONTAL);
    root.setPadding(dp(6), dp(8), dp(6), dp(8));
    root.setBackground(圆角背景(Color.argb(200, 20, 24, 36), 12));

    btnStart = 创建按钮("开始记录", Color.parseColor("#4CAF50"));
    var btnSave = 创建按钮("保存", Color.parseColor("#2196F3"));
    var btnReset = 创建按钮("重新记录", Color.parseColor("#FF9800"));
    var btnExit = 创建按钮("退出", Color.parseColor("#F44336"));

    var lp = new LinearLayout.LayoutParams(0, LinearLayout.LayoutParams.WRAP_CONTENT, 1);
    lp.setMargins(dp(3), 0, dp(3), 0);
    root.addView(btnStart, lp);
    root.addView(btnSave, lp);
    root.addView(btnReset, lp);
    root.addView(btnExit, lp);

    btnStart.setOnClickListener(new android.view.View.OnClickListener({
        onClick: function () { 开始记录(); },
    }));
    btnSave.setOnClickListener(new android.view.View.OnClickListener({
        onClick: function () { 保存坐标到文件(); },
    }));
    btnReset.setOnClickListener(new android.view.View.OnClickListener({
        onClick: function () { 重新记录(); },
    }));
    btnExit.setOnClickListener(new android.view.View.OnClickListener({
        onClick: function () { 退出记录器("已退出坐标记录"); },
    }));

    controlView = root;
    var panelW = Math.min(realWidth - dp(16), dp(400));
    var params = 构建窗口参数(panelW, WindowManager.LayoutParams.WRAP_CONTENT, true);
    params.x = Math.floor((realWidth - panelW) / 2);
    params.y = dp(36);
    params.flags |= WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL;
    globalWM.addView(controlView, params);
    刷新开始按钮();
}

events.observeKey();
events.on("key_down", function (keyCode) {
    if (keyCode == 25) {
        退出记录器("音量减：退出");
    }
});
events.on("exit", function () {
    ui.run(清理);
});

ui.run(function () {
    try {
        if (!auto.service) {
            toastLog("请先开启无障碍权限");
            return;
        }
        挂载控制条();
        toastLog("坐标记录器已启动\n进入密码页后点「开始记录」标定确认键");
    } catch (e) {
        toastLog("挂载失败: " + e);
        log(e);
    }
});

setInterval(function () { }, 1000);
