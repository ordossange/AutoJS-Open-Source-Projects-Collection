/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 30
    }
]
// @configuration_end
var { Lilboo } = require("../modules/dev/lilboo");
var { utils, storage } = Lilboo.tools

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "赏金多多【YoloHid】"; // 脚本名称
const APP_LABEL = "赏金多多"; // 执行的app名称
const APP_PACKAGE_NAME = "shangjin.jzhc.app"; // 执行的app包名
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

lilboo.log(DURATION_TIME)
lilboo.log(`${config} , ${duration}`)
/* ===========================================配置======================================== */

const TASKS = [
    {
        name: "每日签到领现金",
        btnWord: ["去签到", "可领取", "明日领"],
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
        lastExecutedTime: 0,
    },
    {
        name: "看广告领金币奖励",
        btnWord: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 2, // 每5分钟一次
        lastExecutedTime: 0,
    },
    {
        name: "读文抢大额奖励",
        btnWord: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 20, // 每1小时一次
        lastExecutedTime: 0,
    },
    {
        name: "喝水打卡领金币",
        btnWord: ["可领取", "去领取"],
        enabled: true,
        cooldown: 1000 * 60 * 5, // 每5分钟一次
        lastExecutedTime: 0,
    },
    {
        name: "金币红包自动领",
        btnWord: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24, // 每24小时一次
        lastExecutedTime: 0,
    },
    {
        name: "换现金",
        btnWord: "换现金",
        enabled: true,
        cooldown: 1000 * 60 * 5, // 每24小时一次
        lastExecutedTime: 0,
    },
    {
        name: "可领取",
        btnWord: "可领取",
        enabled: true,
        cooldown: 0, // 每24小时一次
        lastExecutedTime: 0,
    }
];

const CONFIG = {

    MONEY_PAGE_WORD: [
        "首页",
        "短剧",
        "猜歌",
        "赚钱",
        "我的",
        "提现",
        "去完成",
        "去观看",
        "待领取",
        "换现金",
        "可领取",
        "去领取",
        "点击领取",
        "我的金币",
        "我的现金",
        "视频领金币",
        "每日三餐补贴",
        "开启红包提醒",
        "金币红包自动领",
        "每日签到领现金",
        "读文抢大额奖励",
        "喝水打卡领金币",
        "看广告领金币奖励",
        "看文章领21份奖励",
    ],

    LOGIN_WORD: [
        { word: "始终允许", isEquals: false },
        { word: "立即登录领取", isEquals: false },
        { word: "同意", isEquals: true },
        { word: "同意并继续", isEquals: false },
        { word: "微信登录", isEquals: true },
        { word: "微信一键登录", isEquals: false },
        { word: "開", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "允许", isEquals: true },
        { word: "赚钱", isEquals: true },

    ],
};
let first_run = true;
/* ===========================================方法======================================== */

function login() {
    lilboo.log(`开始登录...`);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(10000);
    const startTime = Date.now();
    const duration = 3 * 60 * 1000; // 登录超时时间，单位毫秒
    while (Date.now() - startTime < duration) {
        let result = lilboo.getOcr();

        let matchCount = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;

        if (matchCount > 6) return lilboo.log(`检测到${matchCount}个赚钱页面相关按钮，当前已在赚钱页面`), true;

        let is_clicked = false;
        let ocrResults = lilboo.detectKeywords(CONFIG.LOGIN_WORD, false, result);
        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = ocrResults[word];
            if (!pos) continue;
            lilboo.log(`检测到登录相关按钮，点击：${word}`);
            is_clicked = true;

            if (word == "赚钱") {
                let button = lilboo.cache_word("赚钱", true, [0, ~~(device.height * 0.9), ~~(device.width), ~~(device.height * 0.1)])
                button && lilboo.Hid.mouseClick(button.x, button.y - 70, 500);
                sleep(2000);
                continue;
            }
            lilboo.hid_random_click(pos.x, pos.y, 500);
            sleep(2000);
        }
        if (is_clicked) continue;

        lilboo.handlePopups(result);
        // lilboo.launchPackage(APP_PACKAGE_NAME);
    }
    lilboo.stop(`登录超时`);
}

