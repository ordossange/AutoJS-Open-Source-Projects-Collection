.class abstract Lcom/bumptech/glide/repackaged/com/google/common/collect/ImmutableSortedSetFauxverideShim;
.super Lcom/bumptech/glide/repackaged/com/google/common/collect/ImmutableSet;
.source "ImmutableSortedSetFauxverideShim.java"


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "<E:",
        "Ljava/lang/Object;",
        ">",
        "Lcom/bumptech/glide/repackaged/com/google/common/collect/ImmutableSet<",
        "TE;>;"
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

    .line 35
    :goto_0
    invoke-direct {p0}, Lcom/bumptech/glide/repackaged/com/google/common/collect/ImmutableSet;-><init>()V

    return-void
.end method
