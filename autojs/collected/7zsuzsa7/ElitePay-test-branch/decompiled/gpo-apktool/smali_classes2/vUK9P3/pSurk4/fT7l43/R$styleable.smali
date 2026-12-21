.class public final LvUK9P3/pSurk4/fT7l43/R$styleable;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/pSurk4/fT7l43/R;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "orZul3"
.end annotation


# static fields
.field public static final MNHudCircularProgressBar:[I

.field public static final MNHudCircularProgressBar_mn_background_progressbar_color:I = 0x0

.field public static final MNHudCircularProgressBar_mn_background_progressbar_width:I = 0x1

.field public static final MNHudCircularProgressBar_mn_progress:I = 0x2

.field public static final MNHudCircularProgressBar_mn_progressbar_color:I = 0x3

.field public static final MNHudCircularProgressBar_mn_progressbar_width:I = 0x4

.field public static final MNHudProgressWheel:[I

.field public static final MNHudProgressWheel_mn_barColor:I = 0x0

.field public static final MNHudProgressWheel_mn_barSpinCycleTime:I = 0x1

.field public static final MNHudProgressWheel_mn_barWidth:I = 0x2

.field public static final MNHudProgressWheel_mn_circleRadius:I = 0x3

.field public static final MNHudProgressWheel_mn_fillRadius:I = 0x4

.field public static final MNHudProgressWheel_mn_linearProgress:I = 0x5

.field public static final MNHudProgressWheel_mn_progressIndeterminate:I = 0x6

.field public static final MNHudProgressWheel_mn_rimColor:I = 0x7

.field public static final MNHudProgressWheel_mn_rimWidth:I = 0x8

.field public static final MNHudProgressWheel_mn_spinSpeed:I = 0x9


# direct methods
.method public static constructor <clinit>()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f03030b

    const v1, 0x7f03030c

    const v2, 0x7f030301

    const v3, 0x7f030302

    const v4, 0x7f030309

    filled-new-array {v2, v3, v4, v0, v1}, [I

    move-result-object v0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudCircularProgressBar:[I

    const/16 v0, 0xa

    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/R$styleable;->MNHudProgressWheel:[I

    return-void

    :array_0
    .array-data 4
        0x7f030303
        0x7f030304
        0x7f030305
        0x7f030306
        0x7f030307
        0x7f030308
        0x7f03030a
        0x7f03030d
        0x7f03030e
        0x7f03030f
    .end array-data
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
