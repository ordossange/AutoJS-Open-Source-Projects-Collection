// $debug.setMemoryLeakDetectionEnabled(true);

/* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 60
    }
]
// @configuration_end
var { WangYou } = require("../modules/dev/wbx");
var { utils, storage, root } = WangYou.tools;

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "动感球球【Root】"; // 脚本名称
const APP_LABEL = "动感球球"; // 执行的app名称
const APP_PACKAGE_NAME = "com.qiugan.android.gdqqv8"; // 执行的app包名
/* 必须：初始化创建存储系统 */
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
var wangyou = new WangYou({ APP_PACKAGE_NAME: APP_PACKAGE_NAME, PASSWORD: "a12345678" });
const duration = config.duration || wangyou.duration; // 脚本持续时长
/* ===========================================配置======================================== */

const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
const DURATION_TIME = 1000 * 60 * duration;
//签到控制关键字
var completed = true;
var cashTaskCompleted = true;
var completionOfTask = true;



/**
 * 检查是否在目标App中运行，如果不是则启动该App
 */
function openApp() {
    if (!root.isInApp(APP_PACKAGE_NAME)) {
        utils.log("---启动中---");
        root.launchApp(APP_PACKAGE_NAME);
        utils.log("---启动完成---");
    }

}
function getRegion(name) {
    const w = device.width;
    const h = device.height;
    const half = h / 2;
    const quarter = h / 4;
    const third = h / 3;
    const regions = {
        // 上半屏幕区域（上 1/2）
        upper: [0, 0, w, half],
        // 上半屏幕的上 1/4 区域
        upperTop: [0, 0, w, quarter],
        // 上半屏幕的下 1/4 区域（也就是上半屏的下半部分）
        upperBottom: [0, quarter, w, quarter],
        // 下半屏幕区域（下 1/2）
        lower: [0, half, w, half],
        // 下半屏幕的上 1/4 区域（等于整体屏幕的 50%~75% 区域）
        lowerTop: [0, half, w, quarter],
        // 下半屏幕的下 1/4 区域（等于整体屏幕的 75%~100%）
        lowerBottom: [0, half + quarter, w, quarter],
        // 整个屏幕去除上方 1/4 区域（从 25% ~ 100%）
        screenWithoutUpperTop: [0, quarter, w, h - quarter],
        // 整个屏幕去除上方 1/3 区域（从 33.3% ~ 100%）
        screenWithoutTopThird: [0, third, w, h - third],
    };

    return regions[name] || null;
}
/**
 * 将区域从 [x, y, width, height] 转为 [x1, y1, x2, y2]
 * @param {[number, number, number, number]} region
 * @returns {[number, number, number, number]}
 */
function toXY2(region) {
    const [x, y, w, h] = region;
    return [x, y, x + w, y + h];
}

/**
 * 安装app
 */
function installApp() {
    //安装应用文件夹下的所有apk文件
    if ((msg = root.installApkFile(APP_PACKAGE_NAME)) && msg) {
        utils.log('=====安装信息=====\n', msg, '\n=================================================================================\n')
    }
}
const SignIn = () => {
    let result = wangyou.ocrClick("每日签到", true, getRegion("lowerBottom"))
    utils.log("每日签到", result);
    sleep(1000);
    let jinri = wangyou.ocrClick("今日已签到", true, getRegion("lowerTop"))
    if (result && jinri) {
        sleep(1000);
        if (jinri) {
            wangyou.yoloClickOne(getRegion("upper"))
            sleep(1000);
            utils.log("签到成功", result);
            completed = false;
        }
    } else {
        let result = wangyou.ocrClick("签到", true, getRegion("lowerTop"))
        sleep(1000);
        if (result) {
            wangyou.ocrClick("超级签到", true, getRegion("lowerTop"))
            sleep(3000);
            // 如果在广告页面，则交给bliboo处理
            if (root.isInAdPage()) {
                wangyou.adHandle();
                sleep(2000);
                let result = wangyou.ocrClick("开心收下", true, getRegion("lower"))
                utils.log("签到成功", result);
            }

            completed = false;
        }
    }


}

