//请求截图
if (!requestScreenCapture()) {
  toast("请求截图失败");
  exit();
}
const customize = require("../图色文字");
let yolo = require("./YoloNcnn.js"); //引入yolo模块
let modelPath = files.path("./模型文件"); // 设置模型文件路径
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
yolo.initYolo("yolo11", modelPath, className, false); // 初始化YOLO模型，不使用GPU加速
for (let i = 0; i < 2; i++) {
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
  console.log(closeBtnInfo);
}
// console.log(customize.findWords(0, 0, device.width, device.height));
// console.log(customize.findWordsappoint("我是小曲库", 0, 0, device.width, device.height));
