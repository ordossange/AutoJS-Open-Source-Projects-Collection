.class abstract Lcom/google/firebase/database/core/ValueProvider;
.super Ljava/lang/Object;
.source "ValueProvider.java"


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        Lcom/google/firebase/database/core/ValueProvider$DeferredValueProvider;,
        Lcom/google/firebase/database/core/ValueProvider$ExistingValueProvider;
    }
.end annotation


# direct methods
.method constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 29
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public abstract getImmediateChild(Lcom/google/firebase/database/snapshot/ChildKey;)Lcom/google/firebase/database/core/ValueProvider;
.end method

.method public abstract node()Lcom/google/firebase/database/snapshot/Node;
.end method
