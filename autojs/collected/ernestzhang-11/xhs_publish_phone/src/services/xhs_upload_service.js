/**
 * 小红书上传服务模块
 * 负责小红书应用的自动化上传功能
 * ES5兼容版本
 */

var logger = require('../utils/logger');
var utils = require('../utils/utils');
var sleep = utils.sleep;

function stepToast(msg) {
    try {
        toast(msg);
    } catch (e) {
        // ignore toast failures in non-UI environments
    }
    logger.info(msg);
}

// ES5 constructor function
function XhsUploadService() {
    this.status = "ready";
    this.step = "init";
    this.packageName = "com.xingin.xhs";

    // 等待时间配置
    this.waitTime = {
        APP_LAUNCH: 5000,      // 应用启动等待
        UI_LOAD: 3000,         // UI加载等待
        CLICK_RESPONSE: 1500,  // 点击响应等待
        OPTION_LOAD: 2000      // 选项加载等待
    };

    logger.info('小红书上传服务初始化完成');
}

/**
 * 启动小红书应用
 */
XhsUploadService.prototype.launchApp = function() {
    stepToast("启动小红书应用");
    this.step = "launching";

    try {
        logger.info("小红书包名: " + this.packageName);
        var currentApp = (typeof currentPackage === 'function') ? currentPackage() : 'unknown';
        logger.info("当前应用包名: " + currentApp);

        // 如已在前台，直接返回
        if (currentApp === this.packageName) {
            logger.info("小红书已在前台，跳过重启");
            this.status = "app_launched";
            this.step = "launched";
            sleep(this.waitTime.UI_LOAD);
            this.clickSaveDraftIfPresent();
            return true;
        }

        // 尝试检查安装但不再阻断
        try {
            app.getPackageInfo(this.packageName);
        } catch (e) {
            logger.warn("未能验证包名或未安装，仍尝试启动: " + e.message);
        }

        // 启动应用
        logger.info("正在启动小红书...");
        try {
            var launchOk = app.launchPackage(this.packageName);
            if (!launchOk) {
                // 多数情况下 launchPackage 返回 true/false；失败则再尝试 shell am start
                logger.warn("launchPackage 返回失败，尝试使用am命令启动");
                try {
                    shell("am start -n com.xingin.xhs/.ui.SplashActivity", true);
                } catch (cmdErr) {
                    logger.warn("am启动尝试失败: " + cmdErr.message);
                }
            }
            logger.info("小红书启动命令已发送");
        } catch (e) {
            // 不再阻断，记录警告继续后续检查
            logger.warn("启动命令发送失败: " + e.message);
        }

        // 等待应用启动
        logger.info("等待小红书启动完成...");
        sleep(this.waitTime.APP_LAUNCH);

        // 再次检查当前应用
        if (typeof currentPackage === 'function') {
            var currentApp = currentPackage();
            logger.info("启动后当前应用: " + currentApp);

            if (currentApp === this.packageName) {
                this.status = "app_launched";
                this.step = "launched";
                toast("小红书启动成功！");
                logger.info("✅ 小红书启动成功");

                // 等待界面完全加载
                sleep(this.waitTime.UI_LOAD);
                this.clickSaveDraftIfPresent();
                return true;
            } else {
                throw new Error("未成功切换到小红书，当前应用：" + currentApp);
            }
        } else {
            // 如果无法检查包名，假设启动成功
            this.status = "app_launched";
            this.step = "launched";
            logger.info("✅ 小红书启动（无法验证包名）");
            sleep(this.waitTime.UI_LOAD);
            this.clickSaveDraftIfPresent();
            return true;
        }

    } catch (error) {
        logger.error("启动小红书失败: " + error.message);
        throw error;
    }
};

XhsUploadService.prototype.clickSaveDraftIfPresent = function() {
    try {
        var draftBtn = text("存草稿").findOne(1500) || textContains("存草稿").findOne(1500);
        if (!draftBtn) {
            return false;
        }

        logger.info("检测到“存草稿”，尝试点击");

        var clicked = false;
        try {
            if (draftBtn.clickable()) {
                clicked = draftBtn.click();
            }
        } catch (e) {}

        if (!clicked) {
            try {
                var parent = draftBtn;
                for (var i = 0; i < 5 && parent; i++) {
                    if (parent.clickable() && parent.click()) {
                        clicked = true;
                        break;
                    }
                    parent = parent.parent();
                }
            } catch (e) {}
        }

        if (!clicked) {
            var b = draftBtn.bounds();
            click(b.left + b.width() / 2, b.top + b.height() / 2);
        }

        sleep(2000);
        return true;
    } catch (e) {
        logger.debug("“存草稿”检测/点击失败: " + e.message);
        return false;
    }
};

/**
 * 点击底部加号按钮
 */
