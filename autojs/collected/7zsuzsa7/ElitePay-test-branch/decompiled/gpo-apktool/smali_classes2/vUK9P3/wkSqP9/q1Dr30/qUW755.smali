.class public LvUK9P3/wkSqP9/q1Dr30/qUW755;
.super Ljava/lang/Object;


# static fields
.field public static final BaseTable:[C


# direct methods
.method static constructor <clinit>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/16 v0, 0x40

    new-array v0, v0, [C

    fill-array-data v0, :array_0

    sput-object v0, LvUK9P3/wkSqP9/q1Dr30/qUW755;->BaseTable:[C

    return-void

    nop

    :array_0
    .array-data 2
        0x41s
        0x42s
        0x43s
        0x44s
        0x45s
        0x46s
        0x47s
        0x48s
        0x49s
        0x4as
        0x4bs
        0x4cs
        0x4ds
        0x4es
        0x4fs
        0x50s
        0x51s
        0x52s
        0x53s
        0x54s
        0x55s
        0x56s
        0x57s
        0x58s
        0x59s
        0x5as
        0x61s
        0x62s
        0x63s
        0x64s
        0x65s
        0x66s
        0x67s
        0x68s
        0x69s
        0x6as
        0x6bs
        0x6cs
        0x6ds
        0x6es
        0x6fs
        0x70s
        0x71s
        0x72s
        0x73s
        0x74s
        0x75s
        0x76s
        0x77s
        0x78s
        0x79s
        0x7as
        0x30s
        0x31s
        0x32s
        0x33s
        0x34s
        0x35s
        0x36s
        0x37s
        0x38s
        0x39s
        0x2bs
        0x2fs
    .end array-data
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

.method public static encode([B)Ljava/lang/String;
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p0

    const-string v1, "ngn"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-nez v0, :cond_1

    return-object v1

    :cond_1
    const/4 v2, 0x0

    :goto_1
    add-int/lit8 v3, v0, -0x3

    if-lt v2, v3, :cond_5

    sub-int/2addr v0, v2

    const/4 v3, 0x1

    if-eq v0, v3, :cond_4

    const/4 v4, 0x2

    if-eq v0, v4, :cond_3

    const/4 v3, 0x3

    if-eq v0, v3, :cond_2

    goto :goto_2

    :cond_2
    aget-byte v0, p0, v2

    add-int/lit8 v3, v2, 0x1

    aget-byte v3, p0, v3

    add-int/2addr v2, v4

    aget-byte p0, p0, v2

    invoke-static {v0, v3, p0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->encode(BBB)[B

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, p0}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_3
    aget-byte v0, p0, v2

    add-int/2addr v2, v3

    aget-byte p0, p0, v2

    invoke-static {v0, p0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->encode(BB)[B

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, p0}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    goto :goto_2

    :cond_4
    aget-byte p0, p0, v2

    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->encode(B)[B

    move-result-object p0

    new-instance v0, Ljava/lang/StringBuilder;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, p0}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p0

    invoke-virtual {p0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    :goto_2
    return-object v1

    :cond_5
    aget-byte v3, p0, v2

    add-int/lit8 v4, v2, 0x1

    aget-byte v4, p0, v4

    add-int/lit8 v5, v2, 0x2

    aget-byte v5, p0, v5

    invoke-static {v3, v4, v5}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->encode(BBB)[B

    move-result-object v3

    new-instance v4, Ljava/lang/StringBuilder;

    invoke-static {v1}, Ljava/lang/String;->valueOf(Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v4, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    new-instance v1, Ljava/lang/String;

    invoke-direct {v1, v3}, Ljava/lang/String;-><init>([B)V

    invoke-virtual {v4, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v1

    add-int/lit8 v2, v2, 0x3

    goto/16 :goto_1
.end method

.method private static encode(B)[B
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/lit16 v0, p0, 0xfc

    const/4 v1, 0x2

    shr-int/2addr v0, v1

    invoke-static {v0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result v0

    const/4 v2, 0x3

    and-int/2addr p0, v2

    const/4 v3, 0x4

    shl-int/2addr p0, v3

    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result p0

    new-array v3, v3, [B

    const/4 v4, 0x0

    aput-byte v0, v3, v4

    const/4 v0, 0x1

    aput-byte p0, v3, v0

    const/16 p0, 0x3d

    aput-byte p0, v3, v1

    aput-byte p0, v3, v2

    return-object v3
.end method

.method private static encode(BB)[B
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/lit16 v0, p0, 0xfc

    const/4 v1, 0x2

    shr-int/2addr v0, v1

    invoke-static {v0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result v0

    const/4 v2, 0x3

    and-int/2addr p0, v2

    const/4 v3, 0x4

    shl-int/2addr p0, v3

    and-int/lit16 v4, p1, 0xf0

    shr-int/2addr v4, v3

    or-int/2addr p0, v4

    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result p0

    and-int/lit8 p1, p1, 0xf

    shl-int/2addr p1, v1

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result p1

    new-array v3, v3, [B

    const/4 v4, 0x0

    aput-byte v0, v3, v4

    const/4 v0, 0x1

    aput-byte p0, v3, v0

    aput-byte p1, v3, v1

    const/16 p0, 0x3d

    aput-byte p0, v3, v2

    return-object v3
.end method

.method private static encode(BBB)[B
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    and-int/lit16 v0, p0, 0xfc

    const/4 v1, 0x2

    shr-int/2addr v0, v1

    invoke-static {v0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result v0

    const/4 v2, 0x3

    and-int/2addr p0, v2

    const/4 v3, 0x4

    shl-int/2addr p0, v3

    and-int/lit16 v4, p1, 0xf0

    shr-int/2addr v4, v3

    or-int/2addr p0, v4

    invoke-static {p0}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result p0

    and-int/lit8 p1, p1, 0xf

    shl-int/2addr p1, v1

    and-int/lit16 v4, p2, 0xc0

    shr-int/lit8 v4, v4, 0x6

    or-int/2addr p1, v4

    invoke-static {p1}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result p1

    and-int/lit8 p2, p2, 0x3f

    invoke-static {p2}, LvUK9P3/wkSqP9/q1Dr30/qUW755;->getByte(I)B

    move-result p2

    new-array v3, v3, [B

    const/4 v4, 0x0

    aput-byte v0, v3, v4

    const/4 v0, 0x1

    aput-byte p0, v3, v0

    aput-byte p1, v3, v1

    aput-byte p2, v3, v2

    return-object v3
.end method

.method private static getByte(I)B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/wkSqP9/q1Dr30/qUW755;->BaseTable:[C

    aget-char p0, v0, p0

    int-to-byte p0, p0

    return p0
.end method
