.class public LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64$cXHKu4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3$b3Esa9;


# instance fields
.field private accountNum:Ljava/lang/String;

.field private alternateMobile:Ljava/lang/String;

.field private amount:Ljava/lang/String;

.field private atm:Ljava/lang/String;

.field private collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

.field private custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private fee:Ljava/lang/String;

.field private firstName:Ljava/lang/String;

.field private getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

.field private iv_photo:Landroid/widget/ImageView;

.field private maskedName:Ljava/lang/String;

.field private payType:I

.field private paymengMode:Ljava/lang/String;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private secondName:Ljava/lang/String;

.field private service_fee:Landroid/widget/TextView;

.field private submitOrderModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;

.field private total_amount:Ljava/lang/String;

.field private total_bill_amount:Landroid/widget/TextView;

.field private tv_account_number:Landroid/widget/TextView;

.field private tv_company:Landroid/widget/TextView;

.field private tv_first_field:Landroid/widget/TextView;

.field private tv_payment_mode:Landroid/widget/TextView;

.field private tv_phone:Landroid/widget/TextView;

.field private tv_second_field:Landroid/widget/TextView;

.field private tv_second_num:Landroid/widget/TextView;

.field private tv_title:Landroid/widget/TextView;

.field private tv_total_amount:Landroid/widget/TextView;

.field private tv_total_bill_label:Landroid/widget/TextView;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;-><init>()V

    return-void
.end method

.method private dzBDh8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->btnNext:Landroid/widget/TextView;

    const-string v1, "DDe6A"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f09064a

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_title:Landroid/widget/TextView;

    const v0, 0x7f0905c5

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_first_field:Landroid/widget/TextView;

    const v0, 0x7f09062c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_second_field:Landroid/widget/TextView;

    const v0, 0x7f09062d

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_second_num:Landroid/widget/TextView;

    const v0, 0x7f09060e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_phone:Landroid/widget/TextView;

    const v0, 0x7f0905a8

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_company:Landroid/widget/TextView;

    const v0, 0x7f0900cb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    const v0, 0x7f090567

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_account_number:Landroid/widget/TextView;

    const v0, 0x7f090603

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_payment_mode:Landroid/widget/TextView;

    const v0, 0x7f09023b

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->iv_photo:Landroid/widget/ImageView;

    const v0, 0x7f090545

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->total_bill_amount:Landroid/widget/TextView;

    const v0, 0x7f0904ab

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->service_fee:Landroid/widget/TextView;

    const v0, 0x7f090651

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_total_amount:Landroid/widget/TextView;

    const-string v0, "DDe66"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_company:Landroid/widget/TextView;

    const v1, 0x7f11026d

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_title:Landroid/widget/TextView;

    const v1, 0x7f110095

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    const-string v0, "DDe65"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_company:Landroid/widget/TextView;

    const v1, 0x7f11029a

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_title:Landroid/widget/TextView;

    const v1, 0x7f110092

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    :goto_1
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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDe6m"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    const-string v1, "DDe6I"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->paymengMode:Ljava/lang/String;

    const-string v1, "DDe60"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    const-string v1, "DDe6L"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    const-string v1, "DDe6t"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->firstName:Ljava/lang/String;

    const-string v1, "DDe6x"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->secondName:Ljava/lang/String;

    const-string v1, "DDe62"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    const-string v1, "DDe6T"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, Ljava/lang/String;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    const-string v1, "DDe6Y"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->maskedName:Ljava/lang/String;

    const-string v1, "DDe6E"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->alternateMobile:Ljava/lang/String;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;->setGetFeeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3$b3Esa9;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->submitOrderModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;->setSubmitOrderListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64$cXHKu4;)V

    return-void
.end method

