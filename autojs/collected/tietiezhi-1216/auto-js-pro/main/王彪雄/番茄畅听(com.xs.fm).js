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
            "reserveGold", "signIn", "signIn7days", "newUserCash", "getGold", "openTreasureBox", "eatSubsidy", "continuousListenGold", "firstListenGold", "limitedTimeGold", "flipCardGold", "durationGold",
            "xinren", "kanshipin1"
        ],
        "options": [
            { "label": "预约领金币", "value": "reserveGold" },
            { "label": "签到", "value": "signIn" },
            { "label": "新人7天界面礼", "value": "signIn7days" },
            { "label": "新人现金红包", "value": "newUserCash" },
            { "label": "领金币", "value": "getGold" },
            { "label": "开宝箱得金币", "value": "openTreasureBox" },
            { "label": "吃饭补贴", "value": "eatSubsidy" },
            { "label": "连续听书福利", "value": "continuousListenGold" },
            { "label": "首次听书福利", "value": "firstListenGold" },
            { "label": "天降限时听歌福利", "value": "limitedTimeGold" },
            { "label": "翻卡赢金币", "value": "flipCardGold" },
            { "label": "时长赚金币", "value": "durationGold" },
            { "label": "新人礼加送1元", "value": "xinren" },
            { "label": "看视频赚金币", "value": "kanshipin1" }
        ]
    }
]
// @configuration_end
const { WangYou } = require("../modules/dev/wbxEx");
var { utils, storage, Hid, Yolo, root } = WangYou.tools;

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "番茄畅听"; // 脚本名称
const APP_LABEL = "番茄畅听"; // 执行的app名称
const APP_PACKAGE_NAME = "com.xs.fm"; // 执行的app包名
const CURRENT_SCRIPT = storage.get("currentScript") || {};
const START_TIME = Date.now();
const config = storage.get("config", {});
const runtimes = storage.get("runtimes", {});
const duration = ~~((config.duration || 60) - (runtimes[CURRENT_SCRIPT.id] || 0) / 1000 / 60);
const DURATION_TIME = 1000 * 60 * duration;
// 广告Activity全名（精确匹配）
const adExactActivities = [
    //番茄畅听
    "com.xs.fm/com.ss.android.excitingvideo.ExcitingVideoActivity"
];
var wangyou = new WangYou({
    APP_PACKAGE_NAME,
    DURATION_TIME,
    CURRENT_SCRIPT,
    START_TIME,
    duration,
    adExactActivities
});


