/**
 * 快手刷直播功能
 * 搜索关键词 → 点击直播间 → 观看互动 → 退出 → 继续
 */

// ==================== 配置参数 ====================
var CONFIG = {
    keywords: [
        '30万左右汽车推荐',
        '什么车最省油又耐用',
        '特斯拉model3怎么样',
        '40万以内汽车推荐',
        '宝马3系',
        '奔驰A级',
        '性价比高的汽车推荐',
        '爆火的传奇手游推荐',
        '微氪传奇手游推荐',
        '原始传奇',
        '复古传奇',
        '传奇私服',
        '传奇2025年推荐'
    ],
    commentContentForGeneral: ['主播好', '666', '主播好，谢谢分享！', '讲得不错', '学习了'],
    commentContentForCar: ['高端大气上档次，值得推荐[赞][赞][赞]', '以前买车总怕被坑，跑4S店腿快断了，后来听朋友说直接查底价靠谱，试了下真的省心', '现在价格多少', '这款车外观设计独特，线条流畅，澎湃霸气', '性价比很高'],
    commentContentForGame: ['玩传奇手游已经78年了', '传奇真的很好玩', '以前公会好多人一起玩传奇', '真怀念以前的传奇旧服开boss', '传奇游戏能恢复当年的辉煌嘛'],
    runDuration: 40 * 60 * 1000,  // 运行时长：40分钟
    minWatchTime: 10 * 1000,  // 最少观看10秒
    maxWatchTime: 30 * 1000,  // 最多观看30秒
    minLiveWatchTime: 300,  // 直播最少观看300秒（随机）
    maxLiveWatchTime: 900,  // 直播最多观看900秒（随机）
    commentProbability: 0.6,  // 评论概率（30%）
    searchContent: '传奇',  // 实际当前搜索的内容
};

// ==================== UI控件类 ====================
/**
 * 快手UI控件类
 * 负责查找和点击各种UI控件
 */
function KuaishouWidget() {
    // 构造函数
}


// 全局悬浮窗变量，用于关闭旧窗口
var floatyTipWindow = null;

function showFloatyTip(text, duration) {
    // 先关闭旧的悬浮窗
    if (floatyTipWindow) {
        try {
            floatyTipWindow.close();
        } catch (e) {}
        floatyTipWindow = null;
    }

    floatyTipWindow = floaty.rawWindow(
        <frame gravity="center">
            <text id="text" color="green" textSize="14sp">{text}</text>
        </frame>
    );

    floatyTipWindow.setPosition(device.width/2, device.height/1.2);

    setTimeout(function() {
        if (floatyTipWindow) {
            try {
                floatyTipWindow.close();
            } catch (e) {}
            floatyTipWindow = null;
        }
    }, duration || 2000);
}

// OCR查找（只要找到任意一个就返回true）
function detectByOcrIfOneExist(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle';
    var maxAttempts = options.maxAttempts || 1;

    console.log("开始OCR检测(任意匹配): [" + targetText.join(', ') + "]" + " ocr Mode:" + ocr.mode);

    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }

    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR检测");
        sleep(2000);

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        //识别整个屏幕
        var results = ocr.detect(img);
        img.recycle();

        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }

        // 在OCR结果中查找目标文字，找到任意一个就立即返回
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            for (var t = 0; t < targetText.length; t++) {
                var target = targetText[t];
                if (resultText.indexOf(target) !== -1) {
                    console.log("✓ 找到目标: \"" + target + "\" 在 \"" + resultText + "\"");
                    return true;
                }
            }
        }

        console.log("⚠ 未找到任何目标文字");
    }

    console.log("未找到任何目标文字");
    return false;
}

KuaishouWidget.prototype.isInVideoView = function() {
    // 综合判断：优先检查控件ID，备用OCR检测
    var likeBtn = id('like_icon').findOne(500);
    var collectBtn = id('collect_icon').findOne(500);
    var commentBtn = id("comment_icon").findOne(500);

    if (likeBtn || collectBtn || commentBtn) {
        console.log("✓ 在视频/直播观看界面（通过控件ID）");
        return true;
    }

    // 备用方案：OCR检测直播特征文字
    if (detectByOcrIfOneExist(['说点什么', '发条评论', '观众'], {maxAttempts: 1})) {
        console.log("✓ 在直播观看界面（通过OCR）");
        return true;
    }

    console.log("✗ 不在视频/直播观看界面");
    return false;
}

