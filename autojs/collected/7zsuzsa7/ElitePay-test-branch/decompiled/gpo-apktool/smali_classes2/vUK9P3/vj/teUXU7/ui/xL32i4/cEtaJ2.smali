.class public LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;",
        ">;",
        "Landroid/view/View$OnClickListener;"
    }
.end annotation


# instance fields
.field private amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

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

.field protected preferencesHelper:LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;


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
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/MediaController;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, Landroid/widget/MediaController;-><init>(Landroid/content/Context;Z)V

    const/4 v1, 0x1

    new-array v2, v1, [Landroid/widget/SeekBar;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    invoke-virtual {v0, v3}, Landroid/widget/MediaController;->setAnchorView(Landroid/view/View;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;->getVideoFilePath()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    new-instance v5, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;

    invoke-direct {v5, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;)V

    invoke-virtual {v4, v5}, Landroid/widget/VideoView;->setOnCompletionListener(Landroid/media/MediaPlayer$OnCompletionListener;)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    invoke-virtual {v4, v0}, Landroid/widget/VideoView;->setMediaController(Landroid/widget/MediaController;)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v4, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v4, v4, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    invoke-virtual {v4, v3}, Landroid/widget/VideoView;->setVideoURI(Landroid/net/Uri;)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    invoke-virtual {v3}, Landroid/widget/VideoView;->requestFocus()Z

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    invoke-virtual {v3, v1}, Landroid/widget/VideoView;->setClipToOutline(Z)V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoViewContainer:Landroid/widget/FrameLayout;

    invoke-virtual {v3, v1}, Landroid/widget/FrameLayout;->setClipToOutline(Z)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->videoView1:Landroid/widget/VideoView;

    new-instance v3, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;

    invoke-direct {v3, p0, v2, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;[Landroid/widget/SeekBar;Landroid/widget/MediaController;)V

    invoke-virtual {v1, v3}, Landroid/widget/VideoView;->setOnPreparedListener(Landroid/media/MediaPlayer$OnPreparedListener;)V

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDey0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeyL"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getIntExtra(Ljava/lang/String;I)I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->part:I

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeyt"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, Ljava/util/HashMap;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mapAnswer:Ljava/util/HashMap;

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
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->preferencesHelper:LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->preferencesHelper:LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v2, "DDeyx"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getBooleanValue(Ljava/lang/String;)Z

    move-result v1

    if-nez v1, :cond_1

    const-string v1, "DDey2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hvU528;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    const v0, 0x7f0c002c

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_2

    const v0, 0x7f09009d

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/toy9c1;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v0, Lcom/google/gson/Gson;

    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->amlaQuestionnaire:LvUK9P3/vj/teUXU7/uGmoy8/aErFO6;

    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeyT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDeyY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->part:I

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    const-string v0, "DDeyE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->mapAnswer:Ljava/util/HashMap;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->finish()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cEtaJ2;->lNRRb5()V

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
