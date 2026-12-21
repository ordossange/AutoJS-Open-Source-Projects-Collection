.class public LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;
.super Landroid/view/View;


# instance fields
.field private height:I

.field private mOffsetX:I

.field private paint:Landroid/graphics/Paint;

.field private path:Landroid/graphics/Path;

.field private waveHeight:I


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    const/4 p1, -0x1

    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->mOffsetX:I

    invoke-direct {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->dzBDh8()V

    return-void
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Path;

    invoke-direct {v0}, Landroid/graphics/Path;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->path:Landroid/graphics/Path;

    new-instance v0, Landroid/graphics/Paint;

    invoke-direct {v0}, Landroid/graphics/Paint;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->paint:Landroid/graphics/Paint;

    const v1, -0xe0dbda

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->paint:Landroid/graphics/Paint;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void
.end method


# virtual methods
.method public getHeadHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->height:I

    return v0
.end method

.method public getWaveHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->waveHeight:I

    return v0
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->getWidth()I

    move-result v0

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->path:Landroid/graphics/Path;

    invoke-virtual {v1}, Landroid/graphics/Path;->reset()V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->path:Landroid/graphics/Path;

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->height:I

    int-to-float v2, v2

    const/4 v3, 0x0

    invoke-virtual {v1, v3, v2}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->path:Landroid/graphics/Path;

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->mOffsetX:I

    if-ltz v2, :cond_1

    goto :goto_1

    :cond_1
    div-int/lit8 v2, v0, 0x2

    :goto_1
    int-to-float v2, v2

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->height:I

    iget v5, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->waveHeight:I

    add-int/2addr v5, v4

    int-to-float v5, v5

    int-to-float v0, v0

    int-to-float v4, v4

    invoke-virtual {v1, v2, v5, v0, v4}, Landroid/graphics/Path;->quadTo(FFFF)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->path:Landroid/graphics/Path;

    invoke-virtual {v1, v0, v3}, Landroid/graphics/Path;->lineTo(FF)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->path:Landroid/graphics/Path;

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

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
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->getSuggestedMinimumWidth()I

    move-result v0

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->resolveSize(II)I

    move-result p1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->getSuggestedMinimumHeight()I

    move-result v0

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->setMeasuredDimension(II)V

    return-void
.end method

.method public setHeadHeight(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->height:I

    return-void
.end method

.method public setWaveColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->paint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColor(I)V

    return-void
.end method

.method public setWaveHeight(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->waveHeight:I

    return-void
.end method

.method public setWaveOffsetX(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/a0e0a4/j0k8c2/j6Uvv2;->mOffsetX:I

    return-void
.end method
