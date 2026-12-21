.class public LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19$ugZvU4;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;",
        ">;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19$ugZvU4;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;

.field private getFrontlinerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;",
            ">;"
        }
    .end annotation
.end field

.field private mHandler:Landroid/os/Handler;

.field private mRunnable:Ljava/lang/Runnable;

.field private page:I

.field private search:Z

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->search:Z

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->watcher:Landroid/text/TextWatcher;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mRunnable:Ljava/lang/Runnable;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mHandler:Landroid/os/Handler;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)Ljava/lang/Runnable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mHandler:Landroid/os/Handler;

    return-object p0
.end method

.method static synthetic access$202(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->search:Z

    return p1
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->getFrontlinerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->getFrontlinerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;->setGetFrontlinerListListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19$ugZvU4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->etSearch:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->addFrontliner:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->getFrontlinerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    const/16 v2, 0xf

    invoke-virtual {v0, p1, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;->getFrontlinerList(Ljava/lang/String;II)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->getFrontlinerListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nLhm19;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mContext:Landroid/content/Context;

    const v3, 0x7f0c0117

    invoke-direct {v0, v3, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;-><init>(ILjava/util/List;Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->sukiList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->sukiList:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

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

.method public getFrontlinerListFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public getFrontlinerListSuccessful(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->search:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_3

    const-string p1, "DDeHU"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->sF5qg6(Ljava/lang/String;)V

    :cond_3
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/wyi2m4;->setNewData(Ljava/util/List;)V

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
    const v0, 0x7f0c006a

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
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f090060

    if-eq p1, v0, :cond_2

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->finish()V

    goto :goto_1

    :cond_2
    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/jDBWS2;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->startActivity(Landroid/content/Intent;)V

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

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->ql56Q8()V

    const-string p1, "DDeHf"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->loadData(Ljava/lang/String;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->lNRRb5()V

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
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result p1

    const/16 v0, 0x2732

    if-eq p1, v0, :cond_1

    const/16 v0, 0x2733

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {p1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->autoRefresh()Z

    :goto_1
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
    new-instance p1, Landroid/content/Intent;

    const-class p2, LvUK9P3/vj/teUXU7/ui/xL32i4/bKqPI4;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getFrontlinerProfileId()I

    move-result v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, "DDeHG"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    const-string v0, "DDeHZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/lNQGq9;->getFrontlinerProfileId()I

    move-result p2

    const-string p3, "DDeHz"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;I)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->startActivity(Landroid/content/Intent;)V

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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->search:Z

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->loadData(Ljava/lang/String;)V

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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->search:Z

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->page:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/cqvXx6;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/kgiOn7;->loadData(Ljava/lang/String;)V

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
