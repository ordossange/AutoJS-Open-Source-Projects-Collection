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
var { tools, watchAd, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, ocrClick, ocrWord, swipe, init } = require("../modules/dev/wx");
var { utils, storage, } = tools

/* 必须：初始化创建存储系统 */
// const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 180; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "可可乐消消"; // 脚本名称
const APP_LABEL = "可可乐消消"; // 执行的app名称
const APP_PACKAGE_NAME = "com.wfxy.kklxx"; // 执行的app包名

//获取脚本开始时间
const START_TIME = Date.now();
/* ********************************************************************************************** */
// ============================================启动========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    detectKeywords(["始终允许打开", "确定", "关闭应用"], false);
    detectKeywords(["允许", "始终允许", "打开"], true);
    sleep(random(10000, 11000));
    detectKeywords(["同意并继续"], true);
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
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function newcomerButton(buttonText) {
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        click(btn.x, btn.y + 450, random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function daohangButton(buttonText) {
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.9,
        device.width,
        device.height
    );
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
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
function withdraw() {
    clearAll();
    openApp();
    if (autoClickButton("金币")) {
        sleep(random(1000, 2000));
        autoClickButton("立即提现");
    }
}
// ========================================广告============================================
function register() {
    const MAX_LOGIN_ATTEMPTS = 2;
    let loginAttempts = 0;

    while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
        loginAttempts++;
        utils.log(`第 ${loginAttempts} 次尝试登录`);
        launchPackage(APP_PACKAGE_NAME);
        sleep(random(4000, 5000));
        detectKeywords(["始终允许打开", "确定", "关闭应用"], false);
        detectKeywords(["允许", "始终允许", "打开"], true);
        sleep(random(2000, 3000));
        detectKeywords(["同意并继续"], true);
        detectKeywords(["始终允许"], false);
        sleep(random(15000, 16000));
        if (newcomerButton("新人红包")) {
            sleep(random(5000, 6000));
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }
        if (autoClickButton("立即签到")) {
            sleep(random(5000, 6000));
            watchAd({
                APP_PACKAGE_NAME: APP_PACKAGE_NAME
            });
            sleep(random(4000, 5000));
            if (autoClickButton("看视频再领")) {
                sleep(random(5000, 6000));
                watchAd({
                    APP_PACKAGE_NAME: APP_PACKAGE_NAME
                });
            }
        }
        daohangButton("我的");
        sleep(random(2000, 3000));

        if (autoClickButton("微信一键登录")) {
            sleep(random(7000, 8000));
            click(device.width / 2, device.height * 0.77);
            autoClickButton("允许");
            sleep(random(7000, 8000));
        }
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        daohangButton("我的");
        daohangButton("我的");
        sleep(random(2000, 3000));
        if (findButton("ID") && !findButton("微信一键登录")) {
            back();
            utils.log("登录成功！");
            return true;
        } else {
            utils.log("登录失败！");
            utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
            clearAll();
        }
    }
    utils.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
    return false;
}
// ========================================主函数============================================
function main() {
    init();
    let retryCount = 0;
    const maxRetries = 150;
    const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）

    utils.log(tools.root.isRooted() ? "已获取root权限" : "未获取root权限");
    utils.log(`脚本将持续运行 ${duration} 分钟`);

    if (!register()) {
        utils.log("登录失败，结束脚本");
        return;
    }
    while (retryCount < maxRetries) {
        retryCount++;
        if (!tools.root.isRooted() && !tools.HID.deviceState()) {
            utils.log(`HID失效，退出脚本`);
            return;
        }
        if (Date.now() - START_TIME >= MAX_RUNNING_TIME) {
            utils.log(`${duration}分钟到，强制结束脚本`);
            withdraw();
            clearAll();
            return;
        }
        if (storage.get("reset", false)) {
            let runtimes = storage.get("runtimes", {});
            runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
            storage.put("runtimes", runtimes);
            utils.log(`配置更新，强制结束脚本`);
            clearAll();
            return;
        }
        for (let i = 0; i < 5; i++) {
            sleep(1000);
            if (findButton("去提现")) {
                break;
            } else {
                launchPackage(APP_PACKAGE_NAME);
                back();
            }
            if (i == 4) {
                utils.log("不在主界面");
                utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                clearAll();
                openApp();
            }
        }

        if (autoClickButton("点击领")) {
            sleep(random(5000, 6000));
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }
        else if (findButton("恭喜获得")) {
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }
        else if (newcomerButton("红包雨") || newcomerButton("过关红包")) {
            sleep(random(5000, 6000));
            watchAd({
                APP_PACKAGE_NAME: APP_PACKAGE_NAME
            });
            sleep(random(4000, 5000));
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }
        else if (ocrWord("关", false, [device.width * 0.5, device.height * 0.27, device.width * 0.7, device.height * 0.37], getAllOcrWords()) || ocrWord("明天再领", false, [device.width * 0.5, device.height * 0.27, device.width * 0.7, device.height * 0.37], getAllOcrWords())) {
            hidClickFirst("2", ["X"], [0, device.height * 0.32, device.width, device.height]);
            click(device.width * 0.085, device.height * 0.73);
            click(device.width * 0.17, device.height * 0.73);
            click(device.width * 0.085, device.height * 0.69);
        }
        else {
            utils.log("处理弹窗广告...");
            let result = getAllOcrWords();
            ocrClick("放弃下载", false, null, result) ||
                ocrClick("跳过", false, null, result) ||
                ocrClick("关闭", false, null, result) ||
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }
    }
    withdraw();
    clearAll();
    utils.log("脚本执行完毕");
}
// function main() {
//     init();
//     while (true) {
//         sleep(500);
//         let a = hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//         console.log(a);

//     }

// }

module.exports = main
