.class public LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9$wtigy3;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;",
        ">;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9$wtigy3;"
    }
.end annotation


# instance fields
.field private alternateMobile:Ljava/lang/String;

.field private billCategoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;

.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private getCategoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hSauw5;",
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

    return-void
.end method

.method private initEvent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->billCategoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->getCategoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;->setGetCategoryListenerl(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9$wtigy3;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeIY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeIE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->alternateMobile:Ljava/lang/String;

    return-void
.end method

.method private loadData()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->getCategoryModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hmyGN9;->getCategoryList()V

    return-void
.end method

.method private x3MzR2()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;

    const v1, 0x7f0c010e

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->list:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->billCategoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/GridLayoutManager;

    const/4 v2, 0x4

    invoke-direct {v1, p0, v2}, Landroidx/recyclerview/widget/GridLayoutManager;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ll4b15;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->billCategoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    return-void
.end method


# virtual methods
.method public cetCategorySuccessful(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/hSauw5;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->list:Ljava/util/List;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->billCategoryAdapter:LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/nrbxh9/lqAEc7;->setNewData(Ljava/util/List;)V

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
    const v0, 0x7f0c0046

    return v0
.end method

.method synthetic lambda$initEvent$0$com-vj-gcashperaoutlet-ui-activity-BIllsCategoryActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->finish()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->x3MzR2()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->initEvent()V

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

    const-class p2, LvUK9P3/vj/teUXU7/ui/xL32i4/efnfY2;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p2, "DDeIA"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p1, p2, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->list:Ljava/util/List;

    invoke-interface {p2, p3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p2

    check-cast p2, LvUK9P3/vj/teUXU7/uGmoy8/hSauw5;

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/hSauw5;->getCategoryName()Ljava/lang/String;

    move-result-object p2

    const-string p3, "DDeI6"

    invoke-static/range {p3 .. p3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p3

    invoke-virtual {p1, p3, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p2, "DDeI5"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    iget-object p3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->alternateMobile:Ljava/lang/String;

    invoke-virtual {p1, p2, p3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rnKif2;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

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
