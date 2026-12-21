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
var tools = require("../modules/dev/wbx");
var WangYou = tools.WangYou;
// 初始化 Lilboo 实例


/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "乐看尽享【Root】"; // 脚本名称
const APP_LABEL = "乐看尽享"; // 执行的app名称
const APP_PACKAGE_NAME = "com.xfyl.lkjx.plus"; // 执行的app包名

const { utils, storage, root, ppocr } = WangYou.tools;
// 初始化 UiPoco
const UiPoco = root.UiPoco;
// 创建 UiPoco 实例
let poco = new UiPoco();
/* 必须：初始化创建存储系统 */
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const wangyou = new WangYou({ APP_PACKAGE_NAME: APP_PACKAGE_NAME, PASSWORD: "a12345678" });
const duration = config.duration || wangyou.duration; // 脚本持续时长
/* ===========================================配置======================================== */
const START_TIMES = storage.get("startTimes", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = START_TIMES[CURRENT_SCRIPT.id];
const DURATION_TIME = 1000 * 60 * duration;

var completed = true;
var completionOfTask = true;
var isVideo = true;
var isWithdrawDeposit = true;
var isRewardGroup = true;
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

        // 整个屏幕去除下方 1/3 区域（从 0% ~ 66.6%）
        screenWithoutBottomThird: [0, 0, w, h - third],
        // 屏幕中间的 60% 区域（从 20% ~ 80%）
        middle60: [w * 0.2, h * 0.2, w * 0.6, h * 0.6],

    };

    return regions[name] || null;
}

// 视频流程类词汇
const VIDEO_WORDS_CONFIGS = [
    { word: "立即收下", isEquals: true },
    { word: "跳过", isEquals: true },
    { word: "立即获取", isEquals: true },
    { word: "点击抽奖", isEquals: true },
    { word: "翻倍收益", isEquals: true },
    { word: "继续刷视频赚钱", isEquals: true },
    { word: "领取", isEquals: true },
    { word: "明日再来", isEquals: true }
];

// const VIDEO_WORDS_CONFIGS=[
//     "立即收下","跳过","点击","继续","翻倍","领取","签到"
// ]
// 奖励类词汇
const REWARD_WORDS_CONFIGS = [
    { word: "立即收下", isEquals: true },
    { word: "领取奖励", isEquals: true },
    { word: "立即签到", isEquals: true },
    { word: "立即领取", isEquals: true }
];
// const REWARD_WORDS_CONFIGS = [
//   "立即收下","领取奖励","立刻签到","立即领取",
// ];


// /**
//  * 将区域从 [x, y, width, height] 转为 [x1, y1, x2, y2]
//  * @param {[number, number, number, number]} region
//  * @returns {[number, number, number, number]}
//  */
// function toXY2(region) {
//     const [x, y, w, h] = region;
//     return [x, y, x + w, y + h];
// }






/**
 * 安装app
 */
