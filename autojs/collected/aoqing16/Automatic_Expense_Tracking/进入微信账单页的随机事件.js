/**
 * 进入微信账单页过程中的随机事件
 * 事件1：右滑再左滑
 * 事件2：下滑 → 图片1返回 → 图片2常见问题出现后点图片3对账单有疑问 → 上滑
 */

function 随机事件_解析根目录() {
    var 项目名 = "自动化操作记账";
    var cwd = engines.myEngine().cwd();
    var projectRoot = "";
    if (cwd.indexOf("/files/project") !== -1 || cwd.indexOf("/files/assets") !== -1) {
        projectRoot = cwd;
    } else if (cwd.indexOf("cache/remote_project") !== -1) {
        projectRoot = cwd;
    } else if (files.getName(cwd) === 项目名) {
        projectRoot = cwd;
    } else if (cwd.indexOf(项目名) !== -1) {
        projectRoot = cwd.substring(0, cwd.indexOf(项目名) + 项目名.length);
    } else {
        projectRoot = files.join(cwd, 项目名);
    }
    return files.join(projectRoot, "/");
}

var 随机事件随机化 = require(files.join(随机事件_解析根目录(), "随机化.js"));
/**
 * 1. 等待【搜索小程序 搜索栏】UI (根据 desc 属性匹配)
 * @param {number} [timeout=3000] 等待超时时间（毫秒）
 * @returns {UiObject|null} 匹配成功返回 UI 对象，超时返回 null
 */
function 查找搜索小程序UI(timeout) {
    let maxWait = timeout || 3000;
    return desc("搜索小程序 搜索栏")
        .packageName("com.tencent.mm")
        .className("android.widget.LinearLayout")
        .findOne(maxWait);
}

/**
 * 2. 等待【返回箭头/左侧图标按钮】UI (根据 id "bd" 匹配)
 * @param {number} [timeout=3000] 等待超时时间（毫秒）
 * @returns {UiObject|null} 匹配成功返回 UI 对象，超时返回 null
 */
function 查找返回按钮UI(timeout) {
    let maxWait = timeout || 3000;
    return id("com.tencent.mm:id/bd")
        .className("android.widget.LinearLayout")
        .findOne(maxWait);
}

/**
 * 3. 等待【搜索按钮】UI (根据 text "搜索" 及 id "mdx" 匹配)
 * @param {number} [timeout=3000] 等待超时时间（毫秒）
 * @returns {UiObject|null} 匹配成功返回 UI 对象，超时返回 null
 */
function 查找搜索按钮UI(timeout) {
    let maxWait = timeout || 3000;
    return text("搜索")
        .id("com.tencent.mm:id/mdx")
        .className("android.widget.TextView")
        .findOne(maxWait);
}
/**
 * 随机事件1：先右滑，再左滑
 */
function 随机事件1() {
    log("🎲 随机事件1：先右滑，再左滑");
    随机事件随机化.方向滑动随机化("right", 0.45, 310);
    随机事件随机化.方向滑动随机化("left", 0.45, 364);
    log("✅ 随机事件1 完成");
    return true;
}

/**
 * 随机事件2：
 * 1. 先下滑
 * 2. 等待搜索小程序UI：存在则点击，不存在则上滑结束
 * 3. 点击后等待搜索按钮UI：存在则点击，不存在则跳过点击
 */
function 随机事件2() {
    log("🎲 随机事件2：下滑后处理帮助相关 UI");
    随机事件随机化.方向滑动随机化("down", 0.4);

    var 搜索小程序UI = 查找搜索小程序UI(3500);
    if (!搜索小程序UI) {
        log("⚠️ 搜索小程序UI未出现，执行上滑后结束事件2");
        随机事件随机化.方向滑动随机化("up", 0.6,101);
        return false;
    }

    log("✅ 搜索小程序UI已出现，执行随机点击");
    随机事件随机化.随机坐标点击(搜索小程序UI.bounds());
    搜索按钮UI = 查找搜索按钮UI(3000);
    if (!搜索按钮UI) {
        log("⚠️ 搜索按钮UI未出现，跳过点击");
    }else{
        log("✅ 搜索按钮UI已出现，点击返回按钮");
        返回按钮UI = 查找返回按钮UI(3000);
        if (!返回按钮UI) {
            log("⚠️ 返回按钮UI未出现，跳过点击");
        }else{
            log("✅ 返回按钮UI已出现，点击返回按钮");
            随机事件随机化.随机坐标点击(返回按钮UI.bounds());
            随机事件随机化.方向滑动随机化("up", 0.6,140);
        }
    }
    log("✅ 随机事件2 完成");
    return true;
}

