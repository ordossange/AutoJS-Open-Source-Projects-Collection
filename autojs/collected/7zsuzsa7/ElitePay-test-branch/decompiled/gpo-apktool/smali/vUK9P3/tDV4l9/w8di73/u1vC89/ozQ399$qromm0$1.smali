.class final LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;
.super Lkotlin/jvm/internal/Lambda;

# interfaces
.implements Lkotlin/jvm/functions/Function0;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->open(LvUK9P3/tDV4l9/dYbz07/thAGC1;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function0<",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0008\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0003\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0001\u0010\u0002"
    }
    d2 = {
        "",
        "invoke",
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
.field final synthetic $cameraCharacteristics:Landroid/hardware/camera2/CameraCharacteristics;

.field final synthetic $cameraId:Ljava/lang/String;

.field final synthetic $facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

.field final synthetic this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Ljava/lang/String;Landroid/hardware/camera2/CameraCharacteristics;LvUK9P3/tDV4l9/dYbz07/thAGC1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    iput-object p2, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->$cameraId:Ljava/lang/String;

    iput-object p3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->$cameraCharacteristics:Landroid/hardware/camera2/CameraCharacteristics;

    iput-object p4, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->$facing:LvUK9P3/tDV4l9/dYbz07/thAGC1;

    const/4 p1, 0x0

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke()Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    invoke-virtual {p0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->invoke()V

    sget-object v0, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object v0
.end method

.method public final invoke()V
    .locals 4

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$fpbg27$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)Landroid/hardware/camera2/CameraManager;

    move-result-object v0

    iget-object v1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->$cameraId:Ljava/lang/String;

    new-instance v2, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;

    invoke-direct {v2, p0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1$1;-><init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;)V

    check-cast v2, Landroid/hardware/camera2/CameraDevice$StateCallback;

    iget-object v3, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$qromm0$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-virtual {v3}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->getCameraHandler()LvUK9P3/tDV4l9/w8di73/eDbGV9;

    move-result-object v3

    check-cast v3, Landroid/os/Handler;

    invoke-virtual {v0, v1, v2, v3}, Landroid/hardware/camera2/CameraManager;->openCamera(Ljava/lang/String;Landroid/hardware/camera2/CameraDevice$StateCallback;Landroid/os/Handler;)V

    return-void
.end method