XhsUploadService.prototype.clickBottomPlusButton = function() {
    stepToast("点击底部加号");
    this.step = "clicking_plus";

    try {
        // 等待界面稳定
        sleep(3000);

        // 查找底部发布按钮
        var button = null;

        // 优先使用desc方式查找发布按钮
        try {
            var btn = desc("发布").findOne(2000);
            if (btn) {
                var bounds = btn.bounds();
                if (bounds && bounds.bottom > device.height * 0.7) {
                    button = btn;
                    logger.info("通过desc找到底部发布按钮");
                }
            }
        } catch (error) {
            logger.debug("desc查找失败: " + error.message);
        }

        // 如果desc方式失败，尝试文字方式
        if (!button) {
            try {
                var btn = text("发布").findOne(2000);
                if (btn) {
                    var bounds = btn.bounds();
                    if (bounds && bounds.bottom > device.height * 0.7) {
                        button = btn;
                        logger.info("通过text找到底部发布按钮");
                    }
                }
            } catch (error) {
                logger.debug("text查找失败: " + error.message);
            }
        }

        if (!button) {
            // 尝试坐标点击
            logger.info("未找到按钮，尝试坐标点击");
            var screenWidth = device.width;
            var screenHeight = device.height;

            // 底部中间偏右位置
            var plusX = Math.floor(screenWidth * 0.85);
            var plusY = Math.floor(screenHeight * 0.92);

            logger.info("尝试点击坐标: " + plusX + ", " + plusY);
            click(plusX, plusY);
        } else {
            // 点击找到的按钮
            var bounds = button.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("点击按钮坐标: " + centerX + ", " + centerY);
            logger.info("按钮位置: " + JSON.stringify(bounds));
            click(centerX, centerY);
        }

        toast("已点击加号按钮");
        sleep(this.waitTime.CLICK_RESPONSE);

        this.status = "plus_clicked";
        this.step = "plus_clicked";
        return true;

    } catch (error) {
        logger.error("点击加号按钮失败: " + error.message);
        throw error;
    }
};

/**
 * 选择从相册选择选项
 */
XhsUploadService.prototype.selectFromGallery = function() {
    stepToast("选择相册入口");
    this.step = "selecting_gallery";

    try {
        // 等待选项菜单出现
        sleep(this.waitTime.OPTION_LOAD);

        // 查找"从相册选择"选项
        var galleryOption = null;

        // 优先使用包含文字匹配方式
        try {
            var options = textContains("相册").find();
            for (var i = 0; i < options.length; i++) {
                var optionText = options[i].text();
                if (optionText && optionText.indexOf("相册") !== -1 && optionText.indexOf("选择") !== -1) {
                    galleryOption = options[i];
                    logger.info("通过包含文字找到相册选项: " + optionText);
                    break;
                }
            }
        } catch (error) {
            logger.debug("包含文字查找失败: " + error.message);
        }

        // 如果失败，尝试直接文字匹配
        if (!galleryOption) {
            try {
                galleryOption = text("从相册选择").findOne(3000);
                if (galleryOption) {
                    logger.info("通过直接文字找到'从相册选择'");
                }
            } catch (error) {
                logger.debug("直接文字查找失败: " + error.message);
            }
        }

        if (!galleryOption) {
            // 兜底：扫描所有 TextView，找文本里包含"相册"的
            logger.info("未找到'从相册选择'，扫描所有 TextView 兜底...");
            var allTexts = className("android.widget.TextView").find();
            logger.debug("TextView 数量: " + allTexts.length);

            for (var i = 0; i < allTexts.length; i++) {
                var textElement = allTexts[i];
                var elText = textElement.text();
                if (elText && elText.indexOf("相册") !== -1) {
                    galleryOption = textElement;
                    logger.info("兜底找到包含相册的选项: " + elText);
                    break;
                }
            }
        }

        if (galleryOption) {
            // 点击相册选择选项
            var bounds = galleryOption.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("选项文本: " + galleryOption.text());
            logger.info("选项位置: " + JSON.stringify(bounds));
            logger.info("点击相册选择选项坐标: " + centerX + ", " + centerY);

            click(centerX, centerY);
            toast("已选择从相册选择");
            sleep(this.waitTime.CLICK_RESPONSE);

            this.status = "gallery_selected";
            this.step = "gallery_selected";
            return true;

        } else {
            throw new Error("未找到'从相册选择'选项，请检查小红书界面");
        }

    } catch (error) {
        logger.error("选择相册选项失败: " + error.message);
        throw error;
    }
};

/**
 * 选择媒体文件功能（支持图片和视频）
 * @param {Array} downloadedFiles 下载的文件列表
 */
