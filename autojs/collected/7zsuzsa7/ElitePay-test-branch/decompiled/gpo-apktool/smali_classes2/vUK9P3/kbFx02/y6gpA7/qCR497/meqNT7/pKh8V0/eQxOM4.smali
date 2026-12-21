.class public LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;
.super Landroid/graphics/drawable/Drawable;


# static fields
.field protected static final MAX_CLIP:Landroid/graphics/Region;

.field protected static final REGION:Landroid/graphics/Region;


# instance fields
.field private mCacheDirty:Z

.field private mCachedBitmap:Landroid/graphics/Bitmap;

.field protected mColors:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/Integer;",
            ">;"
        }
    .end annotation
.end field

.field protected mHeight:I

.field protected mOrginHeight:I

.field protected mOrginPaths:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Path;",
            ">;"
        }
    .end annotation
.end field

.field protected mOrginSvgs:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field protected mOrginWidth:I

.field protected mPaint:Landroid/graphics/Paint;

.field protected mPaths:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/graphics/Path;",
            ">;"
        }
    .end annotation
.end field

.field protected mStartX:I

.field protected mStartY:I

.field protected mWidth:I


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/Region;

    invoke-direct {v0}, Landroid/graphics/Region;-><init>()V

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->REGION:Landroid/graphics/Region;

    new-instance v0, Landroid/graphics/Region;

    const/high16 v1, -0x80000000

    const v2, 0x7fffffff

    invoke-direct {v0, v1, v1, v2, v2}, Landroid/graphics/Region;-><init>(IIII)V

    sput-object v0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->MAX_CLIP:Landroid/graphics/Region;

    return-void
.end method

.method public constructor <init>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroid/graphics/drawable/Drawable;-><init>()V

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mWidth:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mHeight:I

    const/4 v1, 0x0

    iput v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartX:I

    iput v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartY:I

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    const v2, -0xee4401

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    sget-object v2, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v1, v0}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    return-void
.end method

