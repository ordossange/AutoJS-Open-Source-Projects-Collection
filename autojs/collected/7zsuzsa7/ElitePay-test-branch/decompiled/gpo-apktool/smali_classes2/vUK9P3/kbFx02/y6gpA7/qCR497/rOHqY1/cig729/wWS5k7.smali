.class public LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;
.super Landroid/view/View;


# static fields
.field public static final DEFAULT_SIZE:I = 0x32


# instance fields
.field private animatingColor:I

.field private circleSpacing:F

.field private mAnimators:Ljava/util/ArrayList;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/ArrayList<",
            "Landroid/animation/ValueAnimator;",
            ">;"
        }
    .end annotation
.end field

.field private mIsStarted:Z

.field private mPaint:Landroid/graphics/Paint;

.field private mUpdateListeners:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Landroid/animation/ValueAnimator;",
            "Landroid/animation/ValueAnimator$AnimatorUpdateListener;",
            ">;"
        }
    .end annotation
.end field

.field private normalColor:I

.field private scaleFloats:[F


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    const p1, -0x111112

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->normalColor:I

    const p1, -0x18a6ba

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->animatingColor:I

    const/4 p1, 0x3

    new-array p1, p1, [F

    fill-array-data p1, :array_0

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->scaleFloats:[F

    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mIsStarted:Z

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mUpdateListeners:Ljava/util/Map;

    const/high16 p1, 0x40800000    # 4.0f

    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p1

    int-to-float p1, p1

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->circleSpacing:F

    new-instance p1, Landroid/graphics/Paint;

    invoke-direct {p1}, Landroid/graphics/Paint;-><init>()V

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mPaint:Landroid/graphics/Paint;

    const/4 p2, -0x1

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mPaint:Landroid/graphics/Paint;

    sget-object p2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mPaint:Landroid/graphics/Paint;

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method static synthetic access$000(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;)[F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->scaleFloats:[F

    return-object p0
.end method

.method private createAnimators()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    const/16 v0, 0xf0

    const/16 v1, 0x168

    const/16 v2, 0x78

    filled-new-array {v2, v0, v1}, [I

    move-result-object v0

    const/4 v1, 0x0

    :goto_1
    const/4 v2, 0x3

    if-ge v1, v2, :cond_1

    new-array v2, v2, [F

    fill-array-data v2, :array_0

    invoke-static {v2}, Landroid/animation/ValueAnimator;->ofFloat([F)Landroid/animation/ValueAnimator;

    move-result-object v2

    const-wide/16 v3, 0x2ee

    invoke-virtual {v2, v3, v4}, Landroid/animation/ValueAnimator;->setDuration(J)Landroid/animation/ValueAnimator;

    const/4 v3, -0x1

    invoke-virtual {v2, v3}, Landroid/animation/ValueAnimator;->setRepeatCount(I)V

    aget v3, v0, v1

    int-to-long v3, v3

    invoke-virtual {v2, v3, v4}, Landroid/animation/ValueAnimator;->setStartDelay(J)V

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mUpdateListeners:Ljava/util/Map;

    new-instance v4, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;

    invoke-direct {v4, p0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7$1;-><init>(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;I)V

    invoke-interface {v3, v2, v4}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    invoke-virtual {v3, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-void

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3e99999a    # 0.3f
        0x3f800000    # 1.0f
    .end array-data
.end method

.method private isStarted()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mIsStarted:Z

    return v0
.end method


# virtual methods
.method protected onDetachedFromWindow()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/view/View;->onDetachedFromWindow()V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/animation/ValueAnimator;

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->cancel()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getWidth()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getHeight()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->min(II)I

    move-result v0

    int-to-float v0, v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->circleSpacing:F

    const/high16 v2, 0x40000000    # 2.0f

    mul-float/2addr v1, v2

    sub-float/2addr v0, v1

    const/high16 v1, 0x40c00000    # 6.0f

    div-float/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getWidth()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    int-to-float v1, v1

    mul-float/2addr v2, v0

    iget v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->circleSpacing:F

    add-float/2addr v3, v2

    sub-float/2addr v1, v3

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getHeight()I

    move-result v3

    div-int/lit8 v3, v3, 0x2

    int-to-float v3, v3

    const/4 v4, 0x0

    :goto_1
    const/4 v5, 0x3

    if-ge v4, v5, :cond_1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    int-to-float v5, v4

    mul-float v6, v2, v5

    add-float/2addr v6, v1

    iget v7, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->circleSpacing:F

    mul-float/2addr v7, v5

    add-float/2addr v6, v7

    invoke-virtual {p1, v6, v3}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->scaleFloats:[F

    aget v5, v5, v4

    invoke-virtual {p1, v5, v5}, Landroid/graphics/Canvas;->scale(FF)V

    iget-object v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mPaint:Landroid/graphics/Paint;

    const/4 v6, 0x0

    invoke-virtual {p1, v6, v6, v0, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_1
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
    const/high16 v0, 0x42480000    # 50.0f

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->resolveSize(II)I

    move-result p1

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setMeasuredDimension(II)V

    return-void
.end method

.method public setAnimatingColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->animatingColor:I

    invoke-direct {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->isStarted()Z

    move-result p1

    if-eqz p1, :cond_1

    iget p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->animatingColor:I

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setIndicatorColor(I)V

    :cond_1
    return-void
.end method

.method public setIndicatorColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public setNormalColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->normalColor:I

    invoke-direct {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->isStarted()Z

    move-result p1

    if-nez p1, :cond_1

    iget p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->normalColor:I

    invoke-virtual {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setIndicatorColor(I)V

    :cond_1
    return-void
.end method

.method public startAnim()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    if-nez v0, :cond_1

    invoke-direct {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->createAnimators()V

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    if-nez v0, :cond_2

    return-void

    :cond_2
    invoke-direct {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->isStarted()Z

    move-result v0

    if-eqz v0, :cond_3

    return-void

    :cond_3
    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    invoke-virtual {v1}, Ljava/util/ArrayList;->size()I

    move-result v1

    if-ge v0, v1, :cond_5

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    invoke-virtual {v1, v0}, Ljava/util/ArrayList;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/animation/ValueAnimator;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mUpdateListeners:Ljava/util/Map;

    invoke-interface {v2, v1}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Landroid/animation/ValueAnimator$AnimatorUpdateListener;

    if-eqz v2, :cond_4

    invoke-virtual {v1, v2}, Landroid/animation/ValueAnimator;->addUpdateListener(Landroid/animation/ValueAnimator$AnimatorUpdateListener;)V

    :cond_4
    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->start()V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mIsStarted:Z

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->animatingColor:I

    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setIndicatorColor(I)V

    return-void
.end method

.method public stopAnim()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mAnimators:Ljava/util/ArrayList;

    if-eqz v0, :cond_3

    iget-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mIsStarted:Z

    if-eqz v1, :cond_3

    const/4 v1, 0x0

    iput-boolean v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->mIsStarted:Z

    invoke-virtual {v0}, Ljava/util/ArrayList;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/animation/ValueAnimator;

    if-eqz v1, :cond_1

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->removeAllUpdateListeners()V

    invoke-virtual {v1}, Landroid/animation/ValueAnimator;->end()V

    goto :goto_1

    :cond_2
    const/4 v0, 0x3

    new-array v0, v0, [F

    fill-array-data v0, :array_0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->scaleFloats:[F

    :cond_3
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->normalColor:I

    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setIndicatorColor(I)V

    return-void

    nop

    :array_0
    .array-data 4
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
        0x3f800000    # 1.0f
    .end array-data
.end method
