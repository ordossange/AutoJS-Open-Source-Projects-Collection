/**
 * 快手刷发现页功能
 * 自动浏览推荐视频流，识别关键字并互动
 */

// ==================== 配置参数 ====================
var CONFIG = {
    keywords: ['传奇', '车', '牙', '游戏', '王者', '诛仙', '比亚迪', '奥迪', '奇瑞', '长安', '口腔', '一汽', '大众', '红旗',  '南昌', '宜春', '上高', '元', '养生', '调理', '肝', '肾', '耳', '脚'],  // 关键字列表
    commentContentForGame: ['这游戏好玩吗？', '试试这个传奇', '我也玩过', '画面不错', '666', '想试试'],  // 游戏类评论
    commentContentForCar: ['这车不错', '想买', '多少钱？', '性价比高', '好看', '推荐'],  // 汽车类评论
    commentContentForDental: ['哪家医院？', '价格贵吗？', '效果怎么样', '想去试试', '推荐一下'],  // 牙科类评论
    commentContentForMedical: ['效果好吗？', '哪里买的？', '价格怎么样？', '适合我吗？', '想试试'],  // 医疗类评论
    commentContentForGeneral: ['讲的不错', '学到了', '感谢分享', '赞', '收藏了', '666'],  // 通用评论
    detectedKeyword: '',  // 当前检测到的关键字
    minWatchTime: 30,  // 匹配关键字时最少观看15秒
    maxWatchTime: 45,  // 匹配关键字时最多观看25秒
    likeProbability: 0.5,  // 点赞概率（50%）
    favoriteProbability: 0.3,  // 收藏概率（50%）
    commentProbability: 0.3,  // 评论概率（50%）
    runDuration: 40 * 60 * 1000,  // 运行时长：40分钟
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

    floatyTipWindow.setPosition(device.width/2, device.height/1.3);

    setTimeout(function() {
        if (floatyTipWindow) {
            try {
                floatyTipWindow.close();
            } catch (e) {}
            floatyTipWindow = null;
        }
    }, duration || 2000);
}


// OCR查找（检测是否包含任意关键字，并返回检测到的关键字）
function detectKeywordsInVideo(keywords) {
    ocr.mode = 'paddle';

    console.log("开始OCR检测关键字: [" + keywords.join(', ') + "]");

    if (!images.requestScreenCapture(false)) {
        console.error("截图权限申请失败");
        return false;
    }

    var img = images.captureScreen();
    if (!img) {
        console.error("截图失败");
        return false;
    }

    var results = ocr.detect(img);
    img.recycle();

    if (!results || results.length === 0) {
        console.log("未识别到文字");
        return false;
    }

    // 在OCR结果中查找关键字
    for (var r = 0; r < results.length; r++) {
        var result = results[r];
        var resultText = result.text || result.label || "";

        for (var t = 0; t < keywords.length; t++) {
            var keyword = keywords[t];
            if (resultText.indexOf(keyword) !== -1) {
                console.log("✓ 检测到关键字 \"" + keyword + "\" 在: \"" + resultText + "\"");
                CONFIG.detectedKeyword = keyword;  // 保存检测到的关键字
                return true;
            }
        }
    }

    console.log("✗ 未检测到关键字");
    CONFIG.detectedKeyword = '';
    return false;
}

/**
 * 向上滑动屏幕（切换到下一个视频）
 */
