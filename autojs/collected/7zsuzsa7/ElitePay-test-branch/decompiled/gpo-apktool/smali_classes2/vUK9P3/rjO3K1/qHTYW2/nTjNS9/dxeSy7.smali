.class public final LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;
.super Ljava/lang/Object;


# instance fields
.field private final field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    iput-object p1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    return-void
.end method

.method private findErrorLocations(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)[I
    .locals 5
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v0

    const/4 v1, 0x1

    if-ne v0, v1, :cond_1

    invoke-virtual {p1, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getCoefficient(I)I

    move-result p1

    filled-new-array {p1}, [I

    move-result-object p1

    return-object p1

    :cond_1
    new-array v2, v0, [I

    const/4 v3, 0x0

    :goto_1
    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v4}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getSize()I

    move-result v4

    if-ge v1, v4, :cond_4

    if-lt v3, v0, :cond_2

    goto :goto_2

    :cond_2
    invoke-virtual {p1, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->evaluateAt(I)I

    move-result v4

    if-nez v4, :cond_3

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v4, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->inverse(I)I

    move-result v4

    aput v4, v2, v3

    add-int/lit8 v3, v3, 0x1

    :cond_3
    add-int/lit8 v1, v1, 0x1

    goto :goto_1

    :cond_4
    :goto_2
    if-ne v3, v0, :cond_5

    return-object v2

    :cond_5
    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;

    const-string v0, "nN2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;-><init>(Ljava/lang/String;)V

    throw p1
.end method

.method private findErrorMagnitudes(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;[I)[I
    .locals 9

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    array-length v0, p2

    new-array v1, v0, [I

    const/4 v2, 0x0

    move v3, v2

    :goto_1
    if-lt v3, v0, :cond_1

    return-object v1

    :cond_1
    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    aget v5, p2, v3

    invoke-virtual {v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->inverse(I)I

    move-result v4

    const/4 v5, 0x1

    move v6, v2

    :goto_2
    if-lt v6, v0, :cond_3

    iget-object v6, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {p1, v4}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->evaluateAt(I)I

    move-result v7

    iget-object v8, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v8, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->inverse(I)I

    move-result v5

    invoke-virtual {v6, v7, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->multiply(II)I

    move-result v5

    aput v5, v1, v3

    iget-object v5, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getGeneratorBase()I

    move-result v5

    if-eqz v5, :cond_2

    iget-object v5, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    aget v6, v1, v3

    invoke-virtual {v5, v6, v4}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->multiply(II)I

    move-result v4

    aput v4, v1, v3

    :cond_2
    add-int/lit8 v3, v3, 0x1

    goto :goto_1

    :cond_3
    if-eq v3, v6, :cond_5

    iget-object v7, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    aget v8, p2, v6

    invoke-virtual {v7, v8, v4}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->multiply(II)I

    move-result v7

    and-int/lit8 v8, v7, 0x1

    if-nez v8, :cond_4

    or-int/lit8 v7, v7, 0x1

    goto :goto_3

    :cond_4
    and-int/lit8 v7, v7, -0x2

    :goto_3
    iget-object v8, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v8, v5, v7}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->multiply(II)I

    move-result v5

    :cond_5
    add-int/lit8 v6, v6, 0x1

    goto :goto_2
.end method

.method private runEuclideanAlgorithm(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;I)[LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;
    .locals 9
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v0

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v1

    if-ge v0, v1, :cond_1

    move-object v7, p2

    move-object p2, p1

    move-object p1, v7

    :cond_1
    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getZero()LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getOne()LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v1

    move-object v7, p2

    move-object p2, p1

    move-object p1, v7

    :goto_1
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v2

    const/4 v3, 0x2

    div-int/lit8 v4, p3, 0x2

    if-ge v2, v4, :cond_3

    const/4 p2, 0x0

    invoke-virtual {v1, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getCoefficient(I)I

    move-result p3

    if-eqz p3, :cond_2

    iget-object v0, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v0, p3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->inverse(I)I

    move-result p3

    invoke-virtual {v1, p3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->multiply(I)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v0

    invoke-virtual {p1, p3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->multiply(I)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object p1

    new-array p3, v3, [LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    aput-object v0, p3, p2

    const/4 p2, 0x1

    aput-object p1, p3, p2

    return-object p3

    :cond_2
    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;

    const-string p2, "nNT"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_3
    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->isZero()Z

    move-result v2

    if-nez v2, :cond_7

    iget-object v2, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getZero()LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v3

    invoke-virtual {p1, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getCoefficient(I)I

    move-result v3

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v4, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->inverse(I)I

    move-result v3

    :goto_2
    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v4

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v5

    if-lt v4, v5, :cond_5

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->isZero()Z

    move-result v4

    if-eqz v4, :cond_4

    goto :goto_3

    :cond_4
    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v4

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v5

    sub-int/2addr v4, v5

    iget-object v5, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v6

    invoke-virtual {p2, v6}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getCoefficient(I)I

    move-result v6

    invoke-virtual {v5, v6, v3}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->multiply(II)I

    move-result v5

    iget-object v6, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v6, v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->buildMonomial(II)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v6

    invoke-virtual {v2, v6}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->addOrSubtract(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v2

    invoke-virtual {p1, v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->multiplyByMonomial(II)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v4

    invoke-virtual {p2, v4}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->addOrSubtract(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object p2

    goto :goto_2

    :cond_5
    :goto_3
    invoke-virtual {v2, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->multiply(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v2

    invoke-virtual {v2, v0}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->addOrSubtract(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v0

    invoke-virtual {p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v2

    invoke-virtual {p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->getDegree()I

    move-result v3

    if-ge v2, v3, :cond_6

    move-object v7, p2

    move-object p2, p1

    move-object p1, v7

    move-object v8, v1

    move-object v1, v0

    move-object v0, v8

    goto/16 :goto_1

    :cond_6
    new-instance p1, Ljava/lang/IllegalStateException;

    const-string p2, "nNY"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, Ljava/lang/IllegalStateException;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_7
    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;

    const-string p2, "nNE"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public decode([II)V
    .locals 8
    .annotation system Ldalvik/annotation/Throws;
        value = {
            LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-direct {v0, v1, p1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    new-array v1, p2, [I

    const/4 v2, 0x1

    const/4 v3, 0x0

    move v5, v2

    move v4, v3

    :goto_1
    if-lt v4, p2, :cond_4

    if-eqz v5, :cond_1

    return-void

    :cond_1
    new-instance v0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-direct {v0, v4, v1}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;-><init>(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;[I)V

    iget-object v1, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v1, p2, v2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->buildMonomial(II)LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object v1

    invoke-direct {p0, v1, v0, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->runEuclideanAlgorithm(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;I)[LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;

    move-result-object p2

    aget-object v0, p2, v3

    aget-object p2, p2, v2

    invoke-direct {p0, v0}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->findErrorLocations(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;)[I

    move-result-object v0

    invoke-direct {p0, p2, v0}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->findErrorMagnitudes(LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;[I)[I

    move-result-object p2

    :goto_2
    array-length v1, v0

    if-lt v3, v1, :cond_2

    return-void

    :cond_2
    array-length v1, p1

    sub-int/2addr v1, v2

    iget-object v4, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    aget v5, v0, v3

    invoke-virtual {v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->log(I)I

    move-result v4

    sub-int/2addr v1, v4

    if-ltz v1, :cond_3

    aget v4, p1, v1

    aget v5, p2, v3

    invoke-static {v4, v5}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->addOrSubtract(II)I

    move-result v4

    aput v4, p1, v1

    add-int/lit8 v3, v3, 0x1

    goto :goto_2

    :cond_3
    new-instance p1, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;

    const-string p2, "nNA"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-direct {p1, p2}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dwn4n3;-><init>(Ljava/lang/String;)V

    throw p1

    :cond_4
    iget-object v6, p0, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/dxeSy7;->field:LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;

    invoke-virtual {v6}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->getGeneratorBase()I

    move-result v7

    add-int/2addr v7, v4

    invoke-virtual {v6, v7}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/y8soF4;->exp(I)I

    move-result v6

    invoke-virtual {v0, v6}, LvUK9P3/rjO3K1/qHTYW2/nTjNS9/rfOcc8;->evaluateAt(I)I

    move-result v6

    add-int/lit8 v7, p2, -0x1

    sub-int/2addr v7, v4

    aput v6, v1, v7

    if-eqz v6, :cond_5

    move v5, v3

    :cond_5
    add-int/lit8 v4, v4, 0x1

    goto :goto_1
.end method
