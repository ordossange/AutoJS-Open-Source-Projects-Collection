/* ********************************************** 系统初始 ********************************************** */
const { setGlobalLogConfig } = require("__console__");
var { tzRoot, tzUtil, tzUiSelector, tzPOcr, utils, storage, tzYolo } = require("../dev/tietiezhi");
/* ********************************************** 脚本变量 ********************************************** */
/* ********************************************** 内置变量 ********************************************** */




const Heqishengcai = (money) => {
    let time = 0
    while (true) {
        tzPOcr.ocr()
        if (tzRoot.currentPackage() !== "com.hnly.hqsc") {
            utils.log("不在和气生财应用内，打开和气生财 app !")
            $app.launchPackage("com.hnly.hqsc")
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["点击继续"]).bool()) {
            utils.log("继续")
            tzPOcr.textEqual("点击继续").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        //登录后出现离线奖励。点击直接领取
        if (tzPOcr.hasLike(["您已离线"]).bool()) {
            utils.log("直接领取")
            tzPOcr.textLike("直接领取").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["升级"]).bool()) {
            utils.log("小猪需要升级，点击升级")
            tzPOcr.textEqual("升级").findOne().click()
            tzUtil.rSleep(3, 5)

        }

        if (tzPOcr.has(["立即升级", "天选小猪"]).bool()) {
            utils.log("小猪需要升级，点击升级")
            tzPOcr.textEqual("立即升级").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["验证", "取消"]).bool()) {
            utils.log("取消")
            tzPOcr.textLike("取消").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["点此处下载", "再逛"]).bool()) {
            utils.log("逛街")
            tzRoot.auto.swipeUp()
            tzUtil.rSleep(5, 6)
            continue
        }

        if (tzPOcr.hasLike(["观看完整视频即可", "点击下载", "反馈"]).not(["继续观看"]).bool()) {
            utils.log("结束广告点击XX")
            tzRoot.auto.tap(0.92, tzPOcr.textEqual("反馈").findOne().center[1])
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["广告", "去玩游戏", "反馈"]).not(["继续观看"]).bool()) {
            utils.log("结束广告点击XX")
            tzRoot.auto.tap(0.93, tzPOcr.textEqual("反馈").findOne().center[1])
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["广告", "下载应用", "扭动试试"]).bool()) {
            utils.log("完成广告")
            tzRoot.auto.tap(0.93, 0.065)
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["广告", "点击下载", "打开第三方应用"]).bool()) {
            utils.log("完成广告")
            tzRoot.auto.tap(0.93, 0.065)
            tzUtil.rSleep(3, 5)
            continue
        }


        if (tzPOcr.has(["点击继续", "恭喜获得"]).bool()) {
            utils.log("获得其他奖励了")
            tzPOcr.textEqual("点击继续").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["立即获取"]).notLike(["跳过"]).bool()) {
            utils.log("立即获取")
            tzRoot.auto.tap(0.93, tzPOcr.textLike("立即获取").findOne().center[1])
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["可领奖", "查看详情", "观看完整"]).bool()) {
            utils.log("可领奖了，点击可领奖旁边的x")
            tzRoot.auto.tap(0.93, tzPOcr.textLike("可领奖").findOne().center[1])
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["反馈", "点我试"]).notLike(["跳过"]).bool()) {
            utils.log("可领奖了，点击反馈旁边的x")
            tzRoot.auto.tap(0.93, tzPOcr.textLike("反馈").findOne().center[1])
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["继续观看"]).bool()) {
            utils.log("继续观看")
            tzPOcr.textEqual("继续观看").findOne().click()
            tzUtil.rSleep(10, 11)
            continue
        }

        if (tzPOcr.hasLike(["点击下载", "立即领取", "放弃福利"]).bool()) {
            utils.log("放弃福利")
            tzPOcr.textLike("放弃福利").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["开心收下"]).bool()) {
            utils.log("点击开心收下")
            tzPOcr.textLike("开心收下").findOne().click()
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["恭喜获得奖励", "免费看剧", "立即下载"]).bool()) {
            utils.log("获得奖励")
            tzRoot.auto.tap(0.95, 0.05)
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.hasLike(["查看详情", "反馈", "广告"]).notLike(["奖励已领取"]).bool()) {
            utils.log("跳广告")
            tzRoot.auto.tap(tzPOcr.textLike("告").findOne().center[0], 0.29)
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["恭喜获得奖励", "查看详情", "广告"]).notLike(["奖励已领取"]).bool()) {
            utils.log("恭喜获得奖励，广告任务完成")
            tzRoot.auto.tap(0.93, tzPOcr.textEqual("恭喜获得奖励").findOne().center[1])
            tzUtil.rSleep(3, 5)
            if (tzPOcr.hasLike(["查看详情", "广告"]).notLike(["奖励已领取"]).bool()) {
                utils.log("点击x获得奖励")
                tzRoot.auto.tap(0.93, 0.03)
                log(tap(0.1, tzPOcr.textLike("反馈").findOne().center[1]))
                tzUtil.rSleep(3, 5)
                continue
            }
            continue
        }

        if (tzPOcr.hasLike(["查看详情", "反馈", "广告", "精选推荐"]).notLike(["奖励已领取"]).bool()) {

            utils.log("跳广告")
            tzRoot.auto.tap(0.1, tzPOcr.textLike("反馈").findOne().center[1])
            log(tap(0.1, tzPOcr.textLike("反馈").findOne().center[1]))
            tzUtil.rSleep(3, 5)
            continue
        }

        if (tzPOcr.has(["拿来吧你", "普通领取"]).bool()) {
            utils.log("拿来吧你,开始赚米，等待广告时间6秒")
            tzPOcr.textLike("普通领取").findOne().click()
            tzUtil.rSleep(5, 6)
            continue
        }

        if (tzPOcr.hasLike(["去微信"]).notLike(["恭喜"]).bool()) {
            utils.log("微信小程序任务，跳转微信，等待15秒")
            tzPOcr.textLike("去微信").findOne().click()
            tzUtil.rSleep(15, 17)

            continue
        }

        if (tzPOcr.hasLike(["去微信", "恭喜"]).bool()) {
            utils.log("微信小程序任务完成，领取奖励")
            tzRoot.auto.tap(0.93, 0.03)
            continue
        }

        if (tzPOcr.hasLike(["立即查看", "隐私", "功能"]).bool()) {
            utils.log("广告任务有弹幕，点击XXX")
            tzRoot.auto.tap(0.95, 0.02)
            continue

        }

        if (tzPOcr.hasLike(["应用详情", "立即下载", "功能"]).bool()) {
            utils.log("立即下载")
            tzRoot.auto.tap(0.05, tzPOcr.textLike("应用详情").findOne().center[1])
            continue

        }

        if (tzPOcr.hasLike(["立即获取", "广告"]).bool()) {
            utils.log("招募打字员广告")
            tzRoot.auto.tap(0.93, tzPOcr.textLike("立即获取").findOne().center[1])
            continue
        }

        if (tzPOcr.has(["安全下载", "反馈"]).bool()) {
            utils.log("广告播放完毕，点击X退出")
            tzRoot.auto.tap(0.94, tzPOcr.textLike("反馈").findOne().center[1])
            tzUtil.rSleep(0.1, 0.2)
            tzRoot.auto.tap(0.95, tzPOcr.textLike("反馈").findOne().center[1])
            tzUtil.rSleep(0.1, 0.2)
            tzRoot.auto.tap(0.96, tzPOcr.textLike("反馈").findOne().center[1])
            tzUtil.rSleep(0.1, 0.2)
            tzRoot.auto.tap(0.95, tzPOcr.textLike("反馈").findOne().center[1])
            continue
        }

        if (tzPOcr.has(["抓住奖励机会"]).bool()) {
            utils.log("抓住奖励")
            tzPOcr.textLike("抓住奖励").findOne().click()
            tzUtil.rSleep(3, 6)
            continue
        }

        if (tzPOcr.has(["上划或点击"]).bool()) {
            utils.log("在游戏的首页，点击跳过")
            tzPOcr.textLike("跳过").findOne().click()
            tzUtil.rSleep(3, 6)
            continue
        }

        if (tzPOcr.has(["我要直接拿奖励"]).bool()) {
            utils.log("等待时间结束")
            continue
        }

        if (tzPOcr.hasLike(["反馈", "扭一扭或点击广告", "跳转至详情页或第三方应用"]).bool()) {
            utils.log("游戏中跳出广告")
            tzPOcr.textLike("X").findOne().click()
            continue
        }

        if (tzPOcr.hasLike(["反馈", "点击下载", "点击立即下载"]).bool()) {
            utils.log('广告播放完毕，退出广告')
            tzRoot.auto.tap(0.93, tzPOcr.textEqual("反馈").findOne().center[1])
            continue
        }

        if (tzPOcr.hasLike(["反馈", "赶快下载", "点击立即下载"]).bool()) {
            utils.log('广告播放完毕，退出广告')
            tzRoot.auto.tap(0.95, 0.05)
            continue
        }

        if (tzPOcr.hasLike(["立即下载", "功能", "隐私", "权限"]).notLike(["可直接领奖"]).bool()) {
            utils.log("广告播放完毕，点击X退出")
            tzRoot.auto.tap(0.95, 0.05)
            continue
        }

        if (tzPOcr.hasLike(["恭喜获得奖励", "立即下载", "广告"]).bool()) {
            utils.log("广告播放完毕，点击X退出")
            tzRoot.auto.tap(0.95, 0.05)
            continue
        }
        //游戏玩法，点击生成猪的按钮来生成猪，然后获取奖励
        if (tzPOcr.hasLike(["神猪", "自动排序"]).bool()) {
            log("生成猪")
            for (let i = 0; i < 20; i++) {
                let ratioX = Math.random() * 0.2 + 0.4
                tzRoot.auto.tap(ratioX, tzPOcr.textLike("神猪").findOne().center[1])
                tzUtil.rSleep(0.1, 0.5)
            }
            continue
        }
        time++
        log("计时器" + time)
        tzUtil.rSleep(1, 3)
    }
}

module.exports = { Heqishengcai }