.class LvUK9P3/tDV4l9/i8V8F0$2$1;
.super Ljava/lang/Object;

# interfaces
.implements Ljava/lang/Runnable;


# annotations
.annotation system Ldalvik/annotation/EnclosingMethod;
    value = LvUK9P3/tDV4l9/i8V8F0$2;->onCapture([B)V
.end annotation

.annotation system Ldalvik/annotation/InnerClass;
    accessFlags = 0x0
    name = null
.end annotation


# instance fields
.field final synthetic this$1:LvUK9P3/tDV4l9/i8V8F0$2;

.field final synthetic val$jpeg:[B


# direct methods
.method constructor <init>(LvUK9P3/tDV4l9/i8V8F0$2;[B)V
    .locals 1

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iput-object p1, p0, LvUK9P3/tDV4l9/i8V8F0$2$1;->this$1:LvUK9P3/tDV4l9/i8V8F0$2;

    iput-object p2, p0, LvUK9P3/tDV4l9/i8V8F0$2$1;->val$jpeg:[B

    invoke-direct {p0}, Ljava/lang/Object;-><init>()V

    return-void
.end method


# virtual methods
.method public run()V
    .locals 3

    goto :goto_0

    :cond_0
    const/4 v0, 0x1

    if-eqz v0, :cond_0

    goto :goto_0

    :goto_0
    iget-object v0, p0, LvUK9P3/tDV4l9/i8V8F0$2$1;->this$1:LvUK9P3/tDV4l9/i8V8F0$2;

    iget-object v0, v0, LvUK9P3/tDV4l9/i8V8F0$2;->val$callback:LvUK9P3/tDV4l9/i8V8F0$rQBta5;

    iget-object v1, p0, LvUK9P3/tDV4l9/i8V8F0$2$1;->this$1:LvUK9P3/tDV4l9/i8V8F0$2;

    iget-object v1, v1, LvUK9P3/tDV4l9/i8V8F0$2;->this$0:LvUK9P3/tDV4l9/i8V8F0;

    iget-object v2, p0, LvUK9P3/tDV4l9/i8V8F0$2$1;->val$jpeg:[B

    invoke-interface {v0, v1, v2}, LvUK9P3/tDV4l9/i8V8F0$rQBta5;->onImage(LvUK9P3/tDV4l9/i8V8F0;[B)V

    return-void
.end method
