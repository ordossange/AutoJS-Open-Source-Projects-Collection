.class public final LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;
.super Landroid/hardware/camera2/CameraDevice$StateCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->invoke()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u001f\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0008\n\u0002\u0008\u0005*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006J\u001f\u0010\t\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0008\u001a\u00020\u0007H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\u0017\u0010\u000b\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u000b\u0010\u0006\u00a8\u0006\u000c"
    }
    d2 = {
        "vUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1",
        "Landroid/hardware/camera2/CameraDevice$StateCallback;",
        "Landroid/hardware/camera2/CameraDevice;",
        "cameraDevice",
        "",
        "onDisconnected",
        "(Landroid/hardware/camera2/CameraDevice;)V",
        "",
        "error",
        "onError",
        "(Landroid/hardware/camera2/CameraDevice;I)V",
        "onOpened",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;)V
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
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    invoke-direct {p0}, Landroid/hardware/camera2/CameraDevice$StateCallback;-><init>()V

    return-void
.end method


# virtual methods
.method public onDisconnected(Landroid/hardware/camera2/CameraDevice;)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nTn"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/hardware/camera2/CameraDevice;->close()V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    const/4 v0, 0x0

    move-object v1, v0

    check-cast v1, Landroid/hardware/camera2/CameraDevice;

    invoke-static {p1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$n5HYB6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraDevice;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    move-object v1, v0

    check-cast v1, Landroid/hardware/camera2/CameraCaptureSession;

    invoke-static {p1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$qOn9U5$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraCaptureSession;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->onCameraClosed()V

    return-void
.end method

.method public onError(Landroid/hardware/camera2/CameraDevice;I)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string p2, "nTD"

    invoke-static/range {p2 .. p2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p2

    invoke-static {p1, p2}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {p1}, Landroid/hardware/camera2/CameraDevice;->close()V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    const/4 p2, 0x0

    move-object v0, p2

    check-cast v0, Landroid/hardware/camera2/CameraDevice;

    invoke-static {p1, p2}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$n5HYB6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraDevice;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    move-object v0, p2

    check-cast v0, Landroid/hardware/camera2/CameraCaptureSession;

    invoke-static {p1, p2}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$qOn9U5$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraCaptureSession;)V

    return-void
.end method

.method public onOpened(Landroid/hardware/camera2/CameraDevice;)V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nT7"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    new-instance v0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;

    iget-object v1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object v1, v1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->$cameraCharacteristics:Landroid/hardware/camera2/CameraCharacteristics;

    const-string v2, "nT8"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkExpressionValueIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object v2, v2, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->$facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    invoke-direct {v0, v1, v2}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$eRePQ2;-><init>(Landroid/hardware/camera2/CameraCharacteristics;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V

    iget-object v1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object v1, v1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {v1, p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$n5HYB6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraDevice;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    check-cast v0, LvUK9P3/tDV4l9/w8di73/fjBtI0;

    invoke-static {p1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$cNjDH1$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;LvUK9P3/tDV4l9/w8di73/fjBtI0;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-virtual {p1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->onCameraOpened(LvUK9P3/tDV4l9/w8di73/fjBtI0;)V

    return-void
.end method
