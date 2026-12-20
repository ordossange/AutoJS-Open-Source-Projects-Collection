/**
 * 任务中心模块
 * 处理每日任务、每周任务、成就等任务奖励领取
 */

const TaskCenter = {
    // 配置
    config: {
        enabled: true,
        processDaily: true,
        processWeekly: true,
        processAchievement: true,
        maxScrollTimes: 5,
        maxClaims: 30
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    popupHandler: null,
    gameConfig: null,

    // 图片路径
    images: {
        taskBtn: null,
        dailyTab: null,
        weeklyTab: null,
        achievementTab: null,
        claimBtn: null,
        claimAllBtn: null,
        closeBtn: null,
        lobbyFlag: null,
        completedIcon: null,
        claimableIcon: null
    },

    // 任务类型
    taskTypes: ['daily', 'weekly', 'achievement'],

    /**
     * 初始化任务中心模块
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
        if (options.processDaily !== undefined) this.config.processDaily = options.processDaily;
        if (options.processWeekly !== undefined) this.config.processWeekly = options.processWeekly;
        if (options.processAchievement !== undefined) this.config.processAchievement = options.processAchievement;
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

        this.images.taskBtn = this._joinPath(imagesPath, imgs.buttons.task);
        this.images.dailyTab = this._joinPath(imagesPath, imgs.tasks.daily);
        this.images.weeklyTab = this._joinPath(imagesPath, imgs.tasks.weekly);
        this.images.achievementTab = this._joinPath(imagesPath, imgs.tasks.achievement);
        this.images.claimBtn = this._joinPath(imagesPath, imgs.buttons.claim);
        this.images.claimAllBtn = this._joinPath(imagesPath, imgs.buttons.claimAll);
        this.images.closeBtn = this._joinPath(imagesPath, imgs.buttons.close);
        this.images.lobbyFlag = this._joinPath(imagesPath, imgs.lobby.flag);
        this.images.completedIcon = this._joinPath(imagesPath, imgs.tasks.completed);
        this.images.claimableIcon = this._joinPath(imagesPath, imgs.tasks.claimable);
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('TaskCenter', message);
        }
    },

    /**
     * 执行任务中心操作
     * @returns {Object} {success: boolean, dailyCount: number, weeklyCount: number, achievementCount: number}
     */
    run: function() {
        const result = {
            success: false,
            dailyCount: 0,
            weeklyCount: 0,
            achievementCount: 0
        };

        if (!this.config.enabled) {
            this._log('info', '任务中心功能已禁用');
            result.success = true;
            return result;
        }

        this._log('info', '开始处理任务中心');

        // 进入任务中心
        if (!this._enterTaskCenter()) {
            this._log('warn', '无法进入任务中心');
            return result;
        }

        // 处理每日任务
        if (this.config.processDaily) {
            result.dailyCount = this._processTaskType('daily');
        }

        // 处理每周任务
        if (this.config.processWeekly) {
            result.weeklyCount = this._processTaskType('weekly');
        }

        // 处理成就
        if (this.config.processAchievement) {
            result.achievementCount = this._processTaskType('achievement');
        }

        // 返回大厅
        this._returnToLobby();

        result.success = true;
        const total = result.dailyCount + result.weeklyCount + result.achievementCount;
        this._log('info', '任务中心处理完成，共领取 ' + total + ' 个奖励');
        return result;
    },

    /**
     * 进入任务中心
     * @returns {boolean}
     */
    _enterTaskCenter: function() {
        if (!this.imageRecognition || !this.gesture) return false;

        // 查找任务按钮
        const taskBtn = this.imageRecognition.findImage(this.images.taskBtn, {
            threshold: 0.7
        });

        if (!taskBtn) {
            // 尝试通过红点查找
            const redDotResult = this._findTaskByRedDot();
            if (redDotResult) {
                this.gesture.clickCenter(redDotResult);
            } else {
                return false;
            }
        } else {
            this.gesture.clickCenter(taskBtn);
        }

        this.gesture.randomDelay(1000, 2000);

        // 处理可能的弹窗
        if (this.popupHandler) {
            this.popupHandler.handleAll();
        }

        return true;
    },

    /**
     * 通过红点查找任务入口
     * @returns {Object|null}
     */
    _findTaskByRedDot: function() {
        if (!this.imageRecognition || !this.gameConfig) return null;

        const region = this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.leftPanel') : null;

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
     * 处理指定类型的任务
     * @param {string} type - 任务类型 (daily/weekly/achievement)
     * @returns {number} 领取的奖励数量
     */
    _processTaskType: function(type) {
        if (!this.imageRecognition || !this.gesture) return 0;

        this._log('info', '处理 ' + type + ' 任务');

        // 切换到对应的标签页
        if (!this._switchToTab(type)) {
            this._log('warn', '无法切换到 ' + type + ' 标签');
            return 0;
        }

        this.gesture.randomDelay(500, 1000);

        // 尝试一键领取
        const claimAllCount = this._tryClaimAll();
        if (claimAllCount > 0) {
            return claimAllCount;
        }

        // 逐个领取
        return this._claimTasksOneByOne();
    },

    /**
     * 切换到指定标签页
     * @param {string} type - 任务类型
     * @returns {boolean}
     */
    _switchToTab: function(type) {
        if (!this.imageRecognition || !this.gesture) return false;

        let tabImage = null;
        switch (type) {
            case 'daily':
                tabImage = this.images.dailyTab;
                break;
            case 'weekly':
                tabImage = this.images.weeklyTab;
                break;
            case 'achievement':
                tabImage = this.images.achievementTab;
                break;
        }

        if (!tabImage) return false;

        // 查找标签
        const tab = this.imageRecognition.findImage(tabImage, {
            threshold: 0.7
        });

        if (tab) {
            this.gesture.clickCenter(tab);
            return true;
        }

        // 尝试使用固定位置点击
        this._clickTabByPosition(type);
        return true;
    },

    /**
     * 通过位置点击标签
     * @param {string} type - 任务类型
     */
    _clickTabByPosition: function(type) {
        if (!this.gesture) return;

        const w = device.width;
        let tabIndex = 0;

        switch (type) {
            case 'daily':
                tabIndex = 0;
                break;
            case 'weekly':
                tabIndex = 1;
                break;
            case 'achievement':
                tabIndex = 2;
                break;
        }

        // 假设标签在顶部，水平排列
        const tabWidth = w / 4;
        const x = tabWidth * tabIndex + tabWidth / 2;
        const y = 180;  // 假设标签在y=180位置

        this.gesture.click(x, y);
    },

    /**
     * 尝试一键领取
     * @returns {number}
     */
    _tryClaimAll: function() {
        if (!this.imageRecognition || !this.gesture) return 0;

        const claimAllBtn = this.imageRecognition.findImage(this.images.claimAllBtn, {
            threshold: 0.7
        });

        if (claimAllBtn) {
            this._log('info', '找到一键领取按钮');
            this.gesture.clickCenter(claimAllBtn);
            this.gesture.randomDelay(500, 1000);
            this._handleClaimResult();
            return 1;
        }

        return 0;
    },

    /**
     * 逐个领取任务奖励
     * @returns {number}
     */
    _claimTasksOneByOne: function() {
        if (!this.imageRecognition || !this.gesture) return 0;

        let count = 0;
        let noClaimable = 0;

        for (let scroll = 0; scroll < this.config.maxScrollTimes; scroll++) {
            let found = true;

            while (found && count < this.config.maxClaims) {
                found = false;

                // 查找可领取标识或领取按钮
                const claimBtn = this.imageRecognition.findImage(this.images.claimBtn, {
                    threshold: 0.7
                });

                if (claimBtn) {
                    this._log('debug', '找到可领取任务');
                    this.gesture.clickCenter(claimBtn);
                    this.gesture.randomDelay(300, 600);
                    this._handleClaimResult();
                    count++;
                    found = true;
                    noClaimable = 0;
                } else {
                    noClaimable++;
                    if (noClaimable >= 3) {
                        break;
                    }
                }
            }

            if (count >= this.config.maxClaims) {
                break;
            }

            // 滚动查看更多任务
            if (scroll < this.config.maxScrollTimes - 1) {
                this._scrollTaskList();
                sleep(500);
            }
        }

        return count;
    },

    /**
     * 滚动任务列表
     */
    _scrollTaskList: function() {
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

        this._log('info', '返回游戏大厅');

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
     * 检查是否有可领取的任务奖励
     * @returns {boolean}
     */
    hasClaimableTasks: function() {
        if (!this.imageRecognition) return false;

        const region = this.gameConfig && this.gameConfig.getRegion ?
            this.gameConfig.getRegion('lobby.leftPanel') : null;

        const redDot = this.imageRecognition.findRedDot(region);
        return redDot !== null;
    }
};

module.exports = TaskCenter;
