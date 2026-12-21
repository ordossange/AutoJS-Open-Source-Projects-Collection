.class public LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9$qxobB7;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zeMOV3;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9$qxobB7;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zeMOV3;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

.field private flag:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/d9Zxi6;",
            ">;"
        }
    .end annotation
.end field

.field private page:I

.field private reloadHistoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

.field private type:Ljava/lang/String;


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

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    return-void
.end method

.method private dycRq3()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    const v1, 0x7f0c0120

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-direct {v0, p0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;-><init>(Landroid/content/Context;ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;->setEmptyView(Landroid/view/View;)V

    return-void
.end method

.method private eoUUC8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->llFilter:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;->setOnItemChildClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->reloadHistoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;->setGetReloadHistoryListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9$qxobB7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    return-void
.end method

.method private loadData()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->reloadHistoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->type:Ljava/lang/String;

    iget v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    const/16 v3, 0xf

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;->getReloadHistory(Ljava/lang/String;II)V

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
    const v0, 0x7f0c0094

    return v0
.end method

.method public getReloadHistoryFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public getReloadHistorySuccessful(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/d9Zxi6;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/vcNNz1;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;->setNewData(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/nrbxh9/rCYSM7;->notifyDataSetChanged()V

    return-void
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

    const v0, 0x7f0902dc

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/iHlnG1;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/iHlnG1;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const-string v1, "DDeRQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/iHlnG1;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->finish()V

    :goto_1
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeRF"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->flag:Ljava/lang/String;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->eoUUC8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->dycRq3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->lNRRb5()V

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
    .locals 3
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

    const/16 v1, 0x271f

    if-ne v0, v1, :cond_1

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;->getType()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->type:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->reloadHistoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->type:Ljava/lang/String;

    const/4 v1, 0x1

    const/16 v2, 0xf

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;->getReloadHistory(Ljava/lang/String;II)V

    :cond_1
    return-void
.end method

.method public onItemChildClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/d9Zxi6;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d9Zxi6;->mYsiQ7()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DDeRP"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->list:Ljava/util/List;

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/d9Zxi6;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/d9Zxi6;->getLoanStatus()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DDeRB"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p2, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    const-class p2, LvUK9P3/vj/teUXU7/ui/xL32i4/j85C90;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->startActivity(Landroid/content/Intent;)V

    :cond_1
    return-void
.end method

.method public onLoadMore(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->reloadHistoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->type:Ljava/lang/String;

    const/16 v2, 0xf

    invoke-virtual {v0, v1, p1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;->getReloadHistory(Ljava/lang/String;II)V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onRefresh(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->page:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->reloadHistoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;->type:Ljava/lang/String;

    const/16 v2, 0xf

    invoke-virtual {v0, v1, p1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/v07gr9;->getReloadHistory(Ljava/lang/String;II)V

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
