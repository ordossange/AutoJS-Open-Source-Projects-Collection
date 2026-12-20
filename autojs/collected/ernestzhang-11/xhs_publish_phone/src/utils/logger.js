/**
 * 日志工具模块 (Auto.js版本)
 */

// 暂时不加载config，避免循环依赖
// var config = require('../config');

function Logger() {
    this.level = 'INFO'; // 默认级别
    this.logDir = '/sdcard/xhs_auto_logs/';
    this.maxFileSize = 1024 * 1024; // 默认1MB
    this.maxFiles = 5; // 默认最多5个文件
    this.currentLogFile = null;
    this.maxRecentIssues = 5;
    this.recentIssues = [];
    this._accountName = 'Unknown';
    this._deviceName = 'Unknown';

    // 暂时不使用config，使用默认值
    // try {
    //     if (config && config.logging) {
    //         this.level = config.logging.level || 'INFO';
    //         this.maxFileSize = config.logging.maxFileSize || (1024 * 1024);
    //         this.maxFiles = config.logging.maxFiles || 5;
    //     }
    // } catch (e) {
    //     // 使用默认值
    // }

    this.init();
}

Logger.prototype.init = function() {
    try {
        // 检测运行环境
        if (typeof files !== 'undefined') {
            // Auto.js环境
            if (!files.exists(this.logDir)) {
                files.createWithDirs(this.logDir);
            }
            var today = new Date().toISOString().split('T')[0];
            this.currentLogFile = this.logDir + 'xhs_auto_' + today + '.log';
        } else if (typeof fs !== 'undefined') {
            // Node.js环境
            var fs = require('fs');
            var path = require('path');
            this.logDir = path.join(__dirname, '../../logs/');
            if (!fs.existsSync(this.logDir)) {
                fs.mkdirSync(this.logDir, { recursive: true });
            }
            var today = new Date().toISOString().split('T')[0];
            this.currentLogFile = path.join(this.logDir, 'xhs_auto_' + today + '.log');
        } else {
            // 未知环境，使用控制台输出
            this.currentLogFile = null;
        }

        console.log('日志初始化完成');
    } catch (error) {
        console.error('日志初始化失败: ' + error.message);
        this.currentLogFile = null;
    }
};

Logger.prototype.getLevelPriority = function(level) {
    var priorities = {
        'DEBUG': 0,
        'INFO': 1,
        'WARN': 2,
        'ERROR': 3
    };
    return priorities[level] || 1;
};

Logger.prototype.shouldLog = function(level) {
    return this.getLevelPriority(level) >= this.getLevelPriority(this.level);
};

Logger.prototype.setContext = function(accountName, deviceName) {
    if (accountName) this._accountName = String(accountName);
    if (deviceName) this._deviceName = String(deviceName);
};

Logger.prototype.formatMessage = function(level, message) {
    var timestamp = new Date().toISOString();
    return '[' + timestamp + '] [' + level + '] [' + (this._accountName || 'Unknown') + '] [' + (this._deviceName || 'Unknown') + '] ' + message;
};

Logger.prototype.writeLog = function(level, message) {
    if (!this.shouldLog(level)) return;

    var formattedMessage = this.formatMessage(level, message);
    this.captureRecentIssue(level, message);

    // 输出到控制台
    console.log(formattedMessage);

    // 写入文件
    try {
        if (this.currentLogFile) {
            if (typeof files !== 'undefined') {
                // Auto.js环境
                files.append(this.currentLogFile, formattedMessage + '\n');
                this.rotateLogs();
            } else if (typeof fs !== 'undefined') {
                // Node.js环境
                var fs = require('fs');
                fs.appendFileSync(this.currentLogFile, formattedMessage + '\n');
                this.rotateLogs();
            }
        }
    } catch (error) {
        console.error('写入日志文件失败: ' + error.message);
    }
};

Logger.prototype.captureRecentIssue = function(level, message) {
    if (level !== 'WARN' && level !== 'ERROR') {
        return;
    }

    this.recentIssues.push({
        level: level,
        message: message,
        timestamp: new Date().toISOString()
    });

    while (this.recentIssues.length > this.maxRecentIssues) {
        this.recentIssues.shift();
    }
};

Logger.prototype.clearRecentIssues = function() {
    this.recentIssues = [];
};

Logger.prototype.getRecentIssues = function(limit) {
    limit = limit || this.maxRecentIssues;
    if (limit <= 0) {
        return [];
    }

    var start = Math.max(0, this.recentIssues.length - limit);
    var issues = [];
    for (var i = start; i < this.recentIssues.length; i++) {
        issues.push({
            level: this.recentIssues[i].level,
            message: this.recentIssues[i].message,
            timestamp: this.recentIssues[i].timestamp
        });
    }
    return issues;
};

Logger.prototype.rotateLogs = function() {
    try {
        if (!this.currentLogFile) return;

        var stat = null;
        if (typeof files !== 'undefined') {
            // Auto.js环境
            if (!files.exists(this.currentLogFile)) return;
            stat = files.stat(this.currentLogFile);
        } else if (typeof fs !== 'undefined') {
            // Node.js环境
            var fs = require('fs');
            if (!fs.existsSync(this.currentLogFile)) return;
            stat = fs.statSync(this.currentLogFile);
        }

        if (stat && stat.size > this.maxFileSize) {
            // 重命名当前日志文件
            var timestamp = new Date().toISOString().replace(/[:.]/g, '-');
            var oldFile = this.currentLogFile.replace('.log', '_' + timestamp + '.log');

            if (typeof files !== 'undefined') {
                files.rename(this.currentLogFile, oldFile);
            } else if (typeof fs !== 'undefined') {
                var fs = require('fs');
                fs.renameSync(this.currentLogFile, oldFile);
            }

            // 清理旧日志文件
            this.cleanupOldLogs();

            // 重新初始化
            this.init();
        }
    } catch (error) {
        console.error('日志轮转失败: ' + error.message);
    }
};

