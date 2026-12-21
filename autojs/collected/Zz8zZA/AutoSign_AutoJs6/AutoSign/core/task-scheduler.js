/**
 * ============================================================
 * 任务调度器
 * ------------------------------------------------------------
 * 整个脚本的编排中枢，负责:
 *   1. 遍历所有启用的账号，以及每个账号启用的任务
 *   2. 按配置执行任务，失败时按配置重试
 *   3. 处理"今日已完成则跳过"的逻辑
 *   4. 在任务之间插入随机延迟，模拟真人操作节奏
 *   5. 隔离单个任务的异常，保证一个任务崩溃不影响其它任务
 *   6. 收集执行结果并生成汇总报告
 * ============================================================
 */

let _logger = require('./logger.js');
let _settings = require('./settings.js');
let _taskResult = require('./task-result.js');
let _registry = require('../tasks/registry.js');
let _dateUtil = require('../utils/date-util.js');

let _log = _logger.tag('调度器');

/** 由 main.js 注入的悬浮窗进度更新回调 */
let _onStepUpdate = null;

/**
 * 设置悬浮窗进度更新回调（由 main.js 调用）
 * @param {function} fn 接收文本的回调函数
 */
function setOnStepUpdate(fn) {
    _onStepUpdate = typeof fn === 'function' ? fn : null;
}

/**
 * 执行单个任务（含异常隔离与重试）
 */
function runSingleTask(task, account) {
    let taskLog = _logger.tag(task.name);

    // ---- 第一步：判断是否需要跳过 ----
    if (_settings.get('skipIfDoneToday', true) && _settings.isTaskDoneToday(account.id, task.id)) {
        taskLog.info('本地记录显示今天已完成，跳过');
        return _taskResult.skipped('今日已完成(本地记录)');
    }

    // ---- 第二步：检查是否有可用的引擎 ----
    if (!task.engines || typeof task.engines.ui !== 'function') {
        taskLog.warn('该任务没有可用的 UI 引擎');
        return _taskResult.notSupported('没有可用的 UI 引擎');
    }

    // ---- 第三步：执行引擎（带重试） ----
    let maxRetries = _settings.get('taskRetries', 0);
    let lastResult = null;

    for (let attempt = 0; attempt <= maxRetries; attempt++) {
        if (attempt > 0) {
            taskLog.warn('第 ' + attempt + ' 次重试...');
            sleep(2000);
        }

        taskLog.info('使用 UI 引擎执行' + (attempt > 0 ? '（第' + (attempt + 1) + '次尝试）' : ''));

        let startTime = Date.now();
        let result;

        try {
            let context = buildContext(account, task, taskLog);
            result = task.engines.ui(context);
            if (!result || !result.status) {
                taskLog.error('引擎返回了非法的结果对象，按失败处理');
                result = _taskResult.failed('引擎返回了非法的结果对象');
            }
        } catch (e) {
            taskLog.error('引擎执行抛出异常: ' + (e.message || e));
            result = _taskResult.failed('执行异常: ' + (e.message || e));
        }

        result.engine = 'ui';
        let elapsed = Date.now() - startTime;
        lastResult = result;

        if (result.success) {
            taskLog.success(result.message + ' (耗时 ' + _dateUtil.humanizeDuration(elapsed) + ')');
            return result;
        }

        taskLog.warn(result.message + ' (耗时 ' + _dateUtil.humanizeDuration(elapsed) + ')');

        if (!result.retryable) { return result; }
    }

    return lastResult;
}

/**
 * 构造传递给引擎的上下文对象
 */
function buildContext(account, task, taskLog) {
    return {
        account: account,
        task: task,
        log: taskLog,
        settings: _settings,
        result: _taskResult,
        params: task.params || {},
        /**
         * 更新进度文本到悬浮窗（由 main.js 注入）
         * 引擎内部调用 context.updateFloaty('步骤 1/5: 启动...')
         */
        updateFloaty: function (text) {
            if (typeof _onStepUpdate === 'function') {
                _onStepUpdate(text);
            }
        },
    };
}

