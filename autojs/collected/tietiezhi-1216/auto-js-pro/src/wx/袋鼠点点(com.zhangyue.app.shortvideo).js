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
    }
]
// @configuration_end
/* ********************************************************************************************** */
/* 必须：初始化所有工具 */
var { tools, watchAd, findWordsappoint, hidClickKeyword, getAllOcrWords, findKeywordEquals, findKeywordContains, base } = require("../modules/dev/wx");
var { WxYolo } = require("../modules/dev/wx")
var { Hid, Yolo, utils, storage, ppocr } = tools
var hid = new Hid();
var yolo = new WxYolo([
    /* 小米大退必须携带模型 */
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    /* 华为大退垃圾桶 */
    {
        model: "trash",
        useGPU: true,
        config: { prob: 0.3, nms: 0.45, size: 680 },
        className: ["trash"],
    },
]);
/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const duration = config.duration || 180; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "袋鼠点点"; // 脚本名称
const APP_LABEL = "袋鼠点点"; // 执行的app名称
const APP_PACKAGE_NAME = "com.zhangyue.app.shortvideo"; // 执行的app包名

const START_TIME = Date.now();
/* ********************************************************************************************** */
// ============================================启动========================================
function openApp() {
    launchPackage(APP_PACKAGE_NAME);
    console.log("打开" + APP_LABEL);
    sleep(random(15000, 16000));
}
// ============================================刷视频========================================
function watchVideo() {
    if (!daohangButton("推荐")) {
        console.log("未找到推荐按钮，清空后台...");
        utils.clearAppBackground(hid, yolo, 1500);
        return false; // 返回false表示需要重新开始
    }
    console.log(`开始刷视频`);
    sleep(random(30000, 31000));
    let maxAttempts = 5; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        sleep(random(1000, 2000));
        if (lingquButton("可领取")) {
            sleep(random(1000, 2000));
            if (autoClickButton("全部领取")) {
                sleep(random(6000, 7000));
                if (findButton("可领取") && findButton("今日推荐")) {
                    break;
                } else {
                    watchAd();
                    sleep(random(1000, 2000));
                    if (findButton("好的")) {
                        autoClickButton("好的");
                    } else {
                        yolo.hidClickFirst(hid, "2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
                        autoClickButton("好的");
                    }
                }

            }
        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true; // 返回true表示完成
}
// ===========================================签到=========================================
function signIn() {
    if (!id("tab_welfare_container")) {
        console.log("未找到福利按钮，清空后台...");
        utils.clearAppBackground(hid, yolo, 1500);
        return false; // 返回false表示需要重新开始
    }
    sleep(random(4000, 5000));
    if (textButton("立即签到 + 188金币")) {
        sleep(random(6000, 7000));
        watchAd();
        sleep(random(1000, 2000));
        if (autoClickButton("看视频再领")) {
            sleep(random(6000, 7000));
            watchAd();
            sleep(random(1000, 2000));
        }
        if (findButton("好的")) {
            autoClickButton("好的");
        } else {
            yolo.hidClickFirst(hid, "2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
            sleep(random(1000, 2000));
            yolo.hidClickFirst(hid, "2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
            autoClickButton("好的");
        }
    }
    return true;
}
// ==========================================开宝箱==========================================
function openBox() {
    daohangButton("剧场")
    if (!findButton("立即观看")) {
        console.log("不在剧场界面，清空后台...");
        utils.clearAppBackground(hid, yolo, 1500);
        return false; // 返回false表示需要重新开始
    }
    let maxAttempts = 5; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        sleep(random(1000, 2000));
        if (autoClickButton("开宝箱得奖励")) {
            sleep(random(2000, 3000));
            if (autoClickButton("立即领取")) {
                sleep(random(6000, 7000));
                watchAd();
                sleep(random(1000, 2000));
                if (findButton("好的")) {
                    autoClickButton("好的");
                } else {
                    yolo.hidClickFirst(hid, "2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
                    autoClickButton("好的");
                }
            }
        } else {
            break; // 如果未找到按钮，则退出循环
        }
    }
    return true;
}
// ===========================================领取任务奖励=========================================
function receiveTaskReward() {
    daohangButton("福利")
    if (!findButton("今日任务")) {
        console.log("不在任务界面，清空后台...");
        utils.clearAppBackground(hid, yolo, 1500);
        return false; // 返回false表示需要重新开始
    }
    let maxAttempts = 16; // 设置最大尝试次数
    let attempts = 0;
    while (attempts < maxAttempts) {
        attempts++;
        if (autoClickButton("立即领取")) {
            sleep(random(6000, 7000));
            if (findButton("金币金额") || findButton("今日任务") || findButton("领补贴")) {
                break;
            } else {
                watchAd();
                sleep(random(2000, 3000));
                if (findButton("好的")) {
                    autoClickButton("好的");
                } else {
                    yolo.hidClickFirst(hid, "2", ["跳过", "X", "<"], [0, 0, device.width, device.height * 0.2]);
                    autoClickButton("好的");
                }
                sleep(random(13000, 14000));
            }
        } else {
            utils.hidSwipeUp(hid);
        }
    }
    return true;
}
// ========================================提现============================================
function TX(buttonText) {
    tixianButton(buttonText);
    sleep(random(1000, 2000));
    autoClickButton("立即提现");
    sleep(random(2000, 3000));
    yolo.hidClickFirst(hid, "2", ["X"], [0, 0, device.width, device.height]);
}
function withdraw() {
    if (!daohangButton("福利")) {
        console.log("未找到福利按钮，清空后台...");
        utils.clearAppBackground(hid, yolo, 1500);
        return false; // 返回false表示需要重新开始
    }
    utils.hidSwipeDown(hid);
    sleep(random(1000, 2000));
    utils.hidSwipeDown(hid);
    sleep(random(1000, 2000));
    utils.hidSwipeDown(hid);
    sleep(random(1000, 2000));

    if (autoClickButton("去提现")) {
        sleep(random(2000, 3000));
        // 获取总金额
        region = [0, device.height * 0.1, device.width, device.height * 0.2];
        let result = getAllOcrWords(region);
        let totalAmount = 0;
        // 遍历OCR结果，查找包含数字的文本
        for (let item of result) {
            if (item && item.text && item.text.match(/\d+\.?\d*/g)) {
                totalAmount = parseFloat(item.text.match(/\d+\.?\d*/g)[0]);
                console.log("找到总金额：" + totalAmount.toFixed(2) + "元");
                break; // 找到第一个数字就退出
            }
        }
        if (totalAmount === 0) {
            console.log("未找到有效金额，退出提现");
        }
        // 定义提现金额列表，从大到小排序
        const withdrawList = [
            { amount: "50元", value: 50.0, min: 50.0 },
            { amount: "30元", value: 30.0, min: 30.0 },
            { amount: "20元", value: 20.0, min: 20.0 },
            { amount: "10元", value: 10.0, min: 10.0 },
            { amount: "1元", value: 1.0, min: 1.0 },
            { amount: "0.3元", value: 0.3, min: 0.3 },
        ];

        // 从大到小遍历提现金额
        for (let i = 0; i < withdrawList.length && totalAmount > 0; i++) {
            let item = withdrawList[i];
            if (totalAmount >= item.min) {
                console.log(`当前余额${totalAmount.toFixed(2)}元，尝试提现${item.amount}`);
                TX(item.amount);
                utils.submitEarnings(item.amount);
                log(item.amount + "提现成功");
                totalAmount -= item.value;
                sleep(random(3000, 4000));
            }
        }
        console.log("提现完成，剩余金额：" + totalAmount.toFixed(2) + "元");
    }
    return true;
}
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
        hid.mouseClick(btn.x, btn.y, 300);
        console.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    console.log("未找到按钮: " + buttonText);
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
        hid.mouseClick(btn.x, btn.y, 300);
        console.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    console.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
function daohangButton(buttonText) {
    //下20%
    const btn = findWordsappoint(
        buttonText,
        0,
        device.height * 0.8,
        device.width,
        device.height
    );
    if (btn) {
        hid.mouseClick(btn.x, btn.y, 300);
        console.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    console.log("未找到按钮: " + buttonText);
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
        hid.mouseClick(btn.x, btn.y, 300);
        console.log("已点击按钮: " + buttonText);
        return true; // 添加返回值
    }
    console.log("未找到按钮: " + buttonText);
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
        console.log("已找到按钮: " + buttonText);
        return true; // 添加返回值
    }
    console.log("未找到按钮: " + buttonText);
    return false; // 添加返回值
}
// function clickBounds(obj) {
//     offset = 10;
//     if (obj) {
//         var rect = obj.bounds();
//         hid.mouseClick(rect.centerX() + random(-offset, offset), rect.centerY() + random(-offset, offset));
//         console.log("点击按钮" + obj.text());
//     }
// }
function classNameButton(buttonText) {
    offset = 10;
    const button = className(buttonText).findOnce();
    if (button) {
        const rect = button.bounds();
        hid.mouseClick(rect.centerX() + random(-offset, offset), rect.centerY() + random(-offset, offset));
        console.log("点击按钮" + buttonText);
        return true;
    }
    console.log("未找到按钮" + buttonText);
    return false;
}
function textButton(buttonText) {
    offset = 10;
    const button = text(buttonText).findOnce();
    if (button) {
        const rect = button.bounds();
        hid.mouseClick(rect.centerX() + random(-offset, offset), rect.centerY() + random(-offset, offset));
        console.log("点击按钮" + buttonText);
        return true;
    }
    console.log("未找到按钮" + buttonText);
    return false;
}
function idButton(buttonText) {
    offset = 10;
    const button = id(buttonText).findOnce();
    if (button) {
        const rect = button.bounds();
        hid.mouseClick(rect.centerX() + random(-offset, offset), rect.centerY() + random(-offset, offset));
        console.log("点击按钮" + buttonText);
        return true;
    }
    console.log("未找到按钮" + buttonText);
    return false;
}
// ========================================登录============================================
function register() {
    const MAX_LOGIN_ATTEMPTS = 2; // 最大登录尝试次数
    let loginAttempts = 0;

    while (loginAttempts < MAX_LOGIN_ATTEMPTS) {
        loginAttempts++;
        console.log(`第 ${loginAttempts} 次尝试登录`);
        launchPackage(APP_PACKAGE_NAME);
        sleep(random(1000, 2000));
        textButton("允许");
        textButton("打开");
        sleep(random(4000, 5000));
        textButton("同意并继续");
        sleep(random(15000, 16000));
        idButton("new_user_task_close");
        sleep(random(1000, 2000));
        textButton("我");
        sleep(random(2000, 3000));
        if (classNameButton("CheckBox")) {
            sleep(random(1000, 2000));
            textButton("微信登录");
            sleep(random(5000, 6000));
            autoClickButton("允许");
            sleep(random(2000, 3000));
        }
        if (text("观看历史").exists()) {
            console.log("登录成功！");
            return true; // 登录成功返回true，继续执行后续脚本
        } else {
            console.log("登录失败！");
            utils.clearAppBackground(hid, yolo.yolo, 1500);
        }
    }
    // 所有尝试都失败后才结束脚本
    console.log(`已尝试 ${MAX_LOGIN_ATTEMPTS} 次登录均失败，结束脚本`);
    utils.finishScript(START_TIME);; // 调用结束函数
    exit();
}
// ========================================主函数============================================
function main() {

    // let retryCount = 0;
    // const maxRetries = 2;
    // const MAX_RUNNING_TIME = duration * 60 * 1000; // 20分钟（毫秒）
    // const startTime = Date.now();
    // let isFirstRun = true; // 标记是否是第一次运行

    // while (retryCount < maxRetries) {
    //     try {
    //         if (Date.now() - startTime >= MAX_RUNNING_TIME) {
    //             console.log(`${duration}分钟到，强制结束脚本` + APP_LABEL);
    //             utils.clearAppBackground(hid, yolo, 1500);
    //             openApp();
    //             withdraw();
    //             utils.finishScript(START_TIME);;
    //             break;
    //         }
    //         if (!isFirstRun) {
    //             openApp();
    //         }
    //         // 只有第一次运行时执行登录
    //         if (isFirstRun) {
    //             register();
    //             isFirstRun = false; // 第一次执行完后标记为 false
    //         }
    //         if (!signIn()) continue;
    //         if (!openBox()) continue;
    //         if (Date.now() - startTime >= MAX_RUNNING_TIME) {
    //             console.log(`${duration}分钟到，强制结束脚本` + APP_LABEL);
    //             utils.clearAppBackground(hid, yolo, 1500);
    //             openApp();
    //             withdraw();
    //             utils.finishScript(START_TIME);;
    //             break;
    //         }
    //         if (!watchVideo()) continue;
    //         if (Date.now() - startTime >= MAX_RUNNING_TIME) {
    //             console.log(`${duration}分钟到，强制结束脚本` + APP_LABEL);
    //             utils.clearAppBackground(hid, yolo, 1500);
    //             openApp();
    //             withdraw();
    //             utils.finishScript(START_TIME);;
    //             break;
    //         }
    //         if (!receiveTaskReward()) continue;
    //         if (!withdraw()) continue;

    //         retryCount++;
    //         console.log(`已完成第 ${retryCount} 次循环`);
    //     } catch (e) {
    //         console.log("发生异常:", e);
    //         utils.clearAppBackground(hid, yolo, 1500);
    //         utils.finishScript(START_TIME);; // 异常结束
    //         exit();
    //     }
    // }
    // utils.finishScript(START_TIME);; // 正常结束

}
threads.start(main)
