/**
 * ============================================================
 * 淘宝淘金币签到 —— UI 自动化引擎
 * ------------------------------------------------------------
 * 流程：
 *   1. 打开淘宝
 *   2. 处理"打开"确认弹框
 *   3. 点击底部"我的淘宝"
 *   4. 找到"领淘金币"入口进入
 *   5. 点击"点击签到"领金币（或 OCR 备用）
 *   6. 校验是否签到成功（明日签到/明早7点可领）
 *   7. 88VIP 签到（可选）
 *   8. 退出
 * ============================================================
 */

const _uiHelper = require('../ui-helper.js');

const _TIMING = {
    waitLaunch: 20000,
    afterClick: 2000,
    waitPage: 5000,
};

/**
 * 宽松查找控件
 *
 * 淘宝页面多为 WebView / 自绘控件，存在这些问题：
 *   1. 文案常带空格或前后缀，精确 text() 匹配不到
 *   2. 文本控件本身 isClickable() 为 false，可点击的是外层容器
 * 因此这里依次尝试 text/desc 的精确与包含匹配，且不要求控件自身可点击，
 * 交由 clickWidget 去处理"找可点击父容器 / 坐标兜底"。
 *
 * @param {Array<string>} keywords 关键词，按优先级排列
 * @param {number} [perTimeout=1200] 单个匹配方式的等待时间
 * @param {object} [log] 日志对象，传入则输出命中详情
 * @returns {object|null} 找到的控件
 */
function findLoose(keywords, perTimeout, log) {
    let per = perTimeout || 1200;

    for (let i = 0; i < keywords.length; i++) {
        let kw = keywords[i];
        let attempts = [
            { type: 'text精确', fn: function () { return text(kw).findOne(per); } },
            { type: 'text包含', fn: function () { return textContains(kw).findOne(per); } },
            { type: 'desc精确', fn: function () { return desc(kw).findOne(per); } },
            { type: 'desc包含', fn: function () { return descContains(kw).findOne(per); } },
        ];

        for (let a = 0; a < attempts.length; a++) {
            try {
                let w = attempts[a].fn();
                if (!w) { continue; }
                let b = w.bounds();
                // 只校验坐标在屏幕可视区域内，不要求 isClickable
                if (b.centerX() > 0 && b.centerY() > 0
                    && b.centerX() <= device.width && b.centerY() <= device.height) {
                    if (log) {
                        log.info('命中【' + kw + '】(' + attempts[a].type + ') 坐标('
                            + b.centerX() + ',' + b.centerY() + ') 可点击=' + w.isClickable());
                    }
                    return w;
                }
            } catch (e) {}
        }
    }
    return null;
}

/**
 * 执行淘金币签到
 */
function execute(context) {
    let log = context.log;
    let result = context.result;
    let appDef = context.params.app;
    let subType = context.params.subType || 'coin';

    log.info('准备执行【淘宝 - ' + (subType === 'coin' ? '淘金币' : '签到领红包') + '】');

    if (!_uiHelper.ensureAccessibility(8000)) {
        return result.failed('无障碍服务未开启');
    }

    // 步骤 1: 启动淘宝
    log.info('步骤 1/4: 启动淘宝');
    context.updateFloaty('[淘宝] 启动');
    if (!launchTaobao(context)) {
        return result.failed('启动淘宝失败');
    }

    // 步骤 2: 进入"我的淘宝"（淘金币和签到领红包都在这里）
    log.info('步骤 2/4: 进入我的淘宝');
    context.updateFloaty('[淘宝] 我的淘宝');
    if (!goToMine(context)) {
        log.warn('进入我的淘宝失败');
    }

    // 步骤 3: 执行对应子功能
    log.info('步骤 3/4: ' + (subType === 'coin' ? '领淘金币' : '签到领红包'));
    context.updateFloaty('[淘宝] ' + (subType === 'coin' ? '淘金币' : '领红包'));

    sleep(_TIMING.waitPage);

    let subResult = null;
    if (subType === 'coin') {
        subResult = collectCoins(context);
    } else if (subType === 'hb') {
        subResult = hbSign(context);
    }

    // 步骤 4: 退出
    log.info('步骤 4/4: 退出');
    context.updateFloaty('[淘宝] 退出');
    _uiHelper.closeApp(appDef.packageName);

    // 找不到关键入口/按钮时必须按失败返回，否则会被记为今日已完成、当天不再重试
    if (!subResult) {
        return result.failed('淘宝'
            + (subType === 'coin' ? '淘金币' : '签到领红包')
            + '未完成（未找到入口或签到按钮）');
    }
    return subResult;
}

/** 启动淘宝 */
function launchTaobao(context) {
    let log = context.log;
    try {
        app.launchPackage('com.taobao.taobao');
        sleep(1500);

        // 处理"打开"确认弹框
        try {
            let confirm = text('打开').findOne(3000);
            if (!confirm) { confirm = text('允许').findOne(3000); }
            if (confirm && confirm.isClickable()) {
                log.info('点击"打开"确认');
                _uiHelper.clickWidget(confirm);
                sleep(2000);
            }
        } catch (e) {}

        let deadline = Date.now() + _TIMING.waitLaunch;
        while (Date.now() < deadline) {
            try {
                if (currentPackage() === 'com.taobao.taobao') {
                    log.debug('淘宝已启动');
                    sleep(2000);
                    return true;
                }
            } catch (e) {}
            sleep(500);
        }
        log.warn('等待淘宝启动超时');
        return false;
    } catch (e) {
        log.error('启动淘宝异常: ' + e);
        return false;
    }
}

