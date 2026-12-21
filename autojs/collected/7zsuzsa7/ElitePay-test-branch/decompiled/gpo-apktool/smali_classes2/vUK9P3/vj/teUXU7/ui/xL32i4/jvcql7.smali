.class public LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;",
        ">;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;",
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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->list:Ljava/util/List;

    return-void
.end method

.method private delete()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method private h2B7b1()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;->setOnItemChildClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$uIWmX7;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;->tvDelete:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;->close:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    const v0, 0x7f0c0085

    return v0
.end method

.method synthetic lambda$initLisenter$0$com-vj-gcashperaoutlet-ui-activity-OfferBillActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->delete()V

    return-void
.end method

.method synthetic lambda$initLisenter$1$com-vj-gcashperaoutlet-ui-activity-OfferBillActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->finish()V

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

    const/4 p1, 0x0

    :goto_1
    const/4 v0, 0x3

    if-ge p1, v0, :cond_1

    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;-><init>()V

    const-string v1, "DDeW9"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->setName(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->list:Ljava/util/List;

    invoke-interface {v1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_1
    new-instance p1, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    const v0, 0x7f0c0116

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->list:Ljava/util/List;

    invoke-direct {p1, v0, v1}, LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;-><init>(ILjava/util/List;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v0, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v0, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/mgWfW0;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/qHrQT4;

    invoke-virtual {p1, v0}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/jvcql7;->h2B7b1()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onItemChildClick(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;Landroid/view/View;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1, p3}, LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1;->notifyItemChanged(I)V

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
