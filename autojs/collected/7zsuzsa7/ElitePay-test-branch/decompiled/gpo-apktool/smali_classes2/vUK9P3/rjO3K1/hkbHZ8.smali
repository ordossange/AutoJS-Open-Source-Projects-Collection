.class public final enum LvUK9P3/rjO3K1/hkbHZ8;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/rjO3K1/hkbHZ8;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum ALLOWED_EAN_EXTENSIONS:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum ALLOWED_LENGTHS:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum ASSUME_CODE_39_CHECK_DIGIT:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum ASSUME_GS1:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum CHARACTER_SET:LvUK9P3/rjO3K1/hkbHZ8;

.field private static final synthetic ENUM$VALUES:[LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum NEED_RESULT_POINT_CALLBACK:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum OTHER:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum POSSIBLE_FORMATS:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum PURE_BARCODE:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum RETURN_CODABAR_START_END:LvUK9P3/rjO3K1/hkbHZ8;

.field public static final enum TRY_HARDER:LvUK9P3/rjO3K1/hkbHZ8;


# instance fields
.field private final valueType:Ljava/lang/Class;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation
.end field


# direct methods
.method static constructor <clinit>()V
    .locals 14

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v1, 0x0

    const-class v2, Ljava/lang/Object;

    const-string v3, "nBi"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3, v1, v2}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v0, LvUK9P3/rjO3K1/hkbHZ8;->OTHER:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v1, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v2, 0x1

    const-class v3, Ljava/lang/Void;

    const-string v4, "nBC"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4, v2, v3}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v1, LvUK9P3/rjO3K1/hkbHZ8;->PURE_BARCODE:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v2, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v3, 0x2

    const-class v4, Ljava/util/List;

    const-string v5, "nB3"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v2, v5, v3, v4}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v2, LvUK9P3/rjO3K1/hkbHZ8;->POSSIBLE_FORMATS:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v3, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v4, 0x3

    const-class v5, Ljava/lang/Void;

    const-string v6, "nBQ"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v3, v6, v4, v5}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v3, LvUK9P3/rjO3K1/hkbHZ8;->TRY_HARDER:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v4, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v5, 0x4

    const-class v6, Ljava/lang/String;

    const-string v7, "nBF"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    invoke-direct {v4, v7, v5, v6}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v4, LvUK9P3/rjO3K1/hkbHZ8;->CHARACTER_SET:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v5, LvUK9P3/rjO3K1/hkbHZ8;

    const-string v6, "nBP"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x5

    const-class v8, [I

    invoke-direct {v5, v6, v7, v8}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v5, LvUK9P3/rjO3K1/hkbHZ8;->ALLOWED_LENGTHS:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v6, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v7, 0x6

    const-class v9, Ljava/lang/Void;

    const-string v10, "nBB"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    invoke-direct {v6, v10, v7, v9}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v6, LvUK9P3/rjO3K1/hkbHZ8;->ASSUME_CODE_39_CHECK_DIGIT:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v7, LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v9, 0x7

    const-class v10, Ljava/lang/Void;

    const-string v11, "nBj"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    invoke-direct {v7, v11, v9, v10}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v7, LvUK9P3/rjO3K1/hkbHZ8;->ASSUME_GS1:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v9, LvUK9P3/rjO3K1/hkbHZ8;

    const/16 v10, 0x8

    const-class v11, Ljava/lang/Void;

    const-string v12, "nBb"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    invoke-direct {v9, v12, v10, v11}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v9, LvUK9P3/rjO3K1/hkbHZ8;->RETURN_CODABAR_START_END:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v10, LvUK9P3/rjO3K1/hkbHZ8;

    const/16 v11, 0x9

    const-class v12, LvUK9P3/rjO3K1/oEnWf2;

    const-string v13, "nBN"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    invoke-direct {v10, v13, v11, v12}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v10, LvUK9P3/rjO3K1/hkbHZ8;->NEED_RESULT_POINT_CALLBACK:LvUK9P3/rjO3K1/hkbHZ8;

    new-instance v11, LvUK9P3/rjO3K1/hkbHZ8;

    const-string v12, "nBns"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/16 v13, 0xa

    invoke-direct {v11, v12, v13, v8}, LvUK9P3/rjO3K1/hkbHZ8;-><init>(Ljava/lang/String;ILjava/lang/Class;)V

    sput-object v11, LvUK9P3/rjO3K1/hkbHZ8;->ALLOWED_EAN_EXTENSIONS:LvUK9P3/rjO3K1/hkbHZ8;

    move-object v8, v9

    move-object v9, v10

    move-object v10, v11

    filled-new-array/range {v0 .. v10}, [LvUK9P3/rjO3K1/hkbHZ8;

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/hkbHZ8;->ENUM$VALUES:[LvUK9P3/rjO3K1/hkbHZ8;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;ILjava/lang/Class;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/lang/Class<",
            "*>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LvUK9P3/rjO3K1/hkbHZ8;->valueType:Ljava/lang/Class;

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/rjO3K1/hkbHZ8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/rjO3K1/hkbHZ8;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/hkbHZ8;

    return-object p0
.end method

.method public static values()[LvUK9P3/rjO3K1/hkbHZ8;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/hkbHZ8;->ENUM$VALUES:[LvUK9P3/rjO3K1/hkbHZ8;

    array-length v1, v0

    new-array v2, v1, [LvUK9P3/rjO3K1/hkbHZ8;

    const/4 v3, 0x0

    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v2
.end method


# virtual methods
.method public getValueType()Ljava/lang/Class;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()",
            "Ljava/lang/Class<",
            "*>;"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hkbHZ8;->valueType:Ljava/lang/Class;

    return-object v0
.end method
