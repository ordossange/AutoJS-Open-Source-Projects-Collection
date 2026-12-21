.class final LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;
.super Lkotlin/jvm/internal/Lambda;

# interfaces
.implements Lkotlin/jvm/functions/Function2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w4IV24/roh6a5;->onSurfaceCreated(Ljavax/microedition/khronos/opengles/GL10;Ljavax/microedition/khronos/egl/EGLConfig;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation system Ldalvik/annotation/Signature;
    value = {
        "Lkotlin/jvm/internal/Lambda;",
        "Lkotlin/jvm/functions/Function2<",
        "Ljava/lang/Integer;",
        "Ljava/lang/Integer;",
        "Lkotlin/Unit;",
        ">;"
    }
.end annotation

.annotation system Ldalvik/annotation/SourceDebugExtension;
    value = "SMAP\nCameraSurfaceView.kt\nKotlin\n*S Kotlin\n*F\n+ 1 CameraSurfaceView.kt\ncom/camerakit/preview/CameraSurfaceView$onSurfaceCreated$1\n*L\n1#1,115:1\n*E\n"
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0010\n\u0002\u0010\u0008\n\u0002\u0008\u0002\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0006\u001a\u00020\u00032\u0006\u0010\u0001\u001a\u00020\u00002\u0006\u0010\u0002\u001a\u00020\u0000H\n\u00a2\u0006\u0004\u0008\u0004\u0010\u0005"
    }
    d2 = {
        "",
        "inputTexture",
        "outputTexture",
        "",
        "invoke",
        "(II)V",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w4IV24/roh6a5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;->this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5;

    const/4 p1, 0x2

    invoke-direct {p0, p1}, Lkotlin/jvm/internal/Lambda;-><init>(I)V

    return-void
.end method


# virtual methods
.method public bridge synthetic invoke(Ljava/lang/Object;Ljava/lang/Object;)Ljava/lang/Object;
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    check-cast p1, Ljava/lang/Number;

    invoke-virtual {p1}, Ljava/lang/Number;->intValue()I

    move-result p1

    check-cast p2, Ljava/lang/Number;

    invoke-virtual {p2}, Ljava/lang/Number;->intValue()I

    move-result p2

    invoke-virtual {p0, p1, p2}, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;->invoke(II)V

    sget-object p1, Lkotlin/Unit;->INSTANCE:Lkotlin/Unit;

    return-object p1
.end method

.method public final invoke(II)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;->this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5;

    new-instance v1, LvUK9P3/tDV4l9/w4IV24/sp1CH9;

    invoke-direct {v1, p1, p2}, LvUK9P3/tDV4l9/w4IV24/sp1CH9;-><init>(II)V

    new-instance p1, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1$$pZAg49$$sXlxS0$ybGae4$iSjlZ1$1;

    invoke-direct {p1, p0}, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1$$pZAg49$$sXlxS0$ybGae4$iSjlZ1$1;-><init>(LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;)V

    check-cast p1, Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;

    invoke-virtual {v1, p1}, LvUK9P3/tDV4l9/w4IV24/sp1CH9;->setOnFrameAvailableListener(Landroid/graphics/SurfaceTexture$OnFrameAvailableListener;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w4IV24/roh6a5$hmNkj5$1;->this$0:LvUK9P3/tDV4l9/w4IV24/roh6a5;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/w4IV24/roh6a5;->getCameraSurfaceTextureListener()LvUK9P3/tDV4l9/w4IV24/xBOZY7;

    move-result-object p1

    if-eqz p1, :cond_1

    invoke-interface {p1, v1}, LvUK9P3/tDV4l9/w4IV24/xBOZY7;->onSurfaceReady(LvUK9P3/tDV4l9/w4IV24/sp1CH9;)V

    :cond_1
    invoke-static {v0, v1}, LvUK9P3/tDV4l9/w4IV24/roh6a5;->uMgWR6$jinXN8$p(LvUK9P3/tDV4l9/w4IV24/roh6a5;LvUK9P3/tDV4l9/w4IV24/sp1CH9;)V

    return-void
.end method
