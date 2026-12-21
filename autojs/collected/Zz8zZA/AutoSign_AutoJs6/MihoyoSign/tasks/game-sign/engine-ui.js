/**
 * 游戏每日福利签到 —— UI 自动化引擎
 * 通过无障碍服务操作米游社 App 完成签到。
 *
 * 流程: 开 App → 关弹窗 → 切分区 → 进签到页 → 签到 → 校验 → 退出
 */

let _uiHelper = require('../ui-helper.js');

/** 各阶段等待时间（毫秒） */
let _TIMING = {
    waitTab: 10000,
    waitSignEntry: 10000,
    waitSignPage: 15000,
    afterClick: 3000,
    pageRender: 3000,
};

/** 签到入口的可文案 */
let _SIGN_ENTRY_KEYWORDS = ['签到福利', '每日签到', '签到'];
/** 已签到状态文案 */
let _ALREADY_SIGNED_KEYWORDS = ['今日已签到', '已签到', '明日再来', '今天已签到', '签到已完成'];
/** 签到成功文案 */
let _SIGN_SUCCESS_KEYWORDS = ['签到成功', '领取成功', '恭喜获得'];

/**
 * 执行 UI 签到
 */
function execute(context) {
    let log = context.log;
    let result = context.result;
    let game = context.params.game;

    log.info('准备通过 UI 自动化为【' + game.name + '】签到');

    // 步骤 1: 前置检查
    let precheck = doPrecheck(context);
    if (precheck) { return precheck; }

    // 步骤 2: 启动 App
    log.info('步骤 1/5: 启动米游社 App');
    context.updateFloaty('[' + game.shortName + '] 步骤 1/5: 启动米游社');
    if (!_uiHelper.ensureAppForeground({ forceRestart: true, timeout: 20000 })) {
        return result.failed('启动米游社 App 失败，请确认已安装并能正常打开');
    }
    _uiHelper.dismissPopups();

    // 步骤 3: 切换分区
    log.info('步骤 2/5: 切换到【' + game.name + '】分区');
    context.updateFloaty('[' + game.shortName + '] 步骤 2/5: 切换分区');
    if (!switchToGameTab(context)) {
        return result.failed('未能切换到【' + game.name + '】分区，'
            + '请确认米游社首页存在该分区（可能需要先在 App 内关注该游戏）');
    }

    // 步骤 4: 进入签到页
    log.info('步骤 3/5: 进入签到福利页面');
    context.updateFloaty('[' + game.shortName + '] 步骤 3/5: 进入签到页');
    if (!enterSignPage(context)) {
        return result.failed('未找到"签到福利"入口，米游社界面可能已改版');
    }

    // 等待签到页状态加载完成（H5 页面渲染较慢）
    log.debug('等待签到状态加载（5 秒）...');
    sleep(5000);

    // 步骤 5: 判断签到状态并签到
    log.info('步骤 4/5: 检查今日签到状态');
    context.updateFloaty('[' + game.shortName + '] 步骤 4/5: 签到中...');
    let signOutcome = performSign(context);

    // 步骤 6: 退回首页
    log.info('步骤 5/5: 退出签到页面');
    context.updateFloaty('[' + game.shortName + '] 步骤 5/5: 退出');
    _uiHelper.pressBack(2, 1200);

    return signOutcome;
}

/**
 * 前置条件检查
 */
function doPrecheck(context) {
    let log = context.log;
    let result = context.result;

    if (!_uiHelper.ensureAccessibility(8000)) {
        log.error('无障碍服务未开启，UI 引擎无法执行');
        return result.failed('无障碍服务未开启，请在系统设置中为 AutoJS6 开启无障碍权限');
    }

    if (!_uiHelper.isMihoyoInstalled()) {
        log.error('未检测到米游社 App');
        return result.failed('未安装米游社 App，UI 引擎无法执行');
    }

    return null;
}

