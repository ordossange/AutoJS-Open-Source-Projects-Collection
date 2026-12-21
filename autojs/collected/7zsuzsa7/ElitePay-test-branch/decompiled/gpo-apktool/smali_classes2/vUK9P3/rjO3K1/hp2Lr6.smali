.class public final LvUK9P3/rjO3K1/hp2Lr6;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/rjO3K1/ctxcQ4;


# instance fields
.field private hints:Ljava/util/Map;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;"
        }
    .end annotation
.end field

.field private readers:[LvUK9P3/rjO3K1/ctxcQ4;


# direct methods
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

.method private decodeInternal(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hp2Lr6;->readers:[LvUK9P3/rjO3K1/ctxcQ4;

    if-eqz v0, :cond_1

    array-length v1, v0

    const/4 v2, 0x0

    :goto_1
    if-ge v2, v1, :cond_1

    aget-object v3, v0, v2

    :try_start_0
    iget-object v4, p0, LvUK9P3/rjO3K1/hp2Lr6;->hints:Ljava/util/Map;

    invoke-interface {v3, p1, v4}, LvUK9P3/rjO3K1/ctxcQ4;->decode(LvUK9P3/rjO3K1/hq2qC5;Ljava/util/Map;)LvUK9P3/rjO3K1/xzUwl8;

    move-result-object p1
    :try_end_0
    .catch Ljava/lang/Exception; {:try_start_0 .. :try_end_0} :catch_0

    return-object p1

    :catch_0
    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_1
    invoke-static {}, LvUK9P3/rjO3K1/a1Rqz6;->getNotFoundInstance()LvUK9P3/rjO3K1/a1Rqz6;

    move-result-object p1

    throw p1
.end method


# virtual methods
.method public decode(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/hp2Lr6;->setHints(Ljava/util/Map;)V

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/hp2Lr6;->decodeInternal(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;

    move-result-object p1

    return-object p1
.end method

.method public decode(LvUK9P3/rjO3K1/hq2qC5;Ljava/util/Map;)LvUK9P3/rjO3K1/xzUwl8;
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "LvUK9P3/rjO3K1/hq2qC5;",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)",
            "LvUK9P3/rjO3K1/xzUwl8;"
        }
    .end annotation

    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p2}, LvUK9P3/rjO3K1/hp2Lr6;->setHints(Ljava/util/Map;)V

    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/hp2Lr6;->decodeInternal(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;

    move-result-object p1

    return-object p1
.end method

.method public decodeWithState(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;
    .locals 1
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/a1Rqz6;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hp2Lr6;->readers:[LvUK9P3/rjO3K1/ctxcQ4;

    if-nez v0, :cond_1

    const/4 v0, 0x0

    invoke-virtual {p0, v0}, LvUK9P3/rjO3K1/hp2Lr6;->setHints(Ljava/util/Map;)V

    :cond_1
    invoke-direct {p0, p1}, LvUK9P3/rjO3K1/hp2Lr6;->decodeInternal(LvUK9P3/rjO3K1/hq2qC5;)LvUK9P3/rjO3K1/xzUwl8;

    move-result-object p1

    return-object p1
.end method

.method public reset()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hp2Lr6;->readers:[LvUK9P3/rjO3K1/ctxcQ4;

    if-eqz v0, :cond_2

    array-length v1, v0

    const/4 v2, 0x0

    :goto_1
    if-lt v2, v1, :cond_1

    goto :goto_2

    :cond_1
    aget-object v3, v0, v2

    invoke-interface {v3}, LvUK9P3/rjO3K1/ctxcQ4;->reset()V

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    return-void
.end method

.method public setHints(Ljava/util/Map;)V
    .locals 2
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "(",
            "Ljava/util/Map<",
            "LvUK9P3/rjO3K1/hkbHZ8;",
            "*>;)V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/rjO3K1/hp2Lr6;->hints:Ljava/util/Map;

    if-eqz p1, :cond_1

    sget-object v0, LvUK9P3/rjO3K1/hkbHZ8;->TRY_HARDER:LvUK9P3/rjO3K1/hkbHZ8;

    invoke-interface {p1, v0}, Ljava/util/Map;->containsKey(Ljava/lang/Object;)Z

    move-result v0

    :cond_1
    if-nez p1, :cond_2

    const/4 p1, 0x0

    goto :goto_1

    :cond_2
    sget-object v0, LvUK9P3/rjO3K1/hkbHZ8;->POSSIBLE_FORMATS:LvUK9P3/rjO3K1/hkbHZ8;

    invoke-interface {p1, v0}, Ljava/util/Map;->get(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/util/Collection;

    :goto_1
    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    if-eqz p1, :cond_5

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->UPC_A:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->UPC_E:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->EAN_13:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->EAN_8:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->CODABAR:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->CODE_39:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->CODE_93:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->CODE_128:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->ITF:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->RSS_14:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-nez v1, :cond_3

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->RSS_EXPANDED:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    :cond_3
    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->QR_CODE:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    move-result v1

    if-eqz v1, :cond_4

    new-instance v1, LvUK9P3/rjO3K1/nSvS64/u4Iic2;

    invoke-direct {v1}, LvUK9P3/rjO3K1/nSvS64/u4Iic2;-><init>()V

    invoke-interface {v0, v1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_4
    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->DATA_MATRIX:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->AZTEC:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->PDF_417:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    sget-object v1, LvUK9P3/rjO3K1/cytUt9;->MAXICODE:LvUK9P3/rjO3K1/cytUt9;

    invoke-interface {p1, v1}, Ljava/util/Collection;->contains(Ljava/lang/Object;)Z

    :cond_5
    invoke-interface {v0}, Ljava/util/Collection;->isEmpty()Z

    move-result p1

    if-eqz p1, :cond_6

    new-instance p1, LvUK9P3/rjO3K1/nSvS64/u4Iic2;

    invoke-direct {p1}, LvUK9P3/rjO3K1/nSvS64/u4Iic2;-><init>()V

    invoke-interface {v0, p1}, Ljava/util/Collection;->add(Ljava/lang/Object;)Z

    :cond_6
    invoke-interface {v0}, Ljava/util/Collection;->size()I

    move-result p1

    new-array p1, p1, [LvUK9P3/rjO3K1/ctxcQ4;

    invoke-interface {v0, p1}, Ljava/util/Collection;->toArray([Ljava/lang/Object;)[Ljava/lang/Object;

    move-result-object p1

    check-cast p1, [LvUK9P3/rjO3K1/ctxcQ4;

    iput-object p1, p0, LvUK9P3/rjO3K1/hp2Lr6;->readers:[LvUK9P3/rjO3K1/ctxcQ4;

    return-void
.end method
