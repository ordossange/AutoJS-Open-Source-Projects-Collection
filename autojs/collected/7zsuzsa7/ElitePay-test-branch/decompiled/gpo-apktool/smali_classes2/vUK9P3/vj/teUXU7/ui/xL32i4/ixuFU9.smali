.class public LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8$vU33J5;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8$vU33J5;"
    }
.end annotation


# instance fields
.field private alternateMobile:Ljava/lang/String;

.field private checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

.field private keyFrom:Ljava/lang/String;

.field private payMode:I

.field private phone:Ljava/lang/String;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private rl_root:Landroid/widget/RelativeLayout;

.field private serviceType:Ljava/lang/String;

.field private transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;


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

.method private aTFIi6()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe0Z"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llAccountNumber:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->accountNumber:Landroid/widget/TextView;

    const-string v2, "DDe0z"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getAccountName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llTransactionAmount:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llConvenienceFee:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvTransactionAmount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe0h"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getTransAmount()D

    move-result-wide v3

    invoke-static {v3, v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvConvenienceFee:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getConvenienceFee()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method private checkPermission()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe0X"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Landroidx/core/content/ContextCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v1

    const/4 v2, -0x1

    if-ne v1, v2, :cond_1

    sget v1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v2, 0x1f

    if-lt v1, v2, :cond_2

    const/4 v1, 0x4

    new-array v1, v1, [Ljava/lang/String;

    const/4 v2, 0x0

    aput-object v0, v1, v2

    const/4 v0, 0x1

    const-string v2, "DDe0H"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v0

    const-string v0, "DDe0K"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v2, 0x2

    aput-object v0, v1, v2

    const/4 v0, 0x3

    const-string v3, "DDe0J"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v0

    invoke-static {p0, v1, v2}, Landroidx/core/app/ActivityCompat;->requestPermissions(Landroid/app/Activity;[Ljava/lang/String;I)V

    return-void

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llRoot:Landroid/widget/LinearLayout;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    :cond_2
    return-void
.end method

.method private close()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->startActivity(Landroid/content/Intent;)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/e9KMf8;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/e9KMf8;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method private dzBDh8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe0V"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    const-string v1, "DDe0v"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    const-string v1, "DDe0M"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->alternateMobile:Ljava/lang/String;

    return-void
.end method

.method private initModel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    return-void
.end method

.method private kCCZF7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerName()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvPhone:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvName:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvName:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerPlaintextMobile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvSaveProfile:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->isDap()Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvPhone:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerPlaintextMobile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvPhone:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerMobile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    return-void
.end method

.method private kxllm1(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvTransactionNum:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, p1}, Landroid/content/res/Resources;->getColor(I)I

    move-result p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->date:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->time:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->customDetail:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->type:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvServiceName:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvAmount:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p2}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    return-void
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;->setCustomStatusListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8$vU33J5;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->close:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->sava:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvSaveProfile:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->print:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9$$tYqgC5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private nfB1f3()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe0U"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llVariant:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->variant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/pDJ5w6;->hXC5a9(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvVariant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getVariant()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getFirstField()Ljava/lang/String;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerPlaintextMobile()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llAccountNumber:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llAccountNumber:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->accountNumber:Landroid/widget/TextView;

    const-string v1, "DDe0f"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getAccountNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvServiceName:Landroid/widget/TextView;

    const-string v1, "DDe0G"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p0}, LvUK9P3/vj/teUXU7/zQOAa7/pDJ5w6;->iLi4b6(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvDesc:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->eOTc23()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    return-void
.end method

.method private oaP6E7(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "DDe0a"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const v1, 0x7f050305

    if-eqz v0, :cond_1

    const v0, 0x7f0700a7

    const v2, 0x7f0701fc

    invoke-direct {p0, p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->setStatus(Ljava/lang/String;III)V

    goto :goto_1

    :cond_1
    const-string v0, "DDe0S"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    const v0, 0x7f0700b9

    const v2, 0x7f07012e

    invoke-direct {p0, p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->setStatus(Ljava/lang/String;III)V

    :cond_2
    :goto_1
    return-void
.end method

.method private qixov3(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDe0A"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe06"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe05"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe09"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "DDe0r"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v1, 0x1

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private sWWt32(Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;-><init>()V

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->setMobile(Ljava/lang/String;)V

    new-instance v1, Landroid/content/Intent;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mContext:Landroid/content/Context;

    const-class v3, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;

    invoke-direct {v1, v2, v3}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v2, "DDe0p"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "DDe0y"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p1, "DDe0l"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "DDe0q"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->serviceType:Ljava/lang/String;

    invoke-virtual {v1, p1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private setStatus(Ljava/lang/String;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->status:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->status:Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->status:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->ivStatus:Landroid/widget/ImageView;

    invoke-virtual {p1, p4}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method private t0mS60()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe01"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llAccountNumber:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->accountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getFirstField()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->variant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getSecondField()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->accountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getFirstFieldName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->variant:Landroid/widget/TextView;

    const-string v2, "DDe0R"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getAccountNumber()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llVariant:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvVariant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getIdentifier()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llTransactionAmount:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llConvenienceFee:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvTransactionAmount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe0W"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getTransAmount()D

    move-result-wide v3

    invoke-static {v3, v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvConvenienceFee:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getConvenienceFee()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    return-void
.end method

.method private vU1t54()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    if-eqz v0, :cond_2

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerImg()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->ivHeader:Landroid/widget/ImageView;

    const v2, 0x7f070206

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvTransactionNum:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe0k"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getOrderNo()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvDate:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getPayDate()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvTime:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getPayTime()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerPlaintextMobile()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->phone:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->amount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe0g"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getMoney()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvType:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1, p0}, LvUK9P3/vj/teUXU7/zQOAa7/pDJ5w6;->getType(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getStatus()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->serviceType:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->mYsiQ7()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDe0d"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->ivPaindWithGlobe:Landroid/widget/ImageView;

    const/4 v2, 0x0

    invoke-virtual {v1, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    :cond_1
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvServiceName:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, p0}, LvUK9P3/vj/teUXU7/zQOAa7/pDJ5w6;->iLi4b6(Ljava/lang/String;Landroid/content/Context;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvDesc:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getProductName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->oaP6E7(Ljava/lang/String;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->kCCZF7()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->nfB1f3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->aTFIi6()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->yYYFF1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->t0mS60()V

    :cond_2
    return-void
.end method

.method private wSaH54()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->payMode:I

    const/4 v1, 0x3

    const/4 v2, 0x0

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->paindWithGlobe:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :cond_1
    const/4 v1, 0x2

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->ivPaindWithGcash:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    :cond_2
    :goto_1
    return-void
.end method

.method private yYYFF1()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe04"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llAccountNumber:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->accountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getFirstField()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->variant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getSecondField()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->accountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getFirstFieldName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->variant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getSecondFieldName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getAccountNumber()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llVariant:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvVariant:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getSecondField()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llTransactionAmount:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llConvenienceFee:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvTransactionAmount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe0w"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getTransAmount()D

    move-result-wide v3

    invoke-static {v3, v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvConvenienceFee:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getConvenienceFee()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    return-void
.end method


# virtual methods
.method public checkCustomStatusSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe0u"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;->getCustomerStatus()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "DDe0c"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;->getCustomerStatus()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "DDe0O"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;->getCustomerStatus()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDe0o"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe0i"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDe0C"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->phone:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDe03"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->startActivity(Landroid/content/Intent;)V

    goto :goto_2

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->phone:Ljava/lang/String;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->sWWt32(Ljava/lang/String;)V

    :goto_2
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
    const v0, 0x7f0c00b8

    return v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-NotAddCustomTransactionDetailsActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->close()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-NotAddCustomTransactionDetailsActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->rlRoot:Landroid/widget/RelativeLayout;

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->cBZrl1(Landroid/app/Activity;Landroid/view/View;)V

    const-string p1, "DDe0Q"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method synthetic lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-NotAddCustomTransactionDetailsActivity(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->h4JBJ1()Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->phone:Ljava/lang/String;

    const-string v1, "DDe0F"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;->checkCustomStatus(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method synthetic lambda$initListener$3$com-vj-gcashperaoutlet-ui-activity-NotAddCustomTransactionDetailsActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const p1, 0x7f050031

    invoke-direct {p0, p1, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->kxllm1(II)V

    sget p1, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1f

    if-lt p1, v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->checkPermission()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mContext:Landroid/content/Context;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llRoot:Landroid/widget/LinearLayout;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    :goto_1
    return-void
.end method

.method public onBackPressed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->close()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->initModel()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->vU1t54()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->lNRRb5()V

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

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const p1, 0x7f110056

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public varargs onEasyPermissionGranted(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mContext:Landroid/content/Context;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->llRoot:Landroid/widget/LinearLayout;

    invoke-static {p1, p2}, LvUK9P3/vj/teUXU7/kGX9x2/z0TE32;->pbh6o0(Landroid/content/Context;Landroid/widget/LinearLayout;)V

    return-void
.end method

.method public onEvent(LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;)V
    .locals 2
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result v0

    const/16 v1, 0x2716

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/he3W08;->getName()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvSaveProfile:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvPhone:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvName:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/kfMxM4;->tvName:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->transactionDeail:LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->getCustomerPlaintextMobile()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method protected onRestart()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onRestart()V

    const v0, 0x7f050025

    const v1, 0x7f0502f2

    invoke-direct {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;->kxllm1(II)V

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
