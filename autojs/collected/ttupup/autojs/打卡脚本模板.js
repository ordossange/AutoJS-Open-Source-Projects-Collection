/**
 * Auto.js 通用打卡脚本模板
 * 
 * 使用说明：
 * 1. 修改 APP_PACKAGE 为目标应用的包名
 * 2. 修改 ACTIVITY_NAME 为启动的 Activity（可选）
 * 3. 在 executeCheckin() 函数中编写具体的打卡逻辑
 * 4. 根据需要调整等待时间和重试次数
 * 
 * 使用方法：
 * - 复制此模板
 * - 重命名为 "应用名-打卡.js"
 * - 修改配置和打卡逻辑
 */

auto.waitFor();

// ==================== 配置区域 ====================
var CONFIG = {
    APP_PACKAGE: "com.example.app",           // 应用包名
    ACTIVITY_NAME: null,                       // Activity名称，null则使用默认启动
    APP_NAME: "示例应用",                      // 应用名称（用于日志）
    
    // 超时配置
    WAIT_LAUNCH: 8,                            // 启动后等待时间（秒）
    WAIT_PAGE: 3,                              // 页面跳转等待时间（秒）
    WAIT_CHECKIN: 5,                           // 打卡页面等待时间（秒）
    
    // 重试配置
    MAX_RETRY: 3,                              // 最大重试次数
    RETRY_DELAY: 2,                            // 重试间隔（秒）
    
    // 功能开关
    ENABLE_LOG: true,                          // 启用日志
    ENABLE_SCREENSHOT: true,                   // 启用截图
    ENABLE_RANDOM_SLEEP: false,                // 启用随机睡眠
};

// ==================== 初始化 ====================
var Maid = require("./common/Maid.js");
var maid = new Maid(CONFIG.APP_PACKAGE);
var Unlock = require("./common/Unlock.js");
var unlock = new Unlock();

// ==================== 工具函数 ====================
function log(msg) {
    if (CONFIG.ENABLE_LOG) {
        console.log("[" + CONFIG.APP_NAME + "] " + msg);
        toast(msg);
    }
}

function findAndClick(text, timeout) {
    /**
     * 查找文本并点击（带 action 确保可见）
     */
    timeout = timeout || 3000;
    var widget = maid.findWidgetWithAction(text(text), timeout);
    if (widget) {
        return maid.clickCenter(widget);
    }
    return false;
}

function findAndClickDesc(desc, timeout) {
    /**
     * 查找描述并点击（带 action 确保可见）
     */
    timeout = timeout || 3000;
    var widget = maid.findWidgetWithAction(desc(desc), timeout);
    if (widget) {
        return maid.clickCenter(widget);
    }
    return false;
}

function findAndClickRegText(pattern, timeout) {
    /**
     * 正则匹配文本并点击（带 action 确保可见）
     */
    timeout = timeout || 3000;
    var widget = maid.findWidgetWithAction(textMatches(pattern), timeout);
    if (widget) {
        return maid.clickCenter(widget);
    }
    return false;
}

// ==================== 主流程 ====================
function main() {
    log("========== 开始" + CONFIG.APP_NAME + "打卡 ==========");
    
    // 步骤1: 准备阶段
    prepare();
    
    // 步骤2: 启动应用
    launchApp();
    
    // 步骤3: 执行打卡
    var success = executeCheckin();
    
    // 步骤4: 验证结果
    verifyResult(success);
    
    // 步骤5: 清理退出
    cleanup();
    
    log("========== 打卡流程结束 ==========");
}

function prepare() {
    /**
     * 准备阶段：解锁、设置屏幕等
     */
    log("步骤1: 准备工作...");
    maid.before(!CONFIG.ENABLE_RANDOM_SLEEP);
    unlock.unlock();
    maid.sleep(2);
}

function launchApp() {
    /**
     * 启动应用
     */
    log("步骤2: 启动应用...");
    
    // 清理旧进程
    maid.kill();
    maid.sleep(2);
    
    // 启动应用
    if (CONFIG.ACTIVITY_NAME) {
        maid.launchActivity(CONFIG.ACTIVITY_NAME);
    } else {
        maid.launch();
    }
    
    maid.sleep(CONFIG.WAIT_LAUNCH);
    
    // 可选：截图记录
    if (CONFIG.ENABLE_SCREENSHOT) {
        maid.captureAndSave("首页");
    }
}

function executeCheckin() {
    /**
     * 执行打卡逻辑（需要子类实现）
     * @returns {boolean} 是否成功点击打卡按钮
     */
    log("步骤3: 执行打卡...");
    
    // ===== 在这里编写具体的打卡逻辑 =====
    // 示例：
    // 1. 导航到打卡页面
    // 2. 找到打卡按钮
    // 3. 点击打卡
    
    // 示例代码（需要根据实际应用修改）：
    /*
    // 进入工作台
    if (!findAndClick("工作台", 5000)) {
        log("未找到工作台，尝试滑动...");
        maid.pageDown(2, 1);
        findAndClick("工作台", 3000);
    }
    maid.sleep(CONFIG.WAIT_PAGE);
    
    // 进入打卡页面
    if (!findAndClick("打卡", 5000)) {
        log("未找到打卡入口，尝试其他方式...");
        // 尝试其他查找方式
    }
    maid.sleep(CONFIG.WAIT_CHECKIN);
    
    // 点击打卡按钮
    var clicked = false;
    clicked = findAndClick("立即打卡", 3000);
    if (!clicked) {
        clicked = findAndClick("上班打卡", 3000);
    }
    if (!clicked) {
        clicked = findAndClick("下班打卡", 3000);
    }
    if (!clicked) {
        // 最后尝试：通过描述或正则匹配
        clicked = findAndClickRegText(/.*打卡.*/, 3000);
    }
    
    return clicked;
    */
    
    // TODO: 请根据实际应用修改上述逻辑
    log("警告: 请在 executeCheckin() 函数中实现具体的打卡逻辑");
    return false;
}

function verifyResult(clicked) {
    /**
     * 验证打卡结果
     */
    log("步骤4: 验证结果...");
    maid.sleep(3);
    
    if (CONFIG.ENABLE_SCREENSHOT) {
        maid.captureAndSave("打卡后");
    }
    
    // 检查成功提示
    var successKeywords = [
        "打卡成功",
        "签到成功",
        "已成功",
        "完成",
        "成功"
    ];
    
    var isSuccessful = maid.checkSuccess(successKeywords, 5000);
    
    if (isSuccessful) {
        log("✓ 打卡成功！");
        toast("✓ " + CONFIG.APP_NAME + "打卡成功！");
    } else if (clicked) {
        log("✓ 已点击打卡按钮（未检测到成功提示，请手动确认）");
        toast(CONFIG.APP_NAME + "打卡已完成（请手动确认）");
    } else {
        log("✗ 打卡失败（未找到打卡按钮）");
        toast("✗ " + CONFIG.APP_NAME + "打卡失败");
    }
}

function cleanup() {
    /**
     * 清理退出
     */
    log("步骤5: 清理退出...");
    maid.sleep(2);
    maid.kill();
    maid.after();
}

// ==================== 执行 ====================
main();
