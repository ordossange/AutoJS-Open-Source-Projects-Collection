// /* ********************************************** 脚本配置 ********************************************** */

// /* ********************************************** 系统初始 ********************************************** */
// let { tzUtil } = require("../dev/tietiezhi")
// /* ********************************************** 脚本变量 ********************************************** */
// let userIsLogin = false
// let width = device.width
// let height = device.height
// /* ********************************************** 内置变量 ********************************************** */

// /* ********************************************** 内置方法 ********************************************** */

// /* 计算百分比在屏幕宽度上的像素数量 */
// const _x = (x) => ~~(x * width)
// /* 计算百分比在屏幕高度上的像素数量 */
// const _y = (y) => ~~(y * width)
// /* 判断是否在抖音中 */
// const _in = () => currentPackage() === "com.ss.android.ugc.aweme"
// /* ********************************************** 脚本内容 ********************************************** */

// const main = () => {
//     enableAccessibilityService()

//     while (true) {
//         /* 不在抖音界面打开抖音 */
//         if (currentPackage() !== "com.ss.android.ugc.aweme") {
//             log('【应用】不在抖音界面，打开抖音 APP ！')
//             launchPackage("com.ss.android.ugc.aweme")
//             tzUtil.rSleep(3, 5)
//             continue
//         }

//         /* 在抖音界面判断用户是否登录 */
//         if (!userIsLogin && _in() && text("text").exists()) {
//             log('【登陆】检测用户没有登录，退出养号脚本！')
//             tzUtil.rSleep(3, 5)
//             break
//         }
//         /* 在我的页面检测是否已经登录 */
//         if (!userIsLogin && _in() && text("编辑主页").exists()) {
//             log('【登陆】检测到用户已经登录，返回首页！')
//             userIsLogin = true
//             desc("首页，按钮").text("首页").findOne().parent().parent().parent().parent().parent().click()
//             tzUtil.rSleep(3, 5)
//             continue
//         }
//         /* 在抖音界面判断用户是否登录 */
//         if (!userIsLogin && _in() && desc("我，按钮").text("我").exists()) {
//             log('【登陆】检测用户是否登录，点击我！')
//             desc("我，按钮").text("我").findOne().parent().parent().parent().parent().parent().click()
//             tzUtil.rSleep(3, 5)
//             continue
//         }
//         /* 用户没有登录时候的卡点 */
//         if (!userIsLogin) {
//             log('【登录】用户未登录卡点！')
//             tzUtil.rSleep(3, 5)
//             continue
//         }

//         /* 在首页进行刷抖音 */
//         if (_in() && tzUtil.probability(0.8) && desc("搜索").boundsContains(_x(0.9), _y(0), _x(1), _y(0.1)).exists()) {
//             log("【流程】用户进入刷抖音流程中，概率进行点赞、评论、收藏等操作，观看随机时间！")

//             if (tzUtil.probability(1)) {
//                 log("【-】点赞视频！")
//                 descStartsWith("未点赞，").findOne().click()
//             }
//             if (tzUtil.probability(1)) {
//                 log("【-】评论视频！")
//                 id("comment_container").findOne().click()
//                 tzUtil.rSleep(3, 5)
//                 text("善语结善缘，恶言伤人心").findOne().click()
//                 tzUtil.rSleep(3, 5)
//                 text("善语结善缘，恶言伤人心").findOne().setText("自动化抖音测试！")
//                 tzUtil.rSleep(3, 5)
//                 text("发送").findOne().parent().click()
//                 tzUtil.rSleep(3, 5)
//                 back()
//             }
//             if (tzUtil.probability(1)) {
//                 log("【-】收藏视频！")
//                 descStartsWith("未选中，").findOne().click()
//             }

//             tzUtil.rSleep(3, 5)
//             continue
//         }

//         log("【卡屏】")
//         tzUtil.rSleep(5, 10)
//     }
// }

// main()