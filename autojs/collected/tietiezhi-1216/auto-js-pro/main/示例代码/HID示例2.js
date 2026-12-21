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
var { utils, storage } = tools

/* 必须：初始化创建存储系统 */
const config = storage.get("config") || {}; // 脚本配置
const duration = config.duration || 60; // 脚本持续时长

/* 非必须：填写后可以快速上传脚本自动填写脚本配置 */
const SCRIPT_NAME = "示例代码启动DeepSeek识别yolo以及ocr"; // 脚本名称
const APP_LABEL = "DeepSeek"; // 执行的app名称
const APP_PACKAGE_NAME = "com.deepseek.chat"; // 执行的app包名

/* ********************************************** 初始化模块 ********************************************** */

let HID
let YOLO

/* ********************************************** 实际脚本代码 ********************************************** */
log(`【${SCRIPT_NAME}】开始执行`)

const main = (hid, yolo) => {
    HID = hid
    YOLO = yolo

    launchPackage(APP_PACKAGE_NAME)
    sleep(5000)
    let ocr = $ocr.create()
    let capture = captureScreen();
    let result = ocr.detect(capture);
    ocr.release();

    let yoloResult = YOLO.detect(capture, 0.3, 0.45, 640, '2')
    log(result)
    log(yoloResult)
}

module.exports = main