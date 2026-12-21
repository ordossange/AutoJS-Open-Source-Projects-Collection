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

/** 米游社 App 的包名 */
let _MIHOYO_PACKAGE = 'com.mihoyo.hyperion';
/** 米游社 App 的主界面 Activity */
let _MIHOYO_MAIN_ACTIVITY = 'com.mihoyo.hyperion.main.HyperionMainActivity';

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
    let target = packageName || _MIHOYO_PACKAGE;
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
    let packageName = options.packageName || _MIHOYO_PACKAGE;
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
                className: _MIHOYO_MAIN_ACTIVITY,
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
            _log.error('启动 App 失败，请确认已安装米游社');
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
        let cx = bounds.centerX();
        let cy = bounds.centerY();
        // 坐标有效性检查：如果坐标不在屏幕内，尝试用无障碍点击
        if (cx <= 0 || cy <= 0 || cx > device.width || cy > device.height) {
            _log.debug('控件坐标无效(' + cx + ', ' + cy + ')，尝试直接调 click()');
            try { return widget.click(); } catch (e2) {}
            try {
                let p = widget.parent();
                while (p) {
                    if (p.clickable()) { return p.click(); }
                    p = p.parent();
                }
            } catch (e2) {}
            return false;
        }
        _log.debug('未找到可点击容器，改用坐标点击: (' + cx + ', ' + cy + ')');
        return click(cx, cy);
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
    let timeout = options.timeout || 5000;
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
 * 先按返回键尝试退出，如果不行则用 Home 键 + 强杀
 * @param {string} packageName 包名
 * @param {object} [options] forceStop 为 true 时无论是否已切到后台都强制结束进程
 *                           （游戏 App 切后台仍在运行，必须 force-stop 才算退出）
 */
function closeApp(packageName, options) {
    let target = packageName || _MIHOYO_PACKAGE;
    options = options || {};
    try {
        // 先尝试返回键退出
        for (let i = 0; i < 6; i++) {
            if (!isAppForeground(target)) {
                _log.info('已退出 App');
                if (options.forceStop) { doForceStop(target); }
                return;
            }
            back();
            sleep(500);
        }
        // 还没退出则用 Home 键
        if (isAppForeground(target)) {
            _log.debug('返回键未能退出，改用 Home 键');
            home();
            sleep(500);
        }
        // forceStop 模式下即使已切到后台也要结束进程，避免 App 留在后台运行
        if (options.forceStop || isAppForeground(target)) {
            doForceStop(target);
        }
        _log.info('已退出 App');
    } catch (e) {
        _log.warn('关闭 App 失败: ' + e);
    }
}

/**
 * 强制结束指定 App 进程
 */
function doForceStop(packageName) {
    try {
        _log.debug('force-stop: ' + packageName);
        shell('am force-stop ' + packageName, true);
        sleep(500);
    } catch (e) {
        _log.warn('force-stop 失败: ' + e);
    }
}

/**
 * 检查米游社 App 是否已安装
 */
function isMihoyoInstalled() {
    try {
        return !!app.getAppName(_MIHOYO_PACKAGE);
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
    MIHOYO_PACKAGE: _MIHOYO_PACKAGE,
    MIHOYO_MAIN_ACTIVITY: _MIHOYO_MAIN_ACTIVITY,
    POPUP_PATTERNS: _POPUP_PATTERNS,

    ensureAccessibility: ensureAccessibility,
    isAppForeground: isAppForeground,
    ensureAppForeground: ensureAppForeground,
    isMihoyoInstalled: isMihoyoInstalled,

    dismissPopups: dismissPopups,
    clickWidget: clickWidget,
    waitForText: waitForText,
    waitAndClick: waitAndClick,
    existsText: existsText,
    pressBack: pressBack,
    closeApp: closeApp,
    swipeDown: swipeDown,
};