.class public LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7$mNBvz4;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zeMOV3;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7$mNBvz4;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zeMOV3;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

.field private from:Ljava/lang/String;

.field private id:Ljava/lang/String;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;",
            ">;"
        }
    .end annotation
.end field

.field private name:Ljava/lang/String;

.field private page:I

.field private queryCustomTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;

.field private recyclerview:Landroidx/recyclerview/widget/RecyclerView;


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    return-void
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe9o"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->from:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->title:Landroid/widget/TextView;

    const-string v1, "DDe9i"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setEnableLoadMore(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    goto :goto_1

    :cond_1
    const-string v0, "DDe9C"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->from:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->title:Landroid/widget/TextView;

    const-string v1, "DDe93"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setEnableLoadMore(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    :cond_2
    :goto_1
    return-void
.end method

.method private getData()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe9a"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->from:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->queryCustomTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->id:Ljava/lang/String;

    iget v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    const/4 v3, 0x1

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;->getCustomTransaction(Ljava/lang/String;II)V

    goto :goto_1

    :cond_1
    const-string v0, "DDe9S"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->from:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->queryCustomTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->id:Ljava/lang/String;

    iget v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    const/4 v3, 0x0

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;->getCustomTransaction(Ljava/lang/String;II)V

    :cond_2
    :goto_1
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe9u"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->from:Ljava/lang/String;

    const-string v1, "DDe9c"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->name:Ljava/lang/String;

    const-string v1, "DDe9O"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->id:Ljava/lang/String;

    return-void
.end method

.method private lFI733()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    const v0, 0x7f09040c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/RecyclerView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

    const v1, 0x7f0c0129

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

    invoke-static {p0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->getEmptyView(Landroid/content/Context;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;->setEmptyView(Landroid/view/View;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->queryCustomTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;->setGetCustomTransactionListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7$mNBvz4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zeMOV3;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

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

.method public getCustomTransactionFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public getCustomTransactionSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lKH494;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_2

    const-string p1, "DDe9Q"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->sF5qg6(Ljava/lang/String;)V

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/ehLLw0;->setNewData(Ljava/util/List;)V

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
    const v0, 0x7f0c00b9

    return v0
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->dzBDh8()V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->queryCustomTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xutNi7;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->getData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->lFI733()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->lNRRb5()V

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
    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/iD0Rz0;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDe9F"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->startActivity(Landroid/content/Intent;)V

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
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->getData()V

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

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wQeD37;->getData()V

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
