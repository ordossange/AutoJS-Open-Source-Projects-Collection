.class public LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;
.super Ljava/lang/Object;


# static fields
.field static final executor:Ljava/util/concurrent/Executor;

.field static final handler:Landroid/os/Handler;

.field static runnable:Ljava/lang/Runnable;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Landroid/os/Handler;

    invoke-static {}, Landroid/os/Looper;->getMainLooper()Landroid/os/Looper;

    move-result-object v1

    invoke-direct {v0, v1}, Landroid/os/Handler;-><init>(Landroid/os/Looper;)V

    sput-object v0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->handler:Landroid/os/Handler;

    invoke-static {}, Ljava/util/concurrent/Executors;->newSingleThreadExecutor()Ljava/util/concurrent/ExecutorService;

    move-result-object v0

    sput-object v0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->executor:Ljava/util/concurrent/Executor;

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

.method public static eMPqp7()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->handler:Landroid/os/Handler;

    sget-object v1, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->runnable:Ljava/lang/Runnable;

    invoke-virtual {v0, v1}, Landroid/os/Handler;->removeCallbacks(Ljava/lang/Runnable;)V

    return-void
.end method

.method public static x8EDL8(Ljava/time/Instant;LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->getInstance()LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object v0

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/bZ9BS2;->getContext()Landroid/content/Context;

    move-result-object v1

    invoke-virtual {v0, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->init(Landroid/content/Context;)LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;

    move-result-object v0

    const/4 v1, 0x1

    invoke-static {v1}, Ljava/lang/Boolean;->valueOf(Z)Ljava/lang/Boolean;

    move-result-object v1

    const-string v2, "DD0nz"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual {v0, v2, v1}, LvUK9P3/cpB543/pWL1t3/zQOAa7/vvj7Y3;->putBooleanValue(Ljava/lang/String;Ljava/lang/Boolean;)V

    new-instance v0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;

    invoke-direct {v0, p0, p1}, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;-><init>(Ljava/time/Instant;LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;)V

    sput-object v0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->runnable:Ljava/lang/Runnable;

    sget-object p0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->executor:Ljava/util/concurrent/Executor;

    invoke-interface {p0, v0}, Ljava/util/concurrent/Executor;->execute(Ljava/lang/Runnable;)V

    return-void
.end method
