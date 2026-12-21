.class public LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;
.super Ljava/lang/Object;


# static fields
.field public static Tj:[I

.field public static final iv:[B


# direct methods
.method static constructor <clinit>()V
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x20

    new-array v0, v0, [B

    const/16 v1, 0x73

    const/4 v2, 0x0

    aput-byte v1, v0, v2

    const/4 v1, 0x1

    const/16 v3, -0x80

    aput-byte v3, v0, v1

    const/4 v1, 0x2

    const/16 v3, 0x16

    aput-byte v3, v0, v1

    const/4 v1, 0x3

    const/16 v4, 0x6f

    aput-byte v4, v0, v1

    const/4 v1, 0x4

    const/16 v5, 0x49

    aput-byte v5, v0, v1

    const/4 v1, 0x5

    const/16 v5, 0x14

    aput-byte v5, v0, v1

    const/16 v1, -0x4e

    const/4 v6, 0x6

    aput-byte v1, v0, v6

    const/4 v1, 0x7

    const/16 v7, -0x47

    aput-byte v7, v0, v1

    const/16 v1, 0x8

    const/16 v7, 0x17

    aput-byte v7, v0, v1

    const/16 v1, 0x9

    const/16 v8, 0x24

    aput-byte v8, v0, v1

    const/16 v1, 0xa

    const/16 v8, 0x42

    aput-byte v8, v0, v1

    const/16 v1, 0xb

    const/16 v8, -0x29

    aput-byte v8, v0, v1

    const/16 v1, 0xc

    const/16 v8, -0x26

    aput-byte v8, v0, v1

    const/16 v1, 0xd

    const/16 v8, -0x76

    aput-byte v8, v0, v1

    const/16 v1, 0xe

    aput-byte v6, v0, v1

    const/16 v6, -0x57

    const/16 v8, 0x10

    aput-byte v6, v0, v8

    const/16 v6, 0x11

    aput-byte v4, v0, v6

    const/16 v4, 0x12

    const/16 v6, 0x30

    aput-byte v6, v0, v4

    const/16 v4, 0x13

    const/16 v6, -0x44

    aput-byte v6, v0, v4

    aput-byte v3, v0, v5

    const/16 v4, 0x15

    const/16 v5, 0x31

    aput-byte v5, v0, v4

    const/16 v4, 0x38

    aput-byte v4, v0, v3

    const/16 v3, -0x56

    aput-byte v3, v0, v7

    const/16 v3, 0x18

    const/16 v4, -0x1d

    aput-byte v4, v0, v3

    const/16 v3, 0x19

    const/16 v4, -0x73

    aput-byte v4, v0, v3

    const/16 v3, 0x1a

    const/16 v4, -0x12

    aput-byte v4, v0, v3

    const/16 v3, 0x1b

    const/16 v4, 0x4d

    aput-byte v4, v0, v3

    const/16 v3, 0x1c

    const/16 v4, -0x50

    aput-byte v4, v0, v3

    const/16 v3, 0x1d

    const/4 v4, -0x5

    aput-byte v4, v0, v3

    const/16 v3, 0x1e

    aput-byte v1, v0, v3

    const/16 v1, 0x1f

    const/16 v3, 0x4e

    aput-byte v3, v0, v1

    sput-object v0, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->iv:[B

    const/16 v0, 0x40

    new-array v1, v0, [I

    sput-object v1, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->Tj:[I

    :goto_1
    if-lt v2, v8, :cond_2

    :goto_2
    if-lt v8, v0, :cond_1

    return-void

    :cond_1
    sget-object v1, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->Tj:[I

    const v2, 0x7a879d8a

    aput v2, v1, v8

    add-int/lit8 v8, v8, 0x1

    goto :goto_2

    :cond_2
    sget-object v1, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->Tj:[I

    const v3, 0x79cc4519

    aput v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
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

.method public static CF([B[B)[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->convert([B)[I

    move-result-object p0

    invoke-static {p1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->convert([B)[I

    move-result-object p1

    invoke-static {p0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->CF([I[I)[I

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->convert([I)[B

    move-result-object p0

    return-object p0
.end method

.method public static CF([I[I)[I
    .locals 27

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    aget v1, p0, v0

    const/4 v2, 0x1

    aget v3, p0, v2

    const/4 v4, 0x2

    aget v5, p0, v4

    const/4 v6, 0x3

    aget v7, p0, v6

    const/4 v8, 0x4

    aget v9, p0, v8

    const/4 v10, 0x5

    aget v11, p0, v10

    const/4 v12, 0x6

    aget v13, p0, v12

    const/4 v14, 0x7

    aget v15, p0, v14

    invoke-static/range {p1 .. p1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->expand([I)[[I

    move-result-object v16

    aget-object v17, v16, v0

    aget-object v16, v16, v2

    move v14, v0

    :goto_1
    const/16 v12, 0x40

    if-lt v14, v12, :cond_1

    aget v0, p0, v0

    xor-int v19, v1, v0

    aget v0, p0, v2

    xor-int v20, v3, v0

    aget v0, p0, v4

    xor-int v21, v5, v0

    aget v0, p0, v6

    xor-int v22, v7, v0

    aget v0, p0, v8

    xor-int v23, v9, v0

    aget v0, p0, v10

    xor-int v24, v11, v0

    const/4 v12, 0x6

    aget v0, p0, v12

    xor-int v25, v13, v0

    const/4 v0, 0x7

    aget v0, p0, v0

    xor-int v26, v15, v0

    filled-new-array/range {v19 .. v26}, [I

    move-result-object v0

    return-object v0

    :cond_1
    const/4 v12, 0x6

    const/16 v0, 0xc

    invoke-static {v1, v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v19

    add-int v19, v19, v9

    sget-object v20, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->Tj:[I

    aget v2, v20, v14

    invoke-static {v2, v14}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v2

    add-int v2, v19, v2

    const/4 v4, 0x7

    invoke-static {v2, v4}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v2

    invoke-static {v1, v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v0

    xor-int/2addr v0, v2

    invoke-static {v1, v3, v5, v14}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->yBYyF2(IIII)I

    move-result v18

    add-int v18, v18, v7

    add-int v18, v18, v0

    aget v0, v16, v14

    add-int v0, v18, v0

    invoke-static {v9, v11, v13, v14}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->jDinS9(IIII)I

    move-result v7

    add-int/2addr v7, v15

    add-int/2addr v7, v2

    aget v2, v17, v14

    add-int/2addr v7, v2

    const/16 v2, 0x9

    invoke-static {v3, v2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v2

    const/16 v3, 0x13

    invoke-static {v11, v3}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v3

    invoke-static {v7}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->P0(I)I

    move-result v7

    add-int/lit8 v14, v14, 0x1

    move v11, v9

    move v15, v13

    const/4 v4, 0x2

    move v13, v3

    move v9, v7

    move v3, v1

    move v7, v5

    move v1, v0

    move v5, v2

    const/4 v0, 0x0

    const/4 v2, 0x1

    goto :goto_1
.end method

.method private static P0(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x9

    invoke-static {p0, v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->rotateLeft(II)I

    invoke-static {p0, v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v0

    const/16 v1, 0x11

    invoke-static {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->rotateLeft(II)I

    invoke-static {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v1

    xor-int/2addr p0, v0

    xor-int/2addr p0, v1

    return p0
.end method

.method private static P1(I)I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0xf

    invoke-static {p0, v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v0

    xor-int/2addr v0, p0

    const/16 v1, 0x17

    invoke-static {p0, v1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result p0

    xor-int/2addr p0, v0

    return p0
.end method

.method private static cWyQi1(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    or-int v0, p1, p2

    and-int/2addr p0, v0

    and-int/2addr p1, p2

    or-int/2addr p0, p1

    return p0
.end method

.method private static cXsib4([BI)[B
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_1
    if-lt v2, v0, :cond_1

    return-object v1

    :cond_1
    aget-byte v3, p0, v2

    and-int/lit16 v3, v3, 0xff

    shl-int/2addr v3, p1

    int-to-byte v3, v3

    add-int/lit8 v4, v2, 0x1

    rem-int v5, v4, v0

    aget-byte v5, p0, v5

    and-int/lit16 v5, v5, 0xff

    rsub-int/lit8 v6, p1, 0x8

    shr-int/2addr v5, v6

    int-to-byte v5, v5

    or-int/2addr v3, v5

    int-to-byte v3, v3

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    move v2, v4

    goto :goto_1
.end method

.method private static convert([I)[B
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    const/4 v1, 0x4

    mul-int/2addr v0, v1

    new-array v0, v0, [B

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    array-length v4, p0

    if-lt v3, v4, :cond_1

    return-object v0

    :cond_1
    aget v4, p0, v3

    invoke-static {v4}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->f30h85(I)[B

    move-result-object v4

    mul-int/lit8 v5, v3, 0x4

    invoke-static {v4, v2, v0, v5, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/lit8 v3, v3, 0x1

    goto :goto_1
.end method

.method private static convert([B)[I
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    const/4 v1, 0x4

    div-int/2addr v0, v1

    new-array v0, v0, [I

    new-array v2, v1, [B

    const/4 v3, 0x0

    move v4, v3

    :goto_1
    array-length v5, p0

    if-lt v4, v5, :cond_1

    return-object v0

    :cond_1
    invoke-static {p0, v4, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    div-int/lit8 v5, v4, 0x4

    invoke-static {v2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->dTDPW7([B)I

    move-result v6

    aput v6, v0, v5

    add-int/lit8 v4, v4, 0x4

    goto :goto_1
.end method

.method private static dTDPW7([B)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->hirg46([B)[B

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->xlmbv4([B)I

    move-result p0

    return p0
.end method

.method private static expand([I)[[I
    .locals 8

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x44

    new-array v1, v0, [I

    const/16 v2, 0x40

    new-array v3, v2, [I

    const/4 v4, 0x0

    move v5, v4

    :goto_1
    array-length v6, p0

    if-lt v5, v6, :cond_3

    const/16 p0, 0x10

    :goto_2
    if-lt p0, v0, :cond_2

    :goto_3
    if-lt v4, v2, :cond_1

    filled-new-array {v1, v3}, [[I

    move-result-object p0

    return-object p0

    :cond_1
    aget p0, v1, v4

    add-int/lit8 v0, v4, 0x4

    aget v0, v1, v0

    xor-int/2addr p0, v0

    aput p0, v3, v4

    add-int/lit8 v4, v4, 0x1

    goto :goto_3

    :cond_2
    add-int/lit8 v5, p0, -0x10

    aget v5, v1, v5

    add-int/lit8 v6, p0, -0x9

    aget v6, v1, v6

    xor-int/2addr v5, v6

    add-int/lit8 v6, p0, -0x3

    aget v6, v1, v6

    const/16 v7, 0xf

    invoke-static {v6, v7}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v6

    xor-int/2addr v5, v6

    invoke-static {v5}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->P1(I)I

    move-result v5

    add-int/lit8 v6, p0, -0xd

    aget v6, v1, v6

    const/4 v7, 0x7

    invoke-static {v6, v7}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->lZigP9(II)I

    move-result v6

    xor-int/2addr v5, v6

    add-int/lit8 v6, p0, -0x6

    aget v6, v1, v6

    xor-int/2addr v5, v6

    aput v5, v1, p0

    add-int/lit8 p0, p0, 0x1

    goto :goto_2

    :cond_3
    aget v6, p0, v5

    aput v6, v1, v5

    add-int/lit8 v5, v5, 0x1

    goto :goto_1
.end method

.method private static f30h85(I)[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->us9bY8(I)[B

    move-result-object p0

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->hirg46([B)[B

    move-result-object p0

    return-object p0
.end method

.method private static fxBgz0([BI)[B
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    new-array v0, v0, [B

    array-length v1, p0

    sub-int/2addr v1, p1

    const/4 v2, 0x0

    invoke-static {p0, p1, v0, v2, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v1, p0

    sub-int/2addr v1, p1

    invoke-static {p0, v2, v0, v1, p1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v0
.end method

.method public static h8hDD0([BI)[B
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    mul-int/lit8 v0, v0, 0x8

    add-int/lit8 v0, v0, 0x1

    rem-int/lit16 v0, v0, 0x200

    rsub-int v0, v0, 0x1c0

    if-gez v0, :cond_1

    array-length v0, p0

    mul-int/lit8 v0, v0, 0x8

    add-int/lit8 v0, v0, 0x1

    rem-int/lit16 v0, v0, 0x200

    rsub-int v0, v0, 0x3c0

    :cond_1
    add-int/lit8 v0, v0, 0x1

    div-int/lit8 v0, v0, 0x8

    new-array v1, v0, [B

    const/16 v2, -0x80

    const/4 v3, 0x0

    aput-byte v2, v1, v3

    array-length v2, p0

    mul-int/lit8 v2, v2, 0x8

    mul-int/lit16 p1, p1, 0x200

    add-int/2addr v2, p1

    int-to-long v4, v2

    array-length p1, p0

    add-int/2addr p1, v0

    add-int/lit8 p1, p1, 0x8

    new-array p1, p1, [B

    array-length v2, p0

    invoke-static {p0, v3, p1, v3, v2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length p0, p0

    invoke-static {v1, v3, p1, p0, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    add-int/2addr p0, v0

    invoke-static {v4, v5}, LvUK9P3/igXxg0/pqvuU0/sm/c20ZT1;->wpqYW0(J)[B

    move-result-object v0

    invoke-static {v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->hirg46([B)[B

    move-result-object v0

    array-length v1, v0

    invoke-static {v0, v3, p1, p0, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object p1
.end method

.method private static hirg46([B)[B
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_1
    if-lt v2, v0, :cond_1

    return-object v1

    :cond_1
    sub-int v3, v0, v2

    add-int/lit8 v3, v3, -0x1

    aget-byte v3, p0, v3

    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method private static jDinS9(IIII)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p3, :cond_1

    const/16 v0, 0xf

    if-gt p3, v0, :cond_1

    invoke-static {p0, p1, p2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->ol62M1(III)I

    move-result p0

    return p0

    :cond_1
    invoke-static {p0, p1, p2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->oyKPI7(III)I

    move-result p0

    return p0
.end method

.method private static lZigP9(II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    rem-int/lit8 p1, p1, 0x20

    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->f30h85(I)[B

    move-result-object p0

    div-int/lit8 v0, p1, 0x8

    rem-int/lit8 p1, p1, 0x8

    if-lez v0, :cond_1

    invoke-static {p0, v0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->fxBgz0([BI)[B

    move-result-object p0

    :cond_1
    if-lez p1, :cond_2

    invoke-static {p0, p1}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->cXsib4([BI)[B

    move-result-object p0

    :cond_2
    invoke-static {p0}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->dTDPW7([B)I

    move-result p0

    return p0
.end method

.method private static ol62M1(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    xor-int/2addr p0, p1

    xor-int/2addr p0, p2

    return p0
.end method

.method private static oyKPI7(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/2addr p1, p0

    not-int p0, p0

    and-int/2addr p0, p2

    or-int/2addr p0, p1

    return p0
.end method

.method public static rotateLeft(II)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    shl-int v0, p0, p1

    rsub-int/lit8 p1, p1, 0x20

    shr-int/2addr p0, p1

    or-int/2addr p0, v0

    return p0
.end method

.method private static rvi198(III)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    xor-int/2addr p0, p1

    xor-int/2addr p0, p2

    return p0
.end method

.method private static yBYyF2(IIII)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p3, :cond_1

    const/16 v0, 0xf

    if-gt p3, v0, :cond_1

    invoke-static {p0, p1, p2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->rvi198(III)I

    move-result p0

    return p0

    :cond_1
    invoke-static {p0, p1, p2}, LvUK9P3/igXxg0/pqvuU0/sm/uDhdC3;->cWyQi1(III)I

    move-result p0

    return p0
.end method
