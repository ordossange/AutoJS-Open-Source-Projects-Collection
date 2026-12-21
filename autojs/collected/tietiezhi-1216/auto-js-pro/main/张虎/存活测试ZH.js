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

/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码

/* 必须：脚本的全局常量 */
const CURRENT_APP = storage.get("currentScript");
const APP_PACKAGE_NAME = CURRENT_APP.packge_name; // 执行的app包名
const APP_NAME = CURRENT_APP.app_name
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_APP.id] || 0) / 1000 / 60) || 0; // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

/* ********************************************************************************************** */
let HID = new Hid()
let YOLO = new Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
    { model: "trash", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 680 }, className: ["trash"] },
])

function apprun() {
    let count = 0
    while (true) {
        let 脚本运行条件 = checkExitConditions();
        if (脚本运行条件 == "时间到") {
            utils.log("运行时间到,去提现");
            return;
        } else if (脚本运行条件 == "配置更新") {
            utils.log("更新配置,去提现");
            return;
        }
        sleep(500)
        utils.log(`----------------------第 ${++count} 轮测试----------------------`);
        // 1. 点击测试（屏幕中间）
        let x = device.width / 2, y = device.height / 2;
        root.rootTap(x, y);
        utils.log(`点击坐标: (${x}, ${y})`);
        sleep(1000);

        // 2. 滑动测试（向上滑动）
        root.swipeUp();
        utils.log("向上滑动");
        sleep(1000);

        // 3. 返回键测试
        root.rootKeyevent(4);
        utils.log("执行返回操作");
        sleep(1000);

        // 4. 回到桌面
        root.rootKeyevent(3);
        utils.log("回到主页");
        sleep(1000);

        // 5. OCR 测试
        let ocrResult = 识别全屏OCR(); // ⛳ 替换为你实际的 OCR 接口
        utils.log(`OCR识别结果数量: ${ocrResult.length}`);
        sleep(1000);
        // 6. YOLO 检测测试
        let yolos = 识别全屏yoloX(); // ⛳ 替换为你实际的 YOLO 接口
        utils.log(`YOLO检测目标数: ${yolos.length}`);
        sleep(1000);
        utils.log(`----------------------本轮结束，休眠30秒开始下一轮----------------------`);
        utils.log(` `)
        utils.log(` `)
        sleep(30000); // 每轮间隔
    }
}
///////////
function 识别全屏OCR() {
    var ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    var confidence = 0.3;
    var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var result = ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
    return result;
}
function 识别全屏yoloX() {
    return yolofindOne("2", ["X"], false, { prob: 0.3, Nms: 0.45, size: 960 });
}
//导出脚本
module.exports = apprun;