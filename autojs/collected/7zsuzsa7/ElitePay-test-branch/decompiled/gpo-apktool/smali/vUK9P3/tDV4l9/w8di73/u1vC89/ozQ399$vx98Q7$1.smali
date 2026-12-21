.class final LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->vx98Q7()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "run",
        "()V",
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
.field final synthetic $captureBuilder:Landroid/hardware/camera2/CaptureRequest$Builder;

.field final synthetic $captureSession:Landroid/hardware/camera2/CameraCaptureSession;

.field final synthetic this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest$Builder;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;->$captureSession:Landroid/hardware/camera2/CameraCaptureSession;

    iput-object p3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;->$captureBuilder:Landroid/hardware/camera2/CaptureRequest$Builder;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;->$captureSession:Landroid/hardware/camera2/CameraCaptureSession;

    iget-object v1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;->$captureBuilder:Landroid/hardware/camera2/CaptureRequest$Builder;

    invoke-virtual {v1}, Landroid/hardware/camera2/CaptureRequest$Builder;->build()Landroid/hardware/camera2/CaptureRequest;

    move-result-object v1

    new-instance v2, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1$1;

    invoke-direct {v2, p0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1$1;-><init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;)V

    check-cast v2, Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;

    iget-object v3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$vx98Q7$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-virtual {v3}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->getCameraHandler()LvUK9P3/tDV4l9/w8di73/eDbGV9;

    move-result-object v3

    check-cast v3, Landroid/os/Handler;

    invoke-virtual {v0, v1, v2, v3}, Landroid/hardware/camera2/CameraCaptureSession;->capture(Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;Landroid/os/Handler;)I

    return-void
.end method
