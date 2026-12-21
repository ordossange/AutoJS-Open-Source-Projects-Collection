/**
 * ============================================================
 * 小米社区签到 —— UI 自动化引擎
 * ------------------------------------------------------------
 * 流程：
 *   1. 启动小米社区 App
 *   2. 浏览帖子（进入帖子详情页，滑动 90 秒）
 *   3. 返回首页 → 进入签到页 → 点击"立即签到"
 *   4. 在签到页底部找"拔萝卜"入口 → 进入停留 10 秒
 *   5. 退出小米社区 App
 *   6. 打开微信 → 进入小程序签到
 *
 * 注意：浏览帖子、每日签到、拔萝卜都在同一个 App 会话中完成，
 * 不重复开关 App。
 * ============================================================
 */

const _uiHelper = require('../ui-helper.js');
const _constants = require('../../config/constants.js');
const _yolo = require('../../core/yolo-util.js');

const _TIMING = {
    waitLaunch: 15000,
    afterClick: 2000,
    waitSignPage: 15000,
};

const _ALREADY_SIGNED = ['已签到', '已打卡', '今日已签到'];
const _SUCCESS_KEYWORDS = ['签到成功', '领取成功', '查看金币详情', '前往金币商城'];
const _CAPTCHA_KEYWORDS = ['验证', '请在下图依次点击', '拖动'];

/**
 * 执行小米社区签到（含完整流程）
 */
function execute(context) {
    let log = context.log;
    let result = context.result;
    let appDef = context.params.app;
    let subType = context.params.subType || 'daily';

    let subName = getSubName(subType);
    log.info('准备执行【' + appDef.name + ' - ' + subName + '】');

    if (!_uiHelper.ensureAccessibility(8000)) {
        return result.failed('无障碍服务未开启');
    }

    // ---------- 浏览帖子（独立流程，不需要进入签到页） ----------
    if (subType === 'browse') {
        return doBrowsePosts(context);
    }

    // ---------- 微信小程序签到（独立流程，切换到微信） ----------
    if (subType === 'wx_mini') {
        return doWxMiniSign(context);
    }

    // ---------- 每日签到 & 拔萝卜 & 微信签到（需要进入签到页） ----------
    // 但如果是拔萝卜或微信签到，且当前已在小米社区前台，跳过启动步骤
    let skipLaunch = false;
    try {
        if ((subType === 'carrot' || subType === 'wx_mini') && currentPackage() === appDef.packageName) {
            skipLaunch = true;
            log.debug('已在小米社区中，跳过启动步骤');
        }
    } catch (e) {}

    if (!skipLaunch) {
        // 步骤 1: 启动 App
        log.info('步骤 1/4: 启动' + appDef.name);
        context.updateFloaty('[' + appDef.shortName + '] 启动App');
        if (!launchApp(context)) {
            return result.failed('启动' + appDef.name + '失败');
        }
    }

    // 步骤 2: 进入签到页（如果已在签到页则跳过）
    if (!isOnSignPage()) {
        log.info('步骤 2/4: 进入签到页');
        context.updateFloaty('[' + appDef.shortName + '] 进入签到页');
        if (!skipLaunch) {
            _uiHelper.dismissPopups(appDef.popupKeywords, 3);
            resetToIndex(context);
        }
        enterSignPage(context);
    } else {
        log.debug('已在签到页，跳过进入步骤');
    }

    // 步骤 3: 执行子任务
    log.info('步骤 3/4: ' + subName);
    context.updateFloaty('[' + appDef.shortName + '] ' + subName);

    if (subType === 'daily') {
        let signResult = doDailySign(context);

        // 检测验证码
        if (handleCaptchaIfNeeded(context)) {
            sleep(_TIMING.afterClick);
            let v = verifyResult(context);
            if (v) { return v; }
        }
        if (signResult) { return signResult; }
        // 未完成时必须按失败返回，否则会被记为今日已完成、当天不再重试
        return result.failed(appDef.shortName + '每日签到未完成（未找到签到按钮）');
    }

    if (subType === 'carrot') {
        let carrotResult = doCarrotSign(context);
        if (carrotResult) { return carrotResult; }
        return result.failed(appDef.shortName + '拔萝卜未完成（未找到入口）');
    }

    // browse / wx_mini 已提前 return，daily / carrot 也在上方 return；
    // 走到这里说明是未知的子功能类型
    return result.notSupported('未知子功能: ' + subType);
}

