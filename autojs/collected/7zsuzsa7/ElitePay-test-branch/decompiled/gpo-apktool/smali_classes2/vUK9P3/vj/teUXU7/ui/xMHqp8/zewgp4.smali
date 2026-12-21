.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0$aAU4U0;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k1qwO4$lEAQt1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0$aAU4U0;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k1qwO4$lEAQt1;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

.field private endTime:Ljava/lang/String;

.field private filterFlag:Z

.field private isCreated:Z

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;",
            ">;"
        }
    .end annotation
.end field

.field private myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

.field private page:I

.field private startTime:Ljava/lang/String;

.field private timeSlot:Ljava/lang/String;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;-><init>()V

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->isCreated:Z

    const/4 v1, 0x1

    iput v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    const-string v0, "DDmnq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    const-string v1, "DDmnV"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startTime:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->endTime:Ljava/lang/String;

    return-void
.end method

.method private eYnkA2()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->loadData()V

    return-void
.end method

.method private getList(Ljava/lang/String;Ljava/lang/String;)V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    iget v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->endTime:Ljava/lang/String;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startTime:Ljava/lang/String;

    const/16 v6, 0xf

    const-string v2, "DDmnv"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    move-object v1, p1

    move-object v7, p2

    invoke-virtual/range {v0 .. v7}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;->getkitaList(Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;ILjava/lang/String;)V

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->llFilter:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->search:Landroid/view/View;

    invoke-virtual {v0, p0}, Landroid/view/View;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->myKitaListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0;->setMyKitaListListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/ftRce0$aAU4U0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    return-void
.end method

.method private loadData()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    invoke-direct {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getList(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method private read()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jb6uj2/o0DZ45;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jb6uj2/o0DZ45;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jb6uj2/o0DZ45;->setFlag(I)V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v1

    invoke-virtual {v1, v0}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method private rfot80()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    const v2, 0x7f0c0129

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;-><init>(Landroid/content/Context;ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;->setEmptyView(Landroid/view/View;)V

    return-void
.end method

.method private selectTab(I)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDmnk"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startTime:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->endTime:Ljava/lang/String;

    const-string v0, "DDmng"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    const/4 v1, 0x1

    const v2, 0x7f050025

    const v3, 0x7f070089

    const v4, 0x7f0500d4

    const v5, 0x7f070087

    if-ne p1, v1, :cond_1

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    invoke-direct {p0, v0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getList(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_1
    const/4 v0, 0x2

    if-ne p1, v0, :cond_2

    const-string v0, "DDmnd"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    invoke-direct {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getList(Ljava/lang/String;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {v0, v3}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {v0, v5}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    invoke-virtual {v1, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_2
    const/4 v0, 0x3

    if-ne p1, v0, :cond_3

    const-string p1, "DDmna"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getList(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v4}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setTextColor(I)V

    :cond_3
    return-void
.end method

.method private vU1t54(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->totalBenta:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getTotalBenta()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->totalKita:Landroid/widget/TextView;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getTotalKita()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    const/4 v1, 0x1

    if-eqz v0, :cond_1

    iput v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;->getOrders()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_3

    const-string p1, "DDmnM"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->sF5qg6(Ljava/lang/String;)V

    :cond_3
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/mZwMl9;->setNewData(Ljava/util/List;)V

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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00f5

    return v0
.end method

.method public myKitaListFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public myKitaListSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->vU1t54(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9;)V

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

    const/4 v0, 0x1

    sparse-switch p1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->selectTab(I)V

    goto :goto_1

    :sswitch_1
    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    const/4 p1, 0x2

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->selectTab(I)V

    goto :goto_1

    :sswitch_2
    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    const/4 p1, 0x3

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->selectTab(I)V

    goto :goto_1

    :sswitch_3
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/t6zb63;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_4
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/sYMFU6;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startActivity(Landroid/content/Intent;)V

    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f0902dc -> :sswitch_4
        0x7f090497 -> :sswitch_3
        0x7f090524 -> :sswitch_2
        0x7f090525 -> :sswitch_1
        0x7f09053d -> :sswitch_0
    .end sparse-switch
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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->isCreated:Z

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result p1

    if-nez p1, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object p1

    invoke-virtual {p1, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onDestroyView()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onDestroyView()V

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

    move-result v0

    const/16 v1, 0x2727

    if-ne v0, v1, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    const-string v0, "DDmnS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->getTransactionType()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->getStartTime()Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startTime:Ljava/lang/String;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/hj9ZH6;->getEndTime()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->endTime:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    invoke-direct {p0, v0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->getList(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result p1

    const/16 v0, 0x272d

    if-ne p1, v0, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->eYnkA2()V

    :cond_2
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

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/iD0Rz0;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDmnu"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->startActivity(Landroid/content/Intent;)V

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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->filterFlag:Z

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->loadData()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->eYnkA2()V

    return-void
.end method

.method public onResume()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onResume()V

    const-string v0, "DDmnc"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->type:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->timeSlot:Ljava/lang/String;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->loadData()V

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "DDmnO"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->hR6MZ8()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    const-string v0, "DDmno"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-static {}, LvUK9P3/vj/teUXU7/zQOAa7/futxF6;->getDay()I

    move-result v0

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->rfot80()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->lNRRb5()V

    return-void
.end method

.method public readMessageSuccrss()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->isCreated:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    if-eqz p1, :cond_2

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/zewgp4;->loadData()V

    :cond_2
    return-void
.end method
