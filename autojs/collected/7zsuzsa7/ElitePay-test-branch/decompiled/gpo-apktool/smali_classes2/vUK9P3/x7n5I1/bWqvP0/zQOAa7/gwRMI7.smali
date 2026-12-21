.class public LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7;
.super Ljava/lang/Object;


# annotations
.annotation system Ldalvik/annotation/MemberClasses;
    value = {
        LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;
    }
.end annotation


# static fields
.field private static final MIN_DISTANCE_CHANGE_FOR_UPDATES:F = 10.0f

.field private static final MIN_TIME_BW_UPDATES:J = 0x2710L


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

.method public static getCurrentLocation(Landroid/content/Context;LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;)V
    .locals 7

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nP2"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {p0, v0}, Landroid/content/Context;->getSystemService(Ljava/lang/String;)Ljava/lang/Object;

    move-result-object v0

    move-object v1, v0

    check-cast v1, Landroid/location/LocationManager;

    const-string v0, "nPT"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Landroidx/core/app/ActivityCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1

    const-string v0, "nPY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p0, v0}, Landroidx/core/app/ActivityCompat;->checkSelfPermission(Landroid/content/Context;Ljava/lang/String;)I

    move-result v0

    if-eqz v0, :cond_1

    const-string p0, "nPE"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;->onLocationFailed(Ljava/lang/String;)V

    return-void

    :cond_1
    const-string v0, "nPA"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-virtual {v1, v0}, Landroid/location/LocationManager;->isProviderEnabled(Ljava/lang/String;)Z

    move-result v0

    if-nez v0, :cond_2

    const-string p0, "nP6"

    invoke-static/range {p0 .. p0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p0

    invoke-interface {p1, p0}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;->onLocationFailed(Ljava/lang/String;)V

    return-void

    :cond_2
    new-instance v6, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;

    invoke-direct {v6, p0, p1, v1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;-><init>(Landroid/content/Context;LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;Landroid/location/LocationManager;)V

    const/4 v0, 0x1

    invoke-virtual {v1, v0}, Landroid/location/LocationManager;->getProviders(Z)Ljava/util/List;

    move-result-object v0

    invoke-interface {v0}, Ljava/util/List;->iterator()Ljava/util/Iterator;

    move-result-object v0

    const/4 v2, 0x0

    :cond_3
    :goto_1
    invoke-interface {v0}, Ljava/util/Iterator;->hasNext()Z

    move-result v3

    if-eqz v3, :cond_5

    invoke-interface {v0}, Ljava/util/Iterator;->next()Ljava/lang/Object;

    move-result-object v3

    check-cast v3, Ljava/lang/String;

    invoke-virtual {v1, v3}, Landroid/location/LocationManager;->getLastKnownLocation(Ljava/lang/String;)Landroid/location/Location;

    move-result-object v3

    if-eqz v3, :cond_3

    if-eqz v2, :cond_4

    invoke-virtual {v3}, Landroid/location/Location;->getAccuracy()F

    move-result v4

    invoke-virtual {v2}, Landroid/location/Location;->getAccuracy()F

    move-result v5

    cmpg-float v4, v4, v5

    if-gez v4, :cond_3

    :cond_4
    move-object v2, v3

    goto :goto_1

    :cond_5
    if-eqz v2, :cond_6

    invoke-static {p0, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/iueHu3;->wCEGY4(Landroid/content/Context;Landroid/location/Location;)V

    invoke-interface {p1, v2}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;->onLocationReceived(Landroid/location/Location;)V

    goto :goto_2

    :cond_6
    const-wide/16 v3, 0x2710

    const/high16 v5, 0x41200000    # 10.0f

    const-string v2, "nP5"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-virtual/range {v1 .. v6}, Landroid/location/LocationManager;->requestLocationUpdates(Ljava/lang/String;JFLandroid/location/LocationListener;)V

    :goto_2
    return-void
.end method
