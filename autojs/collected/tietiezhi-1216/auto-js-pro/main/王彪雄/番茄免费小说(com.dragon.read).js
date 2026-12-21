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
            "reserveGold", "signInGold", "signIn7days", "continuous7days", "newUserGift12", "eatSubsidy", "clickGetGold", "kanshipin",
            "kanshipin1", "clickGetGold1"
        ],
        "options": [
            {"label": "预约领金币", "value": "reserveGold"},
            {"label": "签到领金币", "value": "signInGold"},
            {"label": "7天签到领现金", "value": "signIn7days"},
            {"label": "连续7天领大奖", "value": "continuous7days"},
            {"label": "新用户1元见面礼", "value": "newUserGift12"},
            {"label": "吃饭补贴", "value": "eatSubsidy"},
            {"label": "点击领金币", "value": "clickGetGold"},
            {"label": "看视频赚金币", "value": "kanshipin"},
            {"label": "新人限时见面礼", "value": "kanshipin1"},
            {"label": "开宝箱得金币", "value": "clickGetGold1"}


        ]
    }
]
// @configuration_end

var {utils, storage, Hid, Yolo, root} = require("../modules/tools");


/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "番茄免费小说"; // 脚本名称
const APP_LABEL = "番茄免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.dragon.read"; // 执行的app包名
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || 60); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;


var isRoot;
var ppOCR;
let 广告循环次数
var 清空后台时间 = 1;
var 广告循环结束 = 0;
var matchCounts = {};
let HID = new Hid()
let cycleIndex = 0;
let YOLO = new Yolo([
    {model: "2", useGPU: true, config: {prob: 0.3, nms: 0.45, size: 960}},
    {model: "trash", useGPU: true, config: {prob: 0.3, nms: 0.45, size: 680}, className: ["trash"]},
])

var popUp = {
    MainBulletFrame: [
        {
            word: "以后再说",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "開",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },
        {
            word: "预约最高领",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: false,  // 精准匹配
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
            word: "返回福利页",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,  // 精准匹配
            count: 10
        },
        {
            word: "重新签到",
            region: [0, 0, device.width, device.height],
            enabled: true,
            isExact: true,  // 精准匹配
            count: 1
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
            word: "取消",
            region: [0, 0, device.width, device.height],
            enabled: true,
            count: 1000
        },

    ]
};


var tasks = [
    {
        id: "reserveGold",
        name: "预约领金币",
        btn_word: ["去预约", "去领取", "一键领取"],
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24,
        lastExecutedTime: 0,
        count: 1,
    },
    {
        id: "signInGold",
        name: "签到领金币",
        btn_word: "去签到",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24,
        lastExecutedTime: 0,
        count: 1,
    },
    {
        id: "signIn7days",
        name: "7天签到领现金",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24,
        lastExecutedTime: 0,
        count: 1,
    },
    {
        id: "continuous7days",
        name: "连续7天领大奖",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24,
        lastExecutedTime: 0,
        count: 3,
    },
    {
        id: "newUserGift12",
        name: /新用户([\d.]+)元见面礼/,
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 24,
        lastExecutedTime: 0,
        count: 3,
    },
    {
        id: "eatSubsidy",
        name: "吃饭补贴",
        btn_word: "去领取",
        enabled: true,
        cooldown: 1000 * 60 * 60 * 6,
        lastExecutedTime: 0,
        count: 2,
    },
    {
        id: "clickGetGold",
        name: /\(?点击[领取]?\d+金币\)?/,
        btn_word: /\(?点击[领取]?\d+金币\)?/,
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
        count: 3,
    },
    {
        id: "clickGetGold1",
        name: "开宝箱得金币",
        btn_word: "开宝箱得金币",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
        count: 3,
    },
    {
        id: "kanshipin",
        name: "看视频赚金币",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 1,
        lastExecutedTime: 0,
        count: 10,
    },
    {
        id: "kanshipin1",
        name: "新人限时见面礼",
        btn_word: "立即领取",
        enabled: true,
        cooldown: 1000 * 60 * 1,
        lastExecutedTime: 0,
        count: 1,
    },

];
const enabledTasks = config.tasks;
// 如果 config.tasks 为空或未定义，则保留默认 true；否则按 id 判断是否启用
tasks.forEach(task => {
    task.enabled = !enabledTasks || enabledTasks.length === 0
        ? true
        : enabledTasks.includes(task.id);
});


// 广告Activity全名（精确匹配）
const adExactActivities = [
    // 番茄小说广告
    "com.dragon.read/com.ss.android.excitingvideo.ExcitingVideoActivity",
    "com.dragon.read/com.ss.android.ad.activity.AdWebActivity",
    "com.dragon.read/com.bytedance.sdk.openadsdk.activity.TTRewardVideoActivity",
    "com.dragon.read/com.bytedance.sdk.openadsdk.activity.TTFullScreenVideoActivity",
];
const appRun = () => {
    utils.log(`【${APP_LABEL}】开始执行`);
    if (root.isRooted) {
        isRoot = "已root"
        utils.log("已root")
    }
    root.switchFullScreen(true)
    sleep(1000)
    ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    sleep(2000)
    utils.launchPackage(APP_PACKAGE_NAME);
    sleep(500);
    弹出打开权限()
    清空后台时间 = 1800 * 1000 + Date.now();

    while (true) {
        for (cycleIndex = 0; cycleIndex <= 10; cycleIndex++) {
            if (清空后台时间 < Date.now()) {
                utils.log("清空后台保证APP流畅度");
                退出APP();
                sleep(2000);
                打开APP();
                sleep(2000);
                清空后台时间 = 1800 * 1000 + Date.now();
            }
            let 脚本运行条件 = checkExitConditions();
            if (脚本运行条件 == "时间到") {
                utils.log("运行时间到,去提现");
                // 金币提现();
                退出APP();
                sleep(2000);
                ppOCR.exit();
                return;
            } else if (脚本运行条件 == "配置更新") {
                退出APP();
                sleep(2000);
                ppOCR.exit();
                return;
            } else if (未登录 == 1) {
                退出APP();
                sleep(2000);
                ppOCR.exit();
                return;
            }
            if (root.isInAdPage(null, adExactActivities) && 广告循环结束 == 0) {
                sleep(1000);
                utils.log("当前在广告界面,等待广告结束");
                广告模块()
            }

            let yolo = yolofindOne("2", ["X"]);
            let ocr = fetchOCRData();
            if (root.isInApp(APP_PACKAGE_NAME)) {
                if (weal(ocr, yolo)) {
                    cycleIndex = 0;
                }
            } else {
                utils.log("当前未在指定APP界面,打开APP")
                sleep(500)
                打开APP()
                sleep(5000)
            }
            sleep(500)

        }
        if (cycleIndex == 10) {
            utils.log("指定时间内未找到主界面退出重新进入")
            cycleIndex = 0;
            退出APP();
            sleep(1000);
        }
    }


}
let voicedate = Date.now() - 10 * 60 * 1000;