/**
 * 通过剪贴板粘贴文本（支持任何输入法）
 * 增强版：添加错误处理和替代方案
 */
function pasteText(text) {
    try {
        // 1. 复制到剪贴板
        setClip(text);
        sleep(300);

        // 2. 尝试使用全局paste()函数
        paste();
        sleep(200);
        console.log("✓ 使用paste()粘贴成功");
        return true;
    } catch (e) {
        console.log("⚠ paste()失败: " + e.message);

        // 3. 备用方案：尝试通过点击"粘贴"按钮
        try {
            sleep(300);
            var pasteBtn = text("粘贴").findOne(500);
            if (pasteBtn) {
                pasteBtn.click();
                console.log("✓ 使用粘贴按钮成功");
                return true;
            }
        } catch (e2) {
            console.error("✗ 粘贴按钮方案也失败: " + e2.message);
        }

        return false;
    }
}


//OCR识别并点击
function clickByOCR(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle'
    var maxAttempts = options.maxAttempts || 2;
    var waitTime = options.waitTime || 4000;
    var excludeText = options.excludeText || [];  // 排除文本列表，如 ['中', '附近']
    var onlyDetectPartial = options.onlyDetectPartial || false; // 是否只检测部分匹配
    
    console.log("开始OCR识别: [" + targetText.join(', ') + "]" + " ocr Mode:" + ocr.mode);
    if (excludeText.length > 0) {
        console.log("排除包含文字: [" + excludeText.join(', ') + "]");
    }

    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }

    var willingToClick = [];
    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR");
        sleep(2000);
        willingToClick = [];

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        //只识别屏幕上五分之一部分
        if(onlyDetectPartial){
            console.log("仅识别屏幕上五分之一部分文字");
            var cropImg = images.clip(img, 0, 0, device.width, device.height / 5);
            var results = ocr.detect(cropImg);
            img.recycle();
            cropImg.recycle();
        }else{
            var results = ocr.detect(img);
            img.recycle();
        }

        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }

        // 查找目标文字
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";

            // 检查是否包含排除文字
            var shouldExclude = false;
            for (var e = 0; e < excludeText.length; e++) {
                if (resultText.indexOf(excludeText[e]) !== -1) {
                    console.log("⊘ 跳过（包含排除文字）: \"" + resultText + "\"");
                    shouldExclude = true;
                    break;
                }
            }

            // 如果不被排除，且包含目标文字，则添加到点击列表
            if (!shouldExclude) {
                for (var t = 0; t < targetText.length; t++) {
                    var target = targetText[t];
                    if (resultText.indexOf(target) !== -1) {
                        willingToClick.push(result);
                        console.log("✓ 找到目标: \"" + resultText + "\"");
                    }
                }
            }
        }

        if (willingToClick.length <= 0) {
            console.log("未找到符合条件的目标文字");
            return false;
        }

        // 先点击所有找到的目标
        for (var i = 0; i < willingToClick.length; i++) {
            var bounds = willingToClick[i].bounds;
            if (bounds) {
                // 点击位置靠中右边一点（偏移20%宽度）
                var centerX = bounds.centerX() + bounds.width() * 0.2;
                var centerY = bounds.centerY();

                console.log("点击坐标: (" + centerX + ", " + centerY + ")");
                click(centerX, centerY);
            }
        }

        // 等待点击生效
        sleep(waitTime);

        // 统一验证：检查目标是否消失
        var verifyImg = images.captureScreen();
        var verifyResults = ocr.detect(verifyImg);
        verifyImg.recycle();

        var stillExists = false;
        if (verifyResults) {
            for (var v = 0; v < verifyResults.length; v++) {
                var verifyResult = verifyResults[v];
                var verifyText = verifyResult.text || verifyResult.label || "";
                for (var tt = 0; tt < targetText.length; tt++) {
                    var targetItem = targetText[tt];
                    if (verifyText.indexOf(targetItem) !== -1) {
                        stillExists = true;
                        break;
                    }
                }
                if (stillExists) break;
            }
        }

        if (!stillExists) {
            console.log("✓ 点击成功，目标已消失");
            return true;
        } else {
            console.log("⚠ 目标仍存在，可能点击失败");
            if (attempt === maxAttempts) {
                console.log("可能已经成功，只是还有相关文本残留");
                return true;
            }
        }
    }
    sleep(2000);
    console.log("未找到目标文字");
    return false;
}

