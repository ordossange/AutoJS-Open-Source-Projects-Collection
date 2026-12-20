/**
 * 进入支付宝账单页
 * 拉起主页 → 点「我的」→ 点「账单」（可点击父节点坐标 + 随机点击）
 */

function 进入支付宝账单页_解析根目录() {
    var 项目名 = "自动化操作记账";
    var cwd = engines.myEngine().cwd();
    var projectRoot = "";
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目名) + 项目名.length);
    } else {
        projectRoot = files.join(cwd, 项目名);
    }
    return files.join(projectRoot, "/");
}

var 进入支付宝账单页根目录 = 进入支付宝账单页_解析根目录();
var 前台包名模块 = require(files.join(进入支付宝账单页根目录, "获取前台包名.js"));
var 支付宝随机化 = require(files.join(进入支付宝账单页根目录, "随机化.js"));

var 支付宝包名 = "com.eg.android.AlipayGphone";
var 支付宝主页类名 = "com.eg.android.AlipayGphone.AlipayLogin";

function 当前是否支付宝() {
    var pkg = 前台包名模块.获取前台包名();
    log("📦 前台包名: " + pkg);
    return pkg === 支付宝包名;
}

function 拉起支付宝主页() {
    try {
        app.startActivity({
            packageName: 支付宝包名,
            className: 支付宝主页类名,
            flags: [
                "activity_new_task",
                "activity_clear_task"
            ]
        });
    } catch (e) {
        log("startActivity 失败，改用 launchPackage: " + e);
        app.launchPackage(支付宝包名);
    }
}

function 启动支付宝主页() {
    拉起支付宝主页();
    sleep(2000);

    if (当前是否支付宝()) {
        log("✅ 前台已是支付宝");
        return true;
    }

    log("⚠️ 前台不是支付宝，重试拉起主页...");
    拉起支付宝主页();
    sleep(2000);

    if (当前是否支付宝()) {
        log("✅ 重试后已进入支付宝主页");
        return true;
    }
    log("❌ 重试后前台仍不是支付宝，进入支付宝主页失败");
    return false;
}

function 查找可点击父节点(node, maxDepth) {
    var depth = maxDepth || 6;
    var cur = node;
    while (cur && depth-- > 0) {
        try {
            if (cur.clickable()) return cur;
        } catch (ignored) { }
        try {
            cur = cur.parent();
        } catch (e) {
            return null;
        }
    }
    return null;
}

function 随机点击节点(node, tag) {
    var target = 查找可点击父节点(node) || node;
    var b = target.bounds();
    log((tag || "目标") + " 可点击区域 (" + b.left + "," + b.top + ") - (" + b.right + "," + b.bottom + ")");
    return 支付宝随机化.随机坐标点击(b);
}

function 点击_我的_(timeout) {
    var maxWait = timeout || 10000;
    log("正在等待【我的】出现，最长 " + (maxWait / 1000) + " 秒...");

    var childNode = text("我的")
        .id("com.alipay.android.tablauncher:id/tab_description")
        .packageName(支付宝包名)
        .visibleToUser(true)
        .findOne(maxWait)
        || text("我的").packageName(支付宝包名).visibleToUser(true).findOne(2000)
        || desc("我的").packageName(支付宝包名).visibleToUser(true).findOne(2000);

    if (!childNode) {
        log("❌ 未找到【我的】");
        return false;
    }

    log("✅ 已找到【我的】，获取可点击父节点坐标并随机点击");
    return 随机点击节点(childNode, "我的");
}

function 点击_账单_(timeout) {
    var maxWait = timeout || 10000;
    log("正在等待【账单】出现，最长 " + (maxWait / 1000) + " 秒...");

    var childNode = text("账单")
        .packageName(支付宝包名)
        .className("android.widget.TextView")
        .visibleToUser(true)
        .findOne(maxWait)
        || text("账单").packageName(支付宝包名).visibleToUser(true).findOne(2000)
        || desc("账单").packageName(支付宝包名).visibleToUser(true).findOne(2000);

    if (!childNode) {
        log("❌ 未找到【账单】");
        return false;
    }

    log("✅ 已找到【账单】，获取可点击父节点坐标并随机点击");
    return 随机点击节点(childNode, "账单");
}

function main() {
    if (!启动支付宝主页()) {
        log("❌ 未能进入支付宝，终止进入账单页");
        return false;
    }

    if (!点击_我的_()) {
        log("❌ 点击【我的】失败");
        return false;
    }

    if (!点击_账单_()) {
        log("❌ 点击【账单】失败");
        return false;
    }

    log("✅ 已进入支付宝账单入口");
    return true;
}

if (typeof module === "undefined") {
    main();
} else {
    module.exports = {
        启动支付宝主页: 启动支付宝主页,
        拉起支付宝主页: 拉起支付宝主页,
        点击_我的_: 点击_我的_,
        点击_账单_: 点击_账单_,
        main: main
    };
}
