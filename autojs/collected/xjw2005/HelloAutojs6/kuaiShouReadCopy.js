/**
 * 快手刷视频功能
 * 搜索关键词 → 点击视频 → 观看 → 点赞/收藏 → 退出 → 继续
 */

// ==================== 配置参数 ====================
var CONFIG = {
    keywords: [
        '口腔植牙贵不贵？',
        '种牙多少钱呀？',
        '做根管治疗要多少钱？',
        '牙疼敏感用什么牙膏好',
        '什么牙膏好',
        '爆火的传奇手游推荐',
        '微氪传奇手游推荐',
        '原始传奇',
        '复古传奇',
        '传奇私服',
        '传奇2025年推荐'
    ],
    commentContentForTeethAdvertisement: ['种牙多少钱呀？', '之前做了根管治疗，一颗牙花了几百', '最近牙齿都被蛀了', '牙疼怎么缓解？'],  // 评论内容  // 搜索关键词库
    commentContentForGameAdvertisement: ['玩传奇手游已经78年了', '传奇真的很好玩', '以前公会好多人一起玩传奇', '真怀念以前的传奇旧服开boss', '传奇游戏能恢复当年的辉煌嘛'],  // 评论内容  // 搜索关键词库
    runDuration: 20 * 60 * 1000,  // 运行时长：20分钟
    minWatchTime: 15 * 1000,  // 最少观看15秒
    maxWatchTime: 45 * 1000,  // 最多观看45秒
    likeProbability: 0.4,  // 点赞概率（40%）
    favoriteProbability: 0.2,  // 收藏概率（20%）
    commentProbability: 0.2,  // 评论概率（20%）
    interactionDelay: 3000,  // 观看多久后进行互动（3秒）
    searchContent: '传奇',  // 搜索内容
};

// ==================== UI控件类 ====================
/**
 * 快手UI控件类
 * 负责查找和点击各种UI控件
 */
function KuaishouWidget() {
    // 构造函数
}


function showFloatyTip(text, duration) {
    var w = floaty.rawWindow(
        <frame gravity="center">
            <text id="text" color="green" textSize="20sp">{text}</text>
        </frame>
    );

    w.setPosition(device.width/4, device.height/1.2);

    setTimeout(()=>{
        w.close();
    }, duration || 2000);
}



