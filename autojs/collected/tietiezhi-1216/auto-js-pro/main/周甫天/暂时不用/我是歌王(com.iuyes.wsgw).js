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

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "我是歌王【YoloHid】"; // 脚本名称
const APP_LABEL = "我是歌王"; // 执行的app名称
const APP_PACKAGE_NAME = "com.iuyes.wsgw"; // 执行的app包名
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
        { word: "同意", isEquals: true },
        { word: "微信登录", isEquals: false },
        { word: "同意并继续", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "始终允许", isEquals: false },
        { word: "允许", isEquals: true },
    ],

    HOME_ELEMENT: ["打款", "提现", "猜歌", "猜歌助理", "设置", "红包群", "惊喜抽奖"],
};

let first_run = true
/* ===========================================任务======================================== */
function login() {
    lilboo.log(`初次运行，检测是否登录`);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);
    const startTime = Date.now();
    const duration = 3 * 60 * 1000; // 登录超时时间，单位毫秒
    while (Date.now() - startTime < duration) {
        let result = lilboo.getOcr();

        let matchCount = CONFIG.HOME_ELEMENT.filter(word => result.some(res => res.text.includes(word))).length;

        if (matchCount > 4) {
            first_run = false;
            return true;
        }

        let isClicked = false;
        let ocrResult = lilboo.detectKeywords(CONFIG.LOGIN_WORD, false, result);
        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = ocrResult[word]
            if (!pos) continue
            isClicked = true;
            lilboo.log(`检测到登录相关按钮，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            lilboo.hid_random_click(pos.x, pos.y);
        }
        if (!isClicked) lilboo.handlePopups(result);
    }
    lilboo.stop(`登录超时，退出脚本`);
}
function ensure_home_page() {
    for (let i = 0; i < 8; i++) {
        let result = lilboo.getOcr();

        let matchCount = CONFIG.HOME_ELEMENT.filter(word => result.some(res => res.text.includes(word))).length;

        lilboo.log(`检测到${matchCount}个首页相关按钮`);
        if (matchCount > 4) {
            return result;
        } else if (matchCount > 2) {
            lilboo.handlePopups(result);
            lilboo.Hid.keyBack().mouseClick(200, device.height - 100);
        } else {
            lilboo.handlePopups(result);
            lilboo.launchPackage(APP_PACKAGE_NAME);
            lilboo.Hid.keyBack();
        }
    }
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    lilboo.clearAll(`清空后台并重启应用`);
    sleep(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    return false;
}

function answear() {
    while (true) {
        if (Date.now() - START_TIME > DURATION_TIME) {
            lilboo.stop(`脚本运行时间超过${duration}分钟，脚本结束`);
        }
        let ocrResult = ensure_home_page();
        if (!ocrResult) continue;

        let result = ocrResult.filter(item =>
            item.bounds.top >= device.height * 0.70 &&
            item.bounds.bottom <= device.height * 0.90
        );

        if (!result || result.length <= 0 || result.length > 2) continue;

        let item = result[random(0, result.length - 1)];
        lilboo.log(`检测到答题关键词，点击：${item.text}`);
        lilboo.hid_random_click(item.x, item.y);

        let button_ocr = lilboo.getOcr([0, device.height * 0.6, device.width, device.height * 0.2]);
        let target = button_ocr.find(res => res.text.includes("全部领取") || res.text.includes("复活"));
        if (!target) continue;

        lilboo.log(`点击：${target.text}`);
        lilboo.hid_random_click(target.x, target.y);
        lilboo.adHandle();
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
}
function main(hid, yolo) {
    lilboo.init(hid, yolo);

    while (true) {
        try {
            if (first_run) login();
            answear();
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
}
module.exports = main;