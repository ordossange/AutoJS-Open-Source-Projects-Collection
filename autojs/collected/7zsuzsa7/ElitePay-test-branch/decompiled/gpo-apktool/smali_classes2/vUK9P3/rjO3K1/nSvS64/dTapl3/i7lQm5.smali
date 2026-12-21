.class public final enum LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum ALPHANUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum ECI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field private static final synthetic ENUM$VALUES:[LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum FNC1_FIRST_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum FNC1_SECOND_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum HANZI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum KANJI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum NUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum STRUCTURED_APPEND:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field public static final enum TERMINATOR:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;


# instance fields
.field private final bits:I

.field private final characterCountBitsForVersions:[I


# direct methods
.method static constructor <clinit>()V
    .locals 16

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const/4 v1, 0x3

    new-array v2, v1, [I

    const-string v3, "Dnnn"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x0

    invoke-direct {v0, v3, v4, v2, v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->TERMINATOR:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const/16 v3, 0xe

    const/16 v4, 0xa

    const/16 v5, 0xc

    filled-new-array {v4, v5, v3}, [I

    move-result-object v3

    const-string v6, "DnnD"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x1

    invoke-direct {v2, v6, v7, v3, v7}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->NUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v3, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const/16 v6, 0x9

    const/16 v7, 0xb

    const/16 v8, 0xd

    filled-new-array {v6, v7, v8}, [I

    move-result-object v7

    const-string v9, "Dnn7"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x2

    invoke-direct {v3, v9, v10, v7, v10}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v3, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ALPHANUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v7, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const-string v9, "Dnn8"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    new-array v10, v1, [I

    invoke-direct {v7, v9, v1, v10, v1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v7, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->STRUCTURED_APPEND:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v9, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const/16 v10, 0x10

    const/16 v11, 0x8

    filled-new-array {v11, v10, v10}, [I

    move-result-object v10

    const-string v12, "Dnne"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/4 v13, 0x4

    invoke-direct {v9, v12, v13, v10, v13}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v9, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v10, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-array v12, v1, [I

    const-string v13, "Dnnm"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/4 v14, 0x5

    const/4 v15, 0x7

    invoke-direct {v10, v13, v14, v12, v15}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v10, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ECI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v12, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const/4 v13, 0x6

    filled-new-array {v11, v4, v5}, [I

    move-result-object v8

    const-string v4, "DnnI"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v12, v4, v13, v8, v11}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v12, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->KANJI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v8, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const-string v4, "Dnn0"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-array v13, v1, [I

    invoke-direct {v8, v4, v15, v13, v14}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v8, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->FNC1_FIRST_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v13, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const-string v4, "DnnL"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    new-array v1, v1, [I

    invoke-direct {v13, v4, v11, v1, v6}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v13, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->FNC1_SECOND_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    new-instance v14, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const-string v1, "Dnnt"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v4, 0xa

    filled-new-array {v11, v4, v5}, [I

    move-result-object v4

    const/16 v5, 0xd

    invoke-direct {v14, v1, v6, v4, v5}, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;-><init>(Ljava/lang/String;I[II)V

    sput-object v14, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->HANZI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    move-object v1, v2

    move-object v2, v3

    move-object v3, v7

    move-object v4, v9

    move-object v5, v10

    move-object v6, v12

    move-object v7, v8

    move-object v8, v13

    move-object v9, v14

    filled-new-array/range {v0 .. v9}, [LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ENUM$VALUES:[LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I[II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->characterCountBitsForVersions:[I

    iput p4, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->bits:I

    return-void
.end method

.method public static forBits(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p0, :cond_a

    const/4 v0, 0x1

    if-eq p0, v0, :cond_9

    const/4 v0, 0x2

    if-eq p0, v0, :cond_8

    const/4 v0, 0x3

    if-eq p0, v0, :cond_7

    const/4 v0, 0x4

    if-eq p0, v0, :cond_6

    const/4 v0, 0x5

    if-eq p0, v0, :cond_5

    const/4 v0, 0x7

    if-eq p0, v0, :cond_4

    const/16 v0, 0x8

    if-eq p0, v0, :cond_3

    const/16 v0, 0x9

    if-eq p0, v0, :cond_2

    const/16 v0, 0xd

    if-ne p0, v0, :cond_1

    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->HANZI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0

    :cond_2
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->FNC1_SECOND_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_3
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->KANJI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_4
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ECI:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_5
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->FNC1_FIRST_POSITION:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_6
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->BYTE:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_7
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->STRUCTURED_APPEND:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_8
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ALPHANUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_9
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->NUMERIC:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0

    :cond_a
    sget-object p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->TERMINATOR:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object p0
.end method

.method public static values()[LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->ENUM$VALUES:[LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    array-length v1, v0

    new-array v2, v1, [LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    const/4 v3, 0x0

    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v2
.end method


# virtual methods
.method public getBits()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->bits:I

    return v0
.end method

.method public getCharacterCountBits(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;->getVersionNumber()I

    move-result p1

    const/16 v0, 0x9

    if-gt p1, v0, :cond_1

    const/4 p1, 0x0

    goto :goto_1

    :cond_1
    const/16 v0, 0x1a

    if-gt p1, v0, :cond_2

    const/4 p1, 0x1

    goto :goto_1

    :cond_2
    const/4 p1, 0x2

    :goto_1
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;->characterCountBitsForVersions:[I

    aget p1, v0, p1

    return p1
.end method
