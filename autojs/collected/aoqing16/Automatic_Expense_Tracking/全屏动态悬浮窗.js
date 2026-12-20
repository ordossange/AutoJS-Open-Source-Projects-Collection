/**
 * 全屏彩虹霓虹描边悬浮窗
 * 使用无障碍 Overlay 铺满含刘海的真实屏幕，内部透明且触摸穿透。
 * 可作为模块：开启() / 关闭() / 设置停止回调()
 */

importClass(android.view.WindowManager);
importClass(android.view.View);
importClass(android.util.DisplayMetrics);
importClass(android.content.Context);
importClass(android.graphics.Color);
importClass(android.graphics.Paint);
importClass(android.graphics.RectF);
importClass(android.graphics.PorterDuff);
importClass(android.graphics.SweepGradient);
importClass(android.graphics.Matrix);
importClass(android.graphics.PixelFormat);
importClass(android.os.Looper);

var ValueAnimator = android.animation.ValueAnimator;
var LinearInterpolator = android.view.animation.LinearInterpolator;

var HINT_TEXT = "自动记账中，请勿操作";
var HINT_SUB_TEXT = "使用音量减可停止运行";
var onStopCallback = null;

var globalWM = null;
var overlayView = null;
var animator = null;
var density = context.getResources().getDisplayMetrics().density;
var keyObserverBound = false;
var exitListenerBound = false;

var animation = {
    rotation: 0,
    pulse: 0,
};

function dp(value) {
    return Math.floor(value * density + 0.5);
}

function toJavaIntArray(values) {
    var array = java.lang.reflect.Array.newInstance(java.lang.Integer.TYPE, values.length);
    for (var i = 0; i < values.length; i++) {
        array[i] = values[i];
    }
    return array;
}

function toJavaFloatArray(values) {
    var array = java.lang.reflect.Array.newInstance(java.lang.Float.TYPE, values.length);
    for (var i = 0; i < values.length; i++) {
        array[i] = values[i];
    }
    return array;
}

function bindLifecycleHandlers() {
    if (!keyObserverBound) {
        keyObserverBound = true;
        events.observeKey();
        events.on("key_down", function (keyCode) {
            if (keyCode == 25) {
                toastLog("收到【音量-】信号，停止运行并关闭悬浮窗");
                关闭();
                if (typeof onStopCallback === "function") {
                    try {
                        onStopCallback();
                    } catch (ignored) { }
                }
                if (typeof module === "undefined") {
                    exit();
                }
            }
        });
    }
    if (!exitListenerBound) {
        exitListenerBound = true;
        events.on("exit", function () {
            try {
                ui.run(unmountOverlay);
            } catch (ignored) {
                unmountOverlay();
            }
        });
    }
}

