.class public LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/view/animation/Interpolator;


# static fields
.field private static final VISCOUS_FLUID_NORMALIZE:F

.field private static final VISCOUS_FLUID_OFFSET:F

.field private static final VISCOUS_FLUID_SCALE:F = 8.0f


# direct methods
.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x3f800000    # 1.0f

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->fpNgK8(F)F

    move-result v1

    div-float v1, v0, v1

    sput v1, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->VISCOUS_FLUID_NORMALIZE:F

    invoke-static {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->fpNgK8(F)F

    move-result v2

    mul-float/2addr v1, v2

    sub-float/2addr v0, v1

    sput v0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->VISCOUS_FLUID_OFFSET:F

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

.method private static fpNgK8(F)F
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/high16 v0, 0x41000000    # 8.0f

    mul-float/2addr p0, v0

    const/high16 v0, 0x3f800000    # 1.0f

    cmpg-float v1, p0, v0

    if-gez v1, :cond_1

    neg-float v1, p0

    float-to-double v1, v1

    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    move-result-wide v1

    double-to-float v1, v1

    sub-float/2addr v0, v1

    sub-float/2addr p0, v0

    goto :goto_1

    :cond_1
    sub-float p0, v0, p0

    float-to-double v1, p0

    invoke-static {v1, v2}, Ljava/lang/Math;->exp(D)D

    move-result-wide v1

    double-to-float p0, v1

    sub-float/2addr v0, p0

    const p0, 0x3f21d2a7

    mul-float/2addr v0, p0

    const p0, 0x3ebc5ab2

    add-float/2addr p0, v0

    :goto_1
    return p0
.end method


# virtual methods
.method public getInterpolation(F)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->VISCOUS_FLUID_NORMALIZE:F

    invoke-static {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->fpNgK8(F)F

    move-result p1

    mul-float/2addr v0, p1

    const/4 p1, 0x0

    cmpl-float p1, v0, p1

    if-lez p1, :cond_1

    sget p1, LvUK9P3/kbFx02/y6gpA7/qCR497/q1Dr30/tQUHL3;->VISCOUS_FLUID_OFFSET:F

    add-float/2addr v0, p1

    :cond_1
    return v0
.end method
