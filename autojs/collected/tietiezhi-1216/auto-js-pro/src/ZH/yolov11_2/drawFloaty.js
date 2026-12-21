let drawFloaty = {
    instance: null,
    toDraw: [],
    statusBarHeight: 0,
    init() {
        if (this.instance) return;
        this.statusBarHeight = this._获取状态栏高度();
        this.instance = floaty.rawWindow(
            <frame id="view">
                    <canvas id="board" />
                </frame>
        );

        ui.run(() => {
            let rootView = this.instance.view.getRootView();
            let layoutParams = rootView.getLayoutParams();
            layoutParams.alpha = 0.9;
            this.instance.setTouchable(false);
            this.instance.setSize(-1, -1);
        });

        // 绘制区域 轮廓
        this.paintRect = new Paint();
        this.paintRect.setStyle(Paint.Style.STROKE); // 设置画笔为描边，则绘制出来的图形都是轮廓
        this.paintRect.setAntiAlias(true); // 设置是否使用抗锯齿功能，如果使用，会导致绘图速度变慢
        this.paintRect.setFilterBitmap(true); // 设置双线性过滤
        this.paintRect.setStrokeWidth(4); // 设置画笔宽度
        this.paintRect.setARGB(255, 255, 106, 155); // 设置透明度、颜色

        // 绘制区域 实心
        this.paintRect2 = new Paint();
        this.paintRect2.setStyle(Paint.Style.FILL); // 设置画笔为填充，则绘制出来的图形都是实心的
        this.paintRect2.setAntiAlias(true); // 设置是否使用抗锯齿功能，如果使用，会导致绘图速度变慢
        this.paintRect2.setFilterBitmap(true); // 设置双线性过滤
        this.paintRect2.setStrokeWidth(4); // 设置画笔宽度
        this.paintRect2.setARGB(255, 255, 106, 155); // 设置透明度、颜色

        // 绘制文字 实心
        this.paintText = new Paint();
        this.paintText.setStyle(Paint.Style.FILL); // 设置画笔为填充，则绘制出来的图形都是实心的
        this.paintText.setAntiAlias(true); // 设置是否使用抗锯齿功能，如果使用，会导致绘图速度变慢
        this.paintText.setFilterBitmap(true); // 设置双线性过滤
        this.paintText.setFakeBoldText(false); // 设置字体加粗
        this.paintText.setTextSize(36); // 设置字体大小
        this.paintText.setARGB(255, 255, 255, 255); // 设置透明度、颜色

        // 参数为 LAYER_TYPE_SOFTWARE 时，使用软件来绘制 View Layer，绘制到一个 Bitmap，并顺便关闭硬件加速；
        // 参数为 LAYER_TYPE_HARDWARE 时，使用 GPU 来绘制 View Layer，绘制到一个 OpenGL texture（如果硬件加速关闭，那么行为和 VIEW_TYPE_SOFTWARE 一致）
        // 参数为 LAYER_TYPE_NONE 时，关闭 View Layer。 View Layer 可以加速无 invalidate() 时的刷新效率，但对于需要调用 invalidate() 的刷新无法加速。
        this.instance.board.setLayerType(android.view.View.LAYER_TYPE_SOFTWARE, null);
        this.instance.board.on("draw", canvas => {
            //清除画布
            canvas.drawColor(0, android.graphics.PorterDuff.Mode.CLEAR);
            if (!this.toDraw || this.toDraw.length <= 0) {
                return;
            }
            try {
                for (let i = 0; i < this.toDraw.length; i++) {
                    let item = this.toDraw[i];
                    canvas.drawRect(item.region[0], item.region[1], item.region[2], item.region[3], this.paintRect);
                    let textWidth = this.paintText.measureText(item.text);
                    canvas.drawRect(item.region[0] - 2, item.region[1] - 54, item.region[0] + textWidth + 18, item.region[1] - 2, this.paintRect2);
                    canvas.drawText(item.text, item.region[0] + 8, item.region[1] - 18, this.paintText);
                }
            } catch (error) {
                log("绘制错误");
            }
        });
    },
    /**
     * 绘制数组
     * @param {*} arr 
     */
    draw(arr) {
        arr.forEach(item => {
            item.region[1] = item.region[1] - this.statusBarHeight;
            item.region[3] = item.region[3] - this.statusBarHeight;
        })
        this.toDraw = arr;
        this.instance.board.invalidate();
    },

    destroy() {
        if (this.instance) {
            this.instance.close();
            this.instance = null;
        }
    },
    _获取状态栏高度: function() {
        let resources = context.getResources();
        let resourceId = resources.getIdentifier("status_bar_height", "dimen", "android");
        let height = resources.getDimensionPixelSize(resourceId);
        return height;
    }

    //设置一个空的定时来保持线程的运行状态
}
module.exports = drawFloaty;