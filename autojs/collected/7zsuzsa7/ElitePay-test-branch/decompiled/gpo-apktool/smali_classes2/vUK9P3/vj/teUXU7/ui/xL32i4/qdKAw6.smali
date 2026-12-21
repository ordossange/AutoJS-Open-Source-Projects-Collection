.class public LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;"
    }
.end annotation


# instance fields
.field private adapter:LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;

.field private home:Landroid/widget/LinearLayout;

.field private iv_more:Landroid/widget/ImageView;

.field private kita:Landroid/widget/LinearLayout;

.field private list:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "Ljava/lang/String;",
            ">;"
        }
    .end annotation
.end field

.field private more:Landroid/widget/LinearLayout;

.field private suki:Landroid/widget/LinearLayout;

.field private tv_more:Landroid/widget/TextView;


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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->list:Ljava/util/List;

    return-void
.end method

.method private brFbA6()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/jb6uj2/b9xit6;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/jb6uj2/b9xit6;-><init>()V

    invoke-virtual {v0, v1}, Lorg/greenrobot/eventbus/EventBus;->post(Ljava/lang/Object;)V

    return-void
.end method

.method private dzBDh8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f090225

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->iv_more:Landroid/widget/ImageView;

    const v0, 0x7f0905f4

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->tv_more:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->iv_more:Landroid/widget/ImageView;

    const v1, 0x7f0701b3

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->tv_more:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050073

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    const v0, 0x7f090193

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->home:Landroid/widget/LinearLayout;

    const v0, 0x7f0904ec

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->suki:Landroid/widget/LinearLayout;

    const v0, 0x7f090268

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->kita:Landroid/widget/LinearLayout;

    const v0, 0x7f090352

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/LinearLayout;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->more:Landroid/widget/LinearLayout;

    return-void
.end method

.method private gNJYS4(Lcom/google/android/material/tabs/TabLayout;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;

    invoke-direct {v0, p1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;-><init>(Lcom/google/android/material/tabs/TabLayout;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->TAG:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/qagvD5;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->more:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->home:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->suki:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->kita:Landroid/widget/LinearLayout;

    invoke-virtual {v0, p0}, Landroid/widget/LinearLayout;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;->setOnItemClickListener(LvUK9P3/hwQPW4/grZ7D8/nrbxh9/goLTf9/zvvOD1$h6Xwi8;)V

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
    const/4 v0, 0x0

    :goto_1
    const/16 v1, 0x8

    if-ge v0, v1, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->list:Ljava/util/List;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v2

    const-string v3, "DDeYi"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;

    const v1, 0x7f0c0112

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->list:Ljava/util/List;

    invoke-direct {v0, v1, v2}, LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;-><init>(ILjava/util/List;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/LinearLayoutManager;

    invoke-direct {v1, p0}, Landroidx/recyclerview/widget/LinearLayoutManager;-><init>(Landroid/content/Context;)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setLayoutManager(Landroidx/recyclerview/widget/RecyclerView$LayoutManager;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    new-instance v1, Landroidx/recyclerview/widget/DividerItemDecoration;

    const/4 v2, 0x1

    invoke-direct {v1, p0, v2}, Landroidx/recyclerview/widget/DividerItemDecoration;-><init>(Landroid/content/Context;I)V

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->addItemDecoration(Landroidx/recyclerview/widget/RecyclerView$ItemDecoration;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/hR5Lr7;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->adapter:LvUK9P3/vj/teUXU7/nrbxh9/m0VZv1;

    invoke-virtual {v0, v1}, Landroidx/recyclerview/widget/RecyclerView;->setAdapter(Landroidx/recyclerview/widget/RecyclerView$Adapter;)V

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
    const v0, 0x7f0c0071

    return v0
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

    sparse-switch p1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->brFbA6()V

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->select()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->finish()V

    goto :goto_1

    :sswitch_1
    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->gNJYS4(Lcom/google/android/material/tabs/TabLayout;)V

    goto :goto_1

    :sswitch_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->brFbA6()V

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    const/4 v0, 0x2

    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->select()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->finish()V

    goto :goto_1

    :sswitch_3
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->brFbA6()V

    sget-object p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->homeActivity:LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;->tabLayout:Lcom/google/android/material/tabs/TabLayout;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Lcom/google/android/material/tabs/TabLayout;->getTabAt(I)Lcom/google/android/material/tabs/TabLayout$Tab;

    move-result-object p1

    invoke-virtual {p1}, Lcom/google/android/material/tabs/TabLayout$Tab;->select()V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->finish()V

    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f090193 -> :sswitch_3
        0x7f090268 -> :sswitch_2
        0x7f090352 -> :sswitch_1
        0x7f0904ec -> :sswitch_0
    .end sparse-switch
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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->rfot80()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->lNRRb5()V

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

    const-class p2, LvUK9P3/vj/teUXU7/ui/xL32i4/t1aCa9;

    invoke-direct {p1, p0, p2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/qdKAw6;->startActivity(Landroid/content/Intent;)V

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
