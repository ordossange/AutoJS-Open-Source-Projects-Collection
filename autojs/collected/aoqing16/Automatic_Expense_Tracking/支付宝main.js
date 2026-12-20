/**
 * 支付宝账单任务编排
 * 进入支付宝账单页 → 采集账单详情
 */

function 获取项目根目录(项目根目录文件名) {
    let cwd = engines.myEngine().cwd();
    let projectRoot = "";
    log("脚本获取到的cwd：" + cwd);

    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目根目录文件名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目根目录文件名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目根目录文件名) + 项目根目录文件名.length);
    } else {
        projectRoot = files.join(cwd, 项目根目录文件名);
    }
    return files.join(projectRoot, "/");
}

var 业务项目根目录 = 获取项目根目录("自动化操作记账");
log("📄 项目根目录: " + 业务项目根目录);

var 进入支付宝账单页模块 = require(files.join(业务项目根目录, "进入支付宝账单页.js"));
var 支付宝账单详情页模块 = require(files.join(业务项目根目录, "支付宝账单详情页.js"));
var 全屏动态悬浮窗模块 = require(files.join(业务项目根目录, "全屏动态悬浮窗.js"));

var 任务线程 = null;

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
}

if (typeof 全屏动态悬浮窗模块.设置停止回调 === "function") {
    全屏动态悬浮窗模块.设置停止回调(function () {
        toastLog("已停止运行");
        停止任务();
    });
}

function main() {
    全屏动态悬浮窗模块.开启();
    try {
        if (!进入支付宝账单页模块.main()) {
            log("❌ 进入支付宝账单页失败，终止采集");
            return false;
        }
        return 支付宝账单详情页模块.main();
    } finally {
        全屏动态悬浮窗模块.关闭();
    }
}

function 在后台运行() {
    if (任务线程 && 任务线程.isAlive()) {
        toastLog("任务正在运行中");
        return false;
    }
    任务线程 = threads.start(function () {
        try {
            main();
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
        在后台运行: 在后台运行,
        停止任务: 停止任务,
    };
}
