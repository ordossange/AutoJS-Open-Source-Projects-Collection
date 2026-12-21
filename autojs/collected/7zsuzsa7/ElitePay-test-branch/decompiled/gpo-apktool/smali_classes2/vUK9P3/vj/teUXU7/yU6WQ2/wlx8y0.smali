.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final doItLater:Landroid/widget/TextView;

.field public final ivCashIn:Landroid/widget/ImageView;

.field public final ivGoPay:Landroid/widget/ImageView;

.field public final ivPayBills:Landroid/widget/ImageView;

.field public final ivRemit:Landroid/widget/ImageView;

.field public final rlCashIn:Landroid/widget/RelativeLayout;

.field public final rlGoPay:Landroid/widget/RelativeLayout;

.field public final rlPayBill:Landroid/widget/RelativeLayout;

.field public final rlRemit:Landroid/widget/RelativeLayout;

.field public final tvDoThisNow:Landroid/widget/TextView;

.field public final tvFullFeatures:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->doItLater:Landroid/widget/TextView;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->ivCashIn:Landroid/widget/ImageView;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->ivGoPay:Landroid/widget/ImageView;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->ivPayBills:Landroid/widget/ImageView;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->ivRemit:Landroid/widget/ImageView;

    iput-object p9, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->rlCashIn:Landroid/widget/RelativeLayout;

    iput-object p10, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->rlGoPay:Landroid/widget/RelativeLayout;

    iput-object p11, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->rlPayBill:Landroid/widget/RelativeLayout;

    iput-object p12, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->rlRemit:Landroid/widget/RelativeLayout;

    iput-object p13, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->tvDoThisNow:Landroid/widget/TextView;

    iput-object p14, p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->tvFullFeatures:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c002f

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c002f

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;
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

    const v2, 0x7f0c002f

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/wlx8y0;

    return-object p0
.end method