//是否登录
const login = (ocr) => {
    let l = findWordInRegion("一键登录", ocr, 0, 0, device.width, device.height);
    let q = findWordInRegion("已阅读同意番茄免费小说", ocr, 0, 0, device.width, device.height);
    if (l || q) {
        未登录 = 1;
        utils.log(`没有登录`);
        return true
    }
    return false
}
//听书
const VoiceBook = (ocr, yolo) => {
    let voice = findWordInRegion("听书", ocr, 0, 0, device.width, device.height * 0.2, false);
    let list = findWordInRegion("人在听", ocr, 0, 0, device.width, device.height, false);
    let lists = findWordInRegion("人气有声", ocr, 0, 0, device.width, device.height, false);
    let result = checkTextsInArea([
        {text: "书城", region: [0, device.height * 0.8, device.width, device.height]},
        {text: "短剧", region: [0, device.height * 0.8, device.width, device.height]},
        {text: "书架", region: [0, device.height * 0.8, device.width, device.height]},
    ], ocr, true);
    if (result.success) {
        if (yolo) {
            swipeFromStart(yolo.x, yolo.y, 'left', 300, 5);
            voicedate = Date.now();
            return true
        }
        if (list) {
            utils.log("点击人在听")
            click(list.x, list.y)
            return true
        } else if (voice) {
            utils.log("点击听书")
            click(voice.x, voice.y)
            return true
        } else {
            utils.log("点击书城")
            let target = result.region.find(item => item.text.includes("书城"));
            click(target.center[0], target.center[1])
            return true
        }
    } else {
        Back()
    }
    return false

}
//任务
const task = (ocr) => {
    for (let task of tasks) {
        if (DURATION_TIME - (Date.now() - START_TIME) <= 10 * 60 * 1000 && task.name == "看视频赚金币") continue;
        if (DURATION_TIME - (Date.now() - START_TIME) <= 10 * 60 * 1000 && task.name == /\(?点击[领取]?\d+金币\)?/) continue;
        if (DURATION_TIME - (Date.now() - START_TIME) <= 10 * 60 * 1000 && task.name == "开宝箱得金币") continue;
        if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;
        if (task.count <= 0) continue;
        let button = taskInformation(task.name, task.btn_word, Math.floor(device.height * 0.1), ocr);
        if (!button) continue;
        utils.log(`执行任务：${task.name}`);
        task.lastExecutedTime = Date.now();
        task.count = task.count - 1;
        click(button.x, button.y);
        return true;
    }
}


//做任务页面
const weal = (ocr, yolo) => {
    广告循环结束 = 0;
    if (isWelfare(ocr)) {
        if (MainPopUp(ocr, yolo)) {
            return false;
        } else if (Date.now() - voicedate > 10 * 60 * 1000) {
            VoiceBook(ocr, yolo)
            return false;
        } else if (timeTask(ocr, yolo)) {
            return false;
        } else if (yolo) {
            utils.log("点击X和<");
            click(yolo.x, yolo.y);
            return false;
        } else if (BackWelfare(ocr, yolo)) {
            if (!task(ocr)) {
                utils.log(`下滑`)
                swipe("up", 12, 100, 0.4);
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
        } else if (login(ocr, yolo)) {
            return false;
        } else if (notJoin(ocr, yolo)) {
            return false;
        } else if (continueWatch(ocr, yolo)) {
            return false;
        } else if (getReward(ocr, yolo)) {
            return false;
        } else {
            if (yolo) {
                utils.log("点击X和<");
                click(yolo.x, yolo.y);
                return false;
            } else {
                点击返回键();
                return false;
            }
        }

    }
}

//继续观看
const continueWatch = (ocr, yolo) => {
    let tin = findWordInRegion("继续观看", ocr, 0, device.height * 0.5, device.width, device.height, true);
    if (tin) {
        utils.log("点击继续观看");
        click(tin.x, tin.y);
        sleep(15000);
        return true;
    }
    return false;
}
const getReward = (ocr, yolo) => {
    // 查找 "领取奖励" 和 "坚持退出"
    var 领取奖励 = findWordInRegion("领取奖励", ocr, 0, device.height * 0.5, device.width, device.height * 0.9);
    var 坚持退出 = findWordInRegion("坚持退出", ocr, 0, device.height * 0.5, device.width, device.height * 0.9);

    // 查找符合 "最高...金币" 的文本
    var 金币 = findWordInRegion(/\d+/, ocr, 0, device.height * 0.4, device.width, device.height * 0.6);

    // 如果找到了金币，并且金币.text 是有效数字
    const 金币数量 = 金币 && !isNaN(金币.text) ? parseInt(金币.text) : 0;

    // 日志输出金币数
    utils.log(`检测到金币数量: ${金币数量}`);

    // 判断是否满足条件（金币大于1000）
    if (领取奖励 && 金币数量 > 1000) {
        utils.log(`金币:${金币数量}，即将领取奖励`);
        click(领取奖励.x, 领取奖励.y);  // 点击领取奖励按钮
        sleep(500);
        utils.log("领取奖励成功");
        return true;
    } else if (坚持退出 && 领取奖励) {
        // 如果没找到领取奖励，或者金币数不大于1000，点击坚持退出按钮
        utils.log("未满足金币条件，点击坚持退出");
        click(坚持退出.x, 坚持退出.y);
        sleep(500);
        return true;
    }

    // 如果都不满足条件，返回 false
    return false;
}


// 预约
const makeAppointment = (ocr, yolo) => {
    let tin = findWordInRegion("天天预约领金币", ocr, 0, 0, device.width, device.height * 0.3, true);
    if (!tin) {
        return false;
    }
    utils.log(`找到天天预约领金币`)
    const words = [
        {word: "立即预约领取", isEquals: true},
        {word: "立即预约", isEquals: true},
        {word: "预约领金币", isEquals: true},
        {word: "一键领取", isEquals: true},
        {word: "看视频", isEquals: false},
        {word: "继续预约", isEquals: true},
        {word: "看视频最高", isEquals: false},
    ];

    let result = detectKeywords(words, false, ocr);

    for (let {word} of words) {
        let item = result[word];
        if (!item) {
            console.log("未匹配到关键词:", word);
            continue;
        }
        utils.log(`匹配到关键词: ${word}`);
        console.log("坐标:", item.x, item.y);
        console.log("区域:", item.bounds);
        click(item.x, item.y);
        return true;
    }
    return false;
};
//时长任务
const timeTask = (ocr, yolo) => {
    let w = findWordInRegion("看听读最高", ocr, 0, 0, device.width, device.height);
    if (w) {
        let q = findWordInRegion("领取", ocr, 0, 0, device.width, device.height, true);
        if (q) {
            click(q.x + random(-10, 10), q.y + random(-10, 10));
            return true;
        }
    }
    return false;
}
//暂不加入
const notJoin = (ocr, yolo) => {
    let result = findWordInRegion("暂不加入", ocr, 0, 0, device.width, device.height, true);
    if (result) {
        utils.log(`找到暂不加入`)
        click(result.x, result.y);
        return true;
    } else {
        return false;
    }
}
let words = [
    {word: "看视频补领", isEquals: false},
    {word: "看视频最高", isEquals: false},
    {word: "领早饭补贴", isEquals: false},
    {word: "领午饭补贴", isEquals: false},
    {word: "领晚饭补贴", isEquals: false},
];

// 吃饭补贴
const MealSubsidy = (ocr, yolo) => {
    // 查找"需连续签到才能领取全部奖励"文字
    let w = findWordInRegion("需连续签到才能领取全部奖励", ocr, 0, 0, device.width, device.height, false);
    if (!w) {
        return false; // 如果没有找到该文字，直接返回false
    }
    utils.log(`找到需连续签到才能领取全部奖励`);

    let result = detectKeywords(words, false, ocr);

    for (let {word} of words) {
        let item = result[word];
        if (!item) {
            continue; // 如果没有匹配到关键词，跳过
        }

        utils.log(`匹配到关键词: ${word}`);
        console.log("坐标:", item.x, item.y);
        console.log("区域:", item.bounds);

        // 一旦找到补贴关键词并点击，移除该词并停止进一步执行
        if (word === "领早饭补贴" || word === "领午饭补贴" || word === "领晚饭补贴") {
            words = words.filter(item => item.word !== word); // 移除已经识别的关键词
        }

        click(item.x, item.y);
        utils.log(`已领取: ${word}`);
        return true;
    }

    return false; // 如果都没点击过，返回 false
};

var 未登录 = 0
const MainPopUp = (ocr, yolo) => {
    const results = detectWordsWithRegion(popUp.MainBulletFrame, ocr, matchCounts);
    if (results.every(r => r === null)) {
        return false;
    }
    for (let res of results) {
        if (res) {
            utils.log(`点击弹窗: ${res.word}`);
            click(res.x, res.y);
            return true;
        }
    }

    return false;
};

// 检测是否是福利页面
const isWelfare = (ocr, yolo) => {
    let result = checkTextsInArea([
        {text: "书城", region: [0, device.height * 0.8, device.width, device.height]},
        {text: "短剧", region: [0, device.height * 0.8, device.width, device.height]},
        {text: "书架", region: [0, device.height * 0.8, device.width, device.height]},
    ], ocr, true);
    if (result.success) {
        utils.log("在主页面");
        return true;
    } else {
        utils.log("不主页面");
        return false;
    }
}
// 返回福利
// 定义一个函数BackWelfare，接收两个参数ocr和yolo
const BackWelfare = (ocr, yolo) => {
    // 检查福利中心或福利商城是否在屏幕的顶部区域
    let wealresult = checkTextsInArea([{text: "福利中心", region: [0, 0, device.width, device.height / 5]},
            {text: "福利商城", region: [0, 0, device.width, device.height / 5]}]
        , ocr);
    let result = checkTextsInArea([
        {text: "书城", region: [0, device.height * 0.8, device.width, device.height]},
        {text: "短剧", region: [0, device.height * 0.8, device.width, device.height]},
        {text: "书架", region: [0, device.height * 0.8, device.width, device.height]},
    ], ocr);

    let gold = findWordInRegion("活动规则", ocr, 0, device.height * 0.4, device.width, device.height, false);
    if (result.success) {
        let target = result.region.find(item => item.text.includes("书城"));
        if (gold) {
            utils.log("【BackWelfare】检测到活动规则，准备双击‘福利’");
            doubleClick(device.width / 2, target.center[1]);
            sleep(1500)
        }
        // 如果在福利中心，返回true
        else if (wealresult.success) {
            utils.log("【BackWelfare】已在福利中心，返回true");
            return true; // 在福利中心
        } else {
            if (target && target.center) {
                utils.log("【BackWelfare】点击‘福利’进入福利中心");
                click(device.width / 2, target.center[1]); // 点击福利
            } else {
                utils.log("【BackWelfare】未找到‘福利’按钮");
            }
        }
    }
    // 否则返回false
    return false;
}

// 检查退出条件
function checkExitConditions() {
    function setRuntimes() {
        let runtimes = storage.get("runtimes", {});
        runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
        storage.put("runtimes", runtimes);
    }

    if (storage.get("reset", false)) {
        setRuntimes()
        utils.log(`配置更新，退出脚本`);
        return "配置更新";
    }
    if (!root.isRooted && !HID.deviceState()) {
        setRuntimes()
        utils.log(`HID失效,退出脚本`);
        return "HID失效"
    }
    if (Date.now() - START_TIME > DURATION_TIME) {
        setRuntimes()
        utils.log(`脚本运行${duration}分钟，退出`);
        return "时间到"
    }
    return false
}


//退出APP
function 退出APP() {
    if (isRoot == "已root") {
        root.killPackage(APP_PACKAGE_NAME);
    } else {
        let 机器型号 = device.brand.toUpperCase();
        if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
            点击home键();
            sleep(2000);
            点击菜单键();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
                if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
                    sleep(1000);
                    click(机器型号垃圾桶.x, 机器型号垃圾桶.y);
                    utils.log("退出APP");
                    break;
                } else {
                    utils.log("查找关闭任务界面");
                    点击菜单键();
                    sleep(3000);
                }
            }
        } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
            点击home键();
            sleep(2000);
            点击菜单键();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机型型号X = yolofind("2", ["X"], [0, device.height * 0.83, device.width, device.height], {
                    prob: 0.3,
                    Nms: 0.45,
                    size: 960
                });
                if (机型型号X) {
                    sleep(1000);
                    click(机型型号X.x, 机型型号X.y);
                    utils.log("关闭APP");
                    break;
                } else {
                    utils.log("查找关闭任务界面");
                    点击菜单键();
                    sleep(3000);
                }
            }
        } else {
            点击home键();
            sleep(2000);
            点击菜单键();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机器型号OCR = fetchOCRData();
                let 查找清除按钮 = findWordInRegion("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height, true);
                if (查找清除按钮) {
                    sleep(1000);
                    click(查找清除按钮.x, 查找清除按钮.y);
                    utils.log("清除当前运行APP");
                    break;
                } else {
                    utils.log("查找关闭任务界面");
                    点击菜单键();
                    sleep(3000);
                }
            }
        }
    }
}


