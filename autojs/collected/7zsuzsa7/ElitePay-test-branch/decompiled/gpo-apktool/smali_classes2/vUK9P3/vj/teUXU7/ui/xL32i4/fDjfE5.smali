.class public LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;
.super LvUK9P3/vj/teUXU7/goLTf9/tJlY52;

# interfaces
.implements LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;


# instance fields
.field private changePinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

.field private from:Ljava/lang/String;

.field private hasSet:Z

.field iv:Ljavax/crypto/spec/IvParameterSpec;

.field ivStr:Ljava/lang/String;

.field private newPwd:Ljava/lang/String;

.field private oldPwd:Ljava/lang/String;

.field private pin:Ljava/lang/String;

.field private pinSave:Ljava/lang/String;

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;-><init>()V

    const/4 v0, 0x0

    iput-boolean v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->hasSet:Z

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
    const-string v0, "DDeYC"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->oldPwd:Ljava/lang/String;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->newPwd:Ljava/lang/String;

    const/4 v1, 0x0

    iput-boolean v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->hasSet:Z

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->cleanPin()V

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object v1, v1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->tipSetPwd:Landroid/widget/TextView;

    invoke-virtual {v1, v0}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeY3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->from:Ljava/lang/String;

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeYQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->pin:Ljava/lang/String;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->changePinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast v0, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object v0, v0, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->setOnInputListener(LvUK9P3/vj/teUXU7/daLbx7/n9nG84$tAnt95;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->changePinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->setChangePinListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57$cdDtC4;)V

    return-void
.end method

