.class final LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/oDx1U7;
.super Ljava/lang/Object;

# interfaces
.implements Lretrofit2/Converter;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<T:",
        "Ljava/lang/Object;",
        ">",
        "Ljava/lang/Object;",
        "Lretrofit2/Converter<",
        "Lokhttp3/ResponseBody;",
        "Ljava/lang/Object;",
        ">;"
    }
.end annotation


# instance fields
.field private final adapter:Lcom/google/gson/TypeAdapter;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Lcom/google/gson/TypeAdapter<",
            "TT;>;"
        }
    .end annotation
.end field


# direct methods
.method constructor <init>(Lcom/google/gson/TypeAdapter;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Lcom/google/gson/TypeAdapter<",
            "TT;>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/oDx1U7;->adapter:Lcom/google/gson/TypeAdapter;

    return-void
.end method


# virtual methods
.method public bridge synthetic convert(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1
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
    check-cast p1, Lokhttp3/ResponseBody;

    invoke-virtual {p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/oDx1U7;->convert(Lokhttp3/ResponseBody;)Ljava/lang/Object;

    move-result-object p1

    return-object p1
.end method

.method public convert(Lokhttp3/ResponseBody;)Ljava/lang/Object;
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
    :try_start_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/aWidq4/oDx1U7;->adapter:Lcom/google/gson/TypeAdapter;

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->charStream()Ljava/io/Reader;

    move-result-object v1

    invoke-virtual {v0, v1}, Lcom/google/gson/TypeAdapter;->fromJson(Ljava/io/Reader;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;->getStatus()I

    move-result v1

    const/16 v2, 0xc8

    if-ne v1, v2, :cond_2

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;->getData()Ljava/lang/Object;

    move-result-object v1

    if-eqz v1, :cond_1

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;->getData()Ljava/lang/Object;

    move-result-object v0
    :try_end_0
    .catchall {:try_start_0 .. :try_end_0} :catchall_0

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->close()V

    return-object v0

    :cond_1
    :try_start_1
    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;->getCode()Ljava/lang/String;

    move-result-object v0
    :try_end_1
    .catchall {:try_start_1 .. :try_end_1} :catchall_0

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->close()V

    return-object v0

    :cond_2
    :try_start_2
    new-instance v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;->getCode()Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/iQXGi0;->getMsg()Ljava/lang/String;

    move-result-object v0

    invoke-direct {v1, v2, v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/nUVKb9/sorno4;-><init>(Ljava/lang/String;Ljava/lang/String;)V

    throw v1
    :try_end_2
    .catchall {:try_start_2 .. :try_end_2} :catchall_0

    :catchall_0
    move-exception v0

    invoke-virtual {p1}, Lokhttp3/ResponseBody;->close()V

    throw v0
.end method
