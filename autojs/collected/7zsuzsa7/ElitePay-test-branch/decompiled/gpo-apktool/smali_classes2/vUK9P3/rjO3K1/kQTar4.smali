.class public final LvUK9P3/rjO3K1/kQTar4;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/rjO3K1/cbZ1a2;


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
.method public encode(Ljava/lang/String;LvUK9P3/rjO3K1/cytUt9;II)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v5, 0x0

    move-object v0, p0

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    invoke-virtual/range {v0 .. v5}, LvUK9P3/rjO3K1/kQTar4;->encode(Ljava/lang/String;LvUK9P3/rjO3K1/cytUt9;IILjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    return-object p1
.end method

.method public encode(Ljava/lang/String;LvUK9P3/rjO3K1/cytUt9;IILjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 6
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/String;",
            "LvUK9P3/rjO3K1/cytUt9;",
            "II",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/iyFqk4;",
            "*>;)",
            "LvUK9P3/rjO3K1/qHTYW2/fV5820;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/nSvS64/oRIfu5;

    invoke-direct {v0}, LvUK9P3/rjO3K1/nSvS64/oRIfu5;-><init>()V

    move-object v1, p1

    move-object v2, p2

    move v3, p3

    move v4, p4

    move-object v5, p5

    invoke-interface/range {v0 .. v5}, LvUK9P3/rjO3K1/cbZ1a2;->encode(Ljava/lang/String;LvUK9P3/rjO3K1/cytUt9;IILjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    return-object p1
.end method

.method public encode([BII)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/wRtqD0;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/nSvS64/oRIfu5;

    invoke-direct {v0}, LvUK9P3/rjO3K1/nSvS64/oRIfu5;-><init>()V

    invoke-interface {v0, p1, p2, p3}, LvUK9P3/rjO3K1/cbZ1a2;->encode([BII)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    return-object p1
.end method
