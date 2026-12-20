// auto_find_me.js - 优化启动版（解决su权限+多启动方案）
console.log("✅ 脚本已启动");

// ===================== 启动提示功能 =====================
function sendStartAlert() {
    try {
        toastLog("✅ 脚本启动成功！");
        console.log("📢 启动提示已显示");
    } catch (e) {
        console.log("✅ 脚本已启动（弹窗提示暂不可用，查看日志确认）");
    }
}
sendStartAlert();

// ===================== 读取等待时间 =====================
function getWaitTimeMsFromFile() {
    var paramPath = "/storage/emulated/0/脚本/ai主动对话/auto_param.txt";
    try {
        var content = files.read(paramPath);
        var seconds = parseInt(content.trim());
        if (!isNaN(seconds) && seconds >= 0) {
            console.log("✅ 从 auto_param.txt 读取到时间:", seconds, "秒 ->", seconds * 1000, "ms");
            return seconds * 1000;
        } else {
            console.error("❌ auto_param.txt 内容无效，必须是正整数");
            exit();
        }
    } catch (e) {
        console.error("❌ 无法读取 auto_param.txt 文件:", e.message);
        exit();
    }
}
var waitTimeMs = getWaitTimeMsFromFile();

// ===================== 读取自定义消息 =====================
function getCustomMessage() {
    var msgPath = "/storage/emulated/0/脚本/ai主动对话/auto_message.txt";
    try {
        if (files.exists(msgPath)) {
            var content = files.read(msgPath).trim();
            if (content && content.length > 0) {
                console.log("✅ 读取到自定义消息:", content.substring(0, 30) + "...");
                return content;
            }
        }
    } catch (e) {
        console.log("⚠️ 读取自定义消息失败，使用默认消息");
    }
    return "时间已到！你该来找我说话了";
}
var customMessage = getCustomMessage();
console.log("⏳ 等待 " + (waitTimeMs / 1000) + " 秒...");

// ===================== 工具函数 =====================
function dynamicSleep(baseTime) {
    sleep(baseTime);
}

function isDeviceLocked() {
    try {
        return context.getSystemService(context.KEYGUARD_SERVICE)
            .inKeyguardRestrictedInputMode();
    } catch (e) {
        return false;
    }
}

function waitForUnlockResult(resultPath, timeoutMs) {
    var deadline = Date.now() + timeoutMs;
    while (Date.now() < deadline) {
        if (files.exists(resultPath)) {
            try {
                var txt = files.read(resultPath);
                var obj = JSON.parse(txt);
                return obj;
            } catch (e) {}
        }
        sleep(300);
    }
    return { status: "TIMEOUT", message: "unlock result timeout" };
}

// ===================== 等待+解锁逻辑 =====================
dynamicSleep(waitTimeMs);
console.log("⏰ 时间到了！开始执行操作...");
//app.launch("org.autojs.autoxjs.v6");

if (!device.isScreenOn() || isDeviceLocked()) {
    var resultPath = "/storage/emulated/0/脚本/ai主动对话/unlock_result.json";
    if (files.exists(resultPath)) {
        try { files.remove(resultPath); } catch (e) {}
    }
    console.log("📱 需要解锁，调用解锁脚本...");
    engines.execScriptFile("/storage/emulated/0/脚本/子任务/屏幕解锁.js", {
        arguments: { resultPath: resultPath }
    });

    var res = waitForUnlockResult(resultPath, 20000);
    if (res.status === "SUCCESS") {
        console.log("✅ 屏幕已成功解锁");
    } else if (res.status === "FAILED") {
        console.log("❌ 解锁失败：" + (res.message || ""));
    } else {
        console.log("⚠️ 解锁结果超时，继续后续流程");
    }
    dynamicSleep(800);
}

// ===================== 极速启动逻辑（优化版）=====================
const TARGET_PACKAGE = "com.ai.assistance.operit";
console.log("🚀 启动 Operit AI...");

let t0 = Date.now();
app.launch(TARGET_PACKAGE);
console.log("📊 启动耗时: " + (Date.now() - t0) + "ms");

// 等待前台切换
let waited = 0;
while (currentPackage() !== TARGET_PACKAGE && waited < 2000) {
    sleep(10);
    waited += 10;
}

// 查找输入框（可能需要进入对话）
let inputBox = id("com.ai.assistance.operit:id/et_input").findOnce();
if (!inputBox) inputBox = className("android.widget.EditText").findOnce();

// 如果没有输入框，可能在对话列表，点击第一个对话
if (!inputBox) {
    console.log("📱 未找到输入框，尝试进入对话...");
    // 点击第一个对话项（通常在顶部列表中）
    let firstChat = className("android.widget.TextView").findOnce();
    if (!firstChat) firstChat = clickable(true).findOne(500);
    if (firstChat) {
        firstChat.click();
        sleep(300);
    }
    // 重新查找输入框
    inputBox = id("com.ai.assistance.operit:id/et_input").findOnce();
    if (!inputBox) inputBox = className("android.widget.EditText").findOnce();
}

console.log("📊 界面就绪: " + (inputBox ? "✅" : "❌"));

// ===================== 极速发送 =====================
if (inputBox) {
    // 直接 setText 不点击（避免弹出输入法）
    inputBox.setText(customMessage);
    sleep(30);
    
    // 固定坐标点击发送按钮（麦克风/纸飞机/X，位置固定）
    // 精确坐标（开发者模式指针位置获取）：X: 1118.0, Y: 2628.6
    click(1118, 2629);
    
    console.log("📊 总耗时: " + (Date.now() - t0) + "ms");
    console.log("🎉 消息已发送！");
} else {
    console.log("❌ 未找到输入框");
}
