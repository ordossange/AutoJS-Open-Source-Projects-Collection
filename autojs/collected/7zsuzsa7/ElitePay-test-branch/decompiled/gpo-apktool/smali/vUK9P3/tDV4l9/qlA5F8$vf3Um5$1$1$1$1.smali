.class final LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;->invoke([B)V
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
.field final synthetic $it:[B

.field final synthetic this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;[B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;

    iput-object p2, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;->$it:[B

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    new-instance v0, LvUK9P3/ygTih4/w0Wq83;

    iget-object v1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;->$it:[B

    invoke-direct {v0, v1}, LvUK9P3/ygTih4/w0Wq83;-><init>([B)V

    iget-object v1, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;

    iget-object v1, v1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;

    iget-object v1, v1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    iget-object v1, v1, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {v1}, LvUK9P3/tDV4l9/qlA5F8;->getCaptureOrientation()I

    move-result v1

    invoke-virtual {v0, v1}, LvUK9P3/ygTih4/w0Wq83;->rotate(I)V

    invoke-virtual {v0}, LvUK9P3/ygTih4/w0Wq83;->getJpegBytes()[B

    move-result-object v1

    const-string v2, "nL4"

    invoke-static/range {v2 .. v2}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v2

    invoke-static {v1, v2}, Lkotlin/jvm/internal/Intrinsics;->checkExpressionValueIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    invoke-virtual {v0}, LvUK9P3/ygTih4/w0Wq83;->release()V

    iget-object v0, p0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1$1;->this$0:LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/qlA5F8$vf3Um5$1;->$callback:LvUK9P3/tDV4l9/qlA5F8$yaFw94;

    invoke-interface {v0, v1}, LvUK9P3/tDV4l9/qlA5F8$yaFw94;->onCapture([B)V

    return-void
.end method
