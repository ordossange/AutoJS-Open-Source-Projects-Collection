/***
 * 作者: 道无涯i，脚本定制联系：daowuya02
 * 日期: 2024-10-1 15:21:29
 * 描述: 实时截屏进行OCR识别代码示例
 * 必填参数：confidence，识别置信度
 * 注意：使用下面代码前，请在根目录创建drawFloaty.js，并将文章文末的【附录：drawFloaty.js】内容黏贴并保存
 */

// 加载插件，只需要加载一次
var ppOCR = $plugins.load("com.daowuya.ppocrv3");
// 是否加载PP-OCRv3-tiny量化模型，true为加载；否则默认加载PP-OCRv3模型
var tiny = false;
//初始化，加载模型，只需要加载一次
ppOCR.init(tiny);

// 绘制初始化
var drawFloaty = require("./drawFloaty.js");
drawFloaty.init({
  statusBarHeight: drawFloaty.getStatusBarHeight(),
});

var capture = null;
events.on("exit", function () {
  //脚本退出或者不需要识别时调用，卸载模型，释放内存
  ppOCR.exit();
  if (capture) {
    capture.recycle();
  }
});
requestScreenCapture();
sleep(1000);

var confidence = 0.3;
var range = []; // 识别的范围(相对于传入的图片)，[x1, y1, x2, y2]，空数组则代表全图识别
var scale = 1; // 图片宽高放大倍数，1代表不放大，小于1默认为1
while (true) {
  capture = images.captureScreen();
  // // 如果需要裁剪的话
  // capture = images.clip(capture, left, top, w, h);
  var result = ppOCR.ocr(capture.bitmap, confidence, range, scale);
  var bbox = [];
  for (let i = 0; i < result.length; i++) {
    bbox.push({
      region: result[i].region,
      text: result[i].text,
    });
  }
  drawFloaty.draw(bbox, 2500);
  console.log(`\n本次共识别到${result.length}个结果`);
  capture.recycle();
  capture = null;
  sleep(5000);
}