XhsUploadService.prototype.selectImages = function(downloadedFiles) {
    stepToast("选择图片媒体");
    this.step = "selecting_images";

    try {
        // 等待相册界面加载
        sleep(3000);

        // 确定要选择的文件数量
        var filesToSelect = 1; // 默认选择1个
        if (downloadedFiles && Array.isArray(downloadedFiles) && downloadedFiles.length > 0) {
            filesToSelect = downloadedFiles.length;
            logger.info("根据下载文件数量，需要选择 " + filesToSelect + " 个文件");

            // 显示文件信息
            for (var i = 0; i < downloadedFiles.length; i++) {
                var file = downloadedFiles[i];
                logger.info("文件" + (i + 1) + ": " + file.filename + " (" + file.type + ")");
            }
        } else {
            logger.info("未提供下载文件信息，使用默认选择1个文件");
        }

        // 查找媒体文件
        var mediaFound = [];

        // 查找ImageView控件（包括图片和视频缩略图）
        var images = className("ImageView").indexInParent(0).drawingOrder(1).find();
        var selectableMedia = [];

        for (var i = 0; i < images.length; i++) {
            var img = images[i];

            // 检查条件：className为ImageView，desc为空，text为空，不可点击
            var isEmptyDesc = !img.desc() || img.desc().trim() === "";
            var isEmptyText = !img.text() || img.text().trim() === "";
            var isNotClickable = !img.clickable();

            logger.debug("候选 ImageView: desc=" + img.desc() + ", text=" + img.text() + ", clickable=" + img.clickable());

            if (isEmptyDesc && isEmptyText && isNotClickable) {
                selectableMedia.push(img);
            }
        }
        logger.info("找到 " + selectableMedia.length + " 个符合条件的媒体文件");
        mediaFound = selectableMedia;

        if (mediaFound.length === 0) {
            throw new Error("未找到可选择的媒体文件，请确认当前是否在相册选择界面");
        }

        // 限制选择数量不超过找到的文件数量
        var actualSelectCount = Math.min(mediaFound.length, filesToSelect);
        logger.info("准备选择 " + actualSelectCount + " 个媒体文件");

        for (var i = 0; i < actualSelectCount; i++) {
            var media = mediaFound[i];
            var bounds = media.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("选择媒体文件" + (i + 1) + " 坐标: " + centerX + ", " + centerY);
            click(centerX, centerY);
            sleep(1000);
        }

        toast("已选择" + actualSelectCount + "个媒体文件");
        sleep(this.waitTime.CLICK_RESPONSE);

        // 查找并点击下一步按钮
        logger.info("查找下一步按钮...");
        var nextButton = this.findNextButton();

        if (nextButton) {
            var bounds = nextButton.bounds();
            click(bounds.left + bounds.width() / 2, bounds.top + bounds.height() / 2);
            toast("已点击下一步");
            logger.info("下一步按钮已点击");

            // 点击第一步下一步后，有些视频导入较慢：以“选择音乐”元素出现作为可继续的标志
            sleep(3000);
            logger.info("等待[选择音乐]元素出现...");
            var musicWaitStart = new Date().getTime();
            var musicWaitTimeoutMs = 180000;
            while (true) {
                var musicNode = null;
                try {
                    musicNode = desc("选择音乐").findOnce()
                        || text("选择音乐").findOnce()
                        || descContains("选择音乐").findOnce()
                        || textContains("选择音乐").findOnce();
                } catch (e) {
                    musicNode = null;
                }

                if (musicNode) {
                    logger.info("已检测到[选择音乐]元素，继续查找第二步下一步按钮");
                    break;
                }

                if (new Date().getTime() - musicWaitStart > musicWaitTimeoutMs) {
                    logger.warn("等待[选择音乐]出现超时(" + musicWaitTimeoutMs + "ms)，继续尝试查找第二步下一步按钮");
                    break;
                }
                sleep(1000);
            }

            // 检测到[选择音乐]后，编辑页元素虽已渲染但仍在动画/初始化中，
            // OnClickListener 可能尚未挂载，过早点击会被吞掉。多等一会再点。
            sleep(2000);

            // 再次查找并点击第二步的"下一步"按钮，并轮询目标页[添加标题]做兜底重试
            logger.info("查找第二步的下一步按钮...");
            var clickedSecondNext = false;
            for (var retry = 0; retry < 3; retry++) {
                var secondNextButton = this.findNextButton();
                if (!secondNextButton) {
                    logger.info("未找到第二步的下一步按钮，可能已经是最后一步了");
                    break;
                }

                var clickOk = false;
                try {
                    clickOk = secondNextButton.click();
                } catch (e) {
                    clickOk = false;
                }
                if (!clickOk) {
                    var secondBounds = secondNextButton.bounds();
                    click(secondBounds.left + secondBounds.width() / 2, secondBounds.top + secondBounds.height() / 2);
                }
                toast("已点击第二步的下一步");
                logger.info("✅ 已点击第二步下一步按钮，第" + (retry + 1) + "次");

                var titleNode = text("添加标题").findOne(8000);
                if (titleNode) {
                    clickedSecondNext = true;
                    logger.info("✅ 检测到[添加标题]，进入编辑界面成功");
                    break;
                }
                logger.warn("第二步下一步点击未生效，准备重试");
            }

            if (!clickedSecondNext) {
                logger.warn("多次尝试后仍未进入编辑界面，继续后续流程兜底");
            }
        } else {
            logger.info("未找到第一步的下一步按钮");
        }

        // 等待编辑界面加载（前面已轮询，这里仅做最后缓冲）
        logger.info("等待编辑界面加载...");
        sleep(2000);

        this.status = "images_selected";
        this.step = "images_selected";
        return true;

    } catch (error) {
        logger.error("选择媒体文件失败: " + error.message);
        throw error;
    }
};

/**
 * 选择视频文件（视频稿件）
 * @param {Array} downloadedFiles 下载的文件列表
 */
