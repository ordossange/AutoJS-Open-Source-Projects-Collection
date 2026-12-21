.class public LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5$lAbww5;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;",
        ">;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5$lAbww5;"
    }
.end annotation


# instance fields
.field private alternateMobile:Ljava/lang/String;

.field amount:Ljava/lang/String;

.field applicablePeriod:I

.field private custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field dateFrom:Ljava/util/Calendar;

.field dateTo:Ljava/util/Calendar;

.field membershipType:Ljava/lang/String;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field selectAmount:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

.field selectMembershipType:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

.field selectedAmount:LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

.field selectedMembershipType:LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

.field sssAmountList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;",
            ">;"
        }
    .end annotation
.end field

.field private sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

.field sssMembershipTypeList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;",
            ">;"
        }
    .end annotation
.end field

.field sssNumber:Ljava/lang/String;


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

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->applicablePeriod:I

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssMembershipTypeList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssAmountList:Ljava/util/List;

    return-void
.end method

.method private aRI7L5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssAmountList:Ljava/util/List;

    if-eqz v2, :cond_1

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;->getAmount()I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    const-string v2, "DDeVo"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    const-string v1, "DDeVi"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeVC"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;-><init>()V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectAmount:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setArguments(Landroid/os/Bundle;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectAmount:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "DDeV3"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;I)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->saujB7(I)Ljava/lang/String;

    move-result-object p0

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;Ljava/util/Calendar;Landroid/widget/TextView;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->oWHN61(Ljava/util/Calendar;Landroid/widget/TextView;)V

    return-void
.end method

