.class public abstract LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/goLTf9/xnbsV2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/databinding/ViewDataBinding;",
        ">",
        "LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;",
        "LvUK9P3/cpB543/pWL1t3/goLTf9/xnbsV2;"
    }
.end annotation


# instance fields
.field public mBinding:Landroidx/databinding/ViewDataBinding;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field public mContext:Landroid/content/Context;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;-><init>()V

    return-void
.end method


# virtual methods
.method protected addSpecialView()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method protected addStatusBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method protected disableTitleBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    return v0
.end method

.method protected doSomethingBeforeView()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public f0asm8()LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->getView()Landroid/view/View;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/w3kRt6;->f0asm8(Landroid/view/View;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    move-result-object v0

    return-object v0
.end method

.method protected abstract getLayoutId()I
.end method

.method protected getSpecialView(Landroid/view/View;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-object p1
.end method

.method public onAttach(Landroid/app/Activity;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/yoFju8;->onAttach(Landroid/app/Activity;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->mContext:Landroid/content/Context;

    return-void
.end method

.method public onCreateView(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Landroid/os/Bundle;)Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->doSomethingBeforeView()V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->getLayoutId()I

    move-result p3

    const/4 v0, 0x0

    invoke-static {p1, p3, p2, v0}, Landroidx/databinding/DataBindingUtil;->inflate(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;Z)Landroidx/databinding/ViewDataBinding;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->mBinding:Landroidx/databinding/ViewDataBinding;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->disableTitleBar()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->mBinding:Landroidx/databinding/ViewDataBinding;

    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->getRoot()Landroid/view/View;

    move-result-object p1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->mBinding:Landroidx/databinding/ViewDataBinding;

    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->getRoot()Landroid/view/View;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/w3kRt6;->llBmQ3(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    :goto_1
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->addSpecialView()Z

    move-result p2

    if-nez p2, :cond_3

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->addStatusBar()Z

    move-result p2

    if-eqz p2, :cond_2

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/w3kRt6;->tDvp72(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    :cond_2
    return-object p1

    :cond_3
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->getSpecialView(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    return-object p1
.end method

.method public abstract onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
.end method
