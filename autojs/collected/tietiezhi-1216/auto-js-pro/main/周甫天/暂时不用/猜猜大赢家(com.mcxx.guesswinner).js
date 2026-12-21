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
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "猜猜大赢家【YoloHid】"; // 脚本名称
const APP_LABEL = "猜猜大赢家"; // 执行的app名称
const APP_PACKAGE_NAME = "com.mcxx.guesswinner"; // 执行的app包名
const installPassword = storage.get("installPassword", ""); // 获取安装密码
/* 必须：脚本的全局常量 */
var lilboo = new Lilboo({
    PACKAGE_NAME: APP_PACKAGE_NAME,
    PASSWORD: installPassword || "a12345678",
})
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || lilboo.duration; // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
/* ===========================================配置======================================== */

const CONFIG = {

    LOGIN_WORD: [
        { word: "始终允许", isEquals: false },
        { word: "同意并继续", isEquals: true },
        { word: "已阅读并同意", isEquals: false },
        { word: "微信登录", isEquals: false },
        { word: "立即领取", isEquals: false },
        { word: "同意", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "允许", isEquals: true },
    ],

    HOME_ELEMENT: ["提现", "答对数", "砸蛋领金币", "可领取"],

};

let first_run = true;
/* ===========================================任务======================================== */
function withdraw_deposit() {
    lilboo.log(`开始提现...`);
    let homeResult = ensure_home_page();
    let a = lilboo.ocrClick("提现", true, null, homeResult);
    if (!a) {
        lilboo.log("未找到提现按钮");
        return false;
    }

    let result = lilboo.ppocr();
    const my_balance = result.find(res => res.text === "我的余额");
    if (!my_balance) return false;

    const amount = result
        .filter(res => res.region[1] >= my_balance.region[1] && res.region[1] <= my_balance.region[1] + 150)
        .map(res => res.text)
        .join('')
        .match(/[0-9]+\.[0-9]+/g);

    if (!amount || amount.length === 0 || parseFloat(amount) < 0.3) return false;

    const money = parseFloat(amount[amount.length - 1]);
    lilboo.log(`我的余额：${money}`);

    const money_arr = ["100", "50", "10", "5", "1", "0.3"]

    const matched = money_arr.find(value => money >= value);

    if (!matched) return false;

    const targetMoney = `${matched}元`;
    lilboo.log(`提现金额：${targetMoney}`);

    lilboo.ppocrClick(targetMoney, true, null, result);
    sleep(2000);

    lilboo.ppocrClick("立即提现", true, null, result);
    sleep(2000);

    lilboo.ppocrClick("确定", true, null, result);
    sleep(2000);

    lilboo.log("提现流程执行完毕");
    utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
    utils.submitEarnings(matched);
    return true;
}

function login() {
    lilboo.log("初次运行，检测是否登录");
    const startTime = Date.now();
    const duration = 3 * 60 * 1000; // 登录超时时间，单位分钟
    while (Date.now() - startTime < duration) {
        let result = lilboo.getOcr();
        let matchCount = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
        if (matchCount > 2) {
            lilboo.log(`检测到${matchCount}个首页相关按钮，当前已在主页面`);
            first_run = false;
            return result;
        }

        let is_clicked = false;
        let ocrResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, result);
        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = ocrResult[word];
            if (!pos) continue;

            is_clicked = true;
            if (word === "已阅读并同意") {
                lilboo.Hid.mouseClick((pos.bounds.left + 10), (pos.bounds.top + pos.bounds.bottom) / 2);
                continue;
            }

            lilboo.log(`检测到登录相关按钮，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            lilboo.hid_random_click(pos.x, pos.y);
        }
        if (!is_clicked) {
            lilboo.handlePopups(result);
            lilboo.launchPackage(APP_PACKAGE_NAME);
        }
    }
    lilboo.stop(`登录超时，退出脚本`);
}
function ensure_home_page() {
    for (let i = 0; i < 8; i++) {
        let result = lilboo.getOcr();
        let matchedElements = CONFIG.HOME_ELEMENT.filter(word =>
            result.find(res => res.text.includes(word))
        );
        if (matchedElements.length > 2) {
            lilboo.log(`检测到${matchedElements.length}个首页相关按钮，当前已在主页面`);
            return result;
        } else {
            lilboo.handlePopups(result);
            lilboo.launchPackage(APP_PACKAGE_NAME);
        }
    }
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    lilboo.clearAll(`清除后台，重新进入${APP_LABEL}`);
    sleep(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    return false;
}

function answear() {
    while (true) {
        try {
            if (lilboo.isClose()) return lilboo.stop("脚本已关闭");
            if (!lilboo.Hid.deviceState()) return lilboo.stop("HID失效");
            if (Date.now() - START_TIME > DURATION_TIME) {
                withdraw_deposit();
                return lilboo.stop(`已运行${duration}分钟`);
            }

            let result = first_run ? login() : ensure_home_page();
            if (!result) continue;

            let answear_button = result.filter(item =>
                item.bounds.top >= device.height * 0.5 &&
                item.bounds.bottom <= device.height * 0.8
            );

            if (!answear_button || answear_button.length == 0) {
                global.noAnswerCount = (global.noAnswerCount || 0) + 1;
                if (global.noAnswerCount >= 5) {
                    global.noAnswerCount = 0;
                    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                    lilboo.clearAll(`多次未检测到答题按钮，重新进入${APP_LABEL}`);
                    lilboo.launchPackage(APP_PACKAGE_NAME);
                    continue;
                }
                lilboo.handlePopups(result);
                continue;
            }

            global.noAnswerCount = 0;
            let randomItem = answear_button[random(0, answear_button.length - 1)];
            lilboo.log(`检测到答题关键词，点击：${randomItem.text}`);
            lilboo.hid_random_click(randomItem.x, randomItem.y);

            sleep(1000);
            result = lilboo.getOcr();
            if (!lilboo.ocrClick("立即领取", false, null, result)) {
                lilboo.ocrClick("重新开始", true, null, result)
                continue;
            }
            lilboo.log(`答案正确，进入广告`);
            lilboo.adHandle();
            lilboo.launchPackage(APP_PACKAGE_NAME);
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }

}

function main() {
    answear();
}

module.exports = main
