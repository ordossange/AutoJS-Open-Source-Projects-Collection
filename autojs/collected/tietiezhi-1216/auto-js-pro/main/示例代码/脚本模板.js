// /* ********************************************** 初始化模块 ********************************************** */
// /* 脚本管理后台配置 */
// @configuration_start
[
    {
        "label": "任务配置",
        "type": "checkbox",
        "key": "tasks",
        "default": [
            "task_1"
        ],
        "options": [
            {
                "value": "task_1",
                "label": "任务一"
            },
            {
                "value": "task_2",
                "label": "任务二"
            },
            {
                "value": "task_3",
                "label": "任务三"
            },
            {
                "value": "task_4",
                "label": "任务四"
            },
            {
                "value": "task_5",
                "label": "任务五"
            }
        ]
    },
    {
        "label": "任务二持续时长（分钟）",
        "type": "number",
        "key": "task_2_duration",
        "default": 5
    },
    {
        "label": "任务三执行次数",
        "type": "number",
        "key": "task_3_runtimes",
        "placeholder": "请输入任务三的执行次数，每日执行上限为480次",
        "default": 3
    },
    {
        "label": "低于多少金币的任务不执行",
        "type": "number",
        "key": "min_gold",
        "placeholder": "请输入低于多少金币的任务不执行！",
        "default": 1000
    }
]
// @configuration_end
/* 必须：初始化所有工具 */
var { tools } = require("../modules/dev/tietiezhi");
var { utils, storage, Hid, Yolo } = tools

/* 初始化HID以及YOLO */
const HID = new Hid()
const YOLO = new Yolo([
    { model: "2", useGPU: true, config: { prob: 0.3, nms: 0.45, size: 960 } },
])

/* 必须：初始化创建存储系统 */
const config = storage.get("config") || {}; // 脚本配置

/* 非必须：填写后可以快速上传脚本自动填写脚本配置 */
const SCRIPT_NAME = "脚本模板"; // 脚本名称
const APP_LABEL = "微信"; // 执行的app名称
const APP_PACKAGE_NAME = "com.tencent.mm"; // 执行的app包名
/* ********************************************** 实际脚本代码 ********************************************** */
log(`【${SCRIPT_NAME}】开始执行`)

const isClose = () => storage.get("reset", false)

const main = () => {
    while (!isClose()) {
        log(`如果 storage.get("reset", false) 返回 true ,那么就代表核心要求代码进行停止，请及时退出代码！`)
    }
}

module.exports = main