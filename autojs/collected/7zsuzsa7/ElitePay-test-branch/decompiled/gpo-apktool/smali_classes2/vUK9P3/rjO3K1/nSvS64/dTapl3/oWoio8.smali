.class final LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;
.super Ljava/lang/Object;


# instance fields
.field private final bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

.field private mirror:Z

.field private parsedFormatInfo:LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

.field private parsedVersion:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;


# direct methods
.method constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 2
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v0

    const/16 v1, 0x15

    if-lt v0, v1, :cond_1

    and-int/lit8 v0, v0, 0x3

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-void

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p1

    throw p1
.end method

.method private copyBit(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->mirror:Z

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result p1

    goto :goto_1

    :cond_1
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result p1

    :goto_1
    if-eqz p1, :cond_2

    shl-int/lit8 p1, p3, 0x1

    or-int/lit8 p1, p1, 0x1

    goto :goto_2

    :cond_2
    shl-int/lit8 p1, p3, 0x1

    :goto_2
    return p1
.end method


# virtual methods
.method mirror()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v1

    if-lt v0, v1, :cond_1

    return-void

    :cond_1
    add-int/lit8 v1, v0, 0x1

    move v2, v1

    :goto_2
    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v3

    if-lt v2, v3, :cond_2

    move v0, v1

    goto :goto_1

    :cond_2
    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3, v0, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    iget-object v4, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v4, v2, v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eq v3, v4, :cond_3

    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3, v2, v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->flip(II)V

    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3, v0, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->flip(II)V

    :cond_3
    add-int/lit8 v2, v2, 0x1

    goto :goto_2
.end method

.method readCodewords()[B
    .locals 17
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readFormatInformation()LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    move-result-object v1

    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->readVersion()LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v2

    invoke-static {}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;->values()[LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;

    move-result-object v3

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;->getDataMask()B

    move-result v1

    aget-object v1, v3, v1

    iget-object v3, v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v3

    iget-object v4, v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v1, v4, v3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;->unmaskBitMatrix(LvUK9P3/rjO3K1/qHTYW2/fV5820;I)V

    invoke-virtual {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->buildFunctionPattern()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v1

    invoke-virtual {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v4

    new-array v4, v4, [B

    add-int/lit8 v5, v3, -0x1

    const/4 v6, 0x1

    move v8, v5

    const/4 v9, 0x0

    const/4 v10, 0x0

    const/4 v11, 0x0

    :goto_1
    if-gtz v8, :cond_2

    invoke-virtual {v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v1

    if-ne v9, v1, :cond_1

    return-object v4

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v1

    throw v1

    :cond_2
    const/4 v12, 0x6

    if-ne v8, v12, :cond_3

    add-int/lit8 v8, v8, -0x1

    :cond_3
    const/4 v12, 0x0

    :goto_2
    if-lt v12, v3, :cond_4

    xor-int/lit8 v6, v6, 0x1

    add-int/lit8 v8, v8, -0x2

    goto :goto_1

    :cond_4
    if-eqz v6, :cond_5

    sub-int v13, v5, v12

    goto :goto_3

    :cond_5
    move v13, v12

    :goto_3
    const/4 v14, 0x0

    :goto_4
    const/4 v15, 0x2

    if-lt v14, v15, :cond_6

    add-int/lit8 v12, v12, 0x1

    goto :goto_2

    :cond_6
    sub-int v15, v8, v14

    invoke-virtual {v1, v15, v13}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v16

    if-nez v16, :cond_8

    add-int/lit8 v10, v10, 0x1

    shl-int/lit8 v11, v11, 0x1

    iget-object v7, v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v7, v15, v13}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v7

    if-eqz v7, :cond_7

    or-int/lit8 v7, v11, 0x1

    move v11, v7

    :cond_7
    const/16 v7, 0x8

    if-ne v10, v7, :cond_8

    add-int/lit8 v7, v9, 0x1

    int-to-byte v10, v11

    aput-byte v10, v4, v9

    move v9, v7

    const/4 v10, 0x0

    const/4 v11, 0x0

    :cond_8
    add-int/lit8 v14, v14, 0x1

    goto :goto_4
.end method

.method readFormatInformation()LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedFormatInfo:LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_1
    const/4 v3, 0x6

    const/16 v4, 0x8

    if-lt v1, v3, :cond_6

    const/4 v1, 0x7

    invoke-direct {p0, v1, v4, v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v2

    invoke-direct {p0, v4, v4, v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v2

    invoke-direct {p0, v4, v1, v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v1

    const/4 v2, 0x5

    :goto_2
    if-gez v2, :cond_5

    iget-object v2, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v3

    add-int/lit8 v5, v3, -0x7

    add-int/lit8 v2, v3, -0x1

    :goto_3
    if-ge v2, v5, :cond_4

    add-int/lit8 v2, v3, -0x8

    :goto_4
    if-lt v2, v3, :cond_3

    invoke-static {v1, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;->decodeFormatInformation(II)LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedFormatInfo:LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    if-eqz v0, :cond_2

    return-object v0

    :cond_2
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v0

    throw v0

    :cond_3
    invoke-direct {p0, v2, v4, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v0

    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_4
    invoke-direct {p0, v4, v2, v0}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v0

    add-int/lit8 v2, v2, -0x1

    goto :goto_3

    :cond_5
    invoke-direct {p0, v4, v2, v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v1

    add-int/lit8 v2, v2, -0x1

    goto :goto_2

    :cond_6
    invoke-direct {p0, v1, v4, v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method readVersion()LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;
    .locals 7
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedVersion:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v0

    add-int/lit8 v1, v0, -0x11

    div-int/lit8 v1, v1, 0x4

    const/4 v2, 0x6

    if-gt v1, v2, :cond_2

    invoke-static {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getVersionForNumber(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v0

    return-object v0

    :cond_2
    add-int/lit8 v1, v0, -0xb

    const/4 v2, 0x5

    const/4 v3, 0x0

    move v4, v2

    move v5, v3

    :goto_1
    if-gez v4, :cond_7

    invoke-static {v5}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->decodeVersionInformation(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v4

    if-eqz v4, :cond_3

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getDimensionForVersion()I

    move-result v5

    if-ne v5, v0, :cond_3

    iput-object v4, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedVersion:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    return-object v4

    :cond_3
    move v6, v2

    :goto_2
    if-gez v6, :cond_5

    invoke-static {v3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->decodeVersionInformation(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v1

    if-eqz v1, :cond_4

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getDimensionForVersion()I

    move-result v2

    if-ne v2, v0, :cond_4

    iput-object v1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedVersion:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    return-object v1

    :cond_4
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object v0

    throw v0

    :cond_5
    add-int/lit8 v2, v0, -0x9

    :goto_3
    if-ge v2, v1, :cond_6

    add-int/lit8 v6, v6, -0x1

    goto :goto_2

    :cond_6
    invoke-direct {p0, v6, v2, v3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v3

    add-int/lit8 v2, v2, -0x1

    goto :goto_3

    :cond_7
    add-int/lit8 v6, v0, -0x9

    :goto_4
    if-ge v6, v1, :cond_8

    add-int/lit8 v4, v4, -0x1

    goto :goto_1

    :cond_8
    invoke-direct {p0, v6, v4, v5}, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->copyBit(III)I

    move-result v5

    add-int/lit8 v6, v6, -0x1

    goto :goto_4
.end method

.method remask()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedFormatInfo:LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    if-nez v0, :cond_1

    return-void

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;->values()[LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedFormatInfo:LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;->getDataMask()B

    move-result v1

    aget-object v0, v0, v1

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    iget-object v2, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->bitMatrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0, v2, v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/nNCfn7;->unmaskBitMatrix(LvUK9P3/rjO3K1/qHTYW2/fV5820;I)V

    return-void
.end method

.method setMirror(Z)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedVersion:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->parsedFormatInfo:LvUK9P3/rjO3K1/nSvS64/dTapl3/k74Vk4;

    iput-boolean p1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/oWoio8;->mirror:Z

    return-void
.end method
