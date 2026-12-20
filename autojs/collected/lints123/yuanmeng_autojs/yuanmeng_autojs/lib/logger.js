/**
 * 日志系统模块
 * 提供统一的日志记录功能，支持不同日志级别和文件输出
 */

const Logger = {
    // 日志级别
    LEVELS: {
        DEBUG: 0,
        INFO: 1,
        WARN: 2,
        ERROR: 3
    },

    // 当前日志级别
    currentLevel: 1, // 默认INFO

    // 日志文件路径
    logFilePath: null,

    // 最大日志文件大小 (bytes)
    maxLogSize: 1024 * 1024, // 1MB

    /**
     * 初始化日志系统
     * @param {Object} options - 配置选项
     * @param {string} options.logPath - 日志文件路径
     * @param {number} options.level - 日志级别
     */
    init: function(options) {
        options = options || {};

        // 级别校验：确保是有效的日志级别
        if (options.level !== undefined) {
            const validLevels = [this.LEVELS.DEBUG, this.LEVELS.INFO, this.LEVELS.WARN, this.LEVELS.ERROR];
            if (validLevels.indexOf(options.level) !== -1) {
                this.currentLevel = options.level;
            } else {
                this.currentLevel = this.LEVELS.INFO;
            }
        } else {
            this.currentLevel = this.LEVELS.INFO;
        }

        if (options.logPath) {
            this.logFilePath = options.logPath;
            try {
                // 确保日志目录存在
                files.createWithDirs(options.logPath);
            } catch (e) {
                console.error('创建日志目录失败: ' + e.message);
            }
        }
    },

    /**
     * 格式化时间戳
     * @returns {string} 格式化的时间
     */
    _getTimestamp: function() {
        const now = new Date();
        const pad = function(n) { return n < 10 ? '0' + n : n; };
        return now.getFullYear() + '-' +
               pad(now.getMonth() + 1) + '-' +
               pad(now.getDate()) + ' ' +
               pad(now.getHours()) + ':' +
               pad(now.getMinutes()) + ':' +
               pad(now.getSeconds());
    },

    /**
     * 获取日志级别名称
     * @param {number} level - 日志级别
     * @returns {string} 级别名称
     */
    _getLevelName: function(level) {
        const names = ['DEBUG', 'INFO', 'WARN', 'ERROR'];
        return names[level] || 'UNKNOWN';
    },

    /**
     * 写入日志
     * @param {number} level - 日志级别
     * @param {string} tag - 日志标签
     * @param {string} message - 日志消息
     */
    _write: function(level, tag, message) {
        if (level < this.currentLevel) return;

        // 参数安全处理：防止 null/undefined
        tag = tag || 'UNKNOWN';
        message = message || '';

        const timestamp = this._getTimestamp();
        const levelName = this._getLevelName(level);
        const logLine = '[' + timestamp + '] [' + levelName + '] [' + tag + '] ' + message;

        // 控制台输出
        switch (level) {
            case this.LEVELS.DEBUG:
                console.verbose(logLine);
                break;
            case this.LEVELS.INFO:
                console.info(logLine);
                break;
            case this.LEVELS.WARN:
                console.warn(logLine);
                break;
            case this.LEVELS.ERROR:
                console.error(logLine);
                break;
        }

        // 文件输出
        if (this.logFilePath) {
            try {
                // 检查文件大小，使用 stat 获取文件信息（性能优化）
                if (files.exists(this.logFilePath)) {
                    try {
                        const stat = files.stat(this.logFilePath);
                        if (stat && stat.size > this.maxLogSize) {
                            files.write(this.logFilePath, '');
                        }
                    } catch (statErr) {
                        // stat 失败时回退到读取方式
                        const content = files.read(this.logFilePath);
                        if (content && content.length > this.maxLogSize) {
                            files.write(this.logFilePath, '');
                        }
                    }
                }
                files.append(this.logFilePath, logLine + '\n');
            } catch (e) {
                console.error('写入日志文件失败: ' + e.message);
            }
        }
    },

    /**
     * 调试日志
     * @param {string} tag - 标签
     * @param {string} message - 消息
     */
    debug: function(tag, message) {
        this._write(this.LEVELS.DEBUG, tag, message);
    },

    /**
     * 信息日志
     * @param {string} tag - 标签
     * @param {string} message - 消息
     */
    info: function(tag, message) {
        this._write(this.LEVELS.INFO, tag, message);
    },

    /**
     * 警告日志
     * @param {string} tag - 标签
     * @param {string} message - 消息
     */
    warn: function(tag, message) {
        this._write(this.LEVELS.WARN, tag, message);
    },

    /**
     * 错误日志
     * @param {string} tag - 标签
     * @param {string} message - 消息
     */
    error: function(tag, message) {
        this._write(this.LEVELS.ERROR, tag, message);
    },

    /**
     * 记录执行时间
     * @param {string} tag - 标签
     * @param {string} action - 动作名称
     * @param {number} startTime - 开始时间戳
     */
    logTime: function(tag, action, startTime) {
        const elapsed = Date.now() - startTime;
        this.info(tag, action + ' 耗时: ' + elapsed + 'ms');
    }
};

module.exports = Logger;
