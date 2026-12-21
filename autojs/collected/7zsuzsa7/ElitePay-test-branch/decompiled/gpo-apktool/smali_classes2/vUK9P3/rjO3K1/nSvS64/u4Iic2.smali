.class public LvUK9P3/rjO3K1/nSvS64/u4Iic2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/rjO3K1/ctxcQ4;


# static fields
.field private static final NO_POINTS:[LvUK9P3/rjO3K1/czfy12;


# instance fields
.field private final decoder:LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    new-array v0, v0, [LvUK9P3/rjO3K1/czfy12;

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->NO_POINTS:[LvUK9P3/rjO3K1/czfy12;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;

    invoke-direct {v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;-><init>()V

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->decoder:LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;

    return-void
.end method

.method private static extractPureBits(LvUK9P3/rjO3K1/qHTYW2/fV5820;)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 11
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getTopLeftOnBit()[I

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getBottomRightOnBit()[I

    move-result-object v1

    if-eqz v0, :cond_d

    if-eqz v1, :cond_d

    invoke-static {v0, p0}, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->moduleSize([ILvUK9P3/rjO3K1/qHTYW2/fV5820;)F

    move-result v2

    const/4 v3, 0x1

    aget v4, v0, v3

    aget v5, v1, v3

    const/4 v6, 0x0

    aget v0, v0, v6

    aget v1, v1, v6

    if-ge v0, v1, :cond_c

    if-ge v4, v5, :cond_c

    sub-int v7, v5, v4

    sub-int v8, v1, v0

    if-eq v7, v8, :cond_2

    add-int v1, v0, v7

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v8

    if-ge v1, v8, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_2
    :goto_1
    sub-int v8, v1, v0

    add-int/2addr v8, v3

    int-to-float v8, v8

    div-float/2addr v8, v2

    invoke-static {v8}, Ljava/lang/Math;->round(F)I

    move-result v8

    add-int/2addr v7, v3

    int-to-float v3, v7

    div-float/2addr v3, v2

    invoke-static {v3}, Ljava/lang/Math;->round(F)I

    move-result v3

    if-lez v8, :cond_b

    if-lez v3, :cond_b

    if-ne v3, v8, :cond_a

    const/high16 v7, 0x40000000    # 2.0f

    div-float v7, v2, v7

    float-to-int v7, v7

    add-int/2addr v4, v7

    add-int/2addr v0, v7

    add-int/lit8 v9, v8, -0x1

    int-to-float v9, v9

    mul-float/2addr v9, v2

    float-to-int v9, v9

    add-int/2addr v9, v0

    sub-int/2addr v9, v1

    if-lez v9, :cond_4

    if-gt v9, v7, :cond_3

    sub-int/2addr v0, v9

    goto :goto_2

    :cond_3
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_4
    :goto_2
    add-int/lit8 v1, v3, -0x1

    int-to-float v1, v1

    mul-float/2addr v1, v2

    float-to-int v1, v1

    add-int/2addr v1, v4

    sub-int/2addr v1, v5

    if-lez v1, :cond_6

    if-gt v1, v7, :cond_5

    sub-int/2addr v4, v1

    goto :goto_3

    :cond_5
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_6
    :goto_3
    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v1, v8, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    move v5, v6

    :goto_4
    if-lt v5, v3, :cond_7

    return-object v1

    :cond_7
    int-to-float v7, v5

    mul-float/2addr v7, v2

    float-to-int v7, v7

    add-int/2addr v7, v4

    move v9, v6

    :goto_5
    if-lt v9, v8, :cond_8

    add-int/lit8 v5, v5, 0x1

    goto :goto_4

    :cond_8
    int-to-float v10, v9

    mul-float/2addr v10, v2

    float-to-int v10, v10

    add-int/2addr v10, v0

    invoke-virtual {p0, v10, v7}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v10

    if-eqz v10, :cond_9

    invoke-virtual {v1, v9, v5}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->set(II)V

    :cond_9
    add-int/lit8 v9, v9, 0x1

    goto :goto_5

    :cond_a
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_b
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_c
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_d
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0
.end method

.method private static moduleSize([ILvUK9P3/rjO3K1/qHTYW2/fV5820;)F
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v1

    const/4 v2, 0x0

    aget v3, p0, v2

    const/4 v4, 0x1

    aget v5, p0, v4

    move v6, v2

    :goto_1
    if-ge v3, v1, :cond_4

    if-lt v5, v0, :cond_1

    goto :goto_2

    :cond_1
    invoke-virtual {p1, v3, v5}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v7

    if-eq v4, v7, :cond_3

    add-int/lit8 v6, v6, 0x1

    const/4 v7, 0x5

    if-ne v6, v7, :cond_2

    goto :goto_2

    :cond_2
    xor-int/lit8 v4, v4, 0x1

    :cond_3
    add-int/lit8 v3, v3, 0x1

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    if-eq v3, v1, :cond_5

    if-eq v5, v0, :cond_5

    aget p0, p0, v2

    sub-int/2addr v3, p0

    int-to-float p0, v3

    const/high16 p1, 0x40e00000    # 7.0f

    div-float/2addr p0, p1

    return p0

    :cond_5
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0
.end method


# virtual methods
.method public decode(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;,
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

    invoke-virtual {p0, p1, v0}, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->decode(LvUK9P3/rjO3K1/hq2qC5;Ljava/util/Map;)LvUK9P3/rjO3K1/xzUwl8;

    move-result-object p1

    return-object p1
.end method

.method public final decode(LvUK9P3/rjO3K1/hq2qC5;Ljava/util/Map;)LvUK9P3/rjO3K1/xzUwl8;
    .locals 5
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/rjO3K1/hq2qC5;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/xzUwl8;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;,
            Ljava/lang/Exception;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_1

    sget-object v0, LvUK9P3/rjO3K1/hkbHZ8;->PURE_BARCODE:LvUK9P3/rjO3K1/hkbHZ8;

    invoke-interface {p2, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    if-eqz v0, :cond_1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/hq2qC5;->getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->extractPureBits(LvUK9P3/rjO3K1/qHTYW2/fV5820;)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->decoder:LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode(LvUK9P3/rjO3K1/qHTYW2/fV5820;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p1

    sget-object p2, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->NO_POINTS:[LvUK9P3/rjO3K1/czfy12;

    goto :goto_1

    :cond_1
    new-instance v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;

    invoke-virtual {p1}, LvUK9P3/rjO3K1/hq2qC5;->getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p1

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V

    invoke-virtual {v0, p2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->detect(Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/ebYcm4;

    move-result-object p1

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->decoder:LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;->getBits()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v1

    invoke-virtual {v0, v1, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;->decode(LvUK9P3/rjO3K1/qHTYW2/fV5820;Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/oHvWp5;

    move-result-object p2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;->getPoints()[LvUK9P3/rjO3K1/czfy12;

    move-result-object p1

    move-object v4, p2

    move-object p2, p1

    move-object p1, v4

    :goto_1
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getOther()Ljava/lang/Object;

    move-result-object v0

    instance-of v0, v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;

    if-eqz v0, :cond_2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getOther()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;

    invoke-virtual {v0, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aAJdv6;->applyMirroredCorrection([LvUK9P3/rjO3K1/czfy12;)V

    :cond_2
    new-instance v0, LvUK9P3/rjO3K1/xzUwl8;

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getText()Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getRawBytes()[B

    move-result-object v2

    sget-object v3, LvUK9P3/rjO3K1/cytUt9;->QR_CODE:LvUK9P3/rjO3K1/cytUt9;

    invoke-direct {v0, v1, v2, p2, v3}, LvUK9P3/rjO3K1/xzUwl8;-><init>(Ljava/lang/String;[B[LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/cytUt9;)V

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getByteSegments()Ljava/util/List;

    move-result-object p2

    if-eqz p2, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/wBOF22;->BYTE_SEGMENTS:LvUK9P3/rjO3K1/wBOF22;

    invoke-virtual {v0, v1, p2}, LvUK9P3/rjO3K1/xzUwl8;->putMetadata(LvUK9P3/rjO3K1/wBOF22;Ljava/lang/Object;)V

    :cond_3
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getECLevel()Ljava/lang/String;

    move-result-object p2

    if-eqz p2, :cond_4

    sget-object v1, LvUK9P3/rjO3K1/wBOF22;->ERROR_CORRECTION_LEVEL:LvUK9P3/rjO3K1/wBOF22;

    invoke-virtual {v0, v1, p2}, LvUK9P3/rjO3K1/xzUwl8;->putMetadata(LvUK9P3/rjO3K1/wBOF22;Ljava/lang/Object;)V

    :cond_4
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->hasStructuredAppend()Z

    move-result p2

    if-eqz p2, :cond_5

    sget-object p2, LvUK9P3/rjO3K1/wBOF22;->STRUCTURED_APPEND_SEQUENCE:LvUK9P3/rjO3K1/wBOF22;

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getStructuredAppendSequenceNumber()I

    move-result v1

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, p2, v1}, LvUK9P3/rjO3K1/xzUwl8;->putMetadata(LvUK9P3/rjO3K1/wBOF22;Ljava/lang/Object;)V

    sget-object p2, LvUK9P3/rjO3K1/wBOF22;->STRUCTURED_APPEND_PARITY:LvUK9P3/rjO3K1/wBOF22;

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/oHvWp5;->getStructuredAppendParity()I

    move-result p1

    invoke-static {p1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p1

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/xzUwl8;->putMetadata(LvUK9P3/rjO3K1/wBOF22;Ljava/lang/Object;)V

    :cond_5
    return-object v0
.end method

.method protected final getDecoder()LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/u4Iic2;->decoder:LvUK9P3/rjO3K1/nSvS64/dTapl3/sX8Px0;

    return-object v0
.end method

.method public reset()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
