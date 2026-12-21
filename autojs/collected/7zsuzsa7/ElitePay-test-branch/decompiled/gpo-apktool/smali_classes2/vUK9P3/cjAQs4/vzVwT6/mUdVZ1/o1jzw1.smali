.class public final LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;
.super Landroid/view/View;


# static fields
.field private static final ANIMATION_DELAY:J = 0x50L

.field private static final CURRENT_POINT_OPACITY:I = 0xa0

.field private static final MAX_RESULT_POINTS:I = 0x14

.field private static final POINT_SIZE:I = 0x6


# instance fields
.field private SCAN_VELOCITY:I

.field private cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

.field private lastPossibleResultPoints:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/zxing/ResultPoint;",
            ">;"
        }
    .end annotation
.end field

.field private final maskColor:I

.field private final paint:Landroid/graphics/Paint;

.field private possibleResultPoints:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Lcom/google/zxing/ResultPoint;",
            ">;"
        }
    .end annotation
.end field

.field private resultBitmap:Landroid/graphics/Bitmap;

.field private final resultColor:I

.field private final resultPointColor:I

.field scanLight:Landroid/graphics/Bitmap;

.field private scanLightHeight:I

.field private scanLineTop:I

.field private final statusColor:I


# direct methods
.method public constructor <init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Landroid/view/View;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V

    const/16 p1, 0xa

    iput p1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->SCAN_VELOCITY:I

    const/16 p2, 0x14

    iput p2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLightHeight:I

    new-instance p2, Landroid/graphics/Paint;

    const/4 v0, 0x1

    invoke-direct {p2, v0}, Landroid/graphics/Paint;-><init>(I)V

    iput-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    const v0, 0x7f0502fc

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->maskColor:I

    const v0, 0x7f0502e1

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultColor:I

    const v0, 0x7f0502d6

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultPointColor:I

    const v0, 0x7f0502ea

    invoke-virtual {p2, v0}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->statusColor:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0, p1}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->possibleResultPoints:Ljava/util/List;

    const/4 p1, 0x0

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->lastPossibleResultPoints:Ljava/util/List;

    const p1, 0x7f070287

    invoke-static {p2, p1}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLight:Landroid/graphics/Bitmap;

    return-void
.end method

