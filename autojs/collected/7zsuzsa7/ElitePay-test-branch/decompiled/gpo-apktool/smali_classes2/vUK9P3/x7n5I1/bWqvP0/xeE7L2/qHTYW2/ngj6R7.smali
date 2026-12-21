.class public LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;
.super Ljava/lang/Object;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static ljInl4(Landroid/app/Activity;)Lio/reactivex/ObservableTransformer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/app/Activity;",
            ")",
            "Lio/reactivex/ObservableTransformer<",
            "TT;TT;>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "no0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7;->ljInl4(Landroid/app/Activity;Ljava/lang/String;)Lio/reactivex/ObservableTransformer;

    move-result-object p0

    return-object p0
.end method

.method public static ljInl4(Landroid/app/Activity;Ljava/lang/String;)Lio/reactivex/ObservableTransformer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "<T:",
            "Ljava/lang/Object;",
            ">(",
            "Landroid/app/Activity;",
            "Ljava/lang/String;",
            ")",
            "Lio/reactivex/ObservableTransformer<",
            "TT;TT;>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Ljava/lang/ref/WeakReference;

    invoke-direct {p1, p0}, Ljava/lang/ref/WeakReference;-><init>(Ljava/lang/Object;)V

    invoke-static {}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->eVsxl4()V

    invoke-virtual {p1}, Ljava/lang/ref/WeakReference;->get()Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Landroid/content/Context;

    const-string v0, "noL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, LvUK9P3/pSurk4/fT7l43/ebsBq9;->lM64q9(Landroid/content/Context;Ljava/lang/CharSequence;)V

    new-instance p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;

    invoke-direct {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ngj6R7$1;-><init>(Ljava/lang/ref/WeakReference;)V

    return-object p0
.end method
