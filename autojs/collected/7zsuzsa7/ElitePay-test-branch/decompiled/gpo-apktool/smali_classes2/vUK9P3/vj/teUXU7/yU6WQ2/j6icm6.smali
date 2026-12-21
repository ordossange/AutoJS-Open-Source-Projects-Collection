.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final amount:Landroid/widget/TextView;

.field public final close:Landroid/widget/TextView;

.field public final dueData:Landroid/widget/TextView;

.field public final payMode:Landroid/widget/TextView;

.field public final payState:Landroid/widget/TextView;

.field public final rlCredit:Landroid/widget/RelativeLayout;

.field public final tipLoan:Landroid/widget/TextView;

.field public final tipReason:Landroid/widget/TextView;

.field public final tvAmount:Landroid/widget/TextView;

.field public final tvDueData:Landroid/widget/TextView;

.field public final tvPayMode:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->amount:Landroid/widget/TextView;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->close:Landroid/widget/TextView;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->dueData:Landroid/widget/TextView;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->payMode:Landroid/widget/TextView;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->payState:Landroid/widget/TextView;

    iput-object p9, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->rlCredit:Landroid/widget/RelativeLayout;

    iput-object p10, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->tipLoan:Landroid/widget/TextView;

    iput-object p11, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->tipReason:Landroid/widget/TextView;

    iput-object p12, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->tvAmount:Landroid/widget/TextView;

    iput-object p13, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->tvDueData:Landroid/widget/TextView;

    iput-object p14, p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->tvPayMode:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0084

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0084

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;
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

    const v2, 0x7f0c0084

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/j6icm6;

    return-object p0
.end method