/**
 * 切换到目标游戏的分区 Tab
 *
 * 注意：
 *   1. 米游社首页顶部有一排游戏分区 Tab，必须通过 id 特征匹配顶部 Tab。
 *   2. 切换 Tab 后，内容区 H5 WebView 可能缓存了上一个游戏的内容，
 *      需要等待原游戏内容消失 + 新游戏内容加载完成，再进入签到页。
 *   3. 如果等待超时，尝试滑动触发刷新，再等一次。
 */
function switchToGameTab(context) {
    let log = context.log;
    let game = context.params.game;

    let candidates = [game.uiTabName].concat(game.uiAliases || []);
    let tried = {};

    for (let i = 0; i < candidates.length; i++) {
        let name = candidates[i];
        if (!name || tried[name]) { continue; }
        tried[name] = true;

        log.debug('尝试匹配分区 Tab: ' + name);

        // 查找顶部 Tab（id 特征 mHomeTabItemTvTitle）
        let deadline = Date.now() + (i === 0 ? _TIMING.waitTab : 3000);

        while (Date.now() < deadline) {
            let widgets = text(name).find();
            if (widgets && widgets.length > 0) {
                for (let j = 0; j < widgets.length; j++) {
                    let w = widgets[j];
                    let wid = w.id() ? String(w.id()) : '';
                    if (wid.indexOf('mHomeTabItemTvTitle') >= 0) {
                        // 使用控件自身的 click() 方法（无障碍服务执行）
                        // 不要用坐标 click(x,y)，因为 AutoJS 的坐标点击可能被识别为滑动手势
                        log.debug('点击顶部 Tab 控件');
                        w.click();

                        // 如果文字控件本身不可点击，找它的父容器
                        if (!w.isClickable()) {
                            let parent = w.parent();
                            if (parent && parent.isClickable()) {
                                parent.click();
                            }
                        }
                        log.success('已点击顶部 Tab【' + name + '】');

                        // 等待 Tab 切换动画完成
                        sleep(2000);
                        _uiHelper.dismissPopups();

                        // ---- 等待内容区刷新（清除上一个游戏的缓存） ----
                        log.debug('等待内容区刷新完成...');
                        let refreshDeadline = Date.now() + 10000;

                        while (Date.now() < refreshDeadline) {
                            // 检查当前游戏的内容是否已出现（且坐标有效）
                            let newContentArrived = false;
                            let newEntries = text('签到福利').find();
                            for (let k = 0; k < newEntries.length; k++) {
                                let ne = newEntries[k];
                                let neId = ne.id() ? String(ne.id()) : '';
                                let nx = ne.bounds().centerX();
                                let ny = ne.bounds().centerY();
                                if (neId.indexOf('mHomeTabItemTvTitle') < 0 &&
                                    nx > 0 && ny > 0 && nx <= device.width && ny <= device.height) {
                                    newContentArrived = true;
                                    break;
                                }
                            }
                            if (newContentArrived) {
                                log.debug('内容区已刷新为当前游戏');
                                return true;
                            }
                            sleep(500);
                        }

                        // 超时后继续尝试
                        log.warn('内容区刷新等待超时，继续执行');
                        return true;
                    }
                }
            }
            sleep(500);
        }

        // 兜底：通过坐标区域找 Tab
        try {
            let widgets = text(name).find();
            for (let j = 0; j < widgets.length; j++) {
                let w = widgets[j];
                let bounds = w.bounds();
                if (bounds.centerY() < device.height * 0.15) {
                    let parent = w.parent();
                    if (parent && parent.clickable()) {
                        _uiHelper.clickWidget(parent);
                        log.success('已点击顶部 Tab（坐标区域）【' + name + '】');
                        sleep(4000);
                        _uiHelper.dismissPopups();
                        return true;
                    }
                }
            }
        } catch (e) {}

        log.debug('未找到顶部 Tab 控件: ' + name);
    }

    log.warn('所有候选名称都未能匹配到顶部 Tab: ' + candidates.join('、'));
    return false;
}