.method private o3JCm9()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->submitOrderModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    const v0, 0x7f090652

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_total_bill_label:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    if-eqz v0, :cond_2

    const-string v0, "DDeA3"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_total_bill_label:Landroid/widget/TextView;

    const v1, 0x7f11017a

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeAQ"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;->o3JCm9(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    const-string v0, "DDeAF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_total_bill_label:Landroid/widget/TextView;

    const v1, 0x7f110179

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDeAP"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;->o3JCm9(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_2
    return-void
.end method

.method private pBhdS9()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerImg()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->iv_photo:Landroid/widget/ImageView;

    const v2, 0x7f070206

    invoke-static {p0, v0, v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_phone:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    const-string v0, "DDe69"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_first_field:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->firstName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_second_field:Landroid/widget/TextView;

    const-string v1, "DDe6r"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_account_number:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_second_num:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->maskedName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_first_field:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->firstName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_second_field:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->secondName:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_account_number:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_second_num:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_5
    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->paymengMode:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_6

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_payment_mode:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->paymengMode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_6
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    if-eqz v0, :cond_7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->hideHeart()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setMarchantName(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getImg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setMarchantImg(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getProductId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDe6X"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setServiceId(Ljava/lang/String;)V

    :cond_7
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->total_bill_amount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe6H"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    return-void
.end method

.method private pGWqx1()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/q3wys7;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeAB"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeAj"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->total_amount:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeAb"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDeAN"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->paymengMode:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe6s"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->firstName:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe6n"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->secondName:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe6D"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe67"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDe68"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDe6e"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->startActivity(Landroid/content/Intent;)V

    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 15

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/pGLpo5;->kaAiQ7()Z

    move-result v0

    if-eqz v0, :cond_5

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->paymengMode:Ljava/lang/String;

    invoke-static {v0}, LvUK9P3/vj/teUXU7/zQOAa7/pDJ5w6;->pyn4w1(Ljava/lang/String;)I

    move-result v0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->payType:I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    if-nez v0, :cond_1

    return-void

    :cond_1
    const-string v0, "DDe6K"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    const/4 v1, 0x3

    const-string v2, "DDe6J"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v0, :cond_3

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->payType:I

    if-ne v0, v1, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->pGWqx1()V

    return-void

    :cond_2
    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->submitOrderModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerId()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    iget v10, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->payType:I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getProductId()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDe64"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    iget-object v14, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    const-string v4, "DDe6w"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x3

    invoke-virtual/range {v3 .. v14}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;->submitOrder(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    return-void

    :cond_3
    const-string v0, "DDe61"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->keyFrom:Ljava/lang/String;

    invoke-virtual {v0, v3}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_5

    iget v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->payType:I

    if-ne v0, v1, :cond_4

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->pGWqx1()V

    return-void

    :cond_4
    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->submitOrderModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->accountNum:Ljava/lang/String;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerId()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v7

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v8

    iget-object v9, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->amount:Ljava/lang/String;

    iget v10, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->payType:I

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getProductId()I

    move-result v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v11

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v12

    const-string v13, "DDe6R"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    iget-object v14, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->atm:Ljava/lang/String;

    const-string v4, "DDe6W"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x4

    invoke-virtual/range {v3 .. v14}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vlvP64;->submitOrder(Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_5
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method public getFeeSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/nlhdR9;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nlhdR9;->getTotalAmount()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v0

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->total_amount:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->tv_total_amount:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDe6U"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nlhdR9;->getTotalAmount()Ljava/lang/String;

    move-result-object v3

    invoke-static {v3}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3

    invoke-static {v3, v4}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nlhdR9;->getConvenienceFee()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->fee:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->service_fee:Landroid/widget/TextView;

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->fee:Ljava/lang/String;

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->o3JCm9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->pBhdS9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->lNRRb5()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c0053

    return v0
.end method

.method public submitOrderSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/ixuFU9;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->firstName:Ljava/lang/String;

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->setFirstFieldName(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->secondName:Ljava/lang/String;

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/dQ5yj1;->setSecondFieldName(Ljava/lang/String;)V

    const-string v1, "DDe6f"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p1, "DDe6G"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p1, "DDe6Z"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/t1cDb8;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
