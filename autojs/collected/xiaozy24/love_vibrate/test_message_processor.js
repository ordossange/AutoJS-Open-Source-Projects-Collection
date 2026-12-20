// 引入被测试模块
var messageProcessor = require('./message_processor.js');
var fs = require('fs');
var path = require('path');

function runTests() {
    console.log("--- 测试 message_processor 模块 ---");

    var testFile = path.join(__dirname, 'message_summary.txt');
    // 清空上次测试生成的记录
    if (fs.existsSync(testFile)) {
        fs.unlinkSync(testFile);
    }

    // 1. 测试 containsTimeInfo
    if (!messageProcessor.containsTimeInfo("我们晚上见")) throw new Error("测试失败：没有识别出时间信息（晚上）");
    if (messageProcessor.containsTimeInfo("吃饭了吗")) throw new Error("测试失败：错误识别出了时间信息");

    // 2. 测试 isExpressInfo
    if (!messageProcessor.isExpressInfo("顺丰快递放在驿站")) throw new Error("测试失败：没有识别出快递信息（驿站）");
    if (messageProcessor.isExpressInfo("包装被拆开了")) throw new Error("测试失败：错误识别出了快递信息");

    // 3. 测试 processMessage 文件读写
    var res1 = messageProcessor.processMessage("Alice", "你的快递到了驿站");
    var res2 = messageProcessor.processMessage("Bob", "我们今晚7点去吃饭");
    var res3 = messageProcessor.processMessage("Charlie", "你在干嘛");

    if (!res1 || !res2 || res3) throw new Error("测试失败：processMessage判断有误");

    // 检查文件生成情况
    if (!fs.existsSync(testFile)) throw new Error("测试失败：没有生成汇总日志文件");
    
    var fileContent = fs.readFileSync(testFile, 'utf8');
    var lines = fileContent.trim().split('\n');
    if (lines.length !== 2) throw new Error("测试失败：日志写入行数不准确，应为2行，实际为 " + lines.length);
    if (lines[0].indexOf("Alice") === -1 || lines[0].indexOf("驿站") === -1) throw new Error("测试失败：第一条日志错误");
    if (lines[1].indexOf("Bob") === -1 || lines[1].indexOf("今晚7点") === -1) throw new Error("测试失败：第二条日志错误");

    console.log("message_processor 模块测试通过！\n");
}

runTests();