function installApp() {
    //安装应用文件夹下的所有apk文件
    if ((msg = root.installApkFile(APP_PACKAGE_NAME)) && msg) {
        log('=====安装信息=====\n', msg, '\n=================================================================================\n')
    }
}
// 签到
const signIn = () => {
    wangyou.clickIfFound("放弃奖励", 500);
    utils.log("开始签到");
    let element = wangyou.findElement("已签到", 500);
    if (element) {
        utils.log("已签到，无需重复操作");
        return;
    }
    // 等待页面加载
    sleep(1000);
    // 点击“立即签到”
    if (wangyou.clickIfFound("立即签到", 500)) {
        utils.log("已点击 '立即签到'");
    } else {
        utils.log("未检测到 '立即签到' 按钮，可能已签到");
        return;
    }
    // 等待广告或弹窗出现
    sleep(1500);
    // 如果检测到广告页，处理广告
    if (root.isInAdPage()) {
        utils.log("检测到广告页面，正在处理...");
        wangyou.adHandle();
    }
    // 等待广告关闭后稳定页面
    sleep(1000);
    // 点击“立即收下”
    wangyou.clickIfFound("立即收下", 500);
    // 完成日志
    utils.log("签到流程已完成");
}
//领取奖励
const ClaimRewards = () => {
    wangyou.clickIfFound("放弃奖励", 500);
    wangyou.yoloClickOne(getRegion("screenWithoutBottomThird"))

    wangyou.hid_random_click(device.width / 2, device.height - 120)
    signIn();
    utils.log("开始领取奖励");
    sleep(500);
    wangyou.ocrClick("跳过", true);
    wangyou.hid_random_click(device.width / 2, device.height - 120)
    while (Date.now() - START_TIME < DURATION_TIME * 0.4) {
        openApp();
        let yo = wangyou.yoloClickOne(getRegion("screenWithoutBottomThird"))
        utils.log("yoloClickOne", yo);
        sleep(200);
        wangyou.ocrClick("跳过", true);
        sleep(200);
        wangyou.clickIfFound("放弃奖励", 500);
        sleep(200);
        let result = wangyou.clickIfFound("立即领取", 500);
        sleep(200);
        wangyou.handlePopups();
        if (root.isInAdPage()) {
            wangyou.adHandle();
            continue;
        }
        wangyou.hid_random_click(device.width / 2, device.height - 120)

        let ocrResult = wangyou.getOcr();
        let lingquList = ocrResult.filter(function (item) {
            return item.text.indexOf("明天继续") !== -1;
        });
        utils.log("明日继续", lingquList);

        let ocrMatches = poco.findMultipleTexts(REWARD_WORDS_CONFIGS, 1000); // 返回数组形式
        utils.log("开始识别关键字");

        for (var i = 0; i < REWARD_WORDS_CONFIGS.length; i++) {
            var word = REWARD_WORDS_CONFIGS[i];
            var pos = ocrMatches[i]; // 数组按索引对应
            if (!pos) continue;
            utils.log("检测到关键字：" + pos.text + "，坐标：(" + pos.x + ", " + pos.y + ")");
            wangyou.hid_random_click(pos.x, pos.y);
            if (word === "立即收下") {
                sleep(1000);
            }
            if (lingquList.length >= 2) {
                utils.log("明日继续", lingquList);
                completed = false;
                root.killPackage(APP_PACKAGE_NAME);
                sleep(1000);
                root.launchApp(APP_PACKAGE_NAME, 10);
                break;
            }
        }
        installApp();

    }
    if (completed) {
        completed = false
    }
    utils.log("领取奖励已完成");
    utils.log("关闭app");
    root.killPackage(APP_PACKAGE_NAME);
    sleep(2000);
    utils.log("启动APP");
    root.launchApp(APP_PACKAGE_NAME);
    sleep(1000);
}

