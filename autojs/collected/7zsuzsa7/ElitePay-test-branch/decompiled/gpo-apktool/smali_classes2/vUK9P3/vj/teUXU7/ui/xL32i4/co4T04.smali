.class public LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;"
    }
.end annotation


# instance fields
.field adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

.field clickedBack:Z

.field difference:J

.field doubleBackToExitPressedOnce:Z

.field lm:Landroidx/recyclerview/widget/GridLayoutManager;

.field private micrositeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

.field onGoingSync:Z

.field private page:I

.field partnerList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;",
            ">;"
        }
    .end annotation
.end field

.field startTime:J

.field totalSuccess:I

.field totalSync:I

.field visibleItems:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;",
            ">;"
        }
    .end annotation
.end field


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->page:I

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->doubleBackToExitPressedOnce:Z

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->onGoingSync:Z

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->clickedBack:Z

    return-void
.end method

.method private dzBDh8()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setEnableLoadMore(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mContext:Landroid/content/Context;

    const v2, 0x7f0c011b

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;-><init>(Landroid/content/Context;ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 v2, 0x2

    invoke-direct {v1, p0, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0134

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;->setEmptyView(Landroid/view/View;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getLayoutManager()Landroidx/recyclerview/widget/RecyclerView$LayoutManager;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/GridLayoutManager;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->lm:Landroidx/recyclerview/widget/GridLayoutManager;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addOnScrollListener(Landroidx/recyclerview/widget/RecyclerView$OnScrollListener;)V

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->micrositeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->page:I

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->getPartnerList(I)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->micrositeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->setGetMicrositeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0$vKoii8;)V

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
    const v0, 0x7f0c0086

    return v0
.end method

.method public getPartnerListResponse(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_3

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nRDye4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_2

    const-string p1, "DDe9q"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->sF5qg6(Ljava/lang/String;)V

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/rKPhL0;->setNewData(Ljava/util/List;)V

    :cond_3
    return-void
.end method

.method public logEvent(LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;Ljava/lang/String;J)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->micrositeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    const-string v2, "DDe9V"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object v1, p1

    move-object v3, p2

    move-wide v4, p3

    invoke-virtual/range {v0 .. v5}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;Ljava/lang/String;Ljava/lang/String;J)V

    return-void
.end method

.method public msAnalyticResponse(Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p1, "DDe9v"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/f3hB76;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v0, Lcom/google/gson/Gson;

    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {v0, p3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p3

    const-string v0, "DDe9M"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->startActivity(Landroid/content/Intent;)V

    :cond_1
    const-string p1, "DDe9k"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2, p1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->totalSuccess:I

    const/4 p2, 0x1

    add-int/2addr p1, p2

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->totalSuccess:I

    iget p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->totalSync:I

    if-ne p3, p1, :cond_2

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->startTime:J

    const/4 p1, 0x0

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->totalSuccess:I

    iget-boolean p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->clickedBack:Z

    if-eqz p3, :cond_2

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->clickedBack:Z

    iput-boolean p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->doubleBackToExitPressedOnce:Z

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->onBackPressed()V

    :cond_2
    return-void
.end method

.method public onBackPressed()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->clickedBack:Z

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->doubleBackToExitPressedOnce:Z

    if-eqz v1, :cond_1

    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    return-void

    :cond_1
    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->onGoingSync:Z

    if-nez v1, :cond_3

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->onGoingSync:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    if-eqz v0, :cond_2

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_2

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->syncViewPromotion()V

    goto :goto_1

    :cond_2
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    :cond_3
    :goto_1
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

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->onBackPressed()V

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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->lNRRb5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->dzBDh8()V

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->startTime:J

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onItemClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->syncViewPromotion()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;

    const-string p2, "DDe9g"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->difference:J

    invoke-virtual {p0, p1, p2, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;Ljava/lang/String;J)V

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
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->page:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->micrositeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->getPartnerList(I)V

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

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->page:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->micrositeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vLlsO0;->getPartnerList(I)V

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

.method public syncViewPromotion()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->visibleItems:Ljava/util/List;

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lt v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->visibleItems:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    new-instance v0, Ljava/util/ArrayList;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->partnerList:Ljava/util/List;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->lm:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v3}, Landroidx/recyclerview/widget/GridLayoutManager;->findFirstCompletelyVisibleItemPosition()I

    move-result v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->lm:Landroidx/recyclerview/widget/GridLayoutManager;

    invoke-virtual {v4}, Landroidx/recyclerview/widget/GridLayoutManager;->findLastCompletelyVisibleItemPosition()I

    move-result v4

    add-int/2addr v4, v1

    invoke-interface {v2, v3, v4}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/util/ArrayList;-><init>(Ljava/util/Collection;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->visibleItems:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->totalSync:I

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    iget-wide v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->startTime:J

    sub-long/2addr v0, v2

    iput-wide v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->difference:J

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->visibleItems:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;

    const-string v2, "DDe9d"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    iget-wide v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->difference:J

    invoke-virtual {p0, v1, v2, v3, v4}, LvUK9P3/vj/teUXU7/ui/xL32i4/co4T04;->logEvent(LvUK9P3/vj/teUXU7/uGmoy8/l4ecI2;Ljava/lang/String;J)V

    goto :goto_1

    :cond_2
    return-void
.end method
