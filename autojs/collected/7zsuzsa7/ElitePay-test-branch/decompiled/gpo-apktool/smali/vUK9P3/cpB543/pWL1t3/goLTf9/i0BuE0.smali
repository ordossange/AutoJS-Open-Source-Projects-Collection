.class public abstract LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;
.super Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;

# interfaces
.implements LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;
.implements LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;
    }
.end annotation


# static fields
.field private static final DIALOG_COOLDOWN_MS:J = 0x1388L

.field private static lastDialogTime:J


# instance fields
.field public TAG:Ljava/lang/String;

.field private locationReceiver:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;

.field protected mContext:Landroid/content/Context;

.field protected mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

.field protected mHandler:LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;

.field private mPermissionCallBack:LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

.field private mPermissions:[Ljava/lang/String;

.field private mRequestCode:I

.field private notchScreenManager:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

.field protected preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

.field private rl_title:Landroid/widget/RelativeLayout;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;-><init>()V

    invoke-static {}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->getInstance()LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->notchScreenManager:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    return-void
.end method

.method static synthetic access$100(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->sduJb7()V

    return-void
.end method

.method private bNnZc9()Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mContext:Landroid/content/Context;

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    const-string v1, "nGX"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->lastIndexOf(Ljava/lang/String;)I

    move-result v1

    add-int/lit8 v1, v1, 0x1

    const-string v2, "nGH"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2}, Ljava/lang/String;->indexOf(Ljava/lang/String;)I

    move-result v2

    invoke-virtual {v0, v1, v2}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method private eLfrn7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;

    const/4 v1, 0x0

    invoke-direct {v0, p0, v1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->locationReceiver:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;

    new-instance v0, Landroid/content/IntentFilter;

    const-string v1, "nGK"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/content/IntentFilter;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->locationReceiver:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;

    invoke-static {p0, v1, v0}, Lucu082/mj6HR6/nrIo57;->registerReceiver(Ljava/lang/Object;Landroid/content/BroadcastReceiver;Landroid/content/IntentFilter;)Landroid/content/Intent;

    return-void
.end method

.method private sduJb7()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    sget-wide v2, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->lastDialogTime:J

    sub-long/2addr v0, v2

    const-wide/16 v2, 0x1388

    cmp-long v0, v0, v2

    if-lez v0, :cond_1

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->checkLocationStatus()V

    :cond_1
    return-void
.end method

.method private wX3Jw6()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->locationReceiver:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;

    if-eqz v0, :cond_1

    invoke-static {p0, v0}, Lucu082/mj6HR6/nrIo57;->unregisterReceiver(Ljava/lang/Object;Landroid/content/BroadcastReceiver;)V

    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->locationReceiver:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$r1coW5;

    :cond_1
    return-void
.end method


# virtual methods
.method protected attachBaseContext(Landroid/content/Context;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object v0

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    const-string v0, "nGJ"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getStringValue(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/iMqj17;->attachBaseContext(Landroid/content/Context;Ljava/lang/String;)Landroid/content/Context;

    move-result-object p1

    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->attachBaseContext(Landroid/content/Context;)V

    return-void
.end method

.method protected checkLocationStatus()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/zjL5b5;->isLocationEnabled(Landroid/content/Context;)Z

    move-result v0

    if-nez v0, :cond_1

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/zjL5b5;->jzDrj3(Landroid/app/Activity;)V

    :cond_1
    return-void
.end method

.method public final dismissDialog()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    if-eqz v0, :cond_1

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->isShowing()Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->dismiss()V

    const/4 v0, 0x1

    return v0

    :cond_1
    const/4 v0, 0x0

    return v0
.end method

.method protected getDialogConfirmText()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nG4"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method protected getDialogTitle()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nGw"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public getPhoneWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0}, Landroid/content/res/Resources;->getDisplayMetrics()Landroid/util/DisplayMetrics;

    move-result-object v0

    iget v0, v0, Landroid/util/DisplayMetrics;->widthPixels:I

    return v0
.end method

.method public handleMsg(Landroid/os/Message;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public initDataView()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onActivityResult(IILandroid/content/Intent;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onActivityResult(IILandroid/content/Intent;)V

    const/16 p2, 0x3ebd

    if-ne p1, p2, :cond_2

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mPermissions:[Ljava/lang/String;

    invoke-static {p0, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mRequestCode:I

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mPermissions:[Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mRequestCode:I

    iget-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mPermissions:[Ljava/lang/String;

    invoke-virtual {p0, p1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onEasyPermissionDenied(I[Ljava/lang/String;)V

    :cond_2
    :goto_1
    return-void
.end method

.method protected onCreate(Landroid/os/Bundle;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onCreate(Landroid/os/Bundle;)V

    iput-object p0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mContext:Landroid/content/Context;

    new-instance p1, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;

    invoke-direct {p1, p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5$ux70Z2;)V

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mHandler:LvUK9P3/cpB543/pWL1t3/goLTf9/jsEqB5;

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object p1

    invoke-virtual {p1, p0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->addActivity(Landroid/app/Activity;)V

    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->preferencesHelper:LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    invoke-virtual {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->setLayoutId()V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->initDataView()V

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bNnZc9()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->TAG:Ljava/lang/String;

    sget p1, LvUK9P3/cpB543/pWL1t3/R$layout;->activity_base:I

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->setContentView(I)V

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->eLfrn7()V

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p1, v0}, Lme/acTbh1/pJPvL9/yGavH8;->setBaseOnWidth(Z)Lme/acTbh1/pJPvL9/yGavH8;

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->notchScreenManager:LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    invoke-virtual {p1, p0}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->setDisplayInNotch(Landroid/app/Activity;)V

    invoke-static {}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->getInstance()LvUK9P3/rXk2j6/r1OjN7/y1FjP7;

    move-result-object p1

    new-instance v1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;

    invoke-direct {v1, p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$1;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    invoke-virtual {p1, p0, v1}, LvUK9P3/rXk2j6/r1OjN7/y1FjP7;->getNotchInfo(Landroid/app/Activity;LvUK9P3/rXk2j6/r1OjN7/scmFl8$dKHgG3;)V

    new-instance p1, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$2;

    invoke-direct {p1, p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$2;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    invoke-static {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7;->getCurrentLocation(Landroid/content/Context;LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;)V

    const/4 p1, 0x0

    invoke-static {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->bZWZm8(Landroid/app/Activity;ZZ)V

    invoke-static {p1, p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/ghTPH4;->mBLAL5(ZLandroid/app/Activity;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->onCreateAfter()V

    return-void
.end method

.method protected onCreateAfter()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method protected onDestroy()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onDestroy()V

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->wX3Jw6()V

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getInstance()LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;

    move-result-object v0

    invoke-virtual {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->removeActivity(Landroid/app/Activity;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dismissDialog()Z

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
    iget-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mPermissionCallBack:LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    if-eqz v0, :cond_1

    invoke-interface {v0, p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;->onEasyPermissionGranted(I[Ljava/lang/String;)V

    :cond_1
    return-void
.end method

.method public onRequestPermissionsResult(I[Ljava/lang/String;[I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0, p1, p2, p3}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onRequestPermissionsResult(I[Ljava/lang/String;[I)V

    invoke-static {p0, p1, p2, p3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->onRequestPermissionsResult(Ljava/lang/Object;I[Ljava/lang/String;[I)V

    return-void
.end method

.method protected onResume()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-super {p0}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onResume()V

    invoke-direct {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->sduJb7()V

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/zQOAa7/zjL5b5;->wAedi2(Landroid/app/Activity;)V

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
    invoke-super {p0}, Lcom/trello/rxlifecycle2/components/support/RxAppCompatActivity;->onStart()V

    return-void
.end method

.method protected requestPermission(I[Ljava/lang/String;Ljava/lang/String;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mRequestCode:I

    iput-object p4, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mPermissionCallBack:LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;

    iput-object p2, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mPermissions:[Ljava/lang/String;

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->with(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p4

    invoke-virtual {p4, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p1

    invoke-virtual {p1, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p1

    invoke-virtual {p1, p3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->request()V

    return-void
.end method

.method public sF5qg6(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getResources()Landroid/content/res/Resources;

    move-result-object v0

    invoke-virtual {v0, p1}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->sF5qg6(Ljava/lang/String;)V

    return-void
.end method

.method public sF5qg6(Ljava/lang/String;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/Toast;

    invoke-direct {v0, p0}, Landroid/widget/Toast;-><init>(Landroid/content/Context;)V

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->view_custom_toast:I

    const/4 v2, 0x0

    invoke-static {p0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    sget v2, LvUK9P3/cpB543/pWL1t3/R$id;->toast_text:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    invoke-virtual {v0, p1}, Landroid/widget/Toast;->setDuration(I)V

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public sF5qg6(Ljava/lang/String;Z)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/Toast;

    invoke-direct {v0, p0}, Landroid/widget/Toast;-><init>(Landroid/content/Context;)V

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->view_custom_toast:I

    const/4 v2, 0x0

    invoke-static {p0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    sget v2, LvUK9P3/cpB543/pWL1t3/R$id;->toast_text:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    const/4 p1, 0x0

    if-eqz p2, :cond_1

    const/16 p2, 0x11

    invoke-virtual {v0, p2, p1, p1}, Landroid/widget/Toast;->setGravity(III)V

    :cond_1
    invoke-virtual {v0, p1}, Landroid/widget/Toast;->setDuration(I)V

    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public sF5qg6(Ljava/lang/String;ZZ)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/widget/Toast;

    invoke-direct {v0, p0}, Landroid/widget/Toast;-><init>(Landroid/content/Context;)V

    sget v1, LvUK9P3/cpB543/pWL1t3/R$layout;->view_custom_toast:I

    const/4 v2, 0x0

    invoke-static {p0, v1, v2}, Landroid/view/View;->inflate(Landroid/content/Context;ILandroid/view/ViewGroup;)Landroid/view/View;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/Toast;->setView(Landroid/view/View;)V

    sget v2, LvUK9P3/cpB543/pWL1t3/R$id;->toast_text:I

    invoke-virtual {v1, v2}, Landroid/view/View;->findViewById(I)Landroid/view/View;

    move-result-object v1

    check-cast v1, Landroid/widget/TextView;

    invoke-virtual {v1, p1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    if-eqz p2, :cond_1

    const/16 p1, 0x11

    const/4 p2, 0x0

    invoke-virtual {v0, p1, p2, p2}, Landroid/widget/Toast;->setGravity(III)V

    :cond_1
    if-eqz p3, :cond_2

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, Landroid/widget/Toast;->setDuration(I)V

    :cond_2
    invoke-virtual {v0}, Landroid/widget/Toast;->show()V

    return-void
.end method

.method public setLayoutId()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public final showAlertDialog(Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dismissDialog()Z

    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mContext:Landroid/content/Context;

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, p1, p2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {v0}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public final showAlertDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dismissDialog()Z

    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mContext:Landroid/content/Context;

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2, p1, p4}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    iput-object v0, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getDialogConfirmText()Ljava/lang/String;

    move-result-object p2

    :cond_2
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1, p2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setConfirmText(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1, p3}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelText(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    :cond_3
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public final showInfoDialog(IIILandroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nG1"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const/4 v1, -0x1

    if-ne p1, v1, :cond_1

    move-object p1, v0

    goto :goto_1

    :cond_1
    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getString(I)Ljava/lang/String;

    move-result-object p1

    :goto_1
    if-ne p2, v1, :cond_2

    move-object p2, v0

    goto :goto_2

    :cond_2
    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getString(I)Ljava/lang/String;

    move-result-object p2

    :goto_2
    if-ne p3, v1, :cond_3

    goto :goto_3

    :cond_3
    invoke-virtual {p0, p3}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getString(I)Ljava/lang/String;

    move-result-object v0

    :goto_3
    invoke-virtual {p0, p1, p2, v0, p4}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->showInfoDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final showInfoDialog(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$3;

    invoke-direct {v0, p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0$3;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    invoke-virtual {p0, p1, v0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->showInfoDialog(Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final showInfoDialog(Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getDialogConfirmText()Ljava/lang/String;

    move-result-object v0

    const-string v1, "nGR"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, p1, v0, v1, p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->showInfoDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V

    return-void
.end method

.method public final showInfoDialog(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;Landroid/view/View$OnClickListener;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->isFinishing()Z

    move-result v0

    if-eqz v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->dismissDialog()Z

    new-instance v0, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    iget-object v1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mContext:Landroid/content/Context;

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2, p1, p4}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;-><init>(Landroid/content/Context;ILjava/lang/String;Landroid/view/View$OnClickListener;)V

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getDialogTitle()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setDialogTitle(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-static {p2}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-eqz p1, :cond_2

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->getDialogConfirmText()Ljava/lang/String;

    move-result-object p2

    :cond_2
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1, p2}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setConfirmText(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-static {p3}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result p1

    if-nez p1, :cond_3

    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1, p3}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->setCancelText(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    :cond_3
    iget-object p1, p0, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->mDialog:LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;

    invoke-virtual {p1}, LvUK9P3/cpB543/pWL1t3/ieuHR3/kOZnw1;->show()V

    return-void
.end method

.method public showTitleBar()Z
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
