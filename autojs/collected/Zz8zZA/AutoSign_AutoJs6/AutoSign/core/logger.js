/**
 * ============================================================
 * 日志模块
 * ------------------------------------------------------------
 * 提供分级日志、模块标签、文件落盘与运行记录收集能力。
 *
 * 使用示例:
 *   let _logger = require('./logger.js');
 *   _logger.configure({ level: 'DEBUG', writeToFile: true });
 *   _logger.info('脚本启动');
 *   let _log = _logger.tag('原神');
 *   _log.success('签到成功');
 * ============================================================
 */

let _dateUtil = require('../utils/date-util.js');
let _pathUtil = require('../utils/path-util.js');

/**
 * 日志级别定义
 */
let LEVELS = {
    DEBUG: 10,
    INFO: 20,
    WARN: 30,
    ERROR: 40,
    SILENT: 99,
};

/** 模块级配置 */
let _options = {
    level: LEVELS.INFO,
    writeToFile: true,
    logDir: null,
    keepDays: 7,
    showTimestamp: false,
};

/** 本次运行收集到的记录 */
let _runtimeRecords = [];
/** 当前日志文件路径的缓存 */
let _currentLogFile = null;
/** 缓存对应的日期 */
let _currentLogDate = null;

/**
 * 应用配置
 */
function configure(config) {
    if (!config) { return; }
    if (config.level !== undefined) { _options.level = normalizeLevel(config.level); }
    if (config.writeToFile !== undefined) { _options.writeToFile = !!config.writeToFile; }
    if (config.logDir !== undefined) {
        _options.logDir = config.logDir;
        _currentLogFile = null;
        _currentLogDate = null;
    }
    if (config.keepDays !== undefined) { _options.keepDays = config.keepDays; }
    if (config.showTimestamp !== undefined) { _options.showTimestamp = !!config.showTimestamp; }
}

/**
 * 把级别名称转换为数值
 */
function normalizeLevel(level) {
    if (typeof level === 'number') { return level; }
    let key = String(level).toUpperCase();
    return LEVELS[key] !== undefined ? LEVELS[key] : LEVELS.INFO;
}

/**
 * 获取当前日志文件路径（按天切分）
 */
function getLogFile() {
    let dateStr = _dateUtil.formatDateForFileName();
    if (_currentLogFile && _currentLogDate === dateStr) { return _currentLogFile; }

    let dir = _options.logDir || _pathUtil.resolve('logs');
    if (!_pathUtil.ensureDirExists(dir)) { return null; }

    _currentLogFile = dir + '/sign-' + dateStr + '.log';
    _currentLogDate = dateStr;
    cleanExpiredLogs(dir);
    return _currentLogFile;
}

/**
 * 清理过期日志文件
 */
function cleanExpiredLogs(dir) {
    try {
        if (!_options.keepDays || _options.keepDays <= 0) { return; }
        let fileNames = files.listDir(dir, function (name) {
            return /^sign-\d{8}\.log$/.test(name);
        });
        if (!fileNames || fileNames.length === 0) { return; }
        let todayStr = _dateUtil.formatDateForFileName();
        for (let i = 0; i < fileNames.length; i++) {
            let name = fileNames[i];
            let raw = name.substring(5, 13);
            let dateText = raw.substring(0, 4) + '-' + raw.substring(4, 6) + '-' + raw.substring(6, 8);
            let todayText = todayStr.substring(0, 4) + '-' + todayStr.substring(4, 6) + '-' + todayStr.substring(6, 8);
            if (_dateUtil.diffDays(dateText, todayText) > _options.keepDays) {
                files.remove(dir + '/' + name);
            }
        }
    } catch (e) {
        console.warn('[logger] 清理过期日志失败: ' + e);
    }
}

/**
 * 追加日志到文件
 */
function appendToFile(line) {
    if (!_options.writeToFile) { return; }
    try {
        let file = getLogFile();
        if (file) { files.append(file, line + '\n'); }
    } catch (e) {
        console.warn('[logger] 写入日志文件失败: ' + e);
    }
}

/**
 * 日志输出核心实现
 */
function output(levelValue, levelName, tag, args) {
    if (levelValue < _options.level) { return; }

    let message = formatArgs(args);
    let tagPart = tag ? '[' + tag + '] ' : '';
    let consoleText = (_options.showTimestamp ? _dateUtil.formatTimeMs() + ' ' : '') + tagPart + message;
    let fileText = _dateUtil.formatDateTime() + ' [' + levelName + '] ' + tagPart + message;

    switch (levelName) {
        case 'DEBUG': console.verbose(consoleText); break;
        case 'WARN': console.warn(consoleText); break;
        case 'ERROR': console.error(consoleText); break;
        case 'SUCCESS': console.info(consoleText); break;
        default: console.log(consoleText); break;
    }

    appendToFile(fileText);
}

/**
 * 把不定参数格式化为单个字符串
 */
function formatArgs(args) {
    let parts = [];
    for (let i = 0; i < args.length; i++) {
        let item = args[i];
        if (item === null) { parts.push('null'); }
        else if (item === undefined) { parts.push('undefined'); }
        else if (typeof item === 'object') {
            if (item instanceof Error || (item.message && item.stack)) {
                parts.push(item.message + (item.stack ? '\n' + item.stack : ''));
            } else {
                try { parts.push(JSON.stringify(item)); } catch (e) { parts.push(String(item)); }
            }
        } else { parts.push(String(item)); }
    }
    return parts.join(' ');
}

/**
 * 记录一条运行结果
 */
function record(taskName, success, detail) {
    _runtimeRecords.push({
        time: _dateUtil.formatTime(),
        task: taskName,
        success: !!success,
        detail: detail || '',
    });
}

function getRecords() { return _runtimeRecords.slice(); }
function clearRecords() { _runtimeRecords.length = 0; }

/**
 * 创建带模块标签的子 logger
 */
function tag(tagName) {
    return {
        debug: function () { output(LEVELS.DEBUG, 'DEBUG', tagName, arguments); },
        info: function () { output(LEVELS.INFO, 'INFO', tagName, arguments); },
        success: function () { output(LEVELS.INFO, 'SUCCESS', tagName, arguments); },
        warn: function () { output(LEVELS.WARN, 'WARN', tagName, arguments); },
        error: function () { output(LEVELS.ERROR, 'ERROR', tagName, arguments); },
        divider: function (title) { _divider(title, tagName); },
        record: function (success, detail) { record(tagName, success, detail); },
    };
}

/**
 * 打印分隔线
 */
function _divider(title, tagName) {
    let line = '============================================';
    if (title) {
        output(LEVELS.INFO, 'INFO', tagName, ['---------- ' + title + ' ----------']);
    } else {
        output(LEVELS.INFO, 'INFO', tagName, [line]);
    }
}

module.exports = {
    LEVELS: LEVELS,
    configure: configure,
    debug: function () { output(LEVELS.DEBUG, 'DEBUG', null, arguments); },
    info: function () { output(LEVELS.INFO, 'INFO', null, arguments); },
    success: function () { output(LEVELS.INFO, 'SUCCESS', null, arguments); },
    warn: function () { output(LEVELS.WARN, 'WARN', null, arguments); },
    error: function () { output(LEVELS.ERROR, 'ERROR', null, arguments); },
    divider: _divider,
    tag: tag,
    record: record,
    getRecords: getRecords,
    clearRecords: clearRecords,
    getLogFile: getLogFile,
};