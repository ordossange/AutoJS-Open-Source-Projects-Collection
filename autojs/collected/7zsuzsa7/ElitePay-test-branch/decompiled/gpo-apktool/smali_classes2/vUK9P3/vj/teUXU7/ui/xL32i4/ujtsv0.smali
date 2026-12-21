.class public LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4$vTBrI3;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;",
        ">;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4$vTBrI3;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

.field private alternateMobile:Ljava/lang/String;

.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;",
            ">;"
        }
    .end annotation
.end field

.field private mHandler:Landroid/os/Handler;

.field private mRunnable:Ljava/lang/Runnable;

.field private merchantName:Ljava/lang/String;

.field private page:I

.field private productsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    const-string v0, "DDe75"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->merchantName:Ljava/lang/String;

    const/4 v0, 0x1

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->page:I

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mHandler:Landroid/os/Handler;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->watcher:Landroid/text/TextWatcher;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mRunnable:Ljava/lang/Runnable;

    return-void
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->page:I

    return p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->loadData()V

    return-void
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)Ljava/lang/Runnable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mRunnable:Ljava/lang/Runnable;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)Landroid/os/Handler;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mHandler:Landroid/os/Handler;

    return-object p0
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe79"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe7r"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->alternateMobile:Ljava/lang/String;

    return-void
.end method

.method private lFI733()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setEnableLoadMore(Z)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    const v1, 0x7f0c0116

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->setEmptyView(Landroid/view/View;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->etSearch:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->watcher:Landroid/text/TextWatcher;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->productsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;->setProDuctsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4$vTBrI3;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->etSearch:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->merchantName:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->productsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;

    const/4 v2, 0x4

    iget v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->page:I

    invoke-virtual {v1, v2, v0, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;->proDucts(ILjava/lang/String;I)V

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
    const v0, 0x7f0c009f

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->productsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oqMjk4;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->lFI733()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->lNRRb5()V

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    invoke-interface {p1, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DDe7X"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/d9YIR0;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/noyBD7;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    :goto_1
    const-string p2, "DDe7H"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDe7K"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p2, "DDe7J"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->alternateMobile:Ljava/lang/String;

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->startActivity(Landroid/content/Intent;)V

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
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->page:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->loadData()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->loadData()V

    return-void
.end method

.method protected onRestart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onRestart()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->loadData()V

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

.method public proDuctsFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    const/4 v1, 0x1

    invoke-static {v1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public proDuctsSuccrss(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hlcMc8;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/ujtsv0;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->setNewData(Ljava/util/List;)V

    return-void
.end method
