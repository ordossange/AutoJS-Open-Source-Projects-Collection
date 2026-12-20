/**
 * 远程动态执行脚本 (remote_video_bot.js)
 * 作用：部署在云端。被壳程序下载后在本地动态执行，负责主要的短视频自动刷取、弹窗消除及防封控模拟。
 * 兼容性说明：采用 ES5 编写，适配 AutoX.js (Rhino 引擎)。
 */

// 1. 启动安全检查与无障碍等待
auto.waitFor();

// 2. 自适应屏幕坐标（以 1080x2400 宽屏比例为基底，AutoX.js 会根据不同手机屏幕自动缩放比例）
setScreenMetrics(1080, 2400);

// 3. 开启多线程常驻守护程序：消除常见弹窗
var popupGuard = threads.start(function() {
    var dialogKeywords = ["我知道了", "关闭", "开心收下", "残忍拒绝", "立即签到", "确认", "同意"];
    while (true) {
        try {
            for (var i = 0; i < dialogKeywords.length; i++) {
                // 限时 500ms 搜索对应文本的控件
                var btn = text(dialogKeywords[i]).findOne(500);
                if (btn) {
                    log("【远程守护线程】检测到遮挡弹窗，文字内容: " + dialogKeywords[i]);
                    // 先尝试控件本身的 click 触发，若返回 false 则使用物理坐标强制点击
                    if (!btn.click()) {
                        click(btn.bounds().centerX(), btn.bounds().centerY());
                    }
                    sleep(1000); // 消除后等待 1 秒缓冲，避免频繁操作
                }
            }
        } catch (e) {
            log("【远程守护线程异常】: " + e.message);
        }
        sleep(3000); // 每隔 3 秒轮询扫描一次屏幕
    }
});

// 4. 主程序核心循环
var videoCounter = 0; // 累计刷视频计数器
toastLog("【云端脚本】自动化刷短视频逻辑已成功装载！");

mainLoop();

function mainLoop() {
    while (true) {
        // 随机等待 7~16 秒观影时间
        var watchTime = random(7000, 16000);
        log("【主循环】正在观看当前视频，等待 " + (watchTime / 1000) + " 秒...");
        sleep(watchTime);

        // 增加计数器
        videoCounter++;
        log("【主循环】当前累计观看视频数: " + videoCounter);

        // 检查发呆机制：每刷满 20 个视频，随机“发呆” 1 ~ 2 分钟，规避行为检测
        if (videoCounter > 0 && videoCounter % 20 === 0) {
            var restTime = random(60000, 120000);
            toastLog("【防风控机制】已看 20 个视频，开始发呆休息 " + Math.round(restTime / 1000) + " 秒...");
            sleep(restTime);
            continue; // 休息完继续下一次循环
        }

        // 随机风控事件生成 (1-100 概率)
        var rate = random(1, 100);

        if (rate <= 5) {
            // 5% 概率向下滑动，回看前一个视频
            log("【风控动作】触发 5% 概率往下滑动（回看视频）");
            swipeDownVideo();
        } else if (rate > 5 && rate <= 15) {
            // 10% 概率双击点赞
            log("【风控动作】触发 10% 概率双击点赞");
            doubleClickLike();
        } else {
            // 85% 概率正常往上滑，刷下一个视频
            log("【常规操作】向上滑动，进入下一条视频");
            swipeUpVideo();
        }
    }
}

/**
 * 向上滑动（看下一个视频）
 */
function swipeUpVideo() {
    var startX = random(400, 700);
    var startY = random(1600, 1900); // 屏幕中下部起滑
    var endX = startX + random(-50, 50); // 允许少许X轴偏移，防检测
    var endY = random(400, 600); // 划至中上部
    var duration = random(300, 500); // 随机滑行时间 300~500ms

    swipe(startX, startY, endX, endY, duration);
}

/**
 * 向下滑动（回看上一个视频）
 */
function swipeDownVideo() {
    var startX = random(400, 700);
    var startY = random(500, 700); // 屏幕中上部起滑
    var endX = startX + random(-50, 50);
    var endY = random(1600, 1800); // 划至中下部
    var duration = random(350, 500);

    swipe(startX, startY, endX, endY, duration);
}

/**
 * 双击点赞
 */
function doubleClickLike() {
    // 随机点赞的中心区域坐标，模拟人类双击动作
    var likeX = 540 + random(-100, 100);
    var likeY = 1200 + random(-150, 150);
    
    // 双击操作
    click(likeX, likeY);
    sleep(100);
    click(likeX, likeY);
    log("【点赞成功】双击坐标: (" + likeX + ", " + likeY + ")");
}
