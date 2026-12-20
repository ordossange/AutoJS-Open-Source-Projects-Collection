/**
 * 封装的 Android 端点击操作
 * 参数 x, y 可以来自 vision.js 中算出来的特征匹配中心点
 */

var storage = storages.create("auto_roco_config");

/**
 * 带有随机偏移的模拟点击，防止被检测封号
 * @param {Number} x 中心X坐标
 * @param {Number} y 中心Y坐标
 * @param {Number} offset 随机偏移像素范围
 */
function safeClick(x, y, offset =0) {
    let rx = Math.floor(x + (Math.random() * offset * 2 - offset));
    let ry = Math.floor(y + (Math.random() * offset * 2 - offset));
    
    // 确保坐标不为负数
    rx = Math.max(0, rx);
    ry = Math.max(0, ry);
    
    console.verbose(`执行物理点击坐标: (${rx}, ${ry})`);
    
    try {
        
        //click(rx, ry);
        press(rx, ry,100);
    } catch(e) {
        console.error("点击执行失败，请检查无障碍服务权限: " + e);
    }
}

/**
 * 点击"聚能" (技能界面的技能/X位) 按钮
 * 直接使用用户配置的坐标，不需要OCR参数
 */
function clickSkillX() {
    let x = storage.get("SKILL_X", 158);
    let y = storage.get("SKILL_Y", 940);
    console.log(`-> 触发 聚能 动作点击: (${x}, ${y})`);
    safeClick(x, y);
}

/**
 * 点击"逃跑"按钮
 * @param {Object} loc 
 */
function clickEscape(loc) {
    if (!loc) {
        console.warn("未能提供逃跑按钮特征点位置，跳过点击");
        return;
    }
    console.log("-> 触发 逃跑 点击...");
    safeClick(loc.x, loc.y);
}

/**
 * 点击"是"（确认逃跑）按钮
 * @param {Object} loc 
 */
function clickConfirmYes(loc) {
    if (!loc) {
        console.warn("未能提供确认(是)按钮特征点位置，跳过点击");
        return;
    }
    console.log("-> 点击 确定(是) 按钮...");
    safeClick(loc.x, loc.y);
}

/**
 * 自定义攻击位置点击
 * @param {Number} x 
 * @param {Number} y 
 */
function clickCustom(x, y) {
    console.log(`-> 点击 自定义位置 (${x}, ${y})`);
    safeClick(x, y);
}

/**
 * 通用文字识别点击
 * @param {Object} loc 
 */
function clickTextButton(loc) {
    if (!loc) return;
    safeClick(loc.x, loc.y);
}

module.exports = {
    clickSkillX: clickSkillX,
    clickEscape: clickEscape,
    clickConfirmYes: clickConfirmYes,
    clickCustom: clickCustom,
    clickTextButton: clickTextButton
};