/**
 * 获取上一个可能缓存的游戏名称
 * 用于判断内容区是否已从上一个游戏刷新到当前游戏
 */
function getLastGameName(currentGame) {
    // 如果当前是第一个游戏，返回 null
    // 否则根据 constants 里的顺序返回上一个
    let constants = require('../../config/constants.js');
    let allGames = constants.getAllGames();
    for (let i = 0; i < allGames.length; i++) {
        if (allGames[i].key === currentGame.key && i > 0) {
            return allGames[i - 1].shortName;
        }
    }
    return null;
}

/**
 * 进入"签到福利"页面
 */
function enterSignPage(context) {
    let log = context.log;

    for (let i = 0; i < _SIGN_ENTRY_KEYWORDS.length; i++) {
        let keyword = _SIGN_ENTRY_KEYWORDS[i];
        log.debug('尝试查找签到入口: ' + keyword);

        let deadline = Date.now() + (i === 0 ? _TIMING.waitSignEntry : 3000);
        let clicked = false;

        while (Date.now() < deadline) {
            // 遍历所有匹配的控件，找第一个在屏幕内的
            let widgets = text(keyword).find();
            let entry = null;
            if (widgets && widgets.length > 0) {
                for (let j = 0; j < widgets.length; j++) {
                    let bx = widgets[j].bounds().centerX();
                    let by = widgets[j].bounds().centerY();
                    if (bx > 0 && by > 0 && bx <= device.width && by <= device.height) {
                        entry = widgets[j];
                        break;
                    }
                }
            }

            if (entry) {
                // 优先用无障碍 click()，避免坐标点击被识别为滑动
                clicked = _uiHelper.clickWidget(entry);
                if (clicked) {
                    log.info('已点击【' + keyword + '】入口');
                    sleep(_TIMING.pageRender);
                    _uiHelper.dismissPopups();
                    return waitSignPageReady(context);
                }
            }
            sleep(500);
        }

        log.debug('未找到可视区域的签到入口: ' + keyword);
    }

    log.warn('未找到任何签到入口，尝试过的关键词: ' + _SIGN_ENTRY_KEYWORDS.join('、'));
    return false;
}

/**
 * 等待签到页加载完成
 */
function waitSignPageReady(context) {
    let log = context.log;
    let markers = ['累计签到', '签到提醒', '本月漏签', '第1天', '漏签'];
    let deadline = Date.now() + _TIMING.waitSignPage;

    while (Date.now() < deadline) {
        for (let i = 0; i < markers.length; i++) {
            if (_uiHelper.existsText(markers[i], true)) {
                log.debug('签到页已加载，识别到标志文案: ' + markers[i]);
                return true;
            }
        }
        for (let i = 0; i < _ALREADY_SIGNED_KEYWORDS.length; i++) {
            if (_uiHelper.existsText(_ALREADY_SIGNED_KEYWORDS[i], true)) {
                log.debug('签到页已加载，识别到已签到标志');
                return true;
            }
        }
        sleep(1000);
    }

    log.warn('等待签到页加载超时，可能网络较慢或页面结构已变化');
    return true;
}

/**
 * 判断签到状态并执行签到动作
 *
 * 判据逻辑（三要素综合判断是否已签到）：
 *   1. 页面有"今日已签到"等明确文案 → 已签到
 *   2. 累计签到天数 + 漏签天数 == 本月天数 → 已签满，今日已签到
 *   3. 漏签天数为 0，且累计签到天数 >= 今天在月份中的序号 → 今日已签到
 *   4. 以上都不满足 → 执行签到点击
 */
