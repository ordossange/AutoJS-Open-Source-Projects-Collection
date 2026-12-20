"auto";

// ============================================================
// 可调参数（自行修改）
// ============================================================

// 日志文件路径（设为空字符串 "" 则不写日志）
var LOG_FILE = "/sdcard/脚本/临时/log.txt";

// 容器控件ID
var WRAP_ID = "primary-question-wrap";
// 中间符号文本
var SYMBOL_TEXT = "?";

// 符号的绘制大小（像素）
var GESTURE_SIZE = 120;
// 符号绘制位置（屏幕比例，0~1）
var GESTURE_Y_RATIO = 0.75;
// 大于/小于号手势时长（毫秒）
var GESTURE_DURATION_ANGLE = 200;
// 等号手势时长（毫秒）
var GESTURE_DURATION_EQUAL = 150;
// 手势发出后等待多久再重启轮询（毫秒）
var GESTURE_WAIT_ANGLE = 300;
var GESTURE_WAIT_EQUAL = 250;

// 默认轮询间隔（毫秒）
var DEFAULT_POLL_INTERVAL = 200;
// 重启前等待（毫秒）
var RESTART_DELAY = 100;

// 控制浮窗位置
var CTRL_X = 16;
var CTRL_Y = 200;

// 速度滑条范围（毫秒）
var SPEED_MIN = 50;
var SPEED_MAX = 1000;
var SPEED_STEP = 10;

// ============================================================
// 以下为逻辑代码，无需修改
// ============================================================

// ===== 权限检测 =====
function checkPermissions() {
    // 检测无障碍服务
    if (!auto.service) {
        toast("请先开启无障碍服务");
        app.startActivity({
            action: "android.settings.ACCESSIBILITY_SETTINGS"
        });
        var wait = dialogs.build({
            title: "无障碍服务",
            content: "请在本应用设置中开启无障碍服务，开启后点击确定",
            positive: "确定",
            negative: "退出"
        }).on("positive", function() {
            if (!auto.service) {
                toast("无障碍服务未开启，请重试");
                exit();
            }
        }).on("negative", function() {
            exit();
        }).show();
        wait.waitForDismiss();
    }

    // 检测悬浮窗权限
    if (!floaty.checkPermission()) {
        toast("请先授予悬浮窗权限");
        app.startActivity({
            action: "android.settings.APPLICATION_DETAILS_SETTINGS",
            data: "package:" + context.packageName
        });
        var wait = dialogs.build({
            title: "悬浮窗权限",
            content: "请在本应用设置中开启悬浮窗权限，开启后点击确定",
            positive: "确定",
            negative: "退出"
        }).on("positive", function() {
            if (!floaty.checkPermission()) {
                toast("悬浮窗权限未开启，请重试");
                exit();
            }
        }).on("negative", function() {
            exit();
        }).show();
        wait.waitForDismiss();
    }

    console.log("权限检测通过");
}

checkPermissions();

var screenW = device.width;
var screenH = device.height;

var isRunning = false;
var lastResult = null;
var pollingThread = null;
var isDrawing = false;
var pollInterval = DEFAULT_POLL_INTERVAL;

// 日志配置
if (LOG_FILE) {
    console.setGlobalLogConfig({
        file: LOG_FILE
    });
}

// ===== 控制浮窗 =====
var ctrl = floaty.window(
    <frame bg="#aa000000" padding="6">
        <vertical>
            <linear>
                <button id="startBtn" text="▶" w="50" h="36" bg="#4caf50" textColor="white" textSize="13sp"/>
                <button id="stopBtn" text="■" w="50" h="36" bg="#f44336" textColor="white" textSize="13sp" marginLeft="4"/>
                <button id="exitBtn" text="✕" w="36" h="36" bg="#9e9e9e" textColor="white" textSize="13sp" marginLeft="4"/>
            </linear>
            <linear marginTop="4">
                <text text="速度" textColor="#cccccc" textSize="11sp" layout_gravity="center" w="30"/>
                <seekbar id="speedBar" w="*" h="26"/>
                <text id="speedLabel" text="200ms" textColor="#cccccc" textSize="11sp" layout_gravity="center" w="46"/>
            </linear>
        </vertical>
    </frame>
);

ctrl.setPosition(CTRL_X, CTRL_Y);
ctrl.exitOnClose();

// 初始化滑条范围
var speedSteps = (SPEED_MAX - SPEED_MIN) / SPEED_STEP;
ctrl.speedBar.setMax(speedSteps);
ctrl.speedBar.setProgress((DEFAULT_POLL_INTERVAL - SPEED_MIN) / SPEED_STEP);

ctrl.startBtn.on("click", function() {
    console.log("========== 手动启动 ==========");
    if (pollingThread && pollingThread.isAlive()) {
        pollingThread.interrupt();
        pollingThread = null;
    }
    isRunning = true;
    lastResult = null;
    isDrawing = false;
    toast("轮询已开始");
    pollingThread = threads.start(function() {
        startPolling();
    });
});

ctrl.stopBtn.on("click", function() {
    console.log("========== 手动停止 ==========");
    stopPolling(true);
});

ctrl.exitBtn.on("click", function() {
    stopPolling(false);
    engines.stopAllAndToast();
});

ctrl.startBtn.on("long_click", function() {
    ctrl.setAdjustEnabled(!ctrl.isAdjustEnabled());
    return true;
});

// 速度滑条
ctrl.speedBar.setOnSeekBarChangeListener({
    onProgressChanged: function(seekbar, progress, fromUser) {
        if (fromUser) {
            pollInterval = SPEED_MIN + progress * SPEED_STEP;
            ui.run(function() {
                ctrl.speedLabel.setText(pollInterval + "ms");
            });
            console.log("速度已调整为: " + pollInterval + "ms");
        }
    }
});

