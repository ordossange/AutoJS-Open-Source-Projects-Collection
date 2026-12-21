.class public abstract LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
.super Landroidx/databinding/ViewDataBinding;


# instance fields
.field public final amount:Landroid/widget/TextView;

.field public final back:Landroid/widget/ImageView;

.field public final errorTip:Landroid/widget/TextView;

.field public final inputAmount:Landroid/widget/EditText;

.field public final ivDspAgent:Landroid/widget/ImageView;

.field public final ivEcpay:Landroid/widget/ImageView;

.field public final ivOnlineBanking:Landroid/widget/ImageView;

.field public final ivOtherMerchant:Landroid/widget/ImageView;

.field public final llEcpayInfo:Landroid/widget/LinearLayout;

.field public final llForm:Landroid/widget/LinearLayout;

.field public final rb1000:Landroid/widget/RadioButton;

.field public final rb2000:Landroid/widget/RadioButton;

.field public final rbOneCustom:Landroid/widget/RadioButton;

.field public final rgOne:Landroid/widget/RadioGroup;

.field public final sendPhp:Landroid/widget/TextView;

.field public final textView2:Landroid/widget/TextView;

.field public final tvTip:Landroid/widget/TextView;


# direct methods
.method protected constructor <init>(Ljava/lang/Object;Landroid/view/View;ILandroid/widget/TextView;Landroid/widget/ImageView;Landroid/widget/TextView;Landroid/widget/EditText;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/ImageView;Landroid/widget/LinearLayout;Landroid/widget/LinearLayout;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioButton;Landroid/widget/RadioGroup;Landroid/widget/TextView;Landroid/widget/TextView;Landroid/widget/TextView;)V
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

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->amount:Landroid/widget/TextView;

    move-object v1, p5

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->back:Landroid/widget/ImageView;

    move-object v1, p6

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->errorTip:Landroid/widget/TextView;

    move-object v1, p7

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    move-object v1, p8

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    move-object v1, p9

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    move-object v1, p10

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOnlineBanking:Landroid/widget/ImageView;

    move-object v1, p11

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    move-object v1, p12

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llEcpayInfo:Landroid/widget/LinearLayout;

    move-object v1, p13

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llForm:Landroid/widget/LinearLayout;

    move-object/from16 v1, p14

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rb1000:Landroid/widget/RadioButton;

    move-object/from16 v1, p15

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rb2000:Landroid/widget/RadioButton;

    move-object/from16 v1, p16

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rbOneCustom:Landroid/widget/RadioButton;

    move-object/from16 v1, p17

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rgOne:Landroid/widget/RadioGroup;

    move-object/from16 v1, p18

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    move-object/from16 v1, p19

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->textView2:Landroid/widget/TextView;

    move-object/from16 v1, p20

    iput-object v1, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->tvTip:Landroid/widget/TextView;

    return-void
.end method

.method public static bind(Landroid/view/View;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    move-result-object p0

    return-object p0
.end method

.method public static bind(Landroid/view/View;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0096

    invoke-static {p1, p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->bind(Ljava/lang/Object;Landroid/view/View;I)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;Z)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Landroidx/databinding/DataBindingUtil;->getDefaultComponent()Landroidx/databinding/DataBindingComponent;

    move-result-object v0

    invoke-static {p0, p1, p2, v0}, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    move-result-object p0

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Landroid/view/ViewGroup;ZLjava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0096

    invoke-static {p0, v0, p1, p2, p3}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    return-object p0
.end method

.method public static inflate(Landroid/view/LayoutInflater;Ljava/lang/Object;)LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;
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

    const v2, 0x7f0c0096

    invoke-static {p0, v2, v0, v1, p1}, Landroidx/databinding/ViewDataBinding;->inflateInternal(Landroid/view/LayoutInflater;ILandroid/view/ViewGroup;ZLjava/lang/Object;)Landroidx/databinding/ViewDataBinding;

    move-result-object p0

    check-cast p0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    return-object p0
.end method