// 领奖励
const award = () => {
    wangyou.hid_random_click(device.width / 2, device.height - 120)
    signIn();
    wangyou.handlePopups();
    if (root.isInAdPage()) {
        wangyou.adHandle();

    }
    sleep(1000);
    ClaimRewards()
}
// 看视频
const watchVideo = () => {
    while (Date.now() - START_TIME < DURATION_TIME - (1000 * 60 * 5)) {
        openApp()
        wangyou.clickIfFound("视频", 300);
        wangyou.ocrClick("跳过", true);
        wangyou.yoloClickOne(getRegion("screenWithoutUpperTop"));
        installApp();
        wangyou.handlePopups();
        if (root.isInAdPage()) {
            wangyou.adHandle();
            continue;
        }

        let ocrMatches = poco.findMultipleTexts(VIDEO_WORDS_CONFIGS, 3000); // 返回数组，与 words 一一对应
        utils.log("执行中");

        var click = false;

        for (var i = 0; i < VIDEO_WORDS_CONFIGS.length; i++) {
            var word = VIDEO_WORDS_CONFIGS[i];
            var pos = ocrMatches[i];
            if (!pos) continue;

            utils.log("检测到关键字：" + pos.text + "，坐标：(" + pos.x + ", " + pos.y + ")");
            click = wangyou.hid_random_click(pos.x, pos.y);
            utils.log("点击结果", click);

            if (pos.text === "翻倍收益") {
                sleep(1000);
                let ocrResults = wangyou.clickIfFound("去看视频直接翻倍", 200);
                utils.log("去看视频直接翻倍", ocrResults);
            } else if (pos.text === "领取") {
                sleep(1000);
                let ocrResults = wangyou.clickIfFound("立即获取", 300);
                utils.log("立即获取", ocrResults);
            } else if (pos.text === "明日再来") {
                var excludeWords = ["翻倍收益", "明日再来"];
                words = words.filter(function (w) {
                    return excludeWords.indexOf(w) === -1;
                });
                utils.log("移除翻倍收益");
                utils.log("移除明日再来");
            }
        }

        if (!click) {
            while (wangyou.handlePopups()) {
                sleep(1000);
            }
            root.swipeUp();
            utils.log("上滑");
        }
        sleep(500);

    }
    isVideo = false;
    utils.log("视频已看完");
    root.killPackage(APP_PACKAGE_NAME);
    sleep(1000);
    utils.log("启动APP");
    root.launchApp(APP_PACKAGE_NAME, 8);
    sleep(1000);
}
// 提现功能
const withdrawDeposit = () => {
    openApp();
    wangyou.clickIfFound("放弃奖励", 300);
    utils.log("开始提现");
    let result = wangyou.clickIfFound("提现", 300);

    utils.log("提现按钮点击结果:", result);
    sleep(1000);
    // 处理弹窗、广告页
    wangyou.handlePopups();
    if (root.isInAdPage()) {
        wangyou.adHandle();

    }
    // 获取 OCR 余额信息
    let ocr = wangyou.getOcr();
    let par = parseYuanbaoInfo(ocr);
    wangyou.clickIfFound("放弃奖励", 300);
    // 处理弹窗、广告页
    if (!result) {
        wangyou.ocrClick("放弃奖励", true)
        sleep(1000);
        wangyou.ocrClick("提现", true, getRegion("lowerBottom"))

    }
    wangyou.handlePopups();
    utils.log("当前余额:", par.money);
    // 优先尝试从高金额往低点击
    var clickedAmount = null;
    var ocrResult = false;
    if (!par) {
        utils.log("余额解析失败");
        return;
    }
    if (par.money >= 10) {
        ocrResult = wangyou.ocrClick("10元", true);
        utils.log("尝试点击提现金额: 10元", ocrResult);
        if (ocrResult) clickedAmount = 10;
    } else if (par.money >= 5) {
        ocrResult = wangyou.ocrClick("5元", true);
        utils.log("尝试点击提现金额: 5元", ocrResult);
        if (ocrResult) clickedAmount = 5;
    } else if (par.money >= 2) {
        ocrResult = wangyou.ocrClick("2元", true);
        utils.log("尝试点击提现金额: 2元", ocrResult);
        if (ocrResult) clickedAmount = 2;
    } else if (par.money >= 0.5) {
        ocrResult = wangyou.ocrClick("0.5元", true);
        utils.log("尝试点击提现金额: 0.5元", ocrResult);
        if (ocrResult) clickedAmount = 0.5;
    } else if (par.money >= 0.3) {
        ocrResult = wangyou.ocrClick("0.3元", true);
        utils.log("尝试点击提现金额: 0.3元", ocrResult);
        if (ocrResult) clickedAmount = 0.3;
    }
    // 处理弹窗、广告页
    wangyou.handlePopups();
    if (root.isInAdPage()) {
        wangyou.adHandle();

    }
    sleep(2000);
    if (ocrResult) {
        let result1 = wangyou.ocrClick("立即提现", true, getRegion("screenWithoutTopThird"));
        sleep(1500);
        if (wangyou.ocrClick("立即打卡", true, getRegion("screenWithoutTopThird"))) {
            utils.log("提现失败");
            isWithdrawDeposit = false;
            completionOfTask = false;
        } else if (result1) {
            utils.log("点击立即提现:", result1);
            utils.log("提现成功，金额:", clickedAmount);
            utils.submitEarnings(clickedAmount);
            isWithdrawDeposit = false;
            completionOfTask = false;
        }
        sleep(1000);
    }
};

