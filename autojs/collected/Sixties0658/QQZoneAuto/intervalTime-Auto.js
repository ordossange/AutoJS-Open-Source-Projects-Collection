function autoAction() {
    // 1. 执行页面刷新
    document.getElementsByClassName("ui-icon  icon-refresh-v9")[0].click();
    console.log("🔄 已触发刷新");
    
    // 2. 20秒后执行点赞
    setTimeout(() => {
        const target = document.querySelector('[class="item qz_like_btn_v3 "]');
        if (target) {
            target.click();
            console.log("✅ 20秒后执行点赞成功");
        } else {
            console.log("⚠️ 20秒后未找到点赞按钮");
        }
    }, 20000); // 20000毫秒 = 20秒
}

// 设置间隔时间（单位：秒）
const defaultTime = 60; 
const userInput = prompt("请输入完整操作周期（秒）:", defaultTime);
const intervalTime = (userInput || defaultTime) * 1000;

// 启动定时任务
console.log(`⏰ 每 ${intervalTime/1000} 秒执行一次刷新+点赞`);
setInterval(autoAction, intervalTime);

// 立即执行首次操作
autoAction();