XhsUploadService.prototype.selectVideos = function(downloadedFiles) {
    stepToast("选择视频媒体");
    this.step = "selecting_videos";

    try {
        sleep(3000);

        var videoCount = 1;
        if (downloadedFiles && Array.isArray(downloadedFiles)) {
            var filtered = downloadedFiles.filter(function(f) { return f.type === 'video'; });
            videoCount = filtered.length > 0 ? filtered.length : 1;
            logger.info("需要选择视频数量: " + videoCount);
        }

        // 切换到视频选项
        var videoTab = text("视频").findOne(3000) || textContains("视频").findOne(3000);
        if (videoTab) {
            var vb = videoTab.bounds();
            click(vb.left + vb.width() / 2, vb.top + vb.height() / 2);
            toast("已切换到视频");
            sleep(1500);
        } else {
            logger.warn("未找到视频切换控件，继续尝试选择");
        }

        // 查找可选择的视频缩略图
        var mediaFound = [];
        var candidates = className("ImageView").indexInParent(0).drawingOrder(1).find();
        for (var i = 0; i < candidates.length; i++) {
            var img = candidates[i];
            var isEmptyDesc = !img.desc() || img.desc().trim() === "";
            var isEmptyText = !img.text() || img.text().trim() === "";
            var isNotClickable = !img.clickable();
            if (isEmptyDesc && isEmptyText && isNotClickable) {
                mediaFound.push(img);
            }
        }

        if (mediaFound.length === 0) {
            throw new Error("未找到可选择的视频缩略图");
        }

        var actualSelect = Math.min(mediaFound.length, videoCount);
        logger.info("准备选择 " + actualSelect + " 个视频");
        for (var j = 0; j < actualSelect; j++) {
            var media = mediaFound[j];
            var bounds = media.bounds();
            click(bounds.left + bounds.width() / 2, bounds.top + bounds.height() / 2);
            sleep(1200);
        }

        // 连续两次下一步
        var next1 = this.findNextButton();
        if (next1) {
            var b1 = next1.bounds();
            click(b1.left + b1.width() / 2, b1.top + b1.height() / 2);
            logger.info("已点击下一步");
            toast("已点击下一步");

            // 点击第一步下一步后，有些视频导入较慢：以“选择音乐”元素出现作为可继续的标志
            sleep(3000);
            logger.info("等待[选择音乐]元素出现...");
            var musicWaitStart = new Date().getTime();
            var musicWaitTimeoutMs = 180000;
            while (true) {
                var musicNode = null;
                try {
                    musicNode = desc("选择音乐").findOnce()
                        || text("选择音乐").findOnce()
                        || descContains("选择音乐").findOnce()
                        || textContains("选择音乐").findOnce();
                } catch (e) {
                    musicNode = null;
                }

                if (musicNode) {
                    logger.info("已检测到[选择音乐]元素，继续点击下一步");
                    break;
                }

                if (new Date().getTime() - musicWaitStart > musicWaitTimeoutMs) {
                    logger.warn("等待[选择音乐]出现超时(" + musicWaitTimeoutMs + "ms)，继续尝试点击下一步");
                    break;
                }
                sleep(1000);
            }

            // 检测到[选择音乐]后，编辑页仍在动画/初始化中，OnClickListener 可能未挂载，
            // 过早点击会被吞掉，先多等一会再点。
            sleep(2000);

            var clickedNext2 = false;
            for (var retry2 = 0; retry2 < 3; retry2++) {
                var next2 = this.findNextButton();
                if (!next2) {
                    logger.warn("未找到第二次下一步按钮");
                    break;
                }

                var ok2 = false;
                try {
                    ok2 = next2.click();
                } catch (e) {
                    ok2 = false;
                }
                if (!ok2) {
                    var b2 = next2.bounds();
                    click(b2.left + b2.width() / 2, b2.top + b2.height() / 2);
                }
                toast("已点击第二次下一步");
                logger.info("已点击第二次下一步，第" + (retry2 + 1) + "次");

                // 视频流程后续可能进入“选封面/添加作品描述”等页，这里以多种目标元素兜底判断
                var arrived = text("添加作品描述").findOne(8000)
                    || textContains("作品描述").findOnce()
                    || text("添加标题").findOnce()
                    || textContains("选封面").findOnce();
                if (arrived) {
                    clickedNext2 = true;
                    logger.info("✅ 检测到目标页元素，进入下一界面成功");
                    break;
                }
                logger.warn("第二次下一步点击未生效，准备重试");
            }

            if (!clickedNext2) {
                logger.warn("多次尝试后仍未离开编辑页，继续后续流程兜底");
            }
        }

        sleep(2000);
        this.status = "videos_selected";
        this.step = "videos_selected";
        return true;
    } catch (error) {
        logger.error("选择视频文件失败: " + error.message);
        throw error;
    }
};

/**
 * 选择视频封面：进入相册选封面并选择下载的封面图片
 */
XhsUploadService.prototype.selectVideoCover = function() {
    stepToast("选择视频封面");
    this.step = "selecting_cover";

    try {
        var coverEntry = textContains("选封面").findOne(3000) || text("选封面").findOne(3000);
        if (!coverEntry) {
            throw new Error("未找到'选封面'入口");
        }
        var cb = coverEntry.bounds();
        click(cb.left + cb.width() / 2, cb.top + cb.height() / 2);
        sleep(3000);

        var albumBtn = text("相册").findOne(3000) || textContains("相册").findOne(3000);
        if (!albumBtn) {
            throw new Error("未找到相册按钮");
        }
        var ab = albumBtn.bounds();
        click(ab.left + ab.width() / 2, ab.top + ab.height() / 2);
        sleep(3000);

        // 兼容不同机型：先 depth 5，再 depth 16，再全量
        var frames = className("android.widget.ImageView").depth(5).find();
        if (!frames || frames.length === 0) {
            frames = className("android.widget.ImageView").depth(16).find();
        }
        if (!frames || frames.length === 0) {
            frames = className("android.widget.ImageView").find();
        }
        if (!frames || frames.length === 0) {
            throw new Error("未找到封面图片元素");
        }
        // 直接点击找到的第一个元素
        var fb = frames[0].bounds();
        click(fb.left + fb.width() / 2, fb.top + fb.height() / 2);
        sleep(3000);

        var nextBtn = text("下一步").findOne(3000) || this.findNextButton();
        if (nextBtn) {
            var nb = nextBtn.bounds();
            click(nb.left + nb.width() / 2, nb.top + nb.height() / 2);
            toast("封面下一步");
            sleep(5000);
        } else {
            logger.warn("未找到封面下一步按钮");
        }

        var finishBtn = text("完成").findOne(4000) || textContains("完成").findOne(4000);
        if (finishBtn) {
            var fbounds = finishBtn.bounds();
            click(fbounds.left + fbounds.width() / 2, fbounds.top + fbounds.height() / 2);
            toast("封面选择完成");
        } else {
            logger.warn("未找到封面完成按钮");
        }

        sleep(5000);
        this.status = "cover_selected";
        this.step = "cover_selected";
        return true;
    } catch (error) {
        logger.error("选择视频封面失败: " + error.message);
        throw error;
    }
};

