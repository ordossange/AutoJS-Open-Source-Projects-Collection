.class public LvUK9P3/vj/teUXU7/zQOAa7/hdXYX5;
.super Ljava/lang/Object;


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

.method public static hGZ0k1(Landroid/content/Context;)Z
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const/4 v0, 0x1

    new-array v0, v0, [Ljava/lang/String;

    const/4 v1, 0x0

    const-string v2, "DD0Du"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    aput-object v2, v0, v1

    invoke-static {p0, v0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result p0

    return p0
.end method

.method public static nhFsY4(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f11003c

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "DD0Do"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string p2, "DD0Di"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->with(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    const/16 p2, 0x2b67

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    const/4 p2, 0x1

    new-array p2, p2, [Ljava/lang/String;

    const/4 v0, 0x0

    const-string v1, "DD0DC"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, p2, v0

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->request()V

    return-void
.end method

.method public static pwUE07(Landroid/content/Context;)Z
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    sget v0, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v1, 0x1c

    const-string v2, "DD0Dc"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const/4 v3, 0x0

    const/4 v4, 0x1

    if-gt v0, v1, :cond_1

    const/4 v0, 0x2

    new-array v0, v0, [Ljava/lang/String;

    aput-object v2, v0, v3

    const-string v1, "DD0DO"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    aput-object v1, v0, v4

    invoke-static {p0, v0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_2

    return v4

    :cond_1
    new-array v0, v4, [Ljava/lang/String;

    aput-object v2, v0, v3

    invoke-static {p0, v0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->mLDGr0(Landroid/content/Context;[Ljava/lang/String;)Z

    move-result p0

    if-eqz p0, :cond_2

    return v4

    :cond_2
    return v3
.end method

.method public static s7Ks40(Landroid/app/Activity;Landroid/content/Context;LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4$cwnSl9;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p1}, Landroid/content/Context;->getResources()Landroid/content/res/Resources;

    move-result-object p1

    const p2, 0x7f11003c

    invoke-virtual {p1, p2}, Landroid/content/res/Resources;->getString(I)Ljava/lang/String;

    move-result-object p1

    new-instance p2, Ljava/lang/StringBuilder;

    const-string v0, "DD0D3"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-direct {p2, v0}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    invoke-virtual {p2, p1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    const-string p2, "DD0DQ"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-virtual {p1, p2}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object p1

    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x21

    const/4 v1, 0x0

    const/4 v2, 0x1

    const/16 v3, 0x2b67

    if-lt p2, v0, :cond_1

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->with(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, v3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    new-array p2, v2, [Ljava/lang/String;

    const-string v0, "DD0DF"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v1

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->request()V

    goto :goto_1

    :cond_1
    sget p2, Landroid/os/Build$VERSION;->SDK_INT:I

    const/16 v0, 0x1c

    const-string v4, "DD0DP"

    invoke-static/range {v4 .. v4}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v4

    if-gt p2, v0, :cond_2

    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->with(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, v3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    const/4 p2, 0x2

    new-array p2, p2, [Ljava/lang/String;

    aput-object v4, p2, v1

    const-string v0, "DD0DB"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    aput-object v0, p2, v2

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->request()V

    goto :goto_1

    :cond_2
    invoke-static {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->with(Landroid/app/Activity;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, v3}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->addRequestCode(I)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    new-array p2, v2, [Ljava/lang/String;

    aput-object v4, p2, v1

    invoke-virtual {p0, p2}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->permissions([Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0, p1}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->rationale(Ljava/lang/String;)LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;

    move-result-object p0

    invoke-virtual {p0}, LvUK9P3/cpB543/pWL1t3/latz87/h5N1O4;->request()V

    :goto_1
    return-void
.end method
