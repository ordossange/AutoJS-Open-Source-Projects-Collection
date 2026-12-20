/**
 * 开机自启 - 健康检查服务
 * 延迟30秒后启动主服务，确保系统完全启动
 */

console.log("开机自启脚本启动...");
toast("🚀 开机自启：准备启动健康检查服务");

// 延迟30秒启动，等待系统稳定
setTimeout(function() {
    console.log("启动健康检查服务...");
    
    try {
        engines.execScriptFile("/storage/emulated/0/脚本/ai主动对话/health_check_interval.js");
        console.log("✅ 健康检查服务已启动");
        toast("✅ 健康检查服务已启动");
    } catch (e) {
        console.error("启动失败:", e.message);
        toast("❌ 启动失败: " + e.message);
    }
    
    exit();
}, 30 * 1000);  // 30秒延迟
