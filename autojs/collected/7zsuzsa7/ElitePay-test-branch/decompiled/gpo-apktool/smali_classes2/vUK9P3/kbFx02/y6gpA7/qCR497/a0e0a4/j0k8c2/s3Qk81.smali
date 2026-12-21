.class public LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;
.super Landroid/view/View;


# instance fields
.field private endAngle:I

.field private mAnimator:Landroid/animation/ValueAnimator;

.field private mOutsideCircle:I

.field private mPantR:Landroid/graphics/Paint;

.field private mPath:Landroid/graphics/Paint;

.field private mRadius:I

.field private mRect:Landroid/graphics/RectF;

.field private stratAngle:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->endAngle:I

    const/16 v0, 0x10e

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->stratAngle:I

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mOutsideCircle:I

    new-instance p1, Landroid/graphics/RectF;

    const/4 v0, 0x0

    invoke-direct {p1, v0, v0, v0, v0}, Landroid/graphics/RectF;-><init>(FFFF)V

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRect:Landroid/graphics/RectF;

    invoke-direct {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->dzBDh8()V

    return-void
.end method

.method static synthetic access$002(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->endAngle:I

    return p1
.end method

.method private dzBDh8()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    const/high16 v2, 0x55000000

    invoke-virtual {v0, v2}, Landroid/graphics/Paint;->setColor(I)V

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;

    invoke-direct {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;-><init>()V

    const/high16 v2, 0x41a00000    # 20.0f

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v2

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    const/high16 v2, 0x40e00000    # 7.0f

    invoke-virtual {v0, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v2

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mOutsideCircle:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    const/high16 v3, 0x40400000    # 3.0f

    invoke-virtual {v0, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v4

    int-to-float v4, v4

    invoke-virtual {v2, v4}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    invoke-virtual {v0, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->thEMs2(F)I

    move-result v0

    int-to-float v0, v0

    invoke-virtual {v2, v0}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    const/4 v0, 0x0

    const/16 v2, 0x168

    filled-new-array {v0, v2}, [I

    move-result-object v0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    const-wide/16 v2, 0x2d0

    invoke-virtual {v0, v2, v3}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, Landroid/view/animation/AccelerateDecelerateInterpolator;

    invoke-direct {v1}, Landroid/view/animation/AccelerateDecelerateInterpolator;-><init>()V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->setInterpolator(Landroid/animation/TimeInterpolator;)V

    return-void
.end method


# virtual methods
.method protected onAttachedToWindow()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/view/View;->onAttachedToWindow()V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81$1;

    invoke-direct {v1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    return-void
.end method

.method protected onDetachedFromWindow()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->removeAllUpdateListeners()V

    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->getWidth()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->getHeight()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->isInEditMode()Z

    move-result v2

    if-eqz v2, :cond_1

    const/4 v2, 0x0

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->stratAngle:I

    const/16 v2, 0x10e

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->endAngle:I

    :cond_1
    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    div-int/lit8 v0, v0, 0x2

    int-to-float v2, v0

    div-int/lit8 v1, v1, 0x2

    int-to-float v3, v1

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    int-to-float v4, v4

    iget-object v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    iget-object v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    sget-object v5, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    iget v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mOutsideCircle:I

    add-int/2addr v4, v5

    int-to-float v4, v4

    iget-object v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    invoke-virtual {p1, v2, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRect:Landroid/graphics/RectF;

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    sub-int v4, v0, v3

    int-to-float v4, v4

    sub-int v5, v1, v3

    int-to-float v5, v5

    add-int v6, v0, v3

    int-to-float v6, v6

    add-int/2addr v3, v1

    int-to-float v3, v3

    invoke-virtual {v2, v4, v5, v6, v3}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object v8, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRect:Landroid/graphics/RectF;

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->stratAngle:I

    int-to-float v9, v2

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->endAngle:I

    int-to-float v10, v2

    const/4 v11, 0x1

    iget-object v12, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    move-object v7, p1

    invoke-virtual/range {v7 .. v12}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mOutsideCircle:I

    add-int/2addr v2, v3

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    sget-object v3, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRect:Landroid/graphics/RectF;

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    sub-int v4, v0, v3

    int-to-float v4, v4

    sub-int v5, v1, v3

    int-to-float v5, v5

    add-int/2addr v0, v3

    int-to-float v0, v0

    add-int/2addr v1, v3

    int-to-float v1, v1

    invoke-virtual {v2, v4, v5, v0, v1}, Landroid/graphics/RectF;->set(FFFF)V

    iget-object v7, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRect:Landroid/graphics/RectF;

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->stratAngle:I

    int-to-float v8, v0

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->endAngle:I

    int-to-float v9, v0

    const/4 v10, 0x0

    iget-object v11, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    move-object v6, p1

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawArc(Landroid/graphics/RectF;FFZLandroid/graphics/Paint;)V

    iget p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mOutsideCircle:I

    sub-int/2addr p1, v0

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mRadius:I

    return-void
.end method

.method protected onMeasure(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->getSuggestedMinimumWidth()I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->resolveSize(II)I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->getSuggestedMinimumHeight()I

    move-result v0

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->setMeasuredDimension(II)V

    return-void
.end method

.method public setBackColor(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPantR:Landroid/graphics/Paint;

    const v1, 0xffffff

    and-int/2addr p1, v1

    const/high16 v1, 0x55000000

    or-int/2addr p1, v1

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public setFrontColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mPath:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public startAnim()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    :cond_1
    return-void
.end method

.method public stopAnim()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->isRunning()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/s3Qk81;->mAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->cancel()V

    :cond_1
    return-void
.end method
