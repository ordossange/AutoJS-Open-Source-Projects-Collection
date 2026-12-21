var tools = require("../modules/dev/zsc");


var rootUtils = tools.root;


// var UiPoco = rootUtils.UiPoco;

// var devicesInfo = tools.root.devicesInfo
//
// var RootUiSelector = tools.root.RootUiSelector;


// let res1 = rootUtils.executeRootCommand('dumpsys package com.netease.open.pocoservice')


// let startData = new Date().getTime();

// rootUtils.executeRootCommand('adb forward --remove tcp:10080');
// rootUtils.executeRootCommand('adb forward --remove tcp:10081');
// rootUtils.executeRootCommand('adb shell am force-stop com.netease.open.pocoservice');
// rootUtils.executeRootCommand("adb shell su -c 'ps | grep poco | awk \"{print $2}\" | xargs kill -9'");
//
// rootUtils.executeRootCommand('adb forward --no-rebind tcp:10080 tcp:10080');
// rootUtils.executeRootCommand('adb forward --no-rebind tcp:10081 tcp:10081');
// rootUtils.executeRootCommand('am start -n com.netease.open.pocoservice/.TestActivity');
//
// sleep(1000); // 建议插入延迟，等待 Activity 启动
//
// // 建议后台执行或用 try-catch 包裹处理卡住问题
// rootUtils.executeRootCommand(
// "am instrument -e class com.netease.open.pocoservice.InstrumentedTestAsLauncher com.netease.open.pocoservice/androidx.test.runner.AndroidJUnitRunner > /dev/null 2>&1 &"
// );
// console.log('已启动 instrumentation 测试');


// startPoco();
//启动poco服务
// threads.start(startPoco);





// let one  = new UiPoco().text("懂车帝").findOne().click();


// console.log('xxxx')


// let activityApp = rootUtils.getActivityApp();
// console.log('activityApp', activityApp)
//
// let isIn = rootUtils.isInAdPage();
// console.log('isIn', isIn);


// let pocoInfo = new UiPoco().text("微信").findOne();
// console.log('pocoInfo：',pocoInfo)
//
// pocoInfo.click();

// let pram ={
//     "model": "Pixel 99"
// }
// devicesInfo.updDevicesInfo(pram);


// 全屏
rootUtils.switchFullScreen(true);
// 导航键
// rootUtils.switchFullScreen(false);