function swipeUp() {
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
 * 选择合适的评论内容
 */
function selectCommentContent(keyword) {
    // 根据关键字选择合适的评论库
    if (keyword.indexOf('传奇') !== -1 || keyword.indexOf('游戏') !== -1 || keyword.indexOf('王者') !== -1 || keyword.indexOf('诛仙') !== -1) {
        return CONFIG.commentContentForGame[Math.floor(Math.random() * CONFIG.commentContentForGame.length)];
    } else if (keyword.indexOf('车') !== -1 || keyword.indexOf('比亚迪') !== -1 || keyword.indexOf('奥迪') !== -1 || keyword.indexOf('奇瑞') !== -1 || keyword.indexOf('长安') !== -1 || keyword.indexOf('一汽') !== -1 || keyword.indexOf('大众') !== -1 || keyword.indexOf('红旗') !== -1) {
        return CONFIG.commentContentForCar[Math.floor(Math.random() * CONFIG.commentContentForCar.length)];
    } else if (keyword.indexOf('牙') !== -1 || keyword.indexOf('口腔') !== -1) {
        return CONFIG.commentContentForDental[Math.floor(Math.random() * CONFIG.commentContentForDental.length)];
    } else if (keyword.indexOf('养生') !== -1 || keyword.indexOf('调理') !== -1 || keyword.indexOf('肝') !== -1 || keyword.indexOf('肾') !== -1 || keyword.indexOf('耳') !== -1 || keyword.indexOf('脚') !== -1) {
        return CONFIG.commentContentForMedical[Math.floor(Math.random() * CONFIG.commentContentForMedical.length)];
    } else {
        return CONFIG.commentContentForGeneral[Math.floor(Math.random() * CONFIG.commentContentForGeneral.length)];
    }
}

/**
 * 输入评论内容
 */
KuaishouWidget.prototype.inputCommentContent = function() {
    sleep(1000);

    // 点击评论输入框
    console.log("→ 点击评论输入框");
    var commentClicked = false;

    // 尝试多种方式点击评论框
    if (click("发条有爱评论~")) {
        console.log("✓ 找到评论输入框");
        commentClicked = true;
    } else if (click("留下你的友善评论吧")) {
        console.log("✓ 找到评论输入框");
        commentClicked = true;
    } else if (click("善语结善缘")) {
        console.log("✓ 找到评论输入框");
        commentClicked = true;
    }

    if (!commentClicked) {
        console.log("✗ 未找到评论输入框");
        return false;
    }

    sleep(1000);

    // 选择评论内容
    var commentContent = selectCommentContent(CONFIG.detectedKeyword);
    console.log("输入评论内容: " + commentContent);
    this.inputText(commentContent);

    // 点击发送
    console.log("→ 点击发送按钮");
    var sendBtn = id('finish_button').clickable(true).findOne(1000);
    if (sendBtn) {
        console.log("✓ 找到发送按钮，点击");
        sendBtn.click();
        sleep(1000);
        this.pressBack();  // 关闭评论框
        return true;
    } else {
        console.log("✗ 未找到发送按钮，尝试直接点击发送");
        click("发送");
        sleep(1000);
        this.pressBack();  // 关闭评论框
        return true;
    }
};

/**
 * 点击评论按钮并输入评论
 */
KuaishouWidget.prototype.clickComment = function() {
    try {
        console.log("→ 执行评论操作");

        // 先尝试点击评论按钮
        var commentBtns = id('comment_icon').find(1000);
        if (commentBtns.length > 0) {
            console.log("✓ 通过id找到评论按钮");
            for (let i = 0; i < commentBtns.length; i++) {
                clickByUiObject(commentBtns[i]);
                sleep(200);
            }
            sleep(1000);
            // 输入评论内容
            return this.inputCommentContent();
        }

        console.log("未直接找到评论按钮，尝试通过头像相对位置点击");
        // 备用方案：通过用户头像相对位置点击
        if (this.clickByAvatarOffset('Comment')) {
            console.log("✓ 通过头像偏移点击评论按钮");
            sleep(1000);
            // 输入评论内容
            return this.inputCommentContent();
        }

        console.log("✗ 无法找到评论按钮");
        return false;
    } catch (error) {
        console.error("评论操作失败:", error.message);
        return false;
    }
};

/**
 * 根据用户头像相对位置点击点赞/收藏按钮
 */
KuaishouWidget.prototype.clickByAvatarOffset = function(type) {
    try {
        // 查找用户头像
        var userAvatar = id("user_avatar").className("android.widget.ImageView").find(1000);
        var realAvatarCenter = null;
        if (userAvatar.length > 0) {
            for (let i = 0; i < userAvatar.length; i++) {
                Center = userAvatar[i].center();
                if(Center.x > 0 && Center.x < device.width && Center.y >0 && Center.y < device.height){
                    realAvatarCenter = Center;
                    break;
                }
            }
        }

        if (!realAvatarCenter) {
            console.log("✗ 未找到用户头像");
            return false;
        }

        var avatarX = realAvatarCenter.x;
        var avatarY = realAvatarCenter.y;
        console.log("用户头像中心: (" + avatarX + ", " + avatarY + ")");

        // 根据已知的相对偏移量计算目标位置
        // 点赞按钮偏移: (+9, +227)
        // 收藏按钮偏移: (+7, +706)
        // 评论按钮偏移: (+3, +462)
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
        } else {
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
            console.log("点赞成功");
            return true;
        }

        console.log("未直接找到点赞按钮，尝试通过头像相对位置点击");
        // 备用方案：通过用户头像相对位置点击
        return this.clickByAvatarOffset('like');

    } catch (error) {
        console.error("点赞失败:", error.message);
        return false;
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
            console.log("收藏成功");
            return true;
        }

        console.log("未直接找到收藏按钮，尝试通过头像相对位置点击");
        // 备用方案：通过用户头像相对位置点击
        return this.clickByAvatarOffset('collect');

    } catch (error) {
        console.error("收藏失败:", error.message);
        return false;
    }
};

