.class public final enum LvUK9P3/rjO3K1/qHTYW2/hokzR9;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/rjO3K1/qHTYW2/hokzR9;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum ASCII:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum Big5:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum Cp1250:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum Cp1251:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum Cp1252:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum Cp1256:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum Cp437:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field private static final synthetic ENUM$VALUES:[LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum EUC_KR:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum GB18030:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_1:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_10:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_11:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_13:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_14:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_15:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_16:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_2:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_3:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_4:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_5:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_6:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_7:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_8:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum ISO8859_9:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field private static final NAME_TO_ECI:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/String;",
            "LvUK9P3/rjO3K1/qHTYW2/hokzR9;",
            ">;"
        }
    .end annotation
.end field

.field public static final enum SJIS:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum UTF8:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field public static final enum UnicodeBigUnmarked:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

.field private static final VALUE_TO_ECI:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "Ljava/lang/Integer;",
            "LvUK9P3/rjO3K1/qHTYW2/hokzR9;",
            ">;"
        }
    .end annotation
.end field


# instance fields
.field private final otherEncodingNames:[Ljava/lang/String;

.field private final values:[I


# direct methods
.method static constructor <clinit>()V
    .locals 33

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v0, v1

    const/4 v15, 0x2

    new-array v2, v15, [I

    const/4 v14, 0x1

    aput v15, v2, v14

    const/4 v13, 0x0

    new-array v3, v13, [Ljava/lang/String;

    const-string v4, "njx"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4, v13, v2, v3}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    sput-object v1, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->Cp437:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v2, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v1, v2

    const/4 v12, 0x3

    filled-new-array {v14, v12}, [I

    move-result-object v3

    new-array v4, v14, [Ljava/lang/String;

    const-string v5, "nj2"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v4, v13

    const-string v5, "njT"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    invoke-direct {v2, v5, v14, v3, v4}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    sput-object v2, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_1:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v3, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v2, v3

    new-array v4, v14, [Ljava/lang/String;

    const-string v5, "njY"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    aput-object v5, v4, v13

    const-string v5, "njE"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x4

    invoke-direct {v3, v5, v15, v6, v4}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v3, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_2:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v4, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v3, v4

    new-array v5, v14, [Ljava/lang/String;

    const-string v7, "njA"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    aput-object v7, v5, v13

    const-string v7, "nj6"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x5

    invoke-direct {v4, v7, v12, v8, v5}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v4, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_3:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v5, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v4, v5

    new-array v7, v14, [Ljava/lang/String;

    const-string v9, "nj5"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    aput-object v9, v7, v13

    const-string v9, "nj9"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v10, 0x6

    invoke-direct {v5, v9, v6, v10, v7}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v5, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_4:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v6, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v5, v6

    new-array v7, v14, [Ljava/lang/String;

    const-string v9, "njr"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    aput-object v9, v7, v13

    const-string v9, "njX"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/4 v11, 0x7

    invoke-direct {v6, v9, v8, v11, v7}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v6, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_5:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v7, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v6, v7

    new-array v8, v14, [Ljava/lang/String;

    const-string v9, "njH"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    aput-object v9, v8, v13

    const-string v9, "njK"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/16 v12, 0x8

    invoke-direct {v7, v9, v10, v12, v8}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v7, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_6:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v8, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v7, v8

    new-array v9, v14, [Ljava/lang/String;

    const-string v10, "njJ"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    aput-object v10, v9, v13

    const-string v10, "nj4"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/16 v15, 0x9

    invoke-direct {v8, v10, v11, v15, v9}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v8, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_7:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v9, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v8, v9

    new-array v10, v14, [Ljava/lang/String;

    const-string v11, "njw"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    aput-object v11, v10, v13

    const-string v11, "nj1"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/16 v15, 0xa

    invoke-direct {v9, v11, v12, v15, v10}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v9, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_8:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v10, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v9, v10

    new-array v11, v14, [Ljava/lang/String;

    const-string v12, "njR"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    aput-object v12, v11, v13

    const-string v12, "njW"

    invoke-static/range {v12 .. v12}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v12

    const/16 v15, 0xb

    const/16 v13, 0x9

    invoke-direct {v10, v12, v13, v15, v11}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v10, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_9:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v11, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v10, v11

    new-array v12, v14, [Ljava/lang/String;

    const-string v13, "njU"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/16 v18, 0x0

    aput-object v13, v12, v18

    const-string v13, "njf"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/16 v15, 0xc

    const/16 v14, 0xa

    invoke-direct {v11, v13, v14, v15, v12}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v11, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_10:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v12, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object v11, v12

    const/4 v14, 0x1

    new-array v13, v14, [Ljava/lang/String;

    const-string v19, "njG"

    invoke-static/range {v19 .. v19}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    aput-object v19, v13, v18

    const-string v15, "njZ"

    invoke-static/range {v15 .. v15}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v15

    const/16 v14, 0xd

    move-object/from16 v27, v0

    const/16 v0, 0xb

    invoke-direct {v12, v15, v0, v14, v13}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v12, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_11:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    const/4 v15, 0x3

    move-object v12, v0

    const/4 v13, 0x1

    new-array v15, v13, [Ljava/lang/String;

    const-string v20, "njz"

    invoke-static/range {v20 .. v20}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v20

    aput-object v20, v15, v18

    const-string v13, "njh"

    invoke-static/range {v13 .. v13}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v13

    const/16 v14, 0xf

    move-object/from16 v28, v1

    const/16 v1, 0xc

    invoke-direct {v0, v13, v1, v14, v15}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_13:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move/from16 v29, v18

    const/4 v1, 0x1

    move-object v13, v0

    new-array v15, v1, [Ljava/lang/String;

    const-string v18, "njp"

    invoke-static/range {v18 .. v18}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v18

    aput-object v18, v15, v29

    const-string v1, "njy"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v30, v2

    const/16 v2, 0x10

    const/16 v14, 0xd

    invoke-direct {v0, v1, v14, v2, v15}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_14:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    const/4 v1, 0x1

    const/16 v15, 0xf

    move-object v14, v0

    new-array v15, v1, [Ljava/lang/String;

    const-string v19, "njl"

    invoke-static/range {v19 .. v19}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v19

    aput-object v19, v15, v29

    const-string v2, "njq"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v1, 0xe

    move-object/from16 v31, v3

    const/16 v3, 0x11

    invoke-direct {v0, v2, v1, v3, v15}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_15:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    const/4 v1, 0x2

    const/16 v2, 0xf

    move-object v15, v0

    const/4 v1, 0x1

    new-array v3, v1, [Ljava/lang/String;

    const-string v16, "njV"

    invoke-static/range {v16 .. v16}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v16

    aput-object v16, v3, v29

    const-string v1, "njv"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    move-object/from16 v32, v4

    const/16 v4, 0x12

    invoke-direct {v0, v1, v2, v4, v3}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ISO8859_16:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v16, v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "njM"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v29

    const-string v3, "njk"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x14

    const/16 v1, 0x10

    invoke-direct {v0, v3, v1, v4, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->SJIS:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v17, v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "njg"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v29

    const-string v3, "njd"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x15

    const/16 v1, 0x11

    invoke-direct {v0, v3, v1, v4, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->Cp1250:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v18, v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "nja"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v29

    const-string v3, "njS"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x16

    const/16 v1, 0x12

    invoke-direct {v0, v3, v1, v4, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->Cp1251:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v19, v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const-string v3, "nju"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    aput-object v3, v2, v29

    const-string v3, "njc"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/16 v4, 0x13

    const/16 v1, 0x17

    invoke-direct {v0, v3, v4, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->Cp1252:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v20, v0

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/String;

    const-string v2, "njO"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v3, v29

    const-string v2, "njo"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x18

    const/16 v1, 0x14

    invoke-direct {v0, v2, v1, v4, v3}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->Cp1256:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v21, v0

    const/4 v1, 0x2

    new-array v2, v1, [Ljava/lang/String;

    const-string v1, "nji"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v2, v29

    const-string v1, "njC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v3, 0x1

    aput-object v1, v2, v3

    const-string v1, "nj3"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v4, 0x19

    const/16 v3, 0x15

    invoke-direct {v0, v1, v3, v4, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->UnicodeBigUnmarked:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v22, v0

    const/4 v1, 0x1

    new-array v2, v1, [Ljava/lang/String;

    const-string v1, "njQ"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v2, v29

    const-string v1, "njF"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/16 v3, 0x1a

    const/16 v4, 0x16

    invoke-direct {v0, v1, v4, v3, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->UTF8:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v23, v0

    const/16 v1, 0x1b

    const/16 v2, 0xaa

    filled-new-array {v1, v2}, [I

    move-result-object v1

    const/4 v2, 0x1

    new-array v3, v2, [Ljava/lang/String;

    const-string v2, "njP"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v3, v29

    const-string v2, "njB"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x17

    invoke-direct {v0, v2, v4, v1, v3}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ASCII:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v24, v0

    const/16 v1, 0x18

    const/16 v2, 0x1c

    const-string v3, "njj"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    invoke-direct {v0, v3, v1, v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->Big5:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v25, v0

    const/4 v1, 0x3

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "njb"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v29

    const-string v2, "njN"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    aput-object v2, v1, v3

    const-string v2, "njns"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v4, 0x2

    aput-object v2, v1, v4

    const-string v2, "njnn"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v4, 0x19

    const/16 v3, 0x1d

    invoke-direct {v0, v2, v4, v3, v1}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->GB18030:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v26, v0

    const/4 v1, 0x1

    new-array v1, v1, [Ljava/lang/String;

    const-string v2, "njnD"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v1, v29

    const-string v2, "njn7"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/16 v3, 0x1a

    const/16 v4, 0x1e

    invoke-direct {v0, v2, v3, v4, v1}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;II[Ljava/lang/String;)V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->EUC_KR:LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-object/from16 v0, v27

    move-object/from16 v1, v28

    move-object/from16 v2, v30

    move-object/from16 v3, v31

    move-object/from16 v4, v32

    filled-new-array/range {v0 .. v26}, [LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ENUM$VALUES:[LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->VALUE_TO_ECI:Ljava/util/Map;

    new-instance v0, Ljava/util/HashMap;

    invoke-direct {v0}, Ljava/util/HashMap;-><init>()V

    sput-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->NAME_TO_ECI:Ljava/util/Map;

    invoke-static {}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->values()[LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    move-result-object v0

    array-length v1, v0

    move/from16 v13, v29

    :goto_1
    if-lt v13, v1, :cond_1

    return-void

    :cond_1
    aget-object v2, v0, v13

    iget-object v3, v2, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->values:[I

    array-length v4, v3

    move/from16 v5, v29

    :goto_2
    if-lt v5, v4, :cond_3

    sget-object v3, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->NAME_TO_ECI:Ljava/util/Map;

    invoke-virtual {v2}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->name()Ljava/lang/String;

    move-result-object v4

    invoke-interface {v3, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    iget-object v6, v2, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->otherEncodingNames:[Ljava/lang/String;

    array-length v7, v6

    move/from16 v3, v29

    :goto_3
    if-lt v3, v7, :cond_2

    add-int/lit8 v13, v13, 0x1

    goto :goto_1

    :cond_2
    aget-object v4, v6, v3

    sget-object v5, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->NAME_TO_ECI:Ljava/util/Map;

    invoke-interface {v5, v4, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v3, v3, 0x1

    goto :goto_3

    :cond_3
    aget v6, v3, v5

    sget-object v7, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->VALUE_TO_ECI:Ljava/util/Map;

    invoke-static {v6}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v6

    invoke-interface {v7, v6, v2}, Ljava/util/Map;->put(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    add-int/lit8 v5, v5, 0x1

    goto :goto_2
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    filled-new-array {p3}, [I

    move-result-object p3

    const/4 v0, 0x0

    new-array v0, v0, [Ljava/lang/String;

    invoke-direct {p0, p1, p2, p3, v0}, LvUK9P3/rjO3K1/qHTYW2/hokzR9;-><init>(Ljava/lang/String;I[I[Ljava/lang/String;)V

    return-void
.end method

.method private varargs constructor <init>(Ljava/lang/String;II[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    filled-new-array {p3}, [I

    move-result-object p1

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->values:[I

    iput-object p4, p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->otherEncodingNames:[Ljava/lang/String;

    return-void
.end method

.method private varargs constructor <init>(Ljava/lang/String;I[I[Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput-object p3, p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->values:[I

    iput-object p4, p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->otherEncodingNames:[Ljava/lang/String;

    return-void
.end method

.method public static getCharacterSetECIByName(Ljava/lang/String;)LvUK9P3/rjO3K1/qHTYW2/hokzR9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->NAME_TO_ECI:Ljava/util/Map;

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    return-object p0
.end method

.method public static getCharacterSetECIByValue(I)LvUK9P3/rjO3K1/qHTYW2/hokzR9;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/kyUdo5;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p0, :cond_1

    const/16 v0, 0x384

    if-ge p0, v0, :cond_1

    sget-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->VALUE_TO_ECI:Ljava/util/Map;

    invoke-static {p0}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object p0

    invoke-interface {v0, p0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    return-object p0

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/kyUdo5;->getFormatInstance()LvUK9P3/rjO3K1/kyUdo5;

    move-result-object p0

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/rjO3K1/qHTYW2/hokzR9;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    return-object p0
.end method

.method public static values()[LvUK9P3/rjO3K1/qHTYW2/hokzR9;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->ENUM$VALUES:[LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    array-length v1, v0

    new-array v2, v1, [LvUK9P3/rjO3K1/qHTYW2/hokzR9;

    const/4 v3, 0x0

    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v2
.end method


# virtual methods
.method public getValue()I
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/hokzR9;->values:[I

    const/4 v1, 0x0

    aget v0, v0, v1

    return v0
.end method