.method private phlXg1()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/qc4NO9;->jAh1L4()LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/hs49F6;->getUserBbDao()LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->queryBuilder()Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    sget-object v1, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0$fHqvG2;->Phone:Lorg/greenrobot/greendao/Property;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v2

    invoke-virtual {v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getMobile()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Lorg/greenrobot/greendao/Property;->eq(Ljava/lang/Object;)Lorg/greenrobot/greendao/query/WhereCondition;

    move-result-object v1

    const/4 v2, 0x0

    new-array v2, v2, [Lorg/greenrobot/greendao/query/WhereCondition;

    invoke-virtual {v0, v1, v2}, Lorg/greenrobot/greendao/query/QueryBuilder;->where(Lorg/greenrobot/greendao/query/WhereCondition;[Lorg/greenrobot/greendao/query/WhereCondition;)Lorg/greenrobot/greendao/query/QueryBuilder;

    move-result-object v0

    invoke-virtual {v0}, Lorg/greenrobot/greendao/query/QueryBuilder;->unique()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    return-void
.end method

.method private setTitle()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeYF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->from:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    const v0, 0x7f11026f

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->setPinTitle(Ljava/lang/String;)V

    const v0, 0x7f110221

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->getString(I)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->setPinTip(Ljava/lang/String;)V

    :cond_1
    return-void
.end method


# virtual methods
.method public changePinFail()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/wxBZo9;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->startActivity(Landroid/content/Intent;)V

    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->finish()V

    return-void
.end method

.method public changePinSuccrss(Ljava/lang/Object;)V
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
    const-string v0, "DDeYP"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    :try_start_0
    new-instance v1, Lorg/json/JSONObject;

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-direct {v1, p1}, Lorg/json/JSONObject;-><init>(Ljava/lang/String;)V

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const-string v2, "Success"

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->pinSave:Ljava/lang/String;

    invoke-static {v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPin(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {p1, v2}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->update(Ljava/lang/Object;)V

    new-instance p1, Landroid/content/Intent;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;

    invoke-direct {p1, p0, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->startActivity(Landroid/content/Intent;)V

    :cond_1
    const-string p1, "processed"

    invoke-virtual {v1, p1}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    const/4 v2, 0x0

    invoke-static {v2}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v2

    invoke-virtual {p1, v2}, Ljava/lang/Object;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->clean()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->tipSetPwd:Landroid/widget/TextView;

    const v2, 0x7f110249

    invoke-virtual {p1, v2}, Landroid/widget/TextView;->setText(I)V

    invoke-virtual {v1, v0}, Lorg/json/JSONObject;->get(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->sF5qg6(Ljava/lang/String;)V
    :try_end_0
    .catch Lorg/json/JSONException; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_1

    :catch_0
    move-exception p1

    invoke-virtual {p1}, Lorg/json/JSONException;->printStackTrace()V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->pinSave:Ljava/lang/String;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/d9Ml32;->ebKRS7(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;->setPin(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userBbDao:LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->userDB:LvUK9P3/vj/teUXU7/jVIPX5/uGmoy8/tIQ3p8;

    invoke-virtual {p1, v0}, LvUK9P3/vj/teUXU7/jVIPX5/h8CzS0;->update(Ljava/lang/Object;)V

    new-instance p1, Landroid/content/Intent;

    const-class v0, LvUK9P3/vj/teUXU7/ui/xL32i4/lTmNm4;

    invoke-direct {p1, p0, v0}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->startActivity(Landroid/content/Intent;)V

    :cond_2
    :goto_1
    return-void
.end method

.method public dispatchTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->wJ8xt1(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->dispatchTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    invoke-static {p0, p1}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->opRe27(Landroid/app/Activity;Landroid/os/Bundle;)V

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onCreate(Landroid/os/Bundle;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->setTitle()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->phlXg1()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->lNRRb5()V

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getInstance()LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;

    const-string p1, "DDeYB"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/vj/teUXU7/qHTYW2/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->ivStr:Ljava/lang/String;

    new-instance p1, Ljavax/crypto/spec/IvParameterSpec;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->ivStr:Ljava/lang/String;

    const/4 v1, 0x0

    invoke-static {v0, v1}, Landroid/util/Base64;->decode(Ljava/lang/String;I)[B

    move-result-object v0

    invoke-direct {p1, v0}, Ljavax/crypto/spec/IvParameterSpec;-><init>([B)V

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->iv:Ljavax/crypto/spec/IvParameterSpec;

    return-void
.end method

.method public onDestroy()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->bOR6l3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onDestroy()V

    return-void
.end method

.method public onInput()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onPause()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->sOWpc8(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onPause()V

    return-void
.end method

.method public onResume()V
    .locals 0

    invoke-static/range {p0 .. p0}, Lucu082/bbvhp7/ptVfJ6/yUUEw2;->cCriL3(Landroid/app/Activity;)V

    invoke-super/range {p0 .. p0}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onResume()V

    return-void
.end method

.method public onSucess(Ljava/lang/String;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->hasSet:Z

    if-nez p1, :cond_1

    const/4 p1, 0x1

    iput-boolean p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->hasSet:Z

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->getPin()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->oldPwd:Ljava/lang/String;

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->tipSetPwd:Landroid/widget/TextView;

    const v0, 0x7f11023c

    invoke-virtual {p1, v0}, Landroid/widget/TextView;->setText(I)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->cleanPin()V

    goto :goto_1

    :cond_1
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->mBinding:Landroidx/databinding/ViewDataBinding;

    check-cast p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;

    iget-object p1, p1, LvUK9P3/vj/teUXU7/yU6WQ2/x72Xl5;->pinSet:LvUK9P3/vj/teUXU7/daLbx7/n9nG84;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/daLbx7/n9nG84;->getPin()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->newPwd:Ljava/lang/String;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->oldPwd:Ljava/lang/String;

    if-eqz v0, :cond_2

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->changePinModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->pin:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->newPwd:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/nEiy57;->changePin(Ljava/lang/String;Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->newPwd:Ljava/lang/String;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->pinSave:Ljava/lang/String;

    goto :goto_1

    :cond_2
    const p1, 0x7f1102fa

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->sF5qg6(Ljava/lang/String;)V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/fDjfE5;->clean()V

    :goto_1
    return-void
.end method

.method public onTouchEvent(Landroid/view/MotionEvent;)Z
    .locals 1

    invoke-static {p1}, Lucu082/yVE3a9/jcUT21;->dBRgU4(Landroid/view/MotionEvent;)Z

    move-result v0

    if-nez v0, :cond_0

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/goLTf9/tJlY52;->onTouchEvent(Landroid/view/MotionEvent;)Z

    move-result v0

    :cond_0
    return v0
.end method