const tapByOffset = (centerX, centerY, offsetX, offsetY, debug) => {
    offsetX = offsetX || 0;
    offsetY = offsetY || 0;
    debug = debug || false;
    let tapX = centerX + offsetX;
    let tapY = centerY + offsetY;

    if (debug) {
        utils.log(`中心点: (${centerX}, ${centerY})`);
        utils.log(`偏移后点击坐标: (${tapX}, ${tapY})`);
    }

    if (
        tapX >= 0 && tapY >= 0
    ) {
        root.rootTap(tapX, tapY);
        return true; // 在屏幕范围内，点击有效
    } else {
        if (debug) console.warn("点击坐标超出屏幕范围，未执行点击");
        return false; // 坐标非法，未执行点击
    }
}
// 现金任务
const dailyMission = () => {
    utils.log("执行现金任务");
    sleep(2000);
    let dev = wangyou.detectKeywords(["每日签到"], true, null)
    wangyou.handlePopups();
    let meiri = dev["每日签到"]
    if (!meiri) {
        utils.log("没有找到每日签到");
        return;
    }
    let result = tapByOffset(meiri.x, meiri.y, 200, 0, true);
    log("现金任务结果", result);
    if (result) {
        while (true) {
            sleep(2000);
            utils.log("点击领取");
            let result = wangyou.ocrClick("领取", true, [
                device.width * 0.05,       // x
                device.height * 0.35,     // y
                device.width * 0.86,       // width
                device.height * 0.083      // height
            ])
            utils.log("领取结果", result);
            sleep(5000);
            // 如果在广告页面，则交给bliboo处理
            wangyou.yoloClickOne()
            sleep(2000);
            let skip = wangyou.ocrClick("跳过", true)
            utils.log("跳过结果", skip);

            sleep(3000);
            wangyou.ocrClick("开心收下", true, getRegion("lower"))
            // 如果没有找到“领取”按钮，则退出循环
            if (!result) {
                sleep(1000);
                let click = wangyou.detectKeywords(["现金任务"], true, null);
                let target = click["现金任务"];
                if (target) {
                    let result = tapByOffset(target.x, target.y, 470, -80, true);
                    sleep(1000);
                    utils.log("已完成每日任务", result);
                    cashTaskCompleted = false;
                }
                break;
            }
        }

    }
}
const Task = () => {
    // 检查是否在目标App中运行，如果不是则启动该App
    openApp()

    // 如果在广告页面，则交给bliboo处理
    if (root.isInAdPage()) {
        wangyou.adHandle();
    }
    // 执行签到
    if (completed) {
        SignIn();
        if (root.isInAdPage()) {
            wangyou.adHandle();
        }
        sleep(1000);
        utils.log("已完成签到");


    }
    //执行每日任务
    if (cashTaskCompleted) {
        dailyMission();
        utils.log("已完成现金任务");
    }
    //任务完成
    if (!cashTaskCompleted && !completed) {
        completionOfTask = false;
    }

}

/**
 * 获取“预计可提现到微信”的金额（如 1.44元）
 * @returns {number|null} 提现金额（单位元），若未识别则返回 null
 */
const getWithdrawAmount = () => {

    const region = {
        left: 0,
        top: device.height * 0.3,
        right: device.width,
        bottom: device.height * 0.6
    };

    // 执行 OCR
    let result = wangyou.getOcr(region);

    // 优化匹配逻辑
    const targetText = "预计可提现到微信";
    for (let i = 0; i < result.length; i++) {
        if (result[i].text.includes(targetText)) {
            // 在当前块或相邻块查找金额
            for (let j = i; j <= i + 2; j++) {
                if (j >= result.length) break;

                const match = result[j].text.match(/(\d+\.\d+)\s*元/);
                if (match) return parseFloat(match[1]);
            }
        }
    }
    return null;
};

let withdrawFailCount = 0; // 添加全局或模块级变量记录失败次数

