.class final LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;
.super Ljava/lang/Object;


# instance fields
.field private final crossCheckStateCount:[I

.field private final height:I

.field private final image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

.field private final moduleSize:F

.field private final possibleCenters:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;",
            ">;"
        }
    .end annotation
.end field

.field private final resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

.field private final startX:I

.field private final startY:I

.field private final width:I


# direct methods
.method constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;IIIIFLvUK9P3/rjO3K1/oEnWf2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    new-instance p1, Ljava/util/ArrayList;

    const/4 v0, 0x5

    invoke-direct {p1, v0}, Ljava/util/ArrayList;-><init>(I)V

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->possibleCenters:Ljava/util/List;

    iput p2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->startX:I

    iput p3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->startY:I

    iput p4, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->width:I

    iput p5, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->height:I

    iput p6, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->moduleSize:F

    const/4 p1, 0x3

    new-array p1, p1, [I

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->crossCheckStateCount:[I

    iput-object p7, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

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
    const/4 v0, 0x2

    aget v0, p0, v0

    sub-int/2addr p1, v0

    int-to-float p1, p1

    const/4 v0, 0x1

    aget p0, p0, v0

    int-to-float p0, p0

    const/high16 v0, 0x40000000    # 2.0f

    div-float/2addr p0, v0

    sub-float/2addr p1, p0

    return p1
.end method

.method private crossCheckVertical(IIII)F
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    iget-object v2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->crossCheckStateCount:[I

    const/4 v3, 0x0

    aput v3, v2, v3

    const/4 v4, 0x1

    aput v3, v2, v4

    const/4 v5, 0x2

    aput v3, v2, v5

    move v6, p1

    :goto_1
    if-ltz v6, :cond_2

    invoke-virtual {v0, p2, v6}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v7

    if-eqz v7, :cond_2

    aget v7, v2, v4

    if-le v7, p3, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v7, v7, 0x1

    aput v7, v2, v4

    add-int/lit8 v6, v6, -0x1

    goto :goto_1

    :cond_2
    :goto_2
    const/high16 v7, 0x7fc00000    # Float.NaN

    if-ltz v6, :cond_e

    aget v8, v2, v4

    if-le v8, p3, :cond_3

    goto/16 :goto_9

    :cond_3
    :goto_3
    if-ltz v6, :cond_5

    invoke-virtual {v0, p2, v6}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v8

    if-nez v8, :cond_5

    aget v8, v2, v3

    if-le v8, p3, :cond_4

    goto :goto_4

    :cond_4
    add-int/lit8 v8, v8, 0x1

    aput v8, v2, v3

    add-int/lit8 v6, v6, -0x1

    goto :goto_3

    :cond_5
    :goto_4
    aget v6, v2, v3

    if-le v6, p3, :cond_6

    return v7

    :cond_6
    add-int/2addr p1, v4

    :goto_5
    if-ge p1, v1, :cond_8

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v6

    if-eqz v6, :cond_8

    aget v6, v2, v4

    if-le v6, p3, :cond_7

    goto :goto_6

    :cond_7
    add-int/lit8 v6, v6, 0x1

    aput v6, v2, v4

    add-int/lit8 p1, p1, 0x1

    goto :goto_5

    :cond_8
    :goto_6
    if-eq p1, v1, :cond_e

    aget v6, v2, v4

    if-le v6, p3, :cond_9

    goto :goto_9

    :cond_9
    :goto_7
    if-ge p1, v1, :cond_b

    invoke-virtual {v0, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v6

    if-nez v6, :cond_b

    aget v6, v2, v5

    if-le v6, p3, :cond_a

    goto :goto_8

    :cond_a
    add-int/lit8 v6, v6, 0x1

    aput v6, v2, v5

    add-int/lit8 p1, p1, 0x1

    goto :goto_7

    :cond_b
    :goto_8
    aget p2, v2, v5

    if-le p2, p3, :cond_c

    return v7

    :cond_c
    aget p3, v2, v3

    aget v0, v2, v4

    add-int/2addr p3, v0

    add-int/2addr p3, p2

    sub-int/2addr p3, p4

    invoke-static {p3}, Ljava/lang/Math;->abs(I)I

    move-result p2

    mul-int/lit8 p2, p2, 0x5

    mul-int/2addr p4, v5

    if-lt p2, p4, :cond_d

    return v7

    :cond_d
    invoke-direct {p0, v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->foundPatternCross([I)Z

    move-result p2

    if-eqz p2, :cond_e

    invoke-static {v2, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->centerFromEnd([II)F

    move-result v7

    :cond_e
    :goto_9
    return v7
.end method

.method private foundPatternCross([I)Z
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->moduleSize:F

    const/high16 v1, 0x40000000    # 2.0f

    div-float v1, v0, v1

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    const/4 v4, 0x3

    if-lt v3, v4, :cond_1

    const/4 p1, 0x1

    return p1

    :cond_1
    aget v4, p1, v3

    int-to-float v4, v4

    sub-float v4, v0, v4

    invoke-static {v4}, Ljava/lang/Math;->abs(F)F

    move-result v4

    cmpl-float v4, v4, v1

    if-ltz v4, :cond_2

    return v2

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1
.end method

.method private handlePossibleCenter([III)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;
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

    invoke-static {p1, p3}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->centerFromEnd([II)F

    move-result p3

    float-to-int v4, p3

    aget v5, p1, v2

    mul-int/2addr v5, v3

    invoke-direct {p0, p2, v4, v5, v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->crossCheckVertical(IIII)F

    move-result p2

    invoke-static {p2}, Ljava/lang/Float;->isNaN(F)Z

    move-result v1

    if-nez v1, :cond_3

    aget v0, p1, v0

    aget v1, p1, v2

    add-int/2addr v0, v1

    aget p1, p1, v3

    add-int/2addr v0, p1

    int-to-float p1, v0

    const/high16 v0, 0x40400000    # 3.0f

    div-float/2addr p1, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    :cond_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v1

    if-nez v1, :cond_2

    new-instance v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    invoke-direct {v0, p3, p2, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;-><init>(FFF)V

    iget-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->possibleCenters:Ljava/util/List;

    invoke-interface {p1, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    iget-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    if-eqz p1, :cond_3

    invoke-interface {p1, v0}, LvUK9P3/rjO3K1/oEnWf2;->foundPossibleResultPoint(LvUK9P3/rjO3K1/czfy12;)V

    goto :goto_1

    :cond_2
    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    invoke-virtual {v1, p1, p2, p3}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->aboutEquals(FFF)Z

    move-result v2

    if-eqz v2, :cond_1

    invoke-virtual {v1, p2, p3, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;->combineEstimate(FFF)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    move-result-object p1

    return-object p1

    :cond_3
    :goto_1
    const/4 p1, 0x0

    return-object p1
.end method


# virtual methods
.method find()LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;
    .locals 13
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
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->startX:I

    iget v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->height:I

    iget v2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->width:I

    add-int/2addr v2, v0

    iget v3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->startY:I

    div-int/lit8 v4, v1, 0x2

    add-int/2addr v3, v4

    const/4 v4, 0x3

    new-array v4, v4, [I

    const/4 v5, 0x0

    move v6, v5

    :goto_1
    if-lt v6, v1, :cond_2

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->isEmpty()Z

    move-result v0

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->possibleCenters:Ljava/util/List;

    invoke-interface {v0, v5}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    return-object v0

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_2
    and-int/lit8 v7, v6, 0x1

    const/4 v8, 0x2

    if-nez v7, :cond_3

    add-int/lit8 v7, v6, 0x1

    div-int/2addr v7, v8

    goto :goto_2

    :cond_3
    add-int/lit8 v7, v6, 0x1

    div-int/2addr v7, v8

    neg-int v7, v7

    :goto_2
    add-int/2addr v7, v3

    aput v5, v4, v5

    const/4 v9, 0x1

    aput v5, v4, v9

    aput v5, v4, v8

    move v10, v0

    :goto_3
    if-ge v10, v2, :cond_5

    iget-object v11, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v11, v10, v7}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v11

    if-eqz v11, :cond_4

    goto :goto_4

    :cond_4
    add-int/lit8 v10, v10, 0x1

    goto :goto_3

    :cond_5
    :goto_4
    move v11, v5

    :goto_5
    if-lt v10, v2, :cond_7

    invoke-direct {p0, v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->foundPatternCross([I)Z

    move-result v8

    if-eqz v8, :cond_6

    invoke-direct {p0, v4, v7, v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->handlePossibleCenter([III)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    move-result-object v7

    if-eqz v7, :cond_6

    return-object v7

    :cond_6
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_7
    iget-object v12, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v12, v10, v7}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v12

    if-eqz v12, :cond_b

    if-ne v11, v9, :cond_8

    aget v12, v4, v9

    add-int/2addr v12, v9

    aput v12, v4, v9

    goto :goto_6

    :cond_8
    if-ne v11, v8, :cond_a

    invoke-direct {p0, v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->foundPatternCross([I)Z

    move-result v11

    if-eqz v11, :cond_9

    invoke-direct {p0, v4, v7, v10}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->handlePossibleCenter([III)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    move-result-object v11

    if-eqz v11, :cond_9

    return-object v11

    :cond_9
    aget v11, v4, v8

    aput v11, v4, v5

    aput v9, v4, v9

    aput v5, v4, v8

    move v11, v9

    goto :goto_6

    :cond_a
    add-int/lit8 v11, v11, 0x1

    aget v12, v4, v11

    add-int/2addr v12, v9

    aput v12, v4, v11

    goto :goto_6

    :cond_b
    if-ne v11, v9, :cond_c

    add-int/lit8 v11, v11, 0x1

    :cond_c
    aget v12, v4, v11

    add-int/2addr v12, v9

    aput v12, v4, v11

    :goto_6
    add-int/lit8 v10, v10, 0x1

    goto :goto_5
.end method
