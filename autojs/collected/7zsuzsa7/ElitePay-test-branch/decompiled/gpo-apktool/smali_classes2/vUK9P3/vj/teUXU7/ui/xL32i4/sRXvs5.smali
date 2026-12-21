.class public LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7$ddCJm4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2$eBEAZ1;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00$xseVv7;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7$ddCJm4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2$eBEAZ1;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00$xseVv7;"
    }
.end annotation


# instance fields
.field private deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

.field private flag:Z

.field private getInboxDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;

.field private messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

.field private name:Ljava/lang/String;

.field private readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

.field private retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;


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

.method private close()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->flag:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/hsIyw2;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/hsIyw2;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->finish()V

    return-void
.end method

.method private delete()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeH9"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;->deleteMessage(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method private eGqwe6()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->name:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvActiveCredit:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeHK"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeHJ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvSendReload:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeH4"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->name:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeHw"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method private gIlaJ5()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getRetailerID()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeHE"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeHA"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->startActivity(Landroid/content/Intent;)V

    :cond_1
    return-void
.end method

.method private h2B7b1()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvDelete:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->close:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvActiveCredit:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvSendReload:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5$$tYqgC5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->getInboxDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;->setGetInboxDetailListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7$ddCJm4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;->setReadInboxNewsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2$eBEAZ1;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;->setDeleteMessageListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00$xseVv7;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeHr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->getInboxDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;

    return-void
.end method

.method private loadData()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->getInboxDetailModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getRetailerID()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeHX"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/akSvh7;->getInboxDetail(Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method private nSIZ56()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/bbs9A3;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v1, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getPhoto()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->setPhoto(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getOwnerName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->setName(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getStoreName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->setStoreName(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getRetailerID()I

    move-result v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;->setId(I)V

    const-string v2, "DDeHH"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->startActivity(Landroid/content/Intent;)V

    :cond_1
    return-void
.end method

.method private ql56Q8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvTitle:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getTitle()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->content:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getMessage()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->date:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getCreateTimeUs()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getMsgtype()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeH6"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeH5"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;->readInboxNews(Ljava/lang/String;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public deleteMessageSuccrss()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/oPban5;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/oPban5;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->finish()V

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

.method public getInboxDetailSuccrss(LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getOwnerName()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->name:Ljava/lang/String;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->retailer:LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getPhoto()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->ivHeaderRetail:Landroid/widget/ImageView;

    const v2, 0x7f070206

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->name:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getOwnerName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->storeName:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getStoreName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvBudget:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeH1"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getCurrentWalletBudget()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvLimit:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeHR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getCurrentWalletLimit()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvLoans:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDeHW"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/wbpUm1;->getActiveLoan()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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
    const v0, 0x7f0c003e

    return v0
.end method

.method synthetic lambda$initLisenter$0$com-vj-gcashperaoutlet-ui-activity-AskWalletReloadActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->delete()V

    return-void
.end method

.method synthetic lambda$initLisenter$1$com-vj-gcashperaoutlet-ui-activity-AskWalletReloadActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->close()V

    return-void
.end method

.method synthetic lambda$initLisenter$2$com-vj-gcashperaoutlet-ui-activity-AskWalletReloadActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->gIlaJ5()V

    return-void
.end method

.method synthetic lambda$initLisenter$3$com-vj-gcashperaoutlet-ui-activity-AskWalletReloadActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->nSIZ56()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->close()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->h2B7b1()V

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

.method public readInboxNewsSuccrss()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/sRXvs5;->flag:Z

    return-void
.end method