/** 获取子功能显示名称 */
function getSubName(type) {
    let names = {
        browse: '浏览帖子',
        daily: '每日签到',
        carrot: '拔萝卜',
        wx_mini: '微信小程序签到',
    };
    return names[type] || '签到';
}

/** 检查 App 是否安装 */
function isAppInstalled(appDef) {
    try { return !!app.getAppName(appDef.packageName); }
    catch (e) { return false; }
}

/** 启动 App */
function launchApp(context) {
    let appDef = context.params.app;
    let log = context.log;
    try {
        if (appDef.mainActivity) {
            app.startActivity({
                action: 'android.intent.action.MAIN',
                packageName: appDef.packageName,
                className: appDef.mainActivity,
                flags: ['ACTIVITY_NEW_TASK'],
            });
        } else {
            app.launchPackage(appDef.packageName);
        }
        let deadline = Date.now() + _TIMING.waitLaunch;
        while (Date.now() < deadline) {
            try {
                if (currentPackage() === appDef.packageName) {
                    log.debug('App 已进入前台');
                    sleep(2000);
                    return true;
                }
            } catch (e) {}
            sleep(500);
        }
        log.warn('等待前台超时');
        return false;
    } catch (e) {
        log.error('启动异常: ' + e);
        return false;
    }
}

/** 判断是否在论坛首页 */
function isAtForumIndex() {
    try {
        return text('论坛').exists() && text('官方').exists() &&
            text('消息').exists() && text('我的').exists();
    } catch (e) { return false; }
}

/** 重置到论坛首页 */
function resetToIndex(context) {
    let log = context.log;
    if (isAtForumIndex()) { log.debug('已在论坛首页'); return; }
    for (let i = 0; i < 8; i++) {
        if (isAtForumIndex()) { log.debug('已重置到论坛首页'); return; }
        try {
            let img = className('android.widget.ImageView').desc('返回').findOne(500);
            if (img && img.isClickable()) { img.click(); sleep(600); continue; }
        } catch (e) {}
        try {
            let c = content('返回').findOne(500);
            if (c && c.isClickable()) { c.click(); sleep(600); continue; }
        } catch (e) {}
        try {
            let c = content('后退').findOne(500);
            if (c && c.isClickable()) { c.click(); sleep(600); continue; }
        } catch (e) {}
        back(); sleep(800);
    }
    if (!isAtForumIndex()) {
        try {
            let ft = text('论坛').findOne(2000);
            if (ft && ft.bounds().centerY() > 0) { _uiHelper.clickWidget(ft); sleep(1500); }
        } catch (e) {}
    }
}

/** 判断当前是否在签到页 */
function isOnSignPage() {
    try {
        return text('今天').exists() && text('签到').exists();
    } catch (e) { return false; }
}

/** 进入签到页 */
function enterSignPage(context) {
    let log = context.log;
    try {
        let entry = className('android.widget.ImageView').desc('签到').findOne(3000);
        if (entry) {
            let bx = entry.bounds().centerX();
            let by = entry.bounds().centerY();
            log.info('点击签到入口图片，坐标(' + bx + ', ' + by + ')');
            click(bx, by);
            sleep(3000);
            log.info('签到页已进入');
            return true;
        } else {
            log.debug('未找到 ImageView 签到入口');
        }
    } catch (e) {
        log.debug('点击签到入口失败: ' + e.message);
    }
    try {
        let entry = content('签到').findOne(2000);
        if (entry && entry.bounds().centerY() > 0) {
            log.info('通过 content 进入签到页');
            click(entry.bounds().centerX(), entry.bounds().centerY());
            sleep(3000);
            return true;
        }
    } catch (e) {}
    log.warn('未找到签到入口，继续执行');
    return true;
}

