/**
 * 进入微信账单页
 * UI 点击统一走随机化.随机坐标点击
 */

function 进入账单页_解析根目录() {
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

var 进入账单页根目录 = 进入账单页_解析根目录();
var 进入账单页随机化 = require(files.join(进入账单页根目录, "随机化.js"));
var 进入账单页随机事件 = require(files.join(进入账单页根目录, "进入微信账单页的随机事件.js"));
var 前台包名模块 = require(files.join(进入账单页根目录, "获取前台包名.js"));
var 解锁模块 = require(files.join(进入账单页根目录, "唤醒并解锁手机.js"));

var 微信包名 = "com.tencent.mm";

function 当前是否微信() {
    var pkg = 前台包名模块.获取前台包名();
    log("📦 前台包名: " + pkg);
    return pkg === 微信包名;
}

function 按概率触发(probability) {
    return Math.random() < probability;
}

/**
 * 启动微信主页后的随机事件分流：
 * 20% 事件1，20% 事件2，10% 先1后2，15% 事件5，其余不触发
 */
function 启动后随机事件分流() {
    var roll = Math.random();
    if (roll < 0.2) {
        log("🎲 启动后触发随机事件1 (20%)");
        进入账单页随机事件.随机事件1();
    } else if (roll < 0.4) {
        log("🎲 启动后触发随机事件2 (20%)");
        进入账单页随机事件.随机事件2();
    } else if (roll < 0.5) {
        log("🎲 启动后触发随机事件1+2 (10%)");
        进入账单页随机事件.随机事件1();
        进入账单页随机事件.随机事件2();
    } else if (roll < 0.65) {
        log("🎲 启动后触发随机事件5 (15%)");
        进入账单页随机事件.随机事件5();
    } else {
        log("🎲 启动后未触发随机事件 (35%)");
    }
}

function 拉起微信主页() {
    app.startActivity({
        packageName: 微信包名,
        className: "com.tencent.mm.ui.LauncherUI",
        flags: [
            "activity_new_task",
            "activity_clear_task"
        ]
    });
}

function 启动微信主页() {
    拉起微信主页();
    sleep(2000);

    if (当前是否微信()) {
        log("✅ 前台已是微信");
        return true;
    }

    log("⚠️ 前台不是微信，尝试唤醒并解锁...");
    解锁模块.唤醒并解锁();

    log("🔓 解锁结束，再次启动微信主页...");
    拉起微信主页();
    sleep(2000);

    if (当前是否微信()) {
        log("✅ 再次启动后已进入微信主页");
        return true;
    }
    log("❌ 再次启动后前台仍不是微信，进入微信主页失败");
    return false;
}

function 点击_我_() {
    let textNode = text("我").packageName("com.tencent.mm").visibleToUser(true).findOne(10000)
        || desc("我").packageName("com.tencent.mm").visibleToUser(true).findOne(10000);

    if (textNode) {
        let clickableParent = textNode.compass('k3');
        let target = (clickableParent && clickableParent.clickable()) ? clickableParent : textNode;
        log("找到 '我' 节点，执行随机坐标点击...");
        进入账单页随机化.随机坐标点击(target.bounds());
    } else {
        log("未找到 '我' 文本节点");
    }
}

function 点击_服务_() {
    let childNode = id("title")
        .className("android.widget.TextView")
        .text("服务")
        .findOne(10000);

    if (!childNode) {
        log("超时未等到【服务】UI");
        return false;
    }

    let clickableParent = childNode;
    let depth = 6;
    while (clickableParent && depth-- > 0) {
        if (clickableParent.clickable()) break;
        clickableParent = clickableParent.parent();
    }
    let target = (clickableParent && clickableParent.clickable()) ? clickableParent : childNode;
    let b = target.bounds();
    log("找到【服务】可点击父节点 (" + b.left + "," + b.top + ") - (" + b.right + "," + b.bottom + ")，执行随机点击");
    return 进入账单页随机化.随机坐标点击(b);
}

function 点击_钱包_() {
    let target = descStartsWith("钱包").packageName("com.tencent.mm").visibleToUser(true).findOne(10000)
        || descContains("钱包").packageName("com.tencent.mm").visibleToUser(true).findOne(10000)
        || textContains("钱包").packageName("com.tencent.mm").visibleToUser(true).findOne(10000);

    if (target) {
        log("找到钱包节点，当前描述为: " + (target.desc() || target.text()));
        let clickTarget = target;
        if (!target.clickable() && target.parent() && target.parent().clickable()) {
            clickTarget = target.parent();
        }
        log("执行随机坐标点击钱包节点...");
        进入账单页随机化.随机坐标点击(clickTarget.bounds());
    } else {
        log("超时未找到包含“钱包”的 UI 节点");
    }
}

function 点击_账单_() {
    let target = text("账单")
        .packageName("com.tencent.mm")
        .visibleToUser(true)
        .findOne(10000);

    if (target) {
        log("找到 '账单' 节点，执行随机坐标点击...");
        进入账单页随机化.随机坐标点击(target.bounds());
    } else {
        log("超时未等到 '账单' 节点出现");
    }
}

/**
 * 等待“支出”UI出现
 * @param {number} [timeout=10000] 最大等待时间，单位毫秒（默认 10 秒）
 * @returns {boolean} 控件在规定时间内出现返回 true，超时返回 false
 */
function 等待账单详情出现(timeout) {
    let maxWait = timeout || 10000;
    log(`正在等待【支出】控件出现，最长等待 ${maxWait / 1000} 秒...`);

    let target = text("支出")
        .packageName("com.tencent.mm")
        .className("android.widget.TextView")
        .findOne(maxWait);

    if (target) {
        log("✅ 成功匹配到【支出】控件！");
        return true;
    } else {
        log("❌ 等待超时，未能匹配到【支出】控件");
        return false;
    }
}

function main() {
    if (!启动微信主页()) {
        log("❌ 未能进入微信，终止进入账单页");
        return false;
    }
    sleep(1000, 2500);

    启动后随机事件分流();

    if (按概率触发(0.3)) {
        log("🎲 30% 命中：用随机事件3替代点击_我_");
        进入账单页随机事件.随机事件3_替代点击_我_();
    } else {
        点击_我_();
    }
    sleep(500, 1500);

    点击_服务_();
    sleep(200, 1100);

    点击_钱包_();
    if (按概率触发(0.1)) {
        log("🎲 10% 命中：点击钱包后触发随机事件4_服务页面内");
        进入账单页随机事件.随机事件4_服务页面内();
    }
    sleep(700, 1300);

    点击_账单_();
    if (等待账单详情出现(10000)) {
        log("✅ 成功进入账单详情页！");
        return true;
    } else {
        log("❌ 等待超时，未检测到账单详情页出现");
        return false;
    }
}

if (typeof module === "undefined") {
    // main();
    // 启动微信主页();
    点击_服务_();
} else {
    module.exports = {
        点击_账单_: 点击_账单_,
        点击_钱包_: 点击_钱包_,
        点击_服务_: 点击_服务_,
        点击_我_: 点击_我_,
        启动微信主页: 启动微信主页,
        main: main
    };
}
