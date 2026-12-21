var { utils, storage, tzRoot, tzUtil, Hid, Yolo, tzUiSelector, tzPOcr } = require("../modules/dev/tietiezhi");

console.log(tzRoot.currentActivity())

// $images.requestScreenCapture()

// sleep(5000)

// let img = $images.captureScreen()


// $images.save(img, `/sdcard/1111.png`)

// function longPressInput(x, y, duration) {
//     shell(`input swipe ${x} ${y} ${x} ${y} ${duration}`, true);
// }
// longPressInput($device.width / 2, 150, 5000)
// let res = $shell("su -c 'pm dump com.ws.auto | grep AccessibilityService'", true)
// log(res)
// let packageName = context.getPackageName()
// $shell(`su -c 'settings put secure enabled_accessibility_services ${packageName}/${packageName === 'org.autojs.autojspro' ? 'com.stardust.autojs.core.accessibility.AccessibilityService' : '.AccessibilityService'}'`, true)
// $shell("su -c 'settings put secure accessibility_enabled 1'")
// // sleep(5000)
// // auto.service && auto.service.disableSelf();

// console.log(currentPackage())

// // tzRoot.auto.key("30万以下的电车")
// // shell(`input text '30wanyixiadedianche'`, true)
// // tzUtil.rSleep(1, 3)
// // tzUiSelector.id("kbd").findOne().click()

// // let path = `${files.cwd()}/xml/${Date.now()}.xml`;
// // files.createWithDirs(path);
// // let res = shell(`su -c "uiautomator dump ${path}"`, true);
// // console.log(res)
// // console.log("content", $files.read(path))

// // let count = 1
// // let times = 0
// // while (true) {
// //     if (random() < 0.01) {
// //         times++
// //         console.log(`触发，概率为 ${((times / count) * 100).toFixed(2)} %, 触发次数 ${times}, 执行次数 ${count}`)
// //     }
// //     count++
// // }