function mountOverlay() {
    var accService = auto.service;
    if (accService == null) {
        throw new Error("无障碍服务实例为空，请重新开启无障碍权限！");
    }

    globalWM = accService.getSystemService(Context.WINDOW_SERVICE);

    var metrics = new DisplayMetrics();
    globalWM.getDefaultDisplay().getRealMetrics(metrics);
    var realWidth = metrics.widthPixels;
    var realHeight = metrics.heightPixels;
    density = metrics.density;

    var strokePaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    strokePaint.setStyle(Paint.Style.STROKE);
    strokePaint.setStrokeCap(Paint.Cap.ROUND);
    strokePaint.setStrokeJoin(Paint.Join.ROUND);
    strokePaint.setDither(true);

    var textPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    textPaint.setColor(Color.WHITE);
    textPaint.setTextAlign(Paint.Align.CENTER);
    textPaint.setFakeBoldText(true);
    textPaint.setTextSize(dp(26));
    textPaint.setShadowLayer(dp(10), 0, dp(2), Color.argb(220, 0, 0, 0));

    var textBgPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    textBgPaint.setStyle(Paint.Style.FILL);

    var subTextPaint = new Paint(Paint.ANTI_ALIAS_FLAG);
    subTextPaint.setColor(Color.rgb(220, 220, 220));
    subTextPaint.setTextAlign(Paint.Align.CENTER);
    subTextPaint.setTextSize(dp(13));
    subTextPaint.setShadowLayer(dp(6), 0, dp(1), Color.argb(180, 0, 0, 0));

    var shaderMatrix = new Matrix();
    var frameRect = new RectF();
    var textBgRect = new RectF();
    var rainbowShader = null;
    var shaderSize = { width: 0, height: 0 };
    var rainbowColors = toJavaIntArray([
        Color.rgb(255, 92, 214),
        Color.rgb(255, 86, 110),
        Color.rgb(255, 186, 72),
        Color.rgb(255, 238, 96),
        Color.rgb(132, 255, 168),
        Color.rgb(72, 232, 255),
        Color.rgb(92, 156, 255),
        Color.rgb(176, 102, 255),
        Color.rgb(255, 92, 214),
    ]);
    var rainbowPositions = toJavaFloatArray([
        0, 0.125, 0.25, 0.375, 0.5, 0.625, 0.75, 0.875, 1,
    ]);

    overlayView = new JavaAdapter(View, {
        onDraw: function (canvas) {
            var width = canvas.getWidth();
            var height = canvas.getHeight();
            if (!width || !height) {
                return;
            }

            canvas.drawColor(Color.TRANSPARENT, PorterDuff.Mode.CLEAR);

            var margin = dp(7);
            var radius = dp(42);
            frameRect.set(margin, margin, width - margin, height - margin);

            var cx = width / 2;
            var cy = height / 2;
            if (!rainbowShader || shaderSize.width !== width || shaderSize.height !== height) {
                rainbowShader = new SweepGradient(cx, cy, rainbowColors, rainbowPositions);
                shaderSize.width = width;
                shaderSize.height = height;
            }
            shaderMatrix.reset();
            shaderMatrix.setRotate(animation.rotation, cx, cy);
            rainbowShader.setLocalMatrix(shaderMatrix);
            strokePaint.setShader(rainbowShader);

            var pulse = animation.pulse;
            var glowLayers = [
                { width: dp(30 + pulse * 6), alpha: 28 },
                { width: dp(22 + pulse * 4), alpha: 48 },
                { width: dp(14 + pulse * 3), alpha: 88 },
                { width: dp(8 + pulse * 2), alpha: 160 },
                { width: dp(4.5), alpha: 255 },
            ];
            for (var i = 0; i < glowLayers.length; i++) {
                strokePaint.setStrokeWidth(glowLayers[i].width);
                strokePaint.setAlpha(glowLayers[i].alpha);
                canvas.drawRoundRect(frameRect, radius, radius, strokePaint);
            }

            textPaint.setAlpha(Math.floor(220 + pulse * 35));
            subTextPaint.setAlpha(Math.floor(190 + pulse * 30));
            var textWidth = textPaint.measureText(HINT_TEXT);
            var subWidth = subTextPaint.measureText(HINT_SUB_TEXT);
            var fm = textPaint.getFontMetrics();
            var subFm = subTextPaint.getFontMetrics();
            var textHeight = fm.descent - fm.ascent;
            var subHeight = subFm.descent - subFm.ascent;
            var lineGap = dp(8);
            var blockHeight = textHeight + lineGap + subHeight;
            var padX = dp(28);
            var padY = dp(16);
            var boxWidth = Math.max(textWidth, subWidth);
            textBgRect.set(
                cx - boxWidth / 2 - padX,
                cy - blockHeight / 2 - padY,
                cx + boxWidth / 2 + padX,
                cy + blockHeight / 2 + padY
            );
            textBgPaint.setColor(Color.argb(Math.floor(168 + pulse * 24), 0, 0, 0));
            canvas.drawRoundRect(textBgRect, dp(22), dp(22), textBgPaint);
            var titleBaseline = cy - blockHeight / 2 + textHeight - fm.descent;
            var subBaseline = titleBaseline + lineGap + subHeight - subFm.descent;
            canvas.drawText(HINT_TEXT, cx, titleBaseline, textPaint);
            canvas.drawText(HINT_SUB_TEXT, cx, subBaseline, subTextPaint);
        },
    }, accService);
    overlayView.setWillNotDraw(false);

    var params = new WindowManager.LayoutParams();
    params.type = WindowManager.LayoutParams.TYPE_ACCESSIBILITY_OVERLAY;
    params.flags = WindowManager.LayoutParams.FLAG_FULLSCREEN |
        WindowManager.LayoutParams.FLAG_LAYOUT_IN_SCREEN |
        WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS |
        WindowManager.LayoutParams.FLAG_NOT_TOUCHABLE |
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE;

    if (android.os.Build.VERSION.SDK_INT >= android.os.Build.VERSION_CODES.P) {
        params.layoutInDisplayCutoutMode = WindowManager.LayoutParams.LAYOUT_IN_DISPLAY_CUTOUT_MODE_SHORT_EDGES;
    }

    params.width = realWidth;
    params.height = realHeight;
    params.x = 0;
    params.y = 0;
    params.format = PixelFormat.TRANSLUCENT;

    overlayView.setSystemUiVisibility(
        View.SYSTEM_UI_FLAG_LAYOUT_STABLE |
        View.SYSTEM_UI_FLAG_LAYOUT_HIDE_NAVIGATION |
        View.SYSTEM_UI_FLAG_LAYOUT_FULLSCREEN |
        View.SYSTEM_UI_FLAG_HIDE_NAVIGATION |
        View.SYSTEM_UI_FLAG_FULLSCREEN |
        View.SYSTEM_UI_FLAG_IMMERSIVE_STICKY
    );

    globalWM.addView(overlayView, params);

    animator = ValueAnimator.ofFloat(0, 1);
    animator.setDuration(7200);
    animator.setRepeatCount(ValueAnimator.INFINITE);
    animator.setInterpolator(new LinearInterpolator());
    animator.addUpdateListener(function (valueAnimator) {
        var progress = valueAnimator.getAnimatedValue();
        animation.rotation = progress * 360;
        animation.pulse = (Math.sin(progress * Math.PI * 6) + 1) / 2;
        if (overlayView) {
            overlayView.invalidate();
        }
    });
    animator.start();
}

