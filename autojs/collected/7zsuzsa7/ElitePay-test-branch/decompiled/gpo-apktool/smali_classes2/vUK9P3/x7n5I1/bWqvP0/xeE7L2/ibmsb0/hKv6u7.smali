.class public LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;
.super Lokhttp3/ResponseBody;


# instance fields
.field private bufferedSource:Lokio/BufferedSource;

.field private final progressListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;

.field private final responseBody:Lokhttp3/ResponseBody;


# direct methods
.method public constructor <init>(Lokhttp3/ResponseBody;LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Lokhttp3/ResponseBody;-><init>()V

    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->responseBody:Lokhttp3/ResponseBody;

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->progressListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;

    return-void
.end method

.method static synthetic access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;)Lokhttp3/ResponseBody;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->responseBody:Lokhttp3/ResponseBody;

    return-object p0
.end method

.method static synthetic access$100(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->progressListener:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;

    return-object p0
.end method

.method private source(Lokio/Source;)Lokio/Source;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;

    invoke-direct {v0, p0, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;Lokio/Source;)V

    return-object v0
.end method


# virtual methods
.method public contentLength()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->responseBody:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v0

    return-wide v0
.end method

.method public contentType()Lokhttp3/MediaType;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->responseBody:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentType()Lokhttp3/MediaType;

    move-result-object v0

    return-object v0
.end method

.method public source()Lokio/BufferedSource;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->bufferedSource:Lokio/BufferedSource;

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->responseBody:Lokhttp3/ResponseBody;

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->source()Lokio/BufferedSource;

    move-result-object v0

    invoke-direct {p0, v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->source(Lokio/Source;)Lokio/Source;

    move-result-object v0

    invoke-static {v0}, Lokio/Okio;->buffer(Lokio/Source;)Lokio/BufferedSource;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->bufferedSource:Lokio/BufferedSource;

    :cond_1
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->bufferedSource:Lokio/BufferedSource;

    return-object v0
.end method
