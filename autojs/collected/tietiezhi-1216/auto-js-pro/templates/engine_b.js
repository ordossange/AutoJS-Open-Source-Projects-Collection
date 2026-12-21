// 工具函数：生成 UUID v4
function uuidv4() {
    return java.util.UUID.randomUUID().toString();
}

// 等待指定文件生成
function waitForFile(path) {
    let start = new Date().getTime();
    while (new Date().getTime() - start < 5000) {
        if (files.exists(path)) return true;
        sleep(200);
    }
    return false;
}

// 发出截图请求并等待文件生成
function requestScreenshotByUUID() {
    let uuid = uuidv4();
    let filePath = "/sdcard/screenshots/" + uuid + ".png";

    toastLog("📤 请求截图，UUID: " + uuid);
    events.broadcast.emit("screenshot_request", { uuid: uuid });

    if (waitForFile(filePath, 5000)) {
        toastLog("✅ 截图完成，文件已生成: " + filePath);
        return images.read(filePath); // 返回 image 对象
    } else {
        toastLog("❌ 超时未收到截图文件");
        return null;
    }
}

// 执行多次截图请求
for (let i = 0; i < 3; i++) {
    log("第 " + (i + 1) + " 次截图请求");
    let img = requestScreenshotByUUID();
    if (img) {
        log("截图成功，宽: " + img.getWidth());
        files.remove("/sdcard/screenshots/" + img.getWidth() + ".png"); // 保存并删除旧文件
        img.recycle(); // 用完记得释放
    }
    sleep(1000);
}
