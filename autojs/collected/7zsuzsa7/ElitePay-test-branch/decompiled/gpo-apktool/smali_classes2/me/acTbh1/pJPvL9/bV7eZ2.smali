.class public Lme/acTbh1/pJPvL9/bV7eZ2;
.super Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;


# instance fields
.field private mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;


# direct methods
.method public constructor <init>(Lme/acTbh1/pJPvL9/p4I1X0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Landroidx/fragment/app/FragmentManager$FragmentLifecycleCallbacks;-><init>()V

    iput-object p1, p0, Lme/acTbh1/pJPvL9/bV7eZ2;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    return-void
.end method


# virtual methods
.method public onFragmentCreated(Landroidx/fragment/app/FragmentManager;Landroidx/fragment/app/Fragment;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, Lme/acTbh1/pJPvL9/bV7eZ2;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    if-eqz p1, :cond_1

    invoke-virtual {p2}, Landroidx/fragment/app/Fragment;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p3

    invoke-interface {p1, p2, p3}, Lme/acTbh1/pJPvL9/p4I1X0;->applyAdapt(Ljava/lang/Object;Landroid/app/Activity;)V

    :cond_1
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
    iput-object p1, p0, Lme/acTbh1/pJPvL9/bV7eZ2;->mAutoAdaptStrategy:Lme/acTbh1/pJPvL9/p4I1X0;

    return-void
.end method
