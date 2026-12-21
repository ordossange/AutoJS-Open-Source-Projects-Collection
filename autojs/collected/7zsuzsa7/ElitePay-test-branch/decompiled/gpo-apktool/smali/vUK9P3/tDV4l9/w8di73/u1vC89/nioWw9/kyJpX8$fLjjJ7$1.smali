.class public final LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;
.super Landroid/hardware/camera2/CameraManager$AvailabilityCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8;->fLjjJ7(Landroid/hardware/camera2/CameraManager;Ljava/lang/String;Landroid/os/Handler;Lkotlin/jvm/functions/Function0;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0010\u000e\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0004*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u0017\u0010\u0007\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0007\u0010\u0006\u00a8\u0006\u0008"
    }
    d2 = {
        "vUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1",
        "Landroid/hardware/camera2/CameraManager$AvailabilityCallback;",
        "",
        "cameraId",
        "",
        "onCameraAvailable",
        "(Ljava/lang/String;)V",
        "onCameraUnavailable",
        "camerakit_release"
    }
    k = 0x1
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# instance fields
.field final synthetic $callback:Lkotlin/jvm/functions/Function0;

.field final synthetic $targetCameraId:Ljava/lang/String;

.field final synthetic $this_whenDeviceAvailable:Landroid/hardware/camera2/CameraManager;


# direct methods
.method constructor <init>(Landroid/hardware/camera2/CameraManager;Ljava/lang/String;Lkotlin/jvm/functions/Function0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$this_whenDeviceAvailable:Landroid/hardware/camera2/CameraManager;

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$targetCameraId:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$callback:Lkotlin/jvm/functions/Function0;

    invoke-direct {p0}, Landroid/hardware/camera2/CameraManager$AvailabilityCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public onCameraAvailable(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nY4"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$targetCameraId:Ljava/lang/String;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    move-result p1

    if-eqz p1, :cond_1

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$this_whenDeviceAvailable:Landroid/hardware/camera2/CameraManager;

    move-object v0, p0

    check-cast v0, Landroid/hardware/camera2/CameraManager$AvailabilityCallback;

    invoke-virtual {p1, v0}, Landroid/hardware/camera2/CameraManager;->unregisterAvailabilityCallback(Landroid/hardware/camera2/CameraManager$AvailabilityCallback;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$callback:Lkotlin/jvm/functions/Function0;

    invoke-interface {p1}, Lkotlin/jvm/functions/Function0;->invoke()Ljava/lang/Object;

    :cond_1
    return-void
.end method

.method public onCameraUnavailable(Ljava/lang/String;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nYw"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/nioWw9/kyJpX8$fLjjJ7$1;->$targetCameraId:Ljava/lang/String;

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->areEqual(Ljava/lang/Object;Ljava/lang/Object;)Z

    return-void
.end method
