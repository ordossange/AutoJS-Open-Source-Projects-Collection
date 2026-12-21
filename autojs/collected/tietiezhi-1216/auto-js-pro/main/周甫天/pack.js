// log(getPackageName("UC浏览器"))
// log(getPackageName("百度极速版"))
// log(getPackageName("悟空浏览器"))
// log(getPackageName("抖音商城"))
// log(getPackageName("盛读"))
// log(getPackageName("浩看免费小说"))
// log(getPackageName("枫以视频"))
// log(getPackageName("快音"))
// log(getPackageName("中青看点"))
// log(getPackageName("有柿"))
// log(getPackageName("速看短剧"))
// log(getPackageName("喜马拉雅极速版"))
// log(getPackageName("米读极速版"))
// log(getPackageName("蛋花免费小说"))
// log(getPackageName("速读免费小说"))
// log(getPackageName("常读免费小说"))
// log(getPackageName("奇迹免费小说"))
// log(getPackageName("豆豆拔钉子"))
// log(getPackageName("趣看宝盒"))
// log(getPackageName("趣看光影"))
// log(getPackageName("抖音"))
// log(getPackageName("快手"))
// log(getPackageName("快手极速版"))


requestScreenCapture(false);
// sleep(2000)
// log(images.toBase64(captureScreen()))
// while (true) {
//     let redPacket = images.findMultiColors(captureScreen(), "#f8d69b",[[-16,-19,"#fc3e48"],[-1,-19,"#fe3e4d"],[14,-19,"#ff394e"],[30,-17,"#f8364a"],[-19,-5,"#fc5446"],[-2,-6,"#fff0dd"],[10,-5,"#ffe9d1"],[20,-3,"#f6d5a7"],[-17,19,"#fd4246"],[9,20,"#f35b3a"],[32,22,"#fa3951"],[-10,37,"#fd3243"],[32,35,"#fc3853"]], { threshold: [26] })
//     || images.findMultiColors(captureScreen(), "#fa9540",[[-11,-11,"#ff3a44"],[-3,-11,"#fc3f4d"],[13,-11,"#fe304f"],[-12,-5,"#fa524a"],[-5,-5,"#ffeac6"],[5,-3,"#fef7e4"],[15,-3,"#fc4c4f"],[-14,7,"#f93e42"],[1,9,"#ffc180"],[14,9,"#ff2f4a"],[-10,19,"#ff3241"]], { threshold: [26] })

//     redPacket ? log(redPacket.x, redPacket.y, "找到了") : log("没找到")
//     sleep(1000)
// }

// let homeLen = CONFIG.HOME_ELEMENT.filter(w => result.some(r => r.text.includes(w))).length;
// let redPacket = images.findMultiColors(captureScreen(), "#ffe8be", [[22, 2, "#ffd990"], [41, 4, "#ffedbf"], [56, 1, "#ffebc7"], [25, -26, "#ff3b71"], [26, -3, "#ffeeca"], [28, 11, "#ffc970"], [28, 34, "#ff4a6e"], [53, -21, "#ff3367"], [33, -1, "#ffecc5"], [21, 8, "#ffd383"], [8, 30, "#ff5672"], [6, -21, "#ff4a72"], [17, -4, "#fff1c8"], [31, 9, "#ffcc73"], [52, 35, "#ff325c"]], { threshold: [52] })
// let makeMoney = lilboo.ocrWord("赚钱", true, [0, device.height * 0.9, device.width, device.height * 0.1], result);
// if (homeLen >= 6 && (redPacket || makeMoney)) {
//   let x = redPacket ? redPacket.x : makeMoney.x;
//   let y = redPacket ? redPacket.y : makeMoney.y;
//   lilboo.click(x, y);
//   continue;
// }
// let ocr = $ocr.create()
function getOcr(region) {
    let result = ocr.detect(captureScreen(), { region: region = region || [0, 0, device.width, device.height] });
    // ocr.release();
    return result;
}

var ppocr = $plugins.load("com.daowuya.ppocrv3");
ppocr.init(false);
function ppOcr(region) {
    let start = new Date();
    var result = ppocr.ocr(captureScreen().bitmap, 0.3, region = region || [0, 0, device.width, device.height], 1);
    log("ppocr识别耗时：" + (new Date() - start) + "ms")
    // ppocr.exit();

    return result;
}

// let result = ppocr()
// result.forEach(item => {
//     log(item.text)
// })
let i = 0;
while (true) {
    i++;
    log("第" + i + "次ocr识别")
    let result = ppOcr()
    // sleep(1000)
}