const withdrawDeposit = () => {
    if (withdrawFailCount >= 3) {
        console.log("连续三次未找到提现按钮，停止执行");
        return;
    }

    utils.log("执行提现");
    let result = wangyou.ocrClick("提现", true, getRegion("upperTop"));
    utils.log("提现结果");
    let wx = wangyou.ocrClick("微信一键登录", true);
    if (wx) {
        sleep(2000);
        let wx_click = wangyou.ocrClick("确定", true);
        utils.log("微信结果");
        sleep(2000);
    }

    sleep(6000);
    wangyou.ocrClick("跳过", true, getRegion("upperTop"));
    utils.log("跳过结果");
    sleep(2000);
    wangyou.yoloClickOne(getRegion("upper"));
    sleep(2000);

    let money = getWithdrawAmount();
    utils.log("提现金额");

    let withdraw = wangyou.ocrClick("立即提现", true);
    if (!withdraw) {
        utils.log("没有找到立刻提现");
        wangyou.handlePopups();
        if (!root.isInAdPage()) {
            wangyou.adHandle();
        }
        sleep(2000);
        wangyou.ocrClick("开心收下", true);
        withdrawFailCount++; // 增加失败计数
        withdrawDeposit();   // 再次尝试
        return;
    }

    // 找到立即提现按钮，重置失败次数
    withdrawFailCount = 0;

    utils.log("立即提现");
    utils.submitEarnings(money);

    sleep(2000);
    if (root.isInAdPage()) {
        wangyou.adHandle();
    }

    sleep(2000);
    let jixin = wangyou.ocrClick("继续赚钱", true);
    utils.log("继续赚钱");
    sleep(2000);
    Back();
};


const runAllTasks = () => {
    try {
        let start_time = new Date().getTime();
        while (true) {
            if (Date.now() - START_TIME >= DURATION_TIME) {
                if (root.isInAdPage()) {
                    wangyou.adHandle();
                    continue;
                }
                openApp();
                if (!completionOfTask) {
                    // 执行现金任务
                    dailyMission();
                    utils.log("已完成现金任务");
                }
                sleep(3000);
                // 执行提现
                withdrawDeposit();
                sleep(5000);
                utils.log(`脚本执行时间已达到${duration}分钟，退出脚本`);
                root.killPackage(APP_PACKAGE_NAME);
                break;
            }
            // 检查是否在目标App中运行，如果不是则启动该App
            openApp()
            let skip = wangyou.ocrClick("跳过", true, getRegion("upperTop"))
            utils.log("跳过结果", skip);
            if (skip) {
                sleep(2000);
            }
            wangyou.yoloClickOne()

            // 如果在广告页面，则交给bliboo处理;
            if (root.isInAdPage()) {
                log("执行广告");
                wangyou.adHandle();
                continue;
            }
            log("执行任务");
            // 执行任务
            if (completionOfTask) {
                utils.log("执行任务");
                Task();
            }
            log("执行任务完成");
            utils.log("自动安装app");
            installApp();
            var result = wangyou.detectKeywords(["开心收下", "开", "免费领取", "再来一次"], true, null)
            utils.log("result", result);
            let allEmpty = Object.values(result).every(item => item == null);
            utils.log("是否所有值都为 null:", allEmpty);

            if (!allEmpty) {
                for (let item of Object.values(result)) {
                    if (!item) continue; // 跳过 null 的值
                    switch (item.text) {
                        case "开心收下":
                            wangyou.yoloClickOne();
                            utils.log("开心收下", item);
                            root.rootTap(item.x, item.y);
                            sleep(1000);
                            break;

                        case "开":
                            utils.log("开", item);
                            root.rootTap(item.x, item.y);
                            sleep(1000);
                            break;

                        case "免费领取":
                            utils.log("免费领取", item);
                            root.rootTap(item.x, item.y);
                            sleep(1000);
                            break;

                        case "再来一次":
                            utils.log("再来一次", item);
                            root.rootTap(item.x, item.y);
                            sleep(1000);
                            break;
                    }
                }
            } else {
                wangyou.yoloClickOne()

                utils.log("点击屏幕");
                let skip = wangyou.ocrClick("跳过", true, getRegion("upperTop"))
                utils.log("跳过结果", skip);
                if (skip) {
                    sleep(5000);
                }
                root.rootTap(device.width / 2 + random(-400, 400), device.height / 2 + random(-400, 400));
            }
            sleep(1000);
            // 输出运行时间
            let now = new Date().getTime();
            let seconds = Math.floor((now - start_time) / 1000);
            utils.log("已运行时间：" + seconds + " 秒");
        }

    } catch (e) {
        root.killPackage(APP_PACKAGE_NAME);
        sleep(1000);
        utils.log("脚本异常退出", e);
        root.launchApp(APP_PACKAGE_NAME);
    }
}


const main = () => {
    runAllTasks();
}
const test = () => {

    withdrawDeposit();
}

// 启动主线程
module.exports = main;