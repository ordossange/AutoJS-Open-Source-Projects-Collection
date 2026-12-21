.class public LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80$sH5eJ9;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80$sH5eJ9;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

.field private from:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;",
            ">;"
        }
    .end annotation
.end field

.field private mHandler:Landroid/os/Handler;

.field private mRunnable:Ljava/lang/Runnable;

.field private page:I

.field private search:Z

.field private searchRetailerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;

.field watcher:Landroid/text/TextWatcher;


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->search:Z

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mHandler:Landroid/os/Handler;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->watcher:Landroid/text/TextWatcher;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3$3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mRunnable:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->search:Z

    return p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->searchRetailerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;)Ljava/lang/Runnable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;)Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mHandler:Landroid/os/Handler;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->etSearch:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->searchRetailerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;->setSearchRetailerListListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80$sH5eJ9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    return-void
.end method

.method private loadData(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->searchRetailerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    const/16 v2, 0xf

    invoke-virtual {v0, p1, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;->getRetailerList(Ljava/lang/String;II)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mContext:Landroid/content/Context;

    const v3, 0x7f0c0118

    invoke-direct {v0, v3, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;-><init>(ILjava/util/List;Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->listRetailers:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->listRetailers:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->aqsYn8(Landroid/content/Context;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;->setEmptyView(Landroid/view/View;)V

    return-void
.end method

.method private setData(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->search:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_3

    const-string p1, "DDeM9"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->sF5qg6(Ljava/lang/String;)V

    :cond_3
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/i63s74;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/i63s74;->setNewData(Ljava/util/List;)V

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
    const v0, 0x7f0c0081

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->finish()V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeMr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->from:Ljava/lang/String;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    const-string p1, "DDeMX"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->from:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->title:Landroid/widget/TextView;

    const-string v0, "DDeMH"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->searchRetailerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/rVmE80;

    const-string p1, "DDeMK"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->loadData(Ljava/lang/String;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->lNRRb5()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p1, "DDeMJ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->from:Ljava/lang/String;

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/udahO9;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDeM4"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_1
    new-instance p1, Landroid/content/Intent;

    const-class p2, LvUK9P3/vj/teUXU7/ui/xL32i4/bbs9A3;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDeMw"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public onLoadMore(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->search:Z

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->loadData(Ljava/lang/String;)V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onRefresh(LvUK9P3/kbFx02/y6gpA7/qCR497/w8di73/anIF22;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->search:Z

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->loadData(Ljava/lang/String;)V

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

.method public searchRetailerListFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/mSFRf8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public searchRetailerListSuccrss(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;->setData(Ljava/util/List;)V

    return-void
.end method
