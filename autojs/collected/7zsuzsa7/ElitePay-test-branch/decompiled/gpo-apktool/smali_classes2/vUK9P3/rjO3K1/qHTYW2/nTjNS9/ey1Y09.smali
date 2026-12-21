.class public final LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;
.super Ljava/lang/Object;


# instance fields
.field private final cachedGenerators:Ljava/util/List;
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "Ljava/util/List<",
            "LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;",
            ">;"
        }
    .end annotation
.end field

.field private final field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    new-instance v0, Ljava/util/ArrayList;

    invoke-direct {v0}, Ljava/util/ArrayList;-><init>()V

    iput-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->cachedGenerators:Ljava/util/List;

    new-instance v1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    const/4 v2, 0x1

    filled-new-array {v2}, [I

    move-result-object v2

    invoke-direct {v1, p1, v2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    invoke-interface {v0, v1}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    return-void
.end method

.method private buildGenerator(I)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->cachedGenerators:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v0

    if-lt p1, v0, :cond_2

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->cachedGenerators:Ljava/util/List;

    invoke-interface {v0}, Ljava/util/List;->size()I

    move-result v1

    const/4 v2, 0x1

    sub-int/2addr v1, v2

    invoke-interface {v0, v1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object v0

    check-cast v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->cachedGenerators:Ljava/util/List;

    invoke-interface {v1}, Ljava/util/List;->size()I

    move-result v1

    :goto_1
    if-le v1, p1, :cond_1

    goto :goto_2

    :cond_1
    new-instance v3, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    add-int/lit8 v5, v1, -0x1

    invoke-virtual {v4}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getGeneratorBase()I

    move-result v6

    add-int/2addr v5, v6

    invoke-virtual {v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->exp(I)I

    move-result v5

    filled-new-array {v2, v5}, [I

    move-result-object v5

    invoke-direct {v3, v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    invoke-virtual {v0, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->multiply(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v0

    iget-object v3, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->cachedGenerators:Ljava/util/List;

    invoke-interface {v3, v0}, Ljava/util/List;->add(Ljava/lang/Object;)Z

    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_2
    :goto_2
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->cachedGenerators:Ljava/util/List;

    invoke-interface {v0, p1}, Ljava/util/List;->get(I)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    return-object p1
.end method


# virtual methods
.method public encode([II)V
    .locals 6

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p2, :cond_3

    array-length v0, p1

    sub-int/2addr v0, p2

    if-lez v0, :cond_2

    invoke-direct {p0, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->buildGenerator(I)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v1

    new-array v2, v0, [I

    const/4 v3, 0x0

    invoke-static {p1, v3, v2, v3, v0}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    new-instance v4, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    iget-object v5, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/ey1Y09;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-direct {v4, v5, v2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    const/4 v2, 0x1

    invoke-virtual {v4, p2, v2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->multiplyByMonomial(II)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v4

    invoke-virtual {v4, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->divide(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)[LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v1

    aget-object v1, v1, v2

    invoke-virtual {v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getCoefficients()[I

    move-result-object v1

    array-length v2, v1

    sub-int/2addr p2, v2

    move v2, v3

    :goto_1
    if-lt v2, p2, :cond_1

    add-int/2addr v0, p2

    array-length p2, v1

    invoke-static {v1, v3, p1, v0, p2}, Ljava/lang/System;->arraycopy(Ljava/lang/Object;ILjava/lang/Object;II)V

    return-void

    :cond_1
    add-int v4, v0, v2

    aput v3, p1, v4

    add-int/lit8 v2, v2, 0x1

    goto :goto_1

    :cond_2
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "nNn"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string p2, "nND"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method
