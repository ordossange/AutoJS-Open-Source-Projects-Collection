.class public final LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;
.super Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;-><init>(LvUK9P3/tDV4l9/w8di73/lxpgy5;Landroid/content/Context;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000+\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0002\u0008\u0006*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\'\u0010\t\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0007\u001a\u00020\u0006H\u0016\u00a2\u0006\u0004\u0008\t\u0010\nJ\'\u0010\r\u001a\u00020\u00082\u0006\u0010\u0003\u001a\u00020\u00022\u0006\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u000c\u001a\u00020\u000bH\u0016\u00a2\u0006\u0004\u0008\r\u0010\u000eJ\u0017\u0010\u000f\u001a\u00020\u00082\u0006\u0010\u0007\u001a\u00020\u000bH\u0002\u00a2\u0006\u0004\u0008\u000f\u0010\u0010\u00a8\u0006\u0011"
    }
    d2 = {
        "vUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1",
        "Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;",
        "Landroid/hardware/camera2/CameraCaptureSession;",
        "session",
        "Landroid/hardware/camera2/CaptureRequest;",
        "request",
        "Landroid/hardware/camera2/TotalCaptureResult;",
        "result",
        "",
        "onCaptureCompleted",
        "(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/TotalCaptureResult;)V",
        "Landroid/hardware/camera2/CaptureResult;",
        "partialResult",
        "onCaptureProgressed",
        "(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/CaptureResult;)V",
        "process",
        "(Landroid/hardware/camera2/CaptureResult;)V",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)V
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
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-direct {p0}, Landroid/hardware/camera2/CameraCaptureSession$CaptureCallback;-><init>()V

    return-void
.end method

.method private final process(Landroid/hardware/camera2/CaptureResult;)V
    .locals 5

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$cFaJF1$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)I

    move-result v0

    const/4 v1, 0x0

    if-eqz v0, :cond_d

    const/4 v2, 0x1

    const/4 v3, 0x4

    const/4 v4, 0x5

    if-eq v0, v2, :cond_5

    const/4 v1, 0x2

    const/4 v2, 0x3

    if-eq v0, v1, :cond_3

    if-eq v0, v2, :cond_1

    goto/16 :goto_6

    :cond_1
    sget-object v0, Landroid/hardware/camera2/CaptureResult;->CONTROL_AE_STATE:Landroid/hardware/camera2/CaptureResult$Key;

    invoke-virtual {p1, v0}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_2

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-eq p1, v4, :cond_10

    :cond_2
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1, v3}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$waq6W4$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;I)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$vx98Q7(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)V

    goto/16 :goto_6

    :cond_3
    sget-object v0, Landroid/hardware/camera2/CaptureResult;->CONTROL_AE_STATE:Landroid/hardware/camera2/CaptureResult$Key;

    invoke-virtual {p1, v0}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-eqz p1, :cond_4

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq v0, v4, :cond_4

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-ne p1, v3, :cond_10

    :cond_4
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1, v2}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$waq6W4$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;I)V

    goto/16 :goto_6

    :cond_5
    sget-object v0, Landroid/hardware/camera2/CaptureResult;->CONTROL_AF_STATE:Landroid/hardware/camera2/CaptureResult$Key;

    invoke-virtual {p1, v0}, Landroid/hardware/camera2/CaptureResult;->get(Landroid/hardware/camera2/CaptureResult$Key;)Ljava/lang/Object;

    move-result-object p1

    check-cast p1, Ljava/lang/Integer;

    if-nez p1, :cond_6

    goto :goto_1

    :cond_6
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-eq v3, v0, :cond_c

    :goto_1
    if-nez p1, :cond_7

    goto :goto_2

    :cond_7
    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result v0

    if-ne v4, v0, :cond_8

    goto :goto_4

    :cond_8
    :goto_2
    if-eqz p1, :cond_b

    invoke-virtual {p1}, Ljava/lang/Integer;->intValue()I

    move-result p1

    if-nez p1, :cond_9

    goto :goto_3

    :cond_9
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$u14Kp1$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)I

    move-result p1

    if-lt p1, v4, :cond_a

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1, v1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$iQBgI6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;I)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$vx98Q7(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)V

    goto :goto_6

    :cond_a
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$u14Kp1$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)I

    move-result v0

    add-int/2addr v0, v2

    invoke-static {p1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$iQBgI6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;I)V

    goto :goto_6

    :cond_b
    :goto_3
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$vx98Q7(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)V

    goto :goto_6

    :cond_c
    :goto_4
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$h6rYu2(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)V

    goto :goto_6

    :cond_d
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$hhqcM6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)Landroid/media/ImageReader;

    move-result-object p1

    const/4 v0, 0x0

    if-eqz p1, :cond_e

    invoke-virtual {p1}, Landroid/media/ImageReader;->acquireLatestImage()Landroid/media/Image;

    move-result-object p1

    goto :goto_5

    :cond_e
    move-object p1, v0

    :goto_5
    if-eqz p1, :cond_10

    invoke-virtual {p1}, Landroid/media/Image;->getPlanes()[Landroid/media/Image$Plane;

    move-result-object v2

    aget-object v1, v2, v1

    const-string v2, "nTt"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkExpressionValueIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v1}, Landroid/media/Image$Plane;->getBuffer()Ljava/nio/ByteBuffer;

    move-result-object v1

    invoke-virtual {v1}, Ljava/nio/ByteBuffer;->remaining()I

    move-result v2

    new-array v2, v2, [B

    invoke-virtual {v1, v2}, Ljava/nio/ByteBuffer;->get([B)Ljava/nio/ByteBuffer;

    iget-object v1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {v1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$mDT1Q1$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)Lkotlin/jvm/functions/Function1;

    move-result-object v1

    if-eqz v1, :cond_f

    invoke-interface {v1, v2}, Lkotlin/jvm/functions/Function1;->invoke(Ljava/lang/Object;)Ljava/lang/Object;

    move-result-object v1

    check-cast v1, Lkotlin/Unit;

    :cond_f
    iget-object v1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    move-object v2, v0

    check-cast v2, Lkotlin/jvm/functions/Function1;

    invoke-static {v1, v0}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$qHdtW6$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Lkotlin/jvm/functions/Function1;)V

    invoke-virtual {p1}, Landroid/media/Image;->close()V

    :cond_10
    :goto_6
    return-void
.end method


# virtual methods
.method public onCaptureCompleted(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/TotalCaptureResult;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nTx"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "nT2"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "nTT"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-static {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$e3ZHg5$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;)Z

    move-result p1

    if-nez p1, :cond_1

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->onPreviewStarted()V

    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->this$0:LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;

    const/4 p2, 0x1

    invoke-static {p1, p2}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;->uMgWR6$cN4Rz4$p(LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399;Z)V

    :cond_1
    check-cast p3, Landroid/hardware/camera2/CaptureResult;

    invoke-direct {p0, p3}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->process(Landroid/hardware/camera2/CaptureResult;)V

    return-void
.end method

.method public onCaptureProgressed(Landroid/hardware/camera2/CameraCaptureSession;Landroid/hardware/camera2/CaptureRequest;Landroid/hardware/camera2/CaptureResult;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nTY"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "nTE"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p2, p1}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    const-string p1, "nTA"

    invoke-static/range {p1 .. p1}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object p1

    invoke-static {p3, p1}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-direct {p0, p3}, LvUK9P3/tDV4l9/w8di73/u1vC89/ozQ399$pCKnE9$1;->process(Landroid/hardware/camera2/CaptureResult;)V

    return-void
.end method
