.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final back:Landroid/widget/ImageView;

.field public final etEmailAddress:Landroid/widget/EditText;

.field public final ivBank:Landroid/widget/ImageView;

.field public final ivMandatory:Landroid/widget/ImageView;

.field public final layourBiller:Landroid/widget/LinearLayout;

.field public final line:Landroid/view/View;

.field public final retailerPhoto:Landroid/widget/ImageView;

.field public final sendPhp:Landroid/widget/TextView;

.field public final serviceFee:Landroid/widget/TextView;

.field public final totalAmount:Landroid/widget/TextView;

.field public final tvBankName:Landroid/widget/TextView;

.field public final tvBillAmount:Landroid/widget/TextView;

.field public final tvBillAmountLabel:Landroid/widget/TextView;

.field public final tvPhone:Landroid/widget/TextView;

.field public final tvServiceFee:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/ImageView;Landroid/widget/EditText;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/view/View;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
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

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->back:Landroid/widget/ImageView;

    move-object v1, p5

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->etEmailAddress:Landroid/widget/EditText;

    move-object v1, p6

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->ivBank:Landroid/widget/ImageView;

    move-object v1, p7

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->ivMandatory:Landroid/widget/ImageView;

    move-object v1, p8

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->layourBiller:Landroid/widget/LinearLayout;

    move-object v1, p9

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->line:Landroid/view/View;

    move-object v1, p10

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->retailerPhoto:Landroid/widget/ImageView;

    move-object v1, p11

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->sendPhp:Landroid/widget/TextView;

    move-object v1, p12

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->serviceFee:Landroid/widget/TextView;

    move-object v1, p13

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->totalAmount:Landroid/widget/TextView;

    move-object/from16 v1, p14

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvBankName:Landroid/widget/TextView;

    move-object/from16 v1, p15

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvBillAmount:Landroid/widget/TextView;

    move-object/from16 v1, p16

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvBillAmountLabel:Landroid/widget/TextView;

    move-object/from16 v1, p17

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvPhone:Landroid/widget/TextView;

    move-object/from16 v1, p18

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvServiceFee:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c005e

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c005e

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;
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

    const v2, 0x7f0c005e

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    return-object p0
.end method
