.class public LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# instance fields
.field private fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

.field private loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

.field private permissions:[Ljava/lang/String;

.field private phoneList:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/jIvgB1;",
            ">;"
        }
    .end annotation
.end field


# direct methods
.method public constructor <init>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;-><init>()V

    const/4 v0, 0x7

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "DDemg"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x1

    const-string v2, "DDemd"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x2

    const-string v2, "DDema"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x3

    const-string v2, "DDemS"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x4

    const-string v2, "DDemu"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x5

    const-string v2, "DDemc"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    const/4 v1, 0x6

    const-string v2, "DDemO"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->permissions:[Ljava/lang/String;

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$2;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)Ljava/util/List;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->phoneList:Ljava/util/List;

    return-object p0
.end method

.method private checkPermission()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->permissions:[Ljava/lang/String;

    invoke-static {p0, v0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->gotoLogin()V

    goto :goto_1

    :cond_1
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    const v1, 0x7f11003c

    invoke-virtual {v0, v1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object v0

    new-instance v1, Ljava/lang/StringBuilder;

    const-string v2, "DDemo"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "DDemi"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    const/16 v1, 0x2b67

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->permissions:[Ljava/lang/String;

    invoke-virtual {p0, v1, v2, v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->requestPermission(I[Ljava/lang/String;Ljava/lang/String;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V

    :goto_1
    return-void
.end method

.method private gotoLogin()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/Timer;

    invoke-direct {v0}, Ljava/util/Timer;-><init>()V

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;)V

    const-wide/16 v2, 0x7d0

    invoke-virtual {v0, v1, v2, v3}, Ljava/util/Timer;->schedule(Ljava/util/TimerTask;J)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDemC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-static {}, LvUK9P3/vj/teUXU7/zQOAa7/by9tw4;->q0oDv8()V

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getLoginPhoneNumDao()LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->loginPhoneNumDao:LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/la5PU0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/QueryBuilder;->list()Ljava/util/List;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->phoneList:Ljava/util/List;

    :goto_1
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

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->callback(LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->build()LvUK9P3/vj/teUXU7/tmvF38/waBnv4;

    return-void
.end method


# virtual methods
.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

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
    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onCreate(Landroid/os/Bundle;)V

    const p1, 0x7f0c00c1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->setContentView(I)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->initIntent()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->checkPermission()V

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onDestroy()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->gotoLogin()V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->gotoLogin()V

    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onPause()V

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
    invoke-super {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onRestart()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/WelcomeActivity;->checkPermission()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onResume()V

    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
