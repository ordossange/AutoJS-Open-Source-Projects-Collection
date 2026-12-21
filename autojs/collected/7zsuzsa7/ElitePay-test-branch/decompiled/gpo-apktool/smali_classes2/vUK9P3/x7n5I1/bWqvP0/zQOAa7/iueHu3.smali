.class public LvUK9P3/x7n5I1/bWqvP0/zQOAa7/iueHu3;
.super Ljava/lang/Object;


# static fields
.field private static final LATITUDE_KEY:Ljava/lang/String;

.field private static final LOCATION_TIMESTAMP_KEY:Ljava/lang/String;

.field private static final LONGITUDE_KEY:Ljava/lang/String;


# direct methods
.method static constructor <clinit>()V
    .locals 2

    .prologue
    const/4 v1, 0x0

    const-string v0, "nPn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/iueHu3;->LATITUDE_KEY:Ljava/lang/String;

    const-string v0, "nPD"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/iueHu3;->LOCATION_TIMESTAMP_KEY:Ljava/lang/String;

    const-string v0, "nP7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    sput-object v0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/iueHu3;->LONGITUDE_KEY:Ljava/lang/String;

    return-void
.end method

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

.method public static kWLrB8(Landroid/content/Context;)Landroid/location/Location;
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nPI"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v1, 0x0

    invoke-static {p0, v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->getDouble(Landroid/content/Context;Ljava/lang/String;D)D

    move-result-wide v3

    const-string v0, "nP0"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->getDouble(Landroid/content/Context;Ljava/lang/String;D)D

    move-result-wide v0

    const-string v2, "nPL"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    const-wide/16 v5, 0x0

    invoke-static {p0, v2, v5, v6}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->getLong(Landroid/content/Context;Ljava/lang/String;J)J

    move-result-wide v5

    new-instance p0, Landroid/location/Location;

    const-string v2, "nPt"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-direct {p0, v2}, Landroid/location/Location;-><init>(Ljava/lang/String;)V

    invoke-virtual {p0, v3, v4}, Landroid/location/Location;->setLatitude(D)V

    invoke-virtual {p0, v0, v1}, Landroid/location/Location;->setLongitude(D)V

    invoke-virtual {p0, v5, v6}, Landroid/location/Location;->setTime(J)V

    return-object p0
.end method

.method public static vcofK4(Landroid/content/Context;)Z
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nPx"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    const-wide/16 v1, 0x0

    invoke-static {p0, v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->getLong(Landroid/content/Context;Ljava/lang/String;J)J

    move-result-wide v0

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v2

    sub-long/2addr v2, v0

    const-wide/32 v0, 0x36ee80

    cmp-long p0, v2, v0

    if-gez p0, :cond_1

    const/4 p0, 0x1

    goto :goto_1

    :cond_1
    const/4 p0, 0x0

    :goto_1
    return p0
.end method

.method public static wCEGY4(Landroid/content/Context;Landroid/location/Location;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nP8"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/location/Location;->getLatitude()D

    move-result-wide v1

    invoke-static {p0, v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->putDouble(Landroid/content/Context;Ljava/lang/String;D)V

    const-string v0, "nPe"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p1}, Landroid/location/Location;->getLongitude()D

    move-result-wide v1

    invoke-static {p0, v0, v1, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->putDouble(Landroid/content/Context;Ljava/lang/String;D)V

    const-string p1, "nPm"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {}, Ljava/lang/System;->currentTimeMillis()J

    move-result-wide v0

    invoke-static {p0, p1, v0, v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/vvj7Y3;->putLong(Landroid/content/Context;Ljava/lang/String;J)V

    return-void
.end method