function 随机事件3_替代点击_我_() {
    log("🎲 随机事件3：正在执行四次左滑,以替代点击_我_函数");
    随机事件随机化.方向滑动随机化("left", 0.45, 100);
    随机事件随机化.方向滑动随机化("left", 0.45, 100);
    随机事件随机化.方向滑动随机化("left", 0.45, 100);
    随机事件随机化.方向滑动随机化("left", 0.45, 100);
    log("✅ 随机事件3 完成");
    return true;
}
function 随机事件4_服务页面内() {
    log("🎲 随机事件4：正在执行服务页面内随机事件");
    随机事件随机化.方向滑动随机化("up", 0.4, 230);
    随机事件随机化.方向滑动随机化("down", 0.6, 345);
    log("✅ 随机事件4 完成");
    return true;
}

/**
 * 随机事件5：打开发现页
 * 30% 走内联随机事件1，70% 走内联随机事件2
 */
function 随机事件5() {
    log("🎲 随机事件5：准备打开发现页");

    /** 路径1：打开发现页（待完善具体操作） */
    function 内联随机事件1() {
        log("➡️ 内联随机事件1：打开发现页");
        function 点击_发现() {
            let textNode = text("发现").packageName("com.tencent.mm").visibleToUser(true).findOne(10000)
                || desc("发现").packageName("com.tencent.mm").visibleToUser(true).findOne(10000);
        
            if (textNode) {
                let clickableParent = textNode.compass('k3');
                let target = (clickableParent && clickableParent.clickable()) ? clickableParent : textNode;
                log("找到 '发现' 节点，执行随机坐标点击...");
                随机事件随机化.随机坐标点击(target.bounds());
            } else {
                log("未找到 '发现' 文本节点");
            }
        }
        点击_发现();
        return true;
    }

    /** 路径2：打开发现页（待完善具体操作） */
    function 内联随机事件2() {
        log("➡️ 内联随机事件2：打开发现页");
        随机事件随机化.方向滑动随机化("left", 0.45, 120);
        随机事件随机化.方向滑动随机化("left", 0.45, 110);
        // TODO: 实现打开发现页的具体操作
        return true;
    }

    var roll = Math.random();
    var ok = false;
    if (roll < 0.3) {
        log("🎲 随机事件5 命中 30% → 内联随机事件1");
        ok = 内联随机事件1();
    } else {
        log("🎲 随机事件5 命中 70% → 内联随机事件2");
        ok = 内联随机事件2();
    }
    function 点击_微信() {
        let textNode = text("微信").packageName("com.tencent.mm").visibleToUser(true).findOne(10000)
            || desc("微信").packageName("com.tencent.mm").visibleToUser(true).findOne(10000);
    
        if (textNode) {
            let clickableParent = textNode.compass('k3');
            let target = (clickableParent && clickableParent.clickable()) ? clickableParent : textNode;
            log('找到 "微信" 节点，执行随机坐标点击...');
            随机事件随机化.随机坐标点击(target.bounds());
        } else {
            log("未找到 '微信' 文本节点");
        }
    }
    点击_微信();
    log(ok ? "✅ 随机事件5 完成" : "⚠️ 随机事件5 未成功打开发现页");
    return ok;
}

if (typeof module === "undefined") {
    // 单文件调试时可改调用目标
    // 随机事件1();
    // 随机事件2();
    // 随机事件3_替代点击_我_();
    // 随机事件4_服务页面内();
    随机事件5();
} else {
    module.exports = {
        随机事件1: 随机事件1,
        随机事件2: 随机事件2,
        随机事件3_替代点击_我_: 随机事件3_替代点击_我_,
        随机事件4_服务页面内: 随机事件4_服务页面内,
        随机事件5: 随机事件5,
    };
}
