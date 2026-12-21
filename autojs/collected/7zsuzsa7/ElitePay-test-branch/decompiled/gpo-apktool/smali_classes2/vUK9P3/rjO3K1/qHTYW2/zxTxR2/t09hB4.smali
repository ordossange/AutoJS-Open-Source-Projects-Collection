.class public final LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;
.super Ljava/lang/Object;


# static fields
.field private static final CORR:I = 0x1

.field private static final INIT_SIZE:I = 0xa


# instance fields
.field private final downInit:I

.field private final height:I

.field private final image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

.field private final leftInit:I

.field private final rightInit:I

.field private final upInit:I

.field private final width:I


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 3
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
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v0

    div-int/lit8 v0, v0, 0x2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    div-int/lit8 v1, v1, 0x2

    const/16 v2, 0xa

    invoke-direct {p0, p1, v2, v0, v1}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;-><init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;III)V

    return-void
.end method

.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;III)V
    .locals 3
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
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v0

    iput v0, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->height:I

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result p1

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->width:I

    div-int/lit8 p2, p2, 0x2

    sub-int v1, p3, p2

    iput v1, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->leftInit:I

    add-int/2addr p3, p2

    iput p3, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->rightInit:I

    sub-int v2, p4, p2

    iput v2, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->upInit:I

    add-int/2addr p4, p2

    iput p4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->downInit:I

    if-ltz v2, :cond_1

    if-ltz v1, :cond_1

    if-ge p4, v0, :cond_1

    if-ge p3, p1, :cond_1

    return-void

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1
.end method

