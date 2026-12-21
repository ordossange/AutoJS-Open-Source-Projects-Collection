.class public LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;
.super LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;

# interfaces
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6$k5bMW3;
.implements LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8$vU33J5;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;
    }
.end annotation


# instance fields
.field private alternateMobile:Ljava/lang/String;

.field private checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

.field private cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

.field private i:I

.field private isOtherLoadServices:Z

.field private phone:Ljava/lang/String;

.field private sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

.field private serviceName:Ljava/lang/String;

.field private serviceNum:Ljava/lang/String;

.field private serviceType:Ljava/lang/String;

.field private subscribe:Lio/reactivex/disposables/Disposable;

.field private timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;

.field private tv_input_code:Landroid/widget/TextView;

.field private tv_phone_num:Landroid/widget/TextView;

.field private tv_resend_code:Landroid/widget/TextView;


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

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->i:I

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;)Landroid/widget/TextView;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_resend_code:Landroid/widget/TextView;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->phone:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->serviceType:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;->sendSmsDpa(Ljava/lang/String;Ljava/lang/String;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->serviceType:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;->sendSmsDpa(Ljava/lang/String;Ljava/lang/String;)V

    :goto_1
    return-void
.end method

.method private cliAM3()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->disposed()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/iXCm60;

    invoke-direct {v0, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeMI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->phone:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeM0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v0, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->startActivity(Landroid/content/Intent;)V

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_resend_code:Landroid/widget/TextView;

    const/4 v1, 0x0

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setEnabled(Z)V

    new-instance v0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;

    const-wide/32 v4, 0xea60

    const-wide/16 v6, 0x3e8

    move-object v2, v0

    move-object v3, p0

    invoke-direct/range {v2 .. v7}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;JJ)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;->start()Landroid/os/CountDownTimer;

    return-void
.end method

.method private disposed()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->subscribe:Lio/reactivex/disposables/Disposable;

    invoke-interface {v0}, Lio/reactivex/disposables/Disposable;->isDisposed()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->subscribe:Lio/reactivex/disposables/Disposable;

    invoke-interface {v0}, Lio/reactivex/disposables/Disposable;->dispose()V

    :cond_1
    return-void
.end method

.method private dzBDh8()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->btnNext:Landroid/widget/TextView;

    const/16 v1, 0x8

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setVisibility(I)V

    const v0, 0x7f090610

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_phone_num:Landroid/widget/TextView;

    const v0, 0x7f0905d9

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_input_code:Landroid/widget/TextView;

    const v0, 0x7f090628

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->findViewById(I)Landroid/view/View;

    move-result-object v0

    check-cast v0, Landroid/widget/TextView;

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_resend_code:Landroid/widget/TextView;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

    invoke-static {v0}, Landroid/text/TextUtils;->isEmpty(Ljava/lang/CharSequence;)Z

    move-result v0

    const v1, 0x7f1101d7

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_phone_num:Landroid/widget/TextView;

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->getString(I)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->phone:Ljava/lang/String;

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "DDeMe"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2, v1}, Ljava/lang/String;->format(Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setText(Ljava/lang/CharSequence;)V

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_phone_num:Landroid/widget/TextView;

    new-instance v2, Ljava/lang/StringBuilder;

    invoke-direct {v2}, Ljava/lang/StringBuilder;-><init>()V

    invoke-virtual {p0, v1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->getString(I)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v2, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    const-string v2, "DDeMm"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->disposed()V

    new-instance v0, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->mContext:Landroid/content/Context;

    invoke-direct {v0, v1, p1}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string p1, "DDeMn"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    invoke-virtual {v0, p1, v1}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/io/Serializable;)Landroid/content/Intent;

    invoke-virtual {p0, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->startActivity(Landroid/content/Intent;)V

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
    invoke-virtual {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->getIntent()Landroid/content/Intent;

    move-result-object v0

    const-string v1, "DDeMD"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getSerializableExtra(Ljava/lang/String;)Ljava/io/Serializable;

    move-result-object v1

    check-cast v1, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    const-string v1, "DDeM7"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iput-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->serviceType:Ljava/lang/String;

    const-string v1, "DDeM8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Landroid/content/Intent;->getStringExtra(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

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
    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    new-instance v0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    invoke-direct {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;-><init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_input_code:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$$w5EQ72;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$$w5EQ72;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->tv_resend_code:Landroid/widget/TextView;

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$$iBdHN6;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$$iBdHN6;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;)V

    invoke-virtual {v0, v1}, Landroid/widget/TextView;->setOnClickListener(Landroid/view/View$OnClickListener;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->sendSmsDpaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6;->setSendSmsDpaListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/t8iBB6$k5bMW3;)V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    invoke-virtual {v0, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;->setCustomStatusListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8$vU33J5;)V

    return-void
.end method

.method private lY80C4()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-wide/16 v0, 0x5

    sget-object v2, Ljava/util/concurrent/TimeUnit;->SECONDS:Ljava/util/concurrent/TimeUnit;

    invoke-static {v0, v1, v0, v1, v2}, Lio/reactivex/Observable;->interval(JJLjava/util/concurrent/TimeUnit;)Lio/reactivex/Observable;

    move-result-object v0

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$$nWgOj8;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$$nWgOj8;-><init>(LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;)V

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/functions/Consumer;)Lio/reactivex/disposables/Disposable;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->subscribe:Lio/reactivex/disposables/Disposable;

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
    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;->start()Landroid/os/CountDownTimer;

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->c2aCL4()V

    return-void
.end method


# virtual methods
.method public checkCustomStatusSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeML"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;->getCustomerStatus()Ljava/lang/String;

    move-result-object p1

    invoke-virtual {v0, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->i:I

    const/4 v0, 0x1

    add-int/2addr p1, v0

    iput p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->i:I

    if-ne p1, v0, :cond_1

    new-instance p1, Landroid/content/Intent;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->mContext:Landroid/content/Context;

    const-class v2, LvUK9P3/vj/teUXU7/ui/xL32i4/iCq9l2;

    invoke-direct {p1, v1, v2}, Landroid/content/Intent;-><init>(Landroid/content/Context;Ljava/lang/Class;)V

    const-string v1, "DDeMt"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const-string v2, "DDeMx"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeM2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->phone:Ljava/lang/String;

    invoke-virtual {p1, v1, v2}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Ljava/lang/String;)Landroid/content/Intent;

    const-string v1, "DDeMT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1, v1, v0}, Landroid/content/Intent;->putExtra(Ljava/lang/String;Z)Landroid/content/Intent;

    invoke-virtual {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->startActivity(Landroid/content/Intent;)V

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

.method synthetic lambda$initListener$0$com-vj-gcashperaoutlet-ui-activity-DataPrivacyActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->cliAM3()V

    return-void
.end method

.method synthetic lambda$initListener$1$com-vj-gcashperaoutlet-ui-activity-DataPrivacyActivity(Landroid/view/View;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->q9Hg55()V

    return-void
.end method

.method synthetic lambda$loopStatus$2$com-vj-gcashperaoutlet-ui-activity-DataPrivacyActivity(Ljava/lang/Long;)V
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
    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->checkCustomStatusModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->phone:Ljava/lang/String;

    iget-object v1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->alternateMobile:Ljava/lang/String;

    invoke-virtual {p1, v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/vusEs8;->checkCustomStatus(Ljava/lang/String;Ljava/lang/String;)V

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
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->initIntent()V

    invoke-super {p0, p1}, LvUK9P3/vj/teUXU7/ui/xL32i4/zoLK42;->onCreate(Landroid/os/Bundle;)V

    iget-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->cmMobilesBean:LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;

    if-eqz p1, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vimbV9;->getMobile()Ljava/lang/String;

    move-result-object p1

    iput-object p1, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->phone:Ljava/lang/String;

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->initModel()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->dzBDh8()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->dFHgq9()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->lNRRb5()V

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->c2aCL4()V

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

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->disposed()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;->cancel()V

    iget-object v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->timeCount:LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4$klBaL7;->onFinish()V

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

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->i:I

    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->lY80C4()V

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

.method public sendSmsDpaSuccessful(LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DDeMY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "DDeME"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/vVAZC0;->getVerificationCode()Ljava/lang/String;

    move-result-object p1

    const/4 v0, 0x1

    invoke-virtual {p0, p1, v0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->sF5qg6(Ljava/lang/String;Z)V

    :cond_1
    invoke-direct {p0}, LvUK9P3/vj/teUXU7/ui/xL32i4/pidTD4;->lY80C4()V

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
    const v0, 0x7f0c005a

    return v0
.end method
