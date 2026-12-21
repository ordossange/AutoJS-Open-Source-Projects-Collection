/**
 * 游戏每日福利签到 —— 任务定义
 * 原神 / 星穹铁道 / 绝区零 / 崩坏3 共用同一套 UI 签到实现，
 * 通过 createTask(gameKey) 生成不同游戏的任务实例。
 */

let _logger = require('../../core/logger.js');
let _uiEngine = require('./engine-ui.js');
let _log = _logger.tag('游戏签到');

function createTask(gameKey) {
    let constants = require('../../config/constants.js');
    let game = constants.getGame(gameKey);
    if (!game) {
        _log.error('未找到游戏定义: ' + gameKey + '，请检查 config/constants.js');
        return null;
    }

    return {
        id: game.taskId,
        name: game.shortName + '签到',
        description: '领取' + game.name + '每日登录奖励',
        group: '游戏每日签到',
        params: { gameKey: gameKey, game: game },
        engines: {
            ui: function (context) { return _uiEngine.execute(context); },
        },
    };
}

module.exports = {
    createTask: createTask,
};