// ==================== 业务逻辑 ====================
/**
 * 观看当前视频并互动
 */
function watchAndInteract(widget) {
    try {
        // 第一步：检测是否包含关键字
        console.log("→ 检测视频内容...");
        sleep(1000);  // 等待视频加载

        var hasKeyword = detectKeywordsInVideo(CONFIG.keywords);

        if (!hasKeyword) {
            console.log("✗ 不包含关键字，跳过此视频");
            return false;
        }

        // 第二步：包含关键字，观看指定时长
        var watchTime = randomDelay(CONFIG.minWatchTime, CONFIG.maxWatchTime);
        console.log("✓ 包含关键字，观看 " + watchTime + " 秒");
        sleep(watchTime * 1000);

        // 第三步：随机点赞
        if (shouldPerformAction(CONFIG.likeProbability)) {
            console.log("→ 执行点赞");
            widget.clickLike();
            sleep(500);
        } else {
            console.log("→ 跳过点赞");
        }

        // 第四步：随机收藏
        if (shouldPerformAction(CONFIG.favoriteProbability)) {
            console.log("→ 执行收藏");
            widget.clickCollect();
            sleep(500);
        } else {
            console.log("→ 跳过收藏");
        }

        // 第五步：随机评论
        if (shouldPerformAction(CONFIG.commentProbability)) {
            console.log("→ 执行评论");
            widget.clickComment();
            sleep(1000);
        } else {
            console.log("→ 跳过评论");
        }

        sleep(randomDelay(2500, 4000));  // 互动后等待一会儿
        return true;

    } catch (error) {
        console.error("观看互动失败:", error.message);
        return false;
    }
}

/**
 * 开始刷发现页（浏览推荐视频流）
 */
function startBrowsingDiscover() {
    var widget = new KuaishouWidget();
    var startTime = Date.now();
    var videoCount = 0;
    var interactedCount = 0;

    console.log("开始刷发现页，持续运行 " + (CONFIG.runDuration / 60000) + " 分钟");

    while (Date.now() - startTime < CONFIG.runDuration) {
        videoCount++;
        console.log("\n========== 第 " + videoCount + " 个视频 ==========");

        // 观看并互动
        var interacted = watchAndInteract(widget);
        if (interacted) {
            interactedCount++;
        }

        // 滑动到下一个视频
        console.log("→ 滑动到下一个视频");
        swipeUp();
        sleep(randomDelay(1000, 2000));  // 等待下一个视频加载

        // 检查剩余时间
        var remainingTime = CONFIG.runDuration - (Date.now() - startTime);
        console.log("剩余时间: " + Math.floor(remainingTime / 1000) + " 秒");

        if (remainingTime < 60000) {
            console.log("剩余时间不足1分钟，准备结束");
            break;
        }
    }

    console.log("\n========== 统计信息 ==========");
    console.log("总共浏览: " + videoCount + " 个视频");
    console.log("互动数量: " + interactedCount + " 个视频");
    console.log("跳过数量: " + (videoCount - interactedCount) + " 个视频");
}

/**
 * 主函数
 */
function main() {
    console.log("=== 快手刷发现页开始 ===");
    console.show();

    // 检查权限
    if (!checkPermissions()) {
        showFloatyTip("请先开启无障碍权限！", 3000);
        return;
    }

    showFloatyTip("正在执行...", 3000);
    sleep(3000);

    // 开始刷发现页
    startBrowsingDiscover();

    console.log("=== 快手刷发现页完成 ===");
    showFloatyTip("刷发现页完成！", 3000);
}

// 执行主函数
main();

// widige = new KuaishouWidget();
// widige.clickLike();