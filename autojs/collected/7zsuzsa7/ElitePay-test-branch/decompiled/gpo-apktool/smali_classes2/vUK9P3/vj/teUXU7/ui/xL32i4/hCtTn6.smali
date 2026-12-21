.class public LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;",
        ">;"
    }
.end annotation


# instance fields
.field private payType:I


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

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mContext:Landroid/content/Context;

    return-object p0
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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00b7

    return v0
.end method

.method public onBackPressed()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeJf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->payType:I

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->payType:I

    if-ne p1, v2, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;->tvTransactionNum:Landroid/widget/TextView;

    const v0, 0x7f110254

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    const/4 v0, 0x3

    if-ne p1, v0, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;->tvTransactionNum:Landroid/widget/TextView;

    const v0, 0x7f110255

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    const/4 v0, 0x4

    if-ne p1, v0, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;->tvTransactionNum:Landroid/widget/TextView;

    const v0, 0x7f110257

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;->tvTransactionNum:Landroid/widget/TextView;

    const v0, 0x7f110256

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wpaPl9;->close:Landroid/widget/TextView;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/hCtTn6;)V

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
