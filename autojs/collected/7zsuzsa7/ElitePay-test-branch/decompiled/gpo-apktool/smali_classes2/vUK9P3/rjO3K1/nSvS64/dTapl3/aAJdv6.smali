.class public final LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;
.super Ljava/lang/Object;


# instance fields
.field private final mirrored:Z


# direct methods
.method constructor <init>(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-boolean p1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;->mirrored:Z

    return-void
.end method


# virtual methods
.method public applyMirroredCorrection([LvUK9P3/rjO3K1/czfy12;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;->mirrored:Z

    if-eqz v0, :cond_2

    if-eqz p1, :cond_2

    array-length v0, p1

    const/4 v1, 0x3

    if-ge v0, v1, :cond_1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    aget-object v1, p1, v0

    const/4 v2, 0x2

    aget-object v3, p1, v2

    aput-object v3, p1, v0

    aput-object v1, p1, v2

    :cond_2
    :goto_1
    return-void
.end method

.method public isMirrored()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;->mirrored:Z

    return v0
.end method
