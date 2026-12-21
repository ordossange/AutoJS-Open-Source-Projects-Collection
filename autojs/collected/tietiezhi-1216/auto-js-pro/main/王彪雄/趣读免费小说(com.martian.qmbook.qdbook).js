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
    },
    {
        "label": "任务",
        "type": "checkbox",
        "key": "tasks",
        "default": [
            "signIn",
            "receive",
            "watchAd"

        ],
        "options": [
            { "label": "连续签到", "value": "signIn" },
            { "label": "领取", "value": "receive" },
            { "label": "看视频赚金币", "value": "watchAd" }
        ]
    }
]
// @configuration_end
var { WangYouPro } = require("../modules/dev/wbxPro");
var { utils, storage, root } = WangYouPro.tools;
/* 必须：初始化创建存储系统 */
const installPassword = storage.get("installPassword", ""); // 获取安装密码
const SCRIPT_NAME = "趣读免费小说"; // 脚本名称
const APP_LABEL = "趣读免费小说"; // 执行的app名称
const APP_PACKAGE_NAME = "com.martian.qmbook.qdbook"; // 执行的app包名
var wangyou = new WangYouPro({
    PACKAGE_NAME: APP_PACKAGE_NAME,
    PASSWORD: installPassword || "a12345678",
})
const CURRENT_SCRIPT = storage.get("currentScript");
const START_TIME = Date.now();
const config = storage.get("config", {}); // 获取@configuration_end 中的配置
const duration = ~~(config.duration - (storage.get("runtimes", {})[CURRENT_SCRIPT.id] / 1000 / 60) || wangyou.duration); // 脚本持续时长
const DURATION_TIME = 1000 * 60 * duration;
const enabledTasks = config.tasks || [];
const TASKS = [
    {
        id: "signIn",
        name: "连续签到",
        btn_word: "签到",
        enabled: true,
        cooldown: 1000 * 60 * 10,
        lastExecutedTime: 0,
    },
    {
        id: "receive",
        name: "领取",
        btn_word: "领取",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
    {
        id: "watchAd",
        name: "看视频赚金币",
        btn_word: "看视频",
        enabled: true,
        cooldown: 1000 * 60 * 5,
        lastExecutedTime: 0,
    },
];

TASKS.forEach(task => {
    task.enabled = enabledTasks.includes(task.id);
});

const CONFIG = {

    MONEY_PAGE_WORD: [
        "书城",
        "福利",
        "书架",
        "我的",
        "福利中心",
        "看小说赚金币",
        "发表优质评论",

    ],


    LOGIN_WORD: [
        { word: "始终允许", isEquals: false },
        { word: "同意并继续", isEquals: true },
        { word: "同意并登录", isEquals: true },
        { word: "同意", isEquals: true },
        { word: "知道了", isEquals: true },
        { word: "点击登录", isEquals: true },
        { word: "我的", isEquals: true },
        { word: "打开", isEquals: true },
        { word: "随便看看", isEquals: true },
        { word: "一键登录", isEquals: false },
        { word: "允许", isEquals: true },
        { word: "立即登录", isEquals: true },
        { word: "微信一键登录", isEquals: false },
    ],
};

//第一次运行
var firstRun = true;
var isClicked = true;
// 登录流程函数：自动检测并完成登录操作
const login = () => {
    wangyou.log("开始执行登录流程..."); // 日志：开始登录
    sleep(5000); // 等待5秒，确保界面加载
    const startTime = Date.now();
    let duration = 3 * 60 * 1000; // 登录超时时间，3分钟
    while (Date.now() - startTime < duration) { // 在超时时间内循环尝试登录
        let Result = wangyou.getOcr(); // 获取当前屏幕OCR识别结果
        const login_regex = /^A[A-Za-z0-9]*$/;
        let Result1 = wangyou.getOcr([0, 0, device.width, device.height * 0.1]); // 获取当前屏幕OCR识别结果
        if (
            Result.find(res => res.text.includes("在读")) ||
            (
                Result1.find(res => res.text.includes("赚金币中")) &&
                Result1.find(res => res.text.includes("菜单"))
            )
        ) {
            wangyou.back(1000);
            sleep(2000);
            wangyou.ocrClick("加入书架", true);
            wangyou.ocrClick("退出阅读", true);
            continue;
        }
        let len = Result.filter(res => login_regex.test(res.text)).length;

        if (len >= 1) {
            wangyou.log(`已登录`);
            firstRun = false; // 标记已完成首次登录
            return true;
        }

        // 检测登录相关按钮或提示词
        let loginResult = wangyou.detectKeywords(CONFIG.LOGIN_WORD, false, Result);
        for (let { word } of CONFIG.LOGIN_WORD) {
            let pos = loginResult[word];
            if (!pos) continue; // 没有检测到该关键词则跳过
            wangyou.log(`检测到登录关键词，点击：${word}，坐标：(${pos.x}, ${pos.y})`);
            wangyou.click(pos.x, pos.y); // 自动点击检测到的登录按钮
            if (pos.text !== "我的" && pos.text !== "未登录") {
                isClicked = false;
            }
            sleep(1000); // 等待1秒，防止操作过快
            if (word == "同意并登录") {
                if (wangyou.ocrClick("请先安装微信", false)) {
                    wangyou.stop(`没有微信，退出脚本`);
                }
                sleep(10000)
            }
        }
        if (isClicked) {
            wangyou.log("处理弹框")
            wangyou.handlePopups()
            sleep(2000);
        }
        isClicked = true;
    }
    wangyou.stop(`登录超时，退出脚本`);
}
function ensureInMoneyPage() {
    for (let i = 0; i < 8; i++) {
        let result = wangyou.getOcr();
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => result.some(r => r.text.includes(w))).length;
        wangyou.log(`检测到${len}个赚钱页面相关按钮`);
        wangyou.yoloClickOne(null, ["X"])
        // 检查是否已在福利页面
        if (len >= 5 && wangyou.ocrWord("福利", false, [0, 0, device.width, device.height * 0.4], result)) {
            wangyou.log("已进入赚钱页面");
            sleep(3000)
            return result;
        }
        //不在福利页面回到福利页面
        let makeMoney = wangyou.ocrWord("福利", true, [0, device.height * 0.8, device.width, device.height * 0.2], result);
        if (len >= 4 && makeMoney) {
            wangyou.click(makeMoney.bounds.centerX(), makeMoney.bounds.centerY());
            sleep(2000)
            wangyou.click(makeMoney.bounds.centerX(), makeMoney.bounds.centerY());
            continue;
        }
        // 其他情况
        wangyou.launchPackage(APP_PACKAGE_NAME);
        sleep(5000);
        wangyou.handlePopups(result);
        wangyou.back();

    }
    // 多次尝试失败后的处理
    utils.submitScreenshots(captureScreen(), APP_LABEL + "大退界面");
    wangyou.clearAll(`多次未进入任务页面，重新进入${APP_LABEL}`);
    sleep(2000);
    wangyou.launchPackage(APP_PACKAGE_NAME);
    sleep(8000);
    return false;
}

