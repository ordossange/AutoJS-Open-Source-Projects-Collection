.class public LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00$xseVv7;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2$eBEAZ1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00$xseVv7;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2$eBEAZ1;"
    }
.end annotation


# instance fields
.field private deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

.field private flag:Z

.field private messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

.field private readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;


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

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->flag:Z

    return p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    return-object p0
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeJX"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;->setReadInboxNewsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2$eBEAZ1;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;->close:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;->deleteItem:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;->setDeleteMessageListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00$xseVv7;)V

    return-void
.end method

.method private ql56Q8()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->deleteMessageModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/pcTq00;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getCreateTimeUs()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeJ6"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->split(Ljava/lang/String;)[Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;->title:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getTitle()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;->content:Landroid/widget/TextView;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getMessage()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/iiOJ41;->date:Landroid/widget/TextView;

    const/4 v2, 0x0

    aget-object v2, v0, v2

    const/4 v3, 0x1

    aget-object v0, v0, v3

    filled-new-array {v2, v0}, [Ljava/lang/Object;

    move-result-object v0

    const-string v2, "DDeJ5"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getMsgtype()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeJ9"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->messageBean:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/byts86$rvxw95;->getId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeJr"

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

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->finish()V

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
    const v0, 0x7f0c0083

    return v0
.end method

.method public onBackPressed()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->flag:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/hsIyw2;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/hsIyw2;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->finish()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->readInboxNewsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bgwBw2;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->lNRRb5()V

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

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/gYNWX9;->flag:Z

    return-void
.end method
