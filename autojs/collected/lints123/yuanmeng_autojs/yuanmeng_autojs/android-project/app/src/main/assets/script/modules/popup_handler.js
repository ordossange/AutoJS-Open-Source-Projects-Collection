/**
 * 弹窗处理模块
 * 检测并关闭游戏中的各种弹窗
 */

const PopupHandler = {
    // 配置
    config: {
        enabled: true,
        checkInterval: 500,
        maxAttempts: 3
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    gameConfig: null,

    // 已知弹窗列表
    knownPopups: [],

    /**
     * 初始化弹窗处理器
     * @param {Object} options - 配置选项
     */
    init: function(options) {
        options = options || {};

        if (options.imageRecognition) this.imageRecognition = options.imageRecognition;
        if (options.gesture) this.gesture = options.gesture;
        if (options.logger) this.logger = options.logger;
        if (options.gameConfig) this.gameConfig = options.gameConfig;
        if (options.enabled !== undefined) this.config.enabled = options.enabled;

        // 初始化已知弹窗列表
        this._initKnownPopups();
    },

    /**
     * 拼接图片路径（规范化处理）
     * @param {string} basePath - 基础路径
     * @param {string} fileName - 文件名
     * @returns {string}
     */
    _joinPath: function(basePath, fileName) {
        if (!basePath || !fileName) return fileName || '';
        // 移除basePath末尾的斜杠，确保只有一个斜杠
        basePath = basePath.replace(/[\/\\]+$/, '');
        return basePath + '/' + fileName;
    },

    /**
     * 初始化已知弹窗配置
     */
    _initKnownPopups: function() {
        if (!this.gameConfig) return;

        const imagesPath = this.gameConfig.imagesPath || '';
        const popups = this.gameConfig.images.popups || {};
        const buttons = this.gameConfig.images.buttons || {};

        this.knownPopups = [
            {
                name: 'update',
                detectImage: this._joinPath(imagesPath, popups.update),
                closeImage: this._joinPath(imagesPath, buttons.close),
                action: 'close'  // close, confirm, cancel
            },
            {
                name: 'announcement',
                detectImage: this._joinPath(imagesPath, popups.announcement),
                closeImage: this._joinPath(imagesPath, buttons.close),
                action: 'close'
            },
            {
                name: 'activity',
                detectImage: this._joinPath(imagesPath, popups.activity),
                closeImage: this._joinPath(imagesPath, buttons.close),
                action: 'close'
            },
            {
                name: 'networkError',
                detectImage: this._joinPath(imagesPath, popups.networkError),
                closeImage: this._joinPath(imagesPath, buttons.confirm),
                action: 'confirm'
            },
            {
                name: 'reward',
                detectImage: this._joinPath(imagesPath, popups.reward),
                closeImage: this._joinPath(imagesPath, buttons.confirm),
                action: 'confirm'
            }
        ];
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('PopupHandler', message);
        }
    },

    /**
     * 检测并处理弹窗
     * @returns {boolean} 是否处理了弹窗
     */
    handle: function() {
        if (!this.config.enabled) return false;

        for (let i = 0; i < this.knownPopups.length; i++) {
            const popup = this.knownPopups[i];

            // 检测弹窗是否存在
            if (this._detectPopup(popup)) {
                this._log('info', '检测到弹窗: ' + popup.name);
                return this._closePopup(popup);
            }
        }

        // 尝试通用关闭方法
        return this._tryGenericClose();
    },

    /**
     * 检测弹窗
     * @param {Object} popup - 弹窗配置
     * @returns {boolean}
     */
    _detectPopup: function(popup) {
        if (!this.imageRecognition || !popup.detectImage) return false;

        const result = this.imageRecognition.findImage(popup.detectImage, {
            threshold: 0.7
        });

        return result !== null;
    },

    /**
     * 关闭弹窗
     * @param {Object} popup - 弹窗配置
     * @returns {boolean}
     */
    _closePopup: function(popup) {
        if (!this.imageRecognition || !this.gesture) return false;

        // 尝试找到关闭按钮
        for (let attempt = 0; attempt < this.config.maxAttempts; attempt++) {
            const closeButton = this.imageRecognition.findImage(popup.closeImage, {
                threshold: 0.7
            });

            if (closeButton) {
                this._log('info', '点击关闭按钮: ' + popup.name);
                this.gesture.clickCenter(closeButton);
                this.gesture.randomDelay(500, 1000);

                // 验证是否关闭成功
                if (!this._detectPopup(popup)) {
                    return true;
                }
            }

            // 尝试备用关闭方法
            if (this._tryBackupClose(popup)) {
                return true;
            }
        }

        return false;
    },

    /**
     * 尝试备用关闭方法
     * @param {Object} popup - 弹窗配置
     * @returns {boolean}
     */
    _tryBackupClose: function(popup) {
        if (!this.gesture) return false;

        // 方法1: 返回键
        if (popup.action === 'close' || popup.action === 'back') {
            back();
            sleep(500);
            if (!this._detectPopup(popup)) {
                return true;
            }
        }

        // 方法2: 点击屏幕边缘
        const w = device.width;
        const h = device.height;

        // 点击右上角区域
        this.gesture.click(w - 50, 50 + Math.random() * 50);
        sleep(500);

        return !this._detectPopup(popup);
    },

    /**
     * 尝试通用关闭方法
     * @returns {boolean}
     */
    _tryGenericClose: function() {
        if (!this.imageRecognition || !this.gesture || !this.gameConfig) return false;

        const imagesPath = this.gameConfig.imagesPath || '';
        const buttons = this.gameConfig.images.buttons || {};

        // 尝试查找通用关闭按钮
        const closeButton = this.imageRecognition.findImage(this._joinPath(imagesPath, buttons.close), {
            threshold: 0.7
        });

        if (closeButton) {
            this._log('info', '找到通用关闭按钮');
            this.gesture.clickCenter(closeButton);
            this.gesture.randomDelay(500, 1000);
            return true;
        }

        // 尝试查找确认按钮
        const confirmButton = this.imageRecognition.findImage(this._joinPath(imagesPath, buttons.confirm), {
            threshold: 0.7
        });

        if (confirmButton) {
            this._log('info', '找到确认按钮');
            this.gesture.clickCenter(confirmButton);
            this.gesture.randomDelay(500, 1000);
            return true;
        }

        return false;
    },

    /**
     * 循环处理所有弹窗
     * @param {number} maxLoops - 最大循环次数
     * @returns {number} 处理的弹窗数量
     */
    handleAll: function(maxLoops) {
        maxLoops = maxLoops || 10;
        let count = 0;

        for (let i = 0; i < maxLoops; i++) {
            if (this.handle()) {
                count++;
                sleep(this.config.checkInterval);
            } else {
                break;
            }
        }

        if (count > 0) {
            this._log('info', '共处理 ' + count + ' 个弹窗');
        }

        return count;
    },

    /**
     * 添加自定义弹窗配置
     * @param {Object} popupConfig - 弹窗配置
     */
    addPopup: function(popupConfig) {
        this.knownPopups.push(popupConfig);
    },

    /**
     * 处理网络错误弹窗
     * @returns {boolean}
     */
    handleNetworkError: function() {
        if (!this.imageRecognition || !this.gesture || !this.gameConfig) return false;

        const imagesPath = this.gameConfig.imagesPath || '';
        const popups = this.gameConfig.images.popups || {};
        const buttons = this.gameConfig.images.buttons || {};

        // 检测网络错误弹窗
        const errorPopup = this.imageRecognition.findImage(this._joinPath(imagesPath, popups.networkError), {
            threshold: 0.7
        });

        if (errorPopup) {
            this._log('warn', '检测到网络错误弹窗');

            // 点击重试或确认按钮
            const retryBtn = this.imageRecognition.findImage(this._joinPath(imagesPath, buttons.confirm), {
                threshold: 0.7
            });

            if (retryBtn) {
                this.gesture.clickCenter(retryBtn);
                this.gesture.randomDelay(2000, 3000);
                return true;
            }
        }

        return false;
    },

    /**
     * 等待弹窗消失
     * @param {string} popupName - 弹窗名称
     * @param {number} timeout - 超时时间 (ms)
     * @returns {boolean}
     */
    waitForPopupGone: function(popupName, timeout) {
        timeout = timeout || 10000;
        const startTime = Date.now();

        const popup = this.knownPopups.find(function(p) { return p.name === popupName; });
        if (!popup) return true;

        while (Date.now() - startTime < timeout) {
            if (!this._detectPopup(popup)) {
                return true;
            }
            sleep(this.config.checkInterval);
        }

        return false;
    }
};

module.exports = PopupHandler;
