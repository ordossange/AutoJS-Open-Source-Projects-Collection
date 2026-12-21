.class public LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;
.super Ljava/lang/Object;


# static fields
.field private static final BLOCK_LENGTH:I = 0x40

.field private static final BUFFER_LENGTH:I = 0x40

.field private static final BYTE_LENGTH:I = 0x20


# instance fields
.field private V:[B

.field private cntBlock:I

.field private xBuf:[B

.field private xBufOff:I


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

    const/16 v0, 0x40

    new-array v0, v0, [B

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    sget-object v0, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->iv:[B

    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->cntBlock:I

    return-void
.end method

.method public constructor <init>(LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    const/16 v0, 0x40

    new-array v0, v0, [B

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    sget-object v0, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->iv:[B

    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->cntBlock:I

    iget-object v1, p1, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    array-length v3, v1

    invoke-static {v1, v0, v2, v0, v3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v1, p1, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    iput v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    iget-object p1, p1, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    array-length v2, p1

    invoke-static {p1, v0, v1, v0, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void
.end method

.method private doFinal()[B
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x40

    new-array v1, v0, [B

    iget v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    new-array v3, v2, [B

    iget-object v4, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    const/4 v5, 0x0

    invoke-static {v4, v5, v3, v5, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->cntBlock:I

    invoke-static {v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->h8hDD0([BI)[B

    move-result-object v2

    move v3, v5

    :goto_1
    array-length v4, v2

    if-lt v3, v4, :cond_1

    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    return-object v0

    :cond_1
    invoke-static {v2, v3, v1, v5, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-direct {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->kTkq49([B)V

    add-int/lit8 v3, v3, 0x40

    goto :goto_1
.end method

.method private jOyU63()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x40

    new-array v1, v0, [B

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    const/4 v3, 0x0

    invoke-static {v2, v3, v1, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    invoke-direct {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->kTkq49([B)V

    iput v3, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    return-void
.end method

.method private kTkq49([B)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    invoke-static {v0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->CF([B[B)[B

    move-result-object p1

    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    array-length v1, v0

    const/4 v2, 0x0

    invoke-static {p1, v2, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->cntBlock:I

    add-int/lit8 p1, p1, 0x1

    iput p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->cntBlock:I

    return-void
.end method

.method public static main([Ljava/lang/String;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 p0, 0x20

    new-array p0, p0, [B

    const-string v0, "Dnan"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/String;->getBytes()[B

    move-result-object v0

    new-instance v1, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;

    invoke-direct {v1}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;-><init>()V

    array-length v2, v0

    const/4 v3, 0x0

    invoke-virtual {v1, v0, v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    invoke-virtual {v1, p0, v3}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal([BI)I

    new-instance v0, Ljava/lang/String;

    invoke-static {p0}, Lorg/bouncycastle/util/encoders/Hex;->encode([B)[B

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([B)V

    sget-object p0, Ljava/lang/System;->out:Ljava/io/PrintStream;

    invoke-virtual {p0, v0}, Ljava/io/PrintStream;->println(Ljava/lang/String;)V

    return-void
.end method


# virtual methods
.method public doFinal([BI)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->doFinal()[B

    move-result-object p2

    const/4 v0, 0x0

    array-length v1, p2

    invoke-static {p2, v0, p1, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    const/16 p1, 0x20

    return p1
.end method

.method public getDigestSize()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x20

    return v0
.end method

.method public reset()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    iput v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->cntBlock:I

    sget-object v0, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->iv:[B

    invoke-virtual {v0}, [B->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [B

    iput-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->V:[B

    return-void
.end method

.method public update(B)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    new-array v1, v0, [B

    const/4 v2, 0x0

    aput-byte p1, v1, v2

    invoke-virtual {p0, v1, v2, v0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->update([BII)V

    return-void
.end method

.method public update([BII)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    rsub-int/lit8 v1, v0, 0x40

    if-ge v1, p3, :cond_2

    iget-object v2, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    invoke-static {p1, p2, v2, v0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    sub-int/2addr p3, v1

    add-int/2addr p2, v1

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->jOyU63()V

    :goto_1
    const/16 v0, 0x40

    if-gt p3, v0, :cond_1

    goto :goto_2

    :cond_1
    iget-object v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    const/4 v2, 0x0

    invoke-static {p1, p2, v1, v2, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/lit8 p3, p3, -0x40

    add-int/lit8 p2, p2, 0x40

    invoke-direct {p0}, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->jOyU63()V

    goto :goto_1

    :cond_2
    :goto_2
    iget-object v0, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBuf:[B

    iget v1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    invoke-static {p1, p2, v0, v1, p3}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    iget p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    add-int/2addr p1, p3

    iput p1, p0, LvUK9P3/igXxg0/pqvuU0/sm/yvXD22;->xBufOff:I

    return-void
.end method
