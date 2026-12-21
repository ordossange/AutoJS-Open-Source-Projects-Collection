.class LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/location/LocationListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7;->getCurrentLocation(Landroid/content/Context;LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic val$callback:LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;

.field final synthetic val$context:Landroid/content/Context;

.field final synthetic val$locationManager:Landroid/location/LocationManager;


# direct methods
.method constructor <init>(Landroid/content/Context;LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;Landroid/location/LocationManager;)V
    .locals 1
    .annotation system Ldalvik/annotation/Signature;
        value = {
            "()V"
        }
    .end annotation

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;->val$context:Landroid/content/Context;

    iput-object p2, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;->val$callback:LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;

    iput-object p3, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;->val$locationManager:Landroid/location/LocationManager;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onLocationChanged(Landroid/location/Location;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;->val$context:Landroid/content/Context;

    invoke-static {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/iueHu3;->wCEGY4(Landroid/content/Context;Landroid/location/Location;)V

    iget-object v0, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;->val$callback:LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;

    invoke-interface {v0, p1}, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$qn35U2;->onLocationReceived(Landroid/location/Location;)V

    iget-object p1, p0, LvUK9P3/x7n5I1/bWqvP0/zQOAa7/gwRMI7$1;->val$locationManager:Landroid/location/LocationManager;

    invoke-virtual {p1, p0}, Landroid/location/LocationManager;->removeUpdates(Landroid/location/LocationListener;)V

    :cond_1
    return-void
.end method

.method public onProviderDisabled(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onProviderEnabled(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method

.method public onStatusChanged(Ljava/lang/String;ILandroid/os/Bundle;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    return-void
.end method
