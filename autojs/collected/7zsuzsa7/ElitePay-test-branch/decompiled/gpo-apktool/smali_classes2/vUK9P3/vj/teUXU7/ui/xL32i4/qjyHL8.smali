.class public LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5$lAbww5;


# instance fields
.field private alternateMobile:Ljava/lang/String;

.field private collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

.field private custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

.field private isGeneratedPrn:Z

.field private iv_custom_photo:Landroid/widget/ImageView;

.field private paymentMode:Ljava/lang/String;

.field private payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

.field private prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

.field private tvAccountNumber:Landroid/widget/TextView;

.field private tvApplicablePeriod:Landroid/widget/TextView;

.field private tvBillAmount:Landroid/widget/TextView;

.field private tvConvenienceFee:Landroid/widget/TextView;

.field private tvMemberName:Landroid/widget/TextView;

.field private tvMonthlyContribution:Landroid/widget/TextView;

.field private tvPaymentMode:Landroid/widget/TextView;

.field private tvPayorType:Landroid/widget/TextView;

.field private tvPrn:Landroid/widget/TextView;

.field private tvTotalAmount:Landroid/widget/TextView;

.field private tv_phone:Landroid/widget/TextView;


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

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->isGeneratedPrn:Z

    return-void
.end method

.method private dzBDh8()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->btnNext:Landroid/widget/TextView;

    const-string v1, "DDeAl"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const v0, 0x7f0900cb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    const v0, 0x7f09060e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tv_phone:Landroid/widget/TextView;

    const v0, 0x7f0901ed

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/ImageView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->iv_custom_photo:Landroid/widget/ImageView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->mContext:Landroid/content/Context;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getCustomerImg()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->iv_custom_photo:Landroid/widget/ImageView;

    const v3, 0x7f070206

    invoke-static {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/u90216;->rh9UI1(Landroid/content/Context;Ljava/lang/String;Landroid/widget/ImageView;I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tv_phone:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->hideHeart()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setMarchantName(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getImg()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setMarchantImg(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->collection:LvUK9P3/vj/teUXU7/daLbx7/evWeA8;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getProductId()I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeAq"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/evWeA8;->setServiceId(Ljava/lang/String;)V

    :cond_2
    const v0, 0x7f090605

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPayorType:Landroid/widget/TextView;

    const v0, 0x7f09061b

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPrn:Landroid/widget/TextView;

    const v0, 0x7f090567

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvAccountNumber:Landroid/widget/TextView;

    const v0, 0x7f0905eb

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvMemberName:Landroid/widget/TextView;

    const v0, 0x7f090575

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvApplicablePeriod:Landroid/widget/TextView;

    const v0, 0x7f0905f3

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvMonthlyContribution:Landroid/widget/TextView;

    const v0, 0x7f090545

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvBillAmount:Landroid/widget/TextView;

    const v0, 0x7f0904ab

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvConvenienceFee:Landroid/widget/TextView;

    const v0, 0x7f090651

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvTotalAmount:Landroid/widget/TextView;

    const v0, 0x7f090603

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPaymentMode:Landroid/widget/TextView;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->isGeneratedPrn:Z

    if-eqz v0, :cond_3

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPayorType:Landroid/widget/TextView;

    const-string v1, "DDeAV"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_3
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPayorType:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/bessU8;->getDescription()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPrn:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getIprnum()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getEenum()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvMemberName:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getEename()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvApplicablePeriod:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getAppmofrom()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->a01Xs8(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeAv"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getAppmoto()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->a01Xs8(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvMonthlyContribution:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getAmount()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvBillAmount:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getAmount()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getConvenienceFee()Ljava/lang/String;

    move-result-object v0

    if-nez v0, :cond_4

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvConvenienceFee:Landroid/widget/TextView;

    const-string v1, "DDeAM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_2

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvConvenienceFee:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getConvenienceFee()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvTotalAmount:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;->getTotalAmount()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->tvPaymentMode:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->paymentMode:Ljava/lang/String;

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->enableNextButton()V

    return-void
.end method

.method private initIntent()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeAf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    const-string v1, "DDeAG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    const-string v1, "DDeAZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->paymentMode:Ljava/lang/String;

    const-string v1, "DDeAz"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-class v2, LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    const-string v1, "DDeAh"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-class v2, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    const-string v1, "DDeAp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->isGeneratedPrn:Z

    const-string v1, "DDeAy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->alternateMobile:Ljava/lang/String;

    return-void
.end method

.method private initModel()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->setProvinceListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5$lAbww5;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/kCLkb9;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method


# virtual methods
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

.method public generatePrnResponse(LvUK9P3/vj/teUXU7/uGmoy8/vJdR07;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public getAmountResponse(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public getMembershipTypeResponse(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public getPayorTypeResponse(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/bessU8;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_1

    const v0, 0x7f09009d

    if-eq p1, v0, :cond_2

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->finish()V

    :cond_2
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->isGeneratedPrn:Z

    if-eqz p1, :cond_3

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {p1, v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->transactGeneratedPrn(LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;)V

    goto :goto_1

    :cond_3
    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iget-object v6, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->paymentMode:Ljava/lang/String;

    iget-object v7, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    iget-object v8, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual/range {v3 .. v8}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->transactSSS(LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/bessU8;LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;)V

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
    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->lNRRb5()V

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
    const v0, 0x7f0c00ad

    return v0
.end method

.method public transactResponse(LvUK9P3/vj/teUXU7/uGmoy8/l7ly25;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_2

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/yxZTc5;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeAk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDeAg"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDeAd"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->paymentMode:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->prn:LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;

    invoke-virtual {v1, v2}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeAa"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeAS"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    iget-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->isGeneratedPrn:Z

    const-string v2, "DDeAu"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-eqz v1, :cond_1

    new-instance v1, LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/uGmoy8/bessU8;-><init>()V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    const-string v3, "DDeAc"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, LvUK9P3/vj/teUXU7/uGmoy8/bessU8;->setDescription(Ljava/lang/String;)V

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    invoke-virtual {v1, v3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    goto :goto_1

    :cond_1
    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->payorType:LvUK9P3/vj/teUXU7/uGmoy8/bessU8;

    invoke-virtual {v1, v3}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    :goto_1
    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {v1, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDeAO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/qjyHL8;->startActivity(Landroid/content/Intent;)V

    :cond_2
    return-void
.end method

.method public validatePRNResponse(LvUK9P3/vj/teUXU7/uGmoy8/y9pFP0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
