.class public LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6$bilrF9;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6$o4DxM2;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6$bilrF9;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6$o4DxM2;"
    }
.end annotation


# instance fields
.field private activeLoanList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;",
            ">;"
        }
    .end annotation
.end field

.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

.field private from:Ljava/lang/String;

.field private getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

.field private page:I

.field private pos:I

.field private refreshFlag:Z

.field private remindLoanModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;

.field private retailerId:Ljava/lang/String;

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    const-string v0, "DDeYG"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->type:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->retailerId:Ljava/lang/String;

    return-void
.end method

.method private iT5Or9()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->refreshFlag:Z

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/pKsVv8;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/pKsVv8;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->finish()V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;->setOnItemChildClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;->setGetLoanListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6$bilrF9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->llFilter:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->remindLoanModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;->setRemindLoanListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6$o4DxM2;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->type:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->retailerId:Ljava/lang/String;

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;->getLoanList(ILjava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private mmhd20()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    const-string v0, "DDeYZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->from:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x0

    const v2, 0x7f0c0107

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    const/4 v4, 0x1

    invoke-direct {v0, v2, v3, v4}, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;-><init>(ILjava/util/List;Z)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-direct {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;-><init>(ILjava/util/List;Z)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v0}, Landroidx/recyclerview/widget/RecyclerView;->getItemAnimator()Landroidx/recyclerview/widget/RecyclerView$ItemAnimator;

    move-result-object v0

    check-cast v0, Landroidx/recyclerview/widget/DefaultItemAnimator;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/DefaultItemAnimator;->setSupportsChangeAnimations(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;->setEmptyView(Landroid/view/View;)V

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
    const v0, 0x7f0c0024

    return v0
.end method

.method public getLoanFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public getLoanSuccrss(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-nez v0, :cond_2

    const-string p1, "DDeYz"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;->setNewData(Ljava/util/List;)V

    return-void
.end method

.method public onBackPressed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->iT5Or9()V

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
    new-instance p1, LvUK9P3/vj/teUXU7/ui/xMHqp8/r5O6K5;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/r5O6K5;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v0

    const-string v1, "DDeYh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/r5O6K5;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->iT5Or9()V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeYp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->from:Ljava/lang/String;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const-string p1, "DDeYy"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->from:Ljava/lang/String;

    invoke-virtual {p1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->title:Landroid/widget/TextView;

    const-string v0, "DDeYl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jXkxp0;->title:Landroid/widget/TextView;

    const-string v0, "DDeYq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getIntent()Landroid/content/Intent;

    move-result-object p1

    const-string v0, "DDeYV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->retailerId:Ljava/lang/String;

    :goto_1
    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->remindLoanModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mmhd20()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->lNRRb5()V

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

    const/4 v2, 0x1

    if-ne v0, v1, :cond_1

    iput v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/ao26E2;->getType()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->type:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->type:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->retailerId:Ljava/lang/String;

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;->getLoanList(ILjava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result v0

    const/16 v1, 0x2728

    if-ne v0, v1, :cond_2

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->refreshFlag:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->pos:I

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/hsGEs9;->getActiveLoan()LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    move-result-object p1

    invoke-interface {v0, v1, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->pos:I

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/wihVg1;->notifyItemChanged(I)V

    :cond_2
    :goto_1
    return-void
.end method

.method public onItemChildClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->pos:I

    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09032a

    if-ne p1, v0, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/tmT3u2;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDeYv"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, Landroid/view/View;->getId()I

    move-result p1

    const p2, 0x7f090412

    if-ne p1, p2, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->remindLoanModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;

    new-instance p2, Ljava/lang/StringBuilder;

    invoke-direct {p2}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getMoney()D

    move-result-wide v0

    invoke-virtual {p2, v0, v1}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, "DDeYM"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {v2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getRetailerId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->activeLoanList:Ljava/util/List;

    invoke-interface {v1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p3

    check-cast p3, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;

    invoke-virtual {p3}, LvUK9P3/vj/teUXU7/uGmoy8/aRgRk3;->getPastdueDate()Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p2, v0, p3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vrLyy6;->remindLoan(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    :goto_1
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
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->loadData()V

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

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->loadData()V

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

.method public remindLoanSuccrss()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeYk"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method
