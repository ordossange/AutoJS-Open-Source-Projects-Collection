.class public final LvUK9P3/rjO3K1/qHTYW2/abiEF6;
.super LvUK9P3/rjO3K1/qHTYW2/tuIBP4;


# static fields
.field private static final BLOCK_SIZE:I = 0x8

.field private static final BLOCK_SIZE_MASK:I = 0x7

.field private static final BLOCK_SIZE_POWER:I = 0x3

.field private static final MINIMUM_DIMENSION:I = 0x28

.field private static final MIN_DYNAMIC_RANGE:I = 0x18


# instance fields
.field private matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/lOBlb2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-void
.end method

.method private static calculateBlackPoints([BIIII)[[I
    .locals 19

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move/from16 v0, p1

    move/from16 v1, p2

    const/16 v2, 0x8

    add-int/lit8 v3, p4, -0x8

    add-int/lit8 v4, p3, -0x8

    const/4 v5, 0x2

    new-array v6, v5, [I

    const/4 v7, 0x1

    aput v0, v6, v7

    const/4 v8, 0x0

    aput v1, v6, v8

    sget-object v9, Ljava/lang/Integer;->TYPE:Ljava/lang/Class;

    invoke-static {v9, v6}, Ljava/lang/reflect/Array;->newInstance(Ljava/lang/Class;[I)Ljava/lang/Object;

    move-result-object v6

    check-cast v6, [[I

    move v9, v8

    :goto_1
    if-lt v9, v1, :cond_1

    return-object v6

    :cond_1
    shl-int/lit8 v10, v9, 0x3

    if-le v10, v3, :cond_2

    move v10, v3

    :cond_2
    move v11, v8

    :goto_2
    if-lt v11, v0, :cond_3

    add-int/lit8 v9, v9, 0x1

    goto :goto_1

    :cond_3
    shl-int/lit8 v12, v11, 0x3

    if-le v12, v4, :cond_4

    move v12, v4

    :cond_4
    mul-int v13, v10, p3

    add-int/2addr v13, v12

    move v14, v8

    move v15, v14

    move/from16 v16, v15

    const/16 v8, 0xff

    :goto_3
    const/16 v7, 0x18

    if-lt v14, v2, :cond_6

    shr-int/lit8 v12, v15, 0x6

    sub-int v13, v16, v8

    if-gt v13, v7, :cond_5

    div-int/lit8 v12, v8, 0x2

    if-lez v9, :cond_5

    if-lez v11, :cond_5

    add-int/lit8 v7, v9, -0x1

    aget-object v7, v6, v7

    aget v13, v7, v11

    aget-object v14, v6, v9

    add-int/lit8 v15, v11, -0x1

    aget v14, v14, v15

    mul-int/2addr v14, v5

    add-int/2addr v13, v14

    aget v7, v7, v15

    add-int/2addr v13, v7

    div-int/lit8 v7, v13, 0x4

    if-ge v8, v7, :cond_5

    move v12, v7

    :cond_5
    aget-object v7, v6, v9

    aput v12, v7, v11

    add-int/lit8 v11, v11, 0x1

    const/4 v7, 0x1

    const/4 v8, 0x0

    goto :goto_2

    :cond_6
    move/from16 v5, v16

    const/4 v12, 0x0

    :goto_4
    if-lt v12, v2, :cond_a

    sub-int v12, v5, v8

    if-le v12, v7, :cond_9

    add-int/lit8 v14, v14, 0x1

    add-int v13, v13, p3

    move v7, v13

    move v12, v14

    :goto_5
    if-lt v12, v2, :cond_7

    move v13, v7

    move v14, v12

    goto :goto_7

    :cond_7
    const/4 v13, 0x0

    :goto_6
    if-lt v13, v2, :cond_8

    add-int/lit8 v12, v12, 0x1

    add-int v7, v7, p3

    goto :goto_5

    :cond_8
    add-int v14, v7, v13

    aget-byte v14, p0, v14

    const/16 v2, 0xff

    and-int/2addr v14, v2

    add-int/2addr v15, v14

    add-int/lit8 v13, v13, 0x1

    const/16 v2, 0x8

    goto :goto_6

    :cond_9
    :goto_7
    const/16 v2, 0xff

    const/16 v17, 0x1

    add-int/lit8 v14, v14, 0x1

    add-int v13, v13, p3

    move/from16 v16, v5

    const/16 v2, 0x8

    const/4 v5, 0x2

    goto :goto_3

    :cond_a
    const/16 v2, 0xff

    const/16 v17, 0x1

    add-int v18, v13, v12

    aget-byte v7, p0, v18

    and-int/2addr v7, v2

    add-int/2addr v15, v7

    if-ge v7, v8, :cond_b

    move v8, v7

    :cond_b
    if-le v7, v5, :cond_c

    move v5, v7

    :cond_c
    add-int/lit8 v12, v12, 0x1

    const/16 v2, 0x8

    const/16 v7, 0x18

    goto :goto_4
.end method

.method private static calculateThresholdForBlock([BIIII[[ILvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 17

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move/from16 v0, p1

    move/from16 v1, p2

    add-int/lit8 v2, p4, -0x8

    add-int/lit8 v9, p3, -0x8

    const/4 v10, 0x0

    move v11, v10

    :goto_1
    if-lt v11, v1, :cond_1

    return-void

    :cond_1
    shl-int/lit8 v3, v11, 0x3

    if-le v3, v2, :cond_2

    move v12, v2

    goto :goto_2

    :cond_2
    move v12, v3

    :goto_2
    add-int/lit8 v3, v1, -0x3

    const/4 v13, 0x2

    invoke-static {v11, v13, v3}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->cap(III)I

    move-result v14

    move v15, v10

    :goto_3
    if-lt v15, v0, :cond_3

    add-int/lit8 v11, v11, 0x1

    goto :goto_1

    :cond_3
    shl-int/lit8 v3, v15, 0x3

    if-le v3, v9, :cond_4

    move v4, v9

    goto :goto_4

    :cond_4
    move v4, v3

    :goto_4
    add-int/lit8 v3, v0, -0x3

    invoke-static {v15, v13, v3}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->cap(III)I

    move-result v3

    const/4 v5, -0x2

    move v6, v10

    :goto_5
    if-le v5, v13, :cond_5

    div-int/lit8 v6, v6, 0x19

    move-object/from16 v3, p0

    move v5, v12

    move/from16 v7, p3

    move-object/from16 v8, p6

    invoke-static/range {v3 .. v8}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->thresholdBlock([BIIIILvUK9P3/rjO3K1/qHTYW2/fV5820;)V

    add-int/lit8 v15, v15, 0x1

    goto :goto_3

    :cond_5
    add-int v7, v14, v5

    aget-object v7, p5, v7

    add-int/lit8 v8, v3, -0x2

    aget v8, v7, v8

    add-int/lit8 v16, v3, -0x1

    aget v16, v7, v16

    add-int v8, v8, v16

    aget v16, v7, v3

    add-int v8, v8, v16

    add-int/lit8 v16, v3, 0x1

    aget v16, v7, v16

    add-int v8, v8, v16

    add-int/lit8 v16, v3, 0x2

    aget v7, v7, v16

    add-int/2addr v8, v7

    add-int/2addr v6, v8

    add-int/lit8 v5, v5, 0x1

    goto :goto_5
.end method

.method private static cap(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ge p0, p1, :cond_1

    move p0, p1

    goto :goto_1

    :cond_1
    if-le p0, p2, :cond_2

    move p0, p2

    :cond_2
    :goto_1
    return p0
.end method

.method private static thresholdBlock([BIIIILvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    mul-int v0, p2, p4

    add-int/2addr v0, p1

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    const/16 v3, 0x8

    if-lt v2, v3, :cond_1

    return-void

    :cond_1
    move v4, v1

    :goto_2
    if-lt v4, v3, :cond_2

    add-int/lit8 v2, v2, 0x1

    add-int/2addr v0, p4

    goto :goto_1

    :cond_2
    add-int v5, v0, v4

    aget-byte v5, p0, v5

    and-int/lit16 v5, v5, 0xff

    if-gt v5, p3, :cond_3

    add-int v5, p1, v4

    add-int v6, p2, v2

    invoke-virtual {p5, v5, v6}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->set(II)V

    :cond_3
    add-int/lit8 v4, v4, 0x1

    goto :goto_2
.end method


# virtual methods
.method public createBinarizer(LvUK9P3/rjO3K1/lOBlb2;)LvUK9P3/rjO3K1/nCmOu5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/abiEF6;

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-object v0
.end method

.method public getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;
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
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    if-eqz v0, :cond_1

    return-object v0

    :cond_1
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getWidth()I

    move-result v4

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getHeight()I

    move-result v5

    const/16 v1, 0x28

    if-lt v4, v1, :cond_4

    if-lt v5, v1, :cond_4

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getMatrix()[B

    move-result-object v1

    shr-int/lit8 v0, v4, 0x3

    and-int/lit8 v2, v4, 0x7

    if-eqz v2, :cond_2

    add-int/lit8 v0, v0, 0x1

    :cond_2
    move v2, v0

    shr-int/lit8 v0, v5, 0x3

    and-int/lit8 v3, v5, 0x7

    if-eqz v3, :cond_3

    add-int/lit8 v0, v0, 0x1

    :cond_3
    move v3, v0

    invoke-static {v1, v2, v3, v4, v5}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->calculateBlackPoints([BIIII)[[I

    move-result-object v6

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v0, v4, v5}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    move-object v7, v0

    invoke-static/range {v1 .. v7}, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->calculateThresholdForBlock([BIIII[[ILvUK9P3/rjO3K1/qHTYW2/fV5820;)V

    iput-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    goto :goto_1

    :cond_4
    invoke-super {p0}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    :goto_1
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/abiEF6;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-object v0
.end method
