.class public LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8$riN7r8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2$sh9Ct4;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;
    }
.end annotation


# instance fields
.field private alternateMobile:Ljava/lang/String;

.field private dpaOtpAsYesModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;

.field private isOtherLoadServices:Z

.field public keyFrom:Ljava/lang/String;

.field private mObserver:LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

.field private phone:Ljava/lang/String;

.field private phone_code:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

.field private sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

.field private serviceName:Ljava/lang/String;

.field private serviceNum:Ljava/lang/String;

.field private serviceType:Ljava/lang/String;

.field private timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;

.field private tv_resend_code:Landroid/widget/TextView;

.field private tv_send_message:Landroid/widget/TextView;

.field private verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;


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

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_resend_code:Landroid/widget/TextView;

    return-object p0
.end method

.method private c2aCL4()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->serviceType:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;->sendSmsDpa(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->serviceType:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;->sendSmsDpa(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private checkPermission()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    new-array v1, v0, [Ljava/lang/String;

    const/4 v2, 0x0

    const-string v3, "DDeh0"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v4, 0x1

    const-string v5, "DDehL"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v1, v4

    invoke-static {p0, v1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v6, 0x7f11003c

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "DDeht"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v6, "DDehx"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-virtual {v1, v6}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    new-array v0, v0, [Ljava/lang/String;

    aput-object v3, v0, v2

    aput-object v5, v0, v4

    const/16 v2, 0x2b67

    invoke-virtual {p0, v2, v0, v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->requestPermission(I[Ljava/lang/String;Ljava/lang/String;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    :goto_1
    return-void
.end method

.method private dFHgq9()V
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_resend_code:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_resend_code:Landroid/widget/TextView;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v2, 0x7f050027

    invoke-virtual {v1, v2}, Landroid/content/res/Resources;->getColor(I)I

    move-result v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setTextColor(I)V

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;

    const-wide/32 v4, 0xea60

    const-wide/16 v6, 0x3e8

    move-object v2, v0

    move-object v3, p0

    invoke-direct/range {v2 .. v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;JJ)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->start()Landroid/os/CountDownTimer;

    return-void
.end method

.method private epsuX9()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f0700e0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackgroundResource(I)V

    const v0, 0x7f09062f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_send_message:Landroid/widget/TextView;

    const v0, 0x7f090628

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_resend_code:Landroid/widget/TextView;

    const v0, 0x7f0903c1

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone_code:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const-string v1, "DDehA"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeh6"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const v3, 0x7f11027a

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_send_message:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_send_message:Landroid/widget/TextView;

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-direct {v4}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v3}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getString(I)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v4, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v3

    invoke-virtual {v3, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v2, v3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v2

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :goto_1
    return-void
.end method

.method private gotoNext(Ljava/lang/Class;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    invoke-direct {v0, p0, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    new-instance p1, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;-><init>()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    invoke-virtual {p1, v1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->setMobile(Ljava/lang/String;)V

    const-string v1, "DDeh2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->startActivity(Landroid/content/Intent;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDehT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    const-string v1, "DDehY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    const-string v1, "DDehE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->serviceType:Ljava/lang/String;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->dpaOtpAsYesModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->dpaOtpAsYesModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;->setDpaOtpAsYesListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2$sh9Ct4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->setVerifiCodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8$riN7r8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->tv_resend_code:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->btnNext:Landroid/widget/TextView;

    const v1, 0x7f0700e2

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setBackgroundResource(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone_code:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->setOnInputListener(LvUK9P3/vj/teUXU7/daLbx7/niLDX5$tAnt95;)V

    return-void
.end method

.method private q9Hg55()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->start()Landroid/os/CountDownTimer;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->c2aCL4()V

    return-void
.end method

.method private registerContentObserver()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->mHandler:LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;

    invoke-direct {v0, p0, v1}, LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;-><init>(Landroid/content/Context;Landroid/os/Handler;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->mObserver:LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

    const-string v0, "DDeh5"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const/4 v2, 0x1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->mObserver:LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

    invoke-virtual {v1, v0, v2, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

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

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone_code:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->getPhoneCode()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->codeVerify(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone_code:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->getPhoneCode()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v0, v2, v3, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->codeVerify(Ljava/lang/String;Ljava/lang/String;I)V

    :goto_1
    return-void
.end method

.method public cliAM3()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->dpaOtpAsYesModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;->dpaOtpAsYes(Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->dpaOtpAsYesModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/c8lUj2;->dpaOtpAsYes(Ljava/lang/String;)V

    :goto_1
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

.method public dpaOtpAsYesSuccessful(Ljava/lang/Object;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeh9"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDehr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDehX"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDehH"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-DPAVerifyCodeActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->q9Hg55()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->epsuX9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->dFHgq9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->lNRRb5()V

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
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onDestroy()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->cancel()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60$klBaL7;->onFinish()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onPause()V

    return-void
.end method

.method protected onRestart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onRestart()V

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
    const v0, 0x7f0c00bb

    return v0
.end method

.method public verifyCodeError(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;->phone_code:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->clear()V

    return-void
.end method
