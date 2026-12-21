/* ********************************************** 初始化模块 ********************************************** */
/* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 15
    }
]
// @configuration_end
/* 必须：初始化所有工具 */
const { WX } = require("../modules/dev/wxNew");
var { utils, storage, Hid, Yolo, root } = WX.tools;
/* 必须：初始化创建存储系统 */
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 20; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "七猫免费小说"; // 脚本名称
const APP_NAME = "七猫免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.kmxs.reader"; // 执行的app包名

/* 必须：脚本的全局常量 */

const START_TIME = Date.now();
const DURATION_TIME = 1000 * 60 * duration;
var wx = new WX({
    APP_PACKAGE_NAME: APP_PACKAGE_NAME,
    DURATION_TIME: DURATION_TIME,
    CURRENT_SCRIPT: CURRENT_SCRIPT,
    START_TIME: START_TIME,
    duration: duration,
})
/* ********************************************************************************************** */
var 未登录 = 0;
let 广告循环结束 = 0;

//脚本主程序
const apprun = () => {
    // root.AdPage();
    utils.log(`【${APP_NAME}】开始执行`);
    utils.launchPackage(APP_PACKAGE_NAME);
    sleep(500);
    wx.弹出打开权限()
    while (true) {
        var 主循环次数;
        var 任务主界面判断;

        for (主循环次数 = 0; 主循环次数 < 15; 主循环次数++) {
            if (root.isInApp(APP_PACKAGE_NAME)) {
                let 脚本运行条件 = wx.checkExitConditions();
                if (脚本运行条件 == "时间到" || 脚本运行条件 == "配置更新" || 脚本运行条件 == "HID失效") {
                    wx.退出APP();
                    sleep(2000);
                    return;
                } else if (未登录 == 1) {
                    wx.退出APP();
                    sleep(2000);
                    return;
                }
                if (root.isInAdPage() && 广告循环结束 == 0) {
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
                        else if (开宝箱(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (预约领金币(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (新人登录礼(ocrresult, yoloresult)) {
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
                        else {
                            wx.点击返回键();
                            sleep(10)
                        }
                        sleep(1000);
                    }
                }
            } else {
                utils.log("当前未在指定APP界面,打开APP")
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
function 弹窗处理(inputton, yoloinputton) {
    var 弹窗1 = wx.FW("看小视频最高再领", inputton, 0, 0, device.width, device.height);
    var 弹窗2 = wx.FW("看小视频再领", inputton, 0, 0, device.width, device.height);
    var 弹窗3 = wx.FW("预约明天领取", inputton, 0, 0, device.width, device.height);
    var 弹窗4 = wx.FW("预约成功", inputton, 0, 0, device.width, device.height);
    var 弹窗5 = wx.FWW("一键领取", inputton, 0, 0, device.width, device.height);
    var 弹窗6 = wx.FWW("明日再来", inputton, 0, 0, device.width, device.height);
    var 弹窗7 = wx.FWW("未成年模式", inputton, 0, 0, device.width, device.height);


    if (弹窗1) {
        utils.log("进入广告");
        wx.点击屏幕(弹窗1.x, 弹窗1.y);
        sleep(1000);
        return true;
    }
    else if (弹窗2) {
        utils.log("进入广告");
        wx.点击屏幕(弹窗2.x, 弹窗2.y);
        sleep(1000);
        return true;
    }
    else if (弹窗3) {
        utils.log("预约明天领取");
        wx.点击屏幕(弹窗3.x, 弹窗3.y);
        sleep(1000);
        return true;
    }
    else if (弹窗4) {
        utils.log("预约成功");
        wx.点击返回键();
        sleep(1000);
        return true;
    }
    else if (弹窗5) {
        utils.log("一键领取");
        wx.点击屏幕(弹窗5.x, 弹窗5.y);
        sleep(1000);
        return true;
    }
    else if (弹窗6 || 弹窗7) {
        var 弹窗X位置 = wx.过滤yolo("X", yoloinputton, 0, 0, device.width, device.height)
        if (弹窗X位置) {
            utils.log("关闭运行中广告弹窗");
            wx.点击屏幕(弹窗X位置.x, 弹窗X位置.y);
            sleep(1000);
            return true;
        }
    } else {
        wx.弹窗X(inputton, yoloinputton);
    }

}
///////////////////////
function 进入任务页(inputton, yoloinputton) {
    var 任务按钮 = wx.FW("福利", inputton, 0, device.height * 0.9, device.width, device.height);

    if (任务按钮) {
        utils.log("进入任务页");
        wx.点击屏幕(任务按钮.x, 任务按钮.y);
        sleep(5000);
        return true;
    }
}
function 任务页(inputton, yoloinputton) {
    var 主界面情况 = wx.FW("福利中心", inputton, 0, 0, device.width, device.height * 0.2);
    if (主界面情况) {
        utils.log("在任务主界面");
        return true;
    }
}
function 登录判断(inputton, yoloinputton) {
    // 如果已经检查过登录状态，直接返回
    if (wx.hasCheckedLogin) {
        return false;
    }

    var 我的按钮 = wx.FW("我的", inputton, 0, device.height * 0.9, device.width, device.height);
    if (我的按钮) {
        utils.log("进入我的");
        wx.点击屏幕(我的按钮.x, 我的按钮.y);
        sleep(3000);
        var 登录情况 = wx.FF([{ text: "粉丝", region: [0, 0, device.width, device.height * 0.3] }, { text: "关注", region: [0, 0, device.width, device.height * 0.3] }], wx.识别全屏OCR());
        if (登录情况.success) {
            utils.log("已登录");
            未登录 = 0;
        } else {
            utils.log("未登录");
            未登录 = 1;
        }
        // 设置登录检查标记
        wx.hasCheckedLogin = true;
        return true;
    }
    return false;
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
function 新人登录礼(inputton, yoloinputton) {
    var 新人福利按钮 = wx.FW("新人7天登录礼", inputton, 0, 0, device.width, device.height);
    if (新人福利按钮) {
        utils.log("进入广告");
        wx.点击屏幕(新人福利按钮.x, 新人福利按钮.y);
        sleep(2000);
        return true;
    }

}
function 预约领金币(inputton, yoloinputton) {
    var 预约按钮 = wx.FW("今天预约明天领", inputton, 0, 0, device.width, device.height);

    if (预约按钮) {
        utils.log("预约领金币");
        wx.点击屏幕(预约按钮.x, 预约按钮.y);
        sleep(4000);
        return true;
    }
}
//导出脚本
module.exports = apprun;