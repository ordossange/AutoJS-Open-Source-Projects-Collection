// 引入被测试模块
var settingsManager = require('./settings_manager.js');

function runTests() {
    console.log("--- 测试 settings_manager 模块 ---");
    
    // 1. 清空设置
    settingsManager.clearSettings();
    var emptySettings = settingsManager.getSettings();
    if (Object.keys(emptySettings).length !== 0) {
        throw new Error("测试失败：清空设置不工作");
    }

    // 2. 添加联系人
    settingsManager.addContact("A", "exact", 2);
    settingsManager.addContact("B", "contains", 10); // 应该被限制为 5秒

    var newSettings = settingsManager.getSettings();
    if (newSettings["A"].matchType !== "exact" || newSettings["A"].vibrateTime !== 2) {
        throw new Error("测试失败：添加联系人A出错");
    }
    
    // 3. 测试限制振动时间为5
    if (newSettings["B"].matchType !== "contains" || newSettings["B"].vibrateTime !== 5) {
         throw new Error("测试失败：最大振动时间限制出错，期待5但收到 " + newSettings["B"].vibrateTime);
    }

    console.log("settings_manager 模块测试通过！\n");
}

runTests();
