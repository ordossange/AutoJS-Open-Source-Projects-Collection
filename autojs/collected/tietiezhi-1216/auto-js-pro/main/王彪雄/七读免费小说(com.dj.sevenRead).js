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
            "dailyWithdraw", "clickGetGold", "newUserRead", "firstMeetGift", "eatAndEarn", "loginGift", "shopAndEarn", "dailyCheckin", "addToBookshelf", "openTreasureBox", "joinActivity", "readAndEarn"
        ],
        "options": [
            { "label": "每日提现", "value": "dailyWithdraw" },
            { "label": "点击领金币", "value": "clickGetGold" },
            { "label": "新人阅读福利", "value": "newUserRead" },
            { "label": "新人1元见面礼", "value": "firstMeetGift" },
            { "label": "吃饭赚钱", "value": "eatAndEarn" },
            { "label": "新人限时登录礼", "value": "loginGift" },
            { "label": "逛商城赚金币", "value": "shopAndEarn" },
            { "label": "每日签到", "value": "dailyCheckin" },
            { "label": "首次加入书架", "value": "addToBookshelf" },
            { "label": "开宝箱得金币", "value": "openTreasureBox" },
            { "label": "参与活动赚金币", "value": "joinActivity" },
            { "label": "阅读赚海量金币", "value": "readAndEarn" }
        ]
    }
]
// @configuration_end
var { WangYouPro } = require("../modules/dev/wbxPro");
var { utils, storage, root } = WangYouPro.tools;
/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "七读免费小说"; // 脚本名称
const APP_LABEL = "七读免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.dj.sevenRead"; // 执行的app包名
let wangyou = new WangYouPro({
    PACKAGE_NAME: APP_PACKAGE_NAME,
    PASSWORD: installPassword || "a12345678",
})
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || wangyou.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
const enabledTasks = config.tasks;
const TASKS = [
    {
        id: "dailyWithdraw",
        name: "每日提现",
        btn_word: "去提现",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "clickGetGold",
        name: /^点击领\d+金币$/,
        btn_word: /^点击领\d+金币$/,
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
    {
        id: "newUserRead",
        name: "新人阅读福利",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
    {
        id: "firstMeetGift",
        name: "新人1元见面礼",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "eatAndEarn",
        name: "吃饭赚钱",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "loginGift",
        name: "新人限时登录礼",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "shopAndEarn",
        name: "逛商城赚金币",
        btn_word: "去逛逛",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
    {
        id: "dailyCheckin",
        name: "每日签到",
        btn_word: "签到",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
    {
        id: "addToBookshelf",
        name: "首次加入书架",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "openTreasureBox",
        name: "开宝箱得金币",
        btn_word: "开宝箱得金币",
        enabled: true,
        cooldown: 1000 * 60 * 6,
        lastExecutedTime: 0,
    },
    {
        id: "joinActivity",
        name: "参与活动赚金币",
        btn_word: "参与活动赚金币",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "readAndEarn",
        name: "阅读赚海量金币",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
];

TASKS.forEach(task => {
    task.enabled = !enabledTasks || enabledTasks.length === 0
        ? true
        : enabledTasks.includes(task.id);
});

const CONFIG = {

    MONEY_PAGE_WORD: [
        "书城",
        "福利",
        "书架",
        "我的",
        "分类",
        "福利中心",
        "福利商城",
        "日常福利",
        "阅读赚海量金币",
        "看剧赚金币",
        "听书赚海量金币",
        "看视频赚金币",
        "吃饭赚钱",
        "逛街赚金币",
        "逛商城赚金币",
        "首次加入书架",
        "每日签到",

    ],


    LOGIN_WORD: [

        { word: "始终允许", isEquals: false },
        { word: "微信登录", isEquals: false },
        { word: "同意并继续", isEquals: true },
        { word: "同意并登录", isEquals: true },
        { word: "同意", isEquals: true },
        { word: "知道了", isEquals: true },
        { word: "点击登录", isEquals: true },
        { word: "我的", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "随便看看", isEquals: true },
        { word: "一键登录", isEquals: false },
        { word: "允许", isEquals: true },
        { word: "立即登录", isEquals: true },
        { word: "登录/注册", isEquals: true },

    ],
};

//第一次运行
var firstRun = true;
var isClicked = true;
const login = () => {
    wangyou.log("开始执行登录流程..."); // 日志：开始登录
    sleep(5000); // 等待5秒，确保界面加载
    const startTime = Date.now();
    let duration = 3 * 60 * 1000; // 登录超时时间，3分钟
    while (Date.now() - startTime < duration) { // 在超时时间内循环尝试登录
        let Result = wangyou.getOcr(); // 获取当前屏幕OCR识别结果
        const login_words = ["个人主页"]
        let Result1 = wangyou.getOcr([0, 0, device.width, device.height * 0.1]); // 获取当前屏幕OCR识别结果
        if (
            Result.find(res => res.text.includes("左滑开始阅读")) ||
            (
                Result1.find(res => res.text.includes("听书")) &&
                Result1.find(res => res.text.includes("币"))
            )
        ) {
            wangyou.back(1000);
            sleep(2000);
            wangyou.ocrClick("加入书架", true);
            continue;
        }
        let len = login_words.filter(word => Result.some(res => res.text.includes(word))).length
        if (len >= 1) {
            wangyou.log(`已登录`);
            firstRun = false; // 标记已完成首次登录
            return true;
        }
        // 检测登录相关按钮或提示词
        let loginResult = wangyou.detectKeywords(CONFIG.LOGIN_WORD, false, Result);
        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = loginResult[word];
            if (!pos) continue; // 没有检测到该关键词则跳过
            wangyou.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            wangyou.click(pos.x, pos.y); // 自动点击检测到的登录按钮
            if (pos.text !== "我的" && pos.text !== "未登录") {
                isClicked = false;
            }
            sleep(1000); // 等待1秒，防止操作过快
            if (word == "同意并登录") {
                sleep(300)

                if (wangyou.ocrClick("你还没有安装微信", false)) {
                    wangyou.stop(`没有微信，退出脚本`);
                }
            }
        }
        if (isClicked) {
            wangyou.log("处理弹框")
            wangyou.handlePopups()
            sleep(2000);
        }
        isClicked = true;
    }
    wangyou.stop(`登录超时，退出脚本`);
}
function ensureInMoneyPage() {
    for (let i = 0; i < 8; i++) {
        let result = wangyou.getOcr();
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        wangyou.log(`检测到${len}个赚钱页面相关按钮`);
        wangyou.yoloClickOne(null, ["X"])
        // 在福利页面但不是在页面顶部
        let details = wangyou.ocrWord("活动规则", false, null, result);
        if (len >= 6 && details) {
            for (let i = 0; i < 10; i++) {
                if (wangyou.ocrWord("金币每天凌晨自动兑换成现金", false, [0, 0, device.width, device.height * 0.4])) {
                    wangyou.log("已到顶部")
                    break;
                }
                sleep(300)
                wangyou.swipe("down", 10, 200, 1)
            }

            continue;
        }
        // 检查是否已在福利页面
        if (len >= 6 && wangyou.ocrWord("福利中心", false, [0, 0, device.width, device.height * 0.4], result)) {
            wangyou.log("已进入赚钱页面");
            sleep(3000)
            return result;
        }

        //不在福利页面回到福利页面
        let makeMoney = wangyou.ocrWord("福利", true, [0, device.height * 0.8, device.width, device.height * 0.2], result);
        if (len >= 5 && makeMoney) {
            wangyou.log("返回赚钱页面");
            wangyou.click(makeMoney.bounds.centerX(), makeMoney.bounds.centerY());
            continue;
        }
        // 其他情况
        wangyou.handlePopups(result);
        wangyou.back();
        wangyou.launchPackage(APP_PACKAGE_NAME);
        sleep(8000);
    }
    // 多次尝试失败后的处理
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    wangyou.clearAll(`多次未进入任务页面，重新进入${APP_LABEL}`);
    sleep(2000);
    wangyou.launchPackage(APP_PACKAGE_NAME);
    sleep(8000);
    return false;
}

const executeTasks = (result) => {
    for (let task of TASKS) {
        if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;
        let button = wangyou.task_information(task.name, task.btn_word, Math.floor(device.height * 0.05), result);
        if (!button) continue;
        wangyou.log(`执行任务：${typeof task.name === "string" ? task.name : button.text}`);
        task.lastExecutedTime = Date.now();
        wangyou.click(button.x, button.y);
        // 根据任务类型执行逻辑
        switch (task.name) {
            case "开宝箱得金币":
                if (wangyou.ocrClick("看视频最高领", false)) {
                    wangyou.adHandle();
                }
                wangyou.handlePopups();
                return true
            case "逛商城赚金币":
                sleep(2000)
                wangyou.handlePopups();
                let endTime = Date.now() + 65 * 1000;
                while (Date.now() < endTime) {
                    sleep(random(3000, 5000));
                    Math.random() > 0.8 ? wangyou.swipe("down") : wangyou.swipe("up");
                }
                wangyou.back(1000)
                sleep(2000)
                wangyou.ocrClick("福利", true, [0, device.height * 0.8, device.width, device.height * 0.2]);
                return true
            case "新人1元见面礼":
                return true;
            case "吃饭赚钱":
                return true;
            case "新人阅读福利":
                return true;
            case "首次加入书架":
                return true;
            case "阅读赚海量金币":
                return true;
            case "每日签到":
                wangyou.ocrClick("签到", true)
                sleep(1000);
                wangyou.handlePopups();
                return true;
            case "新人限时登录礼":
                return true;
            case "参与活动赚金币":
                sleep(2000);
                let count = 0;
                while (wangyou.ocrClick("看视频赚金币", true) && count < 4) {
                    count++;
                    wangyou.adHandle();
                    sleep(1000);
                    if (wangyou.ocrClick("反馈", true)) {
                        sleep(2000);
                        wangyou.back();
                    }
                    wangyou.handlePopups();

                }
                wangyou.back();
                return true;
            default:
                wangyou.log(`任务 ${task.name} 没有匹配的执行逻辑`);
                break;
        }
    }
    return false;
};
// 检查退出条件
function checkExitConditions() {
    function setRuntimes() {
        let runtimes = storage.get("runtimes", {});
        runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
        storage.put("runtimes", runtimes);
    }

    if (wangyou.isClose()) {
        setRuntimes()
        wangyou.log(`配置更新，退出脚本`);
        return true
    }
    if (!wangyou.isRoot && !wangyou.Hid.deviceState()) {
        while (true) {
            if (confirm("检测到HID失效,确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
                wangyou.log("用户取消，退出脚本");
                setRuntimes();
                return true;
            }
            wangyou.Hid = new WangYouPro.tools.Hid();
            if (wangyou.Hid.deviceState()) {
                wangyou.log("重连成功");
                return false;
            }
            wangyou.log("重连失败");
        }
    }
    if (Date.now() - START_TIME > DURATION_TIME) {
        setRuntimes()
        // withdraw();
        wangyou.log(`脚本运行${duration}分钟，退出`);
        return true
    }
    return false
}
let READ_DURATION = 5 * 60 * 1000; // 5分钟
const readBook = () => {
    let xiaoshuo = false;
    wangyou.log(`开始看小说`);
    for (let i = 0; i < 7; i++) {
        wangyou.log(`第 ${i + 1} 次查找`);
        let ocr = wangyou.getOcr();
        let word = wangyou.ocrWord("猜你喜欢", true, null, ocr);
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => ocr.some(r => r.text.includes(w))).length;
        if (len < 4) {
            wangyou.back(1000);
            sleep(1000)
            wangyou.handlePopups();
            wangyou.launchPackage(APP_PACKAGE_NAME);
        };
        if (!word) {
            wangyou.log("不在书城,寻找书城")
            wangyou.ocrClick("书城", true, [0, device.height * 0.8, device.width, device.height * 0.2], ocr)
            wangyou.ocrClick("书城", true, [0, device.height * 0.8, device.width, device.height * 0.2], ocr)
            continue;
        }
        wangyou.log("已在书城");
        wangyou.click(word.bounds.centerX(), word.bounds.centerY() + device.height * 0.05)
        if (word) {
            xiaoshuo = true;
            wangyou.log("找到小说");
            break;
        }

    }
    if (!xiaoshuo) {
        wangyou.log("没有找到小说");
        return false;
    }
    sleep(2000);
    wangyou.ocrClick("开始阅读", true)
    wangyou.handlePopups();
    let ocr = wangyou.getOcr();
    let count = 0;
    //判断是不是在看小说

    let chapterRegex = /第[一二三四五六七八九十百千0-9]+章/;
    let word = ocr.find(res => chapterRegex.test(res.text));
    let words = ["在读人数", "点评", "侵权必究"]
    let w = ocr.filter(res => words.some(word => res.text.includes(word)));

    if (word || w.length > 0) {
        clickAtRelativePosition(0.95, 0.45)
        sleep(2000);
        clickAtRelativePosition(0.95, 0.45)
        let startTime = Date.now();
        while (Date.now() - startTime < READ_DURATION) {
            if (checkExitConditions()) {
                wangyou.clearAll(`结束脚本`)
                break;
            }
            wangyou.launchPackage(APP_PACKAGE_NAME);
            sleep(2000);
            wangyou.yoloClickOne(null, ["X"])
            sleep(random(10000, 20000));
            count++; // 每10~20秒翻一次

            wangyou.log(`翻页${count}次`);
            if (wangyou.ocrWord("目录", true)) {
                wangyou.click(device.width * 0.9, device.height / 3)
            }
            wangyou.swipe("left", 5, 80, 0.9);
        }

        wangyou.log(`翻页结束`);
    } else {
        wangyou.log("没有找到小说结束任务");
    }
}

function clickAtRelativePosition(x1, y1) {
    const x = device.width * x1;
    const y = device.height * y1;
    wangyou.click(x + random(-30, 30), y + random(-30, 30), 10);
}
const runAllTasks = () => {
    wangyou.clearAll(`进入${APP_LABEL} 清理后台`);
    sleep(2000)
    wangyou.launchPackage(APP_PACKAGE_NAME);
    sleep(8000);
    while (true) {
        try {
            if (checkExitConditions()) return;
            if (firstRun) {
                login();
                firstRun = false;
            }
            if (wangyou.isRoot) {
                root.installApkFile(APP_PACKAGE_NAME);
            }
            let result = null;
            runTask:
            for (let i = 0; i < 6; i++) {
                result =  ensureInMoneyPage() ;
                if (!result) continue;
                if (executeTasks(result)) {
                    wangyou.handlePopups();
                    continue runTask;
                }
                wangyou.log("当前页面没有可执行任务，上滑寻找任务");
                wangyou.swipe("up", 12, 100, 0.4);
                while (wangyou.yoloClickOne(null, ["X"])) {
                    sleep(1000);
                }
                sleep(1000);
            }
            readBook()
            wangyou.log("当前没有可执行任务，回退观看主页");
            wangyou.back(1000);
            sleep(2000);
            if (wangyou.ocrClick("加入书架", true, [0, device.height * 0.85, device.width, device.height * 0.15])) {
                wangyou.log("加入书架成功")
            }
            wangyou.handlePopups();
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
};



function main() {
    wangyou.KEY_WORDS = wangyou.KEY_WORDS.filter(item => item.word !== "看视频最高");
    wangyou.KEY_WORDS = wangyou.KEY_WORDS.filter(item => item.word !== "看视频最高赚");
    runAllTasks();
    wangyou.clearAll(`结束脚本`)
}
const test = () => {
    if (root.isInApp(APP_PACKAGE_NAME)) {
        root.launchApp(APP_PACKAGE_NAME, 8);

    }
}

module.exports = main;
