.class public LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;
.super LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1<",
        "LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;",
        ">;"
    }
.end annotation


# instance fields
.field private fingerSwitchModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zpyzQ9;

.field private fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

.field private flag:Z

.field private mPhone:Ljava/lang/String;

.field private userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

.field private userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;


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

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$4;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->initPingerprint()V

    return-void
.end method

.method static synthetic access$100(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->showDialog()V

    return-void
.end method

.method static synthetic access$1000(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$1100(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$1200(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$200(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$300(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->flag:Z

    return p0
.end method

.method static synthetic access$302(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;Z)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->flag:Z

    return p1
.end method

.method static synthetic access$400(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    return-object p0
.end method

.method static synthetic access$500(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    return-object p0
.end method

.method static synthetic access$600(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;IZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->iaMqJ0(IZ)V

    return-void
.end method

.method static synthetic access$700(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p0
.end method

.method static synthetic access$802(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    return-object p1
.end method

.method static synthetic access$900(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)Landroid/content/Context;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mContext:Landroid/content/Context;

    return-object p0
.end method

.method private iaMqJ0(IZ)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getString(I)Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->sF5qg6(Ljava/lang/String;Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setFinger(Z)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    iget-object p2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {p1, p2}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->update(Ljava/lang/Object;)V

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

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->fingerprintCallback:LvUK9P3/vj/teUXU7/tmvF38/zspRb4;

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->callback(LvUK9P3/vj/teUXU7/tmvF38/zspRb4;)LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/tmvF38/waBnv4$cEE2p5;->build()LvUK9P3/vj/teUXU7/tmvF38/waBnv4;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->back:Landroid/widget/ImageView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$1;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V

    invoke-virtual {v0, v1}, Landroid/widget/ImageView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$2;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V

    invoke-virtual {v0, v1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOnStateChangedListener(LvUK9P3/vj/teUXU7/daLbx7/sbpSU3$h9TAv3;)V

    return-void
.end method

.method private showDialog()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    const v1, 0x7f1102db

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getString(I)Ljava/lang/String;

    move-result-object v1

    new-instance v2, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;

    invoke-direct {v2, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43$3;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;)V

    const/4 v3, 0x7

    invoke-direct {v0, p0, v3, v1, v2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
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

.method protected getLayoutId()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const v0, 0x7f0c00a3

    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 4

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeyW"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->getBooleanExtra(Ljava/lang/String;Z)Z

    move-result v0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->flag:Z

    invoke-super {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/sz3kN1;->onCreate(Landroid/os/Bundle;)V

    const/4 p1, 0x1

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getUserBbDao()LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDBDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    sget-object v1, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0$fHqvG2;->Phone:Lorg/greenrobot/greendao/Property;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v3

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v1, v3}, Lorg/greenrobot/greendao/Property;->eq(Ljava/lang/Object;)Lorg/greenrobot/greendao/query/WhereCondition;

    move-result-object v1

    new-array v3, v2, [Lorg/greenrobot/greendao/query/WhereCondition;

    invoke-virtual {v0, v1, v3}, Lorg/greenrobot/greendao/query/QueryBuilder;->where(Lorg/greenrobot/greendao/query/WhereCondition;[Lorg/greenrobot/greendao/query/WhereCondition;)Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/QueryBuilder;->unique()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mPhone:Ljava/lang/String;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zpyzQ9;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zpyzQ9;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->fingerSwitchModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zpyzQ9;

    iget-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->flag:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    invoke-virtual {v0, p1}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/lYCyG4;->switchView:LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;

    invoke-virtual {p1, v2}, LvUK9P3/vj/teUXU7/daLbx7/sbpSU3;->setOpened(Z)V

    :goto_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/rvQe43;->lNRRb5()V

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