.method private dzBDh8()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssMembershipTypeList:Ljava/util/List;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssAmountList:Ljava/util/List;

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeVS"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeVu"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeVc"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->alternateMobile:Ljava/lang/String;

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->getMembershipType()V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->setProvinceListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5$lAbww5;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->btnNext:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->membershipType:Landroid/widget/EditText;

    invoke-virtual {v0, p0}, Landroid/widget/EditText;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v0, p0}, Landroid/widget/EditText;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->ivIdType:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->ivAmount:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->ivCalendarBir:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->ivCalendarBir2:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method private oWHN61(Ljava/util/Calendar;Landroid/widget/TextView;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeVj"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v0

    invoke-static {v0}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateFrom:Ljava/util/Calendar;

    if-eqz v1, :cond_1

    move-object v0, v1

    :cond_1
    if-eqz p1, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateTo:Ljava/util/Calendar;

    const-string v1, "DDeVb"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_3

    goto :goto_1

    :cond_2
    const-string v1, "DDeVN"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    :goto_1
    move-object p1, v0

    :cond_3
    new-instance v0, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;

    new-instance v2, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;

    invoke-direct {v2, p0, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;Landroid/widget/TextView;)V

    const/4 p2, 0x1

    invoke-virtual {p1, p2}, Ljava/util/Calendar;->get(I)I

    move-result v3

    const/4 v4, 0x2

    invoke-virtual {p1, v4}, Ljava/util/Calendar;->get(I)I

    move-result v5

    invoke-direct {v0, p0, v2, v3, v5}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;-><init>(Landroid/content/Context;LvUK9P3/jdgkU8/nBQvf8/oidMI9$wqjQ87;II)V

    invoke-virtual {p1, v4}, Ljava/util/Calendar;->get(I)I

    move-result v2

    invoke-virtual {v0, v2}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->vlzbx4(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;

    move-result-object v0

    invoke-virtual {p1, p2}, Ljava/util/Calendar;->get(I)I

    move-result v2

    invoke-virtual {v0, v2}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->wtgUY3(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;

    move-result-object v0

    invoke-virtual {p1, p2}, Ljava/util/Calendar;->get(I)I

    move-result v2

    invoke-virtual {v0, v2}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->z9HJt0(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;

    move-result-object v0

    invoke-virtual {p1, p2}, Ljava/util/Calendar;->get(I)I

    move-result p1

    add-int/lit8 p1, p1, 0xa

    invoke-virtual {v0, p1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->lF8wH2(I)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;

    move-result-object p1

    invoke-virtual {p1, v1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->setTitle(Ljava/lang/String;)LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9$cEE2p5;->build()LvUK9P3/jdgkU8/nBQvf8/oidMI9;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/jdgkU8/nBQvf8/oidMI9;->show()V

    return-void
.end method

.method private rzIRH5()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Bundle;

    invoke-direct {v0}, Landroid/os/Bundle;-><init>()V

    new-instance v1, Ljava/util/ArrayList;

    invoke-direct {v1}, Ljava/util/ArrayList;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssMembershipTypeList:Ljava/util/List;

    if-eqz v2, :cond_1

    invoke-interface {v2}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v2

    :goto_1
    invoke-interface {v2}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_1

    invoke-interface {v2}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;->getDescription()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Ljava/util/ArrayList;->add(Ljava/lang/Object;)Z

    goto :goto_1

    :cond_1
    const-string v2, "DDeVQ"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, Landroid/os/Bundle;->putSerializable(Ljava/lang/String;Ljava/io/Serializable;)V

    const-string v1, "DDeVF"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeVP"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/os/Bundle;->putString(Ljava/lang/String;Ljava/lang/String;)V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;-><init>()V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectMembershipType:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->setArguments(Landroid/os/Bundle;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectMembershipType:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->getFragmentManager()Landroid/app/FragmentManager;

    move-result-object v1

    const-string v2, "DDeVB"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;->show(Landroid/app/FragmentManager;Ljava/lang/String;)V

    return-void
.end method

.method private saujB7(I)Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x9

    if-gt p1, v0, :cond_1

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "DDeVO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-static {p1}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object p1

    return-object p1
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

.method public generatePrnResponse(LvUK9P3/vj/teUXU7/uGmoy8/vJdR07;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/e75Fb5;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDevs"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDevn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v1, "DDevD"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string p1, "DDev7"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->startActivity(Landroid/content/Intent;)V

    :cond_1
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
    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssAmountList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssAmountList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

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
    const v0, 0x7f0c00ae

    return v0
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
    if-eqz p1, :cond_1

    invoke-interface {p1}, Ljava/util/List;->size()I

    move-result v0

    if-lez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssMembershipTypeList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssMembershipTypeList:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->addAll(Ljava/util/Collection;)Z

    :cond_1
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
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const-string v0, "DDev8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sparse-switch p1, :sswitch_data_0

    goto/16 :goto_2

    :sswitch_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->rzIRH5()V

    goto/16 :goto_2

    :sswitch_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->rzIRH5()V

    goto/16 :goto_2

    :sswitch_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->tvCalendar5:Landroid/widget/EditText;

    const/4 v0, 0x0

    invoke-direct {p0, v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->oWHN61(Ljava/util/Calendar;Landroid/widget/TextView;)V

    goto/16 :goto_2

    :sswitch_3
    const-string p1, "DDeve"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object p1

    invoke-static {p1}, Ljava/util/Calendar;->getInstance(Ljava/util/TimeZone;)Ljava/util/Calendar;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->tvCalendar4:Landroid/widget/EditText;

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->oWHN61(Ljava/util/Calendar;Landroid/widget/TextView;)V

    goto/16 :goto_2

    :sswitch_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedMembershipType:LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    if-nez p1, :cond_1

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->aRI7L5()V

    goto/16 :goto_2

    :sswitch_5
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedMembershipType:LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    if-nez p1, :cond_2

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    goto/16 :goto_2

    :cond_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->aRI7L5()V

    goto/16 :goto_2

    :sswitch_6
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectMembershipType:LvUK9P3/vj/teUXU7/ui/xMHqp8/fhFKB8;

    if-nez p1, :cond_3

    const-string p1, "DDevm"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->etPrn:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_4

    const-string p1, "DDevI"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_4
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedAmount:LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    if-nez p1, :cond_5

    const-string p1, "DDev0"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    goto :goto_1

    :cond_5
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->applicablePeriod:I

    if-gtz p1, :cond_6

    const-string p1, "DDevL"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sF5qg6(Ljava/lang/String;)V

    :cond_6
    :goto_1
    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->applicablePeriod:I

    const/4 v0, 0x1

    if-lt p1, v0, :cond_7

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->etPrn:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result p1

    if-nez p1, :cond_7

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->etPrn:Landroid/widget/EditText;

    invoke-virtual {p1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssNumber:Ljava/lang/String;

    new-instance p1, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedMembershipType:LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;->setMemberType(LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssNumber:Ljava/lang/String;

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;->setAccountNumber(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedAmount:LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;->getAmount()I

    move-result v1

    iget v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->applicablePeriod:I

    mul-int/2addr v1, v2

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;->vWi0g9(I)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateFrom:Ljava/util/Calendar;

    const/4 v3, 0x2

    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    move-result v2

    add-int/2addr v2, v0

    invoke-direct {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->saujB7(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateFrom:Ljava/util/Calendar;

    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    move-result v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;->setApplicableFrom(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateTo:Ljava/util/Calendar;

    invoke-virtual {v2, v3}, Ljava/util/Calendar;->get(I)I

    move-result v2

    add-int/2addr v2, v0

    invoke-direct {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->saujB7(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dateTo:Ljava/util/Calendar;

    invoke-virtual {v2, v0}, Ljava/util/Calendar;->get(I)I

    move-result v0

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;->setApplicableTo(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->custom:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v0, v1, v2, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->generatePrn(LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;LvUK9P3/vj/teUXU7/uGmoy8/pTwR08;)V

    goto :goto_2

    :sswitch_7
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->finish()V

    :cond_7
    :goto_2
    return-void

    nop

    :sswitch_data_0
    .sparse-switch
        0x7f09007e -> :sswitch_7
        0x7f09009d -> :sswitch_6
        0x7f090136 -> :sswitch_5
        0x7f0901cb -> :sswitch_4
        0x7f0901e2 -> :sswitch_3
        0x7f0901e3 -> :sswitch_2
        0x7f090209 -> :sswitch_1
        0x7f090343 -> :sswitch_0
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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->lNRRb5()V

    return-void
.end method

.method protected onDestroy()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onDestroy()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->unregister(Ljava/lang/Object;)V

    :cond_1
    return-void
.end method

.method public onEvent(LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;)V
    .locals 4
    .annotation runtime Lorg/greenrobot/eventbus/Subscribe;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/qZPyP4;->getEventType()I

    move-result v0

    const/16 v1, 0x2731

    if-eq v0, v1, :cond_1

    goto/16 :goto_3

    :cond_1
    check-cast p1, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getLocation()I

    move-result v0

    const/4 v1, 0x5

    if-eq v0, v1, :cond_4

    const/4 v1, 0x6

    if-eq v0, v1, :cond_2

    goto/16 :goto_3

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->etAmount:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssAmountList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;->getAmount()I

    move-result v3

    invoke-static {v3}, Ljava/lang/String;->valueOf(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_3

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedAmount:LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    goto :goto_1

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->membershipType:Landroid/widget/EditText;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssMembershipTypeList:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_5
    :goto_2
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-eqz v1, :cond_6

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jb6uj2/lH4VU1;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;->getDescription()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result v2

    if-eqz v2, :cond_5

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedMembershipType:LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    new-instance v1, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;-><init>()V

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedAmount:LvUK9P3/vj/teUXU7/uGmoy8/sp9Ss9;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/nk0IE1;->etAmount:Landroid/widget/EditText;

    const-string v2, "DDevt"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->sssBillerModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/e9SO99;->selectedMembershipType:LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/jMvM04;->getID()I

    move-result v2

    invoke-virtual {v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/boxBt5;->getAmount(I)V

    goto :goto_2

    :cond_6
    :goto_3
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

.method protected onStart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onStart()V

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->isRegistered(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {}, Lorg/greenrobot/eventbus/EventBus;->getDefault()Lorg/greenrobot/eventbus/EventBus;

    move-result-object v0

    invoke-virtual {v0, p0}, Lorg/greenrobot/eventbus/EventBus;->register(Ljava/lang/Object;)V

    :cond_1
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

.method public transactResponse(LvUK9P3/vj/teUXU7/uGmoy8/l7ly25;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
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
