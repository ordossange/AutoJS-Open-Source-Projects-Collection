/**
 * 游戏启动模块
 * 负责启动游戏并等待进入主大厅
 */

const GameLauncher = {
    // 配置
    config: {
        maxRetries: 3,
        launchTimeout: 60000,
        waitForLobby: 30000,
        checkInterval: 2000
    },

    // 游戏信息
    gameInfo: {
        packageName: '',
        mainActivity: '',
        name: ''
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    popupHandler: null,
    gameConfig: null,

    // 大厅特征图路径
    lobbyFlagImage: null,

    /**
     * 初始化游戏启动器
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
            this._initGameInfo();
        }

        // 覆盖默认配置
        if (options.maxRetries) this.config.maxRetries = options.maxRetries;
        if (options.launchTimeout) this.config.launchTimeout = options.launchTimeout;
        if (options.waitForLobby) this.config.waitForLobby = options.waitForLobby;
    },

    /**
     * 初始化游戏信息
     */
    _initGameInfo: function() {
        if (this.gameConfig && this.gameConfig.game) {
            this.gameInfo.packageName = this.gameConfig.game.packageName;
            this.gameInfo.mainActivity = this.gameConfig.game.mainActivity;
            this.gameInfo.name = this.gameConfig.game.name;
        }

        if (this.gameConfig && this.gameConfig.images && this.gameConfig.images.lobby) {
            const imagesPath = this.gameConfig.imagesPath || '';
            this.lobbyFlagImage = imagesPath + '/' + this.gameConfig.images.lobby.flag;
        }
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('GameLauncher', message);
        }
    },

    /**
     * 启动游戏
     * @returns {boolean} 是否成功启动并进入大厅
     */
    launch: function() {
        this._log('info', '开始启动游戏: ' + this.gameInfo.name);

        // 检查游戏是否已在运行
        if (this._isGameRunning()) {
            this._log('info', '游戏已在运行中');

            // 检查是否在大厅
            if (this._isInLobby()) {
                this._log('info', '已在游戏大厅');
                return true;
            }

            // 尝试返回大厅
            if (this._returnToLobby()) {
                return true;
            }
        }

        // 启动游戏
        for (var attempt = 1; attempt <= this.config.maxRetries; attempt++) {
            this._log('info', '启动尝试 ' + attempt + '/' + this.config.maxRetries);

            // 方法1: 通过包名启动
            var launchSuccess = this._launchByPackage();
            if (launchSuccess) {
                // 等待进入大厅
                if (this._waitForLobby()) {
                    this._log('info', '成功进入游戏大厅');
                    return true;
                }
            }

            // 处理可能的弹窗
            if (this.popupHandler) {
                this.popupHandler.handleAll();
            }

            // 方法2: 从桌面查找图标启动（作为备选方案）
            this._log('info', '尝试从桌面启动');
            if (this._launchFromDesktop()) {
                sleep(3000);
                if (this._waitForLobby()) {
                    this._log('info', '成功进入游戏大厅');
                    return true;
                }
            }

            // 等待一段时间后重试
            if (attempt < this.config.maxRetries) {
                this._log('info', '等待后重试...');
                sleep(2000);
            }
        }

        this._log('error', '启动游戏失败，已达到最大重试次数');
        return false;
    },

    /**
     * 检查游戏是否在运行
     * @returns {boolean}
     */
    _isGameRunning: function() {
        if (!this.gameInfo.packageName) return false;

        try {
            // 方法1：使用 currentPackage()（需要无障碍服务）
            var pkg = currentPackage();
            if (pkg === this.gameInfo.packageName) {
                return true;
            }
        } catch (e) {
            // 无障碍服务未开启，使用备用方法
        }

        try {
            // 方法2：通过 shell 命令检查（需要 adb 权限）
            var result = shell('pidof ' + this.gameInfo.packageName, true);
            if (result && result.code === 0 && result.result && result.result.trim() !== '') {
                return true;
            }
        } catch (e) {
            // 忽略错误
        }

        return false;
    },

    /**
     * 检查应用是否已安装
     * @param {string} packageName - 包名
     * @returns {boolean}
     */
    _isAppInstalled: function(packageName) {
        try {
            // 使用 pm 命令检查包是否存在
            var result = shell('pm list packages ' + packageName, true);
            if (result && result.code === 0) {
                return result.result && result.result.indexOf(packageName) >= 0;
            }
            // 备用方案：尝试获取应用信息
            var appInfo = app.getAppName(packageName);
            return !!appInfo;
        } catch (e) {
            // 如果无权限检查，假设已安装，让启动过程自行报错
            return true;
        }
    },

    /**
     * 通过包名启动游戏
     * @returns {boolean}
     */
    _launchByPackage: function() {
        // 检查游戏是否已安装
        if (!this._isAppInstalled(this.gameInfo.packageName)) {
            this._log('error', '游戏未安装: ' + this.gameInfo.packageName);
            return false;
        }

        try {
            // 优先使用 launchPackage
            launchPackage(this.gameInfo.packageName);
            this._log('info', '已发送启动指令');
            sleep(2000);
            return true;
        } catch (e) {
            this._log('warn', 'launchPackage启动失败: ' + e.message);

            // 尝试使用 intent 启动
            if (this.gameInfo.mainActivity) {
                try {
                    app.startActivity({
                        packageName: this.gameInfo.packageName,
                        className: this.gameInfo.mainActivity
                    });
                    this._log('info', '通过Intent启动成功');
                    return true;
                } catch (e2) {
                    this._log('error', 'Intent启动也失败: ' + e2.message);
                }
            }

            // 尝试使用 shell am start 启动
            try {
                var cmd = this.gameInfo.mainActivity
                    ? 'am start -n ' + this.gameInfo.packageName + '/' + this.gameInfo.mainActivity
                    : 'am start ' + this.gameInfo.packageName;
                shell(cmd, true);
                this._log('info', '通过shell启动成功');
                return true;
            } catch (e3) {
                this._log('error', 'Shell启动失败: ' + e3.message);
                return false;
            }
        }
    },

    /**
     * 从桌面启动游戏
     * @returns {boolean}
     */
    _launchFromDesktop: function() {
        if (!this.imageRecognition || !this.gesture || !this.gameConfig) return false;

        const imagesPath = this.gameConfig.imagesPath || '';
        const gameIcon = imagesPath + '/' + this.gameConfig.images.icons.gameIcon;

        // 返回桌面
        home();
        sleep(1000);

        // 尝试滑动查找图标
        for (let page = 0; page < 5; page++) {
            const iconPos = this.imageRecognition.findImage(gameIcon, {
                threshold: 0.7
            });

            if (iconPos) {
                this._log('info', '找到游戏图标，点击启动');
                this.gesture.clickCenter(iconPos);
                return true;
            }

            // 向左滑动查找下一页
            const w = device.width;
            const h = device.height;
            this.gesture.swipe(w * 0.8, h * 0.5, w * 0.2, h * 0.5);
            sleep(500);
        }

        return false;
    },

    /**
     * 等待进入大厅
     * @returns {boolean}
     */
    _waitForLobby: function() {
        if (!this.imageRecognition) {
            this._log('warn', '图像识别模块未初始化，使用固定等待');
            sleep(this.config.waitForLobby);
            return true;
        }

        this._log('info', '等待进入游戏大厅...');
        const startTime = Date.now();

        while (Date.now() - startTime < this.config.waitForLobby) {
            // 处理弹窗
            if (this.popupHandler) {
                this.popupHandler.handle();
            }

            // 检查是否在大厅
            if (this._isInLobby()) {
                return true;
            }

            sleep(this.config.checkInterval);
        }

        return false;
    },

    /**
     * 检查是否在游戏大厅
     * @returns {boolean}
     */
    _isInLobby: function() {
        if (!this.imageRecognition || !this.lobbyFlagImage) return false;

        const result = this.imageRecognition.findImage(this.lobbyFlagImage, {
            threshold: 0.7
        });

        return result !== null;
    },

    /**
     * 尝试返回大厅
     * @returns {boolean}
     */
    _returnToLobby: function() {
        if (!this.gesture) return false;

        this._log('info', '尝试返回游戏大厅');

        var startTime = Date.now();
        var maxBackAttempts = 10;
        var backCount = 0;

        // 多次按返回键，带超时控制
        while (backCount < maxBackAttempts && Date.now() - startTime < this.config.waitForLobby) {
            back();
            backCount++;
            sleep(1000);

            // 处理可能的弹窗
            if (this.popupHandler) {
                this.popupHandler.handle();
            }

            if (this._isInLobby()) {
                this._log('info', '成功返回大厅，使用了 ' + backCount + ' 次返回');
                return true;
            }
        }

        this._log('warn', '返回大厅失败，已尝试 ' + backCount + ' 次返回');
        return false;
    },

    /**
     * 关闭游戏
     */
    close: function() {
        this._log('info', '关闭游戏');

        try {
            // 返回桌面
            home();
            sleep(500);
        } catch (e) {
            this._log('warn', '返回桌面失败: ' + e.message);
        }

        // 强制停止游戏
        if (this.gameInfo.packageName) {
            try {
                // 方法1: 使用 shell 命令（需要 root 或 adb 权限）
                shell('am force-stop ' + this.gameInfo.packageName, true);
                this._log('info', '已发送强制停止命令');
            } catch (e) {
                this._log('warn', 'am force-stop 失败: ' + e.message);

                // 方法2: 使用设置页面关闭（兼容无 root 设备）
                try {
                    app.openAppSetting(this.gameInfo.packageName);
                    sleep(2000);
                    // 点击"强制停止"按钮（需要根据实际设备适配）
                    var stopBtn = text('强制停止').findOne(3000);
                    if (stopBtn) {
                        stopBtn.click();
                        sleep(500);
                        var confirmBtn = text('确定').findOne(2000);
                        if (confirmBtn) {
                            confirmBtn.click();
                        }
                    }
                    home();
                } catch (e2) {
                    this._log('warn', '通过设置关闭也失败: ' + e2.message);
                }
            }
        }
    },

    /**
     * 重启游戏
     * @returns {boolean}
     */
    restart: function() {
        this._log('info', '重启游戏');
        this.close();
        sleep(2000);
        return this.launch();
    },

    /**
     * 确保在游戏中
     * @returns {boolean}
     */
    ensureInGame: function() {
        if (this._isGameRunning()) {
            return true;
        }
        return this.launch();
    },

    /**
     * 确保在大厅
     * @returns {boolean}
     */
    ensureInLobby: function() {
        if (this._isInLobby()) {
            return true;
        }

        if (this._isGameRunning()) {
            return this._returnToLobby();
        }

        return this.launch();
    }
};

module.exports = GameLauncher;
