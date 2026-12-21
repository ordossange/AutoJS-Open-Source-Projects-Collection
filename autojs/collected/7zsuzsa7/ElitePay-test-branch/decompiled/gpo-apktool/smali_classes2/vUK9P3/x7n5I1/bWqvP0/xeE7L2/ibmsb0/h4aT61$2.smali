.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$2;
.super Ljava/lang/Object;

# interfaces
.implements Lokhttp3/Interceptor;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61;->tZwKM9(Lokhttp3/OkHttpClient$Builder;)Lokhttp3/OkHttpClient$Builder;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$progressListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;


# direct methods
.method constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;)V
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
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$2;->val$progressListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public intercept(Lokhttp3/Interceptor$Chain;)Lokhttp3/Response;
    .locals 3
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-interface {p1}, Lokhttp3/Interceptor$Chain;->request()Lokhttp3/Request;

    move-result-object v0

    invoke-interface {p1, v0}, Lokhttp3/Interceptor$Chain;->proceed(Lokhttp3/Request;)Lokhttp3/Response;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/Response;->newBuilder()Lokhttp3/Response$Builder;

    move-result-object v0

    new-instance v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;

    invoke-virtual {p1}, Lokhttp3/Response;->body()Lokhttp3/ResponseBody;

    move-result-object p1

    iget-object v2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/h4aT61$2;->val$progressListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;

    invoke-direct {v1, p1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;-><init>(Lokhttp3/ResponseBody;LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;)V

    invoke-virtual {v0, v1}, Lokhttp3/Response$Builder;->body(Lokhttp3/ResponseBody;)Lokhttp3/Response$Builder;

    move-result-object p1

    invoke-virtual {p1}, Lokhttp3/Response$Builder;->build()Lokhttp3/Response;

    move-result-object p1

    return-object p1
.end method
