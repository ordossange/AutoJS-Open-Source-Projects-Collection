// 目标包名
let targetPackage = "shangjin.jzhc.app";

// 获取 PackageManager 和 ApplicationInfo
let pm = context.getPackageManager();
let appInfo = pm.getApplicationInfo(targetPackage, 0);

// 获取 APK 的路径（base.apk 路径）
let apkPath = appInfo.sourceDir;
log("APK路径: " + apkPath);

// 设置导出目标路径
let exportPath = "/sdcard/" + targetPackage + ".apk";

// 文件复制函数
function copyFile(src, dest) {
    let fis = new java.io.FileInputStream(src);
    let fos = new java.io.FileOutputStream(dest);
    let buffer = java.lang.reflect.Array.newInstance(java.lang.Byte.TYPE, 1024);
    let length;
    while ((length = fis.read(buffer)) > 0) {
        fos.write(buffer, 0, length);
    }
    fis.close();
    fos.close();
}

try {
    copyFile(apkPath, exportPath);
    toast("提取成功，保存于：" + exportPath);
    log("提取成功！");
} catch (e) {
    toast("提取失败：" + e);
    log("错误：" + e);
}


