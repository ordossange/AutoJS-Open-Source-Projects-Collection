.class public LvUK9P3/cjAQs4/vzVwT6/qHTYW2/skQVf7;
.super Ljava/lang/Object;


# static fields
.field public static final CODED_BITMAP:Ljava/lang/String;

.field public static final CODED_CONTENT:Ljava/lang/String;

.field public static final DECODE:I = 0x1

.field public static final DECODE_FAILED:I = 0x2

.field public static final DECODE_SUCCEEDED:I = 0x3

.field public static final FLASH_CLOSE:I = 0x9

.field public static final FLASH_OPEN:I = 0x8

.field public static final INTENT_ZXING_CONFIG:Ljava/lang/String;

.field public static final LAUNCH_PRODUCT_QUERY:I = 0x4

.field public static final QUIT:I = 0x5

.field public static final REQUEST_IMAGE:I = 0xa

.field public static final RESTART_PREVIEW:I = 0x6

.field public static final RETURN_SCAN_RESULT:I = 0x7


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "DDYn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/qHTYW2/skQVf7;->CODED_BITMAP:Ljava/lang/String;

    const-string v0, "DDYD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/qHTYW2/skQVf7;->CODED_CONTENT:Ljava/lang/String;

    const-string v0, "DDY7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/qHTYW2/skQVf7;->INTENT_ZXING_CONFIG:Ljava/lang/String;

    return-void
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
