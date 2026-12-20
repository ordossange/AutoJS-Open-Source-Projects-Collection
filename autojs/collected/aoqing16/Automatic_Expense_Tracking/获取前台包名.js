// 全局/模块作用域变量（确保获取包名时的缓存变量正常定义）
var currentPackageName = ""; 
var currentContext = context; // AutoJs6 中的全局上下文对象
/**
 * 获取当前前台运行应用的包名
 * @returns {string} 前台应用的包名
 */
function 获取前台包名() {
    var service = auto.service; 
    if (service != null) {
        var rootNode = service.getRootInActiveWindow();
        if (rootNode != null) {
            currentPackageName = String(rootNode.getPackageName()); 
        }
    }
    
    if (!currentPackageName || currentPackageName == "null") {
        currentPackageName = String(currentContext.getPackageName()); 
    }
    return currentPackageName;
}
if (typeof module === "undefined") {
    // 执行你的测试内容/测试悬浮窗逻辑
    log("获取前台包名：" + 获取前台包名());
} else {
    // log("📦 当前为模块导入模式，已导出悬浮窗控制函数供外部调用");
    module.exports = {
    获取前台包名: 获取前台包名,
};}