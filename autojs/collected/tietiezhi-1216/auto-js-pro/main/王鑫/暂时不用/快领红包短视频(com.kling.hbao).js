/* ********************************************************************************************** */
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
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var { tools, watchAd, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll } = require("../modules/dev/wx");
var { utils, storage } = tools
let HID
let YOLO

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 180; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "快领红包短视频【YoloHid】"; // 脚本名称
const APP_LABEL = "快领红包短视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kling.hbao"; // 执行的app包名
/* ********************************************************************************************** */
// ============================================启动========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    detectKeywords(["打开", "允许", "始终允许", "确定", "关闭应用"], true);
    sleep(random(15000, 16000));
}
// ============================================刷视频========================================
function watchVideo() {
    if (!autoClickButton("首页")) {
        utils.log("未找到首页按钮，清空后台...");
        clearAll(YOLO, HID);
        return false; // 返回false表示需要重新开始
    }
    let maxAttempts = 10; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        utils.log(`开始刷视频`);
        const waitTime = random(14000, 15000);
        sleep(waitTime);
        if (lingquButton("可领取")) {
            sleep(random(1000, 2000));
            autoClickButton("立即领取");
            if (lingquButton("送宝石")) {
                sleep(random(6000, 7000));
                if (findButton("加载超时")) {
                    autoClickButton("知道了");
                    sleep(random(1000, 2000));
                    hidClickFirst(HID, "2", ["X"], [0, 0, device.width, device.height], YOLO);
                    break;
                } else {
                    watchAd({
                        APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                    });
                    sleep(random(2000, 3000));
                    autoClickButton("确定");
                    sleep(random(1000, 2000));
                }
            }
            HID.mouseSwipe(device.width / 2, device.height * 0.7, device.width / 2, device.height * 0.2, 300);
        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true; // 返回true表示完成
}
// ===========================================签到=========================================
function signIn() {
    if (!autoClickButton("发现")) {
        utils.log("未找到发现按钮，清空后台...");
        clearAll(YOLO, HID);
        return false; // 返回false表示需要重新开始
    }
    let maxAttempts = 3; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        sleep(random(1000, 2000));
        if (autoClickButton("2倍领取")) {
            sleep(random(6000, 7000));
            if (findButton("加载超时")) {
                autoClickButton("知道了");
                sleep(random(1000, 2000));
                hidClickFirst(HID, "2", ["X"], [0, 0, device.width, device.height], YOLO);
                break;
            } else {
                watchAd({
                    APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                });
                sleep(random(2000, 3000));
                autoClickButton("确定");
                sleep(random(1000, 2000));
            }
        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true;
}
// ==========================================开宝箱==========================================
function openBox() {
    if (!autoClickButton("发现")) {
        utils.log("未找到发现按钮，清空后台...");
        clearAll(YOLO, HID);
        return false; // 返回false表示需要重新开始
    }
    let maxAttempts = 15; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        if (autoClickButton("高额宝箱")) {
            sleep(random(1000, 2000));
            if (autoClickButton("立即领取")) {
                sleep(random(6000, 7000));
                if (findButton("加载超时")) {
                    autoClickButton("知道了");
                    sleep(random(1000, 2000));
                    hidClickFirst(HID, "2", ["X"], [0, 0, device.width, device.height], YOLO);
                    break;
                } else {
                    watchAd({
                        APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                    });
                    sleep(random(2000, 3000));
                    autoClickButton("确定");
                    sleep(random(1000, 2000));
                }
            } else {
                break; // 如果未找到按钮，则退出循环
            }

        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true;
}
// ===========================================领取任务奖励=========================================
function receiveTaskReward() {
    let maxAttempts = 5; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        let isClicked = detectKeywords(["领取"], true);
        if (isClicked) {
            if (lingquButton("送宝石")) {
                sleep(random(6000, 7000));
                if (findButton("加载超时")) {
                    autoClickButton("知道了");
                    sleep(random(1000, 2000));
                    hidClickFirst(HID, "2", ["X"], [0, 0, device.width, device.height], YOLO);
                    break;
                } else {
                    watchAd({
                        APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                    });
                    sleep(random(2000, 3000));
                    autoClickButton("确定");
                    sleep(random(1000, 2000));
                }
            }
        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true;
}
// ===========================================赚宝石=========================================
function receiveGoldBeans() {
    if (!autoClickButton("发现")) {
        utils.log("未找到发现按钮，清空后台...");
        clearAll(YOLO, HID);
        return false; // 返回false表示需要重新开始
    }
    let maxAttempts = 5; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        if (autoClickButton("赚宝石")) {
            sleep(random(1000, 2000));
            if (autoClickButton("领取宝石")) {
                sleep(random(6000, 7000));
                if (findButton("加载超时")) {
                    autoClickButton("知道了");
                    sleep(random(1000, 2000));
                    hidClickFirst(HID, "2", ["X"], [0, 0, device.width, device.height], YOLO);
                    break;
                } else {
                    watchAd({
                        APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                    });
                    sleep(random(2000, 3000));
                    autoClickButton("确定");
                    sleep(random(1000, 2000));
                }
            }

        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true;
}
// ========================================提现============================================
function TX(buttonText) {
    tixianButton(buttonText);
    sleep(random(1000, 2000));
    if (autoClickButton("提现")) {
        sleep(random(2000, 3000));
        if (findButton("提现成功")) {
            utils.submitScreenshots(captureScreen(), APP_LABEL + "提现界面");
            let amount = buttonText.slice(0, -1);
            utils.submitEarnings(amount);
            sleep(random(2000, 3000));
            hidClickFirst(HID, "2", ["跳过", "X"], [0, 0, device.width, device.height], YOLO);
            sleep(random(9000, 10000));
            autoClickButton("跳过");
            sleep(random(2000, 3000));
            hidClickFirst(HID, "2", ["跳过", "X"], [0, 0, device.width, device.height], YOLO);
            return true; // 添加成功时的返回值
        }
    } else {
        utils.log("未找到提现按钮，脚本结束");
        return null; // 返回null表示需要结束脚本
    }
}
function withdraw() {
    if (!autoClickButton("发现")) {
        utils.log("未找到发现按钮，清空后台...");
        clearAll(YOLO, HID);
        return false; // 返回false表示需要重新开始
    }
    if (clickButton("提现")) {
        sleep(random(8000, 9000));
        autoClickButton("跳过");
        sleep(random(2000, 3000));
        hidClickFirst(HID, "2", ["跳过", "X"], [0, 0, device.width, device.height], YOLO);
        sleep(random(2000, 3000));

        // 检查所有TX调用的返回值
        for (let i = 0; i < 3; i++) {
            let result = TX("0.3元");
            if (result === null) return false;
        }

        for (let i = 0; i < 1; i++) {
            let result = TX("0.5元");
            if (result === null) return false;
        }

        let result = TX("1.0元");
        if (result === null) return false;

        result = TX("5.0元");
        if (result === null) return false;

        result = TX("10.0元");
        if (result === null) return false;

        result = TX("20.0元");
        if (result === null) return false;
    }
    return true;
}
// ========================================点击函数============================================
function autoClickButton(buttonText) {
    //全屏
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        HID.mouseClick(btn.x, btn.y, 300);
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function clickButton(buttonText) {
    //下50%
    const btn = findWordsappoint(
        buttonText,
        device.width / 2,
        device.height / 2,
        device.width,
        device.height
    );
    if (btn) {
        HID.mouseClick(btn.x, btn.y, 300);
        utils.log("已点击按钮: " + buttonText);
        // utils.log("以点击位置：" + btn.x + "," + btn.y);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function daohangButton(buttonText) {
    //下20%
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.8,
        device.width,
        device.height
    );
    if (btn) {
        HID.mouseClick(btn.x, btn.y, 300);
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function tixianButton(buttonText) {
    //30%-60%
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.3,
        device.width,
        device.height * 0.6
    );
    if (btn) {
        HID.mouseClick(btn.x, btn.y, 300);
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function lingquButton(buttonText) {
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        HID.mouseClick(btn.x, btn.y + 100, 300);
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function findButton(buttonText) {
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        utils.log("已找到按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
// ========================================登录============================================
function register() {
    const MAX_LOGIN_ATTEMPTS = 2; // 最大登录尝试次数
    let loginAttempts = 0;

    while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
        loginAttempts++;
        utils.log(`第 ${loginAttempts} 次尝试登录`);
        launchPackage(APP_PACKAGE_NAME);
        sleep(random(2000, 3000));
        detectKeywords(["始终允许打开", "确定", "关闭应用"], false);
        detectKeywords(["允许", "始终允许", "打开"], true);
        sleep(random(2000, 3000));
        detectKeywords(["同意"], true);
        sleep(random(15000, 16000));
        hidClickFirst(HID, "2", ["X"], [device.width / 2, 0, device.width, device.height / 2], YOLO);
        sleep(random(1000, 2000));
        daohangButton("我的");
        sleep(random(1000, 2000));
        autoClickButton("登陆");
        sleep(random(1000, 2000));
        const btn = findWordsappoint(
            "已阅读并同意",
            0,
            0,
            device.width,
            device.height
        );
        if (btn) {
            HID.mouseClick(btn.x - 300, btn.y, 300);
            utils.log("已点击按钮: 阅读协议");
            sleep(random(1000, 2000));
            autoClickButton("微信登录");
            sleep(random(7000, 8000));
            autoClickButton("允许");
            sleep(random(5000, 6000));
        }

        if (findButton("ID") && !findButton("微信登录")) {
            utils.log("登录成功！");
            return true; // 登录成功返回true，继续执行后续脚本
        } else {
            utils.log("登录失败！");
            clearAll(YOLO, HID);
        }
    }
    // 所有尝试都失败后才结束脚本
    utils.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
    return false; // 登录失败返回false，结束脚本
}
// ========================================主函数============================================
function main(hid, yolo) {
    HID = hid
    YOLO = yolo
    let retryCount = 0;
    const maxRetries = 1;
    const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）
    const startTime = Date.now();
    let isFirstRun = true; // 标记是否是第一次运行

    while (retryCount < maxRetries) {
        try {
            if (Date.now() - startTime >= MAX_RUNNING_TIME) {
                utils.log(`${duration}分钟到，强制结束快领红包脚本`);
                clearAll(YOLO, HID);
                openApp();
                withdraw();
                break;
            }
            if (!isFirstRun) {
                openApp();
            }
            // 只有第一次运行时执行登录
            if (isFirstRun) {
                if (!register()) {  // 如果登录失败，直接返回
                    utils.log("登录失败，结束脚本");
                    return;
                }
                isFirstRun = false;
            }
            if (!signIn()) continue;
            if (!openBox()) continue;
            if (Date.now() - startTime >= MAX_RUNNING_TIME) {
                utils.log(`${duration}分钟到，强制结束快领红包脚本`);
                clearAll(YOLO, HID);
                openApp();
                withdraw();
                break;
            }
            if (!watchVideo()) continue;
            if (Date.now() - startTime >= MAX_RUNNING_TIME) {
                utils.log(`${duration}分钟到，强制结束快领红包脚本`);
                clearAll(YOLO, HID);
                openApp();
                withdraw();
                break;
            }
            if (!receiveGoldBeans()) continue;
            if (Date.now() - startTime >= MAX_RUNNING_TIME) {
                utils.log(`${duration}分钟到，强制结束快领红包脚本`);
                clearAll(YOLO, HID);
                openApp();
                withdraw();
                break;
            }
            if (!receiveTaskReward()) continue;
            if (!withdraw()) {
                utils.log("提现完成，结束脚本");
                return;
            }
            retryCount++;
            utils.log(`已完成第 ${retryCount} 次循环`);
        } catch (e) {
            console.log("发生异常:", e);
            clearAll(YOLO, HID);
            return;
        }
    }
}
module.exports = main
