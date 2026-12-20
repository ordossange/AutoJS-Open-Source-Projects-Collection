auto.waitFor();

var Maid = require("./common/Maid.js");
var maid = new Maid("com.ss.android.lark"); // 飞书包名
var Unlock = require("./common/Unlock.js");
var unlock = new Unlock();

// ==================== 配置区域 ====================
var CONFIG = {
    maxRetry: 3,              // 最大重试次数
    waitTimeout: 5000,        // 控件查找超时时间（毫秒）
    logEnabled: true,         // 是否启用详细日志
    
    // 打卡按钮坐标（根据实际屏幕调整）
    // bounds(240, 369, 840, 636) -> 中心点 (540, 503)
    checkinX: 540,            // 打卡按钮 X 坐标
    checkinY: 503             // 打卡按钮 Y 坐标
};

// ==================== 工具函数 ====================
function log(msg) {
    if (CONFIG.logEnabled) {
        console.log("[飞书打卡] " + msg);
        toast(msg);
    }
}

function findAndClick(textStr, timeout) {
    /**
     * 查找文本并点击（带 action 确保可见）
     */
    timeout = timeout || CONFIG.waitTimeout;
    var widget = text(textStr).findOne(timeout);
    
    if (widget) {
        try {
            widget.action("SHOW_ON_SCREEN");
            return maid.clickCenter(widget);
        } catch (e) {
            return maid.clickCenter(widget);
        }
    }
    return false;
}

// ==================== 主流程 ====================
maid.before(true); // true: 不随机睡眠
unlock.unlock();
maid.sleep(2);

log("========== 开始飞书外勤打卡 ==========");

// 步骤1: 清理旧进程
log("步骤1: 清理旧进程...");
maid.kill();
maid.sleep(2);

// 步骤2: 启动飞书
log("步骤2: 启动飞书...");
maid.launch();
maid.sleep(8); // 等待飞书首页加载

// 步骤3: 进入工作台
log("步骤3: 进入工作台...");
var workbenchClicked = false;

// 尝试多种方式找到"工作台"按钮
for (var attempt = 0; attempt < CONFIG.maxRetry && !workbenchClicked; attempt++) {
    if (attempt > 0) {
        log("第" + (attempt + 1) + "次尝试查找工作台...");
        maid.pageDown(2, 1);
        maid.sleep(2);
    }
    
    // 方式1: 通过文本查找
    workbenchClicked = findAndClick("工作台", CONFIG.waitTimeout);
    if (workbenchClicked) {
        log("成功点击工作台按钮");
        break;
    }
    
    // 方式2: 通过描述查找
    if (!workbenchClicked) {
        var workbenchDesc = desc("工作台").findOne(CONFIG.waitTimeout);
        if (workbenchDesc) {
            workbenchDesc.action("SHOW_ON_SCREEN");
            workbenchClicked = maid.clickCenter(workbenchDesc);
            if (workbenchClicked) {
                log("通过描述找到并点击工作台");
                break;
            }
        }
    }
}

if (!workbenchClicked) {
    log("警告: 未找到工作台按钮，尝试直接点击常见位置...");
    maid.click(device.width / 2, device.height * 0.85); // 底部导航栏常见位置
    maid.sleep(2);
}

maid.sleep(3);

// 步骤4: 进入外勤打卡
log("步骤4: 进入外勤打卡...");
var checkinAppClicked = false;

for (var attempt = 0; attempt < CONFIG.maxRetry && !checkinAppClicked; attempt++) {
    if (attempt > 0) {
        log("第" + (attempt + 1) + "次尝试查找外勤打卡...");
        maid.pageDown(2, 1);
        maid.sleep(2);
    }
    
    // 方式1: 通过文本查找
    checkinAppClicked = findAndClick("外勤打卡", CONFIG.waitTimeout);
    if (checkinAppClicked) {
        log("成功点击外勤打卡");
        break;
    }
    
    // 方式2: 通过描述查找
    if (!checkinAppClicked) {
        var checkinDesc = descContains("外勤").findOne(CONFIG.waitTimeout);
        if (checkinDesc) {
            checkinDesc.action("SHOW_ON_SCREEN");
            checkinAppClicked = maid.clickCenter(checkinDesc);
            if (checkinAppClicked) {
                log("通过描述找到并点击外勤打卡");
                break;
            }
        }
    }
    
    // 方式3: 通过正则匹配文本
    if (!checkinAppClicked) {
        var checkinReg = textMatches(/.*外勤.*打卡.*/).findOne(CONFIG.waitTimeout);
        if (checkinReg) {
            checkinReg.action("SHOW_ON_SCREEN");
            checkinAppClicked = maid.clickCenter(checkinReg);
            if (checkinAppClicked) {
                log("通过正则匹配找到并点击外勤打卡");
                break;
            }
        }
    }
}

if (!checkinAppClicked) {
    log("警告: 未找到外勤打卡入口，尝试滑动查找...");
    maid.pageDown(5, 1); // 多滑动几次
    maid.sleep(2);
    findAndClick("外勤打卡", 3000);
    maid.sleep(3);
}

// 步骤5: 执行打卡
log("步骤5: 执行打卡操作...");

// 等待打卡页面加载
maid.sleep(5);

// 直接点击固定坐标的打卡按钮
log("点击打卡按钮 (坐标: " + CONFIG.checkinX + ", " + CONFIG.checkinY + ")");
maid.click(CONFIG.checkinX, CONFIG.checkinY);
maid.sleep(2);

log("✓ 打卡按钮已点击");

// 步骤6: 验证打卡结果
log("步骤6: 验证打卡结果...");
maid.sleep(3);

// 检查是否有成功提示
var successIndicators = [
    textMatches(/.*(打卡成功|签到成功|已成功).*/),
    descMatches(/.*(打卡成功|签到成功|已成功).*/),
    textContains("成功")
];

var isSuccessful = false;
for (var i = 0; i < successIndicators.length; i++) {
    if (successIndicators[i].exists()) {
        isSuccessful = true;
        log("✓ 检测到打卡成功提示");
        break;
    }
}

if (isSuccessful) {
    log("========== 飞书外勤打卡成功 ==========");
    toast("✓ 飞书外勤打卡成功！");
} else {
    log("========== 飞书外勤打卡完成（未检测到成功提示）==========");
    toast("飞书外勤打卡已完成（请手动确认）");
}

// 步骤7: 清理退出
log("步骤7: 清理退出...");
maid.sleep(2);
maid.kill();
maid.after();
