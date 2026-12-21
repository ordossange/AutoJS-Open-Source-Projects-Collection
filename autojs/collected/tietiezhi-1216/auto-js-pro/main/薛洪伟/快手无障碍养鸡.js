auto.waitFor();
console.log("无障碍，启动！");
//=-=-=-=-=-=-=-=-=-=-=- 设置脚本最大运行各个项目的参数 -=-=-=-=-=-=-=-=-=-=-=//
/* 脚本运行的时间 */
const MAX_RUN_MINUTES = 30;
/* 刷视频任务的次数 */
const MAIN_RUN_TIME = 5
//=-=-=-=-=-=-=-=-=-=-=-=-=- 获取脚本启动时间 -=-=-=-=-=-=-=-=-=-=-=-=-=-=-=//
const scriptStartTime = new Date().getTime();
/* *****************************  内部方法  ***************************** */

/* 点击屏幕范围内指定 id 的第一个控件 */
function clickbtn(btnid) {
    let btn = id(btnid).find()
    btn = btn.filter(item => item.bounds().centerY() > 0 && item.bounds().centerY() < $device.height)
    log(btn[0].bounds())
    let x = btn[0].bounds().centerX()
    let y = btn[0].bounds().centerY()
    log("点击坐标: " + x + ", " + y)
    click(x, y)
}
/* 判断是否超过运行时间 */
function isTimeout() {
    let now = new Date().getTime();
    return now - scriptStartTime >= MAX_RUN_MINUTES * 60 * 1000;
}

function isKuaisouEnd() {
    return new Date().getTime() - scriptStartTime >= MAIN_RUN_TIME * 60 * 1000;
}
/* 休眠随机时间 */
const randomSleep = (x, y) => {
    let randomTime = random(x * 1000, y * 1000)
    // log("随机休眠 " + randomTime / 1000 + " 秒")
    sleep(randomTime)
}

/* 随机下滑 */
const swipeDown = () => {
    swipe(
        $device.width / 2,
        $device.height * 0.55,
        $device.width / 2,
        $device.height * 0.45,
        random(100, 300)
    );
    randomSleep(0.1, 0.5)
}

/* 双击屏幕 */
const doubleClick = () => {
    let x = $device.width / 2;
    let y = $device.height / 3;
    click(x, y)
    randomSleep(0.07, 0.3)
    click(x, y)
}


/* 清空后台 */
const clearRecent = () => {
    home()
    randomSleep(1, 3)
    recents()
    randomSleep(1, 3)
    if (id('clearAnimView').exists()) {
        id('clearAnimView').findOne().click()
    }
    if (id("action_clean").exists()) {
        id("action_clean").findOne().click()
    }
    randomSleep(3, 5)
}
/* 文字库 */
let messages = [
    "这车真好看",
    "不错不错",
    "我有一台，还不错",
    "这车真的帅爆了，",
    "这车帅爆了",
    "真好",
    "我也喜欢车，有什么推荐的吗？",
    "这是什么车型？我也想入手一辆。",
    "车牌号都藏不住帅气~",
    "这车颜色真特别，太吸睛了!",
    "好车一看就很懂行，羡慕！",
    "感觉开这车回头率百分百~",
    "不愧是豪车范儿，气场直接拉满。",
    "开去绝对拉风，酷毙了",
    "真好看，这车真漂亮",
    "这台车估计不少人羡慕吧？",
    "这车设计不一样,感觉不一般",
    "太喜欢这款了，是限量的吗",
    "我下次也想试驾一下，看起来太棒了",
    "啥牌子的车呀，这车多少钱",
    "这车是电车还是油车啊",
    "排量多大",
    "这车内饰挺豪华的呀",
]
/* 评论区 */
function inComment() {
    if (currentPackage() === "com.smile.gifmaker"
        && id("tab_text").exists()
        && id("comment_reply").exists()
        && id("comment_created_time_and_loc").exists()
        && id("tabs_panel_title_layout_stub_wrapper").exists()
        && id("comment_click_overlay").exists()
        && id("tabs_panel_full").exists()
        && id("tabs_panel_close").exists()
        && id("emotion_button").exists()
        && id("picture_button").exists()
        && id("at_button").exists()
    ) {
        log("检测【1.1】当前界面是评论的界面")
        let setextComment = id("text_holder_container_layout").findOne()
        setextComment.click()
        randomSleep(3, 5)
        let commentInput = id("editor").findOne()
        let randomIndex = Math.floor(Math.random() * messages.length);
        let message = messages[randomIndex];
        commentInput.setText(message)
        randomSleep(3, 5)
        id("finish_button").findOne().click()
        log("输出消息：" + message)
        randomSleep(2, 4)
        back()
        randomSleep(2, 4)
    }
}

