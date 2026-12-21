.class public abstract LvUK9P3/rjO3K1/qHTYW2/wZa8R1;
.super Ljava/lang/Object;


# static fields
.field private static gridSampler:LvUK9P3/rjO3K1/qHTYW2/wZa8R1;


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/g1WA12;

    invoke-direct {v0}, LvUK9P3/rjO3K1/qHTYW2/g1WA12;-><init>()V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/wZa8R1;->gridSampler:LvUK9P3/rjO3K1/qHTYW2/wZa8R1;

    return-void
.end method

.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method protected static checkAndNudgePoints(LvUK9P3/rjO3K1/qHTYW2/fV5820;[F)V
    .locals 9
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
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result p0

    const/4 v1, 0x1

    const/4 v2, 0x0

    move v4, v1

    move v3, v2

    :goto_1
    array-length v5, p1

    const/4 v6, 0x0

    const/4 v7, -0x1

    if-ge v3, v5, :cond_7

    if-nez v4, :cond_1

    goto :goto_6

    :cond_1
    aget v4, p1, v3

    float-to-int v4, v4

    add-int/lit8 v5, v3, 0x1

    aget v8, p1, v5

    float-to-int v8, v8

    if-lt v4, v7, :cond_6

    if-gt v4, v0, :cond_6

    if-lt v8, v7, :cond_6

    if-gt v8, p0, :cond_6

    if-ne v4, v7, :cond_2

    aput v6, p1, v3

    :goto_2
    move v4, v1

    goto :goto_3

    :cond_2
    if-ne v4, v0, :cond_3

    add-int/lit8 v4, v0, -0x1

    int-to-float v4, v4

    aput v4, p1, v3

    goto :goto_2

    :cond_3
    move v4, v2

    :goto_3
    if-ne v8, v7, :cond_4

    aput v6, p1, v5

    :goto_4
    move v4, v1

    goto :goto_5

    :cond_4
    if-ne v8, p0, :cond_5

    add-int/lit8 v4, p0, -0x1

    int-to-float v4, v4

    aput v4, p1, v5

    goto :goto_4

    :cond_5
    :goto_5
    add-int/lit8 v3, v3, 0x2

    goto :goto_1

    :cond_6
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_7
    :goto_6
    array-length v3, p1

    add-int/lit8 v3, v3, -0x2

    move v4, v1

    :goto_7
    if-ltz v3, :cond_e

    if-nez v4, :cond_8

    goto :goto_c

    :cond_8
    aget v4, p1, v3

    float-to-int v4, v4

    add-int/lit8 v5, v3, 0x1

    aget v8, p1, v5

    float-to-int v8, v8

    if-lt v4, v7, :cond_d

    if-gt v4, v0, :cond_d

    if-lt v8, v7, :cond_d

    if-gt v8, p0, :cond_d

    if-ne v4, v7, :cond_9

    aput v6, p1, v3

    :goto_8
    move v4, v1

    goto :goto_9

    :cond_9
    if-ne v4, v0, :cond_a

    add-int/lit8 v4, v0, -0x1

    int-to-float v4, v4

    aput v4, p1, v3

    goto :goto_8

    :cond_a
    move v4, v2

    :goto_9
    if-ne v8, v7, :cond_b

    aput v6, p1, v5

    :goto_a
    move v4, v1

    goto :goto_b

    :cond_b
    if-ne v8, p0, :cond_c

    add-int/lit8 v4, p0, -0x1

    int-to-float v4, v4

    aput v4, p1, v5

    goto :goto_a

    :cond_c
    :goto_b
    add-int/lit8 v3, v3, -0x2

    goto :goto_7

    :cond_d
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_e
    :goto_c
    return-void
.end method

.method public static getInstance()LvUK9P3/rjO3K1/qHTYW2/wZa8R1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/qHTYW2/wZa8R1;->gridSampler:LvUK9P3/rjO3K1/qHTYW2/wZa8R1;

    return-object v0
.end method

.method public static setGridSampler(LvUK9P3/rjO3K1/qHTYW2/wZa8R1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sput-object p0, LvUK9P3/rjO3K1/qHTYW2/wZa8R1;->gridSampler:LvUK9P3/rjO3K1/qHTYW2/wZa8R1;

    return-void
.end method


# virtual methods
.method public abstract sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;IIFFFFFFFFFFFFFFFF)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation
.end method

.method public abstract sampleGrid(LvUK9P3/rjO3K1/qHTYW2/fV5820;IILvUK9P3/rjO3K1/qHTYW2/kBGDC4;)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation
.end method
