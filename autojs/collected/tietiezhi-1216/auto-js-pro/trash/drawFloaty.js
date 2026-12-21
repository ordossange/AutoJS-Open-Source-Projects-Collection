let drawFloaty = {
  instance: null,
  toDraw: [],
  option: {
    statusBarHeight: 0,
  },

  getStatusBarHeight() {
    let resources = context.getResources();
    let resourceId = resources.getIdentifier(
      "status_bar_height",
      "dimen",
      "android"
    );
    let height = resources.getDimensionPixelSize(resourceId);
    return height;
  },
  init(option) {
    if (!!this.instance) return;
    this.option.statusBarHeight = option.statusBarHeight || 0;

    this.instance = floaty.rawWindow(
      <frame id="frame">
        <canvas id="board" />
      </frame>
    );

    ui.run(() => {
      this.instance.frame.getRootView().getLayoutParams().alpha = 0.8; // alpha设置0.8，在安卓12以上实现悬浮窗穿透
      this.instance.setTouchable(false);
      this.instance.setSize(-1, -1);
    });

    // 绘制区域 描边
    let paintRect = new Paint();
    paintRect.setStyle(Paint.Style.STROKE); // 设置画笔样式，描边
    paintRect.setAntiAlias(false); // 设置是否开启抗锯齿，一般在绘制棱角分明的图形比如矩形，位图时不需要开启
    paintRect.setFilterBitmap(true); // 对位图进行滤波处理，如果该项设置为 true，则图像在动画进行中会滤掉对 Bitmap 图像的优化操作，加快显示
    paintRect.setStrokeWidth(10); // 设置画笔宽度
    paintRect.setARGB(204, 255, 48, 48); // 设置画笔透明度和颜色

    // 绘制区域 填充内部和描边
    let paintRect2 = new Paint();
    paintRect2.setStyle(Paint.Style.FILL_AND_STROKE); // 设置画笔样式，填充内部和描边
    paintRect2.setAntiAlias(false); // 设置是否开启抗锯齿，一般在绘制棱角分明的图形比如矩形，位图时不需要开启
    paintRect2.setFilterBitmap(true); // 对位图进行滤波处理，如果该项设置为 true，则图像在动画进行中会滤掉对 Bitmap 图像的优化操作，加快显示
    paintRect2.setStrokeWidth(10); // 设置画笔宽度
    paintRect2.setARGB(204, 255, 48, 48); // 设置画笔透明度和颜色

    // 绘制文字 填充内部
    let paintText = new Paint();
    paintText.setStyle(Paint.Style.FILL); // 设置画笔样式，填充内部
    paintText.setAntiAlias(true); // 设置是否开启抗锯齿，一般在绘制棱角分明的图形比如矩形，位图时不需要开启
    paintText.setFilterBitmap(true); // 对位图进行滤波处理，如果该项设置为 true，则图像在动画进行中会滤掉对 Bitmap 图像的优化操作，加快显示
    paintText.setFakeBoldText(false); // 模拟实现粗体文字，设置在小字体上效果会非常差
    paintText.setTextSize(32); // 设置字体大小，必须大于0
    paintText.setARGB(255, 255, 255, 255); // 设置画笔透明度和颜色

    // 参数为 LAYER_TYPE_SOFTWARE 时，使用软件来绘制 View Layer，绘制到一个 Bitmap，并顺便关闭硬件加速；
    // 参数为 LAYER_TYPE_HARDWARE 时，使用 GPU 来绘制 View Layer，绘制到一个 OpenGL texture（如果硬件加速关闭，那么行为和 VIEW_TYPE_SOFTWARE 一致）
    // 参数为 LAYER_TYPE_NONE 时，关闭 View Layer。 View Layer 可以加速无 invalidate() 时的刷新效率，但对于需要调用 invalidate() 的刷新无法加速。
    this.instance.board.setLayerType(
      android.view.View.LAYER_TYPE_SOFTWARE,
      null
    );

    this.instance.board.on("draw", (canvas) => {
      canvas.drawColor(0, android.graphics.PorterDuff.Mode.CLEAR);

      let now = Date.now();
      let toDraw = this.toDraw || [];
      toDraw.forEach((item, i) => {
        if (item && now >= item.old) {
          this.toDraw.splice(i, 1);
          return;
        }

        canvas.drawRect(
          item.region[0],
          item.region[1],
          item.region[2],
          item.region[3],
          paintRect
        );
        if (item.text) {
          let textWidth = paintText.measureText(item.text);
          canvas.drawRect(
            item.region[0],
            item.region[1] - 38,
            item.region[0] + textWidth + 10,
            item.region[1],
            paintRect2
          );
          canvas.drawText(
            item.text,
            item.region[0] + 6,
            item.region[1] - 8,
            paintText
          );
        }
      });
    });
  },
  draw(arr, time) {
    if (arr.length == 0) return;
    arr.forEach((item) => {
      item.region[1] = item.region[1] - this.option.statusBarHeight;
      item.region[3] = item.region[3] - this.option.statusBarHeight;
      item.old = Date.now() + (time || 500);
    });
    this.toDraw = arr;
    // this.toDraw = this.toDraw.concat(arr);
  },
  drawImg(arr, image, path) {
    // 绘制区域 描边
    let paintRect = new Paint();
    paintRect.setStyle(Paint.Style.STROKE); // 设置画笔样式，描边
    paintRect.setAntiAlias(false); // 设置是否开启抗锯齿，一般在绘制棱角分明的图形比如矩形，位图时不需要开启
    paintRect.setFilterBitmap(true); // 对位图进行滤波处理，如果该项设置为 true，则图像在动画进行中会滤掉对 Bitmap 图像的优化操作，加快显示
    paintRect.setStrokeWidth(4); // 设置画笔宽度
    paintRect.setARGB(153, 255, 48, 48); // 设置画笔透明度和颜色

    // 绘制区域 填充内部和描边
    let paintRect2 = new Paint();
    paintRect2.setStyle(Paint.Style.FILL_AND_STROKE); // 设置画笔样式，填充内部和描边
    paintRect2.setAntiAlias(false); // 设置是否开启抗锯齿，一般在绘制棱角分明的图形比如矩形，位图时不需要开启
    paintRect2.setFilterBitmap(true); // 对位图进行滤波处理，如果该项设置为 true，则图像在动画进行中会滤掉对 Bitmap 图像的优化操作，加快显示
    paintRect2.setStrokeWidth(4); // 设置画笔宽度
    paintRect2.setARGB(153, 255, 48, 48); // 设置画笔透明度和颜色

    // 绘制文字 填充内部
    let paintText = new Paint();
    paintText.setStyle(Paint.Style.FILL); // 设置画笔样式，填充内部
    paintText.setAntiAlias(true); // 设置是否开启抗锯齿，一般在绘制棱角分明的图形比如矩形，位图时不需要开启
    paintText.setFilterBitmap(true); // 对位图进行滤波处理，如果该项设置为 true，则图像在动画进行中会滤掉对 Bitmap 图像的优化操作，加快显示
    paintText.setFakeBoldText(false); // 模拟实现粗体文字，设置在小字体上效果会非常差
    paintText.setTextSize(32); // 设置字体大小，必须大于0
    paintText.setARGB(204, 255, 255, 255); // 设置画笔透明度和颜色

    let canvas = new Canvas(image);

    arr.forEach((item) => {
      let region = item.region;
      let text = item.text;

      canvas.drawRect(region[0], region[1], region[2], region[3], paintRect);
      if (text) {
        let textWidth = paintText.measureText(text);
        canvas.drawRect(
          region[0],
          region[1] - 38,
          region[0] + textWidth + 10,
          region[1],
          paintRect2
        );
        canvas.drawText(text, region[0] + 6, region[1] - 8, paintText);
      }
    });

    let image = canvas.toImage();
    images.save(image, path);
    media.scanFile(path);
    image.recycle();
  },
  destroy() {
    if (this.instance) {
      this.instance.board.removeAllListeners();
      this.instance.close();
      this.instance = null;
    }
  },
};

module.exports = drawFloaty;
