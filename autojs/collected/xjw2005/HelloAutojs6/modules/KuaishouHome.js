/**
 * 快手首页浏览视频功能
 * 在首页滑动浏览 → 检测视频类型标签 → 观看互动 → 评论 → 继续滑动
 */

// ==================== 配置参数 ====================
var CONFIG_HOME = {
    // 视频类型标签关键词
    tagKeywords: {
        'legend': ['传奇', '私服', '复古', '原版'], // 传奇类
        'furniture': ['家具', '沙发', '床', '桌椅', '红木'], // 家具类
        'game': ['游戏', '手游', '网游', '逆水寒'], // 游戏类
        'dental': ['牙', '牙膏', '种植', '口腔', '牙齿'], // 牙齿类
        'car': ['车', '汽车', 'SUV', '轿车', '大众', '丰田'], // 汽车类
        'beauty': ['美白', '护肤', '面膜', '化妆品'], // 美妆类
    },

    // 分类评论内容
    commentContent: {
        'legend': [
            '传奇手游终于找到好服了！',
            '这画质可以啊，怀念当年',
            '一起打BOSS啊，加个好友',
            '装备爆率怎么样？',
            '复古传奇YYDS！'
        ],
        'furniture': [
            '这个家具风格很喜欢',
            '质量看起来不错，价格呢？',
            '家里正好缺这样的沙发',
            '性价比很高啊',
            '装修可以考虑这个'
        ],
        'game': [
            '游戏画质不错',
            '这是什么手游？好玩吗？',
            '求游戏名字',
            '主播操作很溜',
            '画面效果很好'
        ],
        'dental': [
            '牙膏推荐得好，正需要',
            '牙疼确实很难受',
            '种牙费用高不高啊？',
            '这个牙膏效果怎么样？',
            '口腔健康很重要'
        ],
        'car': [
            '这款车性价比不错',
            '油耗表现如何？',
            '空间确实很大',
            '家用代步够用了',
            '外观设计很喜欢'
        ],
        'beauty': [
            '美白效果明显吗？',
            '这个产品好用到爆',
            '求链接，想买来试试',
            '皮肤状态看起来很好',
            '推荐了，谢谢分享'
        ]
    },

    runDuration: 25 * 60 * 1000,  // 运行时长：25分钟
    minWatchTime: 10 * 1000,  // 最少观看10秒
    maxWatchTime: 30 * 1000,  // 最多观看30秒
    likeProbability: 0.25,    // 点赞概率（25%）
    commentProbability: 0.3,   // 评论概率（30%）
    followProbability: 0.2,    // 关注概率（20%）

    // 检测间隔（毫秒）
    detectionInterval: 2000,  // 每2秒检测一次标签
    maxDetectTime: 3000,      // 最多检测3秒标签

    // 滑动间隔（毫秒）
    swipeIntervalMin: 3000,    // 最小滑动间隔3秒
    swipeIntervalMax: 6000,   // 最大滑动间隔6秒
};

// ==================== UI控件类 ====================
/**
 * 快手首页UI控件类
 * 负责首页浏览相关操作
 */
function KuaishouHomeWidget() {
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
            <text id="text" color="purple" textSize="20sp">{text}</text>
        </frame>
    );

    floatyTipWindow.setPosition(device.width/4, device.height/1.2);

    setTimeout(function() {
        if (floatyTipWindow) {
            try {
                floatyTipWindow.close();
            } catch (e) {}
            floatyTipWindow = null;
        }
    }, duration || 2000);
}

/**
 * 检查是否在视频观看界面
 */
KuaishouHomeWidget.prototype.isInVideoView = function() {
    var likeBtn = id('like_icon').findOne(1000);
    var collectBtn = id('collect_icon').findOne(1000);
    var commentBtn = id('comment_icon').findOne(1000);

    if (likeBtn || collectBtn || commentBtn) {
        console.log("在视频观看界面");
        return true;
    } else {
        console.log("不在视频观看界面");
        return false;
    }
}

/**
 * 检测当前视频的标签类型
 * @returns {Object} 返回检测到的标签类型和相关信息
 */
KuaishouHomeWidget.prototype.detectVideoTags = function() {
    try {
        console.log("开始检测视频标签...");

        var detectedTags = [];
        var detectionStartTime = Date.now();

        // 最多检测3秒
        while (Date.now() - detectionStartTime < CONFIG_HOME.maxDetectTime) {
            // 检测所有标签类型
            for (var tagType in CONFIG_HOME.tagKeywords) {
                var keywords = CONFIG_HOME.tagKeywords[tagType];

                for (var i = 0; i < keywords.length; i++) {
                    var keyword = keywords[i];

                    // 使用text()方法查找关键词
                    if (text(keyword).exists()) {
                        if (detectedTags.indexOf(tagType) === -1) {
                            detectedTags.push(tagType);
                            console.log("检测到标签类型: " + tagType + " (关键词: " + keyword + ")");
                        }
                        break;
                    }
                }
            }

            // 如果检测到标签，立即返回
            if (detectedTags.length > 0) {
                return {
                    success: true,
                    tags: detectedTags,
                    primaryTag: detectedTags[0], // 取第一个作为主要标签
                    detectionTime: Date.now() - detectionStartTime
                };
            }

            // 等待下次检测
            sleep(CONFIG_HOME.detectionInterval);
        }

        console.log("未检测到任何特定标签，下一个视频");
        return {
            success: false,
            tags: null, // 下一个视频
            primaryTag: null,
            detectionTime: CONFIG_HOME.maxDetectTime
        };

    } catch (error) {
        console.error("标签检测失败:", error.message);
        return {
            success: false,
            tags: null,
            primaryTag: null,
            error: error.message
        };
    }
}