function ensureInMoneyPage() {
    let count = 0;
    const retry_count = 8;
    while (count++ < retry_count) {
        let result = lilboo.getOcr();
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        lilboo.log(`检测到${len}个赚钱页面相关按钮`);

        if (len >= 10 && result.some(r => r.text.includes("我的金币"))) return result;

        lilboo.handlePopups(result);

        if (len >= 4) {
            let money_button = lilboo.cache_word("赚钱", true);
            money_button && lilboo.Hid.mouseClick(money_button.x, money_button.y - 70, 500);
            continue;
        }

        lilboo.Hid.keyBack();
        lilboo.handlePopups(result);
        lilboo.launchPackage(APP_PACKAGE_NAME);
        sleep(5000);
    }
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    lilboo.clearAll(`多次未进入任务页面，重新进入${APP_LABEL}`);
    sleep(5000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    return false;
}

/* ===========================================任务======================================== */
function grab_reward_by_read_article() {

    let result = lilboo.getOcr([~~(device.width * 0.8), device.height * 0.7, ~~(device.width * 0.2), device.height * 0.2]);

    let [complete_count, total_count] = (result.map(r => r.text.match(/(\d+)\/(\d+)/)).find(m => m) || [, 0, 0]).slice(1).map(Number);

    while (complete_count < total_count) {
        lilboo.launchPackage(APP_PACKAGE_NAME);

        result = lilboo.getOcr();
        [complete_count, total_count] = (result.map(r => r.text.match(/(\d+)\/(\d+)/)).find(m => m) || [, complete_count, total_count]).slice(1).map(Number);

        let matchCount = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        if (matchCount >= 5) return lilboo.log(`检测到${matchCount}个首页元素,退出任务`), true;

        // 是否已全部完成
        if (complete_count >= total_count) {
            let task = TASKS.find(t => t.name == "读文抢大额奖励");
            task.enabled = false;
            lilboo.log(`任务：${task.name} 已完成`);
            return true;
        }

        let none_article = result.find((res) => res.text.includes("文章准备中，请稍后再来"));
        if (none_article) return lilboo.log("文章准备中，请稍后再来"), true;

        lilboo.log(`已观看${complete_count}篇文章，共${total_count}篇文章`);

        // 区域内随机点击一个位置
        let randomX = random(200, device.width - 200);
        let randomY = random(200, device.height * 0.4);
        lilboo.hid_random_click(randomX, randomY);
        sleep(2000);

        let watch_button = lilboo.getOcr([device.width * 0.2, ~~(device.height * 0.8), device.width * 0.6, ~~(device.height * 0.2)]).find(res => res.text.includes("阅读原文"));
        if (!watch_button) {
            lilboo.handlePopups(result);
            if ((global.noButtonCount = (global.noButtonCount || 0) + 1) >= 5) {
                lilboo.log("连续5次未找到阅读按钮，退出读文任务");
                global.noButtonCount = 0;
                return;
            }
            continue;
        }

        // 找到按钮，重置计数器
        global.noButtonCount = 0;
        lilboo.hid_random_click(watch_button.x, watch_button.y);

        lilboo.cache_click("前往", true, [device.width * 0.6, device.height * 0.5, device.width * 0.2, device.height * 0.1]);
        sleep(random(10000, 15000));

        if (!lilboo.yoloClickOne()) {
            if ((global.noCloseButtonCount = (global.noCloseButtonCount || 0) + 1) >= 5) {
                lilboo.log("连续5次未找到关闭按钮，退出读文任务");
                global.noCloseButtonCount = 0;
                return;
            }
            continue;
        }
        // 成功点击，重置计数器
        global.noCloseButtonCount = 0;
        sleep(2000);

        lilboo.cache_click("继续观看", true);
    }
    return false;
}

function execute_tasks(result) {
    let isExecuted = false;
    tasks:
    for (let task of TASKS) {
        let button = lilboo.taskInfomation(task.name, task.btnWord, 50, result);
        if (task.enabled && button && Date.now() - task.lastExecutedTime > task.cooldown) {
            lilboo.log(`冷却结束，执行任务：${task.name}`);
            isExecuted = true;
            switch (task.name) {

                case "看广告领金币奖励":
                    for (let res of result) {
                        let matches = res.text.match(/看广告领金币奖励.*?(\d+)\/(\d+).*?/);
                        if (!matches) continue;
                        lilboo.log(`看广告领金币奖励：${matches[1]}/${matches[2]}`);
                        if (matches && Number(matches[1]) >= Number(matches[2])) {
                            lilboo.log("今日看广告领金币奖励已完成");
                            task.enabled = false;
                            break;
                        }
                    }
                    lilboo.hid_random_click(button.x, button.y, 500);
                    lilboo.adHandle();
                    break;

                case "每日签到领现金":
                    switch (button.text) {
                        case "明日领": // 明日领
                            lilboo.log("今日已签到");
                            task.enabled = false;
                            break;
                        case "去签到":
                            lilboo.hid_random_click(button.x, button.y);
                            sleep(random(2000, 4000));
                            lilboo.ppocrClick("立即领今日打款", true);
                            sleep(random(1000, 3000));
                            lilboo.ppocrClick("明天继续领钱", true);
                            break;
                    }
                    break;

                case "金币红包自动领":
                    let complete_count = 0;
                    let total_count = 0;
                    for (let res of result) {
                        let matches = res.text.match(/金币红包自动领.*?(\d+)\/(\d+).*?/);
                        if (matches) {
                            complete_count = Number(matches[1]);
                            total_count = Number(matches[2]);
                            break;
                        }
                    }
                    lilboo.hid_random_click(button.x, button.y);
                    sleep(random(1000, 3000));
                    while (complete_count < total_count) {
                        lilboo.log(`当前完成次数：${complete_count}/${total_count}`);
                        lilboo.adHandle()
                        complete_count++;
                    }
                    if (total_count > 0 && complete_count >= total_count) {
                        task.enabled = false;
                        lilboo.log(`任务：${task.name} 已完成`);
                    }
                    break;

                case "喝水打卡领金币":
                    lilboo.hid_random_click(button.x, button.y);
                    sleep(1000);
                    lilboo.ppocrClick("喝水打卡领", false, [0, device.height * 0.6, device.width, device.height * 0.8])
                    sleep(random(1000, 3000));
                    let watch_ad_button = lilboo.ppocrClick("看广告再领", false, [0, device.height * 0.6, device.width, device.height * 0.8])
                    watch_ad_button && lilboo.adHandle();
                    break;

                case "读文抢大额奖励":
                    lilboo.hid_random_click(button.x, button.y);
                    sleep(random(1000, 3000));
                    grab_reward_by_read_article();
                    break;

                case "可领取":
                case "换现金":
                    lilboo.hid_random_click(button.x, button.y);
                    sleep(random(1000, 3000));
                    lilboo.handlePopups();
                    break;

            }
            task.lastExecutedTime = Date.now();
            break tasks;
        }
    }
    return isExecuted;
}
function runAllTasks() {
    lilboo.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);
    while (true) {
        try {
            if (lilboo.isClose()) return lilboo.stop("脚本已关闭");
            if (!lilboo.Hid.deviceState()) return lilboo.stop("HID失效");
            if (Date.now() - START_TIME > DURATION_TIME) {
                return lilboo.stop(`已运行${duration}分钟`);
            }

            if (first_run) {
                login();
                first_run = false;
            }

            let taskExecuted = false;
            let result = ensureInMoneyPage();
            if (!result) continue;

            if (execute_tasks(result)) taskExecuted = true;

            if (!taskExecuted) {
                lilboo.log(`当前没有可执行任务，观看主页`);
                let home_button = lilboo.cache_word("首页", true);
                if (!home_button) {
                    lilboo.log(`未找到首页按钮`);
                    continue;
                }
                lilboo.hid_random_click(home_button.x, home_button.y - 70, 500);
                let endTime = Date.now() + 1000 * 60 * 5;
                while (Date.now() < endTime) {
                    sleep(1000 * 30);
                    lilboo.handlePopups();
                    lilboo.swipe("up");
                    if (TASKS.some(task => task.enabled && task.cooldown > 0 && Date.now() - task.lastExecutedTime >= task.cooldown)) break;
                    if (Date.now() - START_TIME > DURATION_TIME) break;
                    lilboo.log("等待任务解冻中...");
                }
            }
        } catch (error) {
            console.error(error.message);
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
}

function main() {
    runAllTasks();
}
module.exports = main
