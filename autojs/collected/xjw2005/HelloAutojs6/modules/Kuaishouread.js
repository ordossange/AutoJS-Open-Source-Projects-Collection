/**
 * 快手刷视频功能
 * 搜索关键词 → 点击视频 → 观看 → 点赞/收藏 → 退出 → 继续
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
    commentContentForTeethAdvertisement: ['高端大气上档次，值得推荐[玫瑰][玫瑰][玫瑰][赞][赞][赞][比心][比心][比心][666][666][666]', '以前买车总怕被坑，跑4S店腿快断了，后来听朋友说直接查底价靠谱，试了下真的省心', '现在价格多少', '这款车外观设计独特，线条流畅，澎湃霸气，内饰舒适宽敞，高配置，科技感拉满，安全性能好，马力强劲，能应付各样难行驶路段[赞]，广告创意不错。豪车高端大气上档次[赞][赞][赞][赞][赞]','非常喜欢气派非凡非常舒适颜色好看颜色好看完美性价比高值得信赖赏心悦目，配置齐全高端大气上档次高端大气上档次安全可靠品质保证空间大十全十美爱了爱了'],  // 评论内容  // 搜索关键词库
    commentContentForGameAdvertisement: ['玩传奇手游已经78年了', '传奇真的很好玩', '以前公会好多人一起玩传奇', '真怀念以前的传奇旧服开boss', '传奇游戏能恢复当年的辉煌嘛'],  // 评论内容  // 搜索关键词库
    runDuration: 40 * 60 * 1000,  // 运行时长：20分钟
    minWatchTime: 15 * 1000,  // 最少观看15秒
    maxWatchTime: 45 * 1000,  // 最多观看45秒
    likeProbability: 0.2,  // 点赞概率（20%）
    favoriteProbability: 0.2,  // 收藏概率（20%）
    commentProbability: 0.2,  // 评论概率（20%）
    interactionDelay: 3000,  // 观看多久后进行互动（3秒）
    searchContent: '传奇',  // 实际当前搜索的搜索的内容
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

    floatyTipWindow.setPosition(device.width/10, device.height/1.2);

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
    if (detectByOcrIfOneExist(["留下你的友善评论吧", "善语结善缘", "发条有爱评论"])) {
        console.log("在视频观看界面");
        return true;
    } else {
        console.log("不在视频观看界面");
        return false;
    }
}

/**
 * 通过剪贴板粘贴文本（支持任何输入法）
 */
function pasteText(text) {
    // 1. 复制到剪贴板
    setClip(text);
    sleep(300);
    
    // 用全局函数paste()粘贴
    paste();
    // 如果上面不行，试试方式B: 长按后点击粘贴
    // longClick(输入框x, 输入框y);
    // sleep(500);
    // click("粘贴");
}


// OCR查找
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
        //识别整个屏幕
        var results = ocr.detect(img);
        img.recycle();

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

//OCR识别
function clickByOCR(targetText, options) {
    options = options || {};
    ocr.mode = 'paddle'
    var maxAttempts = options.maxAttempts || 2;
    var waitTime = options.waitTime || 4000;
    
    console.log("开始OCR识别: [" + targetText.join(', ') + "]" + "ocr Mode:" + ocr.mode);
    
    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }
    
    var willingToClick = [];
    for (var attempt = 1; attempt <= maxAttempts; attempt++) {
        console.log("第 " + attempt + " 次尝试OCR");
        sleep(5000);
        willingToClick = [];

        var img = images.captureScreen();
        if (!img) {
            console.error("截图失败");
            continue;
        }
        
        var results = ocr.detect(img);
        img.recycle();
        
        if (!results || results.length === 0) {
            console.log("未识别到文字");
            sleep(2000);
            continue;
        }
        
        // 查找目标文字
        for (var r = 0; r < results.length; r++) {
            var result = results[r];
            var resultText = result.text || result.label || "";
            for (var t = 0; t < targetText.length; t++) {
                var target = targetText[t];
                if (resultText.indexOf(target) !== -1) {
                    willingToClick.push(result);
                    console.log("找到目标: \"" + resultText + "\"");
                }
            }
        }
        
        // 点击所有找到的目标
        for (var i = 0; i < willingToClick.length; i++) {
            var bounds = willingToClick[i].bounds;
            if (bounds) {
                // 点击位置靠中右边一点（偏移20%宽度）
                var centerX = bounds.centerX() + bounds.width() * 0.2;
                var centerY = bounds.centerY();
                
                console.log("点击坐标: (" + centerX + ", " + centerY + ")");
                click(centerX, centerY);
                sleep(waitTime);
                
                // 验证：检查目标是否消失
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
                    if (attempt === 2) {
                        console.log("可能已经成功签到，只是还有相关文本残留");
                        return true;
                    }
                }
            }
        }
    }
    sleep(2000);
    console.log("未找到目标文字");
    return false;
}

