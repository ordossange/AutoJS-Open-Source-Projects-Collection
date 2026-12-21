.class public final enum LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic ENUM$VALUES:[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

.field private static final FOR_BITS:[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

.field public static final enum H:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

.field public static final enum L:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

.field public static final enum M:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

.field public static final enum Q:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;


# instance fields
.field private final bits:I


# direct methods
.method static constructor <clinit>()V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    const-string v1, "Dnnr"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    const/4 v3, 0x1

    invoke-direct {v0, v1, v2, v3}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;-><init>(Ljava/lang/String;II)V

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->L:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    new-instance v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    const-string v4, "DnnX"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    invoke-direct {v1, v4, v3, v2}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;-><init>(Ljava/lang/String;II)V

    sput-object v1, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->M:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    new-instance v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    const-string v3, "DnnH"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    const/4 v5, 0x3

    invoke-direct {v2, v3, v4, v5}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;-><init>(Ljava/lang/String;II)V

    sput-object v2, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->Q:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    new-instance v3, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    const-string v6, "DnnK"

    invoke-static/range {v6 .. v6}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v6

    invoke-direct {v3, v6, v5, v4}, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;-><init>(Ljava/lang/String;II)V

    sput-object v3, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->H:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    filled-new-array {v0, v1, v2, v3}, [LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    move-result-object v4

    sput-object v4, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->ENUM$VALUES:[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    filled-new-array {v1, v0, v3, v2}, [LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    move-result-object v0

    sput-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->FOR_BITS:[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;II)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    iput p3, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->bits:I

    return-void
.end method

.method public static forBits(I)LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p0, :cond_1

    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->FOR_BITS:[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    array-length v1, v0

    if-ge p0, v1, :cond_1

    aget-object p0, v0, p0

    return-object p0

    :cond_1
    new-instance p0, Ljava/lang/IllegalArgumentException;

    invoke-direct {p0}, Ljava/lang/IllegalArgumentException;-><init>()V

    throw p0
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    return-object p0
.end method

.method public static values()[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->ENUM$VALUES:[LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    array-length v1, v0

    new-array v2, v1, [LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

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
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;->bits:I

    return v0
.end method
