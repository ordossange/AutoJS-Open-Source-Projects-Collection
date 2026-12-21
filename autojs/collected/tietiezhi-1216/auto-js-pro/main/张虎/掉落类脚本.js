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
// let { DouyinFast } = require("../modules/scripts/_index")

/* 必须：初始化创建存储系统 */
// const storage = storages.create("doudoubadingzi"); // 已经优化到tools中了，第16行的方式直接应用
// const installPassword = storage.get("installPassword") || ""; // 安装密码

/* 必须：脚本的全局常量 */
const CURRENT_APP = storage.get("currentScript");
const APP_PACKAGE_NAME = CURRENT_APP.package_name; // 执行的app包名
// const APP_PACKAGE_NAME = "com.fugui.ronghu"; // 执行的app包名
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
let 微信登录次数 = 0;
let 提现计时;
let 继续合成次数 = 0;
let 直接合成次数 = 0;
let 立即打开次数自动 = 0;
let 立即打开次数手动 = 0;
let 惊喜红包打开次数 = 0;
let 广告时间 = 0;
let ppOCR;
let HID = new Hid()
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
    ppOCR = $plugins.load("com.daowuya.ppocrv3");
    ppOCR.init(false);
    // DouyinFast({
    //     minDuration: config.minDuration,
    //     maxDuration: config.maxDuration,
    //     searchText: config.searchText
    // })
    sleep(1000)
    utils.log("清空后台保证APP流畅度");
    utils.launchPackage(APP_PACKAGE_NAME);
    startTime = Date.now();
    sleep(500);
    弹出打开权限()
    清空后台时间 = 1800 * 1000 + Date.now();
    let 游戏运行时间 = 600 * 1000 + Date.now();
    let 自动是否开启 = "未开启"
    提现计时 = random(300, 600) * 1000 + Date.now();
    while (true) {
        var 主循环次数;
        var 点击次数 = 0;
        var 游戏主机界面判断;
        if (清空后台时间 < Date.now()) {
            utils.log("清空后台保证APP流畅度");
            退出APP();
            sleep(2000);
            打开APP();
            清空后台时间 = 1800 * 1000 + Date.now();
        }
        for (主循环次数 = 0; 主循环次数 < 40; 主循环次数++) {
            let 脚本运行条件 = checkExitConditions();
            if (脚本运行条件 == "时间到") {
                utils.log("运行时间到,去提现");
                金币提现();
                退出APP();
                sleep(2000);
                ppOCR.exit();
                return;
            } else if (脚本运行条件 == "配置更新") {
                退出APP();
                sleep(2000);
                ppOCR.exit();
                return;
            }
            if (微信登录次数 > 3) {
                return;
            }
            if (root.isInApp(APP_PACKAGE_NAME)) {
                let 识别游戏界面OCR = 识别全屏OCR()
                sleep(10)
                let 识别游戏界面yolo = 识别全屏yoloX()
                游戏主机界面判断 = 游戏主界面(识别游戏界面OCR, 识别游戏界面yolo)
                if (游戏主机界面判断) {
                    微信登录次数 = 0;
                    if (继续赚钱(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (下载弹窗(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                    } else if (收下现金(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (金喜临门抽奖(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (去验证立马到账(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (抽奖提示界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (抽奖界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (直接合成(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (立即提现(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (开心收下(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (继续合成(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (知道了(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (运行中状况(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                    } else if (广告弹窗处理(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                    } else {
                        if (点击次数 > 25) {
                            utils.log("多次点击后画无变动重启APP")
                            退出APP();
                            点击次数 = 0;
                        } else if (点击次数 > 20 && 点击次数 < 25) {
                            utils.log("多次点击后画无变动常识点击上方引导");
                            点击屏幕(random(32, 117), random(343, 423));
                            sleep(random(20, 50))
                            点击屏幕(random(894, 975), random(561, 640));
                            点击次数 = 点击次数 + 1
                            sleep(100);
                        } else {
                            if (提现计时 < Date.now()) {
                                utils.log("已到提现时间")
                                // if (关闭自动掉落(识别游戏界面OCR, 识别游戏界面yolo)) {
                                //     utils.log("关闭自动掉落")
                                //     sleep(100);
                                // }
                                if (提现界面入口(识别游戏界面OCR, 识别游戏界面yolo)) {
                                    点击次数 = 点击次数 + 1
                                    sleep(100);
                                } else {
                                    utils.log("游戏执行中");
                                    点击屏幕(random(246, 760), random(2085, 2151));
                                    sleep(random(20, 50))
                                    点击屏幕(random(246, 833), random(1265, 1414));
                                    点击次数 = 点击次数 + 1
                                    sleep(100);
                                    // if (游戏运行时间 < Date.now()) {
                                    //     if (游戏主机界面判断.x > 10 && 游戏主机界面判断.y > 10) {
                                    //         utils.log("开启自动掉落")
                                    //         点击屏幕(游戏主机界面判断.x, 游戏主机界面判断.y)
                                    //         自动是否开启 == "已开启"
                                    //         点击次数 = 点击次数 + 1
                                    //         sleep(100);
                                    //     } else {
                                    //         utils.log("游戏自动执行中");
                                    //         点击屏幕(random(246, 833), random(1265, 1414));
                                    //         sleep(random(20, 50))
                                    //         点击屏幕(random(246, 760), random(2085, 2151));
                                    //         点击次数 = 点击次数 + 1
                                    //         sleep(100);
                                    //     }
                                    // } else {
                                    //     utils.log("游戏执行中");
                                    //     点击屏幕(random(246, 833), random(1265, 1414));
                                    //     sleep(random(20, 50))
                                    //     点击屏幕(random(246, 760), random(2085, 2151));
                                    //     点击次数 = 点击次数 + 1
                                    //     sleep(100);
                                    // }
                                }
                            } else {
                                utils.log("游戏执行中");
                                点击屏幕(random(246, 760), random(2085, 2151));
                                sleep(random(20, 50))
                                点击屏幕(random(246, 833), random(1265, 1414));
                                点击次数 = 点击次数 + 1
                                sleep(100);
                                // if (游戏运行时间 < Date.now()) {
                                //     if (游戏主机界面判断.x > 10 && 游戏主机界面判断.y > 10) {
                                //         utils.log("开启自动掉落")
                                //         点击屏幕(游戏主机界面判断.x, 游戏主机界面判断.y)
                                //         自动是否开启 == "已开启"
                                //         点击次数 = 点击次数 + 1
                                //         sleep(100);
                                //     } else {
                                //         utils.log("游戏自动执行中");
                                //         点击屏幕(random(246, 760), random(2085, 2151));
                                //         sleep(random(20, 50))
                                //         点击屏幕(random(246, 833), random(1265, 1414));
                                //         点击次数 = 点击次数 + 1
                                //         sleep(100);
                                //     }
                                // } else {
                                //     utils.log("游戏执行中");
                                //     点击屏幕(random(246, 760), random(2085, 2151));
                                //     sleep(random(20, 50))
                                //     点击屏幕(random(246, 833), random(1265, 1414));
                                //     点击次数 = 点击次数 + 1
                                //     sleep(100);
                                // }
                            }

                        }
                    }
                } else {
                    if ((右上角X(识别游戏界面OCR, 识别游戏界面yolo) || 跳过(识别游戏界面OCR, 识别游戏界面yolo) || 残忍离开(识别游戏界面OCR, 识别游戏界面yolo) || 判断顶部X(识别游戏界面OCR, 识别游戏界面yolo)) && 广告循环结束 == 0) {
                        sleep(100)
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                        广告时间 = 180 * 1000 + Date.now()
                        广告模块();
                    } else if (欢迎界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (微信同意界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (微信授权界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (优质用户提现(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (继续赚钱(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (开心收下(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (提现界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (收下现金(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (抽奖界面(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (开启智能掉落(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (优质用户合成(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (黄金分红(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (运行中状况(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                    } else if (黄金分红登录(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (黄金分红提现(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        微信登录次数 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (金喜临门抽奖(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                        点击次数 = 0;
                        主循环次数 = 0;
                        广告循环结束 = 0;
                        点击次数 = 0;
                        继续合成次数 = 0;
                        直接合成次数 = 0;
                        立即打开次数自动 = 0;
                        立即打开次数手动 = 0;
                        惊喜红包打开次数 = 0;
                    } else if (广告弹窗处理(识别游戏界面OCR, 识别游戏界面yolo)) {
                        sleep(10)
                    } else {
                        sleep(500)
                    }
                }
            } else {
                游戏主机界面判断 = null;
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
        if (!游戏主机界面判断) {
            utils.log("指定时间内未找到游戏主界面退出重新进入")
            继续合成次数 = 0;
            直接合成次数 = 0;
            立即打开次数自动 = 0;
            立即打开次数手动 = 0;
            惊喜红包打开次数 = 0;
            广告循环结束 = 0;
            点击次数 = 0;
            退出APP();
            sleep(1000);
            打开APP();
            sleep(500);
            弹出打开权限()
            提现计时 = random(300, 600) * 1000 + Date.now();
        }
    }
}
///////////////////////
function 游戏主界面(inputton, yoloinputton) {
    var 主界面情况1 = FF([{ text: "智能掉落", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }, { text: "开启", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    if (主界面情况1.success) {
        var 游戏主界面开启按钮 = 主界面情况1.rigion.find((item) =>
            item.text.includes("开启")
        ).center;
        return { x: 游戏主界面开启按钮[0] + random(-20, 20), y: 游戏主界面开启按钮[1] - random(10, 20) };
    } else {
        var 主界面情况2 = FF([{ text: "智能掉落", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }, { text: "关闭", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
        if (主界面情况2.success) {
            return true;
        } else {
            let 主界面情况3 = FW("暂无称号", inputton, 0, 0, device.width * 0.3, device.height * 0.4)
            if (主界面情况3) {
                return true;
            }
        }
    }
}
////////////////////////
function 关闭自动掉落(inputton, yoloinputton) {
    let 关闭掉落按钮 = FF([{ text: "智能掉落", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }, { text: "关闭", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    if (关闭掉落按钮.success) {
        let 游戏主界面开启按钮 = 关闭掉落按钮.rigion.find((item) =>
            item.text.includes("关闭")
        ).center;
        点击屏幕(游戏主界面开启按钮[0], 游戏主界面开启按钮[1])
        sleep(500)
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
    var 同意位置 = FF([{ text: "个人信息保护指引", region: [0, device.height * 0.25, device.width, device.height * 0.8] }, { text: "同意", region: [0, device.height * 0.25, device.width, device.height * 0.8] }], inputton);
    if (同意位置.success) {
        var 同意按钮位置 = FWW("同意", inputton, 0, device.height * 0.25, device.width, device.height * 0.8)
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
    let 微信授权信息界面 = FF([{ text: "不同意", region: [0, device.height * 0.2, device.width, device.height] }, { text: "用户协议", region: [0, device.height * 0.2, device.width, device.height], }, { text: "隐私", region: [0, device.height * 0.2, device.width, device.height] }], inputton);
    let 微信授权信息界面1 = FF([{ text: "微信登录", region: [0, device.height * 0.6, device.width, device.height] }, { text: "隐私", region: [0, device.height * 0.6, device.width, device.height], }, { text: "用户协议", region: [0, device.height * 0.6, device.width, device.height] }], inputton);
    if (微信授权信息界面.success) {
        let 微信同意按钮 = FWW("同意", inputton, 0, device.height * 0.5, device.width, device.height * 0.7);
        if (微信同意按钮) {
            console.log("同意");
            点击屏幕(微信同意按钮.x, 微信同意按钮.y);
            sleep(5000);
            点击屏幕(device.width / 2, device.height * 0.77);
            sleep(5000);
            return true;
            // } else {
            //     // let 同意协议按钮 = 微信授权信息界面.rigion.find((item) => item.text.includes("阅读并同意")).center;
            //     let 微信登录按钮 = FW("微信登录", inputton, 0, device.height * 0.6, device.width, device.height);
            //     console.log("同意用户协议");
            //     点击屏幕(同意协议按钮[0] - 371, 同意协议按钮[1]);
            //     sleep(1000);
            //     if (微信登录按钮) {
            //         console.log("同意使用微信登录");
            //         点击屏幕(微信登录按钮.x, 微信登录按钮.y);
            //         sleep(5000);
            //         点击屏幕(device.width / 2, device.height * 0.77);
            //         sleep(5000);
            //         return true;
            //     }
        }
    } else if (微信授权信息界面1.success) {
        // let 微信同意按钮 = 微信授权信息界面1.rigion.find((item) => item.text.includes("阅读并同意")).center;
        let 微信登录按钮 = FW("微信登录", inputton, 0, device.height * 0.6, device.width, device.height);
        // console.log("同意用户协议");
        // 点击屏幕(微信同意按钮[0] - 371, 微信同意按钮[1]);
        // sleep(1000);
        if (微信登录按钮) {
            console.log("使用微信登录");
            点击屏幕(微信登录按钮.x, 微信登录按钮.y);
            sleep(1000);
            微信登录次数 = 微信登录次数 + 1;
            // sleep(5000);
            // 点击屏幕(device.width / 2, device.height * 0.77);
            // sleep(5000);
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
/////////////////////
function 继续赚钱(inputton, yoloinputton) {
    var 继续赚钱页面 = FF([{ text: "提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "继续赚钱", region: [0, device.height * 0.5, device.width, device.height] }], inputton);
    if (继续赚钱页面.success) {
        utils.log("继续赚钱");
        var 继续赚钱按钮 = 继续赚钱页面.rigion.find((item) => item.text.includes("继续赚钱")).center;
        var 是否提现成功 = FF([{ text: "银行已打款", region: [0, device.height * 0.2, device.width, device.height * 0.82] }, { text: "短信验证通过", region: [0, device.height * 0.2, device.width, device.height * 0.82] }, { text: "提现成功", region: [0, device.height * 0.2, device.width, device.height * 0.82] }], inputton);
        var 是否提现成功1 = FF([{ text: "收款账户", region: [0, device.height * 0.2, device.width, device.height * 0.73] }, { text: "打款方式", region: [0, device.height * 0.2, device.width, device.height * 0.73] }, { text: "提现成功", region: [0, device.height * 0.2, device.width, device.height * 0.73] }], inputton);
        if (是否提现成功1.success) {
            let 提现成功位置 = 是否提现成功1.rigion.find((item) => item.text.includes("提现成功")).center;
            let 金额识别 = FW("元", inputton, 0, 提现成功位置[1] + 46, device.width, 提现成功位置[1] + 337);
            if (金额识别) {
                if (金额识别.text.match(/\d+\.\d+/)) {
                    utils.submitEarnings(Number(金额识别.text.match(/\d+\.\d+/)[0]));
                    utils.submitScreenshots(captureScreen(), "合成类游戏提现成功");
                }
            }
        } else if (是否提现成功.success) {
            let 金额识别 = FW("元", inputton, 0, device.height * 0.2, device.width, device.height * 0.5);
            if (金额识别) {
                if (金额识别.text.match(/\d+\.\d+/)) {
                    utils.submitEarnings(Number(金额识别.text.match(/\d+\.\d+/)[0]));
                    utils.submitScreenshots(captureScreen(), "合成类游戏提现成功");
                }
            }
        }
        点击屏幕(继续赚钱按钮[0] + random(-50, 50), 继续赚钱按钮[1] + random(-50, 50));
        sleep(3000);
        return true;
    }
}
/////////////////////
function 金喜临门抽奖(inputton, yoloinputton) {
    var 金喜临门抽奖页面 = FF([{ text: "惊喜福利", region: [0, 0, device.width, device.height * 0.6] }, { text: "最高抽中", region: [0, device.height * 0.1, device.width, device.height * 0.8] }], inputton);
    if (金喜临门抽奖页面.success) {
        utils.log("惊喜福利");
        var 金喜临门抽奖按钮 = 金喜临门抽奖页面.rigion.find((item) =>
            item.text.includes("惊喜福利")
        ).center;
        点击屏幕(金喜临门抽奖按钮[0] + random(-270, 270), 金喜临门抽奖按钮[1] + random(300, 800));
        sleep(3000);
        return true;
    }
}
///////////////////////
function 优质用户提现(inputton, yoloinputton) {
    var 优质用户提现页面 = FF([{ text: "优质用户提现", region: [0, 0, device.width, device.height * 0.3] }, { text: "打款金额", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    if (优质用户提现页面.success) {
        utils.log("优质用户提现");
        let 返回按钮识别结果 = 优质用户提现页面.rigion.find((item) => item.text.includes("优质用户提现")).center;;
        点击屏幕(device.width * 0.07, 返回按钮识别结果[1]);
        sleep(1000)
        return true;
    }
}
///////////////////////
function 去验证立马到账(inputton, yoloinputton) {
    var 去验证立马到账页面 = FF([{ text: "去验证立马到账", region: [0, device.height * 0.6, device.width, device.height] }, { text: "账户余额", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    if (去验证立马到账页面.success) {
        utils.log("去验证立马到账");
        var 去验证立马到账按钮 = 去验证立马到账页面.rigion.find((item) =>
            item.text.includes("去验证立马到账")
        ).center;
        点击屏幕(去验证立马到账按钮[0] + random(-100, 100), 去验证立马到账按钮[1] + random(-20, 20));
        sleep(3000);
        return true;
    }
}
///////////////////////
function 抽奖提示界面(inputton, yoloinputton) {
    var 去验证立马到账页面 = FF([{ text: "超多提现等你", region: [0, device.height * 0.6, device.width, device.height] }, { text: "次数越多", region: [0, device.height * 0.6, device.width, device.height] }], inputton);
    if (去验证立马到账页面.success) {
        utils.log("去验证立马到账");
        sleep(500);
        点击屏幕(device.width * 0.5 + random(-100, 100), device.height * 0.5 + random(-100, 100));
        sleep(500);
        return true;
    }
}
///////////////////////
function 运行中状况(inputton, yoloinputton) {
    var 下载弹窗页面 = FF([{ text: "出于安全考虑", region: [0, device.height * 0.4, device.width, device.height * 0.6] }, { text: "取消", region: [0, device.height * 0.4, device.width, device.height * 0.6] }], inputton);
    var 下载弹窗页面1 = FF([{ text: "赚到的钱", region: [0, 0, device.width, device.height * 0.5] }, { text: "提现到微信", region: [0, 0, device.width, device.height * 0.5] }], inputton);
    var 下载弹窗页面2 = FF([{ text: "完成目标", region: [0, 0, device.width, device.height * 0.5] }, { text: "去提现", region: [0, device.height * 0.5, device.width, device.height] }], inputton);
    var 下载弹窗页面3 = FF([{ text: "确认打款信息", region: [0, device.height * 0.4, device.width, device.height * 0.8] }, { text: "打款方式", region: [0, device.height * 0.4, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面4 = FF([{ text: "还可以兑换", region: [0, device.height * 0.1, device.width, device.height * 0.5] }, { text: "点击兑换", region: [0, device.height * 0.1, device.width, device.height * 0.5] }], inputton);
    var 下载弹窗页面5 = FF([{ text: "消耗", region: [0, device.height * 0.1, device.width, device.height * 0.5] }, { text: "新手福利", region: [0, device.height * 0.1, device.width, device.height * 0.5] }, { text: "财神兑换", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    var 下载弹窗页面6 = FF([{ text: "特殊福利", region: [0, device.height * 0.1, device.width, device.height * 0.5] }, { text: "开心", region: [0, device.height * 0.5, device.width, device.height] }], inputton);
    var 下载弹窗页面7 = FF([{ text: "获得的金币", region: [0, device.height * 0.1, device.width, device.height * 0.5] }, { text: "点击试试", region: [0, 0, device.width, device.height * 0.5] }], inputton);
    var 下载弹窗页面8 = FF([{ text: "发起提现", region: [0, device.height * 0.3, device.width, device.height * 0.5] }, { text: "自动", region: [0, device.height * 0.5, device.width, device.height * 0.8] }, { text: "待打款", region: [0, 0, device.width, device.height * 0.5] }, { text: "现金提现", region: [0, 0, device.width, device.height * 0.5] }], inputton);
    var 下载弹窗页面9 = FF([{ text: "温馨提示", region: [0, device.height * 0.2, device.width, device.height * 0.5] }, { text: "继续", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面10 = FF([{ text: "立即打开", region: [0, device.height * 0.2, device.width, device.height * 0.8] }, { text: "只领一点", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面11 = FF([{ text: "红包价值", region: [0, device.height * 0.2, device.width, device.height * 0.8] }, { text: "立即提现", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面12 = FF([{ text: "称号兑换", region: [0, 0, device.width, device.height * 0.3] }, { text: "当前称号", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    var 下载弹窗页面13 = FF([{ text: "新人福利", region: [0, device.height * 0.1, device.width, device.height * 0.9] }, { text: "立即打开", region: [0, device.height * 0.1, device.width, device.height * 0.9] }], inputton);
    var 下载弹窗页面14 = FF([{ text: "红包提现", region: [0, 0, device.width, device.height * 0.3] }, { text: "待打款", region: [0, 0, device.width, device.height * 0.3] }, { text: "自动", region: [0, device.height * 0.2, device.width, device.height * 0.6] }], inputton);
    var 下载弹窗页面15 = FF([{ text: "微信提现", region: [0, 0, device.width, device.height * 0.3] }, { text: "打款验证中", region: [0, device.height * 0.3, device.width, device.height * 0.6] }, { text: "第1阶段", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面16 = FF([{ text: "惊喜红包", region: [0, 0, device.width, device.height * 0.5] }, { text: "打开后获得", region: [0, 0, device.width, device.height * 0.5] }, { text: "开", region: [0, device.height * 0.4, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面17 = FF([{ text: "立即打开", region: [0, device.height * 0.2, device.width, device.height * 0.8] }, { text: "点击关闭", region: [0, device.height * 0.5, device.width, device.height * 0.8] }], inputton);
    var 下载弹窗页面18 = FF([{ text: "当前财神", region: [0, 0, device.width, device.height * 0.5] }, { text: "合成财神", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    if (下载弹窗页面.success) {
        utils.log("出现安装弹窗");
        let 下载弹窗按钮 = 下载弹窗页面.rigion.find((item) =>
            item.text.includes("金喜")
        ).center;
        点击屏幕(下载弹窗按钮[0], 下载弹窗按钮[1]);
        sleep(500);
        return true;
    } else if (下载弹窗页面1.success) {
        utils.log("提现引导");
        点击屏幕(device.width * 0.2, device.height * 0.12);
        sleep(random(20, 60))
        点击屏幕(random(275, 389), random(187, 232));
        sleep(500);
        return true;
    } else if (下载弹窗页面2.success) {
        utils.log("去提现");
        let 下载弹窗按钮 = 下载弹窗页面2.rigion.find((item) =>
            item.text.includes("去提现")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(500);
        return true;
    } else if (下载弹窗页面3.success) {
        utils.log("确认打款信息");
        let 下载弹窗按钮 = 下载弹窗页面3.rigion.find((item) =>
            item.text.includes("确认打款信息")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(500);
        return true;
    } else if (下载弹窗页面4.success) {
        utils.log("兑换引导");
        点击屏幕(device.width * 0.8, device.height * 0.18);
        sleep(random(20, 60));
        点击屏幕(random(809, 918), random(337, 424));
        sleep(500);
        return true;
    } else if (下载弹窗页面5.success) {
        utils.log("新手福利");
        let 提现按钮 = 下载弹窗页面5.rigion.find((item) => item.text.includes("新手福利")).center;
        let 返回按钮 = 下载弹窗页面5.rigion.find((item) => item.text.includes("财神兑换")).center;
        点击屏幕(提现按钮[0], 提现按钮[1] + 70)
        sleep(random(1200, 1600));
        点击屏幕(device.width * 0.07, 返回按钮[1])
        return true;
    } else if (下载弹窗页面6.success) {
        utils.log("特殊福利");
        let 下载弹窗按钮 = 下载弹窗页面6.rigion.find((item) =>
            item.text.includes("开心")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(500);
        return true;
    } else if (下载弹窗页面7.success) {
        utils.log("右侧提现引导");
        点击屏幕(device.width * 0.8, device.height * 0.18);
        sleep(random(20, 60));
        点击屏幕(random(753, 870), random(178, 234));
        sleep(1000);
        return true;
    } else if (下载弹窗页面8.success) {
        utils.log("待打款界面");
        let 下载弹窗按钮 = 下载弹窗页面8.rigion.find((item) =>
            item.text.includes("现金提现")
        ).center;
        点击屏幕(device.width * 0.07, 下载弹窗按钮[1]);
        sleep(500);
        return true;
    } else if (下载弹窗页面9.success) {
        utils.log("温馨提示");
        let 下载弹窗按钮 = 下载弹窗页面9.rigion.find((item) =>
            item.text.includes("继续")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(500);
        return true;
    } else if (下载弹窗页面10.success) {
        if (立即打开次数自动 > 2) {
            utils.log("多次自动掉落中无法打开广告.重启APP");
            广告循环结束 = 0;
            立即打开次数自动 = 0;
            退出APP()
            sleep(1000)
            return true;
        } else {
            utils.log("立即打开");
            立即打开次数自动 = 立即打开次数自动 + 1;
            let 下载弹窗按钮 = 下载弹窗页面10.rigion.find((item) =>
                item.text.includes("立即打开")
            ).center;
            点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
            sleep(3000);
            广告时间 = 180 * 1000 + Date.now()
            广告模块();
            return true;
        }
    } else if (下载弹窗页面11.success) {
        utils.log("立即提现");
        let 下载弹窗按钮 = 下载弹窗页面11.rigion.find((item) =>
            item.text.includes("立即提现")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(500);
        return true;
    } else if (下载弹窗页面12.success) {
        utils.log("称号兑换");
        let 下载弹窗按钮 = 下载弹窗页面12.rigion.find((item) =>
            item.text.includes("称号兑换")
        ).center;
        点击屏幕(device.width * 0.07, 下载弹窗按钮[1] - random(20, 30));
        sleep(500);
        return true;
    } else if (下载弹窗页面13.success) {
        utils.log("新人福利,立即打开");
        let 下载弹窗按钮 = 下载弹窗页面13.rigion.find((item) =>
            item.text.includes("立即打开")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(3000);
        广告时间 = 180 * 1000 + Date.now()
        广告模块();
        return true;
    } else if (下载弹窗页面14.success) {
        utils.log("红包提现,待打款界面");
        let 下载弹窗按钮 = 下载弹窗页面14.rigion.find((item) => item.text.includes("红包提现")).center;
        let 自动打款按钮 = 下载弹窗页面14.rigion.find((item) => item.text.includes("自动")).center;
        点击屏幕(自动打款按钮[0] + random(-60, 60), 自动打款按钮[1] + random(-20, 20));
        sleep(random(1000, 2000))
        点击屏幕(device.width * 0.07, 下载弹窗按钮[1]);
        sleep(3000);
        return true;
    } else if (下载弹窗页面15.success) {
        utils.log("打款验证中...");
        let 下载弹窗按钮 = 下载弹窗页面15.rigion.find((item) =>
            item.text.includes("微信提现")
        ).center;
        点击屏幕(device.width * 0.07, 下载弹窗按钮[1]);
        sleep(3000);
        return true;
    } else if (下载弹窗页面16.success) {
        if (惊喜红包打开次数 > 2) {
            utils.log("多次打开惊喜红包无法打开广告.重启APP");
            广告循环结束 = 0;
            惊喜红包打开次数 = 0;
            退出APP()
            sleep(1000)
            return true;
        } else {
            utils.log("惊喜红包");
            惊喜红包打开次数 = 惊喜红包打开次数 + 1;
            let 下载弹窗按钮 = 下载弹窗页面16.rigion.find((item) =>
                item.text.includes("开")
            ).center;
            点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
            sleep(3000);
            广告时间 = 180 * 1000 + Date.now()
            广告模块();
            return true;
        }
    } else if (下载弹窗页面17.success) {
        if (立即打开次数手动 > 2) {
            utils.log("多次手动掉落中无法打开广告.重启APP");
            广告循环结束 = 0;
            立即打开次数手动 = 0;
            退出APP()
            sleep(1000)
            return true;
        } else {
            utils.log("幸运红包,立即打开");
            立即打开次数手动 = 立即打开次数手动 + 1;
            let 下载弹窗按钮 = 下载弹窗页面17.rigion.find((item) =>
                item.text.includes("立即打开")
            ).center;
            点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
            sleep(3000);
            广告时间 = 180 * 1000 + Date.now()
            广告模块();
            return true;
        }
    } else if (下载弹窗页面18.success) {
        utils.log("退出合成财神界面");
        let 下载弹窗按钮 = 下载弹窗页面18.rigion.find((item) =>
            item.text.includes("合成财神")
        ).center;
        点击屏幕(device.width * 0.07, 下载弹窗按钮[1]);
        sleep(3000);
        return true;
    }
}
///////////////////////
function 抽奖界面(inputton, yoloinputton) {
    var 抽奖界面页面 = FF([{ text: "全部拿走", region: [0, device.height * 0.4, device.width, device.height * 0.9] }, { text: "击抽奖", region: [0, device.height * 0.4, device.width, device.height * 0.9] }], inputton);
    var 抽奖界面页面1 = FF([{ text: "抽奖8次", region: [0, device.height * 0.4, device.width, device.height] }, { text: "击抽奖", region: [0, device.height * 0.4, device.width, device.height * 0.9] }], inputton);
    if (抽奖界面页面.success) {
        utils.log("抽奖界面");
        let 抽奖界面按钮 = 抽奖界面页面.rigion.find((item) =>
            item.text.includes("击抽奖")
        ).center;
        点击屏幕(抽奖界面按钮[0] + random(-100, 50), 抽奖界面按钮[1] + random(-20, 20));
        sleep(10000);
        return true;
    } else if (抽奖界面页面1.success) {
        utils.log("抽奖界面");
        let 抽奖界面按钮 = 抽奖界面页面1.rigion.find((item) =>
            item.text.includes("击抽奖")
        ).center;
        点击屏幕(抽奖界面按钮[0] + random(-100, 50), 抽奖界面按钮[1] + random(-20, 20));
        sleep(10000);
        return true;
    }
}
///////////////////////
function 直接合成(inputton, yoloinputton) {
    var 直接合成按钮 = FW("直接合成", inputton, 0, device.height * 0.5, device.width, device.height);
    if (直接合成按钮) {
        if (直接合成次数 > 2) {
            utils.log("多次直接合成未发现广告,重启APP")
            广告循环结束 = 0;
            直接合成次数 = 0;
            退出APP()
            sleep(1000);
            return true;
        } else {
            utils.log("直接合成");
            var 下载弹窗按钮2 = FW("直接合成", inputton, 0, 直接合成按钮.y + 30, device.width, device.height * 0.9)
            if (下载弹窗按钮2) {
                直接合成次数 = 直接合成次数 + 1
                点击屏幕(下载弹窗按钮2.x, 下载弹窗按钮2.y);
                sleep(3000);
                广告时间 = 180 * 1000 + Date.now()
                广告模块();
                return true;
            }
        }
    }
}
///////////////////////
function 继续合成(inputton, yoloinputton) {
    var 继续合成按钮 = FW("继续合成", inputton, 0, device.height * 0.5, device.width, device.height);
    if (继续合成按钮) {
        if (继续合成次数 > 2) {
            utils.log("多次继续合成未发现广告,重启APP")
            广告循环结束 = 0;
            继续合成次数 = 0;
            退出APP()
            sleep(1000);
            return true;
        } else {
            utils.log("继续合成");
            继续合成次数 = 继续合成次数 + 1;
            点击屏幕(继续合成按钮.x, 继续合成按钮.y);
            sleep(3000);
            广告时间 = 180 * 1000 + Date.now()
            广告模块();
            return true;
        }
    }
}
///////////////////////
function 立即提现(inputton, yoloinputton) {
    var 立即提现按钮 = FW("立即提现", inputton, 0, device.height * 0.5, device.width, device.height);
    if (立即提现按钮) {
        utils.log("立即提现");
        点击屏幕(立即提现按钮.x, 立即提现按钮.y);
        sleep(500);
        return true;
    }
}
///////////////////////
function 开心收下(inputton, yoloinputton) {
    var 开心收下按钮 = FW("开心收下", inputton, 0, device.height * 0.5, device.width, device.height);
    if (开心收下按钮) {
        utils.log("开心收下");
        点击屏幕(开心收下按钮.x, 开心收下按钮.y);
        sleep(500);
        return true;
    }
}
///////////////////////
function 收下现金(inputton, yoloinputton) {
    var 收下现金页面 = FF([{ text: "获得现金", region: [0, device.height * 0.2, device.width, device.height * 0.7] }, { text: "收下现金", region: [0, device.height * 0.2, device.width, device.height * 0.7] }], inputton);
    if (收下现金页面.success) {
        utils.log("收下现金");
        var 收下现金按钮 = 收下现金页面.rigion.find((item) =>
            item.text.includes("收下现金")
        ).center;
        点击屏幕(收下现金按钮[0] + random(-20, 20), 收下现金按钮[1] + random(-20, 20));
        sleep(5000);
        return true;
    }
}
///////////////////////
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
                if (Number(具体金额.text.match(/\d+\.\d+/)[0]) < 0.15) {
                    let 提现返回按钮 = 提现界面页面.rigion.find((item) => item.text.includes("红包提现")).center;
                    utils.log("金额小于规定值,返回")
                    点击屏幕(device.width * 0.05, 提现返回按钮[1]);
                    sleep(3000);
                    return true;
                } else {
                    utils.log("提现金额为:" + 具体金额.text)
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
                if (Number(具体金额.text.match(/\d+\.\d+/)[0]) < 0.40) {
                    let 提现返回按钮 = 提现界面页面1.rigion.find((item) => item.text.includes("金币提现")).center;
                    utils.log("金额小于规定值,返回")
                    点击屏幕(device.width * 0.05, 提现返回按钮[1]);
                    sleep(3000);
                    return true;
                } else {
                    utils.log("提现金额为:" + 具体金额.text)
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
///////////////////////
function 开启智能掉落(inputton, yoloinputton) {
    var 开启智能掉落页面 = FF([{ text: "点击按钮", region: [0, device.height * 0.4, device.width, device.height * 0.9] }, { text: "开启智能掉落", region: [0, device.height * 0.4, device.width, device.height * 0.9] }], inputton);
    var 开启智能掉落页面1 = FF([{ text: "智能掉落", region: [0, device.height * 0.4, device.width, device.height * 0.9] }, { text: "解放双手", region: [0, device.height * 0.4, device.width, device.height * 0.9] }], inputton);
    if (开启智能掉落页面.success || 开启智能掉落页面1.success) {
        utils.log("开启智能掉落");
        点击屏幕(970, 2280);
        sleep(500);
        return true;
    }
}
///////////////////////
function 知道了(inputton, yoloinputton) {
    var 知道了页面 = FF([{ text: "知道了", region: [0, device.height * 0.6, device.width, device.height * 0.9] }, { text: "第三方安全", region: [0, device.height * 0.2, device.width, device.height * 0.4] }], inputton);
    if (知道了页面.success) {
        utils.log("第三方验证");
        let 知道了按钮 = 知道了页面.rigion.find((item) =>
            item.text.includes("知道了")
        ).center;
        点击屏幕(知道了按钮[0], 知道了按钮[1]);
        sleep(500);
        return true;
    }
}
///////////////////////
function 优质用户合成(inputton, yoloinputton) {
    var 优质用户合成页面 = FF([{ text: "优质用户合成", region: [0, device.height * 0.4, device.width, device.height * 0.7] }, { text: "到账越多", region: [0, device.height * 0.4, device.width, device.height * 0.7] }], inputton);
    if (优质用户合成页面.success) {
        utils.log("优质用户合成");
        let 返回按钮识别结果 = 优质用户合成页面.rigion.find((item) => item.text.includes("优质用户合成")).center;;
        点击屏幕(device.width * 0.07, 返回按钮识别结果[1]);
        sleep(1000)
        return true;
    }
}
///////////////////////
function 黄金分红(inputton, yoloinputton) {
    var 黄金分红页面 = FF([{ text: "玩游戏得", region: [0, device.height * 0.4, device.width, device.height * 0.7] }, { text: "余额足够", region: [0, device.height * 0.4, device.width, device.height * 0.7] }], inputton);
    if (黄金分红页面.success) {
        utils.log("黄金分红");
        点击屏幕(device.width * 0.07, device.height * 0.03);
        sleep(500);
        return true;
    }
}
///////////////////////
function 黄金分红登录(inputton, yoloinputton) {
    var 黄金分红登录页面 = FF([{ text: "登录", region: [0, device.height * 0.2, device.width, device.height * 0.5] }, { text: "看视频还有", region: [0, device.height * 0.2, device.width, device.height * 0.5] }], inputton);
    if (黄金分红登录页面.success) {
        utils.log("黄金分红登录提示");
        点击屏幕(device.width * 0.07, device.height * 0.03);
        sleep(500);
        return true;
    }
}
///////////////////////
function 黄金分红提现(inputton, yoloinputton) {
    var 黄金分红提现页面 = FF([{ text: "快来提现", region: [0, device.height * 0.2, device.width, device.height * 0.5] }, { text: "第一笔分红", region: [0, device.height * 0.2, device.width, device.height * 0.5] }], inputton);
    if (黄金分红提现页面.success) {
        utils.log("快来提现");
        点击屏幕(device.width / 2, 2318);
        sleep(500);
        return true;
    }
}
///////////////////////
function 广告弹窗处理(inputton, yoloinputton) {
    let 福袋领取 = FF([{ text: "打开福袋", region: [0, device.height * 0.6, device.width, device.height] }, { text: "可获得", region: [0, device.height * 0.3, device.width, device.height * 0.6] }, { text: "福袋气泡", region: [0, device.height * 0.1, device.width, device.height * 0.5] }], inputton);
    let 弹窗跳过位置 = FW("跳过", inputton, 0, device.height * 0.1, device.width, device.height * 0.6);
    let 弹窗关闭位置 = FWW("关闭", inputton, 0, device.height * 0.1, device.width, device.height * 0.6);
    if (福袋领取.success) {
        utils.log("打开福袋");
        let 下载弹窗按钮 = 福袋领取.rigion.find((item) =>
            item.text.includes("打开福袋")
        ).center;
        点击屏幕(下载弹窗按钮[0] + random(-60, 60), 下载弹窗按钮[1] + random(-20, 20));
        sleep(3000);
        广告时间 = 180 * 1000 + Date.now()
        广告模块();
        return true;
    } else if (弹窗跳过位置) {
        sleep(500);
        utils.log("关闭运行中跳过弹窗");
        点击屏幕(弹窗跳过位置.x, 弹窗跳过位置.y);
        sleep(1000);
        return true;
    } else if (弹窗关闭位置) {
        sleep(500);
        utils.log("关闭运行中弹窗");
        点击屏幕(弹窗关闭位置.x, 弹窗关闭位置.y);
        sleep(1000);
        return true;
    } else {
        var 弹窗X位置 = 过滤yolo("X", yoloinputton, 0, device.height * 0.05, device.width, device.height * 0.6)
        if (弹窗X位置) {
            let 是否误点 = FW("元", inputton, 弹窗X位置.x, 弹窗X位置.y - 101, 弹窗X位置.x + 82, 弹窗X位置.y - 52);
            if (是否误点) {
                return false;
            } else {
                utils.log("关闭运行中广告弹窗");
                sleep(500);
                点击屏幕(弹窗X位置.x, 弹窗X位置.y);
                sleep(1000);
                return true;
            }
        }
    }
}
//////////////////////////
function 金币提现() {
    while (true) {
        var 提现界面页面;
        var 提现界面页面1;
        for (let i = 0; i < 10; i++) {
            if (微信登录次数 > 3) {
                return;
            }
            if (root.isInApp(APP_PACKAGE_NAME)) {
                let 提现OCR = 识别全屏OCR()
                sleep(10)
                let 提现yolo = 识别全屏yoloX();
                提现界面页面 = FF([{ text: "红包提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], 提现OCR);
                提现界面页面1 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "全部提现", region: [0, 0, device.width, device.height * 0.5] }], 提现OCR);
                if (提现界面页面.success) {
                    utils.log("进入提现界面");
                    let 金额识别 = FW("元", 提现OCR, 0, device.height * 0.15, device.width, device.height * 0.5);
                    if (金额识别) {
                        let 具体金额 = FW(".", 提现OCR, 0, 金额识别.y - 50, device.width, 金额识别.y + 50);
                        if (具体金额) {
                            if (Number(具体金额.text.match(/\d+\.\d+/)[0]) < 0.15) {
                                utils.log("金额小于规定值,返回")
                                点击屏幕(device.width * 0.05, device.height * 0.03);
                                sleep(1000);
                                return;
                            } else {
                                let 全部提现按钮 = 提现界面页面.rigion.find((item) =>
                                    item.text.includes("全部提现")
                                ).center;
                                点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                                sleep(500);
                                查看提现结果();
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
                    let 金额识别 = FW("元", 提现OCR, 0, device.height * 0.21, device.width, device.height * 0.5);
                    if (金额识别) {
                        let 具体金额 = FW(".", 提现OCR, 0, 金额识别.y - 50, device.width, 金额识别.y + 50);
                        if (具体金额) {
                            if (Number(具体金额.text.match(/\d+\.\d+/)[0]) < 0.38) {
                                utils.log("金额小于规定值,返回")
                                点击屏幕(device.width * 0.05, device.height * 0.03);
                                sleep(1000);
                                return;
                            } else {
                                let 全部提现按钮 = 提现界面页面1.rigion.find((item) =>
                                    item.text.includes("全部提现")
                                ).center;
                                点击屏幕(全部提现按钮[0] + random(-100, 100), 全部提现按钮[1] + random(-30, 30));
                                sleep(500);
                                查看提现结果();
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
                } else {
                    if ((右上角X(提现OCR, 提现yolo) || 跳过(提现OCR, 提现yolo) || 残忍离开(提现OCR, 提现yolo) || 判断顶部X(提现OCR, 提现yolo)) && 广告循环结束 == 0) {
                        sleep(100);
                        广告时间 = 180 * 1000 + Date.now()
                        广告模块();
                    } else if (欢迎界面(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (微信同意界面(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (抽奖界面(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (提现界面入口(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else if (广告弹窗处理(提现OCR, 提现yolo)) {
                        sleep(10);
                    } else {
                        sleep(500);
                    }
                }
            } else {
                提现界面页面 = "NULL"
                提现界面页面1 = "NULL"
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
        if (!提现界面页面.success && !提现界面页面1.success) {
            继续合成次数 = 0;
            直接合成次数 = 0;
            立即打开次数自动 = 0;
            立即打开次数手动 = 0;
            惊喜红包打开次数 = 0;
            utils.log("指定时间内未找到提现界面")
            退出APP();
            sleep(1000);
            打开APP();
            sleep(500);
            弹出打开权限()
        }
    }
}
////////////////////
function 查看提现结果() {
    for (let i = 0; i < 15; i++) {
        if (微信登录次数 > 3) {
            return;
        }
        if (root.isInApp(APP_PACKAGE_NAME)) {
            let 继续赚钱页面OCR = 识别全屏OCR()
            sleep(10)
            let 继续赚钱页面yolo = 识别全屏yoloX();
            var 继续赚钱页面 = FF([{ text: "提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "继续赚钱", region: [0, device.height * 0.5, device.width, device.height] }], 继续赚钱页面OCR);
            if (继续赚钱页面.success) {
                var 是否提现成功 = FF([{ text: "提现", region: [0, 0, device.width, device.height * 0.5] }, { text: "继续赚钱", region: [0, device.height * 0.5, device.width, device.height] }, { text: "提现成功", region: [0, device.height * 0.2, device.width, device.height] }], 继续赚钱页面OCR);
                if (是否提现成功.success) {
                    let 金额识别 = FW("元", 继续赚钱页面OCR, 0, device.height * 0.2, device.width, device.height * 0.5);
                    if (金额识别) {
                        if (金额识别.text.match(/\d+\.\d+/)) {
                            utils.submitEarnings(Number(金额识别.text.match(/\d+\.\d+/)[0]));
                            utils.submitScreenshots(captureScreen(), "合成类游戏提现成功");
                        }
                    }
                }
                utils.log("继续赚钱");
                var 继续赚钱按钮 = 继续赚钱页面.rigion.find((item) =>
                    item.text.includes("继续赚钱")
                ).center;
                点击屏幕(继续赚钱按钮[0] + random(-50, 50), 继续赚钱按钮[1] + random(-50, 50));
                sleep(3000);
                return true;
            } else {
                if ((右上角X(继续赚钱页面OCR, 继续赚钱页面yolo) || 跳过(继续赚钱页面OCR, 继续赚钱页面yolo) || 残忍离开(继续赚钱页面OCR, 继续赚钱页面yolo) || 判断顶部X(继续赚钱页面OCR, 继续赚钱页面yolo)) && 广告循环结束 == 0) {
                    sleep(100);
                    广告时间 = 180 * 1000 + Date.now()
                    广告模块();
                } else if (广告弹窗处理(继续赚钱页面OCR, 继续赚钱页面yolo)) {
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
    var 黄金分红登录页面 = FF([{ text: "打款", region: [0, 0, device.width, device.height * 0.2] }, { text: "可领取", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    var 黄金分红登录页面1 = FF([{ text: "打款", region: [0, 0, device.width, device.height * 0.3] }, { text: "提现", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    var 黄金分红登录页面2 = FF([{ text: "打款", region: [0, 0, device.width, device.height * 0.3] }, { text: "红包兑换", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    if (黄金分红登录页面.success) {
        utils.log("点击可提现");
        var 点击可提现按钮 = 黄金分红登录页面.rigion.find((item) =>
            item.text.includes("可领取")
        ).center;
        点击屏幕(点击可提现按钮[0] + random(-20, 20), 点击可提现按钮[1] + random(0, 10))
        sleep(5000);
        return true;
    } else if (黄金分红登录页面1.success) {
        utils.log("点击可提现");
        var 点击可提现按钮 = 黄金分红登录页面1.rigion.find((item) => item.text.includes("提现")).center;
        点击屏幕(点击可提现按钮[0] + random(-20, 20), 点击可提现按钮[1] + random(0, 10))
        sleep(5000);
        return true;
    } else if (黄金分红登录页面2.success) {
        utils.log("点击可提现");
        var 点击可提现按钮 = 黄金分红登录页面2.rigion.find((item) =>
            item.text.includes("红包兑换")
        ).center;
        点击屏幕(点击可提现按钮[0] + random(-20, 20), 点击可提现按钮[1] + random(0, 10))
        sleep(5000);
        return true;
    }
}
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
    // if (root状态 == "已root") {
    //     root.killPackage(APP_PACKAGE_NAME);
    // } else {

    // }
}
/////////////////////
function 判断是否广告页面(inputton, yoloinputton) {
    var 黄金分红登录页面 = FF([{ text: "打款", region: [0, 0, device.width, device.height * 0.2] }, { text: "可领取", region: [0, 0, device.width, device.height * 0.2] }], inputton);
    var 黄金分红登录页面1 = FF([{ text: "打款", region: [0, 0, device.width, device.height * 0.3] }, { text: "提现", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    var 黄金分红登录页面2 = FF([{ text: "打款", region: [0, 0, device.width, device.height * 0.3] }, { text: "红包兑换", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    var 黄金分红登录页面3 = FF([{ text: "提现", region: [device.width * 0.5, device.height * 0.8, device.width, device.height] }, { text: "开启", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    var 黄金分红登录页面4 = FF([{ text: "预计用时", region: [0, device.height * 0.8, device.width, device.height] }, { text: "开启", region: [device.width * 0.6, device.height * 0.8, device.width, device.height] }], inputton);
    var 黄金分红登录页面5 = FF([{ text: "红包提现", region: [0, 0, device.width, device.height * 0.3] }, { text: "提现记录", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    var 黄金分红登录页面6 = FF([{ text: "金币提现", region: [0, 0, device.width, device.height * 0.3] }, { text: "提现记录", region: [0, 0, device.width, device.height * 0.3] }], inputton);
    if (黄金分红登录页面.success || 黄金分红登录页面1.success || 黄金分红登录页面2.success || 黄金分红登录页面3.success || 黄金分红登录页面4.success || 黄金分红登录页面5.success || 黄金分红登录页面6.success) {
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
                var 判断是否在主界面 = 游戏主界面(广告模块识别结果, 广告模块yoloX识别结果);
                var 判断是否在任务界面 = 提现界面(广告模块识别结果, 广告模块yoloX识别结果);
                var 判断是否在任务界面倒计时 = 开心收下(广告模块识别结果, 广告模块yoloX识别结果);
                var 判断是否在广告界面 = 判断是否广告页面(广告模块识别结果, 广告模块yoloX识别结果)
                //判断是否还处在广告内,根据当前app修改
                if (判断是否在主界面 || 判断是否在任务界面 || 判断是否在任务界面倒计时 || 判断是否在广告界面) {
                    utils.log("广告模块调用结束")
                    广告时间 = 0;
                    return;
                } else {
                    微信登录次数 = 0;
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
    utils.log("广告模块循环结束");
    点击返回键();
    广告循环结束 = 1;
}
//广告子功能
///////////////////////
function 判断边缘X(inputton, yoloinputton) {
    if (yoloinputton) {
        var 左上X位置 = 过滤yolo("X", yoloinputton, 0, 0, device.width * 0.3, device.height * 0.1)
        let 左下X位置 = 过滤yolo("X", yoloinputton, 0, device.height * 0.3, device.width * 0.07, device.height * 0.8)
        let 右下X位置 = 过滤yolo("X", yoloinputton, device.width * 0.91, device.height * 0.3, device.width, device.height * 0.8)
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
////////////////////////////
function 判断顶部X(inputton, yoloinputton) {
    if (yoloinputton) {
        var 左上X位置 = 过滤yolo("X", yoloinputton, 0, 0, device.width * 0.3, device.height * 0.1)
        if (左上X位置) {
            utils.log("关闭顶部左侧的X");
            点击屏幕(左上X位置.x + random(-10, 10), 左上X位置.y + random(-10, 10))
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
                    if (广告时间 < Date.now()) {
                        utils.log("广告超时强制跳过");
                        点击屏幕(跳过位置.region - 20 + random(-10, 10), 跳过位置.y + random(-10, 10));
                        sleep(2000);
                    } else {
                        utils.log("广告播放中等待关闭");
                        sleep(500);
                    }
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
                    if (广告时间 < Date.now()) {
                        utils.log("广告超时强制跳过");
                        点击屏幕(跳过位置.region - 20 + random(-10, 10), 跳过位置.y + random(-10, 10));
                        sleep(2000);
                    } else {
                        utils.log("广告播放中继续等待");
                        sleep(500);
                    }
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
                    if (广告时间 < Date.now()) {
                        utils.log("关闭超时强制关闭");
                        点击屏幕(右上X位置.x, 右上X位置.y);
                        sleep(2000);
                    } else {
                        utils.log("广告播放中等待关闭");
                        sleep(500);
                    }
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
                    utils.log("多次点击选择残忍离开");
                    广告循环次数 = 0
                    点击屏幕(残忍离开位置.x + random(-10, 10), 残忍离开位置.y + random(-10, 10));
                    sleep(3000);
                    return true;
                } else {
                    utils.log("继续观看");
                    点击屏幕(继续观看按钮位置.x + random(-10, 10), 继续观看按钮位置.y + random(-10, 10));
                    sleep(1000);
                    return true;
                }
            } else {
                utils.log("继续观看");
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
//功能函数////////////////////////////////////////////////////////////////////////////////////////////////////////////////////////
/**
 * 在屏幕上查找第一个指定标签
 * @param {string} yoloName - 使用的模型名称
 * @param {string[]} labels - 要查找的标签数组
 * @param {number[]} [region] - 识别区域[x,y,width,height],默认全屏
 * @param {Object} [config] - 其他配置参数
 * @returns {{x:number,y:number}|null} 找到的第一个标签位置,未找到返回null
 */
function yolofindOne(yoloName, config) {
    config = config || {}
    var bbox = YOLO.detect(captureScreen(), config.prob || 0.3, config.Nms || 0.45, config.size || 680, yoloName || '2')
    return bbox;
}
///////////
function 识别全屏OCR() {
    var confidence = 0.3;
    var range = [];// 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
    var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
    var result = ppOCR.ocr(captureScreen().bitmap, confidence, range, scale);
    return result;
}
function 识别全屏yoloX() {
    return yolofindOne("2", { prob: 0.3, Nms: 0.45, size: 960 });
}
function 全屏识别指定yoloTrash() {
    return yolofindOne("trash", { prob: 0.9, Nms: 0.45, size: 680 });
}
function 过滤yolo(Word, yoloresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    if (yoloresult) {
        var filterBbox = yoloresult.filter((e) => {
            var x = e.x1 + (e.x2 - e.x1) / 2;
            var y = e.y1 + (e.y2 - e.y1) / 2;
            return (
                e.label.includes([Word]) &&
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
        success, rigion: rigion.filter((item) => searchs.find((target) => item.text.includes(target.text) && item.center[0] >= target.region[0] && item.center[0] <= target.region[2] && item.center[1] >= target.region[1] && item.center[1] <= target.region[3]))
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
////////////////////////////
function 识别区域内文字(KKresult, XTOP, YTOP, XBOTTOM, YBOTTOM) {
    return KKresult.filter(item => {
        return item.region[0] > XTOP && item.region[1] > YTOP && item.region[2] < XBOTTOM && item.region[3] < YBOTTOM
    })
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
//点击屏幕
function 点击屏幕(x坐标, y坐标) {
    if (root状态 == "已root") {
        root.rootLongPress(x坐标, y坐标, random(5, 10))
    } else {
        HID.mouseClick(x坐标, y坐标);
    }
    // HID.mouseClick(x坐标, y坐标);
}
//滑动屏幕
function 滑动屏幕(x1, y1, x2, y2) {
    if (root状态 == "已root") {
        root.rootSwipe(x1, y1, x2, y2, random(200, 500));
    } else {
        HID.mouseSwipe1(x1, y1, x2, y2, 3, 2);
    }
    // HID.mouseSwipe1(x1, y1, x2, y2, 3, 2);
}
//点击home键
function 点击home键() {
    if (root状态 == "已root") {
        root.rootKeyevent(3)
    } else {
        HID.keyHome();
    }
    // HID.keyHome();
}
//点击返回键
function 点击返回键() {
    if (root状态 == "已root") {
        root.rootKeyevent(4)
    } else {
        HID.keyBack();
    }
    // HID.keyBack();
}
//点击菜单键
function 点击菜单键() {
    if (root状态 == "已root") {
        root.rootKeyevent(82)
    } else {
        HID.keyRecent();
    }
    // HID.keyRecent();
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
//导出脚本
module.exports = apprun;