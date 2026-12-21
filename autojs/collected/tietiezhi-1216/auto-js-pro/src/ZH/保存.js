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
var tools = require("../modules/tools_v_hidvision");
var utils = tools.utils;
var hid = new tools.Hid();
var yolo = new tools.Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    /* 华为大退垃圾桶 */
    { model: "trash", useGPU: true, config: { prob: 0.9, nms: 0.45, size: 680 }, className: ["trash"] }
]);
log("开始");
/* 必须：初始化创建存储系统 */
const storage = storages.create("earnbot");
var installPassword = storage.get("installPassword", "");
var config = storage.get("config", {});
var { duration } = config; // 脚本持续时长，单位：分钟

/* 必须：脚本的全局常量 */
const SCRIPT_NAME = "辣椒极速版【YoloHid】"; // 脚本名称
const APP_LABEL = "辣椒极速版"; // 执行的app名称
const APP_PACKAGE_NAME = "com.yaojiu.lajiao"; // 执行的app包名

/* 必须：当脚本执行完成后，或者是脚本遇到不得不退出的报错的时候，必须调用 finish 函数来退出函数 */
const finish = () => {
    const finished = storage.get("finished", []);
    finished.push(`${APP_LABEL}<${APP_PACKAGE_NAME}>`);
    storage.put("finished", finished);
};
// 加载插件，只需要加载一次
var ppOCR = $plugins.load("com.daowuya.ppocrv3");
//初始化，加载模型，只需要加载一次
ppOCR.init(false);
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
// apprun();
//脚本主程序
var img = utils.screenshots();
var confidence = 0.3;
var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
let start = new Date();
var aaaa = ppOCR.ocr(img.bitmap, confidence, [0, 0, device.width, device.height], scale);
let end = new Date();
console.log("耗时：" + (end - start) + "毫秒");
console.log(aaaa);
img.recycle();



