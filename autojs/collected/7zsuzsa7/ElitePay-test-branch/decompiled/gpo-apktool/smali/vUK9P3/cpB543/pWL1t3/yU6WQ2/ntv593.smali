.class public abstract LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final back:Landroid/widget/ImageView;

.field protected mRight:Ljava/lang/CharSequence;
    .annotation runtime Landroidx/databinding/Bindable;
    .end annotation
.end field

.field protected mTitle:Ljava/lang/CharSequence;
    .annotation runtime Landroidx/databinding/Bindable;
    .end annotation
.end field

.field protected mTitleBarListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;
    .annotation runtime Landroidx/databinding/Bindable;
    .end annotation
.end field

.field public final rlBar:Landroid/widget/RelativeLayout;

.field public final titleFlContent:Landroid/widget/FrameLayout;

.field public final tvRight:Landroid/widget/TextView;

.field public final tvTitle:Landroid/widget/TextView;

.field public final viewTitlebar:Landroid/view/View;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/ImageView;Landroid/widget/RelativeLayout;Landroid/widget/FrameLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->back:Landroid/widget/ImageView;

    iput-object p5, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->rlBar:Landroid/widget/RelativeLayout;

    iput-object p6, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->titleFlContent:Landroid/widget/FrameLayout;

    iput-object p7, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvRight:Landroid/widget/TextView;

    iput-object p8, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->tvTitle:Landroid/widget/TextView;

    iput-object p9, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->viewTitlebar:Landroid/view/View;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/cpB543/pWL1t3/R$layout;->titlebar_databinding:I

    invoke-static {p1, p0, v0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/cpB543/pWL1t3/R$layout;->titlebar_databinding:I

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;
    .locals 3
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, LvUK9P3/cpB543/pWL1t3/R$layout;->titlebar_databinding:I

    const/4 v1, 0x0

    const/4 v2, 0x0

    invoke-static {p0, v0, v1, v2, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;

    return-object p0
.end method


# virtual methods
.method public getRight()Ljava/lang/CharSequence;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->mRight:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public getTitle()Ljava/lang/CharSequence;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->mTitle:Ljava/lang/CharSequence;

    return-object v0
.end method

.method public getTitleBarListener()LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/yU6WQ2/ntv593;->mTitleBarListener:LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;

    return-object v0
.end method

.method public abstract setRight(Ljava/lang/CharSequence;)V
.end method

.method public abstract setTitle(Ljava/lang/CharSequence;)V
.end method

.method public abstract setTitleBarListener(LvUK9P3/cpB543/pWL1t3/daLbx7/bRR192$uC1e43;)V
.end method