/**
 * 向上滑动到下一个视频
 */
KuaishouHomeWidget.prototype.swipeToNextVideo = function() {
    try {
        console.log("滑动到下一个视频");

        var duration = 300;
        var x = device.width / 2;
        var y_start = device.height * 0.75;  // 从下方75%位置开始
        var y_end = device.height * 0.25;     // 滑动到上方25%位置

        return swipe(x, y_start, x, y_end, duration);
    } catch (error) {
        console.error("滑动失败:", error.message);
        return false;
    }
}

/**
 * 点击点赞按钮
 */
KuaishouHomeWidget.prototype.clickLike = function() {
    try {
        console.log("尝试点赞...");

        // 查找点赞按钮
        var likeBtns = id('like_icon').find(1000);
        if (likeBtns.length > 0) {
            // 随机点击一个点赞按钮
            var randomIndex = Math.floor(Math.random() * likeBtns.length);
            var likeBtn = likeBtns[randomIndex];

            clickByUiObject(likeBtn);
            console.log("✓ 点赞成功");
            return true;
        }

        console.log("未找到点赞按钮");
        return false;
    } catch (error) {
        console.error("点赞失败:", error.message);
        return false;
    }
}

/**
 * 点击评论按钮并输入评论
 * @param {string} tagType - 标签类型
 */
KuaishouHomeWidget.prototype.clickComment = function(tagType) {
    try {
        console.log("开始评论操作...");

        // 点击评论按钮
        var commentBtns = id('comment_icon').find(1000);
        if (commentBtns.length > 0) {
            // 点击第一个评论按钮
            clickByUiObject(commentBtns[0]);
            sleep(1500);

            // 找到评论输入框
            var commentInput = text("发条有爱评论~").findOne(2000);
            if (commentInput) {
                clickByUiObject(commentInput);
                sleep(1000);

                // 选择对应类型的评论内容
                var comments = CONFIG_HOME.commentContent[tagType] || CONFIG_HOME.commentContent['life'];
                var commentContent = comments[Math.floor(Math.random() * comments.length)];

                console.log("输入评论内容: " + commentContent);

                // 使用剪贴板粘贴评论
                setClip(commentContent);
                sleep(300);
                paste();

                sleep(1000);

                // 点击发送按钮
                var sendBtn = id('finish_button').clickable(true).findOne(2000);
                if (sendBtn) {
                    sendBtn.click();
                    console.log("✓ 评论发送成功");

                    // 返回视频界面
                    sleep(1000);
                    back();
                    return true;
                } else {
                    console.log("未找到发送按钮");
                }
            } else {
                console.log("未找到评论输入框");
            }
        } else {
            console.log("未找到评论按钮");
        }

        return false;
    } catch (error) {
        console.error("评论失败:", error.message);
        return false;
    }
}

/**
 * 观看当前视频并进行互动
 */
KuaishouHomeWidget.prototype.watchAndInteract = function(tagInfo) {
    try {
        console.log("开始观看视频，标签类型: " + tagInfo.primaryTag);

        // 随机生成观看时长
        var watchTime = randomDelay(CONFIG_HOME.minWatchTime, CONFIG_HOME.maxWatchTime);
        console.log("观看时长: " + Math.floor(watchTime / 1000) + " 秒");

        var currentTime = 0;
        var hasLiked = false;
        var hasCommented = false;
        var hasFollowed = false;

        // 分段观看，在不同时间点进行互动
        while (currentTime < watchTime) {

            // 观看30%后开始互动
            if (currentTime >= watchTime * 0.3) {

                // 随机点赞
                if (!hasLiked && shouldPerformAction(CONFIG_HOME.likeProbability)) {
                    console.log("→ 执行点赞");
                    this.clickLike();
                    hasLiked = true;
                    sleep(randomDelay(800, 1200));
                }

                // 随机评论
                if (!hasCommented && shouldPerformAction(CONFIG_HOME.commentProbability)) {
                    console.log("→ 执行评论");
                    this.clickComment(tagInfo.primaryTag);
                    hasCommented = true;
                    sleep(randomDelay(1000, 1500));
                }

                // 随机关注
                if (!hasFollowed && shouldPerformAction(CONFIG_HOME.followProbability)) {
                    console.log("→ 执行关注");
                    if (text('关注').exists()) {
                        click('关注');
                    }
                    hasFollowed = true;
                    sleep(randomDelay(500, 800));
                }
            }

            // 每次循环前进1秒
            sleep(1000);
            currentTime += 1000;
        }

        console.log("视频观看完成");
        return true;

    } catch (error) {
        console.error("观看互动失败:", error.message);
        return false;
    }
}

