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
        "key": "sq_rw_list",
        "default": [
            "sq_novel",
            "sq_subscribe",
            "sq_punchCard",
            "sq_sign",
            "sq_double",
            "sq_watchAd",
            "sq_award",
            "sq_openBox"
        ],
        "options": [
            {
                "value": "sq_novel",
                "label": "阅读小说"
            },
            {
                "value": "sq_subscribe",
                "label": "预约领金币"
            },
            {
                "value": "sq_punchCard",
                "label": "打卡任务"
            },
            {
                "value": "sq_sign",
                "label": "签到任务"
            },
            {
                "value": "sq_openBox",
                "label": "开宝箱"
            },
            {
                "value": "sq_watchAd",
                "label": "看广告"
            },
            {
                "value": "sq_award",
                "label": "阅读奖励"
            },
            {
                "value": "sq_double",
                "label": "加倍收取"
            }
        ]
    },
    {
        "label": "阅读时长(分钟)",
        "type": "number",
        "key": "sq_read_min",
        "default": 5
    }
]
// @configuration_end
/* ********************************************************************************************** */

/* 必须：初始化所有工具 */
var { tools, watchAd, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, ocrClick, ocrWord, swipe, init } = require("../../modules/dev/wx");
var { utils, storage } = tools;
var {wx} =  require("../../modules/dev/wx");
/* 必须：初始化创建存储系统 */
const config = storage.get("config", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 60; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "书旗小说";
const APP_LABEL = "书旗小说";
const APP_PACKAGE_NAME = "com.shuqi.controller";

// 获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
    sq_novel: "novel",
    sq_subscribe: "subscribe",
    sq_punchCard: "punchCard",
    sq_sign: "sign",
    sq_double: "double",
    sq_watchAd: "watchAd",
    sq_award: "award",
    sq_openBox: "openBox"
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
    const taskStatus = {
        novel: false,
        subscribe: false,
        punchCard: false,
        sign: false,
        double: false,
        watchAd: false,
        award: false,
        openBox: false
    };

    if (!config.sq_rw_list || config.sq_rw_list.length === 0) {
        return taskStatus;
    }

    return Object.fromEntries(
        Object.entries(TASK_MAPPING).map(([configKey, taskKey]) => [
            taskKey,
            !config.sq_rw_list.includes(configKey)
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
    detectKeywords(["同意并继续"], true);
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
function daohangButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, device.height * 0.9, device.width, device.height);
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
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
function slideButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height * 0.1);
    if (btn) {
        click(btn.x, btn.y + 70);
        // utils.log("已点击按钮: " + buttonText);
        return true;
    }
    // utils.log("未找到按钮: " + buttonText);
    return false;
}
// ========================================登录============================================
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
        detectKeywords(["同意并继续"], true);
        sleep(random(15000, 16000));
        detectKeywords(["跳过", "我知道了"], true);
        sleep(random(1000, 2000));
        daohangButton("我的");
        sleep(random(2000, 3000));
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        sleep(random(1000, 2000));

        if (autoClickButton("点击登录")) {
            sleep(random(2000, 3000));
            let result = getAllOcrWords([0, 0, device.width, device.height]);
            let readed_and_allow = result.find((res) =>
                res.text.includes("已阅读并同意")
            );
            if (readed_and_allow) {
                click(
                    ~~(readed_and_allow.bounds.left + 20),
                    ~~((readed_and_allow.bounds.top + readed_and_allow.bounds.bottom) / 2)
                );
            }
            sleep(random(1000, 2000));
            registerButton("微信登录");
            sleep(random(7000, 8000));
            click(device.width / 2, device.height * 0.77);
            autoClickButton("允许");
            sleep(random(5000, 6000));
        }

        if (findButton("粉丝") && !findButton("点击登录")) {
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
function main() {
    init();
    let retryCount = 0;
    const maxRetries = 50;
    const MAX_RUNNING_TIME = duration * 60 * 1000;
    utils.log(tools.root.isRooted() ? "已获取root权限" : "未获取root权限");
    utils.log(`脚本将持续运行 ${duration} 分钟`);

    // 初始化任务完成状态
    const completedTasks = initCompletedTasks();
    const selectedTasks = config.sq_rw_list || [];

    // 获取任务配置选项
    const taskOptions = [
        { value: "sq_novel", label: "阅读小说" },
        { value: "sq_subscribe", label: "预约领金币" },
        { value: "sq_punchCard", label: "打卡任务" },
        { value: "sq_sign", label: "签到任务" },
        { value: "sq_openBox", label: "开宝箱" },
        { value: "sq_watchAd", label: "看广告" },
        { value: "sq_award", label: "阅读奖励" },
        { value: "sq_double", label: "加倍收取" }
    ];

    const selectedLabels = selectedTasks.map(task => {
        const taskConfig = taskOptions.find(option => option.value === task);
        return taskConfig ? taskConfig.label : task;
    }).join('、');
    utils.log("任务配置：" + selectedLabels);

    if (!register()) {
        utils.log("登录失败，结束脚本");
        clearAll();
        return;
    }

    while (retryCount < maxRetries) {
        retryCount++;

        // 检查退出条件
        if (!tools.root.isRooted() && !tools.HID.deviceState()) {
            utils.log(`HID失效，退出脚本`);
            return;
        }

        if (Date.now() - START_TIME >= MAX_RUNNING_TIME) {
            utils.log(`${duration}分钟到，强制结束脚本`);
            clearAll();
            break;
        }

        if (storage.get("reset", false)) {
            let runtimes = storage.get("runtimes", {});
            runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
            storage.put("runtimes", runtimes);
            utils.log(`配置更新，强制结束脚本`);
            clearAll();
            break;
        }

        // 检查界面状态
        for (let i = 0; i < 5; i++) {
            sleep(1000);
            if (findButton("金币乐园") || findButton("福利中心")) {
                break;
            } else {
                daohangButton("福利");
                sleep(random(5000, 6000));
            }
            if (i == 4) {
                utils.log("未进入福利界面");
                utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                clearAll();
                openApp();
            }
        }

        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);

        // 执行任务
        let result = getAllOcrWords();

        if (!completedTasks.sign && ocrClick("去签到", true, null, result)) {
            sleep(random(3000, 4000));
            autoClickButton("立即签到");
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            daohangButton("福利");
            sleep(random(1000, 2000));
            completedTasks.sign = true;
        }

        else if (!completedTasks.openBox && ocrClick("开宝箱得金币", false, null, result)) {
            sleep(random(1000, 2000));
            if (autoClickButton("翻倍")) {
                watchAd({
                    APP_PACKAGE_NAME: APP_PACKAGE_NAME
                });
            }
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            sleep(random(1000, 2000));
            daohangButton("福利");
            sleep(random(1000, 2000));

        }

        else if (!completedTasks.subscribe && ocrClick("预约领金币", false, null, result) || ocrClick("一键领预约金币", false, null, result)) {
            sleep(random(2000, 3000));
            if (autoClickButton("领取金币")) {
                sleep(random(2000, 3000));
                autoClickButton("开心收下");
                sleep(random(2000, 3000));
            }
            autoClickButton("预约明日领取");
            sleep(random(1000, 2000));
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            back();
            daohangButton("福利");
            sleep(random(1000, 2000));
            completedTasks.subscribe = true;
        }

        else if (!completedTasks.punchCard && ocrClick("去打卡", true, null, result)) {
            sleep(random(1000, 2000));
            autoClickButton("立即打卡");
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            daohangButton("福利");
            sleep(random(1000, 2000));
            completedTasks.punchCard = true;
        }

        else if (!completedTasks.novel && ocrClick("书城", true, null, result)) {
            sleep(random(1000, 2000));
            if (novelButton("推荐榜")) {
                sleep(random(1000, 2000));
                let StartTime = Date.now();
                let END_TIME = (config.sq_read_min || 5) * 60 * 1000;
                while (Date.now() - StartTime < END_TIME) {
                    slideButton("金币") || slideButton("听书");
                    sleep(random(10000, 15000));
                    detectKeywords(["不再提示", "我知道了"], true);
                    utils.log(`已阅读 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
                }
                back();
                detectKeywords(["下次再说"], true);
            }

            daohangButton("福利");
            sleep(random(1000, 2000));
            completedTasks.novel = true;
        }

        else if (!completedTasks.award && ocrClick("立即领取", true, null, result)) {
            daohangButton("福利");
            sleep(random(1000, 2000));
        }

        else if (!completedTasks.watchAd && ocrClick("去观看", true, null, result)) {
            watchAd({
                APP_PACKAGE_NAME: APP_PACKAGE_NAME
            });
            if (!daohangButton("福利")) {
                autoClickButton("跳过");
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            }
        }

        else if (!completedTasks.double && ocrClick("一键收金币", false, null, result) || ocrClick("加倍收取", false, null, result)) {
            sleep(random(1000, 2000));
            autoClickButton("放弃机会收取");
        }
        else {
            // 默认操作
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            swipe("up");
        }
    }
    utils.log("脚本执行完毕");
    clearAll();
}
// function main() {
//     init();
//     ocrClick("一键收金币", false, null, getAllOcrWords())

// }
module.exports = main;