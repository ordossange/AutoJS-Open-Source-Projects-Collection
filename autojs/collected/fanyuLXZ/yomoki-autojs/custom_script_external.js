/**
 * 外部脚本文件示例
 * 将此文件复制到手机的 /sdcard/AutoJs6/custom_script.js
 * 这样就可以不重新构建APK直接更新脚本
 */

console.log("=== 外部脚本开始运行 ===");
toast("外部脚本已启动！");

// 脚本配置
var config = {
    name: "外部自定义脚本",
    version: "1.0.0",
    interval: 5000,  // 执行间隔（毫秒）
    maxRuns: 20      // 最大执行次数
};

var runCount = 0;
var isRunning = true;

// 主要功能函数
function mainTask() {
    runCount++;
    console.log(`[${config.name}] 第${runCount}次执行`);
    
    // 🎯 在这里编写你的脚本逻辑
    
    // 示例1：检查当前应用
    var currentApp = currentPackage();
    console.log("当前应用: " + currentApp);
    
    // 示例2：随机操作
    var actions = [
        function() {
            console.log("执行操作A: 检查屏幕状态");
            // 可以添加具体的屏幕检查逻辑
        },
        function() {
            console.log("执行操作B: 记录时间");
            var now = new Date().toLocaleString();
            console.log("当前时间: " + now);
        },
        function() {
            console.log("执行操作C: 显示提示");
            if (runCount % 5 === 0) {  // 每5次显示一次
                toast(`脚本已运行${runCount}次`);
            }
        }
    ];
    
    // 随机执行一个操作
    var randomAction = actions[Math.floor(Math.random() * actions.length)];
    randomAction();
    
    // 检查是否达到最大执行次数
    if (runCount >= config.maxRuns) {
        console.log("达到最大执行次数，停止脚本");
        toast("脚本执行完成！");
        isRunning = false;
    }
}

// 错误处理
function handleError(error) {
    console.error("脚本执行出错: " + error);
    toast("脚本出错: " + error);
}

// 清理函数
function cleanup() {
    console.log("清理脚本资源...");
    isRunning = false;
    toast("外部脚本已停止");
}

// 初始化
console.log(`初始化${config.name} v${config.version}`);
console.log(`执行间隔: ${config.interval}ms, 最大执行次数: ${config.maxRuns}`);

// 主循环
var intervalId = setInterval(function() {
    if (!isRunning) {
        clearInterval(intervalId);
        cleanup();
        return;
    }
    
    try {
        mainTask();
    } catch (e) {
        handleError(e.message);
    }
}, config.interval);

// 监听退出事件
events.on("exit", function() {
    console.log("收到退出信号");
    cleanup();
});

console.log("=== 外部脚本初始化完成 ===");
