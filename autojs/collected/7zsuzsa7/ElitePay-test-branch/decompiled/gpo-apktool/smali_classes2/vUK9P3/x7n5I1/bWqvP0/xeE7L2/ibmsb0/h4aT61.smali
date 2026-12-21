.class public LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;
.super Ljava/lang/Object;


# static fields
.field private static mProgressHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

.field private static progressBean:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    invoke-direct {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;-><init>()V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->progressBean:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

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

    return-void
.end method

.method static synthetic access$000()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->mProgressHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

    return-object v0
.end method

.method static synthetic access$100()LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->progressBean:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    return-object v0
.end method

.method public static fGOGs8(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-object p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->mProgressHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;

    return-void
.end method

.method public static tZwKM9(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p0, :cond_1

    new-instance p0, Lokhttp3/OkHttpClient$Builder;

    invoke-direct {p0}, Lokhttp3/OkHttpClient$Builder;-><init>()V

    :cond_1
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$1;

    invoke-direct {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$1;-><init>()V

    invoke-virtual {p0}, Lokhttp3/OkHttpClient$Builder;->networkInterceptors()Ljava/util/List;

    move-result-object v1

    new-instance v2, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$2;

    invoke-direct {v2, v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$2;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;)V

    invoke-interface {v1, v2}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-object p0
.end method
