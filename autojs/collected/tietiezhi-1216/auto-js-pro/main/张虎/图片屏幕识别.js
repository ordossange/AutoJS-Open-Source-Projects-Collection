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
    }
]
// @configuration_end
/* 必须：初始化所有工具 */
var { utils, storage, Hid, Yolo, root } = require("../modules/tools");
// let { douyin } = require("../modules/scripts/douyin")

/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码

/* 必须：脚本的全局常量 */
const CURRENT_APP = storage.get("currentScript");
const APP_PACKAGE_NAME = CURRENT_APP.package_name; // 执行的app包名
const APP_NAME = CURRENT_APP.app_name
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_APP.id] || 0) / 1000 / 60) || 0; // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ********************************************************************************************** */

const apprun = () => {
    utils.log(`【${APP_NAME}】开始执行`);
    let 需要识别的图片 = images.read("/sdcard/1.png")
    let 识别结果 = 识别全屏OCR(需要识别的图片);
    需要识别的图片.recycle();
    提现界面(识别结果);
}
/////////////////////////////////////////////////
function 识别全屏OCR(image) {
    let ppOCR;
    ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    var confidence = 0.3;
    var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var result = ppOCR.ocr(image.bitmap, confidence, range, scale);
    ppOCR.exit();
    return result;
}
//////////////////////////////////////////////
function 识别区域内文字(KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    return KKresult.filter(item => {
        return item.region[0] > XTOP && item.region[1] > YTOP && item.region[2] < XBOTTOM && item.region[3] < YBOTTOM
    })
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
////////////////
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
////////////////////////////
/////////////////////
function 提现界面(inputton, yoloinputton) {
    var 提现界面页面 = FF([{ text: "红包提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], inputton);
    var 提现界面页面1 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], inputton);
    if (提现界面页面.success) {
        utils.log("进入提现界面");
        提现计时 = random(300, 600) * 1000 + Date.now();
        let 金额识别 = FW("元", inputton, 0, device.height * 0.15, device.width, device.height * 0.5);
        if (金额识别) {
            let 具体金额 = FW(".", inputton, 0, 金额识别.y - 50, device.width, 金额识别.y + 50);
            if (具体金额) {
                if (Number(具体金额.text) < 0.15) {
                    let 提现返回按钮 = 提现界面页面.rigion.find((item) => item.text.includes("红包提现")).center;
                    utils.log("金额小于规定值,返回")
                    点击屏幕(device.width * 0.05, 提现返回按钮[1]);
                    sleep(3000);
                    return true;
                } else {
                    let 全部提现按钮 = 提现界面页面.rigion.find((item) =>
                        item.text.includes("全部提现")
                    ).center;
                    点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                    sleep(500);
                    return true;
                }
            } else {
                let 提现返回按钮 = 提现界面页面.rigion.find((item) => item.text.includes("红包提现")).center;
                utils.log("金额小于规定值,返回")
                点击屏幕(device.width * 0.05, 提现返回按钮[1]);
                sleep(3000);
                return true;
            }
        }
    } else if (提现界面页面1.success) {
        utils.log("进入提现界面");
        提现计时 = random(300, 600) * 1000 + Date.now();
        let 金额识别 = FW("元", inputton, 0, device.height * 0.2, device.width, device.height * 0.5);
        if (金额识别) {
            let 具体金额 = FW(".", inputton, 0, 金额识别.y - 50, device.width, 金额识别.y + 50);
            if (具体金额) {
                console.log(具体金额.text);
                if (Number(具体金额.text) < 0.38) {
                    let 提现返回按钮 = 提现界面页面1.rigion.find((item) => item.text.includes("金币提现")).center;
                    utils.log("金额小于规定值,返回")
                    点击屏幕(device.width * 0.05, 提现返回按钮[1]);
                    sleep(3000);
                    return true;
                } else {
                    utils.log("888888888888888")
                    let 全部提现按钮 = 提现界面页面1.rigion.find((item) =>
                        item.text.includes("全部提现")
                    ).center;
                    点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                    sleep(500);
                    return true;
                }
            } else {
                let 提现返回按钮 = 提现界面页面1.rigion.find((item) => item.text.includes("金币提现")).center;
                utils.log("金额小于规定值,返回")
                点击屏幕(device.width * 0.05, 提现返回按钮[1]);
                sleep(3000);
                return true;
            }
        }
    }
}
//导出脚本
module.exports = apprun;