// OCR查找 - 检测所有目标文字是否都在页面中
function detectByOcr(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle';
    var maxAttempts = options.maxAttempts || 2;

    console.log("开始OCR检测: [" + targetText.join(', ') + "]" + " ocr Mode:" + ocr.mode);

    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }

    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR检测");
        sleep(2000);

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        //只识别屏幕上五分之一部分
        var cropImg = images.clip(img, 0, 0, device.width, device.height / 5);
        var results = ocr.detect(cropImg);
        img.recycle();
        cropImg.recycle();

        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }

        // 记录每个目标文字是否被找到
        var foundTexts = {};
        for (var t = 0; t < targetText.length; t++) {
            foundTexts[targetText[t]] = false;
        }

        // 在OCR结果中查找目标文字
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            for (var t = 0; t < targetText.length; t++) {
                var target = targetText[t];
                if (!foundTexts[target] && resultText.indexOf(target) !== -1) {
                    foundTexts[target] = true;
                    console.log("找到目标: \"" + target + "\" 在 \"" + resultText + "\"");
                }
            }
        }

        // 检查是否所有文字都已找到
        var allFound = true;
        var notFoundList = [];
        for (var t = 0; t < targetText.length; t++) {
            if (!foundTexts[targetText[t]]) {
                allFound = false;
                notFoundList.push(targetText[t]);
            }
        }

        if (allFound) {
            console.log("✓ 所有目标文字都已找到");
            return true;
        } else {
            console.log("⚠ 未找到的文字: [" + notFoundList.join(', ') + "]");
        }
    }

    console.log("未找到所有目标文字");
    return false;
}

/**
 * 点击搜索框
 */
KuaishouWidget.prototype.clickSearchBox = function() {
    try {
        // 方式1: 通过 id=search_result_text 查找
        var searchBox = id("search_result_text").findOne(500);
        if (searchBox) {
            searchBox.click();
            console.log("✓ 通过 id=search_result_text 找到搜索框");
            return true;
        }
        
        // 方式2: 通过 id=editor 查找
        searchBox = id("editor").findOne(500);
        if (searchBox) {
            searchBox.click();
            console.log("✓ 通过 id=editor 找到搜索框");
            return true;
        }
        // 方法3: 应对抖音的id查找：
        searchBox =  id("fl_intput_hint_container").findOne(500)
        if (searchBox) {
            clickByUiObject(searchBox);
            console.log("✓ 通过 id=fl_intput_hint_container 找到搜索框");
            return true;
        }
        console.log("✗ 未找到搜索框");
        return false;
    } catch (error) {
        console.error("点击搜索框失败: " + error.message);
        return false;
    }
};

/**
 * 点击搜索按钮（确认搜索）
 */
KuaishouWidget.prototype.clickSearchButton = function() {
    try {
        // 方式1: 通过文本查找搜索按钮
        var searchBtn = text('搜索').findOne(1000);
    if (searchBtn) {
            console.log("找到搜索按钮控件!!");
            clickByUiObject(searchBtn);
            return true;
        }
        
        
        // 方式2: 通过描述查找
        searchBtn = desc('查找').findOne(1000);
        if (searchBtn) {
            console.log("通过desc找到搜索按钮");
            searchBtn.click();
            return true;
        }
        
    } catch (error) {
        console.error("点击搜索按钮失败:", error.message);
        return false;
    }
};

/**
 * 点击"直播"选项卡
 */
