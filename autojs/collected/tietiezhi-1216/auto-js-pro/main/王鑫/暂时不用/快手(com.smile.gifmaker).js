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
        "key": "ks_rw_list",
        "default": [
            "ks_qiandao",
            "ks_kaibaoxiang",
            "ks_kanshipin",
            "ks_lingjinbi",
            "ks_guangjie",
            "ks_kanguanggao",
            "ks_lingfanbu",
            "ks_dianzan",
            "ks_zhibo"
        ],
        "options": [
            {
                "value": "ks_qiandao",
                "label": "签到"
            },
            {
                "value": "ks_kaibaoxiang",
                "label": "开宝箱"
            },
            {
                "value": "ks_kanshipin",
                "label": "看视频"
            },
            {
                "value": "ks_lingjinbi",
                "label": "领金币"
            },
            {
                "value": "ks_guangjie",
                "label": "逛街"
            },
            {
                "value": "ks_kanguanggao",
                "label": "看广告"
            },
            {
                "value": "ks_lingfanbu",
                "label": "领饭补"
            },
            {
                "value": "ks_dianzan",
                "label": "点赞任务"
            },
            {
                "value": "ks_zhibo",
                "label": "看直播"
            }
        ]
    },
    {
        "label": "刷视频时间（分钟）",
        "type": "number",
        "key": "ks_kanshiping_min",
        "default": 16
    }
]
// @configuration_end
/* ********************************************************************************************** */

/* 必须：初始化所有工具 */
var { tools, findWordsappoint, detectKeywords, hidClickFirst, getAllOcrWords, clearAll, ocrClick, ocrWord, swipe, init } = require("../../modules/dev/wx");
var { utils, storage } = tools;

/* 必须：初始化创建存储系统 */
const config = storage.get("config", {});
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 180; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "快手";
const APP_LABEL = "快手";
const APP_PACKAGE_NAME = "com.smile.gifmaker";

// 获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
    ks_qiandao: "signIn",
    ks_kaibaoxiang: "openBox",
    ks_kanshipin: "watchVideo",
    ks_lingjinbi: "gold",
    ks_guangjie: "shopping",
    ks_kanguanggao: "bigReward",
    ks_lingfanbu: "subsidy",
    ks_dianzan: "upvote",
    ks_zhibo: "sinatv"
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
    const taskStatus = {
        signIn: false,
        openBox: false,
        watchVideo: false,
        gold: false,
        shopping: false,
        bigReward: false,
        subsidy: false,
        upvote: false,
        sinatv: false
    };

    if (!config.ks_rw_list || config.ks_rw_list.length === 0) {
        return taskStatus;
    }

    return Object.fromEntries(
        Object.entries(TASK_MAPPING).map(([configKey, taskKey]) => [
            taskKey,
            !config.ks_rw_list.includes(configKey)
        ])
    );
}

// ============================================基础函数========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    sleep(random(2000, 3000));
    detectKeywords(["始终允许打开", "确定", "关闭应用", "始终打开"], false);
    detectKeywords(["允许", "始终允许", "打开"], true);
    sleep(random(7000, 8000));
    detectKeywords(["同意并继续"], true);
}

function autoClickButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height);
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
    return false;
}
function findButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height * 0.2);
    if (btn) {
        utils.log("已找到按钮: " + buttonText);
        return true;
    }
    return false;
}
function findsButton(buttonText) {
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        utils.log("已找到按钮: " + buttonText);
        return true;
    }
    return false;
}
function sinatvButton(buttonText) {
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height);
    if (btn) {
        click(btn.x, btn.y + 1000, random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true;
    }
    return false;
}

function watchAd() {
    for (let i = 0; i < 30; i++) {
        sleep(1000);
        if (findButton("已成功领取")) {
            back();
            sleep(1000);
            break;
        }
    }
    if (autoClickButton("领取奖励")) {
        for (let i = 0; i < 30; i++) {
            sleep(1000);
            if (findButton("已成功领取")) {
                back();
                sleep(1000);
                break;
            }
        }
    }
    else if (findsButton("领取额外金币")) {
        sleep(500);
        hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
    }
    else {
        autoClickButton("放弃奖励");
    }
    hidClickFirst("2", ["X"], [0, device.height * 0.2, device.width, device.height]);
    sleep(random(1000, 2000));
}