KuaishouWidget.prototype.isInVideoView = function() {
    var likeBtn = id('like_icon').findOne(1000);
    var collectBtn = id('collect_icon').findOne(1000);
    // if (likeBtn) {
    //     console.log("点赞按钮: " + likeBtn);
    // }
    // if (collectBtn) {
    //     console.log("收藏按钮: " + collectBtn);
    // }

    if (likeBtn || collectBtn) {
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
    
    // 2. 模拟 Ctrl+V 粘贴
    // 方式A: 使用 KeyCode
    KeyEvent = android.view.KeyEvent;
    shell("input keyevent " + KeyEvent.KEYCODE_PASTE, true);
    
    // 如果上面不行，试试方式B: 长按后点击粘贴
    // longClick(输入框x, 输入框y);
    // sleep(500);
    // click("粘贴");
}


//OCR识别
function clickByOCR(targetText, options) {
    options = options || {};
    var maxAttempts = options.maxAttempts || 2;
    var waitTime = options.waitTime || 4000;
    
    console.log("开始OCR识别: [" + targetText.join(', ') + "]");
    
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
                var centerX = bounds.centerX();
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
 * 点击搜索框
 */
KuaishouWidget.prototype.clickSearchBox = function() {
    try {
        // 方式1: 通过 id=search_result_text 查找
        var searchBox = id("search_result_text").findOne(1000);
        if (searchBox) {
            searchBox.click();
            console.log("✓ 通过 id=search_result_text 找到搜索框");
            return true;
        }
        
        // 方式2: 通过 id=editor 查找
        searchBox = id("editor").findOne(1000);
        if (searchBox) {
            searchBox.click();
            console.log("✓ 通过 id=editor 找到搜索框");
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
            console.log("通过text找到按钮");
            searchBtn.click();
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
            videoTab.click();
            sleep(1000);
            return true;
        }
        // 如果没有找到，通过OCR识别
        videoTab = clickByOCR(['视频'], { maxAttempts: 2, waitTime: 2000 });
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
 * 点击点赞按钮
 * TODO: 需要根据实际界面实现
 */
KuaishouWidget.prototype.clickLike = function() {
    try {
        // 预留给你自己实现
        // 快手点赞按钮通常在右下方
        // 示例实现：
        // var likeBtn = desc('点赞').findOne(1000);
        // if (likeBtn) {
        //     likeBtn.click();
        //     return true;
        // }
        
        // console.log("点赞功能待实现");
        // 找到点赞按钮，点击
        likeBtns = id('like_icon').find(1000);
        // for (let i = 0; i < likeBtns.length; i++) {
        //     print("点赞按钮: " + likeBtns[i]);
        // }
        if (likeBtns.length > 0) {
            // 把搜索到的全部点一次
            for (let i = 0; i < likeBtns.length; i++) {
                clickByUiObject(likeBtns[i]);
                sleep(200);
            }
            return true;
        }
        return false;
    } catch (error) {
        console.error("点赞失败:", error.message);
        return false;
    }
};

/**
 * 点击收藏按钮
 * TODO: 需要根据实际界面实现
 */
KuaishouWidget.prototype.clickCollect = function() {
    try {
        // 预留给你自己实现
        // 快手收藏按钮通常在点赞按钮下方
        // 示例实现：
        // var favoriteBtn = desc('收藏').findOne(1000);
        // if (favoriteBtn) {
        //     favoriteBtn.click();
        //     return true;
        // }
        
        // console.log("收藏功能待实现");
        // 找到收藏按钮，点击
        collectBtns = id('collect_icon').find(1000);
        if (collectBtns.length > 0) {
            // 把搜索到的全部点一次
            for (let i = 0; i < collectBtns.length; i++) {
                clickByUiObject(collectBtns[i]);
                sleep(200);
            }
            return true;
        }
        return false;
        
    } catch (error) {
        console.error("收藏失败:", error.message);
        return false;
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
        return false;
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

            sleep(1000);
            //先找到焦点，然后输入评论内容
            click("发条有爱评论~")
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

                back();
                return true;
            }
            console.log("✗ 未找到发送按钮 (id='finish_button')");
            return false;
        }
        console.log("✗ 未找到评论按钮 (id='comment_icon')");
        return false;
    } catch (error) {
        console.error("点击评论按钮失败:", error.message);
        return false;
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


function isInVideoView() {
    // 方案2：使用 exists() 快速判断（更快）
    if (id('like_icon').exists() || id('collect_icon').exists()) {
        console.log("在视频观看界面");
        return true;
    }
    console.log("不在视频观看界面");
    return false;
}


/**
 * 观看视频并随机互动
 */
function watchAndInteract(widget) {
    try {
        // 先判断是否进入了视频观看界面
        if (!widget.isInVideoView()) {
            showFloatyTip("未进入视频观看界面，请手动操作重试...", 4000);
            sleep(4000);
            return;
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
        
        // 第五步：随机点击一个视频
        console.log("步骤5: 随机点击一个视频");
        sleep(1500);  // 等待视频列表加载
        if (!widget.clickRandomVideo()) {
            console.log("点击视频失败，返回重试...");
            widget.pressBack();
            sleep(1000);
        }
        
        // 第六步：观看视频并互动
        console.log("步骤6: 观看视频并随机互动");
        sleep(2000)
        watchAndInteract(widget);
        
        // 第七步：退出视频，返回搜索结果
        console.log("步骤7: 退出视频");
        widget.pressBack();
        sleep(1000);
        
        // 第八步：向下滑动，查看更多视频
        console.log("步骤8: 向上滑动浏览");
        widget.swipeUp();
        sleep(randomDelay(1000, 2000));
        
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
// console.log("=== 开始测试评论功能 ===");
// var testWidget = new KuaishouWidget();

// 测试观看视频并互动的方法
// watchAndInteract(testWidget);

// console.log("步骤1: 点击搜索框");

// if (!testWidget.clickSearchBox()) {
//     console.log("未找到搜索框，等待后重试...");
//     sleep(2000);
// }

//第二步：点击清除按钮
// console.log("步骤2: 点击清除按钮");
// if(!testWidget.clickClearBtn()){
//     console.log("点击清除按钮失败，等待后重试...");
// }


// // 第二步：输入搜索关键词
// console.log("步骤2: 输入搜索关键词");
// var keyword = getRandomKeyword();
// console.log("搜索关键词: " + keyword);
// CONFIG.searchContent = keyword;
// testWidget.inputText(keyword);

// // 第三步：点击搜索按钮
// testWidget.clickSearchButton();