

var tools = require("../tools");
WX.tools = tools

var utils = tools.utils;
var storage = tools.storage;
let HID = new tools.Hid()
let YOLO = new tools.Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
])
var root = tools.root;
var adExactActivities = [
    "com.kuaishou.nebula/com.yxcorp.gifshow.ad.neo.video.award.AwardVideoPlayActivity",
    "com.kuaishou.nebula/com.yxcorp.gifshow.ad.neo.page.AdWebViewActivity"
]

function WX(config) {
    this.config = config || {};
    // 初始化ppOCR
    this.ppOCR = $plugins.load("com.daowuya.ppocrv3");
    this.ppOCR.init(false);
    this.hasCheckedLogin = false; // 添加登录检查标记
    this.buttonClickCount = {}; // 记录每个按钮的点击次数
    this.buttonMaxClicks = {  // 每个按钮的最大点击次数配置
        "default": 10,  // 默认限制10次
    };
}
// 添加按钮点击计数方法
WX.prototype.checkButtonClick = function (buttonText) {
    if (!this.buttonClickCount[buttonText]) {
        this.buttonClickCount[buttonText] = 0;
    }
    this.buttonClickCount[buttonText]++;

    // 获取按钮的最大点击次数限制，如果没有特别配置则使用默认值
    const maxClicks = this.buttonMaxClicks[buttonText] || this.buttonMaxClicks.default;

    if (this.buttonClickCount[buttonText] >= maxClicks) {
        utils.log(`按钮 ${buttonText} 已达到最大点击次数限制 ${maxClicks} 次`);
        return false;
    }
    return true;
}
WX.prototype.弹窗X = function (inputton, yoloinputton) {
    var 弹窗X位置 = this.过滤yolo("X", yoloinputton, 0, 0, device.width, device.height)
    if (弹窗X位置) {
        utils.log("关闭运行中广告弹窗");
        this.点击屏幕(弹窗X位置.x, 弹窗X位置.y);
        sleep(1000);
        return true;
    }
}
//弹出权限
WX.prototype.弹出打开权限 = function () {
    var 允许按钮;
    var 打开按钮;
    var 始终允许按钮;
    var 允许识别结果;
    for (let i = 0; i < 3; i++) {
        允许识别结果 = this.识别全屏OCR();
        始终允许按钮 = this.FW("始终", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        允许按钮 = this.FWW("允许", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        打开按钮 = this.FWW("打开", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        if (始终允许按钮) {
            utils.log("始终允许");
            this.点击屏幕(始终允许按钮.x, 始终允许按钮.y);
            sleep(500);
        }
        if (允许按钮) {
            utils.log("允许");
            this.点击屏幕(允许按钮.x, 允许按钮.y);
            break;
        } else if (打开按钮) {
            utils.log("允许打开");
            this.点击屏幕(打开按钮.x, 打开按钮.y);
            break;
        } else {
            utils.log("未找到相关点击对象");
            sleep(500);
        }
    }
}
//初始打开app可能会出现的界面
WX.prototype.欢迎界面 = function (inputton, yoloinputton) {
    var 同意位置 = this.FF([{ text: "同意", region: [0, 0, device.width, device.height] }, { text: "不同意", region: [0, 0, device.width, device.height] }], inputton);
    if (同意位置.success) {
        var 同意按钮位置1 = this.FWW("同意", inputton, 0, 0, device.width, device.height)
        var 同意按钮位置2 = this.FWW("同意并继续", inputton, 0, 0, device.width, device.height)

        if (同意按钮位置1) {
            utils.log("同意进入app");
            sleep(1000);
            this.点击屏幕(同意按钮位置1.x, 同意按钮位置1.y);
            sleep(5000);
            return true;
        } else if (同意按钮位置2) {
            utils.log("同意进入app");
            sleep(1000);
            this.点击屏幕(同意按钮位置2.x, 同意按钮位置2.y);
            sleep(5000);
            return true;
        }
    }
}
//广告模块
////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
WX.prototype.广告模块 = function () {
    var 广告模块识别结果;
    var 广告模块yoloX识别结果;
    for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
        let 脚本运行条件 = this.checkExitConditions();
        if (脚本运行条件 == "时间到") {
            return;
        } else if (脚本运行条件 == "配置更新") {
            return;
        }
        if (root.isInApp(this.config.APP_PACKAGE_NAME)) {
            utils.log("进入广告模块正在处理");
            广告模块yoloX识别结果 = this.识别全屏yoloX();
            sleep(100);
            广告模块识别结果 = this.识别全屏OCR();
            //广告授权流程
            let 广告授权 = this.FF([{ text: "权限申请", region: [0, device.height * 0.3, device.width, device.height * 0.5] }, { text: "拒绝", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "同意去开启", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], 广告模块识别结果);
            if (广告授权.success) {
                utils.log("关闭个性化广告权限");
                let 拒绝按钮位置 = 广告授权.rigion.find((item) =>
                    item.text.includes("拒绝")
                ).center;
                this.点击屏幕(拒绝按钮位置[0], 拒绝按钮位置[1]);
                sleep(1000);
            } else {
                //判断是否还处在广告内,根据当前app修改
                // var 判断是否在主界面 = FF([{ text: "首页", region: [0, device.height * 0.8, device.width, device.height], }, { text: "热门", region: [0, device.height * 0.8, device.width, device.height], }, { text: "发现", region: [0, device.height * 0.8, device.width, device.height], }, { text: "我的", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
                // var 判断是否在任务界面 = FW("开宝箱得金币", 广告模块识别结果, 0, device.height * 0.8, device.width, device.height);
                // var 判断是否在任务界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], 广告模块识别结果);
                // var 判断是否在提现界面 = FF([{ text: "微信", region: [0, device.height * 0.3, device.width, device.height] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height] }], 广告模块识别结果);
                //判断是否还处在广告内,根据当前app修改
                if (!root.isInAdPage(null, adExactActivities)) {
                    utils.log("广告模块调用结束");
                    return;
                } else {
                    if (this.再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.进入微信程序(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.立即前往(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.取消(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.看视频再得(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.坚持退出(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (this.正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else {
                        this.广告退出(广告模块识别结果, 广告模块yoloX识别结果);
                    }
                    sleep(500);
                }
            }
        } else {
            utils.log("当前广告未在指定APP界面内,切换回APP")
            this.点击屏幕(device.width / 2, device.height / 2)
            sleep(500)
            this.打开APP()
            sleep(500)
        }
    }
    广告循环结束 = 1;
    utils.log("广告模块循环结束");
}
//广告子功能
//寻找跳过和X
WX.prototype.广告退出 = function (inputton, yoloinputton) {
    var 跳过位置 = this.跳过(inputton, yoloinputton);
    if (跳过位置) {
        var 读取计时 = this.读秒(inputton, 0, 跳过位置.y - 40, device.width, 跳过位置.y + 40);
        var 读取计时左 = this.读秒(inputton, device.width * 0.06, device.height * 0.09, device.width * 0.37, device.height * 0.26);
        if (读取计时 || 读取计时左) {
            if (yoloinputton) {
                let 右下角是否有X = this.过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                if (右下角是否有X) {
                    utils.log("关闭广告中右下角退出按钮");
                    this.点击屏幕(右下角是否有X.x, 右下角是否有X.y);
                    sleep(1000);
                }
            } else {
                let 是否需要点击 = this.点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = this.体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    utils.log("去体验可领取奖励");
                    this.点击屏幕(device.width * 0.5, device.height * 0.5);
                    sleep(1000);
                    this.点击返回键();
                    // this.关闭快应用广告(20000)
                } else if (是否需要点击) {
                    utils.log("点击广告可领取奖励");
                    this.点击屏幕(device.width * 0.5, device.height * 0.9);
                    sleep(1000);
                    this.点击返回键();
                    // this.关闭快应用广告(5000)
                } else {
                    utils.log("广告播放中等待关闭");
                    sleep(500);
                }
            }
        } else {
            var 判断右边数字 = this.跳过最左边是否有数字(inputton, yoloinputton);
            utils.log("左上计时:" + 判断右边数字);
            if (判断右边数字.match(/\d+/g)) {
                if (yoloinputton) {
                    let 右下角是否有X = this.过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                    if (右下角是否有X) {
                        utils.log("关闭广告中右下角弹弹窗");
                        this.点击屏幕(右下角是否有X.x, 右下角是否有X.y);
                        sleep(判断右边数字.match(/\d+/g)[0] * 1000);
                    }
                } else {
                    utils.log("广告播放中继续等待");
                    sleep(500);
                }
            } else {
                let 右下角是否有X = this.过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                let 是否需要点击 = this.点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = this.体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    utils.log("去体验可领取奖励");
                    this.点击屏幕(device.width * 0.5, device.height * 0.5);
                    sleep(1000);
                    this.点击返回键();
                    // this.关闭快应用广告(20000)
                } else if (是否需要点击) {
                    utils.log("点击广告可领取奖励");
                    this.点击屏幕(device.width * 0.5, device.height * 0.9);
                    sleep(1000);
                    this.点击返回键();
                    // this.关闭快应用广告(5000)
                } else if (右下角是否有X) {
                    utils.log("发现右下角弹窗");
                    this.点击屏幕(右下角是否有X.x, 右下角是否有X.y);
                    sleep(30000);
                } else {
                    utils.log("跳过广告");
                    this.点击屏幕(跳过位置.region - 20, 跳过位置.y);
                    sleep(2000);
                    if (root.isInAdPage(null, adExactActivities)) {
                        this.点击返回键();
                    }
                }
            }
        }
    } else {
        var 右上X位置 = this.右上角X(inputton, yoloinputton);
        if (右上X位置) {
            var 读取时间 = this.读秒(inputton, 0, 右上X位置.y - 40, device.width, 右上X位置.y + 40);
            if (读取时间) {
                utils.log("广告播放中等待关闭");
                sleep(500);
            } else {
                let 界面判断 = this.FW("开宝箱得金币", inputton, 0, device.height * 0.8, device.width, device.height);
                let 界面倒计时 = this.FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "分", region: [0, device.height * 0.8, device.width, device.height] }, { text: "秒", region: [0, device.height * 0.8, device.width, device.height] }], inputton);
                if (界面判断 || 界面倒计时.success) {
                    utils.log("当前不在广告界面");
                } else {
                    utils.log("关闭广告");
                    this.点击屏幕(右上X位置.x, 右上X位置.y);
                    sleep(2000);
                    if (root.isInAdPage(null, adExactActivities)) {
                        this.点击返回键();
                    }
                }
            }
        } else {
            sleep(2000);
            this.点击返回键();
        }
    }
}
/////////////
WX.prototype.再看一个获取更多奖励 = function (inputton, yoloinputton) {
    var 再看一个获取更多奖励按钮 = this.FW("再看一个获取更多奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
    if (再看一个获取更多奖励按钮) {
        this.点击屏幕(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
        sleep(500);
        utils.log("再看一个获取更多奖励");
        return true;
    }
}
//
WX.prototype.我要直接拿奖励 = function (inputton, yoloinputton) {
    var 我要直接拿奖励按钮 = this.FW("我要直接", inputton, 0, device.height * 0.5, device.width, device.height * 0.8);
    if (我要直接拿奖励按钮) {
        if (yoloinputton) {
            let 判断X位置 = this.过滤yolo("X", yoloinputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, + 400, 我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y + 500)
            if (判断X位置) {
                utils.log("关闭直接拿奖励");
                this.点击屏幕(判断X位置.x, 判断X位置.y);
                广告循环次数 = 0
                return true;
            }
        }
        var 检测时间 = this.FW("自动放弃", inputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
        if (检测时间) {
            if (检测时间.text.match(/\d+/g)) {
                sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000)
                广告循环次数 = 0
                return true;
            } else {
                广告循环次数 = 0
                return true;
            }
        } else {
            let 右上角跳过 = this.跳过(inputton, yoloinputton);
            if (右上角跳过) {
                let 离开时间 = this.读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
                if (离开时间) {
                    utils.log("我要直接拿奖励");
                    this.点击屏幕(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                    this.点击home键();
                    广告循环次数 = 0
                    sleep(3000);
                    // this.关闭快应用广告(离开时间 * 1000 + 2000);
                    return true;
                } else {
                    utils.log("我要直接拿奖励");
                    this.点击屏幕(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                    this.点击home键();
                    广告循环次数 = 0
                    sleep(3000);
                    // this.关闭快应用广告(5000);
                    return true;
                }
            } else {
                utils.log("我要直接拿奖励");
                this.点击屏幕(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
                this.点击home键();
                广告循环次数 = 0
                sleep(3000);
                // this.关闭快应用广告(5000);
                return true;
            }
        }
    }
    return null;
}
//
WX.prototype.抓住奖励机会 = function (inputton, yoloinputton) {
    var 抓住奖励机会按钮 = this.FF([{ text: "抓住奖励机会", region: [0, device.height / 2, device.width, device.height] }, { text: "放弃奖励离开", region: [0, device.height / 2, device.width, device.height] }], inputton);
    if (抓住奖励机会按钮.success) {
        广告循环次数 = 0
        utils.log("抓住奖励机会");
        let 按钮位置 = 抓住奖励机会按钮.rigion.find((item) =>
            item.text.includes("抓住奖励机会")
        ).center;
        this.点击屏幕(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
}
//
WX.prototype.继续观看 = function (inputton, yoloinputton) {
    var 继续观看按钮位置 = this.FWW("继续观看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (继续观看按钮位置) {
        let 右下角X = this.过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
        if (右下角X) {
            utils.log("关闭底部弹窗");
            this.点击屏幕(右下角X.x, 右下角X.y);
            sleep(1000);
            return true;
        } else {
            utils.log("继续观看");
            广告循环次数 = 0
            this.点击屏幕(继续观看按钮位置.x, 继续观看按钮位置.y);
            sleep(1000);
            return true;
        }
    }
}
//
WX.prototype.放弃福利 = function (inputton, yoloinputton) {
    var 放弃福利按钮位置 = this.FW("放弃福", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (放弃福利按钮位置) {
        广告循环次数 = 0
        utils.log("放弃福利");
        this.点击屏幕(放弃福利按钮位置.x, 放弃福利按钮位置.y);
        sleep(1000);
        return true;
    }
}
//
WX.prototype.留下看看 = function (inputton, yoloinputton) {
    var 留下看看按钮位置 = this.FW("留下看看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (留下看看按钮位置) {
        广告循环次数 = 0
        utils.log("留下看看");
        this.点击屏幕(留下看看按钮位置.x, 留下看看按钮位置.y);
        sleep(3000);
        return true;
    }
}
//
WX.prototype.残忍离开 = function (inputton, yoloinputton) {
    var 残忍离开按钮位置 = this.FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (残忍离开按钮位置) {
        广告循环次数 = 0
        utils.log("残忍离开");
        this.点击屏幕(残忍离开按钮位置.x, 残忍离开按钮位置.y);
        sleep(1000);
        return true;
    }
}

WX.prototype.取消 = function (inputton, yoloinputton) {
    var 取消按钮位置 = this.FW("取消", inputton, 0, 0, device.width, device.height);
    if (取消按钮位置) {
        广告循环次数 = 0
        utils.log("取消");
        this.点击屏幕(取消按钮位置.x, 取消按钮位置.y);
        sleep(1000);
        return true;
    }
}

WX.prototype.看视频再得 = function (inputton, yoloinputton) {
    var 看视频再得按钮位置 = this.FW("看视频再得", inputton, 0, 0, device.width, device.height);
    if (看视频再得按钮位置) {
        广告循环次数 = 0
        // utils.log("看视频再得");
        if (看视频再得按钮位置.text.match(/\d+/)) {
            let 具体金币 = parseInt(看视频再得按钮位置.text.match(/\d+/)[0]);
            if (具体金币 > 1000) {
                utils.log("看视频再得" + 具体金币 + "金币");
                this.点击屏幕(看视频再得按钮位置.x, 看视频再得按钮位置.y);
                sleep(1000);
                return true;
            }
        }
    }
}

WX.prototype.坚持退出 = function (inputton, yoloinputton) {
    var 坚持退出按钮位置 = this.FW("坚持退出", inputton, 0, 0, device.width, device.height);
    if (坚持退出按钮位置) {
        广告循环次数 = 0
        utils.log("坚持退出");
        this.点击屏幕(坚持退出按钮位置.x, 坚持退出按钮位置.y);
        sleep(1000);
        return true;
    }
}

//
WX.prototype.去领取奖励 = function (inputton, yoloinputton) {
    var 去领取奖励广告 = this.FF([{ text: "去领取奖励", region: [0, device.height / 2, device.width, device.height] }, { text: "坚持退出", region: [0, device.height / 2, device.width, device.height] }], inputton);
    if (去领取奖励广告.success) {
        utils.log("去领取奖励");
        let 按钮位置 = 去领取奖励广告.rigion.find((item) =>
            item.text.includes("去领取奖励")
        ).center;
        广告循环次数 = 0
        this.点击屏幕(按钮位置[0], 按钮位置[1]);
        sleep(1000);
        return true;
    }
}
//
WX.prototype.返回继续体验 = function (inputton, yoloinputton) {
    var 返回继续体验广告 = this.FW("返回继续体验", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (返回继续体验广告) {
        let 右上角跳过 = this.跳过(inputton, yoloinputton);
        if (右上角跳过) {
            let 离开时间 = this.读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
            if (离开时间) {
                utils.log("返回继续体验");
                this.点击屏幕(返回继续体验广告.x, 返回继续体验广告.y);
                广告循环次数 = 0
                sleep(5000);
                // this.关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                utils.log("强制跳过广告");
                this.点击屏幕(右上角跳过.x, 右上角跳过.y);
                广告循环次数 = 0
                sleep(5000);
                return true;
            }
        }
        return false;
    }
}
//
WX.prototype.进入微信程序 = function (inputton, yoloinputton) {
    var 进入微信程序广告 = this.FW("进入微信小", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入微信程序广告) {
        utils.log("进入微信小程序试玩");
        let 离开时间 = this.读秒(inputton, 0, 0, device.width, device.width * 0.3);
        if (离开时间) {
            this.点击屏幕(进入微信程序广告.x, 进入微信程序广告.y);
            广告循环次数 = 0
            sleep(2000);
            // this.关闭快应用广告(离开时间 * 1000 + 2000);
            return true;
        } else {
            return false;
        }
    }
    return false;
}
//
WX.prototype.查看广告详情 = function (inputton, yoloinputton) {
    var 进入查询广告 = this.FW("查看广告详情", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入查询广告) {
        utils.log("查看广告详情");
        this.点击屏幕(进入查询广告.x, 进入查询广告.y);
        广告循环次数 = 0
        sleep(2000);
        // this.关闭快应用广告(2000);
        return true;
    }
    return false;
}
//
WX.prototype.立即前往 = function (inputton, yoloinputton) {
    var 立即前往广告 = this.FW("立即前往", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (立即前往广告) {
        utils.log("立即前往");
        this.点击屏幕(立即前往广告.x, 立即前往广告.y);
        广告循环次数 = 0
        sleep(2000);
        // this.关闭快应用广告(10000);
        return true;
    }
    return false;
}
//
WX.prototype.右上角X = function (inputton, yoloinputton) {
    if (yoloinputton) {
        var 右上X位置 = this.过滤yolo("X", yoloinputton, device.width * 0.6, 0, device.width, device.height * 0.1)
        var 右上X位置1 = this.过滤yolo("X", yoloinputton, 0, device.height * 0.1, device.width, device.height * 0.4)
        if (右上X位置) {
            return 右上X位置;
        } else if (右上X位置1) {
            this.点击屏幕(右上X位置1.x, 右上X位置1.y);
            return false;
        } else {
            return false;
        }

    }
}
//
WX.prototype.读秒 = function (inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    let 时间位置 = this.FW("秒", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
    if (时间位置) {
        if (时间位置.text.match(/\d+/g)) {
            return Number(时间位置.text.match(/\d+/g)[0]);
        }
    } else {
        let S = this.FW("S", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
        if (S) {
            if (S.text.match(/\d+/g)) {
                return Number(S.text.match(/\d+/g)[0]);
            }
        } else {
            let s = this.FW("s", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
            if (s) {
                if (s.text.match(/\d+/g)) {
                    return Number(s.text.match(/\d+/g)[0]);
                }
            }
        }
    }
    return 0;
}
//
WX.prototype.跳过 = function (inputton, yoloinputton) {
    var 跳过位置 = this.FW("跳过", inputton, 0, 0, device.width, device.height * 0.5);
    if (跳过位置) {
        if (跳过位置.y > device.height * 0.1) {
            this.点击屏幕(跳过位置.x + 跳过位置.width, 跳过位置.y);
            sleep(800);
            return false;
        } else if (跳过位置.y < device.height * 0.2) {
            return 跳过位置;
        }
        return false;
    } else {
        return false;
    }
}
//
WX.prototype.点击广告可领取 = function (inputton, yoloinputton) {
    let 点击广告可领取位置 = this.FW("点击广告可领取", inputton, 0, 0, device.width, device.height * 0.1);
    if (点击广告可领取位置) {
        return 点击广告可领取位置;
    }
}
//
WX.prototype.体验可领取奖励 = function (inputton, yoloinputton) {
    let 体验可领取奖励位置 = this.FF([{ text: "体验", region: [0, 0, device.width, device.height * 0.1] }, { text: "可", region: [0, 0, device.width, device.height * 0.1] }], inputton);
    if (体验可领取奖励位置.success) {
        return 体验可领取奖励位置;
    }
}
//处理快应用广告,(需要改动,打开APP()功能换成自己的)
// function 关闭快应用广告(自定义延迟time) {
//     let 机器型号 = device.brand.toUpperCase();
//     if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
//         点击菜单键();
//         sleep(3000);
//         for (let i = 0; i < 15; i++) {
//             let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
//             let 机型型号垃圾桶位置 = 过滤yolo("trash", 机器型号垃圾桶, 0, device.height * 0.7, device.width, device.height)
//             if (机型型号垃圾桶位置) {
//                 sleep(1000);
//                 utils.log("找到系统功能界面");
//                 sleep(自定义延迟time);
//                 utils.log("返回到APP");
//                 打开APP();
//                 sleep(1000);
//                 点击返回键();
//                 break;
//             } else {
//                 utils.log("尝试关闭快应用广告");
//                 点击菜单键();
//                 sleep(3000);
//             }
//         }
//     } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
//         点击菜单键();
//         sleep(3000);
//         for (let i = 0; i < 15; i++) {
//             let 机型型号X = yolofindOne("2", ["X"], [0, device.height * 0.83, device.width, device.height], { prob: 0.3, Nms: 0.45, size: 960 });
//             let 机器型号X位置 = 过滤yolo("X", 机型型号X, 0, device.height * 0.83, device.width, device.height)
//             if (机器型号X位置) {
//                 sleep(1000);
//                 utils.log("找到系统功能界面");
//                 sleep(自定义延迟time);
//                 utils.log("返回到APP");
//                 打开APP();
//                 sleep(1000);
//                 点击返回键();
//                 break;
//             } else {
//                 utils.log("尝试关闭快应用广告");
//                 点击菜单键();
//                 sleep(3000);
//             }
//         }
//     } else {
//         点击菜单键();
//         sleep(3000);
//         for (let i = 0; i < 15; i++) {
//             let 机器型号OCR = 识别全屏OCR();
//             let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
//             if (查找清除按钮) {
//                 sleep(1000);
//                 utils.log("找到系统功能界面");
//                 sleep(自定义延迟time);
//                 utils.log("返回到APP");
//                 打开APP();
//                 sleep(1000);
//                 点击返回键();
//                 break;
//             } else {
//                 utils.log("尝试关闭快应用广告");
//                 点击菜单键();
//                 sleep(3000);
//             }
//         }
//     }
// }
//
WX.prototype.正在逛街 = function (inputton, yoloinputton) {
    var 查找逛街位置标签;
    查找逛街位置标签 = this.FW("再逛", inputton, 0, 0, device.width, device.height * 0.1);
    if (查找逛街位置标签) {
        广告循环次数 = 0
        var 是否有弹窗 = this.过滤yolo("X", yoloinputton, 0, device.height * 0.5, device.width, device.height * 0.9)
        if (是否有弹窗) {
            utils.log("关闭逛街弹窗");
            this.点击屏幕(是否有弹窗.x, 是否有弹窗.y);
            sleep(1000);
            return true;
        } else {
            utils.log("正在广告逛街");
            this.滑动屏幕(random(344, 711), 1700, random(343, 648), 466);
            sleep(5000);
            return true;
        }
    }
}
//
WX.prototype.去下载拿奖励 = function (inputton, yoloinputton) {
    let 去下载按钮 = this.FW("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (去下载按钮) {
        let 广告关闭按钮 = this.FW("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
        if (广告关闭按钮) {
            utils.log("放弃下载");
            this.点击屏幕(广告关闭按钮.x, 广告关闭按钮.y);
            sleep(1000);
            return true;
        } else {
            utils.log("去下载拿奖励");
            this.点击屏幕(去下载按钮.x, 去下载按钮.y);
            sleep(1000);
            // this.关闭快应用广告(2000);
            return true;
        }
    }
}
//
WX.prototype.去看下载领取奖励 = function (inputton, yoloinputton) {
    var 去看下载领取奖励按钮;
    去看下载领取奖励按钮 = this.FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2] }, { text: "下载可", region: [0, 0, device.width, device.height * 0.2] }, { text: "秒", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    if (去看下载领取奖励按钮.success) {
        广告循环次数 = 0
        utils.log("等待自动放弃");
        return true;
    }
}
//打开APP
WX.prototype.打开APP = function () {
    // if (root状态 == "已root") {
    //     root.launchApp(APP_PACKAGE_NAME);
    // } else {

    // }
    launchPackage(this.config.APP_PACKAGE_NAME);
}
//退出APP
WX.prototype.退出APP = function () {
    if (root.isRooted()) {
        root.killPackage(this.config.APP_PACKAGE_NAME);
    } else {
        let 机器型号 = device.brand.toUpperCase();
        if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
            this.点击home键();
            sleep(2000);
            this.点击菜单键();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机器型号垃圾桶 = this.全屏识别指定yoloTrash();
                if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
                    sleep(1000);
                    this.点击屏幕(机器型号垃圾桶.x, 机器型号垃圾桶.y);
                    utils.log("退出APP");
                    break;
                } else {
                    utils.log("查找关闭任务界面");
                    this.点击菜单键();
                    sleep(3000);
                }
            }
        } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
            this.点击home键();
            sleep(2000);
            this.点击菜单键();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机型型号X = this.yolofindOne("2", ["X"], [0, device.height * 0.83, device.width, device.height], { prob: 0.3, Nms: 0.45, size: 960 });
                if (机型型号X) {
                    sleep(1000);
                    this.点击屏幕(机型型号X.x, 机型型号X.y);
                    utils.log("关闭APP");
                    break;
                } else {
                    utils.log("查找关闭任务界面");
                    this.点击菜单键();
                    sleep(3000);
                }
            }
        } else {
            this.点击home键();
            sleep(2000);
            this.点击菜单键();
            sleep(3000);
            for (let i = 0; i < 5; i++) {
                let 机器型号OCR = this.识别全屏OCR();
                let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
                if (查找清除按钮) {
                    sleep(1000);
                    this.点击屏幕(查找清除按钮.x, 查找清除按钮.y);
                    utils.log("清除当前运行APP");
                    break;
                } else {
                    utils.log("查找关闭任务界面");
                    this.点击菜单键();
                    sleep(3000);
                }
            }
        }
    }
}
//点击屏幕
WX.prototype.点击屏幕 = function (x坐标, y坐标) {
    if (root.isRooted()) {
        root.rootTap(x坐标, y坐标);
    } else {
        HID.mouseClick(x坐标, y坐标);
    }
}
//滑动屏幕
WX.prototype.滑动屏幕 = function (x1, y1, x2, y2) {
    if (root.isRooted()) {
        root.rootSwipe(x1, y1, x2, y2, random(200, 500));
    } else {
        HID.mouseSwipe1(x1, y1, x2, y2, 3, 2);
    }
}
//点击home键
WX.prototype.点击home键 = function () {
    if (root.isRooted()) {
        root.rootKeyevent(3)
    } else {
        HID.keyHome();
    }
}
//点击返回键
WX.prototype.点击返回键 = function () {
    if (root.isRooted()) {
        root.rootKeyevent(4)
    } else {
        HID.keyBack();
    }
}
//点击菜单键
WX.prototype.点击菜单键 = function () {
    if (root.isRooted()) {
        root.rootKeyevent(82)
    } else {
        HID.keyRecent();
    }
}
WX.prototype.setRuntimes = function () {
    let runtimes = storage.get("runtimes", {});
    runtimes[this.config.CURRENT_SCRIPT.id] = Date.now() - this.config.START_TIME;
    storage.put("runtimes", runtimes);
}
// 检查退出条件
WX.prototype.checkExitConditions = function () {

    if (storage.get("reset", false)) {
        this.setRuntimes()
        utils.log(`配置更新，退出脚本`);
        return "配置更新";
    }
    if (!root.isRooted && !HID.deviceState()) {
        this.setRuntimes()
        utils.log(`HID失效,退出脚本`);
        return "HID失效"
    }
    if (Date.now() - this.config.START_TIME > this.config.DURATION_TIME) {
        this.setRuntimes()
        utils.log(`脚本运行${this.config.duration}分钟，退出`);
        return "时间到"
    }
    return false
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
WX.prototype.yolofindOne = function (yoloName, labels, region, config) {
    config = config || {}
    region = region || [0, 0, $device.width, $device.height];
    // var bbox = YOLO.detect(captureScreen(), { prob: config.prob || 0.3, Nms: config.Nms || 0.45, imageSize: config.size || 640, yoloName: yoloName || '2' })
    var bbox = YOLO.detect(captureScreen(), config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName || '2')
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
    // utils.log(filterBbox);
    if (filterBbox.length === 0) {
        return null;
    }
    return filterBbox
}
///////////
WX.prototype.识别全屏OCR = function () {
    var confidence = 0.3;
    var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var result = this.ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
    return result;
}
WX.prototype.识别全屏yoloX = function () {
    return this.yolofindOne("2", ["X"], false, { prob: 0.3, Nms: 0.45, size: 960 });
}
WX.prototype.全屏识别指定yoloTrash = function () {
    return this.yolofindOne("trash", ["trash"], false, { prob: 0.9, Nms: 0.45, size: 680 });
}
WX.prototype.过滤yolo = function (Word, yoloresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    if (yoloresult) {
        var filterBbox = yoloresult.filter((e) => {
            var x = e.x1 + (e.x2 - e.x1) / 2;
            var y = e.y1 + (e.y2 - e.y1) / 2;
            return (
                e.label.includes(Word) &&
                x > XTOP &&
                x < XBOTTOM &&
                y > YTOP &&
                y < YBOTTOM
            );
        });
        if (filterBbox.length === 0) {
            return null;
        }
        return {
            x: filterBbox[0].x1 + (filterBbox[0].x2 - filterBbox[0].x1) / 2,
            y: filterBbox[0].y1 + (filterBbox[0].y2 - filterBbox[0].y1) / 2,
        };
    }
}
//查找文字判断多个预选的文字是否在预定的区域内
WX.prototype.FF = function (searchs, rigion) {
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
WX.prototype.FW = function (Word, KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var result = KKresult;
    var resultfn = result.filter((item) =>
        item.text.includes(Word) &&
        item.center[0] >= XTOP &&
        item.center[0] <= XBOTTOM &&
        item.center[1] >= YTOP &&
        item.center[1] <= YBOTTOM
    ).sort((a, b) => a.center[0] - b.center[0]).sort((a, b) => a.center[1] - b.center[1]);
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
    } return null;
}
//查找指定的文字是否在预定的区域内绝对相等
WX.prototype.FWW = function (Word, YYresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var result = YYresult;
    var resultfn = result.filter((item) =>
        item.text === Word &&
        item.center[0] >= XTOP &&
        item.center[0] <= XBOTTOM &&
        item.center[1] >= YTOP &&
        item.center[1] <= YBOTTOM
    ).sort((a, b) => a.center[0] - b.center[0]).sort((a, b) => a.center[1] - b.center[1]);
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        return { x, y, text: resultfn[0].text, region: resultfn[0].region[2] };
    }
    return null;
}
///////////////////////////
WX.prototype.跳过最左边是否有数字 = function (inputton, yoloinputton) {
    let 判断跳过的坐标 = this.FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
    if (判断跳过的坐标) {
        let validItems = inputton.filter(item => item.center[0] > 0 && item.center[0] < 150 && item.center[1] > 判断跳过的坐标.y - 80 && item.center[1] < 判断跳过的坐标.y + 80);
        if (validItems.length === 0) {
            return "null";
        }
        return validItems[0].text;
    }
    return "null";
}


exports.WX = WX;