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
        "key": "ds_rw_list",
        "default": [
            "ds_watchVideo",
            "ds_sign",
            "ds_openBox",
            "ds_collectRewardTask"
        ],
        "options": [
            {
                "value": "ds_watchVideo",
                "label": "看视频"
            },
            {
                "value": "ds_sign",
                "label": "签到任务"
            },
            {
                "value": "ds_openBox",
                "label": "开宝箱"
            },
            {
                "value": "ds_collectRewardTask",
                "label": "领取奖励"
            }
        ]
    },
    {
        "label": "观看时长(分钟)",
        "type": "number",
        "key": "ds_watch_min",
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
const SCRIPT_NAME = "袋鼠点点短视频";
const APP_LABEL = "袋鼠点点短视频";
const APP_PACKAGE_NAME = "com.zhangyue.app.shortvideo";

// 获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
    ds_watchVideo: "watchVideo",
    ds_sign: "sign",
    ds_openBox: "openBox",
    ds_collectRewardTask: "collectRewardTask"
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
    const taskStatus = {
        watchVideo: false,
        sign: false,
        openBox: false,
        collectRewardTask: false
    };

    if (!config.ds_rw_list || config.ds_rw_list.length === 0) {
        return taskStatus;
    }

    return Object.fromEntries(
        Object.entries(TASK_MAPPING).map(([configKey, taskKey]) => [
            taskKey,
            !config.ds_rw_list.includes(configKey)
        ])
    );
}

// ============================================基础函数========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    detectKeywords(["始终允许打开", "确定", "关闭应用", "允许"], false);
    detectKeywords(["允许", "始终允许", "打开"], true);
    sleep(random(15000, 20000));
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
        detectKeywords(["同意并继续"], true);
        sleep(random(15000, 16000));
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        daohangButton("我");
        sleep(random(2000, 3000));

        if (autoClickButton("微信登录")) {
            sleep(random(1000, 2000));
            autoClickButton("同意并登录");
            sleep(random(7000, 8000));
            click(device.width / 2, device.height * 0.77);
            autoClickButton("允许");
            sleep(random(5000, 6000));
        }

        if (findButton("袋鼠号") && !findButton("微信登录")) {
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
    const selectedTasks = config.ds_rw_list || [];

    // 获取任务配置选项
    const taskOptions = [
        { value: "ds_watchVideo", label: "看视频" },
        { value: "ds_sign", label: "签到任务" },
        { value: "ds_openBox", label: "开宝箱" },
        { value: "ds_collectRewardTask", label: "领取奖励" }
    ];

    const selectedLabels = selectedTasks.map(task => {
        const taskConfig = taskOptions.find(option => option.value === task);
        return taskConfig ? taskConfig.label : task;
    }).join('、');
    utils.log("任务配置：" + selectedLabels);

    if (!register()) {
        utils.log("登录失败，结束脚本");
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
            if (daohangButton("赚现金")) {
                break;
            }
            if (i == 4 && !daohangButton("赚现金")) {
                utils.log("未进入赚现金界面");
                clearAll();
                openApp();
            }
        }

        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);

        // 执行任务
        let result = getAllOcrWords();

        if (!completedTasks.sign && ocrClick("签到", true, null, result)) {
            sleep(random(1000, 2000));
            autoClickButton("立即签到");
            sleep(random(1000, 2000));
            if (autoClickButton("看视频最高再得")) {
                sleep(random(4000, 5000));
                watchAd({
                    APP_PACKAGE_NAME: APP_PACKAGE_NAME
                });
                if (!daohangButton("赚现金")) {
                    autoClickButton("跳过");
                    hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                }
            }
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            completedTasks.sign = true;
        }

        else if (!completedTasks.collectRewardTask && ocrClick("立即领取", true, null, result)) {
            for (let i = 0; i < 2; i++) {
                if (autoClickButton("激励视频可领取")) {
                    sleep(random(4000, 5000));
                    watchAd({
                        APP_PACKAGE_NAME: APP_PACKAGE_NAME
                    });
                    if (!daohangButton("赚现金")) {
                        autoClickButton("跳过");
                        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                    }
                } else {
                    break;
                }
            }
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }

        else if (!completedTasks.openBox && ocrClick("开宝箱得金币", false, null, result)) {

            for (let i = 0; i < 10; i++) {
                sleep(random(1000, 2000));
                if (autoClickButton("看视频最高再得")) {
                    sleep(random(4000, 5000));
                    watchAd({
                        APP_PACKAGE_NAME: APP_PACKAGE_NAME
                    });
                }else{
                    break;
                }
            }

            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            sleep(random(1000, 2000));
        }

        else if (!completedTasks.watchVideo && ocrWord("看短视频赚金币", false, null, result)) {
            ocrClick("去看看", true, null);
            let StartTime = Date.now();
            let END_TIME = (config.ds_watch_min || 5) * 60 * 1000;
            utils.log("开始刷视频");

            while (Date.now() - StartTime < END_TIME) {
                sleep(random(10000, 20000));
                swipe("up");
                launchPackage(APP_PACKAGE_NAME);
                utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
            }
            daohangButton("赚现金");
            completedTasks.watchVideo = true;
        }
        else {
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            swipe("up");
        }
        // 检查所有任务是否完成
        const allTasksCompleted = Object.keys(completedTasks)
            .filter(task => completedTasks[task] === false)
            .length === 0;

        if (allTasksCompleted) {
            utils.log("所有配置的任务都已完成");
            clearAll();
            return;
        }
    }

    utils.log("脚本执行完毕");
    clearAll();
}

module.exports = main;