.class public final LvUK9P3/rjO3K1/qUc3P4;
.super LvUK9P3/rjO3K1/lOBlb2;


# instance fields
.field private final delegate:LvUK9P3/rjO3K1/lOBlb2;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/lOBlb2;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/lOBlb2;->getWidth()I

    move-result v0

    invoke-virtual {p1}, LvUK9P3/rjO3K1/lOBlb2;->getHeight()I

    move-result v1

    invoke-direct {p0, v0, v1}, LvUK9P3/rjO3K1/lOBlb2;-><init>(II)V

    iput-object p1, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    return-void
.end method


# virtual methods
.method public crop(IIII)LvUK9P3/rjO3K1/lOBlb2;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qUc3P4;

    iget-object v1, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v1, p1, p2, p3, p4}, LvUK9P3/rjO3K1/lOBlb2;->crop(IIII)LvUK9P3/rjO3K1/lOBlb2;

    move-result-object p1

    invoke-direct {v0, p1}, LvUK9P3/rjO3K1/qUc3P4;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-object v0
.end method

.method public getMatrix()[B
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->getMatrix()[B

    move-result-object v0

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qUc3P4;->getWidth()I

    move-result v1

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qUc3P4;->getHeight()I

    move-result v2

    mul-int/2addr v1, v2

    new-array v2, v1, [B

    const/4 v3, 0x0

    :goto_1
    if-lt v3, v1, :cond_1

    return-object v2

    :cond_1
    aget-byte v4, v0, v3

    and-int/lit16 v4, v4, 0xff

    rsub-int v4, v4, 0xff

    int-to-byte v4, v4

    aput-byte v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    goto :goto_1
.end method

.method public getRow(I[B)[B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/lOBlb2;->getRow(I[B)[B

    move-result-object p1

    invoke-virtual {p0}, LvUK9P3/rjO3K1/qUc3P4;->getWidth()I

    move-result p2

    const/4 v0, 0x0

    :goto_1
    if-lt v0, p2, :cond_1

    return-object p1

    :cond_1
    aget-byte v1, p1, v0

    and-int/lit16 v1, v1, 0xff

    rsub-int v1, v1, 0xff

    int-to-byte v1, v1

    aput-byte v1, p1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_1
.end method

.method public invert()LvUK9P3/rjO3K1/lOBlb2;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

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
    iget-object v0, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->isCropSupported()Z

    move-result v0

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
    iget-object v0, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->isRotateSupported()Z

    move-result v0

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
    new-instance v0, LvUK9P3/rjO3K1/qUc3P4;

    iget-object v1, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/lOBlb2;->rotateCounterClockwise()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/rjO3K1/qUc3P4;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-object v0
.end method

.method public rotateCounterClockwise45()LvUK9P3/rjO3K1/lOBlb2;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qUc3P4;

    iget-object v1, p0, LvUK9P3/rjO3K1/qUc3P4;->delegate:LvUK9P3/rjO3K1/lOBlb2;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/lOBlb2;->rotateCounterClockwise45()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v1

    invoke-direct {v0, v1}, LvUK9P3/rjO3K1/qUc3P4;-><init>(LvUK9P3/rjO3K1/lOBlb2;)V

    return-object v0
.end method
