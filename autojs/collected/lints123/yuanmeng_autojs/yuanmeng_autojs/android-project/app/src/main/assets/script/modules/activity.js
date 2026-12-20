/**
 * 活动奖励模块
 * 检测并领取大厅中的活动奖励
 */

const Activity = {
    // 配置
    config: {
        enabled: true,
        checkBanners: true,
        checkIcons: true,
        maxActivities: 10,
        scrollTimes: 2
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    popupHandler: null,
    gameConfig: null,

    // 图片路径
    images: {
        closeBtn: null,
        claimBtn: null,
        claimAllBtn: null,
        lobbyFlag: null,
        redDot: null
    },

    /**
     * 初始化活动模块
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
        if (options.checkBanners !== undefined) this.config.checkBanners = options.checkBanners;
        if (options.checkIcons !== undefined) this.config.checkIcons = options.checkIcons;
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

        this.images.closeBtn = this._joinPath(imagesPath, imgs.buttons.close);
        this.images.claimBtn = this._joinPath(imagesPath, imgs.buttons.claim);
        this.images.claimAllBtn = this._joinPath(imagesPath, imgs.buttons.claimAll);
        this.images.lobbyFlag = this._joinPath(imagesPath, imgs.lobby.flag);
        this.images.redDot = this._joinPath(imagesPath, imgs.icons.redDot);
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('Activity', message);
        }
    },

    /**
     * 执行活动奖励领取
     * @returns {Object} {success: boolean, count: number}
     */
    run: function() {
        const result = { success: false, count: 0 };

        if (!this.config.enabled) {
            this._log('info', '活动奖励功能已禁用');
            result.success = true;
            return result;
        }

        this._log('info', '开始检查活动奖励');

        // 检查横幅活动
        if (this.config.checkBanners) {
            result.count += this._checkBannerActivities();
        }

        // 检查图标活动
        if (this.config.checkIcons) {
            result.count += this._checkIconActivities();
        }

        result.success = true;
        this._log('info', '活动奖励检查完成，共领取 ' + result.count + ' 个');
        return result;
    },

    /**
     * 检查横幅类活动
     * @returns {number} 领取的奖励数量
     */
    _checkBannerActivities: function() {
        if (!this.imageRecognition || !this.gesture) return 0;

        let count = 0;

        // 获取活动区域
        const region = this.gameConfig && this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.activityArea') : null;

        // 查找红点标识
        const redDots = this._findAllRedDots(region);

        for (let i = 0; i < redDots.length && i < this.config.maxActivities; i++) {
            const dot = redDots[i];

            this._log('debug', '发现横幅活动红点: (' + dot.x + ',' + dot.y + ')');

            // 点击红点附近区域
            this.gesture.click(dot.x, dot.y + 50);
            this.gesture.randomDelay(1000, 2000);

            // 处理活动页面
            if (this._processActivityPage()) {
                count++;
            }

            // 返回大厅
            this._returnToLobby();
            this.gesture.randomDelay(500, 1000);
        }

        return count;
    },

    /**
     * 检查图标类活动
     * @returns {number}
     */
    _checkIconActivities: function() {
        if (!this.imageRecognition || !this.gesture) return 0;

        let count = 0;

        // 在侧边栏区域查找红点
        const leftRegion = this.gameConfig && this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.leftPanel') : null;

        const rightRegion = this.gameConfig && this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.rightPanel') : null;

        // 检查左侧
        if (leftRegion) {
            count += this._checkRegionActivities(leftRegion);
        }

        // 检查右侧
        if (rightRegion) {
            count += this._checkRegionActivities(rightRegion);
        }

        return count;
    },

    /**
     * 检查指定区域的活动
     * @param {Object} region - 区域
     * @returns {number}
     */
    _checkRegionActivities: function(region) {
        if (!this.imageRecognition || !this.gesture) return 0;

        let count = 0;
        const redDots = this._findAllRedDots(region);

        for (let i = 0; i < redDots.length && i < 5; i++) {
            const dot = redDots[i];

            this._log('debug', '发现图标活动红点');

            // 点击红点下方的按钮
            this.gesture.click(dot.x, dot.y + 30);
            this.gesture.randomDelay(1000, 2000);

            // 处理活动页面
            if (this._processActivityPage()) {
                count++;
            }

            // 返回大厅
            this._returnToLobby();
            this.gesture.randomDelay(500, 1000);
        }

        return count;
    },

    /**
     * 查找所有红点
     * @param {Object} region - 搜索区域
     * @returns {Array}
     */
    _findAllRedDots: function(region) {
        if (!this.imageRecognition) return [];

        const dots = [];
        const screen = this.imageRecognition.captureScreen();

        // 使用颜色查找红点
        // 由于Auto.js限制，这里简化处理，只返回一个点
        const dot = this.imageRecognition.findRedDot(region);
        if (dot) {
            dots.push(dot);
        }

        return dots;
    },

    /**
     * 处理活动页面
     * @returns {boolean} 是否领取了奖励
     */
    _processActivityPage: function() {
        if (!this.imageRecognition || !this.gesture) return false;

        let claimed = false;

        // 处理可能的弹窗
        if (this.popupHandler) {
            this.popupHandler.handleAll();
        }

        // 查找领取按钮
        for (let i = 0; i < 3; i++) {
            // 尝试一键领取
            const claimAllBtn = this.imageRecognition.findImage(this.images.claimAllBtn, {
                threshold: 0.7
            });

            if (claimAllBtn) {
                this._log('info', '找到一键领取按钮');
                this.gesture.clickCenter(claimAllBtn);
                this.gesture.randomDelay(500, 1000);
                this._handleClaimResult();
                claimed = true;
                continue;
            }

            // 尝试单个领取
            const claimBtn = this.imageRecognition.findImage(this.images.claimBtn, {
                threshold: 0.7
            });

            if (claimBtn) {
                this._log('debug', '找到领取按钮');
                this.gesture.clickCenter(claimBtn);
                this.gesture.randomDelay(300, 600);
                this._handleClaimResult();
                claimed = true;
                continue;
            }

            break;
        }

        // 如果页面需要滑动，尝试滑动查找
        if (!claimed) {
            for (let s = 0; s < this.config.scrollTimes; s++) {
                this._scrollPage();
                sleep(500);

                const claimBtn = this.imageRecognition.findImage(this.images.claimBtn, {
                    threshold: 0.7
                });

                if (claimBtn) {
                    this.gesture.clickCenter(claimBtn);
                    this.gesture.randomDelay(300, 600);
                    this._handleClaimResult();
                    claimed = true;
                    break;
                }
            }
        }

        return claimed;
    },

    /**
     * 滑动页面
     */
    _scrollPage: function() {
        if (!this.gesture) return;

        const w = device.width;
        const h = device.height;

        this.gesture.swipe(
            w / 2, h * 0.7,
            w / 2, h * 0.4,
            300
        );
    },

    /**
     * 处理领取结果
     */
    _handleClaimResult: function() {
        if (!this.popupHandler) return;

        sleep(200);
        this.popupHandler.handle();
    },

    /**
     * 返回游戏大厅
     */
    _returnToLobby: function() {
        if (!this.imageRecognition || !this.gesture) return;

        for (let i = 0; i < 5; i++) {
            if (this.imageRecognition.hasImage(this.images.lobbyFlag, 0.7)) {
                return;
            }

            const closeBtn = this.imageRecognition.findImage(this.images.closeBtn, {
                threshold: 0.7
            });

            if (closeBtn) {
                this.gesture.clickCenter(closeBtn);
                this.gesture.randomDelay(500, 1000);
                continue;
            }

            back();
            this.gesture.randomDelay(500, 1000);

            if (this.popupHandler) {
                this.popupHandler.handle();
            }
        }
    },

    /**
     * 检查是否有活动奖励可领
     * @returns {boolean}
     */
    hasActivityRewards: function() {
        if (!this.imageRecognition) return false;

        // 在活动区域查找红点
        const region = this.gameConfig && this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.activityArea') : null;

        const dot = this.imageRecognition.findRedDot(region);
        return dot !== null;
    }
};

module.exports = Activity;
