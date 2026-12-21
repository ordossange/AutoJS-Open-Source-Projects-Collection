let drawFloaty = {
    instance: null,
    toDraw: [],
    offsetY: 0,
    init() {
        if (this.instance) return;
        this.offsetY = context.getResources().getIdentifier("status_bar_height", "dimen", "android") > 0 ? context.getResources().getDimensionPixelSize(context.getResources().getIdentifier("status_bar_height", "dimen", "android")) : 0;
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
        this.paintRect.setStyle(Paint.Style.FILL); // 设置画笔为填充，绘制实心图形
        this.paintRect.setAntiAlias(true); // 设置是否使用抗锯齿功能，如果使用，会导致绘图速度变慢
        this.paintRect.setFilterBitmap(true); // 设置双线性过滤
        this.paintRect.setARGB(255, 255, 106, 155); // 设置透明度、颜色

        // 参数为 LAYER_TYPE_SOFTWARE 时，使用软件来绘制 View Layer，绘制到一个 Bitmap，并顺便关闭硬件加速；
        // 参数为 LAYER_TYPE_HARDWARE 时，使用 GPU 来绘制 View Layer，绘制到一个 OpenGL texture（如果硬件加速关闭，那么行为和 VIEW_TYPE_SOFTWARE 一致）
        // 参数为 LAYER_TYPE_NONE 时，关闭 View Layer。 View Layer 可以加速无 invalidate() 时的刷新效率，但对于需要调用 invalidate() 的刷新无法加速。
        this.instance.board.setLayerType(android.view.View.LAYER_TYPE_SOFTWARE, null);
        this.instance.board.on("draw", canvas => {
            //清除画布
            canvas.drawColor(0, android.graphics.PorterDuff.Mode.CLEAR);
            if (!this.toDraw || this.toDraw.length <= 0) return;
            try {
                this.toDraw.forEach(item => canvas.drawCircle(item.x, item.y, 20, this.paintRect));
            } catch (error) {
                log("绘制错误");
            }
        });
    },
    draw(x, y) {
        this.init();
        this.toDraw.push({ x, y: y - this.offsetY });
        this.instance.board.invalidate();
    },
    destroy() {
        if (this.instance) {
            this.toDraw = [];
            this.instance.board.invalidate();
            this.instance.close();
            this.instance = null;
        }
    },
    drawOnce(x, y) {
        this.init();
        this.draw(x, y);
        sleep(500);
        this.destroy();
    }
}
module.exports = drawFloaty;