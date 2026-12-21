.class public LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;",
        ">;"
    }
.end annotation


# instance fields
.field private activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;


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

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;)LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    return-object p0
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->close:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->sava:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private tCtXq3(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_8

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerPhoto()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getOrderNo()Ljava/lang/String;

    move-result-object v2

    new-instance v3, Ljava/lang/StringBuilder;

    invoke-direct {v3}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerId()I

    move-result v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v3

    const-string v4, "DDeLA"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getOrderCreateDate()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getOrderCreateTimes()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getLaonpayDate()Ljava/lang/String;

    move-result-object v7

    new-instance v8, Ljava/lang/StringBuilder;

    invoke-direct {v8}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getMoney()D

    move-result-wide v9

    invoke-virtual {v8, v9, v10}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v4

    if-nez v4, :cond_1

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->tvName:Landroid/widget/TextView;

    invoke-virtual {v4, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v1

    if-nez v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mContext:Landroid/content/Context;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->ivHeader:Landroid/widget/ImageView;

    const v8, 0x7f070206

    invoke-static {v1, v0, v4, v8}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_2
    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->tvTransactionNum:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v4, "DDeL6"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->tvId:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeL5"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->tvDate:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->tvTime:Landroid/widget/TextView;

    invoke-virtual {v0, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->tvDueDate:Landroid/widget/TextView;

    invoke-virtual {v0, v7}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_7
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_8

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/yfhPd2;->amount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeL9"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_8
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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0079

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

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-direct {v1, v2}, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;-><init>(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->finish()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeLr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->activeLoan:LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->tCtXq3(LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cOKDA4;->lNRRb5()V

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
