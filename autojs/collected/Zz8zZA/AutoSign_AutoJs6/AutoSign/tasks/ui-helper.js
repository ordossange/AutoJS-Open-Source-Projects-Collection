/**
 * ============================================================
 * UI 自动化辅助模块
 * ------------------------------------------------------------
 * 封装 UI 引擎共用的基础操作：无障碍权限检查、App 启动与前台判断、
 * 控件等待与点击、弹窗关闭等。
 * ============================================================
 */

let _logger = require('../core/logger.js');
let _log = _logger.tag('UI助手');

/** 默认 App 包名（通用版本，不绑定特定 App） */
let _DEFAULT_PACKAGE = '';
/** 默认 App 主界面 Activity */
let _DEFAULT_MAIN_ACTIVITY = '';

/**
 * 常见干扰弹窗的文案特征
 */
let _POPUP_PATTERNS = [
    '我知道了', '知道了', '下次再说', '暂不更新',
    '以后再说', '取消', '跳过', '关闭',
];

/**
 * 检查并确保无障碍服务已开启
 */
function ensureAccessibility(waitMillis) {
    let timeout = waitMillis === undefined ? 5000 : waitMillis;

    if (auto.service) {
        _log.debug('无障碍服务已开启');
        return true;
    }

    _log.warn('无障碍服务未开启，UI 引擎无法工作');
    if (timeout <= 0) { return false; }

    _log.info('正在尝试跳转到无障碍设置页面，请手动开启后返回');
    try {
        toastLog('请开启 AutoJS 的无障碍服务');
        auto.waitFor();
        _log.success('无障碍服务已开启');
        return true;
    } catch (e) {
        _log.error('等待无障碍服务开启失败: ' + e);
        return false;
    }
}

/**
 * 判断某个 App 当前是否在前台
 */
function isAppForeground(packageName) {
    let target = packageName || _DEFAULT_PACKAGE;
    try {
        return currentPackage() === target;
    } catch (e) {
        _log.warn('获取当前前台应用失败: ' + e);
        return false;
    }
}

/**
 * 确保目标 App 处于前台
 */
function ensureAppForeground(options) {
    options = options || {};
    let packageName = options.packageName || _DEFAULT_PACKAGE;
    let timeout = options.timeout || 15000;

    if (!options.forceRestart && isAppForeground(packageName)) {
        _log.debug('App 已在前台，无需重新启动');
        return true;
    }

    if (options.forceRestart) {
        _log.info('强制重启 App 到首页');
        try {
            app.startActivity({
                action: 'android.intent.action.MAIN',
                packageName: packageName,
                className: _DEFAULT_MAIN_ACTIVITY,
                flags: ['ACTIVITY_NEW_TASK', 'ACTIVITY_CLEAR_TOP'],
            });
        } catch (e) {
            _log.warn('通过 Activity 启动失败，改用包名启动: ' + e);
            app.launchPackage(packageName);
        }
    } else {
        _log.info('启动 App: ' + packageName);
        let launched = app.launchPackage(packageName);
        if (!launched) {
            _log.error('启动 App 失败，请确认已安装');
            return false;
        }
    }

    let deadline = Date.now() + timeout;
    while (Date.now() < deadline) {
        if (isAppForeground(packageName)) {
            _log.debug('App 已进入前台');
            sleep(2000);
            return true;
        }
        sleep(500);
    }

    _log.error('等待 App 进入前台超时');
    return false;
}

/**
 * 关闭当前页面上的干扰弹窗
 */
function dismissPopups(patterns, rounds) {
    let targets = patterns && patterns.length > 0 ? patterns : _POPUP_PATTERNS;
    let maxRounds = rounds || 3;
    let closed = 0;

    for (let round = 0; round < maxRounds; round++) {
        let foundInThisRound = false;

        for (let i = 0; i < targets.length; i++) {
            let keyword = targets[i];
            try {
                let widget = text(keyword).findOnce();
                if (widget) {
                    _log.debug('关闭弹窗按钮: ' + keyword);
                    clickWidget(widget);
                    closed++;
                    foundInThisRound = true;
                    sleep(800);
                }
            } catch (e) {
                _log.debug('查找弹窗按钮 [' + keyword + '] 时出错: ' + e);
            }
        }

        if (!foundInThisRound) { break; }
    }

    if (closed > 0) { _log.info('共关闭了 ' + closed + ' 个弹窗'); }
    return closed;
}

