auto.waitFor();

/**
 * 唤醒并解锁手机（数字密码 / 混合密码）
 * 密码从 解锁配置.enc.json 解密读取。
 * 输完密码后若仍锁屏，尝试点击本地保存的确认键坐标。
 */

function 解锁_解析根目录() {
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

var 解锁根目录 = 解锁_解析根目录();
var 解锁配置存储 = require(files.join(解锁根目录, "解锁配置存储.js"));
var 确认键坐标路径 = files.join(解锁根目录, "解锁坐标记录.json");

var 解锁配置 = {
    类型: "pin",
    数字密码: "",
    混合密码: "",
    上滑次数: 1,
    按键间隔: 120,
    步骤间隔: 600,
};

function 合并配置(target, source) {
    if (!source) return target;
    for (var k in source) {
        if (Object.prototype.hasOwnProperty.call(source, k)) {
            target[k] = source[k];
        }
    }
    return target;
}

function 从加密文件加载配置() {
    var runtime = 解锁配置存储.加载运行时配置();
    合并配置(解锁配置, runtime);
    log("🔓 已加载解锁配置，类型=" + 解锁配置.类型
        + " 数字密码=" + (解锁配置.数字密码 ? "已解密" : "空")
        + " 混合密码=" + (解锁配置.混合密码 ? "已解密" : "空"));
    return 解锁配置;
}

function 启用全窗口查找() {
    try {
        auto.setWindowFilter(function () { return true; });
    } catch (ignored) { }
}

function 恢复窗口过滤() {
    try {
        auto.setWindowFilter(null);
    } catch (ignored) { }
}

function 唤醒屏幕() {
    if (!device.isScreenOn()) {
        log("💡 屏幕熄灭，正在唤醒...");
        device.wakeUp();
        sleep(800);
    } else {
        device.wakeUpIfNeeded();
        sleep(300);
    }
    try {
        device.keepScreenOn(3 * 60 * 1000);
    } catch (ignored) { }
}

/**
 * 通过系统标准凭据校验 Intent 强制拉出密码盘
 */
function triggerPinViaIntent() {
    try {
        app.startActivity({
            // action: "android.app.action.SET_NEW_PASSWORD",
            // 备用 Action：如果上述在部分机型被拦截，可换用：
            action: "android.credentials.UNLOCK",
            // 或 action: "android.settings.SECURITY_SETTINGS",
            flags: ["activity_new_task"]
        });
        return true;
    } catch (e) {
        log("Intent 跳转失败: " + e);
        return false;
    }
}

function 上滑一次() {
    var w = device.width;
    var h = device.height;
    log("⬆️ 上滑进入解锁页");
    swipe(w / 2, h * 0.85, w / 2, h * 0.2, 400);
    sleep(解锁配置.步骤间隔 || 600);
}

function 是否已在输入密码界面() {
    启用全窗口查找();
    try {
        var 紧急文案 = /紧急呼叫|紧急通话|紧急电话|应急呼叫|紧急求救|Emergency(\s*call)?/i;
        var node = textMatches(紧急文案).visibleToUser(true).findOne(400)
            || descMatches(紧急文案).visibleToUser(true).findOne(300);
        if (node) {
            log("检测到紧急呼叫入口，判定为输入密码界面");
            return true;
        }
    } catch (e) {
        log("判断密码界面失败: " + e);
    }
    return false;
}

function 进入密码输入界面() {
    if (是否已在输入密码界面()) {
        log("✅ 已在输入密码界面");
        return true;
    }
    上滑一次();
    if (是否已在输入密码界面()) {
        log("✅ 上滑后进入输入密码界面");
        return true;
    }
    上滑一次();
    if (是否已在输入密码界面()) {
        log("✅ 再次上滑后进入输入密码界面");
        return true;
    }
    log("❌ 未能进入输入密码界面");
    return false;
}

function 是否仍在锁屏() {
    // 以 Keyguard 为准；UI 仅作辅助，避免 textContains("密码") 误伤已解锁界面
    try {
        var km = context.getSystemService(context.KEYGUARD_SERVICE);
        if (km) {
            if (km.isKeyguardLocked && km.isKeyguardLocked()) {
                return true;
            }
            // 已明确未锁屏
            return false;
        }
    } catch (ignored) { }

    try {
        var input = className("android.widget.EditText")
            .packageName("com.android.systemui")
            .visibleToUser(true)
            .findOne(200);
        if (input) return true;
    } catch (ignored2) { }

    try {
        if (idContains("passwordEntry").visibleToUser(true).exists()
            || idContains("pinEntry").visibleToUser(true).exists()) {
            return true;
        }
    } catch (ignored3) { }

    return false;
}

function 等待解锁结果(超时ms) {
    超时ms = 超时ms || 2500;
    var start = new Date().getTime();
    while (new Date().getTime() - start < 超时ms) {
        if (!是否仍在锁屏()) return true;
        sleep(250);
    }
    return !是否仍在锁屏();
}

function 坐标点击(node, tag) {
    if (!node) return false;
    try {
        var b = node.bounds();
        var ok = press(b.centerX(), b.centerY(), 90);
        log((tag || "坐标点击") + " (" + b.centerX() + "," + b.centerY() + ") => " + ok);
        return !!ok;
    } catch (e) {
        log("坐标点击失败: " + e);
        return false;
    }
}

function 查找锁屏数字键(digit) {
    var s = String(digit);
    return desc(s).packageName("com.android.systemui").visibleToUser(true).findOne(500)
        || text(s).packageName("com.android.systemui").visibleToUser(true).findOne(400)
        || desc(s).visibleToUser(true).findOne(300)
        || text(s).visibleToUser(true).findOne(300);
}

function 点击数字键(ch) {
    var node = 查找锁屏数字键(ch);
    if (!node) {
        log("未找到数字键: " + ch);
        return false;
    }
    try {
        if (node.clickable() && node.click()) {
            log("数字键 " + ch + " 无障碍 click 成功");
            return true;
        }
    } catch (ignored) { }
    return 坐标点击(node, "数字键 " + ch);
}

function 读取确认键坐标() {
    try {
        if (!files.exists(确认键坐标路径)) return null;
        var data = JSON.parse(files.read(确认键坐标路径));
        if (data && data.point && data.point.x != null && data.point.y != null) {
            return { x: Number(data.point.x), y: Number(data.point.y) };
        }
        if (data && data.pathArray && data.pathArray.length > 0) {
            return { x: Number(data.pathArray[0][0]), y: Number(data.pathArray[0][1]) };
        }
        if (data && data.points && data.points.length > 0) {
            return { x: Number(data.points[0].x), y: Number(data.points[0].y) };
        }
    } catch (e) {
        log("读取确认键坐标失败: " + e);
    }
    return null;
}

function 点击保存的确认键() {
    var pt = 读取确认键坐标();
    if (!pt || isNaN(pt.x) || isNaN(pt.y)) {
        log("无本地确认键坐标");
        return false;
    }
    log("🖱️ 点击确认键坐标 (" + pt.x + "," + pt.y + ")");
    press(pt.x, pt.y, 100);
    return true;
}

function 密码后检查解锁() {
    sleep(1000);
    if (!是否仍在锁屏()) {
        log("✅ 输密 1s 后已解锁");
        return true;
    }
    log("仍锁屏，尝试点击确认键...");
    if (!点击保存的确认键()) {
        toastLog("无法自动解锁,请手动获取确认键坐标");
        return false;
    }
    sleep(1500);
    if (!是否仍在锁屏()) {
        log("✅ 点击确认键后已解锁");
        return true;
    }
    toastLog("无法自动解锁,请手动获取确认键坐标");
    return false;
}

function 软键盘输入文本(text) {
    启用全窗口查找();
    log("⌨️ 软键盘逐字输入...");
    for (var i = 0; i < text.length; i++) {
        var ch = String(text).charAt(i);
        var lower = ch.toLowerCase();
        if (/\d/.test(ch)) {
            var numSwitch = descMatches(/^\?123$|^123$/).visibleToUser(true).findOne(250)
                || textMatches(/^\?123$|^123$/).visibleToUser(true).findOne(200);
            if (numSwitch) {
                坐标点击(numSwitch, "切数字键盘");
                sleep(280);
            }
        }
        var key = desc(ch).visibleToUser(true).findOne(350)
            || text(ch).visibleToUser(true).findOne(250)
            || desc(lower).visibleToUser(true).findOne(250)
            || text(lower).visibleToUser(true).findOne(200);
        if (!key) {
            log("⚠️ 软键盘找不到: " + ch);
            return false;
        }
        坐标点击(key, "键:" + ch);
        sleep(Math.max(130, 解锁配置.按键间隔 || 120));
    }
    return true;
}

function 解锁数字密码(pin) {
    pin = String(pin || "");
    if (!pin) {
        log("❌ 数字密码为空");
        return false;
    }
    log("🔢 输入数字密码，长度=" + pin.length);
    查找锁屏数字键(pin.charAt(0)) || sleep(500);
    for (var i = 0; i < pin.length; i++) {
        log("第" + (i + 1) + "位 => " + 点击数字键(pin.charAt(i)));
        sleep(Math.max(150, 解锁配置.按键间隔 || 120));
    }
    return true;
}

function 解锁混合密码(pwd) {
    pwd = String(pwd || "");
    if (!pwd) {
        log("❌ 混合密码为空");
        return false;
    }
    log("⌨️ 混合密码：仅输入，不自动回车");

    启用全窗口查找();
    var input = className("android.widget.EditText").findOne(2500)
        || idContains("password").findOne(800);
    if (!input) {
        log("❌ 未找到密码输入框");
        恢复窗口过滤();
        return false;
    }

    坐标点击(input, "密码框");
    sleep(350);
    try { input.focus(); } catch (ignored) { }

    var filled = false;
    try {
        input.setText("");
        sleep(100);
        input.setText(pwd);
        filled = true;
        log("setText 成功");
    } catch (e) {
        log("setText 失败: " + e);
        try {
            setText(pwd);
            filled = true;
        } catch (e2) {
            log("全局 setText 失败: " + e2);
        }
    }

    if (!filled) {
        sleep(400);
        filled = 软键盘输入文本(pwd);
    }

    恢复窗口过滤();
    if (!filled) {
        log("❌ 密码未能输入");
        return false;
    }
    return true;
}

function 仅输入密码() {
    var type = String(解锁配置.类型 || "pin").toLowerCase();
    if (type === "pin") {
        return 解锁数字密码(解锁配置.数字密码);
    }
    if (type === "password") {
        return 解锁混合密码(解锁配置.混合密码);
    }
    log("❌ 仅支持 pin / password");
    return false;
}

function 唤醒并解锁(overrideConfig) {
    从加密文件加载配置();
    if (overrideConfig) 合并配置(解锁配置, overrideConfig);

    log("======= 开始唤醒并解锁 =======");
    唤醒屏幕();
    if (!是否仍在锁屏()) {
        log("✅ 屏幕已解锁，无需输密");
        return true;
    }

    log("🔐 尝试用 Intent 拉出密码盘...");
    triggerPinViaIntent();
    sleep(800);

    if (!进入密码输入界面()) {
        return false;
    }
    if (!仅输入密码()) {
        return false;
    }

    var ok = 密码后检查解锁();
    log(ok ? "✅ 解锁流程完成" : "⚠️ 解锁未完成");
    return ok;
}

if (typeof module === "undefined") {
    // triggerPinViaIntent();
    唤醒并解锁();
    // log("是否仍在锁屏：" + 是否仍在锁屏());
} else {
    module.exports = {
        唤醒并解锁: 唤醒并解锁,
        从加密文件加载配置: 从加密文件加载配置,
    };
}
