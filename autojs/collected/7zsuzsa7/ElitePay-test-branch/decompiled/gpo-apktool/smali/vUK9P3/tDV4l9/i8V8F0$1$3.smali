.class LvUK9P3/tDV4l9/i8V8F0$1$3;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/i8V8F0$1;->onPreviewStarted()V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/tDV4l9/i8V8F0$1;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/i8V8F0$1;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0$1$3;->this$1:LvUK9P3/tDV4l9/i8V8F0$1;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$1$3;->this$1:LvUK9P3/tDV4l9/i8V8F0$1;

    iget-object v0, v0, LvUK9P3/tDV4l9/i8V8F0$1;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    invoke-static {v0}, LvUK9P3/tDV4l9/i8V8F0;->access$100(LvUK9P3/tDV4l9/i8V8F0;)LvUK9P3/tDV4l9/i8V8F0$xdSGO1;

    move-result-object v0

    invoke-interface {v0}, LvUK9P3/tDV4l9/i8V8F0$xdSGO1;->onStart()V

    return-void
.end method
