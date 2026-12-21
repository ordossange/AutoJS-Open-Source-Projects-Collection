.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;
.super Ljava/lang/Object;

# interfaces
.implements Lio/reactivex/ObservableTransformer;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;->ljInl4(Landroid/app/Activity;Ljava/lang/String;)Lio/reactivex/ObservableTransformer;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Object;",
        "Lio/reactivex/ObservableTransformer<",
        "TT;TT;>;"
    }
.end annotation


# instance fields
.field final synthetic val$activityWeakReference:Ljava/lang/ref/WeakReference;


# direct methods
.method constructor <init>(Ljava/lang/ref/WeakReference;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;->val$activityWeakReference:Ljava/lang/ref/WeakReference;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public apply(Lio/reactivex/Observable;)Lio/reactivex/ObservableSource;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lio/reactivex/Observable<",
            "TT;>;)",
            "Lio/reactivex/ObservableSource<",
            "TT;>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1$3;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1$3;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;)V

    invoke-virtual {p1, v0}, Lio/reactivex/Observable;->doOnSubscribe(Lio/reactivex/functions/Consumer;)Lio/reactivex/Observable;

    move-result-object p1

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1$2;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1$2;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;)V

    invoke-virtual {p1, v0}, Lio/reactivex/Observable;->doOnTerminate(Lio/reactivex/functions/Action;)Lio/reactivex/Observable;

    move-result-object p1

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1$1;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1$1;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;)V

    invoke-virtual {p1, v0}, Lio/reactivex/Observable;->doOnSubscribe(Lio/reactivex/functions/Consumer;)Lio/reactivex/Observable;

    move-result-object p1

    return-object p1
.end method
