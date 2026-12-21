var root_tools = require("../modules/tools_v_rootkit");
var RootUiSelector = root_tools.RootUiSelector;
var uiSelectorUtils = root_tools.uiSelectorUtils;
var advertisementUtils = root_tools.advertisementUtils;
var utils = root_tools.utils;
var ocr = root_tools.ocr;


var Lilboo = root_tools.Lilboo;

var lilboo = new Lilboo({ APP_PACKAGE_NAME: 'com.hndk.cydd' })



while (true) {
    if (utils.isInAdPage()) {
        log('当前在广告页');
        lilboo.adHandle();
    }
    sleep(1000);
}

// ================ 使用示例 ================
// // 示例：检查微信是否安装
// log("微信是否安装：", utils.isAppInstalled("com.tencent.mm"));
// // 示例：判断当前是否在微信内
// log("是否在微信内：", utils.isInApp("com.tencent.mm"));
// //是否安装抖音
// log("抖音是否安装：", utils.isAppInstalled("com.ss.android.ugc.aweme"));

// log("当前活动的应用包名：", utils.getActivityApp());

// // 示例：检测广告页（需要维护广告Activity列表）
// log("是否在广告页：", utils.isInAdPage());

// 示例：卸载抖音（谨慎操作！）
// log("卸载结果：", utils.uninstallApp("com.ss.android.ugc.aweme"));

//安装应用文件夹下的所有apk文件
// let dirPath = "com.qiugan.android.gdqqv8";
// utils.installApkFile(dirPath);

//杀死应用
// let res = utils.killPackage('com.reelshort.gotying.zyqk');
// log("杀死应用结果：", res);

//杀死所有应用(已排除豆豆把钉子，autojs)
// let res = utils.killAllPackage();
// log("杀死所有应用结果：", res);

// // // 示例：点击屏幕中心（需根据分辨率调整）
// utils.rootTap(device.width / 2, device.height / 2.2);
// // // 示例：向下滑动
// utils.rootSwipe(device.width / 2, device.height / 4, device.width / 2, device.height / 2, 1000); // 向下滑动

//截图
// res = utils.screenshots()
// log("截图结果：", res)
// // let ocr = $ocr.create({});
// // let ocr_example = ocr.detect(res);
// // log("ocr结果：", ocr_example)
// // res.recycle()


// // 调用查找元素
// let rootUiSelector = new RootUiSelector();
// while (true) {
//     //会实时获取新页面节点
//     let sendButton = rootUiSelector.text("MT管理器").findOne();
//     log('sendButton',sendButton)
//     // 调用点击元素
//     if (sendButton) {
//         // sendButton.click(); // 点击元素
//     }
// }


//缓存节点  加上copy()就是缓存节点
// let cache = new RootUiSelector().copy();
// //取查找到的第一个
// let cacheSendButton = cache.text("超级用户列表").findOne();
// log('cache',cacheSendButton)

// cacheSendButton = cache.text("MT管理器").findList();
// log('cache',cacheSendButton)


//应用商店执行APP安装 (必须先跳到应用商店再执行该方法,如果已安装的话会直接打开该APP)
// uiSelectorUtils.appStoreInstall();




// let uiSelector = new RootUiSelector().copy();
// let uuuu = uiSelector.id('com.xiaomi.market:id/detail_action_container').findOne();
// log('uuuu',uuuu);
// uuuu.click();
// let close = uiSelector.id('com.theater.short.gold:id/ksad_kwad_web_navi_close').findOne();
// log('close',close);
// close.click();
// sleep(1000); 
// let 残忍离开 = uiSelector.id('com.theater.short.gold:id/ksad_web_exit_intercept_negative_btn').findOne();
// log('残忍离开',残忍离开);
// 残忍离开.click();

// uiSelector.id('com.theater.short.gold:id/ksad_kwad_web_navi_close').findOne();

//宝箱任务
// let 开宝箱得金条 = cache.id('com.theater.short.gold:id/tv_box_content').findOne();
// log('开宝箱得金条',开宝箱得金条);
// 开宝箱得金条.click();

// let 立即领取 = cache.id('com.theater.short.gold:id/root').findOne();
// log('立即领取',立即领取);
// 立即领取.click();


//领现金
// let 领现金 = cache.id('com.theater.short.gold:id/tv_hint').findOne();
// log('领现金',领现金);
// 领现金.click();



// let 领现金 = cache.id('com.theater.short.gold:id/iv_tab_home').findList();
// log('领现金',领现金);
// 领现金[0].click();







// function calculatePosition(text, substring, totalLength) {
//     const charCount = [...text].length; // 支持多字节字符
//     const unit = totalLength / charCount;

//     const startIndex = text.indexOf(substring);
//     if (startIndex === -1) return -1;

//     const subLength = substring.length;
//     console.log('startIndex',startIndex,'subLength',subLength,'Math.floor(subLength / 2)',Math.floor(subLength / 2))
//     const middleIndex = startIndex + Math.floor(subLength / 2);
//     return Math.round(middleIndex * unit);
// }

// // 示例用法
// const text = "我是真的很喜欢你";
// console.log(calculatePosition(text, "我", 80));    // 输出 5
// console.log(calculatePosition(text, "喜欢", 80)); // 输出 60




// advertisementUtils.yoloClickFirst( 'hand', ['手']);
// advertisementUtils.yoloClickFirst( '2', ['X']);


utils.rootKeyevent(4);
