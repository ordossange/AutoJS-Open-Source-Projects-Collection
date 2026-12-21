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
        "key": "jrtt_lite_rw_list",
        "default": [
            "jrtt_lite_sign",
            "jrtt_lite_read",
            "jrtt_lite_novel",
            "jrtt_lite_box",
            "jrtt_lite_welfare",
            "jrtt_lite_subsidy",
            "jrtt_lite_playlet",
            "jrtt_lite_subscribe",
            "jrtt_lite_draw",
            "jrtt_lite_newcomer"
        ],
        "options": [
            {
                "value": "jrtt_lite_sign",
                "label": "签到"
            },
            {
                "value": "jrtt_lite_read",
                "label": "阅读文章"
            },
            {
                "value": "jrtt_lite_novel",
                "label": "看小说"
            },
            {
                "value": "jrtt_lite_box",
                "label": "开宝箱"
            },
            {
                "value": "jrtt_lite_draw",
                "label": "阅读奖励"
            },
            {
                "value": "jrtt_lite_newcomer",
                "label": "新人福利"
            },
            {
                "value": "jrtt_lite_welfare",
                "label": "领福利"
            },
            {
                "value": "jrtt_lite_subsidy",
                "label": "吃饭补贴"
            },
            {
                "value": "jrtt_lite_playlet",
                "label": "看短剧"
            },
            {
                "value": "jrtt_lite_subscribe",
                "label": "预约任务"
            }
        ]
    },
    {
        "label": "阅读时长(分钟)",
        "type": "number",
        "key": "jrtt_lite_read_min",
        "default": 5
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
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 60; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "今日头条极速版";
const APP_LABEL = "今日头条极速版";
const APP_PACKAGE_NAME = "com.ss.android.article.lite";

// 获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
    jrtt_lite_sign: "sign",
    jrtt_lite_read: "read",
    jrtt_lite_novel: "novel",
    jrtt_lite_box: "openBox",
    jrtt_lite_welfare: "welfare",
    jrtt_lite_subsidy: "subsidy",
    jrtt_lite_playlet: "playlet",
    jrtt_lite_subscribe: "subscribe",
    jrtt_lite_draw: "draw",
    jrtt_lite_newcomer: "newcomer"
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
    const taskStatus = {
        sign: false,
        read: false,
        novel: false,
        openBox: false,
        welfare: false,
        subsidy: false,
        playlet: false,
        subscribe: false,
        draw: false,
        newcomer: false
    };

    if (!config.jrtt_lite_rw_list || config.jrtt_lite_rw_list.length === 0) {
        return taskStatus;
    }

    return Object.fromEntries(
        Object.entries(TASK_MAPPING).map(([configKey, taskKey]) => [
            taskKey,
            !config.jrtt_lite_rw_list.includes(configKey)
        ])
    );
}

// ============================================基础函数========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    detectKeywords(["始终允许打开", "确定", "关闭应用", "始终打开"], false);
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
    const btn = findWordsappoint(buttonText, 0, 0, device.width, device.height * 0.3);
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

