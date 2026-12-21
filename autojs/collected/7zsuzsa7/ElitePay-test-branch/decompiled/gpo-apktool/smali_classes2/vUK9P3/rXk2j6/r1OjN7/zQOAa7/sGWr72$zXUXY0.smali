.class public LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;
.super Ljava/lang/Object;
.source "RomUtils.java"


# annotations
.annotation system Ldalvik/annotation/EnclosingClass;
    value = LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72;
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x9
    name = "zXUXY0"
.end annotation


# instance fields
.field private name:Ljava/lang/String;

.field private version:Ljava/lang/String;


# direct methods
.method public constructor <init>()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 216
    :goto_0
    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method

.method static synthetic access$000(LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 216
    :goto_0
    iget-object p0, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->name:Ljava/lang/String;

    return-object p0
.end method

.method static synthetic access$002(LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 216
    :goto_0
    iput-object p1, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->name:Ljava/lang/String;

    return-object p1
.end method

.method static synthetic access$102(LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;Ljava/lang/String;)Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 216
    :goto_0
    iput-object p1, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->version:Ljava/lang/String;

    return-object p1
.end method


# virtual methods
.method public getName()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 221
    :goto_0
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->name:Ljava/lang/String;

    return-object v0
.end method

.method public getVersion()Ljava/lang/String;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 225
    :goto_0
    iget-object v0, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->version:Ljava/lang/String;

    return-object v0
.end method

.method public toString()Ljava/lang/String;
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    .line 230
    :goto_0
    new-instance v0, Ljava/lang/StringBuilder;

    const-string v1, "Dncm"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-direct {v0, v1}, Ljava/lang/StringBuilder;-><init>(Ljava/lang/String;)V

    iget-object v1, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->name:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "DncI"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/rXk2j6/r1OjN7/zQOAa7/sGWr72$zXUXY0;->version:Ljava/lang/String;

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    const-string v1, "Dnc0"

    invoke-static/range {v1 .. v1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v1

    invoke-virtual {v0, v1}, Ljava/lang/StringBuilder;->append(Ljava/lang/String;)Ljava/lang/StringBuilder;

    move-result-object v0

    invoke-virtual {v0}, Ljava/lang/StringBuilder;->toString()Ljava/lang/String;

    move-result-object v0

    return-object v0
.end method
