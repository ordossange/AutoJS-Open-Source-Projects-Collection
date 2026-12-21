.class public LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "bu5TB6"
.end annotation


# static fields
.field private static final NAV_BAR_HEIGHT_LANDSCAPE_RES_NAME:Ljava/lang/String;

.field private static final NAV_BAR_HEIGHT_RES_NAME:Ljava/lang/String;

.field private static final NAV_BAR_WIDTH_RES_NAME:Ljava/lang/String;

.field private static final SHOW_NAV_BAR_RES_NAME:Ljava/lang/String;

.field private static final STATUS_BAR_HEIGHT_RES_NAME:Ljava/lang/String;


# instance fields
.field private final mActionBarHeight:I

.field private final mHasNavigationBar:Z

.field private final mInPortrait:Z

.field private final mNavigationBarHeight:I

.field private final mNavigationBarWidth:I

.field private final mSmallestWidthDp:F

.field private final mStatusBarHeight:I

.field private final mTranslucentNavBar:Z

.field private final mTranslucentStatusBar:Z


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "nyk"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->NAV_BAR_HEIGHT_LANDSCAPE_RES_NAME:Ljava/lang/String;

    const-string v0, "nyg"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->NAV_BAR_HEIGHT_RES_NAME:Ljava/lang/String;

    const-string v0, "nyd"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->NAV_BAR_WIDTH_RES_NAME:Ljava/lang/String;

    const-string v0, "nya"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->SHOW_NAV_BAR_RES_NAME:Ljava/lang/String;

    const-string v0, "nyS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->STATUS_BAR_HEIGHT_RES_NAME:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>(Landroid/app/Activity;ZZ)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/app/Activity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getConfiguration()Landroid/content/res/Configuration;

    move-result-object v1

    iget v1, v1, Landroid/content/res/Configuration;->orientation:I

    const/4 v2, 0x0

    const/4 v3, 0x1

    if-ne v1, v3, :cond_1

    move v1, v3

    goto :goto_1

    :cond_1
    move v1, v2

    :goto_1
    iput-boolean v1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mInPortrait:Z

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->aC3Cp7(Landroid/app/Activity;)F

    move-result v1

    iput v1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mSmallestWidthDp:F

    const-string v1, "nyu"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {p0, v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->u57pC6(Landroid/content/res/Resources;Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mStatusBarHeight:I

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->aHDEY8(Landroid/content/Context;)I

    move-result v0

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mActionBarHeight:I

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->zXDo91(Landroid/content/Context;)I

    move-result v0

    iput v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mNavigationBarHeight:I

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->pf1F08(Landroid/content/Context;)I

    move-result p1

    iput p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mNavigationBarWidth:I

    if-lez v0, :cond_2

    move v2, v3

    :cond_2
    iput-boolean v2, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mHasNavigationBar:Z

    iput-boolean p2, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mTranslucentStatusBar:Z

    iput-boolean p3, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mTranslucentNavBar:Z

    return-void
.end method

.method synthetic constructor <init>(Landroid/app/Activity;ZZLvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;-><init>(Landroid/app/Activity;ZZ)V

    return-void
.end method

.method private aC3Cp7(Landroid/app/Activity;)F
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/util/DisplayMetrics;

    invoke-direct {v0}, Landroid/util/DisplayMetrics;-><init>()V

    invoke-virtual {p1}, Landroid/app/Activity;->getWindowManager()Landroid/view/WindowManager;

    move-result-object p1

    invoke-interface {p1}, Landroid/view/WindowManager;->getDefaultDisplay()Landroid/view/Display;

    move-result-object p1

    invoke-virtual {p1, v0}, Landroid/view/Display;->getRealMetrics(Landroid/util/DisplayMetrics;)V

    iget p1, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    int-to-float p1, p1

    iget v1, v0, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr p1, v1

    iget v1, v0, Landroid/util/DisplayMetrics;->heightPixels:I

    int-to-float v1, v1

    iget v0, v0, Landroid/util/DisplayMetrics;->density:F

    div-float/2addr v1, v0

    invoke-static {p1, v1}, Ljava/lang/Math;->min(FF)F

    move-result p1

    return p1
.end method

.method private aHDEY8(Landroid/content/Context;)I
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/util/TypedValue;

    invoke-direct {v0}, Landroid/util/TypedValue;-><init>()V

    invoke-virtual {p1}, Landroid/content/Context;->getTheme()Landroid/content/res/Resources$Theme;

    move-result-object v1

    const v2, 0x10102eb

    const/4 v3, 0x1

    invoke-virtual {v1, v2, v0, v3}, Landroid/content/res/Resources$Theme;->resolveAttribute(ILandroid/util/TypedValue;Z)Z

    iget v0, v0, Landroid/util/TypedValue;->data:I

    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    invoke-virtual {p1}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object p1

    invoke-static {v0, p1}, Landroid/util/TypedValue;->complexToDimensionPixelSize(ILandroid/util/DisplayMetrics;)I

    move-result p1

    return p1
.end method

.method private ctLAj6(Landroid/content/Context;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const-string v1, "ny3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "nyQ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "nyF"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1, v2}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_3

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getBoolean(I)Z

    move-result p1

    const-string v0, "nyP"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->access$100()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const/4 v2, 0x0

    goto :goto_1

    :cond_1
    const-string v0, "nyB"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->access$100()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    goto :goto_1

    :cond_2
    move v2, p1

    :goto_1
    return v2

    :cond_3
    invoke-static {p1}, Landroid/view/ViewConfiguration;->get(Landroid/content/Context;)Landroid/view/ViewConfiguration;

    move-result-object p1

    invoke-virtual {p1}, Landroid/view/ViewConfiguration;->hasPermanentMenuKey()Z

    move-result p1

    xor-int/2addr p1, v2

    return p1
.end method

.method private pf1F08(Landroid/content/Context;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->ctLAj6(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_1

    const-string p1, "nyC"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, v0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->u57pC6(Landroid/content/res/Resources;Ljava/lang/String;)I

    move-result p1

    return p1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method private u57pC6(Landroid/content/res/Resources;Ljava/lang/String;)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nyc"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nyO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, p2, v0, v1}, Landroid/content/res/Resources;->getIdentifier(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)I

    move-result p2

    if-lez p2, :cond_1

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getDimensionPixelSize(I)I

    move-result p1

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    :goto_1
    return p1
.end method

.method private zXDo91(Landroid/content/Context;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-direct {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->ctLAj6(Landroid/content/Context;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mInPortrait:Z

    if-eqz p1, :cond_1

    const-string p1, "nyo"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    goto :goto_1

    :cond_1
    const-string p1, "nyi"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    :goto_1
    invoke-direct {p0, v0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->u57pC6(Landroid/content/res/Resources;Ljava/lang/String;)I

    move-result p1

    return p1

    :cond_2
    const/4 p1, 0x0

    return p1
.end method


# virtual methods
.method public aHDEY8()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mActionBarHeight:I

    return v0
.end method

.method public getPixelInsetBottom()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mTranslucentNavBar:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->isNavigationAtBottom()Z

    move-result v0

    if-eqz v0, :cond_1

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mNavigationBarHeight:I

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public getPixelInsetRight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mTranslucentNavBar:Z

    if-eqz v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->isNavigationAtBottom()Z

    move-result v0

    if-nez v0, :cond_1

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mNavigationBarWidth:I

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method public getPixelInsetTop(Z)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mTranslucentStatusBar:Z

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mStatusBarHeight:I

    goto :goto_1

    :cond_1
    move v0, v1

    :goto_1
    if-eqz p1, :cond_2

    iget v1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mActionBarHeight:I

    :cond_2
    add-int/2addr v0, v1

    return v0
.end method

.method public hasNavigtionBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mHasNavigationBar:Z

    return v0
.end method

.method public isNavigationAtBottom()Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mSmallestWidthDp:F

    const/high16 v1, 0x44160000    # 600.0f

    cmpl-float v0, v0, v1

    if-gez v0, :cond_2

    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mInPortrait:Z

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    goto :goto_2

    :cond_2
    :goto_1
    const/4 v0, 0x1

    :goto_2
    return v0
.end method

.method public kUbQv2()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mStatusBarHeight:I

    return v0
.end method

.method public pf1F08()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mNavigationBarWidth:I

    return v0
.end method

.method public zXDo91()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->mNavigationBarHeight:I

    return v0
.end method