//打开APP
function 打开APP() {
    // if (isRoot == "已root") {
    //     root.launchApp(APP_PACKAGE_NAME);
    // } else {

    // }
    launchPackage(APP_PACKAGE_NAME);
}


//弹出权限
function 弹出打开权限() {
    var 允许按钮;
    var 打开按钮;
    var 始终允许按钮;
    var 允许识别结果;
    for (let i = 0; i < 3; i++) {
        允许识别结果 = fetchOCRData();
        始终允许按钮 = findWordInRegion("始终", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        允许按钮 = findWordInRegion("允许", 允许识别结果, 0, device.height * 0.8, device.width, device.height, true);
        打开按钮 = findWordInRegion("打开", 允许识别结果, 0, device.height * 0.8, device.width, device.height, true);
        if (始终允许按钮) {
            utils.log("始终允许");
            click(始终允许按钮.x, 始终允许按钮.y);
            sleep(500);
        }
        if (允许按钮) {
            utils.log("允许");
            click(允许按钮.x, 允许按钮.y);
            break;
        } else if (打开按钮) {
            utils.log("允许打开");
            click(打开按钮.x, 打开按钮.y);
            break;
        } else {
            utils.log("未找到相关点击对象");
            sleep(500);
        }
    }
}

//click
function click(x坐标, y坐标) {
    if (isRoot == "已root") {
        root.rootTap(x坐标, y坐标);
    } else {
        HID.mouseClick(x坐标, y坐标);
    }
}

//swipeScreen
function swipeScreen(x1, y1, x2, y2) {
    if (isRoot == "已root") {
        root.rootSwipe(x1, y1, x2, y2, random(200, 500));
    } else {
        HID.mouseSwipe1(x1, y1, x2, y2, 3, 2);
    }
}

//点击home键
function 点击home键() {
    if (isRoot == "已root") {
        root.rootKeyevent(3)
    } else {
        HID.keyHome();
    }
}

//点击返回键
function 点击返回键() {
    if (isRoot == "已root") {
        root.rootKeyevent(4)
    } else {
        HID.keyBack();
    }
}

//点击菜单键
function 点击菜单键() {
    if (isRoot == "已root") {
        root.rootKeyevent(82)
    } else {
        HID.keyRecent();
    }
}

//功能函数////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolofindOne(yoloName, labels, region, config) {
    config = config || {};
    region = region || [0, 0, $device.width, $device.height];
    labels = labels || ["X", "<"];
    yoloName = yoloName || '2';

    var bbox = YOLO.detect(captureScreen(), config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName);

    var filterBbox = bbox.filter((e) => {
        var x = e.x1 + (e.x2 - e.x1) / 2;
        var y = e.y1 + (e.y2 - e.y1) / 2;
        // 添加中点坐标到返回对象
        e.x = x;
        e.y = y;
        return (
            labels.includes(e.label) &&
            x > region[0] &&
            x < region[2] &&
            y > region[1] &&
            y < region[3]
        );
    });

    return filterBbox.length > 0 ? filterBbox[0] : null;
}