function performSign(context) {
    let log = context.log;
    let result = context.result;
    let game = context.params.game;

    // ---------- 判据 1: 页面明确文案 ----------
    for (let i = 0; i < _ALREADY_SIGNED_KEYWORDS.length; i++) {
        if (_uiHelper.existsText(_ALREADY_SIGNED_KEYWORDS[i], true)) {
            log.info('页面显示【' + _ALREADY_SIGNED_KEYWORDS[i] + '】，今日已完成签到');
            return result.alreadyDone('今日已签到(' + game.shortName + ')');
        }
    }

    // ---------- 读取"累计签到天数"和"漏签天数" ----------
    let signedDays = readSignedDays(context);
    let missedDays = readMissedDays(context);
    let now = new Date();
    let todayDate = now.getDate();            // 今天是本月第几天（1~31）
    let daysInMonth = new Date(now.getFullYear(), now.getMonth() + 1, 0).getDate();

    log.info('本月' + daysInMonth + '天，累计签到' + signedDays + '天，漏签' + missedDays + '天，今天是第' + todayDate + '天');

    // ---------- 判据 2: 累计 + 漏签 >= 今天序号 → 说明今天已签 ----------
    // 例如：本月31天，累计1天，漏签17天，今天是第18天，1+17=18 ≥ 18 → 今日已签
    if (signedDays >= 0 && missedDays >= 0 && (signedDays + missedDays) >= todayDate) {
        log.info('累计' + signedDays + '天 + 漏签' + missedDays + '天 = ' + (signedDays + missedDays)
            + ' ≥ 今天第' + todayDate + '天，今日已签到');
        return result.alreadyDone('今日已签到(' + game.shortName + ')');
    }

    // ---------- 判据 3: 已签满整个月 ----------
    if (signedDays >= 0 && missedDays >= 0 && (signedDays + missedDays) >= daysInMonth) {
        log.info('本月已签满' + daysInMonth + '天，无需签到');
        return result.alreadyDone('本月已签满(' + game.shortName + ')');
    }

    // ---------- 判据 4: 漏签 0 天但累计 < 今天序号 → 今天还没签，执行签到 ----------
    // 注意：如果 signedDays < 0（读取失败），仍然尝试点击签到

    // ---------- 策略 1: 点击"第N天"奖励卡片 ----------
    if (signedDays >= 0) {
        let targetDay = signedDays + 1;
        let dayLabel = '第' + targetDay + '天';
        log.debug('尝试点击今日奖励: ' + dayLabel);

        let dayWidget = _uiHelper.waitForText(dayLabel, { timeout: 5000, contains: true });
        if (dayWidget && _uiHelper.clickWidget(dayWidget)) {
            log.info('已点击【' + dayLabel + '】奖励');
            sleep(_TIMING.afterClick);
            return verifySignResult(context, dayLabel);
        }
        log.debug('未能通过"' + dayLabel + '"完成签到，换用其它策略');
    }

    // ---------- 策略 2: 直接点击签到按钮 ----------
    let buttonKeywords = ['立即签到', '点击签到', '签到'];
    for (let i = 0; i < buttonKeywords.length; i++) {
        let keyword = buttonKeywords[i];
        let button = _uiHelper.waitForText(keyword, { timeout: 3000 });
        if (button && _uiHelper.clickWidget(button)) {
            log.info('已点击签到按钮: ' + keyword);
            sleep(_TIMING.afterClick);
            return verifySignResult(context, keyword);
        }
    }

    log.error('未能找到可点击的签到入口，页面结构可能已变化');
    return result.failed('未找到签到按钮，米游社签到页可能已改版');
}

/**
 * 读取本月已累计签到天数（累计签到N天）
 */
function readSignedDays(context) {
    let log = context.log;

    try {
        let widget = textContains('累计签到').findOnce();
        if (!widget) {
            log.debug('未找到"累计签到"文案');
            return -1;
        }

        // 情况 A: 数字就在本控件文本里，如"累计签到7天"
        let selfText = String(widget.text() || '');
        let selfMatch = selfText.match(/(\d+)\s*天/);
        if (selfMatch) { return parseInt(selfMatch[1], 10); }

        // 情况 B: 数字在父容器的兄弟控件里（米游社常见的拆分布局）
        let parent = widget.parent();
        if (parent) {
            for (let i = 0; i < parent.childCount(); i++) {
                let child = parent.child(i);
                if (!child) { continue; }
                let childText = String(child.text() || '');
                if (/^\d+$/.test(childText.trim())) { return parseInt(childText.trim(), 10); }
                let childMatch = childText.match(/(\d+)\s*天/);
                if (childMatch) { return parseInt(childMatch[1], 10); }
            }
        }

        log.debug('找到"累计签到"文案但未能解析出天数: ' + selfText);
        return -1;
    } catch (e) {
        log.warn('读取累计签到天数时出错: ' + e);
        return -1;
    }
}

