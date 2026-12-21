.class public final LvUK9P3/rjO3K1/qHTYW2/fV5820;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Cloneable;


# instance fields
.field private final bits:[I

.field private final height:I

.field private final rowSize:I

.field private final width:I


# direct methods
.method public constructor <init>(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    return-void
.end method

.method public constructor <init>(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/4 v0, 0x1

    if-lt p1, v0, :cond_1

    if-lt p2, v0, :cond_1

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    iput p2, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    add-int/lit8 p1, p1, 0x1f

    div-int/lit8 p1, p1, 0x20

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p1, p2

    new-array p1, p1, [I

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "njn"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private constructor <init>(III[I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    iput p2, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    iput p3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    iput-object p4, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    return-void
.end method

.method public static parse(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p0, :cond_e

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    new-array v0, v0, [Z

    const/4 v1, -0x1

    const/4 v2, 0x0

    move v6, v1

    move v3, v2

    move v4, v3

    move v5, v4

    move v7, v5

    :goto_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v8

    const-string v9, "njD"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    if-lt v3, v8, :cond_6

    if-le v4, v5, :cond_3

    if-ne v6, v1, :cond_1

    sub-int p0, v4, v5

    move v6, p0

    goto :goto_2

    :cond_1
    sub-int p0, v4, v5

    if-ne p0, v6, :cond_2

    :goto_2
    add-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_2
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_3
    :goto_3
    move v8, v6

    new-instance v10, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v10, v8, v7}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    :goto_4
    if-lt v2, v4, :cond_4

    return-object v10

    :cond_4
    aget-boolean p0, v0, v2

    if-eqz p0, :cond_5

    rem-int p0, v2, v8

    div-int p1, v2, v8

    invoke-virtual {v10, p0, p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->set(II)V

    :cond_5
    add-int/lit8 v2, v2, 0x1

    goto :goto_4

    :cond_6
    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v8

    const/16 v10, 0xa

    if-eq v8, v10, :cond_a

    invoke-virtual {p0, v3}, Ljava/lang/String;->charAt(I)C

    move-result v8

    const/16 v10, 0xd

    if-ne v8, v10, :cond_7

    goto :goto_6

    :cond_7
    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v8

    add-int/2addr v8, v3

    invoke-virtual {p0, v3, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, p1}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_8

    invoke-virtual {p1}, Ljava/lang/String;->length()I

    move-result v8

    add-int/2addr v3, v8

    const/4 v8, 0x1

    aput-boolean v8, v0, v4

    :goto_5
    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_8
    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v8

    add-int/2addr v8, v3

    invoke-virtual {p0, v3, v8}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v8

    invoke-virtual {v8, p2}, Ljava/lang/String;->equals(Ljava/lang/Object;)Z

    move-result v8

    if-eqz v8, :cond_9

    invoke-virtual {p2}, Ljava/lang/String;->length()I

    move-result v8

    add-int/2addr v3, v8

    aput-boolean v2, v0, v4

    goto :goto_5

    :cond_9
    new-instance p1, Ljava/lang/IllegalArgumentException;

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "nj7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    invoke-virtual {p2, p0}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p0

    invoke-direct {p1, p0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_a
    :goto_6
    if-le v4, v5, :cond_d

    if-ne v6, v1, :cond_b

    sub-int v6, v4, v5

    goto :goto_7

    :cond_b
    sub-int v5, v4, v5

    if-ne v5, v6, :cond_c

    :goto_7
    add-int/lit8 v7, v7, 0x1

    move v5, v4

    goto :goto_8

    :cond_c
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0, v9}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_d
    :goto_8
    add-int/lit8 v3, v3, 0x1

    goto/16 :goto_1

    :cond_e
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static parse([[Z)LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    const/4 v1, 0x0

    aget-object v2, p0, v1

    array-length v2, v2

    new-instance v3, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    invoke-direct {v3, v2, v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(II)V

    move v4, v1

    :goto_1
    if-lt v4, v0, :cond_1

    return-object v3

    :cond_1
    aget-object v5, p0, v4

    move v6, v1

    :goto_2
    if-lt v6, v2, :cond_2

    add-int/lit8 v4, v4, 0x1

    goto :goto_1

    :cond_2
    aget-boolean v7, v5, v6

    if-eqz v7, :cond_3

    invoke-virtual {v3, v6, v4}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->set(II)V

    :cond_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_2
.end method

.method private phLxU0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    iget v2, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    add-int/lit8 v2, v2, 0x1

    mul-int/2addr v1, v2

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    iget v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    if-lt v2, v3, :cond_1

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    return-object p1

    :cond_1
    move v3, v1

    :goto_2
    iget v4, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    if-lt v3, v4, :cond_2

    invoke-virtual {v0, p3}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    invoke-virtual {p0, v3, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->get(II)Z

    move-result v4

    if-eqz v4, :cond_3

    move-object v4, p1

    goto :goto_3

    :cond_3
    move-object v4, p2

    :goto_3
    invoke-virtual {v0, v4}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_2
.end method


# virtual methods
.method public clear()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    array-length v0, v0

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    if-lt v2, v0, :cond_1

    return-void

    :cond_1
    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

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
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->clone()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v0

    return-object v0
.end method

.method public clone()LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    iget v2, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    iget v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    invoke-virtual {v4}, [I->clone()Ljava/lang/Object;

    move-result-object v4

    check-cast v4, [I

    invoke-direct {v0, v1, v2, v3, v4}, LvUK9P3/rjO3K1/qHTYW2/fV5820;-><init>(III[I)V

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
    instance-of v0, p1, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    const/4 v1, 0x0

    if-nez v0, :cond_1

    return v1

    :cond_1
    check-cast p1, LvUK9P3/rjO3K1/qHTYW2/fV5820;

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    iget v2, p1, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    if-ne v0, v2, :cond_2

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    iget v2, p1, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    if-ne v0, v2, :cond_2

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    iget v2, p1, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    if-ne v0, v2, :cond_2

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    iget-object p1, p1, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    invoke-static {v0, p1}, Ljava/util/Arrays;->equals([I[I)Z

    move-result p1

    if-eqz p1, :cond_2

    const/4 p1, 0x1

    return p1

    :cond_2
    return v1
.end method

.method public flip(II)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p2, v0

    div-int/lit8 v0, p1, 0x20

    add-int/2addr p2, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    aget v1, v0, p2

    and-int/lit8 p1, p1, 0x1f

    const/4 v2, 0x1

    shl-int p1, v2, p1

    xor-int/2addr p1, v1

    aput p1, v0, p2

    return-void
.end method

.method public get(II)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p2, v0

    div-int/lit8 v0, p1, 0x20

    add-int/2addr p2, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    aget p2, v0, p2

    and-int/lit8 p1, p1, 0x1f

    ushr-int p1, p2, p1

    const/4 p2, 0x1

    and-int/2addr p1, p2

    if-eqz p1, :cond_1

    return p2

    :cond_1
    const/4 p1, 0x0

    return p1
.end method

.method public getBottomRightOnBit()[I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    array-length v0, v0

    add-int/lit8 v0, v0, -0x1

    :goto_1
    if-ltz v0, :cond_2

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    aget v1, v1, v0

    if-eqz v1, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v0, v0, -0x1

    goto :goto_1

    :cond_2
    :goto_2
    if-gez v0, :cond_3

    const/4 v0, 0x0

    return-object v0

    :cond_3
    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    div-int v2, v0, v1

    rem-int v1, v0, v1

    mul-int/lit8 v1, v1, 0x20

    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    aget v0, v3, v0

    const/16 v3, 0x1f

    :goto_3
    ushr-int v4, v0, v3

    if-eqz v4, :cond_4

    add-int/2addr v1, v3

    filled-new-array {v1, v2}, [I

    move-result-object v0

    return-object v0

    :cond_4
    add-int/lit8 v3, v3, -0x1

    goto :goto_3
.end method

.method public getEnclosingRectangle()[I
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    const/4 v2, -0x1

    const/4 v3, 0x0

    move v4, v2

    move v5, v3

    :goto_1
    iget v6, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    if-lt v5, v6, :cond_3

    if-lt v2, v0, :cond_2

    if-ge v4, v1, :cond_1

    goto :goto_2

    :cond_1
    sub-int/2addr v2, v0

    add-int/lit8 v2, v2, 0x1

    sub-int/2addr v4, v1

    add-int/lit8 v4, v4, 0x1

    filled-new-array {v0, v1, v2, v4}, [I

    move-result-object v0

    return-object v0

    :cond_2
    :goto_2
    const/4 v0, 0x0

    return-object v0

    :cond_3
    move v6, v3

    :goto_3
    iget v7, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    if-lt v6, v7, :cond_4

    add-int/lit8 v5, v5, 0x1

    goto :goto_1

    :cond_4
    iget-object v8, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    mul-int/2addr v7, v5

    add-int/2addr v7, v6

    aget v7, v8, v7

    if-eqz v7, :cond_a

    if-ge v5, v1, :cond_5

    move v1, v5

    :cond_5
    if-le v5, v4, :cond_6

    move v4, v5

    :cond_6
    mul-int/lit8 v8, v6, 0x20

    if-ge v8, v0, :cond_8

    move v9, v3

    :goto_4
    rsub-int/lit8 v10, v9, 0x1f

    shl-int v10, v7, v10

    if-eqz v10, :cond_7

    add-int/2addr v9, v8

    if-ge v9, v0, :cond_8

    move v0, v9

    goto :goto_5

    :cond_7
    add-int/lit8 v9, v9, 0x1

    goto :goto_4

    :cond_8
    :goto_5
    add-int/lit8 v9, v8, 0x1f

    if-le v9, v2, :cond_a

    const/16 v9, 0x1f

    :goto_6
    ushr-int v10, v7, v9

    if-eqz v10, :cond_9

    add-int/2addr v8, v9

    if-le v8, v2, :cond_a

    move v2, v8

    goto :goto_7

    :cond_9
    add-int/lit8 v9, v9, -0x1

    goto :goto_6

    :cond_a
    :goto_7
    add-int/lit8 v6, v6, 0x1

    goto :goto_3
.end method

.method public getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    return v0
.end method

.method public getRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_2

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getSize()I

    move-result v0

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    if-ge v0, v1, :cond_1

    goto :goto_1

    :cond_1
    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->clear()V

    goto :goto_2

    :cond_2
    :goto_1
    new-instance p2, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    invoke-direct {p2, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>(I)V

    :goto_2
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p1, v0

    const/4 v0, 0x0

    :goto_3
    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    if-lt v0, v1, :cond_3

    return-object p2

    :cond_3
    mul-int/lit8 v1, v0, 0x20

    iget-object v2, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    add-int v3, p1, v0

    aget v2, v2, v3

    invoke-virtual {p2, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->setBulk(II)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_3
.end method

.method public getRowSize()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    return v0
.end method

.method public getTopLeftOnBit()[I
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    :goto_1
    iget-object v2, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    array-length v3, v2

    if-ge v1, v3, :cond_2

    aget v3, v2, v1

    if-eqz v3, :cond_1

    goto :goto_2

    :cond_1
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    array-length v3, v2

    if-ne v1, v3, :cond_3

    const/4 v0, 0x0

    return-object v0

    :cond_3
    iget v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    div-int v4, v1, v3

    rem-int v3, v1, v3

    mul-int/lit8 v3, v3, 0x20

    aget v1, v2, v1

    :goto_3
    rsub-int/lit8 v2, v0, 0x1f

    shl-int v2, v1, v2

    if-eqz v2, :cond_4

    add-int/2addr v3, v0

    filled-new-array {v3, v4}, [I

    move-result-object v0

    return-object v0

    :cond_4
    add-int/lit8 v0, v0, 0x1

    goto :goto_3
.end method

.method public getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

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
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    mul-int/lit8 v1, v0, 0x1f

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    add-int/2addr v1, v0

    mul-int/lit8 v1, v1, 0x1f

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    invoke-static {v0}, Ljava/util/Arrays;->hashCode([I)I

    move-result v0

    add-int/2addr v1, v0

    return v1
.end method

.method public rotate180()V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    new-instance v2, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v2, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>(I)V

    new-instance v3, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    invoke-direct {v3, v0}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>(I)V

    const/4 v0, 0x0

    :goto_1
    add-int/lit8 v4, v1, 0x1

    div-int/lit8 v4, v4, 0x2

    if-lt v0, v4, :cond_1

    return-void

    :cond_1
    invoke-virtual {p0, v0, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object v2

    add-int/lit8 v4, v1, -0x1

    sub-int/2addr v4, v0

    invoke-virtual {p0, v4, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object v3

    invoke-virtual {v2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->reverse()V

    invoke-virtual {v3}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->reverse()V

    invoke-virtual {p0, v0, v3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->setRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    invoke-virtual {p0, v4, v2}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->setRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)V

    add-int/lit8 v0, v0, 0x1

    goto :goto_1
.end method

.method public set(II)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p2, v0

    div-int/lit8 v0, p1, 0x20

    add-int/2addr p2, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    aget v1, v0, p2

    and-int/lit8 p1, p1, 0x1f

    const/4 v2, 0x1

    shl-int p1, v2, p1

    or-int/2addr p1, v1

    aput p1, v0, p2

    return-void
.end method

.method public setRegion(IIII)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p2, :cond_5

    if-ltz p1, :cond_5

    const/4 v0, 0x1

    if-lt p4, v0, :cond_4

    if-lt p3, v0, :cond_4

    add-int/2addr p3, p1

    add-int/2addr p4, p2

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    if-gt p4, v1, :cond_3

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    if-gt p3, v1, :cond_3

    :goto_1
    if-lt p2, p4, :cond_1

    return-void

    :cond_1
    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr v1, p2

    move v2, p1

    :goto_2
    if-lt v2, p3, :cond_2

    add-int/lit8 p2, p2, 0x1

    goto :goto_1

    :cond_2
    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    div-int/lit8 v4, v2, 0x20

    add-int/2addr v4, v1

    aget v5, v3, v4

    and-int/lit8 v6, v2, 0x1f

    shl-int v6, v0, v6

    or-int/2addr v5, v6

    aput v5, v3, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "nj8"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "nje"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_5
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "njm"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public setRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getBitArray()[I

    move-result-object p2

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p1, v1

    const/4 v2, 0x0

    invoke-static {p2, v2, v0, p1, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "njI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-string v1, "nj0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {p0, v0, v1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->toString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method

.method public toString(Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "njL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p0, p1, p2, v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->phLxU0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public toString(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;
    .locals 1
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2, p3}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->phLxU0(Ljava/lang/String;Ljava/lang/String;Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    return-object p1
.end method

.method public unset(II)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr p2, v0

    div-int/lit8 v0, p1, 0x20

    add-int/2addr p2, v0

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    aget v1, v0, p2

    and-int/lit8 p1, p1, 0x1f

    const/4 v2, 0x1

    shl-int p1, v2, p1

    not-int p1, p1

    and-int/2addr p1, v1

    aput p1, v0, p2

    return-void
.end method

.method public xor(LvUK9P3/rjO3K1/qHTYW2/fV5820;)V
    .locals 10

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getWidth()I

    move-result v1

    if-ne v0, v1, :cond_3

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getHeight()I

    move-result v1

    if-ne v0, v1, :cond_3

    iget v0, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getRowSize()I

    move-result v1

    if-ne v0, v1, :cond_3

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    iget v1, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->width:I

    div-int/lit8 v1, v1, 0x20

    add-int/lit8 v1, v1, 0x1

    invoke-direct {v0, v1}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;-><init>(I)V

    const/4 v1, 0x0

    move v2, v1

    :goto_1
    iget v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->height:I

    if-lt v2, v3, :cond_1

    return-void

    :cond_1
    iget v3, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    mul-int/2addr v3, v2

    invoke-virtual {p1, v2, v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->getRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object v4

    invoke-virtual {v4}, LvUK9P3/rjO3K1/qHTYW2/sZvA89;->getBitArray()[I

    move-result-object v4

    move v5, v1

    :goto_2
    iget v6, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->rowSize:I

    if-lt v5, v6, :cond_2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    iget-object v6, p0, LvUK9P3/rjO3K1/qHTYW2/fV5820;->bits:[I

    add-int v7, v3, v5

    aget v8, v6, v7

    aget v9, v4, v5

    xor-int/2addr v8, v9

    aput v8, v6, v7

    add-int/lit8 v5, v5, 0x1

    goto :goto_2

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "njt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
