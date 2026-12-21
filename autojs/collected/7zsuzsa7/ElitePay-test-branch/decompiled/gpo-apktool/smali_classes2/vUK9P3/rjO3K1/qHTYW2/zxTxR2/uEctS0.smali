.class public final LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;
.super Ljava/lang/Object;


# annotations
.annotation runtime Ljava/lang/Deprecated;
.end annotation


# static fields
.field private static final MAX_MODULES:I = 0x20


# instance fields
.field private final image:LvUK9P3/rjO3K1/qHTYW2/fV5820;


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

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-void
.end method

.method private blackWhiteRange(IIIIZ)[I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    add-int v0, p3, p4

    const/4 v1, 0x2

    div-int/2addr v0, v1

    move v2, v0

    :goto_1
    if-ge v2, p3, :cond_1

    goto :goto_4

    :cond_1
    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    if-eqz p5, :cond_2

    invoke-virtual {v3, v2, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    if-eqz v3, :cond_3

    goto :goto_2

    :cond_2
    invoke-virtual {v3, p1, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    if-eqz v3, :cond_3

    :goto_2
    add-int/lit8 v2, v2, -0x1

    goto :goto_1

    :cond_3
    move v3, v2

    :cond_4
    add-int/lit8 v3, v3, -0x1

    if-lt v3, p3, :cond_6

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    if-eqz p5, :cond_5

    invoke-virtual {v4, v3, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_3

    :cond_5
    invoke-virtual {v4, p1, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eqz v4, :cond_4

    :cond_6
    :goto_3
    sub-int v4, v2, v3

    if-lt v3, p3, :cond_8

    if-le v4, p2, :cond_7

    goto :goto_4

    :cond_7
    move v2, v3

    goto :goto_1

    :cond_8
    :goto_4
    const/4 p3, 0x1

    add-int/2addr v2, p3

    :goto_5
    if-lt v0, p4, :cond_9

    goto :goto_8

    :cond_9
    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    if-eqz p5, :cond_a

    invoke-virtual {v3, v0, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    if-eqz v3, :cond_b

    goto :goto_6

    :cond_a
    invoke-virtual {v3, p1, v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v3

    if-eqz v3, :cond_b

    :goto_6
    add-int/lit8 v0, v0, 0x1

    goto :goto_5

    :cond_b
    move v3, v0

    :cond_c
    add-int/2addr v3, p3

    if-ge v3, p4, :cond_e

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    if-eqz p5, :cond_d

    invoke-virtual {v4, v3, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eqz v4, :cond_c

    goto :goto_7

    :cond_d
    invoke-virtual {v4, p1, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eqz v4, :cond_c

    :cond_e
    :goto_7
    sub-int v4, v3, v0

    if-ge v3, p4, :cond_10

    if-le v4, p2, :cond_f

    goto :goto_8

    :cond_f
    move v0, v3

    goto :goto_5

    :cond_10
    :goto_8
    add-int/lit8 v0, v0, -0x1

    if-le v0, v2, :cond_11

    new-array p1, v1, [I

    const/4 p2, 0x0

    aput v2, p1, p2

    aput v0, p1, p3

    goto :goto_9

    :cond_11
    const/4 p1, 0x0

    :goto_9
    return-object p1
.end method

.method private findCornerFromCenter(IIIIIIIII)LvUK9P3/rjO3K1/czfy12;
    .locals 15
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
    move/from16 v0, p1

    move/from16 v1, p5

    const/4 v2, 0x0

    move/from16 v9, p8

    move v11, v0

    move v10, v1

    :goto_1
    if-ge v10, v9, :cond_b

    move/from16 v12, p7

    if-lt v10, v12, :cond_b

    move/from16 v13, p4

    if-ge v11, v13, :cond_b

    move/from16 v14, p3

    if-lt v11, v14, :cond_b

    if-nez p2, :cond_1

    const/4 v8, 0x1

    move-object v3, p0

    move v4, v10

    move/from16 v5, p9

    move/from16 v6, p3

    move/from16 v7, p4

    invoke-direct/range {v3 .. v8}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->blackWhiteRange(IIIIZ)[I

    move-result-object v3

    goto :goto_2

    :cond_1
    const/4 v8, 0x0

    move-object v3, p0

    move v4, v11

    move/from16 v5, p9

    move/from16 v6, p7

    move/from16 v7, p8

    invoke-direct/range {v3 .. v8}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->blackWhiteRange(IIIIZ)[I

    move-result-object v3

    :goto_2
    if-nez v3, :cond_a

    if-eqz v2, :cond_9

    const/4 v3, 0x1

    const/4 v4, 0x0

    if-nez p2, :cond_5

    sub-int v10, v10, p6

    aget v1, v2, v4

    if-ge v1, v0, :cond_4

    aget v1, v2, v3

    if-le v1, v0, :cond_3

    new-instance v0, LvUK9P3/rjO3K1/czfy12;

    if-lez p6, :cond_2

    move v3, v4

    :cond_2
    aget v1, v2, v3

    int-to-float v1, v1

    int-to-float v2, v10

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object v0

    :cond_3
    new-instance v0, LvUK9P3/rjO3K1/czfy12;

    aget v1, v2, v4

    int-to-float v1, v1

    int-to-float v2, v10

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object v0

    :cond_4
    new-instance v0, LvUK9P3/rjO3K1/czfy12;

    aget v1, v2, v3

    int-to-float v1, v1

    int-to-float v2, v10

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object v0

    :cond_5
    sub-int v11, v11, p2

    aget v0, v2, v4

    if-ge v0, v1, :cond_8

    aget v0, v2, v3

    if-le v0, v1, :cond_7

    new-instance v0, LvUK9P3/rjO3K1/czfy12;

    int-to-float v1, v11

    if-gez p2, :cond_6

    move v3, v4

    :cond_6
    aget v2, v2, v3

    int-to-float v2, v2

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object v0

    :cond_7
    new-instance v0, LvUK9P3/rjO3K1/czfy12;

    int-to-float v1, v11

    aget v2, v2, v4

    int-to-float v2, v2

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object v0

    :cond_8
    new-instance v0, LvUK9P3/rjO3K1/czfy12;

    int-to-float v1, v11

    aget v2, v2, v3

    int-to-float v2, v2

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object v0

    :cond_9
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_a
    add-int v10, v10, p6

    add-int v11, v11, p2

    move-object v2, v3

    goto/16 :goto_1

    :cond_b
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0
.end method


# virtual methods
.method public detect()[LvUK9P3/rjO3K1/czfy12;
    .locals 24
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
    move-object/from16 v10, p0

    iget-object v0, v10, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v11

    iget-object v0, v10, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v12

    div-int/lit8 v13, v11, 0x2

    div-int/lit8 v14, v12, 0x2

    div-int/lit16 v0, v11, 0x100

    const/4 v15, 0x1

    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    move-result v9

    div-int/lit16 v0, v12, 0x100

    invoke-static {v15, v0}, Ljava/lang/Math;->max(II)I

    move-result v8

    neg-int v7, v9

    div-int/lit8 v16, v14, 0x2

    const/4 v2, 0x0

    const/16 v17, 0x0

    const/16 v18, 0x0

    move-object/from16 v0, p0

    move v1, v14

    move/from16 v3, v17

    move v4, v12

    move v5, v13

    move v6, v7

    move/from16 v19, v7

    move/from16 v7, v18

    move/from16 v20, v8

    move v8, v11

    move/from16 v18, v9

    move/from16 v9, v16

    invoke-direct/range {v0 .. v9}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->findCornerFromCenter(IIIIIIIII)LvUK9P3/rjO3K1/czfy12;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v0

    float-to-int v0, v0

    add-int/lit8 v21, v0, -0x1

    move/from16 v9, v20

    neg-int v2, v9

    div-int/lit8 v20, v13, 0x2

    const/4 v6, 0x0

    move-object/from16 v0, p0

    move/from16 v7, v21

    move/from16 v17, v9

    move/from16 v9, v20

    invoke-direct/range {v0 .. v9}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->findCornerFromCenter(IIIIIIIII)LvUK9P3/rjO3K1/czfy12;

    move-result-object v22

    invoke-virtual/range {v22 .. v22}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    float-to-int v0, v0

    add-int/lit8 v23, v0, -0x1

    move-object/from16 v0, p0

    move/from16 v2, v17

    move/from16 v3, v23

    invoke-direct/range {v0 .. v9}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->findCornerFromCenter(IIIIIIIII)LvUK9P3/rjO3K1/czfy12;

    move-result-object v12

    invoke-virtual {v12}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    float-to-int v0, v0

    add-int/lit8 v17, v0, 0x1

    const/4 v2, 0x0

    move-object/from16 v0, p0

    move/from16 v4, v17

    move/from16 v6, v18

    move/from16 v9, v16

    invoke-direct/range {v0 .. v9}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->findCornerFromCenter(IIIIIIIII)LvUK9P3/rjO3K1/czfy12;

    move-result-object v11

    invoke-virtual {v11}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result v0

    float-to-int v0, v0

    add-int/lit8 v8, v0, 0x1

    div-int/lit8 v9, v14, 0x4

    move-object/from16 v0, p0

    move/from16 v6, v19

    invoke-direct/range {v0 .. v9}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/uEctS0;->findCornerFromCenter(IIIIIIIII)LvUK9P3/rjO3K1/czfy12;

    move-result-object v0

    const/4 v1, 0x4

    new-array v1, v1, [LvUK9P3/rjO3K1/czfy12;

    aput-object v0, v1, v2

    aput-object v22, v1, v15

    const/4 v0, 0x2

    aput-object v12, v1, v0

    const/4 v0, 0x3

    aput-object v11, v1, v0

    return-object v1
.end method
