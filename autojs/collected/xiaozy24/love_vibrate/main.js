"ui";
/**
 * 爱心振动提醒主入口程序
 * 此文件提供系统的界面启动、或跳转到独立设置 JS
 */
if (typeof require !== 'undefined') {
    require('./mock_autojs.js');
}

var settingsManager = typeof require !== 'undefined' ? require('./settings_manager.js') : settingsManager;
var notificationListener = typeof require !== 'undefined' ? require('./notification_listener.js') : notificationListener;

// --- UI 构建模块 ---
if (typeof ui !== 'undefined') {
    ui.layout(`
        <vertical padding="16">
            <text textSize="24sp" textStyle="bold" textColor="#E91E63" text="💕 特殊提醒与消息汇总" gravity="center" marginTop="20"/>

            <button id="settingsBtn" text="⚙️ 前往联系人设置" bg="#FF9800" textColor="white" marginTop="40"/>

            <button id="startBtn" text="▶ 开启后台服务" bg="#2196F3" textColor="white" marginTop="20"/>
            
            <text text="提示: 设置的联系人都将永久保留在本地。" textColor="gray" marginTop="20" gravity="center"/>
        </vertical>
    `);

    ui.settingsBtn.click(function() {
        // 跳转并运行独立的设置 js 脚本
        if (typeof engines !== 'undefined' && files.exists(files.path("./settings_ui.js"))) {
            engines.execScriptFile(files.path("./settings_ui.js"));
        } else {
            toastLog("未找到 settings_ui.js 脚本或当前环境不支持！");
        }
    });

    ui.startBtn.click(function() {
        if (typeof auto !== 'undefined' && !auto.service) { 
            toastLog("该功能需要开启无障碍服务！尝试自动前往设置...");
            auto(); 
            return; // 等待用户开启无障碍权限，不立刻执行后续的启动
        }

        // 修改：使用 engines.execScript 另起一个持续的后台执行引擎，而非依附于当前 UI 的 threads
        toastLog("启动通知监听服务...");
        var scriptContent = `
            var nl = require('./notification_listener.js');
            nl.startListening();
        `;
        engines.execScript("通知监听服务", scriptContent);
    });
} else {
    // 纯 Node 前台模拟运行模块
    console.log("== NodeJS 终端模拟运行主程序 ==");
    console.log("初始化模拟数据至 settings.json ...");
    settingsManager.addContact("A_Node_User", "exact", 3);
    
    var nl = require('./notification_listener.js');
    console.log("[模拟通知事件结果]", nl.handleNotification({
        getPackageName: function() { return "com.tencent.mm"; },
        getTitle: function() { return "A_Node_User"; },
        getText: function() { return "Node 测试收到通知"; }
    }));
}
