.class public LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2$ujwTQ8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2$ujwTQ8;"
    }
.end annotation


# instance fields
.field private amount:Ljava/lang/String;

.field private dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

.field private selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;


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

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeJ0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    return-void
.end method

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;->seDragonpayValidateTransaction(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2$ujwTQ8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->rbOneCustom:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->rb1000:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->rb2000:Landroid/widget/RadioButton;

    invoke-virtual {v0, p0}, Landroid/widget/RadioButton;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;)V

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->addTextChangedListener(Landroid/text/TextWatcher;)V

    return-void
.end method

.method private loadData()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->tvTip:Landroid/widget/TextView;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v1}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getConvenienceFee()Ljava/lang/Long;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/NumberFormat;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    sget-object v2, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v2}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getMinPerTrans()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/text/NumberFormat;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v2

    sget-object v3, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v3}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getMaxPerTrans()Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v3, v4}, Ljava/text/NumberFormat;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v4}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v4

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v5}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getMaxPerDay()Ljava/lang/Long;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/text/NumberFormat;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v4

    filled-new-array {v1, v2, v3, v4}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "DDeJL"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0, p1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    const/4 v0, 0x0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setFocusable(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setFocusableInTouchMode(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0060

    return v0
.end method

.method public invalidTransaction()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-DragonpayFormActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->finish()V

    return-void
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

    sparse-switch p1, :sswitch_data_0

    goto/16 :goto_1

    :sswitch_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {p1}, Landroid/widget/TextView;->getText()Ljava/lang/CharSequence;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v0, "DDeJt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->finish()V

    goto/16 :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getMinPerTrans()Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    long-to-double v2, v2

    cmpg-double p1, v0, v2

    if-gez p1, :cond_2

    const-string p1, "DDeJx"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getMaxPerTrans()Ljava/lang/Long;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Long;->longValue()J

    move-result-wide v2

    long-to-double v2, v2

    cmpl-double p1, v0, v2

    if-lez p1, :cond_3

    const-string p1, "DDeJ2"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->sF5qg6(Ljava/lang/String;)V

    return-void

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getBankCode()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;->validateDragonpayCashInTransaction(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    const p1, 0x7f1102da

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->sF5qg6(Ljava/lang/String;Z)V

    goto :goto_1

    :sswitch_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->length()I

    move-result v0

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setSelection(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/iPPc24;->inputAmount:Landroid/widget/EditText;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->mContext:Landroid/content/Context;

    invoke-static {p1, v0}, LvUK9P3/vj/teUXU7/zQOAa7/zf69Q3;->showSoftInput(Landroid/widget/EditText;Landroid/content/Context;)V

    goto :goto_1

    :sswitch_2
    const-string p1, "DDeJT"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->n0JjF6(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_3
    const-string p1, "DDeJY"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->n0JjF6(Ljava/lang/String;)V

    goto :goto_1

    :sswitch_4
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->finish()V

    :goto_1
    return-void

    :sswitch_data_0
    .sparse-switch
        0x7f09007e -> :sswitch_4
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->lNRRb5()V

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

.method public validTransaction()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeJE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->amount:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeJA"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/xAix37;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
