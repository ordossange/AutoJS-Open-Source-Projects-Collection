requestScreenCapture();
sleep(1000);

// 截图
let img = captureScreen();
toast("已截图");

// 设置保存路径（确保目录存在或 Auto.js 有写入权限）
let filePath = "/sdcard/Download/screenshot_" + new Date().getTime() + ".png";

// 保存图片
let result = images.save(img, filePath, "png");

if (result) {
  toast("截图已保存：" + filePath);
  log("图片保存成功：" + filePath);
} else {
  toast("保存失败！");
}

// 回收图片资源
img.recycle();