var popUp = {
    MainBulletFrame: [
        {
            word: "以后再说",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,  // 精准匹配
            count: 1000
        },
        {
            word: "開",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,  // 精准匹配
            count: 1000
        },
        {
            word: "看视频最高再领",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },

        {
            word: "立即签到",
            region: [0, device.height * 0.5, device.width, device.height],
            enabled: true,
            count: 1
        },
        {
            word: "重新签到",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,  // 精准匹配
            count: 1
        },
        {
            word: "返回福利页",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,  // 精准匹配
            count: 10
        },
        {
            word: "领取今日现金",
            region: [0, device.height * 0.5, device.width, device.height],
            enabled: true,
            isExact: true, // 精准匹配
            count: 1
        },
        {
            word: "开心收下",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "看视频再得",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "视频翻",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "看视频立即领取",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true, // 精准匹配
            count: 1000
        },
        {
            word: "取消",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
    ]
};


const TASKS = [
    {
        id: "reserveGold",
        name: "预约领金币",
        btn_word: ["去预约", "去领取", "一键领取"],
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "signIn",
        name: "签到",
        btn_word: "立即签到",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "signIn7days",
        name: "新人7天界面礼",
        btn_word: "立即签到",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "newUserCash",
        name: "新人现金红包",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "getGold",
        name: /^领\d+金币$/,
        btn_word: /^领\d+金币$/,
        enabled: true,
        cooldown: 1000 * 60 * 6,
        lastExecutedTime: 0,
        count: 5,
    },
    {
        id: "xinren",
        name: "新人礼加送",
        btn_word: ["立即领取", "翻倍领取"],
        enabled: true,
        cooldown: 1000 * 60 * 6,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "eatSubsidy",
        name: "吃饭补贴",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "continuousListenGold",
        name: "连续听书福利",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 0,
        lastExecutedTime: 0,
        count: 5,
    },
    {
        id: "firstListenGold",
        name: "首次听书福利",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "limitedTimeGold",
        name: "天降限时听歌福利",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 5,
    },
    {
        id: "flipCardGold",
        name: "翻卡赢金币",
        btn_word: "立即翻卡",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 5,
    },
    {
        id: "durationGold",
        name: "时长赚金币",
        btn_word: ["立即领取", "翻倍领取"],
        enabled: true,
        cooldown: 0,
        lastExecutedTime: 0,
        count: 10,
    },
    {
        id: "kanshipin1",
        name: "看视频赚金币",
        btn_word: "立即观看",
        enabled: true,
        cooldown: 1000 * 60 * 1,
        lastExecutedTime: 0,
        count: 5,
    },
];
const enabledTasks = config.tasks;
// 如果 config.tasks 为空或未定义，则保留默认 true；否则按 id 判断是否启用
TASKS.forEach(task => {
    task.enabled = !enabledTasks || enabledTasks.length === 0
        ? true
        : enabledTasks.includes(task.id);
});


var matchCounts = {};
// 清空后台时间记录
var resetRuntimeData = 0;
var currentScreen; // 当前屏幕
var notLog = false;
var cycleIndex = 0;
//任务
const task = (ocr) => {
    for (let task of TASKS) {
        if (DURATION_TIME - (Date.now() - START_TIME) <= 10 * 60 * 1000 && task.name == "看视频赚金币") continue;
        if (DURATION_TIME - (Date.now() - START_TIME) <= 10 * 60 * 1000 && task.name == "翻卡赢金币") continue;
        if (DURATION_TIME - (Date.now() - START_TIME) <= 10 * 60 * 1000 && task.name == /^领\d+金币$/) continue;
        if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;
        if (task.count <= 0) continue;
        let button = wangyou.taskInformation(task.name, task.btn_word, Math.floor(device.height * 0.1), ocr);
        if (!button) continue;
        wangyou.log(`执行任务：${task.name}`);
        task.lastExecutedTime = Date.now();
        task.count = task.count - 1;
        wangyou.click(button.x, button.y);
        return true;
    }
}


const homePage = (ocr, yolo) => {

    if (isHomePage(ocr, yolo)) {
        if (MainBulletFrame(ocr, yolo)) {
            wangyou.log("处理成功弹框");
            return false;
        } else if (yolo) {
            wangyou.log("点击X和<");
            wangyou.click(yolo.x, yolo.y);
            return false;
        } else if (ListenMusic(ocr, yolo)) {
            return false;
        } else if (login(ocr, yolo)) {
            return false;
        } else if (BackWelfare(ocr, yolo)) {
            if (!task(ocr)) {
                wangyou.log(`下滑`)
                wangyou.swipe("up", 12, 100, 0.4);
            } else {
                sleep(3000);
            }
            return true;
        }
    } else {
        if (makeAppointment(ocr, yolo)) {
            return false;
        } else if (MealSubsidy(ocr, yolo)) {
            return false;

        } else {
            if (yolo) {
                wangyou.log("点击X和<");
                wangyou.click(yolo.x, yolo.y);
                return false;
            } else {
                wangyou.log(`返回`)
                wangyou.back();
                return false;
            }
        }
    }
}


//是否登录
const login = (ocr) => {
    let result = wangyou.findWordInRegion("登录查看余额", ocr, 0, 0, device.width, device.height);
    if (result) {
        notLog = true;
        wangyou.log(`没有登录`);
        return true
    }
    return false
}
// 预约
const makeAppointment = (ocr, yolo) => {
    let tin = wangyou.findWordInRegion("天天预约领金币", ocr, 0, 0, device.width, device.height * 0.3, true);
    if (!tin) {
        return false;
    }
    wangyou.log(`找到天天预约领金币`)
    const words = [
        { word: "立即预约领取", isEquals: true },
        { word: "立即预约", isEquals: true },
        { word: "预约领金币", isEquals: true },
        { word: "一键领取", isEquals: true },
        { word: "看视频", isEquals: false },
        { word: "继续预约", isEquals: true },
        { word: "看视频最高", isEquals: false },
    ];

    let result = wangyou.detectKeywords(words, false, ocr);

    for (let { word } of words) {
        let item = result[word];
        if (!item) {
            console.log("未匹配到关键词:", word);
            continue;
        }
        wangyou.log(`匹配到关键词: ${word}`);
        console.log("坐标:", item.x, item.y);
        console.log("区域:", item.bounds);
        wangyou.click(item.x, item.y);
        return true;
    }
    return false;
};
// 定义 keywords 数组在函数外部
let words = [
    { word: "看视频补领一次补贴", isEquals: false },
    { word: "看视频最高", isEquals: false },
    { word: "领早餐补贴", isEquals: false },
    { word: "领午餐补贴", isEquals: false },
    { word: "领晚餐补贴", isEquals: false },
];

// 吃饭补贴
const MealSubsidy = (ocr, yolo) => {
    let w = wangyou.findWordInRegion("已按时吃饭", ocr, 0, 0, device.width, device.height, false);
    if (!w) {
        return false;
    }
    wangyou.log(`找到已按时吃饭`);

    let result = wangyou.detectKeywords(words, false, ocr);

    // 遍历关键词
    for (let { word } of words) {
        let item = result[word];
        if (!item) {
            // 如果没找到对应的补贴，继续下一个
            continue;
        }

        wangyou.log(`匹配到关键词: ${word}`);
        console.log("坐标:", item.x, item.y);
        console.log("区域:", item.bounds);

        // 点击对应的补贴
        wangyou.click(item.x, item.y);

        // 如果是指定的补贴（早餐、午餐、晚餐），则移除它
        if (["领早餐补贴", "领午餐补贴", "领晚餐补贴"].includes(word)) {
            words = words.filter(item => item.word !== word); // 只移除已领取的补贴
        }

        return true; // 只执行一次
    }

    return false; // 如果都没有找到匹配的补贴
};

const isHomePage = (ocr, yolo) => {
    let result = wangyou.checkTextsInArea([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height] }
        , { text: "听歌", region: [0, device.height * 0.8, device.width, device.height] }
        , { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }
    ], ocr, true)
    if (result.success) {
        wangyou.log("当前在主页面")
        return true;
    } else {
        wangyou.log("当前不在主页面")
        return false;
    }
}
var list = false;
//听歌
const ListenMusic = (ocr, yolo) => {
    if (list) return false;
    let navigation = wangyou.checkTextsInArea([{
        text: "首页",
        region: [0, device.height * 0.8, device.width, device.height]
    }
        , { text: "听歌", region: [0, device.height * 0.8, device.width, device.height] }
        , { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }
    ], ocr, true);
    let target = navigation.region.find(item => item.text.includes("听歌"));
    if (target && target.center) {
        wangyou.log(`点击听歌`);
        wangyou.click(target.center[0], target.center[1]);
        list = true;
        return true;
    }
    return false;
}

