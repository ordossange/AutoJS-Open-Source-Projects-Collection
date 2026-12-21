/* ********************************************** 系统初始 ********************************************** */
var { tzRoot, tzUtil, tzUiSelector, tzPOcr, utils, storage } = require("../dev/tietiezhi");
/* ********************************************** 内置变量 ********************************************** */
let startTime = Date.now()
const RUNTIME_KEY = "养号运行记录"
/* ********************************************** 脚本内容 ********************************************** */
const Baidu = ({ keywords, BDduration }) => {
    tzRoot.clearSpecifiedPackages(["com.baidu.searchbox"])
    let cache = storages.create("runtime_cache")
    let runData = (() => {
        try {
            return JSON.parse(cache.get(RUNTIME_KEY)) || { already: 0 }
        } catch (e) {
            return { already: 0 }
        }
    })()
    let alreadyRun = runData.already || 0
    let remainingMinutes = BDduration - alreadyRun

    if (remainingMinutes <= 0) {
        log("✅ 脚本已完成全部任务时间")
        // 清空记录
        cache.remove(RUNTIME_KEY)
        log("🧹 已清除运行记录")
        exit()
    }


    log("任务总时长:", BDduration, "分钟，已完成:", alreadyRun, "分钟")
    log("本次将继续运行:", remainingMinutes, "分钟")

    while (!storage.get("reset", false)) {
        tzPOcr.ocr()
        //时间检测
        if (Date.now() - startTime > BDduration * 60 * 1000) {
            utils.log("[检测Baidu]时间到期，退出循环!")
            break
        }
        //到时间退出
        if (remainingMinutes <= 0) {
            log("✅ 脚本已完成全部任务时间")
            // 清空记录
            cache.remove(RUNTIME_KEY)
            tzRoot.clearSpecifiedPackages(["com.baidu.searchbox"])
            log("🧹 已清除运行记录,结束百度养号")
            break
        }


        let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
        let total = alreadyRun + elapsed

        // 保存运行时间
        cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
        log("⏳ 累计运行:", total, "分钟")

        if (tzRoot.currentPackage() !== "com.baidu.searchbox" && tzPOcr.has(["启动应用", "允许", "拒绝"]).bool()) {
            utils.log("[检测Baidu]检测Baidu到打开应用，点击打开！")
            tzPOcr.textEqual("允许").regionInside(0.5, 0.8, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        if (tzRoot.currentPackage() !== "com.baidu.searchbox") {
            utils.log("[检测Baidu]当前打开应用不是百度，打开百度！")
            launchPackage("com.baidu.searchbox")
            tzUtil.rSleep(3, 5)
            continue
        }
        if (tzRoot.currentPackage() == "com.baidu.searchbox" && tzPOcr.has(["欢迎使用百度"]).bool()) {
            utils.log("[检测Baidu]第一次打开百度，出现了欢迎使用百度，点击同意")
            tzPOcr.textEqual("同意").regionInside(0, 0.5, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
        }
        if (tzPOcr.has(["仅在使用中允许"]).bool()) {
            utils.log("[检测Baidu]仅在使用中允许")
            tzPOcr.textEqual("仅在使用中允许").findOne().click()
            tzUtil.rSleep(3, 5)
        }

        if (tzPOcr.has(["登录提现"]).bool()) {
            utils.log("[检测Baidu]当前设备未登录，返回首页")
            tzRoot.auto.back()
            tzUtil.rSleep(2, 4)
            continue
        }

        if (tzPOcr.has(["选择兴趣"]).bool()) {
            utils.log("[检测Baidu]跳出兴趣爱好界面，点击跳过")
            tzPOcr.textEqual("跳过").regionInside(0.5, 0, 1, 0.25).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["下载试玩"]).bool()) {
            utils.log("[检测Baidu]当前在下载试玩界面，点击直播")
            tzPOcr.textEqual("直播").regionInside(0, 0, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["下载体验"]).bool()) {
            utils.log("[检测Baidu]当前在直播界面，点击进入直播间")
            tzPOcr.textEqual("直播").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["看视频", "领现金"]).bool()) {
            utils.log("[检测Baidu]出现红包，狗都不要")
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
        }

        if (tzPOcr.hasLike(["点击进入直播间"]).bool()) {
            utils.log("[检测Baidu]当前在搜索界面，点击进入直播间")
            tzPOcr.textEqual("直播").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["搜索"]).bool()) {
            utils.log("[检测Baidu]当前在进入百度的第一界面，点击视频")
            tzPOcr.textEqual("视频").regionInside(0, 0, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        if (tzPOcr.has(["直播"]).has(["选集"]).bool()) {
            utils.log("[检测Baidu]当前在视频界面，视频是短剧，点击进入直播页面")
            tzPOcr.textEqual("直播").regionInside(0, 0, 0.5, 0.25).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        if (tzPOcr.has(["直播"]).bool() || tzPOcr.has(["推荐"]).bool()) {
            utils.log("[检测Baidu]当前在直播的界面，滑动屏幕寻找关键词，点击进入直播间")
            if (keywords.some(keyword => {
                if (tzPOcr.textLike(keyword).regionInside(0, 0.3, 1, 0.9).exists()) {
                    utils.log(`[-]发现到关键词${keyword}，点击进入浏览！`)
                    tzPOcr.textLike(keyword).regionInside(0, 0.3, 1, 0.9).findOne().click()
                    tzUtil.rSleep(3, 5)
                    return true
                }
                return false
            })) continue
            tzRoot.auto.swipeUp()
            utils.log("下滑寻找")
            tzUtil.rSleep(3, 5)
            continue
        }

        //直播间内部的操作//
        if (tzPOcr.has(["聊一聊", "关注"]).bool()) {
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
                "太燃了",
                "简直神作",
                "绝对精彩",
                "太有趣了",
                "惊喜连连",
                "满满干货",
                "点赞不停",
                "真心推荐",
                "精彩纷呈",
                "太有感染力了",
                "燃爆了",
                "超出预期",
                "太带感了",
                "不得不服",
                "太有范儿了",
                "完美演绎",
                "实力派",
                "太惊喜了",
                "点赞点赞",
                "满满正能量"

            ]
            utils.log("[检测Baidu]当前在直播间内，观看3到5分钟下滑")
            for (let i = 0; i < 50; i++) {
                tzRoot.auto.doubleClick(0.5, 0.5)
                // 保存运行时间
                let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
                let total = alreadyRun + elapsed
                cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
                log("⏳ 累计运行:", total, "分钟")
                tzUtil.rSleep(3, 5)
                utils.log("[检测Baidu]看直播中" + i)

                //看直播中直播结束
                if (tzPOcr.has(["查看直播回放"]).bool()) {
                    utils.log("[检测Baidu]直播已经结束了，下滑")
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(3, 5)
                    continue
                }

                //出现隐藏福利已触发
                if (tzPOcr.hasLike(["抽1次", "抽5次"]).bool()) {
                    utils.log("隐藏福利已触发")
                    tzPOcr.textLike("抽一次")
                    tzUtil.rSleep(3, 5)
                }

                //出现立即下载
                if (tzPOcr.has(["立即下载"]).notLike(["聊一聊"]).bool()) {
                    utils.log("返回上一级")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                }

                //概率回复直播间内容
                if (tzUtil.probability(0.05) && tzPOcr.has(["聊一聊"]).bool()) {
                    utils.log("枪枪爆头，好运连连，我是狙击手谢鹰，正片开始了")
                    tzPOcr.textEqual("聊一聊").findOne().click()
                    tzUtil.rSleep(2, 4)
                    tzRoot.auto.paste(liveMessage[random(0, liveMessage.length - 1)])
                    tzPOcr.ocr().textEqual("发送").findOne().click()
                    utils.log("Head Shot!")
                    tzUtil.rSleep(3, 5)
                }

                //到时间退出
                if (total >= BDduration) {
                    log("✅ 脚本已完成全部任务时间")
                    break
                }
            }
            //到时间退出
            if (total >= BDduration) {
                log("✅ 脚本已完成全部任务时间")
                // 清空记录
                cache.remove(RUNTIME_KEY)
                tzRoot.clearSpecifiedPackages(["com.baidu.searchbox"])
                log("🧹 已清除运行记录,结束百度养号")
                break
            }
            //寻找新直播间
            utils.log("[检测Baidu]看直播完成，寻找下一个直播间")
            tzRoot.auto.back()
            if (tzPOcr.has(["关注我", "以后再说", "关注并离开"]).bool()) {
                tzPOcr.textEqual("以后再说").findOne().click()
            }
            tzUtil.rSleep(3, 5)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }
        //直播间直播结束
        if (tzPOcr.has(["查看直播回放"]).bool()) {
            utils.log("[检测Baidu]直播已经结束了，下滑")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }
        //时间到退出
        if (total >= BDduration) {
            log("✅ 脚本已完成全部任务时间")
            // 清空记录
            cache.remove(RUNTIME_KEY)
            tzRoot.clearSpecifiedPackages(["com.baidu.searchbox"])
            log("🧹 已清除运行记录,结束百度养号")
            break
        }
        //等待界面刷新
        tzUtil.rSleep(3, 5)
        utils.log("等待页面刷新，检测Baidu当前页面")
        tzRoot.auto.swipeUp()
    }
    tzRoot.clearSpecifiedPackages(["com.baidu.searchbox"])
}



module.exports = { Baidu }