// =============================================================
// 示例：文件/设备操作（兼容 AutoX 风格）
// =============================================================

// 1) 设备信息
console.log('设备:', device.info());
console.log('屏幕:', device.width(), 'x', device.height());
console.log('电量:', device.battery(), '%');
console.log('充电中:', device.isCharging());
console.log('网络:', device.networkType(), '可用:', device.isNetworkAvailable());

// 2) 文件操作
console.log('脚本基目录:', files.cwd());
console.log('SD 路径:', files.sdcard());
console.log('SD 可写:', files.canWrite());

const testFile = files.join(files.cwd(), 'demo.txt');
files.write(testFile, 'hello, 你好\n');
files.append(testFile, 'second line 第二行\n');
console.log('内容:', files.read(testFile));
console.log('大小:', files.size(testFile), 'bytes');
console.log('列表:', files.list(files.cwd()));

// 3) 截屏（无 root 走 MediaProjection）
const shot = images.captureScreen();
console.log('截图:', shot, '大小:', files.size(shot));

// 4) 屏幕常亮
device.keepScreenOn();
sleep(3000);
device.cancelKeepScreenOn();
