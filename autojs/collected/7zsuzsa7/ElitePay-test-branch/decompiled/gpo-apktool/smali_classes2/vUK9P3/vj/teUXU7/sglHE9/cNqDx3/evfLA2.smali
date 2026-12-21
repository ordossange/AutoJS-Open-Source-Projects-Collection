.class public LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;
    }
.end annotation


# instance fields
.field private mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

.field private updateRetailerDetailsToReApproveListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;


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

    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;)LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->updateRetailerDetailsToReApproveListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;

    return-object p0
.end method


# virtual methods
.method public setUpdateRetailerDetailsToReApproveListener(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->updateRetailerDetailsToReApproveListener:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$oTjA31;

    return-void
.end method

.method public updateRetailerDetailsToReApprove(Ljava/lang/String;Ljava/util/Map;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "Ljava/lang/Object;",
            ">;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    move-result-object v0

    invoke-interface {v0, p1, p2}, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;->updateRetailerDetailsToReApprove(Ljava/lang/String;Ljava/util/Map;)Lio/reactivex/Observable;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-virtual {p2}, LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;->bindToLifecycle()Lcom/trello/rxlifecycle2/LifecycleTransformer;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object p1

    iget-object p2, p0, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;->mContext:LvUK9P3/cpB543/pWL1t3/goLTf9/i0BuE0;

    invoke-static {p2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;->ljInl4(Landroid/app/Activity;)Lio/reactivex/ObservableTransformer;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->compose(Lio/reactivex/ObservableTransformer;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/android/schedulers/AndroidSchedulers;->mainThread()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    new-instance p2, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$1;

    invoke-direct {p2, p0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2$1;-><init>(LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/evfLA2;)V

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method