function unmountOverlay() {
    try {
        if (animator) {
            animator.cancel();
            animator = null;
        }
    } catch (ignored) { }
    try {
        if (globalWM != null && overlayView != null) {
            globalWM.removeView(overlayView);
        }
    } catch (ignored) { }
    overlayView = null;
}

function runOnUiAndWait(task) {
    if (Looper.myLooper() == Looper.getMainLooper()) {
        try {
            task();
            return { done: true, ok: true, error: null };
        } catch (e) {
            return { done: true, ok: false, error: e };
        }
    }
    var result = { done: false, ok: false, error: null };
    ui.run(function () {
        try {
            task();
            result.ok = true;
        } catch (e) {
            result.error = e;
        }
        result.done = true;
    });
    while (!result.done) {
        sleep(20);
    }
    return result;
}

function 设置停止回调(callback) {
    onStopCallback = callback;
}

function 设置文案(主文案, 副文案) {
    if (主文案) HINT_TEXT = String(主文案);
    if (副文案 != null) HINT_SUB_TEXT = String(副文案);
    if (overlayView) {
        ui.run(function () {
            if (overlayView) overlayView.invalidate();
        });
    }
}

function 开启() {
    auto.waitFor();
    bindLifecycleHandlers();
    if (overlayView != null) {
        return true;
    }
    var result = runOnUiAndWait(mountOverlay);
    if (!result.ok) {
        toastLog("挂载全屏悬浮窗失败: " + result.error);
        return false;
    }
    log("✅ 全屏悬浮窗已开启");
    return true;
}

function 关闭() {
    if (overlayView == null && animator == null) {
        return true;
    }
    var result = runOnUiAndWait(unmountOverlay);
    if (!result.ok) {
        log("关闭全屏悬浮窗失败: " + result.error);
        return false;
    }
    log("✅ 全屏悬浮窗已关闭");
    return true;
}

var 悬浮窗接口 = {
    开启: 开启,
    关闭: 关闭,
    设置停止回调: 设置停止回调,
    设置文案: 设置文案,
};

if (typeof module !== "undefined") {
    module.exports = 悬浮窗接口;
}
if (typeof exports !== "undefined") {
    exports.开启 = 开启;
    exports.关闭 = 关闭;
    exports.设置停止回调 = 设置停止回调;
}

var 当前源 = "";
try {
    当前源 = String(engines.myEngine().source);
} catch (ignored) { }
if (当前源.indexOf("全屏动态悬浮窗") !== -1) {
    开启();
    setInterval(function () { }, 1000);
}
