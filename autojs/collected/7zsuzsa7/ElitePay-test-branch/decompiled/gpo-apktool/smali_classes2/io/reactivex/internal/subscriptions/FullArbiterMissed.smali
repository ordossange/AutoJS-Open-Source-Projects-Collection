.class Lio/reactivex/internal/subscriptions/FullArbiterMissed;
.super Lio/reactivex/internal/subscriptions/FullArbiterPad1;
.source "FullArbiter.java"


# instance fields
.field final missedRequested:Ljava/util/concurrent/atomic/AtomicLong;


# direct methods
.method constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 224
    :goto_0
    invoke-direct {p0}, Lio/reactivex/internal/subscriptions/FullArbiterPad1;-><init>()V

    .line 225
    new-instance v0, Ljava/util/concurrent/atomic/AtomicLong;

    invoke-direct {v0}, Ljava/util/concurrent/atomic/AtomicLong;-><init>()V

    iput-object v0, p0, Lio/reactivex/internal/subscriptions/FullArbiterMissed;->missedRequested:Ljava/util/concurrent/atomic/AtomicLong;

    return-void
.end method
