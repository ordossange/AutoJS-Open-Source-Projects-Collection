.class Lucu082/tv5zP4/jH2Jx5$koEND9;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = Lucu082/tv5zP4/jH2Jx5;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0xa
    name = "koEND9"
.end annotation


# static fields
.field private static final YWECYd:Lucu082/tv5zP4/jH2Jx5;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Lucu082/tv5zP4/jH2Jx5;

    const/4 v1, 0x0

    invoke-direct {v0, v1}, Lucu082/tv5zP4/jH2Jx5;-><init>(Lucu082/tv5zP4/m3z3O3;)V

    sput-object v0, Lucu082/tv5zP4/jH2Jx5$koEND9;->YWECYd:Lucu082/tv5zP4/jH2Jx5;

    return-void
.end method

.method private constructor <init>()V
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

.method public static getInstance()Lucu082/tv5zP4/jH2Jx5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget-object v0, Lucu082/tv5zP4/jH2Jx5$koEND9;->YWECYd:Lucu082/tv5zP4/jH2Jx5;

    return-object v0
.end method
