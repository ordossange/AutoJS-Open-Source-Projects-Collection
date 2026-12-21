.class public LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8$cTlT00;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2$ujwTQ8;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8$cTlT00;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2$ujwTQ8;"
    }
.end annotation


# instance fields
.field amount:Ljava/lang/String;

.field private dragonpayReferenceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;

.field private dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

.field email:Ljava/lang/String;

.field mobileNumber:Ljava/lang/String;

.field selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;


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
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mobileNumber:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getEmail()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->email:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDees"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeen"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->dragonpayReferenceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    return-void
.end method

.method private lNRRb5()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->dragonpayReferenceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;->setDragonpayReference(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8$cTlT00;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;->seDragonpayValidateTransaction(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2$ujwTQ8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->sendPhp:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private loadData()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getPhoto()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->retailerPhoto:Landroid/widget/ImageView;

    const v2, 0x7f070206

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvPhone:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mobileNumber:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->etEmailAddress:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->email:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getLogo()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->ivBank:Landroid/widget/ImageView;

    invoke-static {v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->load(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvBankName:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getBankName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->tvBillAmount:Landroid/widget/TextView;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v1}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v2

    int-to-long v2, v2

    invoke-virtual {v1, v2, v3}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "DDeeD"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->serviceFee:Landroid/widget/TextView;

    sget-object v1, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v1}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getConvenienceFee()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/text/NumberFormat;->format(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    filled-new-array {v1}, [Ljava/lang/Object;

    move-result-object v1

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    int-to-long v0, v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getConvenienceFee()Ljava/lang/Long;

    move-result-object v3

    invoke-virtual {v3}, Ljava/lang/Long;->longValue()J

    move-result-wide v3

    add-long/2addr v0, v3

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v3, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v3, v3, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->totalAmount:Landroid/widget/TextView;

    sget-object v4, Ljava/util/Locale;->US:Ljava/util/Locale;

    invoke-static {v4}, Ljava/text/NumberFormat;->getNumberInstance(Ljava/util/Locale;)Ljava/text/NumberFormat;

    move-result-object v4

    invoke-virtual {v4, v0, v1}, Ljava/text/NumberFormat;->format(J)Ljava/lang/String;

    move-result-object v0

    filled-new-array {v0}, [Ljava/lang/Object;

    move-result-object v0

    invoke-static {v2, v0}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v3, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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

.method public generateDragonpayReferenceSuccess(LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6;->getDragonpayResponse()LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6$auuyH7;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/qJEkd6$auuyH7;->getProcessType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDee7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v0

    const-string v1, "DDee8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeee"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeem"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/fexLC9;

    invoke-direct {v0, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v3, Lcom/google/gson/Gson;

    invoke-direct {v3}, Lcom/google/gson/Gson;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v3, v4}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v2, Lcom/google/gson/Gson;

    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {v2, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/content/Intent;

    const-class v4, LvUK9P3/vj/teUXU7/ui/xL32i4/iuYej8;

    invoke-direct {v0, p0, v4}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    invoke-virtual {v0, v3, v4}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v3, Lcom/google/gson/Gson;

    invoke-direct {v3}, Lcom/google/gson/Gson;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v3, v4}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v2, Lcom/google/gson/Gson;

    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {v2, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->startActivity(Landroid/content/Intent;)V

    :goto_1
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
    const v0, 0x7f0c005e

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

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_4

    const v0, 0x7f0904aa

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->etEmailAddress:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_2

    const-string p1, "DDeeI"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->etEmailAddress:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zQlss3(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->dragonpayValidateTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getBankCode()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/uu9Bk2;->validateDragonpayCashInTransaction(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    const-string p1, "DDee0"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->finish()V

    :goto_1
    return-void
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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->loadData()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->lNRRb5()V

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
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->dragonpayReferenceModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->amount:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v2, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;

    iget-object v2, v2, LvUK9P3/vj/teUXU7/yU6WQ2/wVnaE8;->etEmailAddress:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getBankCode()Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/mdWm48;->selectedBank:LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/jUriV5;->getChannelId()Ljava/lang/Long;

    move-result-object v4

    invoke-virtual {v4}, Ljava/lang/Long;->toString()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v0, v1, v2, v3, v4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/lLFyw8;->generateDragonpayReference(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