function watchAd() {
    for (let i = 0; i < 40; i++) {
        sleep(1000);
        if (findButton("领取成功")) {
            back();
            sleep(1000);
            break;
        }
    }
    for (let i = 0; i < 10; i++) {
        sleep(1000);
        if (findsButton("看视频再得")) {
            sleep(1000);
            let text = getAllOcrWords();
            // 查找包含"看视频再得"的文本
            let targetText = text.find(item => item.text.includes("看视频再得"));
            if (targetText) {
                // 使用正则表达式提取数字
                let coinMatch = targetText.text.match(/\d+/);
                if (coinMatch) {
                    let coinAmount = parseInt(coinMatch[0]);
                    // 判断金币数量是否大于1000
                    if (coinAmount > 1000) {
                        // 金币数量大于1000的处理逻辑
                        utils.log("发现高额金币数：" + coinAmount);
                        autoClickButton("看视频再得");
                        sleep(random(1000, 2000));
                        for (let i = 0; i < 40; i++) {
                            sleep(1000);
                            if (findButton("领取成功")) {
                                back();
                                sleep(1000);
                                break;
                            }
                        }
                    } else {
                        utils.log("发现金币数：" + coinAmount);
                        autoClickButton("坚持退出");
                        sleep(random(1000, 2000));
                        break;
                    }
                }
            }

        } else {
            break;
        }
    }
}
function 弹窗处理(result) {
    if (ocrWord("你可能感兴趣的人", false, null, result) || ocrWord("头条超级补贴福利", false, null, result) || ocrWord("恭喜获得惊喜奖励", false, null, result) || ocrWord("打开桌面快捷方式的权限", false, null, result)) {
        sleep(500);
        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
    }
}
// ========================================主函数============================================
function main() {
    init();
    let retryCount = 0;
    const maxRetries = 40;
    const MAX_RUNNING_TIME = duration * 60 * 1000;
    utils.log(tools.root.isRooted() ? "已获取root权限" : "未获取root权限");
    utils.log(`脚本将持续运行 ${duration} 分钟`);

    // 初始化任务完成状态
    const completedTasks = initCompletedTasks();
    const selectedTasks = config.jrtt_lite_rw_list || [];

    // 获取任务配置选项
    const taskOptions = [
        { value: "jrtt_lite_sign", label: "签到" },
        { value: "jrtt_lite_read", label: "阅读文章" },
        { value: "jrtt_lite_novel", label: "看小说" },
        { value: "jrtt_lite_box", label: "开宝箱" },
        { value: "jrtt_lite_welfare", label: "领福利" },
        { value: "jrtt_lite_subsidy", label: "领补贴" },
        { value: "jrtt_lite_playlet", label: "看短剧" },
        { value: "jrtt_lite_subscribe", label: "预约任务" },
        { value: "jrtt_lite_draw", label: "阅读奖励" },
        { value: "jrtt_lite_newcomer", label: "新人任务" },

    ];

    const selectedLabels = selectedTasks.map(task => {
        const taskConfig = taskOptions.find(option => option.value === task);
        return taskConfig ? taskConfig.label : task;
    }).join('、');
    utils.log("任务配置：" + selectedLabels);

    openApp();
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

        for (let i = 0; i <= 5; i++) {
            sleep(1000);
            let result = getAllOcrWords();
            if (ocrWord("现金", false, [0, 0, device.width, device.height * 0.3], result) && ocrWord("金币", false, [0, 0, device.width, device.height * 0.3], result)) {
                break;
            }
            else if (ocrWord("登录", false, [0, 0, device.width, device.height * 0.3], result) || ocrWord("未登录", false, [0, device.height * 0.8, device.width, device.height * 0.2], result)) {
                utils.log("未登录");
                utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
                clearAll();
                return;
            }
            else {
                弹窗处理(result);
                sleep(500);
                ocrClick("任务", false, [0, device.height * 0.8, device.width, device.height * 0.2], result) || click(device.width / 2, device.height * 0.96);
                ocrClick("任务", false, [0, device.height * 0.8, device.width, device.height * 0.2], result) || click(device.width / 2, device.height * 0.96);
                sleep(random(7000, 8000));
            }
        }
        if (!findButton("现金") && !findButton("金币")) {
            utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
            clearAll();
            launchPackage(APP_PACKAGE_NAME);
        } else {
            // 执行任务
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
            sleep(500);
            let result = getAllOcrWords();

            if (!completedTasks.sign && ocrClick("去签到", false, null, result)) {
                sleep(random(1000, 2000));
                if (autoClickButton("翻倍领取")) {
                    watchAd();
                }
                sleep(random(1000, 2000));
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                sleep(random(1000, 2000));
                completedTasks.sign = true;
            }

            else if (!completedTasks.openBox && ocrClick("开宝箱得金币", false, null, result) || ocrClick("领取", false, [device.width * 0.6, device.height * 0.8, device.width * 0.4, device.height * 0.2], result)) {
                sleep(random(2000, 3000));
                if (autoClickButton("看视频再领") || autoClickButton("看小视频再领")) {
                    watchAd();
                }
            }

            else if (!completedTasks.draw && ocrClick("领取", true, null, result)) {
                sleep(random(1000, 2000));
                autoClickButton("开心收下");
                sleep(random(1000, 2000));
                if (ocrClick("领取", true, null)) {
                    sleep(random(1000, 2000));
                    autoClickButton("开心收下");
                    sleep(random(1000, 2000));
                }
                completedTasks.draw = true;
            }

            else if (!completedTasks.newcomer && ocrWord("7天签到最高得", false, null, result)) {
                ocrClick("立即领取", true, [device.width / 2, 0, device.width / 2, device.height], result) || ocrClick("去领取", true, [device.width / 2, 0, device.width / 2, device.height], result)
                sleep(random(1000, 2000));
                autoClickButton("签到领红包") || autoClickButton("签到最高领");
                sleep(random(1000, 2000));
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                completedTasks.newcomer = true;
            }

            else if (!completedTasks.subscribe && ocrClick("限时预约领金币", false, null, result) || ocrClick("一键领预约金币", false, null, result)) {
                sleep(random(2000, 3000));
                if (autoClickButton("领取金币")) {
                    sleep(random(2000, 3000));
                    hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                    sleep(random(2000, 3000));
                }
                autoClickButton("立即预约领取");
                sleep(random(1000, 2000));
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                back();
                completedTasks.subscribe = true;
            }

            else if (!completedTasks.welfare && ocrClick("领福利", true, null, result)) {
                watchAd();
                sleep(random(1000, 2000));
            }

            else if (!completedTasks.subsidy && ocrClick("吃饭赚钱", false, [0, 0, device.width * 0.6, device.height], result)) {
                sleep(random(3000, 4000));
                if (autoClickButton("看视频领补贴")) {
                    watchAd();
                    sleep(random(1000, 2000));
                }
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                back();
                completedTasks.subsidy = true;
            }

            else if (!completedTasks.playlet && ocrClick("看短剧赚钱", false, null, result)) {
                sleep(random(4000, 5000));
                autoClickButton("签到领金币");
                sleep(random(1000, 2000));
                if (autoClickButton("看视频再得")) {
                    watchAd();
                    sleep(random(1000, 2000));
                }
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                sleep(random(1000, 2000));
                daohangButton("任务");
                completedTasks.playlet = true;
            }

            else if (!completedTasks.read && ocrClick("首页", true, null, result)) {
                let StartTime = Date.now();
                let END_TIME = (config.jrtt_lite_read_min || 1) * 60 * 1000;
                while (Date.now() - StartTime < END_TIME) {
                    sleep(random(15000, 30000));
                    let result = getAllOcrWords();
                    弹窗处理(result);
                    swipe("up");
                    utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
                }
                daohangButton("任务");
                completedTasks.read = true;
            }

            else if (!completedTasks.novel && ocrClick("看小说赚金币", false, null, result)) {
                sleep(random(4000, 5000));
                autoClickButton("立即签到");
                sleep(random(1000, 2000));
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                sleep(random(1000, 2000));
                click(device.width / 2, device.height * 0.7);
                let StartTime = Date.now();
                let END_TIME = 5 * 60 * 1000;
                while (Date.now() - StartTime < END_TIME) {
                    click(device.width * random(0.9, 0.95), device.height * random(0.4, 0.5));
                    sleep(random(5000, 10000));
                    utils.log(`已观看 ${((Date.now() - StartTime) / 60000).toFixed(1)} 分钟`);
                }
                back();
                sleep(500);
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                sleep(random(1000, 2000));
                daohangButton("任务");
                completedTasks.novel = true;
            }
            else {
                hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
                swipe("up");
                ocrClick("展开更多任务", false, null, getAllOcrWords());
                if (ocrWord("如有疑问请参考", false, null, getAllOcrWords())) {
                    ocrClick("任务", false, null, getAllOcrWords()) || click(device.width / 2, device.height * 0.96);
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

module.exports = main;