// ============================================================
// 浏览帖子
// ============================================================
function doBrowsePosts(context) {
    let log = context.log;
    let result = context.result;
    let appDef = context.params.app;

    log.info('开始浏览帖子');

    // 启动 App
    if (!launchApp(context)) {
        return result.failed('启动' + appDef.name + '失败');
    }
    _uiHelper.dismissPopups(appDef.popupKeywords, 3);
    resetToIndex(context);

    // 在首页找一个帖子点击进入
    let entered = false;
    try {
        // 尝试点击首页中间区域的帖子卡片
        click(device.width * 0.5, device.height * 0.45);
        sleep(2000);
        // 检查是否进入了帖子（页面内容变化）
        try {
            if (textContains('回复').exists() || textContains('评论').exists() ||
                desc('返回').exists()) {
                entered = true;
            }
        } catch (e) {}
    } catch (e) {}

    if (!entered) {
        // 找"推荐"或"热门"等文本点击
        let targets = ['推荐', '热门', '最新'];
        for (let i = 0; i < targets.length; i++) {
            try {
                let t = text(targets[i]).findOne(1000);
                if (t) { _uiHelper.clickWidget(t); sleep(2000); entered = true; break; }
            } catch (e) {}
        }
    }

    if (!entered) {
        // 兜底：点击屏幕中上部
        click(device.width * 0.5, device.height * 0.35);
        sleep(2000);
    }

    // 进入帖子后滑动浏览 90 秒
    log.info('进入帖子详情，开始滑动浏览（20 秒）');
    let startTime = Date.now();
    while (Date.now() - startTime < 20000) {
        let x = Math.floor(device.width * 0.5);
        let y1 = Math.floor(device.height * 0.7);
        let y2 = Math.floor(device.height * 0.3);
        swipe(x, y1, x, y2, 500);
        sleep(3000 + Math.floor(Math.random() * 2000));
    }
    log.info('帖子浏览完成');

    // 返回首页，不退出 App
    for (let i = 0; i < 5; i++) {
        if (isAtForumIndex()) { break; }
        try {
            let backBtn = className('android.widget.ImageView').desc('返回').findOne(500);
            if (backBtn) { backBtn.click(); sleep(500); continue; }
        } catch (e) {}
        back(); sleep(800);
    }
    log.info('已返回首页，继续下一个任务');
    return result.success('浏览帖子完成');
}

/**
 * 查找"立即签到"按钮（text 优先，content 兜底）
 * @returns {object|null} 可点击的按钮控件
 */
function findSignButton(context) {
    let log = context.log;
    let keywords = ['立即签到', '今日签到'];
    for (let i = 0; i < keywords.length; i++) {
        try {
            let btn = text(keywords[i]).findOne(3000);
            if (btn && btn.isClickable() && btn.bounds().centerY() > 0) {
                log.info('找到文本按钮: ' + keywords[i]);
                return btn;
            }
        } catch (e) {}
    }
    for (let i = 0; i < keywords.length; i++) {
        try {
            let btn = content(keywords[i]).findOne(3000);
            if (btn && btn.isClickable() && btn.bounds().centerY() > 0) {
                log.info('通过 content 找到按钮: ' + keywords[i]);
                return btn;
            }
        } catch (e) {}
    }
    return null;
}

/**
 * 把当前页面向上滑动回顶部（手势从屏幕上部往下）
 */
function scrollToTop() {
    for (let s = 0; s < 6; s++) {
        swipe(Math.floor(device.width * 0.5), Math.floor(device.height * 0.3),
            Math.floor(device.width * 0.5), Math.floor(device.height * 0.75), 400);
        sleep(400);
    }
}

