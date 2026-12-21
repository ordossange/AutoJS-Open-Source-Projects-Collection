.class public LvUK9P3/vj/teUXU7/daLbx7/mndcG5;
.super Landroid/widget/RelativeLayout;

# interfaces
.implements Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;,
        LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;,
        LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;,
        LvUK9P3/vj/teUXU7/daLbx7/mndcG5$cEE2p5;
    }
.end annotation


# static fields
.field private static final SHOW_GUIDE_PREFIX:Ljava/lang/String;


# instance fields
.field private final TAG:Ljava/lang/String;

.field private backgroundColor:I

.field private bitmap:Landroid/graphics/Bitmap;

.field private center:[I

.field private customGuideView:Landroid/view/View;

.field private direction:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

.field private first:Z

.field private guideViewLayout:Landroid/widget/RelativeLayout;

.field private isMeasured:Z

.field private location:[I

.field private mBackgroundPaint:Landroid/graphics/Paint;

.field private mCirclePaint:Landroid/graphics/Paint;

.field private mContent:Landroid/content/Context;

.field private mViews:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Landroid/view/View;",
            ">;"
        }
    .end annotation
.end field

.field private myShape:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

.field needDraw:Z

.field private offsetX:I

.field private offsetY:I

.field private onClickExit:Z

.field private onclickListener:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;

.field private porterDuffXfermode:Landroid/graphics/PorterDuffXfermode;

.field private radius:I

.field private targetView:Landroid/view/View;

.field private temp:Landroid/graphics/Canvas;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "DDLG"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->SHOW_GUIDE_PREFIX:Ljava/lang/String;

    return-void
.end method

.method public constructor <init>(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, Landroid/widget/RelativeLayout;-><init>(Landroid/content/Context;)V

    invoke-virtual {p0}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Class;->getSimpleName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->first:Z

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->needDraw:Z

    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mContent:Landroid/content/Context;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->init()V

    return-void
.end method

.method private a1dUj2()V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const-string v1, "DDLZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    const/4 v1, -0x2

    invoke-direct {v0, v1, v1}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    const/4 v3, 0x1

    aget v2, v2, v3

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    add-int/2addr v2, v4

    add-int/lit8 v2, v2, 0xa

    const/4 v4, 0x0

    invoke-virtual {v0, v4, v2, v4, v4}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->customGuideView:Landroid/view/View;

    if-eqz v2, :cond_2

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->direction:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    if-eqz v2, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->getWidth()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->getHeight()I

    move-result v2

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v4, v5, v4

    iget v6, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    sub-int v7, v4, v6

    add-int/2addr v4, v6

    aget v5, v5, v3

    sub-int v8, v5, v6

    add-int/2addr v5, v6

    sget-object v6, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$Direction:[I

    iget-object v9, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->direction:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    invoke-virtual {v9}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;->ordinal()I

    move-result v9

    aget v6, v6, v9

    const/4 v9, 0x5

    packed-switch v6, :pswitch_data_0

    goto/16 :goto_1

    :pswitch_0
    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    add-int v2, v4, v1

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    add-int/2addr v5, v3

    neg-int v4, v4

    sub-int/2addr v4, v1

    neg-int v1, v8

    sub-int/2addr v1, v3

    invoke-virtual {v0, v2, v5, v4, v1}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto/16 :goto_1

    :pswitch_1
    const/16 v1, 0x50

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setGravity(I)V

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    add-int v3, v4, v1

    iget v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    sub-int v6, v5, v2

    add-int/2addr v6, v8

    neg-int v4, v4

    sub-int/2addr v4, v1

    sub-int/2addr v2, v8

    sub-int/2addr v2, v5

    invoke-virtual {v0, v3, v6, v4, v2}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto/16 :goto_1

    :pswitch_2
    invoke-virtual {p0, v9}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setGravity(I)V

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    sub-int v3, v2, v1

    add-int/2addr v3, v7

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    add-int v6, v5, v4

    sub-int/2addr v1, v7

    sub-int/2addr v1, v2

    neg-int v2, v5

    sub-int/2addr v2, v4

    invoke-virtual {v0, v3, v6, v1, v2}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto :goto_1

    :pswitch_3
    const/16 v3, 0x55

    invoke-virtual {p0, v3}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setGravity(I)V

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    sub-int v4, v3, v1

    add-int/2addr v4, v7

    iget v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    sub-int v6, v5, v2

    add-int/2addr v6, v8

    sub-int/2addr v1, v7

    sub-int/2addr v1, v3

    sub-int/2addr v2, v8

    sub-int/2addr v2, v5

    invoke-virtual {v0, v4, v6, v1, v2}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto :goto_1

    :pswitch_4
    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    add-int v2, v4, v1

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    add-int v5, v8, v3

    neg-int v4, v4

    sub-int/2addr v4, v1

    neg-int v1, v8

    sub-int/2addr v1, v3

    invoke-virtual {v0, v2, v5, v4, v1}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto :goto_1

    :pswitch_5
    invoke-virtual {p0, v3}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setGravity(I)V

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    add-int v3, v5, v2

    neg-int v4, v1

    neg-int v5, v5

    sub-int/2addr v5, v2

    invoke-virtual {v0, v1, v3, v4, v5}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto :goto_1

    :pswitch_6
    invoke-virtual {p0, v9}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setGravity(I)V

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    sub-int v3, v2, v1

    add-int/2addr v3, v7

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    add-int v5, v8, v4

    sub-int/2addr v1, v7

    sub-int/2addr v1, v2

    neg-int v2, v8

    sub-int/2addr v2, v4

    invoke-virtual {v0, v3, v5, v1, v2}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto :goto_1

    :pswitch_7
    const/16 v1, 0x51

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setGravity(I)V

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    sub-int v4, v3, v2

    add-int/2addr v4, v8

    neg-int v5, v1

    sub-int/2addr v2, v8

    sub-int/2addr v2, v3

    invoke-virtual {v0, v1, v4, v5, v2}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/widget/RelativeLayout$LayoutParams;

    invoke-direct {v0, v1, v1}, Landroid/widget/RelativeLayout$LayoutParams;-><init>(II)V

    iget v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    neg-int v3, v1

    neg-int v4, v2

    invoke-virtual {v0, v1, v2, v3, v4}, Landroid/widget/RelativeLayout$LayoutParams;->setMargins(IIII)V

    :goto_1
    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->customGuideView:Landroid/view/View;

    invoke-virtual {p0, v1, v0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->addView(Landroid/view/View;Landroid/view/ViewGroup$LayoutParams;)V

    :cond_2
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x1
        :pswitch_7
        :pswitch_6
        :pswitch_5
        :pswitch_4
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;)LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->onclickListener:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->yXeFE7()V

    return-void
.end method

.method private drawBackground(Landroid/graphics/Canvas;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const-string v1, "DDLz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->needDraw:Z

    invoke-virtual {p1}, Landroid/graphics/Canvas;->getWidth()I

    move-result v1

    invoke-virtual {p1}, Landroid/graphics/Canvas;->getHeight()I

    move-result v2

    sget-object v3, Landroid/graphics/Bitmap$Config;->ARGB_8888:Landroid/graphics/Bitmap$Config;

    invoke-static {v1, v2, v3}, Landroid/graphics/Bitmap;->createBitmap(IILandroid/graphics/Bitmap$Config;)Landroid/graphics/Bitmap;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->bitmap:Landroid/graphics/Bitmap;

    new-instance v1, Landroid/graphics/Canvas;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->bitmap:Landroid/graphics/Bitmap;

    invoke-direct {v1, v2}, Landroid/graphics/Canvas;-><init>(Landroid/graphics/Bitmap;)V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    new-instance v1, Landroid/graphics/Paint;

    invoke-direct {v1}, Landroid/graphics/Paint;-><init>()V

    iget v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->backgroundColor:I

    if-eqz v2, :cond_1

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0502e9

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/graphics/Paint;->setColor(I)V

    :goto_1
    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    invoke-virtual {v3}, Landroid/graphics/Canvas;->getWidth()I

    move-result v2

    int-to-float v6, v2

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    invoke-virtual {v2}, Landroid/graphics/Canvas;->getHeight()I

    move-result v2

    int-to-float v7, v2

    const/4 v4, 0x0

    const/4 v5, 0x0

    move-object v8, v1

    invoke-virtual/range {v3 .. v8}, Landroid/graphics/Canvas;->drawRect(FFFFLandroid/graphics/Paint;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    if-nez v2, :cond_2

    new-instance v2, Landroid/graphics/Paint;

    invoke-direct {v2}, Landroid/graphics/Paint;-><init>()V

    iput-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    :cond_2
    new-instance v2, Landroid/graphics/PorterDuffXfermode;

    sget-object v3, Landroid/graphics/PorterDuff$Mode;->SRC_OUT:Landroid/graphics/PorterDuff$Mode;

    invoke-direct {v2, v3}, Landroid/graphics/PorterDuffXfermode;-><init>(Landroid/graphics/PorterDuff$Mode;)V

    iput-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->porterDuffXfermode:Landroid/graphics/PorterDuffXfermode;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    invoke-virtual {v3, v2}, Landroid/graphics/Paint;->setXfermode(Landroid/graphics/Xfermode;)Landroid/graphics/Xfermode;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    const/4 v3, 0x1

    invoke-virtual {v2, v3}, Landroid/graphics/Paint;->setAntiAlias(Z)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->myShape:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    if-eqz v2, :cond_6

    new-instance v2, Landroid/graphics/RectF;

    invoke-direct {v2}, Landroid/graphics/RectF;-><init>()V

    sget-object v4, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$2;->$SwitchMap$com$vj$gcashperaoutlet$widget$GuideView$MyShape:[I

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->myShape:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;->ordinal()I

    move-result v5

    aget v4, v4, v5

    if-eq v4, v3, :cond_5

    const/4 v5, 0x2

    if-eq v4, v5, :cond_4

    const/4 v5, 0x3

    if-eq v4, v5, :cond_3

    goto/16 :goto_2

    :cond_3
    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v4, v4, v0

    add-int/lit16 v4, v4, -0x96

    int-to-float v4, v4

    iput v4, v2, Landroid/graphics/RectF;->left:F

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v4, v4, v3

    add-int/lit8 v4, v4, -0x32

    int-to-float v4, v4

    iput v4, v2, Landroid/graphics/RectF;->top:F

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v0, v4, v0

    add-int/lit16 v0, v0, 0x96

    int-to-float v0, v0

    iput v0, v2, Landroid/graphics/RectF;->right:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v0, v0, v3

    add-int/lit8 v0, v0, 0x32

    int-to-float v0, v0

    iput v0, v2, Landroid/graphics/RectF;->bottom:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    iget v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    int-to-float v4, v3

    int-to-float v3, v3

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v2, v4, v3, v5}, Landroid/graphics/Canvas;->drawRoundRect(Landroid/graphics/RectF;FFLandroid/graphics/Paint;)V

    goto :goto_2

    :cond_4
    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v4, v4, v0

    add-int/lit16 v4, v4, -0x96

    int-to-float v4, v4

    iput v4, v2, Landroid/graphics/RectF;->left:F

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v4, v4, v3

    add-int/lit8 v4, v4, -0x32

    int-to-float v4, v4

    iput v4, v2, Landroid/graphics/RectF;->top:F

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v0, v4, v0

    add-int/lit16 v0, v0, 0x96

    int-to-float v0, v0

    iput v0, v2, Landroid/graphics/RectF;->right:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v0, v0, v3

    add-int/lit8 v0, v0, 0x32

    int-to-float v0, v0

    iput v0, v2, Landroid/graphics/RectF;->bottom:F

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    invoke-virtual {v0, v2, v3}, Landroid/graphics/Canvas;->drawOval(Landroid/graphics/RectF;Landroid/graphics/Paint;)V

    goto :goto_2

    :cond_5
    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v0, v4, v0

    int-to-float v0, v0

    aget v3, v4, v3

    int-to-float v3, v3

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    int-to-float v4, v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    invoke-virtual {v2, v0, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    goto :goto_2

    :cond_6
    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    aget v0, v4, v0

    int-to-float v0, v0

    aget v3, v4, v3

    int-to-float v3, v3

    iget v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    int-to-float v4, v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    invoke-virtual {v2, v0, v3, v4, v5}, Landroid/graphics/Canvas;->drawCircle(FFFLandroid/graphics/Paint;)V

    :goto_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->bitmap:Landroid/graphics/Bitmap;

    const/4 v2, 0x0

    invoke-virtual {p1, v0, v2, v2, v1}, Landroid/graphics/Canvas;->drawBitmap(Landroid/graphics/Bitmap;FFLandroid/graphics/Paint;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->bitmap:Landroid/graphics/Bitmap;

    invoke-virtual {p1}, Landroid/graphics/Bitmap;->recycle()V

    return-void
.end method

.method private init()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method private lkE661()[I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    new-array v0, v0, [I

    const/4 v1, 0x0

    const/4 v2, -0x1

    aput v2, v0, v1

    const/4 v3, 0x1

    aput v2, v0, v3

    iget-boolean v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->isMeasured:Z

    if-eqz v2, :cond_1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v2}, Landroid/view/View;->getWidth()I

    move-result v2

    aput v2, v0, v1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v1}, Landroid/view/View;->getHeight()I

    move-result v1

    aput v1, v0, v3

    :cond_1
    return-object v0
.end method

.method private u13im6()I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->isMeasured:Z

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->lkE661()[I

    move-result-object v0

    const/4 v1, 0x0

    aget v1, v0, v1

    const/4 v2, 0x1

    aget v0, v0, v2

    mul-int/2addr v1, v1

    mul-int/2addr v0, v0

    add-int/2addr v1, v0

    int-to-double v0, v1

    invoke-static {v0, v1}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v0

    const-wide/high16 v2, 0x4000000000000000L    # 2.0

    div-double/2addr v0, v2

    double-to-int v0, v0

    return v0

    :cond_1
    const/4 v0, -0x1

    return v0
.end method

.method private vZm1s0(Landroid/view/View;)Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDLh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method private yXeFE7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->onClickExit:Z

    new-instance v1, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;

    invoke-direct {v1, p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5$1;-><init>(LvUK9P3/vj/teUXU7/daLbx7/mndcG5;Z)V

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private yxk3A9()Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    if-nez v0, :cond_1

    const/4 v0, 0x1

    return v0

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mContent:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->vZm1s0(Landroid/view/View;)Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences;->getBoolean(Ljava/lang/String;Z)Z

    move-result v0

    return v0
.end method


# virtual methods
.method public getCenter()[I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    return-object v0
.end method

.method public getLocation()[I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->location:[I

    return-object v0
.end method

.method public getRadius()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    return v0
.end method

.method public getTargetView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    return-object v0
.end method

.method public hide()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const-string v1, "DDLp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->customGuideView:Landroid/view/View;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->removeOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->removeAllViews()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mContent:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    invoke-virtual {v0, p0}, Landroid/widget/FrameLayout;->removeView(Landroid/view/View;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->restoreState()V

    :cond_1
    return-void
.end method

.method protected onDraw(Landroid/graphics/Canvas;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Landroid/widget/RelativeLayout;->onDraw(Landroid/graphics/Canvas;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const-string v1, "DDLy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->isMeasured:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    if-nez v0, :cond_2

    return-void

    :cond_2
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->drawBackground(Landroid/graphics/Canvas;)V

    return-void
.end method

.method public onGlobalLayout()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->isMeasured:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getHeight()I

    move-result v0

    const/4 v1, 0x1

    if-lez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v0}, Landroid/view/View;->getWidth()I

    move-result v0

    if-lez v0, :cond_2

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->isMeasured:Z

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    if-nez v0, :cond_3

    const/4 v0, 0x2

    new-array v2, v0, [I

    iput-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->location:[I

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v3, v2}, Landroid/view/View;->getLocationInWindow([I)V

    new-array v2, v0, [I

    iput-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->location:[I

    const/4 v4, 0x0

    aget v3, v3, v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v5}, Landroid/view/View;->getWidth()I

    move-result v5

    div-int/2addr v5, v0

    add-int/2addr v3, v5

    aput v3, v2, v4

    iget-object v2, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    iget-object v3, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->location:[I

    aget v3, v3, v1

    iget-object v4, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-virtual {v4}, Landroid/view/View;->getHeight()I

    move-result v4

    div-int/2addr v4, v0

    add-int/2addr v3, v4

    aput v3, v2, v1

    :cond_3
    iget v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    if-nez v0, :cond_4

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->u13im6()I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    :cond_4
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->a1dUj2()V

    return-void
.end method

.method public restoreState()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const-string v1, "DDLl"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    iput v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    const/4 v1, 0x0

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mCirclePaint:Landroid/graphics/Paint;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mBackgroundPaint:Landroid/graphics/Paint;

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->isMeasured:Z

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->porterDuffXfermode:Landroid/graphics/PorterDuffXfermode;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->bitmap:Landroid/graphics/Bitmap;

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->needDraw:Z

    iput-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->temp:Landroid/graphics/Canvas;

    return-void
.end method

.method public setBgColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->backgroundColor:I

    return-void
.end method

.method public setCenter([I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->center:[I

    return-void
.end method

.method public setCustomGuideView(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->customGuideView:Landroid/view/View;

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->first:Z

    if-nez p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->restoreState()V

    :cond_1
    return-void
.end method

.method public setDirection(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->direction:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fc1t91;

    return-void
.end method

.method public setLocation([I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->location:[I

    return-void
.end method

.method public setOffsetX(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetX:I

    return-void
.end method

.method public setOffsetY(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->offsetY:I

    return-void
.end method

.method public setOnClickExit(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->onClickExit:Z

    return-void
.end method

.method public setOnclickListener(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->onclickListener:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$fidg69;

    return-void
.end method

.method public setRadius(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->radius:I

    return-void
.end method

.method public setShape(LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->myShape:LvUK9P3/vj/teUXU7/daLbx7/mndcG5$urx7J2;

    return-void
.end method

.method public setTargetView(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    return-void
.end method

.method public show()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const-string v1, "DDLq"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Landroid/util/Log;->v(Ljava/lang/String;Ljava/lang/String;)I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->yxk3A9()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, Landroid/view/View;->getViewTreeObserver()Landroid/view/ViewTreeObserver;

    move-result-object v0

    invoke-virtual {v0, p0}, Landroid/view/ViewTreeObserver;->addOnGlobalLayoutListener(Landroid/view/ViewTreeObserver$OnGlobalLayoutListener;)V

    :cond_2
    const v0, 0x7f0502f7

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mContent:Landroid/content/Context;

    check-cast v0, Landroid/app/Activity;

    invoke-virtual {v0}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/FrameLayout;

    invoke-virtual {v0, p0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->first:Z

    return-void
.end method

.method public showOnce()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->mContent:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->TAG:Ljava/lang/String;

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Context;->getSharedPreferences(Ljava/lang/String;I)Landroid/content/SharedPreferences;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences;->edit()Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->targetView:Landroid/view/View;

    invoke-direct {p0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mndcG5;->vZm1s0(Landroid/view/View;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-interface {v0, v1, v2}, Landroid/content/SharedPreferences$Editor;->putBoolean(Ljava/lang/String;Z)Landroid/content/SharedPreferences$Editor;

    move-result-object v0

    invoke-interface {v0}, Landroid/content/SharedPreferences$Editor;->commit()Z

    :cond_1
    return-void
.end method
