.class public LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6$gHCbW1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6$gHCbW1;"
    }
.end annotation


# instance fields
.field private amount:Ljava/lang/String;

.field private buyEcCreditsToAgentModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;

.field private payMode:I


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

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDelN"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->amount:Ljava/lang/String;

    return-void
.end method

.method private lNRRb5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;->next:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->buyEcCreditsToAgentModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;->setBuyEcCreditsToAgentListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6$gHCbW1;)V

    return-void
.end method


# virtual methods
.method public buyEcCreditsToAgentSuccessful()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sUBrz6;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->startActivity(Landroid/content/Intent;)V

    return-void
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
    const v0, 0x7f0c00a0

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_4

    const v0, 0x7f09037b

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    move-result p1

    const-string v0, "DDeqs"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const v1, 0x7f0900b0

    if-ne v1, p1, :cond_2

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->payMode:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->buyEcCreditsToAgentModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->amount:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->payMode:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v0, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;->buyEcCreditsToAgent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;->rgOne:Landroid/widget/RadioGroup;

    invoke-virtual {p1}, Landroid/widget/RadioGroup;->getCheckedRadioButtonId()I

    move-result p1

    const v1, 0x7f090320

    if-ne v1, p1, :cond_3

    const/4 p1, 0x2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->payMode:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->buyEcCreditsToAgentModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->amount:Ljava/lang/String;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->payMode:I

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v0, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;->buyEcCreditsToAgent(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3
    const-string p1, "DDeqn"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->finish()V

    :goto_1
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getType()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDeqD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/hLJV48;->loan:Landroid/widget/RadioButton;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/RadioButton;->setVisibility(I)V

    :cond_1
    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->buyEcCreditsToAgentModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/emJHD6;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;->lNRRb5()V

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
