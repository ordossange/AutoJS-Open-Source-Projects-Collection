.class public LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3$si4ge4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6$gKH276;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3$si4ge4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6$gKH276;"
    }
.end annotation


# instance fields
.field private amount:Ljava/lang/String;

.field private creditsChannelModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;

.field private dsp:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

.field private ecpayMerchant:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

.field private onlineBanking:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

.field private otherMerchants:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

.field private reqGenerateBarcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;

.field private selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    return-void
.end method

.method private fXtno2(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->dsp:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->jyhPc5(LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;Landroid/widget/ImageView;)V

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->otherMerchants:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->jyhPc5(LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;Landroid/widget/ImageView;)V

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->ecpayMerchant:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    if-eqz p1, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->jyhPc5(LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;Landroid/widget/ImageView;)V

    :cond_3
    return-void
.end method

.method private g4Mcu0()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->dsp:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->otherMerchants:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->ecpayMerchant:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->onlineBanking:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOnlineBanking:Landroid/widget/ImageView;

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llForm:Landroid/widget/LinearLayout;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method

.method private gotoNext(Ljava/lang/Class;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, p0, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p1, "DDeq6"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1, p2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private gpC713(Landroid/widget/ImageView;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/graphics/ColorMatrix;

    invoke-direct {v0}, Landroid/graphics/ColorMatrix;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/graphics/ColorMatrix;->setSaturation(F)V

    new-instance v1, Landroid/graphics/ColorMatrixColorFilter;

    invoke-direct {v1, v0}, Landroid/graphics/ColorMatrixColorFilter;-><init>(Landroid/graphics/ColorMatrix;)V

    invoke-virtual {p1, v1}, Landroid/widget/ImageView;->setColorFilter(Landroid/graphics/ColorFilter;)V

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/ImageView;->setClickable(Z)V

    return-void
.end method

.method private h6tmo9(LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getChannelName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    invoke-virtual {v0}, Ljava/lang/String;->hashCode()I

    move-result v1

    const/4 v2, 0x0

    const/4 v3, -0x1

    sparse-switch v1, :sswitch_data_0

    goto :goto_1

    :sswitch_0
    const-string v1, "DDeqT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    goto :goto_1

    :cond_1
    const/4 v3, 0x3

    goto :goto_1

    :sswitch_1
    const-string v1, "DDeqY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    goto :goto_1

    :cond_2
    const/4 v3, 0x2

    goto :goto_1

    :sswitch_2
    const-string v1, "DDeqE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_3

    goto :goto_1

    :cond_3
    const/4 v3, 0x1

    goto :goto_1

    :sswitch_3
    const-string v1, "DDeqA"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_4

    goto :goto_1

    :cond_4
    move v3, v2

    :goto_1
    packed-switch v3, :pswitch_data_0

    goto/16 :goto_2

    :pswitch_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->otherMerchants:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getLogo()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getEnabled()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->gpC713(Landroid/widget/ImageView;)V

    goto/16 :goto_2

    :pswitch_1
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->dsp:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getEnabled()Ljava/lang/Boolean;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Boolean;->booleanValue()Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->gpC713(Landroid/widget/ImageView;)V

    :cond_5
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getLogo()Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    invoke-static {v0, p1, v1}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    goto :goto_2

    :pswitch_2
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->ecpayMerchant:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getLogo()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getEnabled()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->gpC713(Landroid/widget/ImageView;)V

    goto :goto_2

    :pswitch_3
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->onlineBanking:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOnlineBanking:Landroid/widget/ImageView;

    invoke-virtual {v0, v2}, Landroid/widget/ImageView;->setVisibility(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getLogo()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOnlineBanking:Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getEnabled()Ljava/lang/Boolean;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Boolean;->booleanValue()Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOnlineBanking:Landroid/widget/ImageView;

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->gpC713(Landroid/widget/ImageView;)V

    :cond_6
    :goto_2
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        -0x6b0218c7 -> :sswitch_3
        -0x3507ee7c -> :sswitch_2
        -0x2d8e145a -> :sswitch_1
        0x17e71497 -> :sswitch_0
    .end sparse-switch

    :pswitch_data_0
    .packed-switch 0x0
        :pswitch_3
        :pswitch_2
        :pswitch_1
        :pswitch_0
    .end packed-switch
.end method

.method private ij6Gy9()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->reqGenerateBarcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;->setGenerateBarcodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3$si4ge4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->creditsChannelModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;->setCreditsChannelListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6$gKH276;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOtherMerchant:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivDspAgent:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivEcpay:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->ivOnlineBanking:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rbOneCustom:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rb1000:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->rb2000:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    return-void
.end method

.method private jyhPc5(LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;Landroid/widget/ImageView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    if-ne v0, p1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getLogoActive()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1, p2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;->getLogo()Ljava/lang/String;

    move-result-object p1

    invoke-static {v0, p1, p2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    :goto_1
    return-void
.end method

.method private loadData()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->g4Mcu0()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->creditsChannelModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;->getCreditsChannel()V

    return-void
.end method

.method private n0JjF6(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setFocusable(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setFocusableInTouchMode(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public generateBarcodeSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/zrlhk0;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/hF59I9;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeq5"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zrlhk0;->getBarcodeID()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getName()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDeq9"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDeqr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getPhoto()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDeqX"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDeqH"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "DDeqK"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public getCreditsChannelSuccess(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->g4Mcu0()V

    invoke-interface {p1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object p1

    :goto_1
    invoke-interface {p1}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-interface {p1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->h6tmo9(LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;)V

    goto :goto_1

    :cond_1
    return-void
.end method

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0096

    return v0
.end method

.method public onClick(Landroid/view/View;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const-string v0, "DDeqJ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x8

    const/4 v2, 0x0

    sparse-switch p1, :sswitch_data_0

    goto/16 :goto_2

    :sswitch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->finish()V

    goto/16 :goto_2

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    const-wide/high16 v2, 0x3ff0000000000000L    # 1.0

    cmpg-double p1, v0, v2

    if-gez p1, :cond_2

    const p1, 0x7f1102f8

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDeq4"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    const-class p1, LvUK9P3/vj/teUXU7/ui/xL32i4/g6NUp3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->gotoNext(Ljava/lang/Class;Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->reqGenerateBarcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->amount:Ljava/lang/String;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeqw"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;->generateBarcode(Ljava/lang/String;Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_4
    const p1, 0x7f1102da

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->sF5qg6(Ljava/lang/String;Z)V

    goto/16 :goto_2

    :sswitch_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->showSoftInput(Landroid/widget/EditText;Landroid/content/Context;)V

    goto/16 :goto_2

    :sswitch_2
    const-string p1, "DDeq1"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->n0JjF6(Ljava/lang/String;)V

    goto/16 :goto_2

    :sswitch_3
    const-string p1, "DDeqR"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->n0JjF6(Ljava/lang/String;)V

    goto/16 :goto_2

    :sswitch_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->otherMerchants:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    const-string p1, "DDeqW"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->fXtno2(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llEcpayInfo:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llForm:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->tvTip:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->tvTip:Landroid/widget/TextView;

    const-string v0, "DDeqU"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    goto/16 :goto_2

    :sswitch_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->onlineBanking:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/pf7u07;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :sswitch_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->ecpayMerchant:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    invoke-direct {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->fXtno2(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llEcpayInfo:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->tvTip:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->tvTip:Landroid/widget/TextView;

    const-string v0, "DDeqf"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llForm:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_2

    :sswitch_7
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->dsp:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->selectedChannel:LvUK9P3/vj/teUXU7/uGmoy8/lulEb0;

    const p1, 0x7f110170

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->fXtno2(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llEcpayInfo:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v1}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->tvTip:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->llForm:Landroid/widget/LinearLayout;

    invoke-virtual {p1, v2}, Landroid/widget/LinearLayout;->setVisibility(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/fR5Ul1;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setVisibility(I)V

    goto :goto_2

    :goto_1
    :sswitch_8
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->finish()V

    :goto_2
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f09007e -> :sswitch_8
        0x7f0901f1 -> :sswitch_7
        0x7f0901f5 -> :sswitch_6
        0x7f090229 -> :sswitch_5
        0x7f09022a -> :sswitch_4
        0x7f0903e7 -> :sswitch_3
        0x7f0903eb -> :sswitch_2
        0x7f0903fe -> :sswitch_1
        0x7f0904aa -> :sswitch_0
    .end sparse-switch
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->reqGenerateBarcodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/k3I0Y3;

    new-instance p1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;

    invoke-direct {p1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->creditsChannelModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/u6Sbz6;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/lPb9o4;->ij6Gy9()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
