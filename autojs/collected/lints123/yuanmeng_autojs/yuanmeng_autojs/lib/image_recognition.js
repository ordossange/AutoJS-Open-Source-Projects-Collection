/**
 * 图像识别模块 (优化版)
 * 基于OpenCV模板匹配和颜色识别
 * 优化: 截图缓存、模板预加载、批量查找
 */

const ImageRecognition = {
    // 默认配置
    config: {
        defaultThreshold: 0.8,
        screenScale: 1,
        imagesPath: '',
        cacheEnabled: true,         // 启用截图缓存
        cacheTimeout: 500,          // 缓存有效期(ms)
        preloadTemplates: true      // 预加载模板
    },

    // 缓存
    _screenCache: null,
    _screenCacheTime: 0,
    _templateCache: {},             // 模板图片缓存

    logger: null,

    init: function(options) {
        options = options || {};
        if (options.threshold) this.config.defaultThreshold = options.threshold;
        if (options.imagesPath) this.config.imagesPath = options.imagesPath;
        if (options.cacheEnabled !== undefined) this.config.cacheEnabled = options.cacheEnabled;

        this.config.screenScale = device.height / 1920;

        if (!requestScreenCapture()) {
            throw new Error('请求截图权限失败');
        }
    },

    setLogger: function(logger) {
        this.logger = logger;
    },

    _log: function(level, message) {
        if (this.logger && this.logger[level]) {
            this.logger[level]('ImageRecognition', message);
        }
    },

    _getImagePath: function(imageName) {
        if (!imageName) return null;
        if (imageName.startsWith('/') || imageName.startsWith('file://')) {
            return imageName;
        }
        return this.config.imagesPath + '/' + imageName;
    },

    /**
     * 安全释放图片资源
     * @param {Object} img - 图片对象
     */
    _recycleImage: function(img) {
        if (img && typeof img.recycle === 'function') {
            try {
                img.recycle();
            } catch (e) {
                // 忽略回收错误
            }
        }
    },

    /**
     * 获取截图（带缓存）
     */
    captureScreen: function(useCache) {
        var self = this;
        var now = Date.now();

        // 使用缓存
        if (useCache !== false && this.config.cacheEnabled && this._screenCache) {
            if (now - this._screenCacheTime < this.config.cacheTimeout) {
                return this._screenCache;
            }
        }

        // 获取新截图
        var newScreen = null;
        try {
            newScreen = captureScreen();
        } catch (e) {
            this._log('error', '截图失败: ' + e.message);
            return null;
        }

        if (!newScreen) {
            this._log('error', '截图返回空对象');
            return null;
        }

        // 释放旧缓存（修复内存泄漏）
        this._recycleImage(this._screenCache);

        this._screenCache = newScreen;
        this._screenCacheTime = now;
        return this._screenCache;
    },

    /**
     * 清除截图缓存
     */
    clearCache: function() {
        // 释放截图资源（修复内存泄漏）
        this._recycleImage(this._screenCache);
        this._screenCache = null;
        this._screenCacheTime = 0;
    },

    /**
     * 获取模板图片（带缓存）
     */
    _getTemplate: function(templatePath) {
        var fullPath = this._getImagePath(templatePath);
        if (!fullPath) return null;

        // 检查缓存
        if (this.config.preloadTemplates && this._templateCache[fullPath]) {
            return this._templateCache[fullPath];
        }

        // 检查文件存在性（添加异常处理）
        try {
            if (!files.exists(fullPath)) {
                this._log('warn', '模板文件不存在: ' + fullPath);
                return null;
            }
        } catch (e) {
            this._log('error', '检查文件存在失败: ' + e.message);
            return null;
        }

        // 读取模板图片（添加异常处理）
        var template = null;
        try {
            template = images.read(fullPath);
        } catch (e) {
            this._log('error', '读取模板图片失败: ' + fullPath + ', 错误: ' + e.message);
            return null;
        }

        if (!template) {
            this._log('error', '模板图片读取返回空: ' + fullPath);
            return null;
        }

        // 缓存模板
        if (this.config.preloadTemplates) {
            this._templateCache[fullPath] = template;
        }

        return template;
    },

    /**
     * 预加载所有模板图片
     */
    preloadTemplates: function(paths) {
        var self = this;
        paths = paths || [];
        paths.forEach(function(path) {
            self._getTemplate(path);
        });
    },

    /**
     * 清理模板缓存
     */
    clearTemplateCache: function() {
        var self = this;
        Object.keys(this._templateCache).forEach(function(key) {
            self._recycleImage(self._templateCache[key]);
        });
        this._templateCache = {};
    },

    /**
     * 安全获取模板尺寸
     */
    _getTemplateSize: function(template) {
        try {
            return {
                width: template.getWidth(),
                height: template.getHeight()
            };
        } catch (e) {
            this._log('error', '获取模板尺寸失败: ' + e.message);
            return { width: 0, height: 0 };
        }
    },

    /**
     * 查找图片（优化版）
     */
    findImage: function(templatePath, options) {
        options = options || {};
        var threshold = options.threshold || this.config.defaultThreshold;
        var region = options.region;
        var useCache = options.useCache !== false;

        var template = this._getTemplate(templatePath);
        if (!template) {
            this._log('error', '模板图片不存在: ' + templatePath);
            return null;
        }

        var screen = this.captureScreen(useCache);
        if (!screen) {
            this._log('error', '获取截图失败');
            return null;
        }

        var result = null;
        try {
            if (region) {
                result = images.findImage(screen, template, {
                    threshold: threshold,
                    region: [region.x, region.y, region.width, region.height]
                });
            } else {
                result = images.findImage(screen, template, {
                    threshold: threshold
                });
            }
        } catch (e) {
            this._log('error', '查找图片异常: ' + e.message);
            return null;
        }

        if (result) {
            var size = this._getTemplateSize(template);
            return {
                x: result.x,
                y: result.y,
                width: size.width,
                height: size.height
            };
        }

        return null;
    },

    /**
     * 批量查找多个图片（一次截图）
     * @param {Array} templatePaths - 模板路径数组
     * @param {Object} options - 选项
     * @returns {Object} {path: result, ...}
     */
    findImages: function(templatePaths, options) {
        options = options || {};
        var threshold = options.threshold || this.config.defaultThreshold;
        var results = {};

        // 一次截图
        var screen = this.captureScreen(true);
        if (!screen) {
            this._log('error', '获取截图失败');
            templatePaths.forEach(function(path) {
                results[path] = null;
            });
            return results;
        }

        var self = this;
        templatePaths.forEach(function(path) {
            var template = self._getTemplate(path);
            if (!template) {
                results[path] = null;
                return;
            }

            var result = null;
            try {
                result = images.findImage(screen, template, {
                    threshold: threshold,
                    region: options.region ? [options.region.x, options.region.y, options.region.width, options.region.height] : undefined
                });
            } catch (e) {
                self._log('error', '批量查找图片异常: ' + path + ', 错误: ' + e.message);
                results[path] = null;
                return;
            }

            if (result) {
                var size = self._getTemplateSize(template);
                results[path] = {
                    x: result.x,
                    y: result.y,
                    width: size.width,
                    height: size.height
                };
            } else {
                results[path] = null;
            }
        });

        return results;
    },

    /**
     * 等待图片出现
     */
    waitForImage: function(templatePath, timeout, options) {
        options = options || {};
        var startTime = Date.now();
        var checkInterval = options.interval || 300;

        while (Date.now() - startTime < timeout) {
            // 等待时不使用缓存（使用浅拷贝替代 Object.assign）
            var findOptions = {
                threshold: options.threshold,
                region: options.region,
                useCache: false
            };
            var result = this.findImage(templatePath, findOptions);
            if (result) return result;
            sleep(checkInterval);
        }

        return null;
    },

    /**
     * 查找并点击
     */
    findAndClick: function(templatePath, options, gesture) {
        var result = this.findImage(templatePath, options);
        if (result && gesture) {
            if (typeof gesture.clickCenter === 'function') {
                gesture.clickCenter(result);
            } else {
                this._log('warn', 'gesture 对象没有 clickCenter 方法');
                return false;
            }
            this.clearCache(); // 点击后清除缓存
            return true;
        }
        return false;
    },

    /**
     * 安全解析颜色
     */
    _parseColor: function(color) {
        try {
            return colors.parseColor(color);
        } catch (e) {
            this._log('error', '解析颜色失败: ' + color + ', 错误: ' + e.message);
            return null;
        }
    },

    /**
     * 查找颜色
     */
    findColor: function(color, options) {
        options = options || {};
        var screen = this.captureScreen(options.useCache !== false);
        if (!screen) {
            this._log('error', '获取截图失败');
            return null;
        }

        var region = options.region;
        var similarity = options.similarity || 0.9;

        // 安全解析颜色
        var parsedColor = this._parseColor(color);
        if (parsedColor === null) {
            return null;
        }

        var result = null;
        try {
            if (region) {
                result = images.findColor(screen, parsedColor, {
                    region: [region.x, region.y, region.width, region.height],
                    threshold: Math.floor((1 - similarity) * 255)
                });
            } else {
                result = images.findColor(screen, parsedColor, {
                    threshold: Math.floor((1 - similarity) * 255)
                });
            }
        } catch (e) {
            this._log('error', '查找颜色异常: ' + e.message);
            return null;
        }

        return result;
    },

    /**
     * 检测红点
     */
    findRedDot: function(region) {
        return this.findColor('#FF0000', {
            region: region,
            similarity: 0.85
        });
    },

    /**
     * 判断屏幕是否包含指定图片
     */
    hasImage: function(templatePath, threshold) {
        threshold = threshold || this.config.defaultThreshold;
        var result = this.findImage(templatePath, { threshold: threshold });
        return result !== null;
    },

    /**
     * 批量检测屏幕状态（一次截图检测多个特征）
     * @param {Array} checks - 检测项 [{path, name}, ...]
     * @returns {Object} {name: found}
     */
    checkScreenState: function(checks) {
        var screen = this.captureScreen(true);
        var results = {};
        var self = this;

        if (!screen) {
            this._log('error', '获取截图失败');
            checks.forEach(function(check) {
                results[check.name] = false;
            });
            return results;
        }

        checks.forEach(function(check) {
            var template = self._getTemplate(check.path);
            if (!template) {
                results[check.name] = false;
                return;
            }

            var result = null;
            try {
                result = images.findImage(screen, template, {
                    threshold: check.threshold || self.config.defaultThreshold
                });
            } catch (e) {
                self._log('error', '检测屏幕状态异常: ' + check.name + ', 错误: ' + e.message);
                results[check.name] = false;
                return;
            }

            results[check.name] = result !== null;
        });

        return results;
    },

    /**
     * 销毁模块，释放所有资源
     */
    destroy: function() {
        this.clearCache();
        this.clearTemplateCache();
        this._log('info', '图像识别模块已销毁');
    }
};

module.exports = ImageRecognition;
