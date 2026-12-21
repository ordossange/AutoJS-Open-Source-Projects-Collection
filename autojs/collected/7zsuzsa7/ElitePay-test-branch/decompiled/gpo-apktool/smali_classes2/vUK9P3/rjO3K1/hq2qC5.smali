.class public final LvUK9P3/rjO3K1/hq2qC5;
.super Ljava/lang/Object;


# instance fields
.field private final binarizer:LvUK9P3/rjO3K1/nCmOu5;

.field private matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;


# direct methods
.method public constructor <init>(LvUK9P3/rjO3K1/nCmOu5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    if-eqz p1, :cond_1

    iput-object p1, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    return-void

    :cond_1
    new-instance p1, Ljava/lang/IllegalArgumentException;

    const-string v0, "nBE"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p1, v0}, Ljava/lang/IllegalArgumentException;-><init>(Ljava/lang/String;)V

    throw p1
.end method


# virtual methods
.method public crop(IIII)LvUK9P3/rjO3K1/hq2qC5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0, p1, p2, p3, p4}, LvUK9P3/rjO3K1/lOBlb2;->crop(IIII)LvUK9P3/rjO3K1/lOBlb2;

    move-result-object p1

    new-instance p2, LvUK9P3/rjO3K1/hq2qC5;

    iget-object p3, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {p3, p1}, LvUK9P3/rjO3K1/nCmOu5;->createBinarizer(LvUK9P3/rjO3K1/lOBlb2;)LvUK9P3/rjO3K1/nCmOu5;

    move-result-object p1

    invoke-direct {p2, p1}, LvUK9P3/rjO3K1/hq2qC5;-><init>(LvUK9P3/rjO3K1/nCmOu5;)V

    return-object p2
.end method

.method public getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;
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
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    if-nez v0, :cond_1

    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v0

    iput-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    :cond_1
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->matrix:LvUK9P3/rjO3K1/qHTYW2/fV5820;

    return-object v0
.end method

.method public getBlackRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;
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
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0, p1, p2}, LvUK9P3/rjO3K1/nCmOu5;->getBlackRow(ILvUK9P3/rjO3K1/qHTYW2/sZvA89;)LvUK9P3/rjO3K1/qHTYW2/sZvA89;

    move-result-object p1

    return-object p1
.end method

.method public getHeight()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getHeight()I

    move-result v0

    return v0
.end method

.method public getWidth()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getWidth()I

    move-result v0

    return v0
.end method

.method public isCropSupported()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->isCropSupported()Z

    move-result v0

    return v0
.end method

.method public isRotateSupported()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->isRotateSupported()Z

    move-result v0

    return v0
.end method

.method public rotateCounterClockwise()LvUK9P3/rjO3K1/hq2qC5;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->rotateCounterClockwise()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    new-instance v1, LvUK9P3/rjO3K1/hq2qC5;

    iget-object v2, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v2, v0}, LvUK9P3/rjO3K1/nCmOu5;->createBinarizer(LvUK9P3/rjO3K1/lOBlb2;)LvUK9P3/rjO3K1/nCmOu5;

    move-result-object v0

    invoke-direct {v1, v0}, LvUK9P3/rjO3K1/hq2qC5;-><init>(LvUK9P3/rjO3K1/nCmOu5;)V

    return-object v1
.end method

.method public rotateCounterClockwise45()LvUK9P3/rjO3K1/hq2qC5;
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v0}, LvUK9P3/rjO3K1/nCmOu5;->getLuminanceSource()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/lOBlb2;->rotateCounterClockwise45()LvUK9P3/rjO3K1/lOBlb2;

    move-result-object v0

    new-instance v1, LvUK9P3/rjO3K1/hq2qC5;

    iget-object v2, p0, LvUK9P3/rjO3K1/hq2qC5;->binarizer:LvUK9P3/rjO3K1/nCmOu5;

    invoke-virtual {v2, v0}, LvUK9P3/rjO3K1/nCmOu5;->createBinarizer(LvUK9P3/rjO3K1/lOBlb2;)LvUK9P3/rjO3K1/nCmOu5;

    move-result-object v0

    invoke-direct {v1, v0}, LvUK9P3/rjO3K1/hq2qC5;-><init>(LvUK9P3/rjO3K1/nCmOu5;)V

    return-object v1
.end method

.method public toString()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    :try_start_0
    invoke-virtual {p0}, LvUK9P3/rjO3K1/hq2qC5;->getBlackMatrix()LvUK9P3/rjO3K1/qHTYW2/fV5820;

    move-result-object v0

    invoke-virtual {v0}, LvUK9P3/rjO3K1/qHTYW2/fV5820;->toString()Ljava/lang/String;

    move-result-object v0
    :try_end_0
    .catch LvUK9P3/rjO3K1/a1Rqz6; {:try_start_0 .. :try_end_0} :catch_0

    return-object v0

    :catch_0
    const-string v0, "nBA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