// ===== 比较函数 =====
function compareNumbers() {
    var wrap = id(WRAP_ID).findOne(2000);
    if (!wrap) {
        throw new Error("未找到 " + WRAP_ID);
    }

    var q = wrap.findOne(text(SYMBOL_TEXT));
    if (!q) {
        throw new Error("未找到符号节点");
    }

    var leftText = q.parent().child(0).text().trim();
    var rightText = q.parent().child(2).text().trim();

    var leftNum = parseInt(leftText, 10);
    var rightNum = parseInt(rightText, 10);

    if (leftNum > rightNum) return "big";
    if (leftNum < rightNum) return "small";
    return "equal";
}

// ===== 停止 =====
function stopPolling(showToastMsg) {
    isRunning = false;
    lastResult = null;
    isDrawing = false;
    if (pollingThread) {
        pollingThread.interrupt();
        pollingThread = null;
    }
    if (showToastMsg) {
        toast("轮询已停止");
    }
    console.log("轮询已停止");
}

// ===== 重启（自动，不弹toast） =====
function restartPolling() {
    if (!isRunning) return;
    console.log("========== 自动重启 ==========");
    isRunning = false;
    if (pollingThread) {
        pollingThread.interrupt();
        pollingThread = null;
    }
    sleep(RESTART_DELAY);
    isRunning = true;
    lastResult = null;
    isDrawing = false;
    pollingThread = threads.start(function() {
        startPolling();
    });
}

// ===== 手势画符号 =====
function drawSignAsync(result) {
    if (isDrawing) {
        console.log("上次手势还没画完，跳过本次");
        return;
    }

    var cx = screenW / 2;
    var cy = Math.round(screenH * GESTURE_Y_RATIO);
    var size = GESTURE_SIZE;

    console.log("画符号: " + result);
    isDrawing = true;

    if (result === "big") {
        console.log("画 >");
        gesturesAsync([GESTURE_DURATION_ANGLE, [cx - size, cy - size], [cx + size, cy], [cx - size, cy + size]]);
        threads.start(function() {
            sleep(GESTURE_WAIT_ANGLE);
            isDrawing = false;
            restartPolling();
        });
    } else if (result === "small") {
        console.log("画 <");
        gesturesAsync([GESTURE_DURATION_ANGLE, [cx + size, cy - size], [cx - size, cy], [cx + size, cy + size]]);
        threads.start(function() {
            sleep(GESTURE_WAIT_ANGLE);
            isDrawing = false;
            restartPolling();
        });
    } else {
        console.log("画 =");
        gesturesAsync([GESTURE_DURATION_EQUAL, [cx - size, cy - size / 2], [cx + size, cy - size / 2]],
                      [GESTURE_DURATION_EQUAL, [cx - size, cy + size / 2], [cx + size, cy + size / 2]]);
        threads.start(function() {
            sleep(GESTURE_WAIT_EQUAL);
            isDrawing = false;
            restartPolling();
        });
    }
}

// ===== 轮询 =====
function startPolling() {
    var loopCount = 0;

    while (isRunning && !threads.currentThread().isInterrupted()) {
        loopCount++;
        console.log("--- 轮询第" + loopCount + "次 ---");

        // 1. 找控件
        var wrap = null;
        try {
            var t1 = new Date().getTime();
            var wraps = id(WRAP_ID).find();
            if (wraps && wraps.length > 0) {
                wrap = wraps[0];
                console.log("find " + WRAP_ID + ": 找到 耗时: " + (new Date().getTime() - t1) + "ms");
            } else {
                console.log("find " + WRAP_ID + ": 未找到 耗时: " + (new Date().getTime() - t1) + "ms");
            }
        } catch (e) {
            console.log("find 异常: " + e.message);
        }

        if (!wrap) {
            sleep(pollInterval);
            continue;
        }

        // 2. 找符号
        var q = null;
        try {
            var t2 = new Date().getTime();
            q = wrap.findOne(text(SYMBOL_TEXT));
            if (q) {
                console.log("findOne 符号: 找到 耗时: " + (new Date().getTime() - t2) + "ms");
            } else {
                console.log("findOne 符号: 未找到");
            }
        } catch (e) {
            console.log("findOne 符号异常: " + e.message);
        }

        if (!q) {
            sleep(pollInterval);
            continue;
        }

        // 3. 读数字
        var leftText, rightText, leftNum, rightNum;
        try {
            var t3 = new Date().getTime();
            leftText = q.parent().child(0).text().trim();
            rightText = q.parent().child(2).text().trim();
            leftNum = parseInt(leftText, 10);
            rightNum = parseInt(rightText, 10);
            console.log("读取数字: left='" + leftText + "' → " + leftNum + ", right='" + rightText + "' → " + rightNum);
        } catch (e) {
            console.log("读取数字异常: " + e.message);
            sleep(pollInterval);
            continue;
        }

        // 4. 比较
        var r;
        if (leftNum > rightNum) r = "big";
        else if (leftNum < rightNum) r = "small";
        else r = "equal";
        console.log("比较结果: " + leftNum + " vs " + rightNum + " = " + r);

        // 5. 画符号
        if (r !== lastResult) {
            console.log("结果变化: " + lastResult + " → " + r);
            lastResult = r;
            drawSignAsync(r);
            break;
        } else {
            console.log("结果未变，跳过画符号");
        }

        sleep(pollInterval);
    }

    console.log("轮询循环自然结束");
}

setInterval(function() {}, 1000);