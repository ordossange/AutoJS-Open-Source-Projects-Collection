.class public LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4$cTksV1;


# instance fields
.field private beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

.field private smartPadalaTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;

.field private transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

.field tvAccountNumber:Landroid/widget/TextView;

.field tvAmount:Landroid/widget/TextView;

.field tvBeneficiaryAddress1:Landroid/widget/TextView;

.field tvBeneficiaryAddress2:Landroid/widget/TextView;

.field tvBeneficiaryBarangayZipcode:Landroid/widget/TextView;

.field tvBeneficiaryCity:Landroid/widget/TextView;

.field tvBeneficiaryMobileNumber:Landroid/widget/TextView;

.field tvBeneficiaryName:Landroid/widget/TextView;

.field tvBeneficiaryProvince:Landroid/widget/TextView;

.field tvBirthDate:Landroid/widget/TextView;

.field tvBirthPlace:Landroid/widget/TextView;

.field tvConvenienceFee:Landroid/widget/TextView;

.field tvIdExpiry:Landroid/widget/TextView;

.field tvIdNumber:Landroid/widget/TextView;

.field tvIdType:Landroid/widget/TextView;

.field tvMobileNumber:Landroid/widget/TextView;

.field tvName:Landroid/widget/TextView;

.field tvNationality:Landroid/widget/TextView;

.field tvOccupation:Landroid/widget/TextView;

.field tvPeAddress1:Landroid/widget/TextView;

.field tvPeAddress2:Landroid/widget/TextView;

.field tvPeBarangayZipcode:Landroid/widget/TextView;

.field tvPeCity:Landroid/widget/TextView;

.field tvPeProvince:Landroid/widget/TextView;

.field tvPrAddress1:Landroid/widget/TextView;

.field tvPrAddress2:Landroid/widget/TextView;

.field tvPrBarangayZipcode:Landroid/widget/TextView;

.field tvPrCity:Landroid/widget/TextView;

.field tvPrProvince:Landroid/widget/TextView;

.field tvSourceOfIncome:Landroid/widget/TextView;

.field tvTotalAmount:Landroid/widget/TextView;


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

.method private fillData()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvName:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderLastName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDelV"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderFirstName()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v3, "DDelv"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderMiddleName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvMobileNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderMobileNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getIDType()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/tTpX63;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/tTpX63;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvIdType:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/tTpX63;->getIDTypeName()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvIdNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getIDNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvIdExpiry:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getIDExpiry()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvNationality:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getNationality()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBirthDate:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getBirthDate()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBirthPlace:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getBirthplace()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSourceOfIncome()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/sVxhl6;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/sVxhl6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvSourceOfIncome:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/sVxhl6;->getSourceOfIncome()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvOccupation:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getOccupation()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeAddress1:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPermanentAddress1()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeAddress2:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPermanentAddress2()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPermanentBarangayZipcode()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeBarangayZipcode:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getBarangay()Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    const-string v5, "DDelM"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getZipCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPermanentCityMunicipality()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeCity:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPermanentProvince()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeProvince:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;->getProvince()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrAddress1:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPresentAddress1()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrAddress2:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPresentAddress2()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPresentBarangayZipcode()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrBarangayZipcode:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getBarangay()Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v4, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v4, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v4

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getZipCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v4, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPresentCityMunicipality()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrCity:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;->getSenderPresentProvince()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrProvince:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;->getProvince()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryName:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v4}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryLastName()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryFirstName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMiddleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryMobileNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryMobileNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryAddress1:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentAddress1()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryAddress2:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentAddress2()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentBarangayZipcode()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryBarangayZipcode:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getBarangay()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v5}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pRtOv7;->getZipCode()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentCityMunicipality()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryCity:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/woPZQ0;->getCityMunicipality()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;->getBeneficiaryPermanentProvince()Ljava/lang/String;

    move-result-object v0

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryProvince:Landroid/widget/TextView;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/tvonv8;->getProvince()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvAccountNumber:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getAccountNumber()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvAmount:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getAmount()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvConvenienceFee:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getConvenienceFee()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvTotalAmount:Landroid/widget/TextView;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getTotalAmount()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDelk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDelg"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDeld"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDela"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_2

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    :cond_2
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDelS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_3

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    :cond_3
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->smartPadalaTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;->setSmartPadalaSenderTransactionListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4$cTksV1;)V

    return-void
