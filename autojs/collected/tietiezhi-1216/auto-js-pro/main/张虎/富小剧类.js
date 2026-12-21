/* ********************************************** 初始化模块 ********************************************** */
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
        "label": "养号-直播观看限制最小时长",
        "type": "number",
        "key": "minDuration",
        "placeholder": "直播观看限制最小时长（单位：分钟）",
        "default": 3
    },
    {
        "label": "养号-直播观看限制最大时长",
        "type": "number",
        "key": "maxDuration",
        "placeholder": "直播观看限制最大时长（单位：养号）",
        "default": 5
    },
    {
        "label": "养号-搜索内容",
        "type": "input",
        "key": "searchText",
        "placeholder": "请输入搜索内容",
        "default": "30万以下的电车"
    }
]
// @configuration_end
/* 必须：初始化所有工具 */
var { utils, storage, Hid, Yolo, root } = require("../modules/tools");
// // let { DouyinFast } = require("../modules/scripts/_index")
let { Kuaisou, DouyinFast, Douyin, QQBrowser, Baidu } = require("../modules/scripts/_index")

/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码

/* 必须：脚本的全局常量 */
const CURRENT_APP = storage.get("currentScript");
const APP_PACKAGE_NAME = CURRENT_APP.package_name; // 执行的app包名
// const APP_PACKAGE_NAME = "com.tjws.ufxj11.tsoft"; // 执行的app包名
const APP_NAME = CURRENT_APP.app_name
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_APP.id] || 0) / 1000 / 60) || 30; // 脚本持续时长
// const duration = 60
const DURATION_TIME = 1000 * 60 * duration;

/* ********************************************************************************************** */

