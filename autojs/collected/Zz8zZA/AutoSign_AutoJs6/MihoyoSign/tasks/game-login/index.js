/**
 * ============================================================
 * 游戏内每日登录 —— 任务定义
 * ------------------------------------------------------------
 * 打开游戏 App -> 点击"进入游戏" -> 进入主界面停留 -> 退出。
 * 各游戏共用同一套 UI 实现，通过 createTask(gameKey) 区分。
 *
 * 新增/调整游戏包名：只需修改 config/constants.js 中对应游戏的
 * gamePackageName / gameLaunchActivity，无需改动本文件。
 * ============================================================
 */

const _constants = require('../../config/constants.js');
const _logger = require('../../core/logger.js');
const _uiEngine = require('./engine-ui.js');

const _log = _logger.tag('游戏内登录');

/**
 * 创建"游戏内每日登录"任务
 * @param {string} gameKey 游戏标识，对应 constants.GAMES 的键名
 * @returns {object|null} 任务定义对象
 */
function createTask(gameKey) {
    const game = _constants.getGame(gameKey);
    if (!game) {
        _log.error('未找到游戏定义: ' + gameKey + ', 请检查 config/constants.js');
        return null;
    }

    return {
        id: game.taskIdGLog,
        name: game.shortName + '游戏内登录',
        description: '打开' + game.name + '进入主界面完成每日登录',
        group: '游戏内每日登录',

        params: {
            gameKey: gameKey,
            game: game,
        },

        engines: {
            ui: function (context) {
                return _uiEngine.execute(context);
            },
        },
    };
}

module.exports = {
    createTask: createTask,
};