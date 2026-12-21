.class public Lcom/google/firebase/database/core/ThreadBackgroundExecutor;
.super Ljava/lang/Object;
.source "ThreadBackgroundExecutor.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 18
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
