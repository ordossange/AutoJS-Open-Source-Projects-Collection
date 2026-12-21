.class LvUK9P3/tDV4l9/i8V8F0$1;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tDV4l9/qlA5F8$sHXGh2;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/i8V8F0;->obtainAttributes(Landroid/content/Context;Landroid/util/AttributeSet;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/tDV4l9/i8V8F0;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/i8V8F0;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCameraClosed()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    invoke-static {v0}, LvUK9P3/tDV4l9/i8V8F0;->access$000(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    new-instance v1, LvUK9P3/tDV4l9/i8V8F0$1$2;

    invoke-direct {v1, p0}, LvUK9P3/tDV4l9/i8V8F0$1$2;-><init>(LvUK9P3/tDV4l9/i8V8F0$1;)V

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/i8V8F0;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method

.method public onCameraOpened()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    invoke-static {v0}, LvUK9P3/tDV4l9/i8V8F0;->access$000(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$bnQGp5;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    new-instance v1, LvUK9P3/tDV4l9/i8V8F0$1$1;

    invoke-direct {v1, p0}, LvUK9P3/tDV4l9/i8V8F0$1$1;-><init>(LvUK9P3/tDV4l9/i8V8F0$1;)V

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/i8V8F0;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method

.method public onPreviewStarted()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    invoke-static {v0}, LvUK9P3/tDV4l9/i8V8F0;->access$100(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    new-instance v1, LvUK9P3/tDV4l9/i8V8F0$1$3;

    invoke-direct {v1, p0}, LvUK9P3/tDV4l9/i8V8F0$1$3;-><init>(LvUK9P3/tDV4l9/i8V8F0$1;)V

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/i8V8F0;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method

.method public onPreviewStopped()V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    invoke-static {v0}, LvUK9P3/tDV4l9/i8V8F0;->access$100(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    move-result-object v0

    if-eqz v0, :cond_1

    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    new-instance v1, LvUK9P3/tDV4l9/i8V8F0$1$4;

    invoke-direct {v1, p0}, LvUK9P3/tDV4l9/i8V8F0$1$4;-><init>(LvUK9P3/tDV4l9/i8V8F0$1;)V

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/i8V8F0;->post(Ljava/lang/Runnable;)Z

    :cond_1
    return-void
.end method
