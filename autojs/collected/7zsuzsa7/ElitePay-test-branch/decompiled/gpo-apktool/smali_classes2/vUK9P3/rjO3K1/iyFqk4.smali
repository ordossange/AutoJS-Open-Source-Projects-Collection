.class public final enum LvUK9P3/rjO3K1/iyFqk4;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/rjO3K1/iyFqk4;",
        ">;"
    }
.end annotation


# static fields
.field public static final enum AZTEC_LAYERS:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum CHARACTER_SET:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum DATA_MATRIX_SHAPE:LvUK9P3/rjO3K1/iyFqk4;

.field private static final synthetic ENUM$VALUES:[LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum ERROR_CORRECTION:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum MARGIN:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum MAX_SIZE:LvUK9P3/rjO3K1/iyFqk4;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum MIN_SIZE:LvUK9P3/rjO3K1/iyFqk4;
    .annotation runtime Ljava/lang/Deprecated;
    .end annotation
.end field

.field public static final enum PDF417_COMPACT:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum PDF417_COMPACTION:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum PDF417_DIMENSIONS:LvUK9P3/rjO3K1/iyFqk4;

.field public static final enum QR_VERSION:LvUK9P3/rjO3K1/iyFqk4;


# direct methods
.method static constructor <clinit>()V
    .locals 13

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/iyFqk4;

    const-string v1, "nBl"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/rjO3K1/iyFqk4;->ERROR_CORRECTION:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v1, LvUK9P3/rjO3K1/iyFqk4;

    const-string v2, "nBq"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v1, LvUK9P3/rjO3K1/iyFqk4;->CHARACTER_SET:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v2, LvUK9P3/rjO3K1/iyFqk4;

    const-string v3, "nBV"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v2, LvUK9P3/rjO3K1/iyFqk4;->DATA_MATRIX_SHAPE:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v3, LvUK9P3/rjO3K1/iyFqk4;

    const-string v4, "nBv"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v3, LvUK9P3/rjO3K1/iyFqk4;->MIN_SIZE:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v4, LvUK9P3/rjO3K1/iyFqk4;

    const-string v5, "nBM"

    invoke-static/range {v5 .. v5}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v5

    const/4 v6, 0x4

    invoke-direct {v4, v5, v6}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v4, LvUK9P3/rjO3K1/iyFqk4;->MAX_SIZE:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v5, LvUK9P3/rjO3K1/iyFqk4;

    const-string v6, "nBk"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    const/4 v7, 0x5

    invoke-direct {v5, v6, v7}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v5, LvUK9P3/rjO3K1/iyFqk4;->MARGIN:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v6, LvUK9P3/rjO3K1/iyFqk4;

    const-string v7, "nBg"

    invoke-static/range {v7 .. v7}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v7

    const/4 v8, 0x6

    invoke-direct {v6, v7, v8}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v6, LvUK9P3/rjO3K1/iyFqk4;->PDF417_COMPACT:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v7, LvUK9P3/rjO3K1/iyFqk4;

    const-string v8, "nBd"

    invoke-static/range {v8 .. v8}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v8

    const/4 v9, 0x7

    invoke-direct {v7, v8, v9}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v7, LvUK9P3/rjO3K1/iyFqk4;->PDF417_COMPACTION:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v8, LvUK9P3/rjO3K1/iyFqk4;

    const-string v9, "nBa"

    invoke-static/range {v9 .. v9}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v9

    const/16 v10, 0x8

    invoke-direct {v8, v9, v10}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v8, LvUK9P3/rjO3K1/iyFqk4;->PDF417_DIMENSIONS:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v9, LvUK9P3/rjO3K1/iyFqk4;

    const-string v10, "nBS"

    invoke-static/range {v10 .. v10}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v10

    const/16 v11, 0x9

    invoke-direct {v9, v10, v11}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v9, LvUK9P3/rjO3K1/iyFqk4;->AZTEC_LAYERS:LvUK9P3/rjO3K1/iyFqk4;

    new-instance v10, LvUK9P3/rjO3K1/iyFqk4;

    const-string v11, "nBu"

    invoke-static/range {v11 .. v11}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v11

    const/16 v12, 0xa

    invoke-direct {v10, v11, v12}, LvUK9P3/rjO3K1/iyFqk4;-><init>(Ljava/lang/String;I)V

    sput-object v10, LvUK9P3/rjO3K1/iyFqk4;->QR_VERSION:LvUK9P3/rjO3K1/iyFqk4;

    filled-new-array/range {v0 .. v10}, [LvUK9P3/rjO3K1/iyFqk4;

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/iyFqk4;->ENUM$VALUES:[LvUK9P3/rjO3K1/iyFqk4;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/rjO3K1/iyFqk4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/rjO3K1/iyFqk4;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/iyFqk4;

    return-object p0
.end method

.method public static values()[LvUK9P3/rjO3K1/iyFqk4;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/iyFqk4;->ENUM$VALUES:[LvUK9P3/rjO3K1/iyFqk4;

    array-length v1, v0

    new-array v2, v1, [LvUK9P3/rjO3K1/iyFqk4;

    const/4 v3, 0x0

    invoke-static {v0, v3, v2, v3, v1}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-object v2
.end method
