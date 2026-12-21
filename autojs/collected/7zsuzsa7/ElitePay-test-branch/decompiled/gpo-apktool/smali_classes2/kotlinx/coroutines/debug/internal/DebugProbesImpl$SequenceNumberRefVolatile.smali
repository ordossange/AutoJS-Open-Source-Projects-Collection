.class synthetic Lkotlinx/coroutines/debug/internal/DebugProbesImpl$SequenceNumberRefVolatile;
.super Ljava/lang/Object;


# instance fields
.field volatile sequenceNumber:J


# direct methods
.method public constructor <init>(J)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-wide p1, p0, Lkotlinx/coroutines/debug/internal/DebugProbesImpl$SequenceNumberRefVolatile;->sequenceNumber:J

    return-void
.end method
