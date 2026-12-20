// 引入测试需要的Mock
if (typeof require !== 'undefined') {
    require('./mock_autojs.js');
}

/**
 * 模块 A：事件监听器 (Notification Listener)
 * 监听微信和QQ的通知变化，并调用设置管理器模块进行匹配和振铃
 */
var settingsManager = typeof require !== 'undefined' ? require('./settings_manager.js') : settingsManager;
var messageProcessor = typeof require !== 'undefined' ? require('./message_processor.js') : messageProcessor;

// 支持的包名：微信和QQ
var targetPackages = ['com.tencent.mm', 'com.tencent.mobileqq'];

/**
 * 处理通知事件的核心逻辑
 * @param {object} n 通知对象（带由Auto.js提供的函数）
 */
function handleNotification(n) {
    if (!n || !n.getPackageName) {
        return 0;
    }
    
    // 1. 过滤包名
    var pkg = n.getPackageName();
    if (targetPackages.indexOf(pkg) === -1) {
        return 0; // 不处理非微信QQ应用消息
    }

    // 2. 提取信息
    var title = n.getTitle() || "";
    var text = n.getText() || "";
    if (typeof title !== 'string') title = title.toString();
    if (typeof text !== 'string') text = text.toString();

    // 3. 处理后续消息汇总需求
    messageProcessor.processMessage(title, text);

    // 4. 匹配联系人逻辑
    var settings = settingsManager.getSettings();
    for (var contact in settings) {
        if (settings.hasOwnProperty(contact)) {
            var config = settings[contact];
            var matchType = config.matchType;
            var vibrateTimeSec = config.vibrateTime;
            
            var isMatch = false;
            if (matchType === 'exact' && title === contact) {
                isMatch = true;
            } else if (matchType === 'contains' && title.indexOf(contact) !== -1) {
                isMatch = true;
            }

            if (isMatch) {
                triggerVibrate(vibrateTimeSec);
                return vibrateTimeSec;
            }
        }
    }
    return 0;
}

/**
 * 触发手机振动
 * @param {number} seconds 振动时长
 */
function triggerVibrate(seconds) {
    var ms = seconds * 1000;
    device.vibrate(ms);
    return seconds;
}

/**
 * 启动无障碍通知监听服务
 */
function startListening() {
    // 强制声明主线程不会退出，以便异步事件注册能持续生效
    if (typeof events !== 'undefined' && typeof events.observeNotification === 'function') {
        events.observeNotification();
        events.on("notification", function(n) {
            handleNotification(n);
        });
        console.log("==> 已开启无障碍通知监听服务");
        toastLog("==> 已开启无障碍通知监听服务");
    } else {
        console.log("==> 非 Auto.js 大环境，跳过 Notification 监听注入");
    }
    
    // AutoX.js 核心保活机制，防止当前事件循环提前结束
    setInterval(function() {
        // 空循环用来进行保活
    }, 1000 * 60 * 60); 
}

if (typeof module !== 'undefined') {
    module.exports = {
        handleNotification: handleNotification,
        startListening: startListening
    };
}