///////////
function fetchOCRData() {
    var confidence = 0.3;
    var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var result = ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
    return result;
}

//识别全屏X
function yoloX() {
    return yolofind("2", ["X"], false, {prob: 0.3, Nms: 0.45, size: 960});
}

function 全屏识别指定yoloTrash() {
    return yolofind("trash", ["trash"], false, {prob: 0.9, Nms: 0.45, size: 680});
}

function 过滤yolo(Word, yoloresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    if (yoloresult) {
        var filterBbox = yoloresult.filter((e) => {
            var x = e.x1 + (e.x2 - e.x1) / 2;
            var y = e.y1 + (e.y2 - e.y1) / 2;
            return (
                e.label.includes(Word) &&
                x > XTOP &&
                x < XBOTTOM &&
                y > YTOP &&
                y < YBOTTOM
            );
        });
        if (filterBbox.length === 0) {
            return null;
        }
        return {
            x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
            y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
        };
    }
}

/**
 * 查找多个指定文字是否出现在给定区域中
 * @param {Array<{text: string, region: number[]}>} searchList - 需要匹配的文字及其预期区域
 * @param {Array<{text: string, center: number[]}>} regionList - OCR 识别结果列表
 * @param {boolean} [isExact=false] - 是否使用精确匹配
 * @returns {{ success: boolean, region: Array }} 匹配成功与否及匹配到的项
 */
function checkTextsInArea(searchList, regionList, isExact) {
    isExact = typeof isExact === "boolean" ? isExact : false;

    function matchText(text1, text2) {
        return isExact ? text1 === text2 : text1.includes(text2);
    }

    // 判断所有目标是否都能在 regionList 中找到匹配项
    const success = searchList.every(target => {
        return regionList.some(item => {
            const [x, y] = item.center || [0, 0];
            const [x1, y1, x2, y2] = target.region;

            return (
                matchText(item.text, target.text) &&
                x >= x1 && x <= x2 &&
                y >= y1 && y <= y2
            );
        });
    });

    // 收集所有匹配到的文字项
    const matched = regionList.filter(item => {
        return searchList.some(target => matchText(item.text, target.text));
    });

    return {
        success: success,
        region: matched
    };
}

/**
 * 在指定区域查找文字（默认模糊匹配）支持正则
 * @param {string|RegExp} word 要查找的文字或正则表达式
 * @param {Array} ocrResult OCR识别结果
 * @param {number} x1 区域左上角X坐标
 * @param {number} y1 区域左上角Y坐标
 * @param {number} x2 区域右下角X坐标
 * @param {number} y2 区域右下角Y坐标
 * @param {boolean} [isExact=false] 是否精确匹配（可选）
 * @returns {Object|null} 找到的文字信息或 null
 */
function findWordInRegion(word, ocrResult, x1, y1, x2, y2, isExact) {
    isExact = isExact === true;
    var isRegex = word instanceof RegExp;

    var matched = ocrResult.filter(function (item) {
        var text = item.text;
        var match;

        if (isRegex) {
            match = word.test(text);
        } else if (isExact) {
            match = text === word;
        } else {
            match = text.toLowerCase().indexOf(String(word).toLowerCase()) !== -1;
        }

        var cx = item.center[0];
        var cy = item.center[1];

        return match && cx >= x1 && cx <= x2 && cy >= y1 && cy <= y2;
    });

    matched.sort(function (a, b) {
        var ay = a.center[1], by = b.center[1];
        var ax = a.center[0], bx = b.center[0];

        if (ay === by) return ax - bx;
        return ay - by;
    });

    if (matched.length > 0) {
        var center = matched[0].center;
        return {
            x: center[0],
            y: center[1],
            text: matched[0].text,
            region: matched[0].region
        };
    }

    return null;
}


///////////////////////////
function 跳过最左边是否有数字(inputton, yoloinputton) {
    let 判断跳过的坐标 = findWordInRegion("跳过", inputton, 0, 0, device.width, device.height * 0.2);
    if (判断跳过的坐标) {
        let validItems = inputton.filter(item => item.center[0] > 0 && item.center[0] < 150 && item.center[1] > 判断跳过的坐标.y - 80 && item.center[1] < 判断跳过的坐标.y + 80);
        if (validItems.length === 0) {
            return "null";
        }
        return validItems[0].text;
    }
    return "null";
}


