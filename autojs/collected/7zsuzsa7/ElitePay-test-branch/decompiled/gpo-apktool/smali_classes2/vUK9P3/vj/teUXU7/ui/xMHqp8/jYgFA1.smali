.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4$jXyTI8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6$bilrF9;
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4$jXyTI8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6$bilrF9;",
        "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;"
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

.field private allLoansAdapter:LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

.field private getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

.field private getRetailerVisitModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;

.field private isCreated:Z

.field private page:I

.field private visitRetailerList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/mA1qS0;",
            ">;"
        }
    .end annotation
.end field

.field private visitRetailerTodayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->activeLoanList:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->isCreated:Z

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->page:I

    return-void
.end method

.method private gotoNext(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/n5FYu3;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDmn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->startActivity(Landroid/content/Intent;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerTodayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->allLoansAdapter:LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->tvAllLoans:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->tvAllRetailers:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getRetailerVisitModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;->setGetRetailerVisitListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4$jXyTI8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;->setGetLoanListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6$bilrF9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, p0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;)V

    return-void
.end method

.method private loadData()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getRetailerVisitModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;->getVisitList()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->page:I

    const-string v2, "DDmD"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;->getLoanList(ILjava/lang/String;Ljava/lang/String;)V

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
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    const v1, 0x7f0c012c

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerTodayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    new-instance v0, Landroidx/recyclerview/widget/GridLayoutManager;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->recyclerviewRetailer:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->recyclerviewRetailer:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerTodayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerTodayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0192

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;->setEmptyView(Landroid/view/View;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    const v1, 0x7f0c011f

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->activeLoanList:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->allLoansAdapter:LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->recyclerviewLoans:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->recyclerviewLoans:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->allLoansAdapter:LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->allLoansAdapter:LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;->setEmptyView(Landroid/view/View;)V

    return-void
.end method


# virtual methods
.method protected addStatusBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method protected doSomethingBeforeView()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00f7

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->isRefreshing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    :cond_1
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->activeLoanList:Ljava/util/List;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->allLoansAdapter:LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;->setNewData(Ljava/util/List;)V

    return-void
.end method

.method public getRetailerVisitFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void
.end method

.method public getRetailerVisitSuccrss(Ljava/util/List;)V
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->isRefreshing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    :cond_1
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerList:Ljava/util/List;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerTodayAdapter:LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;->setNewData(Ljava/util/List;)V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const-string v0, "DDm7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    packed-switch p1, :pswitch_data_0

    goto :goto_1

    :pswitch_0
    new-instance p1, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDm8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :pswitch_1
    new-instance p1, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/jPRoP0;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDme"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->startActivity(Landroid/content/Intent;)V

    :goto_1
    return-void

    nop

    :pswitch_data_0
    .packed-switch 0x7f09056a
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method public onCreate(Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->isCreated:Z

    return-void
.end method

.method public onDestroy()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onDestroy()V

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

    move-result p1

    const/16 v0, 0x2729

    if-eq p1, v0, :cond_2

    const/16 v0, 0x272a

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getRetailerVisitModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;->getVisitList()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    const/4 v0, 0x1

    const-string v1, "DDmm"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;->getLoanList(ILjava/lang/String;Ljava/lang/String;)V

    :goto_1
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
    instance-of p2, p1, LvUK9P3/vj/teUXU7/nrbxh9/aWTHv1;

    if-eqz p2, :cond_1

    new-instance p2, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/udahO9;

    invoke-direct {p2, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->visitRetailerList:Ljava/util/List;

    invoke-interface {v0, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/io/Serializable;

    const-string v1, "DDmI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->startActivity(Landroid/content/Intent;)V

    :cond_1
    instance-of p1, p1, LvUK9P3/vj/teUXU7/nrbxh9/c6Mva5;

    if-eqz p1, :cond_2

    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/bMRCZ4;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->activeLoanList:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDm0"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->startActivity(Landroid/content/Intent;)V

    :cond_2
    return-void
.end method

.method public onRefresh()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->loadData()V

    return-void
.end method

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    check-cast p2, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p1, p2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getRetailerVisitModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uqKmc4;

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->mContext:Landroid/content/Context;

    check-cast p2, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {p1, p2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->getLoanListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/cUIvI6;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->lNRRb5()V

    return-void
.end method

.method public setUserVisibleHint(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->setUserVisibleHint(Z)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->isCreated:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    if-eqz p1, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/jYgFA1;->loadData()V

    :cond_2
    return-void
.end method
