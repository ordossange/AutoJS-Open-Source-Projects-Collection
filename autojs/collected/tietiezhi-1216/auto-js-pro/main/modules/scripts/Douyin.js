/* ********************************************** 系统初始 ********************************************** */
var { tzRoot, tzUtil, tzUiSelector, tzPOcr, utils, storage, tzYolo } = require("../dev/tietiezhi");
/* ********************************************** 脚本变量 ********************************************** */
/* ********************************************** 内置变量 ********************************************** */
let startTime = Date.now()
const RUNTIME_KEY = "养号运行记录"
/* ********************************************** 脚本内容 ********************************************** */
/**
 * 抖音自动化脚本主函数
 * @param {Object} param0 配置参数对象
 * @param {number} param0.DYduration 运行时长(分钟)
 * @param {string[]} param0.searchText  搜索关键词列表
 */
const Douyin = ({ DYduration, limitViewTimes, searchText }) => {

    /* ********************************************** 时间配置 ********************************************** */

    tzRoot.clearSpecifiedPackages(["com.ss.android.ugc.aweme"])
    let cache = storages.create("DYruntime_cache")
    // 获取之前保存的运行时间
    let runData = (() => {
        try {
            return JSON.parse(cache.get(RUNTIME_KEY)) || { already: 0 }
        } catch (e) {
            return { already: 0 }
        }
    })()
    let alreadyRun = runData.already || 0
    let remainingMinutes = DYduration - alreadyRun

    if (remainingMinutes <= 0) {
        log("✅ 脚本已完成全部任务时间")
        // 清空记录
        cache.remove(RUNTIME_KEY)
        log("🧹 已清除运行记录")
        exit()
    }


    log("任务总时长:", DYduration, "分钟，已完成:", alreadyRun, "分钟")
    log("本次将继续运行:", remainingMinutes, "分钟")


    /*设置卡屏退出抖音的程序*/
    let stopExit = 0
    /* ********************************************** 主程序 ********************************************** */
    while (!storage.get("reset", false)) {
        tzPOcr.ocr()

        //时间检测
        if (Date.now() - startTime > DYduration * 60 * 1000) {
            utils.log("[检测Douyin]时间到期，退出循环!")
            break
        }

        let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
        let total = alreadyRun + elapsed

        // 保存运行时间
        cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
        log("⏳ 累计运行:", total, "分钟")

        /* 判断是否时间到期退出循环 */
        if (Date.now() - startTime > DYduration * 60 * 1000) {
            utils.log("[检测Douyin]时间到期，退出循环!")
            break
        }

        if (tzPOcr.has(["启动应用", "允许", "拒绝"]).bool()) {
            log("[检测Douyin]检测到打开应用，点击打开！")
            tzPOcr.textEqual("允许").regionInside(0.5, 0.8, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 权限：是否允许抖音获取模糊定位 */
        if (tzRoot.isCurrentActivity("com.android.packageinstaller.permission.ui.GrantPermissionsActivity")) {
            utils.log("[检测Douyin]允许抖音获取模糊定位，点击仅在使用中允许!")
            tzPOcr.textEqual("仅在使用中允许").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 判断是否在抖音，如果不在就打开抖音 app */
        if (tzRoot.currentPackage() !== "com.ss.android.ugc.aweme") {
            utils.log("[检测Douyin]不在抖音应用内，打开抖音 app !")
            $app.launchPackage("com.ss.android.ugc.aweme")
            tzUtil.rSleep(3, 5)
            tzPOcr.textEqual("允许").exists() && tzPOcr.textEqual("允许").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 出现新版本内测邀请 */
        if (tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.hasLike(["立即安装", "以后再说", "新版本内测邀请"]).bool()) {
            utils.log("[检测Douyin]出现新版本内测邀请，点击以后再说!")
            tzPOcr.textEqual("以后再说").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 出现个人信息保护指引 */
        if (tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.hasLike(["个人信息保护指引"]).bool()) {
            utils.log("[检测Douyin]出现个人信息保护指引，点击同意!")
            tzPOcr.textEqual("同意").regionInside(0, 0, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 不感兴趣的商品类或者视频 */
        if (tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.hasLike(["不感兴趣"]).bool()) {
            utils.log("[检测Douyin]出现个人商品或者视频不感兴趣，下滑!")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 当前视频刷到直播 */
        if (tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.hasLike(["点击进入直播间"]).bool()) {
            utils.log("[检测Douyin]直播间，下滑跳过直播间的视频")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        /视频的消息库/
        let limitMessage = [
            "哈哈笑死我了😂",
            "太真实了这段！",
            "有同感！点赞！",
            "这波操作可以的！",
            "谁懂啊！我也这样！",
            "内容很棒，继续加油！",
            "太有才了！佩服佩服～",
            "被你圈粉了～",
            "原来还能这样？学到了",
            "好治愈啊这视频",
            "太秀了吧！必须点赞",
            "画面太美，爱了",
            "实用又有趣！",
            "兄弟我笑裂开了😂",
            "看一遍不够，回放+1",
            "人美心善点赞走一波～",
            "这才是生活的样子",
            "真的被感动到了🥺",
            "一键三连安排上",
            "每天都来看你的视频！",
            "哈哈哈笑出鹅叫声了！",
            "这谁演的，给我出来！",
            "演员请就位，你直接夺冠😂",
            "太离谱了，笑到打鸣🐔",
            "人类高质量沙雕😂",
            "手机差点被我笑掉地上",
            "我家猫都被我笑醒了🐱",
            "这操作，我直接裂开！",
            "笑容逐渐变态🤪",
            "导演我还要看下一集！",
            "建议奥斯卡考虑下你",
            "这个脑洞太可以了哈哈哈",
            "尬笑不如真笑，这次真笑了！",
            "我妈以为我疯了，哈哈哈",
            "早看到这个我就不抑郁了😂",
            "原来搞笑也能这么高级",
            "又学到一个整活新姿势",
            "笑得我鱼尾纹都出来了",
            "这不是笑，是狂笑！",
            "评论区也别太好笑了好吗！",
            "6666666666"
        ]

        //评论区判断
        if (tzPOcr.hasLike(["善语结善缘"]).bool()) {
            utils.log("当前在评论区")
            tzRoot.auto.tap(tzPOcr.textLike("善语结善缘").findOne().center[0], tzPOcr.textLike("善语结善缘").findOne().center[1])
            tzUtil.rSleep(3, 5)
            let message = limitMessage[random(0, limitMessage.length - 1)]
            tzRoot.auto.paste(message)
            utils.log("将要粘贴的评论内容：", message)
            tzUtil.rSleep(1, 2)
            tzPOcr.ocr().textEqual("发送").findOne().click()
            utils.log("成功发送消息" + limitMessage[random(0, limitMessage.length - 1)])
            tzUtil.rSleep(1, 2)
            tzRoot.auto.back()
            tzUtil.rSleep(1, 2)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        //评论区判断
        if (tzPOcr.hasLike(["有爱评论"]).bool()) {
            utils.log("当前在评论区")
            tzRoot.auto.tap(tzPOcr.textLike("有爱评论").findOne().center[0], tzPOcr.textLike("有爱评论").findOne().center[1])
            tzUtil.rSleep(3, 5)
            let message = limitMessage[random(0, limitMessage.length - 1)]
            tzRoot.auto.paste(message)
            utils.log("将要粘贴的评论内容：", message)
            tzUtil.rSleep(1, 2)
            tzPOcr.ocr().textEqual("发送").findOne().click()
            utils.log("成功发送消息" + limitMessage[random(0, limitMessage.length - 1)])
            tzUtil.rSleep(1, 2)
            tzRoot.auto.back()
            tzUtil.rSleep(1, 2)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        //刷视频任务
        if (total < limitViewTimes && tzPOcr.hasLike(["首页", "商城", "消息", "我"]).bool()) {
            utils.log("[检测Douyin]在抖音应用首页，刷视频！")
            let sleepTimes = random(15, 30)
            utils.log('[-]随机观看' + sleepTimes + '秒')
            tzUtil.rSleep(sleepTimes, sleepTimes)
            if (tzPOcr.notLike(["点击进入直播间"]).bool() && tzUtil.probability(0.3)) {
                tzRoot.auto.tap(tzPOcr.textLike("我").regionInside(0.5, 0.9, 1, 1).findOne().center[0], 0.62)
                utils.log('[-]点赞！')
                tzUtil.rSleep(3, 5)
            }
            //概率评论视频
            if (tzPOcr.notLike(["点击进入直播间"]).bool() && tzUtil.probability(0.2)) {
                tzRoot.auto.tap(tzPOcr.textLike("我").regionInside(0.5, 0.9, 1, 1).findOne().center[0], 0.68)
                utils.log('[-]点击评论！')
                tzUtil.rSleep(3, 5)
            }
            if (tzPOcr.hasLike(["说点什么"]).bool()) {
                utils.log("[检测Douyin]发现评论框当前在直播间内，返回")
                tzRoot.auto.back()
                tzUtil.rSleep(1, 2)
            }

            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        //视频任务时误入直播间
        if (total < limitViewTimes && tzPOcr.hasLike(["说点什么"]).bool()) {
            utils.log("[检测Douyin]未到看直播时间进入直播间，退出")
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
        }

        //直播任务
        if (tzPOcr.hasLike(["首页", "商城", "消息", "我"]).bool()) {
            utils.log("[检测Douyin]在抖音首页，并且刷视频任务已经结束，点击搜索进入搜索页面！")
            tzRoot.auto.tap(0.95, 0.05)
            tzUtil.rSleep(3, 5)
            continue
        }

        //搜索
        if (tzPOcr.has(["搜索", "猜你想搜"]).bool()) {
            utils.log("[检测Douyin]进入了搜索页面，长按进行粘贴并且进行搜索！")
            tzUtil.rSleep(1, 2)
            tzRoot.auto.paste(searchText[random(0, searchText.length - 1)])
            tzUtil.rSleep(1, 3)
            tzPOcr.textLike("搜索").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 点击直播中 */
        if (tzPOcr.has(["直播中", "直播", "搜索"]).bool()) {
            utils.log("[检测Douyin]找到直播中按钮点击直播中！")
            tzPOcr.textEqual("直播中").findOne().click()
            tzUtil.rSleep(10, 15)
            continue
        }

        /* 点击直播 */
        if (tzPOcr.has(["直播", "搜索"]).not(["直播中"]).bool()) {
            utils.log("[检测Douyin]找到直播按钮，进行点击！")
            tzPOcr.textEqual("直播").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 寻找直播 */
        if (tzPOcr.has(["综合", "搜索"]).bool()) {
            utils.log("[检测Douyin]开始滑动寻找直播按钮！")
            let y = tzPOcr.textEqual("综合").findOne().center[1]
            tzRoot.auto.swipe(0.7, y, 0.1, y, 500)
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 直播结束内容 */
        if (tzPOcr.has(["直播已结束"]).bool()) {
            utils.log("[检测Douyin]直播已经结束了，下滑下一个直播间！")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        //直播间内
        if (total >= limitViewTimes && tzPOcr.hasLike(["说点什么"]).bool()) {
            utils.log("当前在直播间内")
            let times = 0
            while (!storage.get("reset", false) && Date.now() - startTime < DYduration * 60 * 1000) {
                times++
                tzPOcr.ocr()
                // 计算已运行分钟

                let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
                let total = alreadyRun + elapsed

                // 保存运行时间
                cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
                log("⏳ 累计运行:", total, "分钟")

                //到时间退出脚本
                if (total >= DYduration) {
                    log("✅ 达到目标时间，结束任务")
                    // 清除记录
                    log("🧹 已清除运行记录")
                    break
                }

                //找其他的直播间

                if (tzPOcr.hasLike(["说点什么"]).bool() && times >= 30) {
                    utils.log("[检测Douyin]时间到，新的直播间")
                    tzRoot.auto.swipeLeft()
                    while (true) {
                        tzPOcr.ocr()
                        //点击红包直播
                        if (tzPOcr.hasLike(["红包"]).bool()) {
                            utils.log("点击红包直播中")
                            tzPOcr.textLike("红包").findOne().click()
                            break
                        }
                        //点击卖货直播
                        if (tzPOcr.hasLike(["卖货"]).bool()) {
                            utils.log("点击卖货直播中")
                            tzPOcr.textLike("卖货").findOne().click()
                            break
                        }
                        //滑动屏幕
                        if (tzPOcr.hasLike(["推荐", "关注"]).bool()) {
                            tzRoot.auto.swipeUp()
                            continue
                        }
                    }
                    times = 0
                }

                //直播间跳转
                if (tzPOcr.hasLike(["添加到主屏幕"]).bool()) {
                    utils.log("[检测Douyin]出现添加到主屏幕，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //点击直播中
                if (tzPOcr.hasLike(["直播中"]).bool()) {
                    tzPOcr.ocr().textLike("直播中").findOne().click()
                    tzUtil.rSleep(4, 5)
                    continue
                }

                //直播间结束
                if (tzPOcr.hasLike(["直播已结束"]).bool()) {
                    utils.log("[检测Douyin]直播已结束，下滑寻找直播中的直播间")
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(4, 5)
                    continue
                }

                //直播间跳转返回
                if (tzRoot.currentPackage() !== "com.ss.android.ugc.aweme") {
                    utils.log("[检测Douyin]返回抖音")
                    launchPackage("com.ss.android.ugc.aweme");
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //直播间评论
                if (tzUtil.probability(0.1) && tzPOcr.hasLike(["说点什么"]).bool()) {
                    let liveMessage = [
                        "我都心动了",
                        "真是太厉害了",
                        "不错不错",
                        "不一般啊",
                        "太惊艳了",
                        "爱了爱了",
                        "绝了这个",
                        "太有才了",
                        "我直接跪了",
                        "不服不行",
                        "牛到不行",
                        "这也太强了吧",
                        "被圈粉了",
                        "佩服佩服",
                        "这操作我给满分",
                        "高手在民间",
                        "有内味儿了",
                        "泪目了属于是",
                        "稳中带秀",
                        "神仙操作",
                        "上头了上头了",
                        "太秀了兄弟",
                        "封神了这波",
                        "感觉涨知识了",
                        "原来还能这样？",
                        "学到了学到了",
                        "安排上了",
                        "活该火",
                        "拿捏住了",
                        "笑出声了",
                        "太有生活气息了",
                        "内容过于真实",
                        "说到心坎里了",
                        "人间真实",
                        "写得太妙了",
                        "完了，我爱上了",
                        "别说了我冲了",
                        "建议收藏",
                        "必须点赞",
                        "转发安排了",
                        "打 call 打 call",
                        "这谁顶得住啊",
                        "真的绝绝子",
                        "天才本人",
                        "逻辑清晰我爱了",
                        "这才是干货",
                        "这质量太高了",
                        "主播讲得挺有道理的👍",
                        "直播内容不错，继续加油！",
                        "第一次来，感觉挺专业的",
                        "讲得很清楚，受益匪浅",
                        "谢谢主播的分享，学到了",
                        "内容很实用，点赞支持",
                        "声音很好听，讲解也到位",
                        "直播节奏很舒服，挺喜欢的",
                        "主播辛苦了，持续关注",
                        "真的有被种草到",
                        "直播间氛围不错，留个赞",
                        "每次来都能学点新东西",
                        "主播人很好，讲得也细",
                        "喜欢这种真实的分享",
                        "讲得挺接地气的，好评",
                        "值得一看，推荐一下",
                        "讲得不错，逻辑很清晰",
                        "这种内容太需要了",
                        "互动也很及时，点赞",
                        "主播专业，值得关注",
                        "666666666"
                    ]
                    utils.log("[检测Douyin]概率事件，点击说点什么和主播互动")
                    tzPOcr.textLike("说点什么").findOne().click()
                    tzUtil.rSleep(2, 4)
                    tzRoot.auto.paste(liveMessage[random(0, liveMessage.length - 1)])
                    tzPOcr.ocr().textEqual("发送").findOne().click()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //推出直播间
                if (tzPOcr.hasLike(["退出直播间"]).bool()) {
                    utils.log("[检测Douyin]发现退出直播间，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //人气主力红包
                if (tzPOcr.hasLike(["人气主力红包"]).bool()) {
                    utils.log("[检测Douyin]发现人气主力红包，返回直播间")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //城市意向
                if (tzPOcr.hasLike(["城市意向"]).bool()) {
                    utils.log("[检测Douyin]发现城市意向，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //本次未中奖
                if (tzPOcr.hasLike(["本次未中奖"]).bool()) {
                    tzUtil.log("未中奖")
                    tzRoot.auto.back()
                    tzUtil.rSleep(1, 3)
                    continue
                }

                //在直播间内的判断
                if (tzPOcr.hasLike(["说点什么"]).bool()) {
                    utils.log("[检测Kuaishou]目前在直播间内")
                    tzUtil.rSleep(5, 10)
                    utils.log("观看直播中" + times)
                    continue
                }

                tzUtil.probability(0.5) ? tzRoot.auto.swipeUp() : tzUtil.probability(0.5) ? tzRoot.auto.swipeDown() : tzRoot.auto.back()
                stopExit++
                utils.log("[检测Douyin]卡屏！" + stopExit)


                //卡屏退出
                if (stopExit > 20) {
                    utils.log("[检测Douyin]卡屏次数过多，退出抖音，重启")
                    tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
                    stopExit = 0
                    tzUtil.rSleep(5, 8)
                }

            }
        }
        //到时间退出脚本
        if (total >= DYduration) {
            utils.log("✅ 达到目标时间，结束任务")
            // 清除记录
            cache.remove(RUNTIME_KEY)
            tzRoot.clearSpecifiedPackages(["com.ss.android.ugc.aweme"])
            utils.log("🧹 已清除运行记录")
            break
        }

        //出现立即购买
        if (tzPOcr.has(["立即购买"]).bool()) {
            utils.log("[检测Douyin]发现立即购买，返回")
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
            continue
        }

        tzUtil.probability(0.5) ? tzRoot.auto.swipeUp() : tzUtil.probability(0.5) ? tzRoot.auto.swipeDown() : tzRoot.auto.back()
        stopExit++
        utils.log("[检测Douyin]卡屏！" + stopExit)

        //卡屏退出
        if (stopExit > 20) {
            utils.log("[检测Douyin]卡屏次数过多，退出抖音，重启")
            tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
            stopExit = 0
            tzUtil.rSleep(5, 8)
        }
    }
    tzRoot.clearSpecifiedPackages(["com.ss.android.ugc.aweme"])
}
module.exports = { Douyin }