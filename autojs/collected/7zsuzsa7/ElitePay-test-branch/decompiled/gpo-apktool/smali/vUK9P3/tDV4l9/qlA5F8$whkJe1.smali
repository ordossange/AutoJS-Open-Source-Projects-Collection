.class public final enum LvUK9P3/tDV4l9/qlA5F8$whkJe1;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/tDV4l9/qlA5F8;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "whkJe1"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/tDV4l9/qlA5F8$whkJe1;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000c\n\u0002\u0018\u0002\n\u0002\u0010\u0010\n\u0002\u0008\u0007\u0008\u0086\u0001\u0018\u00002\u0008\u0012\u0004\u0012\u00020\u00000\u0001B\t\u0008\u0002\u00a2\u0006\u0004\u0008\u0002\u0010\u0003j\u0002\u0008\u0004j\u0002\u0008\u0005j\u0002\u0008\u0006j\u0002\u0008\u0007\u00a8\u0006\u0008"
    }
    d2 = {
        "LvUK9P3/tDV4l9/qlA5F8$whkJe1;",
        "",
        "<init>",
        "(Ljava/lang/String;I)V",
        "STARTED",
        "RESUMED",
        "PAUSED",
        "STOPPED",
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
.field private static final synthetic $VALUES:[LvUK9P3/tDV4l9/qlA5F8$whkJe1;

.field public static final enum PAUSED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

.field public static final enum RESUMED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

.field public static final enum STARTED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

.field public static final enum STOPPED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;


# direct methods
.method static constructor <clinit>()V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    const-string v1, "nLu"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->STARTED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    new-instance v1, LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    const-string v2, "nLc"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x1

    invoke-direct {v1, v2, v3}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;-><init>(Ljava/lang/String;I)V

    sput-object v1, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->RESUMED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    new-instance v2, LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    const-string v3, "nLO"

    invoke-static/range {v3 .. v3}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v3

    const/4 v4, 0x2

    invoke-direct {v2, v3, v4}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;-><init>(Ljava/lang/String;I)V

    sput-object v2, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->PAUSED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    new-instance v3, LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    const-string v4, "nLo"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    const/4 v5, 0x3

    invoke-direct {v3, v4, v5}, LvUK9P3/tDV4l9/qlA5F8$whkJe1;-><init>(Ljava/lang/String;I)V

    sput-object v3, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->STOPPED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    filled-new-array {v0, v1, v2, v3}, [LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    move-result-object v0

    sput-object v0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->$VALUES:[LvUK9P3/tDV4l9/qlA5F8$whkJe1;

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

.method public static valueOf(Ljava/lang/String;)LvUK9P3/tDV4l9/qlA5F8$whkJe1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    return-object p0
.end method

.method public static values()[LvUK9P3/tDV4l9/qlA5F8$whkJe1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->$VALUES:[LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    invoke-virtual {v0}, [LvUK9P3/tDV4l9/qlA5F8$whkJe1;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    return-object v0
.end method
