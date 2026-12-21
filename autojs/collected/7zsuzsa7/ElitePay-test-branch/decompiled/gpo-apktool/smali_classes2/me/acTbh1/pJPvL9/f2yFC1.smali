.class public Lme/acTbh1/pJPvL9/f2yFC1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/app/Application$ActivityLifecycleCallbacks;


# instance fields
.field private mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

.field private mFragmentLifecycleCallbacks:Lme/acTbh1/pJPvL9/bV7eZ2;

.field private mFragmentLifecycleCallbacksToAndroidx:Lme/acTbh1/pJPvL9/gzMrM7;


# direct methods
.method public constructor <init>(Lme/acTbh1/pJPvL9/p4I1X0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    sget-boolean v0, Lme/acTbh1/pJPvL9/yGavH8;->DEPENDENCY_ANDROIDX:Z

    if-eqz v0, :cond_1

    new-instance v0, Lme/acTbh1/pJPvL9/gzMrM7;

    invoke-direct {v0, p1}, Lme/acTbh1/pJPvL9/gzMrM7;-><init>(Lme/acTbh1/pJPvL9/p4I1X0;)V

    iput-object v0, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacksToAndroidx:Lme/acTbh1/pJPvL9/gzMrM7;

    goto :goto_1

    :cond_1
    sget-boolean v0, Lme/acTbh1/pJPvL9/yGavH8;->DEPENDENCY_SUPPORT:Z

    if-eqz v0, :cond_2

    new-instance v0, Lme/acTbh1/pJPvL9/bV7eZ2;

    invoke-direct {v0, p1}, Lme/acTbh1/pJPvL9/bV7eZ2;-><init>(Lme/acTbh1/pJPvL9/p4I1X0;)V

    iput-object v0, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacks:Lme/acTbh1/pJPvL9/bV7eZ2;

    :cond_2
    :goto_1
    iput-object p1, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    return-void
.end method


# virtual methods
.method public onActivityCreated(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p2

    invoke-virtual {p2}, Lme/acTbh1/pJPvL9/yGavH8;->isCustomFragment()Z

    move-result p2

    if-eqz p2, :cond_2

    iget-object p2, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacksToAndroidx:Lme/acTbh1/pJPvL9/gzMrM7;

    const/4 v0, 0x1

    if-eqz p2, :cond_1

    instance-of p2, p1, Landroidx/fragment/app/FragmentActivity;

    if-eqz p2, :cond_1

    move-object p2, p1

    check-cast p2, Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {p2}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object p2

    iget-object v1, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacksToAndroidx:Lme/acTbh1/pJPvL9/gzMrM7;

    invoke-virtual {p2, v1, v0}, Landroidx/fragment/app/FragmentManager;->registerFragmentLifecycleCallbacks(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;Z)V

    goto :goto_1

    :cond_1
    iget-object p2, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacks:Lme/acTbh1/pJPvL9/bV7eZ2;

    if-eqz p2, :cond_2

    instance-of p2, p1, Landroidx/fragment/app/FragmentActivity;

    if-eqz p2, :cond_2

    move-object p2, p1

    check-cast p2, Landroidx/fragment/app/FragmentActivity;

    invoke-virtual {p2}, Landroidx/fragment/app/FragmentActivity;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object p2

    iget-object v1, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacks:Lme/acTbh1/pJPvL9/bV7eZ2;

    invoke-virtual {p2, v1, v0}, Landroidx/fragment/app/FragmentManager;->registerFragmentLifecycleCallbacks(Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;Z)V

    :cond_2
    :goto_1
    iget-object p2, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    if-eqz p2, :cond_3

    invoke-interface {p2, p1, p1}, Lme/acTbh1/pJPvL9/p4I1X0;->applyAdapt(Ljava/lang/Object;Landroid/app/Activity;)V

    :cond_3
    return-void
.end method

.method public onActivityDestroyed(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onActivityPaused(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onActivityResumed(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onActivitySaveInstanceState(Landroid/app/Activity;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onActivityStarted(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p1}, Lme/acTbh1/pJPvL9/p4I1X0;->applyAdapt(Ljava/lang/Object;Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public onActivityStopped(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public setAutoAdaptStrategy(Lme/acTbh1/pJPvL9/p4I1X0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    iget-object v0, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacksToAndroidx:Lme/acTbh1/pJPvL9/gzMrM7;

    if-eqz v0, :cond_1

    invoke-virtual {v0, p1}, Lme/acTbh1/pJPvL9/gzMrM7;->setAutoAdaptStrategy(Lme/acTbh1/pJPvL9/p4I1X0;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, Lme/acTbh1/pJPvL9/f2yFC1;->mFragmentLifecycleCallbacks:Lme/acTbh1/pJPvL9/bV7eZ2;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Lme/acTbh1/pJPvL9/bV7eZ2;->setAutoAdaptStrategy(Lme/acTbh1/pJPvL9/p4I1X0;)V

    :cond_2
    :goto_1
    return-void
.end method
