.class LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->x8EDL8(Ljava/time/Instant;LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$amlaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;

.field final synthetic val$start:Ljava/time/Instant;


# direct methods
.method constructor <init>(Ljava/time/Instant;LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;)V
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
    iput-object p1, p0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;->val$start:Ljava/time/Instant;

    iput-object p2, p0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;->val$amlaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Ljava/time/Instant;->now()Ljava/time/Instant;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;->val$start:Ljava/time/Instant;

    invoke-static {v1, v0}, Ljava/time/Duration;->between(Ljava/time/temporal/Temporal;Ljava/time/temporal/Temporal;)Ljava/time/Duration;

    move-result-object v0

    invoke-virtual {v0}, Ljava/time/Duration;->toMinutes()J

    move-result-wide v0

    const-wide/16 v2, 0x0

    cmp-long v4, v0, v2

    if-eqz v4, :cond_1

    const-wide/16 v4, 0x3c

    cmp-long v4, v0, v4

    if-gez v4, :cond_1

    const-wide/16 v4, 0x6

    rem-long/2addr v0, v4

    cmp-long v0, v0, v2

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4$1;->val$amlaModel:LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;

    invoke-virtual {v0}, LvUK9P3/vj/teUXU7/sglHE9/cNqDx3/iBLEt7;->getAmlaRefreshToken()V

    :cond_1
    invoke-static {}, Landroid/os/SystemClock;->uptimeMillis()J

    move-result-wide v0

    const-wide/32 v2, 0xea60

    rem-long v4, v0, v2

    sub-long/2addr v2, v4

    add-long/2addr v0, v2

    sget-object v2, LvUK9P3/vj/teUXU7/zQOAa7/pGIMr4;->handler:Landroid/os/Handler;

    invoke-virtual {v2, p0, v0, v1}, Landroid/os/Handler;->postAtTime(Ljava/lang/Runnable;J)Z

    return-void
.end method
