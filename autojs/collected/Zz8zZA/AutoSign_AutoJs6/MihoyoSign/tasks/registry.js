/**
 * 任务注册表
 * 集中登记所有可执行的签到任务。
 * 新增签到模块时，在 buildTaskList() 中登记一行即可。
 */

let _logger = require('../core/logger.js');
let _log = _logger.tag('任务注册');
let _gameSign = require('./game-sign/index.js');
let _gameLogin = require('./game-login/index.js');

let _tasks = null;

function buildTaskList() {
    let list = [];

    // ---------- 游戏每日签到 ----------
    list.push(_gameSign.createTask('genshin'));
    list.push(_gameSign.createTask('starrail'));
    list.push(_gameSign.createTask('zzz'));
    list.push(_gameSign.createTask('honkai3'));

    // ---------- 游戏内每日登录 ----------
    list.push(_gameLogin.createTask('genshin'));
    list.push(_gameLogin.createTask('starrail'));
    list.push(_gameLogin.createTask('zzz'));
    list.push(_gameLogin.createTask('honkai3'));

    return list;
}

function getAllTasks() {
    if (_tasks) { return _tasks; }
    try {
        _tasks = buildTaskList().filter(function (task) {
            if (!task || !task.id) {
                _log.warn('发现无效的任务定义，已忽略');
                return false;
            }
            return true;
        });
        _log.debug('已注册 ' + _tasks.length + ' 个任务');
    } catch (e) {
        _log.error('构建任务列表失败: ' + (e.message || e));
        _tasks = [];
    }
    return _tasks;
}

function getTask(taskId) {
    let tasks = getAllTasks();
    for (let i = 0; i < tasks.length; i++) {
        if (tasks[i].id === taskId) { return tasks[i]; }
    }
    return null;
}

function getTaskSummaries() {
    return getAllTasks().map(function (task) {
        let engineNames = [];
        if (task.engines && typeof task.engines.ui === 'function') {
            engineNames.push('ui');
        }
        return {
            id: task.id,
            name: task.name,
            description: task.description || '',
            group: task.group || '其它',
            engines: engineNames,
        };
    });
}

function getAllTaskIds() {
    return getAllTasks().map(function (task) { return task.id; });
}

function getGroupedSummaries() {
    let summaries = getTaskSummaries();
    let groupOrder = [];
    let groupMap = {};

    for (let i = 0; i < summaries.length; i++) {
        let item = summaries[i];
        if (!groupMap[item.group]) {
            groupMap[item.group] = [];
            groupOrder.push(item.group);
        }
        groupMap[item.group].push(item);
    }

    return groupOrder.map(function (groupName) {
        return { group: groupName, tasks: groupMap[groupName] };
    });
}

function reload() {
    _tasks = null;
    _log.debug('任务注册表缓存已清空');
}

module.exports = {
    getAllTasks: getAllTasks,
    getTask: getTask,
    getTaskSummaries: getTaskSummaries,
    getGroupedSummaries: getGroupedSummaries,
    getAllTaskIds: getAllTaskIds,
    reload: reload,
};