/**
 * 任务注册表
 * 集中登记所有可执行的签到任务。
 */

let _logger = require('../core/logger.js');
let _log = _logger.tag('任务注册');
let _xiaomiCommunity = require('./xiaomi-community/index.js');
let _taobao = require('./taobao/index.js');

let _tasks = null;

function buildTaskList() {
    let list = [];

    // ---------- 小米社区 ----------
    list.push(_xiaomiCommunity.createTask());
    let xmExecOrder = _xiaomiCommunity.getExecOrder();
    for (let i = 0; i < xmExecOrder.length; i++) {
        let sub = _xiaomiCommunity.createSubTask(xmExecOrder[i]);
        if (sub) { list.push(sub); }
    }

    // ---------- 淘宝 ----------
    list.push(_taobao.createTask());
    let tbExecOrder = _taobao.getExecOrder();
    for (let i = 0; i < tbExecOrder.length; i++) {
        let sub = _taobao.createSubTask(tbExecOrder[i]);
        if (sub) { list.push(sub); }
    }

    return list;
}

function getDisplaySummaries() {
    let allTasks = getAllTasks();
    let displayOrder = [];

    // 小米社区主任务
    for (let i = 0; i < allTasks.length; i++) {
        if (allTasks[i].id === 'xiaomi_community') {
            displayOrder.push(allTasks[i]); break;
        }
    }
    // 小米社区子功能
    let xmSubTypes = _xiaomiCommunity.getSubTypes();
    for (let s = 0; s < xmSubTypes.length; s++) {
        let type = xmSubTypes[s].type;
        for (let i = 0; i < allTasks.length; i++) {
            if (allTasks[i].id && allTasks[i].id.indexOf('xiaomi_community_' + type) >= 0) {
                displayOrder.push(allTasks[i]); break;
            }
        }
    }

    // 淘宝主任务
    for (let i = 0; i < allTasks.length; i++) {
        if (allTasks[i].id === 'taobao') {
            displayOrder.push(allTasks[i]); break;
        }
    }
    // 淘宝子功能
    let tbSubTypes = _taobao.getSubTypes();
    for (let s = 0; s < tbSubTypes.length; s++) {
        for (let i = 0; i < allTasks.length; i++) {
            if (allTasks[i].id && allTasks[i].id.indexOf('taobao_' + tbSubTypes[s].type) >= 0) {
                displayOrder.push(allTasks[i]); break;
            }
        }
    }

    return displayOrder.map(function (task) {
        return {
            id: task.id,
            name: task.name,
            description: task.description || '',
            group: task.group || '其它',
            engines: task.engines && typeof task.engines.ui === 'function' ? ['ui'] : [],
        };
    });
}

function getAllTasks() {
    if (_tasks) { return _tasks; }
    try {
        _tasks = buildTaskList().filter(function (task) {
            if (!task || !task.id) { _log.warn('发现无效的任务定义，已忽略'); return false; }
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

function getAllTaskIds() {
    return getAllTasks().map(function (task) { return task.id; });
}

function getGroupedSummaries() {
    let summaries = getDisplaySummaries();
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

function reload() { _tasks = null; }

module.exports = {
    getAllTasks: getAllTasks, getTask: getTask,
    getAllTaskIds: getAllTaskIds, getGroupedSummaries: getGroupedSummaries,
    reload: reload,
};