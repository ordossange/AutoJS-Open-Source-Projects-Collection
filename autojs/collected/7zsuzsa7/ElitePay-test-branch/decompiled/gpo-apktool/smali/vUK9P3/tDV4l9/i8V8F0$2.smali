.class LvUK9P3/tDV4l9/i8V8F0$2;
.super Ljava/lang/Object;

# interfaces
.implements LvUK9P3/tDV4l9/qlA5F8$yaFw94;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/i8V8F0;->captureImage(LvUK9P3/tDV4l9/i8V8F0$rQBta5;)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$0:LvUK9P3/tDV4l9/i8V8F0;

.field final synthetic val$callback:LvUK9P3/tDV4l9/i8V8F0$rQBta5;


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/i8V8F0;LvUK9P3/tDV4l9/i8V8F0$rQBta5;)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0$2;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    iput-object p2, p0, LvUK9P3/tDV4l9/i8V8F0$2;->val$callback:LvUK9P3/tDV4l9/i8V8F0$rQBta5;

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public onCapture([B)V
    .locals 2

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$2;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    new-instance v1, LvUK9P3/tDV4l9/i8V8F0$2$1;

    invoke-direct {v1, p0, p1}, LvUK9P3/tDV4l9/i8V8F0$2$1;-><init>(LvUK9P3/tDV4l9/i8V8F0$2;[B)V

    invoke-virtual {v0, v1}, LvUK9P3/tDV4l9/i8V8F0;->post(Ljava/lang/Runnable;)Z

    return-void
.end method
