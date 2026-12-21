/* ********************************************** 系统初始 ********************************************** */
var { tzRoot, tzUtil, tzUiSelector, tzPOcr, utils, storage, tzYolo } = require("../dev/tietiezhi");
/* ********************************************** 内置变量 ********************************************** */
let viewTimes = 0
let startTime = Date.now()
const RUNTIME_KEY = "养号运行记录"
/* ********************************************** 脚本内容 ********************************************** */

const Kuaisou = ({ KSduration, limitViewTimes, searchText }) => {


    //清理包名//
    tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
    tzUtil.rSleep(1, 3)
    //新建本地存储//
    let cache = storages.create("KSruntime_cache")
    //获取之前保存的运行时间//
    let runData = (() => {
        try {
            return JSON.parse(cache.get(RUNTIME_KEY)) || { already: 0 }
        } catch (e) {
            return { already: 0 }
        }
    })()
    let alreadyRun = runData.already || 0
    let remainingMinutes = KSduration - alreadyRun

    if (remainingMinutes <= 0) {
        log("✅ 脚本已完成全部任务时间")
        // 清空记录
        cache.remove(RUNTIME_KEY)
        log("🧹 已清除运行记录")
        exit()
    }

    log("任务总时长:", KSduration, "分钟，已完成:", alreadyRun, "分钟")
    log("本次将继续运行:", remainingMinutes, "分钟")

    /* ********************************************** 主要程序 ********************************************** */
    /*设置卡屏退出快手的程序*/
    let stopExit = 0
    while (!storage.get("reset", false)) {
        tzPOcr.ocr()

        //时间检测
        if (Date.now() - startTime > KSduration * 60 * 1000) {
            utils.log("[检测Kuaishou]时间到期，退出循环!")
            break
        }

        let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
        let total = alreadyRun + elapsed

        // 保存运行时间
        cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
        log("⏳ 累计运行:", total, "分钟")


        //程序启动
        if (tzPOcr.has(["启动应用", "允许", "拒绝"]).bool()) {
            utils.log("[检测Kuaishou]检测到打开应用，点击打开！")
            tzPOcr.textEqual("允许").regionInside(0.5, 0.8, 1, 1).findOne(5000).click()
            tzUtil.rSleep(3, 5)
            continue
        }

        //第一次打开快手
        if (tzPOcr.has(["同意并继续", "欢迎使用快手"]).bool()) {
            utils.log("[检测Kuaishou]当前是第一次进入快手,点击同意并继续")
            tzPOcr.textEqual("同意并继续").regionInside(0, 0, 1, 1).findOne(5000).click()
            continue
        }

        //第一次打开快手
        if (tzPOcr.has(["同意，并领新手红包"]).bool()) {
            utils.log("[检测Kuaishou]当前是第一次进入快手,点击同意")
            tzPOcr.textEqual("同意，并领新手红包").regionInside(0, 0, 1, 1).findOne(5000).click()
            continue
        }

        //界面判断
        if (tzPOcr.has(["立即领取"]).bool()) {
            utils.log("[检测Kuaishou]当前是新人账号")
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
            continue
        }

        //界面判断
        if (tzPOcr.has(["点击进入直播间"]).bool()) {
            utils.log("[检测Kuaishou]直播间下滑")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        //应用判断
        if (tzRoot.currentPackage() !== "com.smile.gifmaker") {
            utils.log("[检测Kuaishou]当前运行软件不是快手，打开快手！")
            launchPackage("com.smile.gifmaker");
            tzUtil.rSleep(3, 5)
            continue
        }

        //评论区开启深色模式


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

        if (tzPOcr.hasLike(["此时你最想@的是"]).bool()) {
            utils.log('[-]当前在评论区！')
            tzPOcr.textLike("此时你最想@的是").findOne().click()
            tzUtil.rSleep(1, 2)
            tzRoot.auto.paste(limitMessage[random(0, limitMessage.length - 1)])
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

        if (tzPOcr.hasLike(["发条有爱评论"]).bool()) {
            utils.log('[-]当前在评论区！')
            tzPOcr.textLike("发条有爱评论").findOne().click()
            tzUtil.rSleep(1, 2)
            tzRoot.auto.paste(limitMessage[random(0, limitMessage.length - 1)])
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

        if (tzPOcr.hasLike(["好朋友一起看看"]).bool()) {
            utils.log('[-]当前在评论区！')
            tzPOcr.textLike("好朋友一起看看").findOne().click()
            tzUtil.rSleep(1, 2)
            tzRoot.auto.paste(limitMessage[random(0, limitMessage.length - 1)])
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

        if (tzPOcr.hasLike(["朋友推荐"]).bool()) {
            utils.log('[-]当前在朋友推荐！，返回！')
            tzRoot.auto.back()
            rSleep(3, 5)
        }

        //刷视频任务
        if (total < limitViewTimes && tzPOcr.has(["首页", "精选", "消息", "我"]).bool()) {
            utils.log("[检测Kuaishou]在快手应用首页，刷视频！")
            //看视频时间
            let sleepTimes = random(10, 15)
            utils.log('[-]随机观看' + sleepTimes + '秒')
            tzUtil.rSleep(sleepTimes, sleepTimes)
            //概率点赞视频
            if (tzPOcr.notLike(["点击进入直播间"]).bool() && tzUtil.probability(0.3)) {
                tzRoot.auto.tap(0.88, 0.60)
                utils.log('[-]点赞！')
                tzUtil.rSleep(3, 5)
            }
            //概率评论视频
            if (tzPOcr.notLike(["点击进入直播间"]).bool() && tzUtil.probability(0.2)) {
                tzRoot.auto.tap(0.88, 0.68)
                utils.log('[-]点击评论！')
                tzUtil.rSleep(3, 5)
            }

            tzUtil.rSleep(1, 2)
            tzRoot.auto.swipeUp()
            viewTimes++
            tzUtil.rSleep(3, 5)
            continue
        }

        //直播任务
        if (tzPOcr.has(["首页", "精选", "消息", "我"]).bool()) {
            utils.log("[检测Kuaishou]在快手首页，并且刷视频任务已经结束，点击搜索进入搜索页面！")
            tzRoot.auto.tap(0.95, 0.05)
            tzUtil.rSleep(3, 5)
            continue
        }

        //搜索
        if (tzPOcr.has(["搜索", "搜索发现"]).bool()) {
            utils.log("[检测Kuaishou]进入了搜索页面，长按进行粘贴并且进行搜索！")
            tzUtil.rSleep(1, 2)
            tzRoot.auto.paste(searchText[random(0, searchText.length - 1)])
            tzUtil.rSleep(1, 3)
            tzPOcr.textLike("搜索").findOne(5000).click()
            // setClip(searchText[random(0, searchText.length - 1)])
            // console.log(0.5, tzPOcr.textEqual("搜索").findOne().center[1])
            // tzUtil.rSleep(1, 2)
            // tzRoot.auto.longPress(0.5, tzPOcr.textEqual("搜索").findOne().center[1], 500)
            // let pasteCenter = tzPOcr.ocr().textEqual("粘贴").findOne().center
            // tzUtil.rSleep(1, 2)
            // tzRoot.auto.longPress(0.5, tzPOcr.textEqual("搜索").findOne().center[1], 500)
            // tzUtil.rSleep(1, 2)
            // tzRoot.auto.tap(pasteCenter[0], pasteCenter[1])
            // tzUtil.rSleep(4, 6)
            // tzPOcr.textEqual("搜索").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        //直播类型
        if (tzPOcr.hasLike(["直播中"]).bool()) {
            log("[检测Kuaishou]点击直播中")
            tzPOcr.ocr().textLike("直播中").findOne(5000).click()
            tzUtil.rSleep(4, 5)
            continue
        }

        //直播类型
        if (tzPOcr.hasLike(["直播卖货"]).bool()) {
            log("[检测Kuaishou]点击卖货直播中")
            tzPOcr.ocr().textLike("直播卖货").findOne(5000).click()
            tzUtil.rSleep(4, 5)
            continue
        }

        //直播类型
        if (tzPOcr.hasLike(["游戏直播"]).bool()) {
            log("[检测Kuaishou]点击游戏直播中")
            tzPOcr.ocr().textLike("游戏直播").findOne(5000).click()
            tzUtil.rSleep(4, 5)
            continue
        }

        //直播搜索
        if (tzPOcr.hasLike(["直播", "综合"]).bool()) {
            utils.log("[检测Kuaishou]进入了搜索页面，点击直播，然后去看直播！")
            tzPOcr.textLike("直播").findOne(5000).click()
            tzUtil.rSleep(4, 5)
            continue
        }

        //出现立即购买，返回
        if (tzPOcr.has(["立即购买"]).bool()) {
            utils.log("[检测Kuaishou]发现立即购买，返回")
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
            continue
        }

        //直播间内
        if (tzPOcr.hasLike(["说点什么"]).bool()) {
            utils.log("当前在直播间内")
            let times = 0
            let stackRestart = 0
            while (!storage.get("reset", false) && Date.now() - startTime < KSduration * 60 * 1000) {
                times++
                tzPOcr.ocr()

                // 计算已运行分钟
                let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
                let total = alreadyRun + elapsed

                // 保存运行时间
                cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
                log("⏳ 累计运行:", total, "分钟")

                //到时间退出这个循环
                if (total >= KSduration) {
                    log("✅ 达到目标时间，结束任务")
                    // 清除记录
                    log("🧹 已清除运行记录")
                    break
                }
                //找其他的直播间

                if (tzPOcr.hasLike(["说点什么"]).bool() && times > 30) {
                    utils.log("当前观看完毕，寻找其他的直播间")
                    tzRoot.auto.swipeLeft()
                    tzUtil.rSleep(3, 5)

                    while (true) {
                        tzPOcr.ocr()
                        //直播类型
                        if (tzPOcr.has(["直播中"]).notLike(["说点什么"]).bool()) {
                            log("[检测Kuaishou]点击直播中")
                            tzPOcr.ocr().textEqual("直播中").findOne(5000).click()
                            tzUtil.rSleep(4, 5)
                            break
                        }
                        //直播类型
                        if (tzPOcr.hasLike(["直播卖货"]).notLike(["说点什么"]).bool()) {
                            log("[检测Kuaishou]点击卖货直播中")
                            tzPOcr.ocr().textLike("直播卖货").findOne(5000).click()
                            tzUtil.rSleep(4, 5)
                            break
                        }
                        //直播类型
                        if (tzPOcr.hasLike(["游戏直播"]).notLike(["说点什么"]).bool()) {
                            log("[检测Kuaishou]点击游戏直播中")
                            tzPOcr.ocr().textLike("游戏直播").findOne(5000).click()
                            tzUtil.rSleep(4, 5)
                            break
                        }
                        if (tzPOcr.hasLike(["人气榜"]).notLike(["说点什么"]).bool()) {
                            utils.log("输入关键词搜索直播间")
                            tzRoot.auto.paste(searchText[random(0, searchText.length - 1)])
                            tzUtil.rSleep(1, 3)
                            tzPOcr.textEqual("搜索").findOne().click()
                            tzUtil.rSleep(3, 5)
                            continue
                        }
                        if (tzPOcr.has(["搜索"]).notLike(["说点什么"]).bool()) {
                            utils.log("发现搜索，点击")
                            tzRoot.auto.tap(0.5, tzPOcr.textLike("搜索").findOne().center[1])
                            tzUtil.rSleep(3, 5)
                            continue
                        }

                    }
                    times = 0
                    continue
                }

                //关注主播任务
                if (tzPOcr.hasLike(["立即关注"]).bool()) {
                    utils.log("[检测Kuaishou]关注主播")
                    tzPOcr.textLike(["立即关注"]).findOne().click()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //赠送主播礼物的任务，后续养号拓展。。。。。。。。。。。。。后续拓展。。。。。。。。。。。。。后续拓展
                if (tzPOcr.hasLike(["平台限时赠送"]).bool()) {
                    utils.log("[检测Kuaishou]赠送任务")
                    tzRoot.auto.back()
                    tzUtil.rSleep(2, 4)
                    continue
                }

                //购物界面
                if (tzPOcr.hasLike(["进店", "客服", "购物车"]).bool()) {
                    utils.log("[检测Kuaishou]出现进店，客服，购物车，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //直播间跳转
                if (tzPOcr.hasLike(["添加到主屏幕"]).bool()) {
                    utils.log("[检测Kuaishou]出现添加到主屏幕，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //直播间跳转
                if (tzPOcr.notLike(["说点什么"]).bool() && tzPOcr.hasLike(["立即购买"]).bool()) {
                    utils.log("[检测Kuaishou]跳转购物界面，返回直播间")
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
                    utils.log("[检测Kuaishou]直播已结束，下滑寻找直播中的直播间")
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //直播间跳转返回
                if (tzRoot.currentPackage() !== "com.smile.gifmaker") {
                    utils.log("[检测Kuaishou]返回快手")
                    launchPackage("com.smile.gifmaker");
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //出现开红包
                if (tzPOcr.hasLike(["开红包"]).bool()) {
                    utils.log("[检测Kuaishou]开红包")
                    tzPOcr.textLike("开红包").findOne().click()
                    tzUtil.rSleep(2, 4)
                }

                //抢到红包感谢主播
                if (tzPOcr.hasLike(["感谢主播"]).bool()) {
                    utils.log("[检测Kuaishou]感谢主播")
                    tzPOcr.textLike("感谢主播").findOne().click()
                    tzUtil.rSleep(2, 4)
                }

                //抢到红包感谢主播
                if (tzPOcr.hasLike(["立即使用", "快手电商"]).bool()) {
                    utils.log("[检测Kuaishou]领到直播间券，不使用")
                    tzRoot.auto.back()
                    tzUtil.rSleep(2, 4)
                }

                //直播间评论
                if (tzUtil.probability(0.05) && tzPOcr.hasLike(["说点什么"]).bool()) {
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
                        "66666666",
                        "我妈以为我疯了，哈哈哈",
                        "早看到这个我就不抑郁了😂",
                        "原来搞笑也能这么高级",
                        "又学到一个整活新姿势",
                        "笑得我鱼尾纹都出来了",
                        "这不是笑，是狂笑！",
                        "评论区也别太好笑了好吗！"
                    ]
                    utils.log("[检测Kuaishou]概率事件，点击说点什么和主播互动，获取文本位置中")
                    tzRoot.auto.tap(tzPOcr.textLike("说点什么").findOne().center[0], tzPOcr.textLike("说点什么").findOne().center[1])
                    tzUtil.rSleep(2, 4)
                    let randomMessage = liveMessage[random(0, liveMessage.length - 1)]
                    tzRoot.auto.paste(randomMessage)
                    tzPOcr.ocr().textLike("发送").findOne().click()
                    utils.log("[检测Kuaishou]互动完毕，发送内容：" + randomMessage)
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //直播间点赞
                if (tzPOcr.hasLike(["说点什么"]).bool() && tzUtil.probability(0.1)) {
                    utils.log("[检测Kuaishou]概率事件，点赞直播间")
                    let rndInt = Math.floor(4 + Math.random() * 3)
                    utils.log("点赞次数" + rndInt)
                    for (let i = 0; i < rndInt; i++) {
                        let rnd = 0.4 + Math.random() * 0.2;
                        tzRoot.auto.tap(rnd, 0.32)
                        tzUtil.rSleep(0.05, 0.1)
                        tzRoot.auto.tap(rnd, 0.32)
                        tzUtil.rSleep(0.05, 0.1)
                    }
                }

                //推出直播间
                if (tzPOcr.hasLike(["退出直播间"]).bool()) {
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //人气主力红包
                if (tzPOcr.hasLike(["人气主力红包"]).bool()) {
                    utils.log("[检测Kuaishou]发现人气主力红包，返回直播间")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //直播间内关注并领取
                if (tzPOcr.hasLike(["关注并领取"]).bool()) {
                    utils.log("[检测Kuaishou]关注并领取")
                    tzPOcr.textLike(["关注并领取"]).findOne().click()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //城市意向
                if (tzPOcr.hasLike(["城市意向"]).bool()) {
                    utils.log("[检测Kuaishou]发现城市意向，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //本次未中奖
                if (tzPOcr.hasLike(["本次未中奖"]).bool()) {
                    utils.log("[检测Kuaishou]未中奖")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //时间到退出
                if (total >= KSduration) {
                    utils.log("✅ 达到目标时间，结束任务")
                    // 清除记录
                    cache.remove(RUNTIME_KEY)
                    log("🧹 已清除运行记录")
                    break
                }

                //在直播间内的判断
                if (tzPOcr.hasLike(["说点什么"]).bool()) {
                    utils.log("[检测Kuaishou]目前在直播间内")
                    tzUtil.rSleep(5, 10)
                    utils.log("观看直播中" + times)
                    continue
                }

                //直播中的卡屏操作
                tzUtil.probability(0.5) ? tzRoot.auto.swipeUp() : tzUtil.probability(0.5) ? tzRoot.auto.swipeDown() : tzRoot.auto.back()
                stackRestart++
                utils.log("[检测Kuaishou]卡屏！" + stackRestart)

                //卡屏重启快手
                if (stackRestart > 20) {
                    utils.log("[检测Kuaishou]卡屏次数过多，重新启动")
                    tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
                    tzUtil.rSleep(10, 15)
                    stackRestart = 0
                }

            }
        }

        //任务出口
        if (total >= KSduration) {
            log("✅ 达到目标时间，结束任务")
            // 清除记录
            cache.remove(RUNTIME_KEY)
            tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
            log("🧹 已清除运行记录")
            break
        }

        //卡屏操作
        tzUtil.probability(0.5) ? tzRoot.auto.swipeUp() : tzUtil.probability(0.5) ? tzRoot.auto.swipeDown() : tzRoot.auto.back()
        stopExit++
        utils.log("[检测Kuaishou]卡屏！")

        //卡屏退出
        if (stopExit > 20) {
            utils.log("[检测Kuaishou]卡屏次数过多，退出快手，重启")
            tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
            stopExit = 0
            tzUtil.rSleep(5, 8)
        }
    }

    //结束任务，退出快手
    tzRoot.clearSpecifiedPackages(["com.smile.gifmaker"])
}

module.exports = { Kuaisou }