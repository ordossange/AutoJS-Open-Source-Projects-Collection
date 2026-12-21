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
            "cm_adVideo",
            "cm_sign",
            "cm_openBox"
        ],
        "options": [
            {
                "value": "cm_adVideo",
                "label": "看视频广告"
            },
            {
                "value": "cm_sign",
                "label": "签到任务"
            },
            {
                "value": "cm_openBox",
                "label": "开宝箱"
            }
        ]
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
const SCRIPT_NAME = "草莓短剧"; // 脚本名称
const APP_LABEL = "草莓短剧"; // 执行的app名称
const APP_PACKAGE_NAME = "com.cmeivideo.cpa"; // 执行的app包名

// 获取脚本开始时间
const START_TIME = Date.now();

// 任务映射表
const TASK_MAPPING = {
    cm_adVideo: "adVideo",
    cm_sign: "sign",
    cm_openBox: "openBox",
};

// 根据配置初始化任务完成状态
function initCompletedTasks() {
    const taskStatus = {
        adVideo: false,
        sign: false,
        openBox: false,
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

/* ********************************************************************************************** */
// ============================================启动========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    utils.log("打开" + APP_LABEL);
    detectKeywords(["打开", "允许", "始终允许", "确定", "关闭应用"], true);
    sleep(random(15000, 16000));
}
// ========================================提现============================================
// function TX(buttonText) {
//     if (tixianButton(buttonText)) {
//         sleep(random(1000, 2000));
//         autoClickButton("立即提现");
//         sleep(random(2000, 3000));
//         if (findButton("提现申请成功")) {
//             utils.submitScreenshots(captureScreen(), APP_LABEL + "提现界面");
//             let amount = buttonText.slice(0, -1);
//             utils.submitEarnings(amount);
//             hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
//             return true;
//         } else {
//             utils.log("未找到提现按钮，脚本结束");
//             return false; // 返回null表示需要结束脚本
//         }
//     }
// }
// function withdraw() {
//     if (!daohangButton("福利")) {
//         utils.log("未找到福利按钮，清空后台...");
//         utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
//         clearAll();
//         return false; // 返回false表示需要重新开始
//     }
//     utils.hidSwipeDown(HID);
//     sleep(random(1000, 2000));
//     utils.hidSwipeDown(HID);
//     sleep(random(1000, 2000));
//     utils.hidSwipeDown(HID);
//     sleep(random(1000, 2000));

//     if (autoClickButton("去提现")) {
//         sleep(random(2000, 3000));
//         // 获取总金额
//         region = [0, device.height * 0.1, device.width, device.height * 0.2];
//         let result = getAllOcrWords(region);
//         let totalAmount = 0;
//         // 遍历OCR结果，查找包含数字的文本
//         for (let item of result) {
//             if (item && item.text && item.text.match(/\d+\.?\d*/g)) {
//                 totalAmount = parseFloat(item.text.match(/\d+\.?\d*/g)[0]);
//                 utils.log("找到总金额：" + totalAmount.toFixed(2) + "元");
//                 break; // 找到第一个数字就退出
//             }
//         }
//         if (totalAmount === 0) {
//             utils.log("未找到有效金额，退出提现");
//         }
//         // 定义提现金额列表，从大到小排序
//         const withdrawList = [
//             { amount: "50元", value: 50.0, min: 50.0 },
//             { amount: "30元", value: 30.0, min: 30.0 },
//             { amount: "20元", value: 20.0, min: 20.0 },
//             { amount: "10元", value: 10.0, min: 10.0 },
//             { amount: "1元", value: 1.0, min: 1.0 },
//             { amount: "0.3元", value: 0.3, min: 0.3 },
//         ];

//         // 从大到小遍历提现金额
//         for (let i = 0; i < withdrawList.length && totalAmount > 0; i++) {
//             let item = withdrawList[i];
//             if (totalAmount >= item.min) {
//                 utils.log(`当前余额${totalAmount.toFixed(2)}元，尝试提现${item.amount}`);
//                 TX(item.amount);
//                 totalAmount -= item.value;
//                 sleep(random(3000, 4000));
//             }
//         }
//     }
//     return true;
// }
// ========================================点击函数============================================
function autoClickButton(buttonText) {
    //全屏
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    return false; // 添加返回值
}
function lingquButton(buttonText) {
    //全屏
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.4,
        device.width / 2,
        device.height * 0.6
    );
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function daohangButton(buttonText) {
    //下20%
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.85,
        device.width,
        device.height
    );
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    return false; // 添加返回值
}
function tixianButton(buttonText) {
    //30%-60%
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.3,
        device.width,
        device.height * 0.6
    );
    if (btn) {
        click(btn.x + random(-10, 10), btn.y + random(-10, 10), random(200, 400));
        utils.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function findButton(buttonText) {
    const btn = findWordsappoint(
        buttonText,
        0,
        0,
        device.width,
        device.height
    );
    if (btn) {
        utils.log("已找到按钮: " + buttonText);
        return true; // 添加返回值
    }
    utils.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
// ========================================登录============================================
function register() {
    const MAX_LOGIN_ATTEMPTS = 2; // 最大登录尝试次数
    let loginAttempts = 0;

    while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
        loginAttempts++;
        utils.log(`第 ${loginAttempts} 次尝试登录`);
        launchPackage(APP_PACKAGE_NAME);
        sleep(random(4000, 5000));
        detectKeywords(["始终允许打开", "确定", "关闭应用"], false);
        detectKeywords(["允许", "始终允许", "打开"], true);
        sleep(random(3000, 4000));
        detectKeywords(["同意并继续"], true);
        sleep(random(15000, 16000));
        hidClickFirst("2", ["X"], [0, device.height * 0.6, device.width, device.height]);
        daohangButton("我的");
        sleep(random(1000, 2000));
        if (autoClickButton("游客")) {
            sleep(random(2000, 3000));
            let result = getAllOcrWords([0, 0, device.width, device.height]);
            let readed_and_allow = result.find((res) =>
                res.text.includes("已阅读并同意")
            );
            if (readed_and_allow) {
                click(
                    ~~(readed_and_allow.bounds.left + 10),
                    ~~((readed_and_allow.bounds.top + readed_and_allow.bounds.bottom) / 2)
                );
                sleep(random(1000, 2000));
                autoClickButton("微信登录");
                sleep(random(7000, 8000));
                autoClickButton("允许")
                sleep(random(6000, 7000));
            } else {
                log(`未检测到我已阅读并同意按钮`);
            }
        }

        if (findButton("金币余额") && !findButton("微信登录")) {
            utils.log("登录成功！");
            return true; // 登录成功返回true，继续执行后续脚本
        } else {
            utils.log("登录失败！");
            utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
            clearAll();
        }
    }
    // 所有尝试都失败后才结束脚本
    utils.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
    return false; // 登录失败返回false，结束脚本
}
// ========================================主函数============================================
function main() {
    init();
    let retryCount = 0;
    const maxRetries = 10;
    const MAX_RUNNING_TIME = duration * 60 * 1000;
    utils.log(`脚本将持续运行 ${duration} 分钟`);

    // 初始化任务完成状态
    const completedTasks = initCompletedTasks();
    const selectedTasks = config.ds_rw_list || [];

    // 获取任务配置选项
    const taskOptions = [
        { value: "cm_adVideo", label: "看视频" },
        { value: "cm_sign", label: "签到任务" },
        { value: "cm_openBox", label: "开宝箱" },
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
            if (daohangButton("福利")) {
                sleep(random(3000, 5000));
                break;
            }
            if (i == 4 && !daohangButton("福利")) {
                utils.log("未进入赚现金界面");
                clearAll();
                openApp();
            }
        }

        hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);

        // 执行任务
        let result = getAllOcrWords();

        if (!completedTasks.sign && ocrClick("去签到", true, null, result)) {
            sleep(random(1000, 2000));
            if (autoClickButton("立即签到")) {
                sleep(random(2000, 3000));
                watchAd({
                    APP_PACKAGE_NAME: APP_PACKAGE_NAME
                });
                sleep(random(1000, 2000));
                if (findButton("请完成下列验证后继续")) {
                    clearAll();
                    return;
                }
            }
            sleep(random(1000, 2000));
            if (autoClickButton("看视频再领最高")) {
                sleep(random(4000, 5000));
                watchAd({
                    APP_PACKAGE_NAME: APP_PACKAGE_NAME
                });
                sleep(random(1000, 2000));
                if (findButton("请完成下列验证后继续")) {
                    clearAll();
                    return;
                }
                if (findButton("好的")) {
                    autoClickButton("好的");
                } else {
                    autoClickButton("跳过") || hidClickFirst("2", ["X"], [0, 0, device.width, device.height * 0.2]);
                    sleep(random(1000, 2000));
                    autoClickButton("好的");
                }
            }
            hidClickFirst("2", ["X"], [0, 0, device.width, device.height]);
        }

        else if (!completedTasks.openBox && ocrClick("剧场", true, null, result)) {
            sleep(random(1000, 2000));
            for (let i = 0; i < 5; i++) {
                if (autoClickButton("开宝箱得奖励")) {
                    sleep(random(2000, 3000));
                    if (autoClickButton("立即领取")) {
                        sleep(random(4000, 5000));
                        watchAd({
                            APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                        });
                        sleep(random(1000, 2000));
                        if (findButton("请完成下列验证后继续")) {
                            clearAll();
                            return;
                        }
                        if (findButton("好的")) {
                            autoClickButton("好的");
                        } else {
                            autoClickButton("跳过") || hidClickFirst("2", ["X"], [0, 0, device.width, device.height * 0.2]);
                            sleep(random(1000, 2000));
                            autoClickButton("好的");
                        }
                    }
                } else {
                    break; // 如果未找到按钮，则退出循环
                }
            }
        }

        else if (!completedTasks.adVideo && ocrClick("推荐", true, null, result)) {
            sleep(random(30000, 31000));
            for (let i = 0; i < 15; i++) {
                if (lingquButton("可领取")) {
                    sleep(random(1000, 2000));
                    if (autoClickButton("全部领取")) {
                        sleep(random(4000, 5000));
                        watchAd({
                            APP_PACKAGE_NAME: APP_PACKAGE_NAME  // 添加包名
                        });
                        sleep(random(1000, 2000));
                        if (findButton("请完成下列验证后继续")) {
                            clearAll();
                            return;
                        }
                        if (findButton("好的")) {
                            autoClickButton("好的");
                        } else {
                            autoClickButton("跳过") || hidClickFirst("2", ["X"], [0, 0, device.width, device.height * 0.2]);
                            sleep(random(1000, 2000));
                            autoClickButton("好的");
                        }
                    }
                } else {
                    break; // 如果未找到按钮，则退出循环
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
module.exports = main
