.class public LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3$b3Esa9;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;


# instance fields
.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field etAccount:Landroid/widget/EditText;

.field etAmount:Landroid/widget/EditText;

.field private getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

.field private product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

.field private searchCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

.field private transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

.field tvAvailableCredit:Landroid/widget/TextView;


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

.method private blYAh5()Z
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAccount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    const-string v0, "DDevy"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAccount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-interface {v0}, Landroid/text/Editable;->length()I

    move-result v0

    const/16 v2, 0x10

    if-ge v0, v2, :cond_2

    const-string v0, "DDevl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_3

    const-string v0, "DDevq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_3
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v2, "DDevV"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v0, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v2}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v2}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    invoke-virtual {v0, v2, v3}, Ljava/lang/StringBuilder;->append(D)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v2, "DDevv"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v0}, Landroid/util/Log;->e(Ljava/lang/String;Ljava/lang/String;)I

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v2

    const-string v0, "DDevM"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v4

    cmpg-double v0, v2, v4

    const-string v2, "DDevk"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    if-gez v0, :cond_4

    invoke-virtual {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_4
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v0}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->trim()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v3

    const-string v0, "DDevg"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v5

    cmpl-double v0, v3, v5

    if-lez v0, :cond_5

    invoke-virtual {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->sF5qg6(Ljava/lang/String;)V

    return v1

    :cond_5
    const/4 v0, 0x1

    return v0
.end method

.method private initIntent()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDevG"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDevZ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    new-instance v0, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;-><init>()V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string v0, "DDevz"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    if-eqz v0, :cond_1

    const-class v1, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-static {v0, v1}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->zv0fd4(Ljava/lang/String;Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;->setGetFeeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3$b3Esa9;)V

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->searchCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;->setSearchCreditListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8$xRT3r2;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->searchCreditsModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sjeWq8;->iKNuM4()V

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
    const-string v0, "DDevh"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->setTitle(Ljava/lang/String;)V

    const-string v0, "DDevp"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->setBtnNextTitle(Ljava/lang/String;)V

    const v0, 0x7f090131

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAccount:Landroid/widget/EditText;

    const v0, 0x7f090136

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/EditText;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    const v0, 0x7f09057c

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->tvAvailableCredit:Landroid/widget/TextView;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->z9VFi4()V

    return-void
.end method

.method private z9VFi4()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAccount:Landroid/widget/EditText;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getAccountNumber()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->getAmount()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/EditText;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public btnBottomOnclick()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->btnBottomOnclick()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->blYAh5()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->getFeeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;->getName()Ljava/lang/String;

    move-result-object v2

    const-string v3, "DDevd"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v1, v2, v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/bs7GU3;->o3JCm9(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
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
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAccount:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->setAccountNumber(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {v1}, Landroid/widget/EditText;->getText()Landroid/text/Editable;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->vWi0g9(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nlhdR9;->getConvenienceFee()Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->setConvenienceFee(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/nlhdR9;->getTotalAmount()Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Ljava/lang/Double;->parseDouble(Ljava/lang/String;)D

    move-result-wide v1

    invoke-static {v1, v2}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;->setTotalAmount(Ljava/lang/String;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object p1

    invoke-virtual {p1, p0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    move-result-object p1

    new-instance v0, Lcom/google/gson/Gson;

    invoke-direct {v0}, Lcom/google/gson/Gson;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->transactionDetails:LvUK9P3/vj/teUXU7/uGmoy8/pfQix3;

    invoke-virtual {v0, v1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeva"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    :cond_1
    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/dg9n83;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDevS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->product:LvUK9P3/vj/teUXU7/uGmoy8/xL0qw7;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    const-string v0, "DDevu"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->startActivity(Landroid/content/Intent;)V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->vU1t54()V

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

.method public searchCreditSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->tvAvailableCredit:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDevc"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->getCreditsBalance()D

    move-result-wide v2

    invoke-static {v2, v3}, LvUK9P3/vj/teUXU7/zQOAa7/hmv9t4;->bdyqi4(D)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 v0, 0x1

    new-array v0, v0, [Landroid/text/InputFilter;

    new-instance v1, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;

    invoke-direct {v1}, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/zH6Il1;->getCreditsBalance()D

    move-result-wide v2

    double-to-float p1, v2

    invoke-virtual {v1, p1}, LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;->setMAX_VALUE(F)LvUK9P3/vj/teUXU7/zQOAa7/vtrUj9;

    move-result-object p1

    const/4 v1, 0x0

    aput-object p1, v0, v1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/yEbiW2;->etAmount:Landroid/widget/EditText;

    invoke-virtual {p1, v0}, Landroid/widget/EditText;->setFilters([Landroid/text/InputFilter;)V

    return-void
.end method

.method public searchCreditfail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected setContentId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00a9

    return v0
.end method
