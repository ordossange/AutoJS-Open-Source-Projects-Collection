.class public LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;
.super Ljava/lang/Object;


# static fields
.field private static final TAG:Ljava/lang/String;


# instance fields
.field private mDisposables:Lio/reactivex/disposables/CompositeDisposable;

.field private mDownloadListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "nCn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->TAG:Ljava/lang/String;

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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Lio/reactivex/disposables/CompositeDisposable;

    invoke-direct {v0}, Lio/reactivex/disposables/CompositeDisposable;-><init>()V

    iput-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->mDisposables:Lio/reactivex/disposables/CompositeDisposable;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->mDownloadListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)Lio/reactivex/disposables/CompositeDisposable;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->mDisposables:Lio/reactivex/disposables/CompositeDisposable;

    return-object p0
.end method

.method private fz9vf7()Lio/reactivex/functions/Consumer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/functions/Consumer<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$2;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$2;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)V

    return-object v0
.end method

.method private krqCB4()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/oSemz8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/f59km3;->nxSzK0()Lokhttp3/OkHttpClient$Builder;

    move-result-object v0

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->tZwKM9(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;

    const-string v1, "nCD"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/f59km3;->t00pW5(Ljava/lang/String;)Lretrofit2/Retrofit$Builder;

    move-result-object v1

    invoke-virtual {v0}, Lokhttp3/OkHttpClient$Builder;->build()Lokhttp3/OkHttpClient;

    move-result-object v0

    invoke-virtual {v1, v0}, Lretrofit2/Retrofit$Builder;->client(Lokhttp3/OkHttpClient;)Lretrofit2/Retrofit$Builder;

    move-result-object v0

    invoke-virtual {v0}, Lretrofit2/Retrofit$Builder;->build()Lretrofit2/Retrofit;

    move-result-object v0

    const-class v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/oSemz8;

    invoke-virtual {v0, v1}, Lretrofit2/Retrofit;->create(Ljava/lang/Class;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/oSemz8;

    new-instance v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$1;

    invoke-direct {v1, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$1;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)V

    invoke-static {v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->fGOGs8(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;)V

    return-object v0
.end method

.method private pvNQ33()Lio/reactivex/Observer;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Lio/reactivex/Observer<",
            "Lokhttp3/ResponseBody;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;

    invoke-direct {v0, p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4$3;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;)V

    return-object v0
.end method


# virtual methods
.method public cancelDownload()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->mDisposables:Lio/reactivex/disposables/CompositeDisposable;

    invoke-virtual {v0}, Lio/reactivex/disposables/CompositeDisposable;->clear()V

    return-void
.end method

.method public download(Ljava/lang/String;LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->mDownloadListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qOg1r6;

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->krqCB4()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/oSemz8;

    move-result-object p2

    invoke-interface {p2, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/oSemz8;->download(Ljava/lang/String;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->subscribeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/schedulers/Schedulers;->io()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->fz9vf7()Lio/reactivex/functions/Consumer;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->doOnNext(Lio/reactivex/functions/Consumer;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-static {}, Lio/reactivex/android/schedulers/AndroidSchedulers;->mainThread()Lio/reactivex/Scheduler;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->observeOn(Lio/reactivex/Scheduler;)Lio/reactivex/Observable;

    move-result-object p1

    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/cHxSO4;->pvNQ33()Lio/reactivex/Observer;

    move-result-object p2

    invoke-virtual {p1, p2}, Lio/reactivex/Observable;->subscribe(Lio/reactivex/Observer;)V

    return-void
.end method