.method private centerEdges(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)[LvUK9P3/rjO3K1/czfy12;
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result p1

    invoke-virtual {p2}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v1

    invoke-virtual {p2}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result p2

    invoke-virtual {p3}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v2

    invoke-virtual {p3}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result p3

    invoke-virtual {p4}, LvUK9P3/rjO3K1/czfy12;->getX()F

    move-result v3

    invoke-virtual {p4}, LvUK9P3/rjO3K1/czfy12;->getY()F

    move-result p4

    iget v4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->width:I

    int-to-float v4, v4

    const/high16 v5, 0x40000000    # 2.0f

    div-float/2addr v4, v5

    cmpg-float v4, v0, v4

    const/4 v5, 0x3

    const/4 v6, 0x2

    const/4 v7, 0x1

    const/4 v8, 0x0

    const/4 v9, 0x4

    const/high16 v10, 0x3f800000    # 1.0f

    if-gez v4, :cond_1

    new-array v4, v9, [LvUK9P3/rjO3K1/czfy12;

    new-instance v9, LvUK9P3/rjO3K1/czfy12;

    sub-float/2addr v3, v10

    add-float/2addr p4, v10

    invoke-direct {v9, v3, p4}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object v9, v4, v8

    new-instance p4, LvUK9P3/rjO3K1/czfy12;

    add-float/2addr v1, v10

    add-float/2addr p2, v10

    invoke-direct {p4, v1, p2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object p4, v4, v7

    new-instance p2, LvUK9P3/rjO3K1/czfy12;

    sub-float/2addr v2, v10

    sub-float/2addr p3, v10

    invoke-direct {p2, v2, p3}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object p2, v4, v6

    new-instance p2, LvUK9P3/rjO3K1/czfy12;

    add-float/2addr v0, v10

    sub-float/2addr p1, v10

    invoke-direct {p2, v0, p1}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object p2, v4, v5

    return-object v4

    :cond_1
    new-array v4, v9, [LvUK9P3/rjO3K1/czfy12;

    new-instance v9, LvUK9P3/rjO3K1/czfy12;

    add-float/2addr v3, v10

    add-float/2addr p4, v10

    invoke-direct {v9, v3, p4}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object v9, v4, v8

    new-instance p4, LvUK9P3/rjO3K1/czfy12;

    add-float/2addr v1, v10

    sub-float/2addr p2, v10

    invoke-direct {p4, v1, p2}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object p4, v4, v7

    new-instance p2, LvUK9P3/rjO3K1/czfy12;

    sub-float/2addr v2, v10

    add-float/2addr p3, v10

    invoke-direct {p2, v2, p3}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object p2, v4, v6

    new-instance p2, LvUK9P3/rjO3K1/czfy12;

    sub-float/2addr v0, v10

    sub-float/2addr p1, v10

    invoke-direct {p2, v0, p1}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    aput-object p2, v4, v5

    return-object v4
.end method

.method private containsBlackPoint(IIIZ)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    if-eqz p4, :cond_3

    :goto_1
    if-le p1, p2, :cond_1

    goto :goto_3

    :cond_1
    iget-object p4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {p4, p1, p3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result p4

    if-eqz p4, :cond_2

    return v0

    :cond_2
    add-int/lit8 p1, p1, 0x1

    goto :goto_1

    :cond_3
    :goto_2
    if-le p1, p2, :cond_4

    :goto_3
    const/4 p1, 0x0

    return p1

    :cond_4
    iget-object p4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {p4, p3, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result p4

    if-eqz p4, :cond_5

    return v0

    :cond_5
    add-int/lit8 p1, p1, 0x1

    goto :goto_2
.end method

.method private getBlackPointOnSegment(FFFF)LvUK9P3/rjO3K1/czfy12;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p1, p2, p3, p4}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->distance(FFFF)F

    move-result v0

    invoke-static {v0}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->round(F)I

    move-result v0

    sub-float/2addr p3, p1

    int-to-float v1, v0

    div-float/2addr p3, v1

    sub-float/2addr p4, p2

    div-float/2addr p4, v1

    const/4 v1, 0x0

    :goto_1
    if-lt v1, v0, :cond_1

    const/4 p1, 0x0

    return-object p1

    :cond_1
    int-to-float v2, v1

    mul-float v3, v2, p3

    add-float/2addr v3, p1

    invoke-static {v3}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->round(F)I

    move-result v3

    mul-float/2addr v2, p4

    add-float/2addr v2, p2

    invoke-static {v2}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/nmhcV2;->round(F)I

    move-result v2

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->image:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-virtual {v4, v3, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eqz v4, :cond_2

    new-instance p1, LvUK9P3/rjO3K1/czfy12;

    int-to-float p2, v3

    int-to-float p3, v2

    invoke-direct {p1, p2, p3}, LvUK9P3/rjO3K1/czfy12;-><init>(FF)V

    return-object p1

    :cond_2
    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method


# virtual methods
.method public detect()[LvUK9P3/rjO3K1/czfy12;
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
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->leftInit:I

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->rightInit:I

    iget v2, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->upInit:I

    iget v3, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->downInit:I

    const/4 v4, 0x0

    const/4 v5, 0x1

    move v7, v4

    move v8, v7

    move v9, v8

    move v10, v9

    move v11, v10

    move v6, v5

    :cond_1
    :goto_1
    if-nez v6, :cond_2

    goto :goto_7

    :cond_2
    move v12, v4

    move v6, v5

    :cond_3
    :goto_2
    if-nez v6, :cond_4

    if-nez v7, :cond_5

    :cond_4
    iget v6, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->width:I

    if-lt v1, v6, :cond_26

    :cond_5
    iget v6, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->width:I

    if-lt v1, v6, :cond_6

    :goto_3
    move v4, v5

    goto :goto_7

    :cond_6
    move v6, v5

    :cond_7
    :goto_4
    if-nez v6, :cond_8

    if-nez v8, :cond_9

    :cond_8
    iget v6, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->height:I

    if-lt v3, v6, :cond_24

    :cond_9
    iget v6, p0, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->height:I

    if-lt v3, v6, :cond_a

    goto :goto_3

    :cond_a
    move v6, v5

    :cond_b
    :goto_5
    if-nez v6, :cond_c

    if-nez v9, :cond_d

    :cond_c
    if-gez v0, :cond_22

    :cond_d
    if-gez v0, :cond_e

    goto :goto_3

    :cond_e
    move v6, v12

    move v12, v5

    :cond_f
    :goto_6
    if-nez v12, :cond_10

    if-nez v11, :cond_11

    :cond_10
    if-gez v2, :cond_20

    :cond_11
    if-gez v2, :cond_1f

    goto :goto_3

    :goto_7
    if-nez v4, :cond_1e

    if-eqz v10, :cond_1e

    sub-int v4, v1, v0

    const/4 v6, 0x0

    move v8, v5

    move-object v7, v6

    :goto_8
    if-nez v7, :cond_13

    if-lt v8, v4, :cond_12

    goto :goto_9

    :cond_12
    int-to-float v7, v0

    sub-int v9, v3, v8

    int-to-float v9, v9

    add-int v10, v0, v8

    int-to-float v10, v10

    int-to-float v11, v3

    invoke-direct {p0, v7, v9, v10, v11}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->getBlackPointOnSegment(FFFF)LvUK9P3/rjO3K1/czfy12;

    move-result-object v7

    add-int/lit8 v8, v8, 0x1

    goto :goto_8

    :cond_13
    :goto_9
    if-eqz v7, :cond_1d

    move v9, v5

    move-object v8, v6

    :goto_a
    if-nez v8, :cond_15

    if-lt v9, v4, :cond_14

    goto :goto_b

    :cond_14
    int-to-float v8, v0

    add-int v10, v2, v9

    int-to-float v10, v10

    add-int v11, v0, v9

    int-to-float v11, v11

    int-to-float v12, v2

    invoke-direct {p0, v8, v10, v11, v12}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->getBlackPointOnSegment(FFFF)LvUK9P3/rjO3K1/czfy12;

    move-result-object v8

    add-int/lit8 v9, v9, 0x1

    goto :goto_a

    :cond_15
    :goto_b
    if-eqz v8, :cond_1c

    move v9, v5

    move-object v0, v6

    :goto_c
    if-nez v0, :cond_17

    if-lt v9, v4, :cond_16

    goto :goto_d

    :cond_16
    int-to-float v0, v1

    add-int v10, v2, v9

    int-to-float v10, v10

    sub-int v11, v1, v9

    int-to-float v11, v11

    int-to-float v12, v2

    invoke-direct {p0, v0, v10, v11, v12}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->getBlackPointOnSegment(FFFF)LvUK9P3/rjO3K1/czfy12;

    move-result-object v0

    add-int/lit8 v9, v9, 0x1

    goto :goto_c

    :cond_17
    :goto_d
    if-eqz v0, :cond_1b

    :goto_e
    if-nez v6, :cond_19

    if-lt v5, v4, :cond_18

    goto :goto_f

    :cond_18
    int-to-float v2, v1

    sub-int v6, v3, v5

    int-to-float v6, v6

    sub-int v9, v1, v5

    int-to-float v9, v9

    int-to-float v10, v3

    invoke-direct {p0, v2, v6, v9, v10}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->getBlackPointOnSegment(FFFF)LvUK9P3/rjO3K1/czfy12;

    move-result-object v6

    add-int/lit8 v5, v5, 0x1

    goto :goto_e

    :cond_19
    :goto_f
    if-eqz v6, :cond_1a

    invoke-direct {p0, v6, v7, v0, v8}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->centerEdges(LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;LvUK9P3/rjO3K1/czfy12;)[LvUK9P3/rjO3K1/czfy12;

    move-result-object v0

    return-object v0

    :cond_1a
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_1b
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_1c
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_1d
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_1e
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object v0

    throw v0

    :cond_1f
    if-eqz v6, :cond_1

    move v10, v5

    goto/16 :goto_1

    :cond_20
    invoke-direct {p0, v0, v1, v2, v5}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->containsBlackPoint(IIIZ)Z

    move-result v12

    if-eqz v12, :cond_21

    add-int/lit8 v2, v2, -0x1

    move v6, v5

    move v11, v6

    goto/16 :goto_6

    :cond_21
    if-nez v11, :cond_f

    add-int/lit8 v2, v2, -0x1

    goto/16 :goto_6

    :cond_22
    invoke-direct {p0, v2, v3, v0, v4}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->containsBlackPoint(IIIZ)Z

    move-result v6

    if-eqz v6, :cond_23

    add-int/lit8 v0, v0, -0x1

    move v9, v5

    move v12, v9

    goto/16 :goto_5

    :cond_23
    if-nez v9, :cond_b

    add-int/lit8 v0, v0, -0x1

    goto/16 :goto_5

    :cond_24
    invoke-direct {p0, v0, v1, v3, v5}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->containsBlackPoint(IIIZ)Z

    move-result v6

    if-eqz v6, :cond_25

    add-int/lit8 v3, v3, 0x1

    move v8, v5

    move v12, v8

    goto/16 :goto_4

    :cond_25
    if-nez v8, :cond_7

    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_4

    :cond_26
    invoke-direct {p0, v2, v3, v1, v4}, LvUK9P3/rjO3K1/qHTYW2/zxTxR2/t09hB4;->containsBlackPoint(IIIZ)Z

    move-result v6

    if-eqz v6, :cond_27

    add-int/lit8 v1, v1, 0x1

    move v7, v5

    move v12, v7

    goto/16 :goto_2

    :cond_27
    if-nez v7, :cond_3

    add-int/lit8 v1, v1, 0x1

    goto/16 :goto_2
.end method
