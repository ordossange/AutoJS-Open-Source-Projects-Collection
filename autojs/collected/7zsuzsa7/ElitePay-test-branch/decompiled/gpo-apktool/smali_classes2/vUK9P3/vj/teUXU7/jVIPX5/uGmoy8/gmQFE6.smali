.class public LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;
.super Ljava/lang/Object;


# instance fields
.field private createTime:Ljava/lang/String;

.field private createTimeUs:Ljava/lang/String;

.field private customerId:I

.field private customerImg:Ljava/lang/String;

.field private customerMobile:Ljava/lang/String;

.field private customerName:Ljava/lang/String;

.field private itme:Ljava/lang/String;

.field private kita:D

.field private memberId:I

.field private money:D

.field private orderNo:Ljava/lang/String;

.field private payType:Ljava/lang/String;

.field private status:Ljava/lang/String;

.field private type:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public constructor <init>(Ljava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;ILjava/lang/String;ILjava/lang/String;Ljava/lang/String;DLjava/lang/String;Ljava/lang/String;Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object v0, p0

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    move-object v1, p1

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->orderNo:Ljava/lang/String;

    move-object v1, p2

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->type:Ljava/lang/String;

    move-wide v1, p3

    iput-wide v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->money:D

    move-object v1, p5

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->status:Ljava/lang/String;

    move-object v1, p6

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->payType:Ljava/lang/String;

    move v1, p7

    iput v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->memberId:I

    move-object v1, p8

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerMobile:Ljava/lang/String;

    move v1, p9

    iput v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerId:I

    move-object v1, p10

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerImg:Ljava/lang/String;

    move-object v1, p11

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerName:Ljava/lang/String;

    move-wide v1, p12

    iput-wide v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->kita:D

    move-object/from16 v1, p14

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->createTimeUs:Ljava/lang/String;

    move-object/from16 v1, p15

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->createTime:Ljava/lang/String;

    move-object/from16 v1, p16

    iput-object v1, v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->itme:Ljava/lang/String;

    return-void
.end method


# virtual methods
.method public getCreateTime()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->createTime:Ljava/lang/String;

    return-object v0
.end method

.method public getCreateTimeUs()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->createTimeUs:Ljava/lang/String;

    return-object v0
.end method

.method public getCustomerId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerId:I

    return v0
.end method

.method public getCustomerImg()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerImg:Ljava/lang/String;

    return-object v0
.end method

.method public getCustomerMobile()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerMobile:Ljava/lang/String;

    return-object v0
.end method

.method public getCustomerName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerName:Ljava/lang/String;

    return-object v0
.end method

.method public getItme()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->itme:Ljava/lang/String;

    return-object v0
.end method

.method public getKita()D
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->kita:D

    return-wide v0
.end method

.method public getMemberId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->memberId:I

    return v0
.end method

.method public getMoney()D
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->money:D

    return-wide v0
.end method

.method public getOrderNo()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->orderNo:Ljava/lang/String;

    return-object v0
.end method

.method public getStatus()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->status:Ljava/lang/String;

    return-object v0
.end method

.method public getType()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->type:Ljava/lang/String;

    return-object v0
.end method

.method public mYsiQ7()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->payType:Ljava/lang/String;

    return-object v0
.end method

.method public setCreateTime(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->createTime:Ljava/lang/String;

    return-void
.end method

.method public setCreateTimeUs(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->createTimeUs:Ljava/lang/String;

    return-void
.end method

.method public setCustomerId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerId:I

    return-void
.end method

.method public setCustomerImg(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerImg:Ljava/lang/String;

    return-void
.end method

.method public setCustomerMobile(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerMobile:Ljava/lang/String;

    return-void
.end method

.method public setCustomerName(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->customerName:Ljava/lang/String;

    return-void
.end method

.method public setItme(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->itme:Ljava/lang/String;

    return-void
.end method

.method public setKita(D)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->kita:D

    return-void
.end method

.method public setMemberId(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->memberId:I

    return-void
.end method

.method public setMoney(D)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->money:D

    return-void
.end method

.method public setOrderNo(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->orderNo:Ljava/lang/String;

    return-void
.end method

.method public setPayType(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->payType:Ljava/lang/String;

    return-void
.end method

.method public setStatus(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->status:Ljava/lang/String;

    return-void
.end method

.method public setType(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/gmQFE6;->type:Ljava/lang/String;

    return-void
.end method
