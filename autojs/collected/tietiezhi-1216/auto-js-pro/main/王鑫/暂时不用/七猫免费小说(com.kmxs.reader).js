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
        "label": "任务配置",
        "type": "checkbox",
        "key": "qm_rw_list",
        "default": [
            "qm_newcomer",
            "qm_watchVideo",
            "qm_gold",
            "qm_novel",
            "qm_store",
            "qm_subsidy",
            "qm_subscribe",
            "qm_openBox"
        ],
        "options": [
            {
                "value": "qm_openBox",
                "label": "开宝箱"
            },
            {
                "value": "qm_newcomer",
                "label": "新人7天登录礼"
            },
            {
                "value": "qm_watchVideo",
                "label": "看小视频赚金币"
            },
            {
                "value": "qm_gold",
                "label": "更多金币"
            },
            {
                "value": "qm_novel",
                "label": "阅读小说"
            },
            {
                "value": "qm_store",
                "label": "福利商城"
            },
            {
                "value": "qm_subsidy",
                "label": "吃饭补贴"
            },
            {
                "value": "qm_subscribe",
                "label": "预约领金币"
            }
        ]
    },
    {
        "label": "阅读时长(分钟)",
        "type": "number",
        "key": "qm_read_min",
        "default": 5
    }
]
// @configuration_end
/* ********************************************************************************************** */

/* 必须：初始化所有工具 */
var { tools, watchAd, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, ocrClick, ocrWord, swipe, init } = require("../../modules/dev/wx");
var { utils, storage } = tools;

/* 必须：初始化创建存储系统 */
const config = storage.get("config", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 60; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "七猫免费小说";
const APP_LABEL = "七猫免费小说";
const APP_PACKAGE_NAME = "com.kmxs.reader";

// 获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
    qm_newcomer: "newcomer",
    qm_watchVideo: "watchVideo",
    qm_gold: "gold",
    qm_novel: "novel",
    qm_store: "store",
    qm_subsidy: "subsidy",
    qm_subscribe: "subscribe",
    qm_openBox: "openBox"
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
    const taskStatus = {
        newcomer: false,
        watchVideo: false,
        gold: false,
        novel: false,
        store: false,
        subsidy: false,
        subscribe: false,
        openBox: false
    };

    if (!config.qm_rw_list || config.qm_rw_list.length === 0) {
        return taskStatus;
    }

    return Object.fromEntries(
        Object.entries(TASK_MAPPING).map(([configKey, taskKey]) => [
            taskKey,
            !config.qm_rw_list.includes(configKey)
        ])
    );
}

// ============================================基础函数========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    detectKeywords(["始终允许打开", "确定", "关闭应用", "允许"], false);
    detectKeywords(["允许", "始终允许", "打开"], true);
    sleep(random(10000, 11000));
    detectKeywords(["同意"], true);
}

function autoClickButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height);
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
    utils.log("未找到按钮: " + buttonText);
    return false;
}

function findButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height * 0.4);
    if (btn) {
        utils.log("已找到按钮: " + buttonText);
        return true;
    }
    return false;
}

function daohangButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, device.height * 0.9, device.width, device.height);
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
    return false;
}

function novelButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height / 2);
    if (btn) {
        click(btn.x, btn.y + 200);
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
    utils.log("未找到按钮: " + buttonText);
    return false;
}

function registerButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height);
    if (btn) {
        click(btn.x + random(-10, 10), btn.y - 100, random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
    utils.log("未找到按钮: " + buttonText);
    return false;
}

// ========================================任务函数============================================
function register() {
    const MAX_LOGIN_ATTEMPTS = 2;
    let loginAttempts = 0;

    while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
        loginAttempts++;
        utils.log(`第 ${loginAttempts} 次尝试登录`);
        launchPackage(APP_PACKAGE_NAME);
        sleep(random(4000, 5000));
        detectKeywords(["始终允许打开", "确定", "关闭应用", "始终打开"], false);
        detectKeywords(["允许", "始终允许", "打开"], true);
        sleep(random(2000, 3000));
        detectKeywords(["同意"], true);
        sleep(random(15000, 16000));
        detectKeywords(["跳过", "我知道了"], true);
        daohangButton("我的");
        sleep(random(2000, 3000));
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        sleep(random(1000, 2000));
        if (autoClickButton("点击登录")) {
            sleep(random(2000, 3000));
            registerButton("微信登录");
            sleep(random(1000, 2000));
            detectKeywords(["同意"], true);
            sleep(random(7000, 8000));
            click(device.width / 2, device.height * 0.77);
            autoClickButton("允许");
            sleep(random(5000, 6000));
        }

        if (findButton("粉丝") && !findButton("游客")) {
            utils.log("登录成功！");
            return true;
        } else {
            utils.log("登录失败！");
            utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
            clearAll();
        }
    }
    utils.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
    return false;
}
// ========================================主函数============================================
// function main() {
//     init();
//     let retryCount = 0;
//     const maxRetries = 20;
//     const MAX_RUNNING_TIME = duration * 60 * 1000;
//     utils.log(tools.root.isRooted() ? "已获取root权限" : "未获取root权限");
//     utils.log(`脚本将持续运行 ${duration} 分钟`);

//     // 初始化任务完成状态
//     const completedTasks = initCompletedTasks();
//     const selectedTasks = config.qm_rw_list || [];

//     // 获取任务配置选项
//     const taskOptions = [
//         { value: "qm_newcomer", label: "新人7天登录礼" },
//         { value: "qm_watchVideo", label: "看小视频赚金币" },
//         { value: "qm_gold", label: "更多金币" },
//         { value: "qm_novel", label: "阅读小说" },
//         { value: "qm_store", label: "福利商城" },
//         { value: "qm_subsidy", label: "吃饭补贴" },
//         { value: "qm_subscribe", label: "预约领金币" },
//         { value: "qm_openBox", label: "开宝箱得金币" }
//     ];

//     const selectedLabels = selectedTasks.map(task => {
//         const taskConfig = taskOptions.find(option => option.value === task);
//         return taskConfig ? taskConfig.label : task;
//     }).join('、');
//     utils.log("任务配置：" + selectedLabels);

//     if (!register()) {
//         utils.log("登录失败，结束脚本");
//         return;
//     }

//     while (retryCount < maxRetries) {
//         retryCount++;

//         // 检查退出条件
//         if (!tools.root.isRooted() && !tools.HID.deviceState()) {
//             utils.log(`HID失效，退出脚本`);
//             return;
//         }

//         if (Date.now() - START_TIME >= MAX_RUNNING_TIME) {
//             utils.log(`${duration}分钟到，强制结束脚本`);
//             clearAll();
//             break;
//         }

//         if (storage.get("reset", false)) {
//             let runtimes = storage.get("runtimes", {});
//             runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
//             storage.put("runtimes", runtimes);
//             utils.log(`配置更新，强制结束脚本`);
//             clearAll();
//             break;
//         }

//         // 检查登录状态
//         for (let i = 0; i <= 5; i++) {
//             sleep(1000);
//             if (findButton("福利中心")) {
//                 break;
//             } else {
//                 hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//                 back();
//                 daohangButton("福利");
//                 sleep(random(7000, 8000));
//                 if (i == 5 && !findButton("福利中心")) {
//                     utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
//                     clearAll();
//                     openApp();
//                 }
//             }
//         }

//         hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);

//         // 执行任务
//         let result = getAllOcrWords();

//         if (!completedTasks.openBox && ocrClick("开宝箱得金币", false, null, result)) {
//             sleep(random(1000, 2000));
//             if (autoClickButton("看小视频再领")) {
//                 watchAd({
//                     APP_PACKAGE_NAME: APP_PACKAGE_NAME
//                 });
//             }
//             if (autoClickButton("看小视频最多再领")) {
//                 watchAd({
//                     APP_PACKAGE_NAME: APP_PACKAGE_NAME
//                 });
//             }
//             hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//             sleep(random(1000, 2000));
//         }
        
//         else if (!completedTasks.newcomer && ocrWord("新人7天登录礼", false, null, result)) {
//             autoClickButton("领金币");
//             sleep(random(1000, 2000));
//             hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//             completedTasks.newcomer = true;
//         }

