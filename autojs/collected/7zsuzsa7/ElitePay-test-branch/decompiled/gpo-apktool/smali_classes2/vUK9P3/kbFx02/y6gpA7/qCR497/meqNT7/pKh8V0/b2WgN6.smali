.class public LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;
.super Landroid/view/View;


# instance fields
.field protected mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;


# direct methods
.method public constructor <init>(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    const/4 v0, 0x0

    const/4 v1, 0x0

    invoke-direct {p0, p1, v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    const/4 v0, 0x0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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

    new-instance v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {p0, p1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->dzBDh8(Landroid/content/Context;Landroid/util/AttributeSet;I)V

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
    new-instance p1, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-direct {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;-><init>()V

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    return-void
.end method


# virtual methods
.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/view/View;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->draw(Landroid/graphics/Canvas;)V

    return-void
.end method

.method protected onFinishInflate()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Landroid/view/View;->onFinishInflate()V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getTag()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, Ljava/lang/String;

    if-eqz v0, :cond_1

    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getTag()Ljava/lang/Object;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    aput-object v1, v0, v2

    invoke-virtual {p0, v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->parserPaths([Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method protected onLayout(ZIIII)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super/range {p0 .. p5}, Landroid/view/View;->onLayout(ZIIII)V

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingLeft()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingTop()I

    move-result v1

    sub-int/2addr p4, p2

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingRight()I

    move-result p2

    sub-int/2addr p4, p2

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingLeft()I

    move-result p2

    invoke-static {p4, p2}, Ljava/lang/Math;->max(II)I

    move-result p2

    sub-int/2addr p5, p3

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingTop()I

    move-result p3

    sub-int/2addr p5, p3

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingTop()I

    move-result p3

    invoke-static {p5, p3}, Ljava/lang/Math;->max(II)I

    move-result p3

    invoke-virtual {p1, v0, v1, p2, p3}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->setBounds(IIII)V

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
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->width()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingLeft()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingRight()I

    move-result v1

    add-int/2addr v0, v1

    invoke-static {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->resolveSize(II)I

    move-result p1

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->height()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingTop()I

    move-result v1

    add-int/2addr v0, v1

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->getPaddingBottom()I

    move-result v1

    add-int/2addr v0, v1

    invoke-static {v0, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->resolveSize(II)I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->setMeasuredDimension(II)V

    return-void
.end method

.method public varargs parserColors([I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserColors([I)V

    return-void
.end method

.method public varargs parserPaths([Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/b2WgN6;->mPathsDrawable:LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;

    invoke-virtual {v0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->parserPaths([Ljava/lang/String;)V

    return-void
.end method
