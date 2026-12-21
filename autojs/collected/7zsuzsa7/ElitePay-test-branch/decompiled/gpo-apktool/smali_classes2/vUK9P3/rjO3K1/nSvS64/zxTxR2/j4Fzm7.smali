.class public LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;,
        LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$lmnvO1;
    }
.end annotation


# static fields
.field private static final CENTER_QUORUM:I = 0x2

.field protected static final MAX_MODULES:I = 0x39

.field protected static final MIN_SKIP:I = 0x3


# instance fields
.field private final crossCheckStateCount:[I

.field private hasSkipped:Z

.field private final image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

.field private final possibleCenters:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;",
            ">;"
        }
    .end annotation
.end field

.field private final resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-direct {p0, p1, v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;LvUK9P3/rjO3K1/oEnWf2;)V

    return-void
.end method

.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;LvUK9P3/rjO3K1/oEnWf2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    new-instance p1, Ljava/util/ArrayList;

    invoke-direct {p1}, Ljava/util/ArrayList;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    const/4 p1, 0x5

    new-array p1, p1, [I

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->crossCheckStateCount:[I

    iput-object p2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    return-void
.end method

.method private static centerFromEnd([II)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x4

    aget v0, p0, v0

    sub-int/2addr p1, v0

    const/4 v0, 0x3

    aget v0, p0, v0

    sub-int/2addr p1, v0

    int-to-float p1, p1

    const/4 v0, 0x2

    aget p0, p0, v0

    int-to-float p0, p0

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p0, v0

    sub-float/2addr p1, p0

    return p1
.end method

.method private crossCheckDiagonal(IIII)Z
    .locals 16

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move-object/from16 v0, p0

    move/from16 v1, p1

    move/from16 v2, p2

    move/from16 v3, p3

    invoke-direct/range {p0 .. p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->getCrossCheckStateCount()[I

    move-result-object v4

    const/4 v5, 0x0

    move v6, v5

    :goto_1
    const/4 v7, 0x2

    const/4 v8, 0x1

    if-lt v1, v6, :cond_2

    if-lt v2, v6, :cond_2

    iget-object v9, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    sub-int v10, v2, v6

    sub-int v11, v1, v6

    invoke-virtual {v9, v10, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v9

    if-nez v9, :cond_1

    goto :goto_2

    :cond_1
    aget v9, v4, v7

    add-int/2addr v9, v8

    aput v9, v4, v7

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    if-lt v1, v6, :cond_13

    if-ge v2, v6, :cond_3

    goto/16 :goto_d

    :cond_3
    :goto_3
    if-lt v1, v6, :cond_5

    if-lt v2, v6, :cond_5

    iget-object v9, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    sub-int v10, v2, v6

    sub-int v11, v1, v6

    invoke-virtual {v9, v10, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v9

    if-nez v9, :cond_5

    aget v9, v4, v8

    if-le v9, v3, :cond_4

    goto :goto_4

    :cond_4
    add-int/lit8 v9, v9, 0x1

    aput v9, v4, v8

    add-int/lit8 v6, v6, 0x1

    goto :goto_3

    :cond_5
    :goto_4
    if-lt v1, v6, :cond_13

    if-lt v2, v6, :cond_13

    aget v9, v4, v8

    if-le v9, v3, :cond_6

    goto/16 :goto_d

    :cond_6
    :goto_5
    if-lt v1, v6, :cond_8

    if-lt v2, v6, :cond_8

    iget-object v9, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    sub-int v10, v2, v6

    sub-int v11, v1, v6

    invoke-virtual {v9, v10, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v9

    if-eqz v9, :cond_8

    aget v9, v4, v5

    if-le v9, v3, :cond_7

    goto :goto_6

    :cond_7
    add-int/lit8 v9, v9, 0x1

    aput v9, v4, v5

    add-int/lit8 v6, v6, 0x1

    goto :goto_5

    :cond_8
    :goto_6
    aget v6, v4, v5

    if-le v6, v3, :cond_9

    return v5

    :cond_9
    iget-object v6, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v6}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v6

    iget-object v9, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v9}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v9

    move v10, v8

    :goto_7
    add-int v11, v1, v10

    if-ge v11, v6, :cond_b

    add-int v12, v2, v10

    if-ge v12, v9, :cond_b

    iget-object v13, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v13, v12, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v12

    if-nez v12, :cond_a

    goto :goto_8

    :cond_a
    aget v11, v4, v7

    add-int/2addr v11, v8

    aput v11, v4, v7

    add-int/lit8 v10, v10, 0x1

    goto :goto_7

    :cond_b
    :goto_8
    if-ge v11, v6, :cond_13

    add-int v11, v2, v10

    if-lt v11, v9, :cond_c

    goto/16 :goto_d

    :cond_c
    :goto_9
    add-int v11, v1, v10

    const/4 v12, 0x3

    if-ge v11, v6, :cond_e

    add-int v13, v2, v10

    if-ge v13, v9, :cond_e

    iget-object v14, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v14, v13, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v13

    if-nez v13, :cond_e

    aget v13, v4, v12

    if-lt v13, v3, :cond_d

    goto :goto_a

    :cond_d
    add-int/lit8 v13, v13, 0x1

    aput v13, v4, v12

    add-int/lit8 v10, v10, 0x1

    goto :goto_9

    :cond_e
    :goto_a
    if-ge v11, v6, :cond_13

    add-int v11, v2, v10

    if-ge v11, v9, :cond_13

    aget v11, v4, v12

    if-lt v11, v3, :cond_f

    goto :goto_d

    :cond_f
    :goto_b
    add-int v11, v1, v10

    const/4 v13, 0x4

    if-ge v11, v6, :cond_11

    add-int v14, v2, v10

    if-ge v14, v9, :cond_11

    iget-object v15, v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v15, v14, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v11

    if-eqz v11, :cond_11

    aget v11, v4, v13

    if-lt v11, v3, :cond_10

    goto :goto_c

    :cond_10
    add-int/lit8 v11, v11, 0x1

    aput v11, v4, v13

    add-int/lit8 v10, v10, 0x1

    goto :goto_b

    :cond_11
    :goto_c
    aget v1, v4, v13

    if-lt v1, v3, :cond_12

    return v5

    :cond_12
    aget v2, v4, v5

    aget v3, v4, v8

    add-int/2addr v2, v3

    aget v3, v4, v7

    add-int/2addr v2, v3

    aget v3, v4, v12

    add-int/2addr v2, v3

    add-int/2addr v2, v1

    sub-int v2, v2, p4

    invoke-static {v2}, Ljava/lang/Math;->abs(I)I

    move-result v1

    mul-int/lit8 v2, p4, 0x2

    if-ge v1, v2, :cond_13

    invoke-static {v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->foundPatternCross([I)Z

    move-result v1

    if-eqz v1, :cond_13

    return v8

    :cond_13
    :goto_d
    return v5
.end method

.method private crossCheckHorizontal(IIII)F
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v1

    invoke-direct {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->getCrossCheckStateCount()[I

    move-result-object v2

    move v3, p1

    :goto_1
    const/4 v4, 0x2

    const/4 v5, 0x1

    if-ltz v3, :cond_2

    invoke-virtual {v0, v3, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_2

    :cond_1
    aget v6, v2, v4

    add-int/2addr v6, v5

    aput v6, v2, v4

    add-int/lit8 v3, v3, -0x1

    goto :goto_1

    :cond_2
    :goto_2
    const/high16 v6, 0x7fc00000    # Float.NaN

    if-gez v3, :cond_3

    return v6

    :cond_3
    :goto_3
    if-ltz v3, :cond_5

    invoke-virtual {v0, v3, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v7

    if-nez v7, :cond_5

    aget v7, v2, v5

    if-le v7, p3, :cond_4

    goto :goto_4

    :cond_4
    add-int/lit8 v7, v7, 0x1

    aput v7, v2, v5

    add-int/lit8 v3, v3, -0x1

    goto :goto_3

    :cond_5
    :goto_4
    if-ltz v3, :cond_14

    aget v7, v2, v5

    if-le v7, p3, :cond_6

    goto/16 :goto_d

    :cond_6
    :goto_5
    const/4 v7, 0x0

    if-ltz v3, :cond_8

    invoke-virtual {v0, v3, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v8

    if-eqz v8, :cond_8

    aget v8, v2, v7

    if-le v8, p3, :cond_7

    goto :goto_6

    :cond_7
    add-int/lit8 v8, v8, 0x1

    aput v8, v2, v7

    add-int/lit8 v3, v3, -0x1

    goto :goto_5

    :cond_8
    :goto_6
    aget v3, v2, v7

    if-le v3, p3, :cond_9

    return v6

    :cond_9
    add-int/2addr p1, v5

    :goto_7
    if-ge p1, v1, :cond_b

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_8

    :cond_a
    aget v3, v2, v4

    add-int/2addr v3, v5

    aput v3, v2, v4

    add-int/lit8 p1, p1, 0x1

    goto :goto_7

    :cond_b
    :goto_8
    if-ne p1, v1, :cond_c

    return v6

    :cond_c
    :goto_9
    const/4 v3, 0x3

    if-ge p1, v1, :cond_e

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v8

    if-nez v8, :cond_e

    aget v8, v2, v3

    if-lt v8, p3, :cond_d

    goto :goto_a

    :cond_d
    add-int/lit8 v8, v8, 0x1

    aput v8, v2, v3

    add-int/lit8 p1, p1, 0x1

    goto :goto_9

    :cond_e
    :goto_a
    if-eq p1, v1, :cond_14

    aget v8, v2, v3

    if-lt v8, p3, :cond_f

    goto :goto_d

    :cond_f
    :goto_b
    const/4 v8, 0x4

    if-ge p1, v1, :cond_11

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v9

    if-eqz v9, :cond_11

    aget v9, v2, v8

    if-lt v9, p3, :cond_10

    goto :goto_c

    :cond_10
    add-int/lit8 v9, v9, 0x1

    aput v9, v2, v8

    add-int/lit8 p1, p1, 0x1

    goto :goto_b

    :cond_11
    :goto_c
    aget p2, v2, v8

    if-lt p2, p3, :cond_12

    return v6

    :cond_12
    aget p3, v2, v7

    aget v0, v2, v5

    add-int/2addr p3, v0

    aget v0, v2, v4

    add-int/2addr p3, v0

    aget v0, v2, v3

    add-int/2addr p3, v0

    add-int/2addr p3, p2

    sub-int/2addr p3, p4

    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    move-result p2

    mul-int/lit8 p2, p2, 0x5

    if-lt p2, p4, :cond_13

    return v6

    :cond_13
    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->foundPatternCross([I)Z

    move-result p2

    if-eqz p2, :cond_14

    invoke-static {v2, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->centerFromEnd([II)F

    move-result v6

    :cond_14
    :goto_d
    return v6
.end method

.method private crossCheckVertical(IIII)F
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    invoke-direct {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->getCrossCheckStateCount()[I

    move-result-object v2

    move v3, p1

    :goto_1
    const/4 v4, 0x2

    const/4 v5, 0x1

    if-ltz v3, :cond_2

    invoke-virtual {v0, p2, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v6

    if-nez v6, :cond_1

    goto :goto_2

    :cond_1
    aget v6, v2, v4

    add-int/2addr v6, v5

    aput v6, v2, v4

    add-int/lit8 v3, v3, -0x1

    goto :goto_1

    :cond_2
    :goto_2
    const/high16 v6, 0x7fc00000    # Float.NaN

    if-gez v3, :cond_3

    return v6

    :cond_3
    :goto_3
    if-ltz v3, :cond_5

    invoke-virtual {v0, p2, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v7

    if-nez v7, :cond_5

    aget v7, v2, v5

    if-le v7, p3, :cond_4

    goto :goto_4

    :cond_4
    add-int/lit8 v7, v7, 0x1

    aput v7, v2, v5

    add-int/lit8 v3, v3, -0x1

    goto :goto_3

    :cond_5
    :goto_4
    if-ltz v3, :cond_14

    aget v7, v2, v5

    if-le v7, p3, :cond_6

    goto/16 :goto_d

    :cond_6
    :goto_5
    const/4 v7, 0x0

    if-ltz v3, :cond_8

    invoke-virtual {v0, p2, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v8

    if-eqz v8, :cond_8

    aget v8, v2, v7

    if-le v8, p3, :cond_7

    goto :goto_6

    :cond_7
    add-int/lit8 v8, v8, 0x1

    aput v8, v2, v7

    add-int/lit8 v3, v3, -0x1

    goto :goto_5

    :cond_8
    :goto_6
    aget v3, v2, v7

    if-le v3, p3, :cond_9

    return v6

    :cond_9
    add-int/2addr p1, v5

    :goto_7
    if-ge p1, v1, :cond_b

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    if-nez v3, :cond_a

    goto :goto_8

    :cond_a
    aget v3, v2, v4

    add-int/2addr v3, v5

    aput v3, v2, v4

    add-int/lit8 p1, p1, 0x1

    goto :goto_7

    :cond_b
    :goto_8
    if-ne p1, v1, :cond_c

    return v6

    :cond_c
    :goto_9
    const/4 v3, 0x3

    if-ge p1, v1, :cond_e

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v8

    if-nez v8, :cond_e

    aget v8, v2, v3

    if-lt v8, p3, :cond_d

    goto :goto_a

    :cond_d
    add-int/lit8 v8, v8, 0x1

    aput v8, v2, v3

    add-int/lit8 p1, p1, 0x1

    goto :goto_9

    :cond_e
    :goto_a
    if-eq p1, v1, :cond_14

    aget v8, v2, v3

    if-lt v8, p3, :cond_f

    goto :goto_d

    :cond_f
    :goto_b
    const/4 v8, 0x4

    if-ge p1, v1, :cond_11

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v9

    if-eqz v9, :cond_11

    aget v9, v2, v8

    if-lt v9, p3, :cond_10

    goto :goto_c

    :cond_10
    add-int/lit8 v9, v9, 0x1

    aput v9, v2, v8

    add-int/lit8 p1, p1, 0x1

    goto :goto_b

    :cond_11
    :goto_c
    aget p2, v2, v8

    if-lt p2, p3, :cond_12

    return v6

    :cond_12
    aget p3, v2, v7

    aget v0, v2, v5

    add-int/2addr p3, v0

    aget v0, v2, v4

    add-int/2addr p3, v0

    aget v0, v2, v3

    add-int/2addr p3, v0

    add-int/2addr p3, p2

    sub-int/2addr p3, p4

    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    move-result p2

    mul-int/lit8 p2, p2, 0x5

    mul-int/2addr p4, v4

    if-lt p2, p4, :cond_13

    return v6

    :cond_13
    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->foundPatternCross([I)Z

    move-result p2

    if-eqz p2, :cond_14

    invoke-static {v2, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->centerFromEnd([II)F

    move-result v6

    :cond_14
    :goto_d
    return v6
.end method

.method private findRowSkip()I
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x0

    const/4 v2, 0x1

    if-gt v0, v2, :cond_1

    return v1

    :cond_1
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v3, 0x0

    :cond_2
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v4

    if-nez v4, :cond_3

    return v1

    :cond_3
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getCount()I

    move-result v5

    const/4 v6, 0x2

    if-lt v5, v6, :cond_2

    if-nez v3, :cond_4

    move-object v3, v4

    goto :goto_1

    :cond_4
    iput-boolean v2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->hasSkipped:Z

    invoke-virtual {v3}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getX()F

    move-result v1

    sub-float/2addr v0, v1

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    invoke-virtual {v3}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v1

    invoke-virtual {v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getY()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result v1

    sub-float/2addr v0, v1

    float-to-int v0, v0

    div-int/2addr v0, v6

    return v0
.end method

.method protected static foundPatternCross([I)Z
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    :goto_1
    const/4 v3, 0x5

    if-lt v1, v3, :cond_3

    const/4 v1, 0x7

    if-ge v2, v1, :cond_1

    return v0

    :cond_1
    int-to-float v1, v2

    const/high16 v2, 0x40e00000    # 7.0f

    div-float/2addr v1, v2

    const/high16 v2, 0x40000000    # 2.0f

    div-float v2, v1, v2

    aget v3, p0, v0

    int-to-float v3, v3

    sub-float v3, v1, v3

    invoke-static {v3}, Ljava/lang/Math;->abs(F)F

    move-result v3

    cmpg-float v3, v3, v2

    if-gez v3, :cond_2

    const/4 v3, 0x1

    aget v4, p0, v3

    int-to-float v4, v4

    sub-float v4, v1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v2

    if-gez v4, :cond_2

    const/high16 v4, 0x40400000    # 3.0f

    mul-float v5, v1, v4

    const/4 v6, 0x2

    aget v6, p0, v6

    int-to-float v6, v6

    sub-float/2addr v5, v6

    invoke-static {v5}, Ljava/lang/Math;->abs(F)F

    move-result v5

    mul-float/2addr v4, v2

    cmpg-float v4, v5, v4

    if-gez v4, :cond_2

    const/4 v4, 0x3

    aget v4, p0, v4

    int-to-float v4, v4

    sub-float v4, v1, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpg-float v4, v4, v2

    if-gez v4, :cond_2

    const/4 v4, 0x4

    aget p0, p0, v4

    int-to-float p0, p0

    sub-float/2addr v1, p0

    invoke-static {v1}, Ljava/lang/Math;->abs(F)F

    move-result p0

    cmpg-float p0, p0, v2

    if-gez p0, :cond_2

    return v3

    :cond_2
    return v0

    :cond_3
    aget v3, p0, v1

    if-nez v3, :cond_4

    return v0

    :cond_4
    add-int/2addr v2, v3

    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method private getCrossCheckStateCount()[I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->crossCheckStateCount:[I

    const/4 v1, 0x0

    aput v1, v0, v1

    const/4 v2, 0x1

    aput v1, v0, v2

    const/4 v2, 0x2

    aput v1, v0, v2

    const/4 v2, 0x3

    aput v1, v0, v2

    const/4 v2, 0x4

    aput v1, v0, v2

    return-object v0
.end method

.method private haveMultiplyConfirmedCenters()Z
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x0

    move v4, v2

    move v5, v3

    :cond_1
    :goto_1
    invoke-interface {v1}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_5

    const/4 v1, 0x3

    if-ge v4, v1, :cond_2

    return v2

    :cond_2
    int-to-float v0, v0

    div-float v6, v5, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v7

    :goto_2
    invoke-interface {v7}, Ljava/util/Iterator;->hasNext()Z

    move-result v0

    if-nez v0, :cond_4

    const v0, 0x3d4ccccd    # 0.05f

    mul-float/2addr v5, v0

    cmpg-float v0, v3, v5

    if-gtz v0, :cond_3

    const/4 v0, 0x1

    return v0

    :cond_3
    return v2

    :cond_4
    invoke-interface {v7}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result v0

    sub-float/2addr v0, v6

    invoke-static {v0}, Ljava/lang/Math;->abs(F)F

    move-result v0

    add-float/2addr v3, v0

    goto :goto_2

    :cond_5
    invoke-interface {v1}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {v6}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getCount()I

    move-result v7

    const/4 v8, 0x2

    if-lt v7, v8, :cond_1

    add-int/lit8 v4, v4, 0x1

    invoke-virtual {v6}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result v6

    add-float/2addr v5, v6

    goto :goto_1
.end method

.method private selectBestPatterns()[LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;
    .locals 10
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
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    const/4 v1, 0x3

    if-lt v0, v1, :cond_7

    const/4 v2, 0x0

    const/4 v3, 0x1

    const/4 v4, 0x0

    const/4 v5, 0x0

    if-le v0, v1, :cond_4

    iget-object v6, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v6}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v6

    move v7, v5

    move v8, v7

    :goto_1
    invoke-interface {v6}, Ljava/util/Iterator;->hasNext()Z

    move-result v9

    if-nez v9, :cond_3

    int-to-float v0, v0

    div-float/2addr v7, v0

    div-float/2addr v8, v0

    mul-float v0, v7, v7

    sub-float/2addr v8, v0

    float-to-double v8, v8

    invoke-static {v8, v9}, Ljava/lang/Math;->sqrt(D)D

    move-result-wide v8

    double-to-float v0, v8

    iget-object v6, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    new-instance v8, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$lmnvO1;

    invoke-direct {v8, v7, v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$lmnvO1;-><init>(FLvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$lmnvO1;)V

    invoke-static {v6, v8}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    const v6, 0x3e4ccccd    # 0.2f

    mul-float/2addr v6, v7

    invoke-static {v6, v0}, Ljava/lang/Math;->max(FF)F

    move-result v0

    move v6, v4

    :goto_2
    iget-object v8, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    if-ge v6, v8, :cond_4

    iget-object v8, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v8}, Ljava/util/List;->size()I

    move-result v8

    if-gt v8, v1, :cond_1

    goto :goto_3

    :cond_1
    iget-object v8, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v8, v6}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v8

    check-cast v8, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {v8}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result v8

    sub-float/2addr v8, v7

    invoke-static {v8}, Ljava/lang/Math;->abs(F)F

    move-result v8

    cmpl-float v8, v8, v0

    if-lez v8, :cond_2

    iget-object v8, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v8, v6}, Ljava/util/List;->remove(I)Ljava/lang/Object;

    add-int/lit8 v6, v6, -0x1

    :cond_2
    add-int/2addr v6, v3

    goto :goto_2

    :cond_3
    invoke-interface {v6}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v9

    check-cast v9, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {v9}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result v9

    add-float/2addr v7, v9

    mul-float/2addr v9, v9

    add-float/2addr v8, v9

    goto :goto_1

    :cond_4
    :goto_3
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-le v0, v1, :cond_6

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :goto_4
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v6

    if-nez v6, :cond_5

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    int-to-float v0, v0

    div-float/2addr v5, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    new-instance v6, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;

    invoke-direct {v6, v5, v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;-><init>(FLvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7$xlh4x1;)V

    invoke-static {v0, v6}, Ljava/util/Collections;->sort(Ljava/util/List;Ljava/util/Comparator;)V

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v2

    invoke-interface {v0, v1, v2}, Ljava/util/List;->subList(II)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->clear()V

    goto :goto_5

    :cond_5
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v6

    check-cast v6, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {v6}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getEstimatedModuleSize()F

    move-result v6

    add-float/2addr v5, v6

    goto :goto_4

    :cond_6
    :goto_5
    new-array v0, v1, [LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v1, v4}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    aput-object v1, v0, v4

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {v1, v3}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    aput-object v1, v0, v3

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    const/4 v2, 0x2

    invoke-interface {v1, v2}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    aput-object v1, v0, v2

    return-object v0

    :cond_7
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0
.end method


# virtual methods
.method final find(Ljava/util/Map;)LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;
    .locals 14
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;"
        }
    .end annotation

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
    const/4 v0, 0x1

    const/4 v1, 0x0

    if-eqz p1, :cond_1

    sget-object v2, LvUK9P3/rjO3K1/hkbHZ8;->TRY_HARDER:LvUK9P3/rjO3K1/hkbHZ8;

    invoke-interface {p1, v2}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v2

    if-eqz v2, :cond_1

    move v2, v0

    goto :goto_1

    :cond_1
    move v2, v1

    :goto_1
    if-eqz p1, :cond_2

    sget-object v3, LvUK9P3/rjO3K1/hkbHZ8;->PURE_BARCODE:LvUK9P3/rjO3K1/hkbHZ8;

    invoke-interface {p1, v3}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_2

    move p1, v0

    goto :goto_2

    :cond_2
    move p1, v1

    :goto_2
    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v3

    iget-object v4, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v4}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v4

    mul-int/lit8 v5, v3, 0x3

    div-int/lit16 v5, v5, 0xe4

    const/4 v6, 0x3

    if-lt v5, v6, :cond_3

    if-eqz v2, :cond_4

    :cond_3
    move v5, v6

    :cond_4
    const/4 v2, 0x5

    new-array v2, v2, [I

    add-int/lit8 v7, v5, -0x1

    move v8, v1

    :goto_3
    if-ge v7, v3, :cond_10

    if-eqz v8, :cond_5

    goto/16 :goto_8

    :cond_5
    aput v1, v2, v1

    aput v1, v2, v0

    const/4 v9, 0x2

    aput v1, v2, v9

    aput v1, v2, v6

    const/4 v10, 0x4

    aput v1, v2, v10

    move v11, v1

    move v12, v11

    :goto_4
    if-lt v11, v4, :cond_7

    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->foundPatternCross([I)Z

    move-result v9

    if-eqz v9, :cond_6

    invoke-virtual {p0, v2, v7, v4, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->handlePossibleCenter([IIIZ)Z

    move-result v9

    if-eqz v9, :cond_6

    aget v5, v2, v1

    iget-boolean v9, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->hasSkipped:Z

    if-eqz v9, :cond_6

    invoke-direct {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->haveMultiplyConfirmedCenters()Z

    move-result v8

    :cond_6
    add-int/2addr v7, v5

    goto :goto_3

    :cond_7
    iget-object v13, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v13, v11, v7}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v13

    if-eqz v13, :cond_9

    and-int/lit8 v13, v12, 0x1

    if-ne v13, v0, :cond_8

    add-int/lit8 v12, v12, 0x1

    :cond_8
    aget v13, v2, v12

    add-int/2addr v13, v0

    aput v13, v2, v12

    goto/16 :goto_7

    :cond_9
    and-int/lit8 v13, v12, 0x1

    if-nez v13, :cond_f

    if-ne v12, v10, :cond_e

    invoke-static {v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->foundPatternCross([I)Z

    move-result v12

    if-eqz v12, :cond_d

    invoke-virtual {p0, v2, v7, v11, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->handlePossibleCenter([IIIZ)Z

    move-result v12

    if-eqz v12, :cond_c

    iget-boolean v5, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->hasSkipped:Z

    if-eqz v5, :cond_a

    invoke-direct {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->haveMultiplyConfirmedCenters()Z

    move-result v8

    goto :goto_5

    :cond_a
    invoke-direct {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->findRowSkip()I

    move-result v5

    aget v12, v2, v9

    if-le v5, v12, :cond_b

    sub-int/2addr v5, v12

    sub-int/2addr v5, v9

    add-int/2addr v7, v5

    add-int/lit8 v5, v4, -0x1

    move v11, v5

    :cond_b
    :goto_5
    aput v1, v2, v1

    aput v1, v2, v0

    aput v1, v2, v9

    aput v1, v2, v6

    aput v1, v2, v10

    move v12, v1

    move v5, v9

    goto :goto_7

    :cond_c
    aget v12, v2, v9

    aput v12, v2, v1

    aget v12, v2, v6

    aput v12, v2, v0

    aget v12, v2, v10

    aput v12, v2, v9

    aput v0, v2, v6

    aput v1, v2, v10

    goto :goto_6

    :cond_d
    aget v12, v2, v9

    aput v12, v2, v1

    aget v12, v2, v6

    aput v12, v2, v0

    aget v12, v2, v10

    aput v12, v2, v9

    aput v0, v2, v6

    aput v1, v2, v10

    :goto_6
    move v12, v6

    goto :goto_7

    :cond_e
    add-int/lit8 v12, v12, 0x1

    aget v13, v2, v12

    add-int/2addr v13, v0

    aput v13, v2, v12

    goto :goto_7

    :cond_f
    aget v13, v2, v12

    add-int/2addr v13, v0

    aput v13, v2, v12

    :goto_7
    add-int/2addr v11, v0

    goto/16 :goto_4

    :cond_10
    :goto_8
    invoke-direct {p0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->selectBestPatterns()[LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    move-result-object p1

    invoke-static {p1}, LvUK9P3/rjO3K1/czfy12;->orderBestPatterns([LvUK9P3/rjO3K1/czfy12;)V

    new-instance v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;-><init>([LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;)V

    return-object v0
.end method

.method protected final getImage()LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-object v0
.end method

.method protected final getPossibleCenters()Ljava/util/List;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/util/List<",
            "LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;",
            ">;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    return-object v0
.end method

.method protected final handlePossibleCenter([IIIZ)Z
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    aget v1, p1, v0

    const/4 v2, 0x1

    aget v3, p1, v2

    add-int/2addr v1, v3

    const/4 v3, 0x2

    aget v4, p1, v3

    add-int/2addr v1, v4

    const/4 v4, 0x3

    aget v4, p1, v4

    add-int/2addr v1, v4

    const/4 v4, 0x4

    aget v4, p1, v4

    add-int/2addr v1, v4

    invoke-static {p1, p3}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->centerFromEnd([II)F

    move-result p3

    float-to-int p3, p3

    aget v4, p1, v3

    invoke-direct {p0, p2, p3, v4, v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->crossCheckVertical(IIII)F

    move-result p2

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v4

    if-nez v4, :cond_5

    float-to-int v4, p2

    aget v5, p1, v3

    invoke-direct {p0, p3, v4, v5, v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->crossCheckHorizontal(IIII)F

    move-result p3

    invoke-static {p3}, Ljava/lang/Float;->isNaN(F)Z

    move-result v5

    if-nez v5, :cond_5

    if-eqz p4, :cond_1

    float-to-int p4, p3

    aget p1, p1, v3

    invoke-direct {p0, v4, p4, p1, v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->crossCheckDiagonal(IIII)Z

    move-result p1

    if-eqz p1, :cond_5

    :cond_1
    int-to-float p1, v1

    const/high16 p4, 0x40e00000    # 7.0f

    div-float/2addr p1, p4

    :goto_1
    iget-object p4, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {p4}, Ljava/util/List;->size()I

    move-result p4

    if-lt v0, p4, :cond_2

    new-instance p4, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-direct {p4, p3, p2, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;-><init>(FFF)V

    iget-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {p1, p4}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    if-eqz p1, :cond_3

    invoke-interface {p1, p4}, LvUK9P3/rjO3K1/oEnWf2;->foundPossibleResultPoint(LvUK9P3/rjO3K1/czfy12;)V

    goto :goto_2

    :cond_2
    iget-object p4, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-interface {p4, v0}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p4

    check-cast p4, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    invoke-virtual {p4, p1, p2, p3}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->aboutEquals(FFF)Z

    move-result v1

    if-eqz v1, :cond_4

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->possibleCenters:Ljava/util/List;

    invoke-virtual {p4, p2, p3, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->combineEstimate(FFF)LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    move-result-object p1

    invoke-interface {v1, v0, p1}, Ljava/util/List;->set(ILjava/lang/Object;)Ljava/lang/Object;

    :cond_3
    :goto_2
    return v2

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_5
    return v0
.end method
