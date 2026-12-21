.class public LvUK9P3/pSurk4/fT7l43/zQOAa7/wHMxr2;
.super Ljava/lang/Object;


# static fields
.field static final IMMERSION_MIUI_STATUS_BAR_DARK:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "nOD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/pSurk4/fT7l43/zQOAa7/wHMxr2;->IMMERSION_MIUI_STATUS_BAR_DARK:Ljava/lang/String;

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

.method private static ciipd3(Landroid/view/Window;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/zQOAa7/uWE836;->eXSI41()Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "nO7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, p1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/e9Ahd3;->cg9qY2(Landroid/view/Window;Ljava/lang/String;Z)V

    :cond_1
    return-void
.end method

.method public static jclzh2(Landroid/view/Window;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/zQOAa7/wHMxr2;->ug7jj5()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0, p1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/wHMxr2;->ossBF3(Landroid/view/Window;Z)V

    invoke-static {p0, p1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/wHMxr2;->ciipd3(Landroid/view/Window;Z)V

    invoke-static {p0, p1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/wHMxr2;->v5veF9(Landroid/view/Window;Z)V

    :cond_1
    return-void
.end method

.method private static ossBF3(Landroid/view/Window;Z)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    return-void

    :cond_1
    const/high16 v0, 0x4000000

    invoke-virtual {p0, v0}, Landroid/view/Window;->clearFlags(I)V

    const/high16 v0, -0x80000000

    invoke-virtual {p0, v0}, Landroid/view/Window;->addFlags(I)V

    const/high16 v0, -0x1000000

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {v2, v0, v1}, Landroidx/core/graphics/ColorUtils;->blendARGB(IIF)I

    move-result v0

    invoke-virtual {p0, v0}, Landroid/view/Window;->setStatusBarColor(I)V

    invoke-virtual {p0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object p0

    if-eqz p0, :cond_3

    invoke-virtual {p0}, Landroid/view/View;->getSystemUiVisibility()I

    move-result v0

    or-int/lit16 v1, v0, 0x100

    if-eqz p1, :cond_2

    or-int/lit16 p1, v0, 0x2100

    goto :goto_1

    :cond_2
    and-int/lit16 p1, v1, -0x2001

    :goto_1
    invoke-virtual {p0, p1}, Landroid/view/View;->setSystemUiVisibility(I)V

    :cond_3
    return-void
.end method

.method private static ug7jj5()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/zQOAa7/uWE836;->eXSI41()Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, LvUK9P3/pSurk4/fT7l43/zQOAa7/uWE836;->tPDgC0()Z

    :cond_1
    const/4 v0, 0x1

    return v0
.end method

.method private static v5veF9(Landroid/view/Window;Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/pSurk4/fT7l43/zQOAa7/uWE836;->tPDgC0()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {p0, p1}, LvUK9P3/pSurk4/fT7l43/zQOAa7/e9Ahd3;->mJZ9M8(Landroid/view/Window;Z)V

    :cond_1
    return-void
.end method
