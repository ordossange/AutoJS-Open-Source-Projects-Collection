// 创建截图监听器
events.broadcast.on("screenshot_request", function (data) {
    let uuid = data.uuid;
    let savePath = "/sdcard/screenshots/" + uuid + ".png";

    log("📥 收到截图请求 UUID: " + uuid);

    // 保证文件夹存在
    files.ensureDir(savePath);

    let img = captureScreen();
    if (img) {
        images.save(img, savePath);
        log("✅ 截图保存成功: " + savePath);
        img.recycle();
    } else {
        log("❌ 截图失败");
    }
});

// 启用截屏权限（运行此脚本需要手动授权）
if (!requestScreenCapture()) {
    toastLog("❌ 请求截图权限失败");
    exit();
}

toastLog("📡 截图引擎监听中...");
setInterval(() => { }, 1000); // 保持运行
