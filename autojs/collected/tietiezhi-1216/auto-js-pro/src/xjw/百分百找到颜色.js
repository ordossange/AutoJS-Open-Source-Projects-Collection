requestScreenCapture();

sleep(1000);

let img = captureScreen();
toast("已截图");

// 查找目标颜色（纯白色）

let point = images.findColor(img, "#45B97C", {
  threshold: 0, // 完全匹配
});

if (point) {
  toast("找到了颜色: " + point);
  console.log("找到颜色坐标: ", point.x, point.y);

  // 显示标记框
  showRect(point.x, point.y, 50, 50); // 显示一个50x50的方框
} else {
  toast("没有找到目标颜色");
}

// 回收图片资源
img.recycle();

// 获取状态栏高度
function getStatusBarHeight() {
  let res = context.getResources().getIdentifier("status_bar_height", "dimen", "android");
  return res > 0 ? context.getResources().getDimensionPixelSize(res) : 0;
}

// ===== 显示框函数 =====
function showRect(x, y, w, h) {
  let window = floaty.rawWindow(<canvas id="canvas" layout_width="match_parent" layout_height="match_parent" />);

  window.setSize(device.width, device.height);
  window.setTouchable(false); // 不可触碰

  let statusBarHeight = getStatusBarHeight();

  window.canvas.on("draw", function (canvas) {
    let paint = new Paint();
    paint.setAntiAlias(true);
    paint.setStyle(Paint.Style.STROKE); // 画线模式
    paint.setStrokeWidth(5);
    paint.setColor(colors.RED);
    console.log(statusBarHeight);

    // 画一个矩形框
    canvas.drawRect(x, y - statusBarHeight, x + w, y - statusBarHeight + h, paint);
  });

  // 定时3秒后移除窗口
  setTimeout(() => {
    window.close();
  }, 5000);
}
