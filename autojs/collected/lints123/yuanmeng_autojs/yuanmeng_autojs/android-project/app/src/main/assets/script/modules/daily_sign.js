/**
 * 每日签到模块
 * 自动完成每日签到
 */

const DailySign = {
    // 配置
    config: {
        enabled: true,
        checkRedDot: true,
        maxRetries: 3
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    popupHandler: null,
    gameConfig: null,

    // 图片路径
    images: {
        signBtn: null,
        lobbyFlag: null,
        claimBtn: null,
        claimAllBtn: null,
        closeBtn: null
    },

    /**
     * 初始化签到模块
     * @param {Object} options - 配置选项
     */
    init: function(options) {
        options = options || {};

        if (options.imageRecognition) this.imageRecognition = options.imageRecognition;
        if (options.gesture) this.gesture = options.gesture;
        if (options.logger) this.logger = options.logger;
        if (options.popupHandler) this.popupHandler = options.popupHandler;
        if (options.gameConfig) {
            this.gameConfig = options.gameConfig;
            this._initImages();
        }

        if (options.enabled !== undefined) this.config.enabled = options.enabled;
        if (options.checkRedDot !== undefined) this.config.checkRedDot = options.checkRedDot;
    },

    /**
     * 拼接图片路径（规范化处理）
     * @param {string} basePath - 基础路径
     * @param {string} fileName - 文件名
     * @returns {string}
     */
    _joinPath: function(basePath, fileName) {
        if (!basePath || !fileName) return fileName || '';
        basePath = basePath.replace(/[\/\\]+$/, '');
        return basePath + '/' + fileName;
    },

    /**
     * 初始化图片路径
     */
    _initImages: function() {
        if (!this.gameConfig) return;

        const imagesPath = this.gameConfig.imagesPath || '';
        const imgs = this.gameConfig.images;

        this.images.signBtn = this._joinPath(imagesPath, imgs.buttons.sign);
        this.images.claimBtn = this._joinPath(imagesPath, imgs.buttons.claim);
        this.images.claimAllBtn = this._joinPath(imagesPath, imgs.buttons.claimAll);
        this.images.closeBtn = this._joinPath(imagesPath, imgs.buttons.close);
        this.images.lobbyFlag = this._joinPath(imagesPath, imgs.lobby.flag);
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('DailySign', message);
        }
    },

    /**
     * 执行签到
     * @returns {boolean} 是否成功签到
     */
    run: function() {
        if (!this.config.enabled) {
            this._log('info', '签到功能已禁用');
            return true;
        }

        this._log('info', '开始执行每日签到');

        // 查找签到入口
        const signEntry = this._findSignEntry();
        if (!signEntry) {
            this._log('warn', '未找到签到入口，可能已签到');
            return true;  // 可能已经签到过了
        }

        // 点击签到入口
        this._log('info', '点击签到入口');
        this.gesture.clickCenter(signEntry);
        this.gesture.randomDelay(1000, 2000);

        // 处理可能的弹窗
        if (this.popupHandler) {
            this.popupHandler.handleAll();
        }

        // 执行签到
        const signed = this._doSign();

        // 返回大厅
        this._returnToLobby();

        return signed;
    },

    /**
     * 查找签到入口
     * @returns {Object|null} 入口位置
     */
    _findSignEntry: function() {
        if (!this.imageRecognition || !this.images.signBtn) return null;

        // 直接查找签到按钮
        let result = this.imageRecognition.findImage(this.images.signBtn, {
            threshold: 0.7
        });

        if (result) {
            return result;
        }

        // 如果启用了红点检测，查找带红点的区域
        if (this.config.checkRedDot && this.gameConfig) {
            result = this._findSignByRedDot();
            if (result) {
                return result;
            }
        }

        return null;
    },

    /**
     * 通过红点查找签到入口
     * @returns {Object|null}
     */
    _findSignByRedDot: function() {
        if (!this.imageRecognition) return null;

        // 在可能的签到入口区域查找红点
        const redDot = this.imageRecognition.findRedDot();

        if (redDot) {
            // 找到红点后，点击红点附近的区域
            this._log('debug', '在位置 (' + redDot.x + ',' + redDot.y + ') 发现红点');

            // 返回红点位置作为点击目标（偏移一下点击红点左下方的按钮）
            return {
                x: redDot.x - 50,
                y: redDot.y + 30,
                width: 100,
                height: 50
            };
        }

        return null;
    },

    /**
     * 执行签到操作
     * @returns {boolean}
     */
    _doSign: function() {
        if (!this.imageRecognition || !this.gesture) return false;

        this._log('info', '执行签到操作');

        // 查找领取按钮
        for (let attempt = 0; attempt < this.config.maxRetries; attempt++) {
            // 尝试查找签到按钮
            const claimBtn = this.imageRecognition.findImage(this.images.claimBtn, {
                threshold: 0.7
            });

            if (claimBtn) {
                this._log('info', '找到签到按钮，点击签到');
                this.gesture.clickCenter(claimBtn);
                this.gesture.randomDelay(1000, 2000);

                // 处理签到成功弹窗
                this._handleSignResult();
                return true;
            }

            // 尝试查找一键领取
            const claimAllBtn = this.imageRecognition.findImage(this.images.claimAllBtn, {
                threshold: 0.7
            });

            if (claimAllBtn) {
                this._log('info', '找到一键领取按钮');
                this.gesture.clickCenter(claimAllBtn);
                this.gesture.randomDelay(1000, 2000);
                this._handleSignResult();
                return true;
            }

            // 可能是日历形式的签到，点击今天的日期
            if (attempt === 0) {
                this._tryCalendarSign();
            }

            sleep(1000);
        }

        this._log('warn', '未找到签到按钮，可能已签到');
        return true;  // 假定已签到
    },

    /**
     * 尝试日历形式签到
     */
    _tryCalendarSign: function() {
        if (!this.gesture || !this.gameConfig) return;

        this._log('info', '尝试日历签到');

        // 获取签到区域配置
        const region = this.gameConfig.getRegion ?
            this.gameConfig.getRegion('sign.calendarArea') : null;

        if (region) {
            // 计算今天的位置（假设是横向7天的日历）
            const today = new Date().getDate();
            const dayIndex = (today - 1) % 7;  // 周几
            const cellWidth = region.width / 7;
            const clickX = region.x + cellWidth * dayIndex + cellWidth / 2;
            const clickY = region.y + region.height / 2;

            this.gesture.click(clickX, clickY);
            this.gesture.randomDelay(500, 1000);
        } else {
            // 使用屏幕中央点击
            const w = device.width;
            const h = device.height;
            this.gesture.click(w / 2, h / 2);
            this.gesture.randomDelay(500, 1000);
        }
    },

    /**
     * 处理签到结果
     */
    _handleSignResult: function() {
        if (!this.popupHandler) return;

        // 处理可能的奖励弹窗
        sleep(500);
        this.popupHandler.handleAll();
    },

    /**
     * 返回游戏大厅
     */
    _returnToLobby: function() {
        if (!this.imageRecognition || !this.gesture) return;

        this._log('info', '返回游戏大厅');

        for (let i = 0; i < 5; i++) {
            // 检查是否已在大厅
            if (this.imageRecognition.hasImage(this.images.lobbyFlag, 0.7)) {
                return;
            }

            // 尝试点击关闭按钮
            const closeBtn = this.imageRecognition.findImage(this.images.closeBtn, {
                threshold: 0.7
            });

            if (closeBtn) {
                this.gesture.clickCenter(closeBtn);
                this.gesture.randomDelay(500, 1000);
                continue;
            }

            // 使用返回键
            back();
            this.gesture.randomDelay(500, 1000);

            // 处理弹窗
            if (this.popupHandler) {
                this.popupHandler.handle();
            }
        }
    },

    /**
     * 检查是否需要签到
     * @returns {boolean}
     */
    needSign: function() {
        if (!this.config.checkRedDot) return true;

        // 查找签到入口的红点
        const redDot = this._findSignByRedDot();
        return redDot !== null;
    }
};

module.exports = DailySign;
