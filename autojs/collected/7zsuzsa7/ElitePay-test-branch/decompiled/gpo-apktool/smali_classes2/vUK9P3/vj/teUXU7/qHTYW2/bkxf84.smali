.class public LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;
.super Ljava/lang/Object;


# static fields
.field private static apiService:LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

.field private static apiZeroRateService:LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-class v0, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    const-string v1, "DnQU"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/aXApV0;->krqCB4(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->apiService:LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    const-class v0, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    const-string v1, "DnQf"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, LvUK9P3/x7n5I1/bWqvP0/xeE7L2/qHTYW2/aXApV0;->krqCB4(Ljava/lang/Class;Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    sput-object v0, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->apiZeroRateService:LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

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

.method public static hSmss6()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->apiZeroRateService:LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    return-object v0
.end method

.method public static krqCB4()LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, LvUK9P3/vj/teUXU7/qHTYW2/bkxf84;->apiService:LvUK9P3/vj/teUXU7/sglHE9/w8di73/qvhzJ1;

    return-object v0
.end method