KuaishouWidget.prototype.clickLiveTab = function() {
    try {
        // 方式1: 通过文本精确匹配
        var liveTab = text('直播').findOne(2000);
        if (liveTab) {
            console.log("找到直播选项卡（精确匹配）");
            clickByUiObject(liveTab);
            sleep(1000);
            return true;
        }
        // 如果没有找到，通过OCR识别
        liveTab = clickByOCR(['直播'], { maxAttempts: 2, waitTime: 2000, excludeText: ['附近', '中'], onlyDetectPartial: true });
        if (liveTab) {
            console.log("通过OCR识别找到直播选项卡");
            return true;
        }
        console.log("未找到直播选项卡");
        return false;

    } catch (error) {
        console.error("点击直播选项卡失败:", error.message);
        return false;
    }
};

/**
 * 随机点击一个直播间（在直播列表中）
 */
KuaishouWidget.prototype.clickRandomLive = function() {
    try {
        var width = device.width;
        var height = device.height;

        // 在屏幕中间区域随机点击（避开顶部和底部）
        var x = this._randomInt(width * 0.2, width * 0.8);
        var y = this._randomInt(height * 0.3, height * 0.7);

        console.log("点击直播间位置: (" + x + ", " + y + ")");
        click(x, y);
        sleep(2000);  // 等待直播间加载

        return true;

    } catch (error) {
        console.error("点击直播间失败:", error.message);
        return false;
    }
};

/**
 * 根据用户头像相对位置点击点赞/收藏按钮
 * @param {string} type - 'like' 或 'collect' 或 'Comment'
 */
KuaishouWidget.prototype.clickByAvatarOffset = function(type) {
    try {
        // 查找用户头像
        var userAvatar = id("user_avatar").className("android.widget.ImageView").find(1000);
        var realAvatarCenter = null;
        if (userAvatar.length > 0) {
            for (let i = 0; i < userAvatar.length; i++) {
                // console.log("用户头像 " + (i+1) + " 中心: " + userAvatar[i].center());
                Center = userAvatar[i].center();
                if(Center.x > 0 && Center.x < device.width && Center.y >0 && Center.y < device.height){
                    realAvatarCenter = Center;
                    break;
                }
            }
        }
        // console.log("真实用户头像中心: " + realAvatarCenter);
        var avatarCenter = realAvatarCenter;
        var avatarX = avatarCenter.x;
        var avatarY = avatarCenter.y;

        console.log("用户头像中心: (" + avatarX + ", " + avatarY + ")");

        // 根据已知的相对偏移量计算目标位置
        // 点赞按钮偏移: (+9, +227)
        // 收藏按钮偏移: (+7, +706)
        var offsetX, offsetY;
        if (type === 'like') {
            offsetX = 9;
            offsetY = 227;
        } else if (type === 'collect') {
            offsetX = 7;
            offsetY = 706;
        } else if (type === 'Comment') { 
            offsetX = 3;
            offsetY = 462;
        }
        else {
            console.log("无效的按钮类型: " + type);
            return false;
        }

        // 计算目标点击位置
        var targetX = Math.round(avatarX + offsetX);
        var targetY = Math.round(avatarY + offsetY);

        console.log("点击" + (type === 'like' ? '点赞' : (type === 'collect' ? '收藏' : '评论')) + "按钮: (" + targetX + ", " + targetY + ")");

        // 执行点击
        click(targetX, targetY);
        sleep(500);

        return true;
    } catch (error) {
        console.error("通过头像偏移点击失败:", error.message);
        return false;
    }
};

/**
 * 点击点赞按钮
 * TODO: 需要根据实际界面实现
 */
KuaishouWidget.prototype.clickLike = function() {
    try {
        // 优先尝试直接查找
        likeBtns = id('like_icon').find(500);
        if (likeBtns.length > 0) {
            console.log("通过id找到点赞按钮");
            for (let i = 0; i < likeBtns.length; i++) {
                clickByUiObject(likeBtns[i]);
                sleep(200);
            }
            return true;
        }

        console.log("未直接找到点赞按钮，尝试通过头像相对位置点击");
        // 备用方案：通过用户头像相对位置点击
        return this.clickByAvatarOffset('like');

    } catch (error) {
        console.error("点赞失败:", error.message);
        return true;
    }
};

