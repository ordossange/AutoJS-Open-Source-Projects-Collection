// =============================================================
// 示例：图色 - 找色/找图
// 适合用作功能验证脚本：截屏 -> 找色 -> 找图
// =============================================================

// 1) 截屏（首次会触发系统截屏授权；之后无需再次授权）
const shot = images.captureScreen();
console.log('截图已保存:', shot);

// 2) 在截图中找红色（#FF0000），允许 4 个像素的颜色偏差
const red = images.findColor(shot, '#FF0000', 4);
console.log('找到红色坐标:', red);

// 3) 在指定区域里精确找色（容差 0）
const exact = images.findColorEquals(shot, '#00FF00', 100, 100, 300, 300);
console.log('区域精确找色:', exact);

// 4) 找色，返回所有匹配点
const points = images.findAllPointsForColor(shot, '#0000FF', 4);
console.log('所有蓝色点:', points.length, '个');

// 5) 多点找色（以 first 颜色点为基准，向 (dx,dy) 偏移位置必须出现指定颜色）
const multi = images.findMultiColors(
    shot,
    '#FFFFFF',
    [
        [10, 0, '#000000'],
        [20, 0, '#000000'],
    ],
    4
);
console.log('多点找色命中:', multi);

// 6) 模板匹配 - 在 screen 中查找 tpl 图（阈值越低越严格）
//    请先准备 tpl.png（与 screen 同分辨率下裁剪出的小图标）
// const pos = images.findImage(shot, '/sdcard/tpl.png', 0.85);
// console.log('模板命中:', pos);

// 7) 颜色工具
const parsed = colors.parse('#FF8800');
console.log('解析颜色:', parsed, '= R:' + colors.red(parsed), 'G:' + colors.green(parsed), 'B:' + colors.blue(parsed));
console.log('颜色相似(算法 diff):', colors.isSimilar(0xFF0000, 0xFF0001, 4));
console.log('颜色相似(算法 rgb):', colors.isSimilar(0xFF0000, 0xEE0000, 20, 'rgb'));
