importClass(android.graphics.Bitmap);
importClass(android.graphics.Paint);
importClass(android.graphics.Color);
importClass(android.app.WallpaperManager);

// 用别名方式导入 Canvas（不要用 importClass）
let Canvas_ = android.graphics.Canvas;

requestScreenCapture()
sleep(5000)


auto.waitFor()

// 全局变量
const width = device.width;
const height = device.height;
const wm = WallpaperManager.getInstance(context);

// 创建复用 Bitmap 和 Canvas
let bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
let canvas = new Canvas_(bitmap);
let paint = new Paint();

// 主逻辑（颜色步长可以调整控制组合数量）
const step = 15; // 建议：15太多，组合爆炸，可从64开始调试
for (let r = 0; r <= 255; r += step) {
  for (let g = 0; g <= 255; g += step) {
    for (let b = 0; b <= 255; b += step) {
      home()
      setSolidColorWallpaper(r, g, b);
      sleep(3000); // 等壁纸生效

      recents();
      sleep(3000); // 等多任务窗口动画完成

      captureAndSave(`${r}_${g}_${b}.jpg`);
      sleep(3000);
    }
  }
}

function setSolidColorWallpaper(r, g, b) {
  paint.setColor(Color.rgb(r, g, b));
  canvas.drawRect(0, 0, width, height, paint);
  try {
    wm.setBitmap(bitmap);
    log(`设置壁纸: rgb(${r},${g},${b})`);
  } catch (e) {
    log("设置壁纸失败: " + e);
  }
}

function captureAndSave(filename) {
  let img = captureScreen();
  let path = `/sdcard/ColorWallpapers/${filename}`;
  files.ensureDir(path);
  images.save(img, path);
  log("截图已保存: " + path);
}