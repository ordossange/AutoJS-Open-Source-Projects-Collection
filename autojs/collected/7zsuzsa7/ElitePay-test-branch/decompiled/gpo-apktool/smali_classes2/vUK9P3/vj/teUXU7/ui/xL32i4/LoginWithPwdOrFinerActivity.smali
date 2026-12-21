.class public LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;
.implements Landroid/view/View$OnClickListener;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6$osW8p4;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5$rpI1U0;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;",
        ">;",
        "LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;",
        "Landroid/view/View$OnClickListener;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6$osW8p4;",
        "LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5$rpI1U0;"
    }
.end annotation


# instance fields
.field private dismissFinger:Z

.field private failTime:I

.field private fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

.field private isCheckingMaintenance:Z

.field private isFistShow:Z

.field iv:Ljavax/crypto/spec/IvParameterSpec;

.field ivStr:Ljava/lang/String;

.field private loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

.field private loginPwdModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

.field private mPhone:Ljava/lang/String;

.field private map:Ljava/util/HashMap;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/HashMap<",
            "Ljava/lang/String;",
            "Ljava/lang/Boolean;",
            ">;"
        }
    .end annotation
.end field

.field private phoneLoginFlag:Z

.field private pin:Ljava/lang/String;

.field private userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

.field private userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

.field private verifyPhoneIsRegisterModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;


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

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->failTime:I

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$002(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginPwdModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

    return-object p0
.end method

.method static synthetic access$402(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p1
.end method

.method static synthetic access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$800(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method private accountIsNor(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
    .locals 3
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
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const/4 v1, 0x0

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DDeyU"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getMobile()Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    invoke-static {v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->dxMlo6(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->savePhone(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getType()Ljava/lang/String;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->goToMain(Ljava/lang/String;)V

    return-void
.end method

.method private activeAgain()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v8, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const v0, 0x7f11008f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v5

    const v0, 0x7f1100fd

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object v6

    new-instance v7, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda0;

    invoke-direct {v7, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda0;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)V

    const/16 v2, 0xb

    const-string v3, "DDeyf"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const-string v4, "DDeyG"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    move-object v0, v8

    invoke-direct/range {v0 .. v7}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v8, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method private clear()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->safePin:LvUK9P3/vj/teUXU7/daLbx7/iBwP63;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/iBwP63;->delete(I)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->keyboard:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->clear()V

    return-void
.end method

.method private goToAmla(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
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
    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->dxMlo6(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->savePhone(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getLastAMLAPermitValidityDate()Ljava/lang/String;

    move-result-object p1

    if-nez p1, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/oifcQ2;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/b0DWB4;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    :goto_1
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private goToMain(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeyZ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string v0, "DDeyz"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    goto :goto_1

    :cond_1
    const-string v0, "DDeyh"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/dAbvp2;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    goto :goto_2

    :cond_2
    :goto_1
    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/cTtd05;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    :cond_3
    :goto_2
    return-void
.end method

.method private goToMaintenance()V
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

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private goToPhoneVerify()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDeyp"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->put(Ljava/lang/String;Ljava/lang/Object;)V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeyy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private gotoStatus(Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p2}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->dxMlo6(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/nT3nJ0;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeyl"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string p1, "DDeyq"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getApplicationTDReason()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    new-instance p1, Ljava/lang/StringBuilder;

    invoke-direct {p1}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p2}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getId()I

    move-result p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string p2, "DDeyV"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    const-string p2, "DDeyv"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {v0, p2, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private initDao()V
    .locals 1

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

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getUserBbDao()LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    return-void
.end method

.method private initEvent()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->keyboard:LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/aVEjs6;->setKeyboardListener(LvUK9P3/vj/teUXU7/daLbx7/aVEjs6$umjjm0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->forgetPin:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->fingerprint:Landroid/widget/ImageView;

    invoke-virtual {v0, p0}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->changNumber:Landroid/widget/TextView;

    invoke-virtual {v0, p0}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeyM"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    const-string v1, "DDeyk"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->dismissFinger:Z

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    const-string v0, "DDeyg"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p0, v0, v1, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->sF5qg6(Ljava/lang/String;ZZ)V

    :cond_1
    return-void
.end method

.method private initModel()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginPwdModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->verifyPhoneIsRegisterModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginPwdModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;->setCreatePinListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6$osW8p4;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->verifyPhoneIsRegisterModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;->setCheckPhoneStatusListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5$rpI1U0;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->verifyPhoneIsRegisterModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;->verifyPhoneIsRegister(Ljava/lang/String;)V

    const/4 v0, 0x1

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isCheckingMaintenance:Z

    return-void
.end method

.method private initPingerprint()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;-><init>(Landroid/app/Activity;)V

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->enableAndroidP(Z)LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->callback(LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->build()LvUK9P3/vj/teUXU7/tmvF38/waBnv4;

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

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPhone(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPin(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {v1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->insert(Ljava/lang/Object;)J

    return-void
.end method

.method private isFistLogin(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;Ljava/lang/String;)V
    .locals 4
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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/QueryBuilder;->list()Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    const/4 v2, 0x1

    if-eqz v1, :cond_2

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iget-object v3, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->getPhone()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v3, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->phoneLoginFlag:Z

    goto :goto_1

    :cond_2
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->phoneLoginFlag:Z

    if-eqz v0, :cond_3

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isFistShow:Z

    goto :goto_2

    :cond_3
    iput-boolean v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isFistShow:Z

    :goto_2
    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isFistShow:Z

    if-eqz v0, :cond_4

    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginTipTrial(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;Ljava/lang/String;)V

    goto :goto_3

    :cond_4
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->accountIsNor(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    :goto_3
    return-void
.end method

.method private loginTipTrial(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;Ljava/lang/String;)V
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
    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getMobile()Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p2, v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putStringValue(Ljava/lang/String;Ljava/lang/String;)V

    invoke-static {p1}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->dxMlo6(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->savePhone(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const/4 p2, 0x0

    invoke-static {p2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object p2

    const-string v0, "DDeyd"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0, p2}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putBooleanValue(Ljava/lang/String;Ljava/lang/Boolean;)V

    new-instance p1, Landroid/content/Intent;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/pVQ229;

    invoke-direct {p1, p2, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private notActive(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/ppCEX4;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeya"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getFirstName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeyS"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getLastName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeyu"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getMiddleName()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeyc"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getStoreName()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, v1, p1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method private retailer(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
    .locals 3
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
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getApplicationTDStatus()Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeyO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_2

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getVerificationEcpayStatus()Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "DDeyo"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isFistLogin(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    const-string v0, "DDeyi"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isFistLogin(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    const-string v1, "DDeyC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_3

    invoke-direct {p0, v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->gotoStatus(Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    goto :goto_1

    :cond_3
    const-string v1, "DDey3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    invoke-direct {p0, v0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->gotoStatus(Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    :cond_4
    :goto_1
    return-void
.end method

.method private savePhone(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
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
    new-instance p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;

    invoke-direct {p1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;-><init>()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;->setPhone(Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;->insertOrReplace(Ljava/lang/Object;)J

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->loadAll()Ljava/util/List;

    move-result-object p1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->savefinger(Ljava/util/List;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->loadAll()Ljava/util/List;

    return-void
.end method

.method private savefinger(Ljava/util/List;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;",
            ">;)V"
        }
    .end annotation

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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPin(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->update(Ljava/lang/Object;)V

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->inserUser()V

    :goto_1
    return-void
.end method


# virtual methods
.method public checkPhoneStatus(LvUK9P3/vj/teUXU7/uGmoy8/jSiQf1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isCheckingMaintenance:Z

    if-nez p1, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->goToPhoneVerify()V

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isCheckingMaintenance:Z

    return-void
.end method

.method public delete(Ljava/lang/String;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->safePin:LvUK9P3/vj/teUXU7/daLbx7/iBwP63;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/iBwP63;->delete(I)V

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
    const v0, 0x7f0c007b

    return v0
.end method

.method public input(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->safePin:LvUK9P3/vj/teUXU7/daLbx7/iBwP63;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/iBwP63;->input(I)V

    return-void
.end method

.method public inputComlite(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    const-string v1, "DDeyQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getValue(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v1, v0}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/mQXRs1;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_1
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->pin:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->loginPwdModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    const/4 v2, 0x1

    invoke-virtual {v0, v1, p1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/wNvlP6;->loginByPwd(Ljava/lang/String;Ljava/lang/String;I)V

    return-void
.end method

.method synthetic lambda$activeAgain$0$com-vj-gcashperaoutlet-ui-activity-LoginWithPwdOrFinerActivity(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900a9

    if-eq p1, v0, :cond_2

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    new-instance p1, Landroid/content/Intent;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    const-class v1, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginActivity;

    invoke-direct {p1, v0, v1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeyF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_1
    return-void
.end method

.method synthetic lambda$pwdMistake$1$com-vj-gcashperaoutlet-ui-activity-LoginWithPwdOrFinerActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900cd

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->goToPhoneVerify()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    :goto_1
    return-void
.end method

.method public loginByPwd(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V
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
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getAmlaValidityPeriodDays()I

    move-result v0

    if-gez v0, :cond_1

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->goToAmla(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    return-void

    :cond_1
    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->isActivated()Z

    move-result v0

    if-nez v0, :cond_2

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->notActive(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    return-void

    :cond_2
    const-string v0, "DDeyP"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getStatus()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_3

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->activeAgain()V

    return-void

    :cond_3
    const-string v0, "DDeyB"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;->getType()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_4

    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->retailer(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    goto :goto_1

    :cond_4
    invoke-direct {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->accountIsNor(LvUK9P3/vj/teUXU7/uGmoy8/xF5cn8;)V

    :goto_1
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

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void
.end method

.method public newDevice(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isCheckingMaintenance:Z

    if-nez p1, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->goToPhoneVerify()V

    :cond_1
    const/4 p1, 0x0

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->isCheckingMaintenance:Z

    return-void
.end method

.method public onClick(Landroid/view/View;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/view/View;->getId()I

    move-result p1

    const v0, 0x7f0900bb

    if-eq p1, v0, :cond_6

    const v0, 0x7f09016a

    if-eq p1, v0, :cond_2

    const v0, 0x7f090178

    if-eq p1, v0, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->verifyPhoneIsRegisterModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vA3qG5;->verifyPhoneIsRegister(Ljava/lang/String;)V

    goto :goto_1

    :cond_2
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mContext:Landroid/content/Context;

    invoke-static {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->from(Landroid/content/Context;)Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;

    move-result-object p1

    invoke-virtual {p1}, Landroidx/core/hardware/fingerprint/FingerprintManagerCompat;->isHardwareDetected()Z

    move-result p1

    const/4 v0, 0x1

    if-eqz p1, :cond_5

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    const v1, 0x7f1100ce

    if-eqz p1, :cond_4

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->getFinger()Z

    move-result p1

    if-eqz p1, :cond_3

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->initPingerprint()V

    goto :goto_1

    :cond_3
    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->sF5qg6(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_4
    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->sF5qg6(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_5
    const p1, 0x7f110050

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->sF5qg6(Ljava/lang/String;Z)V

    goto :goto_1

    :cond_6
    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginActivity;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeyj"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    :goto_1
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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->initIntent()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/waMxA9;->tvPhone:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->initDao()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->initEvent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->initModel()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object p1

    sget-object v0, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0$fHqvG2;->Phone:Lorg/greenrobot/greendao/Property;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {v0, v1}, Lorg/greenrobot/greendao/Property;->eq(Ljava/lang/Object;)Lorg/greenrobot/greendao/query/WhereCondition;

    move-result-object v0

    const/4 v1, 0x0

    new-array v2, v1, [Lorg/greenrobot/greendao/query/WhereCondition;

    invoke-virtual {p1, v0, v2}, Lorg/greenrobot/greendao/query/QueryBuilder;->where(Lorg/greenrobot/greendao/query/WhereCondition;[Lorg/greenrobot/greendao/query/WhereCondition;)Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object p1

    invoke-virtual {p1}, Lorg/greenrobot/greendao/query/QueryBuilder;->unique()Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->getFinger()Z

    move-result p1

    if-eqz p1, :cond_1

    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->dismissFinger:Z

    if-nez p1, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->initPingerprint()V

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string p1, "DDeyb"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->ivStr:Ljava/lang/String;

    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->ivStr:Ljava/lang/String;

    invoke-static {v0, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v0

    invoke-direct {p1, v0}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->iv:Ljavax/crypto/spec/IvParameterSpec;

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

.method protected onRestart()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onRestart()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->clear()V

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

.method public pwdMistake(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->clear()V

    const-string v0, "DDeyN"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->goToMaintenance()V

    return-void

    :cond_1
    const-string v0, "DDels"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_2

    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/wOft82;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v0, "DDeln"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mPhone:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v0, "DDelD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, 0x1

    invoke-virtual {p1, v0, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->startActivity(Landroid/content/Intent;)V

    return-void

    :cond_2
    const-string v0, "DDel7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_3

    new-instance p1, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda1;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity$$ExternalSyntheticLambda1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;)V

    const/16 v1, 0xa

    const-string v2, "DDel8"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p1, p0, v1, v2, v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/LoginWithPwdOrFinerActivity;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    :cond_3
    return-void
.end method
