.class public final LvUK9P3/rjO3K1/qHTYW2/g1WA12;
.super LvUK9P3/rjO3K1/qHTYW2/wZa8R1;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/rjO3K1/qHTYW2/wZa8R1;-><init>()V

    return-void
.end method


# virtual methods
.method public sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;IIFFFFFFFFFFFFFFFF)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 5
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
    invoke-static/range {p4 .. p19}, LvUK9P3/rjO3K1/qHTYW2/kBGDC4;->quadrilateralToQuadrilateral(FFFFFFFFFFFFFFFF)LvUK9P3/rjO3K1/qHTYW2/kBGDC4;

    move-result-object v0

    move-object v1, p0

    move-object v2, p1

    move v3, p2

    move v4, p3

    invoke-virtual {p0, p1, p2, p3, v0}, LvUK9P3/rjO3K1/qHTYW2/g1WA12;->sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;IILvUK9P3/rjO3K1/qHTYW2/kBGDC4;)LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v0

    return-object v0
.end method

.method public sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;IILvUK9P3/rjO3K1/qHTYW2/kBGDC4;)LvUK9P3/rjO3K1/qHTYW2/fV5820;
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
    if-lez p2, :cond_5

    if-lez p3, :cond_5

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v0, p2, p3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    mul-int/lit8 p2, p2, 0x2

    new-array v1, p2, [F

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-lt v3, p3, :cond_1

    return-object v0

    :cond_1
    int-to-float v4, v3

    const/high16 v5, 0x3f000000    # 0.5f

    add-float/2addr v4, v5

    move v6, v2

    :goto_2
    if-lt v6, p2, :cond_4

    invoke-virtual {p4, v1}, LvUK9P3/rjO3K1/qHTYW2/kBGDC4;->transformPoints([F)V

    invoke-static {p1, v1}, LvUK9P3/rjO3K1/qHTYW2/g1WA12;->checkAndNudgePoints(LvUK9P3/rjO3K1/qHTYW2/fV5820;[F)V

    move v4, v2

    :goto_3
    if-lt v4, p2, :cond_2

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    :try_start_0
    aget v5, v1, v4

    float-to-int v5, v5

    add-int/lit8 v6, v4, 0x1

    aget v6, v1, v6

    float-to-int v6, v6

    invoke-virtual {p1, v5, v6}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v5

    if-eqz v5, :cond_3

    div-int/lit8 v5, v4, 0x2

    invoke-virtual {v0, v5, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->set(II)V
    :try_end_0
    .catch Ljava/lang/ArrayIndexOutOfBoundsException; {:try_start_0 .. :try_end_0} :catch_0

    :cond_3
    add-int/lit8 v4, v4, 0x2

    goto :goto_3

    :catch_0
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1

    :cond_4
    div-int/lit8 v7, v6, 0x2

    int-to-float v7, v7

    add-float/2addr v7, v5

    aput v7, v1, v6

    add-int/lit8 v7, v6, 0x1

    aput v4, v1, v7

    add-int/lit8 v6, v6, 0x2

    goto :goto_2

    :cond_5
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1
.end method
