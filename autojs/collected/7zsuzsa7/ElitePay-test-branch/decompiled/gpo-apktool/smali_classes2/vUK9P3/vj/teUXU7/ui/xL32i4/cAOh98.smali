.class public LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5$vtQVF9;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;
.implements LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5$vtQVF9;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;",
        "LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;"
    }
.end annotation


# instance fields
.field private applyHistoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

.field private applyHistoryListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;

.field private flag:Ljava/lang/String;

.field private flagBtn:Z

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;",
            ">;"
        }
    .end annotation
.end field

.field private page:I

.field private size:I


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

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    const/16 v0, 0xf

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->size:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    return-void
.end method

.method private apply()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDem3"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flag:Ljava/lang/String;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    if-eqz v0, :cond_1

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->lineLeft:Landroid/view/View;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0500d4

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->tvRegister:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->lineRight:Landroid/view/View;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f050025

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->tvApply:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    const/4 v1, 0x1

    iput v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->loadData(Z)V

    :cond_1
    return-void
.end method

.method private dycRq3()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->hJccd9(LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;)V

    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mContext:Landroid/content/Context;

    const v3, 0x7f0c010b

    invoke-direct {v0, v3, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;-><init>(ILjava/util/List;Landroid/content/Context;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mContext:Landroid/content/Context;

    invoke-direct {v1, v2}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mContext:Landroid/content/Context;

    invoke-static {v1}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v1

    const v2, 0x7f0c0132

    const/4 v3, 0x0

    invoke-virtual {v1, v2, v3}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;->setEmptyView(Landroid/view/View;)V

    return-void
.end method

.method private initModel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->llRegister:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->llApply:Landroid/widget/LinearLayout;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;)V

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;->setApplyHistoryListListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5$vtQVF9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnRefreshListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/zmHPS5;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0, p0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->setOnLoadMoreListener(LvUK9P3/kbFx02/y6gpA7/qCR497/tesxu8/xocdz8;)LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    return-void
.end method

.method private loadData(Z)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryListModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;

    iget v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    iget v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->size:I

    const-string v3, "DDemQ"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, p1, v3, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/oEz8y5;->getApplyHistoryList(ZLjava/lang/String;II)V

    return-void
.end method

.method private register()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDemF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flag:Ljava/lang/String;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    if-nez v0, :cond_1

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->lineLeft:Landroid/view/View;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f050025

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->tvRegister:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->lineRight:Landroid/view/View;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    const v3, 0x7f0500d4

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/view/View;->setBackgroundColor(I)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->tvApply:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->getResources()Landroid/content/res/Resources;

    move-result-object v2

    invoke-virtual {v2, v3}, Landroid/content/res/Resources;->getColor(I)I

    move-result v2

    invoke-virtual {v1, v2}, Landroid/widget/TextView;->setTextColor(I)V

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->loadData(Z)V

    :cond_1
    return-void
.end method


# virtual methods
.method public applyHistoryListFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/zKN8L1;->yogr05(ILvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;)V

    return-void
.end method

.method public applyHistoryListListSuccessful(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/kWW2f6;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishRefresh()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oJAOs4;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    invoke-virtual {v0}, LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;->finishLoadMore()LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-nez p1, :cond_2

    const-string p1, "DDemP"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->sF5qg6(Ljava/lang/String;)V

    :cond_2
    :goto_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->applyHistoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/kP7X55;->setNewData(Ljava/util/List;)V

    return-void
.end method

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
    const v0, 0x7f0c002d

    return v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-ApplayAndRegisterHistoryActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->finish()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-ApplayAndRegisterHistoryActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->register()V

    return-void
.end method

.method synthetic lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-ApplayAndRegisterHistoryActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->apply()V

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

    const-string p1, "DDemB"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flag:Ljava/lang/String;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->initModel()V

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->loadData(Z)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->dycRq3()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->lNRRb5()V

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

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/zaNY17;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDemj"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p2, "DDemb"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flag:Ljava/lang/String;

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->startActivity(Landroid/content/Intent;)V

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
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->loadData(Z)V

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

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->page:I

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->flagBtn:Z

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/cAOh98;->loadData(Z)V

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
