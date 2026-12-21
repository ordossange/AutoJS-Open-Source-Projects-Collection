/* ********************************************** 系统初始 ********************************************** */
var { tzRoot, tzUtil, tzUiSelector, tzPOcr, utils, storage } = require("../dev/tietiezhi");
const { root } = require("../tools");
/* ********************************************** 内置变量 ********************************************** */
let viewTimes = 0
let startTime = Date.now()
const RUNTIME_KEY = "养号运行记录"
/* ********************************************** 脚本内容 ********************************************** */

const QQBrowser = ({
    keywords, keyword, limitViewTimes, QQduration
}) => {
    tzRoot.clearSpecifiedPackages(["com.tencent.mtt"])
    let cache = storages.create("runtime_cache")
    // 获取之前保存的运行时间
    let runData = (() => {
        try {
            return JSON.parse(cache.get(RUNTIME_KEY)) || { already: 0 }
        } catch (e) {
            return { already: 0 }
        }
    })()
    let alreadyRun = runData.already || 0
    let remainingMinutes = QQduration - alreadyRun

    if (remainingMinutes <= 0) {
        log("✅ 脚本已完成全部任务时间")
        // 清空记录
        cache.remove(RUNTIME_KEY)
        tzRoot.clearSpecifiedPackages(["com.tencent.mtt"])
        log("🧹 已清除运行记录")
        exit()
    }


    log("任务总时长:", QQduration, "分钟，已完成:", alreadyRun, "分钟")
    log("本次将继续运行:", remainingMinutes, "分钟")


    /*********************************************************- 主任务 -********************************************************/
    let searchTime = 0
    while (!storage.get("reset", false)) {

        tzPOcr.ocr()

        //时间检测
        if (Date.now() - startTime > QQduration * 60 * 1000) {
            utils.log("[检测QQBrowser]时间到期，退出循环!")
            break
        }

        let elapsed = Math.floor((Date.now() - startTime) / (60 * 1000))
        let total = alreadyRun + elapsed

        // 保存运行时间
        cache.put(RUNTIME_KEY, JSON.stringify({ already: total }))
        log("⏳ 累计运行:", total, "分钟")

        /* 界面判断，第一次打开qq浏览器 */
        if (tzRoot.currentPackage() === "com.tencent.mtt" && tzPOcr.has(["同意并继续"]).bool()) {
            utils.log("[检测QQBrowser]第一次打开qq浏览器！点击同意并继续。")
            tzPOcr.textEqual("同意并继续").regionInside(0, 0, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 界面判断，qq浏览器界面 */

        if (tzRoot.currentPackage() === "com.tencent.mm") {
            if (tzRoot.isCurrentActivity("com.tencent.mm.plugin.appbrand.ui.AppBrandUI00")) {
                if (tzPOcr.has(["服务", "暂不", "同意并继续"]).bool()) {
                    tzPOcr.textEqual("同意并继续").regionInside(0, 0, 1, 1).findOne().click()
                    tzUtil.rSleep(3, 5)
                    continue
                }
            }
        }

        /* 启动权限判断 */
        if (tzPOcr.has(["启动应用", "允许", "拒绝"]).bool()) {
            utils.log("[检测QQBrowser]检测到打开应用，点击打开！")
            tzPOcr.textEqual("允许").regionInside(0.5, 0.8, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 判断是否在qq浏览器 */
        if (tzRoot.currentPackage() !== "com.tencent.mtt") {
            utils.log("[检测QQBrowser]当前打开应用不是 QQ 浏览器，打开 QQ 浏览器！")
            launchPackage("com.tencent.mtt")
            tzUtil.rSleep(3, 5)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 判断qq浏览器的第一个界面 */
        if (tzPOcr.has(["推荐"]).notLike(["搜全网"]).bool()) {
            utils.log("[检测QQBrowser]在qq浏览器界面，并且不在推荐页面，点击推荐！")
            tzPOcr.textEqual("推荐").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 判断qq浏览器的推荐界面 */
        if (total < limitViewTimes && tzPOcr.has(["推荐"]).hasLike(["搜全网"]).bool()) {
            utils.log("[检测QQBrowser]在qq浏览器界面，并且在推荐页面，开始浏览，并且寻找关键词！")

            if (keywords.some(keyword => {
                if (tzPOcr.textLike(keyword).regionInside(0, 0.3, 1, 0.9).exists()) {
                    utils.log(`[-]发现到关键词${keyword}，点击进入浏览！`)
                    tzPOcr.textLike(keyword).regionInside(0, 0.3, 1, 0.9).findOne().click()
                    viewTimes++
                    tzUtil.rSleep(15, 25)
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    tzRoot.auto.swipeUp()
                    while (keywords.some(keyword => tzPOcr.ocr().textLike(keyword).regionInside(0, 0.3, 1, 0.9).exists())) {
                        utils.log("[-]发现存在指定关键词，继续下滑，直到关键词没有出现！")
                        tzRoot.auto.swipeUp()
                        tzUtil.rSleep(3, 5)
                    }
                    utils.log("[-]已经没有指定关键词，结束下滑！")
                    return true
                }
                return false
            })) continue

            utils.log(`[-]没发现任何关键词有关内容，下滑继续浏览！`)
            tzRoot.auto.swipeUp()

            tzUtil.rSleep(3, 5)
            continue
        }


        /* 主动搜索 */
        if (total >= limitViewTimes) {
            searchTime++
            utils.log("当前执行次数：" + searchTime)
            //任务次数到达30，重新搜索
            if (searchTime >= 50) {
                utils.log("[检测QQBrowser]在qq浏览器界面，并且完成了刷广告任务，重新进入搜索关键词！")
                tzRoot.auto.back()
                tzUtil.rSleep(1, 3)
                searchTime = 0
                continue
            }
            //在qq浏览器不在推荐的界面
            if (tzPOcr.has(["推荐", "小说", "首页"]).notLike(["搜全网"]).bool()) {
                utils.log("[检测QQBrowser]在qq浏览器界面，并且不在推荐页面，点击推荐！")
                tzPOcr.textEqual("推荐").regionInside(0, 0, 1, 1).findOne().click()
                tzUtil.rSleep(3, 5)
                continue
            }
            //在qq浏览器推荐界面
            if (tzPOcr.has(["推荐"]).hasLike(["搜全网"]).bool()) {
                utils.log("[检测QQBrowser]在qq浏览器界面，并且完成了刷广告任务，进入搜索指定关键词！")
                tzRoot.auto.tap(0.5, tzPOcr.textLike("搜全网").findOne().center[1])
                tzUtil.rSleep(1, 2)
                tzRoot.auto.paste(keyword[random(0, keyword.length - 1)])
                tzUtil.rSleep(3, 5)
                tzPOcr.textLike("搜索").findOne().click()
                tzUtil.rSleep(3, 5)
                continue
            }

            /* 任务点击去广告页面查看 */

            if (tzPOcr.hasLike(["去微信看看"]).bool()) {
                utils.log("[-]发现去微信看看，点击去微信看看！")
                tzPOcr.textLike("去微信看看").findOne().click()
                tzUtil.rSleep(10, 15)
                continue
            }

            //精选视频任务类//
            if (tzPOcr.hasLike(["查看更多精选视频"]).bool()) {
                utils.log("[-]发现视频")
                tzPOcr.textLike("查看更多精选视频").findOne().click()
                tzUtil.rSleep(3, 5)
                continue
            }
            //广告任务类//
            if (tzPOcr.hasLike(["广告"]).bool()) {
                utils.log("[-]发现广告了，点击广告游览10到15秒")
                tzPOcr.textLike("广告").findOne().click()
                tzUtil.rSleep(3, 5)
                if (tzRoot.currentPackage() !== "com.tencent.mtt") {
                    utils.log("[检测QQBrowser]当前打开应用不是 QQ 浏览器，打开 QQ 浏览器！")
                    launchPackage("com.tencent.mtt")
                    tzUtil.rSleep(3, 5)
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(3, 5)
                    continue
                }
                let time = random(4, 7)
                for (let i = 0; i < time; i++) {
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(1, 2)
                }
                tzRoot.auto.back()
                tzUtil.rSleep(3, 5)
                tzRoot.auto.swipeUp()
                tzUtil.rSleep(3, 5)
                continue
            }
            //今日头条任务类//
            /**************/
            //今日头条【1】
            if (tzPOcr.hasLike(["即将离开"]).bool()) {
                utils.log("[检测QQBrowser]今日头条【1】进入了今日头条的网页，跳出选项，选择取消")
                tzPOcr.textLike("取消").findOne().click()
                tzUtil.rSleep(1, 3)
                continue
            }
            //今日头条【2】
            if (tzPOcr.hasLike(["今日头条"]).notLike(["打开APP"]).bool()) {
                utils.log("[检测QQBrowser]今日头条【2】发现今日头条，点击进入！")
                tzRoot.auto.tap(0.5, tzPOcr.textLike("今日头条").findOne().center[1] + 0.01)
                tzUtil.rSleep(2, 4)
                continue
            }

            //今日头条【3】
            if (tzPOcr.hasLike(["今日头条", "打开APP"]).bool()) {
                utils.log("[检测QQBrowser]今日头条【3】当前在今日头条网页内，随机浏览几秒返回")
                let time = random(4, 7)
                for (let i = 0; i < time; i++) {
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(1, 3)
                }
                tzRoot.auto.back()
                tzUtil.rSleep(1, 3)
                tzRoot.auto.swipeUp()
                tzUtil.rSleep(1, 3)
            }

            //视频任务大类//
            if (tzPOcr.has(["精选视频"]).bool()) {
                utils.log("[-]当前是精选视频页面，游览视频界面五次")
                for (let i = 0; i < 5; i++) {
                    utils.log("[-]当前是第" + (i + 1) + "次浏览视频界面")
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(10, 15)
                }
                tzRoot.auto.back()
                tzUtil.rSleep(3, 5)
                tzRoot.auto.swipeUp()
                continue
            }

            //汽车任务大类
            if (tzPOcr.hasLike(["汽车排行榜"]).bool()) {
                utils.log("[-]发现排行榜，点击进入！")
                tzPOcr.textLike("汽车排行榜").findOne().click()
                tzUtil.rSleep(3, 5)
                continue
            }

            /* 在太平洋汽车网中 */
            if (tzPOcr.has(["条件选车"]).bool()) {
                utils.log("[-]当前的页面是太平洋汽车网，下滑浏览")
                for (let i = 0; i < 5; i++) {
                    utils.log("[-]当前是第" + (i + 1) + "次浏览太平洋汽车网")
                    tzRoot.auto.swipeUp()
                    tzUtil.rSleep(10, 15)
                }
                if (tzPOcr.has(["选车纠结？"]).bool()) {
                    utils.log("[-]发现选车纠结？，返回")
                    tzRoot.auto.back()
                    tzUtil.rSleep(3, 5)
                    continue
                }
                tzRoot.auto.back()
                tzUtil.rSleep(1, 3)
                tzRoot.auto.swipeUp()
                tzUtil.rSleep(1, 3)
                continue
            }

            //qq浏览器的搜索结果界面下滑//
            if (tzPOcr.hasLike(["全部", "搜索", "视频"]).bool()) {
                utils.log("[检测QQBrowser]搜索成功后抵达搜索成功页面")
                tzUtil.rSleep(3, 5)
                tzRoot.auto.swipeUp()
                tzUtil.rSleep(3, 5)
                continue
            }
            //qq浏览器的出口，时间到，退出脚本关闭程序
            if (total >= QQduration) {
                log("✅ 达到目标时间，结束任务")
                // 清除记录
                cache.remove(RUNTIME_KEY)
                tzRoot.clearSpecifiedPackages(["com.tencent.mtt"])
                log("🧹 已清除运行记录")
                break
            }

        }

        tzUtil.probability(0.5) ? tzRoot.auto.swipeUp() : tzUtil.probability(0.5) ? tzRoot.auto.swipeDown() : tzRoot.auto.back()

        utils.log("[检测QQBrowser]卡屏！")
    }
    tzRoot.clearSpecifiedPackages(["com.tencent.mtt"])
}

module.exports = { QQBrowser }