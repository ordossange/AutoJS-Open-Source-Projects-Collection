/* ********************************************** 初始化模块 ********************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 30
    }
]
// @configuration_end
/* 必须：初始化所有工具 */
const { WX } = require("../modules/dev/wxNew");
var { utils, storage, Hid, Yolo, root } = WX.tools;
/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码
/* 必须：初始化创建存储系统 */
// const installPassword = storage.get("installPassword", ""); // 获取安装密码
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 60; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "袋鼠点点短视频"; // 脚本名称
const APP_NAME = "袋鼠点点短视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.zhangyue.app.shortvideo"; // 执行的app包名

/* 必须：脚本的全局常量 */
// const CURRENT_APP = storage.get("currentScript");
// const APP_PACKAGE_NAME = CURRENT_APP.package_name; // 执行的app包名
// const APP_PACKAGE_NAME = "com.tjws.ufxj11.tsoft"; // 执行的app包名
// const APP_NAME = CURRENT_APP.app_name
const START_TIME = Date.now();
// const config = storage.get("config", {}); // 获取@configuration_end 中的配置
// const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_APP.id] || 0) / 1000 / 60) || 0; // 脚本持续时长
// const duration = 60
const DURATION_TIME = 1000 * 60 * duration;
var wx = new WX({
    APP_PACKAGE_NAME: APP_PACKAGE_NAME,
    DURATION_TIME: DURATION_TIME,
    CURRENT_SCRIPT: CURRENT_SCRIPT,
    START_TIME: START_TIME,
    duration: duration,
})
/* ********************************************************************************************** */