/**
 * 等待并返回，直到'领取'控件出现
 */
KuaishouWidget.prototype.waitAndBackUntilClaimAppears = function() {
    console.log("等待'领取'控件再次出现...");
    // 先确定当前是否在快手应用内：
    sleep(1000);

    var maxAttempts = 10;  // 最多尝试10次返回

    for (var i = 0; i < maxAttempts; i++) {
        console.log("第 " + (i + 1) + " 次返回");
        this.pressBack();
        sleep(200);

        if(detectByOcr(['视频', '搜索'])){
            console.log("成功返回到视频界面！！！")
            return true;
        }
        if(detectByOcr(["首页", "朋友"])){
            console.log("返回到首页！！！尝试转到视频界面")
            searchBtnInFirstPage = id("thanos_home_top_search").findOne(700);
            searchBtnInFirstPageForDouyin = className("android.widget.Button").desc("搜索").clickable(true).findOne(700);
            if (searchBtnInFirstPage) {
                clickByUiObject(searchBtnInFirstPage);
                console.log("成功返回到视频界面！！！")
                sleep(1000);
                return true;
            }
            if (searchBtnInFirstPageForDouyin) {
                clickByUiObject(searchBtnInFirstPageForDouyin);
                console.log("成功返回到视频界面！！！")
                sleep(1000);
                return true;
            }
            
        }

    }

    console.log("✗ 返回多次后仍未找到'领取'控件");
    return false;
};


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
 * 点击"视频"选项卡
 */
KuaishouWidget.prototype.clickVideoTab = function() {
    try {
        // 方式1: 通过文本精确匹配
        var videoTab = text('视频').findOne(2000);
        if (videoTab) {
            console.log("找到视频选项卡（精确匹配）");
            clickByUiObject(videoTab);
            sleep(1000);
            return true;
        }
        // 如果没有找到，通过OCR识别
        videoTab = clickByOCR(['视频'], { maxAttempts: 1, waitTime: 2000 });
        if (videoTab) {
            console.log("通过OCR识别找到视频选项卡");
            return true;
        }
        console.log("未找到视频选项卡");
        return false;
        
    } catch (error) {
        console.error("点击视频选项卡失败:", error.message);
        return false;
    }
};

/**
 * 随机点击一个视频（在视频列表中）
 */
