.class final LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;
.super Ljava/lang/Object;


# instance fields
.field private final codewords:[B

.field private final numDataCodewords:I


# direct methods
.method private constructor <init>(I[B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->numDataCodewords:I

    iput-object p2, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    return-void
.end method

.method static getDataBlocks([BLvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)[LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;
    .locals 12

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getTotalCodewords()I

    move-result v1

    if-ne v0, v1, :cond_c

    invoke-virtual {p1, p2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getECBlocksForLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;

    move-result-object p1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getECBlocks()[LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;

    move-result-object p2

    array-length v0, p2

    const/4 v1, 0x0

    move v2, v1

    move v3, v2

    :goto_1
    if-lt v2, v0, :cond_b

    new-array v4, v3, [LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;

    array-length v5, p2

    move v0, v1

    move v6, v0

    :goto_2
    if-lt v6, v5, :cond_9

    aget-object p2, v4, v1

    iget-object p2, p2, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    array-length v2, p2

    add-int/lit8 v3, v3, -0x1

    :goto_3
    if-gez v3, :cond_1

    goto :goto_4

    :cond_1
    aget-object p2, v4, v3

    iget-object p2, p2, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    array-length p2, p2

    if-ne p2, v2, :cond_8

    :goto_4
    add-int/lit8 p2, v3, 0x1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getECCodewordsPerBlock()I

    move-result p1

    sub-int v5, v2, p1

    move p1, v1

    move v6, p1

    :goto_5
    if-lt v6, v5, :cond_6

    move v2, p2

    :goto_6
    if-lt v2, v0, :cond_5

    aget-object v2, v4, v1

    iget-object v2, v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    array-length v3, v2

    move v6, v5

    :goto_7
    if-lt v6, v3, :cond_2

    return-object v4

    :cond_2
    move v2, v1

    :goto_8
    if-lt v2, v0, :cond_3

    add-int/lit8 v6, v6, 0x1

    goto :goto_7

    :cond_3
    if-ge v2, p2, :cond_4

    move v5, v6

    goto :goto_9

    :cond_4
    add-int/lit8 v5, v6, 0x1

    :goto_9
    aget-object v7, v4, v2

    iget-object v7, v7, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    add-int/lit8 v8, p1, 0x1

    aget-byte p1, p0, p1

    aput-byte p1, v7, v5

    add-int/lit8 v2, v2, 0x1

    move p1, v8

    goto :goto_8

    :cond_5
    aget-object v3, v4, v2

    iget-object v3, v3, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    add-int/lit8 v6, p1, 0x1

    aget-byte p1, p0, p1

    aput-byte p1, v3, v5

    add-int/lit8 v2, v2, 0x1

    move p1, v6

    goto :goto_6

    :cond_6
    move v2, v1

    :goto_a
    if-lt v2, v0, :cond_7

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_7
    aget-object v3, v4, v2

    iget-object v3, v3, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    add-int/lit8 v7, p1, 0x1

    aget-byte p1, p0, p1

    aput-byte p1, v3, v6

    add-int/lit8 v2, v2, 0x1

    move p1, v7

    goto :goto_a

    :cond_8
    add-int/lit8 v3, v3, -0x1

    goto :goto_3

    :cond_9
    aget-object v7, p2, v6

    move v2, v1

    :goto_b
    invoke-virtual {v7}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->getCount()I

    move-result v8

    if-lt v2, v8, :cond_a

    add-int/lit8 v6, v6, 0x1

    goto :goto_2

    :cond_a
    invoke-virtual {v7}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->getDataCodewords()I

    move-result v8

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$r9LNu9;->getECCodewordsPerBlock()I

    move-result v9

    add-int/2addr v9, v8

    add-int/lit8 v10, v0, 0x1

    new-instance v11, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;

    new-array v9, v9, [B

    invoke-direct {v11, v8, v9}, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;-><init>(I[B)V

    aput-object v11, v4, v0

    add-int/lit8 v2, v2, 0x1

    move v0, v10

    goto :goto_b

    :cond_b
    aget-object v4, p2, v2

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7$gRIvL7;->getCount()I

    move-result v4

    add-int/2addr v3, v4

    add-int/lit8 v2, v2, 0x1

    goto/16 :goto_1

    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method


# virtual methods
.method getCodewords()[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->codewords:[B

    return-object v0
.end method

.method getNumDataCodewords()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/a7wqo3;->numDataCodewords:I

    return v0
.end method