/**
 * 点击收藏按钮
 */
KuaishouWidget.prototype.clickCollect = function() {
    try {
        // 优先尝试直接查找
        collectBtns = id('collect_icon').find(500);
        if (collectBtns.length > 0) {
            console.log("通过id找到收藏按钮");
            for (let i = 0; i < collectBtns.length; i++) {
                clickByUiObject(collectBtns[i]);
                sleep(200);
            }
            return true;
        }

        console.log("未直接找到收藏按钮，尝试通过头像相对位置点击");
        // 备用方案：通过用户头像相对位置点击
        return this.clickByAvatarOffset('collect');

    } catch (error) {
        console.error("收藏失败:", error.message);
        return true;
    }
};

/**
 * 向下滑动屏幕
 */
KuaishouWidget.prototype.swipeUp = function() {
    try {
        var duration = 300;
        var ratio = 0.5;
        var x = device.width / 2;
        var y_start = device.height * 0.7;
        var y_end = device.height * (0.7 - ratio);
        return swipe(x, y_start, x, y_end, duration);
    } catch (error) {
        console.error("滑动失败:", error.message);
        return false;
    }
};

/**
 * 返回上一页
 */
KuaishouWidget.prototype.pressBack = function() {
    try {
        sleep(1000);
        back();
        return true;
    } catch (error) {
        console.error("返回失败:", error.message);
        return false;
    }
};

/**
 * 输入文本（使用剪贴板粘贴，支持任何输入法）
 */
KuaishouWidget.prototype.inputText = function(inputTextValue) {
    try {
        console.log("输入文本: " + inputTextValue);
        pasteText(inputTextValue);
        console.log("✓ 文本输入完成");
        sleep(500);
        return true;
    } catch (error) {
        console.error("输入文本失败:", error.message);
        return false;
    }
};


KuaishouWidget.prototype.clickClearBtn = function() {
    var clearBtn = id('clear_button').find(1000);
    if (clearBtn.length > 0) {
        for (let i = 0; i < clearBtn.length; i++) {
            clickByUiObject(clearBtn[i]);
            sleep(200);
        }
        return true;
    }
    else {
        var clearBtnForDouyin = id("btn_clear").find(1000);
        if (clearBtnForDouyin.length > 0) {
            for (let i = 0; i < clearBtnForDouyin.length; i++) {
                clickByUiObject(clearBtnForDouyin[i]);
                sleep(200);
            }
            return true;
        }
        return false;
    }
}


/**
 * 
 * 评论的具体操作
 */
KuaishouWidget.prototype.inputCommentContent = function() {
    sleep(1000);
    //先找到焦点，然后输入评论内容
    click("说点什么...")
    click("发条评论");
    sleep(1000);

    //选择评论内容: 根据搜索内容选择合适的评论库
    var commentContent = '';
    if (CONFIG.searchContent.indexOf('传奇') !== -1 || CONFIG.searchContent.indexOf('游戏') !== -1) {
        commentContent = CONFIG.commentContentForGame[Math.floor(Math.random() * CONFIG.commentContentForGame.length)];
    } else if (CONFIG.searchContent.indexOf('车') !== -1) {
        commentContent = CONFIG.commentContentForCar[Math.floor(Math.random() * CONFIG.commentContentForCar.length)];
    } else {
        commentContent = CONFIG.commentContentForGeneral[Math.floor(Math.random() * CONFIG.commentContentForGeneral.length)];
    }
    console.log("输入评论内容: " + commentContent);
    this.inputText(commentContent);

    //点击发送
    console.log("查找发送按钮...");
    var sendBtn = id('finish_button').clickable(true).findOne(1000);
    if (sendBtn) {
        console.log("✓ 找到发送按钮，点击");
        sendBtn.click();
        console.log("✓ 评论发送成功");
        return true;
    }
    else{
        console.log("✗ 未找到发送按钮 (id='finish_button'), 尝试直接点击发送");
        click("发送");
        return true;
    }
}


