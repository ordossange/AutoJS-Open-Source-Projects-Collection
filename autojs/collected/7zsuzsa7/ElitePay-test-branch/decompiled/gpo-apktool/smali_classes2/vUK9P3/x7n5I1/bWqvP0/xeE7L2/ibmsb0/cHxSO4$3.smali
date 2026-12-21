.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;
.super Ljava/lang/Object;

# interfaces
.implements Lio/reactivex/Observer;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->pvNQ33()Lio/reactivex/Observer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/Observer<",
        "Lokhttp3/ResponseBody;",
        ">;"
    }
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;


# direct methods
.method constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onComplete()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;->onComplete()V

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$100(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)Lio/reactivex/disposables/CompositeDisposable;

    move-result-object v0

    invoke-virtual {v0}, Lio/reactivex/disposables/CompositeDisposable;->clear()V

    return-void
.end method

.method public onError(Ljava/lang/Throwable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Throwable;->getMessage()Ljava/lang/String;

    move-result-object p1

    invoke-interface {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;->onFail(Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$100(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)Lio/reactivex/disposables/CompositeDisposable;

    move-result-object p1

    invoke-virtual {p1}, Lio/reactivex/disposables/CompositeDisposable;->clear()V

    return-void
.end method

.method public bridge synthetic onNext(Ljava/lang/Object;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->onNext(Lokhttp3/ResponseBody;)V

    return-void
.end method

.method public onNext(Lokhttp3/ResponseBody;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onSubscribe(Lio/reactivex/disposables/Disposable;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->access$100(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)Lio/reactivex/disposables/CompositeDisposable;

    move-result-object v0

    invoke-virtual {v0, p1}, Lio/reactivex/disposables/CompositeDisposable;->add(Lio/reactivex/disposables/Disposable;)Z

    return-void
.end method
