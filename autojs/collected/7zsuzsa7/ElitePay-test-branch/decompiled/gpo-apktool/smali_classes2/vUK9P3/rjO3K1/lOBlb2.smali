.class public abstract LvUK9P3/rjO3K1/lOBlb2;
.super Ljava/lang/Object;


# instance fields
.field private final height:I

.field private final width:I


# direct methods
.method protected constructor <init>(II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput p1, p0, LvUK9P3/rjO3K1/lOBlb2;->width:I

    iput p2, p0, LvUK9P3/rjO3K1/lOBlb2;->height:I

    return-void
.end method


# virtual methods
.method public crop(IIII)LvUK9P3/rjO3K1/lOBlb2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance p1, Ljava/lang/UnsupportedOperationException;

    const-string p2, "nBc"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method public final getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/lOBlb2;->height:I

    return v0
.end method

.method public abstract getMatrix()[B
.end method

.method public abstract getRow(I[B)[B
.end method

.method public final getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/lOBlb2;->width:I

    return v0
.end method

.method public invert()LvUK9P3/rjO3K1/lOBlb2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qUc3P4;

    invoke-direct {v0, p0}, LvUK9P3/rjO3K1/qUc3P4;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-object v0
.end method

.method public isCropSupported()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public isRotateSupported()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    return v0
.end method

.method public rotateCounterClockwise()LvUK9P3/rjO3K1/lOBlb2;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "nBO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public rotateCounterClockwise45()LvUK9P3/rjO3K1/lOBlb2;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "nBo"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method

.method public final toString()Ljava/lang/String;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/lOBlb2;->width:I

    new-array v0, v0, [B

    new-instance v1, Ljava/lang/StringBuilder;

    iget v2, p0, LvUK9P3/rjO3K1/lOBlb2;->height:I

    iget v3, p0, LvUK9P3/rjO3K1/lOBlb2;->width:I

    add-int/lit8 v3, v3, 0x1

    mul-int/2addr v2, v3

    invoke-direct {v1, v2}, Ljava/lang/StringBuilder;-><init>(I)V

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    iget v4, p0, LvUK9P3/rjO3K1/lOBlb2;->height:I

    if-lt v3, v4, :cond_1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0

    :cond_1
    invoke-virtual {p0, v3, v0}, LvUK9P3/rjO3K1/lOBlb2;->getRow(I[B)[B

    move-result-object v0

    move v4, v2

    :goto_2
    iget v5, p0, LvUK9P3/rjO3K1/lOBlb2;->width:I

    if-lt v4, v5, :cond_2

    const/16 v4, 0xa

    invoke-virtual {v1, v4}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_2
    aget-byte v5, v0, v4

    and-int/lit16 v5, v5, 0xff

    const/16 v6, 0x40

    if-ge v5, v6, :cond_3

    const/16 v5, 0x23

    goto :goto_3

    :cond_3
    const/16 v6, 0x80

    if-ge v5, v6, :cond_4

    const/16 v5, 0x2b

    goto :goto_3

    :cond_4
    const/16 v6, 0xc0

    if-ge v5, v6, :cond_5

    const/16 v5, 0x2e

    goto :goto_3

    :cond_5
    const/16 v5, 0x20

    :goto_3
    invoke-virtual {v1, v5}, Ljava/lang/StringBuilder;->append(C)Ljava/lang/StringBuilder;

    add-int/lit8 v4, v4, 0x1

    goto :goto_2
.end method
