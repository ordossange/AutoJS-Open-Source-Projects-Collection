/**
 * ============================================================
 * 淘宝淘金币签到 —— 任务定义
 * ------------------------------------------------------------
 * 子功能：
 *   coin      : 淘金币签到领金币
 *   88vip     : 88VIP 每日签到
 *   sign      : 淘宝每日签到
 * ============================================================
 */

const _constants = require('../../config/constants.js');
const _logger = require('../../core/logger.js');
const _uiEngine = require('./coin-engine.js');

const _log = _logger.tag('淘宝');

const _SUB_TYPES = [
    { type: 'coin', name: '淘金币', desc: '淘金币每日签到' },
    { type: 'hb', name: '签到领红包', desc: '签到领红包' },
];

const _EXEC_ORDER = ['coin', 'hb'];

function createTask() {
    let app = _constants.getApp('taobao');
    if (!app) { _log.error('未找到淘宝定义'); return null; }

    return {
        id: app.taskId,
        name: '淘宝',
        description: '勾选后展开子选项',
        group: '淘宝',
        params: { app: app, isContainer: true },
        engines: {},
    };
}

function createSubTask(subType) {
    let app = _constants.getApp('taobao');
    if (!app) { return null; }

    let subDef = null;
    for (let i = 0; i < _SUB_TYPES.length; i++) {
        if (_SUB_TYPES[i].type === subType) { subDef = _SUB_TYPES[i]; break; }
    }
    if (!subDef) { _log.error('未知子功能: ' + subType); return null; }

    return {
        id: app.taskId + '_' + subType,
        name: '淘宝 - ' + subDef.name,
        description: subDef.desc,
        group: '淘宝',
        params: { app: app, subType: subType },
        engines: {
            ui: function (context) { return _uiEngine.execute(context); },
        },
    };
}

function getSubTypes() { return _SUB_TYPES; }
function getExecOrder() { return _EXEC_ORDER; }

module.exports = {
    createTask: createTask, createSubTask: createSubTask,
    getSubTypes: getSubTypes, getExecOrder: getExecOrder,
};