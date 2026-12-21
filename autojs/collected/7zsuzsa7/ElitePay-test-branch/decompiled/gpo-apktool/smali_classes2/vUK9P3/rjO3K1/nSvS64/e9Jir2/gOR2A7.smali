.class public final LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;
.super Ljava/lang/Object;


# static fields
.field public static final NUM_MASK_PATTERNS:I = 0x8


# instance fields
.field private ecLevel:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

.field private maskPattern:I

.field private matrix:LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

.field private mode:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

.field private version:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;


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

    const/4 v0, -0x1

    iput v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->maskPattern:I

    return-void
.end method

.method public static isValidMaskPattern(I)Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-ltz p0, :cond_1

    const/16 v0, 0x8

    if-ge p0, v0, :cond_1

    const/4 p0, 0x1

    return p0

    :cond_1
    const/4 p0, 0x0

    return p0
.end method


# virtual methods
.method public getECLevel()LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->ecLevel:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    return-object v0
.end method

.method public getMaskPattern()I
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->maskPattern:I

    return v0
.end method

.method public getMatrix()LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->matrix:LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    return-object v0
.end method

.method public getMode()LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->mode:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-object v0
.end method

.method public getVersion()LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->version:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    return-object v0
.end method

.method public setECLevel(LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->ecLevel:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    return-void
.end method

.method public setMaskPattern(I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput p1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->maskPattern:I

    return-void
.end method

.method public setMatrix(LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->matrix:LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    return-void
.end method

.method public setMode(LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->mode:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    return-void
.end method

.method public setVersion(LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->version:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    return-void
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const/16 v1, 0xc8

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(I)V

    const-string v1, "Dn7X"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->mode:LvUK9P3/rjO3K1/nSvS64/dTapl3/i7lQm5;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "Dn7H"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->ecLevel:LvUK9P3/rjO3K1/nSvS64/dTapl3/aIQFl4;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "Dn7K"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->version:LvUK9P3/rjO3K1/nSvS64/dTapl3/tfUlL7;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    const-string v1, "Dn7J"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget v1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->maskPattern:I

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(I)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->matrix:LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    if-nez v1, :cond_1

    const-string v1, "Dn74"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    goto :goto_1

    :cond_1
    const-string v1, "Dn7w"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    iget-object v1, p0, LvUK9P3/rjO3K1/nSvS64/e9Jir2/gOR2A7;->matrix:LvUK9P3/rjO3K1/nSvS64/e9Jir2/eZWi10;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/Object;)Ljava/lang/StringBuilder;

    :goto_1
    const-string v1, "Dn71"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