/**
 * 在任务之间插入随机延迟
 */
function applyRandomDelay() {
    if (!_settings.get('randomDelay', true)) { return; }
    let min = _settings.get('randomDelayMin', 3000);
    let max = _settings.get('randomDelayMax', 8000);
    let delay = Math.floor(Math.random() * (max - min + 1)) + min;
    _log.debug('随机延迟 ' + delay + ' 毫秒后继续');
    sleep(delay);
}

/**
 * 解析某账号本次要执行的任务列表
 */
function resolveTasksForAccount(account, taskIdFilter) {
    let taskIds = Array.isArray(account.tasks) ? account.tasks.slice() : [];

    if (taskIdFilter && taskIdFilter.length > 0) {
        taskIds = taskIds.filter(function (id) {
            return taskIdFilter.indexOf(id) >= 0;
        });
    }

    let tasks = [];
    for (let i = 0; i < taskIds.length; i++) {
        let task = _registry.getTask(taskIds[i]);
        if (task) {
            tasks.push(task);
        } else {
            _log.warn('账号 [' + account.name + '] 配置了未知的任务 ID: ' + taskIds[i] + '，已忽略');
        }
    }

    // 按执行顺序排序（小米社区的任务使用 _EXEC_ORDER）
    tasks = _sortByExecOrder(tasks);

    return tasks;
}

/**
 * 按执行顺序对任务列表排序
 * 各模块的任务使用各自的 _EXEC_ORDER
 */
function _sortByExecOrder(tasks) {
    // 构建统一的执行顺序映射：taskId -> 排序索引
    let orderMap = {};
    let baseIndex = 0;

    // ---------- 小米社区 ----------
    try {
        let xiaomi = require('../tasks/xiaomi-community/index.js');
        if (typeof xiaomi.getExecOrder === 'function') {
            let execOrder = xiaomi.getExecOrder();
            // 父容器排最前（虽然它不参与执行，保留占位保证分组连续）
            orderMap['xiaomi_community'] = baseIndex++;
            for (let i = 0; i < execOrder.length; i++) {
                // 所有子任务 id 统一为 xiaomi_community_<type>，包括 daily
                orderMap['xiaomi_community_' + execOrder[i]] = baseIndex++;
            }
        }
    } catch (e) {}

    // ---------- 淘宝 ----------
    try {
        let taobao = require('../tasks/taobao/index.js');
        if (typeof taobao.getExecOrder === 'function') {
            let execOrder = taobao.getExecOrder();
            for (let i = 0; i < execOrder.length; i++) {
                orderMap['taobao_' + execOrder[i]] = baseIndex++;
            }
        }
    } catch (e) {}

    // 排序：有顺序索引的按索引排，没有的保持原顺序
    tasks.sort(function (a, b) {
        let ai = orderMap[a.id] !== undefined ? orderMap[a.id] : 999;
        let bi = orderMap[b.id] !== undefined ? orderMap[b.id] : 999;
        return ai - bi;
    });

    return tasks;
}

/**
 * 执行全部签到任务
 */