Logger.prototype.cleanupOldLogs = function() {
    try {
        var filesList = null;

        if (typeof files !== 'undefined') {
            // Auto.js环境
            if (!files.exists(this.logDir)) return;
            filesList = files.listDir(this.logDir);
        } else if (typeof fs !== 'undefined') {
            // Node.js环境
            var fs = require('fs');
            if (!fs.existsSync(this.logDir)) return;
            filesList = fs.readdirSync(this.logDir);
        }

        if (!filesList) return;

        // 手动实现filter和map
        var logFiles = [];
        for (var j = 0; j < filesList.length; j++) {
            var file = filesList[j];
            if (file.indexOf('xhs_auto_') === 0 && file.indexOf('.log') === file.length - 4) {
                logFiles.push({
                    name: file,
                    path: this.logDir + file
                });
            }
        }

        // 按修改时间排序，保留最新的文件
        logFiles.sort(function(a, b) {
            try {
                var statA = null, statB = null;
                if (typeof files !== 'undefined') {
                    statA = files.stat(a.path);
                    statB = files.stat(b.path);
                } else if (typeof fs !== 'undefined') {
                    var fs = require('fs');
                    statA = fs.statSync(a.path);
                    statB = fs.statSync(b.path);
                }
                return (statB ? statB.mtime : 0) - (statA ? statA.mtime : 0);
            } catch (error) {
                return 0;
            }
        });

        // 删除超出数量限制的旧文件
        if (logFiles.length > this.maxFiles) {
            var filesToDelete = logFiles.slice(this.maxFiles);
            for (var i = 0; i < filesToDelete.length; i++) {
                var file = filesToDelete[i];
                try {
                    if (typeof files !== 'undefined') {
                        files.remove(file.path);
                    } else if (typeof fs !== 'undefined') {
                        var fs = require('fs');
                        fs.unlinkSync(file.path);
                    }
                    console.log('删除旧日志文件: ' + file.name);
                } catch (error) {
                    console.error('删除日志文件失败: ' + file.name);
                }
            }
        }
    } catch (error) {
        console.error('清理旧日志失败: ' + error.message);
    }
};

Logger.prototype.debug = function(message) {
    this.writeLog('DEBUG', message);
};

Logger.prototype.info = function(message) {
    this.writeLog('INFO', message);
};

Logger.prototype.warn = function(message) {
    this.writeLog('WARN', message);
};

Logger.prototype.error = function(message) {
    this.writeLog('ERROR', message);
};

/**
 * 记录任务开始
 * @param {string} taskName 任务名称
 * @param {Object} taskData 任务数据
 */
Logger.prototype.logTaskStart = function(taskName, taskData) {
    taskData = taskData || {};
    this.info('=== 任务开始: ' + taskName + ' ===');
    var taskDataStr = JSON.stringify(taskData, null, 2);
    if (Object.keys(taskData).length > 0) {
        this.info('任务数据: ' + taskDataStr);
    }
};

/**
 * 记录任务结束
 * @param {string} taskName 任务名称
 * @param {Object} result 结果
 */
Logger.prototype.logTaskEnd = function(taskName, result) {
    result = result || {};
    if (result.success) {
        this.info('=== 任务完成: ' + taskName + ' ===');
    } else {
        var errorMessage = result.message || '未知错误';
        this.error('=== 任务失败: ' + taskName + ' - ' + errorMessage + ' ===');
    }
};

/**
 * 记录操作步骤
 * @param {string} step 步骤名称
 * @param {Object} details 详细信息
 */
Logger.prototype.logStep = function(step, details) {
    details = details || {};
    if (Object.keys(details).length > 0) {
        this.info('[步骤] ' + step + ': ' + JSON.stringify(details));
    } else {
        this.info('[步骤] ' + step);
    }
};

/**
 * 记录性能指标
 * @param {string} operation 操作名称
 * @param {number} duration 耗时（毫秒）
 * @param {Object} metrics 其他指标
 */
Logger.prototype.logPerformance = function(operation, duration, metrics) {
    metrics = metrics || {};
    var message = '[性能] ' + operation + ' 耗时: ' + duration + 'ms';
    if (Object.keys(metrics).length > 0) {
        this.info(message + ' | 指标: ' + JSON.stringify(metrics));
    } else {
        this.info(message);
    }
};

/**
 * 记录API调用
 * @param {string} api API名称
 * @param {Object} params 参数
 * @param {Object} result 结果
 * @param {number} duration 耗时
 */
Logger.prototype.logApiCall = function(api, params, result, duration) {
    params = params || {};
    result = result || {};
    duration = duration || 0;
    var message = '[API] ' + api + ' 耗时: ' + duration + 'ms';
    if (result.success) {
        this.info(message + ' | 成功');
    } else {
        var errorMessage = result.message || '未知错误';
        this.error(message + ' | 失败: ' + errorMessage);
    }
};

// 创建全局日志实例
var logger = new Logger();

// Auto.js环境兼容的导出
if (typeof module !== 'undefined' && module.exports) {
    module.exports = logger;
} else if (typeof exports !== 'undefined') {
    exports.Logger = Logger;
    exports.logger = logger;
} else {
    // Auto.js环境，直接设置为全局变量
    this.Logger = Logger;
    this.logger = logger;
}
