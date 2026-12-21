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
var { tools } = require("../modules/dev/tietiezhi");
var { utils, storage, Hid, Yolo } = tools

/* 初始化HID以及YOLO */
const HID = new Hid()
// const YOLO = new Yolo([
//     { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
// ])

/* 必须：初始化创建存储系统 */
const config = storage.get("config") || {}; // 脚本配置

/* 非必须：填写后可以快速上传脚本自动填写脚本配置 */
const SCRIPT_NAME = "示例代码启动微信识别yolo以及ocr"; // 脚本名称
const APP_LABEL = "微信"; // 执行的app名称
const APP_PACKAGE_NAME = "com.tencent.mm"; // 执行的app包名
/* ********************************************** 实际脚本代码 ********************************************** */
log(`【${SCRIPT_NAME}】开始执行`)

const main = () => {
    // launchPackage(APP_PACKAGE_NAME)
    // sleep(5000)
    // let ocr = $ocr.create()
    // let capture = $images.captureScreen();
    // let result = ocr.detect(capture);
    // ocr.release();

    // let yoloResult = YOLO.detect(capture, 0.3, 0.45, 640, '2')
    // log(result)
    // log(yoloResult)
    HID.mouseSwipe1($device.width / 2, $device.height, $device.width, $device.height * 0.8, 20, 0)
}

module.exports = main