/**
 * 点击一个控件（优先点控件自身，不可点击则向上找可点击的父容器，最后坐标兜底）
 */
function clickWidget(widget) {
    if (!widget) { return false; }
    try {
        if (widget.clickable()) { return widget.click(); }

        let parent = widget.parent();
        let depth = 0;
        while (parent && depth < 5) {
            if (parent.clickable()) {
                _log.debug('控件本身不可点击，已点击其可点击的父容器');
                return parent.click();
            }
            parent = parent.parent();
            depth++;
        }

        let bounds = widget.bounds();
        _log.debug('未找到可点击容器，改用坐标点击: (' + bounds.centerX() + ', ' + bounds.centerY() + ')');
        return click(bounds.centerX(), bounds.centerY());
    } catch (e) {
        _log.warn('点击控件失败: ' + e);
        return false;
    }
}

/**
 * 等待指定文本的控件出现
 */
function waitForText(keyword, options) {
    options = options || {};
    let timeout = options.timeout || 10000;
    let deadline = Date.now() + timeout;

    _log.debug('等待控件出现: ' + keyword + ' (最多 ' + timeout + ' 毫秒)');

    while (Date.now() < deadline) {
        try {
            let widget = options.contains
                ? textContains(keyword).findOnce()
                : text(keyword).findOnce();
            if (widget) {
                _log.debug('已找到控件: ' + keyword);
                return widget;
            }
        } catch (e) {
            _log.debug('查找控件时出错: ' + e);
        }
        sleep(500);
    }

    _log.warn('等待控件超时，未找到: ' + keyword);
    return null;
}

/**
 * 等待并点击指定文本的控件
 */
function waitAndClick(keyword, options) {
    options = options || {};
    let widget = waitForText(keyword, options);
    if (!widget) { return false; }
    let clicked = clickWidget(widget);
    if (clicked) {
        _log.info('已点击: ' + keyword);
        sleep(options.afterClickDelay === undefined ? 2000 : options.afterClickDelay);
    }
    return clicked;
}

/**
 * 判断页面上是否存在指定文本
 */
function existsText(keyword, contains) {
    try {
        return contains ? textContains(keyword).exists() : text(keyword).exists();
    } catch (e) {
        _log.debug('判断文本存在性时出错: ' + e);
        return false;
    }
}

/**
 * 连续按返回键
 */
function pressBack(times, interval) {
    let count = times || 1;
    let gap = interval === undefined ? 1000 : interval;
    for (let i = 0; i < count; i++) {
        back();
        sleep(gap);
    }
    _log.debug('已按下返回键 ' + count + ' 次');
}

/**
 * 关闭目标 App
 */
function closeApp(packageName) {
    let target = packageName || _DEFAULT_PACKAGE;
    try {
        for (let i = 0; i < 5 && isAppForeground(target); i++) {
            back();
            sleep(800);
        }
        if (isAppForeground(target)) {
            _log.debug('返回键未能退出 App，改用 Home 键');
            home();
        }
        _log.info('已退出 App');
    } catch (e) {
        _log.warn('关闭 App 失败: ' + e);
    }
}

/**
 * 检查米游社 App 是否已安装
 */
function isAppInstalled(packageName) {
    try {
        return !!app.getAppName(packageName);
    } catch (e) {
        return false;
    }
}

/**
 * 向下滑动屏幕
 */
function swipeDown(distanceRatio, duration) {
    let ratio = distanceRatio === undefined ? 0.5 : distanceRatio;
    let time = duration || 600;
    let centerX = Math.floor(device.width / 2);
    let startY = Math.floor(device.height * 0.7);
    let endY = Math.floor(startY - device.height * ratio);
    swipe(centerX, startY, centerX, endY, time);
    sleep(1000);
}

module.exports = {
    DEFAULT_PACKAGE: _DEFAULT_PACKAGE,
    DEFAULT_MAIN_ACTIVITY: _DEFAULT_MAIN_ACTIVITY,
    POPUP_PATTERNS: _POPUP_PATTERNS,

    ensureAccessibility: ensureAccessibility,
    isAppForeground: isAppForeground,
    ensureAppForeground: ensureAppForeground,
    isAppInstalled: isAppInstalled,

    dismissPopups: dismissPopups,
    clickWidget: clickWidget,
    waitForText: waitForText,
    waitAndClick: waitAndClick,
    existsText: existsText,
    pressBack: pressBack,
    closeApp: closeApp,
    swipeDown: swipeDown,
};