.class public LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;
    }
.end annotation


# instance fields
.field private displayApp:Ljava/lang/String;

.field private getAdSettingsListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;

.field private mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;


# direct methods
.method public constructor <init>(LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const-string v0, "DnN72"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->displayApp:Ljava/lang/String;

    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->getAdSettingsListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;

    return-object p0
.end method


# virtual methods
.method public getAdActiveItems()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object v0

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getToken()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->getActiveBuyerPost(Ljava/lang/String;)Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {v1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;->ljInl4(Landroid/app/Activity;)Lio/reactivex/ObservableTransformer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object v0

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object v0

    invoke-static {}, Lio/reactivex/android/schedulers/AndroidSchedulers;->mainThread()Lio/reactivex/Scheduler;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$2;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;)V

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method

.method public getAddSettings()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object v0

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getToken()Ljava/lang/String;

    move-result-object v1

    invoke-interface {v0, v1}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->getAdSettings(Ljava/lang/String;)Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {v1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;->ljInl4(Landroid/app/Activity;)Lio/reactivex/ObservableTransformer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object v0

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object v0

    invoke-static {}, Lio/reactivex/android/schedulers/AndroidSchedulers;->mainThread()Lio/reactivex/Scheduler;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object v0

    new-instance v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$1;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$1;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;)V

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method

.method public logEvent(LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;Ljava/lang/String;Ljava/lang/String;J)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/util/Date;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v1

    invoke-direct {v0, v1, v2}, Ljava/util/Date;-><init>(J)V

    new-instance v1, Ljava/text/SimpleDateFormat;

    const-string v2, "DnN7T"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {v1, v2}, Ljava/text/SimpleDateFormat;-><init>(Ljava/lang/String;)V

    const-string v2, "DnN7Y"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v2}, Ljava/util/TimeZone;->getTimeZone(Ljava/lang/String;)Ljava/util/TimeZone;

    move-result-object v2

    invoke-virtual {v1, v2}, Ljava/text/SimpleDateFormat;->setTimeZone(Ljava/util/TimeZone;)V

    new-instance v2, Ljava/util/HashMap;

    invoke-direct {v2}, Ljava/util/HashMap;-><init>()V

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getAnalyticsData()LvUK9P3/vj/teUXU7/uGmoy8/ksc6Q9;

    move-result-object v3

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/ksc6Q9;->getAdsBuyer()Ljava/lang/String;

    move-result-object v3

    const-string v4, "DnN7E"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DnN7A"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    iget-object v4, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->displayApp:Ljava/lang/String;

    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DnN76"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, p2}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DnN75"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {v2, v3, p3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getAnalyticsData()LvUK9P3/vj/teUXU7/uGmoy8/ksc6Q9;

    move-result-object v3

    invoke-virtual {v3}, LvUK9P3/vj/teUXU7/uGmoy8/ksc6Q9;->getAdsIdentifier()Ljava/lang/String;

    move-result-object v3

    const-string v4, "DnN79"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v4, v3}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DnN7r"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getTitle()Ljava/lang/String;

    move-result-object v4

    invoke-virtual {v2, v3, v4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string v3, "DnN7X"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p4

    invoke-virtual {v2, v3, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p4, "DnN7H"

    invoke-static/range {p4 .. p4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {p1}, LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;->getAdsTypeName()Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, p4, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    const-string p4, "DnN7K"

    invoke-static/range {p4 .. p4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-virtual {v1, v0}, Ljava/text/SimpleDateFormat;->format(Ljava/util/Date;)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, p4, p5}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p4

    invoke-virtual {p4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getId()Ljava/lang/String;

    move-result-object p4

    const-string p5, "DnN7J"

    invoke-static/range {p5 .. p5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, p5, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide p4

    invoke-static {p4, p5}, Ljava/lang/Long;->valueOf(J)Ljava/lang/Long;

    move-result-object p4

    const-string p5, "DnN74"

    invoke-static/range {p5 .. p5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, p5, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, Ljava/util/UUID;->randomUUID()Ljava/util/UUID;

    move-result-object p4

    invoke-virtual {p4}, Ljava/util/UUID;->toString()Ljava/lang/String;

    move-result-object p4

    const-string p5, "DnN7w"

    invoke-static/range {p5 .. p5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, p5, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p4

    invoke-virtual {p4}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getUserProfileId()Ljava/lang/String;

    move-result-object p4

    const-string p5, "DnN71"

    invoke-static/range {p5 .. p5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    invoke-virtual {v2, p5, p4}, Ljava/util/HashMap;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->hSmss6()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object p4

    invoke-static {}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->vx2Ri5()LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;

    move-result-object p5

    invoke-virtual {p5}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/sMcAc3;->getToken()Ljava/lang/String;

    move-result-object p5

    invoke-interface {p4, v2, p5}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->logEvent(Ljava/util/Map;Ljava/lang/String;)Lio/reactivex/Observable;

    move-result-object p4

    iget-object p5, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {p5}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object p5

    invoke-virtual {p4, p5}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object p4

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object p5

    invoke-virtual {p4, p5}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p4

    invoke-static {}, Lio/reactivex/android/schedulers/AndroidSchedulers;->mainThread()Lio/reactivex/Scheduler;

    move-result-object p5

    invoke-virtual {p4, p5}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p4

    new-instance p5, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$3;

    invoke-direct {p5, p0, p2, p3, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$3;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;Ljava/lang/String;Ljava/lang/String;LvUK9P3/vj/teUXU7/uGmoy8/gdhzj0;)V

    invoke-virtual {p4, p5}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method

.method public setGetAdSettingsListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0;->getAdSettingsListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/mfzmO0$qMCvS9;

    return-void
.end method
