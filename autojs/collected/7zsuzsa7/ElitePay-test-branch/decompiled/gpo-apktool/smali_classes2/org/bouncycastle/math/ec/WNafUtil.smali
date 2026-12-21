.class public abstract Lorg/bouncycastle/math/ec/WNafUtil;
.super Ljava/lang/Object;
.source "WNafUtil.java"


# static fields
.field private static DEFAULT_WINDOW_SIZE_CUTOFFS:[I


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x6

    .line 7
    new-array v0, v0, [I

    fill-array-data v0, :array_0

    sput-object v0, Lorg/bouncycastle/math/ec/WNafUtil;->DEFAULT_WINDOW_SIZE_CUTOFFS:[I

    return-void

    :array_0
    .array-data 4
        0xd
        0x29
        0x79
        0x151
        0x381
        0x901
    .end array-data
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 5
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static generateCompactNaf(Ljava/math/BigInteger;)[I
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 11
    :goto_0
    invoke-virtual {p0}, Ljava/math/BigInteger;->bitLength()I

    move-result v0

    ushr-int/lit8 v0, v0, 0x10

    if-nez v0, :cond_5

    const/4 v0, 0x1

    .line 16
    invoke-virtual {p0, v0}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {v1, p0}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v1

    .line 18
    invoke-virtual {v1}, Ljava/math/BigInteger;->bitLength()I

    move-result v2

    add-int/lit8 v3, v2, -0x1

    shr-int/2addr v2, v0

    .line 19
    new-array v4, v2, [I

    const/4 v5, 0x0

    move v6, v0

    move v7, v5

    move v8, v7

    :goto_1
    if-le v6, v3, :cond_2

    if-le v2, v7, :cond_1

    .line 41
    invoke-static {v4, v7}, Lorg/bouncycastle/math/ec/WNafUtil;->trim([II)[I

    move-result-object v4

    :cond_1
    return-object v4

    .line 24
    :cond_2
    invoke-virtual {v1, v6}, Ljava/math/BigInteger;->testBit(I)Z

    move-result v9

    .line 25
    invoke-virtual {p0, v6}, Ljava/math/BigInteger;->testBit(I)Z

    move-result v10

    if-ne v9, v10, :cond_3

    add-int/lit8 v8, v8, 0x1

    goto :goto_3

    :cond_3
    if-eqz v10, :cond_4

    const/4 v9, -0x1

    goto :goto_2

    :cond_4
    move v9, v0

    :goto_2
    add-int/lit8 v10, v7, 0x1

    shl-int/lit8 v9, v9, 0x10

    or-int/2addr v8, v9

    .line 34
    aput v8, v4, v7

    move v8, v5

    move v7, v10

    :goto_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    .line 13
    :cond_5
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string v0, "\'k\' must have bitlength < 2^16"

    invoke-direct {p0, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static generateCompactWindowNaf(ILjava/math/BigInteger;)[I
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    if-ne p0, v0, :cond_1

    .line 51
    invoke-static {p1}, Lorg/bouncycastle/math/ec/WNafUtil;->generateCompactNaf(Ljava/math/BigInteger;)[I

    move-result-object p0

    return-object p0

    :cond_1
    if-lt p0, v0, :cond_a

    const/16 v0, 0x10

    if-gt p0, v0, :cond_a

    .line 58
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    move-result v1

    ushr-int/2addr v1, v0

    if-nez v1, :cond_9

    .line 63
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    move-result v1

    div-int/2addr v1, p0

    const/4 v2, 0x1

    add-int/2addr v1, v2

    new-array v3, v1, [I

    shl-int v4, v2, p0

    add-int/lit8 v5, v4, -0x1

    ushr-int/lit8 v6, v4, 0x1

    const/4 v7, 0x0

    move v8, v7

    move v9, v8

    move v10, v9

    .line 73
    :goto_1
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    move-result v11

    if-le v8, v11, :cond_3

    if-le v1, v10, :cond_2

    .line 103
    invoke-static {v3, v10}, Lorg/bouncycastle/math/ec/WNafUtil;->trim([II)[I

    move-result-object v3

    :cond_2
    return-object v3

    .line 75
    :cond_3
    invoke-virtual {p1, v8}, Ljava/math/BigInteger;->testBit(I)Z

    move-result v11

    if-ne v11, v9, :cond_4

    add-int/lit8 v8, v8, 0x1

    goto :goto_1

    .line 81
    :cond_4
    invoke-virtual {p1, v8}, Ljava/math/BigInteger;->shiftRight(I)Ljava/math/BigInteger;

    move-result-object p1

    .line 83
    invoke-virtual {p1}, Ljava/math/BigInteger;->intValue()I

    move-result v11

    and-int/2addr v11, v5

    if-eqz v9, :cond_5

    add-int/lit8 v11, v11, 0x1

    :cond_5
    and-int v9, v11, v6

    if-eqz v9, :cond_6

    move v9, v2

    goto :goto_2

    :cond_6
    move v9, v7

    :goto_2
    if-eqz v9, :cond_7

    sub-int/2addr v11, v4

    :cond_7
    if-lez v10, :cond_8

    add-int/lit8 v8, v8, -0x1

    :cond_8
    add-int/lit8 v12, v10, 0x1

    shl-int/2addr v11, v0

    or-int/2addr v8, v11

    .line 96
    aput v8, v3, v10

    move v8, p0

    move v10, v12

    goto :goto_1

    .line 60
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "\'k\' must have bitlength < 2^16"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 56
    :cond_a
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "\'width\' must be in the range [2, 16]"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static generateJSF(Ljava/math/BigInteger;Ljava/math/BigInteger;)[B
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 111
    :goto_0
    invoke-virtual {p0}, Ljava/math/BigInteger;->bitLength()I

    move-result v0

    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    move-result v1

    invoke-static {v0, v1}, Ljava/lang/Math;->max(II)I

    move-result v0

    const/4 v1, 0x1

    add-int/2addr v0, v1

    .line 112
    new-array v2, v0, [B

    const/4 v3, 0x0

    move v4, v3

    move v5, v4

    .line 117
    :goto_1
    invoke-virtual {p0}, Ljava/math/BigInteger;->signum()I

    move-result v6

    if-gtz v6, :cond_2

    invoke-virtual {p1}, Ljava/math/BigInteger;->signum()I

    move-result v6

    if-gtz v6, :cond_2

    if-gtz v3, :cond_2

    if-gtz v4, :cond_2

    if-le v0, v5, :cond_1

    .line 159
    invoke-static {v2, v5}, Lorg/bouncycastle/math/ec/WNafUtil;->trim([BI)[B

    move-result-object v2

    :cond_1
    return-object v2

    .line 119
    :cond_2
    invoke-virtual {p0}, Ljava/math/BigInteger;->intValue()I

    move-result v6

    add-int/2addr v6, v3

    and-int/lit8 v7, v6, 0x7

    invoke-virtual {p1}, Ljava/math/BigInteger;->intValue()I

    move-result v8

    add-int/2addr v8, v4

    and-int/lit8 v9, v8, 0x7

    and-int/lit8 v10, v6, 0x1

    const/4 v11, 0x4

    const/4 v12, 0x2

    if-eqz v10, :cond_3

    and-int/lit8 v13, v6, 0x2

    sub-int/2addr v10, v13

    add-int/2addr v7, v10

    if-ne v7, v11, :cond_3

    and-int/lit8 v7, v8, 0x3

    if-ne v7, v12, :cond_3

    neg-int v10, v10

    :cond_3
    and-int/lit8 v7, v8, 0x1

    if-eqz v7, :cond_4

    and-int/lit8 v8, v8, 0x2

    sub-int/2addr v7, v8

    add-int/2addr v9, v7

    if-ne v9, v11, :cond_4

    and-int/lit8 v6, v6, 0x3

    if-ne v6, v12, :cond_4

    neg-int v7, v7

    :cond_4
    shl-int/lit8 v6, v3, 0x1

    add-int/lit8 v8, v10, 0x1

    if-ne v6, v8, :cond_5

    rsub-int/lit8 v3, v3, 0x1

    :cond_5
    shl-int/lit8 v6, v4, 0x1

    add-int/lit8 v8, v7, 0x1

    if-ne v6, v8, :cond_6

    rsub-int/lit8 v4, v4, 0x1

    .line 150
    :cond_6
    invoke-virtual {p0, v1}, Ljava/math/BigInteger;->shiftRight(I)Ljava/math/BigInteger;

    move-result-object p0

    .line 151
    invoke-virtual {p1, v1}, Ljava/math/BigInteger;->shiftRight(I)Ljava/math/BigInteger;

    move-result-object p1

    add-int/lit8 v6, v5, 0x1

    shl-int/lit8 v8, v10, 0x4

    and-int/lit8 v7, v7, 0xf

    or-int/2addr v7, v8

    int-to-byte v7, v7

    .line 153
    aput-byte v7, v2, v5

    move v5, v6

    goto :goto_1
.end method

.method public static generateNaf(Ljava/math/BigInteger;)[B
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    .line 167
    invoke-virtual {p0, v0}, Ljava/math/BigInteger;->shiftLeft(I)Ljava/math/BigInteger;

    move-result-object v1

    invoke-virtual {v1, p0}, Ljava/math/BigInteger;->add(Ljava/math/BigInteger;)Ljava/math/BigInteger;

    move-result-object v1

    .line 169
    invoke-virtual {v1}, Ljava/math/BigInteger;->bitLength()I

    move-result v2

    sub-int/2addr v2, v0

    .line 170
    new-array v3, v2, [B

    move v4, v0

    :goto_1
    if-le v4, v2, :cond_1

    return-object v3

    .line 174
    :cond_1
    invoke-virtual {v1, v4}, Ljava/math/BigInteger;->testBit(I)Z

    move-result v5

    .line 175
    invoke-virtual {p0, v4}, Ljava/math/BigInteger;->testBit(I)Z

    move-result v6

    add-int/lit8 v7, v4, -0x1

    if-ne v5, v6, :cond_2

    const/4 v5, 0x0

    goto :goto_2

    :cond_2
    if-eqz v6, :cond_3

    const/4 v5, -0x1

    goto :goto_2

    :cond_3
    move v5, v0

    :goto_2
    int-to-byte v5, v5

    .line 177
    aput-byte v5, v3, v7

    add-int/lit8 v4, v4, 0x1

    goto :goto_1
.end method

.method public static generateWindowNaf(ILjava/math/BigInteger;)[B
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x2

    if-ne p0, v0, :cond_1

    .line 199
    invoke-static {p1}, Lorg/bouncycastle/math/ec/WNafUtil;->generateNaf(Ljava/math/BigInteger;)[B

    move-result-object p0

    return-object p0

    :cond_1
    if-lt p0, v0, :cond_9

    const/16 v0, 0x8

    if-gt p0, v0, :cond_9

    .line 207
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    move-result v0

    const/4 v1, 0x1

    add-int/2addr v0, v1

    new-array v2, v0, [B

    shl-int v3, v1, p0

    add-int/lit8 v4, v3, -0x1

    ushr-int/lit8 v5, v3, 0x1

    const/4 v6, 0x0

    move v7, v6

    move v8, v7

    move v9, v8

    .line 217
    :goto_1
    invoke-virtual {p1}, Ljava/math/BigInteger;->bitLength()I

    move-result v10

    if-le v7, v10, :cond_3

    if-le v0, v9, :cond_2

    .line 247
    invoke-static {v2, v9}, Lorg/bouncycastle/math/ec/WNafUtil;->trim([BI)[B

    move-result-object v2

    :cond_2
    return-object v2

    .line 219
    :cond_3
    invoke-virtual {p1, v7}, Ljava/math/BigInteger;->testBit(I)Z

    move-result v10

    if-ne v10, v8, :cond_4

    add-int/lit8 v7, v7, 0x1

    goto :goto_1

    .line 225
    :cond_4
    invoke-virtual {p1, v7}, Ljava/math/BigInteger;->shiftRight(I)Ljava/math/BigInteger;

    move-result-object p1

    .line 227
    invoke-virtual {p1}, Ljava/math/BigInteger;->intValue()I

    move-result v10

    and-int/2addr v10, v4

    if-eqz v8, :cond_5

    add-int/lit8 v10, v10, 0x1

    :cond_5
    and-int v8, v10, v5

    if-eqz v8, :cond_6

    move v8, v1

    goto :goto_2

    :cond_6
    move v8, v6

    :goto_2
    if-eqz v8, :cond_7

    sub-int/2addr v10, v3

    :cond_7
    if-lez v9, :cond_8

    add-int/lit8 v7, v7, -0x1

    :cond_8
    add-int/2addr v9, v7

    add-int/lit8 v7, v9, 0x1

    int-to-byte v10, v10

    .line 240
    aput-byte v10, v2, v9

    move v9, v7

    move v7, p0

    goto :goto_1

    .line 204
    :cond_9
    new-instance p0, Ljava/lang/IllegalArgumentException;

    const-string p1, "\'width\' must be in the range [2, 8]"

    invoke-direct {p0, p1}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static getWNafPreCompInfo(Lorg/bouncycastle/math/ec/PreCompInfo;)Lorg/bouncycastle/math/ec/WNafPreCompInfo;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p0, :cond_1

    .line 255
    instance-of v0, p0, Lorg/bouncycastle/math/ec/WNafPreCompInfo;

    if-eqz v0, :cond_1

    .line 257
    check-cast p0, Lorg/bouncycastle/math/ec/WNafPreCompInfo;

    return-object p0

    .line 260
    :cond_1
    new-instance p0, Lorg/bouncycastle/math/ec/WNafPreCompInfo;

    invoke-direct {p0}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;-><init>()V

    return-object p0
.end method

.method public static getWindowSize(I)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 271
    :goto_0
    sget-object v0, Lorg/bouncycastle/math/ec/WNafUtil;->DEFAULT_WINDOW_SIZE_CUTOFFS:[I

    invoke-static {p0, v0}, Lorg/bouncycastle/math/ec/WNafUtil;->getWindowSize(I[I)I

    move-result p0

    return p0
.end method

.method public static getWindowSize(I[I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    .line 284
    :goto_1
    array-length v1, p1

    if-lt v0, v1, :cond_1

    goto :goto_2

    .line 286
    :cond_1
    aget v1, p1, v0

    if-ge p0, v1, :cond_2

    :goto_2
    add-int/lit8 v0, v0, 0x2

    return v0

    :cond_2
    add-int/lit8 v0, v0, 0x1

    goto :goto_1
.end method

.method public static precompute(Lorg/bouncycastle/math/ec/ECPoint;IZ)Lorg/bouncycastle/math/ec/WNafPreCompInfo;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 296
    :goto_0
    invoke-virtual {p0}, Lorg/bouncycastle/math/ec/ECPoint;->getCurve()Lorg/bouncycastle/math/ec/ECCurve;

    move-result-object v0

    .line 297
    invoke-virtual {v0, p0}, Lorg/bouncycastle/math/ec/ECCurve;->getPreCompInfo(Lorg/bouncycastle/math/ec/ECPoint;)Lorg/bouncycastle/math/ec/PreCompInfo;

    move-result-object v1

    invoke-static {v1}, Lorg/bouncycastle/math/ec/WNafUtil;->getWNafPreCompInfo(Lorg/bouncycastle/math/ec/PreCompInfo;)Lorg/bouncycastle/math/ec/WNafPreCompInfo;

    move-result-object v1

    .line 299
    invoke-virtual {v1}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;->getPreComp()[Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-nez v2, :cond_1

    .line 302
    new-array v2, v4, [Lorg/bouncycastle/math/ec/ECPoint;

    aput-object p0, v2, v3

    .line 305
    :cond_1
    array-length v5, v2

    add-int/lit8 p1, p1, -0x2

    .line 306
    invoke-static {v3, p1}, Ljava/lang/Math;->max(II)I

    move-result p1

    shl-int p1, v4, p1

    if-ge v5, p1, :cond_4

    .line 310
    invoke-virtual {v1}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;->getTwiceP()Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v4

    if-nez v4, :cond_2

    .line 313
    aget-object v4, v2, v3

    invoke-virtual {v4}, Lorg/bouncycastle/math/ec/ECPoint;->twice()Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v4

    invoke-virtual {v4}, Lorg/bouncycastle/math/ec/ECPoint;->normalize()Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v4

    .line 314
    invoke-virtual {v1, v4}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;->setTwiceP(Lorg/bouncycastle/math/ec/ECPoint;)V

    .line 317
    :cond_2
    invoke-static {v2, p1}, Lorg/bouncycastle/math/ec/WNafUtil;->resizeTable([Lorg/bouncycastle/math/ec/ECPoint;I)[Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v6

    :goto_1
    if-lt v5, p1, :cond_3

    .line 335
    invoke-virtual {v0, v6}, Lorg/bouncycastle/math/ec/ECCurve;->normalizeAll([Lorg/bouncycastle/math/ec/ECPoint;)V

    move-object v2, v6

    goto :goto_2

    :cond_3
    add-int/lit8 v2, v5, -0x1

    .line 329
    aget-object v2, v6, v2

    invoke-virtual {v4, v2}, Lorg/bouncycastle/math/ec/ECPoint;->add(Lorg/bouncycastle/math/ec/ECPoint;)Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v2

    aput-object v2, v6, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    .line 338
    :cond_4
    :goto_2
    invoke-virtual {v1, v2}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;->setPreComp([Lorg/bouncycastle/math/ec/ECPoint;)V

    if-eqz p2, :cond_8

    .line 342
    invoke-virtual {v1}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;->getPreCompNeg()[Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p2

    if-nez p2, :cond_5

    .line 348
    new-array p2, p1, [Lorg/bouncycastle/math/ec/ECPoint;

    goto :goto_3

    .line 352
    :cond_5
    array-length v3, p2

    if-ge v3, p1, :cond_6

    .line 355
    invoke-static {p2, p1}, Lorg/bouncycastle/math/ec/WNafUtil;->resizeTable([Lorg/bouncycastle/math/ec/ECPoint;I)[Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object p2

    :cond_6
    :goto_3
    if-lt v3, p1, :cond_7

    .line 365
    invoke-virtual {v1, p2}, Lorg/bouncycastle/math/ec/WNafPreCompInfo;->setPreCompNeg([Lorg/bouncycastle/math/ec/ECPoint;)V

    goto :goto_4

    .line 361
    :cond_7
    aget-object v4, v2, v3

    invoke-virtual {v4}, Lorg/bouncycastle/math/ec/ECPoint;->negate()Lorg/bouncycastle/math/ec/ECPoint;

    move-result-object v4

    aput-object v4, p2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    .line 368
    :cond_8
    :goto_4
    invoke-virtual {v0, p0, v1}, Lorg/bouncycastle/math/ec/ECCurve;->setPreCompInfo(Lorg/bouncycastle/math/ec/ECPoint;Lorg/bouncycastle/math/ec/PreCompInfo;)V

    return-object v1
.end method

.method private static resizeTable([Lorg/bouncycastle/math/ec/ECPoint;I)[Lorg/bouncycastle/math/ec/ECPoint;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 389
    :goto_0
    new-array p1, p1, [Lorg/bouncycastle/math/ec/ECPoint;

    const/4 v0, 0x0

    .line 390
    array-length v1, p0

    invoke-static {p0, v0, p1, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object p1
.end method

.method private static trim([BI)[B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 375
    :goto_0
    new-array v0, p1, [B

    const/4 v1, 0x0

    .line 376
    invoke-static {p0, v1, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method private static trim([II)[I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 382
    :goto_0
    new-array v0, p1, [I

    const/4 v1, 0x0

    .line 383
    invoke-static {p0, v1, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method
