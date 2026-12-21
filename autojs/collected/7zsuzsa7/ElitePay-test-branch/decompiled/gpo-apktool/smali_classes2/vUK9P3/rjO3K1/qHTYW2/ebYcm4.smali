.class public LvUK9P3/rjO3K1/qHTYW2/ebYcm4;
.super Ljava/lang/Object;


# instance fields
.field private final bits:LvUK9P3/rjO3K1/qHTYW2/fV5820;

.field private final points:[LvUK9P3/rjO3K1/czfy12;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/fV5820;[LvUK9P3/rjO3K1/czfy12;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;->bits:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    iput-object p2, p0, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;->points:[LvUK9P3/rjO3K1/czfy12;

    return-void
.end method


# virtual methods
.method public final getBits()LvUK9P3/rjO3K1/qHTYW2/fV5820;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;->bits:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-object v0
.end method

.method public final getPoints()[LvUK9P3/rjO3K1/czfy12;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/ebYcm4;->points:[LvUK9P3/rjO3K1/czfy12;

    return-object v0
.end method