function 弹窗处理(result) {
    if (ocrWord("分享给朋友", false, null, result)) {
        sleep(500);
        click(device.width / 2, device.height * 0.3);
    }
    else if (ocrWord("立即开启", false, null, result) || ocrWord("开启快手时默认静音", false, null, result) || ocrWord("每日打卡白拿好礼", false, null, result)) {
        sleep(500);
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }
    else if (ocrWord("直播不错过", false, null, result)) {
        sleep(500);
        ocrClick("忽略", true, null, result)
    }
}
function taskCenter() {
    let redPacket = images.findMultiColors(captureScreen(), "#ff0037", [[27, 2, "#ff0038"], [-4, 37, "#ff2532"], [27, 33, "#ff003d"], [12, 9, "#fff6af"], [-7, 13, "#ffd28f"], [9, 19, "#f88d38"], [29, 14, "#ffc47c"], [12, 16, "#ee5303"], [18, 20, "#ffae59"]], { threshold: [26] });
    let redPacket1 = images.findMultiColors(captureScreen(), "#ff5647", [[33, 0, "#ff493d"], [37, 47, "#ff234b"], [-13, 50, "#fe2740"], [8, 15, "#fffffe"], [-20, 23, "#fbe1bd"], [36, 23, "#ebb17a"]], { threshold: [26] });
    let redPacket2 = images.findMultiColors(captureScreen(), "#fe0036", [[18, 13, "#fff5ad"], [17, 24, "#e65100"], [50, 19, "#fece84"], [6, 32, "#ffd37c"]], { threshold: [26] });

    if (redPacket) {
        click(redPacket.x + random(-10, 10), redPacket.y + random(-10, 10));
        utils.log("进入任务中心");
        return true; // 添加返回值
    }
    else if (redPacket1) {
        click(redPacket1.x + random(-10, 10), redPacket1.y + random(-10, 10));
        utils.log("进入任务中心");
        return true; // 添加返回值
    }
    else if (redPacket2) {
        click(redPacket2.x + random(-10, 10), redPacket2.y + random(-10, 10));
        utils.log("进入任务中心");
        return true; // 添加返回值
    }
    return false;
}
// ========================================主函数============================================
function main() {
    init();
    let retryCount = 0;
    const maxRetries = 30;
    const MAX_RUNNING_TIME = duration * 60 * 1000;
    utils.log(tools.root.isRooted() ? "已获取root权限" : "未获取root权限");
    utils.log(`脚本将持续运行 ${duration} 分钟`);

    // 初始化任务完成状态
    const completedTasks = initCompletedTasks();
    const selectedTasks = config.ks_rw_list || [];

    // 获取任务配置选项
    const taskOptions = [
        { value: "ks_qiandao", label: "签到" },
        { value: "ks_kaibaoxiang", label: "开宝箱" },
        { value: "ks_kanshipin", label: "看视频" },
        { value: "ks_guangjie", label: "逛街" },
        { value: "ks_kanguanggao", label: "看广告" },
        { value: "ks_lingfanbu", label: "领饭补" },
        { value: "ks_dianzan", label: "点赞任务" },
        { value: "ks_zhibo", label: "看直播" },
        { value: "ks_lingjinbi", label: "领金币" }
    ];

    const selectedLabels = selectedTasks.map(task => {
        const taskConfig = taskOptions.find(option => option.value === task);
        return taskConfig ? taskConfig.label : task;
    }).join('、');
    utils.log("任务配置：" + selectedLabels);

    openApp();
    taskCenter();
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
            return;
        }

        if (storage.get("reset", false)) {
            let runtimes = storage.get("runtimes", {});
            runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
            storage.put("runtimes", runtimes);
            utils.log(`配置更新，强制结束脚本`);
            clearAll();
            return;
        }

        // 进入任务页面
        for (let i = 0; i <= 5; i++) {
            sleep(1000);
            let result = getAllOcrWords();
            if (ocrWord("金币", false, [0, 0, device.width, device.height * 0.4], result) && ocrWord("现金", false, [0, 0, device.width, device.height * 0.4], result)) {
                break;
            } else if (ocrWord("登录", false, [0, 0, device.width, device.height * 0.4], result)) {
                utils.log("未登录");
                utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                clearAll();
                return;
            } else {
                弹窗处理(result);
                sleep(500);
                taskCenter();
                sleep(random(7000, 8000));
            }
        }

        if (!findButton("金币") && !findButton("现金")) {
            utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
            clearAll();
            launchPackage(APP_PACKAGE_NAME);
        } else {
            // 执行任务
            let result = getAllOcrWords();
            弹窗处理(result);

            if (!completedTasks.signIn && ocrClick("立即签到", true, null, result)) {
                sleep(random(1000, 2000));
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            }
            else if (!completedTasks.openBox && ocrClick("点可领", false, null, result)) {
                sleep(random(2000, 3000));
                if (autoClickButton("去看广告得最高")) {
                    watchAd();
                }
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                sleep(random(1000, 2000));
                autoClickButton("详情");
            }
            else if (!completedTasks.watchVideo && ocrClick("看视频赚金币", false, null, result)) {
                let StartTime = Date.now();
                let END_TIME = (config.ks_kanshiping_min || 1) * 60 * 1000;
                utils.log("开始刷视频");

                sleep(1000);
                if (findsButton("看视频赚金币")) {
                    hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                    autoClickButton("看视频赚金币");
                }

                while (Date.now() - StartTime < END_TIME) {
                    sleep(random(10000, 20000));
                    let result = getAllOcrWords();
                    弹窗处理(result);
                    swipe("up");
                    utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
                }
                taskCenter();
                sleep(random(3000, 4000));
                completedTasks.watchVideo = true;
            }
            else if (!completedTasks.gold && ocrClick("立即领取", false, null, result)) {
                sleep(random(1000, 2000));
                autoClickButton("继续赚钱");
            }
            else if (!completedTasks.shopping && ocrClick("去逛街", false, null, result)) {
                sleep(random(6000, 7000));
                autoClickButton("点击领取");
                sleep(random(1000, 2000));
                back();
                sleep(random(1000, 2000));
                autoClickButton("放弃");
                sleep(random(1000, 2000));
                autoClickButton("详情");
                completedTasks.shopping = true;
            }

            else if (!completedTasks.bigReward && ocrWord("看广告得金币", false, null, result)) {
                for (let i = 0; i < 10; i++) {
                    sleep(1000);
                    if (autoClickButton("看广告得金币")) {
                        sleep(random(6000, 7000));
                        if (ocrWord("看广告得金币", false, null, getAllOcrWords())) {
                            break;
                        } else {
                            watchAd();
                        }
                    }
                    if (i == 9) {
                        autoClickButton("详情");
                    }
                }
                completedTasks.bigReward = true;
            }

            else if (!completedTasks.subsidy && ocrClick("到饭点领饭补", false, null, result)) {
                sleep(random(1000, 2000));
                if (autoClickButton("待补签")) {
                    watchAd();
                }
                sleep(random(1000, 2000));
                autoClickButton("领取饭补");
                sleep(random(1000, 2000));
                back();
                sleep(random(1000, 2000));
                autoClickButton("详情");
                completedTasks.subsidy = true;
            }

            else if (!completedTasks.upvote && ocrClick("去点赞", true, null, result)) {
                sleep(random(4000, 5000));
                doubleClick(device.width / 2, device.height / 2);
                sleep(random(1000, 2000));
                taskCenter();
                sleep(random(3000, 4000));
                completedTasks.upvote = true;
            }

            else if (!completedTasks.sinatv && ocrClick("看直播得金币", false, null, result)) {
                for (let i = 0; i < 2; i++) {
                    sleep(random(4000, 5000));
                    if (sinatvButton("规则")) {
                        for (let i = 0; i < 20; i++) {
                            sleep(random(1000, 2000));
                            let button = ocrWord("已领取", true, [device.width * 0.7, 0, device.width * 0.3, device.height * 0.4])
                            if (button) {
                                back();
                                sleep(random(1000, 2000));
                                autoClickButton("退出") || autoClickButton("放弃奖励");
                                break;
                            }
                            if (findsButton("账号安全")) {
                                back();
                                sleep(random(1000, 2000));
                                autoClickButton("退出") || autoClickButton("放弃奖励");
                                break;
                            }
                            if (i == 19 && !button) {
                                back();
                                sleep(random(1000, 2000));
                                autoClickButton("退出") || autoClickButton("放弃奖励");
                            }
                        }
                    }
                    sleep(random(2000, 3000));
                    swipe("up");
                    sleep(random(1000, 2000));
                }
                back();
                back();
                sleep(random(1000, 2000));
                autoClickButton("仍要退出");
                sleep(random(1000, 2000));
                autoClickButton("详情");
                completedTasks.sinatv = true;
            }
            else {
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                if (findsButton("金币购划算") || findsButton("去看更多好物")) {
                    autoClickButton("详情");
                } else {
                    swipe("up");
                }
            }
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
// function main() {
//     init();
//     taskCenter();
// }

module.exports = main;