/**
 * 读取漏签天数
 *
 * 米游社签到页通常展示"漏签N天"或"本周漏签N天"等文案。
 * 漏签 0 天说明本月至今每天都有签到。
 */
function readMissedDays(context) {
    let log = context.log;

    try {
        // 尝试匹配"漏签"文案
        let widget = textContains('漏签').findOnce();
        if (!widget) {
            // 没有"漏签"文案，可能是已签到页面风格不同
            log.debug('未找到"漏签"文案，按漏签=0处理');
            return 0;
        }

        // 情况 A: 数字在本控件文本里
        let selfText = String(widget.text() || '');
        let selfMatch = selfText.match(/(\d+)\s*天/);
        if (selfMatch) { return parseInt(selfMatch[1], 10); }

        // 情况 B: 纯数字在相邻控件
        let parent = widget.parent();
        if (parent) {
            for (let i = 0; i < parent.childCount(); i++) {
                let child = parent.child(i);
                if (!child) { continue; }
                let childText = String(child.text() || '').trim();
                if (/^\d+$/.test(childText)) { return parseInt(childText, 10); }
                let childMatch = childText.match(/(\d+)\s*天/);
                if (childMatch) { return parseInt(childMatch[1], 10); }
            }
        }

        log.debug('找到"漏签"文案但未能解析出天数: ' + selfText);
        return 0;
    } catch (e) {
        log.warn('读取漏签天数时出错: ' + e);
        return 0;
    }
}

/**
 * 校验签到操作结果
 * 点击后轮询检测页面状态，最多等待 5 秒
 */
function verifySignResult(context, actionHint) {
    let log = context.log;
    let result = context.result;
    let game = context.params.game;

    let deadline = Date.now() + 5000;

    while (Date.now() < deadline) {
        // 情况 1: 验证码
        let captchaKeywords = ['验证', '拖动', '点击下图', '安全验证'];
        for (let i = 0; i < captchaKeywords.length; i++) {
            if (_uiHelper.existsText(captchaKeywords[i], true)) {
                log.warn('检测到验证码页面: ' + captchaKeywords[i]);
                return result.captcha('签到时弹出验证码，需要手动完成验证');
            }
        }

        // 情况 2: 明确的成功提示弹窗
        for (let i = 0; i < _SIGN_SUCCESS_KEYWORDS.length; i++) {
            if (_uiHelper.existsText(_SIGN_SUCCESS_KEYWORDS[i], true)) {
                log.success('检测到成功提示: ' + _SIGN_SUCCESS_KEYWORDS[i]);
                _uiHelper.dismissPopups(['确定', '知道了', '好的', '关闭'], 2);
                return result.success(game.shortName + '签到成功');
            }
        }

        // 情况 3: 页面已变为已签到状态（今天已经签到过，点击后无弹窗）
        for (let i = 0; i < _ALREADY_SIGNED_KEYWORDS.length; i++) {
            if (_uiHelper.existsText(_ALREADY_SIGNED_KEYWORDS[i], true)) {
                log.success('页面已变为已签到状态');
                return result.success(game.shortName + '签到完成');
            }
        }

        sleep(500);
    }

    // 超时后无明确反馈
    log.warn('点击【' + actionHint + '】后 5 秒内未检测到明确反馈，无法确认是否签到成功');
    return result.failed('已执行签到操作但无法确认结果，建议手动检查');
}

module.exports = {
    execute: execute,
};