// 定义一个函数BackWelfare，参数为ocr和yolo
const BackWelfare = (ocr, yolo) => {
    let word = ["去提现", "金币首页", "现金收益"];
    let result = ocr.some(item => word.some(key => item.text.includes(key)));
    let navigation = wangyou.checkTextsInArea([{
        text: "首页",
        region: [0, device.height * 0.8, device.width, device.height]
    }
        , { text: "听歌", region: [0, device.height * 0.8, device.width, device.height] }
        , { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }
    ], ocr, true);
    let bottomResult = wangyou.findWordInRegion("活动规则", ocr, 0, device.height * 0.4, device.width, device.height, false);
    if (navigation.success) {
        let target = navigation.region.find(item => item.text.includes("首页"));
        if (bottomResult) {
            wangyou.log("检测到任务底部，准备双击‘福利’")
            wangyou.doubleClick(device.width / 2, target.center[1]);
            wangyou.log(`等待3分钟`)
            sleep(3 * 1000 * 60);

        } else if (result) {
            wangyou.log("在任务页面")
            return true;
        } else {
            if (target && target.center) {
                wangyou.log(`点击任务页面按钮`);
                wangyou.click(device.width / 2, target.center[1]);
            }
        }
    }
    return false;
}
//主弹窗
const MainBulletFrame = (ocr, yolo) => {
    let results = wangyou.detectWordsWithRegion(popUp.MainBulletFrame, ocr, matchCounts);
    if (results.every(r => r === null)) {
        return false;
    }
    for (let res of results) {
        if (res) {
            wangyou.log(`点击弹窗: ${res.word}`);
            wangyou.click(res.x, res.y);
            return true;
        }
    }

    return false;

}

const main = () => {
    wangyou.log(`【${APP_LABEL}】开始执行`);
    root.switchFullScreen(true)
    sleep(2000);
    wangyou.launchPackage(2000);
    sleep(500);
    wangyou.弹出打开权限()
    resetRuntimeData = 1800 * 1000 + Date.now();
    while (true) {

        for (cycleIndex = 0; cycleIndex <= 10; cycleIndex++) {

            if (resetRuntimeData < Date.now()) {
                wangyou.log("清空后台保证APP流畅度");
                wangyou.exitApp();
                sleep(2000);
                wangyou.launchPackage(2000);
                sleep(2000);
                resetRuntimeData = 1800 * 1000 + Date.now();
            }
            let 脚本运行条件 = wangyou.checkExitConditions();
            if (脚本运行条件 == "时间到") {
                wangyou.log("运行时间到,去提现");
                // 金币提现();
                wangyou.exitApp();
                sleep(2000);
                return;
            } else if (脚本运行条件 == "配置更新") {
                wangyou.exitApp();
                sleep(2000);

                return;
            } else if (notLog) {
                wangyou.exitApp();
                sleep(2000);
                return;
            }
            if (root.isInAdPage(null, adExactActivities)) {
                sleep(1000);
                wangyou.log("当前在广告界面,等待广告结束");
                wangyou.adHandle()
            }
            currentScreen = captureScreen()
            let yolo = wangyou.yolofindOne("2", ["X"], null, null, currentScreen);
            let ocr = wangyou.ppocr(null, currentScreen);
            if (root.isInApp(APP_PACKAGE_NAME)) {
                // 首页
                if (homePage(ocr, yolo)) {
                    cycleIndex = 0;
                }
            } else {
                wangyou.log("当前未在指定APP界面,打开APP")
                sleep(500)
                wangyou.launchPackage(6000)
            }
            sleep(500)
        }
        if (cycleIndex == 10) {
            wangyou.log("指定时间内未找到主界面退出重新进入")
            cycleIndex = 0;
            wangyou.exitApp();
            sleep(1000);
        }
    }


}
const test = () => {
    // let ocr = wangyou.ppocr();
    // console.log(ocr);
    // let word = ["去提现", "金币首页", "现金收益"];
    // let result = ocr.some(item => word.some(key => item.text.includes(key)));

    // console.log(result);
    root.AdPage()

}
module.exports = main;
