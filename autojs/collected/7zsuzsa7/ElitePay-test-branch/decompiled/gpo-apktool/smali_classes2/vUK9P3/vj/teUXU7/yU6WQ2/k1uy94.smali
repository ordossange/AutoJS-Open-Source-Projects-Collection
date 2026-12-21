.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final close:Landroid/widget/ImageView;

.field public final content:Landroid/widget/TextView;

.field public final date:Landroid/widget/TextView;

.field public final item:Landroid/widget/RelativeLayout;

.field public final ivHeaderRetail:Landroid/widget/ImageView;

.field public final name:Landroid/widget/TextView;

.field public final storeName:Landroid/widget/TextView;

.field public final tvActiveCredit:Landroid/widget/TextView;

.field public final tvBudget:Landroid/widget/TextView;

.field public final tvDelete:Landroid/widget/TextView;

.field public final tvLimit:Landroid/widget/TextView;

.field public final tvLoans:Landroid/widget/TextView;

.field public final tvSendReload:Landroid/widget/TextView;

.field public final tvTitle:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/RelativeLayout;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object v0, p0

    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    move-object v1, p4

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->close:Landroid/widget/ImageView;

    move-object v1, p5

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->content:Landroid/widget/TextView;

    move-object v1, p6

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->date:Landroid/widget/TextView;

    move-object v1, p7

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->item:Landroid/widget/RelativeLayout;

    move-object v1, p8

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->ivHeaderRetail:Landroid/widget/ImageView;

    move-object v1, p9

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->name:Landroid/widget/TextView;

    move-object v1, p10

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->storeName:Landroid/widget/TextView;

    move-object v1, p11

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvActiveCredit:Landroid/widget/TextView;

    move-object v1, p12

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvBudget:Landroid/widget/TextView;

    move-object v1, p13

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvDelete:Landroid/widget/TextView;

    move-object/from16 v1, p14

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvLimit:Landroid/widget/TextView;

    move-object/from16 v1, p15

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvLoans:Landroid/widget/TextView;

    move-object/from16 v1, p16

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvSendReload:Landroid/widget/TextView;

    move-object/from16 v1, p17

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->tvTitle:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c003e

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c003e

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;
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

    const v2, 0x7f0c003e

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/k1uy94;

    return-object p0
.end method
