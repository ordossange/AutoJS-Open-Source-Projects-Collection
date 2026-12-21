let yolo = require("./YoloNcnn.js"); //引入yolo模块
let Hid = require("../../hid/hid.js"); //引入hid模块
const hid = new Hid(); //创建hid对象

// // 初始化 HID 设备
// try {
//   hid.envInit().deviceConnect();
//   if (!hid.deviceState()) {
//     toast("HID设备连接失败");
//     exit();
//   }
// } catch (e) {
//   toast("HID设备初始化失败：" + e);
//   exit();
// }

//请求截图
if (!requestScreenCapture()) {
  toast("请求截图失败");
  exit();
}
let className = [
  "关闭",
  "跳过",
  "X",
  "放弃福利",
  "立即下载",
  "下载应用",
  "立即打开",
  "下载领取",
  "立即安装",
  "极速下载",
  "<",
  "下载",
  "官方下载",
  "免费安装",
  "点击安装",
  "点击跳过",
  "立即领取",
  "安全下载",
  "点击广告拿奖励",
  "领取奖励",
  "残忍离开",
  "继续观看",
  "下载游戏",
  "点击下载",
  "一键下载",
  "免费下载",
  "坚持退出",
  "立即关闭",
  "同意",
  "放弃奖励",
]; // 定义需要检测的目标类别
let modelPath = files.path("./模型文件"); // 设置模型文件路径
yolo.initYolo("yolo11", modelPath, className, false); // 初始化YOLO模型，不使用GPU加速

/**
 * 使用 YOLO 模型检测屏幕上的广告关闭按钮或跳过按钮。
 *
 * @function detectAdButtons
 * @returns {Array<Object>} closeBtnInfo - 返回包含检测到的按钮信息的数组。
 * @returns {number} closeBtnInfo[].x - 按钮中心点的 x 坐标。
 * @returns {number} closeBtnInfo[].y - 按钮中心点的 y 坐标。
 * @returns {string} closeBtnInfo[].label - 按钮类型，'close' 表示关闭按钮，'skip' 表示跳过按钮。
 * @returns {number} closeBtnInfo[].prob - 检测置信度，范围为 0 到 1。
 *
 * @example
 * const buttons = detectAdButtons();
 * buttons.forEach(btn => {
 *   console.log(`发现一个${btn.label}按钮，位置在 (${btn.x}, ${btn.y})，置信度为 ${btn.prob}`);
 * });
 */
function detectAdButton() {
  let img = images.captureScreen(); // 获取屏幕截图
  // 使用YOLO模型进行目标检测
  // 参数说明：图片、置信度阈值(0.3)、非极大值抑制阈值(0.45)、输入图片尺寸(640)、模型名称
  let bbox = yolo.detect(img, 0.3, 0.45, 640, "yolo11");

  let closeBtnInfo = []; // 存储检测到的边界框中心点坐标
  if (bbox && bbox.length > 0) {
    for (let i = 0; i < bbox.length; i++) {
      let box = bbox[i];
      // 计算边界框的中心点坐标
      let centerX = (box.x1 + box.x2) / 2;
      let centerY = (box.y1 + box.y2) / 2;
      // 将检测结果添加到数组中
      closeBtnInfo.push({
        x: centerX,
        y: centerY,
        label: box.label,
        prob: box.prob,
      });
    }
  }
  return closeBtnInfo;
}

/**
 * 循环检测广告按钮的函数
 * 多次检测屏幕上的广告按钮，并返回置信度最高的检测结果
 * @param {number} times - 检测次数
 * @returns {Array} closeBtnInfo - 返回置信度最高的按钮信息，数组仅包含一个元素，具有以下属性：
 *   - x: 按钮中心点的x坐标
 *   - y: 按钮中心点的y坐标
 *   - label: 按钮类型（'close'或'skip'）
 *   - prob: 检测的置信度
 */
function circleDetectAdButton(times) {
  let bbox = null;
  let prob = 0; // 记录最高置信度
  let closeBtnInfo = []; // 存储置信度最高的检测结果
  while (times > 0) {
    bbox = detectAdButton(); // 调用检测函数
    if (bbox && bbox.length > 0) {
      // 遍历检测结果，找到置信度最高的对象
      for (let i = 0; i < bbox.length; i++) {
        console.log(bbox[i].prob); // 输出当前检测结果的置信度
        if (bbox[i].prob > prob) {
          prob = bbox[i].prob;
          // 更新最高置信度的检测结果
          closeBtnInfo = [
            {
              x: bbox[i].x,
              y: bbox[i].y,
              label: bbox[i].label,
              prob: bbox[i].prob,
            },
          ];
        }
      }
    }
    times--;
    sleep(200);
  }
  return closeBtnInfo;
}

/**
 * 在指定时间内持续监测并点击广告按钮
 * @param {number} time - 监测持续时间（毫秒）
 * timedDetectAdButton(30000);
 * @returns {boolean} - 执行完成返回true
 */
timedDetectAdButton(30000);
function timedDetectAdButton(time) {
  time = time || 30000; // 默认监测30秒
  let startTime = new Date().getTime();
  while (new Date().getTime() - startTime < time) {
    // 检测广告按钮
    let buttons = circleDetectAdButton(3);
    // 由于 buttons 是数组，需要检查数组长度
    if (buttons && buttons.length > 0) {
      // 获取数组中的第一个按钮对象
      let btn = buttons[0];
      // 随机等待100-500毫秒
      sleep(random(500, 1000));

      // 点击按钮
      // click(btn.x, btn.y);
      hid.mouseClick(btn.x, btn.y, 300);
      console.log(btn);
      console.log(
        `点击了一个${btn.label}按钮，位置在 (${btn.x}, ${btn.y})，置信度为 ${btn.prob}`
      );
      // 短暂等待后继续检测
      sleep(500);
    }
    // 每次检测间隔100ms
    sleep(100);
  }
  return true;
}
