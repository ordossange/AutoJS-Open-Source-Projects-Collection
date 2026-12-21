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
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "成语闯关王【YoloHid】"; // 脚本名称
const APP_LABEL = "成语闯关王"; // 执行的app名称
const APP_PACKAGE_NAME = "com.whshqxwl.cycgw"; // 执行的app包名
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
        { word: "同意", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "允许", isEquals: true },
    ],

    HOME_ELEMENT: ["打款微信", "提现", "成语", "红包群", "可领取", "现金任务", "闯关等级"],

    ENTEY_AD: ["全部领取", "立即复活"],
    NOVICE_GUIDE: ["全部领取", "复活", "立即领取", "下一题", "转入微信零钱", "点击确认", "继续赚钱",],
};

let first_run = true
/* ===========================================任务======================================== */
function novice_guide() {
    const startTime = Date.now();
    const durationTime = 1000 * 60 * 3;
    noviceGuide:
    while (Date.now() - startTime < durationTime) {

        let ocrResult = lilboo.getOcr()
        // 从ocrResult中获取答题选项

        let result = ocrResult.filter(item =>
            item.bounds.top >= device.height * 0.7 &&
            item.bounds.bottom <= device.height * 0.85
        );

        let yoloHand = lilboo.yoloFindOne(null, ["hand"], "hand");
        if (yoloHand) {
            lilboo.log(`检测到手，点击：${yoloHand.label},坐标：(${yoloHand.x}, ${yoloHand.y})`);
            lilboo.hid_random_click(yoloHand.x, yoloHand.y);
        } else if (result && result.length > 0) {
            let item = result[random(0, result.length - 1)];
            lilboo.log(`检测到答题关键词，点击：${item.text}`);
            lilboo.hid_random_click(item.x, item.y);
            sleep(2000);
        }

        let result_1 = lilboo.getOcr();
        for (let word of CONFIG.NOVICE_GUIDE) {
            let item = result_1.find((res) => res.text.includes(word));
            if (item) {
                if (word == "全部领取" || word == "复活") {
                    lilboo.log(`退出新手引导`);
                    lilboo.hid_random_click(item.x, item.y);
                    lilboo.adHandle();
                    break noviceGuide;
                }
                lilboo.hid_random_click(item.x, item.y);
                lilboo.log(`检测到新手引导关键词，点击：${word}`);
                break;
            }
        }
    }
}
function login() {
    lilboo.log(`初次运行，检测是否登录`);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);
    const startTime = Date.now();
    const duration = 3 * 60 * 1000; // 登录超时时间，单位毫秒
    while (Date.now() - startTime < duration) {
        let result = lilboo.getOcr();
        let len = CONFIG.HOME_ELEMENT.filter(word => result.some(res => res.text.includes(word))).length;
        if (len > 3) {
            first_run = false;
            lilboo.log(`检测到${len}个首页相关按钮，当前已在主页面`);
            return true;
        }

        let ocrResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, false, result);
        let is_clicked = false;

        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = ocrResult[word]
            if (!pos) continue
            is_clicked = true;
            lilboo.log(`检测到登录相关按钮，点击：${word}，坐标：(${pos.x}, ${pos.y})`);

            if (word == "已阅读并同意") {
                lilboo.Hid.mouseClick((pos.bounds.left - 10), (pos.bounds.top + pos.bounds.bottom) / 2);
                continue
            }
            lilboo.hid_random_click(pos.x, pos.y);
        }
        if (is_clicked) continue;
        lilboo.handlePopups(result);
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
    lilboo.stop(`登录超时，退出脚本`);
}
function ensure_home_page() {
    for (let i = 0; i < 8; i++) {
        let result = lilboo.getOcr();

        let matchCount = CONFIG.HOME_ELEMENT.filter(word => result.some(res => res.text.includes(word))).length;

        lilboo.log(`检测到${matchCount}个首页相关按钮`);
        if (matchCount > 5) return result;

        lilboo.handlePopups(result);

        if (matchCount > 3) {
            lilboo.hid_random_click(200, device.height - 100);
            continue;
        }
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    lilboo.clearAll(`多次尝试后，未检测到首页，重启应用${APP_LABEL}`);
    sleep(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    return false;
}

function answear() {
    while (true) {
        if (lilboo.isClose()) return lilboo.stop("脚本已关闭");
        if (!lilboo.Hid.deviceState()) return lilboo.stop("HID失效");
        if (Date.now() - START_TIME > DURATION_TIME) {
            return lilboo.stop(`已运行${duration}分钟`);
        }

        let ocrResult = ensure_home_page();
        if (!ocrResult) continue;
        lilboo.popupHandleCount(!lilboo.handlePopups(ocrResult));

        let result = ocrResult.filter(item =>
            item.bounds.top >= device.height * 0.65 &&
            item.bounds.bottom <= device.height * 0.85
        );

        let yoloHand = lilboo.yoloFindOne(null, ["hand"], "hand");
        if (yoloHand) {
            lilboo.log(`检测到手，点击：${yoloHand.label},坐标：(${yoloHand.x}, ${yoloHand.y})`);
            lilboo.hid_random_click(yoloHand.x, yoloHand.y);
        } else if (result && result.length > 0) {
            let item = result[random(0, result.length - 1)];
            lilboo.log(`检测到答题关键词，点击：${item.text}`);
            lilboo.hid_random_click(item.x, item.y);
            sleep(2000);
        }
        let button_ocr = lilboo.getOcr([0, device.height * 0.6, device.width, device.height * 0.2]);
        let target = button_ocr.find(res => res.text.includes("全部领取") || res.text.includes("复活"));
        if (!target) {
            global.noEnterAdCount = (global.noEnterAdCount || 0) + 1;
            if (global.noEnterAdCount >= 18) {
                global.noEnterAdCount = 0;
                utils.submitScreenshots(captureScreen(), APP_LABEL + new Date().toLocaleTimeString('zh-CN', { hour: '2-digit', minute: '2-digit' }));
                lilboo.clearAll(`多次未进入广告，重新进入${APP_LABEL}`);
                lilboo.launchPackage(APP_PACKAGE_NAME);
                continue;
            }
            continue;
        }

        global.noEnterAdCount = 0;
        lilboo.log(`点击：${target.text}`);
        lilboo.hid_random_click(target.x, target.y);
        lilboo.adHandle();
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
}
function main() {
    while (true) {
        try {
            if (first_run) {
                login();
                novice_guide();
            }
            answear();
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
}
module.exports = main;