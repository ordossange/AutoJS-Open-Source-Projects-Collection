.class public LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;
.super Landroid/view/View;


# instance fields
.field private mAnimator:Landroid/animation/ValueAnimator;

.field private mPaint:Landroid/graphics/Paint;

.field private mRadius:I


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

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mPaint:Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mPaint:Landroid/graphics/Paint;

    const/4 v0, -0x1

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mPaint:Landroid/graphics/Paint;

    sget-object v0, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, v0}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    return-void
.end method

.method static synthetic access$002(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mRadius:I

    return p1
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->getWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    int-to-float v0, v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->getHeight()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    int-to-float v1, v1

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mRadius:I

    int-to-float v2, v2

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1, v2, v3}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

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
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->getSuggestedMinimumWidth()I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->resolveSize(II)I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->getSuggestedMinimumHeight()I

    move-result v0

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->setMeasuredDimension(II)V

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public startReveal()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mAnimator:Landroid/animation/ValueAnimator;

    if-nez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->getHeight()I

    move-result v0

    int-to-double v0, v0

    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    invoke-static {v0, v1, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->getWidth()I

    move-result v4

    int-to-double v4, v4

    invoke-static {v4, v5, v2, v3}, Ljava/lang/Math;->pow(DD)D

    move-result-wide v2

    add-double/2addr v0, v2

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    double-to-int v0, v0

    const/4 v1, 0x0

    filled-new-array {v1, v0}, [I

    move-result-object v0

    invoke-static {v0}, Landroid/animation/ValueAnimator;->ofInt([I)Landroid/animation/ValueAnimator;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mAnimator:Landroid/animation/ValueAnimator;

    const-wide/16 v1, 0x190

    invoke-virtual {v0, v1, v2}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4$1;

    invoke-direct {v1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mAnimator:Landroid/animation/ValueAnimator;

    new-instance v1, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4$2;

    invoke-direct {v1, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4$2;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;)V

    invoke-virtual {v0, v1}, Landroid/animation/ValueAnimator;->addListener(Landroid/animation/Animator$AnimatorListener;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/envFk4;->mAnimator:Landroid/animation/ValueAnimator;

    invoke-virtual {v0}, Landroid/animation/ValueAnimator;->start()V

    return-void
.end method
