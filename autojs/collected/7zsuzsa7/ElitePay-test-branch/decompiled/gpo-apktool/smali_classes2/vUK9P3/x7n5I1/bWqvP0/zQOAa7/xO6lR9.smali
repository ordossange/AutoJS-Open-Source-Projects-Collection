.class public LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9$aH2jI0;,
        LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9$pWqYp5;
    }
.end annotation


# static fields
.field public static final DAY:I = 0x5265c00

.field public static final DGB:D = 1.073741824E9

.field public static final DKB:D = 1024.0

.field public static final DMB:D = 1048576.0

.field public static final GB:I = 0x40000000

.field public static final HOUR:I = 0x36ee80

.field public static final KB:I = 0x400

.field public static final MB:I = 0x100000

.field public static final MIN:I = 0xea60

.field public static final REGEX_BLANK_LINE:Ljava/lang/String;

.field public static final REGEX_DATE:Ljava/lang/String;

.field public static final REGEX_DOUBLE_BYTE_CHAR:Ljava/lang/String;

.field public static final REGEX_EMAIL:Ljava/lang/String;

.field public static final REGEX_ID_CARD15:Ljava/lang/String;

.field public static final REGEX_ID_CARD18:Ljava/lang/String;

.field public static final REGEX_INTEGER:Ljava/lang/String;

.field public static final REGEX_IP:Ljava/lang/String;

.field public static final REGEX_MOBILE_EXACT:Ljava/lang/String;

.field public static final REGEX_MOBILE_SIMPLE:Ljava/lang/String;

.field public static final REGEX_NEGATIVE_FLOAT:Ljava/lang/String;

.field public static final REGEX_NEGATIVE_INTEGER:Ljava/lang/String;

.field public static final REGEX_NOT_NEGATIVE_INTEGER:Ljava/lang/String;

.field public static final REGEX_NOT_POSITIVE_INTEGER:Ljava/lang/String;

.field public static final REGEX_POSITIVE_FLOAT:Ljava/lang/String;

.field public static final REGEX_POSITIVE_INTEGER:Ljava/lang/String;

.field public static final REGEX_TEL:Ljava/lang/String;

.field public static final REGEX_TENCENT_NUM:Ljava/lang/String;

.field public static final REGEX_URL:Ljava/lang/String;

.field public static final REGEX_USERNAME:Ljava/lang/String;

.field public static final REGEX_ZH:Ljava/lang/String;

.field public static final REGEX_ZIP_CODE:Ljava/lang/String;

.field public static final SEC:I = 0x3e8


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "nPB"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_BLANK_LINE:Ljava/lang/String;

    const-string v0, "nPj"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_DATE:Ljava/lang/String;

    const-string v0, "nPb"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_DOUBLE_BYTE_CHAR:Ljava/lang/String;

    const-string v0, "nPN"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_EMAIL:Ljava/lang/String;

    const-string v0, "nPns"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_ID_CARD15:Ljava/lang/String;

    const-string v0, "nPnn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_ID_CARD18:Ljava/lang/String;

    const-string v0, "nPnD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_INTEGER:Ljava/lang/String;

    const-string v0, "nPn7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_IP:Ljava/lang/String;

    const-string v0, "nPn8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_MOBILE_EXACT:Ljava/lang/String;

    const-string v0, "nPne"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_MOBILE_SIMPLE:Ljava/lang/String;

    const-string v0, "nPnm"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_NEGATIVE_FLOAT:Ljava/lang/String;

    const-string v0, "nPnI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_NEGATIVE_INTEGER:Ljava/lang/String;

    const-string v0, "nPn0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_NOT_NEGATIVE_INTEGER:Ljava/lang/String;

    const-string v0, "nPnL"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_NOT_POSITIVE_INTEGER:Ljava/lang/String;

    const-string v0, "nPnt"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_POSITIVE_FLOAT:Ljava/lang/String;

    const-string v0, "nPnx"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_POSITIVE_INTEGER:Ljava/lang/String;

    const-string v0, "nPn2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_TEL:Ljava/lang/String;

    const-string v0, "nPnT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_TENCENT_NUM:Ljava/lang/String;

    const-string v0, "nPnY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_URL:Ljava/lang/String;

    const-string v0, "nPnE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_USERNAME:Ljava/lang/String;

    const-string v0, "nPnA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_ZH:Ljava/lang/String;

    const-string v0, "nPn6"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/xO6lR9;->REGEX_ZIP_CODE:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    new-instance v0, Ljava/lang/UnsupportedOperationException;

    const-string v1, "nPn5"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/UnsupportedOperationException;-><init>(Ljava/lang/String;)V

    throw v0
.end method
