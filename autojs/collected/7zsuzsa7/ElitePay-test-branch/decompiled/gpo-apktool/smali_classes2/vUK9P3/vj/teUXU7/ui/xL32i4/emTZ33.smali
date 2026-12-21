.class public LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4$kRU2R3;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0$kBjHR1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4$kRU2R3;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0$kBjHR1;"
    }
.end annotation


# instance fields
.field private creatPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;

.field private hasSet:Z

.field private isRestPin:Z

.field iv:Ljavax/crypto/spec/IvParameterSpec;

.field ivS:Ljava/lang/String;

.field private loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

.field private mPhone:Ljava/lang/String;

.field private newPwd:Ljava/lang/String;

.field private oldPwd:Ljava/lang/String;

.field private pin:Ljava/lang/String;

.field private resetPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;

.field private userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

.field private userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;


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

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->hasSet:Z

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->isRestPin:Z

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->hasSet:Z

    return p0
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->hasSet:Z

    return p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->oldPwd:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$102(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->oldPwd:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->isRestPin:Z

    return p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->newPwd:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$302(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->newPwd:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mPhone:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->resetPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->creatPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;

    return-object p0
.end method

.method static synthetic access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->clean()V

    return-void
.end method

.method private clean()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDexA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->oldPwd:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->newPwd:Ljava/lang/String;

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->hasSet:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->cleanPin()V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->isRestPin:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->tipSetPwd:Landroid/widget/TextView;

    const v1, 0x7f110221

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->tipSetPwd:Landroid/widget/TextView;

    const v1, 0x7f110249

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    return-void
.end method

.method private inserUser()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;-><init>()V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setFinger(Z)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPhone(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->newPwd:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPin(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->insert(Ljava/lang/Object;)J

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->creatPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;->setCreatePinListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4$kRU2R3;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->resetPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;->setResetPinListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0$kBjHR1;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->setOnInputListener(LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;)V

    return-void
.end method

.method private ql56Q8()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDexE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->isRestPin:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->isRestPin:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->logoResetPin:Landroid/widget/ImageView;

    const v1, 0x7f0701a6

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setImageResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->title:Landroid/widget/TextView;

    const v1, 0x7f11023f

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->tipSetPwd:Landroid/widget/TextView;

    const v1, 0x7f110221

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->showSoftInput()V

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->creatPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jxRFU4;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->resetPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/fsJad0;

    return-void
.end method

.method private savePhone()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getLoginPhoneNumDao()LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    new-instance v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;

    invoke-direct {v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;->setPhone(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;->insert(Ljava/lang/Object;)J

    return-void
.end method

.method private v5xZv7()V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    if-eqz v0, :cond_1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->newPwd:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPin(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->update(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->inserUser()V

    :goto_1
    return-void
.end method


# virtual methods
.method public createPinSuccrss(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->dxMlo6(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->savePhone()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->v5xZv7()V

    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/fXzTB4;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method protected disableTitleBar()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    return v0
.end method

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
    const v0, 0x7f0c00a1

    return v0
.end method

.method synthetic lambda$afterView$0$com-vj-gcashperaoutlet-ui-activity-PwdSetActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->finish()V

    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 3

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f05002a

    invoke-static {p0, p1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->cV7V40(Landroid/app/Activity;I)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->ql56Q8()V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mPhone:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getUserBbDao()LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object p1

    sget-object v0, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0$fHqvG2;->Phone:Lorg/greenrobot/greendao/Property;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lorg/greenrobot/greendao/Property;->eq(Ljava/lang/Object;)Lorg/greenrobot/greendao/query/WhereCondition;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Lorg/greenrobot/greendao/query/WhereCondition;

    invoke-virtual {p1, v0, v2}, Lorg/greenrobot/greendao/query/QueryBuilder;->where(Lorg/greenrobot/greendao/query/WhereCondition;[Lorg/greenrobot/greendao/query/WhereCondition;)Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object p1

    invoke-virtual {p1}, Lorg/greenrobot/greendao/query/QueryBuilder;->unique()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->lNRRb5()V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string p1, "DDex6"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->ivS:Ljava/lang/String;

    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->ivS:Ljava/lang/String;

    invoke-static {v0, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v0

    invoke-direct {p1, v0}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->iv:Ljavax/crypto/spec/IvParameterSpec;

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

.method public resetPinFail()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->clean()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->showSoftInput()V

    return-void
.end method

.method public resetPinSuccrss(Ljava/lang/Object;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDex5"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    new-instance v2, Lcom/google/gson/Gson;

    invoke-direct {v2}, Lcom/google/gson/Gson;-><init>()V

    invoke-virtual {v2, p1}, Lcom/google/gson/Gson;->toJson(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v2, "Success"

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->v5xZv7()V

    new-instance p1, Landroid/content/Intent;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/eXP8n5;

    invoke-direct {p1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->startActivity(Landroid/content/Intent;)V

    :cond_1
    const-string p1, "status"

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    const-string v2, "false"

    invoke-virtual {p1, v2}, Ljava/lang/String;->equalsIgnoreCase(Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->sF5qg6(Ljava/lang/String;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->clean()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/oPaoy2;->tipSetPwd:Landroid/widget/TextView;

    const v0, 0x7f110249

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_1
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    new-instance v0, Ljava/lang/RuntimeException;

    invoke-direct {v0, p1}, Ljava/lang/RuntimeException;-><init>(Ljava/lang/Throwable;)V

    throw v0

    :catch_1
    move-exception p1

    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    :cond_2
    :goto_1
    return-void
.end method