.end method

.method private vU1t54()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDelu"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->setTitle(Ljava/lang/String;)V

    const-string v0, "DDelc"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->setBtnNextTitle(Ljava/lang/String;)V

    const v0, 0x7f0905f6

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvName:Landroid/widget/TextView;

    const v0, 0x7f0905f0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvMobileNumber:Landroid/widget/TextView;

    const v0, 0x7f0905d4

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvIdType:Landroid/widget/TextView;

    const v0, 0x7f0905d3

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvIdNumber:Landroid/widget/TextView;

    const v0, 0x7f0905d0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvIdExpiry:Landroid/widget/TextView;

    const v0, 0x7f0905f8

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvNationality:Landroid/widget/TextView;

    const v0, 0x7f09058e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBirthDate:Landroid/widget/TextView;

    const v0, 0x7f09058f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBirthPlace:Landroid/widget/TextView;

    const v0, 0x7f090639

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvSourceOfIncome:Landroid/widget/TextView;

    const v0, 0x7f0905fc

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvOccupation:Landroid/widget/TextView;

    const v0, 0x7f090606

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeAddress1:Landroid/widget/TextView;

    const v0, 0x7f090607

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeAddress2:Landroid/widget/TextView;

    const v0, 0x7f090609

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeBarangayZipcode:Landroid/widget/TextView;

    const v0, 0x7f09060a

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeCity:Landroid/widget/TextView;

    const v0, 0x7f09060c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPeProvince:Landroid/widget/TextView;

    const v0, 0x7f090612

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrAddress1:Landroid/widget/TextView;

    const v0, 0x7f090613

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrAddress2:Landroid/widget/TextView;

    const v0, 0x7f090615

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrBarangayZipcode:Landroid/widget/TextView;

    const v0, 0x7f090616

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrCity:Landroid/widget/TextView;

    const v0, 0x7f090618

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvPrProvince:Landroid/widget/TextView;

    const v0, 0x7f090588

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryName:Landroid/widget/TextView;

    const v0, 0x7f090587

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryMobileNumber:Landroid/widget/TextView;

    const v0, 0x7f090583

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryAddress1:Landroid/widget/TextView;

    const v0, 0x7f090584

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryAddress2:Landroid/widget/TextView;

    const v0, 0x7f090585

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryBarangayZipcode:Landroid/widget/TextView;

    const v0, 0x7f090586

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryCity:Landroid/widget/TextView;

    const v0, 0x7f090589

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvBeneficiaryProvince:Landroid/widget/TextView;

    const v0, 0x7f090567

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvAccountNumber:Landroid/widget/TextView;

    const v0, 0x7f090571

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvAmount:Landroid/widget/TextView;

    const v0, 0x7f0905ac

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvConvenienceFee:Landroid/widget/TextView;

    const v0, 0x7f090651

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->tvTotalAmount:Landroid/widget/TextView;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->fillData()V

    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->smartPadalaTransactionModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->senderDetails:LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;

    iget-object v4, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->beneficiaryDetails:LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;

    iget-object v5, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual/range {v0 .. v5}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/syWmv4;->smartPadalaTransaction(LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;LvUK9P3/vj/teUXU7/uGmoy8/vAbSt0;LvUK9P3/vj/teUXU7/uGmoy8/q1t8V5;LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;)V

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

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 1

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->vU1t54()V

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
    const v0, 0x7f0c00a7

    return v0
.end method

.method public smartPadalaTransactionResponse(LvUK9P3/vj/teUXU7/uGmoy8/vfOCw5;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/joNVb6;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDelO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDelo"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    new-instance v1, Lcom/google/gson/Gson;

    invoke-direct {v1}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {v1, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    const-string v1, "DDeli"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;->startActivity(Landroid/content/Intent;)V

    return-void
.end method
