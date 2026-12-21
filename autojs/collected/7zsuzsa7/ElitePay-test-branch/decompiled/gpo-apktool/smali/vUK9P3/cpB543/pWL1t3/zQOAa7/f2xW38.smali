.class public LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;
    }
.end annotation


# static fields
.field public static final DEFAULT_TINT_COLOR:I = -0x67000000

.field private static sNavBarOverride:Ljava/lang/String;


# instance fields
.field private final mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

.field private mNavBarAvailable:Z

.field private mNavBarTintEnabled:Z

.field private mNavBarTintView:Landroid/view/View;

.field private mStatusBarAvailable:Z

.field private mStatusBarTintEnabled:Z

.field private mStatusBarTintView:Landroid/view/View;


# direct methods
.method static constructor <clinit>()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :try_start_0
    const-string v1, "android.os.SystemProperties"

    invoke-static {v1}, Lucu082/hLCCf3/fsTFw1;->uHXDQ6(Ljava/lang/String;)Ljava/lang/Class;

    move-result-object v1

    const-string v2, "get"

    const/4 v3, 0x1

    new-array v4, v3, [Ljava/lang/Class;

    const-class v5, Ljava/lang/String;

    const/4 v6, 0x0

    aput-object v5, v4, v6

    invoke-static {v1, v2, v4}, Lucu082/y1W6L6/hAAsG3;->f6ISi2(Ljava/lang/Class;Ljava/lang/String;[Ljava/lang/Class;)Ljava/lang/reflect/Method;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/reflect/Method;->setAccessible(Z)V

    const-string v2, "qemu.hw.mainkeys"

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-virtual {v1, v0, v2}, Ljava/lang/reflect/Method;->invoke(Ljava/lang/Object;[Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    sput-object v1, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->sNavBarOverride:Ljava/lang/String;
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    goto :goto_1

    :catchall_0
    sput-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->sNavBarOverride:Ljava/lang/String;

    :goto_1
    return-void
.end method

.method public constructor <init>(Landroid/app/Activity;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, Landroid/app/Activity;->getWindow()Landroid/view/Window;

    move-result-object v0

    invoke-virtual {v0}, Landroid/view/Window;->getDecorView()Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/view/ViewGroup;

    const v2, 0x10103ef

    const v3, 0x10103f0

    filled-new-array {v2, v3}, [I

    move-result-object v2

    invoke-virtual {p1, v2}, Landroid/app/Activity;->obtainStyledAttributes([I)Landroid/content/res/TypedArray;

    move-result-object v2

    const/4 v3, 0x0

    :try_start_0
    invoke-virtual {v2, v3, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v4

    iput-boolean v4, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    const/4 v4, 0x1

    invoke-virtual {v2, v4, v3}, Landroid/content/res/TypedArray;->getBoolean(IZ)Z

    move-result v5

    iput-boolean v5, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    invoke-virtual {v0}, Landroid/view/Window;->getAttributes()Landroid/view/WindowManager$LayoutParams;

    move-result-object v0

    const/high16 v2, 0x4000000

    iget v5, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    and-int/2addr v2, v5

    if-eqz v2, :cond_1

    iput-boolean v4, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    :cond_1
    const/high16 v2, 0x8000000

    iget v0, v0, Landroid/view/WindowManager$LayoutParams;->flags:I

    and-int/2addr v0, v2

    if-eqz v0, :cond_2

    iput-boolean v4, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    :cond_2
    new-instance v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    iget-boolean v2, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    iget-boolean v4, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    const/4 v5, 0x0

    invoke-direct {v0, p1, v2, v4, v5}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;-><init>(Landroid/app/Activity;ZZLvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$1;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->hasNavigtionBar()Z

    move-result v0

    if-nez v0, :cond_3

    iput-boolean v3, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    :cond_3
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    if-eqz v0, :cond_4

    invoke-direct {p0, p1, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->nDRyU5(Landroid/content/Context;Landroid/view/ViewGroup;)V

    :cond_4
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_5

    invoke-direct {p0, p1, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->hk8de4(Landroid/content/Context;Landroid/view/ViewGroup;)V

    :cond_5
    return-void

    :catchall_0
    move-exception p1

    invoke-virtual {v2}, Landroid/content/res/TypedArray;->recycle()V

    throw p1
.end method

.method static synthetic access$100()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->sNavBarOverride:Ljava/lang/String;

    return-object v0
.end method

.method private hk8de4(Landroid/content/Context;Landroid/view/ViewGroup;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->isNavigationAtBottom()Z

    move-result p1

    const/4 v0, -0x1

    if-eqz p1, :cond_1

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->zXDo91()I

    move-result v1

    invoke-direct {p1, v0, v1}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v0, 0x50

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->pf1F08()I

    move-result v1

    invoke-direct {p1, v1, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/4 v0, 0x5

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    :goto_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    const/high16 v0, -0x67000000

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method

.method private nDRyU5(Landroid/content/Context;Landroid/view/ViewGroup;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/view/View;

    invoke-direct {v0, p1}, Landroid/view/View;-><init>(Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    new-instance p1, Landroid/widget/FrameLayout$LayoutParams;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->kUbQv2()I

    move-result v0

    const/4 v1, -0x1

    invoke-direct {p1, v1, v0}, Landroid/widget/FrameLayout$LayoutParams;-><init>(II)V

    const/16 v0, 0x30

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->gravity:I

    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->isNavigationAtBottom()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;->pf1F08()I

    move-result v0

    iput v0, p1, Landroid/widget/FrameLayout$LayoutParams;->rightMargin:I

    :cond_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    const/high16 v0, -0x67000000

    invoke-virtual {p1, v0}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/view/View;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    invoke-virtual {p2, p1}, Landroid/view/ViewGroup;->addView(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method public getConfig()LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mConfig:LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38$bu5TB6;

    return-object v0
.end method

.method public isNavBarTintEnabled()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintEnabled:Z

    return v0
.end method

.method public isStatusBarTintEnabled()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintEnabled:Z

    return v0
.end method

.method public setNavigationBarAlpha(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    :cond_1
    return-void
.end method

.method public setNavigationBarTintColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_1
    return-void
.end method

.method public setNavigationBarTintDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    return-void
.end method

.method public setNavigationBarTintEnabled(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintEnabled:Z

    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    const/16 p1, 0x8

    :goto_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    return-void
.end method

.method public setNavigationBarTintResource(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mNavBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    :cond_1
    return-void
.end method

.method public setStatusBarAlpha(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setAlpha(F)V

    :cond_1
    return-void
.end method

.method public setStatusBarTintColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundColor(I)V

    :cond_1
    return-void
.end method

.method public setStatusBarTintDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackground(Landroid/graphics/drawable/Drawable;)V

    :cond_1
    return-void
.end method

.method public setStatusBarTintEnabled(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintEnabled:Z

    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    if-eqz p1, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    const/16 p1, 0x8

    :goto_1
    invoke-virtual {v0, p1}, Landroid/view/View;->setVisibility(I)V

    :cond_2
    return-void
.end method

.method public setStatusBarTintResource(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarAvailable:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->mStatusBarTintView:Landroid/view/View;

    invoke-virtual {v0, p1}, Landroid/view/View;->setBackgroundResource(I)V

    :cond_1
    return-void
.end method

.method public setTintAlpha(F)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setStatusBarAlpha(F)V

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setNavigationBarAlpha(F)V

    return-void
.end method

.method public setTintColor(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setStatusBarTintColor(I)V

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setNavigationBarTintColor(I)V

    return-void
.end method

.method public setTintDrawable(Landroid/graphics/drawable/Drawable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setStatusBarTintDrawable(Landroid/graphics/drawable/Drawable;)V

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setNavigationBarTintDrawable(Landroid/graphics/drawable/Drawable;)V

    return-void
.end method

.method public setTintResource(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setStatusBarTintResource(I)V

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/f2xW38;->setNavigationBarTintResource(I)V

    return-void
.end method
