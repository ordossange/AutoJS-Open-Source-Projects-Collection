/**
 * ============================================================
 * 小米社区签到 —— 任务定义
 * ------------------------------------------------------------
 * 通过 createTask() 和 createSubTask() 生成任务实例。
 *
 * 子功能列表（subType）：
 *   daily     : 每日签到（点击"立即签到"）
 *   carrot    : 拔萝卜活动
 *   fans      : 米粉节活动
 *   watch     : 浏览视频
 *   join      : 加入圈子
 *   kaihe     : 开盒活动
 *   wx_mini   : 微信小程序签到
 * ============================================================
 */

const _constants = require('../../config/constants.js');
const _logger = require('../../core/logger.js');
const _uiEngine = require('./engine-ui.js');

const _log = _logger.tag('小米社区');

/** 子功能定义列表（显示顺序） */
const _SUB_TYPES = [
    { type: 'daily', name: '每日签到', desc: '签到领积分' },
    { type: 'browse', name: '浏览帖子', desc: '浏览帖子 10 秒' },
    { type: 'carrot', name: '拔萝卜', desc: '拔萝卜活动奖励' },
    { type: 'wx_mini', name: '微信签到', desc: '微信小程序签到' },
];

/** 子功能执行顺序：浏览帖子 → 拔萝卜 → 每日签到 → 微信签到 */
const _EXEC_ORDER = ['browse', 'carrot', 'daily', 'wx_mini'];

/**
 * 创建主任务（纯容器，本身不执行，勾选后展开子选项）
 */
function createTask() {
    let app = _constants.getApp('xiaomi_community');
    if (!app) {
        _log.error('未找到小米社区定义，请检查 config/constants.js');
        return null;
    }

    return {
        id: app.taskId,
        name: '小米社区',
        description: '勾选后展开子选项',
        group: '小米社区',
        params: { app: app, isContainer: true },
        engines: {},
    };
}

/**
 * 创建子功能任务
 * @param {string} subType 子功能类型
 * @returns {object|null} 任务定义
 */
function createSubTask(subType) {
    let app = _constants.getApp('xiaomi_community');
    if (!app) { return null; }

    let subDef = null;
    for (let i = 0; i < _SUB_TYPES.length; i++) {
        if (_SUB_TYPES[i].type === subType) {
            subDef = _SUB_TYPES[i];
            break;
        }
    }
    if (!subDef) {
        _log.error('未知的子功能类型: ' + subType);
        return null;
    }

    return {
        id: app.taskId + '_' + subType,
        name: '小米社区 - ' + subDef.name,
        description: subDef.desc,
        group: '小米社区',
        params: { app: app, subType: subType },
        engines: {
            ui: function (context) { return _uiEngine.execute(context); },
        },
    };
}

/**
 * 获取所有子功能定义
 */
function getSubTypes() {
    return _SUB_TYPES;
}

/**
 * 获取执行顺序（与显示顺序不同）
 * 执行顺序：浏览帖子 → 拔萝卜 → 每日签到 → 微信小程序（不来回切换 App）
 */
function getExecOrder() {
    return _EXEC_ORDER;
}

module.exports = {
    createTask: createTask,
    createSubTask: createSubTask,
    getSubTypes: getSubTypes,
    getExecOrder: getExecOrder,
};