//         else if (!completedTasks.watchVideo && ocrWord("看小视频赚金币", false, null, result)) {
//             for (let i = 0; i < 5; i++) {
//                 if (autoClickButton("看小视频赚金币")) {
//                     sleep(random(4000, 5000));
//                     watchAd({
//                         APP_PACKAGE_NAME: APP_PACKAGE_NAME
//                     });
//                 } else {
//                     daohangButton("福利");
//                 }
//                 sleep(random(1000, 2000));
//                 ocrClick("领金币", true, [device.width * 0.5, 0, device.width * 0.5, device.height]);
//                 sleep(random(1000, 2000));
//                 if (autoClickButton("看视频最高再领")) {
//                     sleep(random(4000, 5000));
//                     watchAd({
//                         APP_PACKAGE_NAME: APP_PACKAGE_NAME
//                     });
//                 }
//                 sleep(random(1000, 2000));
//             }
//             completedTasks.watchVideo = true;
//         }

//         else if (!completedTasks.gold && ocrClick("更多金币", false, null, result)) {
//             watchAd({
//                 APP_PACKAGE_NAME: APP_PACKAGE_NAME
//             });
//             completedTasks.gold = true;
//         }

//         else if (!completedTasks.novel && ocrClick("书城", true, null, result)) {
//             sleep(random(1000, 2000));
//             hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//             if (novelButton("全部")) {
//                 sleep(random(1000, 2000));
//                 let StartTime = Date.now();
//                 let END_TIME = (config.qm_read_min || 5) * 60 * 1000;
//                 while (Date.now() - StartTime < END_TIME) {
//                     swipe("left");
//                     launchPackage(APP_PACKAGE_NAME);
//                     sleep(random(10000, 15000));
//                     utils.log(`已阅读 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
//                 }
//                 back();
//             }
//             daohangButton("福利");
//             back();
//             completedTasks.novel = true;
//         }

//         else if (!completedTasks.store && ocrClick("福利商城", false, null, result)) {
//             sleep(random(4000, 5000));
//             autoClickButton("签到")
//             if (autoClickButton("福利商城")) {
//                 let StartTime = Date.now();
//                 let END_TIME = 11 * 60 * 1000;
//                 while (Date.now() - StartTime < END_TIME) {
//                     swipe("up");
//                     sleep(random(10000, 15000));
//                     if (ocrClick("领金币", false, null, getAllOcrWords())) {
//                         sleep(random(1000, 2000));
//                         hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//                     }
//                 }
//             }
//             autoClickButton("福利中心");
//             autoClickButton("福利中心");
//             completedTasks.store = true;
//         }

//         else if (!completedTasks.subsidy && ocrClick("吃饭补贴", false, null, result)) {
//             sleep(random(4000, 5000));
//             if (autoClickButton("看视频补领")) {
//                 watchAd({
//                     APP_PACKAGE_NAME: APP_PACKAGE_NAME
//                 });
//             }
//             sleep(random(1000, 2000));
//             autoClickButton("领取晚饭补贴");
//             sleep(random(1000, 2000));
//             if (autoClickButton("看小视频再领")) {
//                 watchAd({
//                     APP_PACKAGE_NAME: APP_PACKAGE_NAME
//                 });
//             }
//             back();
//             completedTasks.subsidy = true;
//         }

//         else if (!completedTasks.subscribe && ocrClick("预约领金币", false, null, result)) {
//             sleep(random(4000, 5000));
//             detectKeywords(["一键领取", "预约明天领取"], true);
//             sleep(random(1000, 2000));
//             hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//             back();
//             completedTasks.subscribe = true;
//         }
//         else {
//             // 默认操作
//             hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//             swipe("up");
//         }
//         // 检查所有任务是否完成
//         const allTasksCompleted = Object.keys(completedTasks)
//             .filter(task => completedTasks[task] === false)
//             .length === 0;

//         if (allTasksCompleted) {
//             utils.log("所有配置的任务都已完成");
//             clearAll();
//             return;
//         }

//     }

//     utils.log("脚本执行完毕");
//     clearAll();
// }
function main() {
    // init();
    let a = getAllOcrWords();
    console.log(a);
}
module.exports = main;