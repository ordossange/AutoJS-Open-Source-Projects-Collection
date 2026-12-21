.class public Lme/acTbh1/pJPvL9/oXXyr8;
.super Ljava/lang/Object;

# interfaces
.implements Lme/acTbh1/pJPvL9/p4I1X0;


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


# virtual methods
.method public applyAdapt(Ljava/lang/Object;Landroid/app/Activity;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getExternalAdaptManager()Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;->isRun()Z

    move-result v0

    const-string v1, "Dn8P"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    if-eqz v0, :cond_2

    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getExternalAdaptManager()Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v0, v2}, Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;->isCancelAdapt(Ljava/lang/Class;)Z

    move-result v0

    if-eqz v0, :cond_1

    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->w(Ljava/lang/String;)V

    invoke-static {p2}, Lme/acTbh1/pJPvL9/vM1C25;->c2pa58(Landroid/app/Activity;)V

    return-void

    :cond_1
    invoke-static {}, Lme/acTbh1/pJPvL9/yGavH8;->getInstance()Lme/acTbh1/pJPvL9/yGavH8;

    move-result-object v0

    invoke-virtual {v0}, Lme/acTbh1/pJPvL9/yGavH8;->getExternalAdaptManager()Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;

    move-result-object v0

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v2

    invoke-virtual {v0, v2}, Lme/acTbh1/pJPvL9/djOZT1/ixBNi7;->getExternalAdaptInfoOfActivity(Ljava/lang/Class;)Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;

    move-result-object v0

    if-eqz v0, :cond_2

    sget-object v1, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    const-class v2, Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    filled-new-array {p1, v2}, [Ljava/lang/Object;

    move-result-object p1

    const-string v2, "Dn8B"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    invoke-static {p2, v0}, Lme/acTbh1/pJPvL9/vM1C25;->hS7ay1(Landroid/app/Activity;Lme/acTbh1/pJPvL9/djOZT1/t8D9i8;)V

    return-void

    :cond_2
    instance-of v0, p1, Lme/acTbh1/pJPvL9/meqNT7/bHMvo2;

    if-eqz v0, :cond_3

    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->w(Ljava/lang/String;)V

    invoke-static {p2}, Lme/acTbh1/pJPvL9/vM1C25;->c2pa58(Landroid/app/Activity;)V

    return-void

    :cond_3
    instance-of v0, p1, Lme/acTbh1/pJPvL9/meqNT7/cInNs6;

    if-eqz v0, :cond_4

    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object v1

    invoke-virtual {v1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v1

    const-class v2, Lme/acTbh1/pJPvL9/meqNT7/cInNs6;

    invoke-virtual {v2}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object v2

    filled-new-array {v1, v2}, [Ljava/lang/Object;

    move-result-object v1

    const-string v2, "Dn8j"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v0, v2, v1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object v0

    invoke-static {v0}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    check-cast p1, Lme/acTbh1/pJPvL9/meqNT7/cInNs6;

    invoke-static {p2, p1}, Lme/acTbh1/pJPvL9/vM1C25;->cWf493(Landroid/app/Activity;Lme/acTbh1/pJPvL9/meqNT7/cInNs6;)V

    goto :goto_1

    :cond_4
    sget-object v0, Ljava/util/Locale;->ENGLISH:Ljava/util/Locale;

    invoke-virtual {p1}, Ljava/lang/Object;->getClass()Ljava/lang/Class;

    move-result-object p1

    invoke-virtual {p1}, Ljava/lang/Class;->getName()Ljava/lang/String;

    move-result-object p1

    filled-new-array {p1}, [Ljava/lang/Object;

    move-result-object p1

    const-string v1, "Dn8b"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-static {v0, v1, p1}, Ljava/lang/String;->format(Ljava/util/Locale;Ljava/lang/String;[Ljava/lang/Object;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p1}, Lme/acTbh1/pJPvL9/zQOAa7/gHAMX0;->d(Ljava/lang/String;)V

    invoke-static {p2}, Lme/acTbh1/pJPvL9/vM1C25;->xEvvK8(Landroid/app/Activity;)V

    :goto_1
    return-void
.end method
