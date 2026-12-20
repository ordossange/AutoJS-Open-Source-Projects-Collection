// 该模块用于在仪表盘中显示一个悬浮窗（不需要 adb）

// 查找仪表盘屏幕
function findDisplay() {
    const displayManager = context.getSystemService(android.app.Service.DISPLAY_SERVICE);
    const arr = Array.from(displayManager.getDisplays());

    return arr.find(d => d.name && d.name.includes("XDJAScreenProjection") && d.name.endsWith("_1")) ||
        arr.find(d => d.name && d.name.includes("XDJAScreenProjection")) ||
        displayManager.getDisplay(2);
}

if (typeof module !== "undefined") module.exports = function(view, gravity = null, x = null, y = null) {
    importClass(android.app.Service);
    importClass(android.graphics.PixelFormat);
    importClass(android.view.Gravity);
    importClass(android.view.WindowManager);

    const lp = new WindowManager.LayoutParams(
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.WRAP_CONTENT,
        WindowManager.LayoutParams.TYPE_APPLICATION_OVERLAY,
        WindowManager.LayoutParams.FLAG_NOT_FOCUSABLE |
        WindowManager.LayoutParams.FLAG_NOT_TOUCH_MODAL |
        WindowManager.LayoutParams.FLAG_LAYOUT_NO_LIMITS,
        PixelFormat.TRANSLUCENT);
    lp.gravity = gravity !== null ? gravity : Gravity.TOP | Gravity.START;
    lp.x = x !== null ? x : 80;
    lp.y = y !== null ? y : 80;

    const windowService = context.createDisplayContext(findDisplay())
        .getSystemService(Service.WINDOW_SERVICE);

    windowService.addView(view, lp);

    return {
        close: function() {
            windowService.removeView(view);
        }
    };
};
