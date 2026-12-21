.class public LvUK9P3/rjO3K1/qHTYW2/tuIBP4;
.super LvUK9P3/rjO3K1/nCmOu5;


# static fields
.field private static final EMPTY:[B

.field private static final LUMINANCE_BITS:I = 0x5

.field private static final LUMINANCE_BUCKETS:I = 0x20

.field private static final LUMINANCE_SHIFT:I = 0x3


# instance fields
.field private final buckets:[I

.field private luminances:[B


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    new-array v0, v0, [B

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->EMPTY:[B

    return-void
.end method

.method public constructor <init>(LvUK9P3/rjO3K1/lOBlb2;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/nCmOu5;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    sget-object p1, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->EMPTY:[B

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->luminances:[B

    const/16 p1, 0x20

    new-array p1, p1, [I

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->buckets:[I

    return-void
.end method

.method private static estimateBlackPoint([I)I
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
    array-length v0, p0

    const/4 v1, 0x0

    move v2, v1

    move v3, v2

    move v4, v3

    move v5, v4

    :goto_1
    if-lt v2, v0, :cond_7

    move v2, v1

    move v3, v2

    :goto_2
    if-lt v1, v0, :cond_5

    if-le v5, v3, :cond_1

    goto :goto_3

    :cond_1
    move v8, v5

    move v5, v3

    move v3, v8

    :goto_3
    sub-int v1, v5, v3

    div-int/lit8 v0, v0, 0x10

    if-le v1, v0, :cond_4

    add-int/lit8 v0, v5, -0x1

    const/4 v1, -0x1

    move v2, v1

    move v1, v0

    :goto_4
    if-gt v0, v3, :cond_2

    shl-int/lit8 p0, v1, 0x3

    return p0

    :cond_2
    sub-int v6, v0, v3

    mul-int/2addr v6, v6

    sub-int v7, v5, v0

    mul-int/2addr v6, v7

    aget v7, p0, v0

    sub-int v7, v4, v7

    mul-int/2addr v6, v7

    if-le v6, v2, :cond_3

    move v1, v0

    move v2, v6

    :cond_3
    add-int/lit8 v0, v0, -0x1

    goto :goto_4

    :cond_4
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p0

    throw p0

    :cond_5
    sub-int v6, v1, v5

    aget v7, p0, v1

    mul-int/2addr v7, v6

    mul-int/2addr v7, v6

    if-le v7, v2, :cond_6

    move v3, v1

    move v2, v7

    :cond_6
    add-int/lit8 v1, v1, 0x1

    goto :goto_2

    :cond_7
    aget v6, p0, v2

    if-le v6, v3, :cond_8

    move v5, v2

    move v3, v6

    :cond_8
    if-le v6, v4, :cond_9

    move v4, v6

    :cond_9
    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method private initArrays(I)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->luminances:[B

    array-length v0, v0

    if-ge v0, p1, :cond_1

    new-array p1, p1, [B

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->luminances:[B

    :cond_1
    const/4 p1, 0x0

    move v0, p1

    :goto_1
    const/16 v1, 0x20

    if-lt v0, v1, :cond_2

    return-void

    :cond_2
    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->buckets:[I

    aput p1, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1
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
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-object v0
.end method

.method public getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;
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
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getWidth()I

    move-result v1

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getHeight()I

    move-result v2

    new-instance v3, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v3, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    invoke-direct {p0, v1}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->initArrays(I)V

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->buckets:[I

    const/4 v5, 0x1

    move v6, v5

    :goto_1
    const/4 v7, 0x5

    if-lt v6, v7, :cond_4

    invoke-static {v4}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->estimateBlackPoint([I)I

    move-result v8

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getMatrix()[B

    move-result-object v9

    const/4 v10, 0x0

    move v11, v10

    :goto_2
    if-lt v11, v2, :cond_1

    return-object v3

    :cond_1
    mul-int v12, v11, v1

    move v0, v10

    :goto_3
    if-lt v0, v1, :cond_2

    add-int/lit8 v11, v11, 0x1

    goto :goto_2

    :cond_2
    add-int v4, v12, v0

    aget-byte v4, v9, v4

    and-int/lit16 v4, v4, 0xff

    if-ge v4, v8, :cond_3

    invoke-virtual {v3, v0, v11}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->set(II)V

    :cond_3
    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_4
    mul-int v8, v2, v6

    div-int/2addr v8, v7

    iget-object v9, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->luminances:[B

    invoke-virtual {v0, v8, v9}, LvUK9P3/rjO3K1/lOBlb2;->getRow(I[B)[B

    move-result-object v8

    mul-int/lit8 v9, v1, 0x4

    div-int/2addr v9, v7

    div-int/lit8 v7, v1, 0x5

    :goto_4
    if-lt v7, v9, :cond_5

    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_5
    aget-byte v10, v8, v7

    and-int/lit16 v10, v10, 0xff

    shr-int/lit8 v10, v10, 0x3

    aget v11, v4, v10

    add-int/2addr v11, v5

    aput v11, v4, v10

    add-int/lit8 v7, v7, 0x1

    goto :goto_4
.end method

.method public getBlackRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;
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
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getWidth()I

    move-result v1

    if-eqz p2, :cond_2

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result v2

    if-ge v2, v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->clear()V

    goto :goto_2

    :cond_2
    :goto_1
    new-instance p2, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {p2, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>(I)V

    :goto_2
    invoke-direct {p0, v1}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->initArrays(I)V

    iget-object v2, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->luminances:[B

    invoke-virtual {v0, p1, v2}, LvUK9P3/rjO3K1/lOBlb2;->getRow(I[B)[B

    move-result-object p1

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->buckets:[I

    const/4 v2, 0x0

    move v3, v2

    :goto_3
    const/4 v4, 0x3

    const/4 v5, 0x1

    if-lt v3, v1, :cond_8

    invoke-static {v0}, LvUK9P3/rjO3K1/qHTYW2/tuIBP4;->estimateBlackPoint([I)I

    move-result v6

    if-ge v1, v4, :cond_5

    :goto_4
    if-lt v2, v1, :cond_3

    goto :goto_6

    :cond_3
    aget-byte v0, p1, v2

    and-int/lit16 v0, v0, 0xff

    if-ge v0, v6, :cond_4

    invoke-virtual {p2, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->set(I)V

    :cond_4
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_5
    aget-byte v0, p1, v2

    and-int/lit16 v0, v0, 0xff

    aget-byte v2, p1, v5

    and-int/lit16 v2, v2, 0xff

    move v3, v5

    move v9, v2

    move v2, v0

    move v0, v9

    :goto_5
    add-int/lit8 v4, v1, -0x1

    if-lt v3, v4, :cond_6

    :goto_6
    return-object p2

    :cond_6
    add-int/lit8 v4, v3, 0x1

    aget-byte v7, p1, v4

    and-int/lit16 v7, v7, 0xff

    mul-int/lit8 v8, v0, 0x4

    sub-int/2addr v8, v2

    sub-int/2addr v8, v7

    div-int/lit8 v8, v8, 0x2

    if-ge v8, v6, :cond_7

    invoke-virtual {p2, v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->set(I)V

    :cond_7
    move v2, v0

    move v3, v4

    move v0, v7

    goto :goto_5

    :cond_8
    aget-byte v6, p1, v3

    and-int/lit16 v6, v6, 0xff

    shr-int/lit8 v4, v6, 0x3

    aget v6, v0, v4

    add-int/2addr v6, v5

    aput v6, v0, v4

    add-int/lit8 v3, v3, 0x1

    goto :goto_3
.end method
