.class public LvUK9P3/wkSqP9/q1Dr30/szzMu1;
.super Ljava/lang/Object;


# static fields
.field static ByteTable:[B


# direct methods
.method static constructor <clinit>()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x100

    new-array v1, v0, [B

    sput-object v1, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    const/4 v1, 0x0

    :goto_1
    if-lt v1, v0, :cond_4

    const/16 v0, 0x41

    :goto_2
    const/16 v1, 0x5a

    if-le v0, v1, :cond_3

    const/16 v0, 0x61

    :goto_3
    const/16 v1, 0x7a

    if-le v0, v1, :cond_2

    const/16 v0, 0x30

    :goto_4
    const/16 v1, 0x39

    if-le v0, v1, :cond_1

    sget-object v0, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    const/16 v1, 0x2b

    const/16 v2, 0x3e

    aput-byte v2, v0, v1

    const/16 v1, 0x2f

    const/16 v2, 0x3f

    aput-byte v2, v0, v1

    const/16 v1, 0x3d

    const/16 v2, 0x40

    aput-byte v2, v0, v1

    return-void

    :cond_1
    sget-object v1, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    add-int/lit8 v2, v0, 0x4

    int-to-byte v2, v2

    aput-byte v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_4

    :cond_2
    sget-object v1, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    add-int/lit8 v2, v0, -0x47

    int-to-byte v2, v2

    aput-byte v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_3

    :cond_3
    sget-object v1, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    add-int/lit8 v2, v0, -0x41

    int-to-byte v2, v2

    aput-byte v2, v1, v0

    add-int/lit8 v0, v0, 0x1

    goto :goto_2

    :cond_4
    sget-object v2, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    const/4 v3, -0x1

    aput-byte v3, v2, v1

    add-int/lit8 v1, v1, 0x1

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

.method private static decode(B)[B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p0

    shl-int/lit8 p0, p0, 0x2

    int-to-byte p0, p0

    const/4 v0, 0x1

    new-array v0, v0, [B

    const/4 v1, 0x0

    aput-byte p0, v0, v1

    return-object v0
.end method

.method private static decode(BB)[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p0

    shl-int/lit8 p0, p0, 0x2

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p1

    and-int/lit8 p1, p1, 0x30

    shr-int/lit8 p1, p1, 0x4

    or-int/2addr p0, p1

    int-to-byte p0, p0

    const/4 p1, 0x1

    new-array p1, p1, [B

    const/4 v0, 0x0

    aput-byte p0, p1, v0

    return-object p1
.end method

.method private static decode(BBB)[B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p0

    const/4 v0, 0x2

    shl-int/2addr p0, v0

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result v1

    and-int/lit8 v1, v1, 0x30

    shr-int/lit8 v1, v1, 0x4

    or-int/2addr p0, v1

    int-to-byte p0, p0

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p1

    and-int/lit8 p1, p1, 0xf

    shl-int/lit8 p1, p1, 0x4

    invoke-static {p2}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p2

    and-int/lit8 p2, p2, 0x3c

    shr-int/2addr p2, v0

    or-int/2addr p1, p2

    int-to-byte p1, p1

    new-array p2, v0, [B

    const/4 v0, 0x0

    aput-byte p0, p2, v0

    const/4 p0, 0x1

    aput-byte p1, p2, p0

    return-object p2
.end method

.method private static decode(BBBB)[B
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p0

    const/4 v0, 0x2

    shl-int/2addr p0, v0

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result v1

    and-int/lit8 v1, v1, 0x30

    shr-int/lit8 v1, v1, 0x4

    or-int/2addr p0, v1

    int-to-byte p0, p0

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p1

    and-int/lit8 p1, p1, 0xf

    shl-int/lit8 p1, p1, 0x4

    invoke-static {p2}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result v1

    and-int/lit8 v1, v1, 0x3c

    shr-int/2addr v1, v0

    or-int/2addr p1, v1

    int-to-byte p1, p1

    invoke-static {p2}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p2

    const/4 v1, 0x3

    and-int/2addr p2, v1

    shl-int/lit8 p2, p2, 0x6

    invoke-static {p3}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->getByte(B)I

    move-result p3

    or-int/2addr p2, p3

    int-to-byte p2, p2

    new-array p3, v1, [B

    const/4 v1, 0x0

    aput-byte p0, p3, v1

    const/4 p0, 0x1

    aput-byte p1, p3, p0

    aput-byte p2, p3, v0

    return-object p3
.end method

.method public static decode(Ljava/lang/String;)[B
    .locals 11

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    new-array v1, v0, [B

    const/4 v2, 0x4

    new-array v3, v2, [B

    new-array v4, v0, [B

    if-eqz p0, :cond_b

    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    if-nez v5, :cond_1

    goto/16 :goto_4

    :cond_1
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v5

    move v6, v0

    move v7, v6

    move v8, v7

    :goto_1
    if-lt v6, v5, :cond_2

    return-object v1

    :cond_2
    invoke-virtual {p0, v6}, Ljava/lang/String;->charAt(I)C

    move-result v9

    const/16 v10, 0xd

    if-eq v9, v10, :cond_a

    const/16 v10, 0xa

    if-ne v9, v10, :cond_3

    goto :goto_3

    :cond_3
    const/16 v10, 0x3d

    if-eq v9, v10, :cond_4

    int-to-byte v9, v9

    aput-byte v9, v3, v7

    add-int/lit8 v7, v7, 0x1

    :cond_4
    add-int/lit8 v8, v8, 0x1

    if-eq v8, v2, :cond_5

    add-int/lit8 v9, v5, -0x1

    if-ne v6, v9, :cond_a

    :cond_5
    const/4 v8, 0x1

    if-eq v7, v8, :cond_9

    const/4 v9, 0x2

    if-eq v7, v9, :cond_8

    const/4 v10, 0x3

    if-eq v7, v10, :cond_7

    if-eq v7, v2, :cond_6

    goto :goto_2

    :cond_6
    aget-byte v4, v3, v0

    aget-byte v7, v3, v8

    aget-byte v8, v3, v9

    aget-byte v9, v3, v10

    invoke-static {v4, v7, v8, v9}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->decode(BBBB)[B

    move-result-object v4

    goto :goto_2

    :cond_7
    aget-byte v4, v3, v0

    aget-byte v7, v3, v8

    aget-byte v8, v3, v9

    invoke-static {v4, v7, v8}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->decode(BBB)[B

    move-result-object v4

    goto :goto_2

    :cond_8
    aget-byte v4, v3, v0

    aget-byte v7, v3, v8

    invoke-static {v4, v7}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->decode(BB)[B

    move-result-object v4

    goto :goto_2

    :cond_9
    aget-byte v4, v3, v0

    invoke-static {v4}, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->decode(B)[B

    move-result-object v4

    :goto_2
    array-length v7, v1

    new-array v8, v7, [B

    array-length v9, v1

    invoke-static {v1, v0, v8, v0, v9}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v1, v4

    add-int/2addr v1, v7

    new-array v1, v1, [B

    invoke-static {v8, v0, v1, v0, v7}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    array-length v8, v4

    invoke-static {v4, v0, v1, v7, v8}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    move v7, v0

    move v8, v7

    :cond_a
    :goto_3
    add-int/lit8 v6, v6, 0x1

    goto :goto_1

    :cond_b
    :goto_4
    return-object v1
.end method

.method private static getByte(B)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/wkSqP9/q1Dr30/szzMu1;->ByteTable:[B

    aget-byte p0, v0, p0

    return p0
.end method