// ============================================================
// 每日签到
// ============================================================
function doDailySign(context) {
    let log = context.log;
    let result = context.result;
    let appDef = context.params.app;

    // 检查是否已签到
    for (let i = 0; i < _ALREADY_SIGNED.length; i++) {
        if (_uiHelper.existsText(_ALREADY_SIGNED[i], true)) {
            log.info('已签到，无需重复操作');
            return result.alreadyDone('今日已签到(' + appDef.shortName + ')');
        }
    }

    // 查找"立即签到"按钮
    let signBtn = findSignButton(context);
    if (!signBtn) {
        // 前置子任务（如拔萝卜）可能已把签到页滑到底部，滑回顶部后重试
        log.info('未找到签到按钮，尝试滑回页面顶部后重试');
        scrollToTop();
        signBtn = findSignButton(context);
    }

    if (signBtn) {
        _uiHelper.clickWidget(signBtn);
        log.info('已点击签到按钮');
        sleep(_TIMING.afterClick);

        // 检查是否出现验证码或成功
        let deadline = Date.now() + 5000;
        while (Date.now() < deadline) {
            for (let i = 0; i < _CAPTCHA_KEYWORDS.length; i++) {
                if (_uiHelper.existsText(_CAPTCHA_KEYWORDS[i], true)) {
                    log.info('检测到验证码'); return null;
                }
            }
            for (let i = 0; i < _SUCCESS_KEYWORDS.length; i++) {
                if (_uiHelper.existsText(_SUCCESS_KEYWORDS[i], true)) {
                    log.success('签到成功: ' + _SUCCESS_KEYWORDS[i]);
                    _uiHelper.dismissPopups(['确定', '知道了', '关闭'], 2);
                    return result.success(appDef.shortName + '签到成功');
                }
            }
            sleep(500);
        }
        return null;
    }

    log.warn('未找到"立即签到"按钮');
    return null;
}

// ============================================================
// 拔萝卜（在签到页最底部，不检查已签到状态）
// ============================================================
function doCarrotSign(context) {
    let log = context.log;
    let result = context.result;
    let appDef = context.params.app;

    // 在签到页向下滑动到底部，找"拔萝卜"或"去看看"
    log.info('在签到页底部查找拔萝卜入口');
    for (let s = 0; s < 5; s++) {
        swipe(device.width * 0.5, device.height * 0.7, device.width * 0.5, device.height * 0.2, 500);
        sleep(500);
    }

    let keywords = ['拔萝卜', '去看看'];
    for (let i = 0; i < keywords.length; i++) {
        try {
            let btn = textContains(keywords[i]).findOne(3000);
            if (!btn) { btn = contentContains(keywords[i]).findOne(3000); }
            if (btn && btn.isClickable() && btn.bounds().centerY() > 0) {
                _uiHelper.clickWidget(btn);
                log.info('已点击: ' + keywords[i]);
                sleep(2000);

                // 进入后停留 3 秒
                log.info('拔萝卜活动页面，停留 3 秒');
                sleep(3000);
                // 返回签到页
                back();
                sleep(1000);
                return result.success('拔萝卜完成');
            }
        } catch (e) {}
    }

    log.warn('未找到拔萝卜入口');
    return null;
}

