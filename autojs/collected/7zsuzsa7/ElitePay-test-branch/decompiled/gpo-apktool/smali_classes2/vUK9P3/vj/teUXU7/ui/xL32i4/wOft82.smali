.class public LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/daLbx7/niLDX5$tAnt95;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8$riN7r8;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805$vk9OV2;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4$u4Hfk6;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;
    }
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;",
        ">;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/daLbx7/niLDX5$tAnt95;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8$riN7r8;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805$vk9OV2;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4$u4Hfk6;"
    }
.end annotation


# static fields
.field public static final MSG_RECEIVED_CODE:I = 0x1


# instance fields
.field private isNewDevice:Z

.field private isOnCooldown:Z

.field private language:Ljava/lang/String;

.field private mHandler:Landroid/os/Handler;

.field private mObserver:LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

.field private phone:Ljava/lang/String;

.field private resetPinVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

.field private restPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;

.field private sendVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

.field private timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

.field private type:Ljava/lang/String;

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
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;-><init>()V

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mHandler:Landroid/os/Handler;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isOnCooldown:Z

    return p0
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isOnCooldown:Z

    return p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->resetPinVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isNewDevice:Z

    return p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    return-object p0
.end method

.method private bbzUF9(Ljava/lang/String;Ljava/lang/String;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->phoneCode:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->clear()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->errorTip:Landroid/widget/TextView;

    invoke-virtual {v0, p2}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p2, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object p2, p2, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->errorTip:Landroid/widget/TextView;

    const/4 v0, 0x0

    invoke-virtual {p2, v0}, Landroid/widget/TextView;->setVisibility(I)V

    const-string p2, "DDeDF"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p2

    if-nez p2, :cond_1

    const-string p2, "DDeDP"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    :cond_1
    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isOnCooldown:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;->cancel()V

    new-instance p1, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    const-wide/32 v2, 0x493e0

    const-wide/16 v4, 0x3e8

    move-object v0, p1

    move-object v1, p0

    invoke-direct/range {v0 .. v5}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;JJ)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;->start()Landroid/os/CountDownTimer;

    :cond_2
    return-void
.end method

