.class public LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$cEE2p5;
    }
.end annotation


# instance fields
.field public animationID:I

.field public backgroundViewColor:I

.field public backgroundWindowColor:I

.field public cancelable:Z

.field public canceledOnTouchOutside:Z

.field public cornerRadius:F

.field public imgHeight:I

.field public imgWidth:I

.field public minHeight:I

.field public minWidth:I

.field public onDialogDismissListener:LvUK9P3/pSurk4/fT7l43/mgSyt4/wtlzh9;

.field public paddingBottom:I

.field public paddingLeft:I

.field public paddingRight:I

.field public paddingTop:I

.field public progressColor:I

.field public progressRimColor:I

.field public progressRimWidth:I

.field public progressSize:F

.field public progressWidth:F

.field public strokeColor:I

.field public strokeWidth:F

.field public textColor:I

.field public textSize:F

.field public windowFullscreen:Z


# direct methods
.method private constructor <init>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->windowFullscreen:Z

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->canceledOnTouchOutside:Z

    iput-boolean v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cancelable:Z

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundWindowColor:I

    const-string v1, "nSn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Landroid/graphics/Color;->parseColor(Ljava/lang/String;)I

    move-result v1

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->backgroundViewColor:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeColor:I

    const/high16 v1, 0x41000000    # 8.0f

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->cornerRadius:F

    const/4 v1, 0x0

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->strokeWidth:F

    const/4 v1, -0x1

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressColor:I

    const/high16 v2, 0x40000000    # 2.0f

    iput v2, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressWidth:F

    const/high16 v2, 0x42340000    # 45.0f

    iput v2, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressSize:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressRimColor:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->progressRimWidth:I

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textColor:I

    const/high16 v1, 0x41400000    # 12.0f

    iput v1, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->textSize:F

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->animationID:I

    const/16 v0, 0xc

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingLeft:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingTop:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingRight:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->paddingBottom:I

    const/16 v0, 0x28

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgWidth:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->imgHeight:I

    const/16 v0, 0x5a

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minWidth:I

    iput v0, p0, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;->minHeight:I

    return-void
.end method

.method synthetic constructor <init>(LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/pSurk4/fT7l43/cXvnt7/ofu051;-><init>()V

    return-void
.end method
