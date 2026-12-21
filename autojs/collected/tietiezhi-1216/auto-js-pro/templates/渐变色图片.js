importClass(android.graphics.Bitmap);
importClass(android.graphics.Paint);
importClass(android.graphics.Shader);
importClass(android.graphics.LinearGradient);
importClass(android.app.WallpaperManager);

let Canvas_ = android.graphics.Canvas;

requestScreenCapture();
sleep(1500);
auto.waitFor();

const width = device.width;
const height = device.height;
const wm = WallpaperManager.getInstance(context);

let bitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
let canvas = new Canvas_(bitmap);
let paint = new Paint();

const saveDir = "/sdcard/ColorWallpapers/";
files.ensureDir(saveDir);

// 主循环生成 10000 张图片
for (let i = 1; i <= 10000; i++) {
    let fromColor = getRandomColor();
    let toColor = getRandomColor();

    let dir = getRandomDirection(); // ← 加入随机渐变方向支持
    drawGradient(fromColor, toColor, dir);

    try {
        wm.setBitmap(bitmap);
        log(`✅ 设置壁纸: ${fromColor} → ${toColor} [${dir.name}]`);
    } catch (e) {
        log("❌ 设置壁纸失败：" + e);
    }

    sleep(500);

    let img = captureScreen();
    let fileName = `grad_${i.toString().padStart(5, "0")}_${fromColor}_${toColor}.png`;
    images.save(img, saveDir + fileName);
    log("📷 截图保存: " + fileName);

    sleep(500);
}

function drawGradient(colorStart, colorEnd, dir) {
    try {
        let color1 = colors.parseColor(colorStart); // ✅ 使用 Auto.js 提供的 colors.parseColor()
        let color2 = colors.parseColor(colorEnd);

        let shader = new LinearGradient(
            dir.x0, dir.y0, dir.x1, dir.y1,
            color1, color2,
            Shader.TileMode.CLAMP
        );

        paint.setShader(shader);
        canvas.drawRect(0, 0, width, height, paint);
        paint.setShader(null);
    } catch (e) {
        log(`🎨 渐变绘制错误: ${colorStart} → ${colorEnd}`);
        log(e);
    }
}

function getRandomDirection() {
    let dirs = [
        { name: "左→右", x0: 0, y0: 0, x1: width, y1: 0 },
        { name: "上→下", x0: 0, y0: 0, x1: 0, y1: height },
        { name: "左上→右下", x0: 0, y0: 0, x1: width, y1: height },
        { name: "右上→左下", x0: width, y0: 0, x1: 0, y1: height }
    ];
    return dirs[randomInt(0, dirs.length - 1)];
}

function getRandomColor() {
    let r = randomInt(0, 255);
    let g = randomInt(0, 255);
    let b = randomInt(0, 255);
    return rgbToHex(r, g, b);
}

function rgbToHex(r, g, b) {
    return "#" + toHex(r) + toHex(g) + toHex(b);
}

function toHex(n) {
    let hex = n.toString(16);
    return hex.length === 1 ? "0" + hex : hex;
}

function randomInt(min, max) {
    return Math.floor(Math.random() * (max - min + 1)) + min;
}
