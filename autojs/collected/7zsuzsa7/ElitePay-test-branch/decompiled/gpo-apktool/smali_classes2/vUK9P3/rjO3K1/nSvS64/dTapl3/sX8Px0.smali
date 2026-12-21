.class public final LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;
.super Ljava/lang/Object;


# instance fields
.field private final rsDecoder:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;


# direct methods
.method public constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;

    sget-object v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->QR_CODE_FIELD_256:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-direct {v0, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;)V

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->rsDecoder:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;

    return-void
.end method

.method private correctErrors([BI)V
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/tqs8Q3;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p1

    new-array v1, v0, [I

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-lt v3, v0, :cond_2

    :try_start_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->rsDecoder:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;

    array-length v3, p1

    sub-int/2addr v3, p2

    invoke-virtual {v0, v1, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->decode([II)V
    :try_end_0
    .catch LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3; {:try_start_0 .. :try_end_0} :catch_0

    :goto_2
    if-lt v2, p2, :cond_1

    return-void

    :cond_1
    aget v0, v1, v2

    int-to-byte v0, v0

    aput-byte v0, p1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :catch_0
    invoke-static {}, LvUK9P3/rjO3K1/tqs8Q3;->getChecksumInstance()LvUK9P3/rjO3K1/tqs8Q3;

    move-result-object p1

    throw p1

    :cond_2
    aget-byte v4, p1, v3

    and-int/lit16 v4, v4, 0xff

    aput v4, v1, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1
.end method

.method private decode(LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;
    .locals 12
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/qHTYW2/oHvWp5;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;,
            LvUK9P3/rjO3K1/tqs8Q3;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readVersion()LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readFormatInformation()LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    move-result-object v1

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;->getErrorCorrectionLevel()LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readCodewords()[B

    move-result-object p1

    invoke-static {p1, v0, v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->getDataBlocks([BLvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)[LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;

    move-result-object p1

    array-length v2, p1

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    :goto_1
    if-lt v4, v2, :cond_3

    new-array v6, v5, [B

    array-length v7, p1

    move v2, v3

    move v8, v2

    :goto_2
    if-lt v8, v7, :cond_1

    invoke-static {v6, v0, v1, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nUCel5;->decode([BLvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p1

    return-object p1

    :cond_1
    aget-object v4, p1, v8

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->getCodewords()[B

    move-result-object v9

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->getNumDataCodewords()I

    move-result v10

    invoke-direct {p0, v9, v10}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->correctErrors([BI)V

    move v4, v3

    :goto_3
    if-lt v4, v10, :cond_2

    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_2
    add-int/lit8 v5, v2, 0x1

    aget-byte v11, v9, v4

    aput-byte v11, v6, v2

    add-int/lit8 v4, v4, 0x1

    move v2, v5

    goto :goto_3

    :cond_3
    aget-object v6, p1, v4

    invoke-virtual {v6}, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->getNumDataCodewords()I

    move-result v6

    add-int/2addr v5, v6

    add-int/lit8 v4, v4, 0x1

    goto :goto_1
.end method


# virtual methods
.method public decode(LvUK9P3/rjO3K1/qHTYW2/fV5820;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode(LvUK9P3/rjO3K1/qHTYW2/fV5820;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p1

    return-object p1
.end method

.method public decode(LvUK9P3/rjO3K1/qHTYW2/fV5820;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/rjO3K1/qHTYW2/fV5820;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/qHTYW2/oHvWp5;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V

    :try_start_0
    invoke-direct {p0, v0, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode(LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p1
    :try_end_0
    .catch LvUK9P3/rjO3K1/kyUdo5; {:try_start_0 .. :try_end_0} :catch_0
    .catch LvUK9P3/rjO3K1/tqs8Q3; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->remask()V

    const/4 p1, 0x1

    invoke-virtual {v0, p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->setMirror(Z)V

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readVersion()LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readFormatInformation()LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->mirror()V

    invoke-direct {p0, v0, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode(LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p2

    new-instance v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;-><init>(Z)V

    invoke-virtual {p2, v0}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->setOther(Ljava/lang/Object;)V

    return-object p2
.end method

.method public decode([[Z)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, p1, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode([[ZLjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p1

    return-object p1
.end method

.method public decode([[ZLjava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "([[Z",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/qHTYW2/oHvWp5;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->parse([[Z)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    invoke-virtual {p0, p1, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode(LvUK9P3/rjO3K1/qHTYW2/fV5820;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p1

    return-object p1
.end method
