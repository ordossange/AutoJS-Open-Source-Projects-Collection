/**
 * 资源收集模块
 * 收集场景中的金币、钻石等资源
 */

const ResourceCollector = {
    // 配置
    config: {
        enabled: true,
        collectGold: true,
        collectDiamond: true,
        scanInterval: 500,
        maxScans: 10
    },

    // 依赖
    imageRecognition: null,
    gesture: null,
    logger: null,
    popupHandler: null,
    gameConfig: null,

    // 资源颜色配置
    resourceColors: {
        gold: '#FFD700',
        diamond: '#00BFFF',
        star: '#FFFF00'
    },

    // 图片路径
    images: {
        goldCoin: null,
        diamond: null,
        star: null
    },

    /**
     * 初始化资源收集模块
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
        if (options.collectGold !== undefined) this.config.collectGold = options.collectGold;
        if (options.collectDiamond !== undefined) this.config.collectDiamond = options.collectDiamond;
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

        if (imgs.icons) {
            this.images.goldCoin = this._joinPath(imagesPath, imgs.icons.goldCoin);
            this.images.diamond = this._joinPath(imagesPath, imgs.icons.diamond);
            this.images.star = this._joinPath(imagesPath, imgs.icons.star);
        }
    },

    /**
     * 日志
     */
    _log: function(level, message) {
        if (this.logger) {
            this.logger[level]('ResourceCollector', message);
        }
    },

    /**
     * 执行资源收集
     * @returns {Object} {success: boolean, gold: number, diamond: number, star: number}
     */
    run: function() {
        const result = {
            success: false,
            gold: 0,
            diamond: 0,
            star: 0
        };

        if (!this.config.enabled) {
            this._log('info', '资源收集功能已禁用');
            result.success = true;
            return result;
        }

        this._log('info', '开始收集资源');

        // 收集金币
        if (this.config.collectGold) {
            result.gold = this._collectResource('gold');
        }

        // 收集钻石
        if (this.config.collectDiamond) {
            result.diamond = this._collectResource('diamond');
        }

        // 收集星星
        result.star = this._collectResource('star');

        result.success = true;
        const total = result.gold + result.diamond + result.star;
        this._log('info', '资源收集完成，共收集 ' + total + ' 个资源');
        return result;
    },

    /**
     * 收集指定类型的资源
     * @param {string} resourceType - 资源类型 (gold/diamond/star)
     * @returns {number} 收集到的数量
     */
    _collectResource: function(resourceType) {
        if (!this.imageRecognition || !this.gesture) return 0;

        let count = 0;
        let noResource = 0;

        for (let scan = 0; scan < this.config.maxScans; scan++) {
            const resources = this._findResources(resourceType);

            if (resources.length === 0) {
                noResource++;
                if (noResource >= 2) {
                    break;
                }
                sleep(this.config.scanInterval);
                continue;
            }

            noResource = 0;

            // 收集找到的资源
            for (let i = 0; i < resources.length; i++) {
                const res = resources[i];

                this._log('debug', '收集 ' + resourceType + ' at (' + res.x + ',' + res.y + ')');
                this.gesture.click(res.x, res.y);
                this.gesture.randomDelay(200, 400);

                count++;

                // 处理可能的弹窗
                if (this.popupHandler) {
                    this.popupHandler.handle();
                }
            }
        }

        return count;
    },

    /**
     * 查找指定类型的资源
     * @param {string} resourceType - 资源类型
     * @returns {Array} 资源位置数组
     */
    _findResources: function(resourceType) {
        if (!this.imageRecognition) return [];

        const resources = [];

        // 方法1: 使用图片匹配
        const imageResult = this._findByImage(resourceType);
        if (imageResult) {
            resources.push(imageResult);
        }

        // 方法2: 使用颜色匹配
        const colorResult = this._findByColor(resourceType);
        if (colorResult) {
            // 避免重复
            let isDuplicate = false;
            for (let i = 0; i < resources.length; i++) {
                if (this._isNear(resources[i], colorResult, 50)) {
                    isDuplicate = true;
                    break;
                }
            }
            if (!isDuplicate) {
                resources.push(colorResult);
            }
        }

        return resources;
    },

    /**
     * 通过图片查找资源
     * @param {string} resourceType - 资源类型
     * @returns {Object|null}
     */
    _findByImage: function(resourceType) {
        if (!this.imageRecognition) return null;

        let imagePath = null;
        switch (resourceType) {
            case 'gold':
                imagePath = this.images.goldCoin;
                break;
            case 'diamond':
                imagePath = this.images.diamond;
                break;
            case 'star':
                imagePath = this.images.star;
                break;
        }

        if (!imagePath) return null;

        return this.imageRecognition.findImage(imagePath, {
            threshold: 0.7
        });
    },

    /**
     * 通过颜色查找资源
     * @param {string} resourceType - 资源类型
     * @returns {Object|null}
     */
    _findByColor: function(resourceType) {
        if (!this.imageRecognition) return null;

        let color = null;
        switch (resourceType) {
            case 'gold':
                color = this.resourceColors.gold;
                break;
            case 'diamond':
                color = this.resourceColors.diamond;
                break;
            case 'star':
                color = this.resourceColors.star;
                break;
        }

        if (!color) return null;

        return this.imageRecognition.findColor(color, {
            similarity: 0.85
        });
    },

    /**
     * 判断两个点是否相近
     * @param {Object} p1 - 点1
     * @param {Object} p2 - 点2
     * @param {number} threshold - 阈值
     * @returns {boolean}
     */
    _isNear: function(p1, p2, threshold) {
        threshold = threshold || 50;
        const dx = Math.abs(p1.x - p2.x);
        const dy = Math.abs(p1.y - p2.y);
        return dx < threshold && dy < threshold;
    },

    /**
     * 扫描并收集所有资源
     * @returns {number}
     */
    collectAll: function() {
        let count = 0;

        count += this._collectResource('gold');
        count += this._collectResource('diamond');
        count += this._collectResource('star');

        return count;
    },

    /**
     * 检查是否有可收集的资源
     * @returns {boolean}
     */
    hasResources: function() {
        if (!this.imageRecognition) return false;

        // 检查各种资源
        const resourceTypes = ['gold', 'diamond', 'star'];

        for (let i = 0; i < resourceTypes.length; i++) {
            const result = this._findByColor(resourceTypes[i]);
            if (result) {
                return true;
            }
        }

        return false;
    },

    /**
     * 持续收集资源（直到没有资源为止）
     * @param {number} maxDuration - 最大持续时间 (ms)
     * @returns {number}
     */
    continuousCollect: function(maxDuration) {
        maxDuration = maxDuration || 60000;
        const startTime = Date.now();
        let total = 0;

        while (Date.now() - startTime < maxDuration) {
            const count = this.collectAll();
            if (count === 0) {
                break;
            }
            total += count;
            sleep(this.config.scanInterval);
        }

        return total;
    }
};

module.exports = ResourceCollector;
