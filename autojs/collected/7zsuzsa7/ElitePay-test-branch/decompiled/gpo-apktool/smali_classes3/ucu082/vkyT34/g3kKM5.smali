.class public Lucu082/vkyT34/g3kKM5;
.super Ljava/lang/Object;


# static fields
.field private static final ANTI_OVERLAY_THRESHOLD_DEFAULT_VALUE:I = 0x3

.field private static final FLAG_WINDOW_IS_PARTIALLY_OBSCURED:I = 0x2

.field private static antiOverlayThreshold:I

.field private static hidingNonSystemOverlays:Z

.field private static initialized:Z

.field private static isAntiOverlayEventSent:Z

.field private static isAntiOverlayPartialEventSent:Z

.field private static overlayDetectedCounter:I

.field private static registered:Z

.field private static whitelistedActivities:[Ljava/lang/String;


# direct methods
.method static bridge synthetic -$$iiRPU3$cXUIn1()[Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/vkyT34/g3kKM5;->whitelistedActivities:[Ljava/lang/String;

    return-object v0
.end method

.method static bridge synthetic -$$iiRPU3$eZ3Wu9()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, Lucu082/vkyT34/g3kKM5;->overlayDetectedCounter:I

    return v0
.end method

.method static bridge synthetic -$$iiRPU3$fEM5c5()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, Lucu082/vkyT34/g3kKM5;->isAntiOverlayEventSent:Z

    return v0
.end method

.method static bridge synthetic -$$iiRPU3$gERq48(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-boolean p0, Lucu082/vkyT34/g3kKM5;->isAntiOverlayPartialEventSent:Z

    return-void
.end method

.method static bridge synthetic -$$iiRPU3$theaL2(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, Lucu082/vkyT34/g3kKM5;->fsACo9(Landroid/app/Activity;)V

    return-void
.end method

.method static bridge synthetic -$$iiRPU3$uw0tW7()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, Lucu082/vkyT34/g3kKM5;->isAntiOverlayPartialEventSent:Z

    return v0
.end method

.method static bridge synthetic -$$iiRPU3$xVmdk5(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-boolean p0, Lucu082/vkyT34/g3kKM5;->isAntiOverlayEventSent:Z

    return-void
.end method

.method static bridge synthetic -$$iiRPU3$xdTtF7()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, Lucu082/vkyT34/g3kKM5;->hidingNonSystemOverlays:Z

    return v0
.end method

.method static bridge synthetic -$$iiRPU3$ygF2S9()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, Lucu082/vkyT34/g3kKM5;->antiOverlayThreshold:I

    return v0
.end method

.method static bridge synthetic -$$iiRPU3$yhniU4(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput p0, Lucu082/vkyT34/g3kKM5;->overlayDetectedCounter:I

    return-void
.end method

.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->isAntiOverlayEventSent:Z

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->isAntiOverlayPartialEventSent:Z

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->hidingNonSystemOverlays:Z

    const/4 v1, 0x0

    sput-object v1, Lucu082/vkyT34/g3kKM5;->whitelistedActivities:[Ljava/lang/String;

    sput v0, Lucu082/vkyT34/g3kKM5;->overlayDetectedCounter:I

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->initialized:Z

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->registered:Z

    return-void
.end method

.method public constructor <init>()V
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

.method private static fsACo9(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public static init()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, Lucu082/vkyT34/g3kKM5;->initialized:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    const-string v0, "Dnxt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lucu082/bbvhp7/zQOAa7/o30I09;->getStringArray(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    sput-object v0, Lucu082/vkyT34/g3kKM5;->whitelistedActivities:[Ljava/lang/String;

    nop

    const-string v0, "Dnxx"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x3

    invoke-static {v0, v1}, Lucu082/bbvhp7/zQOAa7/o30I09;->getInt(Ljava/lang/String;I)I

    move-result v0

    sput v0, Lucu082/vkyT34/g3kKM5;->antiOverlayThreshold:I

    const/4 v0, 0x1

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->initialized:Z

    return-void
.end method

.method public static wtCTY7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-boolean v0, Lucu082/vkyT34/g3kKM5;->registered:Z

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-static {}, Lucu082/yVE3a9/jcUT21;->getInstance()Lucu082/yVE3a9/jcUT21;

    move-result-object v0

    new-instance v1, Lucu082/vkyT34/g3kKM5$1;

    invoke-direct {v1}, Lucu082/vkyT34/g3kKM5$1;-><init>()V

    invoke-virtual {v0, v1}, Lucu082/yVE3a9/jcUT21;->registerForMotionEvents(Lucu082/yVE3a9/mb6mI7;)V

    const/4 v0, 0x1

    sput-boolean v0, Lucu082/vkyT34/g3kKM5;->registered:Z

    return-void
.end method

.method public static y5udw9(Landroid/view/MotionEvent;)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getFlags()I

    move-result v0

    const/4 v1, 0x1

    and-int/2addr v0, v1

    const/4 v2, 0x2

    if-eqz v0, :cond_3

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-ne v0, v1, :cond_1

    return v1

    :cond_1
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-nez v0, :cond_2

    return v1

    :cond_2
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-ne v0, v2, :cond_3

    return v1

    :cond_3
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v3, 0x1d

    if-lt v0, v3, :cond_6

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getFlags()I

    move-result v0

    and-int/2addr v0, v2

    if-eqz v0, :cond_6

    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-ne v0, v1, :cond_4

    return v2

    :cond_4
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result v0

    if-nez v0, :cond_5

    return v2

    :cond_5
    invoke-virtual {p0}, Landroid/view/MotionEvent;->getAction()I

    move-result p0

    if-ne p0, v2, :cond_6

    return v2

    :cond_6
    const/4 p0, 0x0

    return p0
.end method
