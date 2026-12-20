/**
 * 本地备份自动化脚本 (backup_bot.js)
 * 作用：作为壳程序联网失败时的备用逻辑，执行基础的滑动与弹窗消除，确保业务不中断。
 * 兼容性说明：采用 ES5 编写，适配 AutoX.js (Rhino 引擎)。
 */

// 1. 确保无障碍服务已开启（必须在运行自动化操作前声明）
auto.waitFor();

// 2. 自适应屏幕分辨率（以 1080x2400 为开发基准进行坐标缩放）
setScreenMetrics(1080, 2400);

// 3. 启动后台守护线程：每隔 3 秒检测并点击常见弹窗
var dialogGuardThread = threads.start(function() {
    var popups = ["我知道了", "关闭", "开心收下", "残忍拒绝", "立即签到"];
    while (true) {
        try {
            for (var i = 0; i < popups.length; i++) {
                var btn = text(popups[i]).findOne(500); // 在 500 毫秒内查找按钮
                if (btn) {
                    log("【备份守护】检测到弹窗按钮: " + popups[i]);
                    // 如果控件本身不可点击，则通过坐标点击其中心点
                    if (!btn.click()) {
                        click(btn.bounds().centerX(), btn.bounds().centerY());
                    }
                    sleep(800); // 点击后稍微等待
                }
            }
        } catch (e) {
            log("【备份守护线程异常】: " + e.message);
        }
        sleep(3000); // 间隔 3 秒轮询一次
    }
});

// 4. 主循环：进行随机滑动
toastLog("本地备份脚本已启动！");
mainLoop();

function mainLoop() {
    while (true) {
        // 随机等待 7~16 秒
        var waitTime = random(7000, 16000);
        log("等待 " + (waitTime / 1000) + " 秒后滑动...");
        sleep(waitTime);

        // 模拟手势向上滑动（模拟翻看下一个视频）
        var startX = random(450, 650);
        var startY = random(1600, 1800);
        var endX = random(450, 650);
        var endY = random(400, 600);
        var duration = random(350, 500);

        log("开始滑动: 从 (" + startX + ", " + startY + ") 到 (" + endX + ", " + endY + ")，耗时 " + duration + "ms");
        swipe(startX, startY, endX, endY, duration);
    }
}
