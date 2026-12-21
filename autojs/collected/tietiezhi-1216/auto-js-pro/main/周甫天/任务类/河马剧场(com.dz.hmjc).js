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
    },
    {
        "label": "任务",
        "type": "checkbox",
        "key": "tasks",
        "default": [
            "签到",
            "看小视频领金币",
            "逛街领金币",
            "开宝箱,去领取,领取,待领取"
        ],
        "options": [
            { "value": "签到", "label": "签到" },
            { "value": "看小视频领金币", "label": "看小视频领金币" },
            { "value": "逛街领金币", "label": "逛街领金币" },
            { "value": "开宝箱,去领取,领取,待领取", "label": "开宝箱" }
        ]
    }
]
// @configuration_end
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "河马剧场"; // 脚本名称
const APP_LABEL = "河马剧场"; // 执行的app名称
const APP_PACKAGE_NAME = "com.dz.hmjc"; // 执行的app包名
/* 必须：脚本的全局常量 */
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
/* ===========================================配置======================================== */

const TASKS = [
    {
        name: "去领取",
        btnWord: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 2,
        lastExecutedTime: 0,
    },
    {
        name: "签到",
        btnWord: "去签到",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24, // 24小时一次
        lastExecutedTime: 0,
    },
    {
        name: "看小视频领金币",
        btnWord: "去观看",
        enabled: true,
        cooldown: 1000 * 60 * 10, // 每10分钟一次
        lastExecutedTime: 0,
    },
    {
        name: "逛街领金币",
        btnWord: "去逛街",
        enabled: true,
        cooldown: 1000 * 60 * 10, // 每10分钟一次
        lastExecutedTime: 0,
    },
    {
        name: "开宝箱",
        btnWord: "开宝箱",
        enabled: true,
        cooldown: 1000 * 60 * 5, // 每5分钟一次
        lastExecutedTime: 0,
    },
    {
        name: "领取",
        btnWord: /^领取$/,
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
    {
        name: "待领取",
        btnWord: /^待领取$/,
        enabled: true,
        cooldown: 1000 * 60 * 1,
        lastExecutedTime: 0,
    }
];

const enabledTasks = config.tasks;
if (enabledTasks) TASKS.forEach(task => task.enabled = enabledTasks.some(item => item.split(",").map(s => s.trim()).includes(task.name)));

const CONFIG = {

    MINE_PAGE_WORD: [
        "消息",
        "钱包",
        "提现",
        "我的商城",
        "预约",
        "浏览记录",
        "在追",
        "点赞",
        "发布",
        "编辑",
        "短剧",
        "小说"
    ],

    MONEY_PAGE_WORD: [
        "首页",
        "剧场",
        "福利",
        "追剧",
        "我的",
        "开宝箱",
        "去签到",
        "去观看",
        "去逛街",
        "去看剧",
        "去邀请",
        "去分享",
        "去添加",
        "去参加",
        "金币余额",
        "现金余额",
        "日常任务",
        "邀请好友",
        "福利中心",
        "福利商城",
        "看剧领金币",
        "金币红包雨",
        "逛街领金币",
        "分享领金币",
        "添加桌面组件",
        "看小视频领金币",
        "饭点看剧领补贴",
    ],

    LOGIN_WORD: [
        { word: "始终允许", isEquals: false },
        { word: "始终打开", isEquals: true },
        { word: "允许", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "同意并继续", isEquals: true },
        { word: "同意", isEquals: true },
        { word: "我知道了", isEquals: true },
        { word: "点击登录", isEquals: true },
        { word: "我的", isEquals: true },
    ],

};
let first_run = true;

function withdraw_deposit() {
    lilboo.log("开始执行提现流程...");
    /**********************************************************************************/
    let result = ensureInMoneyPage();
    if (!result) return lilboo.log(`未进入我的现金页面`), false;

    let cash_balance = lilboo.taskInfomation("现金余额", /\d+\.\d+/, 100, result);
    if (!cash_balance) return lilboo.log(`未检测到我的余额`), false;

    let my_balance = Number(cash_balance.text.replace(/[^0-9.]/g, ""));
    lilboo.log(`当前余额：${my_balance}`);
    if (my_balance <= 0.3) return lilboo.log(`余额不足，无法提现`), false;

    if (!lilboo.ocrClick("去提现", false, null, result)) return false;

    result = lilboo.getOcr();

    lilboo.ocrClick("每日可提现一次", true, null, result);
    sleep(2000);

    lilboo.ocrClick("去绑定", true) && bidding_wechat();

    lilboo.adHandle();

    for (let i = 0; i < 3; i++) {
        let captureResult = lilboo.getOcr();
        let amountMatch = captureResult.map(res => res.text.match(/成功提现\s*([\d.]+)\s*元/)).find(m => m);
        if (amountMatch) {
            lilboo.log(`提现成功，提现金额：${amountMatch[1]}元`);
            utils.submitScreenshots(captureScreen(), APP_LABEL + "提现成功");
            utils.submitEarnings(amountMatch[1]);
            return true;
        } else {
            lilboo.handlePopups();
            sleep(2000);
            lilboo.launchPackage(APP_PACKAGE_NAME);
            sleep(2000);
        }
    }
    lilboo.log(`提现失败`);
    return false;
}

function bidding_wechat() {
    const withdraw_word = ["允许", "我已阅读并同意", "微信登录", "去绑定", "每日可提现一次",]
    for (let i = 0; i < 5; i++) {
        let result = lilboo.getOcr();
        let ocrResult = lilboo.detectKeywords(withdraw_word, false, result);

        for (let word of withdraw_word) {
            let pos = ocrResult[word]
            if (!pos) continue;
            switch (word) {
                case "我已阅读并同意":
                    lilboo.click(pos.bounds.left + 10, (pos.bounds.top + pos.bounds.bottom) / 2);
                    break;
                case "每日可提现一次":
                    lilboo.click(pos.bounds.left + 10, (pos.bounds.top + pos.bounds.bottom) / 2);
                    return;
                case "微信登录":
                default:
                    lilboo.click(pos.x, pos.y);
                    break;
            }
        }
        sleep(2000);
    }
}
// 登录
function login() {
    lilboo.log("开始执行登录流程...");

    const startTime = Date.now();
    const duration = 3 * 60 * 1000; // 登录超时时间
    while (Date.now() - startTime < duration) {
        let ocrDate = lilboo.getOcr();
        let len = CONFIG.MINE_PAGE_WORD.filter(w => ocrDate.some(r => r.text.includes(w))).length;
        let isLogin = ocrDate.some(res => res.text.includes("登录"));
        if (len > 6 && !isLogin) {
            lilboo.log(`已登录`)
            first_run = false;
            return true;
        }
        if (len > 4 && isLogin) {
            toast(`请手动登录后再执行该脚本`)
            lilboo.stop(`请手动登录后再执行该脚本`)
        }

        let result = lilboo.detectKeywords(CONFIG.LOGIN_WORD, true, ocrDate);
        let isClicked = false;
        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = result[word];
            if (!pos) continue;
            lilboo.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            lilboo.click(pos.x, pos.y);
            if (word == "我的") break;
            isClicked = true;
        }

        if (isClicked) continue;
        lilboo.handlePopups(ocrDate);
        Math.random() > 0.8 && lilboo.back(2000);
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
    lilboo.stop(`登录超时，退出脚本`);
}

function ensureInMoneyPage() {
    let count = 0;
    const retry_count = 8;
    while (count++ < retry_count) {
        sleep(1000)
        let result = lilboo.getOcr();
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        lilboo.log(`检测到${len}个赚钱页面相关按钮`);

        if (len >= 8 && result.some(r => r.text.includes("现金余额"))) return result;

        lilboo.handlePopups(result);

        let money_button = lilboo.ocrWord("福利", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
        if (len >= 7 && money_button) {
            lilboo.doubleClick(money_button.x, money_button.y);
            continue;
        }

        if (len >= 4 && money_button) {
            lilboo.click(money_button.x, money_button.y);
            continue;
        }

        lilboo.back();
        lilboo.launchPackage(APP_PACKAGE_NAME);
    }
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    lilboo.clearAll(`未成功进入任务页面，重新进入${APP_LABEL}`);
    sleep(2000);
    lilboo.launchPackage(APP_PACKAGE_NAME);
    return false;
}

function execute_tasks(result) {
    let isExecuted = false;
    tasks:
    for (let task of TASKS) {
        let button = lilboo.taskInfomation(task.name, task.btnWord, 50, result);
        if (!task.enabled) continue;
        if (!button) continue;
        if (task.cooldown > 0 && Date.now() - task.lastExecutedTime < task.cooldown) {
            lilboo.log(`${task.name}冷却中，等待${Math.floor((task.cooldown - (Date.now() - task.lastExecutedTime)) / (1000 * 60))}分${Math.floor(((task.cooldown - (Date.now() - task.lastExecutedTime)) % (1000 * 60)) / 1000)}秒后执行`);
            continue;
        }
        if (Date.now() - task.lastExecutedTime > task.cooldown) {
            lilboo.log(`冷却结束，执行任务：${task.name}`);
            isExecuted = true;
            lilboo.click(button.x, button.y);

            switch (task.name) {

                case "开宝箱":
                case "待领取":
                case "领取":
                case "去领取":
                    lilboo.handlePopups();
                    break;

                case "签到":
                    lilboo.ocrClick("立即签到", false) && lilboo.handlePopups();
                    break;

                case "看小视频领金币":
                    lilboo.adHandle();
                    break;

                case "逛街领金币":
                    let endTime = Date.now() + 50 * 1000;
                    while (Date.now() < endTime) {
                        Math.random() >= 0.8 ? lilboo.swipe("up") : lilboo.swipe("down");
                        sleep(random(2000, 4000));
                    }
                    lilboo.back();
                    lilboo.handlePopups();
                    break;

            }
            task.lastExecutedTime = Date.now();
            break tasks;
        }
    }
    return isExecuted;
}

// 检查退出条件
function checkExitConditions() {
    function setRuntimes() {
        let runtimes = storage.get("runtimes", {});
        runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
        storage.put("runtimes", runtimes);
    }

    if (lilboo.isClose()) {
        setRuntimes()
        lilboo.log(`配置更新，退出脚本`);
        return true
    }

    if (!lilboo.isRoot && !lilboo.Hid.deviceState()) {
        while (true) {
            if (confirm("检测到HID失效,确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
                lilboo.log("用户取消HID连接，退出脚本");
                setRuntimes();
                return true;
            }
            lilboo.Hid = new Lilboo.tools.Hid();
            if (lilboo.Hid.deviceState()) {
                lilboo.log("HID重连成功");
                return false;
            }
            lilboo.log("重连失败");
        }
    }

    if (Date.now() - START_TIME > DURATION_TIME) {
        withdraw_deposit();
        setRuntimes()
        lilboo.log(`脚本运行${duration}分钟，退出`);
        return true
    }
    return false
}

function runAllTasks() {
    lilboo.clearAll(`开始执行${APP_LABEL}`);
    runTask:
    while (true) {
        try {
            if (checkExitConditions()) return;
            if (first_run) login();
            if (lilboo.isRoot) root.installApkFile(APP_PACKAGE_NAME);

            for (let i = 0; i < 4; i++) {
                let result = i === 0 ? ensureInMoneyPage() : lilboo.getOcr();
                if (!result) continue runTask;

                if (execute_tasks(result)) continue runTask;
                if (i === 4) break;

                lilboo.popupHandleCount(!lilboo.handlePopups(result));
                lilboo.log(`没有任务执行，上滑寻找任务`);
                lilboo.swipe("up")
            }

            // 如果没有任务执行,切换到首页看视频
            lilboo.log("没有任务执行,切换到首页看5分钟视频");
            let home_button = lilboo.ocrWord("首页", true, [0, ~~(device.height * 0.9), device.width, ~~(device.height * 0.1)]);
            if (!home_button) continue;

            lilboo.click(home_button.x, home_button.y, 1000);
            lilboo.handlePopups();

            let endTime = Date.now() + 1000 * 60 * 5; // 5分钟
            while (Date.now() < endTime) {
                if (checkExitConditions()) break;
                lilboo.log("上滑看视频...");
                lilboo.popupHandleCount(!lilboo.handlePopups());
                lilboo.swipe("up");
                sleep(random(30000, 60000));
            }
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            throw error;
        }
    }
}
function main() {
    runAllTasks();
}
module.exports = main;