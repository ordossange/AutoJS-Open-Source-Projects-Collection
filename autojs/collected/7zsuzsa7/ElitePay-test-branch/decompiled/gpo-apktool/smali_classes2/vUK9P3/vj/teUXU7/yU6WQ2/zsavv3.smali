.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final recyclerviewLoans:Landroidx/recyclerview/widget/RecyclerView;

.field public final recyclerviewRetailer:Landroidx/recyclerview/widget/RecyclerView;

.field public final swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

.field public final tvAllLoans:Landroid/widget/TextView;

.field public final tvAllRetailers:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroidx/recyclerview/widget/RecyclerView;Landroidx/recyclerview/widget/RecyclerView;Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->recyclerviewLoans:Landroidx/recyclerview/widget/RecyclerView;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->recyclerviewRetailer:Landroidx/recyclerview/widget/RecyclerView;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->swipeRefreshLayout:Landroidx/swiperefreshlayout/widget/SwipeRefreshLayout;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->tvAllLoans:Landroid/widget/TextView;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->tvAllRetailers:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00f7

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00f7

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    const/4 v1, 0x0

    const v2, 0x7f0c00f7

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/zsavv3;

    return-object p0
.end method