var 下载状态 = 0;
var startTime;
var 广告循环次数;
var 清空后台时间 = 1;
var root状态;
let 广告循环结束 = 0;
let 是否启用广告模块 = 0;
let 打开红包次数 = 0;
let 最高再领次数 = 0;
let 看剧时间;
// let HID = new Hid()
let YOLO = new Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
])
//脚本主程序
const apprun = () => {
    utils.log(`【${APP_NAME}】开始执行`);
    if (root.isRooted()) {
        root状态 = "已root"
    }
    root.switchFullScreen(true)
    Kuaisou({ limitViewTimes: 20, duration: 60, searchText: ["青云决2", "征途", "天龙八部手游", "传奇手游", "手游"] })
    // DouyinFast({
    //     minDuration: config.minDuration,
    //     maxDuration: config.maxDuration,
    //     searchText: config.searchText
    // })
    sleep(1000)
    utils.launchPackage(APP_PACKAGE_NAME);
    startTime = Date.now();
    sleep(500);
    弹出打开权限()
    清空后台时间 = 1800 * 1000 + Date.now();
    看剧时间 = 180 * 1000 + Date.now();
    while (true) {
        var 主循环次数;
        var 游戏主界面判断;
        if (清空后台时间 < Date.now()) {
            utils.log("清空后台保证APP流畅度");
            退出APP();
            sleep(2000);
            打开APP();
            清空后台时间 = 1800 * 1000 + Date.now();
        }
        for (主循环次数 = 0; 主循环次数 < 15; 主循环次数++) {
            let 脚本运行条件 = checkExitConditions();
            if (脚本运行条件 == "时间到") {
                utils.log("运行时间到,去提现");
                金币提现();
                退出APP();
                sleep(2000);
                return;
            } else if (脚本运行条件 == "配置更新") {
                退出APP();
                sleep(2000);
                return;
            }
            if (root.isInApp(APP_PACKAGE_NAME)) {
                let 识别游戏界面OCR = 识别全屏OCR()
                sleep(10)
                let 识别游戏界面yolo = 识别全屏yoloX()
                游戏主界面判断 = 游戏主界面(识别游戏界面OCR, 识别游戏界面yolo)
                if (游戏主界面判断) {
                    if (开心收下(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (最高再领(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        打开红包次数 = 0;
                    } else if (红包提示界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(1000)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (打开红包(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                    } else if (加入收藏(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (领取100红包(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        // 看剧时间 = 180 * 1000 + Date.now();
                        // 最高再领次数 = 0;
                    } else if (广告弹窗处理(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                    } else {
                        if (看剧时间 < Date.now()) {
                            utils.log("长时间未发现红包,返回")
                            点击返回键();
                        } else {
                            广告循环结束 = 0;
                            utils.log("正在看剧")
                            sleep(500);
                            // sleep(random(30000, 60000))
                            // 点击屏幕(random(960, 980), random(1810, 1830));
                            主循环次数 = 0;
                        }
                    }
                } else {
                    if ((右上角X(识别游戏界面OCR, 识别游戏界面yolo) || 跳过(识别游戏界面OCR, 识别游戏界面yolo) || 残忍离开(识别游戏界面OCR, 识别游戏界面yolo) || 判断边缘X(识别游戏界面OCR, 识别游戏界面yolo)) && 广告循环结束 == 0) {
                        sleep(100)
                        广告模块();
                    } else if (欢迎界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (微信同意界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (微信授权界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (新人福利界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (打开红包(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                    } else if (最高再领(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        打开红包次数 = 0;
                    } else if (开心收下(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (广告弹窗处理(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                    } else if (短剧目录界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                        最高再领次数 = 0;
                        打开红包次数 = 0;
                    } else if (底部导航界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        广告循环结束 = 0;
                        主循环次数 = 0;
                        看剧时间 = 180 * 1000 + Date.now();
                    }
                    sleep(500)
                }
            } else {
                游戏主界面判断 = null;
                let 识别游戏界面OCR = 识别全屏OCR();
                if (点击允许(识别游戏界面OCR)) {
                    sleep(500);
                } else {
                    utils.log("当前未在指定APP界面,打开APP")
                    sleep(500)
                    打开APP()
                    sleep(500)
                }
            }
        }
        if (!游戏主界面判断) {
            utils.log("指定时间内未找到游戏主界面退出重新进入")
            广告循环结束 = 0;
            退出APP();
            sleep(1000);
            打开APP();
            sleep(500);
            弹出打开权限()
        }
    }
}
///////////////////////
function 游戏主界面(inputton, yoloinputton) {
    var 主界面情况1 = FF([{ text: "选集", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }, { text: "待领取", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    if (主界面情况1.success) {
        return true;
    }
}
//弹出权限
function 弹出打开权限() {
    var 允许按钮;
    var 打开按钮;
    var 始终允许按钮;
    var 允许识别结果;
    for (let i = 0; i < 3; i++) {
        允许识别结果 = 识别全屏OCR();
        始终允许按钮 = FW("始终", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        允许按钮 = FWW("允许", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        打开按钮 = FWW("打开", 允许识别结果, 0, device.height * 0.8, device.width, device.height);
        if (始终允许按钮) {
            utils.log("始终允许");
            点击屏幕(始终允许按钮.x, 始终允许按钮.y);
            sleep(500);
        }
        if (允许按钮) {
            utils.log("允许");
            点击屏幕(允许按钮.x, 允许按钮.y);
            break;
        } else if (打开按钮) {
            utils.log("允许打开");
            点击屏幕(打开按钮.x, 打开按钮.y);
            break;
        } else {
            utils.log("未找到相关点击对象");
            sleep(500);
        }
    }
}
//初始打开app可能会出现的界面
function 欢迎界面(inputton, yoloinputton) {
    var 同意位置 = FF([{ text: "个人信息保护", region: [0, device.height * 0.1, device.width, device.height * 0.8] }, { text: "同意", region: [0, device.height * 0.1, device.width, device.height * 0.8] }, { text: "不同意", region: [0, device.height * 0.1, device.width, device.height * 0.8] }], inputton);
    if (同意位置.success) {
        var 同意按钮位置 = FWW("同意", inputton, 0, device.height * 0.1, device.width, device.height * 0.8)
        if (同意按钮位置) {
            utils.log("同意进入app");
            sleep(1000);
            点击屏幕(同意按钮位置.x, 同意按钮位置.y);
            sleep(5000);
            return true;
        }
    }
}
///////////////////
function 微信同意界面(inputton, yoloinputton) {
    let 微信授权信息界面 = FF([{ text: "微信登录", region: [0, device.height * 0.6, device.width, device.height] }, { text: "用户协议", region: [0, device.height * 0.6, device.width, device.height] }, { text: "隐私", region: [0, device.height * 0.6, device.width, device.height] }], inputton);
    if (微信授权信息界面.success) {
        let 微信同意按钮 = 微信授权信息界面.rigion.find((item) => item.text.includes("用户协议")).center;
        let 微信登录按钮 = FW("微信登录", inputton, 0, device.height * 0.6, device.width, device.height);
        utils.log("同意用户协议");
        点击屏幕(微信同意按钮[0] - 250, 微信同意按钮[1]);
        sleep(1000);
        if (微信登录按钮) {
            utils.log("同意使用微信登录");
            点击屏幕(微信登录按钮.x, 微信登录按钮.y);
            sleep(5000);
            点击屏幕(device.width / 2, device.height * 0.77);
            sleep(5000);
            return true;
        }
    }
}
//微信授权界面
function 微信授权界面(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "金喜盈门", region: [0, 0, device.width, device.height * 0.3], }, { text: "申请使用", region: [0, 0, device.width, device.height * 0.3], }, { text: "允许", region: [0, device.height * 0.6, device.width, device.height], }, { text: "拒绝", region: [0, device.height * 0.6, device.width, device.height] }], inputton);
    if (底部字体.success) {
        let 我的按钮位置 = 底部字体.rigion.find((item) =>
            item.text.includes("允许")
        ).center;
        utils.log("微信授权界面允许");
        点击屏幕(我的按钮位置[0], 我的按钮位置[1]);
        sleep(3000);
        return true;
    }
}
//新人福利界面
function 新人福利界面(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "新人福利", region: [0, 0, device.width, device.height * 0.8], }, { text: "我是男生", region: [0, 0, device.width, device.height * 0.8], }, { text: "我是女生", region: [0, 0, device.width, device.height * 0.8], }], inputton);
    if (底部字体.success) {
        let 随机选取 = random(1, 2)
        if (随机选取 == 1) {
            let 我的按钮位置 = 底部字体.rigion.find((item) =>
                item.text.includes("我是男生")
            ).center;
            utils.log("微信授权界面允许");
            root.rootLongPress(我的按钮位置[0] + random(-100, 100), 我的按钮位置[1] + random(-50, 50), 100);
            sleep(3000);
            return true;
        } else {
            let 我的按钮位置 = 底部字体.rigion.find((item) =>
                item.text.includes("我是女生")
            ).center;
            utils.log("选择性别");
            root.rootLongPress(我的按钮位置[0] + random(-100, 100), 我的按钮位置[1] + random(-50, 50), 100);
            sleep(3000);
            return true;
        }
    }
}
///////////////////////
function 广告弹窗处理(inputton, yoloinputton) {
    let 弹窗放弃位置 = FF([{ text: "暂未获得", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "放弃", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "继续", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], inputton);
    let 弹窗跳过位置 = FW("跳过", inputton, 0, device.height * 0.1, device.width, device.height * 0.6);
    let 弹窗关闭位置 = FWW("关闭", inputton, 0, device.height * 0.1, device.width, device.height * 0.6);
    if (弹窗跳过位置) {
        sleep(500);
        utils.log("关闭运行中跳过弹窗");
        点击屏幕(弹窗跳过位置.x, 弹窗跳过位置.y);
        sleep(1000);
        return true;
    } else if (弹窗放弃位置.success) {
        utils.log("运行中放弃奖励")
        let 放弃按钮 = 弹窗放弃位置.rigion.find((item) => item.text.includes("放弃")).center;
        点击屏幕(放弃按钮[0] + random(-10, 10), 放弃按钮[1] + random(-10, 10))
        sleep(3000);
        return true;
    } else if (弹窗关闭位置) {
        sleep(500);
        utils.log("关闭运行中弹窗");
        点击屏幕(弹窗关闭位置.x, 弹窗关闭位置.y);
        sleep(1000);
        return true;
    } else {
        var 弹窗X位置 = 过滤yolo("X", yoloinputton, 0, device.height * 0.05, device.width, device.height * 6)
        if (弹窗X位置) {
            utils.log("关闭运行中广告弹窗");
            sleep(500);
            点击屏幕(弹窗X位置.x, 弹窗X位置.y);
            sleep(1000);
            return true;
        }
    }
}
//新人福利界面
function 底部导航界面(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "短剧", region: [0, device.height * 0.7, device.width, device.height] }, { text: "我的", region: [0, device.height * 0.7, device.width, device.height] }], inputton);
    if (底部字体.success) {
        let 我的按钮位置 = 底部字体.rigion.find((item) =>
            item.text.includes("短剧")
        ).center;
        utils.log("点击进入短剧界面");
        点击屏幕(我的按钮位置[0] + random(-10, 10), 我的按钮位置[1] - random(20, 30));
        sleep(3000);
        return true;
    }
}
//新人福利界面
function 短剧目录界面(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "短剧", region: [0, device.height * 0.7, device.width, device.height] }, { text: "我的", region: [0, device.height * 0.7, device.width, device.height] }, { text: "推荐", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    if (底部字体.success) {
        let 识别范围;
        let 随机选取 = random(1, 4);
        if (随机选取 == 1) {
            识别范围 = { x: 0, y: 0, width: device.width * 0.6, height: device.height * 0.6 };
        } else if (随机选取 == 2) {
            识别范围 = { x: device.width * 0.5, y: 0, width: device.width, height: device.height * 0.6 };
        } else if (随机选取 == 3) {
            识别范围 = { x: 0, y: device.height * 0.5, width: device.width * 0.5, height: device.height };
        } else if (随机选取 == 4) {
            识别范围 = { x: device.width * 0.5, y: device.height * 0.5, width: device.width, height: device.height };
        } else {
            sleep(10);
        }
        let 识别结果 = FW("已完结", inputton, 识别范围.x, 识别范围.y, 识别范围.width, 识别范围.height);
        if (识别结果) {
            utils.log("随机选择短剧");
            sleep(500);
            点击屏幕(识别结果.x - random(100, 200), 识别结果.y - random(200, 400));
            return true;
        }
    }
}
//新人福利界面
function 红包提示界面(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "每次看短剧", region: [0, device.height * 0.5, device.width, device.height * 0.8] }, { text: "都可以", region: [0, device.height * 0.5, device.width, device.height * 0.8] }, { text: "活动", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    if (底部字体.success) {
        utils.log("关闭红包提示");
        点击屏幕(random(960, 980), random(1810, 1830))
        return true;
    }
}
//新人福利界面
function 打开红包(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "发出的", region: [0, device.height * 0.2, device.width, device.height * 0.5] }, { text: "元", region: [0, device.height * 0.2, device.width, device.height * 0.6] }, { text: "開", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    if (底部字体.success) {
        if (打开红包次数 > 2) {
            utils.log("多次打开红包未发现广告,重启APP")
            广告循环结束 = 0;
            打开红包次数 = 0;
            退出APP();
            sleep(1000);
            return true;
        } else {
            let 红包点击位置 = 底部字体.rigion.find((item) =>
                item.text.includes("開")
            ).center;
            utils.log("打开红包");
            点击屏幕(红包点击位置[0] + random(-30, 30), 红包点击位置[1] + random(-30, 30))
            打开红包次数 = 打开红包次数 + 1;
            sleep(5000);
            广告模块();
            return true;
        }
    }
}
//新人福利界面
function 加入收藏(inputton, yoloinputton) {
    let 底部字体 = FF([{ text: "此剧", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "取消", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "收藏", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], inputton);
    if (底部字体.success) {
        let 红包点击位置 = 底部字体.rigion.find((item) =>
            item.text.includes("取消")
        ).center;
        utils.log("取消收藏");
        点击屏幕(红包点击位置[0] + random(-30, 30), 红包点击位置[1] + random(-10, 10))
        sleep(5000);
        return true;
    }
}
///////////////////////
function 下载弹窗(inputton, yoloinputton) {
    var 下载弹窗页面 = FF([{ text: "出于安全考虑", region: [0, device.height * 0.4, device.width, device.height * 0.6] }, { text: "取消", region: [0, device.height * 0.4, device.width, device.height * 0.6] }], inputton);
    if (下载弹窗页面.success) {
        utils.log("出现安装弹窗");
        var 下载弹窗按钮 = 下载弹窗页面.rigion.find((item) =>
            item.text.includes("取消")
        ).center;
        点击屏幕(下载弹窗按钮[0], 下载弹窗按钮[1]);
        sleep(500);
        return true;
    }
}
///////////////////////
function 开心收下(inputton, yoloinputton) {
    var 下载弹窗页面 = FW("开心收下", inputton, 0, device.height * 0.3, device.width, device.height * 0.8);
    if (下载弹窗页面) {
        utils.log("开心收下");
        点击屏幕(下载弹窗页面.x + random(-200, 200), 下载弹窗页面.y + random(-20, 20));
        sleep(1000);
        return true;
    }
}
///////////////////////
function 最高再领(inputton, yoloinputton) {
    var 下载弹窗页面 = FW("最高再领", inputton, 0, device.height * 0.2, device.width, device.height * 0.8);
    if (下载弹窗页面) {
        if (最高再领次数 > 2) {
            utils.log("多次点击翻倍未发现广告,重启APP")
            广告循环结束 = 0;
            打开红包次数 = 0;
            退出APP();
            sleep(1000);
            return true;
        } else {
            utils.log("再次领取");
            点击屏幕(下载弹窗页面.x + random(-200, 200), 下载弹窗页面.y + random(-20, 20));
            最高再领次数 = 最高再领次数 + 1;
            sleep(5000);
            广告模块();
            return true;
        }
    }
}
//////////////////////////
function 领取100红包(inputton, yoloinputton) {
    var 下载弹窗页面 = FW("100元", inputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.8);
    if (下载弹窗页面) {
        utils.log("领取100元红包");
        点击屏幕(下载弹窗页面.x + random(-10, 10), 下载弹窗页面.y + random(-10, 10));
        sleep(1000);
        return true;
    }
}
///////////////////////
function 提现界面(inputton, yoloinputton) {
    let 情况1 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], inputton);
    let 情况2 = FF([{ text: "选择提现比例", region: [0, 0, device.width, device.height * 0.8] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.8] }], inputton);
    let 情况3 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.8] }, { text: "立即提现", region: [0, 0, device.width, device.height * 0.8] }], inputton);
    if (情况1.success) {
        utils.log("进入提现界面");
        let 全部提现按钮 = 情况1.rigion.find((item) =>
            item.text.includes("全部提现")
        ).center;
        点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
        sleep(1000);
        return true;
    } else if (情况2.success) {
        utils.log("进入提现界面");
        let 全部提现按钮 = 情况2.rigion.find((item) =>
            item.text.includes("全部提现")
        ).center;
        点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
        sleep(1000);
        return true;
    } else if (情况3.success) {
        utils.log("进入提现界面");
        let 全部提现按钮 = 情况3.rigion.find((item) =>
            item.text.includes("立即提现")
        ).center;
        点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
        sleep(1000);
        return true;
    }
}
//////////////////////////
function 直接领取(inputton, yoloinputton) {
    let 最高再领页面 = FF([{ text: "最高再领", region: [0, device.height * 0.2, device.width, device.height * 0.8] }, { text: "直接领取", region: [0, device.height * 0.2, device.width, device.height * 0.8] }], inputton);
    if (最高再领页面.success) {
        utils.log("直接领取");
        let 直接领取位置 = 最高再领页面.rigion.find((item) => item.text.includes("直接领取")).center;
        点击屏幕(直接领取位置[0], 直接领取位置[1])
        sleep(1000);
        return true;
    }

}
//////////////////////////
// function 金币提现() {
//     while (true) {
//         var 提现界面页面;
//         for (let i = 0; i < 10; i++) {
//             if (root.isInApp(APP_PACKAGE_NAME)) {
//                 if (root.isInAdPage() && 广告循环结束 == 0 && 是否启用广告模块 == 0) {
//                     广告模块()
//                 } else {
//                     let 提现OCR = 识别全屏OCR()
//                     sleep(10)
//                     let 提现yolo = 识别全屏yoloX();
//                     提现界面页面 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], 提现OCR);
//                     if (提现界面页面.success) {
//                         utils.log("进入提现界面");
//                         let 金额识别 = FW("元", 提现OCR, 0, device.height * 0.15, device.width, device.height * 0.5);
//                         if (金额识别) {
//                             if (金额识别.text.match(/\d+\.\d+/)) {
//                                 let 具体金额 = Number(金额识别.text.match(/\d+\.\d+/)[0])
//                                 if (具体金额 < 0.3) {
//                                     utils.log("金额小于规定值,返回")
//                                     点击返回键();
//                                     sleep(1000);
//                                     return;
//                                 } else {
//                                     let 全部提现按钮 = 提现界面页面.rigion.find((item) =>
//                                         item.text.includes("全部提现")
//                                     ).center;
//                                     点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
//                                     sleep(500);
//                                     查看提现结果();
//                                     return true;
//                                 }
//                             }
//                         }
//                     } else {
//                         if (广告弹窗处理(提现OCR, 提现yolo)) {
//                             sleep(10);
//                         } else if (提现界面入口(提现OCR, 提现yolo)) {
//                             sleep(10);
//                         } else if (我的界面入口(提现OCR, 提现yolo)) {
//                             sleep(10);
//                         } else if (打开红包(提现OCR, 提现yolo)) {
//                             sleep(10);
//                         } else if (退出主界面(提现OCR, 提现yolo)) {
//                             sleep(10);
//                         } else {
//                             sleep(500);
//                         }
//                     }
//                 }
//             } else {
//                 let 提现OCR = 识别全屏OCR();
//                 if (点击允许(提现OCR)) {
//                     sleep(500);
//                 } else {
//                     utils.log("当前未在指定APP界面,打开APP")
//                     sleep(500)
//                     打开APP()
//                     sleep(500)
//                 }
//             }
//         }
//         if (!提现界面页面.success) {
//             utils.log("指定时间内未找到提现界面")
//             退出APP();
//             sleep(1000);
//         }
//     }
// }
function 金币提现() {
    while (true) {
        var 提现界面页面;
        var 提现界面页面1;
        var 提现界面页面2;
        for (let i = 0; i < 10; i++) {
            if (root.isInApp(APP_PACKAGE_NAME)) {
                let 提现OCR = 识别全屏OCR()
                sleep(10)
                let 提现yolo = 识别全屏yoloX();
                提现界面页面 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], 提现OCR);
                提现界面页面1 = FF([{ text: "选择提现比例", region: [0, 0, device.width, device.height * 0.8] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.8] }], 提现OCR);
                提现界面页面2 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.8] }, { text: "立即提现", region: [0, 0, device.width, device.height * 0.8] }], 提现OCR);
                if (提现界面页面.success) {
                    utils.log("进入提现界面");
                    let 全部提现按钮 = 提现界面页面.rigion.find((item) =>
                        item.text.includes("全部提现")
                    ).center;
                    点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                    sleep(500);
                    查看提现结果();
                    return true;
                } else if (提现界面页面1.success) {
                    utils.log("进入提现界面");
                    let 全部提现按钮 = 提现界面页面1.rigion.find((item) =>
                        item.text.includes("全部提现")
                    ).center;
                    点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                    sleep(500);
                    查看提现结果();
                    return true;
                } else if (提现界面页面2.success) {
                    utils.log("进入提现界面");
                    let 全部提现按钮 = 提现界面页面2.rigion.find((item) =>
                        item.text.includes("立即提现")
                    ).center;
                    点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                    sleep(500);
                    查看提现结果();
                    return true;
                } else {
                    if ((右上角X(提现OCR, 提现yolo) || 跳过(提现OCR, 提现yolo) || 残忍离开(提现OCR, 提现yolo) || 判断边缘X(提现OCR, 提现yolo)) && 广告循环结束 == 0) {
                        sleep(100);
                        广告模块();
                    } else if (广告弹窗处理(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (提现界面入口(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (我的界面入口(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (打开红包(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (直接领取(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (退出主界面(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else {
                        sleep(500);
                    }
                }
            } else {
                提现界面页面 = "NULL";
                提现界面页面1 = "NULL";
                提现界面页面2 = "NULL";
                let 提现OCR = 识别全屏OCR();
                if (点击允许(提现OCR)) {
                    sleep(500);
                } else {
                    utils.log("当前未在指定APP界面,打开APP")
                    sleep(500)
                    打开APP()
                    sleep(500)
                }
            }
        }
        if (!提现界面页面.success || 提现界面页面1.success || 提现界面页面2.success) {
            utils.log("指定时间内未找到提现界面")
            退出APP();
            sleep(1000);
        }
    }
}
////////////////////
function 查看提现结果() {
    for (let i = 0; i < 15; i++) {
        if (root.isInApp(APP_PACKAGE_NAME)) {
            let 继续赚钱页面OCR = 识别全屏OCR()
            sleep(10)
            let 继续赚钱页面yolo = 识别全屏yoloX();
            var 继续赚钱页面 = FF([{ text: "微信打款", region: [0, device.height * 0.2, device.width, device.height * 0.9] }, { text: "开心收下", region: [0, device.height * 0.2, device.width, device.height] }], 继续赚钱页面OCR);
            if (继续赚钱页面.success) {
                let 金额识别 = FW("元", 继续赚钱页面OCR, 0, device.height * 0.25, device.width, device.height * 0.5);
                if (金额识别) {
                    if (金额识别.text.match(/\d+\.\d+/)) {
                        utils.submitEarnings(Number(金额识别.text.match(/\d+\.\d+/)[0]));
                        utils.submitScreenshots(captureScreen(), "富小剧类短剧提现成功");
                    }
                }
                utils.log("开心收下");
                var 继续赚钱按钮 = 继续赚钱页面.rigion.find((item) =>
                    item.text.includes("开心收下")
                ).center;
                点击屏幕(继续赚钱按钮[0] + random(-50, 50), 继续赚钱按钮[1] + random(-50, 50));
                sleep(3000);
                return true;
            } else {
                if (右上角X((继续赚钱页面OCR, 继续赚钱页面yolo) || 跳过(继续赚钱页面OCR, 继续赚钱页面yolo) || 残忍离开(继续赚钱页面OCR, 继续赚钱页面yolo) || 判断边缘X(继续赚钱页面OCR, 继续赚钱页面yolo)) && 广告循环结束 == 0) {
                    sleep(100);
                    广告模块();
                } else if (广告弹窗处理(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else if (提现界面入口(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else if (我的界面入口(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else if (打开红包(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else if (直接领取(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else if (退出主界面(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else if (提现界面(继续赚钱页面OCR, 继续赚钱页面yolo)) {
                    sleep(10);
                } else {
                    sleep(500);
                }
            }
        } else {
            let 继续赚钱页面OCR = 识别全屏OCR();
            if (点击允许(继续赚钱页面OCR)) {
                sleep(500);
            } else {
                utils.log("当前未在指定APP界面,打开APP")
                sleep(500)
                打开APP()
                sleep(500)
            }
        }
    }
}
///////////////////
function 提现界面入口(inputton, yoloinputton) {
    var 黄金分红登录页面 = FF([{ text: "等级", region: [0, 0, device.width, device.height * 0.4] }, { text: "现金余额", region: [0, 0, device.width, device.height * 0.4] }], inputton);
    if (黄金分红登录页面.success) {
        utils.log("查看余额");
        var 点击可提现按钮 = 黄金分红登录页面.rigion.find((item) =>
            item.text.includes("现金余额")
        ).center;
        点击屏幕(点击可提现按钮[0] + random(-60, 20), 点击可提现按钮[1] - random(30, 60))
        sleep(5000);
        return true;
    }
}
///////////////////
function 我的界面入口(inputton, yoloinputton) {
    var 黄金分红登录页面 = FF([{ text: "短剧", region: [0, device.height * 0.7, device.width, device.height] }, { text: "我的", region: [0, device.height * 0.7, device.width, device.height] }], inputton);
    if (黄金分红登录页面.success) {
        utils.log("进入我的页面");
        var 点击可提现按钮 = 黄金分红登录页面.rigion.find((item) =>
            item.text.includes("我的")
        ).center;
        点击屏幕(点击可提现按钮[0] + random(-10, 10), 点击可提现按钮[1] - random(10, 30))
        sleep(1000);
        return true;
    }
}
///////////////////
function 退出主界面(inputton, yoloinputton) {
    var 黄金分红登录页面 = FF([{ text: "选集", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }, { text: "待领取", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    if (黄金分红登录页面.success) {
        utils.log("退出看剧界面");
        点击返回键();
        sleep(1000);
        return true;
    }
}
///////////////////////
function 判断是否在广告界面(inputton, yoloinputton) {
    var 黄金分红登录页面 = FF([{ text: "选集", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }, { text: "待领取", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    var 黄金分红登录页面1 = FF([{ text: "短剧", region: [0, device.height * 0.7, device.width, device.height] }, { text: "我的", region: [0, device.height * 0.7, device.width, device.height] }], inputton);
    var 黄金分红登录页面2 = FF([{ text: "短剧", region: [0, device.height * 0.7, device.width, device.height] }, { text: "我的", region: [0, device.height * 0.7, device.width, device.height] }, { text: "推荐", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    var 黄金分红登录页面3 = FF([{ text: "等级", region: [0, 0, device.width, device.height * 0.4] }, { text: "现金余额", region: [0, 0, device.width, device.height * 0.4] }], inputton);
    var 黄金分红登录页面4 = FF([{ text: "提现", region: [0, 0, device.width, device.height * 0.2] }, { text: "历史记录", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    if (黄金分红登录页面.success || 黄金分红登录页面1.success || 黄金分红登录页面2.success || 黄金分红登录页面3.success || 黄金分红登录页面4.success) {
        return true;
    }
}
//广告模块
////////////////////////////////////////////////(注意:识别是都在广告页面根据当前app修改)
function 广告模块() {
    var 广告模块识别结果;
    var 广告模块yoloX识别结果;
    for (广告循环次数 = 0; 广告循环次数 < 20; 广告循环次数++) {
        let 脚本运行条件 = checkExitConditions();
        if (脚本运行条件 == "时间到") {
            是否启用广告模块 = 1;
            return;
        } else if (脚本运行条件 == "配置更新") {
            是否启用广告模块 = 1;
            return;
        }
        if (root.isInApp(APP_PACKAGE_NAME)) {
            utils.log("进入广告模块正在处理");
            广告模块yoloX识别结果 = 识别全屏yoloX();
            sleep(100);
            广告模块识别结果 = 识别全屏OCR();
            //广告授权流程
            let 广告授权 = FF([{ text: "权限申请", region: [0, device.height * 0.3, device.width, device.height * 0.5] }, { text: "拒绝", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "同意去开启", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], 广告模块识别结果);
            if (广告授权.success) {
                utils.log("关闭个性化广告权限");
                let 拒绝按钮位置 = 广告授权.rigion.find((item) =>
                    item.text.includes("拒绝")
                ).center;
                点击屏幕(拒绝按钮位置[0], 拒绝按钮位置[1]);
                sleep(1000);
            } else {
                //判断是否还处在广告内,根据当前app修改
                if (判断是否在广告界面(广告模块识别结果, 广告模块yoloX识别结果)) {
                    utils.log("广告模块调用结束");
                    return;
                } else {
                    打开红包次数 = 0;
                    看剧时间 = 180 * 1000 + Date.now();
                    最高再领次数 = 0;
                    if (取消安装(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (下载弹窗(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (再看一个获取更多奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (我要直接拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (抓住奖励机会(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (放弃福利(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (继续观看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (返回继续体验(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去微信看短剧(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (我要更快拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (暂未获得奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去下载拿奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (查看广告详情(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (打开第三方应用(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (立即前往(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (留下看看(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (残忍离开(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (羊毛福利(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (判断边缘X(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (去看下载领取奖励(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else if (正在逛街(广告模块识别结果, 广告模块yoloX识别结果)) {
                        sleep(500);
                    } else {
                        广告退出(广告模块识别结果, 广告模块yoloX识别结果);
                    }
                    sleep(500);
                }
            }
        } else {
            广告模块yoloX识别结果 = 识别全屏yoloX();
            sleep(100);
            广告模块识别结果 = 识别全屏OCR();
            if (点击允许(广告模块识别结果, 广告模块yoloX识别结果)) {
                sleep(500);
            } else {
                utils.log("当前广告未在指定APP界面内,切换回APP")
                sleep(500)
                打开APP()
                sleep(500)
            }
        }
    }
    广告循环结束 = 1;
    utils.log("广告模块循环结束");
}
//广告子功能
///////////////////////
function 判断边缘X(inputton, yoloinputton) {
    if (yoloinputton) {
        var 左上X位置 = 过滤yolo("X", yoloinputton, 0, 0, device.width * 0.3, device.height * 0.1)
        let 左下X位置 = 过滤yolo("X", yoloinputton, 0, device.height * 0.3, device.width * 0.07, device.height * 0.7)
        let 右下X位置 = 过滤yolo("X", yoloinputton, device.width * 0.91, device.height * 0.3, device.width, device.height * 0.7)
        if (左上X位置) {
            utils.log("关闭顶部左侧的X");
            点击屏幕(左上X位置.x + random(-10, 10), 左上X位置.y + random(-10, 10))
            return true;
        } else if (左下X位置) {
            utils.log("关闭左下的X");
            点击屏幕(左下X位置.x + random(-10, 10), 左下X位置.y + random(-10, 10))
            return true;
        } else if (右下X位置) {
            utils.log("关闭右下的X");
            点击屏幕(右下X位置.x + random(-10, 10), 右下X位置.y + random(-10, 10))
            return true;
        } else {
            return false;
        }
    }
}
function 点击允许(inputton, yoloinputton) {
    let 允许按钮 = FWW("允许", inputton, 0, device.height * 0.8, device.width, device.height);
    let 打开按钮 = FWW("打开", inputton, 0, device.height * 0.8, device.width, device.height);
    if (允许按钮) {
        utils.log("允许");
        点击屏幕(允许按钮.x, 允许按钮.y);
        sleep(1000);
        return true;
    } else if (打开按钮) {
        utils.log("允许打开");
        点击屏幕(打开按钮.x, 打开按钮.y);
        sleep(1000);
        return true;
    }
}
//寻找跳过和X
function 广告退出(inputton, yoloinputton) {
    var 跳过位置 = 跳过(inputton, yoloinputton);
    if (跳过位置) {
        var 读取计时 = 读秒(inputton, 0, 跳过位置.y - 40, device.width, 跳过位置.y + 40);
        var 读取计时左 = 读秒(inputton, device.width * 0.06, device.height * 0.09, device.width * 0.37, device.height * 0.26);
        if (读取计时 || 读取计时左) {
            if (yoloinputton) {
                let 右下角是否有X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                if (右下角是否有X) {
                    utils.log("关闭广告中右下角退出按钮");
                    点击屏幕(右下角是否有X.x + random(-10, 10), 右下角是否有X.y + random(-10, 10));
                    sleep(1000);
                }
            } else {
                let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    utils.log("去体验可领取奖励");
                    点击屏幕(device.width * 0.5 + random(-10, 10), device.height * 0.5 + random(-10, 10));
                    sleep(1000);
                    // 点击返回键();
                    关闭快应用广告(20000)
                } else if (是否需要点击) {
                    utils.log("点击广告可领取奖励");
                    点击屏幕(device.width * 0.5 + random(-10, 10), device.height * 0.9) + random(-10, 10);
                    sleep(1000);
                    // 点击返回键();
                    关闭快应用广告(5000)
                } else {
                    utils.log("广告播放中等待关闭");
                    sleep(500);
                }
            }
        } else {
            var 判断右边数字 = 跳过最左边是否有数字(inputton, yoloinputton);
            utils.log("左上计时:" + 判断右边数字);
            if (判断右边数字.match(/\d+/g)) {
                if (yoloinputton) {
                    let 右下角是否有X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                    if (右下角是否有X) {
                        utils.log("关闭广告中右下角弹弹窗");
                        点击屏幕(右下角是否有X.x, 右下角是否有X.y);
                        sleep(判断右边数字.match(/\d+/g)[0] * 1000);
                    }
                } else {
                    utils.log("广告播放中继续等待");
                    sleep(500);
                }
            } else {
                let 右下角是否有X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
                let 是否需要点击 = 点击广告可领取(inputton, yoloinputton);
                let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
                if (是否去体验广告) {
                    utils.log("去体验可领取奖励");
                    点击屏幕(device.width * 0.5 + random(-10, 10), device.height * 0.5 + random(-10, 10));
                    sleep(1000);
                    // 点击返回键();
                    关闭快应用广告(20000)
                } else if (是否需要点击) {
                    utils.log("点击广告可领取奖励");
                    点击屏幕(device.width * 0.5 + random(-10, 10), device.height * 0.9 + random(-10, 10));
                    sleep(1000);
                    // 点击返回键();
                    关闭快应用广告(5000)
                } else if (右下角是否有X) {
                    utils.log("发现右下角弹窗");
                    点击屏幕(右下角是否有X.x + random(-10, 10), 右下角是否有X.y + random(-10, 10));
                    sleep(30000);
                } else {
                    utils.log("跳过广告");
                    点击屏幕(跳过位置.region - 20 + random(-10, 10), 跳过位置.y + random(-10, 10));
                    sleep(2000);
                    // if (root.isInAdPage()) {
                    //     点击返回键();
                    // }
                }
            }
        }
    } else {
        var 右上X位置 = 右上角X(inputton, yoloinputton);
        if (右上X位置) {
            let 是否去体验广告 = 体验可领取奖励(inputton, yoloinputton);
            let 进入微信试玩 = FW("进入微信小", inputton, 0, device.height / 2, device.width, device.height * 0.9);
            if (是否去体验广告) {
                utils.log("去体验可领取奖励");
                点击屏幕(device.width * 0.5, device.height * 0.9);
                sleep(1000);
                // 点击返回键();
                关闭快应用广告(20000)
            } else if (进入微信试玩) {
                let 是否获得奖励 = FW("恭喜获得奖励", inputton, 0, device.height * 0.2, device.width, device.height * 0.6);
                if (是否获得奖励) {
                    utils.log("已获得奖励直接关闭广告");
                    点击屏幕(右上X位置.x, 右上X位置.y);
                    sleep(2000);
                } else {
                    utils.log("进入微信小程序试玩");
                    let 离开时间 = 读秒(inputton, 0, 0, device.width, device.width * 0.3);
                    if (离开时间) {
                        点击屏幕(进入微信试玩.x + random(-10, 10), 进入微信试玩.y + random(-10, 10));
                        广告循环次数 = 0
                        sleep(6000);
                        关闭快应用广告(离开时间 * 1000 + 2000);
                        return true;
                    } else {
                        点击屏幕(进入微信试玩.x + random(-10, 10), 进入微信试玩.y + random(-10, 10));
                        广告循环次数 = 0
                        sleep(6000);
                        关闭快应用广告(15000);
                        return true;
                    }
                }
            } else {
                var 读取时间 = 读秒(inputton, 0, 右上X位置.y - 40, device.width, 右上X位置.y + 40);
                if (读取时间) {
                    utils.log("广告播放中等待关闭");
                    sleep(500);
                } else {
                    utils.log("关闭广告");
                    点击屏幕(右上X位置.x, 右上X位置.y);
                    sleep(2000);
                    // if (root.isInAdPage()) {
                    //     点击返回键();
                    // }
                }
            }
        }
    }
}
/////////////
function 再看一个获取更多奖励(inputton, yoloinputton) {
    var 再看一个获取更多奖励按钮 = FW("再看一个获取更多奖励", inputton, 0, device.height * 0.5, device.width, device.height * 0.9);
    if (再看一个获取更多奖励按钮) {
        点击屏幕(再看一个获取更多奖励按钮.x + random(-10, 10), 再看一个获取更多奖励按钮.y + random(-10, 10));
        sleep(500);
        utils.log("再看一个获取更多奖励");
        return true;
    }
}
//
function 我要直接拿奖励(inputton, yoloinputton) {
    var 我要直接拿奖励按钮 = FW("我要直接", inputton, 0, device.height * 0.5, device.width, device.height * 0.8);
    if (我要直接拿奖励按钮) {
        if (yoloinputton) {
            let 判断X位置 = 过滤yolo("X", yoloinputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, + 400, 我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y + 500)
            if (判断X位置) {
                utils.log("关闭直接拿奖励");
                点击屏幕(判断X位置.x, 判断X位置.y);
                广告循环次数 = 0
                return true;
            }
        }
        var 检测时间 = FW("自动放弃", inputton, 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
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
            let 右上角跳过 = 跳过(inputton, yoloinputton);
            if (右上角跳过) {
                let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
                if (离开时间) {
                    utils.log("我要直接拿奖励");
                    点击屏幕(我要直接拿奖励按钮.x + random(-10, 10), 我要直接拿奖励按钮.y + random(-10, 10));
                    广告循环次数 = 0
                    sleep(3000);
                    关闭快应用广告(离开时间 * 1000 + 2000);
                    return true;
                } else {
                    utils.log("我要直接拿奖励");
                    点击屏幕(我要直接拿奖励按钮.x + random(-10, 10), 我要直接拿奖励按钮.y + random(-10, 10));
                    广告循环次数 = 0
                    sleep(3000);
                    关闭快应用广告(5000);
                    return true;
                }
            } else {
                utils.log("我要直接拿奖励");
                点击屏幕(我要直接拿奖励按钮.x + random(-10, 10), 我要直接拿奖励按钮.y + random(-10, 10));
                广告循环次数 = 0
                sleep(3000);
                关闭快应用广告(5000);
                return true;
            }
        }
    }
    return null;
}
//
function 抓住奖励机会(inputton, yoloinputton) {
    var 抓住奖励机会按钮 = FF([{ text: "抓住奖励机会", region: [0, device.height / 2, device.width, device.height] }, { text: "放弃奖励离开", region: [0, device.height / 2, device.width, device.height] }], inputton);
    if (抓住奖励机会按钮.success) {
        广告循环次数 = 0
        utils.log("抓住奖励机会");
        let 按钮位置 = 抓住奖励机会按钮.rigion.find((item) =>
            item.text.includes("抓住奖励机会")
        ).center;
        点击屏幕(按钮位置[0] + random(-10, 10), 按钮位置[1] + random(-10, 10));
        sleep(1000);
        return true;
    }
}
//
function 继续观看(inputton, yoloinputton) {
    var 继续观看按钮位置 = FWW("继续观看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (继续观看按钮位置) {
        let 右下角X = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.6, device.width, device.height * 0.9)
        if (右下角X) {
            utils.log("关闭底部弹窗");
            点击屏幕(右下角X.x + random(-10, 10), 右下角X.y + random(-10, 10));
            sleep(1000);
            return true;
        } else {
            if (广告循环次数 > 5) {
                let 残忍离开位置 = FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
                if (残忍离开位置) {
                    广告循环次数 = 0
                    utils.log("多次点击选择残忍离开");
                    点击屏幕(残忍离开位置.x + random(-10, 10), 残忍离开位置.y + random(-10, 10));
                    sleep(3000);
                    return true;
                } else {
                    utils.log("继续观看");
                    广告循环次数 = 0
                    点击屏幕(继续观看按钮位置.x + random(-10, 10), 继续观看按钮位置.y + random(-10, 10));
                    sleep(1000);
                    return true;
                }
            } else {
                utils.log("继续观看");
                广告循环次数 = 0
                点击屏幕(继续观看按钮位置.x + random(-10, 10), 继续观看按钮位置.y + random(-10, 10));
                sleep(1000);
                return true;
            }
        }
    }
}
//
function 放弃福利(inputton, yoloinputton) {
    var 放弃福利按钮位置 = FW("放弃福", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (放弃福利按钮位置) {
        广告循环次数 = 0
        utils.log("放弃福利");
        点击屏幕(放弃福利按钮位置.x + random(-10, 10), 放弃福利按钮位置.y + random(-10, 10));
        sleep(1000);
        return true;
    }
}
//
function 留下看看(inputton, yoloinputton) {
    var 留下看看按钮位置 = FW("留下看看", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (留下看看按钮位置) {
        if (广告循环次数 > 5) {
            let 残忍离开位置 = FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
            if (残忍离开位置) {
                广告循环次数 = 0
                utils.log("多次点击选择残忍离开");
                点击屏幕(残忍离开位置.x + random(-10, 10), 残忍离开位置.y + random(-10, 10));
                sleep(3000);
                return true;
            } else {
                utils.log("留下看看");
                点击屏幕(留下看看按钮位置.x + random(-10, 10), 留下看看按钮位置.y + random(-10, 10));
                sleep(3000);
                return true;
            }
        } else {
            utils.log("留下看看");
            点击屏幕(留下看看按钮位置.x + random(-10, 10), 留下看看按钮位置.y + random(-10, 10));
            sleep(3000);
            return true;
        }
    }
}
//
function 残忍离开(inputton, yoloinputton) {
    var 残忍离开按钮位置 = FW("残忍离开", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (残忍离开按钮位置) {
        广告循环次数 = 0
        let 回答正确 = FW("回答正确即可", inputton, 残忍离开按钮位置.x - 364, 残忍离开按钮位置.y - 662, 残忍离开按钮位置.x + 336, 残忍离开按钮位置.y);
        if (回答正确) {
            let 正确答案 = 识别区域内文字(inputton, 回答正确.x - 364, 回答正确.y + 44, 回答正确.x + 336, 回答正确.y + 436)
            if (正确答案 && 正确答案.length == 2) {
                let 正确答案位置 = 正确答案.reduce((prev, current) =>
                    (current.text.length > prev.text.length) ? current : prev
                ).center;
                utils.log("选择正确答案");
                点击屏幕(正确答案位置[0] + random(-100, 100), 正确答案位置[1] + random(-10, 10));
                sleep(1000);
                return true;
            } else {
                utils.log("残忍离开");
                点击屏幕(残忍离开按钮位置.x + random(-10, 10), 残忍离开按钮位置.y + random(-10, 10));
                sleep(1000);
                return true;
            }
        } else {
            utils.log("残忍离开");
            点击屏幕(残忍离开按钮位置.x + random(-10, 10), 残忍离开按钮位置.y + random(-10, 10));
            sleep(1000);
            return true;
        }
    }
}
//
function 去领取奖励(inputton, yoloinputton) {
    var 去领取奖励广告 = FF([{ text: "去领取奖励", region: [0, device.height / 2, device.width, device.height] }, { text: "坚持退出", region: [0, device.height / 2, device.width, device.height] }], inputton);
    if (去领取奖励广告.success) {
        utils.log("去领取奖励");
        let 按钮位置 = 去领取奖励广告.rigion.find((item) =>
            item.text.includes("去领取奖励")
        ).center;
        广告循环次数 = 0
        点击屏幕(按钮位置[0] + random(-10, 10), 按钮位置[1] + random(-10, 10));
        sleep(1000);
        return true;
    }
}
//
function 返回继续体验(inputton, yoloinputton) {
    var 返回继续体验广告 = FW("返回继续体验", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (返回继续体验广告) {
        let 右上角跳过 = 跳过(inputton, yoloinputton);
        if (右上角跳过) {
            let 离开时间 = 读秒(inputton, 0, 右上角跳过.y - 40, device.width, 右上角跳过.y + 40);
            if (离开时间) {
                utils.log("返回继续体验");
                点击屏幕(返回继续体验广告.x + random(-10, 10), 返回继续体验广告.y + random(-10, 10));
                广告循环次数 = 0
                sleep(5000);
                关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                utils.log("强制跳过广告");
                点击屏幕(右上角跳过.region - 20 + random(-10, 10), 右上角跳过.y + random(-10, 10));
                广告循环次数 = 0
                sleep(5000);
                return true;
            }
        } else {
            utils.log("未检测到时间返回继续体验");
            点击屏幕(返回继续体验广告.x + random(-10, 10), 返回继续体验广告.y + random(-10, 10));
            广告循环次数 = 0
            sleep(5000);
            关闭快应用广告(15000);
            return true;
        }
    }
}
//
function 去微信看短剧(inputton, yoloinputton) {
    var 进入微信程序广告 = FW("去微信看短剧", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入微信程序广告) {
        utils.log("去微信看短剧");
        点击屏幕(进入微信程序广告.x + random(-10, 10), 进入微信程序广告.y + random(-10, 10));
        广告循环次数 = 0
        sleep(6000);
        关闭快应用广告(15000);
        return true;
    }
    return false;
}
//
function 暂未获得奖励(inputton, yoloinputton) {
    let 暂未获得界面 = FF([{ text: "暂未获得", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "放弃", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "继续", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], inputton);
    if (暂未获得界面.success) {
        utils.log("放弃奖励")
        let 放弃按钮 = 暂未获得界面.rigion.find((item) => item.text.includes("放弃")).center;
        点击屏幕(放弃按钮[0] + random(-10, 10), 放弃按钮[1] + random(-10, 10))
        sleep(3000);
        return true;
    }
}
//
function 取消安装(inputton, yoloinputton) {
    let 暂未获得界面 = FF([{ text: "安装完成", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "是否立即", region: [0, device.height * 0.3, device.width, device.height * 0.7] }, { text: "取消", region: [0, device.height * 0.3, device.width, device.height * 0.7] }], inputton);
    if (暂未获得界面.success) {
        utils.log("取消安装")
        let 放弃按钮 = 暂未获得界面.rigion.find((item) => item.text.includes("取消")).center;
        点击屏幕(放弃按钮[0] + random(-10, 10), 放弃按钮[1] + random(-10, 10))
        sleep(2000);
        return true;
    }
}
//
//
function 查看广告详情(inputton, yoloinputton) {
    var 进入查询广告 = FW("查看广告详情", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入查询广告) {
        utils.log("查看广告详情");
        点击屏幕(进入查询广告.x + random(-10, 10), 进入查询广告.y + random(-10, 10));
        广告循环次数 = 0
        sleep(2000);
        关闭快应用广告(2000);
        return true;
    }
    return false;
}
//
function 立即前往(inputton, yoloinputton) {
    var 立即前往广告 = FW("立即前往", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (立即前往广告) {
        utils.log("立即前往");
        点击屏幕(立即前往广告.x + random(-10, 10), 立即前往广告.y + random(-10, 10));
        广告循环次数 = 0
        sleep(2000);
        关闭快应用广告(10000);
        return true;
    }
    return false;
}
//
function 下载弹窗(inputton, yoloinputton) {
    var 下载弹窗页面 = FF([{ text: "出于安全考虑", region: [0, device.height * 0.4, device.width, device.height * 0.6] }, { text: "取消", region: [0, device.height * 0.4, device.width, device.height * 0.6] }], inputton);
    if (下载弹窗页面.success) {
        utils.log("出现安装弹窗");
        var 下载弹窗按钮 = 下载弹窗页面.rigion.find((item) =>
            item.text.includes("金喜")
        ).center;
        点击屏幕(下载弹窗按钮[0], 下载弹窗按钮[1]);
        sleep(500);
        return true;
    }
}
///////////////////////
function 右上角X(inputton, yoloinputton) {
    if (yoloinputton) {
        var 右上X位置 = 过滤yolo("X", yoloinputton, device.width * 0.6, 0, device.width, device.height * 0.1)
        if (右上X位置) {
            return 右上X位置;
        } else {
            return false;
        }
    }
}
//
function 读秒(inputton, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    let 时间位置 = FW("秒", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
    if (时间位置) {
        if (时间位置.text.match(/\d+/g)) {
            return Number(时间位置.text.match(/\d+/g)[0]);
        }
    } else {
        let S = FW("S", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
        if (S) {
            if (S.text.match(/\d+/g)) {
                return Number(S.text.match(/\d+/g)[0]);
            }
        } else {
            let s = FW("s", inputton, XTOP, YTOP, XBOTTOM, YBOTTOM);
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
    let 点击广告可领取位置 = FW("点击广告可领取", inputton, 0, 0, device.width, device.height * 0.1);
    if (点击广告可领取位置) {
        return 点击广告可领取位置;
    }
}
//
function 体验可领取奖励(inputton, yoloinputton) {
    let 体验可领取奖励位置 = FF([{ text: "体验", region: [0, 0, device.width, device.height * 0.1] }, { text: "可", region: [0, 0, device.width, device.height * 0.1] }], inputton);
    if (体验可领取奖励位置.success) {
        return 体验可领取奖励位置;
    }
}
//处理快应用广告,(需要改动,打开APP()功能换成自己的)
function 关闭快应用广告(自定义延迟time) {
    let 机器型号 = device.brand.toUpperCase();
    if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
        点击home键();
        sleep(1000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
            let 机型型号垃圾桶位置 = 过滤yolo("trash", 机器型号垃圾桶, 0, device.height * 0.7, device.width, device.height)
            if (机型型号垃圾桶位置) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                // 点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
        点击home键();
        sleep(1000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机型型号X = 识别全屏yoloX();
            let 机器型号X位置 = 过滤yolo("X", 机型型号X, 0, device.height * 0.83, device.width, device.height);
            if (机器型号X位置) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                // 点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    } else if (机器型号 == "OPPO") {
        点击home键();
        sleep(1000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机器型号OCR = 识别全屏OCR();
            let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
            if (查找清除按钮) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    } else {
        点击home键();
        sleep(1000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 15; i++) {
            let 机型型号X = 识别全屏yoloX();
            let 机器型号X位置 = 过滤yolo("X", 机型型号X, 0, device.height * 0.83, device.width, device.height);
            if (机器型号X位置) {
                sleep(1000);
                utils.log("找到系统功能界面");
                sleep(自定义延迟time);
                utils.log("返回到APP");
                打开APP();
                sleep(1000);
                // 点击返回键();
                break;
            } else {
                utils.log("尝试关闭快应用广告");
                点击菜单键();
                sleep(3000);
            }
        }
    }
}
//
function 正在逛街(inputton, yoloinputton) {
    var 查找逛街位置标签;
    查找逛街位置标签 = FW("再逛", inputton, 0, 0, device.width, device.height * 0.1);
    if (查找逛街位置标签) {
        广告循环次数 = 0
        var 是否有弹窗 = 过滤yolo("X", yoloinputton, 0, device.height * 0.5, device.width, device.height * 0.9)
        if (是否有弹窗) {
            utils.log("关闭逛街弹窗");
            点击屏幕(是否有弹窗.x + random(-10, 10), 是否有弹窗.y + random(-10, 10));
            sleep(1000);
            return true;
        } else {
            utils.log("正在广告逛街");
            滑动屏幕(random(344, 711), 1700, random(343, 648), 466);
            sleep(random(1000, 3000));
            滑动屏幕(random(344, 711), 1700, random(343, 648), 466);
            sleep(100)
            return true;
        }
    }
}
//
function 去下载拿奖励(inputton, yoloinputton) {
    let 去下载按钮 = FW("去下载拿奖励", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (去下载按钮) {
        let 广告关闭按钮 = FW("关闭广告", inputton, 0, device.height / 2, device.width, device.height * 0.9);
        if (广告关闭按钮) {
            utils.log("放弃下载");
            点击屏幕(广告关闭按钮.x + random(-10, 10), 广告关闭按钮.y + random(-10, 10));
            sleep(1000);
            return true;
        } else {
            utils.log("去下载拿奖励");
            点击屏幕(去下载按钮.x + random(-10, 10), 去下载按钮.y + random(-10, 10));
            sleep(1000);
            关闭快应用广告(2000);
            return true;
        }
    }
}
//
function 去看下载领取奖励(inputton, yoloinputton) {
    var 去看下载领取奖励按钮;
    去看下载领取奖励按钮 = FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2] }, { text: "下载可", region: [0, 0, device.width, device.height * 0.2] }, { text: "秒", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    if (去看下载领取奖励按钮.success) {
        广告循环次数 = 0
        utils.log("等待自动放弃");
        return true;
    }
}
//
function 羊毛福利(inputton, yoloinputton) {
    var 残忍离开按钮位置 = FW("羊毛福利", inputton, 0, 0, device.width, device.height * 0.9);
    if (残忍离开按钮位置) {
        let 羊毛福利X位置 = 过滤yolo("X", yoloinputton, device.width * 0.7, device.height * 0.2, device.width, device.height * 0.5)
        if (羊毛福利X位置) {
            广告循环次数 = 0
            utils.log("关闭羊毛福利");
            点击屏幕(羊毛福利X位置.x + random(-10, 10), 羊毛福利X位置.y + random(-10, 10));
            sleep(1000);
            return true;
        }
    }
}
//
function 打开第三方应用(inputton, yoloinputton) {
    var 进入查询广告 = FW("打开第三方应用", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入查询广告) {
        utils.log("打开第三方应用");
        点击屏幕(进入查询广告.x + random(-10, 10), 进入查询广告.y + random(-10, 10));
        广告循环次数 = 0
        sleep(2000);
        关闭快应用广告(15000);
        return true;
    }
    return false;
}
//
function 我要更快拿奖励(inputton, yoloinputton) {
    var 进入查询广告 = FW("我要更快拿奖", inputton, 0, device.height / 2, device.width, device.height * 0.9);
    if (进入查询广告) {
        utils.log("我要更快拿奖励");
        点击屏幕(进入查询广告.x + random(-10, 10), 进入查询广告.y + random(-10, 10));
        广告循环次数 = 0
        sleep(2000);
        关闭快应用广告(10000);
        return true;
    }
    return false;
}
//
//打开APP
function 打开APP() {
    // if (root状态 == "已root") {
    //     root.launchApp(APP_PACKAGE_NAME);
    // } else {

    // }
    launchPackage(APP_PACKAGE_NAME);
}
//退出APP
function 退出APP() {
    // if (root状态 == "已root") {
    //     root.killPackage(APP_PACKAGE_NAME);
    // } else {
    //     let 机器型号 = device.brand.toUpperCase();
    //     if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
    //         点击home键();
    //         sleep(2000);
    //         点击菜单键();
    //         sleep(3000);
    //         for (let i = 0; i < 5; i++) {
    //             let 机器型号垃圾桶 = 全屏识别指定yoloTrash();
    //             if (机器型号垃圾桶 && 机器型号垃圾桶.x >= 0 && 机器型号垃圾桶.x <= device.width && 机器型号垃圾桶.y >= device.height * 0.7 && 机器型号垃圾桶.y <= device.height) {
    //                 sleep(1000);
    //                 点击屏幕(机器型号垃圾桶.x, 机器型号垃圾桶.y);
    //                 utils.log("退出APP");
    //                 break;
    //             } else {
    //                 utils.log("查找关闭任务界面");
    //                 点击菜单键();
    //                 sleep(3000);
    //             }
    //         }
    //     } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
    //         点击home键();
    //         sleep(2000);
    //         点击菜单键();
    //         sleep(3000);
    //         for (let i = 0; i < 5; i++) {
    //             let 机型型号X = yolofindOne("2", ["X"], [0, device.height * 0.83, device.width, device.height], { prob: 0.3, Nms: 0.45, size: 960 });
    //             if (机型型号X) {
    //                 sleep(1000);
    //                 点击屏幕(机型型号X.x, 机型型号X.y);
    //                 utils.log("关闭APP");
    //                 break;
    //             } else {
    //                 utils.log("查找关闭任务界面");
    //                 点击菜单键();
    //                 sleep(3000);
    //             }
    //         }
    //     } else {
    //         点击home键();
    //         sleep(2000);
    //         点击菜单键();
    //         sleep(3000);
    //         for (let i = 0; i < 5; i++) {
    //             let 机器型号OCR = 识别全屏OCR();
    //             let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
    //             if (查找清除按钮) {
    //                 sleep(1000);
    //                 点击屏幕(查找清除按钮.x, 查找清除按钮.y);
    //                 utils.log("清除当前运行APP");
    //                 break;
    //             } else {
    //                 utils.log("查找关闭任务界面");
    //                 点击菜单键();
    //                 sleep(3000);
    //             }
    //         }
    //     }
    // }
    广告时间 = 0;
    let 机器型号 = device.brand.toUpperCase();
    if (机器型号 == "HONOR" || 机器型号 == "HUAWEI") {
        点击home键();
        sleep(2000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 5; i++) {
            let 机器型号垃圾桶YOLO = 全屏识别指定yoloTrash();
            let 机器型号垃圾桶 = 过滤yolo("trash", 机器型号垃圾桶YOLO, 0, device.height * 0.7, device.width, device.height)
            if (机器型号垃圾桶) {
                sleep(1000);
                点击屏幕(机器型号垃圾桶.x, 机器型号垃圾桶.y);
                utils.log("退出APP");
                break;
            } else {
                utils.log("查找关闭任务界面");
                点击菜单键();
                sleep(3000);
            }
        }
    } else if (机器型号 == "REDMI" || 机器型号 == "VIVO") {
        点击home键();
        sleep(2000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 5; i++) {
            let 机型型号X = 识别全屏yoloX();
            let 机型型号X位置 = 过滤yolo("X", 机型型号X, 0, device.height * 0.83, device.width, device.height)
            if (机型型号X位置) {
                sleep(1000);
                点击屏幕(机型型号X位置.x, 机型型号X位置.y);
                utils.log("关闭APP");
                break;
            } else {
                utils.log("查找关闭任务界面");
                点击菜单键();
                sleep(3000);
            }
        }
    } else if (机器型号 == "OPPO") {
        点击home键();
        sleep(2000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 5; i++) {
            let 机器型号OCR = 识别全屏OCR();
            let 查找清除按钮 = FWW("清除", 机器型号OCR, 0, device.height * 0.7, device.width, device.height);
            if (查找清除按钮) {
                sleep(1000);
                点击屏幕(查找清除按钮.x, 查找清除按钮.y);
                utils.log("清除当前运行APP");
                break;
            } else {
                utils.log("查找关闭任务界面");
                点击菜单键();
                sleep(3000);
            }
        }
    } else {
        点击home键();
        sleep(2000);
        点击菜单键();
        sleep(3000);
        for (let i = 0; i < 5; i++) {
            let 机型型号X = 识别全屏yoloX();
            let 机型型号X位置 = 过滤yolo("X", 机型型号X, 0, device.height * 0.83, device.width, device.height)
            if (机型型号X位置) {
                sleep(1000);
                点击屏幕(机型型号X位置.x, 机型型号X位置.y);
                utils.log("关闭APP");
                break;
            } else {
                utils.log("查找关闭任务界面");
                点击菜单键();
                sleep(3000);
            }
        }
    }
}
//点击屏幕
function 点击屏幕(x坐标, y坐标) {
    if (root状态 == "已root") {
        root.rootLongPress(x坐标, y坐标, random(5, 10))
        // root.rootTap(x坐标, y坐标);
    } else {
        HID.mouseClick(x坐标, y坐标);
    }
}
//滑动屏幕
function 滑动屏幕(x1, y1, x2, y2) {
    if (root状态 == "已root") {
        root.rootSwipe(x1, y1, x2, y2, random(200, 500));
    } else {
        HID.mouseSwipe1(x1, y1, x2, y2, 3, 2);
    }
}
//点击home键
function 点击home键() {
    if (root状态 == "已root") {
        root.rootKeyevent(3)
    } else {
        HID.keyHome();
    }
}
//点击返回键
function 点击返回键() {
    if (root状态 == "已root") {
        root.rootKeyevent(4)
    } else {
        HID.keyBack();
    }
}
//点击菜单键
function 点击菜单键() {
    if (root状态 == "已root") {
        root.rootKeyevent(82)
    } else {
        HID.keyRecent();
    }
}
// 检查退出条件
function checkExitConditions() {
    function setRuntimes() {
        let runtimes = storage.get("runtimes", {});
        runtimes[CURRENT_APP.id] = Date.now() - startTime;
        storage.put("runtimes", runtimes);
    }
    if (storage.get("reset", false)) {
        setRuntimes()
        utils.log(`配置更新，退出脚本`);
        return "配置更新";
    }
    if (!root.isRooted && !HID.deviceState()) {
        setRuntimes()
        utils.log(`HID失效,退出脚本`);
        return "HID失效"
    }
    if (Date.now() - startTime > DURATION_TIME) {
        setRuntimes()
        utils.log(`脚本运行${duration}分钟，退出`);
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
function yolofindOne(yoloName, labels, region, config) {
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
function 识别全屏OCR() {
    let ppOCR;
    ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    var confidence = 0.3;
    var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var result = ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
    ppOCR.exit();
    return result;
}
function 识别全屏yoloX() {
    return yolofindOne("2", ["X"], false, { prob: 0.3, Nms: 0.45, size: 960 });
}
function 全屏识别指定yoloTrash() {
    return yolofindOne("trash", ["trash"], false, { prob: 0.9, Nms: 0.45, size: 680 });
}
function 过滤yolo(Word, yoloresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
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
function FWW(Word, YYresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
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
function 跳过最左边是否有数字(inputton, yoloinputton) {
    let 判断跳过的坐标 = FW("跳过", inputton, 0, 0, device.width, device.height * 0.2);
    if (判断跳过的坐标) {
        let validItems = inputton.filter(item => item.center[0] > 0 && item.center[0] < 150 && item.center[1] > 判断跳过的坐标.y - 80 && item.center[1] < 判断跳过的坐标.y + 80);
        if (validItems.length === 0) {
            return "null";
        }
        return validItems[0].text;
    }
    return "null";
}
//导出脚本
module.exports = apprun;