const executeTasks = (result) => {
    for (let task of TASKS) {
        if (!task.enabled || Date.now() - task.lastExecutedTime <= task.cooldown) continue;
        let button = wangyou.task_information(task.name, task.btn_word, Math.floor(device.height * 0.05), result);
        if (!button) continue;
        wangyou.log(`执行任务：${typeof task.name === "string" ? task.name : button.text}`);
        task.lastExecutedTime = Date.now();
        wangyou.click(button.x, button.y);
        // 根据任务类型执行逻辑
        switch (task.name) {
            case "领取":
                wangyou.handlePopups();
                return true
            case "连续签到":
                wangyou.ocrClick("签到", true);
                wangyou.handlePopups();
                return true
            case "看视频赚金币":
                sleep(2000);
                wangyou.adHandle();
                return true

            default:
                wangyou.log(`任务 ${task.name} 没有匹配的执行逻辑`);
                break;
        }
    }
    return false;
};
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
        while (true) {
            if (confirm("检测到HID失效,确认退出脚本", `点击取消检测HID连接状态\n点击确认退出脚本`)) {
                wangyou.log("用户取消，退出脚本");
                setRuntimes();
                return true;
            }
            wangyou.Hid = new WangYouPro.tools.Hid();
            if (wangyou.Hid.deviceState()) {
                wangyou.log("重连成功");
                return false;
            }
            wangyou.log("重连失败");
        }
    }
    if (Date.now() - START_TIME > DURATION_TIME) {
        setRuntimes()
        // withdraw();
        wangyou.log(`脚本运行${duration}分钟，退出`);
        return true
    }
    return false
}
let READ_DURATION = 10 * 60 * 1000; // 5分钟
const readBook = () => {
    let xiaoshuo = false;
    wangyou.log(`开始看小说`);
    for (let i = 0; i < 7; i++) {
        wangyou.yoloClickOne(null, ["X"])
        wangyou.log(`第 ${i + 1} 次查找`);
        let ocr = wangyou.getOcr();
        let word = wangyou.ocrWord("全部", true, null, ocr);
        let len = CONFIG.MONEY_PAGE_WORD.filter(w => ocr.some(r => r.text.includes(w))).length;
        if (len < 3) {
            wangyou.back(1000);
            sleep(1000)
            wangyou.handlePopups();


        };
        if (!word) {
            wangyou.log("不在书城,寻找书城")
            wangyou.ocrClick("书城", true, [0, device.height * 0.8, device.width, device.height * 0.2], ocr)
            wangyou.ocrClick("书城", true, [0, device.height * 0.8, device.width, device.height * 0.2], ocr)
            continue;
        }
        wangyou.log("已在书城");
        wangyou.click(word.bounds.centerX(), word.bounds.centerY() + device.height * 0.04)
        if (word) {
            xiaoshuo = true
            wangyou.log("找到小说");
            break;
        }

    }
    if (!xiaoshuo) {
        wangyou.log("未找到小说");
        return false
    }
    wangyou.ocrClick("开始阅读", true)
    wangyou.handlePopups();
    let ocr = wangyou.getOcr();
    let count = 0;
    //判断是不是在看小说
    let chapterRegex = /第[一二三四五六七八九十百千0-9]+章/;
    let word = ocr.find(res => chapterRegex.test(res.text));
    let words = ["在读", "评分", "菜单", "赚金币中"]
    let w = ocr.filter(res => words.some(word => res.text.includes(word)));
    if (word || w.length > 0) {
        clickAtRelativePosition(0.95, 0.45)
        sleep(2000);
        clickAtRelativePosition(0.95, 0.45)
        let startTime = Date.now();
        while (Date.now() - startTime < READ_DURATION) {
            if (checkExitConditions()) {
                wangyou.clearAll(`结束脚本`)
                break;
            }
            wangyou.launchPackage(APP_PACKAGE_NAME);
            sleep(2000);
            wangyou.yoloClickOne(null, ["X"]);
            sleep(random(10000, 20000));
            count++; // 每10~20秒翻一次
            if(wangyou.ocrWord("领取无广告阅读时长", true)){
                wangyou.click(device.width * 0.9, device.height / 3)
            }
            wangyou.log(`翻页${count}次`);
            if (wangyou.ocrWord("目录", true)) {
                wangyou.click(device.width * 0.9, device.height / 3)
            }
            wangyou.swipe("left", 5, 80, 0.9);
        }

        wangyou.log(`翻页结束`);
    } else {
        wangyou.log("没有找到小说结束任务");
    }
}
function clickAtRelativePosition(x1, y1) {
    const x = device.width * x1;
    const y = device.height * y1;
    wangyou.click(x + random(-30, 30), y + random(-30, 30), 10);
}

const runAllTasks = () => {
    wangyou.clearAll(`进入${APP_LABEL} 清理后台`);
    sleep(2000)
    wangyou.launchPackage(APP_PACKAGE_NAME);
    sleep(8000);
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
            let result = wangyou.getOcr();
            ensureInMoneyPage()
            wangyou.handlePopups();
            executeTasks(result)
            while (wangyou.yoloClickOne(null, ["X"])) {
                sleep(1000);
            }
            sleep(1000);
            readBook()
            wangyou.log("当前没有可执行任务，回退观看主页");
            wangyou.back(1000);
            sleep(2000);
            wangyou.ocrClick("加入书架", true);
            wangyou.ocrClick("退出阅读", true);

        } catch (error) {
            if (error.message.includes("退出脚本")) return;
            else throw error;
        }
    }
};



function main() {
    runAllTasks();
    wangyou.clearAll(`结束脚本`)
}
const test = () => {
    let Result = wangyou.getOcr(); // 获取当前屏幕OCR识别结果
    console.log(Result);

}

module.exports = main;