.class public abstract LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/goLTf9/xnbsV2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Landroidx/databinding/ViewDataBinding;",
        ">",
        "LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;",
        "LvUK9P3/cpB543/pWL1t3/goLTf9/xnbsV2;"
    }
.end annotation


# instance fields
.field private flContent:Landroid/widget/FrameLayout;

.field public mBinding:Landroidx/databinding/ViewDataBinding;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "TT;"
        }
    .end annotation
.end field

.field private mContentView:Landroid/view/View;

.field private mTitleBar:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;-><init>()V

    return-void
.end method


# virtual methods
.method public contentView()Landroid/view/View;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mContentView:Landroid/view/View;

    return-object v0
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

.method public f0asm8()LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mTitleBar:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    if-nez v0, :cond_1

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/w3kRt6;->f0asm8(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mTitleBar:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    :cond_1
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mTitleBar:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    return-object v0
.end method

.method protected abstract getLayoutId()I
.end method

.method protected initOnCreateAfterBinding()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected initOnCreateBeforeBinding()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onCreate(Landroid/os/Bundle;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->initOnCreateBeforeBinding()V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->getLayoutInflater()Landroid/view/LayoutInflater;

    move-result-object p1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->getLayoutId()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p1, v0, v2, v1}, Landroidx/databinding/DataBindingUtil;->inflate(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;Z)Landroidx/databinding/ViewDataBinding;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mBinding:Landroidx/databinding/ViewDataBinding;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->disableTitleBar()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mBinding:Landroidx/databinding/ViewDataBinding;

    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->getRoot()Landroid/view/View;

    move-result-object p1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mBinding:Landroidx/databinding/ViewDataBinding;

    invoke-virtual {p1}, Landroidx/databinding/ViewDataBinding;->getRoot()Landroid/view/View;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/w3kRt6;->llBmQ3(Landroid/view/View;)Landroid/view/View;

    move-result-object p1

    :goto_1
    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mContentView:Landroid/view/View;

    invoke-static {p0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object p1

    sget v0, LvUK9P3/cpB543/pWL1t3/R$layout;->layout_no_net:I

    invoke-virtual {p1, v0, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object p1

    sget v0, LvUK9P3/cpB543/pWL1t3/R$id;->fl_root:I

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/FrameLayout;

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->flContent:Landroid/widget/FrameLayout;

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mContentView:Landroid/view/View;

    invoke-virtual {p1, v0}, Landroid/widget/FrameLayout;->addView(Landroid/view/View;)V

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->flContent:Landroid/widget/FrameLayout;

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->setContentView(Landroid/view/View;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->initOnCreateAfterBinding()V

    return-void
.end method

.method public setTitle(Ljava/lang/CharSequence;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->f0asm8()LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->mTitleBar:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;->setTitle(Ljava/lang/CharSequence;)LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192;

    goto :goto_1

    :cond_1
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->setTitle(Ljava/lang/CharSequence;)V

    :goto_1
    return-void
.end method
