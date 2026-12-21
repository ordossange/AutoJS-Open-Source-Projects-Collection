.class public LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$cEE2p5;,
        LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;
    }
.end annotation


# instance fields
.field public imgHeight:I

.field public imgWidth:I

.field public paddingBottom:I

.field public paddingLeft:I

.field public paddingRight:I

.field public paddingTop:I

.field public toastBackgroundColor:I

.field public toastBackgroundCornerRadius:F

.field public toastBackgroundStrokeColor:I

.field public toastBackgroundStrokeWidth:F

.field public toastGravity:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;

.field public toastIcon:Landroid/graphics/drawable/Drawable;

.field public toastTextColor:I

.field public toastTextSize:F


# direct methods
.method private constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/high16 v0, 0x41500000    # 13.0f

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastTextSize:F

    const-string v0, "nSD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastTextColor:I

    const-string v0, "nS7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundColor:I

    const/high16 v0, 0x40800000    # 4.0f

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundCornerRadius:F

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundStrokeWidth:F

    const-string v0, "nS8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastBackgroundStrokeColor:I

    sget-object v0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;->BOTTOM:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastGravity:LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$zx8SD4;

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->toastIcon:Landroid/graphics/drawable/Drawable;

    const/16 v0, 0x14

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingLeft:I

    const/16 v1, 0xc

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingTop:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingRight:I

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->paddingBottom:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->imgWidth:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;->imgHeight:I

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/xwETG1;-><init>()V

    return-void
.end method
