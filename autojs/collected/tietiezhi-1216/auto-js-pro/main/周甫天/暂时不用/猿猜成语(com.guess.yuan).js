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
var { Lilboo } = require("../modules/dev/lilboo");
var { utils, storage } = Lilboo.tools;

const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "猿猜成语【YoloHid】"; // 脚本名称
const APP_LABEL = "猿猜成语"; // 执行的app名称
const APP_PACKAGE_NAME = "com.guess.yuan"; // 执行的app包名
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

    HOME_ELEMENT: ["我的", "红包余额", "金币", "百元红包", "去答题", "等级奖励"],

    ENTEY_AD: ["全部领取", "复活",],

};

let first_run = true;
/* ===========================================任务======================================== */

function withdraw_deposit() {
    lilboo.clearAll("开始提现");
    sleep(1000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);

    // 点击“提”字按钮
    const go_withdraw = lilboo.ppocrClick("提", true, [device.width * 0.5, device.height * 0.5, device.width, device.height * 0.7]);
    if (!go_withdraw) return lilboo.log("提现失败：未找到提现入口"), false;
    sleep(2000);

    // 找到余额上方的金币账户
    const newResult = lilboo.ppocr();
    const coin_account = newResult.find(res => res.text.includes("金币账户"));
    if (!coin_account) return lilboo.log("提现失败：未找到金币账户"), false;
    sleep(2000);

    // 通过金币账户寻找我的余额
    const amountText = newResult
        .filter(res => res.region[1] >= coin_account.region[1] && res.region[1] <= coin_account.region[1] + 250)
        .map(res => res.text)
        .join('');
    const amountMatches = amountText.match(/[0-9]+\.[0-9]+/g);
    if (!amountMatches || amountMatches.length === 0) return lilboo.log("提现失败：未识别到余额"), false;

    // 提取最后一个匹配到的数字作为余额
    const balance = parseFloat(amountMatches[amountMatches.length - 1]);
    lilboo.log(`我的余额：${balance}`);

    // 选择合适的提现金额档位
    const options = ["50.00", "20.00", "10.00", "5.00", "1.00", "0.10"];
    const selected = options.find(value => balance >= parseFloat(value));
    if (!selected) return lilboo.log("提现失败：余额不足"), false;
    lilboo.log(`提现金额：${selected}元`);

    // 寻找提现金额的档位按钮并点击
    const targetBtn = newResult.find(res => res.text === `${selected}元`);
    if (!targetBtn) return lilboo.log("提现失败：未找到提现金额按钮"), false;
    lilboo.hid_random_click(targetBtn.center[0], targetBtn.center[1]);
    sleep(2000);

    // 点击确认提现的“微信提现”按钮
    const wechatBtn = newResult.find(res => res.text === "微信提现");
    if (!wechatBtn) return lilboo.log("提现失败：未找到微信提现按钮"), false;
    lilboo.hid_random_click(wechatBtn.center[0], wechatBtn.center[1]);

    // 上传服务器
    utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
    utils.submitEarnings(selected)
    return true;
}


function login() {
    const startTime = Date.now();
    const duration = 3 * 60 * 1000; // 登录超时时间，单位毫秒
    const LOGIN_WORD = [
        { word: "始终允许", isEquals: false },
        { word: "打开", isEquals: true },
        { word: "允许", isEquals: true },
        { word: "同意并继续", isEquals: true },
        { word: "已阅读并同意", isEquals: false },
        { word: "微信登录", isEquals: false },
        { word: "同意", isEquals: true },
    ]

    lilboo.log("初次运行，检测是否登录");
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);
    while (Date.now() - startTime < duration) {
        let result = lilboo.getOcr();
        let matchCount = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
        if (matchCount > 3) {
            lilboo.log(`检测到${matchCount}个首页相关按钮，当前已在主页面`);
            first_run = false;
            return result;
        }

        let ocrResult = lilboo.detectKeywords(LOGIN_WORD);
        let is_clicked = false;
        for (let { word } of LOGIN_WORD) {
            let pos = ocrResult[word];
            if (!pos) continue;
            lilboo.log(`检测到登录相关按钮，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            if (word === "已阅读并同意") {
                lilboo.Hid.mouseClick((pos.bounds.left - 15), (pos.bounds.top + pos.bounds.bottom) / 2);
                continue;
            }
            lilboo.hid_random_click(pos.x, pos.y);
        }
        if (is_clicked) continue;
        lilboo.Hid.keyBack(1);
        launchApp(APP_PACKAGE_NAME);
        sleep(3000);
    }
    lilboo.stop(`登录超时，退出脚本`);
}

function answear() {

    let result = first_run ? login() : lilboo.getOcr();
    let matchCount = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
    if (matchCount <= 3) {
        lilboo.Hid.keyBack();
        lilboo.launchPackage(APP_PACKAGE_NAME);
        lilboo.handlePopups(result);
        return;
    }
    lilboo.ocrClick("去答题", false, null, result);
    while (true) {
        if (lilboo.isClose()) return lilboo.stop("脚本已关闭");
        if (!lilboo.Hid.deviceState()) return lilboo.stop("HID失效");
        if (Date.now() - START_TIME > DURATION_TIME) {
            withdraw_deposit();
            return lilboo.stop(`已运行${duration}分钟`);
        }

        let result = lilboo.getOcr();
        // let filterResult = result.filter([device.width * 0.2, device.height * 0.5, device.width * 0.6, device.height * 0.15]);
        let filterResult = result.filter(r => {
            let { left, top, right, bottom } = r.bounds;
            return left >= device.width * 0.2 &&
                right <= device.width * 0.8 &&
                top >= device.height * 0.5 &&
                bottom <= device.height * 0.65;
        })

        // 条件不满足时，提前处理并 continue
        if (!filterResult || filterResult.length < 1 || filterResult.length > 2 || filterResult[0].text === "提") {
            global.noAnswerCount = (global.noAnswerCount || 0) + 1;

            if (global.noAnswerCount >= 5) {
                global.noAnswerCount = 0;
                utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                lilboo.clearAll(`多次未检测到答题关键词，重新启动脚本: ${APP_LABEL}`);
                break;
            }

            lilboo.launchPackage(APP_PACKAGE_NAME);
            lilboo.handlePopups(result);
            continue;
        }

        // 满足答题条件，处理点击
        global.noAnswerCount = 0;
        lilboo.state.popupFalseCount = 0;
        lilboo.state.popupTrueCount = 0;

        let item = filterResult[random(0, filterResult.length - 1)];
        lilboo.log(`检测到答题关键词，点击：${item.text}`);
        lilboo.hid_random_click(item.x, item.y);
        sleep(2000);

        // 检测是否进入广告
        let adClicked = lilboo.ppocrClick("开", true, [device.width * 0.4, device.height * 0.55, device.width * 0.6, device.height * 0.65]);

        if (adClicked) {
            global.noEnterAdCount = 0;
            lilboo.log("答案正确，进入广告");
            lilboo.adHandle();
        } else {
            global.noEnterAdCount = (global.noEnterAdCount || 0) + 1;
            if (global.noEnterAdCount >= 20) {
                global.noEnterAdCount = 0;
                utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                lilboo.clearAll(`多次未进入广告,重启: ${APP_LABEL}`);
                break;
            }
            lilboo.handlePopups(result);
        }
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
}

function main() {
    while (true) {
        try {
            answear();
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
}

module.exports = main;