/**
 * 私有方法：生成随机整数
 */
KuaishouHomeWidget.prototype._randomInt = function(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
}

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
 * 检查是否在快手首页
 */
KuaishouHomeWidget.prototype.isInHomePage = function() {
    // 检查首页特有的元素
    var homeTab = text('首页').exists();
    var friendTab = text('朋友').exists();
    var discoverTab = text('发现').exists();

    if (homeTab || friendTab || discoverTab) {
        console.log("在快手首页界面");
        return true;
    } else {
        console.log("不在快手首页界面");
        return false;
    }
}

// ==================== 主业务逻辑 ====================
/**
 * 开始首页浏览视频
 */
function startHomeBrowsing() {
    var widget = new KuaishouHomeWidget();
    var startTime = Date.now();
    var videoCount = 0;
    var tagStats = {};

    console.log("开始首页浏览视频，持续运行 " + (CONFIG_HOME.runDuration / 60000) + " 分钟");

    // 检查是否在首页
    if (!widget.isInHomePage()) {
        console.log("请手动切换到快手首页");
        showFloatyTip("请手动切换到快手首页！", 3000);
        sleep(3000);
    }

    while (Date.now() - startTime < CONFIG_HOME.runDuration) {
        videoCount++;
        console.log("\n========== 第 " + videoCount + " 个视频 ==========");

        // 等待视频加载
        sleep(2000);

        // 检测当前视频标签
        console.log("步骤1: 检测视频标签");
        var tagInfo = widget.detectVideoTags();

        // 统计标签类型
        if (!tagStats[tagInfo.primaryTag]) {
            // 如果标签为空，则重新开始，向下滑动切换视频，再重新检测标签。
            widget.swipeToNextVideo();
            sleep(1000);
            tagInfo = widget.detectVideoTags();
            if (!tagInfo.primaryTag) {
                continue;
            }
        }
        tagStats[tagInfo.primaryTag]++;

        console.log("检测到标签: " + tagInfo.primaryTag + ", 耗时: " + Math.floor(tagInfo.detectionTime / 1000) + "s");

        // 观看视频并进行互动
        console.log("步骤2: 观看视频并互动");
        if (widget.isInVideoView()) {
            widget.watchAndInteract(tagInfo);
        } else {
            console.log("未进入视频观看界面，跳过");
        }

        // 滑动到下一个视频
        console.log("步骤3: 滑动到下一个视频");
        widget.swipeToNextVideo();

        // 随机滑动间隔
        var swipeInterval = randomDelay(CONFIG_HOME.swipeIntervalMin, CONFIG_HOME.swipeIntervalMax);
        console.log("等待 " + Math.floor(swipeInterval / 1000) + " 秒后继续");
        sleep(swipeInterval);

        // 检查剩余时间
        var remainingTime = CONFIG_HOME.runDuration - (Date.now() - startTime);
        console.log("剩余时间: " + Math.floor(remainingTime / 1000) + " 秒");

        if (remainingTime < 60000) {
            console.log("剩余时间不足1分钟，准备结束");
            break;
        }
    }

    // 输出统计信息
    console.log("\n========== 浏览统计 ==========");
    console.log("总浏览视频数: " + videoCount);
    console.log("标签类型统计:");
    for (var tag in tagStats) {
        console.log("- " + tag + ": " + tagStats[tag] + " 个");
    }
}

/**
 * 主函数
 */
function main() {
    console.log("=== 快手首页浏览视频开始 ===");

    // 检查权限
    if (!checkPermissions()) {
        showFloatyTip("请先开启无障碍权限！", 3000);
        return;
    }

    showFloatyTip("请确保在快手首页，3秒后开始执行...", 3000);
    sleep(3000);

    // 开始首页浏览
    startHomeBrowsing();

    console.log("=== 快手首页浏览视频完成 ===");
    showFloatyTip("首页浏览完成！", 3000);
}

// 执行主函数
// main();

// 测试
console.log("=== 开始测试标签检测 ===");
// var testWidget = new KuaishouHomeWidget();
// var tagInfo = testWidget.detectVideoTags();
// console.log(tagInfo);
var textView = id("user_name_text_view").className("android.widget.TextView").find(1000);
console.log(textView[1].text());

// if (text("传奇").exists()) {
//     console.log("存在");
// } else {
//     console.log("不存在");
// }

//var textView = id("user_name_text_view").className("android.widget.TextView").find(1000);
// console.log(textView[1].text());
// 这是我测试可用的查找到判断标签依据的方法。现在我的需求是这样的：
// 1、每刷新新一个都是 