.method private sa2Q46(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    if-eqz v0, :cond_3

    iget v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->SCAN_VELOCITY:I

    add-int/2addr v0, v1

    iget v1, p2, Landroid/graphics/Rect;->bottom:I

    if-lt v0, v1, :cond_1

    goto :goto_2

    :cond_1
    iget v0, p2, Landroid/graphics/Rect;->bottom:I

    iget v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    sub-int/2addr v0, v1

    div-int/lit8 v0, v0, 0xc

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->SCAN_VELOCITY:I

    const/16 v1, 0xa

    if-le v0, v1, :cond_2

    int-to-double v0, v0

    invoke-static {v0, v1}, Ljava/lang/Math;->ceil(D)D

    move-result-wide v0

    goto :goto_1

    :cond_2
    const-wide/high16 v0, 0x4024000000000000L    # 10.0

    :goto_1
    double-to-int v0, v0

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->SCAN_VELOCITY:I

    iget v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    add-int/2addr v1, v0

    iput v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    goto :goto_3

    :cond_3
    :goto_2
    iget v0, p2, Landroid/graphics/Rect;->top:I

    iput v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    :goto_3
    new-instance v0, Landroid/graphics/Rect;

    iget v1, p2, Landroid/graphics/Rect;->left:I

    iget v2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    iget p2, p2, Landroid/graphics/Rect;->right:I

    iget v3, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLineTop:I

    iget v4, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLightHeight:I

    add-int/2addr v3, v4

    invoke-direct {v0, v1, v2, p2, v3}, Landroid/graphics/Rect;-><init>(IIII)V

    iget-object p2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->scanLight:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, p2, v1, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    return-void
.end method

.method private u2pSR9(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/4 v1, -0x1

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setColor(I)V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    sget-object v1, Landroid/graphics/Paint$Style;->FILL:Landroid/graphics/Paint$Style;

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStyle(Landroid/graphics/Paint$Style;)V

    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/high16 v1, 0x3f800000    # 1.0f

    invoke-virtual {v0, v1}, Landroid/graphics/Paint;->setStrokeWidth(F)V

    invoke-virtual {p2}, Landroid/graphics/Rect;->width()I

    move-result v0

    int-to-double v0, v0

    const-wide v2, 0x3fb999999999999aL    # 0.1

    mul-double/2addr v0, v2

    double-to-int v0, v0

    int-to-double v1, v0

    const-wide v3, 0x3fc999999999999aL    # 0.2

    mul-double/2addr v1, v3

    double-to-int v1, v1

    const/16 v2, 0xf

    if-le v1, v2, :cond_1

    move v1, v2

    :cond_1
    iget v2, p2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v2, v1

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->left:I

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    add-int/2addr v2, v0

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    move-object v3, p1

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v2, v1

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    sub-int/2addr v2, v1

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->left:I

    add-int/2addr v2, v0

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->right:I

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->right:I

    add-int/2addr v2, v1

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    add-int/2addr v2, v0

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->right:I

    sub-int/2addr v2, v0

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    sub-int/2addr v2, v1

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->right:I

    add-int/2addr v2, v1

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->top:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v2, v1

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v2, v2, 0x12c

    sub-int/2addr v2, v0

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->left:I

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->left:I

    sub-int/2addr v2, v1

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->left:I

    add-int/2addr v2, v0

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v2, v2, 0x12c

    add-int/2addr v2, v1

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->right:I

    int-to-float v4, v2

    iget v2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v2, v2, 0x12c

    sub-int/2addr v2, v0

    int-to-float v5, v2

    iget v2, p2, Landroid/graphics/Rect;->right:I

    add-int/2addr v2, v1

    int-to-float v6, v2

    iget v2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v2, v2, 0x12c

    int-to-float v7, v2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v2, p2, Landroid/graphics/Rect;->right:I

    sub-int/2addr v2, v0

    int-to-float v4, v2

    iget v0, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v0, v0, 0x12c

    int-to-float v5, v0

    iget v0, p2, Landroid/graphics/Rect;->right:I

    add-int/2addr v0, v1

    int-to-float v6, v0

    iget p2, p2, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 p2, p2, 0x12c

    add-int/2addr p2, v1

    int-to-float v7, p2

    iget-object v8, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    return-void
.end method


# virtual methods
.method public addPossibleResultPoint(Lcom/google/zxing/ResultPoint;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->possibleResultPoints:Ljava/util/List;

    monitor-enter v0

    :try_start_0
    invoke-interface {v0, p1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result p1

    const/16 v1, 0x14

    if-le p1, v1, :cond_1

    add-int/lit8 p1, p1, -0xa

    const/4 v1, 0x0

    invoke-interface {v0, v1, p1}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->clear()V

    :cond_1
    monitor-exit v0

    return-void

    :catchall_0
    move-exception p1

    monitor-exit v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    throw p1
.end method

.method public drawResultBitmap(Landroid/graphics/Bitmap;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultBitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->invalidate()V

    return-void
.end method

.method public drawViewfinder()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultBitmap:Landroid/graphics/Bitmap;

    const/4 v1, 0x0

    iput-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultBitmap:Landroid/graphics/Bitmap;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, Landroid/graphics/Bitmap;->recycle()V

    :cond_1
    invoke-virtual {p0}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->invalidate()V

    return-void
.end method

.method public onDraw(Landroid/graphics/Canvas;)V
    .locals 12

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {v0}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->getFramingRect()Landroid/graphics/Rect;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    invoke-virtual {v1}, LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;->getFramingRectInPreview()Landroid/graphics/Rect;

    move-result-object v1

    if-eqz v0, :cond_8

    if-nez v1, :cond_2

    goto/16 :goto_6

    :cond_2
    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v2

    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    move-result v3

    iget-object v4, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    iget v5, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->maskColor:I

    invoke-virtual {v4, v5}, Landroid/graphics/Paint;->setColor(I)V

    int-to-float v2, v2

    iget v4, v0, Landroid/graphics/Rect;->top:I

    add-int/lit16 v4, v4, 0x12c

    int-to-float v10, v4

    iget-object v11, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/4 v7, 0x0

    const/4 v8, 0x0

    move-object v6, p1

    move v9, v2

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v4, v0, Landroid/graphics/Rect;->top:I

    add-int/lit16 v4, v4, 0x12c

    int-to-float v7, v4

    iget v4, v0, Landroid/graphics/Rect;->left:I

    int-to-float v8, v4

    iget v4, v0, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v4, v4, 0x12d

    int-to-float v9, v4

    iget-object v10, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/4 v6, 0x0

    move-object v5, p1

    invoke-virtual/range {v5 .. v10}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v4, v0, Landroid/graphics/Rect;->right:I

    add-int/lit8 v4, v4, 0x1

    int-to-float v7, v4

    iget v4, v0, Landroid/graphics/Rect;->top:I

    add-int/lit16 v4, v4, 0x12c

    int-to-float v8, v4

    iget v4, v0, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v4, v4, 0x12d

    int-to-float v10, v4

    iget-object v11, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    move-object v6, p1

    move v9, v2

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget v4, v0, Landroid/graphics/Rect;->bottom:I

    add-int/lit16 v4, v4, 0x12d

    int-to-float v8, v4

    add-int/lit16 v3, v3, 0x12c

    int-to-float v10, v3

    iget-object v11, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/4 v7, 0x0

    invoke-virtual/range {v6 .. v11}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultBitmap:Landroid/graphics/Bitmap;

    const/4 v3, 0x0

    const/16 v4, 0xa0

    if-eqz v2, :cond_3

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual {v1, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultBitmap:Landroid/graphics/Bitmap;

    iget-object v2, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual {p1, v1, v3, v0, v2}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;Landroid/graphics/Rect;Landroid/graphics/Rect;Landroid/graphics/Paint;)V

    goto/16 :goto_5

    :cond_3
    invoke-direct {p0, p1, v0}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->u2pSR9(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V

    invoke-direct {p0, p1, v0}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->sa2Q46(Landroid/graphics/Canvas;Landroid/graphics/Rect;)V

    invoke-virtual {v0}, Landroid/graphics/Rect;->width()I

    move-result v2

    int-to-float v2, v2

    invoke-virtual {v1}, Landroid/graphics/Rect;->width()I

    move-result v5

    int-to-float v5, v5

    div-float/2addr v2, v5

    invoke-virtual {v0}, Landroid/graphics/Rect;->height()I

    move-result v5

    int-to-float v5, v5

    invoke-virtual {v1}, Landroid/graphics/Rect;->height()I

    move-result v1

    int-to-float v1, v1

    div-float/2addr v5, v1

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->possibleResultPoints:Ljava/util/List;

    iget-object v6, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->lastPossibleResultPoints:Ljava/util/List;

    iget v7, v0, Landroid/graphics/Rect;->left:I

    iget v8, v0, Landroid/graphics/Rect;->top:I

    invoke-interface {v1}, Ljava/util/List;->isEmpty()Z

    move-result v9

    if-eqz v9, :cond_4

    iput-object v3, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->lastPossibleResultPoints:Ljava/util/List;

    goto :goto_2

    :cond_4
    new-instance v3, Ljava/util/ArrayList;

    const/4 v9, 0x5

    invoke-direct {v3, v9}, Ljava/util/ArrayList;-><init>(I)V

    iput-object v3, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->possibleResultPoints:Ljava/util/List;

    iput-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->lastPossibleResultPoints:Ljava/util/List;

    iget-object v3, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object v3, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    iget v4, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultPointColor:I

    invoke-virtual {v3, v4}, Landroid/graphics/Paint;->setColor(I)V

    monitor-enter v1

    :try_start_0
    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v3

    :goto_1
    invoke-interface {v3}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-eqz v4, :cond_5

    invoke-interface {v3}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, Lcom/google/zxing/ResultPoint;

    invoke-virtual {v4}, Lcom/google/zxing/ResultPoint;->getX()F

    move-result v9

    mul-float/2addr v9, v2

    float-to-int v9, v9

    add-int/2addr v9, v7

    int-to-float v9, v9

    invoke-virtual {v4}, Lcom/google/zxing/ResultPoint;->getY()F

    move-result v4

    mul-float/2addr v4, v5

    float-to-int v4, v4

    add-int/2addr v4, v8

    int-to-float v4, v4

    iget-object v10, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/high16 v11, 0x40c00000    # 6.0f

    invoke-virtual {p1, v9, v4, v11, v10}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    goto :goto_1

    :cond_5
    monitor-exit v1
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_1

    :goto_2
    if-eqz v6, :cond_7

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/16 v3, 0x50

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setAlpha(I)V

    iget-object v1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    iget v3, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->resultPointColor:I

    invoke-virtual {v1, v3}, Landroid/graphics/Paint;->setColor(I)V

    monitor-enter v6

    :try_start_1
    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    :goto_3
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_6

    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Lcom/google/zxing/ResultPoint;

    invoke-virtual {v3}, Lcom/google/zxing/ResultPoint;->getX()F

    move-result v4

    mul-float/2addr v4, v2

    float-to-int v4, v4

    add-int/2addr v4, v7

    int-to-float v4, v4

    invoke-virtual {v3}, Lcom/google/zxing/ResultPoint;->getY()F

    move-result v3

    mul-float/2addr v3, v5

    float-to-int v3, v3

    add-int/2addr v3, v8

    int-to-float v3, v3

    iget-object v9, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->paint:Landroid/graphics/Paint;

    const/high16 v10, 0x40400000    # 3.0f

    invoke-virtual {p1, v4, v3, v10, v9}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    goto :goto_3

    :cond_6
    monitor-exit v6

    goto :goto_4

    :catchall_0
    move-exception p1

    monitor-exit v6
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    throw p1

    :cond_7
    :goto_4
    iget p1, v0, Landroid/graphics/Rect;->left:I

    add-int/lit8 v4, p1, -0x6

    iget p1, v0, Landroid/graphics/Rect;->top:I

    add-int/lit8 v5, p1, -0x6

    iget p1, v0, Landroid/graphics/Rect;->right:I

    add-int/lit8 v6, p1, 0x6

    iget p1, v0, Landroid/graphics/Rect;->bottom:I

    add-int/lit8 v7, p1, 0x6

    const-wide/16 v2, 0x50

    move-object v1, p0

    invoke-virtual/range {v1 .. v7}, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->postInvalidateDelayed(JIIII)V

    :goto_5
    return-void

    :catchall_1
    move-exception p1

    :try_start_2
    monitor-exit v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_1

    throw p1

    :cond_8
    :goto_6
    return-void
.end method

.method public setCameraManager(LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/cjAQs4/vzVwT6/mUdVZ1/o1jzw1;->cameraManager:LvUK9P3/cjAQs4/vzVwT6/xB64a0/vQ7bd2;

    return-void
.end method