function apprun() {
    console.log("开始执行脚本");
    创建任务配置文件();
    while (true) {
        if (Date.now() - startTime > duration * 1000 * 60) {
            finish();
        }
        if (!用户登录状态) {
            打开APP();
            sleep(500);
            登录成功();
        } else {
            去瓜分金币次数 = readSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 1).match(/\d+/g)[0];
            每日金蛋挑战次数 = readSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 2).match(/\d+/g)[0];
            观看小视频次数 = readSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 3).match(/\d+/g)[0];
            if (Number(去瓜分金币次数) < 3) {
                console.log("开始执行瓜分金币任务");
                瓜分金币任务();
            } else {
                if (Number(观看小视频次数) < 5) {
                    console.log("开始执行看小视频任务");
                    观看小视频任务();
                } else {
                    if (开宝箱倒计时 < Date.now()) {
                        console.log("开始执行开宝箱任务");
                        开宝箱任务();
                    } else {
                        console.log("开始执行随机刷视频任务");
                        随机刷视频();
                    }
                }
            }
        }
    }
}
//创建任务配置文件
function 创建任务配置文件() {
    var 配置文件是否存在 = false;
    while (!配置文件是否存在) {
        if (!files.exists("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt")) {
            files.removeDir("/sdcard/辣椒极速版/");
            files.ensureDir("/sdcard/辣椒极速版/");
            files.createWithDirs("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt");
            配置文件是否存在 = true;
            let filePath = "/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt";
            let writer = files.open(filePath, "w");
            writer.write("去瓜分金币次数=0\n");
            writer.write("每日金蛋挑战次数=0\n");
            writer.write("观看小视频次数=0\n");
            writer.close();
        } else {
            配置文件是否存在 = true;
        }
    }
}
//登录成功后的界面
function 登录成功() {
    var 已登录特征;
    while (用户登录状态 == false) {
        if (用户登录状态 == false) {
            for (let i = 0; i < 5; i++) {
                已登录特征 = FF(
                    [
                        {
                            text: "动态",
                            region: [
                                0,
                                device.height * 0.3,
                                device.width / 2,
                                device.height * 0.6,
                            ],
                        },
                        {
                            text: "粉丝",
                            region: [
                                0,
                                device.height * 0.3,
                                device.width / 2,
                                device.height * 0.6,
                            ],
                        },
                        {
                            text: "关注",
                            region: [
                                0,
                                device.height * 0.3,
                                device.width / 2,
                                device.height * 0.6,
                            ],
                        },
                    ],
                    [0, device.height * 0.3, device.width / 2, device.height * 0.6]
                );
                if (已登录特征.success) {
                    console.log("已登录");
                    用户登录状态 = true;
                    break;
                } else {
                    欢迎界面();
                    sleep(10);
                    未登录红包弹窗();
                    sleep(10);
                    点击底部我的按钮();
                    sleep(10);
                    登录界面();
                    sleep(10);
                    观看视频领取奖励();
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
//app刷视频的主界面
// function 主界面() {
//   var 结果 = 0;
//   while (结果 == 0) {
//     var 主界面位置;
//     for (let i = 0; i < 5; i++) {
//       主界面位置 = FF(
//         [
//           { text: "首页", region: [0, 0, device.width, device.height] },
//           { text: "我的", region: [0, 0, device.width, device.height] },
//           { text: "/6", region: [0, 0, device.width, device.height] },
//         ],
//         [0, 0, device.width, device.height]
//       );
//       if (主界面位置.success) {
//         结果 = 1;
//         console.log("进入到app主界面");
//         break;
//       } else {
//         点击底部首页按钮();
//         sleep(10);
//         观看视频领取奖励();
//         sleep(10);
//         退出任务界面();
//         sleep(10);
//         广告弹窗();
//         sleep(10);
//         签到成功弹窗();
//         sleep(10);
//       }
//     }
//     if (!主界面位置.success) {
//       退出APP();
//       sleep(2000);
//       打开APP();
//     }
//   }
// }
// function 任务界面() {
//   var 寻找结果 = 0;
//   while (寻找结果 == 0) {
//     var 任务界面位置;
//     var 任务界面位置计时;
//     for (let i = 0; i < 5; i++) {
//       任务界面位置 = FW(
//         "开宝箱得金币",
//         0,
//         device.height * 0.8,
//         device.width,
//         device.height
//       );
//       if (任务界面位置) {
//         寻找结果 = 1;
//         console.log("进入到任务界面");
//         break;
//       } else {
//         任务界面位置计时 = FF(
//           [
//             {
//               text: "时",
//               region: [0, device.height * 0.8, device.width, device.height],
//               text: "分",
//               region: [0, device.height * 0.8, device.width, device.height],
//               text: "秒",
//               region: [0, device.height * 0.8, device.width, device.height],
//             },
//           ],
//           [0, device.height * 0.8, device.width, device.height]
//         );
//         if (任务界面位置计时.success) {
//           寻找结果 = 1;
//           console.log("进入到任务界面");
//           break;
//         } else {
//           点击底部首页按钮();
//           sleep(10);
//           观看视频领取奖励();
//           sleep(10);
//           红包计时();
//           sleep(10);
//           广告弹窗();
//           sleep(10);
//           签到成功弹窗();
//           sleep(10);
//         }
//       }
//     }
//     if (!任务界面位置 && !任务界面位置计时.success) {
//       退出APP();
//       sleep(2000);
//       打开APP();
//     }
//   }
// }
//点击底部我的按钮
function 点击底部我的按钮() {
    let 底部字体 = FF(
        [
            {
                text: "首页",
                region: [0, device.height * 0.8, device.width, device.height],
            },
            {
                text: "热门",
                region: [0, device.height * 0.8, device.width, device.height],
            },
            {
                text: "发现",
                region: [0, device.height * 0.8, device.width, device.height],
            },
            {
                text: "我的",
                region: [0, device.height * 0.8, device.width, device.height],
            },
        ],
        [0, device.height * 0.8, device.width, device.height]
    );
    if (底部字体.success) {
        let 我的按钮位置 = 底部字体.ocrResult.find((item) =>
            item.text.includes("我的")
        ).center;
        console.log("点击底部我的按钮");
        hid.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
        sleep(1000);
    }
}
//点击底部我的按钮
function 点击底部首页按钮() {
    let 底部字体 = FF(
        [
            {
                text: "首页",
                region: [0, device.height * 0.8, device.width, device.height],
            },
            {
                text: "热门",
                region: [0, device.height * 0.8, device.width, device.height],
            },
            {
                text: "发现",
                region: [0, device.height * 0.8, device.width, device.height],
            },
            {
                text: "我的",
                region: [0, device.height * 0.8, device.width, device.height],
            },
        ],
        [0, device.height * 0.8, device.width, device.height]
    );
    if (底部字体.success) {
        let 我的按钮位置 = 底部字体.ocrResult.find((item) =>
            item.text.includes("首页")
        ).center;
        console.log("点击底部首页按钮");
        hid.mouseClick(我的按钮位置[0], 我的按钮位置[1]);
        sleep(1000);
    }
}
//正常浏览弹出的界面
function 观看视频领取奖励() {
    var 领取视频奖励位置 = FF([{ text: "恭喜你", region: [0, 0, device.width, device.height * 0.7], }, { text: "看视频奖励", region: [0, 0, device.width, device.height * 0.7], },], [0, 0, device.width, device.height * 0.7]);
    if (领取视频奖励位置.success) {
        var 视频按钮位置 = 领取视频奖励位置.ocrResult.find((item) => item.text.includes("看视频奖励")).center;
        console.log("看视频奖励");
        hid.mouseClick(视频按钮位置[0], 视频按钮位置[1] + 30);
        sleep(3000);
        广告模块();
    } else {
        if (开宝箱弹窗()) {
            sleep(10);
        } else {
            if (签到成功弹窗()) {
                sleep(10);
            } else {
                广告弹窗();
            }
        }
    }
}
//浮动界面红包点击可进入任务界面
function 红包计时() {
    var 红包计时位置 = FW("/6", 0, 0, device.width * 0.5, device.height);
    if (红包计时位置) {
        console.log("点击进入任务界面");
        hid.mouseClick(红包计时位置.x, 红包计时位置.y);
        sleep(100);
    } else {
        var 彩蛋大奖位置 = FW("彩蛋大奖", 0, 0, device.width * 0.5, device.height);
        if (彩蛋大奖位置) {
            console.log("点击进入任务界面");
            hid.mouseClick(彩蛋大奖位置.x, 彩蛋大奖位置.y);
            sleep(100);
        } else {
            点击底部首页按钮();
        }
    }
}
//退出任务界面
function 退出任务界面() {
    let 退出任务界面位置 = FW(
        "开宝箱得金币",
        0,
        device.height * 0.8,
        device.width,
        device.height
    );
    if (退出任务界面位置) {
        console.log("退出任务界面");
        hid.keyBack();
        向下滑动次数 = 0;
        当前滑动方向 = "向下";
        sleep(500);
    } else {
        let 退出任务界面位置计时 = FF(
            [
                {
                    text: "时",
                    region: [0, device.height * 0.8, device.width, device.height],
                    text: "分",
                    region: [0, device.height * 0.8, device.width, device.height],
                    text: "秒",
                    region: [0, device.height * 0.8, device.width, device.height],
                },
            ],
            [0, device.height * 0.8, device.width, device.height]
        );
        if (退出任务界面位置计时.success) {
            向下滑动次数 = 0;
            当前滑动方向 = "向下";
            console.log("退出任务界面");
            hid.keyBack();
            sleep(500);
        }
    }
}
//初始打开app可能会出现的界面
function 欢迎界面() {
    var 同意位置 = FF(
        [
            {
                text: "欢迎来到辣椒极速版",
                region: [0, device.height * 0.25, device.width, device.height * 0.8],
                text: "同意",
                region: [0, device.height * 0.25, device.width, device.height * 0.8],
                text: "不同意",
                region: [0, device.height * 0.25, device.width, device.height * 0.8],
            },
        ],
        [0, device.height * 0.25, device.width, device.height * 0.8]
    );
    if (同意位置.success) {
        console.log("同意进入app");
        sleep(1000);
        var point = 同意位置.ocrResult.find((item) =>
            item.text.includes("同意")
        ).center;
        hid.mouseClick(point[0], point[1]);
        sleep(5000);
    }
}
//签到成功后的弹窗
function 签到成功弹窗() {
    var 签到成功弹窗弹窗位置 = FF(
        [
            { text: "签到成功", region: [device.width * 0.1, device.height * 0.2, device.width * 0.84, device.height * 0.84], },
            { text: "看视频再送", region: [device.width * 0.1, device.height * 0.2, device.width * 0.84, device.height * 0.84], },
        ],
        [device.width * 0.1, device.height * 0.2, device.width * 0.84, device.height * 0.84]
    );
    if (签到成功弹窗弹窗位置.success) {
        console.log("签到后弹窗");
        sleep(1000);
        var 打开弹窗位置 = 签到成功弹窗弹窗位置.ocrResult.find((item) =>
            item.text.includes("看视频再送")
        ).center;
        hid.mouseClick(打开弹窗位置[0], 打开弹窗位置[1]);
        广告模块();
        return true
    }
}
//开宝箱后出现的弹窗
function 开宝箱弹窗() {
    var 开宝箱弹窗位置 = FF(
        [
            { text: "最高可领取", region: [device.width * 0.2, device.height * 0.6, device.width * 0.84, device.height * 0.84], },
            { text: "金币", region: [device.width * 0.2, device.height * 0.6, device.width * 0.84, device.height * 0.84], },
        ],
        [device.width * 0.2, device.height * 0.6, device.width * 0.84, device.height * 0.84]
    );
    if (开宝箱弹窗位置.success) {
        console.log("开宝箱后弹窗");
        sleep(1000);
        var 打开宝箱弹窗位置 = 开宝箱弹窗位置.ocrResult.find((item) =>
            item.text.includes("最高可领取")
        ).center;
        hid.mouseClick(打开宝箱弹窗位置[0], 打开宝箱弹窗位置[1]);
        广告模块()
        return true
    }
}
//达到时间后收金币
function 收金币() {
    if (每日金蛋挑战次数 < 3) {
        var 收金币位置 = FWW("收金币", 0, 0, device.width, device.height * 0.7);
        if (收金币位置) {
            console.log("点击金蛋");
            hid.mouseClick(收金币位置.x, 收金币位置.y - 50);
            // writeToSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 1, "每日金蛋挑战次数 = " + 每日金蛋挑战次数 + 1)
            sleep(2000);
            广告模块();
        }
    }
}
//未登录打开APP可能会出现的弹窗
function 未登录红包弹窗() {
    var 未登录红包弹窗位置 = FF(
        [
            {
                text: "登录后可领取",
                region: [0, 0, device.width, device.height],
            },
            {
                text: "開",
                region: [0, 0, device.width, device.height],
            },
        ],
        [0, 0, device.width, device.height]
    );
    if (未登录红包弹窗位置.success) {
        console.log("领取登录红包");
        sleep(1000);
        var 打开红包位置 = 未登录红包弹窗位置.ocrResult.find((item) =>
            item.text.includes("開")
        ).center;
        hid.mouseClick(打开红包位置[0], 打开红包位置[1]);
    }
}
//正常浏览会出现的广告弹窗
function 广告弹窗() {
    var 弹窗X位置 = yolo.findOne("2", ["X"], [device.width * 0.07, device.height * 0.15, device.width, device.height * 0.44,]);
    if (弹窗X位置) {
        console.log("关闭运行中广告弹窗");
        sleep(500);
        hid.mouseClick(弹窗X位置.x, 弹窗X位置.y);
        sleep(500);
    } else {
        let 弹窗跳过位置 = FW(
            "跳过",
            device.width * 0.07,
            device.height * 0.15,
            device.width,
            device.height * 0.44
        );
        if (弹窗跳过位置) {
            sleep(500);
            console.log("关闭运行中跳过弹窗");
            hid.mouseClick(弹窗跳过位置.x, 弹窗跳过位置.y);
            sleep(500);
        }
    }
}
//app的登录界面
function 登录界面() {
    登录界面位置 = FF(
        [
            {
                text: "微信登录",
                region: [0, device.height / 2, device.width, device.height],
            },
            {
                text: "支付宝登录",
                region: [0, device.height / 2, device.width, device.height],
            },
            {
                text: "已阅读",
                region: [0, device.height / 2, device.width, device.height],
            },
        ],
        [0, device.height / 2, device.width, device.height]
    );
    if (登录界面位置.success) {
        var 同意协议位置 = 登录界面位置.ocrResult.find((item) =>
            item.text.includes("已阅读")
        ).center;
        console.log("已阅读协议");
        sleep(500);
        hid.mouseClick(同意协议位置[0] - 100, 同意协议位置[1]);
        sleep(500);
        var 微信登录位置 = 登录界面位置.ocrResult.find((item) =>
            item.text.includes("微信登录")
        ).center;
        console.log("微信登录");
        sleep(500);
        hid.mouseClick(微信登录位置[0], 微信登录位置[1]);
        sleep(5000);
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
//滑动屏幕,根据页面特征自动向上或者向下滑动
function 滑动屏幕() {
    if (当前滑动方向 == "向下") {
        console.log("向下滑动");
        hid.mouseSwipe1(random(344, 711), 1292, random(343, 648), 761, 5, 1);
        向下滑动次数 = 向下滑动次数 + 1;
        if (向下滑动次数 >= 7) {
            当前滑动方向 = "向上";
        }
    } else {
        console.log("向上滑动");
        hid.mouseSwipe1(random(343, 648), 761, random(344, 711), 1292, 5, 1);
        向下滑动次数 = 向下滑动次数 - 1;
        if (向下滑动次数 <= 0) {
            当前滑动方向 = "向下";
        }
    }
}
//在任务界面滑动屏幕
function 任务界面滑动() {
    let 退出任务界面位置 = FW(
        "开宝箱得金币",
        0,
        device.height * 0.8,
        device.width,
        device.height
    );
    if (退出任务界面位置) {
        滑动屏幕()
    } else {
        let 退出任务界面位置计时 = FF(
            [
                {
                    text: "时",
                    region: [0, device.height * 0.8, device.width, device.height],
                    text: "分",
                    region: [0, device.height * 0.8, device.width, device.height],
                    text: "秒",
                    region: [0, device.height * 0.8, device.width, device.height],
                },
            ],
            [0, device.height * 0.8, device.width, device.height]
        );
        if (退出任务界面位置计时.success) {
            滑动屏幕()
        }
    }
}
//功能函数////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
//查找文字判断多个预选的文字是否在预定的区域内
function FF(searchs, rigion) {
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var img = utils.screenshots()
    // 加载插件，只需要加载一次
    var ppOCR = $plugins.load("com.daowuya.ppocrv3");
    //初始化，加载模型，只需要加载一次
    ppOCR.init(false);
    var ocrResult = ppOCR.ocr(img.bitmap, 0.3, rigion, scale);
    img.recycle()
    ppOCR.exit()
    var success = searchs.every((target) => {
        return ocrResult.some((item) => {
            return (item.text.includes(target.text) && item.center[0] >= target.region[0] && item.center[0] <= target.region[2] && item.center[1] >= target.region[1] && item.center[1] <= target.region[3]);
        });
    });
    return {
        success, ocrResult: ocrResult.filter((item) => searchs.find((i) => item.text.includes(i.text))),
    };
}
//查找指定的文字是否在预定的区域内
function FW(Word, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var confidence = 0.3;
    var range = [XTOP, YTOP, XBOTTOM, YBOTTOM]; // 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var img = utils.screenshots()
    // 加载插件，只需要加载一次
    var ppOCR = $plugins.load("com.daowuya.ppocrv3");
    //初始化，加载模型，只需要加载一次
    ppOCR.init(false);
    var result = ppOCR.ocr(img.bitmap, confidence, range, scale);
    ppOCR.exit()
    img.recycle()
    var resultfn = result.filter((item) => item.text.includes(Word));
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        return { x, y, text: resultfn[0].text };
    } else {
        return null;
    }
}
//查找指定的文字是否在预定的区域内绝对相等
function FWW(Word, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    var confidence = 0.3;
    var range = [XTOP, YTOP, XBOTTOM, YBOTTOM]; // 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var img = utils.screenshots()
    // 加载插件，只需要加载一次
    var ppOCR = $plugins.load("com.daowuya.ppocrv3");
    //初始化，加载模型，只需要加载一次
    ppOCR.init(false);
    var result = ppOCR.ocr(img.bitmap, confidence, range, scale);
    ppOCR.exit()
    img.recycle()
    var resultfn = result.filter((item) => item.text === Word);
    if (resultfn.length > 0) {
        var [x, y] = resultfn[0].center;
        return { x, y, text: resultfn[0].text };
    } else {
        return null;
    }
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
//任务功能列表
function 瓜分金币任务() {
    打开APP();
    var 瓜分金币按钮位置;
    var 寻找瓜分金币按钮位置 = false;
    while (寻找瓜分金币按钮位置 == false) {
        for (let i = 0; i < 5; i++) {
            var 瓜分金币按钮位置 = FW("去瓜分金币", device.width * 0.64, device.height * 0.09, device.width, device.height * 0.27);
            if (瓜分金币按钮位置) {
                console.log("去瓜分金币");
                sleep(500);
                hid.mouseClick(瓜分金币按钮位置.x, 瓜分金币按钮位置.y);
                sleep(5000);
                writeToSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 1, "去瓜分金币次数 = " + (Number(去瓜分金币次数) + 1))
                寻找瓜分金币按钮位置 = true;
                广告模块();
                break;
            } else {
                观看视频领取奖励();
                sleep(10);
                红包计时();
                sleep(10);
            }
        }
        if (!瓜分金币按钮位置) {
            退出APP();
            sleep(2000);
            打开APP();
        }
    }
}
//任务观看小视频
function 观看小视频任务() {
    打开APP();
    var 观看小视频任务位置;
    var 观看小视频任务按钮位置 = false;
    while (观看小视频任务按钮位置 == false) {
        for (let i = 0; i < 5; i++) {
            var 观看小视频任务位置 = FW("观看小视频", 0, 0, device.width, device.height * 0.8);
            if (观看小视频任务位置) {
                var 点击看视频按钮位置 = FW("去赚钱", 观看小视频任务位置.x, 观看小视频任务位置.y - 100, device.width, 观看小视频任务位置.y + 150);
                if (点击看视频按钮位置) {
                    console.log("观看小视频");
                    sleep(500);
                    hid.mouseClick(点击看视频按钮位置.x, 点击看视频按钮位置.y);
                    sleep(5000);
                    writeToSpecificLine("/sdcard/辣椒极速版/config" + getCurrentDateYyyyMmDd() + ".txt", 3, "观看小视频次数 = " + (Number(观看小视频次数) + 1))
                    观看小视频任务按钮位置 = true;
                    广告模块();
                    break;
                }
            } else {
                观看视频领取奖励();
                sleep(10);
                红包计时();
                sleep(10);
                任务界面滑动();
                sleep(10);
            }
        }
        if (!观看小视频任务位置) {
            退出APP();
            sleep(2000);
            打开APP();
        }
    }
}
//开宝箱任务
function 开宝箱任务() {
    var 寻找结果 = 0;
    while (寻找结果 == 0) {
        var 任务界面位置;
        var 任务界面位置计时;
        for (let i = 0; i < 5; i++) {
            任务界面位置 = FW(
                "开宝箱得金币",
                0,
                device.height * 0.8,
                device.width,
                device.height
            );
            if (任务界面位置) {
                收金币()
                console.log("点击宝箱");
                hid.mouseClick(任务界面位置.x, 任务界面位置.y);
                sleep(2000);
                寻找结果 = 1;
                break;
            } else {
                任务界面位置计时 = FF(
                    [
                        {
                            text: "时",
                            region: [0, device.height * 0.8, device.width, device.height],
                            text: "分",
                            region: [0, device.height * 0.8, device.width, device.height],
                            text: "秒",
                            region: [0, device.height * 0.8, device.width, device.height],
                        },
                    ],
                    [0, device.height * 0.8, device.width, device.height]
                );
                if (任务界面位置计时.success) {
                    var 宝箱剩余时间 = FW("分", 0, device.height * 0.8, device.width, device.height);
                    console.log(宝箱剩余时间.text);
                    开宝箱倒计时 = timeStringToSeconds(宝箱剩余时间.text) * 1000 + Date.now();
                    console.log("宝箱进入倒计时");
                    收金币();
                    寻找结果 = 1;
                    break;
                } else {
                    观看视频领取奖励();
                    sleep(10);
                    红包计时();
                    sleep(10);
                }
            }
        }
        if (!任务界面位置 && !任务界面位置计时.success) {
            退出APP();
            sleep(2000);
            打开APP();
        }
    }
}
//刷视频任务
function 随机刷视频() {
    var 结果 = 0;
    while (结果 == 0) {
        var 主界面位置;
        var 任务彩蛋大奖位置;
        for (let i = 0; i < 5; i++) {
            主界面位置 = FF([{ text: "首页", region: [0, 0, device.width, device.height] }, { text: "我的", region: [0, 0, device.width, device.height] }, { text: "/6", region: [0, 0, device.width, device.height] },], [0, 0, device.width, device.height]);
            if (主界面位置.success) {
                结果 = 1;
                console.log("正在刷视频");
                let 随机滑动 = random(0, 3);
                if (随机滑动 == 0) {
                    hid.mouseSwipe1(random(344, 711), 1292, random(343, 648), 761, 5, 1);
                }
                break;
            } else {
                任务彩蛋大奖位置 = FW("彩蛋大奖", 0, 0, device.width * 0.5, device.height);
                if (任务彩蛋大奖位置) {
                    结果 = 1;
                    console.log("正在刷视频");
                    let 随机滑动 = random(0, 3);
                    if (随机滑动 == 0) {
                        hid.mouseSwipe1(random(344, 711), 1292, random(343, 648), 761, 5, 1);
                    }
                    break;
                } else {
                    点击底部首页按钮();
                    sleep(10);
                    观看视频领取奖励();
                    sleep(10);
                    退出任务界面();
                    sleep(10);
                }
            }
        }
        if (!主界面位置.success && !任务彩蛋大奖位置) {
            退出APP();
            sleep(2000);
            打开APP();
        }
    }
}
//广告模块
function 广告模块() {
    for (广告循环次数 = 0; 广告循环次数 < 3; 广告循环次数++) {
        if (再看一个获取更多奖励()) {
            sleep(10);
        } else {
            if (我要直接拿奖励()) {
                sleep(10);
            } else {
                let 判断情况 = 逛街类广告();
                if (判断情况 == 1) {
                    正在逛街()
                } else if (判断情况 == 2) {
                    去看下载领取奖励()
                } else {
                    广告退出();
                }
            }
        }
    }
}
//广告子功能
//寻找跳过和X
function 广告退出() {
    var 右上X位置 = 右上角X();
    if (右上X位置) {
        var 读取时间 = 读秒();
        if (读取时间) {
            console.log("广告播放中等待关闭");
            sleep(500);
        } else {
            let 界面判断 = FW("开宝箱得金币", 0, device.height * 0.8, device.width, device.height);
            if (界面判断) {
                console.log("当前不在广告界面");
            } else {
                let 界面倒计时 = FF([{ text: "时", region: [0, device.height * 0.8, device.width, device.height], text: "分", region: [0, device.height * 0.8, device.width, device.height], text: "秒", region: [0, device.height * 0.8, device.width, device.height], },], [0, device.height * 0.8, device.width, device.height]);
                if (界面倒计时.success) {
                    console.log("当前不在广告界面");
                } else {
                    console.log("关闭广告");
                    hid.mouseClick(右上X位置.x, 右上X位置.y);
                    sleep(2000);
                }
            }
        }
    } else {
        var 跳过位置 = 跳过();
        if (跳过位置) {
            var 读取计时 = 读秒();
            if (读取计时) {
                console.log("广告播放中等待关闭");
                sleep(500);
            } else {
                let 是否需要点击 = 点击广告可领取();
                if (是否需要点击) {
                    console.log("点击广告可领取奖励");
                    hid.mouseClick(是否需要点击.x - 400, 是否需要点击.y + 1000);
                    sleep(5000);
                    关闭快应用广告()
                } else {
                    console.log("跳过广告");
                    hid.keyBack();
                    hid.mouseClick(跳过位置.x, 跳过位置.y);
                    sleep(2000);
                }
            }
        }
    }
}
function 再看一个获取更多奖励() {
    var 再看一个获取更多奖励按钮 = FW("再看一个获取更多奖励", 0, device.height * 0.6, device.width, device.height * 0.8);
    if (再看一个获取更多奖励按钮) {
        console.log("再看一个获取更多奖励");
        hid.mouseClick(再看一个获取更多奖励按钮.x, 再看一个获取更多奖励按钮.y);
        广告循环次数 = 0
        sleep(5000);
        return true;
    }
}
//
function 我要直接拿奖励() {
    var 我要直接拿奖励按钮 = FW("我要直接", 0, device.height * 0.5, device.width, device.height * 0.8);
    if (我要直接拿奖励按钮) {
        var 退出按钮 = yolo.findOne("2", ["X"], [我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 500],);
        if (退出按钮) {
            console.log("关闭直接拿奖励");
            hid.mouseClick(退出按钮.x, 退出按钮.y);
            广告循环次数 = 0
            return true
        }
        var 检测时间 = FW("我要直接", 我要直接拿奖励按钮.x - 241, 我要直接拿奖励按钮.y, 我要直接拿奖励按钮.x + 400, 我要直接拿奖励按钮.y + 300);
        if (检测时间) {
            console.log("等待计时结束");
            console.log(检测时间.text.match(/\d+/g)[0] * 1000);
            sleep(检测时间.text.match(/\d+/g)[0] * 1000 + 5000)
            广告循环次数 = 0
            return null;
        } else {
            console.log("我要直接拿奖励")
            let 离开时间 = 读秒();
            hid.mouseClick(我要直接拿奖励按钮.x, 我要直接拿奖励按钮.y);
            广告循环次数 = 0
            if (离开时间) {
                sleep(5000);
                关闭快应用广告(离开时间 * 1000 + 2000);
                return true;
            } else {
                sleep(5000);
                关闭快应用广告();
                return true;
            }
        }
    } else {
        return null;
    }
}
//
function 右上角X() {
    var 右上X位置 = yolo.findOne("2", ["X"], [device.width * 0.7, 0, device.width, device.height / 10]);
    if (右上X位置) {
        return 右上X位置;
    } else {
        return false;
    }
}
//
function 读秒() {
    let 时间位置 = FW("秒", 0, 0, device.width, device.height * 0.2);
    if (时间位置) {
        if (时间位置.text.match(/\d+/g)) {
            广告循环次数 = 0
            return Number(时间位置.text.match(/\d+/g)[0]);
        }
    } else {
        let S = FW("S", 0, 0, device.width, device.height * 0.2);
        if (S) {
            if (S.text.match(/\d+/g)) {
                广告循环次数 = 0
                return Number(S.text.match(/\d+/g)[0]);
            }
        } else {
            let s = FW("s", 0, 0, device.width, device.height * 0.2);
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
function 跳过() {
    var 跳过位置 = FW("跳过", 0, 0, device.width, device.height / 10);
    if (跳过位置) {
        广告循环次数 = 0
        return 跳过位置;
    } else {
        return false;
    }
}
//
function 点击广告可领取() {
    let 点击广告可领取位置 = FW("点击广告可领取", 0, 0, device.width, device.height * 0.3);
    if (点击广告可领取位置) {
        return 点击广告可领取位置;
    }
}
//处理快应用广告
function 关闭快应用广告(自定义延迟time) {
    var 循环的条件 = true
    while (循环的条件 == true) {
        let 查找结果 = yolo.findOne("trash", ["trash"], [0, device.height * 0.7, device.width, device.height]);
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
        } else {
            console.log("尝试关闭快应用广告");
            hid.keyRecent();
            sleep(5000)
        }
    }
}
//逛街类广告
function 逛街类广告() {
    let 判断逛街类广告 = FW("再逛", 0, 0, device.width, device.height * 0.2);
    if (判断逛街类广告) {
        广告循环次数 = 0
        return 1;
    }
    let 判断逛街类广告等待 = FF(
        [
            {
                text: "去看",
                region: [0, 0, device.width, device.height * 0.2],
            },
            {
                text: "下载可",
                region: [0, 0, device.width, device.height * 0.2],
            },
            {
                text: "秒",
                region: [0, 0, device.width, device.height * 0.2],
            },
        ],
        [0, 0, device.width, device.height * 0.2]
    );
    if (判断逛街类广告等待.success) {
        广告循环次数 = 0
        return 2;
    }
}
//
function 正在逛街() {
    var 查找逛街位置;
    var 查找逛街位置标签;
    for (查找逛街位置 = 0; 查找逛街位置 < 5; 查找逛街位置++) {
        查找逛街位置标签 = FW("再逛", 0, 0, device.width, device.height * 0.2);
        if (查找逛街位置标签) {
            查找逛街位置 = 0;
            var 是否有弹窗 = yolo.findOne("2", ["X"], [0, device.height * 0.5, device.width, device.height * 0.9]);
            if (是否有弹窗) {
                console.log("关闭逛街弹窗");
                hid.mouseClick(是否有弹窗.x, 是否有弹窗.y);
                sleep(1000);
            } else {
                console.log("正在广告逛街");
                hid.mouseSwipe1(random(344, 711), 1800, random(343, 648), 466, 3, 2);
                sleep(200);
            }
        }
        if (!查找逛街位置标签) {
            hid.keyBack();
        }
    }
}
//
function 去看下载领取奖励() {
    var 去看下载领取奖励按钮循环 = true;
    var 去看下载领取奖励按钮;
    while (去看下载领取奖励按钮循环) {
        去看下载领取奖励按钮 = FF([{ text: "去看", region: [0, 0, device.width, device.height * 0.2], },
        { text: "下载可", region: [0, 0, device.width, device.height * 0.2], },
        { text: "秒", region: [0, 0, device.width, device.height * 0.2], },], [0, 0, device.width, device.height * 0.2]);
        if (去看下载领取奖励按钮.success) {
            去看下载领取奖励按钮循环 = false;
            console.log("等待自动放弃");
        }
    }
}
// //提现
// function 提现() {

// }
// //提现界面
// function 提现界面() {
//   var 提现界面结果 = 0;
//   while (提现界面结果 == 0) {
//     var 提现界面位置;
//     for (let i = 0; i < 10; i++) {
//       提现界面位置 = FF(
//         [
//           { text: "微信", region: [0, device.height * 0.35, device.width, device.height] },
//           { text: "立即提现", region: [0, device.height * 0.35, device.width, device.height] },
//         ],
//         [0, device.height * 0.35, device.width, device.height]
//       );
//       if (提现界面位置.success) {
//         提现界面结果 = 1;
//         console.log("进入到提现界面");
//         break;
//       } else {
//         点击底部首页按钮();
//         sleep(10);
//         观看视频领取奖励();
//         sleep(10);
//         退出任务界面();
//         sleep(10);
//       }
//     }
//     if (!提现界面位置.success) {
//       退出APP();
//       sleep(2000);
//       打开APP();
//     }
//   }
// }
//脚本结束
events.on("exit", function () {
    //脚本退出或者不需要识别时调用，卸载模型，释放内存
    ppOCR.exit();
});