/**
 * 填写标题功能
 */
XhsUploadService.prototype.fillTitle = function(title) {
    stepToast("填写标题");
    this.step = "filling_title";

    try {
        var titleText = title;
        var titleElement = text("添加标题").findOne(10000);
        if (titleElement) {
            logger.info("找到添加标题元素");
            titleElement.click();
            sleep(1000);

            // 输入标题
            titleElement.setText(titleText);
            toast("已填写标题：" + titleText);
            logger.info("✅ 标题填写完成: " + titleText);

            this.status = "title_filled";
            this.step = "title_filled";
            return true;
        } else {
            throw new Error("未找到添加标题的输入框");
        }
    } catch (error) {
        logger.error("填写标题失败: " + error.message);
        throw error;
    }
};

/**
 * 填写正文和话题功能（图文使用“添加正文”，视频使用“添加作品描述”）
 */
XhsUploadService.prototype.fillContent = function(content, topics, isVideo) {
    stepToast("填写正文/话题");
    this.step = "filling_content";

    try {
        var contentText = content;
        var topicList = [];
        if (topics && topics.length > 0) {
            var combined = topics.join(' ');
            var parts = combined.split('#').filter(function(t) { return t.trim().length > 0; });
            for (var i = 0; i < parts.length; i++) {
                var cleaned = parts[i].replace(/\s+/g, '');
                if (cleaned.length > 0) {
                    topicList.push(cleaned);
                }
            }
        }

        // 视频稿件使用“添加作品描述”，图文仍用“添加正文”
        var contentElement = null;
        if (isVideo) {
            contentElement = text("添加作品描述").findOne(3000) || textContains("作品描述").findOne(3000);
        }
        if (!contentElement) {
            contentElement = text("添加正文").findOne(3000) || textContains("添加正文").findOne(3000);
        }

        if (contentElement) {
            logger.info("找到添加正文元素");
            contentElement.click();
            sleep(1000);

            // 分步填写正文和话题
            logger.info("填写正文内容...");
            var mainContent = contentText + "\n\n"; // 先输入正文和空行
            contentElement.setText(mainContent);
            back();
            sleep(1000);

            // 如果有话题，添加话题
            if (topicList.length > 0) {
                logger.info("开始输入话题...");
                for (var j = 0; j < topicList.length; j++) {
                    var topic = topicList[j];
                    var topicBtn = text("话题").findOne(2000) || textContains("话题").findOne(2000);
                    if (topicBtn) {
                        // 即便控件不可点击，也尝试父级或坐标点击
                        var clickedTopicBtn = false;
                        try {
                            if (topicBtn.clickable()) {
                                clickedTopicBtn = topicBtn.click();
                            }
                            if (!clickedTopicBtn) {
                                var parent = topicBtn;
                                for (var p = 0; p < 5 && parent; p++) {
                                    if (parent.clickable() && parent.click()) {
                                        clickedTopicBtn = true;
                                        break;
                                    }
                                    parent = parent.parent();
                                }
                            }
                            if (!clickedTopicBtn) {
                                var tb = topicBtn.bounds();
                                click(tb.left + tb.width() / 2, tb.top + tb.height() / 2);
                                clickedTopicBtn = true;
                            }
                        } catch (e) {
                            logger.debug("话题入口点击兜底: " + e.message);
                        }
                        sleep(800);
                    } else {
                        logger.warn("未找到话题入口按钮，直接在正文输入话题");
                    }

                    // 使用剪贴板粘贴话题，避免逐字输入
                    try {
                        logger.info("准备粘贴话题: " + topic);
                        setClip(topic);
                        sleep(300);
                        paste();
                    } catch (e) {
                        logger.warn("话题粘贴失败，回退到逐字输入: " + e.message);
                        for (var k = 0; k < topic.length; k++) {
                            var ch = topic[k];
                            input(1, ch);
                            sleep(100);
                        }
                    }

                    sleep(500);
                    back(); // 返回编辑界面继续下一个
                    sleep(500);
                }
            }

            toast("已填写正文和话题");
            logger.info("✅ 正文和话题填写完成");
            logger.info("正文内容: " + contentText);
            if (topicList.length > 0) {
                logger.info("话题内容: " + topicList.join(' '));
            }

            // 等待输入完成
            sleep(2000);

            this.status = "content_filled";
            this.step = "content_filled";
            return true;
        } else {
            throw new Error("未找到添加正文的输入框");
        }
    } catch (error) {
        logger.error("填写正文和话题失败: " + error.message);
        throw error;
    }
};

/**
 * 发布笔记功能
 */
XhsUploadService.prototype.publishNote = function() {
    stepToast("发布笔记");
    this.step = "publishing_note";

    try {
        // 等待界面稳定
        sleep(2000);

        // 通过text查找发布笔记按钮
        var publishButton = text("发布笔记").findOne(5000);
        if (publishButton) {
            var bounds = publishButton.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("找到发布笔记按钮，坐标: " + centerX + ", " + centerY);
            logger.info("按钮边界: " + JSON.stringify(bounds));
            logger.info("按钮文本: " + publishButton.text());

            click(centerX, centerY);
            toast("已点击发布笔记按钮");
            logger.info("✅ 发布笔记按钮点击完成");

            // 等待发布完成
            sleep(3000);
            logger.info("✅ 笔记发布流程完成！");

            this.status = "note_published";
            this.step = "note_published";
            return true;

        } else {
            throw new Error("未找到发布笔记按钮，请检查界面状态");
        }

    } catch (error) {
        logger.error("发布笔记失败: " + error.message);
        throw error;
    }
};

