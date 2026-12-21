.class public final enum LvUK9P3/tDV4l9/dYbz07/thAGC1;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/tDV4l9/dYbz07/thAGC1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0005\u0008\u0086\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "LvUK9P3/tDV4l9/dYbz07/thAGC1;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "BACK",
        "FRONT",
        "camerakit_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# static fields
.field private static final synthetic $VALUES:[LvUK9P3/tDV4l9/dYbz07/thAGC1;

.field public static final enum BACK:LvUK9P3/tDV4l9/dYbz07/thAGC1;

.field public static final enum FRONT:LvUK9P3/tDV4l9/dYbz07/thAGC1;


# direct methods
.method static constructor <clinit>()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;

    const-string v1, "nAe"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LvUK9P3/tDV4l9/dYbz07/thAGC1;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;->BACK:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    new-instance v1, LvUK9P3/tDV4l9/dYbz07/thAGC1;

    const-string v2, "nAm"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LvUK9P3/tDV4l9/dYbz07/thAGC1;-><init>(Ljava/lang/String;I)V

    sput-object v1, LvUK9P3/tDV4l9/dYbz07/thAGC1;->FRONT:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    filled-new-array {v0, v1}, [LvUK9P3/tDV4l9/dYbz07/thAGC1;

    move-result-object v0

    sput-object v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;->$VALUES:[LvUK9P3/tDV4l9/dYbz07/thAGC1;

    return-void
.end method

.method protected constructor <init>(Ljava/lang/String;I)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0, p1, p2}, Ljava/lang/Enum;-><init>(Ljava/lang/String;I)V

    return-void
.end method

.method public static valueOf(Ljava/lang/String;)LvUK9P3/tDV4l9/dYbz07/thAGC1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/tDV4l9/dYbz07/thAGC1;

    return-object p0
.end method

.method public static values()[LvUK9P3/tDV4l9/dYbz07/thAGC1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/tDV4l9/dYbz07/thAGC1;->$VALUES:[LvUK9P3/tDV4l9/dYbz07/thAGC1;

    invoke-virtual {v0}, [LvUK9P3/tDV4l9/dYbz07/thAGC1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LvUK9P3/tDV4l9/dYbz07/thAGC1;

    return-object v0
.end method