// 任务
const Task = () => {
    openApp();
    wangyou.clickIfFound("放弃奖励", 200);
    wangyou.handlePopups();
    if (completed) {
        openApp();
        wangyou.hid_random_click(device.width / 2, device.height - 120)
        award();
    }
     
    if (isVideo) {
        openApp();
        watchVideo()
    }

    if (isWithdrawDeposit)
        openApp(); {
        withdrawDeposit()
        utils.log("提现已完成");
        utils.log("任务已完成");
    }
}
const runAllTasks = () => {
    utils.log('开始执行所有任务');
    while (true) {
        if (Date.now() - START_TIME > DURATION_TIME) {
            log(`脚本执行时间已达到${duration}分钟，退出脚本`);
            root.killPackage(APP_PACKAGE_NAME);
            break;
        }
        // 检查是否在目标App中运行，如果不是则启动该App
        openApp()
        wangyou.handlePopups();
        if (root.isInAdPage()) {
            wangyou.adHandle();
            continue;
        }
        if (completionOfTask) {
            Task();
            continue;
        }
        utils.log("任务全部已完成");


    }
}



const main = () => {
    runAllTasks();
}



// 解析元宝信息，例如从 "57180=0.57元" 中提取元宝数量与对应金额
function parseYuanbaoInfo(ocrResults) {
    // 查找包含 "=" 和 "元" 的文本（表示元宝换算信息）
    const match = ocrResults.find(r => r.text.includes('=') && r.text.includes('元'));
    if (!match) return false;

    // 按 "=" 分割字符串，得到左边是元宝数量，右边是金额
    const [yuanbaoStr, moneyStr] = match.text.split('=');
    const yuanbao = parseInt(yuanbaoStr);
    const money = parseFloat(moneyStr.replace('元', ''));

    // 若解析失败则返回 false
    if (isNaN(yuanbao) || isNaN(money)) return false;

    // 计算比例
    const rate = money / yuanbao;

    // 返回解析结果
    return { yuanbao, money, rate };
}
const test = () => {
    console.log("WangYou 初始化...");

    // sleep(1000); // 若必要可加

    // let one = new UiPoco()
    // let a= one.text("领取奖励").findOne()
    // if (a) {
    //     console.log("获得:", one);
    //     console.log("获得x  y:", a.getXY());
    // } else {
    //     console.warn("未找到‘领取奖励’按钮");
    // }
    // let start = new Date();
    // // let ocr = wangyou.ocrClick("立即领取", true);
    // let click= wangyou.clickIfFound("放弃奖励", 200);
    // console.log("点击结果",click);
    // let endTime = new Date();
    // let elapsedTime = (endTime - start) / 1000; // 转换为秒
    // console.log(`执行时间: ${elapsedTime.toFixed(2)} 秒`);
    // ClaimRewards();
    // var startTime = new Date().getTime(); // 获取开始时间（毫秒）
    // var ocrMatches = poco.findMultipleTexts(words1, 300);
    // var endTime = new Date().getTime();   // 获取结束时间（毫秒）

    // console.log("ocrMatches:", ocrMatches);
    // console.log("识别耗时：" + (endTime - startTime) + "ms");

    // for (var i = 0; i < ocrMatches.length; i++) {
    //     var match = ocrMatches[i];
    //     if (match) {
    //         var word = words1[i];
    //         utils.log("匹配到关键词 \"" + word + "\"，点击坐标：(" + match.x + ", " + match.y + ")");
    //         wangyou.hid_random_click(match.x, match.y);

    //         // 特定关键词点击后延时
    //         if (word === "立即收下") {
    //             sleep(1000);
    //         }
    //     }
    // }
    // watchVideo()
    let ocrMatches = poco.findMultipleTexts(REWARD_WORDS_CONFIGS, 1000); // 返回数组形式
    console.log("proc", ocrMatches);
    // withdrawDeposit();
    // root.killAllPackage();


};

module.exports = main;