.class public LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;
.super Landroid/view/View;

# interfaces
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/fsk3U7;


# instance fields
.field protected mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;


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
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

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

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;II)V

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
    sget-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;->Translate:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/uUkK05;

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

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->isInEditMode()Z

    move-result v0

    if-eqz v0, :cond_1

    const/high16 v0, 0x40a00000    # 5.0f

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result v0

    new-instance v6, Landroid/graphics/Paint;

    invoke-direct {v6}, Landroid/graphics/Paint;-><init>()V

    sget-object v1, Landroid/graphics/Paint$Style;->STROKE:Landroid/graphics/Paint$Style;

    invoke-virtual {v6, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    const v7, 0x44ffffff    # 2047.9999f

    invoke-virtual {v6, v7}, Landroid/graphics/Paint;->setColor(I)V

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-static {v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->z8qBx0(F)I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    new-instance v2, Landroid/graphics/DashPathEffect;

    int-to-float v3, v0

    const/4 v4, 0x4

    new-array v4, v4, [F

    const/4 v8, 0x0

    aput v3, v4, v8

    const/4 v5, 0x1

    aput v3, v4, v5

    const/4 v5, 0x2

    aput v3, v4, v5

    const/4 v5, 0x3

    aput v3, v4, v5

    invoke-direct {v2, v4, v1}, Landroid/graphics/DashPathEffect;-><init>([FF)V

    invoke-virtual {v6, v2}, Landroid/graphics/Paint;->setPathEffect(Landroid/graphics/PathEffect;)Landroid/graphics/PathEffect;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getWidth()I

    move-result v1

    sub-int/2addr v1, v0

    int-to-float v4, v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getBottom()I

    move-result v1

    sub-int/2addr v1, v0

    int-to-float v5, v1

    move-object v1, p1

    move v2, v3

    invoke-virtual/range {v1 .. v6}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    new-instance v0, Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/TextView;-><init>(Landroid/content/Context;)V

    sget v1, LvUK9P3/kbFx02/y6gpA7/qCR497/R$string;->srl_component_falsify:I

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    invoke-virtual {v0}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getHeight()I

    move-result v3

    invoke-static {v3}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/piX4i4;->fJpO43(I)F

    move-result v3

    invoke-static {v3}, Ljava/lang/Float;->valueOf(F)Ljava/lang/Float;

    move-result-object v3

    filled-new-array {v2, v3}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setTextColor(I)V

    const/16 v1, 0x11

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setGravity(I)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getWidth()I

    move-result v1

    const/high16 v2, 0x40000000    # 2.0f

    invoke-static {v1, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getHeight()I

    move-result v3

    invoke-static {v3, v2}, Landroid/view/View$MeasureSpec;->makeMeasureSpec(II)I

    move-result v2

    invoke-virtual {v0, v1, v2}, Landroid/widget/TextView;->measure(II)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getWidth()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getHeight()I

    move-result v2

    invoke-virtual {v0, v8, v8, v1, v2}, Landroid/widget/TextView;->layout(IIII)V

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->draw(Landroid/graphics/Canvas;)V

    :cond_1
    return-void
.end method

.method public onFinish(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;Z)I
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
    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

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
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getSuggestedMinimumWidth()I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->resolveSize(II)I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->getSuggestedMinimumHeight()I

    move-result v0

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->setMeasuredDimension(II)V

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
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    if-eqz p1, :cond_1

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->None:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-interface {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/hvcD86;->mRefreshKernel:LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    sget-object p2, LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;->RefreshFinish:LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;

    invoke-interface {p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;->setState(LvUK9P3/kbFx02/y6gpA7/qCR497/qkEr22/fQTiv1;)LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/tbT9E9;

    :cond_1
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

.method public varargs setPrimaryColors([I)V
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
