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
var { WangYouPro } = require("../modules/dev/wbxPro");
var { utils, storage, root } = WangYouPro.tools;
/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "富小剧【Root】"; // 脚本名称
const APP_LABEL = "富小剧【Root】"; // 执行的app名称
const APP_PACKAGE_NAME = "com.tjws.ufxj11.tsoft"; // 执行的app包名
var wangyou = new WangYouPro({
    PACKAGE_NAME: APP_PACKAGE_NAME,
    PASSWORD: installPassword || "a12345678",
})
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || wangyou.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;

const CONFIG = {
    LOGINWORD: [
        { word: "同意", isEquals: true },
        { word: "立即微信登录", isEquals: true },
        { word: "同意并继续", isEquals: true },
        { word: "允许", isEquals: true },
        { word: "我是男生", isEquals: false },

    ],
    TASKWORD: [
        "看好剧",
        "短剧",
        "立即赚钱",
        "福利",
        "我的",
        "历史",
        "收藏",
    ],
    WATCHWORD: [
        {
            word: "最高再领",
            isEquals: false
        },
        {
            word: "开心收下",
            isEquals: true
        },
        {
            word: "选集",
            isEquals: false
        },

        {
            word: "開",
            isEquals: true
        },

        {
            word: "短剧",
            isEquals: true
        },

    ]
};

//第一次运行
var firstRun = true;
const login = () => {
    wangyou.log("开始执行登录流程..."); // 日志：开始登录
    const startTime = Date.now();
    let duration = 3 * 60 * 1000; // 登录超时时间，3分钟
    while (Date.now() - startTime < duration) { // 在超时时间内循环尝试登录
        let Result = wangyou.getOcr(); // 获取当前屏幕OCR识别结果
        const loginWords = ["看好剧", "短剧", "收藏", "福利", "我的", "历史"]
        let len = loginWords.filter(word => Result.some(res => res.text.includes(word))).length
        if (len >= 3) {
            wangyou.log(`已登录`);
            wangyou.back(1000);
            return true;
        }
        // 检测登录相关按钮或提示词
        let loginResult = wangyou.detectKeywords(CONFIG.LOGINWORD, false, Result);
        for (let { word } of CONFIG.LOGINWORD) {
            let pos = loginResult[word];
            if (!pos) continue; // 没有检测到该关键词则跳过
            wangyou.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            wangyou.click(pos.x, pos.y); // 自动点击检测到的登录按钮
            sleep(1000); // 等待1秒，防止操作过快
            if (word == "允许") {
                sleep(10000);
                wangyou.back(1000);
            }
        }
        wangyou.log(`下一轮`)
    }
    wangyou.stop(`登录超时，退出脚本`);
}


// 检查退出条件
function checkExitConditions() {
    function setRuntimes() {
        let runtimes = storage.get("runtimes", {});
        runtimes[CURRENT_SCRIPT.id] = Date.now() - START_TIME;
        storage.put("runtimes", runtimes);
    }

    if (wangyou.isClose()) {
        setRuntimes()
        wangyou.log(`配置更新，退出脚本`);
        return true
    }
    if (!wangyou.isRoot && !wangyou.Hid.deviceState()) {
        setRuntimes()
        wangyou.log(`HID失效，退出脚本`);
        return true
    }
    if (Date.now() - START_TIME > DURATION_TIME) {
        setRuntimes()
        withdraw();
        wangyou.log(`脚本运行${duration}分钟，退出`);
        return true
    }
    return false
}

const withdraw = () => {
    wangyou.log(`提现`);
    root.killAllPackage();
    sleep(2000);
    wangyou.launchPackage(APP_PACKAGE_NAME);

    for (let i = 0; i < 5; i++) {
        wangyou.yoloClickOne(null, ["X"]);
        wangyou.ocrClick("我的", true);

        const pattern = /^(\d+(?:\.\d+)?)万$/;
        const Result = wangyou.getOcr();

        // 筛选出包含“万”的金额文本
        const word = Result.filter(r => pattern.test(r.text));

        if (word.length > 0) {
            const matched = word[0].text.match(pattern);
            const raw = parseFloat(matched[1]);       // 例：23.1
            const scaled = raw / 10;                  // 变成 2.31 （除以10）
            wangyou.log(`提现 ${word[0].text} → ${scaled}`);
            wangyou.ocrClick("提现", true)
            sleep(3000);
            let w = wangyou.ocrClick("全部提现", true);
            if (w) {
                utils.submitEarnings(scaled);
                break;
            }

        }
    }
};

const runAllTasks = () => {
    wangyou.clearAll(`进入${APP_LABEL} 清理后台`);
    sleep(2000)
    wangyou.launchPackage(APP_PACKAGE_NAME);
    sleep(5000);
    while (true) {
        try {
            if (checkExitConditions()) return;
            if (firstRun) {
                login();
                firstRun = false;
            }
            if (wangyou.isRoot) {
                root.installApkFile(APP_PACKAGE_NAME);
            }
            wangyou.launchPackage(APP_PACKAGE_NAME);
            let lin = wangyou.getOcr([0, 0, device.width, device.height * 0.5]);
            var p = /领\d+(?:\.\d+)?元/;
            var word = lin.filter(r => p.test(r.text));
            if (word.length > 0 && word[0].bounds) {
                wangyou.log(`找到匹配文字: ${word[0].text}`);
                wangyou.click(word[0].bounds.centerX(), word[0].bounds.centerY());
            }
            let Result = wangyou.getOcr();
            let Results = wangyou.detectKeywords(CONFIG.WATCHWORD, false, Result);
            wangyou.log(`寻找关键字`);
            for (let { word } of CONFIG.WATCHWORD) {
                let pos = Results[word];
                if (!pos) continue;
                wangyou.log(`找到${word},点击${pos.bounds.centerX()},${pos.bounds.centerX()}`);
                if (word == "选集") {
                    wangyou.click(pos.bounds.centerX() + 200, pos.bounds.centerY() - 450);
                    sleep(1000)
                    wangyou.ocrClick("開", true);
                    sleep(2000)
                } else {
                    wangyou.click(pos.bounds.centerX(), pos.bounds.centerY());
                }
            }

            if (wangyou.isRoot) {
                if (root.isInAdPage && !wangyou.ocrWord("选集", false)) {
                    wangyou.log("检测到广告界面")
                    wangyou.adHandle();
                    sleep(2000)
                }
            }
            while (wangyou.handlePopups()) {
                sleep(3000)
            }
            sleep(2000)
            wangyou.log("开始执行下一轮")
        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
};

function task() {
    let redPacket = images.findMultiColors(captureScreen(), "#ff0037", [[27, 2, "#ff0038"], [-4, 37, "#ff2532"], [27, 33, "#ff003d"], [12, 9, "#fff6af"], [-7, 13, "#ffd28f"], [9, 19, "#f88d38"], [29, 14, "#ffc47c"], [12, 16, "#ee5303"], [18, 20, "#ffae59"]], { threshold: [26] });
    if (redPacket) {
        click(redPacket.x, redPacket.y);
        utils.log("进入任务中心");
        return true; // 添加返回值
    }
    return false;
}


function main() {
    const excludeWords = ["即可获得奖励", "我要更快拿奖"];
    wangyou.AD_KEYWORDS = wangyou.AD_KEYWORDS.filter(item =>
        !excludeWords.some(ex => item.word.includes(ex))
    );


    runAllTasks();
    wangyou.clearAll(`结束脚本`)
}
const test = () => {
    let ocr = wangyou.getOcr();
    console.log(ocr);



}

module.exports = main;