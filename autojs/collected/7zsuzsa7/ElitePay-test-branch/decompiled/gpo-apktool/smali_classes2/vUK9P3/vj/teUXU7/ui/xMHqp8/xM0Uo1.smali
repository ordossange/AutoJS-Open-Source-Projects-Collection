.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133$yRXRc4;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133$yRXRc4;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

.field private clickPos:I

.field private getCustomsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;

.field private i:I

.field private isCreated:Z

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0$gTaAp0;",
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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->i:I

    const/4 v1, 0x1

    iput v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->search:Z

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->isCreated:Z

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mHandler:Landroid/os/Handler;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$3;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->watcher:Landroid/text/TextWatcher;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$4;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mRunnable:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->search:Z

    return p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->getCustomsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)Ljava/lang/Runnable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mHandler:Landroid/os/Handler;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->etSearch:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1$2;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setOnKeyListener(Landroid/view/View$OnKeyListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->addSuki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->addFirstSuki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->getCustomsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;->setGetSukiListListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133$yRXRc4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->etSearch:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->getCustomsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    const/16 v2, 0xf

    invoke-virtual {v0, p1, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;->getCustoms(Ljava/lang/String;II)V

    return-void
.end method

.method private mmMpn7()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->i:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->i:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/16 v2, 0x8

    const/4 v3, 0x0

    if-nez v0, :cond_2

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->i:I

    if-ne v1, v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->noSuki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->sukis:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->sukis:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->noSuki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->sukis:Landroid/widget/LinearLayout;

    invoke-virtual {v0, v3}, Landroid/widget/LinearLayout;->setVisibility(I)V

    :goto_1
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->getCustomsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/eS3133;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mContext:Landroid/content/Context;

    const v3, 0x7f0c0118

    invoke-direct {v0, v3, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;-><init>(ILjava/util/List;Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->sukiList:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->sukiList:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    return-void
.end method

.method private wHgPI5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v1

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/gX76s5;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    iget v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->clickPos:I

    invoke-interface {v2, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v2

    check-cast v2, LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0$gTaAp0;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0$gTaAp0;->getCustomerId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDmnR"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDmnW"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->startActivity(Landroid/content/Intent;)V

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
    const v0, 0x7f0c0100

    return v0
.end method

.method public getSukiListFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public getSukiListSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->search:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0;->getRecentCustomer()Ljava/util/List;

    move-result-object p1

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0;->getRecentCustomer()Ljava/util/List;

    move-result-object v1

    invoke-interface {v0, v1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lZPHH0;->getRecentCustomer()Ljava/util/List;

    move-result-object p1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_3

    const-string p1, "DDmnU"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->sF5qg6(Ljava/lang/String;)V

    :cond_3
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;->setNewData(Ljava/util/List;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mmMpn7()V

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

    const v0, 0x7f09005f

    if-eq p1, v0, :cond_1

    const v0, 0x7f090061

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDmnf"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDmnG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->startActivity(Landroid/content/Intent;)V

    :goto_1
    return-void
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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->isCreated:Z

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

    const/16 v0, 0x2713

    if-eq p1, v0, :cond_1

    const/16 v0, 0x2716

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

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
    iput p3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->clickPos:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->wHgPI5()V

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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->search:Z

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->loadData(Ljava/lang/String;)V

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

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->search:Z

    const/4 p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->page:I

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->etSearch:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->loadData(Ljava/lang/String;)V

    return-void
.end method

.method public onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;->onStart()V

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

.method public onViewCreated(Landroid/view/View;Landroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->lNRRb5()V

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

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->isCreated:Z

    if-nez v0, :cond_1

    return-void

    :cond_1
    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/h4JG02;->etSearch:Landroid/widget/EditText;

    const-string v0, "DDmnZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->clear()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/xM0Uo1;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/nWhSJ7;->setNewData(Ljava/util/List;)V

    :goto_1
    return-void
.end method
