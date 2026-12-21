.class public LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;
.super Landroid/view/ViewGroup;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tBaOJ1;


# instance fields
.field private mAnimationColor:Ljava/lang/Integer;

.field private mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

.field private mNormalColor:Ljava/lang/Integer;

.field private mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;)V

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    invoke-direct {p0, p1, p2}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    invoke-direct {p0, p1, p2, p3}, Landroid/view/ViewGroup;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    invoke-direct {p0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

    return-void
.end method

.method private dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p3, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-direct {p3, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;-><init>(Landroid/content/Context;)V

    iput-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    const/4 v0, -0x2

    invoke-virtual {p0, p3, v0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->addView(Landroid/view/View;II)V

    const/high16 p3, 0x42700000    # 60.0f

    invoke-static {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result p3

    invoke-virtual {p0, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->setMinimumHeight(I)V

    sget-object p3, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter:[I

    invoke-virtual {p1, p2, p3}, Landroid/content/Context;->obtainStyledAttributes(Landroid/util/AttributeSet;[I)Landroid/content/res/TypedArray;

    move-result-object p1

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlAnimatingColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    const/4 p3, 0x0

    if-eqz p2, :cond_1

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlAnimatingColor:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->setAnimatingColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;

    :cond_1
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlNormalColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_2

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlNormalColor:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->setNormalColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;

    :cond_2
    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlIndicatorColor:I

    invoke-virtual {p1, p2}, Landroid/content/res/TypedArray;->hasValue(I)Z

    move-result p2

    if-eqz p2, :cond_3

    sget p2, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlIndicatorColor:I

    invoke-virtual {p1, p2, p3}, Landroid/content/res/TypedArray;->getColor(II)I

    move-result p2

    invoke-virtual {p0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->setIndicatorColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;

    :cond_3
    invoke-static {}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->values()[LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    move-result-object p2

    sget p3, LvUK9P3/kbFx02/y6gpA7/qCR497/R$styleable;->BallPulseFooter_srlClassicsSpinnerStyle:I

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->ordinal()I

    move-result v0

    invoke-virtual {p1, p3, v0}, Landroid/content/res/TypedArray;->getInt(II)I

    move-result p3

    aget-object p2, p2, p3

    iput-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    invoke-virtual {p1}, Landroid/content/res/TypedArray;->recycle()V

    return-void
.end method


# virtual methods
.method public getSpinnerStyle()LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object v0
.end method

.method public getView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-object p0
.end method

.method public isSupportHorizontalDrag()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->stopAnim()V

    const/4 p1, 0x0

    return p1
.end method

.method public onHorizontalDrag(FII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onInitialized(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->getMeasuredWidth()I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->getMeasuredHeight()I

    move-result p2

    iget-object p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getMeasuredWidth()I

    move-result p3

    iget-object p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getMeasuredHeight()I

    move-result p4

    div-int/lit8 p1, p1, 0x2

    div-int/lit8 p5, p3, 0x2

    sub-int/2addr p1, p5

    div-int/lit8 p2, p2, 0x2

    div-int/lit8 p5, p4, 0x2

    sub-int/2addr p2, p5

    iget-object p5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    add-int/2addr p3, p1

    add-int/2addr p4, p2

    invoke-virtual {p5, p1, p2, p3, p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->layout(IIII)V

    return-void
.end method

.method protected onMeasure(II)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v0

    const/high16 v1, -0x80000000

    invoke-static {v0, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v0

    invoke-static {p2}, Landroid/view/View$MeasureSpec;->getSize(I)I

    move-result v2

    invoke-static {v2, v1}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {v2, v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->measure(II)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getMeasuredWidth()I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->resolveSize(II)I

    move-result p1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->getMeasuredHeight()I

    move-result v0

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->setMeasuredDimension(II)V

    return-void
.end method

.method public onPulling(FIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onReleased(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onReleasing(FIII)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onStartAnimator(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->startAnim()V

    return-void
.end method

.method public onStateChanged(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public setAnimatingColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mAnimationColor:Ljava/lang/Integer;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setAnimatingColor(I)V

    return-object p0
.end method

.method public setIndicatorColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setIndicatorColor(I)V

    return-object p0
.end method

.method public setNoMoreData(Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    return p1
.end method

.method public setNormalColor(I)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mNormalColor:Ljava/lang/Integer;

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setNormalColor(I)V

    return-object p0
.end method

.method public varargs setPrimaryColors([I)V
    .locals 4
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mAnimationColor:Ljava/lang/Integer;

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    array-length v0, p1

    if-le v0, v2, :cond_1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    aget v3, p1, v1

    invoke-virtual {v0, v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setAnimatingColor(I)V

    :cond_1
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mNormalColor:Ljava/lang/Integer;

    if-nez v0, :cond_3

    array-length v0, p1

    if-le v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    aget p1, p1, v2

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setNormalColor(I)V

    goto :goto_1

    :cond_2
    array-length v0, p1

    if-lez v0, :cond_3

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mBallPulseView:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;

    const v2, -0x66000001

    aget p1, p1, v1

    invoke-static {v2, p1}, Landroidx/core/graphics/ColorUtils;->compositeColors(II)I

    move-result p1

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/cig729/wWS5k7;->setNormalColor(I)V

    :cond_3
    :goto_1
    return-void
.end method

.method public setSpinnerStyle(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;)LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/mKAFN4;->mSpinnerStyle:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

    return-object p0
.end method
