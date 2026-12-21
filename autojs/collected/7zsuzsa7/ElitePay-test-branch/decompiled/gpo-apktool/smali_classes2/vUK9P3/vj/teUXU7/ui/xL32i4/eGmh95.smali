.class public LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;",
        ">;"
    }
.end annotation


# instance fields
.field private orderNum:Ljava/lang/String;

.field private ordersBean:LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;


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

.method private lNRRb5()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->print:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->close:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->sava:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private pbh6o0()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroidx/print/PrintHelper;

    invoke-direct {v0, p0}, Landroidx/print/PrintHelper;-><init>(Landroid/content/Context;)V

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroidx/print/PrintHelper;->setScaleMode(I)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f070176

    invoke-static {v1, v2}, Landroid/graphics/BitmapFactory;->decodeResource(Landroid/content/res/Resources;I)Landroid/graphics/Bitmap;

    move-result-object v1

    const-string v2, "DDer"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroidx/print/PrintHelper;->printBitmap(Ljava/lang/String;Landroid/graphics/Bitmap;)V

    return-void
.end method

.method private setStatus(Ljava/lang/String;III)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->status:Landroid/widget/TextView;

    invoke-virtual {v0, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->status:Landroid/widget/TextView;

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->status:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->getResources()Landroid/content/res/Resources;

    move-result-object p2

    invoke-virtual {p2, p3}, Landroid/content/res/Resources;->getColor(I)I

    move-result p2

    invoke-virtual {p1, p2}, Landroid/widget/TextView;->setTextColor(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->ivStatus:Landroid/widget/ImageView;

    invoke-virtual {p1, p4}, Landroid/widget/ImageView;->setImageResource(I)V

    return-void
.end method

.method private tCtXq3(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;)V
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerImg()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getOrderNo()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getCustomerMobile()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getPayDate()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getPayTime()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getTransactionType()Ljava/lang/String;

    move-result-object v6

    new-instance v7, Ljava/lang/StringBuilder;

    invoke-direct {v7}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getMoney()D

    move-result-wide v8

    invoke-virtual {v7, v8, v9}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v7

    const-string v8, "DDeX"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v7, v8}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v7

    invoke-virtual {v7}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;->getStatus()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v8

    if-nez v8, :cond_2

    const-string v8, "DDeH"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_1

    const v8, 0x7f050305

    const v9, 0x7f070211

    const v10, 0x7f0700aa

    invoke-direct {p0, p1, v10, v8, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->setStatus(Ljava/lang/String;III)V

    goto :goto_1

    :cond_1
    const-string v8, "DDeK"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_2

    const v8, 0x7f050077

    const v9, 0x7f07020d

    const v10, 0x7f0700b8

    invoke-direct {p0, p1, v10, v8, v9}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->setStatus(Ljava/lang/String;III)V

    :cond_2
    :goto_1
    invoke-static {v1}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->tvName:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->ivHeader:Landroid/widget/ImageView;

    const v8, 0x7f070206

    invoke-static {p1, v0, v1, v8}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    invoke-static {v2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_4

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->tvTransactionNum:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDeJ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    invoke-static {v3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_5

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->tvPhone:Landroid/widget/TextView;

    invoke-virtual {p1, v3}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    invoke-static {v4}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_6

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->tvDate:Landroid/widget/TextView;

    invoke-virtual {p1, v4}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    invoke-static {v5}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_7

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->tvTime:Landroid/widget/TextView;

    invoke-virtual {p1, v5}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_7
    invoke-static {v6}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_8

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->tvType:Landroid/widget/TextView;

    invoke-virtual {p1, v6}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_8
    invoke-static {v7}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_9

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->amount:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDe4"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-static {v7}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_9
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
    const v0, 0x7f0c0077

    return v0
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-KitaTransactionsDetailActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->pbh6o0()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-KitaTransactionsDetailActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->finish()V

    return-void
.end method

.method synthetic lambda$initListener$2$com-vj-gcashperaoutlet-ui-activity-KitaTransactionsDetailActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/ta2Fg6;->rlRoot:Landroid/widget/LinearLayout;

    invoke-static {p0, p1}, LvUK9P3/vj/teUXU7/zQOAa7/hTSOg1;->cBZrl1(Landroid/app/Activity;Landroid/view/View;)V

    const-string p1, "DDew"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->sF5qg6(Ljava/lang/String;Z)V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe1"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->ordersBean:LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->lNRRb5()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->ordersBean:LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;

    if-eqz p1, :cond_1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/eGmh95;->tCtXq3(LvUK9P3/vj/teUXU7/uGmoy8/kiZGW9$bBf6I4;)V

    :cond_1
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
