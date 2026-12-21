.class public LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;
.super Landroid/view/View;


# instance fields
.field private backgroundColor:I

.field private backgroundPaint:Landroid/graphics/Paint;

.field private backgroundStrokeWidth:F

.field private color:I

.field private foregroundPaint:Landroid/graphics/Paint;

.field private lastProgress:F

.field private mDuration:J

.field private progress:F

.field private rectF:Landroid/graphics/RectF;

.field private startAngle:I

.field private strokeWidth:F


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->lastProgress:F

    const/high16 v0, 0x41200000    # 10.0f

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    const/high16 v0, -0x1000000

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->color:I

    const v0, -0x777778

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundColor:I

    const-wide/16 v0, 0x12c

    iput-wide v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->mDuration:J

    const/16 v0, -0x5a

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->startAngle:I

    invoke-direct {p0, p1, p2}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->init(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method static synthetic access$002(LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;F)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    return p1
.end method

.method private init(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/RectF;

    invoke-direct {v0}, Landroid/graphics/RectF;-><init>()V

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->rectF:Landroid/graphics/RectF;

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object p1

    sget-object v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar:[I

    const/4 v1, 0x0

    invoke-virtual {p1, p2, v0, v1, v1}, Landroid/content/res/Resources$Theme;->obtainStyledAttributes(Landroid/util/AttributeSet;[III)Landroid/content/res/TypedArray;

    move-result-object p1

    :try_start_0
    sget p2, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar_mn_progress:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getFloat(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    sget p2, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar_mn_progressbar_width:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    sget p2, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar_mn_background_progressbar_width:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getDimension(IF)F

    move-result p2

    iput p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    sget p2, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar_mn_progressbar_color:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->color:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->color:I

    sget p2, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar_mn_background_progressbar_color:I

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundColor:I

    invoke-virtual {p1, p2, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p2

    iput p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundColor:I
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    new-instance p1, Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundPaint:Landroid/graphics/Paint;

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundColor:I

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundPaint:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundPaint:Landroid/graphics/Paint;

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1, p2}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->foregroundPaint:Landroid/graphics/Paint;

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->color:I

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->foregroundPaint:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->foregroundPaint:Landroid/graphics/Paint;

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    return-void

    :catchall_0
    move-exception p2

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    throw p2
.end method


# virtual methods
.method public getBackgroundColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundColor:I

    return v0
.end method

.method public getBackgroundProgressBarWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    return v0
.end method

.method public getColor()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->color:I

    return v0
.end method

.method public getProgress()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    return v0
.end method

.method public getProgressBarWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    return v0
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->rectF:Landroid/graphics/RectF;

    iget-object v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    const/high16 v0, 0x43b40000    # 360.0f

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    mul-float/2addr v1, v0

    const/high16 v0, 0x42c80000    # 100.0f

    div-float v5, v1, v0

    iget-object v3, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->rectF:Landroid/graphics/RectF;

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->startAngle:I

    int-to-float v4, v0

    const/4 v6, 0x0

    iget-object v7, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->foregroundPaint:Landroid/graphics/Paint;

    move-object v2, p1

    invoke-virtual/range {v2 .. v7}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->getSuggestedMinimumHeight()I

    move-result v0

    invoke-static {v0, p2}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->getDefaultSize(II)I

    move-result p2

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->getSuggestedMinimumWidth()I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->getDefaultSize(II)I

    move-result p1

    invoke-static {p1, p2}, Ljava/lang/Math;->min(II)I

    move-result p1

    invoke-virtual {p0, p1, p1}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setMeasuredDimension(II)V

    iget p2, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    cmpl-float v1, p2, v0

    if-lez v1, :cond_1

    goto :goto_1

    :cond_1
    move p2, v0

    :goto_1
    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->rectF:Landroid/graphics/RectF;

    const/high16 v1, 0x40000000    # 2.0f

    div-float/2addr p2, v1

    const/4 v1, 0x0

    add-float/2addr v1, p2

    int-to-float p1, p1

    sub-float/2addr p1, p2

    invoke-virtual {v0, v1, v1, p1, p1}, Landroid/graphics/RectF;->set(FFFF)V

    return-void
.end method

.method public setBackgroundColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundColor:I

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->invalidate()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->requestLayout()V

    return-void
.end method

.method public setBackgroundProgressBarWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundStrokeWidth:F

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->backgroundPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->requestLayout()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->invalidate()V

    return-void
.end method

.method public setColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->color:I

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->foregroundPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->invalidate()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->requestLayout()V

    return-void
.end method

.method public setProgress(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setProgress(FZ)V

    return-void
.end method

.method public setProgress(FZ)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x42c80000    # 100.0f

    cmpg-float v1, p1, v0

    if-gtz v1, :cond_1

    move v0, p1

    :cond_1
    iput v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    if-eqz p2, :cond_2

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->startAnim()V

    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->lastProgress:F

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->invalidate()V

    :goto_1
    return-void
.end method

.method public setProgressBarWidth(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->strokeWidth:F

    iget-object v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->foregroundPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->requestLayout()V

    invoke-virtual {p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->invalidate()V

    return-void
.end method

.method public setProgressWithAnimation(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x5dc

    invoke-virtual {p0, p1, v0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->setProgressWithAnimation(FI)V

    return-void
.end method

.method public setProgressWithAnimation(FI)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    new-array v0, v0, [F

    const/4 v1, 0x0

    aput p1, v0, v1

    const-string p1, "DnZ7"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p0, p1, v0}, Landroid/animation/ObjectAnimator;->ofFloat(Ljava/lang/Object;Ljava/lang/String;[F)Landroid/animation/ObjectAnimator;

    move-result-object p1

    int-to-long v0, p2

    invoke-virtual {p1, v0, v1}, Landroid/animation/ObjectAnimator;->setDuration(J)Landroid/animation/ObjectAnimator;

    new-instance p2, Landroid/view/animation/DecelerateInterpolator;

    invoke-direct {p2}, Landroid/view/animation/DecelerateInterpolator;-><init>()V

    invoke-virtual {p1, p2}, Landroid/animation/ObjectAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    invoke-virtual {p1}, Landroid/animation/ObjectAnimator;->start()V

    return-void
.end method

.method public startAnim()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->lastProgress:F

    iget v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->progress:F

    const/4 v2, 0x2

    new-array v2, v2, [F

    const/4 v3, 0x0

    aput v0, v2, v3

    const/4 v0, 0x1

    aput v1, v2, v0

    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v0

    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    iget-wide v1, p0, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;->mDuration:J

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5$1;

    invoke-direct {v1, p0}, LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5$1;-><init>(LvUK9P3/pSurk4/fT7l43/mUdVZ1/xzk8w5;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method
