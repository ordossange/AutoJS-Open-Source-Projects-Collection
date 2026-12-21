/* ********************************************************************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[{
    "label": "脚本持续时长",
    "type": "number",
    "key": "duration",
    "placeholder": "请输入脚本持续时长（单位：分钟）",
    "default": 60
}, {
    "label": "任务",
    "type": "checkbox",
    "key": "tasks",
    "default": [
        "dailyWithdraw",
        "clickGetGold",
        "newUserRead",
        "firstMeetGift",
        "eatAndEarn",
        "loginGift",
        "dailyCheckin",
        "addToBookshelf",
        "openTreasureBox",
        "readAndEarn",
        "qwe",
    ],
    "options": [
        {"label": "每日提现", "value": "dailyWithdraw"},
        {"label": "点击领金币", "value": "clickGetGold"},
        {"label": "新人阅读福利", "value": "newUserRead"},
        {"label": "新人1元见面礼", "value": "firstMeetGift"},
        {"label": "吃饭赚钱", "value": "eatAndEarn"},
        {"label": "新人限时登录礼", "value": "loginGift"},
        {"label": "每日签到", "value": "dailyCheckin"},
        {"label": "首次加入书架", "value": "addToBookshelf"},
        {"label": "开宝箱得金币", "value": "openTreasureBox"},
        {"label": "阅读赚海量金币", "value": "readAndEarn"},
        {"label": "看视频赚金币", "value": "qwe"}
    ]
}]
// @configuration_end
const {WangYou} = require("../modules/dev/wbxEx");
const {utils, storage, Hid, Yolo, root} = WangYou.tools;

/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "七读免费小说"; // 脚本名称
const APP_LABEL = "七读免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.dj.sevenRead"; // 执行的app包名
const CURRENT_SCRIPT = storage.get("ccurrentScript") || {};
const START_TIME = Date.now();
const config = storage.get("config", {});
const runtimes = storage.get("runtimes", {});
const duration = ~~((config.duration || 30) - (runtimes[CURRENT_SCRIPT.id] || 0) / 1000 / 60);
const DURATION_TIME = 1000 * 60 * duration;
const wangyou = new WangYou({
    APP_PACKAGE_NAME, DURATION_TIME, CURRENT_SCRIPT, START_TIME, duration
});


const popUp = {
    MainBulletFrame: [
        {
            word: "签到",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,
            count: 2
        },
        {
            word: "立即签到",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,
            count: 3
        },

        {
            word: "看视频最高领",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: false,
            count: 1000
        },
        {
            word: "開",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "以后在说",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,
            count: 1000
        },
        {
            word: "开心收下",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "取消",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        }
    ]
};


const TASKS = [
    {
        id: "dailyWithdraw",
        name: "每日提现",
        btn_word: "去提现",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2
    },
    {
        id: "qwe",
        name: "看视频赚金币",
        btn_word: "去观看",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
        count: 10
    },
    {
        id: "newUserRead",
        name: "新人阅读福利",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
        count: 10
    },
    {
        id: "firstMeetGift",
        name: "新人1元见面礼",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 10
    },
    {
        id: "eatAndEarn",
        name: "吃饭赚钱",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2
    },
    {
        id: "loginGift",
        name: "新人限时登录礼",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 2
    },
    {
        id: "dailyCheckin",
        name: "每日签到",
        btn_word: "签到",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
        count: 2
    },
    {
        id: "addToBookshelf",
        name: "首次加入书架",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 1
    },
    {
        id: "openTreasureBox",
        name: "开宝箱得金币",
        btn_word: "开宝箱得金币",
        enabled: true,
        cooldown: 1000 * 60 * 6,
        lastExecutedTime: 0,
        count: 5
    },
    {
        id: "readAndEarn",
        name: "阅读赚海量金币",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
        count: 10
    },
];
const enabledTasks = config.tasks;
TASKS.forEach(task => {
    task.enabled = !enabledTasks || enabledTasks.length === 0 ? true : enabledTasks.includes(task.id);
});


let matchCounts = {};
// 清空后台时间记录
let resetRuntimeData = 0;
let currentScreen; // 当前屏幕
let notLog = false;
let cycleIndex = 0;
//任务
const task = (ocr) => {
    for (let task of TASKS) {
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
    return false;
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
const isHomePage = (ocr, yolo) => {
    let result = wangyou.checkTextsInArea([{
        text: "书架",
        region: [0, device.height * 0.8, device.width, device.height]
    }, {text: "书城", region: [0, device.height * 0.8, device.width, device.height]}, {
        text: "我的",
        region: [0, device.height * 0.8, device.width, device.height]
    }], ocr, true)
    if (result.success) {
        wangyou.log("当前在主页面")
        return true;
    } else {
        wangyou.log("当前不在主页面")
        return false;
    }
}


// 定义一个函数BackWelfare，参数为ocr和yolo
const BackWelfare = (ocr, yolo) => {
    // 检查福利中心或福利商城是否在屏幕的顶部区域
    let wealresult = wangyou.checkTextsInArea([{
        text: "福利中心",
        region: [0, 0, device.width, device.height / 5]
    }, {
        text: "福利商城",
        region: [0, 0, device.width, device.height / 5]
    }], ocr, true);
    let navigation = wangyou.checkTextsInArea([{
        text: "书架",
        region: [0, device.height * 0.8, device.width, device.height]
    }, {
        text: "书城",
        region: [0, device.height * 0.8, device.width, device.height]
    }, {
        text: "我的",
        region: [0, device.height * 0.8, device.width, device.height]
    }], ocr, true);
    let bottomResult = wangyou.findWordInRegion("活动规则", ocr, 0, device.height * 0.4, device.width, device.height, false);
    if (navigation.success) {
        let target = navigation.region.find(item => item.text.includes("书城"));
        if (bottomResult) {
            wangyou.log("检测到任务底部，准备双击‘福利’")
            wangyou.doubleClick(device.width / 2, target.center[1]);
        } else if (wealresult.success) {
            wangyou.log("在任务页面")
            return true;
        } else {
            if (target && target.center) {
                wangyou.log(`点击任务页面按钮`);
                wangyou.click(device.width / 2, target.center[1]);
                sleep(500);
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
const adExactActivities = [//番茄畅听
    "com.xs.fm/com.ss.android.excitingvideo.ExcitingVideoActivity"
];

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
