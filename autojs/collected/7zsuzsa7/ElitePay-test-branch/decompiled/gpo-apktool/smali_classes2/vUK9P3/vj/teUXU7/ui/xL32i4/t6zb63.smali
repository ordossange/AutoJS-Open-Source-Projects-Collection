.class public LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0$aAU4U0;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0$aAU4U0;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;

.field private kitaBeanDao:LvUK9P3/vj/teUXU7/jVIPX5/wAisk6;

.field private kitaList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;",
            ">;"
        }
    .end annotation
.end field

.field private mHandler:Landroid/os/Handler;

.field private mRunnable:Ljava/lang/Runnable;

.field private myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

.field private page:I

.field private searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

.field private searchHistoryList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private searchHistoryListTemp:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;",
            ">;"
        }
    .end annotation
.end field

.field private searchStr:Ljava/lang/String;

.field private sukiTransactionsListAdapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

.field private type:Ljava/lang/String;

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryListTemp:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    const-string v0, "DDeyr"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->type:Ljava/lang/String;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mHandler:Landroid/os/Handler;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->watcher:Landroid/text/TextWatcher;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$$w5EQ72;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mRunnable:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    return p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->loadData()V

    return-void
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)Ljava/lang/Runnable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;)Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mHandler:Landroid/os/Handler;

    return-object p0
.end method

.method private eOnAn9()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getSearchHistoryDao()LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/QueryBuilder;->list()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryListTemp:Ljava/util/List;

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryListTemp:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    if-ge v0, v1, :cond_2

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryListTemp:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;->getKeyword()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryListTemp:Ljava/util/List;

    invoke-interface {v2, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;->getKeyword()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    :cond_1
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->llDeleteSearch:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;->setOnItemChildClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->etSearch:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;->setMyKitaListListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0$aAU4U0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sukiTransactionsListAdapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    return-void
.end method

.method private loadData()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->etSearch:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v3

    iput-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchStr:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    iget v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    const/16 v7, 0xf

    iget-object v8, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->type:Ljava/lang/String;

    const-string v2, "DDeyX"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v5, "DDeyH"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const-string v6, "DDeyK"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual/range {v1 .. v8}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;->getkitaList(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    return-void
.end method

.method private oROqf3()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;

    const v1, 0x7f0c0121

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mContext:Landroid/content/Context;

    const v2, 0x7f0c0129

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;-><init>(Landroid/content/Context;ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sukiTransactionsListAdapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->kitaList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->kitaList:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sukiTransactionsListAdapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    return-void
.end method

.method private sMjBh9(Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    new-instance v1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;

    invoke-direct {v1, p1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;->insert(Ljava/lang/Object;)J

    :cond_1
    return-void
.end method

.method private vU1t54(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_2

    const-string p1, "DDeyJ"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sF5qg6(Ljava/lang/String;)V

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sukiTransactionsListAdapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;->setNewData(Ljava/util/List;)V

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
    const v0, 0x7f0c009c

    return v0
.end method

.method synthetic lambda$new$0$com-vj-gcashperaoutlet-ui-activity-SearchActivity()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mHandler:Landroid/os/Handler;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/os/Handler;->sendEmptyMessage(I)Z

    return-void
.end method

.method public myKitaListFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public myKitaListSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->history:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setVisibility(I)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->vU1t54(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sukiTransactionsListAdapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;->setEmptyView(Landroid/view/View;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->sMjBh9(Ljava/lang/String;)V

    :cond_1
    return-void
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

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_2

    const v0, 0x7f0902d0

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;->deleteAll()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/nrbxh9/q8yb79;->notifyDataSetChanged()V

    goto :goto_1

    :cond_2
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->finish()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->eOnAn9()V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mContext:Landroid/content/Context;

    check-cast v0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->oROqf3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->lNRRb5()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onItemChildClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p2

    const v0, 0x7f0900f0

    if-eq p2, v0, :cond_2

    const p1, 0x7f0902fb

    if-eq p2, p1, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/String;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchStr:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ilPqr5;->etSearch:Landroid/widget/EditText;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchStr:Ljava/lang/String;

    invoke-virtual {p1, p2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchStr:Ljava/lang/String;

    iget v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    const/16 v6, 0xf

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->type:Ljava/lang/String;

    const-string v1, "DDey4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v4, "DDeyw"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const-string v5, "DDey1"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual/range {v0 .. v7}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;->getkitaList(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryList:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    invoke-virtual {p1, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemRemoved(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryDao:LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object p1

    sget-object p2, LvUK9P3/vj/teUXU7/jVIPX5/wX8wq8$fHqvG2;->Keyword:Lorg/greenrobot/greendao/Property;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->searchHistoryListTemp:Ljava/util/List;

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;

    invoke-virtual {p3}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/rLxhx7;->getKeyword()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p2, p3}, Lorg/greenrobot/greendao/Property;->eq(Ljava/lang/Object;)Lorg/greenrobot/greendao/query/WhereCondition;

    move-result-object p2

    const/4 p3, 0x0

    new-array p3, p3, [Lorg/greenrobot/greendao/query/WhereCondition;

    invoke-virtual {p1, p2, p3}, Lorg/greenrobot/greendao/query/QueryBuilder;->where(Lorg/greenrobot/greendao/query/WhereCondition;[Lorg/greenrobot/greendao/query/WhereCondition;)Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object p1

    invoke-virtual {p1}, Lorg/greenrobot/greendao/query/QueryBuilder;->buildDelete()Lorg/greenrobot/greendao/query/DeleteQuery;

    move-result-object p1

    invoke-virtual {p1}, Lorg/greenrobot/greendao/query/DeleteQuery;->executeDeleteWithoutDetachingEntities()V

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

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/iD0Rz0;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->kitaList:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDeyR"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->startActivity(Landroid/content/Intent;)V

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
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->loadData()V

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
    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;->loadData()V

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
