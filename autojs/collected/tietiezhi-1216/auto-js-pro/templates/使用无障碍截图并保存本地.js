// 启动无障碍服务
auto.waitFor();

// 使用无障碍截图
let img = $automator.takeScreenshot();
if (!img) {
    toast("无障碍截图失败");
    exit();
}

// 保存到本地（确保你有文件写入权限）
let filePath = "/sdcard/1111.png";
images.save(img, filePath);

// 释放图片资源
img.recycle();

toast("截图已保存到: " + filePath);