function run(runOptions) {
    runOptions = runOptions || {};
    let onProgress = typeof runOptions.onProgress === 'function' ? runOptions.onProgress : function () {};

    let startTime = Date.now();
    _logger.clearRecords();
    _log.divider('开始执行签到');

    // ---- 筛选账号 ----
    let accounts = _settings.getEnabledAccounts();
    if (runOptions.accountIds && runOptions.accountIds.length > 0) {
        accounts = accounts.filter(function (account) {
            return runOptions.accountIds.indexOf(account.id) >= 0;
        });
    }

    if (accounts.length === 0) {
        _log.warn('没有可执行的账号，请先在设置界面添加账号');
        return buildReport([], startTime);
    }
    _log.info('共 ' + accounts.length + ' 个账号待处理');

    let allResults = [];
    let executedCount = 0;

    for (let a = 0; a < accounts.length; a++) {
        let account = accounts[a];
        _log.divider('账号: ' + account.name);

        onProgress({ phase: 'account_start', account: account, accountIndex: a, accountTotal: accounts.length });

        let tasks = resolveTasksForAccount(account, runOptions.taskIds);
        if (tasks.length === 0) {
            _log.warn('账号 [' + account.name + '] 没有启用任何任务，已跳过');
            continue;
        }
        _log.info('该账号启用了 ' + tasks.length + ' 个任务: ' + tasks.map(function (t) { return t.name; }).join('、'));

        for (let t = 0; t < tasks.length; t++) {
            let task = tasks[t];

            if (executedCount > 0) { applyRandomDelay(); }

            onProgress({ phase: 'task_start', account: account, task: task, taskIndex: t, taskTotal: tasks.length });

            let result = runSingleTask(task, account);
            executedCount++;

            if (result.success && result.status !== _taskResult.STATUS.SKIPPED) {
                _settings.markTaskDone(account.id, task.id);
            }

            let entry = {
                accountId: account.id, accountName: account.name,
                taskId: task.id, taskName: task.name,
                result: result,
            };
            allResults.push(entry);
            _logger.record(account.name + ' - ' + task.name, result.success, result.message);

            onProgress({ phase: 'task_end', account: account, task: task, taskIndex: t, taskTotal: tasks.length, result: result });
        }
    }

    let report = buildReport(allResults, startTime);
    printReport(report);
    onProgress({ phase: 'all_done', report: report });
    return report;
}

/**
 * 汇总执行结果
 */
function buildReport(results, startTime) {
    let total = results.length;
    let successCount = 0, alreadyDoneCount = 0, skippedCount = 0, failedCount = 0;

    for (let i = 0; i < results.length; i++) {
        let status = results[i].result.status;
        if (status === _taskResult.STATUS.SUCCESS) { successCount++; }
        else if (status === _taskResult.STATUS.ALREADY_DONE) { alreadyDoneCount++; }
        else if (status === _taskResult.STATUS.SKIPPED) { skippedCount++; }
        else { failedCount++; }
    }

    return {
        total: total, success: successCount, alreadyDone: alreadyDoneCount,
        skipped: skippedCount, failed: failedCount,
        allDone: failedCount === 0, elapsed: Date.now() - startTime,
        results: results, finishTime: _dateUtil.formatDateTime(),
    };
}

/**
 * 打印汇总报告
 */
function printReport(report) {
    _log.divider('执行结果汇总');
    _log.info('总任务数: ' + report.total
        + ' | 新签到: ' + report.success + ' | 已签到: ' + report.alreadyDone
        + ' | 跳过: ' + report.skipped + ' | 失败: ' + report.failed);
    _log.info('总耗时: ' + _dateUtil.humanizeDuration(report.elapsed));

    for (let i = 0; i < report.results.length; i++) {
        let entry = report.results[i];
        let line = '  [' + entry.accountName + '] ' + entry.taskName + ' -> ' + entry.result.message;
        if (entry.result.success) { _log.info(line); } else { _log.error(line); }
    }

    if (report.failed > 0) { _log.warn('存在失败的任务，详情请查看上方日志'); }
    else if (report.total > 0) { _log.success('全部任务已完成'); }
}

/**
 * 生成纯文本形式的汇总摘要
 */
function formatReportText(report) {
    let lines = [];
    lines.push('聚合签到结果 (' + report.finishTime + ')');
    lines.push('新签到 ' + report.success + ' / 已签到 ' + report.alreadyDone
        + ' / 跳过 ' + report.skipped + ' / 失败 ' + report.failed);
    lines.push('----------------------------------------');
    for (let i = 0; i < report.results.length; i++) {
        let entry = report.results[i];
        let icon = entry.result.success ? '[成功]' : '[失败]';
        lines.push(icon + ' ' + entry.accountName + ' - ' + entry.taskName + ': ' + entry.result.message);
    }
    return lines.join('\n');
}

module.exports = {
    run: run,
    runSingleTask: runSingleTask,
    formatReportText: formatReportText,
    setOnStepUpdate: setOnStepUpdate,
};