/** 点击底部"我的淘宝" */
function goToMine(context) {
    let log = context.log;
    let keywords = ['我的淘宝', '我的'];

    for (let i = 0; i < keywords.length; i++) {
        try {
            let btn = text(keywords[i]).findOne(3000);
            if (!btn) { btn = content(keywords[i]).findOne(3000); }
            if (btn && btn.bounds().centerY() > 0) {
                _uiHelper.clickWidget(btn);
                log.info('已点击: ' + keywords[i]);
                sleep(2000);
                return true;
            }
        } catch (e) {}
    }
    log.warn('未找到"我的淘宝"');
    return false;
}

/**
 * 淘金币签到
 * @returns {object|null} 任务结果对象；关键步骤未完成时返回 null
 */
function collectCoins(context) {
    let log = context.log;
    let result = context.result;

    // 找到"领淘金币"入口
    let coinEntry = null;
    let keywords = ['领淘金币', '淘金币抵', '签到领金币', '淘金币'];
    for (let i = 0; i < keywords.length; i++) {
        try {
            let btn = text(keywords[i]).findOne(3000);
            if (!btn) { btn = content(keywords[i]).findOne(3000); }
            if (btn && btn.bounds().centerY() > 0) {
                coinEntry = btn;
                log.info('找到淘金币入口: ' + keywords[i]);
                break;
            }
        } catch (e) {}
    }

    if (!coinEntry) {
        log.warn('未找到淘金币入口');
        return null;
    }

    _uiHelper.clickWidget(coinEntry);
    log.info('进入淘金币页面');
    sleep(5000);

    // 如果有"金币日常版"活动入口，点击切换回日常版
    try {
        let dailyVer = text('金币日常版').findOne(2000);
        if (!dailyVer) { dailyVer = content('金币日常版').findOne(2000); }
        if (dailyVer) {
            log.info('点击"金币日常版"');
            _uiHelper.clickWidget(dailyVer);
            sleep(2000);
        }
    } catch (e) {}

    // 先检测今日是否已领取（避免已领状态下找不到按钮误报失败）
    let doneKeywords = ['明日可领', '明天可领', '今日已领', '已连续签到', '已连签'];
    for (let i = 0; i < doneKeywords.length; i++) {
        if (_uiHelper.existsText(doneKeywords[i], true)) {
            log.info('检测到【' + doneKeywords[i] + '】，今日淘金币已领取');
            return result.alreadyDone('今日淘金币已领取');
        }
    }

    // 用宽松匹配查找签到按钮（淘宝文案多变且控件本身常不可点击）
    let signKeywords = ['签到领金币', '点击签到', '今日签到', '签到得金币', '签到'];
    let signBtn = findLoose(signKeywords, 1200, log);

    if (signBtn) {
        _uiHelper.clickWidget(signBtn);
        log.info('已点击签到按钮');
        sleep(2500);
    } else {
        log.warn('未能找到签到按钮，页面结构可能变化');
        return null;
    }

    // 查找"收货奖励"（如果有）
    let reward = findLoose(['收货奖励'], 1000, null);
    if (reward) {
        log.info('找到收货奖励，点击领取');
        _uiHelper.clickWidget(reward);
        sleep(1500);
    }

    return result.success('淘金币签到完成');
}

/**
 * 签到领红包
 * @returns {object|null} 任务结果对象；找不到入口时返回 null
 */
function hbSign(context) {
    let log = context.log;
    let result = context.result;

    // ---- 步骤 1: 找到红包签到入口（宽松匹配） ----
    let entryKeywords = ['红包签到', '签到领红包', '天天领红包', '领红包'];
    let signEntry = findLoose(entryKeywords, 1500, log);

    if (!signEntry) {
        log.warn('未找到红包签到入口，尝试向下滑动后再找一次');
        // "我的淘宝"页面入口可能在下方，滑动后重试
        let x = Math.floor(device.width * 0.5);
        swipe(x, Math.floor(device.height * 0.7), x, Math.floor(device.height * 0.4), 500);
        sleep(1500);
        signEntry = findLoose(entryKeywords, 1500, log);
    }

    if (!signEntry) {
        log.warn('滑动后仍未找到红包签到入口');
        return null;
    }

    _uiHelper.clickWidget(signEntry);
    log.info('已点击红包签到入口');
    sleep(3500);

    // ---- 步骤 2: 关闭弹窗 / 跳过广告 ----
    let skipKeywords = ['点击跳过', '跳过', '我知道了', '关闭'];
    for (let i = 0; i < skipKeywords.length; i++) {
        let skipBtn = findLoose([skipKeywords[i]], 800, null);
        if (skipBtn) {
            _uiHelper.clickWidget(skipBtn);
            log.info('已跳过: ' + skipKeywords[i]);
            sleep(1000);
        }
    }

    // ---- 步骤 3: 滑动浏览 30 秒 ----
    log.info('开始滑动浏览 30 秒');
    context.updateFloaty('[淘宝] 浏览30秒');
    let startTime = Date.now();
    while (Date.now() - startTime < 30000) {
        let x = Math.floor(device.width * 0.5);
        let y1 = Math.floor(device.height * 0.75);
        let y2 = Math.floor(device.height * 0.35);
        swipe(x, y1, x, y2, 600);
        sleep(3500);
    }
    log.info('浏览完成');

    // ---- 步骤 4: 领取红包 ----
    let claimKeywords = ['领取红包', '立即领取', '领取', '开红包'];
    let claimBtn = findLoose(claimKeywords, 1200, log);
    if (claimBtn) {
        _uiHelper.clickWidget(claimBtn);
        log.info('已点击领取红包');
        sleep(1500);
        // 领取后可能有确认弹窗
        _uiHelper.dismissPopups(['确定', '知道了', '开心收下', '关闭'], 2);
    } else {
        log.debug('未找到领取按钮，可能已自动到账或需手动确认');
    }

    return result.success('签到领红包完成');
}

module.exports = { execute: execute };