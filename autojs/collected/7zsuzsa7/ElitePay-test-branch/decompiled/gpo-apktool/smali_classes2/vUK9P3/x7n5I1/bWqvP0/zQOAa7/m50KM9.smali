.class public LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;
.super Ljava/lang/Object;


# static fields
.field private static screenDensity:F

.field private static screenH:I

.field private static screenW:I


# direct methods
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

.method public static aKC5C4(Landroid/content/Context;)F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenDensity:F

    const/4 v1, 0x0

    cmpl-float v0, v0, v1

    if-nez v0, :cond_1

    invoke-static {p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->initScreen(Landroid/content/Context;)V

    :cond_1
    sget p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenDensity:F

    return p0
.end method

.method public static fJpO43(Landroid/content/Context;F)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->aKC5C4(Landroid/content/Context;)F

    move-result p0

    div-float/2addr p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method

.method private static initScreen(Landroid/content/Context;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p0

    invoke-virtual {p0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p0

    iget v0, p0, Landroid/util/DisplayMetrics;->widthPixels:I

    sput v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenW:I

    iget v0, p0, Landroid/util/DisplayMetrics;->heightPixels:I

    sput v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenH:I

    iget p0, p0, Landroid/util/DisplayMetrics;->density:F

    sput p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenDensity:F

    return-void
.end method

.method public static jw0N22(Landroid/content/Context;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenW:I

    if-nez v0, :cond_1

    invoke-static {p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->initScreen(Landroid/content/Context;)V

    :cond_1
    sget p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenW:I

    return p0
.end method

.method public static lPF4q7(Landroid/content/Context;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenH:I

    if-nez v0, :cond_1

    invoke-static {p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->initScreen(Landroid/content/Context;)V

    :cond_1
    sget p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->screenH:I

    return p0
.end method

.method public static z8qBx0(Landroid/content/Context;F)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/m50KM9;->aKC5C4(Landroid/content/Context;)F

    move-result p0

    mul-float/2addr p1, p0

    const/high16 p0, 0x3f000000    # 0.5f

    add-float/2addr p1, p0

    float-to-int p0, p1

    return p0
.end method