.method private x8QqE4(Landroid/graphics/Canvas;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartX:I

    neg-int v0, v0

    int-to-float v0, v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartY:I

    neg-int v1, v1

    int-to-float v1, v1

    invoke-virtual {p1, v0, v1}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    if-eqz v0, :cond_2

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mColors:Ljava/util/List;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mColors:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    :cond_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    return-void
.end method


# virtual methods
.method public canReuseBitmap(II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->getWidth()I

    move-result v0

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->getHeight()I

    move-result p1

    if-ne p2, p1, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public canReuseCache()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCacheDirty:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public createCachedBitmapIfNeeded(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_1

    invoke-virtual {p0, p1, p2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->canReuseBitmap(II)Z

    move-result v0

    if-nez v0, :cond_2

    :cond_1
    sget-object v0, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {p1, p2, v0}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCacheDirty:Z

    :cond_2
    return-void
.end method

.method public draw(Landroid/graphics/Canvas;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v1

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v2

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v3}, Landroid/graphics/Paint;->getAlpha()I

    move-result v3

    const/16 v4, 0xff

    if-ne v3, v4, :cond_4

    invoke-virtual {p1}, Landroid/graphics/Canvas;->save()I

    iget v1, v0, Landroid/graphics/Rect;->left:I

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartX:I

    sub-int/2addr v1, v2

    int-to-float v1, v1

    iget v0, v0, Landroid/graphics/Rect;->top:I

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartY:I

    sub-int/2addr v0, v2

    int-to-float v0, v0

    invoke-virtual {p1, v1, v0}, Landroid/graphics/Canvas;->translate(FF)V

    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mColors:Ljava/util/List;

    if-eqz v1, :cond_1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mColors:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/Integer;

    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    :cond_1
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Landroid/graphics/Path;

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v2}, Landroid/graphics/Canvas;->drawPath(Landroid/graphics/Path;Landroid/graphics/Paint;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    :cond_3
    invoke-virtual {p1}, Landroid/graphics/Canvas;->restore()V

    goto :goto_2

    :cond_4
    invoke-virtual {p0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->createCachedBitmapIfNeeded(II)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->canReuseCache()Z

    move-result v3

    if-nez v3, :cond_5

    invoke-virtual {p0, v1, v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->updateCachedBitmap(II)V

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->updateCacheStates()V

    :cond_5
    iget-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    iget v2, v0, Landroid/graphics/Rect;->left:I

    int-to-float v2, v2

    iget v0, v0, Landroid/graphics/Rect;->top:I

    int-to-float v0, v0

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v2, v0, v3}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    :goto_2
    return-void
.end method

.method public getOpacity()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, -0x3

    return v0
.end method

.method public getPaint()Landroid/graphics/Paint;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    return-object v0
.end method

.method public height()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v0

    return v0
.end method

.method protected onMeasure()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    const/4 v1, 0x0

    if-eqz v0, :cond_6

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    move-object v2, v1

    move-object v3, v2

    move-object v4, v3

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v5

    if-eqz v5, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v5

    check-cast v5, Landroid/graphics/Path;

    sget-object v6, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->REGION:Landroid/graphics/Region;

    sget-object v7, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->MAX_CLIP:Landroid/graphics/Region;

    invoke-virtual {v6, v5, v7}, Landroid/graphics/Region;->setPath(Landroid/graphics/Path;Landroid/graphics/Region;)Z

    invoke-virtual {v6}, Landroid/graphics/Region;->getBounds()Landroid/graphics/Rect;

    move-result-object v5

    if-nez v1, :cond_1

    iget v1, v5, Landroid/graphics/Rect;->top:I

    goto :goto_2

    :cond_1
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :goto_2
    iget v6, v5, Landroid/graphics/Rect;->top:I

    invoke-static {v1, v6}, Ljava/lang/Math;->min(II)I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    if-nez v2, :cond_2

    iget v2, v5, Landroid/graphics/Rect;->left:I

    goto :goto_3

    :cond_2
    invoke-virtual {v2}, Ljava/lang/Integer;->intValue()I

    move-result v2

    :goto_3
    iget v6, v5, Landroid/graphics/Rect;->left:I

    invoke-static {v2, v6}, Ljava/lang/Math;->min(II)I

    move-result v2

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    if-nez v3, :cond_3

    iget v3, v5, Landroid/graphics/Rect;->right:I

    goto :goto_4

    :cond_3
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v3

    :goto_4
    iget v6, v5, Landroid/graphics/Rect;->right:I

    invoke-static {v3, v6}, Ljava/lang/Math;->max(II)I

    move-result v3

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    if-nez v4, :cond_4

    iget v4, v5, Landroid/graphics/Rect;->bottom:I

    goto :goto_5

    :cond_4
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v4

    :goto_5
    iget v5, v5, Landroid/graphics/Rect;->bottom:I

    invoke-static {v4, v5}, Ljava/lang/Math;->max(II)I

    move-result v4

    invoke-static {v4}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v4

    goto :goto_1

    :cond_5
    move-object v0, v1

    move-object v1, v2

    goto :goto_6

    :cond_6
    move-object v0, v1

    move-object v3, v0

    move-object v4, v3

    :goto_6
    const/4 v2, 0x0

    if-nez v1, :cond_7

    move v1, v2

    goto :goto_7

    :cond_7
    invoke-virtual {v1}, Ljava/lang/Integer;->intValue()I

    move-result v1

    :goto_7
    iput v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartX:I

    if-nez v0, :cond_8

    move v0, v2

    goto :goto_8

    :cond_8
    invoke-virtual {v0}, Ljava/lang/Integer;->intValue()I

    move-result v0

    :goto_8
    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartY:I

    if-nez v3, :cond_9

    move v0, v2

    goto :goto_9

    :cond_9
    invoke-virtual {v3}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartX:I

    sub-int/2addr v0, v1

    :goto_9
    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mWidth:I

    if-nez v4, :cond_a

    goto :goto_a

    :cond_a
    invoke-virtual {v4}, Ljava/lang/Integer;->intValue()I

    move-result v0

    iget v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mStartY:I

    sub-int v2, v0, v1

    :goto_a
    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mHeight:I

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginWidth:I

    if-nez v0, :cond_b

    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mWidth:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginWidth:I

    :cond_b
    iget v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginHeight:I

    if-nez v0, :cond_c

    iput v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginHeight:I

    :cond_c
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    iget v1, v0, Landroid/graphics/Rect;->left:I

    iget v2, v0, Landroid/graphics/Rect;->top:I

    iget v3, v0, Landroid/graphics/Rect;->left:I

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mWidth:I

    add-int/2addr v3, v4

    iget v0, v0, Landroid/graphics/Rect;->top:I

    iget v4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mHeight:I

    add-int/2addr v0, v4

    invoke-super {p0, v1, v2, v3, v0}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    return-void
.end method

.method public varargs parserColors([I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mColors:Ljava/util/List;

    array-length v0, p1

    const/4 v1, 0x0

    :goto_1
    if-ge v1, v0, :cond_1

    aget v2, p1, v1

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mColors:Ljava/util/List;

    invoke-static {v2}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method public varargs parserPaths([Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginHeight:I

    iput v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginWidth:I

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginSvgs:Ljava/util/List;

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginPaths:Ljava/util/List;

    iput-object v1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    array-length v1, p1

    :goto_1
    if-ge v0, v1, :cond_1

    aget-object v2, p1, v0

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginSvgs:Ljava/util/List;

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object v3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginPaths:Ljava/util/List;

    invoke-static {v2}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->createPathFromPathData(Ljava/lang/String;)Landroid/graphics/Path;

    move-result-object v2

    invoke-interface {v3, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->onMeasure()V

    return-void
.end method

.method public setAlpha(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setAlpha(I)V

    return-void
.end method

.method public setBounds(IIII)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sub-int v0, p3, p1

    sub-int v1, p4, p2

    iget-object v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginPaths:Ljava/util/List;

    if-eqz v2, :cond_2

    invoke-interface {v2}, Ljava/util/List;->size()I

    move-result v2

    if-lez v2, :cond_2

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mWidth:I

    if-ne v0, v2, :cond_1

    iget v2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mHeight:I

    if-eq v1, v2, :cond_2

    :cond_1
    int-to-float p1, v0

    const/high16 p2, 0x3f800000    # 1.0f

    mul-float/2addr p1, p2

    iget p3, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginWidth:I

    int-to-float p3, p3

    div-float/2addr p1, p3

    int-to-float p3, v1

    mul-float/2addr p3, p2

    iget p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginHeight:I

    int-to-float p2, p2

    div-float/2addr p3, p2

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginPaths:Ljava/util/List;

    iget-object p4, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mOrginSvgs:Ljava/util/List;

    invoke-static {p1, p3, p2, p4}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/jMFgF9;->lb6S03(FFLjava/util/List;Ljava/util/List;)Ljava/util/List;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaths:Ljava/util/List;

    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->onMeasure()V

    goto :goto_1

    :cond_2
    invoke-super {p0, p1, p2, p3, p4}, Landroid/graphics/drawable/Drawable;->setBounds(IIII)V

    :goto_1
    return-void
.end method

.method public setBounds(Landroid/graphics/Rect;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p1, Landroid/graphics/Rect;->left:I

    iget v1, p1, Landroid/graphics/Rect;->top:I

    iget v2, p1, Landroid/graphics/Rect;->right:I

    iget p1, p1, Landroid/graphics/Rect;->bottom:I

    invoke-virtual {p0, v0, v1, v2, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->setBounds(IIII)V

    return-void
.end method

.method public setColorFilter(Landroid/graphics/ColorFilter;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mPaint:Landroid/graphics/Paint;

    invoke-virtual {v0, p1}, Landroid/graphics/Paint;->setColorFilter(Landroid/graphics/ColorFilter;)Landroid/graphics/ColorFilter;

    return-void
.end method

.method public setGeometricHeight(I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    int-to-float p1, p1

    mul-float/2addr p1, v1

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr p1, v1

    iget v1, v0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    mul-float/2addr v1, p1

    float-to-int v1, v1

    iget v2, v0, Landroid/graphics/Rect;->top:I

    int-to-float v2, v2

    mul-float/2addr v2, p1

    float-to-int v2, v2

    iget v3, v0, Landroid/graphics/Rect;->right:I

    int-to-float v3, v3

    mul-float/2addr v3, p1

    float-to-int v3, v3

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    int-to-float v0, v0

    mul-float/2addr v0, p1

    float-to-int p1, v0

    invoke-virtual {p0, v1, v2, v3, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->setBounds(IIII)V

    return-void
.end method

.method public setGeometricWidth(I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    const/high16 v1, 0x3f800000    # 1.0f

    int-to-float p1, p1

    mul-float/2addr p1, v1

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr p1, v1

    iget v1, v0, Landroid/graphics/Rect;->left:I

    int-to-float v1, v1

    mul-float/2addr v1, p1

    float-to-int v1, v1

    iget v2, v0, Landroid/graphics/Rect;->top:I

    int-to-float v2, v2

    mul-float/2addr v2, p1

    float-to-int v2, v2

    iget v3, v0, Landroid/graphics/Rect;->right:I

    int-to-float v3, v3

    mul-float/2addr v3, p1

    float-to-int v3, v3

    iget v0, v0, Landroid/graphics/Rect;->bottom:I

    int-to-float v0, v0

    mul-float/2addr v0, p1

    float-to-int p1, v0

    invoke-virtual {p0, v1, v2, v3, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->setBounds(IIII)V

    return-void
.end method

.method public updateCacheStates()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCacheDirty:Z

    return-void
.end method

.method public updateCachedBitmap(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    const/4 p2, 0x0

    invoke-virtual {p1, p2}, Landroid/graphics/Bitmap;->eraseColor(I)V

    new-instance p1, Landroid/graphics/Canvas;

    iget-object p2, p0, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->mCachedBitmap:Landroid/graphics/Bitmap;

    invoke-direct {p1, p2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    invoke-direct {p0, p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->x8QqE4(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public width()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/meqNT7/pKh8V0/eQxOM4;->getBounds()Landroid/graphics/Rect;

    move-result-object v0

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v0

    return v0
.end method