/* 分享区 */
function onSharing() {
    if (currentPackage() === "com.smile.gifmaker"
        && id("forward_panel_item_cancel").exists()
        && text("一键分享至").exists()
        && id("fl_image_container").exists()
        && id("share_to_layout").exists()
        && id("group_title").exists()
        && text("推荐一下").exists()
        && text("保存到相册").exists()
        && text("复制链接").exists()
        && text("作品举报").exists()) {
        log("检测【1.2】当前界面是分享视频的界面")
        let SHARE_BTN = text("复制链接").findOne().parent()
        SHARE_BTN.click()
        randomSleep(1, 3)
        back()
        randomSleep(2, 4)
    }
}

/************************************= 主程序 =***********************************/
const kuaisou = () => {
    while (!isKuaisouEnd()) {
        if (isKuaisouEnd()) {
            log("运行时间超过 " + MAIN_RUN_TIME + " 分钟，自动退出脚本！");
            break;
        }
        /* 此为当前的包名，如果没有安装快手，则结束任务 */
        log("当前的应用包名是：" + currentPackage())
        if (!launchPackage("com.smile.gifmaker")) {
            toast("启动失败，快手未安装，退出程序");
            break
        }

        /* 此为界面不是快手时，清除后台，打开快手 */
        if (currentPackage() !== "com.smile.gifmaker") {
            log("检测【0】 - 当前不在快手中，清空后台，并打开快手")
            clearRecent()
            app.launchApp("快手")
            randomSleep(3, 5)
            continue
        }

        /* 此为第一次打开快手的界面 */
        if (currentPackage() === "com.smile.gifmaker" && text("同意并继续").exists() && text("同意并继续").exists() && id("positive").exists()) {
            log("检测【0.1】 - 该手机第一次打开快手")
            text("同意并继续").findOne().click()
            randomSleep(3, 5)
            continue
        }

        /* 此为未登录的快手主页 */
        if (currentPackage() === "com.smile.gifmaker"
            && id("text1").exists()
            && text("首页").exists()
            && text("精选").exists()
            && text("消息").exists()
            && text("我").exists()
            && id("featured_left_guest_login").exists()) {
            log("检测【0.2】 - 当前界面为用户未登录的快手主页面")
            id("featured_left_guest_login").findOne().click()
            log("点击了未登录的用户头像")
            randomSleep(3, 5)
            continue
        }

        /* 此为快手的登录界面 */
        if (currentPackage() === "com.smile.gifmaker"
            && text("微信登录").exists()
        ) {
            log("检测【0.3】 - 当前界面为登录的快手页面")
            id("protocol_checkbox").findOne().click()
            randomSleep(1, 3)
            let wechatLogin = text("微信登录").findOne().bounds()
            let x = wechatLogin.centerX()
            let y = wechatLogin.centerY()
            click(x, y)
            randomSleep(3, 5)
        }

        /* 当前为微信的登录界面 */
        if (currentPackage() === "com.tencent.mm"
            && id("hzy")
            && id("ioo")
            && id("iot")) {
            log("检测【0.4】 - 当前界面是微信的登录界面")
            id("ioo").findOne().click()
            randomSleep(3, 5)
        }

        /* 一键绑定手机号 */
        if (currentPackage() === "com.smile.gifmaker"
            && id("one_key_bind_phone_btn").exists()
            && id("one_key_bind_protocol_checkbox").exists()) {
            log("检测【0.5】 - 出现一键绑定手机号的界面")
            id("one_key_bind_protocol_checkbox").findOne().click()
            randomSleep(2, 4)
            id("one_key_bind_phone_btn").findOne().click()
            randomSleep(3, 5)
        }

        /* 绑定手机号，如果账号未绑定手机号则退出 */
        if (currentPackage() === "com.smile.gifmaker"
            && id("phone_edit").exists()
            && text("绑定手机号").exists()) {
            log("检测【0.6】 - 该微信未绑定快手的微信绑定手机号,不能执行快手自动化养鸡，退出脚本")
            break
        }

        /* 跳出明日签到界面 */
        if (text("明日签到可领").exists()) {
            log("检测0.8 - 签到界面")
            back()
            randomSleep(2, 4)
            back()
            randomSleep(3, 5)
        }

        /* 养鸡流程 */
        /***************  进入快手第一页面应该是精选界面  ****************/
        /* 浏览视频中的直播间 */
        if (currentPackage() === "com.smile.gifmaker"
            && id("live_simple_play_enter_guide_breathe_inner_background_view").exists()
            && id("live_cover_icon_text").exists()
            && id("live_preview_bottom_caption").exists()
        ) {
            log("检测【1.3】 - 当前界面是直播视频的界面，无法点击评论，下滑")
            swipeDown()
            log("下滑成功重新判断页面位置")
            randomSleep(3, 5)
        }

        /* 普通短视频页面出现新人福利 */
        if (currentPackage() === "com.smile.gifmaker"
            && text("立即领取").exists()
            && id("default_btn_shoot_container").exists()) {
            log("检测【1.4】 - 普通短视频页面出现新人福利")
            back()
            randomSleep(3, 5)
        }

        /* 精选界面的普通短视频 */
        if (currentPackage() === "com.smile.gifmaker"
            && text("首页").exists()
            && text("精选").exists()
            && text("消息").exists()
            && text("我").exists()
        ) {
            log("检测【1】 - 当前是快手的精选普通视频界面")
            let LIKE_BTN_BOUNDS = "like_button"
            let COMMENT_BTN_BOUNDS = "comment_button"
            let COLLECT_BTN_BOUNDS = "collect_button"
            let FORWARD_BTN_BOUNDS = "forward_button"
            let randomPorb = Math.random()
            let fixedProb = parseFloat(randomPorb.toFixed(3));
            log("随机数是：" + fixedProb)
            if (fixedProb < 0.3 && fixedProb > 0.1) {
                log("检测【2】 - 点赞")
                randomSleep(10, 15)
                clickbtn(LIKE_BTN_BOUNDS)
                randomSleep(1, 3)
                swipeDown()
                log("下滑成功重新判断页面位置")
            }
            else if (fixedProb < 0.1 && textContains("车").exists()) {
                log("检测【2.1】 - 评论点击赞")
                randomSleep(10, 15)
                clickbtn(LIKE_BTN_BOUNDS)
                randomSleep(3, 5)
                clickbtn(COMMENT_BTN_BOUNDS)
                randomSleep(1, 3)
                inComment()
                randomSleep(2, 3)
                swipeDown()
                log("下滑成功重新判断页面位置")
                randomSleep(2, 4)
            }
            else if (fixedProb < 0.95 && fixedProb > 0.9 && textContains("车").exists()) {
                log("检测【2.2】 - 点赞、收藏、评论")
                randomSleep(10, 15)
                clickbtn(LIKE_BTN_BOUNDS)
                randomSleep(2, 3)
                clickbtn(COLLECT_BTN_BOUNDS)
                randomSleep(4, 6)
                clickbtn(COMMENT_BTN_BOUNDS)
                randomSleep(1, 3)
                inComment()
                randomSleep(2, 3)
                swipeDown()
                log("下滑成功重新判断页面位置")
                randomSleep(2, 4)
            }
            else if (fixedProb > 0.95 && textContains("车").exists()) {
                log("检测【2.3】 - 点赞收藏推荐评论")
                randomSleep(10, 15)
                clickbtn(LIKE_BTN_BOUNDS)
                randomSleep(2, 3)
                clickbtn(COLLECT_BTN_BOUNDS)
                randomSleep(2, 3)
                clickbtn(FORWARD_BTN_BOUNDS)
                randomSleep(2, 3)
                onSharing()
                clickbtn(COMMENT_BTN_BOUNDS)
                randomSleep(2, 3)
                inComment()
                randomSleep(2, 3)
                swipeDown()
                log("下滑成功重新判断页面位置")
                randomSleep(2, 4)
            }
            else {
                log("看完视频后下滑")
                randomSleep(10, 20)
                swipeDown()
                log("下滑成功重新判断页面位置")
                continue
            }
            randomSleep(2, 4)
            continue
        }
        log("等待界面刷新")
        randomSleep(5, 10)
    }
    log("开始执行看直播任务")
    while (!isTimeout()) {
        if (isTimeout()) {
            log("运行时间超过 " + MAX_RUN_MINUTES + " 分钟，自动退出脚本！");
            exit();
        }
        /* 此为执行 */
        /* 11.0 检测当前界面是否是主界面 */
        if (id("nasa_featured_default_search_view").exists()
            && id("follow_avatar_view").exists()
            && currentPackage() === "com.smile.gifmaker"
            && text("首页").exists()
            && text("精选").exists()
            && text("消息").exists()
            && text("我").exists()
            && id("comment_icon").exists()
            && id("like_icon").exists()
            && id("collect_icon").exists()
            && id("forward_icon").exists()
            && id("comment_button").exists()
            && id("featured_left_hamburger").exists()
        ) {
            log("检测【11.0】到主页面，点击搜索")
            id("nasa_featured_default_search_view").findOne().click()
            randomSleep(3, 5)
            continue
        }

        // 11.1 检测当前界面是否是搜索界面
        if (currentPackage() === "com.smile.gifmaker"
            && id("right_tv").exists()
            && id("search_layout").exists()
            && id("qr_code_btn").exists()
        ) {
            log("检测【11.1】 - 在搜索页面，开始搜索30万以下的汽车")
            id("editor").findOne().setText("30万以下的汽车")
            randomSleep(3, 5)
            id("right_tv").findOne().click()
            randomSleep(3, 5)
            continue
        }

        // 11.2 检测当前界面是否是浏览界面
        if (currentPackage() === "com.smile.gifmaker"
            && id("right_btn_layout").exists()
            && id("tab_filter_image").exists()
            && id("search_result_text").exists()
            && id("tabs").exists()
        ) {
            log("检测【11.2】 - 当前在浏览界面，点击直播")
            let tabs = id("tabs").findOne();
            let tabsChild = tabs.child(0)
            let tabsChildCount = tabsChild.childCount()
            log(tabsChildCount)
            for (let i = 0; i < tabsChildCount; i++) {
                let tabsChildBounds = tabsChild.child(i)
                tabsChildBounds.click()
                randomSleep(2, 3)
                log("点击直播")
                if (text("热度优先").exists()) {
                    log("检测到直播界面中")
                    break
                }
            }
            log("检测【11.2.1】当前界面是直播列表")
            randomSleep(5, 10)
            clickbtn("container")
            continue
        }

        // 11.3 检测当前界面是否是直播界面
        if (currentPackage() === "com.smile.gifmaker"
            && id("live_audio_audience_avatar_animator_layout_view").exists()
            && id("live_bottom_bar_single_icon_container").exists()
            && id("live_enter_room_noble_mount_image").exists()
            && id("live_comment_text_view").exists()
        ) {
            log("检测【11.3】当前界面是直播界面")
            let timesd = Math.floor(Math.random() * (50 - 10 + 1)) + 10
            for (let i = 0; i < timesd; i++) {
                log("共双击" + timesd + "次")
                doubleClick()
                randomSleep(0.1, 0.3)
            }
            let times = Math.floor(Math.random() * (7 - 3 + 1)) + 3
            for (let i = 0; i < times; i++) {
                log("共发送" + times + "条评论")
                id("live_comment_text_view").findOne().click()
                randomSleep(3, 5)
                let commentInput = id("editor").findOne()
                let randomIndex = Math.floor(Math.random() * messages.length);
                let message = messages[randomIndex];
                commentInput.setText(message)
                randomSleep(3, 5)
                doubleClick()
                randomSleep(1, 2)
                id("finish_button").findOne().click()
                log("输出消息：" + message)
                console.log("第 " + (i + 1) + " 次发送评论成功");
                randomSleep(40, 60)
            }
            /此为输出消息任务完成后的操作/
            log("输出消息任务完成，等待时间一分钟到二分钟到下一个直播间")
            randomSleep(60, 120)
            swipeDown()
            log("下滑成功重新判断页面位置")
            continue
        }
        log("等待界面刷新")
        swipeDown()
        randomSleep(5, 10)
    }
}

kuaisou()