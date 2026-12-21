.class public final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$c7X6I5;
.super Ljava/lang/Object;
.source "Intents.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "c7X6I5"
.end annotation


# static fields
.field public static final ACTION:Ljava/lang/String;

.field public static final PASSWORD:Ljava/lang/String;

.field public static final SSID:Ljava/lang/String;

.field public static final TYPE:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "DDxy"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$c7X6I5;->ACTION:Ljava/lang/String;

    const-string v0, "DDxl"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$c7X6I5;->PASSWORD:Ljava/lang/String;

    const-string v0, "DDxq"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$c7X6I5;->SSID:Ljava/lang/String;

    const-string v0, "DDxV"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$c7X6I5;->TYPE:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 264
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
