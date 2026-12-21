.class public final LvUK9P3/tDV4l9/qlA5F8$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tDV4l9/w4IV24/xBOZY7;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/qlA5F8;-><init>(Landroid/content/Context;Landroid/util/AttributeSet;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x19
    name = null
.end annotation

.annotation runtime Lkotlin/Metadata;
    d1 = {
        "\u0000\u0017\n\u0000\n\u0002\u0018\u0002\n\u0002\u0018\u0002\n\u0000\n\u0002\u0010\u0002\n\u0002\u0008\u0003*\u0001\u0000\u0008\n\u0018\u00002\u00020\u0001J\u0017\u0010\u0005\u001a\u00020\u00042\u0006\u0010\u0003\u001a\u00020\u0002H\u0016\u00a2\u0006\u0004\u0008\u0005\u0010\u0006\u00a8\u0006\u0007"
    }
    d2 = {
        "vUK9P3/tDV4l9/qlA5F8$1",
        "LvUK9P3/tDV4l9/w4IV24/xBOZY7;",
        "LvUK9P3/tDV4l9/w4IV24/sp1CH9;",
        "cameraSurfaceTexture",
        "",
        "onSurfaceReady",
        "(LvUK9P3/tDV4l9/w4IV24/sp1CH9;)V",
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
.field final synthetic this$0:LvUK9P3/tDV4l9/qlA5F8;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/qlA5F8;)V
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
    iput-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onSurfaceReady(LvUK9P3/tDV4l9/w4IV24/sp1CH9;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    const-string v0, "nL3"

    invoke-static/range {v0 .. v0}, Lucu082/tv5zP4/jH2Jx5;->s7Rg00(Ljava/lang/String;)Ljava/lang/String;

    move-result-object v0

    invoke-static {p1, v0}, Lkotlin/jvm/internal/Intrinsics;->checkParameterIsNotNull(Ljava/lang/Object;Ljava/lang/String;)V

    iget-object v0, p0, LvUK9P3/tDV4l9/qlA5F8$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-static {v0, p1}, LvUK9P3/tDV4l9/qlA5F8;->uMgWR6$rlnJC0$p(LvUK9P3/tDV4l9/qlA5F8;LvUK9P3/tDV4l9/w4IV24/sp1CH9;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    sget-object v0, LvUK9P3/tDV4l9/qlA5F8$olJcc2;->SURFACE_AVAILABLE:LvUK9P3/tDV4l9/qlA5F8$olJcc2;

    invoke-virtual {p1, v0}, LvUK9P3/tDV4l9/qlA5F8;->setSurfaceState(LvUK9P3/tDV4l9/qlA5F8$olJcc2;)V

    iget-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/qlA5F8;->getLifecycleState()LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    move-result-object p1

    sget-object v0, LvUK9P3/tDV4l9/qlA5F8$whkJe1;->RESUMED:LvUK9P3/tDV4l9/qlA5F8$whkJe1;

    if-ne p1, v0, :cond_1

    iget-object p1, p0, LvUK9P3/tDV4l9/qlA5F8$1;->this$0:LvUK9P3/tDV4l9/qlA5F8;

    invoke-virtual {p1}, LvUK9P3/tDV4l9/qlA5F8;->resume()V

    :cond_1
    return-void
.end method
