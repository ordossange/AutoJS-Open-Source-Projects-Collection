.class public final LvUK9P3/rjO3K1/qHTYW2/sZvA89;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field private bits:[I

.field private size:I


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    const/4 v0, 0x1

    new-array v0, v0, [I

    iput-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    return-void
.end method

.method public constructor <init>(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    invoke-static {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->makeArray(I)[I

    move-result-object p1

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    return-void
.end method

.method constructor <init>([II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    iput p2, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    return-void
.end method

.method private ensureCapacity(I)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v0, v0

    mul-int/lit8 v0, v0, 0x20

    if-le p1, v0, :cond_1

    invoke-static {p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->makeArray(I)[I

    move-result-object p1

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v1, v0

    const/4 v2, 0x0

    invoke-static {v0, v2, p1, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    :cond_1
    return-void
.end method

.method private static makeArray(I)[I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    add-int/lit8 p0, p0, 0x1f

    div-int/lit8 p0, p0, 0x20

    new-array p0, p0, [I

    return-object p0
.end method


# virtual methods
.method public appendBit(Z)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    const/4 v1, 0x1

    add-int/2addr v0, v1

    invoke-direct {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->ensureCapacity(I)V

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    div-int/lit8 v2, v0, 0x20

    aget v3, p1, v2

    and-int/lit8 v0, v0, 0x1f

    shl-int v0, v1, v0

    or-int/2addr v0, v3

    aput v0, p1, v2

    :cond_1
    iget p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    add-int/2addr p1, v1

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    return-void
.end method

.method public appendBitArray(LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    add-int/2addr v1, v0

    invoke-direct {p0, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->ensureCapacity(I)V

    const/4 v1, 0x0

    :goto_1
    if-lt v1, v0, :cond_1

    return-void

    :cond_1
    invoke-virtual {p1, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->get(I)Z

    move-result v2

    invoke-virtual {p0, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBit(Z)V

    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method public appendBits(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p2, :cond_3

    const/16 v0, 0x20

    if-gt p2, v0, :cond_3

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    add-int/2addr v0, p2

    invoke-direct {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->ensureCapacity(I)V

    :goto_1
    if-gtz p2, :cond_1

    return-void

    :cond_1
    add-int/lit8 v0, p2, -0x1

    shr-int v0, p1, v0

    const/4 v1, 0x1

    and-int/2addr v0, v1

    if-ne v0, v1, :cond_2

    goto :goto_2

    :cond_2
    const/4 v1, 0x0

    :goto_2
    invoke-virtual {p0, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->appendBit(Z)V

    add-int/lit8 p2, p2, -0x1

    goto :goto_1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "njn8"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public clear()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-lt v2, v0, :cond_1

    return-void

    :cond_1
    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aput v1, v3, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public bridge synthetic clone()Ljava/lang/Object;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/lang/CloneNotSupportedException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->clone()LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object v0

    return-object v0
.end method

.method public clone()LvUK9P3/rjO3K1/qHTYW2/sZvA89;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    invoke-virtual {v1}, [I->clone()Ljava/lang/Object;

    move-result-object v1

    check-cast v1, [I

    iget v2, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>([II)V

    return-object v0
.end method

.method public equals(Ljava/lang/Object;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    instance-of v0, p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    check-cast p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    iget v2, p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    iget-object p1, p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v1
.end method

.method public flip(I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    div-int/lit8 v1, p1, 0x20

    aget v2, v0, v1

    and-int/lit8 p1, p1, 0x1f

    const/4 v3, 0x1

    shl-int p1, v3, p1

    xor-int/2addr p1, v2

    aput p1, v0, v1

    return-void
.end method

.method public get(I)Z
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    div-int/lit8 v1, p1, 0x20

    aget v0, v0, v1

    and-int/lit8 p1, p1, 0x1f

    const/4 v1, 0x1

    shl-int p1, v1, p1

    and-int/2addr p1, v0

    if-eqz p1, :cond_1

    return v1

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public getBitArray()[I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    return-object v0
.end method

.method public getNextSet(I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-lt p1, v0, :cond_1

    return v0

    :cond_1
    div-int/lit8 v0, p1, 0x20

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aget v1, v1, v0

    and-int/lit8 p1, p1, 0x1f

    const/4 v2, 0x1

    shl-int p1, v2, p1

    sub-int/2addr p1, v2

    not-int p1, p1

    and-int/2addr p1, v1

    :goto_1
    if-eqz p1, :cond_3

    mul-int/lit8 v0, v0, 0x20

    invoke-static {p1}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    move-result p1

    add-int/2addr v0, p1

    iget p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-le v0, p1, :cond_2

    move v0, p1

    :cond_2
    return v0

    :cond_3
    add-int/lit8 v0, v0, 0x1

    iget-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v1, p1

    if-ne v0, v1, :cond_4

    iget p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    return p1

    :cond_4
    aget p1, p1, v0

    goto :goto_1
.end method

.method public getNextUnset(I)I
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-lt p1, v0, :cond_1

    return v0

    :cond_1
    div-int/lit8 v0, p1, 0x20

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aget v1, v1, v0

    not-int v1, v1

    and-int/lit8 p1, p1, 0x1f

    const/4 v2, 0x1

    shl-int p1, v2, p1

    sub-int/2addr p1, v2

    not-int p1, p1

    and-int/2addr p1, v1

    :goto_1
    if-eqz p1, :cond_3

    mul-int/lit8 v0, v0, 0x20

    invoke-static {p1}, Ljava/lang/Integer;->numberOfTrailingZeros(I)I

    move-result p1

    add-int/2addr v0, p1

    iget p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-le v0, p1, :cond_2

    move v0, p1

    :cond_2
    return v0

    :cond_3
    add-int/lit8 v0, v0, 0x1

    iget-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v1, p1

    if-ne v0, v1, :cond_4

    iget p1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    return p1

    :cond_4
    aget p1, p1, v0

    not-int p1, p1

    goto :goto_1
.end method

.method public getSize()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    return v0
.end method

.method public getSizeInBytes()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    add-int/lit8 v0, v0, 0x7

    div-int/lit8 v0, v0, 0x8

    return v0
.end method

.method public hashCode()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    mul-int/lit8 v0, v0, 0x1f

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    invoke-static {v1}, Ljava/util/Arrays;->hashCode([I)I

    move-result v1

    add-int/2addr v0, v1

    return v0
.end method

.method public isRange(IIZ)Z
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lt p2, p1, :cond_7

    if-ltz p1, :cond_7

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-gt p2, v0, :cond_7

    const/4 v0, 0x1

    if-ne p2, p1, :cond_1

    return v0

    :cond_1
    add-int/lit8 p2, p2, -0x1

    div-int/lit8 v1, p1, 0x20

    div-int/lit8 v2, p2, 0x20

    move v3, v1

    :goto_1
    if-le v3, v2, :cond_2

    return v0

    :cond_2
    const/4 v4, 0x0

    const/16 v5, 0x1f

    if-le v3, v1, :cond_3

    move v6, v4

    goto :goto_2

    :cond_3
    and-int/lit8 v6, p1, 0x1f

    :goto_2
    if-ge v3, v2, :cond_4

    goto :goto_3

    :cond_4
    and-int/2addr v5, p2

    :goto_3
    const/4 v7, 0x2

    shl-int v5, v7, v5

    shl-int v6, v0, v6

    sub-int/2addr v5, v6

    iget-object v6, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aget v6, v6, v3

    and-int/2addr v6, v5

    if-eqz p3, :cond_5

    goto :goto_4

    :cond_5
    move v5, v4

    :goto_4
    if-eq v6, v5, :cond_6

    return v4

    :cond_6
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_7
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public reverse()V
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v0, v0

    new-array v0, v0, [I

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    div-int/lit8 v1, v1, 0x20

    add-int/lit8 v3, v1, 0x1

    const/4 v4, 0x0

    move v5, v4

    :goto_1
    if-lt v5, v3, :cond_3

    iget v5, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    mul-int/lit8 v6, v3, 0x20

    if-eq v5, v6, :cond_2

    sub-int/2addr v6, v5

    aget v4, v0, v4

    ushr-int/2addr v4, v6

    :goto_2
    if-lt v2, v3, :cond_1

    aput v4, v0, v1

    goto :goto_3

    :cond_1
    aget v5, v0, v2

    rsub-int/lit8 v7, v6, 0x20

    shl-int v7, v5, v7

    or-int/2addr v4, v7

    add-int/lit8 v7, v2, -0x1

    aput v4, v0, v7

    ushr-int v4, v5, v6

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_2
    :goto_3
    iput-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    return-void

    :cond_3
    iget-object v6, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aget v6, v6, v5

    int-to-long v6, v6

    shr-long v8, v6, v2

    const-wide/32 v10, 0x55555555

    and-long/2addr v8, v10

    and-long/2addr v6, v10

    shl-long/2addr v6, v2

    or-long/2addr v6, v8

    const/4 v8, 0x2

    shr-long v9, v6, v8

    const-wide/32 v11, 0x33333333

    and-long/2addr v9, v11

    and-long/2addr v6, v11

    shl-long/2addr v6, v8

    or-long/2addr v6, v9

    const/4 v8, 0x4

    shr-long v9, v6, v8

    const-wide/32 v11, 0xf0f0f0f

    and-long/2addr v9, v11

    and-long/2addr v6, v11

    shl-long/2addr v6, v8

    or-long/2addr v6, v9

    const/16 v8, 0x8

    shr-long v9, v6, v8

    const-wide/32 v11, 0xff00ff

    and-long/2addr v9, v11

    and-long/2addr v6, v11

    shl-long/2addr v6, v8

    or-long/2addr v6, v9

    const/16 v8, 0x10

    shr-long v9, v6, v8

    const-wide/32 v11, 0xffff

    and-long/2addr v9, v11

    and-long/2addr v6, v11

    shl-long/2addr v6, v8

    or-long/2addr v6, v9

    sub-int v8, v1, v5

    long-to-int v6, v6

    aput v6, v0, v8

    add-int/lit8 v5, v5, 0x1

    goto :goto_1
.end method

.method public set(I)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    div-int/lit8 v1, p1, 0x20

    aget v2, v0, v1

    and-int/lit8 p1, p1, 0x1f

    const/4 v3, 0x1

    shl-int p1, v3, p1

    or-int/2addr p1, v2

    aput p1, v0, v1

    return-void
.end method

.method public setBulk(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    div-int/lit8 p1, p1, 0x20

    aput p2, v0, p1

    return-void
.end method

.method public setRange(II)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-lt p2, p1, :cond_5

    if-ltz p1, :cond_5

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-gt p2, v0, :cond_5

    if-ne p2, p1, :cond_1

    return-void

    :cond_1
    add-int/lit8 p2, p2, -0x1

    div-int/lit8 v0, p1, 0x20

    div-int/lit8 v1, p2, 0x20

    move v2, v0

    :goto_1
    if-le v2, v1, :cond_2

    return-void

    :cond_2
    const/16 v3, 0x1f

    if-le v2, v0, :cond_3

    const/4 v4, 0x0

    goto :goto_2

    :cond_3
    and-int/lit8 v4, p1, 0x1f

    :goto_2
    if-ge v2, v1, :cond_4

    goto :goto_3

    :cond_4
    and-int/2addr v3, p2

    :goto_3
    const/4 v5, 0x2

    shl-int v3, v5, v3

    const/4 v5, 0x1

    shl-int v4, v5, v4

    sub-int/2addr v3, v4

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aget v5, v4, v2

    or-int/2addr v3, v5

    aput v3, v4, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    invoke-direct {p1}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p1
.end method

.method public toBytes(I[BII)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    if-lt v1, p4, :cond_1

    return-void

    :cond_1
    move v2, v0

    move v3, v2

    :goto_2
    const/16 v4, 0x8

    if-lt v2, v4, :cond_2

    add-int v2, p3, v1

    int-to-byte v3, v3

    aput-byte v3, p2, v2

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p0, p1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->get(I)Z

    move-result v4

    if-eqz v4, :cond_3

    rsub-int/lit8 v4, v2, 0x7

    const/4 v5, 0x1

    shl-int v4, v5, v4

    or-int/2addr v3, v4

    :cond_3
    add-int/lit8 p1, p1, 0x1

    add-int/lit8 v2, v2, 0x1

    goto :goto_2
.end method

.method public toString()Ljava/lang/String;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    :goto_1
    iget v2, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-lt v1, v2, :cond_1

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    and-int/lit8 v2, v1, 0x7

    if-nez v2, :cond_2

    const/16 v2, 0x20

    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    :cond_2
    invoke-virtual {p0, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->get(I)Z

    move-result v2

    if-eqz v2, :cond_3

    const/16 v2, 0x58

    goto :goto_2

    :cond_3
    const/16 v2, 0x2e

    :goto_2
    invoke-virtual {v0, v2}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method public xor(LvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    iget v1, p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->size:I

    if-ne v0, v1, :cond_2

    const/4 v0, 0x0

    :goto_1
    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    array-length v2, v1

    if-lt v0, v2, :cond_1

    return-void

    :cond_1
    aget v2, v1, v0

    iget-object v3, p1, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->bits:[I

    aget v3, v3, v0

    xor-int/2addr v2, v3

    aput v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "njne"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
