.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final llOk:Landroid/widget/LinearLayout;

.field public final llOk2:Landroid/widget/LinearLayout;

.field public final llOk3:Landroid/widget/LinearLayout;

.field public final rlGopayGuide1:Landroid/widget/RelativeLayout;

.field public final rlGopayGuide2:Landroid/widget/RelativeLayout;

.field public final rlGopayGuide3:Landroid/widget/RelativeLayout;

.field public final skip:Landroid/widget/TextView;

.field public final skip2:Landroid/widget/TextView;

.field public final skip3:Landroid/widget/TextView;

.field public final tvTitleGuide:Landroid/widget/TextView;

.field public final tvTitleGuide2:Landroid/widget/TextView;

.field public final tvTitleGuide3:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 0

    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->llOk:Landroid/widget/LinearLayout;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->llOk2:Landroid/widget/LinearLayout;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->llOk3:Landroid/widget/LinearLayout;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->rlGopayGuide1:Landroid/widget/RelativeLayout;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->rlGopayGuide2:Landroid/widget/RelativeLayout;

    iput-object p9, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->rlGopayGuide3:Landroid/widget/RelativeLayout;

    iput-object p10, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->skip:Landroid/widget/TextView;

    iput-object p11, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->skip2:Landroid/widget/TextView;

    iput-object p12, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->skip3:Landroid/widget/TextView;

    iput-object p13, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->tvTitleGuide:Landroid/widget/TextView;

    iput-object p14, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->tvTitleGuide2:Landroid/widget/TextView;

    iput-object p15, p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->tvTitleGuide3:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00e6

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00e6

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;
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

    const v2, 0x7f0c00e6

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/w6BPS7;

    return-object p0
.end method
