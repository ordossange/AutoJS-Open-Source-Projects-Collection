// 引入测试需要的Mock
if (typeof require !== 'undefined') {
    require('./mock_autojs.js');
}

/**
 * 模块 B & D：消息处理器
 * 用于过滤特定时刻和快递的内容，并在本地记录
 */
var filePath = files.path("./message_summary.txt");

var keywordsExpress = ["驿小哥", "邮政", "近邻宝", "京东快递", "申通快递", "顺丰"];
var keywordsTime = ["今天", "明天"];

function containsTimeInfo(text) {
    if (!text) return false;
    for (var i = 0; i < keywordsTime.length; i++) {
        if (text.indexOf(keywordsTime[i]) !== -1) return true;
    }
    return false;
}

function isExpressInfo(text) {
    if (!text) return false;
    for (var i = 0; i < keywordsExpress.length; i++) {
        if (text.indexOf(keywordsExpress[i]) !== -1) return true;
    }
    return false;
}

function processMessage(contact, text) {
    if (isExpressInfo(text) || containsTimeInfo(text)) {
        var timestamp = new Date().toLocaleString();
        var record = "[" + timestamp + "] 来自 " + contact + ": " + text + "\n";
        // 使用 auto.js API files.append 写入文件
        files.append(filePath, record);
        return true;
    }
    return false;
}

if (typeof module !== 'undefined') {
    module.exports = {
        containsTimeInfo: containsTimeInfo,
        isExpressInfo: isExpressInfo,
        processMessage: processMessage,
        filePath: filePath
    };
}
