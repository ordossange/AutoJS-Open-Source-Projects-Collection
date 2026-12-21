.class public final LvUK9P3/rjO3K1/nSvS64/oRIfu5;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/rjO3K1/cbZ1a2;


# static fields
.field private static final QUIET_ZONE_SIZE:I = 0x4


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

.method private static renderResult(LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;III)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->getMatrix()LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    move-result-object p0

    if-eqz p0, :cond_4

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;->getWidth()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;->getHeight()I

    move-result v1

    mul-int/lit8 p3, p3, 0x2

    add-int v2, v0, p3

    add-int/2addr p3, v1

    invoke-static {p1, v2}, Ljava/lang/Math;->max(II)I

    move-result p1

    invoke-static {p2, p3}, Ljava/lang/Math;->max(II)I

    move-result p2

    div-int v2, p1, v2

    div-int p3, p2, p3

    invoke-static {v2, p3}, Ljava/lang/Math;->min(II)I

    move-result p3

    mul-int v2, v0, p3

    sub-int v2, p1, v2

    div-int/lit8 v2, v2, 0x2

    mul-int v3, v1, p3

    sub-int v3, p2, v3

    div-int/lit8 v3, v3, 0x2

    new-instance v4, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v4, p1, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    const/4 p1, 0x0

    move p2, p1

    :goto_1
    if-lt p2, v1, :cond_1

    return-object v4

    :cond_1
    move v5, p1

    move v6, v2

    :goto_2
    if-lt v5, v0, :cond_2

    add-int/lit8 p2, p2, 0x1

    add-int/2addr v3, p3

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v5, p2}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;->get(II)B

    move-result v7

    const/4 v8, 0x1

    if-ne v7, v8, :cond_3

    invoke-virtual {v4, v6, v3, p3, p3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->setRegion(IIII)V

    :cond_3
    add-int/lit8 v5, v5, 0x1

    add-int/2addr v6, p3

    goto :goto_2

    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0}, Ljava/lang/IllegalStateException;-><init>()V

    throw p0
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

    invoke-virtual/range {v0 .. v5}, LvUK9P3/rjO3K1/nSvS64/oRIfu5;->encode(Ljava/lang/String;LvUK9P3/rjO3K1/cytUt9;IILjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    return-object p1
.end method

.method public encode(Ljava/lang/String;LvUK9P3/rjO3K1/cytUt9;IILjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 2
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
    invoke-virtual {p1}, Ljava/lang/String;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_5

    sget-object v0, LvUK9P3/rjO3K1/cytUt9;->QR_CODE:LvUK9P3/rjO3K1/cytUt9;

    if-ne p2, v0, :cond_4

    if-ltz p3, :cond_3

    if-ltz p4, :cond_3

    sget-object p2, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->L:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    const/4 v0, 0x4

    if-eqz p5, :cond_2

    sget-object v1, LvUK9P3/rjO3K1/iyFqk4;->ERROR_CORRECTION:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p5, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_1

    sget-object p2, LvUK9P3/rjO3K1/iyFqk4;->ERROR_CORRECTION:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p5, p2}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-static {p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->valueOf(Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    move-result-object p2

    :cond_1
    sget-object v1, LvUK9P3/rjO3K1/iyFqk4;->MARGIN:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p5, v1}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_2

    sget-object v0, LvUK9P3/rjO3K1/iyFqk4;->MARGIN:LvUK9P3/rjO3K1/iyFqk4;

    invoke-interface {p5, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/Object;->toString()Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Ljava/lang/Integer;->parseInt(Ljava/lang/String;)I

    move-result v0

    :cond_2
    invoke-static {p1, p2, p5}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->encode(Ljava/lang/String;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;Ljava/util/Map;)LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;

    move-result-object p1

    invoke-static {p1, p3, p4, v0}, LvUK9P3/rjO3K1/nSvS64/oRIfu5;->renderResult(LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;III)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    return-object p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string p5, "Dnsn"

    invoke-static/range {p5 .. p5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p5

    invoke-direct {p2, p5}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    const/16 p3, 0x78

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p4}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p3, Ljava/lang/StringBuilder;

    const-string p4, "DnsD"

    invoke-static/range {p4 .. p4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p4

    invoke-direct {p3, p4}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p3, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Dns7"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public encode([BII)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 2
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
    if-eqz p1, :cond_2

    if-ltz p2, :cond_1

    if-ltz p3, :cond_1

    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->L:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    const/4 v1, 0x4

    invoke-static {p1, v0}, LvUK9P3/rjO3K1/nSvS64/e9Jir2/mqde93;->encode([BLvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;

    move-result-object p1

    invoke-static {p1, p2, p3, v1}, LvUK9P3/rjO3K1/nSvS64/oRIfu5;->renderResult(LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;III)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    return-object p1

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Dns8"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {v0, p2}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    const/16 v0, 0x78

    invoke-virtual {p2, v0}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2, p3}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    move-result-object p2

    invoke-virtual {p2}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "Dnse"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