KuaishouWidget.prototype.clickRandomVideo = function() {
    try {
        var width = device.width;
        var height = device.height;
        
        // 在屏幕中间区域随机点击（避开顶部和底部）
        var x = this._randomInt(width * 0.2, width * 0.8);
        var y = this._randomInt(height * 0.3, height * 0.7);
        
        console.log("点击视频位置: (" + x + ", " + y + ")");
        click(x, y);
        sleep(2000);  // 等待视频加载
        
        return true;
        
    } catch (error) {
        console.error("点击视频失败:", error.message);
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
        var duration = 200;
        var ratio = 0.2;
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
    click("发条有爱评论~")
    click('善语结善缘，恶言伤人心');
    sleep(1000);

    //选择评论内容: 如果视搜索的内容是传奇游戏，则用CONFIG.commentContentForGameAdvertisement，否则用CONFIG.commentContentForTeethAdvertisement
    var commentContent = '';
    if (CONFIG.searchContent.indexOf('传奇') !== -1) {
        commentContent = CONFIG.commentContentForGameAdvertisement[Math.floor(Math.random() * CONFIG.commentContentForGameAdvertisement.length)];
    } else {
        commentContent = CONFIG.commentContentForTeethAdvertisement[Math.floor(Math.random() * CONFIG.commentContentForTeethAdvertisement.length)];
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
        this.pressBack();
        return true;
    }
    else{
        console.log("✗ 未找到发送按钮 (id='finish_button'), 尝试直接点击发送");
        click("发送");
        this.pressBack();
        return true;
    }
}


/**
 * 点击评论按钮,同时输入评论内容，并点击发送
 */
KuaishouWidget.prototype.clickComment = function() {
    try {
        console.log("开始查找评论按钮...");
        var commentBtns = id('comment_icon').find(1000);
        
        if (commentBtns.length > 0) {
            // 把搜索到的全部点一次
            for (let i = 0; i < commentBtns.length; i++) {
                clickByUiObject(commentBtns[i]);
                sleep(200);
            }

            if(this.inputCommentContent()){
                console.log("✓ 评论操作完成");
                return true;
            }
            return false;
        }
        console.log("✗ 未找到评论按钮 (id='comment_icon')");
        if(this.clickByAvatarOffset('Comment')){
            this.inputCommentContent()
                console.log("✓ 评论操作完成");
                return true;
        }
        return false;
    } catch (error) {
        console.error("点击评论按钮失败:", error.message);
        return true;
    }
};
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


/**
 * 观看视频并随机互动
 */
function watchAndInteract(widget) {
    try {
        // 先判断是否进入了视频观看界面，给更多时间加载
        if (!widget.isInVideoView()) {
            console.log("不在视频界面，尝试返回，直到找到视频栏。");
            if(widget.waitAndBackUntilClaimAppears()){
                console.log("返回成功，重新进入视频界面。");
            }
            return false;
        }

        // 随机生成观看时长
        var watchTime = randomDelay(CONFIG.minWatchTime, CONFIG.maxWatchTime);
        console.log("观看时长: " + Math.floor(watchTime / 1000) + " 秒");
        CONFIG.interactionDelay = watchTime * 0.65;
        
        // 先观看一段时间再互动
        sleep(CONFIG.interactionDelay);
        
        // 随机点赞
        if (shouldPerformAction(CONFIG.likeProbability)) {
            console.log("→ 执行点赞");
            widget.clickLike();
            sleep(randomDelay(500, 1000));
        }
        
        // 随机收藏
        if (shouldPerformAction(CONFIG.favoriteProbability)) {
            console.log("→ 执行收藏");
            widget.clickCollect();
            sleep(randomDelay(500, 1000));
        }

        //随机评论
        if (shouldPerformAction(CONFIG.commentProbability)) {
            console.log("→ 执行评论");
            widget.clickComment();
            sleep(randomDelay(500, 1000));
        }
        
        // 继续观看剩余时间
        var remainingTime = watchTime - CONFIG.interactionDelay;
        if (remainingTime > 0) {
            sleep(remainingTime);
        }
        return true;
        
    } catch (error) {
        console.error("观看互动失败:", error.message);
    }
}



// ==================== 主业务逻辑 ====================
/**
 * 开始刷视频（搜索模式）
 */
function startBrowsingWithSearch() {
    var widget = new KuaishouWidget();
    var startTime = Date.now();
    var videoCount = 0;
    
    console.log("开始刷视频，持续运行 " + (CONFIG.runDuration / 60000) + " 分钟");
    
    while (Date.now() - startTime < CONFIG.runDuration) {
        videoCount++;
        console.log("\n========== 第 " + videoCount + " 轮 ==========");
        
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
        
        // 第四步：确定搜索，点击"视频"选项
        console.log("步骤4: 确定搜索并切换到视频");
        widget.clickSearchButton();
        sleep(2000);  // 等待搜索结果加载
        widget.clickVideoTab();
        
        // 第五步：每轮随机看3-5个视频
        var videosPerRound = randomDelay(3, 5);
        console.log("本轮将观看 " + videosPerRound + " 个视频");
        
        for (var v = 1; v <= videosPerRound; v++) {
            console.log("--- 第 " + v + "/" + videosPerRound + " 个视频 ---");
            
            // 随机点击一个视频
            console.log("步骤5-" + v + ": 随机点击一个视频");
            sleep(1500);  // 等待视频列表加载
            if (!widget.clickRandomVideo()) {
                console.log("点击视频失败，跳过...");
                continue;
            }
            
            // 观看视频并互动
            console.log("步骤6-" + v + ": 观看视频并随机互动");
            sleep(1000);
            if(!watchAndInteract(widget)){
                console.log("观看互动失败，跳过...");
                break;
            }
            
            // 退出视频，返回搜索结果
            console.log("步骤7-" + v + ": 退出视频");
            widget.pressBack();
            sleep(1000);
            
            // 向上滑动，查看更多视频（最后一个不滑动）
            if (v < videosPerRound) {
                console.log("步骤8-" + v + ": 向上滑动浏览下一个视频");
                widget.swipeUp();
                sleep(randomDelay(1000, 2000));
            }
        }
        
        console.log("本轮 " + videosPerRound + " 个视频观看完成");
        
        // 检查是否还有足够时间
        var remainingTime = CONFIG.runDuration - (Date.now() - startTime);
        console.log("剩余时间: " + Math.floor(remainingTime / 1000) + " 秒");
        
        if (remainingTime < 60000) {
            console.log("剩余时间不足1分钟，准备结束");
            break;
        }
    }
    
    console.log("总共观看了 " + videoCount + " 轮视频");
}


/**
 * 主函数
 */
function main() {
    console.log("=== 快手刷视频开始 ===");
    console.show()
    // 检查权限
    if (!checkPermissions()) {
        showFloatyTip("请先开启无障碍权限！", 3000);
        return;
    }
    
    showFloatyTip("请手动打开快手并进入首页，3秒后开始执行...", 3000);
    sleep(3000);
    
    // 开始刷视频
    startBrowsingWithSearch();
    
    console.log("=== 快手刷视频完成 ===");
    showFloatyTip("刷视频完成！", 3000);
}

// 执行主函数
main();

// 测试
// var widget = new KuaishouWidget();
// widget.isInVideoView();
// 第一步：点击搜索框(已通过测试)
// console.log("步骤1: 点击搜索框");
// if (!widget.clickSearchBox()) {
//     console.log("未找到搜索框，等待后重试...");
//     sleep(2000);
// }
// 第二步：点击清除按钮(已通过测试)
// console.log("步骤2: 点击清除按钮");
// if(!widget.clickClearBtn()){
//     console.log("点击清除按钮失败，等待后重试...");
//     sleep(2000);
// }
// 第三步：输入搜索关键词(已通过测试)
// console.log("步骤3: 输入搜索关键词");
// var keyword = getRandomKeyword();
// console.log("搜索关键词: " + keyword);
// CONFIG.searchContent = keyword;
// widget.inputText(keyword);
// 第四步：确定搜索并切换到视频()
// console.log("步骤4: 确定搜索并切换到视频");
// widget.clickSearchButton();
// sleep(2000);  // 等待搜索结果加载
// widget.clickVideoTab();
// 第五步：测试判断是否在视频观看界面
// console.log("测试判断是否在视频观看界面");
// if(widget.isInVideoView()){
//     console.log("在视频观看界面");
// } else {
//     console.log("不在视频观看界面");
// }


// user_avatar = id("user_avatar").className("android.widget.ImageView").findOne(1000)
// if(user_avatar){
//     console.log("找到了用户头像");
//     console.log(user_avatar.center());
// }
// click(1153.0, 1325.0);
// console.log(device.height);
// widget.clickLike();
// widget.clickCollect();
// watchAndInteract(widget);
// var userAvatar = id("user_avatar").className("android.widget.ImageView").find(1000);
// var realAvatarCenter = null;
// if (userAvatar.length > 0) {
//     for (let i = 0; i < userAvatar.length; i++) {
//         console.log("用户头像 " + (i+1) + " 中心: " + userAvatar[i].center());
//         Center = userAvatar[i].center();
//         if(Center.x > 0 && Center.x < device.width && Center.y >0 && Center.y < device.height){
//             realAvatarCenter = Center;
//             break;
//         }
//     }
// }
// console.log("真实用户头像中心: " + realAvatarCenter);
// click('善语结善缘，恶言伤人心');
// widget.inputCommentContent();
// widget.clickComment();

// var searchBtn2 = className("android.view.View").clickable(true).enabled(true).find();
// if(searchBtn2.length > 0){
//     for (let i = 0; i < searchBtn2.length; i++){
//         console.log("搜索按钮 " + (i+1) + " 中心: " + searchBtn2[i].center());
//     }
// }

//OCR识别测试
// ocr.mode = "paddle";
// var img = images.captureScreen();
// var results = ocr.detect(img)
// img.recycle();
// for (var i = 0; i < results.length; i++) {
//     var result = results[i];
//     console.log("OCR识别结果 " + (i+1) + ": " + result.label);
// }
// console.log("OCR Mode:" + ocr.mode);