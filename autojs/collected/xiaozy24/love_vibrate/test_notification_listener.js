// 引入被测试模块
var notificationListener = require('./notification_listener.js');
var settingsManager = require('./settings_manager.js');

function createMockNotification(pkg, title, text) {
    return {
        getPackageName: function() { return pkg; },
        getTitle: function() { return title; },
        getText: function() { return text; }
    };
}

function runTests() {
    console.log("--- 测试 notification_listener 模块 ---");

    // 配置预设
    settingsManager.clearSettings();
    settingsManager.addContact("Alice", "exact", 2);
    settingsManager.addContact("妈妈", "contains", 6); // 会自动受限为5秒

    // 1. 无效的包名（短信app等）
    var n1 = createMockNotification("com.android.mms", "Alice", "你好");
    var res1 = notificationListener.handleNotification(n1);
    if (res1 !== 0) throw new Error("测试失败：错误处理了非微信QQ的通知");

    // 2. 有效包名，未匹配上目标联系人
    var n2 = createMockNotification("com.tencent.mm", "Bob", "你好");
    var res2 = notificationListener.handleNotification(n2);
    if (res2 !== 0) throw new Error("测试失败：错误处理了非关注的联系人Bob");

    // 3. 匹配 exact 的联系人 Alice
    var n3 = createMockNotification("com.tencent.mm", "Alice", "你在吗");
    var res3 = notificationListener.handleNotification(n3);
    if (res3 !== 2) throw new Error("测试失败：exact匹配失败或振动时长错误");

    // 4. 不精确匹配 exact （应该拦截 Alice_fake）
    var n4 = createMockNotification("com.tencent.mobileqq", "Alice_fake", "你在吗");
    var res4 = notificationListener.handleNotification(n4);
    if (res4 !== 0) throw new Error("测试失败：错误匹配到了不属于 exact 性质的伪人员");

    // 5. 匹配 contains 包含的联系人妈妈
    var n5 = createMockNotification("com.tencent.mobileqq", "老妈妈", "今晚回家吃饭");
    var res5 = notificationListener.handleNotification(n5);
    // 时长应该被自动缩短为5了
    if (res5 !== 5) throw new Error("测试失败：包含匹配处理失败或没有受限成最大5秒");

    console.log("notification_listener 模块测试通过！\n");
}

runTests();