//广告模块
////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
function 广告模块() {
    var 广告模块识别结果;
    var 广告模块yoloX识别结果;
    for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
        let 脚本运行条件 = checkExitConditions();
        if (脚本运行条件 == "时间到") {
            return;
        } else if (脚本运行条件 == "配置更新") {
            return;
        }
        if (root.isInApp(APP_PACKAGE_NAME)) {
            utils.log("进入广告模块正在处理");
            广告模块yoloX识别结果 = yoloX();
            sleep(100);
            广告模块识别结果 = fetchOCRData();
            //广告授权流程
            let 广告授权 = checkTextsInArea([{
                text: "权限申请",
                region: [0, device.height * 0.3, device.width, device.height * 0.5]
            }, {text: "拒绝", region: [0, device.height * 0.3, device.width, device.height * 0.7]}, {
                text: "同意去开启",
                region: [0, device.height * 0.3, device.width, device.height * 0.7]
            }], 广告模块识别结果);
            if (广告授权.success) {
                utils.log("关闭个性化广告权限");
                let 拒绝按钮位置 = 广告授权.region.find((item) =>
                    item.text.includes("拒绝")
                ).center;
                click(拒绝按钮位置[0], 拒绝按钮位置[1]);
                sleep(1000);
            } else {
                //判断是否还处在广告内,根据当前app修改
                if (!root.isInAdPage()) {
                    utils.log("广告模块调用结束");
                    sleep(500);
                    return;

                } else {
                    if (下载弹窗(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (进入微信程序(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (立即前往(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else {
                        广告退出(广告模块识别结果, 广告模块yoloX识别结果);
                    }
                    sleep(1000);
                }
            }
        } else {
            utils.log("当前广告未在指定APP界面内,切换回APP")
            sleep(500)
            打开APP()
            sleep(500)
        }
    }
    广告循环结束 = 1;
    utils.log("广告模块循环结束");
}

//广告子功能
//寻找跳过和X
function 广告退出(inputton, yoloinputton) {
    var 跳过位置 = 跳过(inputton, yoloinputton);
    if (跳过位置) {
        var 读取计时 = 读秒(inputton, 0, 跳过位置.y - 40, device.width, 跳过位置.y + 40);
        var 读取计时左 = 读秒(inputton, device.width * 0.06, device.height * 0.09, device.width * 0.37, device.height * 0.26);
        if (读取计时 || 读取计时左) {
            if (yoloinputton) {
                let 右下角是否有X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                if (右下角是否有X) {
                    utils.log("关闭广告中右下角退出按钮");
                    click(右下角是否有X.x, 右下角是否有X.y);
                    sleep(1000);
                }
            } else {
                let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    utils.log("去体验可领取奖励");
                    click(device.width * 0.5, device.height * 0.5);
                    sleep(1000);
                    点击返回键();
                    关闭快应用广告(20000)
                } else if (是否需要点击) {
                    utils.log("点击广告可领取奖励");
                    click(device.width * 0.5, device.height * 0.9);
                    sleep(1000);
                    点击返回键();
                    关闭快应用广告(5000)
                } else {
                    utils.log("广告播放中等待关闭");
                    sleep(500);
                }
            }
        } else {
            var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
            utils.log("左上计时:" + 判断右边数字);
            if (判断右边数字.match(/\d+/g)) {
                if (yoloinputton) {
                    let 右下角是否有X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                    if (右下角是否有X) {
                        utils.log("关闭广告中右下角弹弹窗");
                        click(右下角是否有X.x, 右下角是否有X.y);
                        sleep(判断右边数字.match(/\d+/g)[0] * 1000);
                    }
                } else {
                    utils.log("广告播放中继续等待");
                    sleep(500);
                }
            } else {
                let 右下角是否有X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    utils.log("去体验可领取奖励");
                    click(device.width * 0.5, device.height * 0.5);
                    sleep(1000);
                    点击返回键();
                    关闭快应用广告(20000)
                } else if (是否需要点击) {
                    utils.log("点击广告可领取奖励");
                    click(device.width * 0.5, device.height * 0.9);
                    sleep(1000);
                    点击返回键();
                    关闭快应用广告(5000)
                } else if (右下角是否有X) {
                    utils.log("发现右下角弹窗");
                    click(右下角是否有X.x, 右下角是否有X.y);
                    sleep(30000);
                } else {
                    utils.log("跳过广告");
                    click(跳过位置.region - 20, 跳过位置.y);
                    sleep(2000);
                    if (root.isInAdPage()) {
                        点击返回键();
                    }
                }
            }
        }
    } else {
        var 右上X位置 = 右上角X(inputton, yoloinputton);
        if (右上X位置) {
            var 读取时间 = 读秒(inputton, 0, 右上X位置.y - 40, device.width, 右上X位置.y + 40);
            if (读取时间) {
                utils.log("广告播放中等待关闭");
                sleep(500);
            } else {
                let 界面判断 = findWordInRegion("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
                let 界面倒计时 = checkTextsInArea([{
                    text: "时",
                    region: [0, device.height * 0.8, device.width, device.height]
                }, {text: "分", region: [0, device.height * 0.8, device.width, device.height]}, {
                    text: "秒",
                    region: [0, device.height * 0.8, device.width, device.height]
                }], inputton);
                if (界面判断 || 界面倒计时.success) {
                    utils.log("当前不在广告界面");
                } else {
                    utils.log("关闭广告");
                    click(右上X位置.x, 右上X位置.y);
                    sleep(2000);
                    if (root.isInAdPage()) {
                        点击返回键();
                    }
                }
            }
        } else {
            sleep(2000);
            点击返回键();
        }
    }
}

/////////////
function 再看一个获取更多奖励(inputton, yoloinputton) {
    var 再看一个获取更多奖励按钮 = findWordInRegion("再看一个获取更多奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
    if (再看一个获取更多奖励按钮) {
        click(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
        sleep(500);
        utils.log("再看一个获取更多奖励");
        return true;
    }
}

function 领取奖励(inputton, yoloinputton) {
    // 查找 "领取奖励" 和 "坚持退出"
    var 领取奖励 = findWordInRegion("领取奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
    var 坚持退出 = findWordInRegion("坚持退出", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);

    // 查找符合 "最高...金币" 的文本
    var 金币 = findWordInRegion(/\d+/, inputton, 0, device.height * 0.4, device.width, device.height * 0.6);

    // 如果找到了金币，并且金币.text 是有效数字
    const 金币数量 = (金币 && !isNaN(金币.text)) ? parseInt(金币.text) : 0;

    // 输出金币数量的日志
    utils.log(`检测到金币数量: ${金币数量}`);

    // 判断金币是否大于1000，且找到了“领取奖励”
    if (领取奖励) {
        if (金币数量 > 1000) {
            utils.log(`金币:${金币数量}，即将领取奖励`);
            click(领取奖励.x, 领取奖励.y);  // 点击领取奖励按钮
            sleep(500);
            utils.log("领取奖励成功");
            return true;
        } else {
            utils.log("金币数小于1000，未满足领取条件");
        }
    } else {
        utils.log("未找到 '领取奖励' 按钮");
    }

    // 如果未找到领取奖励按钮，或者金币条件不满足，点击坚持退出按钮
    if (坚持退出 && 领取奖励) {
        utils.log("点击 '坚持退出' 按钮");
        click(坚持退出.x, 坚持退出.y);
        sleep(500);
        return true;
    }
    return false;
}


//
function 我要直接拿奖励(inputton, yoloinputton) {
    var 我要直接拿奖励按钮 = findWordInRegion("我要直接", inputton, 0, device.height * 0.5, device.width, device.height * 0.8);
    if (我要直接拿奖励按钮) {
        if (yoloinputton) {
            let 判断X位置 = 过滤yolo("X", yoloinputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, +400, 我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y + 500)
            if (判断X位置) {
                utils.log("关闭直接拿奖励");
                click(判断X位置.x, 判断X位置.y);
                广告循环次数 = 0
                return true;
            }
        }
        var 检测时间 = findWordInRegion("自动放弃", inputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
        if (检测时间) {
            if (检测时间.text.match(/\d+/g)) {
                sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000)
                广告循环次数 = 0
                return true;
            } else {
                广告循环次数 = 0
                return true;
            }
        } else {
            let 右上角跳过 = 跳过(inputton, yoloinputton);
            if (右上角跳过) {
                let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
                if (离开时间) {
                    utils.log("我要直接拿奖励");
                    click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                    广告循环次数 = 0
                    sleep(3000);
                    关闭快应用广告(离开时间 * 1000 + 2000);
                    return true;
                } else {
                    utils.log("我要直接拿奖励");
                    click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                    广告循环次数 = 0
                    sleep(3000);
                    关闭快应用广告(5000);
                    return true;
                }
            } else {
                utils.log("我要直接拿奖励");
                click(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                广告循环次数 = 0
                sleep(3000);
                关闭快应用广告(5000);
                return true;
            }
        }
    }
    return null;
}

//
function 抓住奖励机会(inputton, yoloinputton) {
    var 抓住奖励机会按钮 = checkTextsInArea([{
        text: "抓住奖励机会",
        region: [0, device.height / 2, device.width, device.height]
    }, {text: "放弃奖励离开", region: [0, device.height / 2, device.width, device.height]}], inputton);
    if (抓住奖励机会按钮.success) {
        广告循环次数 = 0
        utils.log("抓住奖励机会");
        let 按钮位置 = 抓住奖励机会按钮.region.find((item) =>
            item.text.includes("抓住奖励机会")
        ).center;
        click(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
}

//
function 继续观看(inputton, yoloinputton) {
    var 继续观看按钮位置 = findWordInRegion("继续观看", inputton, 0, device.height / 2, device.width, device.height * 0.9, true);
    if (继续观看按钮位置) {
        let 右下角X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
        if (右下角X) {
            utils.log("关闭底部弹窗");
            click(右下角X.x, 右下角X.y);
            sleep(1000);
            return true;
        } else {
            utils.log("继续观看");
            广告循环次数 = 0
            click(继续观看按钮位置.x, 继续观看按钮位置.y);
            sleep(1000);
            return true;
        }
    }
}

//
function 放弃福利(inputton, yoloinputton) {
    var 放弃福利按钮位置 = findWordInRegion("放弃福", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (放弃福利按钮位置) {
        广告循环次数 = 0
        utils.log("放弃福利");
        click(放弃福利按钮位置.x, 放弃福利按钮位置.y);
        sleep(1000);
        return true;
    }
}

//
function 留下看看(inputton, yoloinputton) {
    var 留下看看按钮位置 = findWordInRegion("留下看看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (留下看看按钮位置) {
        广告循环次数 = 0
        utils.log("留下看看");
        click(留下看看按钮位置.x, 留下看看按钮位置.y);
        sleep(3000);
        return true;
    }
}

//
function 残忍离开(inputton, yoloinputton) {
    var 残忍离开按钮位置 = findWordInRegion("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (残忍离开按钮位置) {
        广告循环次数 = 0
        utils.log("残忍离开");
        click(残忍离开按钮位置.x, 残忍离开按钮位置.y);
        sleep(1000);
        return true;
    }
}

//
function 去领取奖励(inputton, yoloinputton) {
    var 去领取奖励广告 = checkTextsInArea([{
        text: "去领取奖励",
        region: [0, device.height / 2, device.width, device.height]
    }, {text: "坚持退出", region: [0, device.height / 2, device.width, device.height]}], inputton);
    if (去领取奖励广告.success) {
        utils.log("去领取奖励");
        let 按钮位置 = 去领取奖励广告.region.find((item) =>
            item.text.includes("去领取奖励")
        ).center;
        广告循环次数 = 0
        click(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
}

//
function 返回继续体验(inputton, yoloinputton) {
    var 返回继续体验广告 = findWordInRegion("返回继续体验", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (返回继续体验广告) {
        let 右上角跳过 = 跳过(inputton, yoloinputton);
        if (右上角跳过) {
            let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
            if (离开时间) {
                utils.log("返回继续体验");
                click(返回继续体验广告.x, 返回继续体验广告.y);
                广告循环次数 = 0
                sleep(5000);
                关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                utils.log("强制跳过广告");
                click(右上角跳过.x, 右上角跳过.y);
                广告循环次数 = 0
                sleep(5000);
                return true;
            }
        }
        return false;
    }
}

//
function 进入微信程序(inputton, yoloinputton) {
    var 进入微信程序广告 = findWordInRegion("进入微信小", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入微信程序广告) {
        utils.log("进入微信小程序试玩");
        let 离开时间 = 读秒(inputton, 0, 0, device.width, device.width * 0.3);
        if (离开时间) {
            click(进入微信程序广告.x, 进入微信程序广告.y);
            广告循环次数 = 0
            sleep(2000);
            关闭快应用广告(离开时间 * 1000 + 2000);
            return true;
        } else {
            return false;
        }
    }
    return false;
}

//
function 查看广告详情(inputton, yoloinputton) {
    var 进入查询广告 = findWordInRegion("查看广告详情", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入查询广告) {
        utils.log("查看广告详情");
        click(进入查询广告.x, 进入查询广告.y);
        广告循环次数 = 0
        sleep(2000);
        关闭快应用广告(2000); //  关闭快应用广告，等待2秒
        return true;
    }
    return false;
}

//
function 立即前往(inputton, yoloinputton) {
    var 立即前往广告 = findWordInRegion("立即前往", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (立即前往广告) {
        utils.log("立即前往");
        click(立即前往广告.x, 立即前往广告.y);
        广告循环次数 = 0
        sleep(2000);
        关闭快应用广告(10000);
        return true;
    }
    return false;
}

//
function 右上角X(inputton, yoloinputton) {
    if (yoloinputton) {
        var 右上X位置 = 过滤yolo("X", yoloinputton, device.width * 0.6, 0, device.width, device.height * 0.1)
        var 右上X位置1 = 过滤yolo("X", yoloinputton, 0, device.height * 0.1, device.width, device.height * 0.4)
        if (右上X位置) {
            return 右上X位置;
        } else if (右上X位置1) {
            click(右上X位置1.x, 右上X位置1.y);
            return false;
        } else {
            return false;
        }

    }
}

//
function 读秒(inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    let 时间位置 = findWordInRegion("秒", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
    if (时间位置) {
        if (时间位置.text.match(/\d+/g)) {
            return Number(时间位置.text.match(/\d+/g)[0]);
        }
    } else {
        let S = findWordInRegion("S", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
        if (S) {
            if (S.text.match(/\d+/g)) {
                return Number(S.text.match(/\d+/g)[0]);
            }
        } else {
            let s = findWordInRegion("s", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
            if (s) {
                if (s.text.match(/\d+/g)) {
                    return Number(s.text.match(/\d+/g)[0]);
                }
            }
        }
    }
    return 0;
}

//
function 跳过(inputton, yoloinputton) {
    var 跳过位置 = findWordInRegion("跳过", inputton, 0, 0, device.width, device.height * 0.5);
    if (跳过位置) {
        if (跳过位置.y > device.height * 0.1) {
            click(跳过位置.x, 跳过位置.y);
            sleep(800);
            return false;
        } else if (跳过位置.y < device.height * 0.2) {
            return 跳过位置;
        }
        return false;
    } else {
        return false;
    }
}

//
function 点击广告可领取(inputton, yoloinputton) {
    let 点击广告可领取位置 = findWordInRegion("点击广告可领取", inputton, 0, 0, device.width, device.height * 0.1);
    if (点击广告可领取位置) {
        return 点击广告可领取位置;
    }
}

//
function 体验可领取奖励(inputton, yoloinputton) {
    let 体验可领取奖励位置 = checkTextsInArea([{
        text: "体验",
        region: [0, 0, device.width, device.height * 0.1]
    }, {text: "可", region: [0, 0, device.width, device.height * 0.1]}], inputton);
    if (体验可领取奖励位置.success) {
        return 体验可领取奖励位置;
    }
}

//处理快应用广告,(需要改动,打开APP()功能换成自己的)
function 关闭快应用广告(自定义延迟time) {
    let 机器型号 = device.brand.toUpperCase();
    if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
            let 机型型号垃圾桶位置 = 过滤yolo("trash", 机器型号垃圾桶, 0, device.height * 0.7, device.width, device.height)
            if (机型型号垃圾桶位置) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机型型号X = yolofind("2", ["X"], [0, device.height * 0.83, device.width, device.height], {
                prob: 0.3,
                Nms: 0.45,
                size: 960
            });
            let 机器型号X位置 = 过滤yolo("X", 机型型号X, 0, device.height * 0.83, device.width, device.height)
            if (机器型号X位置) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    } else {
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机器型号OCR = fetchOCRData();
            let 查找清除按钮 = findWordInRegion("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height, true);
            if (查找清除按钮) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    }
}

//
function 正在逛街(inputton, yoloinputton) {
    var 查找逛街位置标签;
    查找逛街位置标签 = findWordInRegion("再逛", inputton, 0, 0, device.width, device.height * 0.1);
    if (查找逛街位置标签) {
        广告循环次数 = 0
        var 是否有弹窗 = 过滤yolo("X", yoloinputton, 0, device.height * 0.5, device.width, device.height * 0.9)
        if (是否有弹窗) {
            utils.log("关闭逛街弹窗");
            click(是否有弹窗.x, 是否有弹窗.y);
            sleep(1000);
            return true;
        } else {
            utils.log("正在广告逛街");
            swipeScreen(random(344, 711), 1700, random(343, 648), 466);
            sleep(5000);
            return true;
        }
    }
}

//
function 去下载拿奖励(inputton, yoloinputton) {
    let 去下载按钮 = findWordInRegion("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (去下载按钮) {
        let 广告关闭按钮 = findWordInRegion("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
        if (广告关闭按钮) {
            utils.log("放弃下载");
            click(广告关闭按钮.x, 广告关闭按钮.y);
            sleep(1000);
            return true;
        } else {
            utils.log("去下载拿奖励");
            click(去下载按钮.x, 去下载按钮.y);
            sleep(1000);
            关闭快应用广告(2000);
            return true;
        }
    }
}

//
function 去看下载领取奖励(inputton, yoloinputton) {
    var 去看下载领取奖励按钮;
    去看下载领取奖励按钮 = checkTextsInArea([{
        text: "去看",
        region: [0, 0, device.width, device.height * 0.2]
    }, {text: "下载可", region: [0, 0, device.width, device.height * 0.2]}, {
        text: "秒",
        region: [0, 0, device.width, device.height * 0.2]
    }], inputton);
    if (去看下载领取奖励按钮.success) {
        广告循环次数 = 0
        utils.log("等待自动放弃");
        return true;
    }
}

/**
 * 根据标题查找按钮位置信息（仅支持完全匹配或正则匹配）
 * @param {string|RegExp} title - 标题关键词（支持字符串或正则）
 * @param {string|Array<string|RegExp>} button - 要查找的按钮文字（支持字符串或正则，或数组）
 * @param {number} [height] - 查找按钮的纵向范围（默认屏幕10%高度）
 * @param {Array<Object>} [result] - 可选 OCR 数据，默认调用 fetchOCRData()
 * @returns {Object|null} 按钮的 { text, x, y }，找不到则返回 null
 */
const taskInformation = function (title, button, height, result) {
    height = height || device.height * 0.1;
    result = result || fetchOCRData();

    if (!title || !button) return null;

    // 将 button 转换为数组（支持多种匹配内容）
    const patterns = Array.isArray(button) ? button : [button];

    // 查找标题
    const titleRes = result.find(r =>
        title instanceof RegExp ? title.test(r.text) : r.text.includes(title)
    );
    if (!titleRes) return null;

    // 获取在标题下方一定高度范围内的候选按钮
    const candidates = result.filter(r =>
        r.region[1] >= titleRes.region[1] &&                // top 坐标
        r.region[1] <= titleRes.region[1] + height
    );

    // 在候选中查找完全匹配或正则匹配的按钮
    const exactMatch = candidates.find(r =>
        patterns.some(pat =>
            pat instanceof RegExp ? pat.test(r.text) : r.text === pat
        )
    );

    if (exactMatch) {
        return {
            text: exactMatch.text,
            x: exactMatch.center[0],
            y: exactMatch.center[1],
        };
    }

    // 不做模糊匹配，找不到则返回 null
    return null;
};

// ==================== OCR相关方法 ====================
/**
 * 执行OCR文字识别
 * @param {Array<number>} [region] - 识别区域 [x1,y1,x2,y2]
 * @returns {Array<{text:string,confidence:number,bounds:Object}>} OCR识别结果数组
 */
const getOcr = function (region) {
    let ocr = $ocr.create()
    let result = ocr.detect(captureScreen(), {region: region || [0, 0, device.width, device.height]});
    ocr.release();
    return result;
}

/**
 * 模拟贝塞尔曲线滑动操作（改进版）
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向
 * @param {number} step - 贝塞尔点数，越多越平滑，默认12
 * @param {number} offset - 偏移扰动量（控制轨迹弧度），默认100
 * @param {number} ratio - 滑动距离比例（相对屏幕宽高），默认0.8
 * @returns {boolean}
 */
const swipe = function (direction, step, offset, ratio) {
    step = typeof step === "number" ? step : 12;
    offset = typeof offset === "number" ? offset : 100;
    ratio = typeof ratio === "number" ? ratio : 0.8;

    let x1, y1, x2, y2;
    switch (direction) {
        case "down":
            y1 = device.height * 0.2;
            y2 = y1 + device.height * ratio;
            x1 = x2 = device.width / 2 + random(-offset, offset);
            break;

        case "up":
            y1 = device.height * 0.8;
            y2 = y1 - device.height * ratio;
            x1 = x2 = device.width / 2 + random(-offset, offset);
            break;

        case "left":
            x1 = device.width * 0.75;
            x2 = x1 - device.width * ratio;
            y1 = y2 = device.height * 0.5 + random(-offset, offset);
            break;

        case "right":
            x1 = device.width * 0.25;
            x2 = x1 + device.width * ratio;
            y1 = y2 = device.height * 0.5 + random(-offset, offset);
            break;

        default:
            return false;
    }

    // 控制点（控制曲线形状）
    const controlX = (x1 + x2) / 2;
    const controlY = (y1 + y2) / 2 - offset;

    // 构造贝塞尔路径点
    const points = [];
    for (let i = 0; i < step; i++) {
        let t = i / step;
        let x = (1 - t) * (1 - t) * x1 + 2 * (1 - t) * t * controlX + t * t * x2;
        let y = (1 - t) * (1 - t) * y1 + 2 * (1 - t) * t * controlY + t * t * y2;
        points.push([x, y]);
    }

    // 执行滑动
    if (isRoot) {
        root.rootSwipe(x1, y1, x2, y2, 300);
    } else {
        HID.mouseDown(x1, y1, 1);
        for (let i = 1; i < points.length; i++) {
            HID.mouseMove(points[i][0], points[i][1], 1);
        }
        Hid.mouseUp(1);
    }

    return true;
};


/**
 * 检测关键词（支持指定区域，默认全屏，ES5 兼容）
 * @param {Array} words - 要识别的关键词数组（string 或 { word, isEquals } 对象）
 * @param {boolean} isEquals - 是否精确匹配（默认 false）
 * @param {Array} ocrResult - OCR识别结果（默认 fetchOCRData()）
 * @param {Array} region - 可选，坐标区域 [x1, y1, x2, y2]，默认全屏
 * @returns {Object} 匹配结果对象，结构：{ 关键词: 匹配对象 | null }
 */
function detectKeywords(words, isEquals, ocrResult, region) {
    isEquals = isEquals || false;
    ocrResult = ocrResult || fetchOCRData();
    region = region || [0, 0, device.width, device.height];

    var results = {};

    for (var i = 0; i < words.length; i++) {
        var item = words[i];
        var word = typeof item === "string" ? item : item.word;
        var exact = typeof item === "string" ? isEquals : item.isEquals;

        var match = null;

        for (var j = 0; j < ocrResult.length; j++) {
            var res = ocrResult[j];
            if (!res.center) continue;

            var x = res.center[0];
            var y = res.center[1];

            var inRegion = x >= region[0] && x <= region[2] &&
                y >= region[1] && y <= region[3];

            if (inRegion) {
                if ((exact && res.text === word) || (!exact && res.text.indexOf(word) !== -1)) {
                    match = res;
                    break;
                }
            }
        }

        results[word] = match ? {
            text: match.text,
            x: match.center[0],
            y: match.center[1],
            bounds: match.region
        } : null;
    }

    return results;
}


/**
 * 双击指定坐标
 * @param {number} x - 横坐标
 * @param {number} y - 纵坐标
 * @param {number} [interval=100] - 两次点击之间的间隔（毫秒）
 */
const doubleClick = function (x, y, delay) {

    const cmd = `input tap ${x} ${y}`;
    delay = delay || 1;
    if (isRoot) {
        root.executeRootCommand(cmd);
        sleep(delay);
        root.executeRootCommand(cmd);
    } else {
        HID.mouse.INSTANCE.click(x, y);
        sleep(delay);
        HID.mouse.INSTANCE.click(x, y);
    }

};

function 下载弹窗(inputton, yoloinputton) {
    var 下载弹窗页面 = checkTextsInArea([{
        text: "出于安全考虑",
        region: [0, device.height * 0.4, device.width, device.height * 0.6]
    }, {text: "取消", region: [0, device.height * 0.4, device.width, device.height * 0.6]}], inputton);
    if (下载弹窗页面.success) {
        utils.log("出现安装弹窗");
        var 下载弹窗按钮 = 下载弹窗页面.rigion.find((item) =>
            item.text.includes("取消")
        ).center;
        click(下载弹窗按钮[0], 下载弹窗按钮[1]);
        sleep(500);
        return true;
    }
}

/**
 *
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolofind(yoloName, labels, region, config) {
    config = config || {}
    region = region || [0, 0, $device.width, $device.height];
    var bbox = YOLO.detect(captureScreen(), config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName || '2')
    var filterBbox = bbox.filter((e) => {
        var x = e.x1 + (e.x2 - e.x1) / 2;
        var y = e.y1 + (e.y2 - e.y1) / 2;
        return (
            labels.includes(e.label) &&
            x > region[0] &&
            x < region[2] &&
            y > region[1] &&
            y < region[3]
        );
    });
    if (filterBbox.length === 0) {
        return null;
    }
    return filterBbox
}

/**
 * 根据关键词配置和 OCR 结果，检测匹配的文本及其位置信息。
 * 支持精准匹配、模糊匹配和正则匹配，并可限制最大匹配次数（count）。
 *
 * @param {Array<Object>} wordConfigs - 关键词配置数组，每个配置对象支持以下属性：
 *   @param {string|RegExp} word - 要匹配的关键词或正则表达式。
 *   @param {Array<number>} [region] - 限制匹配文本的中心点必须在此区域内 [x1, y1, x2, y2]。
 *   @param {boolean} [enabled=true] - 是否启用该关键词配置，false 时跳过。
 *   @param {boolean} [isExact=false] - 是否进行精准匹配，默认 false 表示模糊匹配。
 *   @param {number} [count=Infinity] - 最多匹配次数，超过则忽略。
 *
 * @param {Array<Object>} ocrResult - OCR 识别结果数组，每项应包含：
 *   @param {string} text - 识别出的文本内容。
 *   @param {Array<number>} center - 文本中心点坐标 [x, y]。
 *   @param {Array<number>} [region] - 文本区域（可选）。
 *
 * @param {Object} matchCounts - 外部状态对象，用于记录每个关键词已匹配次数（建议持久化）。
 *
 * @returns {Array<Object|null>} 返回与 wordConfigs 一一对应的结果数组。
 */

function detectWordsWithRegion(wordConfigs, ocrResult, matchCounts) {
    if (!ocrResult || !ocrResult.length) return [];
    matchCounts = matchCounts || {};
    var screenWidth = (typeof device !== 'undefined' && device.width) ? device.width : 1080;
    var screenHeight = (typeof device !== 'undefined' && device.height) ? device.height : 1920;
    var centerX = screenWidth / 2;
    var centerY = screenHeight / 2;

    var results = [];

    for (var i = 0; i < wordConfigs.length; i++) {
        var config = wordConfigs[i];
        if (!config || config.enabled === false) {
            results.push(null);
            continue;
        }

        var word = config.word;
        var wordKey = String(word); // 用于 matchCounts 记录
        var maxCount = config.count != null ? config.count : Infinity;
        var currentCount = matchCounts[wordKey] || 0;

        // 已达最大匹配次数，跳过
        if (currentCount >= maxCount) {
            results.push(null);
            continue;
        }

        var region = config.region || [0, 0, screenWidth, screenHeight];
        var precise = config.isExact === true;
        var isRegex = word instanceof RegExp;
        var regex = isRegex ? word : null;

        // 过滤符合条件的 OCR 项
        var matched = ocrResult.filter(function (item) {
            var text = item.text;
            var cx = item.center[0];
            var cy = item.center[1];
            var match;

            if (isRegex) {
                match = regex.test(text);
            } else if (precise) {
                match = text === word;
            } else {
                match = text.toLowerCase().includes(String(word).toLowerCase());
            }

            return match &&
                cx >= region[0] && cx <= region[2] &&
                cy >= region[1] && cy <= region[3];
        });

        // 按距离中心点排序
        matched.sort(function (a, b) {
            function distSquared(item) {
                var dx = item.center[0] - centerX;
                var dy = item.center[1] - centerY;
                return dx * dx + dy * dy;
            }

            return distSquared(a) - distSquared(b);
        });

        if (matched.length > 0) {
            var m = matched[0];

            // 匹配成功，更新计数
            matchCounts[wordKey] = currentCount + 1;

            results.push({
                word: word,
                text: m.text,
                x: m.center[0],
                y: m.center[1],
                region: m.region || region
            });
        } else {
            results.push(null);
        }
    }

    return results;
}

/**
 * 从指定起点开始模拟滑动操作
 * @param {number} x1 - 起点X坐标
 * @param {number} y1 - 起点Y坐标
 * @param {"up"|"down"|"left"|"right"} direction - 滑动方向
 * @param {number} [distance=300] - 滑动距离
 * @param {number} [step=15] - 滑动步数
 * @returns {boolean} 滑动是否成功
 */
const swipeFromStart = function (x1, y1, direction, distance, step) {
    step = step || 15;
    distance = distance || 300;

    let x2 = x1, y2 = y1;
    direction = direction.toLowerCase();

    switch (direction) {
        case 'up':
            y2 -= distance;
            break;
        case 'down':
            y2 += distance;
            break;
        case 'left':
            x2 -= distance;
            break;
        case 'right':
            x2 += distance;
            break;
        default:
            return false;
    }

    const points = [];
    for (let i = 0; i < step; i++) {
        let t = i / step;
        points.push([
            x1 + (x2 - x1) * t,
            y1 + (y2 - y1) * t
        ]);
    }

    if (isRoot && root) {
        root.rootSwipe(x1, y1, x2, y2, 500)
    } else if (HID) {
        HID.mouseDown(x1, y1, 1);
        points.slice(1).forEach(([x, y]) => HID.mouseMove(x, y, 1));
        HID.mouseUp(1);
    }
    return true;
}


const test = function () {
    // 加载 OCR 插件
    let ppOCR = $plugins.load("com.daowuya.ppocrv3");

    if (!ppOCR) {
        utils.log("OCR 插件加载失败");
        return false;
    }
    sleep(3000)
    // 获取 OCR 数据
    let inputton = fetchOCRData();
    if (!inputton) {
        utils.log("OCR 数据提取失败");
        return false;
    }

    // 查找文本
    var 领取奖励 = findWordInRegion("领取奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
    var 坚持退出 = findWordInRegion("坚持退出", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
    // 查找 "最高...金币" 的文本并提取数字部分
    var 金币 = findWordInRegion(/\d+/, inputton, 0, device.height * 0.4, device.width, device.height * 0.7);
    utils.log(`金币:${金币}`)
    if (领取奖励 && 金币 && 金币.text > 1000) {
        // 如果匹配成功且金币数大于1000，则执行领取奖励操作
        sleep(500);
        utils.log("领取奖励");
        return true;
    } else if (坚持退出) {
        // 如果没有匹配到金币信息，或金币小于1000，执行退出操作
        sleep(500);
        utils.log("坚持退出");
        return true;
    }

    return false;
};


module.exports = appRun;
// module.exports = test;