// var 下载状态 = 0;
// var startTime = START_TIME;
// var 广告循环次数;
// var 清空后台时间 = 1;
// var root状态;
// var ppOCR;
var 未登录 = 0;
let 广告循环结束 = 0;
var adExactActivities = [
    "com.zhangyue.app.shortvideo/com.bytedance.sdk.openadsdk.stub.activity.Stub_Standard_Portrait_Activity",
    "com.zhangyue.app.shortvideo/com.miui.zeus.mimo.sdk.ad.reward.RewardVideoAdActivityNewPE"
]
// let HID = new Hid()
// let YOLO = new Yolo([
//     { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
//     { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
// ])
//脚本主程序
const apprun = () => {
    // douyin(15);
    root.AdPage();
    utils.log(`【${APP_NAME}】开始执行`);
    // if (root.isRooted()) {
    //     root状态 = "已root"
    // }
    // root.switchFullScreen(true)
    sleep(1000)
    // ppOCR = $plugins.load("com.daowuya.ppocrv3");
    // ppOCR.init(false);
    utils.launchPackage(APP_PACKAGE_NAME);
    sleep(500);
    wx.弹出打开权限();
    // 清空后台时间 = 1800 * 1000 + Date.now();
    while (true) {
        var 主循环次数;
        var 任务主界面判断;
        // if (清空后台时间 < Date.now()) {
        //     utils.log("清空后台保证APP流畅度");
        //     退出APP();
        //     sleep(2000);
        //     打开APP();
        //     清空后台时间 = 1800 * 1000 + Date.now();
        // }
        for (主循环次数 = 0; 主循环次数 < 15; 主循环次数++) {
            if (root.isInApp(APP_PACKAGE_NAME)) {
                let 脚本运行条件 = wx.checkExitConditions();
                if (脚本运行条件 == "时间到" || 脚本运行条件 == "配置更新" || 脚本运行条件 == "HID失效") {
                    // 金币提现();
                    wx.退出APP();
                    sleep(2000);
                    // ppOCR.exit();
                    return;
                } else if (未登录 == 1) {
                    wx.退出APP();
                    sleep(2000);
                    // ppOCR.exit();
                    return;
                }
                if (root.isInAdPage(null, adExactActivities) && 广告循环结束 == 0) {
                    sleep(1000);
                    wx.广告模块();
                } else {
                    let ocrresult = wx.识别全屏OCR()
                    sleep(10)
                    let yoloresult = wx.识别全屏yoloX()
                    任务主界面判断 = 任务页(ocrresult, yoloresult)
                    if (任务主界面判断) {
                        if (弹窗处理(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (签到(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (开宝箱(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else {
                            wx.滑动屏幕(random(344, 711), 1700, random(343, 648), 466);
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                    } else {
                        if (弹窗处理(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (登录判断(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (进入任务页(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        sleep(1000);
                    }
                }
            } else {
                utils.log("当前未在指定APP界面,打开APP")
                // 点击屏幕(device.width / 2, device.height / 2)
                // sleep(500)
                wx.打开APP()
                sleep(500)
            }
        }
        if (!任务主界面判断) {
            utils.log("指定时间内未找到主界面退出重新进入")
            广告循环结束 = 0;
            wx.退出APP();
            sleep(1000);
        }
    }
}
// const apprun = () => {
//     let ocrresult = wx.识别全屏OCR()
//     console.log(ocrresult)
// }
function 弹窗处理(inputton, yoloinputton) {
    var 弹窗1 = wx.FF([{ text: "轻松入账", region: [0, 0, device.width, device.height] }, { text: "立即领取", region: [0, 0, device.width, device.height] }], inputton);
    var 弹窗2 = wx.FW("提醒我明天再领", inputton, 0, 0, device.width, device.height);
    var 弹窗3 = wx.FW("额外再领", inputton, 0, 0, device.width, device.height);
    var 弹窗4 = wx.FW("看视频最高再得", inputton, 0, 0, device.width, device.height);
    var 弹窗5 = wx.FW("看视频赚更多金币", inputton, 0, 0, device.width, device.height);

    if (弹窗1.success) {
        var 立即领取按钮位置 = wx.FWW("立即领取", inputton, 0, 0, device.width, device.height)
        if (立即领取按钮位置 && wx.checkButtonClick("立即领取")) {
            utils.log("立即领取");
            wx.点击屏幕(立即领取按钮位置.x, 立即领取按钮位置.y);
            sleep(1000);
            return true;
        }
    }
    else if (弹窗3 && wx.checkButtonClick("额外再领")) {
        utils.log("额外再领");
        wx.点击屏幕(弹窗3.x, 弹窗3.y);
        sleep(1000);
        return true;
    }
    else if (弹窗4 && wx.checkButtonClick("看视频最高再得")) {
        utils.log("看视频最高再得");
        wx.点击屏幕(弹窗4.x, 弹窗4.y);
        sleep(1000);
        return true;
    }
    else if (弹窗2 || 弹窗5) {
        var 弹窗X位置 = wx.过滤yolo("X", yoloinputton, 0, 0, device.width, device.height)
        if (弹窗X位置) {
            utils.log("关闭运行中广告弹窗");
            wx.点击屏幕(弹窗X位置.x, 弹窗X位置.y);
            sleep(1000);
            return true;
        }
    }
    else {
        wx.弹窗X(inputton, yoloinputton);
    }
}
///////////////////////
function 进入任务页(inputton, yoloinputton) {
    var 任务按钮1 = wx.FW("赚现金", inputton, 0, device.height * 0.9, device.width, device.height);

    if (任务按钮1) {
        utils.log("进入任务页");
        wx.点击屏幕(任务按钮1.x, 任务按钮1.y);
        sleep(5000);
        return true;
    }
}
function 任务页(inputton, yoloinputton) {
    var 主界面情况 = wx.FF([{ text: "现金", region: [0, 0, device.width, device.height * 0.3] }, { text: "金币", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    if (主界面情况.success) {
        utils.log("在任务主界面");
        return true;
    }
}
function 登录判断(inputton, yoloinputton) {
    var 登录按钮1 = wx.FW("登录", inputton, 0, device.height * 0.3, device.width, device.height);
    var 登录按钮2 = wx.FW("未登录", inputton, 0, device.height * 0.9, device.width, device.height);
    if (登录按钮1 || 登录按钮2) {
        utils.log("未登录");
        // 点击屏幕(签到按钮.x, 签到按钮.y);
        // sleep(1000);
        未登录 = 1;
        return true;
    }
}
function 签到(inputton, yoloinputton) {
    var 签到按钮 = wx.FW("去签到", inputton, 0, 0, device.width, device.height);
    if (签到按钮) {
        utils.log("签到");
        wx.点击屏幕(签到按钮.x, 签到按钮.y);
        sleep(1000);
        return true;
    }
}
function 开宝箱(inputton, yoloinputton) {
    var 宝箱按钮 = wx.FW("开宝箱得金币", inputton, 0, 0, device.width, device.height);
    if (宝箱按钮) {
        utils.log("开宝箱");
        wx.点击屏幕(宝箱按钮.x, 宝箱按钮.y);
        sleep(2000);
        return true;
    }

}

//导出脚本
module.exports = apprun;