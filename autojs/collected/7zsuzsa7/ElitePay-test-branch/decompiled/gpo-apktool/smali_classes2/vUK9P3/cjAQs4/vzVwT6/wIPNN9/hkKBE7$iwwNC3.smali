.class public final LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$iwwNC3;
.super Ljava/lang/Object;
.source "Intents.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = "iwwNC3"
.end annotation


# static fields
.field public static final ACTION:Ljava/lang/String;

.field public static final ISBN:Ljava/lang/String;

.field public static final QUERY:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "DDxS"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$iwwNC3;->ACTION:Ljava/lang/String;

    const-string v0, "DDxu"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$iwwNC3;->ISBN:Ljava/lang/String;

    const-string v0, "DDxc"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/cjAQs4/vzVwT6/wIPNN9/hkKBE7$iwwNC3;->QUERY:Ljava/lang/String;

    return-void
.end method

.method private constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 239
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method