/**
 * 查找下一步/完成按钮
 *
 * 兼容文本为「下一步」「下一步(N)」等情况。
 * 早期写法是三个 selector 各等 5 秒，最坏 15 秒；这里改为先用 textMatches 一次到位，
 * 找不到再用其它 selector 短超时兜底。
 */
XhsUploadService.prototype.findNextButton = function() {
    var buttonSelectors = [
        function() { return textMatches(/^下一步.*/).findOne(8000); },
        function() { return descMatches(/^下一步.*/).findOne(1500); },
        function() { return textContains("下一步").findOne(1500); }
    ];

    for (var i = 0; i < buttonSelectors.length; i++) {
        try {
            var btn = buttonSelectors[i]();
            if (btn) {
                logger.info("找到下一步按钮: " + btn.text());
                return btn;
            }
        } catch (error) {
            continue;
        }
    }

    return null;
};

/**
 * 执行完整的上传流程
 * @param {Object} postData 笔记数据
 * @param {Array} downloadedFiles 下载的文件列表
 * @returns {boolean} 是否成功
 */
XhsUploadService.prototype.executeUploadFlow = function(postData, downloadedFiles) {
    stepToast("开始执行上传流程");

    postData = postData || {};

    try {
        // 步骤1：启动应用
        if (!this.launchApp()) {
            throw new Error("启动应用失败");
        }

        // 步骤2：点击底部加号
        if (!this.clickBottomPlusButton()) {
            throw new Error("点击加号按钮失败");
        }

        // 步骤3：选择从相册选择
        if (!this.selectFromGallery()) {
            throw new Error("选择相册选项失败");
        }

        var isVideoPost = downloadedFiles && downloadedFiles.some(function(f) { return f.type === 'video'; });
        var hasCoverImage = downloadedFiles && downloadedFiles.some(function(f) { return f.type === 'image'; });

        // 步骤4：选择媒体文件（根据类型分支）
        if (isVideoPost) {
            if (!this.selectVideos(downloadedFiles)) {
                throw new Error("选择视频文件失败");
            }
            if (hasCoverImage) {
                if (!this.selectVideoCover()) {
                    throw new Error("选择视频封面失败");
                }
            } else {
                logger.info("飞书未提供封面，跳过选择视频封面");
            }
        } else {
            if (!this.selectImages(downloadedFiles)) {
                throw new Error("选择媒体文件失败");
            }
        }

        // 步骤5：填写标题
        if (!this.fillTitle(postData.title)) {
            throw new Error("填写标题失败");
        }

        // 步骤6：填写正文和话题（视频使用“添加作品描述”）
        if (!this.fillContent(postData.content, postData.topics, isVideoPost)) {
            throw new Error("填写正文和话题失败");
        }

        // 步骤7：添加商品链接（如果有）
        if (postData.product_name) {
            logger.info("商品名称: " + postData.product_name);
            if (!this.addComponentAndProduct(postData.product_name, postData.comment_text)) {
                throw new Error("添加商品链接失败");
            }
        }

        // 步骤8：发布笔记
        if (!this.publishNote()) {
            throw new Error("发布笔记失败");
        }

        // 成功完成所有步骤
        this.status = "all_steps_completed";
        this.step = "completed";

        logger.info("✅ 完整流程执行成功！");
        return true;

    } catch (error) {
        logger.error("执行流程失败: " + error.message);
        throw error;
    }
};

/**
 * 点击添加组件
 */
XhsUploadService.prototype.clickAddComponent = function() {
    stepToast("添加组件入口");
    try {
        var addComponentElement = desc("添加组件").findOne(3000);
        if (addComponentElement) {
            var bounds = addComponentElement.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("点击添加组件按钮，坐标: " + centerX + ", " + centerY);
            click(centerX, centerY);
            toast("已点击添加组件");
            sleep(2000);
            return true;
        } else {
            logger.warn("未找到添加组件元素");
            return false;
        }
    } catch (error) {
        logger.error("点击添加组件失败: " + error.message);
        return false;
    }
};

/**
 * 点击商品选项
 */
XhsUploadService.prototype.clickProductOption = function() {
    stepToast("选择商品选项");
    try {
        // 兼容 desc 或 text 文案包含“商品”的元素
        var productElement = descContains("商品").findOne(2000) ||
                             textContains("商品").findOne(2000) ||
                             desc("商品").findOne(2000) ||
                             text("商品").findOne(2000);
        if (productElement) {
            var bounds = productElement.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("点击商品选项，坐标: " + centerX + ", " + centerY);
            click(centerX, centerY);
            toast("已点击商品选项");
            sleep(2000);

            // 若出现“本店商品”选项，兼容点击
            try {
                var localProduct = textContains("本店商品").findOne(2000);
                if (localProduct) {
                    var lb = localProduct.bounds();
                    click(lb.left + lb.width() / 2, lb.top + lb.height() / 2);
                    toast("已选择本店商品");
                    sleep(1000);
                }
            } catch (e) {
                logger.debug("本店商品选项未找到或点击失败: " + e.message);
            }

            return true;
        } else {
            logger.warn("未找到商品元素");
            return false;
        }
    } catch (error) {
        logger.error("点击商品选项失败: " + error.message);
        return false;
    }
};

