/**
 * 寻找并点击游戏图标的综合脚本
 * 包含文字识别（推荐）和图像识别两种方法
 */

// ================== 配置区域 ==================
const CONFIG = {
    // 方法选择：'text' 或 'image' 或 'both'
    method: 'both', 
    
    // 文字识别配置
    gameName: "你的游戏名称", // 替换为你的游戏名称
    
    // 图像识别配置
    iconPath: "/sdcard/game_icon.png", 
    imageThreshold: 0.8 
};
// ============================================

/**
 * 方法一：通过控件文字寻找游戏
 * @param {string} name 游戏名称
 * @returns {boolean} 是否成功点击
 */
function findGameByText(name) {
    toastLog("正在通过文字寻找: " + name);
    
    // 寻找文字，等待 5000 毫秒
    var gameIcon = text(name).findOne(5000); 
    
    if (gameIcon) {
        toastLog("找到目标啦！");
        // 优先尝试控件自身点击，如果失败则尝试坐标点击
        if (gameIcon.clickable() && gameIcon.click()) {
            toastLog("已通过控件直接点击");
            return true;
        }
        
        var bounds = gameIcon.bounds();
        if (bounds.centerX() > 0 && bounds.centerY() > 0) {
            click(bounds.centerX(), bounds.centerY());
            toastLog("已通过文字坐标执行点击");
            return true;
        }
    }
    
    toastLog("屏幕上未找到名为 '" + name + "' 的应用");
    return false;
}

/**
 * 方法二：通过图像识别寻找游戏
 * @param {string} imgPath 图标图片路径
 * @param {number} threshold 相似度
 * @returns {boolean} 是否成功点击
 */
function findGameByImage(imgPath, threshold) {
    // 读取本地的图标模板图片
    var iconTemplate = images.read(imgPath);
    if (!iconTemplate) {
        toastLog("找不到图片文件，请检查路径: " + imgPath);
        return false;
    }
    
    toastLog("开始通过图像寻找...");
    
    // 获取屏幕截图并寻找图标
    var screenCapture = captureScreen();
    var point = images.findImage(screenCapture, iconTemplate, {
        threshold: threshold || 0.8
    });
    
    var success = false;
    if (point) {
        toastLog("找到图标！坐标: x=" + point.x + ", y=" + point.y);
        
        var clickX = point.x + iconTemplate.getWidth() / 2;
        var clickY = point.y + iconTemplate.getHeight() / 2;
        
        click(clickX, clickY);
        toastLog("已通过图像识别执行点击");
        success = true;
    } else {
        toastLog("当前屏幕上没有找到该图标");
    }
    
    // 【重要修复】释放图片资源，避免内存泄漏崩溃
    if (iconTemplate) iconTemplate.recycle();
    if (screenCapture) screenCapture.recycle(); 
    
    return success;
}

// ================== 执行逻辑 ==================
function main() {
    // 统一处理截图权限请求
    if (CONFIG.method === 'image' || CONFIG.method === 'both') {
        toastLog("正在请求截图权限...");
        // 请求截图权限，如果没有授权则终止程序
        if (!requestScreenCapture()) {
            toastLog("请求截图失败，程序结束");
            return;
        }
    }

    if (CONFIG.method === 'text') {
        findGameByText(CONFIG.gameName);
    } else if (CONFIG.method === 'image') {
        findGameByImage(CONFIG.iconPath, CONFIG.imageThreshold);
    } else if (CONFIG.method === 'both') {
        toastLog("尝试使用文字识别...");
        var success = findGameByText(CONFIG.gameName);
        if (!success) {
            toastLog("文字识别失败，延时1秒后切换至图像识别...");
            sleep(1000); // 增加缓冲时间
            findGameByImage(CONFIG.iconPath, CONFIG.imageThreshold);
        }
    } else {
        toastLog("配置错误：method 请填写 'text', 'image' 或 'both'");
    }
}

// 运行主程序
main();