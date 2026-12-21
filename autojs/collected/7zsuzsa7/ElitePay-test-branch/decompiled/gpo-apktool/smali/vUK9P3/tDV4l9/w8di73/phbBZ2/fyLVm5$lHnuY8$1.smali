.class final LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$lHnuY8$1;
.super Ljava/lang/Object;

# interfaces
.implements Landroid/hardware/Camera$PreviewCallback;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;->startPreview(Landroid/graphics/SurfaceTexture;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x18
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0016\n\u0002\u0010\u0012\n\u0002\u0008\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003\u0010\u0008\u001a\u00020\u00052\u000e\u0010\u0002\u001a\n \u0001*\u0004\u0018\u00010\u00000\u00002\u000e\u0010\u0004\u001a\n \u0001*\u0004\u0018\u00010\u00030\u0003H\n\u00a2\u0006\u0004\u0008\u0006\u0010\u0007"
    }
    d2 = {
        "",
        "kotlin.jvm.PlatformType",
        "<anonymous parameter 0>",
        "Landroid/hardware/Camera;",
        "<anonymous parameter 1>",
        "",
        "onPreviewFrame",
        "([BLandroid/hardware/Camera;)V",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public final onPreviewFrame([BLandroid/hardware/Camera;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object p1, p0, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5$lHnuY8$1;->this$0:LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/w8di73/phbBZ2/fyLVm5;->onPreviewStarted()V

    return-void
.end method