function findRightmostSearchImageView(imageViews) {
    if (!imageViews || imageViews.length === 0) {
        return null;
    }

    var rightmostImageView = null;
    var maxX = -1;
    var candidateCount = 0;

    for (var i = 0; i < imageViews.length; i++) {
        var imageView = imageViews[i];
        if (!imageView || typeof imageView.bounds !== 'function') {
            continue;
        }

        var bounds = imageView.bounds();
        if (!bounds || typeof bounds.height !== 'function' || typeof bounds.width !== 'function') {
            continue;
        }

        if (bounds.top >= 400) {
            continue;
        }

        candidateCount++;
        var centerX = bounds.left + bounds.width() / 2;
        if (centerX > maxX) {
            maxX = centerX;
            rightmostImageView = imageView;
        }
    }

    logger.info("顶部400范围内的搜索图标候选数: " + candidateCount);
    return rightmostImageView;
}

function submitProductNameFallback(service, productName, options) {
    options = options || {};
    var sleepFn = options.sleepFn || sleep;
    var inputFn = options.inputFn || input;

    if (!service || typeof service.pressEnterKey !== 'function') {
        throw new Error("缺少可用的搜索确认方法");
    }

    sleepFn(1000);
    inputFn(productName);
    sleepFn(1000);
    service.pressEnterKey();
}

function confirmCommentAndReturn(options) {
    options = options || {};
    var collapseKeyboard = !!options.collapseKeyboard;
    var backFn = options.backFn || back;
    var sleepFn = options.sleepFn || sleep;
    var clickFn = options.clickFn || click;
    var toastFn = options.toastFn || toast;
    var findConfirmBackFn = options.findConfirmBackFn || function() {
        return text("确认并返回").findOne(2000) || textContains("确认并返回").findOne(2000);
    };

    if (collapseKeyboard) {
        backFn();
        sleepFn(500);
    }

    var confirmBack = findConfirmBackFn();
    if (confirmBack) {
        var cb = confirmBack.bounds();
        clickFn(cb.left + cb.width() / 2, cb.top + cb.height() / 2);
        toastFn("已点击确认并返回");
        logger.info("点击确认并返回按钮");
        sleepFn(800);
        return true;
    }

    logger.warn("未找到确认并返回按钮");
    return false;
}

function buildConfirmCommentSequence(hasCommentText, commentFilled) {
    var steps = [{ collapseKeyboard: false }];
    if (hasCommentText && commentFilled) {
        steps.push({ collapseKeyboard: true });
    }
    return steps;
}

/**
 * 点击最右侧的ImageView（搜索图标）
 */
XhsUploadService.prototype.clickRightmostImageView = function() {
    stepToast("查找可选商品图");
    try {
        var imageViews = className("ImageView").find();
        if (imageViews.length === 0) {
            logger.warn("未找到任何ImageView元素");
            return false;
        }

        var rightmostImageView = findRightmostSearchImageView(imageViews);

        if (rightmostImageView) {
            var bounds = rightmostImageView.bounds();
            var clickX = bounds.left + bounds.width() / 2;
            var clickY = bounds.top + bounds.height() / 2;

            logger.info("找到顶部400范围内最右侧的ImageView，点击坐标: " + clickX + ", " + clickY + "，top: " + bounds.top + "，height: " + bounds.height());
            click(clickX, clickY);
            toast("已点击最右侧的搜索图标");
            sleep(2000);
            return true;
        } else {
            logger.warn("未找到顶部位置小于400的搜索图标候选ImageView");
            return false;
        }
    } catch (error) {
        logger.error("点击最右侧ImageView失败: " + error.message);
        return false;
    }
};

/**
 * 输入商品名称
 */
XhsUploadService.prototype.inputProductName = function(productName) {
    stepToast("输入商品名称");
    productName = productName || "手机贴";

    try {
        sleep(1500);

        var inputElement = text("搜索店内商品").findOne(2000);
        if (inputElement) {
            logger.info("找到输入框，开始输入商品名称: " + productName);

            inputElement.click();
            sleep(500);
            inputElement.setText(productName);
            sleep(1000);

            toast("已输入商品名称：" + productName);
            logger.info("✅ 商品名称输入完成");
            return true;
        } else {
            logger.warn("未找到输入框");
            return false;
        }
    } catch (error) {
        logger.error("输入商品名称失败: " + error.message);
        return false;
    }
};

/**
 * 按Enter键（点击屏幕右下角）
 */
XhsUploadService.prototype.pressEnterKey = function() {
    stepToast("确认搜索/选中");
    try {
        var screenWidth = device.width;
        var screenHeight = device.height;
        var rightX = screenWidth * 0.9;
        var bottomY = screenHeight * 0.9;

        click(rightX, bottomY);
        toast("已点击屏幕右下角");
        logger.info("点击坐标: " + rightX + ", " + bottomY);
        sleep(1500);
        logger.info("✅ Enter键操作完成");
        return true;
    } catch (error) {
        logger.error("按Enter键失败: " + error.message);
        return false;
    }
};

/**
 * 点击ViewGroup元素
 */
XhsUploadService.prototype.clickViewGroup = function() {
    stepToast("查找并选择商品");
    try {
        var viewGroups = className("android.view.ViewGroup").find();
        logger.info("找到 " + viewGroups.length + " 个ViewGroup元素");

        if (viewGroups.length > 0) {
            var firstViewGroup = viewGroups[0];
            var bounds = firstViewGroup.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("点击第一个ViewGroup元素，坐标: " + centerX + ", " + centerY);
            click(centerX, centerY);
            toast("已点击ViewGroup元素");
            sleep(1000);
            logger.info("✅ ViewGroup点击完成");
            return true;
        } else {
            logger.warn("未找到任何ViewGroup元素");
            return false;
        }
    } catch (error) {
        logger.error("点击ViewGroup失败: " + error.message);
        return false;
    }
};

