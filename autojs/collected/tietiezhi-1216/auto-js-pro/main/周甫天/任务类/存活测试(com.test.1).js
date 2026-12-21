/* ********************************************************************************************** */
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
var { Lilboo } = require("../../modules/dev/lilboo");
var { utils, storage, root } = Lilboo.tools;

/* 必须：初始化创建存储系统 */
const SCRIPT_NAME = "存活测试"; // 脚本名称
const APP_LABEL = "存活测试"; // 执行的app名称
const APP_PACKAGE_NAME = "com.test.1"; // 执行的app包名
/* 必须：脚本的全局常量 */
var lilboo = new Lilboo({ PACKAGE_NAME: APP_PACKAGE_NAME, })
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || lilboo.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
/* ===========================================配置======================================== */

// 检查退出条件
function checkExitConditions() {
    function setRuntimes() {
        let runtimes = storage.get("runtimes", {});
        runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
        storage.put("runtimes", runtimes);
    }

    if (lilboo.isClose()) {
        setRuntimes()
        lilboo.log(`配置更新，退出脚本`);
        return true
    }

    if (!lilboo.isRoot && !lilboo.Hid.deviceState()) {
        while (true) {
            if (confirm("检测到HID失效,确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
                lilboo.log("用户取消HID连接，退出脚本");
                setRuntimes();
                return true;
            }
            lilboo.Hid = new Lilboo.tools.Hid();
            if (lilboo.Hid.deviceState()) {
                lilboo.log("HID重连成功");
                return false;
            }
            lilboo.log("重连失败");
        }
    }

    if (Date.now() - START_TIME > DURATION_TIME) {
        setRuntimes()
        lilboo.log(`脚本运行${duration}分钟，退出`);
        return true
    }
    return false
}

function runAllTasks() {
    let count = 0
    while (true) {
        if (checkExitConditions()) return
        lilboo.log(`----------------------第 ${++count} 轮测试----------------------`);

        // 1. 点击测试（屏幕中间）
        let x = random(200, 800), y = random(400, 1800);
        lilboo.click(x, y);
        lilboo.log(`点击坐标: (${x}, ${y})`);
        toast(`点击坐标: (${x}, ${y})`);
        sleep(1000);

        // 2. 滑动测试（向上滑动）
        lilboo.swipe("up")
        lilboo.log("向上滑动");
        toast("向上滑动");
        sleep(1000);

        // 3. 返回键测试
        lilboo.back();
        lilboo.log("执行返回操作");
        toast("执行返回操作");
        sleep(1000);

        // 4. 回到桌面
        lilboo.home();
        lilboo.log("回到主页");
        toast("回到主页");
        sleep(1000);

        // 5. OCR 测试
        let ocrResult = lilboo.getOcr(); // ⛳ 替换为你实际的 OCR 接口
        lilboo.log(`OCR识别结果数量: ${ocrResult.length}`);
        sleep(1000);
        // 6. YOLO 检测测试
        let yolos = lilboo.yoloFind(); // ⛳ 替换为你实际的 YOLO 接口
        lilboo.log(`YOLO检测目标数: ${yolos.length}`);
        sleep(1000);
        lilboo.log(`----------------------本轮结束，休眠30秒开始下一轮----------------------`);
        lilboo.log(` `)
        lilboo.log(` `)
        sleep(30000); // 每轮间隔
    }
}
function main() {
    runAllTasks();
}
module.exports = main;