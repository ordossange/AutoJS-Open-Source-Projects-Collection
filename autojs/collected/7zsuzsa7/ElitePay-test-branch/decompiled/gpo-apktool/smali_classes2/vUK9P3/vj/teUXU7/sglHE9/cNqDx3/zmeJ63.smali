.class public LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;
    }
.end annotation


# instance fields
.field private mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

.field private regionListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;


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

    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->regionListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;

    return-object p0
.end method


# virtual methods
.method public getRegion(Z)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->getRegion()Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {v1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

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

    new-instance v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$1;

    invoke-direct {v1, p0, p1}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$1;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;Z)V

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method

.method public getResubmitRegion()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->getResubmitRegion()Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {v1}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object v1

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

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

    new-instance v1, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$2;

    invoke-direct {v1, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$2;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;)V

    invoke-virtual {v0, v1}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method

.method public setRegionListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63;->regionListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/zmeJ63$oZE0o0;

    return-void
.end method
