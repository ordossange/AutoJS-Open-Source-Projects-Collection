.class public LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6$nUo1J1;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1$xaAWO6;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6$nUo1J1;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1$xaAWO6;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;"
    }
.end annotation


# instance fields
.field private businessType:Ljava/lang/String;

.field private compressedImg:Ljava/lang/String;

.field private forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

.field private forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

.field private getBusniessTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;

.field private getKycDataModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wCNvC5;

.field private hasData:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private ownerStore:Z

.field private picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

.field private selectTypeDialogFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

.field private storePhotoKey:Ljava/lang/String;

.field private storePhotoUrl:Ljava/lang/String;

.field private updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

.field private userCacheFlag:Z

.field watcher:Landroid/text/TextWatcher;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    const-string v1, "DDeTs"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoUrl:Ljava/lang/String;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->watcher:Landroid/text/TextWatcher;

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->userCacheFlag:Z

    return-void
.end method

.method private bnC5I2(IIZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->ivNo:Landroid/widget/ImageView;

    invoke-virtual {v0, p1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->ivChooseTag:Landroid/widget/ImageView;

    invoke-virtual {p1, p2}, Landroid/widget/ImageView;->setVisibility(I)V

    iput-boolean p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->initProgress()V

    return-void
.end method

.method private f6i562()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->hGZ0k1(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0, p0, p0}, LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;->nhFsY4(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getSupportFragmentManager()Landroidx/fragment/app/FragmentManager;

    move-result-object v1

    const-string v2, "DDeTh"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/uk7b37;->show(Landroidx/fragment/app/FragmentManager;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private getData()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeTm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->hasData:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;->getForReviewDetails()V

    :cond_1
    return-void
.end method

.method private getState()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeTI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    const/4 v2, 0x1

    if-nez v0, :cond_1

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    :goto_1
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    const/16 v1, 0x8

    const/4 v3, 0x0

    if-eqz v0, :cond_2

    invoke-direct {p0, v1, v3, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->bnC5I2(IIZ)V

    goto :goto_2

    :cond_2
    invoke-direct {p0, v3, v1, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->bnC5I2(IIZ)V

    :goto_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->initProgress()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v2

    const-string v4, "DDeT0"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->businessType:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v2

    const-string v4, "DDeTL"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->otherType:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v2

    const-string v4, "DDeTt"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->etAgentId:Landroid/widget/EditText;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v2

    const-string v4, "DDeTx"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v2, "DDeT2"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->llAddStorePhoto:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->rlReuploadStorePhoto:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->ivStorePhoto:Landroid/widget/ImageView;

    const v2, 0x7f070207

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_3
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeTT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->hasData:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeTY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->id:Ljava/lang/String;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getBusniessTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wCNvC5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wCNvC5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getKycDataModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wCNvC5;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    return-void
.end method

.method private initProgress()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const-string v1, "DDeTE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgressText(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->progressView:LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;

    const/16 v1, 0x14

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/yk0mN1;->setProgress(I)V

    :cond_1
    return-void
.end method

.method private kv3Dn9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/vsHqW9;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->startActivity(Landroid/content/Intent;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->next:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->ivMoreType:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->rlYes:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->rlNo:Landroid/widget/RelativeLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$tYqgC5;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$tYqgC5;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getBusniessTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;->setGetBusnissTypeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6$nUo1J1;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->tvStroeNameGuide:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$pIt3w2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$pIt3w2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$ju9SJ6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$ju9SJ6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->forReviewDetailsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1;->setForReviewDetailsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hExbC1$xaAWO6;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->llReuploadStorePhoto:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$tJrIS4;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$tJrIS4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->llAddStorePhoto:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$vuFSu9;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1$$vuFSu9;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->setPicturerUpLoadListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0$ayLYy4;)V

    return-void
.end method

.method private next()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/hr85H8;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->businessType:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->otherType:Landroid/widget/EditText;

    invoke-virtual {v3}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->etAgentId:Landroid/widget/EditText;

    invoke-virtual {v4}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_1

    const v0, 0x7f1102f3

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_1
    const-string v5, "DDeTA"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v5, v2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v5

    if-eqz v5, :cond_2

    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v5

    if-eqz v5, :cond_2

    const v0, 0x7f1102f2

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    const-string v5, "DDeT6"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    iget-boolean v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    invoke-virtual {v0, v5, v6}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    const-string v5, "DDeT5"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v0, v5, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeT9"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeTr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeTX"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeTH"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->updateKycRetailer:LvUK9P3/vj/teUXU7/uGmoy8/fyCpk9;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDeTK"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->userCacheFlag:Z

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->t2bLQ4()Ljava/util/Map;

    move-result-object v1

    check-cast v1, Ljava/io/Serializable;

    const-string v2, "DDeTJ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeT4"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeTw"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->id:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private saveState()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->ownerStore:Z

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDeT1"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeTR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->businessType:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeTW"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->otherType:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeTU"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->etAgentId:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeTf"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeTG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoUrl:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;

    move-result-object v0

    const-string v1, "DDeTZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoKey:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sYx8W6;->put(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method private setData(LvUK9P3/vj/teUXU7/uGmoy8/was9A4;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->initProgress()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getStoreDetails()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getStoreDetails()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputApplicationDate:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;->getApplicationDate()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeTz"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    aget-object v2, v2, v3

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;->getStoreName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->toUpperCase()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getImagePathFolder()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getStoreDetails()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;->getStorePhoto()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;->getStorePhoto()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->llAddStorePhoto:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->rlReuploadStorePhoto:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, v3}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->ivStorePhoto:Landroid/widget/ImageView;

    const v1, 0x7f070207

    invoke-static {p0, p1, v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    :cond_1
    return-void
.end method

.method private t2bLQ4()Ljava/util/Map;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    new-instance v1, Ljava/util/HashMap;

    invoke-direct {v1}, Ljava/util/HashMap;-><init>()V

    new-instance v2, Ljava/text/SimpleDateFormat;

    const-string v3, "DDeTn"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {}, Ljava/util/Locale;->getDefault()Ljava/util/Locale;

    move-result-object v4

    invoke-direct {v2, v3, v4}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;Ljava/util/Locale;)V

    new-instance v3, Ljava/util/Date;

    invoke-direct {v3}, Ljava/util/Date;-><init>()V

    invoke-virtual {v2, v3}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeTD"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeT7"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoKey:Ljava/lang/String;

    const-string v3, "DDeT8"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v2, :cond_1

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    goto :goto_1

    :cond_1
    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->forReviewDetails:LvUK9P3/vj/teUXU7/uGmoy8/was9A4;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;->getStoreDetails()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4$a2Bhu7;->getStorePhoto()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v3, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    :goto_1
    const-string v2, "DDeTe"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-interface {v0, v2, v1}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    return-object v0
.end method

.method private t8ReF5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getBusniessTypeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/afsQY6;->getBusniessType()V

    return-void
.end method

.method private toUpperCase()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->inputStoreName:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/qHTYW2/bhjkd1;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/qHTYW2/bhjkd1;-><init>()V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setTransformationMethod(Landroid/text/method/TransformationMethod;)V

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

.method public getBusnissTypeSuccrss(Ljava/util/List;)V
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/hc9BZ1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    const-string p1, "DDeTp"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;-><init>()V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->selectTypeDialogFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setArguments(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->selectTypeDialogFragemnt:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const-string v1, "DDeTy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method public getForReviewDetailsResponse(LvUK9P3/vj/teUXU7/uGmoy8/was9A4;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/was9A4;->getData()LvUK9P3/vj/teUXU7/uGmoy8/was9A4$oH02F5;

    move-result-object v0

    if-eqz v0, :cond_1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->setData(LvUK9P3/vj/teUXU7/uGmoy8/was9A4;)V

    goto :goto_1

    :cond_1
    const-string p1, "DDeTl"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->sF5qg6(Ljava/lang/String;)V

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeTq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeTV"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const v0, 0x10008000

    invoke-virtual {p1, v0}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->startActivity(Landroid/content/Intent;)V

    :goto_1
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
    const v0, 0x7f0c0030

    return v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->next()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->t8ReF5()V

    return-void
.end method

.method synthetic lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    const/4 v0, 0x1

    const/16 v1, 0x8

    invoke-direct {p0, v1, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->bnC5I2(IIZ)V

    return-void
.end method

.method synthetic lambda$initListener$3$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    const/16 v0, 0x8

    invoke-direct {p0, p1, v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->bnC5I2(IIZ)V

    return-void
.end method

.method synthetic lambda$initListener$4$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->kv3Dn9()V

    return-void
.end method

.method synthetic lambda$initListener$5$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->finish()V

    return-void
.end method

.method synthetic lambda$initListener$6$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->f6i562()V

    return-void
.end method

.method synthetic lambda$initListener$7$com-vj-gcashperaoutlet-ui-activity-ApplicationActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->f6i562()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getState()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->initProgress()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->toUpperCase()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->lNRRb5()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->saveState()V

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
    const p1, 0x7f11018a

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 p2, 0x1

    invoke-virtual {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->sF5qg6(Ljava/lang/String;Z)V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->f6i562()V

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

    const/16 v1, 0x2717

    if-eq v0, v1, :cond_3

    const/16 p1, 0x2731

    if-eq v0, p1, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->businessType:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->businessType:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    const-string p1, "DDeTv"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->businessType:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->rlOtherBusnisstype:Landroid/widget/RelativeLayout;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->rlOtherBusnisstype:Landroid/widget/RelativeLayout;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    goto :goto_1

    :cond_3
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getTag()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeTM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_6

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getImg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/uCllI3;->getCompressedImg()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->compressedImg:Ljava/lang/String;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->d4tev0(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_5

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->hRZk81(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_4

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->ndIJB2(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->picturerUpLoadModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lHA1d0;->picturerUpLoad(Ljava/lang/String;)V

    return-void

    :cond_4
    const p1, 0x7f1102dd

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    const p1, 0x7f1102dc

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->sF5qg6(Ljava/lang/String;)V

    :cond_6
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
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onRestart()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->userCacheFlag:Z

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

.method public picturerUpLoadFail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public picturerUpLoadSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->llAddStorePhoto:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->llReuploadStorePhoto:Landroid/widget/LinearLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getKey()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoKey:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nXZrN1;->getImg()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoUrl:Ljava/lang/String;

    invoke-static {p0}, Lcom/bumptech/glide/Glide;->with(Landroidx/fragment/app/FragmentActivity;)Lcom/bumptech/glide/RequestManager;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->storePhotoUrl:Ljava/lang/String;

    invoke-virtual {p1, v0}, Lcom/bumptech/glide/RequestManager;->load(Ljava/lang/String;)Lcom/bumptech/glide/RequestBuilder;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/d5qrL1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/c5HV42;->ivStorePhoto:Landroid/widget/ImageView;

    invoke-virtual {p1, v0}, Lcom/bumptech/glide/RequestBuilder;->into(Landroid/widget/ImageView;)Lcom/bumptech/glide/request/target/ViewTarget;

    return-void
.end method