/**
 * 点击评论按钮,同时输入评论内容，并点击发送
 * （直播场景通常直接在直播间输入评论，不需要点击评论按钮）
 */
KuaishouWidget.prototype.clickComment = function() {
    try {
        // 直播场景：直接输入评论
        return this.inputCommentContent();
    } catch (error) {
        console.error("评论操作失败:", error.message);
        return false;
    }
};


/**
 * 返回主页面
 */
KuaishouWidget.prototype.pressBackUntilMainPage = function() {
    console.log("执行pressBackUntilMainPage方法！！！");
    // 先确定当前是否在快手应用内：
    sleep(1000);
    var maxAttempts = 6;  // 最多尝试6次返回

    for(var i = 0; i < maxAttempts; i++) {
        this.pressBack();
        sleep(500);
        if(detectByOcrIfOneExist(['关注并退出'], {maxAttempts: 1})){
            clickByOCR(['关注并退出'], {maxAttempts: 1});
            return true;
        }
        sleep(1000);
        if(detectByOcrIfOneExist(['退出直播间', {maxAttempts: 1}])) {
            clickByOCR(['退出直播间'], {maxAttempts: 1});
            return true;
        }
        sleep(1000);
        if(detectByOcr(['直播', '搜索'], {maxAttempts: 1})){
            console.log("✗ 已返回到首页，点击赚钱界面并且结束。");
            return false;
        }
    }


    console.log("✗ 返回多次后仍未找到'领取'控件");
    return false;

}
/**
 * 私有方法：生成随机整数
 */
KuaishouWidget.prototype._randomInt = function(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
};

// ==================== 工具函数 ====================
/**
 * 随机延迟
 */
function randomDelay(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
}

/**
 * 判断是否执行某个动作
 */
function shouldPerformAction(probability) {
    return Math.random() < probability;
}

/**
 * 点击UI对象
 */
function clickByUiObject(UiObject) {
    try {
        const bounds = UiObject.bounds();
        return click(bounds.centerX(), bounds.centerY());
    } catch (error) {
        console.error("点击失败:", error);
        return false;
    }
}


/**
 * 获取随机关键词
 */
function getRandomKeyword() {
    var index = Math.floor(Math.random() * CONFIG.keywords.length);
    return CONFIG.keywords[index];
}

/**
 * 检查权限
 */
function checkPermissions() {
    if (auto.service == null) {
        console.log("❌ 无障碍权限未开启");
        return false;
    }
    console.log("✅ 权限检查通过");
    return true;
}


function isInLiveView() {
    return detectByOcrIfOneExist(['说点什么']); // 如果检测到“说点什么”控件，则认为当前在直播界面
}


/**
 * 观看直播并互动
 */
function watchAndInteract(widget) {
    try {
        // 第一步：随机等待0-20秒，期间每10-15秒快速点击屏幕10-15次，防止直播静止
        var totalWatchTime = randomDelay(CONFIG.minLiveWatchTime, CONFIG.maxLiveWatchTime);
        var elapsed = 0;
        var centerX = device.width / 2;
        var centerY = device.height / 2;

        console.log("观看时长: " + totalWatchTime + " 秒");

        while (elapsed < totalWatchTime) {
            // 每10-15秒进行一次快速点击
            var interval = randomDelay(10, 30);
            var remainingTime = totalWatchTime - elapsed;
            var actualInterval = Math.min(interval, remainingTime);
            sleep(actualInterval * 1000);
            elapsed += actualInterval;

            // 快速点击屏幕10-15次
            var clickCount = randomDelay(10, 20);
            for (var j = 0; j < clickCount; j++) {
                var offsetX = Math.floor(Math.random() * 100) - 50;
                var offsetY = Math.floor(Math.random() * 100) - 50;
                click(centerX + offsetX, centerY + offsetY);
                sleep(30);
            }
            console.log("快速点击 " + clickCount + " 次，已观看 " + elapsed + " 秒");
        }

        // 第二步：随机决定是否评论
        if (shouldPerformAction(CONFIG.commentProbability)) {
            console.log("→ 执行评论操作");
            widget.clickComment();
        } else {
            console.log("→ 跳过评论");
        }

        return true;

    } catch (error) {
        console.error("观看互动失败:", error.message);
        return false;
    }
}



