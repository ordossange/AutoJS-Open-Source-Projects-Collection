.class public LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;
.super Ljava/lang/Object;


# instance fields
.field private bytesRead:J

.field private contentLength:J

.field private done:Z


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


# virtual methods
.method public getBytesRead()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->bytesRead:J

    return-wide v0
.end method

.method public getContentLength()J
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-wide v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->contentLength:J

    return-wide v0
.end method

.method public isDone()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->done:Z

    return v0
.end method

.method public setBytesRead(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->bytesRead:J

    return-void
.end method

.method public setContentLength(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-wide p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->contentLength:J

    return-void
.end method

.method public setDone(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->done:Z

    return-void
.end method