/**
 * 点击确认按钮
 */
XhsUploadService.prototype.clickConfirmButton = function() {
    stepToast("查找确认按钮");
    try {
        sleep(1000);

        var confirmButton = textContains("确认").findOne(5000);
        if (confirmButton) {
            var bounds = confirmButton.bounds();
            var centerX = bounds.left + bounds.width() / 2;
            var centerY = bounds.top + bounds.height() / 2;

            logger.info("找到确认按钮，坐标: " + centerX + ", " + centerY);
            logger.info("按钮文本: " + confirmButton.text());

            click(centerX, centerY);
            toast("已点击确认按钮");
            logger.info("✅ 确认按钮点击完成");
            sleep(1500);
            return true;
        } else {
            logger.warn("未找到确认按钮");
            return false;
        }
    } catch (error) {
        logger.error("点击确认按钮失败: " + error.message);
        return false;
    }
};

/**
 * 填写评论语
 */
XhsUploadService.prototype.fillCommentText = function(commentText) {
    stepToast("填写评论语");
    try {
        sleep(500);

        var settingButton = text("设置").findOne(2000) || textContains("设置").findOne(2000);
        if (settingButton) {
            var sb = settingButton.bounds();
            click(sb.left + sb.width() / 2, sb.top + sb.height() / 2);
            toast("已点击设置");
            logger.info("点击设置按钮");
            sleep(800);
        } else {
            logger.warn("未找到设置按钮");
        }

        var closeButton = text("关闭").findOne(2000) || textContains("关闭").findOne(2000) || className("android.widget.Switch").findOne(3000);
        if (closeButton) {
            var cb = closeButton.bounds();
            click(cb.left + cb.width() / 2, cb.top + cb.height() / 2);
            toast("已点击关闭");
            logger.info("点击关闭按钮");
            sleep(800);
        } else {
            logger.warn("未找到关闭按钮");
        }

        var editElement = className("android.widget.EditText").findOne(3000);
        if (editElement) {
            editElement.click();
            sleep(300);
            try {
                editElement.setText(commentText);
            } catch (e) {
                logger.warn("setText失败，改用input: " + e.message);
                input(commentText);
            }
            toast("评论语已填写");
            logger.info("评论语填写完成");
            sleep(500);
            return true;
        } else {
            logger.warn("未找到评论输入框");
            return false;
        }
    } catch (error) {
        logger.error("填写评论语失败: " + error.message);
        return false;
    }
};

/**
 * 添加组件和商品选择功能
 */
XhsUploadService.prototype.addComponentAndProduct = function(productName, commentText) {
    stepToast("开始添加组件/选择商品");
    this.step = "adding_component";

    try {
        sleep(2000); // 等待编辑界面稳定

        // 执行各个步骤
        if (!this.clickAddComponent()) {
            throw new Error("未找到添加组件的按钮");
        }

        if (!this.clickProductOption()) {
            throw new Error("未找到商品选项按钮");
        }

        if (!this.clickRightmostImageView()) {
            throw new Error("未找到搜索商品按钮");
        }

        if (!this.inputProductName(productName)) {
            // 尝试直接输入作为备用方案
            logger.info("未找到输入框，尝试直接输入");
            try {
                submitProductNameFallback(this, productName);
                toast("已通过直接输入方式完成商品名称输入");
                logger.info("✅ 通过直接输入方式完成商品名称输入");
            } catch (error) {
                logger.error("直接输入失败: " + error.message);
                throw new Error("无法输入商品名称: " + error.message);
            }
        } else {
            // 正常流程：输入成功后按Enter键
            this.pressEnterKey();
        }

        if (!this.clickViewGroup()) {
            logger.info("点击ViewGroup失败，但继续执行");
        }
        var hasCommentText = !!(commentText && commentText.trim().length > 0);
        var commentFilled = false;

        if (!confirmCommentAndReturn({
            collapseKeyboard: false
        })) {
            logger.info("点击确认并返回按钮失败，但继续执行");
        }

        if (hasCommentText) {
            commentFilled = this.fillCommentText(commentText.trim());
            if (!commentFilled) {
                logger.warn("评论语填写未成功");
            }
        } else {
            logger.info("评论语为空，跳过填写");
        }

        var confirmSteps = buildConfirmCommentSequence(hasCommentText, commentFilled);
        for (var confirmIndex = 1; confirmIndex < confirmSteps.length; confirmIndex++) {
            if (!confirmCommentAndReturn(confirmSteps[confirmIndex])) {
                logger.info("点击确认并返回按钮失败，但继续执行");
            }
        }

        if (!this.clickConfirmButton()) {
            logger.info("点击确认按钮失败，但继续执行");
        }

        // 点击回退按钮
        try {
            sleep(1000);
            back();
            toast("已点击回退按钮");
            logger.info("✅ 回退按钮点击完成");
            sleep(1000);
        } catch (error) {
            logger.info("点击回退按钮失败: " + error.message);
        }

        this.status = "product_added";
        this.step = "product_added";
        return true;

    } catch (error) {
        logger.error("添加组件和选择商品失败: " + error.message);
        throw error;
    }
};

/**
 * 获取当前状态
 */
XhsUploadService.prototype.getStatus = function() {
    return {
        status: this.status,
        step: this.step,
        packageName: this.packageName
    };
};

module.exports = XhsUploadService;
module.exports._test = {
    findRightmostSearchImageView: findRightmostSearchImageView,
    submitProductNameFallback: submitProductNameFallback,
    confirmCommentAndReturn: confirmCommentAndReturn,
    buildConfirmCommentSequence: buildConfirmCommentSequence
};
