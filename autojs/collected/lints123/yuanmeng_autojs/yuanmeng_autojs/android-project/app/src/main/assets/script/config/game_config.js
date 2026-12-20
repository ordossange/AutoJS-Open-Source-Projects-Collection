/**
 * 游戏特定配置
 * 元梦之星相关配置
 */

const GameConfig = {
    // 游戏基本信息
    game: {
        name: '元梦之星',
        packageName: 'com.tencent.tmgp.yuanmengzhixing',  // 游戏包名
        mainActivity: 'com.tencent.tmgp.yuanmengzhixing.MainActivity', // 主Activity
        launchWaitTime: 30000  // 启动等待时间 (ms)
    },

    // 图片资源路径配置
    images: {
        // 主界面
        lobby: {
            flag: 'main_lobby/lobby_flag.png',      // 主大厅特征图
            logo: 'main_lobby/lobby_logo.png'       // 游戏logo
        },

        // 按钮
        buttons: {
            mail: 'buttons/mail_btn.png',           // 邮件按钮
            task: 'buttons/task_btn.png',           // 任务按钮
            sign: 'buttons/sign_btn.png',           // 签到入口
            claim: 'buttons/claim_btn.png',         // 领取按钮
            claimAll: 'buttons/claim_all_btn.png',  // 一键领取
            close: 'buttons/close_btn.png',         // 关闭按钮
            confirm: 'buttons/confirm_btn.png',     // 确认按钮
            cancel: 'buttons/cancel_btn.png',       // 取消按钮
            back: 'buttons/back_btn.png'            // 返回按钮
        },

        // 图标
        icons: {
            gameIcon: 'icons/game_icon.png',        // 桌面图标
            redDot: 'icons/red_dot.png',            // 红点
            goldCoin: 'icons/gold_coin.png',        // 金币
            diamond: 'icons/diamond.png',           // 钻石
            star: 'icons/star.png'                  // 星星
        },

        // 弹窗
        popups: {
            update: 'popups/update_popup.png',      // 更新提示
            networkError: 'popups/network_error.png', // 网络错误
            reward: 'popups/reward_popup.png',      // 奖励弹窗
            activity: 'popups/activity_popup.png',  // 活动弹窗
            announcement: 'popups/announcement.png' // 公告弹窗
        },

        // 任务
        tasks: {
            daily: 'tasks/daily_task.png',          // 每日任务标签
            weekly: 'tasks/weekly_task.png',        // 每周任务标签
            achievement: 'tasks/achievement.png',   // 成就标签
            completed: 'tasks/task_completed.png',  // 已完成标识
            claimable: 'tasks/task_claimable.png'   // 可领取标识
        }
    },

    // 界面区域配置 (基于1920x1080分辨率，自动缩放)
    regions: {
        // 主大厅区域
        lobby: {
            // 顶部区域 (资源显示)
            topBar: { x: 0, y: 0, width: 1080, height: 150 },
            // 左侧功能按钮区
            leftPanel: { x: 0, y: 150, width: 200, height: 800 },
            // 右侧功能按钮区
            rightPanel: { x: 880, y: 150, width: 200, height: 800 },
            // 底部区域
            bottomBar: { x: 0, y: 900, width: 1080, height: 180 },
            // 活动入口区 (红点检测)
            activityArea: { x: 0, y: 100, width: 1080, height: 300 }
        },

        // 邮件界面
        mail: {
            listArea: { x: 50, y: 200, width: 980, height: 600 },
            claimAllBtn: { x: 800, y: 850, width: 200, height: 80 }
        },

        // 签到界面
        sign: {
            calendarArea: { x: 100, y: 300, width: 880, height: 400 },
            claimBtn: { x: 390, y: 800, width: 300, height: 80 }
        },

        // 任务中心
        taskCenter: {
            tabArea: { x: 50, y: 150, width: 980, height: 100 },
            listArea: { x: 50, y: 250, width: 980, height: 600 }
        }
    },

    // 颜色配置 (用于颜色检测)
    colors: {
        redDot: '#FF0000',          // 红点颜色
        goldCoin: '#FFD700',        // 金币颜色
        diamond: '#00BFFF',         // 钻石颜色
        claimable: '#00FF00',       // 可领取标识颜色
        completed: '#808080'        // 已完成颜色
    },

    // 功能模块配置
    modules: {
        // 启动游戏
        launcher: {
            maxRetries: 3,
            launchTimeout: 60000,
            waitForLobby: 30000
        },

        // 每日签到
        dailySign: {
            enabled: true,
            checkRedDot: true
        },

        // 邮件领取
        mailCollector: {
            enabled: true,
            useClaimAll: true,      // 使用一键领取
            maxMails: 50            // 最大处理邮件数
        },

        // 任务中心
        taskCenter: {
            enabled: true,
            processDaily: true,     // 处理每日任务
            processWeekly: true,    // 处理每周任务
            processAchievement: true // 处理成就
        },

        // 活动奖励
        activity: {
            enabled: true,
            checkBanners: true,     // 检查横幅活动
            checkIcons: true        // 检查图标活动
        },

        // 资源收集
        resourceCollector: {
            enabled: true,
            collectGold: true,      // 收集金币
            collectDiamond: true    // 收集钻石
        },

        // 弹窗处理
        popupHandler: {
            enabled: true,
            checkInterval: 500,     // 检查间隔 (ms)
            knownPopups: [
                'update_popup',
                'announcement',
                'activity_popup'
            ]
        }
    },

    // 异常处理配置
    errorHandling: {
        // 网络错误
        networkError: {
            maxRetries: 3,
            retryDelay: 5000,
            waitForRecovery: 60000
        },

        // 卡死检测
        stuckDetection: {
            enabled: true,
            checkInterval: 10000,   // 检查间隔 (ms)
            sameScreenCount: 5      // 相同屏幕次数阈值
        },

        // 崩溃恢复
        crashRecovery: {
            enabled: true,
            restartGame: true,
            maxRestarts: 2
        }
    },

    /**
     * 获取图片完整路径
     * @param {string} keyPath - 图片路径键，如 'buttons.mail'
     * @param {string} imagesPath - 图片根目录
     * @returns {string}
     */
    getImagePath: function(keyPath, imagesPath) {
        const keys = keyPath.split('.');
        let current = this.images;

        for (let i = 0; i < keys.length; i++) {
            if (current[keys[i]]) {
                current = current[keys[i]];
            } else {
                return null;
            }
        }

        return imagesPath + '/' + current;
    },

    /**
     * 获取区域配置 (自动缩放)
     * @param {string} keyPath - 区域路径键，如 'lobby.topBar'
     * @param {number} scale - 缩放比例
     * @returns {Object}
     */
    getRegion: function(keyPath, scale) {
        scale = scale || 1;
        const keys = keyPath.split('.');
        let current = this.regions;

        for (let i = 0; i < keys.length; i++) {
            if (current[keys[i]]) {
                current = current[keys[i]];
            } else {
                return null;
            }
        }

        // 应用缩放
        return {
            x: Math.floor(current.x * scale),
            y: Math.floor(current.y * scale),
            width: Math.floor(current.width * scale),
            height: Math.floor(current.height * scale)
        };
    },

    /**
     * 计算缩放比例
     * @param {number} designHeight - 设计高度 (默认1920)
     * @returns {number}
     */
    calculateScale: function(designHeight) {
        designHeight = designHeight || 1920;
        return device.height / designHeight;
    }
};

module.exports = GameConfig;
