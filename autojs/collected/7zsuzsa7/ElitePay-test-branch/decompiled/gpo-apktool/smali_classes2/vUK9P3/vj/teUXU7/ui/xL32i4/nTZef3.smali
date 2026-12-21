.class public LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2$mWsFP6;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2$mWsFP6;"
    }
.end annotation


# instance fields
.field private getTermsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    return-void
.end method

.method private ql56Q8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->getTermsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;->getTerms()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->getTermsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2;->setGetTermsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bareP2$mWsFP6;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;->btnAcceptContions:Landroid/widget/Button;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;)V

    invoke-virtual {v0, v1}, Landroid/widget/Button;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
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

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c001e

    return v0
.end method

.method public getTermsSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/z2zVi4;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/sThJQ6;->webCondition:Landroid/webkit/WebView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/z2zVi4;->getContent()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDe2N"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, p1, v1, v2}, Landroid/webkit/WebView;->loadData(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$afterView$0$com-vj-gcashperaoutlet-ui-activity-AcceptConditionsActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method synthetic lambda$afterView$1$com-vj-gcashperaoutlet-ui-activity-AcceptConditionsActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->finish()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f05002a

    invoke-static {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->cV7V40(Landroid/app/Activity;I)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;->ql56Q8()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
