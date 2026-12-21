/* ********************************************************************************************** */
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
var tools = require("./modules/tools");
var utils = tools.utils;
var hid = new tools.Hid();

var yoloConfig = [
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    /* 华为大退垃圾桶 */
    { model: "trash", useGPU: true, config: { prob: 0.9, nms: 0.45, size: 680 }, className: ["trash"] }
]
var yolo = new tools.Yolo(yoloConfig);
log("开始");
/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
var installPassword = storage.get("installPassword", "");
var config = storage.get("config", {});
var { duration } = config; // 脚本持续时长，单位：分钟

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "趣刷短视频【YoloHid】"; // 脚本名称
const APP_LABEL = "趣刷短视频"; // 执行的app名称
const APP_PACKAGE_NAME = "com.chenglie.qushua"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
    const finished = storage.get("finished", []);
    finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
    storage.put("finished", finished);
};
/* ********************************************************************************************** */
var 下载状态 = 0;
var startTime = Date.now();
var 用户登录状态 = false;
var 向下滑动次数 = 0;
var 当前滑动方向 = "向下";
var 去瓜分金币次数 = 0;
var 每日金蛋挑战次数 = 0;
var 观看小视频次数 = 0;
var 开宝箱倒计时 = 1;
var 广告循环次数;
var 当前img;
var 清空后台时间 = 1;
// 提现界面();
// 广告模块();
// 正在逛街();
// 当前img = utils.screenshots();
// let aaa = 全屏识别指定yoloTrash()
// let bbb = 识别全屏OCR();
// 当前img.recycle();
// console.log(aaa);
//脚本主程序
//登录成功后的界面
function 登录成功() {
    var 已登录特征;
    while (用户登录状态 == false) {
        if (用户登录状态 == false) {
            var 登录成功识别结果;
            var 登录成功yoloX识别结果;
            for (let i = 0; i < 15; i++) {
                当前img = utils.screenshots();
                登录成功yoloX识别结果 = 识别全屏yoloX();
                登录成功识别结果 = 识别全屏OCR();
                当前img.recycle();
                已登录特征 = FF([{ text: "UID", region: [0, 0, device.width, device.height * 0.4,], }, { text: "复制", region: [0, 0, device.width, device.height * 0.4,], }, { text: "我的", region: [0, 0, device.width, device.height * 0.4,], },], 登录成功识别结果);
                if (已登录特征.success) {
                    console.log("已登录");
                    用户登录状态 = true;
                    break;
                } else {
                    if (欢迎界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                        sleep(500);
                    } else {
                        if (未登录红包弹窗(登录成功识别结果, 登录成功yoloX识别结果)) {
                            sleep(500);
                        } else {
                            if (退出任务界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                                sleep(500);
                            } else {
                                if (登录界面(登录成功识别结果, 登录成功yoloX识别结果)) {
                                    sleep(500);
                                } else {
                                    if (观看视频领取奖励(登录成功识别结果, 登录成功yoloX识别结果)) {
                                        sleep(500);
                                    } else {
                                        if (广告弹窗(登录成功识别结果, 登录成功yoloX识别结果)) {
                                            sleep(500);
                                        } else {
                                            if (点击底部我的按钮(登录成功识别结果, 登录成功yoloX识别结果)) {
                                                sleep(500);
                                            } else {
                                                sleep(500);
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
            if (!已登录特征.success) {
                退出APP();
                sleep(2000);
                打开APP();
            }
        }
    }
}



//初始打开app可能会出现的界面
function 欢迎界面(inputton, yoloinputton) {
    var 同意位置 = FF([{ text: "个人信息保护指引", region: [0, device.height * 0.25, device.width, device.height * 0.8], text: "同意", region: [0, device.height * 0.25, device.width, device.height * 0.8], text: "不同意", region: [0, device.height * 0.25, device.width, device.height * 0.8], },], inputton);
    if (同意位置.success) {
        var 同意按钮位置 = FWW("同意", inputton, 0, device.height * 0.25, device.width, device.height * 0.8)
        if (同意按钮位置) {
            console.log("同意进入app");
            sleep(1000);
            hid.mouseClick(同意按钮位置.x, 同意按钮位置.y);
            sleep(5000);
            return true;
        }
    }
}
//未登录打开APP可能会出现的弹窗
function 未登录红包弹窗(inputton, yoloinputton) {
    var 未登录红包弹窗位置 = FF([{ text: "您收到一个提现红包", region: [0, 0, device.width, device.height], }, { text: "開", region: [0, 0, device.width, device.height], },], inputton);
    if (未登录红包弹窗位置.success) {
        console.log("打开红包");
        sleep(1000);
        var 打开红包位置 = 未登录红包弹窗位置.rigion.find((item) =>
            item.text.includes("開")
        ).center;
        hid.mouseClick(打开红包位置[0], 打开红包位置[1]);
        sleep(3000);
        广告模块();
        return true;
    }
}
//app的登录界面
function 登录界面(inputton, yoloinputton) {
    var 登录界面位置 = FF([{ text: "微信登录", region: [0, device.height / 2, device.width, device.height * 0.8], }, { text: "趣刷", region: [0, device.height * 0.2, device.width, device.height * 0.4], }, { text: "已阅读", region: [0, device.height * 0.4, device.width, device.height * 0.8], },], inputton);
    if (登录界面位置.success) {
        var 同意协议位置 = FW("已阅读", inputton, 0, device.height * 0.4, device.width, device.height * 0.8);
        console.log("已阅读协议");
        sleep(500);
        hid.mouseClick(同意协议位置.left - 100, 同意协议位置.y);
        sleep(500);
        var 微信登录位置 = 登录界面位置.rigion.find((item) =>
            item.text.includes("微信登录")
        ).center;
        console.log("微信登录");
        sleep(500);
        hid.mouseClick(微信登录位置[0], 微信登录位置[1]);
        sleep(5000);
    }
}
//微信授权界面
function 微信授权界面(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "趣刷短视频", region: [0, 0, device.width, device.height * 0.3], }, { text: "申请使用", region: [0, 0, device.width, device.height * 0.3], }, { text: "允许", region: [0, device.height * 0.6, device.width, device.height], }, { text: "拒绝", region: [0, device.height * 0.6, device.width, device.height], },], inputton);
    if (底部字体.success) {
        let 我的按钮位置 = 底部字体.rigion.find((item) =>
            item.text.includes("允许")
        ).center;
        console.log("微信授权界面允许");
        hid.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
        sleep(3000);
        return true;
    }
}
//看完广告弹出结翻倍界面
function 继续翻倍(inputton, yoloinputton) {
    var 继续翻倍弹窗位置 = FF([{ text: "入账成功", region: [0, 0, device.width, device.height], }, { text: "继续翻倍", region: [0, 0, device.width, device.height], },], inputton);
    if (继续翻倍弹窗位置.success) {
        console.log("继续翻倍");
        sleep(1000);
        var 继续翻倍按钮 = 继续翻倍弹窗位置.rigion.find((item) =>
            item.text.includes("继续翻倍")
        ).center;
        hid.mouseClick(继续翻倍按钮[0], 继续翻倍按钮[1]);
        sleep(3000);
        广告模块();
        return true;
    }
}
//签到成功后的弹窗
function 签到成功弹窗(inputton, yoloinputton) {
    var 签到成功弹窗弹窗位置 = FF([{ text: "已连续签到", region: [0, device.height * 0.2, device.width * 0.9, device.height * 0.5], }, { text: "看视频翻倍", region: [0, device.height * 0.2, device.width * 0.9, device.height * 0.5], },], inputton);
    if (签到成功弹窗弹窗位置.success) {
        console.log("签到后弹窗");
        sleep(1000);
        var 打开弹窗位置 = 签到成功弹窗弹窗位置.rigion.find((item) =>
            item.text.includes("看视频翻倍")
        ).center;
        hid.mouseClick(打开弹窗位置[0], 打开弹窗位置[1]);
        sleep(5000);
        广告模块();
        return true
    }
}
//打开APP
function 打开APP() {
    launchPackage(APP_PACKAGE_NAME);
    sleep(50);
}
//退出APP
function 退出APP() {
    utils.clearAppBackground(hid, yolo, 1500)
}
//广告模块
function 广告模块() {
    var 广告模块识别结果;
    var 广告模块yoloX识别结果;
    for (广告循环次数 = 0; 广告循环次数 < 15; 广告循环次数++) {
        console.log("进入广告模块正在处理");
        当前img = utils.screenshots();
        广告模块yoloX识别结果 = 识别全屏yoloX();
        广告模块识别结果 = 识别全屏OCR();
        当前img.recycle()
        //广告授权流程
        let 广告授权 = FF([{ text: "权限申请", region: [0, device.height * 0.3, device.width, device.height * 0.5], }, { text: "拒绝", region: [0, device.height * 0.3, device.width, device.height * 0.7], }, { text: "同意去开启", region: [0, device.height * 0.3, device.width, device.height * 0.7], }], 广告模块识别结果);
        if (广告授权.success) {
            console.log("关闭个性化广告权限");
            let 拒绝按钮位置 = 广告授权.rigion.find((item) =>
                item.text.includes("拒绝")
            ).center;
            hid.mouseClick(拒绝按钮位置[0], 拒绝按钮位置[1]);
            sleep(1000);
        } else {
            var 判断是否在广告界面 = FF([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height], },], 广告模块识别结果);
            var 判断是否在任务界面 = FW("开宝箱得金币", 广告模块识别结果, 0, device.height * 0.8, device.width, device.height);
            var 判断是否在任务界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height], }, { text: "分", region: [0, device.height * 0.8, device.width, device.height], }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height], },], 广告模块识别结果);
            if (判断是否在广告界面.success || 判断是否在任务界面 || 判断是否在任务界面倒计时.success) {
                console.log("广告模块调用结束");
                break;
            } else {
                if (再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                    sleep(500);
                } else {
                    if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else {
                        let 判断情况 = 逛街类广告(广告模块识别结果, 广告模块yoloX识别结果);
                        if (判断情况 == 1) {
                            正在逛街()
                        } else if (判断情况 == 2) {
                            去看下载领取奖励()
                        } else {
                            if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
                                sleep(500);
                            } else {
                                if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
                                    sleep(500);
                                } else {
                                    if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
                                        sleep(500);
                                    } else {
                                        if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
                                            sleep(500);
                                        } else {
                                            if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
                                                sleep(500);
                                            } else {
                                                if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                                                    sleep(500);
                                                } else {
                                                    if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
                                                        sleep(500);
                                                    } else {
                                                        广告退出(广告模块识别结果, 广告模块yoloX识别结果);
                                                    }
                                                }
                                            }
                                        }
                                    }
                                }
                            }
                        }
                    }
                }
            }
        }
        sleep(500);
    }
}
//广告子功能
//寻找跳过和X
function 广告退出(inputton, yoloinputton) {
    var 右上X位置 = 右上角X(inputton, yoloinputton);
    if (右上X位置) {
        var 读取时间 = 读秒(inputton, yoloinputton);
        if (读取时间) {
            console.log("广告播放中等待关闭");
            sleep(500);
        } else {
            let 界面判断 = FW("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
            let 界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height], text: "分", region: [0, device.height * 0.8, device.width, device.height], text: "秒", region: [0, device.height * 0.8, device.width, device.height], },], inputton);
            if (界面判断 || 界面倒计时.success) {
                console.log("当前不在广告界面");
            } else {
                console.log("关闭广告");
                hid.keyBack();
                sleep(500);
                hid.mouseClick(右上X位置.x, 右上X位置.y);
                sleep(2000);
                // if (界面倒计时.success) {
                //   console.log("当前不在广告界面");
                // } else {
                // }
            }
        }
    } else {
        var 跳过位置 = 跳过(inputton, yoloinputton);
        if (跳过位置) {
            广告循环次数 = 0
            var 读取计时 = 读秒(inputton, yoloinputton);
            if (读取计时) {
                if (yoloinputton) {
                    let 右下角是否有X = yoloinputton
                    if (右下角是否有X.x >= device.width * 0.8 && 右下角是否有X.x <= device.width && 右下角是否有X.y >= device.height * 0.6 && 右下角是否有X.y <= device.height * 0.72) {
                        console.log("关闭广告中右下角退出按钮");
                        hid.mouseClick(右下角是否有X.x, 右下角是否有X.y);
                        sleep(1000);
                    }
                } else {
                    console.log("广告播放中等待关闭");
                    sleep(500);
                }
            } else {
                var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
                if (判断右边数字.match(/\d+/g)) {
                    console.log("广告播放中继续等待");
                    sleep(500);
                } else {
                    let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                    if (是否需要点击) {
                        console.log("点击广告可领取奖励");
                        hid.mouseClick(device.width * 0.5, device.height * 0.95);
                        sleep(5000);
                        hid.keyBack();
                        关闭快应用广告(5000)
                    } else {
                        console.log("跳过广告");
                        hid.keyBack();
                        sleep(500);
                        hid.mouseClick(跳过位置.region - 20, 跳过位置.y);
                        sleep(2000);
                    }
                }
            }
        }
    }
}
/////////////
function 再看一个获取更多奖励(inputton, yoloinputton) {
    var 再看一个获取更多奖励按钮 = FW("再看一个获取更多奖励", inputton, 0, device.height * 0.6, device.width, device.height * 0.8);
    if (再看一个获取更多奖励按钮) {
        console.log("再看一个获取更多奖励");
        hid.mouseClick(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
        广告循环次数 = 0;
        sleep(500);
        return true;
    }
    // var 再看一个获取更多奖励按钮 = FW("坚持退出", inputton, 0, device.height * 0.6, device.width, device.height * 0.8);
    // if (再看一个获取更多奖励按钮) {
    //   console.log("坚持退出");
    //   hid.mouseClick(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
    //   sleep(500);
    //   return true;
    // }
}
//
function 我要直接拿奖励(inputton, yoloinputton) {
    var 我要直接拿奖励按钮 = FW("我要直接", inputton, 0, device.height * 0.5, device.width, device.height * 0.8);
    if (我要直接拿奖励按钮) {
        if (yoloinputton) {
            if (yoloinputton.x >= 我要直接拿奖励按钮.x - 241 && yoloinputton.x <= 我要直接拿奖励按钮.x && yoloinputton.y >= 我要直接拿奖励按钮.y, + 400 && yoloinputton.y <= 我要直接拿奖励按钮.y + 500) {
                console.log("关闭直接拿奖励");
                hid.mouseClick(yoloinputton.x, yoloinputton.y);
                广告循环次数 = 0
                return true;
            }
        }
        var 检测时间 = FW("自动放弃", inputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
        if (检测时间) {
            console.log("检测时间:" + 检测时间.text.match(/\d+/g)[0] * 1000);
            sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000)
            广告循环次数 = 0
            return null;
        } else {
            console.log("我要直接拿奖励")
            let 离开时间 = 读秒(inputton, yoloinputton);
            hid.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
            广告循环次数 = 0
            if (离开时间) {
                sleep(3000);
                关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                sleep(3000);
                关闭快应用广告(5000);
                return true;
            }
        }
    } else {
        return null;
    }
}
//
function 抓住奖励机会(inputton, yoloinputton) {
    var 抓住奖励机会按钮 = FF([{ text: "抓住奖励机会", region: [0, device.height / 2, device.width, device.height], }, { text: "放弃奖励离开", region: [0, device.height / 2, device.width, device.height], },], inputton);
    if (抓住奖励机会按钮.success) {
        广告循环次数 = 0
        console.log("抓住奖励机会");
        let 按钮位置 = 抓住奖励机会按钮.rigion.find((item) =>
            item.text.includes("抓住奖励机会")
        ).center;
        hid.mouseClick(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
}
//
function 继续观看(inputton, yoloinputton) {
    var 继续观看按钮位置 = FW("继续观看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (继续观看按钮位置) {
        var 右下角时间检测 = FF([{ text: "仅剩", region: [device.width / 2, device.height * 0.7, device.width, device.height * 0.9], }, { text: "失效", region: [device.width / 2, device.height * 0.7, device.width, device.height * 0.9], },], inputton);
        if (右下角时间检测.success) {
            广告循环次数 = 0
            if (yoloinputton.x >= device.width / 2 && yoloinputton.x <= device.width && yoloinputton.y >= device.height * 0.7 && yoloinputton.y <= device.height * 0.9) {
                console.log("关闭薅羊毛倒计时窗口");
                hid.mouseClick(yoloinputton.x, yoloinputton.y);
                sleep(1000);
            }
        } else {
            console.log("继续观看");
            广告循环次数 = 0
            hid.mouseClick(继续观看按钮位置.x, 继续观看按钮位置.y);
            sleep(1000);
            return true;
        }
    }
}
//
function 放弃福利(inputton, yoloinputton) {
    var 放弃福利按钮位置 = FW("放弃福利", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (放弃福利按钮位置) {
        广告循环次数 = 0
        console.log("放弃福利");
        hid.mouseClick(放弃福利按钮位置.x, 放弃福利按钮位置.y);
        sleep(1000);
        return true;
    }
}
//
function 留下看看(inputton, yoloinputton) {
    var 留下看看按钮位置 = FW("留下看看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (留下看看按钮位置) {
        广告循环次数 = 0
        console.log("留下看看");
        hid.mouseClick(留下看看按钮位置.x, 留下看看按钮位置.y);
        sleep(3000);
        return true;
    }
}
//
function 残忍离开(inputton, yoloinputton) {
    var 残忍离开按钮位置 = FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (残忍离开按钮位置) {
        广告循环次数 = 0
        console.log("残忍离开");
        hid.mouseClick(残忍离开按钮位置.x, 残忍离开按钮位置.y);
        sleep(1000);
        return true;
    }
}
//
function 去领取奖励(inputton, yoloinputton) {
    var 去领取奖励广告 = FF([{ text: "去领取奖励", region: [0, device.height / 2, device.width, device.height], }, { text: "坚持退出", region: [0, device.height / 2, device.width, device.height], },], inputton);
    if (去领取奖励广告.success) {
        console.log("去领取奖励");
        let 按钮位置 = 去领取奖励广告.rigion.find((item) =>
            item.text.includes("去领取奖励")
        ).center;
        广告循环次数 = 0
        hid.mouseClick(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
}
//
function 返回继续体验(inputton, yoloinputton) {
    var 返回继续体验广告 = FW("返回继续体验", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (返回继续体验广告) {
        console.log("返回继续体验");
        let 离开时间 = 读秒(inputton, yoloinputton);
        if (离开时间) {
            hid.mouseClick(返回继续体验广告.x, 返回继续体验广告.y);
            广告循环次数 = 0
            if (离开时间) {
                sleep(5000);
                关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                sleep(5000);
                关闭快应用广告(5000);
                return true;
            }
        }
        return false;
    }
}
//
function 右上角X(inputton, yoloinputton) {
    var 右上X位置 = yoloinputton
    if (右上X位置) {
        if (右上X位置.x >= device.width * 0.7 && 右上X位置.x <= device.width && 右上X位置.y >= 0 && 右上X位置.y <= device.height / 10) {
            return 右上X位置;
        } else {
            return false;
        }
    }
    return false;
}
//
function 读秒(inputton, yoloinputton) {
    let 时间位置 = FW("秒", inputton, 0, 0, device.width, device.height * 0.2);
    if (时间位置) {
        if (时间位置.text.match(/\d+/g)) {
            广告循环次数 = 0
            return Number(时间位置.text.match(/\d+/g)[0]);
        }
    } else {
        let S = FW("S", inputton, 0, 0, device.width, device.height * 0.2);
        if (S) {
            if (S.text.match(/\d+/g)) {
                广告循环次数 = 0
                return Number(S.text.match(/\d+/g)[0]);
            }
        } else {
            let s = FW("s", inputton, 0, 0, device.width, device.height * 0.2);
            if (s) {
                if (s.text.match(/\d+/g)) {
                    广告循环次数 = 0
                    return Number(s.text.match(/\d+/g)[0]);
                }
            }
        }
    }
    return null;
}
//
function 跳过(inputton, yoloinputton) {
    var 跳过位置 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
    if (跳过位置) {
        return 跳过位置;
    } else {
        return false;
    }
}
//
function 点击广告可领取(inputton, yoloinputton) {
    let 点击广告可领取位置 = FW("点击广告可领取", inputton, 0, 0, device.width, device.height * 0.3);
    if (点击广告可领取位置) {
        return 点击广告可领取位置;
    }
}
//处理快应用广告
function 关闭快应用广告(自定义延迟time) {
    var 循环的条件 = true
    var 查找结果
    while (循环的条件 == true) {
        当前img = utils.screenshots();
        let 设备型号查询 = device.brand;
        let 机器型号OCR = 识别全屏OCR();
        if (设备型号查询 == "Redmi") {
            查找结果 = 识别全屏yoloX();
        } else if (设备型号查询 == "vivo") {
            查找结果 = FWW("清除", 机器型号OCR, 0, device.height * 0.6, device.width, device.height * 0.9);
        } else {
            查找结果 = 全屏识别指定yoloTrash();
        }
        当前img.recycle();
        if (查找结果) {
            sleep(1000);
            console.log("找到系统功能界面");
            // let 应用app的名称 = FW("辣椒极速版", device.width * 0.15, 0, device.width * 0.87, device.height * 0.5);
            // if (应用app的名称) {
            //   hid.mouseClick(应用app的名称.x, 应用app的名称.y + 300);
            //   console.log("返回到APP");
            //   循环的条件 = false
            // } else {
            //   hid.mouseSwipe1(random(344, 711), 1666, random(343, 648), 266, 3, 2);
            // }
            循环的条件 = false
            sleep(自定义延迟time);
            console.log("返回到APP");
            打开APP();
            sleep(1000);
            hid.keyBack();
        } else {
            console.log("尝试关闭快应用广告");
            hid.keyRecent();
            sleep(8000)
        }
    }
}
//逛街类广告
function 逛街类广告(inputton, yoloinputton) {
    let 判断逛街类广告 = FW("再逛", inputton, 0, 0, device.width, device.height * 0.2);
    if (判断逛街类广告) {
        广告循环次数 = 0
        console.log("进入逛街类广告");
        return 1;
    }
    let 判断逛街类广告等待 = FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2], }, { text: "下载可", region: [0, 0, device.width, device.height * 0.2], }, { text: "秒", region: [0, 0, device.width, device.height * 0.2], },], inputton);
    if (判断逛街类广告等待.success) {
        console.log("逛街类广告等待中");
        广告循环次数 = 0
        return 2;
    }
}
//
function 正在逛街() {
    var 查找逛街位置;
    var 查找逛街位置标签;
    var 逛街广告模块识别结果
    var 逛街广告模块yoloX识别结果
    for (查找逛街位置 = 0; 查找逛街位置 < 5; 查找逛街位置++) {
        当前img = utils.screenshots();
        逛街广告模块yoloX识别结果 = 识别全屏yoloX();
        逛街广告模块识别结果 = 识别全屏OCR();
        当前img.recycle()
        查找逛街位置标签 = FW("再逛", 逛街广告模块识别结果, 0, 0, device.width, device.height * 0.3);
        if (查找逛街位置标签) {
            查找逛街位置 = 0;
            var 是否有弹窗 = 逛街广告模块yoloX识别结果;
            if (是否有弹窗) {
                if (是否有弹窗.x >= 0 && 是否有弹窗.x <= device.width && 是否有弹窗.y >= device.height * 0.5 && 是否有弹窗.y <= device.height * 0.9) {
                    console.log("关闭逛街弹窗");
                    hid.mouseClick(是否有弹窗.x, 是否有弹窗.y);
                    sleep(1000);
                }
            } else {
                let 逛街继续观看按钮 = FW("继续观看", 逛街广告模块识别结果, 0, device.height / 2, device.width, device.height * 0.9);
                if (逛街继续观看按钮) {
                    hid.mouseClick(逛街继续观看按钮.x, 逛街继续观看按钮.y);
                    sleep(2000);
                } else {
                    console.log("正在广告逛街");
                    hid.mouseSwipe1(random(344, 711), 1800, random(343, 648), 466, 3, 2);
                    sleep(3000);
                }
            }
        } else {
            hid.keyBack();
        }
        console.log("未识别到逛街广告界面");
        sleep(500);
    }
}
//
function 去看下载领取奖励() {
    var 去看下载领取奖励按钮循环 = true;
    var 去看下载领取奖励按钮;
    var 去看下载广告模块识别结果;
    var 去看下载广告模块yoloX识别结果;
    while (去看下载领取奖励按钮循环) {
        当前img = utils.screenshots();
        去看下载广告模块yoloX识别结果 = 识别全屏yoloX();
        去看下载广告模块识别结果 = 识别全屏OCR();
        当前img.recycle()
        去看下载领取奖励按钮 = FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2], },
        { text: "下载可", region: [0, 0, device.width, device.height * 0.2], },
        { text: "秒", region: [0, 0, device.width, device.height * 0.2], },], 去看下载广告模块识别结果);
        if (去看下载领取奖励按钮.success) {
            console.log("等待自动放弃");
        } else {
            去看下载领取奖励按钮循环 = false;
            console.log("计时结束");
        }
        sleep(500);
    }
}
//功能函数////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolofindOne(当前img, yoloName, labels, region, config) {
    region = region || [0, 0, $device.width, $device.height];
    config = config || yoloConfig.find((e) => e.model === yoloName).config;
    var bbox = yolo.detect(当前img, config.prob, config.nms, config.size, yoloName);
    var filterBbox = bbox.filter((e) => {
        var x = e.x1 + (e.x2 - e.x1) / 2;
        var y = e.y1 + (e.y2 - e.y1) / 2;
        return (
            labels.includes(e.label) &&
            x > region[0] &&
            x < region[2] &&
            y > region[1] &&
            y < region[3]
        );
    });
    // console.log(filterBbox);
    if (filterBbox.length === 0) {
        return null;
    }
    return {
        x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
        y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
    };
};
///////////
function 识别全屏OCR() {
    var ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var confidence = 0.3;
    var result = ppOCR.ocr(当前img.bitmap, confidence, [0, 0, device.width, device.height], scale);
    ppOCR.exit()
    return result;
}
function 识别全屏yoloX() {
    return yolofindOne(当前img, "2", ["X"]);
}
function 全屏识别指定yoloTrash() {
    return yolofindOne(当前img, "trash", ["trash"]);
}
function 跳过最左边是否有数字(inputton, yoloinputton) {
    let 判断跳过的坐标 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
    if (判断跳过的坐标) {
        let skipElement = inputton.find(item => item.text.includes("跳过"));
        let validItems = inputton.filter(item => item.center[1] < skipElement.region[3] && item.center[1] > skipElement.region[1]);
        let leftmostItem = validItems.reduce((prev, curr) => curr.center[0] < prev.center[0] ? curr : prev, validItems[0]);
        return leftmostItem.text;
    }
    return false;
}
//查找文字判断多个预选的文字是否在预定的区域内
function FF(searchs, rigion) {
    var success = searchs.every((target) => {
        return rigion.some((item) => {
            return (item.text.includes(target.text) && item.center[0] >= target.region[0] && item.center[0] <= target.region[2] && item.center[1] >= target.region[1] && item.center[1] <= target.region[3]);
        });
    });
    return {
        success, rigion: rigion.filter((item) => searchs.find((i) => item.text.includes(i.text))),
    };
}
//查找指定的文字是否在预定的区域内
function FW(Word, KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var result = KKresult;
    var resultfn = result.filter((item) => item.text.includes(Word));
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        if (x >= XTOP && x <= XBOTTOM && y >= YTOP && y <= YBOTTOM) {
            return { x, y, text: resultfn[0].text, region: resultfn[0].region[2], left: resultfn[0].region[0] };
        }
        return null;
    }
}
//查找指定的文字是否在预定的区域内绝对相等
function FWW(Word, YYresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var result = YYresult;
    var resultfn = result.filter((item) => item.text === Word);
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        if (x >= XTOP && x <= XBOTTOM && y >= YTOP && y <= YBOTTOM) {
            return { x, y, text: resultfn[0].text };
        }
    }
    return null;
}
//命名配置文件的功能
function getCurrentDateYyyyMmDd() {
    const now = new Date();
    const year = now.getFullYear();
    const month = (now.getMonth() + 1).toString().padStart(2, "0"); // 月份从0开始
    const day = now.getDate().toString().padStart(2, "0");
    return `${year}${month}${day}`;
}
//读取TXT文件指定行
function readSpecificLine(filePath, lineNumber) {
    let writer = files.open(filePath, "r");
    let content = writer.read();
    let lines = content.split("\n");
    if (lineNumber < 1 || lineNumber > lines.length) {
        writer.close();
        return null;
    }
    writer.close();
    return lines[lineNumber - 1].trim();
}
//写入TXT文件指定行
function writeToSpecificLine(filePath, lineNumber, newContent) {
    let file = open(filePath, "r");
    let lines = file.readlines();
    file.close();
    if (lineNumber < 1 || lineNumber > lines.length + 1) {
        return;
    }
    if (lineNumber <= lines.length) {
        lines[lineNumber - 1] = newContent;
    } else {
        return;
    }
    file = open(filePath, "w");
    file.writelines(lines);
    file.close();
}
//获取时间倒计时
function timeStringToSeconds(timeStr) {
    let match = timeStr.match(/(?:(\d+)时)?(?:(\d+)分)?(?:(\d+)秒)?/);
    if (!match) return 0;
    let hours = parseInt(match[1] || 0);
    let minutes = parseInt(match[2] || 0);
    let seconds = parseInt(match[3] || 0);
    return hours * 3600 + minutes * 60 + seconds;
}
//脚本主运行程序
//开启脚本主程序


threads.start(function () {
    当前img = utils.screenshots();
    let aaa = 全屏识别指定yoloTrash()
    console.log(aaa);
    let bbb = 识别全屏OCR();
    当前img.recycle();
    微信授权界面(bbb, aaa)
});
