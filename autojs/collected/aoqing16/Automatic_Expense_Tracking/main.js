/**
 * 根据运行模式（单文件 / 项目 / 电脑远程 / 打包独立APK）自动解析并返回可用的项目根目录绝对路径
 * @param {string} 项目根目录文件名 - 项目根文件夹名称（例如："自动化操作记账"）
 * @return {string} 返回带结尾分隔符的项目根目录路径
 */
function 获取项目根目录(项目根目录文件名) {
    let cwd = engines.myEngine().cwd();
    let projectRoot = "";
    log("脚本获取到的cwd：" + cwd);

    // 1. 【打包独立 APK 运行】路径为应用私有数据目录 /files/project 或 /files/assets/project
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    }
    // 2. 【电脑端远程运行项目】沙箱缓存目录
    else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } 
    // 3. 【手机端直接运行】cwd 末尾已经是项目文件夹名
    else if (files.getName(cwd) === 项目根目录文件名) {
        projectRoot = cwd;
    } 
    // 4. 【在项目子文件夹中运行】例如从项目下的 utils/ 目录中运行脚本
    else if (cwd.indexOf(项目根目录文件名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目根目录文件名) + 项目根目录文件名.length);
    } 
    // 5. 【电脑端远程运行单文件】cwd 为 /storage/emulated/0/脚本，拼接项目文件夹名
    else {
        projectRoot = files.join(cwd, 项目根目录文件名);
    }

    // 统一格式：确保路径末尾带有文件夹分隔符
    return files.join(projectRoot, "/");
}
// ==================== 使用示例 ====================

// 1. 传入项目根文件夹名，获取统一的项目根路径

var 业务项目根目录 = 获取项目根目录("自动化操作记账");
log("📄 项目根目录: " + 业务项目根目录);
// 3. 动态加载模块
var 进入微信账单页模块 = require(files.join(业务项目根目录, "进入微信账单页.js"));
var 微信账单详情页模块 = require(files.join(业务项目根目录, "微信账单详情页.js"));
var 进入支付宝账单页模块 = require(files.join(业务项目根目录, "进入支付宝账单页.js"));
var 支付宝账单详情页模块 = require(files.join(业务项目根目录, "支付宝账单详情页.js"));
var 全屏动态悬浮窗模块 = require(files.join(业务项目根目录, "全屏动态悬浮窗.js"));

var 任务线程 = null;
var 采集前处于息屏 = false;
var 已恢复息屏 = false;

function 记录采集前屏幕状态(指定息屏) {
    已恢复息屏 = false;
    if (指定息屏 === true) {
        采集前处于息屏 = true;
    } else if (指定息屏 === false) {
        采集前处于息屏 = false;
    } else {
        try {
            采集前处于息屏 = !device.isScreenOn();
        } catch (e) {
            采集前处于息屏 = false;
            log("读取屏幕状态失败: " + e);
        }
    }
    log("📱 采集前屏幕状态: " + (采集前处于息屏 ? "息屏" : "亮屏"));
}

function 采集结束后恢复息屏() {
    if (!采集前处于息屏) {
        log("采集前为亮屏，结束后不息屏");
        return;
    }
    if (已恢复息屏) return;
    已恢复息屏 = true;
    log("采集前为息屏，任务结束，恢复息屏");
    try { device.cancelKeepingAwake(); } catch (ignored) { }
    sleep(500);
    try {
        if (auto.service && auto.service.performGlobalAction
            && auto.service.performGlobalAction(8)) {
            log("已通过无障碍锁屏");
            return;
        }
    } catch (e) {
        log("无障碍锁屏失败: " + e);
    }
    try {
        KeyCode(26);
        log("已发送电源键息屏");
    } catch (e2) {
        log("电源键息屏失败: " + e2);
    }
}

function 停止任务() {
    try {
        全屏动态悬浮窗模块.关闭();
    } catch (ignored) { }
    try {
        if (任务线程) {
            任务线程.interrupt();
        }
    } catch (ignored) { }
    try {
        threads.shutDownAll();
    } catch (ignored) { }
    任务线程 = null;
    try { 采集结束后恢复息屏(); } catch (ignored2) { }
}

if (typeof 全屏动态悬浮窗模块.设置停止回调 === "function") {
    全屏动态悬浮窗模块.设置停止回调(function () {
        toastLog("已停止运行");
        停止任务();
    });
} else {
    log("⚠ 悬浮窗模块缺少 设置停止回调，请同步最新的 全屏动态悬浮窗.js");
}

function 采集微信账单() {
    log("======= 开始微信账单采集 =======");
    try {
        全屏动态悬浮窗模块.设置文案("正在采集微信账单", "请勿操作");
    } catch (ignored) { }
    if (!进入微信账单页模块.main()) {
        log("❌ 进入微信账单页失败，跳过微信采集");
        return false;
    }
    微信账单详情页模块.main();
    log("======= 微信账单采集结束 =======");
    return true;
}

function 采集支付宝账单() {
    log("======= 开始支付宝账单采集 =======");
    try {
        全屏动态悬浮窗模块.设置文案("正在采集支付宝账单", "请勿操作");
    } catch (ignored) { }
    if (!进入支付宝账单页模块.main()) {
        log("❌ 进入支付宝账单页失败，跳过支付宝采集");
        return false;
    }
    支付宝账单详情页模块.main();
    log("======= 支付宝账单采集结束 =======");
    return true;
}

function main(options) {
    options = options || {};
    if (options.采集前息屏 === undefined && options.已记录屏幕状态 !== true) {
        记录采集前屏幕状态();
    }
    全屏动态悬浮窗模块.开启();
    try {
        采集微信账单();
        采集支付宝账单();
        log("======= 微信 + 支付宝采集流程结束 =======");
    } finally {
        try { 全屏动态悬浮窗模块.关闭(); } catch (ignored) { }
        采集结束后恢复息屏();
    }
}

function 在后台运行(options) {
    if (任务线程 && 任务线程.isAlive()) {
        toastLog("任务正在运行中");
        return false;
    }
    options = options || {};
    记录采集前屏幕状态(options.采集前息屏);
    任务线程 = threads.start(function () {
        try {
            main({ 已记录屏幕状态: true });
        } catch (e) {
            if (!String(e).toLowerCase().includes("interrupt")) {
                log("任务异常: " + e);
            }
        } finally {
            任务线程 = null;
        }
    });
    return true;
}

if (typeof module === "undefined") {
    main();
} else {
    module.exports = {
        获取项目根目录: 获取项目根目录,
        main: main,
        采集微信账单: 采集微信账单,
        采集支付宝账单: 采集支付宝账单,
        在后台运行: 在后台运行,
        停止任务: 停止任务,
    };
}