.method private center()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/LinearLayout$LayoutParams;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->rl:Landroid/widget/RelativeLayout;

    invoke-virtual {v1}, Landroid/widget/RelativeLayout;->getLayoutParams()Landroid/view/ViewGroup$LayoutParams;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/widget/LinearLayout$LayoutParams;-><init>(Landroid/view/ViewGroup$LayoutParams;)V

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->kUbQv2(Landroid/content/Context;)I

    move-result v1

    iput v1, v0, Landroid/widget/LinearLayout$LayoutParams;->topMargin:I

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->rl:Landroid/widget/RelativeLayout;

    invoke-virtual {v1, v0}, Landroid/widget/RelativeLayout;->setLayoutParams(Landroid/view/ViewGroup$LayoutParams;)V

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

    const-string v3, "DDeDi"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v1, v2

    const/4 v4, 0x1

    const-string v5, "DDeDC"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v1, v4

    invoke-static {p0, v1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result v1

    if-eqz v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getResources()Landroid/content/res/Resources;

    move-result-object v1

    const v6, 0x7f11003c

    invoke-virtual {v1, v6}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v6, Ljava/lang/StringBuilder;

    const-string v7, "DDeD3"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v6, v7}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v6, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v6, "DDeDQ"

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

    invoke-virtual {p0, v2, v0, v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->requestPermission(I[Ljava/lang/String;Ljava/lang/String;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    :goto_1
    return-void
.end method

.method private dFHgq9()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;->cancel()V

    :cond_1
    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    const-wide/32 v3, 0xea60

    const-wide/16 v5, 0x3e8

    move-object v1, v0

    move-object v2, p0

    invoke-direct/range {v1 .. v6}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;JJ)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;->start()Landroid/os/CountDownTimer;

    return-void
.end method

.method private ddly53()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeDB"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v1

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isNewDevice:Z

    const-string v1, "DDeDj"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    const-string v1, "DDeDb"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->type:Ljava/lang/String;

    const-string v1, "DDeDN"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->language:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->tipPhone:Landroid/widget/TextView;

    new-instance v1, Ljava/lang/StringBuilder;

    invoke-direct {v1}, Ljava/lang/StringBuilder;-><init>()V

    const v2, 0x7f110253

    invoke-virtual {p0, v2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getString(I)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDe7s"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDe7n"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method private df6jx7()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDe78"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->restPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getType()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;->resetPin(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->sendVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->df6jx7(Ljava/lang/String;)V

    :goto_1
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
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getType()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe7D"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->tipVerifyPhone:Landroid/widget/TextView;

    const v1, 0x7f1100a6

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_1
    return-void
.end method

.method private hirg46()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDeDc"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_1

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isNewDevice:Z

    if-nez v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/xVTig1;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeDO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeDo"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->language:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->startActivity(Landroid/content/Intent;)V

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->finish()V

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->resetPinVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->sendVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->restPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->restPinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805;->setRestPinListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/jQh805$vk9OV2;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->sendVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04;->setSendVerifiCodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/djVO04$pNaRs4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->back:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->phoneCode:LvUK9P3/vj/teUXU7/daLbx7/niLDX5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/niLDX5;->setOnInputListener(LvUK9P3/vj/teUXU7/daLbx7/niLDX5$tAnt95;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->submit:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->setVerifiCodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8$riN7r8;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->resetPinVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;->setResetPinVerifyCodeListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4$u4Hfk6;)V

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

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mHandler:Landroid/os/Handler;

    invoke-direct {v0, p0, v1}, LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;-><init>(Landroid/content/Context;Landroid/os/Handler;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mObserver:LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

    const-string v0, "DDe77"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Landroid/net/Uri;->parse(Ljava/lang/String;)Landroid/net/Uri;

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getContentResolver()Landroid/content/ContentResolver;

    move-result-object v1

    const/4 v2, 0x1

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mObserver:LvUK9P3/vj/teUXU7/qHTYW2/p9rlf7;

    invoke-virtual {v1, v0, v2, v3}, Landroid/content/ContentResolver;->registerContentObserver(Landroid/net/Uri;ZLandroid/database/ContentObserver;)V

    return-void
.end method


# virtual methods
.method public cliAM3()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->setMobile(Ljava/lang/String;)V

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isNewDevice:Z

    if-eqz v0, :cond_1

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDe7L"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->startActivity(Landroid/content/Intent;)V

    goto :goto_1

    :cond_1
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/nTZef3;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->startActivity(Landroid/content/Intent;)V

    :goto_1
    return-void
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
    const v0, 0x7f0c00bc

    return v0
.end method

.method public goToMaintenance()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/i8nGE1;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public maintenanceActivated()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/i8nGE1;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const/high16 v1, 0x10000000

    invoke-virtual {v0, v1}, Landroid/content/Intent;->addFlags(I)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public onBackPressed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onBackPressed()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->hirg46()V

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f09007e

    if-eq p1, v0, :cond_2

    const v0, 0x7f0904ea

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->df6jx7()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->errorTip:Landroid/widget/TextView;

    const/16 v0, 0x8

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setVisibility(I)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->dFHgq9()V

    goto :goto_1

    :cond_2
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->hirg46()V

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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->ddly53()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->dFHgq9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->df6jx7()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->lNRRb5()V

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

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;->cancel()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82$klBaL7;->onFinish()V

    return-void
.end method

.method public varargs onEasyPermissionDenied(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onEasyPermissionDenied(I[Ljava/lang/String;)V

    return-void
.end method

.method public varargs onEasyPermissionGranted(I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    return-void
.end method

.method public onInput()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->errorTip:Landroid/widget/TextView;

    const/4 v1, 0x4

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    return-void
.end method

.method protected onPause()V
    .locals 1

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onPause()V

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
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onRestart()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onResume()V

    return-void
.end method

.method public onSucess(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isOnCooldown:Z

    const/4 v1, 0x0

    if-nez v0, :cond_3

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v2, "DDe7e"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getString(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v2, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->resetPinVerifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/hW0zn4;->resetPinVerify(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->isNewDevice:Z

    if-eqz v0, :cond_2

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, p1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->codeVerify(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    :cond_2
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->verifyCodeModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v0, v2, p1, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/d2WMK8;->codeVerify(Ljava/lang/String;Ljava/lang/String;I)V

    goto :goto_1

    :cond_3
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->errorTip:Landroid/widget/TextView;

    invoke-virtual {p1, v1}, Landroid/widget/TextView;->setVisibility(I)V

    :goto_1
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

.method public resetPinVerifyCodeFail(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->bbzUF9(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public resetPinVerifyCodeSuccessful()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->setMobile(Ljava/lang/String;)V

    new-instance v0, Landroid/content/Intent;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/emTZ33;

    invoke-direct {v0, p0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public restPinFail(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->bbzUF9(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public restPinSuccrss(LvUK9P3/vj/teUXU7/uGmoy8/hiUKb4;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f110306

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getString(I)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->sF5qg6(Ljava/lang/String;Z)V

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDe7m"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/hiUKb4;->getAuthorization()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    return-void
.end method

.method public sendVerifyCode(LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDe7I"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDe70"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;->getCode()Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->sF5qg6(Ljava/lang/String;ZZ)V

    :cond_1
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/kuKsB1;->isRequiredTDCodeVerification()Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/gU6AV4;->tipPhone:Landroid/widget/TextView;

    const v0, 0x7f11020e

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    :cond_2
    return-void
.end method

.method public sendVerifyCodeFail(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->bbzUF9(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method

.method public verifyCodeError(Ljava/lang/String;Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;->bbzUF9(Ljava/lang/String;Ljava/lang/String;)V

    return-void
.end method
