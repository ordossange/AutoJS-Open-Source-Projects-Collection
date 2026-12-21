.class public abstract LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/dVOQ88;
.super LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;


# static fields
.field private static final DOWNLOAD_PROGRESS:I = 0x1


# instance fields
.field protected mHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;-><init>()V

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, p0, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;-><init>(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7;Landroid/os/Looper;)V

    iput-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/dVOQ88;->mHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;

    return-void
.end method


# virtual methods
.method protected handleMessage(Landroid/os/Message;)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p1, Landroid/os/Message;->what:I

    const/4 v1, 0x1

    if-eq v0, v1, :cond_1

    goto :goto_1

    :cond_1
    iget-object p1, p1, Landroid/os/Message;->obj:Ljava/lang/Object;

    check-cast p1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->getBytesRead()J

    move-result-wide v1

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->getContentLength()J

    move-result-wide v3

    invoke-virtual {p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;->isDone()Z

    move-result v5

    move-object v0, p0

    invoke-virtual/range {v0 .. v5}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/dVOQ88;->onProgress(JJZ)V

    :goto_1
    return-void
.end method

.method protected sendMessage(LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/wNsdv7;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/dVOQ88;->mHandler:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;

    const/4 v1, 0x1

    invoke-virtual {v0, v1, p1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/ibmsb0/eyN7q7$jLHtu5;->obtainMessage(ILjava/lang/Object;)Landroid/os/Message;

    move-result-object p1

    invoke-virtual {p1}, Landroid/os/Message;->sendToTarget()V

    return-void
.end method