// ============================================================
// 微信小程序签到（从签到页点击"去微信"直接进入小程序）
// ============================================================
function doWxMiniSign(context) {
    let log = context.log;
    let result = context.result;
    let wechatPkg = 'com.tencent.mm';

    try {
        if (!app.getAppName(wechatPkg)) {
            log.warn('微信未安装');
            return null;
        }
    } catch (e) {
        log.warn('微信未安装');
        return null;
    }

    log.info('开始微信小程序签到');

    // 启动小米社区并进入签到页
    if (!launchApp(context)) {
        log.warn('启动小米社区失败');
    }
    _uiHelper.dismissPopups(['我知道了', '取消', '关闭'], 3);
    resetToIndex(context);
    enterSignPage(context);

    // 在签到页找"去微信"按钮并点击
    try {
        let btn = content('去微信').findOne(3000);
        if (!btn) { btn = text('去微信').findOne(3000); }
        if (btn) {
            log.info('找到"去微信"按钮，点击进入小程序');
            _uiHelper.clickWidget(btn);
            sleep(3000);
        } else {
            log.warn('未找到"去微信"按钮');
            return null;
        }
    } catch (e) {
        log.warn('点击去微信失败: ' + e.message);
        return null;
    }

    // 等待微信小程序打开
    log.info('等待微信小程序打开');
    let deadline = Date.now() + 20000;
    let inWechat = false;
    while (Date.now() < deadline) {
        try {
            if (currentPackage() === wechatPkg) {
                inWechat = true;
                log.info('微信小程序已打开');
                break;
            }
        } catch (e) {}
        sleep(1000);
    }

    if (!inWechat) {
        log.warn('微信小程序打开失败');
        return null;
    }

    // 在小程序内等待加载并签到
    sleep(5000);
    try {
        let signBtn = text('签到').findOne(3000);
        if (signBtn && signBtn.isClickable()) {
            _uiHelper.clickWidget(signBtn);
            log.info('在小程序中点击签到');
            sleep(3000);
        } else {
            log.info('未找到小程序内的签到按钮，可能已签到');
        }
    } catch (e) {
        log.debug('小程序内签到失败: ' + e.message);
    }

    sleep(3000);
    log.info('微信小程序签到完成');
    return result.success('微信小程序签到完成');
}

// ============================================================
// 验证码处理
// ============================================================
function handleCaptchaIfNeeded(context) {
    let log = context.log;
    let appDef = context.params.app;

    let isCaptcha = false;
    for (let i = 0; i < _CAPTCHA_KEYWORDS.length; i++) {
        if (_uiHelper.existsText(_CAPTCHA_KEYWORDS[i], true)) {
            isCaptcha = true;
            log.info('检测到验证码: ' + _CAPTCHA_KEYWORDS[i]);
            break;
        }
    }
    if (!isCaptcha) { return false; }

    if (_yolo.isAvailable()) {
        log.info('YOLO 可用，自动识别验证码');
        context.updateFloaty('[' + appDef.shortName + '] 验证码识别中...');
        if (_yolo.init()) {
            try {
                if (!requestScreenCapture()) { throw new Error('截图权限失败'); }
            } catch (e) {
                log.warn('截图权限失败: ' + e.message);
                _yolo.waitForUser('请手动完成验证码验证', 120000);
                return true;
            }
            let capture = captureScreen();
            if (capture) {
                let results = _yolo.detect(capture);
                if (results && results.length > 0) {
                    log.info('YOLO 识别到 ' + results.length + ' 个元素');
                    _yolo.clickResults(results);
                    try { capture.recycle(); } catch (e) {}
                    return true;
                }
                try { capture.recycle(); } catch (e) {}
            }
        }
    }

    log.info('YOLO 不可用，进入手动模式');
    context.updateFloaty('[' + appDef.shortName + '] 请手动完成验证');
    _yolo.waitForUser('请手动完成验证码验证', 120000);
    return true;
}

function verifyResult(context) {
    let log = context.log;
    let result = context.result;
    let appDef = context.params.app;

    for (let i = 0; i < _SUCCESS_KEYWORDS.length; i++) {
        if (_uiHelper.existsText(_SUCCESS_KEYWORDS[i], true)) {
            log.success('签到成功: ' + _SUCCESS_KEYWORDS[i]);
            _uiHelper.dismissPopups(['确定', '知道了', '关闭'], 2);
            return result.success(appDef.shortName + '签到成功');
        }
    }
    for (let i = 0; i < _ALREADY_SIGNED.length; i++) {
        if (_uiHelper.existsText(_ALREADY_SIGNED[i], true)) {
            log.success('已签到');
            return result.success(appDef.shortName + '签到完成');
        }
    }
    return null;
}

module.exports = { execute: execute };