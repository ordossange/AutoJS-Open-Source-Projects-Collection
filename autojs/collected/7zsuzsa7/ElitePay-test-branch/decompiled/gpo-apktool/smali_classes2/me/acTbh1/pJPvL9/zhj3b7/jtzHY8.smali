.class public Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
.super Ljava/lang/Object;


# instance fields
.field private isSupportDP:Z

.field private isSupportSP:Z

.field private isSupportScreenSizeDP:Z

.field private mDesignHeight:F

.field private mDesignWidth:F

.field private mSupportSubunits:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;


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

    const/4 v0, 0x1

    iput-boolean v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportDP:Z

    iput-boolean v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportSP:Z

    sget-object v0, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;->NONE:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    iput-object v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mSupportSubunits:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    const/4 v0, 0x0

    iput-boolean v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportScreenSizeDP:Z

    return-void
.end method


# virtual methods
.method public getDesignHeight()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mDesignHeight:F

    return v0
.end method

.method public getDesignWidth()F
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mDesignWidth:F

    return v0
.end method

.method public getSupportSubunits()Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mSupportSubunits:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    return-object v0
.end method

.method public isSupportDP()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportDP:Z

    return v0
.end method

.method public isSupportSP()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportSP:Z

    return v0
.end method

.method public isSupportScreenSizeDP()Z
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-boolean v0, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportScreenSizeDP:Z

    return v0
.end method

.method public setDesignHeight(F)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "DnIe"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mDesignHeight:F

    return-object p0
.end method

.method public setDesignSize(FF)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0, p1}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->setDesignWidth(F)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    invoke-virtual {p0, p2}, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->setDesignHeight(F)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;

    return-object p0
.end method

.method public setDesignWidth(F)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x0

    cmpl-float v0, p1, v0

    if-lez v0, :cond_1

    const/4 v0, 0x1

    goto :goto_1

    :cond_1
    const/4 v0, 0x0

    :goto_1
    const-string v1, "DnIm"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkArgument(ZLjava/lang/Object;)V

    iput p1, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mDesignWidth:F

    return-object p0
.end method

.method public setSupportDP(Z)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportDP:Z

    return-object p0
.end method

.method public setSupportSP(Z)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportSP:Z

    return-object p0
.end method

.method public setSupportScreenSizeDP(Z)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-boolean p1, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->isSupportScreenSizeDP:Z

    return-object p0
.end method

.method public setSupportSubunits(Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;)Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "DnII"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lme/acTbh1/pJPvL9/zQOAa7/psV6o8;->checkNotNull(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    iput-object p1, p0, Lme/acTbh1/pJPvL9/zhj3b7/jtzHY8;->mSupportSubunits:Lme/acTbh1/pJPvL9/zhj3b7/c8v5E7;

    return-object p0
.end method
