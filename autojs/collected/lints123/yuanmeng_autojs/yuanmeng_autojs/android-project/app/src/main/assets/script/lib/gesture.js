/**
 * 手势操作模块 (优化版)
 * 提供模拟点击、滑动等手势操作
 * 优化: 减少默认延迟、添加快速模式、边界检查
 */

const Gesture = {
    // 默认配置（优化后的延迟）
    config: {
        randomOffset: 3,           // 减小随机偏移
        randomDelayMin: 200,       // 减小最小延迟
        randomDelayMax: 500,       // 减小最大延迟
        clickDuration: 50,         // 减小点击持续时间
        swipeDuration: 200,        // 减小滑动持续时间
        longPressDuration: 300,
        fastMode: false,           // 快速模式开关
        screenWidth: 1080,         // 默认屏幕宽度，init时自动获取
        screenHeight: 1920         // 默认屏幕高度，init时自动获取
    },

    init: function(options) {
        if (options) {
            this.config = Object.assign(this.config, options);
        }
        // 自动获取屏幕尺寸
        if (typeof device !== 'undefined') {
            this.config.screenWidth = device.width || this.config.screenWidth;
            this.config.screenHeight = device.height || this.config.screenHeight;
        }
    },

    _random: function(min, max) {
        // 边界检查：确保 min <= max
        if (min > max) {
            const temp = min;
            min = max;
            max = temp;
        }
        // 边界检查：确保最小值不为负
        min = Math.max(0, min);
        max = Math.max(0, max);
        return Math.floor(Math.random() * (max - min + 1)) + min;
    },

    _getOffsetCoords: function(x, y) {
        const offset = this.config.randomOffset;
        let newX = x + this._random(-offset, offset);
        let newY = y + this._random(-offset, offset);
        // 边界检查：确保坐标在屏幕范围内
        newX = Math.max(0, Math.min(newX, this.config.screenWidth - 1));
        newY = Math.max(0, Math.min(newY, this.config.screenHeight - 1));
        return { x: newX, y: newY };
    },

    /**
     * 随机延迟（优化版）
     */
    randomDelay: function(min, max) {
        // 快速模式下使用更短的延迟
        if (this.config.fastMode) {
            min = 50;
            max = 150;
        } else {
            min = min !== undefined ? min : this.config.randomDelayMin;
            max = max !== undefined ? max : this.config.randomDelayMax;
        }
        const delay = this._random(min, max);
        sleep(delay);
        return delay;
    },

    /**
     * 快速延迟（用于非关键操作）
     */
    quickDelay: function() {
        sleep(this.config.fastMode ? 50 : 100);
    },

    /**
     * 点击坐标（优化版）
     */
    click: function(x, y, useOffset) {
        useOffset = useOffset !== false;
        let targetX = x;
        let targetY = y;

        if (useOffset) {
            const coords = this._getOffsetCoords(x, y);
            targetX = coords.x;
            targetY = coords.y;
        }

        press(targetX, targetY, this.config.clickDuration);
        return { x: targetX, y: targetY };
    },

    /**
     * 快速点击（无延迟）
     */
    quickClick: function(x, y) {
        press(x, y, 30);
        return { x: x, y: y };
    },

    clickCenter: function(region, useOffset) {
        // 边界检查：确保 region 有效
        if (!region || typeof region.x !== 'number' || typeof region.y !== 'number') {
            console.warn('[Gesture] clickCenter: 无效的 region 参数');
            return null;
        }
        const width = region.width || 0;
        const height = region.height || 0;
        const centerX = region.x + Math.floor(width / 2);
        const centerY = region.y + Math.floor(height / 2);
        return this.click(centerX, centerY, useOffset);
    },

    longPress: function(x, y, duration) {
        duration = duration || this.config.longPressDuration;
        const coords = this._getOffsetCoords(x, y);
        press(coords.x, coords.y, duration);
    },

    /**
     * 滑动（优化版）
     */
    swipe: function(startX, startY, endX, endY, duration) {
        duration = duration || this.config.swipeDuration;
        const start = this._getOffsetCoords(startX, startY);
        const end = this._getOffsetCoords(endX, endY);
        swipe(start.x, start.y, end.x, end.y, duration);
    },

    /**
     * 快速滑动
     */
    quickSwipe: function(startX, startY, endX, endY) {
        swipe(startX, startY, endX, endY, 100);
    },

    swipeUp: function(distance, centerX) {
        const w = device.width;
        const h = device.height;
        centerX = centerX || Math.floor(w / 2);
        const startY = Math.floor(h * 0.7);
        const endY = startY - distance;
        this.swipe(centerX, startY, centerX, endY);
    },

    swipeDown: function(distance, centerX) {
        const w = device.width;
        const h = device.height;
        centerX = centerX || Math.floor(w / 2);
        const startY = Math.floor(h * 0.3);
        const endY = startY + distance;
        this.swipe(centerX, startY, centerX, endY);
    },

    multiClick: function(x, y, count, interval) {
        interval = interval || (this.config.fastMode ? 50 : 100);
        for (let i = 0; i < count; i++) {
            this.click(x, y);
            if (i < count - 1) {
                sleep(interval);
            }
        }
    },

    /**
     * 设置快速模式
     */
    setFastMode: function(enabled) {
        this.config.fastMode = enabled;
    },

    /**
     * 智能延迟（根据操作类型自动调整）
     */
    smartDelay: function(operationType) {
        const delays = {
            'click': [100, 200],
            'swipe': [200, 400],
            'page_load': [500, 1000],
            'popup': [300, 500]
        };

        const range = delays[operationType] || [100, 200];
        let min = range[0];
        let max = range[1];
        if (this.config.fastMode) {
            min = Math.max(10, Math.floor(min / 3));  // 确保最小值不小于10
            max = Math.max(20, Math.floor(max / 3));  // 确保最小值不小于20
        }

        sleep(this._random(min, max));
    }
};

module.exports = Gesture;
