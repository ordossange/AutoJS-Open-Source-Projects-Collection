.class public LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;
.super Ljava/lang/Object;


# instance fields
.field private final image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

.field private resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-void
.end method

.method private calculateModuleSizeOneWay(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    float-to-int v0, v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {p2}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v2

    float-to-int v2, v2

    invoke-virtual {p2}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v3

    float-to-int v3, v3

    invoke-direct {p0, v0, v1, v2, v3}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->sizeOfBlackWhiteBlackRunBothWays(IIII)F

    move-result v0

    invoke-virtual {p2}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v1

    float-to-int v1, v1

    invoke-virtual {p2}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result p2

    float-to-int p2, p2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v2

    float-to-int v2, v2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result p1

    float-to-int p1, p1

    invoke-direct {p0, v1, p2, v2, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->sizeOfBlackWhiteBlackRunBothWays(IIII)F

    move-result p1

    invoke-static {v0}, Ljava/lang/Float;->isNaN(F)Z

    move-result p2

    const/high16 v1, 0x40e00000    # 7.0f

    if-eqz p2, :cond_1

    div-float/2addr p1, v1

    return p1

    :cond_1
    invoke-static {p1}, Ljava/lang/Float;->isNaN(F)Z

    move-result p2

    if-eqz p2, :cond_2

    div-float/2addr v0, v1

    return v0

    :cond_2
    add-float/2addr v0, p1

    const/high16 p1, 0x41600000    # 14.0f

    div-float/2addr v0, p1

    return v0
.end method

.method private static computeDimension(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;F)I
    .locals 1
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
    invoke-static {p0, p1}, LvUK9P3/rjO3K1/czfy12;->distance(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result p1

    div-float/2addr p1, p3

    invoke-static {p1}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->round(F)I

    move-result p1

    invoke-static {p0, p2}, LvUK9P3/rjO3K1/czfy12;->distance(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result p0

    div-float/2addr p0, p3

    invoke-static {p0}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->round(F)I

    move-result p0

    add-int/2addr p1, p0

    const/4 p0, 0x2

    div-int/2addr p1, p0

    add-int/lit8 p2, p1, 0x7

    and-int/lit8 p3, p2, 0x3

    if-eqz p3, :cond_3

    if-eq p3, p0, :cond_2

    const/4 p0, 0x3

    if-eq p3, p0, :cond_1

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_2
    add-int/lit8 p2, p1, 0x6

    goto :goto_1

    :cond_3
    add-int/lit8 p2, p1, 0x8

    :goto_1
    return p2
.end method

.method private static createTransform(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;I)LvUK9P3/rjO3K1/qHTYW2/kBGDC4;
    .locals 18

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    move/from16 v0, p4

    int-to-float v0, v0

    const/high16 v1, 0x40600000    # 3.5f

    sub-float v9, v0, v1

    if-eqz p3, :cond_1

    invoke-virtual/range {p3 .. p3}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    invoke-virtual/range {p3 .. p3}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v1

    const/high16 v2, 0x40400000    # 3.0f

    sub-float v2, v9, v2

    move v14, v0

    move v15, v1

    move v7, v2

    goto :goto_1

    :cond_1
    invoke-virtual/range {p1 .. p1}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v1

    sub-float/2addr v0, v1

    invoke-virtual/range {p2 .. p2}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v1

    add-float/2addr v0, v1

    invoke-virtual/range {p1 .. p1}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v1

    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v2

    sub-float/2addr v1, v2

    invoke-virtual/range {p2 .. p2}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v2

    add-float/2addr v1, v2

    move v14, v0

    move v15, v1

    move v7, v9

    :goto_1
    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v10

    invoke-virtual/range {p0 .. p0}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v11

    invoke-virtual/range {p1 .. p1}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v12

    invoke-virtual/range {p1 .. p1}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v13

    invoke-virtual/range {p2 .. p2}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v16

    invoke-virtual/range {p2 .. p2}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v17

    const/high16 v2, 0x40600000    # 3.5f

    const/high16 v3, 0x40600000    # 3.5f

    const/high16 v5, 0x40600000    # 3.5f

    const/high16 v8, 0x40600000    # 3.5f

    move v4, v9

    move v6, v7

    invoke-static/range {v2 .. v17}, LvUK9P3/rjO3K1/qHTYW2/kBGDC4;->quadrilateralToQuadrilateral(FFFFFFFFFFFFFFFF)LvUK9P3/rjO3K1/qHTYW2/kBGDC4;

    move-result-object v0

    return-object v0
.end method

.method private static sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;LvUK9P3/rjO3K1/qHTYW2/kBGDC4;I)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 1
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
    invoke-static {}, LvUK9P3/rjO3K1/qHTYW2/wZa8R1;->getInstance()LvUK9P3/rjO3K1/qHTYW2/wZa8R1;

    move-result-object v0

    invoke-virtual {v0, p0, p2, p2, p1}, LvUK9P3/rjO3K1/qHTYW2/wZa8R1;->sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;IILvUK9P3/rjO3K1/qHTYW2/kBGDC4;)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object p0

    return-object p0
.end method

.method private sizeOfBlackWhiteBlackRun(IIII)F
    .locals 17

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sub-int v0, p4, p2

    invoke-static {v0}, Ljava/lang/Math;->abs(I)I

    move-result v0

    sub-int v1, p3, p1

    invoke-static {v1}, Ljava/lang/Math;->abs(I)I

    move-result v1

    const/4 v3, 0x1

    if-le v0, v1, :cond_1

    move v0, v3

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    if-eqz v0, :cond_2

    move/from16 v4, p1

    move/from16 v1, p2

    move/from16 v6, p3

    move/from16 v5, p4

    goto :goto_2

    :cond_2
    move/from16 v1, p1

    move/from16 v4, p2

    move/from16 v5, p3

    move/from16 v6, p4

    :goto_2
    sub-int v7, v5, v1

    invoke-static {v7}, Ljava/lang/Math;->abs(I)I

    move-result v7

    sub-int v8, v6, v4

    invoke-static {v8}, Ljava/lang/Math;->abs(I)I

    move-result v8

    neg-int v9, v7

    const/4 v10, 0x2

    div-int/2addr v9, v10

    const/4 v11, -0x1

    if-ge v1, v5, :cond_3

    move v12, v3

    goto :goto_3

    :cond_3
    move v12, v11

    :goto_3
    if-ge v4, v6, :cond_4

    move v11, v3

    :cond_4
    add-int/2addr v5, v12

    move v13, v1

    move v14, v4

    const/4 v15, 0x0

    :goto_4
    if-ne v13, v5, :cond_5

    move-object/from16 v3, p0

    move v0, v10

    goto :goto_9

    :cond_5
    if-eqz v0, :cond_6

    move v2, v14

    goto :goto_5

    :cond_6
    move v2, v13

    :goto_5
    if-eqz v0, :cond_7

    move v10, v13

    goto :goto_6

    :cond_7
    move v10, v14

    :goto_6
    if-ne v15, v3, :cond_8

    move/from16 v16, v0

    move v0, v3

    move/from16 p2, v12

    move-object/from16 v3, p0

    goto :goto_7

    :cond_8
    move-object/from16 v3, p0

    move/from16 v16, v0

    move/from16 p2, v12

    const/4 v0, 0x0

    :goto_7
    iget-object v12, v3, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v12, v2, v10}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v2

    if-ne v0, v2, :cond_a

    const/4 v0, 0x2

    if-ne v15, v0, :cond_9

    invoke-static {v13, v14, v1, v4}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->distance(IIII)F

    move-result v0

    return v0

    :cond_9
    add-int/lit8 v15, v15, 0x1

    goto :goto_8

    :cond_a
    const/4 v0, 0x2

    :goto_8
    add-int/2addr v9, v8

    if-lez v9, :cond_d

    if-ne v14, v6, :cond_c

    :goto_9
    if-ne v15, v0, :cond_b

    invoke-static {v5, v6, v1, v4}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->distance(IIII)F

    move-result v0

    return v0

    :cond_b
    const/high16 v0, 0x7fc00000    # Float.NaN

    return v0

    :cond_c
    add-int/2addr v14, v11

    sub-int/2addr v9, v7

    :cond_d
    add-int v13, v13, p2

    move/from16 v12, p2

    move v10, v0

    move/from16 v0, v16

    const/4 v3, 0x1

    goto :goto_4
.end method

.method private sizeOfBlackWhiteBlackRunBothWays(IIII)F
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3, p4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->sizeOfBlackWhiteBlackRun(IIII)F

    move-result v0

    sub-int/2addr p3, p1

    sub-int p3, p1, p3

    const/4 v1, 0x0

    const/high16 v2, 0x3f800000    # 1.0f

    if-gez p3, :cond_1

    int-to-float v3, p1

    sub-int p3, p1, p3

    int-to-float p3, p3

    div-float/2addr v3, p3

    move p3, v1

    goto :goto_1

    :cond_1
    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v3

    if-lt p3, v3, :cond_2

    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v3

    add-int/lit8 v3, v3, -0x1

    sub-int/2addr v3, p1

    int-to-float v3, v3

    sub-int/2addr p3, p1

    int-to-float p3, p3

    div-float/2addr v3, p3

    iget-object p3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {p3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result p3

    add-int/lit8 p3, p3, -0x1

    goto :goto_1

    :cond_2
    move v3, v2

    :goto_1
    int-to-float v4, p2

    sub-int/2addr p4, p2

    int-to-float p4, p4

    mul-float/2addr p4, v3

    sub-float p4, v4, p4

    float-to-int p4, p4

    if-gez p4, :cond_3

    sub-int p4, p2, p4

    int-to-float p4, p4

    div-float/2addr v4, p4

    goto :goto_2

    :cond_3
    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    if-lt p4, v1, :cond_4

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    add-int/lit8 v1, v1, -0x1

    sub-int/2addr v1, p2

    int-to-float v1, v1

    sub-int/2addr p4, p2

    int-to-float p4, p4

    div-float v4, v1, p4

    iget-object p4, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {p4}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result p4

    add-int/lit8 v1, p4, -0x1

    goto :goto_2

    :cond_4
    move v1, p4

    move v4, v2

    :goto_2
    int-to-float p4, p1

    sub-int/2addr p3, p1

    int-to-float p3, p3

    mul-float/2addr p3, v4

    add-float/2addr p4, p3

    float-to-int p3, p4

    invoke-direct {p0, p1, p2, p3, v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->sizeOfBlackWhiteBlackRun(IIII)F

    move-result p1

    add-float/2addr v0, p1

    sub-float/2addr v0, v2

    return v0
.end method


# virtual methods
.method protected final calculateModuleSize(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->calculateModuleSizeOneWay(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result p2

    invoke-direct {p0, p1, p3}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->calculateModuleSizeOneWay(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result p1

    add-float/2addr p2, p1

    const/high16 p1, 0x40000000    # 2.0f

    div-float/2addr p2, p1

    return p2
.end method

.method public detect()LvUK9P3/rjO3K1/qHTYW2/ebYcm4;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;,
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->detect(Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/ebYcm4;

    move-result-object v0

    return-object v0
.end method

.method public final detect(Ljava/util/Map;)LvUK9P3/rjO3K1/qHTYW2/ebYcm4;
    .locals 3
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/qHTYW2/ebYcm4;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;,
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-nez p1, :cond_1

    const/4 v0, 0x0

    goto :goto_1

    :cond_1
    sget-object v0, LvUK9P3/rjO3K1/hkbHZ8;->NEED_RESULT_POINT_CALLBACK:LvUK9P3/rjO3K1/hkbHZ8;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/rjO3K1/oEnWf2;

    :goto_1
    iput-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    new-instance v0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    iget-object v2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;LvUK9P3/rjO3K1/oEnWf2;)V

    invoke-virtual {v0, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/j4Fzm7;->find(Ljava/util/Map;)LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;

    move-result-object p1

    invoke-virtual {p0, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->processFinderPatternInfo(LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;)LvUK9P3/rjO3K1/qHTYW2/ebYcm4;

    move-result-object p1

    return-object p1
.end method

.method protected final findAlignmentInRegion(FIIF)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;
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
    mul-float/2addr p4, p1

    float-to-int p4, p4

    sub-int v0, p2, p4

    const/4 v1, 0x0

    invoke-static {v1, v0}, Ljava/lang/Math;->max(II)I

    move-result v4

    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v0

    add-int/lit8 v0, v0, -0x1

    add-int/2addr p2, p4

    invoke-static {v0, p2}, Ljava/lang/Math;->min(II)I

    move-result p2

    sub-int v6, p2, v4

    int-to-float p2, v6

    const/high16 v0, 0x40400000    # 3.0f

    mul-float/2addr v0, p1

    cmpg-float p2, p2, v0

    if-ltz p2, :cond_2

    sub-int p2, p3, p4

    invoke-static {v1, p2}, Ljava/lang/Math;->max(II)I

    move-result v5

    iget-object p2, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result p2

    add-int/lit8 p2, p2, -0x1

    add-int/2addr p3, p4

    invoke-static {p2, p3}, Ljava/lang/Math;->min(II)I

    move-result p2

    sub-int v7, p2, v5

    int-to-float p2, v7

    cmpg-float p2, p2, v0

    if-ltz p2, :cond_1

    new-instance p2, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;

    iget-object v3, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    iget-object v9, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    move-object v2, p2

    move v8, p1

    invoke-direct/range {v2 .. v9}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;IIIIFLvUK9P3/rjO3K1/oEnWf2;)V

    invoke-virtual {p2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/nE4vf7;->find()LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    move-result-object p1

    return-object p1

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1

    :cond_2
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1
.end method

.method protected final getImage()LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-object v0
.end method

.method protected final getResultPointCallback()LvUK9P3/rjO3K1/oEnWf2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->resultPointCallback:LvUK9P3/rjO3K1/oEnWf2;

    return-object v0
.end method

.method protected final processFinderPatternInfo(LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;)LvUK9P3/rjO3K1/qHTYW2/ebYcm4;
    .locals 10
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;,
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->getTopLeft()LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    move-result-object v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->getTopRight()LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    move-result-object v1

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/iv9Qd5;->getBottomLeft()LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;

    move-result-object p1

    invoke-virtual {p0, v0, v1, p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->calculateModuleSize(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)F

    move-result v2

    const/high16 v3, 0x3f800000    # 1.0f

    cmpg-float v4, v2, v3

    if-ltz v4, :cond_4

    invoke-static {v0, v1, p1, v2}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->computeDimension(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;F)I

    move-result v4

    invoke-static {v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getProvisionalVersionForDimension(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    move-result-object v5

    invoke-virtual {v5}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getDimensionForVersion()I

    move-result v6

    add-int/lit8 v6, v6, -0x7

    invoke-virtual {v5}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getAlignmentPatternCenters()[I

    move-result-object v5

    array-length v5, v5

    const/4 v7, 0x4

    if-lez v5, :cond_2

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getX()F

    move-result v5

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getX()F

    move-result v8

    sub-float/2addr v5, v8

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getX()F

    move-result v8

    add-float/2addr v5, v8

    invoke-virtual {v1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getY()F

    move-result v8

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getY()F

    move-result v9

    sub-float/2addr v8, v9

    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getY()F

    move-result v9

    add-float/2addr v8, v9

    const/high16 v9, 0x40400000    # 3.0f

    int-to-float v6, v6

    div-float/2addr v9, v6

    sub-float/2addr v3, v9

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getX()F

    move-result v6

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getX()F

    move-result v9

    sub-float/2addr v5, v9

    mul-float/2addr v5, v3

    add-float/2addr v6, v5

    float-to-int v5, v6

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getY()F

    move-result v6

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/tBnEV6;->getY()F

    move-result v9

    sub-float/2addr v8, v9

    mul-float/2addr v3, v8

    add-float/2addr v6, v3

    float-to-int v3, v6

    move v6, v7

    :goto_1
    const/16 v8, 0x10

    if-le v6, v8, :cond_1

    goto :goto_2

    :cond_1
    int-to-float v8, v6

    :try_start_0
    invoke-virtual {p0, v2, v5, v3, v8}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->findAlignmentInRegion(FIIF)LvUK9P3/rjO3K1/nSvS64/zxTxR2/oXpkm8;

    move-result-object v2
    :try_end_0
    .catch LvUK9P3/rjO3K1/a1Rqz6; {:try_start_0 .. :try_end_0} :catch_0

    goto :goto_3

    :catch_0
    shl-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    const/4 v2, 0x0

    :goto_3
    invoke-static {v0, v1, p1, v2, v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->createTransform(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;I)LvUK9P3/rjO3K1/qHTYW2/kBGDC4;

    move-result-object v3

    iget-object v5, p0, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-static {v5, v3, v4}, LvUK9P3/rjO3K1/nSvS64/zxTxR2/ve5Pa1;->sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;LvUK9P3/rjO3K1/qHTYW2/kBGDC4;I)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v3

    const/4 v4, 0x3

    const/4 v5, 0x2

    const/4 v6, 0x0

    const/4 v8, 0x1

    if-nez v2, :cond_3

    new-array v2, v4, [LvUK9P3/rjO3K1/czfy12;

    aput-object p1, v2, v6

    aput-object v0, v2, v8

    aput-object v1, v2, v5

    goto :goto_4

    :cond_3
    new-array v7, v7, [LvUK9P3/rjO3K1/czfy12;

    aput-object p1, v7, v6

    aput-object v0, v7, v8

    aput-object v1, v7, v5

    aput-object v2, v7, v4

    move-object v2, v7

    :goto_4
    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;

    invoke-direct {p1, v3, v2}, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;[LvUK9P3/rjO3K1/czfy12;)V

    return-object p1

    :cond_4
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1
.end method
