.class LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;
.super Lokio/ForwardingSource;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->source(Lokio/Source;)Lokio/Source;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;

.field totalBytesRead:J


# direct methods
.method constructor <init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;Lokio/Source;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;

    invoke-direct {p0, p2}, Lokio/ForwardingSource;-><init>(Lokio/Source;)V

    const-wide/16 p1, 0x0

    iput-wide p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->totalBytesRead:J

    return-void
.end method


# virtual methods
.method public read(Lokio/Buffer;J)J
    .locals 7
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
    invoke-super {p0, p1, p2, p3}, Lokio/ForwardingSource;->read(Lokio/Buffer;J)J

    move-result-wide p1

    iget-wide v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->totalBytesRead:J

    const-wide/16 v2, -0x1

    cmp-long p3, p1, v2

    if-eqz p3, :cond_1

    move-wide v2, p1

    goto :goto_1

    :cond_1
    const-wide/16 v2, 0x0

    :goto_1
    add-long/2addr v0, v2

    iput-wide v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->totalBytesRead:J

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->access$100(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;

    move-result-object v1

    iget-wide v2, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->totalBytesRead:J

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7$1;->this$0:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;

    invoke-static {v0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;->access$000(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/hKv6u7;)Lokhttp3/ResponseBody;

    move-result-object v0

    invoke-virtual {v0}, Lokhttp3/ResponseBody;->contentLength()J

    move-result-wide v4

    if-nez p3, :cond_2

    const/4 p3, 0x1

    goto :goto_2

    :cond_2
    const/4 p3, 0x0

    :goto_2
    move v6, p3

    invoke-interface/range {v1 .. v6}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/qD3dh1;->onProgress(JJZ)V

    return-wide p1
.end method
