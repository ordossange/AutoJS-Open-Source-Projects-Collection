auto.waitFor();

// ========= 配置区 =========
var APP_PACKAGE = "com.cnnc.moa";

// 手势解锁
var GESTURE_POINTS = [
    [163, 630],
    [361, 826],
    [561, 1030],
    [558, 829],
    [558, 641]
];

// 阅读参数
var READ_SWIPE_COUNT = 10;
var READ_SWIPE_INTERVAL = 2000;
var READ_SWIPE_DURATION = 1000;
var OPEN_PAGE_WAIT = 9000;
var BACK_WAIT = 3000;
var APP_LAUNCH_WAIT = 9000;

// ========= 工具函数 =========
function logi(msg) {
    log(msg);
}

function launchTargetApp() {
    logi("启动核协E");

    if (currentPackage() != APP_PACKAGE) {
        app.launchPackage(APP_PACKAGE);
        sleep(APP_LAUNCH_WAIT);
    }
}

function unlockIfNeeded() {
    var gesturePage = text("请使用手势密码验证").findOne(3000);
    if (gesturePage) {
        logi("检测到手势页，开始解锁");

        sleep(500);

        gesture(1200,
            GESTURE_POINTS[0],
            GESTURE_POINTS[1],
            GESTURE_POINTS[2],
            GESTURE_POINTS[3],
            GESTURE_POINTS[4]
        );

        sleep(3000);
    }
}
 //swipe function，将动画移动走
 //4000是滑动时间，防止画面惯性、回弹
function swipeDonghua() {
           swipe(device.width / 2,
           1012,
           device.width / 2,
           216,
           4000
        );    
}

function enterPlatform() {
    // 工作台
    var workbench = text("工作台").findOne(5000);
    if (!workbench) throw "未找到工作台";

    var b1 = workbench.bounds();
    click(b1.centerX(), b1.centerY());

    sleep(9000);

    // 安环大数据平台
    var platform = text("安环大数据平台").findOne(5000);
    if (!platform) throw "未找到平台";

    var b2 = platform.bounds();
    click(b2.centerX(), b2.centerY());

    sleep(4000);
}

function readOneArticle() {
    sleep(OPEN_PAGE_WAIT);

    for (var i = 0; i < READ_SWIPE_COUNT; i++) {
        swipe(
            device.width / 2,
            device.height * 0.7,
            device.width / 2,
            device.height * 0.3,
            READ_SWIPE_DURATION
        );
        sleep(READ_SWIPE_INTERVAL);
    }

    back();
    sleep(BACK_WAIT);
}

//点击最前面的未读
function clickFirstUnread() {
    // 为了屏幕稳定
    sleep(1000);
    swipeDonghua();
    sleep(2000);
    var oldY = -1;
    var stableCount = 0;
    var target = null;

    while (true) {

        var t = text("未读").findOne(1000);

        if (!t) {
            logi("未找到未读");
            return false;
        }

        var y = t.bounds().top;

        logi("检测到未读Y坐标: " + y);

        if (y == oldY) {

            stableCount++;

            logi("界面稳定次数: " + stableCount);

            if (stableCount >= 3) {
                target = t;
                break;
            }

        } else {

            stableCount = 0;
        }

        oldY = y;

        sleep(300);
    }

    if (!target) {
        logi("目标为空");
        return false;
    }

    //这个命令是最稳的
    target.click();
    return true;
}


function processAllUnread() {
    var count = 0;

    while (true) {
        if (!clickFirstUnread()) {
            logi("没有未读了");
            break;
        }

        count++;
        logi("处理第 " + count + " 条");

        readOneArticle();
    }
}

// ========= 主流程 =========
function main() {
    try {
        logi("任务开始");
        sleep(2000); // 缓冲
        launchTargetApp();
        unlockIfNeeded();
        enterPlatform();
        processAllUnread();
        // 返回初始状态
        back();
        sleep(2000);
        back();
        sleep(2000);
        back();

        logi("任务完成");

    } catch (e) {
        log("异常：" + e);
        toast("异常：" + e);
    } finally {
        sleep(2000);
        //exit(); // ✅ 关键：执行完自动退出
    }
}

// ========= 启动 =========
//main();
//auto do it
function loop() {
    try {
        main();
        } catch(e) {
            log(e);
            }
    setTimeout(loop, 5*60*1000);
}
loop();