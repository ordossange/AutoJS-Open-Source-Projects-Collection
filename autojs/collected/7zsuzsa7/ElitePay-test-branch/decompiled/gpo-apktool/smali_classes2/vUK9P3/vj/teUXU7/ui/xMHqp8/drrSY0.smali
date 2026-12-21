.class public LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3$xRT3r2;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4$mStRQ7;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2$oCt9k8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sPTVn4<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3$xRT3r2;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4$mStRQ7;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2$oCt9k8;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;

.field private emptyLayout:Landroid/widget/RelativeLayout;

.field private getDspTransactionsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;

.field private headerView:Landroid/view/View;

.field private ivRequestLimit:Landroid/widget/ImageView;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hPd0Z3$jHrv14;",
            ">;"
        }
    .end annotation
.end field

.field private queryMessageCountInboxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;

.field private reloadRetails:Landroid/widget/RelativeLayout;

.field private rlApply:Landroid/widget/RelativeLayout;

.field private searchDspCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;

.field private tvAmount:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

.field private viewAllTransactions:Landroid/widget/TextView;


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->list:Ljava/util/List;

    return-void
.end method

.method private dNjdI5(LvUK9P3/vj/teUXU7/uGmoy8/vUJqz0;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vUJqz0;->getCount()I

    move-result v0

    if-nez v0, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->newsCount:Landroid/widget/TextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->newsCount:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vUJqz0;->getCount()I

    move-result v0

    const/16 v1, 0x63

    if-le v0, v1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->newsCount:Landroid/widget/TextView;

    const-string v0, "DDmn2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->newsCount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vUJqz0;->getCount()I

    move-result p1

    invoke-virtual {v1, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string v1, "DDmnT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    return-void
.end method

.method private dzBDh8(Landroid/view/View;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->name:Landroid/widget/TextView;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->agentId:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const v2, 0x7f110032

    invoke-virtual {v1, v2}, Landroid/content/Context;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v2}, [Ljava/lang/Object;

    move-result-object v2

    invoke-static {v1, v2}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    invoke-static {v0}, Landroid/view/LayoutInflater;->from(Landroid/content/Context;)Landroid/view/LayoutInflater;

    move-result-object v0

    const v1, 0x7f0c00f0

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/view/LayoutInflater;->inflate(ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->headerView:Landroid/view/View;

    const v1, 0x7f090672

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->viewAllTransactions:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->headerView:Landroid/view/View;

    const v1, 0x7f090571

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->tvAmount:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->headerView:Landroid/view/View;

    const v1, 0x7f090244

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->ivRequestLimit:Landroid/widget/ImageView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->headerView:Landroid/view/View;

    const v1, 0x7f090411

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->reloadRetails:Landroid/widget/RelativeLayout;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->headerView:Landroid/view/View;

    const v1, 0x7f09042a

    invoke-virtual {v0, v1}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/RelativeLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->rlApply:Landroid/widget/RelativeLayout;

    const v0, 0x7f09012a

    invoke-virtual {p1, v0}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object p1

    check-cast p1, Landroid/widget/RelativeLayout;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->emptyLayout:Landroid/widget/RelativeLayout;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->getDspTransactionsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->searchDspCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    check-cast v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-direct {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->queryMessageCountInboxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, p0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setOnRefreshListener(Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout$OnRefreshListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->news:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->viewAllTransactions:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->ivRequestLimit:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->getDspTransactionsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;->setGetDspTransactionListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2$oCt9k8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->searchDspCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;->setSearchCreditListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3$xRT3r2;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->queryMessageCountInboxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;->setInboxMessageCountListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4$mStRQ7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->reloadRetails:Landroid/widget/RelativeLayout;

    invoke-virtual {v0, p0}, Landroid/widget/RelativeLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->searchDspCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;->iKNuM4()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->getDspTransactionsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;

    const/4 v1, 0x1

    const/16 v2, 0xf

    const-string v3, "DDmnx"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v3, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/znhXp2;->getTransactions(Ljava/lang/String;II)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->queryMessageCountInboxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;->queryMessageInboxCount()V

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
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const v2, 0x7f0c011f

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->list:Ljava/util/List;

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;-><init>(Landroid/content/Context;ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->headerView:Landroid/view/View;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;->addHeaderView(Landroid/view/View;)I

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0$1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    invoke-direct {v0, p0, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0$1;-><init>(LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;Landroid/content/Context;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {v1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    return-void
.end method

.method private setEmptyView()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->emptyLayout:Landroid/widget/RelativeLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    return-void
.end method

.method private vjpeq4()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDmnY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, Ljava/lang/Boolean;

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/adCQj5;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/adCQj5;-><init>()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->getActivity()Landroidx/fragment/app/FragmentActivity;

    move-result-object v2

    invoke-virtual {v2}, Landroidx/fragment/app/FragmentActivity;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v2

    const-string v3, "DDmnE"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, LvUK9P3/vj/teUXU7/ui/xMHqp8/adCQj5;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    :cond_1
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
    const v0, 0x7f0c00f1

    return v0
.end method

.method public getTransactionFail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->isRefreshing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->setEmptyView()V

    return-void
.end method

.method public getTransactionSuccrss(Ljava/util/List;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hPd0Z3$jHrv14;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->isRefreshing()Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    :cond_1
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->list:Ljava/util/List;

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result p1

    if-lez p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->list:Ljava/util/List;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/nrbxh9/e2Bte6;->setNewData(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->emptyLayout:Landroid/widget/RelativeLayout;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/RelativeLayout;->setVisibility(I)V

    goto :goto_1

    :cond_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->setEmptyView()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    invoke-virtual {p1, v1}, Landroidx/recyclerview/widget/RecyclerView;->setVisibility(I)V

    :goto_1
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

    sparse-switch p1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->select()V

    goto :goto_1

    :sswitch_1
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/dTPoB8;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_2
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/vBZue3;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_3
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/wEpW42;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_4
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/azKwF8;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->startActivity(Landroid/content/Intent;)V

    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f090244 -> :sswitch_4
        0x7f090379 -> :sswitch_3
        0x7f090411 -> :sswitch_2
        0x7f09042a -> :sswitch_1
        0x7f090672 -> :sswitch_0
    .end sparse-switch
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

    const/16 v0, 0x2723

    if-eq p1, v0, :cond_3

    const/16 v0, 0x2725

    if-eq p1, v0, :cond_2

    const/16 v0, 0x272b

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->searchDspCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/yTnYp3;->iKNuM4()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->name:Landroid/widget/TextView;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->queryMessageCountInboxModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/xYhHs4;->queryMessageInboxCount()V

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

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/sABXN1;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, Ljava/io/Serializable;

    const-string p3, "DDmnA"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->startActivity(Landroid/content/Intent;)V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->loadData()V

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
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->dzBDh8(Landroid/view/View;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->vjpeq4()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->ql56Q8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->lNRRb5()V

    return-void
.end method

.method public queryInboxMessageCountSuccrss(LvUK9P3/vj/teUXU7/uGmoy8/vUJqz0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->dNjdI5(LvUK9P3/vj/teUXU7/uGmoy8/vUJqz0;)V

    return-void
.end method

.method public searchCreditSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->tvAmount:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->getCreditsBalance()D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->tvAmount:LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->getCreditsBalance()D

    move-result-wide v1

    double-to-float p1, v1

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->withNumber(F)LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/mNNOw9;->start()V

    return-void
.end method

.method public searchCreditfail()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xMHqp8/drrSY0;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/jy1U74;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;->setRefreshing(Z)V

    return-void
.end method