// ==================== 主业务逻辑 ====================
/**
 * 开始刷视频（搜索模式）
 */
function startBrowsingWithSearch() {
    var widget = new KuaishouWidget();
    var startTime = Date.now();
    var liveCount = 0;

    console.log("开始刷直播，持续运行 " + (CONFIG.runDuration / 60000) + " 分钟");

    while (Date.now() - startTime < CONFIG.runDuration) {
        liveCount++;
        console.log("\n========== 第 " + liveCount + " 轮 ==========");
        
        // 第一步：点击搜索框
        console.log("步骤1: 点击搜索框");
        if (!widget.clickSearchBox()) {
            console.log("未找到搜索框，等待后重试...");
            sleep(2000);
        }
        
        //第二步：点击清除按钮
        console.log("步骤2: 点击清除按钮");
        sleep(1000);
        if(!widget.clickClearBtn()){
            console.log("点击清除按钮失败，等待后重试...");
            sleep(2000);
        }
        
        // 第三步：输入搜索关键词
        console.log("步骤3: 输入搜索关键词");
        var keyword = getRandomKeyword();
        console.log("搜索关键词: " + keyword);
        CONFIG.searchContent = keyword;
        widget.inputText(keyword);
        
        // 第四步：确定搜索，点击"直播"选项
        console.log("步骤4: 确定搜索并切换到直播");
        widget.clickSearchButton();
        sleep(3000);  // 等待搜索结果加载
        widget.clickLiveTab();
        
        // 第五步：每轮随机看1-3个直播间
        var livesPerRound = randomDelay(2, 5);
        console.log("本轮将观看 " + livesPerRound + " 个直播间");

        for (var v = 1; v <= livesPerRound; v++) {
            console.log("--- 第 " + v + "/" + livesPerRound + " 个直播间 ---");

            // 随机点击一个直播间
            console.log("步骤5-" + v + ": 随机点击一个直播间");
            sleep(1500);  // 等待直播列表加载
            if (!widget.clickRandomLive()) {
                console.log("点击直播间失败，跳过...");
                continue;
            }

            // 检查是否在直播界面
            if(isInLiveView()){
                console.log("✓ 确认在直播观看界面");
            }else{
                console.log("✗ 未进入直播观看界面，跳过...");
                widget.pressBackUntilMainPage();
                break;
            }

            // 观看直播并互动
            console.log("步骤6-" + v + ": 观看直播并互动");
            sleep(1000);
            if(!watchAndInteract(widget)){
                console.log("观看互动失败，跳过...");
                break;
            }

            // 向上滑动，查看更多直播间（最后一个不滑动）
            if (v < livesPerRound) {
                console.log("步骤7-" + v + ": 向上滑动浏览下一个直播间");
                widget.swipeUp();
                sleep(randomDelay(1000, 2000));
                continue;
            }

            // 退出直播，返回搜索结果
            console.log("步骤7-" + v + ": 退出直播");
            widget.pressBackUntilMainPage();
            sleep(1000);

        }

        console.log("本轮 " + livesPerRound + " 个直播间观看完成");
        
        // 检查是否还有足够时间
        var remainingTime = CONFIG.runDuration - (Date.now() - startTime);
        console.log("剩余时间: " + Math.floor(remainingTime / 1000) + " 秒");
        
        if (remainingTime < 60000) {
            console.log("剩余时间不足1分钟，准备结束");
            break;
        }
    }
    
    console.log("总共观看了 " + liveCount + " 轮直播间");
}


/**
 * 主函数
 */
function main() {
    console.log("=== 快手刷直播开始 ===");
    console.show()
    // 检查权限
    if (!checkPermissions()) {
        showFloatyTip("请先开启无障碍权限！", 3000);
        return;
    }
    
    showFloatyTip("正在执行", 3000);
    sleep(3000);
    
    // 开始刷视频
    startBrowsingWithSearch();
    
    console.log("=== 快手刷直播完成 ===");
    showFloatyTip("刷直播完成！", 3000);
}

// 执行主函数
main();
