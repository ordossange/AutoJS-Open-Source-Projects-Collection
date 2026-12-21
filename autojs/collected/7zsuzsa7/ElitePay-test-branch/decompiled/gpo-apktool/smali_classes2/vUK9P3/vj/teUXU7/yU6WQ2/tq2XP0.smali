.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final back:Landroid/widget/ImageView;

.field public final btnNext:Landroid/widget/TextView;

.field public final etBrandPartner:Landroid/widget/EditText;

.field public final etCreditValue:Landroid/widget/EditText;

.field public final etItemDescription:Landroid/widget/EditText;

.field public final etVoucherCode:Landroid/widget/EditText;

.field public final llTitleBar:Landroid/widget/LinearLayout;

.field public final root:Landroid/widget/RelativeLayout;

.field public final title:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/EditText;Landroid/widget/LinearLayout;Landroid/widget/RelativeLayout;Landroid/widget/TextView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;-><init>(Ljava/lang/Object;Landroid/view/View;I)V

    iput-object p4, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->back:Landroid/widget/ImageView;

    iput-object p5, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->btnNext:Landroid/widget/TextView;

    iput-object p6, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->etBrandPartner:Landroid/widget/EditText;

    iput-object p7, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->etCreditValue:Landroid/widget/EditText;

    iput-object p8, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->etItemDescription:Landroid/widget/EditText;

    iput-object p9, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->etVoucherCode:Landroid/widget/EditText;

    iput-object p10, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->llTitleBar:Landroid/widget/LinearLayout;

    iput-object p11, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->root:Landroid/widget/RelativeLayout;

    iput-object p12, p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->title:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00bf

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00bf

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;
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

    const v2, 0x7f0c00bf

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/tq2XP0;

    return-object p0
.end method
