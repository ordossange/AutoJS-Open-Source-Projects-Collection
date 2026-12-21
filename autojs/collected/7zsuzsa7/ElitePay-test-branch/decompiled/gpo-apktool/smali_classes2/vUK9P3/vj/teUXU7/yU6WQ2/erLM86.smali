.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

.field public final llFilter:Landroid/widget/LinearLayout;

.field public final recyclerview:Landroidx/recyclerview/widget/RecyclerView;

.field public final refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

.field public final search:Landroid/view/View;

.field public final thisMonth:Landroid/widget/TextView;

.field public final thisWeek:Landroid/widget/TextView;

.field public final today:Landroid/widget/TextView;

.field public final totalBenta:Landroid/widget/TextView;

.field public final totalKita:Landroid/widget/TextView;

.field public final tv1:Landroid/widget/TextView;

.field public final tv2:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;Landroid/widget/LinearLayout;Landroidx/recyclerview/widget/RecyclerView;LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;Landroid/view/View;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->classfooter:LvUK9P3/kbFx02/y6gpA7/qCR497/rOHqY1/meAOB4;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->llFilter:Landroid/widget/LinearLayout;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->recyclerview:Landroidx/recyclerview/widget/RecyclerView;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->refreshLayout:LvUK9P3/kbFx02/y6gpA7/qCR497/kccVi3;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->search:Landroid/view/View;

    iput-object p9, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisMonth:Landroid/widget/TextView;

    iput-object p10, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->thisWeek:Landroid/widget/TextView;

    iput-object p11, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->today:Landroid/widget/TextView;

    iput-object p12, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->totalBenta:Landroid/widget/TextView;

    iput-object p13, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->totalKita:Landroid/widget/TextView;

    iput-object p14, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->tv1:Landroid/widget/TextView;

    iput-object p15, p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->tv2:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00f5

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00f5

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;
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

    const v2, 0x7f0c00f5

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/erLM86;

    return-object p0
.end method
