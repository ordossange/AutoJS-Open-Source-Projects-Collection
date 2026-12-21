.class public LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3$mH4Fk7;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3$mH4Fk7;"
    }
.end annotation


# instance fields
.field private id:Ljava/lang/String;

.field private isFistShow:Z

.field private isRenewalOnly:Z

.field private kyc:Ljava/lang/String;

.field private reason:Ljava/lang/String;

.field private retailerResubmitRenewalStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;

.field private status:Ljava/lang/String;

.field private userInfo:LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;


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

    const-string v0, "DDeUO"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->reason:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->isRenewalOnly:Z

    return-void
.end method

.method private initIntent()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeUo"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    const-string v1, "DDeUi"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->kyc:Ljava/lang/String;

    const-string v1, "DDeUC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->reason:Ljava/lang/String;

    const-string v1, "DDeU3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->id:Ljava/lang/String;

    const-string v1, "DDeUQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->userInfo:LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDeUF"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-class v1, [Ljava/lang/String;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->oPi2D2(Ljava/lang/String;Ljava/lang/Class;)Ljava/util/List;

    move-result-object v0

    const/4 v1, 0x0

    :goto_1
    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    if-ge v1, v2, :cond_1

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->reason:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "DDeUP"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    iput-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->reason:Ljava/lang/String;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_1
    return-void
.end method

.method private initModel()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->retailerResubmitRenewalStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->retailerResubmitRenewalStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;->setRetailerResubmitRenewalStatusListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3$mH4Fk7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private next()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeUB"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->kyc:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_6

    const-string v0, "DDeUj"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->kyc:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto/16 :goto_2

    :cond_1
    const-string v0, "DDeUb"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->finish()V

    goto/16 :goto_3

    :cond_2
    const-string v0, "DDeUN"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const-string v1, "DDefs"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDefn"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_3

    new-instance v0, Landroid/content/Intent;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mContext:Landroid/content/Context;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;

    invoke-direct {v0, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->id:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->startActivity(Landroid/content/Intent;)V

    goto/16 :goto_3

    :cond_3
    const-string v0, "DDefD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->isRenewalOnly:Z

    if-eqz v0, :cond_4

    new-instance v0, Landroid/content/Intent;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mContext:Landroid/content/Context;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/wzCHO6;

    invoke-direct {v0, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v3, "DDef7"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x1

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    goto :goto_1

    :cond_4
    new-instance v0, Landroid/content/Intent;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mContext:Landroid/content/Context;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;

    invoke-direct {v0, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    :goto_1
    invoke-virtual {v0, v2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->startActivity(Landroid/content/Intent;)V

    goto :goto_3

    :cond_5
    const-string v0, "DDef8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_7

    new-instance v0, Landroid/content/Intent;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mContext:Landroid/content/Context;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {v0, v3, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {v0, v2, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const v1, 0x10008000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->startActivity(Landroid/content/Intent;)V

    goto :goto_3

    :cond_6
    :goto_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDefe"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putBooleanValue(Ljava/lang/String;Ljava/lang/Boolean;)V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/pVQ229;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->startActivity(Landroid/content/Intent;)V

    :cond_7
    :goto_3
    return-void
.end method

.method private rfot80()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->retailerResubmitRenewalStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/qTLwL3;->getRetailerResubmitRenewalStatus()V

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
    const v0, 0x7f0c0041

    return v0
.end method

.method public getRetailerResubmitRenewalStatusResponse(LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1;->getData()LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/aTvTW1$oH02F5;->getRenewalApplicationStatus()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDefm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-nez p1, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->isRenewalOnly:Z

    goto :goto_1

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->isRenewalOnly:Z

    :goto_1
    return-void
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-AuditStatusActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->next()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-AuditStatusActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->finish()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const-string v0, "DDefI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getBooleanValue(Ljava/lang/String;)Z

    move-result p1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->isFistShow:Z

    const-string p1, "DDef0"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->kyc:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const v0, 0x7f0701fc

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f1100e1

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->img:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->title:Landroid/widget/TextView;

    const v1, 0x7f1101aa

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    const p1, 0x7f11030e

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    const-string v2, "DDefL"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {p1, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->content:Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    const-string p1, "DDeft"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->kyc:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f110170

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->img:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->title:Landroid/widget/TextView;

    const v1, 0x7f11032b

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->content:Landroid/widget/TextView;

    const v1, 0x7f11009d

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    :cond_2
    const-string p1, "DDefx"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {p1, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const v1, 0x7f1101c7

    const v2, 0x7f1100df

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->img:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->title:Landroid/widget/TextView;

    const v3, 0x7f1101a9

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->content:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    const-string v3, "DDef2"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/16 v3, 0x8

    if-eqz p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->back:Landroid/widget/ImageView;

    invoke-virtual {p1, v3}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->img:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->title:Landroid/widget/TextView;

    const v0, 0x7f1101c0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->content:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    :cond_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    const-string v0, "DDefT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const-string v1, "DDefY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez p1, :cond_5

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_8

    :cond_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->img:Landroid/widget/ImageView;

    const v2, 0x7f0701ed

    invoke-virtual {p1, v2}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    const/4 v0, 0x0

    if-eqz p1, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->title:Landroid/widget/TextView;

    const v1, 0x7f1101a8

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    goto :goto_1

    :cond_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->status:Ljava/lang/String;

    invoke-virtual {v1, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_7

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->caption:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->content:Landroid/widget/TextView;

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->caption:Landroid/widget/TextView;

    const v1, 0x7f110043

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->title:Landroid/widget/TextView;

    const v1, 0x7f110035

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    :cond_7
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->content:Landroid/widget/TextView;

    const v1, 0x7f1101c6

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f1101c5

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->btnNext:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->reason:Landroid/widget/TextView;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/vuowS3;->reason:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->reason:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_8
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->rfot80()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;->lNRRb5()V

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
