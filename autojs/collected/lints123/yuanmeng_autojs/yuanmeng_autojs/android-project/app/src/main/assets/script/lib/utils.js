/**
 * 工具函数模块
 * 提供通用的辅助功能
 */

const Utils = {
    // Logger实例
    logger: null,

    /**
     * 设置Logger
     * @param {Object} logger - Logger实例
     */
    setLogger: function(logger) {
        this.logger = logger;
    },

    /**
     * 内部日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('Utils', message);
        }
    },

    /**
     * 生成随机整数
     * @param {number} min - 最小值
     * @param {number} max - 最大值
     * @returns {number} 随机整数
     */
    randomInt: function(min, max) {
        // 参数校验和边界处理
        if (typeof min !== 'number' || typeof max !== 'number') {
            return 0;
        }
        // 确保 min <= max
        if (min > max) {
            const temp = min;
            min = max;
            max = temp;
        }
        return Math.floor(Math.random() * (max - min + 1)) + min;
    },

    /**
     * 生成随机浮点数
     * @param {number} min - 最小值
     * @param {number} max - 最大值
     * @returns {number} 随机浮点数
     */
    randomFloat: function(min, max) {
        // 参数校验和边界处理
        if (typeof min !== 'number' || typeof max !== 'number') {
            return 0;
        }
        // 确保 min <= max
        if (min > max) {
            const temp = min;
            min = max;
            max = temp;
        }
        return Math.random() * (max - min) + min;
    },

    /**
     * 检查当前时间是否在指定范围内
     * @param {number} startHour - 开始小时 (0-23)
     * @param {number} endHour - 结束小时 (0-23)
     * @returns {boolean}
     */
    isInTimeRange: function(startHour, endHour) {
        // 参数校验：确保在 0-23 范围内
        startHour = Math.max(0, Math.min(23, startHour || 0));
        endHour = Math.max(0, Math.min(23, endHour || 0));

        const now = new Date();
        const hour = now.getHours();

        // 处理跨午夜情况（如 22:00 - 06:00）
        if (startHour > endHour) {
            return hour >= startHour || hour < endHour;
        }
        return hour >= startHour && hour < endHour;
    },

    /**
     * 获取当前时间字符串
     * @param {string} format - 格式 (可选: 'full', 'time', 'date')
     * @returns {string}
     */
    getCurrentTime: function(format) {
        const now = new Date();
        const pad = function(n) { return n < 10 ? '0' + n : n; };

        format = format || 'full';

        if (format === 'time') {
            return pad(now.getHours()) + ':' + pad(now.getMinutes()) + ':' + pad(now.getSeconds());
        } else if (format === 'date') {
            return now.getFullYear() + '-' + pad(now.getMonth() + 1) + '-' + pad(now.getDate());
        } else {
            return now.getFullYear() + '-' + pad(now.getMonth() + 1) + '-' + pad(now.getDate()) + ' ' +
                   pad(now.getHours()) + ':' + pad(now.getMinutes()) + ':' + pad(now.getSeconds());
        }
    },

    /**
     * 重试执行函数
     * @param {Function} fn - 要执行的函数
     * @param {Object} options - 选项
     * @param {number} options.maxRetries - 最大重试次数
     * @param {number} options.retryDelay - 重试延迟(ms)
     * @param {Function} options.shouldRetry - 判断是否需要重试的函数
     * @returns {any} 函数返回值
     */
    retry: function(fn, options) {
        // 参数校验
        if (typeof fn !== 'function') {
            throw new Error('fn 必须是一个函数');
        }

        options = options || {};
        const maxRetries = Math.max(1, options.maxRetries || 3);  // 至少执行1次
        const retryDelay = Math.max(0, options.retryDelay || 1000);
        const shouldRetry = options.shouldRetry || function(err) { return true; };

        let lastError = null;
        for (let i = 0; i < maxRetries; i++) {
            try {
                return fn();
            } catch (e) {
                lastError = e;
                const errorMsg = e && e.message ? e.message : String(e);
                this._log('warn', '执行失败，第 ' + (i + 1) + ' 次重试: ' + errorMsg);
                if (i < maxRetries - 1 && shouldRetry(e)) {
                    sleep(retryDelay);
                } else {
                    break;
                }
            }
        }
        // 确保 lastError 不为 null
        throw lastError || new Error('重试失败：未知错误');
    },

    /**
     * 带超时执行函数
     * @param {Function} fn - 要执行的函数
     * @param {number} timeout - 超时时间(ms)
     * @param {string} errorMsg - 超时错误信息
     * @returns {any}
     */
    timeout: function(fn, timeoutMs, errorMsg) {
        // 参数校验
        if (typeof fn !== 'function') {
            throw new Error('fn 必须是一个函数');
        }
        if (typeof timeoutMs !== 'number' || timeoutMs <= 0) {
            throw new Error('timeoutMs 必须是正数');
        }

        errorMsg = errorMsg || '操作超时';
        const startTime = Date.now();
        const result = fn();

        if (Date.now() - startTime > timeoutMs) {
            throw new Error(errorMsg);
        }
        return result;
    },

    /**
     * 等待条件满足
     * @param {Function} condition - 条件函数，返回true表示满足
     * @param {number} timeout - 超时时间(ms)
     * @param {number} checkInterval - 检查间隔(ms)
     * @returns {boolean} 是否在超时前满足条件
     */
    waitFor: function(condition, timeout, checkInterval) {
        // 参数校验
        if (typeof condition !== 'function') {
            throw new Error('condition 必须是一个函数');
        }

        timeout = Math.max(0, timeout || 10000);
        checkInterval = Math.max(100, checkInterval || 500);

        const startTime = Date.now();
        while (Date.now() - startTime < timeout) {
            try {
                if (condition()) {
                    return true;
                }
            } catch (e) {
                this._log('warn', '条件检查异常: ' + (e && e.message ? e.message : String(e)));
            }
            sleep(checkInterval);
        }
        return false;
    },

    /**
     * 检测网络是否可用
     * @returns {boolean}
     */
    isNetworkAvailable: function() {
        try {
            const response = http.get('http://www.baidu.com', {
                timeout: 3000
            });
            // 检查 response 是否有效
            if (!response) {
                return false;
            }
            const result = response.statusCode === 200;
            // 尝试关闭响应（如果方法存在）
            if (typeof response.close === 'function') {
                response.close();
            }
            return result;
        } catch (e) {
            return false;
        }
    },

    /**
     * 等待网络恢复
     * @param {number} timeout - 超时时间(ms)
     * @returns {boolean}
     */
    waitForNetwork: function(timeout) {
        timeout = timeout || 60000;
        const self = this;

        return this.waitFor(function() {
            return self.isNetworkAvailable();
        }, timeout, 3000);
    },

    /**
     * 获取设备信息
     * @returns {Object}
     */
    getDeviceInfo: function() {
        return {
            brand: device.brand,
            model: device.model,
            width: device.width,
            height: device.height,
            dpi: device.dpi,
            sdk: device.sdkInt,
            release: device.release,
            product: device.product,
            board: device.board
        };
    },

    /**
     * 保持屏幕唤醒
     * @param {number} minutes - 保持唤醒的分钟数
     */
    keepScreenOn: function(minutes) {
        minutes = minutes || 30;
        device.keepScreenOn(minutes * 60 * 1000);
    },

    /**
     * 取消屏幕唤醒保持
     */
    cancelScreenOn: function() {
        device.cancelKeepingAwake();
    },

    /**
     * 设置音量
     * @param {number} level - 音量级别 (0-15)
     */
    setVolume: function(level) {
        level = Math.max(0, Math.min(15, level));
        device.setMusicVolume(level);
    },

    /**
     * 静音
     */
    mute: function() {
        device.setMusicVolume(0);
    },

    /**
     * 振动反馈
     * @param {number} duration - 振动时长(ms)
     */
    vibrate: function(duration) {
        duration = duration || 100;
        device.vibrate(duration);
    },

    /**
     * 显示Toast提示
     * @param {string} message - 消息
     */
    toast: function(message) {
        toast(message);
    },

    /**
     * 显示长时间Toast
     * @param {string} message - 消息
     */
    toastLong: function(message) {
        toast(message, 'long');
    },

    /**
     * 通知提醒
     * @param {string} title - 标题
     * @param {string} content - 内容
     */
    notify: function(title, content) {
        // 发送系统通知
        try {
            app.sendBroadcast({
                action: 'android.intent.action.SEND',
                extras: {
                    'title': title,
                    'content': content
                }
            });
        } catch (e) {
            this._log('warn', '发送通知失败: ' + e.message);
        }
    },

    /**
     * 深拷贝对象
     * @param {Object} obj - 要拷贝的对象
     * @returns {Object}
     */
    deepClone: function(obj) {
        if (obj === null || typeof obj !== 'object') {
            return obj;
        }
        const copy = Array.isArray(obj) ? [] : {};
        for (const key in obj) {
            if (obj.hasOwnProperty(key)) {
                copy[key] = this.deepClone(obj[key]);
            }
        }
        return copy;
    },

    /**
     * 合并对象
     * @param {Object} target - 目标对象
     * @param {...Object} sources - 源对象
     * @returns {Object}
     */
    merge: function(target) {
        const sources = Array.prototype.slice.call(arguments, 1);
        sources.forEach(function(source) {
            if (source) {
                Object.keys(source).forEach(function(key) {
                    target[key] = source[key];
                });
            }
        });
        return target;
    },

    /**
     * 格式化文件大小
     * @param {number} bytes - 字节数
     * @returns {string}
     */
    formatSize: function(bytes) {
        if (bytes < 1024) return bytes + ' B';
        if (bytes < 1024 * 1024) return (bytes / 1024).toFixed(2) + ' KB';
        if (bytes < 1024 * 1024 * 1024) return (bytes / 1024 / 1024).toFixed(2) + ' MB';
        return (bytes / 1024 / 1024 / 1024).toFixed(2) + ' GB';
    },

    /**
     * 计算两点之间的距离
     * @param {number} x1 - 点1 x坐标
     * @param {number} y1 - 点1 y坐标
     * @param {number} x2 - 点2 x坐标
     * @param {number} y2 - 点2 y坐标
     * @returns {number}
     */
    distance: function(x1, y1, x2, y2) {
        return Math.sqrt(Math.pow(x2 - x1, 2) + Math.pow(y2 - y1, 2));
    },

    /**
     * 检查点是否在区域内
     * @param {number} x - 点x坐标
     * @param {number} y - 点y坐标
     * @param {Object} region - 区域 {x, y, width, height}
     * @returns {boolean}
     */
    isPointInRegion: function(x, y, region) {
        return x >= region.x && x <= region.x + region.width &&
               y >= region.y && y <= region.y + region.height;
    }
};

module.exports = Utils;
