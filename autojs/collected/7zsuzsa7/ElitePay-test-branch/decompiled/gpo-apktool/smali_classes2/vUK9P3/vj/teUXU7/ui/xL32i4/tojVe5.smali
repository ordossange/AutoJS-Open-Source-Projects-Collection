.class public LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7$fqf1k6;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3$cipjL8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7$fqf1k6;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3$cipjL8;"
    }
.end annotation


# instance fields
.field private amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

.field private isPassed:Z

.field private logoutModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

.field mapAnswer:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/Long;",
            "Ljava/lang/Long;",
            ">;"
        }
    .end annotation
.end field

.field private part:I

.field protected preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;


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

.method private dzBDh8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->isPassed:Z

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->btnNext:Landroid/widget/TextView;

    const-string v1, "DDe5y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->llRetake:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->tvTitle:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050077

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->ivStatus:Landroid/widget/ImageView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f07012e

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->tvTitle:Landroid/widget/TextView;

    const-string v1, "DDe5l"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->tvContent:Landroid/widget/TextView;

    const-string v1, "DDe5q"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->ivStatus:Landroid/widget/ImageView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f070133

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getDrawable(I)Landroid/graphics/drawable/Drawable;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageDrawable(Landroid/graphics/drawable/Drawable;)V

    :goto_1
    return-void
.end method

.method private initIntent()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe5f"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe5G"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->part:I

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe5Z"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mapAnswer:Ljava/util/HashMap;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe5z"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->isPassed:Z

    return-void
.end method

.method private initModel()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->logoutModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    invoke-virtual {v1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const-string v2, "DDe5h"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getBooleanValue(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "DDe5p"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/time/Instant;->parse(Ljava/lang/CharSequence;)Ljava/time/Instant;

    move-result-object v1

    invoke-static {v1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->x8EDL8(Ljava/time/Instant;LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;)V

    :cond_1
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jTOzx2;->btnRetake:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->logoutModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;->setLogoutListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3$cipjL8;)V

    return-void
.end method

.method private zHaB06()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/goLTf9/ounnG8;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeAllActivity()V

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe5V"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe5v"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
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

.method public getAmlaExamResultResponse(LvUK9P3/vj/teUXU7/uGmoy8/zL7w08;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0027

    return v0
.end method

.method public getQuestionnaireSuccess(LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public logout()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->zHaB06()V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09009d

    if-eq p1, v0, :cond_2

    const v0, 0x7f09009f

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    const-class p1, LvUK9P3/vj/teUXU7/ui/xL32i4/iqEKF7;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->redirectTo(Ljava/lang/Class;)V

    goto :goto_1

    :cond_2
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->isPassed:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->logoutModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nVMTx3;->logout(Ljava/lang/String;)V

    new-instance p1, Landroid/content/Intent;

    invoke-direct {p1}, Landroid/content/Intent;-><init>()V

    goto :goto_1

    :cond_3
    const-class p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->redirectTo(Ljava/lang/Class;)V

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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->lNRRb5()V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onEvent(LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;)V
    .locals 1
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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

.method protected onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStart()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    :cond_1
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

.method redirectTo(Ljava/lang/Class;)V
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance p1, Lcom/google/gson/Gson;

    invoke-direct {p1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {p1, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDe5M"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "DDe5k"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    new-instance p1, Ljava/util/HashMap;

    invoke-direct {p1}, Ljava/util/HashMap;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mapAnswer:Ljava/util/HashMap;

    const/4 p1, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;->getExamQuestionnaire()Ljava/util/List;

    move-result-object v1

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge p1, v1, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mapAnswer:Ljava/util/HashMap;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;->getExamQuestionnaire()Ljava/util/List;

    move-result-object v2

    invoke-interface {v2, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6$tArZM7;->getQuestionNumber()J

    move-result-wide v2

    invoke-static {v2, v3}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v2

    const-wide/16 v3, 0x0

    invoke-static {v3, v4}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v1, v2, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_1
    const-string p1, "DDe5g"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->mapAnswer:Ljava/util/HashMap;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/tojVe5;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public submitAmlaExamResponse(LvUK9P3/vj/teUXU7/uGmoy8/sdGGU2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
