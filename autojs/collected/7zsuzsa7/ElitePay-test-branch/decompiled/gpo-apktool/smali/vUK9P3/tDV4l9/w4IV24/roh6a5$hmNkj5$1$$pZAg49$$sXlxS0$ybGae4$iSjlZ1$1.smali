.class final LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1$$pZAg49$$sXlxS0$ybGae4$iSjlZ1$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;->invoke(II)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0018\u0002\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0004\u0010\u0007\u001a\u00020\u00032\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005\u00a8\u0006\u0006"
    }
    d2 = {
        "Landroid/graphics/SurfaceTexture;",
        "kotlin.jvm.PlatformType",
        "it",
        "",
        "onFrameAvailable",
        "(Landroid/graphics/SurfaceTexture;)V",
        "com/camerakit/preview/CameraSurfaceView$onSurfaceCreated$1$1$1",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1$$pZAg49$$sXlxS0$ybGae4$iSjlZ1$1;->this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onFrameAvailable(Landroid/graphics/SurfaceTexture;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1$$pZAg49$$sXlxS0$ybGae4$iSjlZ1$1;->this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;

    iget-object p1, p1, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;->this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/w4IV24/roh6a5;->requestRender()V

    return-void
.end method
