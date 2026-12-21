/* ********************************************** 脚本配置 ********************************************** */
// @configuration_start
[
    {
        "label": "脚本持续时长",
        "type": "number",
        "key": "duration",
        "placeholder": "请输入脚本持续时长（单位：分钟）",
        "default": 60
    }
]
// @configuration_end
/* ********************************************** 系统初始 ********************************************** */
var { utils, storage, tzRoot, tzUtil, Hid, Yolo, tzUiSelector, tzPOcr } = require("../modules/dev/tietiezhi");

const CURRENT_APP = storage.get("currentScript");
const CONFIG = storage.get("config", {});
/* ********************************************** 脚本变量 ********************************************** */
let labels = CONFIG[labels] && CONFIG[labels].split("|") || ['30万以下汽车']
let userIsLogin = false
/* ********************************************** 内置变量 ********************************************** */
let watchedVideoTimes = 0
/* ********************************************** 脚本内容 ********************************************** */

const main = () => {
    while (true) {
        /* 权限：是否允许抖音获取模糊定位 */
        if (tzRoot.isCurrentActivity("com.android.packageinstaller.permission.ui.GrantPermissionsActivity")) {
            log("[检测]允许抖音获取模糊定位，点击仅在使用中允许!")
            console.log(tzUiSelector.text("仅在使用中允许").findOne())
            tzUiSelector.text("仅在使用中允许").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 判断是否在抖音，如果不在就打开抖音 app */
        if (tzRoot.currentPackage() !== "com.ss.android.ugc.aweme") {
            log("[检测]不在抖音应用内，打开抖音 app !")
            $app.launchPackage("com.ss.android.ugc.aweme")
            let target = tzUiSelector.text("允许").id("android:id/button1").findOnce(1)
            target && target.click()
            tzUtil.rSleep(3, 5)
            continue
        }

        tzPOcr.ocr()

        /* 出现新版本内测邀请 */
        if (tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.hasLike("立即安装").hasLike("以后再说").hasLike("新版本内测邀请").bool()) {
            log("[检测]出现新版本内测邀请，点击以后再说!")
            tzPOcr.textEqual("以后再说").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 登录判断：用户是否登录 */
        if (!userIsLogin && tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.hasLike("获赞").hasLike("互关").hasLike("关注").hasLike("粉丝").bool()) {
            log("[检测]检测到用户已经登录，继续执行!")
            userIsLogin = true
            tzPOcr.textEqual("首页").region(0, 0.9, 0.2, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        /* 登录判断：在首页点击进入用户的我界面 */
        if (!userIsLogin && tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.region(0.8, 0.9, 1, 1).hasLike("我").bool()) {
            log("[检测]登录环境检测，点击我!")
            tzPOcr.textEqual("我").region(0.8, 0.9, 1, 1).findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        /* 登录判断：不在首页界面 */
        if (!userIsLogin && tzRoot.currentPackage() == "com.ss.android.ugc.aweme") {
            log("[检测]不在首页界面，返回!")
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 在首页，概率看视频，并且随机概率点赞、评论，看随机时间，并且随机进入下一条视频 */
        if (watchedVideoTimes < 10 && tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.region(0.8, 0.9, 1, 1).hasLike("我").bool() && tzPOcr.region(0, 0, 1, 0.2).hasOne(["推荐", "朋友", "团购", "关注", "同城", "直播"]).bool()) {
            log("[检测]在首页界面，随机执行任务!")

            watchedVideoTimes++

            // 点赞
            if (tzUtil.probability(0.05)) {
                log("[-]触发，对这个视频进行点赞!")
                tzRoot.auto.doubleClick()
                tzUtil.rSleep(3, 5)
                continue
            }

            // 看随机时间的视频
            let sTimes = random(10 * 1000, 30 * 1000)
            log(`观看 ${sTimes / 1000} 秒视频`)
            sleep(sTimes)

            tzRoot.auto.swipeUp()

            tzUtil.rSleep(3, 5)
            continue
        }

        /* 在小程序中，发现同意按钮，点击同意 */
        if (tzRoot.isCurrentActivity("com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity0") && tzUiSelector.text("同意").exists()) {
            log("[检测]在小程序中，发现同意按钮，点击同意!")
            tzUiSelector.text("同意").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        /* 在小程序中发现权限申请，出现了取消按钮，点击取消按钮！ */
        if (tzRoot.isCurrentActivity("com.tt.miniapphost.placeholder.MiniAppChildProcessMultiInsActivity0") && tzUiSelector.text("取消").exists()) {
            log("[检测]在小程序中发现权限申请，出现了取消按钮，点击取消按钮！")
            tzUiSelector.text("取消").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 在首页，进入搜索页面 */
        if (tzRoot.currentPackage() == "com.ss.android.ugc.aweme" && tzPOcr.region(0, 0, 1, 0.2).hasOne(["推荐", "朋友", "团购", "关注", "同城", "直播"]).bool()) {
            log("[检测]进入搜索页面，搜索指定词条!")
            tzRoot.auto.tap(0.95, 0.05)
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 在查看详情中 */
        if (tzRoot.isCurrentActivity("com.bytedance.android.sif.container.SifContainerActivity") && tzPOcr.has("允许").bool()) {
            log("[检测]发现有允许按钮，并且在查看详情页面，点击允许!")
            tzPOcr.textEqual("允许").findOne().click()
            tzUtil.rSleep(1, 3)
            continue
        }
        /* 在查看详情中，下滑后等待一会，上滑后等待一会，然后返回 */
        if (tzRoot.isCurrentActivity("com.bytedance.android.sif.container.SifContainerActivity")) {
            log("[检测]浏览一段时间后返回！")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            tzRoot.auto.swipeDown()
            tzUtil.rSleep(3, 5)
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 发现在搜索页面，并且有查看详情 */
        if (tzRoot.isCurrentActivity("com.ss.android.ugc.aweme.search.activity.SearchResultActivity") && tzPOcr.has("查看详情").bool()) {
            log("[检测]在搜索界面，并且发现有查看详情的字眼，点击进入!")
            tzPOcr.textEqual("查看详情").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        /* 发现在搜索页面， */
        if (tzRoot.isCurrentActivity("com.ss.android.ugc.aweme.search.activity.SearchResultActivity") && tzPOcr.has("广告").bool()) {
            log("[检测]在搜索界面，并且发现有广告的字眼，点击进入广告!")
            tzPOcr.textEqual("广告").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        /* 在搜索界面，搜索指定词条 */
        if (tzRoot.isCurrentActivity("com.ss.android.ugc.aweme.search.activity.SearchResultActivity") && tzPOcr.has("猜你想搜").bool()) {
            log("[检测]在搜索界面，搜索指定词条!")
            tzRoot.auto.input("30wanyixiadedianche")
            tzUtil.rSleep(1, 3)
            tzUiSelector.id("kbd").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }
        /* 在搜索页面，并且没有广告，向下滑动 */
        if (tzRoot.isCurrentActivity("com.ss.android.ugc.aweme.search.activity.SearchResultActivity")) {
            log("[检测]向下滑动!")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        /* 在详情界面，下滑以后，浏览一会，然后点击返回按钮 */
        if (tzRoot.isCurrentActivity("com.ss.android.ugc.aweme.detail.ui.DetailActivity") && tzUiSelector.desc("返回").exists()) {
            log("[检测]在详情界面，下滑以后，浏览一会，然后点击返回按钮!")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            tzUiSelector.desc("返回").findOne().click()
            tzUtil.rSleep(3, 5)
            tzRoot.auto.back()
            tzUtil.rSleep(3, 5)
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(3, 5)
            continue
        }

        // tzRoot.clearBackgroundExcept()
        log("[卡屏]下滑，休息 5 ~ 10 秒")
        tzRoot.auto.swipeUp()
        tzUtil.rSleep(5, 10)
    }
}

module.exports = main