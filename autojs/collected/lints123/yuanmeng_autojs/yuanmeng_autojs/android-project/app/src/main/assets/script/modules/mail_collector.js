/**
 * 邮件领取模块
 * 自动领取游戏邮件中的奖励
 */

const MailCollector = {
    // 配置
    config: {
        enabled: true,
        useClaimAll: true,
        maxMails: 50,
        scrollTimes: 3
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    popupHandler: null,
    gameConfig: null,

    // 图片路径
    images: {
        mailBtn: null,
        claimAllBtn: null,
        claimBtn: null,
        closeBtn: null,
        lobbyFlag: null,
        redDot: null
    },

    /**
     * 初始化邮件领取模块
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
        if (options.useClaimAll !== undefined) this.config.useClaimAll = options.useClaimAll;
        if (options.maxMails) this.config.maxMails = options.maxMails;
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

        this.images.mailBtn = this._joinPath(imagesPath, imgs.buttons.mail);
        this.images.claimAllBtn = this._joinPath(imagesPath, imgs.buttons.claimAll);
        this.images.claimBtn = this._joinPath(imagesPath, imgs.buttons.claim);
        this.images.closeBtn = this._joinPath(imagesPath, imgs.buttons.close);
        this.images.lobbyFlag = this._joinPath(imagesPath, imgs.lobby.flag);
        this.images.redDot = this._joinPath(imagesPath, imgs.icons.redDot);
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('MailCollector', message);
        }
    },

    /**
     * 执行邮件领取
     * @returns {Object} {success: boolean, count: number}
     */
    run: function() {
        const result = { success: false, count: 0 };

        if (!this.config.enabled) {
            this._log('info', '邮件领取功能已禁用');
            result.success = true;
            return result;
        }

        this._log('info', '开始领取邮件');

        // 查找并点击邮件按钮
        if (!this._enterMailbox()) {
            this._log('warn', '无法进入邮箱');
            return result;
        }

        // 领取邮件
        if (this.config.useClaimAll) {
            result.count = this._claimAllMails();
        } else {
            result.count = this._claimMailsOneByOne();
        }

        // 返回大厅
        this._returnToLobby();

        result.success = true;
        this._log('info', '邮件领取完成，共领取 ' + result.count + ' 封');
        return result;
    },

    /**
     * 进入邮箱
     * @returns {boolean}
     */
    _enterMailbox: function() {
        if (!this.imageRecognition || !this.gesture) return false;

        // 查找邮件按钮
        const mailBtn = this.imageRecognition.findImage(this.images.mailBtn, {
            threshold: 0.7
        });

        if (!mailBtn) {
            // 尝试通过红点查找
            const redDotResult = this._findMailByRedDot();
            if (redDotResult) {
                this.gesture.clickCenter(redDotResult);
            } else {
                return false;
            }
        } else {
            this.gesture.clickCenter(mailBtn);
        }

        this.gesture.randomDelay(1000, 2000);

        // 处理可能的弹窗
        if (this.popupHandler) {
            this.popupHandler.handleAll();
        }

        return true;
    },

    /**
     * 通过红点查找邮件入口
     * @returns {Object|null}
     */
    _findMailByRedDot: function() {
        if (!this.imageRecognition || !this.gameConfig) return null;

        // 获取可能存在邮件按钮的区域
        const region = this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.rightPanel') : null;

        const redDot = this.imageRecognition.findRedDot(region);

        if (redDot) {
            return {
                x: redDot.x - 40,
                y: redDot.y + 20,
                width: 80,
                height: 40
            };
        }

        return null;
    },

    /**
     * 一键领取所有邮件
     * @returns {number} 领取的邮件数量
     */
    _claimAllMails: function() {
        if (!this.imageRecognition || !this.gesture) return 0;

        this._log('info', '使用一键领取');

        // 查找一键领取按钮
        const claimAllBtn = this.imageRecognition.findImage(this.images.claimAllBtn, {
            threshold: 0.7
        });

        if (claimAllBtn) {
            this.gesture.clickCenter(claimAllBtn);
            this.gesture.randomDelay(1000, 2000);

            // 处理领取结果弹窗
            this._handleClaimResult();

            return 1;  // 无法精确统计，返回1表示已执行
        }

        // 如果没有一键领取，退回到逐个领取
        this._log('info', '未找到一键领取按钮，逐个领取');
        return this._claimMailsOneByOne();
    },

    /**
     * 逐个领取邮件
     * @returns {number} 领取的邮件数量
     */
    _claimMailsOneByOne: function() {
        if (!this.imageRecognition || !this.gesture) return 0;

        this._log('info', '逐个领取邮件');
        let count = 0;
        let noNewMail = 0;

        for (let scroll = 0; scroll < this.config.scrollTimes; scroll++) {
            // 查找所有可领取的邮件
            let claimed = true;

            while (claimed && count < this.config.maxMails) {
                claimed = false;

                // 查找领取按钮
                const claimBtn = this.imageRecognition.findImage(this.images.claimBtn, {
                    threshold: 0.7
                });

                if (claimBtn) {
                    this._log('debug', '找到可领取邮件');
                    this.gesture.clickCenter(claimBtn);
                    this.gesture.randomDelay(500, 1000);

                    // 处理领取结果
                    this._handleClaimResult();

                    count++;
                    claimed = true;
                    noNewMail = 0;
                } else {
                    noNewMail++;

                    // 连续多次未找到可领取邮件，可能需要滚动
                    if (noNewMail >= 3) {
                        break;
                    }
                }
            }

            if (count >= this.config.maxMails) {
                break;
            }

            // 向下滚动查看更多邮件
            if (scroll < this.config.scrollTimes - 1) {
                this._scrollMailList();
                sleep(500);
            }
        }

        return count;
    },

    /**
     * 滚动邮件列表
     */
    _scrollMailList: function() {
        if (!this.gesture) return;

        const w = device.width;
        const h = device.height;

        // 向上滑动（查看下方内容）
        this.gesture.swipe(
            w / 2, h * 0.6,
            w / 2, h * 0.3,
            300
        );
    },

    /**
     * 处理领取结果弹窗
     */
    _handleClaimResult: function() {
        if (!this.popupHandler) return;

        sleep(300);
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
     * 检查是否有新邮件
     * @returns {boolean}
     */
    hasNewMail: function() {
        if (!this.imageRecognition) return false;

        // 查找邮件按钮上的红点
        const region = this.gameConfig && this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.rightPanel') : null;

        const redDot = this.imageRecognition.findRedDot(region);
        return redDot !== null;
    }
};

module.exports = MailCollector;
