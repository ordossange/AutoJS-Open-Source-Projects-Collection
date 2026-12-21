.class final LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;
.super Lkotlin/jvm/internal/Lambda;

# interfaces
.implements Lkotlin/jvm/functions/Function1;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->startPreview(Landroid/graphics/SurfaceTexture;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function1<",
        "Landroid/hardware/camera2/CameraCaptureSession;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u000e\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0005\u001a\u00020\u00022\u0008\u0010\u0001\u001a\u0004\u0018\u00010\u0000H\n\u00a2\u0006\u0004\u0008\u0003\u0010\u0004"
    }
    d2 = {
        "Landroid/hardware/camera2/CameraCaptureSession;",
        "captureSession",
        "",
        "invoke",
        "(Landroid/hardware/camera2/CameraCaptureSession;)V",
        "<anonymous>"
    }
    k = 0x3
    mv = {
        0x1,
        0x4,
        0x0
    }
    xi = 0x0
.end annotation


# instance fields
.field final synthetic $cameraDevice:Landroid/hardware/camera2/CameraDevice;

.field final synthetic $surface:Landroid/view/Surface;

.field final synthetic this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraDevice;Landroid/view/Surface;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->$cameraDevice:Landroid/hardware/camera2/CameraDevice;

    iput-object p3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->$surface:Landroid/view/Surface;

    const/4 p1, 0x1

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, Landroid/hardware/camera2/CameraCaptureSession;

    invoke-virtual {p0, p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->invoke(Landroid/hardware/camera2/CameraCaptureSession;)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(Landroid/hardware/camera2/CameraCaptureSession;)V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {v0, p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$qOn9U5$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraCaptureSession;)V

    if-eqz p1, :cond_1

    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->$cameraDevice:Landroid/hardware/camera2/CameraDevice;

    const/4 v1, 0x1

    invoke-virtual {v0, v1}, Landroid/hardware/camera2/CameraDevice;->createCaptureRequest(I)Landroid/hardware/camera2/CaptureRequest$Builder;

    move-result-object v0

    iget-object v2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->$surface:Landroid/view/Surface;

    invoke-virtual {v0, v2}, Landroid/hardware/camera2/CaptureRequest$Builder;->addTarget(Landroid/view/Surface;)V

    sget-object v2, Landroid/hardware/camera2/CaptureRequest;->CONTROL_AF_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    const/4 v3, 0x4

    invoke-static {v3}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v3

    invoke-virtual {v0, v2, v3}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    sget-object v2, Landroid/hardware/camera2/CaptureRequest;->CONTROL_MODE:Landroid/hardware/camera2/CaptureRequest$Key;

    invoke-static {v1}, Ljava/lang/Integer;->valueOf(I)Ljava/lang/Integer;

    move-result-object v1

    invoke-virtual {v0, v2, v1}, Landroid/hardware/camera2/CaptureRequest$Builder;->set(Landroid/hardware/camera2/CaptureRequest$Key;Ljava/lang/Object;)V

    invoke-virtual {v0}, Landroid/hardware/camera2/CaptureRequest$Builder;->build()Landroid/hardware/camera2/CaptureRequest;

    move-result-object v1

    iget-object v2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {v2}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$logDV9$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;

    move-result-object v2

    check-cast v2, Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;

    iget-object v3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-virtual {v3}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->getCameraHandler()LvUK9P3/tDV4l9/w8di73/eDbGV9;

    move-result-object v3

    check-cast v3, Landroid/os/Handler;

    invoke-virtual {p1, v1, v2, v3}, Landroid/hardware/camera2/CameraCaptureSession;->setRepeatingRequest(Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;Landroid/os/Handler;)I

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$l9NvG7$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CaptureRequest$Builder;)V

    :cond_1
    return-void
.end method
