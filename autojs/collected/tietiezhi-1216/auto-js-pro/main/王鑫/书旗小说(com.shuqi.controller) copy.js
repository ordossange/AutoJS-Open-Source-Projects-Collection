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
const config = storage.get("config", {}); // 获取 @configuration_end 中的配置
const CURRENT_SCRIPT = storage.get("currentScript");
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] || 0) / 1000 / 60) || 30; // 脚本持续时长

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "书旗小说"; // 脚本名称
const APP_NAME = "书旗小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.shuqi.controller"; // 执行的app包名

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
var adExactActivities = [
    "com.shuqi.controller/com.bytedance.sdk.openadsdk.core.component.reward.activity.TTRewardVideoActivity"
]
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
                        else if (收金币(ocrresult, yoloresult)) {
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
                        else if (预约领金币(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (看广告(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (打卡(ocrresult, yoloresult)) {
                            sleep(10)
                            广告循环结束 = 0;
                            主循环次数 = 0;
                        }
                        else if (到达底部(ocrresult, yoloresult)) {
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
    var 弹窗1 = wx.FW("立即签到", inputton, 0, 0, device.width, device.height);
    var 弹窗2 = wx.FW("签到成功", inputton, 0, 0, device.width, device.height);
    var 弹窗3 = wx.FW("翻倍", inputton, 0, 0, device.width, device.height);
    var 弹窗4 = wx.FW("领取金币", inputton, 0, 0, device.width, device.height);
    var 弹窗5 = wx.FW("开心收下", inputton, 0, 0, device.width, device.height);
    var 弹窗6 = wx.FW("看视频收取", inputton, 0, 0, device.width, device.height);
    var 弹窗7 = wx.FW("领取加倍奖励", inputton, 0, 0, device.width, device.height);
    var 弹窗8 = wx.FW("观看视频再得", inputton, 0, 0, device.width, device.height);
    var 弹窗9 = wx.FW("预约明日领取", inputton, 0, 0, device.width, device.height);
    var 弹窗10 = wx.FW("立即打卡", inputton, 0, 0, device.width, device.height);
    var 弹窗11 = wx.FW("我知道了", inputton, 0, 0, device.width, device.height);

    if (弹窗1) {
        utils.log("签到");
        wx.点击屏幕(弹窗1.x, 弹窗1.y);
        sleep(1000);
        return true;
    }
    else if (弹窗3) {
        utils.log("翻倍领取");
        wx.点击屏幕(弹窗3.x, 弹窗3.y);
        sleep(1000);
        return true;
    }
    else if (弹窗4) {
        utils.log("领取金币");
        wx.点击屏幕(弹窗4.x, 弹窗4.y);
        sleep(1000);
        return true;
    }
    else if (弹窗5) {
        utils.log("开心收下");
        wx.点击屏幕(弹窗5.x, 弹窗5.y);
        sleep(1000);
        return true;
    }
    else if (弹窗6) {
        utils.log("看视频收取");
        wx.点击屏幕(弹窗6.x, 弹窗6.y);
        sleep(1000);
        return true;
    }
    else if (弹窗7) {
        utils.log("领取加倍奖励");
        wx.点击屏幕(弹窗7.x, 弹窗7.y);
        sleep(1000);
        return true;
    }
    else if (弹窗8) {
        utils.log("观看视频再得");
        wx.点击屏幕(弹窗8.x, 弹窗8.y);
        sleep(1000);
        return true;
    }
    else if (弹窗9) {
        utils.log("预约明日领取");
        wx.点击屏幕(弹窗9.x, 弹窗9.y);
        sleep(1000);
        return true;
    }
    else if (弹窗10) {
        utils.log("立即打卡");
        wx.点击屏幕(弹窗10.x, 弹窗10.y);
        sleep(1000);
        return true;
    }
    else if (弹窗11) {
        utils.log("我知道了");
        wx.点击屏幕(弹窗11.x, 弹窗11.y);
        sleep(1000);
        return true;
    }
    else if (弹窗2) {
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
function 看广告(inputton, yoloinputton) {
    var 广告按钮 = wx.FW("去观看", inputton, 0, 0, device.width, device.height);
    if (广告按钮) {
        utils.log("进入广告");
        wx.点击屏幕(广告按钮.x, 广告按钮.y);
        sleep(2000);
        return true;
    }

}
function 收金币(inputton, yoloinputton) {
    var 收金币按钮1 = wx.FW("加倍收取", inputton, 0, 0, device.width, device.height * 0.3);
    var 收金币按钮2 = wx.FW("键收金币", inputton, 0, 0, device.width, device.height * 0.3);

    if (收金币按钮1) {
        utils.log("加倍收取");
        wx.点击屏幕(收金币按钮1.x, 收金币按钮1.y);
        sleep(2000);
        return true;
    } else if (收金币按钮2) {
        utils.log("一键收金币");
        wx.点击屏幕(收金币按钮2.x, 收金币按钮2.y);
        sleep(2000);
        return true;
    }

}
function 打卡(inputton, yoloinputton) {
    var 打卡按钮 = wx.FW("去打卡", inputton, 0, 0, device.width, device.height);

    if (打卡按钮) {
        utils.log("去打卡");
        wx.点击屏幕(打卡按钮.x, 打卡按钮.y);
        sleep(2000);
        return true;
    }
}
function 预约领金币(inputton, yoloinputton) {
    var 预约按钮 = wx.FW("预约领金币", inputton, 0, 0, device.width, device.height);
    var 预约领取按钮 = wx.FW("一键领预约金币", inputton, 0, 0, device.width, device.height);

    if (预约按钮) {
        utils.log("预约领金币");
        wx.点击屏幕(预约按钮.x, 预约按钮.y);
        sleep(4000);
        return true;
    } else if (预约领取按钮) {
        utils.log("领预约金币");
        wx.点击屏幕(预约领取按钮.x, 预约领取按钮.y);
        sleep(4000);
        return true;
    }
}
function 到达底部(inputton, yoloinputton) {
    var 底部关键字1 = wx.FW("如有疑问请参考", inputton, 0, 0, device.width, device.height);

    if (底部关键字1) {
        utils.log("到达底部");
        进入任务页(inputton, yoloinputton);
        sleep(2000);
        return true;
    }
}
//导出脚本
module.exports = apprun;