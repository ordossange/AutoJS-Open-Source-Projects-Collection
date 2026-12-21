.class public final enum LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;
.super Ljava/lang/Enum;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x4019
    name = "cB4T22"
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Ljava/lang/Enum<",
        "LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;",
        ">;"
    }
.end annotation


# static fields
.field private static final synthetic $VALUES:[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum BAD_NETWORK:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum CONNECT_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum CONNECT_TIMEOUT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum FORBIDDEN_ACCESS:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum PARSE_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum TOO_MANY_ATTEMPT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

.field public static final enum UNKNOWN_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;


# direct methods
.method private static synthetic $values()[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->PARSE_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    sget-object v1, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->BAD_NETWORK:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    sget-object v2, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    sget-object v3, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_TIMEOUT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    sget-object v4, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->UNKNOWN_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    sget-object v5, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->TOO_MANY_ATTEMPT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    sget-object v6, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->FORBIDDEN_ACCESS:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    filled-new-array/range {v0 .. v6}, [LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    move-result-object v0

    return-object v0
.end method

.method static constructor <clinit>()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "not"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x0

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->PARSE_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "nox"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x1

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->BAD_NETWORK:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "no2"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x2

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "noT"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x3

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->CONNECT_TIMEOUT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "noY"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x4

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->UNKNOWN_ERROR:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "noE"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x5

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->TOO_MANY_ATTEMPT:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    new-instance v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    const-string v1, "noA"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    const/4 v2, 0x6

    invoke-direct {v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;-><init>(Ljava/lang/String;I)V

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->FORBIDDEN_ACCESS:LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-static {}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->$values()[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->$VALUES:[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    return-void
.end method

.method private constructor <init>(Ljava/lang/String;I)V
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

.method public static valueOf(Ljava/lang/String;)LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-static {v0, p0}, Ljava/lang/Enum;->valueOf(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Enum;

    move-result-object p0

    check-cast p0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    return-object p0
.end method

.method public static values()[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->$VALUES:[LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    invoke-virtual {v0}, [LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;->clone()Ljava/lang/Object;

    move-result-object v0

    check-cast v0, [LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/ovgGJ2$cB4T22;

    return-object v0
.end method
