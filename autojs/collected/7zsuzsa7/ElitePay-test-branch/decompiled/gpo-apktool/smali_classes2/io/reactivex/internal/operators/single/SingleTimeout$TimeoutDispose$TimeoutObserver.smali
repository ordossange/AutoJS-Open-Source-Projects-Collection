.class final Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;
.super Ljava/lang/Object;
.source "SingleTimeout.java"

# interfaces
.implements Lio/reactivex/SingleObserver;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x10
    name = "TimeoutObserver"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/SingleObserver<",
        "TT;>;"
    }
.end annotation


# instance fields
.field final synthetic this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;


# direct methods
.method constructor <init>(Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 83
    :goto_0
    iput-object p1, p0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;->this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 87
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;->this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;

    iget-object v0, v0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;->set:Lio/reactivex/disposables/CompositeDisposable;

    invoke-virtual {v0}, Lio/reactivex/disposables/CompositeDisposable;->dispose()V

    .line 88
    iget-object v0, p0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;->this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;

    iget-object v0, v0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;->s:Lio/reactivex/SingleObserver;

    invoke-interface {v0, p1}, Lio/reactivex/SingleObserver;->onError(Ljava/lang/Throwable;)V

    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/Disposable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 93
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;->this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;

    iget-object v0, v0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;->set:Lio/reactivex/disposables/CompositeDisposable;

    invoke-virtual {v0, p1}, Lio/reactivex/disposables/CompositeDisposable;->add(Lio/reactivex/disposables/Disposable;)Z

    return-void
.end method

.method public onSuccess(Ljava/lang/Object;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(TT;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 98
    :goto_0
    iget-object v0, p0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;->this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;

    iget-object v0, v0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;->set:Lio/reactivex/disposables/CompositeDisposable;

    invoke-virtual {v0}, Lio/reactivex/disposables/CompositeDisposable;->dispose()V

    .line 99
    iget-object v0, p0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose$TimeoutObserver;->this$1:Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;

    iget-object v0, v0, Lio/reactivex/internal/operators/single/SingleTimeout$TimeoutDispose;->s:Lio/reactivex/SingleObserver;

    invoke-interface {v0, p1}, Lio/reactivex/SingleObserver;->onSuccess(Ljava/lang/Object;)V

    return-void
.end method
