/**
 * ============================================================
 * 游戏内每日登录 —— UI 自动化引擎
 * ------------------------------------------------------------
 * 流程：
 *   1. 启动游戏 App
 *   2. 等待进入前台后，延时（可配置，默认 15 秒）等待加载
 *   3. 依次点击"进入游戏"按钮（文本检测，找不到则跳过）
 *   4. 延时后点击屏幕 N 次（可配置，默认 5 次，模拟"任意点击"，
 *      用于跳过启动页/公告页等无文本控件的页面）
 *   5. 延时后退出游戏 App
 *
 * 说明：
 *   - 米游社系游戏的启动页、公告页、LOGO 页往往没有任何可访问的
 *     文本/按钮控件，只能通过固定延时 + 屏幕点击来"点击跳过"。
 *   - 所有延时与次数均可在设置界面（游戏内登录参数）中调整。
 * ============================================================
 */

const _uiHelper = require('../ui-helper.js');

/** "进入游戏"按钮的可能文案（各游戏版本不同，依次匹配；找不到时进入屏幕点击流程） */
const _ENTER_KEYWORDS = ['进入游戏', '开始游戏', '開始遊戲', '点击进入', '进入'];

/** 屏幕点击后的缓冲时间（毫秒） */
const _CLICK_BUFFER = 800;

/**
 * 执行游戏内每日登录
 * @param {object} context 调度器构造的上下文
 * @returns {object} 任务结果对象
 */
function execute(context) {
    let log = context.log;
    let result = context.result;
    let game = context.params.game;

    // 读取可配置参数（单位：毫秒 / 次数）
    let startDelay = context.settings.get('gameLoginStartDelay', 15000);
    let clickCount = context.settings.get('gameLoginClickCount', 5);
    let clickInterval = context.settings.get('gameLoginClickInterval', 3000);
    let exitDelay = context.settings.get('gameLoginExitDelay', 15000);

    log.info('准备执行游戏内每日登录: ' + game.name);
    log.debug('参数: 启动延时=' + startDelay + 'ms, 点击次数=' + clickCount
        + ', 点击间隔=' + clickInterval + 'ms, 退出延时=' + exitDelay + 'ms');

    // ---------- 前置检查 ----------
    if (!_uiHelper.ensureAccessibility(8000)) {
        log.error('无障碍服务未开启，无法执行');
        return result.failed('无障碍服务未开启，游戏内登录无法执行');
    }

    if (!isGameInstalled(game)) {
        log.error('未安装游戏: ' + game.name);
        return result.failed('未安装' + game.name + '，无法进行游戏内登录');
    }

    // ---------- 步骤 1: 启动游戏 ----------
    log.info('步骤 1/5: 启动 ' + game.name);
    context.updateFloaty('[' + game.shortName + '] 步骤 1/5: 启动游戏');
    let launched = launchGame(context);
    if (!launched) {
        log.warn('等待游戏前台超时，但继续尝试');
    }

    // ---------- 步骤 2: 延时等待加载 ----------
    log.info('步骤 2/5: 等待游戏加载（' + Math.round(startDelay / 1000) + ' 秒）');
    context.updateFloaty('[' + game.shortName + '] 步骤 2/5: 加载中...');
    sleep(startDelay);

    // ---------- 步骤 3: 先尝试文本按钮"进入游戏" ----------
    log.info('步骤 3/5: 尝试查找"进入游戏"按钮');
    context.updateFloaty('[' + game.shortName + '] 步骤 3/5: 查找进入按钮');
    let clicked = clickEnterButton(context);
    if (clicked) {
        log.info('已通过文本按钮进入游戏，跳过屏幕点击');
        context.updateFloaty('[' + game.shortName + '] 已进入游戏，停留中...');
    } else {
        log.info('未找到文本按钮（启动页通常无控件），改用屏幕点击方式');

        // ---------- 步骤 4: 屏幕点击 N 次 ----------
        log.info('步骤 4/5: 屏幕点击 ' + clickCount + ' 次（间隔 ' + Math.round(clickInterval / 1000) + ' 秒）');
        context.updateFloaty('[' + game.shortName + '] 步骤 4/5: 点击跳过');
        for (let i = 0; i < clickCount; i++) {
            if (i > 0) {
                sleep(clickInterval);
            }
            // 随机在屏幕中部区域点击，模拟真人"点一下跳过"
            let x = Math.floor(device.width * (0.35 + Math.random() * 0.3));
            let y = Math.floor(device.height * (0.5 + Math.random() * 0.2));
            log.debug('第 ' + (i + 1) + '/' + clickCount + ' 次点击: (' + x + ', ' + y + ')');
            click(x, y);
            sleep(_CLICK_BUFFER);
        }
    }

    // ---------- 步骤 5: 停留后退出 ----------
    log.info('步骤 5/5: 停留 ' + Math.round(exitDelay / 1000) + ' 秒后退出游戏');
    context.updateFloaty('[' + game.shortName + '] 步骤 5/5: 停留中...');
    sleep(exitDelay);

    // 游戏切后台仍在运行，forceStop 确保彻底退出
    _uiHelper.closeApp(game.gamePackageName, { forceStop: true });
    log.success('游戏内登录完成');
    return result.success(game.shortName + '游戏内登录完成');
}

/**
 * 检查游戏 App 是否已安装
 * @param {object} game 游戏定义
 * @returns {boolean}
 */
function isGameInstalled(game) {
    try {
        return !!app.getAppName(game.gamePackageName);
    } catch (e) {
        return false;
    }
}

/**
 * 启动游戏 App 并等待进入前台
 * @param {object} context 上下文
 * @returns {boolean} 是否在超时前进入前台
 */
function launchGame(context) {
    let game = context.params.game;
    let log = context.log;

    try {
        // 优先直接启动主 Activity（更精确），否则用包名启动
        if (game.gameLaunchActivity) {
            app.startActivity({
                action: 'android.intent.action.MAIN',
                packageName: game.gamePackageName,
                className: game.gameLaunchActivity,
                flags: ['ACTIVITY_NEW_TASK'],
            });
        } else {
            app.launchPackage(game.gamePackageName);
        }

        // 等待游戏进入前台
        let deadline = Date.now() + 20000;
        while (Date.now() < deadline) {
            try {
                if (currentPackage() === game.gamePackageName) {
                    log.debug('游戏已进入前台');
                    sleep(2000); // 等待首屏渲染
                    return true;
                }
            } catch (e) {}
            sleep(500);
        }
        log.warn('等待游戏前台超时');
        return false;
    } catch (e) {
        log.error('启动游戏异常: ' + e);
        return false;
    }
}

/**
 * 依次尝试点击"进入游戏"按钮
 * 找到并点击后返回 true，找不到返回 false
 * @param {object} context 上下文
 * @returns {boolean}
 */
function clickEnterButton(context) {
    for (let i = 0; i < _ENTER_KEYWORDS.length; i++) {
        let keyword = _ENTER_KEYWORDS[i];
        let btn = _uiHelper.waitForText(keyword, { timeout: 1200, contains: true });
        if (btn && _uiHelper.clickWidget(btn)) {
            context.log.info('已点击进入游戏按钮: ' + keyword);
            return true;
        }
    }
    return false;
}

module.exports = {
    execute: execute,
};