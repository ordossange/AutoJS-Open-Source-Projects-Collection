.class public final Lorg/bouncycastle/util/Strings;
.super Ljava/lang/Object;
.source "Strings.java"


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 8
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method public static asCharArray([B)[C
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 263
    :goto_0
    array-length v0, p0

    new-array v1, v0, [C

    const/4 v2, 0x0

    :goto_1
    if-ne v2, v0, :cond_1

    return-object v1

    .line 267
    :cond_1
    aget-byte v3, p0, v2

    and-int/lit16 v3, v3, 0xff

    int-to-char v3, v3

    aput-char v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public static fromByteArray([B)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 252
    :goto_0
    new-instance v0, Ljava/lang/String;

    invoke-static {p0}, Lorg/bouncycastle/util/Strings;->asCharArray([B)[C

    move-result-object p0

    invoke-direct {v0, p0}, Ljava/lang/String;-><init>([C)V

    return-object v0
.end method

.method public static fromUTF8ByteArray([B)Ljava/lang/String;
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    move v1, v0

    move v2, v1

    .line 15
    :goto_1
    array-length v3, p0

    const/16 v4, 0xc0

    const/16 v5, 0xe0

    const/16 v6, 0xf0

    if-lt v1, v3, :cond_6

    .line 38
    new-array v3, v2, [C

    move v1, v0

    .line 43
    :goto_2
    array-length v2, p0

    if-lt v0, v2, :cond_1

    .line 82
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v3}, Ljava/lang/String;-><init>([C)V

    return-object p0

    .line 47
    :cond_1
    aget-byte v2, p0, v0

    and-int/lit16 v7, v2, 0xf0

    if-ne v7, v6, :cond_2

    and-int/lit8 v2, v2, 0x3

    shl-int/lit8 v2, v2, 0x12

    add-int/lit8 v7, v0, 0x1

    .line 49
    aget-byte v7, p0, v7

    and-int/lit8 v7, v7, 0x3f

    shl-int/lit8 v7, v7, 0xc

    or-int/2addr v2, v7

    add-int/lit8 v7, v0, 0x2

    aget-byte v7, p0, v7

    and-int/lit8 v7, v7, 0x3f

    shl-int/lit8 v7, v7, 0x6

    or-int/2addr v2, v7

    add-int/lit8 v7, v0, 0x3

    aget-byte v7, p0, v7

    and-int/lit8 v7, v7, 0x3f

    or-int/2addr v2, v7

    const/high16 v7, 0x10000

    sub-int/2addr v2, v7

    shr-int/lit8 v7, v2, 0xa

    const v8, 0xd800

    or-int/2addr v7, v8

    int-to-char v7, v7

    and-int/lit16 v2, v2, 0x3ff

    const v8, 0xdc00

    or-int/2addr v2, v8

    int-to-char v2, v2

    add-int/lit8 v8, v1, 0x1

    .line 53
    aput-char v7, v3, v1

    add-int/lit8 v0, v0, 0x4

    move v1, v8

    goto :goto_4

    :cond_2
    and-int/lit16 v7, v2, 0xe0

    if-ne v7, v5, :cond_3

    and-int/lit8 v2, v2, 0xf

    shl-int/lit8 v2, v2, 0xc

    add-int/lit8 v7, v0, 0x1

    .line 60
    aget-byte v7, p0, v7

    and-int/lit8 v7, v7, 0x3f

    shl-int/lit8 v7, v7, 0x6

    or-int/2addr v2, v7

    add-int/lit8 v7, v0, 0x2

    aget-byte v7, p0, v7

    and-int/lit8 v7, v7, 0x3f

    or-int/2addr v2, v7

    int-to-char v2, v2

    add-int/lit8 v0, v0, 0x3

    goto :goto_4

    :cond_3
    and-int/lit16 v7, v2, 0xd0

    const/16 v8, 0xd0

    if-ne v7, v8, :cond_4

    and-int/lit8 v2, v2, 0x1f

    shl-int/lit8 v2, v2, 0x6

    add-int/lit8 v7, v0, 0x1

    .line 65
    aget-byte v7, p0, v7

    :goto_3
    and-int/lit8 v7, v7, 0x3f

    or-int/2addr v2, v7

    int-to-char v2, v2

    add-int/lit8 v0, v0, 0x2

    goto :goto_4

    :cond_4
    and-int/lit16 v7, v2, 0xc0

    if-ne v7, v4, :cond_5

    and-int/lit8 v2, v2, 0x1f

    shl-int/lit8 v2, v2, 0x6

    add-int/lit8 v7, v0, 0x1

    .line 70
    aget-byte v7, p0, v7

    goto :goto_3

    :cond_5
    and-int/lit16 v2, v2, 0xff

    int-to-char v2, v2

    add-int/lit8 v0, v0, 0x1

    :goto_4
    add-int/lit8 v7, v1, 0x1

    .line 79
    aput-char v2, v3, v1

    move v1, v7

    goto/16 :goto_2

    :cond_6
    add-int/lit8 v3, v2, 0x1

    .line 18
    aget-byte v7, p0, v1

    and-int/lit16 v8, v7, 0xf0

    if-ne v8, v6, :cond_7

    add-int/lit8 v2, v2, 0x2

    add-int/lit8 v1, v1, 0x4

    goto/16 :goto_1

    :cond_7
    and-int/lit16 v2, v7, 0xe0

    if-ne v2, v5, :cond_8

    add-int/lit8 v1, v1, 0x3

    :goto_5
    move v2, v3

    goto/16 :goto_1

    :cond_8
    and-int/lit16 v2, v7, 0xc0

    if-ne v2, v4, :cond_9

    add-int/lit8 v1, v1, 0x2

    goto :goto_5

    :cond_9
    add-int/lit8 v1, v1, 0x1

    goto :goto_5
.end method

.method public static split(Ljava/lang/String;C)[Ljava/lang/String;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 275
    :goto_0
    new-instance v0, Ljava/util/Vector;

    invoke-direct {v0}, Ljava/util/Vector;-><init>()V

    const/4 v1, 0x1

    :goto_1
    const/4 v2, 0x0

    if-nez v1, :cond_2

    .line 295
    invoke-virtual {v0}, Ljava/util/Vector;->size()I

    move-result v3

    new-array v4, v3, [Ljava/lang/String;

    :goto_2
    if-ne v2, v3, :cond_1

    return-object v4

    .line 299
    :cond_1
    invoke-virtual {v0, v2}, Ljava/util/Vector;->elementAt(I)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, Ljava/lang/String;

    aput-object p0, v4, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_2

    .line 281
    :cond_2
    invoke-virtual {p0, p1}, Ljava/lang/String;->indexOf(I)I

    move-result v3

    if-lez v3, :cond_3

    .line 284
    invoke-virtual {p0, v2, v3}, Ljava/lang/String;->substring(II)Ljava/lang/String;

    move-result-object v2

    .line 285
    invoke-virtual {v0, v2}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    add-int/lit8 v3, v3, 0x1

    .line 286
    invoke-virtual {p0, v3}, Ljava/lang/String;->substring(I)Ljava/lang/String;

    move-result-object p0

    goto :goto_1

    .line 291
    :cond_3
    invoke-virtual {v0, p0}, Ljava/util/Vector;->addElement(Ljava/lang/Object;)V

    move v1, v2

    goto :goto_1
.end method

.method public static toByteArray(Ljava/lang/String;)[B
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 232
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->length()I

    move-result v0

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_1
    if-ne v2, v0, :cond_1

    return-object v1

    .line 236
    :cond_1
    invoke-virtual {p0, v2}, Ljava/lang/String;->charAt(I)C

    move-result v3

    int-to-byte v3, v3

    .line 238
    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public static toByteArray([C)[B
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 220
    :goto_0
    array-length v0, p0

    new-array v1, v0, [B

    const/4 v2, 0x0

    :goto_1
    if-ne v2, v0, :cond_1

    return-object v1

    .line 224
    :cond_1
    aget-char v3, p0, v2

    int-to-byte v3, v3

    aput-byte v3, v1, v2

    add-int/lit8 v2, v2, 0x1

    goto :goto_1
.end method

.method public static toLowerCase(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 198
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    .line 200
    :goto_1
    array-length v3, v0

    if-ne v1, v3, :cond_2

    if-eqz v2, :cond_1

    .line 212
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    :cond_1
    return-object p0

    .line 202
    :cond_2
    aget-char v3, v0, v1

    const/16 v4, 0x41

    if-gt v4, v3, :cond_3

    const/16 v4, 0x5a

    if-lt v4, v3, :cond_3

    add-int/lit8 v3, v3, 0x20

    int-to-char v2, v3

    .line 206
    aput-char v2, v0, v1

    const/4 v2, 0x1

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method

.method public static toUTF8ByteArray([CLjava/io/OutputStream;)V
    .locals 6
    .annotation system Ldalvik/annotation/Throws;
        value = {
            Ljava/io/IOException;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    .line 112
    :goto_1
    array-length v1, p0

    if-lt v0, v1, :cond_1

    return-void

    .line 114
    :cond_1
    aget-char v1, p0, v0

    const/16 v2, 0x80

    if-ge v1, v2, :cond_2

    .line 118
    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write(I)V

    goto :goto_2

    :cond_2
    const/16 v3, 0x800

    if-ge v1, v3, :cond_3

    shr-int/lit8 v3, v1, 0x6

    or-int/lit16 v3, v3, 0xc0

    .line 122
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write(I)V

    and-int/lit8 v1, v1, 0x3f

    or-int/2addr v1, v2

    .line 123
    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write(I)V

    goto :goto_2

    :cond_3
    const v3, 0xd800

    if-lt v1, v3, :cond_6

    const v3, 0xdfff

    if-gt v1, v3, :cond_6

    add-int/lit8 v0, v0, 0x1

    .line 130
    array-length v3, p0

    const-string v4, "invalid UTF-16 codepoint"

    if-ge v0, v3, :cond_5

    .line 135
    aget-char v3, p0, v0

    const v5, 0xdbff

    if-gt v1, v5, :cond_4

    and-int/lit16 v1, v1, 0x3ff

    shl-int/lit8 v1, v1, 0xa

    and-int/lit16 v3, v3, 0x3ff

    or-int/2addr v1, v3

    const/high16 v3, 0x10000

    add-int/2addr v1, v3

    shr-int/lit8 v3, v1, 0x12

    or-int/lit16 v3, v3, 0xf0

    .line 144
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write(I)V

    shr-int/lit8 v3, v1, 0xc

    and-int/lit8 v3, v3, 0x3f

    or-int/2addr v3, v2

    .line 145
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write(I)V

    shr-int/lit8 v3, v1, 0x6

    and-int/lit8 v3, v3, 0x3f

    or-int/2addr v3, v2

    .line 146
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write(I)V

    and-int/lit8 v1, v1, 0x3f

    or-int/2addr v1, v2

    .line 147
    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write(I)V

    goto :goto_2

    .line 141
    :cond_4
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    .line 132
    :cond_5
    new-instance p0, Ljava/lang/IllegalStateException;

    invoke-direct {p0, v4}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0

    :cond_6
    shr-int/lit8 v3, v1, 0xc

    or-int/lit16 v3, v3, 0xe0

    .line 151
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write(I)V

    shr-int/lit8 v3, v1, 0x6

    and-int/lit8 v3, v3, 0x3f

    or-int/2addr v3, v2

    .line 152
    invoke-virtual {p1, v3}, Ljava/io/OutputStream;->write(I)V

    and-int/lit8 v1, v1, 0x3f

    or-int/2addr v1, v2

    .line 153
    invoke-virtual {p1, v1}, Ljava/io/OutputStream;->write(I)V

    :goto_2
    add-int/lit8 v0, v0, 0x1

    goto/16 :goto_1
.end method

.method public static toUTF8ByteArray(Ljava/lang/String;)[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 87
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object p0

    invoke-static {p0}, Lorg/bouncycastle/util/Strings;->toUTF8ByteArray([C)[B

    move-result-object p0

    return-object p0
.end method

.method public static toUTF8ByteArray([C)[B
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 92
    :goto_0
    new-instance v0, Ljava/io/ByteArrayOutputStream;

    invoke-direct {v0}, Ljava/io/ByteArrayOutputStream;-><init>()V

    .line 96
    :try_start_0
    invoke-static {p0, v0}, Lorg/bouncycastle/util/Strings;->toUTF8ByteArray([CLjava/io/OutputStream;)V
    :try_end_0
    .catch Ljava/io/IOException; {:try_start_0 .. :try_end_0} :catch_0

    .line 103
    invoke-virtual {v0}, Ljava/io/ByteArrayOutputStream;->toByteArray()[B

    move-result-object p0

    return-object p0

    .line 100
    :catch_0
    new-instance p0, Ljava/lang/IllegalStateException;

    const-string v0, "cannot encode string to byte array!"

    invoke-direct {p0, v0}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p0
.end method

.method public static toUpperCase(Ljava/lang/String;)Ljava/lang/String;
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 169
    :goto_0
    invoke-virtual {p0}, Ljava/lang/String;->toCharArray()[C

    move-result-object v0

    const/4 v1, 0x0

    move v2, v1

    .line 171
    :goto_1
    array-length v3, v0

    if-ne v1, v3, :cond_2

    if-eqz v2, :cond_1

    .line 183
    new-instance p0, Ljava/lang/String;

    invoke-direct {p0, v0}, Ljava/lang/String;-><init>([C)V

    :cond_1
    return-object p0

    .line 173
    :cond_2
    aget-char v3, v0, v1

    const/16 v4, 0x61

    if-gt v4, v3, :cond_3

    const/16 v4, 0x7a

    if-lt v4, v3, :cond_3

    add-int/lit8 v3, v3, -0x20

    int-to-char v2, v3

    .line 177
    aput-char v2, v0, v1

    const/4 v2, 0x1

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1
.end method
